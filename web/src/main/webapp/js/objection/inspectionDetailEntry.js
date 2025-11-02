$(document).ready(function(){
	prepareDateTag();
	
});

function submitEntryDetails(element){
	var errorList = [];
	errorList = validateHearingForm(errorList);
	if (errorList.length == 0) {
		 return saveOrUpdateForm(element,"shedule save successfully!", 'AdminHome.html', 'saveInspection');
	} else {
		displayErrorMsgs(errorList);
	}
}



function validateHearingForm(errorList){
	
	var empId =$("#empId").val();
	var hearingRemark=  $("#remark").val();
	var availPerson= $("#availPerson").val();
	var name=  $("#name").val();
	var mobno= $("#mobno").val();
	
	if(empId=='' || empId == undefined || empId=='0'){			 
		 errorList.push(getLocalMessage("Please select name of Inspection Authoritys")); 
	 }
	 if(hearingRemark=='' || hearingRemark == undefined){
		  errorList.push(getLocalMessage("Please enter Inspection Remark")); 
	 }
	 if(availPerson=='' || availPerson == undefined){			 
		 errorList.push(getLocalMessage("Please select Avail Person")); 
	 }
	 if(name=='' || name == undefined){			 
		 errorList.push(getLocalMessage("Please enter Name Of Person")); 
	 }
	 if(mobno=='' || mobno == undefined){			 
		 errorList.push(getLocalMessage("Please enter Mobile No")); 
	 }
	return errorList;
}

function displayErrorMsgs(errorList){
	
	var errMsg = '<ul>';
	var errMsg = '<button type="button" class="close" aria-label="Close" src="css/images/close.png" onclick="closeOutErrBox()"><span aria-hidden="true">&times;</span></button><ul>';
	$.each(errorList, function(index) {
		errMsg += '<li><i class="fa fa-exclamation-circle"></i> &nbsp;' + errorList[index] + '</li>';
	});

	errMsg += '</ul>';
	$("#errorDiv").html(errMsg);
	$("#errorDiv").show();
	$("html, body").animate({ scrollTop: 0 }, "slow");
	return false;
}

function showErrorOnPage(errorList){	
	var errMsg = '<ul>';
	var errMsg = '<button type="button" class="close" aria-label="Close" src="css/images/close.png" onclick="closeOutErrBox()"><span aria-hidden="true">&times;</span></button><ul>';
	$.each(errorList, function(index) {
		errMsg += '<li><i class="fa fa-exclamation-circle"></i> &nbsp;' + errorList[index] + '</li>';
	});

	errMsg += '</ul>';
	$("#errorDiv").html(errMsg);
	$("#errorDiv").show();
	$("html, body").animate({ scrollTop: 0 }, "slow");
	return false;
	
}