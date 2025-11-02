<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>

<style>
.popUp {
	width: 350px;
	position: absolute;
	z-index: 111;
	display: block;
	top: 275px;
	left: 400px;
	border: 5px solid #ddd;
	border-radius: 5px;
	display: none;
}

.popUp table th {
	padding: 3px !important;
	font-size: 12px;
	background: none !important;
}

.popUp table td {
	padding: 3px !important;
	font-size: 12px;
}
</style>

<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/mainet/script-library.js"></script>
<script src="js/account/transaction/RTGSPaymentEntry.js"
	type="text/javascript"></script>


<div class="widget">
	
	<%--  <div class="widget-header">
		<h2>
			<strong><spring:message code="payment.entry.title"
					text="Payment Entry" /></strong>
		</h2>
	</div>  --%>
	
	<div class="widget-content padding" id="paymentEntryDiv">
		<form:form method="POST" action="RTGSPaymentEntry.html"
			cssClass="form-horizontal" name="RTGSPaymentEntry" id="RTGSPaymentEntry"
			modelAttribute="RTGSPaymentEntryDto">
			
			<form:hidden path="paymentTypeCode" id="paymentTypeCode"/>
			<form:hidden path="paymentId" id="paymentId"/>
			
			<div class="form-group">
				<label for="paymentNo" class="col-sm-2 control-label"><spring:message
						code="" text="Payment No" /></label>
				<div class="col-sm-4">
					<form:input type="text" path="paymentNo" class="form-control"
						name="paymentNo" enable-roles="true" role="1" id="paymentNo"
						readonly="true" />
				</div>
				<label for="paymentEntryDate" class="col-sm-2 control-label"><spring:message
						code="" text="Payment Date" /></label>
				<div class="col-sm-4">
					<form:input path="paymentEntryDate"
						cssClass="form-control" name="paymentEntryDate"
						id="paymentEntryDate" disabled="true" />

				</div>
			</div>

			<div class="form-group">
				<label for="billTypeId" class="col-sm-2 control-label "><spring:message
						code="" text="Bill Type" /> </label>
				<div class="col-sm-4">
					<form:input path="billTypeDesc" class="form-control"
						name="billTypeDesc" id="billTypeDesc" disabled="true" />
				</div>
				<%-- <label for="vendorId" class="col-sm-2 control-label"><spring:message
						code="" text="Vendor Name" /></label>
				<div class="col-sm-4">
					<form:input path="vendorDesc" value="" class="form-control"
						name="vendorDesc" id="vendorDesc" disabled="true" />
				</div> --%>
			</div>
			
			<%-- <div class="form-group">
				<label for="paymentTypeDesc" class="col-sm-2 control-label "><spring:message
						code="" text="Payment Type" /> </label>
				<div class="col-sm-4">
					<form:input path="paymentTypeDesc" class="form-control"
						name="paymentTypeDesc" id="paymentTypeDesc" disabled="true"/>
				</div>
				<label for="vendorId" class="col-sm-2 control-label"><spring:message
						code="" text="Vendor Name" /></label>
				<div class="col-sm-4">
					<form:input path="vendorDesc" value="" class="form-control"
						name="vendorDesc" id="vendorDesc" disabled="true" />
				</div>
			</div> --%>
			
			<div class="popUp">
				<!-- Budget details will appear here -->
			</div>
			<h4 id="">
				<spring:message code=""
					text="Payment Order Details" />
			</h4>
			<div class="table-responsive" id="billDetailTableDiv"
				style="overflow: visible;">
				<table id="billDetailTable"
					class="table table-bordered table-striped billDetailTableClass">
					<thead>
						<tr>				
							<th scope="col" id="vendorId" width="30%"><spring:message
									text="Vendor Name" /></th>					
							<th scope="col" id="thBillNo" width="15%"><spring:message
									text="Bill Number" /></th>
							<%-- <th scope="col" id="bchId" width="25%"><spring:message
									text="Expenditure Head" /><span class="mand"></span></th>
							<th scope="col" id="thBillAmount" width="12%"><spring:message
									text="Bill Amount" /></th>
							<th scope="col" id="thDedcutions" width="12%"><spring:message
									text="Total Deductions" /></th> --%>
							<th scope="col" id="thNetPayable" width="20%"><spring:message
									text="Net Payable" /></th>
							<th scope="col" id="thPayableAmount" width="20%"><spring:message
									text="Payable Amount" /></th>
							<th scope="col" id="thView" width="6%"><spring:message
									text="View Bill" /></th>
						</tr>
					</thead>
					<tbody>
					
						<c:forEach items="${paymentDetailList}" var="billDetList"
							varStatus="status">
							<c:set value="${status.index}" var="count"></c:set>
							<tr class="billDetailClass">
								<td><form:input id="" path="rtgsPaymentDetailsDto[${count}].vendorDesc" 
										disabled="true" class="form-control" /></td>
								<td><form:hidden path="rtgsPaymentDetailsDto[${count}].id"
										id="billId${count}" /> <form:input id=""
										path="rtgsPaymentDetailsDto[${count}].billNumber" disabled="true"
										class="form-control" /></td>
								<%-- <td><form:hidden path="rtgsPaymentDetairtgsPaymentDetailsDtochId"
										id="bchId${count}" /> <form:input id=""
										path="rtgsPaymentDetailsDto[${count}].accountCode" disabled="true"
										class="form-control" /></td> --%>
								<%-- <td><form:input id="amount${count}"
										aria-labelledby="thBillAmount"
										path="rtgsPaymentDetailsDto[${count}].amount" disabled="true"
										cssClass="form-control text-right" /></td>
								<td><form:input id="deductions${count}"
										aria-labelledby="thDedcutions"
										path="rtgsPaymentDetailsDto[${count}].deductions" disabled="true"
										cssClass="form-control text-right" /></td> --%>
								<td><form:input id="netPayable${count}"
										aria-labelledby="thNetPayable"
										path="rtgsPaymentDetailsDto[${count}].netPayable" disabled="true"
										cssClass="form-control text-right" /></td>
								<td><form:input id="paymentAmount${count}"
										aria-labelledby="thPayableAmount"
										path="rtgsPaymentDetailsDto[${count}].paymentAmountDesc"
										onkeypress="return hasAmount(event, this, 13, 2)"
										disabled="true" cssClass="form-control text-right"
										data-rule-required="true" /></td>
								<td>
									<button type="button" title="View Budget"
										class="btn btn-primary btn-sm viewBill"
										onclick="viewRTGSBillDetails(${count})"
										id="viewBillDet${count}">
										<i class="fa fa-eye" aria-hidden="true"></i>
									</button>
								</td>
							</tr>
						</c:forEach>
					</tbody>
				</table>
			</div>
			
			
			
			
			<!-- <!--  
				<div class="form-group">
				<label for="totalAmount" class="col-sm-2 control-label"><spring:message
						text="Total" /></label>
				<div class="col-sm-4">

					<form:input id="totalAmount" path="sanctionedAmountStr"
						onkeypress="return hasAmount(event, this, 13, 2)" disabled="true"
						cssClass="form-control text-right" />
				</div>
			</div>

			<div class="text-center padding-10">
				<button type="button" class="btn btn-danger"
					onclick="window.location.reload()">
					<spring:message code="account.bankmaster.back" text="Back" />
				</button> --%> -->
			
			<jsp:include page="/jsp/account/transactions/ViewBillRTGSPayment.jsp" />
			</div>
		</form:form>
	</div>
</div>