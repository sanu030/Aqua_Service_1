$(document).ready(function() {
	$('.collapse').collapse('show');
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
		errorList.push(getLocalMessage("water.AppType.validation"));
	}
	if (firstName == null || firstName == "") {
		errorList.push(getLocalMessage("water.fnameValidation"));
	}
	if (lastName == null || lastName == "") {
		errorList.push(getLocalMessage("water.lnameValidation"));
	}
	if (mobileNo == null || mobileNo == "") {
		errorList.push(getLocalMessage("water.mobValidation"));
	}
	if (emailId == null || emailId == "") {
		errorList.push(getLocalMessage("water.emailValidation"));
	}
	if (csCcn == null || csCcn == "") {
		errorList.push(getLocalMessage("water.validation.ccnNum.refund"));
	}
	if (!undertakingCheck) {
		errorList.push(getLocalMessage("water.checkValidation"));
	}
	if ($("#checkList0").val() == "") {
		errorList.push(getLocalMessage("water.uploadValidation"));
	}

	return errorList;

}

function validateSacNo() {
	var errorList = [];
	var propertyNumber = $("#propertyNumber").val();
	var csCcn = $("#csCcn").val();

	var requestUrl = "ChangeInSizeOfConnectionService.html?validateSacNo";
	var requestData = {
		"sacNo" : propertyNumber
	};

	var ajaxResponse = __doAjaxRequest(requestUrl, 'POST', requestData, false, 'json');
	if (ajaxResponse != 'S') {
		errorList.push(getLocalMessage("water.sacValidation"));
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
		var theForm = '#changeInSizeOfConnectionService';
		var requestData = {};
		requestData = __serializeForm(theForm);
		var divName = '.content-page';
		var ajaxResponse = doAjaxLoading('ChangeInSizeOfConnectionService.html?getCcnDetails', requestData, 'html', divName);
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
