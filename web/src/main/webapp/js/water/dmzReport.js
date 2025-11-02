
function searchForm(obj) {
	
	var errorList = [];
	var zone = $("#zone").val();
	var fyId=$("#finYear").val();

	if (fyId == 0 || fyId=="" ||fyId==null ) { 
		errorList.push(getLocalMessage("Water.validation.fyId"));
	}
	
	if(zone=='' | zone==null)
	{
		errorList.push(getLocalMessage("Water.validation.zone"));
	}
	

	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		$("#errorDiv").hide();
		window.open("DmzReport.html?getDmzReport&zone=" + zone +"&fyId=" +fyId, "_blank");
		
	}

}

