<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/file-upload.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/water/unauthorisedWaterConnection.js"></script>
<script type="text/javascript" src="js/workflow/chekerAction.js"></script>

<div id="validationDiv">
	<!-- Start Content here -->
	<apptags:breadcrumb></apptags:breadcrumb>
	<div class="content">
		<div class="widget">
			<div class="widget-header">
				<h2>Unauthorised Water Connection</h2>
				<apptags:helpDoc url="UnauthorisedWaterConnectionSecondApproval.html"></apptags:helpDoc>
			</div>
			<div class="widget-content padding">
				<div class="mand-label clearfix">
					<span><spring:message code="water.fieldwith" /> <i class="text-red-1">*</i> <spring:message code="water.ismandtry" /> </span>
				</div>
				<form:form action="UnauthorisedWaterConnectionSecondApproval.html" class="form-horizontal form" name="unauthorisedWaterConnectionSecondApproval" id="unauthorisedWaterConnectionSecondApproval">
					<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv" style="display: none;"></div>
					<jsp:include page="/jsp/tiles/validationerror.jsp" />
					<input type="hidden" id="slumOrNonSlum" value="${command.requestRTSDto.rtsDto.slumOrNonSlum}" />
					<div id="printDiv">
						<div class="panel-group accordion-toggle" id="accordion_single_collapse">



							<div class="accordion-toggle">
								<h4 class="margin-top-0 margin-bottom-10 panel-title">
									<a data-toggle="collapse" href="#Applicant"><spring:message code="applicantinfo.label.header" /></a>
								</h4>
								<c:set var="desgn" value="${command.userSession.employee.designation.dsgshortname}"></c:set>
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
										<%-- <label class="col-sm-2 control-label required-control"><spring:message code="" text="CCN" /></label>
										<div class="col-sm-4">
											<form:input name="" type="text" class="form-control" data-rule-required="true" path="requestRTSDto.rtsDto.csCcn" id="csCcn" maxlength="10" onchange="getCcnDetails(this)" readonly="true"></form:input>
										</div> --%>
										
										<apptags:input labelCode="Ward" path="requestRTSDto.rtsDto.wardName" isReadonly="true"></apptags:input>

										<label class="col-sm-2 control-label "><spring:message code="prop.number" /></label>
										<div class="col-sm-4">
											<form:input name="" type="text" class="form-control" path="requestRTSDto.rtsDto.sacNo" id="propertyNumber" maxlength="15" readonly="true"></form:input>
										</div>
									</div>
									
									<div class="form-group">

										<label for="" class="col-sm-2 control-label">Citizen Comment<span class="mand">*</span></label>
										<div class="col-sm-4">
											<form:input name="" class="form-control" id="citizenComment" maxlength="100" type="text" value="" path="requestRTSDto.rtsDto.uwcComment" readonly="true" />
										</div>
									
									</div>

								<%-- 	<h4>Site Address Details</h4>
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
									</div> --%>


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

										<label for="" class="col-sm-2 control-laselectRemarkbel">Street Name<span class="mand">*</span></label>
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
									<%-- <h4>Bill Details</h4>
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
									</div> --%>

								</div>
							</div>
							<c:if test="${not empty command.attachmentList}">
								<div class="panel panel-default">
									<div class="panel-heading">
										<h4 class="panel-title">
											<a data-toggle="collapse" class="collapsed"
												data-parent="#accordion_single_collapse"
												href="#checkListDocs"><spring:message
													code="checklistVerification.tableCaption" /> </a>
										</h4>
									</div>
									<div id="checkListDocs" class="panel-collapse collapse">
										<div class="panel-body">
											<div class="table-responsive">
												<table
													class="table table-hover table-bordered table-striped">
													<tr>
														<th><spring:message code="checklistVerification.srNo" /></th>
														<th><spring:message
																code="checklistVerification.document" /></th>
														<th><spring:message
																code="checklistVerification.fileName" /></th>
														<%-- <th><spring:message code="checklist.remark" text="Remark"/></th>  --%>
													</tr>

													<c:forEach var="singleDoc" items="${command.documentsList}"
														varStatus="count">

														<c:if test="${count.index eq 0}">
															<input type="hidden"
																value=" ${fn:length(command.documentsList)}"
																id="attSize">
														</c:if>
														<tr>
															<td>${count.count}</td>
															<td>${singleDoc.lookUpDesc}</td>
															<td class="row1"><c:set var="links"
																	value="${fn:split(singleDoc.defaultVal,',')}" /> <c:forEach
																	items="${singleDoc.defaultVal}" var="download"
																	varStatus="status">
																	<apptags:filedownload
																		filename="${singleDoc.lookUpCode}"
																		dmsDocId="${singleDoc.lookUpType}"
																		filePath="${download}"
																		actionUrl="UnauthorisedWaterConnectionFirstApproval.html?Download"></apptags:filedownload>
																</c:forEach></td>
														</tr>
													</c:forEach>
												</table>
											</div>
										</div>
									</div>
								</div>
							</c:if>
							<h4>Authority Remark</h4>

							 <div class="form-group">
								<label class="col-sm-2 control-label required-control"><spring:message code="" text="Decision" /></label>
								<div class="col-sm-4">
									<c:set var="baseLookupCode" value="UWC" />
									<form:select path="requestRTSDto.rtsDto.remarkId" class="form-control" id="headClerkRemark" onchange="selectRemark();">
										<form:option value="0">
											<spring:message code="" text="select" />
										</form:option>
										<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
											<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
										</c:forEach>
									</form:select>
								</div>
								<%-- <div class="pendingRemarkClass">
									<label class="col-sm-2 control-label required-control"><spring:message code="" text="Reason for pending Remark" /></label>
									<div class="col-sm-4">
										<c:set var="baseLookupCode" value="RFP" />
										<form:select path="requestRTSDto.rtsDto.pendingReasonId" class="form-control" id="rfpRemark" onchange="selectRfpRemark();">
											<form:option value="0">
												<spring:message code="" text="select" />
											</form:option>
											<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
												<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
											</c:forEach>
										</form:select>
									</div>
								</div> --%>
							</div> 
                      <%-- <div class="form-group">
					    <label class="col-sm-2 control-label required-control"><spring:message code="water.meter.cutOffDate" /></label>
					   <div class="col-sm-4">
						<div class="input-group">
							<form:input path="" class="form-control lessthancurrdate" id="cutOffDate" disabled="" />
							<label class="input-group-addon " for="cutOffDate"><i class="fa fa-calendar"></i></label>
						</div>
					    </div>
					    <apptags:input path="" labelCode="water.meter.cutOffReading" cssClass="hasNumber" isMandatory="true" maxlegnth="12" isDisabled="" isReadonly="" />

				         </div> --%>
				        <%--  <div class="cutOffDateClass">
				         
				         <div class="form-group">
				         
				         <label class="col-sm-2 control-label required-control"><spring:message code="water.meter.cutOffDate" /></label>
											<div class="col-sm-4">
												<div class="input-group">
													<form:input path="requestRTSDto.rtsDto.cutOffDate" class="form-control lessthancurrdate" id="cutOffDate"  />
													<label class="input-group-addon " for="cutOffDate"><i class="fa fa-calendar"></i></label>
												</div>
											</div>
									</div>		
						</div>  --%>
                           
                           
                          <%--  <c:if test="${desgn ne 'MS'}">
							<div class="form-group">
								<div class="uploadClass">
									<label for="" class="col-sm-2 control-label">Upload</label>
									<div class="col-sm-4">
										<apptags:formField fieldType="7" labelCode="" hasId="true" fieldPath="checkList[0]" isMandatory="false" showFileNameHTMLId="true" fileSize="CHECK_COMMOM_MAX_SIZE" maxFileCount="CHECK_LIST_MAX_COUNT" validnFunction="CHECK_LIST_VALIDATION_EXTENSION_AQUA" currentCount="1" />
										<label class=" col-sm-8 text-bold text-small" for=""> </label>

									</div>
								</div>
								<div class="finalRemarkClass">
									<label class="col-sm-2 control-label"><spring:message code="" text="Remark" /></label>
									<div class="col-sm-4">
										<form:input name="" type="text" class="form-control" path="requestRTSDto.rtsDto.finalRemark" id="finalRemark"></form:input>
									</div>
								</div>
							</div>
							</c:if> 
							<c:if test="${desgn eq 'MS'}">
							<div class="form-group">
							<div class="finalRemarkClass">
									<label class="col-sm-2 control-label"><spring:message code="" text="Remark" /></label>
									<div class="col-sm-4">
										<form:input name="" type="text" class="form-control" path="requestRTSDto.rtsDto.finalRemark" id="finalRemark"></form:input>
									</div>
								</div>
								</div>
						    </c:if> --%>
						    <div class="form-group">
							<div class="finalRemarkClass">
									<label class="col-sm-2 control-label"><spring:message code="" text="Remark" /></label>
									<div class="col-sm-4">
										<form:input name="" type="text" class="form-control" path="requestRTSDto.rtsDto.finalRemark" id="finalRemark"></form:input>
									</div>
								</div>
								</div>

							<c:if test="${not empty command.checkList}">


							
									<div class="table-responsive">
										<table class="table table-hover table-bordered table-striped">
											<tr>
												<th><spring:message code="checklistVerification.srNo" /></th>
												<th><spring:message code="checklistVerification.document" /></th>
												<th><spring:message code="checklistVerification.fileName" /></th>
											</tr>

											<c:set var="search" value="\\" />
											<c:set var="replace" value="\\\\" />
											<c:set var="srNoIndex" value='1' />
											<c:forEach items="${command.checkList}" var="lookUp" varStatus="lk">
												<c:if test="${ lookUp.uploadedDocumentPath ne null }">
													<tr>
														<td class="text-center">${srNoIndex}</td>
														<td class="text-left"><spring:message code="${lookUp.documentName}" text="${lookUp.documentName}" /></td>
														<c:set var="filePath" value="${lookUp.uploadedDocumentPath}" />
														<c:set var="path" value="${fn:replace(filePath,search,replace)}" />
														<c:if test="${lookUp.uploadedDocumentPath ne null}">
															<td class="text-center"><a href="javascript:void(0);" onclick="downloadFile('${path}','DisconnectTemporaryPermanentWaterConnection.html?Download')"><i class="fa fa-download"></i> Download</a></td>
														</c:if>

														<c:set var="srNoIndex" value="${srNoIndex + 1}" scope="page" />
													</tr>
												</c:if>
											</c:forEach>
										</table>

									</div>
								
						
						</c:if>
						</div>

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




					</div>
					
					<%-- <div id="buttDiv">
						<apptags:CheckerActionForNewWater hideSendback="true" hideRejection="true"></apptags:CheckerActionForNewWater>
                        </div> --%>

					<%-- <div class="panel panel-default">
						<div class="panel-heading">
							<h4 class="panel-title">
								<a data-toggle="collapse" class="" data-parent="#accordion_single_collapse" href="#CheckAction"><spring:message code="workflow.checkAct.userAct" /></a>
							</h4>
						</div>


							<apptags:CheckerAction hideForward="true"></apptags:CheckerAction>

						<c:set var="radioButtonsRequired" value="Approve" />
						<c:set var="radioButtonsRequiredVal" value="APPROVED" />
						
						
                        
						<c:if test="${!hideRejection}">
							<c:set var="radioButtonsRequired" value="${radioButtonsRequired},Reject" />
							<c:set var="radioButtonsRequiredVal" value="${radioButtonsRequiredVal},REJECTED" />
						</c:if>
						<c:if test="${hideSendback}">
							<c:set var="radioButtonsRequired" value="${radioButtonsRequired},Send Back" />
							<c:set var="radioButtonsRequiredVal" value="${radioButtonsRequiredVal},SEND_BACK" />
						</c:if>

						<div class="panel-body">
							<div class="form-group">
								<apptags:radio cssClass="addInfo" radioLabel="${radioButtonsRequired}" radioValue="${radioButtonsRequiredVal}" labelCode="work.estimate.approval.decision" path="workflowActionDto.decision" changeHandler="loadDataBasedOnDecision(this)"></apptags:radio>
							</div>
							-------------------------------SendBack option--------------------------------------

							<div id="sendBack">
								<div class="form-group">
									<label class="col-sm-2 control-label" for="ownershiptype"><spring:message code="workflow.checkAct.event" /></label>
									<div class="col-sm-4">
										<form:select path="" class="form-control" id="serverEvent" onchange="loadAllEmpBasedOnEvent(this)">
											<form:option value="0">Select Event</form:option>
											<c:forEach items="${command.getWorkflowEventEmpList()}" var="lookUp" varStatus="key">
												<form:option value="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
											</c:forEach>
										</form:select>
									</div>
									<div id="sendBackEmp">
										<label class="col-sm-2 control-label" for="ownershiptype"><spring:message code="workflow.checkAct.emp" /></label>
										<div class="col-sm-4">
											<form:select path="workflowActionDto.sendBackToEmployee" class="form-control" multiple="multiple" id="eventEmp">
												<c:forEach items="${command.getCheckActMap()}" var="entry" varStatus="key">
													<form:option value="${entry.key}">${entry.value}</form:option>
												</c:forEach>
											</form:select>
										</div>
									</div>
								</div>
							</div>

							-------------------------------Common Comment--------------------------------------

							<form:hidden id="selectedServerEvent" path="" value="${command.workflowActionDto.sendBackToGroup}_${command.workflowActionDto.sendBackToLevel}" />
						</div>


							<div class="form-group padding-top-20">
							<apptags:textArea labelCode="workflow.checkAct.remark" path="workflowActionDto.comments" isMandatory="true" cssClass="mandColorClass comment" maxlegnth="200" />
						</div>

					</div> --%>

					<div id="buttDiv">
						 	<apptags:CheckerActionForNewWater hideUpload="true" hideSendback="true" hideRejection="true"></apptags:CheckerActionForNewWater> 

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