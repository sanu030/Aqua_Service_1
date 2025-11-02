
$(document).ready(function() {

	prepareTags();
	$("#binderMappingId").dataTable({
		"oLanguage" : {
			"sSearch" : ""
		},
		"order" : [ [ 1, "desc" ] ],
		"aLengthMenu" : [ [ 5, 10, 15, -1 ], [ 5, 10, 15, "All" ] ],
		"iDisplayLength" : 5,
		"bInfo" : true,
		"lengthChange" : true,
	});

});

function getzoneWiseBinder() {
	var zoneId = $("#wateSupplyZone").val();
	var requestUrl = "BinderMapping.html?getZoneWiseBinder";
	var requestData = {
		"id" : zoneId
	};
	var ajaxResponse = __doAjaxRequest(requestUrl, 'post', requestData, false,
			'json');
	$('#binder').html('');
	$('#binder').append(
			$("<option></option>").attr("value", 0).attr("code", 0).text(
					"select"));
	$.each(ajaxResponse, function(index, value) {
		$('#binder').append(
				$("<option></option>").attr("value", value.lookUpId).attr(
						"code", value.lookUpId).text(value.lookUpId));
	});
	$('#binder').trigger('chosen:updated');

}

function addBinderMapping(element) {
	var URL = 'BinderMapping.html?addBinderMapping';
	var divName = '.content-page';
	var ajaxResponse = doAjaxLoading(URL, null, 'html', divName);
	$(divName).removeClass('ajaxloader');
	$(divName).html(ajaxResponse);

}

function resetBinderForm() {
	addBinderMapping();
}

function Proceed(element) {

	var errorList = [];
	errorList = validateForm(errorList);
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		return saveOrUpdateForm(element,
				getLocalMessage('Form submitted Successfully'),
				'BinderMapping.html', 'saveform');
	}
}

function validateForm(errorList) {

	var binder = $("#binder").val().trim();
	var wateSupplyZone = $("#wateSupplyZone").val().trim();

	if (wateSupplyZone == null || wateSupplyZone == "0" || wateSupplyZone == "") {
		errorList.push(getLocalMessage("Please Select Water-Supply Zone"));
	}
	if (binder == null || binder == "0" || binder == "") {
		errorList.push(getLocalMessage("Please Select Binder Number"));
	}

	if (msEmpId == null || msEmpId == "0" || msEmpId == "") {
		errorList.push(getLocalMessage("Please Select MS Employee"));
	}
	if (miEmpId == null || miEmpId == "0" || miEmpId == "") {
		errorList.push(getLocalMessage("Please Select MI Employee"));
	}
	return errorList;
}

function getBinderMappingList() {

	var zoneId = $("#wateSupplyZone").val();
	var binder = $("#binder").val().trim();
	var requestUrl = "BinderMapping.html?getBinderMappingByZoneAndBinder";
	var requestData = {
		"zoneId" : zoneId,
		"binder" : binder
	};
	var divName = '.content-page';
	var ajaxResponse = __doAjaxRequest(requestUrl, 'post', requestData, false,
			'json');
	var table = $('#binderMappingId').DataTable();
	table.rows().remove().draw();
	$(".warning-div").hide();

	var result = [];
	$.each(ajaxResponse, function(index) {
		var obj = ajaxResponse[index];
		let binderNumber = obj.binderNumber;
		let waterSupplyZone = obj.waterSupplyZone;
		let ward = obj.ward;
		let msEmployee = obj.msEmpName;
		let miEmployee = obj.miEmpName;
		let binderMappingId=obj.binderMappingId;
		result.push([ '<div align="center">' + binderNumber + '</div>',
				'<div align="center">' + waterSupplyZone + '</div>',
				'<div align="center">' + ward + '</div>',
				'<div align="center">' + msEmployee + '</div>',
				'<div align="center">' + miEmployee + '</div>',
				'<div align="center"><a title="Edit" class="btn btn-warning btn-sm" data-original-title="Edit" '+
				'onclick="editBinderMappings('+binderMappingId+');"><i class="fa fa-pencil"></i></a></div>' ]);
	});
	table.rows.add(result);
	table.draw();
}

function getEmpListByBinderNo() {
	var binder = $("#binder").val().trim();
	var requestUrl = "BinderMapping.html?getEmpListByBinderNumber";
	var requestData = {
		"binder" : binder
	};
	var ajaxResponse = __doAjaxRequest(requestUrl, 'post', requestData, false,
			'json');
	$('#msEmpId').html('');
	$('#msEmpId').append(
			$("<option></option>").attr("value", 0).attr("code", 0).text(
					"select"));
	$.each(ajaxResponse, function(index, value) {
		$('#msEmpId').append(
				$("<option></option>").attr("value", value.empId).attr("code",
						value.empId).text(value.empname));
	});
	$('#msEmpId').trigger('chosen:updated');

}


function editBinderMappings(binderId) {
	
	var URL = 'BinderMapping.html?editBinderMapping';
	var requestData = {
		'binderId' : binderId
	}

	var divName = '.content-page';
	var ajaxResponse = doAjaxLoading(URL, requestData, 'html', divName);
	$(divName).removeClass('ajaxloader');
	$(divName).html(ajaxResponse);
}
