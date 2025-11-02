

function exceptionBillReport(element) {
	
	var locId = $('#locId').val();
	
	
	var errorList = [];
	errorList = validateForm(errorList);
	if (errorList.length > 0) {
		displayErrorsOnPage(errorList);
	} else if (errorList.length == 0) {
   
		$("#errorDiv").hide();
		var requestData ="&locId="+locId;
		var URL = 'ExceptionBillReport.html?getExceptionBillReport';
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



function validateForm(errorList) {
	
	    var locId = $('#locId').val();
		
		if (locId == "" || locId == "0" || locId == null) {
			errorList.push(getLocalMessage('Select Location'));
		}
		
	   return errorList;
}










