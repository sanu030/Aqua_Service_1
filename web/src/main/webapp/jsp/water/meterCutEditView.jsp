<!-- Start JSP Necessary Tags -->
<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<script type="text/javascript" src="js/water/meterCutRestoreEditDelete.js"></script>
<link href="assets/libs/jquery-datatables/css/dataTables.bootstrap.css" rel="stylesheet" type="text/css" />
<script src="assets/libs/jquery-datatables/js/jquery.dataTables.min.js"></script>
<script src="assets/libs/jquery-datatables/js/dataTables.bootstrap.js"></script>


<script type="text/javascript" src="js/mainet/validation.js"></script>
<!-- End JSP Necessary Tags -->
<apptags:breadcrumb></apptags:breadcrumb>
<!-- Start Content here -->
<div class="content">
	<!-- Start Main Page Heading -->
	<div class="widget">
		<div class="widget-header">
			<h2>
				<strong><spring:message code="connCutOff.Edit.Header" text="Connection Cut-Off Edit" /></strong>
			</h2>
			<div class="additional-btn">
				<a href="#" data-toggle="tooltip" data-original-title="Help"><strong class="fa fa-question-circle fa-lg"></strong><span class="hide"><spring:message code="water.Help" /></span></a>
			</div>
		</div>
		<div class="widget-content padding">
			<!-- Start Form -->
			<form:form action="MeterCutOffEditDelete.html" commandName="command" class="form-horizontal form" name="MeterCutOffEdit" id="id_MeterCutEdit">
				<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv" style="display: none;"></div>
				<!-- Start Validation include tag -->
				<jsp:include page="/jsp/tiles/validationerror.jsp" />
				<!-- End Validation include tag -->
				<form:hidden path="meterCutOffRestorationDTO.afterDate" id="afterDate" class="form-control" />
				<form:hidden path="meterCutOffRestorationDTO.beforeDate" id="beforeDate" class="form-control" />
				<form:hidden path="meterCutOffRestorationDTO.meteredFlag" id="mtrFlag" class="form-control" />
				<form:hidden path="meterCutOffRestorationDTO.meterCutId" id="meterCut_id" class="form-control" />

				<h4>Connection Details</h4>
				<div class="form-group">
					<label class="col-sm-2 control-label "><spring:message code="connCutOffEdit.conNumber" text="CCN Number" /></label>
					<div class="col-sm-4 ">
						<form:input path="meterCutOffRestorationDTO.connectionNo" cssClass="form-control" id="con_Number" readonly="" disabled="true" maxlength="10" />
					</div>

					<%-- <label class="col-sm-2 control-label "><spring:message
							code="" text="Cut-Off Id" /></label>
					<div class="col-sm-4 ">
						<form:input path="meterCutOffRestorationDTO.meterCutId"
							cssClass="form-control" id="con_Number" readonly=""
							disabled="true" maxlength="10" />
					</div> --%>
				</div>
				<h4>Previous Cut-OFF Details</h4>
				<div class="form-group">
					<label class="col-sm-2 control-label required-control"><spring:message code="water.meter.cutOffReason" /></label>
					<div class="col-sm-4">
						<c:set var="baseLookupCode" value="CTR" />
						<form:select path="meterCutOffRestorationDTO.cutReasonAqId" class="form-control" id="cutOffReason" disabled="true">
							<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
								<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
							</c:forEach>
						</form:select>
					</div>

					<label class="col-sm-2 control-label "><spring:message code="water.meter.sanctionNumber" text="Sanction Number" /></label>
					<div class="col-sm-4 ">
						<form:input path="meterCutOffRestorationDTO.sanctionNumber" cssClass="form-control" id="sanNumber" disabled="true" />
					</div>
				</div>
				<div class="form-group">
					<label class="col-sm-2 control-label required-control"><spring:message code="water.meter.cutOffDate" /></label>
					<div class="col-sm-4">
						<div class="input-group">
							<form:input path="meterCutOffRestorationDTO.meterCutOffDate" class="form-control lessthancurrdate" id="cutOffDate" disabled="true" />
							<label class="input-group-addon " for="cutOffDate"><i class="fa fa-calendar"></i></label>
						</div>
					</div>
					<apptags:input path="meterCutOffRestorationDTO.meterCutOffReading" labelCode="water.meter.cutOffReading" cssClass="hasNumber" isMandatory="true" maxlegnth="12" isDisabled="true" isReadonly="true" />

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

				<h4>Updated Cut-OFF Details</h4>

				<div class="form-group">
					<label class="col-sm-2 control-label required-control"><spring:message code="water.meter.cutOffReason" /></label>
					<div class="col-sm-4">
						<c:set var="baseLookupCode" value="CTR" />
						<form:select path="meterCutOffEdit.cutReasonAqId" class="form-control" id="cutOffReason" disabled="true">
							<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
								<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
							</c:forEach>
						</form:select>
					</div>

					<label class="col-sm-2 control-label "><spring:message code="water.meter.sanctionNumber" text="Sanction Number" /></label>
					<div class="col-sm-4 ">
						<form:input path="meterCutOffEdit.sanctionNumber" cssClass="form-control" id="sanNumber" readonly="true" />
					</div>
				</div>
				<div class="form-group">
					<label class="col-sm-2 control-label required-control"><spring:message code="water.meter.cutOffDate" /></label>
					<div class="col-sm-4">
						<div class="input-group">
							<form:input path="meterCutOffEdit.meterCutOffDate" class="form-control lessthancurrdate" id="cutOffDate" disabled="true" />
							<label class="input-group-addon " for="cutOffDate"><i class="fa fa-calendar"></i></label>
						</div>
					</div>
					<%-- <apptags:input path="meterCutOffEdit.meterCutOffReading"
						labelCode="water.meter.cutOffReading" cssClass="hasNumber"
						isMandatory="true" maxlegnth="12" isReadonly="true" /> --%>

					<label class="col-sm-2 control-label "><spring:message code="water.meter.cutOffReading" text="Cut-Off Reading" /></label>
					<div class="col-sm-4 ">
						<form:input path="meterCutOffEdit.meterCutOffReading" cssClass="form-control" id="cutReading" disabled="true" />
					</div>
				</div>

				<apptags:CheckerAction hideForward="true" hideSendback="true"></apptags:CheckerAction>

				<div class="text-center margin-top-10">
					<button type="button" class="btn btn-success" title="Submit" onclick="saveCutOffRestoreEditForm(this)" id="submitBtn">
						<i class="fa fa-sign-out padding-right-5" aria-hidden="true"></i>
						<spring:message code="water.btn.submit"></spring:message>
					</button>
					<input type="button" class="btn btn-danger" onclick="window.location.href='AdminHome.html'" value="Cancel" />
				</div>
			</form:form>



		</div>
	</div>
</div>
