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

<script type="text/javascript" src="js/water/groupCategoryWiseOutstanding.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>





<%
	response.setContentType("text/html; charset=utf-8");
%>

<apptags:breadcrumb></apptags:breadcrumb>
<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>
				<spring:message code="Water.Group.Category.Outstanding.Report"
					text="Group Category Wise Outstanding Report" />
			</h2>
		</div>
		<div class="widget-content padding">
			<div class="mand-label clearfix">
				<span><spring:message code="" text="" /> <i
					class="text-red-1"></i> <spring:message
						code="water.report.mandatory" text="" /></span>
			</div>
			<form:form action="GroupCategoryWiseOutstandingReport.html" cssClass="form-horizontal" id="groupcategoryWiseOutstanding" >

				<div class="warning-div error-div alert alert-danger alert-dismissible"
					id="errorDiv"></div>
					
				    
				    <div class="form-group" >
				    
				    <label class="col-sm-2 control-label required-control"><spring:message code="Ward" text="ward " /></label>
				
					<div class="col-sm-4">
						<form:select path="locationId" class="form-control mandColorClass"
							id="locationId" data-rule-required="true" onchange="getBinderData()" >
							<form:option value="" >Select</form:option>
							<c:forEach items="${command.location}" var="lookUp">
								<form:option value="${lookUp.lookUpId}">${lookUp.lookUpDesc}</form:option>
							</c:forEach>
						</form:select>
					</div>
				    
				    <label class="col-sm-2 control-label required-control"><spring:message code="report.reportType" text="Report Type"/></label>
                       
                       <div class="col-sm-4">
                         <form:select path="reportType" class="form-control mandColorClass" label="Select" id="reportType" onchange="showCategoryBinder()">
                           <form:option value=""> <spring:message code="water.select" text="Select"/> </form:option>
                            <form:option value="groupCategory"><spring:message code="report.groupCategory" text="Group Category Wise"/></form:option>
                            <form:option value="binder"><spring:message code="report.binder.outstanding" text="Binder Wise"/></form:option>
                         </form:select>
                       </div>
									
				</div>	
											
								
						<div class="form-group" id="groupCat">					
											<label class="col-sm-2 control-label required-control"
											for="csCcnsize"><spring:message
												code="" text="Group Category"/></label>

										<c:set var="baseLookupCode" value="WGC" />
										
										<apptags:lookupField
											items="${command.getLevelData(baseLookupCode)}"
											path="csmrInfoDto.groupCategory" cssClass="form-control changeParameterClass"
											hasChildLookup="false" hasId="true" showAll="false"
											selectOptionLabelCode="select" isMandatory="true" />
											
								</div>			
											
				   		
				   
				   <div class="form-group" id="binder">
					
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
