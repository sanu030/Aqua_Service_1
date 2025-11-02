<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/file-upload.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/water/noDues.js"></script>

<div id="validationDiv">
	<!-- Start Content here -->
	<apptags:breadcrumb></apptags:breadcrumb>
	<div class="content">
		<div class="widget">
			<div class="widget-header">
				<h2>No Dues Application Form</h2>
				<apptags:helpDoc url="NoDuesApplicationForm.html"></apptags:helpDoc>
			</div>
			<div class="widget-content padding">
				<div class="mand-label clearfix">
					<span><spring:message code="water.fieldwith" /> <i class="text-red-1">*</i> <spring:message code="water.ismandtry" /> </span>
				</div>
				<form:form action="NoDuesApplicationForm.html" class="form-horizontal form" name="NoDuesApplicationForm" id="NoDuesApplicationForm">
					<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv" style="display: none;"></div>
					<jsp:include page="/jsp/tiles/validationerror.jsp" />
					<div id="printDiv">
						<div class="panel-group accordion-toggle" id="accordion_single_collapse">



							<div class="accordion-toggle">
								<h4 class="margin-top-0 margin-bottom-10 panel-title">
									<a data-toggle="collapse" href="#Applicant"><spring:message code="applicantinfo.label.header" /></a>
								</h4>
								<div class="panel-collapse collapse in" id="Applicant">
									<div class="form-group">
										<label class="col-sm-2 control-label required-control" for="applicantTitle"><spring:message code="applicantinfo.label.title" /></label>
										<c:set var="baseLookupCode" value="TTL" />
										<apptags:lookupField items="${command.getLevelData(baseLookupCode)}" path="applicantDetailDto.applicantTitle" cssClass="form-control" hasChildLookup="false" hasId="true" showAll="false" disabled="${disabled}" selectOptionLabelCode="applicantinfo.label.select" isMandatory="true" />
										<label class="col-sm-2 control-label required-control" for="firstName"><spring:message code="applicantinfo.label.firstname" /></label>
										<div class="col-sm-4">
											<form:input name="" type="text" class="form-control hasNameClass hasNoSpace" readonly="${disabled}" path="applicantDetailDto.applicantFirstName" id="firstName" maxlength="50" data-rule-required="true"></form:input>
										</div>
									</div>
									<div class="form-group">
										<label class="col-sm-2 control-label" for="middleName"><spring:message code="applicantinfo.label.middlename" /></label>
										<div class="col-sm-4">
											<form:input name="" type="text" class="form-control hasNameClass hasNoSpace" readonly="${disabled}" path="applicantDetailDto.applicantMiddleName" id="middleName" maxlength="50"></form:input>
										</div>
										<label class="col-sm-2 control-label required-control " for="lastName"><spring:message code="applicantinfo.label.lastname" /></label>
										<div class="col-sm-4">
											<form:input name="" type="text" class="form-control hasNameClass hasNoSpace" readonly="${disabled}" path="applicantDetailDto.applicantLastName" id="lastName" data-rule-required="true" maxlength="50"></form:input>
										</div>
									</div>

									<div class="form-group">
										<label class="col-sm-2 control-label required-control"><spring:message code="applicantinfo.label.mobile" /></label>
										<div class="col-sm-4">
											<form:input name="" type="text" class="form-control hasMobileNo" readonly="${disabled}" maxlength="10" path="applicantDetailDto.mobileNo" id="mobileNo" data-rule-required="true"></form:input>
										</div>

										<label class="col-sm-2 control-label required-control"><spring:message code="applicantinfo.label.email" /></label>
										<div class="col-sm-4">
											<form:input name="" type="text" class="form-control hasemailclass" readonly="${disabled}" path="applicantDetailDto.emailId" id="emailId" data-rule-required="true"></form:input>
										</div>
									</div>
									<div class="form-group">
										<label class="col-sm-2 control-label required-control"><spring:message code="address.line1" /></label>
										<div class="col-sm-4">
											<form:input name="" type="text" class="form-control" readonly="${disabled}" path="applicantDetailDto.areaName" id="areaName" data-rule-required="true" maxlength="100"></form:input>
										</div>
										<label class="col-sm-2 control-label"><spring:message code="address.line2" /></label>
										<div class="col-sm-4">
											<form:input name="" type="text" class="form-control" readonly="${disabled}" path="applicantDetailDto.villageTownSub" id="villTownCity" maxlength="100"></form:input>
										</div>
									</div>
									<div class="form-group">
										<label class="col-sm-2 control-label"><spring:message code="address.line3" /></label>
										<div class="col-sm-4">
											<form:input name="" type="text" class="form-control" readonly="${disabled}" path="applicantDetailDto.roadName" id="roadName" maxlength="100"></form:input>
										</div>
										<label class="col-sm-2 control-label"><spring:message code="" text="Address Line 4" /></label>
										<div class="col-sm-4">
											<form:input name="" type="text" class="form-control" readonly="${disabled}" path="applicantDetailDto.buildingName" id="blockName" maxlength="100"></form:input>
										</div>
									</div>

									<div class="form-group">
										<label class="col-sm-2 control-label required-control"><spring:message code="applicantinfo.label.pincode" /></label>
										<div class="col-sm-4">
											<form:input name="" type="text" class="form-control hasNumber" readonly="${disabled}" path="applicantDetailDto.pinCode" id="pinCode" maxlength="6" minlength="6" data-rule-required="true"></form:input>
										</div>
										<apptags:select labelCode="Ward" isMandatory="true" items="${command.location}" path="applicantDetailDto.dwzid1" selectOptionLabelCode="select" isLookUpItem="true"></apptags:select>
									</div>

									<div class="form-group">

										<label class="col-sm-2 control-label required-control"><spring:message code="prop.number" /></label>
										<div class="col-sm-4">
											<form:input name="" type="text" class="form-control" data-rule-required="true" path="applicantDetailDto.sacNo" id="propertyNumber" maxlength="15"></form:input>
										</div>
										
										<label class="col-sm-2 control-label"><spring:message code="" text="AUTODCR No./File No." /></label>
										<div class="col-sm-4">
											<form:input name="" type="text" class="form-control"  path="mainDto.planNo" id="adcrNo" maxlength="100"></form:input>
										</div>


									</div>

								</div>
							</div>

							<div class="panel panel-default">
								<div class="panel-heading">
									<h4 class="panel-title">
										<a data-toggle="collapse" class="collapsed" data-parent="#accordion_single_collapse" href="#ConsumerDetails"> <spring:message code="" text="Site Address" />
										</a>
									</h4>
								</div>
								<div id="ConsumerDetails" class="panel-collapse collapse">
									<div class="panel-body">

										<div class="form-group">
											<div class="col-sm-6">
												<label class="checkbox-inline" for="isConsumer"> <form:checkbox path="isConsumer" value="" id="isConsumer" /> <spring:message code="water.isConsumerSame" text="Is Applicant is Connection Holder?" />
												</label>
											</div>
										</div>
										<div id="hideConsumerDetails">

											<div class="form-group">

												<label class="col-sm-2 control-label required-control" for="cbillingAreaName"><spring:message code="address.line1" text="Address Line1" /></label>
												<div class="col-sm-4">
													<form:input name="" type="text" class="form-control " path="applicantDetailDto.apmPostalAddress1" id="csAddressLine1" maxlength="100"></form:input>
												</div>
												<label class="col-sm-2 control-label" for="cbillingCityName"><spring:message code="address.line2" text="Address Line2" /></label>
												<div class="col-sm-4">
													<form:input name="" type="text" class="form-control " path="applicantDetailDto.apmPostalAddress2" id="csAddressLine2" maxlength="100"></form:input>
												</div>
											</div>

											<div class="form-group">
												<label class="col-sm-2 control-label" for="cbillingRoadName"><spring:message code="address.line3" text="Address Line3" /></label>
												<div class="col-sm-4">
													<form:input name="" type="text" class="form-control " path="applicantDetailDto.apmPostalAddress3" id="csAddressLine3" maxlength="100"></form:input>
												</div>
												<label class="col-sm-2 control-label" for="cbillingPinCode"><spring:message code="" text="Address Line 4" /></label>
												<div class="col-sm-4">
													<form:input name="" type="text" class="form-control hideElement" path="applicantDetailDto.apmPostalAddress4" id="csAddressLine4" maxlength="100"></form:input>
												</div>

											</div>

											<div class="form-group">
												<label class="col-sm-2 control-label required-control" for="cbillingPinCode"><spring:message code="water.pincode" /></label>
												<div class="col-sm-4">
													<form:input name="" type="text" class="form-control hasNumber hideElement" path="applicantDetailDto.apaPostalPincode" id="csPinCode" maxlength="6"></form:input>
												</div>
											</div>
										</div>
									</div>
								</div>
							</div>

							<div class="panel-heading">
								<h4 class="panel-title margin-bottom-10 margin-top-10">
									<a data-toggle="collapse" class="collapsed" data-parent="#accordion_single_collapse" href="#appplicationFor"> <spring:message code="" text="Application For Receovery Of Extra Water / Extra Sewrage Charges" />
									</a>
								</h4>
							</div>
							<div id="appplicationFor" class="panel-collapse collapse">
								<div class="panel-body">
									<div class="form-group">
										<div>
											<div class="radio col-sm-6">
												<label class="radio-inline margin-top-15"> <form:radiobutton class="escewcDiv" path="escOrEwc" value="EWC" id="ewcDiv" disabled="" /> Extra Water Charges & Extra Sewrage Charges (Municipal water for construction Purpose)
												</label>
											</div>
											<div class="radio col-sm-6">
												<label class="radio-inline margin-top-15"> <form:radiobutton class="escewcDiv" path="escOrEwc" value="ESC" id="escDiv" disabled="" /> Extra Sewrage Charges (Other than Municipal water for Construction purpose)
												</label>
											</div>
										</div>
									</div>
								</div>


								<%-- 	<div class="form-group">
								<label class="col-sm-2 control-label required-control"><spring:message code="" text="IOD Number" /></label>
								<div class="col-sm-4">
									<form:input name="" type="text" class="form-control" data-rule-required="true" path="" id="" maxlength=""></form:input>
								</div>
								<label class="col-sm-2 control-label required-control"><spring:message code="" text="IOD Date" /></label>
								<div class="col-xs-4">
									<div class="input-group ">
										<form:input class="form-control datepicker dateClass" path="" disabled="${viewMode eq 'Y' ? true : false }" />
										<label class="input-group-addon" for="trasaction-date-icon30"><i class="fa fa-calendar"></i> </label>
									</div>
								</div>
							</div>

							<div class="form-group">

								<label class="col-sm-2 control-label required-control"><spring:message code="" text="CC Number" /></label>
								<div class="col-sm-4">
									<form:input name="" type="text" class="form-control" data-rule-required="true" path="" id="" maxlength=""></form:input>

								</div>
								<label class="col-sm-2 control-label required-control"><spring:message code="" text="CC Date" /></label>
								<div class="col-xs-4">
									<div class="input-group ">
										<form:input class="form-control datepicker dateClass" path="" disabled="${viewMode eq 'Y' ? true : false }" />
										<label class="input-group-addon" for="trasaction-date-icon30"><i class="fa fa-calendar"></i> </label>
									</div>
								</div>

							</div>

							<div class="form-group">

								<label class="col-sm-2 control-label required-control"><spring:message code="" text="AA Plan Number" /></label>
								<div class="col-sm-4">
									<form:input name="" type="text" class="form-control" data-rule-required="true" path="" id="" maxlength=""></form:input>

								</div>
								<label class="col-sm-2 control-label required-control"><spring:message code="" text="AA Date" /></label>
								<div class="col-xs-4">
									<div class="input-group ">
										<form:input class="form-control datepicker dateClass" path="" disabled="${viewMode eq 'Y' ? true : false }" />
										<label class="input-group-addon" for="trasaction-date-icon30"><i class="fa fa-calendar"></i> </label>
									</div>
								</div>

							</div> --%>

								<div class="form-group">

									<label class="col-sm-2 control-label required-control"><spring:message code="" text="Payment Details (If Already Paid Receipt Number)" /></label>
									<div class="col-sm-4">
										<form:textarea name="" type="text" class="form-control" data-rule-required="true" path="mainDto.paymnetDetails" id="paymnetDetails" maxlength="200"></form:textarea>
									</div>
								</div>


								<div class="padding-top-20">

									<h4>
										<spring:message code="" text="Area Statement" />
									</h4>


									<label class="col-sm-12 ESCEWCForm"><spring:message code="" text="Residential area in Sq. mtr (Premises covered under Water Charges Rules 1.1 and 1.01 A)" /> </label>
								</div>
								<table class="table table-bordered table-fixed ESCEWCForm" id="tbl_EWCR" style="table-layout: solid #848484 !important">
									<thead>
										<tr>
											<th colspan="8" class="text-center">ELIGIBLE AREA FOR EWC + ESC</th>
										</tr>
										<tr>
											<th class="text-center" width="2%">Sr. No.</th>
											<th class="text-center" width="5%">Description Of Plan</th>
											<th class="text-center" width="5%">(IOD/CC/AA/Draft)Number</th>
											<th class="text-center" width="5%">(IOD/CC/AA/Draft) Date</th>
											<th class="text-center" width="5%">BUA Including Fungible Area Reflected Annexure 'A'</th>
											<th class="text-center" width="5%">Basement Area In Sq.Mts</th>
											<th class="text-center" width="5%">Covered Area In Sq.Mts</th>
											<th class="text-center" width="2%"><a data-placement="top" title="Add" class="btn btn-blue-2 btn-sm" data-original-title="<spring:message code="water.add"/>" id="addEWCR" onclick="addTableRow1('tbl_EWCR',false)"><i class="fa fa-plus"></i></a></th>
										</tr>
									</thead>
									<tbody>
										<c:choose>
											<c:when test="${empty command.resPlanDetails}">
												<tr id="EWCR0" class="appendableClass">
													<td><form:input class="form-control" value="1" type="text" id="EWCRSrNo0" path="" readonly="true" /></td>
													<td><c:set var="baseLookupCode" value="DOP" /> <form:select path="resPlanDetails[0].descOfPlan" class="form-control" id="rdescOfPlan0">
															<form:option value="0">
																<spring:message code="water.select" />
															</form:option>
															<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
																<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
															</c:forEach>
														</form:select></td>
													<td><form:input path="resPlanDetails[0].planNo" class="form-control" type="text" id="rplanNo0" maxlength="50" /></td>
													<td><form:input path="resPlanDetails[0].planDate" class="form-control datepicker" id="rplanDate0" /></td>
													<td><form:input path="resPlanDetails[0].totalBuaArea" class="form-control buaAreaClass has2Decimal" type="text" id="rtotalBuaArea0" maxlength="14" onblur="" /></td>
													<td><form:input path="resPlanDetails[0].totalBasementArea" class="form-control basementClass has2Decimal" type="text" id="rtotalBasementArea0" maxlength="14" onblur="" /></td>
													<td><form:input path="resPlanDetails[0].totalCoverArea" class="form-control coverClass has2Decimal" type="text" id="rtotalCoverArea0" maxlength="14" onblur="" /></td>
													<td class="text-center" style="white-space: nowrap"><a data-placement="top" title="Delete" class="btn btn-danger btn-sm" data-original-title="<spring:message code="water.delete"/>" id=deleteConnection onclick="deleteEntry('tbl_EWCR',$(this),'sequence0')"><i class="fa fa-trash"></i></a></td>
												</tr>
											</c:when>
											<c:otherwise>

												<c:forEach var="link" varStatus="status" items="${command.resPlanDetails}">
													<tr id="EWCR${status.count-1}" class="appendableClass">
														<td><form:input class="form-control" value="${status.count}" type="text" id="EWCRSrNo${status.count-1}" path="" readonly="true" /></td>
														<td><c:set var="baseLookupCode" value="DOP" /> <form:select path="resPlanDetails[${status.count-1}].descOfPlan" class="form-control" id="rdescOfPlan${status.count-1}">
																<form:option value="0">
																	<spring:message code="water.select" />
																</form:option>
																<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
																	<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
																</c:forEach>
															</form:select></td>
														<td><form:input path="resPlanDetails[${status.count-1}].planNo" class="form-control" type="text" id="rplanNo${status.count-1}" maxlength="50" /></td>
														<td><form:input path="resPlanDetails[${status.count-1}].planDate" class="form-control datepicker" id="rplanDate${status.count-1}" /></td>
														<td><form:input path="resPlanDetails[${status.count-1}].totalBuaArea" class="form-control buaAreaClass has2Decimal" type="text" id="rtotalBuaArea${status.count-1}" maxlength="14" onblur="" /></td>
														<td><form:input path="resPlanDetails[${status.count-1}].totalBasementArea" class="form-control basementClass has2Decimal" type="text" id="rtotalBasementArea${status.count-1}" maxlength="14" onblur="" /></td>
														<td><form:input path="resPlanDetails[${status.count-1}].totalCoverArea" class="form-control coverClass has2Decimal" type="text" id="rtotalCoverArea${status.count-1}" maxlength="14" onblur="" /></td>
														<td class="text-center" style="white-space: nowrap"><a data-placement="top" title="Delete" class="btn btn-danger btn-sm" data-original-title="<spring:message code="water.delete"/>" id=deleteConnection onclick="deleteEntry('tbl_EWCR',$(this),'sequence${status.count-1}')"><i class="fa fa-trash"></i></a></td>
													</tr>
												</c:forEach>
											</c:otherwise>
										</c:choose>
									</tbody>
								</table>


								<div class="form-group padding-top-20 ESCEWCForm">
									<label class="col-sm-12"><spring:message code="" text="Non Residential area in Sq.Mt (Premises covered other than Water Charges Rules 1.1 and 1.01 A)" /></label>

								</div>
								<table class="table table-bordered table-fixed ESCEWCForm" id="tbl_EWCNR" style="table-layout: solid #848484 !important">
									<thead>
										<tr>
											<th colspan="8" class="text-center">ELIGIBLE AREA FOR EWC + ESC</th>
										</tr>
										<tr>
											<th class="text-center" width="2%">Sr. No.</th>
											<th class="text-center" width="5%">Description Of Plan</th>
											<th class="text-center" width="5%">(IOD/CC/AA/Draft)Number</th>
											<th class="text-center" width="5%">(IOD/CC/AA/Draft) Date</th>
											<th class="text-center" width="5%">BUA Including Fungible Area Reflected Annexure 'A'</th>
											<th class="text-center" width="5%">Basement Area In Sq.Mts</th>
											<th class="text-center" width="5%">Covered Area In Sq.Mts</th>
											<th class="text-center" width="2%"><a data-placement="top" title="Add" class="btn btn-blue-2 btn-sm" data-original-title="<spring:message code="water.add"/>" id="addEWCNR" onclick="addTableRow1('tbl_EWCNR',false)"><i class="fa fa-plus"></i></a></th>
										</tr>
									</thead>
									<tbody>
										<c:choose>
											<c:when test="${empty command.nonResPlanDetails}">
												<tr id="EWCNR0" class="appendableClass">
													<td><form:input class="form-control" value="1" id="ewcnrSrNo0" path="" type="text" readonly="true" /></td>
													<td><c:set var="baseLookupCode" value="DOP" /> <apptags:lookupField items="${command.getLevelData(baseLookupCode)}" path="nonResPlanDetails[0].descOfPlan" cssClass="form-control" hasChildLookup="false" hasId="true" showAll="false" selectOptionLabelCode="select" isMandatory="true" hasTableForm="true" /></td>
													<td><form:input path="nonResPlanDetails[0].planNo" class="form-control" type="text" id="nRplanNo0" maxlength="50" /></td>
													<td><form:input path="nonResPlanDetails[0].planDate" class="form-control datepicker" id="nRplanDate0" /></td>
													<td><form:input path="nonResPlanDetails[0].totalBuaArea" class="form-control buaAreaClass has2Decimal" type="text" id="nRtotalBuaArea0" maxlength="14" /></td>
													<td><form:input path="nonResPlanDetails[0].totalBasementArea" class="form-control basementClass has2Decimal" type="text" id="nRtotalBasementArea0" maxlength="14" /></td>
													<td><form:input path="nonResPlanDetails[0].totalCoverArea" class="form-control coverClass has2Decimal" type="text" id="nRtotalCoverArea0" maxlength="14" /></td>
													<td class="text-center" style="white-space: nowrap"><a data-placement="top" title="Delete" class="btn btn-danger btn-sm" data-original-title="<spring:message code="water.delete"/>" id=deleteConnection onclick="deleteEntry('tbl_EWCNR',$(this),'sequence0')"><i class="fa fa-trash"></i></a></td>
												</tr>
											</c:when>
											<c:otherwise>
												<c:forEach var="link" varStatus="status" items="${command.nonResPlanDetails}">
													<tr id="EWCNR${status.count-1}" class="appendableClass">
														<td><form:input class="form-control" value="${status.count}" id="ewcnrSrNo${status.count-1}" path="" type="text" readonly="true" /></td>
														<td><c:set var="baseLookupCode" value="DOP" /> <apptags:lookupField items="${command.getLevelData(baseLookupCode)}" path="nonResPlanDetails[${status.count-1}].descOfPlan" cssClass="form-control" hasChildLookup="false" hasId="true" showAll="false" selectOptionLabelCode="select" isMandatory="true" hasTableForm="true" /></td>
														<td><form:input path="nonResPlanDetails[${status.count-1}].planNo" class="form-control" type="text" id="nRplanNo${status.count-1}" maxlength="50" /></td>
														<td><form:input path="nonResPlanDetails[${status.count-1}].planDate" class="form-control datepicker" id="nRplanDate${status.count-1}" /></td>
														<td><form:input path="nonResPlanDetails[${status.count-1}].totalBuaArea" class="form-control buaAreaClass has2Decimal" type="text" id="nRtotalBuaArea${status.count-1}" maxlength="14" /></td>
														<td><form:input path="nonResPlanDetails[${status.count-1}].totalBasementArea" class="form-control basementClass has2Decimal" type="text" id="nRtotalBasementArea${status.count-1}" maxlength="14" /></td>
														<td><form:input path="nonResPlanDetails[${status.count-1}].totalCoverArea" class="form-control coverClass has2Decimal" type="text" id="nRtotalCoverArea${status.count-1}" maxlength="14" /></td>
														<td class="text-center" style="white-space: nowrap"><a data-placement="top" title="Delete" class="btn btn-danger btn-sm" data-original-title="<spring:message code="water.delete"/>" id=deleteConnection onclick="deleteEntry('tbl_EWCNR',$(this),'sequence${status.count-1}')"><i class="fa fa-trash"></i></a></td>
													</tr>
												</c:forEach>

											</c:otherwise>
										</c:choose>
									</tbody>
								</table>



								<div class="form-group padding-top-20 ESCForm">
									<label class="col-sm-2 control-label required-control"><spring:message code="" text="The Source of Water for construction purpose" /></label>
									<div class="col-xs-4">
										<form:input name="" type="text" class="form-control" data-rule-required="true" path="escPlanDetails[0].sourceOfwater" id="sourceOfwater" maxlength=""></form:input>
									</div>

								</div>
								<table class="table table-bordered table-fixed ESCForm" id="tbl_ESC" style="table-layout: solid #848484 !important">
									<thead>
										<tr>
											<th colspan="8" class="text-center">ELIGIBLE AREA ESC</th>
										</tr>
										<tr>
											<th class="text-center" width="2%">Sr. No.</th>
											<th class="text-center" width="5%">Description Of Plan</th>
											<th class="text-center" width="5%">(IOD/CC/AA/Draft)Number</th>
											<th class="text-center" width="5%">(IOD/CC/AA/Draft) Date</th>
											<th class="text-center" width="5%">BUA Including Fungible Area Reflected Annexure 'A'</th>
											<th class="text-center" width="5%">Basement Area In Sq.Mts</th>
											<th class="text-center" width="5%">Covered Area In Sq.Mts</th>
											<th class="text-center" width="2%"><a data-placement="top" title="Add" class="btn btn-blue-2 btn-sm" data-original-title="<spring:message code="water.add"/>" id="addESC" onclick="addTableRow1('tbl_ESC',false)"><i class="fa fa-plus"></i></a></th>
										</tr>
									</thead>
									<tbody>
										<c:choose>
											<c:when test="${empty command.escPlanDetails}">
												<tr id="ESC0" class="appendableClass">
													<td><form:input class="form-control" value="1" id="escSrNo0" type="text" path="" readonly="true" /></td>
													<td><c:set var="baseLookupCode" value="DOP" /> <apptags:lookupField items="${command.getLevelData(baseLookupCode)}" path="escPlanDetails[0].descOfPlan" cssClass="form-control" hasChildLookup="false" hasId="true" showAll="false" selectOptionLabelCode="select" isMandatory="true" hasTableForm="true" /></td>
													<td><form:input path="escPlanDetails[0].planNo" class="form-control" type="text" id="escplanNo0" maxlength="50" /></td>
													<td><form:input path="escPlanDetails[0].planDate" class="form-control datepicker" id="escplanDate0" /></td>
													<td><form:input path="escPlanDetails[0].totalBuaArea" class="form-control buaAreaClass has2Decimal" type="text" id="esctotalBuaArea0" maxlength="14" /></td>
													<td><form:input path="escPlanDetails[0].totalBasementArea" class="form-control basementClass has2Decimal" type="text" id="esctotalBasementArea0" maxlength="14" /></td>
													<td><form:input path="escPlanDetails[0].totalCoverArea" class="form-control coverClass has2Decimal" type="text" id="esctotalCoverArea0" disabled="" maxlength="14" /></td>
													<td class="text-center" style="white-space: nowrap"><a data-placement="top" title="Delete" class="btn btn-danger btn-sm" data-original-title="<spring:message code="water.delete"/>" id=deleteConnection onclick="deleteEntry('tbl_ESC',$(this),'sequence0')"><i class="fa fa-trash"></i></a></td>
												</tr>

											</c:when>
											<c:otherwise>
												<c:forEach var="link" varStatus="status" items="${command.escPlanDetails}">
													<tr id="ESC${status.count-1}" class="appendableClass">
														<td><form:input class="form-control" value="${status.count}" id="escSrNo${status.count-1}" type="text" path="" readonly="true" /></td>
														<td><c:set var="baseLookupCode" value="DOP" /> <apptags:lookupField items="${command.getLevelData(baseLookupCode)}" path="escPlanDetails[${status.count-1}].descOfPlan" cssClass="form-control" hasChildLookup="false" hasId="true" showAll="false" selectOptionLabelCode="select" isMandatory="true" hasTableForm="true" /></td>
														<td><form:input path="escPlanDetails[${status.count-1}].planNo" class="form-control" type="text" id="escplanNo${status.count-1}" maxlength="50" /></td>
														<td><form:input path="escPlanDetails[${status.count-1}].planDate" class="form-control datepicker" id="escplanDate${status.count-1}" /></td>
														<td><form:input path="escPlanDetails[${status.count-1}].totalBuaArea" class="form-control buaAreaClass has2Decimal" type="text" id="esctotalBuaArea${status.count-1}" maxlength="14" /></td>
														<td><form:input path="escPlanDetails[${status.count-1}].totalBasementArea" class="form-control basementClass has2Decimal" type="text" id="esctotalBasementArea${status.count-1}" maxlength="14" /></td>
														<td><form:input path="escPlanDetails[${status.count-1}].totalCoverArea" class="form-control coverClass has2Decimal" type="text" id="esctotalCoverArea${status.count-1}" disabled="" maxlength="14" /></td>
														<td class="text-center" style="white-space: nowrap"><a data-placement="top" title="Delete" class="btn btn-danger btn-sm" data-original-title="<spring:message code="water.delete"/>" id=deleteConnection onclick="deleteEntry('tbl_ESC',$(this),'sequence${status.count-1}')"><i class="fa fa-trash"></i></a></td>
													</tr>
												</c:forEach>

											</c:otherwise>
										</c:choose>
									</tbody>
								</table>



								<div class="padding-top-20">

									<h4>
										<spring:message code="" text="Pro-rata Details :" />
									</h4>
								</div>
								<div id="proRata" class="panel-collapse collapse">

									<div class="panel-body">
										<div class="form-group">
											<label class="col-sm-12 control-label "><spring:message code="" text="Length of DP road affecting the Plot under development (Length shall be calculated by adding all sides of each DP road in metre )" /></label>
										</div>
										<div class="form-group">
											<label class="col-sm-2 control-label "><spring:message code="" text="i.   Length of DP Road L1 : " /></label>
											<div class="col-sm-4">
												<form:input name="" type="text" class="form-control hasDecimal" data-rule-required="true" path="mainDto.dpLength1" id="dpLength1" maxlength="15"></form:input>
											</div>
										</div>
										<div class="form-group">
											<label class="col-sm-2 control-label "><spring:message code="" text=" ii.  Length of DP Road L2 : " /></label>
											<div class="col-sm-4">
												<form:input name="" type="text" class="form-control hasDecimal" data-rule-required="true" path="mainDto.dpLength2" id="dpLength2" maxlength="15"></form:input>
											</div>
										</div>
										<div class="form-group">
											<label class="col-sm-2 control-label "><spring:message code="" text=" iii. Length of DP Road L3 :" /></label>
											<div class="col-sm-4">
												<form:input name="" type="text" class="form-control hasDecimal" data-rule-required="true" path="mainDto.dpLength3" id="dpLength3" maxlength="15"></form:input>
											</div>
										</div>
										<div class="form-group">
											<label class="col-sm-2 control-label "><spring:message code="" text=" iv.  Length of DP Road L4 :" /></label>
											<div class="col-sm-4">
												<form:input name="" type="text" class="form-control hasDecimal" data-rule-required="true" path="mainDto.dpLength4" id="dpLength4" maxlength="15"></form:input>
											</div>
										</div>
									</div>

								</div>
							</div>


							<div class="panel-heading">
								<h4 class="panel-title margin-bottom-10 margin-top-10">
									<a data-toggle="collapse" class="collapsed" data-parent="#accordion_single_collapse" href="#ExtCn"> <spring:message code="" text="Existing Connection Details on plot including Cutoff Connection (if any)" />
									</a>
								</h4>

							</div>
							<div id="ExtCn" class="panel-collapse collapse">
								<div class="panel-body">
									<table class="table table-bordered table-fixed" id="tbl_meter" style="table-layout: solid #848484 !important">
										<thead>
											<tr>
												<th colspan="3" class="text-center">Metered Connection</th>
											</tr>
											<tr>
												<th class="text-center" width="5%">Sr No</th>
												<th class="text-center" width="5%">CCN Number (Ex. LX@9090001)</th>
												<th class="text-center" width="2%"><a data-placement="top" title="Add" class="btn btn-blue-2 btn-sm" data-original-title="<spring:message code="water.add"/>" id="addMeter" onclick="addTableRow1('tbl_meter',false)"><i class="fa fa-plus"></i></a></th>
											</tr>
										</thead>
										<tbody>
											<c:choose>
												<c:when test="${empty command.meteredConnDetails}">
													<tr id="meter0" class="appendableClass">
														<td><form:input class="form-control" value="1" type="text" id="meterSrNo0" path="" readonly="true" /></td>
														<td><form:input path="meteredConnDetails[0].ccnNo" class="form-control text-center" type="text" id="ccnNo0" /></td>
														<td class="text-center" style="white-space: nowrap"><a data-placement="top" title="Delete" class="btn btn-danger btn-sm" data-original-title="<spring:message code="water.delete"/>" id=deleteConnection onclick="deleteEntry('tbl_meter',$(this),'sequence0')"><i class="fa fa-trash"></i></a></td>
													</tr>

												</c:when>
												<c:otherwise>
													<c:forEach var="link" varStatus="status" items="${command.meteredConnDetails}">
														<tr id="meter${status.count-1}" class="appendableClass">
															<td><form:input class="form-control" value="${status.count}" type="text" id="meterSrNo${status.count-1}" path="" readonly="true" /></td>
															<td><form:input path="meteredConnDetails[${status.count-1}].ccnNo" class="form-control text-center" type="text" id="ccnNo${status.count-1}" /></td>
															<td class="text-center" style="white-space: nowrap"><a data-placement="top" title="Delete" class="btn btn-danger btn-sm" data-original-title="<spring:message code="water.delete"/>" id=deleteConnection onclick="deleteEntry('tbl_meter',$(this),'sequence${status.count-1}')"><i class="fa fa-trash"></i></a></td>
														</tr>
													</c:forEach>

												</c:otherwise>
											</c:choose>
										</tbody>
									</table>


									<table class="table table-bordered table-fixed margin-bottom-10 margin-top-10" id="tbl_unmeter" style="table-layout: solid #848484 !important">
										<thead>
											<tr>
												<th colspan="4" class="text-center">Unmetered Connection</th>

											</tr>
											<tr>
												<th class="text-center" width="5%">Sr No</th>
												<th class="text-center" width="5%">Connection Size (mm)</th>
												<th class="text-center" width="5%">Numbers (Nos)</th>
												<th class="text-center" width="2%"><a data-placement="top" title="Add" class="btn btn-blue-2 btn-sm" data-original-title="<spring:message code="water.add"/>" id="addUnmeter" onclick="addTableRow1('tbl_unmeter',false)"><i class="fa fa-plus"></i></a></th>
											</tr>
										</thead>
										<tbody>
											<c:choose>
												<c:when test="${empty command.unMeteredConnDetails}">
													<tr id="unmeter0" class="appendableClass">
														<td><form:input class="form-control" value="1" type="text" id="unmeterSrNo0" path="" readonly="true" /></td>
														<td><form:input path="unMeteredConnDetails[0].conSize" class="form-control" id="conSize0" /></td>
														<td><form:input path="unMeteredConnDetails[0].noOfConn" class="form-control text-center" type="text" id="noOfConn0" /></td>
														<td class="text-center" style="white-space: nowrap"><a data-placement="top" title="Delete" class="btn btn-danger btn-sm" data-original-title="<spring:message code="water.delete"/>" id=deleteConnection onclick="deleteEntry('tbl_unmeter',$(this),'sequence0')"><i class="fa fa-trash"></i></a></td>
													</tr>
												</c:when>
												<c:otherwise>
													<c:forEach var="link" varStatus="status" items="${command.unMeteredConnDetails}">
														<tr id="unmeter${status.count-1}" class="appendableClass">
															<td><form:input class="form-control" value="${status.count}" type="text" id="unmeterSrNo${status.count-1}" path="" readonly="true" /></td>
															<td><form:input path="unMeteredConnDetails[${status.count-1}].conSize" class="form-control" id="conSize${status.count-1}" /></td>
															<td><form:input path="unMeteredConnDetails[${status.count-1}].noOfConn" class="form-control text-center" type="text" id="noOfConn${status.count-1}" /></td>
															<td class="text-center" style="white-space: nowrap"><a data-placement="top" title="Delete" class="btn btn-danger btn-sm" data-original-title="<spring:message code="water.delete"/>" id=deleteConnection onclick="deleteEntry('tbl_unmeter',$(this),'sequence${status.count-1}')"><i class="fa fa-trash"></i></a></td>
														</tr>
													</c:forEach>

												</c:otherwise>
											</c:choose>
										</tbody>
									</table>
								</div>
							</div>

						</div>
					</div>
					<c:if test="${empty command.checkList}">
						<div class="text-center">
							<button type="button" class="btn btn-blue-2" onclick="showConfirmBoxToProceed(this)" id="proceeddiv">
								<spring:message code="" text="Proceed for document Upload" />
							</button>

							<button onclick="window.print();" class="btn btn-primary hidden-print">
								<i class="fa fa-print"></i>
								<spring:message code="" text="Print" />
							</button>
						</div>

					</c:if>




					<c:if test="${not empty command.checkList}">

						<div class="padding-top-10 text-center">
							<button type="button" class="btn btn-info">
								<a href="jasperReport/images/disclamer.pdf" target="_blank">Download Self Declaration Form</a>
							</button>
						</div>

						<div class="panel panel-default">
							<div class="panel-heading">
								<h4 id="applicantDetails" class="panel-title">
									<a data-toggle="collapse" class="" data-parent="#accordion_single_collapse" href="#waterformappdetails"><spring:message code="water.documentattchmnt" /><small class="text-blue-2"><spring:message code="uploadLimitMsg" /></small></a>
								</h4>
							</div>


							<div id="waterformappdetails" class="panel-collapse collapse">
								<div class="panel-body">

									<div class="overflow margin-top-10 margin-bottom-10">
										<div class="table-responsive">
											<table class="table table-hover table-bordered table-striped">
												<tbody>
													<tr>
														<th><spring:message code="water.serialNo" text="Sr No" /></th>
														<th><spring:message code="water.docName" text="Document Name" /></th>
														<th><spring:message code="water.status" text="Status" /></th>
														<th width="500"><spring:message code="water.uploadText" text="Upload" /></th>
													</tr>

													<c:forEach items="${command.checkList}" var="lookUp" varStatus="lk">

														<tr>
															<td>${lookUp.documentSerialNo}</td>
															<c:choose>
																<c:when test="${userSession.getCurrent().getLanguageId() eq 1}">
																	<td>${lookUp.doc_DESC_ENGL}</td>
																</c:when>
																<c:otherwise>
																	<td>${lookUp.doc_DESC_Mar}</td>
																</c:otherwise>
															</c:choose>
															<c:if test="${lookUp.checkkMANDATORY eq 'Y'}">
																<td><spring:message code="water.doc.mand" /></td>
															</c:if>
															<c:if test="${lookUp.checkkMANDATORY eq 'N'}">
																<td><spring:message code="water.doc.opt" /></td>
															</c:if>
															<td>
																<div id="docs_${lk}" class="">
																	<apptags:formField fieldType="7" labelCode="" hasId="true" fieldPath="checkList[${lk.index}]" isMandatory="false" showFileNameHTMLId="true" fileSize="BND_COMMOM_MAX_SIZE" maxFileCount="CHECK_LIST_MAX_COUNT" validnFunction="CHECK_LIST_VALIDATION_EXTENSION_AQUA" currentCount="${lk.index}" />
																	<label class=" col-sm-8 text-bold text-small" for=""> <spring:message code="upload.note" text="(Scan all required documents and upload in single file . Max Size Upto 20 MB)" />
																	</label>

																</div>
															</td>
														</tr>
													</c:forEach>
												</tbody>
											</table>
										</div>
									</div>

								</div>
							</div>

						</div>
						
						<div class="form-group">
						<label for="" class="col-sm-4 control-label">I hereby confirm that all the information & documents provided by me is true and correct. I also confirm that I have uploaded the latest approved amendment plan as well as last updated CC. I agree & understand that if any information is found to be incorrect, my application will stand rejected.</label>
						<div class="col-sm-1">
							<form:checkbox path="undertaking" id="undertaking"  cssClass="pull-right margin-top-10" />
						</div>
					</div>

						<div class="text-center">
							<button type="button" class="btn btn-blue-2" onclick="saveOrUpdate(this)" id="submitdiv">
								<spring:message code="water.btn.submit" />
							</button>
							<input type="button" class="btn btn-danger" onclick="window.location.href='AdminHome.html'" value="<spring:message code="water.btn.cancel"/>" />
						</div>
					</c:if>
				</form:form>
			</div>
		</div>
	</div>
</div>