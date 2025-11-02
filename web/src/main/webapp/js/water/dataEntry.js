$(document).ready(function(e){
	
	//Defect #8723
	//Cut date should not be greater than 31/03/2001. 

	//dateChange();
	$('.lessthancurrdate').datepicker({
		dateFormat: 'dd/mm/yy',	
		changeMonth: true,
		changeYear: true,
		maxDate:'01/04/2002',
		yearRange: "-100:-0",
	});
	if($("#editFlag").val()!='Y'){
	  addressCheck();
	}
	 $("#addressCheck").click(function(){
		 
		 addressCheck();
			 });
 
});

/*$('#mrdDate').datepicker({
	dateFormat: 'dd/mm/yy',	
	changeMonth: true,
	changeYear: true,
	maxDate:DateChange,
	yearRange: "-100:-0",
});
*/

function addressCheck(){
	
	 if($('#addressCheck').is(':checked')){
		    var  contactPerson = $('#contactPerson').val();
	      	var buildIngName =$('#buildIngName').val();
			var	 plotNo =$('#plotNo').val();
			var streetName =$('#streetName').val();
			var areaName =$('#areaName').val();
			var pinCode =$('#pinCode').val();
			
			$("#bmContactPerson").prop("readOnly",true).val(contactPerson);
			$("#bmBuildIngName").prop("readOnly",true).val(buildIngName);
			$("#bmPlotNo").prop("readOnly",true).val(plotNo);
			$("#bmStreetName").prop("readOnly",true).val(streetName);
			$("#bmAreaName").prop("readOnly",true).val(areaName);
			$("#bmPinCode").prop("readOnly",true).val(pinCode);
	 }else{
	   	 $("#bmContactPerson").prop("readOnly",false).val('');
			$("#bmBuildIngName").prop("readOnly",false).val('');
			$("#bmPlotNo").prop("readOnly",false).val('');
			$("#bmStreetName").prop("readOnly",false).val('');
			$("#bmAreaName").prop("readOnly",false).val('');
			$("#bmPinCode").prop("readOnly",false).val('');
	 }

}


function getCcnFromCcnMaster(){
	 
	var ccnregexPattern = /^[A-Z]{3}\d{7}$/;
	var ccnNum = $("#oldCcnNumber").val();
	 var errorList = [];	
		errorList = validateCcnNUm(errorList);
		 if(!(ccnregexPattern.test(ccnNum))){
			  errorList.push("Connection Number allow capital alphabet and Number");
		 }
	 if(errorList.length>0){
		 displayErrorsOnPage(errorList); 
	 }else{
	var ccnNo = $("#oldCcnNumber").val();
	var requestUrl = "CcnDataEntry.html?getCcnFromCcnMaster";
	var requestData = {
		"id" : ccnNo
	};
	var ajaxResponse = __doAjaxRequest(requestUrl, 'post', requestData, false,'json');
	if(ajaxResponse){
		$("#errorDivId").html(getLocalMessage("water.validation.ccnNumber.exist"))
		.show()
	 
	}else{
		$("#errorDivId").empty();
		$("#oldCcnNumber").prop("readOnly",true).val();
	}
}
}


function validateCcnNUm(errorList) {
	
	var ccnNum = $("#oldCcnNumber").val();
	
	if(ccnNum == "" || ccnNum== undefined ){
		errorList.push("Ccn number Should not be empty");
	}else if(ccnNum.length<10){
		errorList.push("Ccn number Should be 10 degits");
	}
	return errorList;
}

function validateCcnNUmEdit(errorList) {
	
	var ccnNum = $("#oldCcnNumberEdit").val();
	
	if(ccnNum == "" || ccnNum== undefined ){
		errorList.push("Ccn number Should not be empty");
	}else if(ccnNum.length<10){
		errorList.push("Ccn number Should be 10 degits");
	}
	return errorList;
}


function validateApplicantInfo(errorList) {
	//var ccnregexPattern = /^[A-Z @.$#*]{3}\d{7}$/;
	var ccnNum = $("#oldCcnNumber").val();
	var binder = $("#binder").val();
	var folio = $("#folio").val();
	var oldSecId = $("#oldSecId").val();
	var name = $("#name").val();
	var sacNo = $("#sacNo").val();
	var contactPerson = $("#contactPerson").val();
	var buildIngName = $("#buildIngName").val();
	var plotNo = $("#plotNo").val();
	var streetName = $("#streetName").val();
	var areaName = $("#areaName").val();
	var pinCode = $("#pinCode").val();
	var bmContactPerson = $("#bmContactPerson").val();
	var bmBuildIngName = $("#bmBuildIngName").val();
	var bmPlotNo = $("#bmPlotNo").val();
	var bmStreetName = $("#bmStreetName").val();
	var bmAreaName = $("#bmAreaName").val();
	var bmPinCode = $("#bmPinCode").val();
	var mrdDate = $("#mrdDate").val();
	
 
	var pinCodeLength = $("#pinCode").val().length;
	
	var bmPinCodeLength = $("#bmPinCode").val().length;
	
	var oldSecId = $("#oldSecId").val();
	
	if (oldSecId == "0" || oldSecId == "" ||  oldSecId == undefined) {
		errorList.push("Please Select Section");
	      }
	if (ccnNum == "" ||  ccnNum == undefined) {
	errorList.push(getLocalMessage('water.validation.ccnNum'));
      }else if(ccnNum.length<10){
    	  errorList.push("Connection Number Should Contain 10 Characters");
      }
	if (mrdDate == "" ||  mrdDate == undefined) {
		errorList.push("Please Select Cut Date");
	      }
	if (binder == "" ||  binder == undefined) {
		errorList.push(getLocalMessage('water.validation.binder'));
	      }
	if(binder.length<3){
		errorList.push("Binder Number Should Contain 3 digits");
	}
	if (folio == "" ||  folio == undefined || folio==0) {
		errorList.push(getLocalMessage('water.validation.folio'));
	      }
	if(folio.length<3){
		errorList.push("Folio Number Should Contain 3 digits");
	}
	if (oldSecId == "" ||  oldSecId == undefined) {
		errorList.push(getLocalMessage('water.validation.oldSecId'));
	      }
	if (name == "" ||  name == undefined) {
		errorList.push(getLocalMessage('water.validation.name'));
	      }
	/*if (sacNo == "" ||  sacNo == undefined) {
		errorList.push(getLocalMessage('water.validation.sacNo'));
	      }else if(sacNo.length<15){
	    	  errorList.push("Sac Number Shoiuld be 15 digits"  ); 
	      }*/
	
	if(sacNo != "" &&  sacNo != undefined && sacNo.length<15){
  	  errorList.push("Sac Number Shoiuld be 15 digits"  ); 
    }
	if (contactPerson == "" ||  contactPerson == undefined) {
		errorList.push(getLocalMessage('water.validation.contactPerson'));
	      }
	if (buildIngName == "" ||  buildIngName == undefined) {
		errorList.push(getLocalMessage('water.validation.buildIngName'));
	      }
	if (plotNo == "" ||  plotNo == undefined) {
		errorList.push(getLocalMessage('water.validation.plotNo'));
	      }
	if (streetName == "" ||  streetName == undefined) {
		errorList.push(getLocalMessage('water.validation.streetName'));
	      }
	if (areaName == "" ||  areaName == undefined) {
		errorList.push(getLocalMessage('water.validation.areaName'));
	      }
	if (pinCode == "" ||  pinCode == undefined) {
		errorList.push(getLocalMessage('water.validation.pinCode'));
	      }
	if (bmPinCode == "" ||  bmPinCode == undefined) {
		errorList.push(getLocalMessage('water.validation.bmPinCode'));
	      }
	if (bmAreaName == "" ||  bmAreaName == undefined) {
		errorList.push(getLocalMessage('water.validation.bmAreaName'));
	      }
	if (bmStreetName == "" ||  bmStreetName == undefined) {
		errorList.push(getLocalMessage('water.validation.bmStreetName'));
	      }
	if (bmPlotNo == "" ||  bmPlotNo == undefined) {
		errorList.push(getLocalMessage('water.validation.bmPlotNo'));
	      }
	if (bmBuildIngName == "" ||  bmBuildIngName == undefined) {
		errorList.push(getLocalMessage('water.validation.bmBuildIngName'));
	      }
	if (bmContactPerson == "" ||  bmContactPerson == undefined) {
		errorList.push(getLocalMessage('water.validation.bmContactPerson'));
	      }
	if (pinCodeLength < 6) {
		errorList.push(getLocalMessage('water.validation.pinLength'));
	}
	if (bmPinCodeLength < 6) {
		errorList.push(getLocalMessage('water.validation.pinLength'));
	}
	
	return errorList;
}
function displayErrorsOnPage(errorList) {
	var errMsg = '<button type="button" class="close" onclick="closeOutErrBox()" aria-label="Close"><span aria-hidden="true">&times;</span></button>';

	errMsg += '<ul>';

	$.each(errorList, function(index) {
		errMsg += '<li>' + errorList[index] + '</li>';
	});

	errMsg += '</ul>';

	$('html,body').animate({
		scrollTop : 0
	}, 'slow');
	$('.error-div').html(errMsg);
	$(".error-div").show();
	return false;
}
function resetData(element) {
	$("#ccnDataEntry").submit();
}




function saveDataEntry(element){
	$("#validationerrordiv").empty();
	conformToSaveData(element);
}

function conformToSaveData(element){
	
	var	errMsgDiv		=	'.msg-dialog-box';
	var message='';
	var cls = 'Yes';
	var cls1 = 'No';
	
	message	+='<h4 class=\"text-center text-blue-2 padding-10\">Do you want to save</h4>';
	 message	+='<div class=\'text-center padding-bottom-10\'>'+	
	'<input type=\'button\' value=\''+cls+'\'  id=\'btnNo\' class=\'btn btn-blue-2 \'    '+ 
	' onclick="saveData()"/>'+
	' <input type=\'button\' value=\''+cls1+'\'  id=\'btnNo\' class=\'btn btn-blue-2 \'    '+ 
	' onclick="closeWindow()"/>'+ 
	'</div>';

	$(errMsgDiv).addClass('ok-msg').removeClass('warn-msg'); 
	$(errMsgDiv).html(message);
	$(errMsgDiv).show();
	$('#btnNo').focus();
	showModalBox(errMsgDiv);
}

function saveData()
{
	 
	 var errorList = [];	 
	errorList = validateApplicantInfo(errorList);
	// Defect #8673
	if (errorList.length == 0) {
		var theForm = '#ccnDataEntry';
		var request = __serializeForm(theForm);
		var url = 'CcnDataEntry.html?saveform';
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

function closeWindow(){
	
		$('.child-popup-dialog').hide();
		disposeModalBox();
		$.fancybox.close();
	
}


function getCcnDataByCcnNum(obj) {
	
	 var errorList = [];
		errorList = validateCcnNUmEdit(errorList);
	
	if(errorList.length>0 ){
		displayErrorsOnPage(errorList);
	}else{
		var formName = findClosestElementId(obj, 'form');

		var theForm = '#' + formName;

		var url = 'EditCcnDataEntry.html?getCcnData';
		$(theForm).attr('action', url);
		$(theForm).submit();
	}
}

function dateChangeBasedOnSection(){
	
	var oldSecId = $("#oldSecId").val();
	var requestUrl = "CcnDataEntry.html?cahngeDate";
	var requestData = {
		"oldSecId" : oldSecId
	};
	  var DateChange = __doAjaxRequest(requestUrl, 'post', requestData, false,'json');
	  dateChange(DateChange);
    //$("#maxDate").val(ajaxResponse);
}

function dateChange(DateChange){
	$('.lessthancurrdate').datepicker('destroy');
	$('.lessthancurrdate').datepicker({
		dateFormat: 'dd/mm/yy',	
		changeMonth: true,
		changeYear: true,
		maxDate:DateChange,
		yearRange: "-100:-0",
	});

}
	