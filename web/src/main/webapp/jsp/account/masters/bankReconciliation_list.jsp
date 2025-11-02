<?xml version="1.0" encoding="UTF-8" standalone="no"?>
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
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<script src="js/account/bankReconciliation.js"></script>

<script>
$(function() {
$(".datepicker").datepicker({
    dateFormat: 'dd/mm/yy',
	changeMonth: true,
	changeYear: true,
	maxDate: '0'
});
});

</script>

<script>
$( document ).ready(function() {
	
	 $("#viewBankReconciliationDetails").hide();
	 
	 $(".datepicker").keyup(function(e){
		    if (e.keyCode != 8){    
		        if ($(this).val().length == 2){
		            $(this).val($(this).val() + "/");
		        }else if ($(this).val().length == 5){
		            $(this).val($(this).val() + "/");
		        }
		     }
		    });
	 
});
</script>

<apptags:breadcrumb></apptags:breadcrumb>

<div class="content">

	<!-- Start info box -->
	<div class="widget">
		<div class="widget-header">
			<h2>
				<spring:message code="" text="Bank Reconciliation"></spring:message>
			</h2>
		</div>
		<div class="widget-content padding">

			<form:form action="" modelAttribute="tbBankReconciliation"
				class="form-horizontal" id="tbChequeDishonour">
				<div class="error-div alert alert-danger alert-dismissible"
					id="errorDivId" style="display: none;">
					<button type="button" class="close" onclick="closeErrBox()"
						aria-label="Close">
						<span aria-hidden="true">&times;</span>
					</button>
					<span id="errorId"></span>
				</div>

				<form:hidden path="bankReconIds" id="bankReconIds" />
				<form:hidden path="clearanceDateIds" id="clearanceDateIds" />
				<form:hidden path="bankReconMap" id="bankReconMap" />
				<form:hidden path="successfulFlag" id="successfulFlag"/>
				
				<div class="form-group margin-top-10">
					<label class="control-label col-sm-2"> <spring:message
							code="" text="Transaction Type"></spring:message><span
						class="mand">*</span></label>
					<div class="col-sm-4">

						<label for="receiptsId" class="radio-inline"><form:radiobutton
								name="serchType" path="serchType" value="R" id="receiptsId" onclick="changeCategoryType()"/>
							<spring:message code="bank.reconciliation.receipts"
								text="Receipts" /> </label> <label for="paymentsId"
							class="radio-inline"><form:radiobutton name="serchType"
								path="serchType" value="P" id="paymentsId" onclick="changeCategoryType()"/> <spring:message
								code="advance.management.master.payments" text="Payments" /> </label>

					</div>
					
					<label class="col-sm-2 control-label required-control"><spring:message
							code="" text="Category" /></label>
					<div class="col-sm-4" id="receiptWiseCategoryList">
						<form:select id="categoryId" path="categoryId"
							class="form-control chosen-select-no-results mandColorClass">
							<form:option value="">
								<spring:message code="" text="Select" />
							</form:option>
							<c:forEach items="${clearLookUpList}" varStatus="status"
								var="levelChild">
								<form:option value="${levelChild.lookUpCode}"
									code="${levelChild.lookUpId}">${levelChild.descLangFirst}</form:option>
							</c:forEach>
						</form:select>
					</div>
					
					<div class="col-sm-4" id="paymentWiseCategoryList">
						<form:select id="paymentCategoryId" path="paymentCategoryId"
							class="form-control chosen-select-no-results mandColorClass">
							<form:option value="">
								<spring:message code="" text="Select" />
							</form:option>
							<c:forEach items="${paymentClearLookUpList}" varStatus="status"
								var="levelChild">
								<form:option value="${levelChild.lookUpCode}"
									code="${levelChild.lookUpId}">${levelChild.descLangFirst}</form:option>
							</c:forEach>
						</form:select>
					</div>
					
				</div>

				<div class="form-group">

					<label class="col-sm-2 control-label required-control"><spring:message
							code="" text="Bank Account" /></label>
					<div class="col-sm-4">
						<form:select id="bankAccount" path="bankAccount"
							class="form-control chosen-select-no-results mandColorClass">
							<form:option value="">
								<spring:message code="" text="Select" />
							</form:option>
							<c:forEach items="${bankList}" varStatus="status"
								var="bankAccountMap">
								<form:option value="${bankAccountMap.key}"
									code="${bankAccountMap.key}">${bankAccountMap.value}</form:option>
							</c:forEach>
						</form:select>
					</div>

					<label class="col-sm-2 control-label required-control"><spring:message
							code="" text="Transaction Mode" /></label>
					<div class="col-sm-4">
						<form:select id="transactionMode" path="transactionMode"
							class="form-control chosen-select-no-results mandColorClass">
							<form:option value="">
								<spring:message code="" text="Select" />
							</form:option>
							<c:forEach items="${paymentMode}" varStatus="status"
								var="levelChild">
								<form:option value="${levelChild.lookUpCode}"
									code="${levelChild.lookUpId}">${levelChild.descLangFirst}</form:option>
							</c:forEach>
						</form:select>
					</div>

				</div>

				<div class="form-group">

					<label for="toDate" class="col-sm-2 control-label"><spring:message
							code="" text="From Date" /></label>
					<div class="col-sm-4">
						<div class="input-group">
							<form:input path="formDate" cssClass="datepicker form-control"
								name="formDate" id="formDate" maxlength="10" />
							<label class="input-group-addon" for="formdate"><i
								class="fa fa-calendar"></i> <input type="hidden"
								id="trasaction-date-icon30"> </label>
						</div>
					</div>

					<label for="toDate" class="col-sm-2 control-label"><spring:message
							code="" text="To Date" /></label>
					<div class="col-sm-4">
						<div class="input-group">
							<form:input path="toDate" cssClass="datepicker form-control"
								name="toDate" id="toDate" maxlength="10" />
							<label class="input-group-addon" for="toDate"><i
								class="fa fa-calendar"></i> <input type="hidden"
								id="trasaction-date-icon30"> </label>
						</div>
					</div>

				</div>

				<div class="text-center padding-bottom-10">
					<button type="button" class="btn btn-success searchData"
						onclick="searchBankReconciliationData(this)">
						<i class="fa fa-search"></i>
						<spring:message code="account.bankmaster.search" text="Search" />
					</button>
					<spring:url var="cancelButtonURL" value="BankReconciliation.html" />
					<a role="button" class="btn btn-warning" href="${cancelButtonURL}"><spring:message
							code="account.bankmaster.reset" text="Reset" /></a>
				</div>

				<!-- <table id="grid"></table>
				<div id="pagered"></div> -->

				<div class="panel-group accordion-toggle" id="ledgerDetailIds">
				<div class="panel panel-default">
					<div class="panel-heading">
						<h4 type="h4" class="panel-title table" id="">
							<a data-toggle="collapse" class="collapsed"
								data-parent="#accordion_single_collapse" href="#a2">Bank Reconciliation Details</a>
						</h4>
					</div>
					<%-- <div id="a2" class="panel-collapse collapse in">
						<div class="panel-body">
							<div id="table-responsive">
								<table id="main-table"
									class="table text-left table-bordered table-striped">
									<tbody>
										<tr>
											<th>Transaction Date </th>
											<th>Transaction No. </th>
											<th>Instrument No.</th>
											<th>Amount </th>
											<th>Account Clearence Date</th>
										</tr>
										<c:forEach items="${tbBankReconciliation.bankReconciliationDTO}"
											var="funMasterLevel" varStatus="status">
											<c:set value="${status.index}" var="count"></c:set>
											<tr class="chequeTr">
												<form:hidden path="bankReconciliationDTO[${count}].bankReconciliationId"
													id="bankReconciliationId${count}" />									

												<td><form:input
														path="bankReconciliationDTO[${count}].transactionDate"
														id="transactionDate${count}" class=" form-control "
														readonly="true" name="text-01" /></td>

												<td><form:input
														path="bankReconciliationDTO[${count}].transactionNo"
														id="transactionNo${count}" class=" form-control "
														disabled="true" name="text-01" /></td>

												<td><form:input
														path="bankReconciliationDTO[${count}].chequedddate"
														id="chequedddate${count}" class=" form-control "
														disabled="true" name="text-01"
														cssClass="form-control text-center" /></td>

												<td class="text-right"><form:input type="text"
														cssClass="form-control text-right" name="text-01"
														path="bankReconciliationDTO[${count}].amount"
														id="amount${count}" readonly="true" /></td>
														
												<td><form:input
														path="bankReconciliationDTO[${count}].date"
														id="date${count}" class=" form-control "
														name="text-01"
														cssClass="form-control text-center" /></td>
											</tr>
										</c:forEach>
									</tbody>
								</table>
							</div>

						</div>
					</div> --%>
				</div>
			</div>
			
				<!-- <table class="table table-bordered table-condensed">
				<thead>
				<tr>
				<th>Transaction Date </th>
				<th>Transaction No. </th>
				<th> Instrument No.</th>
				<th>Amount </th>
				<th> Account Clearence Date</th>
				</tr>
				</thead>
				<tbody>
				<tr>
				<td>&nbsp;</td>
				<td>&nbsp;</td>
				<td>&nbsp;</td>
				<td>&nbsp;</td>
				<td>&nbsp;</td>
				
				</tr>
				</tbody>
				</table> -->
				
				<%-- <div id="viewBankReconciliationDetails">


					<div class="text-center padding-top-10">
						<input type="button" id="saveBtn" class="btn btn-success"
							onclick="saveLeveledData(this)" value="Save">
						<spring:url var="cancelButtonURL" value="BankReconciliation.html" />
						<a role="button" class="btn btn-danger" href="${cancelButtonURL}"><spring:message
								code="account.bankmaster.back" text="Back" /></a>
					</div>


				</div> --%>

			</form:form>
		</div>
	</div>
</div>

