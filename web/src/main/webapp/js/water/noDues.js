$(document).ready(function() {
	$(".datepicker").datepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		changeYear : true,
		maxDate : '-0d'
	});
	
	$('.collapse').collapse('show');

	var escEwc = $("input[name='escOrEwc']:checked").val();
	if (escEwc === 'ESC') {
		$(".ESCForm").show();
		$(".ESCEWCForm").hide();
	} else {
		$(".ESCEWCForm").show();
		$(".ESCForm").hide();
	}

	var chkConsumer = $('#isConsumer').is(':checked');
	if (chkConsumer) {
		$("#csAddressLine1").val($("#areaName").val());
		$("#csAddressLine2").val($("#villTownCity").val());
		$("#csAddressLine3").val($("#roadName").val());
		$("#csAddressLine4").val($("#blockName").val());
		$("#csPinCode").val($("#pinCode").val());
	}
	$("#isConsumer").click(function() {
		var chkConsumer = $('#isConsumer').is(':checked');
		if (chkConsumer) {
			$("#csAddressLine1").val($("#areaName").val());
			$("#csAddressLine2").val($("#villTownCity").val());
			$("#csAddressLine3").val($("#roadName").val());
			$("#csAddressLine4").val($("#blockName").val());
			$("#csPinCode").val($("#pinCode").val());
		} else {
			$("#csAddressLine1").val('');
			$("#csAddressLine2").val('');
			$("#csAddressLine3").val('');
			$("#csAddressLine4").val('');
			$("#csPinCode").val('');
		}

	});

	$(".escewcDiv").click(function() {
		var radioValueSel = $("input[name='escOrEwc']:checked").val();
		if (radioValueSel === 'ESC') {
			$(".ESCForm").show();
			$(".ESCEWCForm").hide();
		} else {
			$(".ESCEWCForm").show();
			$(".ESCForm").hide();
		}
	});

});

function validateInput(errorList) {

	var csAddressLine1 = $("#csAddressLine1").val();
	var csPinCode = $("#csPinCode").val();
	var escOrEwc = $("input[name='escOrEwc']:checked").val();

	var propertyNumber = $("#propertyNumber").val();
	var dwzid1 = $("#dwzid1").val();
	var areaName = $("#areaName").val();

	if (areaName == null || areaName == "0" || areaName == "") {
		errorList.push("Please Enter Address Line 1");
	}
	if (dwzid1 == null || dwzid1 == "0" || dwzid1 == "") {
		errorList.push("Please Select Ward");
	}
	if (propertyNumber == null || propertyNumber == "0" || propertyNumber == "") {
		errorList.push("Please Enter SAC Number");
	}
	if (csAddressLine1 == null || csAddressLine1 == "0" || csAddressLine1 == "") {
		errorList.push("Please Enter Adderess Line 1 of Site Address");
	}
	if (csPinCode == null || csPinCode == "0" || csPinCode == "") {
		errorList.push("Please Enter Pincode of Site Address");
	}
	if (escOrEwc == null || escOrEwc == undefined || escOrEwc == "") {
		errorList.push("Please Select Radio Button of Application For Recovery Of Extra Water / Extra Sewrage Charges");
	}

	return errorList;

}

function getChecklist(element) {
	var errorList = [];
	errorList = validateInput(errorList);
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		var formName = findClosestElementId(element, 'form');
		var theForm = '#' + formName;
		var requestData = {};
		requestData = __serializeForm(theForm);
		var divName = '.content-page';
		var ajaxResponse = doAjaxLoading('NoDuesApplicationForm.html?getCheckList', requestData, 'html', divName);
		$(divName).removeClass('ajaxloader');
		$(divName).html(ajaxResponse);
		prepareTags();
		if (returnData) {
			var divName = '#validationDiv';
			$(divName).removeClass('ajaxloader');
			$(divName).html(returnData);
			$(divName).show();
			var free = $('#free').val();
		}
	}
	$.fancybox.close();	
}

function addTableRow1(tableId, isDataTable) {

	var id = "#" + tableId;
	// remove datatable specific properties
	if ((isDataTable == undefined || isDataTable) && $.fn.DataTable.isDataTable('' + id + '')) {
		$('' + id + '').DataTable().destroy();
	}
	$(".datepicker").datepicker("destroy");
	var content = $('' + id + ' tr').last().clone();
	$('' + id + ' tr').last().after(content);

	content.find("input:text").val('');
	content.find("input:hidden").val('');
	content.find("textarea").val('');
	content.find("select").val('0');
	content.find("input:checkbox").removeAttr('checked');
	reOrderTableIdSequence1(id);
	$('.datepicker').datepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		changeYear : true
	});
	if (isDataTable == undefined || isDataTable) {
		// adding datatable specific properties
		dataTableProperty(id);
	}
	
	jQuery('.hasDecimal').keyup(function () { 
	    this.value = this.value.replace(/[^0-9\.]/g,'');
	});
}

function deleteEntry(tableId, obj, ids) {
	if (ids != "1") {
		deleteTableRow1(tableId, obj, ids, false);
	}
}

// remove specific table-Row
function deleteTableRow1(tableId, rowObj, deletedId, isDataTable) {

	var id = "#" + tableId;
	var error = [];
	// remove datatable specific properties
	if ((isDataTable == undefined || isDataTable) && $.fn.DataTable.isDataTable(id)) {
		$(id).DataTable().destroy();
		$(".datepicker").datepicker("destroy");
	}
	var rowCount = $("" + id + " tbody tr").length;

	// if rowCount is 1, it means only one row present
	if (rowCount != 1) {
		var deletedSorId = $(rowObj).closest('tr').find('input[type=hidden]:first').attr('value');
		$(rowObj).closest('tr').remove();

		if (deletedSorId != '') {
			var prevValue = $('#' + deletedId).val();
			if (prevValue != '')
				$('#' + deletedId).val(prevValue + "," + deletedSorId);
			else
				$('#' + deletedId).val(deletedSorId);
		}
		reOrderTableIdSequence(id);
		$('.datepicker').datepicker({
			dateFormat : 'dd/mm/yy',
			changeMonth : true,
			changeYear : true
		});
		if (isDataTable == undefined || isDataTable) {
			// adding datatable specific properties
			dataTableProperty(id);
		}
	}
}

// reordering all the table Elements
function reOrderTableIdSequence1(tableId) {
	var noOfTds;
	var type = [];
	var name = [];
	var id = [];
	var text;
	var hidden;
	var select;
	var checkbox;
	var textarea;

	// Extracting all the inputs present in first Row
	var allInputs = $("" + tableId + " tbody tr:first").find(":input");
	noOfTds = allInputs.length;
	for (var td = 0, l = noOfTds; td < l; td++) {
		type[td] = allInputs[td].type;
		name[td] = allInputs[td].name;
		id[td] = allInputs[td].id;
	}

	// reorder the Table-Elements
	$("" + tableId + " tbody tr").each(function(i) {
		text = 0;
		hidden = 0;
		select = 0;
		checkbox = 0;
		textarea = 0;

		for (var flowTd = 0; flowTd <= noOfTds; flowTd++) {
			if (type[flowTd] == 'text') {

				$(this).find("input:text:eq(" + text + ")").attr("id", id[flowTd].replace(/[^a-zA-Z]/g, i)).attr("name", name[flowTd].replace(/[^a-zA-Z\[\]\.\$]/g, i));

				if (text == 0) {
					var num = "#" + id[flowTd].replace(/[^a-zA-Z]/g, '');
					$("" + num + "" + i).val(i + 1);
				}
				text++;
			}
			if (type[flowTd] == 'hidden') {
				$(this).find("input:hidden:eq(" + hidden + ")").attr("id", id[flowTd].replace(/[^a-zA-Z]/g, i)).attr("name", name[flowTd].replace(/[^a-zA-Z\[\]\.\_\$]/g, i));
				hidden++;

			}

			if (type[flowTd] == 'select-one') {
				$(this).find("select:eq(" + select + ")").attr("id", id[flowTd].replace(/[^a-zA-Z]/g, i)).attr("name", name[flowTd].replace(/[^a-zA-Z\[\]\.\_\$]/g, i));
				select++;

			}

			if (type[flowTd] == 'textarea') {
				$(this).find("textarea:eq(" + textarea + ")").attr("id", id[flowTd].replace(/[^a-zA-Z]/g, i)).attr("name", name[flowTd].replace(/[^a-zA-Z\[\]\.\_\$]/g, i));
				textarea++;

			}
		}
	});

}

function saveOrUpdate(element) {
	return saveOrUpdateForm(element, "Your application for No Dues Certificate saved successfully!", 'AdminHome.html', 'saveNoDuesform');

}

function showConfirmBoxToProceed(element) {
	var errMsgDiv = '.child-popup-dialog';
	var message = '';
	var no = getLocalMessage('eip.commons.no');	
	var yes = getLocalMessage('eip.commons.yes');

	message += '<h5 class=\'text-center text-blue-2 padding-5\'>' + "Are you sure you want to go ahead without changing anything?" + '</h5>';

	message += '<div class=\'text-center\'><input type=\'button\' class= "btn btn-success" value=\''
			+ yes + '\'  id=\'btnNo\' onclick="getChecklist(this)"/> &nbsp'
			+'<input type=\'button\' class= "btn btn-danger" value=\''+no+'\'  id=\'no\' '+ 
			' onclick="closeBox()"/></div>';
	$(errMsgDiv).addClass('ok-msg').removeClass('warn-msg');
	$(errMsgDiv).html(message);
	$(errMsgDiv).show();
	$('#btnNo').focus();
	showModalBoxWithoutClose(errMsgDiv);
}

function closeBox() {
	$.fancybox.close();	
}
