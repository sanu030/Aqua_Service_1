$(document).ready(function() {
	$('#judgeMasterForm').validate({
		onkeyup : function(element) {
			this.element(element);
			console.log('onkeyup fired');
		},
		onfocusout : function(element) {
			this.element(element);
			console.log('onfocusout fired');
		}
	});

	$("#id_judgeMasterTbl").dataTable({
		"oLanguage" : {
			"sSearch" : ""
		},
		"aLengthMenu" : [ [ 5, 10, 15, -1 ], [ 5, 10, 15, "All" ] ],
		"iDisplayLength" : 5,
		"bInfo" : true,
		"lengthChange" : true
	});

});
function openAddJudgeMaster(formUrl, actionParam) {
	var divName = '.content-page';
	var ajaxResponse = doAjaxLoading(formUrl + '?' + actionParam, {}, 'html',
			divName);
	$(divName).removeClass('ajaxloader');
	$(divName).html(ajaxResponse);
	prepareTags();
}

function Proceed(element) {
	
	var errorList = [];
	errorList = validateJudgeEntryDetails();
	errorList = ValidateJudgeForm().concat(errorList);

	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);

	} else {
		return saveOrUpdateForm(element,
				getLocalMessage('lgl.saveJudgetMaster'), 'JudgeMaster.html',
				'saveform');
	}
}

function addEntryData(tableId) {
	var errorList = [];
	errorList = validateJudgeEntryDetails();
	if (errorList.length == 0) {
		$("#errorDiv").hide();
		addTableRow2(tableId);
	} else {
		displayErrorsOnPage(errorList);
	}
}

function modifyJudge(judge_id, formUrl, actionParam, mode) {
	var divName = '.content-page';
	var requestData = {
		"mode" : mode,
		"id" : judge_id
	};
	var ajaxResponse = doAjaxLoading(formUrl + '?' + actionParam, requestData,
			'html', divName);
	$(divName).removeClass('ajaxloader');
	$(divName).html(ajaxResponse);
	prepareTags();
};

function showConfirmBoxForDelete(judge_id) {
	var errMsgDiv = '.msg-dialog-box';
	var message = '';
	var cls = 'Proceed';
	message += '<h4 class=\"text-center text-blue-2 padding-12\">'
			+ getLocalMessage('lgl.delete') + '</h4>';
	message += '<div class=\'text-center padding-bottom-10\'>'
			+ '<input type=\'button\' value=\'' + cls
			+ '\'  id=\'btnNo\' class=\'btn btn-blue-2 \'    '
			+ ' onclick="proceedForDelete(' + court_id + ')"/>' + '</div>';
	$(errMsgDiv).addClass('ok-msg').removeClass('warn-msg');
	$(errMsgDiv).html(message);
	$(errMsgDiv).show();
	$('#btnNo').focus();
	showModalBox(errMsgDiv);
	return false;
}

function proceedForDelete(judge_id) {
	$.fancybox.close();
	var requestData = {
		"mode" : "D",
		"id" : court_id
	};
	var ajaxResponse = doAjaxLoading('JudgeMaster.html?DeleteJudgeMaster',
			requestData, 'html');
	if (ajaxResponse == 'false') {
		showErrormsgboxTitle(getLocalMessage('ERRPR OCCURED'))
	}
}

function deleteEntry(tableId, obj, ids) {
	deleteTableRow2(tableId, obj, ids);
}

function ValidateJudgeForm() {
	var errorList = [];
	var judgeFName = $("#judgeFName").val();
	var judgeLName = $("#judgeLName").val();
	var judgeGender = $("#judgeGender").val();
	var judgeDob = $("#judgeDob").val();
	var judgeContactNo = $("#judgeContactNo").val();
	var judgeAddress = $("#judgeAddress").val();

	if (judgeFName == "" || judgeFName == null)
		errorList.push(getLocalMessage("lgl.validation.judgeFName"));
	if (judgeLName == "" || judgeLName == null)
		errorList.push(getLocalMessage("lgl.validation.judgeLName"));
	if (judgeGender == "0" || judgeGender == null)
		errorList.push(getLocalMessage("lgl.validation.judgeGender"));
	if (judgeDob == "" || judgeDob == null)
		errorList.push(getLocalMessage("lgl.validation.judgeDob"));
	if (judgeContactNo == "" || judgeContactNo == null)
		errorList.push(getLocalMessage("lgl.validation.judgeContactNo"));
	if (judgeAddress == "" || judgeAddress == null)
		errorList.push(getLocalMessage("lgl.validation.judgeAddress"));

	return errorList;
}

function validateJudgeEntryDetails() {
	var errorList = [];
	var j = 0;
	if ($.fn.DataTable.isDataTable('#judgemasterTbl')) {
		$('#judgemasterTbl').DataTable().destroy();
	}
	$("#judgemasterTbl tbody tr")
			.each(
					function(i) {
						var crtType = $("#crtType" + i).val();
						var crtName = $("#crtName" + i).val();
						var crtAddress = $("#crtAddress" + i).val();
						var fromPeriod = $("#fromPeriod" + i).val();
						var toPeriod = $("#toPeriod" + i).val();
						var judgeStatus = $("#judgeStatus" + i).val();
						var rowCount = i + 1;

						if (crtType == "" || crtType == null) {
							errorList.push(
									 getLocalMessage("lgl.validation.crtType")
									+ rowCount);
						}

						if (crtName == "" || crtName == null) {
							errorList.push(
									getLocalMessage("lgl.validation.crtName")
									+ rowCount);
						}
						if (crtAddress == "" || crtAddress == null) {
							errorList
									.push( getLocalMessage("lgl.validation.crtAddress")
											+ rowCount);
						}
						if (fromPeriod == "" || fromPeriod == null) {
							errorList
									.push( getLocalMessage("lgl.validation.fromPeriod")
											+ rowCount);
						}
						if (toPeriod == "" || toPeriod == null) {
							errorList
									.push( getLocalMessage("lgl.validation.toPeriod")
											+ rowCount);
						}
						if (judgeStatus == "" || judgeStatus == null) {
							errorList
									.push( getLocalMessage("lgl.validation.judgeStatus")
											+ rowCount);
						}

					});
	return errorList;
}

function showCourtAddress(element) {
	var crtId = $(element).val();
	var crtElementId = $(element).attr('id');
	var index = crtElementId.charAt(crtElementId.length - 1);
	var crtAddress = "";
	if(crtId == null || crtId == ""){
		$("#crtAddress" + index).val(crtAddress);
		return;
	}
	var requestUrl = "CourtMaster.html?getCourtById";
	var requestData = {
		"id" : crtId
	};
	var ajaxResponse = __doAjaxRequest(requestUrl, 'post', requestData, false,
			'json');
	if (ajaxResponse != null && (typeof ajaxResponse === 'string')) {
		crtAddress = ajaxResponse;
	}
	$("#crtAddress" + index).val(crtAddress);

}

function fnValidatePAN(Obj) {
	$('.error-div').hide();
	var errorList = [];
	var info = '<li><i class="fa fa-exclamation-circle"></i> &nbsp;';
	if (Obj == null)
		Obj = $('#pannumber').val();
	if (Obj.value != "") {
		ObjVal = Obj.value;
		var panPat = /^([a-zA-Z]{5})(\d{4})([a-zA-Z]{1})$/;
		var code = /([C,P,H,F,A,T,B,L,J,G])/;
		var code_chk = ObjVal.substring(3, 4);
		if (ObjVal.search(panPat) == -1) {
			errorList.push(info + 'Invaild PAN Number');
			$('#pannumber').val("");
		} else if (code.test(code_chk) == false) {
			errorList.push(info + 'Invaild PAN Number');
			$('#pannumber').val("");
		}
	}
	if (errorList.length > 0) {
		displayErrorsOnPage(errorList);
	}
};

//Add specific table-Row
function addTableRow2(tableId) {
	var id = "#" + tableId;
	
	// remove datatable specific properties
	if ($.fn.DataTable.isDataTable('' + id + '')) {
		$('' + id + '').DataTable().destroy();
	}
	$(".fromDateClass").datepicker("destroy");
	$(".toDateClass").datepicker("destroy");
	
	var content = $(id + ' tr').last().clone();
	content.find("input:text").val('').prop( "disabled", false );
	content.find("input:hidden").val('');
	content.find("textarea").val('');
	content.find("select").val('').prop( "disabled", false );
	content.find("input:checkbox").removeAttr('checked').prop( "disabled", false );
	content.appendTo('tbody');
	reOrderTableIdSequence(id);
	
	
	$( "input[id^='sequence']" ).prop( "disabled", true );

	$(".fromDateClass").datepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		changeYear : true,
		onSelect : function(selected) {
			$(".toDateClass").datepicker("option", "minDate", selected)
		}
	});
	$(".toDateClass").datepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		changeYear : true,
		onSelect : function(selected) {
			$(".fromDateClass").datepicker("option", "maxDate", selected)
		}
	});
	// adding datatable specific properties
	dataTableProperty(id);
}

// remove specific table-Row
function deleteTableRow2(tableId, rowObj, deletedId) {
	
	var id = "#" + tableId;
	var error = [];
	// remove datatable specific properties
	if ($.fn.DataTable.isDataTable(id)) {
		$(id).DataTable().destroy();
		$(".fromDateClass").datepicker("destroy");
		$(".toDateClass").datepicker("destroy");
	}
	var rowCount = $("" + id + " tbody tr").length;

	// if rowCount is 1, it means only one row present
	if (rowCount != 1) {
		var deletedSorId = $(rowObj).closest('tr').find(
				'input[type=hidden]:first').attr('value');
		$(rowObj).closest('tr').remove();

		if (deletedSorId != '') {
			var prevValue = $('#' + deletedId).val();
			if (prevValue != '')
				$('#' + deletedId).val(prevValue + "," + deletedSorId);
			else
				$('#' + deletedId).val(deletedSorId);
		}
		reOrderTableIdSequence(id);
		$(".fromDateClass").datepicker({
			dateFormat : 'dd/mm/yy',
			changeMonth : true,
			changeYear : true,
			onSelect : function(selected) {
				$(".toDateClass").datepicker("option", "minDate", selected)
			}
		});

		$(".toDateClass").datepicker({
			dateFormat : 'dd/mm/yy',
			changeMonth : true,
			changeYear : true,
			onSelect : function(selected) {
				$(".fromDateClass").datepicker("option", "maxDate", selected)
			}
		});
		// adding datatable specific properties
		dataTableProperty(id);
	}
}