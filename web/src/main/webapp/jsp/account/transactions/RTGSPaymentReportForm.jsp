<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>

<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/mainet/script-library.js"></script>
<script src="js/account/transaction/RTGSPaymentEntry.js"
	type="text/javascript"></script>

<script>
$(".datepicker").datepicker({
    dateFormat: 'dd/mm/yy',
	changeMonth: true,
	changeYear: true,
	maxDate: '0',
});
$(".datepicker").datepicker('setDate', new Date()); 
</script>
<script language="javascript">
	function printdiv(printpage)
	{
		var headstr = "<html><head><title></title></head><body>";
		var footstr = "</body>";
		var newstr = document.all.item(printpage).innerHTML;
		var oldstr = document.body.innerHTML;
		document.body.innerHTML = headstr+newstr+footstr;
		window.print();
		document.body.innerHTML = oldstr;
		return false;
	}
</script>

<!-- Start Content here -->
<div class="widget">
	<div class="widget-header">
		<h2>RTGS Payment Advice</h2>
	</div>
	<div class="widget-content padding">
		<form:form method="POST" action="PaymentEntry.html"
			cssClass="form-horizontal" name="paymentEntry" id="paymentEntry"
			modelAttribute="oPaymentReportDto">
			<div id="receipt">
				<div class="form-group">
					<div class="col-xs-12 text-center">
						<h3 class="text-extra-large margin-bottom-0 margin-top-0">${userSession.getCurrent().organisation.ONlsOrgname}</h3>
						<%-- <p>
							<spring:message code="account.contra.voucher.form.number"
								text="Form No. 22S" /> --%>
							<!-- <br> --> RTGS Payment Advice <%-- <br>
							<spring:message code="account.contra.voucher.see.rule"
								text="(See Rule No. 45, 164)" />
						</p>          --%>
					</div>
				</div>
				<table class="table table-bordered table-condensed">
					<tr>
						<%-- <th style="text-align: left"><spring:message
								code="voucher.template.entry.master.vouchertype"
								text="Voucher Type" /></th>
						<td>${oPaymentReportDto.voucherType}</td> --%>
						<th  style="text-align: left"><spring:message code=""
								text="RTGS Entry No." /></th>
						<td>${oPaymentReportDto.voucherNo}</td>
						<th style="text-align: left">Payment Date</th>
						<td colspan="2">${oPaymentReportDto.payDate}</td>
					</tr>
					<%-- <tr>

						<th style="text-align: left"><spring:message code="direct.payment.entry.paymode"
								text="Mode of Payment" /></th>
						<td>${oPaymentReportDto.paymentMode}</td>
						
						<th style="text-align: left">Payment Date</th>
						<td>${oPaymentReportDto.payDate}</td>
					</tr> --%>
					
					<c:forEach items="${oPaymentReportDto.listOfTbPaymentRepor}"
						var="listOfTbPayment" varStatus="status">
						<c:set value="${status.index}" var="count"></c:set>
						<tr>
							<th style="text-align: left"><spring:message
									code="" text="ULB Bank Name" />
							</th>
							<td>${listOfTbPayment.bankName}</td>
							<th style="text-align: left"><spring:message
									code="" text="Branch Name" />
							</th>
							<td colspan="2">${listOfTbPayment.branchName}</td>
						</tr>
						<tr>
							<th style="text-align: left"><spring:message
									code="" text="Bank A/c No" />
							</th>
							<td>${listOfTbPayment.bankNumber}</td>
							<th style="text-align: left"><spring:message
									code="" text="Cheque No." />
							</th>
							<td colspan="2">${oPaymentReportDto.chequeNo}</td>
						</tr>
						<%-- <tr>
							<th style="text-align: left"><spring:message
									code="direct.payment.entry.bank.acc.number" text="Bank A/c No" /></th>
							<td colspan="3">${listOfTbPayment.bankNumber}</td>
						</tr> --%>
					</c:forEach>
					<%-- <tr>
						<th style="text-align: left"><spring:message code="direct.payment.entry.cheque.number"
								text="cheque No." /></th>
						<td colspan="3">${oPaymentReportDto.chequeNo}</td>
					</tr> --%>
					<%-- <tr>
						<th style="text-align: left"><spring:message code="direct.payment.entry.cheque.date"
								text="Cheque Date." /></th>
						<td colspan="3">${oPaymentReportDto.instrumentDate}</td>
					</tr> --%>
					<%-- <tr>
						<th style="text-align: left"><spring:message code="accounts.receipt.amt.in.words"
								text="Amount in Words" /></th>
						<td colspan="3">${oPaymentReportDto.amountInWords}</td>
					</tr> --%>
					<%-- <tr>
						<th style="text-align: left"><spring:message
								code="account.payment.entry.report.vendoraccountcode" text="Name of The Claimant" /></th>
						<td colspan="3">${oPaymentReportDto.vendorAccountHead}</td>
					</tr> --%>
						<tr>
							<th style="text-align: left" ><spring:message code=""
									text="Beneficiary Name" /></th>
							<th style="text-align: left" ><spring:message code=""
									text="Bank Name & Baranch Name" /></th>
							<th style="text-align: left" ><spring:message code=""
									text="Beneficiary A/c No." /></th>
							<th style="text-align: left" ><spring:message code=""
									text="IFSC Code" /></th>
							<th ><spring:message code="direct.payment.entry.amount"
									text="Amount (Rs.)" /></th>
						</tr>
						
						<c:forEach items="${oPaymentReportDto.paymentDetailsDto}"
						var="directPaymentList" varStatus="status">
						<tr>
							<td>${directPaymentList.vendorName}</td>
							<td>${directPaymentList.bankName} - ${directPaymentList.branchName}</td>
							<td>${directPaymentList.bankAccountNumber}</td>
							<td>${directPaymentList.ifscCode}</td>
							<td style="text-align: right">${directPaymentList.paymentAmountDesc}</td>
						</tr>
						</c:forEach>	

					<tr>
						<th colspan="4" class="text-right"><spring:message
								code="account.voucher.total" text="Total" /></th>
						<th style="text-align:right">${oPaymentReportDto.voucherAmount}</th>

					</tr>
					<tr>
						<th style="text-align: left"><spring:message code="accounts.receipt.amt.in.words"
								text="Amount in Words" /></th>
						<td colspan="4">${oPaymentReportDto.amountInWords}</td>
					</tr>
					<%-- <tr>
						<th><spring:message code="accounts.receipt.narration"
								text="Narration" /></th>
							<th style="text-align: left"><spring:message
								code="account.deposit.narration" text="Narration" /></th>
						<td colspan="3">${oPaymentReportDto.narration}</td>
					</tr> --%>
					<%-- <tr>
						<td colspan="4"
							class="height-155 text-right vertical-align-bottom"><p>...................................................................................</p>
							<p>
								<spring:message code="account.voucher.auth.offc.sign"
									text="Signature of Authorised Officer" />
							</p>
							<p>
								<spring:message code="account.voucher.auth.offc.name"
									text="(Name / Designation of the Authorised Officer)" />
							</p></td>
					</tr> --%>
				</table>


				<div class="text-center hidden-print padding-10">
					<button onclick="printdiv('receipt');"
						class="btn btn-primary hidden-print">
						<i class="fa fa-print"></i>
						<spring:message code="account.budgetestimationpreparation.print"
							text="Print" />
					</button>
					<input type="button" class="btn btn-danger"
						onclick="javascript:openRelatedForm('RTGSPaymentEntry.html');"
						value="<spring:message code="water.btn.cancel"/>" id="cancelEdit" />
				</div>
			</div>
		</form:form>
	</div>
</div>
