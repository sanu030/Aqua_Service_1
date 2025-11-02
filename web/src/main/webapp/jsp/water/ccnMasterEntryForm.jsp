<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/file-upload.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/water/ccnMasterEntry.js"></script>

<script>
	$(document).ready(function() {
		$(".datepicker").datepicker({
			dateFormat : 'dd/mm/yy',
			changeMonth : true,
			changeYear : true		
		});
		$(".maxdatepicker").datepicker({
			dateFormat : 'dd/mm/yy',
			changeMonth : true,
			changeYear : true,
			maxDate: '-0d'		
		});	
		$("#csCcnCategory1").change(
				function(e) {
					if ($('#csCcnCategory1 option:selected').attr('code') == "C") {
						$(".construct").hide();
						$(".LD").hide();
						$("#meterNonMeter").val('');
						$("#mmMeterSizeId").val('0');
					}else if($('#csCcnCategory1 option:selected').attr('code') == "L"){
						$(".construct").hide();
						$(".LD").show();
					    $("#meterNonMeter").val('');
					    $("#mmMeterSizeId").val('0');
					}else{
						$(".construct").show();
						$(".LD").show();
						$("#meterNonMeter").val('');
						$("#mmMeterSizeId").val('0');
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

			 if ($('#meterOwnerShip option:selected').attr('code') == "P") {
					$("#meterManYear").show();
				}else{
           		$("#meterManYear").hide();
           		$("#manufacturingYear").val("");
           		$("#manufacturingYear").trigger("chosen:updated");
       		 }
			 var errorList = [];
			 var errorList=meterOwnershipCheck(errorList);
			 if(errorList.length!=0){
			   displayErrorsOnPage(errorList);
				}
			 });
		
		$('#NewWaterApproval').validate({
			onkeyup : function(element) {
				this.element(element);
				console.log('onkeyup fired');
			},
			onfocusout : function(element) {
				this.element(element);
				console.log('onfocusout fired');
			}
		});
		
		var wardNameDisabled =$("#dwzid1").val();
		  if(wardNameDisabled =="J-Vaitarna" ||wardNameDisabled =="J-Tansa" || wardNameDisabled =="J-ward"){
		  $("#mybmc").attr('disabled',true);
		  
		  }
		  var secId1= $('#csSecId option:selected').attr('code');
		  if(secId1 =="288"){
			  $("#mybmc").attr('disabled',true);
		  }else{
			  $("#mybmc").attr('disabled',false);
		  }
		
		  $("#csSecId").on('change',function(){
				 
			  var secId= $('#csSecId option:selected').attr('code');
			  if(secId =="288"){
			  $("#mybmc").attr('disabled',true);
			  $("#sacNumber").val('');
			   }else{
				   if(wardNameDisabled =="J-Vaitarna" ||wardNameDisabled =="J-Tansa" || wardNameDisabled =="J-ward"){
						  $("#mybmc").attr('disabled',true);
						  
						  }else{
							  $("#mybmc").attr('disabled',false);
						  }
				}
			});

		var chkConsumer = $('#isConsumer').is(':checked');
		if (chkConsumer) {
			$("#hideConsumerDetails").hide();
			$("#cbillingAreaName").data('rule-required', false);
			$("#cbillingPinCode").data('rule-required', false);
		} else {
			$("#hideConsumerDetails").show();
			$("#cbillingAreaName").data('rule-required', true);
			$("#cbillingPinCode").data('rule-required', true);
		}

		$("#isConsumer").click(function() {
			var chkConsumer = $('#isConsumer').is(':checked');
			if (chkConsumer) {
				$('#hiddenConsumerSame').val("Y");
				$("#hideConsumerDetails").hide();
				$("#cbillingAreaName").data('rule-required', false);
				$("#cbillingPinCode").data('rule-required', false);

			} else {
				$('#hiddenConsumerSame').val("N");
				$("#hideConsumerDetails").show();
				$("#cbillingAreaName").data('rule-required', true);
				$("#cbillingPinCode").data('rule-required', true);
			}

		});
		$("#billing").click(function() {
			var chk = $('#billing').is(':checked');
			if (chk) {

				$("#hideBillingDetails").hide();
				$('#hiddenBillingSame').val("Y");
				$("#billingAreaName").data('rule-required', false);
				$("#billingPinCode").data('rule-required', false);

			} else {
				$('#hiddenBillingSame').val("N")
				$("#hideBillingDetails").show();
				$("#billingAreaName").data('rule-required', true);
				$("#billingPinCode").data('rule-required', true);
			}

		});
		
		setSacNo();
		if($('#billing').is(":checked")){
			$("#hideBillingDetails").hide();
		}
		history.pushState(null, null, "CcnMasterEntry.html");
		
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

		$("#meterManYear").hide();

		$('#mmInstallDate, #csDate').each(function() {
		    var fieldValue = $(this).val();
		    if (fieldValue.length > 10) {
		        $(this).val(fieldValue.substr(0, 10));
		    }
		});

		document.querySelectorAll(".format").forEach(function(amount) {
		    var sdAmount = parseFloat(amount.value);
		    if (!isNaN(sdAmount)) {
		        amount.value = sdAmount.toFixed(0);
		    } else {
		        amount.value = '';
		    }
		});
		
		});
	
	function setSacNo(){
		if(!($("#sacNumber").val()!=null && $("#sacNumber").val()!=undefined && $("#sacNumber").val()!='')){
			loadPage();
			showSlumNonSlum();
		}
	}
	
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

	function compareDate(date) {
		
		var parts = date.split("/");
		return new Date(parts[2], parts[1] - 1, parts[0]);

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
	
	function meterOwnershipCheck(errorList){
	
	var meterOwnerShipValidation =$('#meterOwnerShip option:selected').attr('code');
     if(meterOwnerShipValidation==="A" && meterOwnerShipValidation !== undefined){
    
			var meterMakeValidation= $('#meterMake option:selected').attr('code');
			if(meterMakeValidation !== null && meterMakeValidation !== undefined){
			if(!(meterMakeValidation==="ACTARIS" || meterMakeValidation==="ARAD" ||meterMakeValidation==="CHETAS" || meterMakeValidation==="AMRACTARIS" || meterMakeValidation==="AMRARAD" || meterMakeValidation==="AMRCHETAS" ||meterMakeValidation==="AMRITRON" || meterMakeValidation==="ITRON" )){
				errorList.push("Please Select Correct Meter Ownership");
			    }
		    }
	
		}else if(meterOwnerShipValidation==="P" || meterOwnerShipValidation==="M" || meterOwnerShipValidation==="U"){
			   var meterMakeValidation= $('#meterMake option:selected').attr('code');
			   if(meterMakeValidation !== null && meterMakeValidation !== undefined){

				   if(meterOwnerShipValidation==="P" && meterMakeValidation !== "ITRON" && (meterMakeValidation==="ACTARIS" || meterMakeValidation==="ARAD" ||meterMakeValidation==="CHETAS" || meterMakeValidation==="AMRACTARIS" || meterMakeValidation==="AMRARAD" || meterMakeValidation==="AMRCHETAS" ||meterMakeValidation==="AMRITRON")){
		            	  errorList.push("Please Select Correct Meter Ownership");
	                 }
				   else if(meterOwnerShipValidation !== "P" && (meterMakeValidation==="ACTARIS" || meterMakeValidation==="ARAD" ||meterMakeValidation==="CHETAS" || meterMakeValidation==="AMRACTARIS" || meterMakeValidation==="AMRARAD" || meterMakeValidation==="AMRCHETAS" ||meterMakeValidation==="AMRITRON" || meterMakeValidation==="ITRON" )){
		            	  errorList.push("Please Select Correct Meter Ownership");
	                 }
               }
			 
			}
     return errorList;
	}
	
	
	
	function validateMeterSizeOrConnSize(errorList) {
		
	
		var mmMeterSizeId = $('#mmMeterSizeId option:selected').attr('code'); 
		var csCcnSize= $('#csCcnSize option:selected').attr('code'); 
		
		
		 if ($("#meterNonMeter").val() == 'Metered') { 
			if ($("#csCcnSize").val() !== "0" && mmMeterSizeId !==undefined && mmMeterSizeId !="0" ) {
				var requestData = {
					"meterSize" : mmMeterSizeId,
					"csCcnSize" : csCcnSize,
				};
				var URL = 'CcnMasterEntry.html?validateMeterSizeOrConnSize';
				var ajaxResponse = __doAjaxRequest(URL, 'POST', requestData, false,
						'json');

				if (!ajaxResponse) {
					errorList.push("Please select correct Meter size or Connection Size");
				}
			}
		} 
		return errorList;
	}

	
	
    function showSlumNonSlum(){
		
		if($("#slumOrNonSlum").val()=='N'){
			$("#csCcnCategory1 option[code='NR']").remove();
			$("#csCcnCategory1 option[code='R']").remove();
			$("#csTrmGroup1 option[code='NR']").remove();
			$("#csTrmGroup1 option[code='R']").remove();
		}else{
			$('#csCcnCategory1').find(
			'option[code!="NR"][code!="R"][value!="0"]')
			.remove();
			/* $('#csTrmGroup1').find(
			'option[code!="NR"][code!="R"][value!="0"]')
			.remove(); */
			$("#csTrmGroup1 option[code='NR']").remove();
			$("#csTrmGroup1 option[code='R']").remove();
			$("#csTrmGroup1 option[code='I']").remove();
		}
		
	}
	function loadPage(){
		$("#billing").attr("checked",true);
		$("#hideBillingDetails").hide();
		$('#hiddenBillingSame').val("Y");
		$("#billingAreaName").data('rule-required', false);
		$("#billingPinCode").data('rule-required', false);
	}
	function getFolio() {
		
		var binder = $("#binder").val();
		var requestUrl = "CcnMasterEntry.html?getZoneWiseFolio";
		var requestData = {
			"binder" : binder
		};
		var ajaxResponse = __doAjaxRequest(requestUrl, 'post', requestData, false, 'json');
		$('#folio').html('');
		$('#folio').append($("<option></option>").attr("value", 0).attr("code", 0).text("select"));
		$.each(ajaxResponse, function(index, value) {
			$('#folio').append($("<option></option>").attr("value", value).attr("code", value).text(value));
		});
		$('#folio').trigger('chosen:updated');

	}
	function actualMeterSize(){
		
		var errorList= [];
		/* errorList=validateMeterSizeOrConnSize(errorList); */
		var meterMaker=$('#meterMake option:selected').attr('code');
		if(meterMaker=='UCN'){

		if(!($('#mmMeterSizeId option:selected').attr('code')==="0")){
				errorList.push("Actual Meter Size Should Be Zero For Unmetered CCN");
			}
		if(errorList.length!=0){
			   displayErrorsOnPage(errorList);
				}else{
					$("#errorDiv").hide();
					
				}
		
		}
		/* if(errorList.length!=0){
			   displayErrorsOnPage(errorList);
				}else{
					$("#errorDiv").hide();
					
				} */
		}	
	
	function actualMeterSizeSave(errorList){
		if($('#csCcnCategory1 option:selected').attr('code') != "C" ){
		var meterNonMeter= $("#meterNonMeter").val();
	    if(meterNonMeter == 'Non Metered'){ 
               if(!($('#mmMeterSizeId option:selected').attr('code')=="0") && $('#mmMeterSizeId option:selected').attr('code') !== undefined ){
			        errorList.push("Actual Meter Size Should Be Zero For Unmetered CCN");
			      }
		}
		}
	    return  errorList;
		}

	function saveOrUpdate(element) {
		var errorList = [];
		errorList = ValidateChecks(errorList);
		errorList = validateMeter(errorList);
		errorList = meterOwnershipCheck(errorList);
		errorList = actualMeterSizeSave(errorList);
		errorList = validateFolio(errorList);
		errorList = validateMeterManYear(errorList); 
		/* errorList = validateMeterSizeOrConnSize(errorList); */ 
		
		
		if (errorList.length > 0) {
			$("#errorDiv").show();
			displayErrorsOnPage(errorList);

		} else {
			return saveOrUpdateForm(element, "Your application for new Water connection saved successfully!", 'AdminHome.html', 'saveApproval');
		}
	}
	
	function saveAndAddCCN(element){
		var errorList = [];
		errorList = ValidateChecks(errorList);
		errorList = validateMeter(errorList);
		errorList = meterOwnershipCheck(errorList);
		errorList = actualMeterSizeSave(errorList);
		/* errorList = validateMeterSizeOrConnSize(errorList); */
		
		if (errorList.length > 0) {
			$("#errorDiv").show();
			displayErrorsOnPage(errorList);

		} else {
			return saveOrUpdateForm(element, "Your application for new Water connection saved successfully!", 'CcnMasterEntry.html?AddCCNMaster&connType='+ $("#slumOrNonSlum").val() +'&type=B', 'saveApproval');
		}
	}

	function ValidateChecks(errorList) {
		var info = '<li><i class="fa fa-exclamation-circle"></i> &nbsp;';
		
		var meterNonMeter = $("#meterNonMeter").val();
		var meterNo = $("#meterNo").val();
		var meterOwnerShip = $("#meterOwnerShip").val();
		var initilaReading = $("#initilaReading").val();
		var maxReading = $("#maxReading").val();
		var meterMake = $("#meterMake").val();
		var newMeterCost = $("#newMeterCost").val();
		var mmMeterSizeId = $("#mmMeterSizeId").val();
		var mmInstallDate = $("#mmInstallDate").val();
		var firstName = $("#firstName").val();
		var lastName = $("#lastName").val();
		var mobileNo = $("#mobileNo").val();
		var emailId = $("#emailId").val();
		var pinCode = $("#pinCode").val();
		var csCcnSize = $("#csCcnSize").val();
		var csCcnCategory1 = $("#csCcnCategory1").val();
		var groupCategory = $("#groupCategory").val();
		var csTrmGroup1 = $("#csTrmGroup1").val();
		var zone = $("#zone").val();
		var sacNumber = $("#sacNumber").val();
		var binder = $("#binder").val();
		var folio = $("#folio").val();
		var fqID = $("#fqID").val();
		var csSecId = $("#csSecId").val();
		var ccnStatus = $("#ccnStatus").val();
		var rule = $("#rule").val();
		var waterRe=$("#waterRe").val();
		var csQuotaKl=$("#csQuotaKl").val();
		var csDisCap=$("#csDisCap").val();
		var csDate=$("#csDate").val();	
		var csCcnStatus = $("#csCcnStatus").val();
		var category=$('#csCcnCategory1 option:selected').attr('code');
		var receiptId = $("#receiptId").val();
		var sdAmount = $("#sdAmount").val();

		var ccnStatusCode = $("#ccnStatus option:selected").attr("code").trim();//CCN Status Code
		var ccnStatType; //CCN Status should match with CCN status type.
		if((ccnStatusCode!=undefined && ccnStatusCode!="" &&ccnStatusCode && ccnStatusCode=='MSP') 
				|| (ccnStatusCode!=undefined && ccnStatusCode!="" &&ccnStatusCode && ccnStatusCode=='CPX')){
			ccnStatType= csCcnStatus.substr(0, 3);
		}else{
			ccnStatType= csCcnStatus.substr(0,2);
		}
		
		if(csCcnStatus.startsWith("MSP") && isNaN(csCcnStatus.slice(-1))){
			errorList.push("Kindly change Ccn Status , last character should be digit");
		}
		
		if (firstName == "" || firstName == null)
			errorList.push("Please Enter First Name");
		if (lastName == "" || lastName == null)
			errorList.push("Please Enter Last Name");
		if (mobileNo == "" || mobileNo == null)
			errorList.push("Please Enter Mobile Number");
		if (emailId == "" || emailId == null)
			errorList.push("Please Enter Email Id");
		if (pinCode == "" || pinCode == null)
			errorList.push("Please Enter PinCode");
		if (csCcnSize == "" || csCcnSize == "0")
			errorList.push("Please Select Connection Size");
		if (groupCategory == "" || groupCategory == "0")
			errorList.push("Please Select Purpose Of Connection");
		if (csCcnCategory1 == "" || csCcnCategory1 == "0")
			errorList.push("Please Select Type of Connection");
		if (csTrmGroup1 == "" || csTrmGroup1 == "0")
			errorList.push("Please Select Group Category");
		if (zone == "" || zone == null)
			errorList.push("Please Select Zone");
		if(csCcnStatus.length<4){
			errorList.push("Please Enter Correct CCN Status");
		}
		if(ccnStatType=="MA" || ccnStatType=="CP" || ccnStatType=="SB"){			
			if($("#ccnNUmberLink").val()==""){
				if(!($('#ccnStatus option:selected').attr('code').startsWith("CP") && $("#billingRule").val()=="Fixed Bill as per month")){
				errorList.push("Please Enter Link CCN Number");
				}
			}			
		}
		var	wardName=$("#dwzid1").val();
		var secId1= $('#csSecId option:selected').attr('code');
		  
		if ($("#slumOrNonSlum").val() == 'N') {
				if (category != "L" && category != "C") { //Defect. #74667
					if (!(wardName == "J-Vaitarna" || wardName == "J-Tansa" || wardName == "J-ward")){
						if(secId1 !="288"){
							if (sacNumber == "" || sacNumber == null) {
								errorList.push("Please Enter Sac Number");

							}	
						}
						
					}

				}
			}
		
		
		if (binder == "" || binder == "0")
			errorList.push("Please Select Binder");
		if (folio == "" || folio == null)
			errorList.push("Please Enter Folio");
		if (fqID == "" || fqID == "0")
			errorList.push("Please Select Frequency");
		if (csSecId == "" || csSecId == "0")
			errorList.push("Please Select Section Code");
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

		if (ccnStatusCode != undefined && ccnStatusCode != "" && ccnStatusCode != 0 && ccnStatType != ccnStatusCode) {
			if (ccnStatusCode != "MA") {
				errorList.push("CCN Status Should Start With" + " " + ccnStatusCode);
			}
		}

		if (!(category == "C")) {
			if (rule == "" || rule == "0")
				errorList.push("Please Select Rule");

			if ($('#groupCode').val() == "" || $('#rateCode').val() == "") {
				errorList.push("Please Select Valid Water Charges Rule to get GroupCode and RateCode");
			}
		
			
			if (meterNonMeter == "Non Metered") {
				$('#meterNo ,#meterOwnerShip ,#initilaReading ,#maxReading ,#meterMake ,#newMeterCost').attr("readOnly", "true");
				$("#meterNo").val(0);
				$("#meterOwnerShip").val(3380);
				$("#meterMake").val(4363);
			} else {
				var str = $('#ccnStatus option:selected').attr('code');
				if ((!(category == "L")) && !(str.startsWith("CP") || str.startsWith("CPX"))) {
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
					if (mmMeterSizeId == "0" || mmMeterSizeId == null) {
						errorList.push("Please Select Actual Meter Size");
					}
					
					if (mmInstallDate == "" || mmInstallDate == null || mmInstallDate == undefined) {
						errorList.push("Please Select Meter Installation Date");
					} else if (mmInstallDate != "" && $('#csDate').val() != "") {
						errorList = validateMeterConnDates(errorList);
					}
					/* 
					if (newMeterCost == "" || newMeterCost == null)
						errorList.push("Please Enter Meter Cost"); */
				}
			}

		}
		//Defect. #104128
		if($("#billingRule").val()=="Humanitary Telescopic" || $("#billingRule").val()=="Telescopic"){
			if((ccnStatusCode.startsWith("MN") || ccnStatusCode.startsWith("SB")) && ($("#noOfFlats").val()=="" || parseInt($("#noOfFlats").val())=="0")){
				errorList.push("Please Enter the No Of Flats");
			}else if (ccnStatusCode.startsWith("M") && !ccnStatusCode.startsWith("MN") && !ccnStatusCode.startsWith("MSP") && !$("#noOfFlats").val()==""){
				errorList.push("Please Remove Entered No Of Flats");
			}
		}

		if ($("#billingRule").val() == "Concessional Rate") {
			if ($("#fromdate").val() === "" || $("#fromdate").val() === null
					|| $("#fromdate").val() === undefined) {
				errorList.push("Please select the Subsidy Date");
			} else if ($("#fromdate").val() != "" && $('#csDate').val() != "") {
				errorList = validateDates(errorList);
			}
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
		if (compareDate(subsidyDate) > compareDate(subsidyToDate)){
			errorList.push("Please select Subsidy To Date greater than Subsidy From Date");		
		}
		return errorList;
	}
	
	function validateMeterConnDates(errorList) {
		var connectionDate = $('#csDate').val();
		var mmInstallDate = $("#mmInstallDate").val();
		
		if (compareDate(mmInstallDate).getTime() !== compareDate(connectionDate).getTime()) {
			errorList.push("Meter installation date should be same as Connection date");
		}
		return errorList;
	}

	function validateMeterManYear(errorList){
		if ($('#meterOwnerShip option:selected').attr('code') == "P") {
			var manufacturedId = $("#manufacturingYear").val();
			if (manufacturedId == 0 || manufacturedId == "" || manufacturedId == null) {
				errorList.push(getLocalMessage("Please Select Meter Manufacturing Year"));
			}
		}
		return errorList;
	}
</script>


<apptags:breadcrumb></apptags:breadcrumb>
<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2><spring:message code="water.newcon.approval" text="New Water Connection(Approval)" /></h2>
			<apptags:helpDoc url="CcnMasterEntry.html"></apptags:helpDoc>
		</div>
		<div class="widget-content padding">
			<div class="mand-label clearfix">
				<span><spring:message code="water.fieldwith" /> <i class="text-red-1">*</i> <spring:message code="water.ismandtry" /> </span>
			</div>
			<form:form action="CcnMasterEntry.html" class="form-horizontal form" name="NewWaterApproval" id="NewWaterApproval">
				<form:hidden path="slumOrNonSlum" id="slumOrNonSlum"/>
				<jsp:include page="/jsp/tiles/validationerror.jsp" />

				<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv"></div>

				<div class="panel-group accordion-toggle" id="accordion_single_collapse">

					<div class="panel panel-default">
						<div class="panel-heading">
							<h4 class="panel-title">
								<a data-toggle="collapse" class="collapsed" data-parent="#accordion_single_collapse" href="#Applicant"> <spring:message code="applicantinfo.label" text="Applicant Details" />
								</a>
							</h4>
						</div>


						<div class="panel-collapse collapse in" id="Applicant">
							<div class="form-group padding-top-20">
								<label class="col-sm-2 control-label required-control" for="applicantTitle"><spring:message code="applicantinfo.label.title" /></label>
								<c:set var="baseLookupCode" value="TTL" />
								<apptags:lookupField items="${command.getLevelData(baseLookupCode)}" path="csmrInfo.csTitle" cssClass="form-control" hasChildLookup="false" hasId="true" showAll="false" disabled="${disabled}"
									selectOptionLabelCode="applicantinfo.label.select" isMandatory="true"
								/>
								<!-- Enhancement #110104 - Special character and space allow in name -->
								<label class="col-sm-2 control-label required-control" for="firstName"><spring:message code="applicantinfo.label.firstname" /></label>
								<div class="col-sm-4">
									<form:input name="" type="text" class="form-control" readonly="${disabled}" path="csmrInfo.csName" id="firstName" maxlength="50" data-rule-required="true"></form:input>
								</div>
							</div>
							<div class="form-group">
								<label class="col-sm-2 control-label" for="middleName"><spring:message code="applicantinfo.label.middlename" /></label>
								<div class="col-sm-4">
									<form:input name="" type="text" class="form-control" readonly="${disabled}" path="csmrInfo.csMname" id="middleName" maxlength="50"></form:input>
								</div>
								<label class="col-sm-2 control-label required-control" for="lastName"><spring:message code="applicantinfo.label.lastname" /></label>
								<div class="col-sm-4">
									<form:input name="" type="text" class="form-control" readonly="${disabled}" path="csmrInfo.csLname" id="lastName" data-rule-required="true" maxlength="50"></form:input>
								</div>
							</div>
							<div class="form-group">
								<label class="col-sm-2 control-label required-control"><spring:message code="applicantinfo.label.mobile" /></label>
								<div class="col-sm-4">
									<form:input name="" type="text" class="form-control hasMobileNo" readonly="${disabled}" maxlength="10" path="csmrInfo.address.csPhoneNo" id="mobileNo" data-rule-required="true"></form:input>
								</div>
								<c:choose>
									<c:when test="${command.slumOrNonSlum eq 'N'}">
										<label class="col-sm-2 control-label required-control"><spring:message code="applicantinfo.label.email" /></label>
										<div class="col-sm-4">
											<form:input name="" type="text" class="form-control hasemailclass" readonly="${disabled}" path="csmrInfo.address.csEmailId" id="emailId" data-rule-required="true"></form:input>
										</div>
									</c:when>
									<c:otherwise>
										<label class="col-sm-2 control-label"><spring:message code="applicantinfo.label.email" /></label>
										<div class="col-sm-4">
											<form:input name="" type="text" class="form-control hasemailclass" readonly="${disabled}" path="csmrInfo.address.csEmailId" id="emailId"></form:input>
										</div>
									</c:otherwise>
								</c:choose>

							</div>
							<div class="form-group">
								<label class="col-sm-2 control-label required-control"><spring:message code="address.line1" /></label>
								<div class="col-sm-4">
									<form:input name="" type="text" class="form-control" readonly="${disabled}" path="csmrInfo.address.csAddressLine1" id="areaName" data-rule-required="true" maxlength="100"></form:input>
								</div>
								<label class="col-sm-2 control-label"><spring:message code="address.line2" /></label>
								<div class="col-sm-4">
									<form:input name="" type="text" class="form-control" readonly="${disabled}" path="csmrInfo.address.csAddressLine2" id="villTownCity" maxlength="50"></form:input>
								</div>
							</div>
							<div class="form-group">
								<label class="col-sm-2 control-label"><spring:message code="address.line3" /></label>
								<div class="col-sm-4">
									<form:input name="" type="text" class="form-control" readonly="${disabled}" path="csmrInfo.address.csAddressLine3" id="roadName" maxlength="100"></form:input>
								</div>
								<label class="col-sm-2 control-label"><spring:message code="address.line4" text="Address Line 4" /></label>
								<div class="col-sm-4">
									<form:input name="" type="text" class="form-control" readonly="${disabled}" path="csmrInfo.address.csAddressLine4" id="blockName" maxlength="100"></form:input>
								</div>
							</div>

							<div class="form-group">
								<label class="col-sm-2 control-label required-control"><spring:message code="applicantinfo.label.pincode" /></label>
								<div class="col-sm-4">
									<form:input name="" type="text" class="form-control hasNumber" readonly="${disabled}" path="csmrInfo.address.csPinCode" id="pinCode" maxlength="6" minlength="6" data-rule-required="true"></form:input>
								</div>
								
								<label for="" class="col-xs-2 control-label"><spring:message code="applicantinfo.label.ward" text="Ward" /><span class="mand">*</span></label>
								<div class="col-xs-4">
									<form:input name="" type="text" class="form-control" readonly="true" path="" id="dwzid1" value="${userSession.employee.tbLocationMas.locNameEng}"></form:input>
								</div>
							</div>
						</div>
					</div>


















					<%-- 	<div class="panel panel-default">
						<div class="panel-heading">
							<h4 class="panel-title">
								<a data-toggle="collapse" class="collapsed" data-parent="#accordion_single_collapse" href="#ConsumerDetails"> <spring:message code="water.owner.details.connectionHolder"
										text="Connection Holder"
									/>
								</a>
							</h4>
						</div>
						<div id="ConsumerDetails" class="panel-collapse collapse">
							<div class="panel-body">
								<div class="form-group">

									<div class="col-sm-6">
										<label class="checkbox-inline" for="isConsumer"> <form:checkbox path="" value="Y" id="isConsumer" /> <spring:message code="water.isConsumerSame" text="Is Applicant is Consumer?" />
										</label>
									</div>
								</div>
								<div id="hideConsumerDetails">

									<div class="form-group">

										<label class="col-sm-2 control-label required-control" for="cbillingAreaName"><spring:message code="address.line1" text="Address Line1" /></label>
										<div class="col-sm-4">
											<form:input name="" type="text" class="form-control " path="csmrInfo.address.csAddressLine1" id="cbillingAreaName" maxlength="100"></form:input>
										</div>
										<label class="col-sm-2 control-label" for="cbillingCityName"><spring:message code="address.line2" text="Address Line2" /></label>
										<div class="col-sm-4">
											<form:input name="" type="text" class="form-control " path="csmrInfo.address.csAddressLine2" id="cbillingCityName" maxlength="100"></form:input>
										</div>
									</div>

									<div class="form-group">
										<label class="col-sm-2 control-label" for="cbillingRoadName"><spring:message code="address.line3" text="Address Line3" /></label>
										<div class="col-sm-4">
											<form:input name="" type="text" class="form-control " path="csmrInfo.address.csAddressLine3" id="cbillingRoadName" maxlength="100"></form:input>
										</div>
										<label class="col-sm-2 control-label" for="cbillingPinCode"><spring:message code="" text="Address Line 4" /></label>
										<div class="col-sm-4">
											<form:input name="" type="text" class="form-control hideElement" path="csmrInfo.address.csAddressLine4" id="csAddressLine4" maxlength="100"></form:input>
										</div>

									</div>

									<div class="form-group">
										<label class="col-sm-2 control-label required-control" for="cbillingPinCode"><spring:message code="water.pincode" /></label>
										<div class="col-sm-4">
											<form:input name="" type="text" class="form-control hasNumber hideElement" path="csmrInfo.address.csPinCode" id="cbillingPinCode" maxlength="6"></form:input>
										</div>

									</div>
								</div>


							</div>
						</div>
					</div>




 --%>


					<div class="panel panel-default">
						<div class="panel-heading">
							<h4 class="panel-title">
								<a data-toggle="collapse" class="collapsed" data-parent="#accordion_single_collapse" href="#BillingDetails"> <spring:message code="water.owner.details.buldingadd" />
								</a>
							</h4>
						</div>
						<div id="BillingDetails" class="panel-collapse collapse in">
							<div class="panel-body">

								<div class="form-group">
									<div class="col-sm-6">
										<label class="checkbox-inline" for="billing"> <form:checkbox path="isBillingAddressSame" value="Billing" id="billing" /> <spring:message code="water.isBillingSame" />
										</label>
									</div>
								</div>
								<div id="hideBillingDetails">

									<div class="form-group">
                                         <label class="col-sm-2 control-label required-control" for="csOldContactPerson"><spring:message code="applicantinfo.contactPerson" /></label>
										<div class="col-sm-4">
											<form:input name="" type="text" class="form-control" path="csmrInfo.csOldContactPerson" id="csOldContactPerson" maxlength="500"></form:input>
										</div>
										<label class="col-sm-2 control-label required-control" for="billingAreaName"><spring:message code="address.line1" text="Address Line1" /></label>
										<div class="col-sm-4">
											<form:input name="" type="text" class="form-control " path="csmrInfo.address.csPostalAddressLine1" id="billingAreaName" maxlength="100"></form:input>
										</div>
										
									</div>


									<div class="form-group">

                                         <label class="col-sm-2 control-label" for="billingCityName"><spring:message code="address.line2" text="Address Line2" /></label>
										<div class="col-sm-4">
											<form:input name="" type="text" class="form-control " path="csmrInfo.address.csPostalAddressLine2" id="billingCityName" maxlength="100"></form:input>
										</div>
										<label class="col-sm-2 control-label" for="billingRoadName"><spring:message code="address.line3" text="Address Line3" /></label>
										<div class="col-sm-4">
											<form:input name="" type="text" class="form-control " path="csmrInfo.address.csPostalAddressLine3" id="billingRoadName" maxlength="100"></form:input>
										</div>
										

									</div>

									<div class="form-group">
									<label class="col-sm-2 control-label" for="billingPinCode"><spring:message code="address.line4" text="Address Line4" /></label>
										<div class="col-sm-4">
											<form:input name="" type="text" class="form-control hideElement" path="csmrInfo.address.csPostalAddressLine4" id="csPostalAddressLine4" maxlength="100"></form:input>
										</div>
										<label class="col-sm-2 control-label required-control" for="cbillingPinCode"><spring:message code="water.pincode" /></label>
										<div class="col-sm-4">
											<form:input name="" type="text" class="form-control hasNumber hideElement" path="csmrInfo.address.csPostalPinCode" id="cbillingPinCode" maxlength="6"></form:input>
										</div>
                                            
									</div>
								</div>
							</div>
						</div>
					</div>



					<div class="panel panel-default">
						<div class="panel-heading">
							<h4 class="panel-title">
								<a data-toggle="collapse" class="collapsed" data-parent="#accordion_single_collapse" href="#waterconnectiondetails"> <spring:message code="water.connectiondetails" />
								</a>
							</h4>
						</div>
						<div id="waterconnectiondetails" class="panel-collapse collapse in">
							<div class="panel-body">

								<div class="form-group">

									<label class="col-sm-2 control-label required-control" for="csCcnsize"><spring:message code="water.ConnectionSize" /></label>

									<c:set var="baseLookupCode" value="CSZ" />
									<apptags:lookupField items="${command.getLevelData(baseLookupCode)}" path="csmrInfo.csCcnSize" cssClass="form-control changeParameterClass" hasChildLookup="false" hasId="true" showAll="false"
										selectOptionLabelCode="select" isMandatory="true"
									/>



									<apptags:lookupFieldSet baseLookupCode="CCG" hasId="true" showOnlyLabel="false" pathPrefix="csmrInfo.csCcnCategory" isMandatory="true" hasLookupAlphaNumericSort="true"
										hasSubLookupAlphaNumericSort="true" cssClass="form-control changeParameterClass" 
									/>

								</div>

								<div class="form-group ">

									<apptags:lookupFieldSet baseLookupCode="TRF" hasId="true" showOnlyLabel="false" pathPrefix="csmrInfo.csTrmGroup" isMandatory="true" hasLookupAlphaNumericSort="true"
										hasSubLookupAlphaNumericSort="true" cssClass="form-control changeParameterClass"
									/>


									<label class="col-sm-2 control-label required-control" for="csCcnsize"><spring:message code="helpdesk.group.category" text="Group Category" /></label>

									<c:set var="baseLookupCode" value="WGC" />
									<apptags:lookupField items="${command.getLevelData(baseLookupCode)}" path="csmrInfo.groupCategory" cssClass="form-control changeParameterClass" hasChildLookup="false" hasId="true"
										showAll="false" selectOptionLabelCode="select" isMandatory="true" changeHandler="showHideGroupCategory()"
									/>

								</div>

								<div class="form-group ">

									<label for="" class="col-xs-2 control-label"><spring:message code="helpdesk.ccn.waterSupplyZone" text="Water Supply Zone" /><span class="mand">*</span></label>
									<div class="col-xs-4">
										<form:select class="form-control" path="csmrInfo.csCodDwzId1" id="zone" disabled="${viewMode eq 'Y' ? true : false }" onchange="getBinderList()">
											<form:option value="">--- Select Zone ---</form:option>
											<c:forEach items="${command.supplyZoneList}" var="wzone">
												<form:option value="${wzone.lookUpCode}">${wzone.lookUpCode}</form:option>
											</c:forEach>
										</form:select>
									</div>

									<%-- 		<label class="control-label col-sm-2"><spring:message code="" text="Water Supply Zone" /><span class="mand">*</span></label>
					<div class="col-sm-4 ">
						<form:input name="" type="text" class="form-control " path="csmrInfo.csCodDwzId1" id="ZONE" data-rule-required="true" readonly="true"></form:input>
					</div>
					 --%>
									<c:choose>
										<c:when test="${command.slumOrNonSlum eq 'N'}">
											<label class="control-label col-sm-2 required-control"><spring:message code="prop.number" text="SAC Number" /></label>
											<div class="col-sm-4 ">
												<form:input name="" type="text" class="form-control required-control text-red text-bold text-small" path="csmrInfo.pmPropNo" id="sacNumber" maxlength="15" readonly="true"></form:input>
											</div>
										</c:when>
										<c:otherwise>
											<label class="control-label col-sm-2 "><spring:message code="prop.number" text="SAC Number" /></label>
											<div class="col-sm-4 ">
												<form:input name="" type="text" class="form-control text-red text-bold text-small" path="csmrInfo.pmPropNo" id="sacNumber" readonly="true"></form:input>
											</div>
										</c:otherwise>
									</c:choose>
								</div>
								<div class="form-group">
									<div class="col-sm-6"></div>
									<div class="col-sm-6 text-center">
									<button type="button" id="mybmc" class="btn btn-info text-center" onclick="openMyBmcMap(this,'getSacNo');"><spring:message code="prop.numberView" text="Click here to locate address on the MyBMC ID Maps" /></button>									
										<c:if test="${command.csmrInfo.sacAddress ne null}">											
											<label for="" class="text-red text-bold text-small">Address : ${command.csmrInfo.sacAddress}</label>
										</c:if>
									</div>
								</div>

								<div class="form-group">

									<label class="control-label col-sm-2"><spring:message code="water.prior2001.binder" text="Binder" /><span class="mand">*</span></label>
									<div class="col-sm-4 ">
										<form:select path="csmrInfo.csCodDwzId2" cssClass="form-control chosen-select-no-results" id="binder" data-rule-required="true">
											<form:option value="0"><spring:message code="applicantinfo.label.select" text="Select" /></form:option>

											<c:forEach items="${command.findBinderList}" var="lookUp">
												<form:option value="${lookUp.lookUpId}">${lookUp.lookUpCode}</form:option>
											</c:forEach>
										</form:select>
									</div>
									<label class="control-label col-sm-2"><spring:message code="water.nodues.Folio" text="Folio" /><span class="mand">*</span></label>
									<div class="col-sm-4 ">
										<form:input name="" type="text" class="form-control hasNumber " onchange="validateFolio();" path="csmrInfo.csCodDwzId3" id="folio" data-rule-required="true" maxlength="3"></form:input>
									</div>
								</div>

								<div class="form-group">
									<label class="control-label col-sm-2"><spring:message code="water.frequency" text="Frequency" /><span class="mand">*</span></label>
									<c:set var="baseLookupCode" value="FEQ" />
									<apptags:lookupField items="${command.getLevelData(baseLookupCode)}" path="csmrInfo.fqID" cssClass="form-control" hasChildLookup="false" hasId="true" showAll="false"
										selectOptionLabelCode="select" isMandatory="true"
									/>

									<label class="control-label col-sm-2"><spring:message code="helpdesk.section.code" text="Section Code" /><span class="mand">*</span></label>
									<c:set var="baseLookupCode" value="WSC" />
									<apptags:lookupField items="${command.getLevelData(baseLookupCode)}" path="csmrInfo.csSecId" cssClass="form-control" hasChildLookup="false" hasId="true" showAll="false"
										selectOptionLabelCode="select" isMandatory="true"
									/>

								</div>

								<div class="form-group">
									<label class="col-sm-2 control-label" for="waterRe"><spring:message code="helpdesk.water.requirement" text="Water Requirement" /><span class="mand">*</span></label>
									<div class="col-sm-4">
										<form:input name="" type="text" class="form-control " path="csmrInfo.csEsWaterReq" id="waterRe"></form:input>
									</div>


									<label class="col-sm-2 control-label" for="cbillingRoadName"><spring:message code="helpdesk.c10" text="C10 KL" /><span class="mand">*</span></label>
									<div class="col-sm-4">
										<form:input name="" type="text" class="form-control hasNumber" path="csmrInfo.csQuotaKl" id="csQuotaKl"></form:input>
									</div>

								</div>
								
								<div class="form-group">
									<label class="col-sm-2 control-label" for="dc"><spring:message code="water.discharge.capacity" text="Discharge Capacity" /><span class="mand">*</span></label>
									<div class="col-sm-4">
										<form:input name="" type="text" class="form-control " path="csmrInfo.csDisCap" id="csDisCap"></form:input>
									</div>


									<label class="col-sm-2 control-label" for=""><spring:message code="water.fileNo" text="File No." /></label>
									<div class="col-sm-4">
										<form:input name="" type="text" class="form-control" path="csmrInfo.csCaseN" id="csCaseN"></form:input>
									</div>
								</div>


								<div class="form-group">
									<label class="col-sm-2 control-label  required-control" for="cbillingPinCode"><spring:message code="water.ccnStatusType" text="CCN Status Type" /></label>
									<c:set var="baseLookupCode" value="CST" />
									<apptags:lookupField items="${command.getLevelData(baseLookupCode)}" path="ccnStatus" cssClass="form-control" hasChildLookup="false" hasId="true" showAll="false"
										selectOptionLabelCode="select" isMandatory="true" changeHandler="setCCnStatus();"
									/>
									<label class="col-sm-2 control-label" for="cbillingRoadName"><spring:message code="helpdesk.link.ccn.number" text="Link CCN Number" /></label>
									<div class="col-sm-4">
										<form:input name="" type="text" class="form-control" path="csmrInfo.csLink" id="ccnNUmberLink" onchange="validateCCn();"></form:input>
									</div>

								</div>
								<div class="form-group">
									<label class="col-sm-2 control-label" for="cbillingRoadName"><spring:message code="helpdesk.family.ccn.status" text="CCN Status" /><span class="mand">*</span></label>
									<div class="col-sm-4">
									<%-- <form:select class="form-control" path="csmrInfo.csCcnStatus" id="csCcnStatus">									
									</form:select> --%>
									<form:input  type="text" class="form-control" path="csmrInfo.csCcnStatus" id="csCcnStatus" readonly="" maxlength="4"></form:input>
									</div>


									<label class="col-sm-2 control-label" for="cbillingPinCode"><spring:message code="water.NoOfFlate" text="No of flats" /></label>
									<div class="col-sm-4">
										<form:input name="" type="text" class="form-control hideElement hasNumber" path="csmrInfo.noOfFlats" id="noOfFlats"></form:input>
									</div>
								</div>
								<div class="form-group LD">
									<label class="col-sm-2 control-label  required-control" for="cbillingPinCode"><spring:message code="water.chargesRule" text="Water Charges Rule " /></label>
									<c:set var="baseLookupCode" value="WCR" />
									<div class="col-sm-4">
										<form:select id="rule" path="csmrInfo.rule" class="form-control chosen-select-no-results" onchange="callBRMSForRateGroup();">
											<form:option value="">
												<spring:message code="water.select" />
											</form:option>
											<c:forEach items="${command.getLevelData(baseLookupCode)}" var="list">
												<form:option value="${list.lookUpId}">${list.lookUpDesc}</form:option>
											</c:forEach>
										</form:select>
									</div>
									<%-- <apptags:lookupField items="${command.getLevelData(baseLookupCode)}" path="csmrInfo.rule" cssClass="form-control" hasChildLookup="false" hasId="true" showAll="false" selectOptionLabelCode="select" isMandatory="true" changeHandler="callBRMSForRateGroup();" /> --%>
									<label class="col-sm-2 control-label" for="cbillingPinCode"><spring:message code="water.Seasonal.Activity" text="Seasonal Activity" /></label>

									<div class="col-sm-4">
										<form:input name="" type="text" class="form-control " path="csmrInfo.seasonalActivity" id="seasonalActivity" readonly="true"></form:input>
									</div>

								</div>


								<div class="form-group LD">
									<label class="col-sm-2 control-label" for="cbillingRoadName"><spring:message code="helpdesk.family.group.code" text="Group Code" /></label>
									<div class="col-sm-4">
										<form:input name="" type="text" class="form-control " path="csmrInfo.groupCode" id="groupCode" readonly="true"></form:input>
									</div>

									<label class="col-sm-2 control-label" for="cbillingRoadName"><spring:message code="helpdesk.family.rate.code" text="Rate Code" /></label>
									<div class="col-sm-4">
										<form:input name="" type="text" class="form-control " path="csmrInfo.rateCode" id="rateCode" readonly="true"></form:input>
									</div>

								</div>

								<div class="form-group LD">
									<label class="col-sm-2 control-label" for="cbillingRoadName"><spring:message code="helpdesk.ccn.meterNonmeter" text="Meter/Non-Meter" /></label>
									<div class="col-sm-4">
										<form:input name="" type="text" class="form-control " path="csmrInfo.meterNonMeter" id="meterNonMeter" readonly="true"></form:input>
									</div>

									<label class="col-sm-2 control-label" for="cbillingRoadName"><spring:message code="helpdesk.ccn.billingRule" text="Billing Rule" /></label>
									<div class="col-sm-4">
										<form:input name="" type="text" class="form-control" path="csmrInfo.billingRule" id="billingRule" readonly="true"></form:input>
									</div>

								</div>

								<div class="form-group LD">
									<label class="col-sm-2 control-label" for="cbillingRoadName"><spring:message code="water.sewrageChargesAllow" text="Sewerage Charges Allowed" /></label>
									<div class="col-sm-4">
										<form:input name="" type="text" class="form-control " path="csmrInfo.sewerageChrAlwd" id="sewerageChrAlwd" readonly="true"></form:input>
									</div>

									<label class="col-sm-2 control-label" for="cbillingRoadName"><spring:message code="water.fifo" text="FIFO" /></label>
									<div class="col-sm-4">
										<form:input name="" type="text" class="form-control" path="csmrInfo.fifo" id="fifo" readonly="true"></form:input>
									</div>
								</div>

								<div class="form-group">
									<label class="col-sm-2 control-label required-control construct" for=""><spring:message code="helpdesk.meter.detail.meternumber" text="Meter Number" /></label>
									<div class="col-sm-4 construct">
										<form:input name="" type="text" class="form-control" path="meterMas.mmMtrno" id="meterNo"  maxlength="15"></form:input>
									</div>
									<label class="col-sm-2 control-label" for=""><spring:message code="water.gstNumber" text="GST Number" /></label>
									<div class="col-sm-4 ">
										<form:input name="" type="text" class="form-control" path="csmrInfo.csGstNo" id="gstNo" onchange="" maxlength="16"></form:input>
									</div>
								</div>
								<form:hidden path="csmrInfo.csMeterId" id="csMeterId" />
								<div class="form-group construct">
									<label class="col-sm-2 control-label required-control" for="MeterOwnership"><spring:message code="water.meterRes.ownership" text="Meter Ownership" /></label>
									<div class="col-sm-4">
										<c:set var="baseLookupCode" value="WMO" />
										<form:select path="meterMas.mmOwnership" class="form-control" id="meterOwnerShip">
											<form:option value="0">
												<spring:message code="water.select" />
											</form:option>
											<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
												<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
											</c:forEach>
										</form:select>
									</div>

									<label class="col-sm-2 control-label required-control" for="Metermake"><spring:message code="water.meter.make" text="Meter Make" /></label>
									<div class="col-sm-4">
										<c:set var="baseLookupCode" value="MMK" />
										<form:select path="meterMas.mmMtrmake" class="form-control" id="meterMake">
											<form:option value="0">
												<spring:message code="water.select" />
											</form:option>
											<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
												<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
											</c:forEach>
										</form:select>
									</div>
								</div>
								<div class="form-group construct">
									<label class="col-sm-2 control-label required-control" for="MeterOwnership"><spring:message code="water.meter.cutOffMeterIntialReading" text="Meter Initial Reading" /></label>
									<div class="col-sm-4">
										<form:input name="" type="text" class="form-control hasDecimal" path="meterMas.mmInitialReading" readonly="" id="initilaReading" maxlength="10"></form:input>
									</div>
									<label class="col-sm-2 control-label required-control" for="Metermake"><spring:message code="water.meter.cutOffMeterMaxReading" text="Meter Max Reading" /></label>
									<div class="col-sm-4 ">
										<form:input name="" type="text" class="form-control hasDecimal" path="meterMas.maxMeterRead" readonly="" id="maxReading" maxlength="10" onblur="validateMaxReading()"></form:input>
									</div>
								</div>

								<div class="form-group construct">
									<label class="col-sm-2 control-label "><spring:message code="water.meterRes.newMeterCost" /></label>
									<div class="col-sm-4">
										<form:input type="text" class="form-control hasDecimal" path="meterMas.mmMtrcost" id="newMeterCost" maxlength="10"></form:input>
									</div>

									<label class="col-sm-2 control-label required-control"><spring:message code="helpdesk.meter.detail.installation" text="Meter Installation Date" /></label>
									<div class="col-sm-4">
										<div class="input-group">
											<form:input class="form-control maxdatepicker" id="mmInstallDate" path="meterMas.mmInstallDate" />
											<label class="input-group-addon" for="todate"><i class="fa fa-calendar"></i><span class="hide">Date</span></label>
										</div>
									</div>
								</div>
								<div class="form-group construct">
									<%-- 			<label class="col-sm-2 control-label required-control"><spring:message text="Meter Size" /></label>

									<c:set var="baseLookupCode" value="CSZ" />
									<apptags:lookupField items="${command.getLevelData(baseLookupCode)}" path="csmrInfo.csCcnSize" cssClass="form-control" hasChildLookup="false" hasId="true" showAll="false"
										selectOptionLabelCode="select" isMandatory="true"
									/> --%>

									<label class="col-sm-2 control-label required-control" for="cbillingPinCode"><spring:message code="helpdesk.actual.meter.size" text="Actual Meter Size" /></label>
									<c:set var="baseLookupCode" value="MSZ" />
									<apptags:lookupField items="${command.getLevelData(baseLookupCode)}" path="meterMas.mmMeterSizeId" cssClass="form-control" hasChildLookup="false" hasId="true" showAll="false" changeHandler="actualMeterSize();"
										selectOptionLabelCode="select" isMandatory="true"/>

									<div class="form-group" id="meterManYear">
										<label class="col-sm-2 control-label required-control" for="ManufacturingYear"><spring:message code="" text="Meter Manufacturing Year" /></label>
										<div class="col-sm-4 ">
											<c:set var="baseLookupCode" value="MMY" />
											<form:select path="meterMas.manufacturingYearId" cssClass="form-control chosen-select-no-results"
												class="form-control mandColorClass" id="manufacturingYear" data-rule-required="true">
												<form:option value=""><spring:message code="water.select" /></form:option>
												<c:forEach items="${command.getReversedLevelData(baseLookupCode)}" var="lookUp">
													<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
												</c:forEach>
											</form:select>
										</div>
									</div>
								</div>








								<div class="form-group" id="fromtoperiod">
									<label class="col-sm-2 control-label"><spring:message code="helpdesk.ccn.subsidyFromDate" text="Subsidy From Date" /></label>
									<div class="col-sm-4">
										<div class="input-group">
											<form:input class="form-control datepicker " id="fromdate" path="csmrInfo.csFromDt" />
											<label class="input-group-addon" for="fromdate"><i class="fa fa-calendar"></i><span class="hide">Date</span></label>
										</div>
									</div>
									<label class="col-sm-2 control-label"><spring:message code="helpdesk.ccn.subsidyToDate" text="Subsidy To Date" /></label>
									<div class="col-sm-4">
										<div class="input-group">
											<form:input class="form-control datepicker" id="todate" path="csmrInfo.csToDt" />
											<label class="input-group-addon" for="todate"><i class="fa fa-calendar"></i><span class="hide">Date</span></label>
										</div>
									</div>
								</div>

								<div class="form-group">
									<label class="col-sm-2 control-label"><spring:message code="water.Longitude" text="Longitude" /></label>
									<div class="col-sm-4">
										<div class="input-group">
											<form:input class="form-control hasDecimal" id="longitude" path="csmrInfo.longitude" maxlength="10" />
											<span class="input-group-addon"> <strong class="fa fa-globe"><span class="hide"></span></strong>
											</span>
										</div>
									</div>
									<label class="col-sm-2 control-label"><spring:message code="water.Lattitude" text="Lattitude" /></label>
									<div class="col-sm-4">
										<div class="input-group">
											<form:input class="form-control hasDecimal" id="lattitude" path="csmrInfo.lattitude" maxlength="10" />
											<span class="input-group-addon"> <strong class="fa fa-globe"><span class="hide"></span></strong>
											</span>
										</div>
									</div>
								</div>

								<div class="form-group" id="fromtoperiod">
									<label class="col-sm-2 control-label"><spring:message code="helpdesk.connection.date" text="Connection Date" /><span class="mand">*</span></label>
									<div class="col-sm-4">
										<div class="input-group">
											<form:input class="form-control maxdatepicker " id="csDate" path="csmrInfo.csDate" />
											<label class="input-group-addon" for="fromdate"><i class="fa fa-calendar"></i><span class="hide">Date</span></label>
										</div>
									</div>
								</div>
								<div class="form-group">
									<label class="col-sm-2 control-label required-control"><spring:message code="water.ReceiptNo" text="Receipt No." /></label>
									<div class="col-sm-2">
										<form:input path="csmrInfo.receiptNo" class="form-control" onblur="getReceiptData()" type="text" id="receiptId" maxlength="15" disabled="${command.viewMode eq 'Y' ? true : false }" />
									</div>
									<label class="col-sm-2 control-label required-control"><spring:message code="water.SD.ofConnection" text="SD of Connection" /></label>
									<div class="col-sm-2">
										<form:input path="csmrInfo.securityDeposit" class="form-control hasNumber format" onblur="checkAmount()" type="text" id="sdAmount" maxlength="15" disabled="${command.viewMode eq 'Y' ? true : false }" />
									</div>
										<label class="col-sm-2 control-label"><spring:message code="water.Out.OfReceiptAmount" text="Out Of Receipt Amount" /></label>
									<div class="col-sm-2">
										<form:input path="" class="form-control" onblur="" type="text" id="recptAmnt" maxlength="15" readonly="true" />
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>

				<div class="text-center padding-top-20">
					<form:button type="button" class="btn btn-blue-2" onclick="saveAndAddCCN(this)" id="submitdiv">
						<spring:message code="water.AddOneMoreCCN" text="Add One More CCN" />
					</form:button>

					<form:button type="button" class="btn btn-blue-2" onclick="saveOrUpdate(this)" id="submitdiv">
						<spring:message code="water.btn.submit" />
					</form:button>
					<input type="button" class="btn btn-danger" onclick="window.location.href='CcnMasterEntry.html'" value="<spring:message code="water.btn.cancel"/>" />
				</div>
			</form:form>
		</div>
	</div>
</div>
