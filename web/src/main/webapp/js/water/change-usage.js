$(function() {

	$("#searchConnection").click(function() {

		var theForm = '#changeOfUsageId';
		var connectionNumber = $.trim($("#conNum").val());
		console.log(connectionNumber);
		var data = __serializeForm(theForm);
		var URL = 'ChangeOfUsage.html?getConnectionInfo';

		var returnData = __doAjaxRequest(URL, 'POST', data, false);
		if (typeof (returnData) === "string") {
			$(formDivName).html(returnData);

		}
	});

});

$(function(){
    showHideBPL( $('#povertyLineId').val());
	 $("#povertyLineId").change(function () {
	        var isBelowPoverty = $('#povertyLineId').val();
	        showHideBPL(isBelowPoverty);
	    });
});
function showHideBPL(value){
	 if (value == 'Y') {
    	$('#bpldiv').show();
    } else {
    	$('#bpldiv').hide();
    }
}

function getChecklistAndCharges(obj) {
	
	var errorList = [];
	/*errorList = validateApplicantInfo(errorList);
	errorList = validateOldOwnerInfo(errorList);
	errorList = validateNewOwnerInfo(errorList);*/
	var isBPL = $('#povertyLineId').val();
	
	$('.appendableClass').each(function(i) {
		row=i+1;
		if (isAdditionalOwnerDetailRequired(i) == 'Y') {
			errorList = validateAdditionalOwnerTableData(errorList,i);
		}
	});
	
	
	if (errorList.length == 0) {
		var	formName =	findClosestElementId(obj, 'form');
		var theForm	=	'#'+formName;
		var requestData = {
				"isBPL" : isBPL
		};
		
			requestData = __serializeForm(theForm);

		var url	=	'ChangeOfUsage.html?getCheckListAndCharges';
		var returnData=__doAjaxRequest(url, 'post',requestData, false,'',obj);
		
		$('#fomDivId').html(returnData);
		$('#povertyLineId').val(isBPL);
		$('#searchConnection').attr('disabled',true);
		/*$('#confirmToProceedId').attr('disabled',true);*/
		
	} else {
		displayErrorsOnPage(errorList);
	}
}



function displayErrorsOnPage(errorList) {
	var errMsg = '<button type="button" class="close" onclick="closeOutErrBox()" aria-label="Close"><span aria-hidden="true">&times;</span></button>';

	errMsg += '<ul>';

	$.each(errorList, function(index) {
		errMsg += '<li>' + errorList[index] + '</li>';
	});

	errMsg += '</ul>';

	$('html,body').animate({ scrollTop: 0 }, 'slow');
	$('.error-div').html(errMsg);
	$(".error-div").show();
	
	
	
 	
	return false;
}


function saveChangeOfUsage(element) {
	var url = "ChangeOfUsage.html?noAmount";
	if ($("input:radio[name='offlineDTO.onlineOfflineCheck']").filter(":checked").val() == 'Y') {
		url = 'ChangeOfUsage.html?redirectToPay';
	} else if ($("input:radio[name='offlineDTO.onlineOfflineCheck']").filter(":checked").val() == 'N') {
		url = 'ChangeOfUsage.html?PrintReport';
	}
	return saveOrUpdateForm(element,"Your application for change Of Uses saved successfully!",url, 'saveform');
}