$(document).ready(function() {
	yearLength();
	$('.datepicker').datepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		changeYear : true,
		maxDate : '0'
	});
	// $('#reasonForDeletion').hide();
	// $('.div_receiptDetails').hide();
	showField();
	
	
});

function showField() {
	// $('#reasonForDeletion').show();
	
	if ($("#saveMode").val() == "search") {
		$('.div_receiptDetails').show();
		$("#locId, #transactionType, #transactionNo, #transDate ,#reasonOfCancellation").attr("readOnly", "true");
	} else {
		$('.div_receiptDetails').hide();
	}
}

function Reversal(element) {
	$("#receiptDelRemark").val($("#reasonOfCancellation").val());
	
	if ($("#transactionType").val() != 'P') {
		return saveOrUpdateForm(element, "Your application for contract Agreement saved successfully!", 'CommonReversalEntry.html', 'reverse');
	} else {
		return saveOrUpdateForm(element, "Your application for contract Agreement saved successfully!", 'CommonReversalEntry.html', 'reversePriorReceipt');
	}
}

function CommonReversalEntrySerach() {
	

	var errorList = [];
	
	errorList = validateForm(errorList);
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		var transactionType = $("#transactionType").val();
		var transactionNo = $("#transactionNo").val();
		var transactionDate = $("#transDate").val();
		var reasonOfCancellation = $("#reasonOfCancellation").val();		
		var originalReceipt = $('#originalReceipt').is(":checked");
		
		var isChargeBack = $('#isChargeBack').is(":checked");
		if(isChargeBack == true){
		 var isChargeBack ='Y';
		}else{
			var isChargeBack ='N';
		}
		
	
		if(isChargeBack == null){
			
			var isChargeBack ='N';
			
		}
		var formAction = $('#CommonReversalEntry').attr('action');
		var divName = '.content-page';
		var requestData = {
				"transactionType" : transactionType,
				"transactionNo" : transactionNo,
				"transDate"	:transactionDate,
				"reasonOfCancellation" :reasonOfCancellation,
				"isChargeBack" :isChargeBack
			};
		
		var ajaxResponse = doAjaxLoading(formAction + '?search', requestData, 'html', divName);
		$(divName).removeClass('ajaxloader');
		$(divName).html(ajaxResponse);
		prepareTags();
		/*var url = formAction + '?search';
		$('#CommonReversalEntry').attr('action', url);
		$('#CommonReversalEntry').submit();		*/
		
		showField();
		if(originalReceipt){
			$('#originalReceipt').attr('checked','checked');
		}
		if(carbonCopy){
			$('#carbonCopy').attr('checked','checked');
		}
		/*if(isChargeBack){
			$('#isChargeBack').attr('checked','checked');
		}*/
		$("#transactionType").val(transactionType);
		$("#transactionNo").val(transactionNo);
		$("#transDate").val(transactionDate);
		$("#reasonOfCancellation").val(reasonOfCancellation);
	}
}

function validateForm(errorList) {
	var LocName = $("#LocName").val();
	var transactionType = $("#transactionType").val();
	var transactionNo = $("#transactionNo").val();
	var transactionDate = $("#transDate").val();
	var reasonOfCancellation = $("#reasonOfCancellation").val();

	var originalReceipt = $('#originalReceipt').is(":checked");
	var carbonCopy = $('#carbonCopy').is(":checked");

	if (transactionType == null || transactionType == "0" || transactionType == "") {
		errorList.push(getLocalMessage("Please select receipt type"));
	}
	if (transactionNo == null || transactionNo == "0" || transactionNo == "") {
		errorList.push(getLocalMessage("Please enter receipt no."));
	}
	if (reasonOfCancellation == null || reasonOfCancellation == "0" || reasonOfCancellation == "") {
		errorList.push(getLocalMessage("please enter reason on cancellation"));
	}
	if (transactionDate == null || transactionDate == "0" || transactionDate == "") {
		errorList.push(getLocalMessage("please select receipt date"));
	}
	if (carbonCopy == false) {
		errorList.push(getLocalMessage("please Check that is Carbon Copy of receipt in hand"));
	}

	return errorList;
}

function PropertyReceiptDelete(element) {
	$('#datatables').DataTable().destroy();
	return saveOrUpdateForm(element, "Property Receipt Deleted Successfully", 'CommonReversalEntry.html', 'SearchReceiptByPropNo');
}

function CommonReversalEntryReset(element) {
	$("#CommonReversalEntry").prop('action', '');
	$("#CommonReversalEntry").prop('action', 'CommonReversalEntry.html');
	$("#CommonReversalEntry").submit();
}

function CommonReversalEntryBack(element) {
	var formAction = $('#CommonReversalEntry').attr('action');
	var url = formAction + '?back';
	$('#CommonReversalEntry').attr('action', url);
	$('#CommonReversalEntry').submit();
}

function deletePropertyReceipt(element) {
	$("#receiptDelRemark").val($("#reasonOfCancellation").val());
	return saveOrUpdateForm(element, "Your application for contract Agreement saved successfully!", 'PropertyReceiptDeletion.html', 'deleteReceipt');
}

function yearLength() {
	var dateFields = $('.dateClass');
	dateFields.each(function() {
		var fieldValue = $(this).val();
		if (fieldValue.length > 10) {
			$(this).val(fieldValue.substr(0, 10));
		}
	})
}