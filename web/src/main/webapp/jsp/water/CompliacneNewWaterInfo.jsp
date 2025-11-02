<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>

<form:hidden path="slumOrNonSlum" id="slumOrNonSlum" />
<input type="hidden" id="appId" value="${command.csmrInfo.apmApplicationId}" />
<form:hidden path="csmrInfo.ccnCategoryDesc" id="consType" />
<form:hidden path="csmrInfo.csIdn" id="ccnId" />

<div class="table-responsive">
	<table class="table table-bordered">
		<tbody>
			<tr>
				<th>Applicant Name:</th>
				<td>${command.csmrInfo.csOldName}</td>
				<th>IDN No.:</th>
				<td>${command.csmrInfo.apmApplicationId}</td>
				<th>Creation Date:</th>
				<td>${command.csmrInfo.createdDate}</td>
			</tr>
			<tr>
				<th>Group Category</th>
				<td>${command.csmrInfo.groupCategoryDesc}</td>
				<th>Purpose Of Main Connection:</th>
				<td>${command.csmrInfo.trmGroupDesc}</td>
				<th>Type Of Connection:</th>
				<td>${command.csmrInfo.ccnCategoryDesc}</td>
			</tr>
			<tr>
				<th>Application For Water Connection At:</th>
				<td colspan="3">${command.csmrInfo.address.csCcnSite}</td>
				<th>Landmark:</th>
				<td>${command.csmrInfo.address.csAddressLine4}</td>
			</tr>
		</tbody>
	</table>

</div>
<br />

<c:if test="${command.serviceShrtName eq 'ADCR' }">
	<button type="button" class="btn btn btn-primary" onclick="adcrView()" id="buttondiv">
		<spring:message code="water.adcr.data" text="AutoDCR Request Data" />
	</button>
</c:if>

<div class="form-group">
	<label class="control-label col-sm-2"><spring:message code="" text="Water Supply Zone" /><span class="mand">*</span></label>
	<div class="col-sm-4 ">
		<form:input name="" type="text" class="form-control " path="csmrInfo.csCodDwzId1" id="ZONE" data-rule-required="true" readonly="true"></form:input>
	</div>

	<label class="control-label col-sm-2"><spring:message code="" text="SAC Number" /></label>
	<div class="col-sm-4 ">
		<form:input name="" type="text" class="form-control " path="csmrInfo.pmPropNo" id="sacNumber" readonly="true"></form:input>
	</div>
</div>

<div class="form-group">

	<label class="control-label col-sm-2"><spring:message code="" text="Binder" /><span class="mand">*</span></label>
	<div class="col-sm-4 ">
		<form:select path="csmrInfo.csCodDwzId2" cssClass="form-control chosen-select-no-results" id="binder" data-rule-required="true" disabled="${command.viewMode eq 'Y' ? true : false }">
			<form:option value="0">Select</form:option>

			<c:forEach items="${command.findBinderList}" var="lookUp">
				<form:option value="${lookUp.lookUpId}">${lookUp.lookUpCode}</form:option>
			</c:forEach>
		</form:select>
	</div>
	<label class="control-label col-sm-2"><spring:message code="" text="Folio" /><span class="mand">*</span></label>
	<div class="col-sm-4 ">
		<form:input name="" type="text" class="form-control hasNumber " onchange="validateFolio();" path="csmrInfo.csCodDwzId3" id="folio" data-rule-required="true" maxlength="3" disabled="${command.viewMode eq 'Y' ? true : false }"></form:input>
	</div>
</div>

<div class="form-group">
	<label class="control-label col-sm-2"><spring:message code="" text="Frequency" /><span class="mand">*</span></label>
	<c:set var="baseLookupCode" value="FEQ" />
	<apptags:lookupField items="${command.getLevelData(baseLookupCode)}" path="csmrInfo.fqID" cssClass="form-control" hasChildLookup="false" hasId="true" showAll="false" selectOptionLabelCode="select" isMandatory="true" disabled="${command.viewMode eq 'Y' ? true : false }" />

	<label class="control-label col-sm-2"><spring:message code="" text="Section Code" /><span class="mand">*</span></label>
	<c:set var="baseLookupCode" value="WSC" />
	<apptags:lookupField items="${command.getLevelData(baseLookupCode)}" path="csmrInfo.csSecId" cssClass="form-control" hasChildLookup="false" hasId="true" showAll="false" selectOptionLabelCode="select" isMandatory="true" disabled="${command.viewMode eq 'Y' ? true : false }" />

</div>

<div class="form-group">
	<label class="col-sm-2 control-label" for="waterRe"><spring:message code="" text="Water Requirement" /><span class="mand">*</span></label>
	<div class="col-sm-4">
		<form:input name="" type="text" class="form-control " path="csmrInfo.csEsWaterReq" id="waterRe" disabled="${command.viewMode eq 'Y' ? true : false }"></form:input>
	</div>


	<label class="col-sm-2 control-label" for="cbillingRoadName"><spring:message code="" text="C10 KL" /><span class="mand">*</span></label>
	<div class="col-sm-4">
		<form:input name="" type="text" class="form-control hasNumber" path="csmrInfo.csQuotaKl" id="csQuotaKl" disabled="${command.viewMode eq 'Y' ? true : false }"></form:input>
	</div>

</div>
<div class="form-group">
	<label class="col-sm-2 control-label" for="dc"><spring:message code="" text="Discharge Capacity" /><span class="mand">*</span></label>
	<div class="col-sm-4">
		<form:input name="" type="text" class="form-control " path="csmrInfo.csDisCap" id="csDisCap" disabled="${command.viewMode eq 'Y' ? true : false }"></form:input>
	</div>


	<label class="col-sm-2 control-label" for=""><spring:message code="" text="File No." /></label>
	<div class="col-sm-4">
		<form:input name="" type="text" class="form-control" path="csmrInfo.csCaseN" id="csCaseN" disabled="${command.viewMode eq 'Y' ? true : false }"></form:input>
	</div>
</div>


<div class="form-group">
	<label class="col-sm-2 control-label  required-control" for="cbillingPinCode"><spring:message code="" text="CCN Status Type" /></label>
	<c:set var="baseLookupCode" value="CST" />
	<apptags:lookupField items="${command.getLevelData(baseLookupCode)}" path="ccnStatus" cssClass="form-control" hasChildLookup="false" hasId="true" showAll="false" selectOptionLabelCode="select" isMandatory="true" changeHandler="setCCnStatus();" disabled="${command.viewMode eq 'Y' ? true : false }" />
	<label class="col-sm-2 control-label" for="cbillingRoadName"><spring:message code="" text="Link CCN Number" /></label>
	<div class="col-sm-4">
		<form:input name="" type="text" class="form-control" path="csmrInfo.csLink" id="ccnNUmberLink" onchange="validateCCn()"></form:input>
	</div>

</div>
<div class="form-group">
	<label class="col-sm-2 control-label" for="cbillingRoadName"><spring:message code="" text="CCN Status" /><span class="mand">*</span></label>
	<div class="col-sm-4">
		<form:input name="" type="text" class="form-control" path="csmrInfo.csCcnStatus" id="csCcnStatus" maxlength="4"></form:input>
	</div>


	<label class="col-sm-2 control-label" for="cbillingPinCode"><spring:message code="" text="No of flats" /></label>
	<div class="col-sm-4">
		<form:input name="" type="text" class="form-control hideElement hasNumber" path="csmrInfo.noOfFlats" id="noOfFlats" disabled="${command.viewMode eq 'Y' ? true : false }"></form:input>
	</div>
</div>
<div class="form-group LD">
	<label class="col-sm-2 control-label  required-control" for="cbillingPinCode"><spring:message code="" text="Water Charges Rule " /></label>
	<c:set var="baseLookupCode" value="WCR" />
	<div class="col-sm-4">
		<form:select id="rule" path="csmrInfo.rule" class="form-control chosen-select-no-results" onchange="callBRMSForRateGroup();" disabled="${command.viewMode eq 'Y' ? true : false }">
			<form:option value="">
				<spring:message code="master.selectDropDwn" />
			</form:option>
			<c:forEach items="${command.getLevelData(baseLookupCode)}" var="list">
				<form:option value="${list.lookUpId}">${list.lookUpDesc}</form:option>
			</c:forEach>
		</form:select>
	</div>

	<label class="col-sm-2 control-label" for="cbillingPinCode"><spring:message code="" text="Seasonal Activity" /></label>

	<div class="col-sm-4">
		<form:input name="" type="text" class="form-control " path="csmrInfo.seasonalActivity" id="seasonalActivity" readonly="true" disabled="${command.viewMode eq 'Y' ? true : false }"></form:input>
	</div>

</div>


<div class="form-group LD">
	<label class="col-sm-2 control-label" for="cbillingRoadName"><spring:message code="" text="Group Code" /></label>
	<div class="col-sm-4">
		<form:input name="" type="text" class="form-control " path="csmrInfo.groupCode" id="groupCode" readonly="true"></form:input>
	</div>

	<label class="col-sm-2 control-label" for="cbillingRoadName"><spring:message code="" text="Rate Code" /></label>
	<div class="col-sm-4">
		<form:input name="" type="text" class="form-control " path="csmrInfo.rateCode" id="rateCode" readonly="true"></form:input>
	</div>

</div>

<div class="form-group LD">
	<label class="col-sm-2 control-label" for="cbillingRoadName"><spring:message code="" text="Meter/Non Meter" /></label>
	<div class="col-sm-4">
		<form:input name="" type="text" class="form-control " path="csmrInfo.meterNonMeter" id="meterNonMeter" readonly="true"></form:input>
	</div>

	<label class="col-sm-2 control-label" for="cbillingRoadName"><spring:message code="" text="Billing Rule" /></label>
	<div class="col-sm-4">
		<form:input name="" type="text" class="form-control" path="csmrInfo.billingRule" id="billingRule" readonly="true"></form:input>
	</div>

</div>

<div class="form-group LD">
	<label class="col-sm-2 control-label" for="cbillingRoadName"><spring:message code="" text="Sewerage Charges Allowed" /></label>
	<div class="col-sm-4">
		<form:input name="" type="text" class="form-control " path="csmrInfo.sewerageChrAlwd" id="sewerageChrAlwd" readonly="true"></form:input>
	</div>

	<label class="col-sm-2 control-label" for="cbillingRoadName"><spring:message code="" text="FIFO" /></label>
	<div class="col-sm-4">
		<form:input name="" type="text" class="form-control" path="csmrInfo.fifo" id="fifo" readonly="true"></form:input>
	</div>
</div>


<div class="form-group ">
	<label class="col-sm-2 control-label required-control construct" for=""><spring:message code="" text="Meter Number" /></label>
	<div class="col-sm-4 construct">
		<form:input name="" type="text" class="form-control" path="meterMas.mmMtrno" id="meterNo" maxlength="15" disabled="${command.viewMode eq 'Y' ? true : false }"></form:input>
	</div>
	<label class="col-sm-2 control-label" for=""><spring:message code="" text="GST Number" /></label>
	<div class="col-sm-4 ">
		<form:input name="" type="text" class="form-control" path="csmrInfo.csGstNo" id="gstNo" onchange="" maxlength="16" disabled="${command.viewMode eq 'Y' ? true : false }"></form:input>
	</div>
</div>
<form:hidden path="csmrInfo.csMeterId" id="csMeterId" />
<div class="form-group construct">
	<label class="col-sm-2 control-label required-control" for="MeterOwnership"><spring:message code="" text="Meter Ownership" /></label>
	<div class="col-sm-4">
		<c:set var="baseLookupCode" value="WMO" />
		<form:select path="meterMas.mmOwnership" class="form-control" id="meterOwnerShip" disabled="${command.viewMode eq 'Y' ? true : false }">
			<form:option value="0">
				<spring:message code="water.select" text="Select" />
			</form:option>
			<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
				<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
			</c:forEach>
		</form:select>
	</div>

	<label class="col-sm-2 control-label required-control" for="Metermake"><spring:message code="" text="Meter Make" /></label>
	<div class="col-sm-4">
		<c:set var="baseLookupCode" value="MMK" />
		<form:select path="meterMas.mmMtrmake" class="form-control" id="meterMake" disabled="${command.viewMode eq 'Y' ? true : false }">
			<form:option value="0">
				<spring:message code="water.select" text="Select" />
			</form:option>
			<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
				<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
			</c:forEach>
		</form:select>
	</div>
</div>
<div class="form-group construct">
	<label class="col-sm-2 control-label required-control" for="MeterOwnership"><spring:message code="" text="Meter Initial Reading" /></label>
	<div class="col-sm-4">
		<form:input name="" type="text" class="form-control hasDecimal" path="meterMas.mmInitialReading" readonly="" id="initilaReading" maxlength="10" disabled="${command.viewMode eq 'Y' ? true : false }"></form:input>
	</div>
	<label class="col-sm-2 control-label required-control" for="Metermake"><spring:message code="" text="Meter Max Reading" /></label>
	<div class="col-sm-4 ">
		<form:input name="" type="text" class="form-control hasDecimal" path="meterMas.maxMeterRead" readonly="" id="maxReading" maxlength="10" disabled="${command.viewMode eq 'Y' ? true : false }" onblur="validateMaxReading()"></form:input>
	</div>
</div>

<div class="form-group construct">
	<label class="col-sm-2 control-label"><spring:message code="water.meterRes.newMeterCost" /></label>
	<div class="col-sm-4">
		<form:input type="text" class="form-control hasDecimal" path="meterMas.mmMtrcost" id="newMeterCost" maxlength="10" disabled="${command.viewMode eq 'Y' ? true : false }"></form:input>
	</div>

	<label class="col-sm-2 control-label required-control"><spring:message code="" text="Meter Installation Date" /></label>
	<div class="col-sm-4">
		<div class="input-group">
			<form:input class="form-control datepicker" id="mmInstallDate" path="meterMas.mmInstallDate" disabled="${command.viewMode eq 'Y' ? true : false }" />
			<label class="input-group-addon" for="todate"><i class="fa fa-calendar"></i><span class="hide">Date</span></label>
		</div>
	</div>
</div>

<%-- 	<c:choose>
				<c:when test="${command.csmrInfo.ccnCategoryDesc ne 'Construction' && command.csmrInfo.ccnCategoryDesc ne 'Labour-Drinking'}">
					<div class="form-group">
					<label class="col-sm-2 control-label required-control" for="cbillingPinCode"><spring:message code="" text="Actual Meter Size" /></label>
					<c:set var="baseLookupCode" value="MSZ" />
					<apptags:lookupField items="${command.getLevelData(baseLookupCode)}" path="meterMas.mmMeterSizeId" cssClass="form-control" hasChildLookup="false" hasId="true" showAll="false"
						selectOptionLabelCode="select" isMandatory="true"/>
					</div>
				</c:when>
				<c:otherwise>
					<div class="form-group">
						<label class="col-sm-2 control-label required-control"><spring:message text="Meter Size" /></label>
						<c:set var="baseLookupCode" value="CSZ" />
					<apptags:lookupField items="${command.getLevelData(baseLookupCode)}" path="csmrInfo.csCcnSize" cssClass="form-control" hasChildLookup="false" hasId="true" showAll="false" disabled="true"
						selectOptionLabelCode="select" isMandatory="true"/>
							
					<label class="col-sm-2 control-label required-control" for="cbillingPinCode"><spring:message code="" text="Actual Meter Size" /></label>
					<c:set var="baseLookupCode" value="MSZ" />
					<apptags:lookupField items="${command.getLevelData(baseLookupCode)}" path="meterMas.mmMeterSizeId" cssClass="form-control" hasChildLookup="false" hasId="true" showAll="false"
						selectOptionLabelCode="select" isMandatory="true"
					/>
					</div>
				</c:otherwise>
				</c:choose> --%>
<c:if test="${command.csmrInfo.ccnCategoryDesc ne 'Construction' && command.csmrInfo.ccnCategoryDesc ne 'Labour-Drinking'}">
	<div class="form-group construct">
		<label class="col-sm-2 control-label required-control"><spring:message text="Meter Size" /></label>
		<c:set var="baseLookupCode" value="CSZ" />
		<apptags:lookupField items="${command.getLevelData(baseLookupCode)}" path="csmrInfo.csCcnSize" cssClass="form-control" hasChildLookup="false" hasId="true" showAll="false" disabled="true" selectOptionLabelCode="select" isMandatory="true" />

		<label class="col-sm-2 control-label required-control" for="cbillingPinCode"><spring:message code="" text="Actual Meter Size" /></label>
		<c:set var="baseLookupCode" value="MSZ" />
		<apptags:lookupField items="${command.getLevelData(baseLookupCode)}" path="meterMas.mmMeterSizeId" cssClass="form-control" hasChildLookup="false" hasId="true" showAll="false" selectOptionLabelCode="select" isMandatory="true" changeHandler="validateMszCcn();" disabled="${command.viewMode eq 'Y' ? true : false }" />
	</div>
</c:if>








<div class="form-group" id="fromtoperiod">
	<label class="col-sm-2 control-label"><spring:message code="" text="Subsidy From Date" /></label>
	<div class="col-sm-4">
		<div class="input-group">
			<form:input class="form-control datepicker " id="fromdate" path="csmrInfo.csFromDt" disabled="${command.viewMode eq 'Y' ? true : false }" />
			<label class="input-group-addon" for="fromdate"><i class="fa fa-calendar"></i><span class="hide">Date</span></label>
		</div>
	</div>
	<label class="col-sm-2 control-label"><spring:message code="" text="Subsidy To Date" /></label>
	<div class="col-sm-4">
		<div class="input-group">
			<form:input class="form-control datepicker" id="todate" path="csmrInfo.csToDt" disabled="${command.viewMode eq 'Y' ? true : false }" />
			<label class="input-group-addon" for="todate"><i class="fa fa-calendar"></i><span class="hide">Date</span></label>
		</div>
	</div>
</div>

<div class="form-group">
	<label class="col-sm-2 control-label"><spring:message code="" text="Longitude" /></label>
	<div class="col-sm-4">
		<div class="input-group">
			<form:input class="form-control hasDecimal" id="longitude" path="csmrInfo.longitude" maxlength="10" disabled="${command.viewMode eq 'Y' ? true : false }" />
			<span class="input-group-addon"> <strong class="fa fa-globe"><span class="hide"></span></strong>
			</span>
		</div>
	</div>
	<label class="col-sm-2 control-label"><spring:message code="" text="Lattitude" /></label>
	<div class="col-sm-4">
		<div class="input-group">
			<form:input class="form-control hasDecimal" id="lattitude" path="csmrInfo.lattitude" maxlength="10" disabled="${command.viewMode eq 'Y' ? true : false }" />
			<span class="input-group-addon"> <strong class="fa fa-globe"><span class="hide"></span></strong>
			</span>
		</div>
	</div>
</div>

<div class="form-group" id="fromtoperiod">
	<label class="col-sm-2 control-label"><spring:message code="" text="Connection Date" /><span class="mand">*</span></label>
	<div class="col-sm-4">
		<div class="input-group">
			<form:input class="form-control datepicker " id="csDate" path="csmrInfo.csDate" disabled="${command.taskName eq 'APPROVAL' ? false : true }" />
			<label class="input-group-addon" for="fromdate"><i class="fa fa-calendar"></i><span class="hide">Date</span></label>
		</div>
	</div>
	
	<div class="form-group construct" id="meterManYear">
		<label class="col-sm-2 control-label required-control" for="ManufacturingYear"><spring:message code="" text="Meter Manufacturing Year" /></label>
		<div class="col-sm-4 ">
			<c:set var="baseLookupCode" value="MMY" />
			<form:select path="meterMas.manufacturingYearId" cssClass="form-control chosen-select-no-results"
				class="form-control mandColorClass" id="manufacturingYear" data-rule-required="true" disabled="${command.viewMode eq 'Y' ? true : false}">
					<form:option value=""><spring:message code="water.select" /></form:option>
				<c:forEach items="${command.getReversedLevelData(baseLookupCode)}" var="lookUp">
					<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
				</c:forEach>
			</form:select>
		</div>
	</div>
</div>
<c:if test="${!command.oldBpmVersion}">
<div class="form-group">
	<label class="col-sm-2 control-label prvt" for="plumberName"><spring:message code="water.plumber.licno" /></label>
	<div class="col-sm-4 prvt">
		<form:select path="csmrInfo.plumId" id="plumberName" onchange="showPlumberDetails()" cssClass="form-control chosen-select-no-results" disabled="${command.viewMode eq 'Y' ? true : false }">
			<form:option value="0">Select</form:option>
			<c:forEach items="${command.plumberList}" var="plumber">
				<form:option value="${plumber.plumberId}">${plumber.plumberFullName}</form:option>
			</c:forEach>
		</form:select>
	</div>
	<label class="col-sm-2 control-label"><spring:message code="plum.email" text="Plumber Email-Id" /></label>
	<div class="col-sm-4">
		<form:input name="" type="text" class="form-control" path="" id="plumberEmailId" readonly="true"></form:input>
	</div>
</div>

<div class="form-group">
	<label class="col-sm-2 control-label"><spring:message code="" text="Authority Name" /></label>
	<div class="col-sm-4 govt">
		<form:input name="" type="text" class="form-control govt" path="csmrInfo.authName" id="authName" readonly="" maxlength="100" disabled="${command.viewMode eq 'Y' ? true : false }"></form:input>
	</div>
	<label class="col-sm-2 control-label"><spring:message code="" text="Authority Email-Id" /></label>
	<div class="col-sm-4">
		<form:input name="" type="text" class="form-control" path="csmrInfo.authEmailId" id="authEmailId" maxlength="50" disabled="${command.viewMode eq 'Y' ? true : false }"></form:input>
	</div>
</div>

<div class="form-group">

	<label class="col-sm-2 control-label"><spring:message code="" text="Architect/Consultant Name" /></label>
	<div class="col-sm-4 govt">
		<form:input name="" type="text" class="form-control govt" path="csmrInfo.archtName" id="archtName" readonly="" maxlength="150" disabled="${command.viewMode eq 'Y' ? true : false }"></form:input>
	</div>
	<label class="col-sm-2 control-label"><spring:message code="" text="Architect/Consultant Email-Id" /></label>
	<div class="col-sm-4">
		<form:input name="" type="text" class="form-control" path="csmrInfo.archtEmailId" id="archtEmailId" maxlength="50" disabled="${command.viewMode eq 'Y' ? true : false }"></form:input>
	</div>
</div>
</c:if>

<div class="form-group">
	<label class="col-sm-2 control-label required-control"><spring:message code="" text="Receipt No." /></label>
	<div class="col-sm-2">
		<form:input path="csmrInfo.receiptNo" class="form-control" onblur="getReceiptData()" type="text" id="receiptId" maxlength="15" disabled="${command.viewMode eq 'Y' ? true : false }" />
	</div>
	<label class="col-sm-2 control-label required-control"><spring:message code="" text="SD of Connection" /></label>
	<div class="col-sm-2">
		<form:input path="csmrInfo.securityDeposit" class="form-control hasNumber format" onblur="checkAmount()" type="text" id="sdAmount" maxlength="15" disabled="${command.viewMode eq 'Y' ? true : false }" />
	</div>
	<label class="col-sm-2 control-label"><spring:message code="" text="Out Of Receipt Amount" /></label>
	<div class="col-sm-2">
		<form:input path="" class="form-control" onblur="" type="text" id="recptAmnt" maxlength="15" readonly="true" />
	</div>
</div>

