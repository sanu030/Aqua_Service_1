package com.abm.mainet.water.service;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

import javax.jws.WebMethod;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.water.dao.NewWaterRepository;
import com.abm.mainet.water.domain.PaymentGateWayReconcillationCsvEntity;
import com.abm.mainet.water.dto.PaymentGateWayReconcillationCsvDTO;

@Primary
@Service
public class PaymentGateWayReconcillationCsvServiceImpl implements PaymentGateWayReconcillationCsvService {

	@Autowired
	private NewWaterRepository newWaterRepository;

	private static final Logger LOGGER = LoggerFactory.getLogger(PaymentGateWayReconcillationCsvServiceImpl.class);

	@Transactional
	@Override
	@WebMethod(exclude = true)
	public List<PaymentGateWayReconcillationCsvDTO> readCsvFileToDTO(File file, Employee employee) {
		List<PaymentGateWayReconcillationCsvDTO> pGatewayReconcilList = null;
		try {
			BufferedReader reader = new BufferedReader(new FileReader(file));
			// final String fileName = file.getName();
			String line = null;
			Scanner scanner = null;
			int index = 0;
			pGatewayReconcilList = new ArrayList<>();

			while ((line = reader.readLine()) != null) {
				PaymentGateWayReconcillationCsvDTO pGatewayReconcilData = new PaymentGateWayReconcillationCsvDTO();
				scanner = new Scanner(line);
				scanner.useDelimiter(",");
				while (scanner.hasNext()) {
					String data = scanner.next();
					final String fileName = file.getName();
					pGatewayReconcilData.setPaymentGatewayFileName(fileName);
					if (index == 0) {
						if (data != null && !data.equals("Sr No") && !data.isEmpty()) {
							pGatewayReconcilData.setSrNo(Long.valueOf(data));
							;
						}
					} else if (index == 1) {
						if (data != null) {
							pGatewayReconcilData.setBank(data);
							;
						}
					} else if (index == 2) {
						if (data != null) {
							pGatewayReconcilData.setTransactionDateTime(data);
						} else {
							pGatewayReconcilData.setErrorMessage("Please Upload Valid Csv File.");
							break;
						}
					} else if (index == 3) {
						if (data != null) {
							pGatewayReconcilData.setPrnNo(data);
						} else {
							pGatewayReconcilData.setErrorMessage("Please Upload Valid Csv File.");
							break;
						}
					} else if (index == 4) {
						if (data != null) {
							pGatewayReconcilData.setBankRefNo(data);
						}else {
							pGatewayReconcilData.setErrorMessage("Please Upload Valid Csv File.");
							break;
						}
					} else if (index == 5) {
						if (data != null) {
							if (!data.equals("transactionAmnt") && !data.isEmpty()) {
								pGatewayReconcilData.setTransactionAmnt(Double.valueOf(data));
							}
						} else {
							pGatewayReconcilData.setErrorMessage("Please Upload Valid Csv File.");
							break;
						}
					}
					if (index < 8) {
						index++;
					}

				}
				index = 0;
				pGatewayReconcilList.add(pGatewayReconcilData);

			}

			reader.close();
			if (!pGatewayReconcilList.isEmpty()) {
				pGatewayReconcilList.remove(0);

				pGatewayReconcilList.forEach(waterBillData -> {
					
				boolean validation = csvValidation(waterBillData);
                 
				if(validation) {
					savePaymentgatewayRecDataFromCsv(waterBillData);
				}
				});

			}

		} catch (Exception e) {

			LOGGER.error("exception occured while saving Payment GateWay Reconcillation CSV file", e);
			throw new FrameworkException(e);

		}
		return pGatewayReconcilList;
	}
	
	private boolean csvValidation(PaymentGateWayReconcillationCsvDTO waterBillData) {
		boolean status = true;
		if (waterBillData.getBankRefNo() == null) {
			waterBillData.setErrorMessage("Bank Ref NO  cant be empty");
			status = false;
		}
		if (waterBillData.getPrnNo() == null) {
			waterBillData.setErrorMessage("Bank PrnNo  Number cant be empty");
			status = false;
		}
		if (waterBillData.getBank() == null) {
			waterBillData.setErrorMessage("Bank can't be empty");
			status = false;
		}
		if (waterBillData.getTransactionAmnt() == null || waterBillData.getTransactionAmnt().doubleValue() == 0d) {
			waterBillData.setErrorMessage("Collection amount should not be Zero");
			status = false;
		}
		
		
		if(waterBillData.getTransactionDateTime()== null || waterBillData.getTransactionDateTime().isEmpty() )
		{
			waterBillData.setErrorMessage("Transaction Date can't be empty");
			status = false;
		}
		return status;
	}

	private void savePaymentgatewayRecDataFromCsv(PaymentGateWayReconcillationCsvDTO waterBillData) {
		// TODO Auto-generated method stub
		PaymentGateWayReconcillationCsvEntity entity = null;

		entity = new PaymentGateWayReconcillationCsvEntity();
		BeanUtils.copyProperties(waterBillData, entity);
		entity.setDateTime(new Date());
		entity.setAbmPgrcsvIsdone(MainetConstants.FlagN);

		if (waterBillData.getTransactionDateTime() != null && !waterBillData.getTransactionDateTime().isEmpty()) {
			String date = waterBillData.getTransactionDateTime();
			entity.setAbmPgrcsvDatetime(date.replace("/", "-"));
		}
	/*	boolean validate =checkPaymentGatewayCsvDuplicateData(waterBillData.getPrnNo());*/
		
		newWaterRepository.savePaymentGatewayReconcill(entity);
	
	}
	
	@Override
	public boolean checkPaymentGatewayCsvDuplicateData(String prnNo) {
		Long countCsv = newWaterRepository.checkPaymentGatewayCsvDuplicateData(prnNo);
		boolean checkCsvUploadFlag = true;
		if (countCsv > 0l) {
			checkCsvUploadFlag = false;
		}
		return checkCsvUploadFlag;
	}
}
