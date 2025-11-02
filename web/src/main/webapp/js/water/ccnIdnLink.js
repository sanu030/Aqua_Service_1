$(document).ready(function() {
	
	$("#submitBtn").attr('disabled', true);
	$(".idnNum").hide();
	var vFlag= $("#viewFlag").val();
	if(vFlag=='Y'){
		$(".idnNum").show();
		$("#submitBtn").attr('disabled', false);
	}else if ($("#consumerNameId").val()!="" && $("#ccnNumber").val()!=""){
		$(".idnNum").show();
		$("#submitBtn").attr('disabled', false);
	}
	
});

function getConnectionDetails(element) {
	var conNo = $("#ccnNumber").val();
	var URL = 'CcnIdnLink.html?getConnDetails';
	var requestData = {
		'conNo' : conNo
	}
	var divName = '.content-page';
	var ajaxResponse = doAjaxLoading(URL, requestData, 'html', divName);
	$(divName).html(ajaxResponse);
	$("#ccnNumber").val(conNo);
	$("#submitBtn").attr('disabled', false);
	$(".idnNum").show();
}

function getIdnDetails() {
	var errorList = [];
	var idnNumber = $("#idnNumber").val();

	if (idnNumber == null || idnNumber == "0" || idnNumber == "") {
		errorList.push(getLocalMessage("Please Enter IDN Number"));
	}
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		var requestUrl = "CcnIdnLink.html?getIdnDetails";
		var requestData = {
			"idnNumber" : idnNumber
		};
		var ajaxResponse = __doAjaxRequest(requestUrl, 'post', requestData,
				false, 'json');

		if (ajaxResponse.csCcn != null) {
			$("#submitBtn").attr('disabled', true);
			errorList
					.push(getLocalMessage("IDN Is Already Link With CCN NUmber-")
							+ ajaxResponse.csCcn);
		}else if(ajaxResponse.csStatus=="P"){
			$("#submitBtn").attr('disabled', true);
			errorList
					.push(getLocalMessage("IDN Number Is Pending For Approval"));
		} else if (ajaxResponse.csName == null || ajaxResponse.csName == "0"
				|| ajaxResponse.csName == "") {
			$("#submitBtn").attr('disabled', true);
			errorList
					.push(getLocalMessage("No Record Found For Entered IDN Number-")
							+ idnNumber);
		} else {
			$("#idnCcnName").val(ajaxResponse.csName);
			$("#submitBtn").attr('disabled', false);
		}
		if (errorList.length > 0) {
			$("#errorDiv").show();
			displayErrorsOnPage(errorList);
		}

	}
}

function Proceed(element) {
	return saveOrUpdateForm(element,
			getLocalMessage('Form submitted Successfully'), 'CcnIdnLink.html',
			'saveform');
}

function saveApproval(element) {
	var errorList = [];
	errorList = validateApprovalForm(errorList)
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		return saveOrUpdateForm(element,
				"Your application for Updating CCN-IDN Saved successfully!",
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
