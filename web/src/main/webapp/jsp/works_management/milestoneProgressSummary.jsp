<!-- Start JSP Necessary Tags -->
<!-- Start JSP Necessary Tags -->
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<link href="assets/libs/jquery-datatables/css/dataTables.bootstrap.css"
	rel="stylesheet" type="text/css" />
<script src="assets/libs/jquery-datatables/js/jquery.dataTables.min.js"></script>
<script src="assets/libs/jquery-datatables/js/dataTables.bootstrap.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript"
	src="js/works_management/milestoneProgress.js"></script>

<%
	response.setContentType("text/html; charset=utf-8");
%>

<apptags:breadcrumb></apptags:breadcrumb>

<div class="content">
	<div class="widget">
		<div class="widget-header">

			<h2>
				<spring:message code="" text="Progress Update Summary" />
			</h2>
			<div class="additional-btn">
				<a href="#" data-toggle="tooltip" data-original-title="Help"><i
					class="fa fa-question-circle fa-lg"></i></a>
			</div>
		</div>
		<div class="widget-content padding">
			<div class="mand-label clearfix">
				<span><spring:message code="" text="" /> <i
					class="text-red-1"></i> <spring:message
						code="works.fiels.mandatory.message" text="" /></span>
			</div>
			<form:form action="MilestoneProgress.html" class="form-horizontal"
				id="milestoneProgress" name="milestoneProgress">

				<jsp:include page="/jsp/tiles/validationerror.jsp" />
				<div
					class="warning-div error-div alert alert-danger alert-dismissible"
					id="errorDiv" style="display: none;"></div>
				<div class="form-group">
					<label class="col-sm-2 control-label "><spring:message
							code="project.master.projname" /></label>
					<div class="col-sm-4">
						<form:select path="mileStoneDTO.projId" id="projId"
							class="form-control chosen-select-no-results"
							onchange="getWorkName(this);">
							<form:option value="">
								<spring:message code='master.selectDropDwn' />
							</form:option>
							<c:forEach items="${command.projectMasterList}"
								var="activeProjName">
								<form:option value="${activeProjName.projId }"
									code="${activeProjName.projId }">${activeProjName.projNameEng}</form:option>
							</c:forEach>
						</form:select>
					</div>
					<label class="col-sm-2 control-label"><spring:message
							code="work.estimate.work.name" /></label>
					<div class="col-sm-4">
						<form:select path="mileStoneDTO.workId" id="workId"
							class="form-control chosen-select-no-results">
							<form:option value="">
								<spring:message code='master.selectDropDwn' />
							</form:option>
						</form:select>
					</div>
				</div>

				<div class="text-center padding-bottom-10">
					<button class="btn btn-success  search"
						onclick="searchMilestone();" type="button">
						<i class="button-input"></i>
						<spring:message code="scheme.master.search" text="" />
					</button>
					<button class="btn btn-warning  reset" type="reset" onclick="window.location.href='MilestoneProgress.html'">
						<i class="button-input"></i>
						<spring:message code="reset.msg" />
					</button>
				</div>
				<div class="table-responsive">
					<table class="table table-bordered table-striped" id="datatables">
						<thead>
							<tr>
								<th scope="col" width="10%" align="center"><spring:message
										code="" text="Sr. No." />
								<th scope="col" width="10%" align="center"><spring:message
										code="" text="Milestone Description" />
								<th scope="col" width="18%" class="text-center"><spring:message
										code="" text="Milestone Weightage" /></th>
								<th scope="col" width="12%" align="center"><spring:message
										code="" text="Milestone Start Date" /></th>
								<th scope="col" width="10%" align="center"><spring:message
										code="" text="Milestone End date" /></th>
								<th scope="col" width="15%" class="text-center"><spring:message
										code="" text="Update Progress" /></th>
							</tr>
						</thead>
						<%-- <tfoot id="footer">
							<tr>
								<th colspan="2" style="text-align: right">Total Weightage:</th>
								<th><form:input id="totalWeightage" class=" form-control"
										maxlength="500" path="" readonly="true"/></th>
								<th></th>
								<th></th>
								<th></th>
							</tr>
						</tfoot> --%>
						<tbody>
							<c:forEach items="${milestoneList}" var="mstDto">
								<tr>
									<td>${mstDto.mileStoneDesc}</td>
									<td></td>
									<td class="text-right">${mstDto.mileStoneWeight}</td>
									<td>${mstDto.msStartDate}</td>
									<td>${mstDto.msEndDate}</td>
									<td class="text-center">
										<button type="button" class="btn btn-primary btn-sm"
											title="Update Progress"
											onclick="getActionForDefination(${mstDto.mileId});">
											<i class="fa fa-line-chart"></i>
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