
<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/water/meterCutOffRestore.js"></script>
<script type="text/javascript" src="js/mainet/file-upload.js"></script>

<script type="text/javascript">
	$(document)
			.ready(
					function() {
						$('.lessthancurrdate').datepicker({
							dateFormat : 'dd/mm/yy',
							changeMonth : true,
							changeYear : true,
							maxDate : '-0d',
							yearRange : "-100:-0",
						});

						$("#submitBtn").attr('disabled', true);
						$('input[type=text]').attr('disabled', true);
						$("#cutOffDate").attr('disabled', false);
						$("#connectionNo").attr('disabled', false);
						//$("#meterCutOffReading").attr('disabled', true);
						$("#sanctionNumber").attr('disabled', false);

						$("#meterStatus").prop("disabled", true);
						$("#searchConnection").prop("disabled", true);
						$("#billingActive").prop("checked", true);

						/* 	$("#meterCutOffReading").attr('disabled', true);
						 */$("#meterReadingStatusActive").prop("checked", false);
						//$("#submitBtn").attr('disabled', true);
						var meter = $("#meteredConnection").val();
						var error = $("#hasErrorId").val();
						if (error == "Y") {
							$("#previousMeterCutOff").prop("disabled", false);
							$("#searchConnection").prop("disabled", false);
							if (meter == "Y") {
								$("#viewMeterDetail").prop('disabled', false);
								$("#cutOffReading").prop("disabled", false);
								$("#meterStatus").prop("disabled", false);
							}
						}

						$("#connectionNo").click(function() {
							$("#searchConnection").prop("disabled", false);
						});

						$("#viewMeterDetail").click(
								function() {
									_openPopUpForm('MeterCutOFF.html',
											'getMeterDetails');
								});

						$("#previousMeterCutOff").click(
								function() {
									_openPopUpForm('MeterCutOFF.html',
											'getPreviousMeterCutOff');
								});

						$("#searchConnection")
								.click(
										function() {
											
											$("#errorDivId").hide();
											$("#cutOffDate").val("");
											$("#meterCutOffReading").val("");
											$("#sanctionNumber").val("");
											$("#cutOffReason").val("");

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
												$("#metered").prop("checked",
														false);
												$("#billingActive").prop(
														"checked", false);
												$("#binderNumber").val("");
												$("#folioNumber").val("");
												
												$("#meterSerialNumber").val("");
												$("#wardName").val("");
												$("#checkAprv").val("");
												return false;
											}

											var URL = 'MeterCutOFF.html?getConnectionDetails';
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
												$("#metered").prop("checked",
														false);
												$("#billingActive").prop(
														"checked", false);
												$("#binderNumber").val("");
												$("#folioNumber").val("");
												$("#meterSerialNumber").val("");
												$("#wardName").val("");
												$("#checkAprv").val("");
											} else {
												
												var splitArray = [];
												splitArray = result.split("~");
												var aprvFlags = splitArray[8];
												var cutStatus = splitArray[9];
												var csmrCutStatus = splitArray[10];
												var wardWiseStatus = splitArray[11];
											/* 	if (wardWiseStatus == "N") {
													$("#errorDivId")
															.html(
																	getLocalMessage("water.cutandrestore.wardWise"))
															.show();

													$('#consumerName').val("");
													$('#conCategory').val("");
													$('#conPremiseType')
															.val("");
													$('#conSize').val("");
													$("#metered").prop(
															"checked", false);
													$("#billingActive").prop(
															"checked", false);
													$("#binderNumber").val("");
													$("#meterSerialNumber")
															.val("");
													$("#wardName").val("");
													$("#checkAprv").val("");
													$("#submitBtn").attr(
															'disabled', true);
												} else */ if (csmrCutStatus == "C"
														|| (aprvFlags == "P" && cutStatus == "C")) {
													$("#errorDivId")
															.html(
																	getLocalMessage("water.meterCutOff.validationMSG.connectionAlreadyCut"))
															.show();

													$('#consumerName').val("");
													$('#conCategory').val("");
													$('#conPremiseType')
															.val("");
													$('#conSize').val("");
													$("#metered").prop(
															"checked", false);
													$("#billingActive").prop(
															"checked", false);
													$("#binderNumber").val("");
													$("#folioNumber").val("");
													$("#meterSerialNumber")
															.val("");
													$("#wardName").val("");
													$("#checkAprv").val("");
													$("#submitBtn").attr(
															'disabled', true);
												}
												/* if ((aprvFlags == "A"
														&& cutStatus == "C") ||csmrCutStatus=="C" ) {
													$("#errorDivId")
															.html(
																	getLocalMessage("water.meterCutOff.validationMSG.connectionAlreadyCut"))
															.show();
													$("#submitBtn").attr(
															'disabled', true);

												} else if (aprvFlags == "P"
														&& cutStatus == "C") {
													$("#errorDivId")
															.html(
																	getLocalMessage("water.meterCutOff.validationMSG.connectionAlreadyCut"))
															.show();
													$("#submitBtn").attr(
															'disabled', true);

												}

												 */else {
													
													$("#validationerrordiv")
															.hide();
													var splitArray = [];
													splitArray = result
															.split("~");
													$('#consumerName').val(
															splitArray[0]);
													$('#conCategory').val(
															splitArray[1]);
													$('#conPremiseType').val(
															splitArray[2]);
													$('#conSize').val(
															splitArray[3]);
													$("#binderNumber").val(
															splitArray[6]);
													$("#meterSerialNumber")
															.val(splitArray[5]);
													$("#wardName").val(
															splitArray[7]);
													$("#folioNumber").val(
															splitArray[13]);
													var meteredConn = splitArray[4];
													var meterCutOffDateId=splitArray[12];
													if (meteredConn == "Y") {
														$("#metered")
																.prop(
																		"checked",
																		true);
														$("#viewMeterDetail")
																.attr(
																		'disabled',
																		false);
														$("#cutOffReading")
																.attr(
																		'disabled',
																		false);
														$("#meterStatus").prop(
																"disabled",
																false);
													} else {
														$("#metered").prop(
																"checked",
																false);
														$("#viewMeterDetail")
																.attr(
																		'disabled',
																		true);
														$("#cutOffReading")
																.attr(
																		'disabled',
																		true);
														$("#meterStatus").prop(
																"disabled",
																true);
														$("#cutOffReading")
																.val("");
														$("#meterStatus").val(
																"");
													}
													$(".lessthancurrdate")
															.datepicker(
																	"destroy");
													$(".lessthancurrdate")
															.datepicker(
																	{
																		dateFormat : 'dd/mm/yy',
																		changeMonth : true,
																		changeYear : true,
																		minDate : meterCutOffDateId,
																		maxDate : '-0d'

																	});
													showHideCutMeterReadingCheckBox();
													removeCTRMeterOptions();

													$("#previousMeterCutOff")
															.prop("disabled",
																	false);
													if (error == "Y") {
														$("#hasErrorId").prop(
																"disabled",
																true);
													}
													$('.error-div').hide();
													$("#submitBtn").attr(
															'disabled', false);

												}
											}

										});

						$("#resetBtnId").click(
								function() {
									$("#postMethodForm").prop('action', '');
									$("#postMethodForm").prop('action',
											'MeterCutOFF.html');
									$("#postMethodForm").submit();
									$('.error-div').hide();

								});

					});

	function saveMeterCutOffDetails(element) {
		
		var status = saveOrUpdateForm(element, "", 'AdminHome.html', 'saveform');
		showHideMeterReadomgAndCheckBox();
		$("#submitBtn").attr('disabled', false);
		return status;
	}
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
						<spring:message code="water.meter.cutOff" />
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

					<div class="alert alert-danger alert-dismissible" id="errorDivId" style="display: none;">
						<ul>
							<li></li>
						</ul>
						<button type="button" class="close" onclick="closeOutErrBox()" aria-label="Close">
							<span aria-hidden="true">&times;</span>
						</button>
					</div>

					<form:form action="MeterCutOFF.html" class="form-horizontal" name="frmMeterCutOFF" id="meterCutOFF">

						<jsp:include page="/jsp/tiles/validationerror.jsp" />

						<form:hidden path="" id="hasErrorId" value="${command.hasError}" />
						<form:hidden path="" id="meteredConnection" value="${command.meteredFlag}" />
						<form:hidden path="" id="checkAprv" value="${command.aprvFlag}" />


						<div class="panel-group accordion-toggle" id="accordion_single_collapse">

							<div class="panel panel-default">
								<div class="panel-heading">
									<h4 class="panel-title">
										<a data-toggle="collapse" class="" data-parent="#accordion_single_collapse" href="#meter-details">Meter Details</a>
									</h4>
								</div>



								<div id="meter-details" class="panel-collapse collapse in">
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

											<label class="col-sm-2 control-label"><spring:message code="water.connectiondetails.wardName"></spring:message></label>
											<div class="col-sm-4">
												<form:input type="text" class="form-control" path="wardName" id="wardName"></form:input>
											</div>

											<label class="col-sm-2 control-label"><spring:message code="water.meter.size" /></label>
											<div class="col-sm-4">
												<form:input type="text" class="form-control" path="meterSize" id="conSize"></form:input>
											</div>
										</div>

										<div class="form-group">

											<label class="col-sm-2 control-label"><spring:message code="water.connectiondetails.binderNumber" /></label>
											<div class="col-sm-4">
												<form:input type="text" class="form-control" path="binderNumber" id="binderNumber" disabled="true"></form:input>
											</div>
											
											<label class="col-sm-2 control-label"><spring:message code="water.connectiondetails.folioNumber" /></label>
											<div class="col-sm-4">
												<form:input type="text" class="form-control" path="folioNumber" id="folioNumber" disabled="true"></form:input>
											</div>
											</div>
											<div class="form-group">
											<label class="col-sm-2 control-label"><spring:message code="water.connectiondetails.meterSerialNumber" /></label>
											<div class="col-sm-4">
												<form:input type="text" class="form-control" path="meterNumber" id="meterSerialNumber"></form:input>
											</div>
										</div>


										<%-- <div class="form-group">

											<label class="col-sm-2 control-label"><spring:message
													code="water.connectiondetails.wardName"></spring:message></label>
											<div class="col-sm-4">
												<form:input type="text" class="form-control" path="wardName"
													id="wardName"></form:input>
											</div>
										</div> --%>



										<div class="form-group">
											<div class="col-sm-6">
												<label class="checkbox-inline"> <form:checkbox path="meteredFlag" value="Y" id="metered" disabled="true" /> <spring:message code="water.meter.meteredCheckBox" />
												</label>
											</div>
										</div>

									</div>
									<%-- <div class="text-center">
										<button type="button" value=View class="btn btn-blue-2"
											id="viewMeterDetail" disabled="disabled">
											<spring:message code="water.met.det" />
										</button>
										<button type="button" value=View class="btn btn-blue-2"
											id="previousMeterCutOff" disabled="disabled">
											<spring:message code="water.meter.cututOffPreviousDetails" />
										</button>
									</div> --%>
								</div>

							</div>

							<div class="panel panel-default">
								<div class="panel-heading">
									<h4 class="panel-title">
										<a data-toggle="collapse" class="collapsed" data-parent="#accordion_single_collapse" href="#cut-off"><spring:message code="water.meter.cutOffDetails" /></a>
									</h4>
								</div>
								<div id="cut-off" class="panel-collapse collapse in">
									<div class="panel-body">
										<c:set var="cutMeterRead" value="${command.noMeterReading}"></c:set>
										<form:hidden path="" id="cutMeterRead" value="${cutMeterRead}" />
										<div class="form-group">
											<div class="col-sm-6">
												<label class="checkbox-inline"> <form:checkbox path="noMeterReading" value="Y" id="cutMeterReadingNotAvailable" onclick="showHideMeterReading()" /> <spring:message
														code="water.cut.meter.reading.not.available" />
												</label>
											</div>
										</div>

										<div class="form-group">
											<label class="col-sm-2 control-label required-control"><spring:message code="water.meter.cutOffReason" /></label>
											<div class="col-sm-4">
												<c:set var="baseLookupCode" value="CTR" />
												<form:select path="meterCutOffResDTO.meterCutOffReason" class="form-control" id="cutOffReason">
													<form:option value="0">
														<spring:message code="water.select" />
													</form:option>
													<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
														<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
													</c:forEach>
												</form:select>
											</div>
											<%-- <apptags:lookupField isMandatory="true"
												selectOptionLabelCode="water.select"
												showOnlyLabel="water.meter.cutOffReason"
												items="${command.getLevelData(baseLookupCode)}"
												path="meterCutOffResDTO.meterCutOffReason"></apptags:lookupField> --%>


											<%-- <label class="col-sm-2 control-label required-control "><spring:message code="water.met.status"/></label>
							<div class="col-sm-4">
										<c:set var="baseLookupCode" value="MST" />
										<form:select path="meterCutOffResDTO.meterStatus" class="form-control" id="meterStatus" disabled="true" >
											<form:option value="0"><spring:message code="water.select"/></form:option>
												<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
													<form:option value="${lookUp.lookUpId}"
																code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
												</c:forEach>
										</form:select>
							</div> --%>
											<label class="col-sm-2 control-label required-control"><spring:message code="water.meter.cutOffDate" /></label>
											<div class="col-sm-4">
												<div class="input-group">
													<form:input path="meterCutOffResDTO.cutResDate" class="form-control lessthancurrdate" id="cutOffDate" readonly="true" />
													<label class="input-group-addon " for="cutOffDate"><i class="fa fa-calendar"></i></label>
												</div>
											</div>

										</div>


										<div class="form-group">
											<apptags:input path="meterCutOffResDTO.meterCutOffReading" labelCode="water.meter.cutOffReading" cssClass="hasNumber" isMandatory="true" maxlegnth="12" isDisabled="false" />

											<apptags:input path="meterCutOffResDTO.sanctionNumber" labelCode="water.meter.sanctionNumber" isMandatory="true" isDisabled="false" maxlegnth="12"></apptags:input>

											<%-- <apptags:input labelCode="water.meter.sanctionNumber"
												path="meterCutOffResDTO.sanctionNumber" isMandatory="true"
												isDisabled="false"></apptags:input> --%>
										</div>
										<%-- 	<div class="form-group">
											<apptags:fileUpload fieldPath="" labelCode=""></apptags:fileUpload>
											<apptags:filedownload filename="" filePath="" actionUrl=""></apptags:filedownload>
										</div> --%>


										<div class="form-group">

											<%-- 
											<div class="col-sm-4">
												<label class="checkbox-inline"> <form:checkbox
														path="meterReadingStatus" value="N" id="meterReadingStatusActive" disabled="true" />
													<spring:message
														code="water.cutoff.meterReading.NotAvailable" />
												</label>
											</div> --%>
											<div class="col-sm-4">
												<label class="checkbox-inline"> <form:checkbox path="billingActiveFlag" value="Y" id="billingActive" /> <spring:message code="water.meterCutOff.field.billingActive" />
												</label>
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
						</div>
						<div class="text-center padding-top-10">
							<button type="button" class="btn btn-success" id="submitBtn" onclick="saveMeterCutOffDetails(this);">
								<spring:message code="water.btn.submit" />
							</button>
							<button type="button" class="btn btn-danger" id="resetBtnId">
								<spring:message code="water.btn.reset" />
							</button>
							<%-- <apptags:backButton url="AdminHome.html"></apptags:backButton> --%>

						</div>


					</form:form>
				</div>
			</div>
		</div>
	</div>
</div>
