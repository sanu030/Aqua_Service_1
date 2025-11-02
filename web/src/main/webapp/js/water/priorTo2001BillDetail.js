 
$(document).ready(function(e){
$('.lessthancurrdate').datepicker({
		dateFormat: 'dd/mm/yy',	
		changeMonth: true,
		changeYear: true,
		maxDate: '-0d',
		yearRange: "-100:-0",
	});

if($("#hideFlag").val()=='Y'){
	$("#oldCcnNumber").prop("readOnly",true).val();
}

$("#billTable").on('click','.academicAddRow',function(e){
	 
		$('#errorDivId').hide();
		//var errorList = [];
		
		/*$("#billType"+i).val('');
		$("#billYear"+i).val('');
		$("#billMonth"+i).val('');
		$("#waterCharges"+i).val('');
		$("#sewerageCharges"+i).val('');
		$("#meterRent"+i).val('');
		$("#additionalCharge"+i).val('');
		*/
		
		var row=e;
 		var val=(row + 1);
	     /*$('.billDetails').each(function(i) {
			errorList = validateAcademicDetails(errorList,i);
	     });
		  
	     if(errorList.length > 0){ 
	    	 displayErrorsOnPage(errorList);
	    	 return false;
	 	 }*/
		
		var content = $(this).closest('tr').clone();
		$(this).closest("tr").after(content);
		var clickedIndex = $(this).parent().parent().index() - 1;	
		 
		content.find("input:text").val("");

	 
		$(content).find("select:eq(0)").attr("id", "billType"+(clickedIndex + 1));
		$(content).find("input:text:eq(0)").attr("id", "billYear"+(clickedIndex + 1));
		$(content).find("select:eq(1)").attr("id", "billMonth"+(clickedIndex + 1));
		$(content).find("input:text:eq(1)").attr("id", "waterCharges"+(clickedIndex + 1));
		$(content).find("input:text:eq(2)").attr("id", "sewerageCharges"+(clickedIndex + 1));
		$(content).find("input:text:eq(3)").attr("id", "meterRent"+(clickedIndex + 1));
		$(content).find("input:text:eq(4)").attr("id", "additionalCharge"+(clickedIndex + 1));
		$(content).find("input:text:eq(5)").attr("id", "totalAmount"+(clickedIndex + 1));
		$(content).find("input:text:eq(6)").attr("id", "demandRegister"+(clickedIndex + 1));
		
		content.find('.academicAddRow').attr("id", "billAddButton"+ (clickedIndex + 1));
	 	content.find('.academicDeleteRow').attr("id", "billDelButton"+ (clickedIndex + 1));
	 	
		content.find("select:eq(0)").attr("name","billList[" + (clickedIndex + 1)+ "].billType");
		content.find("input:text:eq(0)").attr("name","billList[" + (clickedIndex + 1)+ "].billYear");
		content.find("select:eq(1)").attr("name","billList[" + (clickedIndex + 1)+ "].billMonth");
		content.find("input:text:eq(1)").attr("name","billList[" + (clickedIndex + 1)+ "].waterCharges");
		content.find("input:text:eq(2)").attr("name","billList[" + (clickedIndex + 1)+ "].sewerageCharges");
		content.find("input:text:eq(3)").attr("name","billList[" + (clickedIndex + 1)+ "].meterRent");
		content.find("input:text:eq(4)").attr("name","billList[" + (clickedIndex + 1)+ "].additionalCharge");
		content.find("input:text:eq(5)").attr("name","billList[" + (clickedIndex + 1)+ "].totalAmount");
		content.find("input:text:eq(6)").attr("name","billList[" + (clickedIndex + 1)+ "].demandRegister");
		reOrderTableIdSequenceBill();
});


$("#billTable").on('click','.academicDeleteRow',function(){
	
	if($("#billTable tr").length != 2){
			 $(this).parent().parent().remove();
			 reOrderTableIdSequenceBill();
	}else{
			alert("You can not delete first row");
	}
	 watertotalAmount();
	 sewragetotalAmount();
	 totMetAmount();
	 totForOsAmount();
	reOrderTableIdSequence();
});
});
 
function removeRow(index){
	$("#billDetails"+index).remove();
	var data = {"index" : index};
	var URL = 'PriorTo2001BillDetail.html?deletedBillRow';
	var returnData = __doAjaxRequest(URL, 'POST', data, false);
	
}

function viewConnectionDetails(obj) {
	
	 var errorList = [];
		errorList = validateCcnNUm(errorList);
	
	if(errorList.length>0 ){
		displayErrorsOnPage(errorList);
	}else{
		var formName = findClosestElementId(obj, 'form');

		var theForm = '#' + formName;

		var url = 'PriorTo2001BillDetail.html?getCcnData';
		$(theForm).attr('action', url);
		$(theForm).submit();
		
	}
	
}


function reOrderTableIdSequenceBill() {

	$('.billDetails').each(
			function(i) {

				// for generating dynamic Id
				 
				$(this).find("select:eq(0)").attr("id", "billType" + i);
				$(this).find("input:text:eq(0)").attr("id", "billYear" + i);
				$(this).find("select:eq(1)").attr("id", "billMonth" + i);
				$(this).find("input:text:eq(1)").attr("id", "waterCharges" + i);
				$(this).find("input:text:eq(2)").attr("id", "sewerageCharges" + i);
				$(this).find("input:text:eq(3)").attr("id", "meterRent" + i);
				$(this).find("input:text:eq(4)").attr("id", "additionalCharge" + i);
				$(this).find("input:text:eq(5)").attr("id", "totalAmount" + i);
				$(this).find("input:text:eq(6)").attr("id", "demandRegister" + i);
				
				$(this).find("input:text:eq(1)").attr("onchange", "totalWaterBill("+(i)+")");
				$(this).find("input:text:eq(2)").attr("onchange", "totalSewerage("+(i)+")");
				$(this).find("input:text:eq(3)").attr("onchange", "totalMeter("+(i)+")");
				$(this).find("input:text:eq(4)").attr("onchange", "totalAdtionalchrgs("+(i)+")");
				$(this).find("input:text:eq(5)").attr("onchange", "totalAmount("+(i)+")");

				$(this).parents('tr').find('.academicDeleteRow').attr("id", "billDelButton" + i);
						
				$(this).parents('tr').find('.academicAddRow').attr("id", "billAddButton" + i);

				//$("#academicSrNoId" + i).text(i + 1);

				// for generating dynamic path
				$(this).find("select:eq(0)").attr("name","billList[" + i + "].billType");
				$(this).find("input:text:eq(0)").attr("name","billList[" + i + "].billYear");
				$(this).find("select:eq(1)").attr("name","billList[" + i + "].billMonth");
				$(this).find("input:text:eq(1)").attr("name","billList[" + i + "].waterCharges");
				$(this).find("input:text:eq(2)").attr("name", "billList[" + i + "].sewerageCharges");
				$(this).find("input:text:eq(3)").attr("name","billList[" + i + "].meterRent");
				$(this).find("input:text:eq(4)").attr("name","billList[" + i + "].additionalCharge");		
				$(this).find("input:text:eq(5)").attr("name","billList[" + i + "].totalAmount");
				$(this).find("input:text:eq(6)").attr("name","billList[" + i + "].demandRegister");
				 
				
			});
	 
	addValidationsJquery();
}

 

function watertotalAmount(){
	var finalTotal=0;
		var data=$(".watertotalAmount");
		for(var i = 0; i < data.length; i++){
			finalTotal=+finalTotal + +$(data[i]).val();
		}
	$("#totalWaterCharge").val(finalTotal);
}

function sewragetotalAmount(){
	var finalTotal=0;
		var data=$(".sewragetotalAmount");
		for(var i = 0; i < data.length; i++){
			finalTotal=+finalTotal + +$(data[i]).val();
		}
	$("#totalSewrageCharge").val(finalTotal);
}

function totMetAmount(){
	var finalTotal=0;
		var data=$(".totMetAmount");
		for(var i = 0; i < data.length; i++){
			finalTotal=+finalTotal + +$(data[i]).val();
		}
	$("#totalMeterRent").val(finalTotal);
	 
}

/*function totAddAmount(){
	var finalTotal=0;
		var data=$(".totAddAmount");
		for(var i = 0; i < data.length; i++){
			finalTotal=+finalTotal + +$(data[i]).val();
		}
	$("#totalAdditionalCharge").val(finalTotal);
}*/

function totForOsAmount(){
	var finalTotal=0;
		var data=$(".totForOsAmount");
		for(var i = 0; i < data.length; i++){
			finalTotal=+finalTotal + +$(data[i]).val();
		}
	$("#totalOutstandingAmount").val(finalTotal);
}

 

function totalWaterBill(i){
	
	var total=0;
	//var waterCharge1 = $("#waterCharges"+i-1).val();

	var waterCharge = $("#waterCharges"+i).val();
	total=+total + +waterCharge;
	watertotalAmount();
	totalAdtionalchrgs(i);
}
function totalSewerage(i){
	var errorList=[];
	var total=0;
	var sewerageCharges = $("#sewerageCharges"+i).val();
	total=+total + +sewerageCharges;
	//$("#totalSewrageCharge").val(total);
	sewrageValidation(errorList,i);
	sewragetotalAmount();
	totalAdtionalchrgs(i)
}

function totalMeter(i){
	var total=0;
	var meterRent = $("#meterRent"+i).val();
	total=+total + +meterRent;
	totMetAmount();
	//$("#totalMeterRent").val(total);
	totalAdtionalchrgs(i);
}
function totalAdtionalchrgs(i){
	var total=0;
	//var additionalCharge = $("#additionalCharge"+i).val();
	//total=+total + +additionalCharge;
	//$("#totalAdditionalCharge").val(total);
//	totAddAmount();
	var waterCharge = $("#waterCharges"+i).val();
	var sewerageCharges = $("#sewerageCharges"+i).val();
	var meterRent = $("#meterRent"+i).val();
	var totalAmount = +waterCharge + +sewerageCharges + +meterRent;
	$("#totalAmount"+i).val(totalAmount);
	totalOsAmount(i);
}
function totalOsAmount(i){
	var total=0;
	var totalAmount = $("#totalAmount"+i).val();
	totForOsAmount();
//	total= +total + +totalAmount;
	//$("#totalOutstandingAmount").val(total);
}
function validateCcnNUm(errorList) {
	
	var ccnNum = $("#oldCcnNumber").val();
	
	if(ccnNum == "" || ccnNum== undefined ){
		errorList.push("Ccn number Should not be empty");
	}else if(ccnNum.length<10){
		errorList.push("Ccn number Should be 10 digits");
	}
	return errorList;
}

function validateApplicantInfo(errorList) {
	var auditNum = $("#auditnumber").val();
	var auditDate = $("#mrdDate").val();
	var oldbinderno = $("#oldbinderno").val();
	var oldfoliono = $("#oldfoliono").val();
	
	if(auditNum == "" || auditNum == undefined ){
		errorList.push(getLocalMessage('water.validation.auditNum'));
	}
	if(auditDate == "" || auditDate == undefined ){
		errorList.push(getLocalMessage('water.validation.auditDate'));
	}
	if(oldbinderno != "" && oldbinderno != undefined && oldbinderno.length<3 ){
		errorList.push("Old Binder Number Should be 3 Digits");
	}
	if(oldfoliono != "" && oldfoliono != undefined && oldfoliono.length<3 ){
		errorList.push("Old Binder Number Should be 3 Digits");
	}
	return errorList;
}

function validatebillDetails(errorList, i) {
	var billType = $.trim($("#billType" + i).val());
	var billYear = $.trim($("#billYear" + i).val());
	var billMonth = $.trim($("#billMonth" + i).val());
	
	if(billType == "" || billType == undefined || billType ==0 ){
		errorList.push(getLocalMessage('water.validation.billType'));
	}
	if(billYear == 0 || billYear == undefined ){
		errorList.push(getLocalMessage('water.validation.billYear'));
	}
	if(billYear.length < 4 || billYear>2001 || billYear<1934){
		errorList.push(getLocalMessage('water.validation.validYear'));
	}
	if(billMonth==0 || billMonth == undefined || billMonth=="" ){
		errorList.push(getLocalMessage('water.validation.validMonth'));
	}
	return errorList;
}
function billValidation(errorList) {
	$(".billDetails").each(function(i) {
		errorList = validatebillDetails(errorList, i);
		errorList = sewrageValidation(errorList,i);
		
	});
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

// Defect #8723
// sewrage charges should not be more than 60% of water charges
function sewrageValidation(errorList,i){
	
	var sewerageCharges = $("#sewerageCharges"+i).val();
	var waterCharges = $("#waterCharges"+i).val();
	var sixtyPercentWaterCharge = Math.round(waterCharges*0.6);
	if(waterCharges!=0){
	if(sewerageCharges>sixtyPercentWaterCharge){
		$("#errorDivId").html("Sewrage charger should not be greater than 60% of water charges")
		.show()
		errorList.push("Sewrage charger should not be greater than 60% of water charges");
		
	}
	}
	return errorList;
}
 

function saveBillData(element) {
	$("#errorDivId").empty();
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
		errorList = billValidation(errorList); 
		errorList = validateCcnNUm(errorList)
	 if (errorList.length == 0) {	
		var theForm = '#PriorTo2001Bill';
	var request = __serializeForm(theForm);
	var url = 'PriorTo2001BillDetail.html?saveform';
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
	totalAdtionalchrgs(i)	
} 

function showConfirmBox(){
	var	errMsgDiv		=	'.msg-dialog-box';
	var message='';
	var cls = 'Proceed';
	
	message	+='<h4 class=\"text-center text-blue-2 padding-10\">Bill Entry Is Saved Sucessfully</h4>';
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
	
	var url = 'PriorTo2001BillDetail.html';
	  $.fancybox.close();
	  window.location.href =  url;
}

function closeWindow(){
	
		$('.child-popup-dialog').hide();
		disposeModalBox();
		$.fancybox.close();
	
}


