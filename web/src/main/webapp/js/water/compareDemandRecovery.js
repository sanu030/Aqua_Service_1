$(document).ready(function() {
	$('#date').hide();
	$('#l_date').hide();
	
	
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
	
	$('#l_csFromdt').datepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		changeYear : true
	});

	$("#l_csFromdt").keyup(function(e) {

		if (e.keyCode != 8) {
			if ($(this).val().length == 2) {
				$(this).val($(this).val() + "/");
			} else if ($(this).val().length == 5) {
				$(this).val($(this).val() + "/");
			}
		}
	});

	$('#l_csTodt').datepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		changeYear : true
	});

	$("#l_csTodt").keyup(function(e) {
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
	var report_type = $("#reportType").val();
	var l_frmDate=$("#l_csFromdt").val();
    var l_todate=$("#l_csTodt").val();
    
    if(report_type == "CMDRR" || report_type == "CDRR" )
   {
    
	if (frmDate == 0) {
		errorList.push(getLocalMessage("Water.validation.frmDate"));
	}
	if (toDate == 0) {
		errorList.push(getLocalMessage("Water.validation.toDate"));
	}
	
	if ((compareDate(frmDate)) > compareDate(toDate)) {
		errorList.push(getLocalMessage("Water.validation.Date"));
	}
	
	if (report_type == "" || report_type == null || report_type == 0) {
		errorList.push(getLocalMessage("Water.validation.report_type"));
	}
	
   }
    
	if (report_type == "CMDRR") {
		   if (l_frmDate == 0 || l_frmDate == "" || l_frmDate == null ) {
				errorList.push(getLocalMessage("Water.validation.lastfrmDate"));
			}
			if (l_todate == 0 || l_todate == "" || l_todate == null) {
				errorList.push(getLocalMessage("Water.validation.lasttoDate"));
			}
			
			if ((compareDate(l_frmDate)) > compareDate(l_todate)) {
				errorList.push(getLocalMessage("Water.validation.lastDate"));
			}
			
			if (report_type == "" || report_type == null || report_type == 0) {
				errorList.push(getLocalMessage("Water.validation.report_type"));
			}
			
			
			
	}
	
	if (report_type == "" || report_type == null || report_type == 0) {
		errorList.push(getLocalMessage("Water.validation.report_type"));
	}
	

	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		
		
		$("#errorDiv").hide();
		var requestData ="&frmDate="+ frmDate + "&toDate=" + toDate + "&l_frmDate=" + l_frmDate + "&l_todate=" + l_todate + "&report_type="+ report_type;
		var URL = 'CompareDemandRecovery.html?getRecoveryDemand';
        var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
        
		document.getElementById("search").disabled = true; //Disable button on popup window Aqua Slowness
		var curOpenWindow =window.open(returnData,'_blank');
		var timer = setInterval(function() {
			if(curOpenWindow.closed) {
				clearInterval(timer);
				document.getElementById("search").disabled = false; //Enable button on close window Aqua Slowness
				//alert('closed');
			}
		}, 1000);
		
		

	}

}

function compareDate(date) {
	
	var parts = date.split("/");
	return new Date(parts[2], parts[1] - 1, parts[0]);

}

function showDate() {
	
	var reportType = $("#reportType").val();
	if (reportType == "CMDRR") {
		$('#l_date').show();
		$('#date').show();
	}
	else if (reportType == "WWSC") {
		$('#date').hide();
		$('#l_date').hide();
	} 
	else if (reportType == "CDRR") {
		$('#l_date').hide();
		$('#date').show();
	}
}
