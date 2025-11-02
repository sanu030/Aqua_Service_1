
$(document).ready(function(e){
	
	$('.lessthancurrdate').datepicker({
		dateFormat: 'dd/mm/yy',	
		changeMonth: true,
		changeYear: true,
		maxDate: '-0d',
		yearRange: "-100:-0",
	}); 

$("#billTable").on('click','.academicAddRow',function(e){
	 
	
		//$('#errorDivId').hide();
		 var errorList = [];
		
	/*	var row=e;
 		var val=(row + 1);*/
	     $('.billDetails').each(function(i) {
			errorList = validatePayModeDetails(errorList,i);
	     });
		  
	     if(errorList.length > 0){ 
	    	 displayErrorsOnPage(errorList);
	    	 return false;
	 	 }
	     $(".lessthancurrdate").datepicker("destroy").removeAttr('id');
	       
			
		var content = $(this).closest('tr').clone();
		$(this).closest("tr").after(content);
		var clickedIndex = $(this).parent().parent().index() - 1;
		var currIndex = $(this).parent().parent().index();
		 
		
		
		
		//content.find("input:text").val("");
	 
		$(content).find("td:eq(0)").attr("id", "academicSrNoId"+(clickedIndex + 1));
		$(content).find("select:eq(0)").attr("id", "payModeIn"+(clickedIndex + 1));
		$(content).find("input:text:eq(0)").attr("id", "bmChqDDDate"+(clickedIndex + 1));
		$(content).find("input:text:eq(1)").attr("id", "chqueNoId"+(clickedIndex + 1));
		$(content).find("input:text:eq(2)").attr("id", "micrNoId"+(clickedIndex + 1));
		$(content).find("input:text:eq(3)").attr("id", "accNo"+(clickedIndex + 1));
		$(content).find("input:text:eq(4)").attr("id", "amount"+(clickedIndex + 1));
		
		content.find('.academicAddRow').attr("id", "billAddButton"+ (clickedIndex + 1));
	 	content.find('.deleteMode').attr("id", "billDelButton"+ (clickedIndex + 1));
	 //	$("#academicSrNoId" + clickedIndex).text(clickedIndex + 1);
		content.find("select:eq(0)").attr("name","offlineDTO.multiModeList[" + (clickedIndex + 1)+ "].payModeIn");
		content.find("input:text:eq(0)").attr("name","offlineDTO.multiModeList[" + (clickedIndex + 1)+ "].bmChqDDDate");
		content.find("input:text:eq(1)").attr("name","offlineDTO.multiModeList[" + (clickedIndex + 1)+ "].bmChqDDNo");
		content.find("input:text:eq(2)").attr("name","offlineDTO.multiModeList[" + (clickedIndex + 1)+ "].micrCode");
		content.find("input:text:eq(3)").attr("name","offlineDTO.multiModeList[" + (clickedIndex + 1)+ "].bmBankAccountId");
		content.find("input:text:eq(4)").attr("name","offlineDTO.multiModeList[" + (clickedIndex + 1)+ "].amount");
	
		reOrderTableIdSequenceBill();
		datepickerFun();
		    $('#chqueNoId'+currIndex).val('');
			$('#bmChqDDDate'+currIndex).val('');
			$('#micrNoId'+currIndex).val('');
			$('#accNo'+currIndex).val('');
			$('#amount'+currIndex).val('');
		
		disableFieldsOnCashSelection(currIndex);
		/* $(".lessthancurrdate").datepicker("destroy").removeAttr('id');*/
		/* 
		$(".lessthancurrdate").datepicker({
	 		dateFormat: 'dd/mm/yy', 
			changeMonth: true,
			changeYear: true,
			maxDate: '-0d',
			yearRange: "-100:-0"
		});*/
});


$("#billTable").on('click','.deleteMode',function(){
	
	if($("#billTable tr").length != 2){
			 $(this).parent().parent().remove();
			 reOrderTableIdSequenceBill();
	}else{
			alert("You can not delete first row");
	}
	totalMultiModeAmount(); 
});

reOrderTableIdSequenceBill();
 
});
 
 
function reOrderTableIdSequenceBill() {

	$('.billDetails').each(
			function(i) {

				// for generating dynamic Id
				 
				$(this).find("select:eq(0)").attr("id", "payModeIn" + i);
				$(this).find("input:text:eq(0)").attr("id", "bmChqDDDate" + i);
				$(this).find("input:text:eq(1)").attr("id", "chqueNoId" + i);
				$(this).find("input:text:eq(2)").attr("id", "micrNoId" + i);
				$(this).find("input:text:eq(3)").attr("id", "accNo" + i);
				$(this).find("input:text:eq(4)").attr("id", "amount" + i);
				 
				$(this).find("select:eq(0)").attr("onchange", "disableFieldsOnCashSelection("+(i)+")");
				 
				$(this).parents('tr').find('.deleteMode').attr("id", "billDelButton" + i);
						
				$(this).parents('tr').find('.academicAddRow').attr("id", "billAddButton" + i);
						

				// $("#academicSrNoId" + i).text(i + 1);

				// for generating dynamic path
				$(this).find("select:eq(0)").attr("name","offlineDTO.multiModeList[" + i + "].payModeIn");
				$(this).find("input:text:eq(0)").attr("name","offlineDTO.multiModeList[" + i + "].bmChqDDDate");
				$(this).find("input:text:eq(1)").attr("name","offlineDTO.multiModeList[" + i + "].bmChqDDNo");
				$(this).find("input:text:eq(2)").attr("name","offlineDTO.multiModeList[" + i + "].micrCode");
				$(this).find("input:text:eq(3)").attr("name", "offlineDTO.multiModeList[" + i + "].bmBankAccountId");
				$(this).find("input:text:eq(4)").attr("name","offlineDTO.multiModeList[" + i + "].amount");
			 
			});
	 
	addValidationsJquery();
}

function disableFieldsOnCashSelection(i){
	
	var selectedValue = $('#payModeIn'+i).find(":selected").attr('code');
	if (selectedValue == 'C') {
		$('#chqueNoId'+i).val('');
		$('#bmChqDDDate'+i).val('');
		$('#micrNoId'+i).val('');
		$('#accNo'+i).val('');
		
		$('#chqueNoId'+i).attr("disabled", true);
		$('#bmChqDDDate'+i).attr("disabled", true);
		$('#micrNoId'+i).attr("disabled", true);
		$('#accNo'+i).attr("disabled", true);
		
	}else{
		$('#chqueNoId'+i).attr("disabled", false);
		$('#bmChqDDDate'+i).attr("readonly", true);
		$('#micrNoId'+i).attr("disabled", false);
		$('#accNo'+i).attr("disabled", false);
		$('#bmChqDDDate'+i).attr("disabled", false);
	}
}

function validatePayModeDetails(errorList,i){
	var selectedValue = $('#payModeIn'+i).find(":selected").attr('code');
	
	var payMode = $('#payModeIn'+i).val();
	var checkDate = $('#bmChqDDDate'+i).val();
	var chequeNo = $('#chqueNoId'+i).val();
	var micrNoId = $('#micrNoId'+i).val();
	var amount = $('#amount'+i).val();
	var currDate = new Date();
	var dateBefore3Month = currDate.setMonth(currDate.getMonth() - 3);
	
	if(selectedValue != undefined && selectedValue!="" && selectedValue=='C'){
		if(amount==undefined || amount==""){
			errorList
			.push(getLocalMessage("water.billAmountForPayMod"));
		}
	}else{
		if(payMode==undefined||payMode==""||payMode==0){
			errorList
			.push(getLocalMessage("Water.validation.modeOfPayment"));
		}
		if(checkDate==undefined||checkDate==""){
			errorList
			.push(getLocalMessage("water.billselectChqdateValid"));
		} else if (getDate(checkDate) > new Date() || getDate(checkDate) < dateBefore3Month) {
			errorList.push(getLocalMessage("water.billCompareChqDate"));
		}
		if(chequeNo==undefined||chequeNo==""){
			errorList
			.push(getLocalMessage("water.billselectChqNumValid"));
		}else if(chequeNo.length<6){
			errorList
			.push(getLocalMessage("water.billChqNumLengthValid"));
		}
		if(micrNoId==undefined||micrNoId==""){
			errorList
			.push(getLocalMessage("water.billMicrValid"));
		}else if(micrNoId.length<9){
			errorList
			.push(getLocalMessage("Micr Number Should contain 9 Digits"));
		}
		if(amount==undefined||amount==""){
			errorList
			.push(getLocalMessage("water.billAmountForPayMod"));
		}
	}
	return errorList;
	
}

function  datepickerFun(){
	$('.lessthancurrdate').datepicker({
		dateFormat: 'dd/mm/yy',	
		changeMonth: true,
		changeYear: true,
		maxDate: '-0d',
		yearRange: "-100:-0",
	}); 
}


function showDiv(obj) {
	
	var x = document.getElementById("billTable");
	var selectPayValue = obj.value;
	  if (selectPayValue === "P") {
	    x.style.display = "block";
	  } else {
	    x.style.display = "none";
	  }
}


function totalMultiModeAmount(){
	var finalTotal=0;
		var data=$(".totAddMultiAmount");
		for(var i = 0; i < data.length; i++){
			finalTotal=+finalTotal + +$(data[i]).val();
		}
	$("#multiAmount").val(finalTotal);
}


function validationForCollectionType(errorList){
	
	var payAtCounter =  $("#payAtCounter").is(":checked");
	var payByPos =  $("#payByPos").is(":checked");  
	
	if(!payAtCounter && !payByPos ){
		errorList
		.push(getLocalMessage("water.billColType"));
	}
	return errorList;
}

function getDate(date) {
	var parts = date.split("/");
	return new Date(parts[2], parts[1] - 1, parts[0]);
}