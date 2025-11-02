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
	} 
	else {
		$("#errorDiv").hide();
		var requestData ="&locId="+locId;
		var URL = 'TopRevenueGeneratingCCN.html?getTopRevenueGeneratingCCN';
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
