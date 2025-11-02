<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>

<script type="text/javascript" src="js/masters/trasactions/reversal/CommonReversalEntry.js"></script>

<style>
.chBox {
	margin-left: 0px !important;
	margin-top: 10px !important;
}
</style>

<script>
	$(document).ready(function() {
		$('.datepicker').datepicker({
			dateFormat : 'dd/mm/yy',
			changeMonth : true,
			changeYear : true
		});
	});
</script>

<apptags:breadcrumb></apptags:breadcrumb>

<div class="content">

	<div class="widget">
		<div class="widget-header">
			<h2>
				<strong><spring:message code="receipt.cancellationHeader" text="Receipt Cancellation"/></strong>
			</h2>

		</div>

		<div class="widget-content padding">
			<div class="mand-label clearfix">
				<span><spring:message code="property.Fieldwith" /><i class="text-red-1">* </i> <spring:message code="property.ismandatory" /></span>
			</div>
			<form:form action="CommonReversalEntry.html" class="form-horizontal form" name="CommonReversalEntry" id="CommonReversalEntry">
			<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv" style="display: none;"></div>
				<jsp:include page="/jsp/tiles/validationerror.jsp" />
				<input type="hidden" id="saveMode" value="${command.saveMode}">

				<div class="accordion-toggle ">
					<div class="form-group">

						<%-- <apptags:select labelCode="Ward" isMandatory="true" items="${command.ward}" path="trasactionReversalDTO.locId" selectOptionLabelCode="select" isLookUpItem="true" cssClass="form-control"></apptags:select> --%>

						<label class="col-sm-2 control-label " for=""><spring:message code="water.Ward" text="Ward" /></label>
						<div class="col-sm-4">
							<form:input path="trasactionReversalDTO.locName" onchange="" readonly="true" cssClass="form-control  mandColorClass " autocomplete="off" id="LocName" disabled="" />

						</div>

						<label class="col-sm-2 control-label"><spring:message code="common.reversal.type" text="Bill Type" /><span class="mand">*</span></label>
						<div class="col-sm-4">
							<%-- <form:hidden path="" id="transactionTypeIdHidden" /> --%>


							<form:select path="trasactionReversalDTO.transactionType" id="transactionType" cssClass="form-control ">
								<%-- <c:forEach items="${command.transactionType}" var="lookUp"> --%>
								<form:option value="0">Select</form:option>
								<form:option value="P">Prior 2001 Bill</form:option>
								<form:option value="A">After 2001 Bill</form:option>
								<form:option value="S">Supplementary Bill</form:option>
								<%-- 	</c:forEach> --%>
							</form:select>

						</div>

					</div>
					<div class="form-group">
						<label class="col-sm-2 control-label"><spring:message code="water.ReceiptNo" text="Receipt No." /><span class="mand">*</span></label>
						<div class="col-sm-4">
							<form:input path="trasactionReversalDTO.transactionNo" id="transactionNo" class="form-control mandColorClass" />
						</div>

						<label class="col-sm-2 control-label required-control"><spring:message code="helpdesk.receipt.date" text="Receipt Date" /></label>
						<div class="col-sm-4">
							<div class="input-group">
								<form:input path="trasactionReversalDTO.transactionDate" class="datepicker form-control mandColorClass dateClass" id="transDate" data-rule-required="true" placeholder="DD/MM/YYYY"
									autocomplete="off"
								/>
								<span class="input-group-addon"><i class="fa fa-calendar"></i></span>

							</div>
						</div>

						<%-- 	<apptags:textArea isMandatory="true" labelCode="Reason" path="tbServiceReceiptMasBean.receiptDelRemark" maxlegnth="500" cssClass="preventSpace">
							</apptags:textArea> --%>

					</div>
					<div class="form-group">
						<apptags:textArea isMandatory="true" labelCode="Reason" path="trasactionReversalDTO.reasonOfCancellation" maxlegnth="500" cssClass="preventSpace">
						</apptags:textArea>
						<form:hidden path="tbServiceReceiptMasBean.receiptDelRemark" id="receiptDelRemark" />
						<label class="col-sm-2 control-label "><spring:message code="common.ogRecReturn" text="Is Original Receipt Returned" /></label>
						<div class="col-sm-1">
							<form:checkbox path="" cssClass="chBox" id="originalReceipt" value="true" name="originalReceipt" />
						</div>
						<label class="col-sm-2 control-label required-control"><spring:message code="common.CarbonCpyRec" text="Is Carbon Copy Of Receipt In Hand" /></label>
						<div class="col-sm-1">
							<form:checkbox path="" cssClass="chBox" id="carbonCopy" value="true" name="carbonCopy" />
						</div>
					</div>
					
			<div class="form-group">
		<c:if test="${command.trasactionReversalDTO.locId  eq 1}">
		
			 <label class="col-sm-2 control-label required-control"><spring:message code="" text="Charge Back" /></label>
						<div class="col-sm-1">
							<form:checkbox path="" cssClass="chBox" id="isChargeBack" value="true" name="isChargeBack" />
							
						</div>
			</c:if>	
   </div>
    
    
  
						

					<div class="form-group searchBtn">
						<div class="text-center padding-bottom-10">
							<button type="button" class="btn btn-blue-2" id="serchBtn" onclick="CommonReversalEntrySerach()">
								<i class="fa fa-search"></i>
								<spring:message code="water.plumber.search" />
							</button>
							<button type="button" class="btn btn-warning " id="resetBtn" onclick="CommonReversalEntryReset(this)"><spring:message code="water.btn.reset" /></button>
							<button type="button" class="btn btn-danger" id="btn3" onclick="window.location.href='AdminHome.html'"><spring:message code="water.btn.cancel" /></button>
						</div>

						<input type="hidden" id="reverseId" name="reverseFlag" value="">

					</div>
					<div class="div_receiptDetails">
						<div class="text-left padding-top-20">
							<label class="col-sm-1 control-label"><spring:message code="receivable.demand.entry.ccn.idn" text="CCN/IDN No." /></label>
							<div class="col-sm-2">
								<form:input path="" id="ccn" class="form-control mandColorClass" readonly="true" value="${command.ccnNo}" />
							</div>
							<div class="col-sm-1"></div>
							<label class="col-sm-1 control-label"><spring:message code="water.report.pdate" text="Receipt Date" /></label>
							<div class="col-sm-2">
								<form:input path="tbServiceReceiptMasBean.rmDate" id="rcptDate" class="form-control mandColorClass dateClass" readonly="true" />
							</div>
							<div class="col-sm-1"></div>
							<label class="col-sm-1 control-label"><spring:message code="helpdesk.receipt.amount" text="Receipt Amount" /></label>
							<div class="col-sm-2">
								<form:input path="tbServiceReceiptMasBean.rmAmount" id="rcptAmnt" class="form-control mandColorClass" readonly="true" />
							</div>
						</div>
						<div class="table-responsive clear padding-top-20" id="PropDetails">
							<table id="datatables" class="table table-striped table-bordered">
								<thead>
								<thead>
									<tr>
										<th colspan="${5}" class="text-center" rowspan="1"><spring:message code="helpdesc.ccn.bllDet" text="Bill Details" /></th>
									</tr>
									<tr>
										<th width="2%"><spring:message code="water.nodues.srno" text="Sr.No" /></th>
										<th width="15%"><spring:message code="water.billDistributionForm.BillNo" text="Bill No" /></th>
										<th width="15%"><spring:message code="water.waterBillGeneration.BillDate" text="Bill Date" /></th>
										<th width="15%"><spring:message code="helpdesk.billdetails.billamount" text="Bill Amount" /></th>
										<th width="10%"><spring:message code="common.billPaid.Amount" text="Bill Paid Amount" /></th>
									</tr>
								</thead>


								<tbody>
									<c:forEach var="billDetail" items="${command.billDetails}" varStatus="status">

										<tr>

											<td align="center"><label class="margin-left-20">${status.index+1}</label></td>
											<td class="text-center">${billDetail.billNo}</td>
											<td class="text-center"><fmt:formatDate pattern="dd/MM/yyyy" value="${billDetail.createdDate}" /></td>
											<fmt:formatNumber var="totalAmount" value="${billDetail.totalAmount}" pattern="#"></fmt:formatNumber>
											<td class="text-center">${totalAmount}</td>
											<fmt:formatNumber var="paidBillAmount" value="${billDetail.paidBillAmount}" pattern="#"></fmt:formatNumber>
											<td class="text-center">${paidBillAmount}</td>
											<!-- 		<td class="text-center">
											<button class="btn btn-primary btn-sm" title='Reverse' type="button" onclick="showField()">
												<i class='fa fa-file-text-o' aria-hidden='true'></i>
											</button> <button class="btn btn-primary btn-sm" title='Receipt Reversal' type="button" onclick="Reversal(this)"><i class='fa fa-file-text-o' aria-hidden='true'></i></button>

										</td>
 -->
										</tr>
									</c:forEach>
								</tbody>
							</table>

						</div>

						<div class="table-responsive clear padding-top-20" id="instruDetails">
							<table id="datatables" class="table table-striped table-bordered">
								<thead>
								<thead>
									<tr>
										<th colspan="${6}" class="text-center" rowspan="1"><spring:message code="" text="Instrument Details" /></th>
									</tr>
									<tr>

										<th width="2%"><spring:message code="water.nodues.srno" text="Sr.No" /></th>
										<th width="15%"><spring:message code="water.pymentmode" text="Payment Mode" /></th>
										<th width="15%"><spring:message code="water.ChequeNo" text="Cheque Number" /></th>
										<th width="15%"><spring:message code="water.refundAdjustment.micrCode" text="MICR Code" /></th>
										<th width="10%"><spring:message code="water.Chequedate" text="Cheque Date" /></th>
										<th width="10%"><spring:message code="water.refundAdjustment.table.amount" text="Amount" /></th>
									</tr>
								</thead>
								<tbody>
									<c:forEach var="receiptModeList" items="${command.tbServiceReceiptMasBean.multiReceiptModeDetail}" varStatus="status">

									<tr>

										<td align="center"><label class="margin-left-20">${status.count}</label></td>
										
										<td class="text-center">${receiptModeList.rdDrawnon }</td>
										<td class="text-center">${receiptModeList.rdChequeddno}</td>
										<td class="text-center">${receiptModeList.insMrcrCode}</td>
										<td class="text-center"><fmt:formatDate pattern="dd/MM/yyyy" value="${receiptModeList.rdChequedddate}" /></td>
										<fmt:formatNumber var="rdAmount" value="${receiptModeList.rdAmount}" pattern="#"></fmt:formatNumber>
										<td class="text-center">${rdAmount}</td>

									</tr>
									</c:forEach>
								</tbody>
							</table>
						</div>

						<div class="form-group" id="reasonForDeletion">
							<%-- <div class="form-group" id="">
							<apptags:textArea isMandatory="true" labelCode="Reason" path="tbServiceReceiptMasBean.receiptDelRemark" maxlegnth="500" cssClass="preventSpace">
							</apptags:textArea>
						</div> --%>
							<div class="form-group" id="">
								<div class="text-center padding-top-20">
									<button type="button" class="btn btn-warning " id="deleteBtn" onclick="Reversal(this)">
										<i class="fa fa-trash"></i>
										<spring:message code="common.cancelReceipt" text="Cancel Receipt" />
									</button>
									<button type="button" class="btn btn-danger" id="btn3" onclick="window.location.href='AdminHome.html'"><spring:message code="water.btn.cancel" /></button>
								</div>
							</div>
						</div>
					</div>
				</div>
			</form:form>
		</div>
	</div>
</div>
