/**
 * apurva.salgaonkar
 */
var fileArray = [];
$(document).ready(function() {
	//$(".display-hide").not(".Non-Commercial").hide();
	//$(".Non-Commercial").show();
	$(".Commercial").hide();

	var dateFields = $('.dateClass');
	dateFields.each(function() {
		var fieldValue = $(this).val();
		if (fieldValue.length > 10) {
			$(this).val(fieldValue.substr(0, 10));
		}
	});

	if ($("#hiddeMode").val() == "V" || $("#hiddeMode").val() == "E") {
		
		if ($("input[name='contractMastDTO.contMode']:checked").val() == "C") {
			if ($("#contrType").val() != 'CL') {
				$("#taxGroup").hide();
				$("#NoofInstallments").hide();
				$("#installments").hide();
				$(".Commercial").show();
				
			} else {
				$("#taxGroup").show();
				$("#NoofInstallments").show();
				$("#installments").show();
				$(".Commercial").show();
				$("#ContractType").attr("disabled",true);
			}

		}
		if ($("input[name='contractMastDTO.contMode']:checked").val() == "N") {
			$("#taxGroup").hide();
			$("#NoofInstallments").hide();
			$("#installments").hide();
			$(".Commercial").hide();
			$(".Commercial input:text").val("");
			$(".Commercial select").val("");
			$(".Commercial input:text").val("");
			$(".Commercial select").val("");
		}

	}

	$('.ContractMode').click(function() {
		
		
			$(".display-hide").not(".Commercial").hide();
			
			var ContractType = $.trim($("#ContractType").val());
			if (ContractType == 0 || ContractType == ""){
				showAlertBoxForContractType();
			}else{
				var ContType = $("#ContractType").find("option:selected").attr('code')
				.split(",");
				
				if ($(this).attr("value") == "C") {
					if(ContType != undefined || ContType != ''){
						if (ContType != "CL") {
							$("#taxGroup").hide();
							$("#NoofInstallments").hide();
							$("#installments").hide();
							$(".Commercial").show();
						} else {
							$("#taxGroup").show();
							$("#NoofInstallments").show();
							$("#installments").show();
							$(".Commercial").show();
						}
					}
				}
			
			if ($(this).attr("value") == "N") {
				$("#taxGroup").hide();
				$("#NoofInstallments").hide();
				$("#installments").hide();
				$(".Commercial").hide();
				$(".Commercial input:text").val("");
				$(".Commercial select").val("");
			}
				
		}	
	});

	if ($("#hiddeMode").val() == "V") {
		
		$("#partyDetails :input").prop("disabled", true);
		$("#ContractAgreement :input,select").prop("disabled", true);
		$('.addCF3').attr('disabled', true);
		$('.addCF4').attr('disabled', true);
		$('.addCF5').attr('disabled', true);
		$('.addCF2').attr('disabled', true);
		$('.remCF2').attr('disabled', true);
		$('.remCF3').attr('disabled', true);
		$('.remCF4').attr('disabled', true);
		$('.remCF5').attr('disabled', true);
		$('.uploadbtn').attr('disabled', false);
		$(".backButton").removeProp("disabled");

	}

});

$(document).ready(
		function() {
			$(".lessdatepicker").datepicker({
				dateFormat : 'dd/mm/yy',
				changeMonth : true,
				maxDate : '-0d',
				changeYear : true,
			});

			$(".datepicker").datepicker({
				dateFormat : 'dd/mm/yy',
				changeMonth : true,
				changeYear : true
			});

			$(".datepickerResulation").datepicker(
					{
						dateFormat : 'dd/mm/yy',
						changeMonth : true,
						maxDate : '-0d',
						changeYear : true,
						onSelect : function(selected) {
							$(".datepickerTender").datepicker("option",
									"minDate", selected);
						}
					});

			$(".datepickerTender").datepicker(
					{
						dateFormat : 'dd/mm/yy',
						changeMonth : true,
						maxDate : '-0d',
						changeYear : true,
						onSelect : function(selected) {
							$(".lessthancurrdatefrom").datepicker("option",
									"minDate", selected);
							checkTenderDate();
						}
					});

			$('.lessthancurrdateto').datepicker(
					{
						dateFormat : 'dd/mm/yy',
						changeMonth : true,
						changeYear : true,
						onSelect : function(selected) {
							$(".Insdatepicker").datepicker("option", "maxDate",
									selected);
							checkToDate();
						}

					});

			$('.lessthancurrdatefrom').datepicker(
					{
						dateFormat : 'dd/mm/yy',
						changeMonth : true,
						changeYear : true,
						onSelect : function(selected) {
							$(".lessthancurrdateto").datepicker("option",
									"minDate", selected);
							$(".Insdatepicker").datepicker("option", "minDate",
									selected);
							checkFromDate();
						}
					});
			if ($("#hiddeMode").val() == "V" || $("#hiddeMode").val() == "E") {
				var resolutionDate = $("#resolutionDate").val();
				$(".datepickerTender").datepicker("option", "minDate",
						resolutionDate);
				var tenderDate = $("#tenderDate").val();
				$(".lessthancurrdatefrom").datepicker("option", "minDate",
						tenderDate);
				var fromDate = $("#contractFromDate").val();
				$(".lessthancurrdateto").datepicker("option", "minDate",
						fromDate);
			}

			if ($("#hiddeMode").val() == "C") {
				$("#AgreementDate").datepicker("setDate", new Date());
			}

			var countdat = 0;
			$('body').on(
					'focus',
					".Insdatepicker",
					function() {
						$('.Insdatepicker').datepicker({
							dateFormat : 'dd/mm/yy',
							changeMonth : true,
							changeYear : true
						});
						var fromDate = $("#contractFromDate").val();
						var toDate = $("#contractToDate").val();
						if (toDate != '' && fromDate != '' && countdat == 0) {
							countdat++;
							$(".Insdatepicker").datepicker("option", "minDate",
									fromDate);
							$(".Insdatepicker").datepicker("option", "maxDate",
									toDate);
						}
					});
			$('body').on('focus', ".hasNumber", function() {
				$(".hasNumber").keyup(function(event) {
					this.value = this.value.replace(/[^0-9]/g, '');
				});
			});

		});

function hideDetails() {
	
	if ($("#hiddeMode").val() == "C") {
		$("input[name='contractMastDTO.contMode']").removeAttr('checked');
	}else{
		var ContType = $("#ContractType").find("option:selected").attr('code')
		.split(",");
		
		if ($("input[name='contractMastDTO.contMode']:checked").val() == "C") {
			if(ContType != undefined || ContType != ''){
				if (ContType != "CL") {
					$("#taxGroup").hide();
					$("#NoofInstallments").hide();
					$("#installments").hide();
					$(".Commercial").show();
				} else {
					$("#taxGroup").show();
					$("#NoofInstallments").show();
					$("#installments").show();
					$(".Commercial").show();
					
					var url = "ContractAgreement.html?getAllTaxesBasedOnDept";
					var deptId = $("#tndDept").val();
					if(deptId !='' && deptId != '0'){
						var postdata = "deptId=" + deptId;

						var json = __doAjaxRequest(url, 'POST', postdata, false, 'json');
						$('#taxId option').remove();
						var optionsAsString = "<option value='0'>select Tax</option>";
						for (var j = 0; j < json.length; j++) {

							optionsAsString += "<option value='" + json[j].lookUpId + "'>"
									+ json[j].descLangFirst + "</option>";
						}
						$('#taxId').append(optionsAsString);
					} else {
						errorList
								.push(getLocalMessage("Please Select Tender Department"));
						displayErrorsOnPage(errorList);

					}
					
				}
			}
		}
	}
	
	
}

function getAllTaxesBasedOnDept(obj) {
	var url = "ContractAgreement.html?getAllTaxesBasedOnDept";
	var deptId = $(obj).val();
	var postdata = "deptId=" + deptId;

	var json = __doAjaxRequest(url, 'POST', postdata, false, 'json');
	$('#taxId option').remove();
	var optionsAsString = "<option value='0'>select Tax</option>";
	for (var j = 0; j < json.length; j++) {

		optionsAsString += "<option value='" + json[j].lookUpId + "'>"
				+ json[j].descLangFirst + "</option>";
	}
	$('#taxId').append(optionsAsString);
}

function reorderTermCon() {
	$('.appendableTermConClass').each(
			function(i) {
				// Ids
				var count = i + 1;
				$(this).find("textarea:eq(0)").attr("id", "termCon" + (i));
				$(this).find("input:hidden:eq(0)").attr("id",
						"presentRow" + (i));
				$(this).find("input:text:eq(0)").attr("id", "sNo" + (i));
				// names
				$(this).find("textarea:eq(0)").attr(
						"name",
						"contractMastDTO.contractTermsDetailList[" + (i)
								+ "].conttDescription");
				$(this).find("input:hidden:eq(0)").attr(
						"name",
						"contractMastDTO.contractTermsDetailList[" + (i)
								+ "].active");
				$(this).find("input:text:eq(0)").attr("value", count);

			});
}

// Save and Validation
function addPartyDetails() {
	
	var errorList = [];
	var divName = formDivName;
	var tndDeptCode = $("#tndDept").val();
	if (tndDeptCode == null || tndDeptCode == '') {
		errorList.push(getLocalMessage('Please Select Tender Department'));
	}

	var AgreementDate = $.trim($("#AgreementDate").val());
	if (AgreementDate == 0 || AgreementDate == "")
		errorList.push("Please select Agreement Date");

	var TenderNo = $.trim($("#TenderNo").val());
	if (TenderNo == 0 || TenderNo == "")
		errorList.push("Please Enter Tender No");

	var tenderDate = $.trim($("#tenderDate").val());
	if (tenderDate == 0 || tenderDate == "")
		errorList.push("Please Select Tender Date");

	var resulationNo = $.trim($("#resulationNo").val());
	if (resulationNo == 0 || resulationNo == "")
		errorList.push("Please Enter Resulation No");

	var ContractType = $.trim($("#ContractType").val());
	if (ContractType == 0 || ContractType == "")
		errorList.push("Please select Contract Type");
	if (ContractType != undefined && ContractType != '0') {
		var ContType = $("#ContractType").find("option:selected").attr('code')
				.split(",");

	}

	var contractFromDate = $.trim($("#contractFromDate").val());
	if (contractFromDate == 0 || contractFromDate == "")
		errorList.push("Please Select Contract From Date");

	var contToPeriod = $.trim($("#contToPeriod").val());
	if (contToPeriod == '' || contToPeriod == 0)
		errorList.push("Please Select Contract To Period");

	var ContractToDate = $.trim($("#contractToDate").val());
	if (ContractToDate == 0 || ContractToDate == "")
		errorList.push("Please Select Contract To Date");

	var ContractMode = $.trim($(".ContractMode").val());
	if (ContractMode == 0 || ContractMode == "")
		errorList.push("Please select Contract Mode");

	var allowRenewal = $.trim($("#allowRenewal").val());
	if (allowRenewal == 0 || allowRenewal == "")
		errorList.push("Please select Allow Renewal or Not");

	var ResulationDate = $.trim($("#resolutionDate").val());
	if (ResulationDate == 0 || ResulationDate == "")
		errorList.push("Please Select Resulation Date");

	if (new Date($("#tenderDate")) >= new Date($("#AgreementDate"))) {
		errorList.push("Contract Date is must be greater than Tender Date");
	}

	var ContractMode = $.trim($(
			"input[name='contractMastDTO.contMode']:checked").val());
	if (ContractMode == 0 || ContractMode == "")
		errorList.push("Please select Contract Mode");

	if (ContractMode == 'C') {
		var ContractPayment = $.trim($("#ContractPayment").val());

		if (ContractPayment == 0 || ContractPayment == "")
			errorList.push("Please select Contract Payment");

		var ContractAmount = $.trim($("#ContractAmount").val());
		if (ContractAmount == 0 || ContractAmount == "")
			errorList.push("Please enter Contract Amount");

		var SecurityDeposit = $.trim($("#SecurityDeposit").val());
		if (SecurityDeposit == 0 || SecurityDeposit == "")
			errorList.push("Please enter Security Deposit");
		
		if (ContType == 'CL') {
			var taxId = $.trim($("#taxId").val());
			if (taxId == 0 || taxId == "")
				errorList.push("Please select Tax Code");

			var id_noa = $.trim($("#id_noa").val());
			if (id_noa == 0 || id_noa == "")
				errorList.push("Please enter No. of Installments");

			var totalAmt = 0;
			var count = 0;
			var errcount = 0;
			$('.appendableClassInstallments')
					.each(
							function(i) {
								count++;
								var level = i + 1;
								var PaymentTerms = $
										.trim($("#PaymentTerms" + i).val());
								var PaymentTermsCode = $(
										"#PaymentTerms" + i
												+ " option:selected").attr(
										'code');

								if (PaymentTerms == 0 || PaymentTerms == "")
									errorList
											.push("Please select Payment Terms Sr No."
													+ " " + level);

								var amt = $.trim($("#amt" + i).val());
								if (amt == 0 || amt == "")
									errorList.push("Please enter Amount Sr No."
											+ " " + level);

								if (PaymentTermsCode == "AMT") {
									totalAmt = parseFloat(totalAmt)
											+ parseFloat(amt);
								} else if (PaymentTermsCode == "PER") {
									var amount = (parseFloat(ContractAmount) * parseFloat(amt)) / 100;
									totalAmt = totalAmt + amount;
								}

								var installmentsDate = $.trim($(
										"#installmentsDate" + i).val());
								if (installmentsDate == 0
										|| installmentsDate == "") {
									errcount++;
									errorList
											.push("Please enter Security Deposit Sr No."
													+ " " + level);
								}
							});
			if (errcount == 0) {
				for (var i = 0; i < count; i++) {
					var idate = new Date($("#installmentsDate" + i).val());
					for (var j = i + 1; j < count; j++) {
						var jdate = new Date($("#installmentsDate" + j).val());
						if (idate >= jdate) {
							errorList
									.push("Due Date of Sr.No. "
											+ (j + 1)
											+ " must be greater then Due Date of Sr.No."
											+ (i + 1));
						}
					}
				}
			}
			if (!id_noa == 0 && !id_noa == "") {
				if (totalAmt != ContractAmount) {
					errorList
							.push("Total of Installments Amount and Contract Amount is Not Match");
				}
			}
		}
	}

	$('.appendableTermConClass')
			.each(
					function(i) {
						var level = i + 1;
						var termCon = $.trim($("#termCon" + i).val());
						if (termCon == 0 || termCon == "") {
							errorList
									.push(getLocalMessage("Please Enter Terms and Conditions For Sr No."
											+ " " + level));
						}
					});

	if (errorList.length > 0) {
		showRLValidation(errorList);
		return false;
	}

	var url = 'ContractAgreement.html?AddPartyDetails';
	var requestData = $.param($('#ContractAgreement').serializeArray());
	var response = __doAjaxRequest(url, 'post', requestData, false, 'html');
	$('.content').removeClass('ajaxloader');
	$(divName).html(response);
}
// End

function showRLValidation(errorList) {
	var errMsg = '<button type="button" class="close" onclick="closeOutErrBox()" aria-label="Close"><span aria-hidden="true">&times;</span></button>';
	errMsg += '<ul>';
	$.each(errorList, function(index) {
		errMsg += '<li><i class="fa fa-exclamation-circle"></i>&nbsp;'
				+ errorList[index] + '</li>';
	});

	errMsg += '</ul>';
	$('html,body').animate({
		scrollTop : 0
	}, 'slow');
	$('.error-div').html(errMsg);
	$(".error-div").show();
	$('html,body').animate({
		scrollTop : 0
	}, 'slow');
	return false;
}

function checkTenderDate() {
	var resolutionDate = $("#resolutionDate").val();
	if (resolutionDate == '') {
		showAlertBoxFoTenderDate();
	}
}

function checkFromDate() {
	var tenderDate = $("#tenderDate").val();
	var resolutionDate = $("#resolutionDate").val();
	if (resolutionDate == '' || tenderDate == '') {
		showAlertBoxForFromDate();
	}
}

function checkToDate() {
	var tenderDate = $("#tenderDate").val();
	var resolutionDate = $("#resolutionDate").val();
	var fromDate = $("#contractFromDate").val();

	if (resolutionDate == '' || tenderDate == '' || fromDate == '') {
		showAlertBoxForToDate();
	}
}

function checkInstallDate() {
	var tenderDate = $("#tenderDate").val();
	var resolutionDate = $("#resolutionDate").val();
	var fromDate = $("#contractFromDate").val();
	var toDate = $("#contractToDate").val();
	if (resolutionDate == '' || tenderDate == '' || fromDate == ''
			|| toDate == '') {
		showAlertBoxForInstallDate();
		return false;
	}
	return true;
}
function back(type) {
	if (type == '') {
		value = "ContractAgreement.html";
	} else if (type == 'ren') {
		value = "ContractRenewalEntry.html";
	} else if (type == 'WMS') {
		
		var divName = '.content-page';
		var url = "WmsProjectMaster.html?showProjectCurrentForm";
		var requestData = {};
		var ajaxResponse = __doAjaxRequest(url, 'POST', requestData, false,
				'html');
		$(divName).removeClass('ajaxloader');
		$(divName).html(ajaxResponse);
		prepareTags();
		return false;
	} else if (type == 'WOG') {
		
		var divName = '.content-page';
		var url = "WorkOrderGeneration.html?showWorkOrderCurrentForm";
		var requestData = {};
		var ajaxResponse = __doAjaxRequest(url, 'POST', requestData, false,
				'html');
		$(divName).removeClass('ajaxloader');
		$(divName).html(ajaxResponse);
		prepareTags();
		return false;
	} else {
		value = "EstateContractMapping.html";
	}
	$("#postMethodForm").prop('action', '');
	$("#postMethodForm").prop('action', value);
	$("#postMethodForm").submit();
}

function showAlertBoxFoTenderDate() {
	var errMsgDiv = '.msg-dialog-box';
	var message = '';
	var cls = 'Ok';

	message += '<h4 class=\"text-center text-blue-2 padding-10\">Please select Resolution Date first</h4>';
	message += '<div class=\'text-center padding-bottom-10\'>'
			+ '<input type=\'button\' value=\'' + cls
			+ '\'  id=\'btnNo\' class=\'btn btn-blue-2 \'    '
			+ ' onclick="closeAlertForm()"/>' + '</div>';

	$(errMsgDiv).addClass('ok-msg').removeClass('warn-msg');
	$(errMsgDiv).html(message);
	$('#tenderDate').val("");
	$(errMsgDiv).show();
	showModalBox(errMsgDiv);
}

function showAlertBoxForFromDate() {
	var errMsgDiv = '.msg-dialog-box';
	var message = '';
	var cls = 'Ok';

	message += '<h4 class=\"text-center text-blue-2 padding-10\">Please select Tender Date and Resolution Date first</h4>';
	message += '<div class=\'text-center padding-bottom-10\'>'
			+ '<input type=\'button\' value=\'' + cls
			+ '\'  id=\'btnNo\' class=\'btn btn-blue-2 \'    '
			+ ' onclick="closeAlertForm()"/>' + '</div>';

	$(errMsgDiv).addClass('ok-msg').removeClass('warn-msg');
	$(errMsgDiv).html(message);
	$('#contractFromDate').val("");
	$(errMsgDiv).show();
	showModalBox(errMsgDiv);
}

function showAlertBoxForToDate() {
	
	var errMsgDiv = '.msg-dialog-box';
	var message = '';
	var cls = 'Ok';

	message += '<h4 class=\"text-center text-blue-2 padding-10\">Please select Tender Date, Resolution Date and From Date first</h4>';
	message += '<div class=\'text-center padding-bottom-10\'>'
			+ '<input type=\'button\' value=\'' + cls
			+ '\'  id=\'btnNo\' class=\'btn btn-blue-2 \'    '
			+ ' onclick="closeAlertForm()"/>' + '</div>';

	$(errMsgDiv).addClass('ok-msg').removeClass('warn-msg');
	$(errMsgDiv).html(message);
	$('#contractToDate').val("");
	$('#contToPeriod').val("");
	$(errMsgDiv).show();
	showModalBox(errMsgDiv);
}

function showAlertBoxForInstallDate() {
	var errMsgDiv = '.msg-dialog-box';
	var message = '';
	var cls = 'Ok';

	message += '<h4 class=\"text-center text-blue-2 padding-10\">Please select Tender Date, Resolution Date,From Date and To Date first</h4>';
	message += '<div class=\'text-center padding-bottom-10\'>'
			+ '<input type=\'button\' value=\'' + cls
			+ '\'  id=\'btnNo\' class=\'btn btn-blue-2 \'    '
			+ ' onclick="closeAlertForm()"/>' + '</div>';

	$(errMsgDiv).addClass('ok-msg').removeClass('warn-msg');
	$(errMsgDiv).html(message);
	$('#id_noa').val('');
	$(errMsgDiv).show();
	showModalBox(errMsgDiv);
}

function closeAlertForm() {
	var childDivName = '.child-popup-dialog';
	$(childDivName).hide();
	$(childDivName).empty();
	disposeModalBox();
	$.fancybox.close();
}

function callbackOtherTask() {
	// alert("Callback called");
}

function getTenderDetails() {
	
	var url = "ContractAgreement.html?getVenderNameOnVenderType";
	var errorList = [];
	var divName = '.content-page';
	var tndDeptCode = $("#tndDept").val();
	var loaNo = $("#loaNo").val();
	var agreementDate = $("#AgreementDate").val();
	if (tndDeptCode == null || tndDeptCode == '') {
		errorList.push(getLocalMessage('Please Select Tender Department'));
		displayErrorsOnPage(errorList);
		return false;
	}
	if (loaNo == null || loaNo == '') {
		errorList.push(getLocalMessage('Please Enter LOA Number'));
		displayErrorsOnPage(errorList);
		return false;
	}
	var status = checkLoaNo(loaNo);
	if (status != null && status != "") {
		errorList.push(getLocalMessage('LOA Number Already Present'));
	} else {
		if (agreementDate == 0 || agreementDate == "")
			errorList.push("Please select Agreement Date");

		if (tndDeptCode == null || tndDeptCode == '') {
			errorList.push(getLocalMessage('Please Select Tender Department'));
		}
		if (loaNo == null || loaNo == '') {
			errorList.push(getLocalMessage('Please Enter LOA Number'));
		}
		if (errorList.length == 0) {

			var divName = formDivName;
			var requestData = {
				"tndDeptCode" : tndDeptCode,
				"loaNo" : loaNo,
				"agreementDate" : agreementDate
			}
			var response = __doAjaxRequest(
					'ContractAgreement.html?getTenderDetails', 'post',
					requestData, false, 'json');

			if (response.contRsoDate != null) {
				$("#loaNo").val(response.loaNo);

				$("#resulationNo").val(response.contRsoNo);

				$("#resolutionDate")
						.val(getFormattedDate(response.contRsoDate));
				$("#TenderNo").val(response.contTndNo);
				$("#ContractType").val(response.contType);
				$("#tenderDate").val(getFormattedDate(response.contTndDate));
				$("#resulationNo").prop("disabled", true);
				$("#resolutionDate").prop("disabled", true);
				$("#TenderNo").prop("disabled", true);
				$("#tenderDate").prop("disabled", true);
				$("#ContractType").attr("disabled", true);
				var deptId = tndDeptCode;
				var taxData = "deptId=" + deptId;

				var json = __doAjaxRequest(
						'ContractAgreement.html?getAllTaxesBasedOnDept',
						'POST', taxData, false, 'json');
				$('#taxId option').remove();
				var optionsAsString = "<option value='0'>select Tax</option>";
				for (var j = 0; j < json.length; j++) {

					optionsAsString += "<option value='" + json[j].lookUpId
							+ "'>" + json[j].descLangFirst + "</option>";
				}
				$('#taxId').append(optionsAsString);

			} else {
				errorList.push(getLocalMessage('No Data Found'));
				var ajaxResponse = __doAjaxRequest(
						'ContractAgreement.html?form', 'POST', {}, false,
						'html');
				$('.content').html(ajaxResponse);
			}
		} else {
			errorList.push(getLocalMessage('No Records Found'));
			displayErrorsOnPage(errorList);
		}
	}
	if (errorList.length != 0) {
		displayErrorsOnPage(errorList);
	}
}
function checkLoaNo(loaNo) {
	var checkUrl = "ContractAgreement.html?validateLoaNo";
	var postdata = "loaNo=" + loaNo;
	var returnData = __doAjaxRequest(checkUrl, 'POST', postdata, '', '');
	return returnData;
}

function getFormattedDate(time) {
	
	var formattedDate = new Date(time);
	var twoDigitMonth = formattedDate.getMonth() + 1;
	var twoDigitDate = formattedDate.getDate() + "";
	if (twoDigitDate.length == 1)
		twoDigitDate = "0" + twoDigitDate;
	if (twoDigitMonth < 10) {
		twoDigitMonth = '0' + twoDigitMonth;
	}
	return twoDigitDate + "/" + twoDigitMonth + "/"
			+ formattedDate.getFullYear();
}

function getPartyDetails() {
	var divName = formDivName;
	var url = 'ContractAgreement.html?viewPartyDetails';
	var requestData = $.param($('#ContractAgreement').serializeArray());
	var response = __doAjaxRequest(url, 'post', requestData, false, 'html');
	$('.content').removeClass('ajaxloader');
	$(divName).html(response);
}

$('#contToPeriod').blur(function() {
	
	var contToPeriod = $('#contToPeriod').val();
	if ($("#contractFromDate").val() == '') {
		checkToDate();
		
	} else {
		if(contToPeriod != ''){
			var dateParts = $("#contractFromDate").val().split("/");

			var fromDate = new Date(dateParts[2], dateParts[1] - 1, dateParts[0]); 
			fromDate.setDate(fromDate.getDate() + parseInt(contToPeriod));

			$("#contractToDate").val(formatDate(new Date(fromDate)));
			$(".Insdatepicker").datepicker("option", "maxDate", fromDate);
			checkToDate();
		}
		
	}

});

function formatDate(date) {
	var d = new Date(date), month = '' + (d.getMonth() + 1), day = ''
			+ d.getDate(), year = d.getFullYear();

	if (month.length < 2)
		month = '0' + month;
	if (day.length < 2)
		day = '0' + day;

	return [ day, month, year ].join('/');
}

function showAlertBoxForContractType() {
	
	var errMsgDiv = '.msg-dialog-box';
	var message = '';
	var cls = 'Ok';

	message += '<h4 class=\"text-center text-blue-2 padding-10\">Please select Agreement Type</h4>';
	message += '<div class=\'text-center padding-bottom-10\'>'
			+ '<input type=\'button\' value=\'' + cls
			+ '\'  id=\'btnNo\' class=\'btn btn-blue-2 \'    '
			+ ' onclick="closeAlertForm()"/>' + '</div>';

	$(errMsgDiv).addClass('ok-msg').removeClass('warn-msg');
	$(errMsgDiv).html(message);
	$("input[name='contractMastDTO.contMode']").removeAttr('checked'); 
	$(errMsgDiv).show();
	showModalBox(errMsgDiv);
}

function clearInput(obj){
	
	$(obj).val('');
	
}
