$(document).ready(
		function() {
			$(".datepicker").datepicker({
				dateFormat : 'dd/mm/yy',
				changeMonth : true,
				changeYear : true,
				maxDate : '0'
			});
			$("#comments").val('');
			$('#reasonOfRefund').attr("maxlength", 200);
			$('#firstRemarkByAeww').attr("maxlength", 200);
			if (parseFloat(Math.round($("#refAmountId").val())) == 0) {
				 $('.bankDetails').hide();
				/*$('#bnkDetails').hide();*/
			}
			if($("#adjustmntOnly").val() =='A'){
				$('.bankDetails').hide();
			} else {
				if ($("#accNumber").val() != undefined && $("#accNumber").val() != "") {
					$("#accNumber").val(pad($("#accNumber").val(), 16));
				}
				if ($("#micrId").val() != undefined && $("#micrId").val() != "") {
					$("#micrId").val(pad($("#micrId").val(), 9));
				}
			}

			$("input:radio[name='workflowActionDto.decision']").click(
					function() {

						if ($(this).attr("value") == "APPROVED") {
							$('#sanctionNo, #sanctionDate, #sanctionAuth')
									.attr("disabled", false);
						} else {
							$('#sanctionNo').val('');
							$('#sanctionDate').val('');
							$('#sanctionAuth').val('');
							$('#sanctionNo, #sanctionDate, #sanctionAuth')
									.attr("disabled", true);
						}
					});
			
			$(".escewcDiv").click(function() {
				var radioValueSel = $("input[name='refundAndAdjustmentDTO.adjustmentOnly']:checked").val();
				if(radioValueSel=='A'){
					$(".bankDetails").hide();
				}else{
					$(".bankDetails").show();
				}
			});
		});

function pad(num, size) {
    num = num.toString();
    while (num.length < size) num = "0" + num;
    return num;
}

function getOutstandingBillDetails(element) {
	
	var conNo = $("#ccnNumber").val();
	var URL = 'RefundAndAdjustment.html?getOutstandingBills';
	var requestData = {
		'conNo' : conNo
	}
	var divName = '.content-page';
	var ajaxResponse = doAjaxLoading(URL, requestData, 'html', divName);
	/*$(divName).removeClass('ajaxloader');*/
	$(divName).html(ajaxResponse);
	$("#ccnNumber").val(conNo);
	
	if (parseFloat(Math.round($("#subTotalId").val())) != 0) {
		$('#ccnNumber').attr("readOnly", true);
	}
	var refAmountId = parseFloat(Math.round($("#refAmountId").val()));
	if (refAmountId == 0) {
		 $('.bankDetails').hide();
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
				'RefundAndAdjustment.html', 'saveform');
	}
}

function validateForm(errorList) {
	var firstRemarkByAeww = $("#firstRemarkByAeww").val().trim();
	var reasonOfRefund = $("#reasonOfRefund").val().trim();
	var subTotalId = $("#subTotalId").val().trim();
	var regPageNo = $("#regPageNoId").val().trim();
	var refAmountId = parseFloat(Math.round($("#refAmountId").val()));
	var adjustmentOnly = $("input[name='refundAndAdjustmentDTO.adjustmentOnly']:checked").val();

	if (subTotalId == null || subTotalId == "0" || subTotalId == "") {
		errorList
				.push(getLocalMessage("water.refundAdjustment.validation.subTotalCanNotZero"));
	}
	if (firstRemarkByAeww == null || firstRemarkByAeww == "0"
			|| firstRemarkByAeww == "") {
		errorList.push(getLocalMessage("forefeiture.validation.first.remark"));
	}
	if (reasonOfRefund == null || reasonOfRefund == "0" || reasonOfRefund == "") {
		errorList
				.push(getLocalMessage("water.refundAdjustment.validation.reasonOfRefund"));
	}
	if (regPageNo == null || regPageNo == "0" || regPageNo == "") {
		errorList
				.push(getLocalMessage("water.refundAdjustment.validation.pageRegisterNumber"));
	}
	if (adjustmentOnly == null || adjustmentOnly == undefined || adjustmentOnly == "") {
		errorList.push("Please Select Radio Button of Decision For Deposite Refund/Adjustment");
	}
	if (refAmountId != 0 && adjustmentOnly!="A") {
		var bankName = $("#bankName").val();
		var brachName = $("#brachName").val();
		var micrCodeId = $("#micrCodeId").val();
		var ifscCodeId = $("#ifscCodeId").val();
		var bankType = $("#bankType").val();
		var accNumber = $("#accNumber").val();
		var moveToMcgmFlag = $('#moveToMcgmFlagId').is(":checked");
         if(moveToMcgmFlag == false){
        	 
		if (bankName == null || bankName == "0" || bankName == "") {
			errorList
					.push(getLocalMessage("water.refundAdjustment.validation.bankName"));
		}
		if (brachName == null || brachName == "0" || brachName == "") {
			errorList
					.push(getLocalMessage("water.refundAdjustment.validation.branchName"));
		}
		if (micrCodeId == null || micrCodeId == "0" || micrCodeId == "") {
			errorList
					.push(getLocalMessage("water.refundAdjustment.validation.micrcode"));
		}
		if (ifscCodeId == null || ifscCodeId == "0" || ifscCodeId == "") {
			errorList
					.push(getLocalMessage("water.refundAdjustment.validation.ifsc"));
		}
		if (bankType == null || bankType == "0" || bankType == "") {
			errorList
					.push(getLocalMessage("water.refundAdjustment.validation.bankType"));
		}
		if (accNumber == null || accNumber == "0" || accNumber == "") {
			errorList
					.push(getLocalMessage("water.refundAdjustment.validation.accountNumber"));
		}
         }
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
				"Your application for Refund and Adjustment Saved successfully!",
				'AdminHome.html', 'saveDecision');
	}
}

function validateApprovalForm(errorList) {

	var decision = $("input:radio[name='workflowActionDto.decision']").filter(
			":checked").val();
	var sanctionDate = $("#sanctionDate").val();
	var sanctionNo = $("#sanctionNo").val();
	var sanctionAuth = $("#sanctionAuth").val();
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
		if (sanctionAuth == null || sanctionAuth == "0" || sanctionAuth == "") {
			errorList.push(getLocalMessage("permanent.cutoff.validation.sactionAuthority"));
		}
	} else if (decision == "SEND_BACK") {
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

document.getElementById('moveToMcgmFlagId').onchange = function() {
    document.getElementById('bankName').disabled = this.checked;
    document.getElementById('brachName').disabled = this.checked;
    document.getElementById('micrCodeId').disabled = this.checked;
    document.getElementById('ifscCodeId').disabled = this.checked;
    document.getElementById('bankType').disabled = this.checked;
    document.getElementById('accNumber').disabled = this.checked;
};
