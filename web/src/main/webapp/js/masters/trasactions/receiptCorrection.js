$(document).ready(function(){
	//datepicker function for date of effect
	$('.lessthancurrdate').datepicker({
		dateFormat: 'dd/mm/yy',	
		changeMonth: true,
		changeYear: true,
		maxDate: '-0d',
		yearRange: "-100:-0",
	});	
});


function getDeletedReceiptDeatil(){
    var oldReceiptNo = $("#oldReceiptNo").val();
    var receiptType = $("#receiptType").val();

    var data = {"oldReceiptNo" : oldReceiptNo, "receiptType": receiptType};
    var URL;

     if (receiptType === "prior2001") {
        URL = 'ReceiptCorrection.html?getDeletedReceiptDeatilPrior';
    } else {
        URL = 'ReceiptCorrection.html?getDeletedReceiptDeatil';
    }

    var returnData = __doAjaxRequest(URL, 'POST', data, false);
    $(formDivName).html(returnData);
}


function addReceipt(){
	
	var receiptNo= $("#receiptNo").val();
	var receiptType = $("#receiptType").val();
	var data = {"receiptNo" : receiptNo, "receiptType": receiptType};
	if (receiptType === "prior2001") {
        URL = 'ReceiptCorrection.html?addReceiptPrior';
    } else {
        URL = 'ReceiptCorrection.html?addReceipt';
    }
	//var URL = 'ReceiptCorrection.html?addReceipt';
	var returnData = __doAjaxRequest(URL, 'POST', data, false);
	$(formDivName).html(returnData);	/*$("#dataDiv").show();*/
	
}

function deleteReceipt(receiptNo){
	var data = {"receiptNo" : receiptNo};
	var URL = 'ReceiptCorrection.html?deleteReceipt';
	var returnData = __doAjaxRequest(URL, 'POST', data, false);
	$(formDivName).html(returnData);	/*$("#dataDiv").show();*/
	
}


function updateDateOfNewReceipt(){
	var errorList = [];
	errorList = validateReceiptCorrection(errorList);
	if (errorList.length == 0) {
	var oldReceiptDate= $("#oldReceiptDate").val();
	var recptCorrRemark= $("#recptCorrRemark").val();
	var receiptType = $("#receiptType").val();
	var data = {"oldReceiptDate" : oldReceiptDate,
				"recptCorrRemark":recptCorrRemark};
	
	if (receiptType === "prior2001") {
        URL = 'ReceiptCorrection.html?updateDateOfNewReceiptPrior';
    } else {
        URL = 'ReceiptCorrection.html?updateDateOfNewReceipt';
    }
	//var URL = 'ReceiptCorrection.html?updateDateOfNewReceipt';
	var returnData = __doAjaxRequest(URL, 'POST', data, false);
	if ($.isPlainObject(returnData))
	{
		var message = returnData.command.message;
		showSaveResultBox(returnData, message, 'AdminHome.html');
	}else{
		$(formDivName).html(returnData);
	}
	}else {
		showReceiptCorrectionError(errorList);
	}
}

function showReceiptCorrectionError(errorList){
	var errMsg = '<ul>';
	var errMsg = '<button type="button" class="close" aria-label="Close" src="css/images/close.png" onclick="closeOutErrBox()"><span aria-hidden="true">&times;</span></button><ul>';
	$.each(errorList, function(index) {
		errMsg += '<li><i class="fa fa-exclamation-circle"></i> &nbsp;' + errorList[index] + '</li>';
	});

	errMsg += '</ul>';
	$("#errorDiv").html(errMsg);
	$("#errorDiv").show();
	$("html, body").animate({ scrollTop: 0 }, "slow");
	return false;
}


function validateReceiptCorrection(errorList) {
	var oldReceiptDate = $("#oldReceiptDate").val();
	var recptCorrRemark = $("#recptCorrRemark").val();

	if (recptCorrRemark == "" || recptCorrRemark == undefined) {
		errorList.push(getLocalMessage("common.recptCorr.valid.remMand"));
	}
	if (oldReceiptDate == "" || oldReceiptDate == undefined) {
		errorList.push(getLocalMessage("common.recptCorr.valid.DateMand"))
	}
	return errorList;
}

