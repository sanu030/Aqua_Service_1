$(document).ready(function() {
	
	/*var startDate, endDate, dateRange = [];*/

	
	$('#csFromdt').datepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		changeYear : true,
		/*onSelect : function(selected) {
			$("#csTodt").datepicker("option", "maxDate", selected)
		}*/
		/*onSelect :  function(selected) {
			let frmDate = new Date(selected.date.valueOf());
			var my_date = $("#csFromdt" ).datepicker( "getDate",selected );
		    let toDate =new Date(my_date);
		    toDate = new Date(toDate.setDate(toDate.getDate() + 15));	
		    toDate = new Date(toDate.setDate(toDate + 15));
		    $('#csTodt').datepicker('maxDate', toDate);
			
		}*/
		/* onSelect: function (date) {
		        endDate = $(this).datepicker("getDate");
		         (var d = new Date(startDate);
		           var d = new Date(endDate);
		            d.setDate(d.getDate() + 1) {
		            	$("#csTodt").datepicker("option", "maxDate",d);
		        }
		    } */ 
		onClose: function (selectedDate, instance) {
	        if (selectedDate != '') {
	        	var minDate2 = new Date(selectedDate);
	        	minDate2.setDate(minDate2.getDate() + 10);
	        	/*$("#csTodt").datepicker("option", "minDate", minDate2);  */  
	            var date = $.datepicker.parseDate(instance.settings.dateFormat, selectedDate, instance.settings);
	            date.setDate(date.getDate() + 30);
	            console.log(selectedDate, date);
	            /*$("#csTodt").datepicker("option", "minDate", selectedDate);*/
	            $("#csTodt").datepicker("option", "maxDate", date);
	        }
	    }
		
		
		
		
	    /* onSelect :  function(selected) {
	    	k  = $("#csFromdt").val();
	    	let toDate = new Date(k);
	    	toDate = new Date(toDate.setDate(toDate.getDate() + 15d));	
	    	$("#csTodt").datepicker("option", "maxDate", toDate ) 
	     }*/
	});/*.on('changeDate', function(selected) { 
	    let frmDate = new Date(selected.date.valueOf());
	    let toDate = new Date(frmDate);
	   toDate = new Date(toDate.setDate(toDate.getDate() + 15));
	  /* $('#csTodt').datepicker('setStartDate', csFromdt);
	    $('#csTodt').datepicker('setEndDate', toDate);
	  })*/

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
		/*maxDays: 10
		maxDate : '$("#csTodt").datepicker("option", "maxDate", $("#csFromdt").val()+10 )'*/
		
	});/*.on('changeDate', function(selected) {
	    let frmDate = new Date(selected.date.valueOf());
	    let csTodt = new Date(csFromdt);
	    csTodt = new Date(csTodt.setDate(csTodt.getDate() + 15));
	    $('#csTodt').datepicker('setStartDate', csFromdt);
	    $('#csTodt').datepicker('setEndDate', csTodt);
	  });*/

	$("#csTodt").keyup(function(e) {
		if (e.keyCode != 8) {
			if ($(this).val().length == 2) {
				$(this).val($(this).val() + "/");
			} else if ($(this).val().length == 5) {
				$(this).val($(this).val() + "/");
			}
		}
	});
	
	/*$(".datepicker").datepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		changeYear : true,
		maxDate : '0'
	});
	
	 // Initialize Date picker 
	 $("#setMin,#setMax").datepicker({
	  dateFormat: "yy-mm-dd"
	 });
	 
	 // Changing date range
	 $('#setMin,#csTodt').change(function(){
	 
	  // Get value
	  var minDate = $("#setMin").val();
	  var maxDate = $("#csTodt").val();

	  // Set minDate and maxDate
	  if(minDate != ''){
	   $('#datepicker').datepicker('option', 'minDate', new Date(minDate));
	  }
	 
	  if(maxDate != ''){
	   $('#datepicker').datepicker('option', 'maxDate', new Date(maxDate));
	  }
	 });*/
	
	
	
	

});
function searchForm(obj) {
	
	var errorList = [];
	var frmDate = $("#csFromdt").val();
	var toDate = $("#csTodt").val();
	var locId = $("#locationId").val();
	var fyId=$("#finYear").val();

	if (fyId == 0 || fyId=="" ||fyId==null ) { 
		errorList.push(getLocalMessage("Water.validation.fyId"));
	}
	
	
	if (frmDate == 0) {
		errorList.push(getLocalMessage("Water.validation.frmDate"));
	}
	if (toDate == 0) { 
		errorList.push(getLocalMessage("Water.validation.toDate"));
	}
	
	if(locId==0)
	{
		errorList.push(getLocalMessage("Water.validation.Ward"));
	}

	if ((compareDate(frmDate)) > compareDate(toDate)) {
		errorList.push(getLocalMessage("Water.validation.Date"));
	}
	
	if(locId==-1)
	{
		locId=0;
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
		
		var requestData ="&frmDate=" + frmDate+ "&toDate=" + toDate + "&locId=" + locId +"&fyId=" +fyId;
		var URL = 'ExcessAdjustmentReport.html?getExcessAdjustmentReport';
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