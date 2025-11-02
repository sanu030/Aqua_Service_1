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
<script type="text/javascript"
	src="assets/libs/excel-export/jquery.tablesorter.js"></script>
<script type="text/javascript"
	src="assets/libs/excel-export/jquery.tablesorter.pager.js"></script>
<script src="js/account/accountFinancialReport.js"
	type="text/javascript"></script>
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
<style>
@media print {
	@page {
		size: landscape
	}
	.table-responsive {
		overflow: visible;
		padding: 0;
	}
	.table-responsive>.table>thead>tr>th, .table-responsive>.table>tbody>tr>th,
		.table-responsive>.table>tfoot>tr>th, .table-responsive>.table>thead>tr>td,
		.table-responsive>.table>tbody>tr>td, .table-responsive>.table>tfoot>tr>td
		{
		white-space: normal;
	}
}
</style>
<!-- Start Content here -->
<div class="widget">
	<div class="widget-header">
		<h2>Register of Bills</h2>
	</div>

	<div class="widget-content padding">
		<div id="receipt">
			<div class="form-group">
				<div class="col-xs-10 text-center">
					<h3 class="text-extra-large margin-bottom-0 margin-top-0">${ userSession.getCurrent().organisation.ONlsOrgname}</h3>
					<!-- <p>
						Form No. 23S<br> <strong>Register of Bills</strong><br>
						<em>(See Rule No.78,81,154)</em>
					</p>
					<p> -->
					<div>
					 <strong>Register of Bills</strong>
					</div>
					<p>
						<span class="text-bold">From Date:
							${billReportdata.fromDate} To Date: ${billReportdata.toDate}</span>
					</p>
				</div>
				<div class="col-sm-2">
					<p>
						<strong><spring:message code="" text="Date" /></strong> :
						<fmt:formatDate value="${date}" pattern="dd/MM/yyyy" />
					</p>
					<p>
						<strong><spring:message
								code="accounts.financial.audit.trail.time" text="Time" /></strong> :
						<fmt:formatDate value="${date}" pattern="hh:mm a" />
					</p>
				</div>
			</div>
			<div class="clearfix padding-10"></div>
			<div class="overflow-visible">
				<div id="export-excel">
					<table class="table table-bordered table-condensed">
						<thead>
							<tr>
								<th width="54">Sr. No.</th>
								<th width="90">Bill No.<br>Bill Date
								</th>
								<th width="150">Name of the claimant/ contractor/ vendor</th>
								<th width="57">Work / Supply Order No.</th>
								<th width="65">Total Value of work done or supply made</th>
								<th width="150">Particulars</th>
								<th style="width: 60">Sanction Amount (Rs.)<br>
									Sanction Date
								</th>
								<th>Disallowed Amount (Rs.)</th>
								<th>Deduction Amount(Rs.)</th>
								<th>Amount Paid (Rs.)</th>
								<th>Balance Outstanding (Rs.)</th>
								<th>Remarks and Reasons for disallowance/ delay in payment</th>
							</tr>
						</thead>
						<tfoot>
							<tr>
								<th colspan="15" class="ts-pager form-horizontal">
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
							<c:forEach items="${billReportdata.listOfBillRegister}"
								var="billRegister">
								<tr class="text-center">
									<td>${billRegister.count}</td>
									<td>${billRegister.billNo}<br>${billRegister.billEntryDate}</td>
									<td>${billRegister.vendorName}</td>
									<td>${billRegister.invoiceNumber}</td>
									<td class="text-right">${billRegister.invoiceValueStr}</td>
									<td class="text-left">${billRegister.narration}</td>
									<td class="text-right">${billRegister.billtoatalAmt}<br>${billRegister.checkerDate}
									</td>
									<td class="text-right">${billRegister.totalDisallowedAmountStr}</td>
									<td class="text-right">${billRegister.dedcutionAmountStr}</td>
									<td class="text-right">${billRegister.payee}</td>
									<td class="text-right">${billRegister.totalBillAmountStr}</td>
									<td class="text-left">${billRegister.disallowedRemark}</td>
								</tr>
							</c:forEach>
						</tbody>
						<tr>
							<th colspan="4" class="text-right">Total</th>
							<th class="text-right"><Strong>${billReportdata.billtoatalAmt}</Strong></th>
							<th>&nbsp;</th>
							<th class="text-right"><Strong>${billReportdata.totalSactAmt}</Strong></th>
							<th class="text-right"><Strong>${billReportdata.totalDedcutionsAmountStr}</Strong></th>
							<th class="text-right"><Strong>${billReportdata.sumDeductionAmt}</Strong></th>
							<th class="text-right"><Strong>${billReportdata.totalPayments}</Strong></th>
							<th class="text-right">${billReportdata.totalBalance}</th>
							<th>&nbsp;</th>
						</tr>
					</table>
				</div>
			</div>
		</div>
		<div class="text-center hidden-print padding-10">
			<button onclick="PrintDiv('${accounts.receipt.challan}');"
				class="btn btn-primary hidden-print">
				<i class="fa fa-print"></i>
				<spring:message code="account.budgetestimationpreparation.print"
					text="Print" />
			</button>
			<button type="button" class="btn btn-danger"
				onclick="window.location.href='BillRegister.html'">
				<spring:message code="account.bankmaster.back" text="Back" />
			</button>
		</div>

	</div>
</div>

