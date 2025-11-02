<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<%
    response.setContentType("text/html; charset=utf-8");
%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<jsp:useBean id="date" class="java.util.Date" scope="request" />
<script type="text/javascript" src="js/water/Reports/groupWiseRecovery.js"></script>

<apptags:breadcrumb></apptags:breadcrumb>
<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>
			<!-- 	<script type="text/javascript">					
					if (window.location.href.includes("OutstandingReport.html")) {
						//Outstanding Report
									getLocalMessage('report.previous.current.collection.report');
					} else {
						//Group Wise Recovery Report
						getLocalMessage('report.groupwise');
					}
				</script> -->
				<spring:message code="" text="Reports" />
				<%-- <spring:message code="report.previous.current.collection.report" text="Previous Current Collection Report" /> --%>
			</h2>
		</div>
		<div class="widget-content padding">
			<form:form action="GroupWiseRecoveryReport.html" method="get" class="form-horizontal ng-pristine ng-valid" commandName="command">
				<jsp:include page="/jsp/tiles/validationerror.jsp" />
				<div class="error-div alert alert-danger alert-dismissible" id="errorDivId" style="display: none;">
					<button type="button" class="close" onclick="closeOutErrBox()" aria-label="Close">
						<span aria-hidden="true">&times;</span>
					</button>
					<span id="errorId"></span>
				</div>
				<div class="panel panel-default">
					<div id="a0" class="panel-collapse collapse in">
						<div class="panel-body">
							<div class="form-group report">
								<label class="col-sm-2 control-label required-control"><spring:message code="report.reportType" text="Report Type" /></label>
								<div class="col-sm-4">
									<form:select path="reportDto.reportType" class="form-control mandColorClass" label="Select" id="reportType" onChange="showWard()" >
										<form:option value="">
											<spring:message code="water.select" text="Select" />
										</form:option>
										<form:option value="GCTW" cssClass="groupwise">
											<spring:message code="report.GCTW" text="Group-Category Wise Recovery" />
										</form:option>
										<form:option value="GCDW" cssClass="groupwise">
											<spring:message code="report.GCDW" text="Group-Code Wise Recovery" />
										</form:option>
										<form:option value="RCWR" cssClass="groupwise">
											<spring:message code="report.RCWR" text="Rate-Charge Wise Recovery" />
										</form:option>
										<form:option value="SWC" cssClass="groupwise">
											<spring:message code="report.SWC" text="Section Wise Collection" />
										</form:option>
										
										
										
										<form:option value="AWCW" cssClass="outstanding">
											<spring:message code="" text="All Wards CDI Wise Monthly OutStanding" />
										</form:option>
										<form:option value="AWGC" cssClass="outstanding">
											<spring:message code="" text="All Wards Group Code Wise Monthly OutStanding" />
										</form:option>
										<form:option value="AWSW" cssClass="outstanding">
											<spring:message code="" text="All Wards Section Wise Monthly OutStanding" />
										</form:option>
										<form:option value="WRWO" cssClass="outstanding">
											<spring:message code="" text="Ward Wise OutStanding" />
										</form:option>
									</form:select>
								</div>
								
									<apptags:select labelCode="report.ward" isMandatory="true" items="${command.locationList}" path="reportDto.locId" selectOptionLabelCode="select" isLookUpItem="true" cssClass="form-control" showAll="true"></apptags:select>
							</div>	
							
                             <div class="form-group" id="finYear">
								<label class="col-sm-2 control-label required-control fYear"> <spring:message code="account.budgetopenmaster.financialyear" text=""></spring:message>
								</label>
								<div class="col-sm-4 fYear">
									<form:select id="faYearid" path="reportDto.faYearid" cssClass="form-control " maxLength="200">
										<form:option value="">
											<spring:message code="water.select" text="Select" />
										</form:option>
										<c:forEach items="${command.financialYear}" varStatus="status" var="financeMap">
											<form:option value="${financeMap.id}" code="${financeMap.text}">${financeMap.text}</form:option>
										</c:forEach>
									</form:select>
								</div>

							</div>
							
							
							
							<div class="form-group ftdate">
								<apptags:date fieldclass="datepicker" labelCode="From Date" datePath="reportDto.fromDate" isMandatory="true" cssClass="custDate mandColorClass">
								</apptags:date>
								<apptags:date fieldclass="datepicker" labelCode="To Date" datePath="reportDto.toDate" isMandatory="true" cssClass="custDate mandColorClass">
								</apptags:date>
							</div>
							<div class="form-group month">

								<label class="control-label col-sm-2 required-control" for="Year"><spring:message code="swm.month" text="Month"></spring:message></label>
								<c:set var="baseLookupCode" value="MON" />
								<apptags:lookupField items="${command.getLevelData(baseLookupCode)}" path="reportDto.month" cssClass="form-control required-control" isMandatory="true"
									selectOptionLabelCode="selectdropdown" hasId="true"

								/>

							</div>
						</div>
					</div>
				</div>
				<div class="text-center padding-top-10">
					<button type="button" class="btn btn-success groupwise" onClick="groupWiseRecoveryReportPrint('GroupWiseRecoveryReport.html','getGroupWiseRecoveryReport')" data-original-title="View">
						<spring:message code="solid.waste.print" text="Print"></spring:message>
					</button>
					<button type="button" class="btn btn-success outstanding" onClick="outStandingReportPrint('OutstandingReport.html','getWardWiseOutStandingReport')" data-original-title="View">
						<spring:message code="solid.waste.print" text="Print"></spring:message>
					</button>
					<button type="Reset" class="btn btn-warning" onclick="resetTrip()">
						<spring:message code="solid.waste.reset" text="Reset" />
					</button>
					<apptags:backButton url="AdminHome.html"></apptags:backButton>
				</div>
			</form:form>
		</div>
	</div>
</div>