
<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/workflow/chekerAction.js"></script>
<script type="text/javascript" src="js/water/meterCutOffRestore.js"></script>

<script type="text/javascript">
	$(document)
			.ready(
					function() {
						

						$('input[type=text]').attr('disabled', true);
						$("#cutOffDate").attr('disabled', true);
						$("#connectionNo").attr('disabled', true);
						$("#cutMeterReadingNotAvailable_id").prop("disabled",
								true);
						$("#meterCutOffReading_id").attr('disabled', true);
						$("#sanctionNumber").attr('disabled', true);

						//$("#meterStatus").prop("disabled", true);
						$("#searchConnection").prop("disabled", true);
						$("#billingActive").prop("checked", true);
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

						$("#resetBtnId").click(function() {
							$("#cutOffReading").val("");
							$("#remarks").val("");
							$("#meterStatus").val("");
							$("#cutOffDate").val("");
							$("#meterCutOffReading_id").val("");
							$("#sanctionNumber").val("");

						});
						
						var decisionSendBack = $("#sendBackEditOption").val();
						if (decisionSendBack == "Y") {

							if (meter == "Y") {
								if (!$("#metered").prop("checked")) {
									$("#cutMeterReadingNotAvailable_id").prop(
											"checked", true);
									$("#meterCutOffReading_id").attr(
											'disabled', true);
								} else {
									$("#cutMeterReadingNotAvailable_id").prop(
											"checked", false);
									$("#meterCutOffReading_id").attr(
											'disabled', false);
								}
							} else {
								$("#cutMeterReadingNotAvailable_id").prop(
										"checked", true);
								$("#meterCutOffReading_id").attr('disabled',
										true);
							}
							$("#cutMeterReadingNotAvailable_id").attr(
									"disabled", false);
							$("#cutOffDate").prop("disabled", false);
							$("#sanctionNumber").prop("disabled", false);
							$("#meterCutOffReasonId").prop("disabled", false);

						}
						if ($("#metered").prop("checked")) {
							if ($("#cutMeterReadingNotAvailable_id").prop(
									"checked")) {

								$("#cutMeterReadingNotAvailable_id").prop(
										"checked", true);
								$("#meterCutOffReading_id").attr('disabled',
										true);
							} else {
								$("#cutMeterReadingNotAvailable_id").prop(
										"checked", false);
								$("#meterCutOffReading_id").attr('disabled',
										true);

							}
						} else {
							$("#cutMeterReadingNotAvailable_id").prop(
									"checked", true);
							$("#meterCutOffReading_id").attr('disabled', true);
						}

					});

	function saveMeterCutOffDetails(element) {

		return saveOrUpdateForm(element, "", 'AdminHome.html', 'saveform');
	}

	function showHideMeterReadingBox() {
		
		if ($("#metered").prop("checked")) {
			if ($("#cutMeterReadingNotAvailable_id").prop("checked")) {

				$("#cutMeterReadingNotAvailable_id").prop("checked", true);
				$("#meterCutOffReading_id").attr('disabled', false);
			} else {
				$("#cutMeterReadingNotAvailable_id").prop("checked", false);
				$("#meterCutOffReading_id").attr('disabled', true);
				$("#meterCutOffReading_id").val("");
			}
		} else {
			$("#cutMeterReadingNotAvailable_id").prop("checked", true);
			$("#meterCutOffReading_id").attr('disabled', true);
		}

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


					<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDivId" style="display: none;">
						<button type="button" class="close" onclick="closeOutErrBox()" aria-label="Close">
							<span aria-hidden="true">&times;</span>
						</button>
					</div>
					<form:form action="MeterCutOFF.html" class="form-horizontal" name="frmMeterCutOFF" id="meterCutOFF">

						<jsp:include page="/jsp/tiles/validationerror.jsp" />

						<form:hidden path="" id="hasErrorId" value="${command.hasError}" />
						<form:hidden path="" id="meteredConnection" value="${command.meteredFlag}" />
						<form:hidden path="sendBackEdit" id="sendBackEditOption" value="${command.sendBackEdit}" />
						<form:hidden path="lastCutDate" id="lastCutOffEditId"/>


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
												<form:input path="meterCutOffResDTO.connectionNo" type="text" class="form-control" id="connectionNo"></form:input>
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
												<form:input type="text" class="form-control" path="binderNumber" id="binderNumber"></form:input>
											</div>
											
											<label class="col-sm-2 control-label"><spring:message code="water.connectiondetails.folioNumber" /></label>
											<div class="col-sm-4">
												<form:input type="text" class="form-control" path="folioNumber" id="folioNumber"></form:input>
											</div>
											</div>

										<div class="form-group">

											<label class="col-sm-2 control-label"><spring:message code="water.connectiondetails.meterSerialNumber" /></label>
											<div class="col-sm-4">
												<form:input type="text" class="form-control" path="meterNumber" id="meterSerialNumber"></form:input>
											</div>
										</div>

										<%-- 
										<div class="form-group">

											<label class="col-sm-2 control-label"><spring:message
													code="water.connectiondetails.wardName"></spring:message></label>
											<div class="col-sm-4">
												<form:input type="text" class="form-control" path="wardName"
													id="wardName"></form:input>
											</div>
										</div>
 --%>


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
										<a data-toggle="collapse" class="collapsed" data-parent="#accordion_single_collapse" href="#cut-off"><spring:message code="water.meter.cutOffDetails" /></a>
									</h4>
								</div>
								<div id="cut-off" class="panel-collapse collapse in">
									<div class="panel-body">
										<c:set var="cutMeterRead_id" value="${command.noMeterReading}"></c:set>
										<form:hidden path="" id="cutMeterRead_id" value="${cutMeterRead}" />
										<div class="form-group">
											<div class="col-sm-6">
												<label class="checkbox-inline"> <form:checkbox path="noMeterReading" value="Y" id="cutMeterReadingNotAvailable_id" onclick="showHideMeterReadingBox()" disabled="true" /> <spring:message
														code="water.cut.meter.reading.not.available" />
												</label>
											</div>
										</div>

										<div class="form-group">
											<label class="col-sm-2 control-label required-control"><spring:message code="water.meter.cutOffReason" /></label>
											<div class="col-sm-4">
												<c:set var="baseLookupCode" value="CTR" />
												<form:select path="meterCutOffResDTO.meterCutOffReason" class="form-control" id="meterCutOffReasonId" disabled="true">
													<form:option value="0">
														<spring:message code="water.select" />
													</form:option>
													<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
														<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
													</c:forEach>
												</form:select>
											</div>

											<label class="col-sm-2 control-label required-control"><spring:message code="water.meter.cutOffDate" /></label>
											<div class="col-sm-4">
												<div class="input-group">
													<form:input path="meterCutOffResDTO.meterCutOffDate" class="form-control selectAfterLastCutDate" id="cutOffDate" />
													<label class="input-group-addon" for="cutOffDate"><i class="fa fa-calendar"></i></label>
												</div>
											</div>
										</div>


										<div class="form-group">

											<label class="col-sm-2 control-label "><spring:message code="water.meter.cutOffReading" /></label>
											<div class="col-sm-4">
												<form:input type="text" class="form-control" path="meterCutOffResDTO.meterCutOffReading" id="meterCutOffReading_id" maxlength="100" disabled="false"></form:input>
											</div>

											<%-- <apptags:input path="meterCutOffResDTO.meterCutOffReading" labelCode="water.meter.cutOffReading" isMandatory="true" maxlegnth="100" isDisabled="false" /> --%>

											<apptags:input path="meterCutOffResDTO.sanctionNumber" labelCode="water.meter.sanctionNumber" isMandatory="true" isDisabled="false"></apptags:input>
										</div>
										<div class="form-group">
											<div class="col-sm-6">
												<label class="checkbox-inline"> <form:checkbox path="billingActiveFlag" value="Y" id="billingActive" disabled="true" /> <spring:message
														code="water.meterCutOff.field.billingActive" />
												</label>
											</div>
										</div>

										<%-- <div class="form-group">
											<label class="col-sm-2 control-label required-control" for=""><spring:message
													code="water.meterCutOff.download" /></label>
											<div class="col-sm-4">
											
												<apptags:filedownload filename="${lookUp.attFname}"
													filePath="${lookUp.attPath}" dmsDocId="${lookUp.dmsDocId}"
													actionUrl="MeterCutOFF.html?Download"></apptags:filedownload>
											</div>
										</div> --%>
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
																				<apptags:filedownload filename="${lookUp.attFname}" filePath="${lookUp.attPath}" dmsDocId="${lookUp.dmsDocId}" actionUrl="MeterCutOFF.html?Download"></apptags:filedownload>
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
							</div>
							<%-- <apptags:CheckerAction hideForward="true" hideSendback="true"></apptags:CheckerAction>
							 --%>







							<%-- 	<div class="panel panel-default">
								<div class="panel-heading">
									<h4 class="panel-title">
										<a data-toggle="collapse" class="" data-parent="#accordion_single_collapse" href="#CheckAction"><spring:message code="workflow.checkAct.userAct" /></a>
									</h4>
								</div>
								<c:set var="radioButtonsRequired" value="Approve" />
								<c:set var="radioButtonsRequiredVal" value="APPROVED" />

								<c:if test="${!hideRejection}">
									<c:set var="radioButtonsRequired" value="${radioButtonsRequired},Reject" />
									<c:set var="radioButtonsRequiredVal" value="${radioButtonsRequiredVal},REJECTED" />
								</c:if>

								<div id="CheckAction" class="panel-collapse in">
									<div class="panel-body">
										<div class="form-group">
											<apptags:radio cssClass="addInfo" radioLabel="${radioButtonsRequired}" radioValue="${radioButtonsRequiredVal}" labelCode="work.estimate.approval.decision" path="workflowActionDto.decision"
												changeHandler="loadDataBasedOnDecision(this)"></apptags:radio>
										</div>


										-------------------------------Common Comment--------------------------------------

										<div class="form-group">
											<apptags:textArea labelCode="workflow.checkAct.remark" path="workflowActionDto.comments" isMandatory="true" cssClass="mandColorClass comment" />
										</div>
									</div>
								</div>


							</div> --%>



							<!--new changes for cut off approval  -->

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

							<%-- <div class="form-group">

								<c:if test="${command.meterCutOffResDTO.remarkDate.size() != 0}">
									<label for="" class="col-sm-2 control-label required-control"><spring:message code="" text="User Decision" /></label>
									<div class="col-sm-4">
										<c:forEach var="rmrkAO" items="${command.meterCutOffResDTO.remarkDate}" varStatus="status">
											<input type="text" value="${command.meterCutOffResDTO.remarkDate[status.index]}" class="form-control margin-bottom-5" readonly="readonly" />
										</c:forEach>
									</div>
								</c:if>

								<c:if test="${command.meterCutOffResDTO.remarkBy.size() != 0}">
									<label for="" class="col-sm-2 control-label required-control"><spring:message code="forefeiture.remark.AEWW" text="Remarks By AEWW" /></label>
									<div class="col-sm-4">
										<c:forEach var="rmrkAEWW" items="${command.meterCutOffResDTO.remarkBy}" varStatus="status">
											<input type="text" value="${command.meterCutOffResDTO.remarkBy[status.index]}" class="form-control margin-bottom-5" readonly="readonly" />
										</c:forEach>
									</div>
								</c:if>


							</div>
 --%>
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
												changeHandler="loadDataBasedOnDecision(this); addCommentInMeterCutOffApproval(this);"></apptags:radio>
										</div>
										<%---------------------------------SendBack option----------------------------------------%>

										<%-- <div id="sendBack">
											<div class="form-group">
												<label class="col-sm-2 control-label" for="ownershiptype"><spring:message code="workflow.checkAct.event" /></label>
												<div class="col-sm-4">
													<form:select path="" class="form-control" id="serverEvent" onchange="loadAllEmpBasedOnEvent(this)" value="">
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
										</div>
 --%>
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
							<%---------------------------------Checker option End----------------------------------------%>

							<!--  -->




							<!-- 	<script type="text/javascript" src="js/workflow/chekerAction.js"></script> -->
							<%-- <c:set var="hideForward" value="true"></c:set>
							<c:set var="hideSendback" value="true"></c:set>
							 --%>
							<div class="text-center padding-bottom-20" id="divSubmit">
								<button type="button" class="btn btn-success" onclick="saveCutOffForm(this)" id="submit">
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
