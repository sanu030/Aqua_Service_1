$(document).ready(function() {
	
	$(".datepicker").datepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		changeYear : true,
		maxDate : '-0d'
	});

	var radioValueesc = $("input[name='form32Applicable']:checked").val();
	if (radioValueesc === 'Y') {
		$(".form32").show();
	} else if (radioValueesc === 'N') {
		$(".form32").hide();
	} else {
		$(".form32").show();
	}

	$(".escewcDiv").click(function() {
		var radioValueSel = $("input[name='form32Applicable']:checked").val();
		if (radioValueSel === 'Y') {
			$(".form32").show();
		} else {
			$(".form32").hide();
		}
	});

});

function view270AForm() {
	var requestData = {}
	var URL = 'Form32Generation.html?generate270AForm';
	var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
	window.open(returnData, '_blank');
}

function showForm32() {
	var divName = '.content-page';
	var URL = 'Form32Generation.html?viewForm32';
	var ajaxResponse = doAjaxLoading(URL, {}, 'html', divName);
	$(divName).removeClass('ajaxloader');
	$(divName).html(ajaxResponse);
	prepareTags();
}

function showForm32(index){		
	var divName = '.content-page';
	var requestData = {
			"ccnIndex" : index
	}
	var URL = 'Form32Generation.html?viewForm32';
	var ajaxResponse = __doAjaxRequest(URL, 'POST', requestData, false);
	$(divName).removeClass('ajaxloader');
	$(divName).html(ajaxResponse);
	prepareTags();
}

function viewForm32(csId) {

	var requestData = {
		'csId' : csId
	}
	var URL = 'Form32Generation.html?generateForm32';
	var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
	window.open(returnData, '_blank');
}
function saveOrUpdate(element) {
	var errorList = [];
	var radioValueSel = $("input[name='form32Applicable']:checked").val();
	if(radioValueSel === undefined){
		errorList.push("Please choose Radio button for Do you Want to generate Form 32 ?");
	}
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	}else{
		var theForm = '#form32Generation';
		var request = __serializeForm(theForm);
		var url = 'Form32Generation.html?saveProcess';
		var returnData = __doAjaxRequest(url, 'POST', request, false);
		
		var tempDiv = $('<div id="tempDiv">' + returnData + '</div>');
		var errorsPresent = tempDiv.find('#errorDivId');
			 if(errorsPresent.length>0){
				 var divName = '#validationDiv';
				 $(divName).html(returnData);
					$('.child-popup-dialog').hide();
					disposeModalBox();
					$.fancybox.close();
			 }else{
			 showConfirmBox();
			 }
	/*return saveOrUpdateForm(element, "Your application for new Water connection saved successfully!", 'AdminHome.html', 'saveProcess');*/
	}

}

function showConfirmBox(){
	var	errMsgDiv		=	'.msg-dialog-box';
	var message='';
	var cls = 'Proceed';
	
	message	+='<h4 class=\"text-center text-blue-2 padding-10\">Your action saved sucessfully</h4>';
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
	  $.fancybox.close();
	  window.location.href =  'AdminHome.html';
}


function saveform32(element) {
	return saveOrUpdateForm(element, "Your application for new Water connection saved successfully!", 'Form32Generation.html?formView', 'saveForm32');
}

function getReceiptData(methodFor) {
	var receiptNo = '';
	var type = '';
	if (methodFor === 'Security') {
		receiptNo = $("#receiptNoSec").val();
		type = 'Security';
	} else if (methodFor === 'Meter') {
		receiptNo = $("#receiptNoMet").val();
		type = 'Meter';
	} else if (methodFor === 'OtherTemp') {
		receiptNo = $("#receiptNoOther").val();
		type = 'OtherTemp';
	}
	if (receiptNo != "") {
		var requestData = {
			"receiptNo" : receiptNo,
			"type" : type
		};
		var URL = 'Form32Generation.html?getReceiptsDetailsTaxWise';
		var ajaxResponse = __doAjaxRequest(URL, 'POST', requestData, false, 'json');
		if (ajaxResponse) {
			var result = ajaxResponse[0];
			if (result != undefined && result != null && result != "I") {
				var amount = result[0];
				var date = result[1];
				if (methodFor === 'Security') {
					$("#receiptDateSec").val(date);
					$("#receiptAmntSec").val(amount);
				} else if (methodFor === 'Meter') {
					$("#receiptDateMet").val(date);
					$("#receiptAmntMet").val(amount);
				} else if (methodFor === 'OtherTemp') {
					$("#receiptDateOther").val(date);
					$("#receiptAmntOther").val(amount);
				}
			} else {
				var msg = "Please enter valid receipt no.";
				showErrormsgboxTitle(msg);
				if (methodFor === 'Security') {
					$("#receiptNoSec").val('');
				} else if (methodFor === 'Meter') {
					$("#receiptNoMet").val('');
				} else if (methodFor === 'OtherTemp') {
					$("#receiptNoOther").val('');
				}
			}
		}
	}
}