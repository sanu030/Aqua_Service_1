<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>


<h4>Details of Misuse / Fraudulent use of water</h4>
<div class="form-group">
<label class=" col-sm-8 text-red text-bold text-small" for=""><spring:message
								code="water.note4"
								text="Note  : Calculations for misuse/fradulent use are based on W.C. Rule  with effective from 01.04.2015. For Prior period, separate calculations shall be entered in remarks field. Separate report shall be uploaded." /></label>					
			
</div>
<div class="form-group">
	<label for="" class="col-sm-2 control-label">Whether There Was Misuse Of Water</label>
	<div class="col-sm-4">
		<p class="margin-top-5">
			<span class="pull-left padding-right-30"> <span class="pull-left">Yes</span> <form:radiobutton class="pull-left margin-top-3 margin-left-5  misuseclasss" path="processFourDTO.misusewater"
					value="Y" disabled="${command.viewMode eq 'Y' ? true : false }" />
			</span> <span class="pull-left"> <span class="pull-left">No</span> <form:radiobutton class="pull-left margin-top-3 margin-left-5 misuseclasss" path="processFourDTO.misusewater" value="N"
					disabled="${command.viewMode eq 'Y' ? true : false }" />
			</span>
		</p>

	</div>
</div>
<div id="misuseDiv">
	<table class="table table-bordered" id="misuse">
		<tr>
			<th class="text-center" width="1%">Sr. No.</th>
			<th class="text-center" width="9%">CCN No.</th>
			<th class="text-center" width="3%">Size Of Connection</th>
			<th class="text-center" width="9%">MRB / Folio No.</th>
			<th class="text-center" width="9%">Use Permitted</th>
			<th class="text-center" width="5%">Consumption /Requirement /Discharge (in Liters)</th>
			<th class="text-center" width="9%">From Date</th>
			<th class="text-center" width="9%">To Date</th>			
			<th class="text-center" width="9%">Existing Water Charge Rule</th>
			<th class="text-center" width="9%">Proposed Water Charge Rule</th>
			<th class="text-center" width="4%">(Existing Rate - Proposed Rate) in Rs.</th>
			<th class="text-center" width="9%">Water Charges</th>
			<th class="text-center" width="9%">Sewarage Charges( 70% )</th>	
			<th class="text-center" width="9%">Total Amount</th>
			<th class="text-center" width="9%">Remark</th>
			<th class="text-center" width="1%"><a data-toggle="tooltip" data-placement="top" title="" class="btn btn-blue-2 btn-sm" data-original-title="<spring:message code="water.add"/>" id="addMisuse"
				onclick="addMisuse()"><i class="fa fa-plus"></i></a></th>
		</tr>

		<c:choose>
			<c:when test="${command.processFourDTO.misuse eq null || empty command.processFourDTO.misuse}">

				<tr class="misuseClass">
					<td class="text-center padding-top-10"><p id="srno0">1</p></td>

					<td><form:input path="processFourDTO.misuse[0].misuseCcn" maxlength="10" class="form-control text-center" onblur="getConnectionDetails(0);" id="misuseCcn0"
							disabled="${command.viewMode eq 'Y' ? true : false }" /></td>

					<td><form:input path="processFourDTO.misuse[0].misuseConnsize" class="form-control text-center" id="misuseConnsize0" readonly="true" /></td>

					<td><form:input path="processFourDTO.misuse[0].misuseMrbfolio" class="form-control text-center" id="misuseMrbfolio0" readonly="true" /></td>

					<td><form:input path="processFourDTO.misuse[0].misuseUsepermit" class="form-control text-center" id="misuseUsepermit0" readonly="true" /></td>

					<td><form:input path="processFourDTO.misuse[0].misuseConsump" class="form-control text-center hasNumber" id="misuseConsump0" 
							disabled="${command.viewMode eq 'Y' ? true : false }" /></td>

					<td><form:input path="processFourDTO.misuse[0].fromDate" class="form-control text-center datepicker dateClass" id="fromDate0" readonly="true"  /></td>

					<td><form:input path="processFourDTO.misuse[0].toDate" class="form-control text-center datepicker dateClass" id="toDate0" readonly="true" /></td>
					
					<%-- <td><c:set var="baseLookupCode" value="RSD" /> <apptags:lookupField items="${command.getLevelData(baseLookupCode)}" path="processFourDTO.misuse[0].misuseWcr" cssClass="form-control"
							hasChildLookup="false" hasId="true" showAll="false" hasTableForm="true" selectOptionLabelCode="select" isMandatory="true" changeHandler="fetchMiuseCharge(0);"
							disabled="${command.viewMode eq 'Y' ? true : false }" /> --%>
					<td><form:input path="processFourDTO.misuse[0].misuseWcr" class="form-control text-center" id="misuseWcr0" disabled="${command.viewMode eq 'Y' ? true : false }"/></td>
					<td><form:input path="processFourDTO.misuse[0].misuseWcrProposed" class="form-control text-center" id="misuseWcrProposed0" disabled="${command.viewMode eq 'Y' ? true : false }"/></td>						
					<td><form:input path="processFourDTO.misuse[0].misuseApprate" class="form-control text-center hasDecimal" id="misuseApprate0"  onblur="fetchMiuseChargeAsPerRate(0);" disabled="${command.viewMode eq 'Y' ? true : false }"/></td>					
					
					<td><form:input path="processFourDTO.misuse[0].waterCharge" class="form-control padding-left-10 hasDecimal" id="EWC0" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>
					<td><form:input path="processFourDTO.misuse[0].sewarageCharge" class="form-control padding-left-10 hasDecimal" id="ESC0" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>
					<td><form:input path="processFourDTO.misuse[0].misuseAmount" class="form-control text-center misusetotalAmount" id="misuseAmount0" disabled="${command.viewMode eq 'Y' ? true : false }"/></td>
						<%-- <td><form:input path="" class="form-control padding-left-10" id="totalCharge0" disabled="${command.viewMode eq 'Y' ? true : false }" /></td> --%>
					
					<td><form:input path="processFourDTO.misuse[0].misuseRemark" class="form-control padding-left-10" id="misuseRemark0" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>
					<td class="text-center"><a data-toggle="tooltip" data-placement="top" title="" class="btn btn-danger btn-sm" data-original-title="<spring:message code="water.delete"/>" id="deletemisuse0"
						onclick="removeMisuse(0)"><i class="fa fa-trash"></i></a></td>
				</tr>
			</c:when>
			<c:otherwise>
				<c:forEach var="link" varStatus="status" items="${command.processFourDTO.misuse}">
					<tr class="misuseClass">
						<td class="text-center padding-top-10"><p id="srno0">1</p></td>

						<td><form:input path="processFourDTO.misuse[${status.count-1}].misuseCcn" maxlength="10" class="form-control text-center" onchange="getConnectionDetails(${status.count-1});"
								id="misuseCcn${status.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>

						<td><form:input path="processFourDTO.misuse[${status.count-1}].misuseConnsize" class="form-control text-center" id="misuseConnsize${status.count-1}" readonly="true" /></td>

						<td><form:input path="processFourDTO.misuse[${status.count-1}].misuseMrbfolio" class="form-control text-center" id="misuseMrbfolio${status.count-1}" readonly="true" /></td>

						<td><form:input path="processFourDTO.misuse[${status.count-1}].misuseUsepermit" class="form-control text-center" id="misuseUsepermit${status.count-1}" readonly="true" /></td>

						<td><form:input path="processFourDTO.misuse[${status.count-1}].misuseConsump" class="form-control text-center hasNumber" id="misuseConsump${status.count-1}"
								onchange="fetchMiuseCharge(${status.count-1});" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>

						<td><form:input path="processFourDTO.misuse[${status.count-1}].fromDate" class="form-control text-center datepicker dateClass" readonly="true" id="fromDate${status.count-1}"
								onchange="fetchMiuseCharge(${status.count-1});" /></td>

						<td><form:input path="processFourDTO.misuse[${status.count-1}].toDate" class="form-control text-center datepicker dateClass" readonly="true" id="toDate${status.count-1}"
								onchange="fetchMiuseCharge(${status.count-1});" /></td>
					<td><form:input path="processFourDTO.misuse[${status.count-1}].misuseWcr" class="form-control text-center" id="misuseWcr${status.count-1}"  onblur="fetchMiuseChargeAsPerRate(${status.count-1});" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>
					<td><form:input path="processFourDTO.misuse[${status.count-1}].misuseWcrProposed" class="form-control text-center" id="misuseWcrProposed${status.count-1}"  onblur="fetchMiuseChargeAsPerRate(${status.count-1});" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>						
					<td><form:input path="processFourDTO.misuse[${status.count-1}].misuseApprate" class="form-control text-center hasDecimal" id="misuseApprate${status.count-1}"  onblur="fetchMiuseChargeAsPerRate(${status.count-1});" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>					
					
					<td><form:input path="processFourDTO.misuse[${status.count-1}].waterCharge" class="form-control padding-left-1${status.count-1} hasDecimal" id="EWC${status.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>
					<td><form:input path="processFourDTO.misuse[${status.count-1}].sewarageCharge" class="form-control padding-left-1${status.count-1} hasDecimal" id="ESC${status.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>
					<td><form:input path="processFourDTO.misuse[${status.count-1}].misuseAmount" class="form-control text-center misusetotalAmount" id="misuseAmount${status.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }"/></td>
			<%-- 			<td><form:input path="processFourDTO.misuse[${status.count-1}].misuseApprate" class="form-control text-center hasNumber" id="misuseApprate${status.count-1}" readonly="true" onchange="" /></td>

						<td><c:set var="baseLookupCode" value="WCR" /> <apptags:lookupField items="${command.getLevelData(baseLookupCode)}" path="processFourDTO.misuse[${status.count-1}].misuseWcr"
								cssClass="form-control" hasChildLookup="false" hasId="true" showAll="false" hasTableForm="true" selectOptionLabelCode="select" isMandatory="true"
								changeHandler="fetchMiuseCharge(${status.count-1});" disabled="${command.viewMode eq 'Y' ? true : false }" />
								
						
						<td><form:input path="" class="form-control padding-left-10" id="propRate${status.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>
						<td><form:input path="" class="form-control padding-left-10" id="EWC${status.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>
						<td><form:input path="" class="form-control padding-left-10" id="ESC${status.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>
						<td><form:input path="processFourDTO.misuse[${status.count-1}].misuseAmount" class="form-control text-center misusetotalAmount" id="misuseAmount${status.count-1}" readonly="true" /></td>
						<td><form:input path="" class="form-control padding-left-10" id="totalCharge${status.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }" /></td> --%>
						<td><form:input path="processFourDTO.misuse[${status.count-1}].misuseRemark" class="form-control padding-left-10" id="misuseRemark${status.count-1}"
								disabled="${command.viewMode eq 'Y' ? true : false }" /></td>

						<td class="text-center"><a data-toggle="tooltip" data-placement="top" title="" class="btn btn-danger btn-sm" data-original-title="<spring:message code="water.delete"/>"
							id="deletemisuse${status.count-1}" onclick="removeMisuse(${status.count-1})"><i class="fa fa-trash"></i></a></td>
					</tr>
				</c:forEach>
			</c:otherwise>
		</c:choose>



	</table>
	<table class="table table-bordered">
		<tr>
			<th colspan="9" class="text-center padding-top-10">Misuse Of Water Charge Total</th>
			<td colspan="2"><form:input path="" class="form-control text-center" id="misuseTotalValue" readonly="true" /></td>
			<td colspan="2"></td>

		</tr>
	</table>
</div>
<br />
<div class="form-group">
	<label for="" class="col-sm-2 control-label">Whether There Are Fraudulent Of Water</label>
	<div class="col-sm-4">
		<p class="margin-top-5">
			<span class="pull-left padding-right-30"> <span class="pull-left">Yes</span> <form:radiobutton class="pull-left margin-top-3 margin-left-5  fraudClass" path="processFourDTO.fraudulentwater"
					value="Y" disabled="${command.viewMode eq 'Y' ? true : false }" />
			</span> <span class="pull-left"> <span class="pull-left">No</span> <form:radiobutton class="pull-left margin-top-3 margin-left-5 fraudClass" path="processFourDTO.fraudulentwater" value="N"
					disabled="${command.viewMode eq 'Y' ? true : false }" />
			</span>
		</p>
	</div>
</div>
<div id="fraudDiv">
	<table class="table table-bordered">
		<tr>
			<th class="text-center">Size Of Connection</th>
			<th class="text-center">Discharge (in Liters)</th>
			<th class="text-center">From Date</th>
			<th class="text-center">To Date</th>
			<th class="text-center">No. Of Disconnection</th>
			<th class="text-center">Rate as Applicable in Rs.</th>
			<th class="text-center">Amount</th>
			<th class="text-center">Remark</th>
		</tr>
		<c:forEach var="d" begin="0" end="4">
		<tr>
			<td><c:set var="baseLookupCode" value="CSZ" />
			
			<%--  <apptags:lookupField items="${command.getLevelData(baseLookupCode)}" path="processFourDTO.fraudulent[${d}].frudConnsize" cssClass="form-control"
					hasChildLookup="false" hasId="true" showAll="false" hasTableForm="true" selectOptionLabelCode="select" isMandatory="true" changeHandler="fetchFraudCharge(${d});"
					disabled="${command.viewMode eq 'Y' ? true : false }" /> --%>
					<form:select path="processFourDTO.fraudulent[${d}].frudConnsize" cssClass="form-control mandColorClass" id="frudConnsize_${d}"
								onchange="fetchFraudCharge(${d});" disabled="${command.viewMode eq 'Y' ? true : false }" data-rule-required="true">
								<form:option value="">
									<spring:message code="solid.waste.select" text="select" />
								</form:option>
									<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookup">										
											<form:option value="${lookup.lookUpId}" code="${lookup.lookUpCode}">${lookup.descLangFirst}</form:option>										
									</c:forEach>								
							</form:select>					
					</td>					

			<td><form:input path="processFourDTO.fraudulent[${d }].frudDischarge" class="form-control text-center hasDecimal" id="frudDischarge_${d}" onchange="fetchFraudCharge(${d});" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>

			<td><form:input path="processFourDTO.fraudulent[${d }].fromDate" class="form-control text-center datepicker dateClass" id="fromDate_${d}" readonly="true" onchange="fetchFraudCharge(${d});" /></td>

			<td><form:input path="processFourDTO.fraudulent[${d }].toDate" class="form-control text-center datepicker dateClass" id="toDate_${d}" readonly="true" onchange="fetchFraudCharge(${d});" /></td>
			
			<td><form:input path="processFourDTO.fraudulent[${d }].NoOfDisconn" class="form-control text-center hasNumber" id="NoOfDisc_${d}"  onchange="fetchFraudCharge(${d});" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>

			<td><form:input path="processFourDTO.fraudulent[${d }].frudApplicablerate" class="form-control text-center hasDecimal" id="frudApplicablerate_${d}"  onblur="fetchFraudCharge(${d});" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>

			<td><form:input path="processFourDTO.fraudulent[${d }].frudAmount" class="form-control text-center" id="frudAmount_${d}" readonly="true" /></td>

			<td><form:textarea path="processFourDTO.fraudulent[${d }].frudRemark" rows="1" cols="50" class="form-control padding-left-10" id="frudRemark_${d}" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>
		</tr>
		</c:forEach>
	</table>
	<%-- <table class="table table-bordered">
									<tr>
												<th colspan="5" class="text-center padding-top-10">Fraudulent Of Water Charge Total</th>
												<td colspan="2">
													<form:input path="" class="form-control text-center" />
												</td>
												<td colspan="2"></td>
											</tr>
									</table> --%>
</div>
<br />
