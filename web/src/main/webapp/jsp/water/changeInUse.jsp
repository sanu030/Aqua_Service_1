<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/file-upload.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/water/changeInUse.js"></script>

<div id="validationDiv">
	<!-- Start Content here -->
	<apptags:breadcrumb></apptags:breadcrumb>
	<div class="content">
		<div class="widget">
			<div class="widget-header">
				<h2><spring:message code="water.changeUse.heading" text="Change In Use"/></h2>
				<apptags:helpDoc url="ChangeInUse.html"></apptags:helpDoc>
			</div>
			<div class="widget-content padding">
				<div class="mand-label clearfix">
					<span><spring:message code="water.fieldwith" /> <i class="text-red-1">*</i> <spring:message code="water.ismandtry" /> </span>
				</div>
				<form:form action="ChangeInUse.html" class="form-horizontal form" name="changeInUse" id="changeInUse">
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
										<apptags:lookupField items="${command.getLevelData(baseLookupCode)}" path="requestRTSDto.rtsDto.applicantTitle" cssClass="form-control" hasChildLookup="false" hasId="true" showAll="false" disabled="${disabled}" selectOptionLabelCode="applicantinfo.label.select" isMandatory="true" />
										<label class="col-sm-2 control-label required-control" for="firstName"><spring:message code="applicantinfo.label.firstname" /></label>
										<div class="col-sm-4">
											<form:input name="" type="text" class="form-control hasNameClass hasNoSpace" readonly="${disabled}" path="requestRTSDto.rtsDto.applicantFirstName" id="firstName" maxlength="50" data-rule-required="true"></form:input>
										</div>
									</div>
									<div class="form-group">
										<label class="col-sm-2 control-label" for="middleName"><spring:message code="applicantinfo.label.middlename" /></label>
										<div class="col-sm-4">
											<form:input name="" type="text" class="form-control hasNameClass hasNoSpace" readonly="${disabled}" path="requestRTSDto.rtsDto.applicantMiddleName" id="middleName" maxlength="50"></form:input>
										</div>
										<label class="col-sm-2 control-label required-control " for="lastName"><spring:message code="applicantinfo.label.lastname" /></label>
										<div class="col-sm-4">
											<form:input name="" type="text" class="form-control hasNameClass hasNoSpace" readonly="${disabled}" path="requestRTSDto.rtsDto.applicantLastName" id="lastName" data-rule-required="true" maxlength="50"></form:input>
										</div>
									</div>
										<div class="form-group">
										<label class="col-sm-2 control-label required-control" for="middleName"><spring:message code="applicantinfo.label.applicationType" text="Application Type" /></label>
										<c:set var="baseLookupCode" value="ATY" />
										<apptags:lookupField items="${command.getLevelData(baseLookupCode)}" path="requestRTSDto.rtsDto.applicationType" cssClass="form-control" hasChildLookup="false" hasId="true" showAll="false" selectOptionLabelCode="applicantinfo.label.select" isMandatory="true" />
									
									</div>

									<div class="form-group">
										<label class="col-sm-2 control-label required-control"><spring:message code="applicantinfo.label.mobile" /></label>
										<div class="col-sm-4">
											<form:input name="" type="text" class="form-control hasMobileNo" readonly="${disabled}" maxlength="10" path="requestRTSDto.rtsDto.mobileNo" id="mobileNo" data-rule-required="true"></form:input>
										</div>

										<label class="col-sm-2 control-label required-control"><spring:message code="applicantinfo.label.email" /></label>
										<div class="col-sm-4">
											<form:input name="" type="text" class="form-control hasemailclass" readonly="${disabled}" path="requestRTSDto.rtsDto.emailId" id="emailId" data-rule-required="true"></form:input>
										</div>
									</div>

									<div class="form-group">
										<label class="col-sm-2 control-label required-control"><spring:message code="water.ccn" text="CCN" /></label>
										<div class="col-sm-4">
											<form:input name="" type="text" class="form-control" data-rule-required="true" path="requestRTSDto.rtsDto.csCcn" id="csCcn" maxlength="10" onchange="getCcnDetails(this)"></form:input>
										</div>

										<label class="col-sm-2 control-label"><spring:message code="prop.number" /></label>
										<div class="col-sm-4">
											<form:input name="" type="text" class="form-control" data-rule-required="true" path="requestRTSDto.csmrInfo.pmPropNo" id="propertyNumber" maxlength="15" onchange="validateSacNo()" disabled="true"></form:input>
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

									<h4><spring:message code="water.siteAddressDetails" text="Site Address Details"/></h4>
									<div class="form-group">

										<label for="" class="col-sm-2 control-label"><spring:message code="water.buildingName" text="Building Name"/><span class="mand">*</span></label>
										<div class="col-sm-4">
											<form:input name="" id="buildIngName" class="form-control" type="text" maxlength="50" value="" path="requestRTSDto.csmrInfo.address.csAddressLine1" disabled="true" />
										</div>
										<label for="" class="col-sm-2 control-label"><spring:message code="applicantinfo.label.plotNo" text="Plot Number"/><span class="mand">*</span></label>
										<div class="col-sm-4">
											<form:input name="" class="form-control" id="plotNo" maxlength="50" type="text" value="" path="requestRTSDto.csmrInfo.address.csAddressLine2" disabled="true" />
										</div>
									</div>
									<div class="form-group">

										<label for="" class="col-sm-2 control-label"><spring:message code="ApplicationAddress.streetName" text="Street Name"/><span class="mand">*</span></label>
										<div class="col-sm-4">
											<form:input name="" class="form-control" id="streetName" maxlength="50" type="text" value="" path="requestRTSDto.csmrInfo.address.csAddressLine3" disabled="true" />
										</div>

										<label for="" class="col-sm-2 control-label"><spring:message code="ApplicationAddress.areaName" text="Area"/></label>
										<div class="col-sm-4">
											<form:input name="" class="form-control" id="areaName" maxlength="50" type="text" value="" path="requestRTSDto.csmrInfo.address.csAddressLine4" disabled="true" />
										</div>
									</div>
									<div class="form-group">

										<label for="" class="col-sm-2 control-label"><spring:message code="ApplicationAddress.pinCode" text="Pincode"/><span class="mand">*</span></label>
										<div class="col-sm-4">
											<form:input name="" class="form-control hasNumber" id="pinCode" maxlength="6" type="text" value="" path="requestRTSDto.csmrInfo.address.csPinCode" disabled="true" />
										</div>
									</div>


									<%-- <h4>Billing Address Details</h4>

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
									</div> --%>
						

								</div>
							</div>
							<div class="form-group">
							<div class="col-sm-1">
									<form:checkbox path="" id="undertaking" cssClass="pull-right margin-top-10" value="" />
								</div>
								<label for="" class="col-sm-11 control-label"><spring:message code="water.changeInUse.Condition" text="I declare that that above mentioned information submitted by me is true and correct to my knowledge and belief. I hereby agree to be liable for legal consequences for any information found incorrect under Indian penal section 1960 code 199 and 200."/></label>
								
							</div>

						</div>
				
					
					 <div class="padding-top-10 text-center hideConfirmBtn" >
						<button type="button" class="btn btn-success" id="confirmToProceedId"
								onclick="getChecklistAndChargesChangeInUse(this);"><spring:message code="water.btn.proceed"/></button>
					</div>
					<form:hidden id="chargesId" path="" value="${command.checkListNCharges}"/>  
				  	<c:if test="${command.checkListNCharges eq 'Y'}"> 
					  <c:if test="${(not empty command.checkList)}">	
						 <div class="panel panel-default">
						<div class="panel-heading"><h4 class="panel-title"><a data-toggle="collapse" class="collapsed" data-parent="#accordion_single_collapse" href="#child-level3"><spring:message code="water.documentattchmnt" /><small class="text-blue-2"><spring:message code="water.uploadfile.validtn" /></small></a></h4></div>
						<!-- <div class="padding-top-10 text-center">
                            <a href="images/Affidavit_Proforma.pdf" target="_blank">Download Affidavit_Proforma Form</a>
                          </div> -->
						
						<div id="child-level3" class="panel-collapse">	
						<div class="panel-body">
						 
 							<fieldset class="fieldRound">
								<div class="overflow">
									<div class="table-responsive">
										<table class="table table-hover table-bordered table-striped">
											<tbody>
												<tr>
													<th><label class="tbold"><spring:message
																code="label.checklist.srno" text="Sr No" /></label></th>
													<th><label class="tbold"><spring:message
																code="label.checklist.docname" text="Document Name" /></label></th>
													<th><label class="tbold"><spring:message
																code="label.checklist.status" text="Status" /></label></th>
													<th><label class="tbold"><spring:message
																code="label.checklist.upload" text="Upload" /></label></th>
												</tr>
                                                <c:forEach items="${command.checkList}" var="lookUp" varStatus="lk">
												 
													<tr>
														<td><label>${lookUp.documentSerialNo}</label></td>
														<c:choose>
															<c:when
																test="${userSession.getCurrent().getLanguageId() eq 1}">
																<td><label>${lookUp.doc_DESC_ENGL}</label></td>
															</c:when>
															<c:otherwise>
																<td><label>${lookUp.doc_DESC_Mar}</label></td>
															</c:otherwise>
														</c:choose>
														<c:set var="isCheckListMandatory" value="N"></c:set>
														<c:choose>
														<c:when
															test="${lookUp.checkkMANDATORY eq 'Y'}">
															<c:set var="isCheckListMandatory" value="Y"></c:set>
																<td><label><spring:message code="label.checklist.status.mandatory" /></label></td>
														</c:when>
														<c:otherwise>
																<td><label><spring:message code="label.checklist.status.optional" /></label></td>
														</c:otherwise>
														</c:choose>
                                                          <td>
															<div id="docs_${lk}" class=""> 
																<apptags:formField fieldType="7" labelCode=""
																	hasId="true" fieldPath="requestRTSDto.rtsDto.fileCheckList[${lk.index+1}]"
																	isMandatory="false" showFileNameHTMLId="true"
																	fileSize="BND_COMMOM_MAX_SIZE"
																	maxFileCount="CHECK_LIST_MAX_COUNT"
																	validnFunction="CHECK_LIST_VALIDATION_EXTENSION"
																	currentCount="${lk.index+1}" checkListMandatoryDoc="${isCheckListMandatory}"
																	folderName="${lk.index+1}"/>
															</div> 
														</td> 
													</tr>
													</c:forEach>
											</tbody>
										</table>
									</div>
								</div>
							</fieldset>
							</div>
							</div>
							</div>
					</c:if>
						<%--  <div class="text-center">
						<button type="button" class="btn btn-blue-2" onclick="saveChangeInUseForm(this)" id="submitdiv">
							<spring:message code="water.btn.submit" />
						</button>
						<input type="button" class="btn btn-danger" onclick="window.location.href='CitizenHome.html'" value="<spring:message code="water.btn.cancel"/>" />
					</div>  --%>
						 
					 <div class="text-center padding-bottom-20" id="divSubmit">
							<button type="button" class="btn btn-success" onclick="saveChangeInUseForm(this)" id="submit"><spring:message code="water.btn.submit"/></button>
						  	<input type="button" class="btn btn-danger" onclick="window.location.href='CitizenHome.html'" value="Cancel" />
						</div> 
				</c:if>
						</div>

					<%-- <div class="text-center">
						<button type="button" class="btn btn-blue-2" onclick="saveOrUpdate(this)" id="submitdiv">
							<spring:message code="water.btn.submit" />
						</button>
						<input type="button" class="btn btn-danger" onclick="window.location.href='AdminHome.html'" value="<spring:message code="water.btn.cancel"/>" />
					</div> --%>

				</form:form>
			</div>
		</div>
	</div>
</div>