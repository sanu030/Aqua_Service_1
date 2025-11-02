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
<script src="js/account/accountBudgetEstimationPreparation.js" />
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>

<script type="text/javascript">
	$(document).ready(function(){
		var val = $('#keyTest').val();
		if (val != '' && val != undefined) {
			displayMessageOnSubmit(val);
			
			var budgetType = $('#cpdBugtypeId').val();

			$('#faYearid').prop('disabled', 'disabled');

			var budgetType=$("#cpdBugtypeId option:selected").attr("code");
			if (budgetType == "REV") {
				$("#prProjectionid").removeClass("hide");
				$("#prExpenditureid").addClass("hide");
			} else if (budgetType == "EXP") {
				$("#prProjectionid").addClass("hide");
				$("#prExpenditureid").removeClass("hide");
			}

		}
	});
</script>

<c:if test="${tbAcBudgetEstimationPreparation.hasError =='true'}">
	<apptags:breadcrumb></apptags:breadcrumb>
</c:if>



<div class="widget" id="widget">

	<div class="widget-header">
		<h2>
			<spring:message code="budget.estimationpreparation.master.title"
				text="" />
		</h2>
	</div>

	<div class="widget-content padding">
		<form:form class="form-horizontal"
			modelAttribute="tbAcBudgetEstimationPreparation" method="POST"
			action="AccountBudgetEstimationPreparation.html">
			<form:hidden path="" id="indexdata" />
			<form:hidden path="index" id="index" />
			<form:hidden path="" value="${keyTest}" id="keyTest" />

			<div class="mand-label clearfix">
				<span><spring:message code="account.common.mandmsg" /> <i
					class="text-red-1">*</i> <spring:message
						code="account.common.mandmsg1" /></span>
			</div>
			<form:hidden path="hasError" />
			<form:hidden path="alreadyExists" id="alreadyExists"></form:hidden>
			<form:hidden path="faYearid" id="hiddenFinYear"></form:hidden>
			<form:hidden path="cpdBugtypeIdHidden" id="cpdBugtypeIdHidden" />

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




						<div class="form-group">

							<label class="col-sm-2 control-label required-control"><spring:message
									code="budget.estimationpreparation.master.financialyear"
									text="" /></label>
							<div class="col-sm-4">
								<form:select id="faYearid" path=""
									cssClass="form-control mandColorClass"
									onchange="setHiddenField(this);" data-rule-required="true">
									<c:forEach items="${financeMap}" varStatus="status"
										var="financeMap">
										<form:option value="${financeMap.key}"
											code="${financeMap.key}">${financeMap.value}</form:option>
									</c:forEach>
								</form:select>
							</div>

							<c:if test="${MODE_DATA == 'EDIT'}">
							<label class="col-sm-2 control-label"><spring:message
									code=""
									text="Estimate Financial Year" /></label>
							<div class="col-sm-4">
								<form:select id="nextFaYearid" path="nextFaYearid"
									cssClass="form-control mandColorClass"
									onchange="setHiddenField(this);" data-rule-required="true" disabled="true">
									<c:forEach items="${financeMap}" varStatus="status"
										var="financeMap">
										<form:option value="${financeMap.key}"
											code="${financeMap.key}">${financeMap.value}</form:option>
									</c:forEach>
								</form:select>
							</div>						
						</c:if>
						
						</div>

						<div class="form-group">
						
						<label class="col-sm-2 control-label required-control"><spring:message
									code="budget.estimationpreparation.master.departmenttype"
									text="" /></label>

							<c:if test="${MODE_DATA == 'create'}">
								<div class="col-sm-4">
									<form:select path="dpDeptid"
										class="form-control mandColorClass chosen-select-no-results"
										id="dpDeptid" disabled="${viewMode}"
										onchange="loadBudgetEstimationPreparationData(this)"
										data-rule-required="true">
										<form:option value="">
											<spring:message
												code="budget.estimationpreparation.master.departmentttype"
												text="" />
										</form:option>
										<c:forEach items="${deptMap}" varStatus="status" var="deptMap">
											<form:option value="${deptMap.key}" code="${deptMap.key}">${deptMap.value}</form:option>
										</c:forEach>
									</form:select>
								</div>
							</c:if>

							<c:if test="${MODE_DATA == 'EDIT'}">
								<div class="col-sm-4">
									<form:hidden path="dpDeptid" id="dpDeptid" />
									<form:select path="dpDeptid"
										class="form-control mandColorClass" id="dpDeptid"
										disabled="${viewMode ne 'true'}"
										onchange="loadBudgetEstimationPreparationData(this)">
										<form:option value="">
											<spring:message
												code="budget.estimationpreparation.master.departmentttype"
												text="" />
										</form:option>
										<c:forEach items="${deptMap}" varStatus="status" var="deptMap">
											<form:option value="${deptMap.key}" code="${deptMap.key}">${deptMap.value}</form:option>
										</c:forEach>
									</form:select>
								</div>
							</c:if>
							
							<c:if test="${budgetTypeStatus == 'Y'}">
						
							<label class="col-sm-2 control-label required-control"><spring:message
									code="budget.estimationpreparation.master.budgettype" text="" /></label>

							<c:if test="${MODE_DATA == 'create'}">
								<div class="col-sm-4">
									<c:set var="baseLookupCode" value="REX" />
									<form:select path="cpdBugtypeId"
										class="form-control mandColorClass" id="cpdBugtypeId"
										onchange="clearAllData(this)" disabled="${viewMode}"
										data-rule-required="true">
										<form:option value="">
											<spring:message
												code="budget.estimationpreparation.master.selectbudgettype"
												text="" />
										</form:option>
										<c:forEach items="${levelMap}" varStatus="status"
											var="levelChild">
											<form:option code="${levelChild.lookUpCode}"
												value="${levelChild.lookUpId}">${levelChild.descLangFirst}</form:option>
										</c:forEach>
									</form:select>
								</div>
							</c:if>

							<c:if test="${MODE_DATA == 'EDIT'}">
								<div class="col-sm-4">
									<c:set var="baseLookupCode" value="REX" />
									<form:hidden path="cpdBugtypeId" id="cpdBugtypeId" />
									<form:select path="cpdBugtypeId"
										class="form-control mandColorClass" id="cpdBugtypeId"
										onchange="clearAllData(this)" disabled="${viewMode ne 'true'}">
										<form:option value="">
											<spring:message
												code="budget.estimationpreparation.master.selectbudgettype"
												text="" />
										</form:option>
										<c:forEach items="${levelMap}" varStatus="status"
											var="levelChild">
											<form:option code="${levelChild.lookUpCode}"
												value="${levelChild.lookUpId}">${levelChild.descLangFirst}</form:option>
										</c:forEach>
									</form:select>
								</div>
							</c:if>
							
							</c:if>

						</div>

						<div class="form-group">
						<c:if test="${budgetSubTypeStatus == 'Y'}">
							
							<label class="col-sm-2 control-label required-control"><spring:message
									code="budget.estimationpreparation.master.budgetsubtype"
									text="" /></label>

							<c:if test="${MODE_DATA == 'create'}">
								<div class="col-sm-4">
									<form:select path="cpdBugsubtypeId"
										class="form-control mandColorClass" id="cpdBugsubtypeId"
										disabled="${viewMode}" onchange="loadBudgetEstimationPreparationData(this)"
										data-rule-required="true">
										<form:option value="">
											<spring:message
												code="budget.estimationpreparation.master.selectbudgetsubtype"
												text="" />
										</form:option>
										<c:forEach items="${bugSubTypelevelMap}" varStatus="status"
											var="levelChild">
											<form:option code="${levelChild.lookUpCode}"
												value="${levelChild.lookUpId}">${levelChild.descLangFirst}</form:option>
										</c:forEach>
									</form:select>
								</div>
							</c:if>

							<c:if test="${MODE_DATA == 'EDIT'}">
								<div class="col-sm-4">
									<form:hidden path="cpdBugsubtypeId" id="cpdBugsubtypeId" />
									<form:select path="cpdBugsubtypeId"
										class="form-control mandColorClass" id="cpdBugsubtypeId"
										disabled="${viewMode ne 'true'}" onchange="loadBudgetEstimationPreparationData(this)">
										<form:option value="">
											<spring:message
												code="budget.estimationpreparation.master.selectbudgetsubtype"
												text="" />
										</form:option>
										<c:forEach items="${bugSubTypelevelMap}" varStatus="status"
											var="levelChild">
											<form:option code="${levelChild.lookUpCode}"
												value="${levelChild.lookUpId}">${levelChild.descLangFirst}</form:option>
										</c:forEach>
									</form:select>
								</div>
							</c:if>

							</c:if>
						
						</div>


						<form:hidden path="bugestId" />
					</fieldset> <input type="hidden" value="${viewMode}" id="test" />

					<div id="prProjectionid" class="hide">

						<form:hidden path="bugprojRevBeanList[${count}].prProjectionid"
							value="${bugprojRevBeanList[count].prProjectionid}"
							id="prProjectionid" />

						<form:hidden path="bugprojRevBeanList[${count}].prProjectionidRev"
							value="" code="bugprojRevBeanList[${count}].prProjectionidRev"
							id="prProjectionidRev" />



						<form:hidden path="bugestId" />


						<div class="table-overflow-sm">
							<table class="table  table-bordered table-striped " id="revTable">

								<c:if test="${MODE_DATA == 'create'}">
									<tr>
										<th colspan="1" class="text-center" width="200" scope="col"><spring:message
												code="bill.budget.heads" text="Budget Heads" /><span
											class="mand">*</span></th>
										<c:forEach items="${bugpacsacHeadList}" begin="0" end="0"
											var="pacItem" varStatus="status">
											<c:forEach items="${pacItem.atualOfLastFaYearsList}"
												begin="0" end="0" var="atualOfLastFaYearsList"
												varStatus="status">
												<th colspan="3" class="text-center" scope="col"><spring:message
														code="account.budget.estimate.actual"
														text="Actual of previous Years Rs." /></th>
											</c:forEach>
										</c:forEach>
										<c:forEach items="${bugpacsacHeadList}" begin="0" end="0"
											var="pacItem" varStatus="status">
											<th colspan="1" id="currentYear" class="text-center"
												scope="col"><spring:message
													code="account.budget.estimate.current.budget"
													text="Current Year Budget" /> &nbsp; ${pacItem.curFinYear}</th>
										</c:forEach>
										<c:forEach items="${bugpacsacHeadList}" begin="0" end="0"
											var="pacItem" varStatus="status">
											<th colspan="3" scope="col" class="text-center"><spring:message
													code="account.budget.estimate.next.year"
													text="Budget Estimates For The Next Year" /><br>
													${pacItem.curNextFinYear} </th>
										</c:forEach>
										<th colspan="1" class="text-center" scope="col"></th>
									</tr>

									<tr>
										<th class="text-center" scope="col"><span class="small"><span
												class="mand"></span></span></th>

										<c:forEach items="${bugpacsacHeadList}" begin="0" end="0"
											var="pacItem" varStatus="status">
											<c:forEach items="${pacItem.atualOfLastFaYearsList}"
												var="atualOfLastFaYearsList" varStatus="status">
												<th class="text-center" scope="col"><span
													class="small1"></span>L.F.Y ${atualOfLastFaYearsList}</th>
											</c:forEach>
										</c:forEach>
										<th class="text-center" scope="col"><span class="small"></span></th>
										<th class="text-center" scope="col"><span class="small"></span><span
											class="small"><br>
											<spring:message code="account.budget.ulb.estimate"
													text="ULB Estimates for Next Year" /></span><span class="mand">*</span></th>
										<th class="text-center" scope="col"><span class="small"><br></span><span
											class="small"><spring:message
													code="account.budget.approval"
													text="Approval Budget (Standing Committee)" /></span></th>
										<th class="text-center" scope="col"><span class="small"><span
												class="small1"></span><br>
											<spring:message code="account.budget.finalize"
													text="Finalized Budget (General Body)" /></span></th>
										<th class="text-center" scope="col"><span class="small"><spring:message
													code="account.common.add.remove" text="Add/Remove" /></span></th>
									</tr>
									<tr id="bugestIdRev0" class="appendableClass">

										<td><form:select
												path="bugprojRevBeanList[${count}].prRevBudgetCode"
												cssClass="form-control mandColorClass chosen-select-no-results"
												id="prRevBudgetCode${count}"
												onchange="getOrgBalAmount(${count})">
												<form:option value="">
													<spring:message code="" text="Select Budget Heads" />
												</form:option>
												<c:forEach items="${accountBudgetCodeAllocationMap}"
													varStatus="status" var="pacItem">
													<form:option value="${pacItem.key}" code="${pacItem.key}">${pacItem.value} </form:option>
												</c:forEach>
											</form:select></td>


										<td><form:input
												cssClass="  form-control text-right text-right"
												id="lastYearCountDupOne${count}"
												path="bugprojRevBeanList[${count}].lastYearCountDupOne"
												value="${pacItem.lastYearCountDup}" readonly="true"></form:input></td>
										<td><form:input
												cssClass="  form-control text-right text-right"
												id="lastYearCountDupTwo${count}"
												path="bugprojRevBeanList[${count}].lastYearCountDupTwo"
												value="${pacItem.lastYearCountDup}" readonly="true"></form:input></td>
										<td><form:input
												cssClass="  form-control text-right text-right"
												id="lastYearCountDupThree${count}"
												path="bugprojRevBeanList[${count}].lastYearCountDupThree"
												value="${pacItem.lastYearCountDup}" readonly="true"></form:input></td>
										<td><form:input
												cssClass="  form-control text-right text-right"
												id="orginalEstamt${count}"
												path="bugprojRevBeanList[${count}].orginalEstamt"
												readonly="true"></form:input></td>
										<td><form:input
												cssClass="  form-control mandColorClass text-right text-right"
												id="estimateForNextyear${count}"
												path="bugprojRevBeanList[${count}].estimateForNextyear"
												onkeypress="return hasAmount(event, this, 13, 2)"
												onkeyup="enteredAmountDynamicallyGeneratedAll(this);"
												onchange="getAmountFormatInDynamic((this),'estimateForNextyear')"></form:input></td>
										<td><form:input
												cssClass="  form-control text-right text-right"
												id="apprBugStandCom${count}"
												path="bugprojRevBeanList[${count}].apprBugStandCom"
												readonly="true"></form:input></td>
										<td><form:input
												cssClass="  form-control text-right text-right"
												id="finalizedBugGenBody${count}"
												path="bugprojRevBeanList[${count}].finalizedBugGenBody"
												readonly="true"></form:input></td>
										<td><c:if test="${!viewMode}">
												<button title="Add" class="btn btn-success btn-sm addButton"
													id="addButton${count}">
													<i class="fa fa-plus-circle"></i>
												</button>
												<button title="Delete"
													class="btn btn-danger btn-sm delButton"
													id="delButton${count}">
													<i class="fa fa-trash-o"></i>
												</button>
											</c:if></td>
									</tr>
								</c:if>

								<c:if test="${MODE_DATA == 'EDIT'}">
									<tr>
										<th colspan="1" class="text-center" width="300" scope="col"><spring:message
												code="bill.budget.heads" text="Budget Heads" /><span
											class="mand">*</span></th>
										<th colspan="1" id="currentYear" class="text-center"
											scope="col"><spring:message
												code="account.budget.estimate.current.budget"
												text="Current Year Budget" /></th>
										<th colspan="3" scope="col" class="text-center"><spring:message
												code="account.budget.estimate.next.year"
												text="Budget Estimates For The Next Year" /></th>
									</tr>
									<tr>

										<th class="text-center" scope="col"><span class="small"><span
												class="mand"></span></span></th>
										<th class="text-center" scope="col"><span class="small1"></span></th>
										<th class="text-center" scope="col"><span class="small">
										</span><span class="small"><br>
											<spring:message code="account.budget.ulb.estimate"
													text=" ULB Estimates for Next Year" /></span><span class="mand">*</span></th>
										<th class="text-center" scope="col"><span class="small"></span><span
											class="small"><spring:message
													code="account.budget.approval"
													text="Approval Budget (Standing Committee)" /></span></th>
										<th class="text-center" scope="col"><span class="small"><span
												class="small1"></span><br>
											<spring:message code="account.budget.finalize"
													text="Finalized Budget (General Body)" /></span></th>
									</tr>
									<tr>
										<td style="width: 300px;"><form:select
												path="bugprojRevBeanList[${count}].prRevBudgetCode"
												cssClass="form-control mandColorClass chosen-select-no-results"
												id="prRevBudgetCode${count}"
												onchange="getOrgBalAmount(${count})">
												<form:option value="">
													<spring:message code="" text="Select Budget Heads" />
												</form:option>
												<c:forEach items="${accountBudgetCodeAllocationMap}"
													varStatus="status" var="pacItem">
													<form:option value="${pacItem.key}" code="${pacItem.key}">${pacItem.value} </form:option>
												</c:forEach>
											</form:select></td>
										<td style="width: 100px;"><form:input
												cssClass="  form-control text-right text-right"
												id="orginalEstamt${count}"
												path="bugprojRevBeanList[${count}].orginalEstamt"
												readonly="true"></form:input></td>
										<td style="width: 100px;"><form:input
												cssClass="  form-control mandColorClass text-right text-right"
												id="estimateForNextyearEdit${count}"
												path="bugprojRevBeanList[${count}].estimateForNextyear"
												onkeypress="return hasAmount(event, this, 13, 2)"
												onkeyup="enteredAmountDynamicallyGeneratedAll(this);"
												onchange="getAmountFormatInStatic('estimateForNextyearEdit0')"></form:input></td>
										<td style="width: 100px;"><form:input
												cssClass="  form-control text-right text-right"
												id="apprBugStandComEdit${count}"
												path="bugprojRevBeanList[${count}].apprBugStandCom"
												readonly="true"></form:input></td>
										<td style="width: 100px;"><form:input
												cssClass="  form-control text-right text-right"
												id="finalizedBugGenBodyEdit${count}"
												path="bugprojRevBeanList[${count}].finalizedBugGenBody"
												readonly="true"></form:input></td>
									</tr>
								</c:if>

							</table>
						</div>

					</div>


					<div id="prExpenditureid" class="hide">

						<form:hidden path="bugprojExpBeanList[${count}].prExpenditureid"
							value="${bugprojExpBeanList[count].prExpenditureid}"
							id="prExpenditureid" />

						<form:hidden
							path="bugprojExpBeanList[${count}].prExpenditureidExp" value=""
							code="bugprojExpBeanList[${count}].prExpenditureidExp"
							id="prExpenditureidExp" />




						<form:hidden path="bugestId" />


						<div class="table-overflow-sm">
							<table class="table  table-bordered table-striped " id="expTable">

								<c:if test="${MODE_DATA == 'create'}">
									<tr>
										<th colspan="1" class="text-center" scope="col" width="200"><spring:message
												code="bill.budget.heads" text="Budget Heads" /><span
											class="mand">*</span></th>
										<c:forEach items="${bugpacsacHeadList}" begin="0" end="0"
											var="pacItem" varStatus="status">
											<c:forEach items="${pacItem.atualOfLastFaYearsList}"
												begin="0" end="0" var="atualOfLastFaYearsList"
												varStatus="status">
												<th colspan="3" class="text-center" scope="col"><spring:message
														code="account.budget.estimate.actual"
														text="Actual of previous Years Rs." /></th>
											</c:forEach>
										</c:forEach>
										<c:forEach items="${bugpacsacHeadList}" begin="0" end="0"
											var="pacItem" varStatus="status">
											<th colspan="1" id="currentYear" class="text-center"
												scope="col"><spring:message
													code="account.budget.estimate.current.budget"
													text="Current Year Budget" /> &nbsp; ${pacItem.curFinYear}</th>
										</c:forEach>
										<c:forEach items="${bugpacsacHeadList}" begin="0" end="0"
											var="pacItem" varStatus="status">
											<th colspan="3" scope="col" class="text-center"><spring:message
													code="account.budget.estimate.next.year"
													text="Budget Estimates For The Next Year" /><br>
													${pacItem.curNextFinYear} </th>
										</c:forEach>
										<th colspan="1" class="text-center" scope="col"></th>
									</tr>

									<tr>

										<th class="text-center" scope="col"><span class="small"><span
												class="mand"></span></span></th>

										<c:forEach items="${bugpacsacHeadList}" begin="0" end="0"
											var="pacItem" varStatus="status">
											<c:forEach items="${pacItem.atualOfLastFaYearsList}"
												var="atualOfLastFaYearsList" varStatus="status">
												<th class="text-center" scope="col"><span
													class="small1"></span>L.F.Y ${atualOfLastFaYearsList}</th>
											</c:forEach>
										</c:forEach>
										<th class="text-center" scope="col"><span class="small"></span></th>
										<th class="text-center" scope="col"><span class="small"></span><span
											class="small"><br>
											<spring:message code="account.budget.ulb.estimate"
													text="ULB Estimates for Next Year" /></span><span class="mand">*</span></th>
										<th class="text-center" scope="col"><span class="small"><br></span><span
											class="small"><spring:message
													code="account.budget.approval"
													text="Approval Budget (Standing Committee)" /></span></th>
										<th class="text-center" scope="col"><span class="small"><span
												class="small1"></span><br>
											<spring:message code="account.budget.finalize"
													text="Finalized Budget (General Body)" /></span></th>
										<th class="text-center" scope="col"><span class="small"><spring:message
													code="account.common.add.remove" text="Add/Remove" /></span></th>
									</tr>
									<tr id="bugestIdExp0" class="ExpappendableClass">

										<td><form:select
												path="bugprojExpBeanList[${count}].prExpBudgetCode"
												cssClass="form-control mandColorClass chosen-select-no-results"
												id="prExpBudgetCode${count}"
												onchange="getOrgBalAmountExp(${count})">
												<form:option value="">
													<spring:message code="" text="Select Budget Heads" />
												</form:option>
												<c:forEach items="${accountBudgetCodeAllocationExpMap}"
													varStatus="status" var="sacItem">
													<form:option value="${sacItem.key}" code="${sacItem.key}">${sacItem.value} </form:option>
												</c:forEach>
											</form:select></td>

										<td><form:input
												cssClass="  form-control text-right text-right"
												id="lastYearCountExpDupOne${count}"
												path="bugprojExpBeanList[${count}].lastYearCountDupOne"
												value="${pacItem.lastYearCountDup}" readonly="true"></form:input></td>
										<td><form:input
												cssClass="  form-control text-right text-right"
												id="lastYearCountExpDupTwo${count}"
												path="bugprojExpBeanList[${count}].lastYearCountDupTwo"
												value="${pacItem.lastYearCountDup}" readonly="true"></form:input></td>
										<td><form:input
												cssClass="  form-control text-right text-right"
												id="lastYearCountExpDupThree${count}"
												path="bugprojExpBeanList[${count}].lastYearCountDupThree"
												value="${pacItem.lastYearCountDup}" readonly="true"></form:input></td>
										<td><form:input
												cssClass="  form-control text-right text-right"
												id="orginalEstamtExp${count}"
												path="bugprojExpBeanList[${count}].orginalEstamt"
												readonly="true"></form:input></td>
										<td><form:input
												cssClass="  form-control mandColorClass text-right text-right"
												id="estimateForNextyearExp${count}"
												path="bugprojExpBeanList[${count}].estimateForNextyear"
												onkeypress="return hasAmount(event, this, 13, 2)"
												onkeyup="enteredAmountDynamicallyGeneratedAllExp(this);"
												onchange="getAmountFormatInDynamic((this),'estimateForNextyearExp')"></form:input></td>
										<td><form:input
												cssClass="  form-control text-right text-right"
												id="apprBugStandComExp${count}"
												path="bugprojExpBeanList[${count}].apprBugStandCom"
												readonly="true"></form:input></td>
										<td><form:input
												cssClass="  form-control text-right text-right"
												id="finalizedBugGenBodyExp${count}"
												path="bugprojExpBeanList[${count}].finalizedBugGenBody"
												readonly="true"></form:input></td>
										<td><c:if test="${!viewMode}">
												<button title="Add"
													class="btn btn-success btn-sm addButtonExp"
													id="addButtonExp${count}">
													<i class="fa fa-plus-circle"></i>
												</button>
												<button title="Delete"
													class="btn btn-danger btn-sm delButtonExp"
													id="delButtonExp${count}">
													<i class="fa fa-trash-o"></i>
												</button>
											</c:if></td>
									</tr>
								</c:if>

								<c:if test="${MODE_DATA == 'EDIT'}">
									<tr>
										<th colspan="1" class="text-center" scope="col" width="300"><spring:message
												code="bill.budget.heads" text="Budget Heads" /><span
											class="mand">*</span></th>
										<th colspan="1" id="currentYear" class="text-center"
											scope="col"><spring:message
												code="account.budget.estimate.current.budget"
												text="Current Year Budget" /></th>
										<th colspan="3" scope="col" class="text-center">Budget
											Estimates For The Next Year</th>
									</tr>
									<tr>

										<th class="text-center" scope="col"><span class="small"><span
												class="mand"></span></span></th>
										<th class="text-center" scope="col"><span class="small1"></span></th>
										<th class="text-center" scope="col"><span class="small">
										</span><span class="small"><br>
											<spring:message code="account.budget.ulb.estimate"
													text="ULB Estimates for Next Year" /></span><span class="mand">*</span></th>
										<th class="text-center" scope="col"><span class="small"></span><span
											class="small"><spring:message
													code="account.budget.approval"
													text="Approval Budget (Standing Committee)" /></span></th>
										<th class="text-center" scope="col"><span class="small"><span
												class="small1"></span><br>
											<spring:message code="account.budget.finalize"
													text="Finalized Budget (General Body)" /></span></th>
									</tr>
									<tr>

										<td style="width: 300px;"><form:select
												path="bugprojExpBeanList[${count}].prExpBudgetCode"
												cssClass="form-control mandColorClass chosen-select-no-results"
												id="prExpBudgetCode${count}"
												onchange="getOrgBalAmountExp(${count})">
												<form:option value="">
													<spring:message code="" text="Select Budget Heads" />
												</form:option>
												<c:forEach items="${accountBudgetCodeAllocationExpMap}"
													varStatus="status" var="sacItem">
													<form:option value="${sacItem.key}" code="${sacItem.key}">${sacItem.value} </form:option>
												</c:forEach>
											</form:select></td>

										<td style="width: 100px;"><form:input
												cssClass="  form-control text-right text-right"
												id="orginalEstamtExp${count}"
												path="bugprojExpBeanList[${count}].orginalEstamt"
												readonly="true"></form:input></td>
										<td style="width: 100px;"><form:input
												cssClass="  form-control mandColorClass text-right text-right"
												id="estimateForNextyearEditExp${count}"
												path="bugprojExpBeanList[${count}].estimateForNextyear"
												onkeypress="return hasAmount(event, this, 13, 2)"
												onkeyup="enteredAmountDynamicallyGeneratedAll(this);"
												onchange="getAmountFormatInStatic('estimateForNextyearEditExp0')"></form:input></td>
										<td style="width: 100px;"><form:input
												cssClass="  form-control text-right text-right"
												id="apprBugStandComEditExp${count}"
												path="bugprojExpBeanList[${count}].apprBugStandCom"
												readonly="true"></form:input></td>
										<td style="width: 100px;"><form:input
												cssClass="  form-control text-right text-right"
												id="finalizedBugGenBodyEditExp${count}"
												path="bugprojExpBeanList[${count}].finalizedBugGenBody"
												readonly="true"></form:input></td>
									</tr>
								</c:if>

							</table>
						</div>
					</div>

				</li>
			</ul>

			<input type="hidden" id="count" value="0" />

			<div class="text-center padding-top-10">
				<c:if test="${MODE_DATA == 'create'}">
					<input type="button" id="saveBtn" class="btn btn-success"
						onclick="saveLeveledData(this)" value="Save"> </input>
					<button type="Reset" class="btn btn-warning createData">
						<spring:message code="account.btn.reset" text="Reset" />
					</button>
				</c:if>
				<c:if test="${MODE_DATA == 'EDIT'}">
					<input type="button" id="saveBtn" class="btn btn-success"
						onclick="saveLeveledData(this)" value="Save"> </input>
				</c:if>
				<spring:url var="cancelButtonURL"
					value="AccountBudgetEstimationPreparation.html" />
				<a role="button" class="btn btn-danger" href="${cancelButtonURL}"><spring:message
						code="account.bankmaster.back" text="Back" /></a>
			</div>

		</form:form>

	</div>

</div>
<script type="text/javascript">
$(document).ready(function() {
	
	
	if($('#hiddenFinYear').val()) 
	$('#faYearid').val($('#hiddenFinYear').val())
	
	var id=$('#index').val();	
	var estimateForNextyear = $("#estimateForNextyear"+id).val("");
	var apprBugStandCom = $("#apprBugStandCom"+id).val("");
	var	finalizedBugGenBody = $("#finalizedBugGenBody"+id).val("");
	
	var estimateForNextyearExp = $("#estimateForNextyearExp"+id).val("");
	var apprBugStandComExp = $("#apprBugStandComExp"+id).val("");
	var	finalizedBugGenBodyExp = $("#finalizedBugGenBodyExp"+id).val("");
	
	});
	
</script>

<c:if test="${tbAcBudgetEstimationPreparation.hasError =='true'}">

</c:if>

