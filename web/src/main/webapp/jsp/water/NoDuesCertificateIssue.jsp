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
		if ($("#suppBillPaidChk").val() == 'Y') {
			$("#suppBillPaidChk").prop('checked', true);
		} else {
			$("#suppBillPaidChk").prop('checked', false);
		}
		if ($("#afterBillPaidChk").val() == 'Y') {
			$("#afterBillPaidChk").prop('checked', true);
		} else {
			$("#afterBillPaidChk").prop('checked', false);
		}
		if ($("#priorBillPaidChk").val() == 'Y') {
			$("#priorBillPaidChk").prop('checked', true);
		} else {
			$("#priorBillPaidChk").prop('checked', false);
		}
	});

	function saveOrUpdateCertificate(element) {	
		return saveOrUpdateForm(element, "Your application for new Water connection saved successfully!", 'AdminHome.html', 'generateNoDuesCertificate');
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
		var requestData = {};
		var URL = 'NoDuesBillGeneration.html?' + processName;
		var ajaxResponse = __doAjaxRequest(URL, 'POST', requestData, false);
		openPopupWithResponse(ajaxResponse);

	}

	function viewNoDuesCertificate() {
		var requestData = {}
		var URL = 'NoDuesCertificateIssue.html?viewNoDuesCertificate';
		var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
		window.open(returnData, '_blank');
	}
	
	function SendSmsEmail(element) {
		return saveOrUpdateForm(element, "Your action saved successfully!", 'AdminHome.html', 'sendSmsEmail');

	}
</script>

<apptags:breadcrumb></apptags:breadcrumb>
<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>No Dues Certificate Generation</h2>
			<apptags:helpDoc url="NoDuesCertificateIssue.html"></apptags:helpDoc>
		</div>
		<div class="widget-content padding">
			<div class="mand-label clearfix">
				<span><spring:message code="water.fieldwith" /> <i class="text-red-1">*</i> <spring:message code="water.ismandtry" /> </span>
			</div>
		</div>
		<form:form action="NoDuesCertificateIssue.html" class="form-horizontal form" name="NoDuesCertificateIssue" id="NoDuesCertificateIssue">
			<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv" style="display: none;"></div>
			<jsp:include page="/jsp/tiles/validationerror.jsp" />
			<button type="button" class="btn btn btn-primary" onclick="viewApplication()" id="submitdiv">
				<spring:message code="" text="Applicant Request Data" />
			</button>
			<a href="#" onclick="viewProcess('noDuesUploadSiteMap')"><input type="button" class="btn btn btn-info" value="<spring:message code="" text="Upload Site Map"/>" /></a>
			<a href="#" onclick="viewProcess('msRemarkView')"><input type="button" class="btn btn btn-info" value="<spring:message code="" text="MS Rermark"/>" /></a>
			<a href="#" onclick="viewProcess('hcBillingView')"><input type="button" class="btn btn btn-info" value="<spring:message code="" text="HC Billing"/>" /></a>
			<a href="#" onclick="viewProcess('chargesView')"><input type="button" class="btn btn btn-info" value="<spring:message code="" text="Charge Calculator"/>" /></a>
			<a href="#" onclick="viewProcess('noDuesBillGenerationView')"><input type="button" class="btn btn btn-info" value="<spring:message code="" text="Demand Note Charges Generation"/>" /></a>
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

				<div class="form-group">
					<label for="" class="col-sm-3 control-label">HCB Verified that Supplementary Bill Paid By Applicant Successfully </label>
					<div class="col-sm-1">
						<form:checkbox path="remarkDTO.suppBillPaidChk" id="suppBillPaidChk" value="${command.remarkDTO.suppBillPaidChk eq 'Y' ? 'Y' : 'N'}" cssClass="pull-left margin-top-10 margin-left-25" disabled="true" />
					</div>
				</div>
				<div class="form-group">
					<label for="" class="col-sm-3 control-label">HCB Verified that All Water Bill After 2001 Paid By Applicant Successfully </label>
					<div class="col-sm-1">
						<form:checkbox path="remarkDTO.afterBillPaidChk" id="afterBillPaidChk" value="${command.remarkDTO.afterBillPaidChk eq 'Y' ? 'Y' : 'N'}" cssClass="pull-left margin-top-10 margin-left-25" disabled="true" />
					</div>
				</div>
				<div class="form-group">
					<label for="" class="col-sm-3 control-label">HCB Verified that All Water Bill Prior 2001 Paid By Applicant Successfully </label>
					<div class="col-sm-1">
						<form:checkbox path="remarkDTO.priorBillPaidChk" id="priorBillPaidChk" value="${command.remarkDTO.priorBillPaidChk eq 'Y' ? 'Y' : 'N'}" cssClass="pull-left margin-top-10 margin-left-25" disabled="true" />
					</div>
				</div>
				<div class="form-group">
					<label for="" class="col-sm-4 control-label">HCB Remark</label>
					<div class="col-sm-6">
						<form:input name="" type="text" class="form-control" maxlength="500" path="remarkDTO.hcbRemark" id="hcbRemark" readonly="true"></form:input>
					</div>
				</div>
				
				<%-- <div class="form-group">
					<label for="" class="col-sm-4 control-label">AEWW Remark for No Dues Certificate</label>
					<div class="col-sm-6">
						<form:textarea  class="form-control" maxlength="500" path="remarkDTO.aewwRemark" id="aewwRemark" />
					</div>
				</div> --%>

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
								<td align="center">No Dues Certificate</td>
								<td align="center"><a data-toggle="tooltip" data-placement="top" title="" class="btn btn-success btn-sm" data-original-title="View" id=view onclick="viewNoDuesCertificate();"><i class="fa fa-print"></i></a></td>
							</tr>
						</tbody>
					</table>
				</div>

				<div class="form-group padding-top-20" id="remarkId">
					<c:forEach var="remarks" items="${command.remarkList}" varStatus="status">

						<label for="" class="col-sm-2 control-label "><spring:message code="" text="${command.desgnNameList[status.index]} Remark" /></label>
						<div class="col-sm-10">
							<input type="text" value="${command.remarkList[status.index]}" class="form-control margin-bottom-5" readonly="readonly" />
						</div>

					</c:forEach>
				</div>

				<apptags:CheckerActionForNewWater hideUpload="true" hideFinalRejection="true" hideRejection="true" hideSendback="true" hideForward="true"></apptags:CheckerActionForNewWater>

				<div class="text-center">

					<button type="button" class="btn btn-blue-2" onclick="saveOrUpdateCertificate(this)" id="submitdiv">
						<spring:message code="water.btn.submit" />
					</button>
					<c:if test="${userSession.employee.designation.dsgshortname eq 'AEWW'}">
								<form:button type="button" class="btn btn-blue-2" onclick="SendSmsEmail(this)" id="submitdiv">
									<spring:message code="" text="Reject And Inform to Applicant" />
								</form:button>
							</c:if>

					<input type="button" class="btn btn-danger" onclick="window.location.href='AdminHome.html'" value="<spring:message code="water.btn.cancel"/>" />
					<button onclick="window.print();" class="btn btn-primary hidden-print">
						<i class="fa fa-print"></i>
						<spring:message code="" text="Print" />
					</button>
				</div>
		</form:form>
	</div>
</div>
