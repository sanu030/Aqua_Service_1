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
			<h2>Budget Head Income Provision Report</h2>
		</div>
		<div class="widget-content padding">
			<form action="" method="get" class="form-horizontal">
				<div id="receipt">
					<div
						class="col-xs-8 col-sm-8 col-sm-offset-2 col-xs-offset-2  text-center">
						<h3 class="text-large margin-bottom-0 margin-top-0 text-bold">
							${ userSession.getCurrent().organisation.ONlsOrgname} <br>Budget
							Head Income Provision Report
						</h3>
						<p>For Financial Year:${reportData.financialYear}</p>
					</div>

					<div class="col-sm-2">
						<p>
							<fmt:formatDate value="${date}" pattern="dd/MM/yyyy" />
							<br>
							<fmt:formatDate value="${date}" pattern="hh:mm a" />
						</p>
					</div>


					<div class="clearfix padding-10"></div>
					<div class="overflow-visible">
						<div id="export-excel">
							<table class="table table-bordered  table-fixed">
								<thead>
									<tr>
										<th>Head Code</th>
										<th>Head Description</th>
										<th>Projected Revenue</th>
										<th>Collected</th>
										<th>Balance ToBe Achived</th>
									</tr>
								</thead>
								<tfoot class="tfoot">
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
									<c:forEach items="${reportData.listOfBudgetEstimation}"
										var="listofReceiptsBudget">
										<tr>
											<td>${listofReceiptsBudget.accountCode}</td>
											<td>${listofReceiptsBudget.accountHead}</td>
											<td style="text-align: right">${listofReceiptsBudget.originalEst}</td>
											<td style="text-align: right">${listofReceiptsBudget.totalOrgEsmtAmt}</td>
											<td style="text-align: right">${listofReceiptsBudget.totalBalance}</td>
										</tr>
									</c:forEach>
								</tbody>
								<tfoot class="avoid-sort">

									<tr>
										<th colspan="2" style="text-align: right">TOTAL</th>
										<th style="text-align: right">${reportData.totalrevenue}</th>
										<th style="text-align: right">${reportData.totalCollected}</th>
										<th style="text-align: right">${reportData.sumofTotalBalance}</th>

									</tr>
								</tfoot>

							</table>
						</div>
					</div>
				</div>
				<%-- <div class="text-center hidden-print padding-10">

						<button onClick="PrintDiv('${ userSession.getCurrent().organisation.ONlsOrgname}');"class="btn btn-primary hidden-print">
							<i class="fa fa-print"></i>
							<spring:message code="account.budgetestimationpreparation.print"
								text="Print" />
						</button>
						
						<button type="button" class="btn btn-danger"
							onclick="window.location.href='AccountBudgetReports.html'">
							<spring:message code="account.bankmaster.back" text="Back" />
						</button>
					</div> --%>
				<div class="text-center hidden-print padding-10">
					<button onclick="PrintDiv('${cheque.dishonor.register}');"
						class="btn btn-success hidden-print" type="button">
						<i class="fa fa-print"></i> Print
					</button>
					<button type="button" class="btn btn-danger"
						onclick="window.location.href='AccountBudgetReports.html'">
						<spring:message code="account.bankmaster.back" text="Back" />
					</button>
				</div>
			</form>
		</div>
	</div>
</div>