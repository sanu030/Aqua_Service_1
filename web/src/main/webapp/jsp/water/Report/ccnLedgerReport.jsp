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

<script type="text/javascript" src="js/water/ccnLedgerRepport.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>

<%
	response.setContentType("text/html; charset=utf-8");
%>

<apptags:breadcrumb></apptags:breadcrumb>
<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>
				<spring:message code="Water.Ccn.Ledgers.Report"
					text="CCN LEDGER REPORT" />
			</h2>
		</div>
		<div class="widget-content padding">
			<div class="mand-label clearfix">
				<span><spring:message code="" text="" /> <i
					class="text-red-1"></i> <spring:message
						code="water.report.mandatory" text="" /></span>
			</div>
			<form:form action="CcnLedgerReport.html" cssClass="form-horizontal" id="ccnledgerReport" >
			
			 <jsp:include page="/jsp/tiles/validationerror.jsp" /> 

				<div class="warning-div error-div alert alert-danger alert-dismissible"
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
											<form:option value="-1">ALL</form:option>
											<c:forEach items="${command.financialYrList}" var="lookUp">
												<form:option value="${lookUp.id}">${lookUp.text}</form:option>
											</c:forEach>
										</form:select>
									</div>
				    </div>	
				    
				             <div class="form-group">
											<label class="col-sm-2 control-label required-control"><spring:message
													code="water.ConnectionNo"></spring:message></label>
											<div class="col-sm-4">
												<form:input path="connectionNo"
													type="text" class="form-control" id="connectionNo"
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
