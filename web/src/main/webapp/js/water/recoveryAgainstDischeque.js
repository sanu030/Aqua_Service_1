$(document).ready(function() {
/*	$('#csFromdt').datepicker({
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
	});*/

});

/*function setDateInCalender() {
	var fYear = $('option:selected', '#faYearid').attr('code').split("-");
	var syear = fYear[0];
	var endyear = fYear[1];
	var startDate = "01/04/" + syear;
	var endDate = "31/03/" + endyear;
	$(".datepicker").datepicker("destroy");
	$('.datepicker').datepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		changeYear : true,
		minDate : startDate,
		maxDate : endDate
	});
}*/
function searchForm(obj) {
	
	var errorList = [];
	/*var frmDate = $("#csFromdt").val();
	var toDate = $("#csTodt").val();*/
	var locId = $("#locationId").val();
	var reportType = $("#reportType").val();
	
	
	/*if (frmDate == 0) {
		errorList.push(getLocalMessage("Water.validation.frmDate"));
	}
	if (toDate == 0) { 
		errorList.push(getLocalMessage("Water.validation.toDate"));
	}*/
	if (reportType == 0 || reportType == "" || reportType == null) {
		errorList.push("select Report Type");
	}
	
	if(locId==0)
	{
		errorList.push(getLocalMessage("Water.validation.Ward"));
	}

	/*if ((compareDate(frmDate)) > compareDate(toDate)) {
		errorList.push(getLocalMessage("Water.validation.Date"));
	}*/
	
	if(locId==-1)
	{
		locId=0;
	}


	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		$("#errorDiv").hide();
		var requestData ="&reportType=" + reportType+ "&locId=" + locId;
		var URL = 'RecoveryAgainstDischeque.html?getRecoveryAgainstDischeque';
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

/*function compareDate(date) {
	
	var parts = date.split("/");
	return new Date(parts[2], parts[1] - 1, parts[0]);

}*/