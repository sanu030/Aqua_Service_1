function searchForm(obj) {
	
	var errorList = [];
	var reportType = $("#reportType").val();
    var locId = $("#locationId").val();
	
	if(locId==0 || locId==null || locId=="")
	  {
		errorList.push(getLocalMessage("Water.validation.Ward"));
	  }

	
   if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		$("#errorDiv").hide();
		
		 var requestData ="&reportType="+reportType+"&locId="+locId;
		 var URL = 'CCNMasterMemberUpdation.html?GetCCNMasterMemberUpdationReport';
	     var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
	     window.open(returnData,'_blank' ); 
		
		
		
	}

}