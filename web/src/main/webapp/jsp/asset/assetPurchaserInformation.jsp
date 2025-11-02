<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript"
	src="js/asset/assetPurchaserInfromation.js"></script>
<div class="widget-content padding">
	<form:form action="AssetRegistration.html" id="assetPurchase"
		method="post" class="form-horizontal">
		<jsp:include page="/jsp/tiles/validationerror.jsp" />
		<div
			class="warning-div error-div alert alert-danger alert-dismissible"
			id="errorDivP"></div>
		<form:hidden path="modeType" id="modeType" />
		<div class="panel-group accordion-toggle"
			id="accordion_single_collapse1">
			<div class="panel panel-default">
				<div class="panel-heading">
					<h4 class="panel-title">
						<a data-toggle="collapse" class=""
							data-parent="#accordion_single_collapse1" href="#Applicant"><spring:message
								code="asset.purchaser.acquisition" /></a>
					</h4>
				</div>
				<div id="Applicant" class="panel-collapse collapse in">
					<div class="panel-body">

						<div class="form-group">
							<label class="control-label  col-sm-2" for="">
								<spring:message code="asset.purchaser.acquired" />
							</label>
							<div class="col-sm-4">
								<form:select
									path="astDetailsDTO.assetPurchaseInformationDTO.fromWhomAcquired"
									disabled="${command.modeType eq 'V'}"
									cssClass="form-control" id="vm_VendorId"
									onchange="setVendorCode();" >
									<form:option value="">
										<spring:message code='' text="Select" />
									</form:option>
									<c:forEach items="${command.vendorList}" var="vendor">
										<form:option value="${vendor.vmVendorid}"
											code="${vendor.vmVendorcode}">${vendor.vmVendorname}</form:option>
									</c:forEach>
								</form:select>
							</div>
							<apptags:input labelCode="asset.purchaser.manufacturer"
								isDisabled="${command.modeType eq 'V'}"
								path="astDetailsDTO.assetPurchaseInformationDTO.manufacturer"
								isMandatory="false" maxlegnth="100"></apptags:input>
						</div>
						<div class="form-group">
							<apptags:input labelCode="asset.purchaser.orderno"
								cssClass="form-control"
								isDisabled="${command.modeType eq 'V'}"
								path="astDetailsDTO.assetPurchaseInformationDTO.purchaseOrderNo"
								isMandatory="false" maxlegnth="50"></apptags:input>

							<label class="col-sm-2 control-label required-control " id="acqDate"
								for="datepicker"><spring:message 
									code="asset.acquisition.date" /></label>
							<div class="col-sm-4 ">
								<div class="input-group">
								<c:choose>
									<c:when test="${command.modeType eq 'C' || command.modeType eq 'V'}">
										<c:set var="backButtonAction" value="showTab('#astClass')" />
									</c:when>
									<c:otherwise>
										<c:set var="backButtonAction" value="backToHomePage()" />
									</c:otherwise>
								</c:choose>
									<form:input class="mandColorClass form-control datepicker" id="dateOfAcquisition" data-label="#acqDate"
										disabled="${command.modeType eq 'V' || (command.modeType eq 'E' && command.checkTransaction eq 'Y')}" isMandatory="true"
										path="astDetailsDTO.assetPurchaseInformationDTO.dateOfAcquisition" maxlength="10"></form:input>
									<span class="input-group-addon"><i
										class="fa fa-calendar"></i></span>
								</div>
							</div>

						</div>


						<div class="form-group">
							<apptags:input labelCode="asset.purchaser.cost"
								cssClass="decimal text-right form-control"
								isDisabled="${command.modeType eq 'V' || (command.modeType eq 'E' && command.checkTransaction eq 'Y')}"
								path="astDetailsDTO.assetPurchaseInformationDTO.costOfAcquisition"
								isMandatory="true" maxlegnth="18"></apptags:input>

							<apptags:input labelCode="asset.purchaser.initial.bookvalue"
								cssClass="decimal text-right form-control"
								isDisabled="${command.modeType eq 'V' || (command.modeType eq 'E')}"
								path="astDetailsDTO.assetPurchaseInformationDTO.initialBookValue"
								isMandatory="true" maxlegnth="18"></apptags:input>
						</div>

						<div class="form-group">
							<c:if test="${command.modeType eq 'V' || command.modeType eq 'E'}">
								<apptags:input labelCode="asset.purchaser.latest.bookvalue"
								cssClass="decimal text-right form-control"
								isDisabled="${command.modeType eq 'V' || command.modeType eq 'E'}"
								path="astDetailsDTO.assetPurchaseInformationDTO.latestBookValue"
								isMandatory="false" maxlegnth="18"></apptags:input>
							</c:if>

							<label class="col-sm-2 control-label" for=""> <spring:message
									code="asset.purchaser.paymentmode" /></label>
							<c:set var="baseLookupCode" value="PAY" />
							<apptags:lookupField
								items="${command.getLevelData(baseLookupCode)}"
								disabled="${command.modeType eq 'V'}"
								path="astDetailsDTO.assetPurchaseInformationDTO.modeOfPayment"
								cssClass="form-control" hasChildLookup="false" hasId="true"
								isMandatory="false" showAll="false"
								selectOptionLabelCode="Select" />
						</div>
						<div class="form-group">
							<apptags:lookupFieldSet baseLookupCode="CAS" hasId="true"
								disabled="${command.modeType eq 'V'}" showOnlyLabel="false"
								pathPrefix="astDetailsDTO.assetPurchaseInformationDTO.countryOfOrigin"
								isMandatory="false" hasLookupAlphaNumericSort="true"
								hasSubLookupAlphaNumericSort="true" cssClass="form-control"
								showAll="false" />
								
									<label class="col-sm-2 control-label " id="purDate"
								for="datepicker"><spring:message  
									code="asset.purchaseOrder.date" /></label>
							<div class="col-sm-4 ">
								<div class="input-group">
									<form:input class=" form-control datepicker" id="purchaseOrderDate" data-label="#purDate"
										disabled="${command.modeType eq 'V'}" isMandatory="false"
										path="astDetailsDTO.assetPurchaseInformationDTO.purchaseOrderDate" maxlength="10"></form:input>
									<span class="input-group-addon"><i
										class="fa fa-calendar"></i></span>
								</div>
							</div>
						</div>
						<div class="form-group">
							<label class="col-sm-2 control-label " id="creationDate"
								for="datepicker"><spring:message  
									code="asset.creation.date" /></label>
							<div class="col-sm-4 ">
								<div class="input-group">
									<form:input class=" form-control datepicker" id="astCreationDate" data-label="#creationDate"
										disabled="${command.modeType eq 'V' || (command.modeType eq 'E' && command.checkTransaction eq 'Y')}" isMandatory="false"
										path="astDetailsDTO.assetPurchaseInformationDTO.astCreationDate" maxlength="10"></form:input>
									<span class="input-group-addon"><i
										class="fa fa-calendar"></i></span>
								</div>
							</div>
							
							
							<label class="col-sm-2 control-label required-control" id="iniBookDate"
								for="datepicker"><spring:message  
									code="asset.initialbook.date" /></label>
							<div class="col-sm-4 ">
								<div class="input-group">
									<form:input class=" form-control datepicker" id="initialBookDate" data-label="#iniBookDate"
										disabled="${command.modeType eq 'V' || (command.modeType eq 'E' && command.checkTransaction eq 'Y')}" isMandatory="true"
										path="astDetailsDTO.assetPurchaseInformationDTO.initialBookDate" maxlength="10"></form:input>
									<span class="input-group-addon"><i
										class="fa fa-calendar"></i></span>
								</div>
							</div>
						
						</div>
					</div>
				</div>
			</div>
		</div>
		
		<c:if test="${command.approvalProcess ne 'Y' }">
		<div class="text-center">

			<c:choose>
				<c:when test="${command.modeType eq 'C' || command.modeType eq 'V'}">
					<c:set var="backButtonAction" value="showTab('#astClass')" />
				</c:when>
				<c:otherwise>
					<c:set var="backButtonAction" value="backToHomePage()" />
				</c:otherwise>
			</c:choose>
			<button type="button" class="btn btn-danger" name="button" id="Back"
				value="Back" onclick="${backButtonAction}">
				<spring:message code="asset.information.back" />
			</button>
			<c:if test="${command.modeType eq 'C'}">
				<button type="Reset" class="btn btn-warning"
					onclick="resetPurchase()">
					<spring:message code="reset.msg" text="Reset" />
				</button>
			</c:if>
			<c:if test="${command.modeType eq 'C' || command.modeType eq 'E'}">
				<button type="button" class="button-input btn btn-success"
					name="button" value="Save"
					onclick="saveAssetPurchaserInformation(this);" id="save">
					<spring:message code="asset.purchaser.save&continue" />
				</button>
			</c:if>
		</div>
	</c:if>	
	</form:form>
</div>