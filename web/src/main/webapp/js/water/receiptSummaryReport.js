$(document).ready(function() {
	
	
	
	$('#csFromdt').datepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		changeYear : true
	});

	$("#csFromdt").keyup(function(e) {

		if (e.keyCode != 8) {
			if ($(this).val().length == 2) {
				$(this).val($(this).val() + "/");
			} else if ($(this).val().length == 5) {
				$(this).val($(this).val() + "/");
			}
		}
	});

	$('#csTodt').datepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		changeYear : true
	});

	$("#csTodt").keyup(function(e) {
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
	var frmDate = $("#csFromdt").val();
	var toDate = $("#csTodt").val();
	var locId = $("#locationId").val();
	var userId=$("#userId").val();
	
	
	if (frmDate == 0) {
		errorList.push(getLocalMessage("Water.validation.frmDate"));
	}
	if (toDate == 0) { 
		errorList.push(getLocalMessage("Water.validation.toDate"));
	}
	if (userId == 0) {
		errorList.push(getLocalMessage("Water.validation.userId"));
	}
	
	if(locId==0)
	{
		errorList.push(getLocalMessage("water.validation.ward"));
	}
	
	
	if(locId==-1)
	{
		locId=0;
	}


	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		$("#errorDiv").hide();
		var requestData ="&frmDate=" + frmDate + "&toDate=" + toDate + "&locId=" + locId +"&userId=" + userId;
		var URL = 'ReceiptSummary.html?getReceiptSummary';
        var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
        
		document.getElementById("search").disabled = true; //Disable button on popup window Aqua Slowness
		var curOpenWindow = window.open(returnData,'_blank');
		
			var timer = setInterval(function() {
				if(curOpenWindow.closed) {
					clearInterval(timer);
					document.getElementById("search").disabled = false; //Enable button on close window Aqua Slowness
				}
			}, 1000);
		
		
	}

}

function getUserList() {
	
	$('.error-div').hide();
	$("#userId").text('');
	$("#userId").html('');
	var locId = $('#locationId').val();
	var requestData = "locationId=" + locId;
	
		
	
	if ($('#locationId').val() > 0) {
		var url = "ReceiptSummary.html?getEmployeeData";
		var returnData = __doAjaxRequest(url, 'post', requestData, false,
				'');
		$('#userId').append(
				$("<option></option>").attr("value", 0).text(
						"Select User"));
		if (returnData != "") {
			$.each(returnData, function(index, value) {
				$('#userId').append(
						$("<option></option>").attr("value", value.empId).text(value.empname +" " +value.empmname + " " + value.emplname ));
			});
		}
		$("#userId").trigger("chosen:updated");
	}
}


