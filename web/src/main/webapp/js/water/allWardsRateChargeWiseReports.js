
$(document).ready(function() {
	
	$("#date").hide();
	$("#finYear1").hide();
	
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
	var frmDate = $("#csFromdt").val();
	var toDate = $("#csTodt").val();
	var fyId=$("#finYear").val();
	
	if(reportType=='AWRD' || reportType=='AWRC')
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
	
	if (fyId == 0 || fyId=="" ||fyId==null ) { 
		errorList.push(getLocalMessage("Water.validation.fyId"));
	}
	
	if(fyId!=null&&fyId!=0&&fyId!=""){
		var years = $("#finYear option:selected").attr("code").trim();
		var parts = years.split("-");
		var fYearStartDate = new Date(parts[0], 3, 1);
		var fYearEndDate = new Date(parts[1], 2, 31);
		if (process(frmDate) < fYearStartDate
				|| process(frmDate) > fYearEndDate
				|| process(toDate) < fYearStartDate
				|| process(toDate) > fYearEndDate) {
			errorList.push(getLocalMessage('report.validation.faYear.range'));
		}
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
	
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		$("#errorDiv").hide();
		
		 var requestData ="&reportType="+reportType;
		 var URL = 'AllWardsRateChargeReports.html?GetAllWardsRateChargeReports&frmDate=' + frmDate + "&toDate=" + toDate;
	     var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
	     window.open(returnData,'_blank' ); 
		
		
		
	}

}

function showDate() {
	
	var reportType = $("#reportType").val();
	
		if(reportType=='AWRD' || reportType=='AWRC' )
		{
			$("#date").show();
			$("#finYear1").show();
		}
		else
		{
			$("#date").hide();
			$("#finYear1").hide();
		}
			
}

