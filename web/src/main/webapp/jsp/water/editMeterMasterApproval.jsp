<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<script type="text/javascript" src="js/water/EditMeterMaster.js"></script>
<apptags:breadcrumb></apptags:breadcrumb>
<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>Meter Master Edit</h2>
			<%-- <apptags:helpDoc url="NewWaterApproval.html"></apptags:helpDoc> --%>
		</div>
		<div class="widget-content padding">
			<div class="mand-label clearfix">
				<span><spring:message code="water.fieldwith" /> <i class="text-red-1">*</i> <spring:message code="water.ismandtry" /> </span>
			</div>
			<form:form action="EditMeterMaster.html" class="form-horizontal form" name="EditConnectionMaster" id="editMeterMaster">
				<input type="hidden" id="editValue" value="${command.viewMode}">
				<jsp:include page="/jsp/tiles/validationerror.jsp" />

				<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv"></div>
				<div class="form-group ">
					<label class="col-sm-2 control-label required-control " for=""><spring:message code="" text="Connection Number" /></label>
					<div class="col-sm-4 ">
						<form:input name="" type="text" class="form-control" path="meterMas.csCcn" id="csCcn" maxlength="15" disabled="${command.viewMode eq 'Y' ? true : false }"></form:input>
					</div>
				</div>

				<div class="form-group ">
					<label class="col-sm-2 control-label required-control " for=""><spring:message code="" text="Meter Number" /></label>
					<div class="col-sm-4 ">
						<form:input name="" type="text" class="form-control" path="meterMas.mmMtrno" id="meterNo" maxlength="15" disabled="${command.viewMode eq 'Y' ? true : false }"></form:input>
					</div>
					
					<label class="col-sm-2 control-label required-control"><spring:message code="" text="Meter Size" /></label>
					<c:set var="baseLookupCode" value="MSZ" />
					<apptags:lookupField items="${command.getLevelData(baseLookupCode)}" path="meterMas.mmMeterSizeId" cssClass="form-control" hasChildLookup="false" hasId="true" showAll="false" selectOptionLabelCode="select" isMandatory="true" disabled="${command.viewMode eq 'Y' ? true : false }" />
				</div>
				
				<div class="form-group ">
					<label class="col-sm-2 control-label required-control" for="MeterOwnership"><spring:message code="" text="Meter Ownership" /></label>
					<div class="col-sm-4">
						<form:input name="" type="text" class="form-control edit" path="meterMas.meterOwnerShip" disabled="${command.viewMode eq 'Y' ? true : false }" id="meterOwnerShip"></form:input>
					</div>

					<label class="col-sm-2 control-label required-control" for="Metermake"><spring:message code="" text="Meter Make" /></label>
					<div class="col-sm-4">
						<c:set var="baseLookupCode" value="MMK" />
						<form:select path="meterMas.mmMtrmake" class="form-control" id="meterMake" disabled="${command.viewMode eq 'Y' ? true : false }">
							<form:option value="0">
								<spring:message code="water.select" text="Select" />
							</form:option>
							<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
								<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
							</c:forEach>
						</form:select>
					</div>
				</div>
				<div class="form-group ">
					<label class="col-sm-2 control-label required-control" for="MeterOwnership"><spring:message code="" text="Meter Initial Reading" /></label>
					<div class="col-sm-4">
						<form:input name="" type="text" class="form-control hasDecimal" path="meterMas.mmInitialReading" readonly="" id="initilaReading" maxlength="10" disabled="${command.viewMode eq 'Y' ? true : false }"></form:input>
					</div>
					<label class="col-sm-2 control-label required-control" for="Metermake"><spring:message code="" text="Meter Max Reading" /></label>
					<div class="col-sm-4 ">
						<form:input name="" type="text" class="form-control hasDecimal" path="meterMas.maxMeterRead" readonly="" id="maxReading" maxlength="10" disabled="${command.viewMode eq 'Y' ? true : false }"></form:input>
					</div>
				</div>

				<div class="form-group ">
					<label class="col-sm-2 control-label"><spring:message code="water.meterRes.newMeterCost" /></label>
					<div class="col-sm-4">
						<form:input type="text" class="form-control hasDecimal" path="meterMas.mmMtrcost" id="newMeterCost" maxlength="10" disabled="${command.viewMode eq 'Y' ? true : false }"></form:input>
					</div>

					<label class="col-sm-2 control-label"><spring:message code="" text="Meter Installation Date" /></label>
					<div class="col-sm-4">
						<div class="input-group">
							<form:input class="form-control datepicker" id="mmInstallDate" path="meterMas.mmInstallDate" disabled="true" />
							<label class="input-group-addon" for="todate"><i class="fa fa-calendar"></i><span class="hide">Date</span></label>
						</div>
					</div>
				</div>
				
				<c:if test="${command.meterMas.meterOwnerShip eq 'P'}">
					<div class="form-group" id="meterManYear">
						<label class="col-sm-2 control-label required-control" for="ManufacturingYear"><spring:message code="" text="Meter Manufacturing Year" /></label>
						<div class="col-sm-4 ">
							<c:set var="baseLookupCode" value="MMY" />
							<form:select path="meterMas.manufacturingYearId" cssClass="form-control chosen-select-no-results"
								class="form-control mandColorClass" id="manufacturingYear" data-rule-required="true" disabled="${command.viewMode eq 'Y' ? true : false }">
								<form:option value="0"><spring:message code="water.select" /></form:option>
								<c:forEach items="${command.getReversedLevelData(baseLookupCode)}" var="lookUp">
									<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
								</c:forEach>
							</form:select>
						</div>
					</div>
				</c:if>
				
				<div class="text-center padding-bottom-20" id="viewConsumerDetails">
							<button type="button" class="btn btn-primary" id="search" onclick="viewMeterMas()">
								<i class="fa fa-eye" aria-hidden="true"></i>
								<spring:message code="" text="View Meter Details"></spring:message>
							</button>
						</div>

				
					<%---------------------------------Checker option Start----------------------------------------%>
				<div class="panel panel-default">
					<div class="panel-heading">
						<h4 class="panel-title">
							<a data-toggle="collapse" class="" data-parent="#accordion_single_collapse" href="#CheckAction"><spring:message code="workflow.checkAct.userAct" /></a>
						</h4>
					</div>

					<c:if test="${command.viewMode ne 'Initiator'}">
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
								<apptags:radio cssClass="addInfo" radioLabel="${radioButtonsRequired}" radioValue="${radioButtonsRequiredVal}" labelCode="work.estimate.approval.decision" path="workflowActionDto.decision" changeHandler="loadDataBasedOnDecision(this)"></apptags:radio>
							</div>
						</div>
					</c:if>
					<c:if test="${command.viewMode eq 'Initiator'}">
						<input type="hidden" value="SUBMITTED" id="decisionInitiator">
						<form:hidden path="workflowActionDto.decision" value="SUBMITTED" />
						<form:hidden id="selectedServerEvent" path="" value="${command.workflowActionDto.sendBackToGroup}_${command.workflowActionDto.sendBackToLevel}" />
					</c:if>
					<%-- <div class="form-group padding-top-20">
						<apptags:textArea labelCode="workflow.checkAct.remark" path="workflowActionDto.comments" isMandatory="true" cssClass="mandColorClass comment" maxlegnth="200" />
					</div> --%>

				</div>
				<%---------------------------------Checker option End----------------------------------------%>

				<div class="text-center">
					<form:button type="button" class="btn btn-blue-2" onclick="saveOrUpdateMeterMas(this)" id="submitBtn">
						<spring:message code="water.btn.submit" />
					</form:button>
					<input type="button" class="btn btn-danger" onclick="window.location.href='AdminHome.html'" value="<spring:message code="water.btn.cancel"/>" />
				</div>



			</form:form>
		</div>
	</div>
</div>