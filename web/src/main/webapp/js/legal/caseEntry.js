$(document).ready(function() {
	$('#CaseEntryForm').validate({
		onkeyup : function(element) {
			this.element(element);
			console.log('onkeyup fired');
		},
		onfocusout : function(element) {
			this.element(element);
			console.log('onfocusout fired');
		}
	});

	$("#id_caseEntryTbl").dataTable({
		"oLanguage" : {
			"sSearch" : ""
		},
		"aLengthMenu" : [ [ 5, 10, 15, -1 ], [ 5, 10, 15, "All" ] ],
		"iDisplayLength" : 5,
		"bInfo" : true,
		"lengthChange" : true
	});
});

function Proceed(element) {
	
	var errorList = [];
	errorList = ValidateCaseEntry(errorList);
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);

	} else {
		$("#errorDiv").hide();
		return saveOrUpdateForm(element,
				getLocalMessage('lgl.saveCaseEntry'), 'CaseEntry.html',
		'saveform');
	}
}

function addEntryData() {
	
	$("#errorDiv").hide();
	var errorList = [];
	errorList = validatePlantiffEntryDetails(errorList);
	if (errorList.length == 0) {
		addTableRow('casePlantiffDetails');
	} else {
		$('#casePlantiffDetails').DataTable();
		displayErrorsOnPage(errorList);
	}
}

function searchCase(formUrl, actionParam) {
	if (!actionParam) {
		actionParam = "search";
	}
	var data = {	
    		
    	"cseSuitNo":$("#cseSuitNo").val(),
    	"cseDeptid":$("#cseSuitNo").val(),
    	"cseDate":$("#cseDate").val(),
    	"cseCatId":replaceZero($("#cseCatId").val()),
    	"cseTypId1":$("#cseTypId1").val(),
    	"cseTypId2":$("#cseTypId2").val(),
    	"crtId":$("#crtId").val(),
    		
	};
	var divName = '.content-page';
	var formUrl = "CaseEntry.html?searchCaseEntry";
	var ajaxResponse = doAjaxLoading(formUrl, data, 'html',divName);
	$('.content').removeClass('ajaxloader');		
	$(divName).html(ajaxResponse);
	prepareTags();
}


function deleteEntry(obj, ids) {
	var totalWeight = 0;
	deleteTableRow('casePlantiffDetails', obj, ids);
	$('#casePlantiffDetails').DataTable().destroy();
	triggerTable();
}

function addEntryData1(){
	
	$("#errorDiv").hide();
	var errorList = [];
	errorList = validateDefenderEntryDetails(errorList);
	if (errorList.length == 0) {
		addTableRow('caseDefenderDetails');
	} else {
		$('#caseDefenderDetails').DataTable();
		displayErrorsOnPage(errorList);
	}
}


function deleteEntry1(obj, ids){
	var totalWeight = 0;
	deleteTableRow('caseDefenderDetails', obj, ids);
	$('#caseDefenderDetails').DataTable().destroy();
	triggerTable();
}

function resetCaseEntry() {
	
	$("#postMethodForm").prop('action', '');
	$("#postMethodForm").prop('action', 'CaseEntry.html');
	$("#postMethodForm").submit();
	$('.error-div').hide();
}


function modifyCase(cseId, formUrl, actionParam, mode) {
	var divName = '.content-page';
	var requestData = {
			"mode" : mode,
			"id" : cseId
	};
	var ajaxResponse = doAjaxLoading(formUrl + '?' + actionParam, requestData,
			'html', divName);
	$(divName).removeClass('ajaxloader');
	$(divName).html(ajaxResponse);
	prepareTags();
};

function ValidateCaseEntry() {
	var errorList = [];

	var cseName = $("#cseName").val();  
	var cseSuitNo= $("#cseSuitNo").val();
	var cseDeptid = $("#cseDeptid").val();      
	var cseCatId = $("#cseCatId").val();        
	
	var csePeicDroa = $("#csePeicDroa").val();  
	var cseDate = $("#cseDate").val();          
	var cseEntryDt = $("#cseEntryDt").val();    
	
	var locId = $("#locId").val();               
	var cseMatdet1 = $("#cseMatdet1").val();                                  
	var cseRemarks = $("#cseRemarks").val();                                 
	var cseCaseStatusId = $("#cseCaseStatusId").val();  

	var info = '<li><i class="fa fa-exclamation-circle"></i> &nbsp;';

	if (cseName == "" || cseName == null || cseName == 'undefined')
		errorList.push(getLocalMessage("lgl.validation.cseName"));
	
	if (cseDeptid == "" || cseDeptid == null || cseDeptid == 'undefined')
		errorList.push(getLocalMessage("lgl.validation.cseDeptid"));
	
	if (cseSuitNo == "" || cseSuitNo == null || cseSuitNo == 'undefined')
		errorList.push(getLocalMessage("lgl.validation.cseSuitNo"));
	
	if (cseCatId == "" || cseCatId == null || cseCatId == 'undefined')
		errorList.push(getLocalMessage("lgl.validation.cseCatId"));
	
	if(csePeicDroa == "" || csePeicDroa == null || csePeicDroa == 'undefined')
		errorList.push(getLocalMessage("lgl.validation.csePeicDroa"));
	
	if(cseDate == "" || cseDate == null || cseDate == 'undefined')
		errorList.push(getLocalMessage("lgl.validation.cseDate"));
	
	if(cseEntryDt == "" || cseEntryDt == null || cseEntryDt == 'undefined')
		errorList.push(getLocalMessage("lgl.validation.cseEntryDt"));
	
	if(locId == "" || locId == null || locId == 'undefined')
		errorList.push(getLocalMessage("lgl.validation.locId"));
	
	if(cseMatdet1 == "" || cseMatdet1 == null || cseMatdet1 == 'undefined')
		errorList.push(getLocalMessage("lgl.validation.cseMatdet1"));
	
	if(cseRemarks == "" || cseRemarks == null || cseRemarks == 'undefined')
		errorList.push(getLocalMessage("lgl.validation.cseRemarks"));
		
	if(cseCaseStatusId == "" || cseCaseStatusId == null || cseCaseStatusId == 'undefined')	
		errorList.push(getLocalMessage("lgl.validation.cseCaseStatusId"));
		
	return errorList;
}

function validatePlantiffEntryDetails(errorList){
	
	var caseEntryList=[];
	$(".appendableClassP").each(function(i) {
		
		
		var csedNamePlantiff = $("#csedNamePlantiff"+i).val();
		var csedContactnoPlantiff = $("#csedContactnoPlantiff"+i).val();
		var csedEmailidPlantiff = $("#csedEmailidPlantiff"+i).val();
		var csedAddressPlantiff = $("#csedAddressPlantiff"+i).val();
		
		var rowCount = i + 1;
		
		if (csedNamePlantiff == "" || csedNamePlantiff == null || csedNamePlantiff == 'undefined') {
			errorList
			.push(getLocalMessage("lgl.validation.csedName.plantiff")
					+ rowCount);
		}
		if (csedContactnoPlantiff == "" || csedContactnoPlantiff == null || csedContactnoPlantiff == 'undefined') {
			errorList
			.push(getLocalMessage("lgl.validation.csedContactno.plantiff")
					+ rowCount);
		}	
		if (csedAddressPlantiff == "" || csedAddressPlantiff == null || csedAddressPlantiff == 'undefined') {
			errorList
			.push(getLocalMessage("lgl.validation.csedAddress.plantiff")
					+ rowCount);
		}	
		if (csedEmailidPlantiff == "" || csedEmailidPlantiff == null || csedEmailidPlantiff == 'undefined') {
			errorList
			.push(getLocalMessage("lgl.validation.csedEmailid.plantiff")
					+ rowCount);
		}
		
	});
	return errorList;
}

function validateDefenderEntryDetails(errorList){
	
	var caseEntryList=[];
	$(".appendableClassD").each(function(i) {
		

		var csedNameDefender = $("#csedNameDefender"+i).val();
		var csedContactnoDefender = $("#csedContactnoDefender"+i).val();
		var csedEmailidDefender = $("#csedEmailidDefender"+i).val();
		var csedAddressDefender = $("#csedAddressDefender"+i).val();

		var rowCount = i + 1;

		if(csedNameDefender == "" || csedNameDefender == null || csedNameDefender == 'undefined'){
			errorList.push(getLocalMessage("lgl.validation.csedName.defender")
					+ rowCount);
		}
		if (csedContactnoDefender == "" || csedContactnoDefender == null || csedContactnoDefender == 'undefined') {
			errorList
			.push(getLocalMessage("lgl.validation.csedContactno.defender")
					+ rowCount);
		}	
		if (csedAddressDefender == "" || csedAddressDefender == null || csedAddressDefender == 'undefined') {
			errorList
			.push(getLocalMessage("lgl.validation.csedAddress.defender")
					+ rowCount);
		}	
		if (csedEmailidDefender == "" || csedEmailidDefender == null || csedEmailidDefender == 'undefined') {
			errorList
			.push(getLocalMessage("lgl.validation.csedEmailid.defender")
					+ rowCount);
		}	

	});
	return errorList;
}
