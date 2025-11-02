$(document).ready(function() {
	
	$("#Category").hide();
	$("#typeOfCon").hide();
	
});


function searchForm(obj) {
	
	
	var errorList = [];
	var locId = $("#locationId").val();
	var connType = $("#connType").val();
    var groupCategory=$("#groupCategory").val();
    var trmgrp = $("#csTrmGroup1").val();
    var noOfDefaulter=$("#noOfDefaulter").val();
    var reportType=$("#reportType").val();
    
    

    
	
	if(locId==0)
	{
		errorList.push(getLocalMessage("Water.validation.Ward"));
	}
	
	if(reportType=='OutstandiongBillAmount')
   {
	if (trmgrp == 0) {
		errorList.push(getLocalMessage('water.report.validation.TariffType'));
	}
	if(groupCategory==undefined||groupCategory==""||groupCategory==0){
		errorList.push("Please select the group category");
	}
	if(connType==undefined || connType==""){
		errorList.push("Please select the connection type");
	}
   }
	
	if(noOfDefaulter==0)
	{
		errorList.push(getLocalMessage("Water.validation.noOfDefaulter"));
	}
	
	if(reportType == "" || reportType==null || reportType==0) {
		errorList.push(getLocalMessage("Water.validation.report_type"));
	}
	
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		$("#errorDiv").hide();
		var requestData ="&locId=" + locId +"&trmgrp="+trmgrp+"&groupCategory="+groupCategory+"&noOfDefaulter="+noOfDefaulter+"&reportType="+reportType+"&connType="+connType;
		var URL = 'AllDefaultersReport.html?getAllDefaultersReport';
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

function showCategory() {
	
	var reportType = $("#reportType").val();
	
		if(reportType=='OutstandiongBillAmount')
		{
			$("#Category").show();
			$("#typeOfCon").show();
		}
		else
		{
			$("#Category").hide();
			$("#typeOfCon").hide();
		}
			
}
