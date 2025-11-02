
function billReport(element) {
	
	
	var errorList = [];
	errorList = validateForm(errorList);
	if (errorList.length > 0) {
		displayErrorsOnPage(errorList);
	} else if (errorList.length == 0) {

		var locId = $('#locId').val();
		var finyear = $('#finYear').val();
		var cycleType = $('#cycleType').val();
		var freqType = $('#freqType').val();
		var binderNumber = $('#binderNumber').val();
		
		var requestData ="&locId="+ locId+ "&finyear="+ finyear+ "&cycleType="+ cycleType+ "&freqType="+ freqType + "&binderNumber=" + binderNumber;
		var URL = 'Aq1Report.html?getAq1Report';
		var returnData = __doAjaxRequest(URL, 'POST', requestData, false);

		document.getElementById("search").disabled = true; //Disable button on popup window Aqua Slowness
		var curOpenWindow = window.open(returnData,'_blank');
		var timer = setInterval(function() {
			if(curOpenWindow.closed) {
				clearInterval(timer);
				document.getElementById("search").disabled = false; //Enable button on close window Aqua Slowness
				//alert('closed');
			}
		}, 1000);
		

	}
}



function validateForm(errorList) {

		var locId = $('#locId').val();
		var finyear = $('#finYear').val();
		var cycleDisplay = $('#cycleType').val();
		var freqType = $('#freqType').val();
		var binderNumber = $('#binderNumber').val();
		if (locId == "" || locId == "0" || locId == null) {
			errorList.push(getLocalMessage('Select Location'));
		}
		if (finyear == "" || finyear == "0" || finyear == null) {
			errorList.push(getLocalMessage('Select Financial Year'));
		}
		if (freqType == "" || freqType == "0" || freqType == null) {
			errorList.push(getLocalMessage('Select Frequency'));
		} else {
			if (cycleDisplay == "" || cycleDisplay == "0"
					|| cycleDisplay == null) {
				errorList.push(getLocalMessage('Select Cycle'));
			}
		}
		if (binderNumber == "" || binderNumber == "0" || binderNumber == null) {
			errorList.push(getLocalMessage('Enter Binder Number'));
		}
	

	return errorList;
}

function getFreqTypeData() {

	var freqId = $("#freqType").val();
	var requestUrl = "Aq1Report.html?getFreqTypeDetail";
	var requestData = {
		"id" : freqId
	};
	var ajaxResponse = __doAjaxRequest(requestUrl, 'post', requestData, false,
			'json');
	$('#cycleType').html('');
	$('#cycleType').append(
			$("<option></option>").attr("value", 0).attr("code", 0).text(
					"select"));
	$.each(ajaxResponse, function(index, value) {
		$('#cycleType').append(
				$("<option></option>").attr("value", value.lookUpId).attr(
						"code", value.lookUpId).text(value.descLangFirst));
	});

	$('#cycleType').trigger('chosen:updated');
	if ($('#cycleId').val() != '' && $('#cycleId').val() != "0")
		$('#cycleType').val($('#cycleId').val());

}

