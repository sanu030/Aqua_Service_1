function searchForm(obj) {
	
	var errorList = [];
	var locId = $("#locationId").val();
	var fyId=$("#finYear").val();

	if (fyId == 0 || fyId=="" ||fyId==null ) { 
		errorList.push(getLocalMessage("Water.validation.fyId"));
	}
	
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
		document.getElementById("search").disabled = true; //Disable button on popup window Aqua Slowness
		var curOpenWindow = window.open("BillDemandDeatils.html?getBillDemandReport&locId=" + locId +"&fyId=" +fyId, "_blank");
		var timer = setInterval(function() {
			if(curOpenWindow.closed) {
				clearInterval(timer);
				document.getElementById("search").disabled = false; //Enable button on close window Aqua Slowness
				//alert('closed');
			}
		}, 1000);
		
		
	}

}
