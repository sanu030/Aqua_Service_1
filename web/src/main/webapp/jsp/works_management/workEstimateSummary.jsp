<!-- Start JSP Necessary Tags -->
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript"
	src="js/works_management/workEstimateSummary.js"></script>
<link href="assets/libs/jquery-datatables/css/dataTables.bootstrap.css"
	rel="stylesheet" type="text/css" />
<script src="assets/libs/jquery-datatables/js/jquery.dataTables.min.js"></script>
<script src="assets/libs/jquery-datatables/js/dataTables.bootstrap.js"></script>
<script type="text/javascript"
	src="js/mainet/jQueryMaskedInputPlugin.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript"
	src="js/works_management/workEstimateApproval.js"></script>
<!-- End JSP Necessary Tags -->

<!-- Start Breadcrumb -->
<apptags:breadcrumb></apptags:breadcrumb>
<!-- End Breadcrumb -->

<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>
				<spring:message code="work.estimate.summary" />
			</h2>
			<div class="additional-btn">
				<a href="#" data-toggle="tooltip" data-original-title="Help"><i
					class="fa fa-question-circle fa-lg"></i></a>
			</div>
		</div>
		<div class="widget-content padding">

			<form:form action="WorkEstimate.html" class="form-horizontal"
				name="worksEstimate" id="worksEstimateSummary">
				<div
					class="warning-div error-div alert alert-danger alert-dismissible"
					id="errorDiv"></div>
				<div class="form-group">
					<apptags:input labelCode="work.estimate.number" path=""
						cssClass="workEstimationNo"></apptags:input>
					<label class="col-sm-2 control-label "><spring:message
							code="project.master.projname" /></label>
					<div class="col-sm-4">
						<form:select path=""
							cssClass="form-control chosen-select-no-results" id="projectId"
							onchange="getWorkName(this);">
							<form:option value="">
								<spring:message code='master.selectDropDwn' />
							</form:option>
							<c:forEach items="${command.projectMasterList}" var="list">
								<form:option value="${list.projId}" code="${list.projCode}">${list.projNameEng}</form:option>
							</c:forEach>
						</form:select>
					</div>
				</div>
				<div class="form-group">
					<label class="col-sm-2 control-label "><spring:message
							code="work.estimate.work.name" /></label>
					<%-- <div class="col-sm-4">
										<form:select path=""
											cssClass="form-control chosen-select-no-results"
											id="workName">
											<form:option value="">
												<spring:message code='master.selectDropDwn' />
											</form:option>
											<c:forEach items="${command.workDefinitionDto}" var="workDef">
												<form:option code="${workDef.workcode}"
													value="${workDef.workId }">${workDef.workName }</form:option>
											</c:forEach>
										</form:select>
									</div> --%>
					<div class="col-sm-4">
						<form:select path="" id="workName"
							class="form-control chosen-select-no-results">
							<form:option value="">
								<spring:message code='master.selectDropDwn' />
							</form:option>
						</form:select>
					</div>
					<label class="col-sm-2 control-label "><spring:message
							code="work.estimate.status" /></label>
					<div class="col-sm-4">
						<form:select path="" cssClass="form-control " id="status">
							<form:option value="">
								<spring:message code='master.selectDropDwn' />
							</form:option>
							<form:option value="P">Pending</form:option>
							<form:option value="A">Approved</form:option>
							<form:option value="AA">For Administrative Approval</form:option>
							<form:option value="TA">For Technical Approval</form:option>
						</form:select>
					</div>
				</div>
				<div class="form-group">
					<apptags:date fieldclass="datepicker" datePath=""
						labelCode="work.estimate.startdate" cssClass="custDate fromDate"></apptags:date>
					<apptags:date fieldclass="datepicker" datePath=""
						labelCode="work.estimate.enddate" cssClass="custDate todate"></apptags:date>
				</div>

				<div class="text-center clear padding-10">
					<button class="btn btn-blue-2  search searchWorkDefination"
						type="button">
						<i class="button-input"></i>
						<spring:message code="works.management.search" text="" />
					</button>
					<%-- <apptags:resetButton></apptags:resetButton> --%>
					<button type="Reset" class="btn btn-warning"
						onclick="resetWorkEstimate();">
						<spring:message code="reset.msg" text="Reset" />
					</button>
					<button class="btn btn-success add"
						onclick="openAddWorkEstimate('WorkEstimate.html','AddWorkEstimate');"
						type="button">
						<i class="button-input"></i>
						<spring:message code="works.management.add" text="" />
					</button>

				</div>
				<div class="table-responsive clear">
					<table class="table table-striped table-bordered" id="datatables">
						<thead>
							<tr>
								<th width="12%" scope="col" align="center"><spring:message
										code="project.master.projname" /></th>
								<th width="11%" scope="col" align="center"><spring:message
										code="work.estimate.work.name" /></th>
								<th width="12%" scope="col" align="center"><spring:message
										code="work.estimate.location" /></th>
								<th width="12%" scope="col" align="center"><spring:message
										code="work.estimate.work.code" /></th>
								<th width="12%" scope="col" align="center"><spring:message
										code="work.estimate.cost" /></th>
								<th width="12%" scope="col" align="center"><spring:message
										code="work.estimate.status" /></th>
								<th width="14%" scope="col" align="center"><spring:message
										code="estate.grid.column.action" /></th>
							</tr>
						</thead>
						<tbody>
							<c:forEach items="${workDefinationList}" var="mstDto">
								<tr>
									<td>${mstDto.projName}</td>
									<td>${mstDto.workName}</td>
									<td>${mstDto.locationDesc}</td>
									<td>${mstDto.workcode}</td>
									<td align="right">${mstDto.workEstAmt}</td>
									<td>${mstDto.workStatus}</td>
									<td align="center">
										<button type="button" class="btn btn-blue-2 btn-sm"
											title="View"
											onclick="getActionForDefination(${mstDto.workId},'V');">
											<i class="fa fa-eye"></i>
										</button>
										<button type="button" class="btn btn-warning btn-sm"
											title="Edit"
											onclick="getActionForDefination(${mstDto.workId},'E');">
											<i class="fa fa-pencil"></i>
										</button>
										<button type="button" class="btn btn-green-3 btn-sm"
											title="Send for Approval"
											onclick="sendForApproval(${mstDto.workId},'S');">
											<i class="fa fa-share-square-o "></i>
										</button>
										<button type="button" class="btn btn-primary btn-sm"
											title="Print"
											onclick="getActionForDefination(${mstDto.workId},'P');">
											<i class="fa fa-print "></i>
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

