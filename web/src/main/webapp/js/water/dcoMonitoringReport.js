$(document).ready(function() {

	$("#locationId").val();
	$("#binderId").val();

});
function searchBirtForm(obj) {
	
	var errorList = [];
	var locId = $("#locationId").val();
	var binder=$("#binderId").val();
	
	
	if (locId == null || locId == "0" || locId == "") {
	
		errorList.push(getLocalMessage("Water.validation.Ward"));
	}
	
	if (binder == null || binder == "0" || binder == "") {
		errorList.push(getLocalMessage("water.validation.binder"));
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
     var requestData = "&locId=" + locId+ "&binder=" + binder;
		var URL = 'dcoMonitoringReport.html?getDcoMonitoringReport';
		var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
		window.open(returnData, '_blank');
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


		
		
	
