function getConnectionDetails(element) {
	var conNo = $("#ccnNumber").val();
	var URL = 'EditCcnC10Value.html?getConnDetails';
	var requestData = {
		'conNo' : conNo
	}
	var divName = '.content-page';
	var ajaxResponse = doAjaxLoading(URL, requestData, 'html', divName);
	$(divName).html(ajaxResponse);
	$("#ccnNumber").val(conNo);
}

function Proceed(element) {
	var errorList = [];
	errorList = validateForm(errorList);
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		 return saveOrUpdateForm(element, getLocalMessage('Form submitted Successfully'), 'EditCcnC10Value.html', 'saveform');
	}
}

function validateForm(errorList) {

	var ccnC1oId = $("#ccnC1oId").val();
	if (ccnC1oId == null || ccnC1oId == "0" || ccnC1oId == "") {
		errorList.push(getLocalMessage("Please Enter Ccn C10 Value "));
	} 
	return errorList;
}

function saveApproval(element) {
	var errorList = [];
	errorList = validateApprovalForm(errorList)
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		return saveOrUpdateForm(element,
				"Your application for Updating CCN-Status Saved successfully!",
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
