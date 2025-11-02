$(document).ready(function() {
	$('.collapse').collapse('show');
	
	if($("#saveMode").val() == 'E'){
		$("#complaintWaterPressureTable tbody tr").each(function(i) {
			
			if($("#condNo" + i).val() == 'Y/'+ i){
				$("#condNo" + i).prop('checked', true);
			}else if ($("#condNo" + i).val() == 'N/'+ i){
			$("#condNo" + i).prop('checked', false);
		}
				});
		}
	
	var date = $("#cutOffDate").val();
	$(".fromDateClass").datepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		changeYear : true,
		minDate : date,
		maxDate : '-0d'
	});
	
	$('.lessthancurrdate').datepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		changeYear : true,
		maxDate : '-0d',
		yearRange : "-100:-0",
	});
	
	selectRemark();
	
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

	var requestUrl = "DisconnectTemporaryPermanentWaterConnection.html?validateSacNo";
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
		var theForm = '#disconnectTemporaryPermanentWaterConnection';
		var requestData = {};
		requestData = __serializeForm(theForm);
		var divName = '.content-page';
		var ajaxResponse = doAjaxLoading('DisconnectTemporaryPermanentWaterConnection.html?getCcnDetails', requestData, 'html', divName);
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
	if (remark == "CO") {
		$(".cutOffDateClass").show();
		
	} else if (remark == "NCO") {
		$(".cutOffDateClass").hide();
		
	}else{
		$(".cutOffDateClass").show();
	} 
	
}

