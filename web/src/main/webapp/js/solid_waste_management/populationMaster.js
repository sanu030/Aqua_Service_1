/********************Add Function************/
function addpopulationForm(formUrl, actionParam) {
	if (!actionParam) {
		actionParam = "add";
	}
	var divName = '.content-page';
	var ajaxResponse = doAjaxLoading(formUrl + '?' + actionParam, {}, 'html',
			divName);
	$(divName).removeClass('ajaxloader');
	$(divName).html(ajaxResponse);
	prepareTags();
	reOrderUnitTabIdSequence('.firstUnitRow');
}
/********************EditFunction************/
function getPopulationmasterData(popId) {
	var data = {
		"popId":popId
	};
	var divName = '.content-page';
	var ajaxResponse = doAjaxLoading('PopulationMaster.html?'+'editPopulationMaster',data, 'html',divName);
	$(divName).removeClass('ajaxloader');
	$(divName).html(ajaxResponse);
	prepareTags();
	reOrderUnitTabIdSequence('.firstUnitRow');
}

/********************ViewFunction************/
function getViewPopulationmasterData(popId) {
	var data = {
		"popId":popId
	};
	var divName = '.content-page';
	var ajaxResponse = doAjaxLoading('PopulationMaster.html?'+'viewPopulationMaster', data, 'html',divName);
	$(divName).removeClass('ajaxloader');
	$(divName).html(ajaxResponse);
	prepareTags();
}
/********************DeleteFunction************/
function deletePopulationmasterData(formUrl, actionParam,popId) {
	
if (actionParam == "deletePopulationMaster") {
		showConfirmBoxForDelete(popId, actionParam);
	}		
}
function showConfirmBoxForDelete(popId, actionParam) {
	var errMsgDiv = '.msg-dialog-box';
	var message = '';
	var cls = 'Proceed';
	message += '<h4 class=\"text-center text-danger padding-5\">'+ getLocalMessage("swm.cnfrmdelete") +'</h4>';
	message += '<div class=\'text-center padding-bottom-18\'>'
			+ '<input type=\'button\' value=\'' + cls
			+ '\'  id=\'btnNo\' class=\'btn btn-blue-2 \'    '
			+ ' onclick="proceedForDelete(' + popId + ')"/>' + '</div>';
	$(errMsgDiv).addClass('ok-msg').removeClass('warn-msg');
	$(errMsgDiv).html(message);
	$(errMsgDiv).show();
	$('#btnNo').focus();
	showModalBox(errMsgDiv);
	return false;
}
function proceedForDelete(popId) {
	$.fancybox.close();
	var requestData = 'popId=' + popId;
	var divName = '.content-page';
	var ajaxResponse = doAjaxLoading('PopulationMaster.html?'+ 'deletePopulationMaster', requestData, 'html');
	$('.content').removeClass('ajaxloader');		
	$(divName).html(ajaxResponse);
	prepareTags();
}
/********************SearchFunction************/
function searchPopulationMaster() {
	
		var data = {
				"yearCpdId":replaceZero($('#popYear').val()),
			};	
	var divName = '.content-page';
	var ajaxResponse = doAjaxLoading('PopulationMaster.html?searchPopulationMaster', data, 'html',divName);
	$('.content').removeClass('ajaxloader');		
	$(divName).html(ajaxResponse);
	prepareTags();

}
/********************ReplaceZero Function************/
function replaceZero(value){
	return value != 0 ? value : undefined;
}
/********************Save PopulationMaster With Validation************/
function savePopulationMasterForm(element){
	
	var errorList = [];
	var popYear=$("#popYear").val();
	if (popYear == "0" || popYear == null ) {
		errorList.push(getLocalMessage("population.validation.popYear"));
	}
	errorList = validateUnitDetailTable(errorList)
	if (errorList.length > 0) {
		displayErrorsPage(errorList);
	}else if (errorList.length == 0) {
		return saveOrUpdateForm(element,getLocalMessage('population.master.sucesss'), 'PopulationMaster.html', 'saveform');
    }
}
function validateForm(errorList) {
	
	var popEst=$("#popEst").val();
	if (popEst == "0" || popEst == ''|| popEst==null) {
		errorList.push(getLocalMessage("population.validation.popYearsize"));
	}
	var codDwzid1 = $("#codDwzid1").val();
	if (codDwzid1 == "0" || codDwzid1 == null) {
		errorList.push(getLocalMessage("population.validation.ward"));
	}
	
	var codDwzid2 = $("#codDwzid2").val();
	if (codDwzid2 == "0" || codDwzid2 == null) {
		errorList.push(getLocalMessage("population.validation.zone"));
	}
	return errorList;
}	
function displayErrorsPage(errorList) {
	if (errorList.length > 0) {
		var errMsg = '<ul>';
		$.each(errorList, function(index) {
			errMsg += '<li> <i class="fa fa-exclamation-circle"></i>&nbsp;'
					+ errorList[index] + '</li>';
		});
		errMsg += '</ul>';
		$('#errorId').html(errMsg);
		$('#errorDivId').show();
		$('html,body').animate({
			scrollTop : 0
		}, 'slow');
		return false;
	}
}

/********************BackButton Function************/
function backPopulationMasterForm() {
	$("#postMethodForm").prop('action', '');
	$("#postMethodForm").prop('action', 'PopulationMaster.html');
	$("#postMethodForm").submit();
}

function resetPopulation() {
	
	$("#postMethodForm").prop('action', '');
	$("#postMethodForm").prop('action', 'PopulationMaster.html');
	$("#postMethodForm").submit();
	$('.error-div').hide();
}


/********************DataTable  Function************/
$(document).ready(function(){
	var table = $('.pmId').DataTable({
		"oLanguage": { "sSearch": "" } ,
		"aLengthMenu": [ [5, 10, 15, -1], [5, 10, 15, "All"] ],
	    "iDisplayLength" : 5, 
	    "bInfo" : true,
	    "lengthChange": true,
	    "bPaginate": true,
	    "bFilter": true,
	    "ordering":  false,
	    "order": [[ 1, "desc" ]]
	    });
	
	$('input#popEst').keypress(function(e){ 
		var errorList = [];
		 if (this.selectionStart == 0 && (e.which == 48 || e.which == 46 )){
			 errorList.push(getLocalMessage("population.validation.popYearsize"));
		      return false;
		   }
	});
		
});	

function validatePopulationMaster(errorList) {
	
	var popYear=$("#popYear").val();
	if (popYear == "0" || popYear == null ) {
		errorList.push(getLocalMessage("population.validation.popYear"));
	}
	var codDwzid1 = $("#codDwzid1").val();
	if (codDwzid1 == "0" || codDwzid1 == null) {
		errorList.push(getLocalMessage("population.validation.ward"));
	}
	
	var codDwzid2 = $("#codDwzid2").val();
	if (codDwzid2 == "0" || codDwzid2 == null) {
		errorList.push(getLocalMessage("population.validation.zone"));
	}
	return errorList;
}

function uploadExcelFile() {
	
	var errorLis = [];
	var fileName = $("#excelFilePath").val().replace(/C:\\fakepath\\/i, '');
	if (fileName == null || fileName == "") {
		errorLis.push(getLocalMessage("excel.upload.vldn.error"));
		showErr(errorLis);
		return false;
	}
	$("#filePath").val(fileName);
	var requestData = $.param($('#wmsMaterialMaster').serializeArray())
	var divName = '.content-page';
	var ajaxResponse = doAjaxLoading('PopulationMaster.html?'
			+ "loadExcelData", requestData, 'html');
	$('.content').removeClass('ajaxloader');
	$(divName).html(ajaxResponse);
	prepareTags();
	if ($("#errorLengh").val() == 0) {
		$("#materialMasterAdd").Show();
		$("#errorTable").hide();
	} else {
		$("#materialMasterAdd").hide();
		$("#errorTable").show();
	}
}
function exportExcelData() {
	window.location.href = 'PopulationMaster.html?exportRateExcelData';
}
function ResetForm(resetBtn){
		
	resetForm(resetBtn);;
	var divName = '.content-page';
	var ajaxResponse = doAjaxLoading('PopulationMaster.html?AddPopulationMaster', {}, 'html',
			divName);
	$(divName).removeClass('ajaxloader');
	$(divName).html(ajaxResponse)
	$('.error-div').hide();
	prepareTags();
}


$(function() {

	/* To add new Row into table */
	$("#unitDetailTable").on('click', '.addCF', function() {
		
		var errorList = [];
		errorList = validateUnitDetailTable(errorList);
		if (errorList.length == 0) {
			var content = $("#unitDetailTable").find('tr:eq(1)').clone();
			$("#unitDetailTable").append(content);
			content.find("input:text").val('');
			content.find("select").val('0');
			content.find("input:hidden:eq(0)").val('0');
			$('.error-div').hide();
			reOrderUnitTabIdSequence('.firstUnitRow'); 
		} else {
			displayErrorsPage(errorList);
		}
	});
});
function reOrderUnitTabIdSequence(firstRow) {
	
	$(firstRow).each(
			function(i) {
				
				var utp = i;
				if (i > 0) {
					utp = i * 6;
				}
				// IDs
				$(this).find("input:text:eq(0)").attr("id", "sequence" + i);
				$(this).find("select:eq(0)").attr("id", "codDwzid" + utp);
				$(this).find("select:eq(1)").attr("id", "codDwzid" + (utp + 1));
				$(this).find("input:text:eq(1)").attr("id", "popEstId" + i);
				// names
				$(this).find("input:text:eq(0)").val(i+1);
				$(this).find("select:eq(0)").attr("name","populationslist[" + i+ "].codDwzid1");
				$(this).find("select:eq(1)").attr("name","populationslist[" + i+ "].codDwzid2");
				$(this).find("input:text:eq(1)").attr("name","populationslist[" + i+ "].popEst");
			});
}

function validateUnitDetailTable(errorList) {
	var rowCount = $('#unitDetailTable tr').length;
	$('.firstUnitRow')
			.each(
					function(i) {
						
						if (rowCount <= 2) {
							var codWard1 = $("#codDwzid" + i).val();
							var codWard2 = $("#codDwzid" + (i+1)).val();
							var popcount = $("#popEstId" + i).val();
							var level = 1;
						} else {
							var utp = i;
							utp = i * 6;
							var codWard1 = $("#codDwzid" + utp).val();
							var codWard2 = $("#codDwzid" + (utp + 1)).val();
							var popcount = $("#popEstId" + i).val();
							var level = i + 1;
						}
						if (codWard1 == '' || codWard1 == undefined || codWard1 == "0") {
							errorList.push(getLocalMessage("Zone Must be Selected") + " " + level);
						}
						if (codWard2 == '' || codWard2 == undefined || codWard2=="0") {
							errorList.push(getLocalMessage("population.validation.ward") + " " + level);
						}
						if (popcount == '' || popcount == undefined || popcount=="0") {
							errorList.push(getLocalMessage("Population Count  Must be Entered") + " " + level);
						}
					});
	return errorList;
}


function deleteEntry(obj, ids) {
	deleteTableRow('firstUnitRow', obj, ids);
	$('#firstUnitRow').DataTable().destroy();
	triggerTable();
}




























