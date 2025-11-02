<!-- Start JSP Necessary Tags -->
<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>

<script type="text/javascript" src="js/water/auditTrail.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>

<%
	response.setContentType("text/html; charset=utf-8");
%>

<apptags:breadcrumb></apptags:breadcrumb>
<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>
				<spring:message code="Water.Audit.Trail.Report" text="Audit Trail Report" />
			</h2>
		</div>
		<div class="widget-content padding">
			<div class="mand-label clearfix">
				<span><spring:message code="" text="" /> <i class="text-red-1"></i> <spring:message code="water.report.mandatory" text="" /></span>
			</div>
			<form:form action="AuditTrail.html" cssClass="form-horizontal" id="auditTrail">


				<jsp:include page="/jsp/tiles/validationerror.jsp" />

				<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv"></div>



				<div class="form-group">
					<label class="col-sm-2 control-label required-control"><spring:message code="water.ConnectionNo"></spring:message></label>
					<div class="col-sm-4">
						<form:input path="connectionNo" type="text" class="form-control" id="connectionNo" maxlength="10"></form:input>
					</div>

					<label class="col-sm-2 control-label required-control"><spring:message code="" text="Report Type"></spring:message></label>

					<div class="col-sm-4 ">
						<form:select path="" cssClass="form-control" class="form-control mandColorClass" id="reportType">
							<form:option value="">Select</form:option>
							<form:option value="ECD">Edit Consumer Details</form:option>
							<form:option value="ECND">Edit Connection Details</form:option>
							<form:option value="ECS">Edit CCN Status</form:option>
							<form:option value="ARCL">Add and Remove CCN Link</form:option>
							<form:option value="ECV">Edit C10 Value</form:option>
						</form:select>
					</div>
				</div>
				<div class="padding-top-10 text-center">

					<button type="button" id="search" class="btn btn-success" onclick="searchForm(this)">
						<i class="fa fa-search"></i>
						<spring:message code="water.plumberLicense.print" />
					</button>

					<button type="Reset" class="btn btn-warning" id="resetform">
						<spring:message code="water.btn.reset" />
					</button>

				</div>

			</form:form>
		</div>
	</div>
</div>
