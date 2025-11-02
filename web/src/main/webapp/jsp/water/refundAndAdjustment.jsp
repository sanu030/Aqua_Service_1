<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/water/refundAndAdjustment.js"></script>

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
			<form:form action="RefundAndAdjustment.html" method="get" class="form-horizontal">

				<div class="form-group">
					<label class="col-sm-2 control-label required-control"><spring:message code="water.refundAdjustment.ccn" text="CCN Number" /></label>
					<div class="col-sm-4">
						<form:input path="refundAndAdjustmentDTO.ccnNo" id="ccnNumber" type="text" class="form-control" maxlength="12" />
					</div>
					<div class="col-sm-4">
						<button type="button" class="btn btn-blue-3" id="search" onclick="getOutstandingBillDetails(this)">
							<i class="fa fa-search padding-right-5 " aria-hidden="true"></i>
							<spring:message code="water.refundAdjustment.view" text="View"></spring:message>
						</button>
					</div>
				</div>

			</form:form>

		</div>
		<div class="widget-content padding">


			<form:form action="RefundAndAdjustment.html" method="post" class="form-horizontal" name="" id="depositRefundAndAdjustment">

				<h4>
					<spring:message code="water.refundAdjustment.depositHeading" text="Deposit Details"></spring:message>
				</h4>
				<div class="form-group">
				<label class="col-sm-2 control-label ">Refund to BMC</label>
					<div class="col-sm-4">
						<form:checkbox path="refundAndAdjustmentDTO.moveToMcgmFlag" id="moveToMcgmFlagId" value="Y"/>
					</div>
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

				<div class="form-group">
					<label class="col-sm-2 control-label "><spring:message code="water.refundAdjustment.caseNo" text="Case No"></spring:message></label>
					<div class="col-sm-4">
						<form:input path="refundAndAdjustmentDTO.caseNo" type="text" class="form-control" id="caseNo" disabled="true"></form:input>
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
								<th colspan="2" class="text-right padding-top-10"><spring:message code="water.refundAdjustment.table.subtotal" text="Sub Total" /></th>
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
				<label class="col-sm-2 control-label "><spring:message code="water.refundAdjustment.decision" text="Decision For Deposite Refund/Adjustment"></spring:message></label>
					<div>
						
							<c:if test="${refundAmnt gt 0 and adjustmntAmnt gt 0}">
								<div class="radio col-sm-6">
									<label class="radio-inline margin-top-15"> <form:radiobutton class="escewcDiv" path="refundAndAdjustmentDTO.adjustmentOnly" value="B" id="refndAdjst" disabled="" /> <spring:message code="" text="Refund And Adjusment"></spring:message></label>
								</div>
							</c:if>
							<c:if test="${refundAmnt gt 0 and  adjustmntAmnt eq 0}">
								<div class="radio col-sm-6">
									<label class="radio-inline margin-top-15"> <form:radiobutton class="escewcDiv" path="refundAndAdjustmentDTO.adjustmentOnly" value="R" id="refundOnly" disabled="" /> <spring:message code="" text="Refund Only"></spring:message></label>
								</div>
							</c:if>
							<c:if test="${command.refundAndAdjustmentDTO.outStandingAmnt gt 0 and adjustmntAmnt gt 0}">
						<div class="radio col-sm-6">
							<label class="radio-inline margin-top-15"> <form:radiobutton class="escewcDiv" path="refundAndAdjustmentDTO.adjustmentOnly" value="A" id="adjstOnly" disabled="" /> <spring:message code="" text="Adjustment Only"></spring:message></label>
						</div>
						</c:if>
					</div>
				</div>
				<!--Defect-#13494--06-06-2019-Manish Chaurasiya  -->
				<!--Validation For Length--New Connection Register No And Page No  -->
				<div class="form-group">

					<label class="col-sm-2 control-label required-control"><spring:message code="water.refundAdjustment.newConnectionRegisterNo" text="New Connection Register No And Page No"></spring:message></label>
					<div class="col-sm-4">
						<form:input path="refundAndAdjustmentDTO.regPageNo" type="text" class="form-control " id="regPageNoId" maxlength="15"></form:input>
					</div>
				</div>
				<div class="form-group">
					<label class="col-sm-2 control-label required-control"><spring:message code="water.refundAdjustment.reasonForRefund" text="Reason For Refund/Adjustment"></spring:message></label>
					<div class="col-sm-4">
						<form:textarea path="refundAndAdjustmentDTO.reasonOfRefund" rows="1" cols="50" class="form-control" id="reasonOfRefund" />
					</div>
					<label class="col-sm-2 control-label required-control"><spring:message code="water.refundAdjustment.firstRemarkByAeww" text="First Remark By AEWW"></spring:message></label>
					<div class="col-sm-4">
						<form:textarea path="refundAndAdjustmentDTO.firstRemark" rows="1" cols="50" class="form-control" id="firstRemarkByAeww" maxlength="250"/>
					</div>
				</div>

				<!--Bank Details Div Start--Bank Details Show Only When Refund Is Not 0  -->

				<div id="bnkDetails">

					<div class="form-group bankDetails">
						<label class="col-sm-2 control-label required-control"><spring:message code="water.refundAdjustment.bankName" text="Name Of Bank"></spring:message></label>
						<div class="col-sm-4">
							<form:input path="refundAndAdjustmentDTO.bankName" type="text" class="form-control" id="bankName" maxlength="50"></form:input>
						</div>
						<label class="col-sm-2 control-label required-control"><spring:message code="water.refundAdjustment.branchName" text="Name Of Branch"></spring:message></label>
						<div class="col-sm-4">
							<form:input path="refundAndAdjustmentDTO.branchName" type="text" class="form-control" id="brachName" maxlength="50"></form:input>
						</div>
					</div>

					<div class="form-group bankDetails">
						<label class="col-sm-2 control-label required-control"><spring:message code="water.refundAdjustment.micrCode" text="MICR Code"></spring:message></label>
						<div class="col-sm-4">
							<form:input path="refundAndAdjustmentDTO.micrCode" type="text" class="form-control hasNumber" id="micrCodeId" maxlength="9"></form:input>
						</div>
						<label class="col-sm-2 control-label required-control"><spring:message code="water.refundAdjustment.ifscCode" text="IFSC Code"></spring:message></label>
						<div class="col-sm-4">
							<form:input path="refundAndAdjustmentDTO.ifscCode" type="text" class="form-control" id="ifscCodeId" maxlength="11"></form:input>
						</div>
					</div>

					<div class="form-group bankDetails">
						<label class="col-sm-2 control-label required-control"><spring:message code="water.refundAdjustment.bankType" text="Bank Account Type" /></label>
						<div class="col-sm-4">
							<c:set var="baseLookupCode" value="ACT" />
							<form:select path="refundAndAdjustmentDTO.bankType" class="form-control" id="bankType">
								<form:option value="0">
									<spring:message code="water.select" />
								</form:option>
								<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
									<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
								</c:forEach>
							</form:select>
						</div>

						<label class="col-sm-2 control-label required-control"><spring:message code="water.refundAdjustment.acNumber" text="Account Number"></spring:message></label>
						<div class="col-sm-4">
							<form:input path="refundAndAdjustmentDTO.accountNo" type="text" class="form-control hasNumber" id="accNumber" maxlength="16"></form:input>
						</div>
					</div>
				</div>
				<!-- Bank Details Div End -->










				<div class="form-group"></div>

				<div class="text-center margin-top-10">
					<button type="button" class="btn btn-success" title="Submit" onclick="Proceed(this)" id="submitBtn">
						<i class="fa fa-sign-out padding-right-5" aria-hidden="true"></i>
						<spring:message code="water.btn.submit"></spring:message>
					</button>

					<button type="button" class="btn btn-warning" title="Reset" onclick="javascript:openRelatedForm('RefundAndAdjustment.html');">
						<i class="fa fa-undo padding-right-5" aria-hidden="true"></i>
						<spring:message code="water.btn.reset"></spring:message>
					</button>
					<apptags:backButton url="AdminHome.html"></apptags:backButton>
				</div>

			</form:form>
		</div>
	</div>
</div>
