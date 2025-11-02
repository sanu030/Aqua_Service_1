<!-- Start JSP Necessary Tags -->
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/mainet/file-upload.js"></script>
<script type="text/javascript"
	src="js/works_management/workVigilance.js"></script>
<link href="assets/libs/jquery-datatables/css/dataTables.bootstrap.css"
	rel="stylesheet" type="text/css" />
<script src="assets/libs/jquery-datatables/js/jquery.dataTables.min.js"></script>
<script src="assets/libs/jquery-datatables/js/dataTables.bootstrap.js"></script>

<!-- End JSP Necessary Tags -->
<%
	response.setContentType("text/html; charset=utf-8");
%>

<apptags:breadcrumb></apptags:breadcrumb>

<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>
				<spring:message code="work.vigilance.summary"
					text="Vigilance Summary" />
			</h2>
			<div class="additional-btn">
				<a href="#" data-toggle="tooltip" data-original-title="Help"><i
					class="fa fa-question-circle fa-lg"></i></a>
			</div>
		</div>
		<div class="widget-content padding">
			<form:form action="WorkVigilance.html" cssClass="form-horizontal"
				name="WorkVigilance" id="WorkVigilance">
				<jsp:include page="/jsp/tiles/validationerror.jsp" />
				<div
					class="warning-div error-div alert alert-danger alert-dismissible"
					id="errorDiv"></div>

				<div class="form-group">
					<label class="col-sm-2 control-label "><spring:message
							code="work.vigilance.reference.type" text="Reference Type" /></label>
					<div class="col-sm-4">
						<form:select path="" cssClass="form-control " id="referenceType">
							<form:option value="">
								<spring:message code='master.selectDropDwn' />
							</form:option>
							<form:option value="M">
								<spring:message code="work.vigilance.m.b" text="MB" />
							</form:option>
							<form:option value="B">
								<spring:message code="work.vigilance.bill" text="BILL" />
							</form:option>
						</form:select>
					</div>

					<label class="control-label col-sm-2"><spring:message
							code="work.vigilance.mb.bill.no" text=" MB/BILL No." /></label>
					<div class="col-sm-4">
						<form:input path="" id="vigilenceReferenceNo" type="text"
							class="form-control preventSpace" />
					</div>
				</div>

				<div class="form-group">
					<label class="col-sm-2 control-label"><spring:message
							code="work.vigilance.memo.date" text="Memo Date" /></label>
					<div class="col-sm-4">
						<div class="input-group">
							<form:input path="" cssClass="form-control datepicker"
								id="memoDate" readonly="true" />
							<label class="input-group-addon" for="memoDate"><i
								class="fa fa-calendar"></i><span class="hide"> <spring:message
										code="" text="icon" /></span><input type="hidden" id=memoDate></label>
						</div>
					</div>

					<label class="col-sm-2 control-label"><spring:message
							code="work.vigilance.inspection.done.date"
							text="Inspection Done Date" /></label>
					<div class="col-sm-4">
						<div class="input-group">
							<form:input path="" cssClass="form-control datepicker"
								id="inspectionDate" readonly="true" />
							<label class="input-group-addon" for="inspectionDate"><i
								class="fa fa-calendar"></i><span class="hide"> <spring:message
										code="" text="icon" /></span><input type="hidden" id=inspectionDate></label>
						</div>
					</div>
				</div>

				<!-- Start button -->

				<div class="text-center clear padding-10">
					<button class="btn btn-blue-2 search" type="button"
						id="searchWorkVigilance">
						<i class="fa fa-search"></i>
						<spring:message code="works.management.search" text="Search" />
					</button>
					<button class="btn btn-warning" onclick="resetWorkVigilence();"
						type="button">
						<spring:message code="scheme.master.reset" text="Reset" />
					</button>
					<button class="btn btn-success add" type="button"
						onclick="openAddWorkVigilence('WorkVigilance.html','OpenWorkVigilanceForm');">
						<i class="fa fa-plus-circle"></i>
						<spring:message code="works.management.add" text="Add" />
					</button>
				</div>

				<!-- End button -->

				<div class="table-responsive clear">
					<table class="table table-striped table-bordered" id="datatables">
						<thead>
							<tr>
								<th width="8%" align="center"><spring:message
										code="work.vigilance.vigilance.no" text="Vigilance No." /></th>
								<th width="12%" align="center"><spring:message
										code="work.vigilance.reference.type" text="Reference Type" /></th>
								<th width="15%" align="center"><spring:message
										code="work.vigilance.mb.bill.no" text=" MB/BILL No." /></th>
								<th width="15%" align="center"><spring:message
										code="work.vigilance.memo.date" text="Memo Date" /></th>
								<th width="15%" align="center"><spring:message
										code="work.vigilance.inspection.done.date"
										text="Inspection Done Date" /></th>
								<th width="15%" align="center"><spring:message
										code="work.vigilance.status" text="Status" /></th>
								<th width="20%" align="center"><spring:message
										code="sor.action" text="Action" /></th>
							</tr>
						</thead>
						<tbody>
							<c:forEach items="${vigilanceDtosList}" var="workVigilenceDto"
								varStatus="status">
								<tr>
									<td>${status.count}</td>
									<td align="center">${workVigilenceDto.referenceType}</td>
									<td align="center">${workVigilenceDto.referenceNumber}</td>
									<td align="center">${workVigilenceDto.memoDateDesc}</td>
									<td align="center">${workVigilenceDto.inspectDateDesc}</td>
									<td align="center">${workVigilenceDto.status}</td>
									<td class="text-center">
										<button type="button" class="btn btn-blue-2 btn-sm"
											onClick="viewWorkVigilance(${workVigilenceDto.vigilanceId})"
											title="View">
											<i class="fa fa-eye"></i>
										</button>
										<button type="button" class="btn btn-primary btn-sm"
											onclick="viewResponseAndAction(${workVigilenceDto.vigilanceId})"
											title="View Response & Action">
											<i class="fa fa-gears"></i>
										</button>
										<button type="button" class="btn btn-success btn-sm"
											onClick="editWorkVigilance(${workVigilenceDto.vigilanceId})"
											title="Edit Work Order">
											<i class="fa fa-pencil"></i>
										</button>
									</td>
								</tr>
							</c:forEach>
						</tbody>
					</table>
				</div>
			</form:form>
		</div>
	</div>
</div>
