$(document).ready(function() {
	$(".datepicker").datepicker({
 		dateFormat: 'dd/mm/yy', 
		changeMonth: true,
		changeYear: true,
		maxDate: '-0d',
		yearRange: "-100:-0"
	});
	setTotalAmountToPAy();
	checkSurcharge();
	
});

function checkSurcharge(){
	var billDate = $("#billDate").val();
	var surchargeDate = $("#surchargeDate").val();
	if (!(billDate == '' || billDate == undefined) && !(surchargeDate == '' || surchargeDate == undefined)) {
		if (process(billDate) < process(surchargeDate)) {
			$(".surchargeClass").prop("readOnly", "readOnly");
		}
	}
}
function process(date) {	
	var parts = date.split("/");
	return new Date(parts[2], parts[1] - 1, parts[0]);
}

function fetchBillDetails(){
	
	var requestData = {
			"billNo":$("#billNoEnter").val()
	};
  	var URL = 'WaterBillAmendment.html?fetchBillData';
  	var	 ajaxResponse =__doAjaxRequest(URL,'POST',requestData, false);
  	$(".content-page").html(ajaxResponse);
  	checkSurcharge();
}

function fetchBillDetailsByDisputeId(){
	
	var requestData = {
			"disputeNo":$("#disputeNo").val(),
	};
  	var URL = 'WaterBillAmendment.html?fetchBillDataByDisputeNo';
  	var	 ajaxResponse =__doAjaxRequest(URL,'POST',requestData, false);
  	$(".content-page").html(ajaxResponse);
  	checkSurcharge();
  	
  	var errorList = [];
  	if ((typeof $("#formError").val() !== 'undefined') && $("#formError").val()!="") {
  			errorList.push($("#formError").val());
  			$("#errorDiv").show();
  			displayErrorsOnPage(errorList);
  		} 
}

function fetchWaterCharges(csidn){
	
	var requestData = {
			"consumption":$("#consumption"+csidn).val(),
			"csIdn":csidn,
			"meterStatus":$("#meterStatus"+csidn).val(), //CCN id append to get the distinct id added as part of Defect 84487
			"gapCode":$("#gapCode"+csidn).val()  //Meter Status & GapCode Added as part of Defect 76343
	};
 	var URL = 'WaterBillAmendment.html?calculateBillCharges';
  	var	 ajaxResponse =__doAjaxRequest(URL,'POST',requestData, false,'json');
  	$.each( ajaxResponse, function( key, value ) {
  		$.each( value, function( key1, value1 ) {
  		if(key1==='WC'){
  			$("#waterCharges"+key).val(value1);
  		}
  		if(key1==='SC'){
  			$("#sewerageCharges"+key).val(value1);
  		}
  		if(key1==='CSMP'){
  			$("#consumption"+key).val(value1);
  		}
  		if(key1==='BILLCSMP'){
  			$("#billedconsumption"+key).val(value1);
  		}
  		if(key1==='MON'){
  			$("#surcharge"+key).val(value1);
  		}
  		//Defect. #142132
  		$("#additionalCharge"+key).val(0.0);
  		$("#meterRent"+key).val(0.0);
  		});
  		setTotalAmountToPAy(key);
  	});
  	
}

function generateDrOrCr() {
	var errorList = [];
	errorList = doFamilySelectionValidation(errorList);
	errorList = validateCRDR(errorList);
	if (errorList.length > 0) {
		$("#errorDiv").show();
		errorList = [...new Set(errorList)];
		displayErrorsOnPage(errorList);
	} else {

		errorList = validateConsumptionData(errorList);
		if (errorList.length == 0) {
			generateDRCRAfterConfirm(amendmentSearchFlag);
		} else {
			saveAlertDRCR(errorList, amendmentSearchFlag);
		}
	}
}


function doFamilySelectionValidation(errorList){
	let myMap = new Map();
	const regex = /^M[A-Z]$/;
	$("input[id^='select']").each(function(i) {
		var ccnId = this.id.replace(/\D/g, "");
		
		var billingRule =$("#billingRule" + ccnId).val();
		var ccnStatus = $("#ccnStatus" + ccnId).val();
		var parentId = $("#parentId" + ccnId).val();		
		
	    if ($(this).prop('checked')) {
	       $("#select" + ccnId).val('Y');
		   myMap.set(ccnStatus,'Y'+','+billingRule+','+ccnId +','+parentId );
	    } else {
	       $("#select" + ccnId).val('N'); 
		   myMap.set(ccnStatus,'N'+','+billingRule+','+ccnId+','+parentId);
	    }	
	});


		myMap.forEach((value, key) => {
	    let data = value.split(','); // 0-flag , 1- billing rule , 2 -ccnId , 3 - parentId
		let ccnStatus = key.replace(/[0-9]/g, '').length>3?key.replace(/[0-9]/g, '').substring(0,2):key.replace(/[0-9]/g, '');
		
	    if(ccnStatus == "SB" && value.startsWith("Y")){
		
			myMap.forEach((value, key) => {
				if(data[3] == value.split(',')[2] && !value.startsWith("Y")){
					 errorList.push("please select "+key);
				}else if(regex.test(ccnStatus) && value.includes("Telescopic")&& !value.startsWith("Y")){
					errorList.push("please select "+key);
				}
			});
		}
		
		   if(ccnStatus == "CP" && value.startsWith("Y")){
			myMap.forEach((value, key) => {
				if(data[3] == value.split(',')[2] && !value.startsWith("Y")){
					 errorList.push("please select "+key);
				}else if(regex.test(ccnStatus) && value.includes("Telescopic")&& !value.startsWith("Y")){
					errorList.push("please select "+key);
				}
			});
		}
		
		 if(regex.test(ccnStatus) && value.includes("Telescopic")&& value.startsWith("Y")){
			myMap.forEach((value, key) => {
				if(regex.test(ccnStatus) && data[3] == value.split(',')[2] && value.includes("Telescopic")&& !value.startsWith("Y")){ // 
					errorList.push("please select "+key);
				}else if(regex.test(ccnStatus) && data[2] == value.split(',')[3] && value.includes("Telescopic")&& !value.startsWith("Y")){
					errorList.push("please select "+key);
				}
			});
		}
		
		
		});
		
		
	return errorList;
}

function generateDrOrCrInDispute() {
	var errorList = [];
	$('.consumptionData').each(function(i) {
		var meterId = $("#meterId" + i).val()
		errorList = validateCRDR(errorList, meterId);
	});
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		validateConsumptionData(errorList);
		if (errorList.length == 0) {
			generateDRCRAfterConfirmInDispute(amendmentSearchFlag);
		} else {
			saveAlertDRCRInDispute(errorList, amendmentSearchFlag);
		}
	}
}


function ValidatePositiveNegativeEffect(meterId) {
	var errorList = [];	
	errorList = validateCRDR(errorList, meterId);
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	}else{
		$("#errorDiv").hide();
	}
}

function validateCRDR(errorList,i) {

/*	$('.consumptionData').each(function(i) {*/
		var consumption = $("#consumption" + i).val();
		if (consumption != undefined && consumption != null && consumption != '') {
		var meterRent = $("#meterRent" + i).val();
		var additinalCharge = $("#additionalCharge" + i).val();
		var waterCharges = $("#waterCharges" + i).val();
		var sewerageCharges = $("#sewerageCharges" + i).val();
		var surcharge = $("#surcharge" + i).val();

		var oldwaterCharges = $("#oldwaterCharges" + i).val();
		var oldsewerageCharges = $("#oldsewerageCharges" + i).val();
		var oldmeterRent = $("#oldmeterRent" + i).val();
		var oldadditionalCharge = $("#oldadditionalCharge" + i).val();
		var oldsurcharge = $("#oldsurcharge" + i).val();

		var flag = "";
		if ((meterRent !== undefined && meterRent != '') && (oldmeterRent !== undefined && oldmeterRent != '')) {
			flag = checkFlag(meterRent, oldmeterRent);
		}
		if ((waterCharges !== undefined && waterCharges != '') && (oldwaterCharges !== undefined && oldwaterCharges != '')) {
			if (flag == "")
				flag = checkFlag(waterCharges, oldwaterCharges);
			else if (checkFlag(waterCharges, oldwaterCharges)!="" &&  flag != checkFlag(waterCharges, oldwaterCharges)) {
				errorList.push("Both DR - CR effect is not applicable for same bill");
				return errorList;
			}

		}
		if ((sewerageCharges !== undefined && sewerageCharges != '') && (oldsewerageCharges !== undefined && oldsewerageCharges != '')) {
			if (flag == "")
				flag = checkFlag(sewerageCharges, oldsewerageCharges);
			else if (checkFlag(sewerageCharges, oldsewerageCharges)!="" &&  flag != checkFlag(sewerageCharges, oldsewerageCharges)) {
				errorList.push("Both DR - CR effect is not applicable for same bill");
				return errorList;
			}

		}
		if ((additinalCharge !== undefined && additinalCharge != '') && (oldadditionalCharge !== undefined && oldadditionalCharge != '')) {
			if (flag == "")
				flag = checkFlag(additinalCharge, oldadditionalCharge);
			else if (checkFlag(additinalCharge, oldadditionalCharge)!="" && flag != checkFlag(additinalCharge, oldadditionalCharge)) {
				errorList.push("Both DR - CR effect is not applicable for same bill");
				return errorList;
			}
		}
		if ((surcharge !== undefined && surcharge != '') && (oldsurcharge !== undefined && oldsurcharge != '')) {
			if (flag == "")
				flag = checkFlag(surcharge, oldsurcharge);
			else if (checkFlag(surcharge, oldsurcharge)!="" && flag != checkFlag(surcharge, oldsurcharge)) {
				errorList.push("Both DR - CR effect is not applicable for same bill");
				return errorList;
			}
		}
	}

	/* }); */
	return errorList;

}

function checkFlag(charge , oldCharge){
	if(parseFloat(charge)>parseFloat(oldCharge))
		return "POSITIVE";
	else if (parseFloat(charge)<parseFloat(oldCharge))
		return "NEGATIVE";
	else
		return "";
}

function validateConsumptionData(errorList){
$('.consumptionData').each(function(i) {
	var consumption=$(".consumptionCrDr"+i).val();
	if(consumption!=undefined && consumption!=null && consumption!='' ){
		var meterRent=$(".drdcrvalidMR"+i).val();
		var additinalCharge=$(".drdcrvalidAC"+i).val();
		var surcharge=$(".drdcrvalidSur"+i).val();
		var billDate = $("#billDate").val();
		var surchargeDate = $("#surchargeDate").val();
		
		if((meterRent==undefined || meterRent==null || meterRent=='') &&
				(additinalCharge==undefined || additinalCharge==null || additinalCharge=='')){
			errorList.push("Meter Rent and Additional Charge are not eneterd for:"+ $(".billNoDRcr"+i).text()); 
		}else if((meterRent==undefined || meterRent==null || meterRent=='')){
			errorList.push("Meter Rent not eneterd for:"+ $(".billNoDRcr"+i).text()); 
		}else if((additinalCharge==undefined || additinalCharge==null || additinalCharge=='')){
			errorList.push("Additional Charge not eneterd for:"+ $(".billNoDRcr"+i).text()); 
		}else if(!(billDate == '' || billDate == undefined) && !(surchargeDate == '' || surchargeDate == undefined)) {			
			if((process(billDate) > process(surchargeDate)) && (surcharge==undefined || surcharge==null || surcharge=='')){		
			errorList.push("surcharge not eneterd for:"+ $(".billNoDRcr"+i).text()); 
		}
		}
	}

	});
return errorList;
}
function saveAlertDRCR(errorMsg){
	 var	errMsgDiv		=	'.msg-dialog-box';
		var message='';
		var cls = 'Yes';
		var cls1 = 'No';
		$.each( errorMsg, function( key, value ) {
			message	+='<p class=\"text-center text-blue-2\">'+value+'</p>';
		});
		message	+='<h4 class=\"text-center text-blue-2 padding-10\">Do you want to continue ?</h4>';
		 message	+='<div class=\'text-center padding-bottom-10\'>'+	
		'<input type=\'button\' value=\''+cls+'\'  id=\'btnNo\' class=\'btn btn-blue-2 \'    '+ 
		' onclick="generateDRCRAfterConfirm()"/>'+
		' <input type=\'button\' value=\''+cls1+'\'  id=\'btnNo\' class=\'btn btn-blue-2 \'    '+ 
		' onclick="closeWindow()"/>'+ 
		'</div>';

		$(errMsgDiv).addClass('ok-msg').removeClass('warn-msg'); 
		$(errMsgDiv).html(message);
		$(errMsgDiv).show();
		$('#btnNo').focus();
		showModalBoxWithoutClose(errMsgDiv);
}

function saveAlertDRCRInDispute(errorMsg){
	 var	errMsgDiv		=	'.msg-dialog-box';
		var message='';
		var cls = 'Yes';
		var cls1 = 'No';
		$.each( errorMsg, function( key, value ) {
			message	+='<p class=\"text-center text-blue-2\">'+value+'</p>';
		});
		message	+='<h4 class=\"text-center text-blue-2 padding-10\">Do you want to continue ?</h4>';
		 message	+='<div class=\'text-center padding-bottom-10\'>'+	
		'<input type=\'button\' value=\''+cls+'\'  id=\'btnNo\' class=\'btn btn-blue-2 \'    '+ 
		' onclick="generateDRCRAfterConfirmInDispute()"/>'+
		' <input type=\'button\' value=\''+cls1+'\'  id=\'btnNo\' class=\'btn btn-blue-2 \'    '+ 
		' onclick="closeWindow()"/>'+ 
		'</div>';

		$(errMsgDiv).addClass('ok-msg').removeClass('warn-msg'); 
		$(errMsgDiv).html(message);
		$(errMsgDiv).show();
		$('#btnNo').focus();
		showModalBoxWithoutClose(errMsgDiv);
}

function closeWindow(){
		$('.child-popup-dialog').hide();
		disposeModalBox();
		$.fancybox.close();
	
}

function generateDRCRAfterConfirm(amendmentSearchFlag){
	
	closeWindow();
	$("input[id^='select']").each(function(i) {
		var ccnId = this.id.replace(/\D/g, "");
	 if ($(this).prop('checked')) {
	       $("#select" + ccnId).prop('checked', true).val('Y');
	    } else {
	       $("#select" + ccnId).prop('checked', true).val('N');
	    }	
	});	
	$("#drcrDiv").html('');
		var	formName =	"WaterBillAmendment";

	var	formName =	"WaterBillAmendment";
	var theForm	=	'#'+formName;
	var requestData = {};
	requestData = __serializeForm(theForm);
 	var URL = 'WaterBillAmendment.html?generateDrOrCr';
  	var	 ajaxResponse =__doAjaxRequest(URL,'POST',requestData, false);
  	$(".content-page").html(ajaxResponse);
  	
}

function generateDRCRAfterConfirmInDispute(element){
	
	closeWindow();
	$("#drcrDiv").html('');
	var	formName =	"WaterBillDisputeAmendment";
	var theForm	=	'#'+formName;
	var requestData = {};
	requestData = __serializeForm(theForm);
 	var URL = 'WaterBillAmendment.html?generateDrOrCr';
  	var	 ajaxResponse =__doAjaxRequest(URL,'POST',requestData, false);
  	$(".content-page").html(ajaxResponse);
}

function setTotalAmountToPAy(key){
	var finalTotal=0;
	var data=$(".totalChargesForPay"+key);
	for(var i = 0; i < data.length; i++){
		finalTotal=+finalTotal + +$(data[i]).val();
	}
	$("#totalAmountToPAy"+key).val(finalTotal);
	ValidatePositiveNegativeEffect(key);
}
function setTotalAmountToPAyGenDRCR(key){
	
	var requestData = {
	};
  	var URL = 'WaterBillAmendment.html?changeFlagDrCrGen';
  	var	 ajaxResponse =__doAjaxRequest(URL,'POST',requestData, false,'json');
  	setTotalAmountToPAy(key);
  	ValidatePositiveNegativeEffect(key);
}




function saveOrUpdate(element) {
	return saveOrUpdateForm(element,"Your Data saved successfully!","AdminHome.html", 'saveform');
}