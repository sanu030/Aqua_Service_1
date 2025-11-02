<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%
	response.setContentType("text/html; charset=utf-8");
%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/rti/rtiPioResponse.js"></script>
<script src="assets/libs/bootstrap-inputmask/inputmask.js"></script>
<link href="assets/libs/jquery-datatables/css/dataTables.bootstrap.css"
	rel="stylesheet" type="text/css" />
<script src="assets/libs/jquery-datatables/js/jquery.dataTables.min.js"></script>
<script src="assets/libs/jquery-datatables/js/dataTables.bootstrap.js"></script>


<style> textarea.form-control {
    resize: vertical !important;
    height: 2.3em;
}</style>

<!-- Start Content here -->
<apptags:breadcrumb></apptags:breadcrumb>
<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>
				<b><spring:message code="rti.applicantDetailsView"></spring:message></b>
			</h2>
			<div class="additional-btn">
				<apptags:helpDoc url="PioResponse.html"></apptags:helpDoc>
			</div>
		</div>

		<div class="widget-content padding">

			<form:form method="POST" action="PioResponse.html"
				commandName="command" class="form-horizontal" id="rtiPioForm"
				name="rtiPioForm">
				<div class="compalint-error-div">
					<jsp:include page="/jsp/tiles/validationerror.jsp" />
					<div
						class="warning-div error-div alert alert-danger alert-dismissible"
						id="errorDiv"></div>
				</div>


				<div class="panel-group accordion-toggle"
					id="accordion_single_collapse">
					<div class="panel panel-default">
						<h4 class="panel-title table" id="">
							<a data-toggle="collapse" class=""
								data-parent="#accordion_single_collapse" href="#a1"> <spring:message
									code="rti.applicantDetails" /></a>
						</h4>
						<div id="a1" class="panel-collapse collapse in">
							<div class="panel-body">
								<table
									class="table table-bordered  table-condensed margin-bottom-10">
									<tbody>
										<tr>
											<th colspan="2" style="text-align: left;"><spring:message
													code="rti.applicantDetails" /></th>
										</tr>
										<tr>
											<td width="116"><spring:message code="rti.applicationNO" /></td>
											<td width="373">${command.reqDTO.apmApplicationId}</td>
										</tr>
										<tr>
											<td><spring:message code="rti.date" /></td>
											<td>${command.reqDTO.applicationDate}</td>
										</tr>
										<tr>
											<td><spring:message code="rti.typeApp" /></td>
											<td>${command.reqDTO.applicant}</td>
										</tr>
										<tr>
											<td><spring:message code="rti.applicationName" /></td>
											<td>${command.reqDTO.cfcEntity.apmFname}
												${command.reqDTO.cfcEntity.apmMname}
												${command.reqDTO.cfcEntity.apmLname}</td>
										</tr>
										<tr>
											<td><spring:message code="rti.title" /></td>
											<td>${command.reqDTO.title}</td>
										</tr>
										<tr>
											<td><spring:message code="rti.firstName" /></td>
											<td>${command.reqDTO.cfcEntity.apmFname}</td>
										</tr>
										<tr>
											<td><spring:message code="rti.middleName" /></td>
											<td>${command.reqDTO.cfcEntity.apmMname}</td>
										</tr>
										<tr>
											<td><spring:message code="rti.lastName" /></td>
											<td>${command.reqDTO.cfcEntity.apmLname}</td>
										</tr>
										<tr>
											<td><spring:message code="applicantinfo.label.gender" /></td>
											<td>${command.reqDTO.gen}</td>
										</tr>
										<tr>
											<td><spring:message code="rti.mobile1" /></td>
											<td>${command.reqDTO.cfcAddressEntity.apaMobilno}</td>
										</tr>
										<tr>
											<td><spring:message code="rti.location" /></td>
											<td>${command.reqDTO.locationName}</td>
										</tr>
										<tr>
										<td><spring:message code="rti.address" />
										<td>${command.reqDTO.cfcAddressEntity.apaAreanm}</td>
										</tr>
										<tr>
											<td><spring:message code="rti.pinCode" /></td>
											<td>${command.reqDTO.cfcAddressEntity.apaPincode}</td>
										</tr>
										<tr>
											<td><spring:message code="rti.uidNo" /></td>
											<td>${command.reqDTO.cfcEntity.apmUID}</td>
										</tr>
										<tr>
											<td><spring:message code="rti.type" /></td>
											<td>${command.reqDTO.isBPL}</td>
										</tr>
										<tr>
											<td><spring:message code="rti.bplNo" /></td>
											<td>${command.reqDTO.cfcEntity.apmBplNo}</td>
										</tr>
										<tr>
											<td><spring:message code="rti.yearofissue" /></td>
											<td>${command.reqDTO.cfcEntity.apmBplYearIssue}</td>
										</tr>
										<tr>
											<td><spring:message code="rti.issueauthority" /></td>
											<td>${command.reqDTO.cfcEntity.apmBplIssueAuthority}</td>
										</tr>
										<c:if test="${not empty command.reqDTO.cfcAddressEntity.apaAreanm && not empty command.reqDTO.pincodeNo}">
										<tr>
											<th colspan="2" style="text-align: left;"><spring:message
													code="rti.corrAdd" /></th>
										</tr>
										<tr>
											<td><spring:message code="rti.address" /></td>
											<td>${command.reqDTO.cfcAddressEntity.apaAreanm}</td>
										</tr>
										<tr>
											<td><spring:message code="rti.pinCode" /></td>
											<td>${command.reqDTO.pincodeNo}</td>
										</tr>
										</c:if>
										<c:if test="${not empty command.reqDTO.inwAuthorityName && not empty command.reqDTO.inwAuthorityDept && not empty command.reqDTO.inwAuthorityAddress && not empty command.reqDTO.inwReferenceNo && not empty command.reqDTO.referenceDate}">
										<tr>
											<th colspan="2" style="text-align: left;"><spring:message
													code="rti.refdetails" />(Form E)</th>
										</tr>
										</c:if>
										<c:if test="${not empty command.reqDTO.inwAuthorityName}">
										<tr>
											<td><spring:message code="rti.authorityName" /></td>
											<td>${command.reqDTO.inwAuthorityName}</td>
										</tr>
										</c:if>
										<c:if test="${not empty command.reqDTO.inwAuthorityDept}">
										<tr>
											<td><spring:message code="rti.depName" /></td>
											<td>${command.reqDTO.inwAuthorityDept}</td>
										</tr>
										</c:if>
										<c:if test="${not empty command.reqDTO.inwAuthorityAddress}">
										<tr>
											<td><spring:message code="rti.address" /></td>
											<td>${command.reqDTO.inwAuthorityAddress}</td>
										</tr>
										</c:if>
										<c:if test="${not empty command.reqDTO.inwReferenceNo}">
										<tr>
											<td><spring:message code="rti.refno" /></td>
											<td>${command.reqDTO.inwReferenceNo}</td>
										</tr>
										</c:if>
										<c:if test="${not empty command.reqDTO.referenceDate}">
										<tr>
											<td><spring:message code="rti.refdate" /></td>
											<td>${command.reqDTO.referenceDate}</td>
										</tr>
										</c:if>
										<c:if test="${not empty command.reqDTO.stampNo && not empty command.reqDTO.stampAmt && not empty command.reqDTO.inwardTypeName}">
										<tr>
											<th colspan="2" style="text-align: left;"><spring:message
													code="rti.refdetails" />(Stamp)</th>
													
										</tr>
										</c:if>
										<c:if test="${not empty command.reqDTO.stampNo}">
										<tr>
											<td><spring:message code="rti.stampno" /></td>
											<td>${command.reqDTO.stampNo}</td>
										</tr>
										</c:if>
										<c:if test="${not empty command.reqDTO.stampAmt}">
										<tr>
											<td><spring:message code="rti.stampamt" /></td>
											<td>${command.reqDTO.stampAmt}</td>
										</tr>
										</c:if>
										<tr>
											<td><spring:message code="rti.download" /></td>
											<td><c:forEach items="${command.fetchDocumentList}"
													var="lookUp">
													<apptags:filedownload filename="${lookUp.attFname}"
														filePath="${lookUp.attPath}"
														actionUrl="PioResponse.html?Download"></apptags:filedownload>
													<form:hidden path="" value="${lookUp.attId}" />
												</c:forEach></td>
										</tr>
										<tr>
											<td><spring:message code="rti.inwardtype" /></td>
											<td>${command.reqDTO.inwardTypeName}</td>
										</tr>
										<tr>
											<th colspan="2" style="text-align: left;"><spring:message
													code="rti.rtiInfo" /></th>
										</tr>
										<tr>
											<td><spring:message code="rti.dept" /></td>
											<td>${command.reqDTO.departmentName}</td>
										</tr>
										<tr>
											<td><spring:message code="rti.subject" /></td>
											<td>${command.reqDTO.rtiSubject}</td>
										</tr>
										<tr>
											<td><spring:message code="ApplicationForm.rtiDetails" /></td>
											<td>${command.reqDTO.rtiDetails}</td>
										</tr>
									</tbody>
								</table>
							</div>
							</div>
							</div>
								
									<div class="panel panel-default">	
									<div class="panel-heading">
										<h4 class="panel-title table" id="">
											<a data-toggle="collapse" class=""
												data-parent="#accordion_single_collapse" href="#a1"> <spring:message
													code="rti.appStatus" /></a>
										</h4>
									</div>
									<div id="a1" class="panel-collapse collapse in">
										<div class="panel-body">
											<div class="form-group">

												<label class="col-sm-2 control-label required-control" 
													for="action" id="rtiaction"><spring:message
														code="rti.rtiAction" /></label>
													
													
											<%-- <c:set var="baseLookupCode" value="RAC" /> 
												<form:select
													path="reqDTO.rtiAction"
													class="form-control mandColorClass required-control"
													id="rtiAction" data-rule-required="true" onchange="getRemarkDetailsByAction(this);">
													<c:forEach
															items="${command.getLevelData(baseLookupCode)}"
															var="lookUp">
													<form:option value="${lookUp.lookUpId}"
																code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
													</c:forEach>
												</form:select> --%>
												
												
												
												
												<c:set var="baseLookupCode" value="RAC" />
												<apptags:lookupField items="${command.getLevelData('RAC')}"
													path="reqDTO.rtiAction" hasChildLookup="false" hasId="true"
													showAll="false" changeHandler="getRemarkDetailsByAction(this);"
													selectOptionLabelCode="applicantinfo.label.select"
													cssClass="form-control" isMandatory="true"></apptags:lookupField>
														
													
								
												<div id="fullpartial">
												<label class="col-sm-2 control-label required-control"
													for="fullpartial"><spring:message
														code="rti.full/partial" /></label>
												<c:set var="baseLookupCode" value="RIN" />
												<apptags:lookupField items="${command.getLevelData('RIN')}"
													path="reqDTO.partialInfoFlag" hasChildLookup="false"
													hasId="true" showAll="false"
													selectOptionLabelCode="applicantinfo.label.select"
													cssClass="form-control" isMandatory="true"></apptags:lookupField>
												</div>

											</div>

											<div id="approved" class="">
												<div class="form-group">

													<label class="col-sm-2 control-label required-control"
														for="action"><spring:message
															code="rti.loiApplicableType" /></label>
													<c:set var="baseLookupCode" value="RLF" />
													<apptags:lookupField items="${command.getLevelData('RLF')}"
														path="reqDTO.loiApplicable" hasChildLookup="false"
														hasId="true" showAll="false"
														selectOptionLabelCode="applicantinfo.label.select"
														cssClass="form-control" isMandatory="true"></apptags:lookupField>


													<div id="reasonForLoiNa" style="display: none;">
														<label for="textarea"
															class="col-sm-2 control-label required-control"><spring:message
																code="rti.reasonForSkip">
															</spring:message></label>
														<div class="col-sm-4">
															<form:textarea name="" cols="" rows=""
																class="form-control mandColorClass"
																id="reasonForSkipLOI" path="reqDTO.reasonForLoiNa"></form:textarea>
															<!-- <textarea type="textarea" required
																class="form-control mandColorClass" name="textarea"
																id="reasonForLoiNa"></textarea> -->
														</div>
													</div>
												</div>

											</div>
											
											<div id="uploadTagDiv">
											
											</div>

											<div id="forward" style="display: none;">
												<div class="form-group">
													<%-- <label for="EmployeeName"
														class="col-sm-2 control-label required-control "><spring:message
															code="care.employeename" text="Employee Name" /> </label>
													<div class="col-sm-4">
														<form:select class="form-control" multiple="multiple"
															id="EmployeeName" path="reqDTO.othForwardPioName">
															<c:forEach var="employee" items="${command.employeeList}">
																<form:option value="${employee.lookUpId}">${employee.descLangFirst}</form:option>
															</c:forEach>
														</form:select>
													</div> --%>
													
													<apptags:input labelCode="rti.authorityName"
														cssClass="hasCharacter" path="reqDTO.inwAuthorityName"
														isMandatory="true"></apptags:input>
													

													<%-- <apptags:input labelCode="rti.officername"
														cssClass="hasCharacter" path="reqDTO.othForwardPioName"
														isMandatory="true"></apptags:input> --%>
													<apptags:input labelCode="rti.deptoffice"
														cssClass="hasCharacter" path="reqDTO.othForwardDeptName"
														isMandatory="true"></apptags:input>

												</div>

												<div class="form-group">

													<apptags:input labelCode="rti.mobile1"
														cssClass="hasMobileNo" path="reqDTO.othForwardPioModNo"></apptags:input>

													<label class="col-sm-2 control-label" for="EmailID"><spring:message
															code="rti.emailId" text="Email ID" /></label>
													<div class="col-sm-4">
														<form:input name="" type="email" class="form-control"
															id="EmailID" path="reqDTO.othForwardPioEmail"
															data-rule-email="true"></form:input>
													</div>

												</div>


												<div class="form-group">

													<label for="textarea" class="col-sm-2 control-label"><spring:message
															code="rti.address"></spring:message></label>
													<div class="col-sm-4">
														<textarea type="textarea" class="form-control"
															name="textarea" id="textarea"
															path="reqDTO.othForwardPioAddress"></textarea>
													</div>
												</div>

											</div>
											<div id="forwardtodept" style="display:none;">
											<div class="form-group">
											
											<label class="col-sm-2 control-label required-control"><spring:message code="rti.dept"/></label>
												<apptags:lookupField items="${command.departments}" path="reqDTO.rtiDeptId" cssClass="form-control"
												hasChildLookup="false" hasId="true" showAll="false" selectOptionLabelCode="applicantinfo.label.select" 
												isMandatory="true" showOnlyLabel="applicantinfo.label.title" changeHandler="getEmployeeName(this);" />
												
															
											<label class="col-sm-2 control-label required-control"><spring:message
												code="care.employeename" /></label>
											<div class="col-sm-4">
												<form:select path="reqDTO.empname" id="empname"
													class="form-control mandColorClass chosen-select-no-results">
													<form:option value="">
														<spring:message code='master.selectDropDwn' />
													</form:option>
												</form:select>
											</div>
											</div>
											</div>
										</div>
									</div>
									</div>

									<div class="panel-default">
										<div class="panel-heading" id="remarkfields" style="display:none;">
										<%-- <div id="approvalremark" style="display:none;">
											<h4 class="panel-title table" id="">
												<a data-toggle="collapse" class=""
													data-parent="#accordion_single_collapse" href="#a3"><spring:message
														code="rti.approvalremarkdetails"></spring:message></a>
											</h4>
										</div> --%>
										
										<div id="rejectremark" style="display:none;">
											<h4 class="panel-title table" id="">
												<a data-toggle="collapse" class=""
													data-parent="#accordion_single_collapse" href="#a3"><spring:message
														code="rti.rejectremarkdetails"></spring:message></a>
											</h4>
										</div>
										
										
											<div id="a3" class="panel-collapse collapse in">
											<div class="panel-body">
												<table
													class="table table-bordered  table-condensed margin-bottom-10"
													id="rtiIncreTable">
													<tbody>
														<tr>
															<th width="10%"><spring:message code="rti.serialNo"></spring:message></th>
															<th><spring:message code="rti.remarks"><span class="mand">*</span></spring:message></th>
															<th><a title="Add"
																class="addCF btn btn-blue-2 btn-sm" id="addUnitRow"><i
																	class="fa fa-plus"></i></a></th>
														</tr>
														<tr class="rtiRequestt">
															<td width=8%><form:input
																	path="reqDTO.remarksSerialNo" type="text"
																	class="form-control text-center unit required-control hasNumber"
																	id="unitNo0" value="1" />
															<td>
															<form:select path="" id="remark"
															class="form-control mandColorClass chosen-select-no-results">
															<form:option value="">
																<spring:message code='master.selectDropDwn' />
															</form:option>
															<c:forEach items="${command.apprejMasList}"
																var="activeRemarkName">
																<form:option value="${activeRemarkName.artId}"
																	code="${activeRemarkName.artId}">${activeRemarkName.artRemarks}</form:option>
															</c:forEach>
														</form:select>
															
																<%-- c:set var="baseLookupCode" value="REM" /> <form:select
																	path="reqDTO.rtiRemarks"
																	class="form-control mandColorClass required-control"
																	id="remark" data-rule-required="true">
																	<c:forEach
																		items="${command.getLevelData(baseLookupCode)}"
																		var="lookUp">
																		<form:option value="${lookUp.lookUpId}"
																			code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
																	</c:forEach>
																</form:select> --%>
															</td>
															<td class="text-center"><a
																href="javascript:void(0);"
																class="remCF btn btn-danger btn-sm delete"><i
																	class="fa fa-minus"></i></a></td>
														</tr>
													</tbody>
												</table>

												<div class="form-group">

													<label for="textarea" class="col-sm-2 control-label "><spring:message
															code="rti.otherreamrk"></spring:message> </label>
													<div class="col-sm-10">
														<textarea type="textarea" class="form-control"
															name="textarea" id="textarea" path="reqDTO.otherRemarks"></textarea>
													</div>
												</div>
											</div>
										</div>
									</div>

						<div class="text-center hidden-print padding-top-20">
		
		
							<input type="button" class="btn  btn-success" id="submit"
								name="submit" value="<spring:message code="rti.proceed"/>"
								onclick="submitPioResponse(this);" />
								
							<button type="button" class="btn btn-warning" id="back"
								onclick="backPage()">
								<spring:message code="rti.back"></spring:message>
							</button>
		
							
		
							<%-- <button type="button" class="btn btn-danger" id="close" onclick="closePage()">
								<spring:message code="RTI.Close"></spring:message>
							</button> --%>
						</div>
				</div>
				</div>
			</form:form>
		</div>
	</div>
</div>




