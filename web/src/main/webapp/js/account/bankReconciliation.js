
$("#tbBankReconciliation").validate({
	
	onkeyup: function(element) {
	       this.element(element);
	       console.log('onkeyup fired');
	 },
	onfocusout: function(element) {
	       this.element(element);
	       console.log('onfocusout fired');
	}
});

var dsgid = '';
var dsgid = '';
var lastsel3;
$(function() {
	
	$("#grid").jqGrid(
			{
				url : "BankReconciliation.html?getGridData",
				datatype : "json",
				mtype : "POST",
				colNames : ['', getLocalMessage('budget.reappropriation.master.transactiondate'), getLocalMessage('account.cheque.cash.transaction'), getLocalMessage('challan.receipt.amount.Instrument'),getLocalMessage('accounts.receipt.cheque_dd_date'),getLocalMessage('bill.amount'),getLocalMessage('accounts.clearance.date'),"",],//"Edit","View"
				colModel : [
				             {name : "bankReconciliationId",width : 20,sortable : true,searchoptions: { "sopt": ['cn', 'bw', 'eq', 'ne', 'lt', 'le', 'gt', 'ge', 'bn', 'ew', 'en', 'nc', 'nu', 'nn', 'in', 'ni']}, hidden:true}, 
				             /*{name : "prBudgetCode",width : 20,sortable : true,searchoptions: { "sopt": ['cn', 'bw', 'eq', 'ne', 'lt', 'le', 'gt', 'ge', 'bn', 'ew', 'en', 'nc', 'nu', 'nn', 'in', 'ni'] }},*/
				             {name : "transactionDate", width : 50,align : 'center',sortable : true,searchoptions: { "sopt": ['cn', 'bw', 'eq', 'ne', 'lt', 'le', 'gt', 'ge', 'bn', 'ew', 'en', 'nc', 'nu', 'nn', 'in', 'ni'] }}, 
				             {name : "transactionNo",width : 40,align : 'center', sortable : true,searchoptions: { "sopt": ['cn', 'bw', 'eq', 'ne', 'lt', 'le', 'gt', 'ge', 'bn', 'ew', 'en', 'nc', 'nu', 'nn', 'in', 'ni'] }},
				             /*{name : "type",width : 30,align : 'center',sortable : true, searchoptions: { "sopt": ['cn', 'bw', 'eq', 'ne', 'lt', 'le', 'gt', 'ge', 'bn', 'ew', 'en', 'nc', 'nu', 'nn', 'in', 'ni'] }},*/ 
				             {name : "chequeddno",width : 40,align : 'center',sortable : true, searchoptions: { "sopt": ['cn', 'bw', 'eq', 'ne', 'lt', 'le', 'gt', 'ge', 'bn', 'ew', 'en', 'nc', 'nu', 'nn', 'in', 'ni'] }},
				             {name : "chequedddate",width : 50,align : 'center',sortable : true, searchoptions: { "sopt": ['cn', 'bw', 'eq', 'ne', 'lt', 'le', 'gt', 'ge', 'bn', 'ew', 'en', 'nc', 'nu', 'nn', 'in', 'ni'] }},
				             {name : "amount",width : 40,align : 'right',sortable : true, searchoptions: { "sopt": ['cn', 'bw', 'eq', 'ne', 'lt', 'le', 'gt', 'ge', 'bn', 'ew', 'en', 'nc', 'nu', 'nn', 'in', 'ni'] }},
				             {name : "date",width : 50,align : 'center', editable: true,sorttype:"date", searchoptions: { "sopt": ['cn', 'bw', 'eq', 'ne', 'lt', 'le', 'gt', 'ge', 'bn', 'ew', 'en', 'nc', 'nu', 'nn', 'in', 'ni'] }},
				             {name : "id",index:'id',width : 20,sortable : true,searchoptions: { "sopt": ['cn', 'bw', 'eq', 'ne', 'lt', 'le', 'gt', 'ge', 'bn', 'ew', 'en', 'nc', 'nu', 'nn', 'in', 'ni']}, hidden:true},
				             /*{ name: 'bankReconciliationId', index: 'bankReconciliationId', width:20, align: 'center', edittype:'radio',formatter:viewChecklistMst, editoptions: { value: "Yes:No" },
				          			formatoptions: { disabled: false },
				      		 },*/
				             //{name: '', index: 'bankReconciliationId', width:20 , align: 'center !important',formatter:addLink,search :false}
				             //{name : 'bankReconciliationId',index : 'bankReconciliationId',width : 20,align : 'center',formatter : returnEditUrl,editoptions : {value : "Yes:No"},formatoptions : {disabled : false},search:false}, 
				             //{name : 'bankReconciliationId',index : 'bankReconciliationId',width : 20,align : 'center',formatter : returnViewUrl,editoptions : {value : "Yes:No"},formatoptions : {disabled : false},search:false}
				            ],
				        		
				pager : "#pagered",
				rowNum : 30,
				rowList : [ 5, 10, 20, 30 ],
				sortname : "bankReconciliationId",
				sortorder : "desc",
				height : 'auto', 
				viewrecords : true,
				gridview : true,
				loadonce : true,
				//multiselect : true,
				jsonReader : {
					root : "rows",
					page : "page",
					total : "total",
					records : "records",
					repeatitems : false,
				},
				autoencode : true,
				caption : "Cheque Dishonour List",
				
				formatter: function (v) {
				    // uses "c" for currency formatter and "n" for numbers
				    return Globalize.format(Number(v), "c");
				},
				unformat: function (v) {
				    return Globalize.parseFloat(v);
				},
				
				onSelectRow: function(id){
						jQuery('#grid').jqGrid('restoreRow',id);
						jQuery('#grid').jqGrid('editRow',id,true,pickdates);
						//changeValidClearanceDate(id);
				},
				
			});
	 jQuery("#grid").jqGrid('navGrid','#pagered',{edit:false,add:false,del:false,search:true,refresh:false}); 
	// $("#pagered_left").css("width", "");
});


function pickdates(id){
	//alert("id"+id);
	jQuery("#"+id+"_date","#grid").datepicker({dateFormat : 'dd/mm/yy',
		changeMonth : true,
		minDate : $("#transactionDate"+id).val(),
		maxDate : '-0d',
		changeYear : true,
		onSelect: function() { changeValidClearanceDate(id); }});
	 
	$("#"+id+"_date").attr('readonly',true);
	
	 
}

//$("#"+id+"_date").click(function() {
	function changeValidClearanceDate(id){
	
	$('.error-div').hide();
	var errorList = [];
	if($('#date'+id).val()!=null)
		{
	errorList = validatedate(errorList,'date'+id);	
		}
	
	var maxDate = ($('#transactionDate'+id).val());
	var minDate = ($('#date'+id).val());
	
	if((maxDate != "" && maxDate != null) && (minDate != "" && minDate != null)){
	var arr = minDate.split('/');
	var day=arr[0];
	var month=arr[1];
	var year=arr[2];
	var curArr = month+"/"+day+"/"+year;
	
	var arry = maxDate.split('/');
	var day=arry[0];
	var month=arry[1];
	var year=arry[2];
	var curArry = month+"/"+day+"/"+year;
	
	var D1 = new Date(curArry); 
	var D2 = new Date(curArr); 

	if(D2>=D1)
	{
	  
	}
	else{
		errorList.push(getLocalMessage('Clearance date should be equal or greater than transaction date.'));
		$("#date"+id).val("");
		}
	}
	if (errorList.length == 0) {
		var response =__doAjaxRequest('AccountReceiptEntry.html?ActualSLIDate', 'GET', {}, false,'json');
		if(response == "Y"){
			errorList.push("SLI Prefix is not configured");
		}else{
		var pattern = /(\d{2})\/(\d{2})\/(\d{4})/;
		var date = new Date($("#date").val().replace(pattern,'$3-$2-$1'));
		var sliDate = new Date(response.replace(pattern,'$3-$2-$1'));
		if (date < sliDate) {
			errorList.push("Clearance date can not be less than SLI date");
		  } 
		}
	}
	 if(errorList.length>0){
	    	var errorMsg = '<ul>';
	    	$.each(errorList, function(index){
	    		errorMsg +='<li><i class="fa fa-exclamation-circle"></i>&nbsp;' + errorList[index] + '</li>';
	    		
	    	});
	    	errorMsg +='</ul>';			    	
	    	$('#errorId').html(errorMsg);
	    	$('#errorDivId').show();
			$('html,body').animate({ scrollTop: 0 }, 'slow');
	    		    	
	 }
}

function addLink(cellvalue, options, rowdata) 
{
   return "<a class='btn btn-blue-3 btn-sm viewBugopnBalMasterClass' title='View'value='"+rowdata.bankReconciliationId+"' bankReconciliationId='"+rowdata.bankReconciliationId+"' ><i class='fa fa-building-o'></i></a> ";
   		 /*"<a class='btn btn-warning btn-sm editBugopnBalMasterClass' title='Edit'value='"+rowdata.bankReconciliationId+"' bankReconciliationId='"+rowdata.bankReconciliationId+"' ><i class='fa fa-pencil'></i></a> ";*/
}

function viewChecklistMst(cellValue, options, rowdata, action) {
	var myVar = rowdata.bankReconciliationId;
    return "<a href='#'  return false; class='viewClass' value='"+myVar+"'><img src='css/images/view.png' width='20px' alt='View Cheque Dishonour' title='View Cheque Dishonour' /></a>";
}

$(function() {		
	$(document).on('click', '.viewClass', function() {
		var gr = jQuery("#grid").jqGrid('getGridParam','selrow');	
		
		var url = "BankReconciliation.html?viewData";
		var string = $(this).attr('value');
		var d = string.split(","); 
		var bankReconciliationId=Number.parseInt(d[0]);
		
		//var docGroup=d[1];
		
		var returnData = {"bankReconciliationId" : bankReconciliationId};
		
		$.ajax({
			url : url,
			datatype: "json",
	        mtype: "POST",
			data : returnData,
			success : function(response) {
				var divName = '.child-popup-dialog';
				$(divName).removeClass('ajaxloader');
				$(divName).html(response);
				showModalBox(divName);
			},
			error : function(xhr, ajaxOptions, thrownError) {
				var errorList = [];
				errorList.push(getLocalMessage("admin.login.internal.server.error"));
				
				showError(errorList);
			}
		});			
	});
});

function returnisdeletedUrl(cellValue, options, rowdata, action) {

	if (rowdata.isdeleted == '0') {
		return "<a href='#'  class='fa fa-check-circle fa-2x green '   value='"
				+ rowdata.isdeleted
				+ "'  alt='Designation is Active' title='Designation is Active'></a>";
	} else {
		return "<a href='#'  class='fa fa-times-circle fa-2x red ' value='"
				+ rowdata.isdeleted
				+ "' alt='Designation is  INActive' title='Designation is InActive'></a>";
	}

}
/*function returnEditUrl(cellValue, options, rowdata, action) {
	bankReconciliationId = rowdata.bankReconciliationId;
	return "<a href='#'  return false; class='editBugopnBalMasterClass' value='"+bankReconciliationId+"'><img src='css/images/edit.png' width='20px' alt='Edit  Master' title='Edit  Master' /></a>";
}
*/
/*function returnViewUrl(cellValue, options, rowdata, action) {

	return "<a href='#'  return false; class='viewBugopnBalMasterClass' value='"+bankReconciliationId+"'><img src='css/images/grid/view-icon.png' width='20px' alt='View  Master' title='View  Master' /></a>";
}*/

function returnDeleteUrl(cellValue, options, rowdata, action) {

	return "<a href='#'  return false; class='deleteDesignationClass fa fa-trash-o fa-2x'  alt='View  Master' title='Delete  Master'></a>";
}

$(document).ready(function() {
	$('.error-div').hide();
	var Error_Status = '${Errore_Value}';
	
	$(".datepicker").datepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		minDate : $("#rdChequedddate").val(),
		maxDate : '-0d',
		changeYear : true
	});

});

function closeOutErrBox() {
	$('.error-div').hide();
}


$(function() {	
	$(document).on('click', '.createData', function() {
	
		var $link = $(this);
		/*var spId = $link.closest('tr').find('td:eq(0)').text();*/
		var bankReconciliationId = 1;
		var url = "BankReconciliation.html?form";
		var requestData = "bankReconciliationId=" + bankReconciliationId  + "&MODE_DATA=" + "ADD";
		var returnData =__doAjaxRequest(url,'post',requestData,false);
		
		var divName = ".content";
		$(divName).removeClass('ajaxloader');
		$(divName).html(returnData);
		
		return false;		
	});			
	
	$(document).on('click', '.editBugopnBalMasterClass', function() {
		var errorList = [];
		var $link = $(this);
		/* var paAdjid = $link.closest('tr').find('td:eq(0)').text(); */
		var bankReconciliationId = $link.closest('tr').find('td:eq(0)').text(); 
		var authStatus = $link.closest('tr').find('td:eq(5)').text();
		var url = "BankReconciliation.html?update";
		var requestData = "bankReconciliationId=" + bankReconciliationId + "&MODE_DATA=" + "EDIT";
		var returnData = __doAjaxRequest(url, 'post', requestData, false);
		if(authStatus!="Inactive"){
			$('.content').html(returnData);
		}
		else{
			errorList.push("It is already Inactive so EDIT is not allowed!");
			if(errorList.length>0){
		    	var errorMsg = '<ul>';
		    	$.each(errorList, function(index){
		    		errorMsg +='<li><i class="fa fa-exclamation-circle"></i>&nbsp;' + errorList[index] + '</li>';
		    	});
		    	errorMsg +='</ul>';
		    	$('#errorId').html(errorMsg);
		    	$('#errorDivId').show();
				$('html,body').animate({ scrollTop: 0 }, 'slow');	    	
		    }
		}
		
	});
	
	$(document)
	.on(
			'click',
			'.viewBugopnBalMasterClass',
			function() {
				var $link = $(this);
				var bankReconciliationId = $link.closest('tr').find('td:eq(0)').text();
				var url = "BankReconciliation.html?formForView";
				var requestData = "bankReconciliationId=" + bankReconciliationId + "&MODE_DATA=" + "VIEW";
				var returnData =__doAjaxRequest(url,'post',requestData,false);
				var divName = '.content';
				$(divName).removeClass('ajaxloader');
				$(divName).html(returnData);
				$('select').attr("disabled", true);
				$('input[type=text]').attr("disabled", true);
				$('input[type="text"], textarea').attr("disabled", true);
				$('select').prop('disabled', true).trigger("chosen:updated");
				return false;
			});

});

$(function() {

	$(document).on('click', '.deleteDesignationClass', function() {
		var $link = $(this);
		var dsgid = $link.closest('tr').find('td:eq(0)').text();
		$("#grid").jqGrid('setGridParam', {
			datatype : 'json'
		}).trigger('reloadGrid');
		showConfirmBoxEmployee(dsgid);

	});	

});


$( document ).ready(function() {
	
	$('.error-div').hide();
	var errorList = [];
	
	var  status= $("#cpdIdStatusFlagDup").val();
	
	if(status === 'I') {
		errorList.push("You can not edit Inactive Budget Head!");
	}
	
		if(errorList.length>0){
    	
		var errorMsg = '<ul>';
    	$.each(errorList, function(index){
    		errorMsg +='<li><i class="fa fa-exclamation-circle"></i>&nbsp;' + errorList[index] + '</li>';
    	});
    	errorMsg +='</ul>';
    	$('#errorIdI').html(errorMsg);
    	$('#errorDivIdI').show();
		$('html,body').animate({ scrollTop: 0 }, 'slow');
	}
		
	$('.hasMyNumber').keyup(function () {
		/*this.value = this.value.replace(/[^0-9]+\/.?[^0-9]*$/,'');*/
	    this.value = this.value.replace(/[^0-9.]/g,'');
	    $(this).attr('maxlength','13');
	});
	
	$("#flag").click(function()
			{
		
		 var chk = $('#flag').is(':checked');
		 if(chk)
			 {
			 $("input[id^='flagFlzd']").prop('checked', true);
			 }
		 else
			 {
			 $("input[id^='flagFlzd']").prop('checked', false);
			 }
	});

		var  catTypeFlag= $("#receiptsId").val();
		if(catTypeFlag == "R"){
			$("#paymentWiseCategoryList").hide();
			$("#receiptWiseCategoryList").show();
		}else{
			$("#receiptWiseCategoryList").hide();
			$("#paymentWiseCategoryList").show();
		}
		
		var  categoryType= $("#categoryType").val();
		if(categoryType == 'Y'){
			$('.chequeTr').each(function(i) {
				for (var m = 0; m <= i; m++) {
					//$('#date' + m).val();
					$("#date"+ m).prop("disabled", true);
				}
			});
			//$("#date0").prop("disabled", true);
		}
		
});

function displayAddView(obj) {
	var formName = findClosestElementId(obj, 'form');

	var theForm = '#' + formName;

	var divName = childDivName;

	var requestData = __serializeForm(theForm);

	var formAction = $(theForm).attr('action');

	var url = formAction + '?create';

	var returnData = __doAjaxRequest(url, 'post', requestData, false);

	$(divName).html(returnData);

	prepareDateTag();
}


$(".warning-div ul")
		.each(
				function() {
					var lines = $(this).html().split("<br>");
					$(this)
							.html(
									'<li>'
											+ lines
													.join("</li><li><i class='fa fa-exclamation-circle'></i>&nbsp;")
											+ '</li>');
				});
$('html,body').animate({
	scrollTop : 0
}, 'slow');

function saveLeveledData(obj){
	
	var errorList = [];
	
	var count = 0;

	$('.chequeTr').each(function(i) {
		for (var m = 0; m <= i; m++) {
			var date = $('#date' + m).val();
			if (date != "" && date != null) {
				count++;
			}
		}
	});

	if(count == '0' ){
		errorList.push("Please enter at least one clearence date");
	}	
		
	if(errorList.length>0){
    	
    	var errorMsg = '<ul>';
    	$.each(errorList, function(index){
    		errorMsg +='<li><i class="fa fa-exclamation-circle"></i>&nbsp;' + errorList[index] + '</li>';
    		
    	});
    	errorMsg +='</ul>';
    	
    	$('#errorId').html(errorMsg);
    	$('#errorDivId').show();
		$('html,body').animate({ scrollTop: 0 }, 'slow');
    		    	
    }
 
	if (errorList.length == 0) {
	 //return saveOrUpdateForm(obj, 'Saved Successfully', 'BankReconciliation.html','create');
	var	formName =	findClosestElementId(obj, 'form');
    var theForm	=	'#'+formName;
    var requestData = __serializeForm(theForm);
    var url	=	$(theForm).attr('action');
    
   // var response= __doAjaxRequestForSave(url+"?create", 'post', requestData, false,'', obj);
    var response= __doAjaxRequestValidationAccor(obj,url+'?create', 'post', requestData, false, 'html');
    if(response != false){
       $('.content').html(response);
       }
	}     
}

function closeErrBox() {
	$('.error-div').hide();
}

function searchBankReconciliationOldData(){

	 	/*alert("In search");*/
		
		$('.error-div').hide();

		var errorList = [];

		
		
		if(errorList.length>0){
	    	
	    	var errorMsg = '<ul>';
	    	$.each(errorList, function(index){
	    		errorMsg +='<li><i class="fa fa-exclamation-circle"></i>&nbsp;' + errorList[index] + '</li>';
	    		
	    	});
	    	errorMsg +='</ul>';
	    	
	    	$('#errorId').html(errorMsg);
	    	$('#errorDivId').show();
			$('html,body').animate({ scrollTop: 0 }, 'slow');
	    		    	
	    }
		 
		if (errorList.length == 0) 
		{
		
		var url ="BankReconciliation.html?getjqGridReceiptPaymentBothSearch";
		var requestData = {
				"categoryId" : categoryId,
				"bankAccount" : bankAccount,
				"transactionMode" : transactionMode,
				"formDate" : formDate,
				"toDate" : toDate,
				"serchType" : serchType,
			};
		
		 /*var ajaxResponse = __doAjaxRequest(url, 'POST', requestData, false, 'json');
	
		 if (ajaxResponse == 'ERROR') {
			 renderErrorPage();
			 var errorList = [];
			 errorList.push(ajaxResponse);
			 if(errorList.length>0){		    	
			    	var errorMsg = '<ul>';
			    	$.each(errorList, function(index){
			    		errorMsg +='<li><i class="fa fa-exclamation-circle"></i>&nbsp;' + errorList[index] + '</li>';		    		
			    	});
			    	errorMsg +='</ul>';		    	
			    	$('#errorId').html(errorMsg);
			    	$('#errorDivId').show();
					$('html,body').animate({ scrollTop: 0 }, 'slow');		    		    	
			    }
		 } else {
			 if ( ajaxResponse != '') {
				
				 var errorList = [];
				 errorList.push(ajaxResponse);
				 if(errorList.length>0){		    	
				    	var errorMsg = '<ul>';
				    	$.each(errorList, function(index){
				    		errorMsg +='<li><i class="fa fa-exclamation-circle"></i>&nbsp;' + errorList[index] + '</li>';		    		
				    	});
				    	errorMsg +='</ul>';		    	
				    	$('#errorId').html(errorMsg);
				    	$('#errorDivId').show();
						$('html,body').animate({ scrollTop: 0 }, 'slow');		    		    	
				 }
			 } else {
				// $("#voucherTemplatesGrid").jqGrid('setGridParam', { datatype : 'json' }).trigger('reloadGrid');
				 console.log('reloadGrid');
			 }
			
		 }*/
		 
		var result = __doAjaxRequest(url, 'POST', requestData, false, 'json');
		
		if (result != null && result != "") {
			$("#grid").jqGrid('setGridParam', {
				datatype : 'json'
			}).trigger('reloadGrid');
			
		} else {
			var errorList = [];
			
			errorList.push(getLocalMessage("No records found for selected criteria"));
			$("#viewBankReconciliationDetails").hide();
			if(errorList.length>0){		    	
		    	var errorMsg = '<ul>';
		    	$.each(errorList, function(index){
		    		errorMsg +='<li><i class="fa fa-exclamation-circle"></i>&nbsp;' + errorList[index] + '</li>';		    		
		    	});
		    	errorMsg +='</ul>';		    	
		    	$('#errorId').html(errorMsg);
		    	$('#errorDivId').show();
				$('html,body').animate({ scrollTop: 0 }, 'slow');		    		    	
		    }
			$("#grid").jqGrid('setGridParam', {
				datatype : 'json'
			}).trigger('reloadGrid');
		}
	}
};
	
function searchBankReconciliationData(obj){
	
	var errorList = [];
	var serchType = $('input[name=serchType]:checked').val();
	var categoryId = $("#categoryId").val();
	errorList = validateForm(errorList);
	 if(errorList.length>0){
	    	
	    	var errorMsg = '<ul>';
	    	$.each(errorList, function(index){
	    		errorMsg +='<li><i class="fa fa-exclamation-circle"></i>&nbsp;' + errorList[index] + '</li>';
	    		
	    	});
	    	errorMsg +='</ul>';
	    	
	    	$('#errorId').html(errorMsg);
	    	$('#errorDivId').show();
			$('html,body').animate({ scrollTop: 0 }, 'slow');
	    		    	
	    }
  if (errorList.length == 0) {
	var url ="BankReconciliation.html?getjqGridReceiptPaymentBothSearch";
	var	formName =	findClosestElementId(obj, 'form');
	var theForm	=	'#'+formName;
	var requestData =  __serializeForm(theForm);
	var response = __doAjaxRequest(url, 'post', requestData, false,'', obj);
	
	if (response != false) {
		var hiddenVal = $(response).find('#successfulFlag').val();
		if(hiddenVal != 'Y') {
			if(serchType == 'R' && categoryId != 'DNC'){
				$("#viewBankReconciliationDetails").hide();
			}else if(serchType == 'P' && categoryId != 'ISD'){
				$("#viewBankReconciliationDetails").hide();
			}else {
				$("#viewBankReconciliationDetails").show();
			}
			//$('.content').html(response);
			$(".widget-content").html(response);
			$(".widget-content").show();
			/*$("#tdsTypeId").prop("disabled", true).trigger('chosen:updated');
			$("#fromDate").prop("disabled", true);
			$("#toDate").prop("disabled", true);
			
			$('#tdsFirstWidget').hide();*/
			
		}else {
			errorList.push(getLocalMessage('No records found for selected criteria.'));
			 if(errorList.length>0){
			    	
			    	var errorMsg = '<ul>';
			    	$.each(errorList, function(index){
			    		errorMsg +='<li><i class="fa fa-exclamation-circle"></i>&nbsp;' + errorList[index] + '</li>';
			    		
			    	});
			    	errorMsg +='</ul>';
			    	
			    	$('#errorId').html(errorMsg);
			    	$('#errorDivId').show();
					$('html,body').animate({ scrollTop: 0 }, 'slow');
			    		    	
			    }
		}
	}else {
		
		 if(errorList.length>0){
		    	
		    	var errorMsg = '<ul>';
		    	$.each(errorList, function(index){
		    		errorMsg +='<li><i class="fa fa-exclamation-circle"></i>&nbsp;' + errorList[index] + '</li>';
		    		
		    	});
		    	errorMsg +='</ul>';
		    	
		    	$('#errorId').html(errorMsg);
		    	$('#errorDivId').show();
				$('html,body').animate({ scrollTop: 0 }, 'slow');
		    		    	
		    }
	}
		
	}
}

function validateForm(errorList) {
	
	var serchType = $('input[name=serchType]:checked').val();
	
	if(serchType == "" || serchType =="0" || serchType == undefined){
		errorList.push('Kindly select Search Type');
	}else{
	var bankAccount = $("#bankAccount").val();
	var categoryId = $("#categoryId").val();
	var paymentCategoryId = $("#paymentCategoryId").val();
	//var transactionMode = $("#transactionMode").val();
	var transactionMode = $("#transactionMode option:selected").attr('code');
	
	var formDate = $("#formDate").val();
	var toDate = $("#toDate").val();

	if(serchType == "R"){
		if (categoryId == "" || categoryId =="0") {
			errorList.push('Kindly Select Category');
		}
	}else{
		if (paymentCategoryId == "" || paymentCategoryId =="0") {
			errorList.push('Kindly Select Category');
		}
	}
	
	if (bankAccount == "" || bankAccount =="0") {
		errorList.push('Kindly Select Bank Account');
	}
	if (transactionMode == "" || transactionMode =="0" || transactionMode == undefined) {
		errorList.push('Kindly Select Transaction Mode');
	}
	/*if ((number == "" || number =="0") && (date == "" || date =="0") && (amount == "" || amount =="0") && (bankAccount == "" || bankAccount =="0")) {
		errorList.push('Kindly select at least one search criteria');
	}*/
	
	if(formDate != "" && toDate == ""){
		 errorList.push("Please Select To Date"); 
	}else if(toDate != "" && formDate == ""){
		 errorList.push("Please Select From Date"); 
	}else if(formDate != "" && toDate != ""){
		 var pattern = /(\d{2})\/(\d{2})\/(\d{4})/;
		  var eDate = new Date(formDate.replace(pattern,'$3-$2-$1'));
		  var sDate = new Date(toDate.replace(pattern,'$3-$2-$1'));
		  if (eDate > sDate) {
			  errorList.push("From Date can not be less than To Date");
		  }
	   }
	if(formDate!=null)
		{
		errorList=validatedate(errorList,'formDate');
		}
if(toDate!=null)
	{
	errorList=validatedate(errorList,'toDate');
	}
	}
	return errorList;
}

	function displayMessageOnSubmit(successMsg){
		var	errMsgDiv		=	'.msg-dialog-box';
		var message='';
		var cls = 'Proceed';
		
		message	+='<h5 class=\'text-center text-blue-2 padding-5\'>'+successMsg+'</h5>';
		 message	+='<div class=\'text-center\'><input type=\'button\' class= "btn btn-success" value=\''+cls+'\'  id=\'btnNo\' onclick="redirectToDishonorHomePage()"/></div>';
		 
		$(errMsgDiv).addClass('ok-msg').removeClass('warn-msg'); 
		$(errMsgDiv).html(message);
		$(errMsgDiv).show();
		$('#btnNo').focus();
		showPopUpMsg(errMsgDiv);
	}

	function redirectToDishonorHomePage () {
		$.fancybox.close();
		window.location.href='BankReconciliation.html';
	}

	function showPopUpMsg(childDialog){
		$.fancybox({
	        type: 'inline',
	        href: childDialog,
	        openEffect  : 'elastic', // 'elastic', 'fade' or 'none'
	        closeBtn : false ,
	        helpers: {
				overlay : {
					closeClick : false
				}
			},
			 keys : {
				    close  : null
				  }
	    });
		return false;
	}

	$(function() {
	    $('#divId input').keyup(function() {
	        this.value = this.value.toUpperCase();
	    });
	});
	
	function findduplicatecombinationifscexit(obj) {

		$('.error-div').hide();
		var errorList = [];

		var theForm = '#frmMaster';
		var requestData = __serializeForm(theForm);
		
			 if(errorList.length>0){
			    	
			    	var errorMsg = '<ul>';
			    	$.each(errorList, function(index){
			    		errorMsg +='<li><i class="fa fa-exclamation-circle"></i>&nbsp;' + errorList[index] + '</li>';
			    		
			    	});
			    	errorMsg +='</ul>';
			    	
			    	$('#errorId').html(errorMsg);
			    	$('#errorDivId').show();
					$('html,body').animate({ scrollTop: 0 }, 'slow');
			    		    	
			    }
			 
		if (errorList.length == 0) {
			
			var url = "BankReconciliation.html?getDuplicateIFSCCodeExit";

			var returnData = __doAjaxRequest(url, 'post', requestData, false);
			
			 if(returnData){
				 
				errorList.push("IFSC Code is Already Exists, against this Bank Master!"); 
				$('#ifsc').val("");
				
				var errMsg = '<button type="button" class="close" aria-label="Close" src="css/images/close.png" onclick="closeErrBox()"><span aria-hidden="true">&times;</span></button><ul>';

			  		$.each(errorList, function(index) {
			  			var errorMsg = '<ul>';
				    	$.each(errorList, function(index){
				    		errorMsg +='<li><i class="fa fa-exclamation-circle"></i>&nbsp;' + errorList[index] + '</li>';
				    	});
				    	errorMsg +='</ul>';	
				    	$('#errorId').html(errorMsg);
				    	$('#errorDivId').show();
						$('html,body').animate({ scrollTop: 0 }, 'slow');
			  		});
			  		return false;
			}
		}
	};	
	
	function findduplicatecombinationBranchexit(obj) {

		$('.error-div').hide();
		var errorList = [];

		var theForm = '#frmMaster';
		var requestData = __serializeForm(theForm);
		
		var bank = $('#bank').val();
		
		if (bank == '') {
			errorList.push('Please Enter Bank Name');
			$('#branch').val(""); 
		}
		
			 if(errorList.length>0){
			    	
			    	var errorMsg = '<ul>';
			    	$.each(errorList, function(index){
			    		errorMsg +='<li><i class="fa fa-exclamation-circle"></i>&nbsp;' + errorList[index] + '</li>';
			    		
			    	});
			    	errorMsg +='</ul>';
			    	
			    	$('#errorId').html(errorMsg);
			    	$('#errorDivId').show();
					$('html,body').animate({ scrollTop: 0 }, 'slow');
			    		    	
			    }
			 
		if (errorList.length == 0) {
			
			var url = "BankReconciliation.html?getDuplicateBranchNameExit";

			var returnData = __doAjaxRequest(url, 'post', requestData, false);
			
			 if(returnData){
				 
				errorList.push("Branch Name is Already Exists, against this Bank Name!"); 
				$('#branch').val(""); 
				
				var errMsg = '<button type="button" class="close" aria-label="Close" src="css/images/close.png" onclick="closeErrBox()"><span aria-hidden="true">&times;</span></button><ul>';

			  		$.each(errorList, function(index) {
			  			var errorMsg = '<ul>';
				    	$.each(errorList, function(index){
				    		errorMsg +='<li><i class="fa fa-exclamation-circle"></i>&nbsp;' + errorList[index] + '</li>';
				    	});
				    	errorMsg +='</ul>';	
				    	$('#errorId').html(errorMsg);
				    	$('#errorDivId').show();
						$('html,body').animate({ scrollTop: 0 }, 'slow');
			  		});
			  		return false;
			}
		}
	};	
	
	function clearBranchName(obj){
		
		$('#branch').val(""); 
	}
	
	$(function() {
	    $('#divId textarea').keyup(function() {
	        this.value = this.value.toUpperCase();
	    });
	});
	
	function getBankAccountData(obj) {

		$('.error-div').hide();
		var errorList = [];
		
		$('#bankAccount').val("");
		$("#bankAccount").val('').trigger('chosen:updated');
		
		$('#bankAccountCheque').val("");
		$("#bankAccountCheque").val('').trigger('chosen:updated');
		
		/*var cpdVendortype = $('#cpdVendortype').val();

		if (cpdVendortype == '' || cpdVendortype =="0") {
			errorList.push('Please Select Vendor Type');
			$('#cpdVendorSubType').val("");
			$("#cpdVendorSubType").val('').trigger('chosen:updated');
		}
		
		if (errorList.length > 0) {
			var errMsg = '<ul>';
			$.each(errorList, function(index) {
				errMsg += '<li>' + errorList[index] + '</li>';
			});
			errMsg += '</ul>';

			$('#errorId').html(errMsg);
			$('#errorDivId').show();
			return false;
		} */
		
		if (errorList.length == 0) {
			
			/*var divName = ".content";
			
			var formName = findClosestElementId(obj, 'form');

			var theForm = '#' + formName;

			var requestData = __serializeForm(theForm);
			
			var url = "BankReconciliation.html?getBankAccountData";

			var response = __doAjaxRequest(url, 'post', requestData, false);
			alert(response);
			$(divName).removeClass('ajaxloader');
			$(divName).html(response);*/
				
				 var type = $('input[name=serchType]:checked').val();
				 
		    	 var postdata = 'type=' + type;
		    	 var json = __doAjaxRequest('BankReconciliation.html?getBankAccountData',
		    				'POST', postdata, false, 'json');
		    		var  optionsAsString='';
		    		
		    		$.each( json, function( key, value ) {
		    			
		       			 optionsAsString += "<option value='" +key+"'>" + value + "</option>";
		       	   
		    			});
		    		$('#bankAccountCheque').append(optionsAsString );
		    		$('#bankAccountCheque').trigger('chosen:updated');
		    		
		    		if( type =='D'){
		    			 
		    			 $("#payInSlip").hide();
		    			 $("#chequeDDSlip").show();
		    			 
		    		 }else{
		    			 $("#payInSlip").show();
		    			 $("#chequeDDSlip").hide();
		    		 }
		}
	};
	
	
	function renderRedirectPage(requestData) {
		
		var url = "BankReconciliation.html?form"
		var returnData = __doAjaxRequest(url, 'post', requestData, false);
		$('.content').html(returnData);
	}
	
	/*(function() {
	    var fauxTable = document.getElementById("faux-table");
	    var mainTable = document.getElementById("main-table");
	    var clonedElement = mainTable.cloneNode(true);
	    var clonedElement2 = mainTable.cloneNode(true);
	    clonedElement.id = "";
	    clonedElement2.id = "";
	    fauxTable.appendChild(clonedElement);
	    fauxTable.appendChild(clonedElement2);
	  })();
	*/
	
	function changeCategoryType(){
	var  catTypeFlag = $('input[name=serchType]:checked').val();
	if(catTypeFlag == "R"){
		$("#paymentWiseCategoryList").hide();
		$("#receiptWiseCategoryList").show();
	}else{
		$("#receiptWiseCategoryList").hide();
		$("#paymentWiseCategoryList").show();
	}
	}