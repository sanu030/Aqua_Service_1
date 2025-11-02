<!-- Start JSP Necessary Tags -->
<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%
	response.setContentType("text/html; charset=utf-8");
%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<script type="text/javascript" src="js/water/activeUserList.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<apptags:breadcrumb></apptags:breadcrumb>
<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>
				<spring:message code="Active.User.List.Report" text="Active User List Report" />
			</h2>
		</div>
		<div class="widget-content padding">
			<div class="mand-label clearfix">
				<span><spring:message code="" text="" /> <i class="text-red-1"></i> <spring:message code="water.report.mandatory" text="" /></span>
			</div>
			<form:form action="ActiveUserList.html" cssClass="form-horizontal" id="activeUserListReport">

				<jsp:include page="/jsp/tiles/validationerror.jsp" />

				<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv"></div>

				<div class="form-group">
					<label class="col-sm-2 control-label"><spring:message code='' text="Select" /></label>
					<div class="col-sm-4 radio">
						<label> <form:radiobutton path="reportType" value="AU" id="activeUser" name="ActiveUser" onclick="hideShowDetails()"/> <spring:message code='' text="Active User" /></label> 
						<label> <form:radiobutton path="reportType" value="UF" id="userForm" name="UserForm" onclick="hideShowDetails()"/> <spring:message code='' text="User Form Download" /></label>
					</div>
				</div>

				<div class="form-group showWard">
					<apptags:select labelCode="Ward" isMandatory="true" items="${command.location}" path="locationId" selectOptionLabelCode="select" isLookUpItem="true" showAll="true" cssClass="form-control"></apptags:select>
				</div>
	
				<div class="padding-top-10 text-center hideShowButton">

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
