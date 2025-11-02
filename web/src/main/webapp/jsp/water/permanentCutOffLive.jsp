<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/file-upload.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/water/permanentCutOff.js"></script>
<script type="text/javascript" src="js/workflow/chekerAction.js"></script>

<ol class="breadcrumb">
	<li><a href="../index.html"><span class="hide">Home</span><strong class="fa fa-home"></strong></a></li>
	<li><spring:message code="water.form.field.service" /></li>
	<li><spring:message code="permanent.cutoffLive.header" /></li>
</ol>
<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>
				<spring:message code="permanent.cutoffLive.header" />
			</h2>
			<div class="additional-btn">
				<a href="#" data-toggle="tooltip" data-original-title="Help"><strong class="fa fa-question-circle fa-lg"></strong><span class="hide"><spring:message code="water.Help" /></span></a>
			</div>
		</div>

		<div class="widget-content padding">
			<div class="mand-label clearfix">
				<span><spring:message code="water.fieldwith" /><i class="text-red-1">*</i> <spring:message code="water.ismandtry" /> </span>
			</div>
			<jsp:include page="/jsp/tiles/validationerror.jsp" />

			<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDivId" style="display: none;">
				<button type="button" class="close" onclick="closeOutErrBox()" aria-label="Close">
					<span aria-hidden="true">&times;</span>
				</button>
			</div>
			<form:form action="PermanentCutOffLive.html" method="get" class="form-horizontal">
				<form:hidden path="viewFlag" id="viewFlag" value="${command.viewFlag}" />
				<h4>
					<spring:message code="permanent.cutoffLive.heading1"></spring:message>
				</h4>

				<div class="form-group">
					<label class="col-sm-2 control-label required-control"><spring:message code="permanent.cutoff.ccn" /></label>
					<div class="col-sm-4">
						<form:input path="permanentlyCutOffLiveDTO.connectionNo" id="connectionId" type="text" class="form-control" maxlength="10" readonly="${command.viewFlag eq 'Y'}" />
					</div>

					<c:if test="${command.viewFlag eq 'N'}">
						<div class="col-sm-4">
							<button type="button" class="btn btn-primary" id="search" onclick="viewCutOffConnectionDetails(this)">
								<i class="fa fa-search padding-right-5" aria-hidden="true"></i>
								<spring:message code="permanent.cutoff.getdetails"></spring:message>
							</button>
						</div>
					</c:if>
				</div>

			</form:form>

		</div>
		<div class="widget-content padding">
			<div id="selectHideShow">

				<form:form action="PermanentCutOffLive.html" method="post" class="form-horizontal" name="PermanentCutOffLive" id="PermanentCutOffLive">
					<form:hidden path="validFlag" id="validFlagId" />
					<div class="form-group">
						<label class="col-sm-2 control-label "><spring:message code="permanent.cutoff.consumerName"></spring:message></label>
						<div class="col-sm-4">
							<form:input path="permanentlyCutOffLiveDTO.consumerName" type="text" class="form-control" id="consumerNameId" disabled="true"></form:input>
						</div>

						<label class="col-sm-2 control-label "><spring:message code="permanent.cutoffLive.ccnStatus"></spring:message></label>
						<div class="col-sm-4">
							<form:input path="permanentlyCutOffLiveDTO.ccnStatus" type="text" class="form-control" id="ccnStatus" disabled="true"></form:input>
						</div>
					</div>



					<div class="form-group">
						<label class="col-sm-2 control-label "><spring:message code="permanent.cutoff.cutDate"></spring:message></label>
						<div class="col-sm-4">
							<form:input path="permanentlyCutOffLiveDTO.cutDate" type="text" class="form-control" id="cutDateId" disabled="true"></form:input>
						</div>

						<label class="col-sm-2 control-label "><spring:message code="permanent.cutoffLive.reason"></spring:message></label>
						<div class="col-sm-4">
							<form:input path="permanentlyCutOffLiveDTO.cutOffReason" type="text" class="form-control" id="cutReason" disabled="true"></form:input>
						</div>
					</div>

					<div class="form-group">
						<label class="col-sm-2 control-label "><spring:message code="permanent.cutoffLive.permanentlyCutDate"></spring:message></label>
						<div class="col-sm-4">
							<form:input path="permanentlyCutOffLiveDTO.perClosingDate" type="text" class="form-control" id="perCutDateId" disabled="true"></form:input>
						</div>

						<label class="col-sm-2 control-label "><spring:message code="permanent.cutoff.outstanding"></spring:message></label>
						<div class="col-sm-4">
							<form:input path="permanentlyCutOffLiveDTO.outstandingAmount" type="text" class="form-control" id="outstandingId" disabled="true"></form:input>
						</div>

					</div>

					<div class="form-group">
						<label class="col-sm-2 control-label "><spring:message code="permanent.cutoff.remarks"></spring:message></label>
						<div class="col-sm-4">
							<form:textarea path="permanentlyCutOffLiveDTO.remarks" rows="1" cols="50" class="form-control" id="remarksId" disabled="true" />
						</div>

					</div>
					<h4>
						<spring:message code="permanent.cutoffLive.heading2"></spring:message>
					</h4>

					<div class="form-group">
						<label class="col-sm-2 control-label "><spring:message code="permanent.cutoff.sactionNumber"></spring:message><span class="mand">*</span></label>
						<div class="col-sm-4">
							<form:input path="permanentlyCutOffLiveDTO.perLiveSanctionNumber" type="text" class="form-control hasAlphaNumeric" id="sactionNumberId" maxlength="20" readonly="${command.viewFlag eq 'Y'}"></form:input>
						</div>

						<label class="col-sm-2 control-label required-control"><spring:message code="permanent.cutoff.sactionDate" /></label>
						<div class="col-sm-4">
							<div class="input-group">
								<form:input path="permanentlyCutOffLiveDTO.perLiveSanctionDate" class="form-control sanctionDate" id="sactionDateId"  readonly="${command.viewFlag eq 'Y'}" />
								<label class="input-group-addon " for=""><i class="fa fa-calendar"></i></label>
							</div>
						</div>
					</div>
					<div class="form-group">
						<label class="col-sm-2 control-label "><spring:message code="permanent.cutoff.sactionAuthority"></spring:message><span class="mand">*</span></label>
						<div class="col-sm-4">
							<form:input path="permanentlyCutOffLiveDTO.perLiveSanctionAuthority" type="text" class="form-control hasAlphaNumeric" id="sactionAuthorityId" maxlength="20"
								readonly="${command.viewFlag eq 'Y'}"></form:input>
						</div>
					</div>
					<c:if test="${command.viewFlag eq 'N'}">

						<div class="text-center margin-top-10">
							<c:if test="${command.flag eq 'Y'}">

								<button type="button" class="btn btn-success" title="Submit" onclick="savePermanentCutOffLiveDetails(this)" id="permanentCutLiveSubmitBtn">
									<i class="fa fa-sign-out padding-right-5" aria-hidden="true"></i>
									<spring:message code="water.btn.submit"></spring:message>
								</button>
							</c:if>

							<button type="button" class="btn btn-warning" title="Reset" onclick="resetPermanentCutOffLiveDetails()">
								<i class="fa fa-undo padding-right-5" aria-hidden="true"></i>
								<spring:message code="water.btn.reset"></spring:message>
							</button>

							<apptags:backButton url="AdminHome.html"></apptags:backButton>
						</div>
					</c:if>

					<c:if test="${command.viewFlag eq 'Y'}">
						<%---------------------------------Checker option Start----------------------------------------%>
						<div class="panel panel-default">
							<div class="panel-heading">
								<h4 class="panel-title">
									<a data-toggle="collapse" class="" data-parent="#accordion_single_collapse" href="#CheckAction"><spring:message code="workflow.checkAct.userAct" /></a>
								</h4>
							</div>

							<c:if test="${command.permanentlyCutOffLiveDTO.workFlowStatus ne 'Initiator'}">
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
											changeHandler="loadDataBasedOnDecision(this)"></apptags:radio>
									</div>
									<%---------------------------------SendBack option----------------------------------------%>

									<div id="sendBack">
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
									</div>

									<%---------------------------------Common Comment----------------------------------------%>

									<form:hidden id="selectedServerEvent" path="" value="${command.workflowActionDto.sendBackToGroup}_${command.workflowActionDto.sendBackToLevel}" />
								</div>
							</c:if>
							<c:if test="${command.permanentlyCutOffLiveDTO.workFlowStatus eq 'Initiator'}">
								<input type="hidden" value="SUBMITTED" id="decisionInitiator">
								<form:hidden path="workflowActionDto.decision" value="SUBMITTED" />
								<form:hidden id="selectedServerEvent" path="" value="${command.workflowActionDto.sendBackToGroup}_${command.workflowActionDto.sendBackToLevel}" />
							</c:if>
							<div class="form-group padding-top-20">
								<apptags:textArea labelCode="workflow.checkAct.remark" path="workflowActionDto.comments" isMandatory="true" cssClass="mandColorClass comment" maxlegnth="200" />
							</div>

						</div>
						<%---------------------------------Checker option End----------------------------------------%>

						<div class="text-center margin-top-10">
							<button type="button" class="btn btn-success" title="Submit" onclick="saveApprovalForLive(this)" id="submitBtn">
								<i class="fa fa-sign-out padding-right-5" aria-hidden="true"></i>
								<spring:message code="water.btn.submit"></spring:message>
							</button>
							<apptags:backButton url="AdminHome.html"></apptags:backButton>
						</div>

					</c:if>



				</form:form>
			</div>
		</div>
	</div>
</div>
