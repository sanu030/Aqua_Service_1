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

function saveFPLetter(element) {
	
	var errorList = [];
	errorList = validateForm(errorList);
	var decision = $('input[name="workflowActionDto.decision"]:checked').val();
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		var idnId = $("#idnId").val();
		var result = saveOrUpdateForm(element,"FP-Latter Applied Successfully !", 'AdminHome.html',	'saveform');
		if(decision == 'APPROVED' && $("#designation").val() == 'AEWW'){
			window.open("NonSlumFPLetter.html?generateFPLetter&idnId=" + idnId+"&sendSms="+true,	"_blank");
		}
		return result;
	}
}
function validateForm(errorList) {
	var count=0;
		$("#fpLetter tbody tr").each(function(i) {
			if($("#condNo" + i).is(':checked')){
				
				count++;
				
				
				if(i==9){
					var condTex=$("#textBox10").val();
					if (condTex == null ||  condTex == "") {
						errorList.push(getLocalMessage("Please Enter Text  In Condition ")+i);
					} 
				}
				if(i==10){
					var condTex=$("#textBox11").val();
					if (condTex == null ||  condTex == "") {
						errorList.push(getLocalMessage("Please Enter Text  In Condition ")+i);
					} 
				}
				if(i==11){
					var condTex=$("#textBox12").val();
					if (condTex == null ||  condTex == "") {
						errorList.push(getLocalMessage("Please Enter Text  In Condition ")+i);
					} 
				}
				
				if(i==12){
					
					var condTex=$("#textBox13").val();
					if (condTex == null ||  condTex == "") {
						
						errorList.push(getLocalMessage("Please Enter Text  In Condition ")+i);
					} 
				}
					if(i==13){
					
					var condTex=$("#textBox14").val();
					if (condTex == null ||  condTex == "") {
						
						errorList.push(getLocalMessage("Please Enter Text  In Condition ")+i);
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