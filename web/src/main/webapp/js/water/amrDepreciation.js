$(document).ready(function() {

	commoncall();
	limitText();

});


function limitText(){
	jQuery('.limitText').keyup(function () { 
		  var fieldValue = $(this).val();
        if (fieldValue.length > 500) {
                $(this).val(fieldValue.substr(0, 500));
        }	   
	});
}

function ProcessMode() {
	var errorList = [];
	var depreciationMode = $('#depreciationMode').val();

	if (depreciationMode == "" || depreciationMode == "0") {
		errorList.push("Please select AMR Depreciation Type");
	}
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		var data = {
			"depreciationMode" : depreciationMode
		}
		var divName = '.content-page';
		var ajaxResponse = doAjaxLoading('amrDepreciation.html?openAmrDepreciationForm', data, 'html', divName);
		$(divName).removeClass('ajaxloader');
		$(divName).html(ajaxResponse);
		prepareTags();
		if (depreciationMode == "NEW") {
			$('.commonClass').hide();
			$('.usedClass').hide();
			$('.newClass').show();
		}
		if (depreciationMode == "USED") {
			$('.commonClass').hide();
			$('.usedClass').show();
			$('.newClass').hide();
		}
	}
}

function saveOrUpdate(element) {
	var errorList = [];
	var status = saveOrUpdateForm(element, "Your application for AMR Depreciation Saved successfully!", 'AdminHome.html', 'saveForm');
	if ($("#error").val() != null && $("#error").val() != "") {
		errorList.push($("#error").val());
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	}
	return status;
}

function saveApproval(element) {
	var errorList = [];
	var decision = $("input:radio[name='workflowActionDto.decision']").filter(":checked").val();
	if ((decision == undefined || decision == "") && $("#decision1").val()==undefined) {
		errorList.push("Please Select Decision");
	}
	if ($("#mmInspectionDate").val() == undefined || $("#mmInspectionDate").val() == null || $("#mmInspectionDate").val() == "") {
		errorList.push("Please Select Meter Inspection date");
	}
	if ($("#reasonOfDepreciation").val() == undefined || $("#reasonOfDepreciation").val() == null || $("#reasonOfDepreciation").val() == "0") {
		errorList.push("Please Select Amr Depreciation Reason");
	}
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		//var status = saveOrUpdateForm(element, "Your application for AMR Depreciation Saved successfully!", 'AdminHome.html', 'saveDecision');
		var status =false;
		var requestData = __serializeForm('#amrDepreciationForm');
		var url = 'amrDepreciation.html?saveDecision';
		var billNo = "";
		var returnData = __doAjaxRequestForSave(url, 'post', requestData, false, '', element);
		if ($.isPlainObject(returnData)) {
			var message = returnData.command.message;
			var hasError = returnData.command.hasValidationError;
			billNo = returnData.command.hiddenOtherVal;
			if (!message) {
				message = successMessage;
			}

			if (message && !hasError) {
				if (returnData.command.hiddenOtherVal == 'SERVERERROR') {
					status = showSaveResultBox(returnData, message, 'AdminHome.html');
				} else {
					if (decision == 'APPROVED' && $("#designation").val() == 'AEWW') {
						status = showSaveResultBox(returnData, message, 'ReceivableDemandEntry.html?printChallan&id='+billNo);
					}else{
						status = showSaveResultBox(returnData, message, 'AdminHome.html');
					}
					
				}
			} else if (hasError) {
				$('.error-div').html('<h2>Error Occured</h2>');
			} else
				status =  returnData;

		}

		if ($("#error").val() != null && $("#error").val() != "") {
			errorList.push($("#error").val());
			$("#errorDiv").show();
			displayErrorsOnPage(errorList);
		} else {
			if (decision == 'APPROVED' && $("#designation").val() == 'AEWW') {
				window.open("ReceivableDemandEntry.html?printChallan&id=" + billNo, "_blank");
			}
		}
		return status;
	}
}

function openAmrDepreciationFormMode(mode) {
	var errorList = [];

	errorList = validateData(mode, errorList);
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		$("#errorDiv").hide();
		var URL = "";
		var data = "";

		if (mode == "NEW") {
			URL = 'openNewAmrMeterForm';
			data = {
				"csCcn" : $('#csCcN').val()
			}
		} else {
			URL = 'openUsedAmrMeterForm';
			data = {
				"mtrNo" : $('#meterNo').val(),
				"mtrOwnrship" : $('#meterOwnerShip').val(),
				"mtrMake" : $('#meterMake').val()
			}
		}
		var divName = '.content-page';
		var ajaxResponse = doAjaxLoading('amrDepreciation.html?' + URL, data, 'html', divName);
		$(divName).removeClass('ajaxloader');
		$(divName).html(ajaxResponse);
		prepareTags();
		if ($("#error").val() != null && $("#error").val() != "") {
			errorList.push($("#error").val());
			$("#errorDiv").show();
			displayErrorsOnPage(errorList);
			if (mode == "NEW") {
				$('.commonClass').hide();
				$('.usedClass').hide();
				$('.newClass').show();
			}
			if (mode == "USED") {
				$('.commonClass').hide();
				$('.usedClass').show();
				$('.newClass').hide();
			}
		} else {
			$('.commonClass').show();
			$('.usedClass').show();
			$('.newClass').show();
			$('.disabledClass').attr("disabled","disabled");
		}
		commoncall();
	}
	if (mode == "NEW") {
		$('#meterHist').hide();
	} 
}
function commoncall(){
	var installationDate = $("#mmInstallDate").val();
	if (installationDate === undefined || installationDate == '0' || installationDate == '') {
		installationDate = '-0d';
	}
	$(".datepicker").datepicker("destroy")
	$(".datepicker").datepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		changeYear : true,
		minDate : installationDate,
		maxDate : '-0d'
	});
	yearLength();
	limitText();
}

function validateData(mode, errorList) {
	if (mode == "NEW") {
		if ($('#csCcN').val() == "" || $('#csCcN').val() == null) {
			errorList.push("Please enter CCN Number");
		}
	} else {
		if ($('#meterNo').val() == "" || $('#meterNo').val() == null) {
			errorList.push("Please enter Meter Number");
		}
		if ($('#meterOwnerShip').val() == "" || $('#meterOwnerShip').val() == "0") {
			errorList.push("Please select Meter Ownership");
		}
		if ($('#meterMake').val() == "" || $('#meterMake').val() == "0") {
			errorList.push("Please select Meter Make");
		}

	}
	return errorList;

}

function yearLength() {
	$('.datepicker').each(function() {
		var fieldValue = $(this).val();
		if (fieldValue.length > 10) {
			$(this).val(fieldValue.substr(0, 10));
		}
	})
}

function getCharges() {
	var errorList = [];
	var mode = $("#depreciationMode").val();
	
	if (mode == "USED") {
		getMeterHistory();
	}
	errorList = validateForm(mode, errorList);
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		$("#errorDiv").hide();
		var theForm = '#amrDepreciationForm';
		var requestData = {};
		requestData = __serializeForm(theForm);
		var divName = '.content-page';
		var ajaxResponse = doAjaxLoading('amrDepreciation.html?getCharges', requestData, 'html', divName);
		$(divName).removeClass('ajaxloader');
		$(divName).html(ajaxResponse);
		prepareTags();
		if ($("#error").val() != null && $("#error").val() != "") {
			errorList.push($("#error").val());
			$("#errorDiv").show();
			displayErrorsOnPage(errorList);
		}
		$('.commonClass').show();
		$('.usedClass').show();
		$('.newClass').show();
		$('.disabledClass').attr("disabled","disabled");
		yearLength();
	}
}

function validateForm(mode, errorList) {
	errorList = validateData(mode, errorList);
	var mmInspectionDate = $("#mmInspectionDate").val();
	var remark = $("#remark").val();
	var reasonOfDepreciation = $("#reasonOfDepreciation").val();

	if (mmInspectionDate == "" || mmInspectionDate == "0" || mmInspectionDate == null) {
		errorList.push("Please Select Meter Inspection Date");
	}
	if (reasonOfDepreciation == "" || reasonOfDepreciation == "0") {
		errorList.push("Please Select Reason of Depreciation");
	}
	if (remark == "" || remark == null) {
		errorList.push("Please enter Remark");
	}

	return errorList;

}

function getMeterHistory() {
	var mtrNo = $('#meterNo').val();
	var URL = 'amrDepreciation.html?getMeterHistory';
	var requestData = {
		'mtrNo': mtrNo
	}
	var ajaxResponse = __doAjaxRequest(URL, 'POST', requestData, false, 'html');
	var childPoppup = '.msg-dialog-box';
	$(childPoppup).html(ajaxResponse);
	$(childPoppup).show();
	showModalBox(childPoppup);
}

/*
 * 
 * function getCharges() { var errorList = []; if (errorList.length > 0) {
 * $("#errorDiv").show(); displayErrorsOnPage(errorList); } else {
 * $("#errorDiv").hide(); var URL = ""; var data = "";
 * 
 * URL = 'getCharges'; data = { "mmInspectionDate" :
 * $('#mmInspectionDate').val(), "remark" : $('#remark').val(),
 * "reasonOfDepreciation" : $("#reasonOfDepreciation").val() } var divName =
 * '.content-page'; var ajaxResponse = doAjaxLoading('amrDepreciation.html?' +
 * URL, data, 'html', divName); $(divName).removeClass('ajaxloader');
 * $(divName).html(ajaxResponse); prepareTags(); $('.commonClass').show();
 * $('.usedClass').show(); $('.newClass').show(); yearLength(); } }
 */