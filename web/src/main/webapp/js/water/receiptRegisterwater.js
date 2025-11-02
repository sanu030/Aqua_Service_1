$(document).ready(function() {
	
	$('#p_date').datepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		changeYear : true
	});

	$("#p_date").keyup(function(e) {

		if (e.keyCode != 8) {
			if ($(this).val().length == 2) {
				$(this).val($(this).val() + "/");
			} else if ($(this).val().length == 5) {
				$(this).val($(this).val() + "/");
			}
		}
	});
	
	

});
function searchForm(obj) {
	
	var errorList = [];
	var p_date = $("#p_date").val();
	var locId = $("#locationId").val();
	var shift=$('#shift').val();
	var report_type=$("#reportType").val();
	
	if (p_date == 0) {
		errorList.push(getLocalMessage("Water.validation.pdate"));
	}
	if(report_type == "" || report_type==null || report_type==0) {
		errorList.push(getLocalMessage("Water.validation.report_type"));
		}
	
	if(shift==0)
		{
		errorList.push(getLocalMessage("Water.validation.shift"));
		}
	
	
		if(locId==0)
	  {
		errorList.push(getLocalMessage("Water.validation.Ward"));
	  }
	
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		$("#errorDiv").hide();
		var requestData ="&p_date=" + p_date+ "&locId=" + locId +"&shift=" + shift+"&report_type=" + report_type;
		var URL = 'ReceiptRegisterWaterReport.html?getReceiptRegisterWaterReport';
		var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
		
		document.getElementById("search").disabled = false;
	    var curOpenWindow =  window.open(returnData,'_blank');
			var timer = setInterval(function() {
				if(curOpenWindow.closed) {
					clearInterval(timer);
					document.getElementById("search").disabled = false; //Enable button on close window Aqua Slowness
				}
			}, 1000);
		
		

	}

}

