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
	var report_type=$("#reportType").val();
	var shift=$('#shift').val();
	var counter=$("#counter").val();
	
	if (p_date == 0) {
		errorList.push(getLocalMessage("Water.validation.pdate"));
	}
	
	if(shift==0)
		{
		errorList.push(getLocalMessage("Water.validation.shift"));
		}
	
   	
	if(report_type == "" || report_type==null || report_type==0) {
		errorList.push(getLocalMessage("Water.validation.report_type"));
		}
	
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		$("#errorDiv").hide();
		
	    var requestData ="&p_date=" + p_date +"&report_type="+ report_type + "&shift=" + shift +"&counter=" + counter;
		var URL = 'CounterwiseReceiptRegister.html?GetCounterwiseReceiptRegisterReport';
        var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
        window.open(returnData,'_blank' );
		

	}

}

