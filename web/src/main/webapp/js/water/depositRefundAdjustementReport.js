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

function depositRefundAdjForm(obj) {
	var errorList = [];
	var frmDate = $("#csFromdt").val();
	var toDate = $("#csTodt").val();
	var locId = $("#locationId").val();
	var reportType = $("#reportType").val();
	var fyId=$("#finYear").val();

	if (frmDate == 0 || frmDate == "") {
		errorList.push(getLocalMessage("Water.validation.frmDate"));
	}
	if (toDate == 0 || toDate == "") {
		errorList.push(getLocalMessage("Water.validation.toDate"));
	}
	if (locId == null || locId == "0" || locId == "") {

		errorList.push(getLocalMessage("Water.validation.Ward"));
	}
	if(reportType=="" ||reportType==0){
		errorList.push(getLocalMessage("water.validation.report.type"));
	}

	if ((compareDate(frmDate)) > compareDate(toDate)) {
		errorList.push(getLocalMessage("Water.validation.Date"));
	}
	
	if (fyId != null && fyId != 0 && fyId != "") {
		var years = $("#finYear option:selected").attr("code").trim();
		var parts = years.split("-");
		var fYearStartDate = new Date(parts[0], 3, 1);
		var fYearEndDate = new Date(parts[1], 2, 31);
		if (compareDate(frmDate) < fYearStartDate
			|| compareDate(frmDate) > fYearEndDate
			|| compareDate(toDate) < fYearStartDate
			|| compareDate(toDate) > fYearEndDate) {
			errorList.push(getLocalMessage('report.validation.faYear.range'));
		}
	}

	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {

		var requestData = {
			"frmDate" : frmDate,
			"toDate" : toDate,
			"locId" : locId,
			"reportType" : reportType,
		};
		var URL = 'depositRefundAdjustmentReport.html?GetDepositRefundAdjReport';
		var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
		window.open(returnData, '_blank');
	}
}

function compareDate(date) {

	var parts = date.split("/");
	return new Date(parts[2], parts[1] - 1, parts[0]);

}
