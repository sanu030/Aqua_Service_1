package com.abm.mainet.water.service;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;
import java.util.stream.Collectors;

import javax.jws.WebMethod;
import javax.jws.WebService;
import javax.ws.rs.POST;
import javax.ws.rs.Path;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;

import com.abm.mainet.cfc.challan.dto.ChallanReceiptPrintDTO;
import com.abm.mainet.cfc.challan.service.IChallanService;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.domain.FinancialYear;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.dto.CommonChallanDTO;
import com.abm.mainet.common.dto.CommonChallanPayModeDTO;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.integration.dto.TbBillMas;
import com.abm.mainet.common.master.dto.SchemeMasterDto;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.master.service.ISchemeMastercommonService;
import com.abm.mainet.common.service.IFinancialYearService;
import com.abm.mainet.common.service.IReceivableDemandEntryService;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.Utility;
import com.abm.mainet.smsemail.dto.SMSAndEmailDTO;
import com.abm.mainet.smsemail.service.ISMSAndEmailService;
import com.abm.mainet.water.dao.NewWaterRepository;
import com.abm.mainet.water.domain.NeftReconcillationEntity;
import com.abm.mainet.water.domain.TbWtCsmrInfoEntity;
import com.abm.mainet.water.dto.NeftReconcillationDTO;
import com.abm.mainet.water.dto.NeftReconcillationResponseDTO;
import com.ibm.icu.text.SimpleDateFormat;
import com.jcraft.jsch.Channel;
import com.jcraft.jsch.ChannelSftp;
import com.jcraft.jsch.JSch;
import com.jcraft.jsch.JSchException;
import com.jcraft.jsch.Session;
import com.jcraft.jsch.SftpException;

import io.swagger.annotations.Api;

@Primary
@Service
@WebService(endpointInterface = "com.abm.mainet.water.service.NeftReconcillService")
@Api(value = "/neftService")
@Path("/neftService")
public class NeftReconcillServiceImpl implements NeftReconcillService {
	private static final Logger LOGGER = LoggerFactory.getLogger(NeftReconcillServiceImpl.class);
	private static boolean isWindows = System.getProperty("os.name").toLowerCase().startsWith("windows");

	@Autowired
	private NewWaterRepository newWaterRepository;

	@Autowired
	private IChallanService iChallanService;

	@Autowired
	private DepartmentService departmentService;

	@Autowired
	private IFinancialYearService iFinancialYear;

	@Autowired
	private BillMasterService billGenerationService;

	@Autowired
	private IReceivableDemandEntryService iReceivableDemandEntryService;

	@Autowired
	private ISchemeMastercommonService iSchemeMastercommonService;
	
	@Autowired
	private ISMSAndEmailService ismsAndEmailService;

	
	private List<String> saveNeftDataFromCsv(NeftReconcillationDTO neftRecData , Set<String> uniqueResults) {
		// TODO Auto-generated method stub
		NeftReconcillationEntity entity = null;
		List<String> ccnNumList = new ArrayList<>();

		entity = new NeftReconcillationEntity();
		BeanUtils.copyProperties(neftRecData, entity);
		entity.setCreatedDateTime(new Date());
		entity.setAbmNeftIsDone(MainetConstants.FlagN);
		String accontNUm = neftRecData.getAbmNeftBankAccNo();
		if (accontNUm != null && accontNUm.length() > 10) {
			String ccnNum = accontNUm.substring(accontNUm.length() - 10);
			StringBuilder ccnNumberUpdate = new StringBuilder(ccnNum);
			if (ccnNum.charAt(2) == '1') {
				ccnNumberUpdate.setCharAt(2, '@');
			} else if (ccnNum.charAt(2) == '2') {
				ccnNumberUpdate.setCharAt(2, '$');
			} else if (ccnNum.charAt(2) == '3') {
				ccnNumberUpdate.setCharAt(2, '*');
			}

			entity.setAbmNeftCcnNum(ccnNumberUpdate.toString());
			ccnNumList.add(ccnNumberUpdate.toString());
		}
		if (neftRecData.getAbmNeftDateTime() != null && !neftRecData.getAbmNeftDateTime().isEmpty()) {
			String date = neftRecData.getAbmNeftDateTime();
			entity.setAbmNeftDateTime(date.replace("/", "-"));
		}
		
        String key = neftRecData.getAbmNeftUtrNo() + MainetConstants.operator.ORR + neftRecData.getAbmNeftFileName() +MainetConstants.operator.ORR + neftRecData.getAbmNeftBankAccNo();
        if (!uniqueResults.contains(key)) {
            uniqueResults.add(key);
            Long count = newWaterRepository.checkNeftCsvUploadByUTRNoAndCsvFileName(entity.getAbmNeftFileName(),entity.getAbmNeftUtrNo(), entity.getAbmNeftCcnNum());
            if (count > 0) {
                LOGGER.error("Duplicate Record Found in database" + key);
                return null;
            } else {
                newWaterRepository.saveNeftReconcill(entity);
            }
        } else {
            LOGGER.error("Duplicate Record Found in session" + key);
            return null;
        }
	return ccnNumList;
	}

	/*
	 * @Override
	 * 
	 * @Transactional public TbWtCsmrInfoEntity getcsmrInfoByCcnNUm(String ccnNUm) {
	 * // TODO Auto-generated method stub
	 * 
	 * return newWaterRepository.fetchFamilyConnection(ccnNUm); }
	 */

	private void updateNeftCollection(String flag, String recptNo, String csCcn,String rcptId) {
		newWaterRepository.updateNeftCollection(flag, recptNo, csCcn,rcptId);
	}

	@Transactional
	@Override
	@WebMethod(exclude = true)
	public List<NeftReconcillationDTO> readCsvFileToDTO(File file, Employee employee, String csvType,Set<String> uniqueRecords) {
		List<NeftReconcillationDTO> neftReconcilList = null;
		try (BufferedReader reader = new BufferedReader(new FileReader(file))){			
			// final String fileName = file.getName();
			String line = null;
			Scanner scanner = null;
			int index = 0;
			neftReconcilList = new ArrayList<>();

			if (csvType.equalsIgnoreCase(MainetConstants.Water.OLD_CSV)) {
				while ((line = reader.readLine()) != null) {
					NeftReconcillationDTO neftReconcilData = new NeftReconcillationDTO();
					scanner = new Scanner(line);
					scanner.useDelimiter(",");
					while (scanner.hasNext()) {
						String data = scanner.next();
						final String fileName = file.getName();
						neftReconcilData.setAbmNeftFileName(fileName);
						if (index == 0) {
							if (data != null) {
								neftReconcilData.setAbmNeftUtrNo(data);
							}
						} else if (index == 1) {
							if (data != null) {
								neftReconcilData.setAbmNeftDateTime(data);
							}
						} else if (index == 2) {
							if (data != null) {
								neftReconcilData.setAbmNeftIfscCode(data);
							} else {
								neftReconcilData.setErrorMessage("Please Upload Valid Csv File.");
								break;
							}
						} else if (index == 3) {
							if (data != null) {
								neftReconcilData.setAbmNeftBankAccNo(data);
							} else {
								neftReconcilData.setErrorMessage("Please Upload Valid Csv File.");
								break;
							}
						} else if (index == 4) {
							if (data != null) {
								neftReconcilData.setAbmNeftRemitter(data);
							}
						} else if (index == 5) {
							if (data != null) {
								if (!data.equalsIgnoreCase("Amount") && !data.isEmpty()) {
									neftReconcilData.setAbmNeftCollAmnt(Double.valueOf(data));
								}
							} else {
								neftReconcilData.setErrorMessage("Please Upload Valid Csv File.");
								break;
							}
						}
						if (index < 6) {
							index++;
						}
					}
					index = 0;
					neftReconcilList.add(neftReconcilData);
				}
			} else if (csvType.equalsIgnoreCase(MainetConstants.Water.NEW_CSV)) {
				while ((line = reader.readLine()) != null) {
					NeftReconcillationDTO neftReconcilData = new NeftReconcillationDTO();
					scanner = new Scanner(line);
					scanner.useDelimiter(",");
					while (scanner.hasNext()) {
						String data = scanner.next();
						data=data.replaceAll("^\"|\"$", "");
						final String fileName = file.getName();
						neftReconcilData.setAbmNeftFileName(fileName);
						if (index == 0) {
							if (data != null && !data.equals("Sr No") && !data.isEmpty()) {
								neftReconcilData.setSrNo(Long.valueOf(data));
								;
							}
						} else if (index == 1) {
							if (data != null) {
								neftReconcilData.setProduct(data);
								;
							}
						} else if (index == 2) {
							if (data != null) {
								neftReconcilData.setAbmNeftUtrNo(data);
							} else {
								neftReconcilData.setErrorMessage("Please Upload Valid Csv File.");
								break;
							}
						} else if (index == 3) {
							if (data != null) {
								neftReconcilData.setAbmNeftBankAccNo(data);
							} else {
								neftReconcilData.setErrorMessage("Please Upload Valid Csv File.");
								break;
							}
						} else if (index == 4) {
							if (data != null) {
								neftReconcilData.setCorporateLocation(data);
							}
						} else if (index == 5) {
							if (data != null) {
								if (!data.equals("Amount") && !data.isEmpty()) {
									neftReconcilData.setAbmNeftCollAmnt(Double.valueOf(data));
								}
							} else {
								neftReconcilData.setErrorMessage("Please Upload Valid Csv File.");
								break;
							}
						} else if (index == 6) {
							if (data != null && !data.equals("Deposit Branch Code") && !data.isEmpty()) {
								if(data.matches("[0-9]+"))
								neftReconcilData.setDepositBranchCode(Long.valueOf(data));
							}
						} else if (index == 7) {
							if (data != null) {
								neftReconcilData.setDepositBranchName(data);
							}
						} else if (index == 8) {
							if (data != null) {
								neftReconcilData.setAbmNeftDateTime(data);
							}
						} else if (index == 9) {
							if (data != null) {
								neftReconcilData.setJournalNumberUtr(data);
							}
						} else if (index == 10) {
							if (data != null) {
								neftReconcilData.setReturnReason(data);
							}
						} else if (index == 11) {
							if (data != null) {
								neftReconcilData.setDealerCode(data);
							}
						} else if (index == 12) {
							if (data != null) {
								neftReconcilData.setDealerName(data);
							}
						} else if (index == 13) {
							if (data != null && !data.equals("Pin Code") && !data.isEmpty()) {
								neftReconcilData.setPinCode(Long.valueOf(data));
							}
						} else if (index == 14) {
							if (data != null) {
								neftReconcilData.setRegionName(data);
							}
						} else if (index == 15) {
							if (data != null) {
								neftReconcilData.setDistrict(data);
							}
						} else if (index == 16) {
							if (data != null) {
								neftReconcilData.setLocation(data);
							}
						} else if (index == 17) {
							if (data != null) {
								neftReconcilData.setAdditionalField1(data);
							}
						} else if (index == 18) {
							if (data != null) {
								neftReconcilData.setAdditionalField2(data);
							}
						} else if (index == 19) {
							if (data != null) {
								neftReconcilData.setAdditionalField3(data);
							}
						} else if (index == 20) {
							if (data != null) {
								neftReconcilData.setAdditionalField4(data);
							}
						} else if (index == 21) {
							if (data != null) {
								neftReconcilData.setAdditionalField5(data);
							}
						} else if (index == 22) {
							if (data != null) {
								neftReconcilData.setAdditionalField6(data);
							}
						} else if (index == 23) {
							if (data != null) {
								neftReconcilData.setAdditionalField7(data);
							}
						} else if (index == 24) {
							if (data != null) {
								neftReconcilData.setAdditionalField8(data);
							}
						} else if (index == 25) {
							if (data != null) {
								neftReconcilData.setAdditionalField9(data);
							}
						} else if (index == 26) {
							if (data != null) {
								neftReconcilData.setAdditionalField10(data);
							}
						} else if (index == 27) {
							if (data != null && !data.equals("Credit Account Number") && !data.isEmpty()) {
								neftReconcilData.setCreditAccountNumber(Long.valueOf(data));
							}
						}

						if (index < 28) {
							index++;
						}
					}
					index = 0;
					neftReconcilList.add(neftReconcilData);

				}
			}		
			
			if (!neftReconcilList.isEmpty()) {
				neftReconcilList.remove(0);
				neftReconcilList.forEach(waterBillData -> {				   
	                                updateWaterBillThroughNeftData(waterBillData,uniqueRecords);	                           

				});
				/*
				 * int c=0; for(NeftReconcillationDTO dto:neftReconcilList) {
				 * updateWaterBillThroughNeftData(dto); c++; if(c==3) { throw new
				 * FrameworkException("My Exception Please Check RollBack"); } }
				 */
			}

		} catch (Exception e) {

			LOGGER.error("exception occured while saving NEFT CSV file", e);
			throw new FrameworkException(e);

		}
		return neftReconcilList;
	}

	@Override
	@Transactional
	@POST
	@Path("/saveReconcillationData")
    public NeftReconcillationResponseDTO updateWaterBillThroughNeftData(@RequestBody NeftReconcillationDTO waterBillData, Set<String> uniqueResults) {

        NeftReconcillationResponseDTO responseDto = new NeftReconcillationResponseDTO();
        boolean validation = csvValidation(waterBillData, responseDto);
        if (validation) {
            responseDto.setStatus(MainetConstants.AccountBillEntry.SUCCESS);
            if (waterBillData.getAbmNeftDateTime() != null && !waterBillData.getAbmNeftDateTime().isEmpty()) {
                String dateTime = waterBillData.getAbmNeftDateTime();
                if (dateTime != null && !dateTime.contains("-") && !dateTime.contains("/")) {
                    StringBuilder neftDateTime = new StringBuilder();
                    String date = dateTime.substring(0, 8);
                    StringBuilder neftDate = new StringBuilder(date);
                    String month = neftDate.substring(0, 2);
                    String day = neftDate.substring(2, 4);
                    String year = neftDate.substring(4, 8);
                    neftDateTime.append(month.toString() + "/").append(day.toString() + "/").append(year.toString());
                    waterBillData.setAbmNeftDateTime(neftDateTime.toString());
                } else if (dateTime != null && dateTime.contains("-")) {
                    waterBillData.setAbmNeftDateTime(dateTime.replace("-", "/"));
                }
            }
            List<String> ccnNUmList = saveNeftDataFromCsv(waterBillData,uniqueResults);
            if (ccnNUmList != null) {
                List<TbWtCsmrInfoEntity> ccnMasterList = newWaterRepository
                        .fetchConnectionDetailsForMultipleCcnNums(ccnNUmList);
                if (!ccnMasterList.isEmpty()) {
                    for (TbWtCsmrInfoEntity ccnData : ccnMasterList) {
                        setChallanDToandSaveChallanData(ccnData, waterBillData, responseDto);
                    }
                }
            }
        } else {
            responseDto.setStatus("FAILED");
        }
        return responseDto;
    }

	private boolean csvValidation(NeftReconcillationDTO waterBillData, NeftReconcillationResponseDTO responseDto) {
		boolean status = true;
		if (waterBillData.getAbmNeftBankAccNo() == null) {
			responseDto.setErrorMessage("Bank Account number cant be empty");
			status = false;
		}
		if (waterBillData.getAbmNeftUtrNo() == null) {
			responseDto.setErrorMessage("Unique Reference Number cant be empty");
			status = false;
		}
		if (waterBillData.getAbmNeftCollAmnt() == null || waterBillData.getAbmNeftCollAmnt().doubleValue() == 0d) {
			responseDto.setErrorMessage("Collection amount should not be Zero");
			status = false;
		}
		return status;
	}

	@Transactional
	private void setChallanDToandSaveChallanData(final TbWtCsmrInfoEntity ccnData,
			final NeftReconcillationDTO neftDetailInfo, NeftReconcillationResponseDTO responseDto) {

		Organisation org = new Organisation();
		org.setOrgid(ccnData.getOrgId());

		CommonChallanDTO offline = new CommonChallanDTO();
		offline.setAmountToPay(String.valueOf(neftDetailInfo.getAbmNeftCollAmnt()));
		if (neftDetailInfo.getAbmNeftDateTime() != null && !neftDetailInfo.getAbmNeftDateTime().isEmpty()) {
			offline.setManualReeiptDate(Utility.stringToDate(neftDetailInfo.getAbmNeftDateTime()));
		}
		// fetching bill List..
		fetchingBillList(ccnData, offline);

		List<Employee> employeeList = newWaterRepository.getEmployeeDataByEmpLoginName(MainetConstants.Water.NEFT);
		Employee employee = employeeList.get(0);

		offline.setEmailId(ccnData.getCsEmail());
		offline.setApplicantName(ccnData.getCsName());
		offline.setChallanServiceType(MainetConstants.CHALLAN_RECEIPT_TYPE.REVENUE_BASED);
		offline.setDocumentUploaded(false);
		offline.setUniquePrimaryId(String.valueOf(ccnData.getCsIdn()));
		offline.setOrgId(ccnData.getOrgId());
		offline.setUserId(employee.getEmpId());
		offline.setLangId(1);
		offline.setLgIpMac(employee.getEmppiservername());
		offline.setLoggedLocId(employee.getTbLocationMas().getLocId());
		offline.setApplNo(0L);
		offline.setMultipleReciptFlag(MainetConstants.SUCCESS);
		FinancialYear finYr = iFinancialYear.getFinYrByDate(new Date());

		offline.setFaYearId(String.valueOf(finYr.getFaYear()));
		offline.setFinYearStartDate(finYr.getFaFromDate());
		offline.setFinYearEndDate(finYr.getFaToDate());

		offline.setEmpType(employee.getEmplType());
		offline.setMobileNumber(String.valueOf(ccnData.getAddress().getCsPhoneNo()));

		Long modeId = CommonMasterUtility.getValueFromPrefixLookUp(MainetConstants.FlagN, "PAY", org).getLookUpId();
		// modeDto.setPayModeIn(modeId);
		// modeDto.setAmount(this.getPayAmount().longValue());
		CommonChallanPayModeDTO multiMode = new CommonChallanPayModeDTO();
		multiMode.setPayModeIn(modeId);
		if (neftDetailInfo.getAbmNeftCollAmnt() != 0d) {
			multiMode.setAmount(neftDetailInfo.getAbmNeftCollAmnt());
		}
		// offline.getMultiModeList().get(0).setPayModeIn(modeId);
		// offline.getMultiModeList().get(0).setAmount(neftDetailInfo.getAbmNeftCollAmnt());
		offline.getMultiModeList().add(multiMode);
		/*
		 * final Long paymentMode = CommonMasterUtility.getValueFromPrefixLookUp(
		 * PrefixConstants.PRIFIX_CODE.PAY_AT_ULB_COUNTER,
		 * PrefixConstants.PRIFIX.ONLINE_OFFLINE) .getLookUpId();
		 * offline.setOflPaymentMode(paymentMode);
		 */

		Long lookUpId = departmentService.getDepartmentIdByDeptCode(MainetConstants.WATER_DEPARTMENT_CODE);
		if (lookUpId != null) {
			offline.setDeptId(lookUpId);
		}
		ChallanReceiptPrintDTO rcpts = iChallanService.savePayAtUlbCounter(offline);

		/*
		 * rcpts.getRecptIdAndNum().forEach((key,value)->{ multipleReceiptId=value; });
		 */
		String rcptId = "";
		if (!rcpts.getRecptIdAndNum().isEmpty()) {
			Map.Entry<String, String> multipleReceiptId = rcpts.getRecptIdAndNum().entrySet().iterator().next();
			if (multipleReceiptId.getValue() != null
					&& multipleReceiptId.getValue().equals(MainetConstants.CLICK_FOR_RECEIPT))
				rcptId = multipleReceiptId.getKey();
		}
		// remove last comma in receiptid
		if (rcptId != null && !rcptId.isEmpty() && rcptId.endsWith(MainetConstants.operator.COMA)) {
			rcptId = rcptId.substring(0, rcptId.length() - 1);
		}

		// TbServiceReceiptMasEntity serviceReceipt =
		// iChallanService.updateDataAfterPayment(offline);
		updateNeftCollection(MainetConstants.FlagY, rcptId, ccnData.getCsCcn(),rcptId);
		// responseDto.setRcptNum(serviceReceipt.getRmRcptno());
	}

	private void fetchingBillList(TbWtCsmrInfoEntity ccnData, CommonChallanDTO offline) {
		SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MMM-yyyy");
		Date abhayYojnaStartDate = null;
		Date abhayYojnaEndDate = null;
		List<TbBillMas> billMasList = new ArrayList<>();
		TbBillMas bill = new TbBillMas();
		double abhayYojnaPaidAmt = 0d;
		double abhayYojnaExemtedAmt = 0d;
		offline.setBillMasList(new ArrayList<>());
		List<TbBillMas> billList = billGenerationService.getBillMasterListByCsidn(ccnData.getCsCcn(),
				ccnData.getOrgId());

		SchemeMasterDto schemeMasterDto = iSchemeMastercommonService.getSchemeActiveByASchemeCodeAndCurrentDate(
				new Date(), MainetConstants.CommonSchemeMaster.ABHAY_YOJNA, ccnData.getOrgId());

		if (billList == null || billList.isEmpty()) {
			TbBillMas bills = new TbBillMas();
			if (ccnData.getCsName() != null && !ccnData.getCsName().isEmpty()) {
				bills.setCsName(ccnData.getCsName());
			}
			if (ccnData.getCsIdn() != null) {
				bills.setCsIdn(ccnData.getCsIdn());
			}
			bills.setCcnNum(ccnData.getCsCcn());
			bills.setBmTotalOutstanding(0d);
			bills.setBmEntryFlag(MainetConstants.FlagY);
			offline.getBillMasList().add(bills);

		} else {
			bill = billList.get(0);
			// Check whether supplementary bill of dishonor charges is not pending
			List<String> suppBillIds = iReceivableDemandEntryService.getPendingSuppBillNoByRefNumAndRefFlag(
					bill.getCsIdn().toString(), ccnData.getOrgId(), MainetConstants.FlagD);
			offline.setBillMasList(billList);

			if (bill.getFifo() != null && bill.getFifo().equals(MainetConstants.FlagY)) {
				double sum = 0d;
				for (TbBillMas sumOfOutStanding : offline.getBillMasList()) {
					sum = sum + sumOfOutStanding.getBmTotalOutstanding();
					// by Apurva
					// in case of more then 6 bills(more then one receipt) total demand should be
					// the outstanding amount of 6 bills
					sumOfOutStanding.setTotalOutstandingCal(sumOfOutStanding.getBmTotalOutstanding());
				}
				offline.setTotalDemandAmnt(sum);
			} else {
				for (TbBillMas billMasEach : offline.getBillMasList()) {
					billMasEach.setTotalOutstandingCal(billMasEach.getBmTotalOutstanding());
				}
			}

			try {
				if (schemeMasterDto != null && schemeMasterDto.getFromDateStr() != null
						&& schemeMasterDto.getToDateStr() != null) {
					abhayYojnaStartDate = dateFormat.parse(schemeMasterDto.getFromDateStr());
					abhayYojnaEndDate = dateFormat.parse(schemeMasterDto.getToDateStr());
				}
			} catch (ParseException e) {
				LOGGER.error("Problem In Abhay Yojna Start And End Date: ", e);
			}

			// Apurva has Written this code for bill payment And Jagadeesh have copied from
			// there

			if (bill.isAbhayYojnaActive() && abhayYojnaStartDate != null && abhayYojnaEndDate != null
					&& (offline.getManualReeiptDate().after(abhayYojnaStartDate)
							|| offline.getManualReeiptDate().equals(abhayYojnaStartDate))
					&& (offline.getManualReeiptDate().before(abhayYojnaEndDate))
					|| offline.getManualReeiptDate().equals(abhayYojnaEndDate)) {

				for (TbBillMas billMasEach : offline.getBillMasList()) {
					billMasEach
							.setExemtedAmount(billMasEach.getBmTotalOutstanding() - billMasEach.getBmTotalBalAmount());
					abhayYojnaPaidAmt += billMasEach.getBmTotalBalAmount();
					abhayYojnaExemtedAmt += billMasEach.getExemtedAmount();
				}
				// this.setAbhayYojnaPaidAmount(BigDecimal.valueOf(abhayYojnaPaidAmt));
				// .setAbhayYojnaExemtedAmount(BigDecimal.valueOf(abhayYojnaExemtedAmt));

			}

		}
		/*if (MainetConstants.FlagN.equals(bill.getFifo()) && MainetConstants.FlagY.equals(bmass.getBmEntryFlag())
				&& bmass.getBmIdno() != 0l)*/

		for (TbBillMas bmass : offline.getBillMasList()) {
			if (bmass.getBmIdno() != 0l) {
				billMasList.add(bmass);
			} else if (MainetConstants.FlagY.equals(bill.getFifo()) && bmass.getBmIdno() != 0l) {
				billMasList.add(bmass);
			}

		}
		// Apurva has Written this code for bill payment And Jagadeesh have copied from
		// there
		if (bill.isAbhayYojnaActive() && abhayYojnaStartDate != null && abhayYojnaEndDate != null
				&& (offline.getManualReeiptDate().after(abhayYojnaStartDate)
						|| offline.getManualReeiptDate().equals(abhayYojnaStartDate))
				&& (offline.getManualReeiptDate().before(abhayYojnaEndDate))
				|| offline.getManualReeiptDate().equals(abhayYojnaEndDate)) {

			if (abhayYojnaPaidAmt != 0d && abhayYojnaExemtedAmt != 0d && abhayYojnaExemtedAmt > 0d) {
				if (offline.getAmountToPay() != null && Double.valueOf(offline.getAmountToPay()) >= abhayYojnaPaidAmt) {
					double payAmount = Double.valueOf(offline.getAmountToPay()) + abhayYojnaExemtedAmt;
					offline.setAmountToPay(String.valueOf(payAmount));
					LOGGER.error("abhay yojna is active and payAmount is: " + offline.getAmountToPay());// need to
																										// remove after
																										// testing

					CommonChallanPayModeDTO rebateDto = new CommonChallanPayModeDTO();
					Long payModeId = CommonMasterUtility.lookUpIdByLookUpCodeAndPrefix(
							PrefixConstants.PaymentMode.REBATE, PrefixConstants.LookUpPrefix.PAY_AT_COUNTER,
							(ccnData.getOrgId()));
					rebateDto.setPayModeIn(payModeId);
					rebateDto.setAmount(abhayYojnaExemtedAmt);
					LOGGER.error("rebate amount set in mode: " + rebateDto.getAmount());// need to remove after testing
					offline.setRebateMode(rebateDto);
					billMasList.forEach(eachBillMas -> {
						eachBillMas.setBillAbhayYojna(MainetConstants.FlagY);
						eachBillMas.setBmToatlRebate(eachBillMas.getExemtedAmount());
					});
				}
			}
		}
		offline.setBillMasList(billMasList);
	}

	@Override
	public boolean checkNeftCsvUpload(String csvName) {
		Long countCsv = newWaterRepository.checkNeftCsvUpload(csvName);
		boolean checkCsvUploadFlag = true;
		if (countCsv > 0l) {
			checkCsvUploadFlag = false;
		}
		return checkCsvUploadFlag;
	}

	@Override
	public boolean checkPaymentGatewayCsvUpload(String csvName) {
		Long countCsv = newWaterRepository.checkPaymentGatewayCsvUpload(csvName);
		boolean checkCsvUploadFlag = true;
		if (countCsv > 0l) {
			checkCsvUploadFlag = false;
		}
		return checkCsvUploadFlag;
	}
	
	
    @Override
    @Transactional
    public void readNeftfileAndAutoImport() {
        LOGGER.error("Inside a method readNeftfileAndAutoImport");
        /* if (MainetConstants.FlagY.equals(session.getMessage("cronExpression.schedular.enable"))) { */
        importCsvFilesFromServer();
        /*CoromandelEncUtility.decryptCORPFile(ApplicationSession.getInstance().getMessage("encrypt.file.read.url"),
                ApplicationSession.getInstance().getMessage("decrypt.file.write.url"),
                ApplicationSession.getInstance().getMessage("privateKeyFileLoc"));*/
        decryptCsvFilesFromServer();
        moveEncryptedFile();
        updatedTransactionFromDecryptedCsv();
        LOGGER.error("End of method readNeftfileAndAutoImport");
    }

    private void updatedTransactionFromDecryptedCsv() {
        ApplicationSession session = ApplicationSession.getInstance();
        String fileReadFolder = session.getMessage("decrypt.file.write.url");
        final String fileDestinationFolder = session.getMessage("filBackup.url");
        LOGGER.error("Inside a method updatedTransactionFromDecryptedCsv ----> file read folder : " + fileReadFolder + " ----- destination folder : "+fileDestinationFolder);
        File directoryPath = new File(fileReadFolder);
        // List of all files and directories
        File filesList[] = directoryPath.listFiles();
        Long lines = 0l;
        Set<String> uniqueRecords = new HashSet<>();
        for (File file : filesList) {
            final String csvType = "NEW CSV";
            String sourceFileName = file.getPath();
            final String fileName = file.getName();
            LOGGER.error(" Csv File name is " + fileName);
            List<NeftReconcillationDTO> neftReconcilList = null;
            // String DestinationfileName[]=sourceFileName.split(fileReadFolder, fileReadFolder.length()-1);
            if (!(fileName.contains("#"))) {
                Long fileCount = newWaterRepository.checkNeftCsvUpload(fileName);
                java.nio.file.Path sourcepath = Paths.get(sourceFileName);
                try {
                    lines = Files.lines(sourcepath).count();
                    lines = lines - 1l;
                } catch (IOException e1) {
                    e1.printStackTrace();
                }
                
                List<Employee> employeeList = newWaterRepository
                        .getEmployeeDataByEmpLoginName(MainetConstants.Water.NEFT);
                Employee employee = employeeList.get(0);
                try {
                    neftReconcilList = readCsvFileToDTO(file, employee, csvType,uniqueRecords);
                    List<NeftReconcillationDTO> errorList = neftReconcilList.stream().filter(neft -> neft.getErrorMessage() != null).collect(Collectors.toList());
                    if (!errorList.isEmpty()) {
                        LOGGER.error("Please Upload Valid Csv File name is." + fileName);
                    }
                } catch (Exception e) {
                    LOGGER.error("Error occured while updating csv transaction :" + e.getMessage());
                    sendSmsEmail(1L, employee.getEmpId(), session.getMessage("sbi.van.csv.support.emailIds"), fileName);
                }
              
                if (fileCount > 0)
                    LOGGER.error(" Csv File name is " + fileName + " and imported file count in Data base : " + fileCount
                            + " file line count :" + lines);
                /* if (fileCount > 0 && lines == fileCount) { */
                String filePath = fileDestinationFolder + MainetConstants.FILE_PATH_SEPARATOR
                        + Utility.dateToString(new Date(), MainetConstants.DATE_FORMAT_UPLOAD)
                        + MainetConstants.FILE_PATH_SEPARATOR + fileName;
                try {
                    File orgFile = new File(filePath);
                    if (!orgFile.exists()) {
                        java.nio.file.Path destinationepath = Paths.get(filePath);
                        Files.createDirectories(destinationepath);
                        Files.move(sourcepath, destinationepath, StandardCopyOption.REPLACE_EXISTING);
                    } else {
                        file.delete();// deleting file from source folder which are already exist
                    }
                } catch (IOException e) {
                    LOGGER.error("File already present in folder :" + e.getMessage());
                }
            }

        }
        
    }

    private void importCsvFilesFromServer() {
        JSch jsch = new JSch();
        Session jschSession = null;
        ChannelSftp channelSftp = null;

        try {
            ApplicationSession session = ApplicationSession.getInstance();
            jschSession = jsch.getSession(session.getMessage("sbi.van.server.userName"),
                    session.getMessage("sbi.van.server.IpAddress"),
                    Integer.parseInt(session.getMessage("sbi.van.server.port")));
            jschSession.setPassword(session.getMessage("sbi.van.server.password"));
            jschSession.setConfig("PreferredAuthentications", "publickey,keyboard-interactive,password");
            jschSession.setConfig("StrictHostKeyChecking", session.getMessage("sbi.van.strict.host.key.checking"));

            LOGGER.error("Trying to connect jsch session...");
            jschSession.connect(10000);
            LOGGER.error("jsch connected.");

            Channel sftp = jschSession.openChannel("sftp");
            sftp.connect(5000);
            channelSftp = (ChannelSftp) sftp;
            LOGGER.error("sftp connected.");
            
            // Current Date formatter
            SimpleDateFormat sdf = new SimpleDateFormat(MainetConstants.YYYYMMDD);            
            String currentDate = sdf.format(new Date());
            
            // Previous date
            Calendar cal = Calendar.getInstance();
            cal.add(Calendar.DATE, -1);            
            String previousDate = sdf.format(cal.getTime());
            
            String csvFileNames = MainetConstants.operator.FORWARD_SLACE
                    + session.getMessage("sbi.van.csv.file.name")
                    + currentDate
                    + MainetConstants.AMPERSAND + MainetConstants.CSV_FILE_EXTENTION;
            
            String previousDayCsvFileNames = MainetConstants.operator.FORWARD_SLACE
                    + session.getMessage("sbi.van.csv.file.name")
                    + previousDate
                    + MainetConstants.AMPERSAND + MainetConstants.CSV_FILE_EXTENTION;
            
            channelSftp.get(csvFileNames, session.getMessage("encrypt.file.read.url"));
            LOGGER.error("Fetching files for current date: " + currentDate);
            // Fetching files for previous date
            channelSftp.get(previousDayCsvFileNames, session.getMessage("encrypt.file.read.url"));
            LOGGER.error("Fetching files for previous date: " + previousDate);
            
            LOGGER.error("Files moved from sftp completed successfully.");
            
        } catch (JSchException | SftpException e) {
            LOGGER.error("Exception occurred while importing csv file from server: " + e.getMessage(), e);
        } finally {
            if (channelSftp != null && channelSftp.isConnected()) {
                channelSftp.exit();
            }
            if (jschSession != null && jschSession.isConnected()) {
                jschSession.disconnect();
            }
        }
    }
    
    private void decryptCsvFilesFromServer() {
        LOGGER.error("Inside method of decryptCsvFilesFromServer");
        BufferedReader reader = null;
        Process process = null;
        try {
            File location = new File(ApplicationSession.getInstance().getMessage("upload.physicalPath"));
            LOGGER.error("location to execute command " + location);
            ProcessBuilder processBuilder = new ProcessBuilder();
            processBuilder.directory(location);
            processBuilder.redirectErrorStream(true);
           // Runtime rt = Runtime.getRuntime();
            if (isWindows) {
                LOGGER.error("Windows system");
                //Runtime.getRuntime().exec(new String[]{"cmd.exe","/c","START CMD /C java -jar D:\\filenet\\SBFileEncDecUtil.jar"});              
                processBuilder.command("cmd.exe", "/c", "java -jar " +ApplicationSession.getInstance().getMessage("sbi.van.server.utility.jar.name"));
            } else {
                LOGGER.error("Linux system");
               // processBuilder.command("/bin/sh", "-c", "java -jar " + ApplicationSession.getInstance().getMessage("sbi.van.server.utility.jar.name"));      
                processBuilder.command("/bin/sh", "-c", "java -cp /opt/service/filenet/SBI Test");  
            }
           process = processBuilder.start();
          // Read the output (combined output and error) of the process
          reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
          String line;
          while ((line = reader.readLine()) != null) {
              LOGGER.error(line);
          }
          // Check the exit value of the process
          int exitCode = process.waitFor();
          LOGGER.error("Process exited with code: " + exitCode);
          LOGGER.error("Utility jar executed sucessfully");         
        } catch (Exception e) {
            LOGGER.error("Error occured while decrypting csv files received from SBI Server" + e);
            }finally {
                if (reader != null) {
                    try {
                        reader.close();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
                if (process != null) {
                    process.destroy();
                }
            }
        LOGGER.error("End of method decryptCsvFilesFromServer");
    }

    private void moveEncryptedFile() {
        try {
            LOGGER.error("trying to move file");
            java.nio.file.Path sourceDirectory = Paths.get(
                    ApplicationSession.getInstance().getMessage("encrypt.file.read.url") + MainetConstants.FILE_PATH_SEPARATOR);
            java.nio.file.Path destinationDirectory = Paths
                    .get(ApplicationSession.getInstance().getMessage("fileread.url") + MainetConstants.FILE_PATH_SEPARATOR
                            + Utility.dateToString(new Date(), MainetConstants.DATE_FORMAT_UPLOAD)
                            + MainetConstants.FILE_PATH_SEPARATOR);
            try {
                Files.walk(sourceDirectory)
                        .filter(Files::isRegularFile)
                        .forEach(sourceFile -> {
                            try {
                                java.nio.file.Path destinationFile = destinationDirectory
                                        .resolve(sourceDirectory.relativize(sourceFile));
                                if (Files.exists(destinationFile)) {
                                    Files.delete(sourceFile);
                                    LOGGER.info("Deleted source file: " + sourceFile + " as file already exists in destination.");
                                } else {
                                    Files.createDirectories(destinationFile.getParent());
                                    Files.move(sourceFile, destinationFile, StandardCopyOption.REPLACE_EXISTING);
                                    LOGGER.info("Moved file successfully: " + sourceFile + " to " + destinationFile);
                                }
                            } catch (IOException e) {
                                LOGGER.error("Error processing file: " + sourceFile + " - " + e.getMessage());
                            }
                        });
            } catch (IOException e) {
                LOGGER.error("Error walking through the source directory: " + sourceDirectory + " - " + e.getMessage());
                LOGGER.error("Error occured while moving files");
            }
        } catch (Exception e) {
            LOGGER.error("Error occured while moving files");
        }

    }

    private void sendSmsEmail(Long orgId, Long empId,String emailIds,String refNo) {
        SMSAndEmailDTO dto = new SMSAndEmailDTO();
        Organisation org = new Organisation();
        org.setOrgid(orgId);
        dto.setEmail(emailIds);
        dto.setLangId(MainetConstants.DEFAULT_LANGUAGE_ID);
        dto.setDeptShortCode(MainetConstants.DEPT_SHORT_NAME.WATER);
        dto.setOrgId(orgId);
        dto.setUserId(empId);
        dto.setReferenceNo(refNo);
        String menuURL = "NeftReconcillation.html";
        String type = PrefixConstants.SMS_EMAIL_ALERT_TYPE.TASK_NOTIFICATION;       
        ismsAndEmailService.sendEmailSMS(MainetConstants.DEPT_SHORT_NAME.WATER, menuURL, type, dto, org,
                dto.getLangId());
    }
    
    
    @Override
    @Transactional
    public void readNeftfileAndManualImport(Date date) {
        LOGGER.error("Inside a method readNeftfileAndManualImport");
        JSch jsch = new JSch();
        Session jschSession = null;
        ChannelSftp channelSftp = null;

        try {
            ApplicationSession session = ApplicationSession.getInstance();
            jschSession = jsch.getSession(session.getMessage("sbi.van.server.userName"),
                    session.getMessage("sbi.van.server.IpAddress"),
                    Integer.parseInt(session.getMessage("sbi.van.server.port")));
            jschSession.setPassword(session.getMessage("sbi.van.server.password"));
            jschSession.setConfig("PreferredAuthentications", "publickey,keyboard-interactive,password");
            jschSession.setConfig("StrictHostKeyChecking", session.getMessage("sbi.van.strict.host.key.checking"));

            LOGGER.error("Trying to connect jsch session...");
            jschSession.connect(10000);
            LOGGER.error("jsch connected.");

            Channel sftp = jschSession.openChannel("sftp");
            sftp.connect(5000);
            channelSftp = (ChannelSftp) sftp;
            LOGGER.error("sftp connected.");
            
            // Current Date formatter
            SimpleDateFormat sdf = new SimpleDateFormat(MainetConstants.YYYYMMDD);            
            String currentDate = sdf.format(date);
            
            String csvFileNames = MainetConstants.operator.FORWARD_SLACE
                    + session.getMessage("sbi.van.csv.file.name")
                    + currentDate
                    + MainetConstants.AMPERSAND + MainetConstants.CSV_FILE_EXTENTION;            
            channelSftp.get(csvFileNames, session.getMessage("encrypt.file.read.url"));
            LOGGER.error("Fetching files for current date: " + currentDate);

            LOGGER.error("Files moved from sftp completed successfully.");
            
        } catch (JSchException | SftpException e) {
            LOGGER.error("Exception occurred while importing csv file from server: " + e.getMessage(), e);
        } finally {
            if (channelSftp != null && channelSftp.isConnected()) {
                channelSftp.exit();
            }
            if (jschSession != null && jschSession.isConnected()) {
                jschSession.disconnect();
            }
        }
        decryptCsvFilesFromServer();
        moveEncryptedFile();
        updatedTransactionFromDecryptedCsv();
        LOGGER.error("End of method readNeftfileAndManualImport");
    }
}
