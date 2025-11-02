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
	src="js/works_management/workEstimateApproval.js"></script>
<script type="text/javascript"
	src="js/works_management/workEstimateSummary.js"></script>
<script type="text/javascript"
	src=js/works_management/reports/workEstimateReports.js></script>
<script type="text/javascript" src="js/mainet/file-upload.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript"
	src="js/works_management/termsAndConditionForApproval.js"></script>

<%
    response.setContentType("text/html; charset=utf-8");
%>

<apptags:breadcrumb></apptags:breadcrumb>

<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>
				<spring:message code="work.estimate.approval.title" />
			</h2>
			<div class="additional-btn">
				<a href="#" data-toggle="tooltip" data-original-title="Help"><i
					class="fa fa-question-circle fa-lg"></i></a>
			</div>
		</div>
		<div class="widget-content padding">
			<div class="mand-label clearfix">
				<span><spring:message code="works.fiels.mandatory.message" /></span>
			</div>
			<form:form action="WorkEstimateApproval.html"
				cssClass="form-horizontal" name="estimateApproval"
				id="estimateApproval">
				<jsp:include page="/jsp/tiles/validationerror.jsp" />

				<div
					class="warning-div error-div alert alert-danger alert-dismissible"
					id="errorDiv" style="display: none;"></div>
				<form:hidden path="saveMode" id="saveMode" />
				<form:hidden path="taskName" id="taskName" />

				<div class="panel-group accordion-toggle"
					id="accordion_single_collapse">
					<div class="panel panel-default">
						<div class="panel-heading">
							<h4 class="panel-title">
								<a data-target="#a1" data-toggle="collapse" class=""
									data-parent="#accordion_single_collapse" href="#collapse1"><spring:message
										code="work.estimate.approval.estimate.details" /> </a>
							</h4>
						</div>
						<div id="" class="panel-collapse ">
							<div class="panel-body">
								<div class="form-group">
									<label class="col-sm-2 control-label required-control"><spring:message
											code="project.master.dept" /></label>
									<div class="col-sm-4">
										<form:select path="workDefinitionDto.deptId"
											cssClass="form-control mandColorClass" disabled="true"
											id="depId">
											<c:forEach items="${command.departmentsList}"
												var="department">
												<form:option value="${department.dpDeptid}"
													code="${department.dpNameMar}">${department.dpDeptdesc}</form:option>
											</c:forEach>
										</form:select>
									</div>
									<apptags:input labelCode="milestone.project.name"
										path="workDefinitionDto.projName" cssClass=""
										isReadonly="true"></apptags:input>
								</div>
								<div class="form-group">
									<apptags:input labelCode="work.def.workname"
										path="workDefinitionDto.workName" maxlegnth="250"
										isReadonly="true"></apptags:input>
									<apptags:input labelCode="tender.estimateamount"
										path="workDefinitionDto.workEstAmt" isReadonly="true"
										cssClass="text-right"></apptags:input>
								</div>
								<div class="form-group">
									<apptags:input labelCode="work.def.startDate"
										path="workDefinitionDto.workStartDate"
										cssClass="mandColorClass" isReadonly="true"></apptags:input>

									<apptags:input labelCode="work.def.endDate"
										path="workDefinitionDto.workEndDate" cssClass=""
										isReadonly="true"></apptags:input>
								</div>
								<div class="form-group">
									<apptags:input
										labelCode="work.estimate.approval.sanction.number"
										path="sanctionNumber" isReadonly="true"></apptags:input>
									<apptags:date labelCode="work.estimate.approval.sanction.date"
										datePath="sancDate" fieldclass="" isDisabled="true"></apptags:date>

								</div>
								<div class="form-group">
									<apptags:input
										labelCode="work.estimate.approval.sanction.authrize.name"
										path="empName" isReadonly="true"></apptags:input>
								</div>
								<div class="form-group">
									<label class="col-sm-2 control-label"><spring:message
											code="work.estimate.approval.download.estimate.documents" /></label>
									<div class="col-sm-4">
										<a class="text-center" href="#"
											onclick="viewWorkEstimateAbstractReport(${command.workDefinitionDto.projId},${command.workDefinitionDto.workId},'${command.reportType}');"
											style="text-decoration: underline; text-align: center;"><span><c:out
													value="${command.workDefinitionDto.workcode}"></c:out></span></a>
									</div>
									<c:choose>
										<c:when
											test="${command.taskName eq 'Initiator' && command.flagForSendBack eq 'SEND_BACK' }">
											<label class="col-sm-2 control-label"><spring:message
													code="work.estimate.approval.edit.estimate" /></label>
											<div class="col-sm-4">
												<a class="text-center" href="#"
													onclick="getEditWorkEstimate(${command.workDefinitionDto.workId},'${command.estimateMode}')"
													style="text-decoration: underline; text-align: center;"><span><c:out
															value="${command.workDefinitionDto.workcode}"></c:out></span></a>
											</div>
										</c:when>
										<c:otherwise>
											<label class="col-sm-2 control-label"><spring:message
													code="work.estimate.approval.view.estimate" /></label>
											<div class="col-sm-4">
												<a class="text-center" href="#"
													onclick="getEditWorkEstimate(${command.workDefinitionDto.workId},'${command.estimateMode}')"
													style="text-decoration: underline; text-align: center;"><span><c:out
															value="${command.workDefinitionDto.workcode}"></c:out></span></a>
											</div>
										</c:otherwise>
									</c:choose>
								</div>
							</div>
						</div>
					</div>
					<div class="panel panel-default">
						<div class="panel-heading">
							<h4 class="panel-title">
								<a data-target="#a1" data-toggle="collapse" class=""
									data-parent="#accordion_single_collapse" href="#collapse1"><spring:message
										code="work.estimate.approval.estimate.budget.details"
										text="Budget Details" /> </a>
							</h4>
						</div>
						<div id="" class="panel-collapse ">
							<div class="panel-body">
								<div class="table-responsive clear">
									<table class="table table-striped table-bordered" id="">
										<thead>
											<tr>
												<th width="10%" scope="col" align="center"><spring:message
														code="sr.No" text="Sr.No" /></th>
												<th width="45%" scope="col" align="center"><spring:message
														code="work.def.fin.year" /></th>
												<th width="45%" scope="col" align="center"><spring:message
														code="work.estimate.approval.budget.head"
														text="Budget Head" /></th>
											</tr>
										</thead>
										<tbody>
											<c:forEach items="${command.yearDetDtosList}" var="yearDto"
												varStatus="status">
												<tr>
													<td>${status.count}</td>
													<td align="center">${yearDto.faYearFromTo}</td>
													<td align="center">${yearDto.financeCodeDesc}</td>
												</tr>
											</c:forEach>
										</tbody>
									</table>
								</div>
							</div>
						</div>

					</div>
					<jsp:include
						page="/jsp/works_management/termsAndConditionForApproval.jsp"></jsp:include>

					<apptags:CheckerAction></apptags:CheckerAction>

					<div class="form-group">
						<label class="col-sm-2 control-label "><spring:message
								code="work.mb.approval.isFinalApproval" text="" /></label>
						<form:checkbox path="finalApproval"
							cssClass="checkbox-inline col-sm-1"
							disabled="${command.taskName eq 'Initiator'}" />
					</div>
				</div>
				<div class="text-center clear padding-10">
					<button type="button" id="save" class="btn btn-success"
						onclick="showConfirmBoxForApproval(this);">
						<spring:message code="mileStone.submit" text="" />
					</button>
					<button type="button" class="button-input btn btn-danger"
						name="button-Cancel" value="Cancel"
						onclick="window.location.href='AdminHome.html'" id="button-Cancel">
						<spring:message code="scheme.master.back" text="" />
					</button>
				</div>
			</form:form>
		</div>
	</div>
</div>

