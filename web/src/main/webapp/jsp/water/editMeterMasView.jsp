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
			<h2>Meter Master Edit View</h2>
			<%-- <apptags:helpDoc url="NewWaterApproval.html"></apptags:helpDoc> --%>
		</div>
		<div class="widget-content padding">
			<div class="mand-label clearfix">
				<span><spring:message code="water.fieldwith" /> <i class="text-red-1">*</i> <spring:message code="water.ismandtry" /> </span>
			</div>
			<form:form action="EditMeterMaster.html" class="form-horizontal form" name="EditConnectionMaster" id="oeditMeterMaster">


				<div class="form-group ">
					<label class="col-sm-2 control-label required-control " for=""><spring:message code="" text="Connection Number" /></label>
					<div class="col-sm-4 ">
						<form:input name="" type="text" class="form-control" path="orgMeterMas.csCcn" id="ocsCcn" maxlength="15" disabled="${command.viewMode eq 'Y' ? true : false }"></form:input>
					</div>
				</div>

				<div class="form-group ">
					<label class="col-sm-2 control-label required-control " for=""><spring:message code="" text="Meter Number" /></label>
					<div class="col-sm-4 ">
						<form:input name="" type="text" class="form-control" path="orgMeterMas.mmMtrno" id="ometerNo" maxlength="15" disabled="${command.viewMode eq 'Y' ? true : false }"></form:input>
					</div>

					<label class="col-sm-2 control-label required-control"><spring:message code="" text="Meter Size" /></label>
					<c:set var="baseLookupCode" value="MSZ" />
					<apptags:lookupField items="${command.getLevelData(baseLookupCode)}" path="orgMeterMas.mmMeterSizeId" cssClass="form-control" hasChildLookup="false" hasId="true" showAll="false" selectOptionLabelCode="select" isMandatory="true" disabled="${command.viewMode eq 'Y' ? true : false }" />
				</div>

				<div class="form-group ">
					<label class="col-sm-2 control-label required-control" for="MeterOwnership"><spring:message code="" text="Meter Ownership" /></label>
					<div class="col-sm-4">
						<form:input name="" type="text" class="form-control edit" path="orgMeterMas.meterOwnerShip" disabled="${command.viewMode eq 'Y' ? true : false }" id="ometerOwnerShip"></form:input>
					</div>

					<label class="col-sm-2 control-label required-control" for="Metermake"><spring:message code="" text="Meter Make" /></label>
					<div class="col-sm-4">
						<c:set var="baseLookupCode" value="MMK" />
						<form:select path="orgMeterMas.mmMtrmake" class="form-control" id="ometerMake" disabled="${command.viewMode eq 'Y' ? true : false }">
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
						<form:input name="" type="text" class="form-control hasDecimal" path="orgMeterMas.mmInitialReading" readonly="" id="oinitilaReading" maxlength="10" disabled="${command.viewMode eq 'Y' ? true : false }"></form:input>
					</div>
					<label class="col-sm-2 control-label required-control" for="Metermake"><spring:message code="" text="Meter Max Reading" /></label>
					<div class="col-sm-4 ">
						<form:input name="" type="text" class="form-control hasDecimal" path="orgMeterMas.maxMeterRead" readonly="" id="omaxReading" maxlength="10" disabled="${command.viewMode eq 'Y' ? true : false }"></form:input>
					</div>
				</div>

				<div class="form-group ">
					<label class="col-sm-2 control-label"><spring:message code="water.meterRes.newMeterCost" /></label>
					<div class="col-sm-4">
						<form:input type="text" class="form-control hasDecimal" path="orgMeterMas.mmMtrcost" id="onewMeterCost" maxlength="10" disabled="${command.viewMode eq 'Y' ? true : false }"></form:input>
					</div>

					<label class="col-sm-2 control-label"><spring:message code="" text="Meter Installation Date" /></label>
					<div class="col-sm-4">
						<div class="input-group">
							<form:input class="form-control datepicker" id="ommInstallDate" path="orgMeterMas.mmInstallDate" disabled="${command.viewMode eq 'Y' ? true : false }" />
							<label class="input-group-addon" for="todate"><i class="fa fa-calendar"></i><span class="hide">Date</span></label>
						</div>
					</div>
				</div>
				
				<c:if test="${command.orgMeterMas.meterOwnerShip eq 'P'}">
					<div class="form-group" id="meterManYear">
					<label class="col-sm-2 control-label required-control" for="ManufacturingYear"><spring:message code="" text="Meter Manufacturing Year" /></label>
						<div class="col-sm-4 ">
							<c:set var="baseLookupCode" value="MMY" />
							<form:select path="orgMeterMas.manufacturingYearId" cssClass="form-control chosen-select-no-results"
								class="form-control mandColorClass" id="manufacturingYear" data-rule-required="true" disabled="${command.viewMode eq 'Y' ? true : false }">
								<form:option value="0"><spring:message code="water.select" /></form:option>
								<c:forEach items="${command.getReversedLevelData(baseLookupCode)}" var="lookUp">
									<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
								</c:forEach>
							</form:select>
						</div>
					</div>
				</c:if>
			</form:form>
		</div>
	</div>
</div>