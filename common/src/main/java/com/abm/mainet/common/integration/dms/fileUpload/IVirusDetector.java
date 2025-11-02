package com.abm.mainet.common.integration.dms.fileUpload;

import org.springframework.web.multipart.MultipartFile;

public interface IVirusDetector {
	boolean isSafe(MultipartFile fileToScan);
}
