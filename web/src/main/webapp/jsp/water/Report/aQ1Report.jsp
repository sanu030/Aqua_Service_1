<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/water/aQ1Report.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>

<%
	response.setContentType("text/html; charset=utf-8");
%>

<apptags:breadcrumb></apptags:breadcrumb>
<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>
				<spring:message code="billReport.header" />
			</h2>
		</div>
		<div class="widget-content padding">
		<div class="mand-label clearfix">
				<span><spring:message code="" text="" /> <i
					class="text-red-1"></i> <spring:message
						code="water.report.mandatory" text="" /></span>
			</div>
				
				<form:form action="Aq1Report.html" cssClass="form-horizontal" id="pendingBills">
				
				<div
					class="warning-div error-div alert alert-danger alert-dismissible"
					id="errorDiv"></div>
				
				
							<div class="form-group">
								
								<div id="ward1">
									<apptags:select labelCode="Ward" isMandatory="true"
										items="${command.location}"
										path="binderAndWardReportDTO.locId"
										selectOptionLabelCode="select" isLookUpItem="true"
										cssClass="form-control"></apptags:select>
								</div>

							</div>
							<div class="form-group finYears" >
									<label class="col-sm-2 control-label required-control">
										<spring:message code="account.budgetopenmaster.financialyear"
											text=""></spring:message>
									</label>
									<div class="col-sm-4 ">
										<form:select path="binderAndWardReportDTO.faYearid"
											cssClass="form-control chosen-select-no-results"
											class="form-control mandColorClass" id="finYear"
											data-rule-required="true">
											<form:option value="">Select</form:option>
											<c:forEach items="${command.financialYrList}" var="lookUp">
												<form:option value="${lookUp.id}" code="${lookUp.text}">${lookUp.text}</form:option>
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
										<form:select path="binderAndWardReportDTO.cycleId" class="form-control mandColorClass" id="cycleType" data-rule-required="true">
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
									<label class="col-sm-2 control-label"><spring:message
											code="water.connectiondetails.binderNumber" /></label>
									<div class="col-sm-4">
										<form:input type="text" class="form-control hasNumber"
											path="binderAndWardReportDTO.binderNumber" id="binderNumber" ></form:input>
									</div>
								</div>
							</div>
							<%-- <div class="form-group finYears">
									<label class="col-sm-2 control-label required-control">
										<spring:message code="account.budgetopenmaster.financialyear"
											text=""></spring:message>
									</label>
									<div class="col-sm-4 ">
										<form:select path="binderAndWardReportDTO.faYearid"
											cssClass="form-control chosen-select-no-results"
											class="form-control mandColorClass" id="finYear"
											data-rule-required="true">
											<form:option value="">Select</form:option>
											<c:forEach items="${command.financialYrList}" var="lookUp">
												<form:option value="${lookUp.id}" code="${lookUp.text}">${lookUp.text}</form:option>
											</c:forEach>
										</form:select>

									</div>
								</div> --%>
							

						

					
				<div class="text-center padding-top-10">
					<button type="button" id="search" class="btn btn-success"
						onClick="billReport(this)" >
						<i class="fa fa-search"></i>
						<spring:message code="solid.waste.print" text="Print"></spring:message>
					</button>
					<button type="Reset" class="btn btn-warning" >
						<spring:message code="solid.waste.reset" text="Reset" />
					</button>
					
				</div>
			</form:form>
		</div>
	</div>
</div>
	