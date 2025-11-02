<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<link href="assets/libs/jquery-datatables/css/dataTables.bootstrap.css" rel="stylesheet" type="text/css">
<script src="assets/libs/jquery-datatables/js/dataTables.bootstrap.js"></script>
<!-- Start Content here -->
<div class="content">
	<span class="btn-group dropleft pull-right hidden-xs hidden-sm">
		<button type="button" title="Scroll" class="btn dropdown-toggle padding-left-10 padding-right-10" data-toggle="dropdown" aria-haspopup="true" aria-expanded="false" id="dropdown-button">
			<i class="fa fa-angle-double-down down-arrow" aria-hidden="true"></i>
		</button> <span class="dropdown-menu" aria-labelledby="dropdown-button"> <!-- Dropdown menu links --> <a class="dropdown-item" href="additionalCharges">Additional Charges Details</a>
	</span>
	</span>
	<!-- Start info box -->
	<div class="widget">
		<div class="widget-header">
			<h2>
				<spring:message code="" text="Help Desk" />
			</h2>
		</div>
		<div class="widget-content padding">
			<div class="height-400">
			<form:form id="helpDesk_id" name="" class="form-horizontal form" action="HelpDesk.html" method="post">
				<section id="additionalCharges">
					<h4>
						<spring:message code="" text="Additional Charges" />
					</h4>
					<div class="table-responsive">
						<table class="table table-bordered text-center" id="additionalCharges_Details">
							<thead>
								<tr>
									<th class="center"><spring:message code="helpdesk.billdetails.billnumber" text="Bill Number" /></th>
									<th width="10%" class="text-center" ><spring:message code="helpdesk.billdetails.billdate" text="Bill Date" /></th>
									<th class="center"><spring:message code="" text="Bill Due Date" /></th>
									<th class="center"><spring:message code="helpdesk.billdetails.billamount" text="Bill Amount" /></th>
									<th class="center"><spring:message code="" text="Arrear Interest" /></th>
									<th class="center"><spring:message code="" text="Outstanding Amount" /></th>
									<th class="center"><spring:message code="" text="Adjustment Amount" /></th>
									<th class="center"><spring:message code="" text="Meter Rent" /></th> 
									<th width="10%" class="center"><spring:message code="" text="Int To Date" /></th> 
									
									<%-- <th class="center"><spring:message code="" text="From Date" /></th>
									<th class="center"><spring:message code="" text="To Date" /></th> --%>
									<%-- <th class="center"><spring:message code="" text="Total Amount" /></th> --%>
									<%-- <th class="center"><spring:message code="" text="Balance Arrear Interest" /></th> --%>
									<%-- <th class="center"><spring:message code="" text="Total Arrears Without Int" /></th> --%>
									<%-- <th class="center"><spring:message code="" text="Total Arrears" /></th> --%>
									<%-- <th class="center"><spring:message code="" text="Additional Balance Interest" /></th> --%>
									<%-- <th width="10%" class="center"><spring:message code="" text="Total Interest" /></th>  --%>
									
									


								</tr>
							</thead>
							<tbody>
								<c:if test="${not empty command.tbUnpaidBillMas}">
									<c:forEach items="${command.tbUnpaidBillMas}" var="tbUnpaidBillMas" varStatus="status">
										<tr>
											<td align="center">${tbUnpaidBillMas.bmNo}</td>
											<td align="center"><fmt:formatDate type="date" value="${tbUnpaidBillMas.bmBilldt}" pattern="dd-MM-yyyy" /></td>
											<td align="center"><fmt:formatDate type="date" value="${tbUnpaidBillMas.bmDuedate}" pattern="dd-MM-yyyy" /></td>
											<fmt:formatNumber var="bmTotalAmount" value="${tbUnpaidBillMas.bmTotalAmount}" pattern="#"></fmt:formatNumber>
											<td align="center">${bmTotalAmount}</td>
											<fmt:formatNumber var="arrearInterest" value="${tbUnpaidBillMas.arrearInterest}" pattern="#"></fmt:formatNumber>
											<td align="center">${arrearInterest}</td>
											<fmt:formatNumber var="outstandingAmount" value="${tbUnpaidBillMas.totalOutstandingCal}" pattern="#"></fmt:formatNumber>
											<td align="center">${outstandingAmount}</td>
											<fmt:formatNumber var="billAdjAmt" value="${tbUnpaidBillMas.billAdjAmt}" pattern="#"></fmt:formatNumber>
											<td align="center">${billAdjAmt}</td>
											<fmt:formatNumber var="taxtotal" value="${tbUnpaidBillMas.taxtotal}" pattern="#"></fmt:formatNumber>
											<td align="center">${taxtotal}</td>
											<td align="center"><fmt:formatDate type="date" value="${tbUnpaidBillMas.intTo}" pattern="dd-MM-yyyy" /></td>
											
											<%-- <td align="center"><fmt:formatDate type="date" value="${tbUnpaidBillMas.bmFromdt}" pattern="dd-MM-yyyy" /></td>
											<td align="center"><fmt:formatDate type="date" value="${tbUnpaidBillMas.bmTodt}" pattern="dd-MM-yyyy" /></td> --%>
											<%-- <fmt:formatNumber var="bmTotalBalAmount" value="${tbUnpaidBillMas.bmTotalBalAmount}" pattern="#"></fmt:formatNumber>
											<td align="center">${bmTotalBalAmount}</td> --%>
											<%-- <fmt:formatNumber var="balanceArrearInterest" value="${tbUnpaidBillMas.balanceArrearInterest}" pattern="#"></fmt:formatNumber>
											<td align="center">${balanceArrearInterest}</td> --%>
											<%-- <fmt:formatNumber var="bmTotalArrearsWithoutInt" value="${tbUnpaidBillMas.bmTotalArrearsWithoutInt}" pattern="#"></fmt:formatNumber>
											<td align="center">${bmTotalArrearsWithoutInt}</td> --%>
											<%-- <fmt:formatNumber var="bmTotalArrears" value="${tbUnpaidBillMas.bmTotalArrears}" pattern="#"></fmt:formatNumber>
											<td align="center">${bmTotalArrears}</td> --%>
											<%-- <fmt:formatNumber var="balanceAdditionalChargeAmount" value="${tbUnpaidBillMas.balanceAdditionalChargeAmount}" pattern="#"></fmt:formatNumber>
											<td align="center">${balanceAdditionalChargeAmount}</td> --%>
											<!-- for meter Rent-->
											<%-- <fmt:formatNumber var="bmToatlInt" value="${tbUnpaidBillMas.bmToatlInt}" pattern="#"></fmt:formatNumber>
											<td align="center">${bmToatlInt}</td> --%>
										</tr>
									</c:forEach>
								</c:if>
							</tbody>
						</table>
					</div>
				</section>
			</form:form>
			</div>
		</div>
		<!-- End of info box -->
	</div>
</div>


