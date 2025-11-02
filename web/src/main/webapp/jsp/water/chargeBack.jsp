<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>

<script type="text/javascript" src="js/water/chargeBack.js"></script>

<style>
.chBox {
	margin-left: 0px !important;
	margin-top: 10px !important;
}
</style>

<script>
	$(document).ready(function() {
		$('.datepicker').datepicker({
			dateFormat : 'dd/mm/yy',
			changeMonth : true,
			changeYear : true
		});
	});
</script>

<apptags:breadcrumb></apptags:breadcrumb>

<div class="content">

	<div class="widget">
		<div class="widget-header">
			<h2>
				<strong>Charge Back</strong>
			</h2>

		</div>

		<div class="widget-content padding">
			<div class="mand-label clearfix">
				<span><spring:message code="property.Fieldwith" /><i class="text-red-1">* </i> <spring:message code="property.ismandatory" /></span>
			</div>
			<form:form action="ChargeBack.html" class="form-horizontal form" name="ChargeBack" id="ChargeBack">
			<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv" style="display: none;"></div>
				<jsp:include page="/jsp/tiles/validationerror.jsp" />
				 <input type="hidden" id="saveMode" value="${command.saveMode}"> 

				<div class="accordion-toggle ">
					<div class="form-group">

						<%-- <apptags:select labelCode="Ward" isMandatory="true" items="${command.ward}" path="trasactionReversalDTO.locId" selectOptionLabelCode="select" isLookUpItem="true" cssClass="form-control"></apptags:select> --%>

						<label class="col-sm-2 control-label " for=""><spring:message code="" text="Ward" /></label>
						<div class="col-sm-4">
							<form:input path="chargeBackTransactionalDTO.wardOnline" onchange="" readonly="true" value="Online" cssClass="form-control  mandColorClass " autocomplete="off" id="wardName" disabled="" />

						</div>

					

					</div>
					<div class="form-group">
						<label class="col-sm-2 control-label"><spring:message code="" text="Transaction No" /><span class="mand">*</span></label>
						<div class="col-sm-4">
							<form:input path="chargeBackTransactionalDTO.transactionNo" id="transactionNo" class="form-control mandColorClass" />
						</div>

						<label class="col-sm-2 control-label required-control"><spring:message code="" text="Transaction Date" /></label>
						<div class="col-sm-4">
							<div class="input-group">
								<form:input path="chargeBackTransactionalDTO.transactionDate" class="datepicker form-control mandColorClass dateClass" id="transDate" data-rule-required="true" placeholder="DD/MM/YYYY"
									autocomplete="off"
								/>
								<span class="input-group-addon"><i class="fa fa-calendar"></i></span>

							</div>
						</div>

						<%-- 	<apptags:textArea isMandatory="true" labelCode="Reason" path="tbServiceReceiptMasBean.receiptDelRemark" maxlegnth="500" cssClass="preventSpace">
							</apptags:textArea> --%>

					</div>
					<div class="form-group">
						<apptags:textArea isMandatory="true" labelCode="Reason" path="chargeBackTransactionalDTO.reasonOfCancellation" maxlegnth="500" cssClass="preventSpace">
						</apptags:textArea>
						<%-- <form:hidden path="tbServiceReceiptMasBean.receiptDelRemark" id="receiptDelRemark" /> --%>
						<label class="col-sm-2 control-label required-control"><spring:message code="" text="Charge Back Date" /></label>
						<div class="col-sm-4">
							<div class="input-group">
								<form:input path="chargeBackTransactionalDTO.chargeBackDate" class="datepicker form-control mandColorClass dateClass" id="chargeBackDate" data-rule-required="true" placeholder="DD/MM/YYYY"
									autocomplete="off"
								/>
								<span class="input-group-addon"><i class="fa fa-calendar"></i></span>

							</div>
						</div>
					</div>
					
			<div class="form-group">
	<%-- 	<c:if test="${command.trasactionReversalDTO.locId  eq 1}"> --%>
		
			<%--  <label class="col-sm-2 control-label required-control"><spring:message code="" text="Charge Back" /></label>
						<div class="col-sm-1">
							<form:checkbox path="" cssClass="chBox" id="isChargeBack" value="true" name="isChargeBack" />
							
						</div> --%>
			<%-- </c:if>	 --%>
   </div>
    
    
  
						

					<div class="form-group searchBtn">
						<div class="text-center padding-bottom-10">
							<button type="button" class="btn btn-blue-2" id="serchBtn" onclick="CommonReversalEntrySerach()">
								<i class="fa fa-search"></i>
								<spring:message code="property.changeInAss.Search" />
							</button>
							<button type="button" class="btn btn-warning " id="resetBtn" onclick="CommonReversalEntryReset(this)">Reset</button>
							<button type="button" class="btn btn-danger" id="btn3" onclick="window.location.href='AdminHome.html'">Cancel</button>
						</div>

						<input type="hidden" id="reverseId" name="reverseFlag" value="">

					</div>
					 <div class="div_receiptDetails">
						<div class="text-left padding-top-20">
							<label class="col-sm-1 control-label"><spring:message code="" text="CCN/IDN No." /></label>
							<div class="col-sm-2">
								<form:input path="" id="ccn" class="form-control mandColorClass" readonly="true" value="${command.ccnNo}" />
							</div>
							
							<label class="col-sm-1 control-label"><spring:message code="" text="Bank Name" /></label>
							<div class="col-sm-2">
								<form:input path="chargeBackTransactionalDTO.pgSource" id="bankName" class="form-control mandColorClass" readonly="true" />
							</div>
							
							
							
							<label class="col-sm-1 control-label"><spring:message code="" text="Receipt Amount" /></label>
							<div class="col-sm-2">
								<form:input path="" id="rcptAmnt" class="form-control mandColorClass" readonly="true" value="${command.receiptAmt}" />
							</div>
							
							<label class="col-sm-1 control-label"><spring:message code="" text="Rebate Amount" /></label>
							<div class="col-sm-2">
								<form:input path="" id="rcptRebate" class="form-control mandColorClass dateClass" readonly="true" value="${command.receiptRebateAmt}"  />
							</div>
							
							
							
						</div>
						<div class="table-responsive clear padding-top-20" id="PropDetails">
							<table id="datatables" class="table table-striped table-bordered">
								<thead>
								<thead>
									<tr>
										<th colspan="${5}" class="text-center" rowspan="1"><spring:message code="" text="Receipt Details" /></th>
									</tr>
									<tr>
										<th width="2%">Sr.No</th>
										<th width="15%"><spring:message code="" text="Receipt No" /></th>
										<th width="15%"><spring:message code="" text="Receipt Date" /></th>
										<th width="15%"><spring:message code="" text="Receipt Amount" /></th>
										<th width="10%"><spring:message code="" text="Rebate Amount" /></th> 
									</tr>
								</thead>


								<tbody>
									<c:forEach var="receiptDetail" items="${command.receiptMasList}" varStatus="receiptMasStatus">
									   
									 

										<tr>
										
										

											<td align="center"><label class="margin-left-20">${receiptMasStatus.count}</label></td>
											<td class="text-center">${receiptDetail.rmRcptno}</td>
											<td class="text-center"><fmt:formatDate pattern="dd/MM/yyyy" value="${receiptDetail.rmDate}" /></td>
											<fmt:formatNumber var="rmAmount" value="${receiptDetail.rmAmount}" pattern="#"></fmt:formatNumber>
											<td class="text-center">${rmAmount}</td>
											 <%--  <c:forEach var="receiptModeList" items="${command.receiptMasList[receiptMasStatus.index].multiReceiptModeDetail}" varStatus="status"> --%>
											  <%-- <c:if test=""></c:if> --%>
											 <%--  <td class="text-center"> var="rebate" value="${receiptModeList.rdAmount}"</td> --%>
										 <fmt:formatNumber var="rebate" type = "number"  minFractionDigits="0"  value="${receiptDetail.rebate}" ></fmt:formatNumber> 
											<td class="text-center">${rebate}</td>
											
											<%-- </c:forEach> --%>
										</tr>
									</c:forEach>
								</tbody>
							</table>

						</div>

						<%-- <div class="table-responsive clear padding-top-20" id="instruDetails">
							<table id="datatables" class="table table-striped table-bordered">
								<thead>
								<thead>
									<tr>
										<th colspan="${6}" class="text-center" rowspan="1"><spring:message code="" text="Instrument Details" /></th>
									</tr>
									<tr>

										<th width="2%">Sr.No</th>
										<th width="15%"><spring:message code="" text="Payment Mode" /></th>
										<th width="15%"><spring:message code="" text="Cheque Number" /></th>
										<th width="15%"><spring:message code="" text="MICR Code" /></th>
										<th width="10%"><spring:message code="" text="Cheque Date" /></th>
										<th width="10%"><spring:message code="" text="Amount" /></th>
									</tr>
								</thead>
								<tbody>
									<c:forEach var="receiptModeList" items="${command.tbServiceReceiptMasBean.multiReceiptModeDetail}" varStatus="status">

									<tr>

										<td align="center"><label class="margin-left-20">${status.count}</label></td>
										
										<td class="text-center">${receiptModeList.rdDrawnon }</td>
										<td class="text-center">${receiptModeList.rdChequeddno}</td>
										<td class="text-center">${receiptModeList.insMrcrCode}</td>
										<td class="text-center"><fmt:formatDate pattern="dd/MM/yyyy" value="${receiptModeList.rdChequedddate}" /></td>
										<fmt:formatNumber var="rdAmount" value="${receiptModeList.rdAmount}" pattern="#"></fmt:formatNumber>
										<td class="text-center">${rdAmount}</td>

									</tr>
									</c:forEach>
								</tbody>
							</table>
						</div> --%>

						<div class="form-group" id="reasonForDeletion">
							<%-- <div class="form-group" id="">
							<apptags:textArea isMandatory="true" labelCode="Reason" path="" maxlegnth="500" cssClass="preventSpace">
							</apptags:textArea>
						</div> --%>
							<div class="form-group" id="">
								<div class="text-center padding-top-20">
									<button type="button" class="btn btn-warning " id="deleteBtn" onclick="reversal(this)">
										<i class="fa fa-trash"></i>
										<spring:message code="" text="Charge Back" />
									</button>
									<button type="button" class="btn btn-danger" id="btn3" onclick="window.location.href='AdminHome.html'">Cancel</button>
								</div>
							</div>
						</div>
					</div> 
				</div>
			</form:form>
		</div>
	</div>
</div>
