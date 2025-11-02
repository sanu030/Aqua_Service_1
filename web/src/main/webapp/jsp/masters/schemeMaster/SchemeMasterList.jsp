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
<script type="text/javascript" src="js/masters/schemeMaster/schemeMaster.js"></script>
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
				<b>Scheme Master</b>
			</h2>
<%-- 			<apptags:helpDoc url="ObjectionDetails.html"></apptags:helpDoc>
 --%>			<div class="additional-btn">
				
			</div>
		</div>

		<div class="widget-content padding">

			<form:form method="POST" action="SchemeMasterCommon.html"
				class="form-horizontal" id="schemeMasterList"
				name="schemeMasterList">
				<div class="compalint-error-div">
					<jsp:include page="/jsp/tiles/validationerror.jsp" />
					<div
						class="warning-div error-div alert alert-danger alert-dismissible"
						id="errorDiv"></div>
				</div>

	<!-- 			<div class="panel-group accordion-toggle"
					id="accordion_single_collapse">
					<div class="panel panel-default">
						<div id="a1" class="panel-collapse collapse in">
							<div class="panel-body">
								
								<div id="objectionReferenceNumber">
								</div>
															
							</div>
						</div>
					</div> -->
					
<%-- 					<div class="form-group">
						<label class="col-sm-2 control-label" 
							for="refNo"><!-- Property No/RTI No/Trade License No --><spring:message code="obj.ReferenceNo"/></label>
						<div class="col-sm-4">
							<form:input type="dept" class="form-control mandColorClass" id="refNo" path=""
							
								data-rule-required="true"></form:input>
						</div>
							<label class="col-sm-2 control-label" 
							for="refNo"><!-- Property No/RTI No/Trade License No -->Objection No</label>
							<div class="col-sm-4">
							<form:input type="dept" class="form-control mandColorClass" id="objectionNumber"
								path="" 
								data-rule-required="true"></form:input>
						</div>
						
					</div> --%>
					
					<div class="text-center clear padding-10">
			<%-- 			<input type="button" class="button-input btn btn-blue-2"
							id="objDetailSearch" value="<spring:message code="rti.search" />"
							onclick="" />

						<button type="Reset" class="btn btn-warning" id="resetform"
							onclick="resetObjectionSummaryForm(this)">
							<spring:message code="rti.reset" />
						</button> --%>

						<input type="button" class="btn btn-success btn-submit" id="add"
							value="<spring:message code="rti.ChargeMaster.Add" />"
							onclick="addScheme();" />

					</div>
				<!-- </div> -->
				
				
				<div class="table-responsive clear">	
					<table class="table table-striped table-bordered" id="datatables">
					<thead>
					<tr>
					<td width="10%" align="center">Scheme Code</td>
					<td width="10%" align="center">Scheme From date</td>
					<td width="20%" align="center">Scheme To Date</td>
					<td width="20%" align="center">Scheme Description</td>
					<td width="5%" align="center"><spring:message code="obj.hearingAction" text="Hearing Action"/></td>
					</tr>
					</thead>
					<tbody>
					<c:forEach items="${command.schemeMasterDtoList}" var="scheme">
					<tr>
					<td align="center">${scheme.schemeCode}</td>
					<td align="center">${scheme.fromDate}</td>
					<td align="center">${scheme.toDate}</td>
					<td align="center">${scheme.description}</td>
					<td>
					<button type="button"  class="btn btn-blue-2 btn-sm"  onClick="viewSchemeDetail(${scheme.schemeMasId})" title="View"><i class="fa fa-eye"></i></button>
					<button type="button"  class="btn btn-warning btn-sm" onClick="EditSchemeDetail(${scheme.schemeMasId})" title="Edit"><i class="fa fa-pencil"></i></button>
						
					</td>
					</tr>				
					</c:forEach>
					</tbody>
					</table>
				</div>

			</form:form>
		</div>
	</div>
</div>

