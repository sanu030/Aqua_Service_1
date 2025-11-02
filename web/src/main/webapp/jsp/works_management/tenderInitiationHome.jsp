<!-- Start JSP Necessary Tags -->
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%
    response.setContentType("text/html; charset=utf-8");
%>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<link href="assets/libs/jquery-datatables/css/dataTables.bootstrap.css"
	rel="stylesheet" type="text/css" />
<script src="assets/libs/jquery-datatables/js/jquery.dataTables.min.js"></script>
<script src="assets/libs/jquery-datatables/js/dataTables.bootstrap.js"></script>
<script type="text/javascript"
	src="js/works_management/tenderinitiation.js"></script>
<apptags:breadcrumb></apptags:breadcrumb>
<!-- Start Content here -->
<div class="content">
	<!-- Start Main Page Heading -->
	<div class="widget">
		<div class="widget-header">
			<h2>
				<spring:message code="tender.init.summery"
					text="Tender/Quotation Initiation Summary" />
			</h2>
			<div class="additional-btn">
				<a href="#" data-toggle="tooltip" data-original-title="Help"><i
					class="fa fa-question-circle fa-lg"></i></a>
			</div>
		</div>
		<div class="widget-content padding">
			<form:form action="TenderInitiation.html" class="form-horizontal"
				name="" id="tenderInitiation">
				<!-- Start Validation include tag -->
				<jsp:include page="/jsp/tiles/validationerror.jsp" />
				<div
					class="warning-div error-div alert alert-danger alert-dismissible"
					id="errorDiv" style="display: none;"></div>
				<div class="form-group">
					<label class="col-sm-2 control-label "><spring:message
							code="project.master.projname" text="Project Name" /></label>
					<div class="col-sm-4">

						<form:select path="initiationDto.projId"
							cssClass="form-control chosen-select-no-results" id="projId">
							<form:option value="">
								<spring:message code='master.selectDropDwn' />
							</form:option>
							<c:forEach items="${tenderProjects}" var="projArray">
								<form:option value="${projArray[0]}" code="${projArray[2]}">${projArray[1]}</form:option>
							</c:forEach>
						</form:select>
					</div>

				</div>

				<div class="form-group">
					<label class="control-label col-sm-2" for="initiationNo"><spring:message
							code="tender.init.no" text="Initiation No." /></label>
					<div class="col-sm-4">
						<form:input path="initiationDto.initiationNo" id="initiationNo"
							type="text" class="form-control preventSpace" />
					</div>

					<label class="col-sm-2 control-label"><spring:message
							code="tender.init.date" text="Initiation Date" /></label>
					<div class="col-sm-4">
						<div class="input-group">
							<form:input path="initiationDto.initiationDate"
								id="initiationDate" class="form-control initiationDatePicker"
								value="" readonly="true" disabled="${command.mode eq 'V'}" />
							<label class="input-group-addon" for="initiationDate"><i
								class="fa fa-calendar"></i><span class="hide"> <spring:message
										code="" text="icon" /></span><input type="hidden" id=initiationDate></label>
						</div>
					</div>
				</div>

				<div class="form-group">
					<label for="" class="col-sm-2 control-label "><spring:message
							code="tender.category" text="Category" /> </label>
					<c:set var="CATlookUp" value="CAT" />
					<apptags:lookupField items="${command.getLevelData(CATlookUp)}"
						path="initiationDto.tenderCategory"
						cssClass="form-control chosen-select-no-results"
						hasChildLookup="false" hasId="true" showAll="false"
						selectOptionLabelCode="applicantinfo.label.select" />
				</div>

				<div class="text-center padding-bottom-10">
					<button type="button" class="btn btn-success" id="searchTender">
						<strong class="fa fa-search"></strong>
						<spring:message code="project.master.search" text="Search" />
					</button>
					<button class="btn btn-warning" type="button"
						onclick="window.location.href='TenderInitiation.html'">
						<spring:message code="scheme.master.reset" text="Reset" />
					</button>
					<button type="button" class="btn btn-blue-2" id="prepareTender">
						<spring:message code="tender.prepare" text="Prepare Tender" />
					</button>
				</div>
				<!-- End button -->

				<div class="table-responsive clear">
					<table class="table table-striped table-bordered" id="datatables">
						<thead>
							<tr>
								<th width="10%" align="center"><spring:message
										code="tender.init.no" text="Initiation No." /></th>
								<th width="8%" align="center"><spring:message
										code="tender.init.date" text="Initiation Date" /></th>
								<th width="8%" align="center"><spring:message
										code="tender.tenderNo" text="Tender/Quotation No." /></th>
								<th width="15%" align="center"><spring:message
										code="project.master.projname" text="Project Name" /></th>
								<th width="8%" align="center"><spring:message
										code="tender.category" text="Category" /></th>
								<th width="8%"><spring:message
										code="tender.estimated.amount" text="Probable Amount of Contract" /></th>
								<th width="12%" align="center"><spring:message
										code="sor.action" text="Action" /></th>
							</tr>
						</thead>
						<tbody>
							<c:forEach items="${tenderList}" var="tenderDto">
								<tr>
									<td>${tenderDto.initiationNo}</td>
									<td>${tenderDto.initiationDateDesc}</td>
									<td>${tenderDto.tenderNo}</td>
									<td>${tenderDto.projectName}</td>
									<td>${tenderDto.tenderCategoryDesc}</td>
									<td align="right">${tenderDto.tenderTotalEstiAmount}</td>
									<td class="text-center"><c:if
											test="${ empty tenderDto.initiationNo}">
											<button type="button" class="btn btn-green-3 btn-sm"
												onClick="initiateTender(${tenderDto.tndId})"
												title="Initiate Tender">
												<i class="fa fa-share-square-o "></i>
											</button>
										</c:if>
										<button type="button" class="btn btn-blue-2 btn-sm"
											title="View" onClick="viewTender(${tenderDto.tndId})">
											<i class="fa fa-eye"></i>
										</button> <c:if test="${not empty tenderDto.initiationNo }">
											<button type="button" class="btn btn-primary btn-sm"
												onClick="updateTender(${tenderDto.tndId})" title="Update">
												<i class="fa fa-line-chart"></i>
											</button>
										</c:if> <c:if test="${empty tenderDto.initiationNo }">
											<button type="button" class="btn btn-warning btn-sm"
												onClick="editTender(${tenderDto.tndId})" title="Edit">
												<i class="fa fa-pencil"></i>
											</button>
											<button type="button" class="btn btn-danger btn-sm"
												onClick="deleteTender(${tenderDto.tndId})" title="Delete">
												<i class="fa fa-trash"></i>
											</button>

										</c:if>
										
										 <c:if test="${not empty tenderDto.tenderNo }">
											<button type="button" class="btn btn-warning btn-sm"
												onClick="printLoa(${tenderDto.tndId})" title="Print LOA">
												<i class="fa fa-print"></i>
											</button>

										</c:if>
										

										<%-- <button type="button" class="btn btn-danger btn-sm"
											onClick="deleteTender(${tenderDto.tndId})" title="Delete">
											<i class="fa fa-trash"></i>
										</button> --%></td>
								</tr>
							</c:forEach>
						</tbody>
					</table>
				</div>
			</form:form>
		</div>
	</div>
</div>
