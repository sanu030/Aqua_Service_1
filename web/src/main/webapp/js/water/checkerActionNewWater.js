$(document)
.ready(
		function() {
			$('#forward').hide();
			$('#sendBack').hide();

			if($('input[name="workflowActionDto.decision"]:checked').val()=="FORWARD_TO_EMPLOYEE" || $('input[name="workflowActionDto.decision"]:checked').val()=="FORWARD_TO_EMPLOYEE_FOR_REJECTION"){
				$("#forward").show();
			}else if($('input[name="workflowActionDto.decision"]:checked').val()=="SEND_BACK"){
				$("#sendBack").show();
			}
			var selectedServerEvent = $('#selectedServerEvent').val();
			if(selectedServerEvent && selectedServerEvent!= null){
				$('#serverEvent').val(selectedServerEvent);
			}
			 $("#comments").val("OK")
		});

function loadDataBasedOnDecision(obj){
	var	formName =	findClosestElementId(obj, 'form');
	var theForm	=	'#'+formName;
	var url	=	$(theForm).attr('action')+'?' + 'getWorkFlowActionDetail';
	if($('input[name="workflowActionDto.decision"]:checked').val()=="FORWARD_TO_EMPLOYEE" || $('input[name="workflowActionDto.decision"]:checked').val()=="FORWARD_TO_EMPLOYEE_FOR_REJECTION"){
		loadEmpRoles(obj);
	}else if($('input[name="workflowActionDto.decision"]:checked').val()=="SEND_BACK"){
		loadAllEvent(url);
	}else{
		$('#serverEvent').val('');
		$('#empId').val('');
		$('#eventEmp').val('');
		$("#forward").hide();
		$("#sendBack").hide();
	}
}

function loadAllEvent(url){
	$("#forward").hide();
	$("#sendBack").show();
	$('#serverEvent').html('');
	$('#eventEmp').html('');
	$('#empId').val('');
	var data = {
			"decision" : "SEND_BACK",
			"serEventId":null
	};		
	var returnData = __doAjaxRequest(url, 'POST', data, false);
	if(returnData!=null){
		$('#serverEvent').append('<option value="0">select</option>');

		$.each( returnData, function( key, value ) {
			
			if(value.includes("Process") || value.includes("Slum") || value.includes("mark") || value.includes("No Dues")){
			$('#serverEvent').append('<option value="' + key + '">' + value.substring(0,value.indexOf('L'))  + '</option>');
			}
		});
	}
}

function loadAllEmp(url){
	$("#forward").show();
	$("#sendBack").hide();
	$('#serverEvent').val('');
	$('#eventEmp').val('');
	$('#empId').html('');
	var data = {"decision" : "FORWARD_TO_EMPLOYEE",
			"serEventId":null};		
	$('#empId').html('');
	var returnData = __doAjaxRequest(url, 'POST', data, false);
	$.each( returnData, function( key, value ) {
		$('#empId').append('<option value="' + key + '">' + value  + '</option>');
	});
}

function loadAllEmpBasedOnEvent(obj){
	var	formName =	findClosestElementId(obj, 'form');
	var theForm	=	'#'+formName;
	var url	=	$(theForm).attr('action')+'?' + 'getWorkFlowActionDetail';
	/*	var url	='WorkFlowType.html?getWorkFlowActionDetail';
	 */	var servEventId=$("#serverEvent").val();
	 $('#eventEmp').html('');
	 var data = {"decision" : "SEND_BACK",
			 "serEventId":servEventId};		
	 var returnData = __doAjaxRequest(url, 'POST', data, false);
	 $.each( returnData, function( key, value ) {
		 if($("#desgnId").val() == 'JEWW' && key == $("#emplyId").val()){		 
		 $('#eventEmp').append('<option value="' + key + '">' + value  + '</option>');
		 }else if($("#desgnId").val() != 'JEWW'){
			 $('#eventEmp').append('<option value="' + key + '">' + value  + '</option>');
		 }
	 });
	 if(servEventId=="0_0"){
		 $("#sendBackEmp").hide();
	 }else{
		 $("#sendBackEmp").show();
	 }
	

}

function clearComment(obj){
	$("#comments").val("")
}


function loadEmpRoles(element) {
	$("#forward").show();
	$("#sendBack").hide();
	$('#serverEvent').val('');
	$('#eventEmp').val('');
	$('#empId').html('');
	var requestData = {};
	returnData = __doAjaxRequest('ProcessApproval.html?getEmpRoles', 'post', requestData, false, '');
	
	if (returnData != "") {
		$.each(returnData, function(index, value) {
			
			$('#roleType').append($("<option></option>").attr("value", value[0]).attr("code", value[1]).text(value[1]));
		});
	}
}

function loadEmpRolesWise(){
	$("#forward").show();
	$("#sendBack").hide();
	$('#serverEvent').val('');
	$('#eventEmp').val('');
	$('#empId').html('');
	var roleId =$('#roleType').val();
	var requestData = {
			"roleId" : roleId
	};
		
	returnData = __doAjaxRequest('ProcessApproval.html?loadEmpRoles', 'POST',requestData, false, '');
	
	if (returnData != "") {
		$.each(returnData, function(index, value) {
			$('#empId').append($("<option></option>").attr("value", value.empId).text(value.empname + " (" + value.emploginname + ")"));
		});
	}
	
}

