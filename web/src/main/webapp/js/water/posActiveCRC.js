/**
 * Rohan Tawade
 */
function saveCRCData(element) {
	var errorList = [];
	errorList = validateInputCheck(errorList);
	errorList = validateClientId(errorList);
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		return saveOrUpdateForm(element, "Successfully Updated!", 'AdminHome.html', 'submitUpdateData');
	}
}

function validateInputCheck(errorList) {
	// Check if atleast one checkBox is selected
	var isChecked = $('input[type="checkbox"][name*="selectedList"]:checked').length > 0;
	if (!isChecked) {
		errorList.push("Please select at least one Check box");
	}
	return errorList;
}

function validateClientId(errorList) {
	// Check if POS Client ID is entered for selected rows
	$('input[type="checkbox"][name*="selectedList"]:checked').each(function() {
		const match = $(this).attr('name').match(/\[(\d+)\]/);
		if (!match) return;

		const index = match[1];
		const clientIdInput = $(`input[name="empList[${index}].emppayrollnumber"]`);
		const clientId = clientIdInput.val().trim();

		if (!clientId) {
			errorList.push(`Please enter Client ID of POS Machine for selected row ${parseInt(index) + 1}`);
		} else {
			// Check if POS Client ID entered is unique
			var validateUrl = 'POSCRCList.html?validateClientId';
			var validateData = { "empClientId": clientId };
			var ajaxResponse = __doAjaxRequest(validateUrl, 'POST', validateData, false, 'json');
			if (ajaxResponse != 0 || ajaxResponse != '0') {
				errorList.push(`Entered Client ID of POS Machine for selected row ${parseInt(index) + 1} is already present.`);
			}
		}
	});
	return errorList;
}