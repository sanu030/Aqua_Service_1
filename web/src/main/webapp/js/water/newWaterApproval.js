$(document).ready(function() {
	$(".datepicker").datepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		changeYear : true
	/*
	 * maxDate: '-0d', yearRange: "-100:-0"
	 */
	});
	var consType = $("#consType").val();
	if (consType == "Construction") {
		$(".construct").hide();
		$(".LD").hide();
	} else if (consType == "Labour-Drinking") {
		$(".construct").hide();
		$(".LD").show();
	} else {
		$(".construct").show();
		$(".LD").show();
	}
	searchData();
	showPlumberDetails();
	
	$("#compRejectionRemarks tbody tr").each(function(i) {
		if ($("#condNo" + (i+1)).val() == 'Y') {
			$("#condNo" + (i+1)).prop('checked', true);
		} else if ($("#condNo" + (i+1)).val() == 'N') {
			$("#condNo" + (i+1)).prop('checked', false);
		}
	});
	
	 $("#meterMake").on('change',function(){
		 
		 var errorList = [];
		 var errorList=meterOwnershipCheck(errorList);
		 if(errorList.length!=0){
		   displayErrorsOnPage(errorList);
			}
		 });
	 $("#meterOwnerShip").on('change',function(){
		
		 var errorList = [];
		 var errorList=meterOwnershipCheck(errorList);
		 if(errorList.length!=0){
		   displayErrorsOnPage(errorList);
			}
		 });
		 
	$('#fromdate').change(function() {			
			var fromDate = $('#fromdate').val();
			if(fromDate != '' || fromDate !== undefined){
				var formatDate = fromDate.split("/");
				var date1 = new Date(formatDate[2], formatDate[1] - 1, formatDate[0]);
				date1.setFullYear(date1.getFullYear() + 5);			// added 5 year from selected year
				date1.setDate(date1.getDate() - 1);		   			// gives the date which is one less than selected date
				var day = date1.getDate();							// retrive new date
				var month = date1.getMonth() + 1; 					// Adding 1 to month since getMonth() returns 0-based index
				var year = date1.getFullYear();						// retrive new year
				var dayStr = day < 10 ? '0' + day : day;			// this line handle the O if the month and date is single digit
				var monthStr = month < 10 ? '0' + month : month;
				var newToDate = dayStr + "/" + monthStr + "/" + year;
				$('#todate').val(newToDate);
			}			
		});
		
	$('.datepicker').each(function() {
		var fieldValue = $(this).val();
		if (fieldValue.length > 10) {
			$(this).val(fieldValue.substr(0, 10));
		}
	})
	
	if ($('#meterOwnerShip option:selected').attr('code') == "P") {
		$("#meterManYear").show();
	} else {
		$("#meterManYear").hide();
	}
});

function validateMaxReading(){
	var errorList = [];	
	var maxReading = $("#maxReading").val();
	
	if (maxReading == null || maxReading == "" || (maxReading !== null && parseInt(maxReading) == "0")){
		errorList.push("Please Enter Meter Max Reading other than 0");
		 $("#maxReading").val("");
	}
	
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	}else{
		$("#errorDiv").hide();
	}
}


function meterOwnershipCheck(errorList){
	
	var meterOwnerShipValidation =$('#meterOwnerShip option:selected').attr('code');
     if(meterOwnerShipValidation==="A" && meterOwnerShipValidation !== undefined){
    
			var meterMakeValidation= $('#meterMake option:selected').attr('code');
			if(meterMakeValidation !== null && meterMakeValidation !==undefined){
			if(!(meterMakeValidation==="ACTARIS" || meterMakeValidation==="ARAD" ||meterMakeValidation==="CHETAS" || meterMakeValidation==="AMRACTARIS" || meterMakeValidation==="AMRARAD" || meterMakeValidation==="AMRCHETAS" ||meterMakeValidation==="AMRITRON" || meterMakeValidation==="ITRON" )){
				errorList.push("Please Select Correct Meter Ownership");
			    }
		    }
		
		}else if(meterOwnerShipValidation==="P" || meterOwnerShipValidation==="M" || meterOwnerShipValidation==="U"){
			   var meterMakeValidation= $('#meterMake option:selected').attr('code');
			   if(meterMakeValidation !== null && meterMakeValidation !==undefined){
				
				   if (meterOwnerShipValidation === "P" && meterMakeValidation !== "ITRON" && (meterMakeValidation === "ACTARIS" || meterMakeValidation === "ARAD" || meterMakeValidation === "CHETAS" || meterMakeValidation === "AMRACTARIS" || meterMakeValidation === "AMRARAD" || meterMakeValidation === "AMRCHETAS" || meterMakeValidation === "AMRITRON")) {
					   errorList.push("Please Select Correct Meter Ownership");
				   }
				   else if (meterOwnerShipValidation !== "P" && (meterMakeValidation === "ACTARIS" || meterMakeValidation === "ARAD" || meterMakeValidation === "CHETAS" || meterMakeValidation === "AMRACTARIS" || meterMakeValidation === "AMRARAD" || meterMakeValidation === "AMRCHETAS" || meterMakeValidation === "AMRITRON" || meterMakeValidation === "ITRON")) {
					   errorList.push("Please Select Correct Meter Ownership");
				   }
               }
			
			}
     return errorList;
	}
function validateMszCcn(){

	var errorList= [];
	/*errorList=validateMeterSizeOrConnSize(errorList);*/
	
	if(errorList.length!=0){
		   displayErrorsOnPage(errorList);
			}else{
				$("#errorDiv").hide();
				
			}
}

function validateMeterSizeOrConnSize(errorList) {
	
	
	var mmMeterSizeId = $('#mmMeterSizeId option:selected').attr('code'); 
	var csCcnSize= $('#csCcnSize option:selected').attr('code'); 
	
	
	 if ($("#meterNonMeter").val() == 'Metered') { 
		if ($("#mmMeterSizeId").val() != "0" && mmMeterSizeId !== undefined && $("#csCcnSize").val() != "0"   ) {
			var requestData = {
				"meterSize" : mmMeterSizeId,
				"csCcnSize" : csCcnSize,
			};
			var URL = 'NewWaterApproval.html?validateMeterSizeOrConnSize';
			var ajaxResponse = __doAjaxRequest(URL, 'POST', requestData, false,
					'json');

			if (!ajaxResponse) {
				errorList.push("Please select correct Meter size");
			}
		}
	} 
	return errorList;
}

function getFolio() {

	var binder = $("#binder").val();
	var requestUrl = "NewWaterApproval.html?getZoneWiseFolio";
	var requestData = {
		"binder" : binder
	};
	var ajaxResponse = __doAjaxRequest(requestUrl, 'post', requestData, false,
			'json');
	$('#folio').html('');
	$('#folio').append(
			$("<option></option>").attr("value", 0).attr("code", 0).text(
					"select"));
	$.each(ajaxResponse, function(index, value) {
		$('#folio').append(
				$("<option></option>").attr("value", value).attr("code", value)
						.text(value));
	});
	$('#folio').trigger('chosen:updated');

}

function searchData(){
	var ccnStatus=$("#csCcnStatus").val();
	var ccnStatusCode="";
	var addMainRegex=/M[^N]/;
	
	if(ccnStatus !== undefined){
	ccnStatusCode = ccnStatus.replace(/[0-9]/g, '');
	if(ccnStatusCode.length==2){
		if(addMainRegex.test(ccnStatusCode)){
			ccnStatusCode="MA";
		}		
	}
	$("#ccnStatus option[code="+ ccnStatusCode +"]").prop('selected', true);
	}
}

function ValidateData(errorList){
	var decision = $('input[name="workflowActionDto.decision"]:checked').val();
	if(decision == undefined || decision == ""){
		errorList.push("Please Select Decision");		
	}
	if(decision != 'SEND_BACK'){
	var waterRe = $("#waterRe").val();
	var csQuotaKl = $("#csQuotaKl").val();
	var csDisCap = $("#csDisCap").val();
	var csDate = $("#csDate").val();
	var csCcnStatus = $("#csCcnStatus").val();
	var receiptId = $("#receiptId").val();
	var sdAmount = $("#sdAmount").val();
	var maxReading = $("#maxReading").val();

	var ccnStatusCode = $("#ccnStatus option:selected").attr("code").trim();// CCN
	// Status
	// Code
	var ccnStatType; // CCN Status should match with CCN status type.
	if ((ccnStatusCode != undefined && ccnStatusCode != "" && ccnStatusCode && ccnStatusCode == 'MSP')
			|| (ccnStatusCode != undefined && ccnStatusCode != ""
					&& ccnStatusCode && ccnStatusCode == 'CPX')) {
		ccnStatType = csCcnStatus.substr(0, 3);
	} else {
		ccnStatType = csCcnStatus.substr(0, 2);
	}
	if (csCcnStatus.length < 4) {
		errorList.push("Please Enter Correct CCN Status");
	}
	if (ccnStatType == "MA" || ccnStatType == "CP" || ccnStatType == "SB") {
		if ($("#ccnNUmberLink").val() == "") {
			if(!($('#ccnStatus option:selected').attr('code').startsWith("CP") && $("#billingRule").val()=="Fixed Bill as per month")){
			errorList.push("Please Enter Link CCN Number");
			}
		}
	}
	if (waterRe == "" || waterRe == null)
		errorList.push("Please Enter Water Requirement");
	if (csQuotaKl == "" || csQuotaKl == null)
		errorList.push("Please Enter C10 KL");
	if (csDisCap == "" || csDisCap == null)
		errorList.push("Please Enter Discharge Capacity");
	if (csDate == "" || csDate == null)
		errorList.push("Please Select Connection Date");
	if (receiptId == "" || receiptId == null)
		errorList.push("Please Enter Receipt Number");
	if (sdAmount == "" || sdAmount == null)
		errorList.push("Please Enter SD of Connection");

	if (!($("#consType").val() == 'Construction')) {
		errorList = ValidateChecks(errorList);
	}
	
	if ($("#billingRule").val() == "Concessional Rate") {
		if ($("#fromdate").val() === "" || $("#fromdate").val() === null
			|| $("#fromdate").val() === undefined) {
			errorList.push("Please select the Subsidy Date");
		} else if ($("#fromdate").val() != "" && $('#csDate').val() != "") {
			errorList = validateDates(errorList);
		}
	}
	errorList = validateMeter(errorList);
	
	return errorList;
	}
}


function saveOrUpdateConnection(element, AdditionalCCN) {
	var errorList = [];
	errorList = ValidateData(errorList);
	errorList = meterOwnershipCheck(errorList);
	/*errorList = validateMeterSizeOrConnSize(errorList);*/
	
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);

	} else {
		saveCCNMaster (element, AdditionalCCN, 'saveApproval');
	}
}


function saveCCNMaster (element, AdditionalCCN, MethodName){
	if (AdditionalCCN == 'A') {
		return saveOrUpdateForm(
				element,
				"Your application for new Water connection saved successfully!",
				'CcnMasterEntry.html?AddCCNMaster&connType='
						+ $("#slumOrNonSlum").val() + '&type=B',
						MethodName);
	} else {
		return saveOrUpdateForm(
				element,
				"Your application for new Water connection saved successfully!",
				'AdminHome.html', MethodName);
	}
}


function saveOrUpdateOldCCN(element, AdditionalCCN) {
	var errorList = [];
	errorList = ValidateData(errorList);
	errorList = meterOwnershipCheck(errorList);
	/*errorList = validateMeterSizeOrConnSize(errorList);*/
	
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		saveCCNMaster (element, AdditionalCCN, 'saveOldApproval');

	}
}

function adcrView(){	
	var appId = $('#appId').val();
	var requestData = {
		'applicationNumber' : appId
	}
	var returnData = __doAjaxRequest('ADCRDocumentViewController.html?getDocumentDetails', 'POST', requestData,false, 'html');
	openPopupWithResponse(returnData);
}

function ValidateChecks(errorList) {
	var meterNonMeter = $("#meterNonMeter").val();
	var meterNo = $("#meterNo").val();
	var meterOwnerShip = $("#meterOwnerShip").val();
	var initilaReading = $("#initilaReading").val();
	var maxReading = $("#maxReading").val();
	var meterMake = $("#meterMake").val();
	var newMeterCost = $("#newMeterCost").val();
	var mmMeterSizeId = $("#mmMeterSizeId").val();
	var ccnStatusCode=$('#ccnStatus option:selected').attr('code');
	var info = '<li><i class="fa fa-exclamation-circle"></i> &nbsp;';
	var  csCcnStatus = $("#csCcnStatus").val();
	var mmInstallDate = $("#mmInstallDate").val();
	
	if(csCcnStatus.startsWith("MSP") && isNaN(csCcnStatus.slice(-1))){
		errorList.push("Kindly change Ccn Status , last character should be digit");
	}

	if ($('#groupCode').val() == "" || $('#rateCode').val() == "") {
		errorList
				.push("Please Select Valid Water Charges Rule to get GroupCode and RateCode");
	}	
	
	if($("#billingRule").val()=="Humanitary Telescopic" || $("#billingRule").val()=="Telescopic"){
		if((ccnStatusCode.startsWith("MN") || ccnStatusCode.startsWith("SB")) && ($("#noOfFlats").val()=="" || parseInt($("#noOfFlats").val())=="0")){
			errorList.push("Please Enter the No Of Flats");
		}else if (ccnStatusCode.startsWith("M") && !ccnStatusCode.startsWith("MN") && !ccnStatusCode.startsWith("MSP") && !$("#noOfFlats").val()==""){
			errorList.push("Please Remove Entered No Of Flats");
		}
	}
	if (meterNonMeter == "Non Metered") {
		$(
				'#meterNo ,#meterOwnerShip ,#initilaReading ,#maxReading ,#meterMake ,#newMeterCost')
				.attr("readOnly", "true");
		$("#meterNo").val(0);
		$("#meterOwnerShip").val(3380);
		$("#meterMake").val(4363);
	} else {
		var str = $('#ccnStatus option:selected').attr('code');
		if (!($("#consType").val() == 'Labour-Drinking')
				&& !(str.startsWith("CP") || str.startsWith("CPX"))) {
			if (meterNo == "" || meterNo == null)
				errorList.push("Please Enter Meter Number");
			if (meterOwnerShip == "0" || meterOwnerShip == null)
				errorList.push("Please Select Meter OwnerShip");
			if (meterMake == "0" || meterMake == null)
				errorList.push("Please Select Meter Make");
			if (initilaReading == "" || initilaReading == null)
				errorList.push("Please Enter Meter initial Reading");
			if (maxReading == "" || maxReading == null || maxReading == "0")
				errorList.push("Please Enter Meter Max Reading other than 0");
			if (mmMeterSizeId == "0" || mmMeterSizeId == null)
				errorList.push("Please Select Actual Meter Size");
				
			if (mmInstallDate == "" || mmInstallDate == null || mmInstallDate == undefined) {
				errorList.push("Please Select Meter Installation Date");
			} else if (mmInstallDate != "" && $('#csDate').val() != "") {
				errorList = validateMeterConnDates(errorList);
			}
		}
		/*
		 * if (newMeterCost == "" || newMeterCost == null) errorList.push(
		 * "Please Enter Meter Cost"); }
		 */
	}
	var newRule = 'Structure in Gaothan  after 01/01/2000    As per CIR.NO.HE/03/CIR/DT.28.06.2022, rate applicable as per Rule No.1.01(2) from 28.06.2022 Sr.No.4C(5)';
	var oldRule = 'Structure in Gaothan  after 01/01/2000    Rule No.1.01(2A)  CIR.U/NO.HE/06/CIR DT.10/01/2017)';
	var billingrule = $('#rule option:selected').text();

	if (billingrule == oldRule) {
		errorList.push("Please select Rule: " + newRule);
	}
		
	return errorList;

}

function validateDates(errorList) {
	var subsidyDate = $('#fromdate').val();
	var subsidyToDate = $('#todate').val();
	var connectionDate = $('#csDate').val();

	if (compareDate(subsidyDate) < compareDate(connectionDate)) {
		errorList.push("Please select Subsidy From Date greater than Connection Date");
	}
	if (compareDate(subsidyDate) > compareDate(subsidyToDate)) {
		errorList.push("Please select Subsidy To Date greater than Subsidy From Date");
	}
	return errorList;
}

function validateMeterConnDates(errorList) {
	var connectionDate = $('#csDate').val();
	var mmInstallDate = $("#mmInstallDate").val();
		
	if (compareDate(mmInstallDate).getTime() !== compareDate(connectionDate).getTime()) {
			errorList.push("Connection date should be same as Meter Installation date");
	}
	return errorList;
}

function compareDate(date) {

	var parts = date.split("/");
	return new Date(parts[2], parts[1] - 1, parts[0]);

}

function callBRMSForRateGroup() {

	var ccnStatus = $("#ccnStatus" + " option:selected").attr("code");
	if (ccnStatus == undefined) {
		ccnStatus = "";
	}
	var requestData = {
		"rule" : $("#rule").val(),
		"ccnStatus" : ccnStatus,
	};
	var URL = 'NewWaterApproval.html?callBRMSForRateGroup';
	var ajaxResponse = __doAjaxRequest(URL, 'POST', requestData, false, 'json');
	$("#groupCode").val(ajaxResponse.groupCode);
	$("#rateCode").val(ajaxResponse.rateCode);
	$("#billingRule").val(ajaxResponse.billingRule);
	$("#meterNonMeter").val(ajaxResponse.meterNonMeter);
	$("#sewerageChrAlwd").val(ajaxResponse.sewerageCharge);
	$("#seasonalActivity").val(ajaxResponse.seasonalActivity);
	$("#fifo").val(ajaxResponse.fifo);

	if (ajaxResponse.meterNonMeter == "Non Metered") {
		$(
				'#meterNo ,#meterOwnerShip ,#initilaReading ,#maxReading ,#meterMake ,#newMeterCost')
				.attr("readOnly", "true");
		$("#meterNo").val(222);
		$("#meterOwnerShip").val(3380);
		$("#meterMake").val(3358);
	}
}

function validateFolio(errorList) {
	$("#errorDiv").html('');
	$("#errorDiv").hide();

	var requestData = {
		"binder" : $("#binder").val(),
		"folio" : $("#folio").val(),
	};
	var URL = 'NewWaterApproval.html?getZoneWiseFolio';
	var ajaxResponse = __doAjaxRequest(URL, 'POST', requestData, false, 'json');
	if (ajaxResponse !== false) {
        var errorMsg = "Binder/Folio number already present";
        if (errorList) {
            errorList.push(errorMsg);
        } else {
            var errMsg = '<ul>';
            errMsg += '<button type="button" class="close" aria-label="Close" onclick="closeOutErrBox()"><span aria-hidden="true">&times;</span></button>';
            errMsg += `<li><i class="fa fa-exclamation-circle"></i> ${errorMsg}</li>`;
            errMsg += '</ul>';

            $("#errorDiv").html(errMsg);
            $("#errorDiv").show();
            $("#folio").val("");
            $("html, body").animate({ scrollTop: 0 }, "slow");
        }
    }
    return errorList;
}
function setCCnStatus() {

	var str = $('#ccnStatus option:selected').attr('code');
	if (str.startsWith("MN") || str.startsWith("MSP") || str.startsWith("CPX")) {
		// $("#ccnNUmberLink").prop("readonly",true).data('rule-required',false);
		$("#ccnNUmberLink").val('');
		if (str.startsWith("MSP")) {
			$("#csCcnStatus").val(str + '0');
		} else if (str.startsWith("MN")) {
			$("#csCcnStatus").val(str + '00');
		} else {
			$("#csCcnStatus").val(str + 'X');
		}
	} else {
		$("#ccnNUmberLink").val('');
		$("#ccnNUmberLink").prop("readonly", false).data('rule-required', true);
		$("#csCcnStatus").val('');
	}
	if (str.startsWith("CP") || str.startsWith("CPX")) {
		$(".construct").hide();
	} else {
		var type = $('#consType').val();
		if (type == "Humanitary" || type == "Permanent"
				|| type == "Residential" || type == "Non-Residential") {
			$(".construct").show();
		}
	}

}
function validateCCn() {
	var error = [];
	$("#errorDiv").html('');
	$("#errorDiv").hide();
	var str = $('#ccnStatus option:selected').attr('code');
	var requestData = {
		"ccn" : $("#ccnNUmberLink").val(),
		"ccnStatus" : str
	};
	var URL = 'NewWaterApproval.html?validateCCnLink';
	var ajaxResponse = __doAjaxRequest(URL, 'POST', requestData, false, 'json');
	if (ajaxResponse === '') {
		var errMsg = '<ul>';
		errMsg += '<button type="button" class="close" aria-label="Close" src="css/images/close.png" onclick="closeOutErrBox()"><span aria-hidden="true">&times;</span></button><ul>';

		errMsg += '<li><i class="fa fa-exclamation-circle"></i>CCN Number is not valid</li>';
		$("#errorDiv").html(errMsg);
		$("#errorDiv").show();
		$("html, body").animate({
			scrollTop : 0
		}, "slow");
	} else {
		//$("#csCcnStatus").val(ajaxResponse);
	}

}

function validateMeter(errorList) {
	var meterNo = $("#meterNo").val();
	var mmMeterSizeId = $("#mmMeterSizeId").val();
	var meterOwnerShip = $("#meterOwnerShip").val();
	var meterMake = $("#meterMake").val();
	var csId = $("#ccnId").val();
	var meterYearId = $("#manufacturingYear").val();
	if ($("#meterNonMeter").val() != 'Non Metered') {
		if (meterNo != "" && mmMeterSizeId != "0" && meterOwnerShip != "0"
				&& meterMake != "0" && meterYearId != "0") {
			var requestData = {
				"meterNo" : meterNo,
				"meterSize" : mmMeterSizeId,
				"meterOwnerShip" : meterOwnerShip,
				"meterMake" : meterMake,
				"csId" : csId,
				"meterYearId" : meterYearId
			};
			var URL = 'NewWaterApproval.html?validateMeter';
			var ajaxResponse = __doAjaxRequest(URL, 'POST', requestData, false,	'json');

			if (ajaxResponse=='N') {
				errorList.push("Meter Number Already Present");
			}else if(ajaxResponse=='P'){
				errorList.push("Meter Number Already Used And In Process Of Ccn Generation");
			}
		}
	}
	return errorList;
}

function getReceiptData() {

	var receiptNo = $("#receiptId").val();
	if(receiptNo =! "" && receiptNo != undefined){
	var requestData = {
		"receiptNo" : $("#receiptId").val()
	};
	var URL = 'NewWaterApproval.html?fetchReceiptData';
	var ajaxResponse = __doAjaxRequest(URL, 'POST', requestData, false, 'json');
	if (ajaxResponse) {
		var result = ajaxResponse[0];
		if (result != undefined && result != null) {
			var amount = result[0];
			$("#recptAmnt").val(amount);
		}else{var msg = "Please enter valid receipt no.";
		$("#receiptId").val("");
		showErrormsgboxTitle(msg);}
	} else {
		var msg = "Please enter valid receipt no.";
		$("#receiptId").val("");
		showErrormsgboxTitle(msg);
	}
	}
}

function checkAmount(){	
	var receiptNo = $("#receiptId").val();
	var sdAmount = $("#sdAmount").val();

	if (sdAmount != '' && sdAmount != null) {
		var requestData = {
			"receiptNo": receiptNo, "sdAmount": sdAmount
		};
		var URL = 'NewWaterApproval.html?validateSD';
		var ajaxResponse = __doAjaxRequest(URL, 'POST', requestData, false, 'json');

		if (ajaxResponse.validationError != "") {
			$("#receiptId").val("");
			$("#recptAmnt").val("");
			$("#sdAmount").val("");
			showErrormsgboxTitle(ajaxResponse.validationError);
		}
	} else {
		var msg = "Please enter security deposit";
		showErrormsgboxTitle(msg);
	}
	/*if(($("#sdAmount").val()!="" && $("#sdAmount").val()!==undefined)){
		if(parseInt($("#sdAmount").val())>parseInt($("#recptAmnt").val())){
			var msg = "Please Enter correct SD of Connection amount";
			$("#sdAmount").val("");
			showErrormsgboxTitle(msg);
		}
	}*/
}