

function saveNonSlumRejectionLetter(element) {	
	var errorList = [];
	errorList = validateForm(errorList);
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
	var idnId=$("#idnId").val();
	var descision = $('input[name="workflowActionDto.decision"]:checked').val();
	var result = saveOrUpdateForm(element,
			"Non Slum Rejection-Letter Applied Successfully !", 'AdminHome.html',
			'saveform');
	
	if(descision == 'REJECTED'){
	window.open("SlumNonSlumRejectionLetter.html?generateRejectionLetter&idnId=" +idnId+"&sendSms="+true,"_blank");
	}
	return result;
}
}


function validateForm(errorList) {	 
	var decision = $("input:radio[name='workflowActionDto.decision']").filter(":checked").val();
		if(decision == undefined || decision == ""){
			errorList.push("Please Select Decision");
		}else if(decision == "SEND_BACK"){
			if($("#serverEvent").val()=="0" || $("#serverEvent").val()==null){
				errorList.push("Please Select Event");
			}
			if($("#eventEmp").val()==null){
				errorList.push("Please Select Employee");
			}
		}else if(decision == "FORWARD_TO_EMPLOYEE"){
			if($("#roleType").val()=="0" || $("#roleType").val()==null){
				errorList.push("Please Select Role");
			}
			if($("#empId").val()==null){
				errorList.push("Please Select Employee");
			}
		}	
	var descision = $('input[name="workflowActionDto.decision"]:checked').val();
	if(descision == 'REJECTED' && $("#designation").val() != 'AEWW'){
		errorList.push(getLocalMessage("Only AEWW Can Generate the Rejection Letter, Please Change Your Decision"));
	}
	
	var count = 0;
	$("#rejectionLetter tbody tr")
			.each(
					function(i) {
						
						if ($("#condNo" + i).is(':checked')) {
						
							count++;
							if (i == 4) {
								var condTex1 = $("#condFourTextBoxOne").val();
								var condTex2 = $("#condFourTextBoxTwo").val();
								var condTex3 = $("#condFourTextBoxThree").val();
								if (condTex1 == null || condTex1 == "" || condTex2 == null || condTex2 == "" || condTex3 == null || condTex3 == "") {
									errorList
											.push(getLocalMessage("Please Enter Text  In Condition ")
													+ i);
								}
							}
							if (i == 11 || i == 12 || i == 13 || i == 14) {
								var condTex = $("#condNineTextEleven").val();
								if (condTex == null || condTex == "") {
									errorList
											.push(getLocalMessage("Please Enter Text  In Condition ")
													+ i);
								}
							}
							$("#condNo" + i).prop('checked', true).val('Y/'+(i));		
						}
						if(! $("#condNo" + i).is(':checked')){		
							$("#condNo" + i).prop('checked', true).val('N/'+(i));						
						}
					});
	if (count == 0) {
		errorList.push(getLocalMessage("Please Select Atleast One Checkbox"));
	}

	return errorList;
}


function back(){
	var appId=$("#idnId").val();
	window.location.href='NewWaterConnectionForm.html?getFilterData&applicationId='+appId;
}