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

<script type="text/javascript" src="js/water/businessRuleWiseOutstanding.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>





<%
	response.setContentType("text/html; charset=utf-8");
%>

<apptags:breadcrumb></apptags:breadcrumb>
<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>
				<spring:message code="Water.Business.Rule.Outstanding.Report"
					text="Business Rule Wise Outstanding Report" />
			</h2>
		</div>
		<div class="widget-content padding">
			<div class="mand-label clearfix">
				<span><spring:message code="" text="" /> <i
					class="text-red-1"></i> <spring:message
						code="water.report.mandatory" text="" /></span>
			</div>
			<form:form action="BusinessRuleWiseOutstandingReport.html" cssClass="form-horizontal" id="businessRuleWiseOutstanding" >

				<div class="warning-div error-div alert alert-danger alert-dismissible"
					id="errorDiv"></div>
					
				    
				    <div class="form-group" >
									
											
											<apptags:select labelCode="Ward" isMandatory="true" items="${command.location}" path="locationId" selectOptionLabelCode="select" isLookUpItem="true" cssClass="form-control"></apptags:select>
											
											
											<label class="col-sm-2 control-label required-control"
											for="csCcnsize"><spring:message
												code="" text="Group Category"/></label>
                                     
                                     <div class="col-sm-4 ">
                                     
										<c:set var="baseLookupCode" value="WGC" />
										
										<form:select path="csmrInfoDto.groupCategory"
											onchange="getGroupCode()"
											class="form-control mandColorClass" id="groupCategory"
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
				   
				   <div class="form-group">
					
					<label class="col-sm-2 control-label"><spring:message code="water.connectiondetails.GroupCode" /></label>
					<div class="col-sm-4 ">
										<form:select path="groupCode"
											cssClass="form-control chosen-select-no-results"
											class="form-control mandColorClass" id="groupCode"
											data-rule-required="true" onChange="" >
											<form:option value="">Select</form:option>
											
											<c:forEach items="${command.groupCodeList}" var="lookUp">
								
												<form:option value="${lookUp}">${lookUp}</form:option>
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
