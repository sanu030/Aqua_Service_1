
function billReport(element) {
	
	
	var errorList = [];
	errorList = validateForm(errorList);
	if (errorList.length > 0) 
	{
		displayErrorsOnPage(errorList);
	} 
	else if (errorList.length == 0) 
	{

		var locId = $('#locationId').val();
		var finyear = $('#finYear').val();
		var freqType = $('#freqType').val();
		
		
		var requestData ="&locId="+ locId+ "&finyear="+ finyear+ "&freqType="+ freqType;
		var URL = 'EstimateBillDemand.html?getEstimateBillDemandReport';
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

		var locId = $('#locationId').val();
		var finyear = $('#finYear').val();
		var freqType = $('#freqType').val();
		
		
		if (locId == "" || locId == "0" || locId == null)
		{
			errorList.push(getLocalMessage('Select Location'));
		}
		if (finyear == "" || finyear == "0" || finyear == null)
		{
			errorList.push(getLocalMessage('Select Financial Year'));
		}
		if (freqType == "" || freqType == "0" || freqType == null) 
		{
			errorList.push(getLocalMessage('Select Frequency'));
		}
		
	return errorList;
}
