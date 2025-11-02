$(document).ready(function() {
	if ($("#saveMode").val() == 'E') {
		$("#fpLetter tbody tr").each(function(i) {

			if ($("#condNo" + i).val() == 'Y/' + i) {
				$("#condNo" + i).prop('checked', true);
			} else if ($("#condNo" + i).val() == 'N/' + i) {
				$("#condNo" + i).prop('checked', false);
			}
		});
	}
});

function saveNoDuesFpLetter(element) {
	var errorList = [];
	errorList = validateFormNonSlum(errorList);
	var descision = $('input[name="workflowActionDto.decision"]:checked').val();
	if (descision == undefined || descision == "") {
		errorList.push("Please Select The Decision")
	}
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		var idnId = $("#idnId").val();
		var result = saveOrUpdateForm(element, "FP-Latter Applied Successfully !", 'AdminHome.html', 'saveform');

		if (descision == 'APPROVED' && $("#designation").val() == 'AEWW') {
			window.open("NonSlumFPLetter.html?generateNoDuesFPLetter&idnId=" + idnId+"&sendSms="+true, "_blank");
		}
		return result;
	}
}

function validateFormNonSlum(errorList) {
	var count = 0;
	$("#fpLetter tbody tr").each(function(i) {
		if ($("#condNo" + i).is(':checked')) {
			count++;
			if (i == 5) {
				var condTex = $("#textBox5").val();
				if (condTex == null || condTex == "") {
					errorList.push(getLocalMessage("Please Enter Text  In Condition ") + i);
				}
			}
			if (i == 6) {
				var condTex = $("#textBox6").val();
				if (condTex == null || condTex == "") {
					errorList.push(getLocalMessage("Please Enter Text  In Condition ") + i);
				}
			}
			if (i == 7) {
				var condTex = $("#textBox7").val();
				if (condTex == null || condTex == "") {
					errorList.push(getLocalMessage("Please Enter Text  In Condition ") + i);
				}
			}
			if (i == 8) {
				var condTex = $("#textBox8").val();
				if (condTex == null || condTex == "") {
					errorList.push(getLocalMessage("Please Enter Text  In Condition ") + i);
				}
			}
			if (i == 9) {
				var condTex = $("#textBox9").val();
				if (condTex == null || condTex == "") {
					errorList.push(getLocalMessage("Please Enter Text  In Condition ") + i);
				}
			}
			$("#condNo" + i).prop('checked', true).val('Y/' + (i));

		}
		if (!$("#condNo" + i).is(':checked')) {
			$("#condNo" + i).prop('checked', true).val('N/' + (i));
		}

	});
	if (count == 0) {
		errorList.push(getLocalMessage("Please Select Atleast One Checkbox"));
	}

	return errorList;
}

