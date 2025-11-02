<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/file-upload.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/water/posActiveCRC.js"></script>
<style>
#crcDetails input[type="text"], #crcDetails input[type="checkbox"] {
	margin: 0 auto;
	display: block;
	text-align: center;
}
</style>

<apptags:breadcrumb></apptags:breadcrumb>
<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>Active Cash Receiving Clerk List</h2>
		</div>
		<div class="widget-content padding">
			<div class="error-div alert alert-danger alert-dismissible" id="errorDivId" style="display: none;">
				<button type="button" class="close" onclick="closeOutErrBox()" aria-label="Close"><span aria-hidden="true">&times;</span></button>
			</div>
			<form:form action="POSCRCList.html" commandName="command" class="form-horizontal form" method="post" name="POSCRCList" id="POSCRCList">
				<div class="table-responsive">
					<table class="table table-bordered table-condensed table-bordered" id="crcDetails">
						<thead>
							<tr>
								<th><spring:message code="" text="Employee Code" /></th>
								<th><spring:message code="" text="Employee First Name" /></th>
								<th><spring:message code="" text="Employee Last Name" /></th>
								<th><spring:message code="" text="Employee User Name" /></th>
								<th><spring:message code="" text="Counter Assign" /></th>
								<th><spring:message code="" text="Pos Machine Device ID" /></th>
								<th><spring:message code="" text="Update" /></th>
							</tr>
						</thead>
						<tbody>
							<c:forEach var="emp" items="${command.empList}" varStatus="status">
								<tr>
								    <td><form:input path="empList[${status.index}].employeeNo" disabled="true" /></td>
								    <td><form:input path="empList[${status.index}].empname" disabled="true" /></td>
								    <td><form:input path="empList[${status.index}].empLName" disabled="true" /></td>
								    <td><form:input path="empList[${status.index}].emploginname" disabled="true" /></td>
								    <td><form:input path="empList[${status.index}].statusIS" disabled="true" /></td>
								    <td><form:input path="empList[${status.index}].emppayrollnumber" class="form-control hasNumber" /></td>
								    <td><form:checkbox path="selectedList[${status.index}]" /></td>
								</tr>
							</c:forEach>
						</tbody>
					</table>
				</div>

				<div class="text-center padding-top-10">
					<button type="button" class="btn btn-success" onclick="saveCRCData(this)">
						<spring:message code="water.btn.submit" text="Submit"/>
					</button>
					<button type="button" class="btn btn-danger" onclick="window.location.href='AdminHome.html'">
						<spring:message code="water.btn.back" text="Back" />
					</button>
				</div>
			</form:form>
		</div>
	</div>
</div>