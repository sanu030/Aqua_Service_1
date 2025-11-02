<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/works_management/schemeMaster.js"></script>
<script type="text/javascript" src="js/mainet/file-upload.js"></script>
<link href="assets/libs/jquery-datatables/css/dataTables.bootstrap.css"
	rel="stylesheet" type="text/css" />
<script src="assets/libs/jquery-datatables/js/jquery.dataTables.min.js"></script>
<script src="assets/libs/jquery-datatables/js/dataTables.bootstrap.js"></script>

<apptags:breadcrumb></apptags:breadcrumb>
<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>
				<spring:message code="scheme.master.title" text="" />
			</h2>
			<div class="additional-btn">
				<a href="#" data-toggle="tooltip" data-original-title="Help"><i
					class="fa fa-question-circle fa-lg"></i></a>
			</div>
		</div>
		<div class="widget-content padding">

			<div class="mand-label clearfix">
				<span><spring:message code="" text="" /> <i
					class="text-red-1">*</i> <spring:message code="" text="" /></span>
			</div>
			<form:form action="WmsSchemeMaster.html" class="form-horizontal"
				name="wmsSchemeMaster" id="wmsSchemeMaster">
				<!-- Start Validation include tag -->
				<form:hidden path="saveMode" id="saveMode" />
				<form:hidden path="cpdMode" id="cpdMode" />
				<div class="panel-group accordion-toggle"
					id="accordion_single_collapse">
					<div class="panel panel-default">
						<div class="panel-heading">
							<h4 type="h4" class="panel-title">
								<a data-target="#a1" data-toggle="collapse" class="collapsed"
									data-parent="#accordion_single_collapse" href="#collapse1"><spring:message
										code="" text="Scheme Master" /></a>
							</h4>
						</div>
						<div id="a1" class="panel-collapse collapse in">
							<div class="panel-body">
								<div class="form-group">
									<apptags:input labelCode="scheme.master.schemecode"
										path="schemeMasterDTO.wmSchCode" isDisabled="true"
										maxlegnth="10" cssClass="form control mandcolour"></apptags:input>
								</div>
								<div class="form-group">
									<apptags:textArea labelCode="scheme.master.schemename.eng"
										path="schemeMasterDTO.wmSchNameEng" isReadonly="true"></apptags:textArea>
									<apptags:textArea labelCode="scheme.master.schemename.reg"
										path="schemeMasterDTO.wmSchNameReg" isReadonly="true"></apptags:textArea>
								</div>
								<div class="form-group">
									<apptags:date fieldclass="datepicker"
										labelCode="scheme.master.startdate"
										datePath="schemeMasterDTO.wmSchStrDate"
										cssClass="mandColorClass custDate " readonly="true"></apptags:date>
									<apptags:date fieldclass="datepicker"
										labelCode="scheme.master.enddate"
										datePath="schemeMasterDTO.wmSchEndDate" cssClass="custDate"
										readonly="true"></apptags:date>
								</div>
								<div class="form-group">
									<apptags:input labelCode="scheme.master.project.expenditure"
										path="schemeMasterDTO.wmSchPRev" cssClass=" text-right"
										isDisabled="true"></apptags:input>
									<label class="col-sm-2 control-label"><spring:message
											code="scheme.master.fund"></spring:message></label>
									<c:choose>
										<c:when test="${command.cpdMode eq 'L'}">
											<div class="col-sm-4">
												<form:select path="schemeMasterDTO.wmSchFund"
													cssClass="form-control" id="wmSchFund" disabled="true">
													<form:option value="">
														<spring:message code='master.selectDropDwn' />
													</form:option>
													<c:forEach items="${command.fundList}" var="fundMaster">
														<form:option value="${fundMaster.key}"
															code="${fundMaster.key}">${fundMaster.value}</form:option>
													</c:forEach>
												</form:select>
											</div>
										</c:when>
										<c:otherwise>
											<div class="col-sm-4">
												<form:input path="schemeMasterDTO.schFundName"
													cssClass="form-control" readonly="true" />
											</div>
										</c:otherwise>
									</c:choose>
								</div>
								<div class="form-group">
									<apptags:textArea labelCode="scheme.master.description"
										path="schemeMasterDTO.wmSchDesc" cssClass="" isReadonly="true"></apptags:textArea>
								</div>
							</div>
						</div>
					</div>
					<div class="table-responsive clear">
						<table class="table table-striped table-bordered"
							id="schemeProjectView">
							<thead>
								<tr>
									<th width="10%" align="center"><spring:message
											code="sr.No" text="Sr.No" /></th>
									<th width="20%" align="center"><spring:message
											code="project.master.projname" text="" /></th>
									<th width="20%" align="center"><spring:message
											code="project.master.projdesc" text="" /></th>
									<th width="20%" align="center"><spring:message
											code="project.master.startdate" text="" /></th>
									<th width="20%" align="center"><spring:message
											code="project.master.enddate" text="" /></th>
									<th width="10%" align="center"><spring:message
											code="sor.action" text="Action" /></th>
								</tr>
							</thead>
							<tbody>
								<c:forEach items="${command.projectMasterDtos}"
									var="projectMasterDto" varStatus="status">
									<tr>
										<td>${status.count}</td>
										<td>${projectMasterDto.projNameEng}</td>
										<td>${projectMasterDto.projDescription}</td>
										<td align="center">${projectMasterDto.startDateDesc}</td>
										<td align="center">${projectMasterDto.endDateDesc}</td>

										<td class="text-center">
											<button type="button" class="btn btn-blue-2 btn-sm"
												onClick="viewProject(${projectMasterDto.projId})"
												title="View">
												<i class="fa fa-eye"></i>
											</button>
										</td>
									</tr>
								</c:forEach>
							</tbody>
						</table>
					</div>

					<div class="text-center clear padding-10">
						<button type="button" class="button-input btn btn-danger"
							name="button-Cancel" value="Cancel" style=""
							onclick="backProjectMasterForm();" id="button-Cancel">
							<spring:message code="scheme.master.back" text="" />
						</button>

					</div>
				</div>
			</form:form>
		</div>
	</div>
</div>







