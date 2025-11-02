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
<script src="js/account/accountFinancialReport.js"
	type="text/javascript"></script>

<jsp:useBean id="date" class="java.util.Date" scope="request" />
<script type="text/javascript"
	src="assets/libs/excel-export/jquery.tablesorter.js"></script>
<script type="text/javascript"
	src="assets/libs/excel-export/jquery.tablesorter.pager.js"></script>
<!-- <script type="text/javascript">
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
</script> -->


<div id="content">
	<apptags:breadcrumb></apptags:breadcrumb>
	<div class="content">
		<!-- Start Content here -->
		<div class="widget">
			<div class="widget-header">
				<h2>
					<spring:message code="income.expenditure.title"
						text="Income and Expenditure" />
				</h2>
			</div>
			<div class="widget-content padding">
				<form action="" method="get" class="form-horizontal">
					<div id="receipt">
						<div class="form-group">
							<div
								class="col-xs-8 col-sm-8 col-sm-offset-2 col-xs-offset-1  text-center">
								<h3 class="text-extra-large margin-bottom-0 margin-top-0">${userSession.getCurrent().organisation.ONlsOrgname}</h3>
								<%-- <p>
									<spring:message code="income.expenditure.acc.formno"
										text="Form No. 56S" /> --%>
									<!-- <br> --> <strong><spring:message
											code="income.expenditure.acc.yearend"
											text="Income and Expenditure Account for the year ended" />
										${reportData.financialYear}</strong><%-- <br> <em><spring:message
											code="income.expenditure.acc.rule" text="(See Rule No. 195)" /></em>
								</p> --%>
								<strong>From Date: ${reportData.fromDate} To Date:
									${reportData.toDate}</strong>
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
								<table class="table table-bordered table-condensed">
									<thead>
										<tr>
											<th><spring:message code="classified.abstact.acc.code"
													text="Account Head" /></th>
											<th><spring:message
													code="income.expenditure.schedule.number"
													text="Schedule No." /></th>
											<th><spring:message
													code="income.expenditure.current.year.amt"
													text="Current Year Amount (Rs.)" /></th>
											<th><spring:message
													code="income.expenditure.previous.year.amt"
													text="Previous Year Amount (Rs.)" /></th>
										</tr>
									</thead>
								



									<tbody>
										<c:forEach items="${reportData.listOfIncome}" var="income">
											<tr>
												<td>${income.accountCode }</td>
												<%-- <td>${income.accountHead }</td> --%>
												<td></td>
												<td align="right">${income.currentYearAmount }</td>
												<td align="right">${income.previousIncome }</td>
											</tr>
										</c:forEach>
									</tbody>
									
										<tr>
											<th>A &nbsp;</th>
											<th><spring:message
													code="income.expenditure.totalincome" text="Total Income" /></th>

											<th style="text-align: right">${reportData.totalCrAmount}</th>
											<th style="text-align: right">${reportData.previousInTotal}</th>
										</tr>
	                                   <tbody>
										<c:forEach items="${reportData.listOfExpenditure}"
											var="expenditure">
											<tr>
												<td>${expenditure.accountCode}</td>
												<%-- <td>${expenditure.accountHead}</td> --%>
												<td></td>
												<td align="right">${expenditure.currentYearAmount}</td>
												<td align="right">${expenditure.priviousExp}</td>

											</tr>
										</c:forEach>
									</tbody>
									<tr>
										<th>B &nbsp;</th>
										<th><spring:message code="income.expenditure.totalexp"
												text="Total Expenditure" /></th>

										<th style="text-align: right">${reportData.totalDrAmount}</th>
										<th style="text-align: right">${reportData.previousExpTotal}</th>
									</tr>

									<tr>
										<td colspan="2" style="text-align: left;"><spring:message
												code="income.expenditure.substract.sum.amount"
												text="<b>A-B</b> Net balance being surplus/deficit carried over to General Fund" /></td>
										<td style="text-align: right">${reportData.totalcurrentAmt}</td>
										<td style="text-align: right">${reportData.totaltransferAmts}</td>
									</tr>

								</table>
							</div>
						</div>
						<br>
						<div class="row">
							<div class="col-sm-8 col-xs-8">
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
							</div>
						</div>
						<p class="text-small">
							<spring:message code="income.expenditure.note1"
								text="Note: 1. Heads shown in the format are illustrative and not exaustive. The Board may show heads upto detailed head level as per requirement." />
						</p>
						<input type="hidden" value="${validationError}" id="errorId">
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