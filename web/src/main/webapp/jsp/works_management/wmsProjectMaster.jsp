<!-- Start JSP Necessary Tags -->
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<!-- End JSP Necessary Tags -->
<script type="text/javascript"
	src="js/works_management/wmsprojectmaster.js"></script>

<link href="assets/libs/jquery-datatables/css/dataTables.bootstrap.css"
	rel="stylesheet" type="text/css" />
<script src="assets/libs/jquery-datatables/js/jquery.dataTables.min.js"></script>
<script src="assets/libs/jquery-datatables/js/dataTables.bootstrap.js"></script>

<!-- Start breadcrumb Tags -->
<apptags:breadcrumb></apptags:breadcrumb>
<!-- End breadcrumb Tags -->

<!-- Start Content here -->
<div class="content">
	<!-- Start Main Page Heading -->
	<div class="widget">
		<div class="widget-header">
			<h2>
				<spring:message code="project.master.projectsastersummary" text="" />
			</h2>
			<div class="additional-btn">
				<a href="#" data-toggle="tooltip" data-original-title="Help"><i
					class="fa fa-question-circle fa-lg"></i></a>
			</div>
		</div>
		<!-- End Main Page Heading -->
		<!-- Start Widget Content -->
		<div class="widget-content padding">

			<!-- Start mand-label -->

			<!-- End mand-label -->

			<!-- Start Form -->
			<form:form action="WmsProjectMaster.html" class="form-horizontal"
				name="wmsProjectMaster" id="wmsProjectMaster">
				<!-- Start Validation include tag -->
				<div
					class="warning-div error-div alert alert-danger alert-dismissible"
					id="errorDiv"></div>
				<!-- End Validation include tag -->

				<div class="panel-group accordion-toggle"
					id="accordion_single_collapse">

					<!-- Start Each Section -->
					<div class="panel panel-default">
						<div class="panel-heading">
							<h4 class="panel-title">
								<a data-toggle="" class=""
									data-parent="#accordion_single_collapse" href="#a1"><spring:message
										code="project.master.title" /> </a>
							</h4>
						</div>
						<div id="a2" class="panel-collapse collapse in">
							<div class="panel-body">
								<div class="form-group">
									<apptags:input labelCode="project.master.projcode"
										path="wmsProjectMasterDto.projCode" cssClass="mandColorClass"></apptags:input>
									<apptags:input labelCode="project.master.projname"
										path="wmsProjectMasterDto.projNameEng"
										cssClass="mandColorClass"></apptags:input>
								</div>

								<div class="form-group">
									<apptags:date fieldclass="datepicker"
										datePath="wmsProjectMasterDto.projStartDate"
										labelCode="project.master.startdate"
										cssClass="mandColorClass custDate"></apptags:date>
									<apptags:date fieldclass="datepicker"
										datePath="wmsProjectMasterDto.projEndDate"
										labelCode="project.master.enddate"
										cssClass="mandColorClass custDate"></apptags:date>
								</div>
							</div>
						</div>
					</div>
					<!-- End Each Section -->

					<!-- Start button -->
					<div class="text-center clear padding-10">

						<button class="btn btn-blue-2 search" id="searchProjecmaster"
							type="button">
							<i class="button-input"></i>
							<spring:message code="project.master.search" text="" />
						</button>
						<button class="btn btn-success add"
							onclick="openAddProjectMaster('WmsProjectMaster.html','AddProjectMaster');"
							type="button">
							<i class="button-input"></i>
							<spring:message code="project.master.add" text="" />
						</button>
						<button type="button" class="button-input btn btn-warning"
						name="button-Cancel" value="Cancel"
						onclick="window.location.href='WmsProjectMaster.html'" id="button-Cancel"></i>
							<spring:message code="project.master.reset" text="Reset" />
						</button>
					</div>
					<!-- End button -->

					<div class="table-responsive clear">
						<table class="table table-striped table-bordered"
							id="projectDatatables">
							<thead>
								<tr>
									<th width="4%" align="center"><spring:message code="sr.No"
											text="Sr.No" /></th>
									<th width="10%" align="center"><spring:message
											code="project.master.projcode" text="" /></th>
									<th width="15%" align="center"><spring:message
											code="project.master.dept" text="" /></th>
									<th width="20%" align="center"><spring:message
											code="project.master.projname" text="" /></th>
									<th width="12%" align="center"><spring:message
											code="project.master.schemename" text="" /></th>
									<th width="12%" align="center"><spring:message
											code="project.master.startdate" text="" /></th>
									<th width="12%" align="center"><spring:message
											code="project.master.enddate" text="" /></th>
									<th width="15%" align="center"><spring:message
											code="sor.action" text="Action" /></th>
								</tr>
							</thead>
							<tbody>
								<c:forEach items="${command.projectMasterList}"
									var="projectMasterDto" varStatus="status">
									<tr>
										<td>${status.count}</td>
										<td>${projectMasterDto.projCode}</td>
										<td>${projectMasterDto.departmentName}</td>
										<td>${projectMasterDto.projNameEng}</td>
										<td>${projectMasterDto.schemeName}</td>
										<td align="center">${projectMasterDto.startDateDesc}</td>
										<td align="center">${projectMasterDto.endDateDesc}</td>
										<td class="text-center">
											<button type="button" class="btn btn-blue-2 btn-sm"
												onClick="showGridOption(${projectMasterDto.projId} , 'V')"
												title="View">
												<i class="fa fa-eye"></i>
											</button>
											<button type="button" class="btn btn-success btn-sm"
												onClick="showGridOption(${projectMasterDto.projId}, 'E')"
												title="Edit Work Order">
												<i class="fa fa-pencil"></i>
											</button>
											<button type="button" class="btn btn-danger btn-sm"
												onClick="showGridOption(${projectMasterDto.projId} , 'D')"
												title='Delete'>
												<i class="fa fa-trash aria-hidden='true'"></i>
											</button>
										</td>
									</tr>
								</c:forEach>
							</tbody>
						</table>
					</div>

					<!-- End Each Section -->
				</div>
			</form:form>
			<!-- End Form -->
		</div>
		<!-- End Widget Content here -->
	</div>
	<!-- End Widget  here -->
</div>
<!-- End of Content -->