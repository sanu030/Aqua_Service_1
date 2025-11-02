function searchForm(obj) {
	
	var errorList = [];
	var connectionNo=$("#connectionNo").val();
	var reportType=$("#reportType").val();
	
	if (connectionNo == null || connectionNo == "0" || connectionNo == "") {
		errorList.push(getLocalMessage("Please Enter Connection No."));
	}
	
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		var connectionNo=$("#connectionNo").val();
		var URL = 'NoticeReport.html?validateConnection';
		var requestData = {
			'ccn' : connectionNo
		}
		var ajaxResponse = __doAjaxRequest(URL, 'POST', requestData, false, 'json');
		if(ajaxResponse==false){
			errorList.push(getLocalMessage("water.validation.ccn"));
			$("#errorDiv").show();
			displayErrorsOnPage(errorList);
		}else{
			window.open("NoticeReport.html?getNoticeReport&connectionNo=" + connectionNo +"&reportType=" +reportType , "_blank");
		}
	}
}

function searchNoticePermCutoffForm(obj) {
	
	var errorList = [];
	var connectionNo=$("#connectionNo").val();
	var reportType=$("#reportType").val();
	
	if (connectionNo == null || connectionNo == "0" || connectionNo == "") {
		errorList.push(getLocalMessage("Please Enter Connection No."));
	}
	
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		var connectionNo=$("#connectionNo").val();
		var URL = 'NoticeReport.html?validateConnection';
		var requestData = {
			'ccn' : connectionNo
		}
		var ajaxResponse = __doAjaxRequest(URL, 'POST', requestData, false, 'json');
		if(ajaxResponse==false){
			errorList.push(getLocalMessage("water.validation.ccn"));
			$("#errorDiv").show();
			displayErrorsOnPage(errorList);
		}else{
			window.open("NoticeReport.html?getNoticePermCutoffReport&connectionNo=" + connectionNo +"&reportType=" +reportType, "_blank");
		}
	}
}

function searchNoticeOutstandingForm(obj) {
	
	var errorList = [];
	var connectionNo=$("#connectionNo").val();
	var reportType=$("#reportType").val();
	
	if (connectionNo == null || connectionNo == "0" || connectionNo == "") {
		errorList.push(getLocalMessage("Please Enter Connection No."));
	}
	
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		var connectionNo=$("#connectionNo").val();
		var URL = 'NoticeReport.html?validateConnection';
		var requestData = {
			'ccn' : connectionNo
		}
		var ajaxResponse = __doAjaxRequest(URL, 'POST', requestData, false, 'json');
		if(ajaxResponse==false){
			errorList.push(getLocalMessage("water.validation.ccn"));
			$("#errorDiv").show();
			displayErrorsOnPage(errorList);
		}else{
			window.open("NoticeReport.html?getNoticeOutstandingReport&connectionNo=" + connectionNo  +"&reportType=" +reportType , "_blank");
		}
	}
}

function searchPriorBillRegisterForm(obj) {
	
	var errorList = [];
	var connectionNo=$("#connectionNo").val();
	var reportType=$("#reportType").val();
	
	if (connectionNo == null || connectionNo == "0" || connectionNo == "") {
		errorList.push(getLocalMessage("Please Enter Connection No."));
	}
	
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		var connectionNo=$("#connectionNo").val();
		var URL = 'NoticeReport.html?validateConnection';
		var requestData = {
			'ccn' : connectionNo
		}
		var ajaxResponse = __doAjaxRequest(URL, 'POST', requestData, false, 'json');
		if(ajaxResponse==false){
			errorList.push(getLocalMessage("water.validation.ccn"));
			$("#errorDiv").show();
			displayErrorsOnPage(errorList);
		}else{
			window.open("NoticeReport.html?getPriorBillRegisterReport&connectionNo=" + connectionNo  +"&reportType=" +reportType , "_blank");
		}
	}
}

function searchElectronicMeterReadingForm(obj) {
	
	var errorList = [];
	var connectionNo=$("#connectionNo").val();
	var reportType=$("#reportType").val();
	
	if (connectionNo == null || connectionNo == "0" || connectionNo == "") {
		errorList.push(getLocalMessage("Please Enter Connection No."));
	}
	
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		var connectionNo=$("#connectionNo").val();
		var URL = 'NoticeReport.html?validateConnection';
		var requestData = {
			'ccn' : connectionNo
		}
		var ajaxResponse = __doAjaxRequest(URL, 'POST', requestData, false, 'json');
		if(ajaxResponse==false){
			errorList.push(getLocalMessage("water.validation.ccn"));
			$("#errorDiv").show();
			displayErrorsOnPage(errorList);
		}else{
			window.open("NoticeReport.html?getElectronicMeterReadingReport&connectionNo=" + connectionNo  +"&reportType=" +reportType , "_blank");
		}
	}
}

function searchDisconnectionNoticeForm(obj) {
	
	var errorList = [];
	var connectionNo=$("#connectionNo").val();
	
	
	if (connectionNo == null || connectionNo == "0" || connectionNo == "") {
		errorList.push(getLocalMessage("Please Enter Connection No."));
	}
	
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		var connectionNo=$("#connectionNo").val();
		var URL = 'DisconnectionNoticeReport.html?validateConnection';
		var requestData = {
			'ccn' : connectionNo
		}
		var ajaxResponse = __doAjaxRequest(URL, 'POST', requestData, false, 'json');
		if(ajaxResponse==false){
			errorList.push(getLocalMessage("water.validation.ccn"));
			$("#errorDiv").show();
			displayErrorsOnPage(errorList);
		}else{
			window.open("DisconnectionNoticeReport.html?getDisconnectionNotice&connectionNo=" + connectionNo  , "_blank");
		}
	}
}



