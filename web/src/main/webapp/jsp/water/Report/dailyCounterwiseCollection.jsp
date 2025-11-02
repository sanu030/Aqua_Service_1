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

<script type="text/javascript"
	src="js/water/dailyCounterwiseCollection.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>





<%
	response.setContentType("text/html; charset=utf-8");
%>

<apptags:breadcrumb></apptags:breadcrumb>
<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>
				<spring:message code="Water.Daily.Counterwise.Collection.Report"
					text="Daily Counterwise Collection" />
			</h2>
		</div>
		<div class="widget-content padding">
			<div class="mand-label clearfix">
				<span><spring:message code="" text="" /> <i
					class="text-red-1"></i> <spring:message
						code="water.report.mandatory" text="" /></span>
			</div>
			<form:form action="DailyCounterwiseCollection.html"
				cssClass="form-horizontal" id="DailyCounterwiseCollectionShift1">

				<div
					class="warning-div error-div alert alert-danger alert-dismissible"
					id="errorDiv"></div>

				<div class="form-group">
					
					<label class="col-sm-2 control-label required-control"><spring:message
							code="Ward" text="ward " /></label>
					<div class="col-sm-4">
						<form:select path="locationId" class="form-control mandColorClass"
							id="locationId" data-rule-required="true" onchange="getCounterList()" >
							<form:option value="" >Select</form:option>
							<c:forEach items="${command.location}" var="lookUp">
								<form:option value="${lookUp.lookUpId}">${lookUp.lookUpDesc}</form:option>
							</c:forEach>
						</form:select>
					</div>


					<label class="col-sm-2 control-label"><spring:message
							code="water.report.Counter" /></label>
					<div class="col-sm-4">
						<form:select id="counter" path="counter"
							cssClass="form-control chosen-select-no-results">
							<form:option value="0" >Select Counter</form:option>
						</form:select>
					</div>
				</div>

				<div class="form-group" id="date">

					<label class="col-sm-2 control-label required-control"><spring:message
							code="report.shift" text="Report Type" /></label>

					<div class="col-sm-4">
						<form:select path="reportType" class="form-control mandColorClass"
							label="Select" id="reportType">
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
									text="Shift" />
							</form:option>
						</form:select>
					</div>




					<label class="col-sm-2 control-label required-control"><spring:message
							code="water.report.trandt" /></label>
					<div class="col-sm-4">
						<div class="input-group">
							<form:input path="tranDate" id="trandt"
								class="form-control mandColorClass datepicker dateValidation "
								value="" readonly="true" data-rule-required="true"
								maxLength="10" />
							<label class="input-group-addon" for="trandt"><i
								class="fa fa-calendar"></i><span class="hide"> <spring:message
										code="" text="icon" /></span><input type="hidden" id=trandt></label>
						</div>
					</div>
				</div>

				<div class="form-group"></div>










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
