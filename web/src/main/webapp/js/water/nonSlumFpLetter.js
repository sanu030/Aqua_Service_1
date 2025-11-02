$(document).ready(function() {
	if($("#saveMode").val() == 'E'){
	$("#fpLetter tbody tr").each(function(i) {
		
		if($("#condNo" + i).val() == 'Y/'+ i){
			$("#condNo" + i).prop('checked', true);
		}else if ($("#condNo" + i).val() == 'N/'+ i){
		$("#condNo" + i).prop('checked', false);
		}
			});
	}	
});

function saveNonSlumFPLetter(element) {	
	var errorList = [];
	errorList = validateFormNonSlum(errorList);
	var descision = $('input[name="workflowActionDto.decision"]:checked').val();
	if(descision == undefined || descision ==""){
		errorList.push("Please Select The Decision")
	}
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		var idnId = $("#idnId").val();
		var result = saveOrUpdateForm(element, "FP-Latter Applied Successfully !", 'AdminHome.html','saveform');
		
		if(descision == 'APPROVED' && $("#designation").val() == 'AEWW'){
			window.open("NonSlumFPLetter.html?generateFPLetter&idnId=" + idnId +"&sendSms="+true,	"_blank");
		}		
		return result;
	}
}

function validateFormNonSlum(errorList) {
	var count = 0;
	$("#fpLetter tbody tr")
			.each(
					function(i) {
						
						if ($("#condNo" + i).is(':checked')) {

							count++;
							
							//Enhancement #96800
						/*	if (i == 16) {
								var condTex = $("#textBox16").val();
								if (condTex == null || condTex == "") {
									errorList
											.push(getLocalMessage("Please Enter Text  In Condition ")
													+ i);
								}
							}*/
							if (i == 17) {
								var condTex = $("#textBox17").val();
								if (condTex == null || condTex == "") {
									errorList
											.push(getLocalMessage("Please Enter Text  In Condition ")
													+ i);
								}
							}
							if (i == 18) {
								var condTex = $("#textBox18").val();
								if (condTex == null || condTex == "") {
									errorList
											.push(getLocalMessage("Please Enter Text  In Condition ")
													+ i);
								}
							}
							
							if (i == 19) {

								var condTex = $("#textBox19").val();
								if (condTex == null || condTex == "") {

									errorList
											.push(getLocalMessage("Please Enter Text  In Condition ")
													+ i);
								}
							}
							
							if (i == 20) {

								var condTex = $("#textBox20").val();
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


