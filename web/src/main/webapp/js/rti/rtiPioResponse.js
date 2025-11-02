$(function() {

	/*To add new Row into table*/ 
	$("#attachDoc").on('click', '.addCF', function() {
		
		alert("ggg");
		var errorList = [];
		 errorList = validatePioResponseTable(errorList);
		if (errorList.length == 0) {
			var content = $("#attachDoc").find('tr:eq(1)').clone();
			$("#attachDoc").append(content);
			content.find("input:text").val('');
			content.find("select").val('0');
			reOrderRtiRequestTableSequence('.appendableClass');
			return false;
		} else {
			displayErrorsOnPage(errorList);
		}

	});
	
	/*To delete Row From the table*/ 
	$("#attachDoc").on('click', '.delButton', function() {
		
		
		alert("hhh");
		if ($("#attachDoc tr").length != 2) {
			$(deleteRow).parent().parent().remove();
			/*$(deleteRow).closest('tr').remove();*/
			reOrderRtiRequestTableSequence('.appendableClass');
		} else {
			var errorList = [];
			errorList.push(getLocalMessage("rti.firstrowcannotbeRemove"));
			displayErrorsOnPage(errorList);
		}
	});

	$("#rtiIncreTable").on('click', '.addCF', function() {
		
		alert("hhh");
		var errorList = [];
		 errorList = validateUnitDetailTable(errorList);
		if (errorList.length == 0) {
			var content = $("#rtiIncreTable").find('tr:eq(1)').clone();
			$("#rtiIncreTable").append(content);
			content.find("input:text").val('');
			content.find("select").val('0');
			reOrderRtiRequestTableSequence('.rtiRequestt');
			return false;
		} else {
			displayErrorsOnPage(errorList);
		}

	});

	$("#rtiIncreTable").on('click', '.remCF', function() {
		
		alert("hhh");
		if ($("#rtiIncreTable tr").length != 2) {
			$(this).parent().parent().remove();
			reOrderRtiRequestTableSequence('.rtiRequestt');
		} else {
			var errorList = [];
			errorList.push(getLocalMessage("rti.firstrowcannotbeRemove"));
			displayErrorsOnPage(errorList);
		}
	});
});

function reOrderRtiRequestTableSequence() {
	$(appendableClass).each(
		function(i) 
		{
			
			alert("jj");
			// id binding
			$(this).find("input:text:eq(0)").attr("id", "unitNo" + i);
			$(this).find("select:eq(0)").attr("id", "mediaType" + i);
			$(this).find("input:text:eq(1)").attr("id", "quantity" + i);
			$(this).find("input:text:eq(2)").attr("id", "info" + i);

			// path binding
			$(this).find("input:text:eq(0)").attr("name", "reqDTO.srNo" + i);
			$(this).find("select:eq(0)").attr("name", "reqDTO.rtiMediaListDTO[0].mediaType" + i);
			$(this).find("input:text:eq(1)").attr("name","reqDTO.quantity" + i);
			$(this).find("input:text:eq(2)").attr("name","reqDTO.description" + i);

			// to increment serial number
			var incr = i + 1;
			$("#unitNo" + i).val(incr);

		});
}

function reOrderRtiRequestTableSequence(rtiRequestt) {
	$(rtiRequestt).each(function(i) {

		// id binding
		$(this).find("input:text:eq(0)").attr("id", "unitNo" + i);
		$(this).find("input:text:eq(2)").attr("id", "remark" + i);

		// path binding
		$(this).find("input:text:eq(0)").attr("name", "reqDTO.srNo" + i);
		$(this).find("input:text:eq(1)").attr("name", "reqDTO.rtiRemarks" + i);

		// to increment serial number
		var incr = i + 1;
		$("#unitNo" + i).val(incr);

	});

}

function getEmployeeName(obj) {	
	
	var requestData = {
		"deptId" : $(obj).val()
	};
	$('#empname').html('');
	$('#empname').append(
			$("<option></option>").attr("value", "0").text(
					getLocalMessage('selectdropdown')));
	
	var ajaxResponse = __doAjaxRequest('PioResponse.html?getEmpName', 'POST',requestData, false,'html');
	var prePopulate = JSON.parse(ajaxResponse);

	$.each(prePopulate, function(index, value) {
		$('#empname').append(
				$("<option></option>").attr("value", value[0]).text(
						(value[1])));
	});
	$('#empname').trigger("chosen:updated");
}


function deleteRow(btn) {
	 
	 alert("kk");
	  var errorList = [];
	 if ($("#attachDoc tr").length != 2)
		  {
		  var row = btn.parentNode.parentNode;
		  row.parentNode.removeChild(row);
		  }
	  else{
		  errorList.push(getLocalMessage("rti.firstrowcannotbeRemove"));
			displayErrorsOnPage(errorList);
	  }
	}

$(document).ready(
function() {
	
	$("#rtiAction").change(
		function(e) 
		{
			if ($('#rtiAction option:selected').attr('code') == "A") 
				
			{
				
				$("#approved").show();
				$("#forward").hide();
				$("#forwardtodept").hide();
				$('#forward').children().find('input,textarea').each(function(){
					   $(this).val('');
					});
				$("#othForwardPioModNo").val('0');
				$("#uploadTagDiv").show();									
				$("#reasonForLoiNa").hide();
				$("#fullpartial").show();
				$("#fullpartial").val('0');
				$("#remarkfields").hide();
				getRemarkDetailsByAction();
				//$("#quantity").val('');
				
			}

			else if ($('#rtiAction option:selected').attr('code') == "R") 
			{
				$("#uploadTagDiv").hide();
				$("#approved").hide();
				$("#forward").hide();
				$("#forwardtodept").hide();
				$("#rejectremark").show();
				$("#fullpartial").hide();
				$('#forward').children().find('input,textarea').each(function(){
					$(this).val('');
				});
				$('#approved').children().find('input,textarea').each(function(){
					$(this).val('');
				});
				$("#othForwardPioModNo").val('0');
				$("#loiApplicable").val('0');
				$("#quantity").val('');
				$("#info").val('');
				$("#remarkfields").show();
				
				
									 
			} else if ($('#rtiAction option:selected').attr('code') == "FO") {
				$("#uploadTagDiv").hide();
				$("#forwardtodept").hide();
				$("#approved").hide();
				$('#approved').children().find('input,textarea').each(function(){
					$(this).val('');
				});
				$("#loiApplicable").val('0');
				$("#quantity").val('');
				$("#info").val('');
				$("#forward").show();
				$("#fullpartial").hide();
				$("#remarkfields").hide();

			}
			else if ($('#rtiAction option:selected').attr('code') == "FDE") {
		
					$("#forwardtodept").show();
					$("#uploadTagDiv").hide();
					$("#approved").hide();
					$("#rtiDeptId").val('0');
					$('#approved').children().find('input,textarea').each(function(){
						$(this).val('');
					});
					$("#loiApplicable").val('0');
					$("#quantity").val('');
					$("#info").val('');
					$("#forward").show();
					$("#fullpartial").hide();
					$("#forward").hide();
					$("#remarkfields").hide();
			}
		});

	$("#loiApplicable").change(
		function(e) 
		{								
			if ($('#loiApplicable option:selected').attr('code') == "LNA") {
				$("#reasonForLoiNa").show();
				$("#uploadTagDiv").hide();

			} else if ($('#loiApplicable option:selected').attr('code') == "LA") {
				$("#reasonForLoiNa").hide();
				$("#uploadTagDiv").show();
			}
		});
	
	
	$("#partialInfoFlag").change(
			
			function(e) 
			{
				
				if ($('#partialInfoFlag option:selected').attr('code') == "F") 
				{
					$("#rejectremark").hide();
					$("#remarkfields").hide();
					$("#approvalremark").hide();
				}
				else if ($('#partialInfoFlag option:selected').attr('code') == "P") 
				{
					$("#rejectremark").show();
					$("#approvalremark").show();
					$("#remarkfields").show();
				}
				
			});
			
	/*$('#rtiPioForm').validate({
		onkeyup: function(element)
		{
			this.element(element);
			console.log('onkeyup fired');
		},
		onfocusout: function(element) 
		{
			this.element(element);
			console.log('onfocusout fired');
		}
	});*/
			
	fileCountUpload(this);
});


function resetPioForm() {
	$('input[type=text]').val('');
	$(".alert-danger").hide();
	$("#rtiPioForm").validate().resetForm();
	}


function fileCountUpload(element) {
	
	
	/*var errorList = [];
	errorList = validatePioResponseTable(errorList);
	 if (errorList.length > 0) { 
	       $("#errorDiv").show();
	       displayErrorsOnPage(errorList);
			 } 
	 else {
			$("#errorDiv").hide();*/
	var formName = findClosestElementId(element, 'form');
	var theForm = '#' + formName;
	var requestData = __serializeForm(theForm);
	var response = __doAjaxRequest('PioResponse.html?fileCountUpload', 'POST',
			requestData, false, 'html');
		$("#uploadTagDiv").html(response);
			prepareTags();
}
//}

function submitPioResponse(element) {
	
	var errorList = [];
	//errorList = validatePioResponseTable(errorList);
	errorList = validatePioResponse(errorList);
	if (errorList.length == 0) {
		clearField();
		
		if($('#rtiAction option:selected').attr('code') == "FO")
			{
			
		return saveOrUpdateForm(element, "Response Submitted Successfully", "PioResponse.html?PrintFormEReport", 'saveAndMediaCharge');
			}else{
		return saveOrUpdateForm(element, "Response Submitted Successfully", "AdminHome.html", 'saveAndMediaCharge');		
			}
			
	} else {
		displayErrorsOnPage(errorList);
	}
}

function clearField(){
	
}

//Validate Pio Response Table
function validatePioResponseTable(errorList){
	$(".appendableClass").each(function(i) {	
		
		var mediaType = $("#mediaType" + i).val();
		var quantity = $("#quantity" + i).val();
		var description = $("#info" + i).val();
			
			var constant = i+1;
			
		if(mediaType == '0' || mediaType == undefined || mediaType == ""){			 
			 errorList.push(getLocalMessage("rti.validation.MediaType")+" " +constant); 
		 }
		if(quantity == "" || quantity == undefined){
		errorList.push(getLocalMessage("rti.validation.Quantity")+" " +constant);	
		}
		if(description == "" || description == undefined){
		errorList.push(getLocalMessage("rti.validation.Description")+" " +constant);	
		}
					
		});
		return errorList;	
	}



function validatePioResponse(errorList) {
	
	
	var action = $("#rtiAction").val();
	var fp = $("#partialInfoFlag").val();
	var loi = $("#loiApplicable").val();
	var remark = $("#remark").val();
	/*var media = $("#mediaType").val();
	var quantity = $("#quantity").val();
	var description = $("#info").val();*/
	var authorityName = $("#inwAuthorityName");
		
	if (action == "0" || action == undefined || action == "") {
		errorList.push(getLocalMessage("rti.validation.Action"));
	}else if ($('#rtiAction option:selected').attr('code') == "A" && (loi == "0" || loi == undefined || loi == "")){
		errorList.push(getLocalMessage("rti.validation.loi"));
	}
	if ($('#rtiAction option:selected').attr('code') == "A" && (fp == "0" || fp == undefined || fp == "")) {
		errorList.push(getLocalMessage("rti.validation.FullPartial"));
	}
	if ($('#rtiAction option:selected').attr('code') == "A" && $('#partialInfoFlag option:selected').attr('code') == "P") {
		if(remark == "" || remark == undefined || remark == "0"){
		errorList.push(getLocalMessage("rti.validation.remarkDetails"));
		}
	}
	if ($('#loiApplicable option:selected')
			.attr('code') == "LA" && $('#rtiAction option:selected')
			.attr('code') == "A"){
		/*if (media == "0" || media == undefined) {
			errorList.push(getLocalMessage("rti.validation.MediaType"));
		}
		if (quantity == "" || quantity == undefined) {
			errorList.push(getLocalMessage("rti.validation.Quantity"));
		}
		if (description == "" || description == undefined) {
			errorList.push(getLocalMessage("rti.validation.Description"));
		}		*/
	}else if ($('#loiApplicable option:selected')
			.attr('code') == "LNA" && $('#rtiAction option:selected')
			.attr('code') == "A"){
		if($("#reasonForSkipLOI").val() == "" || $("#reasonForSkipLOI").val() == undefined){

			errorList.push(getLocalMessage("rti.validation.reasonOfSkip"));
		}
	}	
	if ($('#rtiAction option:selected').attr('code') == "FO" && authorityName == "0" || authorityName == undefined || authorityName == "") 
	{
		errorList.push(getLocalMessage("rti.validation.authorityName"));
	}
	
	return errorList;
}

function backPage(){
	window.location.href=getLocalMessage("rti.adminHome");
}

/*function closePage(){
	window.location.href=getLocalMessage("rti.adminHome");
}*/


function getRemarkDetailsByAction(element)
{
	
	var rtiAction = $('#rtiAction option:selected').attr('value');
	var requestData = {"rtiAction":$('#rtiAction option:selected').attr('value')}
	var URL = 'PioResponse.html?remarkDetailsByAction';
	var returnData=  __doAjaxRequest(URL,'POST',requestData, false,'json');
	$('#remark').html('');
	$('#remark').append(
			$("<option></option>").attr("value", "0").text(
					getLocalMessage('selectdropdown')));

		$.each(returnData, function(index, value) {
			$('#remark').append(
					$("<option></option>").attr("value", value.artId).text(
							(value.artRemarks)));
		});
		$('#remark').trigger("chosen:updated");
}
