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
	src="js/works_management/measurementBook.js"></script>
<script type="text/javascript" src="js/mainet/file-upload.js"></script>
<link href="assets/libs/jquery-datatables/css/dataTables.bootstrap.css"
	rel="stylesheet" type="text/css" />
<script src="assets/libs/jquery-datatables/js/jquery.dataTables.min.js"></script>
<script src="assets/libs/jquery-datatables/js/dataTables.bootstrap.js"></script>
<%
    response.setContentType("text/html; charset=utf-8");
%>
<script>
	jQuery('#tab1').addClass('active');
</script>
<apptags:breadcrumb></apptags:breadcrumb>
<!-- Start Content here -->
<div class="content">
	<!-- Start Main Page Heading -->
	<div class="widget">
		<div class="widget-header">
			<h2>
				<spring:message code="mb.title" text="Measurement Book" />
			</h2>
			<div class="additional-btn">
				<a href="#" data-toggle="tooltip" data-original-title="Help"><i
					class="fa fa-question-circle fa-lg"></i></a>
			</div>
		</div>

		<div class="widget-content padding">
			<div class="mand-label clearfix">
				<span><spring:message code="leadlift.master.fieldmand"
						text="Field with" /> <i class="text-red-1">*</i> <spring:message
						code="leadlift.master.ismand" text="is mandatory" /></span>
			</div>
			<form:form action="MeasurementBook.html" class="form-horizontal"
				name="measurementBook" id="measurementBook">
				<!-- Start Validation include tag -->
				<form:hidden path="requestFormFlag" id="requestFormFlag" />
				<form:hidden path="cpdModeCatSor" id="cpdModeCatSor" />
				<form:hidden path="" id="saveMode" value="${command.saveMode}" />
				<jsp:include page="/jsp/tiles/validationerror.jsp" />
				<jsp:include page="/jsp/works_management/measurementBookTab.jsp" />
				<div
					class="warning-div error-div alert alert-danger alert-dismissible"
					id="errorDiv"></div>
				<div class="panel-group accordion-toggle"
					id="accordion_single_collapse">
					<div class="panel panel-default">
						<div class="panel-heading">
							<h4 class="panel-title">
								<a data-target="#a1" data-toggle="collapse" class="collapsed"
									data-parent="#accordion_single_collapse" href="#a1"><spring:message
										code="" text="Work Order Information" /></a>
							</h4>
						</div>
						<div id="a1" class="panel-collapse collapse in">
							<div class="panel-body">
								<div class="form-group">
									<label for="" class="col-sm-2 control-label required-control"><spring:message
											code="work.assignee.orderNo" text="Work Order No." /></label>
									<div class="col-sm-4">
										<form:select path="workOrderDto.workId"
											cssClass="form-control chosen-select-no-results mandColorClass"
											id="" data-rule-required="true" disabled="true">
											<form:option value="">
												<spring:message code='master.selectDropDwn' />
											</form:option>
											<c:forEach items="${command.workOrderDtoList}" var="lookUp">
												<form:option value="${lookUp.workId}" code="">${lookUp.workOrderNo}</form:option>
											</c:forEach>
										</form:select>
									</div>


									<label for="" class="col-sm-2"><spring:message
											code="work.order.contract.no" text="Contract No." /> </label>
									<div class="col-sm-4">
										<form:input path="workOrderDto.contractMastDTO.contNo"
											cssClass="form-control" readonly="true" id="" />
									</div>
								</div>

								<div class="form-group">
									<label for="" class="col-sm-2"><spring:message
											code="mb.WorkOrderAmount" text="Work Order Amount" /></label>
									<div class="col-sm-4">
										<form:input path="workOrderDto.contractAmount"
											cssClass="form-control" readonly="true" id="" />
									</div>

									<label for="" class="col-sm-2"><spring:message
											code="mb.WorkOrderAgreementDate"
											text="Work Order Agreement Date " /> </label>
									<div class="col-sm-4">
										<form:input path="workOrderDto.startDate"
											cssClass="form-control dates" readonly="true" id="" />
									</div>
								</div>
								<div class="form-group">
									<label for="" class="col-sm-2"><spring:message code=""
											text="Agreement From Date" /></label>
									<div class="col-sm-4">
										<form:input path="workOrderDto.contractFromDate"
											cssClass="form-control dates" readonly="true" id="StartDate" />
									</div>

									<label for="" class="col-sm-2"><spring:message code=""
											text="Agreement To Date" /> </label>
									<div class="col-sm-4">
										<form:input path="workOrderDto.contractToDate"
											cssClass="form-control dates" readonly="true" id="EndDate" />
									</div>
								</div>
							</div>
						</div>
					</div>

					<div class="panel panel-default">
						<div class="panel-heading">
							<h4 class="panel-title">
								<a data-target="#a2" data-toggle="collapse" class="collapsed"
									data-parent="#accordion_single_collapse" href="#a2"><spring:message
										code="mb.MbInfo" text="Measurement Information" /></a>
							</h4>
						</div>
						<div id="a2" class="panel-collapse collapse in">
							<div class="panel-body">
								<div class="form-group">
									<%-- <label for="" class="col-sm-2 control-label required-control"><spring:message
											code="mb.MeasurementBroughtDate"
											text="Measurement Brought Date" /></label>
									<div class="col-sm-4">
										<form:input path="mbMasDto.workMbBroDate"
											cssClass="form-control datepicker" id="workMbBroDate" />
									</div> --%>

									<label for="" class="col-sm-2 control-label required-control"><spring:message
											code="mb.ActualMeasurementTakenDate"
											text="Actual Measurement Taken Date" /> </label>
									<div class="col-sm-4">
										<form:input path="mbMasDto.workMbTakenDate"
											cssClass="form-control datepicker" id="workMbTakenDate" />
									</div>
								</div>

								<div class="form-group">
									<label for="" class="col-sm-2"><spring:message
											code="mb.LedgerNo" text="Ledger No." /></label>
									<div class="col-sm-4">
										<form:input path="mbMasDto.ledgerNo"
											Class="form-control hasNumber" id="" />
									</div>

									<label for="" class="col-sm-2"><spring:message
											code="mb.PageNo" text="Page No." /> </label>
									<div class="col-sm-4">
										<form:input path="mbMasDto.pageNo"
											Class="form-control hasNumber" id="" />
									</div>
								</div>

								<div class="form-group">
									<label for="" class="col-sm-2"><spring:message
											code="scheme.master.description" text="Description" /></label>
									<div class="col-sm-4">
										<form:input path="mbMasDto.description"
											cssClass="form-control" id="" />
									</div>
									<c:if test="${command.saveMode eq 'V'}">
										<label for="" class="col-sm-2"><spring:message code=""
												text="Engineer Name" /></label>
										<div class="col-sm-4">
											<form:textarea path="workOrderDto.workAssigneeName"
												cssClass="form-control" id="" readonly="true" />
										</div>
									</c:if>
									<c:if test="${command.saveMode ne 'V'}">
										<label class="col-sm-2  control-label required-control"><spring:message
												code="work.order.employee.enginner.name"
												text="Engineer Name" /></label>
										<div class="col-sm-4">
											<form:select path="mbMasDto.mbMultiSelect"
												class="form-control mandColorClass" multiple="multiple"
												id="empId" disabled="${command.requestFormFlag eq 'AP'}">
												<form:option value="">Select</form:option>
												<c:forEach items="${command.employeeList}"
													var="employeeList">
													<form:option value="${employeeList.empId}"
														label="${employeeList.empname} => ${employeeList.designation.dsgname}"></form:option>
												</c:forEach>
											</form:select>
										</div>
									</c:if>
								</div>
							</div>
						</div>
					</div>

					<div class="panel panel-default" id="selectedItems">
						<div class="panel-heading">
							<h4 class="panel-title">
								<a data-target="#a3" data-toggle="collapse" class="collapsed"
									data-parent="#accordion_single_collapse" href="#a3"> <spring:message
										code="mb.SelectWorkOrderItemsMb"
										text="Select Work Order Items for Measurement Book" /></a>
							</h4>
						</div>

						<c:if test="${command.saveMode ne 'V'}">
							<div class="col-sm-4">
								<a class="text-center" href="#"
									onclick="openMBEstimateForm(this);"
									style="text-decoration: underline; text-align: center;"><span><c:out
											value="Add Estimate"></c:out></span></a>
							</div>
						</c:if>


						<div id="a3" class="panel-collapse collapse in">
							<div class="panel-body">
								<c:set var="d" value="0" scope="page" />
								<div class="table-responsive clear">
									<table class="table table-bordered table-striped"
										id="datatables">
										<c:choose>
											<c:when test="${cpdModeCatSor eq 'N'}">
												<thead>
													<tr>
														<th scope="col" width="10%" align="center"><spring:message
																code="sor.select" text="Select" /></th>
														<th scope="col" width="15%" align="center"><spring:message
																code="work.estimate.work.estimate.number"
																text="Work Estimate No." /></th>
														<th scope="col" width="15%" align="center"><spring:message
																code="mb.sorNonSor" text="SOR/Non-SOR" /></th>
														<th scope="col" width="15%" align="center"><spring:message
																code="sor.category" text="Chapter" /></th>
														<th scope="col" width="15%" align="center"><spring:message
																code="sor.subCategory" text="SubCategory" /></th>
														<th scope="col" width="10%" align="center"><spring:message
																code="sor.item.code" text="Item Code" /></th>
														<th scope="col" width="30%" align="center"><spring:message
																code="work.estimate.item.desc" text="Description" /></th>
														<th scope="col" width="10%" align="center"><spring:message
																code="sor.unit" text="Unit" /></th>
														<th scope="col" width="10%" align="center"><spring:message
																code="mb.BillofQuantity" text="Bill of Quantity" /></th>
														<th scope="col" width="15%" align="center"><spring:message
																code="leadlift.master.charges" text="Rate" /></th>
													</tr>
												</thead>
											</c:when>
											<c:otherwise>
												<thead>
													<tr>
														<th scope="col" width="10%" align="center"><spring:message
																code="sor.select" text="Select" /></th>
														<th scope="col" width="15%" align="center"><spring:message
																code="work.estimate.work.estimate.number"
																text="Work Estimate No." /></th>
														<th scope="col" width="10%" align="center"><spring:message
																code="mb.sorNonSor" text="SOR/Non-SOR" /></th>
														<th scope="col" width="15%" align="center"><spring:message
																code="sor.category" text="Category" /></th>
														<th scope="col" width="10%" align="center"><spring:message
																code="sor.item.code" text="Item Code" /></th>
														<th scope="col" width="20%" align="center"><spring:message
																code="work.estimate.item.desc" text="Description" /></th>
														<th scope="col" width="10%" align="center"><spring:message
																code="sor.unit" text="Unit" /></th>
														<th scope="col" width="10%" align="center"><spring:message
																code="mb.BillofQuantity" text="Bill of Quantity" /></th>
														<th scope="col" width="10%" align="center"><spring:message
																code="leadlift.master.charges" text="Rate" /></th>
													</tr>
												</thead>
											</c:otherwise>
										</c:choose>

										<tbody>
											<c:forEach items="${command.estimateMasDtoList}" var="mstDto">
												<tr>
													<form:hidden path="estimateMasDtoList[${d}].workEstemateId" />
													<form:hidden path="estimateMasDtoList[${d}].estimateType" />
													<td align="center"><form:checkbox
															path="estimateMasDtoList[${d}].checkBox" id="check${d}" /></td>
													<td>${mstDto.workeEstimateNo}</td>
													<td>${mstDto.workMbFlag}</td>
													<td><form:select
															path="estimateMasDtoList[${d}].sordCategory"
															class="form-control" readonly="true" disabled="true">
															<form:option value="0">
																<spring:message code="holidaymaster.select" />
															</form:option>
															<c:forEach items="${command.getLevelData('WKC')}"
																var="lookUp">
																<form:option value="${lookUp.lookUpId}"
																	code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
															</c:forEach>
														</form:select></td>
													<c:if test="${cpdModeCatSor eq 'N'}">
														<td>${mstDto.sordSubCategory}</td>
													</c:if>

													<td align="right">${mstDto.sorDIteamNo}</td>
													<td>${mstDto.sorDDescription}</td>
													<td>${mstDto.sorIteamUnitDesc}</td>
													<td align="right">${mstDto.workEstimQuantity}</td>
													<td align="right">${mstDto.sorBasicRate}</td>
												</tr>
												<c:set var="d" value="${d + 1}" scope="page" />
											</c:forEach>
										</tbody>
									</table>
								</div>


							</div>
						</div>
					</div>
					<div class="text-center clear padding-10">
						<c:choose>
							<c:when
								test="${command.requestFormFlag eq 'AP' || command.saveMode eq 'AP' }">
								<button type="button" class="button-input btn btn-danger"
									name="button-Cancel" onclick="backToApprvForm();"
									id="backButton">
									<spring:message code="scheme.master.back" text="" />
								</button>
							</c:when>
							<c:otherwise>
								<button type="button" class="button-input btn btn-danger"
									name="button-Cancel"
									onclick="window.location.href='MeasurementBook.html'"
									id="backButton">
									<spring:message code="scheme.master.back" text="" />
								</button>
							</c:otherwise>
						</c:choose>

						<c:if
							test="${command.saveMode eq 'E' || command.saveMode eq 'C' }">
							<button type="button" id="save" class="btn btn-success"
								onclick="addSelectedItems(this);">
								<spring:message code="" text="Save & Continue" />
							</button>
						</c:if>

					</div>

				</div>
			</form:form>
		</div>
	</div>
</div>
