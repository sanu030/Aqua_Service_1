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
				<strong><spring:message code="connRestoreEdit.Header" text="Connection Restoration Edit" /></strong>
			</h2>
			<div class="additional-btn">
				<a href="#" data-toggle="tooltip" data-original-title="Help"><strong class="fa fa-question-circle fa-lg"></strong><span class="hide"><spring:message code="water.Help" /></span></a>
			</div>
		</div>
		<div class="widget-content padding">
			<!-- Start Form -->
			<form:form action="MeterRestorationEditDelete.html" commandName="command" class="form-horizontal form" name="MeterRestoreEdit" id="id_MeterRestoreEdit">
				<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv" style="display: none;"></div>
				<!-- Start Validation include tag -->
				<jsp:include page="/jsp/tiles/validationerror.jsp" />
				<!-- End Validation include tag -->

				<form:hidden path="meterCutOffRestorationDTO.afterDate" id="afterDateId" class="form-control" />
				<form:hidden path="meterCutOffRestorationDTO.beforeDate" id="beforeDateId" class="form-control" />
				<form:hidden path="meterCutOffRestorationDTO.meteredFlag" id="restoreMeterFlag" class="form-control" />
				<form:hidden path="meterCutOffRestorationDTO.restId" id="restId" class="form-control" />
				<form:hidden path="meterCutOffRestorationDTO.meterCutId" id="meterCutId" class="form-control" />

				<h4>Connection Details</h4>

				<div class="form-group">
					<label class="col-sm-2 control-label "><spring:message code="connCutOffEdit.conNumber" text="CCN Number" /></label>
					<div class="col-sm-4 ">
						<form:input path="meterCutOffRestorationDTO.connectionNo" cssClass="form-control" id="con_Number" readonly="" disabled="true" maxlength="10" />
					</div>

					<%-- <label class="col-sm-2 control-label "><spring:message
							code="connRestoreEdit.restid" text="Restore Id" /></label>
					<div class="col-sm-4 ">
						<form:input path="meterCutOffRestorationDTO.restId"
							cssClass="form-control" id="restoreId" readonly=""
							disabled="true" maxlength="10" />
					</div> --%>
				</div>

				<%-- 	<div class="form-group">
					<label class="col-sm-2 control-label "><spring:message
							code="" text="Cut-Off Id" /></label>
					<div class="col-sm-4 ">
						<form:input path="meterCutOffRestorationDTO.meterCutId"
							cssClass="form-control" id="meterCutId" readonly=""
							disabled="true" maxlength="10" />
					</div>

				</div> --%>

				<h4>Previous Restoration Details</h4>

				<div class="form-group">
					<label class="col-sm-2 control-label required-control"><spring:message code="connRestoreEdit.restoreReason" /></label>
					<div class="col-sm-4">
						<c:set var="baseLookupCode" value="RTR" />
						<form:select path="meterCutOffRestorationDTO.meterRestoreReason" class="form-control" id="restoreReasonId" disabled="true">
							<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
								<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
							</c:forEach>
						</form:select>
					</div>

					<label class="col-sm-2 control-label "><spring:message code="water.meter.sanctionNumber" text="Sanction Number" /></label>

					<div class="col-sm-4 ">
						<form:input path="meterCutOffRestorationDTO.sanctionNumber" cssClass="form-control" id="sanNumber" readonly="" disabled="true" />
					</div>
				</div>
				<div class="form-group">
					<label class="col-sm-2 control-label required-control"><spring:message code="connRestoreEdit.restoreDate" /></label>
					<div class="col-sm-4">
						<div class="input-group">
							<form:input path="meterCutOffRestorationDTO.meterRestoreDate" class="form-control restoreDate" id="restoreDate" disabled="true" />
							<label class="input-group-addon " for="restoreDate"><i class="fa fa-calendar"></i></label>
						</div>
					</div>
					<apptags:input path="meterCutOffRestorationDTO.cutResRead" labelCode="connRestoreEdit.restoreReading" cssClass="hasNumber" isMandatory="true" maxlegnth="12" isReadonly="true" />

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
				<!--  -->

				<h4>Updated Restoration Details</h4>

				<div class="form-group">
					<label class="col-sm-2 control-label required-control"><spring:message code="connRestoreEdit.restoreReason" /></label>
					<div class="col-sm-4">
						<c:set var="baseLookupCode" value="RTR" />
						<form:select path="meterRestorationEdit.meterRestoreReason" class="form-control" id="restoreReasonId" disabled="true">
							<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
								<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
							</c:forEach>
						</form:select>
					</div>

					<label class="col-sm-2 control-label "><spring:message code="water.meter.sanctionNumber" text="Sanction Number" /></label>

					<div class="col-sm-4 ">
						<form:input path="meterRestorationEdit.sanctionNumber" cssClass="form-control" id="sanNumber" readonly="" disabled="true" />
					</div>
				</div>
				<div class="form-group">
					<label class="col-sm-2 control-label required-control"><spring:message code="connRestoreEdit.restoreDate" /></label>
					<div class="col-sm-4">
						<div class="input-group">
							<form:input path="meterRestorationEdit.meterRestoreDate" class="form-control restoreDate" id="restoreDate" disabled="true" />
							<label class="input-group-addon " for="restoreDate"><i class="fa fa-calendar"></i></label>
						</div>
					</div>

					<label class="col-sm-2 control-label "><spring:message code="connRestoreEdit.restoreReading" text="Restore Reading" /></label>
					<div class="col-sm-4 ">
						<form:input path="meterRestorationEdit.cutResRead" cssClass="form-control" id="cutReading" disabled="true" />
					</div>

				</div>
				<div id="meter_details_id">
					<h4>Meter Details</h4>
					<div class="form-group">
						<label class="col-sm-2 control-label  "><spring:message code="water.meterRes.newMeterNo" /></label>
						<div class="col-sm-4">
							<form:input type="text" class="form-control " path="meterCutOffRestorationDTO.mmMtrNo" id="restEditNewMeterNo" disabled="true"></form:input>
						</div>
						<label class="col-sm-2 control-label "><spring:message code="water.meterRes.newMeterMake" /></label>

						<div class="col-sm-4">
							<c:set var="baseLookupCode" value="MMK" />
							<form:select path="meterCutOffRestorationDTO.mmMtrMake" class="form-control" id="restEditNewMeterMake" disabled="true">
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
							<form:input type="text" class="form-control hasDecimal" path="meterCutOffRestorationDTO.mmMtrCost" id="restEditNewMeterCost" disabled="true"></form:input>
						</div>
						<label class="col-sm-2 control-label "><spring:message code="water.meter.cutOffMeterMaxReading" /></label>
						<div class="col-sm-4">
							<form:input type="text" class="form-control hasNumber" path="meterCutOffRestorationDTO.mmMaxReading" id="restEditMaxMeterReading" disabled="true"></form:input>
						</div>
					</div>

					<div class="form-group">

						<label class="col-sm-2 control-label  "><spring:message code="water.meter.size" /></label>
						<div class="col-sm-4">
							<c:set var="baseLookupCode" value="MSZ" />
							<form:select path="meterCutOffRestorationDTO.mmMeterSizeId" class="form-control" id="restEditMmMeterSizeId" disabled="true">
								<form:option value="0">
									<spring:message code="water.select" />
								</form:option>
								<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
									<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
								</c:forEach>
							</form:select>
						</div>


						<label class="col-sm-2 control-label  "><spring:message code="water.meterRes.ownership" /></label>
						<div class="col-sm-4">
							<c:set var="baseLookupCode" value="WMO" />
							<form:select path="meterCutOffRestorationDTO.mmOwnership" class="form-control" id="restEditOwnership" disabled="true">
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
								<form:select path="meterCutOffRestorationDTO.manufacturingYearId" cssClass="form-control chosen-select-no-results"
									class="form-control mandColorClass" id="manufacturingYear" data-rule-required="true" disabled="true">
										<form:option value="0"><spring:message code="water.select" /></form:option>
									<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
										<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
									</c:forEach>
								</form:select>
							</div>
					</div>
				</div>
				<!--  -->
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
