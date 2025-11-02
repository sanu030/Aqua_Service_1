<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/file-upload.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script>
	$(document).ready(function() {
		var amounts = document.querySelectorAll(".format");
		amounts.forEach(function(amount) {
			var value = parseFloat(amount.value);
			amount.value = value.toFixed(2);
		})
	});

	function saveOrUpdateBill(element) {
		return saveOrUpdateForm(element, "Your application for new Water connection saved successfully!", 'AdminHome.html', 'saveBillGeneration');
	}

	function saveOrUpdateIssue(element) {
		return saveOrUpdateForm(element, "Your application for new Water connection saved successfully!", 'AdminHome.html', 'saveBillGenerationIssue');
	}

	function saveOrUpdateApproval(element) {
		return saveOrUpdateForm(element, "Your application for new Water connection saved successfully!", 'AdminHome.html', 'saveBillGenerationApproval');
	}

	function viewApplication() {
		var appId = $('#appId').val();
		var requestData = {
			'applicationNumber' : appId
		}
		var returnData = __doAjaxRequest('NoDuesApplicationForm.html?getApplicationData', 'POST', requestData, false, 'html');
		openPopupWithResponse(returnData);
	}

	function viewProcess(processName) {
		if (processName == "noDuesBillGenerationView") {
			var divName = '.content-page';
			var ajaxResponse = doAjaxLoading('NoDuesBillGeneration.html?noDuesBillGenerationView', {}, 'html', divName);
			$(divName).removeClass('ajaxloader');
			$(divName).html(ajaxResponse);
			prepareTags();
			$("#viewProcessDiv").html('');
		} else {			
			var requestData = {};
			var URL = 'NoDuesBillGeneration.html?' + processName;
			var ajaxResponse = __doAjaxRequest(URL, 'POST', requestData, false);
			openPopupWithResponse(ajaxResponse);
		}
	}
	
	function viewNoDuesDemandNote() {
		var requestData = {}
		var URL = 'NoDuesBillGeneration.html?viewNoDuesDemandNote';
		var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
		window.open(returnData, '_blank');
	}
</script>

<apptags:breadcrumb></apptags:breadcrumb>
<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>Demand Note Generation</h2>
			<apptags:helpDoc url="NoDuesHCBilling.html"></apptags:helpDoc>
		</div>
		<div class="widget-content padding">
			<div class="mand-label clearfix">
				<span><spring:message code="water.fieldwith" /> <i class="text-red-1">*</i> <spring:message code="water.ismandtry" /> </span>
			</div>
		</div>
		<form:form action="NoDuesBillGeneration.html" class="form-horizontal form" name="NoDuesBillGeneration" id="NoDuesBillGeneration">
			<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv" style="display: none;"></div>
			<jsp:include page="/jsp/tiles/validationerror.jsp" />
			<c:if test="${command.processLevelVisible eq 'NoDuesBillGeneration' }">
			<button type="button" class="btn btn btn-primary" onclick="viewApplication()" id="submitdiv">
				<spring:message code="" text="Applicant Request Data" />
			</button>
			<a href="#" onclick="viewProcess('noDuesUploadSiteMap')"><input type="button" class="btn btn btn-info" value="<spring:message code="" text="Upload Site Map"/>" /></a>
			<a href="#" onclick="viewProcess('msRemarkView')"><input type="button" class="btn btn btn-info" value="<spring:message code="" text="MS Rermark"/>" /></a>
			<a href="#" onclick="viewProcess('hcBillingView')"><input type="button" class="btn btn btn-info" value="<spring:message code="" text="HC Billing"/>" /></a>
			<a href="#" onclick="viewProcess('chargesView')"><input type="button" class="btn btn btn-info" value="<spring:message code="" text="Charge Calculator"/>" /></a>
			<a href="#" onclick="viewProcess('noDuesBillGenerationView')"><input type="button" class="btn btn btn-info" value="<spring:message code="" text="Demand Note Charges Generation"/>" /></a>
			</c:if>
			<div class="panel-group accordion-toggle" id="accordion_single_collapse">
				<div class="padding-top-20" id="viewProcessDiv"></div>

				<div id="billingDiv">

					<input type="hidden" id="appId" value="${command.noDuesDto.applicationId}" /> <input type="hidden" id="taskId" value="${command.workflowActionDto.taskId}" /> <input type="hidden" id="serviceId" value="${command.serviceId}" /> <input type="hidden" id="taskName" value="${command.taskName}"> <input type="hidden" id="taskUrl" value="${command.taskUrl}">
					<table class="table table-bordered">
						<tbody>
							<tr>
								<th>Applicant Name:</th>
								<td>${command.applicantDetailDto.applicantFirstName}&nbsp;${command.applicantDetailDto.applicantMiddleName}&nbsp;${command.applicantDetailDto.applicantLastName}</td>
								<th>IDN No.:</th>
								<td>${command.noDuesDto.applicationId}</td>
								<th>Creation Date:</th>
								<td>${command.noDuesDto.applicationDate}</td>
							</tr>
							<tr>
								<th>Application For Issuing No Dues Certificate At:</th>
								<td colspan="5">${command.siteAddress}</td>
							</tr>
						</tbody>
					</table>
					<br />

					<div class="panel-group accordion-toggle padding-bottom-20" id="accordion_single_collapse">
						<c:set var="loopCount" value='0' />
						<c:if test="${not empty command.attachmentList}">
							<div class="panel panel-default">
								<div class="panel-heading">
									<h4 class="panel-title">
										<a data-toggle="collapse" class="collapsed" data-parent="#accordion_single_collapse" href="#checkListDocs"><spring:message code="checklistVerification.tableCaption" /> </a>
									</h4>
								</div>
								<div id="checkListDocs" class="panel-collapse collapse">
									<div class="panel-body">
										<div class="table-responsive">
											<table class="table table-hover table-bordered table-striped">
												<tr>
													<th><spring:message code="checklistVerification.srNo" /></th>
													<th><spring:message code="checklistVerification.document" /></th>
													<th><spring:message code="checklistVerification.fileName" /></th>
													<%-- <th><spring:message code="checklist.remark" text="Remark"/></th>  --%>
												</tr>

												<c:forEach var="singleDoc" items="${command.documentsList}" varStatus="count">

													<c:if test="${count.index eq 0}">
														<input type="hidden" value=" ${fn:length(command.documentsList)}" id="attSize">
													</c:if>
													<tr>
														<td>${count.count}</td>
														<td>${singleDoc.lookUpDesc}</td>
														<td class="row1"><c:set var="links" value="${fn:split(singleDoc.defaultVal,',')}" /> <c:forEach items="${singleDoc.defaultVal}" var="download" varStatus="status">
																<apptags:filedownload filename="${singleDoc.lookUpCode}" dmsDocId="${singleDoc.lookUpType}" filePath="${download}" actionUrl="MsRemark.html?Download"></apptags:filedownload>
															</c:forEach></td>
													</tr>
												</c:forEach>
											</table>
										</div>
									</div>
								</div>
							</div>
						</c:if>
					</div>



					<div id="auditDiv">
						<h4>Charges Need to Collected :</h4>
					</div>

					<div class="form-group">
						<label class="col-sm-2 control-label"><spring:message code="" text="Total Prior 01/04/2001 OutStanding" /></label>
						<div class="col-sm-4">
							<form:input name="" type="text" class="form-control hasDecimal" readonly="true" maxlength="16" path="priorOutstanding" id="priorOutsanding"></form:input>
						</div>

						<label class="col-sm-2 control-label"><spring:message code="" text="Total After 01/04/2001 OutStanding" /></label>
						<div class="col-sm-4">
							<form:input name="" type="text" class="form-control hasDecimal" readonly="true" path="after2001Outstanding" id="afterOutsanding" maxlength="16"></form:input>
						</div>
					</div>

					<table class="table table-bordered table-fixed" id="tbl_auditNote" style="table-layout: solid #848484 !important">
						<thead>
							<tr>
								<th class="text-center" width="5%">Sr No</th>
								<th class="text-center" width="5%">Charge Description</th>
								<th class="text-center" width="5%">Charge Amount in Rs.</th>
							</tr>
						</thead>
						<tbody>
							<c:choose>
								<c:when test="${empty command.chargeList}">
									<tr id="charge0">
										<td><form:input class="form-control" value="1" type="text" id="meterSrNo0" path="" readonly="true" /></td>
										<td><form:select class="form-control" path="chargeList[0].taxId" id="taxId0" disabled="${command.viewMode eq 'Y' ? true : false }">
												<form:option value="0" selected="true">---Select---</form:option>
												<c:forEach var="tax" items="${command.taxList}">
													<form:option value="${tax.taxId}">${tax.taxDesc}</form:option>
												</c:forEach>
											</form:select> <%-- <form:input path="chargeList[0].taxId" class="form-control text-center" type="text" id="taxId0" /> --%></td>
										<td><form:input path="chargeList[0].chargeAmt" class="form-control text-center hasDecimal format" type="text" id="chargeAmt0" disabled="${command.viewMode eq 'Y' ? true : false }"/></td>
									</tr>

								</c:when>
								<c:otherwise>
									<c:forEach var="link" varStatus="status" items="${command.chargeList}">
										<tr id="charge${status.count-1}">
											<td><form:input class="form-control" value="${status.count}" type="text" id="meterSrNo${status.count-1}" path="" readonly="true" /></td>
											<td><form:select class="form-control" path="chargeList[${status.count-1}].taxId" id="taxId${status.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }">
													<form:option value="0" selected="true">---Select---</form:option>
													<c:forEach var="tax" items="${command.taxList}">
														<form:option value="${tax.taxId}">${tax.taxDesc}</form:option>
													</c:forEach>
												</form:select> <%-- <form:input path="chargeList[${status.count-1}].taxId" class="form-control text-center" type="text" id="taxId${status.count-1}" /> --%></td>
											<td><form:input path="chargeList[${status.count-1}].chargeAmt" class="form-control text-center hasDecimal format" type="text" id="chargeAmt${status.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>


										</tr>
									</c:forEach>
								</c:otherwise>
							</c:choose>
						</tbody>
					</table>
					<c:if test="${command.taskUrl eq 'NoDuesBillGenerationIssue.html'}">
					<div class="table-responsive">
					<table class="table table-bordered text-center" id="pForm_Details">
						<thead>
							<tr>
								<th class="center"><spring:message code="" text="Certificate Name" /></th>
								<th class="center"><spring:message code="" text="View" /></th>
							</tr>
						</thead>

						<tbody>
							<tr>
								<td align="center">No Dues Demand Note</td>
								<td align="center"><a data-toggle="tooltip" data-placement="top" title="" class="btn btn-success btn-sm" data-original-title="View" id=view onclick="viewNoDuesDemandNote();"><i class="fa fa-print"></i></a></td>
							</tr>
						</tbody>
					</table>
				</div>
				</c:if>
					<div class="form-group padding-top-20" id="remarkId">
						<c:forEach var="remarks" items="${command.remarkList}" varStatus="status">

							<label for="" class="col-sm-2 control-label "><spring:message code="" text="${command.desgnNameList[status.index]} Remark" /></label>
							<div class="col-sm-10">
								<input type="text" value="${command.remarkList[status.index]}" class="form-control margin-bottom-5" readonly="readonly" />
							</div>

						</c:forEach>
					</div>
					<c:if test="${command.taskUrl eq 'NoDuesBillGeneration.html' || command.taskUrl eq 'NoDuesBillGenerationIssue.html' || command.taskUrl eq 'NoDuesBillGenerationApproval.html' }">
						<apptags:CheckerActionForNewWater hideUpload="true" hideFinalRejection="true" hideRejection="true"></apptags:CheckerActionForNewWater>

						<div class="text-center">
							<c:if test="${command.taskUrl eq 'NoDuesBillGeneration.html'}">
								<button type="button" class="btn btn-blue-2" onclick="saveOrUpdateBill(this)" id="submitdiv">
									<spring:message code="water.btn.submit" />
								</button>
							</c:if>
							<c:if test="${command.taskUrl eq 'NoDuesBillGenerationIssue.html'}">
								<button type="button" class="btn btn-blue-2" onclick="saveOrUpdateIssue(this)" id="submitdiv">
									<spring:message code="water.btn.submit" />
								</button>
							</c:if>
							<c:if test="${command.taskUrl eq 'NoDuesBillGenerationApproval.html'}">
								<button type="button" class="btn btn-blue-2" onclick="saveOrUpdateApproval(this)" id="submitdiv">
									<spring:message code="water.btn.submit" />
								</button>
							</c:if>
							<input type="button" class="btn btn-danger" onclick="window.location.href='AdminHome.html'" value="<spring:message code="water.btn.cancel"/>" />
							<button onclick="window.print();" class="btn btn-primary hidden-print">
								<i class="fa fa-print"></i>
								<spring:message code="" text="Print" />
							</button>
						</div>
					</c:if>
				</div>
		</form:form>
	</div>
</div>
