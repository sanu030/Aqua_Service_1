<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/file-upload.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/water/noDuesChargesCalculator.js"></script>

<script>
$(document).ready(function() {
		var cntConnection = $('#tbl1 tr').length-1;
	$("#addESC").click(function(){
			 var count=cntConnection-1;
			/*	if($('#consumerNo'+count).val()!='')
			{*/
			 var row= 
				    '<td><input type="text" class="form-control" name="" id="SrNo'+cntConnection+'" value="'+cntConnection+'" readonly="true"></input></td>'
				    +'<td>'
					+ '<c:set var="baseLookupCode" value="DOP" />'
					+ '<select name="escDTO['+cntConnection+'].descOfPlan" id="descOfPlan'+cntConnection+'" class="form-control" >'
					+ '<option value="0">'
					+ "Select"
					+ '</option>'
					+ '	<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">'
					+ '	<option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}" >${lookUp.lookUpDesc}</option> '
					+ '</c:forEach>'
					+ '</select>'
					+ '</td>'+
				    '<td><input type="text" class="form-control datepicker" name="escDTO['+cntConnection+'].dateOfApprv" id="adteapp'+cntConnection+'"  readonly="true"  onchange="getESCRate('+cntConnection+');"></input></td>'+
				    '<td><input type="text" class="form-control buaAreaClass" name="escDTO['+cntConnection+'].buaArea" id="buaA'+cntConnection+'" onchange="getTotalBuaAndBase('+cntConnection+');"></input></td>'+
				    '<td><input type="text" class="form-control basementClass" name="escDTO['+cntConnection+'].basementArea" id="baseA'+cntConnection+'" onchange="getTotalBuaAndBase('+cntConnection+');"></input></td>'+
				    '<td><input type="text" class="form-control" name="escDTO['+cntConnection+'].buaPlusBasement" id="bpbA'+cntConnection+'" readonly="true"></input></td>'+
				    '<td><input type="text" class="form-control coverClass" name="escDTO['+cntConnection+'].coveredArea" id="covA'+cntConnection+'" onchange="getTotalBuaAndBase('+cntConnection+');"></input></td>'+
				    '<td><input type="text" class="form-control additionalClass" name="escDTO['+cntConnection+'].additionalArea" id="addA'+cntConnection+'" onchange="getTotalAdditionalArea('+cntConnection+');"></input></td>'+
				    '<td><input type="text" class="form-control has2Decimal" name="escDTO['+cntConnection+'].escRate" id="escRate'+cntConnection+'" readonly="true"></input></td>'+
				    '<td><input type="text" class="form-control amtPayableClass" name="escDTO['+cntConnection+'].amountPayable" id="amtPay'+cntConnection+'" readonly="true"></input></td>'+
				    '<td><input type="text" class="form-control" name="escDTO['+cntConnection+'].receiptNo" maxlength="15" id="receipt'+cntConnection+'" onblur="getReceiptData('+cntConnection+',"esc")"></input></td>'+
				    '<td><input type="text" class="form-control paymenMadeClass" name="escDTO['+cntConnection+'].paymentMade" id="payMode'+cntConnection+'" readonly="true"></input></td>'+
				   '<td><input  type="text" class="form-control" name="escDTO['+cntConnection+'].paymentDate"  id="payDate'+cntConnection+'" readonly="true"></input></td>'+
				   '<td><input  type="text" class="form-control payableBalanceClass" name="escDTO['+cntConnection+'].paymentBalance"  id="payBal'+cntConnection+'" readonly="true"></input></td>'+
				   '<td><input  type="text" class="form-control" name="escDTO['+cntConnection+'].comments" maxlength="150" id="comment'+cntConnection+'"></input></td>';
			  $('#tbl1 tr').last().before('<tr id="row'+cntConnection+'" class="appendableClass">'+row+'<td><a data-toggle="tooltip" data-placement="top" title="" class="btn btn-danger btn-sm"  id="deleteConnection" onclick="removeConnection('+cntConnection+')"><i class="fa fa-trash"></i></a></td></tr>');
			  cntConnection++;
				reorderConnection();
         /* }
			else
				{
				showErrormsgboxTitle("Old Connection No. Should not be empty before adding new Row");
				}*/
				  $(".datepicker").datepicker("destroy");
					$(".datepicker").datepicker({
				 		dateFormat: 'dd/mm/yy', 
						changeMonth: true,
						changeYear: true,
						maxDate: '-0d',
						yearRange: "-100:-0"
					});
	});
});

function viewProcess(processName) {
	var requestData = {};
	var URL = 'NoDuesBillGeneration.html?' + processName;
	var ajaxResponse = __doAjaxRequest(URL, 'POST', requestData, false);
	openPopupWithResponse(ajaxResponse);

}

</script>
<style>
@media print {
	@page {
		size: A4 landscape;
		margin: 0.5cm;
	}
	#left_menu {
		display: none;
	}
	.topbar {
		display: none;
	}
	#wrapper.enlarged .content-page {
		margin-left: 0px;
	}
	.content-page {
		margin-left: 280px;
		position: relative;
		padding-top: 0px;
	}
	footer {
		display: none;
	}
	#buttDiv {
		display: none;
	}
}
</style>
<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>No Dues Charges Calculator</h2>
			<apptags:helpDoc url="ProcessThree.html"></apptags:helpDoc>
		</div>
		<div class="widget-content padding">
			<div class="mand-label clearfix">
				<span><spring:message code="water.fieldwith" /> <i class="text-red-1">*</i> <spring:message code="water.ismandtry" /> </span>
			</div>
			<form:form action="NoDuesChargesCalculator.html" class="form-horizontal form" name="NoDuesChargesCalculator" id="NoDuesChargesCalculator">
				<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv" style="display: none;"></div>
				<jsp:include page="/jsp/tiles/validationerror.jsp" />
				<c:if test="${command.processLevelVisible eq 'NoDuesChargesCalculator' }">
				<button type="button" class="btn btn btn-primary" onclick="viewApplication()" id="submitdiv">
					<spring:message code="" text="Applicant Request Data" />
				</button>
				<a href="#" onclick="viewProcess('noDuesUploadSiteMap')"><input type="button" class="btn btn btn-info" value="<spring:message code="" text="Upload Site Map"/>" /></a>
				<a href="#" onclick="viewProcess('msRemarkView')"><input type="button" class="btn btn btn-info" value="<spring:message code="" text="MS Rermark"/>" /></a>
				<a href="#" onclick="viewProcess('hcBillingView')"><input type="button" class="btn btn btn-info" value="<spring:message code="" text="HC Billing"/>" /></a>
				</c:if>
				<div class="padding-top-20" id="viewPro3Div"></div>
				<div id="Pro3Div">


					<input type="hidden" id="appId" value="${command.noDuesDto.applicationId}" /> <input type="hidden" id="taskId" value="${command.workflowActionDto.taskId}" /> <input type="hidden" id="serviceId" value="${command.serviceId}" /> <input type="hidden" id="escOrEwc" value="${command.escOrEwc}" />


					<div id="paymentDetails">
						<h4>Details Of Payment</h4>
						<div class="form-group">
							<div>
								<div class="radio col-sm-4">
									<label class="radio-inline margin-top-15 escDiv"> <form:radiobutton class="escewcDiv" path="escOrEwc" value="ESC" id="escDiv" disabled="${command.viewMode eq 'Y' ? true : false }" /> ESC
									</label> <label class="radio-inline margin-top-15 ewcDiv"> <form:radiobutton class="escewcDiv" path="escOrEwc" value="EWC" id="ewcDiv" disabled="${command.viewMode eq 'Y' ? true : false }" />EWC+ESC
									</label>
								</div>
							</div>
						</div>

						<div id="ESCForm">
							<div class="form-group">
								<label for="" class="col-sm-2 control-label">B.P. / SRA / Plan Authority Approval No.</label>
								<div class="col-sm-4">
									<form:input path="escDTO[0].planAuthorityNo" class="form-control" maxlength="30" disabled="${command.viewMode eq 'Y' ? true : false }" />
								</div>
							</div>



							<table class="table table-bordered table-fixed" id="tbl1" style="table-layout: solid #848484 !important">
								<tr>
									<th colspan="3"></th>
									<th colspan="4" class="text-center">ELIGIBLE AREA FOR ESC</th>
									<th colspan="9"></th>
								</tr>
								<tr>
									<th class="text-center" width="2%">Sr. No.</th>
									<th class="text-center" width="5%">Description Of Plan</th>
									<th class="text-center" width="7%">Date Of Approval<br />(DD/MM/YYYY)
									</th>
									<th class="text-center" width="5%">BUA (Including Fungible Area) As Per Annexure 'A'</th>
									<th class="text-center" width="5%">Basement Area In Sq.Mts</th>
									<th class="text-center" width="5%">Total BUA + Basement Area</th>
									<th class="text-center" width="5%">Covered Area In Sq.Mts (Excluding Basement Area)</th>
									<th class="text-center" width="5%">Additional Area Compared To Last Approval In Sq. Mts</th>
									<th class="text-center" width="5%">ESC Rate</th>
									<th class="text-center" width="5%">Amount Payable At The Time Of Approval</th>
									<th class="text-center" width="8%">Receipt No.</th>
									<th class="text-center" width="5%">Payment Made</th>
									<th class="text-center" width="7%">Payment Date</th>
									<th class="text-center" width="5%">Payment Balance</th>
									<th class="text-center" width="5%">Comments</th>
									<th class="text-center" width="2%"><a data-toggle="tooltip" data-placement="top" title="" class="btn btn-blue-2 btn-sm" data-original-title="<spring:message code="water.add"/>" id="addESC"><i class="fa fa-plus"></i></a></th>
								</tr>

								<c:choose>
									<c:when test="${command.escDTO eq null || empty command.escDTO}">
										<tr id="row0" class="appendableClass">
											<td><form:input class="form-control" value="1" id="SrNo0" path="" readonly="true" /></td>

											<td><c:set var="baseLookupCode" value="DOP" /> <apptags:lookupField items="${command.getLevelData(baseLookupCode)}" path="escDTO[0].descOfPlan" cssClass="form-control" hasChildLookup="false" hasId="true" showAll="false" selectOptionLabelCode="select" isMandatory="true" hasTableForm="true" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>

											<td><form:input class="form-control datepicker" path="escDTO[0].dateOfApprv" id="adteapp0" onblur="getESCRate('0');" readonly="true" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>

											<td><form:input path="escDTO[0].buaArea" class="form-control buaAreaClass has2Decimal" type="text" id="buaA0" onblur="getTotalBuaAndBase('0');" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>

											<td><form:input path="escDTO[0].basementArea" class="form-control basementClass has2Decimal" type="text" id="baseA0" onblur="getTotalBuaAndBase('0');" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>

											<td><form:input path="escDTO[0].buaPlusBasement" class="form-control has2Decimal" type="text" id="bpbA0" readonly="true" /></td>

											<td><form:input path="escDTO[0].coveredArea" class="form-control coverClass" type="text" id="covA0" onblur="getTotalBuaAndBase('0');" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>

											<td><form:input path="escDTO[0].additionalArea" class="form-control additionalClass has2Decimal" type="text" id="addA0" onblur="getTotalBuaAndBase('0');" readonly="true" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>

											<td><form:input path="escDTO[0].escRate" class="form-control has2Decimal" type="text" id="escRate0" readonly="true" /></td>

											<td><form:input path="escDTO[0].amountPayable" class="form-control amtPayableClass" type="text" id="amtPay0" readonly="true" /></td>

											<td><form:input path="escDTO[0].receiptNo" class="form-control" onblur="getReceiptData('0','esc')" type="text" id="receipt0" maxlength="30" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>

											<td><form:input path="escDTO[0].paymentMade" class="form-control paymenMadeClass hasNumber" type="text" id="payMode0" readonly="true" /></td>

											<td><form:input class="form-control" id="payDate0" path="escDTO[0].paymentDate" readonly="true" /></td>

											<td><form:input class="form-control payableBalanceClass hasNumber" type="text" path="escDTO[0].paymentBalance" id="payBal0" readonly="true" /></td>

											<td><form:input path="escDTO[0].comments" class="form-control" style="height:32px;" id="comment0" maxlength="150" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>

											<td style="white-space: nowrap"><a data-toggle="tooltip" data-placement="top" title="" class="btn btn-danger btn-sm" data-original-title="<spring:message code="water.delete"/>" id=deleteConnection onclick="removeConnection(0)"><i class="fa fa-trash"></i></a></td>

											<form:input type="hidden" path="escDTO[0].isDeleted" value="N" id="isDeleted0" />
										</tr>
									</c:when>
									<c:otherwise>
										<c:forEach var="link" varStatus="status" items="${command.escDTO}">

											<tr id="row${status.count-1}" class="appendableClass">
												<td><form:input class="form-control" value="${status.count}" id="SrNo${status.count-1}" path="" readonly="true" /></td>

												<td><c:set var="baseLookupCode" value="DOP" /> <apptags:lookupField items="${command.getLevelData(baseLookupCode)}" path="escDTO[${status.count-1}].descOfPlan" cssClass="form-control" hasChildLookup="false" hasId="true" showAll="false" selectOptionLabelCode="select" isMandatory="true" hasTableForm="true" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>

												<td><form:input class="form-control datepicker" path="escDTO[${status.count-1}].dateOfApprv" id="adteapp${status.count-1}" onblur="getESCRate('${status.count-1}');" readonly="true" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>

												<td><form:input path="escDTO[${status.count-1}].buaArea" class="form-control buaAreaClass has2Decimal" type="text" id="buaA${status.count-1}" onblur="getTotalBuaAndBase('${status.count-1}');" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>

												<td><form:input path="escDTO[${status.count-1}].basementArea" class="form-control basementClass has2Decimal" type="text" id="baseA${status.count-1}" onblur="getTotalBuaAndBase('${status.count-1}');" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>

												<td><form:input path="escDTO[${status.count-1}].buaPlusBasement" class="form-control has2Decimal" type="text" id="bpbA${status.count-1}" readonly="true" /></td>

												<td><form:input path="escDTO[${status.count-1}].coveredArea" class="form-control coverClass has2Decimal" type="text" id="covA${status.count-1}" onblur="getTotalBuaAndBase('${status.count-1}');" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>

												<td><form:input path="escDTO[${status.count-1}].additionalArea" class="form-control additionalClass has2Decimal" type="text" id="addA${status.count-1}" onblur="getTotalBuaAndBase('${status.count-1}');" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>

												<td><form:input path="escDTO[${status.count-1}].escRate" class="form-control has2Decimal" type="text" id="escRate${status.count-1}" readonly="true" /></td>

												<td><form:input path="escDTO[${status.count-1}].amountPayable" class="form-control amtPayableClass hasAmount" type="text" id="amtPay${status.count-1}" readonly="true" /></td>

												<td><form:input path="escDTO[${status.count-1}].receiptNo" class="form-control" onblur="getReceiptData('${status.count-1}','esc')" type="text" id="receipt${status.count-1}" maxlength="30" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>

												<td><form:input path="escDTO[${status.count-1}].paymentMade" class="form-control paymenMadeClass" type="text" id="payMode${status.count-1}" readonly="true" /></td>

												<td><form:input class="form-control" id="payDate${status.count-1}" path="escDTO[${status.count-1}].paymentDate" readonly="true" /></td>

												<td><form:input class="form-control payableBalanceClass" type="text" path="escDTO[${status.count-1}].paymentBalance" id="payBal${status.count-1}" readonly="true" /></td>

												<td><form:input path="escDTO[${status.count-1}].comments" class="form-control" style="height:32px;" id="comment${status.count-1}" maxlength="150" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>

												<td style="white-space: nowrap"><a data-toggle="tooltip" data-placement="top" title="" class="btn btn-danger btn-sm" data-original-title="<spring:message code="water.delete"/>" id=deleteConnection onclick="removeConnection(${status.count-1})"><i class="fa fa-trash"></i></a></td>

												<form:input type="hidden" path="escDTO[${status.count-1}].isDeleted" value="N" id="isDeleted${status.count-1}" />
											</tr>



										</c:forEach>
									</c:otherwise>
								</c:choose>

								<tr>
									<th colspan="3" class="text-center">Total</th>
									<td><form:input path="totalAreaDTO.totalBuaArea" class="form-control" type="text" id="totalBUA" readonly="true" /></td>
									<td><form:input path="totalAreaDTO.totalBasementArea" class="form-control" type="text" id="totalBase" readonly="true" /></td>
									<td><form:input path="totalAreaDTO.totalBuaPlusBasement" class="form-control" type="text" id="totalBuaPBase" readonly="true" /></td>
									<td><form:input path="totalAreaDTO.totalCoveredArea" class="form-control" type="text" id="totalCovArea" readonly="true" /></td>
									<td><form:input path="totalAreaDTO.totalAdditionalArea" class="form-control" type="text" id="totalAddArea" readonly="true" /></td>
									<td></td>
									<td><form:input path="totalAreaDTO.totalAmountPayable" class="form-control" type="text" id="totalPayable" readonly="true" /></td>
									<td></td>
									<td><form:input path="totalAreaDTO.totalPaymentMade" class="form-control" type="text" id="totalPayMade" readonly="true" /></td>
									<td></td>
									<td><form:input path="totalAreaDTO.totalPaymentBalance" class="form-control" type="text" id="totalPayBal" readonly="true" /></td>
									<td></td>
									<td></td>
								</tr>
							</table>

						</div>




						<div id="ESCEWCForm">
							<table class="table table-bordered table-fixed">
								<thead>
									<tr>
										<th colspan="4" class="text-center">Details Of Connection Given For Construction Purpose</th>
									</tr>
									<tr>
										<th width="25%" class="text-center">Granting Of Water Connection<span class="mand">(DD/MM/YYYY)</span>
										</th>
										<th width="25%" class="text-center">Free Block Period Upto</th>
										<th width="40%" class="text-center">Date Of Cutting Of Construction Connection If Applicable/ If Not Then, As On Date Considered For Calculation Of Additional Block Period<span class="mand">(DD/MM/YYYY)</span>
										</th>
										<th width="10%" class="text-center">Additional Block Period In Years</th>
									</tr>
								</thead>
								<tbody>
									<tr>
									<tr>
										<td><div class="input-group">
												<form:input path="blockPeriodDTO.grantWaterCon" class="form-control datepicker" id="grantWaterCon" onblur="getBlockUpTo()" readonly="true" />
												<label class="input-group-addon" for="trasaction-date-icon30"><i class="fa fa-calendar"></i> </label>
											</div></td>
										<td>
											<div class="input-group">
												<form:input class="form-control" path="blockPeriodDTO.blockUpto" readonly="true" id="blockUpto" />
												<label class="input-group-addon" for="trasaction-date-icon30"><i class="fa fa-calendar"></i> </label>
											</div>
										</td>
										<td><div class="input-group">
												<form:input path="blockPeriodDTO.cuttingConsttuct" class="form-control datepicker" type="text" readonly="true" id="cuttingConsttuct" onblur="getBlockPeriodYears()" />
												<label class="input-group-addon" for="trasaction-date-icon30"><i class="fa fa-calendar"></i> </label>
											</div></td>
										<td><form:input class="form-control" path="blockPeriodDTO.blockInYears" id="blockInYears" readonly="true" /></td>

									</tr>
								</tbody>
							</table>
							<br />
							<table class="table table-bordered table-fixed">
								<tr>
									<th colspan="7" class="text-center">LD Charges If Any For The Period Exceeding Block Period</th>
								</tr>
								<tr>
									<th class="text-center">Const. Conn. Status Upto</th>
									<th class="text-center">LD Conn. From Date</th>
									<th class="text-center">LD Conn. Upto Date</th>
									<th class="text-center">Months Of LD Conn.</th>
									<th class="text-center" width="14%">Connection Diameter</th>
									<th class="text-center">LD Monthly Charges</th>
									<th class="text-center">LD Total Charges</th>
								</tr>
								<tr>
									<td><div class="input-group">
											<form:input path="blockPeriodDTO.conStatusUpto" class="form-control" id="conStatusUpto" readonly="true" />
											<label class="input-group-addon" for="trasaction-date-icon30"><i class="fa fa-calendar"></i> </label>
										</div></td>
									<td><div class="input-group">
											<form:input path="blockPeriodDTO.ldFromDate" class="form-control" id="ldFromDate" readonly="true" />
											<label class="input-group-addon" for="trasaction-date-icon30"><i class="fa fa-calendar"></i> </label>
										</div></td>
									<td><div class="input-group">
											<form:input path="blockPeriodDTO.ldUptoDate" class="form-control" id="ldUptoDate" readonly="true" />
											<label class="input-group-addon" for="trasaction-date-icon30"><i class="fa fa-calendar"></i> </label>
										</div></td>
									<td><form:input path="blockPeriodDTO.monthsLdCon" class="form-control" id="monthsLdCon" readonly="true" /></td>
									<td><c:set var="baseLookupCode" value="CSZ" /> <apptags:lookupField items="${command.getLevelData(baseLookupCode)}" path="blockPeriodDTO.conDiameter" cssClass="form-control" hasChildLookup="false" hasId="true" showAll="false" hasTableForm="true" selectOptionLabelCode="select" isMandatory="true" changeHandler="fetchRateAndCalculateAmount();" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>
									<td><form:input path="blockPeriodDTO.monthlyCharge" class="form-control" id="monthlyCharge" readonly="true" /></td>
									<td><form:input path="blockPeriodDTO.ldTotalCharge" class="form-control" id="ldTotalCharge" readonly="true" /></td>
								</tr>
								</tbody>
							</table>

							<div>
								<label class=" col-sm-8 text-red text-bold text-small" for=""><spring:message code="water.note3" text="NOTE : Additional Block Period for Amended Area up to Cut Off Date/Till Date if applicable shall be entered manually." /></label>
							</div>

							<br />
							<table class="table table-bordered table-fixed" id="tbl2" style="table-layout: solid #848484 !important">
								<tr>
									<th colspan="3"></th>
									<th colspan="8" class="text-center">Eligible Area For ESC & EWC In Sq. Mtr.</th>
									<th colspan="10"></th>
								</tr>
								<tr>
									<th class="text-center" width="1%">Sr. No.</th>
									<th class="text-center" width="4%">Description Of Plan</th>
									<th class="text-center" width="7%">Date Of Approval<br />(DD/MM/YYYY)
									</th>
									<th class="text-center" width="5%">User</th>
									<th class="text-center" width="5%">BUA Including Fungible Area Reflected In Proforma A</th>
									<th class="text-center" width="5%">Basement Area</th>
									<th class="text-center" width="5%">Covered Area (For Approvals On Or After DT. 01-04-15)</th>
									<th class="text-center" width="5%">Area Eligible For Levy Of EWC+ESC In Sq. Mts.</th>
									<th class="text-center" width="5%">EWC Rate</th>
									<th class="text-center" width="5%">ESC Rate</th>
									<th class="text-center" width="5%">Amount Payable Towards EWC</th>
									<th class="text-center" width="5%">Amount Payable Towards ESC</th>
									<th class="text-center" width="5%">Addition Block Period In Years</th>
									<th class="text-center" width="5%">EWC Charges For Additional Block Period Till Connection Is Cut Off</th>
									<th class="text-center" width="5%">ESC Charges For Additional Block Period Till Connection Is Cut Off</th>
									<th class="text-center" width="8%">Receipt No.</th>
									<th class="text-center" width="5%">Payment Made</th>

									<th class="text-center" width="7%">Payment Date</th>
									<th class="text-center" width="5%">Payment Balance</th>
									<th class="text-center" width="5%">Comments</th>
									<th class="text-center" width="1%"><a data-toggle="tooltip" data-placement="top" title="" class="btn btn-blue-2 btn-sm" data-original-title="<spring:message code="water.add"/>" id="addEscEwc"><i class="fa fa-plus"></i></a></th>
								</tr>

								<c:choose>
									<c:when test="${command.escEwcDTO eq null || empty command.escEwcDTO}">

										<tr class="residential">
											<td class="text-center" rowspan="3" style="padding-top: 48px;"><form:input path="" value="1" class="form-control" id="srNoEWC0" readonly="true" /></td>
											<td rowspan="3" style="padding-top: 45px;"><c:set var="baseLookupCode" value="DOP" /> <apptags:lookupField items="${command.getLevelData(baseLookupCode)}" path="escEwcDTO[0].descOfPlan" cssClass="form-control changeParameterClass " hasChildLookup="false" hasId="true" showAll="false" hasTableForm="true" selectOptionLabelCode="select" isMandatory="true" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>
											<td rowspan="3" style="padding-top: 45px;"><form:input path="escEwcDTO[0].dateOfApprv" readonly="true" class="form-control datepickerEWC" id="adteappEWC0" onblur="getTotalBuaAndBaseEWC('0');" /></td>
											<th>Residential</th>
											<td><form:input path="escEwcDTO[0].resBuaArea" class="form-control buaEWCAreaClass has2Decimal" id="resbuaAEwc0" onblur="getTotalBuaAndBaseEWC('0','res');" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>
											<td><form:input path="escEwcDTO[0].resBasementArea" class="form-control baseEWCmentClass has2Decimal" id="resbaseAEwc0" onblur="getTotalBuaAndBaseEWC('0','res');" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>
											<td><form:input path="escEwcDTO[0].resCoveredArea" class="form-control coverEWCClass has2Decimal" id="rescovAEwc0" onblur="getTotalBuaAndBaseEWC('0','res');" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>
											<td><form:input path="escEwcDTO[0].resEligibleArea" class="form-control ewcEligibleArea  has2Decimal" id="reseligibleAreaEwc0" readonly="true" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>
											<td><form:input path="escEwcDTO[0].resEwcRate" class="form-control resEwcRate  has2Decimal" id="resresEwcRate0" readonly="true" /></td>
											<td><form:input path="escEwcDTO[0].escRate" class="form-control escRate  has2Decimal" id="resescEwcRate0" readonly="true" /></td>
											<td><form:input path="escEwcDTO[0].resEwcAmountPayable" class="form-control ewcAmountPayable  hasNumber" id="resewcAmountPayable0" readonly="true" /></td>
											<td><form:input path="escEwcDTO[0].resEscAmountPayable" class="form-control escAmountPayable  hasNumber" id="resescAmountPayable0" readonly="true" /></td>
											<td rowspan="3" style="padding-top: 45px;"><form:input path="escEwcDTO[0].blockPeriodYear" class="form-control  hasNumber" id="blockYear0" disabled="${command.viewMode eq 'Y' ? true : false }" onblur="getBlockPeriodAmnt('0')" /></td>
											<td rowspan="3" style="padding-top: 45px;"><form:input path="escEwcDTO[0].ewcChargesCutOff" class="form-control  hasNumber" id="ewcCutOff0" disabled="${command.viewMode eq 'Y' ? true : false }" readonly="true" /></td>
											<td rowspan="3" style="padding-top: 45px;"><form:input path="escEwcDTO[0].escChargesCutOff" class="form-control  hasNumber" id="escCutOff0" disabled="${command.viewMode eq 'Y' ? true : false }" readonly="true" /></td>
											<td rowspan="3" style="padding-top: 45px;"><form:input path="escEwcDTO[0].receiptNo" onblur="getReceiptData('0','ewc')" class="form-control" id="receiptEWC0" maxlength="30" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>
											<td rowspan="3" style="padding-top: 45px;"><form:input path="escEwcDTO[0].paymentMade" class="form-control ewcPaymentMade" id="payModeEWC0" readonly="true" /></td>
											<td rowspan="3" style="padding-top: 45px;"><form:input path="escEwcDTO[0].paymentDate" class="form-control" id="payDateEWC0" readonly="true" /></td>
											<td><form:input path="escEwcDTO[0].resPaymentBalance" class="form-control ewcPayBalanceTotal" id="resPaybal0" readonly="true" /></td>
											<td rowspan="3" style="padding-top: 45px;"><form:input path="escEwcDTO[0].comments" class="form-control" id="comment0" maxlength="150" disabled="${command.viewMode eq 'Y' ? true : false }"></form:input></td>
											<td rowspan="3" style="padding-top: 45px;"><a data-toggle="tooltip" data-placement="top" title="" class="btn btn-danger btn-sm" data-original-title="<spring:message code="water.delete"/>" id=deleteEWCConnection onclick="removeEWCConnection(0)"><i class="fa fa-trash"></i></a></td>
											<form:input type="hidden" path="escEwcDTO[0].isDeleted" value="N" id="isDeleted0" />
										</tr>
										<tr class="commercial">
											<th>Commercial</th>
											<td><form:input path="escEwcDTO[0].comBuaArea" class="form-control buaEWCAreaClass" id="combuaAEwc0" onblur="getTotalBuaAndBaseEWC('0','com');" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>
											<td><form:input path="escEwcDTO[0].comBasementArea" class="form-control baseEWCmentClass" id="combaseAEwc0" onblur="getTotalBuaAndBaseEWC('0','com');" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>
											<td><form:input path="escEwcDTO[0].comCoveredArea" class="form-control coverEWCClass" id="comcovAEwc0" onblur="getTotalBuaAndBaseEWC('0','com');" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>
											<td><form:input path="escEwcDTO[0].comEligibleArea" class="form-control ewcEligibleArea" id="comeligibleAreaEwc0" readonly="true" /></td>
											<td><form:input path="escEwcDTO[0].comEwcRate" class="form-control resEwcRate  has2Decimal" id="comresEwcRate0" readonly="true" /></td>
											<td><form:input path="" class="form-control escRate  has2Decimal" id="comescEwcRate0" readonly="true" /></td>
											<td><form:input path="escEwcDTO[0].comEwcAmountPayable" class="form-control ewcAmountPayable" id="comewcAmountPayable0" readonly="true" /></td>
											<td><form:input path="escEwcDTO[0].comEscAmountPayable" class="form-control escAmountPayable" id="comescAmountPayable0" readonly="true" /></td>

											<td><form:input path="escEwcDTO[0].comPaymentBalance" class="form-control ewcPayBalanceTotal" id="comPaybal0" readonly="true" /></td>
										</tr>
										<tr class="totalClass">
											<th>Total</th>
											<td><form:input path="totalEscEwcDTO[0].totalBuaArea" class="form-control totalBuaClasss" id="totalBuaA0" readonly="true" /></td>
											<td><form:input path="totalEscEwcDTO[0].totalBasementArea" class="form-control totalBaseClasss" id="totalBaseA0" readonly="true" /></td>
											<td><form:input path="totalEscEwcDTO[0].totalCoveredArea" class="form-control totalCoverClasss" id="totalCover0" readonly="true" /></td>
											<td><form:input path="totalEscEwcDTO[0].totalBuaPlusBasement" class="form-control totalFligibleClasss" id="totalEligible0" readonly="true" /></td>
											<td></td>
											<td></td>
											<td><form:input path="totalEscEwcDTO[0].totalEwcAmountPayable" class="form-control totalEwcPayClasss" id="totalEwcPay0" readonly="true" /></td>
											<td><form:input path="totalEscEwcDTO[0].totalEscAmountPayable" class="form-control totalEscPAyClasss" id="totalEscPay0" readonly="true" /></td>

											<td><form:input path="totalEscEwcDTO[0].totalPaymentBalance" class="form-control totalPaBlanaceClasss" id="totalPayBal0" readonly="true" /></td>
										</tr>

									</c:when>
									<c:otherwise>
										<c:forEach var="link" varStatus="status" items="${command.escEwcDTO}">


											<tr class="residential">
												<td class="text-center" rowspan="3" style="padding-top: 48px;"><form:input path="" value="${status.count}" class="form-control" id="srNoEWC${status.count-1}" readonly="true" /></td>
												<td rowspan="3" style="padding-top: 45px;"><c:set var="baseLookupCode" value="DOP" /> <apptags:lookupField items="${command.getLevelData(baseLookupCode)}" path="escEwcDTO[${status.count-1}].descOfPlan" cssClass="form-control changeParameterClass " hasChildLookup="false" hasId="true" showAll="false" hasTableForm="true" selectOptionLabelCode="select" isMandatory="true" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>
												<td rowspan="3" style="padding-top: 45px;"><form:input path="escEwcDTO[${status.count-1}].dateOfApprv" class="form-control datepickerEWC" readonly="true" id="adteappEWC${status.count-1}" onblur="getTotalBuaAndBaseEWC('${status.count-1}');" /></td>
												<th>Residential</th>
												<td><form:input path="escEwcDTO[${status.count-1}].resBuaArea" class="form-control buaEWCAreaClass" id="resbuaAEwc${status.count-1}" onblur="getTotalBuaAndBaseEWC('${status.count-1}','res');" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>
												<td><form:input path="escEwcDTO[${status.count-1}].resBasementArea" class="form-control baseEWCmentClass" id="resbaseAEwc${status.count-1}" onblur="getTotalBuaAndBaseEWC('${status.count-1}','res');" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>
												<td><form:input path="escEwcDTO[${status.count-1}].resCoveredArea" class="form-control coverEWCClass" id="rescovAEwc${status.count-1}" onblur="getTotalBuaAndBaseEWC('${status.count-1}','res');" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>
												<td><form:input path="escEwcDTO[${status.count-1}].resEligibleArea" class="form-control ewcEligibleArea" id="reseligibleAreaEwc${status.count-1}" readonly="true" /></td>
												<td><form:input path="escEwcDTO[${status.count-1}].resEwcRate" class="form-control resEwcRate  has2Decimal" id="resresEwcRate${status.count-1}" readonly="true" /></td>
												<td><form:input path="escEwcDTO[${status.count-1}].escRate" class="form-control escRate  has2Decimal" id="resescEwcRate${status.count-1}" readonly="true" /></td>
												<td><form:input path="escEwcDTO[${status.count-1}].resEwcAmountPayable" class="form-control ewcAmountPayable" id="resewcAmountPayable${status.count-1}" readonly="true" /></td>
												<td><form:input path="escEwcDTO[${status.count-1}].resEscAmountPayable" class="form-control escAmountPayable" id="resescAmountPayable${status.count-1}" readonly="true" /></td>
												<td rowspan="3" style="padding-top: 45px;"><form:input path="escEwcDTO[${status.count-1}].blockPeriodYear" class="form-control" id="blockYear${status.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }" onblur="getBlockPeriodAmnt(${status.count-1})" /></td>
												<td rowspan="3" style="padding-top: 45px;"><form:input path="escEwcDTO[${status.count-1}].ewcChargesCutOff" class="form-control" id="ewcCutOff${status.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }" readonly="true" /></td>
												<td rowspan="3" style="padding-top: 45px;"><form:input path="escEwcDTO[${status.count-1}].escChargesCutOff" class="form-control" id="escCutOff${status.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }" readonly="true" /></td>
												<td rowspan="3" style="padding-top: 45px;"><form:input path="escEwcDTO[${status.count-1}].receiptNo" maxlength="30" onblur="getReceiptData('${status.count-1}','ewc')" class="form-control" id="receiptEWC${status.count-1}" /></td>
												<td rowspan="3" style="padding-top: 45px;"><form:input path="escEwcDTO[${status.count-1}].paymentMade" class="form-control ewcPaymentMade" id="payModeEWC${status.count-1}" readonly="true" /></td>
												<td rowspan="3" style="padding-top: 45px;"><form:input path="escEwcDTO[${status.count-1}].paymentDate" class="form-control" id="payDateEWC${status.count-1}" readonly="true" /></td>
												<td><form:input path="escEwcDTO[${status.count-1}].resPaymentBalance" class="form-control ewcPayBalanceTotal" id="resPaybal${status.count-1}" readonly="true" /></td>
												<td rowspan="3" style="padding-top: 45px;"><form:input path="escEwcDTO[${status.count-1}].comments" maxlength="150" class="form-control" id="comment${status.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }"></form:input></td>
												<td rowspan="3" style="padding-top: 45px;"><a data-toggle="tooltip" data-placement="top" title="" class="btn btn-danger btn-sm" data-original-title="<spring:message code="water.delete"/>" id=deleteEWCConnection onclick="removeEWCConnection(${status.count-1})"><i class="fa fa-trash"></i></a></td>
												<form:input type="hidden" path="escEwcDTO[${status.count-1}].isDeleted" value="N" id="isDeleted${status.count-1}" />
											</tr>
											<tr class="commercial">
												<th>Commercial</th>
												<td><form:input path="escEwcDTO[${status.count-1}].comBuaArea" class="form-control buaEWCAreaClass" id="combuaAEwc${status.count-1}" onblur="getTotalBuaAndBaseEWC('${status.count-1}','com');" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>
												<td><form:input path="escEwcDTO[${status.count-1}].comBasementArea" class="form-control baseEWCmentClass" id="combaseAEwc${status.count-1}" onblur="getTotalBuaAndBaseEWC('${status.count-1}','com');" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>
												<td><form:input path="escEwcDTO[${status.count-1}].comCoveredArea" class="form-control coverEWCClass" id="comcovAEwc${status.count-1}" onblur="getTotalBuaAndBaseEWC('${status.count-1}','com');" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>
												<td><form:input path="escEwcDTO[${status.count-1}].comEligibleArea" class="form-control ewcEligibleArea" id="comeligibleAreaEwc${status.count-1}" readonly="true" /></td>
												<td><form:input path="escEwcDTO[${status.count-1}].comEwcAmountPayable" class="form-control ewcAmountPayable" id="comewcAmountPayable${status.count-1}" readonly="true" /></td>
												<td><form:input path="escEwcDTO[${status.count-1}].comEwcRate" class="form-control resEwcRate  has2Decimal" id="comresEwcRate${status.count-1}" readonly="true" /></td>
												<td><form:input path="" class="form-control escRate  has2Decimal" id="comescEwcRate${status.count-1}" readonly="true" /></td>
												<td><form:input path="escEwcDTO[${status.count-1}].comEscAmountPayable" class="form-control escAmountPayable" id="comescAmountPayable${status.count-1}" readonly="true" /></td>
												<td><form:input path="escEwcDTO[${status.count-1}].comPaymentBalance" class="form-control ewcPayBalanceTotal" id="comPaybal${status.count-1}" readonly="true" /></td>
											</tr>
											<tr class="totalClass">
												<th>Total</th>
												<td><form:input path="totalEscEwcDTO[${status.count-1}].totalBuaArea" class="form-control totalBuaClasss" id="totalBuaA${status.count-1}" readonly="true" /></td>
												<td><form:input path="totalEscEwcDTO[${status.count-1}].totalBasementArea" class="form-control totalBaseClasss" id="totalBaseA${status.count-1}" readonly="true" /></td>
												<td><form:input path="totalEscEwcDTO[${status.count-1}].totalCoveredArea" class="form-control totalCoverClasss" id="totalCover${status.count-1}" readonly="true" /></td>
												<td><form:input path="totalEscEwcDTO[${status.count-1}].totalBuaPlusBasement" class="form-control totalFligibleClasss" id="totalEligible${status.count-1}" readonly="true" /></td>
												<td></td>
												<td></td>
												<td><form:input path="totalEscEwcDTO[${status.count-1}].totalEwcAmountPayable" class="form-control totalEwcPayClasss" id="totalEwcPay${status.count-1}" readonly="true" /></td>
												<td><form:input path="totalEscEwcDTO[${status.count-1}].totalEscAmountPayable" class="form-control totalEscPAyClasss" id="totalEscPay${status.count-1}" readonly="true" /></td>
												<td><form:input path="totalEscEwcDTO[${status.count-1}].totalPaymentBalance" class="form-control totalPaBlanaceClasss" id="totalPayBal${status.count-1}" readonly="true" /></td>
											</tr>
										</c:forEach>
									</c:otherwise>
								</c:choose>
								<tr>
									<td colspan="10">Total</td>
									<td><form:input path="totalAreaDTO.totalEwcAmountPayable" class="form-control" id="totalEwcAmountPayable" readonly="true" /></td>
									<td><form:input path="totalAreaDTO.totalEscAmountPayable" class="form-control" id="totalEscAmountPayable" readonly="true" /></td>
									<td colspan="4"></td>
									<td><form:input path="totalAreaDTO.totalEWCPaymentMade" class="form-control" id="totalPaymentMade" readonly="true" /></td>
									<td></td>
									<td><form:input path="totalAreaDTO.totalEWCPaymentBalance" class="form-control" id="totalPaymentBalance" readonly="true" /></td>
									<td colspan="2"></td>
								</tr>
							</table>
							<div class="form-group padding-top-20">
								<label class="col-sm-2 control-label"><spring:message code="" text="Additional EWC Receipt No." /></label>
								<div class="col-sm-2">
									<form:input path="blockPeriodDTO.aewcReceiptNos" class="form-control" onblur="getReceiptDataAdditional('AEWC')" type="text" id="aewcReceiptId" disabled="${command.viewMode eq 'Y' ? true : false }" />
								</div>
								<label class="col-sm-2 control-label"><spring:message code="" text="Receipt Total Amount" /></label>
								<div class="col-sm-2">
									<form:input path="blockPeriodDTO.aewcReceiptAmnt" class="form-control hasNumber" onblur="" type="text" id="aewcRecptAmnt" maxlength="15" disabled="${command.viewMode eq 'Y' ? true : false }" />
								</div>
								<label class="col-sm-2 control-label"><spring:message code="" text="Balanced Additional EWC Amount to be Paid" /></label>
								<div class="col-sm-2">
									<form:input path="blockPeriodDTO.aewcBalAmnt" class="form-control" onblur="" type="text" id="aewcAmount" maxlength="15" readonly="true" />
								</div>
							</div>
							<div class="form-group ">
								<label class="col-sm-2 control-label"><spring:message code="" text="Additional ESC Receipt No." /></label>
								<div class="col-sm-2">
									<form:input path="blockPeriodDTO.aescReceiptNos" class="form-control" onblur="getReceiptDataAdditional('AESC')" type="text" id="aescReceiptId" disabled="${command.viewMode eq 'Y' ? true : false }" />
								</div>
								<label class="col-sm-2 control-label"><spring:message code="" text="Receipt Total Amount" /></label>
								<div class="col-sm-2">
									<form:input path="blockPeriodDTO.aescReceiptAmnt" class="form-control hasNumber" onblur="" type="text" id="aescRecptAmnt" maxlength="15" disabled="${command.viewMode eq 'Y' ? true : false }" />
								</div>
								<label class="col-sm-2 control-label"><spring:message code="" text="Balanced Additional ESC Amount to be Paid" /></label>
								<div class="col-sm-2">
									<form:input path="blockPeriodDTO.aescBalAmnt" class="form-control" onblur="" type="text" id="aescAmount" maxlength="15" readonly="true" />
								</div>
							</div>


						</div>



					</div>


					<br />




					<div id="ProRate">
						<h4>Details Of Pro Rate Charges</h4>
						<div class="form-group">
							<label for="" class="col-sm-2 control-label">Whether property abuts D.P. Road</label>
							<div class="radio col-sm-4">

								<label class="radio-inline margin-top-15"> <form:radiobutton class="dproadClass" path="whetherDPRoad" value="Y" id="DPRoadY" disabled="${command.viewMode eq 'Y' ? true : false }" /> Yes
								</label> <label class="radio-inline margin-top-15"> <form:radiobutton class="dproadClass" path="whetherDPRoad" value="N" id="DPRoadN" disabled="${command.viewMode eq 'Y' ? true : false }" /> No
								</label>
							</div>
						</div>

						<div id="dpRoadDiv">
							<div class="form-group padding-top-20">
								<label for="" class="col-xs-2 control-label">Details Of PRO-RATA Charges Already Paid</label>
								<div class="col-xs-4">
									<form:textarea class="form-control padding-left-10" path="proRataDTO[0].receiptRemark" disabled="${command.viewMode eq 'Y' ? true : false }"></form:textarea>
								</div>
							</div>
							<div>
								<label class=" col-sm-8 text-red text-bold text-small" for=""><spring:message code="water.note1" text="Note 1 : If Pro-rata charges are paid/recovered for part length then balanced length should be enter for calculation of balanced pro-rata charges" /></label>
							</div>
							<div>
								<label class=" col-sm-8 text-red text-bold text-small" for=""><spring:message code="water.note2" text="Note 2 : If Pro-rata charges are not calculated earlier, calculate as per below table for actual length" /></label>
							</div>
							<table class="table table-bordered table-fixed" style="table-layout: solid #848484 !important">
								<tr>
									<th class="text-center" width="1%">Sr. No.</th>
									<th class="text-center" width="11%">Description Of D.P. Road</th>
									<th class="text-center" width="5%">Whether Minimum 150 MmQ W.m. Was Existing Prior To I.O.D. / I.O.A.</th>
									<th class="text-center" width="5%">Party Wants To Lay W.m. Of Required Size & Length</th>
									<th class="text-center" width="5%">Total Length Of Property Abutting D.P. Road (Inclusive Of Both Sides Of Road Falling In Property)</th>
									<th class="text-center" width="5%">Type Of Existing surface of Road</th>
									<th class="text-center" width="5%">Size of Required Water Main</th>
									<th class="text-center" width="5%">Amount Payable To Wards Pro. Rate Charges</th>
									<th class="text-center" width="8%">Receipt No.</th>
									<th class="text-center" width="5%">Amount Paid By Party</th>
									<th class="text-center" width="8%">Date Of Payment</th>
									<th class="text-center" width="5%">Balance Amount To Be Paid</th>
									<th class="text-center" width="5%">Sketch To Be Attached (JPG File, PDF File)</th>
								</tr>
								<c:forEach begin="0" end="4" var="index">
									<tr>
										<td>${index+1}</td>

										<td><form:input path="proRataDTO[${index}].descDpRoad" class="form-control" id="descDpRoad${index}" maxlength="50" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>

										<td><form:select path="proRataDTO[${index}].priorIodIoa" class="form-control" id="priorIodIoa${index}" onblur="showAmountTD(${index})" disabled="${command.viewMode eq 'Y' ? true : false }">
												<form:option value="">Select</form:option>
												<form:option value="Y">Yes</form:option>
												<form:option value="N">No</form:option>
											</form:select></td>
										<td id="layLenthOpt${index}"><form:select path="proRataDTO[${index}].partyLayLength" class="form-control" id="partyLayLength${index}" onblur="showWorkTD(${index})" disabled="${command.viewMode eq 'Y' ? true : false }">
												<form:option value="">Select</form:option>
												<form:option value="Y">Yes</form:option>
												<form:option value="N">No</form:option>
											</form:select></td>
										<td colspan="8" id="BlankOpt${index}"></td>
										<td colspan="3" id="workCompOpt${index}">
											<div class="form-group">
												<label for="" class="col-sm-7 control-label">Whether work completed & certified</label>
												<div class="col-sm-5">
													<form:select path="proRataDTO[${index}].workCompCert" class="form-control" id="workCompCert${index}" onblur="showNoteTD(${index})" disabled="${command.viewMode eq 'Y' ? true : false }">
														<form:option value="">Select</form:option>
														<form:option value="Y">Yes</form:option>
														<form:option value="N">No</form:option>
													</form:select>
												</div>
											</div>
										</td>
										<td colspan="4" id="NoteOpt${index}">
											<div class="form-group">
												<label for="" class="col-sm-2 control-label">Note</label>
												<div class="col-sm-10">
													<form:input path="proRataDTO[${index}].roadNote" class="form-control" id="roadNote${index}" maxlength="100" disabled="${command.viewMode eq 'Y' ? true : false }" />
												</div>
											</div>
										</td>
										<td colspan="4" id="ConditionOpt${index}"><form:input path="proRataDTO[${index}].condnMsg" class="form-control" readonly="true" id="condnMsg${index}" value="P-Form that water main will be laid / tested & got certified by EEWW(P&R) & ward." disabled="${command.viewMode eq 'Y' ? true : false }" /></td>

										<td id="legthOption${index}"><form:input path="proRataDTO[${index}].lengthOfRoad" class="form-control hasDecimal" id="lengthOfRoad${index}" onblur="getProRataRate(${index});" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>
										<td colspan="1" id="surRoad${index}"><c:set var="baseLookupCode" value="RDT" /> <form:select path="proRataDTO[${index}].roadType" cssClass="form-control " id="surRoadType${index}" disabled="${command.viewMode eq 'Y' ? true : false }">
												<form:option value="0">
													<spring:message code="" text="select" />
												</form:option>
												<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookup">
													<form:option value="${lookup.lookUpCode}">${lookup.lookUpDesc}</form:option>
												</c:forEach>
											</form:select></td>
										<td colspan="1" id="sizeWaterMain${index}"><c:set var="baseLookupCode" value="SWM" /> <form:select path="proRataDTO[${index}].sizeWaterMain" cssClass="form-control" id="sizeWM${index}" disabled="${command.viewMode eq 'Y' ? true : false }">
												<form:option value="0">
													<spring:message code="" text="select" />
												</form:option>
												<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookup">
													<form:option value="${lookup.lookUpCode}">${lookup.lookUpDesc}</form:option>
												</c:forEach>
											</form:select></td>
										<td id="AmountOPt${index}"><form:input path="proRataDTO[${index}].proRataAmountPayable" class="form-control" readonly="true" id="proRataAmountPayable${index}" /></td>

										<td id="ReceiptOpt${index}"><form:input path="proRataDTO[${index}].receiptNo" class="form-control" id="receiptNoPRO${index}" maxlength="30" onblur="getReceiptData(${index},'pro');" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>

										<td id="AmountPaidOpt${index}"><form:input path="proRataDTO[${index}].amountPaid" class="form-control" readonly="true" id="amountPaidPro${index}" /></td>

										<td id="PayDateOpt${index}"><form:input path="proRataDTO[${index}].paymentDate" class="form-control" readonly="true" id="paymentDatePro${index}" /></td>

										<td id="BalanceOpt${index}"><form:input path="proRataDTO[${index}].balanceAmount" class="form-control proRataBalanceClass" readonly="true" id="balanceAmountPro${index}" /></td>

										<td id="fileUploadOpt${index}"><apptags:formField fieldType="7" labelCode="" hasId="true" fieldPath="proRataDTO[${index}].fileName" isMandatory="false" showFileNameHTMLId="true" fileSize="BND_COMMOM_MAX_SIZE" maxFileCount="CHECK_LIST_MAX_COUNT" validnFunction="CHECK_LIST_VALIDATION_EXTENSION" currentCount="${index+1}" isDisabled="${command.viewMode eq 'Y' ? true : false }" /></td>
									</tr>
								</c:forEach>
								<tr>
									<th colspan="11" class="text-center">Total</th>
									<td><form:input path="proRataTotalBalance" class="form-control" id="proRataTotal" readonly="true" /></td>
									<th></th>
								</tr>
							</table>
						</div>

					</div>

					<jsp:include page="/jsp/water/FraudulentAndMisuse.jsp"></jsp:include>

					<div id="meterCutOff">
						<h4>For Meter Connection: Cut off Charges & Meter Removing Charges :</h4>
					</div>
					<table class="table table-bordered table-fixed" id="tbl_meterCutOff" style="table-layout: solid #848484 !important">
						<thead>
							<tr>
								<th class="text-center" width="5%">Sr No</th>
								<th class="text-center" width="5%">CCN Number</th>
								<th class="text-center" width="5%">Connection Cutting Charges</th>
								<th class="text-center" width="5%">Meter Removing Charges</th>
								<th class="text-center" width="2%"><a data-placement="top" title="Add" class="btn btn-blue-2 btn-sm" data-original-title="<spring:message code="water.add"/>" id="addMeter" onclick="addTableRow('tbl_meterCutOff',false)"><i class="fa fa-plus"></i></a></th>
							</tr>
						</thead>
						<tbody>
							<c:choose>
								<c:when test="${empty command.cutOffDetailsDTO.meterCutOffDetails}">
									<tr id="meter0">
										<td><form:input class="form-control" value="1" type="text" id="meterSrNo0" path="" readonly="true" /></td>
										<td><form:input path="cutOffDetailsDTO.meterCutOffDetails[0].ccnNo" class="form-control text-center" type="text" id="ccnNo0" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>
										<td><form:input path="cutOffDetailsDTO.meterCutOffDetails[0].cutCharge" class="form-control text-center hasDecimal" type="text" id="cutCharge0" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>
										<td><form:input path="cutOffDetailsDTO.meterCutOffDetails[0].mtrRemovalChrge" class="form-control text-center hasDecimal" type="text" id="mtrRemovalChrge0" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>
										<td class="text-center" style="white-space: nowrap"><a data-placement="top" title="Delete" class="btn btn-danger btn-sm" data-original-title="<spring:message code="water.delete"/>" id=deleteConnection onclick="deleteEntry('tbl_meterCutOff',$(this),'sequence0')"><i class="fa fa-trash"></i></a></td>

									</tr>

								</c:when>
								<c:otherwise>
									<c:forEach var="link" varStatus="status" items="${command.cutOffDetailsDTO.meterCutOffDetails}">
										<tr id="meter${status.count-1}">
											<td><form:input class="form-control" value="${status.count}" type="text" id="meterSrNo${status.count-1}" path="" readonly="true" /></td>
											<td><form:input path="cutOffDetailsDTO.meterCutOffDetails[${status.count-1}].ccnNo" class="form-control text-center" type="text" id="ccnNo${status.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>
											<td><form:input path="cutOffDetailsDTO.meterCutOffDetails[${status.count-1}].cutCharge" class="form-control text-center hasDecimal" type="text" id="cutCharge${status.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>
											<td><form:input path="cutOffDetailsDTO.meterCutOffDetails[${status.count-1}].mtrRemovalChrge" class="form-control text-center hasDecimal" type="text" id="mtrRemovalChrge${status.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>
											<td class="text-center" style="white-space: nowrap"><a data-placement="top" title="Delete" class="btn btn-danger btn-sm" data-original-title="<spring:message code="water.delete"/>" id=deleteConnection onclick="deleteEntry('tbl_meterCutOff',$(this),'sequence${status.count-1}')"><i class="fa fa-trash"></i></a></td>

										</tr>
									</c:forEach>
								</c:otherwise>
							</c:choose>
						</tbody>
					</table>

					<div id="unMeterCutOff">
						<h4>For UnMeter Connection: Cut off Charges :</h4>
					</div>
					<table class="table table-bordered table-fixed margin-bottom-10 margin-top-10" id="tbl_unmeterCutOff" style="table-layout: solid #848484 !important">
						<thead>
							<tr>
								<th class="text-center" width="5%">Sr No</th>
								<th class="text-center" width="5%">Connection Size (mm)</th>
								<th class="text-center" width="5%">Connection Cutting Charges</th>
								<th class="text-center" width="2%"><a data-placement="top" title="Add" class="btn btn-blue-2 btn-sm" data-original-title="<spring:message code="water.add"/>" id="addUnmeter" onclick="addTableRow('tbl_unmeterCutOff',false)"><i class="fa fa-plus"></i></a></th>
							</tr>
						</thead>
						<tbody>
							<c:choose>
								<c:when test="${empty command.cutOffDetailsDTO.unMeterCutOffDetails}">
									<tr id="unmeter0">
										<td><form:input class="form-control" value="1" type="text" id="unmeterSrNo0" path="" readonly="true" /></td>
										<td><form:input path="cutOffDetailsDTO.unMeterCutOffDetails[0].conSize" class="form-control hasNumber" id="conSize0" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>
										<td><form:input path="cutOffDetailsDTO.unMeterCutOffDetails[0].cutCharge" class="form-control text-center hasDecimal" type="text" id="unMeterCutCharge0" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>
										<td class="text-center" style="white-space: nowrap"><a data-placement="top" title="Delete" class="btn btn-danger btn-sm" data-original-title="<spring:message code="water.delete"/>" id=deleteConnection onclick="deleteEntry('tbl_unmeterCutOff',$(this),'sequence0')"><i class="fa fa-trash"></i></a></td>

									</tr>
								</c:when>
								<c:otherwise>
									<c:forEach var="link" varStatus="status" items="${command.cutOffDetailsDTO.unMeterCutOffDetails}">
										<tr id="unmeter${status.count-1}">
											<td><form:input class="form-control" value="${status.count}" type="text" id="unmeterSrNo${status.count-1}" path="" readonly="true" /></td>
											<td><form:input path="cutOffDetailsDTO.unMeterCutOffDetails[${status.count-1}].conSize" class="form-control" id="conSize${status.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>
											<td><form:input path="cutOffDetailsDTO.unMeterCutOffDetails[${status.count-1}].cutCharge" class="form-control text-center hasDecimal" type="text" id="unMeterCutCharge${status.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>
											<td class="text-center" style="white-space: nowrap"><a data-placement="top" title="Delete" class="btn btn-danger btn-sm" data-original-title="<spring:message code="water.delete"/>" id=deleteConnection onclick="deleteEntry('tbl_unmeterCutOff',$(this),'sequence${status.count-1}')"><i class="fa fa-trash"></i></a></td>

										</tr>
									</c:forEach>

								</c:otherwise>
							</c:choose>
						</tbody>
					</table>
					<%-- <div id="anyOther">
						<h4>Any Other Charges:</h4>
						<div id="anyOthrDiv">
							<div class="form-group">
								<label class="col-sm-2 control-label "><spring:message code="" text="Any Other Charges" /></label>
								<div class="col-sm-4">
									<form:input name="" type="text" class="form-control hasDecimal" data-rule-required="true" path="cutOffDetailsDTO.otherCharges.cutCharge" id="otherCharge" maxlength="10" disabled="${viewMode eq 'Y' ? true : false }"></form:input>
								</div>

								<label class="col-sm-2 control-label "><spring:message code="" text="Description" /></label>
								<div class="col-sm-4">
									<form:input name="" type="text" class="form-control" data-rule-required="true" path="cutOffDetailsDTO.otherCharges.description" id="description" maxlength="100" disabled="${viewMode eq 'Y' ? true : false }"></form:input>
								</div>
							</div>

						</div>
					</div> --%>

					<div class="form-group padding-top-20" id="remarkId">
						<c:forEach var="remarks" items="${command.remarkList}" varStatus="status">

							<label for="" class="col-sm-2 control-label "><spring:message code="" text="${command.desgnNameList[status.index]} Remark" /></label>
							<div class="col-sm-10">
								<input type="text" value="${command.remarkList[status.index]}" class="form-control margin-bottom-5" readonly="readonly" />
							</div>

						</c:forEach>
					</div>
					<div class="form-group padding-top-20" id="remarkId2">
						<c:if test="${not empty command.remarkList2}">
							<h4>Fp Letter Remarks :</h4>
							<c:forEach var="remarks" items="${command.remarkList2}" varStatus="status">
								<label for="" class="col-sm-2 control-label "><spring:message code="" text="${command.desgnNameList2[status.index]} Remark" /></label>
								<div class="col-sm-10">
									<input type="text" value="${command.remarkList2[status.index]}" class="form-control margin-bottom-5" readonly="readonly" />
								</div>
							</c:forEach>
						</c:if>
					</div>


					<c:if test="${command.viewMode ne 'Y' || command.taskUrl eq 'NoDuesChargesCalculator.html'}">
						<div id="buttDiv">
							<apptags:CheckerActionForNewWater hideUpload="true" hideRejection="true" ></apptags:CheckerActionForNewWater>

							<div class="text-center">
								<button type="button" class="btn btn-blue-2" onclick="proceed(this)" id="submitdiv">
									<spring:message code="water.btn.submit" />
								</button>
								<input type="button" class="btn btn-danger" onclick="window.location.href='AdminHome.html'" value="<spring:message code="water.btn.cancel"/>" />
								<button onclick="window.print();" class="btn btn-primary hidden-print">
									<i class="fa fa-print"></i>
									<spring:message code="" text="Print" />
								</button>
								<button type="button" class="btn btn-success" onclick="generateFpLetter(this)" id="fpLetterId">
									<spring:message code="" text="Generate FP-Letter" />
								</button>
							</div>

						</div>
					</c:if>
				</div>
			</form:form>
		</div>
	</div>
</div>
