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
<script src="js/account/accountChequeDishonour.js"></script>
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
		$(".datepicker").datepicker('setDate', new Date()); 
		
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

<c:if test="${tbAccountChequeDishonour.hasError =='true'}">
	<apptags:breadcrumb></apptags:breadcrumb>
</c:if>

<script type="text/javascript">
 $('#sacHeadId${count}').val($('#secondaryId').val());
</script>

<div class="widget" id="widget">
	<div class="widget-header">
		<h2>
			<spring:message code="" text="Cheque Dishonour" />
		</h2>
	</div>

	<div class="widget-content padding">
		<form:form class="form-horizontal"
			modelAttribute="tbAccountChequeDishonour" method="POST"
			action="AccountChequeDishonour.html">

			<form:hidden path="index" id="index" />
			<form:hidden path="" value="${keyTest}" id="keyTest" />

			<div class="mand-label clearfix">
				<span><spring:message code="account.common.mandmsg" /> <i
					class="text-red-1">*</i> <spring:message
						code="account.common.mandmsg1" /></span>
			</div>
			<form:hidden path="hasError" />
			<form:hidden path="alreadyExists" id="alreadyExists"></form:hidden>
			<form:hidden path="" id="hiddenFinYear"></form:hidden>
			
			<form:hidden path="chequeDishonourId" id="chequeDishonourId" />
			<form:hidden path="bankAccount" id="bankAccount"/>
			<form:hidden path="dishonourIds" id="dishonourIds"/>
			<form:hidden path="chequedddate" id="chequedddate"/>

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

					<fieldset id="divId" class="clear">


						<form:hidden
							path="chequeDishonourDtoList[${count}].chequeDishonourId"
							id="chequeDishonourId"
							value="${chequeDishonourDtoList[count].chequeDishonourId}" />
						<form:hidden path="chequeDishonourDtoList[${count}].receiptModeId"
							id="receiptModeId"
							value="${chequeDishonourDtoList[count].receiptModeId}" />

					</fieldset> <input type="hidden" value="${viewMode}" id="test" />

					<%-- <div class="panel-group accordion-toggle">

						<div class="panel panel-default">
							<div class="panel-heading">
								<h4 class="panel-title">
									<a data-toggle="collapse" class=""
										data-parent="#accordion_single_collapse" href="#collapse_two"><spring:message
											code="" text="Transaction List" /></a>
								</h4>
							</div>
							<div id="collapse_two" class="panel-collapse collapse in">
								<div class="panel-body">

									<div class="table-overflow-sm">
										<table
											class="table  table-bordered table-striped appendableClass"
											id="prProjectionid1">
											<thead>
												<tr>
													<th style="width: 150px;"><spring:message code=""
															text="Pay-In Slip No" /><span class="mand"></span></th>
													<th style="width: 250px;"><spring:message code=""
															text="Pay-In Slip Date" /><span class="mand"></span></th>
													<th><spring:message code="" text="Instrument No" /></th>
													<th><spring:message code="" text="Instrument Date" /></th>
													<th><spring:message code="" text="View" /><span
														class="mand"></span></th>
													<th scope="col" width="10%"><spring:message code=""
															text="" />&nbsp; &nbsp;<label class="margin-left-10"
														for="flag"><input type="checkbox" id="flag">
														<spring:message code="" text="All" /></label></th>
												</tr>
											</thead>
											<tbody>

												<c:if test="${MODE_DATA == 'create'}">
													<input type=hidden value="create" id="createMode" />

													<tr class="revenueClass">

														<td><form:input
																path="chequeDishonourDtoList[${count}].number"
																id="number${count}" class=" form-control"
																readonly="${viewMode ne 'true' }" /></td>

														<td><form:input
																path="chequeDishonourDtoList[${count}].date"
																id="date${count}" class=" form-control"
																readonly="${viewMode ne 'true' }" /></td>

														<td><form:input
																path="chequeDishonourDtoList[${count}].chequeddno"
																id="chequeddno${count}" class=" form-control"
																readonly="${viewMode ne 'true' }" /></td>

														<td><form:input
																path="chequeDishonourDtoList[${count}].chequedddate"
																id="chequedddate${count}" class=" form-control"
																readonly="${viewMode ne 'true' }" /></td>
														<td>
															<button type="button" title="View Deposit Slip Cheque"
																class="btn btn-primary btn-sm viewBill"
																onclick="viewBillDetails(${count})"
																id="viewChequeDishonour${count}">
																<i class="fa fa-eye" aria-hidden="true"></i>
															</button>
														</td>

														<td align="center"><label
															class="checkbox-inline padding-top-0" for="flagFlzd"><input
																type="checkbox" id="flagFlzd${count}"
																name="chequeDishonourDtoList[${count}].flag" value="Y"></label></td>
 													</tr>
												</c:if>

											</tbody>
										</table>
									</div>

								</div>
							</div>
						</div>

					</div> --%>

					<%-- <div class="panel-group accordion-toggle">

						<div class="panel panel-default">
							<div class="panel-heading">
								<h4 class="panel-title">
									<a data-toggle="collapse" class=""
										data-parent="#accordion_single_collapse" href="#collapse_two"><spring:message
											code="" text="Dishonour Details" /></a>
								</h4>
							</div>
							<div id="collapse_two" class="panel-collapse collapse in">
								<div class="panel-body">

									<div class="form-group">

										<label class="control-label  col-sm-2 "> <spring:message
												code="" text="Dishonour Date"></spring:message>
										</label>
										<div class="col-sm-4">
											<div class="input-group">
												<form:input path="date" cssClass="datepicker form-control"
													name="date" id="date" />
												<label class="input-group-addon" for="date"><i
													class="fa fa-calendar"></i> <input type="hidden"
													id="trasaction-date-icon30"></label>
											</div>
										</div>

										<label class="control-label  col-sm-2 required-control">
											<spring:message code="" text="Dishonour Charges"></spring:message>
										</label>
										<div class="col-sm-4">
											<form:input cssClass="form-control mandColorClass text-right"
												onkeypress="return hasAmount(event, this, 13, 2)"
												id="amount" path="amount"
												onchange="getAmountFormatInStatic('amount')"
												data-rule-required="true"></form:input>
										</div>

									</div>

									<div class="form-group">

										<label class="control-label  col-sm-2 required-control">
											<spring:message code="" text="Dishonour Remarks"></spring:message>
										</label>
										<div class="col-sm-4">
											<form:textarea id="remarks" path="remarks"
												class="form-control mandColorClass"
												data-rule-maxLength="200" data-rule-required="true" />
										</div>

									</div>

								</div>
							</div>
						</div>
					</div> --%>
					
					<div id="viewDishonourDetails">
					
					<div class="panel-group accordion-toggle">

						<div class="panel panel-default">
							<div class="panel-heading">
								<h4 class="panel-title">
									<a data-toggle="collapse" class=""
										data-parent="#accordion_single_collapse" href="#collapse_two"><spring:message
											code="" text="Dishonour Details" /></a>
								</h4>
							</div>
							<div id="collapse_two" class="panel-collapse collapse in">
								<div class="panel-body">

									<div class="form-group">

										<label class="control-label  col-sm-2 required-control">
											<spring:message code="" text="Dishonour Date"></spring:message>
										</label>
										<div class="col-sm-4">
											<div class="input-group">
												<form:input path="dishonourDate"
													cssClass="datepicker mandColorClass form-control"
													name="dishonourDate" id="dishonourDate"
													data-rule-required="true"  maxlength="10"/>
												<label class="input-group-addon" for="dishonourDate"><i
													class="fa fa-calendar"></i> <input type="hidden"
													id="trasaction-date-icon30"> </label>
											</div>
										</div>

										<label class="control-label  col-sm-2 required-control">
											<spring:message code="" text="Dishonour Charges"></spring:message>
										</label>
										<div class="col-sm-4">
											<form:input cssClass="form-control mandColorClass text-right amount"
												onkeypress="return hasAmount(event, this, 13, 2)"
												id="dishonourAmount" path="dishonourAmount"
												onchange="getAmountFormatInStatic('dishonourAmount')"
												data-rule-required="true"></form:input>
										</div>

									</div>

									<div class="form-group">

										<label class="control-label  col-sm-2 required-control">
											<spring:message code="" text="Dishonour Remarks"></spring:message>
										</label>
										<div class="col-sm-4">
											<form:textarea id="remarks" path="remarks"
												class="form-control mandColorClass"
												data-rule-maxLength="200" data-rule-required="true" />
										</div>

									</div>

									<div class="text-center padding-top-10">
										<input type="button" id="saveBtn" class="btn btn-success"
											onclick="saveLeveledData(this)" value="Save">
										<spring:url var="cancelButtonURL"
											value="AccountChequeDishonour.html" />
										<a role="button" class="btn btn-danger"
											href="${cancelButtonURL}"><spring:message
												code="account.bankmaster.back" text="Back" /></a>
									</div>

								</div>
							</div>
						</div>
					</div>
				</div>



				</li>
			</ul>

			<%-- <input type="hidden" id="count" value="0" />
			<div class="text-center padding-top-10">
				<c:if test="${MODE_DATA == 'create'}">
					<input type="button" id="saveBtn" class="btn btn-success"
						onclick="saveLeveledData(this)" value="Save"> </input>
				</c:if>
				<c:if test="${MODE_DATA == 'EDIT'}">
					<input type="button" id="saveBtn" class="btn btn-success"
						onclick="saveLeveledData(this)" value="Save"> </input>
				</c:if>
				<spring:url var="cancelButtonURL"
					value="AccountChequeDishonour.html" />
				<a role="button" class="btn btn-danger" href="${cancelButtonURL}"><spring:message
						code="account.bankmaster.back" text="Back" /></a>
			</div> --%>
		</form:form>
	</div>

</div>


