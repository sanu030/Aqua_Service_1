$(document).ready(function() {
	
	$('#trandt').datepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		changeYear : true
	});

	$("#trandt").keyup(function(e) {

		if (e.keyCode != 8) {
			if ($(this).val().length == 2) {
				$(this).val($(this).val() + "/");
			} else if ($(this).val().length == 5) {
				$(this).val($(this).val() + "/");
			}
		}
	});

	

});
function searchForm(obj) {
	
	var errorList = [];
	var trandate = $("#trandt").val();
	var locId = $("#locationId").val();
	var reportType=$("#reportType").val();
	var counter=$("#counter").val();
	
	if (trandate == 0) {
		errorList.push(getLocalMessage("Water.validation.tranDate"));
	}
	
	if(locId==0)
	{
		errorList.push(getLocalMessage("Water.validation.Ward"));
	}
	
	if(counter == "" || counter==null)
	{
		errorList.push(getLocalMessage("Water.validation.counter"));
	}
	
	if(reportType == "" || reportType==null || reportType==0) {
			errorList.push(getLocalMessage("Water.validation.shift"));
	}
	
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		$("#errorDiv").hide();
		var requestData ="&trandate=" + trandate + "&locId=" + locId + "&reportType=" + reportType + "&counter="+ counter;
		var URL = 'DailyCounterwiseCollection.html?getDailyCounterwiseCollectionReport';
        var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
		document.getElementById("search").disabled = true; //Disable button on popup window Aqua Slowness
		var curOpenWindow =window.open(returnData, "_blank");
		var timer = setInterval(function() {
			if(curOpenWindow.closed) {
				clearInterval(timer);
				document.getElementById("search").disabled = false; //Enable button on close window Aqua Slowness
				//alert('closed');
			}
		}, 1000);
		
		}

}

function getCounterList() {
	
	$('.error-div').hide();
	$("#counter").text('');
	$("#counter").html('');
	var locId = $('#locationId').val();
	var requestData = "locationId=" + locId;
	
		
	
	if ($('#locationId').val() > 0) {
		var url = "EmployeeMaster.html?counterList";
		var returnData = __doAjaxRequest(url, 'post', requestData, false,
				'');
		$('#counter').append(
				$("<option></option>").attr("value", 0).text(
						"Select Counter"));
		if (returnData != "") {
			$.each(returnData, function(index, value) {
				$('#counter').append(
						$("<option></option>")
								.attr("value", value.lookUpId).text(
										value.lookUpCode));
			});
		}
		$("#counter").trigger("chosen:updated");
	}
}
