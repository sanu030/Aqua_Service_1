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
<div id="content">
	<div class="widget">
		<div class="widget-header">
			<h2>
				<spring:message
					code="accounts.outstanding.bill.register.account.head"
					text="Statement of Outstanding Liability for Expenses" />
			</h2>
		</div>
		<div class="widget-content padding">
			<form action="" method="get" class="form-horizontal">
				<div id="receipt">
					<div class="form-group">
						<div class="col-xs-10 text-center">
							<h3 class="text-extra-large margin-bottom-0 margin-top-0">${ userSession.getCurrent().organisation.ONlsOrgname}</h3>
							<strong><spring:message
									code="accounts.outstanding.bill.register.head"
									text="STATEMENT OF OUTSTANDING LIABILITY FOR EXPENSES" /></strong><br>
							<spring:message code="accounts.outstanding.bill.register.ason"
								text="AS ON" />
							${OutStandingBilldata.fromDate}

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
						<div class="col-xs-6 text-left">
							<p class="margin-left-50">
								<strong><spring:message
										code="accounts.outstanding.bill.register.department"
										text="Name of Department:" />${OutStandingBilldata.department}</strong>
							</p>
						</div>
					</div>
					<div class="clearfix padding-10"></div>
					<!-- <div class="padding-5 clear">&nbsp;</div> -->
					<div class="overflow-visible">
						<div id="export-excel">
							<table class="table table-bordered table-condensed">
								<thead>
									<tr>
										<th><spring:message
												code="accounts.outstanding.bill.register.srno"
												text="Sr. no." /></th>
										<th><spring:message
												code="accounts.outstanding.bill.register.supplier"
												text="Name of the Supplier/Contractor" /></th>
										<th><spring:message
												code="accounts.outstanding.bill.register.payable"
												text="Nature of Payable" /></th>
										<th><spring:message
												code="accounts.outstanding.bill.register.account"
												text="Code of Account" /></th>
										<th><spring:message
												code="accounts.outstanding.bill.register.dateof.bill"
												text="Date of Bill" /></th>
										<th><spring:message
												code="accounts.outstanding.bill.register.bill.amount"
												text="Bill Amount(Rs.)" /></th>
										<th><spring:message
												code="accounts.outstanding.bill.register.grant"
												text="In respect of Grant/Special Fund" /></th>
										<th><spring:message
												code="accounts.outstanding.bill.register.remarks"
												text="Remarks" /></th>
									</tr>
								</thead>
								<tfoot>
									<tr>
										<th colspan="8" class="ts-pager form-horizontal">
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
									<c:forEach items="${OutStandingBilldata.listOfBillRegister}"
										var="billData" varStatus="status">
										<tr>
											<td class="text-center">${status.count}</td>
											<td>${billData.vendorName}</td>
											<td>${billData.narration}</td>
											<td>${billData.accountHead}</td>
											<td>${billData.billEntryDate}</td>
											<td class="text-right">${billData.billtoatalAmt}</td>
											<td class="text-right">${billData.billAmountStr}</td>
											<td></td>
										</tr>
									</c:forEach>
									<tr>
										<th colspan="6" class="text-right"><spring:message
												code="accounts.outstanding.bill.register.total" text="TOTAL" /></th>
										<td class="text-right">
											${OutStandingBilldata.actualAmountStr}</td>
										<td></td>
									</tr>
									<tr>
										<td colspan="8" style="line-height: 50px;"><strong><spring:message
													code="accounts.outstanding.bill.register.amount"
													text="Amount(in Words) RS:" /> </strong>${OutStandingBilldata.amountInWords}</td>
									</tr>

								</tbody>
							</table>
						</div>
					</div>
					<div class="row">

						<div class="col-sm-4 col-sm-offset-8">
							<p class="margin-top-10">
								<spring:message
									code="accounts.outstanding.bill.register.prepared"
									text="Prepared By**:" />
								____________________________
							</p>
							<p class="margin-top-15">
								<spring:message
									code="accounts.outstanding.bill.register.checked"
									text="Checked By**:" />
								____________________________
							</p>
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
						onclick="window.location.href='OutstandingBillRegister.html'">
						<spring:message code="account.bankmaster.back" text="Back" />
					</button>
				</div>

			</form>
		</div>
	</div>
</div>
