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
	var locId=$("#locationId").val();
	var fyId=$("#finYear").val();
	
	if (frmDate == 0 || frmDate=="" || frmDate==null ) {
		errorList.push(getLocalMessage("Water.validation.frmDate"));
	}
	if (toDate == 0 || toDate=="" || toDate==null) { 
		errorList.push(getLocalMessage("Water.validation.toDate"));
	}
	
	if (fyId == 0 || fyId=="" ||fyId==null ) { 
		errorList.push(getLocalMessage("Water.validation.fyId"));
	}
	
	if (locId == 0 || locId=="" || locId==null) { 
		errorList.push(getLocalMessage("Water.validation.Ward"));
	}
	
	if(locId==-1)
	{
		locId=0;
	}
	
    

	if ((compareDate(frmDate)) > compareDate(toDate)) {
		errorList.push(getLocalMessage("Water.validation.Date"));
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

	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		$("#errorDiv").hide();
		document.getElementById("search").disabled = false;
		var requestData ="&frmDate=" + frmDate+ "&toDate=" + toDate + "&fyId=" +fyId+ "&locId=" +locId;
		var URL = 'GroupcatDemand.html?getGroupcatwiseDemand';
        var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
		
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

function compareDate(date) {
	
	var parts = date.split("/");
	return new Date(parts[2], parts[1] - 1, parts[0]);

}

function process(date) {
	var parts = date.split("/");
	return new Date(parts[2], parts[1] - 1, parts[0]);
}