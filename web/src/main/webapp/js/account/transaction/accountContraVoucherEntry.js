var contraId = '';
$(function() {
		$("#contraEntryGrid").jqGrid(
				{
					url : "ContraVoucherEntry.html?getGridData",
					datatype : "json",
					mtype : "POST",
					//colNames : [ '', "Transaction Date", "Transaction Number", "Transaction Type", /*"Mode",*/ "Amount", /*getLocalMessage('edit.msg'),*/ getLocalMessage('master.view')],
					colNames : [ '', getLocalMessage('account.budgetreappropriationmaster.transactiondate'),getLocalMessage('account.budgetadditionalsupplemental.transactionnumber'), getLocalMessage('accounts.receipt.transaction.type'),getLocalMessage('bill.amount'),getLocalMessage('bill.action')],
					colModel : [ {name : "coTranId",width : 20,sortable : true, searchoptions: { "sopt": ["bw", "eq"] }, hidden:true},
					             {name : "coEntryDateStr",width : 75,sortable : true, align : 'center', searchoptions: { "sopt": ["bw", "eq", "ne" , "ew", "cn", "lt", "gt"] }}, 
					             {name : "coVouchernumber",width : 75,sortable : true, align : 'center', searchoptions: { "sopt": ["bw", "eq", "ne" , "ew", "cn", "lt", "gt"] }}, 
					             {name : "contraType",width : 75,sortable : false, align : 'center', searchoptions: { "sopt": ["bw", "eq", "ne" , "ew", "cn", "lt", "gt"] }},
					             /*{name : "cpdModePay",width : 75,sortable : false,searchoptions: { "sopt": ["bw", "eq", "ne" , "ew", "cn", "lt", "gt"] }},*/
					             {name : "amountStr",width : 75,sortable : true, align : 'right', searchoptions: { "sopt": ["bw", "eq", "ne" , "ew", "cn", "lt", "gt"] }}, 
					             /*{name : 'id',index : 'bmId',width : 20,align : 'center',formatter : returnEditUrl,editoptions : {value : "Yes:No"},formatoptions : {disabled : false},search:false},*/ 
					             //{name : 'id',index : 'coTranId',width : 20,align : 'center',formatter : returnViewUrl,editoptions : {value : "Yes:No"},formatoptions : {disabled : false},search:false},
					             { name: 'coTranId', index: 'coTranId', width:20 , align: 'center !important',formatter:addLink,search :false},
					            ],
					pager : "#pagered",
					rowNum : 30,
					rowList : [ 5, 10, 20, 30 ],
					sortname : "coVouchernumber",
					sortorder : "desc",
					height : 'auto', 
					viewrecords : true,
					gridview : true,
					loadonce : true,
					jsonReader : {
						root : "rows",
						page : "page",
						total : "total",
						records : "records",
						repeatitems : false,
					},
					autoencode : true,
					caption : "Contra Transactions"
				});
		 jQuery("#contraEntryGrid").jqGrid('navGrid','#pagered',{edit:false,add:false,del:false,search:true,refresh:false}); 
		 $("#pagered_left").css("width", "");
	});	

/*function returnEditUrl(cellValue, options, rowdata, action) {
	contraId = rowdata.contraId;
return "<a href='#'  return false; class='editClass' value='"+contraId+"'><img src='css/images/edit.png' width='20px' alt='Edit  Master' title='Edit  Master' /></a>";
}*/

/*function returnViewUrl(cellValue, options, rowdata, action) {

	return "<a href='#'  return false; class='viewClass'><img src='css/images/grid/view-icon.png' width='20px' alt='View  Master' title='View  Master' /></a>";
}*/


function addLink(cellvalue, options, rowdata) 
{
   return "<a class='btn btn-blue-3 btn-sm viewClass' title='View'value='"+rowdata.coTranId+"' id='"+rowdata.coTranId+"' ><i class='fa fa-building-o'></i></a>";
}


$(function() {
	
	$("#chequebookDetid").chosen();
	$("#baAccountidPayWth").chosen();
	$("#chequebookDetidWth").chosen();
	$("#baAccountidRecDeposit").chosen();
	
	$('.required-control').next().children().addClass('mandColorClass').attr("required",true);
	
	
			$(document).on('click', '.createData', function() {
				var url = "ContraVoucherEntry.html?formForCreate";
				var requestData ="MODE_DATA=" + "EDIT";
				var returnData =__doAjaxRequest(url,'post',requestData,false);
				$('.widget').html(returnData);
				prepareDateTag();
				return false;			
			});			
		});

$(function() {
	$(document).on('click', '.viewClass', function() {
		var $link = $(this);
		var contraId = $link.closest('tr').find('td:eq(0)').text();
		var url = "ContraVoucherEntry.html?formForUpdateOrView";
		var requestData = "contraId=" + contraId + "&MODE_DATA=" + "VIEW";
		var returnData = __doAjaxRequest(url, 'post', requestData, false);
		$('.widget').html(returnData);
		prepareDateTag();

	});
});

$(document).on('click', '.resetSearch', function() {
	$('#baAccountid').val('').trigger('chosen:updated');
	
});

function searchContraEntry(){
	var errorsList = [];
	
	
	errorsList = validateSearchForm(errorsList);
	displayErrorsPage(errorsList);
	
	if(errorsList <= 0){
		
		var url = "ContraVoucherEntry.html?searchContraEntry";
		var returnData = {
			"fromDate" : $("#fromDate").val(),
			"toDate" : $("#toDate").val(),
			"transactionType" : $("#entryType option:selected").attr("value"),
			//"transactionNo" : $("#transactionNo option:selected").attr("value"),
			"transactionNo" : $("#transactionNo").val(),
			//"bankAcId" : $("#baAccountid option:selected").attr("value"),
			//"mode" : $("#cpdMode option:selected").attr("value"),
		};
		var result = __doAjaxRequest(url, 'POST', returnData, false, 'json');
		
		if (result != null && result != '') {
			$("#contraEntryGrid").jqGrid('setGridParam', {
				datatype : 'json'
			}).trigger('reloadGrid');
			$('#errorDivId').hide();
		} else {
			var errorList = [];
			
			errorList.push(getLocalMessage("No records found for selected criteria"));
			displayErrorsPage(errorList);
			
			$("#contraEntryGrid").jqGrid('setGridParam', {
				datatype : 'json'
			}).trigger('reloadGrid');
		}
	}
}



function validateSearchForm(errorList){
	
	var fromDate = 	$("#fromDate").val();
	var toDate = $("#toDate").val();
	var entryType =	$("#entryType").val();
	var transactionNo = $("#transactionNo").val();
	//var	baAccountid = 	$("#baAccountid").val();
	//var cpdMode = 	$("#cpdMode").val();
	
	
	if(fromDate=="" && toDate=="" && entryType =="" && transactionNo ==""){
		
		errorList.push(getLocalMessage('Please select at least one criteria for search'));
	}
	if(fromDate!=null)
		{
		errorList=validatedate(errorList,'fromDate');
		}
if(toDate!=null)
	{
	errorList=validatedate(errorList,'toDate');
	}
var pattern = /(\d{2})\/(\d{2})\/(\d{4})/;
var eDate = new Date($("#fromDate").val().replace(pattern,'$3-$2-$1'));
var sDate = new Date($("#toDate").val().replace(pattern,'$3-$2-$1'));
if (eDate > sDate) {
	  errorList.push("From Date can not be less than To Date");
	  $( "#reportTypeId" ).prop( "disabled", true );
  }
	return errorList;
	
}



$( document ).ready(function() {
	
	$("#contraEntryGrid").setGridParam({sortname:'coVouchernumber', sortorder: 'desc'})
	   .trigger('reloadGrid');
	

$('input[name=contraType]').change(function(){
	
	 if( $('input[name=contraType]:checked').val() =='T'){
		 
		 	$("#transferPanel").show();
		 	$("#cashWithDrawPanel").hide();
		 	$("#cashDepositPanel").hide();
		 
	 }
	 if( $('input[name=contraType]:checked').val() =='W'){
		 
		 	$("#transferPanel").hide();
			$("#cashDepositPanel").hide();
			$("#cashWithDrawPanel").show();
			// find SLI date from SLI Prefix
			var response =__doAjaxRequest('AccountReceiptEntry.html?SLIDate', 'GET', {}, false,'json');
			var disableBeforeDate = new Date(response[0], response[1], response[2]);
			var date = new Date();
			var today = new Date(date.getFullYear(), date.getMonth(), date.getDate());			
			 $("#transactionDateWithDrawId").datepicker({
				    dateFormat: 'dd/mm/yy',		
					changeMonth: true,
					changeYear: true,
					minDate : disableBeforeDate,
					maxDate: today,
					onSelect: function(date) {
						//$('#transactionDateId').val(date);
						$('#transactionDateHidden').val(date);
						$('#coChequedateWth').val(date);
						//alert('WW='+$('#transactionDateHidden').val());
				     }
				});
			 
		 }
		
	 if( $('input[name=contraType]:checked').val() =='D'){
		 
		 	$("#transferPanel").hide();
			$("#cashWithDrawPanel").hide();
			$("#cashDepositPanel").show();
			// find SLI date from SLI Prefix
			var response =__doAjaxRequest('AccountReceiptEntry.html?SLIDate', 'GET', {}, false,'json');
			var disableBeforeDate = new Date(response[0], response[1], response[2]);
			var date = new Date();
			var today = new Date(date.getFullYear(), date.getMonth(), date.getDate());			
			 $("#transactionDateDepositId").datepicker({
				    dateFormat: 'dd/mm/yy',		
					changeMonth: true,
					changeYear: true,
					minDate : disableBeforeDate,
					maxDate: today,
					onSelect: function(date) {
						//$('#transactionDateId').val(date);
						$('#transactionDateHidden').val(date);
						//alert('DD='+$('#transactionDateHidden').val());
				     }
				}); 
			
		 }
	
});


});







function showContraEntryPanels(){
	
	var selectedEntry = $('#entryType :selected').text();
	
	if(selectedEntry == "Cash Withdrawal Entry"){
		
		$("#transferPanel").hide();
		$("#cashDepositPanel").hide();
		$("#cashWithDrawPanel").show();
		
	}
	if(selectedEntry == "Cash Deposit Entry"){
		
		$("#transferPanel").hide();
		$("#cashWithDrawPanel").hide();
		$("#cashDepositPanel").show();
	}
	
	if(selectedEntry == "Transfer Entry"){
		
		$("#transferPanel").show();
		$("#cashWithDrawPanel").hide();
		$("#cashDepositPanel").hide();
	}
	
	if(selectedEntry == "Select"){
		
		$("#cashWithDrawPanel").hide();
		$("#cashDepositPanel").hide();
	}
	
}



function setReceiptAmount(){
	
	var errorList = [];
	var payAmount = $("#coAmountPayTrns").val();
	var bankBalance = $("#bankBalance").val();
	if(parseInt(payAmount)>parseInt(bankBalance)){
		errorList.push(getLocalMessage('Bank balance is insufficient'));
		$("#coAmountPayTrns").val("");
	}
	displayErrorsPage(errorList);
	$("#coAmountRecTrns").val("");
	$("#coAmountRecTrnsHidden").val("");
	if(errorList<=0){
		$("#coAmountRecTrns").val(payAmount);
		$("#coAmountRecTrnsHidden").val(payAmount);
	}
}



function checkBalanceForWithdraw(){
	var errorList = [];
	var withdrawAmount = $("#coAmountPayWth").val();
	var bankBalance = $("#bankBalanceWth").val();
	if(parseInt(withdrawAmount)>parseInt(bankBalance)){
		errorList.push(getLocalMessage('Bank balance is insufficient'));
		$("#coAmountPayWth").val("");
	}
	displayErrorsPage(errorList);
}





function getBankAccountListPay(){
	
	var bankIdTrns = $('#bankIdPay').val();
	var bankIdTrnsID = $('#bankIdPay').attr('id');
	$('#bankAccountPay').find('option:gt(0)').remove();
	if(bankIdTrnsID == 'bankIdPay'){
		
		var postData = 'bankId=' + bankIdTrns;
		var response = __doAjaxRequest('ContraVoucherEntry.html?bankAccountList','POST',postData,false,'json');
		var  optionsAsString='';
		
		$.each(response, function( key, value ) {
			optionsAsString += "<option value='" +key+"'>" + value + "</option>";
			});
		$('#bankAccountPay').append(optionsAsString);
	}
	
	var bankIdWth = $('#bankIdWth').val();
	var bankIdWthID = $('#bankIdWth').attr('id');
	$('#baAccountWth').find('option:gt(0)').remove();
	if(bankIdWthID == 'bankIdWth'){
		var postData = 'bankId=' + bankIdWth;
		var response = __doAjaxRequest('ContraVoucherEntry.html?bankAccountList','POST',postData,false,'json');
		var  optionsAsString='';
		
		$.each(response, function( key, value ) {
			optionsAsString += "<option value='" +key+"'>" + value + "</option>";
			});
		$('#baAccountWth').append(optionsAsString);
	}
	
	var bankIdDeposit = $('#bankIdDeposit').val();
	var bankIdDepositID = $('#bankIdDeposit').attr('id');
	$('#baAccountDeposit').find('option:gt(0)').remove();
	if(bankIdDepositID == 'bankIdDeposit'){
		var postData = 'bankId=' + bankIdDeposit;
		var response = __doAjaxRequest('ContraVoucherEntry.html?bankAccountList','POST',postData,false,'json');
		var  optionsAsString='';
		
		$.each(response, function( key, value ) {
			optionsAsString += "<option value='" +key+"'>" + value + "</option>";
			});
		$('#baAccountDeposit').append(optionsAsString);
	}
	
}

function getBankAccountListRec(){
	
	var bankId = $('#bankIdRec').val();
	
	$('#baAccountRec').find('option:gt(0)').remove();
	if(bankId > 0){
		var postData = 'bankId=' + bankId;
		var response = __doAjaxRequest('ContraVoucherEntry.html?bankAccountList','POST',postData,false,'json');
		var  optionsAsString='';
		
		$.each(response, function( key, value ) {
			optionsAsString += "<option value='" +key+"'>" + value + "</option>";
			});
		$('#baAccountRec').append(optionsAsString);
	}
}



function getPacAndSacHeadCodesPay(){
	
	var bankAcId = $('#bankAccountPay').val(); 
	var bankAcIDTrnsID = $('#bankAccountPay').attr('id');
	
	if(bankAcIDTrnsID == 'bankAccountPay'){
		var postData = 'bankAcId=' + bankAcId;
		var response = __doAjaxRequest('ContraVoucherEntry.html?getSacHeadCodes','POST',postData,false,'json');
		var response2 = __doAjaxRequest('ContraVoucherEntry.html?getPacHeadCodes','POST',postData,false,'json');
		
		var svalueData='';
		var skeyData='';
		
		var pvalueData='';
		var pkeyData='';
		
		$.each(response, function( key, value ) {
			skeyData = key;
			svalueData =  value;
		});
		
		$.each(response2, function( key, value ) {
			pkeyData = key;
			pvalueData =  value;
		});
		
		$('#sacHeadIdPay').val(skeyData);
		$('#sacHeadIdPayDesc').val(svalueData);
		
		$('#pacHeadIdPay').val(pkeyData);
		$('#pacHeadIdPayDesc').val(pvalueData);
	}
}

function getPacAndSacHeadCodesRec(){
	
	
	var bankAcIdRec = $('#baAccountRec').val(); 
	if(bankAcIdRec > 0){
		
		var postData = 'bankAcId=' + bankAcIdRec;
		var response = __doAjaxRequest('ContraVoucherEntry.html?getSacHeadCodes','POST',postData,false,'json');
		var response2 = __doAjaxRequest('ContraVoucherEntry.html?getPacHeadCodes','POST',postData,false,'json');
		
		
		var svalueData='';
		var skeyData='';
		
		var pvalueData='';
		var pkeyData='';
		
		$.each(response, function( key, value ) {
			skeyData = key;
			svalueData =  value;
	
		});
		
		$.each(response2, function( key, value ) {
			pkeyData = key;
			pvalueData =  value;
			
		});
		
		$('#sacHeadIdRec').val(skeyData);
		$('#sacHeadIdRecDesc').val(svalueData);
		
		$('#pacHeadIdRec').val(pkeyData);
		$('#pacHeadIdRecDesc').val(pvalueData);
	}	
	
}

function getPacAndSacHeadCodesPayCashWth(){
	
	var bankAcIdWth = $('#baAccountWth').val(); 
	
	var postData = 'bankAcId=' + bankAcIdWth;
	var response = __doAjaxRequest('ContraVoucherEntry.html?getSacHeadCodes','POST',postData,false,'json');
	var response2 = __doAjaxRequest('ContraVoucherEntry.html?getPacHeadCodes','POST',postData,false,'json');
	
	var svalueData='';
	var skeyData='';
	
	var pvalueData='';
	var pkeyData='';
	
	$.each(response, function( key, value ) {
		skeyData = key;
		svalueData =  value;
	});
	
	$.each(response2, function( key, value ) {
		pkeyData = key;
		pvalueData =  value;
	});
	
	$('#sacHeadIdPayWth').val(skeyData);
	$('#sacHeadIdPayDescWth').val(svalueData);
	
	$('#pacHeadIdPayWth').val(pkeyData);
	$('#pacHeadIdPayDescWth').val(pvalueData);
}


function getPacAndSacHeadCodesPayCashDeposit(){
	
	var bankAcIdDeposit = $('#baAccountDeposit').val(); 
	
	var postData = 'bankAcId=' + bankAcIdDeposit;
	var response = __doAjaxRequest('ContraVoucherEntry.html?getSacHeadCodes','POST',postData,false,'json');
	var response2 = __doAjaxRequest('ContraVoucherEntry.html?getPacHeadCodes','POST',postData,false,'json');
	
	var svalueData='';
	var skeyData='';
	
	var pvalueData='';
	var pkeyData='';
	
	$.each(response, function( key, value ) {
		skeyData = key;
		svalueData =  value;
	});
	
	$.each(response2, function( key, value ) {
		pkeyData = key;
		pvalueData =  value;
	});
	
	$('#sacHeadIdRecDeposit').val(skeyData);
	$('#sacHeadIdDepositDesc').val(svalueData);
	
	$('#pacHeadIdRecDeposit').val(pkeyData);
	$('#pacHeadIdDepositDesc').val(pvalueData);
	
}

function disableInstruments(){
	
	var selectedMode = $('#cpdModePay :selected').text();
	
	if(selectedMode == 'Cheque'){
		$( "#chequebookDetid" ).prop( "disabled", false );
		$( "#coChequedate" ).prop( "disabled", false );
		$(".datepicker").datepicker('setDate', new Date());
		$( "#chequebookDetid" ).val('');
		$('#chequebookDetid').trigger('chosen:updated');
	}
	if(selectedMode == 'Bank'){
		
		$( "#chequebookDetid" ).prop( "disabled", true );
		/*$( "#coChequedate" ).val('');
		$( "#coChequedate" ).prop( "disabled", true );*/
		$( "#chequebookDetid" ).val('');
		$('#chequebookDetid').trigger('chosen:updated');
				
	}
	
	
}



function getChequeNos(){
	
	var errorList = [];
	
		var transactionDate = $('#transactionDateId').val();
		
		if (transactionDate == "" || transactionDate == null || transactionDate == undefined){
			errorList.push(getLocalMessage('Please select transaction date'));
			$("#baAccountidPay").val('').trigger('chosen:updated');
		}
		
		if (errorList.length > 0) {
			displayErrorsPage(errorList);
		}else {
			
	var bankAcId = $('#baAccountidPay').val();
	var bankAcIdRec = $('#baAccountidRec').val();
	//var bankId = $('#bankIdPay').val();
	//var data = "bankId="+bankId+"&bankAcId="+bankAcId;
	var data = "&bankAcId="+bankAcId;
	var errorList =[];
	
	if(bankAcId!=bankAcIdRec){

		$('#chequebookDetid').find('option:gt(0)').remove();
		var response = __doAjaxRequest('ContraVoucherEntry.html?getChequeNumbers','POST',data,false,'json');
		
		if(bankAcId!='' && bankAcId!=null && bankAcId!='undefined'){
			var balData = "&bankAcId="+bankAcId +"&transactionDate="+transactionDate;
			var responseBal = __doAjaxRequest('ContraVoucherEntry.html?getBankBalance','POST',balData,false,'json');
		}
		
		var selectedMode = $('#cpdModePay :selected').text();
		if(selectedMode == 'Cheque'){
			/*$( "#chequebookDetid" ).prop( "disabled", false );
			$( "#coChequedate" ).prop( "disabled", false );
			$(".datepicker").datepicker('setDate', new Date());*/
			var chequeNoMap = '';
			$.each(response,function(key,value){
				chequeNoMap += "<option value='" +key+"' selected>" + value + "</option>";
			});
			$('#chequebookDetid').append(chequeNoMap);
			$('#chequebookDetid').val('');
		}
		$('#bankBalance').val(responseBal);
		$("#baAccountidRec option[value="+bankAcId+"]").remove();
		$('#baAccountidRec').trigger('chosen:updated');
		$('#chequebookDetid').trigger('chosen:updated');
		
		var bankAc = $("#baAccountidPay option:selected").text();
		var payeeId = $('#payeeId').attr('id');
		createPayee(bankAc,payeeId);
		
		
		
	}
	else{
		errorList.push(getLocalMessage('Payment Bank Account and Receipt Bank Account cannot be same'));		
		displayErrorsPage(errorList);
		
	}
	
	/*if(selectedMode == 'Bank'){
		
		$( "#chequebookDetid" ).prop( "disabled", true );
		$( "#coChequedate" ).val('');
		$( "#coChequedate" ).prop( "disabled", true );
				
	}*/
	}
}


function validateRecptBankAc(){
	
	var bankAcId = $('#baAccountidPay').val();
	var bankAcIdRec =$('#baAccountidRec').val();
	var contraType = "T"
	var data = "&contraType="+contraType;
	var response = __doAjaxRequest('ContraVoucherEntry.html?checkTemplate','POST',data,false,'json');
	$('#templateExistFlagTrans').val(response);
	var errorList =[];
	if(bankAcId==bankAcIdRec){
		errorList.push(getLocalMessage('Payment Bank Account and Receipt Bank Account cannot be same'));		
		displayErrorsPage(errorList);
	}
	
	//var bankAcRec = $("#baAccountidRec option:selected").text();
	var bankAcRec = $("#baAccountidRec option:selected").text();;
	var paytToId = $('#payToTrans').attr('id');
	createPayTo(bankAcRec,paytToId);
}

function createPayTo(bankAccount,payToId){
	
	$('#'+payToId+'').val(bankAccount);
	
}


function createPayee(bankAccount,payeeId){
	
	$('#'+payeeId+'').val(bankAccount);
	
}

function getPayTo(){
	
	var errorList = [];
	
		var transactionDate = $('#transactionDateWithDrawId').val();
		
		if (transactionDate == "" || transactionDate == null || transactionDate == undefined){
			errorList.push(getLocalMessage('Please select transaction date'));
			$("#baAccountidPayWth").val('').trigger('chosen:updated');
		}
		
		if (errorList.length > 0) {
			displayErrorsPage(errorList);
		}else {
	
	var bankAc = $("#baAccountidPayWth option:selected").text();
	var payToId = $('#payToWth').attr('id');
	createPayTo(bankAc,payToId);
	var contraType ="W";
	var templData = "&contraType="+contraType;
	var response = __doAjaxRequest('ContraVoucherEntry.html?checkTemplate','POST',templData,false,'json');
	$('#templateExistFlagWth').val(response);
	
	var bankAcId = $('#baAccountidPayWth').val();
	//var data = "&bankAcId="+bankAcId;
	if(bankAcId!='' && bankAcId!=null && bankAcId!='undefined'){
		var balData = "&bankAcId="+bankAcId +"&transactionDate="+transactionDate;
		var responseBal = __doAjaxRequest('ContraVoucherEntry.html?getBankBalance','POST',balData,false,'json');
	}
	$('#bankBalanceWth').val(responseBal);
	
	getChequeNosCashWth();
	$('#chequebookDetidWth').val('').trigger('chosen:updated');	
	}
}

function getPayToDeposit(){
	
	var bankAc = $("#baAccountidRecDeposit option:selected").text();
	var payToId = $('#payToDeposit').attr('id');
	
	$('#'+payToId+'').val(bankAc);
	
	var contraType = "D";
	var templData = "&contraType="+contraType;
	var response = __doAjaxRequest('ContraVoucherEntry.html?checkTemplate','POST',templData,false,'json');
	$('#templateExistFlagDep').val(response);
	
}



function getChequeNosCashWth(){
	
	var bankAcIdWth = $('#baAccountidPayWth').val();
	//var bankId = $('#bankIdWth').val();
	var data = "bankAcId="+bankAcIdWth;
	
	$('#chequebookDetidWth').find('option:gt(0)').remove();
	
	var response = __doAjaxRequest('ContraVoucherEntry.html?getChequeNumbers','POST',data,false,'json');
	
	var selectedMode = $('#cpdModePayWth :selected').text();
	if(selectedMode == 'Cheque'){
		var chequeNoMap = '';
		$.each(response,function(key,value){
			
			chequeNoMap += "<option value='" +key+"' selected>" + value + "</option>";
			
		});
		
		$('#chequebookDetidWth').append(chequeNoMap);
		$('#chequebookDetidWth').val('');
	}
}

function saveContraEntry(element,type){
	
	var errorList = [];
	if(type == "T"){
		$("#cashWithDrawPanel").hide();
		$("#cashDepositPanel").hide();	
		
		errorList = validateTransferForm(errorList);
		if (errorList.length == 0) {
			var url = "ContraVoucherEntry.html?create";
			var formName = findClosestElementId(element, 'form');
			var theForm = '#' + formName;
			var requestData = __serializeForm(theForm);
			requestData = requestData+'&'+'transactionDate='+$('#transactionDateHidden').val();
			//var status = __doAjaxRequestForSave(url, 'post', requestData, false,'', element);
			var status = __doAjaxRequestValidationAccor(element,url,'post', requestData, false, 'html');
			if(status != false){
			var obj = $(status).find('#successfulFlag');
			if ($('.widget').html(status)) {
					if (obj.val() == 'Y') {
						showConfirmBox();
					}
			} else {
				$(".widget-content").html(status);
				$(".widget-content").show();
			}
		}
		} else {
			displayErrorsPage(errorList);
		}
		
	}
	if(type == "W"){
		$("#transferPanel").hide();
		$("#cashDepositPanel").hide();
		errorList = validateWithdrawForm(errorList);
		if (errorList.length == 0) {
			var url = "ContraVoucherEntry.html?create";
			var formName = findClosestElementId(element, 'form');
			var theForm = '#' + formName;
			var requestData = __serializeForm(theForm);
			requestData = requestData+'&'+'transactionDate='+$('#transactionDateHidden').val();
			//var status = __doAjaxRequestForSave(url, 'post', requestData, false,'', element);
			var status = __doAjaxRequestValidationAccor(element,url,'post', requestData, false, 'html');
				if(status!=false){
				var obj = $(status).find('#successfulFlag');
				if ($('.content').html(status)) {
					if (obj.val() == 'Y') {
	
						showConfirmBox();
					}
				} else {
					$(".widget-content").html(status);
					$(".widget-content").show();
				}
			}
		} else {
			displayErrorsPage(errorList);
		}
		
	}
	if(type == "D"){
		$("#cashWithDrawPanel").hide();
		$("#transferPanel").hide();	
		var depoReceivedFrom = $("#baAccountidRecDeposit option:selected").text();
		$('#payeeId').val(depoReceivedFrom);
		errorList = validateDepositForm(errorList);
		if (errorList.length == 0) {
			var url = "ContraVoucherEntry.html?create";
			var formName = findClosestElementId(element, 'form');
			var theForm = '#' + formName;
			var requestData = __serializeForm(theForm);
			requestData = requestData+'&'+'transactionDate='+$('#transactionDateHidden').val();
			//var status = __doAjaxRequestForSave(url, 'post', requestData, false,'', element);
			var status = __doAjaxRequestValidationAccor(element,url,'post', requestData, false, 'html');
			if(status!=false){
				var obj = $(status).find('#successfulFlag');
				if ($('.content').html(status)) {
					if (obj.val() == 'Y') {
	
						showConfirmBox();
					}
				} else {
					$(".widget-content").html(status);
					$(".widget-content").show();
				}
			}
		} else {
			displayErrorsPage(errorList);
		}
		
	}
	//return saveOrUpdateForm(element, 'Saved Successfully', 'ContraVoucherEntry.html', 'create');

}


function validateTransferForm(errorList){
	
	var coAmountPayTrns = $("#coAmountPayTrns" ).val();
	if (coAmountPayTrns != "" ){
	if (coAmountPayTrns == 0) {
		errorList.push(getLocalMessage('Please enter valid Amount'));
		}
	}

	var transactionDateId = $("#transactionDateId" ).val();
	var coChequedate = $("#coChequedate" ).val();
	
	if(transactionDateId!=null)
		{
		errorList = validatedate(errorList,'transactionDateId');
		if (errorList.length == 0) {
			var response =__doAjaxRequest('AccountReceiptEntry.html?ActualSLIDate', 'GET', {}, false,'json');
			if(response == "Y"){
				errorList.push("SLI Prefix is not configured");
			}else{
			var pattern = /(\d{2})\/(\d{2})\/(\d{4})/;
			var date = new Date($("#transactionDateId").val().replace(pattern,'$3-$2-$1'));
			var sliDate = new Date(response.replace(pattern,'$3-$2-$1'));
			if (date < sliDate) {
				errorList.push("Transaction date can not be less than SLI date");
				}
			 }
		  }
		}
	
	if(coChequedate!=null)
		{
		errorList = validatedate(errorList,'coChequedate');
		if (errorList.length == 0) {
			var response =__doAjaxRequest('AccountReceiptEntry.html?ActualSLIDate', 'GET', {}, false,'json');
			if(response == "Y"){
				errorList.push("SLI Prefix is not configured");
			}else{
			var pattern = /(\d{2})\/(\d{2})\/(\d{4})/;
			var date = new Date($("#coChequedate").val().replace(pattern,'$3-$2-$1'));
			var sliDate = new Date(response.replace(pattern,'$3-$2-$1'));
			if (date < sliDate) {
				errorList.push("Cheque date can not be less than SLI date");
				}
			 }
		  }
		}
	/*var coEntryDate = $("#coEntryDate").val();
	if (coEntryDate == "" || coEntryDate == null) {
		errorList.push(getLocalMessage('Please enter Transaction Date'));
	}*/
	
/*	var cpdModePay = $("#cpdModePay").val();
	if (cpdModePay == "" || cpdModePay == null) {
		errorList.push(getLocalMessage('Please select Mode'));
	} 
	
	var baAccountidPay = $("#baAccountidPay").val();
	if (baAccountidPay == "" || baAccountidPay == null) {
		errorList.push(getLocalMessage('Please select Bank Account for Payment'));
	}
	
	var baAccountidRec = $("#baAccountidRec").val();
	if (baAccountidRec == "" || baAccountidRec == null) {
		errorList.push(getLocalMessage('Please select Bank Account for Receipt'));
	}
	
	if (cpdModePay != '8') {
		
		var chequebookDetid = $("#chequebookDetid").val();
		if (chequebookDetid == "" || chequebookDetid == null) {
			errorList.push(getLocalMessage('Please select Instrument No'));
		}
		var coChequedate = $("#coChequedate").val();
		if (coChequedate == "" || coChequedate == null) {
			errorList.push(getLocalMessage('Please enter Instrument Date'));
		}
		
		 if (new Date(coChequedate) > new Date()) {
			 errorList.push("Instrument Date cannot be greater than current date");
		 }
		
		
	}
	var coAmountPayTrns = $("#coAmountPayTrns").val();
	if (coAmountPayTrns == "" || coAmountPayTrns == null) {
		errorList.push(getLocalMessage('Please enter Amount to Pay'));
	}
	var baAccountidRec = $("#baAccountidRec").val();
	if (baAccountidRec == "" || baAccountidRec == null) {
		errorList.push(getLocalMessage('Please select Bank Acocunt for Receipt'));
	}
	
	if(baAccountidPay==baAccountidRec){
		errorList.push(getLocalMessage('Payment Bank Account and Receipt Bank Account cannot be same'));
	}
	var bankBalance = $("#bankBalance").val();
	if(parseInt(coAmountPayTrns)>parseInt(bankBalance)){
		errorList.push(getLocalMessage('Bank balance is insufficient'));
	}

	var remarkPay = $("#coRemarkPay").val();
	if (remarkPay == "" || remarkPay == null) {
		errorList.push(getLocalMessage('Please enter Description'));
	}*/
	
	
	var templateExistFlagTrans = $("#templateExistFlagTrans").val();
	if(templateExistFlagTrans=="N"){
		errorList.push(getLocalMessage('Contra Voucher Template is not defined.'));
	}
	
	return errorList;
}

function validateWithdrawForm(errorList){
	
	var coAmountPayWth = $("#coAmountPayWth" ).val();
	if (coAmountPayWth != "" ){
	if (coAmountPayWth == 0) {
		errorList.push(getLocalMessage('Please enter valid Withdrawal Amount'));
		}
	}
	
	var transactionDateWithDrawId = $("#transactionDateWithDrawId" ).val();
	var coChequedateWth = $("#coChequedateWth" ).val();
	
	if(transactionDateWithDrawId!=null)
		{
		errorList = validatedate(errorList,'transactionDateWithDrawId');
		if (errorList.length == 0) {
			var response =__doAjaxRequest('AccountReceiptEntry.html?ActualSLIDate', 'GET', {}, false,'json');
			if(response == "Y"){
				errorList.push("SLI Prefix is not configured");
			}else{
			var pattern = /(\d{2})\/(\d{2})\/(\d{4})/;
			var date = new Date($("#transactionDateWithDrawId").val().replace(pattern,'$3-$2-$1'));
			var sliDate = new Date(response.replace(pattern,'$3-$2-$1'));
			if (date < sliDate) {
				errorList.push("Transaction date can not be less than SLI date");
			  }
			}
		  }
		}
	
	if(coChequedateWth!=null)
		{
		errorList = validatedate(errorList,'coChequedateWth');
		if (errorList.length == 0) {
			var response =__doAjaxRequest('AccountReceiptEntry.html?ActualSLIDate', 'GET', {}, false,'json');
			if(response == "Y"){
				errorList.push("SLI Prefix is not configured");
			}else{
			var pattern = /(\d{2})\/(\d{2})\/(\d{4})/;
			var date = new Date($("#coChequedateWth").val().replace(pattern,'$3-$2-$1'));
			var sliDate = new Date(response.replace(pattern,'$3-$2-$1'));
			if (date < sliDate) {
				errorList.push("Cheque date can not be less than SLI date");
			  }
			}
		  }
		}
	/*var coEntryDate = $("#coEntryDateWth").val();
	if (coEntryDate == "" || coEntryDate == null) {
		errorList.push(getLocalMessage('Please enter Transaction Date'));
	}*/
	
/*	var baAccountidPay = $("#baAccountidPayWth").val();
	if (baAccountidPay == "" || baAccountidPay == null) {
		errorList.push(getLocalMessage('Please select Bank Account for Payment'));
	}
	
	var cpdModePay = $("#cpdModePayWth").val();
	if (cpdModePay == "" || cpdModePay == null) {
		errorList.push(getLocalMessage('Please select Mode'));
	}
	
	var chequebookDetid = $("#chequebookDetidWth").val();
	if (chequebookDetid == "" || chequebookDetid == null) {
		errorList.push(getLocalMessage('Please select Instrument No'));
	}
	var coChequedate = $("#coChequedateWth").val();
	if (coChequedate == "" || coChequedate == null) {
		errorList.push(getLocalMessage('Please enter Instrument Date'));
	}
	if (new Date(coChequedate) > new Date()) {
		 errorList.push("Instrument Date cannot be greater than current date");
	 }
	
	
	var coAmountPayWth = $("#coAmountPayWth").val();
	if (coAmountPayWth == "" || coAmountPayWth == null) {
		errorList.push(getLocalMessage('Please enter Withdrawal amount'));
	}
	
	var remarkPay = $("#coRemarkPayWth").val();
	if (remarkPay == "" || remarkPay == null) {
		errorList.push(getLocalMessage('Please enter Description'));
	}
	
	var bankBalanceWth = $("#bankBalanceWth").val();
	if(parseInt(coAmountPayWth)>parseInt(bankBalanceWth)){
		errorList.push(getLocalMessage('Bank balance is insufficient'));
	}*/
	
	var templateExistFlagWth = $("#templateExistFlagWth").val();
	if(templateExistFlagWth=="N"){
		errorList.push(getLocalMessage('Contra Voucher Template is not defined.'));
	}
	
	return errorList;
}

function validateDepositForm(errorList){
	var coAmountRecDeposit = $.trim($("#coAmountRecDeposit").val());
	var transactionDateDeposit= $('#transactionDateDepositId').val();
	var baAccountidRecDeposit= $('#baAccountidRecDeposit').val();
	var coRemarkRecDeposit= $.trim($('#coRemarkRecDeposit').val());
	
	
	if (transactionDateDeposit == '' || transactionDateDeposit == undefined) {
		errorList.push(getLocalMessage('Please select Transaction Date'));
	} if (baAccountidRecDeposit == '' ||baAccountidRecDeposit == '0' || baAccountidRecDeposit == undefined) {
		errorList.push(getLocalMessage('Please select Bank Name'));
	} if (coAmountRecDeposit == '' || coAmountRecDeposit == '0' || coAmountRecDeposit == undefined) {
		errorList.push(getLocalMessage('Please enter valid Amount'));
	} if (coRemarkRecDeposit == '' || coRemarkRecDeposit == undefined) {
		errorList.push(getLocalMessage('Please enter Description'));
	}
	if(transactionDateDeposit!=null)
		{
		errorList = validatedate(errorList,'transactionDateDepositId');
		if (errorList.length == 0) {
			var response =__doAjaxRequest('AccountReceiptEntry.html?ActualSLIDate', 'GET', {}, false,'json');
			if(response == "Y"){
				errorList.push("SLI Prefix is not configured");
			}else{
			var pattern = /(\d{2})\/(\d{2})\/(\d{4})/;
			var date = new Date($("#transactionDateDepositId").val().replace(pattern,'$3-$2-$1'));
			var sliDate = new Date(response.replace(pattern,'$3-$2-$1'));
			if (date < sliDate) {
				errorList.push("Transaction date can not be less than SLI date");
			  }
			}
		  }
		}
	/*var coEntryDate = $("#coEntryDateDeposit").val();
	if (coEntryDate == "" || coEntryDate == null) {
		errorList.push(getLocalMessage('Please enter Transaction Date'));
	}*/
	
/*	var baAccountidRecDeposit = $("#baAccountidRecDeposit").val();
	if (baAccountidRecDeposit == "" || baAccountidRecDeposit == null) {
		errorList.push(getLocalMessage('Please select Bank Account'));
	}
	
	var coAmountRecDeposit = $("#coAmountRecDeposit").val();
	if (coAmountRecDeposit == "" || coAmountRecDeposit == null) {
		errorList.push(getLocalMessage('Please enter Deposit amount'));
	}*/
	
	/*var coRemarkRecDeposit = $("#coRemarkRecDeposit").val();
	if (coRemarkRecDeposit == "" || coRemarkRecDeposit == null) {
		errorList.push(getLocalMessage('Please enter Description'));
	}*/
	
	
	var total = $("#total").val();
	if (total !="0" && total !="") {
	if (coAmountRecDeposit !=total) {
		errorList.push(getLocalMessage('Denomination total amount should be equal to deposit amount.'));
	}else{
		$('#errorDivId').hide();
		}
	}
	
	if (total=="0" || total =="") {
		errorList.push(getLocalMessage('Please enter denominations'));
	}
	/*$('.denomClass').each(function(i) {
		denom = $('#denomination'+i).val();
		if(denom==""){
			
			errorList.push(getLocalMessage('Please enter denominations'));
		}
		
	});*/
	
	var templateExistFlagDep = $("#templateExistFlagDep").val();
	if(templateExistFlagDep=="N"){
		errorList.push(getLocalMessage('Contra Voucher Template is not defined.'));
	}
	
	
	return errorList;
}


function displayErrorsPage(errorList){
	if (errorList.length > 0) {

		var errMsg = '<ul>';
		$.each(errorList, function(index) {
			errMsg += '<li> <i class="fa fa-exclamation-circle"></i>&nbsp;'
					+ errorList[index] + '</li>';
		});
		errMsg += '</ul>';

		$('#errorId').html(errMsg);
		$('#errorDivId').show();
		$('html,body').animate({
			scrollTop : 0
		}, 'slow');
		return false;
	}
}


function showConfirmBox() {
	var errMsgDiv = '.msg-dialog-box';
	var message = '';
	var cls = 'Proceed';
	
	message += '<h5 class=\'text-center text-blue-2 padding-5\'>'
			+ "Transaction Saved Successfully" + '</h5>';
	message += '<div class=\'text-center\'><input type=\'button\' class= "btn btn-success" value=\''
			+ cls + '\'  id=\'btnNo\' onclick="proceed()"/></div>';
	$(errMsgDiv).addClass('ok-msg').removeClass('warn-msg');
	$(errMsgDiv).html(message);
	$(errMsgDiv).show();
	$('#btnNo').focus();
	showModalBox(errMsgDiv);
}


function proceed() {
	
	var url = "ContraVoucherEntry.html?contraVoucherReport";
    var returnData = __doAjaxRequest(url, 'post', null, false);
	
	$(errMsgDiv).show('false');
	   $.fancybox.close();
		$('.widget').html(returnData);
	
	/*window.location.href = 'ContraVoucherEntry.html';*/
}




/*function getAmount(count){
	
	var descCash = $('#denomDesc'+count).val();
	var denom = $('#denomination'+count).val();
	
	var amount  = parseInt(descCash) * parseInt(denom);
	$('#amount'+count).val(amount);
	
	var total=0;
	var coins = $('#coins').val();
	var rowCount = $('.table-condensed tr').length;
	
	for (var i = 0; i < rowCount - 4; i++) {
	
		total += parseInt($("#amount" + i).val());
		
		if(isNaN(total)){
			total = 0;
		}
		if(coins==""){
			coins = 0;
		}
	if(coins!=""){
		$("#total").val(total+parseFloat(coins));
	}
	else{
		$("#total").val(total);
		
	}
	}
}*/


function getAmount(count){
	
	var descCash = $('#denomDesc'+count).val();
	var denom = 0 ;
	if( $('#denomination'+count).val() != '' && $('#denomination'+count).val() >0)
		{
		 denom = $('#denomination'+count).val();
		
		}
	
	 var amount  = parseFloat(descCash) * parseFloat(denom);
		$('#amount'+count).val(amount);
	
	var total=0;
	var coins = $('#coins2').val();
	var rowCount = $('.table-condensed tr').length;

	for (var i = 0; i < rowCount -2; i++) {
	  
		total += parseFloat($("#amount" + i).val());
	
	}
	
	$("#total").val(total.toFixed(2));
}

$( document ).ready(function() {
	$('.denomClass').each(function(i) {
		getAmount(i);
	});
});



function clearTransferForm(){

	$('#cpdModePay').val("");
	//$('#baAccountidPay').val("");
	$('#baAccountidPay').val('').trigger('chosen:updated');
	$('#bankAccountPay').val("Select");
	$('#pacHeadIdPayDesc').val("");
	$('#sacHeadIdPayDesc').val("");
	$('#coAmountPayTrns').val("");
	$('#coAmountRecTrns').val("");
	$('#chequebookDetid').val("");
	$('#coRemarkPay').val("");
	//$('#baAccountidRec').val("");
	$('#baAccountidRec').val('').trigger('chosen:updated');
	$('#bankAccountRec').val("Select");
	$('#payToTrans').val("");
}

function clearWithdrawalForm(){
	
	$('#baAccountidPayWth').val('').trigger('chosen:updated');
	$('#bankIdWth').val("Select");
	$('#baAccountWth').val("Select");
	$('#pacHeadIdPayDescWth').val("");
	$('#sacHeadIdPayDescWth').val("");
	$('#coAmountPayWth').val("");
	//$('#cpdModePayWth').val("");
	$('#chequebookDetidWth').val("");
	$('#coRemarkPay').val("");
	$('#coRemarkPayWth').val("");
	$('#payToWth').val("");
}

function clearDepositForm(){
	
	$('#baAccountidRecDeposit').val('').trigger('chosen:updated');
	$('#bankIdDeposit').val("Select");
	$('#baAccountDeposit').val("Select");
	$('#pacHeadIdDepositDesc').val("");
	$('#sacHeadIdDepositDesc').val("");
	$('#coAmountRecDeposit').val("");
	$('#cpdModeRecDeposit').val("Select");
	$('#chequebookDetidWth').val("Select");
	$('#coRemarkRecDeposit').val("");
	$('#total').val("");
	
	var rowCount = $('.table-condensed tr').length;
	
	for (var i = 0; i < rowCount - 4; i++) {
		$('#denomination' + i).val("");
		$("#amount" + i).val("0");
	
	}
	
}

function checkPettyCashBalanceExists(){
	
	var errorList = [];
	
		var transactionDate = $('#transactionDateDepositId').val();
		var coAmountRecDeposit = $('#coAmountRecDeposit').val();
		
		if (transactionDate == "" || transactionDate == null || transactionDate == undefined){
			errorList.push(getLocalMessage('Please select transaction date'));
			$('#coAmountRecDeposit').val("");
		}
		
		if (errorList.length > 0) {
			displayErrorsPage(errorList);
		}else {
			var balData = "&transactionDate="+transactionDate;
			var responseBal = __doAjaxRequest('ContraVoucherEntry.html?getPettyCashAmount','POST',balData,false,'json');
			if(parseFloat(responseBal) < 0){
				errorList.push("Petty cash balance is insufficient/ negative amount : Current Petty Cash A/c Balance is -> "+ responseBal +"");
				$('#coAmountRecDeposit').val("");
				displayErrorsPage(errorList);
			}else if(parseFloat(coAmountRecDeposit)>parseFloat(responseBal.toFixed(2))){
				errorList.push("Petty cash balance is insufficient : Current Petty Cash A/c Balance is -> "+ responseBal +"");
				$('#coAmountRecDeposit').val("");
				displayErrorsPage(errorList);
			}else{
				$('#errorDivId').hide();
			}			
		}
}


function validateChequeDate(){

	var errorList = [];
	
	var transactionDate = $('#transactionDateId').val();
	if (transactionDate == "" || transactionDate == null || transactionDate == undefined){
		errorList.push(getLocalMessage('Please select transaction date'));
		$("#coChequedate").val("");
	}
	if (errorList.length > 0) {
		displayErrorsPage(errorList);
	}else {
	var from = $("#transactionDateId").val().split("/");
	var transactionDate = new Date(from[2], from[1] - 1, from[0]);
	var to = $("#coChequedate").val().split("/");
	var instrumentDate = new Date(to[2], to[1] - 1, to[0]);
	
	if((transactionDate != "" && transactionDate != null) && (instrumentDate != "" && instrumentDate != null)){
		if(instrumentDate > transactionDate){
			errorList.push("Instrument date should not be greater than transaction date");
			$("#coChequedate").val("");
		}
	}
	if (errorList.length > 0) {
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
	}
}

function validateChequeDateWith(){

	var errorList = [];
	
	var transactionDate = $('#transactionDateWithDrawId').val();
	if (transactionDate == "" || transactionDate == null || transactionDate == undefined){
		errorList.push(getLocalMessage('Please select transaction date'));
		$("#coChequedateWth").val("");
	}
	if (errorList.length > 0) {
		displayErrorsPage(errorList);
	}else {
	var from = $("#transactionDateWithDrawId").val().split("/");
	var transactionDate = new Date(from[2], from[1] - 1, from[0]);
	var to = $("#coChequedateWth").val().split("/");
	var instrumentDate = new Date(to[2], to[1] - 1, to[0]);
	
	if((transactionDate != "" && transactionDate != null) && (instrumentDate != "" && instrumentDate != null)){
		if(instrumentDate > transactionDate){
			errorList.push("Instrument date should not be greater than transaction date");
			$("#coChequedateWth").val("");
		}
	}
	if (errorList.length > 0) {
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
	}
}

function printdiv(printpage)
{
	var headstr = "<html><head><title></title></head><body>";
	var footstr = "</body>";
	var newstr = document.all.item(printpage).innerHTML;
	var oldstr = document.body.innerHTML;
	document.body.innerHTML = headstr+newstr+footstr;
	window.print();
	document.body.innerHTML = oldstr;
	return false;
}