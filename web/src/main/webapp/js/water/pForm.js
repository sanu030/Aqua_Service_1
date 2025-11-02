function getPFormDetails(element) {
	
	var idnNumber = $('#idnNumber').val();
	var errorList = [];
	errorList = validateForm(errorList);
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		var URL = 'PForm.html?getPFormDetails';
		var requestData = {
			'idnNumber' : idnNumber
		}
		var divName = '.content-page';
		var ajaxResponse = doAjaxLoading(URL, requestData, 'html', divName);
		$(divName).removeClass('ajaxloader');
		$(divName).html(ajaxResponse);
		$('#idnNumber').val(idnNumber);
		prepareTags();
		/*$("#errorDiv").show();
		displayErrorsOnPage(errorList);*/
	}
}

function validateForm(errorList) {
	var idnNumber = $('#idnNumber').val();
	if (idnNumber == null || idnNumber == "0" || idnNumber == "") {
		errorList.push(getLocalMessage("Please Enter IDN Number"));
	}
	return errorList;
}
function viewPForm(processFourId, ccnCategoryTypeCode) {
	
	var requestData = {
		'processFourId' : processFourId,
		'ccnCategoryTypeCode' : ccnCategoryTypeCode
	}
	var URL = 'PForm.html?generatePFormReport';
	var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
	window.open(returnData, '_blank');
}
