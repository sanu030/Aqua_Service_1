$(function() {
	$("html, body").animate({ scrollTop: 0 }, "slow");
	
	$(".datepicker").datepicker({
 		dateFormat: 'dd/mm/yy', 
		changeMonth: true,
		changeYear: true
	});
	
	 $(".Moredatepicker").datepicker({
		    dateFormat: 'dd/mm/yy',		
			changeMonth: true,
			changeYear: true,	
			minDate: '0',
		});
	
	var dateFields = $('.Moredatepicker');
	dateFields.each(function () {
		var fieldValue = $(this).val();
		if (fieldValue.length > 10) {
			$(this).val(fieldValue.substr(0, 10));
		}
	});
	
	var dateFields = $('.datepicker');
	dateFields.each(function () {
		var fieldValue = $(this).val();
		if (fieldValue.length > 10) {
			$(this).val(fieldValue.substr(0, 10));
		}
	});
	
	 $("#typeOfApplication").change(function(e) {
			
			if ( $("#typeOfApplication").val() == 'T') {
			 $("#fromtoperiod").show();
			 $("#fromdate").data('rule-required',true);
			 $("#todate").data('rule-required',true);
			}
			else
				{
				$("#fromdate").val("");
				$("#todate").val("");
				$("#fromtoperiod").hide();
				 $("#fromdate").data('rule-required',false);
				 $("#todate").data('rule-required',false);
				}
			  });
	 
	
	 
	 if(($('option:selected', $("#csMeteredccn")).attr('code')) == 'MTR'){
		 $("#meterDetails").show();
		 }else{
			 $("#meterDetails").hide();
		 }
	 
	 if ( $("#typeOfApplication").val() == 'T') {
			
			$("#fromtoperiod").show();
			
		}
		else
			{
			$("#fromdate").val("");
			$("#todate").val("");
			$("#fromtoperiod").hide();
			}
	
	  showHideBPL( $('#povertyLineId').val());
		 $("#povertyLineId").change(function () {
		        var isBelowPoverty = $('#povertyLineId').val();
		        showHideBPL(isBelowPoverty);
		    });
		 
		 
		 var chkBilling = $('#billing').is(':checked');
		 if(chkBilling)
			 {
		
			 $("#hideBillingDetails").hide();
			 $("#billingAreaName").data('rule-required',false);
				$("#billingPinCode").data('rule-required',false);
				$("#billingCityName").data('rule-required',false);
				
			 }
		 else
			 {
			
			 $("#hideBillingDetails").show();
			 $("#billingAreaName").data('rule-required',true);
			 $("#billingPinCode").data('rule-required',true);
			 $("#billingCityName").data('rule-required',true);
			 }
		 
		 
		 $("#billing").click(function()
					{
				 var chk = $('#billing').is(':checked');
				 if(chk)
					 {
				
					 $("#hideBillingDetails").hide();
					 $('#hiddenBillingSame').val("Y");
					 $("#billingAreaName").data('rule-required',false);
						$("#billingPinCode").data('rule-required',false);
						$("#billingCityName").data('rule-required',false);
					 
				 }
				 else
					 {
					 $('#hiddenBillingSame').val("N")
					 $("#hideBillingDetails").show();
					 $("#billingAreaName").data('rule-required',true);
					 $("#billingPinCode").data('rule-required',true);
					 $("#billingCityName").data('rule-required',true);
					 }
				 
					});
		 if(chkBilling)
			{
			$("#billing").attr("checked",true);
			}
			else
				{
				$("#billing").attr("checked",false);
				}
	
});

function meterDetail(){
		 if(($('option:selected', $("#csMeteredccn")).attr('code')) == 'MTR'){
		 $("#meterDetails").show();
		 }else{
			 $("#meterDetails").hide();
		 }
}

function showHideBPL(value){
	 if (value == 'Y') {
    	$('#bpldiv').show();
    } else {
    	$('#bpldiv').hide();
    }
}

function saveWaterDataEntry(element)
{
	var	formName =	"waterDataEntry";
	var theForm	=	'#'+formName;
	var requestData = {};
	requestData = __serializeForm(theForm);
	var URL = 'WaterDataEntrySuite.html?proceedNext';
	var returnData =__doAjaxRequest(URL,'POST',requestData, false);
	$(formDivName).html(returnData);
}

function backToEntry(element){
	var theForm	=	'#WaterDataEntrySuiteOutstanding';
	
	 var data=__serializeForm(theForm);
			var URL='WaterDataEntrySuite.html?back';
			var returnData=__doAjaxRequest(URL, 'POST', data, false);
			$(formDivName).html(returnData);
}

function saveFrom(element) {
	return saveOrUpdateForm(element,"Your Data saved successfully!","WaterDataEntrySuite.html", 'saveform');
}


function getYear(element){
	
	/*	$("#yearOfConstruc0").val('');
		$("#proAssAcqDate").val('');*/
	 
		var theForm	=	'#WaterDataEntrySuiteOutstanding';
		var requestData = {};
		requestData = __serializeForm(theForm);
		var URL = 'WaterDataEntrySuite.html?financialYear'; 
		
		var returnData = __doAjaxRequestValidationAccor(element,URL,'POST',requestData, false,'html');
		$(formDivName).html(returnData);
		
	}