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

<script type="text/javascript" src="js/water/counterwiseReceiptRegister.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>





<%
	response.setContentType("text/html; charset=utf-8");
%>

<apptags:breadcrumb></apptags:breadcrumb>
<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>
				<spring:message code="" text="Counterwise Receipt Register Report " />
			</h2>
		</div>
		<div class="widget-content padding">
			<div class="mand-label clearfix">
				<span><spring:message code="" text="" /> <i
					class="text-red-1"></i> <spring:message
						code="water.report.mandatory" text="" /></span>
			</div>
			<form:form action="CounterwiseReceiptRegister.html"
				cssClass="form-horizontal" id="receiptRegisterV1Shift1">

				<jsp:include page="/jsp/tiles/validationerror.jsp" />

				<div
					class="warning-div error-div alert alert-danger alert-dismissible"
					id="errorDiv"></div>
					
					
					<div class="form-group">
					<label class="col-sm-2 control-label required-control"><spring:message
							code="report.shift" text="Report Type" /></label>

					<div class="col-sm-4">
						<form:select path="shift" class="form-control mandColorClass"
							label="Select" id="shift">
							<form:option value="">
								<spring:message code="water.select" text="Select" />
							</form:option>
							<form:option value="s1">
								<spring:message code="report.shift1"
									text="Shift1" />
							</form:option>
							<form:option value="s2">
								<spring:message code="report.shift2"
									text="shift2" />
							</form:option>
							<form:option value="sall">
								<spring:message code="report.AllShift"
									text=" All " />
							</form:option>
						</form:select>
					</div>
					
					<label class="col-sm-2 control-label required-control"><spring:message
							code="report.reportType" text="Report Type" /></label>

					<div class="col-sm-4">
						<form:select path="reportType" class="form-control mandColorClass"
							label="Select" id="reportType">
							<form:option value="">
								<spring:message code="water.select" text="Select" />
							</form:option>
							<form:option value="water">
								<spring:message code="report.water"
									text="Water Bill" />
							</form:option>
							<form:option value="sum">
								<spring:message code="report.summary"
									text="Summary" />
							</form:option>
							<form:option value="supl">
								<spring:message code="report.Supplementary"
									text="Supp Bill  " />
							</form:option>
							<form:option value="plum">
								<spring:message code="report.plumber"
									text=" Plumber Bill " />
							</form:option>
						</form:select>
					
        </div>	
</div>


				<div class="form-group">
				
				<label class="col-sm-2 control-label"><spring:message
							code="water.report.Counter" /></label>
					<div class="col-sm-4">
						<form:select id="counter" path="counter"
							cssClass="form-control chosen-select-no-results">
							<form:option value="0" >Select Counter</form:option>
							<c:forEach items="${command.counterList}" var="lookUp">
							<form:option value="${lookUp.lookUpId}">${lookUp.lookUpCode}</form:option>
							</c:forEach>
						</form:select>
					</div>
				

				<label class="col-sm-2 control-label required-control"><spring:message
							code="water.report.pdate" /></label>

					<div class="col-sm-4">
						<div class="input-group">
							<form:input path="pDate" id="p_date"
								class="form-control mandColorClass datepicker dateValidation "
								value="" readonly="true" data-rule-required="true"
								maxLength="10" />
							<label class="input-group-addon" for="p_date"><i
								class="fa fa-calendar"></i><span class="hide"> <spring:message
										code="" text="icon" /></span><input type="hidden" id=p_date></label>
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
