
$(document).ready(function(e){
	
	
	$("#billAddButton0").attr('disabled', true);
	$("#billDelButton0").attr('disabled', true);
	
	
$(".chqueDate").datepicker({
	dateFormat: 'dd/mm/yy',	
	changeMonth: true,
	changeYear: true,
	maxDate: '-0d',
	yearRange: "-100:-0",
});

$(".collectionDate").datepicker({
	dateFormat: 'dd/mm/yy',	
	changeMonth: true,
	changeYear: true,
	maxDate: '-0d',
	yearRange: "-100:-0",
});

$(".chequeDate").datepicker({
	dateFormat: 'dd/mm/yy',	
	changeMonth: true,
	changeYear: true,
	maxDate: '-0d',
	yearRange: "-100:-0",
});

  
$('#chqNum').change(function(){
	   $("#bmChqDDNo").prop("disabled", !$(this).is(':checked'));
});

$('#chqDateCheck').change(function(){
	   $("#chequeDate").prop("disabled", !$(this).is(':checked'));
});

$('#newMicrCodeCheck').change(function(){
	   $("#newMicrCode").prop("disabled", !$(this).is(':checked'));
});

$('#cheQueAmountCheck').change(function(){
	   $("#cheQueAmount").prop("disabled", !$(this).is(':checked'));
});

});

function serachReceiptData(obj){
	
	var errorList = [];
	
	errorList = validateFields(errorList);
	if(errorList.length==0){
		
		
    var formName	=	findClosestElementId(obj,'form');
	var theForm	=	'#'+formName;
	
	var url		=	'CMDCorrection.html?searchChequeData';
		
	$(theForm).attr('action',url);
	
	$(theForm).submit();
	 
	}else{
		displayErrorsOnPage(errorList);
	}
	
}

function validateFields(errorList){
	var oldCheqNum = $("#oldCheqNum").val();
	var oldChqueDate = $("#oldChqueDate").val();
	var oldMicrCode = $("#oldMicrCode").val();
	var collectionDate = $("#collectionDate").val();
	
	if(oldCheqNum == "" || oldCheqNum== undefined ){
		errorList.push("Please Enter Old Cheque Num");
	}
	if(oldChqueDate == "" || oldChqueDate== undefined ){
		errorList.push("Please Enter Old Cheque Date");
	}
	if(oldMicrCode == "" || oldMicrCode== undefined ){
		errorList.push("Please Enter Old Micr Code");
	}
	if(collectionDate == "" || collectionDate== undefined ){
		errorList.push("Please EnterCollection Date");
	}
	return errorList;
}


function updateFieldValidation(errorList){

	var bmChqDDNo = $("#bmChqDDNo").val();
	var chequeDate = $("#chequeDate").val();
	var newMicrCode = $("#newMicrCode").val();
	var cheQueAmount = $("#cheQueAmount").val();
	
	if(bmChqDDNo == "" || bmChqDDNo== undefined ){
		errorList.push("New Cheque Number Cant be Empty");
	}
	if(chequeDate == "" || chequeDate== undefined ){
		errorList.push("New Cheque Date Cant be Empty");
	}
	if(newMicrCode == "" || newMicrCode== undefined ){
		errorList.push("New Micr Code Cant be Empty");
	}
	if(cheQueAmount == "" || cheQueAmount== undefined ){
		errorList.push("Cheque Amount Cant be Empty");
	}
	return errorList;
}

 
function updateChequeData(element){

	var errorList = [];
	
	errorList = validateFields(errorList);
	errorList = updateFieldValidation(errorList);
	if(errorList.length==0){
var saveData =  saveOrUpdateForm(element,"Bill Payment done successfully!", 'CMDCorrection.html', 'saveform');
	}else{
		displayErrorsOnPage(errorList);	
	}
}


function getReceiptData(obj){
	
	var errorList = [];
	wardZone = $("#wardZone").val();
	rcptNumber = $("#rcptNumber").val();
	
	if(wardZone==""||wardZone==undefined||wardZone==0){
		errorList.push("Please Select The Ward");
	}
	if(rcptNumber==""||rcptNumber==undefined||rcptNumber==null){
		errorList.push("please Enter The Receipt Number");
	}
	if(errorList.length>0){
		displayErrorsOnPage(errorList);	
	}else{
		var formName	=	findClosestElementId(obj,'form');
		
		var theForm	=	'#'+formName;
		
		var url		=	'PaymentModeCorrection.html?searchReceiptData';
			
		$(theForm).attr('action',url);
		
		$(theForm).submit();	
	}
	
}


function saveModeData(element){
	 var errorList = [];
	 $("#validationerrordiv").empty();
	 
	 errorList = validationForCollectionType(errorList);
	 errorList = collectionModeValidation(errorList);
	 if(errorList.length==0){
	var saveData =  saveOrUpdateForm(element,"Bill Payment done successfully!", 'PaymentModeCorrection.html', 'saveModifiedData');
	 }else{
		 displayErrorsOnPage(errorList);	
	 }
}

function collectionModeValidation(errorList) {
	
	$(".billDetails").each(function(i) {
		errorList = validatePayModeDetails(errorList, i);
	});
	 
	return errorList;
}

