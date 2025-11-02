<!-- Start JSP Necessary Tags -->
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
	src="js/works_management/reports/completionCertificate.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>

<%
	response.setContentType("text/html; charset=utf-8");
%>

<apptags:breadcrumb></apptags:breadcrumb>

<div class="content">
	<div class="widget">
		<div class="widget-header">

			<h2>
				<spring:message code="completion.certificate"
					text="Completion Certificate" />
			</h2>
			<div class="additional-btn">
				<a href="#" data-toggle="tooltip" data-original-title="Help"><i
					class="fa fa-question-circle fa-lg"></i></a>
			</div>
		</div>
		<div class="widget-content padding">
			<div class="mand-label clearfix">
				<span><spring:message code="" text="" /> <i
					class="text-red-1"></i> <spring:message
						code="works.fiels.mandatory.message" text="" /></span>
			</div>
			<form:form action="CompletionCertificate.html"
				class="form-horizontal" id="completionCertificate"
				name="completionCertificate">

				<jsp:include page="/jsp/tiles/validationerror.jsp" />
				<div
					class="warning-div error-div alert alert-danger alert-dismissible"
					id="errorDiv" style="display: none;"></div>
				<div class="form-group">
					<label class="col-sm-2 control-label "><spring:message
							code="project.master.projname" /></label>
					<div class="col-sm-4">
						<form:select path="contractCompletionDto.projId" id="projId"
							class="form-control chosen-select-no-results"
							onchange="getWorkName(this,'N');">
							<form:option value="">
								<spring:message code='master.selectDropDwn' />
							</form:option>
							<c:forEach items="${command.projectMasterList}"
								var="activeProjName">
								<form:option value="${activeProjName.projId }"
									code="${activeProjName.projId }">${activeProjName.projNameEng}</form:option>
							</c:forEach>
						</form:select>
					</div>
					<label class="col-sm-2 control-label"><spring:message
							code="work.estimate.work.name" /></label>
					<div class="col-sm-4">
						<form:select path="contractCompletionDto.workId" id="workId"
							class="form-control chosen-select-no-results"
							onchange="getWorkDetails(this);">
							<form:option value="">
								<spring:message code='master.selectDropDwn' />
							</form:option>
						</form:select>
					</div>
				</div>

				<div class="form-group">
					<label class="col-sm-2 "><spring:message
							code="work.def.startDate" text="" /></label>
					<div class="col-sm-4">
						<form:input path="contractCompletionDto.workStartDate"
							Class="form-control" id="workStartDate" readonly="true" />
					</div>
					<label class="col-sm-2 "><spring:message
							code="work.def.endDate" text="" /></label>
					<div class="col-sm-4">
						<form:input path="contractCompletionDto.workEndDate"
							Class="form-control " id="workEndDate" readonly="true" />
					</div>

				</div>
				<div class="form-group">
					<label class="col-sm-2 "><spring:message
							code="work.order.contract.no" text="" /></label>
					<div class="col-sm-4">
						<form:input path="contractCompletionDto.contractNo"
							Class="form-control" id="contractNo" readonly="true" />
					</div>
					<label class="col-sm-2 "><spring:message
							code="mb.ContractorName" text="" /></label>
					<div class="col-sm-4">
						<form:input path="contractCompletionDto.contractorName"
							Class="form-control" id="contractorName" readonly="true" />
					</div>

				</div>
				<div class="form-group">
					<label class="col-sm-2 "><spring:message
							code="mb.contract.StartDate" text="" /></label>
					<div class="col-sm-4">
						<form:input path="contractCompletionDto.contractStartDate"
							Class="form-control" id="contractStartDate" readonly="true" />
					</div>
					<label class="col-sm-2 "><spring:message
							code="mb.contract.EndDate" text="" /></label>
					<div class="col-sm-4">
						<form:input path="contractCompletionDto.contractEndDate"
							Class="form-control" id="contractEndDate" readonly="true" />
					</div>

				</div>
				<div class="form-group">
					<label for="" class="col-sm-2 "><spring:message
							code="work.def.workType" text="Type of Work" /> </label>
					<div class="col-sm-4">
						<form:input path="contractCompletionDto.workTypeDesc"
							Class="form-control " id="workType" readonly="true" />
					</div>

					<label for="" class="col-sm-2 "><spring:message code=""
							text="Asset Serial No." /> </label>
					<div class="col-sm-4">
						<div class="input-group col-sm-12 ">
							<form:input path="searchDto.astSerialNo" Class="form-control "
								id="astSerialNo"  />
							<div class=''>
								<button class="btn btn-success  search" onclick="getAssetDetails(this);" type="button">
									<i class="button-input"></i>
									<spring:message code="" text="Search" />
								</button>
							</div>
						</div>
					</div>
				</div>

				<div class="form-group">
					<label for="" class="col-sm-2 "><spring:message code=""
							text="Asset Class1" /> </label>
					<div class="col-sm-4">
						<form:input path="summaryDto.assetClass1Desc" Class="form-control "
							id="assetClass1Desc" readonly="true"/>
					</div>

					<label for="" class="col-sm-2 "><spring:message code=""
							text="Asset Class2" /> </label>
					<div class="col-sm-4">
						<form:input path="summaryDto.assetClass2Desc"
							Class="form-control " id="assetClass2Desc" readonly="true"/>
					</div>
				</div>
				
				<div class="form-group">
					<label class="col-sm-2 "><spring:message
							code="mb.lastMbFileDate" text="" /></label>
					<div class="col-sm-4">
						<form:input path="contractCompletionDto.LastMBFileDate"
							Class="form-control" id="LastMBFileDate"
							data-rule-required="true" readonly="true" />
					</div>
					<label class="col-sm-2 control-label required-control"><spring:message
							code="mb.completionDate" text="" /></label>
					<div class="col-sm-4">
						<form:input path="contractCompletionDto.completionDate"
							Class="form-control  mandColorClass datepicker "
							id="completionDate" data-rule-required="true" />
					</div>

				</div>

				<div class="text-center padding-bottom-10">
					<button class="btn btn-success  search" onclick="saveCompletionForm(this);" type="button">
						<i class="button-input"></i>
						<spring:message code="project.master.save" text="Save" />
					</button>
					<button class="btn btn-warning  reset"
						onclick="getCompletionForm();"
						type="reset">
						<i class="button-input"></i>
						<spring:message code="reset.msg" />
					</button>
					<button class="btn btn-blue-2" onclick="window.location.href='CompletionCertificate.html'"
						type="button">
						<i class="button-input"></i>
						<spring:message code="scheme.master.back" text="Back" />
					</button>
				</div>

			</form:form>
		</div>
	</div>
</div>
