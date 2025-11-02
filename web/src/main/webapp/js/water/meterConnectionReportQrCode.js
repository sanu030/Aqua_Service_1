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

function searchMeterForm(obj) {
	var errorList = [];
	var locId = $("#locationId").val();
	var frmDate = $("#csFromdt").val();
	var toDate = $("#csTodt").val();
	
      if (locId == null || locId == "0" || locId == "") 
      {
	      errorList.push(getLocalMessage("Water.validation.Ward"));
	  }	
      
      if (frmDate == 0) {
  		errorList.push(getLocalMessage("Water.validation.frmDate"));
  	  }
  	  if (toDate == 0) { 
  		errorList.push(getLocalMessage("Water.validation.toDate"));
  	  }

	  if ((compareDate(frmDate)) > compareDate(toDate)) {
		errorList.push(getLocalMessage("Water.validation.Date"));
	  }
	
	
	
	
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} 
	else 
	{       
		    /*$("#errorDiv").hide();
			
			var requestData ="&locId="+locId+"&frmDate="+frmDate+"&toDate="+toDate;
			var URL = 'MeterConnectionQrCode.html?GetMeterQrCode';
	        var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
	        window.open(returnData,'_blank' );*/
	        
	        window.open("MeterConnectionQrCode.html?GetMeterQrCode&frmDate=" + frmDate
	        		+"&toDate="+toDate  + "&locId="+locId , "_blank");
	}			
}

function compareDate(date) {
	
	var parts = date.split("/");
	return new Date(parts[2], parts[1] - 1, parts[0]);

}

