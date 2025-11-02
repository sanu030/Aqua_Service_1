<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>


<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>

<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>

<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>



<script type="text/javascript" src="js/mainet/validation.js"></script>
<link href="assets/libs/jquery-datatables/css/dataTables.bootstrap.css"
	rel="stylesheet" type="text/css" />

<script>
 $('#billRecipt').DataTable({
		"oLanguage": { "sSearch": "" } ,
		"aLengthMenu": [ [5, 10, 15, -1], [5, 10, 15, "All"] ],
	    "iDisplayLength" : 5, 
	    "bInfo" : true,
	    "lengthChange": true,
	    "bPaginate": true,
	    "bFilter": true
}); 
 
 </script>
<style>
.blink_me {
	animation: blinker 2s linear infinite;
}

@
keyframes blinker { 50% {
	opacity: 0;
}
}
</style>
<!-- Start Content here -->

<c:if
	test="${(command.billMasterList ne null) and (not empty command.billMasterList)}">

	<form:form action="WaterBillPayment.html" method="post"
		class="form-horizontal" name="WaterBillPaymentList"
		id="WaterBillPaymentList">
		<input type="hidden" id="dishonoureFlag"
			value="${command.dishonoureFlag}">
		<div class="table-responsive" id="billDetailId">
			<c:set var="d" value="0" scope="page" />
			<table class="table table-bordered table-striped" id="billRecipt">


				<thead>
					<tr>
						<th><spring:message code="water.serialNo" text="Sr.No"/></th>
						<th><spring:message code="helpdesk.meter.detail.ccn.number" text="CCN Number"/></th>
						<th><spring:message code="water.meterReadingViewDetails.Name" text="Name"/></th>
						<th><spring:message code="helpdesk.billdetails.billnumber" text="Bill Number"/></th>
						<th><spring:message code="helpdesk.billdetails.billdate" text="Bill Date"/></th>
						<th><spring:message code="helpdesk.billdetails.dishonorflag" text="Dishonored Flag"/></th>
						<th><spring:message code="water.refundAdjustment.table.amount" text="Amount"/></th>
						<c:if test="${command.bmEntryFlag ne 'Y'}">
							<c:choose>
								<c:when test="${command.fifo eq 'Y'}">
									<th>Ccn Type</th>
								</c:when>
								<c:otherwise>
									<th>Select</th>
									<th>Exclude interest?</th>
								</c:otherwise>
							</c:choose>
						</c:if>
					</tr>
				</thead>
				<tbody>
					<c:forEach items="${command.billMasterList}" var="data"
						varStatus="status">
						<tr class="billDetail">
							<td>${status.index+1}</td>
							<td><form:input
									path="billMasterList[${status.index}].CcnNum" name=""
									cssClass="${command.billMasterList[status.index].bmbillPrint eq 'Y' ? 'text-bold' :''} form-control"
									value="" readonly="true" data-rule-required="true" /></td>
							<td><form:input
									path="billMasterList[${status.index}].csName" name=""
									class="${command.billMasterList[status.index].bmbillPrint eq 'Y' ? 'text-bold' :''} form-control"
									value="" readonly="true" data-rule-required="true" /></td>
							<td><form:input path="billMasterList[${status.index}].bmNo"
									name="" id="bmNo${status.index}"
									class="${command.billMasterList[status.index].bmbillPrint eq 'Y' ? 'text-bold' :''} form-control"
									value="" readonly="true" data-rule-required="true" /></td>
							<td><form:input
									path="billMasterList[${status.index}].bmBilldt" name=""
									class="${command.billMasterList[status.index].bmbillPrint eq 'Y' ? 'text-bold' :''} form-control"
									value="" readonly="true" data-rule-required="true" /></td>
							<td><form:input
									path="billMasterList[${status.index}].bmbillPrint" name=""
									class="${command.billMasterList[status.index].bmbillPrint eq 'Y' ? 'text-bold' :''} form-control"
									value="" readonly="true" data-rule-required="true" /></td>
							<td><form:input
									path="billMasterList[${status.index}].bmTotalOutstandingView"
									id="totalOutstandingAmount${data.bmIdno}" name=""
									class="${command.billMasterList[status.index].bmbillPrint eq 'Y' ? 'text-bold' :''} form-control totalOutstandingAmount"
									value="" readonly="true" data-rule-required="true" /></td>
							<c:if test="${command.bmEntryFlag ne 'Y'}">
								<c:choose>
									<c:when test="${command.fifo eq 'Y'}">
										<td><form:input path="" name="" class="form-control"
												id="billId" value="PRIVATE" readonly="true"
												data-rule-required="true" /></td>
										<form:hidden id="billCheck${data.bmIdno}" value="N"
											path="billMasterList[${status.index}].excludeInterestPay" />
									</c:when>

									<c:otherwise>
										<td class="text-center">&nbsp;&nbsp;&nbsp;&nbsp;
											&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<form:checkbox
												id="billCheck${data.bmIdno}" name=""
												onClick="payAmountFunction('${data.bmIdno}')" value="Y"
												class="billCheck selectedBillPay${status.index} pull-left"
												path="billMasterList[${status.index}].bmEntryFlag" />
										</td>
										<td>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
											&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<form:checkbox
												id="interestCheck${data.bmIdno}" name=""
												onClick="payAmountFunction(${data.bmIdno}+'Index_'+${status.index})"
												value="Y"
												class="exclInt interestExcludePay${status.index} pull-left"
												path="billMasterList[${status.index}].excludeInterestPay" />
										</td>
										<form:hidden path="" id="interestAmount${status.index}"
											value="${command.billMasterList[status.index].bmTotalBalAmount}"
											class="intAmt" />
									</c:otherwise>
								</c:choose>
							</c:if>
						</tr>
					</c:forEach>
				</tbody>

			</table>


			<c:if
				test="${command.isAbhayYojnaActive() eq true  && command.abhayYojnaExemtedAmount gt 0}">

				<%-- <p class="text-extra-large text-center text-red">
					Take benefit of <span class="text-blue-2 blink_me">ABHAY
						YOJNA 2020</span>.<br>Pay only Rs ${command.abhayYojnaPaidAmount}
					and Get Rs ${command.abhayYojnaExemtedAmount} of Additional Charges
					/ Adhibhar Waived Off.
				</p> --%>
				<p class="text-extra-large text-center text-red">
					<spring:message code="water.bill.pay.benefit" text="Take benefit of"/><span class="text-blue-2 blink_me"><spring:message code="water.bill.pay.abhay.title2020" text="ABHAY YOJNA 2020"/></span>.<br><spring:message code="water.bill.pay.payOnly" text="Pay Only Rs"/> <fmt:formatNumber value="${command.abhayYojnaPaidAmount}" pattern="#"></fmt:formatNumber>
					<spring:message code="water.bill.pay.get" text="and Get Rs"/><fmt:formatNumber value="${command.abhayYojnaExemtedAmount}" pattern="#"></fmt:formatNumber><spring:message code="water.bill.pay.waived" text="of Additional Charges / Adhibhar Waived Off."/>
				</p>
			</c:if>
			<table class="table table-bordered table-striped">
				<tr>
				</tr>
				<tr>
				</tr>
				<c:if
					test="${command.isAbhayYojnaActive() eq true  && command.abhayYojnaExemtedAmount gt 0}">
					<tr>
						<th colspan="11" class="text-center padding-top-10"><spring:message code="water.bill.pay.totalBill" text="Total Bill Amount"/></th>
						<td><fmt:formatNumber value="${command.getAbhayYojnaPaidAmount()}" pattern="#"></fmt:formatNumber></td>
						<%-- 	<td>${command.getAbhayYojnaPaidAmount()}</td> --%>
					</tr>
					<tr>
						<th colspan="11" class="text-center padding-top-10"><spring:message code="water.bill.pay.interest" text="Total Interest"/></th>
						<%-- <td>${command.getAbhayYojnaExemtedAmount()}</td> --%>
						
						<td><fmt:formatNumber 
								value="${command.getAbhayYojnaExemtedAmount()}" pattern="#"></fmt:formatNumber></td>
					</tr>
				</c:if>
				<tr>
					<th colspan="11" class="text-center padding-top-10"><spring:message code="water.bill.pay.total" text="Total"/></th>
					<td><form:input name="" class="form-control" type="text"
							value="" readonly="true" id="totalOutstanding"
							path="totalPaidAmount" /></td>
				</tr>
				<tr>
					<th colspan="11" class="text-center padding-top-10"><spring:message code="water.bill.pay.PayAmount" text="Payment Amount"/></th>
					<td><form:input name="" class="form-control hasNumber"
							maxlength="10" type="text" value="" id="payAmount"
							path="payAmount" /></td>

				</tr>
			</table>
			<div class="panel-group accordion-toggle"
				id="accordion_single_collapse">
				<c:choose>
					<c:when test="${command.dishonoureFlag eq 'Y' }">

						<jsp:include page="/jsp/cfc/Challan/offlinePayForMultiMode.jsp"><jsp:param
								name="SBill" value="Q" /></jsp:include>
					</c:when>
					<c:otherwise>
						<jsp:include page="/jsp/cfc/Challan/offlinePayForMultiMode.jsp" />
					</c:otherwise>
				</c:choose>
			</div>
			<div class="text-center padding-top-10">
				<button type="button" class="btn btn-success"
					onclick="saveData(this)"><spring:message code="water.btn.submit" text="Submit"/></button>
				<button type="button" class="btn btn-danger"
					onclick="window.location.href='BillPayment.html'"><spring:message code="water.btn.back" text="Back"/></button>
			</div>
		</div>
	</form:form>
</c:if>

