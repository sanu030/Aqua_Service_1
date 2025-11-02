$(document).ready(function() {
	
	$('#fromDate').datepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		changeYear : true
	});

	$("#fromDate").keyup(function(e) {

		if (e.keyCode != 8) {
			if ($(this).val().length == 2) {
				$(this).val($(this).val() + "/");
			} else if ($(this).val().length == 5) {
				$(this).val($(this).val() + "/");
			}
		}
	});

	$('#toDate').datepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		changeYear : true
	});

	$("#toDate").keyup(function(e) {
		if (e.keyCode != 8) {
			if ($(this).val().length == 2) {
				$(this).val($(this).val() + "/");
			} else if ($(this).val().length == 5) {
				$(this).val($(this).val() + "/");
			}
		}
	});

		


		
});

function billRegisterReport(element) {
	debugger;
	var locId = $('#locId').val();
	var fromDate = $('#fromDate').val();
	var toDate = $('#toDate').val();
	var cycleDisplay = $('#cycleId').val();
	
	var errorList = [];
	errorList = validateForm(errorList);
	if (errorList.length > 0) {
		displayErrorsOnPage(errorList);
	} else if (errorList.length == 0) {
   
		$("#errorDiv").hide();
		var requestData ="&locId="+locId+"&fromDate="+ fromDate+ "&toDate="+ toDate+"&cycleDisplay="+ cycleDisplay;
		var URL = 'BillRegisterReport.html?getBillRegisterReport';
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

/*
 * 
		    $("#errorDiv").hide();
			var requestData ="&locId="+locId+"&frmDate="+frmDate+"&toDate="+toDate;
			var URL = 'AbhayYojanaCollection.html?GetAbhayYojanaCollection';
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
*/


function validateForm(errorList) {
	
		
	

	

		var locId = $('#locId').val();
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
		
		
		
	
	
	return errorList;
}

function process(date) {
	
	var parts = date.split("/");
	return new Date(parts[2], parts[1] - 1, parts[0]);
}








