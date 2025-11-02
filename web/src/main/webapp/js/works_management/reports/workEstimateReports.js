/*
 * Vishwajeet.Kumar 
 * 01/02/2018
 */

$(document).ready(function() {	
	$('.fancybox').fancybox();

	var grandTotal = 0;
	$('#calculation tr').each(function(i) {		
		var totalAmount = $("#amount" + i).text();
		if (totalAmount != 0) {
			grandTotal += isNaN(Number(totalAmount)) ? 0 : Number(totalAmount);
		}
	});
	
	$("#totalEstimate").text(grandTotal.toFixed(2));

});

function getWorkName(obj) {	
	var requestData = {
		"orgId" : $('#orgId').val(),
		"projId" : $(obj).val()
	};
	$('#workId').html('');
	$('#workId').append(
			$("<option></option>").attr("value", "0").text(
					getLocalMessage('selectdropdown')));

	var ajaxResponse = doAjaxLoading('WorkEstimateReport.html?worksName',
			requestData, 'html');
	var prePopulate = JSON.parse(ajaxResponse);

	$.each(prePopulate, function(index, value) {
		$('#workId').append(
				$("<option></option>").attr("value", value.workId).text(
						(value.workName)));
	});
	$('#workId').trigger("chosen:updated");
}

function viewWorkReport(element) {	
	var errorList = [];

	var projId = $("#projId").val();
	var workId = $("#workId").val();

	var reportType = $("#reportType").find("option:selected").attr('code');

	if (projId == "") {
		errorList.push(getLocalMessage("work.Def.valid.select.projName"));
	}

	if (workId == "" || workId == "0") {
		errorList.push(getLocalMessage("work.estimate.select.work.name"))
	}

	if (reportType == "") {
		errorList.push(getLocalMessage("please.select.report.type"))
	}

	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		var divName = '.content-page';
		$("#errorDiv").hide();
		var requestData = '&projId=' + projId + '&workId=' + workId
				+ '&reportType=' + reportType;

		var ajaxResponse = doAjaxLoading(
				'WorkEstimateReport.html?getWorkEstimateAbstractSheet',
				requestData, 'html');

		$(divName).removeClass('ajaxloader');
		$(divName).html(ajaxResponse);
		prepareTags();
	}
}

function printdiv(printpage) {
	var headstr = "<html><head><title></title></head><body>";
	var footstr = "</body>";
	var newstr = document.all.item(printpage).innerHTML;
	var oldstr = document.body.innerHTML;
	document.body.innerHTML = headstr + newstr + footstr;
	window.print();
	document.body.innerHTML = oldstr;
	return false;
}

function backReportToApprovalForm() {
	
	var divName = '.content-page';
	var url = "WorkEstimateApproval.html?showApprovalCurrentForm";
	var requestData = {};
	var ajaxResponse = __doAjaxRequest(url, 'POST', requestData, false, 'html');
	$(divName).removeClass('ajaxloader');
	$(divName).html(ajaxResponse);
	prepareTags();
}

function closePrefixErrBox() {
	$('.warning-div').addClass('hide');
}

function resetReport(){
	$("#postMethodForm").prop('action', '');
	$("#postMethodForm").prop('action', 'WorkEstimateReport.html');
	$("#postMethodForm").submit();
}

function backReportForm(){
	$("#postMethodForm").prop('action', '');
	$("#postMethodForm").prop('action', 'WorkEstimateReport.html');
	$("#postMethodForm").submit();
}

