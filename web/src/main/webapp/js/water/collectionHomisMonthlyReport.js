
function searchForm(obj) {
	
	var errorList = [];
	var locId = $("#locationId").val();
	var fyId=$("#finYear").val();
	var month = $("#month option:selected").attr("code");
	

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
	
	if(fyId!=null&&fyId!=0&&fyId!=""){
		var years = $("#finYear option:selected").attr("code").trim();
		var parts = years.split("-");
		var frmDate = new Date(parts[0], 3, 1);
		var toDate = new Date(parts[1], 2, 31);
		}


	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		$("#errorDiv").hide();
		var requestData ="&locId="+locId+"&fyId="+fyId+"&years="+years+"&month="+month;
		var URL = 'CollectionHomisMonthly.html?GetCollectionHomisMonthlyReport';
        var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
        window.open(returnData,'_blank' );
		
	}

}

function process(date) {
	var parts = date.split("/");
	return new Date(parts[2], parts[1] - 1, parts[0]);
}