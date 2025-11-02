$(document).ready(function() {
	
	
	
		$(".datepicker").datepicker({
			dateFormat : 'dd/mm/yy',
			changeMonth : true,
			changeYear : true,
			maxDate : '-0d',
			yearRange : "-100:-0"
		});
		
	$(".datepicker").keyup(function(e) {
		if (e.keyCode != 8) {
			if ($(this).val().length == 2) {
				$(this).val($(this).val() + "/");
			} else if ($(this).val().length == 5) {
				$(this).val($(this).val() + "/");
			}
		}
	});

	if (window.location.href.includes("OutstandingReport.html")) {
		$('.groupwise, #ward1, .ftdate, .month').hide();
		$('.outstanding, .fYear').show();
	} else {
		$('.groupwise').show();
		$('.outstanding , #ward1 , .month').hide();
	}

});

function groupWiseRecoveryReportPrint(formUrl, actionParam) {
	
	var reportType = $("#reportType").val();

	var errorList = [];
	errorList = validateForm(errorList, reportType);
	if (errorList.length > 0) {
		displayErrorsOnPage(errorList);
	} else if (errorList.length == 0) {
		var fromDate = $('#fromDate').val();
		var toDate = $('#toDate').val();
		var locId = $('#locId').val();
		var faYearId = $('#faYearid').val();
		
		if(locId==-1)
		{
			locId=0;	
		}
		
		var requestData ="&fromDate=" + fromDate+ "&toDate=" + toDate + "&locId=" + locId+ "&reportType=" + reportType;
		var URL = 'GroupWiseRecoveryReport.html?getGroupWiseRecoveryReport';
        var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
        
        
	    window.open(returnData,'_blank');
	s

		/*window
				.open(
						"GroupWiseRecoveryReport.html?getGroupWiseRecoveryReport&fromDate="
								+ fromDate + "&toDate=" + toDate + "&locId="
								+ locId + "&reportType=" + reportType
								+ "&faYearId=" + faYearId , "_blank");*/

		/* $("#postMethodForm").prop('action', 'GroupWiseRecoveryReport.html'); */
	}

}

function outStandingReportPrint(formUrl, actionParam) {
	var reportType = $("#reportType").val();
	var errorList = [];
	errorList = validateFormForOutStanding(errorList, reportType);
	if (errorList.length > 0) {
		displayErrorsOnPage(errorList);
	} else if (errorList.length == 0) {
		var faYearId = $('#faYearid').val();
		var month = $("#month option:selected").attr("code");
	
		window.open(formUrl + '?' + actionParam + "&reportType=" + reportType
				+ "&faYearId=" + faYearId + "&month=" + month, "_blank");
		/*window.open(formUrl + '?' + actionParam, "_blank");*/
	
	}

}

function showWard() {
	
	
	
	
	
		if (window.location.href.includes("OutstandingReport.html")) {
			
				$('.month').show();
			
		} 	
}
function validateFormForOutStanding(errorList, reportType) {
	var faYearId = $('#faYearid').val();
	var month = $('#month').val();
	if (faYearId == "0" || faYearId == "" || faYearId == null) {
		errorList.push(getLocalMessage('report.validation.faYear'));
	}
	if (reportType != "") {
		if (reportType == "AWCW" || reportType == "AWGC") {
			if (month == "0" || month == "" || month == null) {
				errorList.push(getLocalMessage('Select Month'));
			}
		}

	} else {
		errorList.push(getLocalMessage('Select Report Type'));
	}
	return errorList;
}

function validateForm(errorList, reportType) {

	var fromDate = $('#fromDate').val();
	if (fromDate == "0" || fromDate == "" || fromDate == null) {
		errorList.push(getLocalMessage('report.validation.fromDate'));
	}

	var toDate = $('#toDate').val();
	if (toDate == "0" || toDate == "" || toDate == null) {
		errorList.push(getLocalMessage('report.validation.toDate'));
	}

	if (process(toDate) < process(fromDate)) {
		errorList
				.push(getLocalMessage("report.validation.fromDate.less.toDate"));
	}

	if (reportType != "" ) {
		
			var locId = $('#locId').val();
			if (locId == "0" || locId == "" || locId == null) {
				errorList.push(getLocalMessage('report.validation.location'));
				
				}
			
			var faYearId = $('#faYearid').val();
			if (faYearId == "0" || faYearId == "" || faYearId == null) {
				errorList.push(getLocalMessage('report.validation.faYear'));
			}
			var years = $("#faYearid option:selected").attr("code").trim();
			var parts = years.split("-");
			var fYearStartDate = new Date(parts[0], 3, 1);
			var fYearEndDate = new Date(parts[1], 2, 31);
			if (process(fromDate) < fYearStartDate
					|| process(fromDate) > fYearEndDate
					|| process(toDate) < fYearStartDate
					|| process(toDate) > fYearEndDate) {
				errorList
						.push(getLocalMessage('report.validation.faYear.range'));
			}

		
	} else if(reportType != "" && reportType=="PCCR"){
		var locId = $('#locId').val();
		if (locId == "0" || locId == "" || locId == null) {
			errorList.push(getLocalMessage('report.validation.location'));
			
			}
		
		var faYearId = $('#faYearid').val(); 
		if (faYearId == "0" || faYearId == "" || faYearId == null) {
			errorList.push(getLocalMessage('report.validation.faYear'));
		}
		
		var currentFinYear = $("#faYearid option:selected").attr("code").trim();
		var years = (new Date()).getFullYear()+"-"+((new Date()).getFullYear()+1);
		
		if(currentFinYear!=years)
			{
			errorList.push(getLocalMessage('report.validation.current.faYear.range'));
			}
		
		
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
	else
		{
		errorList.push(getLocalMessage('Select Report Type'));
		}
	return errorList;
}

function process(date) {
	var parts = date.split("/");
	return new Date(parts[2], parts[1] - 1, parts[0]);
}

function back() {
	$("#postMethodForm").prop('action', 'GroupWiseRecoveryReport.html');
	$("#postMethodForm").submit();
}
