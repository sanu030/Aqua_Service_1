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
<script type="text/javascript" src="js/works_management/schemeMaster.js"></script>
<script type="text/javascript"
	src="js/mainet/jQueryMaskedInputPlugin.js"></script>
<link href="assets/libs/jquery-datatables/css/dataTables.bootstrap.css"
	rel="stylesheet" type="text/css" />
<script src="assets/libs/jquery-datatables/js/jquery.dataTables.min.js"></script>
<script src="assets/libs/jquery-datatables/js/dataTables.bootstrap.js"></script>


<apptags:breadcrumb></apptags:breadcrumb>


<!-- Start Content here -->
<div class="content">
	<!-- Start Main Page Heading -->
	<div class="widget">
		<div class="widget-header">
			<h2>
				<spring:message code="scheme.master.summary" text="" />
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
				name="wmsSchemeMaster" id="wmsSchemeMasterList">
				<form:hidden path="cpdMode" id="cpdMode" />
				<div
					class="warning-div error-div alert alert-danger alert-dismissible"
					id="errorDiv"></div>
				<div class="panel-group accordion-toggle"
					id="accordion_single_collapse">

					<div class="panel panel-default">
						<div class="panel-heading">
							<h4 class="panel-title">
								<a data-toggle="" class=""
									data-parent="#accordion_single_collapse" href="#a1"><spring:message
										code="scheme.master.title" /> </a>
							</h4>
						</div>
						<div id="a2" class="panel-collapse collapse in">
							<div class="panel-body">
								<div class="form-group">
									<apptags:input labelCode="scheme.master.schemename.eng"
										path="schemeMasterDTO.wmSchNameEng"></apptags:input>
								</div>
								<div class="form-group">
									<apptags:date fieldclass="datepicker"
										datePath="schemeMasterDTO.wmSchStrDate"
										labelCode="scheme.master.startdate" cssClass="custDate"></apptags:date>
									<apptags:date fieldclass="datepicker"
										datePath="schemeMasterDTO.wmSchEndDate"
										labelCode="scheme.master.enddate" cssClass="custDate"></apptags:date>
								</div>
							</div>
						</div>
					</div>
					<div class="text-center clear padding-10">
						<button class="btn btn-blue-2  search" id="searchSchemeMaster"
							type="button">
							<i class="button-input"></i>
							<spring:message code="scheme.master.search" text="" />
						</button>
						<button type="Reset" class="btn btn-warning"
							onclick="resetScheme()">
							<spring:message code="reset.msg" text="Reset" />
						</button>
						<button class="btn btn-success add"
							onclick="openAddSchemeMaster('WmsSchemeMaster.html','AddSchemeMaster');"
							type="button">
							<i class="button-input"></i>
							<spring:message code="scheme.master.add" text="" />
						</button>
					</div>
					<!-- 			<div id="grid" align="center">
						<table id="SchemeMasterGrid"></table>
						<div id="SchemeMasterPager"></div>
					</div> -->

					<div class="table-responsive clear">
						<table class="table table-striped table-bordered" id="datatables">
							<thead>
								<tr>
									<th width="5%" align="center"><spring:message code="sr.No"
											text="Sr.No" /></th>
									<th width="10%" align="center"><spring:message
											code="scheme.master.schemecode" text="" /></th>
									<th width="25%" align="center"><spring:message
											code="scheme.master.schemename.eng" text="" /></th>
									<th width="15%" align="center"><spring:message
											code="scheme.master.fund" text="" /></th>
									<th width="15%" align="center"><spring:message
											code="scheme.master.startdate" text="" /></th>
									<th width="15%" align="center"><spring:message
											code="scheme.master.enddate" text="" /></th>
									<th width="15%" align="center"><spring:message
											code="sor.action" text="Action" /></th>
								</tr>
							</thead>
							<tbody>
								<c:forEach items="${command.schemeMasterList}"
									var="schemeMasterDto" varStatus="status">
									<tr>
										<td>${status.count}</td>
										<td>${schemeMasterDto.wmSchCode}</td>
										<td>${schemeMasterDto.wmSchNameEng}</td>
										<c:if test="${command.cpdMode eq 'L'}">
											<td>${schemeMasterDto.schFundDesc}</td>
										</c:if>
										<c:if test="${command.cpdMode eq 'S'}">
											<td>${schemeMasterDto.schFundName}</td>
										</c:if>
										<td align="center">${schemeMasterDto.schStrDateDesc}</td>
										<td align="center">${schemeMasterDto.schEndDateDesc}</td>
										<td class="text-center">
											<button type="button" class="btn btn-blue-2 btn-sm"
												onClick="showGridOption(${schemeMasterDto.wmSchId} , 'V')"
												title="View">
												<i class="fa fa-eye"></i>
											</button>
											<button type="button" class="btn btn-success btn-sm"
												onClick="showGridOption(${schemeMasterDto.wmSchId}, 'E')"
												title="Edit Work Order">
												<i class="fa fa-pencil"></i>
											</button>
											<button type="button" class="btn btn-danger btn-sm"
												onClick="showGridOption(${schemeMasterDto.wmSchId} , 'D')"
												title='Delete'>
												<i class="fa fa-trash aria-hidden='true'"></i>
											</button>
										</td>
									</tr>
								</c:forEach>
							</tbody>
						</table>
					</div>
				</div>
			</form:form>
		</div>
	</div>
</div>
