$(document).ready(function() {
	setDefaultLogic();	
});

function setDefaultLogic(){
	var crStatus = $("#crStatus").val();
	var vFlag= $("#viewFlag").val();
	if (crStatus == 'C') {
		$('#restoreDetails').hide();
		$('#cutOffDetails').show();
		$('.buttonId').show();
		if(vFlag!='Y')
		$("#ccnNumber").prop("disabled", true);
	}else	if (crStatus == 'R') {
		$('#cutOffDetails').hide();
		$('#restoreDetails').show();
		$('.buttonId').show();
		if(vFlag!='Y')
		$("#ccnNumber").prop("disabled", true);
	}else{
		$('#restoreDetails').hide();
		$('#cutOffDetails').hide();
		$('.buttonId').hide();
	}
}

function getCutRestoreDetails(element) {

	var conNo = $("#ccnNumber").val();
	var URL = 'MeterCutRestoreDelete.html?getCutRestoreDetails';
	var requestData = {
		'conNo' : conNo
	}
	var divName = '.content-page';
	var ajaxResponse = doAjaxLoading(URL, requestData, 'html', divName);
	$(divName).html(ajaxResponse);
	$("#ccnNumber").val(conNo);
	var crStatus = $("#crStatus").val();
	if (crStatus == 'C') {
		$('#restoreDetails').hide();
		$('#cutOffDetails').show();
		$('.buttonId').show();
		$("#ccnNumber").prop("disabled", true);
	}
	if (crStatus == 'R') {
		$('#cutOffDetails').hide();
		$('#restoreDetails').show();
		$('.buttonId').show();
		$("#ccnNumber").prop("disabled", true);
	}

}

function Proceed(element) {
		return saveOrUpdateForm(element,
				getLocalMessage('Form submitted Successfully'),'MeterCutRestoreDelete.html', 'saveform');
}

function saveCutRestoreDeleteForm(element) {

	var decision = $("input:radio[name='workflowActionDto.decision']").filter(
			":checked").val();
	if (decision == "" || decision == null) {
		$("#errorDiv").html(
				getLocalMessage("construct.demolition.validation.decision"))
				.show();
		$("#validationerrordiv").hide();
		return false;
	}
	if ($('#comments').val() == "") {
		$("#errorDiv").html(
				getLocalMessage("construct.demolition.validation.remark"))
				.show();
		$("#validationerrordiv").hide();
		return false;
	}
	return saveOrUpdateForm(element,
			"Your application for Cut-Restore Delete saved successfully!",
			'AdminHome.html', 'saveDecision');
}

