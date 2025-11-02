$(document).ready(function() {
	
	
	
	$('#csFromdt').datepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		changeYear : true
	});

	$("#csFromdt").keyup(function(e) {

		if (e.keyCode != 8) {
			if ($(this).val().length == 2) {
				$(this).val($(this).val() + "/");
			} else if ($(this).val().length == 5) {
				$(this).val($(this).val() + "/");
			}
		}
	});

	$('#csTodt').datepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		changeYear : true
	});

	$("#csTodt").keyup(function(e) {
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
	var locId = $("#locationId").val();
	var binder=$("#binderId").val();
	var reportType=$("#reportType").val();
	var frmDate = $("#csFromdt").val();
	var toDate = $("#csTodt").val();
	
	if (locId == null || locId == "0" || locId == "") {
	
		errorList.push(getLocalMessage("Water.validation.Ward"));
	}
	
	if (binder == null || binder == "0" || binder == "") {
		errorList.push(getLocalMessage("water.validation.binder"));
	}
	
	if (reportType == null || reportType == "0" || reportType == "") {
		errorList.push(getLocalMessage("Water.validation.report_type"));
	}
	
	if (frmDate == 0) {
		errorList.push(getLocalMessage("Water.validation.frmDate"));
	}
	if (toDate == 0) { 
		errorList.push(getLocalMessage("Water.validation.toDate"));
	}
	
	if ((compareDate(frmDate)) > compareDate(toDate)) {
		errorList.push(getLocalMessage("Water.validation.Date"));
	}
	
	
	if (binder == -1)
    {
		binder=0;
    }
	
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} 
	else 
	{
	   window.open("MeterCutRestorationReport.html?getMeterCutRestorationReport&locId=" + locId +"&binder=" + binder  + "&reportType=" + reportType+"&frmDate="+frmDate+"&toDate="+toDate, "_blank");
	}
}

function getBinderData() {

	$('.error-div').hide();
	$("#binderId").text('');
	$("#binderId").html('');
	var locId = $('#locationId').val();
	var requestData = "locationId=" + locId;
	
		
	
	if ($('#locationId').val() > 0) {
		var url = "PendingBills.html?BinderList";
		var returnData = __doAjaxRequest(url, 'post', requestData, false,
				'');
		$('#binderId').append(
				$("<option></option>").attr("value", 0).text(
						"Select Binder"));
		
		$('#binderId').append(
				$("<option></option>").attr("value", -1).text(
						"ALL"));
		
		if (returnData != "") {
			$.each(returnData, function(index, value) {
				$('#binderId').append(
						$("<option></option>")
								.attr("value", value.lookUpId).text(
										value.lookUpCode));
			});
		}
		$("#binderId").trigger("chosen:updated");
	}
}

function compareDate(date) {
	
	var parts = date.split("/");
	return new Date(parts[2], parts[1] - 1, parts[0]);

}


		
		
	
