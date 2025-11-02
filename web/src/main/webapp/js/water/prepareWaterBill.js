$(document).ready(function() {
	$('.collapse').collapse('show');
	$(".datepicker").datepicker({
 		dateFormat: 'dd/mm/yy', 
		changeMonth: true,
		changeYear: true
	});
	yearLength();
	selectRemark();
	selectRfpRemark();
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
	var applicationType=$("#applicationType").val();

	if ((propertyNumber == null || propertyNumber == "") && slumOrNonSlum == "N") {
		// errorList.push("Please Enter Sac No."); removed as discussed in meeting
	}

	if (applicationType == null || applicationType == "" || applicationType=='0') {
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

	var requestUrl = "PrepareWaterBillService.html?validateSacNo";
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
		var theForm = '#prepareWaterBillService';
		var requestData = {};
		requestData = __serializeForm(theForm);
		var divName = '.content-page';
		var ajaxResponse = doAjaxLoading('PrepareWaterBillService.html?getCcnDetails', requestData, 'html', divName);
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
	//errorList = validateInput(errorList);
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		return saveOrUpdateForm(element, "Your request saved successfully!", 'AdminHome.html', 'approvedApplication');
	}

}

function finalApprovalApplication(element) {
	var errorList = [];
	//errorList = validateInput(errorList);
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		return saveOrUpdateForm(element, "Your request saved successfully!", 'AdminHome.html', 'finalApprovalApplication');
	}

}



function showConfirmBoxToProceed(element) {
	var errMsgDiv = '.child-popup-dialog';
	var message = '';
	var no = getLocalMessage('eip.commons.no');
	var yes = getLocalMessage('eip.commons.yes');

	message += '<h5 class=\'text-center text-blue-2 padding-5\'>' + "Are you sure you want to go ahead without changing anything?" + '</h5>';

	message += '<div class=\'text-center\'><input type=\'button\' class= "btn btn-success" value=\'' + yes + '\'  id=\'btnNo\' onclick="getChecklist(this)"/> &nbsp'
			+ '<input type=\'button\' class= "btn btn-danger" value=\'' + no + '\'  id=\'no\' ' + ' onclick="closeBox()"/></div>';
	$(errMsgDiv).addClass('ok-msg').removeClass('warn-msg');
	$(errMsgDiv).html(message);
	$(errMsgDiv).show();
	$('#btnNo').focus();
	showModalBoxWithoutClose(errMsgDiv);
}

function closeBox() {
	$.fancybox.close();
}

function selectRemark() {
	var remark = $('#headClerkRemark option:selected').attr('code')
	if (remark == "BGN") {
		$(".uploadClass").show();
		$(".pendingRemarkClass").hide();
	} else if (remark == "RFP") {
		$(".uploadClass").hide();
		$(".pendingRemarkClass").show();
	} else {
		$(".uploadClass").hide();
		$(".pendingRemarkClass").hide();
	}
	$(".finalRemarkClass").hide();
}

function selectRfpRemark() {
	var rfpRemark = $('#rfpRemark option:selected').attr('code');
	if (rfpRemark == "OTHR") {
		$(".finalRemarkClass").show();
	} else {
		$(".finalRemarkClass").hide();
	}
}