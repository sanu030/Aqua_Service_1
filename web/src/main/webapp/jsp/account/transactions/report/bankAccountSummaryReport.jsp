<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<%
    response.setContentType("text/html; charset=utf-8");
%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib uri="www.ABMFrameworkTag.org" prefix="frameworktag"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<jsp:useBean id="date" class="java.util.Date"  scope="request"/>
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

	$(document).ready(function() {
		$('.fancybox').fancybox();
	});
	$(function() {

		$(".table").tablesorter({

			cssInfoBlock : "avoid-sort",

		});

	});
</script>


<!-- Start Content here -->
<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>Bank Account Wise Balance Statement</h2>
		</div>
		<div class="widget-content padding">

			<form action="" method="get" class="form-horizontal">
				<div id="receipt">
					<div class="form-group">
						<div
							class="col-xs-8 col-sm-8 col-sm-offset-2 col-xs-offset-1 text-center">
							<h3 class="text-extra-large margin-bottom-0 margin-top-0">${userSession.getCurrent().organisation.ONlsOrgname}<br>
								Bank Account Wise Balance Statement
							</h3>
							<p>From Date:${reportData.fromDate} &nbsp; To Date:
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
							<table class="table table-bordered table-condensed">
								<thead>
									<tr>
										<th>Bank Name/Br. Name</th>
										<th>A/C Type</th>
										<th>Bank a/c No.</th>
										<th>Opening Balace Rs.</th>
										<th>Receipts Amount Rs.</th>
										<th>Payments Amount Rs.</th>
										<th>Closing Balance Rs.</th>
									</tr>
								</thead>
								<tfoot>

									<tr>
										<th colspan="7" class="ts-pager form-horizontal">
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
								<tbody>
									<c:forEach items="${reportData.bankAccountSummary}"
										var="bankAcntSummary">
										<tr>
											<td>${bankAcntSummary.bankname}</td>
											<td>${bankAcntSummary.accountType}</td>
											<td>${bankAcntSummary.bankAcNo}</td>
											<td style="text-align: right">${bankAcntSummary.openingBalancers}</td>
											<td style="text-align: right">${bankAcntSummary.receiptAmt}</td>
											<td style="text-align: right">${bankAcntSummary.paymentAmnt}</td>
											<td style="text-align: right">${bankAcntSummary.closingAmt}</td>
										</tr>
									</c:forEach>
								</tbody>
								<tbody class="avoid-sort">
									<tr>
										<th colspan="3" class="text-right">Total</th>
										<th style="text-align: right">${reportData.totalOpeningBalancers}</th>
										<th style="text-align: right">${reportData.totalReceiptAmt}</th>
										<th style="text-align: right">${reportData.totalPaymentAmt}</th>
										<th style="text-align: right">${reportData.totalClosingAmt}</th>
									</tr>
								</tbody>
							</table>
						</div>
					</div>
				</div>
				<div class="text-center hidden-print padding-10">
					<button onclick="PrintDiv('${cheque.dishonor.register}');"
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




