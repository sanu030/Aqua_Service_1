$(document).ready(function() {
	$('#AdvocateMasterForm').validate({
		onkeyup : function(element) {
			this.element(element);
			console.log('onkeyup fired');
		},
		onfocusout : function(element) {
			this.element(element);
			console.log('onfocusout fired');
		}
	});

	$("#id_advocateMasterTbl").dataTable({
		"oLanguage" : {
			"sSearch" : ""
		},
		"aLengthMenu" : [ [ 5, 10, 15, -1 ], [ 5, 10, 15, "All" ] ],
		"iDisplayLength" : 5,
		"bInfo" : true,
		"lengthChange" : true
	});

});
function openAddAdvocateMaster(formUrl, actionParam) {
	var divName = '.content-page';
	var ajaxResponse = doAjaxLoading(formUrl + '?' + actionParam, {}, 'html',
			divName);
	$(divName).removeClass('ajaxloader');
	$(divName).html(ajaxResponse);
	prepareTags();
}

function getAdvocateMaster(formUrl, actionParam, id) {  
	if (!actionParam) {
		actionParam = "add";
	}
	var divName = '.content-page';
	var data= {
		"id":id	
	};
	var ajaxResponse = doAjaxLoading(formUrl + '?' + actionParam, data, 'html',
			divName);
	$(divName).removeClass('ajaxloader');
	$(divName).html(ajaxResponse);
	prepareTags();
}

function Proceed(element) {
	
	var errorList = [];
	
	errorList = ValidateAdvocateMasterForm(errorList);
	
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);

	} else {
		$("#errorDiv").hide();
		return saveOrUpdateForm(element,
				getLocalMessage('lgl.saveAdvocateMaster'), 'AdvocateMaster.html',
				'saveform');
	}
}

function modifyAdvocate(advId, formUrl, actionParam, mode) {
	var divName = '.content-page';
	var requestData = {
		"mode" : mode,
		"id" : advId
	};
	var ajaxResponse = doAjaxLoading(formUrl + '?' + actionParam, requestData,
			'html', divName);
	$(divName).removeClass('ajaxloader');
	$(divName).html(ajaxResponse);
	prepareTags();
};

function ValidateAdvocateMasterForm(errorList) {
	
	var advLastNm = $("#advLastNm").val();
	var advFirstNm = $("#advFirstNm").val();
	var advGen = $("#advGen").val();
	var advDob = $("#advDob").val();
	var advMobile = $("#advMobile").val();
	var advAddress = $("#advAddress").val();
	var advPanno = $("#advPanno").val();
	var aadharNumber = $("#advUid").val();
	var advAppfromdate = $("#advAppfromdate").val();
	var advApptodate = $("#advApptodate").val();
	
	if (advLastNm == "" || advLastNm == null)
		errorList.push( getLocalMessage("lgl.validation.advLastNm"));
	if (advFirstNm == "" || advFirstNm == null)
		errorList.push( getLocalMessage("lgl.validation.advFirstNm"));
	if (advGen == "0" || advGen == null)
		errorList.push( getLocalMessage("lgl.validation.advGen"));   
	if (advDob == "" || advDob == null)
		errorList.push( getLocalMessage("lgl.validation.advDob"));
	if (advMobile == "" || advMobile == null)
		errorList.push( getLocalMessage("lgl.validation.advMobile"));
	if (advAddress == "" || advAddress == null)
		errorList.push( getLocalMessage("lgl.validation.advAddress"));
	if(advAppfromdate == "" || advAppfromdate == "0" || advAppfromdate == null)
		errorList.push( getLocalMessage("lgl.validation.advAppfromdate"));
	if(aadharNumber == "" || aadharNumber == null )
		errorList.push( getLocalMessage("lgl.validation.aadharNumber"));
	if(advPanno == ""  || advPanno == null)
		errorList.push( getLocalMessage("lgl.validation.advPanno"));
	if(advAppfromdate > advApptodate){
		errorList.push( getLocalMessage("lgl.validation.dates"));
	}	
	
	return errorList;
}

function fnValidatePAN(Obj) {
	$('.error-div').hide();
	var errorList = [];
	if (Obj == null)
		Obj = $('#advPanno').val();
	if (Obj.value != "") {
		ObjVal = Obj.value;
		var panPat = /^([a-zA-Z]{5})(\d{4})([a-zA-Z]{1})$/;
		var code = /([C,P,H,F,A,T,B,L,J,G])/;
		var code_chk = ObjVal.substring(3, 4);
		if (ObjVal.search(panPat) == -1) {
			errorList.push( 'Invaild PAN Number');
			/*$('#advPanno').val("");*/
		} else if (code.test(code_chk) == false) {
			errorList.push( 'Invaild PAN Number');
			/*$('#advPanno').val("");*/
		}
	}
	if (errorList.length > 0) {
		displayErrorsOnPage(errorList);
	}
};

function backAdvocateMasterForm(){
	
	$("#postMethodForm").prop('action', '');
	$("#postMethodForm").prop('action', 'AdvocateMaster.html');
	$("#postMethodForm").submit();
}

function getAdvocateMasterView(formUrl, actionParam, id) {
	if (!actionParam) {
		actionParam = "view";
	}
	var data = {
		"id":id	
	};
	var divName = '.content-page';
	var ajaxResponse = doAjaxLoading(formUrl + '?' + actionParam, data, 'html',
			divName);
	$(divName).removeClass('ajaxloader');
	$(divName).html(ajaxResponse);
	prepareTags();
}

function resetForm() {
	/*
	$("#errorDiv").hide();
	$('input[type=text]').val('');  
    $('#Address').val(''); 
    $('input[type=select]').val('');
	$("#postMethodForm").prop('action', '');
	$("select").val("").trigger("chosen:updated");
	$('.error-div').hide();*/
	
	openAddAdvocateMaster('AdvocateMaster.html', 'AddAdvocateMaster');
}
