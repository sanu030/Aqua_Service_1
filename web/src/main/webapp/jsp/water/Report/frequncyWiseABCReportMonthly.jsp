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
<script type="text/javascript" src="js/water/frequncyWiseABCReportMonthly.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>





<%
	response.setContentType("text/html; charset=utf-8");
%>

<apptags:breadcrumb></apptags:breadcrumb>
<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>
				<spring:message code="Water.frequncy.Demand.Report.Monthly"
					text="Frequency wise Demand Report Monthly" />
			</h2>
		</div>
		<div class="widget-content padding">
			<div class="mand-label clearfix">
				<span><spring:message code="" text="" /> <i
					class="text-red-1"></i> <spring:message
						code="water.report.mandatory" text="" /></span>
			</div>
			<form:form action="FrequncywiseDemandMonthly.html"
				cssClass="form-horizontal" id="FrequncywiseDemandReport">

				<div
					class="warning-div error-div alert alert-danger alert-dismissible"
					id="errorDiv"></div>
					
					<div class="form-group">
                      <label class="col-sm-2 control-label required-control"><spring:message code="report.reportType" text="Report Type"/></label>
                       
                       <div class="col-sm-4">
                         <form:select path="reportType" class="form-control mandColorClass" label="Select" id="reportType">
                           <form:option value=""> <spring:message code="water.select" text="Select"/> </form:option>
                            <form:option value="m"><spring:message code="report.m" text="DEMAND CURRENT M FREQUENCY"/></form:option>
                            <form:option value="abc"><spring:message code="report.abc" text="DEMAND CURRENT ABC FREQUENCY"/></form:option>
                         </form:select>
                       </div>
                       
                       <apptags:select labelCode="Ward" isMandatory="true" items="${command.location}" path="locationId" selectOptionLabelCode="select" isLookUpItem="true" cssClass="form-control" showAll="true"></apptags:select>
					
					</div>
					
					
					
					<div class="form-group" >
					
					       <label class="control-label col-sm-2"><spring:message code="water.finYear" /><span class="mand">*</span></label>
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
					
					   <label class="control-label col-sm-2 required-control" for="Year"><spring:message code="swm.month" text="Month"></spring:message></label>
								<c:set var="baseLookupCode" value="MON" />
								<apptags:lookupField items="${command.getLevelData(baseLookupCode)}" path="month" cssClass="form-control required-control" isMandatory="true"
									selectOptionLabelCode="selectdropdown" hasId="true"
								/>

					
					
				   </div> 	
				   
				   <div class="form-group" id="date">

                  			<label class="col-sm-2 control-label required-control"><spring:message
							code="water.report.fromdate" /></label>
					<div class="col-sm-4">
						<div class="input-group">
							<form:input path="fromDate" id="csFromdt"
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
							<form:input path="toDate" id="csTodt"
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

