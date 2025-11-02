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

<script type="text/javascript"
	src="js/water/meterCutRestorationReport.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>





<%
	response.setContentType("text/html; charset=utf-8");
%>

<apptags:breadcrumb></apptags:breadcrumb>
<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>
				<spring:message code="Water.Meter.Cut.Restoration.Report"
					text="Meter Cut Restoration Report" />
			</h2>
		</div>
		<div class="widget-content padding">
			<div class="mand-label clearfix">
				<span><spring:message code="" text="" /> <i
					class="text-red-1"></i> <spring:message
						code="water.report.mandatory" text="" /></span>
			</div>
			<form:form action="MeterCutRestorationReport.html" cssClass="form-horizontal" id="meterCutRestorationReport">

				<div
					class="warning-div error-div alert alert-danger alert-dismissible"
					id="errorDiv"></div>

				<div class="form-group">
				
				 <label class="col-sm-2 control-label required-control"><spring:message code="report.reportType" text="Report Type"/></label>
                       
                       <div class="col-sm-4">
                         <form:select path="reportType" class="form-control mandColorClass" label="Select" id="reportType">
                           <form:option value=""> <spring:message code="water.select" text="Select"/> </form:option>
                            <form:option value="MC"><spring:message code="report.Cut" text="List of Meter Cut"/></form:option>
                            <form:option value="MR"><spring:message code="report.Restore" text="List of Meter Restoration"/></form:option>
                            <form:option value="MCR"><spring:message code="report.CutRestore" text="List of Meter Cut Restoration"/></form:option>
                         </form:select>
                       </div>
				
				<label class="col-sm-2 control-label required-control"><spring:message
							code="Ward" text="ward " /></label>
					<div class="col-sm-4">
						<form:select path="locationId" class="form-control mandColorClass"
							id="locationId" data-rule-required="true" onchange="getBinderData()" >
							<form:option value="" >Select</form:option>
							<c:forEach items="${command.location}" var="lookUp">
								<form:option value="${lookUp.lookUpId}">${lookUp.lookUpDesc}</form:option>
							</c:forEach>
						</form:select>
					</div>
			</div>
					
				
					
					<div class="form-group">
					
					<label class="col-sm-2 control-label"><spring:message code="water.connectiondetails.binderNumber" /></label>
					<div class="col-sm-4 ">
										<form:select path="binderId"
											cssClass="form-control chosen-select-no-results"
											class="form-control mandColorClass" id="binderId"
											data-rule-required="true" onChange="" >
											<form:option value="">Select</form:option>
											
											<c:forEach items="${command.binderList}" var="lookUp">
								
												<form:option value="${lookUp.lookUpId}">${lookUp.lookUpCode}</form:option>
											</c:forEach>
										</form:select>
					</div>
					
					
				</div>
				
				
				<div class="form-group">
					<label class="col-sm-2 control-label required-control"><spring:message
							code="water.report.fromdate" /></label>
					<div class="col-sm-4">
						<div class="input-group">
							<form:input path="toDate" id="csFromdt"
								class="form-control mandColorClass datepicker dateValidation "
								value="" readonly="true" data-rule-required="true"
								maxLength="10" />
							<label class="input-group-addon" for="csFromdt"><i
								class="fa fa-calendar"></i><span class="hide"> <spring:message
										code="" text="icon" /></span><input type="hidden" id=csFromdt></label>
						</div>
					</div>

					<label class="col-sm-2 control-label required-control"><spring:message
							code="water.report.todate" /></label>
					<div class="col-sm-4">
						<div class="input-group">
							<form:input path="fromDate" id="csTodt"
								class="form-control mandColorClass datepicker dateValidation "
								value="" readonly="true" data-rule-required="true"
								maxLength="10" />
							<label class="input-group-addon" for="csTodt"><i
								class="fa fa-calendar"></i><span class="hide"> <spring:message
										code="" text="icon" /></span><input type="hidden" id=csTodt></label>

						</div>
					</div>
				</div>	
				
				
			 <div class="padding-top-10 text-center">

					<button type="button" id="search" class="btn btn-success"
						onclick="searchForm(this)">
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
