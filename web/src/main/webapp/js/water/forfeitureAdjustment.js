$(document).ready(function() {
	$(".datepicker").datepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		changeYear : true,
		maxDate : '0'
	});
	$(".datepicker").keyup(function(e) {
		if (e.keyCode != 8) {
			if ($(this).val().length == 2) {
				$(this).val($(this).val() + "/");
			} else if ($(this).val().length == 5) {
				$(this).val($(this).val() + "/");
			}
		}
	});
	showSum();
	$("input:radio[name='workflowActionDto.decision']").click(function() {

		if ($(this).attr("value") == "APPROVED") {
			$('#sanctionNo').attr("disabled", false);
			$('#sanctionDate').attr("disabled", false);
		} else {
			$('#sanctionNo').val('');
			$('#sanctionDate').val('');
			$('#sanctionNo').attr("disabled", true);
			$('#sanctionDate').attr("disabled", true);
		}
	});
	$("#comments").val('');
	$('#reason').attr("maxlength", 200);
	$('#firstRemark').attr("maxlength", 200);
});

function searchIDNNo(formUrl, actionParam) {
	var errorList = [];
	var idnNumber = $("#idnNumber").val().toUpperCase();

	try {
		if (idnNumber == "")
			throw getLocalMessage("forefeiture.validation.idn");
		var oldIdnregexPattern = /^[a-zA-Z]{5}\d{6}$/;
		var newIdnregexPattern = /^[a-zA-Z]{5}\d{7}$/;
		var appId = /^\d{12}$/;

		if (!(oldIdnregexPattern.test(idnNumber) || newIdnregexPattern.test(idnNumber) || appId.test(idnNumber))) {
			throw getLocalMessage("forefeiture.validation.valid.idnNo");
		}
		var divName = '.content-page';
		var requestData = {
			"idnNumber" : idnNumber
		};
		var ajaxResponse = doAjaxLoading(formUrl + '?' + actionParam, requestData, 'html', divName);
		$(divName).removeClass('ajaxloader');
		$(divName).html(ajaxResponse);
		prepareTags();
		
		$("#idnNumber").val(idnNumber);
		var totalAmount = $('#totalAmount').val();
		if (totalAmount != "0") {
			$("#idnNumber").attr("readOnly", "true");
		}

	} catch (err) {
		$("#errorDiv").show();
		errorList.push(err);
		displayErrorsOnPage(errorList);
	}
}

function Proceed(element) {
	var errorList = [];
	errorList = validateForm(errorList);
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		return saveOrUpdateForm(element, getLocalMessage('Form submitted Successfully'), 'ForfeitureAdjustment.html', 'saveform');
	}
}

function validateForm(errorList) {

	var firstRemark = $("#firstRemark").val();
	var reason = $("#reason").val();
	var totalAmount = $("#totalAmount").val();
	
	if (totalAmount == null || totalAmount == "0" || totalAmount == "") {
		errorList.push(getLocalMessage("forefeiture.validation.total.amnt"));
	}
	if (firstRemark == null || firstRemark == "0" || firstRemark == "") {
		errorList.push(getLocalMessage("forefeiture.validation.first.remark"));
	}
	if (reason == null || reason == "0" || reason == "") {
		errorList.push(getLocalMessage("forefeiture.validation.reason"));
	}

	return errorList;
}

function showSum() {

	var amnt1 = parseFloat(Math.round($("#tax1amnt").text()));
	var amnt2 = parseFloat(Math.round($("#tax2amnt").text()));
	var amnt3 = parseFloat(Math.round($("#tax3amnt").text()));
	var gtotal = 0;
	if (amnt1 == 'NaN') {
		amnt1 = 0;
	}
	if (amnt2 == 'NaN') {
		amnt2 = 0;
	}
	if (amnt3 == 'NaN') {
		amnt3 = 0;
	}
	gtotal = amnt1 + amnt2 + amnt3;
	$('#totalAmount').val(gtotal);
}

function saveApproval(element) {

	var errorList = [];
	errorList = validateApprovalForm(errorList)
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		return saveOrUpdateForm(element, "Your application for Forfeiture Adjustment Saved successfully!", 'AdminHome.html', 'saveDecision');
	}
}

function validateApprovalForm(errorList) {

	var decision = $("input:radio[name='workflowActionDto.decision']").filter(":checked").val();
	var sanctionDate = $("#sanctionDate").val();
	var sanctionNo = $("#sanctionNo").val();
	var aoRemark = $("#aoRemark").val();
	var remarks = $("#comments").val();
	var initiatorDecision = $("#decisionInitiator").val();
	
	if (initiatorDecision != undefined && initiatorDecision == "SUBMITTED") {
		decision = "SUBMITTED";
	}
	if (decision == null || decision == "0" || decision == "") {
		errorList.push(getLocalMessage("forefeiture.validation.descion"));
	}
	if (decision == "APPROVED") {
		if (sanctionDate == null || sanctionDate == "0" || sanctionDate == "") {
			errorList.push(getLocalMessage("forefeiture.validation.sanDate"));
		}
		if (sanctionNo == null || sanctionNo == "0" || sanctionNo == "") {
			errorList.push(getLocalMessage("forefeiture.validation.sanNo"));
		}
	}/* else if (decision == "SEND_BACK") {
		var serEmp = $("#serverEvent").val();
		if (serEmp == null || serEmp == "0" || serEmp == "") {
			errorList.push(getLocalMessage("forefeiture.validation.event"));
		}
	}*/
	if (remarks == null || remarks == "0" || remarks == "") {
		errorList.push(getLocalMessage("forefeiture.validation.remark"));
	}
	return errorList;
}
