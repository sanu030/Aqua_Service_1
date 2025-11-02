package com.abm.mainet.water.scheduler;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.quartz.domain.QuartzSchedulerMaster;
import com.abm.mainet.water.dao.NewWaterRepository;
import com.abm.mainet.water.dto.NeftReconcillationDTO;
import com.abm.mainet.water.service.NeftReconcillService;

@Primary
@Service
public class CustomeFileAutoImportScheduler {
	
	private static final Logger LOGGER = Logger.getLogger(CustomeFileAutoImportScheduler.class);
	@Autowired
    NeftReconcillService neftReconcillService;
	
	@Autowired
	private NewWaterRepository newWaterRepository;


	  public void readAutofile(QuartzSchedulerMaster runtimeBean, List<Object> parameterList) {
		 String  fileReadFolder = ApplicationSession.getInstance().getMessage("fileread.url");
		 
	    	File directoryPath = new File(fileReadFolder);
	        //List of all files and directories
	        File filesList[] = directoryPath.listFiles();
	        Long lines = 0l;
	        Set<String> uniqueRecords = new HashSet<>();
	        for(File file : filesList) {
	        	  //final Organisation organisation = UserSession.getCurrent().getOrganisation();
	              final String csvType  ="NEW CSV"; //CommonMasterUtility.getNonHierarchicalLookUpObject(4239l, organisation).getLookUpDesc();
	              String sourceFileName = file.getPath();
	              final String fileName = file.getName();
	              LOGGER.error(" Csv File name is "+fileName );
	              List<NeftReconcillationDTO>   neftReconcilList=null;
		            // String DestinationfileName[]=sourceFileName.split(fileReadFolder, fileReadFolder.length()-1);
	              if(!(fileName.contains("#"))) {
		           Long fileCount =  newWaterRepository.checkNeftCsvUpload(fileName);
		           Path sourcepath = Paths.get(sourceFileName);
		           try {
					lines = Files.lines(sourcepath).count();
					lines=lines-1l;
				} catch (IOException e1) {
					e1.printStackTrace();
				}
		           if(fileCount==0) {
	               neftReconcilList =   neftReconcillService.readCsvFileToDTO(file,runtimeBean.getUserId(),csvType,uniqueRecords);
	               List<NeftReconcillationDTO> errorList = neftReconcilList.stream().filter(neft->neft.getErrorMessage()!=null).collect(Collectors.toList());	
	               if(!errorList.isEmpty()) {
	            	   LOGGER.error("Please Upload Valid Csv File name is."+fileName);
	               }
		           }
		           if(fileCount>0)
		           LOGGER.error(" Csv File name is "+fileName +" and imported file count in Data base : "+fileCount +" file line count :"+lines);
	           if(fileCount>0 && lines==fileCount) {
	        	  String  fileDestinationFolder = ApplicationSession.getInstance().getMessage("filBackup.url");
	             //Path sourcepath = Paths.get(sourceFileName);
	             fileDestinationFolder+="/"+fileName;
	     		Path destinationepath = Paths.get(fileDestinationFolder);

	     try {
			Files.move(sourcepath, destinationepath, StandardCopyOption.REPLACE_EXISTING);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	           }
	           
	             
	        }
	        }
	        }
	  
    public void getCsvFilefromServer(QuartzSchedulerMaster runtimeBean, List<Object> parameterList) {
        try {
            neftReconcillService.readNeftfileAndAutoImport();
        } catch (Exception e) {
            LOGGER.error("Exception occured while getting Csv Files & updating it"+e.getMessage());
        }
    }
}
