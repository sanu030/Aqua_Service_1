<!-- Start JSP Necessary Tags -->
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/water/forfeitureAdjustment.js"></script>

<!-- End JSP Necessary Tags -->
<apptags:breadcrumb></apptags:breadcrumb>
<!-- Start Content here -->
<div class="content">
	<!-- Start Main Page Heading -->
	<div class="widget">
		<div class="widget-header">
			<h2>
				<strong><spring:message code="forefeiture.heading" text="Forfeiture Adjustment" /></strong>
			</h2>
		</div>
		<div class="widget-content padding">
			<!-- Start Form -->
			<form:form action="ForfeitureAdjustment.html" commandName="command" class="form-horizontal form" name="ForfeitureAdjustment" id="id_ForfeitureAdjustment">
				<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv" style="display: none;"></div>
				<!-- Start Validation include tag -->
				<jsp:include page="/jsp/tiles/validationerror.jsp" />
				<!-- End Validation include tag -->
				<h4>
					<spring:message code="forefeiture.heading" text="Forfeiture Adjustment" />
				</h4>

				<div class="form-group refStatus">
					<label class="col-sm-2 control-label required-control" for=""><spring:message code="forefeiture.idn" text="IDN Number" /></label>
					<div class="col-sm-4">
						<form:input path="forfeitureDto.idnNo" cssClass="form-control required-control" id="idnNumber" readonly="" disabled="" maxlength="12" />
					</div>
				</div>

				<div class="text-center padding-bottom-10" id="id_search">
					<button type="button" class="btn btn-blue-2" title="View" onclick="searchIDNNo('ForfeitureAdjustment.html','searchIdnForfeitureAdjustment')">
						<i class="fa fa-eye margin-right-5" aria-hidden="true"></i>
						<spring:message code="" text="View" />
					</button>
				</div>

				<div class="panel-group accordion-toggle" id="accordion_single_collapse">
					<div class="panel-heading">
						<h4 class="panel-title">
							<a data-target="#a1" data-toggle="collapse" class="collapsed" data-parent="#accordion_single_collapse" href="#collapse1"> <spring:message code="receivable.demand.entry.consumer.details"
									text="Deposit Details"
								/>
							</a>
						</h4>
					</div>
					<div id="a1" class="panel-collapse collapse in">
						<div class="panel-body">

							<div class="form-group padding-top-20">
								<label class="col-sm-2 control-label required-control" for=""><spring:message code="forefeiture.ownerName" text="Owner Name" /></label>
								<div class="col-sm-4">
									<form:input path="forfeitureDto.ownerName" onchange="" readonly="" cssClass="form-control  mandColorClass required-control" autocomplete="off" id="ownerName" disabled="true" />
								</div>
							</div>
						</div>
					</div>
				</div>
				<c:set var="d" value="0" scope="page" />

				<div class="table-responsive clear">
					<table class="table table-bordered table-striped" id="id_miscDemandTbl">
						<thead>
							<tr>
								<th scope="col" width="3%"><spring:message code="water.nodues.srno" text="Sr.No." /><input type="hidden" id="srNo"></th>
								<th scope="col" width="10%"><spring:message code="forefeiture.description" text="Description" /></th>
								<th scope="col" width="10%"><spring:message code="water.Amount" text="Amount" /></th>
							</tr>
						</thead>
						<tfoot>
							<tr>
								<th colspan="1" class="text-center" rowspan="1"></th>
								<th align="left"><spring:message code="forefeiture.total.adjustment.amnt" text="Total Adjustment Amount" /></th>
								<th><form:input cssClass="form-control text-center mandColorClass required-control" readonly="true" path="forfeitureDto.totalAdjAmnt" id="totalAmount"></form:input></th>
							</tr>
						</tfoot>
						<tbody>
							<c:if test="${command.forfeitureDto.tax1Desc ne null }">
								<tr>
									<td align="center" width="2%"><form:input path="" cssClass=" text-center form-control mandColorClass " id="sequence${d}" value="${d+1}" disabled="true" /></td>
									<td>${command.forfeitureDto.tax1Desc}</td>
									<fmt:formatNumber var="tax1amnt" value="${command.forfeitureDto.tax1Amount}" pattern="#"></fmt:formatNumber>
									<td align="center" id="tax1amnt">${tax1amnt}</td>
									<c:set var="d" value="1" scope="page" />
								</tr>
							</c:if>
							<c:if test="${command.forfeitureDto.tax2Desc ne null }">
								<tr>
									<td align="center" width="2%"><form:input path="" cssClass=" text-center form-control mandColorClass " id="sequence${d}" value="${d+1}" disabled="true" /></td>
									<fmt:formatNumber var="tax2amnt" value="${command.forfeitureDto.tax2Amount}" pattern="#"></fmt:formatNumber>
									<td>${command.forfeitureDto.tax2Desc}</td>
									<td align="center" id="tax2amnt">${tax2amnt}</td>
								</tr>
							</c:if>
							<c:if test="${command.forfeitureDto.tax3Desc ne null }">
								<tr>
									<td align="center" width="2%"><form:input path="" cssClass=" text-center form-control mandColorClass " id="sequence${d}" value="${d+1}" disabled="true" /></td>
									<fmt:formatNumber var="tax3amnt" value="${command.forfeitureDto.tax3Amount}" pattern="#"></fmt:formatNumber>
									<td>${command.forfeitureDto.tax3Desc}</td>
									<td align="center" id="tax3amnt">${tax3amnt}</td>
								</tr>
							</c:if>

						</tbody>
					</table>
				</div>

				<div class="form-group padding-top-20">
					<label for="" class="col-sm-2 control-label required-control"><spring:message code="forefeiture.reason" text="Reason For Forfeiture" /></label>
					<div class="col-sm-4">

						<form:textarea path="forfeitureDto.reasonOfForfeiture" id="reason" rows="1" cols="50" class="form-control required-control"></form:textarea>
					</div>
					<label for="" class="col-sm-2 control-label required-control"><spring:message code="forefeiture.remark.AEWW" text="First Remark By AEWW" /></label>
					<div class="col-sm-4">
						<form:textarea path="forfeitureDto.firstRemark" id="firstRemark" rows="1" cols="50" class="form-control required-control"></form:textarea>
					</div>
				</div>

				<div class="text-center padding-top-20" id="divSubmit">
					<button type="button" class="btn btn-success btn-submit" id="submit" onclick="Proceed(this)">
						<i class="fa fa-floppy-o padding-right-5" aria-hidden="true"></i>
						<spring:message code="master.save" text="Save" />
					</button>

					<button type="reset" class="btn btn-warning " title="Reset" onclick="javascript:openRelatedForm('ForfeitureAdjustment.html');">
						<i class="fa fa-undo padding-right-5" aria-hidden="true"></i>
						<spring:message code="water.btn.reset" text="Reset" />
					</button>


				</div>
			</form:form>
		</div>

	</div>
</div>