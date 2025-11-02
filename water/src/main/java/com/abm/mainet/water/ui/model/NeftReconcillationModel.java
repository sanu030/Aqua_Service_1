package com.abm.mainet.water.ui.model;

import java.io.File;
import java.io.Serializable;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.dto.CommonChallanDTO;
import com.abm.mainet.common.integration.dms.fileUpload.FileUploadUtility;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.dto.NeftReconcillationDTO;
import com.abm.mainet.water.service.NeftReconcillService;

@Primary @Component
@Scope("session")
public class NeftReconcillationModel extends AbstractFormModel implements
        Serializable {

    /**
     * 
     */
    private static final long serialVersionUID = 8972051656685486673L;
    @Autowired
    DepartmentService departmentService;
    @Autowired
    NeftReconcillService neftReconcillService;
    private String csvType;
    

  
    private CommonChallanDTO offlineDTO = new CommonChallanDTO();
    private NeftReconcillationDTO neftReconcilFile;

    public boolean saveForm() {
    		Map.Entry<Long, Set<File>> entry;
    	  final Set<File> set;
    	  File file = null;
    	  String csvFileName = null;
       if (FileUploadUtility.getCurrent().getFileMap().isEmpty()) {
                addValidationError(getAppSession().getMessage("water.upload.file"));
            }else {
            	entry  = FileUploadUtility.getCurrent().getFileMap().entrySet().iterator().next();
                set = entry.getValue();
                file = set.iterator().next();
                csvFileName=file.getName();
            }
       if(neftReconcilFile.getCsvType()==0) {
    	   addValidationError("Please Select CSV Type.");
       }
       if(csvFileName!=null && !csvFileName.isEmpty()) {
    	   if(!neftReconcillService.checkNeftCsvUpload(csvFileName)){
    		   addValidationError("CSV Already Uploaded!!!");
    	   }
       }  
            if (hasValidationErrors()) {
                return false;
            }
            
         
             final Organisation organisation = UserSession.getCurrent().getOrganisation();
             final String csvType  = CommonMasterUtility.getNonHierarchicalLookUpObject(neftReconcilFile.getCsvType(), organisation).getLookUpDesc();
				
            List<NeftReconcillationDTO>   neftReconcilList =   neftReconcillService.readCsvFileToDTO(file,UserSession.getCurrent().getEmployee(),csvType,new HashSet<>());
            
            List<NeftReconcillationDTO> errorList = neftReconcilList.stream().filter(neft->neft.getErrorMessage()!=null).collect(Collectors.toList());
            	 
            if(!errorList.isEmpty()) {
            	addValidationError("Please Upload Valid Csv File.");
            	return false;
            }
            	
         
          
          /*  
            for (NeftReconcillationDTO neftDetailInfo : neftReconcilList) {
                if (neftDetailInfo.getAbmNeftUtrNo().equals("UTR NO.")) {
                    continue;
                } else {
                    String accontNUm = neftDetailInfo.getAbmNeftBankAccNo();
                    String ccnNum = accontNUm.substring(10, accontNUm.length());
                    StringBuilder ccnNumberUpdate = new StringBuilder(ccnNum);
                    if (ccnNum.charAt(2) == '1') {
                        ccnNumberUpdate.setCharAt(2, '@');
                    } else if (ccnNum.charAt(2) == '0') {
                        ccnNumberUpdate.setCharAt(2, '$');
                    }
                    TbWtCsmrInfoEntity ccnData = neftReconcillService.getcsmrInfoByCcnNUm(ccnNumberUpdate.toString());
                    if (ccnData != null) {
                        setChallanDToandSaveChallanData(offline, ccnData, neftDetailInfo);
                    }
                }
            }*/
        

        return true;
    }

    

    public NeftReconcillationDTO getNeftReconcilFile() {
        return neftReconcilFile;
    }

    public void setNeftReconcilFile(NeftReconcillationDTO neftReconcilFile) {
        this.neftReconcilFile = neftReconcilFile;
    }

    public CommonChallanDTO getOfflineDTO() {
        return offlineDTO;
    }

    public void setOfflineDTO(CommonChallanDTO offlineDTO) {
        this.offlineDTO = offlineDTO;
    }



	public String getCsvType() {
		return csvType;
	}
	public void setCsvType(String csvType) {
		this.csvType = csvType;
	}
    
    

}
