$(document).ready(function() {
$("#hearingTable").dataTable({
		"oLanguage" : {
			"sSearch" : ""
		},
		"aLengthMenu" : [ [ 5, 10, 15, -1 ], [ 5, 10, 15, "All" ] ],
		"iDisplayLength" : 5,
		"bInfo" : true,
		"lengthChange" : true
	});
});
function getData(id,mode) {
	var data = {
		"id":id,
		"mode":mode
	};
	var divName = '.content-page';
	var ajaxResponse = doAjaxLoading('HearingDate.html?EDIT', data, 'html',divName);
	$(divName).removeClass('ajaxloader');
	$(divName).html(ajaxResponse);
	prepareTags();
}

function addData() {
	
	$("#errorDiv").hide();
	var errorList = [];
	errorList = validateHearingDate(errorList);
	if (errorList.length == 0) {
		
		var id = '#hrStatus'+($('#hearingDateTable tbody tr').length -1)
		if($(id).find(":selected").attr('code') == "SH"){
			errorList
			.push($("#validStatus").val());
		}
		
		if (errorList.length == 0){
			addTableRow('hearingDateTable');
			
			var id = '#hrStatus'+($('#hearingDateTable tbody tr').length-1)
			$(id).val($('select option[code="SH"]').val()).attr("disabled",false);
		}
	} 
	
	if (errorList.length > 0) {
		$('#hearingDateTable').DataTable();
		displayErrorsOnPage(errorList);
		
	}
	return false;
}

function deleteData(obj, ids) {
	var totalWeight = 0;
	deleteTableRow('hearingDateTable', obj, ids);
	$('#hearingDateTable').DataTable().destroy();
	triggerTable();
}
function validateHearingDate(errorList){
	
	var caseEntryList=[];
	$(".hearingClass").each(function(i) {
		
		
		var hrDate = $("#hrDate"+i).val();
		var hrStatus = $("#hrStatus"+i).val();
		var hrPreparation = $("#hrPreparation"+i).val();
		
		var rowCount = i + 1;
		
		if (hrDate == "" || hrDate == null || hrDate == 'undefined') {
			errorList
			.push($("#validHrDate").val() + rowCount);
		}
		if (hrStatus == "0" || hrStatus == null || hrStatus == 'undefined') {
			errorList
			.push($("#validHrStatus").val() + rowCount);
		}	
		if (hrPreparation == "" || hrPreparation == null || hrPreparation == 'undefined') {
			errorList
			.push($("#validHrPreparation").val() + rowCount);
		}	
		
	});
	return errorList;
}


function saveData(element){
	var errorList = [];
	errorList = validateHearingDate(errorList);
	if (errorList.length == 0) {
		return saveOrUpdateForm(element, 'Hearing Date save sucessfully', 'HearingDate.html','saveform');
	}
	
	if (errorList.length > 0) {
		$('#hearingDateTable').DataTable();
		displayErrorsOnPage(errorList);
	}
	return false;
}