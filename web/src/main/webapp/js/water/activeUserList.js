


$(document).ready(function() {
	$("#activeUser").prop("checked", true);
});

function searchForm(obj) {

	var errorList = [];
	var locId = $("#locationId").val();

	if (locId == 0) {
		errorList.push(getLocalMessage("Water.validation.Ward"));
	}

	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		$("#errorDiv").hide();
		var requestData = {
				'locId' : locId
			}
			var URL = 'ActiveUserList.html?getActiveUserList';
			var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
			window.open(returnData, '_blank');
		/*window.open("ActiveUserList.html?getActiveUserList&locId=" + locId,
				"_blank");*/

	}

}

function hideShowDetails() {
	
	
	var activeUserForm = $('input[type=radio]:checked').val();
	if (activeUserForm == "AU") {
		$(".showWard").show();
		$(".hideShowButton").show();
	} else if(activeUserForm == "UF"){
		$(".showWard").hide();
		$(".hideShowButton").hide();
		window.open('images/aqua/User_Form_Data.pdf',"_blank");
	}

}