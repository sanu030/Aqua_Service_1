$(document).ready(function() {
	
	$('#trandt').datepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		changeYear : true
	});

	$("#trandt").keyup(function(e) {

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
	var modeOfPayment = $("#modeOfPayment").val();
	var trandate = $("#trandt").val();
	
	
      if (modeOfPayment == null || modeOfPayment == "0" || modeOfPayment == "") 
      {
	      errorList.push(getLocalMessage("Water.validation.modeOfPayment"));
	  }	
      
      if (trandate == 0) 
      {
  		errorList.push(getLocalMessage("Water.validation.tranDate"));
      }
      
    
	
	if (errorList.length > 0) 
	{
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} 
	else 
	{
		    $("#errorDiv").hide();
			var requestData ="&modeOfPayment="+modeOfPayment+ "&trandate=" + trandate;
			var URL = 'NeftOnlineCollectionSummary.html?GetNeftOnlineCollectionSummary';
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







