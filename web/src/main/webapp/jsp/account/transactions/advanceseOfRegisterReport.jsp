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
<script src="js/account/accountFinancialReport.js"
	type="text/javascript"></script>
<jsp:useBean id="date" class="java.util.Date" scope="request" />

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
					<spring:message code="accounts.registerof.advances.header"
						text="Register of Advances" />
				</h2>
			</div>
			<div class="widget-content padding">
				<form action="" method="get" class="form-horizontal">
					<div id="receipt">
						<div class="form-group padding-bottom-10">
							<div class="col-xs-10 text-center">
								<h3 class="text-extra-large margin-bottom-0 margin-top-0">${userSession.getCurrent().organisation.ONlsOrgname}</h3>
								<strong> <spring:message
										code="accounts.registerof.advances.heading"
										text="Register of Advances As On Date" />:
									${command.advanceEntryDTO.advanceDate}
								</strong>
								
							<%-- <p>
									<spring:message code="accounts.registerof.advances.form"
										text="Form No. 49M (19B)" />
									<br> <em><spring:message
											code="accounts.registerof.advances.rules.no"
											text="(See Rule No. 171)" /></em>
								</p> --%>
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
					<!-- 	<div class="padding-5 clear">&nbsp;</div> -->
						<div class="overflow-visible">
							<div id="export-excel">
								<table class="table table-bordered table-condensed">
									
									<thead>
										<tr>
											<th><spring:message
													code="accounts.registerof.advances.sr.no" text="Sr.No." /></th>
											<th><spring:message
													code="accounts.registerof.advances.date" text="Date" /></th>
											<th><spring:message
													code="accounts.registerof.advances.nameof.person"
													text="Name of the Person to whom the advance is paid" /></th>
											<th><spring:message
													code="accounts.registerof.advances.particulars"
													text="Particulars of the Advance" /></th>
											<th><spring:message
													code="accounts.registerof.advances.bank.payment"
													text="Bank Payment Voucher Number & Date" /></th>
											<th><spring:message
													code="accounts.registerof.advances.payment.order"
													text="Payment Order Number & Date" /></th>
											<th><spring:message
													code="accounts.registerof.advances.amount"
													text="Amount(Rs.)" /></th>
											<th><spring:message
													code="accounts.registerof.advances.date.ofpayment"
													text="Date Of Repayment/Adjustment" /></th>
											<th><spring:message
													code="accounts.registerof.advances.voucher.number"
													text="Voucher Number of Repayment/Adjustment" /></th>
											<th><spring:message
													code="accounts.registerof.advances.balanace.remaining"
													text="Balance Remaining unadjusted at the end of year" /></th>
											<th><spring:message
													code="accounts.registerof.advances.remarks" text="Remarks" /></th>
										</tr>
									</thead>
									<tfoot>
										<tr>
											<th colspan="11" class="ts-pager form-horizontal">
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
										<c:forEach
											items="${command.advanceEntryDTO.advanceLedgerList}"
											var="advanceLedgerList">
											<tr>
												<td>${advanceLedgerList.prAdvEntryNo}</td>
												<td>${advanceLedgerList.advanceDate}</td>
												<td>${advanceLedgerList.vendorName}</td>
												<td>${advanceLedgerList.payAdvParticulars}</td>
												<td align="right">${advanceLedgerList.paymentNumber}<br>${advanceLedgerList.advPaymentDate}</td>
												<td align="right">${advanceLedgerList.payAdvSettlementNumber}<br>${advanceLedgerList.advPaymentOrderDate}</td>
												<td align="right">${advanceLedgerList.advanceAmount}</td>
												<td align="right">${advanceLedgerList.receiptAdjustmentNo}<br>${advanceLedgerList.receiptRepaymentDate}</td>
												<td align="right">${advanceLedgerList.voucherNo}<br>${advanceLedgerList.voucherDate}</td>
												<td align="right">${advanceLedgerList.balanceAmount}</td>
												<td></td>
											</tr>
										</c:forEach>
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
							onclick="backAbstractForm();">
							<spring:message code="account.bankmaster.back" text="Back" />
						</button>
					</div>

				</form>
			</div>
		</div>
	</div>
</div>