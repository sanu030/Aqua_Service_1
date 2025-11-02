function getConnectionDetails(element) {
	var conNo = $("#ccnNumber").val();
	var URL = 'ConnLinkDLink.html?getConnDetails';
	var requestData = {
		'conNo' : conNo
	}
	var divName = '.content-page';
	var ajaxResponse = doAjaxLoading(URL, requestData, 'html', divName);
	$(divName).html(ajaxResponse);
	$("#ccnNumber").val(conNo);
}

function hideShowParentConnectionBox() {
	if ($('#linkDlinkId option:selected').attr('code') == "A") {
		$(".parentConn").show();
	} else if ($('#linkDlinkId option:selected').attr('code') == "R") {
		$(".parentConn").hide();
	}
}

function checkParentCccnDetails() {
	var errorList = [];
	var parentCcnNumber = $("#parentCcnNumberId").val();

	if (parentCcnNumber == null || parentCcnNumber == "0"
			|| parentCcnNumber == "") {
		errorList
				.push(getLocalMessage("Please Enter Parent Connection Number"));
	}
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		var requestUrl = "ConnLinkDLink.html?checkParentCccnDetails";
		var requestData = {
			"parentCcnNumber" : parentCcnNumber
		};
		var ajaxResponse = __doAjaxRequest(requestUrl, 'post', requestData,
				false, 'json');
		if (ajaxResponse == 'N') {
			$("#submitBtn").attr('disabled', true);
			errorList
					.push(getLocalMessage("No Record Found For Entered Connection/Not A Parent Connection"));
		} else {
			$("#submitBtn").attr('disabled', false);
		}
		if (errorList.length > 0) {
			$("#errorDiv").show();
			displayErrorsOnPage(errorList);
		}

	}
}

function Proceed(element) {
	var errorList = [];
	errorList = validateForm(errorList);
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		return saveOrUpdateForm(element,
				getLocalMessage('Form submitted Successfully'),
				'ConnLinkDLink.html', 'saveform');
	}
}

function validateForm(errorList) {

	var linkDlinkId = $("#linkDlinkId").val();
	var parentCcnNumberId = $("#parentCcnNumberId").val();
	var CcnLinkNumberId = $("#CcnLinkNumberId").val();

	if (linkDlinkId == null || linkDlinkId == "0" || linkDlinkId == "") {
		errorList.push(getLocalMessage("Please Select Add/Remove"));
	}
	if ($('#linkDlinkId option:selected').attr('code') == "A" &&( parentCcnNumberId == null || parentCcnNumberId == "0"
			|| parentCcnNumberId == "")) {
		errorList
				.push(getLocalMessage("Please Enter Parent Connection Number"));
	}

	if ($('#linkDlinkId option:selected').attr('code') == "R"
			&& (CcnLinkNumberId == null || CcnLinkNumberId == "0" || CcnLinkNumberId == "")) {
		errorList
				.push(getLocalMessage("Connection Is Not Link With Other Connection"));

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
		return saveOrUpdateForm(
				element,
				"Your application for Connection Link-Dlink Saved successfully!",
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
