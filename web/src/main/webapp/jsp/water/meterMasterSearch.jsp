<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/water/meterMasterSearch.js"></script>
<link href="assets/libs/jquery-datatables/css/dataTables.bootstrap.css" rel="stylesheet" type="text/css">
<script src="assets/libs/jquery-datatables/js/jquery.dataTables.min.js"></script>
<script src="assets/libs/jquery-datatables/js/dataTables.bootstrap.js"></script>
<ol class="breadcrumb">
	<li><a href="../index.html"><span class="hide">Home</span><strong class="fa fa-home"></strong></a></li>
	<li><spring:message code="water.form.field.service" /></li>
	<li><spring:message code="water.meterMasterSearch.header" text="Meter Master Search" /></li>
</ol>
<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>
				<spring:message code="water.meterMasterSearch.header" text="Meter Master Search" />
			</h2>
			<div class="additional-btn">
				<a href="#" data-toggle="tooltip" data-original-title="Help"><strong class="fa fa-question-circle fa-lg"></strong><span class="hide"><spring:message code="water.Help" /></span></a>
			</div>
		</div>

		<div class="widget-content padding">
			<div class="mand-label clearfix">
				<span><spring:message code="water.fieldwith" /><i class="text-red-1">*</i> <spring:message code="water.ismandtry" /> </span>
			</div>
			<jsp:include page="/jsp/tiles/validationerror.jsp" />


			<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDivId" style="display: none;">
				<button type="button" class="close" onclick="closeOutErrBox()" aria-label="Close">
					<span aria-hidden="true">&times;</span>
				</button>
			</div>
			<form:form action="MeterMasterSearch.html" method="get" class="form-horizontal">
				<h4>
					<spring:message code="water.meterMasterSearch.header" text="Meter Master Search"></spring:message>
				</h4>
				<div class="form-group">
					<apptags:input labelCode="helpdesk.meter.detail.meternumber" path="meterDto.meterNumber" isReadonly="false" isMandatory="true" cssClass="" maxlegnth="12"></apptags:input>
					<div class="col-sm-4">
						<button type="button" class="btn btn-primary" id="search" onclick="getMeterDetails(this)">
							<i class="fa fa-search padding-right-5" aria-hidden="true"></i>
							<spring:message code="permanent.cutoff.getdetails"></spring:message>
						</button>
					</div>
				</div>

			</form:form>
		</div>
		<div class="widget-content padding">
			<form:form action="MeterMasterSearch.html" method="post" class="form-horizontal" name="" id="">
				<div class="table-responsive clear">
					<div class="panel-body">
						<table class="table table-striped table-bordered" id="meterDetailsTable">
							<c:if test="${not empty command.meterDetailsDto}">
								<thead>
									<tr>
										<td align="center"><spring:message code="helpdesk.meter.size" text="" /></td>
										<td align="center"><spring:message code="helpdesk.meter.detail.meternumber" text="" /></td>
										<td align="center"><spring:message code="helpdesk.meter.detail.mmake.code" text="" /></td>
										<td align="center"><spring:message code="helpdesk.meter.ownership" text="" /></td>
										<td align="center"><spring:message code="water.refundAdjustment.ccn" text="" /></td>
									</tr>
								</thead>
							</c:if>
							<tbody>
								<c:if test="${not empty command.meterDetailsDto}">
									<c:forEach items="${command.meterDetailsDto}" var="meterDetailsDto" varStatus="status">
										<tr>
											<td align="center">${meterDetailsDto.meterSize}</td>
											<td align="center">${meterDetailsDto.meterNumber}</td>
											<td align="center">${meterDetailsDto.meterMake}</td>
											<td align="center">${meterDetailsDto.owner}</td>
											<td align="center">${meterDetailsDto.csCcn}</td>
										</tr>
									</c:forEach>
								</c:if>
							</tbody>
						</table>
					</div>
				</div>
			</form:form>
		</div>
	</div>
</div>

