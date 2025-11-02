var total =0;

 /* 
$(document).ready(function(e) {
	if($("#hideFlag").val()!=Y){
	 dataBillDataTable();
	}
});*/

/*function billCheck(){
	 
	 var billSelectIndex = $('#priorTo2001Bill').DataTable().rows().nodes().to$().find('.billCheck:checked').length;
	 if(billSelectIndex>6){
		 alert("Please Select Only 6 Bills");
		 errorList.push("Please Select Only 6 Bills");
	 }
}*/

function dataBillDataTable(){
	 
	$('#priorTo2001Bill').DataTable({
		"aLengthMenu": [ [5, 10, 15, -1], [5, 10, 15, "All"] ],
		"oLanguage": { "sSearch": "" } ,
	    "iDisplayLength" : 5, 
	    "bInfo" : true,
	    "lengthChange": true,
	    "bPaginate": true,
	    "bFilter": true
	});
	
}

function payAmountFunction(id){
	
	var individualBillAmount = $("#totalOutstandingAmount"+id).val();
	 if($('#billCheck'+id).is(':checked')){
	   total=+total + +individualBillAmount;
	 //  billCheck();
	 }else{
		 total= total  - individualBillAmount; 
	 }
	$("#totalOutstanding").val(total);
	
}

  
function serachWaterBillPaymentData(obj)
 {
	 
	 $("#validationerrordiv").empty();
	 $("#errorDiv").empty();
	 var errorList = [];
		errorList = validateCcnNUm(errorList);
	if(errorList.length>0 ){
		displayErrorsOnPage(errorList);
	}else{
		 
	      var theForm	=	'#CollectionPriorTo2001';
			var requestData = {};
		    requestData = __serializeForm(theForm);
		    //requestData= $('#WaterBillPaymentId').serialize();
			 var returnData =__doAjaxRequest('CollectionPriorTo2001.html?serachWaterBillPayment','POST',requestData, false,'html');
			if(returnData){
				var divName = '#billDetailId';
				var div = '#validationDiv';
					var tempDiv = $('<div id="tempDiv">' + returnData + '</div>');
				var errorsPresent = tempDiv.find('#errorDiv');
				if(errorsPresent.length>0){
					$(div).html(returnData);
				}else{
				$(divName).html(returnData);
				}
				$(divName).removeClass('ajaxloader');
				$("#oldCcnNumber").prop("readOnly",true).val();
			}
 }
 }

 function validateCcnNUm(errorList) {
		
		
		var ccnNum = $("#oldCcnNumber").val();
		
		if(ccnNum == "" || ccnNum== undefined ){
			errorList.push(getLocalMessage("water.connectionNotEmpty"));
		}else if(ccnNum.length<10){
			errorList.push(getLocalMessage("water.billConLengthValid"));
		}
		return errorList;
 }
 
 
function validateBill(errorList){
	 var totalOutstanding= $("#totalOutstanding").val();
	 var payAmount = $("#payAmount").val();
	 
	 if(totalOutstanding == "" || totalOutstanding== undefined || totalOutstanding==0){
			errorList.push(getLocalMessage("water.selectBillValid"));
		}
	 if(payAmount == "" || payAmount== undefined || payAmount==0){
			errorList.push(getLocalMessage("water.billamountValid"));
		}
	 
	 return errorList;
 }
 
 
 
 function saveData(element) {
		conformToSaveData('saveId');
	}

	function conformToSaveData(element){
		
		var	errMsgDiv		=	'.msg-dialog-box';
		var message='';
		var cls = 'Yes';
		var cls1 = 'No';
		
		message	+='<h4 class=\"text-center text-blue-2 padding-10\">Do you want to save</h4>';
		 message	+='<div class=\'text-center padding-bottom-10\'>'+	
		'<input type=\'button\' value=\''+cls+'\'  id=\'btnNo\' class=\'btn btn-blue-2 \'    '+ 
		' onclick="saveCollectionData(\''+element+'\')"/>'+
		' <input type=\'button\' value=\''+cls1+'\'  id=\'btnNo\' class=\'btn btn-blue-2 \'    '+ 
		' onclick="closeWindow()"/>'+ 
		'</div>';

		$(errMsgDiv).addClass('ok-msg').removeClass('warn-msg'); 
		$(errMsgDiv).html(message);
		$(errMsgDiv).show();
		$('#btnNo').focus();
		showModalBox(errMsgDiv);
	}

	function saveCollectionData(id)
	{
		 var element =  document.getElementById(id);
		 
		 var errorList = []; 
			errorList = validateCcnNUm(errorList);
			errorList = validateBill(errorList);
			 errorList = validationForCollectionType(errorList);
			 if(errorList.length==0 && $("input:radio[name='offlineDTO.onlineOfflineCheck']").filter(":checked").val() != 'POS'){
				 errorList = collectionModeValidation(errorList);
			          }
		if(errorList.length==0){

			   if ($("input:radio[name='offlineDTO.onlineOfflineCheck']").filter(":checked").val() == 'N'|| $("input:radio[name='offlineDTO.onlineOfflineCheck']").filter(":checked").val() == 'P')
				{
			var selectBills = $('#priorTo2001Bill').DataTable().rows().nodes().to$();
			$.each(selectBills, function(index, value){
				var foundObj = $(value).find('.billCheck:checked');
				if(foundObj.length > 0) {
					var nameAttr = $($("<table><tr>"+$(value).html()+"</tr></table>").find("td")[1]).find("input").prop("name");
					if($( "#CollectionPriorTo2001Bill" ).find("input[name='"+nameAttr+"']").length==0){
						$( "#CollectionPriorTo2001Bill" ).append("<table><tr>"+$(value).html()+"</tr></table>");
						$( "#CollectionPriorTo2001Bill" ).find("input[name^='"+nameAttr.split(".")[0]+"'][name$='checkFlag'][type='checkbox']").attr("checked","checked");
					}
				}
			});
			var saveData =  saveOrUpdateForm(element,"Bill Payment done successfully!", 'CollectionPriorTo2001.html?redirectToView', 'saveform');
			//checking if validation errors are existing or not 
			var tempDiv = $('#validationerrordiv');
			var errorsPresent = tempDiv.find('#validationerror_errorslist');
		// If validation errors are existing..then disposing the pop-up box
			if(errorsPresent != undefined && errorsPresent && errorsPresent.length > 0) {
				$('.child-popup-dialog').hide();
				disposeModalBox();
				$.fancybox.close();
			}else{
				showConfirmBox();
			}
		 }else if ($("input:radio[name='offlineDTO.onlineOfflineCheck']").filter(":checked").val() == 'POS') {
			 $("#payModeData").html('');
			 disposeModalBox();
				$.fancybox.close();
			 var selectBills = $('#priorTo2001Bill').DataTable().rows().nodes().to$();
				$.each(selectBills, function(index, value){
					var foundObj = $(value).find('.billCheck:checked');
					if(foundObj.length > 0) {
						var nameAttr = $($("<table><tr>"+$(value).html()+"</tr></table>").find("td")[1]).find("input").prop("name");
						if($( "#CollectionPriorTo2001Bill" ).find("input[name='"+nameAttr+"']").length==0){
							$( "#CollectionPriorTo2001Bill" ).append("<table><tr>"+$(value).html()+"</tr></table>");
							$( "#CollectionPriorTo2001Bill" ).find("input[name^='"+nameAttr.split(".")[0]+"'][name$='checkFlag'][type='checkbox']").attr("checked","checked");
						}
					}
				});
				var saveData =  saveOrUpdatePosForm(element, 'redirectToPosPay');
				//checking if validation errors are existing or not 
				var tempDiv = $('#validationerrordiv');
				var errorsPresent = tempDiv.find('#validationerror_errorslist');
			// If validation errors are existing..then disposing the pop-up box
				if(errorsPresent != undefined && errorsPresent && errorsPresent.length > 0) {
					$('.child-popup-dialog').hide();
					disposeModalBox();
					$.fancybox.close();
				}/*else{
					showConfirmBox();
				}*/
		 }
		}else{
			displayErrorsOnPage(errorList);
			$('.child-popup-dialog').hide();
			disposeModalBox();
			$.fancybox.close();
			
		}
	  
	} 

	function showConfirmBox(){
		var	errMsgDiv		=	'.msg-dialog-box';
		var message='';
		var cls = 'Proceed';
		
		message	+='<h4 class=\"text-center text-blue-2 padding-10\">Collection Is Saved Sucessfully</h4>';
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
		
		var url = 'CollectionPriorTo2001.html?redirectToView';
		// var theForm	=	'#CollectionPriorTo2001';
			var requestData = {};
		   // requestData = __serializeForm(theForm);
		    //requestData= $('#WaterBillPaymentId').serialize();
			 var returnData =__doAjaxRequest(url,'POST',requestData, false,'html');
			 var div = '#validationDiv';
			 $('.child-popup-dialog').hide();
				disposeModalBox();
				$.fancybox.close();
			 $(div).html(returnData);
			
		  
	}

	function closeWindow(){
		
			$('.child-popup-dialog').hide();
			disposeModalBox();
			$.fancybox.close();
		
	}
	
	
	 function collectionModeValidation(errorList) {
			$(".billDetails").each(function(i) {
				errorList = validatePayModeDetails(errorList, i);
				
			});
			if(errorList.length==0){
				 var payAmount = $("#payAmount").val();
				 var multiAmount = $("#multiAmount").val();
				 if(payAmount!=undefined && payAmount!=""&& payAmount!=multiAmount){
					 errorList.push(getLocalMessage("water.billPayableamntSame"));
				 }
				 }
			return errorList;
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
	var URL = 'CollectionPriorTo2001.html?getPosPayStatus';
	var requestData = JSON.stringify(data);
	var ajaxResponse = __doAjaxRequestJson(URL, 'POST', requestData, false, 'json');

	if (ajaxResponse.Status === "AUTHORIZED" && ajaxResponse.MessageCode === "P2P_DEVICE_TXN_DONE") {
		var saveResponse = saveOrUpdateForm(element, "Bill Payment done successfully!", 'CollectionPriorTo2001.html?redirectToView', 'saveform');
		showConfirmBox();
	}
	else if (ajaxResponse.MessageCode === "P2P_DEVICE_RECEIVED") {
		showTransactionOptions("Please Complete the Transaction on POS Machine", data, element);
	}
	else if (ajaxResponse.MessageCode === "P2P_DEVICE_CANCELED") {
		showTransactionOptions("Transaction Cancelled", data, element);
		setTimeout(function() {
			window.location.href = 'CollectionPriorTo2001.html';
		}, 2000);
	}
}


function cancelTransaction(data, element) {
	var URL = 'CollectionPriorTo2001.html?cancelTransaction';
	var requestData = JSON.stringify(data);
	var ajaxResponse = __doAjaxRequestJson(URL, 'POST', requestData, false, 'json');

	if (ajaxResponse.Status === 'true') {
		showTransactionOptions("Transaction Cancelled", data, element);
		setTimeout(function() {
			window.location.href = 'CollectionPriorTo2001.html';
		}, 2000);
	}
}