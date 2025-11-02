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
	src="js/works_management/raBillGeneration.js"></script>
<link href="assets/libs/jquery-datatables/css/dataTables.bootstrap.css"
	rel="stylesheet" type="text/css" />
<script src="assets/libs/jquery-datatables/js/jquery.dataTables.min.js"></script>
<script src="assets/libs/jquery-datatables/js/dataTables.bootstrap.js"></script>
<%
    response.setContentType("text/html; charset=utf-8");
%>
<apptags:breadcrumb></apptags:breadcrumb>
<!-- Start Content here -->
<div class="content">
	<!-- Start Main Page Heading -->
	<div class="widget">
		<div class="widget-header">
			<h2>
				<spring:message code="" text="Running Account Bill" />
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
			<form:form action="raBillGeneration.html" class="form-horizontal"
				name="raBillGeneration" id="raBillGeneration">
				<!-- Start Validation include tag -->
				<form:hidden path="status" id="status" />
				<form:hidden path="" id="saveMode" value="${command.saveMode}" />
				<form:input type="hidden" path="removeTaxDetIds"
					id="removeTaxDetIds" />
				<jsp:include page="/jsp/tiles/validationerror.jsp" />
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
										code="" text="Project Information" /></a>
							</h4>
						</div>
						<div id="a1" class="panel-collapse collapse in">
							<div class="panel-body">


								<div class="form-group">
									<label class="col-sm-2 control-label "><spring:message
											code="project.master.projname" /></label>
									<div class="col-sm-4">
										<form:input path="projMasDto.projNameEng" id=""
											class="form-control mandColorClass dates" readonly="true" />
									</div>
									<label class="col-sm-2 control-label"><spring:message
											code="work.estimate.work.name" /></label>

									<div class="col-sm-4">
										<form:input path="workDefDto.workName" id=""
											class="form-control mandColorClass dates" readonly="true" />
									</div>

								</div>
								<div class="form-group">
									<label for="" class="col-sm-2 control-label required-control"><spring:message
											code="work.assignee.orderNo" text="Work Order No." /></label>

									<div class="col-sm-4">
										<form:input path="orderDto.workOrderNo" id=""
											class="form-control mandColorClass dates" readonly="true" />
									</div>


								</div>
							</div>
						</div>
					</div>
					<div class="panel panel-default">
						<div class="panel-heading">
							<h4 class="panel-title">
								<a data-target="#a2" data-toggle="collapse" class="collapsed"
									data-parent="#accordion_single_collapse" href="#a2"> <spring:message
										code="" text="Previous Running Bill Information" /></a>
							</h4>
						</div>

						<div id="a2" class="panel-collapse collapse in">
							<div class="panel-body">
								<div class="table-responsive clear">
									<table class="table table-bordered table-striped" id="previous">

										<thead>
											<tr>
												<th scope="col" width="10%" align="center"><spring:message
														code="" text="RA Date" /></th>
												<th scope="col" width="15%" align="center"><spring:message
														code="" text="RA Bill No." /></th>
												<th scope="col" width="15%" align="center"><spring:message
														code="" text="RA Bill Amount" /></th>
												<th scope="col" width="15%" align="center"><spring:message
														code="" text="Tax Amount" /></th>
												<th scope="col" width="15%" align="center"><spring:message
														code="" text="Total Paid Amount" /></th>
												<th scope="col" width="10%" align="center"><spring:message
														code="" text="Remark" /></th>
												<%-- <th scope="col" width="30%" align="center"><spring:message
														code="" text="Action" /></th> --%>

											</tr>
										</thead>



										<tbody>
											<c:forEach items="${command.raBillList}" var="mstDto">
												<tr>
													<td align="center">${mstDto.raDate}</td>
													<td>${mstDto.raBillno}</td>
													<td align="right">${mstDto.raBillAmt}</td>
													<td align="right">${mstDto.raTaxAmt}</td>
													<td align="right">${mstDto.raPaidAmt}</td>
													<td>${mstDto.raRemark}</td>
												</tr>
											</c:forEach>
										</tbody>
									</table>
								</div>


							</div>
						</div>
					</div>

					<div class="panel panel-default" id="selectedItems">
						<div class="panel-heading">
							<h4 class="panel-title">
								<a data-target="#a3" data-toggle="collapse" class="collapsed"
									data-parent="#accordion_single_collapse" href="#a3"> <spring:message
										code="" text="MB Not Paid" /></a>
							</h4>
						</div>

						<div id="a3" class="panel-collapse collapse in">
							<div class="panel-body">
								<c:set var="d" value="0" scope="page" />
								<div class="table-responsive clear">
									<table class="table table-bordered table-striped" id="mbTable">

										<thead>
											<tr>
												<th scope="col" width="20%" align="center"><spring:message
														code="sor.select" text="Select Measurement Book" /></th>
												<th scope="col" width="20%" align="center"><spring:message
														code="" text="Measurement Book Date" /></th>
												<th scope="col" width="20%" align="center"><spring:message
														code="" text="Measurement Book No." /></th>
												<th scope="col" width="20%" align="center"><spring:message
														code="" text="Page No." /></th>
												<th scope="col" width="20%" align="center"><spring:message
														code="" text="Amount" /></th>

											</tr>
										</thead>
										<tfoot>
											<tr>
												<th colspan="4" style="text-align: right"><spring:message
														code="mb.Total" text="Total:" /></th>
												<th><form:input id="mbTotal"
														class=" form-control text-right"
														path="billMasDto.raMbAmount" readonly="true"
														onkeypress="return hasAmount(event, this, 10, 2)" /></th>
											</tr>
										</tfoot>


										<tbody>
											<c:forEach items="${command.mbList}" var="mstDto">
												<c:if
													test="${mstDto.billNumber eq null || empty mstDto.billNumber}">
													<tr class="appendableClass">
														<td align="center"><form:checkbox
																path="mbList[${d}].checkBox" id="check${d}"
																onclick="calculateMbTotal();" /></td>
														<td align="center">${mstDto.mbTakenDate}</td>
														<td align="center">${mstDto.workMbNo}</td>
														<td align="center">${mstDto.pageNo}</td>
														<td align="right"><form:input path=""
																class="form-control hasNumber text-right"
																value="${mstDto.mbTotalAmt}" id="mbAmount${d}"
																readonly="true" /></td>
													</tr>
													<c:set var="d" value="${d + 1}" scope="page" />
												</c:if>
											</c:forEach>
										</tbody>
									</table>
								</div>


							</div>
						</div>
					</div>

					<div class="panel panel-default">
						<div class="panel-heading">
							<h4 class="panel-title">
								<a data-target="#a4" data-toggle="collapse" class="collapsed"
									data-parent="#accordion_single_collapse" href="#a4"> <spring:message
										code="" text="RA Bill Tax Details" /></a>
							</h4>
						</div>

						<div id="a4" class="panel-collapse collapse in">
							<div class="panel-body">
								<c:set var="e" value="0" scope="page" />
								<div class="table-responsive clear">
									<table class="table table-bordered table-striped"
										id="raTaxDetailsTab">
										<thead>
											<tr>
												<th width="5%"><spring:message
														code="work.measurement.sheet.details.srno" text="Sr. No." /><span
													class="mand">*</span></th>
												<th width="25%"><spring:message code=""
														text="Tax Category" /><span class="mand">*</span></th>
												<th width="8%"><spring:message
														code="work.measurement.sheet.details.additiondeduction"
														text="Addition/Deduction" /><span class="mand">*</span></th>
												<th width="5%"><spring:message code=""
														text="Amount/Percentage" /><span class="mand">*</span></th>
												<th width="5%"><spring:message code=""
														text="Percentage Value" /><span class="mand">*</span></th>
												<th width="10%"><spring:message code="" text="Amount" /><span
													class="mand">*</span></th>

												<c:if
													test="${command.saveMode eq 'E' || command.saveMode eq 'C'}">
													<th scope="col" width="8%"><a
														onclick='addTaxDetails();'
														class="btn btn-blue-2 btn-sm addButton"> <i
															class="fa fa-plus-circle"></i></a></th>
												</c:if>
											</tr>
										</thead>
										<tfoot>
											<tr>
												<th colspan="5" style="text-align: right"><spring:message
														code="mb.Total" text="Total:" /></th>
												<th><form:input id="taxTotal"
														class=" form-control text-right"
														path="billMasDto.raTaxAmt" readonly="true"
														onkeypress="return hasAmount(event, this, 10, 2)" /></th>
												<c:if
													test="${command.saveMode eq 'E' || command.saveMode eq 'C'}">
													<th></th>
												</c:if>

											</tr>
										</tfoot>
										<c:choose>
											<c:when test="${command.saveMode eq 'V'}">
												<c:forEach var="taxData"
													items="${command.billMasDto.raBillTaxDetails}"
													varStatus="status">
													<tr class="appendableClass">

														<td align="center"><form:input path=""
																cssClass="form-control" id="sequence${e}" value="${e+1}"
																readonly="true" /> <form:input type="hidden"
																path="billMasDto.raBillTaxDetails[${e}].raTaxId" /></td>
														<td align="center"><form:select
																path="billMasDto.raBillTaxDetails[${e}].taxId"
																cssClass="form-control chosen-select-no-results mandColorClass"
																id="taxId${e}">
																<form:option value="">Select</form:option>
																<c:forEach items="${command.listTaxDefinationDto}"
																	var="listTaxDesc">
																	<form:option value="${listTaxDesc.taxId}"
																		code="${listTaxDesc.taxId},${listTaxDesc.raTaxType},${listTaxDesc.raTaxPercent},${listTaxDesc.raTaxValue},${listTaxDesc.raTaxFact}">${listTaxDesc.taxDesc}</form:option>
																</c:forEach>
															</form:select></td>

														<td><form:select
																path="billMasDto.raBillTaxDetails[${e}].raTaxType"
																class="form-control chosen-select-no-results"
																id="taxType${e}" disabled="true">
																<form:option value="">
																	<spring:message code="holidaymaster.select" />
																</form:option>
																<form:option value="A">
																	<spring:message
																		code="work.measurement.sheet.details.addition" />
																</form:option>
																<form:option value="D">
																	<spring:message
																		code="work.measurement.sheet.details.deduction" />
																</form:option>
															</form:select></td>

														<td><form:select
																path="billMasDto.raBillTaxDetails[${e}].raTaxFact"
																cssClass="form-control mandColorClass chosen-select-no-results"
																id="taxFact${e}" data-rule-required="true">
																<form:option value="">
																	<spring:message code='master.selectDropDwn' />
																</form:option>
																<c:forEach items="${command.valueTypeList}"
																	var="payType">
																	<form:option value="${payType.lookUpId }"
																		code="${payType.lookUpCode}">${payType.descLangFirst}</form:option>
																</c:forEach>
															</form:select></td>
														<td><form:input
																path="billMasDto.raBillTaxDetails[${e}].raTaxPercent"
																class="form-control text-right" disabled="true"
																id="taxPercent${e}"
																onkeypress="return hasAmount(event, this, 5, 2)"
																onchange="getAmountFormatInDynamic((this),'taxPercent')" /></td>
														<td><form:input
																path="billMasDto.raBillTaxDetails[${e}].raTaxValue"
																class="form-control text-right" disabled="true"
																id="taxValue${e}"
																onkeypress="return hasAmount(event, this, 5, 2)"
																onchange="getAmountFormatInDynamic((this),'taxValue')" /></td>
													</tr>

													<c:set var="e" value="${e + 1}" scope="page" />
												</c:forEach>
											</c:when>
											<c:when
												test="${fn:length(command.billMasDto.raBillTaxDetails) > 0}">
												<c:forEach var="taxData"
													items="${command.billMasDto.raBillTaxDetails}"
													varStatus="status">
													<tr class="appendableClass">

														<td align="center"><form:input path=""
																cssClass="form-control" id="sequence${e}" value="${e+1}"
																readonly="true" /> <form:input type="hidden"
																path="billMasDto.raBillTaxDetails[${e}].raTaxId" id="" /></td>
														<td align="center"><form:select
																path="billMasDto.raBillTaxDetails[${e}].taxId"
																cssClass="form-control mandColorClass" id="taxId${e}"
																onchange="getTaxDeatils();">
																<form:option value="">Select</form:option>
																<c:forEach items="${command.listTaxDefinationDto}"
																	var="listTaxDesc">
																	<form:option value="${listTaxDesc.taxId}"
																		code="${listTaxDesc.taxId},${listTaxDesc.raTaxType},${listTaxDesc.raTaxPercent},${listTaxDesc.raTaxValue},${listTaxDesc.raTaxFact}">${listTaxDesc.taxDesc}</form:option>
																</c:forEach>
															</form:select></td>

														<td><form:select
																path="billMasDto.raBillTaxDetails[${e}].raTaxType"
																class="form-control chosen-select-no-results" id="taxType${e}">
																<form:option value="">
																	<spring:message code="holidaymaster.select" />
																</form:option>
																<form:option value="A">
																	<spring:message
																		code="work.measurement.sheet.details.addition" />
																</form:option>
																<form:option value="D">
																	<spring:message
																		code="work.measurement.sheet.details.deduction" />
																</form:option>
															</form:select></td>

														<td><form:select
																path="billMasDto.raBillTaxDetails[${e}].raTaxFact"
																cssClass="form-control mandColorClass chosen-select-no-results" id="taxFact${e}"
																data-rule-required="true"
																onchange="getTaxPerCent(this);">
																<form:option value="">
																	<spring:message code='master.selectDropDwn' />
																</form:option>
																<c:forEach items="${command.valueTypeList}"
																	var="payType">
																	<form:option value="${payType.lookUpId }"
																		code="${payType.lookUpCode}">${payType.descLangFirst}</form:option>
																</c:forEach>
															</form:select></td>
														<td><form:input
																path="billMasDto.raBillTaxDetails[${e}].raTaxPercent"
																class="form-control text-right"
																disabled="${taxdata.raTaxPercent eq null ? true : false}"
																id="taxPercent${e}" onblur="calculateAmt(this);"
																onkeypress="return hasAmount(event, this, 5, 2)"
																onchange="getAmountFormatInDynamic((this),'taxPercent')" /></td>
														<td><form:input
																path="billMasDto.raBillTaxDetails[${e}].raTaxValue"
																class="form-control mandColorClass text-right"
																id="taxValue${e}" onblur="calculateTotalAmt();"
																onkeypress="return hasAmount(event, this, 5, 2)"
																onchange="getAmountFormatInDynamic((this),'taxValue')" /></td>
														<td align="center"><a href='#' data-toggle="tooltip"
															data-placement="top"
															class="btn btn-danger btn-sm delButton"
															onclick="deleteTaxEntry($(this),'removeTaxDetIds');"><i
																class="fa fa-minus"></i></a></td>
													</tr>

													<c:set var="e" value="${e + 1}" scope="page" />
												</c:forEach>
											</c:when>
											<c:otherwise>
												<tr class="appendableClass">

													<td align="center"><form:input path=""
															cssClass="form-control" id="sequence${e}" value="${e+1}"
															readonly="true" /> <form:input type="hidden"
															path="billMasDto.raBillTaxDetails[${e}].raTaxId" /></td>
													<td align="center"><form:select
															path="billMasDto.raBillTaxDetails[${e}].taxId"
															cssClass="form-control mandColorClass" id="taxId${e}"
															onchange="getTaxDeatils();">
															<form:option value="">Select</form:option>
															<c:forEach items="${command.listTaxDefinationDto}"
																var="listTaxDesc">
																<form:option value="${listTaxDesc.taxId}"
																	code="${listTaxDesc.taxId},${listTaxDesc.raTaxType},${listTaxDesc.raTaxPercent},${listTaxDesc.raTaxValue},${listTaxDesc.raTaxFact}">${listTaxDesc.taxDesc}</form:option>
															</c:forEach>
														</form:select></td>

													<td><form:select
															path="billMasDto.raBillTaxDetails[${e}].raTaxType"
															class="form-control" id="taxType${e}">
															<form:option value="">
																<spring:message code="holidaymaster.select" />
															</form:option>
															<form:option value="A">
																<spring:message
																	code="work.measurement.sheet.details.addition" />
															</form:option>
															<form:option value="D">
																<spring:message
																	code="work.measurement.sheet.details.deduction" />
															</form:option>
														</form:select></td>

													<td><form:select
															path="billMasDto.raBillTaxDetails[${e}].raTaxFact"
															cssClass="form-control mandColorClass" id="taxFact${e}"
															data-rule-required="true" onchange="getTaxPerCent(this);">
															<form:option value="">
																<spring:message code='master.selectDropDwn' />
															</form:option>
															<c:forEach items="${command.valueTypeList}" var="payType">
																<form:option value="${payType.lookUpId }"
																	code="${payType.lookUpCode}">${payType.descLangFirst}</form:option>
															</c:forEach>
														</form:select></td>
													<td><form:input
															path="billMasDto.raBillTaxDetails[${e}].raTaxPercent"
															class="form-control text-right" id="taxPercent${e}"
															onblur="calculateAmt(this);"
															onkeypress="return hasAmount(event, this, 5, 2)"
															onchange="getAmountFormatInDynamic((this),'taxPercent')"
															readonly="true" /></td>
													<td><form:input
															path="billMasDto.raBillTaxDetails[${e}].raTaxValue"
															class="form-control mandColorClass text-right"
															id="taxValue${e}" onblur="calculateTotalAmt();"
															onkeypress="return hasAmount(event, this, 5, 2)"
															onchange="getAmountFormatInDynamic((this),'taxValue')" /></td>

													<td align="center"><a href='#' data-toggle="tooltip"
														data-placement="top"
														class="btn btn-danger btn-sm delButton"
														onclick="deleteTaxEntry($(this),'removeTaxDetIds');"><i
															class="fa fa-minus"></i></a></td>
												</tr>

												<c:set var="e" value="${e + 1}" scope="page" />
											</c:otherwise>
										</c:choose>

									</table>
								</div>
							</div>

							<div class="text-right text-blue-2 margin-top-15">
								<p>
									<strong><spring:message code=""
											text="Total RA Bill Amount" /> <form:input
											path="billMasDto.raBillAmt" class="form-control text-right"
											id="raBillAmt" readonly="true" /></strong>
								</p>
							</div>
						</div>
					</div>
					<div class="text-center clear padding-10">
						<c:if test="${command.saveMode ne 'V' }">
							<button type="button" id="save" class="btn btn-success"
								onclick="saveData(this,'D')">
								<spring:message code="" text="Save As Draft" />
							</button>

							<button type="button" class="button-input btn btn-danger"
								name="button-Cancel"
								onclick="window.location.href='raBillGeneration.html'"
								id="backButton">
								<spring:message code="scheme.master.back" text="" />
							</button>

							<button type="button" id="save" class="btn btn-blue-2"
								onclick="saveData(this,'S')">
								<spring:message code="" text="Save & Send For Approval" />
							</button>

						</c:if>

						<c:if test="${command.saveMode eq 'V' }">
							<button type="button" class="button-input btn btn-danger"
								name="button-Cancel" value="Cancel"
								onclick="window.location.href='raBillGeneration.html'"
								id="backButton">
								<spring:message code="scheme.master.back" text="" />
							</button>
						</c:if>
					</div>
				</div>
			</form:form>
		</div>
	</div>
</div>
