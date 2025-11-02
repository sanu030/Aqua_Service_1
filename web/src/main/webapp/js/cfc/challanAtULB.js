$( document ).ready(function(){
	
	$('.lessthancurrdate').datepicker({
		dateFormat: 'dd/mm/yy',	
		changeMonth: true,
		changeYear: true,
		maxDate: '-0d',
		yearRange: "-100:-0"
	});
	
	$("#payModeIn").change(function(e)
			 {
				$("#amountToPay").val($("#amount").text());
			 });
	
	var selectedValue = $('#payModeIn').find(":selected").attr('code');
	var blank='';
	if(selectedValue=='C' || selectedValue==null ){
		$('#hideShow').hide();
		//$('#bankID').attr("disabled", true); 
		$('#bankID').addClass('disablefield').removeClass('mandColorClass');
		$('#bankID').val('0');
		$('#drawnOn').val(blank);
		$('#acNo').attr('disabled', true);
		$('#acNo').addClass('disablefield').removeClass('mandColorClass');
		$('#acNo').val(blank);
		$('#chqNo').attr('disabled', true);
		$('#chqNo').addClass('disablefield').removeClass('mandColorClass');
		$('#chqNo').val(blank);
		$('.chqDate').attr('disabled', true);
		$('.chqDate').addClass('disablefield').removeClass('mandColorClass');
		$('.chqDate').val(blank);
	}
});

function enableDisableCollectionModes()
{ 
	var blank='';
	var selectedValue = $('#payModeIn').find(":selected").attr('code');
	
	if(selectedValue=='C' || selectedValue==null){
		$('#hideShow').hide();
		//$('#bankID').attr("disabled", true); 
		$('#bankID').addClass('disablefield').removeClass('mandColorClass');
		$('#bankID').val('0');
		$('#drawnOn').val(blank);
		$('#acNo').attr('disabled', true);
		$('#acNo').addClass('disablefield').removeClass('mandColorClass');
		$('#acNo').val(blank);
		$('#chqNo').attr('disabled', true);
		$('#chqNo').addClass('disablefield').removeClass('mandColorClass');
		$('#chqNo').val(blank);
		$('.chqDate').attr('disabled', true);
		$('.chqDate').addClass('disablefield').removeClass('mandColorClass');
		$('.chqDate').val(blank);
		
	}
	else{
		$('#hideShow').show();
		$('.PPO').show();
		//$('#bankID').attr("disabled", false); 
		$('#bankID').removeClass('disablefield').addClass('mandColorClass');
		$('#acNo').attr('disabled', false);
		$('#acNo').removeClass('disablefield').addClass('mandColorClass');
		$('#chqNo').attr('disabled', false);
		$('#chqNo').removeClass('disablefield').addClass('mandColorClass');
		$('.chqDate').attr('disabled', false);
		$('.chqDate').removeClass('disablefield').addClass('mandColorClass');
		$('#amount').removeClass('disablefield').addClass('mandColorClass');
		$('#bankID').val('0');
		$('#drawnOn').val(blank);
		$('#acNo').val(blank);
		$('#chqNo').val(blank);
		$('.chqDate').val(blank);
		switch($('#payModeIn').find(":selected").attr('code')){
		case "P":$("#selectType").text($("#PO").val());$("#selectDate").text($("#POD").val());break;
		case "Q":$("#selectType").text($("#CQ").val());$("#selectDate").text($("#CQD").val());break;
		case "D":$("#selectType").text($("#DD").val());$("#selectDate").text($("#DDD").val());break;
	}
	}

	
}

function getBankCode(obj){

	var actionUrl='ChallanAtULBCounter.html?bankCode';	
	var selectedValue = $('#bankID').find(":selected").val();

	var data='cbBankCode='+selectedValue;
	var result=__doAjaxRequest(actionUrl,'POST',data,false,'json');
	$('#drawnOn').val(result);
	
}
function clearForm(url)
{
	window.open(url,'_self',false);

}


function regenerateChallan(element) {
	
	var paramValue = 'PrintULBChallan';
	
	return saveOrUpdateForm(element, $('#regeneraterechallan').val(),
			'ChallanAtULBCounter.html?' + paramValue, 'RegenerateChallan');
	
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
	var URL = 'ChallanAtULBCounter.html?getPosPayStatus';
	var requestData = JSON.stringify(data);
	var ajaxResponse = __doAjaxRequestJson(URL, 'POST', requestData, false, 'json');
	var elementId = element.id;

	if (ajaxResponse.Status === "AUTHORIZED" && ajaxResponse.MessageCode === "P2P_DEVICE_TXN_DONE") {
		if (elementId === "offlineChallan") {
			saveOrUpdateForm(element, $('#generatereceipt').val(), 'ChallanAtULBCounter.html?printReceiptJasperReport', 'saveform');
		} else {
			saveOrUpdateForm(element, $('#generatereceipt').val(), 'ChallanAtULBCounter.html?PrintChallanJasper', 'saveform');
		}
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
	var URL = 'ChallanAtULBCounter.html?cancelTransaction';
	var requestData = JSON.stringify(data);
	var ajaxResponse = __doAjaxRequestJson(URL, 'POST', requestData, false, 'json');

	if (ajaxResponse.Status === 'true') {
		showTransactionOptions("Transaction Cancelled", data, element);
		setTimeout(function() {
			window.location.href = 'AdminHome.html';
		}, 2000);
	}
}