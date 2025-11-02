<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/water/refundAndAdjustment.js"></script>
<script type="text/javascript" src="js/workflow/chekerAction.js"></script>

<apptags:breadcrumb></apptags:breadcrumb>
<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>
				<spring:message code="water.refundAdjustment.Header" text="Deposit Refund and Adjustment" />
			</h2>
			<div class="additional-btn">
				<a href="#" data-toggle="tooltip" data-original-title="Help"><strong class="fa fa-question-circle fa-lg"></strong><span class="hide"><spring:message code="water.Help" /></span></a>
			</div>
		</div>

		<div class="widget-content padding">
			<div class="mand-label clearfix">
				<span><spring:message code="water.fieldwith" /><i class="text-red-1">*</i> <spring:message code="water.ismandtry" /> </span>
			</div>
			<jsp:include page="/jsp/tiles/validationerror.jsp" />

			<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDivId" style="display: none;">
				<button type="button" class="close" onclick="closeOutErrBox()" aria-label="Close">
					<span aria-hidden="true">&times;</span>
				</button>
			</div>
		</div>
		<div class="widget-content padding">
			<div id="selectHideShow">

				<form:form action="RefundAndAdjustment.html" method="post" class="form-horizontal" name="" id="depositRefundAndAdjustment" commandName="command">
				
					<h4>
						<spring:message code="water.refundAdjustment.depositHeading" text="Deposit Details"></spring:message>
					</h4>
					<div class="form-group">
					<label class="col-sm-2 control-label ">Refund to BMC</label>
					<div class="col-sm-4">
						<form:checkbox path="refundAndAdjustmentDTO.moveToMcgmFlag" id="moveToMcgmFlagId"  value="Y"  disabled="true"/>
					</div>
						<label class="col-sm-2 control-label required-control"><spring:message code="water.refundAdjustment.ccn" text="CCN Number" /></label>
						<div class="col-sm-4">
							<form:input path="refundAndAdjustmentDTO.ccnNo" id="ccnNumber" type="text" class="form-control" readonly="true" />
						</div>
						<label class="col-sm-2 control-label "><spring:message code="water.refundAdjustment.caseNo" text="Case No"></spring:message></label>
						<div class="col-sm-4">
							<form:input path="refundAndAdjustmentDTO.caseNo" type="text" class="form-control" id="caseNo" disabled="true"></form:input>
						</div>
					</div>
					<div class="form-group">
						<label class="col-sm-2 control-label "><spring:message code="water.refundAdjustment.ownerName" text="Owner Name"></spring:message></label>
						<div class="col-sm-4">
							<form:input path="refundAndAdjustmentDTO.ownerName" type="text" class="form-control" id="ownerId" disabled="true"></form:input>
						</div>

						<label class="col-sm-2 control-label "><spring:message code="water.refundAdjustment.ccnStatus" text="CCN Status"></spring:message></label>
						<div class="col-sm-4">
							<form:input path="refundAndAdjustmentDTO.ccnStatus" type="text" class="form-control" id="ccnStatusId" disabled="true"></form:input>
						</div>
					</div>

					<div class="form-group">
						<label class="col-sm-2 control-label "><spring:message code="water.refundAdjustment.os" text="Outstanding Amount"></spring:message></label>
						<div class="col-sm-4">
							<fmt:formatNumber var="outStandingAmnt" value="${command.refundAndAdjustmentDTO.outStandingAmnt}" pattern="#"></fmt:formatNumber>
							<form:input path="" type="text" class="form-control " id="osId" disabled="true" value="${outStandingAmnt}"></form:input>
						</div>

						<label class="col-sm-2 control-label "><spring:message code="water.refundAdjustment.nobill" text="No. Of Bills"></spring:message></label>
						<div class="col-sm-4">
							<form:input path="refundAndAdjustmentDTO.noOfBills" type="text" class="form-control" id="noOfBill" disabled="true"></form:input>
						</div>
					</div>

					<div>
						<table class="table table-striped table-bordered" style="width: 100%">
							<thead>
								<tr>
									<th width="5%"><spring:message code="water.refundAdjustment.table.srno" text="Sr. No" /></th>
									<th width="40%"><spring:message code="water.refundAdjustment.table.description" text="Description" /></th>
									<th width="10%" class="text-center"><spring:message code="water.refundAdjustment.table.amount" text="Amount" /></th>

								</tr>
							</thead>
							<tbody>
								<tr>
									<th>1</th>
									<td><spring:message code="water.refundAdjustment.table.securityDeposit" text="Security Deposit" /></td>
									<fmt:formatNumber var="secDepAmnt" value="${command.refundAndAdjustmentDTO.secDepAmnt}" pattern="#"></fmt:formatNumber>
									<td class="text-center"><form:input name="" class="form-control " type="text" value="${secDepAmnt}" readonly="true" id="secDepAmntId" path="" /></td>
								</tr>
								<tr>
									<th>2</th>
									<td><spring:message code="water.refundAdjustment.table.tempDeposit" text="Temporary Deposit" /></td>
									<fmt:formatNumber var="tempDepAmnt" value="${command.refundAndAdjustmentDTO.tempDepAmnt}" pattern="#"></fmt:formatNumber>
									<td class="text-center"><form:input name="" class="form-control " type="text" value="${tempDepAmnt}" readonly="true" id="tempDepAmntId" path="" /></td>

								</tr>
								<tr>
									<th>3</th>
									<td><spring:message code="water.refundAdjustment.table.advanceExcess" text="Advance/Excess Payment Of Water Bill" /></td>
									<fmt:formatNumber var="advanceAmnt" value="${command.refundAndAdjustmentDTO.advanceAmnt}" pattern="#"></fmt:formatNumber>
									<td class="text-center"><form:input name="" class="form-control " type="text" value="${advanceAmnt}" readonly="true" id="advanceAmntId" path="" /></td>
								</tr>
								<tr>
									<th>4</th>
									<td><spring:message code="water.refundAdjustment.table.excessAmount" text="Excess Amount The CR/DR And Advance" /></td>
									<fmt:formatNumber var="excessAmnt" value="${command.refundAndAdjustmentDTO.excessAmnt}" pattern="#"></fmt:formatNumber>
									<td class="text-center"><form:input name="" class="form-control" type="text" value="${excessAmnt}" readonly="true" id="excessAmntId" path="" /></td>

								</tr>
							</tbody>
							<tfoot align="right">
								<tr>
									<th colspan="2" class="text-right  "><spring:message code="water.refundAdjustment.table.subtotal" text="Sub Total" /></th>
									<fmt:formatNumber var="subTotal" value="${command.refundAndAdjustmentDTO.subTotal}" pattern="#"></fmt:formatNumber>
									<td class="text-center"><form:input name="" class="form-control " type="text" value="${subTotal}" readonly="true" id="subTotalId" path="" /></td>

								</tr>
							</tfoot>
						</table>
					</div>



					<!-- table end -->

					<div class="form-group padding-top-20">

						<label class="col-sm-2 control-label "><spring:message code="water.refundAdjustment.totalRefAmt" text="Total Refund Amount"></spring:message></label>
						<div class="col-sm-4">
							<fmt:formatNumber var="refundAmnt" value="${command.refundAndAdjustmentDTO.refundAmnt}" pattern="#"></fmt:formatNumber>
							<form:input path="" type="text" class="form-control " id="refAmountId" disabled="true" value="${refundAmnt}"></form:input>
						</div>

						<label class="col-sm-2 control-label "><spring:message code="water.refundAdjustment.totalAdjAmt" text="Total Adjustment Amount"></spring:message></label>
						<div class="col-sm-4">
							<fmt:formatNumber var="adjustmntAmnt" value="${command.refundAndAdjustmentDTO.adjustmntAmnt}" pattern="#"></fmt:formatNumber>
							<form:input path="" type="text" class="form-control " id="totalAdjAmountId" disabled="true" value="${adjustmntAmnt}"></form:input>
						</div>
					</div>
					<div class="form-group">
				<label class="col-sm-2 control-label "><spring:message code="" text="Decision For Deposite Refund/Adjustment"></spring:message></label>
					<div>
						
							<c:if test="${command.refundAndAdjustmentDTO.adjustmentOnly eq 'B'}">
								<div class="radio col-sm-6">
									<label class="radio-inline margin-top-15"> <form:radiobutton class="escewcDiv" path="refundAndAdjustmentDTO.adjustmentOnly" value="B" id="refndAdjst" disabled="" /> <spring:message code="" text="Refund And Adjusment"></spring:message></label>
								</div>
							</c:if>
							<c:if test="${command.refundAndAdjustmentDTO.adjustmentOnly eq 'R'}">
								<div class="radio col-sm-6">
									<label class="radio-inline margin-top-15"> <form:radiobutton class="escewcDiv" path="refundAndAdjustmentDTO.adjustmentOnly" value="R" id="refundOnly" disabled="" /> <spring:message code="" text="Refund Only"></spring:message></label>
								</div>
							</c:if>
							<c:if test="${command.refundAndAdjustmentDTO.adjustmentOnly eq 'A'}">
						<div class="radio col-sm-6">
							<label class="radio-inline margin-top-15"> <form:radiobutton class="escewcDiv" path="refundAndAdjustmentDTO.adjustmentOnly" value="A" id="adjstOnly" disabled="" /> <spring:message code="" text="Adjustment Only"></spring:message></label>
						</div>
						</c:if>
					</div>
				</div>
					<div class="form-group">

						<label class="col-sm-2 control-label required-control"><spring:message code="water.refundAdjustment.newConnectionRegisterNo	" text="New Connection Register No And Page No"></spring:message></label>
						<div class="col-sm-4">
							<form:input path="refundAndAdjustmentDTO.abmRdDocNo" type="text" class="form-control " id="regPageNoId" maxlength="15" disabled="true"></form:input>
						</div>
					</div>
					<div class="form-group">

						<label class="col-sm-2 control-label "><spring:message code="water.refundAdjustment.reasonForRefund" text="Reason For Refund/Adjustment"></spring:message></label>
						<div class="col-sm-4">
							<form:input path="refundAndAdjustmentDTO.reasonOfRefund" type="text" class="form-control" id="reasonOfRefund" disabled="true"></form:input>
						</div>
						<label class="col-sm-2 control-label bankDetails"><spring:message code="water.refundAdjustment.bankName" text="Name Of Bank"></spring:message></label>
						<div class="col-sm-4 bankDetails">
							<form:input path="refundAndAdjustmentDTO.bankName" type="text" class="form-control" id="bankName" disabled="true"></form:input>
						</div>
					</div>
					<div class="form-group bankDetails">
						<label class="col-sm-2 control-label "><spring:message code="water.refundAdjustment.branchName" text="Name Of Branch"></spring:message></label>
						<div class="col-sm-4">
							<form:input path="refundAndAdjustmentDTO.branchName" type="text" class="form-control" id="brachName" disabled="true"></form:input>
						</div>
						<label class="col-sm-2 control-label "><spring:message code="water.refundAdjustment.acNumber" text="Account Number"></spring:message></label>
						<div class="col-sm-4">
							<form:input path="refundAndAdjustmentDTO.accountNo" type="text" class="form-control" id="accNumber" disabled="true"></form:input>
						</div>
					</div>


					<div class="form-group bankDetails">
						<label class="col-sm-2 control-label required-control"><spring:message code="water.refundAdjustment.bankType" text="Bank Account Type" /></label>
						<div class="col-sm-4">
							<c:set var="baseLookupCode" value="ACT" />
							<form:select path="refundAndAdjustmentDTO.bankType" class="form-control" id="bankType" disabled="true">
								<form:option value="0">
									<spring:message code="water.select" />
								</form:option>
								<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
									<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
								</c:forEach>
							</form:select>
						</div>

						<label class="col-sm-2 control-label "><spring:message code="water.refundAdjustment.micrCode" text="MICR Code"></spring:message></label>
						<div class="col-sm-4">
							<form:input path="refundAndAdjustmentDTO.micrCode" type="text" class="form-control" id="micrId" disabled="true"></form:input>
						</div>
					</div>


					<div class="form-group bankDetails">
						<label class="col-sm-2 control-label "><spring:message code="water.refundAdjustment.ifscCode" text="IFSC Code"></spring:message></label>
						<div class="col-sm-4">
							<form:input path="refundAndAdjustmentDTO.ifscCode" type="text" class="form-control" id="ifscCodeId" disabled="true"></form:input>
						</div>
						<%-- <c:if test="${command.refundAndAdjustmentDTO.workFlowStatus ne 'Initiator'}">
							<label class="col-sm-2 control-label required-control"><spring:message code="water.refundAdjustment.sanctionAuthority" text="Sanction Authority"></spring:message></label>
							<div class="col-sm-4">
								<form:input path="refundAndAdjustmentDTO.sanctionAuthority" type="text" class="form-control" id="sanctionAuth" maxlength="50"></form:input>
							</div>
						</c:if> --%>

					</div>
					<c:if test="${command.refundAndAdjustmentDTO.workFlowStatus ne 'Initiator'}">
						<div class="form-group">

							<label class="col-sm-2 control-label required-control"><spring:message code="" text="Sanction Number"></spring:message></label>
							<div class="col-sm-4">
								<form:input path="refundAndAdjustmentDTO.sanctionNo" type="text" class="form-control" id="sanctionNo" maxlength="50"></form:input>
							</div>
							<apptags:date fieldclass="datepicker" labelCode="forefeiture.sanctionDate" datePath="refundAndAdjustmentDTO.sanctionDate" isMandatory="true" cssClass="custDate text-left" isDisabled="">
							</apptags:date>

						</div>
						<div class="form-group">
							<label class="col-sm-2 control-label required-control"><spring:message code="water.refundAdjustment.sanctionAuthority" text="Sanction Authority"></spring:message></label>
							<div class="col-sm-4">
								<form:input path="refundAndAdjustmentDTO.sanctionAuthority" type="text" class="form-control" id="sanctionAuth" maxlength="50"></form:input>
							</div>
						</div>
					</c:if>

					<div class="form-group">
						<c:if test="${command.refundAndAdjustmentDTO.remarksAEWW.size() != 0}">
							<label for="" class="col-sm-2 control-label required-control"><spring:message code="forefeiture.remark.AEWW" text="Remarks By AEWW" /></label>
							<div class="col-sm-4">
								<c:forEach var="rmrkAEWW" items="${command.refundAndAdjustmentDTO.remarksAEWW}" varStatus="status">
									<input type="text" value="${command.refundAndAdjustmentDTO.remarksAEWW[status.index]}" class="form-control margin-bottom-5" readonly="readonly" />
								</c:forEach>
							</div>
						</c:if>
						<c:if test="${command.refundAndAdjustmentDTO.remarksAO.size() != 0}">
							<label for="" class="col-sm-2 control-label required-control"><spring:message code="forefeiture.remark.AO" text="Remarks By AO" /></label>
							<div class="col-sm-4">
								<c:forEach var="rmrkAO" items="${command.refundAndAdjustmentDTO.remarksAO}" varStatus="status">
									<input type="text" value="${command.refundAndAdjustmentDTO.remarksAO[status.index]}" class="form-control margin-bottom-5" readonly="readonly" />
								</c:forEach>
							</div>
						</c:if>
					</div>


					<%---------------------------------Checker option Start----------------------------------------%>
					<div class="panel panel-default">
						<div class="panel-heading">
							<h4 class="panel-title">
								<a data-toggle="collapse" class="" data-parent="#accordion_single_collapse" href="#CheckAction"><spring:message code="workflow.checkAct.userAct" /></a>
							</h4>
						</div>

						<c:if test="${command.refundAndAdjustmentDTO.workFlowStatus ne 'Initiator'}">
							<%-- 	<apptags:CheckerAction hideForward="true"></apptags:CheckerAction> --%>

							<c:set var="radioButtonsRequired" value="Approve" />
							<c:set var="radioButtonsRequiredVal" value="APPROVED" />

							<c:if test="${!hideRejection}">
								<c:set var="radioButtonsRequired" value="${radioButtonsRequired},Reject" />
								<c:set var="radioButtonsRequiredVal" value="${radioButtonsRequiredVal},REJECTED" />
							</c:if>
							<c:if test="${!hideSendback}">
								<c:set var="radioButtonsRequired" value="${radioButtonsRequired},Send Back" />
								<c:set var="radioButtonsRequiredVal" value="${radioButtonsRequiredVal},SEND_BACK" />
							</c:if>

							<div class="panel-body">
								<div class="form-group">
									<apptags:radio cssClass="addInfo" radioLabel="${radioButtonsRequired}" radioValue="${radioButtonsRequiredVal}" labelCode="work.estimate.approval.decision" path="workflowActionDto.decision"
										changeHandler="loadDataBasedOnDecision(this)"></apptags:radio>
								</div>
								<%---------------------------------SendBack option----------------------------------------%>

								<div id="sendBack">
									<div class="form-group">
										<label class="col-sm-2 control-label" for="ownershiptype"><spring:message code="workflow.checkAct.event" /></label>
										<div class="col-sm-4">
											<form:select path="" class="form-control" id="serverEvent" onchange="loadAllEmpBasedOnEvent(this)">
												<form:option value="0">Select Event</form:option>
												<c:forEach items="${command.getWorkflowEventEmpList()}" var="lookUp" varStatus="key">
													<form:option value="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
												</c:forEach>
											</form:select>
										</div>
										<div id="sendBackEmp">
											<label class="col-sm-2 control-label" for="ownershiptype"><spring:message code="workflow.checkAct.emp" /></label>
											<div class="col-sm-4">
												<form:select path="workflowActionDto.sendBackToEmployee" class="form-control" multiple="multiple" id="eventEmp">
													<c:forEach items="${command.getCheckActMap()}" var="entry" varStatus="key">
														<form:option value="${entry.key}">${entry.value}</form:option>
													</c:forEach>
												</form:select>
											</div>
										</div>
									</div>
								</div>

								<%---------------------------------Common Comment----------------------------------------%>

								<form:hidden id="selectedServerEvent" path="" value="${command.workflowActionDto.sendBackToGroup}_${command.workflowActionDto.sendBackToLevel}" />
							</div>
						</c:if>
						<c:if test="${command.refundAndAdjustmentDTO.workFlowStatus eq 'Initiator'}">
							<input type="hidden" value="SUBMITTED" id="decisionInitiator">
							<form:hidden path="workflowActionDto.decision" value="SUBMITTED" />
							<form:hidden id="selectedServerEvent" path="" value="${command.workflowActionDto.sendBackToGroup}_${command.workflowActionDto.sendBackToLevel}" />
						</c:if>
						<div class="form-group padding-top-20">
							<apptags:textArea labelCode="workflow.checkAct.remark" path="workflowActionDto.comments" isMandatory="true" cssClass="mandColorClass comment" maxlegnth="200" />
						</div>

					</div>
					<%---------------------------------Checker option End----------------------------------------%>


					<div class="text-center margin-top-10">
						<button type="button" class="btn btn-success" title="Submit" onclick="saveApproval(this)" id="submitBtn">
							<i class="fa fa-sign-out padding-right-5" aria-hidden="true"></i>
							<spring:message code="water.btn.submit"></spring:message>
						</button>
						<apptags:backButton url="AdminHome.html"></apptags:backButton>
					</div>

				</form:form>
			</div>
		</div>
	</div>
</div>
