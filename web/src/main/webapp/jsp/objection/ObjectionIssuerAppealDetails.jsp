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
<script type="text/javascript" src="js/mainet/file-upload.js"></script>
<script type="text/javascript" src="js/objection/objectionIssuerAppealDetails.js"></script>
<div class="widget">
	<div class="widget-header">
		<h2>
			<b><spring:message code="obj.objappealissuerdetails"></spring:message></b>
		</h2>
		<div class="additional-btn">
			<apptags:helpDoc url="objectionAddDetails.html"></apptags:helpDoc>
		</div>
	</div>

	<div class="widget-content padding">
		<form:hidden path="command.isValidationError" value="${command.isValidationError}" id="isValidationError" />
		<form:form method="POST" action="ObjectionDetails.html"
			class="form-horizontal" id="ObjIssuerDetailsForm"
			name="rtiObjIssuerDetailsForm">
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
								code="obj.objappealissuerdetails" /></a>
					</h4>
					<div id="a1" class="panel-collapse collapse in">
						<div class="panel-body">

							<div class="form-group">
							 <label class="col-sm-2 control-label required-control" id="refNo"
				for="dept"><spring:message code="obj.ReferenceNo" /></label>
			<div class="col-sm-4">
				<form:input  class="form-control mandColorClass" id="objectionReferenceNumber" 
					path="objectionDetailsDto.objectionReferenceNumber"
					onBlur="getCcnDetails(this);"
					data-rule-required="true" maxlegnth="10"></form:input>
			</div>
			<br><br>
			<div class="form-group">
			<label class="col-sm-10 text-red">&nbsp&nbsp&nbsp<spring:message code="obj.note"/></label>
			</div>  
								<label class="col-sm-2 control-label required-control"
									for="applicantTitle"><spring:message code="obj.title" /></label>
								<c:set var="baseLookupCode" value="TTL" />
								<apptags:lookupField
									items="${command.getLevelData(baseLookupCode)}"
									path="objectionDetailsDto.title"
									cssClass="form-control" hasChildLookup="false" hasId="true"
									showAll="false"
									selectOptionLabelCode="applicantinfo.label.select"
									isMandatory="true" showOnlyLabel="rti.title" />

								<%-- <apptags:input labelCode="obj.firstName" cssClass="hasCharacter" 
									path="objectionDetailsDto.fName" isMandatory="true" ></apptags:input> --%>
									<label class="col-sm-2 control-label required-control" for="firstName"><spring:message
										code="obj.firstName" text="firstName" /></label>
								<div class="col-sm-4">
									<form:input 
										class="form-control mandColorClass" id="fName"  
										path="objectionDetailsDto.fName" isMandatory="true" data-rule-required="true"
										></form:input>
								</div>
							</div>

							<div class="form-group">
								<%-- <apptags:input labelCode="obj.middleName"
									cssClass="hasCharacter"
									path="objectionDetailsDto.mName"></apptags:input> --%>
								<%-- <apptags:input labelCode="obj.lastName" cssClass="hasCharacter"
									path="objectionDetailsDto.lName" isMandatory="true" ></apptags:input> --%>
									<label class="col-sm-2 control-label" for="middleName"><spring:message
										code="obj.middleName" text="middleName" /></label>
								<div class="col-sm-4">
									<form:input 
										class="form-control mandColorClass" id="middleName" 
										path="objectionDetailsDto.mName"  isMandatory="true" data-rule-required="true"
										></form:input>
								</div>
								
									<label class="col-sm-2 control-label required-control" for="lastName"><spring:message
										code="obj.lastName" text="lastName" /></label>
								<div class="col-sm-4">
									<form:input 
										class="form-control mandColorClass" id="lName" 
										path="objectionDetailsDto.lName" isMandatory="true" data-rule-required="true"
										></form:input>
								</div>
							</div>

							<div class="form-group">
								<%--  <label class="col-sm-2 control-label required-control"><spring:message
										code="applicantinfo.label.gender" /></label>
								<c:set var="baseLookupCode" value="GEN" />
								<apptags:lookupField items="${command.getLevelData('GEN')}"
									path="objectionDetailsDto.gender"
									cssClass="form-control" hasChildLookup="false" hasId="true"
									showAll="false"
									selectOptionLabelCode="applicantinfo.label.select"
									 />   --%>

								<%-- <apptags:input labelCode="obj.mobile1" cssClass="hasMobileNo"
									path="objectionDetailsDto.mobileNo" isMandatory="true"  maxlegnth="10" ></apptags:input> --%>
									<label class="col-sm-2 control-label required-control" for="mobile"><spring:message
										code="obj.mobile1" text="Mobile" /></label>
								<div class="col-sm-4">
									<form:input 
										class="form-control mandColorClass" id="mobileNo" 
										path="objectionDetailsDto.mobileNo" isMandatory="true" maxlegnth="10" data-rule-required="true"
										></form:input>
								</div>
							</div>

							<div class="form-group">
								<label class="col-sm-2 control-label required-control" for="EmailID"><spring:message
										code="obj.emailId" text="Email ID" /></label>
								<div class="col-sm-4">
									<form:input  type="email"
										class="form-control mandColorClass" id="EmailID" 
										path="objectionDetailsDto.eMail" isMandatory="true" data-rule-required="true"
										data-rule-email="true"></form:input>
								</div>
								  <%-- <apptags:input labelCode="obj.Aadhar" cssClass="hasAadharNo" maxlegnth="12"
									path="objectionDetailsDto.uid"></apptags:input>   --%>

							</div>
							<div class="form-group">
						 <%-- <apptags:textArea isMandatory="true" labelCode="obj.address"  path="objectionDetailsDto.address" 
						maxlegnth="500" cssClass="preventSpace"></apptags:textArea>  --%>
						   <label class="col-sm-2 control-label required-control" for="Address"><spring:message
										code="obj.address" text="Address Id" /></label>
								<div class="col-sm-4">
									<form:input 
										class="form-control mandColorClass" id="address" readonly="true"
										path="objectionDetailsDto.address" isMandatory="true" data-rule-required="true"
										maxlegnth="500" ></form:input>
								</div> 

							</div>

						</div>
					</div>
				</div>
				<div class="panel panel-default">
					<h4 class="panel-title table" id="">
						<a data-toggle="collapse" class=""
							data-parent="#accordion_single_collapse" href="#a2"> <spring:message
								code="obj.objappealdetails" /></a>
					</h4>
					<div id="a2" class="panel-collapse collapse in">
						<div class="panel-body">

<%-- 							<div class="form-group">
								<apptags:select labelCode="obj.dept"
									items="${command.departments}"
									path="objectionDetailsDto.objectionDeptId"
									selectOptionLabelCode="applicantinfo.label.select"
									isMandatory="true" showAll="false" isLookUpItem="true" changeHandler="getObjectionServiceByDept()"></apptags:select>

								<label class="col-sm-2 control-label required-control"
										for="objtype"><spring:message code="obj.objectiontype" /></label>								
								<apptags:lookupField
										items="${command.serviceList}"
										path="objectionDetailsDto.serviceId" cssClass="form-control"
										hasChildLookup="false" hasId="true" showAll="false"
										selectOptionLabelCode="applicantinfo.label.select"
										isMandatory="true" showOnlyLabel="obj.title" />
							</div> --%>
														<div class="form-group">
								<apptags:select labelCode="obj.dept"
									items="${command.departments}"
									path="objectionDetailsDto.objectionDeptId"
									selectOptionLabelCode="applicantinfo.label.select"
									isMandatory="true" showAll="false" isLookUpItem="true" changeHandler="getObjectionServiceByDept()" disabledOption="true" ></apptags:select>
									
									<form:hidden path="objectionDetailsDto.deptCode" id="deptCode"/>
							
						
							<label class="col-sm-2 control-label required-control" for="objectionDeptId"><spring:message
								code="obj.serviceName"/></label>
								<div class="col-sm-4">
					
								<form:select path="objectionDetailsDto.serviceId"
											 class="form-control mandColorClass" id="serviceId" disabled="true">
												<form:option value="0"><spring:message code="obj.sel.serive" text="Select Service"/></form:option>
												<c:forEach items="${command.getServiceList()}"
													var="lookUp">
													<form:option  value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>	
												</c:forEach>
									</form:select>
		
								<%-- onchange="getRtiCharges()" --%>
								</div>
							
								</div>
							
							<div class="form-group">
							<c:set var="baseLookupCode" value="OBJ" />
								<apptags:select labelCode="obj.ObjOn"
									items="${command.getLevelData(baseLookupCode)}"
									path="objectionDetailsDto.objectionOn"
									selectOptionLabelCode="applicantinfo.label.select"
									isMandatory="true" showAll="false" isLookUpItem="true"></apptags:select>
									
							</div>
				
					 <div class="form-group" >
		<label class="col-sm-10 text-red"><spring:message code="obj.upload.bill.copy" text="Kindly upload Bill Copy in case of Bill"/></label>
	</div>			
<div class="form-group">
		  <%-- <label class="col-sm-2 control-label required-control" id="refNo"
				for="dept"><spring:message code="obj.ReferenceNo" /></label>
			<div class="col-sm-4">
				<form:input  class="form-control mandColorClass" id="objectionReferenceNumber"
					path="objectionDetailsDto.objectionReferenceNumber"
					data-rule-required="true"></form:input>
			</div> 
			
			<br><br>
			<div class="form-group">
			<label class="col-sm-10 text-red">&nbsp&nbsp&nbsp<spring:message code="obj.note"/></label>
			</div>  --%> 
			
	</div>			
		<div class="form-group">
			<label class="col-sm-2 control-label required-control" 
				for="billNo"><spring:message code="obj.billNo" text="Bill No"/></label>
			<div class="col-sm-4">
				  <form:input class="form-control mandColorClass" id="billNo" maxlength="14" onBlur="getBillDetails(this);"
					path="objectionDetailsDto.billNo"></form:input> 
					 <%-- <form:input class="form-control mandColorClass" id="billNo" maxlength="14"
					path="objectionDetailsDto.billNo"></form:input> --%> 
			</div>
		<label class="col-sm-2 control-label required-control" for="billDueDate"><spring:message code="obj.disputeLetterDate" text="Dispute letter Date"/></label>
							<div class="col-sm-4">
							<div class="input-group"> 
							<form:input path="objectionDetailsDto.billDueDate" class="form-control datepicker" id="disputeLetterDate" data-rule-required="true" placeholder="DD/MM/YYYY" autocomplete="off"/>
							<span class="input-group-addon"><i class="fa fa-calendar"></i></span>	
							</div>
							</div>
	</div>

	
			<div class="form-group">
			<label class="col-sm-2 control-label"
				for="noticeNo"><spring:message code="obj.noticeNo" text="Notice No"/></label>
			<div class="col-sm-4">
				<form:input class="form-control mandColorClass" id="noticeNo"
					path="objectionDetailsDto.noticeNo"></form:input>
			</div>
			
			  <label class="col-sm-2 control-label required-control" for="billDate"><spring:message code="obj.BillDate" text="Bill Date"/></label>
							<div class="col-sm-4">
							
							<form:input path="objectionDetailsDto.bmBillDate" class="form-control" id="billDate" readonly="true"/>
							
							</div>  
	                   </div>
	
							<div id="objectionReferenceNumber">
							</div>
							<div class="form-group">
									<apptags:textArea isMandatory="true"  labelCode="obj.appealobjdetails" path="objectionDetailsDto.objectionDetails" maxlegnth="45" cssClass="preventSpace"></apptags:textArea>
								  <label class="col-sm-2 control-label required-control" for="DueDate"><spring:message code="obj.DueDate" text="Due Date"/></label>
							<div class="col-sm-4">
							
							<form:input path="objectionDetailsDto.billActualDueDate" class="form-control" id="dueDate" readonly="true"/>
							
							</div>  
							</div>
							
							<div class="form-group">
								
								<%-- <label class="col-sm-2 control-label required-control" for="objectionDeptId"><spring:message code="obj.location"/></label>
								<div class="col-sm-4">
					
								<form:select path="objectionDetailsDto.locId"
											 class="form-control mandColorClass" id="locId">
												<form:option value="0"><spring:message code="obj.selLocation" text="Select Location"/></form:option>
												<c:forEach items="${command.getLocations()}"
													var="lookUp">
													<form:option  value="${lookUp.lookUpId}" label="${lookUp.lookUpDesc}"></form:option>		
												</c:forEach>
									</form:select>
								</div> --%>
								
								<label for="file" class="col-sm-2 control-label required-control"><spring:message
										code="obj.fileUpload"></spring:message> </label>
								<div class="col-sm-4">
												<apptags:formField fieldType="7" labelCode="" 
																			hasId="true" fieldPath=""
																			isMandatory="false" showFileNameHTMLId="true"
																			fileSize="BND_COMMOM_MAX_SIZE"
																			maxFileCount="CHECKLIST_MAX_UPLOAD_COUNT"
																			validnFunction="CHECK_LIST_VALIDATION_EXTENSION_PDF_DOC_XLS"
																			currentCount="0" />
								</div>
							 <label for="file" class="col-sm-2 control-label required-control"><spring:message
										 text="Bill Upload"></spring:message> </label>
								<div class="col-sm-4">
												<apptags:formField fieldType="7" labelCode=""
																			hasId="true" fieldPath=""
																			isMandatory="false" showFileNameHTMLId="true"
																			fileSize="BND_COMMOM_MAX_SIZE"
																			maxFileCount="CHECKLIST_MAX_UPLOAD_COUNT"
																			validnFunction="ALL_UPLOAD_VALID_EXTENSION"
																			currentCount="1" />
								</div> 
							</div>
						</div>
					</div>
				</div>
				
				
				
				
				<div id="rtiAppealPayment">
							<c:if test="${command.offlineDTO.amountToShow > '0'}">
									
								<jsp:include page="/jsp/cfc/Challan/offlinePay.jsp" />
										
								<div class="form-group margin-top-10">
								<label class="col-sm-2 control-label"> <spring:message code="rti.amtpay" /></label>
								<div class="col-sm-4">
								<input type="text" class="form-control" value="${command.offlineDTO.amountToShow}" maxlength="12" readonly="readonly" />
								 <a class="fancybox fancybox.ajax text-small text-info" href="ObjectionDetails?showChargeDetails">
								<spring:message code="rti.amtpay" /> <i class="fa fa-question-circle "></i></a>
								</div>
								</div>
							</c:if>	
				</div>
				
				<div class="padding-top-10 text-center">
				
					<!-- <button type="button" class="btn btn-success" id="save"

					<button type="button" class="btn btn-success" id="save" -->

					 <button type="button" class="btn btn-success btn-submit" id="save"
						onclick="showBoxForApproval(this);">
						<spring:message code="rti.submit" />
					</button> 
					<%-- <button type="button" class="btn btn-success btn-submit" id="save"
						onclick="saveObjectionDetailForm(this);">
						<spring:message code="rti.submit" />
					</button> --%>
					
					<button type="button" class="btn btn-success" id="proceedbutton" style="display:none;"
						onclick="getCharges(this);">
						<spring:message code="unit.proceed" />
					</button>
					
					<button type="Reset" class="btn btn-warning" id="resetform"
						onclick="resetRtiObjDetail(this)">
						<spring:message code="rti.reset" />
					</button>
					
		<button class="btn btn-danger" type="button"  onclick="backToMainPage(this)" id="back">
										<spring:message code="property.Back"/></button>
					
				</div>
			</div>
		</form:form>
	</div>
</div>