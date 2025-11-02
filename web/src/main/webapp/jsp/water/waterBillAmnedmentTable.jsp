<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<style>
        input[type=checkbox] {
            position: absolute;
            margin-top: 20px;
            margin-left: 20px;
        }
    </style>


	<c:set var="countNo" value="${countNo+1}" scope="request"></c:set>
  	<c:forEach var="node" items="${node}" varStatus="status">
  	
  
  	
  	<c:set var="bill" value="${command.getFamilyBill().get(node.csIdn)}"></c:set>
  	<c:if test="${bill eq null}">
  	<c:set var="countNo" value="${countNo-1}" scope="request"></c:set>
  	</c:if>
  	
  	<c:if test="${bill ne null}">

		<table id="main${bill.cmrCcnId}" class="table text-left table-striped table-bordered margin-bottom-10">
			<tbody>
				<tr>
					<th><spring:message code="water.refundAdjustment.ccn" text="CCN No." /></th>
					<th><spring:message code="water.meterReadingViewDetails.BillNo." text="Bill No." /></th>
					<th><spring:message code="water.meter.status" text="Meter Status" /></th>
					<th><spring:message code="water.gap" text="Gap Code" /></th>
					<th><spring:message code="Water.met.reading" text="Meter Reading" /></th>
					<th><spring:message code="water.consumption" text="Consumption" /></th>
					<th><spring:message code="helpdesk.meterreading.25Extraconsumption" text="25% Extra Consumption" /></th>
					<th><spring:message code="water.bill.consumption" text="Consumption Billed" /></th>
					<th><spring:message code="helpdesk.prior.waterCharges" text="Water Charges" /></th>
					<th><spring:message code="helpdesk.prior.sewCharges" text="Sewerage Charges" /></th>
					<th><spring:message code="helpdesk.prior.meterRent" text="Meter Rent" /></th>
					<th><spring:message code="helpdesk.prior.addCharge" text="Add Charge" /></th>
					<th><spring:message code="water.surcharge" text="surcharge" /></th>
					<th><spring:message code="helpdesk.billdetails.totalamount" text="Total Amount" /></th>
					<c:if test="${command.billApproval ne 'Y'}">
					<th><spring:message code="" text="Selection for amendment" /></th>
					</c:if>
				</tr>

				<tr>
					<form:hidden path="" id="meterId${countNo-1}" value="${bill.cmrCcnId}" />
					<td rowspan="2"><span>${bill.csCcn} (${bill.csCcnStatus})</span></td>
					<td rowspan="2"><span class="billNoDRcr${countNo-1}">${bill.billNo}</span></td>
					<td><form:input id="oldmeterStatus${bill.cmrCcnId}" path="" value="${bill.meterStatus}" class="form-control" readonly="true" /></td>
					<td><form:input id="oldgapCode${bill.cmrCcnId}" path="" value="${bill.cpdGap}" class="form-control" readonly="true" /></td>
					<td><fmt:formatNumber type="number" value="${bill.cmrLstRdg}" groupingUsed="false" maxFractionDigits="0" minFractionDigits="0" var="lstRdg" /> <form:input id="oldaqLastReading${bill.cmrCcnId}" path="" value="${lstRdg}" class="form-control" readonly="true" /></td>
					<td><fmt:formatNumber type="number" value="${bill.calculatedConsumption}" groupingUsed="false" maxFractionDigits="0" minFractionDigits="0" var="bilconsup" /> <form:input id="oldconsumption${bill.cmrCcnId}" path="" value="${bilconsup}" class="form-control" readonly="true" /></td>
					<td rowspan="2"><fmt:formatNumber type="number" value="${bill.extraCsmpAmendment}" groupingUsed="false" maxFractionDigits="0" minFractionDigits="0" var="extra25Csmp" /> <form:input id="" path="" value="${extra25Csmp}" class="form-control" readonly="true" /></td>
					<td><fmt:formatNumber type="number" value="${bill.billCsmpAmendment}" groupingUsed="false" maxFractionDigits="0" minFractionDigits="0" var="bilconsup" /> <form:input id="oldbilledconsumption${bill.cmrCcnId}" path="" value="${bilconsup}" class="form-control" readonly="true" /></td>
					<td><fmt:formatNumber type="number" value="${bill.waterCharges}" groupingUsed="false" maxFractionDigits="0" minFractionDigits="0" var="waterCharges" /> <form:input id="oldwaterCharges${bill.cmrCcnId}" path="" value="${waterCharges}" class="form-control" readonly="true" /></td>
					<td><fmt:formatNumber type="number" value="${bill.sewerageCharge}" groupingUsed="false" maxFractionDigits="0" minFractionDigits="0" var="sewerageCharge" /> <form:input id="oldsewerageCharges${bill.cmrCcnId}" path="" value="${sewerageCharge}" class="form-control" readonly="true" /></td>
					<td><fmt:formatNumber type="number" value="${bill.meterRent}" groupingUsed="false" maxFractionDigits="0" minFractionDigits="0" var="meterRent" /> <form:input id="oldmeterRent${bill.cmrCcnId}" path="" value="${meterRent}" class="form-control" readonly="true" /></td>
					<td><fmt:formatNumber type="number" value="${bill.additionalCharge}" groupingUsed="false" maxFractionDigits="0" minFractionDigits="0" var="additionalCharge" /> <form:input id="oldadditionalCharge${bill.cmrCcnId}" path="" value="${additionalCharge}" class="form-control" readonly="true" /></td>
					<td><fmt:formatNumber type="number" value="${bill.surcharge}" groupingUsed="false" maxFractionDigits="0" minFractionDigits="0" var="surcharge" /> <form:input id="oldsurcharge${bill.cmrCcnId}" path="" value="${surcharge}" class="form-control surchargeClass" readonly="true" /></td>
					<td><fmt:formatNumber type="number" value="${bill.totalAmount}" groupingUsed="false" maxFractionDigits="0" minFractionDigits="0" var="totalAmount" /> <form:input id="totalAmount" path="" value="${totalAmount}" class="form-control" readonly="true" /></td>
					<c:if test="${command.billApproval ne 'Y'}">
					<td rowspan="2"><form:checkbox path="familyaq9Dto[${countNo-1}].selectedFlag" value="Y" cssClass="checkall" id="select${bill.cmrCcnId}" disabled="${command.billApproval eq 'Y'?true:false}" />
					</c:if> 					
					<form:hidden id="billDate" path="" value="${bill.billDate}" />
					<form:hidden path="" id="billingRule${bill.cmrCcnId}" value="${bill.billingRule}"/>
					<form:hidden path="" id="ccnStatus${bill.cmrCcnId}" value="${bill.csCcnStatus}"/>
					<form:hidden path="" id="parentId${bill.cmrCcnId}" value="${bill.csmrInfoDto.parentId}"/>				
				</tr>

				<tr>
					<c:if test="${command.billApproval ne 'Y'}">
						<form:hidden id="" path="familyaq9Dto[${countNo-1}].csIdn" value="${bill.cmrCcnId}" class="form-control" />
						<form:hidden id="" path="familyaq9Dto[${countNo-1}].billId" value="${bill.billId}" class="form-control" />
						<form:hidden id="" path="familyaq9Dto[${countNo-1}].billNo" value="${bill.billNo}" class="form-control" />

						<td><c:set var="baseLookupCode" value="MST" /> <form:select path="familyaq9Dto[${countNo-1}].aqMstatId" class="form-control" id="meterStatus${bill.cmrCcnId}" disabled="${command.billApproval eq 'Y'?true:false}">
								<form:option value="0">Select</form:option>
								<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp1">
									<form:option value="${lookUp1.lookUpId}">${lookUp1.lookUpCode}</form:option>
								</c:forEach>
							</form:select></td>
						<td><c:set var="baseLookupCode1" value="GAP" /> <form:select path="familyaq9Dto[${countNo-1}].aqGapId" class="form-control" id="gapCode${bill.cmrCcnId}" disabled="${command.billApproval eq 'Y'?true:false}">
								<form:option value="0">Select</form:option>
								<c:forEach items="${command.getLevelData(baseLookupCode1)}" var="lookUp1">
									<form:option value="${lookUp1.lookUpCode}">${lookUp1.lookUpCode}</form:option>
								</c:forEach>
							</form:select></td>
						<td><form:input id="aqLastReading${bill.cmrCcnId}" path="familyaq9Dto[${countNo-1}].aqLastReading" class="form-control hasNumber" readonly="${command.billApproval eq 'Y'?true:false}" /></td>
						<td><form:input id="consumption${bill.cmrCcnId}" path="familyaq9Dto[${countNo-1}].aqNewConumption" class="form-control hasNumber consumptionData consumptionCrDr${countNo-1}" onblur="fetchWaterCharges(${bill.cmrCcnId});" readonly="${command.billApproval eq 'Y'?true:false}" /></td>
						<td><form:input id="billedconsumption${bill.cmrCcnId}" path="familyaq9Dto[${countNo-1}].billedConsumption" class="form-control hasNumber  billedconsumption${countNo-1}" readonly="true" /></td>
						<td><form:input id="waterCharges${bill.cmrCcnId}" path="familyaq9Dto[${countNo-1}].waterCharges" class="form-control totalChargesForPay${bill.cmrCcnId}" readonly="true" /></td>
						<td><form:input id="sewerageCharges${bill.cmrCcnId}" path="familyaq9Dto[${countNo-1}].sewerageCharge" class="form-control totalChargesForPay${bill.cmrCcnId}" readonly="true" /></td>
						<td><form:input id="meterRent${bill.cmrCcnId}" path="familyaq9Dto[${countNo-1}].meterRent" class="form-control hasNumber drdcrvalidMR${countNo-1} totalChargesForPay${bill.cmrCcnId}" onchange="setTotalAmountToPAyGenDRCR(${bill.cmrCcnId});" readonly="${command.billApproval eq 'Y'?true:false}" /></td>
						<td><form:input id="additionalCharge${bill.cmrCcnId}" path="familyaq9Dto[${countNo-1}].additionalCharge" class="form-control hasNumber drdcrvalidAC${countNo-1} totalChargesForPay${bill.cmrCcnId}" onchange="setTotalAmountToPAyGenDRCR(${bill.cmrCcnId});" readonly="${command.billApproval eq 'Y'?true:false}" /></td>
						<td><form:input id="surcharge${bill.cmrCcnId}" path="familyaq9Dto[${countNo-1}].surcharge" class="form-control hasNumber drdcrvalidSur${countNo-1} totalChargesForPay${bill.cmrCcnId} surchargeClass" onchange="setTotalAmountToPAyGenDRCR(${bill.cmrCcnId});" readonly="${command.billApproval eq 'Y'?true:false}" /></td>
						<td><form:input id="totalAmountToPAy${bill.cmrCcnId}" path="familyaq9Dto[${countNo-1}].totalAmount" class="form-control" readonly="true" /></td>
					</c:if>
					<c:if test="${command.billApproval eq 'Y'}">
						<c:set var="aq9Bill" value="${command.getFamilyBillCalculated().get(bill.aq9Id)}"></c:set>

						<td><form:input id="" path="" class="form-control hasNumber" value="${aq9Bill.aqMstatDesc}" readonly="${command.billApproval eq 'Y'?true:false}" /></td>
						<td><form:input id="" path="" class="form-control hasNumber" value="${aq9Bill.aqGapId}" readonly="${command.billApproval eq 'Y'?true:false}" /></td>
						<td><form:input value="${aq9Bill.aqLastReading}" path="" class="form-control hasNumber" readonly="${command.billApproval eq 'Y'?true:false}" /></td>
						<td><form:input value="${aq9Bill.aqNewConumption}" path="" class="form-control hasNumber" readonly="${command.billApproval eq 'Y'?true:false}" /></td>
						<td><form:input value="${aq9Bill.billedConsumption}" path="" class="form-control hasNumber" readonly="true" /></td>
						<td><form:input value="${aq9Bill.waterCharges}" path="" class="form-control totalChargesForPay${bill.cmrCcnId}" readonly="true" /></td>
						<td><form:input value="${aq9Bill.sewerageCharge}" path="" class="form-control totalChargesForPay${bill.cmrCcnId}" readonly="true" /></td>
						<td><form:input value="${aq9Bill.meterRent}" path="" class="form-control totalChargesForPay${bill.cmrCcnId}" onchange="setTotalAmountToPAy(${bill.cmrCcnId});" readonly="${command.billApproval eq 'Y'?true:false}" /></td>
						<td><form:input value="${aq9Bill.additionalCharge}" path="" class="form-control totalChargesForPay${bill.cmrCcnId}" onchange="setTotalAmountToPAy(${bill.cmrCcnId});" readonly="${command.billApproval eq 'Y'?true:false}" /></td>
						<td><form:input value="${aq9Bill.surcharge}" path="" class="form-control totalChargesForPay${bill.cmrCcnId} surchargeClass" onchange="setTotalAmountToPAy(${bill.cmrCcnId});" readonly="${command.billApproval eq 'Y'?true:false}" /></td>
						<td><form:input value="${aq9Bill.totalAmount}" path="" class="form-control" readonly="true" /></td>						
						<%-- <td rowspan="2"><form:checkbox value="${aq9Bill.selectedFlag}" path="" cssClass="checkall" id="select${bill.cmrCcnId}" disabled="${command.billApproval eq 'Y'?true:false}" /> --%>
					
					</c:if>

				</tr>




			</tbody>
		</table>
	</c:if>
                	<c:set value="${node.parentList}" var="node" scope="request"/>	
							<jsp:include page="waterBillAmnedmentTable.jsp"></jsp:include>
							
				</c:forEach>    