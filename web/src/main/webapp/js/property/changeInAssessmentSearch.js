function SearchButton(element) {
	var theForm	=	'#changeAssessmentSearch';
	var requestData = {};
	requestData = __serializeForm(theForm);

	var ajaxResponse = __doAjaxRequest(
			'ChangeInAssessmentForm.html?displayChangeInAssessmentForm', 'POST',
			requestData, false, 'html');
	
	// for Assessment Type  
	if(($('option:selected', $("#selectedAssType")).attr('code')) == 'C'){
	$(".dataDiv").html(ajaxResponse);
	}
	$("#dataDiv").html(ajaxResponse);
	return false;
	
}

function ValidateInfoDetails(errorList){

	if ($("#proertyNo").val() == "" && $("#oldPid").val() == "") {
		errorList.push(getLocalMessage("property.changeInAss"));
	}
	return errorList;
}