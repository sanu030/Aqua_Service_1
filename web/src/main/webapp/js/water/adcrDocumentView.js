function getDocuments(element) {
	
	var errorList = [];
	errorList = validateForm(errorList);
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		return getDocumentDetails();
	}
}

function validateForm(errorList) {
	
	var applicationNumber = $("#applicationNumber").val().trim();
	if (applicationNumber == null || applicationNumber == "0"
			|| applicationNumber == "") {
		errorList
				.push(getLocalMessage("Please Enter Valid Application Number"));
	}
	return errorList;
}

function getDocumentDetails() {
	
	var applicationNumber = $("#applicationNumber").val().trim();
	var requestData = {
		'applicationNumber' : applicationNumber
	}
	var URL = 'ADCRDocumentViewController.html?getDocumentDetails';
	var divName = '.content-page';
	var ajaxResponse = doAjaxLoading(URL, requestData, 'html', divName);
	$(divName).html(ajaxResponse);
	$("#applicationNumber").val(applicationNumber);
	prepareTags();
}
