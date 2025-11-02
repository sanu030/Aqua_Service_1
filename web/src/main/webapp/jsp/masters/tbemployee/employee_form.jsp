<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<%
	response.setContentType("text/html; charset=utf-8");
%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib uri="www.ABMFrameworkTag.org" prefix="frameworktag"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/mainet/jQueryMaskedInputPlugin.js"></script>
<script type="text/javascript" src="js/mainet/file-upload.js"></script>
<style>
.table-bordered .form-group {
	margin: 0;
}
</style>
<c:set var="langId" value="${userSession.languageId}" />
<script>
	var modelAttributeValue = '';
	//var regiMobNoTags = [];
	$(document)
			.ready(
					function() {

						/* 	var regisMobiNos= $("#regisMobiNos").val().split(',');
							$.each(regisMobiNos, function(index, value) {
								regiMobNoTags.push(value);
							});
							
							$(function() {
							$("#empmobno").autocomplete({
								highlightClass : "bold-text",
								source : regiMobNoTags
							});
						}); */

						$('#hiddenDeleteFlag').val('N');

						var end = new Date();
						$("#empDOB").datepicker({
							dateFormat : 'dd/mm/yy',
							changeMonth : true,
							changeYear : true,
							yearRange : "-200:+200",
							maxDate : new Date(end.getFullYear() - 18, 11, 31)
						});
						$("#toDateActive").datepicker({
							dateFormat : 'dd/mm/yy',
							changeMonth : true,
							changeYear : true,
							yearRange : "-200:+200",
							maxDate : new Date(end.getFullYear() + 50, 11, 31)
						});
						$('.error-div').hide();
						modelAttributeValue = '${errorvalue}';
						if (modelAttributeValue == 'N') {
							$('.error-div').hide();
						} else if (modelAttributeValue == 'Y') {
							$('.error-div').show();
						}

						$(".error-div ul").each(
								function() {
									var lines = $(this).html().split("<br>");
									$(this).html(
											'<li>' + lines.join("</li><li>")
													+ '</li>');
								});
						$('#file_list_0').hide();
						$('#uploadPreview').hide();
						$('#loginpass').hide();
						otherTask();

						if ($('#mode').val() == "N") {
							$('#editOriew').find('*').attr('disabled',
									'disabled').removeClass("mandClassColor");
							$('#employeeDetails input').prop('disabled', true);
							$('#employeeDetails select').prop('disabled', true);
							$('#employeeDetails textarea').prop('disabled',
									true);
							$('#employeeDetails checkbox').prop('disabled',
									true);
							$('#backBtn').prop('disabled', false);
							$("#reportingManager").prop('disabled', true);
						}
						
						if ($('#mode').val() == "Y") {
							//$("#empDOB").datepicker("destroy");

							// $('#editOriew').find('*').attr('disabled', 'disabled')
							//	.removeClass("mandClassColor");
							//$('#employeeDetails input').prop('disabled', true);
							//$('#employeeDetails select').prop('disabled', true);
							//$('#employeeDetails textarea').prop('disabled', true);
							//$('#employeeDetails checkbox').prop('disabled', true);
							//$('#backBtn').prop('disabled', false);
							//$("#reportingManager").prop('disabled', false);
							//$("#gmid").prop('disabled', false);

						}

						if ($('#mainFormMode').val() !== 'create') {

							if ($('#uwmsOwner').is(':checked')) {
								$('#uwmsOwnerOption').show();
							} else {
								$('#regOwner').prop('checked', false);
								$('#roomOwner').prop('checked', false);
								$('#outOwner').prop('checked', false);
								$('#netOwner').prop('checked', false);
								$('#uwmsOwnerOption').hide();
							}

						}
						/* if ($('#logindetailupdate').is(':checked')) {
								$('#loginpass').show();
							} else

							{
								$('#confirmnewpass').val('');
								$('#newpass').val('');
								$('#loginpass').hide();
							} */

						jQuery(function($) {
							$.mask.definitions['~'] = '[+-]';
							$('#empUidNo').mask('9999 9999 9999');

						});

						
						/* 	$('#logindetailupdate').click(function() {
								if ($(this).is(':checked')) {
									$('#loginpass').show();
									$('#confirmnewpass').val('');
									$('#newpass').val('');
								} else

								{
									$('#confirmnewpass').val('');
									$('#newpass').val('');
									$('#loginpass').hide();
								}
							}); */

						//	User Story #1524  changes for fetching location and designation 
						$("#deptId")
								.change(
										function() {
											
											var language = $
											{
												langId
											}
											;
											var deptId = $(this).val();
											$('#locationId').html('');
											$('#designId').html('');
											$("#counter").html('');
											$('#locationId')
													.append(
															$(
																	"<option></option>")
																	.attr(
																			"value",
																			"")
																	.text(
																			getLocalMessage('selectdropdown')));
											$('#designId')
													.append(
															$(
																	"<option></option>")
																	.attr(
																			"value",
																			"")
																	.text(
																			getLocalMessage('selectdropdown')));

											if (deptId > 0 && deptId != '') {
												var postdata = 'deptId='
														+ deptId;

												var json = __doAjaxRequest(
														'EmployeeMaster.html?locationList',
														'POST', postdata,
														false, 'json');

												var userJson = __doAjaxRequest(
														'EmployeeMaster.html?designationList',
														'POST', postdata,
														false, 'json');

												$
														.each(
																json,
																function(index,
																		value) {
																	if (value.locId != null) {
																		if (language == 1) {
																			$(
																					"#locationId")
																					.append(
																							$(
																									"<option></option>")
																									.attr(
																											"value",
																											value.locId)
																									.text(
																											value.locNameEng));
																		} else {
																			$(
																					"#locationId")
																					.append(
																							$(
																									"<option></option>")
																									.attr(
																											"value",
																											value.locId)
																									.text(
																											value.locNameReg));
																		}
																	}
																});

												$
														.each(
																userJson,
																function(index,
																		value) {
																	if (value.dsgid != null) {

																		if (language == 1) {
																			$(
																					"#designId")
																					.append(
																							$(
																									"<option></option>")
																									.attr(
																											"value",
																											value.dsgid)
																									.text(
																											value.dsgname));
																		} else {
																			$(
																					"#designId")
																					.append(
																							$(
																									"<option></option>")
																									.attr(
																											"value",
																											value.dsgid)
																									.text(
																											value.dsgdescription));
																			/* $("#desgSortCode").append($("<option></option>").attr("value",value.dsgid).text(value.dsgshortname)); */
																		}

																	}
																});
												$(".chosen-select-no-results")
														.trigger(
																"chosen:updated");
											}
										});
					});
	function otherTask() {
		var URL = 'EmployeeMaster.html?getUploadedImage';
		var data = {};

		var returnData = __doAjaxRequest(URL, 'post', data, false, 'json');
		$('#uploadPreview ul').empty();
		$('#file_list_0').hide();

		$('#isEmpPhotoDeleted').val("N");
		if (returnData != '' && returnData != null && returnData != 'null') {
			$('#uploadPreview ul')
					.append(
							'<li id="0_file_0_t"><img src="'+returnData+'" width="150" height="145" class="img-thumbnail"><a  href="#" onclick="showMsgConfirmBox();" id="0_file_0" title="Delete"><i class="fa fa-trash fa-lg text-danger btn-lg"></i></a></li>');
			$('#uploadPreview').show();
		} else {
			var modeVal = $('#mode').val();
			var imagePath = $('#hiddenEmpImagePath').val();
			if (modeVal == 'Y' && imagePath != "" && imagePath != null) {
				$('#uploadPreview ul')
						.append(
								'<li id="0_file_0_t"><img src="'+imagePath+'" width="150" height="145" class="img-thumbnail"><a  href="#" onclick="showMsgConfirmBox();" id="0_file_0" title="Delete"><i class="fa fa-trash fa-lg text-danger btn-lg"></i></a></li>');
				$('#uploadPreview').show();
			}
		}
	}

	function doFileDeletephoto(obj) {

		var url = '';

		$('#isEmpPhotoDeleted').val("Y");

		var formName = findClosestElementId(obj, 'form');
		var theForm = '#' + formName;
		url = 'EmployeeMaster.html?doFileDeletion';
		$('#uploadPreview').hide();

		$('#hiddenDeleteFlag').val('Y');
		if (!(($.browser.msie) && ($.browser.version == 9.0))) {
			data1 = 'browserType=Other';
		} else {
			data1 = 'browserType=IE';

		}
		var t_id = '0_file_0';//$(obj).attr('id');
		var data = 'fileId=' + t_id + '&' + data1;

		var jsonResponse = __doAjaxRequest(url, 'post', data, false, 'json');
		$('#' + t_id + '_t').remove();

		if (!(($.browser.msie) && ($.browser.version == 9.0))) {

			$('.fileUploadClass').val(null);
		} else {

			var jsonMessage = jsonResponse.message;

			var msg = "";
			var firstLoop = jsonMessage.split('?');
			$
					.each(
							firstLoop,
							function(index, value) {
								if (index == 0) {
									msg = "<ul><li><b>" + value + "</b></li>";
								}

								if (index != 0) {
									var secondLoop = value.split('*');
									$
											.each(
													secondLoop,
													function(index, value) {
														if (index == 0)
															msg += "<li>"
																	+ value;
														if (index != 0)
															msg += "<img src='css/images/close.png' alt='Remove' width='17' title='Remove' id='"
																	+ value
																	+ "' onclick='doFileDeletephoto()' ></li>";
													});
								}

							});

			window.location.reload(false);
		}
		$.fancybox.close();
	}

	function closeErrBox() {
		$('.error-div').hide();
	}

	function showMsgConfirmBox() {
		var errMsgDiv = '.msg-dialog-box';
		var message = '';
		var cls = 'Yes';

		message += '<p class="text-center text-blue-2 padding-10">Are you sure want to delete?</p>';
		message += '<p style=\'text-align:center;margin: 5px;\'>'
				+ '<br/><input type=\'button\' value=\'' + cls
				+ '\'  id=\'btnNo\' class=\'btn btn-blue-2 \'    '
				+ ' onclick="doFileDeletephoto()"/>' + '</p>';

		$(errMsgDiv).addClass('ok-msg').removeClass('warn-msg');
		$(errMsgDiv).html(message);
		$(errMsgDiv).show();
		$('#btnNo').focus();
		showModalBox(errMsgDiv);
	}

	function submitEmployeeMaster(e) {

		var errorList = [];

		if ($.trim($("#employeeNo").val()) == ''
				|| $("#employeeNo").val() == null
				|| $("#employeeNo").val() == 0) {
			errorList.push(getLocalMessage("emp.error.employeecode"));
		}

		if ($("#emptitle").val() == 0) {
			errorList.push(getLocalMessage("emp.error.title"));
		}
		if ($.trim($("#empname").val()) == '' || $("#empname").val() == null) {
			errorList.push(getLocalMessage("emp.error.fname"));
		}

		var regExSpace = /\s/;
		var loginNme = $.trim($("#empname").val());
		if (regExSpace.test(loginNme)) {
			errorList.push(getLocalMessage("emp.error.notValid.fname"));
		}

		if ($.trim($("#emplname").val()) == '' || $("#emplname").val() == null) {
			errorList.push(getLocalMessage("emp.error.lname"));
		}
		if ($("#empgender").val() == 0) {
			errorList.push(getLocalMessage("emp.error.gender"));
		}
		/*CHANGES DONE BY MANISH CHAURASIYA DEFECT--10295  */
		/* if ($("#empDOB").val() == '' || $("#empDOB").val() == null) {
			errorList.push(getLocalMessage("emp.error.dob"));
		} */

		/*COMMENTED BECAUSE NO NEED IN AQUA--MANISH CHAURASIYA  */
		/* if ($.trim($("#empAddress").val()) == ''
				|| $("#empAddress").val() == null) {
			errorList.push(getLocalMessage("emp.error.address1"));
		} */
		if ($.trim($("#empmobno").val()) == ''
				|| $.trim($("#empmobno").val()) == null) {
			errorList.push(getLocalMessage("emp.error.mobileno"));
		} else {
			var phoneno = /^[1-9]{1}[0-9]{9}$/;
			var phNo = $.trim($("#empmobno").val());
			if (!phoneno.test(phNo)) {
				errorList.push(getLocalMessage("emp.error.notValid.mobile"));
			}
		}
		if ($.trim($("#empemail").val()) != '') {
			var emailAdd = $.trim($("#empemail").val());
			var emailPattern = /^\w+([\.-]?\w+)*@\w+([\.-]?\w+)*(\.\w{2,3})+$/;
			if (!emailPattern.test(emailAdd)) {
				errorList.push(getLocalMessage("emp.error.notValid.email"));
			}
		}
		/*  if ($.trim($("#panNo").val()) == '' || $("#panNo").val() == null) {
			errorList.push(getLocalMessage("emp.error.pancardno"));
		} else {
			var panCardNo = $.trim($("#panNo").val());
			var panPat = /^([a-zA-Z]{5})(\d{4})([a-zA-Z]{1})$/;
			var code = /([C,P,H,F,A,T,B,L,J,G])/;
			var code_chk = panCardNo.substring(3, 4);
			if (!panPat.test(panCardNo)) {
				errorList.push(getLocalMessage("emp.error.notValid.pancard"));
			}
		}  */

		/* CHANGES DONE BY MANISH CHAURASIYA--DEFECT-10297*/
		if ($.trim($("#panNo").val()) != '' && $("#panNo").val() != null) {

			var panCardNo = $.trim($("#panNo").val());
			var panPat = /^([a-zA-Z]{5})(\d{4})([a-zA-Z]{1})$/;
			var code = /([C,P,H,F,A,T,B,L,J,G])/;
			var code_chk = panCardNo.substring(3, 4);
			if (!panPat.test(panCardNo)) {
				errorList.push(getLocalMessage("emp.error.notValid.pancard"));
			}
		}

		/*COMMENTED BECAUSE NO NEED IN AQUA--MANISH CHAURASIYA  */
		/* if ($.trim($("#emppincode").val()) == ''
				|| $.trim($("#emppincode").val()) == null) {
			errorList.push(getLocalMessage("emp.error.pincode"));
		} else {
			var pinCodePattern = /^[1-9][0-9]{5}$/;
			var pinCode = $.trim($("#emppincode").val());
			if (!pinCodePattern.test(pinCode)) {
				errorList.push(getLocalMessage("emp.error.notValid.pin"));
			}
		} */

		if ($.trim($("#loginName").val()) == ''
				|| $("#loginName").val() == null) {
			errorList.push(getLocalMessage("emp.error.loginname"));
		}

		if ($("#mainFormMode").val() == 'create') {

			if ($("#scansignature").val() == ''
					|| $("#scansignature").val() == null
					|| $("#scansignature").val() == 0) {

				errorList
						.push(getLocalMessage("Please Upload Aqua User Form"));
			}

			if ($("#deptId").val() == '' || $("#deptId").val() == null
					|| $("#deptId").val() == 0) {
				errorList.push(getLocalMessage("Please select Department"));
			}
			if ($("#locationId").val() == '' || $("#locationId").val() == null
					|| $("#locationId").val() == 0) {
				errorList.push(getLocalMessage("Please select Location"));
			}
			if ($("#designId").val() == '' || $("#designId").val() == null
					|| $("#designId").val() == 0) {
				errorList.push(getLocalMessage("Please select Designation"));
			} else if ($("#desgSortCode").val() == 'CRC') {// for CRC
				if ($("#counter").val() == '' || $("#counter").val() == null
						|| $("#counter").val() == 0) {
					errorList
							.push(getLocalMessage("emp.error.employeeCounter"));
				}
			}

			if ($.trim($("#newpass").val()) == ''
					|| $.trim($("#newpass").val()) == null) {
				errorList.push(getLocalMessage("emp.error.newpassword"));
			}
			if ($.trim($("#confirmnewpass").val()) == ''
					|| $.trim($("#confirmnewpass").val()) == null) {
				errorList.push(getLocalMessage("emp.error.confirmnewpass"));
			}

		}
		if ($('#mode').val() == "Y") {

			if ($("#deptId").val() == '' || $("#deptId").val() == null
					|| $("#deptId").val() == 0) {
				errorList.push(getLocalMessage("Please select Department"));
			}

			if ($("#designId").val() == '' || $("#designId").val() == null
					|| $("#designId").val() == 0) {
				errorList.push(getLocalMessage("Please select Designation"));
			} else if ($("#desgSortCode").val() == 'CRC') {// for CRC
				if ($("#counter").val() == '' || $("#counter").val() == null
						|| $("#counter").val() == 0) {
					errorList
							.push(getLocalMessage("emp.error.employeeCounter"));
				}
			}

			if ($("#locationId").val() == '' || $("#locationId").val() == null
					|| $("#locationId").val() == 0) {
				errorList.push(getLocalMessage("Please select Location"));
			}
              
			if($("#mobUpdateFlag").val() =='D'){
				
				
				if ($("#scansignature").val() == ''
					|| $("#scansignature").val() == null
					|| $("#scansignature").val() == 0) {

				errorList
						.push(getLocalMessage("Please Upload Aqua User Form"));
			     }
				
				if ($.trim($("#newpass").val()) == ''
					|| $.trim($("#newpass").val()) == null) {
				errorList.push(getLocalMessage("emp.error.newpassword"));
			     }
			    if ($.trim($("#confirmnewpass").val()) == ''
					|| $.trim($("#confirmnewpass").val()) == null) {
				errorList.push(getLocalMessage("emp.error.confirmnewpass"));
			    }
				
				
			}
			/* if ($("#counter").val() == '' || $("#counter").val() == null
					|| $("#counter").val() == 0) {
				errorList
						.push(getLocalMessage("emp.error.employeeCounter"));
			} */

		}

		//User Story #1524  changes for password validation
		
		// check password only for new user. no need to check for existion user. remove $("#logindetailupdate").is(":checked")
		if (($("#mainFormMode").val() == 'create' || $("#mobUpdateFlag").val() =='D')	&& ($("#alreadResisteredUser").val() != 'Y')) {
			if ($.trim($("#newpass").val()) != ''
					&& $.trim($("#confirmnewpass").val()) != '') {
				var newPass = $.trim($("#newpass").val());
				var confirmPass = $.trim($("#confirmnewpass").val());
				if (newPass == confirmPass) {
					if (newPass.length > 7) {
						if (newPass.length < 16) {
							var passwordValidationRE = /^(?=.*\d)(?=.*[a-z])(?=.*[A-Z])(?=.*[^a-zA-Z0-9])(?!.*\s).{8,15}$/;
							var check = newPass.match(passwordValidationRE);
							if (check != null && check != 'null' && check != '') {
							} else {
								errorList
										.push(getLocalMessage("citizen.login.passMustContain.1st.error"));
								errorList
										.push(getLocalMessage("citizen.login.passMustContain.2nd.error"));
								errorList
										.push(getLocalMessage("citizen.login.passMustContain.3rd.error"));
								errorList
										.push(getLocalMessage("citizen.login.passMustContain.4th.error"));
							}
						} else {
							errorList
									.push(getLocalMessage("citizen.login.passMustContain.error"));
						}

					} else {
						errorList
								.push(getLocalMessage("citizen.login.passMustContain.8char.error"));
					}
				} else {
					errorList
							.push(getLocalMessage("emp.error.notEqual.password"));
				}
			}

		}

		if ($("#gmid").val() == 0) {
			errorList.push(getLocalMessage("emp.error.groupname"));
		}

		var empValidateUrl = "EmployeeMaster.html?validateEmp";
		var reqData = {
			"mobileNo" : $.trim($("#empmobno").val()),
			"uid" : $.trim($("#empUidNo").val()),
			"pancardNo" : $.trim($("#panNo").val()),
			"mode" : $("#mainFormMode").val(),
			"empId" : $("#empId").val()
		}

		var rtrnData = __doAjaxRequestForSave(empValidateUrl, 'post', reqData,
				false, '', '');
		for ( var i in rtrnData) {
			errorList.push(rtrnData[i]);
		}

		if (errorList.length > 0) {
			var errMsg = '<button type="button" class="close" aria-label="Close" src="css/images/close.png" onclick="closeOutErrBox()"><span aria-hidden="true">&times;</span></button><ul>';
			$.each(errorList, function(index) {
				errMsg += '<li><i class="fa fa-exclamation-circle"></i> &nbsp;'
						+ errorList[index] + '</li>';
			});

			errMsg += '</ul>';
			$(".error-div").html(errMsg);
			$(".error-div").show();
			$("html, body").animate({
				scrollTop : 0
			}, "slow");
			return false;
		}

		// login name validation for new unregistered user
		document.getElementById("saveButton").disabled = true;
		if ($("#mainFormMode").val() == 'create') {
			var validateUrl = 'EmployeeMaster.html?validateEmployee';
			var validateData = {
				"emploginname" : $("#loginName").val()
			};
			$
					.ajax({
						url : validateUrl,
						data : validateData,
						type : 'POST',
						success : function(response) {
							if (response != 0 || response != '0') {
								var errMsg = '<button type="button" class="close"><span onclick="closeErrBox()">&times;</span></button><ul>';
								errMsg += '<li><i class="fa fa-exclamation-circle"></i> &nbsp;Login Name already exists</li></ul>';
								$(".error-div").html(errMsg);
								$(".error-div").show();
								$("html, body").animate({
									scrollTop : 0
								}, "slow");
								return false;
							} else {
								var url;

								if ($('#mode').val() == "Y") {
									url = "EmployeeMaster.html?update";
								}
								if ($('#mode').val() == "A") {
									url = "EmployeeMaster.html?create";
								}
								var requestData = __serializeForm('form');

								$
										.ajax({
											url : url,
											data : requestData,
											type : 'POST',
											success : function(response) {
												if ($.isPlainObject(response)) {
													showConfirmBox();
												} else {
													var divName = '.widget';
													$(divName).removeClass(
															'ajaxloader');
													$(divName).html(response);
													return false;
												}
											},
											error : function(xhr, ajaxOptions,
													thrownError) {
												var errorList = [];
												errorList
														.push(getLocalMessage("admin.login.internal.server.error"));
												showError(errorList);
											}
										});
								return false;
							}
						},
						error : function(xhr, ajaxOptions, thrownError) {
							var errorList = [];
							errorList
									.push(getLocalMessage("admin.login.internal.server.error"));
							showError(errorList);
						}
					});

		} else {
			var updateUrl = "EmployeeMaster.html?update";
			var requestData = __serializeForm('form');

			console.log(requestData);
			$
					.ajax({
						url : updateUrl,
						data : requestData,
						type : 'POST',
						success : function(response) {
							

							if ($.isPlainObject(response)) {
								showConfirmBox();
							} else {
								
								var divName = '.widget';
								$(divName).removeClass('ajaxloader');
								$(divName).html(response);
								return false;
							}
						},
						error : function(xhr, ajaxOptions, thrownError) {
							var errorList = [];
							errorList
									.push(getLocalMessage("admin.login.internal.server.error"));
							showError(errorList);
						}
					});
			return false;
		}

		return false;
	}
	
	var mobileNoOld =$("#oldMobNo").val();
	
		
		
	
	function empHisSave(element) {
		var updateUrl = "EmployeeMaster.html?mobileNoEditupdate";
		var requestData = __serializeForm('form');

		console.log(requestData);
		$
				.ajax({
					url : updateUrl,
					data : requestData,
					type : 'POST',
					success : function(response) {
						

						if ($.isPlainObject(response)) {
							showConfirmBox();
						} else {
							
							var divName = '.content';
							$(divName).removeClass('ajaxloader');
							$(divName).html(response);
							return false;
						}
					},
					error : function(xhr, ajaxOptions, thrownError) {
						var errorList = [];
						errorList
								.push(getLocalMessage("admin.login.internal.server.error"));
						showError(errorList);
					}
				});
		$.fancybox.close()
		return false;
	}

	function showConfirmBox() {
		var errMsgDiv = '.msg-dialog-box';
		var message = '';
		var msg = 'Record Saved Successfully';
		var cls = 'Proceed';
		message += '<h4 class=\"text-info padding-10 padding-bottom-0 text-center\">'
				+ msg + '</h4>';
		message += '<div class=\'text-center padding-bottom-10\'>'
				+ '<input type=\'button\' value=\'' + cls
				+ '\'  id=\'btnNo\' class=\'btn btn-blue-2\'    '
				+ ' onclick="proceed()"/>' + '</div>';

		$(errMsgDiv).addClass('ok-msg').removeClass('warn-msg');
		$(errMsgDiv).html(message);
		$(errMsgDiv).show();
		$('#btnNo').focus();
		showModalBoxWithoutClose(errMsgDiv);
	}

	function proceed() {
		window.location.href = 'EmployeeMaster.html';
	}

	function resetEmp() {
		//$('.error-div').hide();
		//	$(':input').removeAttr('readonly disabled');
		//$("#empDOB").attr('readonly', true);
		var url = "EmployeeMaster.html?addEmployeeData";
		var requestData = {};
		$
				.ajax({
					url : url,
					data : requestData,
					type : 'POST',
					success : function(response) {

						var divName = '.content';
						$(divName).removeClass('ajaxloader');
						$(divName).html(response);

					},
					error : function(xhr, ajaxOptions, thrownError) {
						var errorList = [];
						errorList
								.push(getLocalMessage("admin.login.internal.server.error"));
						alert(errorList);
						showEmpError(errorList);
					}
				});
	}

	//fetch registered employee details
	function getUserData() {

		
		$('#uploadPreview ul').empty();
		var empmobno = $.trim($('#empmobno').val());
		var URL = 'EmployeeMaster.html?getRegiUserData';
		var data = {
			'empMobNo' : empmobno
		}
		var response = __doAjaxRequest(URL, 'post', data, false, 'html');
		var divName = '.content';
		$(divName).removeClass('ajaxloader');
		$(divName).html(response);
		// flag to identify user is already registered
		if ($("#alreadResisteredUser").val() == 'Y') {
			$("#empDOB").datepicker("destroy");
			$('#employeeDetails input').prop('readOnly', true);
			$('#employeeDetails textarea').prop('readOnly', true);
			$('#empmobno').prop('readOnly', false);
			$("#emptitle").prop('disabled', true);
			$("#empgender").prop('disabled', true);
			//set fake password on UI
			$("#newpass").val("XXXXXXXX").attr('readonly', true);
			$("#confirmnewpass").val("XXXXXXXX").attr('readonly', true);
		} else {
			$('#empmobno').val(empmobno)
		}
	}

function showConfirmBoxToProceed(){
		
		var errMsgDiv = '.child-popup-dialog';
		var message = '';
		var no = getLocalMessage('eip.commons.no');	
		var yes = getLocalMessage('eip.commons.yes');

		message += '<h5 class=\'text-center text-blue-2 padding-5\'>' + "Are you sure you want to edit user name password and mobile no.?" + '</h5>';

		message += '<div class=\'text-center\'><input type=\'button\' class= "btn btn-success" value=\''
				+ yes + '\'  id=\'btnNo\' onclick="empHisSave(this)"/> &nbsp'
				+'<input type=\'button\' class= "btn btn-danger" value=\''+no+'\'  id=\'no\' '+ 
				' onclick="closeBoxMobNo()"/></div>';
		$(errMsgDiv).addClass('ok-msg').removeClass('warn-msg');
		$(errMsgDiv).html(message);
		$(errMsgDiv).show();
		$('#btnNo').focus();
		showModalBoxWithoutClose(errMsgDiv);
		
	}
	
	function closeBoxMobNo(){
		
	
		$.fancybox.close();	
		
	}
	
	function closeBox() {
		$.fancybox.close();	
	}
	
	function getCounterList() {
		
		$('.error-div').hide();
		$("#counter").text('');
		$("#counter").html('');
		var locId = $('#locationId').val();
		var desg = $("#desgSortCode").val();
		if (desg != "" && desg != null && desg != 'undefined') {
			if (desg == 'CRC') {
				$("#counter").attr('disabled', false);
				var requestData = "locationId=" + locId;
				if ($('#locationId').val() > 0) {
					var url = "EmployeeMaster.html?counterList";
					var returnData = __doAjaxRequest(url, 'post', requestData,
							false, '');
					$('#counter').append(
							$("<option></option>").attr("value", 0).text(
									"Select Counter"));
					if (returnData != "") {
						$.each(returnData, function(index, value) {
							$('#counter').append(
									$("<option></option>").attr("value",
											value.lookUpId).text(
											value.lookUpCode));
						});
					}
					$("#counter").trigger("chosen:updated");
				}
			} else {
				$("#counter").attr('disabled', true);
				$('#counter').append(
						$("<option></option>").attr("value", 0).text(
								"Select Counter"));
				$("#counter").trigger("chosen:updated");
			}
		}
	}
	
	function validateEmpCounterId() {
		
		var cntrId=$("#cntrId").val();
		var counterId = $('#counter').val();
		if(cntrId!=counterId){
		var requestData = "counterId=" + counterId;
		var url = "EmployeeMaster.html?validateEmployeeCounterId";
		var returnData = __doAjaxRequest(url, 'post', requestData,
								false, '');
		if(returnData>0){
			var errorList = [];
			errorList
					.push(getLocalMessage("Please select Different counter ID. Selected Counter-ID already assigned to different Employee."));
		
			showEmpError(errorList);
			$('#counter').val(cntrId);
		}
		}
		}
	
	
	function hideShowCounterList() {
		
		var desg = $("#designId").val();
		if (desg != "" && desg != null && desg != 'undefined') {
			var URL = 'EmployeeMaster.html?getDesignationShortName';
			var requestDataForDesg = {
				'desgId' : $("#designId").val(),
			};
			var desgShortName = __doAjaxRequest(URL, 'POST',
					requestDataForDesg, false, 'json');
			$('#desgSortCode').val(desgShortName);
			if (desgShortName == 'CRC') {
				$("#counter").attr('disabled', false);
				getCounterList();
			} else {
				$('#counter').val("");
				$('#counter').append(
						$("<option></option>").attr("value", 0).text(
								"Select Counter"));
				$("#counter").attr('disabled', true);
				$("#counter").trigger("chosen:updated");

			}
		}
	}

	/* 	function getDepartmentList() {
	 
	 var language = $
	 {
	 langId
	 }
	 ;
	 var deptId = $("#deptId").val()
	 $('#locationId').html('');
	 $('#designId').html('');
	 $("#counter").html('');
	 $('#locationId').append(
	 $("<option></option>").attr("value", "").text(
	 getLocalMessage('selectdropdown')));
	 $('#designId').append(
	 $("<option></option>").attr("value", "").text(
	 getLocalMessage('selectdropdown')));

	 $('#deptId').append(
	 $("<option></option>").attr("value", "").text(
	 getLocalMessage('selectdropdown')));

	 if (deptId > 0 && deptId != '') {
	 var postdata = 'deptId=' + deptId;

	 var json = __doAjaxRequest('EmployeeMaster.html?locationList',
	 'POST', postdata, false, 'json');

	 var userJson = __doAjaxRequest(
	 'EmployeeMaster.html?designationList', 'POST', postdata,
	 false, 'json');

	 $.each(json, function(index, value) {
	 if (value.locId != null) {

	 if (language == 1) {
	 $("#locationId").append(
	 $("<option></option>").attr("value",
	 value.locId).text(value.locNameEng));
	 } else {
	 $("#locationId").append(
	 $("<option></option>").attr("value",
	 value.locId).text(value.locNameReg));
	 }

	 }

	 });

	 $.each(userJson, function(index, value) {
	 if (value.dsgid != null) {

	 if (language == 1) {
	 $("#designId").append(
	 $("<option></option>").attr("value",
	 value.dsgid).text(value.dsgname));
	 } else {
	 $("#designId")
	 .append(
	 $("<option></option>").attr("value",
	 value.dsgid).text(
	 value.dsgdescription));
	 }

	 }
	 });

	 $(".chosen-select-no-results").trigger("chosen:updated");

	 }

	 } */

	/**/
</script>
<div class="form-div" id="content">
	<div class="widget">
		<div class="widget-header">
			<h2>
				<spring:message code="common.employee.master" text="Employee Master" />
			</h2>
			<div class="additional-btn">
				<a href="#" data-toggle="tooltip" data-original-title="Help"><i class="fa fa-question-circle fa-lg"></i></a>
			</div>
		</div>
		<div class="widget-content padding">

			<c:url value="${saveAction}" var="url_form_submit" />
			<!------------------------------ Form Area Starts Here	---------------------------------------->
			<form method="post" action="EmployeeMaster.html" name="employeeDetails" id="employeeDetails" class="form-horizontal">

				<div class="error-div alert alert-danger alert-dismissible"></div>
				<input type="hidden" value="${mode}" id="mainFormMode" />

				<!-- Store data in hidden fields in order to be POST even if the field is disabled -->
				<form:hidden path="employee.empId" id="empId" />
				<form:hidden path="employee.hasError" />
				<form:hidden path="employee.modeFlag" id="mode" />
				<form:hidden path="employee.isEmpPhotoDeleted" id="isEmpPhotoDeleted" />
				<%-- 	<form:hidden path="employee.isDeleted" value="${employee.isDeleted}" /> --%>
				<!-- new changes for single sign in -->
				<form:hidden id="alreadResisteredUser" path="employee.alreadResisteredUser" />
				<form:hidden id="regiCpdTtlId" path="employee.regiCpdTtlId" />
				<form:hidden id="regiEmpGender" path="employee.regiEmpGender" />
				<form:hidden id="regiEmpDOB" path="employee.regiEmpDOB" />
				<form:hidden id="desgSortCode" path="employee.desgSortCode" />
				<form:hidden path="employee.mobUpdateFlag" id="mobUpdateFlag" />
				<form:hidden path="employee.oldMobNo" id="oldMobNo" />
				
				<input type="hidden" id="cntrId" value="${employee.counterId}" />
				<%--    <input type="hidden" id="regisMobiNos" value="${regisMobiNos}"> --%>


				<!-- User Story #1524  changes for disabled in view mode and edit mode start-->
				.

				<h4>
					<spring:message code="master.emp.mobno" text="Employee Mobile No." />
				</h4>
				<!--onchange="getUserData()" for get user information with mobile number   -->
				<div class="form-group">
					<label class="col-sm-2 control-label required-control"><spring:message code="master.MobNo" text="Mobile No." /> </label>
					<div class="col-sm-4">
						<%-- <form:input path="employee.empmobno" placeholder="Mobile No" id="empmobno" onchange="getUserData()" class="form-control hasMobileNo" maxlength="10"
							readonly="${employee.modeFlag eq 'N' || employee.modeFlag eq 'Y'  }" /> --%>

						<c:if test="${employee.modeFlag eq 'A'}">
							<form:input path="employee.empmobno" placeholder="Mobile No" id="empmobno" onchange="getUserData()" class="form-control hasMobileNo" maxlength="10" readonly="false" />
						</c:if>
						<c:if test="${employee.modeFlag eq 'Y'}">
							
							<%-- <form:input path="employee.empmobno" placeholder="Mobile No" id="empmobno" class="form-control hasMobileNo" maxlength="10" readonly="false" /> --%>
						 <form:input path="employee.empmobno" placeholder="Mobile No" id="empmobno"  onchange="showConfirmBoxToProceed()"	class="form-control hasMobileNo" maxlength="10" readonly="false" />
						</c:if>
						<c:if test="${employee.modeFlag eq 'N'}">
							<form:input path="employee.empmobno" placeholder="Mobile No" id="empmobno" class="form-control hasMobileNo" maxlength="10" readonly="true" />
						</c:if>
					</div>
				</div>
				<h4>
					<spring:message code="master.emp.persional.det" text="Employee Personal Details" />
				</h4>
				<div class="form-group">
					<label class="col-sm-2 control-label required-control"><spring:message code="contract.label.department" text="Department" /></label>
					<div class="col-sm-4">
						<c:if test="${employee.modeFlag eq 'A' || employee.modeFlag eq 'Y' }">
							<c:if test="${userSession.languageId eq 1}">
								<form:select id="deptId" path="employee.dpDeptid" cssClass="form-control chosen-select-no-results">
									<form:option value="">Select Department</form:option>
									<c:forEach items="${departmentlist}" var="departMstData">
										<form:option value="${departMstData.dpDeptid}">${departMstData.dpDeptdesc}</form:option>
									</c:forEach>
								</form:select>
							</c:if>
							<c:if test="${userSession.languageId eq 2}">
								<form:select id="deptId" path="employee.dpDeptid" cssClass="form-control chosen-select-no-results">
									<form:option value="">Select Department</form:option>
									<c:forEach items="${departmentlist}" var="departMstData">
										<form:option value="${departMstData.dpDeptid}">${departMstData.dpNameMar}</form:option>
									</c:forEach>
								</form:select>
							</c:if>
						</c:if>
						<c:if test="${employee.modeFlag eq 'N'  }">
							<form:input type="text" path="employee.deptName" readonly="true" value="${employee.deptName}" class="form-control" />
							<form:hidden path="employee.dpDeptid" />
						</c:if>

					</div>
					<label class="col-sm-2 control-label required-control"><spring:message code="common.master.location" text="Location" /></label>
					<div class="col-sm-4">
						<c:if test="${employee.modeFlag eq 'A' || employee.modeFlag eq 'Y'}">
							<form:select id="locationId" path="employee.depid" cssClass="form-control chosen-select-no-results" onchange="getCounterList()">
								<form:option value="${employee.depid}">${employee.location}</form:option>

							</form:select>
						</c:if>
						<c:if test="${employee.modeFlag eq 'N'   }">
							<form:input type="text" path="employee.location" readonly="true" value="${employee.location}" class="form-control" />
							<form:hidden path="employee.depid" />
						</c:if>

					</div>
				</div>

				<div class="form-group">
					<label class="col-sm-2 control-label required-control"><spring:message code="contract.label.designation" text="Designation" /></label>

					<div class="col-sm-4">
						<c:if test="${employee.modeFlag eq 'A' || employee.modeFlag eq 'Y'}">
							<form:select id="designId" path="employee.dsgid" cssClass="form-control chosen-select-no-results" onchange="hideShowCounterList()">
								<form:option value="${employee.dsgid}">${employee.designName}</form:option>
							</form:select>
						</c:if>
						<c:if test="${employee.modeFlag eq 'N' }">
							<form:input type="text" path="employee.designName" readonly="true" value="${employee.designName}" class="form-control" />
							<form:hidden path="employee.dsgid" />
						</c:if>

					</div>
					<label class="col-sm-2 control-label required-control"><spring:message code="contract.label.assignCounter" text="Assign Counter" /></label>
					<div class="col-sm-4">
						<c:if test="${employee.modeFlag eq 'A' || employee.modeFlag eq 'Y' }">
							<form:select id="counter" path="employee.counterId" cssClass="form-control chosen-select-no-results" onchange="validateEmpCounterId()">
								<form:option value="${employee.counterId}">${employee.counter}</form:option>
							</form:select>
						</c:if>
						<c:if test="${employee.modeFlag eq 'N'}">
							<form:input type="text" path="employee.counter" readonly="true" value="${employee.counter}" class="form-control" />
							<form:hidden path="employee.counterId" />
						</c:if>


					</div>

					<!-- User Story #1524  changes for disabled in view mode and edit mode end-->
				</div>
				<div id="editOriew">

					<div class="form-group">
						<label class="col-sm-2 control-label required-control"><spring:message code="common.master.title" text="Title" /> </label>
						<div class="col-sm-4">
							<form:select id="emptitle" path="employee.cpdTtlId" cssClass="form-control" disabled="${employee.modeFlag eq 'N'}">
								<form:option value="0">
									<spring:message code="common.master.select.title" text="Select title" />
								</form:option>
								<c:forEach items="${titleLookups}" var="title">
									<form:option value="${title.lookUpId}">${title.lookUpDesc}</form:option>
								</c:forEach>
							</form:select>
							<c:if test="${employee.modeFlag eq 'N'}">
								<form:hidden path="employee.cpdTtlId" />
							</c:if>
						</div>
						<label class="col-sm-2 control-label required-control"><spring:message code="employee.lbl.fname" text="First Name" /></label>
						<div class="col-sm-4">
							<form:input path="employee.empname" placeholder="First Name" id="empname" class="form-control hasSpecialChara" readonly="${employee.modeFlag eq 'N'}" />
						</div>
					</div>
					<div class="form-group">
						<label class="col-sm-2 control-label"><spring:message code="employee.lbl.mname" text="Middle Name" /></label>
						<div class="col-sm-4">
							<form:input path="employee.empmname" placeholder="Middle Name" id="middleName" class="form-control hasSpecialChara" readonly="${employee.modeFlag eq 'N'}" />
						</div>
						<label class="col-sm-2 control-label required-control"><spring:message code="employee.lbl.lname" text="Last Name" /></label>
						<div class="col-sm-4">
							<form:input path="employee.emplname" placeholder="Last Name" id="emplname" class="form-control hasSpecialChara" readonly="${employee.modeFlag eq 'N'}" />
						</div>

					</div>



					<div class="form-group">
						<label class="col-sm-2 control-label required-control"><spring:message code="master.gender" text="Gender" /></label>
						<div class="col-sm-4">
							<form:select id="empgender" path="employee.empGender" cssClass="form-control" disabled="${employee.modeFlag eq 'N'}">
								<form:option value="0">Select</form:option>
								<c:forEach items="${genderLookups}" var="gender">
									<form:option value="${gender.lookUpCode}">${gender.lookUpDesc}</form:option>
								</c:forEach>
							</form:select>
							<c:if test="${employee.modeFlag eq 'N'}">
								<form:hidden path="employee.empGender" />
							</c:if>
						</div>

						<c:if test="${employee.modeFlag ne 'N'}">
							<label class="col-sm-2 control-label "><spring:message code="master.DOB" text="Date of Birth" /></label>
							<div class="col-sm-4">
								<div class="input-group">
									<form:input path="employee.empDOB" cssClass="form-control mandColorClass" id="empDOB" readonly="true" />
									<div class="input-group-addon">
										<i class="fa fa-calendar"></i>
									</div>
								</div>
							</div>
						</c:if>
						<c:if test="${employee.modeFlag eq 'N'}">
							<label class="col-sm-2 control-label"><spring:message code="master.DOB" text="Date of Birth" /></label>
							<div class="col-sm-4">
								<div class="input-group">
									<form:input path="employee.empDOB" cssClass="form-control mandColorClass" id="empDOB" readonly="true" />
									<div class="input-group-addon">
										<i class="fa fa-calendar"></i>
									</div>
								</div>
							</div>
						</c:if>
					</div>

					<!--START-----CHANGES DONE BY MANISH CHAURASIYA-DEFECT-10296--NO NEED OF ADDRESS PHONE NUMBER AND PINCODE  -->
					<%-- <div class="form-group">
						<label class="col-sm-2 control-label required-control"><spring:message code="master.address1" text="Address 1" /></label>
						<div class="col-sm-4">
							<form:textarea path="employee.empAddress" class="form-control" placeholder="Address 1" id="empAddress" readonly="${employee.modeFlag eq 'Y'}" />
						</div>
						<label class="col-sm-2 control-label"><spring:message code="master.address2" text="Address 2" /></label>
						<div class="col-sm-4">
							<form:textarea path="employee.empAddress1" class="form-control" placeholder="Address 2" id="empAddress1" readonly="${employee.modeFlag eq 'Y'}" />
						</div>
					</div>

					<div class="form-group">
						<label class="col-sm-2 control-label"><spring:message code="master.phoneNo" text="Phone No." /></label>
						<div class="col-sm-4">
							<form:input path="employee.empphoneno" placeholder="Phone No" class="form-control hasNumber" maxlength="11" id="empphoneno" readonly="${employee.modeFlag eq 'Y'}" />
						</div>
						<label class="col-sm-2 control-label required-control">Mobile No.</label>
					<div class="col-sm-4">
						<form:input path="employee.empmobno" placeholder="Mobile No" id="empmobno"
							class="form-control hasMobileNo" maxlength="10"/>
					</div>
					</div> --%>
					<!--START------->
					<div class="form-group">
						<label class="col-sm-2 control-label"><spring:message code="master.emailId" text="Email Id" /></label>
						<div class="col-sm-4">
							<form:input path="employee.empemail" cssClass="form-control" placeholder="Email Id" id="empemail" readonly="${employee.modeFlag eq 'N'}" />
						</div>
						<label class="col-sm-2 control-label"><spring:message code="master.panCardNo" text="Pan Card No." /></label>
						<div class="col-sm-4">
							<form:input path="employee.panNo" class="form-control" placeholder="Pan Card No" id="panNo" maxlength="10" readonly="${employee.modeFlag eq 'N'}" />
						</div>
					</div>

					<div class="form-group">
						<!--START-----CHANGES DONE BY MANISH CHAURASIYA-DEFECT-10296--NO NEED OF ADDRESS PHONE NUMBER AND PINCODE  -->
						<%-- <label class="col-sm-2 control-label required-control"><spring:message code="master.pincode" text="Pincode" /></label>
						<div class="col-sm-4">
							<form:input path="employee.emppincode" placeholder="Pincode" id="emppincode" class="form-control hasPincode" maxlength="6" readonly="${employee.modeFlag eq 'Y'}" />
						</div> --%>
						<!--START------->
						<label class="col-sm-2 control-label"><spring:message code="master.UIDNo" text="UID No" /></label>
						<div class="col-sm-4">
							<form:input path="employee.empuid" id="empUidNo" placeholder="UID No" cssClass="form-control" maxlength="14" readonly="${employee.modeFlag eq 'N'}" />
						</div>

						<!--Defect #10290-EMPLOYEE CODE ADDED -- Start-Manish Chaurasiya  -->

						<label class="col-sm-2 control-label required-control"><spring:message code="contract.label.employeeCode" text="Employee Code" /></label>
						<div class="col-sm-4">
							<form:input path="employee.employeeNo" placeholder="Employee Code" id="employeeNo" class="form-control hasAlphaNumeric" maxlength="15" readonly="${employee.modeFlag eq 'N'}" />
						</div>
						
						</div>
						<div class="form-group">
						
						<label class="col-sm-2 control-label"><spring:message code="master.toDateActive" text="To Date Active" /></label>
							<div class="col-sm-4">
								<div class="input-group">
									<form:input path="employee.toDateActive" cssClass="form-control mandColorClass" id="toDateActive" readonly="true" />
									<div class="input-group-addon">
										<i class="fa fa-calendar"></i>
									</div>
								</div>
							</div>
							
						<label class="col-sm-2 control-label"><spring:message code="" text="POS Machine Id" /></label>
						<div class="col-sm-4">
							<form:input path="employee.emppayrollnumber" placeholder="POS ID" id="posId" class="form-control hasAlphaNumeric" maxlength="10" />
						</div>
							
					</div>
					<c:if test="${employee.modeFlag ne 'A'}">
						<div class="form-group">
							<label class="col-sm-2 control-label"><spring:message code='' text="Status" /></label>
							<div class="col-sm-4 radio">
								<label> <form:radiobutton path="employee.isDeleted" value="0" id="Active" name="Active" /> <spring:message code='' text="Active" /></label> <label> <form:radiobutton
										path="employee.isDeleted" value="1" id="InActive" name="InActive" /> <spring:message code='' text="InActive" /></label>
							</div>
						</div>
					</c:if>
					<!--Defect #10290-EMPLOYEE CODE ADDED -- End-Manish Chaurasiya  -->
				</div>


				<h4>
					<spring:message code="master.LoginDetails" text="Login Details" />
				</h4>
				<c:if test="${employee.modeFlag ne 'N' && employee.modeFlag ne 'A'}">
					<%-- <div class="form-group">
						<div class="col-sm-12 checkbox">
							<label><form:checkbox path="employee.updatelogin"
									value="Y" id="logindetailupdate" /> Update Login Password?</label>
						</div>
					</div> --%>
				</c:if>

				<c:if test="${employee.modeFlag ne 'A'}">
					<div class="form-group">
						<label class="col-sm-2 control-label required-control"><spring:message code="master.loginName" text="User Name" /></label>
						<div class="col-sm-4">
							<form:input path="employee.emploginname" class="form-control" id="loginName" readonly="true" />
						</div>
					</div>
				</c:if>

				<c:if test="${employee.modeFlag eq 'A'}">
					<div class="form-group">
						<label class="col-sm-2 control-label required-control"><spring:message code="master.loginName" text="User Name" /></label>
						<div class="col-sm-4">
							<form:input path="employee.emploginname" class="form-control" placeholder="User Name" id="loginName" />
						</div>
					</div>
				</c:if>

				<%-- <c:if test="${employee.modeFlag eq 'Y'}">
					<div class="form-group" id="loginpass">
						<label class="col-sm-2 control-label required-control">New
							Password</label>
						<div class="col-sm-4">
							<form:password path="employee.newPassword" id="newpass"
								class="form-control" maxlength="50" />
						</div>
						<label class="col-sm-2 control-label required-control">Confirm
							New Password</label>
						<div class="col-sm-4">
							<form:password path="employee.confirmNewPassword"
								id="confirmnewpass" class="form-control" maxlength="50" />
						</div>
					</div>
				</c:if> --%>
				<c:if test="${employee.modeFlag eq 'A' || employee.mobUpdateFlag eq 'D' }">
					<div class="form-group" id="addloginpass">
						<label class="col-sm-2 control-label required-control"><spring:message code="master.newPwd" text="New Password" /></label>
						<div class="col-sm-4">
							<form:password path="employee.newPassword" id="newpass" class="form-control" maxlength="50" />
						</div>
						<label class="col-sm-2 control-label required-control"><spring:message code="master.cnfrmNewPwd" text="Confirm New Password" /></label>
						<div class="col-sm-4">
							<form:password path="employee.confirmNewPassword" id="confirmnewpass" class="form-control" maxlength="50" />
						</div>
					</div>
				</c:if>

				<h4>
					<spring:message code="master.accessDetails" text="Access Details" />
				</h4>

				<div class="form-group">
					<label class="col-sm-2 control-label required-control"><spring:message code="master.grpName" text="Role Type" /></label>
					<div class="col-sm-4">
						<form:select path="employee.gmid" cssClass="form-control" id="gmid">
							<form:option value="0">Select Role Type</form:option>
							<form:options items="${groupMap}" />
						</form:select>
					</div>
					<!-- User Story #1524  changes for add reporting head-->
					<label class="col-sm-2 control-label"><spring:message code="employee.lbl.rephead" text="Reporting Head" /></label>
					<div class="col-sm-4">
						<form:select path="employee.reportingManager" cssClass="form-control chosen-select-no-results" id="reportingManager" disabled="${employee.modeFlag eq 'N'}">
							<form:option value="0">
								<spring:message code="selectdropdown" text="select" />
							</form:option>
							<c:forEach items="${command.headList}" var="objArray">
								<form:option value="${objArray[3]}" label="${objArray[0]} ${objArray[2]}  => ${objArray[4]}"></form:option>
							</c:forEach>
						</form:select>
					</div>
				</div>


				<form:hidden path="employee.filePath" id="hiddenEmpImagePath" value="${employee.filePath}" />
				<form:hidden path="employee.deleteFlag" id="hiddenDeleteFlag" value="N" />

				<!-- Add Mode -->
				<c:if test="${employee.modeFlag eq 'A' && employee.alreadResisteredUser ne 'Y' }">
					<h4>
						<spring:message code="master.upldImgNDoc" text="Upload Images and Documents" />
						<small class="text-blue-2"><spring:message code="common.fileupload.msg" /></small>
					</h4>

					<div class="form-group">
						<%-- <label class="control-label col-sm-2"><spring:message code="master.uploadEmpPhoto" text="Upload Employee Photo" /></label> --%>
						<label class="control-label col-sm-2"><spring:message code="master.upldEmpIdentityCard" text="Upload Employee Identity card" /></label>
						<div class="col-sm-4">
							<apptags:formField fieldType="7" fieldPath="employee.empphotoPath" labelCode="" currentCount="0" showFileNameHTMLId="true" folderName="0" fileSize="COMMOM_MAX_SIZE"
								maxFileCount="CHECK_LIST_MAX_COUNT" validnFunction="IMAGE_UPLOAD_VALIDATION_EXTENSION" />
						</div>

						<div id="uploadPreview" class="col-sm-4">
							<ul></ul>
						</div>

					</div>



					<div class="table-responsive">
						<table class="table table-bordered table-striped">
							<tbody>
								<tr>
									<th><spring:message code="master.docName" text="Document Name" /></th>
									<th><spring:message code="master.serviceActive" text="Status" /></th>
									<th><spring:message code="master.upldDoc" text="Upload Documents" /></th>
								</tr>


								<tr id="docrowre1">

									<td class="required-control"><spring:message code="master.aquaUserForm" text="Aqua User Form" /><span></span></td>
									<%-- <td><spring:message code="master.empSign" text="Employee Signature" /></td> --%>
									<%-- <td><spring:message code="master.optional" text="Optional" /></td> --%>
									<td><spring:message code="master.Mandatory" text="Mandatory" /></td>
									<td><apptags:formField fieldType="7" fieldPath="employee.scansignature" labelCode="" currentCount="1" showFileNameHTMLId="true" folderName="1" fileSize="COMMOM_MAX_SIZE"
											maxFileCount="CHECK_LIST_MAX_COUNT" validnFunction="ALL_UPLOAD_VALID_EXTENSION" /></td>
								</tr>
								<tr id="docrowre2">
									<%-- <td><spring:message code="master.empUIDCard" text="Employee UID Card" /></td> --%>
									<td><spring:message code="master.empOrderCopy" text="Employee Order Copy" /></td>
									<td><spring:message code="master.optional" text="Optional" /></td>
									<td><apptags:formField fieldType="7" fieldPath="employee.empuiddocPath" labelCode="" currentCount="2" showFileNameHTMLId="true" folderName="2" fileSize="COMMOM_MAX_SIZE"
											maxFileCount="CHECK_LIST_MAX_COUNT" validnFunction="ALL_UPLOAD_VALID_EXTENSION" /></td>
								</tr>
						</table>
					</div>
				</c:if>


				<!-- Update Mode -->
				<c:if test="${employee.modeFlag eq 'Y'}">
					<h4>
						<spring:message code="master.upldImgNDoc" text="Upload Images and Documents" />
						<small class="text-blue-2"><spring:message code="common.fileupload.msg" /></small>
					</h4>

					<div class="form-group">
						<%-- <label class="control-label col-sm-2"><spring:message code="master.uploadEmpPhoto" text="Upload Employee Photo" /></label> --%>
						<label class="control-label col-sm-2"><spring:message code="master.upldEmpIdentityCard" text="Upload Employee Identity card" /></label>
						<div class="col-sm-4">
							<apptags:formField fieldType="7" fieldPath="employee.empphotoPath" labelCode="" currentCount="0" showFileNameHTMLId="true" folderName="0" fileSize="COMMOM_MAX_SIZE"
								maxFileCount="CHECK_LIST_MAX_COUNT" validnFunction="IMAGE_UPLOAD_VALIDATION_EXTENSION" />
						</div>
						<div id="uploadPreview" class="col-sm-4">
							<ul></ul>
						</div>

					</div>



					<div class="table-responsive">
						<table class="table table-bordered table-striped">
							<tbody>
								<tr>
									<th><spring:message code="master.docName" text="Document Name" /></th>
									<th><spring:message code="master.serviceActive" text="Status" /></th>
									<th><spring:message code="master.upldDoc" text="Upload Documents" /></th>
								</tr>


								<tr id="docrowre1">
									<td><spring:message code="master.aquaUserForm" text="Aqua User Form" /></td>
									<%-- <td><spring:message code="master.empSign" text="Employee Signature" /></td> --%>
									<td><spring:message code="master.optional" text="Optional" /></td>
									<td>

										<div class="form-group">
											<div class="col-sm-4">
												<apptags:formField fieldType="7" fieldPath="employee.scansignature" labelCode="" currentCount="1" showFileNameHTMLId="true" folderName="1" fileSize="COMMOM_MAX_SIZE"
													maxFileCount="CHECK_LIST_MAX_COUNT" validnFunction="ALL_UPLOAD_VALID_EXTENSION" />
											</div>

											<div class="col-sm-8">

												<c:if test="${employee.scansignature ne '' && employee.scansignature ne null }">
													<apptags:filedownload filename="${employee.empSignDocName}" filePath="${employee.empSignDocPath}" actionUrl="EmployeeMaster.html?Download"></apptags:filedownload>

												</c:if>
											</div>
										</div>

									</td>
								</tr>
								<tr id="docrowre2">
									<%-- <td><spring:message code="master.empUIDCard" text="Employee UID Card" /></td> --%>
									<td><spring:message code="master.empOrderCopy" text="Employee Order Copy" /></td>
									<td><spring:message code="master.optional" text="Optional" /></td>
									<td>
										<div class="form-group">
											<div class="col-sm-4">
												<apptags:formField fieldType="7" fieldPath="employee.empuiddocPath" labelCode="" currentCount="2" showFileNameHTMLId="true" folderName="2" fileSize="COMMOM_MAX_SIZE"
													maxFileCount="CHECK_LIST_MAX_COUNT" validnFunction="ALL_UPLOAD_VALID_EXTENSION" />
											</div>
											<div class="col-sm-8">
												<c:if test="${employee.empuiddocPath ne '' && employee.empuiddocPath ne null }">
													<div>
														<apptags:filedownload filename="${employee.empUidDocName}" filePath="${employee.empuiddocPath}" actionUrl="EmployeeMaster.html?Download"></apptags:filedownload>
													</div>
												</c:if>
											</div>
										</div>
									</td>
								</tr>
						</table>
					</div>
				</c:if>



				<!-- View Mode -->
				<c:if test="${employee.modeFlag eq 'N' || employee.alreadResisteredUser eq 'Y'}">

					<h4>
						<spring:message code="master.vwImgNDoc" text="View Images and Documents" />
					</h4>

					<div class="form-group">
						<%-- <label class="col-sm-2 control-label"><spring:message code="master.upldEmpPhoto" text="Uploaded Employee Photo" /> </label> --%>
						<label class="control-label col-sm-2"><spring:message code="master.upldEmpIdentityCard" text="Upload Employee Identity card" /></label>
						<div class="col-sm-4">
							<c:choose>
								<c:when test="${employee.filePath ne '' && employee.filePath ne null }">
									<img src="${employee.filePath}" width="100" height="100">
								</c:when>
								<c:otherwise>
									<b><spring:message code="master.photoNtUploded" text="Photo not Uploaded" /></b>
								</c:otherwise>
							</c:choose>
						</div>
					</div>

					<div class="table-responsive">
						<table class="table table-bordered table-striped">
							<tr>
								<th><spring:message code="master.docName" text="Document Name" /></th>
								<th><spring:message code="master.serviceActive" text="Status" /></th>
								<th><spring:message code="master.vwDoc" text="View Documents" /></th>
							</tr>
							<tr id="docrowre1">
								<td><spring:message code="master.aquaUserForm" text="Aqua User Form" /></td>
								<%-- <td><spring:message code="master.empSign" text="Employee Signature" /></td> --%>
								<td><spring:message code="master.optional" text="Optional" /></td>
								<td align="center"><c:choose>
										<c:when test="${employee.signPath ne '' && employee.signPath ne null }">
											<img src="${employee.signPath}" width="100" height="100">
										</c:when>
										<c:otherwise>
											<b><spring:message code="master.scanSignNtUploded" text="Scan Signature not Uploaded" /></b>
										</c:otherwise>
									</c:choose></td>
							</tr>
							<tr id="docrowre2">
								<%-- <td><spring:message code="master.empUIDCard" text="Employee UID Card" /></td> --%>
								<td><spring:message code="master.empOrderCopy" text="Employee Order Copy" /></td>

								<td><spring:message code="master.optional" text="Optional" /></td>
								<td align="center"><c:choose>

										<c:when test="${employee.empuiddocPath ne '' && employee.empuiddocPath ne null }">
											<div>

												<img src="${employee.uiddocPath}" width="100" height="100">

											</div>
										</c:when>
										<c:otherwise>
											<b><spring:message code="master.UIDCardNtUploded" text="UID Card not Uploaded" /></b>
										</c:otherwise>
									</c:choose></td>
							</tr>
						</table>
					</div>
				</c:if>
				<div class="text-center margin-top-10">
					<c:if test="${employee.modeFlag ne 'N'}">
						<input type="button" id="saveButton" value="Save" class="btn btn-success" onclick="return submitEmployeeMaster(this)">
						<c:if test="${employee.modeFlag eq 'A'}">
							<input type="button" class="btn btn-warning" value="<spring:message code="reset.msg"/>" onclick="resetEmp()" />
						</c:if>
					</c:if>
					<input type="button" value="Back" class="btn btn-danger" onclick="window.location.href='EmployeeMaster.html'" id="backBtn">
				</div>
			</form>
		</div>
	</div>
</div>


