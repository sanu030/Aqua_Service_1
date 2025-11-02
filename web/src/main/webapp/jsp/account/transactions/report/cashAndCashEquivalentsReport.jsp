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
</script>
<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>Cash & Cash Equivalents</h2>
		</div>
		<div class="widget-content padding">
			<form action="" method="get" class="form-horizontal">
				<div id="receipt">
					<div class="form-group">
						<div
							class="col-xs-8 col-sm-8 col-sm-offset-2 col-xs-offset-1  text-center">
							<h3 class="text-extra-large margin-bottom-0 margin-top-0">${userSession.getCurrent().organisation.ONlsOrgname}</h3>
							<!-- <p>
								Form No. 5S<br> --> <span class="text-bold"> Statement
									of Cash and Cash Equivalents as on Date:
									${reportData.transactionDate}</span><!-- <br> <em>(See rule no.
									25)</em> -->
							<!-- </p> -->
						</div>
						<div class="col-sm-2 col-xs-3">
							<p>
								Date:
								<fmt:formatDate value="${date}" pattern="dd/MM/yyyy" />
								<br>Time:
								<fmt:formatDate value="${date}" pattern="hh:mm a" />
						</div>
					</div>
					<!-- <div class="padding-5 clear">&nbsp;</div> -->
					<div class="overflow-visible">
						<div id="export-excel">
							<table class="table table-bordered table-condensed clear">
								<thead>
									<tr>
										<th>Sr. No.</th>
										<th>Particulars</th>
										<th>Amount (Rs.)</th>
										<th>Amount (Rs.)</th>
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
									<tr>
										<td></td>
										<td><strong>Cash and Bank Balances</strong></td>
										<td></td>
										<td>&nbsp;</td>
									</tr>
									<tr>
										<td>1.1</td>
										<td>${reportData.accountHead}</td>
										<td style="text-align: right">${reportData.closingBalance}</td>
										<td>&nbsp;</td>
									</tr>
									<c:forEach items="${reportData.listCashEquvalent}"
										var="cashequivalentlist" varStatus="count">
										<tr>
											<td>2.${count.count}</td>
											<td>${cashequivalentlist.accountCode}</td>
											<td style="text-align: right">${cashequivalentlist.closingBalance}</td>
											<td style="text-align: right"></td>
										</tr>
									</c:forEach>
								</tbody>
								<tr>
									<th colspan="2" class="text-right">Total</th>
									<th>&nbsp;</th>
									<th style="text-align: right">${reportData.totalbankAmts}</th>
								</tr>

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
						onclick="window.location.href='AccountFinancialReport.html'">
						<spring:message code="account.bankmaster.back" text="Back" />
					</button>
				</div>

			</form>
		</div>
	</div>
</div>
