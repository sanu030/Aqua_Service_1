$(document).ready(function() {
	$("#txtFromDate").datepicker({
		dateFormat : 'dd/mm/yy',
		numberOfMonths : 1,
		onSelect : function(selected) {
			$("#txtToDate").datepicker("option", "minDate", selected)
		}
	});
	$("#txtFromDate").keyup(function(e) {
		if (e.keyCode != 8) {
			if ($(this).val().length == 2) {
				$(this).val($(this).val() + "/");
			} else if ($(this).val().length == 5) {
				$(this).val($(this).val() + "/");
			}
		}
	});

	$("#txtToDate").datepicker({
		dateFormat : 'dd/mm/yy',
		numberOfMonths : 1,
		onSelect : function(selected) {
			$("#txtFromDate").datepicker("option", "maxDate", selected)
		}
	});
	$("#txtToDate").keyup(function(e) {
		if (e.keyCode != 8) {
			if ($(this).val().length == 2) {
				$(this).val($(this).val() + "/");
			} else if ($(this).val().length == 5) {
				$(this).val($(this).val() + "/");
			}
		}
	});

	$("#txtFromDate1").datepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		changeYear : true,
		maxDate: new Date()
	});

	$("#txtFromDate1").keyup(function(e) {
		if (e.keyCode != 8) {
			if ($(this).val().length == 2) {
				$(this).val($(this).val() + "/");
			} else if ($(this).val().length == 5) {
				$(this).val($(this).val() + "/");
			}
		}
	});

	$("#txtToDate1").datepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		changeYear : true
	});
	$("#txtToDate1").keyup(function(e) {
		if (e.keyCode != 8) {
			if ($(this).val().length == 2) {
				$(this).val($(this).val() + "/");
			} else if ($(this).val().length == 5) {
				$(this).val($(this).val() + "/");
			}
		}
	});
	$('#informationTabForm').validate({
		onkeyup : function(element) {
			this.element(element);
			console.log('onkeyup fired');
		},
		onfocusout : function(element) {
			this.element(element);
			console.log('onfocusout fired');
		}
	});
	$("#acquisitionMethod").change(function(e) {
		
		if ($('#acquisitionMethod option:selected').attr('code') == "LE") {
			
			$('.nav li#leasing-comp').find('a').attr("data-toggle", "tab");
			
			$('.nav li#leasing-comp').removeClass('disabled');
			
		} else {
			$('.nav li#leasing-comp').find('a').removeAttr("data-toggle");
			$('.nav li#leasing-comp').addClass('disabled');
		}

	});

	$("#assetGroup").change(function(e) {
		if ($('#assetGroup option:selected').attr('code') == "L") {
			$('.nav li#linear-tab').find('a').attr("data-toggle", "tab");
			$('.nav li#linear-tab').removeClass('disabled');
		} else {
			$('.nav li#linear-tab').find('a').removeAttr("data-toggle");
			$('.nav li#linear-tab').addClass('disabled');
		}
	});

	$('.decimal').on('input', function() {
		this.value = this.value.replace(/[^\d.]/g, '') // numbers and decimals
		// only
		.replace(/(\..*)\./g, '$1') // decimal can't exist more than once
		.replace(/(\.[\d]{2})./g, '$1'); // max 2 digits after decimal
	});
	var statusType = $("#assetStatus option:selected").attr("value");
	 $("#assetStatusId").val(statusType);
	
	
});

function manageDependentTabs() {
	if ($('#acquisitionMethod option:selected').attr('code') == "LE") {
		// 
		// $('.nav li#leasing-comp').find('a').attr("data-toggle", "tab");
		// 
		$('.nav li#leasing-comp').removeClass('disabled');
		// 
	} else {
		// $('.nav li#leasing-comp').find('a').removeAttr("data-toggle");
		$('.nav li#leasing-comp').addClass('disabled');
	}

	if ($('#assetGroup option:selected').attr('code') == "L") {
		// $('.nav li#linear-tab').find('a').attr("data-toggle", "tab");
		$('.nav li#linear-tab').removeClass('disabled');
	} else {
		// $('.nav li#linear-tab').find('a').removeAttr("data-toggle");
		$('.nav li#linear-tab').addClass('disabled');
	}
}

function saveAssetInformation(element) {
	
	
	
	var errorList = []
	errorList = validateInformationDetails(errorList);
	if (errorList.length > 0) {
		$("#errorDiv").show();
		showErrAstInfo(errorList);

	} else {
		$("#errorDiv").hide();
		
		var divName = '#astInfo';
		var targetDivName = '#astClass';
		var mode = $("#modeType").val();
		var elementData = null;

		var formName = findClosestElementId(element, 'form');
		var theForm = '#' + formName;
		var requestData = __serializeForm(theForm);

		if (mode == 'E') {
			elementData = element;
		} else {
			elementData = 'html';
		}

		var response = __doAjaxRequest(
				'AssetRegistration.html?saveAstInfoPage', 'POST', requestData,
				false, '', elementData);
		//document.getElementById(divName).style.display = "none";
		//$(divName).css("display", "none");
		window.scrollTo(0, 0);
		if (mode == 'E') {
			editModeProcess(response);
			prepareDateTag();
		} else {
			$(divName).removeClass('ajaxloader');
			var tempDiv = $('<div id="tempDiv">' + response + '</div>');
			var errorsPresent = tempDiv.find('#validationerror_errorslist');
			
			if (!errorsPresent || errorsPresent == undefined
					|| errorsPresent.length == 0) {
				$(targetDivName).html(response);
				var disabledTab = $('#assetParentTab').find('.disabled');
				console.log("removing diabled" + disabledTab);
				if (disabledTab) {
					$(disabledTab).removeClass('disabled');
					manageDependentTabs();
					console.log("removed disabled");
				}
				//$('#assetParentTab a[href="#astClass"]').data('loaded', true);
				$('#assetParentTab a[href="#astClass"]').tab('show');
				
				var errorPreviousTab = $(divName).find('#validationerrordiv');
				if (errorPreviousTab.length > 0) {
					var divError = $(divName).find('#validationerrordiv');
					$(divError).addClass('hide');
				}
			} else {
				$(divName).html(response);
				prepareDateTag();
			}
		}
	}
}
function showErrAstInfo(errorList) {

	var errMsg = '<button type="button" class="close" aria-label="Close" src="css/images/close.png" onclick="closeErrBoxAstInfo()"><span aria-hidden="true">&times;</span></button><ul>';
	$.each(errorList, function(index) {
		errMsg += '<li><i class="fa fa-exclamation-circle"></i>&nbsp;'
				+ errorList[index] + '</li>';
	});
	errMsg += '</ul>';
	$(".warning-div").html(errMsg);
	$(".warning-div").removeClass('hide')
	$('html,body').animate({
		scrollTop : 0
	}, 'slow');
	errorList = [];
}

function closeErrBoxAstInfo() {
	$('.warning-div').addClass('hide');
}

function backFormAstInfo() {
	
	var saveMode =  $('#saveMode').val();
	if (saveMode == 'C'){
		var searchURL= "AssetSearch.html";
		var response = __doAjaxRequest(searchURL + '?searchAsset', 'POST', {},
				false, 'html');
		var dialogId = $('#viewAssetPage').parent().attr('id');
		$('#'+dialogId).html(response);
	}else{
	$("#postMethodForm").prop('action', '');
	$("#postMethodForm").prop('action', 'AssetSearch.html');
	$("#postMethodForm").submit();
}
}

function backToDashBoard() {
	
	$("#postMethodForm").prop('action', '');
	$("#postMethodForm").prop('action', 'AdminHome.html');
	$("#postMethodForm").submit();
}

function validateInformationDetails(errorList) {

	var assetName = $("#assetName").val();
	var serialNo = $("#serialNo").val();
	var statusType = $("#assetStatus option:selected").attr("value");
	var purpose = $("#purpose").val();
	var assetDetails = $("#details").val();
	var assetClass = $("#assetClass2").val();
	var assetClassification = $("#assetClass1").val();
	var txtFromDate = $("#txtFromDate").val();
	var txtToDate = $("#txtToDate").val();
	var txtFromDate1 = $("#txtFromDate1").val();
	var txtToDate1 = $("#txtToDate1").val();
	var modeType = $("#modeType").val();
	//var assetType = $("#assetType").val();
	//var assetGroup = $("#assetGroup").val();
	var acquisitionMethod = $("#acquisitionMethod").val();
	var rfiId = $("#rfiId").val();
	/*errorList = validateDuplicateName();*/
	if(rfiId!=undefined && rfiId!=null && rfiId!='')
		{
	    errorList =duplicateCheckRfIdNo();
		}
	if (serialNo != "0" && serialNo != undefined && serialNo != '')
		{
	errorList = validateDuplicateSerialNo();
		}

	if (assetName == "0" || assetName == undefined || assetName == '') {
		errorList.push(getLocalMessage('asset.vldnn.assetname'));
	}

	if (purpose == "0" || purpose == undefined || purpose == '') {
		errorList.push(getLocalMessage("asset.vldnn.purpose"));
	}

	/*if (serialNo == "0" || serialNo == undefined || serialNo == '') {
		errorList.push(getLocalMessage("asset.vldnn.assetSerailNo"));
	}*/

	if (statusType == "0" || statusType == undefined || statusType == '') {
		errorList.push(getLocalMessage("asset.vldnn.statusType"));
	}

	/*if (assetType == "0" || assetType == undefined || assetType == '') {
		errorList.push(getLocalMessage("asset.vldnn.assetType"));
	}
*/
	if (assetDetails == "0" || assetDetails == undefined || assetDetails == '') {
		errorList.push(getLocalMessage("asset.vldnn.assetDetails"));
	}

	/*if (assetGroup == "0" || assetGroup == undefined || assetGroup == '') {
		errorList.push(getLocalMessage("asset.vldnn.assetGroup"));
	}*/

	if (acquisitionMethod == "0" || acquisitionMethod == undefined || acquisitionMethod == '') {
		errorList.push(getLocalMessage("asset.vldnn.assetAcquisitionMethod"));
	}

	if (assetClass == "0" || assetClass == undefined || assetClass == '') {
		errorList.push(getLocalMessage("asset.vldnn.assetClass"));
	}

	if (assetClassification == "0" || assetClassification == undefined
			|| assetClassification == '') {
		errorList.push(getLocalMessage("asset.vldnn.assetClassification"));
	}
	if (txtFromDate != "0" || txtFromDate != undefined || txtFromDate != '') {
		errorList = validatedate(errorList, 'txtFromDate');

	}
	if (txtToDate != "0" || txtToDate != undefined || txtToDate != '') {
		errorList = validatedate(errorList, 'txtToDate');

	}
	if (txtFromDate1 != "0" || txtFromDate1 != undefined || txtFromDate1 != '') {
		errorList = validatedate(errorList, 'txtFromDate1');

	}
	if (txtToDate1 != "0" || txtToDate1 != undefined || txtToDate1 != '') {
		errorList = validatedate(errorList, 'txtToDate1');

	}
	return errorList;
}
/*// it will provide duplicate validation if it is present
function validateDuplicateName() {
	
	var errorList = [];
	var assetName = $("#assetName").val().trim();
	var requestData = {};
	requestData = {
		assetName : assetName
	};

	var actionParam = "validateDuplicateName";
	var url = "AssetRegistration.html" + '?' + actionParam;
	var obj = "";
	var response = __doAjaxRequestForSave(url, 'post', requestData, false, '',
			obj);
	var duplicate = response["errMsg"];
	if (duplicate != '') {
		errorList.push(duplicate);
	}
	return errorList;
}*/

function validateDuplicateSerialNo() {
	
	var errorList = [];
	var mode = $("#modeType").val();
	var assetId = $("#assetId").val();
	var serialNo = $("#serialNo").val().trim();
	var requestData = {};
	if(mode=='C')
		{
	if(assetId!=undefined && assetId!='')
		{
	requestData = {
		serialNo : serialNo,
		assetId:assetId
	};
	}
	else{
		requestData = {
				serialNo : serialNo,
			};	
	}
	var actionParam = "validateDuplicateSerialNo";
	var url = "AssetRegistration.html" + '?' + actionParam;
	var obj = "";
	var response = __doAjaxRequestForSave(url, 'post', requestData, false, '',
			obj);
	var duplicate = response["errMsg"];
	if (duplicate != '') {
		errorList.push(duplicate);
	}
		}
	return errorList;
}

// it is onblur event when the user wants to put duplicate it will give warning
/*function validateDuplicateAssetName(obj) {
	
	var errorList = [];
	errorList = validateDuplicateName()
	if (errorList.length > 0) {
		$("#errorDiv").show();
		showErrAstInfo(errorList);
	}
}*/

function validateDuplicateSerialNumber(obj) {
	
	var errorList = [];
	var serialNo = $("#serialNo").val().trim();
	if(serialNo != "0" && serialNo != undefined && serialNo != '')
		{
	errorList = validateDuplicateSerialNo()
		}
	if (errorList.length > 0) {
		$("#errorDiv").show();
		showErrAstInfo(errorList);
	}
}

function resetInfo() {
	
	$('#astInfo').find('input[type=text]').val('');
	$('#assetEmpId').find('option').removeAttr('selected').end().trigger('chosen:updated');
}


//this is for checking the duplicate of  the rf id 
function duplicateCheckRfId(obj) {
	
	var errorList = [];
	errorList = duplicateCheckRfIdNo()
	if (errorList.length > 0) {
		$("#errorDiv").show();
		showErrAstInfo(errorList);
	}
}

function duplicateCheckRfIdNo() {
	
	var errorList = [];
	var rfiId = $("#rfiId").val().trim();
	if(rfiId!=null && rfiId!=0 && rfiId!=undefined )
	{
	var requestData = {};
	requestData = {
			rfiId : rfiId
	};
	var actionParam = "duplicateCheckRfIdNo";
	var url = "AssetRegistration.html" + '?' + actionParam;
	var obj = "";
	var response = __doAjaxRequestForSave(url, 'post', requestData, false, '',
			obj);
	var duplicate = response["errMsg"];
	if (duplicate != '') {
		errorList.push(duplicate);
	}
	}
	return errorList;
}

function getClassification(element) {
	
	var types=$('#assetClass2 option:selected').attr('data-othervalue');
	$('#assetClass1 option[code = "'+types+'"]').prop('selected',true);
	 var assetClassification = $("#assetClass1").val();
	 $("#assetClassification").val(assetClassification); 

	
}