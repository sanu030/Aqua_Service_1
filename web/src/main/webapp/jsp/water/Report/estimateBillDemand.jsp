<!-- Start JSP Necessary Tags -->
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<script type="text/javascript" src="js/water/estimateBillDemand.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>





<%
	response.setContentType("text/html; charset=utf-8");
%>

<apptags:breadcrumb></apptags:breadcrumb>
<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>
				<spring:message code="Estimate.Bill.Demand.Report"
					text="Estimated Bill Demand Report " />
			</h2>
		</div>
		<div class="widget-content padding">
			<div class="mand-label clearfix">
				<span><spring:message code="" text="" /> <i
					class="text-red-1"></i> <spring:message
						code="water.report.mandatory" text="" /></span>
			</div>
			<form:form action="EstimateBillDemand.html"
				cssClass="form-horizontal" id="estimatebillDemand">

				<div
					class="warning-div error-div alert alert-danger alert-dismissible"
					id="errorDiv"></div>
					
					<div class="form-group" >
					<apptags:select labelCode="Ward" isMandatory="true" items="${command.location}" path="locationId" selectOptionLabelCode="select" isLookUpItem="true" cssClass="form-control"></apptags:select>
					
					<label class="control-label col-sm-2"><spring:message
											code="water.finYear" /><span class="mand">*</span></label>
									<div class="col-sm-4 ">
										<form:select path="faYearid"
											cssClass="form-control chosen-select-no-results"
											class="form-control mandColorClass" id="finYear"
											data-rule-required="true">
											<form:option value="">Select</form:option>
											<c:forEach items="${command.financialYrList}" var="lookUp">
												<form:option value="${lookUp.id}"  code="${lookUp.text}">${lookUp.text}</form:option>
											</c:forEach>
										</form:select>
									</div> 
				   </div> 	
				   <div>	
					<div class="form-group">
						<label class="control-label col-sm-2"><spring:message
											code="" text="Frequency" /><span class="mand">*</span></label>
									<div class="col-sm-4">
										<c:set var="baseLookupCode" value="FEQ" />
										<form:select path="binderAndWardReportDTO.frquency"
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
					</div>
					</div>

				
				<div class="padding-top-10 text-center">

					<button type="button" id="search" class="btn btn-success"
						onclick="billReport(this)">
						<i class="fa fa-search"></i>
						<spring:message code="water.plumberLicense.print" />
					</button>

					<button type="Reset" class="btn btn-warning" onclick="window.location.href='EstimateBillDemand.html'">
						<spring:message code="water.btn.reset" />
					</button>

				</div>

			</form:form>
		</div>
	</div>
</div>

