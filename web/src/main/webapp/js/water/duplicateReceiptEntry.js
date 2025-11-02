$(document).ready(function() {
	$("#id_duplicateReceiptEntryTable").dataTable({
		"oLanguage" : {
			"sSearch" : ""
		},
		"aLengthMenu" : [ [ 5, 10, 15, -1 ], [ 5, 10, 15, "All" ] ],
		"iDisplayLength" : 5,
		"bInfo" : true,
		"lengthChange" : true,
		"ordering" : false,
		"order" : [ [ 1, "desc" ] ]
	});
});


function searchDuplicateReceipt(formUrl, actionParam) {
	var errorList = [];
	var refNumber = $('#refNumber').val();
	
	if (refNumber != "") {
		var ccnregexPattern = /^[a-zA-Z @.$#*]{3}\d{7}$/;
		var oldIdnregexPattern = /^[a-zA-Z]{5}\d{6}$/;
		var newIdnregexPattern = /^[a-zA-Z]{5}\d{7}$/;
		var appId = /^\d{12}$/;
		var flag = $("#receiptType").val();

		if (refNumber != "") {
			if (!(oldIdnregexPattern.test(refNumber) || newIdnregexPattern.test(refNumber) || ccnregexPattern.test(refNumber) || appId.test(refNumber))) {
				errorList.push(getLocalMessage("receivable.demand.entry.validation.ccnidn"));
			}
		}
		/*if(flag==="0"){
			errorList.push(getLocalMessage("Please Select Receipt Type"));
		}*/
		if (errorList.length == 0) {
			var divName = '.content-page';
			var requestData = {
				"refNumber" : refNumber,
				"flag":flag
			};

			var ajaxResponse = doAjaxLoading(formUrl + '?' + actionParam, requestData, 'html', divName);
			$(divName).removeClass('ajaxloader');
			$(divName).html(ajaxResponse);
			prepareTags();
			$('#refNumber').val(refNumber);
			var listSize = $('#listSize').val();
			if (listSize == "0") {
				errorList.push(getLocalMessage("receivable.demand.entry.validation.no.record.found") + refNumber);
			}

		}
	} else {
		errorList.push(getLocalMessage("receivable.demand.entry.ref.idn.ccn.validation"));
	}
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	}
}

function printReceipt(receiptId, formUrl, actionParam) {
/*	var divName = '.content-page';
	var requestData = {
		"dupReceiptId" : receiptId
	};
	var ajaxResponse = doAjaxLoading(formUrl + '?' + actionParam, requestData, 'html', divName);
	$(divName).removeClass('ajaxloader');
	$(divName).html(ajaxResponse);
	prepareTags();*/
	window.open("DuplicateReceipt.html?printReceipt&dupReceiptId=" + receiptId, "_blank");
	
}