$(document).ready(function() {
	var isValidationError = $("#isValidationError").val();

	$('#rtiObjIssuerDetailsForm').validate({

		onkeyup : function(element) {
			this.element(element);
			console.log('onkeyup fired');
		},
		onfocusout : function(element) {
			this.element(element);
			console.log('onfocusout fired');
		}
	});
	
	prepareDateTag();
	

	$("#serviceId").change(function(e)
	{
		if($('#serviceId option:selected').attr('code') == "RFA")
		{
			$("#proceedbutton").show();
			$("#save").hide();
		}
		});

	$('body').on('focus', ".hasMobileNo", function() {
		$('.hasMobileNo').keyup(function() {
			this.value = this.value.replace(/[^1-9][0-9]{9}/g, '');
			$(this).attr('maxlength', '10');
		});
	});

	$('body').on('focus', ".hasPincode", function() {
		$('.hasPincode').keyup(function() {
			this.value = this.value.replace(/[^1-9][0-9]{5}/g, '');
			$(this).attr('maxlength', '6');
		});
	});
/*
	$("#objectionDeptId").change(function(e) {
		getObjectionServiceByDept();
	});*/
/*	

	$("#serviceId").change(function(e) {
		getDeptName();
	});*/
	
/*	if(isValidationError == "Y"){
		loadPreDataOnValidation();
	}*/
	
	
	/*
	$("#serviceId").change(function(e)
			
			{
		
				if($('#serviceId option:selected').attr('value') == "1252")
				{
					$("#rtiAppealPayment").show();
				}
				else if($('#serviceId option:selected').attr('value') == "48")
					{
					$("#rtiAppealPayment").hide();
					}
	
	
});*/
});

function resetRtiObjDetail() {
	$('input[type=text]').val('');
	$(".alert-danger").hide();
	$('#fName').val('');
	$('#lName').val('');
	$('#middleName').val('');
	$('#mobileNo').val('');
	$('#EmailID').val('');
	$('#address').val('');
	$("#rtiObjIssuerDetailsForm").validate().resetForm();
}


function saveObjectionDetailForm(element) {
	var errorList = [];
	errorList = validateObjDetailForm(errorList);
	var formName = findClosestElementId(element, 'form');
	var theForm = '#' + 'ObjIssuerDetailsForm';
	var requestData = __serializeForm(theForm);
	$.fancybox.close();
	if (errorList.length == 0) {
		if($("input:radio[name='offlineDTO.onlineOfflineCheck']").filter(":checked").val() == 'N' || $("input:radio[name='offlineDTO.onlineOfflineCheck']").filter(":checked").val() == 'P')
	  	{
		   return saveOrUpdateForm(element,"Objection Against Application is submitted successfully!", 'ObjectionDetails.html?PrintReport', 'saveObjectionDetails');
		   
	  	}
		else{
	/*var result= saveOrUpdateForm(element, "Objection Against Application is submitted successfully!",
				'AdminHome.html', 'saveObjectionDetails');*/
			var returnData = __doAjaxRequestForSave(
					"ObjectionDetails.html?saveObjectionDetails",
					'POST', requestData, false,'',element);
		   
		   if ($.isPlainObject(returnData))
			{
				var message = returnData.command.message;
				
				var hasError = returnData.command.hasValidationError;
				
				
				
				if(message && !hasError)
					{
					
					showBoxForProceed(message);
					}
				else if(hasError)
				{
					$('.error-div').html('<h2>Error Occured</h2>');	
				}
				else
					return returnData;
				
			}
		   else if (typeof(returnData) === "string")
			{
				$(formDivName).html(returnData);	
				prepareTags();
			}
			else 
			{
				alert("Invalid datatype received : " + returnData);
			}
	if(result==false){
		//getObjectionServiceByDept();
	}
	}
	}else {
		displayErrorsOnPage(errorList);
	}
	
}

function validateObjDetailForm(errorList) {
	
	var fName = $("#fName").val();
	var lName = $("#lName").val();
	var gender = $("#gender").val();
	var mobileNo = $("#mobileNo").val();
	var disputeLetterDate = $("#disputeLetterDate").val();
	var adharno = $("#uid").val();
	var objType = $("#serviceId").val();
	//var locationId=$("#locId").val();
	var appealobjdetails = $("#objectionDetails").val();
	var objRefNo = $("#objectionReferenceNumber").val();
	var objectionOn = $("#objectionOn").val();
	var email = $("#EmailID").val();
	var address = $("#address").val();
	
	
	
	if (fName == "" || fName == undefined) {
		errorList.push(getLocalMessage("obj.val.first.name.not.empty"));
	}
	if (lName == "" || lName == undefined) {
		errorList.push(getLocalMessage("obj.val.last.name.not.empty"));
	}
	if (disputeLetterDate == "" || disputeLetterDate == undefined) {
		errorList.push(getLocalMessage("obj.val.dispute.letter.date.not.empty"));
	}
	/*if (gender == "0" || gender == undefined) {
		errorList.push(getLocalMessage("obj.val.sel.gender"));
	}*/
	/*if (mobileNo == "" || mobileNo == undefined) {
		errorList.push(getLocalMessage("obj.val.mob.not.empty"));
	}*/
    /* if (adharno == "" || adharno == undefined) {
		errorList.push(getLocalMessage("obj.val.adhaar.no"));
	}*/
	if (address == "" || address == " " || address == undefined) {
		errorList.push(getLocalMessage("Address can not be empty"));
	}
	if (objType == "0" || objType == undefined || objType=="") {
		errorList.push(getLocalMessage("obj.val.obj.type.not.empty"));
	}
	if (appealobjdetails == "" || appealobjdetails == undefined) {
		errorList.push(getLocalMessage("obj.val.obj.not.empty"));
	}
/*	if (locationId == "0" || locationId == undefined || locationId=="") {
		errorList.push(getLocalMessage("obj.val.sel.location"));
	}*/
	if (objectionOn == "0" || objectionOn == undefined || objectionOn=="") {
		errorList.push(getLocalMessage("obj.val.sel.objection"));
	}
	if (objRefNo == "" || objRefNo == undefined) {
		errorList.push(getLocalMessage("obj.val.pro.no.not.empty"));
	}
	 if ($.trim($("#mobileNo").val()) == ''
			|| $.trim($("#mobileNo").val()) == null) {
		errorList.push(getLocalMessage("obj.val.mob.not.empty"));
	      } 
		else {
			var phoneno = /^[1-9]{1}[0-9]{9}$/;
			var phNo = $.trim($("#mobileNo").val());
			if (!phoneno.test(phNo)) {
				errorList.push(getLocalMessage("Please enter Valid mobile number"));
			}
		}
	  if ($.trim($("#EmailID").val()) == ''
			|| $.trim($("#EmailID").val()) == null) {
		errorList.push(getLocalMessage("Email can not be empty."));
	      } 
	 else { 
			var emailAdd = $.trim($("#EmailID").val());
			var emailPattern = /^\w+([\.-]?\w+)*@\w+([\.-]?\w+)*(\.\w{2,3})+$/;
			if (!emailPattern.test(emailAdd)) {
				errorList.push(getLocalMessage("Please enter valid email"));
			}
		}
	return errorList;
}

function getObjectionServiceByDept(){
	var errorList = [];
	var requestData = {"objectionDeptId":$('#objectionDeptId option:selected').attr('value')}
	$('#deptCode').val($('#objectionDeptId option:selected').attr('code'));
	var URL = 'ObjectionDetails.html?getObjectionServiceByDepartment';
	var returnData=  __doAjaxRequest(URL,'POST',requestData, false,'html');
	$('#serviceId').html('');
	$('#serviceId').append(
			$("<option></option>").attr("value", "").text(
					getLocalMessage('selectdropdown')));
	
	if(returnData != null && returnData != undefined && returnData != "" && returnData != "[]")
	{
		var prePopulate = JSON.parse(returnData);
		$.each(prePopulate, function(index, value) {
			 $('#serviceId').append($("<option></option>").attr("value",value.lookUpId).attr("code",value.lookUpCode).text(value.descLangFirst));

			
			/*$('#serviceId').append(
					$("<option></option>").attr("value", value.lookUpCode).text(
							(value.descLangFirst)));*/
		});
		
	}else{
		
		errorList
		.push(getLocalMessage('obj.val.configure.service'));
	}
	if (errorList.length > 0) {
		displayErrorsOnPage(errorList);
	}
	
	getLocationByDeptName();
}

function getDeptName()
{
	var requestData = {"objectionDeptId":$('#objectionDeptId option:selected').attr('value')}
	var URL = 'ObjectionDetails.html?getDeptName';
	var returnData=  __doAjaxRequest(URL,'POST',requestData, false,'html');
	if(returnData != null)
	{
		$("#objectionReferenceNumber").html(returnData);
	}
}
function getLocationByDeptName()
{
	//var errorList = []; changed to non mand field
	var requestData = {"objectionDeptId":$('#objectionDeptId option:selected').attr('value')}
	var URL = 'ObjectionDetails.html?getLocationByDepartment';
	var returnData=  __doAjaxRequest(URL,'POST',requestData, false,'html');
	$('#locId').html('');
	$('#locId').append(
			$("<option></option>").attr("value", "").text(
					getLocalMessage('selectdropdown')));
		
	if(returnData != null && returnData != undefined && returnData != "" && returnData != "[]")
	{
		var prePopulate = JSON.parse(returnData);
		$.each(prePopulate, function(index, value) {
			$('#locId').append(
					$("<option></option>").attr("value", value.lookUpId).text(
							(value.descLangFirst)));
		});
	}/*else{
		
		errorList
		.push(getLocalMessage('obj.val.configure.location'));
	}
	if (errorList.length > 0) {
		displayErrorsOnPage(errorList);
	}*/
}

function loadPreDataOnValidation(){
	getObjectionServiceByDept();
	getDeptName();
}


function getCharges(element){
	var serviceCode =$('#serviceId option:selected').attr('value');
	var theForm	=	'#ObjIssuerDetailsForm';
	var data = {};
	data = __serializeForm(theForm);
	var URL = 'ObjectionDetails.html?saveObjectionOrGetCharges';
	returnData = __doAjaxRequest(URL, 'POST', data, false);
	if(returnData){
	$(formDivName).html(returnData);

	
	}
}

function validateConnectionNo(connectionNo)
{
	var errorList = []; 
	var requestData = {"connectionNo":connectionNo}
	var URL = 'ObjectionDetails.html?validateConnectionNo';
	var isValid=  __doAjaxRequest(URL,'POST',requestData, false,'html');
	if(!isValid)
	{
		errorList
		.push(getLocalMessage('obj.val.configure.location'));
	}
	if (errorList.length > 0) {
		displayErrorsOnPage(errorList);
	}
}

function validateBillNo(billNo,connectionNo)
{
	var errorList = []; 
	var requestData = {"billNo":billNo,"connectionNo":connectionNo}
	var URL = 'ObjectionDetails.html?validateBillNo&connectionNo';
	var isValid=  __doAjaxRequest(URL,'POST',requestData, false,'html');
	if(!isValid)
	{
		errorList
		.push(getLocalMessage('obj.val.configure.location'));
	}
	if (errorList.length > 0) {
		displayErrorsOnPage(errorList);
	}
}

function getCcnDetails(element)
{
	var errorList = []; 
	var connectionNo = $("#objectionReferenceNumber").val();
	var requestData = {"connectionNo":connectionNo}
    var URL = 'ObjectionDetails.html?ValidateConnection';
	var isValid=  __doAjaxRequest(URL,'POST',requestData, false,'html');
		var prePopulate = JSON.parse(isValid);
		console.log(prePopulate);
		if(prePopulate != null && prePopulate.fName !=null){
	var URL = 'ObjectionDetails.html?getCcnDetails';
	var returnData=  __doAjaxRequest(URL,'POST',requestData, false,'html');
	if(returnData != null && returnData != undefined && returnData != "" && returnData != "[]")
	{
			/*var divName = '.widget';
			$(divName).removeClass('ajaxloader');
			$(divName).html(returnData);*/
		$('#fName').val(prePopulate.fName);
		$('#lName').val(prePopulate.lName);
		$('#middleName').val(prePopulate.mName);
		$('#mobileNo').val(prePopulate.mobileNo);
		$('#EmailID').val(prePopulate.eMail);
		$('#address').val(prePopulate.address);
		
		
	}
	}else{
		errorList
		.push(getLocalMessage('Please enter valid Connection number'));
	}
	if (errorList.length > 0) {
		displayErrorsOnPage(errorList);
	}
}

function getBillDetails(element)
{
	var errorList = []; 
	var theForm	=	'#ObjIssuerDetailsForm';
	var data = {};
	data = __serializeForm(theForm);
	var billNo = $("#billNo").val();
	var requestData = {"billNo":billNo}
	var BillURL = 'ObjectionDetails.html?getValidateBill';
	var returnData=  __doAjaxRequest(BillURL,'POST',data, false,'html');
	var prePopulate1 = JSON.parse(returnData);
	/*var URL = 'ObjectionDetails.html?getBillDetails';
	var returnData=  __doAjaxRequest(URL,'POST',data, false,'html');*/
	if(returnData != null && returnData != undefined && returnData != "" && returnData != "[]")
	{
		var prePopulate = JSON.parse(returnData);
		console.log(prePopulate.bmBillDate);
		var bmBillDate = prePopulate.bmBillDate;
		if(prePopulate.bmBillDate != null){
			/*var billDate = [];
			billDate = bmBillDate.split('-');
			var date = billDate[2] +'/' +billDate[1] +'/'+billDate[0];
			$('#billDate').val(date);
			var billActualDueDate = prePopulate.billActualDueDate;
			var billDueDate = [];
			billDueDate = billActualDueDate.split('-');
			var date2 = billDueDate[2] +'/' +billDueDate[1] +'/'+billDueDate[0];
			$('#dueDate').val(date2);*/
			if(prePopulate1.billCount !=0){
			/*var URL = 'ObjectionDetails.html?getBillDetails';
			var returnBillData=  __doAjaxRequest(URL,'POST',data, false,'html');
			var divName = '.widget';
			$(divName).removeClass('ajaxloader');
			$(divName).html(returnBillData);*/
				var billDate = [];
				billDate = bmBillDate.split('-');
				var date = billDate[2] +'/' +billDate[1] +'/'+billDate[0];
				$('#billDate').val(date);
				var billActualDueDate = prePopulate.billActualDueDate;
				var billDueDate = [];
				billDueDate = billActualDueDate.split('-');
				var date2 = billDueDate[2] +'/' +billDueDate[1] +'/'+billDueDate[0];
				$('#dueDate').val(date2);
			prepareDateTag();
			
			}else{
				errorList.push(getLocalMessage('First bill not allow for Objection'));
			}
		}else{
			errorList.push(getLocalMessage('please enter valid Bill number'));
		}
		
		
	}
	else{
		errorList
		.push(getLocalMessage('obj.val.configure.location'));
	}
	if (errorList.length > 0) {
		displayErrorsOnPage(errorList);
	}
}

function showBoxForProceed(succesMessage) {

    var childDivName = '.msg-dialog-box';
    var message = '';
    var Proceed = "proceed";
    var no = 'No';
    message += '<p class="text-blue-2 text-center padding-15">' + succesMessage
	    + '</p>';

    /*var redirectUrl = 'ObjectionDetails.html?PrintReport';
	message += '<div class=\'text-center padding-bottom-10\'>'
		+ '<input type=\'button\' value=\'' + 'Proceed'
		+ '\'  id=\'btnNo\' class=\'btn btn-success\'    '
		+ ' onclick="showSaveResultBox(\'' + returnData + '\',\'' + messagereturn
		+ '\',\'' + redirectUrl + '\')"/>' + '</div>';*/
	
    message += '<div class=\'text-center padding-bottom-10\'>'
	    + '<input class="btn btn-success" style="margin-right:10px" type=\'button\' value=\''
	    + Proceed + '\'  id=\'Proceed\' ' + ' onclick="goToDashBoard();"/>'
	    + '</div>';
    $(childDivName).addClass('ok-msg').removeClass('warn-msg');
    $(childDivName).html(message);
    $(childDivName).show();
    $('#Proceed').focus();
    showModalBoxWithoutClose(childDivName);
}
function showBoxForApproval(element) {

    var childDivName = '.msg-dialog-box';
    var message = '';
    var succesMessage = 'Do you want to proceed';
    var Proceed = "proceed";
    var no = getLocalMessage('eip.commons.no');	
	var yes = getLocalMessage('eip.commons.yes');
    message += '<p class="text-blue-2 text-center padding-15">' + succesMessage
	    + '</p>';

    var redirectUrl = 'ObjectionDetails.html?PrintReport';

	message += '<div class=\'text-center\'><input type=\'button\' class= "btn btn-success" value=\''
			+ yes + '\'  id=\'btnNo\'  onclick="saveObjectionDetailForm(this)"/>' + '&nbsp'
			+'<input type=\'button\' class= "btn btn-danger" value=\''+no+'\'  id=\'no\' '+ 
			' onclick="closeBox()"/></div>';
	$(errMsgDiv).addClass('ok-msg').removeClass('warn-msg');
	$(errMsgDiv).html(message);
	$(errMsgDiv).show();
	$('#btnNo').focus();
	showModalBoxWithoutClose(errMsgDiv);
}

function closeBox() {
	$.fancybox.close();	
}

function goToDashBoard(){
	window.location.href="AdminHome.html";
	
}
