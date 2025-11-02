$(document).ready(function() {
	$('#reportType').val();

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

function searchGraphForm(obj) {

	var errorList = [];

	var reports = $("#reportType").val();
	var frmDate = $("#csFromdt").val();
	var toDate = $("#csTodt").val();
	var locId = $("#locationId").val();
	
	if (reports == "H") {
		if (reports == "" || reports == 0 || reports == undefined) {
			errorList.push(getLocalMessage("report.reportType"));
		}
		
		
			
		
	}
	
	
	else if (reports == "N") {

		if(locId==0 || locId == "" || locId == "")
		  {
			errorList.push(getLocalMessage("Water.validation.Ward"));
		  }
		
		if (reports == "" || reports == 0 || reports == undefined) {
			errorList.push(getLocalMessage("report.reportType"));
		}
			
		if(locId==-1)
		{
		locId=0;
		}
		
	}
	
	else if (reports == "M" || reports == "O"|| reports == "P"|| reports == "Q")
		{
		
		if (reports == "" || reports == 0 || reports == undefined) {
			errorList.push(getLocalMessage("report.reportType"));
		}
			
		
		if(locId==0 || locId == "" || locId == "")
		  {
			errorList.push(getLocalMessage("Water.validation.Ward"));
		  }
		
		if (frmDate == 0 || frmDate == "") {
			errorList.push(getLocalMessage("Water.validation.frmDate"));
		}
		if (toDate == 0 || toDate == "") {
			errorList.push(getLocalMessage("Water.validation.toDate"));
		}

		if ((compareDate(frmDate)) > compareDate(toDate)) {
			errorList.push(getLocalMessage("Water.validation.Date"));
		}

		if(locId==-1)
		{
		locId=0;
		}
		
		}
	else
		{
		
		if (reports == "" || reports == 0 || reports == undefined) {
			errorList.push(getLocalMessage("report.reportType"));
		}
			
		
		if (frmDate == 0 || frmDate == "") {
			errorList.push(getLocalMessage("Water.validation.frmDate"));
		}
		if (toDate == 0 || toDate == "") {
			errorList.push(getLocalMessage("Water.validation.toDate"));
		}

		if ((compareDate(frmDate)) > compareDate(toDate)) {
			errorList.push(getLocalMessage("Water.validation.Date"));
		}
		
		if(locId==-1)
		{
		locId=0;
		}
		}
	

	/* if (reports != 'S') { */
	
	

	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {

		var requestData = "&frmDate=" + frmDate + "&toDate=" + toDate + "&locId=" + locId
				+ "&reports=" + reports;
		/*
		 * if (reports == "S") { requestData = "&reports=" + reports; } else {
		 * requestData = "&frmDate=" + frmDate + "&toDate=" + toDate +
		 * "&reports=" + reports; }
		 */
		document.getElementById("search").disabled = true; // Disable button on
															// popup window Aqua
															// Slowness
		var URL = 'barGraphReport.html?GetBarGraphReport';
		var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
		if (returnData == "f") {
			errorList.push(getLocalMessage("water.val.report.finYear.date"));
			displayErrorsOnPage(errorList);
			document.getElementById("search").disabled = false; // Enable button
																// on close
																// window Aqua
																// Slowness
		} else {
			var curOpenWindow = window.open(returnData, '_blank');
			var timer = setInterval(function() {
				if (curOpenWindow.closed) {
					clearInterval(timer);
					document.getElementById("search").disabled = false; // Enable
																		// button
																		// on
																		// close
																		// window
																		// Aqua
																		// Slowness
				}
			}, 1000);
		}
	}
}
function compareDate(date) {

	var parts = date.split("/");
	return new Date(parts[2], parts[1] - 1, parts[0]);

}

function showReportType() {
	var reports = $("#reportType").val();

	if (reports == "H") {

		$("#graphReport").hide();
		$("#ward").hide();

	} else if (reports == "N") {

		$("#graphReport").hide();
		$("#ward").show();

	}
	
	else if (reports == "M" || reports == "O"|| reports == "P"|| reports == "Q")
		{
		$("#ward").show();
		$("#graphReport").show();
		}
	
	else{
		$("#graphReport").show();
		$("#ward").hide();
		
	}
	
	
		

}