$(document).ready(function() {
	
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
	
	document.querySelectorAll(".format").forEach(function(amount) {
		var sdAmount = parseFloat(amount.value);
		if (!isNaN(sdAmount)) {
			amount.value = sdAmount.toFixed(0);
		} else {
			amount.value = '';
		}
	});
	
});

function meterOwnershipCheck(errorList){
	
	var meterOwnerShipValidation =$('#meterOwnerShip option:selected').attr('code');
     if(meterOwnerShipValidation==="A" && meterOwnerShipValidation !==undefined){
    
			var meterMakeValidation= $('#meterMake option:selected').attr('code');
			if(meterMakeValidation !== null && meterMakeValidation !== undefined){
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
		if ($("#mmMeterSizeId").val() != "0" && mmMeterSizeId !== undefined && $("#csCcnSize").val() != "0") {
			var requestData = {
				"meterSize" : mmMeterSizeId,
				"csCcnSize" : csCcnSize,
			};
			var URL = 'ComplianceCertificate.html?validateMeterSizeOrConnSize';
			var ajaxResponse = __doAjaxRequest(URL, 'POST', requestData, false,
					'json');

			if (!ajaxResponse) {
				errorList.push("Please select correct Meter size");
			}
		}
	} 
	return errorList;
}
function saveOldCompliance(element) {
	return saveOrUpdateForm(element,"Your application for new Water connection saved successfully!", 'AdminHome.html', 'saveOldComplianceCertificate');
}
function SendSmsEmail(element) {
	var errorList = [];
	validateRejectionRemark(errorList);	
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else{
    return saveOrUpdateForm(element,"Your application for new Water connection saved successfully!", 'AdminHome.html', 'sendSmsEmail');
	}
}
function addUnmetered() {
	addTableEntry('table_unmetered', 'unmetered');
}
function addMetered() {
	addTableEntryMetered('table_metered', 'metered');
}
function addProUnmetered() {
	addTableEntry('table_ProUnmetered', 'proUnmetered');
}
function addDisConUnmetered() {
	addTableEntry('table_DisConUnmetered', 'disConUnmetered');
}
function addDisConMetered() {
	addTableEntryMetered('table_DisConMetered', 'disConMetered');
}
function addConnEntry() {
	addTableEntry('table_ConnEntry', 'connEntry');
}
function addCutOffEntry() {
	addTableEntry('table_CutOffEntry', 'cutOffEntry');
}

function setRejectonRemark(){
	$("#compRejectionRemarks tbody tr").each(function(i) {
		if ($("#condNo" + (i+1)).val() == 'Y') {
			$("#condNo" + (i+1)).prop('checked', true);
		} else if ($("#condNo" + (i+1)).val() == 'N') {
			$("#condNo" + (i+1)).prop('checked', false);
		}
	});
}

function addTableEntry(table_id, rowId) {
	var content = $("#" + table_id).find('tr:eq(2)').clone();
	content.find("select").val('0');
	content.find("input:text").val('');
	$("#" + table_id).append(content);
	reOrderTableIdSequence(table_id, rowId);
}

function removeUnmetered(index) {
	removeConnection('table_unmetered', 'unmetered' + index);
}
function removeMetered(index) {
	removeConnectionMetered('table_metered', 'metered' + index);
}
function removeProUnmetered(index) {
	removeConnection('table_ProUnmetered', 'proUnmetered' + index);
}
function removeDisConUnmetered(index) {
	removeConnection('table_DisConUnmetered', 'disConUnmetered' + index);
}
function removeDisConMetered(index) {
	removeConnectionMetered('table_DisConMetered', 'disConMetered' + index);
}
function removeConnEntry(index) {
	removeConnection('table_ConnEntry', 'connEntry' + index);
}
function removeCutOffEntry(index) {
	removeConnection('table_CutOffEntry', 'cutOffEntry' + index);
}

function removeConnection(table_id, rowClass) {
	// $(".datepicker").datepicker("destroy");
	var tableSize = $('#' + table_id + ' tr').size();
	
	if (tableSize > 3) {
		$("." + rowClass).remove();
		var rowIndex = rowClass.replace(/\D/g, '');
		var rowId = rowClass.replace(/\d+/g, '');
		var lastDeletedRowIndex=tableSize-3; // exclude table header,column name

		var data = {
			"deletedRowId" : rowId,
			"deletedRowIndex" : lastDeletedRowIndex
		};
		var URL = 'ComplianceCertificate.html?deletedRow';
		var returnData = __doAjaxRequest(URL, 'POST', data, false);

		reOrderTableIdSequence(table_id, rowId);
	} else {
		var msg = "can not remove";
		showErrormsgboxTitle(msg);
	}
	/*
	 * $('.datepicker').datepicker({ dateFormat : 'dd/mm/yy', changeMonth :
	 * true, changeYear : true });
	 */
}

function reOrderTableIdSequence(tableId, rowId) {
	var noOfTds;
	var type = [];
	var name = [];
	var id = [];
	var text;
	var hidden;
	var select;
	// Extracting all the inputs present in first Row
	var allInputs = $("#" + tableId + " tbody tr:first").find(":input");
	noOfTds = allInputs.length;
	for (var td = 0, l = noOfTds; td < l; td++) {
		type[td] = allInputs[td].type;
		name[td] = allInputs[td].name;
		id[td] = allInputs[td].id;
	}

	// reorder the Table-Elements
	$("#" + tableId + " tbody tr").each(function(i) {
		text = 0;
		hidden = 0;
		textarea = 0;
		select=0;
		$(this).attr("class", rowId + (i));
		$(this).find(".btn-danger").attr("onclick", "removeConnection('" + tableId + "','" + rowId + (i) + "')");
		for (var flowTd = 0; flowTd <= noOfTds; flowTd++) {
			if (type[flowTd] == 'text') {

				$(this).find("input:text:eq(" + text + ")").attr("id", id[flowTd].replace(/[^a-zA-Z]/g, i)).attr("name", name[flowTd].replace(/[^a-zA-Z\[\]\.\$]/g, i));

				if (text == 0) {
					var num = "#" + id[flowTd].replace(/[^a-zA-Z]/g, '');
					$("" + num + "" + i).val(i + 1);
				}
				text++;
			}
			if (type[flowTd] == 'select-one') {
				$(this).find("select:eq(" + select + ")").attr("id", id[flowTd].replace(/[^a-zA-Z]/g, i)).attr("name", name[flowTd].replace(/[^a-zA-Z\[\]\.\_\$]/g, i));
				select++;

			}
			if (type[flowTd] == 'hidden') {
				$(this).find("input:hidden:eq(" + hidden + ")").attr("id", id[flowTd].replace(/[^a-zA-Z]/g, i)).attr("name", name[flowTd].replace(/[^a-zA-Z\[\]\.\_\$]/g, i)).attr("value",'N');
				hidden++;
			}

			if (type[flowTd] == 'textarea') {
				$(this).find("textarea:eq(" + textarea + ")").attr("id", id[flowTd].replace(/[^a-zA-Z]/g, i)).attr("name", name[flowTd].replace(/[^a-zA-Z\[\]\.\_\$]/g, i));
				textarea++;
			}
		}
	});	

}



function getConnectionDetails(i, tableId) {
	var csCcn = $("#" + tableId + "CcnNo" + i).val();
	if (csCcn = !"" && csCcn != undefined) {
		var requestData = {
			"csCcn" : $("#" + tableId + "CcnNo" + i).val()
		};
		var URL = 'ComplianceCertificate.html?fetchConSizenMeterSize';
		var ajaxResponse = __doAjaxRequest(URL, 'POST', requestData, false, 'json');
		if (ajaxResponse) {
			var result = ajaxResponse[0];
			if (result != undefined && result != null) {
				var cnSize = result[0];
				var mtrSize = result[1];
				$("#" + tableId + "CnSize" + i).val(cnSize);
				$("#" + tableId + "MeterSize" + i).val(mtrSize)
			}
		} else {
			var msg = "No Data Found";
			showErrormsgboxTitle(msg);
		}
	}
}


function reOrderTableIdSequenceMetered(tableId, rowId) {
	$("#" + tableId + " tbody tr").each(function(i) {
		var count = i + 1;
		$(this).closest("tr").attr("class", rowId+(i));
		$(this).find("input:text:eq(0)").attr("id", rowId + "SrNo" + (i)).attr("value", (count)).attr("text",count);
		$(this).find("input:text:eq(1)").attr("id", rowId + "CcnNo" + (i)).attr("name", "disConnMeteredConnList[" + (i) + "].ccnNo").attr("onblur", "getConnectionDetails(" + (i) + "," + rowId + ")");
		$(this).find("select:eq(0)").attr("id", rowId + "CnSize" + (i)).attr("name", "disConnMeteredConnList[" + (i) + "].CnSize");
		$(this).find("select:eq(1)").attr("id", rowId + "meterSize" + (i)).attr("name", "disConnMeteredConnList[" + (i) + "].meterSize");
		$(this).find("#delete" + rowId).attr("onclick", "remove" + rowId + "(" + (i) + ")");
		$(this).find("input:hidden:eq(0)").attr("id", rowId + "Deleted" + (i)).attr("name", "disConnMeteredConnList[" + (i) + "].isDeleted").attr("value", "N");
		$(this).find(".btn-danger").attr("onclick", "removeConnectionMetered('" + tableId + "','" + rowId + (i) + "')");
	});
	$('.datepicker').datepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		changeYear : true
	});
}

function addTableEntryMetered(table_id, rowId) {
	var content = $("#" + table_id).find('tr:eq(2)').clone();
	content.find("select").val('0');
	content.find("input:text").val('');
	$("#" + table_id).append(content);
	reOrderTableIdSequenceMetered(table_id, rowId);
}

function removeConnectionMetered(table_id, rowClass) {
	var tableSize = $('#' + table_id + ' tr').size();	
	if (tableSize > 3) {
		$("." + rowClass).remove();
		var rowIndex = rowClass.replace(/\D/g, '');
		var rowId = rowClass.replace(/\d+/g, '');
		var lastDeletedRowIndex=tableSize-3; // exclude table header,column name

		var data = {
			"deletedRowId" : rowId,
			"deletedRowIndex" : lastDeletedRowIndex
		};
		var URL = 'ComplianceCertificate.html?deletedRow';
		var returnData = __doAjaxRequest(URL, 'POST', data, false);
		reOrderTableIdSequenceMetered(table_id, rowId);
	} else {
		var msg = "can not remove";
		showErrormsgboxTitle(msg);
	}
}

function updateRejectionRemarkValue(){
	$("#compRejectionRemarks tbody tr").each(function(i) {
		if ($("#condNo" + (i+1)).is(':checked')) {			
			$("#condNo" + (i+1)).prop('checked', true).val('Y');
		}
		if (!$("#condNo" + (i+1)).is(':checked')) {
			$("#condNo" + (i+1)).prop('checked', true).val('N');
		}

	});
}


function opennewFormInCompliance() {
	var errorList = [];
	performValidation(errorList,'C');
	updateRejectionRemarkValue();
	errorList = meterOwnershipCheck(errorList);
	/*errorList = validateMeterSizeOrConnSize(errorList);*/
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);

	} else {
		var requestData = __serializeForm("#ComplianceCertificate");
		var URL = 'ComplianceCertificate.html?openNextPageDetail';
		var ajaxResponse = __doAjaxRequest(URL, 'POST', requestData, false);
		$("#multiForm").html(ajaxResponse);
	}
}

function performValidation(errorList ,flag){
	var waterRe = $("#waterRe").val();
	var csQuotaKl = $("#csQuotaKl").val();
	var csDisCap = $("#csDisCap").val();
	var csCcnStatus = $("#csCcnStatus").val();
	var binder = $("#binder").val();
	var folio = $("#folio").val();
	var fqID = $("#fqID").val();
	var csSecId = $("#csSecId").val();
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
	/*if (ccnStatType == "MA" || ccnStatType == "CP" || ccnStatType == "SB") {
		if ($("#ccnNUmberLink").val() == "") {
			if(!($('#ccnStatus option:selected').attr('code').startsWith("CP") && $("#billingRule").val()=="Fixed Bill as per month")){
			errorList.push("Please Enter Link CCN Number");
			}
		}
	}*/
	if (waterRe == "" || waterRe == null)
		errorList.push("Please Enter Water Requirement");
	if (csQuotaKl == "" || csQuotaKl == null)
		errorList.push("Please Enter C10 KL");
	if (csDisCap == "" || csDisCap == null)
		errorList.push("Please Enter Discharge Capacity");
	if (binder == "" || binder == "0")
		errorList.push("Please Select Binder");
	if (folio == "" || folio == null)
		errorList.push("Please Enter Folio");
	if (fqID == "" || fqID == "0")
		errorList.push("Please Select Frequency");
	if (csSecId == "" || csSecId == "0")
		errorList.push("Please Select Section Code");
	if (receiptId == "" || receiptId == null)
		errorList.push("Please Enter Receipt Number");
	if (sdAmount == "" || sdAmount == null)
		errorList.push("Please Enter SD of Connection");


	if (!($("#consType").val() == 'Construction')) {
		errorList = ValidateChecks(errorList);
	}
	if(flag == 'C'){
	errorList = validateMeter(errorList);
	}
	if ($("#billingRule").val() == "Concessional Rate") {
		if ($("#fromdate").val() === "" || $("#fromdate").val() === null || $("#fromdate").val() === undefined) {
			errorList.push("Please select the Subsidy Date");
		} else if ($("#fromdate").val() != "" && $('#csDate').val() != "") {
			errorList = validateDates(errorList);
		}
	}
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
	
function compareDate(date) {

	var parts = date.split("/");
	return new Date(parts[2], parts[1] - 1, parts[0]);

}
	
function openNewWaterConnectionForm(count){		
	var requestData = {
			"wingNo" : count
	}
	var URL = 'ComplianceCertificate.html?openPageDetail';
	var ajaxResponse = __doAjaxRequest(URL, 'POST', requestData, false);
	$("#multiForm").html(ajaxResponse);	
	$("#wingNo").val(count);
}

function submitComplianceForm(element) {	
	var errorList = [];
	var descision = $('input[name="workflowActionDto.decision"]:checked').val();
	if(descision != "FORWARD_TO_EMPLOYEE_FOR_REJECTION"){
	performValidation(errorList,'C');
	updateRejectionRemarkValue();
	errorList = meterOwnershipCheck(errorList);
	errorList = validateFolio(errorList);
	errorList = validateMeterManYear(errorList);
	/*errorList = validateMeterSizeOrConnSize(errorList);*/
	}else{
		validateRejectionRemark(errorList);
	}
	
	if(descision == '' || descision==undefined){
		errorList.push("Please Select Decision");
	}
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);

	} else {
		if(descision == "FORWARD_TO_EMPLOYEE_FOR_REJECTION"){			
			return saveOrUpdateForm(element,"Your application for new Water connection saved successfully!", 'AdminHome.html', 'rejectNProceedForward');
		}else{	
			return saveOrUpdateForm(element,"Your application for new Water connection saved successfully!", 'AdminHome.html', 'saveComplianceCertificate');
		}
	}

}


function validateRejectionRemark(errorList) {
	var count = 0;
	$("#compRejectionRemarks tbody tr").each(function(i) {
		if ($("#condNo" + (i+1)).is(':checked')) {
			count++
			if (i == 5) {
				var condTex = $("#text1").val();
				if (condTex == null || condTex == "") {
					errorList.push(getLocalMessage("Please Enter Text  In Condition No: ") + (i+1));
				}
			}
			$("#condNo" + (i+1)).prop('checked', true).val('Y');
		}
		if (!$("#condNo" + (i+1)).is(':checked')) {
			$("#condNo" + (i+1)).prop('checked', true).val('N');
		}

	});
	if (count == 0) {
		errorList.push(getLocalMessage("Please Select Atleast One Checkbox"));
	}
	return errorList;
}

function showPlumberDetails() {
	var plumid = $("#plumberName").val();
	if (plumid != '' && plumid > 0) {
		var requestData = {
			"plumberId" : plumid
		};
		var URL = 'ComplianceCertificate.html?fetchPlumberData';
		var returnData = __doAjaxRequest(URL, 'POST', requestData, false,'json');
		$.each(returnData, function(key, value) {
			$("#plumberEmailId").val(value);
		});
	}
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
