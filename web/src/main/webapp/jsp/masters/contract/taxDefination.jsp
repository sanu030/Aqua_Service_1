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
<script src="js/masters/contract/taxDefination.js" />
<%
	response.setContentType("text/html; charset=utf-8");
%>

<apptags:breadcrumb></apptags:breadcrumb>

<div class="content">
	<!-- Start Main Page Heading -->
	<div class="widget">
		<div class="widget-header">
			<h2>
				<spring:message code="" text="Tax Deduction" />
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
			<form:form action="TaxDefination.html" class="form-horizontal"
				name="taxDefination" id="taxDefination">
				<!-- Start Validation include tag -->
				
				<form:input type="hidden" path="removeTaxesId"
					id="removeTaxesId" />
				<jsp:include page="/jsp/tiles/validationerror.jsp" />
				<div
					class="warning-div error-div alert alert-danger alert-dismissible"
					id="errorDiv"></div>
				<div class="panel-group accordion-toggle"
					id="accordion_single_collapse">
					

					<div class="panel panel-default">
						<div class="panel-heading">
							<h4 class="panel-title">
								<a data-target="#a4" data-toggle="collapse" class="collapsed"
									data-parent="#accordion_single_collapse" href="#a4"> <spring:message
										code="" text="Tax Deduction" /></a>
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
														code=""
														text="Addition/Deduction" /><span class="mand">*</span></th>
												<th width="5%"><spring:message code=""
														text="Amount/Percentage" /><span class="mand">*</span></th>
												<th width="5%"><spring:message code=""
														text="Percentage Value" /><span class="mand">*</span></th>
												<th width="10%"><spring:message code="" text="Amount" /><span
													class="mand">*</span></th>
												<th scope="col" width="8%"><a
													onclick='addTaxDetails();'
													class="btn btn-blue-2 btn-sm addButton"> <i
														class="fa fa-plus-circle"></i></a></th>
											</tr>
										</thead>
										<c:choose>
										<c:when
												test="${fn:length(command.taxDefinationList) > 0}">
												<c:forEach var="taxData"
													items="${command.taxDefinationList}"
													varStatus="status">
													<tr class="appendableClass">

														<td align="center"><form:input path=""
																cssClass="form-control" id="sequence${e}" value="${e+1}"
																readonly="true" /> <form:input type="hidden"
																path="taxDefinationList[${e}].taxDefId" id="" /></td>
														<td align="center"><form:select
																path="taxDefinationList[${e}].taxId"
																cssClass="form-control mandColorClass" id="taxId${e}">
																<form:option value="">Select</form:option>
																<c:forEach items="${command.taxList}" var="lookUp">
																	<form:option value="${lookUp.lookUpId}"
																		code="${lookUp.lookUpCode}">${lookUp.descLangFirst}</form:option>
																</c:forEach>
															</form:select></td>

														<td><form:select
																path="taxDefinationList[${e}].raTaxType"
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
																path="taxDefinationList[${e}].raTaxFact"
																cssClass="form-control mandColorClass" id="taxFact${e}"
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
																path="taxDefinationList[${e}].raTaxPercent"
																class="form-control text-right"
																readonly="${taxData.raTaxPercent eq null ? true : false}"
																id="taxPercent${e}" onblur="calculateAmt(this);"
																onkeypress="return hasAmount(event, this, 5, 2)"
																onchange="getAmountFormatInDynamic((this),'taxPercent')" /></td>
														<td><form:input
																path="taxDefinationList[${e}].raTaxValue"
																class="form-control mandColorClass text-right"
																readonly="${taxData.raTaxValue eq null ? true : false}"
																id="taxValue${e}"
																onkeypress="return hasAmount(event, this, 5, 2)"
																onchange="getAmountFormatInDynamic((this),'taxValue')" /></td>
														<td align="center"><a href='#' data-toggle="tooltip"
															data-placement="top"
															class="btn btn-danger btn-sm delButton"
															onclick="deleteTaxEntry($(this),'removeTaxesId');"><i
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
															path="taxDefinationList[${e}].taxDefId" /></td>
													<td align="center"><form:select
															path="taxDefinationList[${e}].taxId"
															cssClass="form-control mandColorClass" id="taxId${e}">
															<form:option value="">Select</form:option>
															<c:forEach items="${command.taxList}" var="lookUp">
																<form:option value="${lookUp.lookUpId}"
																	code="${lookUp.lookUpCode}">${lookUp.descLangFirst}</form:option>
															</c:forEach>
														</form:select></td>

													<td><form:select
															path="taxDefinationList[${e}].raTaxType"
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
															path="taxDefinationList[${e}].raTaxFact"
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
															path="taxDefinationList[${e}].raTaxPercent"
															class="form-control text-right" disabled=""
															id="taxPercent${e}" onblur="calculateAmt(this);"
															onkeypress="return hasAmount(event, this, 5, 2)"
															onchange="getAmountFormatInDynamic((this),'taxPercent')" /></td>
													<td><form:input
															path="taxDefinationList[${e}].raTaxValue"
															class="form-control mandColorClass text-right"
															id="taxValue${e}" 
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
						</div>
					</div>
					<div class="text-center clear padding-10">
							<button type="button" id="save" class="btn btn-success"
								onclick="saveData(this)">
								<spring:message code="" text="Save" />
							</button>

							<button type="button" class="button-input btn btn-danger"
								name="button-Cancel" value="Cancel"
								onclick="window.location.href='TaxDefination.html'"
								id="backButton">
								<spring:message code="" text="Reset" />
							</button>
					</div>

				</div>
			</form:form>
		</div>
	</div>
</div>