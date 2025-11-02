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
<script type="text/javascript" src="js/water/barGraphReport.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>


<%
	response.setContentType("text/html; charset=utf-8");
%>

<apptags:breadcrumb></apptags:breadcrumb>
<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>
				<spring:message code="water.bar.graph.report"
					text="Bar Graph Reports " />
			</h2>
		</div>
		<div class="widget-content padding">
			<div class="mand-label clearfix">
				<span><spring:message code="" text="" /> <i
					class="text-red-1"></i> <spring:message
						code="water.report.mandatory" text="" /></span>
			</div>
			<form:form action="barGraphReport.html" cssClass="form-horizontal"
				id="barGraphReport">

				<div
					class="warning-div error-div alert alert-danger alert-dismissible"
					id="errorDiv"></div>

<div class="form-group">
				
				 <label class="col-sm-2 control-label required-control"><spring:message code="report.reportType" text="Report Type"/></label>
                       
                       <div class="col-sm-4">
                         <form:select path="reportType" class="form-control mandColorClass" label="Select" id="reportType" onChange="showReportType()">
          <form:option value="0"><spring:message code="water.select" text="Select" /></form:option>
		<form:option value="A"><spring:message code="report.Financial.Year.Wise.Demand" text="Financial Year Wise Demand Report" /></form:option>
		<form:option value="B"><spring:message code="report.Section.Wise.Demand" text="Section Wise Demand Report" /></form:option>
		<form:option value="C"><spring:message code="report.Ward.Wise.Demand" text="Ward Wise Demand Report" /></form:option>
		<form:option value="D"><spring:message code="report.WardWise.Past.Previous.Demand" text="Ward Wise Past Previous Demand Report" /></form:option>
         <form:option value="E"><spring:message code="report.WardWise.Collection" text="Ward Wise Collection Report" /></form:option>
          <form:option value="F"><spring:message code="report.Category.Wise.Demand" text="Category Wise Demand Report" /></form:option>
          <form:option value="I"><spring:message code="report.Rate.Code.Wise.Demand" text="Rate Code Wise Demand Report" /></form:option>
          <form:option value="L"><spring:message code="report.Prior.2001.Collection" text="Prior to 2001 Collection Report" /></form:option>
		  <!-- /**/ -->
		   <form:option value="H"><spring:message code="report.Prior.2001.Outstanding" text="Prior to 2001 Outstanding Report" /></form:option>
		    
		    <form:option value="M"><spring:message code="report.Financial.Year.Wise.Collection" text="Financial Year Wise Collection" /></form:option>
           <form:option value="N"><spring:message code="report.Financial.Year.Wise.Outstanding" text="Financial Year Wise Outstanding" /></form:option>
           <form:option value="O"><spring:message code="report.GroupCatgory.Wise.Past.Previous.Collection" text="Past Previous Group Category Wise Collection" /></form:option>
           <form:option value="P"><spring:message code="report.GroupCatgory.Wise.Past.Previous.Demand" text="Past Previous Group Category Wise Demand" /></form:option>
           <form:option value="Q"><spring:message code="report.Rate.Code.Wise.Collection" text="Rate Code Wise Collection" /></form:option>
           

                         </form:select>
                       </div>
                       
                 </div>
                 
               <div class="form-group" id="ward">  
                 <apptags:select labelCode="Ward" isMandatory="true"
						items="${command.location}" path="locationId"
						selectOptionLabelCode="select" isLookUpItem="true"
						cssClass="form-control" showAll="true"></apptags:select>
				</div>		
				
				
				
				<div class="form-group" id="graphReport">
					<label class="col-sm-2 control-label required-control"><spring:message
							code="water.report.fromdate" /></label>
					<div class="col-sm-4">
						<div class="input-group">
							<form:input path="csFromdt" id="csFromdt"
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
							<form:input path="csTodt" id="csTodt"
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
						onclick="searchGraphForm(this)">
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

