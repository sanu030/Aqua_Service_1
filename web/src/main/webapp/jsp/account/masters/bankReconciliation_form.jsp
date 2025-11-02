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
<script src="js/account/bankReconciliation.js"></script>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>


<script type="text/javascript">
	$(document).ready(function(){
		var val = $('#keyTest').val();
		if (val != '' && val != undefined) {
			displayMessageOnSubmit(val);
		
			
	}	
	
		$(".datepicker").datepicker({
		    dateFormat: 'dd/mm/yy',
			changeMonth: true,
			changeYear: true,
			maxDate: '0'
		});
		$(".datepicker").keyup(function(e){
		    if (e.keyCode != 8){    
		        if ($(this).val().length == 2){
		            $(this).val($(this).val() + "/");
		        }else if ($(this).val().length == 5){
		            $(this).val($(this).val() + "/");
		        }
		     }
		    });
		
		//$(".datepicker").datepicker('setDate', new Date()); 
		
	});
</script>

<c:if test="${tbBankReconciliation.hasError =='true'}">
	<apptags:breadcrumb></apptags:breadcrumb>
</c:if>

<script type="text/javascript">
 $('#sacHeadId${count}').val($('#secondaryId').val());
</script>

<!-- <div class="widget" id="widget"> -->
	<%-- <div class="widget-header">
		<h2>
			<spring:message code="" text="Bank Reconciliation" />
		</h2>
	</div> --%>

	<div class="">
		<form:form class="form-horizontal"
			modelAttribute="tbBankReconciliation" method="POST"
			action="BankReconciliation.html">

			<form:hidden path="index" id="index" />
			<form:hidden path="" value="${keyTest}" id="keyTest" />
			<form:hidden path="" value="${categoryType}" id="categoryType" />
			<form:hidden path="" value="${categoryTypeDesc}" id="categoryTypeDesc" />

			<div class="mand-label clearfix">
				<span><spring:message code="account.common.mandmsg" /> <i
					class="text-red-1">*</i> <spring:message
						code="account.common.mandmsg1" /></span>
			</div>
			<form:hidden path="hasError" />
			<form:hidden path="alreadyExists" id="alreadyExists"></form:hidden>
			<form:hidden path="" id="hiddenFinYear"></form:hidden>
			<form:hidden path="" id="cpdBugtypeIdHidden" />
			<form:hidden path="serchType" id="serchType"/>

			<div class="warning-div alert alert-danger alert-dismissible hide"
				id="clientSideErrorDivScrutiny"></div>
			<div class="error-div alert alert-danger alert-dismissible"
				id="errorDivId" style="display: none;">
				<button type="button" class="close" onclick="closeOutErrBox()"
					aria-label="Close">
					<span aria-hidden="true">&times;</span>
				</button>
				<span id="errorId"></span>
			</div>

			<jsp:include page="/jsp/tiles/validationerror.jsp" />
			<c:set var="count" value="0" scope="page" />
			<ul id="ulId">
				<li>

					<fieldset id="divId" class="clear"></fieldset> <input type="hidden"
					value="${viewMode}" id="test" />

				<div class="panel-group accordion-toggle" id="ledgerDetailIds">
				<div class="panel panel-default">
					<div class="panel-heading">
						<h4 type="h4" class="panel-title table" id="">
							<a data-toggle="collapse" class="collapsed"
								data-parent="#accordion_single_collapse" href="#a2">Bank Reconciliation Details : ${categoryTypeDesc}</a>
						</h4>
					</div>
					<div id="a2" class="panel-collapse collapse in">
						<div class="panel-body">
							<div id="table-scroll" class="table-scroll">
                                <div id="faux-table" class="faux-table" aria="hidden"></div>
                                <div class="table-wrap">
                        
                        <table class="table table-bordered table-condensed main-table"  id="main-table">

									<thead>
										<tr class="bankRecTable">
											<th>Transaction Date </th>
											<th>Transaction No.</th>
											<th>Instrument No.</th>
											<th>Instrument Date </th>
											<th>Amount </th>
											<th>Clearance Date <span class="mand">*</span></th>
										</tr>
										</thead>
										<tbody>
										<c:forEach items="${tbBankReconciliation.bankReconciliationDTO}"
											var="funMasterLevel" varStatus="status">
											<c:set value="${status.index}" var="count"></c:set>
											<tr class="chequeTr">
												<form:hidden path="bankReconciliationDTO[${count}].id"
													id="id${count}" />									

												<td><form:input
														path="bankReconciliationDTO[${count}].transactionDate"
														id="transactionDate${count}" class=" form-control "
														readonly="true" name="text-01" /></td>

												<td><form:input
														path="bankReconciliationDTO[${count}].transactionNo"
														id="transactionNo${count}" class=" form-control "
														readonly="true" name="text-01" /></td>
												<td><form:input
														path="bankReconciliationDTO[${count}].chequeddno"
														id="transactionNo${count}" class=" form-control "
														readonly="true" name="text-01" /></td>
														
												<td><form:input
														path="bankReconciliationDTO[${count}].chequedddate"
														id="transactionNo${count}" class=" form-control "
														readonly="true" name="text-01" /></td>

												<td class="text-right"><form:input type="text"
														cssClass="form-control text-right"
														path="bankReconciliationDTO[${count}].amount"
														id="amount${count}" readonly="true" /></td>
														
												<td><form:input
														path="bankReconciliationDTO[${count}].date"
														id="date${count}" 											
														cssClass="form-control mandColorClass datepicker" onchange="changeValidClearanceDate(${count})" maxlength="10"/></td>
											</tr>
										</c:forEach>
									</tbody>
								</table>
							</div>
							</div>
							

						</div>
					</div>
				</div>
			</div>
			
				</li>
			</ul>

			<input type="hidden" id="count" value="0" />
			<div class="text-center padding-top-10">
				<c:if test="${categoryType == 'N'}">
				<input type="button" id="saveBtn" class="btn btn-success"
						onclick="saveLeveledData(this)" value="Save"> </input>
				</c:if>
				<spring:url var="cancelButtonURL" value="BankReconciliation.html" />
				<a role="button" class="btn btn-danger" href="${cancelButtonURL}"><spring:message
						code="account.bankmaster.back" text="Back" /></a>
			</div>
		</form:form>
	</div>

<!-- </div> -->


