 
$(document).ready(function(e){
 
	$(".datepicker").datepicker({
 		dateFormat: 'dd/mm/yy', 
		changeMonth: true,
		changeYear: true
		/*maxDate: '-0d',
		yearRange: "-100:-0"*/
	});
	
	$('.datepicker').each(function() {
		var fieldValue = $(this).val();
		if (fieldValue.length > 10) {
			$(this).val(fieldValue.substr(0, 10));
		}
	})
	
	
	 $("#csCcnCategory1").on('change',function(){
		 
		 var errorList = [];
			errorList=ruleValidations(errorList);
			if(errorList.length==0){
			var requestData = {
					"rule":$("#rule").val(),
					"typeofConn":$("#csCcnCategory1").val(),
					"csTrmGroup":$("#csTrmGroup1").val(),
					"groupCategory":$("#groupCategory").val(),
					"csCcnStatus":$("#csCcnStatus").val(),
					"slumNonSlum":$("#slumNonSlum").val()
			};
		  	var URL = 'EditConnectionMaster.html?callBRMSForRateGroup';
		  	var	 ajaxResponse =__doAjaxRequest(URL,'POST',requestData, false,'json');
		  	var ajaxGrpCode = ajaxResponse.groupCode;
		  	var ajaxRateCode = ajaxResponse.rateCode;
		  	if((ajaxRateCode==undefined||ajaxRateCode=="")&&(ajaxGrpCode==undefined||ajaxGrpCode=="")){
		  		errorList.push(getLocalMessage("water.verifyRuleCombo"));
		  		displayErrorsOnPage(errorList);
		  		$("#submitBtn").attr('disabled', true);
		  	}else{
		  		$("#groupCode").val(ajaxResponse.groupCode);
		  		$("#rateCode").val(ajaxResponse.rateCode);
		  		$("#billingRule").val(ajaxResponse.billingRule);
		  		$("#meterNonMeter").val(ajaxResponse.meterNonMeter);
		  		$("#sewerageChrAlwd").val(ajaxResponse.sewerageCharge);
		  		$("#seasonalActivity").val(ajaxResponse.seasonalActivity);
		  		$("#fifo").val(ajaxResponse.fifo); 
		  		$("#submitBtn").attr('disabled', false);
				meterData();
		  	}
			}else{
				displayErrorsOnPage(errorList);
			}
	 });
	 

	 $("#waterRe").on('change',function(){
		 
		 var requiremnt = $("#waterRe").val();
		 if(requiremnt!=undefined||requiremnt!=""||requiremnt!=0){
				var c10KL =  Math.round((requiremnt / 1000) * 10)
				$("#csQuotaKl").val(c10KL);
			}
	 });
	/* $("#csMeterSize").on('change',function(){
	    var errorListA = [];
	    errorListA=actualMeterSize(errorListA);
		 if(errorListA.length!=0){
		   displayErrorsOnPage(errorListA);
			}
	 });*/
	 
	 $('#fromdate').change(function() {
			var fromDate = $('#fromdate').val();
			if (fromDate != '' || fromDate !== undefined) {
				var formatDate = fromDate.split("/");
				var date1 = new Date(formatDate[2], formatDate[1] - 1, formatDate[0]);
				date1.setFullYear(date1.getFullYear() + 5);			// added 5 year from selected year
				date1.setDate(date1.getDate() - 1);		   			// gives the date which is one less than selected date
				var day = date1.getDate();							// retrive new date
				var month = date1.getMonth() + 1; 					// Adding 1 to month since getMonth() returns 0-based index
				var year = date1.getFullYear();						// retrive new year
				var dayStr = day < 10 ? '0' + day : day;			// this line handle the '0' if the month and date is single digit
				var monthStr = month < 10 ? '0' + month : month;
				var newToDate = dayStr + "/" + monthStr + "/" + year;
				$('#todate').val(newToDate);
			}
		});
		
	 $("#csTrmGroup1").on('change',function(){
		 
		 var errorList = [];
			errorList=ruleValidations(errorList);
			if(errorList.length==0){
			var requestData = {
					"rule":$("#rule").val(),
					"typeofConn":$("#csCcnCategory1").val(),
					"csTrmGroup":$("#csTrmGroup1").val(),
					"groupCategory":$("#groupCategory").val(),
					"csCcnStatus":$("#csCcnStatus").val(),
					"slumNonSlum":$("#slumNonSlum").val()
			};
		  	var URL = 'EditConnectionMaster.html?callBRMSForRateGroup';
		  	var	 ajaxResponse =__doAjaxRequest(URL,'POST',requestData, false,'json');
		  	var ajaxGrpCode = ajaxResponse.groupCode;
		  	var ajaxRateCode = ajaxResponse.rateCode;
		  	if((ajaxRateCode==undefined||ajaxRateCode=="")&&(ajaxGrpCode==undefined||ajaxGrpCode=="")){
		  		errorList.push(getLocalMessage("water.verifyRuleCombo"));
		  		displayErrorsOnPage(errorList);
		  		$("#submitBtn").attr('disabled', true);
		  	}else{
		  	var	 ajaxResponse =__doAjaxRequest(URL,'POST',requestData, false,'json');
		  		$("#groupCode").val(ajaxResponse.groupCode);
		  		$("#rateCode").val(ajaxResponse.rateCode);
		  		$("#billingRule").val(ajaxResponse.billingRule);
		  		$("#meterNonMeter").val(ajaxResponse.meterNonMeter);
		  		$("#sewerageChrAlwd").val(ajaxResponse.sewerageCharge);
		  		$("#seasonalActivity").val(ajaxResponse.seasonalActivity);
		  		$("#fifo").val(ajaxResponse.fifo);
		  		$("#submitBtn").attr('disabled', false);
				meterData();
		  	}
			}else{
				displayErrorsOnPage(errorList);
			}
	 });
	 
     $("#addressCheck").click(function(){addressCheck();});
     $("#ccnStatus option").removeAttr('selected'); 
     if($("#oldCcnNumber").val()!=""){
     searchData();
     }
     if($("#editValue").val()!='Initiator'){
    	 $(".edit").each(function(i) {
    	    	$("#" + this.id).prop("disabled","disabled").trigger('chosen:updated');
    	     });
     }
     history.pushState(null, null, "EditCCNConsumerDetails.html");
	});

function searchData(){
	$("#folio").val(("000" + $("#folio").val()).slice(-3)); // to get 3 digit folio
	$("#Binder").val(("000" + $("#Binder").val()).slice(-3));// to get 3 digit binder
	
	var ccnStatus=$("#csCcnStatus").val();
	var ccnStatusCode="";
	var addMainRegex=/M[^N]/;
	
	ccnStatusCode = ccnStatus.replace(/[0-9]/g, '');
	if(ccnStatusCode.length==2){
		if(addMainRegex.test(ccnStatusCode)){
			ccnStatusCode="MA";
		}		
	}
	$("#ccnStatus option[code="+ ccnStatusCode +"]").prop('selected', true);
}

function validateMaxReading(){
	var errorList = [];	
	var maxReading = $("#maxReading").val();
	
	if (maxReading == null || maxReading == "" || (maxReading !== null && parseInt(maxReading) == "0"))
		errorList.push(getLocalMessage("water.meterMaxReadValid"));
	
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	}else{
		$("#errorDiv").hide();
	}
}

function meterData(){
	     var oldmeterNonMeter = $("#oldmeterNonMeter").val();
		 var newmeterNonMeter = $("#meterNonMeter").val();
		
		if(oldmeterNonMeter=='Metered' && newmeterNonMeter=='Non Metered'){   
			
		 $("#meterNo").val(0);
		 $("#meterSize").val(0);
	     $("#meterOwnerShip").val('U');
		 $("#meterMake").val('Unmetered CCN');
		}
		if(newmeterNonMeter=='Metered'){
			
			var oldmeterNo= $("#oldmeterNo").val();
			var oldmmMtrSize= $("#oldmmMtrSize").val();
			var oldmmOwnerShip= $("#oldmmOwnerShip").val();
			var oldmmMake= $("#oldmmMake").val();
			
			 $("#meterNo").val(oldmeterNo);
			 $("#meterSize").val(oldmmMtrSize);
			 $("#meterOwnerShip").val(oldmmOwnerShip);
			 $("#meterMake").val(oldmmMake);
		}
}
function actualMeterSize(){
	
	var errorList= [];
	/*errorList=validateMeterSizeOrConnSize(errorList);*/
	var meterMaker=$("#meterMake").val();
	if(meterMaker=='Unmetered CCN'){

	if(!($('#csMeterSize option:selected').attr('code')==="0")){
			errorList.push(getLocalMessage("water.actualMeterValid"));
		}
	if(errorList.length!=0){
		   displayErrorsOnPage(errorList);
			}else{
				$("#errorDiv").hide();
				
			}
	
	}
	if(errorList.length!=0){
		   displayErrorsOnPage(errorList);
			}else{
				$("#errorDiv").hide();
				
			}
	}	


function ccnSizeOrmeterSizeValidation(){
	
	var errorList= [];
	
	/*errorList=ccnSizeOrMeterSizeValidation(errorList);*/

	if(errorList.length!=0){
		   displayErrorsOnPage(errorList);
			}else{
				$("#errorDiv").hide();
				
			}
	}


function ccnSizeOrMeterSizeValidation(errorList){
	var meterSize=$("#meterSize").val();

    var csCcnSize= $('#csCcnSize option:selected').attr('code'); 
	
	
	 if ($("#meterNonMeter").val() == 'Metered') { 
		if ($("#meterSize").val() != "0" && $("#csCcnSize").val() != "0") {
			var requestData = {
				"meterSize" : meterSize,
				"csCcnSize" : csCcnSize,
			};
			var URL = 'EditCCNConsumerDetails.html?ccnSizeOrMeterSizeValidation';
			var ajaxResponse = __doAjaxRequest(URL, 'POST', requestData, false,
					'json');

			if (!ajaxResponse) {
				errorList.push(getLocalMessage("water.conSizeValid"));
			}
		}
	} 
	return errorList;
}

function validateMeterSizeOrConnSize(errorList) {
	

	var mmMeterSizeId = $('#csMeterSize option:selected').attr('code'); 
	var csCcnSize= $('#csCcnSize option:selected').attr('code'); 
	
	
	 if ($("#meterNonMeter").val() == 'Metered') { 
		if ($("#mmMeterSizeId").val() != "0" && mmMeterSizeId !== undefined && $("#csCcnSize").val() != "0") {
			var requestData = {
				"meterSize" : mmMeterSizeId,
				"csCcnSize" : csCcnSize,
			};
			var URL = 'EditCCNConsumerDetails.html?validateMeterSizeOrConnSize';
			var ajaxResponse = __doAjaxRequest(URL, 'POST', requestData, false,
					'json');

			if (!ajaxResponse) {
				errorList.push(getLocalMessage("water.meterSizeValid"));
			}
		}
	} 
	return errorList;
}


function ruleValidations(errorList){
	
	var rule=$("#rule").val();
	var typeofConn=$("#csCcnCategory1").val();
	var csTrmGroup=$("#csTrmGroup1").val();
	var groupCategory=$("#groupCategory").val();
	
	if(!$('#csCcnCategory1 option:selected').attr('code') =="C"){
	if(rule==undefined||rule==""||rule==0){
		errorList.push(getLocalMessage("water.selectWaterRule"));
	}
	}
	if(typeofConn==undefined||typeofConn==""||typeofConn==0){
		errorList.push(getLocalMessage("water.selectConType"));
	}
	if(csTrmGroup==undefined||csTrmGroup==""||csTrmGroup==0){
		errorList.push(getLocalMessage("water.purposeConnectionValid"));
	}
	if(groupCategory==undefined||groupCategory==""||groupCategory==0){
		errorList.push(getLocalMessage("water.selectGrpCategory"));
	}
	var ccnStatusCode=$('#ccnStatus option:selected').attr('code');
	var  csCcnStatus = $("#csCcnStatus").val();
	
	if(csCcnStatus.startsWith("MSP") && isNaN(csCcnStatus.slice(-1))){
		errorList.push(getLocalMessage("water.changeConStatus"));
	}
	
	if($("#billingRule").val()=="Humanitary Telescopic" || $("#billingRule").val()=="Telescopic"){
		if((ccnStatusCode.startsWith("MN") || ccnStatusCode.startsWith("SB")) && ($("#noOfFlats").val()=="" || parseInt($("#noOfFlats").val())=="0")){
			errorList.push(getLocalMessage("water.enterFlatsNum"));
		}else if (ccnStatusCode.startsWith("M") && !ccnStatusCode.startsWith("MN") && !ccnStatusCode.startsWith("MSP") && !$("#noOfFlats").val()==""){
			errorList.push(getLocalMessage("water.removeEnterFlatsNum"));
		}
	}
	
	var ccnStatType= csCcnStatus.substr(0,2);	
	
	if(ccnStatType=="MA" || ccnStatType=="CP" || ccnStatType=="SB"){			
		if($("#ccnNUmberLink").val()==""){
			if(!($('#ccnStatus option:selected').attr('code').startsWith("CP") && $("#billingRule").val()=="Fixed Bill as per month")){
			errorList.push(getLocalMessage("water.linkCcnValid"));
			}
		}			
	}
	
	var date=$("#csDAte").val();
	var from = date.split("/");	
	var date = new Date(from[2], from[1] - 1, from[0])
	var compareDate=new Date(2022, 6 - 1, 28); // 28 jun 2022
	var newRule = 'Structure in Gaothan  after 01/01/2000    As per CIR.NO.HE/03/CIR/DT.28.06.2022, rate applicable as per Rule No.1.01(2) from 28.06.2022 Sr.No.4C(5)';
	var oldRule = 'Structure in Gaothan  after 01/01/2000    Rule No.1.01(2A)  CIR.U/NO.HE/06/CIR DT.10/01/2017)';
	var billingrule = $('#rule option:selected').text();
	if (billingrule == oldRule || billingrule == newRule) {
		if (date >= compareDate) {
			if (billingrule == oldRule) {
				errorList.push(getLocalMessage("water.selectRuleValid") + newRule);
			}
		} else {
			if (billingrule == newRule) {
				errorList.push(getLocalMessage("water.selectRuleValid") + oldRule);
			}
		}
	}
	return errorList;
}




function viewConnectionDetails(obj) {
	
	 var errorList = [];
		errorList = validateCcnNUm(errorList);
	
	if(errorList.length>0 ){
		displayErrorsOnPage(errorList);
	}else{
		var formName = findClosestElementId(obj, 'form');

		var theForm = '#' + formName;

		var url = 'EditConnectionMaster.html?getCcnData';
		$(theForm).attr('action', url);
		$(theForm).submit();
	}
	
}
function validateCcnNUm(errorList) {
	
	var ccnNum = $("#oldCcnNumber").val();
	if(ccnNum == "" || ccnNum== undefined ){
		errorList.push(getLocalMessage("water.connectionNotEmpty"));
	}else if(ccnNum.length<10){
		errorList.push(getLocalMessage("water.conLengthValid"));
	}
	return errorList;
}


 

function callBRMSForRateGroup(){
	
	var errorList = [];
	errorList=ruleValidations(errorList);
	if(errorList.length==0){
	var requestData = {
			"rule":$("#rule").val(),
			"typeofConn":$("#csCcnCategory1").val(),
			"csTrmGroup":$("#csTrmGroup1").val(),
			"groupCategory":$("#groupCategory").val(),
			"csCcnStatus":$("#csCcnStatus").val(),
			"slumNonSlum":$("#slumNonSlum").val()
	};
  	var URL = 'EditConnectionMaster.html?callBRMSForRateGroup';
  	var	 ajaxResponse =__doAjaxRequest(URL,'POST',requestData, false,'json');
  	var ajaxGrpCode = ajaxResponse.groupCode;
  	var ajaxRateCode = ajaxResponse.rateCode;
  	if((ajaxRateCode==undefined||ajaxRateCode=="")&&(ajaxGrpCode==undefined||ajaxGrpCode=="")){
  		errorList.push(getLocalMessage("water.verifyRuleCombo"));
  		displayErrorsOnPage(errorList);
  		$("#submitBtn").attr('disabled', true);
  	}else{
  		$("#groupCode").val(ajaxResponse.groupCode);
  		$("#rateCode").val(ajaxResponse.rateCode);
  		$("#billingRule").val(ajaxResponse.billingRule);
  		$("#meterNonMeter").val(ajaxResponse.meterNonMeter);
  		$("#sewerageChrAlwd").val(ajaxResponse.sewerageCharge);
  		$("#seasonalActivity").val(ajaxResponse.seasonalActivity);
  		$("#fifo").val(ajaxResponse.fifo);
  		$("#submitBtn").attr('disabled', false);
		meterData();
  	}
	}else{
		displayErrorsOnPage(errorList);
	}
}
 
function saveOrUpdate(element) {
	
	var errorList = [];
	 var requiremnt = $("#waterRe").val();
	 var fetchedC10Val = $("#csQuotaKl").val();
	 if(requiremnt!=undefined && requiremnt!=""&&requiremnt!=0){
			var c10KL =  Math.round((requiremnt / 1000) * 10);
			 if(fetchedC10Val!=undefined&&fetchedC10Val!=""&&fetchedC10Val!=c10KL){
				 if(confirm(getLocalMessage("water.c10ValueCompare")+ " " + c10KL + " " +getLocalMessage("water.clickOk"))){
					 $("#csQuotaKl").val(c10KL);
				 }else{
					 errorList.push(getLocalMessage("water.c10ValueValidation"));	
					 displayErrorsOnPage(errorList);
					 return null;
				 }
				 //saveCalculatedC10Val(element,c10KL);
			 }
		}
	
	errorList = fieldValidations(errorList);
	errorList = validateCcnNUm(errorList);
	errorList = ruleValidations(errorList);
	
	if(errorList.length==0){
    return saveOrUpdateForm(element,getLocalMessage("water.newWaterConApplicationSuccess"), 'AdminHome.html', 'saveEditCcnMaster');
	}
	else{
		displayErrorsOnPage(errorList);
	}
}


function saveOrUpdateMaster(element) {
	
	var errorList = [];
	 var requiremnt = $("#waterRe").val();
	 var fetchedC10Val = $("#csQuotaKl").val();
	 if(requiremnt!=undefined && requiremnt!=""&&requiremnt!=0){
			var c10KL =  Math.round((requiremnt / 1000) * 10);
			 if(fetchedC10Val!=undefined&&fetchedC10Val!=""&&fetchedC10Val!=c10KL){
				 if(confirm(getLocalMessage("water.c10ValueCompare")+ " " + c10KL + " " +getLocalMessage("water.clickOk"))){
					 $("#csQuotaKl").val(c10KL);
				 }else{
					 errorList.push(getLocalMessage("water.c10ValueValidation"));	
					 displayErrorsOnPage(errorList);
					 return null;
				 }
				 //saveCalculatedC10Val(element,c10KL);
			 }
		}
	actualMeterSize();
	errorList = fieldValidations(errorList);
	errorList = validateCcnNUm(errorList);
	errorList = ruleValidations(errorList);
	errorList = actualMeterSizeSave(errorList);
	/*errorList = validateMeterSizeOrConnSize(errorList);*/
	/*errorList = ccnSizeOrMeterSizeValidation(errorList);*/
	
	
	if(errorList.length==0){
    return saveOrUpdateForm(element,getLocalMessage("water.newWaterConApplicationSuccess"), 'AdminHome.html', 'saveEditCcnMaster');
	}
	else{
		displayErrorsOnPage(errorList);
	}
}


function saveOrUpdateConsumeDetail(element){
	var errorList = [];
	errorList=validateApplicantInfo(errorList)
	if(errorList.length==0){
	  return saveOrUpdateForm(element,getLocalMessage("water.newWaterConApplicationSuccess"), 'EditCCNConsumerDetails.html', 'saveEditConsumerCcnMaster');
	}else{
		displayErrorsOnPage(errorList);	
	}
	}

function actualMeterSizeSave(errorList){
  if($('#csCcnCategory1 option:selected').attr('code') != "C" ){
	var meterNonMeter= $("#meterNonMeter").val();
    if(meterNonMeter == 'Non Metered'){ 
           if(!($('#csMeterSize option:selected').attr('code')=="0") && $('#csMeterSize option:selected').attr('code') !== undefined ){
		        errorList.push(getLocalMessage("water.actualMeterValid"));
		      }
	}
	}
    return  errorList;
	}

function fieldValidations(errorList){
	
	var zone =$("#ZONE").val();
	var folio = $("#folio").val();
	var Binder = $("#Binder").val();
	var fqID = $("#fqID").val();
	var csSecId = $("#csSecId").val();
	var waterRe = $("#waterRe").val();
	var csCcnStatus = $("#csCcnStatus").val();
	var csCcnSize = $("#csCcnSize").val();
	var meterNo = $("#meterNo").val();
	var fromdate = $("#fromdate").val();
	var todate = $("#todate").val();
	var slumNonSlum=$("#slumNonSlum").val();
	var ccnCategory= $('#csCcnCategory1 option:selected').attr('code');
	var ccnStatus = $("#ccnStatus option:selected").attr("code");
	var ccnStatusCode="";
	var meterNonMeter = $("#meterNonMeter").val();
	if(ccnStatus!=undefined && ccnStatus!=""){
		ccnStatusCode= ccnStatus.trim();//CCN Status Code
	}
	var ccnStatType; //CCN Status should match with CCN status type.
	if((ccnStatusCode!=undefined && ccnStatusCode!="" &&ccnStatusCode && ccnStatusCode=='MSP') 
			|| (ccnStatusCode!=undefined && ccnStatusCode!="" &&ccnStatusCode && ccnStatusCode=='CPX')){
		ccnStatType= csCcnStatus.substr(0, 3);
	}else{
		ccnStatType= csCcnStatus.substr(0,2);
	}
	
	if(zone==undefined||zone==""||zone==0){
		errorList.push(getLocalMessage("water.zoneValidation"));	
	} 
	if(csCcnStatus.length<4){
		errorList.push(getLocalMessage("water.ccnStatusValidation"));
	}
	if(folio==undefined||folio==""||folio==0){
		errorList.push(getLocalMessage("water.folioValidation"));	
	}else if(folio.length<3){
		errorList.push(getLocalMessage("water.folioLengthValid"));
	}
	if(Binder==undefined||Binder==""||Binder==0){
		errorList.push(getLocalMessage("water.binderValidation"));	
	}else if(Binder.length<3){
		errorList.push(getLocalMessage("water.binderLengthValid"));
	}
	if(fqID==undefined||fqID==""||fqID==0){
		errorList.push(getLocalMessage("water.validation.Frequency"));	
	}
	if(csSecId==undefined||csSecId==""||csSecId==0){
		errorList.push(getLocalMessage("water.sectionValid"));	
	}
	if(slumNonSlum==undefined||slumNonSlum==""||slumNonSlum==0){
		errorList.push(getLocalMessage("water.billGen.ccnType"));	
	}
	if(waterRe==undefined||waterRe==""||waterRe==0){
		errorList.push(getLocalMessage("water.waterReq"));	
	}
	if(csCcnStatus==undefined||csCcnStatus==""||csCcnStatus==0){
		errorList.push(getLocalMessage("water.ccnStatus"));	
	}
	if(csCcnSize==undefined||csCcnSize==""||csCcnSize==0){
		errorList.push(getLocalMessage("water.ccnSzize"));	
	}
	
	var str=$('#ccnStatus option:selected').attr('code');		
	if(((ccnCategory == "P") || (ccnCategory == "H")) && str!=undefined && meterNonMeter=='Metered' && !(str.startsWith("CP") || str.startsWith("CPX"))){		
		if(meterNo==undefined||meterNo==""||meterNo==0){
			errorList.push(getLocalMessage("water.meterNumValid"));	
		}
	}
	/*if(fromdate==undefined||fromdate==""||meterNo==0){
		errorList.push("Please select subsidy from date");	
	}
	if(todate==undefined||todate==""||todate==0){
		errorList.push("Please select subsidy to date");	
	}*/
	if(ccnStatusCode!=undefined&&ccnStatusCode!=""&&ccnStatusCode!=0&&ccnStatType!=ccnStatusCode){
		if(ccnStatusCode !="MA"){
		errorList.push(getLocalMessage("water.ccnStatusStart") +" "+ ccnStatusCode);
		}
	}
	if(process(fromdate)>process(todate)){
		errorList.push(getLocalMessage("water.subsidyCompareDate"));
	}
	//Defect. #104128
	if($("#billingRule").val()=="Humanitary Telescopic" || $("#billingRule").val()=="Telescopic"){
		if($('#ccnStatus option:selected').attr('code').startsWith("MN") && $("#noOfFlats").val()==""){
			errorList.push(getLocalMessage("water.enterFlatsNum"));
		}
	}
	
	if ($("#billingRule").val() == "Concessional Rate") {
			if ($("#fromdate").val() === "" || $("#fromdate").val() === null || $("#fromdate").val() === undefined) {
				errorList.push(getLocalMessage("water.subsidyfromDateValid"));
			} else if ($("#fromdate").val() != "" && $('#csDAte').val() != "") {
				errorList = validateDates(errorList);
			}
		}		
	return  errorList;
}

function validateDates(errorList) {
		var subsidyDate = $('#fromdate').val();
		var connectionDate = $('#csDAte').val();

		if (process(subsidyDate) < process(connectionDate)) {
			errorList.push(getLocalMessage("water.compareDateValid"));			
		}
		return errorList;
	}

function process(date) {
	var parts = date.split("/");
	return new Date(parts[2], parts[1] - 1, parts[0]);
}

function changeCCNStatus(){
	var ccnStatusCode = $("#ccnStatus option:selected").attr("code").trim();
	if(ccnStatusCode == "MA"){
		$("#csCcnStatus").val("M");
	}else{
		$("#csCcnStatus").val(ccnStatusCode);
	}	
}

function getCcnConsumerData(obj) {
	var errorList = [];
	errorList = validateCcnNUm(errorList);

	var divName = '.content-page';
	var requestData = {
		"oldCcnNumber" : $("#oldCcnNumber").val()
	};

	if (errorList.length > 0) {
		displayErrorsOnPage(errorList);
	} else {
		var ajaxResponse = doAjaxLoading('EditCCNConsumerDetails.html?getCcnData', requestData, 'html', divName);
		$(divName).removeClass('ajaxloader');
		$(divName).html(ajaxResponse);
		prepareTags();
		mybmcidHideShow();

	}
	history.pushState(null, null, "EditCCNConsumerDetails.html");
}



function mybmcidHideShow(){
	
	var wardName1 = $("#locName").val(); 
	var sectionName1 = $("#SectionName").val(); 
	 if(sectionName1 =="288"){
		  $("#mybmcMap").attr('disabled',true);
		 
		   }else{
			   if(wardName1 =="J-Vaitarna" ||wardName1 =="J-Tansa" || wardName1 =="J-ward"){
					  $("#mybmcMap").attr('disabled',true);
					  
					  }else{
						  $("#mybmcMap").attr('disabled',false);
					  }
			}
	
}

function validateApplicantInfo(errorList) {
	
	var dsgshortname = $("#dsgshortname").val(); 
	var name = $("#name").val();
	var lName = $("#lName").val();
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
	var pinCodeLength = $("#pinCode").val().length;
	var bmPinCodeLength = $("#bmPinCode").val().length;
	
	if (dsgshortname === "JEWW" || dsgshortname === "SEWW") {
		
		if (name == "" || name == undefined) {
			errorList.push(getLocalMessage('water.validation.name'));
		}
		if (lName == "" || lName == undefined) {
			errorList.push(getLocalMessage('water.validation.lname'));
		}
		if (buildIngName == "" || buildIngName == undefined) {
			errorList.push(getLocalMessage('water.validation.buildIngName'));
		}
		if (plotNo == "" || plotNo == undefined) {
			errorList.push(getLocalMessage('water.validation.plotNo'));
		}
		if (streetName == "" || streetName == undefined) {
			errorList.push(getLocalMessage('water.validation.streetName'));
		}
		if (areaName == "" || areaName == undefined) {
			errorList.push(getLocalMessage('water.validation.areaName'));
		}
		if (pinCode == "" || pinCode == undefined) {
			errorList.push(getLocalMessage('water.validation.pinCode'));
		}
		if (pinCodeLength < 6) {
			errorList.push(getLocalMessage('water.validation.pinLength'));
		}
		
		var wardName = $("#locName").val();
		var sectionName = $("#SectionName").val();
		var ccnCategoryDesc = $("#ccnCategoryDesc").val();
		var sacNumber =$("#sacNo").val();
		
		if(wardName !="" || wardName != undefined){
			
			  
			if ($("#slumOrNonSlum").val() == 'N') {
					if (ccnCategoryDesc != "Labour-Drinking" && ccnCategoryDesc != "Construction") { //Defect. #74667
						if (!(wardName == "J-Vaitarna" || wardName == "J-Tansa" || wardName == "J-ward")) {
							if (sectionName !== "288") {
								if (sacNumber == "" || sacNumber == null) {
									errorList.push("Please Enter Sac Number");

								}
							}

						}

					}
				}
			}
		
		
		/*if (contactPerson == "" ||  contactPerson == undefined) {
		errorList.push(getLocalMessage('water.validation.contactPerson'));
	      }*/
	} else if (dsgshortname === "MS"){
		if (bmPinCode == "" || bmPinCode == undefined) {
			errorList.push(getLocalMessage('water.validation.bmPinCode'));
		}
		if (bmAreaName == "" || bmAreaName == undefined) {
			errorList.push(getLocalMessage('water.validation.bmAreaName'));
		}
		if (bmStreetName == "" || bmStreetName == undefined) {
			errorList.push(getLocalMessage('water.validation.bmStreetName'));
		}
		if (bmPlotNo == "" || bmPlotNo == undefined) {
			errorList.push(getLocalMessage('water.validation.bmPlotNo'));
		}
		if (bmBuildIngName == "" || bmBuildIngName == undefined) {
			errorList.push(getLocalMessage('water.validation.bmBuildIngName'));
		}
		if (bmPinCodeLength < 6) {
			errorList.push(getLocalMessage('water.validation.pinLength'));
		}
		
		/*if (bmContactPerson == "" ||  bmContactPerson == undefined) {
		errorList.push(getLocalMessage('water.validation.bmContactPerson'));
	      }*/
	} else {
		errorList.push(getLocalMessage(dsgshortname + " " + 'Not have an Authority to proceed.'));
	}
	return errorList;
}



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



function validateFolio(){
	
	var error=[];
	$("#errorDiv").html('');
	$("#errorDiv").hide();

	var requestData = {
			"csCcn" : $("#oldCcnNumber").val(),
			"binder":$("#Binder").val(),
			"folio":$("#folio").val(),
			"zone": $("#ZONE").val()
	};
  	var URL = 'EditConnectionMaster.html?getZoneWiseFolio';
  	var	 ajaxResponse =__doAjaxRequest(URL,'POST',requestData, false,'json');
  if(ajaxResponse===false){
  }else{
	  var errMsg = '<ul>';
		errMsg += '<button type="button" class="close" aria-label="Close" src="css/images/close.png" onclick="closeOutErrBox()"><span aria-hidden="true">&times;</span></button><ul>';
		
	  errMsg += '<li><i class="fa fa-exclamation-circle"></i>Binder/Folio number already present</li>';
		$("#errorDiv").html(errMsg);
		$("#errorDiv").show();
		$("#folio").val("");
		$("html, body").animate({ scrollTop: 0 }, "slow");
  }
}

function openMyBmcMap(obj, actionParam) {


	var formName = findClosestElementId(obj, 'form');
	var theForm = '#' + formName;
	var requestData = {};
	requestData = __serializeForm(theForm);
	var url = $(theForm).attr('action') + '?' + actionParam;
	var returnData = __doAjaxRequestForSave(url, 'post', requestData, false, '', obj);
	if ($.isPlainObject(returnData)) {
		var message = returnData.command.message;
		window.open(getLocalMessage("AQUA_MY_BMC_PORTAL_URL")+window.location.href + "?getDataFromMyBmcApp&TOKEN="+ message,"_self");		
	}else {
		alert("Invalid datatype received : " + returnData);
	}

}
