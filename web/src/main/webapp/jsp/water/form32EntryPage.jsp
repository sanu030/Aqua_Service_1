<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/file-upload.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/water/ComplianceCertiDetails.js"></script>
<script type="text/javascript" src="js/water/form32.js"></script>


<apptags:breadcrumb></apptags:breadcrumb>

<!-- Start Content here -->
<div class="content">
	<!-- Start info box -->
	<div class="widget">
		<div class="widget-header">
			<h2>Form 32</h2>
			<div class="additional-btn">
				<a href="#" data-toggle="tooltip" data-original-title="Help"><i class="fa fa-question-circle fa-lg"></i><span class="hide">Help</span></a>
			</div>
		</div>
		<div class="widget-content padding">
			<form:form action="Form32Generation.html" method="post" class="form-horizontal" name="Form32Generation" id="Form32GenerationEntryPage">
				<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv" style="display: none;"></div>
				<jsp:include page="/jsp/tiles/validationerror.jsp" />





				<input type="hidden" id="appId" value="${command.csmrInfo.apmApplicationId}" />
				<form:hidden path="csmrInfo.ccnCategoryDesc" id="consType" />
				<div class="form-group">
					<label class="control-label col-sm-2"><spring:message code="" text="Application Number" /></label>
					<div class="col-sm-4 ">
						<form:input name="" type="text" class="form-control " path="csmrInfo.apmApplicationId" id="apmApplicationId" readonly="true"></form:input>
					</div>

					<label class="control-label col-sm-2"><spring:message code="" text="Case/File Number" /></label>
					<div class="col-sm-4 ">
						<form:input name="" type="text" class="form-control " path="csmrInfo.csReason" id="caseNumber" readonly="true"></form:input>
					</div>
				</div>

				<div class="form-group">
					<label class="control-label col-sm-2"><spring:message code="" text="Applicant Name" /></label>
					<div class="col-sm-4 ">
						<form:input name="" type="text" class="form-control " path="csmrInfo.csOldName" id="csOldName" readonly="true"></form:input>
					</div>

					<label class="control-label col-sm-2"><spring:message code="" text="Site Address" /></label>
					<div class="col-sm-4 ">
						<form:input name="" type="text" class="form-control " path="csmrInfo.address.csCcnSite" id="csCcnSite" readonly="true"></form:input>
					</div>
				</div>

				<div class="form-group" id="fromtoperiod">
					<label class="col-sm-2 control-label"><spring:message code="" text="Water Connection granted and Meter Connection FixedOn" /></label>
					<div class="col-sm-4">
						<div class="input-group">
							<form:input class="form-control datepicker " id="csDate" path="csmrInfo.csDate" readonly="true" />
							<label class="input-group-addon" for="fromdate"><i class="fa fa-calendar"></i><span class="hide">Date</span></label>
						</div>
					</div>
				</div>


				<div class="form-group">
					<label class="control-label col-sm-2"><spring:message code="" text="MMC Act" /></label>
					<c:set var="baseLookupCode" value="WSC" />
					<apptags:lookupField items="${command.getLevelData(baseLookupCode)}" path="csmrInfo.csSecId" cssClass="form-control" hasChildLookup="false" hasId="true" showAll="false" selectOptionLabelCode="select" isMandatory="true" disabled="true" />

				</div>

				<div class="form-group">

					<label class="control-label col-sm-2"><spring:message code="" text="SAC Number" /></label>
					<div class="col-sm-4 ">
						<form:input name="" type="text" class="form-control " path="csmrInfo.pmPropNo" id="sacNumber" readonly="true"></form:input>
					</div>
				</div>


				<div class="form-group">
					<label class="col-sm-2 control-label" for="cbillingPinCode"><spring:message code="" text="No of flats/ No of Shops" /></label>
					<div class="col-sm-4">
						<form:input name="" type="text" class="form-control hideElement" path="csmrInfo.noOfFlats" id="noOfFlats" disabled="true"></form:input>
					</div>
				</div>
				<div class="form-group">
					<label class="col-sm-2 control-label" for="waterRe"><spring:message code="" text="Water Requirement" /></label>
					<div class="col-sm-4">
						<form:input name="" type="text" class="form-control " path="csmrInfo.csEsWaterReq" id="waterRe" disabled="true"></form:input>
					</div>

				</div>
				<div class="form-group">
					<label class="col-sm-2 control-label" for="dc"><spring:message code="" text="Discharge Capacity" /></label>
					<div class="col-sm-4">
						<form:input name="" type="text" class="form-control " path="csmrInfo.csDisCap" id="csDisCap" disabled="true"></form:input>
					</div>
				</div>
				<div class="form-group">
					<label class="control-label col-sm-2"><spring:message code="" text="Water Supply Zone / Sub Zone" /></label>
					<div class="col-sm-4 ">
						<form:input name="" type="text" class="form-control " path="csmrInfo.csCodDwzId1" id="ZONE" readonly="true"></form:input>
					</div>
				</div>
				<div class="form-group">
					<label class="control-label col-sm-2"><spring:message code="" text="With details of the portion under section MMC Act of the building feeding to and ESC and EWC OR ESC paid for area recovered if any" /></label>
					<div class="col-sm-4 ">
						<form:textarea name="" type="text" class="form-control " path="form32.remark1" id="remark1" ></form:textarea>
					</div>
				</div>
				<div class="form-group">
					<label class="control-label col-sm-2"><spring:message code="" text="Details of occupation Certificate OR Plan C.C. as per which Water Connection is granted on Humanitarian Ground" /></label>
					<div class="col-sm-4 ">
						<form:textarea name="" type="text" class="form-control " path="form32.remark2" id="remark2" ></form:textarea>
					</div>
				</div>

				<div class="form-group">
					<label class="control-label col-sm-2"><spring:message code="" text="Conn. to Suction tank /direct water supply" /></label>
					<div class="col-sm-4 ">
						<form:input name="" type="text" class="form-control " path="form32.connToTank" id="connToTank"></form:input>
					</div>
					<label class="control-label col-sm-2"><spring:message code="" text="Floor" /></label>
					<div class="col-sm-4 ">
						<form:input name="" type="text" class="form-control " path="form32.floor" id="floor"></form:input>
					</div>
				</div>

				<div class="form-group">
					<label class="control-label col-sm-2"><spring:message code="" text="Connection granted from munciple main/ pvt main" /></label>
					<div class="col-sm-4 ">
						<form:input name="" type="text" class="form-control " path="form32.connGrantedFrom" id="connGrantedFrom"></form:input>
					</div>
					<label class="control-label col-sm-2"><spring:message code="" text="Enhanced rate applicable Yes/No" /></label>
					<div class="col-sm-4 ">
						<form:input name="" type="text" class="form-control " path="form32.enhancedRateApplicable" id="enhancedRateApplicable"></form:input>
					</div>
				</div>

				<div class="table-responsive">
					<table class="table table-hover table-bordered table-striped">
						<thead>
							<tr>
								<th>Description</th>
								<th>Receipt No.</th>
								<th>Receipt Date</th>
								<th>Amount</th>
								<th>GL Code</th>
							</tr>

						</thead>
						<tbody>
							<tr>
								<td>Security Deposit</td>
								<td><form:input type="text" class="form-control" path="form32.secuReceiptNo" id="receiptNoSec" onblur="getReceiptData('Security')"></form:input></td>
								<td><form:input type="text" class="form-control" path="" id="receiptDateSec" readonly="true"></form:input></td>
								<td><form:input type="text" class="form-control" path="" id="receiptAmntSec" readonly="true"></form:input></td>
								<td>340200101</td>
							</tr>
							<tr>
								<td>Meter Deposit</td>
								<td><form:input type="text" class="form-control" path="form32.meterReceiptNo" id="receiptNoMet" onblur="getReceiptData('Meter')"></form:input></td>
								<td><form:input type="text" class="form-control" path="" id="receiptDateMet" readonly="true"></form:input></td>
								<td><form:input type="text" class="form-control" path="" id="receiptAmntMet" readonly="true"></form:input></td>
								<td>340800100</td>
							</tr>
							<tr>
								<td>Other Deposit</td>
								<td><form:input type="text" class="form-control" path="form32.otherReceiptNo" id="receiptNoOther" onblur="getReceiptData('OtherTemp')"></form:input></td>
								<td><form:input type="text" class="form-control" path="" id="receiptDateOther" readonly="true"></form:input></td>
								<td><form:input type="text" class="form-control" path="" id="receiptAmntOther" readonly="true"></form:input></td>
								<td>340800200</td>
							</tr>
						</tbody>
					</table>
				</div>

				<div class="form-group">
					<label class="control-label col-sm-2"><spring:message code="" text="Details Of Connection granted and meter fixed On date :" /></label>
					<div class="col-sm-2 ">
						<form:input name="" type="text" class="form-control datepicker" path="form32.connGrantOn" id="connGrantOn" value="${command.csmrInfo.csDate}"></form:input>
					</div>
					<label class="control-label col-sm-2"><spring:message code="" text="Built up area in Meter sq. Residential" /></label>
					<div class="col-sm-2">
						<form:input name="" type="text" class="form-control " path="form32.builtupAreaRes" id="builtupAreaRes"></form:input>
					</div>
					<label class="control-label col-sm-2"><spring:message code="" text="Built up area in Meter sq. Non-Residential" /></label>
					<div class="col-sm-2">
						<form:input name="" type="text" class="form-control " path="form32.builtupAreaNonRes" id="builtupAreaNonRes"></form:input>
					</div>
				</div>

				<div class="table-responsive">
					<table class="table table-hover table-bordered table-striped">
						<thead>
							<tr>
								<th colspan="2">Connection Size</th>
								<th rowspan="2">Meter Size</th>
								<th rowspan="2">Meter Number</th>
								<th rowspan="2">I.R.</th>
								<th rowspan="2">Meter make</th>
								<th rowspan="2">M/P</th>
								<th rowspan="2">Meter Location</th>
								<th colspan="2">CCN Cut-Off Size</th>
							</tr>
							<tr>
								<th>Extrn</th>
								<th>Intrn</th>
								<th></th>
								<th></th>
							</tr>
						</thead>
						<tbody>
							<c:forEach var="link" varStatus="status" items="${command.form32.form32DetList}">
								<tr>
									<td><form:input type="text" class="form-control hasNumber" path="form32.form32DetList[${status.count-1}].cnSizeExt" id="cnSizeExt${status.count-1}"></form:input></td>
									<td><form:input type="text" class="form-control hasNumber" path="form32.form32DetList[${status.count-1}].cnSizeInt" id="cnSizeInt${status.count-1}"></form:input></td>
									<td><form:input type="text" class="form-control hasNumber" path="form32.form32DetList[${status.count-1}].meterSize" id="meterSize${status.count-1}"></form:input></td>
									<td><form:input type="text" class="form-control hasNumber" path="form32.form32DetList[${status.count-1}].meterNo" id="meterNo${status.count-1}"></form:input></td>
									<td><form:input type="text" class="form-control hasNumber" path="form32.form32DetList[${status.count-1}].iR" id="iR${status.count-1}"></form:input></td>
									<td><form:input type="text" class="form-control" path="form32.form32DetList[${status.count-1}].meterMake" id="meterMake${status.count-1}"></form:input></td>
									<td><form:input type="text" class="form-control" path="form32.form32DetList[${status.count-1}].meterOwnerShip" id="meterOwnerShip${status.count-1}"></form:input></td>
									<td><form:input type="text" class="form-control" path="form32.form32DetList[${status.count-1}].meterLoc" id="meterLoc${status.count-1}"></form:input></td>
									<td><form:input type="text" class="form-control hasNumber" path="form32.form32DetList[${status.count-1}].cutOffSzExt" id="cutOffSzExt${status.count-1}"></form:input></td>
									<td><form:input type="text" class="form-control hasNumber" path="form32.form32DetList[${status.count-1}].cutOffSzInt" id="cutOffSzInt${status.count-1}"></form:input></td>
								</tr>
							</c:forEach>
						</tbody>
					</table>
				</div>



				<div class="form-group">
					<label class="control-label col-sm-2"><spring:message code="" text="Billing Frequency" /></label>
					<c:set var="baseLookupCode" value="FEQ" />
					<apptags:lookupField items="${command.getLevelData(baseLookupCode)}" path="csmrInfo.fqID" cssClass="form-control" hasChildLookup="false" hasId="true" showAll="false" selectOptionLabelCode="select" isMandatory="true" disabled="true" />

				</div>

				<div class="form-group LD">
					<label class="col-sm-2 control-label" for="cbillingRoadName"><spring:message code="" text="Group Code" /></label>
					<div class="col-sm-4">
						<form:input name="" type="text" class="form-control " path="csmrInfo.groupCode" id="groupCode" readonly="true"></form:input>
					</div>
				</div>

				<div class="form-group LD">

					<label class="col-sm-2 control-label" for="cbillingRoadName"><spring:message code="" text="Rate Code" /></label>
					<div class="col-sm-4">
						<form:input name="" type="text" class="form-control " path="csmrInfo.rateCode" id="rateCode" readonly="true"></form:input>
					</div>

				</div>

				<div class="form-group LD">
					<label class="col-sm-2 control-label" for="cbillingRoadName"><spring:message code="" text="Sewerage Charges" /></label>
					<div class="col-sm-4">
						<form:input name="" type="text" class="form-control " path="csmrInfo.sewerageChrAlwd" id="sewerageChrAlwd" readonly="true"></form:input>
					</div>
				</div>

				<div class="form-group">

					<label class="control-label col-sm-2"><spring:message code="" text="Binder" /></label>
					<div class="col-sm-4 ">
						<form:select path="csmrInfo.csCodDwzId2" cssClass="form-control chosen-select-no-results" id="binder" disabled="true">
							<form:option value="0">Select</form:option>

							<c:forEach items="${command.findBinderList}" var="lookUp">
								<form:option value="${lookUp.lookUpId}">${lookUp.lookUpCode}</form:option>
							</c:forEach>
						</form:select>
					</div>
					<label class="control-label col-sm-2"><spring:message code="" text="Folio" /></label>
					<div class="col-sm-4 ">
						<form:input name="" type="text" class="form-control hasNumber"  path="csmrInfo.csCodDwzId3" id="folio" maxlength="3" disabled="true"></form:input>
					</div>
				</div>
				<%-- <div class="form-group">
					<label class="control-label col-sm-2"><spring:message code="" text="Compounded Rate Code" /></label>
					<div class="col-sm-4 ">
						<form:input name="" type="text" class="form-control " path="form32.compRateCode" id="compRateCode"></form:input>
					</div>
					<label class="control-label col-sm-2"><spring:message code="" text="Compounded Requirement" /></label>
					<div class="col-sm-4 ">
						<form:input name="" type="text" class="form-control hasDecimal" path="form32.compRequirement" id="compRequirement"></form:input>
					</div>
				</div>

				<div class="form-group">
					<label class="control-label col-sm-2"><spring:message code="" text="Pro-rata Rate Code" /></label>
					<div class="col-sm-4 ">
						<form:input name="" type="text" class="form-control " path="form32.proRateCode" id="proRateCode"></form:input>
					</div>
					<label class="control-label col-sm-2"><spring:message code="" text="Pro-rata Requirement" /></label>
					<div class="col-sm-4 ">
						<form:input name="" type="text" class="form-control hasDecimal" path="form32.proRequirement" id="proRequirement"></form:input>
					</div>
				</div> --%>

				<div class="form-group">
					<label class="col-sm-2 control-label" for="cbillingRoadName"><spring:message code="" text="CCN Status" /></label>
					<div class="col-sm-4">
						<form:input name="" type="text" class="form-control" path="csmrInfo.csCcnStatus" id="csCcnStatus" readonly="true" maxlength="4" disabled="true"></form:input>
					</div>
				</div>

				<div class="form-group">
					<label class="col-sm-2 control-label" for="cbillingRoadName"><spring:message code="" text="CCN Link" /></label>
					<div class="col-sm-4">
						<form:input name="" type="text" class="form-control" path="form32.ccnLinks" id="ccnLink"></form:input>
					</div>
				</div>

				<div class="form-group ">
					<label class="col-sm-2 control-label" for="cbillingRoadName"><spring:message code="" text="connection Code Number" /></label>
					<div class="col-sm-4">
						<form:input name="" type="text" class="form-control " path="csmrInfo.csCcn" id="csCcn"></form:input>
					</div>
				</div>
































































































				<%-- <apptags:CheckerActionForNewWater hideRejection="true" hideFinalRejection="true" ></apptags:CheckerActionForNewWater> --%>

				<div class="text-center">
					<form:button type="button" class="btn btn-blue-2" onclick="saveform32(this)" id="submitdiv">
						<spring:message code="water.btn.submit" />
					</form:button>
					<input type="button" class="btn btn-danger" onclick="window.location.href='AdminHome.html'" value="<spring:message code="water.btn.cancel"/>" />
				</div>
			</form:form>
		</div>
	</div>
</div>

