$(document).ready(function() {
	$('#ward1').hide();
	$('#showDiv').hide();
	$('#showDiv1').hide();
	$('#showDiv2').hide();
	$('#aq1').hide();
	$(".datepicker").datepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		changeYear : true,
		maxDate : '-0d',
		yearRange : "-100:-0"
	});
	$(".datepicker").keyup(function(e) {
		if (e.keyCode != 8) {
			if ($(this).val().length == 2) {
				$(this).val($(this).val() + "/");
			} else if ($(this).val().length == 5) {
				$(this).val($(this).val() + "/");
			}
		}
	});
});

function getBinderwiseAndWardwiseMeterReport(element) {
	
	var reportType = $("#reportType").val();
	var errorList = [];
	errorList = validateForm(errorList, reportType);
	if (errorList.length > 0) {
		displayErrorsOnPage(errorList);
	} else if (errorList.length == 0) {

		var locId = $('#locId').val();
		var fromDate = $('#fromDate').val();
		var toDate = $('#toDate').val();
		var billApproved = $('#billApproved').val();
		var finyear = $('#faYearids').val();
		var cycleDisplay = $('#cycleId').val();
		var cycleType = $('#cycleType').val();
		var freqType = $('#freqType').val();
		var binderNumber = $('#binderNumber').val();
		var data = {
			"locId" : locId,
			"reportType" : reportType,
		};
		document.getElementById("search").disabled = true; //Disable button on popup window Aqua Slowness
		var curOpenWindow = window.open(
				
						"BinderwiseAndWardwiseMeterReport.html?getBinderwiseAndWardwiseMeterReport&locId="
								+ locId
								+ "&reportType="
								+ reportType
								+ "&fromDate="
								+ fromDate
								+ "&toDate="
								+ toDate
								+ "&billApproved="
								+ billApproved
								+ "&finyear="
								+ finyear
								+ "&cycleDisplay="
								+ cycleDisplay
								+ "&cycleType="
								+ cycleType
								+ "&freqType="
								+ freqType + "&binderNumber=" + binderNumber,
						"_blank");
		var timer = setInterval(function() {
			if(curOpenWindow.closed) {
				clearInterval(timer);
				document.getElementById("search").disabled = false; //Enable button on close window Aqua Slowness
			}
		}, 1000);
	}
}

function showWard() {
	
	var reportType = $("#reportType").val();
	if (reportType == "BMCR" || reportType == "WAMCR" || reportType == "ACMCR") {
		$('#ward1').show();
		$('#showDiv').hide();
		$('#showDiv1').hide();
		$('#showDiv2').hide();
		$('#aq1').hide();
	}
	if (reportType == "RJXBILL") {
		$('#ward1').show();
		$('#showDiv').show();
		$('#showDiv1').hide();
		$('#showDiv2').hide();
		$('#aq1').hide();
	}
	if (reportType == "EXPBILL") {
		$('#ward1').show();
		$('#showDiv1').show();
		$('#showDiv').hide();
		$('#showDiv2').hide();
		$('#aq1').hide();
	}
	if (reportType == "BRRFYC") {
		$('#ward1').show();
		$('#showDiv2').show();
		$('#showDiv1').hide();
		$('#showDiv').hide();
		$('#aq1').hide();
	}
	if (reportType == "AQC") {
		$('#showDiv2').hide();
		$('#showDiv1').hide();
		$('#showDiv').hide();
		$('#ward1').show();
		$('#aq1').show();
		$('#financialYearDive').show();
	}

}

function validateForm(errorList, reportType) {
	
	if (reportType == "") {
		errorList.push(getLocalMessage('Select Report Type'));
	}
	if (reportType == "BMCR" || reportType == "WAMCR") {
		var locId = $('#locId').val();
		if (locId == "" || locId == "0" || locId == null) {
			errorList.push(getLocalMessage('Select Location'));
		}
	}
	if (reportType == "RJXBILL") {

		var fromDate = $('#fromDate').val();
		var locId = $('#locId').val();

		if (locId == "" || locId == "0" || locId == null) {
			errorList.push(getLocalMessage('Select Location'));
		}
		if (fromDate == "0" || fromDate == "" || fromDate == null) {
			errorList.push(getLocalMessage('From Date must be selected'));
		}

		var toDate = $('#toDate').val();
		if (toDate == "0" || toDate == "" || toDate == null) {
			errorList.push(getLocalMessage('To Date must be selected'));
		}
		if (process(toDate) < process(fromDate)) {
			errorList.push("From Date should be less than To Date");
		}
	}
	if (reportType == "EXPBILL") {
		var locId = $('#locId').val();
		var billApproved = $('#billApproved').val();
		if (locId == "" || locId == "0" || locId == null) {
			errorList.push(getLocalMessage('Select Location'));
		}
		if (billApproved == "") {
			errorList.push(getLocalMessage('Select Bill Approval'));
		}
	}
	if (reportType == "BRRFYC") {

		var locId = $('#locId').val();
		var finyear = $('#faYearid').val();
		var cycleDisplay = $('#cycleId').val();
		if (locId == "" || locId == "0" || locId == null) {
			errorList.push(getLocalMessage('Select Location'));
		}
		if (finyear == "" || finyear == "0" || finyear == null) {
			errorList.push(getLocalMessage('Select Financial Year'));
		}
		if (cycleDisplay == "" || cycleDisplay == "0" || cycleDisplay == null) {
			errorList.push(getLocalMessage('Select Cycle'));
		}
	}
	if (reportType == "AQC") {

		var locId = $('#locId').val();
		var finyear = $('#faYearids').val();
		var cycleDisplay = $('#cycleType').val();
		var freqType = $('#freqType').val();
		var binderNumber = $('#binderNumber').val();
		if (locId == "" || locId == "0" || locId == null) {
			errorList.push(getLocalMessage('Select Location'));
		}
		if (finyear == "" || finyear == "0" || finyear == null) {
			errorList.push(getLocalMessage('Select Financial Year'));
		}
		if (freqType == "" || freqType == "0" || freqType == null) {
			errorList.push(getLocalMessage('Select Frequency'));
		} else {
			if (cycleDisplay == "" || cycleDisplay == "0"
					|| cycleDisplay == null) {
				errorList.push(getLocalMessage('Select Cycle'));
			}
		}
		if (binderNumber == "" || binderNumber == "0" || binderNumber == null) {
			errorList.push(getLocalMessage('Enter Binder Number'));
		}
	}

	return errorList;
}

function getFreqTypeData() {

	var freqId = $("#freqType").val();
	var requestUrl = "BinderwiseAndWardwiseMeterReport.html?getFreqTypeDetails";
	var requestData = {
		"id" : freqId
	};
	var ajaxResponse = __doAjaxRequest(requestUrl, 'post', requestData, false,
			'json');
	$('#cycleType').html('');
	$('#cycleType').append(
			$("<option></option>").attr("value", 0).attr("code", 0).text(
					"select"));
	$.each(ajaxResponse, function(index, value) {
		$('#cycleType').append(
				$("<option></option>").attr("value", value.lookUpId).attr(
						"code", value.lookUpId).text(value.descLangFirst));
	});

	$('#cycleType').trigger('chosen:updated');
	if ($('#cycleId').val() != '' && $('#cycleId').val() != "0")
		$('#cycleType').val($('#cycleId').val());

}

function process(date) {
	
	var parts = date.split("/");
	return new Date(parts[2], parts[1] - 1, parts[0]);
}

function back() {
	
	$("#postMethodForm").prop('action', '');
	$("#postMethodForm")
			.prop('action', 'BinderwiseAndWardwiseMeterReport.html');
	$("#postMethodForm").submit();
}
