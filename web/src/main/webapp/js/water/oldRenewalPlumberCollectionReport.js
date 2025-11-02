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
	var plumLicNo= $("#plumberLicenceNo").val();
	if(plumLicNo == 0 ){
	
	if (frmDate == 0) {
		errorList.push(getLocalMessage("Water.validation.frmDate"));
	}
	if (toDate == 0) { 
		errorList.push(getLocalMessage("Water.validation.toDate"));
	}
	

	if ((compareDate(frmDate)) > compareDate(toDate)) {
		errorList.push(getLocalMessage("Water.validation.Date"));
	}
	}


	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		$("#errorDiv").hide();
		window.open("OldRenewalPlumberCollectionReport.html?getPlumberReport&frmDate=" + frmDate
				+ "&toDate=" + toDate +"&plumLicNo=" + plumLicNo, "_blank");
		
	}

}

function compareDate(date) {
	
	var parts = date.split("/");
	return new Date(parts[2], parts[1] - 1, parts[0]);

}

function hideDate(){
	
	$("#csFromdt").attr('disabled', true);
	$("#csTodt").attr('disabled', true);

}
function clearForm()
{
	
          $("#csFromdt").attr('disabled', false);
	$("#csTodt").attr('disabled', false);

}