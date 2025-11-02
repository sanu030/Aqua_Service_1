<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/file-upload.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script>
$(document).ready(function(e){
	$("#bankDate").datepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		changeYear : true,
		maxDate : '-0d',
		yearRange : "-100:-0",
	});
	
});

function confirmToSave(element) {
	var errorList = [];
	errorList = validateTranInfo(errorList);
	if(errorList.length == 0){
	var result = saveOrUpdateForm(element,
			"License Generated Sucessfully successfully!", 'AdminHome.html',
			'saveform');
	return result;
	}else{
		displayErrorsOnPage(errorList);
	}
}

function validateTranInfo(errorList) {
	var pgType = $("#pgType").val(); 
	var bankDate =$("#bankDate"). val(); 
	var prnNo = $("#prnNo").val();
	var amount = $("#amount").val();
	var bankId = $("#bankId").val();
	
	if (pgType == "" ||  pgType == undefined) {
	errorList.push(getLocalMessage('water.validation.valid.bank'));
     }
	if (bankDate == "" ||  bankDate == undefined) {
		errorList.push(getLocalMessage('water.validation.valid.Date'));
	   }
	if (prnNo == "" ||  prnNo == undefined) {
		errorList.push(getLocalMessage('water.validation.valid.prnNo'));
	   }
	if (bankId == "" ||  bankId == undefined) {
		errorList.push(getLocalMessage('water.validation.valid.bankRgNo'));
	   }
	if (amount == "" ||  amount == undefined) {
		errorList.push(getLocalMessage("water.validation.valid.Amonts"));
	   }
	
	return errorList;
}

</script>




 <div id="validationDiv">
  <apptags:breadcrumb></apptags:breadcrumb>
 
<!-- Start Content here -->
<div class="content">

<div class="widget">
	
		<div class="widget-header">
			<h2>Bank Reconciliation</h2>
			<div class="additional-btn">
				 
			</div>
		</div>
		<div class="widget-content padding">
	<div class="error-div alert alert-danger alert-dismissible" id="errorDivId" style="display: none;">
				<button type="button" class="close" onclick="closeOutErrBox()" aria-label="Close"><span aria-hidden="true">&times;</span></button>
		</div>
		<form:form 	action="PaymentGateWayReconcillation.html" class="form-horizontal form" name="PaymentGateWayReconcillation" id="PaymentGateWayReconcillation">
		<jsp:include page="/jsp/tiles/validationerror.jsp" />
		<div class="panel-group accordion-toggle" id="accordion_single_collapse">
		
		<div class="form-group">
		
		 <label class="control-label col-sm-2">Bank<span
						class="mand">*</span></label>
							<div class="col-sm-4 ">
							<form:select path="paymentRequestDTO.pg"  cssClass="form-control chosen-select-no-results"
									 id="pgType" data-rule-required="true">
									<form:option value="">Select</form:option>
									
									 <c:forEach items="${command.bankList}" var="lookUp">
										 <form:option value="${lookUp.lookUpId}">${lookUp.lookUpCode}</form:option>
										 </c:forEach>
							</form:select>	
							</div>
	     	   <label class="col-sm-2 control-label required-control">Date</label>
						<div class="col-sm-4">
							<div class="input-group">
								<form:input path="paymentRequestDTO.txnDate" type="text" id="bankDate"
									class="lessthancurrdate form-control" readonly='true'  ></form:input>
								<label for="datepicker" class="input-group-addon"><i
									class="fa fa-calendar"></i></label>
							</div>
						</div>
				</div>	
				
				<%-- <label class="col-sm-2 control-label"><spring:message
							code='' text="Select" /><i
					class="text-red-1">*</i></label>
					<div class="col-sm-4 radio" id="radiobutton">
						<label> <form:radiobutton path="isMobileTransFlag" value="Y" id="paymentMoblie"
								name="paymentMoblie" /> <spring:message code='' text="Payment through Mobile App" /></label>
						<label> <form:radiobutton path="isMobileTransFlag" value="N" id="receiptId"
								name="receiptId" /> <spring:message code=''
								text="Payment through Portal" /></label> 
								
					</div> --%>	
					<div class="form-group">
					
				<label class="col-sm-2 control-label required-control hasNumber" for="">PRN No</label>
		  <div class="col-sm-4">
			<form:input name="" type="text" class="form-control hasNumber"
		 		path="paymentRequestDTO.txnid" id="prnNo"  data-rule-required="true"></form:input>
	    	</div>
	    		<label class="col-sm-2 control-label required-control " for="firstName">Bank RefNo</label>
		  <div class="col-sm-4">
			<form:input name="" type="text" class="form-control hasAlphaNumeric"
		 		path="paymentRequestDTO.bankRefNo" id="bankId"  data-rule-required="true" value="" maxlength="100"></form:input>
	    	</div>
					</div>
						<div class="form-group">
					
					<label class="col-sm-2 control-label required-control hasNumber" for="">Amount</label>
		  <div class="col-sm-4">
			<form:input name="" type="text" class="form-control hasNumber"
		 		path="paymentRequestDTO.validateAmount" id="amount"  data-rule-required="true" maxlength="10"></form:input>
	    	</div>
	    			<label class="col-sm-2 control-label required-control" for="">Status</label>
		  <div class="col-sm-4">
			<form:input name="" type="text" class="form-control"
		 		path="paymentRequestDTO.rcvStatus" id=""  value="Success" readonly="true" data-rule-required="true"></form:input>
	    	</div>
					</div>
					
					<div class="form-group">
					
					<label class="col-sm-2 control-label" for="">Description</label>
		  <div class="col-sm-4">
			<form:input name="" type="text" class="form-control"
		 		path="paymentRequestDTO.desc" id=""  data-rule-required="true"></form:input>
	    	</div>
	 	</div>
	
		</div>
		 <div class="text-center padding-top-10">
						  <button type="button" class="btn btn-success"
							onclick="return confirmToSave(this);">Submit</button>
							<input type="button" class="btn btn-danger" onclick="window.location.href='AdminHome.html'" value="Cancel" />
							</div> 
		</form:form>	
		
		
		
</div>		
</div>
</div>
</div>