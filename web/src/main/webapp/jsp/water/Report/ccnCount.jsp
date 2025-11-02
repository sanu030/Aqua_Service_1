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

<script type="text/javascript" src="js/water/ccnCount.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>





<%
	response.setContentType("text/html; charset=utf-8");
%>

<apptags:breadcrumb></apptags:breadcrumb>
<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>
				<spring:message code="CCN.Count.Report"
					text="CCN Count Report " />
			</h2>
		</div>
		<div class="widget-content padding">
			<div class="mand-label clearfix">
				<span><spring:message code="" text="" /> <i
					class="text-red-1"></i> <spring:message
						code="water.report.mandatory" text="" /></span>
			</div>
			<form:form action="CCNCount.html"
				cssClass="form-horizontal" id="ccnCountReport">
				
			<jsp:include page="/jsp/tiles/validationerror.jsp" />	

				<div
					class="warning-div error-div alert alert-danger alert-dismissible"
					id="errorDiv"></div>
					
					 <div class="form-group report">
                      <label class="col-sm-2 control-label required-control"><spring:message code="report.reportType" text="Report Type"/></label>
                       
                       <div class="col-sm-4">
                         <form:select path="reportType" class="form-control mandColorClass" label="Select" id="reportType">
                           <form:option value=""> <spring:message code="water.select" text="Select"/> </form:option>
                            <form:option value="FWCCN"><spring:message code="report.FWCCN" text="Bill Frequency wise"/></form:option>
                            <form:option value="CWCCN"><spring:message code="report.CWCCN" text="Category Wise"/></form:option>
                            <form:option value="GCWCCN"><spring:message code="report.GCWCCN" text="Group Category Wise"/></form:option>
                            <form:option value="SWCCN"><spring:message code="report.SWCCN" text="Section Wise"/></form:option>
                            <form:option value="TLCCN"><spring:message code="report.TLCCN" text="Total Live CCN Count"/></form:option>
                            <form:option value="TPCCN"><spring:message code="report.TPCCN" text="Total Permanent Cut Off Count"/></form:option>
                            <form:option value="TCCN"><spring:message code="report.TCCN" text="Total CCN Count"/></form:option>
                            <form:option value="ACCN"><spring:message code="report.ACCN" text="AMR CCN Count"/></form:option>
                         </form:select>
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
