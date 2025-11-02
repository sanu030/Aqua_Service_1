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
<script type="text/javascript" src="js/workflow/chekerAction.js"></script>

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
										<label class="col-sm-2 control-label required-control" for="middleName"><spring:message code="applicantinfo.label.applicationType" text="Application Type" /></label>
										<c:set var="baseLookupCode" value="ATY" />
										<apptags:lookupField items="${command.getLevelData(baseLookupCode)}" path="requestRTSDto.rtsDto.applicationType" cssClass="form-control" hasChildLookup="false" hasId="true" showAll="false" disabled="true" selectOptionLabelCode="applicantinfo.label.select" isMandatory="true" />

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
										<label class="col-sm-2 control-label required-control"><spring:message code="water.ccn" text="CCN" /></label>
										<div class="col-sm-4">
											<form:input name="" type="text" class="form-control" data-rule-required="true" path="requestRTSDto.rtsDto.csCcn" id="csCcn" maxlength="10" onchange="getCcnDetails(this)" readonly="true"></form:input>
										</div>

										<label class="col-sm-2 control-label"><spring:message code="prop.number" /></label>
										<div class="col-sm-4">
											<form:input name="" type="text" class="form-control" path="requestRTSDto.csmrInfo.pmPropNo" id="propertyNumber" maxlength="15" readonly="true"></form:input>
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
																		<apptags:filedownload filename="${singleDoc.lookUpCode}" dmsDocId="${singleDoc.lookUpType}" filePath="${download}" actionUrl="ChangeInUse.html?Download"></apptags:filedownload>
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
								<div class="form-group margin-top-20" id="remarkId">
									<c:forEach var="remarks" items="${command.remarkList}" varStatus="status">
										<div class="form-group">
											<label for="" class="col-sm-2 control-label "><spring:message code="" text="${command.desgnNameList[status.index]} Remark" /></label>
											<div class="col-sm-10">
												<input type="text" value="${command.remarkList[status.index]}" class="form-control margin-bottom-5" readonly="readonly" />
											</div>
										</div>
									</c:forEach>
								</div>
								<c:if test="${userSession.employee.designation.dsgshortname eq 'MS'}">
								<div class="form-group">
									<div class="uploadClass">
										<label for="" class="col-sm-2 control-label required-control">upload Site Inspection Report</label>
										<div class="col-sm-4">
											<apptags:formField fieldType="7" labelCode="" hasId="true" fieldPath="checkList[0]" isMandatory="false" showFileNameHTMLId="true" fileSize="CHECK_COMMOM_MAX_SIZE" maxFileCount="CHECK_LIST_MAX_COUNT" validnFunction="CHECK_LIST_VALIDATION_EXTENSION_AQUA" currentCount="1" />
											<label class=" col-sm-8 text-bold text-small" for=""> </label>

										</div>
									</div>
								</div>
								<div class="form-group">
									<div class="uploadClass">
										<label for="" class="col-sm-2 control-label required-control">Scrutiny Report</label>
										<div class="col-sm-4">
											<apptags:formField fieldType="7" labelCode="" hasId="true" fieldPath="checkList[1]" isMandatory="false" showFileNameHTMLId="true" fileSize="CHECK_COMMOM_MAX_SIZE" maxFileCount="CHECK_LIST_MAX_COUNT" validnFunction="CHECK_LIST_VALIDATION_EXTENSION_AQUA" currentCount="2" />
											<label class=" col-sm-8 text-bold text-small" for=""> </label>

										</div>
									</div>
								</div>
							</c:if>


							</div>



							<div id="buttDiv">
								<apptags:CheckerActionForNewWater hideSendback="true" hideRejection="true" hideUpload="true" ></apptags:CheckerActionForNewWater>

								<div class="text-center">
									<button type="button" class="btn btn-blue-2" onclick="proceed(this)" id="submitdiv">
										<spring:message code="water.btn.submit" />
									</button>
									<input type="button" class="btn btn-danger" onclick="window.location.href='AdminHome.html'" value="<spring:message code="water.btn.cancel"/>" />
									<button onclick="window.print();" class="btn btn-primary hidden-print">
										<i class="fa fa-print"></i>
										<spring:message code="water.plumberLicense.print" text="Print" />
									</button>
								</div>
							</div>
				</form:form>
			</div>
		</div>
	</div>
</div>