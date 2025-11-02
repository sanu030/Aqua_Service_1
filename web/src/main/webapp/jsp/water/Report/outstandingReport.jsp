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

<script type="text/javascript" src="js/water/outstandingReports.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>





<%
	response.setContentType("text/html; charset=utf-8");
%>

<apptags:breadcrumb></apptags:breadcrumb>
<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>
				<spring:message code="Outstanding.Report"
					text="Outstanding Report " />
			</h2>
		</div>
		<div class="widget-content padding">
			<div class="mand-label clearfix">
				<span><spring:message code="" text="" /> <i
					class="text-red-1"></i> <spring:message
						code="water.report.mandatory" text="" /></span>
			</div>
			<form:form action="Outstanding.html"
				cssClass="form-horizontal" id="outstandingReport">
				
			<jsp:include page="/jsp/tiles/validationerror.jsp" />	

				<div
					class="warning-div error-div alert alert-danger alert-dismissible"
					id="errorDiv"></div>
					
					 <div class="form-group report">
                      <label class="col-sm-2 control-label required-control"><spring:message code="report.reportType" text="Report Type"/></label>
                       
                       <div class="col-sm-4">
                         <form:select path="reportType" class="form-control mandColorClass" label="Select" id="reportType" onChange="" >
                           <form:option value=""> <spring:message code="water.select" text="Select"/> </form:option>
                            <form:option value="AWCO"><spring:message code="report.AWCO" text="All Wards Category Wise Outstanding"/></form:option>
                            <form:option value="AWFD"><spring:message code="report.AWFD" text="Outstanding Report as on"/></form:option>
                             <form:option value="AWFO"><spring:message code="report.AWFO" text="Financial Year Wise Outstanding as on 31-03-2023"/></form:option>
                            <form:option value="AWRO"><spring:message code="report.AWRO" text="All wards Rate Charge Wise Outstanding"/></form:option>
                            <form:option value="AGCO"><spring:message code="report.AGCO" text="All Wards Group Category Wise Outstanding"/></form:option>
                            <form:option value="ARCOD"><spring:message code="report.ARCOD" text="All Wards Rate Code Wise Outstanding"/></form:option>
                            <form:option value="AWGCO"><spring:message code="report.AWGCO" text="All Wards Group Code Wise Outstanding"/></form:option>
                            <form:option value="AWSCO"><spring:message code="report.AWSCO" text="All Wards Section Wise Outstanding"/></form:option>
                            <form:option value="GCCWO"><spring:message code="report.GCCWO" text="Group Category And CDI wise Outstanding"/></form:option>
                            <form:option value="AWO"><spring:message code="report.AWO" text="All Wards Outstanding"/></form:option>
                            <form:option value="AWO24"><spring:message code="report.AWO24" text="Financial Year Wise Outstanding as on 31-03-2024"/></form:option>
                            <form:option value="AWO25"><spring:message code="report.AWO25" text="Financial Year Wise Outstanding as on 31-03-2025"/></form:option>
                         </form:select>
                       </div>
                       
                       <div class="form-group" >
					<apptags:select labelCode="Ward" isMandatory="true" items="${command.location}" path="locationId" selectOptionLabelCode="select" isLookUpItem="true" cssClass="form-control" showAll="true"></apptags:select>
				   </div> 	
                   
                       </div>
				<div class="form-group" id="date" >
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
