<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/asset/assetServiceInformation.js"></script>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<link href="assets/libs/jquery-datatables/css/dataTables.bootstrap.css"
	rel="stylesheet" type="text/css">
<script src="assets/libs/jquery-datatables/js/jquery.dataTables.min.js"></script>
<script src="assets/libs/jquery-datatables/js/dataTables.bootstrap.js"></script>
<div class="widget-content padding">
	<form:form action="AssetRegistration.html" id="assetService"
		method="post" class="form-horizontal">
		<jsp:include page="/jsp/tiles/validationerror.jsp" />
		<div
			class="warning-div error-div alert alert-danger alert-dismissible"
			id="errorDivS"></div>
		<form:hidden path="modeType" id="modeType" />
		<form:hidden path="bindingStatus" id="bindingStatus" />
		<div class="panel-group accordion-toggle"
			id="accordion_single_collapse1">
			<div class="panel panel-default">
				<div class="panel-heading">
					<h4 class="panel-title table" id="">
						<a data-toggle="collapse" class=""
							data-parent="#accordion_single_collapse1" href="#Applicant1"><spring:message
								code="asset.service.serviceinfo" /></a>
					</h4>
				</div>
				<c:choose>
					<c:when
						test="${command.modeType ne 'C' && fn:length(command.astDetailsDTO.astSerList)>0}">
						<%-- 				<c:if test="${command.modeType ne 'C' && fn:length(command.astDetailsDTO.astSerList)>0}"> --%>
						<div id="Applicant1" class="panel-collapse collapse in">
							<div class="panel-body">
								<!-- button----------------------- -->
								<table class="table table-striped table-bordered "
									id="serviceDataTable">
									<thead>
										<tr>
										<th align="left"><spring:message code="asset.service.serviceno"
												 /></th>
												<th align="center"><spring:message code="asset.service.serviceprov"
												 /></th>
										<th align="right"><spring:message code=""
												text="Actions" /> <c:if
												test="${command.modeType ne 'V'}">
													<button type="button" class="btn btn-blue-2 btn-sm"
														onclick="createData(${fn:length(command.astDetailsDTO.astSerList)},this);"
														title="Add Data" id="addbut" value="false">
														<i class="fa fa-plus-circle"></i>
													</button>
												</c:if></th>
										</tr>
									</thead>
									<tbody>
										<c:forEach items="${command.astDetailsDTO.astSerList}"
											var="astList" varStatus="count">
											<tr>
												<td>${astList.serviceNo}</td>
												<td>${astList.serviceProvider}</td>
											<td class="text-center">
											<c:if test="${command.modeType ne 'E'}">
														<button type="button" class="btn btn-blue-2 btn-sm "
															onClick="createData(${count.index},this);"
															title="View Asset">
															<i class="fa fa-eye"></i>
														</button>
												</c:if>
												 <c:if test="${command.modeType ne 'V'}">
														<button type="button" class="btn btn-success btn-sm "
															onclick="createData(${count.index},this);"
															title="Add Data">
															<i class="fa fa-pencil"></i>
														</button>
												</c:if>
											</td>
											</tr>
										</c:forEach>

									</tbody>
								</table>
							</div>
						</div>
						<%-- 				</c:if> --%>
					</c:when>
					<c:when test ="${command.modeType eq 'V' && fn:length(command.astDetailsDTO.astSerList)==0}">
						
						<div id="Applicant1" class="panel-collapse collapse in">
							<div class="panel-body">
								<!-- button----------------------- -->
								<table class="table table-striped table-bordered "
									id="serviceDataTable">
									<thead>
										<tr>
											<th align="left"><spring:message
													code="asset.service.serviceno" /></th>
											<th align="center"><spring:message
													code="asset.service.serviceprov" /></th>
											<th align="right"><spring:message code="" text="Actions" />
											</th>
										</tr>
									</thead>
									<tbody>

										<tr>
											<td>No Results Found</td>
											<td>No Results Found</td>
											<td>No Results Found</td>
										</tr>


									</tbody>
								</table>
							</div>
						</div>

					</c:when>
				</c:choose>
				<!--button------------------------------->
				<!--------------------------------------------- this is service information start-------------------------------------------------->
				<c:if
					test="${command.modeType eq 'C' || (fn:length(command.astDetailsDTO.astSerList)==0 && command.modeType eq 'E' )}">
					<div id="Applicant" class="panel-collapse collapse in">
						<div class="panel-body">
							<c:set var="index" value="0" scope="page" />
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
										<form:input class="form-control datepicker"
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
										<form:input class="form-control datepicker"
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
							<c:set var="index" value="${index + 1}" scope="page" />
						</div>
					</div>
				</c:if>

				<!--------------------------------------------- this is service information end---------------------------------------------- -->
			</div>
		</div>
		<div class="panel-group accordion-toggle"
			id="accordion_single_collapse1" style="display:none">
			<div class="panel-heading">
				<h4 class="panel-title table" id="">
					<a data-toggle="collapse" class=""
						data-parent="#accordion_single_collapse1" href="#a1"><spring:message
							code="asset.service.realstate" /></a>
				</h4>
			</div>
			<div id="a1" class="panel-collapse collapse in">
				<div class="panel-body">
					<div class="form-group" id="serviceno">
						<apptags:input labelCode="asset.service.assesmentno"
							cssClass="form-control hasNumber"
							isDisabled="${command.modeType eq 'V'}"
							path="astDetailsDTO.assetRealEstateInfoDTO.assessmentNo"
							isMandatory="false" maxlegnth="20"></apptags:input>
						<apptags:input labelCode="asset.service.regno"
							isDisabled="${command.modeType eq 'V'}"
							path="astDetailsDTO.assetRealEstateInfoDTO.propertyRegistrationNo"
							isMandatory="false" maxlegnth="20"></apptags:input>
					</div>
					<div class="form-group">
						<apptags:input labelCode="asser.service.taxcode"
							cssClass="form-control hasNumber"
							isDisabled="${command.modeType eq 'V'}"
							path="astDetailsDTO.assetRealEstateInfoDTO.taxCode"
							isMandatory="false" maxlegnth="20"></apptags:input>
						<apptags:input labelCode="asser.service.amount"
							cssClass="decimal text-right form-control"
							isDisabled="${command.modeType eq 'V'}"
							path="astDetailsDTO.assetRealEstateInfoDTO.realEstAmount"
							isMandatory="false" maxlegnth="18"></apptags:input>
					</div>
					<div class="form-group" id="taxcode">
						<label class="col-sm-2 control-label" for=""> <spring:message
								code="asser.service.taxzone" /></label>
						<div class="col-sm-4">
							<form:select
								path="astDetailsDTO.assetRealEstateInfoDTO.taxZoneLocation"
								disabled="${command.modeType eq 'V'}" cssClass="form-control"
								id="taxZoneId">
								<form:option value="0">
									<spring:message code='' text="Select" />
								</form:option>
								<c:forEach items="${command.location}" var="lookUp">
									<form:option value="${lookUp.lookUpId}" code="">${lookUp.descLangFirst}</form:option>
								</c:forEach>
							</form:select>
						</div>
						<%-- <c:set var="baseLookupCode" value="ATN" />
						<apptags:lookupField
							items="${command.getLevelData(baseLookupCode)}"
							disabled="${command.modeType eq 'V'}"
							path="astDetailsDTO.assetRealEstateInfoDTO.taxZoneLocation"
							cssClass="form-control" hasChildLookup="false" hasId="true"
							showAll="false" selectOptionLabelCode="Select"
							isMandatory="false" /> --%>
						<apptags:input labelCode="asser.service.municipality"
							isDisabled="${command.modeType eq 'V'}"
							path="astDetailsDTO.assetRealEstateInfoDTO.municipalityName"
							isMandatory="false" maxlegnth="100"></apptags:input>
					</div>
				</div>
			</div>
		</div>
		<c:if test="${command.approvalProcess ne 'Y' }">
			<div class="text-center">

				<c:choose>
					<c:when
						test="${command.modeType eq 'C' || command.modeType eq 'V'}">
						<c:set var="backButtonAction" value="showTab('#astRealEstate')" />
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
						onclick="resetService()">
						<spring:message code="reset.msg" text="Reset" />
					</button>
				</c:if>
				<c:if test="${command.modeType eq 'C' || command.modeType eq 'E'}">
					<button type="button" class="button-input btn btn-success"
						name="button" value="Save"
						onclick="saveAssetServiceInformation(this);" id="save">
						<spring:message code="asset.service.save&continue" />
					</button>
				</c:if>
			</div>
		</c:if>
	</form:form>
</div>
