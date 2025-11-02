<!DOCTYPE html>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>

<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/mainet/script-library.js"></script>
<script src="js/account/transaction/tdsPaymentEntry.js"
	type="text/javascript"></script>
<div class="error-div alert alert-danger alert-dismissible"
	id="errorDivId" style="display: none;">
	<button type="button" class="close" onclick="closeOutErrBox()"
		aria-label="Close">
		<span aria-hidden="true">&times;</span>
	</button>
	<span id="errorId"></span>
</div>
<jsp:include page="/jsp/tiles/validationerror.jsp" />
<form:hidden path="billTypeId" id="billTypeId" />
<form:hidden path="vendorId" id="vendorId" />
<form:hidden path="vendorDesc" id="vendorDesc" />
<form:hidden path="successfulFlag" id="successfulFlag" />
<form:hidden path="" id="bankBalance" />
<h4 id="">
	<spring:message code="account.contra.voucher.payment.detail"
		text="Payment Details" />
</h4>
<div class="form-group">
	<label for="" class="col-sm-2 control-label required-control"><spring:message
			code="" text="Payment Mode" /></label>
	<div class="col-sm-4">
		<form:select type="select" path="paymentMode"
			class="form-control mandColorClass" name="paymentMode"
			id="paymentMode" onclick="toggleInstruments()" onchange="checkPaymetCashBalanceExists()"
			data-rule-required="true">
			<option value=""><spring:message code="account.select"
					text="Select" /></option>
			<c:forEach items="${paymentMode}" varStatus="status" var="levelChild">
				<form:option value="${levelChild.lookUpId}"
					code="${levelChild.lookUpCode}">${levelChild.descLangFirst}</form:option>
			</c:forEach>
		</form:select>
	</div>
	<label class="col-sm-2 control-label required-control"><spring:message
			code="" text="Bank Account" /></label>
	<div class="col-sm-4">
		<form:select id="baAccountidPay" path="bankAcId"
			class="form-control chosen-select-no-results" disabled=""
			onchange="getChequeNos()" data-rule-required="true">
			<form:option value="">
				<spring:message code="account.common.select" />
			</form:option>
			<c:forEach items="${bankAccountMap}" varStatus="status"
				var="bankItem">
				<form:option value="${bankItem.key}">${bankItem.value}</form:option>
			</c:forEach>
		</form:select>
	</div>
</div>
<div class="form-group">

	<div id="instrumentNo">
	<label for="" class="col-sm-2 control-label required-control"><spring:message
			code="" text="Instrument No." /></label>
	<div class="col-sm-4">
		<form:select class="form-control mandColorClass" id="chequebookDetid"
			path="instrumentNo" disabled="">
			<form:option value="">
				<spring:message code="account.common.select" />
			</form:option>
		</form:select>
	</div>
	</div>
	<div id="utrNo">
	<label for="" class="col-sm-2 control-label required-control"><spring:message
			code="" text="UTR No." /></label>
	<div class="col-sm-4">
		<form:input id="utrNumber" path="utrNo" class="form-control hasSpecialCharAndNumber mandColorClass" maxLength="16"/>
	</div>
	</div>
	
	<label for="" class="col-sm-2 control-label required-control"><spring:message
			code="" text="Instrument Date" /></label>
	<div class="col-sm-4">
		<div class="input-group">
			<form:input path="instrumentDate" class="datepicker form-control mandColorClass"
				name="date-instrument" id="instrumentDate" onchange="validateChequeDate()" readonly="true"
				disabled="" />
			<label class="input-group-addon" for="instrumentDate"><i
				class="fa fa-calendar"></i><span class="hide"><spring:message
						code="account.additional.supplemental.auth.icon" text="icon" /></span> <input
				type="hidden" id="instDate"> </label>
		</div>
	</div>
</div>
<div class="form-group">
	<label for="" class="col-sm-2 control-label"><spring:message
			code="" text="Payment Amount" /></label>
	<div class="col-sm-4">
		<fmt:formatNumber type="number"
			value="${paymentEntryDto.totalPaymentAmount}" groupingUsed="false"
			var="famt" pattern="#,##,##,##,##0.00" maxIntegerDigits="15"
			maxFractionDigits="2" />
		<form:input id="totalAmount" path="totalPaymentAmount" value="${famt}"
			onkeypress="return hasAmount(event, this, 13, 2)"
			class="form-control text-right" readonly="true" />
		<form:hidden path="totalPaymentAmount" id="totalAmountHidden" />
	</div>

	<label for="checkerRemarks"
		class="col-sm-2 control-label required-control"><spring:message
			code="accounts.receipt.narration" text="Narration" /></label>
	<div class="col-sm-4">
		<form:textarea id="bmNarration" path="narration" maxLength="2000" disabled=""
			class="form-control" data-rule-required="true" />
	</div>
</div>
<div class="text-center padding-10">
	<button type="button" class="btn btn-success"
		onclick="savePaymentEntry(this)">
		<spring:message code="account.bankmaster.save" text="Save" />
	</button>
	 
	<input type="button" id="Reset" class="btn btn-warning createData"
						value="Reset"></input>
								
	<apptags:backButton url="TdsPaymentEntry.html" cssClass="btn btn-danger"></apptags:backButton>
</div>




