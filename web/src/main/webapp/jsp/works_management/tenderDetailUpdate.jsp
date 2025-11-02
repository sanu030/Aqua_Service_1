<!-- Start JSP Necessary Tags -->
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%
	response.setContentType("text/html; charset=utf-8");
%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript"
	src="js/works_management/tenderinitiation.js"></script>
<apptags:breadcrumb></apptags:breadcrumb>
<!-- End breadcrumb Tags -->

<!-- Start Content here -->
<div class="content">
	<!-- Start Main Page Heading -->
	<div class="widget">
		<div class="widget-header">
			<h2>
				<spring:message code="tender.updatetender"
					text="Update/Get Tender Details" />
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
			<div class="mand-label clearfix">
				<span> <spring:message code="works.fiels.mandatory.message" /></span>
			</div>
			<!-- End mand-label -->

			<!-- Start Form -->
			<form:form action="TenderInitiation.html" class="form-horizontal"
				name="TenderInitiation" id="TenderInitiation"
				modelAttribute="command">
				<!-- Start Validation include tag -->
				<jsp:include page="/jsp/tiles/validationerror.jsp" />
				<div
					class="warning-div error-div alert alert-danger alert-dismissible"
					id="errorDiv" style="display: none;"></div>
				<!-- End Validation include tag -->

				<!-- Start Each Section -->

				<div class="form-group">
					<label class="col-sm-2 control-label required-control"><spring:message
							code="project.master.dept" text="Department" /></label>
					<div class="col-sm-4">
						<form:select path="initiationDto.deptId"
							cssClass="form-control chosen-select-no-results" id="deptId"
							onchange="getProjects(this);" disabled="true">
							<form:option value="">
								<spring:message code='master.selectDropDwn' />
							</form:option>
							<c:forEach items="${command.departmentList}" var="list">
								<form:option value="${list.dpDeptid}" code="${list.dpDeptid}">${list.dpDeptdesc}</form:option>
							</c:forEach>
						</form:select>
					</div>

					<label class="col-sm-2 control-label "><spring:message
							code="project.master.projname" text="Project Name" /></label>
					<div class="col-sm-4">
						<form:input path="initiationDto.projectName" id="projName"
							class="form-control preventSpace" readonly="true" />
						<form:hidden path="initiationDto.projId" id="projId" />
					</div>
				</div>


				<div class="form-group">
					<label for="select-start-date" class="col-sm-2 control-label "><spring:message
							code="tender.init.no" text="Initiation No." /> </label>
					<div class="col-sm-4">
						<form:input path="initiationDto.initiationNo"
							cssClass="form-control" id="initiationNo" readonly="true" />
					</div>

					<label class="col-sm-2 control-label required-control"><spring:message
							code="tender.init.date" text="Initiation Date" /></label>
					<div class="col-sm-4">
						<form:input path="initiationDto.initiationDate"
							id="initiationDate" class="form-control mandColorClass"
							readonly="true" />

					</div>
				</div>

				<div class="form-group">
					<label for="select-start-date"
						class="col-sm-2 control-label required-control"><spring:message
							code="tender.tenderNo" text="Tender/Quotation No." /> </label>
					<div class="col-sm-4">
						<form:input path="initiationDto.tenderNo"
							cssClass="form-control mandColorClass preventSpace" id="tenderNo"
							data-rule-required="true" readonly="${command.initiationDto.loaGenerated}"/>
					</div>

					<label class="col-sm-2 control-label required-control"><spring:message
							code="tender.tenderdate" text="Tender/Quotation Ref. Date" /></label>

					<div class="col-sm-4">
						<div class="input-group">
							<form:input path="initiationDto.tenderDate" id="tenderDate"
								class="form-control tenderDatePicker" value=""
								data-rule-required="true" readonly="true"
								disabled="${command.mode eq 'V'}" />
							<label class="input-group-addon" for="tenderDate"><i
								class="fa fa-calendar"></i><span class="hide"> <spring:message
										code="" text="icon" /></span><input type="hidden" id=tenderDate></label>
						</div>
					</div>
				</div>



				<div class="form-group">
					<label for="select-start-date" class="col-sm-2 control-label"><spring:message
							code="tender.total.probable.amount.of.contract" text="" /> </label>
					<div class="col-sm-4">
						<form:input path="initiationDto.tenderTotalEstiAmount"
							cssClass="form-control text-right" id="tenderTotalEstiAmount"
							readonly="true" />
					</div>

				</div>

				<!-- End Each Section -->

				<!-- Start button -->

				<div>
					<h4>
						<spring:message code="tender.add.estimate"
							text="Add Work Estimates" />
					</h4>
					<c:set var="c" value="0" scope="page" />
					<!-- <div class="table-responsive"> -->
					<table class="table table-bordered table-striped"
						id="tendWorkUpdate">
						<thead>
							<tr>
								<th width="10%"><spring:message
										code='work.estimate.work.code' text="Work Code" /></th>
								<th width="10%"><spring:message
										code='work.estimate.work.name' text="Work Name" /></th>
								<th width="10%"><spring:message code='tender.estimate.cost'
										text="Estimate Cost" /></th>
								<th width="10%"><spring:message code='tender.type' text="Tender Type" /></th>
								<th width="10%"><spring:message code='tender.value' text="Tender Value" /></th>
								<th width="10%"><spring:message code='tender.tender.amount'
										text="Amount of Contract" /></th>
								<th width="10%"><spring:message code='mb.ContractorName' text="Contractor Name" /></th>
								<th width="10%"><spring:message code=''
										text="Stamp Paper Fee" /></th>
								<th width="10%"><spring:message code=''
										text="No. Of Days For Aggrement" /></th>
								<c:if test="${command.loaMode eq null}">
								<th width="10%"><spring:message code=''
										text="LOA Generate" /></th>
								</c:if>
								<c:if test="${command.loaMode eq 'P'}">
								<th width="10%"><spring:message code=''
										text="Print LOA" /></th>
								</c:if>

							</tr>
						</thead>
						<tbody>
							<c:forEach items="${command.initiationDto.workDto}" var="workDto">
								<tr class="tenderWorkUpdate">
									<form:input type="hidden"
										path="initiationDto.workDto[${c}].workId"
										value="${mstDto.workId}" />
										
									<td><form:input path="" id="workCode${c}" cssClass="form-control" value="${workDto.workCode}" readonly="true"/></td>
									<td><form:input path="" id="workName${c}" cssClass="form-control" value="${workDto.workName}" readonly="true"/></td>
									<td><form:input path="" id="workEstimateAmt${c}" cssClass="form-control" value="${workDto.workEstimateAmt}" readonly="true"/></td>

									<td><form:select
											path="initiationDto.workDto[${c}].tenderType"
											cssClass="form-control mandColorClass" id="tenderType${c}" 
											data-rule-required="true" onchange="calculateTotalAmount(${c});" disabled="${workDto.tenderInitiated}">
											<form:option value="">
												<spring:message code='master.selectDropDwn' />
											</form:option>
											<c:forEach items="${valueTypeList}" var="payType">
												<form:option value="${payType.lookUpId }"
													code="${payType.lookUpCode}">${payType.descLangFirst}</form:option>
											</c:forEach>
										</form:select></td>

									<td><form:input
											path="initiationDto.workDto[${c}].tenderValue"
											cssClass="form-control mandColorClass" id="tenderValue${c}"
											data-rule-required="true" onkeyup="calculateTotalAmount(${c});" readonly="${workDto.tenderInitiated}"/></td>

									<td><form:input
											path="initiationDto.workDto[${c}].tenderAmount"
											cssClass="form-control mandColorClass"
											id="totalTenderAmount${c}" readonly="true" /></td>

									<td><form:select
											path="initiationDto.workDto[${c}].venderId"
											cssClass="form-control mandColorClass" id="vendorId${c}" disabled="${workDto.tenderInitiated}"
											data-rule-required="true">
											<form:option value="">
												<spring:message code='master.selectDropDwn' />
											</form:option>
											<c:forEach items="${vendorList}" var="vendor">
												<form:option value="${vendor.vmVendorid }"
													code="${vendor.vmVendorcode }">${vendor.vmVendorname }</form:option>
											</c:forEach>
										</form:select></td>

									<td><form:input
											path="initiationDto.workDto[${c}].tenderStampFee"
											cssClass="form-control mandColorClass" onkeypress="return hasAmount(event, this, 9, 2);"
											id="tenderStampFee${c}" data-rule-required="true" readonly="${workDto.tenderInitiated}"/></td>

									<td><form:input
											path="initiationDto.workDto[${c}].tenderNoOfDayAggremnt"
											cssClass="form-control mandColorClass"
											id="tenderNoOfDayAggremnt${c}" data-rule-required="true" readonly="${workDto.tenderInitiated}"/></td>
									<c:if test="${command.loaMode eq null}">
										<td align="center"><form:checkbox
												path="initiationDto.workDto[${c}].tenderInitiated"
												id="tenderInitiated${c}" class="checkbox-inline"
												onclick="return ${! workDto.tenderInitiated}" /></td>
									</c:if>
									
									<c:if test="${command.loaMode eq 'P'}">
									<td align="center"><button type="button"
											class="button-input btn" name=""
											value="Print"
											onclick="printLoaByTenderDetislId(${workDto.tndWId})"
											id="button-Cancel">
											<spring:message code="" text="Print" />
										</button></td>
									</c:if>
									
									<c:set var="c" value="${c + 1}" scope="page" />
								</tr>
							</c:forEach>
						</tbody>
					</table>

				</div>



				<div class="text-center clear padding-10">
				<c:if test="${command.loaMode ne 'P'}">
					<button class="btn btn-success add"
						onclick="saveupdatedTender(this);" type="button">
						<i class="button-input"></i>
						<spring:message code="project.master.save" text="Save" />
					</button>
					</c:if>
					<button type="button" class="button-input btn btn-danger"
						name="button-Cancel" value="Cancel"
						onclick="window.location.href='TenderInitiation.html'"
						id="button-Cancel">
						<spring:message code="project.master.back" text="Back" />
					</button>

				</div>
				<!-- End button -->
			</form:form>
			<!-- End Form -->
		</div>
		<!-- End Widget Content here -->
	</div>
</div>
<!-- End of Content -->