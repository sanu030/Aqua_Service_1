$(document).ready(function(e) {

	$(".datepicker").datepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		changeYear : true
	/*maxDate: '-0d',
	yearRange: "-100:-0"*/
	});

	if ($("#editValue").val() != 'Initiator') {
		$(".edit").each(function(i) {
			$("#" + this.id).prop("disabled", "disabled").trigger('chosen:updated');
		});
	}
	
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
		 } else {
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
});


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

function saveOrUpdate(element) {
	var errorList = [];	
	errorList=validateFormInfo(errorList);
	errorList = meterOwnershipCheck(errorList);
	errorList = validateMeterManYear(errorList);
	/*errorList = meterSizeOrccnSizeValidation(errorList)*/
	if (errorList.length == 0) {
		return saveOrUpdateForm(element, "Your application for new Water connection saved successfully!", 'AdminHome.html', 'saveform');
	} else {
		displayErrorsOnPage(errorList);
	}
}

function saveOrUpdateMeterMas(element) {
	var errorList = [];
	errorList=validateFormInfo(errorList);
	if (errorList.length == 0) {
		return saveOrUpdateForm(element, "Your application for new Water connection saved successfully!", 'AdminHome.html', 'saveEditMeterMaster');
	} else {
		displayErrorsOnPage(errorList);
	}
}

function process(date) {
	var parts = date.split("/");
	return new Date(parts[2], parts[1] - 1, parts[0]);
}

function changeCCNStatus() {
	var ccnStatusCode = $("#ccnStatus option:selected").attr("code").trim();
	if (ccnStatusCode == "MA") {
		$("#csCcnStatus").val("M");
	} else {
		$("#csCcnStatus").val(ccnStatusCode);
	}
}



function validateFormInfo(errorList) {

	var meterNo = $("#meterNo").val();
	var mmMeterSizeId = $("#mmMeterSizeId").val();
	var meterOwnerShip = $("#meterOwnerShip").val();
	var meterMake = $("#meterMake").val();
	var maxReading = $("#maxReading").val();

	if (meterNo == "" || meterNo == undefined || meterNo == 0) {
		errorList.push("Please enter meter no");
	}

	if (mmMeterSizeId == "" || mmMeterSizeId == undefined || mmMeterSizeId == 0) {
		errorList.push("Please select meter size");
	}

	if (meterOwnerShip == "" || meterOwnerShip == undefined || meterOwnerShip == 0) {
		errorList.push("please select meter ownership");
	}
	if (meterMake == "" || meterMake == undefined || meterMake == 0) {
		errorList.push("please select meter ownership");
	}
	if (maxReading == "0") {
		errorList.push("please Enter meter max Reading other than 0");
	}

	return errorList;
}


function getMeterDetails(){
	var csCcn = $("#csCcn").val();
	var divName = '.content-page';
	var requestData = {
		"csCcn" : csCcn
	};

	var ajaxResponse = doAjaxLoading('EditMeterMaster.html?getCcnMeterDetail', requestData, 'html', divName);
	$(divName).removeClass('ajaxloader');
	$(divName).html(ajaxResponse);
	
	if ($('#meterOwnerShip option:selected').attr('code') == "P"){
		$('#meterManYear').show();
	} else {
		$('#meterManYear').hide();
	}
	prepareTags();
}

function meterSizeValidation(){
  
	var errorList= [];
	
	/*errorList=meterSizeOrccnSizeValidation(errorList);*/

	if(errorList.length!=0){
		   displayErrorsOnPage(errorList);
			}else{
				$("#errorDiv").hide();
				
			}
}

function meterSizeOrccnSizeValidation(errorList){
	
	 
	 var meterSize= $('#mmMeterSizeId option:selected').attr('code'); 
     var csCcnNo=$("#csCcn").val();
	
	

		if (csCcnNo != "0") {
			var requestData = {
				"meterSize" : meterSize,
				"csCcnNo" : csCcnNo,
			};
			var URL = 'EditMeterMaster.html?meterSizeOrCcnSizeValidation';
			var ajaxResponse = __doAjaxRequest(URL, 'POST', requestData, false,
					'json');

			if (!ajaxResponse) {
				errorList.push("Please select correct meter size");
			}
		}
	
	return errorList;
	
}

function viewMeterMas(){
	var returnData = __doAjaxRequest(
			'EditMeterMaster.html?viewMeterMaster', 'POST', null,false, 'html');
	openPopupWithResponse(returnData);
	prepareTags();
}

function validateMaxReading(){
	var errorList = [];	
	var maxReading = $("#maxReading").val();
	
	if (maxReading == null || maxReading == "" || (maxReading !== null && parseInt(maxReading) == "0"))
		errorList.push("Please Enter Meter Max Reading other than 0");
	
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	}else{
		$("#errorDiv").hide();
	}
}

function validateMeterManYear(errorList) {
	if ($('#meterOwnerShip option:selected').attr('code') == "P") {
		var manufacturedId = $("#manufacturingYear").val();
		if (manufacturedId == 0 || manufacturedId == "" || manufacturedId == null) {
			errorList.push(getLocalMessage("Please Select Meter Manufacturing Year"));
		}
	}
	return errorList;
}