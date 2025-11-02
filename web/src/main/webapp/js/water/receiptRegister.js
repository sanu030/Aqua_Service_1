$(document).ready(function() {
	
	$('#billDate').datepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		changeYear : true
	});

	$("#billDate").keyup(function(e) {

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
	var billdate = $("#billDate").val();
	var locId=$("#locationId").val();
	
	if (billdate == 0 || billdate==null || billdate=="" ) {
		errorList.push(getLocalMessage("Water.validation.Bill.Date"));
	}
	
	if(locId==0 || locId==null || locId=="")
	{
		errorList.push(getLocalMessage("Water.validation.Ward"));
	}
	
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		$("#errorDiv").hide();
		
	var requestData ="&billdate=" + billdate +"&locId="+ locId;
		var URL = 'ReceiptRegister.html?GetReceiptRegisterReport';
        var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
        window.open(returnData,'_blank' );
	  }
  }
