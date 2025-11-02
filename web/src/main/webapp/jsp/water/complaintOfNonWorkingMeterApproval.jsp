<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/file-upload.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/water/ComplaintOfNonWorkingMeter.js"></script>

<div id="validationDiv">
	<!-- Start Content here -->
	<apptags:breadcrumb></apptags:breadcrumb>
	<div class="content">
		<div class="widget">
			<div class="widget-header">
				<h2>Complaint Of Non Working Water Meter Service</h2>
				<apptags:helpDoc url="ComplaintOfNonWorkingMeterService.html"></apptags:helpDoc>
			</div>
			<div class="widget-content padding">
				<div class="mand-label clearfix">
					<span><spring:message code="water.fieldwith" /> <i class="text-red-1">*</i> <spring:message code="water.ismandtry" /> </span>
				</div>
				<form:form action="ComplaintOfNonWorkingMeterService.html" class="form-horizontal form" name="complaintOfNonWorkingMeterService" id="complaintOfNonWorkingMeterService">
					<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv" style="display: none;"></div>
					<jsp:include page="/jsp/tiles/validationerror.jsp" />
					<input type="hidden" id="slumOrNonSlum" value="${command.requestRTSDto.rtsDto.slumOrNonSlum}" />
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
										<apptags:lookupField items="${command.getLevelData(baseLookupCode)}" path="requestRTSDto.rtsDto.applicantTitle" cssClass="form-control" hasChildLookup="false" hasId="true" showAll="false" disabled="true" selectOptionLabelCode="applicantinfo.label.select" isMandatory="true" />
										<label class="col-sm-2 control-label required-control" for="firstName"><spring:message code="applicantinfo.label.firstname" /></label>
										<div class="col-sm-4">
											<form:input name="" type="text" class="form-control hasNameClass hasNoSpace" readonly="true" path="requestRTSDto.rtsDto.applicantFirstName" id="firstName" maxlength="50" data-rule-required="true"></form:input>
										</div>
									</div>
									<div class="form-group">
										<label class="col-sm-2 control-label" for="middleName"><spring:message code="applicantinfo.label.middlename" /></label>
										<div class="col-sm-4">
											<form:input name="" type="text" class="form-control hasNameClass hasNoSpace" readonly="true" path="requestRTSDto.rtsDto.applicantMiddleName" id="middleName" maxlength="50"></form:input>
										</div>
										<label class="col-sm-2 control-label required-control " for="lastName"><spring:message code="applicantinfo.label.lastname" /></label>
										<div class="col-sm-4">
											<form:input name="" type="text" class="form-control hasNameClass hasNoSpace" readonly="true" path="requestRTSDto.rtsDto.applicantLastName" id="lastName" data-rule-required="true" maxlength="50"></form:input>
										</div>
									</div>
									<div class="form-group">
										<label class="col-sm-2 control-label required-control" for="middleName"><spring:message code="" text="Application Type" /></label>
										<c:set var="baseLookupCode" value="ATY" />
										<apptags:lookupField items="${command.getLevelData(baseLookupCode)}" path="requestRTSDto.rtsDto.applicationType" cssClass="form-control" hasChildLookup="false" hasId="true" showAll="false" selectOptionLabelCode="applicantinfo.label.select" isMandatory="true" disabled="true" />

									</div>

									<div class="form-group">
										<label class="col-sm-2 control-label required-control"><spring:message code="applicantinfo.label.mobile" /></label>
										<div class="col-sm-4">
											<form:input name="" type="text" class="form-control hasMobileNo" readonly="true" maxlength="10" path="requestRTSDto.rtsDto.mobileNo" id="mobileNo" data-rule-required="true"></form:input>
										</div>

										<label class="col-sm-2 control-label required-control"><spring:message code="applicantinfo.label.email" /></label>
										<div class="col-sm-4">
											<form:input name="" type="text" class="form-control hasemailclass" readonly="true" path="requestRTSDto.rtsDto.emailId" id="emailId" data-rule-required="true"></form:input>
										</div>
									</div>

									<div class="form-group">
										<label class="col-sm-2 control-label required-control"><spring:message code="" text="CCN" /></label>
										<div class="col-sm-4">
											<form:input name="" type="text" class="form-control" data-rule-required="true" path="requestRTSDto.rtsDto.csCcn" id="csCcn" maxlength="10" onchange="getCcnDetails(this)" readonly="true"></form:input>
										</div>

										<label class="col-sm-2 control-label"><spring:message code="prop.number" /></label>
										<div class="col-sm-4">
											<form:input name="" type="text" class="form-control" data-rule-required="true" path="requestRTSDto.csmrInfo.pmPropNo" id="propertyNumber" maxlength="15" onchange="validateSacNo()" readonly="true"></form:input>
										</div>
									</div>
									
									<div class="form-group">
										<label class="col-sm-2 control-label"><spring:message code="" text="Binder" /></label>
										<div class="col-sm-4">
											<form:input name="" type="text" class="form-control" path="requestRTSDto.csmrInfo.csCodDwzId2" id="binder" disabled="true"></form:input>
										</div>

										<label class="col-sm-2 control-label"><spring:message code="" text="Folio"/></label>
										<div class="col-sm-4">
											<form:input name="" type="text" class="form-control" path="requestRTSDto.csmrInfo.csCodDwzId3" id="folio" disabled="true"></form:input>
										</div>
									</div>

									<h4>Site Address Details</h4>
									<div class="form-group">

										<label for="" class="col-sm-2 control-label">Building Name<span class="mand">*</span></label>
										<div class="col-sm-4">
											<form:input name="" id="buildIngName" class="form-control" type="text" maxlength="50" value="" path="requestRTSDto.csmrInfo.address.csAddressLine1" disabled="true" />
										</div>
										<label for="" class="col-sm-2 control-label">Plot Number<span class="mand">*</span></label>
										<div class="col-sm-4">
											<form:input name="" class="form-control" id="plotNo" maxlength="50" type="text" value="" path="requestRTSDto.csmrInfo.address.csAddressLine2" disabled="true" />
										</div>
									</div>
									<div class="form-group">

										<label for="" class="col-sm-2 control-label">Street Name<span class="mand">*</span></label>
										<div class="col-sm-4">
											<form:input name="" class="form-control" id="streetName" maxlength="50" type="text" value="" path="requestRTSDto.csmrInfo.address.csAddressLine3" disabled="true" />
										</div>

										<label for="" class="col-sm-2 control-label">Area</label>
										<div class="col-sm-4">
											<form:input name="" class="form-control" id="areaName" maxlength="50" type="text" value="" path="requestRTSDto.csmrInfo.address.csAddressLine4" disabled="true" />
										</div>
									</div>
									<div class="form-group">

										<label for="" class="col-sm-2 control-label">Pin Code<span class="mand">*</span></label>
										<div class="col-sm-4">
											<form:input name="" class="form-control hasNumber" id="pinCode" maxlength="6" type="text" value="" path="requestRTSDto.csmrInfo.address.csPinCode" disabled="true" />
										</div>
									</div>


									<h4>Billing Address Details</h4>

									<div class="form-group">

										<label for="" class="col-sm-2 control-label">Building Name<span class="mand">*</span></label>
										<div class="col-sm-4">
											<form:input name="" class="form-control" id="bmBuildIngName" maxlength="50" type="text" value="" path="requestRTSDto.csmrInfo.address.csPostalAddressLine1" disabled="true" />
										</div>
										<label for="" class="col-sm-2 control-label">Plot Number<span class="mand">*</span></label>
										<div class="col-sm-4">
											<form:input name="" class="form-control" id="bmPlotNo" maxlength="50" type="text" value="" path="requestRTSDto.csmrInfo.address.csPostalAddressLine2" disabled="true" />
										</div>

									</div>
									<div class="form-group">

										<label for="" class="col-sm-2 control-label">Street Name<span class="mand">*</span></label>
										<div class="col-sm-4">
											<form:input name="" class="form-control" id="bmStreetName" maxlength="50" type="text" value="" path="requestRTSDto.csmrInfo.address.csPostalAddressLine3" disabled="true" />
										</div>
										<label for="" class="col-sm-2 control-label">Area</label>
										<div class="col-sm-4">
											<form:input name="" class="form-control" id="bmAreaName" maxlength="50" type="text" value="" path="requestRTSDto.csmrInfo.address.csPostalAddressLine4" disabled="true" />
										</div>

									</div>
									<div class="form-group">

										<label for="" class="col-sm-2 control-label">Pin Code<span class="mand">*</span></label>
										<div class="col-sm-4">
											<form:input name="" class="form-control hasNumber" id="bmPinCode" maxlength="6" type="text" value="" path="requestRTSDto.csmrInfo.address.csPostalPinCode" disabled="true" />
										</div>
									</div>
									<h4>Bill Details</h4>
									<div id="billDiv">
										<div class="form-group">
											<label class="col-sm-2 control-label required-control"><spring:message code="" text="Cycle" /></label>
											<div class="col-sm-4">
												<form:input name="" type="text" class="form-control" data-rule-required="true" path="requestRTSDto.rtsDto.cycle" id="cycle" readonly="true"></form:input>
											</div>

											<label class="col-sm-2 control-label required-control"><spring:message code="" text="Finacial Year" /></label>
											<div class="col-sm-4">
												<form:input name="" type="text" class="form-control" data-rule-required="true" path="requestRTSDto.rtsDto.fyear" id="fyId" readonly="true"></form:input>
											</div>
										</div>

										<div class="form-group">
											<label class="col-sm-2 control-label required-control"><spring:message code="" text="Bill From Date" /></label>
											<div class="col-sm-4">
												<form:input name="" type="text" class="form-control datepicker" data-rule-required="true" path="requestRTSDto.rtsDto.fromDate" id="fromDate" maxlength="10" readonly="true"></form:input>
											</div>

											<label class="col-sm-2 control-label required-control"><spring:message code="" text="Bill To Date" /></label>
											<div class="col-sm-4">
												<form:input name="" type="text" class="form-control datepicker" data-rule-required="true" path="requestRTSDto.rtsDto.toDate" id="toDate" maxlength="10" readonly="true"></form:input>
											</div>
										</div>

										<div class="form-group">
											<label class="col-sm-2 control-label required-control"><spring:message code="" text="Current Meter Status" /></label>
											<div class="col-sm-4">
												<form:input name="" type="text" class="form-control datepicker" data-rule-required="true" path="requestRTSDto.status" readonly="true"></form:input>
											</div>


										</div>


										<div class="form-group">
											<label for="" class="col-sm-2 control-label required-control">Remark</label>
											<div class="col-sm-4">
												<form:input name="" type="text" class="form-control " data-rule-required="true" path="requestRTSDto.rtsDto.uwcComment" id="remark" readonly="true"></form:input>
											</div>
										</div>

									</div>
								</div>
								<c:if test="${not empty command.attachmentList}">
									<div class="panel panel-default">
										<div class="panel-heading">
											<h4 class="panel-title">
												<a data-toggle="collapse" class="collapsed" data-parent="#accordion_single_collapse" href="#checkListDocs"><spring:message code="checklistVerification.tableCaption" /> </a>
											</h4>
										</div>
										<div id="checkListDocs" class="panel-collapse collapse">
											<div class="panel-body">
												<div class="table-responsive">
													<table class="table table-hover table-bordered table-striped">
														<tr>
															<th><spring:message code="checklistVerification.srNo" /></th>
															<th><spring:message code="checklistVerification.document" /></th>
															<th><spring:message code="checklistVerification.fileName" /></th>
															<%-- <th><spring:message code="checklist.remark" text="Remark"/></th>  --%>
														</tr>

														<c:forEach var="singleDoc" items="${command.documentsList}" varStatus="count">

															<c:if test="${count.index eq 0}">
																<input type="hidden" value=" ${fn:length(command.documentsList)}" id="attSize">
															</c:if>
															<tr>
																<td>${count.count}</td>
																<td>${singleDoc.lookUpDesc}</td>
																<td class="row1"><c:set var="links" value="${fn:split(singleDoc.defaultVal,',')}" /> <c:forEach items="${singleDoc.defaultVal}" var="download" varStatus="status">
																		<apptags:filedownload filename="${singleDoc.lookUpCode}" dmsDocId="${singleDoc.lookUpType}" filePath="${download}" actionUrl="ChangeOwnershipService.html?Download"></apptags:filedownload>
																	</c:forEach></td>
																<%--  <td><form:textarea id="rej${count.index}" maxlength="100" path="attachmentList[${count.index}].clmRemark"  value="${singleDoc.extraStringField1}" cssClass="form-control" /> 
									<c:set var="loopCount" value="${count.index}" />
						   </td> 	 --%>
															</tr>
														</c:forEach>
													</table>
												</div>
											</div>
										</div>
									</div>
								</c:if>


								<div class="form-group">
									<label class="col-sm-2 control-label required-control"><spring:message code="" text="Decision" /></label>
									<div class="col-sm-4">

										<form:select class="form-control" path="requestRTSDto.rtsDto.finalRemark" id="fdecision" disabled="false" onchange="showDecision()">
											<form:option value="0" selected="true">---Select ---</form:option>

											<form:option value="Replace Meter">Replace Meter</form:option>
											<form:option value="Testing of Private Meter">Testing of Private Meter</form:option>
											<form:option value="Testing of Municipal /AMR Meter">Testing of Municipal /AMR Meter</form:option>

										</form:select>
									</div>


								</div>

								<div class="form-group mmo">
									<label for="" class="col-sm-2 control-label required-control">upload MMO</label>
									<div class="col-sm-4">
										<apptags:formField fieldType="7" labelCode="" hasId="true" fieldPath="checkList[0]" isMandatory="false" showFileNameHTMLId="true" fileSize="CHECK_COMMOM_MAX_SIZE" maxFileCount="CHECK_LIST_MAX_COUNT" validnFunction="CHECK_LIST_VALIDATION_EXTENSION_AQUA" currentCount="1" />
										<label class=" col-sm-8 text-bold text-small" for=""> </label>
									</div>
								</div>

								<c:if test="${command.saveMode eq 'Y' }">
								<div class="challan">
									<h4>Challan Charges</h4>
									<div class="form-group">
										<div class="col-sm-2">

											<form:select class="form-control" path="requestRTSDto.connRestorationDTO.tax1Id" id="chargesSectionLbl1" >
												<form:option value="0" selected="true">---Select Charges---</form:option>
												<c:forEach var="tax" items="${command.taxList}">
													<form:option value="${tax.taxId}">${tax.taxDesc}</form:option>
												</c:forEach>
											</form:select>
										</div>
										<div class="col-sm-4">
											<form:input class="form-control amountClass" path="requestRTSDto.connRestorationDTO.tax1Amnt"  id="tax1Amnt" />
										</div>

									</div>
									<div class="form-group">
										<div class="col-sm-2">

											<form:select class="form-control" path="requestRTSDto.connRestorationDTO.tax2Id" id="chargesSectionLbl2" >
												<form:option value="0" selected="true">---Select Charges---</form:option>
												<c:forEach var="tax" items="${command.taxList}">
													<form:option value="${tax.taxId}">${tax.taxDesc}</form:option>
												</c:forEach>
											</form:select>
										</div>
										<div class="col-sm-4">
											<form:input class="form-control amountClass" path="requestRTSDto.connRestorationDTO.tax2Amnt"  id="tax2Amnt" />
										</div>

									</div>
									<div class="form-group">
										<div class="col-sm-2">

											<form:select class="form-control" path="requestRTSDto.connRestorationDTO.tax3Id" id="chargesSectionLbl3" >
												<form:option value="0" selected="true">---Select Charges---</form:option>
												<c:forEach var="tax" items="${command.taxList}">
													<form:option value="${tax.taxId}">${tax.taxDesc}</form:option>
												</c:forEach>
											</form:select>
										</div>
										<div class="col-sm-4">
											<form:input class="form-control amountClass" path="requestRTSDto.connRestorationDTO.tax3Amnt"  id="tax3Amnt" />
										</div>

									</div>
									<div class="form-group">
										<div class="col-sm-2">

											<form:select class="form-control" path="requestRTSDto.connRestorationDTO.tax4Id" id="chargesSectionLbl4" >
												<form:option value="0" selected="true">---Select Charges---</form:option>
												<c:forEach var="tax" items="${command.taxList}">
													<form:option value="${tax.taxId}">${tax.taxDesc}</form:option>
												</c:forEach>
											</form:select>
										</div>
										<div class="col-sm-4">
											<form:input class="form-control amountClass" path="requestRTSDto.connRestorationDTO.tax4Amnt"  id="tax4Amnt" />
										</div>

									</div>
									<div class="form-group">
										<div class="col-sm-2">
											<form:select class="form-control" path="requestRTSDto.connRestorationDTO.tax5Id" id="chargesSectionLbl5" >
												<form:option value="0" selected="true">---Select Charges---</form:option>
												<c:forEach var="tax" items="${command.taxList}">
													<form:option value="${tax.taxId}">${tax.taxDesc}</form:option>
												</c:forEach>
											</form:select>
										</div>
										<div class="col-sm-4">
											<form:input class="form-control amountClass" path="requestRTSDto.connRestorationDTO.tax5Amnt"  id="tax5Amnt" />
										</div>
									</div>
									<div class="form-group">
										<div class="col-sm-2">
											<form:select class="form-control" path="requestRTSDto.connRestorationDTO.tax6Id" id="chargesSectionLbl6" >
												<form:option value="0" selected="true">---Select Charges---</form:option>
												<c:forEach var="tax" items="${command.taxList}">
													<form:option value="${tax.taxId}">${tax.taxDesc}</form:option>
												</c:forEach>
											</form:select>
										</div>
										<div class="col-sm-4">
											<form:input class="form-control amountClass" path="requestRTSDto.connRestorationDTO.tax6Amnt"  id="tax6Amnt" />
										</div>
									</div>
									</div>
								</c:if>

								<div class="table-responsive">
									<table class="table table-bordered text-center" id="notice_Details">
										<thead>
											<tr>
												<th class="center"><spring:message code="" text="Notice" /></th>
												<th class="center"><spring:message code="" text="View" /></th>
											</tr>
										</thead>
										<tbody>
											<tr>
												
													<td align="center" class="notice"><spring:message code="" text="Notice" /></td>
													<td align="center" class="notice"><a data-toggle="tooltip" data-placement="top" title="" class="btn btn-success btn-sm" data-original-title="View" id=view onclick="viewNotice();"><i class="fa fa-print"></i></a></td>

												
											</tr>
										</tbody>
									</table>
								</div>
							</div>
						</div>
						<apptags:CheckerActionForNewWater hideRejection="true" hideSendback="true" hideUpload="true"></apptags:CheckerActionForNewWater>

						<div id="buttDiv">

							<div class="text-center">

								<button type="button" class="btn btn-blue-2" onclick="proceed(this)" id="submitdiv">
									<spring:message code="water.btn.submit" />
								</button>
								<input type="button" class="btn btn-danger" onclick="window.location.href='AdminHome.html'" value="<spring:message code="water.btn.cancel"/>" />
								<button onclick="window.print();" class="btn btn-primary hidden-print">
									<i class="fa fa-print"></i>
									<spring:message code="" text="Print" />
								</button>
							</div>
						</div>
				</form:form>
			</div>
		</div>
	</div>
</div>