$(document).ready(function() {
	$("#id_customerTable").dataTable({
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

function searchReceivableDemandEntry(formUrl, actionParam) {
	var errorList = [];
	var refNumber = $('#refNumber').val();
	var refFlag = $("input[name='receivableDemandEntryDto.refFlag']:checked").val();
	var receiptType = $("#receiptType").val();
	
	if(refFlag==null || refFlag=="" || refFlag==undefined){
		errorList.push(getLocalMessage("receivable.demand.entry.ref.type.validation"));
	}
	if(refNumber==null || refNumber==""){
		errorList.push(getLocalMessage("receivable.demand.entry.ref.idn.ccn.validation"));
	}	
	if (errorList.length == 0) {	
		var ccnregexPattern = /^[a-zA-Z @.$#*]{3}\d{7}$/;
		var oldIdnregexPattern = /^[a-zA-Z]{5}\d{6}$/;
		var newIdnregexPattern = /^[a-zA-Z]{5}\d{7}$/;
		var appId = /^\d{12}$/;

		if (refNumber != "") {
			if (!(oldIdnregexPattern.test(refNumber) || newIdnregexPattern.test(refNumber) || ccnregexPattern.test(refNumber) || appId.test(refNumber))) {
				errorList.push(getLocalMessage("receivable.demand.entry.validation.ccnidn"));
			}
		}
		/*if(receiptType==="0"){
			errorList.push(getLocalMessage("Please Select Receipt Type"));
		}*/
		if (errorList.length == 0) {
			var divName = '.content-page';
			var requestData = {
				"refNumber" : refNumber,
				"refFlag" : refFlag,
				"receiptType":receiptType
			};
			var ajaxResponse = doAjaxLoading(formUrl + '?' + actionParam, requestData, 'html', divName);
			$(divName).removeClass('ajaxloader');
			$(divName).html(ajaxResponse);
			prepareTags();
			$('#refNumber').val(refNumber);
			if(refFlag=="A"){
				$("#refFlag1").attr('checked','checked');
			}else{
				$("#refFlag2").attr('checked','checked');
			}
			var listSize = $('#listSize').val();
			if (listSize == "0") {
				errorList.push(getLocalMessage("receivable.demand.entry.no.record.found") + refNumber);
			}else{
				$("input[name='receivableDemandEntryDto.refFlag']").attr('disabled',true);
				$('#refNumber').attr('readOnly',true);
			}
		}	
	}
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	}
}

function printReceipt(element,billNo) {
	var flag = $("input[name='receivableDemandEntryDto.refFlag']:checked").val();
	var Challanformat=/^\d+$/;
	if (Challanformat.test(billNo) || billNo=='') {
		flag="C";
	}	
	window.open("SupplementaryReceiptPrint.html?callReceiptForPrint&id=" + element +"&flag="+ flag, "_blank");
}