function searchForm(obj) {
	
	var errorList = [];
	var locId = $("#locationId").val();
	
	if(locId==0)
	{
		errorList.push(getLocalMessage("Water.validation.Ward"));
	}


	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		$("#errorDiv").hide();
		
	    var requestData ="&locId=" + locId ;
		var URL = 'DisputPendingRegister.html?GetDisputPendingRegisterReport';
        var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
        window.open(returnData,'_blank' );
		
	}

}

