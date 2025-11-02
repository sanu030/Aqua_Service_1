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
<script type="text/javascript"
	src="js/water/binderwiseAndWardwiseReport.js"></script>
<ol class="breadcrumb">
	<li><a href="../index.html"><span class="hide">Home</span><strong
			class="fa fa-home"></strong></a></li>
	<li><spring:message code="water.form.field.service" /></li>
	<li><spring:message code="binderAndWardwise.header" /></li>
</ol>
<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>
				<spring:message code="binderAndWardwise.header" />
			</h2>
		</div>
		<div class="widget-content padding">
			<form:form action="BinderwiseAndWardwiseMeterReport.html"
				method="get" class="form-horizontal ng-pristine ng-valid"
				commandName="command">
				<jsp:include page="/jsp/tiles/validationerror.jsp" />
				<div class="error-div alert alert-danger alert-dismissible"
					id="errorDivId" style="display: none;">
					<button type="button" class="close" onclick="closeOutErrBox()"
						aria-label="Close">
						<span aria-hidden="true">&times;</span>
					</button>
					<span id="errorId"></span>
				</div>
				<div class="panel panel-default">
					<div id="a0" class="panel-collapse collapse in">
						<div class="panel-body">
							<div class="form-group">
								<label class="col-sm-2 control-label required-control">Report
									Type</label>
								<div class="col-sm-4">
									<form:select path="binderAndWardReportDTO.reportType"
										class="form-control mandColorClass" label="Select"
										id="reportType" onchange="showWard()">
										<form:option value="">Select</form:option>
										<form:option value="BMCR">Binder Wise Meter Care Report</form:option>
										<form:option value="WAMCR">Ward Wise AMR Meter Care Report</form:option>
										<form:option value="ACMCR"> All CCN Meter Care Report</form:option>
										<%-- <form:option value="RJXBILL">Rejection Bills</form:option>
										<form:option value="EXPBILL">Exception Bills Report</form:option>
										<form:option value="BRRFYC">Bill Register Report FY_Cycle</form:option>
										<form:option value="AQC">AQ-1 Consumption</form:option> --%>

									</form:select>
								</div>
								<div id="ward1">
									<apptags:select labelCode="Ward" isMandatory="true"
										items="${command.location}"
										path="binderAndWardReportDTO.locId"
										selectOptionLabelCode="select" isLookUpItem="true"
										cssClass="form-control"></apptags:select>
								</div>

							</div>
							<div id="showDiv">
								<div class="form-group">
									<apptags:date fieldclass="datepicker" labelCode="From Date"
										datePath="binderAndWardReportDTO.fromDate" isMandatory="true"
										cssClass="custDate mandColorClass">
									</apptags:date>
									<apptags:date fieldclass="datepicker" labelCode="To Date"
										datePath="binderAndWardReportDTO.toDate" isMandatory="true"
										cssClass="custDate mandColorClass">
									</apptags:date>
								</div>
							</div>
							<div id="showDiv1">
								<div class="form-group">
									<label class="col-sm-2 control-label required-control">Bill
										Approval</label>
									<div class="col-sm-4">
										<form:select path="binderAndWardReportDTO.billApproved"
											class="form-control mandColorClass" label="Select"
											id="billApproved">
											<form:option value="">Select</form:option>
											<form:option value="Y">Yes</form:option>
											<form:option value="N">No</form:option>
										</form:select>
									</div>
								</div>
							</div>

							<div id="showDiv2">
								<div class="form-group">
									<label class="col-sm-2 control-label required-control">Select
										Cycle</label>
									<div class="col-sm-4">
										<form:select id="cycleId" path="binderAndWardReportDTO.cycle"
											cssClass="form-control " maxLength="200">
											<form:option value="">Select</form:option>
											<c:forEach items="${command.cycleDisplayList}"
												varStatus="status" var="cycleDisplayList">
												<form:option value="${cycleDisplayList}">${cycleDisplayList}</form:option>
											</c:forEach>
										</form:select>
									</div>

									<%-- 									<label class="col-sm-2 control-label required-control">
										<spring:message code="account.budgetopenmaster.financialyear"
											text=""></spring:message>
									</label>

									<div class="col-sm-4 ">
										<form:select id="faYearid"
											path="binderAndWardReportDTO.faYearid"
											cssClass="form-control " maxLength="200">
											<form:option value="">Select</form:option>
											<c:forEach items="${command.finacialMap}" varStatus="status"
												var="financeMap">
												<form:option value="${financeMap.key}"
													code="${financeMap.key}">${financeMap.value}</form:option>
											</c:forEach>
										</form:select>

									</div> --%>

									<label class="control-label col-sm-2"><spring:message
											code="water.finYear" /><span class="mand">*</span></label>
									<div class="col-sm-4 ">
										<form:select path="binderAndWardReportDTO.faYearid"
											cssClass="form-control chosen-select-no-results"
											class="form-control mandColorClass" id="finYear"
											data-rule-required="true">
											<form:option value="">Select</form:option>
											<c:forEach items="${command.financialYrList}" var="lookUp">
												<form:option value="${lookUp.id}">${lookUp.text}</form:option>
											</c:forEach>
										</form:select>

									</div>
								</div>
								<div id="aq1">
									<div class="form-group">
										<label class="control-label col-sm-2"><spring:message
												code="" text="Frequency" /><span class="mand">*</span></label>
										<div class="col-sm-4">
											<c:set var="baseLookupCode" value="FEQ" />
											<form:select path="binderAndWardReportDTO.frquency"
												onchange="getFreqTypeData()"
												class="form-control mandColorClass" id="freqType"
												data-rule-required="true">
												<form:option value="">
													Select
												</form:option>
												<c:forEach items="${command.getLevelData(baseLookupCode)}"
													var="lookUp">
													<form:option value="${lookUp.lookUpId}"
														code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
												</c:forEach>
											</form:select>
										</div>
										<label class="control-label col-sm-2"><spring:message
												code="water.cycle" /><span class="mand">*</span></label>
										<div class="col-sm-4">
											<form:select path="binderAndWardReportDTO.cycleId"
												class="form-control mandColorClass" id="cycleType"
												data-rule-required="true">
												<form:option value="">
													Select
												</form:option>
												<c:forEach items="${command.mrCycle}" var="lookUp">
													<form:option value="${lookUp.lookUpId}">${lookUp.lookUpDesc}</form:option>
												</c:forEach>
											</form:select>
										</div>
									</div>

									<div class="form-group">
										<label class="col-sm-2 control-label required-control">
											<spring:message code="account.budgetopenmaster.financialyear"
												text=""></spring:message>
										</label>
										<div class="col-sm-4 ">
											<form:select id="faYearids"
												path="binderAndWardReportDTO.faYearid"
												cssClass="form-control " maxLength="200">
												<form:option value="">Select</form:option>
												<c:forEach items="${command.finacialMap}" varStatus="status"
													var="financeMap">
													<form:option value="${financeMap.key}"
														code="${financeMap.key}">${financeMap.value}</form:option>
												</c:forEach>
											</form:select>

										</div>
										<label class="col-sm-2 control-label"><spring:message
												code="water.connectiondetails.binderNumber" /></label>
										<div class="col-sm-4">
											<form:input type="text" class="form-control"
												path="binderAndWardReportDTO.binderNumber" id="binderNumber"></form:input>
										</div>
									</div>
								</div>

							</div>


						</div>
					</div>
					<div class="text-center padding-top-10">
						<button type="button" class="btn btn-success" id = "search"
							onClick="getBinderwiseAndWardwiseMeterReport(this)"
							data-original-title="View">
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