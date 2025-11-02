$(document).ready(function() {
	
	
	$(function() {
		$('#dispatchDate').datepicker({
			dateFormat : 'dd/mm/yy',
			changeMonth : true,
			changeYear : true,
			minDate: 0
		});
	});
	

	$("#deliveryMode").change(function(e)
	{		
		if ($('#deliveryMode option:selected').attr('code') == "POC") 
		{
			$("#delrefno").show();
		} 
		else if (($('#deliveryMode option:selected').attr('code') == "EM")|| ($('#deliveryMode option:selected').attr('code') == "CAO") ||($('#deliveryMode option:selected').attr('value') == "0"))
		{
			$("#delrefno").hide();
		}
	});
	
	
	/*$('#rtiDispatchForm').validate({
		onkeyup : function(element) {
			this.element(element);
			console.log('onkeyup fired');
		},
		onfocusout : function(element) {
			this.element(element);
			console.log('onfocusout fired');
		}
	});*/
	
});


function backPage(){
	window.location.href=getLocalMessage("rti.adminHome");
}

function saveDispatchForm(obj) {	
	var errorList = [];
	errorList = validateDispatchForm(errorList);
	if (errorList.length == 0) {
		return saveOrUpdateForm(obj, "Dispatch Form Submitted Successfully", "AdminHome.html", 'saveDispatch');
	} else {
		displayErrorsOnPage(errorList);
	}
}


function validateDispatchForm(errorList) {	
	
	var delMode = $("#finalDispatchMode").val();
	var delRefNo = $("#deliveryReferenceNumber").val();
	/*var delDate = $("#dispatchDate").val();*/
	
	//var date = new Date(delDate, 'dd/mm/yyyy');

	
	/*var deliverDate = new Date(delDate);
	var presentDate = new Date();
	presentDate.setHours(0,0,0,0);
	
	if(deliverDate < presentDate){
		errorList.push(getLocalMessage("rti.validation.dispatchDate"));
	}*/
	
	
	if(delMode == "0" || delMode == undefined){
		
		errorList.push(getLocalMessage("rti.validation.deliveryMode"));
		
	}else if($('#deliveryMode option:selected').attr('code') == "POC")
	{	
		if(delRefNo == "" || delRefNo == undefined || delRefNo == 0){
			errorList.push(getLocalMessage("rti.validation.deliveryRefNo"));
		}
	}
	/*if(delDate = "0" || delDate == undefined)
	{
		errorList.push(getLocalMessage("rti.validation.deliveryDate"));
	}*/
	
	return errorList;
}
