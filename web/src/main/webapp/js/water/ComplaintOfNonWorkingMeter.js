$(document).ready(function() {
	$('.collapse').collapse('show');
	showDecision();
});

function yearLength() {
	$('.datepicker').each(function() {
		var fieldValue = $(this).val();
		if (fieldValue.length > 10) {
			$(this).val(fieldValue.substr(0, 10));
		}
	})

}

function validateInput(errorList) {

	var slumOrNonSlum = $("#slumOrNonSlum").val();
	var propertyNumber = $("#propertyNumber").val();
	var firstName = $("#firstName").val();
	var lastName = $("#lastName").val();
	var mobileNo = $("#mobileNo").val();
	var emailId = $("#emailId").val();
	var csCcn = $("#csCcn").val();
	var undertakingCheck = $("#undertaking").is(':checked');
	var slumOrNonSlum = $("#slumOrNonSlum").val();
	var propertyNumber = $("#propertyNumber").val();
	var applicationType = $("#applicationType").val();

	if ((propertyNumber == null || propertyNumber == "") && slumOrNonSlum == "N") {
		// errorList.push("Please Enter Sac No."); removed as discussed in
		// meeting
	}

	if (applicationType == null || applicationType == "" || applicationType == '0') {
		errorList.push("Please select application Type");
	}
	if (firstName == null || firstName == "") {
		errorList.push("Please Enter first Name");
	}
	if (lastName == null || lastName == "") {
		errorList.push("Please Enter last Name");
	}
	if (mobileNo == null || mobileNo == "") {
		errorList.push("Please Enter mobile Number");
	}
	if (emailId == null || emailId == "") {
		errorList.push("Please Enter Email-ID");
	}
	if (csCcn == null || csCcn == "") {
		errorList.push("Please Enter CCN");
	}
	if (!undertakingCheck) {
		errorList.push("Please Select undertaking checkbox");
	}
	if ($("#checkList0").val() == "") {
		errorList.push("Please upload the document");
	}

	return errorList;

}

function validateSacNo() {
	var errorList = [];
	var propertyNumber = $("#propertyNumber").val();
	var csCcn = $("#csCcn").val();

	var requestUrl = "ComplaintOfNonWorkingMeterService.html?validateSacNo";
	var requestData = {
		"sacNo" : propertyNumber
	};

	var ajaxResponse = __doAjaxRequest(requestUrl, 'POST', requestData, false, 'json');
	if (ajaxResponse != 'S') {
		errorList.push("Please Enter valid SAC Number");
		$("#propertyNumber").val('');
	}
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	}

}

function getCcnDetails(element) {
	var errorList = [];

	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		// var formName = findClosestElementId(element, 'form');
		var theForm = '#complaintOfNonWorkingMeterService';
		var requestData = {};
		requestData = __serializeForm(theForm);
		var divName = '.content-page';
		var ajaxResponse = doAjaxLoading('ComplaintOfNonWorkingMeterService.html?getCcnDetails', requestData, 'html', divName);
		$(divName).removeClass('ajaxloader');
		$(divName).html(ajaxResponse);
		prepareTags();
	}
	$.fancybox.close();
}

function saveOrUpdate(element) {
	var errorList = [];
	errorList = validateInput(errorList);
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		return saveOrUpdateForm(element, "Your request saved successfully!", 'AdminHome.html', 'saveApplication');
	}

}

function proceed(element) {
	var errorList = [];

	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		return saveOrUpdateForm(element, "Your request saved successfully!", 'AdminHome.html', 'approvedApplication');
	}

}

function showDecision() {
	var decision = $("#fdecision").val();

	if (decision == 'Testing of Private Meter') {
		$(".mmo").hide();
		$(".challan").show();
	} else if (decision == 'Testing of Municipal /AMR Meter') {
		$(".mmo").show();
		$(".challan").hide();
	} else {
		$(".mmo").hide();
		$(".challan").hide();
	}
}

function viewNotice(){
	var decision=$("#fdecision").val();
	var requestData = {
		'report' : decision
	}
	var URL = 'ComplaintOfNonWorkingMeterService.html?viewNotice';
	var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
	window.open(returnData, '_blank');

}