<!-- Start JSP Necessary Tags -->
<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<script type="text/javascript" src="js/water/NewWaterApplicationStatusView.js"></script>
<link href="assets/libs/jquery-datatables/css/dataTables.bootstrap.css" rel="stylesheet" type="text/css">
<script src="assets/libs/jquery-datatables/js/jquery.dataTables.min.js"></script>
<script src="assets/libs/jquery-datatables/js/dataTables.bootstrap.js"></script>

<script type="text/javascript" src="js/mainet/validation.js"></script>
<!-- End JSP Necessary Tags -->
<apptags:breadcrumb></apptags:breadcrumb>
<!-- Start Content here -->
<div class="content">
	<!-- Start Main Page Heading -->
	<div class="widget">
		<div class="widget-header">
			<h2>
				<strong><spring:message code="" text="New Water Connection Status View" /></strong>
			</h2>
			<apptags:helpDoc url="NewWaterApplicationStatusView.html"></apptags:helpDoc>
		</div>
		<div class="widget-content padding">
			<!-- Start Form -->
			<form:form action="NewWaterApplicationStatusView.html" commandName="command" class="form-horizontal form" name="NewWaterApplicationStatusView" id="id_NewWaterApplicationStatusView">
				<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv" style="display: none;"></div>
				<!-- Start Validation include tag -->
				<jsp:include page="/jsp/tiles/validationerror.jsp" />
				<!-- End Validation include tag -->
				
				
				<div class="form-group">
					<label class="col-sm-2 control-label "><spring:message code="" text="Application/Reference Number" /></label>
					<div class="col-sm-4 ">
						<form:input path="" cssClass="form-control" id="refNumber" readonly="" disabled="" maxlength="50"/>
					</div>
				</div>

				<div class="text-center padding-bottom-10">
					<button type="button" class="btn btn-success searchData" onclick="searchResult('NewWaterApplicationStatusView.html','viewHistoryDetails')">
						<i class="fa fa-search"></i>
						<spring:message code="master.search" text="Search" />
					</button>
					<input type="button" class="btn btn-warning" onclick="javascript:openRelatedForm('NewWaterApplicationStatusView.html');" value="<spring:message code="reset.msg" text="Reset"/>" id="cancelEdit" />				
				</div>
			</form:form>
		</div>
	</div>
</div>





