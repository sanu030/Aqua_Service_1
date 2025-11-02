$(document).ready(function(e) {
	$("html, body").animate({ scrollTop: 0 }, "slow");
	
	if ($("#plumFlag").val() == "Y") {
		$("#selectHideShow").hide();

	}

	else if ($("#plumFlag").val() == "N") {
		$("#selectHideShow").show();
	}

	if ($("#duplicatePlumFlag").val() == "Y") {
		$("#selectHideShow1").hide();
	} else if ($("#duplicatePlumFlag").val() == "N") {
		$("#selectHideShow1").show();
	}
	$("#licGenDate").datepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		changeYear : true,
		minDate : new Date(),
		maxDate : '-0d',
		yearRange : "-100:-0",
	});

	if ($("#plumIdFlag").val() == "Y") {
		$("#selectPlHide,#getLicense").hide();

	} else if ($("#plumIdFlag").val() == "N") {
		$("#selectPlHide").show();
		$("#getLicense").show();
	}

});

function reOrderTableIdSequencePlumber() {

	$('.academicAppendable').each(
			function(i) {

				// for generating dynamic Id
				//$(this).find("td:eq(0)").attr("id", "academicSrNoId" + i);
				$(this).find("select:eq(0)").attr("id", "qualificationId" + i);
				$(this).find("input:text:eq(0)").attr("id",
						"instituteNameId" + i);
				$(this).find("input:text:eq(1)").attr("id",
						"instituteAddrsId" + i);
				$(this).find("input:text:eq(2)").attr("id",
						"plumUniversityName" + i);
				$(this).find("input:text:eq(3)").attr("id", "passYearId" + i);

				$(this).parents('tr').find('.academicDeleteRow').attr("id",
						"academicDelButton" + i);
				$(this).parents('tr').find('.academicAddRow').attr("id",
						"academicAddButton" + i);

				$("#academicSrNoId" + i).text(i + 1);

				// for generating dynamic path
				$(this).find("select:eq(0)").attr(
						"name",
						"plumDto.plumberQualificationDTOList[" + i
								+ "].plumQualification");
				$(this).find("input:text:eq(0)").attr(
						"name",
						"plumDto.plumberQualificationDTOList[" + i
								+ "].plumCollegeName");
				$(this).find("input:text:eq(1)").attr(
						"name",
						"plumDto.plumberQualificationDTOList[" + i
								+ "].plumCollegeAddress");
				$(this).find("input:text:eq(2)").attr(
						"name",
						"plumDto.plumberQualificationDTOList[" + i
								+ "].plumUniversityName");
				$(this).find("input:text:eq(3)").attr("name",
						"plumDto.plumberQualificationDTOList[" + i + "].plumPassYear");

			});
	 
	addValidationsJquery();

}

/*
 * function reOrderExperienceTableIdSequence() {
 * 
 * $(".experienceAppendable").each(function(i) {
 * 
 * $(".datepicker").datepicker("destroy"); // for generating dynamic Id
 * $(this).find("td:eq(0)").attr("id", "experienceSrNoId"+i);
 * $(this).find("select:eq(0)").attr("id", "firmTypeId" + i);
 * $(this).find("input:text:eq(0)").attr("id", "companyNameId" + i);
 * $(this).find("input:text:eq(1)").attr("id", "companyAddrsId" + i);
 * $(this).find("input:text:eq(2)").attr("id", "expFromDateId" + i);
 * $(this).find("input:text:eq(3)").attr("id", "expToDateId" + i);
 * $(this).find("input:text:eq(4)").attr("id", "experienceId" + i);
 * 
 * $(this).parents('tr').find('.experienceDeleteRow').attr("id",
 * "experienceDelButton"+ i);
 * $(this).parents('tr').find('.experienceAddRow').attr("id",
 * "experienceAddButton"+ i);
 * 
 * $("#experienceSrNoId"+i).text(i+1); // for generating dynamic path
 * 
 * $(this).find("input:text:eq(0)").attr("name", "plumberExperienceDTOList[" + i +
 * "].plumCompanyName"); $(this).find("input:text:eq(1)").attr("name",
 * "plumberExperienceDTOList[" + i + "].plumCompanyAddress");
 * $(this).find("input:text:eq(2)").attr("name", "plumberExperienceDTOList[" + i +
 * "].expFromDate"); $(this).find("input:text:eq(3)").attr("name",
 * "plumberExperienceDTOList[" + i + "].expToDate");
 * $(this).find("input:text:eq(4)").attr("name", "plumberExperienceDTOList[" + i +
 * "].experience"); $(this).find("select:eq(0)").attr("name",
 * "plumberExperienceDTOList[" + i + "].firmType");
 * 
 * $(".datepicker").datepicker({ dateFormat: 'dd/mm/yy', changeMonth: true,
 * changeYear: true, yearRange: "-100:-0", onSelect: function(selected,evnt) {
 * updateExperienceDetails(); } });
 * 
 * }); }
 */
function validateAcademicDetails(errorList, i) {
	var d = new Date();
	var toyear = new Date(d).getFullYear();
	var qualification = $.trim($("#qualificationId" + i).val());
	var institute = $.trim($("#instituteNameId" + i).val());
	var address = $.trim($("#instituteAddrsId" + i).val());
	var passYear = $.trim($("#passYearId" + i).val());
	var passMonth = $.trim($("#plumUniversityName" + i).val());
	if (qualification == 0 || qualification == "") {
		errorList
				.push(getLocalMessage("water.plumberLicense.valMsg.enterQual"));
	}
	if (institute == 0 || institute == "") {
		errorList
				.push(getLocalMessage("water.plumberLicense.valMsg.enterInstituteName"));
	}
	if (address == 0 || address == "") {
		errorList
				.push(getLocalMessage("water.plumberLicense.valMsg.enterInstituteAddrs"));
	}

	if (passYear == 0000 || passYear == "") {
		errorList
				.push(getLocalMessage("water.plumberLicense.valMsg.enterPassingYear"));
	}
	if (passYear > toyear) {
		errorList
				.push(getLocalMessage("water.plumberLicense.valid.year.enter"));
	}

	if (passMonth == 0 || passMonth == "") {
		errorList
				.push(getLocalMessage("water.plumberLicense.valMsg.enterPassingMonth"));
	}

	return errorList;
}

function validateExperienceDetails(errorList, i) {
	var companyName = $.trim($("#companyNameId" + i).val());
	var companyAddrs = $.trim($("#companyAddrsId" + i).val());
	var fromDate = $.trim($("#expFromDateId" + i).val());
	var toDate = $.trim($("#expToDateId" + i).val());
	var experience = $.trim($("#experienceId" + i).val());
	var firmType = $.trim($("#firmTypeId" + i).val());
	if (companyName == "") {
		errorList
				.push(getLocalMessage("water.plumberLicense.valMsg.enterEmployeersName"));
	}
	if (companyAddrs == "") {
		errorList
				.push(getLocalMessage("water.plumberLicense.valMsg.enterEmployeersAddrs"));
	}
	if (fromDate == "") {
		errorList
				.push(getLocalMessage("water.plumberLicense.valMsg.selectFrmDt"));
	}
	if (toDate == "") {
		errorList
				.push(getLocalMessage("water.plumberLicense.valMsg.selectToDt"));
	}
	if (firmType == 0 || firmType == "") {
		errorList
				.push(getLocalMessage("water.plumberLicense.valMsg.selectFrmType"));
	}
	if ((new Date(dateFormate(fromDate)) > new Date(dateFormate(toDate)))) {
		errorList
				.push(getLocalMessage("water.plumberLicense.valMsg.frmDtLessthanToDt"));
	}
	return errorList;
}

/**
 * Formate date date picker formate to new date formate
 */
function dateFormate(date) {
	var chunks = date.split('/');
	var newDate = chunks[1] + '/' + chunks[0] + '/' + chunks[2];
	return newDate;
}

function updateExperienceDetails() {
	var sumYear = 0;
	var sumMonth = 0;
	var year = 0;
	var month = 0;
	$(".experienceAppendable").each(function(i) {
		var frmDt = $("#expFromDateId" + i).val();
		var toDt = $("#expToDateId" + i).val();
		var experience = calculateExp(frmDt, toDt);
		if (isNaN(toDt) && isNaN(frmDt)) {
			$("#experienceId" + i).val(experience);
			var splitExp = experience.split('.')
			var year = splitExp[0];
			var month = splitExp[1];
			sumYear += Number(year);
			sumMonth += Number(month);
		}
	});
	var YrsMnth = 0;
	var yearToMonth = sumYear * 12;
	var totalMonth = yearToMonth + Number(sumMonth);
	var remainderMonth = totalMonth % 12;
	if (totalMonth >= 12) {
		var year = (totalMonth / 12).toFixed(1);
		var str_array = year.split('.');
		var yrs = str_array[0];
		YrsMnth = yrs + "." + remainderMonth;
	} else {
		YrsMnth = "0." + remainderMonth;
	}
	$("#totalExpId").val(YrsMnth);
};

function calculateExp(a, b) {
	var chunks1 = a.split('/');
	var chunks2 = b.split('/');
	var fromDate = chunks1[1] + '/' + chunks1[0] + '/' + chunks1[2];
	var tDate = chunks2[1] + '/' + chunks2[0] + '/' + chunks2[2];
	if (isNaN(fromDate) && isNaN(tDate)) {
		var frmDate = new Date(fromDate);
		var toDate = new Date(tDate);
		var months;
		months = (toDate.getFullYear() - frmDate.getFullYear()) * 12;
		months -= frmDate.getMonth() + 1;
		months += toDate.getMonth();
		var total = months <= 0 ? 0 : months;
		var totalMonths = total + 1;
		var remainderMonths = totalMonths % 12;
		var YrsMnth = 0;
		if (totalMonths >= 12) {
			var year = (totalMonths / 12).toFixed(1);
			var str_array = year.split('.');
			var yrs = str_array[0];
			YrsMnth = yrs + "." + remainderMonths;
		} else {
			YrsMnth = "0." + remainderMonths;
		}

		return YrsMnth;
	}
}

/**
 * used to find applicable checklist and charges for change of plumber license
 * 
 * @param obj
 */
function getChecklistAndChargesPlumberLicense(obj) {
	
	var errorList = [];
	errorList = validateApplicantInfo(errorList);
	errorList = checkAcademicDetails(errorList);
	// var isBPL = $('#povertyLineId').val();
	if (errorList.length == 0) {
		
		var formName = findClosestElementId(obj, 'form');
		var theForm = '#' + formName;
		var request = __serializeForm(theForm);
		var url = 'PlumberLicense.html?getCheckListAndCharges';
		var returnData = __doAjaxRequest(url, 'POST', request, false);
   	    $(formDivName).html(returnData);
     	
   	// reOrderTableIdSequencePlumber();
		/* $('#povertyLineId').val(isBPL); */
	} else {
		displayErrorsOnPage(errorList);
	}
	
}



function editPlumberData(element){ 
	//alert("hii");
	  
        var theForm	=	'frmPlumberLicenseForm';
		var requestData = {};
	 //   requestData = __serializeForm(theForm);
		requestData= $('#frmPlumberLicenseForm').serialize();
		var returnData =__doAjaxRequest('PlumberLicense.html?EditPlumberData','POST',requestData, false,'html');
		if(returnData)
		{
			var divName = '#validationDiv';
			$(divName).removeClass('ajaxloader');
			$(divName).html(returnData);
		}
		reOrderTableIdSequencePlumber();
}
function getChecklistAndChargesPLRenewal(obj) {

	// var isBPL = $('#povertyLineId').val();

	var formName = findClosestElementId(obj, 'form');
	var theForm = '#' + formName;
	var request = __serializeForm(theForm);
	var url = 'PlumberLicenseRenewal.html?getCheckListAndCharges';
	var returnData = __doAjaxRequest(url, 'POST', request, false);
	$(formDivName).html(returnData);

}

function getChecklistAndChargesDuplicatePlumber(obj) {

	// var isBPL = $('#povertyLineId').val();

	var formName = findClosestElementId(obj, 'form');
	var theForm = '#' + formName;
	var request = __serializeForm(theForm);
	var url = 'DuplicatePlumberLicense.html?getCheckListAndCharges';
	var returnData = __doAjaxRequest(url, 'POST', request, false);
	$(formDivName).html(returnData);

}

function checkAcademicDetails(errorList) {
	$(".academicAppendable").each(function(i) {
		errorList = validateAcademicDetails(errorList, i);
	});
	return errorList;
}

function displayErrorsOnPage(errorList) {
	var errMsg = '<button type="button" class="close" onclick="closeOutErrBox()" aria-label="Close"><span aria-hidden="true">&times;</span></button>';

	errMsg += '<ul>';

	$.each(errorList, function(index) {
		errMsg += '<li>' + errorList[index] + '</li>';
	});

	errMsg += '</ul>';

	$('html,body').animate({
		scrollTop : 0
	}, 'slow');
	$('.error-div').html(errMsg);
	$(".error-div").show();
	return false;
}

function validateApplicantInfo(errorList) {
	var applicantTitle = $.trim($('#applicantTitle').val());
	var firstName = $.trim($('#firstName').val());
	var lastName = $.trim($('#lastName').val());
	var gender = $.trim($('#plumSex').val());
	var applicantMobileNo = $.trim($('#mobileNo').val());
	var applicantAreaName = $.trim($('#areaName').val());
	var blockName = $.trim($('#blockName').val());
	var villTownCity = $.trim($('#villTownCity').val());
	var applicantPinCode = $.trim($('#pinCode').val());
	var applicantAdharNo = $.trim($('#adharNo').val());
	var dwzid1 = $.trim($('#dwzid1').val());
	var dwzid2 = $.trim($('#dwzid2').val());
	var email = $.trim($('#emailId').val());
	var mobleLength = $("#mobileNo").val().length;
	var pinCodeLength = $("#pinCode").val().length;
	var panNum = $("#panNum").val();

	if (panNum == "" || panNum == '0'
		|| panNum == undefined) {
	errorList.push(getLocalMessage('water.validation.panNum'));
   }
	if (applicantTitle == "" || applicantTitle == '0'
			|| applicantTitle == undefined) {
		errorList.push(getLocalMessage('water.validation.ApplicantNameTitle'));
	}
	if (firstName == "" || firstName == undefined) {
		errorList.push(getLocalMessage('water.validation.ApplicantFirstName'));
	}
	if (lastName == "" || lastName == undefined) {
		errorList.push(getLocalMessage('water.validation.ApplicantLastName'));
	}
	if (gender == "" || gender == '0' || gender == undefined) {
		errorList.push(getLocalMessage('water.validation.ApplicantGender'));
	}
	if (applicantMobileNo == "" || applicantMobileNo == undefined) {
		errorList.push(getLocalMessage('water.validation.applicantMobileNo'));
	}
	if (applicantAreaName == "" || applicantAreaName == undefined) {
		errorList.push(getLocalMessage('water.validation.applicantarea'));
	}
	/*
	 * if(blockName == "" || blockName == undefined){
	 * errorList.push(getLocalMessage('water.validation.ApplicantBlockName')); }
	 */
	if (villTownCity == "" || villTownCity == undefined) {
		errorList.push(getLocalMessage('water.validation.ApplicantcityVill'));
	}
	if (applicantPinCode == "" || applicantPinCode == undefined) {
		errorList.push(getLocalMessage('water.validation.applicantPinCode'));
	}
	if (email == "" || email == undefined) {
		errorList.push(getLocalMessage('water.validation.email'));
	}
	if (mobleLength < 10) {
		errorList.push(getLocalMessage('water.validation.mobileLength'));
	}
	if (panNum.length < 10) {
		errorList.push(getLocalMessage('water.validation.panLength'));
	}
	
	if (pinCodeLength < 6) {
		errorList.push(getLocalMessage('water.validation.pinLength'));
	}
	/*
	 * if(povertyLineId == "" || povertyLineId =='0'|| povertyLineId ==
	 * undefined){ errorList.push("Is below poverty line must be selected"); }
	 * else { if (povertyLineId == 'Y') { var bplNo= $.trim($('#bplNo').val());
	 * if (bplNo == '' || bplNo == undefined) {
	 * errorList.push(getLocalMessage('water.validation.bplnocantempty')); } } }
	 */

	return errorList;
}


function resetData(element) {
	$("#frmPlumberRenewalApproval").submit();
}


function resetConsultantData(element) {
	$("#frmConsultantRenewalApproval").submit();
}
function closeOutErrBox() {
	$('.error-div').hide();
}

function savePlumberLicenseAuthForm(element) {
	return saveOrUpdateForm(element,
			"Your application for Plumber License saved successfully!",
			'AdminHome.html', 'save');
}

function resetsearchData(element) {
	$("#frmPlumberLicenseGenerator").submit();
}


function searchReceiptData(obj) {
	var formName = findClosestElementId(obj, 'form');

	var theForm = '#' + formName;

	var url = 'PlumberLicenseGenerator.html?getReciptDet';

	$(theForm).attr('action', url);

	$(theForm).submit();
}

function searchApplicationData(obj) {
	
	var formName = findClosestElementId(obj, 'form');

	var theForm = '#' + formName;

	var url = 'PlumberRenewalApproval.html?getApplicantDetails';

	$(theForm).attr('action', url);

	$(theForm).submit();
}

function searchConsultantApplicationData(obj) {
	
	debugger ;
	
	var formName = findClosestElementId(obj, 'form');

	var theForm = '#' + formName;

	var url = 'ConsultantLicenseRenewalApprover.html?getApplicantDetails';

	$(theForm).attr('action', url);

	$(theForm).submit();
}

function viewLicenseDetails(obj) {
	var formName = findClosestElementId(obj, 'form');

	var theForm = '#' + formName;

	var url = 'PlumberLicenseRenewal.html?getLicApplicantDet';
	$(theForm).attr('action', url);
	$(theForm).submit();
}

function viewCosultantLicenseDetails(obj) {
	var formName = findClosestElementId(obj, 'form');

	var theForm = '#' + formName;

	var url = 'ConsultantLicenseRenewalCheck.html?getLicApplicantDet';
	$(theForm).attr('action', url);
	$(theForm).submit();
}

function viewPlumberDetail(obj) {
	
	if ($('#plumberLicenceNo').val() == "") {
		$("#errorDivId").html(getLocalMessage("water.validation.plumberNo"))
				.show();
		$("#validationerrordiv").hide();
		return false;
	}
	if ($("#duplicatePlumFlag").val() == "Y") {
		$("#selectHideShow1").hide();
	} else if ($("#duplicatePlumFlag").val() == "N") {
		$("#selectHideShow1").show();
	}
	/*else if($('#validationerror_errorslist').val() != "")
	{
		$("#selectHideShow1").hide();
		return false;
	}*/
	
	var formName = findClosestElementId(obj, 'form');

	var theForm = '#' + formName;

	var url = 'DuplicatePlumberLicense.html?getPlumberDetails';

	$(theForm).attr('action', url);
	prepareDateTag();

	$(theForm).submit();

}

/*
 * function saveDuplicatePlumberLicense(element) {
 * 
 * return saveOrUpdateForm(element, "", 'AdminHome.html', 'saveform'); }
 */

function saveDuplicatePlumberLicense(element) {
	
	var result = saveOrUpdateForm(element,
			"Duplicate License Generated Sucessfully successfully!",
			'AdminHome.html', 'saveform');
	return result;
}

function saveDuplicatePlumberLicenseAprv(element) {
	
	var decision = $("input:radio[name='workflowActionDto.decision']").filter(
			":checked").val();
	if (decision == "" || decision == null) {
		$("#errorDivId").html(
				getLocalMessage("construct.demolition.validation.decision"))
				.show();
		$("#validationerrordiv").hide();
		return false;
		// errorList.push(
		// getLocalMessage("construct.demolition.validation.decision"));
	}

	if ($('#comments').val() == "") {
		$("#errorDivId").html(
				getLocalMessage("construct.demolition.validation.remark"))
				.show();
		$("#validationerrordiv").hide();
		return false;
	}

	return saveOrUpdateForm(
			element,
			"Your application for Duplicate Plumber License Saved successfully!",
			'AdminHome.html', 'saveDecision');
}
function saveData(element) {
	var result = saveOrUpdateForm(element,
			"License Generated Sucessfully successfully!", 'AdminHome.html',
			'saveLicGenerator');
	return result;
}

function updateRenewApproval(element) {
	var result = saveOrUpdateForm(element,
			"License Generated Sucessfully successfully!", 'AdminHome.html',
			'updateRenewal');
	return result;
}

function updateConsultantRenewApproval(element) {
	var result = saveOrUpdateForm(element,
			"Consultant License Renewal Sucessfully successfully!", 'AdminHome.html',
			'updateConsultantRenewal');
	return result;
}

function saveRenewAuthData(element) {
	
	var result = saveOrUpdateForm(element,
			"License Generated Sucessfully successfully!", 'AdminHome.html',
			'saveAuthRenewData');
	return result;
}

function savePlRenwData(element) {
	
	var result = saveOrUpdateForm(element,
			"License Generated Sucessfully successfully!", 'AdminHome.html',
			'saveLicRenewal');
	return result;
}


function savePlumberLicenseForm(element) {
	
	 
	// var isBPL = $('#povertyLineId').val();
	 
      showConfirmBoxSave(element);
	 
}

function showConfirmBoxSave(element){
	var	errMsgDiv		=	'.msg-dialog-box';
	var message='';
	var cls = 'Yes';
	var cls1 = 'No';
	
	message	+='<h4 class=\"text-center text-blue-2 padding-10\">Do you want to save</h4>';
	 message	+='<div class=\'text-center padding-bottom-10\'>'+	
	'<input type=\'button\' value=\''+cls+'\'  id=\'btnNo\' class=\'btn btn-blue-2 \'    '+ 
	' onclick="saveDataAndShowSuccessMsg()"/>'+
	' <input type=\'button\' value=\''+cls1+'\'  id=\'btnNo\' class=\'btn btn-blue-2 \'    '+ 
	' onclick="closeWindow()"/>'+ 
	'</div>';

	$(errMsgDiv).addClass('ok-msg').removeClass('warn-msg'); 
	$(errMsgDiv).html(message);
	$(errMsgDiv).show();
	$('#btnNo').focus();
	showModalBox(errMsgDiv);
}

function closeWindow(){
	
		$('.child-popup-dialog').hide();
		disposeModalBox();
		$.fancybox.close();
	
}

function saveDataAndShowSuccessMsg(){
	
	var theForm = '#frmPlumberLicenseForm';
	var request = __serializeForm(theForm);
	var url = 'PlumberLicense.html?saveform';
	var returnData = __doAjaxRequest(url, 'POST', request, false);
	
	var tempDiv = $('<div id="tempDiv">' + returnData + '</div>');
	var errorsPresent = tempDiv.find('#errorDivId');
if(errorsPresent.length>0){
	 $(formDivName).html(returnData);
	$('.child-popup-dialog').hide();
	disposeModalBox();
	$.fancybox.close();
}else{
		showConfirmBox();
}	
}

function showConfirmBox(){
	var	errMsgDiv		=	'.msg-dialog-box';
	var message='';
	var cls = 'Proceed';
	
	message	+='<h4 class=\"text-center text-blue-2 padding-10\">Application Is Saved Sucessfully</h4>';
	 message	+='<div class=\'text-center padding-bottom-10\'>'+	
	'<input type=\'button\' value=\''+cls+'\'  id=\'btnNo\' class=\'btn btn-blue-2 \'    '+ 
	' onclick="proceedToAdminPage()"/>'+ 
	'</div>';
	$(errMsgDiv).addClass('ok-msg').removeClass('warn-msg'); 
	$(errMsgDiv).html(message);
	$(errMsgDiv).show();
	$('#btnNo').focus();
	 showModalBoxWithoutClose(errMsgDiv);
}

function proceedToAdminPage(){
	
	var url = 'AdminHome.html';
	  $.fancybox.close();
	  window.location.href =  url;
}

function acceptDesclimer(obj) {
		var formName = findClosestElementId(obj, 'form');
		var theForm = '#' + formName;
		var request = __serializeForm(theForm);
		var url = 'PlumberLicense.html?getPlumberForm';
		var returnData = __doAjaxRequest(url, 'POST', request, false);
   	    $(formDivName).html(returnData);
    	 
   	// reOrderTableIdSequencePlumber();
		/* $('#povertyLineId').val(isBPL); */
	 
	
}

function showViewFormJsp(element) {
	
    var	formName =	"frmPlumberLicenseForm";
	var theForm	=	'#'+formName;
	var requestData = {};
	requestData = __serializeForm(theForm);
	var URL = 'PlumberLicense.html?getPlumberLicenseFormData';
	var returnData =__doAjaxRequest(URL,'POST',requestData, false);
	var divName = '#validationDiv';
	$(divName).removeClass('ajaxloader');
	$(divName).html(returnData);
	$(divName).show();
	$.fancybox.close();
   
     }

function viewLicenseDetailsEdit(obj) {
	var formName = findClosestElementId(obj, 'form');

	var theForm = '#' + formName;

	var url = 'PlumberMasterEdit.html?getLicApplicantDet';
	$(theForm).attr('action', url);
	$(theForm).submit();
}

function viewLicenseDetailsRenewalEdit(obj) {
	var formName = findClosestElementId(obj, 'form');

	var theForm = '#' + formName;

	var url = 'PlumberRenewalEdit.html?getLicApplicantDet';
	$(theForm).attr('action', url);
	$(theForm).submit();
}


function Proceed(element) {
		return saveOrUpdateForm(element,
				getLocalMessage('Form submitted Successfully'),'PlumberMasterEdit.html', 'saveform');
}

function Update(element) {
		return saveOrUpdateForm(element,
				getLocalMessage('Form submitted Successfully'),'PlumberRenewalEdit.html', 'saveform');
}
	
function searchNewConsultantApplicationData(obj) {
	
	var formName = findClosestElementId(obj, 'form');

	var theForm = '#' + formName;

	var url = 'PlumberConsultantLicenceGenrator.html?getApplicantDetails';

	$(theForm).attr('action', url);

	$(theForm).submit();
}	

function updateNewConsultantApproval(element) {
	var result = saveOrUpdateForm(element,
			"Consultant License Approval Sucessfully!", 'AdminHome.html',
			'updateNewConsultantApproval');
	return result;
}
	
