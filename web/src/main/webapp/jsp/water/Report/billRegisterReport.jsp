<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/file-upload.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/water/BillRegisterReport.js"></script>

<%
	response.setContentType("text/html; charset=utf-8");
%>




<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>
				<spring:message code="billRegisterReport.header" text="Bill Register Report"/>
			</h2>
		</div>
		<div class="widget-content padding">
			<form:form action="BillRegisterReport.html" id="billRegisterReport"
				class="form-horizontal " >
				<jsp:include page="/jsp/tiles/validationerror.jsp" />
				<div class="error-div alert alert-danger alert-dismissible"
					id="errorDivId" >
			    </div>
				
							<div class="form-group">
								
									<apptags:select labelCode="Ward" isMandatory="true"
										items="${command.location}"
										path="binderAndWardReportDTO.locId"
										selectOptionLabelCode="select" isLookUpItem="true"
										cssClass="form-control"></apptags:select>
								

							</div>
														
							
								<div class="form-group">
									<%-- <apptags:date fieldclass="fromDate" labelCode="From Date"
										datePath="binderAndWardReportDTO.fromDate" isMandatory="true"
										cssClass="custDate mandColorClass" readonly="true">
									</apptags:date>
									<apptags:date fieldclass="toDate" labelCode="To Date"
										datePath="binderAndWardReportDTO.toDate" isMandatory="true"
										cssClass="custDate mandColorClass" readonly="true">
									</apptags:date>
									 --%>
									
									<label class="col-sm-2 control-label required-control"><spring:message
													code="" text="From Date" /></label>
											<div class="col-sm-4">
												<div class="input-group">
													<form:input path="binderAndWardReportDTO.fromDate"
														class="form-control fromDatePicker" id="fromDate"
														readonly="true" />
													<label class="input-group-addon " for="fromDate"><i
														class="fa fa-calendar"></i></label>
												</div>
											</div>
											
											<label class="col-sm-2 control-label required-control"><spring:message
													code="" text="To Date" /></label>
											<div class="col-sm-4" >
												<div class="input-group">
													<form:input path="binderAndWardReportDTO.toDate"
														class="form-control toDatePicker " id="toDate" for="toDate"   readonly="true"   />
													<label class="input-group-addon " for="toDate"><i
														class="fa fa-calendar" ></i></label>
												</div>
											</div>
									
									
								</div>
							
						

							
								<div class="form-group">
									<label class="col-sm-2 control-label required-control">Select
										Cycle</label>
									<div class="col-sm-4">
										<form:select id="cycleId" path="binderAndWardReportDTO.cycle"
											cssClass="form-control " maxLength="200">
											<form:option value="">Select</form:option>
											<form:option value="0">ALL</form:option>
											<c:forEach items="${command.cycleDisplayList}"
												varStatus="status" var="cycleDisplayList">
												<form:option value="${cycleDisplayList}">${cycleDisplayList}</form:option>
											</c:forEach>
										</form:select>
									</div>

									<%-- 	<label class="col-sm-2 control-label required-control">
										<spring:message code="account.budgetopenmaster.financialyear"
											text=""></spring:message>
									</label>

									<div class="col-sm-4 ">
										<form:select id="faYearid"
											path="binderAndWardReportDTO.faYearid"
											cssClass="form-control " maxLength="200">
											<form:option value="">Select</form:option>
											<c:forEach items="${command.finacialMap}" varStatus="status"
												var="financeMap">
												<form:option value="${financeMap.key}"
													code="${financeMap.key}">${financeMap.value}</form:option>
											</c:forEach>
										</form:select>

									</div> --%>

								<%-- 	<label class="control-label col-sm-2"><spring:message
											code="water.finYear" /><span class="mand">*</span></label>
									<div class="col-sm-4 ">
										<form:select path="binderAndWardReportDTO.faYearid"
											cssClass="form-control chosen-select-no-results"
											class="form-control mandColorClass" id="finYear"
											data-rule-required="true">
											<form:option value="">Select</form:option>
											<c:forEach items="${command.financialYrList}" var="lookUp">
												<form:option value="${lookUp.id}">${lookUp.text}</form:option>
											</c:forEach>
										</form:select>

									</div>
 --%>
								
	
							<%-- <div class="form-group finYears">
									<label class="col-sm-2 control-label required-control">
										<spring:message code="account.budgetopenmaster.financialyear"
											text=""></spring:message>
									</label>
									<div class="col-sm-4 ">
										<form:select path="binderAndWardReportDTO.faYearid"
											cssClass="form-control chosen-select-no-results"
											class="form-control mandColorClass" id="finYear"
											data-rule-required="true">
											<form:option value="">Select</form:option>
											<c:forEach items="${command.financialYrList}" var="lookUp">
												<form:option value="${lookUp.id}" code="${lookUp.text}">${lookUp.text}</form:option>
											</c:forEach>
										</form:select>

									</div>
								</div> --%>
				</div>			

						
				<div class="text-center padding-top-10">
					<button type="button" class="btn btn-success" id="search"
						onClick="billRegisterReport(this)" data-original-title="View">
						<spring:message code="solid.waste.print" text="Print"></spring:message>
					</button>
					<button type="Reset" class="btn btn-warning">
						<spring:message code="solid.waste.reset" text="Reset" />
					</button>
					
				</div>
			</form:form>
		</div>
	</div>
</div>