$(document).ready(function() {

	// for cut-off
	yearLengthForCutEdit();
	yearLengthForRestoreEdit();

	var beforeDate = $("#beforeDate").val();
	var afterDate = $("#afterDate").val();

	if (afterDate == null || afterDate == "0" || afterDate == "") {
		afterDate = '-0d';
	}
	$(".lessthancurrdate").datepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		changeYear : true,
		minDate : beforeDate,
		maxDate : afterDate,
		showTimePicker : false,
		showSecond : false,
		timeFormat : 'hh:mm:ss'
	});
	// for Restore
	var beforeDateId = $("#beforeDateId").val();
	var afterDateId = $("#afterDateId").val();

	if (afterDateId == null || afterDateId == "0" || afterDateId == "") {
		afterDateId = '-0d';
	}
	$(".restoreDate").datepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		changeYear : true,
		minDate : beforeDateId,
		maxDate : afterDateId
	});

	var meterFlag = $("#mtrFlag").val();
	if (meterFlag == "Y") {
		$("#meterCutOffReading").attr('disabled', false);
	} else {
		$("#meterCutOffReading").attr('disabled', true);
	}

	/*
	 * var restoreMeterFlag = $("#restoreMeterFlag").val(); if (restoreMeterFlag ==
	 * "Y") { $("#cutResRead").attr('disabled', false); } else {
	 * $("#cutResRead").attr('disabled', true); }
	 */

	removeMeterOptions(meterFlag);
	hideShowMeterDetails();
	
	/*this is for restoreEditView*/
	if ($('#restEditOwnership option:selected').attr('code') == "P"){
		$('#meterManYear').show();
	} else {
		$("#meterManYear").hide();
	}

});



function yearLengthForCutEdit() {
	var dateFields = $('.lessthancurrdate');
	dateFields.each(function() {
		var fieldValue = $(this).val();
		if (fieldValue.length > 10) {
			$(this).val(fieldValue.substr(0, 10));
		}
	})
}
function yearLengthForRestoreEdit() {
	var dateFields = $('.restoreDate');
	dateFields.each(function() {
		var fieldValue = $(this).val();
		if (fieldValue.length > 10) {
			$(this).val(fieldValue.substr(0, 10));
		}
	})
}
function saveMeterCutOffEditDetails(element) {

	var errorList = [];
	errorList = validateForm(errorList);
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		var status = saveOrUpdateForm(element,
				getLocalMessage('Form submitted Successfully'),
				'AdminHome.html', 'saveform');
		return status;
	}
}
function validateForm(errorList) {

	var cutOffReason = $("#cutOffReason").val();
	var sanNumber = $("#sanNumber").val().trim();
	var cutOffDate = $("#cutOffDate").val();
	var meterCutOffReading = $("#meterCutOffReading").val().trim();
	var meterFlag = $("#mtrFlag").val();

	if (cutOffReason == null || cutOffReason == "0" || cutOffReason == "") {
		errorList
				.push(getLocalMessage("water.meterCutOff.validationMSG.reason"));
	}
	if (sanNumber == null || sanNumber == "0" || sanNumber == "") {
		errorList
				.push(getLocalMessage("water.meterCutOff.validationMSG.sanctionNo"));
	}
	if (cutOffDate == null || cutOffDate == "0" || cutOffDate == "") {
		errorList.push(getLocalMessage("water.meterCutOff.validationMSG.date"));
	}
	if (meterFlag == 'Y') {
		if (meterCutOffReading == null || meterCutOffReading == "") {
			errorList
					.push(getLocalMessage("water.meterCutOff.validationMSG.meterReading"));
		}
	}
	return errorList;
}
function getConnectionCutOff(element) {

	var conNo = $("#conNumber").val();
	var URL = 'MeterCutOffEditDelete.html?getConnectionCutOffDetails';
	var requestData = {
		'conNo' : conNo
	}
	var divName = '.content-page';
	var ajaxResponse = doAjaxLoading(URL, requestData, 'html', divName);
	$(divName).removeClass('ajaxloader');
	$(divName).html(ajaxResponse);

	/*
	 * hide and show tab off list if connection is belongs to ward but status is
	 * pending
	 */
	$("#conNumber").val(conNo);
	var wardWise = $("#wardStatus").val();
	if (wardWise == "Y") {
		var pendingStatus = $("#pendingStatus").val();
		if (pendingStatus == "P") {
			$("#tab2").hide();
		} else {
			$("#tab2").show();
		}
	} else {
		$("#tab2").hide();
	}

	$("#id_cutOffDetailTable").dataTable({
		"oLanguage" : {
			"sSearch" : ""
		},
		"aLengthMenu" : [ [ 5, 10, 15, -1 ], [ 5, 10, 15, "All" ] ],
		"iDisplayLength" : 5,
		"bInfo" : true,
		"lengthChange" : true,
		"ordering" : false
	});

}

function editCutOffDetailsByCutId(cutOffId) {

	var URL = 'MeterCutOffEditDelete.html?showCutOffEditDetails';
	var requestData = {
		'cutOffId' : cutOffId
	}
	var divName = '.content-page';
	var ajaxResponse = doAjaxLoading(URL, requestData, 'html', divName);
	$(divName).removeClass('ajaxloader');
	$(divName).html(ajaxResponse);
	var meterFlag = $("#mtrFlag").val();

	if (meterFlag != "Y") {
		/* alert("hiding"); */
		$('#cutOffReason option[code="MVP"]').hide();
		$('#cutOffReason option[code="SRN"]').hide();
		$('#cutOffReason option[code="MFP"]').hide();
		$('#cutOffReason option[code="CMS"]').hide();

	} else {
		/* alert("showing"); */
		$('#cutOffReason option[code="MVP"]').show();
		$('#cutOffReason option[code="SRN"]').show();
		$('#cutOffReason option[code="MFP"]').show();
		$('#cutOffReason option[code="CMS"]').show();
	}
}

function saveCutOffRestoreEditForm(element) {

	var decision = $("input:radio[name='workflowActionDto.decision']").filter(
			":checked").val();
	if (decision == "" || decision == null) {
		$("#errorDiv").html(
				getLocalMessage("construct.demolition.validation.decision"))
				.show();
		$("#validationerrordiv").hide();
		return false;
	}
	if ($('#comments').val() == "") {
		$("#errorDiv").html(
				getLocalMessage("construct.demolition.validation.remark"))
				.show();
		$("#validationerrordiv").hide();
		return false;
	}
	return saveOrUpdateForm(element,
			"Your application for Cut-Off Edit saved successfully!",
			'AdminHome.html', 'saveDecision');
}

function getConnectionRestoration(element) {

	var conNo = $("#conNumber").val();
	var URL = 'MeterRestorationEditDelete.html?getConnectionRestoration';
	var requestData = {
		'conNo' : conNo
	}
	var divName = '.content-page';
	var ajaxResponse = doAjaxLoading(URL, requestData, 'html', divName);
	$(divName).removeClass('ajaxloader');
	$(divName).html(ajaxResponse);
	$("#conNumber").val(conNo);
	var wardWise = $("#wardWiseStatus").val();
	if (wardWise == "Y") {
		var pendingStatus = $("#restorePendingStatus").val();
		if (pendingStatus == "P") {
			$("#tab1").hide();
		} else {
			$("#tab1").show();
		}
	} else {
		$("#tab1").hide();
	}

	$("#id_RestoreDetailTable").dataTable({
		"oLanguage" : {
			"sSearch" : ""
		},
		"aLengthMenu" : [ [ 5, 10, 15, -1 ], [ 5, 10, 15, "All" ] ],
		"iDisplayLength" : 5,
		"bInfo" : true,
		"lengthChange" : true,
		"ordering" : false
	});

}
function editRestoreDetailsByRestId(restId) {

	var conNo = $("#conNumber").val();
	var URL = 'MeterRestorationEditDelete.html?showRestorationEditDetails';
	var requestData = {
		'restId' : restId,
		'conNo' : conNo

	}
	var divName = '.content-page';
	var ajaxResponse = doAjaxLoading(URL, requestData, 'html', divName);
	$(divName).removeClass('ajaxloader');
	$(divName).html(ajaxResponse);

	var restoreMeterFlag = $("#restoreMeterFlag").val();
	if (restoreMeterFlag != "Y") {
		/* alert("hiding"); */
		$('#restoreReasonId option[code="NEW"]').hide();
		$('#restoreReasonId option[code="SRN"]').hide();
		$('#restoreReasonId option[code="MFP"]').hide();
		$('#restoreReasonId option[code="MFC"]').hide();
		$('#restoreReasonId option[code="CRP"]').hide();

	} else {
		/* alert("showing"); */
		$('#restoreReasonId option[code="CRP"]').hide();
		$('#restoreReasonId option[code="NEW"]').show();
		$('#restoreReasonId option[code="SRN"]').show();
		$('#restoreReasonId option[code="MFP"]').show();
		$('#restoreReasonId option[code="MFC"]').show();
	}
}

function saveMeterRestoreEditDetails(element) {

	var errorList = [];
	errorList = validateRestoreForm(errorList);
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		var status = saveOrUpdateForm(element,
				getLocalMessage('Form submitted Successfully'),
				'AdminHome.html', 'saveform');
		return status;
	}
}

function validateRestoreForm(errorList) {

	var restoreReason = $("#restoreReasonId").val();
	var sanNumber = $("#sanNumber").val().trim();
	var restoreDate = $("#restoreDate").val();
	var meterRestoreReading = $("#cutResRead").val().trim();
	var restoreMeterFlag = $("#restoreMeterFlag").val();
	if (restoreReason == null || restoreReason == "0" || restoreReason == "") {
		errorList
				.push(getLocalMessage("water.meterCutOff.validationMSG.reason"));
	}
	if (sanNumber == null || sanNumber == "0" || sanNumber == "") {
		errorList
				.push(getLocalMessage("water.meterCutOff.validationMSG.sanctionNo"));
	}
	if (restoreDate == null || restoreDate == "0" || restoreDate == "") {
		errorList.push(getLocalMessage("water.meterCutOff.validationMSG.date"));
	}
	if (restoreMeterFlag == 'Y') {
		/* validation msg change-manish chaurasiya-29-05-19 */
		if (meterRestoreReading == null || meterRestoreReading == "") {
			errorList
					.push(getLocalMessage("water.meterRes.validationMSG.resReading"));
		}
	}
	return errorList;
}
function removeMeterOptions(metered) {

	if (metered != 'Y') {

		/* alert("hiding"); */
		$('#meterCutOffReasonId option[code="NEW"]').hide();
		$('#meterCutOffReasonId option[code="SRN"]').hide();
		$('#meterCutOffReasonId option[code="MFP"]').hide();
		$('#meterCutOffReasonId option[code="MFC"]').hide();
		$('#ownership option[code="U"]').hide();
	} else {
		/* alert("showing"); */
		$('#meterCutOffReasonId option[code="NEW"]').show();
		$('#meterCutOffReasonId option[code="SRN"]').show();
		$('#meterCutOffReasonId option[code="MFP"]').show();
		$('#meterCutOffReasonId option[code="MFC"]').show();
	}
}

function hideShowMeterDetails() {

	if (($('#restoreReasonId option:selected').attr('code') == "NEW")
			|| ($('#restoreReasonId option:selected').attr('code') == "SRN") || ($('#restoreReasonId option:selected').attr('code') == "MFC")) {
		$("#meter_details_id").show();
		$("#restoreReasonId").attr('disabled', true);
	} else {
		$('#restoreReasonId option[code="NEW"]').hide();
		$('#restoreReasonId option[code="SRN"]').hide();
		/*$('#restoreReasonId option[code="MFP"]').hide();*/
		$('#restoreReasonId option[code="MFC"]').hide();
		$("#meter_details_id").hide();

	}
}