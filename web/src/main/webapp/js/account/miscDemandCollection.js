$(document).ready(function() {
	$('.has2Decimal').keyup(function() {
		var $this = $(this);
		var value = parseFloat(Math.round($this.val()))
		$this.val(value);
	});

	$('input:checkbox[class^="chkbox"]').each(function() {
		$('input:checkbox[class^="chkbox"]').prop('checked', true);
	});
	sum1();
});

function getCheckBoxValue(index) {
	if ($('#tableBillId1').is(":checked")) {
		$('input:checkbox[class^="chkbox' + index + '"]').each(function() {
			$('input:checkbox[class^="chkbox' + index + '"]').prop('checked', true);
		});
	} else {
		$('input:checkbox[class^="chkbox' + index + '"]').each(function() {
			$('input:checkbox[class^="chkbox' + index + '"]').prop('checked', false);
		});
	}
}

function amountPay() {
	$('#amountToPay').val($("#receiptAmount").val());
}

function searchBillNo(formUrl, actionParam) {
	var errorList = [];
	var refNumber = $("#refNumber").val();
	var billNo = $("#billNo").val();

	if (refNumber != "" || billNo != "") {
		var ccnregexPattern = /^[a-zA-Z @.$#*]{3}\d{7}$/;
		var oldIdnregexPattern = /^[a-zA-Z]{5}\d{6}$/;
		var newIdnregexPattern = /^[a-zA-Z]{5}\d{7}$/;
		var billregexPattern = /^\d{4}[HES]{3}\d{8}$/;
		var oldbillregexPattern = /^\d{2}[HES]{3}\d{8}$/;
		var appId = /^\d{12}$/;

		if (refNumber != "") {
			if (!(oldIdnregexPattern.test(refNumber) || newIdnregexPattern.test(refNumber) || ccnregexPattern.test(refNumber) || appId.test(refNumber))) {
				errorList.push(getLocalMessage("receivable.demand.entry.validation.ccnidn"));
			}
		} else {
			if (!(billregexPattern.test(billNo) || oldbillregexPattern.test(billNo))) {
				errorList.push(getLocalMessage("receivable.demand.entry.validation.billNo"));
			}
		}
		if (errorList.length == 0) {

			var divName = '.content-page';
			var requestData = {
				"billNo" : billNo,
				"refNumber" : refNumber
			};
			var ajaxResponse = doAjaxLoading(formUrl + '?' + actionParam, requestData, 'html', divName);
			$(divName).removeClass('ajaxloader');
			$(divName).html(ajaxResponse);
			prepareTags();
			$("#refNumber").val(refNumber);
			$("#billNo").val(billNo);

			if ($("#validationerror_errorslist").length == 0) {
				$('#refNumber').attr("readOnly", "true");
				$('#billNo').attr("readOnly", "true");
			}
		}
	} else {
		errorList.push(getLocalMessage("misc.search.error"));
	}
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	}
}

function Proceed(element) {
	var errorList = [];

	errorList = validationForCollectionType(errorList);
	if (errorList == 0) {
		errorList = collectionModeValidation(errorList);
	}
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		document.getElementById("submit").disabled = true; 
		if ($("input:radio[name='offlineDTO.onlineOfflineCheck']").filter(":checked").val() == 'N'
				|| $("input:radio[name='offlineDTO.onlineOfflineCheck']").filter(":checked").val() == 'P') {
			return saveOrUpdateForm(element, getLocalMessage('Form submitted Successfully'), 'MiscDemandCollection.html?PrintSupplementryBill', 'saveform');
		} else if ($("input:radio[name='offlineDTO.onlineOfflineCheck']").filter(":checked").val() == 'POS') {
			$("#payModeData").html('');
			return saveOrUpdatePosForm(element, 'redirectToPosPay');
		}
	}
}

function validateForm(errorList) {

	var receivedAmount = $("#receivedAmount").val();
	var mode = $("#payModeIn").val();
	var totalAmount = $("#totalAmount").val();

	if (receivedAmount == null || receivedAmount == "0" || receivedAmount == "") {
		errorList.push(getLocalMessage("misc.demand.collection.validation.select"));
	}

	if (mode == null || mode == "0" || mode == "") {
		errorList.push(getLocalMessage("misc.demand.collection.collection.mode"));
	}

	var collectionMode = $("#payModeIn option:selected").attr("code");
	var chkNo = $("#chqNo").val();
	var accNo = $("#acNo").val();
	var chkDate = $("input[name*='offlineDTO.bmChqDDDate']").val()
	var micrCode = $("#micrCode").val();
	var currDate = new Date();
	var dateBefore3Month = currDate.setMonth(currDate.getMonth() - 3);

	if (collectionMode == 'D') {
		if (micrCode == null || micrCode == "0" || micrCode == "") {
			errorList.push(getLocalMessage("Please Enter MICR Code"));
		}
		if (chkNo == null || chkNo == "0" || chkNo == "") {
			errorList.push(getLocalMessage("Please Enter DD No."));
		}
		if (chkDate == null || chkDate == "0" || chkDate == "") {
			errorList.push(getLocalMessage("Please Select DD Date"));
		} else if (process(chkDate) > new Date() || process(chkDate) < dateBefore3Month) {
			errorList.push(getLocalMessage("Your DD Date Accepatnce Date is Over (3 Months)"));
		}
	} else if (collectionMode == 'Q') {
		if (micrCode == null || micrCode == "0" || micrCode == "") {
			errorList.push(getLocalMessage("Please Enter MICR Code"));
		}
		if (chkNo == null || chkNo == "0" || chkNo == "") {
			errorList.push(getLocalMessage("Please Enter Cheque No."));
		}
		if (chkDate == null || chkDate == "0" || chkDate == "") {
			errorList.push(getLocalMessage("Please Select Cheque Date"));

		} else if (process(chkDate) > new Date() || process(chkDate) < dateBefore3Month) {
			errorList.push(getLocalMessage("Your Cheque Date Accepatnce Date is Over (3 Months)"));
		}

	} else if (collectionMode == 'P') {
		if (micrCode == null || micrCode == "0" || micrCode == "") {
			errorList.push(getLocalMessage("Please Enter MICR Code"));
		}
		if (chkNo == null || chkNo == "0" || chkNo == "") {
			errorList.push(getLocalMessage("Please Enter PO No."));
		}
		if (chkDate == null || chkDate == "0" || chkDate == "") {
			errorList.push(getLocalMessage("Please Select PO Date"));

		} else if (process(chkDate) > new Date() || process(chkDate) < dateBefore3Month) {
			errorList.push(getLocalMessage("Your PO Date Accepatnce Date is Over (3 Months)"));
		}

	}

	return errorList;
}

function sum1() {
	var i = 0;
	var gtotal = 0;
	$("#id_miscDemandTbl tbody tr").each(function(i) {

		var amnt = $("#billamnt" + i).text();
		if ($("#checkBillPay" + i).is(':checked')) {
			gtotal = parseFloat(Math.round(gtotal)) + parseFloat(Math.round(amnt));
		}
		if (gtotal == 'NaN') {
			gtotal = 0;
		}
	});

	$('#receivableAmount').val(gtotal);
	$('#totalAmount').val(gtotal);
	$('#receivedAmount').val(gtotal);
}

function process(date) {
	var parts = date.split("/");
	return new Date(parts[2], parts[1] - 1, parts[0]);
}

function collectionModeValidation(errorList) {
	if ($("input:radio[name='offlineDTO.onlineOfflineCheck']").filter(":checked").val() != 'POS') {
		$(".billDetails").each(function(i) {
			errorList = validatePayModeDetails(errorList, i);

		});
	}
	if (errorList.length == 0) {
		var payAmount = $("#receivedAmount").val();
		var multiAmount = $("#multiAmount").val();
		if ($("input:radio[name='offlineDTO.onlineOfflineCheck']").filter(":checked").val() != 'POS') {
			if (payAmount != undefined && payAmount != "" && payAmount != multiAmount) {
				errorList.push("Total Receivable Amount and Total Amount Paying By Multiple Payment Mode Should Be Same.");
			}
		}
		if (payAmount == null || payAmount == "0" || payAmount == "") {
			errorList.push(getLocalMessage("misc.demand.collection.validation.select"));
		}
	}
	return errorList;
}

function supplementaryPaymentData(obj) {
	var formName = findClosestElementId(obj, 'form');
	var theForm = '#' + formName;
	var url = 'MiscDemandCollection.html?MiscDemandCollection';
	$(theForm).attr('action', url);
	$(theForm).submit();
}

function printReceipt(element) {
	
	window.open("MiscDemandCollection.html?callReceiptForPrint&id=" + element, "_blank");
}

function saveOrUpdatePosForm(element, actionParam) {
	var formName = findClosestElementId(element, 'form');
	var theForm = '#' + formName;
	var requestData = {};
	requestData = __serializeForm(theForm);
	var url = $(theForm).attr('action') + '?' + actionParam;
	var returnData = __doAjaxRequestForSave(url, 'post', requestData, false, '', element);
	if ($.isPlainObject(returnData)) {
		if (returnData.desc === "true") {
			showTransactionOptions("Processing Transaction", returnData, element);
		} else {
			alert("POS machine not configured properly or not in Network");
		}
	} else {
		alert("Invalid Data");
	}
}

function showTransactionOptions(messageText, data, element) {
	var GetStatus = "Get Status";
	var Cancel = "Cancel";

	var message = '<p class="text-blue-2 text-center padding-15">'
		+ messageText + '</p>'
		+ '<div class="text-center padding-bottom-10">'
		+ '<input class="btn btn-success btn-get-status" type="button" value="' + GetStatus + '" /> &nbsp;'
		+ '<input class="btn btn-success btn-cancel" type="button" value="' + Cancel + '" />'
		+ '</div>';

	$(childDivName).addClass('ok-msg').removeClass('warn-msg');
	$(childDivName).html(message).show();
	showModalBoxWithoutClose(childDivName);

	$('.btn-get-status').off('click').on('click', function() {
		getStatus(data, element);
	});

	$('.btn-cancel').off('click').on('click', function() {
		cancelTransaction(data, element);
	});
}


function getStatus(data, element) {
	var URL = 'MiscDemandCollection.html?getPosPayStatus';
	var requestData = JSON.stringify(data);
	var ajaxResponse = __doAjaxRequestJson(URL, 'POST', requestData, false, 'json');

	if (ajaxResponse.Status === "AUTHORIZED" && ajaxResponse.MessageCode === "P2P_DEVICE_TXN_DONE") {
		saveOrUpdateForm(element, "Bill Payment done successfully!", 'MiscDemandCollection.html?PrintSupplementryBill', 'saveform');
	}
	else if (ajaxResponse.MessageCode === "P2P_DEVICE_RECEIVED") {
		showTransactionOptions("Please Complete the Transaction on POS Machine", data, element);
	}
	else if (ajaxResponse.MessageCode === "P2P_DEVICE_CANCELED") {
		showTransactionOptions("Transaction Cancelled", data, element);
		setTimeout(function() {
			window.location.href = 'AdminHome.html';
		}, 2000);
	}
}


function cancelTransaction(data, element) {
	var URL = 'MiscDemandCollection.html?cancelTransaction';
	var requestData = JSON.stringify(data);
	var ajaxResponse = __doAjaxRequestJson(URL, 'POST', requestData, false, 'json');

	if (ajaxResponse.Status === 'true') {
		showTransactionOptions("Transaction Cancelled", data, element);
		setTimeout(function() {
			window.location.href = 'AdminHome.html';
		}, 2000);
	}
}