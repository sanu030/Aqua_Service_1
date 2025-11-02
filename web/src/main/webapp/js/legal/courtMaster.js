$(document).ready(function() {
	
	/*$(function() {
		$('.datetimepicker3').timepicker();
	});*/
	
	$(function() {
		$('.datetimepicker3').timepicker();
	});
	
	/*$(".datepicker").datepicker({
			dateFormat : 'dd/mm/yy',
			changeMonth : true,
			changeYear : true,
			maxDate : '0'
		});*/

	$("#id_courtmasterform").validate({
		onkeyup : function(element) {
			this.element(element);
			console.log('onkeyup fired');
		},
		onfocusout : function(element) {
			this.element(element);
			console.log('onfocusout fired');
		}
	});
	
	$("#id_courtMasterTbl").dataTable(
			{
				"oLanguage" : {
					"sSearch" : ""
				},
				"aLengthMenu" : [ [ 5, 10, 15, -1 ],
						[ 5, 10, 15, "All" ] ],
				"iDisplayLength" : 5,
				"bInfo" : true,
				"lengthChange" : true
			});
	
});



function openAddCourtMaster(formUrl,actionParam, mode) {
	var divName = '.content-page';
	var requestData = {
			"mode":mode,
	};
	var ajaxResponse = doAjaxLoading(formUrl + '?' + actionParam, requestData, 'html',
			divName);
	$(divName).removeClass('ajaxloader');
	$(divName).html(ajaxResponse);
	prepareTags();

}

function modifyCourt(court_id,formUrl,actionParam, mode){
	
	var divName = '.content-page';
	var requestData = {
			"mode":mode,
			"id":court_id
	};
	var ajaxResponse = doAjaxLoading(formUrl + '?' + actionParam, requestData, 'html',
			divName);
	$(divName).removeClass('ajaxloader');
	$(divName).html(ajaxResponse);
	prepareTags();
	
}

function confirmToProceed(element) {

	
	var errorList = [];
	errorList = ValidateCourtMaster(errorList);
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);	
	} else {
		return saveOrUpdateForm(element,getLocalMessage('lgl.saveCourtMaster'), 'CourtMaster.html', 'saveform');
	}
	
}

function ValidateCourtMaster(errorList) {
	
	var crtType = $("#crtType").val();
	var crtName = $("#crtName").val();
	var crtStartTime = $("#crtStartTime").val();
	var crtEndTime = $("#crtEndTime").val();
	var crtPhoneNo = $("#crtPhoneNo").val();
	var crtEmailId = $("#crtEmailId").val();
	var crtAddress = $("#crtAddress").val();
	if(crtType=="0"||crtType==null)
		errorList.push(getLocalMessage("lgl.validation.crttype"));
	if(crtName==""||crtName==null)
		errorList.push(getLocalMessage("lgl.validation.crtname"));
	if(crtStartTime==""||crtStartTime==null)
		errorList.push(getLocalMessage("lgl.validation.crtstarttime"));
	if(crtEndTime==""||crtEndTime==null)
		errorList.push(getLocalMessage("lgl.validation.crtendtime"));
	if(crtPhoneNo==""||crtPhoneNo==null)
		errorList.push(getLocalMessage("lgl.validation.crtphoneno"));
	if(crtAddress==""||crtAddress==null)
		errorList.push(getLocalMessage("lgl.validation.crtaddress"));
	return errorList;
	
}

function resetForm(){
	openAddAdvocateMaster('CourtMaster.html', 'AddCourtMaster', 'C');
}
