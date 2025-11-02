$(document).ready(function() {
	$('.collapse').collapse('show');
	$(".datepicker").datepicker({
 		dateFormat: 'dd/mm/yy', 
		changeMonth: true,
		changeYear: true
	});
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


	return errorList;

}

function validateSacNo() {
	var errorList = [];
	var propertyNumber = $("#propertyNumber").val();
	var csCcn = $("#csCcn").val();

	var requestUrl = "ConnectionRestorationService.html?validateSacNo";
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
		var theForm = '#connectionRestorationService';
		var requestData = {};
		requestData = __serializeForm(theForm);
		var divName = '.content-page';
		var ajaxResponse = doAjaxLoading('ConnectionRestorationService.html?getCcnDetails', requestData, 'html', divName);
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
	errorList = validateData(errorList);
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		return saveOrUpdateForm(element, "Your request saved successfully!", 'AdminHome.html', 'approvedApplication');
	}

}

function validateData(errorList) {
	var decision = $("input:radio[name='workflowActionDto.decision']").filter(":checked").val();
	if (decision == undefined || decision == "") {
		errorList.push("Please Select Decision");
	}
	if ($("#checkList0").val() == "") {
		errorList.push("Please upload the document");
	}
	return errorList;
}

function checkValidation() {
	var errorList = [];
	var decision = $("input:radio[name='workflowActionDto.decision']").filter(":checked").val();
	if (decision == undefined || decision == "") {
		errorList.push("Please Select Decision");
	} else if (decision == "SEND_BACK") {
		if ($("#serverEvent").val() == "0" || $("#serverEvent").val() == null) {
			errorList.push("Please Select Event");
		}
		if ($("#eventEmp").val() == null) {
			errorList.push("Please Select Employee");
		}
	} else if (decision == "FORWARD_TO_EMPLOYEE") {
		if ($("#roleType").val() == "0" || $("#roleType").val() == null) {
			errorList.push("Please Select Role");
		}
		if ($("#empId").val() == null) {
			errorList.push("Please Select Employee");
		}
	}
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
		return false;
	}
	return true;
}

function challanApprovalApplication(element) {
	if(checkValidation()){
		return saveOrUpdateForm(element, "Your request saved successfully!", 'AdminHome.html', 'challanApprovalApplication');
	}

}

function aoApprovalApplication(element) {
	var errorList = [];
	var decision = $("input:radio[name='workflowActionDto.decision']").filter(":checked").val();
	if (decision == undefined || decision == "") {
		errorList.push("Please Select Decision");
	} 
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
		
	}
	return saveOrUpdateForm(element, "Your request saved successfully!", 'AdminHome.html', 'aoApprovedApplication');
}

function complianceApproval(element){
	if(checkValidation()){
		var errorList = [];
		var decision = $("input:radio[name='workflowActionDto.decision']").filter(":checked").val();
		if (decision == "APPROVED" && $("#desgn").val() == 'SEWW') {
			if ($("#restorationDate").val() == '' || $("#restorationDate").val() == null || $("#restorationDate").val() == undefined)
				errorList.push("Please Select restoration date");
		}
		if (errorList.length > 0) {
			$("#errorDiv").show();
			displayErrorsOnPage(errorList);
			return false;
		}
		return saveOrUpdateForm(element, "Your request saved successfully!", 'AdminHome.html', 'complainceApprovedApplication');
	}
}

function finalApproval(element) {
	if (checkValidation()) {
		return saveOrUpdateForm(element, "Your request saved successfully!", 'AdminHome.html', 'finalApprovedApplication');
	}
}



function updateData(element) {
	var errorList = [];
	errorList = validateData(errorList);
	if($("#chargesSectionLbl1").val()=='0' && $("#tax1Amnt").val()!=""){
		errorList.push("Please Select tax name");
	}
	if($("#chargesSectionLbl2").val()=='0' && $("#tax2Amnt").val()!=""){
		errorList.push("Please Select tax name");
	}
	if($("#chargesSectionLbl3").val()=='0' && $("#tax3Amnt").val()!=""){
		errorList.push("Please Select tax name");
	}
	if($("#chargesSectionLbl4").val()=='0' && $("#tax4Amnt").val()!=""){
		errorList.push("Please Select tax name");
	}
	if($("#chargesSectionLbl5").val()=='0' && $("#tax5Amnt").val()!=""){
		errorList.push("Please Select tax name");
	}
	if($("#chargesSectionLbl6").val()=='0' && $("#tax6Amnt").val()!=""){
		errorList.push("Please Select tax name");
	}
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		return saveOrUpdateForm(element, "Your request saved successfully!", 'AdminHome.html', 'hcbApprovedApplication');
	}
}
