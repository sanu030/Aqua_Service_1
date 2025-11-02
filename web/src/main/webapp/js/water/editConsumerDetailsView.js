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
function viewWithoutChangeCcnDetails(){
		var returnData = __doAjaxRequest(
				'EditCCNConsumerDetails.html?viewWithoutChangeCcnDetails', 'POST', null,false, 'html');
		openPopupWithResponse(returnData);
		prepareTags();
}