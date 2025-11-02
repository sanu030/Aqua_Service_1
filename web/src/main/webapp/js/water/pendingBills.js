function searchForm(obj) {
	
	var errorList = [];
	var locId = $("#locationId").val();
	var fyid= $("#finYear").val();
	var cycleId = $("#cycleType").val();
	var freqType = $('#freqType').val();
	var binder=$("#binderId").val();
	var reportType=$("#reportType").val();
	
	if (locId == null || locId == "0" || locId == "") {
	
		errorList.push(getLocalMessage("Water.validation.Ward"));
	}
	
	if (fyid == null || fyid == "0" || fyid == "") {
		errorList.push(getLocalMessage("Water.validation.fyId"));
	}
	
	if (binder == null || binder == "0" || binder == "") {
		errorList.push(getLocalMessage("water.validation.binder"));
	}
	
	if (cycleId == null || cycleId == "0" || cycleId == "") {
		errorList.push(getLocalMessage("wwater.cycleId.select"));
	}
	
	if (freqType == null || freqType == "0" || freqType == "") {
		errorList.push(getLocalMessage("water.validation.Frequency"));
	}
	
	if (reportType == null || reportType == "0" || reportType == "") {
		errorList.push(getLocalMessage("Water.validation.report_type"));
	}
	
	if (binder == -1)
    {
		binder=0;
    }
	
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} 
	else 
	{
		var requestData ="&locId=" + locId + "&fyid=" + fyid + "&binder=" + binder + "&cycleId=" + cycleId + "&freqType=" + freqType + "&reportType=" + reportType;
		var URL = 'PendingBills.html?getPendingBillsReport';
        var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
        window.open(returnData,'_blank' );
	   
	}
}

function getBinderData() {

	$('.error-div').hide();
	$("#binderId").text('');
	$("#binderId").html('');
	var locId = $('#locationId').val();
	var requestData = "locationId=" + locId;
	
		
	
	if ($('#locationId').val() > 0) {
		var url = "PendingBills.html?BinderList";
		var returnData = __doAjaxRequest(url, 'post', requestData, false,
				'');
		$('#binderId').append(
				$("<option></option>").attr("value", 0).text(
						"Select Binder"));
		
		$('#binderId').append(
				$("<option></option>").attr("value", -1).text(
						"ALL"));
		
		if (returnData != "") {
			$.each(returnData, function(index, value) {
				$('#binderId').append(
						$("<option></option>")
								.attr("value", value.lookUpId).text(
										value.lookUpCode));
			});
		}
		$("#binderId").trigger("chosen:updated");
	}
}

function getFreqTypeData() {

	var freqId = $("#freqType").val();
	var requestUrl = "PendingBills.html?getFreqTypeDetail";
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
		
		
	
