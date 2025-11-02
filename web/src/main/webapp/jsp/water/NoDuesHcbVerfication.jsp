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
	function saveOrUpdateHCB(element) {
		if ($("#suppBillPaidChk").is(':checked')) {
			$("#suppBillPaidChk").val('Y');
		} else {
			$("#suppBillPaidChk").val('N');
		}
		if ($("#afterBillPaidChk").is(':checked')) {
			$("#afterBillPaidChk").val('Y');
		} else {
			$("#afterBillPaidChk").val('N');
		}
		if ($("#priorBillPaidChk").is(':checked')) {
			$("#priorBillPaidChk").val('Y');
		} else {
			$("#priorBillPaidChk").val('N');
		}
		return saveOrUpdateForm(element, "Your application for new Water connection saved successfully!", 'AdminHome.html', 'saveHCBVerification');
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
	
	
	function getReceiptData() {

		var receiptNo = $("#receiptId").val();
		if (receiptNo = !"" && receiptNo != undefined) {
			var requestData = {
				"receiptNo" : $("#receiptId").val()
			};
			var URL = 'NoDuesHCBVerfication.html?fetchReceiptData';
			var status = true;
			var ajaxResponse = __doAjaxRequest(URL, 'POST', requestData, false, 'json');
			if (ajaxResponse) {
				var result = ajaxResponse[0];
				if (result != undefined && result != null) {
					$("#recptAmnt").val(result[0]);
					$("#recptDate").val(result[1]);
					$("#recptName").val(result[2]);
				} else {
					status = false;
				}
			} else {
				status = false;

			}
			if (!status) {
				var msg = "Please enter valid receipt no.";
				$("#receiptId").val("");
				$("#recptAmnt").val("");
				$("#recptDate").val("");
				$("#recptName").val("");
				showErrormsgboxTitle(msg);
			}
		}
	}
	
	function getPriorReceiptData() {

		var receiptNo = $("#oldReceiptId").val();
		if (receiptNo =! "" && receiptNo != undefined) {
			var requestData = {
				"receiptNo" : $("#oldReceiptId").val()
			};
			var URL = 'NoDuesHCBVerfication.html?fetchPriorReceiptData';
			var status = true;
			var ajaxResponse = __doAjaxRequest(URL, 'POST', requestData, false, 'json');
			if (ajaxResponse) {
				var result = ajaxResponse[0];
				if (result != undefined && result != null) {
					$("#oldRecptAmnt").val(result[0]);
					$("#oldRecptDate").val(result[1]);
					$("#oldRecptName").val(result[2]);
				} else {
					status = false;
				}
			} else {
				status = false;

			}
			if (!status) {
				var msg = "Please enter valid receipt no.";
				$("#oldReceiptId").val("");
				$("#oldRecptAmnt").val("");
				$("#oldRecptDate").val("");
				$("#oldRecptName").val("");
				showErrormsgboxTitle(msg);
			}
		}
	}

	function SendSmsEmail(element) {
		return saveOrUpdateForm(element, "Your application for new Water connection saved successfully!", 'AdminHome.html', 'sendSmsEmail');

	}
</script>

<apptags:breadcrumb></apptags:breadcrumb>
<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>HCB Verification</h2>
			<apptags:helpDoc url="NoDuesHCBVerfication.html"></apptags:helpDoc>
		</div>
		<div class="widget-content padding">
			<div class="mand-label clearfix">
				<span><spring:message code="water.fieldwith" /> <i class="text-red-1">*</i> <spring:message code="water.ismandtry" /> </span>
			</div>
		
		<form:form action="NoDuesHCBVerfication.html" class="form-horizontal form" name="NoDuesHcbVerification" id="NoDuesHcbVerification">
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

					<c:if test="${command.receivableDemandEntryDtosList.size()!=0 }">
						<div class="text-right padding-bottom-10"></div>

						<div class="table-responsive">
							<div class="table-responsive margin-top-10">
								<table class="table table-striped table-condensed table-bordered" id="id_customerTable">
									<thead>
										<tr>
											<th><spring:message code="misc.bill.no" text="Supplementry Bill No" /></th>
											<th><spring:message code="misc.bill.gen.date" text="Supplementary Bill Generation Date" /></th>
											<th><spring:message code="receivable.demand.entry.rcpt.date" text="Receipt Date " /></th>
											<th><spring:message code="receivable.demand.entry.rcpt.no" text="Receipt Number" /></th>
											<th><spring:message code="receivable.demand.entry.bill.amnt" text="Bill Amount" /></th>
										</tr>
									</thead>

									<tbody>

										<c:forEach items="${command.receivableDemandEntryDtosList }" var="billList" varStatus="loop">
											<tr>
												<td align="center">${billList.billNo}</td>
												<td align="center"><fmt:formatDate type="date" value="${billList.createdDate}" pattern="yyyy-MM-dd" /></td>
												<td align="center"><fmt:formatDate type="date" value="${billList.receiptDate}" pattern="yyyy-MM-dd" /></td>
												<td align="center">${billList.receiptNo}</td>
												<fmt:formatNumber var="bill" value="${billList.billAmount}" pattern="#"></fmt:formatNumber>
												<td align="center">${bill}</td>
											</tr>
										</c:forEach>
									</tbody>
								</table>
							</div>
						</div>
					</c:if>

						<div class="form-group col-sm-12">Verification for After 01/04/2001 bill payment receipt.</div>
						<table class="table table-striped table-condensed table-bordered" id="id_receiptTable">
							<thead>
								<tr>
									<th><spring:message code="" text="Receipt No." /></th>
									<th><spring:message code="" text="Name" /></th>
									<th><spring:message code="" text="Receipt Date" /></th>
									<th><spring:message code="" text="Receipt Amount" /></th>
								</tr>
							</thead>
							<tbody>
								<tr>
									<td align="center"><form:input path="" class="form-control" onblur="getReceiptData()" type="text" id="receiptId" maxlength="15" /></td>
									<td align="center"><form:input path="" class="form-control" onblur="" type="text" id="recptName" readonly="true" /></td>
									<td align="center"><form:input path="" class="form-control" onblur="" type="text" id="recptDate" readonly="true" /></td>
									<td align="center"><form:input path="" class="form-control" onblur="" type="text" id="recptAmnt" maxlength="15" readonly="true" /></td>
								</tr>
							</tbody>
						</table>
						
						<div class="form-group col-sm-12">Verification for Prior 01/04/2001 bill payment receipt.</div>
						<table class="table table-striped table-condensed table-bordered" id="id_oldReceiptTable">
							<thead>
								<tr>
									<th><spring:message code="" text="Receipt No." /></th>
									<th><spring:message code="" text="Name" /></th>
									<th><spring:message code="" text="Receipt Date" /></th>
									<th><spring:message code="" text="Receipt Amount" /></th>
								</tr>
							</thead>
							<tbody>
								<tr>
									<td align="center"><form:input path="" class="form-control" onblur="getPriorReceiptData()" type="text" id="oldReceiptId" maxlength="15" /></td>
									<td align="center"><form:input path="" class="form-control" onblur="" type="text" id="oldRecptName" readonly="true" /></td>
									<td align="center"><form:input path="" class="form-control" onblur="" type="text" id="oldRecptDate" readonly="true" /></td>
									<td align="center"><form:input path="" class="form-control" onblur="" type="text" id="oldRecptAmnt" maxlength="15" readonly="true" /></td>
								</tr>
							</tbody>
						</table>


						<div class="form-group">
						<label for="" class="col-sm-4 control-label">Verified that Supplementary Bill Payment has been Successfully Paid By Applicant</label>
						<div class="col-sm-1">
							<form:checkbox path="remarkDTO.suppBillPaidChk" id="suppBillPaidChk" value="${command.remarkDTO.suppBillPaidChk eq 'Y' ? 'Y' : 'N'}" cssClass="pull-left margin-top-10 margin-left-25" />
						</div>
					</div>
					<div class="form-group">
						<label for="" class="col-sm-4 control-label">Verified that There Is No Outstanding balanced for After 01/04/2001 Water Bill </label>
						<div class="col-sm-1">
							<form:checkbox path="remarkDTO.afterBillPaidChk" id="afterBillPaidChk" value="${command.remarkDTO.afterBillPaidChk eq 'Y' ? 'Y' : 'N'}" cssClass="pull-left margin-top-10 margin-left-25" />
						</div>
					</div>
					<div class="form-group">
						<label for="" class="col-sm-4 control-label">Verified that There Is No Outstanding balanced for Prior 01/04/2001 Water Bill</label>
						<div class="col-sm-1">
							<form:checkbox path="remarkDTO.priorBillPaidChk" id="priorBillPaidChk" value="${command.remarkDTO.priorBillPaidChk eq 'Y' ? 'Y' : 'N'}" cssClass="pull-left margin-top-10 margin-left-25" />
						</div>
					</div>
				<%-- 	<div class="form-group">
						<label for="" class="col-sm-4 control-label">Remark</label>
						<div class="col-sm-6">
							<form:textarea class="form-control" maxlength="500" path="remarkDTO.hcbRemark" id="hcbRemark" />
						</div>
					</div> --%>


					<div class="form-group padding-top-20" id="remarkId">
						<c:forEach var="remarks" items="${command.remarkList}" varStatus="status">
							<label for="" class="col-sm-2 control-label "><spring:message code="" text="${command.desgnNameList[status.index]} Remark" /></label>
							<div class="col-sm-10">
								<input type="text" value="${command.remarkList[status.index]}" class="form-control margin-bottom-5" readonly="readonly" />
							</div>
						</c:forEach>
					</div>
						
					<apptags:CheckerActionForNewWater hideUpload="true" hideFinalRejection="true" hideSendback="true" hideRejection="true" hideForward="true"></apptags:CheckerActionForNewWater>
						<div class="text-center">
							<button type="button" class="btn btn-blue-2" onclick="saveOrUpdateHCB(this)" id="submitdiv">
								<spring:message code="water.btn.submit" />
							</button>
							<input type="button" class="btn btn-danger" onclick="window.location.href='AdminHome.html'" value="<spring:message code="water.btn.cancel"/>" />
							<button onclick="window.print();" class="btn btn-primary hidden-print">
								<i class="fa fa-print"></i>
								<spring:message code="" text="Print" />
							</button>
						</div>


					</div>
		</form:form>
	</div>
	</div>
</div>
