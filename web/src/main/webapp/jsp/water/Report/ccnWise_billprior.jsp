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
<script type="text/javascript" src="js/water/ccnWisePriorBill.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>





<%
	response.setContentType("text/html; charset=utf-8");
%>

<apptags:breadcrumb></apptags:breadcrumb>
<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>
				<spring:message code="water.Prior.Bill.Outstanding"
					text="Prior Bill outstanding" />
			</h2>
		</div>
		<div class="widget-content padding">
			<div class="mand-label clearfix">
				<span><spring:message code="" text="" /> <i
					class="text-red-1"></i> <spring:message
						code="water.report.mandatory" text="" /></span>
			</div>
			<form:form action="CCNWisePriorBill.html"
				cssClass="form-horizontal" id="ccnWisePriorBillReport">

				<div
					class="warning-div error-div alert alert-danger alert-dismissible"
					id="errorDiv"></div>
					
					<div class="form-group" >
					<label class="col-sm-2 control-label required-control"><spring:message code="report.reportType" text="Report Type"/></label>
                       
                       <div class="col-sm-4">
                         <form:select path="reportType" class="form-control mandColorClass" label="Select" id="reportType">
                           <form:option value=""> <spring:message code="water.select" text="Select"/> </form:option>
                            <form:option value="ccn"><spring:message code="report.ccnWiseOutstanding" text="CCN wise Outstanding Prior to 2001 Bills"/></form:option>
                            <form:option value="bill"><spring:message code="report.bill" text="CCN and Bill wise Outstanding Prior to 2001 Bills"/></form:option>
                         </form:select>
                       </div>
                       
					
					
					</div>
					
					
					<div class="form-group" >
					<apptags:select labelCode="Ward" isMandatory="true" items="${command.location}" path="locationId" selectOptionLabelCode="select" isLookUpItem="true" cssClass="form-control" showAll="true"></apptags:select>
					
					<label class="control-label col-sm-2"><spring:message code="water.Section" text="Section"/><span
						class="mand">*</span></label>
							<c:set var="baseLookupCode" value="WSC" />
										<apptags:lookupField
											items="${command.getLevelData(baseLookupCode)}"
											path="csmrInfo.csSecId" cssClass="form-control" 
											hasChildLookup="false" hasId="true" showAll="false" 
											selectOptionLabelCode="select" isMandatory="true" />
							
			
					
					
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

