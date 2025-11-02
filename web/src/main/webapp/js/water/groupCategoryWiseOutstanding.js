$(document).ready(function() {
	
	$("#groupCat").hide();
	$("#binder").hide();
	
});


function searchForm(obj) {
	
	
	var errorList = [];
	var locId = $("#locationId").val();
    var groupCategory=$("#groupCategory").val();
    var binder=$("#binderId").val();
    var reportType=$("#reportType").val();
   
	if(locId==0)
	{
		errorList.push(getLocalMessage("Water.validation.Ward"));
	}
	
	
	if(locId==-1)
		{
		locId=0;
		}
	
	
	
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		$("#errorDiv").hide();
		var requestData ="&locId=" + locId +"&groupCategory="+ groupCategory+"&binder="+binder+"&reportType="+reportType;
		var URL = 'GroupCategoryWiseOutstandingReport.html?getGroupCategoryWiseOutstandingReport';
        var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
        window.open(returnData,'_blank' );
		}

}

function getBinderData() {

	$('.error-div').hide();
	$("#binderId").text('');
	$("#binderId").html('');
	var locId = $('#locationId').val();
	var requestData = "locationId=" + locId;
	
		
	
	if ($('#locationId').val() > 0) {
		var url = "GroupCategoryWiseOutstandingReport.html?BinderList";
		var returnData = __doAjaxRequest(url, 'post', requestData, false,
				'');
		$('#binderId').append(
				$("<option></option>").attr("value", 0).text(
						"Select Binder"));
		
		
		
		if (returnData != "") {
			$.each(returnData, function(index, value) {
				$('#binderId').append(
						$("<option></option>")
								.attr("value", value.lookUpId).text(
										value.lookUpCode));
			});
		}
		$("#binderId").trigger("chosen:updated");
	}
}

function showCategoryBinder()
{
	var reportType=$("#reportType").val();
	
	if(reportType=='groupCategory')
	{
		$("#groupCat").show();
		$("#binder").hide();
	}
	else if(reportType=='binder')
	{
		$("#groupCat").hide();
		$("#binder").show();
	}
}
