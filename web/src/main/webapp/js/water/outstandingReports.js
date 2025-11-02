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

});

function searchForm(obj) {
	
	var errorList = [];
	var reportType = $("#reportType").val();
	var locId=$("#locationId").val();
	var frmDate = $("#csFromdt").val();
	var toDate = $("#csTodt").val();

	
/*    if(reportType == "AWFD" )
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
 	
 	if (reportType == "" || reportType == null || reportType == 0) {
 		errorList.push(getLocalMessage("Water.validation.report_type"));
 	}
 	
    }	*/
	
	
	if(locId==-1)
{
		locId=0;	
}

	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		$("#errorDiv").hide();
		
		 var requestData ="&reportType="+reportType+"&locId="+locId+"&frmDate="+ frmDate + "&toDate=" + toDate;
		 var URL = 'Outstanding.html?GetOutstandingReport';
	     var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
	     window.open(returnData,'_blank' ); 
		
		
		
	}

}

function compareDate(date) {
	
	var parts = date.split("/");
	return new Date(parts[2], parts[1] - 1, parts[0]);

}

function showDate() {
	
	var reportType = $("#reportType").val();
	if (reportType == "AWFD") {
		$('#l_date').hide();
		$('#date').show();
	}
	else   {
		$('#date').hide();
		$('#l_date').hide();
	} 
	
}



