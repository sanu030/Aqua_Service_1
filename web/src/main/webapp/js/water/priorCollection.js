
$(document).ready(function(){

	$('#csSecId option[code="I"]').hide();
	$('#csSecId option[code="D"]').hide();
	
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
	var secId=$("#csSecId").val();
	var frmDate = $("#csFromdt").val();
	var toDate = $("#csTodt").val();
	
	if (frmDate == 0) {
		errorList.push(getLocalMessage("Water.validation.frmDate"));
	}
	if (toDate == 0) { 
		errorList.push(getLocalMessage("Water.validation.toDate"));
	}
	

	if (secId == 0 || secId=="" ||secId==null ) { 
		errorList.push(getLocalMessage("Water.validation.secId"));
	}
	
	 
	if(locId==0)
	{
		errorList.push(getLocalMessage("Water.validation.Ward"));
	}
	
	if(secId==-1)
	{
		secId=0;
	}

	if (errorList.length > 0) {
		$('#csSecId option[code="I"]').hide();
		$('#csSecId option[code="D"]').hide();
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		$("#errorDiv").hide();
		var requestData ="&locId=" + locId +"&secId=" +secId+ "&frmDate=" + frmDate+ "&toDate=" +toDate;
		 var URL = 'PriorCollection.html?getPriorCollection';
	     var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
	    document.getElementById("search").disabled = false;
	     var curOpenWindow =window.open(returnData,'_blank' );
			var timer = setInterval(function() {
				if(curOpenWindow.closed) {
					clearInterval(timer);
					document.getElementById("search").disabled = false; //Enable button on close window Aqua Slowness
				}
			}, 1000);
		
		
	}

}

