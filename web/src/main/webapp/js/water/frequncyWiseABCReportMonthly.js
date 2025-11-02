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
	var locId = $("#locationId").val();
	var fyId=$("#finYear").val();
	var reportType=$("#reportType").val();
	var month = $("#month option:selected").attr("code");
	var fromDate = $("#csFromdt").val();
	var toDate=$("#csTodt").val();
	
	
	if (fyId == 0 || fyId=="" ||fyId==null ) { 
		errorList.push(getLocalMessage("Water.validation.fyId"));
	}
	
	if (fromDate == 0) {
		errorList.push(getLocalMessage("Water.validation.frmDate"));
	}
	if (toDate == 0) { 
		errorList.push(getLocalMessage("Water.validation.toDate"));
	}
	
	if(locId==0)
	{
		errorList.push(getLocalMessage("Water.validation.Ward"));
	}
	
	if(reportType == "" || reportType==null || reportType==0) {
		errorList.push(getLocalMessage("Water.validation.report_type"));
	}

	 if ((compareDate(fromDate)) > compareDate(toDate)) {
			errorList.push(getLocalMessage("Water.validation.Date"));
		}
		
	
	if(locId==-1)
	{
		locId=0;
	}
	
	if(fyId!=null&&fyId!=0&&fyId!=""){
		var years = $("#finYear option:selected").attr("code").trim();
		var parts = years.split("-");
		var fYearStartDate = new Date(parts[0], 3, 1);
		var fYearEndDate = new Date(parts[1], 2, 31);
		if (process(fromDate) < fYearStartDate
				|| process(fromDate) > fYearEndDate
				|| process(toDate) < fYearStartDate
				|| process(toDate) > fYearEndDate) {
			errorList.push(getLocalMessage('report.validation.faYear.range'));
		}
		}


	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		$("#errorDiv").hide();
		var requestData ="&locId="+locId+"&fyId="+fyId+"&years="+years+"&reportType="+reportType+"&month="+month+"&fromDate="+fromDate+"&toDate="+toDate;
		var URL = 'FrequncywiseDemandMonthly.html?GetFrequncywiseDemandMonthly';
        var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
        window.open(returnData,'_blank' );
		
	}

}

function compareDate(date) {
	
	var parts = date.split("/");
	return new Date(parts[2], parts[1] - 1, parts[0]);

}

function process(date) {
	var parts = date.split("/");
	return new Date(parts[2], parts[1] - 1, parts[0]);
}