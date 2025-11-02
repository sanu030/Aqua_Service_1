function printDiv(divName) {
	var printContents = document.getElementById(divName).innerHTML;
	var originalContents = document.body.innerHTML;
	document.body.innerHTML = printContents;
	window.print();
	document.body.innerHTML = originalContents;
}

function searchNewWaterConnection() {
	var errorList = [];
	var ccnNumber = $('#ccnNumber').val();
	var idnNumber = $('#idnNumber').val();

	if (ccnNumber != "" || idnNumber != "") {
		var ccnregexPattern = /^[a-zA-Z @.$#*]{3}\d{7}$/;
		var appId = /^\d{12}$/;

		if (ccnNumber != "" && !ccnregexPattern.test(ccnNumber)) {
			errorList.push("Enter valid CCN Number");
		}
		if (idnNumber != "" && !appId.test(idnNumber)) {
			errorList.push("Enter valid IDN Number");
		}
	}
	if (errorList.length == 0) {
		var divName = '.content-page';
		var requestData = {
			"idnNumber" : idnNumber,
			"ccnNumber" : ccnNumber
		};

		var ajaxResponse = doAjaxLoading('NewWaterProcessPrint.html?SearchConnection', requestData, 'html', divName);
		$(divName).removeClass('ajaxloader');
		$(divName).html(ajaxResponse);
		prepareTags();
		$('#ccnNumber').val(ccnNumber);
		$('#idnNumber').val(idnNumber);
		if ($("#error").val() != null && $("#error").val() != "") {
			errorList.push($("#error").val());
			$("#errorDiv").show();
			displayErrorsOnPage(errorList);
		}
/*
		 * var listSize = $('#listSize').val();
		 * if (listSize == "0") {
		 * errorList.push(getLocalMessage("receivable.demand.entry.validation.no.record.found") +
		 * refNumber); }
		 * 
		 */
	}
	/*
	 * } else {
	 * errorList.push(getLocalMessage("receivable.demand.entry.ref.idn.ccn.validation")); }
	 */
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	}
}

function adcrView() {
	var appId = $('#appId').val();
	var requestData = {
		'applicationNumber' : appId
	}
	var returnData = __doAjaxRequest('ADCRDocumentViewController.html?getDocumentDetails', 'POST', requestData, false, 'html');
	openPopupWithResponse(returnData);
}
function viewProcessesData(processName) {
	var requestData = {};
	var URL = 'NewWaterProcessPrint.html?' + processName;
	var ajaxResponse = __doAjaxRequest(URL, 'POST', requestData, false);
	$("#viewProcessDiv").html(ajaxResponse);
}

function openProcessFourForm() {
	var requestData = __serializeForm("#ProcessFour");
	var URL = 'NewWaterProcessPrint.html?openNextPageDetail';
	var ajaxResponse = __doAjaxRequest(URL, 'POST', requestData, false);
	$("#viewProcessDiv").html(ajaxResponse);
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

function openNewWaterConnectionFormView(count) {
	var requestData = {
		"wingNo" : count
	}
	var URL = 'NewWaterProcessPrint.html?openPageDetail';
	var ajaxResponse = __doAjaxRequest(URL, 'POST', requestData, false);
	$("#multiForm").html(ajaxResponse);
	$("#wingNo").val(count);
}

function view270AForm() {
	var requestData = {}
	var URL = 'NewWaterProcessPrint.html?generate270AForm';
	var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
	window.open(returnData, '_blank');
}

function viewForm32(csId) {

	var requestData = {
		'csId' : csId
	}
	var URL = 'NewWaterProcessPrint.html?generateForm32';
	var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
	window.open(returnData, '_blank');
}

function viewFpLetter(idnId) {
	window.open("NewWaterProcessPrint.html?generateFPLetter&idnId=" + idnId, "_blank");
}

function viewPForm(processFourId, ccnCategoryTypeCode) {

	var requestData = {
		'processFourId' : processFourId,
		'ccnCategoryTypeCode' : ccnCategoryTypeCode
	}
	var URL = 'NewWaterProcessPrint.html?generatePFormReport';
	var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
	window.open(returnData, '_blank');
}