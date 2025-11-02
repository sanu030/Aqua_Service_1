function submitEntryDetails(element){
	var errorList = [];
	errorList = validateHearingForm(errorList);
	if (errorList.length == 0) {
		 return saveOrUpdateForm(element,"shedule save successfully!", 'AdminHome.html', 'saveHearing');
	} else {
		displayErrorMsgs(errorList);
	}
}
function validateHearingForm(errorList){
	var nameOfHearingAuthority =$("#nameofHearingAuthoritys").val();
	var hearingRemark=  $("#remark").val();
	var availPerson= $("#availPerson").val();
	var name=  $("#name").val();
	var mobno= $("#mobno").val();
	var hearingStatus= $("#hearingStatus").val();
	
	if(nameOfHearingAuthority=='' || nameOfHearingAuthority == undefined){			 
		 errorList.push(getLocalMessage("Please enter name of Hearing Authoritys")); 
	 }
	 if(hearingRemark=='' || hearingRemark == undefined){
		  errorList.push(getLocalMessage("Please enter Hearing Remark")); 
	 }
	 if(availPerson=='' || availPerson == undefined){			 
		 errorList.push(getLocalMessage("Please select Avail Person")); 
	 }
	 if(name=='' || name == undefined){			 
		 errorList.push(getLocalMessage("Please enter Name Of Person")); 
	 }
	/* if(mobno=='' || mobno == undefined){			 
		 errorList.push(getLocalMessage("Please enter Mobile No")); 
	 }*/
	 if ($.trim($("#mobno").val()) == ''
			|| $.trim($("#mobno").val()) == null) {
		errorList.push(getLocalMessage("obj.val.mob.not.empty"));
	      } 
		else {
			var phoneno = /^[1-9]{1}[0-9]{9}$/;
			var phNo = $.trim($("#mobno").val());
			if (!phoneno.test(phNo)) {
				errorList.push(getLocalMessage("Please enter Valid mobile number"));
			}
		}
		if ($.trim($("#EmailID2").val()) != '') {
			var emailAdd = $.trim($("#EmailID2").val());
			var emailPattern = /^\w+([\.-]?\w+)*@\w+([\.-]?\w+)*(\.\w{2,3})+$/;
			if (!emailPattern.test(emailAdd)) {
				errorList.push(getLocalMessage("Please enter valid email"));
			}
		}
	 if(hearingStatus=='' || hearingStatus == undefined || hearingStatus=='0'){			 
		 errorList.push(getLocalMessage("Please select Hearing Status ")); 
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