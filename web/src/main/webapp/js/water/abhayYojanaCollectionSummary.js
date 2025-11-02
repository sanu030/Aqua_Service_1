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
	var frmDate = $("#csFromdt").val();
	var toDate = $("#csTodt").val();
	var groupCategory=$("#groupCategory").val();
	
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
	
	  if(groupCategory==undefined||groupCategory==""||groupCategory==0){
			errorList.push("Please select the group category");
		}
	  
	  if(locId==-1)
	   {
		  locId=0; 
	   }
	  
	  if(groupCategory==-1)
	   {
		  groupCategory=0; 
	   }
	
	
	
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} 
	else 
	{
		$("#errorDiv").hide();
			var requestData ="&locId="+locId+"&frmDate="+frmDate+"&toDate="+toDate+"&groupCategory="+groupCategory;
			var URL = 'AbhayYojanaCollectionSummary.html?GetAbhayYojanaCollectionSummary';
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

function compareDate(date) {
	
	var parts = date.split("/");
	return new Date(parts[2], parts[1] - 1, parts[0]);

}

