$(document).ready(function() {

	if ($("#viewReceiptDetails").val() == "N") {
		$("#selectHideShow1").hide();
	} else if ($("#viewReceiptDetails").val() == "Y") {
		$("#selectHideShow1").show();
	}
	
	formatAmount();
	
	$('#rcptDate').each(function() {
		var fieldValue = $(this).val();
		if (fieldValue.length > 10) {
			$(this).val(fieldValue.substr(0, 10));
		}
	});

});

function searchAdcrReceiptData(element) {
	var receiptNo = $("#receiptNo").val().trim();
    var challanNo = $("#challanNo").val().trim();
	if (receiptNo !== "" && receiptNo !== undefined) {
		var URL = 'autoDcrViewReceiptDetails.html?getAdcrReceiptData';
		var requestData = {
			'receiptNo': receiptNo
		}
		var divName = '.content-page';
		var ajaxResponse = doAjaxLoading(URL, requestData, 'html', divName);
		$(divName).removeClass('ajaxloader');
		$(divName).html(ajaxResponse);
		$("#receiptNo").val(receiptNo);
	} else if (challanNo !== "" && challanNo !== undefined) {
		var URL = 'autoDcrViewReceiptDetails.html?getAdcrReceiptDataByChallan';
		var requestData = {
			'challanNo': challanNo
		}
		var divName = '.content-page';
		var ajaxResponse = doAjaxLoading(URL, requestData, 'html', divName);
		$(divName).removeClass('ajaxloader');
		$(divName).html(ajaxResponse);
		$("#challanNo").val(challanNo);
	} else {
		var msg = "Please enter Receipt number or Challan number";
		showErrormsgboxTitle(msg);
	}
}

function resetReceipt() {
	$("#postMethodForm").prop('action', '');
	$("#postMethodForm").prop('action', 'autoDcrViewReceiptDetails.html');
	$("#postMethodForm").submit();
	$('.error-div').hide();
}

function hideShowBoxes(element) {
	if ($(element).is('#receiptNo')) {
		$('#challanNo').prop('disabled', true);
	} else if ($(element).is('#challanNo')) {
		$('#receiptNo').prop('disabled', true);
    }
}

function formatAmount() {
	var amounts = document.querySelectorAll(".format");
	amounts.forEach(function(amount) {
		var value = parseFloat(amount.value);
		amount.value = value.toFixed(0);
	})
}
