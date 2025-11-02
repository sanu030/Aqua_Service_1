$(document).ready(function() {

	var date = $("#cutOffDate").val();
	$(".fromDateClass").datepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		changeYear : true,
		minDate : date,
		maxDate : '-0d'
	});
	
	var lastCutOffDate=$("#lastCutOffEditId").val();
	$('.selectAfterLastCutDate').datepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		changeYear : true,
		minDate : lastCutOffDate,
		maxDate : '-0d'
	});

	
	var chkCutMtrRead = $("#cutMeterRead").val();
	if (chkCutMtrRead == "Y") {
		if (!$("#metered").prop("checked")) {
			$("#cutMeterReadingNotAvailable").prop("checked", true);
			$("#meterCutOffReading").attr('disabled', true);
		} else {
			$("#cutMeterReadingNotAvailable").prop("checked", false);
			$("#meterCutOffReading").attr('disabled', false);
		}

	} else {
		if ($("#metered").prop("checked")) {
			$("#cutMeterReadingNotAvailable").prop("checked", false);
			$("#meterCutOffReading").attr('disabled', false);
		}

	}
	showHideMeterDetails();

	showHideCutMeterReadingCheckBox();
	/* showHideMeterDetailsRestoration(); */
	showHideMeterDetailsForSendBackEdit();
	
	 $("#newMeterMake").on('change',function(){
		 
		 var errorList = [];
		 var errorList=meterOwnershipCheck(errorList);
		 if(errorList.length!=0){
		   displayErrorsOnPage(errorList);
			}else{
				$("#errorDiv").hide();
			}
		 });
	 $("#ownership").on('change',function(){
		 if ($('#ownership option:selected').attr('code') == "P") {
			 $("#meterManYear").show();
		 } else {
			 $("#meterManYear").hide();
			 $("#manufacturingYear").val("");
			 $("#manufacturingYear").trigger("chosen:updated");
		 }
		 
		 var errorList = [];
		 var errorList=meterOwnershipCheck(errorList);
		 if(errorList.length!=0){
		   displayErrorsOnPage(errorList);
			}else{
				$("#errorDiv").hide();
			}
		 });
	
	/*this is for restoreApprovalView*/	 
	if ($('#ownership option:selected').attr('code') == "P"){
		$('#meterManYear').show();
	} else {
		$("#meterManYear").hide();
	}

});


function meterOwnershipCheck(errorList){
	
	var meterOwnerShipValidation =$('#ownership option:selected').attr('code');
     if(meterOwnerShipValidation==="A" && meterOwnerShipValidation !== undefined){
    
			var meterMakeValidation= $('#newMeterMake option:selected').attr('code');
			if(meterMakeValidation !== null && meterMakeValidation !== undefined){
			if(!(meterMakeValidation==="ACTARIS" || meterMakeValidation==="ARAD" ||meterMakeValidation==="CHETAS" || meterMakeValidation==="AMRACTARIS" || meterMakeValidation==="AMRARAD" || meterMakeValidation==="AMRCHETAS" ||meterMakeValidation==="AMRITRON" || meterMakeValidation==="ITRON" )){
				errorList.push("Please Select Correct Meter Ownership");
			    }
		    }
		
		}else if(meterOwnerShipValidation==="P" || meterOwnerShipValidation==="M" || meterOwnerShipValidation==="U"){
			   var meterMakeValidation= $('#newMeterMake option:selected').attr('code');
			   if(meterMakeValidation != null && meterMakeValidation !== undefined){
				   
				   if (meterOwnerShipValidation === "P" && meterMakeValidation !== "ITRON" && (meterMakeValidation === "ACTARIS" || meterMakeValidation === "ARAD" || meterMakeValidation === "CHETAS" || meterMakeValidation === "AMRACTARIS" || meterMakeValidation === "AMRARAD" || meterMakeValidation === "AMRCHETAS" || meterMakeValidation === "AMRITRON")) {
					   errorList.push("Please Select Correct Meter Ownership");
				   }
				   else if (meterOwnerShipValidation !== "P" && (meterMakeValidation === "ACTARIS" || meterMakeValidation === "ARAD" || meterMakeValidation === "CHETAS" || meterMakeValidation === "AMRACTARIS" || meterMakeValidation === "AMRARAD" || meterMakeValidation === "AMRCHETAS" || meterMakeValidation === "AMRITRON" || meterMakeValidation === "ITRON")) {
					   errorList.push("Please Select Correct Meter Ownership");
				   }
               }
			
			}
     return errorList;
	}

function showHideMeterReading() {
	

	if (!$("#cutMeterReadingNotAvailable").prop("checked")) {
		$("#meterCutOffReading").attr('disabled', false);

	} else {
		$("#meterCutOffReading").attr('disabled', true);
		$("#meterCutOffReading").val("");
	}
}
function showHideCutMeterReadingCheckBox() {
	
	if (!$("#metered").prop("checked")) {

		$("#cutMeterReadingNotAvailable").attr("disabled", true);
		$("#cutMeterReadingNotAvailable").prop("checked", true);
		$("#meterCutOffReading").attr('disabled', true);
	} else {

		$("#cutMeterReadingNotAvailable").attr("disabled", false);

	}
}
function showHideMeterReadomgAndCheckBox() {
	if (!$("#metered").prop("checked")) {

		$("#cutMeterReadingNotAvailable").attr("disabled", true);
		$("#cutMeterReadingNotAvailable").prop("checked", true);
		$("#meterCutOffReading").attr('disabled', true);
	} else {

		$("#cutMeterReadingNotAvailable").attr("disabled", false);
		$("#meterCutOffReading").attr('disabled', false);
	}
}
function removeMeterOptions() {
	if (!$("#metered").prop("checked")) {
		/* alert("hiding"); */
		$('#meterCutOffReasonId option[code="NEW"]').hide();
		$('#meterCutOffReasonId option[code="SRN"]').hide();
		$('#meterCutOffReasonId option[code="MFP"]').hide();
		$('#meterCutOffReasonId option[code="CRP"]').show();
		$('#ownership option[code="U"]').hide();
	} else {
		/* alert("showing"); */
		$('#meterCutOffReasonId option[code="CRP"]').remove();
		$('#meterCutOffReasonId option[code="NEW"]').show();
		$('#meterCutOffReasonId option[code="SRN"]').show();
		$('#meterCutOffReasonId option[code="MFP"]').show();
	}
}
function removeCTRMeterOptions() {
	if (!$("#metered").prop("checked")) {

		$('#cutOffReason option[code="MFP"]').hide();
		$('#cutOffReason option[code="MVP"]').hide();
		$('#cutOffReason option[code="CMS"]').hide();
		$('#cutOffReason option[code="SRN"]').hide();

	} else {

		$('#cutOffReason option[code="MFP"]').show();
		$('#cutOffReason option[code="MVP"]').show();
		$('#cutOffReason option[code="CMS"]').show();
		$('#cutOffReason option[code="SRN"]').show();
	}
}

function showHideMeterDetails() {
	
	
	
	if (($('#meterCutOffReasonId option:selected').attr('code') == "NEW")
			|| ($('#meterCutOffReasonId option:selected').attr('code') == "SRN") || ($('#meterCutOffReasonId option:selected').attr('code') == "MFC")) {
		$("#selectHideShow").show();
		$("#newMeteredRes").val("Y")
		$("#newMeterCheckBoxId").val("Y");
		$("#newMeterCost").attr('disabled', false);
		$("#newMeterMake").attr('disabled', false);
		$("#newMeterNo").attr('disabled', false);
		$("#ownership").attr('disabled', false);
		$("#maxMeterReading").attr('disabled', false);
		$("#mmMeterSizeId").attr('disabled', false);
		$('#ownership option[code="U"]').hide();
	} else {
		$("#newMeterCheckBoxId").val("N");
		$("#newMeteredRes").val("N")
		$("#selectHideShow").hide();

	}
}
function showHideMeterDetailsForSendBackEdit() {
	
	
	if (!$("#metered").prop("checked")) {
		/* alert("hiding"); */
		$('#meterRestoreReason_id option[code="NEW"]').hide();
		$('#meterRestoreReason_id option[code="SRN"]').hide();
		$('#meterRestoreReason_id option[code="MFP"]').hide();
		$('#meterRestoreReason_id option[code="MFC"]').hide();
		$('#ownership option[code="U"]').hide();
	} else {
		/* alert("showing"); */
		$('#meterRestoreReason_id option[code="NEW"]').show();
		$('#meterRestoreReason_id option[code="SRN"]').show();
		$('#meterRestoreReason_id option[code="MFP"]').show();
		$('#meterRestoreReason_id option[code="MFC"]').show();
	}
	if (($('#meterRestoreReason_id option:selected').attr('code') == "NEW")
			|| ($('#meterRestoreReason_id option:selected').attr('code') == "SRN") || ($('#meterRestoreReason_id option:selected').attr('code') == "MFC")) {
		$("#selectHideShow1").show();
		$("#newMeteredRes").val("Y")
		$("#newMeterCheckBoxId").val("Y");

		$("#newMeterCost").attr('disabled', false);
		$("#newMeterMake").attr('disabled', false);
		$("#newMeterNo").attr('disabled', false);
		$("#ownership").attr('disabled', false);
		$("#maxMeterReading").attr('disabled', false);
		$("#mmMeterSizeId").attr('disabled', false);
		$('#ownership option[code="U"]').hide();

	} else {
		$("#newMeterCheckBoxId").val("N");
		$("#newMeteredRes").val("N")
		$("#selectHideShow1").hide();

	}
}

function hideMeterReadingForMeterRestoration() {
	if (!$("#metered").prop("checked")) {
		$('#resReading').attr('disabled', true);
	} else {
		$('#resReading').attr('disabled', false);
	}
}

/*
 * function showHideMeterDetailsRestoration() {  if
 * ($("#newMeteredRes").val() == "Y") { $("#selectHideShow1").show(); } else {
 * $("#selectHideShow1").hide(); } }
 */
function saveMeterRestorationDetails(element) {


	var errorList = [];
	errorList = validateRestoreForm(errorList);
	errorList = meterOwnershipCheck(errorList);
	errorList = validateMeterManYear(errorList);
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		return saveOrUpdateForm(element, "", 'AdminHome.html', 'saveform');
	}
}

function validateRestoreForm(errorList) {
	
	var rstDate = $("#resDate").val();
	var rstReading = $("#restoreReadingId").val();
	var rstSanctionNumber = $("#sanctionNumber").val();
	var rstmeterRestoreReasonId = $("#meterCutOffReasonId").val();

	if (rstDate == null || rstDate == "0" || rstDate == "") {
		errorList.push(getLocalMessage("water.meterRes.validationMSG.resDate"));
	}
	if (rstReading == null || rstReading == "") {
		errorList
				.push(getLocalMessage("water.meterCutOff.validationMSG.restoreReading"));
	}
	if (rstSanctionNumber == null || rstSanctionNumber == "0"
			|| rstSanctionNumber == "") {
		errorList
				.push(getLocalMessage("water.meterCutOff.validationMSG.sanctionNo"));
	}
	if (rstmeterRestoreReasonId == null || rstmeterRestoreReasonId == "0"
			|| rstmeterRestoreReasonId == "") {
		errorList
				.push(getLocalMessage("water.meterCutOff.validationMSG.reason"));
	}

	if (($('#meterCutOffReasonId option:selected').attr('code') == "NEW")
			|| ($('#meterCutOffReasonId option:selected').attr('code') == "SRN") || ($('#meterCutOffReasonId option:selected').attr('code') == "MFC")) {

		var mtrNumber = $("#newMeterNo").val();
		var mtrMake = $("#newMeterMake").val();
		var mtrCost = $("#newMeterCost").val();
		var mtrMxReading = $("#maxMeterReading").val();
		var mtrSize = $("#mmMeterSizeId").val();
		var mtrOwner = $("#ownership").val();

		if (mtrNumber == null || mtrNumber == "0" || mtrNumber == "") {
			errorList
					.push(getLocalMessage("water.meterRes.validationMSG.newMeterNo"));
		}
		if (mtrMake == null || mtrMake == "0" || mtrMake == "") {
			errorList
					.push(getLocalMessage("water.meterRes.validationMSG.newMeterMake"));
		}
		if (mtrMxReading == null || mtrMxReading == "0" || mtrMxReading == "") {
			errorList
					.push(getLocalMessage("water.meterRes.validationMSG.maxReading"));
		}
		if (mtrSize == null || mtrSize == "0" || mtrSize == "") {
			errorList
					.push(getLocalMessage("water.meterRes.validationMSG.size"));
		}
		if (mtrOwner == null || mtrOwner == "0" || mtrOwner == "") {
			errorList
					.push(getLocalMessage("water.meterRes.validationMSG.meterOwnership"));
		}
		if (($('#ownership option:selected').attr('code') == "M")
				|| ($('#ownership option:selected').attr('code') == "A")
				|| ($('#ownership option:selected').attr('code') == "U")) {
			if (mtrCost == null || mtrCost == "0" || mtrCost == "") {
				errorList
						.push(getLocalMessage("water.meterRes.validationMSG.newMeterCost"));
			}
		}

	}

	return errorList;
}

function validateApprovalFormForCutOff(errorList) {

	var meterReadingFlag_id = $("#cutMeterReadingNotAvailable_id").val();
	var date_id = $("#cutOffDate").val();
	var sanction_id = $("#sanctionNumber").val();
	var reason_id = $("#meterCutOffReasonId").val();
	var cutOffReading_id = $("#meterCutOffReading_id").val();

	if ($("#metered").prop("checked")) {
		if ($("#cutMeterReadingNotAvailable_id").prop("checked")) {
			if (cutOffReading_id == null || cutOffReading_id == "0"
					|| cutOffReading_id == "") {
				errorList
						.push(getLocalMessage("water.meterCutOff.validationMSG.meterReading"));
			}
		}
		/*
		 * if (meterReadingFlag_id == "Y") { }
		 */

	}

	if (date_id == null || date_id == "0" || date_id == "") {
		errorList.push(getLocalMessage("water.meterCutOff.validationMSG.date"));
	}
	if (sanction_id == null  || sanction_id == "") {
		errorList
				.push(getLocalMessage("water.meterCutOff.validationMSG.sanctionNo"));
	}
	if (reason_id == null || reason_id == "0" || reason_id == "") {
		errorList
				.push(getLocalMessage("water.meterCutOff.validationMSG.reason"));
	}
	var decision = $("input:radio[name='workflowActionDto.decision']").filter(
			":checked").val();

	var remarks = $("#comments").val();
	var initiatorDecision = $("#decisionInitiator").val();

	if (initiatorDecision != undefined && initiatorDecision == "SUBMITTED") {
		decision = "SUBMITTED";
	}
	if (decision == null || decision == "0" || decision == "") {
		errorList
				.push(getLocalMessage("construct.demolition.validation.decision"));
	}

	if (decision == "SEND_BACK") {
		/*var serEmp = $("#serverEvent").val();
		
		if (serEmp == null || serEmp == "0" || serEmp == "") {
			errorList.push(getLocalMessage("forefeiture.validation.event"));
		}*/
	}

	if (remarks == null || remarks == "0" || remarks == "") {
		errorList.push(getLocalMessage("forefeiture.validation.remark"));
	}
	return errorList;
}

function saveCutOffForm(element) {

	var errorList = [];
	errorList = validateApprovalFormForCutOff(errorList)
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		return saveOrUpdateForm(element,
				"Your application for Cut-Off saved successfully!",
				'AdminHome.html', 'saveDecision');
	}
}

function saveMeterRestorationForm(element) {


	var errorList = [];
	errorList = validateApprovalFormForRestoration(errorList)
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		return saveOrUpdateForm(element,
				"Your application for Restoration saved saved successfully!",
				'AdminHome.html', 'saveDecision');
	}

	/*
	 * var decision = $("input:radio[name='workflowActionDto.decision']")
	 * .filter(":checked").val(); if (decision == "" || decision == null) {
	 * $("#errorDivId") .html(
	 * getLocalMessage("construct.demolition.validation.decision")) .show();
	 * $("#validationerrordiv").hide(); return false; } if ($('#comments').val() ==
	 * "") { $("#errorDivId").html(
	 * getLocalMessage("construct.demolition.validation.remark")) .show();
	 * $("#validationerrordiv").hide(); return false; }
	 * 
	 * return saveOrUpdateForm(element, "Your application for Restoration saved
	 * successfully!", 'AdminHome.html', 'saveDecision');
	 */
}
function validateApprovalFormForRestoration(errorList) {
	
	var rstDate = $("#resDate").val();
	var rstReading = $("#resReading").val();
	var rstSanctionNumber = $("#sanctionNumber").val();
	var rstmeterRestoreReasonId = $("#meterRestoreReason_id").val();

	if (rstDate == null || rstDate == "0" || rstDate == "") {
		errorList.push(getLocalMessage("water.meterCutOff.validationMSG.date"));
	}
	if (rstReading == null || rstReading == "") {
		errorList
				.push(getLocalMessage("water.meterCutOff.validationMSG.restoreReading"));
	}
	if (rstSanctionNumber == null || rstSanctionNumber == "0"
			|| rstSanctionNumber == "") {
		errorList
				.push(getLocalMessage("water.meterCutOff.validationMSG.sanctionNo"));
	}
	if (rstmeterRestoreReasonId == null || rstmeterRestoreReasonId == "0"
			|| rstmeterRestoreReasonId == "") {
		errorList
				.push(getLocalMessage("water.meterCutOff.validationMSG.reason"));
	}

	var decision = $("input:radio[name='workflowActionDto.decision']").filter(
			":checked").val();

	var remarks = $("#comments").val();
	var initiatorDecision = $("#decisionInitiator").val();

	if (initiatorDecision != undefined && initiatorDecision == "SUBMITTED") {
		decision = "SUBMITTED";
	}
	if (decision == null || decision == "0" || decision == "") {
		errorList
				.push(getLocalMessage("construct.demolition.validation.decision"));
	}

	if (decision == "SEND_BACK") {
	/*	var serEmp = $("#serverEvent").val();
		if (serEmp == null || serEmp == "0" || serEmp == "") {
			errorList.push(getLocalMessage("forefeiture.validation.event"));
		}*/
	}

	if (remarks == null || remarks == "0" || remarks == "") {
		errorList.push(getLocalMessage("forefeiture.validation.remark"));
	}
	if (($('#meterRestoreReason_id option:selected').attr('code') == "NEW")
			|| ($('#meterRestoreReason_id option:selected').attr('code') == "SRN") || ($('#meterRestoreReason_id option:selected').attr('code') == "MFC")) {

		var mtrNumber = $("#newMeterNo").val();
		var mtrMake = $("#newMeterMake").val();
		var mtrCost = $("#newMeterCost").val();
		var mtrMxReading = $("#maxMeterReading").val();
		var mtrSize = $("#mmMeterSizeId").val();
		var mtrOwner = $("#ownership").val();

		if (mtrNumber == null || mtrNumber == "0" || mtrNumber == "") {
			errorList
					.push(getLocalMessage("water.meterRes.validationMSG.newMeterNo"));
		}
		if (mtrMake == null || mtrMake == "0" || mtrMake == "") {
			errorList
					.push(getLocalMessage("water.meterRes.validationMSG.newMeterMake"));
		}
		if (mtrMxReading == null || mtrMxReading == "0" || mtrMxReading == "") {
			errorList
					.push(getLocalMessage("water.meterRes.validationMSG.maxReading"));
		}
		if (mtrSize == null || mtrSize == "0" || mtrSize == "") {
			errorList
					.push(getLocalMessage("water.meterRes.validationMSG.size"));
		}
		if (mtrOwner == null || mtrOwner == "0" || mtrOwner == "") {
			errorList
					.push(getLocalMessage("water.meterRes.validationMSG.meterOwnership"));
		}
		if (($('#ownership option:selected').attr('code') == "M")
				|| ($('#ownership option:selected').attr('code') == "A")
				|| ($('#ownership option:selected').attr('code') == "U")) {
			if (mtrCost == null || mtrCost == "0" || mtrCost == "") {
				errorList
						.push(getLocalMessage("water.meterRes.validationMSG.newMeterCost"));
			}
		}

	}
	return errorList;
}
function addCommentInMeterCutOffApproval(obj){
	
	var decision = $("input:radio[name='workflowActionDto.decision']").filter(
	":checked").val();
	if(decision=="APPROVED"){
		$("#comments").val("Approved Successfully")
	}else{
		 $("#comments").val("");
	}
}
function addCommentInMeterMeterRestoreApproval(obj){
	
	var decision = $("input:radio[name='workflowActionDto.decision']").filter(
	":checked").val();
	if(decision=="APPROVED"){
		$("#comments").val("Approved Successfully")
	}else{
		 $("#comments").val("");
	}
}

function validateMeterManYear(errorList) {
	if ($('#ownership option:selected').attr('code') == "P") {
		var manufacturedId = $("#manufacturingYear").val();
		if (manufacturedId == 0 || manufacturedId == "" || manufacturedId == null) {
			errorList.push(getLocalMessage("Please Select Meter Manufacturing Year"));
		}
	}
	return errorList;
}