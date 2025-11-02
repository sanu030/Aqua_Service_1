$(document).ready(function() {
	
	$('#p_date').datepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		changeYear : true
	});

	$("#p_date").keyup(function(e) {

		if (e.keyCode != 8) {
			if ($(this).val().length == 2) {
				$(this).val($(this).val() + "/");
			} else if ($(this).val().length == 5) {
				$(this).val($(this).val() + "/");
			}
		}
	});
	
	
	$("#allAuditReceiptId").dataTable({
		"oLanguage" : {
			"sSearch" : ""
		},
		
		"aLengthMenu" : [ [ 5, 10, 15, -1 ], [ 5, 10, 15, "All" ] ],
		"iDisplayLength" : 5,
		"bInfo" : true,
		"lengthChange" : true,
		"aaSorting" : [],
	});
	
	if($("#revAuditFlag").val() =="R" ){
		$("#revCheck").hide();
	}
	if($("#mcaAuditFlag").val() =="M" ){
		$("#mcaCheck").hide();
	}
	if($("#cagAuditFlag").val() =="C" ){
		$("#cagCheck").hide();
	}
		
		$("#revCheck").change(function() {
			
			if($("#revCheck").is(":checked")){
			
				if($("#revAuditFlag").val() !="R" ){
				$("#mcaAuditorComments").prop("disabled", true);
				$("#cagAuditorComments").prop("disabled", true);
				$("#revAuditorComments").prop("disabled", false);
				$("#mcaCheck").not(this).prop('checked', false);
				$("#cagCheck").not(this).prop('checked', false);
				if($("#mcaAuditFlag").val() !="M" ){
				$("#mcaAuditorComments").val("");
				
				$("#mcaAuditLoginForm").hide();
				$("#mcaAuditorChangeTimeForm").hide();
				
				
				}
				if($("#cagAuditFlag").val() !="C" ){
				$("#cagAuditorComments").val("");
				
				$("#cagAuditLoginForm").hide();
				$("#cagAuditorChangeTimeForm").hide();
				
				}
				}
			}else{
				if($("#revAuditFlag").val() !="R" ){
				
				$("#revAuditorComments").prop("disabled", false);
				
				
				if($("#mcaAuditFlag").val() !="M" ){
				$("#mcaAuditorComments").val("");
				$("#mcaAuditorComments").prop("disabled", false);
				
				$("#mcaAuditLoginForm").show();
				$("#mcaAuditorChangeTimeForm").show();
				
				}
				if($("#cagAuditFlag").val() !="C" ){
				$("#cagAuditorComments").val("");
				$("#cagAuditorComments").prop("disabled", false);
				
				
				$("#cagAuditLoginForm").show();
				$("#cagAuditorChangeTimeForm").show();
				}
				}
			}
		});

	
   
		
	
		$("#mcaCheck").change(function() {
			
			if($("#mcaCheck").is(":checked")){
				
				 if($("#mcaAuditFlag").val() !="M" ){
				$("#revAuditorComments").prop("disabled", true);
				$("#cagAuditorComments").prop("disabled", true);
				$("#mcaAuditorComments").prop("disabled", false);
				$("#revCheck").not(this).prop('checked', false);
				$("#cagCheck").not(this).prop('checked', false);
				if($("#revAuditFlag").val() !="R" ){
				$("#revAuditorComments").val("");
				
				
				$("#revAuditorChangeTimeForm").hide();
				$("#revAuditLoginForm").hide();
				
				
				}
				if($("#cagAuditFlag").val() !="C" ){
				$("#cagAuditorComments").val("");
				
				$("#cagAuditorChangeTimeForm").hide();
				$("#cagAuditLoginForm").hide();
				
				}
				
				
				 }
			}else{
				if($("#mcaAuditFlag").val() !="M" ){
				
				$("#mcaAuditorComments").prop("disabled", false);
				
				if($("#revAuditFlag").val() !="R" ){
				$("#revAuditorComments").prop("disabled", false);	
				$("#revAuditorComments").val("");
				
				
				
				$("#revAuditorChangeTimeForm").show();
				$("#revAuditLoginForm").show();
				}
				if($("#cagAuditFlag").val() !="C" ){
				$("#cagAuditorComments").val("");
				$("#cagAuditorComments").prop("disabled", false);
				
				
				$("#cagAuditLoginForm").show();
				$("#cagAuditorChangeTimeForm").show();
				}
				}
			}
		});
		
	
		 $("#cagCheck").change(function() {
				
				if($("#cagCheck").is(":checked")){
					
					if($("#cagAuditFlag").val() !="C" ){
					$("#revAuditorComments").prop("disabled", true);
					$("#mcaAuditorComments").prop("disabled", true);
					$("#cagAuditorComments").prop("disabled", false);
					
					$("#mcaCheck").not(this).prop('checked', false);
					$("#revCheck").not(this).prop('checked', false);
					if($("#revAuditFlag").val() !="R" ){
					$("#revAuditorComments").val("");
					
					$("#revAuditorChangeTimeForm").hide();
					$("#revAuditLoginForm").hide();
					
					
					}
					if($("#mcaAuditFlag").val() !="M" ){
					$("#mcaAuditorComments").val("");
					
					$("#mcaAuditLoginForm").hide();
					$("#mcaAuditorChangeTimeForm").hide();
					
					}
					}
					
				}else{
					if($("#cagAuditFlag").val() !="C" ){
					
					
				
					$("#cagAuditorComments").prop("disabled", false);
					if($("#revAuditFlag").val() !="R" ){
					$("#revAuditorComments").val("");
					$("#revAuditorComments").prop("disabled", false);
					
					$("#revAuditorChangeTimeForm").show();
					$("#revAuditLoginForm").show();
					
					}
					if($("#mcaAuditFlag").val() !="M" ){
					$("#mcaAuditorComments").val("");
					$("#mcaAuditorComments").prop("disabled", false);
					
					$("#mcaAuditLoginForm").show();
					$("#mcaAuditorChangeTimeForm").show();
					
					}
					}
					
				}
			});
	
   

});



function searchForm(obj) {
	var errorList = [];
	
	var p_date = $("#p_date").val();
	var locId = $("#locationId").val();
	var shift=$('#shift').val();

	if (p_date == 0) {
		errorList.push(getLocalMessage("Water.validation.pdate"));
	}

	if (shift == 0) {
		errorList.push(getLocalMessage("Water.validation.shift"));
	}

	if (locId == 0) {
		errorList.push(getLocalMessage("Water.validation.Ward"));
	}
   	
	
    if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		$("#errorDiv").hide();
		
	var requestUrl = "AuditReceipt.html?searchAuditReceipt";
   	var requestData = {
   		"p_date" : p_date,
   		"shift" : shift,
   		"locId" : locId
   		
   	};
   	var divName = '.content-page';
   	var ajaxResponse = __doAjaxRequest(requestUrl, 'post', requestData, false,'json');
   	var table = $('#allAuditReceiptId').DataTable();
   	table.rows().remove().draw();
   	$(".warning-div").hide();
   	
	
   	var result = [];
   	$.each(ajaxResponse, function(index) {
   		
   		var obj = ajaxResponse[index];
   		var receiptNumber = obj.receiptNumber;
   	
   		var date = new Date(obj.rmDate);
   	
   		var issueDate = date.toLocaleDateString('es-CL', {
   			  day: 'numeric', month: 'numeric', year: 'numeric'
   			}).replace(/ /g, '-');
   			
   	
   		var rmAmount = obj.rmAmount;
   		var rmRcptid = obj.rmRcptid;
   		    var ward = obj.deptName;
   	var applicationNo = obj.rmV1;
   	
	var rmLo1 = obj.rmLo1;
	var rmLo2 = obj.rmLo2;
	var rmLo3 = obj.rmLo3;
	
	

	if (ward == null) {
		ward = "";
	}
	if (applicationNo == null) {
		applicationNo = "";
	}
	if (rmLo1 == null) {
		rmLo1 = "";
	}
	if (rmLo2 == null) {
		rmLo2 = "";
	}
	if (rmLo3 == null) {
		rmLo3 = "";
	}						
   		
   		
     	
   			result.push([ 
   				    '<div align="center">' + ward + '</div>',
   				    '<div align="center">' + applicationNo + '</div>',
   				    '<div align="center">' + receiptNumber + '</div>',
   				    '<div align="center">' + issueDate + '</div>',
					'<div align="center">' + rmAmount + '</div>',
					'<div align="center">' + rmLo1 + '</div>',
					'<div align="center">' + rmLo2 + '</div>',
					'<div align="center">' + rmLo3 + '</div>',
					'<div align="center"><a title="Action" class="btn btn-success btn-sm" data-original-title="Action" '+
					'onclick="viewAuditReceiptByReceiptId(\''+rmRcptid+'\')"><i class="fa fa-bell-o"></i></a></div>',]);
   	
   		
   		
   	
   	});
   	table.rows.add(result);
   	table.draw();
   
	
	
	}
}


function viewAuditReceiptByReceiptId(receiptId) {
	
	
	var URL = 'AuditReceipt.html?getAuditReceiptApproval';
	var requestData = {
		'rmRcptid' : receiptId
	}
	var divName = '.content-page';
	var ajaxResponse = doAjaxLoading(URL, requestData, 'html', divName);
	$(divName).removeClass('ajaxloader');
	$(divName).html(ajaxResponse);
	 prepareTags();
	

	
}


function saveAndUpdateAuditReceipt(element) {
	
	var errorList = [];
	errorList = validateAuditReceiptForm(errorList);
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		var result = saveOrUpdateForm(element,
				"Day End Audit For Revenue Auditor Sucessfully Submited!", 'AuditReceipt.html',
				'saveAndUpdateAuditReceipt');
		return result;
	}
	
	
}

function validateAuditReceiptForm(errorList) {
	
	/*var revAuditorID = $("#revAuditorID").val().trim();
	var mcaAuditorID = $("#mcaAuditorID").val().trim();
	var cagAuditorID = $("#cagAuditorID").val().trim();
	
	if ((revAuditorID == null || revAuditorID == "0" || revAuditorID == "") && (mcaAuditorID == null || mcaAuditorID == "0" || mcaAuditorID == "") && (cagAuditorID == null || cagAuditorID == "0" || cagAuditorID == "")   ) {
		errorList.push(getLocalMessage("Please Enter Any One Auditor Id"));
	}*/
	  var revCheck=null;
	  var mcaCheck=null;
	  var cagCheck=null;
	  
	  
	  if($("#revCheck").is(":checked")){
		  revCheck=$("#revCheck").val(); 
		  $("#revCheckBoxFlag").val(revCheck);
	  }
	  
	  if($("#mcaCheck").is(":checked")){
		  mcaCheck=$("#mcaCheck").val();
		  $("#mcaCheckBoxFlag").val(mcaCheck);
	  }
	  
	 if($("#cagCheck").is(":checked")){
		  cagCheck=$("#cagCheck").val();
		  $("#cagCheckBoxFlag").val(cagCheck);
	 }
	  

	 if (!$("#revCheck").is(":checked") && !$("#mcaCheck").is(":checked")
			&& !$("#cagCheck").is(":checked")) {
		errorList.push(getLocalMessage("Please select  one check box."));
	}
	 
	 
	var nomType = $("input[name='approveRejectFlag']:checked").val();
	
		if (nomType == null || nomType == "0" || nomType == "") {
			errorList.push(getLocalMessage("Please Select Radio Button"));
		}
	
	return errorList;
}

