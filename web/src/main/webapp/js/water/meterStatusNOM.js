function searchForm(obj) {
	var errorList = [];
	var locId=$("#locationId").val();
	
	if(locId==0)
	  {
		errorList.push(getLocalMessage("Water.validation.Ward"));
	  }
	if(locId==-1)
	{
			locId=0;	
	}
    
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		$("#errorDiv").hide();
	
	
	
	 var requestData ="&locId="+locId;
	 var URL = 'MeterStatusNOM.html?GetMeterStatusNOMReport';
     var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
     window.open(returnData,'_blank' ); 
		
}
	}