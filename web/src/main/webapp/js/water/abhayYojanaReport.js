

function searchForm(obj) {
	
	var errorList = [];
	var locId = $("#locationId").val();
	var binder=$("#binderNumber").val();
	var reportType=$("#reportType").val();
	var connectionNo=$("#connectionNo").val();
	
	if (reportType == null || reportType == "0" || reportType == "") {
		errorList.push(getLocalMessage("Water.validation.report_type"));
	}
	
	if(reportType=='CCN')
	{
	if (connectionNo == null || connectionNo == "0" || connectionNo == "") {
		errorList.push(getLocalMessage("Please Enter Connection No."));
	}
	
	else
		{
		
		 var connectionNo=$("#connectionNo").val(); 
		var URL = 'AbhayYojanaReport.html?validateConnection';
		var requestData = {
			'ccn' : connectionNo
		}
		var ajaxResponse = __doAjaxRequest(URL, 'POST', requestData, false, 'json');
		if(ajaxResponse==false){
			errorList.push(getLocalMessage("water.validation.ccn"));
			$("#errorDiv").show();
			displayErrorsOnPage(errorList);
		}
		
	}
	}
	if(reportType=='BIN')
  {
		
	if (locId == null || locId == "0" || locId == "") {
	
		errorList.push(getLocalMessage("Water.validation.Ward"));
	}
	
	if (binder == null || binder == "0" || binder == "") {
		errorList.push(getLocalMessage("water.validation.binder"));
	}
  }	if (errorList.length > 0) {
		
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} 
		
		else{
			
			var requestData ="&locId="+locId+"&binder="+binder+"&reportType="+reportType+"&connectionNo="+connectionNo;
			var URL = 'AbhayYojanaReport.html?GetAbhayYojanaReport';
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


function showBinder() {
	
	var reportType = $("#reportType").val();
	
		if(reportType=='CCN')
		{
			$("#ccn").show();
			$("#binder").hide();
		}
		else
		{
			
			$("#binder").show();
			$("#ccn").hide();
		}
			
}