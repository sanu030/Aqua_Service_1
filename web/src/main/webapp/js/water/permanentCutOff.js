$(document).ready(function() {

	var cutDate = $("#cutDateId").val();
	$(".perCutOffDate").datepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		changeYear : true,
		minDate : cutDate,
		maxDate : '-0d'

	});

	$('.sanctionDate').datepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		changeYear : true,
		maxDate : '-0d',
		yearRange : "-100:-0",
	});

	if ($("#validFlagId").val() == 'Y') {
		$("#permanentCutLiveSubmitBtn").attr('disabled', true);
	} else {
		$("#permanentCutLiveSubmitBtn").attr('disabled', false);
	}

	if ($("#validationFlagId").val() == 'Y') {
		$("#permanentCutSubmitBtn").attr('disabled', true);
	} else {
		$("#permanentCutSubmitBtn").attr('disabled', false);
	}

});

function viewConnectionDetails(element) {

	/*
	 * if ($('#connectionNo').val() == "") { $("#errorDivId") .html(
	 * getLocalMessage("water.meterCutOff.validationMSG.connectionNo")) .show(); }
	 */
	var ccn = $('#connectionNo').val();
	var URL = 'PermanentCutOff.html?getConnectionDetails';
	var requestData = {
		'ccn' : ccn
	}
	var divName = '.content-page';
	var ajaxResponse = doAjaxLoading(URL, requestData, 'html', divName);
	$(divName).removeClass('ajaxloader');
	$(divName).html(ajaxResponse);
	var cutDate = $("#cutDateId").val();
	$(".perCutOffDate").datepicker("destroy");
	$(".perCutOffDate").datepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		changeYear : true,
		minDate : cutDate,
		maxDate : '-0d'

	});

	var validationFlagId = $("#validationFlagId").val();
	if (validationFlagId == 'Y') {
		$("#permanentCutSubmitBtn").attr('disabled', true);
	} else {
		$("#permanentCutSubmitBtn").attr('disabled', false);
		$('#connectionNo').attr('disabled', true);
	}
	
	prepareTags();
}

function savePermanentCutOffDetails(element) {
	
	var errorList = [];
	errorList = validateApplicantInfo(errorList);
	if (errorList.length == 0) {
		var result = saveOrUpdateForm(element,
				"Permanent Cut-Off Applied Successfully !", 'AdminHome.html',
				'saveform');
		return result;
	} else {
		$("#validationerrordiv").hide();
		showError(errorList);
	}
}

function resetPermanentCutOffDetails() {
	$("#postMethodForm").prop('action', '');
	$("#postMethodForm").prop('action', 'PermanentCutOff.html');
	$("#postMethodForm").submit();
	$('.error-div').hide();
}

function backToPrevious(element) {

}

function validateApplicantInfo(errorList) {
	
	var connectionNo = $('#connectionNo').val();
	var permanentlyClosedOnId = $('#permanentlyClosedOnId').val();
	var sactionNumberId = $("#sactionNumberId").val();
	var sactionDateId = $("#sactionDateId").val();
	var sactionAuthorityId = $("#sactionAuthorityId").val();
	//var remarksId = $("#remarksId").val();

	if (connectionNo == "" || connectionNo == '0' || connectionNo == undefined) {
		errorList
				.push(getLocalMessage('water.meterCutOff.validationMSG.connectionNo'));
	}
	if (permanentlyClosedOnId == "" || permanentlyClosedOnId == '0'
			|| permanentlyClosedOnId == undefined) {
		errorList
				.push(getLocalMessage('permanent.cutoff.validation.permanentlyClosedDate'));
	}

	if (sactionNumberId == "" || sactionNumberId == '0'
			|| sactionNumberId == undefined) {
		errorList
				.push(getLocalMessage('permanent.cutoff.validation.sactionNumber'));
	}

	if (sactionDateId == "" || sactionDateId == '0'
			|| sactionDateId == undefined) {
		errorList
				.push(getLocalMessage('permanent.cutoff.validation.sactionDate'));
	}

	if (sactionAuthorityId == "" || sactionAuthorityId == '0'
			|| sactionAuthorityId == undefined) {
		errorList
				.push(getLocalMessage('permanent.cutoff.validation.sactionAuthority'));
	}
	/*if (remarksId == "" || remarksId == '0' || remarksId == undefined) {
		errorList.push(getLocalMessage('permanent.cutoff.validation.remarks'));
	}*/

	return errorList;
}

/* Permanent Cut-Off Live */

function viewCutOffConnectionDetails(element) {
	

	var ccn = $('#connectionId').val();
	var URL = 'PermanentCutOffLive.html?getPermanentlyCutOffDetails';
	var requestData = {
		'ccn' : ccn
	}
	var divName = '.content-page';
	var ajaxResponse = doAjaxLoading(URL, requestData, 'html', divName);
	$(divName).removeClass('ajaxloader');
	$(divName).html(ajaxResponse);
	prepareTags();
	var validFlag = $("#validFlagId").val();
	if (validFlag == 'Y') {
		$("#permanentCutLiveSubmitBtn").attr('disabled', true);
	} else {
		$("#permanentCutLiveSubmitBtn").attr('disabled', false);
		$('#connectionId').attr('disabled', true);
	}
	

}

function savePermanentCutOffLiveDetails(element) {
	
	var errorList = [];
	errorList = validateApplicantInfoLive(errorList);
	if (errorList.length == 0) {
		var result = saveOrUpdateForm(element,
				"Permanent Cut-Off Live Applied Successfully !",
				'AdminHome.html', 'saveform');
		return result;
	} else {
		$("#validationerrordiv").hide();
		showError(errorList);
	}
}

function validateApplicantInfoLive(errorList) {
	
	var connectionNo = $('#connectionId').val();
	var sactionNumberId = $("#sactionNumberId").val();
	var sactionDateId = $("#sactionDateId").val();
	var sactionAuthorityId = $("#sactionAuthorityId").val();

	if (connectionNo == "" || connectionNo == '0' || connectionNo == undefined) {
		errorList
				.push(getLocalMessage('water.meterCutOff.validationMSG.connectionNo'));
	}

	if (sactionNumberId == "" || sactionNumberId == '0'
			|| sactionNumberId == undefined) {
		errorList
				.push(getLocalMessage('permanent.cutoff.validation.sactionNumber'));
	}

	if (sactionDateId == "" || sactionDateId == '0'
			|| sactionDateId == undefined) {
		errorList
				.push(getLocalMessage('permanent.cutoff.validation.sactionDate'));
	}

	if (sactionAuthorityId == "" || sactionAuthorityId == '0'
			|| sactionAuthorityId == undefined) {
		errorList
				.push(getLocalMessage('permanent.cutoff.validation.sactionAuthority'));
	}
	return errorList;
}

function resetPermanentCutOffLiveDetails() {
	$("#postMethodForm").prop('action', '');
	$("#postMethodForm").prop('action', 'PermanentCutOffLive.html');
	$("#postMethodForm").submit();
	$('.error-div').hide();
}

function saveApproval(element) {
	var errorList = [];
	errorList = validateApprovalForm(errorList)
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		return saveOrUpdateForm(element,
				"Your application for Permanent Cut-Off Saved successfully!",
				'AdminHome.html', 'saveDecision');
	}
}

function validateApprovalForm(errorList) {

	var decision = $("input:radio[name='workflowActionDto.decision']").filter(
			":checked").val();

	var remarks = $("#comments").val();
	var initiatorDecision = $("#decisionInitiator").val();

	if (initiatorDecision != undefined && initiatorDecision == "SUBMITTED") {
		decision = "SUBMITTED";
	}
	if (decision == null || decision == "0" || decision == "") {
		errorList.push(getLocalMessage("forefeiture.validation.descion"));
	}
	if (decision == "SEND_BACK") {
		var serEmp = $("#serverEvent").val();
		if (serEmp == null || serEmp == "0" || serEmp == "") {
			errorList.push(getLocalMessage("forefeiture.validation.event"));
		}
	}
	if (remarks == null || remarks == "0" || remarks == "") {
		errorList.push(getLocalMessage("forefeiture.validation.remark"));
	}
	return errorList;
}



function saveApprovalForLive(element) {
	var errorList = [];
	errorList = validateApprovalFormForLive(errorList)
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		return saveOrUpdateForm(element,
				"Your application for Permanent Cut-Off Saved successfully!",
				'AdminHome.html', 'saveDecision');
	}
}

function validateApprovalFormForLive(errorList) {

	var decision = $("input:radio[name='workflowActionDto.decision']").filter(
			":checked").val();

	var remarks = $("#comments").val();
	var initiatorDecision = $("#decisionInitiator").val();

	if (initiatorDecision != undefined && initiatorDecision == "SUBMITTED") {
		decision = "SUBMITTED";
	}
	if (decision == null || decision == "0" || decision == "") {
		errorList.push(getLocalMessage("forefeiture.validation.descion"));
	}
	if (decision == "SEND_BACK") {
		var serEmp = $("#serverEvent").val();
		if (serEmp == null || serEmp == "0" || serEmp == "") {
			errorList.push(getLocalMessage("forefeiture.validation.event"));
		}
	}
	if (remarks == null || remarks == "0" || remarks == "") {
		errorList.push(getLocalMessage("forefeiture.validation.remark"));
	}
	return errorList;
}



