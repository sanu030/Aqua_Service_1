
$(document).ready(function(){

	$('#csSecId option[code="I"]').hide();
	$('#csSecId option[code="D"]').hide();
});



function searchForm(obj) {
	
	var errorList = [];
	var locId = $("#locationId").val();
	var secId=$("#csSecId").val();
	var report_type=$("#reportType").val();

	if (secId == 0 || secId=="" ||secId==null ) { 
		errorList.push(getLocalMessage("Water.validation.secId"));
	}
	
	 if(report_type == "" || report_type==null || report_type==0) {
			errorList.push(getLocalMessage("Water.validation.report_type"));
		}
	
	if(locId==0)
	{
		errorList.push(getLocalMessage("Water.validation.Ward"));
	}

	if (errorList.length > 0) {
		$('#csSecId option[code="I"]').hide();
		$('#csSecId option[code="D"]').hide();
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		$("#errorDiv").hide();
		var requestData ="&locId=" + locId +"&secId=" +secId+ "&report_type=" +report_type;
		var URL = 'CCNWisePriorBill.html?getCCNWisePriorBill';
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

