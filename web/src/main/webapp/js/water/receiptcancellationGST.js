$(document).ready(function() {
	
	$('#billDate').datepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		changeYear : true
	});

	$("#billDate").keyup(function(e) {

		if (e.keyCode != 8) {
			if ($(this).val().length == 2) {
				$(this).val($(this).val() + "/");
			} else if ($(this).val().length == 5) {
				$(this).val($(this).val() + "/");
			}
		}
	});
	
	$('#billDateTo').datepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		changeYear : true
	});
	

	$("#billDateTo").keyup(function(e) {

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
		var billdate = $("#billDate").val();
		var billdateTo = $("#billDateTo").val();
		
		if (billdate == 0 || billdate==null || billdate=="" ) {
			errorList.push(getLocalMessage("Water.validation.frmDate"));
		}
		
		if (billdateTo == 0 || billdateTo==null || billdateTo=="" ) {
			errorList.push(getLocalMessage("Water.validation.toDate"));
		}
		
		if (errorList.length > 0) {
			$("#errorDiv").show();
			displayErrorsOnPage(errorList);
		} else {
			
			$("#errorDiv").hide();
			document.getElementById("search").disabled = false;
			var requestData ="&billdate=" + billdate+ "&billdateTo=" + billdateTo;
			var URL = 'ReceiptcancellationGST.html?getReceiptcancellationGST';
	        var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
		    var curOpenWindow =window.open(returnData,'_blank');
				var timer = setInterval(function() {
					if(curOpenWindow.closed) {
						clearInterval(timer);
						document.getElementById("search").disabled = false; //Enable button on close window Aqua Slowness
					}
				}, 1000);
			
		  }
	}