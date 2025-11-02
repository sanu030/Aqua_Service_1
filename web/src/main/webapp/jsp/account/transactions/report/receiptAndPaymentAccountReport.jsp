<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<%
	response.setContentType("text/html; charset=utf-8");
%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib uri="www.ABMFrameworkTag.org" prefix="frameworktag"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<jsp:useBean id="date" class="java.util.Date" scope="request" />
<script src="js/account/accountFinancialReport.js"
	type="text/javascript"></script>
<script type="text/javascript"
	src="assets/libs/excel-export/jquery.tablesorter.js"></script>
<script type="text/javascript"
	src="assets/libs/excel-export/jquery.tablesorter.pager.js"></script>
<script type="text/javascript">
	$(function() {
		$(".table").tablesorter().tablesorterPager({
			container : $(".ts-pager"),
			cssGoto : ".pagenum",
			removeRows : false,
		});
		$(function() {
			$(".table").tablesorter({
				cssInfoBlock : "avoid-sort",
			});

		});
	});
</script>
<div id="content">
	<apptags:breadcrumb></apptags:breadcrumb>
	<div class="content">
		<!-- Start Content here -->
		<div class="widget">
			<div class="widget-header">
				<h2>
					<spring:message code="receipt.payment.title"
						text="Receipts & Payments" />
				</h2>
			</div>
			<div class="widget-content padding">
				<form action="" method="get" class="form-horizontal">
					<div id="receipt">
						<div class="form-group">
							<div
								class="col-xs-9 col-sm-8 col-sm-offset-2  text-center"">
								<h3 class="text-extra-large margin-bottom-0 margin-top-0">${userSession.getCurrent().organisation.ONlsOrgname}</h3>
								<%-- <p>
									<spring:message code="receipt.payment.form.number"
										text="Form No. 57S" /> --%>
									<!-- <br> --> <strong>Receipts and Payment Account for the
										period ${reportData.fromDate} To ${reportData.toDate}</strong><%-- <br>
									<em><spring:message code="receipt.payment.see.rule"
											text="(See Rule No. 195)" /></em>
								</p> --%>
							</div>
							<div class="col-sm-2 col-xs-3">
								<p>
									Date:
									<fmt:formatDate value="${date}" pattern="dd/MM/yyyy" />
									<br>Time:
									<fmt:formatDate value="${date}" pattern="hh:mm a" />
							</div>


						</div>
						<input type="hidden" value="${validationError}" id="errorId">

					<!-- 	<div class="padding-5 clear">&nbsp;</div> -->
						<div class="overflow-visible">
							<div id="export-excel">
								<table class="table table-bordered table-condensed  clear">
									<tr>
										<th style="text-align: left" colspan="3"><spring:message
												code="account.bankmaster.oppeningbal" text="Opening Balance" /></th>

									</tr>
									<tr>
										<td style="text-align: left"><spring:message
												code="receipt.payment.cash" text="Cash Account Balance" /></td>
										<td colspan="2" style="text-align: right">${reportData.openingBalanceIndianCurrency}</td>

									</tr>
									<tr>
										<td style="text-align: left"><spring:message
												code="receipt.payment.bank" text="Bank Account Balance" /></td>
										<td colspan="2" style="text-align: right">${reportData.totalBalance}
											${reportData.drCrType}</td>
									</tr>
									<tr>
										<th><spring:message code="account.deposit.receipt"
												text="Receipts Account Head" /></th>
										<th><spring:message code="receipt.payment.budget.amt"
												text="Budgeted Amount (Rs.)" /></th>
										<th><spring:message
												code="receipt.payment.actual.amt.receive"
												text="Actual Amount Received (Rs.)" /></th>
									</tr>
									<c:forEach items="${receiptSideList.listOfSum}"
										var="receiptSide" varStatus="row">

										<tr>
											<%-- <td>${receiptSide[0]}</td> --%>
											<td>${receiptSide.accountCode}</td>
											<td align="right">${receiptSide.budgetAmountIndianCurrency}</td>
											<td align="right">${receiptSide.actualAmountReceivedIndianCurrency}</td>
										</tr>


									</c:forEach>

									<tr>
										<%-- <td>${receiptSide[0]}</td> --%>
										<th style="text-align: right" colspan="2"><spring:message
												code="account.voucher.total" text="Total" /></th>

										<th class="text-right">${receiptSideList.sumAcutualAmountIndianCurrency}</th>
									</tr>
									<tr>
										<%-- <th><spring:message code="classified.abstact.acc.code" text="Account Code"/></th> --%>
										<th><spring:message code="account.deposit.payment"
												text="Payments Account Head" /></th>
										<th><spring:message code="receipt.payment.budget.amt"
												text="Budgeted Amount (Rs.)" /></th>
										<th><spring:message code="receipt.payment.amountpaid"
												text="Actual Amount Paid (Rs.)" /></th>
									</tr>
									<c:forEach items="${paymentSideList.listOfSum}"
										var="paymentSide">

										<tr>
											<td>${paymentSide.accountCode}</td>
											<td align="right">${paymentSide.budgetAmountIndianCurrency}</td>
											<td align="right">${paymentSide.actualAmountReceivedIndianCurrency}</td>
										</tr>
									</c:forEach>
									<tr>
										<th style="text-align: right" colspan="2"><spring:message
												code="account.voucher.total" text="Total" /></th>
										<%-- <th class="text-right">${paymentSideList.sumBudgetAmountIndianCurrency}</th> --%>
										<th class="text-right">${paymentSideList.sumAcutualAmountIndianCurrency}</th>
									</tr>



									<tr>
										<th style="text-align: left" colspan="3"><spring:message
												code="bank.master.closeBal" text="Closing Balance" /></th>

									</tr>
									<tr>
										<td style="text-align: left"><spring:message
												code="receipt.payment.cash" text="Cash Account Balance" /></td>
										<td colspan="2" class="text-right">${reportData.closingCash}</td>
									</tr>
									<tr>
										<td style="text-align: left"><spring:message
												code="receipt.payment.bank" text="Bank Account Balance" /></td>
										<td colspan="2" class="text-right">${reportData.closingAmt}</td>
									</tr>
								</table>
							</div>
							</div>
							<div class="padding-5 clear">&nbsp;</div>
							<div class="row">
								<%-- <div class="col-sm-8 col-xs-8">
									<p>
										<spring:message code="income.expenditure.head.acc"
											text="Head of Accounts" />
									</p>
									<p>
										<spring:message code="income.expenditure.dated"
											text="Dated _________" />
									</p>
									<p>
										<spring:message code="income.expenditure.president.cantonment"
											text="President Cantonment Board" />
									</p>
									<p>
										<spring:message code="income.expenditure.dated.twenty"
											text="Dated..............20...." />
									</p>
									<p></p>
								</div>
								<div class="col-sm-4 col-xs-4">
									<p>
										<spring:message code="income.expenditure.chief.officer"
											text="Chief Executive Officer" />
									</p>
									<p>
										<spring:message code="income.expenditure.dated"
											text="Dated _________" />
									</p>
									<p>
										<spring:message code="income.expenditure.auditor"
											text="Auditor*" />
									</p>
									<p>
										<spring:message code="income.expenditure.dated.twenty"
											text="Dated..............20...." />
									</p>
								</div> --%>
							</div>
							<div class="padding-5 clear">&nbsp;</div>
						</div>
						<div class="text-center hidden-print padding-10">
							<button onclick="PrintDiv('receipt');"
								class="btn btn-primary hidden-print">
								<i class="fa fa-print"></i>
								<spring:message code="account.budgetestimationpreparation.print"
									text="Print" />
							</button>
							<button type="button" class="btn btn-danger"
								onclick="window.location.href='AccountFinancialReport.html'">
								<spring:message code="account.bankmaster.back" text="Back" />
							</button>
						</div>
					
				</form>
			</div>
		</div>
	</div>
</div>