
<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/water/meterCutOffRestore.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/workflow/chekerAction.js"></script>
<script type="text/javascript">
	$(document).ready(function() {

		$('.lessthancurrdate').datepicker({
			dateFormat : 'dd/mm/yy',
			changeMonth : true,
			changeYear : true,
			maxDate : '-0d',
			yearRange : "-100:-0",
		});

		$('input[type=text]').attr('disabled', true);
		$("#resDate").attr('disabled', true);
		$("#connectionNo").attr('disabled', true);
		//$("#meterStatus").prop("disabled", true);
		$("#searchConnection").prop("disabled", true);
		var meter = $("#meteredConnection").val();
		var error = $("#hasErrorId").val();
		if (error == "Y") {
			$("#previousMeterCutOff").prop("disabled", false);
			$("#searchConnection").prop("disabled", false);
			if (meter == "Y") {
				$("#viewMeterDetail").prop('disabled', false);
				$("#resReading").prop("disabled", false);
				$("#newMeteredRes").prop("disabled", false);
			}
		}

		if ($("#newMeterCheckBoxId").val() == "Y") {
			$("#selectHideShow1").show();
			$("#newMeterCost").attr('disabled', true);
			$("#newMeterMake").attr('disabled', true);
			$("#newMeterNo").attr('disabled', true);
			$("#ownership").attr('disabled', true);
			$("#maxMeterReading").attr('disabled', true);
			$("#mmMeterSizeId").attr('disabled', true);
		} else {
			$("#selectHideShow1").hide();
		}
		$("#resetBtnId").click(function() {
			$("#resReading").val("");
			$("#remarks").val("");
			$("#newMeteredRes").val("");
			$("#resDate").val("");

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
				$("#newMeteredRes").val("N");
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

		var decisionSendBack = $("#sendBackEditOption").val();

		if (decisionSendBack == "Y") {
			
			$("#resDate").attr("disabled", false);
			$("#resReading").prop("disabled", false);
			$("#sanctionNumber").prop("disabled", false);
			$("#meterRestoreReason_id").prop("disabled", false);
			$("#newMeterCost").attr('disabled', false);
			$("#newMeterMake").attr('disabled', false);
			$("#newMeterNo").attr('disabled', false);
			$("#ownership").attr('disabled', false);
			$("#maxMeterReading").attr('disabled', false);
			$("#mmMeterSizeId").attr('disabled', false);
			var date = $("#cutOffDate").val();
			var parts = date.split("/");
			$(".lessthancurrdate").datepicker("destroy");
			$(".lessthancurrdate").datepicker({
				dateFormat : 'dd/mm/yy',
				changeMonth : true,
				changeYear : true,
				minDate : new Date(parts[2], parts[1] - 1, parts[0]),
				maxDate : '-0d'

			});
		}

	});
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
						<form:hidden path="" id="meteredConnection" value="${meterCutOffResDTO.meteredFlag}" />
						<form:hidden path="newMeterValidation" id="newMeterCheckBoxId" />
						<form:hidden path="sendBackEdit" id="sendBackEditOption" value="${command.sendBackEdit}" />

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
												<form:input path="meterCutOffResDTO.connectionNo" type="text" class="form-control" id="connectionNo" disabled="true"></form:input>
											</div>
											<!-- 	<div class="col-sm-6">
												<button type="button" value="Search"
													class="btn btn btn-blue-3" id="searchConnection">
													<i class="fa fa-search"> </i> Search
												</button>
											</div> -->
										</div>
										<div class="form-group">
											<label class="col-sm-2 control-label "><spring:message code="water.consumerName" /></label>
											<div class="col-sm-4">

												<form:input type="text" class="form-control" path="meterCutOffResDTO.consumerName" id="consumerName" disabled="true"></form:input>
											</div>
											<label class="col-sm-2 control-label"><spring:message code="water.connectiondetails.tariffcategory" /></label>
											<div class="col-sm-4">
												<form:input type="text" class="form-control" path="meterCutOffResDTO.tarrifCategory" id="conCategory" disabled="true"></form:input>
											</div>
										</div>
										<div class="form-group">
											<%-- <label class="col-sm-2 control-label"><spring:message
													code="water.connectiondetails.premisetype" /></label>
											<div class="col-sm-4">
												<form:input type="text" class="form-control"
													path="premiseType" id="conPremiseType" disabled="true"></form:input>
											</div> --%>

											<label class="col-sm-2 control-label"><spring:message code="water.meter.cutOffReading" /></label>
											<div class="col-sm-4">
												<form:input type="text" class="form-control" path="meterCutOffResDTO.meterCutOffReading" id="cutOffReading" disabled="true"></form:input>
											</div>

											<label class="col-sm-2 control-label"><spring:message code="water.meter.size" /></label>
											<div class="col-sm-4">
												<form:input type="text" class="form-control" path="meterCutOffResDTO.consumerMeterSize" id="conSize" disabled="true"></form:input>
											</div>
										</div>
										<div class="form-group">
											<label class="col-sm-2 control-label"><spring:message code="water.meter.cutOffReason" /></label>
											<div class="col-sm-4">
												<form:input type="text" class="form-control" path="meterCutOffResDTO.cutOffReasonDesc" id="cutOffReason" disabled="true"></form:input>
											</div>
											<label class="col-sm-2 control-label"><spring:message code="water.meter.cutOffDate" /></label>
											<div class="col-sm-4">
												<form:input type="text" class="form-control" path="meterCutOffResDTO.cutOffDate" id="cutOffDate" disabled="true"></form:input>
											</div>
										</div>
										<div class="form-group">

											<label class="col-sm-2 control-label"><spring:message code="water.connectiondetails.binderNumber" /></label>
											<div class="col-sm-4">
												<form:input type="text" class="form-control" path="binderNumber" id="binderNumber" value="${command.binderNumber}" disabled="true"></form:input>
											</div>
											
											<label class="col-sm-2 control-label"><spring:message code="water.connectiondetails.folioNumber" /></label>
											<div class="col-sm-4">
												<form:input type="text" class="form-control" path="folioNumber" id="folioNumber" value="${command.folioNumber}" disabled="true"></form:input>
											</div>
											</div>

										<div class="form-group">
											<label class="col-sm-2 control-label"><spring:message code="water.connectiondetails.meterSerialNumber" /></label>
											<div class="col-sm-4">
												<form:input type="text" class="form-control" path="meterCutOffResDTO.meterNo" id="meterSerialNumber" disabled="true"></form:input>
											</div>
										</div>

										<%-- 										<div class="form-group">
											<label class="col-sm-2 control-label"><spring:message
													code="water.meter.cutOffReading" /></label>
											<div class="col-sm-4">
												<form:input type="text" class="form-control"
													path="meterCutOffReading" id="cutOffReading"
													disabled="true"></form:input>
											</div>
										</div>
 --%>
										<div class="form-group">
											<div class="col-sm-6">
												<label class="checkbox-inline"> <form:checkbox path="meterCutOffResDTO.meteredFlag" value="Y" id="metered" disabled="true" /> <spring:message code="water.meter.meteredCheckBox" />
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
											<label class="col-sm-2 control-label required-control"><spring:message code="water.meterRes.restorationDate" /></label>
											<div class="col-sm-4">
												<div class="input-group">
													<form:input path="meterCutOffResDTO.meterRestoreDate" class="form-control lessthancurrdate dateclas" id="resDate" disabled="true"/>
													<label class="input-group-addon" for="cutOffDate"><i class="fa fa-calendar"></i></label>
												</div>
											</div>
											<label class="col-sm-2 control-label required-control"><spring:message code="water.meterRes.restorationReading" /></label>
											<div class="col-sm-4">
												<form:input type="text" class="form-control hasNumber" path="meterCutOffResDTO.cutResRead" id="resReading" disabled="true"></form:input>
											</div>
										</div>
										<div class="form-group">
											<label class="col-sm-2 control-label required-control"><spring:message code="water.meter.cutOffReason" /></label>
											<div class="col-sm-4">
												<c:set var="baseLookupCode" value="RTR" />
												<form:select path="meterCutOffResDTO.meterRestoreReason" class="form-control" id="meterRestoreReason_id" disabled="true" onclick="showHideMeterDetailsForSendBackEdit(this)">
													<form:option value="0">
														<spring:message code="water.select" />
													</form:option>
													<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
														<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
													</c:forEach>
												</form:select>
											</div>
											<apptags:input path="meterCutOffResDTO.sanctionNumber" labelCode="water.meter.sanctionNumber" isMandatory="true" isDisabled="true"></apptags:input>

										</div>
									</div>

									<div class="panel-body">
										<fieldset class="fieldRound">
											<div class="overflow">
												<div class="table-responsive">
													<table class="table table-hover table-bordered table-striped">
														<tbody>
															<tr>

																<th><label class="tbold"><spring:message code="label.checklist.docname" text="Document Name" /></label></th>

																<th><label class="tbold"><spring:message code="" text="View Documents" /></label></th>

															</tr>
															<c:forEach items="${command.documentList}" var="lookUp" varStatus="lk">

																<tr>
																	<td align="center"><label>${lookUp.attFname}</label></td>
																	<td align="center">
																		<div id="docs_${lk}" class="">
																			<apptags:filedownload filename="${lookUp.attFname}" filePath="${lookUp.attPath}" dmsDocId="${lookUp.dmsDocId}" actionUrl="MeterRestoration.html?Download"></apptags:filedownload>
																		</div>
																	</td>
																</tr>
															</c:forEach>
														</tbody>
													</table>
												</div>
											</div>
										</fieldset>
									</div>
								</div>
							</div>

							<!-- meter details -->
							<div id="selectHideShow1">
								<div class="panel panel-default">
									<div class="panel-heading">
										<h4 class="panel-title">
											<a data-toggle="collapse" class="collapsed" data-parent="#accordion_single_collapse" href="#meter-details1"><spring:message code="water.meterRes.newMeter.details" /></a>
										</h4>
									</div>
									<div id="meter-details1" class="panel-collapse collapse in">
										<div class="panel-body">
											<div class="form-group">
												<label class="col-sm-2 control-label required-control "><spring:message code="water.meterRes.newMeterNo" /></label>
												<div class="col-sm-4">
													<form:input type="text" class="form-control " path="meterCutOffResDTO.mmMtrNo" id="newMeterNo" disabled="true"></form:input>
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
												<label class="col-sm-2 control-label"><spring:message code="water.meterRes.newMeterCost" /></label>
												<div class="col-sm-4">
													<form:input type="text" class="form-control hasDecimal" path="meterCutOffResDTO.mmMtrCost" id="newMeterCost" disabled="true"></form:input>
												</div>
												<label class="col-sm-2 control-label required-control"><spring:message code="water.meter.cutOffMeterMaxReading" /></label>
												<div class="col-sm-4">
													<form:input type="text" class="form-control hasNumber" path="meterCutOffResDTO.mmMaxReading" id="maxMeterReading" disabled="true"></form:input>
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
												<label class="col-sm-2 control-label required-control" for="ManufacturingYear"><spring:message code="" text="Meter Manufacturing Year" /></label>
												<div class="col-sm-4 ">
													<c:set var="baseLookupCode" value="MMY" />
													<form:select path="meterCutOffResDTO.manufacturingYearId" cssClass="form-control chosen-select-no-results"
														class="form-control mandColorClass" id="manufacturingYear" data-rule-required="true" disabled="true">
															<form:option value="0"><spring:message code="water.select" /></form:option>
														<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
															<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
														</c:forEach>
													</form:select>
												</div>
											</div>
										</div>
									</div>

								</div>
							</div>
							<h4>Remark</h4>
							<div class="form-group">

								<%-- 		<c:if test="${command.meterCutOffResDTO.userDecision.size() != 0}">
									<label for="" class="col-sm-2 control-label required-control"><spring:message code="" text="User Decision" /></label>
									<div class="col-sm-4">
										<c:forEach var="rmrkAO" items="${command.meterCutOffResDTO.userDecision}" varStatus="status">
											<input type="text" value="${command.meterCutOffResDTO.userDecision[status.index]}" class="form-control margin-bottom-5" readonly="readonly" />
										</c:forEach>
									</div>
								</c:if> --%>

								<c:if test="${command.meterCutOffResDTO.remarkDate.size() != 0}">
									<label for="" class="col-sm-2 control-label required-control"><spring:message code="" text="Action Date" /></label>
									<div class="col-sm-4">
										<c:forEach var="rmrkAO" items="${command.meterCutOffResDTO.remarkDate}" varStatus="status">
											<input type="text" value="${command.meterCutOffResDTO.remarkDate[status.index]}" class="form-control margin-bottom-5" readonly="readonly" />
										</c:forEach>
									</div>
								</c:if>

								<c:if test="${command.meterCutOffResDTO.remarks.size() != 0}">
									<label for="" class="col-sm-2 control-label required-control"><spring:message code="forefeiture.remark.AEWW" text="Remarks By AEWW" /></label>
									<div class="col-sm-4">
										<c:forEach var="rmrkAEWW" items="${command.meterCutOffResDTO.remarks}" varStatus="status">
											<input type="text" value="${command.meterCutOffResDTO.remarks[status.index]}" class="form-control margin-bottom-5" readonly="readonly" />
										</c:forEach>
									</div>
								</c:if>
							</div>
							<!--Code Change For Maker And Checker Edit  Start -->

							<%---------------------------------Checker option Start----------------------------------------%>
							<div class="panel panel-default">
								<div class="panel-heading">
									<h4 class="panel-title">
										<a data-toggle="collapse" class="" data-parent="#accordion_single_collapse" href="#CheckAction"><spring:message code="workflow.checkAct.userAct" /></a>
									</h4>
								</div>

								<c:if test="${command.meterCutOffResDTO.workFlowStatus ne 'Initiator'}">
									<%-- 	<apptags:CheckerAction hideForward="true"></apptags:CheckerAction> --%>

									<c:set var="radioButtonsRequired" value="Approve" />
									<c:set var="radioButtonsRequiredVal" value="APPROVED" />

									<c:if test="${!hideRejection}">
										<c:set var="radioButtonsRequired" value="${radioButtonsRequired},Reject" />
										<c:set var="radioButtonsRequiredVal" value="${radioButtonsRequiredVal},REJECTED" />
									</c:if>
									<c:if test="${!hideSendback}">
										<c:set var="radioButtonsRequired" value="${radioButtonsRequired},Send Back" />
										<c:set var="radioButtonsRequiredVal" value="${radioButtonsRequiredVal},SEND_BACK" />
									</c:if>

									<div class="panel-body">
										<div class="form-group">
											<apptags:radio cssClass="addInfo" radioLabel="${radioButtonsRequired}" radioValue="${radioButtonsRequiredVal}" labelCode="work.estimate.approval.decision" path="workflowActionDto.decision"
												changeHandler="loadDataBasedOnDecision(this);addCommentInMeterMeterRestoreApproval(this);"></apptags:radio>
										</div>
										<%---------------------------------SendBack option----------------------------------------%>

									<%-- 	<div id="sendBack">
											<div class="form-group">
												<label class="col-sm-2 control-label" for="ownershiptype"><spring:message code="workflow.checkAct.event" /></label>
												<div class="col-sm-4">
													<form:select path="" class="form-control" id="serverEvent" onchange="loadAllEmpBasedOnEvent(this)">
														<form:option value="0">Select Event</form:option>
														<c:forEach items="${command.getWorkflowEventEmpList()}" var="lookUp" varStatus="key">
															<form:option value="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
														</c:forEach>
													</form:select>
												</div>
												<div id="sendBackEmp">
													<label class="col-sm-2 control-label" for="ownershiptype"><spring:message code="workflow.checkAct.emp" /></label>
													<div class="col-sm-4">
														<form:select path="workflowActionDto.sendBackToEmployee" class="form-control" multiple="multiple" id="eventEmp">
															<c:forEach items="${command.getCheckActMap()}" var="entry" varStatus="key">
																<form:option value="${entry.key}">${entry.value}</form:option>
															</c:forEach>
														</form:select>
													</div>
												</div>
											</div>
										</div> --%>

										<%---------------------------------Common Comment----------------------------------------%>

										<form:hidden id="selectedServerEvent" path="" value="${command.workflowActionDto.sendBackToGroup}_${command.workflowActionDto.sendBackToLevel}" />
									</div>
								</c:if>
								<c:if test="${command.meterCutOffResDTO.workFlowStatus eq 'Initiator'}">
									<input type="hidden" value="SUBMITTED" id="decisionInitiator">
									<form:hidden path="workflowActionDto.decision" value="SUBMITTED" />
									<form:hidden id="selectedServerEvent" path="" value="${command.workflowActionDto.sendBackToGroup}_${command.workflowActionDto.sendBackToLevel}" />
								</c:if>
								<div class="form-group padding-top-20">
									<apptags:textArea labelCode="workflow.checkAct.remark" path="workflowActionDto.comments" isMandatory="true" cssClass="mandColorClass comment" maxlegnth="200" />
								</div>

							</div>

							<div class="text-center padding-bottom-20" id="divSubmit">
								<button type="button" class="btn btn-success" onclick="saveMeterRestorationForm(this)" id="submit">
									<spring:message code="water.btn.submit" />
								</button>
								<input type="button" class="btn btn-danger" onclick="window.location.href='AdminHome.html'" value="Cancel" />
							</div>
						</div>
					</form:form>
				</div>
			</div>
		</div>
	</div>
</div>
