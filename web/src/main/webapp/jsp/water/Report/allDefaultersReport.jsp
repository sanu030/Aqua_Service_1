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

<script type="text/javascript" src="js/water/allDefaultersReport.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>





<%
	response.setContentType("text/html; charset=utf-8");
%>

<apptags:breadcrumb></apptags:breadcrumb>
<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>
				<spring:message code="Water.All.Defaulters.Report"
					text="All Wards Defaulter Report" />
			</h2>
		</div>
		<div class="widget-content padding">
			<div class="mand-label clearfix">
				<span><spring:message code="" text="" /> <i
					class="text-red-1"></i> <spring:message
						code="water.report.mandatory" text="" /></span>
			</div>
			<form:form action="AllDefaultersReport.html" cssClass="form-horizontal" id="allDefaultersReport" >

				<div class="warning-div error-div alert alert-danger alert-dismissible"
					id="errorDiv"></div>
					
					<div class="form-group" >
					
					<label class="col-sm-2 control-label required-control"><spring:message code="report.reportType" text="Report Type"/></label>
                       
                       <div class="col-sm-4">
                         <form:select path="reportType" class="form-control mandColorClass" label="Select" id="reportType" onChange="showCategory()">
                           <form:option value=""> <spring:message code="water.select" text="Select"/> </form:option>
                            <form:option value="OutstandingBillNo"><spring:message code="report.OutstandingBillNo" text="By No.of Outstanding Bills "/></form:option>
                            <form:option value="OutstandiongBillAmount"><spring:message code="report.OutstandiongBillAmount" text="By Outstanding Bill Amount"/></form:option>
                         </form:select>
                       </div>
					
					
					<apptags:select labelCode="Ward" isMandatory="true" items="${command.location}" path="locationId" selectOptionLabelCode="select" isLookUpItem="true" cssClass="form-control"></apptags:select>
				    </div>

				<div class="form-group " id='typeOfCon'>
					<label class="col-sm-2 control-label required-control"><spring:message code="water.connectiontype" text="Connection Type" /></label>
					<div class="col-sm-4">
						<form:select path="csmrInfoDto.slumNonSlum" type="text" class="form-control" id="connType">
							<form:option value="">Select</form:option>
							<form:option value="A">ALL</form:option>
							<form:option value="N">Non-Slum</form:option>
							<form:option value="S">Slum</form:option>
						</form:select>
					</div>
				</div>

				<div class="form-group " id='Category'>
									
										<apptags:lookupFieldSet baseLookupCode="TRF" hasId="true"
											showOnlyLabel="false" pathPrefix="csmrInfoDto.csTrmGroup"
											isMandatory="true" hasLookupAlphaNumericSort="true"
											hasSubLookupAlphaNumericSort="true" cssClass="form-control changeParameterClass" />
											
											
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
				   
	          			   
									
									
									<div class="form-group">
											<label class="col-sm-2 control-label required-control"><spring:message
													code="water.noOfDefaulter"></spring:message></label>
											<div class="col-sm-4">
												<form:input path="noOfDefaulter"
													type="text" class="form-control" id="noOfDefaulter"
													maxlength="10"></form:input>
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
