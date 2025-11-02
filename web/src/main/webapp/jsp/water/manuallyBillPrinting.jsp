<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/validation.js"></script>

<script>
	
	$(document).ready(function() {
		$('.lessthancurrdate').datepicker({
			dateFormat : 'dd/mm/yy',
			changeMonth : true,
			changeYear : true,
			maxDate : '-0d',
			yearRange : "-100:-0",
		});
	});
	function manuallyBillPrint(element) {
	
		var errorList = [];
		errorList = validateForm(errorList);
		if (errorList.length > 0) {
			$("#errorDiv").show();
			displayErrorsOnPage(errorList);
		} else {
			return saveOrUpdateForm(element,"",'ManuallyBillPrinting.html', 'saveform');
		}
	}
	
	function validateForm(errorList) {
		
		var approvalDate = $("#approvalDateId").val();
		if (approvalDate == null || approvalDate == "0" || approvalDate == "") {
			errorList.push(getLocalMessage("water.manualBillAppDateValid"));
		}
		return errorList;
	}
	
</script>

<ol class="breadcrumb">
	<li><a href="../index.html"><span class="hide">Home</span><strong class="fa fa-home"></strong></a></li>
	<li><spring:message code="water.form.field.service" /></li>
	<li><spring:message code="water.manualBillPrintHeading" text="Manually Bill Printing" /></li>
</ol>
<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>
				<spring:message code="water.manualBillPrintHeading" text="Manually Bill Printing" />
			</h2>
			<div class="additional-btn">
				<a href="#" data-toggle="tooltip" data-original-title="Help"><strong class="fa fa-question-circle fa-lg"></strong><span class="hide"><spring:message code="water.Help" /></span></a>
			</div>
		</div>

		<div class="widget-content padding">
			<div class="mand-label clearfix">
				<span><spring:message code="water.fieldwith" /><i class="text-red-1">*</i> <spring:message code="water.ismandtry" /> </span>
			</div>
			<jsp:include page="/jsp/tiles/validationerror.jsp" />
			<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDivId" style="display: none;">
				<button type="button" class="close" onclick="closeOutErrBox()" aria-label="Close">
					<span aria-hidden="true">&times;</span>
				</button>
			</div>

			<form:form action="ManuallyBillPrinting.html" method="post" class="form-horizontal" commandName="command">

				<h4>
					<spring:message code="water.manualBillPrintHeading" text="Manually Bill Printing"></spring:message>
				</h4>
				<div class="form-group">
					<label class="col-sm-2 control-label required-control"><spring:message code="water.manualBillAppDate" text="Bill Approval Date" /></label>
					<div class="col-sm-4">
						<div class="input-group">
							<form:input path="approvalDate" class="form-control lessthancurrdate" id="approvalDateId" readonly="true" />
							<label class="input-group-addon " for="approvalDateId"><i class="fa fa-calendar"></i></label>
						</div>
					</div>

					<div class="col-sm-4">
						<button type="button" class="btn btn-primary" id="search" onclick="manuallyBillPrint(this)">
							<i class="fa fa-print padding-right-5" aria-hidden="true"></i>
							<spring:message code="water.manualBillPrint" text="Print Bill"></spring:message>
						</button>
					</div>
				</div>

			</form:form>

		</div>

	</div>
</div>
