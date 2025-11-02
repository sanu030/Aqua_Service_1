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
<script type="text/javascript" src="js/objection/objectionSummary.js"></script>
<script src="assets/libs/bootstrap-inputmask/inputmask.js"></script>
<link href="assets/libs/jquery-datatables/css/dataTables.bootstrap.css" rel="stylesheet" type="text/css" />
<script src="assets/libs/jquery-datatables/js/jquery.dataTables.min.js"></script>
<script src="assets/libs/jquery-datatables/js/dataTables.bootstrap.js"></script>
<!-- Start Content here -->
<apptags:breadcrumb></apptags:breadcrumb>
<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>
				<b><spring:message code="obj.objectionsummary"></spring:message></b>
			</h2>
			<apptags:helpDoc url="ObjectionDetails.html"></apptags:helpDoc>
			<div class="additional-btn">
				
			</div>
		</div>

		<div class="widget-content padding">

			<form:form method="POST" action="ObjectionDetails.html"
				class="form-horizontal" id="rtiObjectionSummaryForm"
				name="rtiObjectionSummaryForm">
				<div class="compalint-error-div">
					<jsp:include page="/jsp/tiles/validationerror.jsp" />
					<div
						class="warning-div error-div alert alert-danger alert-dismissible"
						id="errorDiv"></div>
				</div>

				<div class="panel-group accordion-toggle"
					id="accordion_single_collapse">
					<div class="panel panel-default">
						<div id="a1" class="panel-collapse collapse in">
							<div class="panel-body">



							<div class="form-group">
								
							<label class="col-sm-2 control-label required-control" for="objectionDeptId"><spring:message code="obj.dept" text="Department"/></label>
								<div class="col-sm-4">
								<form:select
											onchange="getObjectionServiceByDept()" class="form-control mandColorClass" disabled="true" path="objectionDetailsDto.objectionDeptId" id="objectionDeptId" data-rule-required="true">
												<form:option value="">
													<spring:message code="obj.selDepartment" text="Select Department"/>
												</form:option>
												<c:forEach items="${command.departments}"
													var="lookUp">
													<form:option value="${lookUp.lookUpId}" 
														code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
												</c:forEach>
									</form:select>
								
								</div>
								
								<%-- 	<apptags:select labelCode="obj.objDept"
										items="${command.departments}" path=""
										selectOptionLabelCode="applicantinfo.label.select"
										isMandatory="true" showAll="false" isLookUpItem="true" changeHandler="getObjectionServiceByDept()"></apptags:select> --%>

									<label class="col-sm-2 control-label required-control"
										for="objtype"><spring:message code="obj.objectiontype" /></label>
									<%-- <c:set var="baseLookupCode" value="OBJ" /> --%>
									<apptags:lookupField
										items="${command.serviceList}" disabled="true"
										path="objectionDetailsDto.serviceId" cssClass="form-control"
										hasChildLookup="false" hasId="true" showAll="false"
										selectOptionLabelCode="applicantinfo.label.select"
										isMandatory="true" showOnlyLabel="obj.title" />
								</div>
								
								<div id="objectionReferenceNumber">
								</div>
															
							</div>
						</div>
					</div>
					
					<div class="form-group">
						<label class="col-sm-2 control-label" 
							for="refNo"><!-- Property No/RTI No/Trade License No --><spring:message code="obj.ReferenceNo"/></label>
						<div class="col-sm-4">
							<form:input type="dept" class="form-control mandColorClass" id="refNo" path="" maxlength="15"
							
								data-rule-required="true"></form:input>
						</div>
							<label class="col-sm-2 control-label" 
							for="refNo"><!-- Property No/RTI No/Trade License No -->Objection No</label>
							<div class="col-sm-4">
							<form:input type="dept" class="form-control mandColorClass" id="objectionNumber"
								path="" maxlength="20"
								data-rule-required="true"></form:input>
						</div>
						
					</div>
					<div class="form-group">
							<label class="col-sm-10 text-red"><spring:message code="obj.note"/></label>
					</div>
					
					<div class="text-center clear padding-10">
						<input type="button" class="button-input btn btn-blue-2"
							id="objDetailSearch" value="<spring:message code="rti.search" />"
							onclick="" />

						<button type="Reset" class="btn btn-warning" id="resetform"
							onclick="resetObjectionSummaryForm(this)">
							<spring:message code="rti.reset" />
						</button>

						<input type="button" class="btn btn-success btn-submit" id="add"
							value="<spring:message code="rti.ChargeMaster.Add" />"
							onclick="addObjectionEntryForm(this);" />

					</div>
				</div>
				
				
				<div class="table-responsive clear">	
					<table class="table table-striped table-bordered" id="datatables">
					<thead>
					<tr>
					<td width="15%" align="center"><spring:message code="obj.ObjectionNo" text="Objection No"/></td>
					<td width="10%" align="center"><spring:message code="obj.ObjectionDate" text="Objection Date"/></td>
					<td width="20%" align="center"><spring:message code="obj.ownername" text="Owner Name"/></td>
					<td width="10%" align="center">Reference No.</td>
					<td width="15%" align="center">Bill no.</td>
					<td width="15%" align="center">Supplementry bill No</td>
					<td width="5%" align="center"><spring:message code="obj.hearingAction" text="Hearing Action"/></td>
					</tr>
					</thead>
					<tbody>

					</tbody>
					</table>
				</div>

			</form:form>
		</div>
	</div>
</div>

