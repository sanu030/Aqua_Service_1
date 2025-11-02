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
		<div class="widget">
			<div class="widget-header">
				<h2>
					<spring:message code="balancesheet" text="Balance Sheet" />
				</h2>
			</div>
			<div class="widget-content padding">
				<form action="" method="get" class="form-horizontal">
					<div id="receipt">
						<div class="form-group">
							<div
								class="col-xs-8 col-sm-8 col-sm-offset-2 col-xs-offset-1  text-center">
								<h3 class="text-extra-large margin-bottom-0 margin-top-0">${ userSession.getCurrent().organisation.ONlsOrgname}</h3>
								<%-- <p>
									<spring:message code="balancesheet.fromno" text="Form No. 55S" /> --%>
									<!-- <br> --> <strong><spring:message
											code="balancesheetason" text="Balance Sheet as on" />:-
										${reportList.fromDate}</strong><%-- <br> <em><spring:message
											code="balancesheet.seerule" text="(See Rule No.195)" /></em> --%>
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

						<table class="table table-bordered table-condensed clear">
							<tr>
								<th><spring:message code="balancesheet.account.liability"
										text="Account liability" /></th>
								<th><spring:message code="balancesheet.schedule"
										text="Schedule No." /></th>
								<th><spring:message code="balancesheet.currentyear"
										text="Current Year Amount (Rs.)" /></th>
								<th><spring:message code="balancesheet.previousyear"
										text="Previous Year Amount (Rs.)" /></th>
							</tr>


							<c:forEach items="${reportList.liabilityList}"
								var="liabilityList">
								<tr>
									<td>${liabilityList.accountHead}</td>
									<td></td>
									<td align="right">${liabilityList.closingBalance}</td>
									<td align="right">${liabilityList.closingBalanceAsOn}</td>
								</tr>
							</c:forEach>
							
							<tr>
								<th colspan="2" style="text-align: center;"><spring:message
										code="accounts.receipt.mode_amount" text="Total Amount" /></th>
								<th style="text-align: right">${reportList.sumTransactionCR}</th>
								<th style="text-align: right">${reportList.sumTransactionDR}</th>
							</tr>

							<tr>
								<th><spring:message code="balancesheet.account.asset"
										text="Account Asset" /></th>
								<th><spring:message code="balancesheet.schedule"
										text="Schedule No." /></th>
								<th><spring:message code="balancesheet.currentyear"
										text="Current Year Amount (Rs.)" /></th>
								<th><spring:message code="balancesheet.previousyear"
										text="Previous Year Amount (Rs.)" /></th>
							</tr>

							<c:forEach items="${reportList.assetList}" var="assetList">
								<tr>
									<td>${assetList.accountHead}</td>
									<td></td>
									<td align="right">${assetList.closingBalance}</td>
									<td align="right">${assetList.closingBalanceAsOn}</td>
								</tr>
							</c:forEach>
							<tr>
								<th colspan="2" style="text-align: center;"><spring:message
										code="accounts.receipt.mode_amount" text="Total Amount" /></th>
								<th style="text-align: right">${reportList.sumClosingCR}</th>
								<th style="text-align: right">${reportList.sumClosingDR}</th>
							</tr>
							<tr>
								<td colspan="2" style="text-align: left;">${reportList.accountCode}</td>
								<td style="text-align: right">${reportList.previousInTotal}</td>
								<td style="text-align: right">${reportList.previousExpTotal}</td>
							</tr>
							<tr>
						</table>
						&nbsp
						<div class="row">
						
							<!-- <div class="col-sm-8 col-xs-6">
								<p>Head of Accounts</p>
								<p>Dated _________</p>
								<p>President Cantonment Board</p>
								<p>Dated..............20....</p>
								<p></p>
							</div>
							<div class="col-sm-4 col-xs-4">
								<p>Chief Executive Officer</p>
								<p>Dated _________</p>
								<p>Auditor*</p>
								<p>Dated..............20....</p>
							</div> -->
						</div>
					</div>
					<div class="text-center hidden-print padding-10">
						<button onclick="PrintDiv('${cheque.dishonor.register}');"
							class="btn btn-primary hidden-print">
							<i class="fa fa-print"></i> Print
						</button>
						<apptags:backButton url="AccountFinancialReport.html"
							cssClass="btn btn-danger"></apptags:backButton>
					</div>

				</form>
			</div>
		</div>
	</div>
</div>