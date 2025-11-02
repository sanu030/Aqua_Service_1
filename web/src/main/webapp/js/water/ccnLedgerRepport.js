function searchForm(obj) {
	
	var errorList = [];
	var locId = $("#locationId").val();
	var fyid= $("#finYear").val();
	var connectionNo=$("#connectionNo").val();
	
	if (locId == null || locId == "0" || locId == "") {
	
		errorList.push(getLocalMessage("Water.validation.Ward"));
	}
	
	if (fyid == null || fyid == "0" || fyid == "") {
		errorList.push(getLocalMessage("Water.validation.fyId"));
	}
	if (connectionNo == null || connectionNo == "0" || connectionNo == "") {
		errorList.push(getLocalMessage("Please Enter Connection No."));
	}
	
	if (fyid == "-1") {
		fyid=0;
	}
	
	
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		var connectionNo=$("#connectionNo").val();
		var URL = 'CcnLedgerReport.html?validateConnection';
		var requestData = {
			'ccn' : connectionNo
		}
		var ajaxResponse = __doAjaxRequest(URL, 'POST', requestData, false, 'json');
		if(ajaxResponse==false){
			errorList.push(getLocalMessage("water.validation.ccn"));
			$("#errorDiv").show();
			displayErrorsOnPage(errorList);
		}else{
			var requestData ="&locId=" + locId + "&fyid=" + fyid + "&connectionNo=" + connectionNo;
			var URL = 'CcnLedgerReport.html?getCcnLedgerReport';
			var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
            var curOpenWindow = window.open(returnData,'_blank');
			var timer = setInterval(function() {
			if(curOpenWindow.closed) {
				clearInterval(timer);
				document.getElementById("search").disabled = false; //Enable button on close window Aqua Slowness
				//alert('closed');
			}
		}, 1000);
		}
	}
}