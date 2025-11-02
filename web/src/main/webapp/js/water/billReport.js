$(document).ready(function() {
	$('#ward1').hide();
	
	$('#showDiv').hide();
	$('#showDiv1').hide();
	$('#showDiv2').hide();
	$('.finYears').hide();
	$('#aq1').hide();
	$('#binderGroup').hide();
	
	prepareDateTag();
		
		$(".fromDatePicker").datepicker({
			dateFormat : 'dd/mm/yy',
			changeMonth : true,
			changeYear : true,
			maxDate : '-0d',
			yearRange : "-100:-0",
			
		});
		
		$(".toDatePicker").datepicker({
			dateFormat : 'dd/mm/yy',
			changeMonth : true,
			changeYear : true,
			maxDate : '-0d',
			yearRange : "-100:-0"
		});
		


		
});

function billReport(element) {
	
	var reportType = $("#reportType").val();
	var errorList = [];
	errorList = validateForm(errorList, reportType);
	if (errorList.length > 0) {
		displayErrorsOnPage(errorList);
	} else if (errorList.length == 0) {

		var locId = $('#locationId').val();
		var fromDate = $('#fromDate').val();
		var toDate = $('#toDate').val();
		var billApproved = $('#billApproved').val();
		//var finyear = $('#faYearid').val();
		var finyear = $('#finYear').val();
		var cycleDisplay = $('#cycleId').val();
		var cycleType = $('#cycleType').val();
		var freqType = $('#freqType').val();
		var binderNumber = $('#binderNumber').val();
		var binder=$("#binderId").val();
		var data = {
			"locId" : locId,
			"reportType" : reportType,
		};
		var curOpenWindow = document.getElementById("search").disabled = true; //Disable button on popup window Aqua Slowness
		window
				.open(
						"BillReport.html?getBillReports&locId="
								+ locId
								+ "&reportType="
								+ reportType
								+ "&fromDate="
								+ fromDate
								+ "&toDate="
								+ toDate
								+ "&billApproved="
								+ billApproved
								+ "&finyear="
								+ finyear
								+ "&cycleDisplay="
								+ cycleDisplay
								+ "&cycleType="
								+ cycleType
								+ "&freqType="
								+ freqType + "&binderNumber=" + binderNumber+"&binder="+binder,
						"_blank");
		var timer = setInterval(function() {
			if(curOpenWindow.closed) {
				clearInterval(timer);
				document.getElementById("search").disabled = false; //Enable button on close window Aqua Slowness
			}
		}, 1000);

	}
}

function getFrom(){
	
	//alert("1");
	//$( ".toDatePicker" ).datepicker( "setDate", $("#toDate").val($("#fromDate").val()) );
	$("#toDate").val($("#fromDate").val());
	getDateAfterFromDate();
   
}
function getDateAfterFromDate(){
	
	/*$( ".toDatePicker" ).datepicker("refresh");*/
	$(".toDatePicker").datepicker("destroy");
//	var todte=$("#toDate").val($("#fromDate").val());
	var date=$("#fromDate").val();
	$(".toDatePicker").datepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		changeYear : true,
		minDate : date,
		maxDate : '-0d',
		
	});
}
function showWard() {
	
	var reportType = $("#reportType").val();
	if (reportType == "BMCR" || reportType == "WAMCR") {
		$('#ward1').show();
		$('#showDiv').hide();
		$('#showDiv1').hide();
		$('#showDiv2').hide();
		$('.finYears').hide();
		$('#binderGroup').hide();
		$('#aq1').hide();
	}
	if (reportType == "RJXBILL") {
		$('#ward1').show();
		$('.finYears').show();
		$('#showDiv').show();
		$('#showDiv1').hide();
		$('#showDiv2').hide();
		$('#binderGroup').hide();
		$('#aq1').hide();
	}
	if (reportType == "EXPBILL") {
		$('#ward1').show();
		$('#showDiv1').hide();
		$('#showDiv').hide();
		$('#showDiv2').hide();
		$('#binderGroup').show();
//financial year hide UAT Defect-29-05-19-Manish Chaurasiya
		$('.finYears').hide();
		$('#aq1').hide();
	}
	if (reportType == "BRRFYC") {
		$('#ward1').show();
		$('.finYears').hide();
		$('#showDiv2').show();
		$('#showDiv1').hide();
		$('#showDiv').show();
		$('#aq1').hide();
		$('#binderGroup').hide();
	}
	if (reportType == "AQC") {
		$('#showDiv2').hide();
		$('#showDiv1').hide();
		$('#showDiv').hide();
		$('#ward1').show();
		$('#aq1').show();
		$('.finYears').show();
		$('#financialYearDive').show();
		$('#binderGroup').hide();
	}

}

function validateForm(errorList, reportType) {
	
	if (reportType == "") {
		errorList.push(getLocalMessage('Select Report Type'));
	}
	if (reportType == "BMCR" || reportType == "WAMCR") {
		var locId = $('#locationId').val();
		if (locId == "" || locId == "0" || locId == null) {
			errorList.push(getLocalMessage('Select Location'));
		}
	}
	if (reportType == "RJXBILL") {
    
		var fromDate = $('#fromDate').val();
		var locId = $('#locationId').val();
		var finyear = $('#finYear').val();

		if (locId == "" || locId == "0" || locId == null) {
			errorList.push(getLocalMessage('Select Location'));
		}
		if (fromDate == "0" || fromDate == "" || fromDate == null) {
			errorList.push(getLocalMessage('From Date must be selected'));
		}

		var toDate = $('#toDate').val();
		if (toDate == "0" || toDate == "" || toDate == null) {
			errorList.push(getLocalMessage('To Date must be selected'));
		}
		if (process(toDate) < process(fromDate)) {
			errorList.push("From Date should be less than To Date");
		}
		if (finyear == 0 || finyear=="" ||finyear==null ) { 
			errorList.push(getLocalMessage("Water.validation.fyId"));
		}
		
		if(finyear!=null&&finyear!=0&&finyear!=""){
			var years = $("#finYear option:selected").attr("code").trim();
			var parts = years.split("-");
			var fYearStartDate = new Date(parts[0], 3, 1);
			var fYearEndDate = new Date(parts[1], 2, 31);
			if (process(fromDate) < fYearStartDate
					|| process(fromDate) > fYearEndDate
					|| process(fromDate) < fYearStartDate
					|| process(toDate) > fYearEndDate) {
				errorList.push(getLocalMessage('report.validation.faYear.range'));
			}
		}
		
		
		
		
		
	}
	if (reportType == "EXPBILL") {
		var locId = $('#locationId').val();
		/*financial year validation removed--UAT Defect-12829- Manish Chaurasiya*/
		//var finyear = $('#finYear').val();
		if (locId == "" || locId == "0" || locId == null) {
			errorList.push(getLocalMessage('Select Location'));
		}
		/*if (finyear == "" || finyear == "0" || finyear == null) {
			errorList.push(getLocalMessage('Select Financial Year'));
		}*/
		
	}
	if (reportType == "BRRFYC") {

		var locId = $('#locationId').val();
		var cycleDisplay = $('#cycleId').val();
		var fromDate = $('#fromDate').val();
		var toDate = $('#toDate').val();
		
		if (fromDate == "0" || fromDate == "" || fromDate == null) {
			errorList.push(getLocalMessage('From Date must be selected'));
		}

		var toDate = $('#toDate').val();
		if (toDate == "0" || toDate == "" || toDate == null) {
			errorList.push(getLocalMessage('To Date must be selected'));
		}
		if (process(toDate) < process(fromDate)) {
			errorList.push("From Date should be less than To Date");
		}
		
		if (locId == "" || locId == "0" || locId == null) {
			errorList.push(getLocalMessage('Select Location'));
		}
		if (cycleDisplay == "" || cycleDisplay == null) {
			errorList.push(getLocalMessage('Select Cycle'));
		}
		
		
		
	}
	if (reportType == "AQC") {

		var locId = $('#locationId').val();
		var finyear = $('#finYear').val();
		var cycleDisplay = $('#cycleType').val();
		var freqType = $('#freqType').val();
		var binderNumber = $('#binderNumber').val();
		if (locId == "" || locId == "0" || locId == null) {
			errorList.push(getLocalMessage('Select Location'));
		}
		if (finyear == "" || finyear == "0" || finyear == null) {
			errorList.push(getLocalMessage('Select Financial Year'));
		}
		if (freqType == "" || freqType == "0" || freqType == null) {
			errorList.push(getLocalMessage('Select Frequency'));
		} else {
			if (cycleDisplay == "" || cycleDisplay == "0"
					|| cycleDisplay == null) {
				errorList.push(getLocalMessage('Select Cycle'));
			}
		}
		if (binderNumber == "" || binderNumber == "0" || binderNumber == null) {
			errorList.push(getLocalMessage('Enter Binder Number'));
		}
	}

	return errorList;
}

function getFreqTypeData() {

	var freqId = $("#freqType").val();
	var requestUrl = "BillReport.html?getFreqTypeDetail";
	var requestData = {
		"id" : freqId
	};
	var ajaxResponse = __doAjaxRequest(requestUrl, 'post', requestData, false,
			'json');
	$('#cycleType').html('');
	$('#cycleType').append(
			$("<option></option>").attr("value", 0).attr("code", 0).text(
					"select"));
	$.each(ajaxResponse, function(index, value) {
		$('#cycleType').append(
				$("<option></option>").attr("value", value.lookUpId).attr(
						"code", value.lookUpId).text(value.descLangFirst));
	});

	$('#cycleType').trigger('chosen:updated');
	if ($('#cycleId').val() != '' && $('#cycleId').val() != "0")
		$('#cycleType').val($('#cycleId').val());

}

function process(date) {
	
	var parts = date.split("/");
	return new Date(parts[2], parts[1] - 1, parts[0]);
}

function back() {
	
	$("#postMethodForm").prop('action', '');
	$("#postMethodForm")
			.prop('action', 'BillReport.html');
	$("#postMethodForm").submit();
}

function getBinderData() {

	$('.error-div').hide();
	$("#binderId").text('');
	$("#binderId").html('');
	var locId = $('#locationId').val();
	var requestData = "locationId=" + locId;
	
	var requestData = {
			"locationId" : locId
		};
	
	if ($('#locationId').val() > 0) {
		var url = "BillReport.html?BinderList";
		var returnData = __doAjaxRequest(url, 'post', requestData, false,
				'');
		$('#binderId').append(
				$("<option></option>").attr("value", 0).text(
						"Select Binder"));
		
		$('#binderId').append(
				$("<option></option>").attr("value", -1).text(
						"ALL"));
		
		if (returnData != "") {
			$.each(returnData, function(index, value) {
				$('#binderId').append(
						$("<option></option>")
								.attr("value", value.lookUpId).text(
										value.lookUpCode));
			});
		}
		$("#binderId").trigger("chosen:updated");
	}
}
