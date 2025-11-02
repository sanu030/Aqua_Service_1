<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<script type="text/javascript" src="js/mainet/file-upload.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript"
	src="js/water/priorTo2001BillEditDetail.js"></script>
<link href="assets/libs/jquery-datatables/css/dataTables.bootstrap.css"
	rel="stylesheet" type="text/css" />
<script src="assets/libs/jquery-datatables/js/jquery.dataTables.min.js"></script>
<script src="assets/libs/jquery-datatables/js/dataTables.bootstrap.js"></script>
<!-- Start Content here -->
<form:form id="PriorTo2001BillDetailEditViewPage"
	name="PriorTo2001BillDetailEditViewPage" class="form-horizontal form"
	action="PriorTo2001BillDetailEdit.html" method="post">
	<!--  -->
	<form:hidden path="previousBillListSize" id="previousBillListSize" />
	<div class="panel-body">
		<c:set var="d" value="0" scope="page" />
		<div class="table-responsive clear">
			<table id="billTable" class="table table-bordered ">
				<tr>
					<th width="14%" class="text-center"><spring:message
							code="water.prior2001.outstandingBillType"
							text="OutStanding Bill Type" /></th>
					<th width="8%" class="text-center"><spring:message
							code="water.prior2001.periodYear" text="Period Year" /></th>
					<th class="text-center"><spring:message
							code="water.prior2001.periodMonth" text="Period Month" /></th>
					<th class="text-center"><spring:message
							code="water.prior2001.waterCharges" text="Water Charges(Rs.)" /></th>
					<th class="text-center"><spring:message
							code="water.prior2001.sewerageCharges"
							text="Sewerage Charges(Rs.)" /></th>
					<th class="text-center"><spring:message
							code="water.prior2001.meterRent" text="Meter Rent(Rs.)" /></th>
					<th class="text-center"><spring:message
							code="water.prior2001.additionalCharges"
							text="Additional Charges" /></th>
					<th class="text-center"><spring:message
							code="water.prior2001.osAmount" text="O/S Amount" /></th>
					<th class="text-center"><spring:message
							code="water.prior2001.demandRegisterPage"
							text="Demand Register/Page" /></th>

				</tr>
				<!-- Decimal Point Remove in -12784-Manish Chaurasiya -->
				<c:forEach var="dataList" items="${command.billListView}"
					varStatus="status">
					<tr class="billDetails">
						<td><c:set var="baseLookupCode" value="OBT" /> <form:select
								path="billListView[${status.index}].billType"
								class="form-control" id="billType${status.index}"
								disabled="true">
								<form:option value="0">Select</form:option>
								<c:forEach items="${command.getLevelData(baseLookupCode)}"
									var="lookUp">
									<form:option value="${lookUp.lookUpId}">${lookUp.lookUpDesc}</form:option>
								</c:forEach>
							</form:select></td>
						<td><form:input name="" id="billYear${status.index}"
								maxlength="4" class="form-control hasNumber" type="text"
								value="" path="billListView[${status.index}].billYear"
								disabled="true" /></td>
						<td><c:set var="baseLookupCode" value="MON" /> <form:select
								path="billListView[${status.index}].billMonth"
								class="form-control" id="billMonth${status.index}"
								disabled="true">
								<form:option value="0">Select</form:option>
								<c:forEach items="${command.getLevelData(baseLookupCode)}"
									var="lookUp">
									<form:option value="${lookUp.lookUpId}">${lookUp.lookUpCode}</form:option>
								</c:forEach>
							</form:select></td>
						<td><fmt:formatNumber type="number"
								value="${dataList.waterCharges}" groupingUsed="false"
								maxFractionDigits="0" minFractionDigits="0" var="waterCharges" />
							<form:input name="" id="waterCharges_${status.index}"
								class="watertotalAmount1 form-control hasNumber" type="text"
								value="${waterCharges}"
								onchange="totalWaterBill1(${status.index})"
								path="billListView[${status.index}].waterCharges"
								disabled="true" /></td>


						<td><fmt:formatNumber type="number"
								value="${dataList.sewerageCharges}" groupingUsed="false"
								maxFractionDigits="0" minFractionDigits="0"
								var="sewerageCharges" /> <form:input name=""
								id="sewerageCharges_${status.index}"
								class="sewragetotalAmount1 form-control hasNumber" type="text"
								value="${sewerageCharges}"
								onchange="totalSewerage1(${status.index})"
								path="billListView[${status.index}].sewerageCharges"
								disabled="true" /></td>


						<td><fmt:formatNumber type="number"
								value="${dataList.meterRent}" groupingUsed="false"
								maxFractionDigits="0" minFractionDigits="0" var="meterRent" />
							<form:input name="" id="meterRent_${status.index}"
								class="totMetAmount1 form-control hasNumber" type="text"
								value="${meterRent}" onchange="totalMeter1(${status.index})"
								path="billListView[${status.index}].meterRent" disabled="true" /></td>


						<td><fmt:formatNumber type="number"
								value="${dataList.additionalCharge}" groupingUsed="false"
								maxFractionDigits="0" minFractionDigits="0"
								var="additionalCharge" /> <form:input name=""
								id="additionalCharge_${status.index}"
								class="totAddAmount1 form-control hasNumber" type="text"
								value="${additionalCharge}"
								onchange="totalAdtionalchrgs1(${status.index})"
								path="billListView[${status.index}].additionalCharge"
								disabled="true" /></td>


						<td><form:input name="" id="totalAmount_${status.index}"
								class="totForOsAmount1 form-control hasNumber" type="text"
								value="" onchange="totalAmount1(${status.index})"
								readonly="true" path="billListView[${status.index}].totalAmount"
								disabled="true" /></td>
						<td><form:input name="" id="demandRegister${status.index}"
								class="form-control" type="text" value=""
								path="billListView[${status.index}].demandRegister"
								disabled="true" /></td>
					</tr>
				</c:forEach>
				<c:set var="d" value="${d + 1}" scope="page" />

				<tr>
					<th colspan="3" class="text-center padding-top-10">Total</th>
					<td><form:input name="" class="form-control" type="text"
							value="" readonly="true" id="totalWaterCharge1"
							path="tbWtPriorbillDTO.totalWaterCharge" /></td>
					<td><form:input name="" class="form-control" type="text"
							value="" readonly="true" id="totalSewrageCharge1"
							path="tbWtPriorbillDTO.totalSewrageCharge" /></td>
					<td><form:input name="" class="form-control" type="text"
							value="" readonly="true" id="totalMeterRent1"
							path="tbWtPriorbillDTO.totalMeterRent" /></td>
					<td><form:input name="" class="form-control" type="text"
							value="" readonly="true" id="totalAdditionalCharge1"
							path="tbWtPriorbillDTO.totalAdditionalCharge" /></td>
					<td><form:input name="" class="form-control" type="text"
							value="" readonly="true" id="totalOutstandingAmount1"
							path="tbWtPriorbillDTO.totalOutstandingAmount" /></td>
					<td>&nbsp;</td>
				</tr>
			</table>
		</div>


		
	</div>
</form:form>



