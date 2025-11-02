$(document)
		.ready(
				function() {

					$('#csCcnCategory1').find(
							'option[code!="NR"][code!="R"][value!="0"]')
							.remove();
					$("#csTrmGroup1 option[code='NR']").remove();
					$("#csTrmGroup1 option[code='R']").remove();
					$("#csTrmGroup1 option[code='I']").remove();

					if ($('#csCcnCategory1 option:selected').attr('code') == "NR"
							&& $('#csTrmGroup1 option:selected').attr('code') == "NR") {
						$('#section394').show();
						$('#prior').hide();
					} else {
						$('#section394').hide();
						$("#Yes").prop("checked", false);
						$("#No").prop("checked", false);
						$('#prior').show();
					}

					$("#csCcnCategory1")
							.change(
									function(e) {
										if ($('#csCcnCategory1 option:selected')
												.attr('code') == "NR") {
											$("#csTrmGroup1 option[code='NR']")
													.attr("selected",
															"selected");
											$('#csTrmGroup1')
													.val(
															$('#csTrmGroup1')
																	.find(
																			'option[code="C"]')
																	.val());
										} else if ($(
												'#csCcnCategory1 option:selected')
												.attr('code') == "R") {
											$("#csTrmGroup1 option[code='R']")
													.attr("selected",
															"selected");
											$('#csTrmGroup1').val(
													$('#csTrmGroup1').find(
															'option[code="D"]')
															.val());
										}
										if ($('#csCcnCategory1 option:selected')
												.attr('code') == "NR"
												&& $(
														'#csTrmGroup1 option:selected')
														.attr('code') == "C") {
											$('#section394').show();
											$('#prior').hide();
										} else {
											$('#section394').hide();
											$("#Yes").prop("checked", false);
											$("#No").prop("checked", false);
											 $('#prior').show();
										}

									});
					$("#csTrmGroup1")
							.change(
									function(e) {
										if ($('#csTrmGroup1 option:selected')
												.attr('code') == "C") {
											$(
													"#csCcnCategory1 option[code='NR']")
													.attr("selected",
															"selected");
											$('#csCcnCategory1')
													.val(
															$('#csCcnCategory1')
																	.find(
																			'option[code="NR"]')
																	.val());
										}
										if ($('#csTrmGroup1 option:selected')
												.attr('code') == "D") {
											$(
													"#csCcnCategory1 option[code='R']")
													.attr("selected",
															"selected");
											$('#csCcnCategory1').val(
													$('#csCcnCategory1').find(
															'option[code="R"]')
															.val());
										}
										if ($('#csCcnCategory1 option:selected')
												.attr('code') == "NR"
												&& $(
														'#csTrmGroup1 option:selected')
														.attr('code') == "C") {
											$('#section394').show();
											$('#prior').hide();
										} else {
											$('#section394').hide();
											$("#Yes").prop("checked", false);
											$("#No").prop("checked", false);
											$('#prior').show();
										}
									});

					var plumberNumber = $(
							"input[name='reqDTO.isULBRegisterd']:checked")
							.val();
					if (plumberNumber === 'Y') {
						/* $("#plumberName").val("0"); */
						/* $("#plumberName").prop("disabled",true).data('rule-required',false); */
						$("#plumberContactNo").val("");
						$("#plumberEmailId").val("");
						$("#plumName").val('');
						$(".govt").show();
					} else {
						$("#plumberName").prop("disabled", false).data(
								'rule-required', true);
						$(".govt").hide();
						$(".prvt").show();
					}

					$('#frmNewWaterForm').validate({
						onkeyup : function(element) {
							this.element(element);
							console.log('onkeyup fired');
						},
						onfocusout : function(element) {
							this.element(element);
							console.log('onfocusout fired');
						}
					});

					$("#povertyLineId").addClass("changeParameterClass");
					$(".changeParameterClass").change(function(e) {
						var valueAfterData = $(this).val();
						var id = $(this).attr("id");
						if ($('#free').val() != "O") {
							$('#divSubmit').hide();
							$('#chekListChargeId').show();
							clearCheckListAndCharges(id, valueAfterData);
							// getChecklistAndCharges(this);
						}

					});
					$(".changeParameter").keyup(function(e) {
						var valueAfterData = $(this).val();
						var id = $(this).attr("id");
						if ($('#free').val() != "O") {
							$('#divSubmit').hide();
							$('#chekListChargeId').show();
							clearCheckListAndCharges(id, valueAfterData);
						}

					});

					var dateFields = $('.Moredatepicker');
					dateFields.each(function() {
						var fieldValue = $(this).val();
						if (fieldValue.length > 10) {
							$(this).val(fieldValue.substr(0, 10));
						}
					});

					$("#fromtoperiod").hide();
					$("#numberofday").hide();
					var propchecked = $('#ExistingProperty').is(':checked');
					if (propchecked) {
						$("#propertyNo").prop("readonly", false).data(
								'rule-required', true);
					} else {
						$("#propertyNo").val("");
						$("#propertyOutstanding").val("");
						$("#propertyNo").prop("readonly", true).data(
								'rule-required', false);
					}
					$("#chargesDiv").hide();
					if ($("#typeOfApplication").val() == 'T') {

						$("#fromtoperiod").show();
						$("#numberofday").show();

					} else {
						$("#fromdate").val("");
						$("#todate").val("");
						$("#fromtoperiod").hide();
						$("#numberofday").hide();
					}

					if ($('#free').val() == 'Y' || $('#free').val() == 'N') {
						$('#divSubmit').show();
						$('#chekListChargeId').hide();
					}

					if ($('#free').val() == 'O') {
						$('#divSubmit').hide();
						$('#chekListChargeId').show();
					}
					/* $("#consumerDiv").hide(); */

					if ($('#povertyLineId').val() == 'N') {
						$("#bpldiv").hide();
					}
					if ($('#povertyLineId').val() == 'Y') {
						$("#bpldiv").show();
						$("#bplNo").data('rule-required', true);
					} else {
						$("#bpldiv").hide();
						$("#bplNo").data('rule-required', false);
					}

					$("input[name='reqDTO.isULBRegisterd']").click(
							function() {
								if ($(this).attr('value') == 'Y') {
									/* $("#plumberName").val("0"); */
									/* $("#plumberName").prop("disabled",true).data('rule-required',false); */
									$("#plumberContactNo").val("");
									$("#plumberEmailId").val("");
									$("#plumName").val('');
									$(".govt").show();
								} else if ($(this).attr('value') == 'N') {
									/* $("#plumberName").val("0"); */
									$("#plumberName").prop("disabled", false)
											.data('rule-required', true);
									$(".govt").hide();
									$(".prvt").show();
								} else {
									$("#plumberContactNo").val("");
									$("#plumberEmailId").val("");
									/* $("#plumberName").val("0"); */
									$("#plumberName").prop("disabled", true)
											.data('rule-required', false);
								}
							});

					$("#billing").click(function() {
						var chk = $('#billing').is(':checked');
						if (chk) {

							$("#hideBillingDetails").hide();
							$('#hiddenBillingSame').val("Y");
							$("#billingAreaName").data('rule-required', false);
							$("#billingPinCode").data('rule-required', false);

						} else {
							$('#hiddenBillingSame').val("N")
							$("#hideBillingDetails").show();
							$("#billingAreaName").data('rule-required', true);
							$("#billingPinCode").data('rule-required', true);
						}

					});

					$("#ExistingProperty").click(
							function() {
								var checked = $('#ExistingProperty').is(
										':checked');
								if (checked) {
									$("#propertyNo").prop("readonly", false)
											.data('rule-required', true);
								} else {
									$("#propertyNo").val("");
									$("#propertyOutstanding").val("");
									$("#propertyNo").prop("readonly", true)
											.data('rule-required', false);
								}
							});

					$("#ExistingConnection").click(function() {
						var checked = $('#ExistingConnection').is(':checked');
						if (checked) {
							$("#consumerNo").prop("readonly", false);
							$("#deleteConnection").removeClass("disabled");
							$("#addConnection").removeClass("disabled");
							/* $("#consumerDiv").show(); */
							$("#tbl2").show();
							$("#consumerNo0").data('rule-required', true);
						} else {
							$("#consumerNo0").val("");
							$("#connectionSize0").val("");
							$("#noOfTaps0").val("");
							$("#connectionSize").prop("disabled", false);
							$("#noOfTaps").prop("readonly", false);
							$("#consumerNo").prop("readonly", true);
							$("#deleteConnection").addClass("disabled");
							$("#addConnection").addClass("disabled");
							var cnt = $('#tbl2 tr').length - 1;
							while (cnt > 1) {
								$('#tbl2 tr:last-child').remove();
								cnt--;
							}
							/* $("#consumerDiv").hide(); */
							$("#tbl2").hide();
							$("#consumerNo0").data('rule-required', false);
						}
					});
					$("#typeOfApplication").change(function(e) {

						if ($("#typeOfApplication").val() == 'T') {
							$("#fromtoperiod").show();
							$("#numberofday").show();
							$("#fromdate").data('rule-required', true);
							$("#todate").data('rule-required', true);
						} else {
							$("#fromdate").val("");
							$("#todate").val("");
							$("#fromtoperiod").hide();
							$("#numberofday").hide();
							$("#fromdate").data('rule-required', false);
							$("#todate").data('rule-required', false);
						}
					});

					$("#povertyLineId").change(function(e) {

						if ($("#povertyLineId").val() == 'Y') {
							$("#bpldiv").show();
							$("#bplNo").data('rule-required', true);
						} else {
							$("#bpldiv").hide();
							$("#bplNo").data('rule-required', false);
						}
					});

					$(".datepicker").datepicker({
						dateFormat : 'dd/mm/yy',
						changeMonth : true,
						changeYear : true
					});
					$(".Moredatepicker").datepicker({
						dateFormat : 'dd/mm/yy',
						changeMonth : true,
						changeYear : true,
						minDate : '0',
					});

					$("#resetform").click(function() {
						this.form.reset();
						resetWaterForm();
						resetOtherFields();
					});

					var chkConsumer = $('#isConsumer').is(':checked');
					if (chkConsumer) {

						$("#hideConsumerDetails").hide();
						$("#cbillingAreaName").data('rule-required', false);
						$("#cbillingPinCode").data('rule-required', false);
					} else {

						$("#hideConsumerDetails").show();
						$("#cbillingAreaName").data('rule-required', true);
						$("#cbillingPinCode").data('rule-required', true);
					}

					$("#isConsumer").click(
							function() {

								var chkConsumer = $('#isConsumer').is(
										':checked');
								if (chkConsumer) {
									$('#hiddenConsumerSame').val("Y");
									$("#hideConsumerDetails").hide();
									$("#cbillingAreaName").data(
											'rule-required', false);
									$("#cbillingPinCode").data('rule-required',
											false);

								} else {
									$('#hiddenConsumerSame').val("N");
									$("#hideConsumerDetails").show();
									$("#cbillingAreaName").data(
											'rule-required', true);
									$("#cbillingPinCode").data('rule-required',
											true);
								}

							});

					showHideGroupCategory();
					/*
					 $("#prior2001Conn").change(function(e) {
						 $("#prior2001Conn").val("Y")
					  });
					 
					 $("#after2001Conn").change(function(e) {
						 $("#after2001Conn").val("N")
					  });*/
					 

				});



function validateMember() {

	var section = $("input[name='csmrInfo.csReason']:checked").val();
	if (section === 'Y') {
		if ($('#tbl1 tr').size() > 2) {
			var msg = "Only one member is allowed";
			showErrormsgboxTitle(msg);
		}
	}
}

function saveWaterForm(element) {
	/*
	 * if($('#accept').is(':checked')){
	 */
	if ($("input:radio[name='offlineDTO.onlineOfflineCheck']").filter(
			":checked").val() == 'N'
			|| $("input:radio[name='offlineDTO.onlineOfflineCheck']").filter(
					":checked").val() == 'P') {
		return saveOrUpdateForm(
				element,
				"Your application for new Water connection saved successfully!",
				'NewWaterConnectionForm.html?printChallan',
				'SaveAndViewApplication');
	} else if ($("input:radio[name='offlineDTO.onlineOfflineCheck']").filter(
			":checked").val() == 'Y') {
		return saveOrUpdateForm(
				element,
				"Your application for new Water connection saved successfully!",
				'NewWaterConnectionFormSlum.html?redirectToPay',
				'SaveAndViewApplication');
	} else {
		return saveOrUpdateForm(
				element,
				"Your application for new Water connection saved successfully!",
				'AdminHome.html', 'SaveAndViewApplication');
	}
	/*
	 * }else{ showErrormsgboxTitle("Please accept terms and conditions"); }
	 */
}

function showViewFormJsp(element) {

	var formName = "frmNewWaterForm";
	var theForm = '#' + formName;
	var requestData = {};
	requestData = __serializeForm(theForm);
	var URL = 'NewWaterConnectionFormSlum.html?ShowViewForm';
	var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
	var divName = '#validationDiv';
	$(divName).removeClass('ajaxloader');
	$(divName).html(returnData);
	$(divName).show();
	$.fancybox.close();

}

function editApplicationForm(element) {
	var requestData = {};
	var URL = 'NewWaterConnectionFormSlum.html?EditApplicationForm';
	var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
	var divName = '#validationDiv';
	$(divName).removeClass('ajaxloader');
	$(divName).html(returnData);
	$(divName).show();
}

function continueForPayment(element) {
	if ($("#onlineOfflinePay").val() == 'N'
			|| $("#onlineOfflinePay").val() == 'P') {
		window.open('NewWaterConnectionFormSlum.html?PrintReport', '_blank');
	} else if ($("#onlineOfflinePay").val() == 'Y') {
		closebox("", "NewWaterConnectionFormSlum.html?redirectToPay");
	}
}

function removeRow(cnt) {

	/* $('#tbl1 tr:#tr'+cnt).remove(); */

	if ($('#tbl1 tr').size() > 2) {
		$("#tr" + cnt).remove();
		var data = {
			"deletedRow" : cnt
		};
		var URL = 'NewWaterConnectionFormSlum.html?deletedAdditionalOwnr';
		var returnData = __doAjaxRequest(URL, 'POST', data, false);
		reorderOwner();
		cnt--;
	} else {
		var msg = "can not remove";
		showErrormsgboxTitle(msg);
	}
}
function removeConnection(cntConnection) {
	/* $('#tbl2 tr:last-child').remove(); */
	if ($('#tbl2 tr').size() > 2) {

		$("#row" + cntConnection).remove();
		var data = {
			"deletedRow" : cntConnection
		};
		var URL = 'NewWaterConnectionFormSlum.html?deletedLinkCCnRow';
		var returnData = __doAjaxRequest(URL, 'POST', data, false);

		reorderConnection();
		cntConnection--;

	} else {
		var msg = "can not remove";
		showErrormsgboxTitle(msg);
	}

}

function reorderConnection() {
	$('.appendableClass')
			.each(
					function(i) {

						// Ids
						$(this).find("input:text:eq(0)").attr("id",
								"SrNo" + (i));
						$(this).find("input:text:eq(1)").attr("id",
								"consumerNo" + (i));
						$(this).find("input:text:eq(2)").attr("id",
								"secretory" + (i));
						$(this).find("input:text:eq(3)").attr("id",
								"caseNo" + (i));
						$(this).find("input:text:eq(4)").attr("id",
								"folioNo" + (i));
						$(this).find("input:text:eq(5)").attr("id",
								"ccnStatus" + (i));
						$(this).find("input:text:eq(6)")
								.attr("id", "act" + (i));
						$(this).find("input:text:eq(7)").attr("id",
								"rate" + (i));
						$(this).find("input:text:eq(8)").attr("id",
								"osBill" + (i));
						$(this).find("input:text:eq(9)").attr("id",
								"metersize" + (i));
						$(this).find("input:text:eq(10)").attr("id",
								"ccnSize" + (i));
						$(this).find("input:text:eq(11)").attr("id",
								"billdate" + (i));
						$(this).find("input:text:eq(12)").attr("id",
								"fileStatus" + (i));

						$(this).closest("tr").attr("id", "row" + (i));
						// names
						$(this).find("input:text:eq(1)").attr("name",
								"linkDetails[" + (i) + "].lcOldccn");

						$(this).find("#deleteConnection").attr("onclick",
								"removeConnection(" + (i) + ")");
					});

}

function reorderOwner() {
	$('.ownerClass')
			.each(
					function(i) {
						// Ids
						$(this).find("input:text:eq(0)").attr("id",
								"ownerFName" + (i));
						$(this).find("input:text:eq(1)").attr("id",
								"ownerMName" + (i));
						$(this).find("input:text:eq(2)").attr("id",
								"ownerLName" + (i));
						$(this).find("input:text:eq(3)").attr("id",
								"caoEligibleDoc" + (i));
						$(this).find("input:text:eq(4)").attr("id",
								"caoAddEligibleDoc" + (i));
						$(this).find("select:eq(0)").attr("id",
								"ownerTitle" + (i));
						$(this).find("select:eq(1)").attr("id",
								"caoEligible" + (i));
						$(this).find("select:eq(2)").attr("id",
								"caoAddEligible" + (i));
						$(this).closest("tr").attr("id", "tr" + (i));
						// names
						$(this).find("input:text:eq(0)").attr(
								"name",
								"csmrInfo.ownerList[" + (i)
										+ "].ownerFirstName");
						$(this).find("input:text:eq(1)").attr(
								"name",
								"csmrInfo.ownerList[" + (i)
										+ "].ownerMiddleName");
						$(this).find("input:text:eq(2)")
								.attr(
										"name",
										"csmrInfo.ownerList[" + (i)
												+ "].ownerLastName");
						$(this).find("input:text:eq(3)").attr(
								"name",
								"csmrInfo.ownerList[" + (i)
										+ "].caoEligibleDoc");
						$(this).find("input:text:eq(4)").attr(
								"name",
								"csmrInfo.ownerList[" + (i)
										+ "].caoAddEligibleDoc");
						$(this).find("select:eq(0)").attr("name",
								"csmrInfo.ownerList[" + (i) + "].ownerTitle");
						$(this).find("select:eq(1)").attr("name",
								"csmrInfo.ownerList[" + (i) + "].caoEligible");
						$(this).find("select:eq(2)").attr(
								"name",
								"csmrInfo.ownerList[" + (i)
										+ "].caoAddEligible");
						$(this).find("#deleteOwner").attr("onclick",
								"removeRow(" + (i) + ")");
					});
}

function getChecklistAndCharges(element) {
	var errorList = [];
	var flag = false;
	var notError = true;
	if ($("#frmNewWaterForm").valid()) {
		$("#applicantTitle").prop("disabled", false);
		$("#firstName").prop("disabled", false);
		$("#middleName").prop("disabled", false);
		$("#lastName").prop("disabled", false);
		$("#mobileNo").prop("disabled", false);
		$("#emailId").prop("disabled", false);
		$("#gender").prop("disabled", false);

	}
	
	if ($('#csCcnCategory1 option:selected').attr('code') == "R"){
		if( $("input[name='prior2001Conn']:checked").val() == undefined ||  $("input[name='prior2001Conn']:checked").val()  == ""){
			errorList.push(getLocalMessage("Please select Prior/After 2001"));
		}
	}
	if ($('#groupCategory option:selected').attr('code') != "PRIVATE") {
		var regexPattern = /^\d{10}$/;
		var mobNo = $("#authContactNo").val();
		if (mobNo == '') {
			errorList.push(getLocalMessage("Please Enter Contact No."));
		} else if (!regexPattern.test(mobNo) && mobNo != '') {
			errorList.push(getLocalMessage("Please Enter valid Contact No."));
		}
		if ($("#authName").val() == "") {
			errorList.push(getLocalMessage("Please Enter Authority Name"));
		}
		var regexPattern = /\S+@\S+\.\S+/;
		var emailId = $("#authEmailId").val();
		if (emailId == '') {
			errorList.push(getLocalMessage("Please Enter Email Id"));
		} else if (!regexPattern.test(emailId) && emailId != '') {
			errorList.push(getLocalMessage("Please Enter valid Email Id"));
		}

		if (errorList.length > 0) {
			$("#errorDiv").show();
			displayErrorsOnPage(errorList);
			notError = false;
		}
	}
	if (notError) {
		var formName = findClosestElementId(element, 'form');
		var theForm = '#' + formName;
		var requestData = {};
		requestData = __serializeForm(theForm);
		var URL = 'NewWaterConnectionFormSlum.html?getCheckListAndCharges';
		/* var returnData =__doAjaxRequest(URL,'POST',requestData, false); */
		var returnData = __doAjaxRequestValidationAccor(element, URL, 'POST',
				requestData, false, 'html');

		if (returnData) {
			var divName = '#validationDiv';
			$(divName).removeClass('ajaxloader');
			$(divName).html(returnData);
			$(divName).show();
			var free = $('#free').val();
			if (free == 'N' || free == 'Y') {
				// $("#applicantDetails").show();
				$('#chekListChargeId').hide();
				$('a[href$="#Applicant"]').addClass('collapsed');
				$('#Applicant').removeClass('in');
			} else {
				$('#chekListChargeId').show();
				// $("#applicantDetails").hide();
				$('.required-control').next().children().addClass(
						'mandColorClass');
			}

		}
	}
}

function resetWaterForm() {
	$('input[type=text]').val('');
	$(".alert-danger").hide();
	$("#frmNewWaterForm").validate().resetForm();
}
function clearCheckListAndCharges(id, value) {

	var URL = 'NewWaterConnectionFormSlum.html?clearCheckListAndCharges';
	var returnData = __doAjaxRequest(URL, 'POST', '', false);
	var divName = '#validationDiv';
	$(divName).removeClass('ajaxloader');
	$(divName).html(returnData);
	$(divName).show();
	$("#" + id).val(value);
	if (id == 'trmGroup1') {
		$("#trmGroup1").val("0");
		$("#trmGroup2").val("0");
		$("#trmGroup3").val("0");
		$("#trmGroup4").val("0");
	}
	if (id == 'trmGroup2') {
		$("#" + id).val("0");
		$("#trmGroup1").val("0");
	}

}

function showPlumberDetails() {

	var plumid = $("#plumberName").val();
	if (plumid != '' && plumid > 0) {
		var requestData = {
			"plumberId" : plumid
		};
		var URL = 'NewWaterConnectionForm.html?fetchPlumberData';
		var returnData = __doAjaxRequest(URL, 'POST', requestData, false,
				'json');
		$.each(returnData, function(key, value) {
			$("#plumberContactNo").val(key);
			$("#plumberEmailId").val(value);
		});
	}
}

function showHideGroupCategory() {
	if ($('#groupCategory option:selected').attr('code') == "PRIVATE") {
		$("#NotRegister").prop("checked", true);
		/*$("#plumberName").val("0");*/
		$("#plumberName").prop("disabled", false).data('rule-required', true);
		$(".govt").hide();
		$(".prvt").show();
		$("#NotRegister").attr("readOnly", "true");
	} else {
		$("#ULBRegister").prop("checked", true);
		/*$("#plumberName").val("0");*/
		/*$("#plumberName").prop("disabled", true).data('rule-required', false);*/
		$("#plumberContactNo").val("");
		$("#plumberEmailId").val("");
		$("#plumName").val('');
		$(".govt").show();
		$("#NotRegister").attr("readOnly", "true");
	}
}

function hideShowMandatoryField(){
	var nomType = $("input[name='prior2001Conn']:checked").val();
	if(nomType=='Y'){
		$("#eligibilityId").addClass( "required-control");
		$("#eligibilityDocId").addClass( "required-control");
	}else if(nomType=='N'){
		$("#eligibilityId").removeClass( "required-control");
		$("#eligibilityDocId").removeClass( "required-control");
	}else{
		/*$("input[name='prior2001Conn']").attr("value",'Y');*/
		$("#eligibilityId").addClass( "required-control");
		$("#eligibilityDocId").addClass( "required-control");
	}
}


function getReceiptData(){
	var idnNumber = $("#idnNumber").val();
	var receiptId = $("#receiptId").val();	
	if(idnNumber !="" && receiptId !=""){
		var URL = 'NewWaterConnectionFormSlum.html?checkOldScrutinyFeesPaid';
		var requestData = {
				"idnNumber" : idnNumber,
				"receiptNo" : receiptId
		}
		
		var returnData = __doAjaxRequest(URL, 'POST', requestData, false, 'json');
		if(returnData == 'Y'){
			$('#free').val(returnData);
		}else{
			$("#idnNumber").val('');
			$("#receiptId").val('');	
		}
		
	}
}