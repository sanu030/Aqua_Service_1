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

<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>
				<spring:message code="cheque.payment.register"
					text="CHEQUE REGISTER" />
			</h2>
		</div>
		<div class="widget-content padding">
			<div id="receipt">
				<div class="form-group">
					<div
						class="col-xs-8 col-sm-8 col-sm-offset-2 col-xs-offset-1  text-center">
						<h3 class="text-extra-large margin-bottom-0 margin-top-0">
							<p>${userSession.getCurrent().organisation.ONlsOrgname}<br>
								<spring:message code="cheque.payment.register"
									text="CHEQUE REGISTER" />
								<br>
								<spring:message code="cheque.payment.register.fromdate"
									text="From Date:" />
								${reportData.fromDate}
								<spring:message code="cheque.payment.register.todate"
									text="To Date:" />
								${reportData.toDate}
							</p>
						</h3>
					</div>
					<div class="col-sm-2 col-xs-3">
						<p>
							Date:
							<fmt:formatDate value="${date}" pattern="dd/MM/yyyy" />
							<br>Time:
							<fmt:formatDate value="${date}" pattern="hh:mm a" />
					</div>
				</div>
				<div class="padding-5 clear">&nbsp;</div>
				<div class="overflow-visible">
					<div id="export-excel">
						<table class="table table-bordered table-condensed">
							<thead>
								<tr>
									<th><spring:message code="cheque.payment.srno"
											text="Sr. No." /></th>
									<th><spring:message
											code="cheque.payment.bankpayment.voucherno.date"
											text="Bank Payment Voucher No. Date" /></th>
									<th><spring:message code="cheque.payment.orderno.date"
											text="Bill Number & Date" /></th>
									<th width="10%"><spring:message
											code="cheque.payment.register.namepayee.naturepayment"
											text="Name of the  Payee & Nature of the Payment" /></th>
									<th><spring:message
											code="cheque.payment.register.cheque.draft.date"
											text="Cheque/Draft No" /></th>
									<th><spring:message code="cheque.payment.register.payment"
											text="Payment Amount(Rs.)" /></th>
									<th width="10%"><spring:message
											code="cheque.payment.register.enterby" text="Entered By" /></th>
									<th><spring:message
											code="cheque.payment.register.dateofissue.cheque.draft"
											text="Date of Issue of Cheque/Draft" /></th>
									<th><spring:message
											code="cheque.payment.register.signature"
											text="Signature of the Receipent of Cheque/Draft" /></th>
									<th><spring:message
											code="cheque.payment.register.dateof.clearence"
											text="Date of Clearence" /></th>
									<th><spring:message code="cheque.payment.register.remarks"
											text="Remarks" /></th>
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
								<c:forEach items="${reportData.listofchequepayment}"
									var="chequepayment">
									<tr class="text-center">
										<td>${chequepayment.index}</td>
										<td>${chequepayment.paymentNo}<br>${chequepayment.paymentDates}</td>
										<td>${chequepayment.billNo}<br>${chequepayment.billEntryDate}</td>
										<td>${chequepayment.vendorName}&
											${chequepayment.particular}</td>
										<td>${chequepayment.chequeNo}<br>${chequepayment.instrumentDate}</td>
										<td style="text-align: right">${chequepayment.paymentAmnt}</td>
										<td>${chequepayment.approvedBy}</td>
										<td>${chequepayment.issuanceDate}</td>
										<td></td>
										<td>${chequepayment.chequeIssueDate}</td>
										<td></td>
									</tr>
								</c:forEach>
							</tbody>
							<tr>
								<th colspan="5" style="text-align: right"><strong><spring:message
											code="cheque.payment.register.total" text="TOTAL" /></strong></th>
								<td style="text-align: right"><strong>${reportData.totalPaymentAmnt}</strong></td>
								<th colspan="6">&nbsp;</th>
							</tr>

						</table>
					</div>
				</div>
			</div>
			<div class="text-center hidden-print padding-10">
				<button onclick="PrintDiv('receipt');"
					class="btn btn-primary hidden-print">
					<i class="fa fa-print"></i>
					<spring:message code="account.budgetestimationpreparation.print"
						text="Print" />
				</button>
				<button type="button" class="btn btn-danger"
					onclick="window.location.href='AccountExpensesReports.html'">
					<spring:message code="account.bankmaster.back" text="Back" />
				</button>
			</div>

		</div>
	</div>
</div>