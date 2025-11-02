function BillDeletionSearch() {

	var theForm = '#BillDeletion';
	var requestData = __serializeForm(theForm);
	var URL = 'BillDeletion.html?search';
	var returnData = __doAjaxRequest(URL, 'POST', requestData, false, 'html');

	if (returnData != null) {
		$(formDivName).html(returnData);
		prepareTags();
	}

}

function deleteBill() {
	
	var theForm = '#BillDeletionWaterView';
	var request = __serializeForm(theForm);
	var url = 'BillDeletion.html?delete';
	var returnData = __doAjaxRequest(url, 'POST', request, false);

	var tempDiv = $('<div id="tempDiv">' + returnData + '</div>');
	var errorsPresent = tempDiv.find('#errorDivId');
	if (errorsPresent.length > 0) {
		$(formDivName).html(returnData);
		$('.child-popup-dialog').hide();
		disposeModalBox();
		$.fancybox.close();
	} else {
			showConfirmBox();
	}
	/*
	 * return saveOrUpdateForm(null, "Bill deleted successfully!",
	 * 'BillDeletion.html', 'delete');
	 */
}

function billDeletionReset() {
	$("#referenceNo").val('');
}
function billDeletion(element) {
	
	var errorList = [];
	errorList = validateForm(errorList);
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		var addtionalMain = $('#familyMainAdditionalTelescopic').val();
		var subCpTelescopic = $('#familySubCpTelescopic').val();
		var subCpNonTelescopic = $('#familySubCpNonTelescopic').val();
		var addtionalMainNonTelescopic = $('#mainAdditionalNonTelescopic').val();
		
		var msg;
		if (addtionalMain=="true") {
			msg = "Telescopic Family-MN/MA..,All Bill Delete Except SB/CP";
		}
		if (subCpTelescopic=="true") {
			msg = "Telescopic Family-SB/CP,All Bill Delete";
		}
		if (subCpNonTelescopic=="true") {
			msg = "Non Telescopic Family--SB/CP,Main Bill Delete";
		}
		if(addtionalMainNonTelescopic=="true"){
			msg = "Non Telescopic Family,Bill Delete";
		}
		if (!addtionalMain && !subCpTelescopic
				&& !subCpNonTelescopic && !addtionalMainNonTelescopic) {
			msg = "Application Is Saved Sucessfully";
		}
		showConfirmBoxSave(msg, element)
	}
}
function showConfirmBoxSave(msg, element) {
	
	var errMsgDiv = '.msg-dialog-box';
	var message = '';
	var cls = 'Yes';
	var cls1 = 'No';

	message += '<h4 class=\"text-center text-blue-2 padding-10\">' + msg
			+ '</h4>';
	message += '<div class=\'text-center padding-bottom-10\'>'
			+ '<input type=\'button\' value=\'' + cls
			+ '\'  id=\'btnNo\' class=\'btn btn-blue-2 \'    '
			+ ' onclick="deleteBill();"/>' + ' <input type=\'button\' value=\''
			+ cls1 + '\'  id=\'btnNo\' class=\'btn btn-blue-2 \'    '
			+ ' onclick="closeWindow()"/>' + '</div>';

	$(errMsgDiv).addClass('ok-msg').removeClass('warn-msg');
	$(errMsgDiv).html(message);
	$(errMsgDiv).show();
	$('#btnNo').focus();
	showModalBox(errMsgDiv);
}

function closeWindow() {
	
	$('.child-popup-dialog').hide();
	disposeModalBox();
	$.fancybox.close();

}

function showConfirmBox(){
	var	errMsgDiv		=	'.msg-dialog-box';
	var message='';
	var cls = 'Proceed';
	
	message	+='<h4 class=\"text-center text-blue-2 padding-10\">Application Is Saved Sucessfully</h4>';
	 message	+='<div class=\'text-center padding-bottom-10\'>'+	
	'<input type=\'button\' value=\''+cls+'\'  id=\'btnNo\' class=\'btn btn-blue-2 \'    '+ 
	' onclick="proceedToAdminPage()"/>'+ 
	'</div>';
	$(errMsgDiv).addClass('ok-msg').removeClass('warn-msg'); 
	$(errMsgDiv).html(message);
	$(errMsgDiv).show();
	$('#btnNo').focus();
	 showModalBoxWithoutClose(errMsgDiv);
}

function proceedToAdminPage(){
	
	var url = 'AdminHome.html';
	  $.fancybox.close();
	  window.location.href =  url;
}

function validateForm(errorList) {
	

	var remarks = $("#deleteReason").val().trim();
     var billPaid=$("#paidFlag").val().trim();
     var billApproveFlag=$("#billApproveFlag").val().trim();
     
	if (remarks == null || remarks == "0" || remarks == "") {
		errorList
				.push(getLocalMessage("water.billDeletionRemarkValid"));
	}
	if (billPaid != null && billPaid != "" && billPaid == "Y") {
		errorList
				.push(getLocalMessage("water.billDelPaid"));
	}
	if (billApproveFlag != null && billApproveFlag != "" && billApproveFlag == "Y") {
		errorList
				.push(getLocalMessage("Bill In Flag ! Please Approve All The Bill"));
	}
	return errorList;
}