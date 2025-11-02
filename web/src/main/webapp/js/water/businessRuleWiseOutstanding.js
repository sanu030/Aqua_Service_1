
function searchForm(obj) {
	
	
	var errorList = [];
	var locId = $("#locationId").val();
    var groupCategory=$("#groupCategory").val();
    var groupCode=$("#groupCode").val();   
    
	if(locId==0)
	{
		errorList.push(getLocalMessage("Water.validation.Ward"));
	}
	
	
	if(locId==-1)
		{
		locId=0;
		}
	
	if(groupCategory==undefined||groupCategory==""||groupCategory==0){
		errorList.push("Please select the group category");
	}
	
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		$("#errorDiv").hide();
		var requestData ="&locId=" + locId +"&groupCategory="+ groupCategory+"&groupCode="+groupCode;
		var URL = 'BusinessRuleWiseOutstandingReport.html?getBusinessRuleWiseOutstandingReport';
        var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
        document.getElementById("search").disabled = true; //Disable button on popup window Aqua Slowness
		var curOpenWindow = window.open(returnData,'_blank');
		var timer = setInterval(function() {
			if(curOpenWindow.closed) {
				clearInterval(timer);
				document.getElementById("search").disabled = false; //Enable button on close window Aqua Slowness
				//alert('closed');
			}
		}, 1000);
		}

}

function getGroupCode() {

	$('.error-div').hide();
	$("#groupCode").text('');
	$("#groupCode").html('');
	var groupCategory = $('#groupCategory').val();
	var requestData = "groupCategory=" + groupCategory;
	
		
	
	if ($('#groupCategory').val() > 0) {
		var url = "BusinessRuleWiseOutstandingReport.html?groupCodeList";
		var returnData = __doAjaxRequest(url, 'post', requestData, false,
				'');
		$('#groupCode').append(
				$("<option></option>").attr("value", 0).text(
						"Select group Code"));
		
		if (returnData != "") {
			$.each(returnData, function(index, value) {
				$('#groupCode').append(
						$("<option></option>")
								.attr("value", value).text(
										value));
			});
		}
		$("#groupCode").trigger("chosen:updated");
	}
}

