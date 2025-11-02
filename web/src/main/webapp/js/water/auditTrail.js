function searchForm(obj) {
	
	var errorList = [];
	var connectionNo=$("#connectionNo").val();
	var reportType=$("#reportType").val();
	
	if (connectionNo == null || connectionNo == "0" || connectionNo == "") {
		errorList.push(getLocalMessage("Please Enter Connection No."));
	}
	if (reportType == null || reportType == "0" || reportType == "") {
		errorList.push(getLocalMessage("Please Select Report Type"));
	}
	
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		var connectionNo=$("#connectionNo").val();
		var URL = 'AuditTrail.html?validateConnection';
		var requestData = {
			'ccn' : connectionNo			
		}
		var ajaxResponse = __doAjaxRequest(URL, 'POST', requestData, false, 'json');
		if(ajaxResponse==false){
			errorList.push(getLocalMessage("water.validation.ccn"));
			$("#errorDiv").show();
			displayErrorsOnPage(errorList);
		}else{
			
			var connectionNo=$("#connectionNo").val();
			var URL = 'AuditTrail.html?getAuditTrail';
			var requestData = {
					'connectionNo' : connectionNo,
					'reportType' :reportType
			}
			var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
			document.getElementById("search").disabled = true; //Disable button on popup window Aqua Slowness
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