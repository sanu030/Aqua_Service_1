<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<%
	response.setContentType("text/html; charset=utf-8");
%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib uri="www.ABMFrameworkTag.org" prefix="frameworktag"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<jsp:useBean id="date" class="java.util.Date" scope="request" />
<script src="js/account/accountFinancialReport.js"
	type="text/javascript"></script>

<script type="text/javascript"
	src="assets/libs/excel-export/jquery.tablesorter.js"></script>
<script type="text/javascript"
	src="assets/libs/excel-export/jquery.tablesorter.pager.js"></script>

<script>
	$(function() {
		$(".table").tablesorter().tablesorterPager({
			container : $(".ts-pager"),
			cssGoto : ".pagenum",
			removeRows : false,
		});
	});
	$(function() {

		$(".table").tablesorter({

			cssInfoBlock : "avoid-sort",

		});

	});
	//Print Div
</script>
<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>Register of Deposits</h2>
		</div>
		<div class="widget-content padding">
			<form action="" method="get" class="form-horizontal">
				<div id="receipt">
					<div class="form-group">
						<div
							class="col-xs-8 col-sm-8 col-sm-offset-2 col-xs-offset-1 text-center">
							<h3 class="text-extra-large margin-bottom-0 margin-top-0">${ userSession.getCurrent().organisation.ONlsOrgname}</h3>
							<%-- <p>
								<spring:message code="account.deposit.formnumber"
									text="Form No. 50S" /> --%>
								<!-- <br> --> <strong><spring:message
										code="account.deposit.registerofdeposit"
										text="Register of deposits" /></strong><%-- <br> <em><spring:message
										code="account.deposit.see.rule"
										text="(See Rule No.181, 183,184)" /></em>
							</p> --%>
							<p>From Date: ${reportData.fromDate} To Date:
								${reportData.toDate}</p>
						</div>
						<div class="col-sm-2 col-xs-3">
							<p>
								Date:
								<fmt:formatDate value="${date}" pattern="dd/MM/yyyy" />
								<br>Time:
								<fmt:formatDate value="${date}" pattern="hh:mm a" />
							</p>
						</div>
					</div>
					<!-- <div class="padding-5 clear">&nbsp;</div> -->
					<div class="overflow-visible">
						<div id="export-excel">
							<table class="table table-bordered table-condensed clear">
								<thead>
									<tr>

										<th><spring:message code="account.deposit.depNo"
												text="Deposit No." /></th>
										<th width="10%"><spring:message
												code="account.deposit.name" text="Name of the Depositor." /></th>
										<th width="25%"><spring:message
												code="account.deposit.purpose" text="Purpose of deposit" /></th>
										<th width="10%"><spring:message
												code="account.deposit.deposittype" text="Type of Deposit" /></th>
										<th><spring:message
												code="account.deposit.amountofdeposit"
												text=" Deposit Amount (Rs.)" /></th>
										<th width="10%"><spring:message
												code="account.deposit.receiptvoucher"
												text="Receipt Voucher No.& Date" /></th>
										<th width="10%"><spring:message
												code="account.deposit.amountrecovereds"
												text="Recovered Amount (Rs.)" /></th>
										<th width="10%"><spring:message
												code="account.deposit.voucher.adjustment"
												text="Adjustment/ Forfeiture Amount (Rs.)" /></th>
										<th width="10%"><spring:message
												code="account.deposit.amountofdeposits"
												text="Refund Amount (Rs.)" /></th>
										<th width="10%"><spring:message
												code="account.deposit.balance" text="Balance (Rs.)" /></th>
									</tr>
								</thead>
								<tfoot>
									<tr>
										<th colspan="10" class="ts-pager form-horizontal">
											<div class="btn-group">
												<button type="button" class="btn first">
													<i class="fa fa-step-backward" aria-hidden="true"></i>
												</button>
												<button type="button" class="btn prev">
													<i class="fa fa-arrow-left" aria-hidden="true"></i>
												</button>
											</div> <span class="pagedisplay"></span> <!-- this can be any element, including an input -->
											<div class="btn-group">
												<button type="button" class="btn next">
													<i class="fa fa-arrow-right" aria-hidden="true"></i>
												</button>
												<button type="button" class="btn last">
													<i class="fa fa-step-forward" aria-hidden="true"></i>
												</button>
											</div> <select class="pagesize input-mini form-control"
											title="Select page size">
												<option selected="selected" value="10" class="form-control">10</option>
												<option value="20">20</option>
												<option value="30">30</option>
												<option value="all">All Records</option>
										</select> <select class="pagenum input-mini form-control"
											title="Select page number"></select>
										</th>
									</tr>
								</tfoot>
								<c:forEach items="${reportData.listOfDeposit}"
									var="depositRegister">
									<tr>

										<td align="right">${depositRegister.depositNumber}</td>
										<td>${depositRegister.payerPayee}</td>
										<td>${depositRegister.accountCode}<br>${depositRegister.depositNarration}</td>
										<td>${depositRegister.typeOfDeposit}</td>
										<td align="right">${depositRegister.depositAmountIndianCurrency}</td>
										<td align="center">${depositRegister.depositRecieptNumber}<br>${depositRegister.depositDate}</td>
										<td align="right">${depositRegister.recoveredDepositAmountIndianCurrency}</td>
										<td align="right">${depositRegister.adjustmentForfeitureAmount}<br>${depositRegister.adjustmentForfeitureNo}</td>
										<td align="right">${depositRegister.voucherAmountIndianCurrency}<br>${depositRegister.voucherNo}</td>
										<td align="right">${depositRegister.depositBalanceIndianCurrency}</td>
									</tr>
								</c:forEach>
								</tbody>
								<tbody class="avoid-sort">
									<tr>
										<th colspan="4" class="text-right">Total</th>
										<th class="text-right">${reportData.totalDepositIndianCurrency}</th>
										<th></th>
										<th class="text-right">${reportData.totalRecoveredDepositAmountIndianCurrency}</th>
										<th class="text-right">${reportData.totalAdjustmentForfeitureAmount}</th>
										<th class="text-right">${reportData.voucherAmountIndianCurrency}</th>
										<th class="text-right">${reportData.totalBalanceIndianCurrency}</th>
									</tr>

								</tbody>
							</table>
						</div>
					</div>
				</div>

				<div class="text-center hidden-print padding-10">
					<button onclick="PrintDiv('${account.deposit.formnumber}');"
						class="btn btn-success hidden-print" type="button">
						<i class="fa fa-print"></i> Print
					</button>
					<button type="button" class="btn btn-danger"
						onclick="window.location.href='AccountDailyReports.html'">
						<spring:message code="account.bankmaster.back" text="Back" />
					</button>
				</div>
			</form>
		</div>
	</div>
</div>