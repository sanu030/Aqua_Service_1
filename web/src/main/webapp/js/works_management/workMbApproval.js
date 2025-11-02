
/**
 * @author vishwajeet.kumar
 * @returns
 */

var element="";
$(document).ready(function() {
	$('.fancybox').fancybox();

	$('.datepicker').datepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		changeYear : true,
		yearRange : "-100:-0"
	});
	getInspRequired();
	
	if($("#mbTaskName").val() != 'Initiator'){
		$("input[type=radio]").attr("disabled",true);
    }
		
	if($("#mbTaskName").val() == 'Initiator'){
		$("input[type=radio][value='REJECTED']").attr("disabled",true);	
		$("input[type=radio][value='FORWARD_TO_EMPLOYEE']").attr("disabled",true);
		$("input[type=radio][value='SEND_BACK']").attr("disabled",true);
		$("#inspRequired").attr("disabled",true);
	}
	
    var grandTotal = 0;
	$('#calculationMb tr').each(function(i) {
		
		var totalActualAmount = $("#actualAmount" + i).text();
		if (totalActualAmount != 0) {
			grandTotal += isNaN(Number(totalActualAmount)) ? 0 : Number(totalActualAmount);
		}
	});
	$("#totalWorkMb").text(grandTotal.toFixed(2));

});

function viewMbAbstractSheet(workMbId) {
	
	var divName = '.content-page';
	var requestData = '&workMbId=' + workMbId;

	var ajaxResponse = doAjaxLoading(
			'WorkMBApproval.html?getWorkMBAbstractSheet', requestData, 'html');
	$(divName).removeClass('ajaxloader');
	$(divName).html(ajaxResponse);
	prepareTags();
}

function getEditMB(workMbId, mode) {
	
	var divName = '.content-page';
	var url = "WorkMBApproval.html?editMb";
	var actionParam = $("form").serialize() + '&workMbId=' + workMbId + '&mode='
			+ mode;
	var ajaxResponse = __doAjaxRequest(url, 'POST', actionParam, false, 'html');
	$(divName).removeClass('ajaxloader');
	$(divName).html(ajaxResponse);
	prepareTags();
	
	getSorByValue();
}

function getSorByValue() {
	
	var actionParam = {
		'actionParam' : $("#sorList").val(),
		'sorId' : $("#sorId").val()
	}
	var url = "WorkEstimate.html?selectAllSorData";
	var ajaxResponse = __doAjaxRequest(url, 'POST', actionParam, false, 'html');
	$("#estimationTagDiv").html(ajaxResponse);
	prepareTags();
}



function saveMbApprovalData() {
	
	var errorList = [];

	var inspRequired = $("#inspRequired").val();
	var memoType = $("#memoType").val();
	
	 if($("#mbTaskName").val() != 'Initiator'){
	    if(inspRequired == ''){
		  errorList.push(getLocalMessage("work.mb.approval.select.inspection.required"));
	  }
	 }
	if(inspRequired == 'Y'){
		if(memoType == ''){
			errorList.push(getLocalMessage("work.mb.approval.select.memo.type"));
		}
	}
	 errorList = validateTermsAndConditionForApproval(errorList);
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		$("#errorDiv").hide();
		return saveOrUpdateForm(element,
				getLocalMessage('work.mb.approval.creation.success'),
				'WorkMBApproval.html?paymentOrder', 'saveform');
	}

}

function getMemoType(){
	
	var memoType = $("#memoType").find("option:selected").attr('value');
	if(memoType == ''){
		$("input[type=radio]").attr("disabled",true);
		return false;
	}
	if(memoType == 'A'){		
		$("input[type=radio][value='APPROVED']").attr("disabled",true);
		$("input[type=radio][value='REJECTED']").attr("disabled",false);	
		$("input[type=radio][value='FORWARD_TO_EMPLOYEE']").attr("disabled",false);
		$("input[type=radio][value='SEND_BACK']").attr("disabled",false);
	}else{
		$("input[type=radio][value='APPROVED']").attr("disabled",false);
		$("input[type=radio][value='FORWARD_TO_EMPLOYEE']").attr("disabled",true);
		$("input[type=radio][value='REJECTED']").attr("disabled",false);	
		$("input[type=radio][value='SEND_BACK']").attr("disabled",true);
	}
}

function getInspRequired(){
	
	var inspectionReq = $("#inspRequired").find("option:selected").attr('value');
	if(inspectionReq == 'Y'){
		$("#vigilenceReferenceNo").prop('disabled', false);
		$("#memoDate").prop('disabled', false);
		$("#inspectionDate").prop('disabled', false);
		$("#memoType").prop('disabled', false);
	}else if(inspectionReq == 'N'){
		$("#vigilenceReferenceNo").val("");
		$("#memoDate").val("");
		$("#inspectionDate").val("");
		$("#memoType").val("");
		$("#vigilenceReferenceNo").prop('disabled', true);
		$("#memoDate").prop('disabled', true);
		$("#inspectionDate").prop('disabled', true);
		$("#memoType").prop('disabled', true);
		$("input[type=radio][value='REJECTED']").attr("disabled",false);	
		$("input[type=radio][value='APPROVED']").attr("disabled",false);
	}
	else {
		$("#vigilenceReferenceNo").prop('disabled', true);
		$("#memoDate").prop('disabled', true);
		$("#inspectionDate").prop('disabled', true);
		$("#memoType").prop('disabled', true);
	}
}

function showConfirmBoxForMbApproval(approvalData) {
	
	element=approvalData;
	var errMsgDiv = '.msg-dialog-box';
	var message = '';
	var yes = 'Yes';
	var no = 'No';
	/*if($("input:checkBox[name='finalApproval']").is(":checked")){
	message += '<h4 class=\"text-center text-blue-2 padding-12\">'+'You Checked For Final Approval . Are You Sure Want To Proceed'+'</h4>';
	message += '<div class=\'text-center padding-bottom-10\'>'
			+ '<input type=\'button\' value=\'' + yes
			+ '\'  id=\'btnNo\' class=\'btn btn-blue-2 \'    '
			+ ' onclick="saveMbApprovalData();"/>'+ '</div>';
	
	$(errMsgDiv).addClass('ok-msg').removeClass('warn-msg');
	$(errMsgDiv).html(message);
	$(errMsgDiv).show();
	$('#btnNo').focus();
	showModalBox(errMsgDiv);
	}
	else{*/
		saveMbApprovalData();	
	/*}*/
}


function backToApprvForm(){
	
	var divName = '.content-page';
	var url = "WorkMBApproval.html?showApprovalCurrentForm";
	var requestData = {};
	var ajaxResponse = __doAjaxRequest(url, 'POST', requestData, false, 'html');
	$(divName).removeClass('ajaxloader');
	$(divName).html(ajaxResponse);
	prepareTags();
}

function closePrefixErrBox() {
	$('.warning-div').addClass('hide');
}

/*function getRadioButton(){
	
	var select = $("#mbfinalApproval1").is(':checked');
	if(select == false ){
		$("input[type=radio][value='APPROVED']").attr("disabled",true);
		$("input[type=radio][value='REJECTED']").attr("disabled",true);	
		$("input[type=radio][value='FORWARD_TO_EMPLOYEE']").attr("disabled",false);
		$("input[type=radio][value='SEND_BACK']").attr("disabled",false);
	}else {
		$("input[type=radio][value='APPROVED']").attr("disabled",false);
		$("input[type=radio][value='FORWARD_TO_EMPLOYEE']").attr("disabled",true);
		$("input[type=radio][value='REJECTED']").attr("disabled",true);	
		$("input[type=radio][value='SEND_BACK']").attr("disabled",true);
	}
}*/

function printdiv(printpage) {
	var headstr = "<html><head><title></title></head><body>";
	var footstr = "</body>";
	var newstr = document.all.item(printpage).innerHTML;
	var oldstr = document.body.innerHTML;
	document.body.innerHTML = headstr + newstr + footstr;
	window.print();
	document.body.innerHTML = oldstr;
	return false;
}
function printPaymentOrder() {
	
	var divName = formDivName;
	
	var ajaxResponse = __doAjaxRequest('WorkMBApproval.html?paymentOrder',
			'post', {}, false, 'html');
	var divContents = ajaxResponse;
	/*var printWindow = window.open('', '_blank');
	printWindow.document.write('<html><head><title></title>');
	printWindow.document
			.write('<link href="assets/libs/bootstrap/css/bootstrap.min.css" rel="stylesheet" type="text/css" />')
	printWindow.document
			.write('<link href="assets/libs/font-awesome/css/font-awesome.min.css" rel="stylesheet" />')
	printWindow.document
			.write('<link href="assets/css/style.css" rel="stylesheet" type="text/css" />')
	printWindow.document
			.write('<script src="js/mainet/ui/jquery-1.10.2.min.js"></script>')
	printWindow.document
			.write('<script type="text/javascript" src="assets/libs/excel-export/excel-export.js"></script>')
	printWindow.document
			.write('<script>$(window).load(function() {$(".table-pagination, .remove-btn, .paging-nav, tfoot").remove(); $(".table thead tr th").removeClass("tablesorter-headerDesc tablesorter-headerAsc tablesorter-header"); $(".table tr").removeAttr("style");});</script>')
	printWindow.document.write('</head><body style="background:#fff;">');
	printWindow.document
			.write('<div style="position:fixed; width:100%; bottom:0px; z-index:1111;"><div class="text-center"><button onclick="window.print();" class="btn btn-success hidden-print" type="button"><i class="fa fa-print" aria-hidden="true"></i> Print</button>  <button onClick="window.close();" type="button" class="btn btn-blue-2 hidden-print">Close</button></div></div>')
	printWindow.document.write(divContents);
	printWindow.document.write('</body></html>');
	printWindow.document.close();*/
	$(divName).html(divContents);
	prepareTags();
}


