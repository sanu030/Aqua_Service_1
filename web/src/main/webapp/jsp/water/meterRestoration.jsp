<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/file-upload.js"></script>
<script type="text/javascript" src="js/water/meterCutOffRestore.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript">
	$(document)
			.ready(
					function() {

						$('input[type=text]').attr('disabled', true);
						$("#resDate").attr('disabled', false);
						//$("#resReading").attr('disabled', false);
						$("#sanctionNumber").attr('disabled', false);
						$('#restoreReadingId').attr('disabled', false);
						$("#connectionNo").attr('disabled', false);
						//$("#meterStatus").prop("disabled", true);
						$("#submitBtn").attr('disabled', true);
						$("#searchConnection").prop("disabled", true);
						var meter = $("#meteredConnection").val();
						var error = $("#hasErrorId").val();

						$("#newMeterCost").attr('disabled', false);
						$("#newMeterMake").attr('disabled', false);
						$("#newMeterNo").attr('disabled', false);
						$("#ownership").attr('disabled', false);
						$("#maxMeterReading").attr('disabled', false);
						$("#mmMeterSizeId").attr('disabled', false);
						
						if (error == "Y") {
							$("#previousMeterCutOff").prop("disabled", false);
							$("#searchConnection").prop("disabled", false);
							if (meter == "Y") {
								$("#viewMeterDetail").prop('disabled', false);
								/* 	$("#resReading").prop("disabled", false); */
								$("#newMeteredRes").prop("disabled", false);
							}
						}

						if ($("#newMeterCheckBoxId").val() == "Y") {
							$("#newMeterCost").attr('disabled', false);
							$("#newMeterMake").attr('disabled', false);
							$("#newMeterNo").attr('disabled', false);
							$("#ownership").attr('disabled', false);
							$("#maxMeterReading").attr('disabled', false);
							$("#mmMeterSizeId").attr('disabled', false);
						}

						$("#connectionNo").click(function() {
							$("#searchConnection").prop("disabled", false);
						});

						$("#viewMeterDetail").click(
								function() {
									_openPopUpForm('MeterRestoration.html',
											'getMeterDetails');
								});

						$("#previousMeterCutOff").click(
								function() {
									_openPopUpForm('MeterRestoration.html',
											'getPreviousMeterCutOff');
								});

						$("#searchConnection")
								.click(
										function() {
											

											$("#errorDivId").hide();
											$("#resDate").val("");
											$("#restoreReadingId").val("");
											$("#sanctionNumber").val("");
											$("#meterCutOffReasonId").val("");

											if ($('#connectionNo').val() == "") {
												$("#errorDivId")
														.html(
																getLocalMessage("water.meterCutOff.validationMSG.connectionNo"))
														.show();
												$('#connectionNo').val("");
												$('#consumerName').val("");
												$('#conCategory').val("");
												$('#conPremiseType').val("");
												$('#conSize').val("");
												$('#cutOffReason').val("");
												$('#cutOffDate').val("");
												$('#cutOffReading').val("");
												$("#metered").prop("checked",
														false);
												$("#checkAprv").val("");
												$("#meterSerialNumber").val("");
												$("#binderNumber").val("");
												$("#folioNumber").val("");
											

												return false;
											}

											var URL = 'MeterRestoration.html?getConnectionDetails';
											var requestData = {
												'connectionNo' : $(
														'#connectionNo').val(),
											};
											var result = __doAjaxRequest(URL,
													'POST', requestData, false,
													'json');

											if (result == "N") {
												$("#errorDivId")
														.html(
																getLocalMessage("water.meter.noResultFoundMSG"))
														.show();
												$('#connectionNo').val("");
												$('#consumerName').val("");
												$('#conCategory').val("");
												$('#conPremiseType').val("");
												$('#conSize').val("");
												$('#cutOffReason').val("");
												$('#cutOffDate').val("");
												$('#cutOffReading').val("");
												$("#metered").prop("checked",
														false);

												$("#checkAprv").val("");
												$("#meterSerialNumber").val("");
												$("#binderNumber").val("");
												$("#folioNumber").val("");

												

											} else {
												var splitArray = [];
												splitArray = result.split("~");
												var aprvFlags = splitArray[8];
												var cutStatus = splitArray[9];
												var restoreAprvFlag = splitArray[10];
												var csmrRestoreStaus = splitArray[12];
												var wardWiseStatus = splitArray[13];
												/* if (wardWiseStatus == "N") {
													$('#consumerName').val("");
													$('#conCategory').val("");
													$('#conPremiseType')
															.val("");
													$('#conSize').val("");
													$('#cutOffReason').val("");
													$('#cutOffDate').val("");
													$('#cutOffReading').val("");
													$("#metered").prop(
															"checked", false);
													$("#checkAprv").val("");
													$("#meterSerialNumber")
															.val("");
													$("#errorDivId")
															.html(
																	getLocalMessage("water.cutandrestore.wardWise"))
															.show();

													$("#submitBtn").attr(
															'disabled', true);
												} else */ if (restoreAprvFlag == "P") {
													$('#consumerName').val("");
													$('#conCategory').val("");
													$('#conPremiseType')
															.val("");
													$('#conSize').val("");
													$('#cutOffReason').val("");
													$('#cutOffDate').val("");
													$('#cutOffReading').val("");
													$("#metered").prop(
															"checked", false);
													$("#checkAprv").val("");
													$("#meterSerialNumber")
															.val("");
													$("#binderNumber").val("");
													$("#folioNumber").val("");
													$("#errorDivId")
															.html(
																	getLocalMessage("water.restore.pending.message"))
															.show();

													$("#submitBtn").attr(
															'disabled', true);
												} else if (csmrRestoreStaus == "R"
														|| csmrRestoreStaus == 'undefined'
														|| csmrRestoreStaus == "") {

													$("#errorDivId")
															.html(
																	getLocalMessage("water.cutoff.restore.msg"))
															.show();
													$('#consumerName').val("");
													$('#conCategory').val("");
													$('#conPremiseType')
															.val("");
													$('#conSize').val("");
													$('#cutOffReason').val("");
													$('#cutOffDate').val("");
													$('#cutOffReading').val("");
													$("#metered").prop(
															"checked", false);
													$("#checkAprv").val("");
													$("#meterSerialNumber")
															.val("");
													$("#binderNumber").val("");
													$("#folioNumber").val("");
													$("#submitBtn").attr(
															'disabled', true);

												}

												/* 
												 if (aprvFlags == "P") {
												 
												 $("#errorDivId")
												 .html(
												 getLocalMessage("water.cutoff.pending.msg"))
												 .show();
												 $("#submitBtn").attr(
												 'disabled', true);
												 } else if (aprvFlags == "R"
												 && cutStatus == "C") {
												 $("#errorDivId")
												 .html(
												 getLocalMessage("water.cutoff.reject.msg"))
												 .show();
												 $("#submitBtn").attr(
												 'disabled', true);
												 }

												 else if (aprvFlags == "A"
												 && cutStatus == "R") {
												 $("#errorDivId")
												 .html(
												 getLocalMessage("water.cutoff.restore.msg"))
												 .show();
												 $("#submitBtn").attr(
												 'disabled', true);
												 } else if (restoreAprvFlag == "P") {
												 $("#errorDivId")
												 .html(
												 getLocalMessage("water.restore.pending.msg"))
												 .show();
												 $("#submitBtn").attr(
												 'disabled', true);
												 } */else {
													$("#validationerrordiv")
															.hide();
													$('#consumerName').val(
															splitArray[0]);
													$('#conCategory').val(
															splitArray[1]);
													$('#conPremiseType').val(
															splitArray[2]);
													$('#conSize').val(
															splitArray[3]);
													$('#cutOffReason').val(
															splitArray[4]);
													$('#cutOffDate').val(
															splitArray[5]);
													$('#cutOffReading').val(
															splitArray[6]);
													$('#meterSerialNumber')
															.val(splitArray[11]);
													$('#binderNumber')
													.val(splitArray[14]);
													$('#folioNumber')
													.val(splitArray[15]);
												
													var meteredConn = splitArray[7];

													if (meteredConn == "Y") {
														$("#metered")
																.prop(
																		"checked",
																		true);
														$("#newMeteredRes")
																.prop(
																		"disabled",
																		false);
														$("#viewMeterDetail")
																.attr(
																		'disabled',
																		false);
														//$("#maxMeterReading").attr('disabled',false);
														/* $("#resReading").attr(
																'disabled',
																false);
														$("#sanctionNumber")
																.attr(
																		'disabled',
																		false); */

														$("#hasErrorId").hide();
													} else {
														$("#metered").prop(
																"checked",
																false);
														$("#newMeteredRes")
																.prop(
																		"disabled",
																		true);
														$("#viewMeterDetail")
																.attr(
																		'disabled',
																		true);
														$("#maxMeterReading")
																.attr(
																		'disabled',
																		true);
														$("#newMeterCost")
																.attr(
																		'disabled',
																		true);
														$("#newMeterMake")
																.attr(
																		'disabled',
																		true);
														$("#newMeterNo").attr(
																'disabled',
																true);
														$("#ownership").attr(
																'disabled',
																true);
														/* $("#resReading").attr(
																'disabled',
																true); */
													}
													var date = $("#cutOffDate")
															.val();
													$(".fromDateClass")
															.datepicker(
																	"destroy");
													$(".fromDateClass")
															.datepicker(
																	{
																		dateFormat : 'dd/mm/yy',
																		changeMonth : true,
																		changeYear : true,
																		minDate : date,
																		maxDate : '-0d'

																	});
													removeMeterOptions();
													hideMeterReadingForMeterRestoration();
													$("#previousMeterCutOff")
															.prop("disabled",
																	false);
													$("#submitBtn").attr(
															'disabled', false);
												}
											}

										});

						$("#resetBtnId").click(
								function() {
									/* 	$("#resReading").val("");
										$("#remarks").val("");
										$("#newMeteredRes").val("");
										$("#resDate").val(""); */
									$("#postMethodForm").prop('action', '');
									$("#postMethodForm").prop('action',
											'MeterRestoration.html');
									$("#postMethodForm").submit();
									$('.error-div').hide();

								});

						$("#newMeteredRes").change(function() {
							if ($("#newMeteredRes").is(":checked")) {

								$("#newMeterCheckBoxId").val("Y");
								$("#newMeterCost").attr('disabled', false);
								$("#newMeterMake").attr('disabled', false);
								$("#newMeterNo").attr('disabled', false);
								$("#ownership").attr('disabled', false);
								$("#maxMeterReading").attr('disabled', false);
								$("#mmMeterSizeId").attr('disabled', false);
							} else {

								$("#newMeterCheckBoxId").val("N");
								$("#newMeterCost").attr('disabled', true);
								$("#newMeterMake").attr('disabled', true);
								$("#newMeterNo").attr('disabled', true);
								$("#ownership").attr('disabled', true);
								$("#maxMeterReading").attr('disabled', true);
								$("#mmMeterSizeId").attr('disabled', true);
								$("#newMeterCost").val("");
								$("#newMeterMake").val("");
								$("#newMeterNo").val("");
								$("#ownership").val("");
								$("#maxMeterReading").val("");
								$("#mmMeterSizeId").val("");

							}
						});

					});

/* 	function saveMeterRestorationDetails(element) {

		var status = saveOrUpdateForm(element, "", 'AdminHome.html', 'saveform');
		showHideMeterReadomgAndCheckBox();
		$("#submitBtn").attr('disabled', false);
		return status;
	} */
</script>
<apptags:breadcrumb></apptags:breadcrumb>

<!-- ============================================================== -->
<!-- Start Content here -->
<!-- ============================================================== -->
<div class="content">
	<!-- Start info box -->
	<div class="row">
		<div class="col-md-12">
			<div class="widget">
				<div class="widget-header">

					<h2>
						<spring:message code="water.meterRes.restoration" />
					</h2>
					<!-- <div class="additional-btn">
						<a href="#" data-toggle="tooltip" data-original-title="Help"><i
							class="fa fa-question-circle fa-lg"></i></a>
					</div> -->
				</div>

				<div class="widget-content padding">
					<div class="mand-label clearfix">
						<span><spring:message code="water.fieldwith" /><i class="text-red-1">*</i> <spring:message code="water.ismandtry" /> </span>
					</div>

					<div class="error-div alert alert-danger alert-dismissible" id="errorDivId" style="display: none;">
						<button type="button" class="close" onclick="closeOutErrBox()" aria-label="Close">
							<span aria-hidden="true">&times;</span>
						</button>
					</div>

					<form:form action="MeterRestoration.html" class="form-horizontal form" name="frmMeterRestoration" id="meterRestoration">

						<jsp:include page="/jsp/tiles/validationerror.jsp" />
						<form:hidden path="" id="hasErrorId" value="${command.hasError}" />
						<form:hidden path="" id="meteredConnection" value="${command.meteredFlag}" />
						<form:hidden path="" id="checkAprv" value="${command.aprvFlag}" />
						<form:hidden path="newMeterValidation" id="newMeterCheckBoxId" />

						<div class="panel-group accordion-toggle" id="accordion_single_collapse">

							<div class="panel panel-default">
								<div class="panel-heading">
									<h4 class="panel-title">
										<a data-toggle="collapse" class="" data-parent="#accordion_single_collapse" href="#restoration_details">Meter Details</a>
									</h4>
								</div>
								<div id="restoration_details" class="panel-collapse collapse in">
									<div class="panel-body">



										<div class="form-group">
											<label class="col-sm-2 control-label required-control"><spring:message code="water.ConnectionNo"></spring:message></label>
											<div class="col-sm-4">
												<form:input path="meterCutOffResDTO.connectionNo" type="text" class="form-control" id="connectionNo" maxlength="10"></form:input>
											</div>
											<div class="col-sm-6">
												<button type="button" value="Search" class="btn btn btn-blue-3" id="searchConnection">
													<i class="fa fa-search"> </i> Search
												</button>
											</div>
										</div>
										<div class="form-group">
											<label class="col-sm-2 control-label "><spring:message code="water.consumerName" /></label>
											<div class="col-sm-4">
												<form:input type="text" class="form-control" path="consumerName" id="consumerName"></form:input>
											</div>
											<label class="col-sm-2 control-label"><spring:message code="water.connectiondetails.tariffcategory" /></label>
											<div class="col-sm-4">
												<form:input type="text" class="form-control" path="tarrifCategory" id="conCategory"></form:input>
											</div>
										</div>

										<div class="form-group">
											<%-- <label class="col-sm-2 control-label"><spring:message
													code="water.connectiondetails.premisetype" /></label>
											<div class="col-sm-4">
												<form:input type="text" class="form-control"
													path="premiseType" id="conPremiseType"></form:input>
											</div> --%>

											<label class="col-sm-2 control-label"><spring:message code="water.meter.cutOffReading" /></label>
											<div class="col-sm-4">
												<form:input type="text" class="form-control" path="meterCutOffReading" id="cutOffReading"></form:input>
											</div>

											<label class="col-sm-2 control-label"><spring:message code="water.meter.size" /></label>
											<div class="col-sm-4">
												<form:input type="text" class="form-control" path="meterSize" id="conSize"></form:input>
											</div>
										</div>

										<div class="form-group">
											<label class="col-sm-2 control-label"><spring:message code="water.meter.cutOffReason" /></label>
											<div class="col-sm-4">
												<form:input type="text" class="form-control" path="meterCutOffReason" id="cutOffReason"></form:input>
											</div>
											<label class="col-sm-2 control-label"><spring:message code="water.meter.cutOffDate" /></label>
											<div class="col-sm-4">
												<form:input type="text" class="form-control" path="cutOffDate" id="cutOffDate"></form:input>
											</div>
										</div>

										<div class="form-group">
											<label class="col-sm-2 control-label"><spring:message code="water.connectiondetails.meterSerialNumber" /></label>
											<div class="col-sm-4">
												<form:input type="text" class="form-control" path="meterNumber" id="meterSerialNumber"></form:input>
											</div>
											
											<label class="col-sm-2 control-label"><spring:message code="water.connectiondetails.binderNumber" /></label>
											<div class="col-sm-4">
												<form:input type="text" class="form-control" path="binderNumber" id="binderNumber" disabled="true"></form:input>
											</div>
										</div>
										
										<div class="form-group">
											<label class="col-sm-2 control-label"><spring:message code="water.connectiondetails.folioNumber" /></label>
											<div class="col-sm-4">
												<form:input type="text" class="form-control" path="folioNumber" id="folioNumber" disabled="true"></form:input>
											</div>
										</div>

										<div class="form-group">
											<div class="col-sm-6">
												<label class="checkbox-inline"> <form:checkbox path="meteredFlag" value="Y" id="metered" disabled="true" /> <spring:message code="water.meter.meteredCheckBox" />
												</label>
											</div>
										</div>
									</div>
								</div>
							</div>



							<div class="panel panel-default">
								<div class="panel-heading">
									<h4 class="panel-title">
										<a data-toggle="collapse" class="collapsed" data-parent="#accordion_single_collapse" href="#meter-details"><spring:message code="water.meterRes.details" /></a>
									</h4>
								</div>
								<div id="meter-details" class="panel-collapse collapse in">
									<div class="panel-body">
										<div class="form-group">
											<label class="col-sm-2 control-label required-control"><spring:message code="water.meter.cutOffReason" /></label>
											<div class="col-sm-4">
												<c:set var="baseLookupCode" value="RTR" />
												<form:select path="meterCutOffResDTO.meterRestoreReason" class="form-control" id="meterCutOffReasonId" onclick="showHideMeterDetails(this)">
													<form:option value="0">
														<spring:message code="water.select" />
													</form:option>
													<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
														<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
													</c:forEach>
												</form:select>
											</div>
											<apptags:input path="meterCutOffResDTO.sanctionNumber" labelCode="water.meter.sanctionNumber" isMandatory="true" maxlegnth="12"></apptags:input>

										</div>

										<div class="form-group">
											<label class="col-sm-2 control-label required-control"><spring:message code="water.meterRes.restorationDate" /></label>
											<div class="col-sm-4">
												<div class="input-group">
													<form:input path="meterCutOffResDTO.meterRestoreDate" class="form-control fromDateClass" id="resDate" readonly="true" />
													<label class="input-group-addon" for="cutOffDate"><i class="fa fa-calendar"></i></label>
												</div>
											</div>
											<label class="col-sm-2 control-label required-control"><spring:message code="water.meterRes.restorationReading" /></label>
											<div class="col-sm-4">
												<form:input type="text" class="form-control hasNumber" path="meterCutOffResDTO.cutResRead" id="restoreReadingId" maxlength="12"></form:input>
											</div>
										</div>
										<div class="form-group">
											<label class="col-sm-2 control-label required-control" for=""><spring:message code="water.meterCutOff.upload" /></label>
											<div class="col-sm-4">
												<apptags:formField fieldType="7" fieldPath="meterCutOffResDTO.documentList[0].uploadedDocumentPath" labelCode="" currentCount="0" showFileNameHTMLId="true" fileSize="WORK_COMMON_MAX_SIZE"
													isMandatory="false" maxFileCount="CHECK_LIST_MAX_COUNT" folderName="0" validnFunction="ALL_UPLOAD_VALID_EXTENSION" />
											</div>
										</div>
									</div>
								</div>
							</div>


							<!-- meter details -->
							<div id="selectHideShow">
								<div class="panel panel-default">
									<div class="panel-heading">
										<h4 class="panel-title">
											<a data-toggle="collapse" class="collapsed" data-parent="#accordion_single_collapse" href="#meter-details1"><spring:message code="water.meterRes.newMeter.details" /></a>
										</h4>
									</div>
									<div id="meter-details1" class="panel-collapse collapse in">
										<div class="panel-body">
											<%-- 	<div class="form-group">
												<div class="col-sm-6">
													<label class="checkbox-inline"> <form:checkbox
															path="newMeterResFlag" value="Y" id="newMeteredRes"
															disabled="true" /> <spring:message
															code="water.meterRes.resWithNewMeter" />
													</label>
												</div>

											</div> --%>

											<div class="form-group">
												<label class="col-sm-2 control-label required-control "><spring:message code="water.meterRes.newMeterNo" /></label>
												<div class="col-sm-4">
													<form:input type="text" class="form-control hasNumber" path="meterCutOffResDTO.mmMtrNo" id="newMeterNo" maxlength="15"></form:input>
												</div>
												<label class="col-sm-2 control-label required-control"><spring:message code="water.meterRes.newMeterMake" /></label>
												<%-- <div class="col-sm-4">
												<form:input type="text" class="form-control"
													path="newMeterMasDTO.mmMtrmake" id="newMeterMake"></form:input>
											</div> --%>
												<div class="col-sm-4">
													<c:set var="baseLookupCode" value="MMK" />
													<form:select path="meterCutOffResDTO.mmMtrMake" class="form-control" id="newMeterMake" disabled="true">
														<form:option value="0">
															<spring:message code="water.select" />
														</form:option>
														<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
															<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
														</c:forEach>
													</form:select>
												</div>

											</div>
											<div class="form-group">
												<label class="col-sm-2 control-label "><spring:message code="water.meterRes.newMeterCost" /></label>
												<div class="col-sm-4">
													<form:input type="text" class="form-control hasDecimal" path="meterCutOffResDTO.mmMtrCost" id="newMeterCost" maxlength="10"></form:input>
												</div>
												<label class="col-sm-2 control-label required-control"><spring:message code="water.meter.cutOffMeterMaxReading" /></label>
												<div class="col-sm-4">
													<form:input type="text" class="form-control hasNumber" path="meterCutOffResDTO.mmMaxReading" id="maxMeterReading" maxlength="10"></form:input>
												</div>
											</div>

											<div class="form-group">
												<label class="col-sm-2 control-label required-control "><spring:message code="water.meter.size" /></label>
												<div class="col-sm-4">
													<c:set var="baseLookupCode" value="MSZ" />
													<form:select path="meterCutOffResDTO.mmMeterSizeId" class="form-control" id="mmMeterSizeId" disabled="true">
														<form:option value="0">
															<spring:message code="water.select" />
														</form:option>
														<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
															<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
														</c:forEach>
													</form:select>
												</div>

												<label class="col-sm-2 control-label required-control "><spring:message code="water.meterRes.ownership" /></label>
												<div class="col-sm-4">
													<c:set var="baseLookupCode" value="WMO" />
													<form:select path="meterCutOffResDTO.mmOwnership" class="form-control" id="ownership" disabled="true">
														<form:option value="0">
															<spring:message code="water.select" />
														</form:option>
														<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
															<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
														</c:forEach>
													</form:select>
												</div>
											</div>
											
											<div class="form-group" id="meterManYear">
												<label class="col-sm-2 control-label required-control" for="ManufacturingYear">
												<spring:message code="" text="Meter Manufacturing Year" /></label>
													<div class="col-sm-4 ">
														<c:set var="baseLookupCode" value="MMY" />
														<form:select path="meterCutOffResDTO.manufacturingYearId" cssClass="form-control chosen-select-no-results"
															class="form-control mandColorClass" id="manufacturingYear" data-rule-required="true">
																<form:option value="0"><spring:message code="water.select" /></form:option>
															<c:forEach items="${command.getReversedLevelData(baseLookupCode)}" var="lookUp">
																<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
															</c:forEach>
														</form:select>
													</div>
											</div>
										</div>
									</div>

								</div>
							</div>
						</div>
						<div class="text-center padding-top-10">
							<button type="button" class="btn btn-success" id="submitBtn" onclick="saveMeterRestorationDetails(this);">
								<spring:message code="water.btn.submit" />
							</button>
							<button type="button" class="btn btn-danger" id="resetBtnId">
								<spring:message code="water.btn.reset" />
							</button>
							<%-- <apptags:backButton url="AdminHome.html"></apptags:backButton> --%>

						</div>


						<%-- <c:if test='${(command.appovalStatus != null) && (command.appovalStatus == "P") && (command.approvalViewFlag == "A")}'>
							<div class="panel-group accordion-toggle" id="accordion_single_collapse">
								<apptags:CheckerAction hideForward="true"></apptags:CheckerAction>
							</div>
							<div class="text-center widget-content padding">
								<button type="button" id="save" class="btn btn-success" onclick="saveMeterRestorationDetails(this);">
									<spring:message code="water.btn.submit" text="" />
								</button>
								<button type="button" class="button-input btn btn-danger"
									name="button-Cancel" value="Cancel"
									onclick="window.location.href='AdminHome.html'"
									id="button-Cancel">
									<spring:message code="water.btn.back" text="" />
								</button>
							</div>
						</c:if> --%>
					</form:form>
				</div>
			</div>
		</div>
	</div>
</div>
