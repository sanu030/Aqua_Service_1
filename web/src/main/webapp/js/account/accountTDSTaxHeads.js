 var tdsId = '';
$(function() {
		$("#grid").jqGrid(
				{
					url : "AccountTDSTaxHeadsMaster.html?getGridData",
					datatype : "json",
					mtype : "POST",
					//colNames : [ '', "TDS type","Status", getLocalMessage('edit.msg'), getLocalMessage('master.view')],
					colNames : [ '', getLocalMessage('accounts.tds.type'),getLocalMessage('accounts.master.status'),getLocalMessage('bill.action')],
					colModel : [ {name : "tdsId",width : 20,sortable : true,searchoptions: { "sopt": ["bw", "eq"] }, hidden:true},
					             {name : "tdsDescription",width : 75,sortable : false,searchoptions: { "sopt": [ "eq"] }}, 
					             {name : "statusDescription",width : 75,sortable : false,searchoptions: { "sopt": [ "eq"] }}, 
					             //{name : 'tdsId',index : 'tdsId',width : 20,align : 'center',formatter : returnEditUrl,editoptions : {value : "Yes:No"},formatoptions : {disabled : false},search:false}, 
					             //{name : 'tdsId',index : 'tdsId',width : 20,align : 'center',formatter : returnViewUrl,editoptions : {value : "Yes:No"},formatoptions : {disabled : false},search:false}
					             { name: 'tdsId', index: 'tdsId', width:20 , align: 'center !important',formatter:addLink,search :false},
					            ],
					pager : "#pagered",
					rowNum : 30,
					rowList : [ 5, 10, 20, 30 ],
					sortname : "dsgid",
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
					caption : "Statutory Deductions Mapping Masters List"
				});
		 jQuery("#grid").jqGrid('navGrid','#pagered',{edit:false,add:false,del:false,search:true,refresh:false}); 
		 $("#pagered_left").css("width", "");
	});


	function returnEditUrl(cellValue, options, rowdata, action) {
		tdsId = rowdata.tdsId;
	return "<a href='#'  return false; class='editClass' value='"+tdsId+"'><img src='css/images/edit.png' width='20px' alt='Edit  Master' title='Edit  Master' /></a>";
	}

	function returnViewUrl(cellValue, options, rowdata, action) {

		return "<a href='#'  return false; class='viewClass'><img src='css/images/grid/view-icon.png' width='20px' alt='View  Master' title='View  Master' /></a>";
	}
	
	function addLink(cellvalue, options, rowdata) 
	 {
	    return "<a class='btn btn-blue-3 btn-sm viewClass' title='View'value='"+rowdata.tdsId+"' id='"+rowdata.tdsId+"' ><i class='fa fa-building-o'></i></a> " +
	    		 "<a class='btn btn-warning btn-sm editClass' title='Edit'value='"+rowdata.tdsId+"' id='"+rowdata.tdsId+"' ><i class='fa fa-pencil'></i></a> ";
	 }
	
	
	
	
	
	
	
	
	 $(function() {
			$(document).on('click', '.createData', function() {
				
				var url = "AccountTDSTaxHeadsMaster.html?form";
				var requestData ="MODE_DATA=" + "EDIT";
				var returnData =__doAjaxRequest(url,'post',requestData,false);
				$('.content').html(returnData);
				prepareDateTag();
				return false;			
			});			
		});
	 
		$(function() {
			$(document).on('click', '.editClass', function() {
				var $link = $(this);
				var tdsId = $link.closest('tr').find('td:eq(0)').text();
				var url = "AccountTDSTaxHeadsMaster.html?formForUpdate";
				var requestData = "tdsId=" + tdsId + "&MODE_DATA=" + "EDIT";
				var returnData =__doAjaxRequest(url,'post',requestData,false);
				
				$('.content').html(returnData);
				
				prepareDateTag();
					
			});
		});
		
		$(function() {
			$(document).on('click', '.viewClass', function() {
				var $link = $(this);
				var tdsId = $link.closest('tr').find('td:eq(0)').text();
				var url = "AccountTDSTaxHeadsMaster.html?formForView";
				var requestData = "tdsId=" + tdsId + "&MODE_DATA=" + "VIEW";
				var returnData =__doAjaxRequest(url,'post',requestData,false);
				
				$('.content').html(returnData);
				
				prepareDateTag();
					
			});
		});
		
		$(document).on('click', '.resetSearch', function() {
			$('#budgetCodeId').val('').trigger('chosen:updated');
			
		});	
		
		
	// to generate dynamic table
	 $("#taxHeadsTable").on("click", '.addButton',function(e) {
		 var errorList = [];
		 $('.appendableClass tr').each(function(i) {
			 row = i-1;
		});
		 
	/*	 var pacHeadId = $.trim($("#pacHeadId"+row).val());
		 if(pacHeadId==0 || pacHeadId=="")
		    errorList.push(getLocalMessage('Select Account Heads'));*/
		 
		 /*var sacHeadId = $.trim($("#sacHeadId"+row).val());
		 if(sacHeadId==0 || sacHeadId=="")
		    errorList.push(getLocalMessage('Select Secondary Account Head'));*/
		 
		 errorList = chequeDuplicateBudgetCode(errorList);
		 
		 
		 var statusValue = $("#status"+row+" option:selected").text();
		 if(statusValue == 'Active' ){
				$('#addButtonId'+row).prop( "disabled", true );
				//$('#delButtonId'+row).prop( "disabled", true );
				}
		 else{
				$('#addButtonId'+row).prop( "disabled", false );
				$('#delButtonId'+row).prop( "disabled", false );
			}
		 
		 
		 
		 
		 
		 
		 var budgetCode = $.trim($("#budgetCode"+row).val());
		 if(budgetCode==0 || budgetCode=="")
		    errorList.push(getLocalMessage('Select Budget Code'));
		 
		 var taxDesc = $.trim($("#cpdIdDeductionType").val());
		 if(taxDesc==0 || taxDesc=="")
		    errorList.push(getLocalMessage('Select TDS Type'));
		 
		 if(errorList.length > 0){ 
			 
				var errMsg = '<ul>';
				$.each(errorList, function(index) {
					errMsg += '<li> <i class="fa fa-exclamation-circle"></i>&nbsp;' + errorList[index] + '</li>';
				});

				errMsg += '</ul>';

				$('#errorId').html(errMsg);
				$('#errorDivId').show();
				$('html,body').animate({ scrollTop: 0 }, 'slow');
				return false;
		} 
		 
		 
		 e.preventDefault();
		 $(".datepicker").datepicker("destroy");
		
		 var content = $(this).closest('#tdsTaxHeadsTable tr').clone();
		 $(this).closest("#tdsTaxHeadsTable").append(content);
		 
		 /*$('#fundId'+row).multiselect({
	            includeSelectAllOption: true,
	            selectAllName: 'select-all-name'
	        });*/
		 
		 // reset values
		 content.find("select").attr("value", "");
		 content.find("input:hidden:eq(0)").attr("value", "");
		 content.find("input:text").val("");
		 content.find('label').closest('.error').remove(); //for removal duplicate
		// for generating dynamic Id
		/* content.find("select:eq(0)").attr("id","fundId" + (row));
		 content.find("select:eq(1)").attr("id","functionId" + (row)); 
		 content.find("select:eq(2)").attr("id","fieldId" + (row)); */
		 content.find("select:eq(0)").attr("id","budgetCode" + (row)); 
		 //content.find("input:hidden:eq(0)").attr("id", "pacHeadIdHidden" +  (row));
		 //content.find("input:text:eq(0)").attr("id","pacHeadId" + (row)); 
		 content.find("select:eq(1)").attr("id","status" + (row)); 
		 content.find("input:hidden:eq(1)").attr("id", "statusHidden"+(row));
		 //$(this).find("select:eq(0)").attr("onchange","getAccountHead("+i+")");
		 content.find("select:eq(1)").attr("onchange","setHiddenStatusField("+row+")");
		 //content.find("select:eq(4)").attr("id","sacHeadId" + (row)); 
		 //content.find("select:eq(4)").attr("id","cpdIdDeductionType" + (row));
		 
		//content.find("select:eq(3)").attr("onchange","setSecondaryCodeFinance("+row+")");
		 
		// for generating dynamic name
		/* content.find("select:eq(0)").attr("name","taxHeadsDtoList["+row+"].fundId");
		 content.find("select:eq(1)").attr("name","taxHeadsDtoList["+row+"].functionId"); 
		 content.find("select:eq(2)").attr("name","taxHeadsDtoList["+row+"].fieldId"); */
		 content.find("select:eq(0)").attr("name","taxHeadsDtoList["+row+"].budgetCodeId"); 
		 //content.find("input:hidden:eq(0)").attr("name","taxHeadsDtoList["+row+"].pacHeadId"); 
		 //content.find("input:text:eq(0)").attr("name", "taxHeadsDtoList["+row+"].pacHeadId");
		 content.find("select:eq(1)").attr("name","taxHeadsDtoList["+row+"].status");
		 content.find("input:hidden:eq(1)").attr("name","taxHeadsDtoList["+row+"].status");
		// content.find("select:eq(4)").attr("name","taxHeadsDtoList["+row+"].sacHeadId"); 
		 //content.find("select:eq(4)").attr("name","taxHeadsDtoList["+row+"].cpdIdDeductionType");
		 
		 content.find('.delButton').attr("id", "delButtonId"+ (row));
		 content.find('.addButton').attr("id", "addButtonId"+ (row));
		 
		 
		// to add date picker on dynamically created Date fields
		/* $(".datepicker").datepicker({
		        dateFormat: 'dd/mm/yy',		
				changeMonth: true,
				changeYear: true
			});*/
		 //content.find("select").val("");
		 content.find('div.chosen-container').remove();
		 content.find("select:eq(0)").chosen().trigger("chosen:updated");

		 reOrderTableIdSequence();
		 
	 });
	
	// to delete row
	 $("#taxHeadsTable").on("click", '.delButton', function(e) {
	 	
	 	var rowCount = $('#taxHeadsTable tr').length;
	 	if(rowCount<=2){
	 		return false;
	 	}
	 	
	 	 $(this).closest('#taxHeadsTable tr').remove();

	 	 	reOrderTableIdSequence();
	 	 	e.preventDefault();
	 });		
	
	
	function reOrderTableIdSequence(){
	
		 $('.appendableClass tr').each(function(i) {
			i=i-1;
			 $(".datepicker").datepicker("destroy");
			 
			 $(this).find('div.chosen-container').attr('id',"budgetCode"+i+"_chosen");
		/*	 $(this).find("select:eq(0)").attr("id","fundId"+i);
			 $(this).find("select:eq(1)").attr("id","functionId"+i); 
			 $(this).find("select:eq(2)").attr("id","fieldId"+i); */
			 $(this).find("select:eq(0)").attr("id","budgetCode"+i); 
			 //$(this).find("input:hidden:eq(0)").attr("id", "pacHeadIdHidden" + i);
			 //$(this).find("input:text:eq(0)").attr("id", "pacHeadId" + i);
			 $(this).find("select:eq(1)").attr("id","status"+i); 
			 $(this).find("input:hidden:eq(1)").attr("id","statusHidden"+i); 
			 //$(this).find("select:eq(0)").attr("onchange","getAccountHead("+i+")");
			 $(this).find("select:eq(1)").attr("onchange","setHiddenStatusField("+i+")");
			 //$(this).find("select:eq(4)").attr("id","sacHeadId"+i); 
			/* $(this).find("select:eq(4)").attr("id","cpdIdDeductionType"+i);	
			 $(this).find("select:eq(3)").attr("onchange","setSecondaryCodeFinance("+i+")");*/
			 
			/* $(this).find("select:eq(0)").attr("name","taxHeadsDtoList["+i+"].fundId");
			 $(this).find("input:hidden(0)").attr("name","_taxHeadsDtoList["+i+"].fundId");
			 $(this).find("select:eq(1)").attr("name","taxHeadsDtoList["+i+"].functionId"); 
			 $(this).find("select:eq(2)").attr("name","taxHeadsDtoList["+i+"].fieldId"); */
			 $(this).find("select:eq(0)").attr("name","taxHeadsDtoList["+i+"].budgetCodeId"); 
			 //$(this).find("input:hidden:eq(0)").attr("name","taxHeadsDtoList["+i+"].pacHeadId");
			 //$(this).find("input:text:eq(0)").attr("name","taxHeadsDtoList["+i+"].pacHeadId");
			 $(this).find("input:hidden:eq(1)").attr("name","taxHeadsDtoList["+i+"].status");
			 $(this).find("select:eq(1)").attr("name","taxHeadsDtoList["+i+"].status"); 
			// $(this).find("select:eq(4)").attr("name","taxHeadsDtoList["+i+"].sacHeadId"); 
			// $(this).find("select:eq(4)").attr("name","taxHeadsDtoList["+i+"].cpdIdDeductionType");
			 $(this).find('.delButton').attr("id", "delButtonId"+i);
			 $(this).find('.addButton').attr("id", "addButtonId"+i);
			 
			 /*$(".datepicker").datepicker({
			        dateFormat: 'dd/mm/yy',		
					changeMonth: true,
					changeYear: true
				});*/
		 });
	}
	

/*	var thisCount;
	function setSecondaryCodeFinance(count)
	 {
		thisCount = count;
		 var primaryCode=$('#pacHeadId'+count).val();
		 
			$('#sacHeadId'+count).find('option:gt(0)').remove();
			
			if (primaryCode > 0) {
				var postdata = 'pacHeadId=' + primaryCode;
				
				var json = __doAjaxRequest('AccountTDSTaxHeadsMaster.html?sacHeadItemsList',
						'POST', postdata, false, 'json');
				var  optionsAsString='';
				
				$.each( json, function( key, value ) {
					optionsAsString += "<option value='" +key+"'>" + value + "</option>";
					});
				$('#sacHeadId'+count).append(optionsAsString );
				
			}
	 }	*/	
	
/*	$(document).ready(function(){
	
		  $('.tdsClass').each(function(i) {
		    	 var primaryCode=$('#pacHeadId'+i).val();
		    	 $('#sacHeadId'+i).find('option:gt(0)').remove();
		    	 if (primaryCode > 0) {
		    	 var postdata = 'pacHeadId=' + primaryCode;
		    	 var json = __doAjaxRequest('AccountTDSTaxHeadsMaster.html?sacHeadItemsList',
		    				'POST', postdata, false, 'json');
		    		var  optionsAsString='';
		    		
		    		$.each( json, function( key, value ) {
		    			if(key== $('#selectedSecondaryValue'+i).val())
		       			{	
		       				optionsAsString += "<option value='" +key+"' selected>" + value + "</option>";
		       			}
		       			else
		       	   			{
		       			 optionsAsString += "<option value='" +key+"'>" + value + "</option>";
		       	   			}
		    			});
		    		$('#sacHeadId'+i).append(optionsAsString );
		    		
		    	}
		    });
	});
*/	
	 
function saveTaxHeadForm(element){

	var errorList = [];
	/*errorList = chequeDuplicateBudgetCode(errorList);
	var taxDesc = $("#cpdIdDeductionType").val();
	
	 if(taxDesc==0 || taxDesc==""){
		    errorList.push(getLocalMessage('Select TDS Type'));
	 }
	 var budgetCode = '';
	 $('.tdsClass').each(function(i) {
		 budgetCode = $("#budgetCode"+i).val();
		 if(budgetCode==0 || budgetCode==""){
			    errorList.push(getLocalMessage('Select Account Code'));
		 }
		 
	 });
	
	 if(errorList.length > 0){ 
		 
			var errMsg = '<ul>';
			$.each(errorList, function(index) {
				errMsg += '<li> <i class="fa fa-exclamation-circle"></i>&nbsp;' + errorList[index] + '</li>';
			});
			errMsg += '</ul>';

			$('#errorId').html(errMsg);
			$('#errorDivId').show();
			$('html,body').animate({ scrollTop: 0 }, 'slow');
			return false;
	}
	 else{*/
			var url="AccountTDSTaxHeadsMaster.html?create";
			var	formName =	findClosestElementId(element, 'form');
		    var theForm	=	'#'+formName;
		    var requestData = __serializeForm(theForm);
		    //var status = __doAjaxRequestForSave(url, 'post', requestData, false,'', element); 
		    
		    
		    
		    
		    var status= __doAjaxRequestValidationAccor(element,url, 'post', requestData, false, 'html');
		    if(status != false){
		    	 var obj=$(status).find('#successfulFlag');
				    if($('.content').html(status))
					{
				    	if(obj.val()=='Y'){
				    		showConfirmBox();
				    	}
					}
				 else
					{
					 $(".widget-content").html(status);
				     $(".widget-content").show();
					}
		    }
		
		//var obj = saveOrUpdateForm(element, 'Saved Successfully', 'AccountTDSTaxHeadsMaster.html', 'create');

	/* }*/
}

function showConfirmBox()
{
	  var	errMsgDiv		='.msg-dialog-box';
		var message='';
		var cls = 'Proceed';
	/*	message	+='<p>Form Submitted Successfully</p>';
		message	+='<p style=\'text-align:center;margin: 5px;\'>'+	
		'<br/><input type=\'button\' value=\''+cls+'\'  id=\'btnNo\' class=\'css_btn \'    '+ 
		' onclick="proceed()"/>'+	
		'</p>';*/
		
		 message	+='<h5 class=\'text-center text-blue-2 padding-5\'>'+"Form Submitted Successfully"+'</h5>';
		 message	+='<div class=\'text-center\'><input type=\'button\' class= "btn btn-success" value=\''+cls+'\'  id=\'btnNo\' onclick="proceed()"/></div>';
		
		
		$(errMsgDiv).addClass('ok-msg').removeClass('warn-msg'); 
		$(errMsgDiv).html(message);
		$(errMsgDiv).show();
		$('#btnNo').focus();
		showModalBox(errMsgDiv);

}


function proceed() {
	window.location.href = 'AccountTDSTaxHeadsMaster.html'; 
}



function searchTDSData(){
	
	var url = "AccountTDSTaxHeadsMaster.html?searchTDSData";
	/*if($("#bmBillno").val()==0 && $("#bmBilldate").val()==0 && $("#bchChargesAmt").val()==0 && $("#vmVendorname").val()==0 )
		{
		  errMsg = '<ul><li>Please select at least one criteria</li></ul>';
             $('#errorId').html(errMsg);
			$('#errorDivId').show();	
	
		}*/
	/*else
		{*/
	/*var returnData = {
			"accountHead" 	: $("#pacHeadId option:selected").attr("value"),
			"tdsType" : $("#cpdIdDeductionType").val(),
			
			};*/
	
	var requestData = {
			"accountHead" : $("#budgetCodeId option:selected").attr("value"),
			"tdsType" : $("#cpdIdDeductionType").val(),
			"status" : $("#status").val()
	};
	
	var result=__doAjaxRequest(url,'POST',requestData,false,'json');	
	if (result !=null && result !='') {
		$("#grid").jqGrid('setGridParam',{datatype:'json'}).trigger('reloadGrid');
	} else {
		var errorList = [];
		errorList.push(getLocalMessage("No records found for selected criteria"));
		if(errorList.length > 0){ 
			 
			var errMsg = '<ul>';
			$.each(errorList, function(index) {
				errMsg += '<li> <i class="fa fa-exclamation-circle"></i>&nbsp;' + errorList[index] + '</li>';
			});
			errMsg += '</ul>';
			$('#errorId').html(errMsg);
			$('#errorDivId').show();
			$('html,body').animate({ scrollTop: 0 }, 'slow');
			//return false;
	}
		$("#grid").jqGrid('setGridParam',{datatype:'json'}).trigger('reloadGrid');
	}
	/*$.ajax({
		url : url,
		data : returnData,
		success : function(response) {
			alert(response);
			$("#grid").jqGrid('setGridParam',{datatype:'json'}).trigger('reloadGrid');
			
		},
		
		error : function(xhr, ajaxOptions, thrownError) {
			var errorList = [];
			errorList.push(getLocalMessage("admin.login.internal.server.error"));
			showError(errorList);
		}
		
	});	*/
	
}

function validateDuplicate(){
	
	var errorList = [];
	 $('.tdsClass').each(function(i) {
		 for(var m=0; m<i;m++){
				if(($('#pacHeadId'+m).val() == $('#pacHeadId'+i).val())){
					 errorList.push("Account Heads cannot be same,please select another Account Head");
					//var prRevBudgetCode = $("#expenditureBudgetCode"+i).val("");
					//$("#prCollected"+i).prop("disabled",true);
				}
			}
		
		 });
	 
	 if(errorList.length > 0){ 
		 
			var errMsg = '<ul>';
			$.each(errorList, function(index) {
				errMsg += '<li> <i class="fa fa-exclamation-circle"></i>&nbsp;' + errorList[index] + '</li>';
			});
			errMsg += '</ul>';

			$('#errorId').html(errMsg);
			$('#errorDivId').show();
			$('html,body').animate({ scrollTop: 0 }, 'slow');
			return false;
	} 
	
}
	
function getAccountHead(count){
	
	 var budgetCode = $('#budgetCode'+count).val();
	 var errorList = [];
	 errorList = chequeDuplicateBudgetCode(errorList);
	 
	
	 if(errorList.length > 0){ 
		 
			var errMsg = '<ul>';
			$.each(errorList, function(index) {
				errMsg += '<li> <i class="fa fa-exclamation-circle"></i>&nbsp;' + errorList[index] + '</li>';
			});
			errMsg += '</ul>';

			$('#errorId').html(errMsg);
			$('#errorDivId').show();
			$('html,body').animate({ scrollTop: 0 }, 'slow');
			return false;
	} 
	 else{
	 
	 
	 	var postdata = 'budgetCode=' + budgetCode;
	 	var skeyData = '';
	 	var svalueData='';
		
		var response = __doAjaxRequest('AccountTDSTaxHeadsMaster.html?getAccountHeadsByBudgetCode', 'POST', postdata, false, 'json');
		
		$.each(response, function( key, value ) {
			skeyData = key;
			svalueData =  value;
		});
		
		$('#pacHeadIdHidden' + count).val(skeyData);
		$('#pacHeadId' + count).val(svalueData);
		
		//$('#departmentId').val(response[1]);
	
	 }
}	



function chequeDuplicateBudgetCode(errorList){
	
	var updateModeId = $("#updateModeId").val();
	
	
	var statusId=''; 
	 $('.tdsClass').each(function(i) {
		 
		 statusId = $("#statusHidden"+i).val();
	 });
	
	if((updateModeId !='update' && statusId != '115') || (updateModeId =='update' && statusId != '115')){
	
	 $('.tdsClass').each(function(i) {
		 for(var m=0; m<i;m++){
				if(($('#budgetCode'+m).val() == $('#budgetCode'+i).val())){
					 errorList.push("Budget Heads cannot be same,please select another Budget Code");
					//var prRevBudgetCode = $("#expenditureBudgetCode"+i).val("");
					//$("#prCollected"+i).prop("disabled",true);
				}
			}
		
		 });
	}
	return errorList;
	
}



function setHiddenStatusField(count){
	
	
	var statusId = $("#status"+count).val();
	$("#statusHidden"+count).val(statusId);
	
	var statusValue = $("#status"+count+" option:selected").text();

	if(statusValue == 'Inactive' ){
		$('#addButtonId'+count).prop( "disabled", false );
		$('#delButtonId'+count).prop( "disabled", false );
		}
	else{
		$('#addButtonId'+count).prop( "disabled", true );
		$('#delButtonId'+count).prop( "disabled", true );
	}
	
}
	
	