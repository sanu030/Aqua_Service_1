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
	
	debugger;
	
	if ($("#saveMode").val() == "search") {
		$('.div_receiptDetails').show();
		$("#wardName, #transactionNo, #transDate, #reasonOfCancellation ,#ChargeBackDate").attr("readOnly", "true");
	} else {
		$('.div_receiptDetails').hide();
	}
}

function CommonReversalEntrySerach() {
	 
	debugger;

	var errorList = [];
	
	errorList = validateForm(errorList);
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		var wardOnline = $("#wardName").val();
		var transactionNo = $("#transactionNo").val();
		var transactionDate = $("#transDate").val();
		var reasonOfCancellation = $("#reasonOfCancellation").val();
		var chargeBackDate = $("#chargeBackDate").val();
		
		
		
		/*var originalReceipt = $('#originalReceipt').is(":checked");
		
		var isChargeBack = $('#isChargeBack').is(":checked");
		if(isChargeBack == true){
		 var isChargeBack ='Y';
		}else{
			var isChargeBack ='N';
		}
		
	
		if(isChargeBack == null){
			
			var isChargeBack ='N';
			
		}*/
		var URL = 'ChargeBack.html?search';
		/*var formAction = $('#ChargeBack').attr('action');*/
		var divName = '.content-page';
		var requestData = {
				"wardOnline" : wardOnline,
				"transactionNo" : transactionNo,
				"transDate"	:transactionDate,
				"reasonOfCancellation" :reasonOfCancellation,
				"chargeBackDate" :chargeBackDate
			};
		
		var ajaxResponse = doAjaxLoading(URL, requestData, 'html', divName);
		$(divName).removeClass('ajaxloader');
		$(divName).html(ajaxResponse);
		
		
		prepareTags();
		/*var url = formAction + '?search';
		$('#CommonReversalEntry').attr('action', url);
		$('#CommonReversalEntry').submit();		*/
		
	/*	var divName = '.content-page';
		var ajaxResponse = doAjaxLoading(URL, requestData, 'html', divName);
		$(divName).removeClass('ajaxloader');
		$(divName).html(ajaxResponse);*/

		
		showField();
		/*if(originalReceipt){
			$('#originalReceipt').attr('checked','checked');
		}
		if(carbonCopy){
			$('#carbonCopy').attr('checked','checked');
		}*/
		/*if(isChargeBack){
			$('#isChargeBack').attr('checked','checked');
		}*/
		
		$("#wardName").val(wardOnline);
		$("#transactionNo").val(transactionNo);
		$("#transDate").val(transactionDate);
		$("#reasonOfCancellation").val(reasonOfCancellation);
		$("#chargeBackDate").val(chargeBackDate);
	}
}


function validateForm(errorList) {
/*	var wardOnline = $("#wardName").val();*/
	var transactionNo = $("#transactionNo").val();
	var transactionDate = $("#transDate").val();
	var reasonOfCancellation = $("#reasonOfCancellation").val();
	var chargeBackDate = $("#chargeBackDate").val();

	

	/*if (wardOnline == null || wardOnline == "0" || transactionType == "") {
		errorList.push(getLocalMessage("Please select receipt type"));
	}*/
	if (transactionNo == null || transactionNo == "0" || transactionNo == "") {
		errorList.push(getLocalMessage("Please enter transaction no."));
	}
	if (reasonOfCancellation == null || reasonOfCancellation == "0" || reasonOfCancellation == "") {
		errorList.push(getLocalMessage("please enter reason on charge back"));
	}
	if (transactionDate == null || transactionDate == "0" || transactionDate == "") {
		errorList.push(getLocalMessage("please select transaction date"));
	}
	if (chargeBackDate == null || chargeBackDate == "0" || chargeBackDate == "") {
		errorList.push(getLocalMessage("please select charge back date"));
	}
	/*if (carbonCopy == false) {
		errorList.push(getLocalMessage("please Check that is Carbon Copy of receipt in hand"));
	}*/

	return errorList;
}
function CommonReversalEntryReset(element) {
	$("#ChargeBack").prop('action', '');
	$("#ChargeBack").prop('action', 'ChargeBack.html');
	$("#ChargeBack").submit();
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


function reversal(element)
{
	var result= saveOrUpdateForm(element,"Charge Back Entry done Successfully!", 'ChargeBack.html', 'saveform');
	
	return result;
}