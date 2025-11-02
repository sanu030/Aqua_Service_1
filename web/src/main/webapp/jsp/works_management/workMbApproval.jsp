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
	src="js/works_management/workMbApproval.js"></script>
<script type="text/javascript"
	src="js/works_management/measurementBook.js"></script>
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
				<spring:message code="work.mb.approval.title"
					text="RA Bill Approval" />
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
			<form:form action="WorkMBApproval.html" cssClass="form-horizontal"
				name="WorkMBApproval" id="WorkMBApproval">
				<jsp:include page="/jsp/tiles/validationerror.jsp" />

				<div
					class="warning-div error-div alert alert-danger alert-dismissible"
					id="errorDiv" style="display: none;"></div>
				<form:hidden path="saveMode" id="saveMode" />
				<form:hidden path="mbTaskName" id="mbTaskName" />

				<div class="panel-group accordion-toggle"
					id="accordion_single_collapse">
					<div class="panel panel-default">
						<div class="panel-heading">
							<h4 class="panel-title">
								<a data-target="#a1" data-toggle="collapse" class=""
									data-parent="#accordion_single_collapse" href="#a1"><spring:message
										code="work.ra.bill.details" text="RA Bill Details" /> </a>
							</h4>
						</div>
						<div id="a1" class="panel-collapse ">
							<div class="panel-body">
								<div class="form-group">
									<label class="col-sm-2 control-label required-control"><spring:message
											code="project.master.dept" /></label>
									<div class="col-sm-4">
										<form:input path="department.dpDeptdesc" id="department"
											type="text" class="form-control " disabled="true" />
									</div>
								</div>
								<div class="form-group">
									<apptags:textArea labelCode="project.master.projname"
										path="definitionDto.projName" isReadonly="true"></apptags:textArea>

									<apptags:input labelCode="work.def.workname"
										path="definitionDto.workName" isReadonly="true"></apptags:input>
								</div>

								<div class="form-group">
									<apptags:date labelCode="work.order.contract.from.date"
										datePath="contractFromDate" fieldclass="" isDisabled="true"></apptags:date>
									<apptags:date labelCode="work.order.contract.to.date"
										datePath="contractToDate" fieldclass="" isDisabled="true"></apptags:date>
								</div>
							</div>
						</div>
					</div>

					<div class="panel panel-default">
						<div class="panel-heading">
							<h4 class="panel-title">
								<a data-target="#a2" data-toggle="collapse" class=""
									data-parent="#accordion_single_collapse" href="#a2"><spring:message
										code="work.mb.approval.mbdetails" text="Details Of MB" /> </a>
							</h4>
						</div>
						<div id="a2" class="panel-collapse ">
							<div class="panel-body">
								<div class="table-responsive clear">
									<table class="table table-striped table-bordered" id="">
										<thead>
											<tr>
												<th width="25%" align="center"><spring:message code=""
														text="MB No."></spring:message></th>
												<th width="25%" align="center"><spring:message code=""
														text="MB Date"></spring:message></th>
												<th width="25%" align="center"><spring:message code=""
														text="Engineer Name"></spring:message></th>
												<th width="12%" align="center"><spring:message code=""
														text="Abstract Sheet Report"></spring:message></th>
												<th width="13%" align="center"><spring:message code=""
														text="Action"></spring:message></th>
											</tr>
										</thead>
										<tbody>
											<c:forEach items="${command.measureMentBookMastDtosList}"
												var="mbDetails">
												<tr>
													<td>${mbDetails.workMbNo}</td>
													<td>${mbDetails.mbTakenDate}</td>
													<td> ${mbDetails.workAssigneeName}</td>
													<td class="text-center">
														<button type="button" class="btn btn-warning btn-sm"
															onClick="viewMbAbstractSheet(${mbDetails.workMbId});"
															title="Abstract Report">
															<i class="fa fa-print"></i>
														</button>
													</td>
													<td class="text-center"><c:choose>
															<c:when
																test="${(command.mbTaskName eq 'Initiator') && (command.flagForSendBack eq 'SEND_BACK')}">
																<button type="button" class="btn btn-success btn-sm"
																	onClick="getEditMB(${mbDetails.workMbId},'${command.estimateMode}');"
																	title="Edit Work Order">
																	<i class="fa fa-pencil"></i>
																</button>
															</c:when>
															<c:otherwise>
																<button type="button" class="btn btn-blue-2 btn-sm"
																	onClick="getEditMB(${mbDetails.workMbId},'${command.estimateMode}');"
																	title="View">
																	<i class="fa fa-eye"></i>
																</button>
															</c:otherwise>
														</c:choose></td>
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
					<!-- Start Of Create Memo Section -->

					<div class="panel panel-default">
						<div class="panel-heading">
							<h4 class="panel-title">
								<a data-target="#a3" data-toggle="collapse" class="collapsed"
									data-parent="#accordion_single_collapse" href="#a3"><spring:message
										code="work.vigilance.inspection.details"
										text="Inspection Details" /></a>
							</h4>
						</div>
						<div id="a3" class="panel-collapse collapse in">
							<div class="panel-body">

								<div class="form-group">
									<label class="col-sm-2 control-label required-control"><spring:message
											code="work.vigilance.inspection.required"
											text="Inspection Required" /></label>
									<div class="col-sm-4">
										<form:select path="" cssClass="form-control" id="inspRequired"
											onchange="getInspRequired();">
											<form:option value="">
												<spring:message code='master.selectDropDwn' />
											</form:option>
											<form:option value="Y">
												<spring:message
													code="work.vigilance.inspection.required.yes" text="Yes" />
											</form:option>
											<form:option value="N">
												<spring:message code="work.vigilance.inspection.required.no"
													text="No" />
											</form:option>
										</form:select>
									</div>
								</div>

								<div class="form-group">
									<label class="control-label col-sm-2"><spring:message
											code="work.vigilance.mb.bill.no" text="MB No." /></label>
									<div class="col-sm-4">
										<form:input path="vigilanceDto.referenceNumber"
											id="vigilenceReferenceNo" type="text"
											class="form-control preventSpace" disabled="true" />
									</div>

									<label class="col-sm-2 control-label"><spring:message
											code="work.vigilance.memo.date" text="Memo Date" /></label>
									<div class="col-sm-4">
										<div class="input-group">
											<form:input path="vigilanceDto.memoDate"
												cssClass="form-control datepicker mandColorClass"
												id="memoDate" readonly="true" disabled="true" />
											<label class="input-group-addon" for="memoDate"><i
												class="fa fa-calendar"></i><span class="hide"> <spring:message
														code="" text="icon" /></span><input type="hidden" id=memoDate></label>
										</div>
									</div>
								</div>
								<div class="form-group">
									<label class="col-sm-2 control-label "><spring:message
											code="work.vigilance.inspection.done.date"
											text="Inspection Done Date" /></label>
									<div class="col-sm-4">
										<div class="input-group">
											<form:input path="vigilanceDto.inspectionDate"
												cssClass="form-control datepicker mandColorClass"
												id="inspectionDate" readonly="true" disabled="true" />
											<label class="input-group-addon" for="inspectionDate"><i
												class="fa fa-calendar"></i><span class="hide"> <spring:message
														code="" text="icon" /></span><input type="hidden"
												id=inspectionDate></label>
										</div>
									</div>
									<label class="col-sm-2 control-label required-control "><spring:message
											code="work.vigilance.memo.type" text="Memo Type" /></label>
									<div class="col-sm-4">
										<form:select path="vigilanceDto.memoType"
											cssClass="form-control mandColorClass " id="memoType"
											onchange="getMemoType();">
											<form:option value="">
												<spring:message code='master.selectDropDwn' />
											</form:option>
											<form:option value="A">
												<spring:message code="work.vigilance.actionable"
													text="Actionable" />
											</form:option>
											<form:option value="I">
												<spring:message code="work.vigilance.informational"
													text="Informational" />
											</form:option>
										</form:select>
									</div>
								</div>
							</div>
						</div>

					</div>

					<!-- End Of Create Memo Section -->
					<apptags:CheckerAction></apptags:CheckerAction>
				</div>
				<div class="text-center clear padding-10">
					<button type="button" id="save" class="btn btn-success"
						onclick="showConfirmBoxForMbApproval(this);">
						<spring:message code="master.save" text="" />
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

