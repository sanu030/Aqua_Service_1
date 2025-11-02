
$(function(){

	
	
/*$('#viewReport').click(function(){
	
	var transactionDate= $('#transactionDateId').val();
	var fromDate= $('#fromDateId').val();
	var toDate= $('#toDateId').val();
	var accountHead= $('#accountHeadId').val();
	if (transactionDate == undefined ) {
		transactionDate = "";
	} if (fromDate == undefined ) {
		fromDate = "";
	} if (toDate == undefined ) {
		toDate = "";
	} if (accountHead == undefined) {
		accountHead = 0;
	}
	var selectedReportType = $('#reportTypeId option:selected').attr('code');
	var requestData = {
			'reportTypeCode': selectedReportType,
			'transactionDate': transactionDate,
			'fromDate': fromDate,
			'toDate': toDate,
			'accountHeadId': accountHead
	}
	var ajaxResponse = __doAjaxRequest('AccountFinancialReport.html?report', 'POST', requestData, false,'html');
	  var response= __doAjaxRequestValidationAccor(obj,url+'?create', 'post', requestData, false, 'html');
	    if(response != false){
	       $('.content').html(response);
	    }
	var hiddenVal = $(ajaxResponse).find('#errorId').val();
	if (hiddenVal == 'Y') {
		var errorList =[];
		errorList.push('No record found!');
		displayErrorsOnPage(errorList);
	} else {
		$('#content').html(ajaxResponse);
	}
	
});	*/

$('#reportTypeId').change(function(){
	
	var selectedId = $('#reportTypeId').val();
	var requestData = {
			'reportTypeCode': $('#reportTypeId option:selected').attr('code')
	}
	var ajaxResponse = __doAjaxRequest('AccountGeneralLedgerReports.html?onReportType', 'POST', requestData, false,'html');
	var reportTypeHidden = $(ajaxResponse).find('#reportTypeHidden').val();
	$('#content').html(ajaxResponse);
	 $('.required-control').next().children().addClass('mandColorClass');
	$('#reportTypeId').val(selectedId);
	
	
	$( "#reportTypeId" ).prop( "disabled", true );
	
	/*if ( reportTypeHidden == 'GLR') {
		$('#content').html(ajaxResponse);
		$('#reportTypeId').val(selectedId);
	} else {
		$('#content').html(ajaxResponse);
	}*/
});
	
	

});


//to generate dynamic table
$("#opnBalTableDivID").on("click", '.addButton', function(e) {
var errorList = [];

   $('.appendableClass').each(function(i) {
		 var sacHeadId = $.trim($("#pacHeadId"+i).val());
		 if(sacHeadId==0 || sacHeadId=="") 
		 errorList.push("Please select Account Head");
		
		 var openbalAmt = $.trim($("#openbalAmt"+i).val());
		 if(openbalAmt==0 || openbalAmt=="")
		 //errorList.push("Please Enter Opening Balance Amount");
		
		 for(m=0; m<i;m++){
				if(($('#pacHeadId'+m).val() == $('#pacHeadId'+i).val())){
					
					errorList.push("The Combination AccountHead already exists!");
				}
			}

		$("#indexdata").val(i);
   });
			if (errorList.length > 0) {
				$('#index').val(i);
				var errMsg = '<ul>';
				$.each(
								errorList,
								function(index) {
									errMsg += '<li> <i class="fa fa-exclamation-circle"></i>&nbsp;'
											+ errorList[index]
											+ '</li>';
								});

				errMsg += '</ul>';

				$('#errorId').html(errMsg);
				$('#errorDivId').show();
				$('html,body').animate({
					scrollTop : 0
				}, 'slow');
				return false;
			}
			e.preventDefault();
			var content = $(this).closest('#opnBalTable tr').clone();
			// call that script function which enable for search
			// remove extra added div by id 
			$(this).closest("#opnBalTable").append(content);
			// reset values
			content.find("select").attr("value", "");
			content.find("input:text").val("");
			content.find("select").val("");
			content.find("input:checkbox").attr('checked',false);
			content.find('div.chosen-container').remove();
			//content.find("select").chosen().trigger("chosen:updated");
			$(".applyChoosen").chosen().trigger("chosen:updated");
			content.find('label').closest('.error').remove(); //for removal duplicate
			$('#flag').prop('disabled', true);
			reOrderTableIdSequence();
		});

	
	//to delete row
	$("#opnBalTableDivID").on("click", '.delButton', function(e) {
	
	var rowCount = $('#opnBalTable tr').length;
	if (rowCount <= 2) {
	//alert("Can Not Remove");
	var msg = "can not remove";
	showErrormsgboxTitle(msg);
	return false;
	}
	
	$(this).closest('#opnBalTable tr').remove();
	reOrderTableIdSequence();
	e.preventDefault();
	});

function reOrderTableIdSequence() {
$('.appendableClass').each(function(i) {
		
		$(this).find('div.chosen-container').attr('id',"pacHeadId"+i+"_chosen");
		//$(this).find("select:eq(0)").attr("id", "pacHeadId" + i);
		$(this).find("select:eq(0)").attr("id", "pacHeadId" + i);
		$(this).find("input:text:eq(0)").attr("id", "pacHeadId" + i);
		//$(this).find("input:text:eq(1)").attr("id", "openbalAmt" + i);
		//$(this).find("input:checkbox:eq(0)").attr("id", "flagFlzd" + i);
		//$(this).find("select:eq(1)").attr("id", "cpdIdDrcr" + i);
		
		$(this).find("select:eq(0)").attr("name","generalLedgerList[" + i + "].accountHeadId");
		$(this).find("input:text:eq(0)").attr("name","generalLedgerList[" + i + "].accountHeadId");
		//$(this).find("input:text:eq(1)").attr("name","generalLedgerList[" + i + "].openbalAmt");
		//$(this).find("input:checkbox:eq(0)").attr("name","generalLedgerList[" + i + "].flagFlzd");
		//$(this).find("select:eq(1)").attr("name","generalLedgerList[" + i + "].cpdIdDrcr");
		$(this).find('.delButton').attr("id",	"delButton" + i);
		$(this).find('.addButton').attr("id",	"addButton" + i);
		//$(this).find('#pacHeadId'+i).attr("onchange", "findduplicatecombinationexit(" + (i) + ")");
		//$(this).find('#openbalAmt'+i).attr("onchange", "getAmountIndianCurrencyFormat(" + (i) + ")");
		$(this).closest("tr").attr("id", "opnBalId" + (i));
		$("#indexdata").val(i);
		
	});

}

function viewReport(element) {

	
	 if(checkValidation())
 	{
		
		$('#reportTypeId').prop('disabled', false);
		var url = "AccountGeneralLedgerReports.html?report";
		var formName = findClosestElementId(element, 'form');
		var theForm = '#' + formName;
		//$('#expenditureBudgetCode0').prop('disabled', false).trigger("chosen:updated");
		var requestData = __serializeForm(theForm);
		var ajaxResponse = __doAjaxRequestForSave(url, 'post', requestData, false,
				'', element);
		 if(ajaxResponse != false){
		    	var hiddenVal = $(ajaxResponse).find('#errorId').val();
		    	if (hiddenVal == 'Y') {
		    		var errorList =[];
		    		errorList.push('No record found!');
		    		displayErrorsOnPage(errorList);
		    	} else {
		    		$('#content').html(ajaxResponse);
		    	}
		    }
	}
	// return saveOrUpdateForm(element, 'Saved Successfully',
	// 'AccountBillEntry.html', 'create');

}

function checkValidation()
{
	var errorList=[];
	
	var selectedId = $('#reportTypeId').val();
	if(selectedId==0 || selectedId=="" || selectedId == null) {
		errorList.push("Please select Report Type");
	}
	
	var type=$("#reportTypeId option:selected").attr("code");
	if(type == 'GCB'|| type == 'GBB'||type == 'JRB'||type == 'GLR'||type == 'TBR'|| type == 'RDP'|| type == 'CRR' || type == 'CAR'||type == 'INE'||type == 'RPR'||type == 'DYB' || type =='CDR' || type == 'CSR')
	{
	
		 if($("#fromDateId").val()=="" && $("#toDateId").val()=="")
			 {
			 errorList.push("Please Select From Date and To Date");
			 $( "#reportTypeId" ).prop( "disabled", true );
			 }
		 else if($("#fromDateId").val()!="" && $("#toDateId").val()=="")
			 {
			 errorList.push("Please Select To Date"); 
			 $( "#reportTypeId" ).prop( "disabled", true );
			 }
		 else if($("#fromDateId").val()=="" && $("#toDateId").val()!="")
			 {
			 errorList.push("Please Select From Date"); 
			 $( "#reportTypeId" ).prop( "disabled", true );
			 }
		  
		  var pattern = /(\d{2})\/(\d{2})\/(\d{4})/;
		  var eDate = new Date($("#fromDateId").val().replace(pattern,'$3-$2-$1'));
		  var sDate = new Date($("#toDateId").val().replace(pattern,'$3-$2-$1'));
		  if (eDate > sDate) {
			  errorList.push("From Date can not be less than To Date");
			  $( "#reportTypeId" ).prop( "disabled", true );
		    }
		  if($("#fromDateId").val()!=null)
			  {
			  errorList = validatedate(errorList,'fromDateId');
			  }
	      if($("#toDateId").val()!=null)
	    	  {
	    	  errorList = validatedate(errorList,'toDateId');
	    	  }
	if(errorList.length>0)
		{
	 var errMsg = '<ul>';
		$.each(errorList, function(index) {
			errMsg += '<li>' + errorList[index] + '</li>';
		});
     errMsg += '</ul>';
      $('#errorId').html(errMsg);
		$('#errorDivId').show();
		return false;
		}
	}
	
	if(type == 'GLR'){
		
		$('#flag').prop('disabled', false);
		var chk = $('#flag').is(':checked');
		if(chk)
		{
			 
		}else{
			var j =  $("#indexdata").val();		
			var pacHeadId= $('#pacHeadId'+j).val();
			if(pacHeadId != ""){
			for(n=0; n<j;n++){	
				
			if(($('#pacHeadId'+n).val() == $('#pacHeadId'+j).val())){
				errorList.push("The Combination Account Head already exists!");
			}
			}
			}
			
			var k =  $("#indexdata").val();
			for(n=0; n<=k;n++){	
			var sacheadIdRev = $('#pacHeadId'+n).val();
			var openbalAmt = $("#openbalAmt"+n).val();
			if (sacheadIdRev == '') {
				errorList.push("Please select Account heads");
			}		 	 
			}
		}
	}
	
	if(errorList.length>0)
	{
	var errMsg = '<ul>';
	$.each(errorList, function(index) {
		errMsg += '<li>' + errorList[index] + '</li>';
	});
    errMsg += '</ul>';
    $('#errorId').html(errMsg);
	$('#errorDivId').show();
	return false;
	}
	return true;
}

$(document).ready(function()
		{
		$("#flag").click(function()
			{
		 var chk = $('#flag').is(':checked');
		 if(chk)
			 {
			 $("#pacHeadId0").val("");
			 $('#pacHeadId0').prop('disabled', true).trigger("chosen:updated");
			 $('#addButton0').prop('disabled', true);
			 $('#delButton0').prop('disabled', true);
			 //$("input[id^='flagFlzd']").prop('checked', true);
			 }
		 else
			 {
			 $('#pacHeadId0').prop('disabled', false).trigger("chosen:updated");
			 $('#addButton0').prop('disabled', false);
			 $('#delButton0').prop('disabled', false);
			 //$("input[id^='flagFlzd']").prop('checked', false);
			 }
		});
	});
