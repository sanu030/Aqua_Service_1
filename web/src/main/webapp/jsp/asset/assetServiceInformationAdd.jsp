<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/asset/assetServiceInfoAdd.js"></script>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>

<div class="widget-content padding">
	<form:form action="AssetRegistration.html" id="assetServiceAdd"
		method="post" class="form-horizontal">

		<form:hidden path="modeType" id="modeType" />
		<form:hidden path="bindingStatus" id="bindingStatus1" />
		<div class="panel-group accordion-toggle"
			id="accordion_single_collapse1">
			<div class="panel panel-default">
				<!--------------------------------------------- this is service information start-------------------------------------------------->

				<div id="Applicant" class="panel-collapse collapse in">
					<jsp:include page="/jsp/tiles/validationerror.jsp" />
					<div
						class="warning-div error-div alert alert-danger alert-dismissible"
						id="errorDivAdd"></div>
					<div class="panel-body">
						<c:set var="index" value="${command.index}" scope="page" />
						<form:hidden path="astDetailsDTO.astSerList[${index}].editFlag"
							value="E" />
						<div class="form-group">
							<apptags:input labelCode="asset.service.serviceno"
								cssClass="form-control alphaNumeric"
								isDisabled="${command.modeType eq 'V'}"
								path="astDetailsDTO.astSerList[${index}].serviceNo"
								isMandatory="true" maxlegnth="20"></apptags:input>
							<apptags:input labelCode="asset.service.serviceprov"
								isDisabled="${command.modeType eq 'V'}"
								path="astDetailsDTO.astSerList[${index}].serviceProvider"
								isMandatory="true" maxlegnth="100"></apptags:input>
						</div>
						<div class="form-group">
							<label class="col-sm-2 control-label" for=""><spring:message
									code="asset.service.startdate" /></label>
							<div class="col-sm-4">
								<div class="input-group">
									<form:input class="form-control datepicker popup-date"
										disabled="${command.modeType eq 'V'}" id="serviceStartDate"
										path="astDetailsDTO.astSerList[${index}].serviceStartDate"
										isMandatory="false" maxlength="10"></form:input>
									<span class="input-group-addon"><i
										class="fa fa-calendar"></i></span>
								</div>
							</div>
							<label class="col-sm-2 control-label" for=""><spring:message
									code="asset.service.expiredate" /></label>
							<div class="col-sm-4">
								<div class="input-group">
									<form:input class="form-control datepicker popup-date"
										disabled="${command.modeType eq 'V'}" id="serviceExpiryDate"
										path="astDetailsDTO.astSerList[${index}].serviceExpiryDate"
										isMandatory="false" maxlength="10"></form:input>
									<span class="input-group-addon"><i
										class="fa fa-calendar"></i></span>
								</div>
							</div>

						</div>
						<div class="form-group">
							<apptags:input labelCode="asset.service.amount"
								isDisabled="${command.modeType eq 'V'}"
								cssClass="decimal text-right form-control"
								path="astDetailsDTO.astSerList[${index}].amount"
								isMandatory="false" maxlegnth="18"></apptags:input>
							<apptags:input labelCode="asset.service.warranty"
								isDisabled="${command.modeType eq 'V'}"
								cssClass="form-control hasNumber"
								path="astDetailsDTO.astSerList[${index}].warrenty"
								isMandatory="false" maxlegnth="18"></apptags:input>
						</div>

						<div class="form-group">
							<label class="col-sm-2 control-label " for="costcenter">
								<spring:message code="asset.service.costcenter" />
							</label>
							<div class="col-sm-4">
								<form:select
									path="astDetailsDTO.astSerList[${index}].costCenter"
									disabled="${command.modeType eq 'V'}"
									cssClass="form-control chosen-select-no-results"
									id="ServiceCostCenterId">
									<form:option value="">
										<spring:message code='' text="Select" />
									</form:option>
									<c:forEach items="${command.acHeadCode}" var="costCenterList">
										<form:option value="${costCenterList.lookUpId }"
											code="${costCenterList.lookUpId}">${costCenterList.lookUpDesc}</form:option>
									</c:forEach>
								</form:select>
							</div>

							<apptags:textArea labelCode="asset.service.content"
								isDisabled="${command.modeType eq 'V'}"
								path="astDetailsDTO.astSerList[${index}].serviceContent"
								isMandatory="false" maxlegnth="100"></apptags:textArea>
						</div>

						<div class="form-group">
							<apptags:textArea labelCode="assetservice.description"
								isDisabled="${command.modeType eq 'V'}"
								path="astDetailsDTO.astSerList[${index}].serviceDescription"
								isMandatory="false" maxlegnth="100"></apptags:textArea>
						</div>

					</div>
				</div>
				<!--------------------------------------------- this is service information end---------------------------------------------- -->
				<c:if test="${command.modeType ne 'V'}">
					<div class="text-center">
						<button type="button" class="button-input btn btn-success"
							name="button" value="Save" onclick="saveAstServiceInfo(this)"
							id="save">
							<spring:message code="" text="Save" />
						</button>
						<c:set var="index" value="${index + 1}" scope="page" />
						<button type="button" class="btn btn-danger" name="button"
							id="Back" value="Back" onclick="CloseFancyBox(this);">
							<spring:message code="asset.information.back" />
						</button>
					</div>
				</c:if>
			</div>
		</div>
	</form:form>
</div>