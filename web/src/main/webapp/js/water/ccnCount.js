
function searchForm(obj) {
	
	var errorList = [];
	var reportType = $("#reportType").val();
	

	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		$("#errorDiv").hide();
		
		 var requestData ="&reportType="+reportType;
		 var URL = 'CCNCount.html?GetCCNCountReport';
	     var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
	     window.open(returnData,'_blank' ); 
		
		
		
	}

}

