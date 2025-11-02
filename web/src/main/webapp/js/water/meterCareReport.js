

function searchForm(obj) {
	
	var errorList = [];
	var locId = $("#locationId").val();
	var reportType=$("#reportType").val();
	
	
	if (reportType == null || reportType == "0" || reportType == "") {
		errorList.push(getLocalMessage("Water.validation.report_type"));
	}
	
	if (locId == null || locId == "0" || locId == "") {
		
		errorList.push(getLocalMessage("Water.validation.Ward"));
	}
	
	if (errorList.length > 0) {
		displayErrorsOnPage(errorList);
	} 
	else if (errorList.length == 0)
	{		
			var requestData ="&locId="+locId+"&reportType="+reportType;
			var URL = 'MeterCareReport.html?GetMeterCareReport';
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


