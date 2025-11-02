<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/file-upload.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/water/EditConnectionDetailsOfCcnMaster.js"></script>
<script type="text/javascript" src="js/workflow/chekerAction.js"></script>

<apptags:breadcrumb></apptags:breadcrumb>
<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>Connection Master Edit</h2>
			<%-- <apptags:helpDoc url="NewWaterApproval.html"></apptags:helpDoc> --%>
		</div>
		<div class="widget-content padding">
			<div class="mand-label clearfix">
				<span><spring:message code="water.fieldwith" /> <i class="text-red-1">*</i> <spring:message code="water.ismandtry" /> </span>
			</div>
			<form:form action="EditConnectionMaster.html" class="form-horizontal form" name="EditConnectionMaster" id="EditConnectionMaster">
			<input type="hidden" id="editValue" value="${command.viewMode}">
				<jsp:include page="/jsp/tiles/validationerror.jsp" />

				<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv"></div>

				<div class="form-group">
					<label for="" class="col-sm-2 control-label">CCN Number<span class="mand">*</span></label>
					<div class="col-sm-4">
						<form:input name="" class="form-control edit" type="text" maxlength="10" value="" id="oldCcnNumber" path="csmrInfo.csCcn" />
					</div>
				</div>

				<div class="form-group">
					<label class="control-label col-sm-2"><spring:message code="" text="Water Supply Zone" /><span class="mand">*</span></label>
					<div class="col-sm-4 ">
						<form:input name="" type="text" class="form-control edit " path="csmrInfo.csCodDwzId1" id="ZONE" maxlength="4" data-rule-required="true"></form:input>
					</div>

					<label class="col-sm-2 control-label"><spring:message code="" text="Connection Type" /><span class="mand">*</span></label>
					<div class="col-sm-4">
						<c:set var="baseLookupCode" value="WSN" />
						<form:select path="csmrInfo.slumNonSlum" class="form-control edit mandColorClass" id="slumNonSlum" data-rule-required="true">
							<form:option value="0">	Select </form:option>
							<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
								<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
							</c:forEach>
						</form:select>
					</div>
				</div>

				<div class="form-group">

					<label class="control-label col-sm-2"><spring:message code="" text="Binder" /><span class="mand">*</span></label>
					<div class="col-sm-4 ">
						<form:input name="" type="text" class="form-control edit hasNumber " path="csmrInfo.csCodDwzId2" id="Binder" data-rule-required="true" maxlength="3"></form:input>

					</div>
					<label class="control-label col-sm-2"><spring:message code="" text="Folio" /><span class="mand">*</span></label>
					<div class="col-sm-4 ">
						<form:input name="" type="text" class="form-control edit hasNumber " path="csmrInfo.csCodDwzId3" id="folio" data-rule-required="true" maxlength="3"></form:input>
					</div>
				</div>

				<div class="form-group">
					<label class="control-label col-sm-2"><spring:message code="" text="Frequency" /><span class="mand">*</span></label>
					<c:set var="baseLookupCode" value="FEQ" />
					<apptags:lookupField items="${command.getLevelData(baseLookupCode)}" path="csmrInfo.fqID" cssClass="form-control edit" hasChildLookup="false" hasId="true" showAll="false" selectOptionLabelCode="select" isMandatory="true" />

					<label class="control-label col-sm-2"><spring:message code="" text="Section Code" /><span class="mand">*</span></label>
					<c:set var="baseLookupCode" value="WSC" />
					<apptags:lookupField items="${command.getLevelData(baseLookupCode)}" path="csmrInfo.csSecId" cssClass="form-control edit" hasChildLookup="false" hasId="true" showAll="false" selectOptionLabelCode="select" isMandatory="true" />

				</div>

				<div class="form-group">
					<label class="col-sm-2 control-label" for="waterRe"><spring:message code="" text="Water Requirement" /><span class="mand">*</span></label>
					<div class="col-sm-4">
						<form:input name="" type="text" class="form-control edit " path="csmrInfo.csEsWaterReq" id="waterRe"></form:input>
					</div>


					<label class="col-sm-2 control-label" for="cbillingRoadName"><spring:message code="" text="C10 KL" /></label>
					<div class="col-sm-4">
						<form:input name="" type="text" readonly="true" class="form-control edit hasNumber" path="csmrInfo.csQuotaKl" id="csQuotaKl"></form:input>
					</div>

				</div>

				<div class="form-group">
					<label class="col-sm-2 control-label" for="cbillingRoadName"><spring:message code="" text="Physical Connection Date" /></label>
					<div class="col-sm-4">

						<div class="input-group">
							<form:input name="" type="text" class="form-control edit datepicker" path="csmrInfo.connectionDate" id="csDAte" readonly="true" />
							<label class="input-group-addon" for="fromdate"><i class="fa fa-calendar"></i><span class="hide">Date</span></label>
						</div>


					</div>

					<label class="col-sm-2 control-label" for="cbillingRoadName"><spring:message code="" text="Discharge Capacity" /></label>
					<div class="col-sm-4">
						<form:input name="" type="text" class="form-control edit" path="csmrInfo.csDisCap" id="disCap"></form:input>
					</div>
				</div>

				<div class="form-group">

					<label class="col-sm-2 control-label" for="cbillingRoadName"><spring:message code="" text="Link CCN Number" /></label>
					<div class="col-sm-4">
						<form:input name="" type="text" class="form-control edit" path="csmrInfo.csLink" id="ccnNUmberLink" readonly="true"></form:input>
					</div>

					<label class="col-sm-2 control-label" for=""><spring:message code="" text="CCN Status Type" /></label>
					<c:set var="baseLookupCode" value="CST" />
					<apptags:lookupField items="${command.getLevelData(baseLookupCode)}" path="ccnStatus" cssClass="form-control edit" hasChildLookup="false" hasId="true" showAll="false" selectOptionLabelCode="select" isMandatory="true" changeHandler="changeCCNStatus();" />


				</div>
				<div class="form-group">
					<label class="col-sm-2 control-label" for="cbillingRoadName"><spring:message code="" text="CCN Status" /></label>
					<div class="col-sm-4">
						<form:input name="" type="text" class="form-control edit" path="csmrInfo.csCcnStatus" maxlength="4" id="csCcnStatus"></form:input>
					</div>


					<label class="col-sm-2 control-label" for="cbillingPinCode"><spring:message code="" text="No of flats" /></label>
					<div class="col-sm-4">
						<form:input name="" type="text" class="form-control edit hideElement" maxlength="3" path="csmrInfo.noOfFlats" id="noOfFlats"></form:input>
					</div>
				</div>

				<div class="form-group">
					<label class="col-sm-2 control-label required-control" for="csCcnsize"><spring:message code="water.ConnectionSize" /></label>

					<c:set var="baseLookupCode" value="CSZ" />
					<apptags:lookupField items="${command.getLevelData(baseLookupCode)}" path="csmrInfo.csCcnSize" cssClass="form-control edit changeParameterClass" hasChildLookup="false" hasId="true" showAll="false" selectOptionLabelCode="select" isMandatory="true" />

					<apptags:lookupFieldSet baseLookupCode="CCG" hasId="true" showOnlyLabel="false" pathPrefix="csmrInfo.csCcnCategory" isMandatory="true" hasLookupAlphaNumericSort="true" hasSubLookupAlphaNumericSort="true" cssClass="form-control edit changeParameterClass" />
				</div>

				<div class="form-group ">
					<apptags:lookupFieldSet baseLookupCode="TRF" hasId="true" showOnlyLabel="false" pathPrefix="csmrInfo.csTrmGroup" isMandatory="true" hasLookupAlphaNumericSort="true" hasSubLookupAlphaNumericSort="true" cssClass="form-control edit changeParameterClass" />


					<label class="col-sm-2 control-label required-control" for="csCcnsize"><spring:message code="" text="Group Category" /></label>

					<c:set var="baseLookupCode" value="WGC" />
					<apptags:lookupField items="${command.getLevelData(baseLookupCode)}" path="csmrInfo.groupCategory" cssClass="form-control edit changeParameterClass" hasChildLookup="false" hasId="true" showAll="false" selectOptionLabelCode="select" isMandatory="true" changeHandler="callBRMSForRateGroup();" />

				</div>

				<div class="form-group">
					<label class="col-sm-2 control-label" for="cbillingPinCode"><spring:message code="" text="Water Charges Rule" /></label>
					<c:set var="baseLookupCode" value="WCR" />
					<apptags:lookupField items="${command.getLevelData(baseLookupCode)}" path="csmrInfo.rule" cssClass="form-control edit chosen-select-no-results" hasChildLookup="false" hasId="true" showAll="false" selectOptionLabelCode="select" isMandatory="true" changeHandler="callBRMSForRateGroup();" />
					<label class="col-sm-2 control-label" for="cbillingPinCode"><spring:message code="" text="Seasonal Activity" /></label>

					<div class="col-sm-4">
						<form:input name="" type="text" class="form-control edit " path="csmrInfo.seasonalActivity" id="seasonalActivity" readonly="true"></form:input>
					</div>

				</div>


				<div class="form-group">
					<label class="col-sm-2 control-label" for="cbillingRoadName"><spring:message code="" text="Group Code" /></label>
					<div class="col-sm-4">
						<form:input name="" type="text" class="form-control edit " path="csmrInfo.groupCode" id="groupCode" readonly="true"></form:input>
					</div>

					<label class="col-sm-2 control-label" for="cbillingRoadName"><spring:message code="" text="Rate Code" /></label>
					<div class="col-sm-4">
						<form:input name="" type="text" class="form-control edit " path="csmrInfo.csRateCode" id="rateCode" readonly="true"></form:input>
					</div>

				</div>

				<div class="form-group">
					<label class="col-sm-2 control-label" for="cbillingRoadName"><spring:message code="" text="Meter/Non Meter" /></label>
					<div class="col-sm-4">
						<form:input name="" type="text" class="form-control edit " path="csmrInfo.meterNonMeter" id="meterNonMeter" readonly="true"></form:input>
					</div>

					<label class="col-sm-2 control-label" for="cbillingRoadName"><spring:message code="" text="Billing Rule" /></label>
					<div class="col-sm-4">
						<form:input name="" type="text" class="form-control edit" path="csmrInfo.billingRule" id="billingRule" readonly="true"></form:input>
					</div>

				</div>

				<div class="form-group">
					<label class="col-sm-2 control-label" for="cbillingRoadName"><spring:message code="" text="Sewerage Charges Allowed" /></label>
					<div class="col-sm-4">
						<form:input name="" type="text" class="form-control edit " path="csmrInfo.sewerageChrAlwd" id="sewerageChrAlwd" readonly="true"></form:input>
					</div>

					<label class="col-sm-2 control-label" for="cbillingRoadName"><spring:message code="" text="FIFO" /></label>
					<div class="col-sm-4">
						<form:input name="" type="text" class="form-control edit" path="csmrInfo.fifo" id="fifo" readonly="true"></form:input>
					</div>
				</div>



				<div class="form-group">
					<label class="col-sm-2 control-label" for="cbillingPinCode"><spring:message code="" text="Meter Number" /></label>
					<div class="col-sm-4 ">
						<form:input name="" type="text" class="form-control edit" path="csmrInfo.meterNo" id="meterNo" readonly="true"></form:input>
					</div>
					
					<c:if test="${command.csmrInfo.mmOwnerShip eq 'P'}">
						<div class="form-group">
							<label class="col-sm-2 control-label "><spring:message code="" text="Meter Manufacturing Year"></spring:message></label>
							<div class="col-sm-4">
								<form:input path="csmrInfo.manufacturingYear" type="text" class="form-control" id="mmYear" disabled="true"></form:input>
							</div>
						</div>
					</c:if>
				</div>

				<div class="form-group">
					<label class="col-sm-2 control-label" for="MeterOwnership"><spring:message code="" text="Meter Ownership" /></label>
					<div class="col-sm-4">
						<form:input name="" type="text" class="form-control edit" path="csmrInfo.mmOwnerShip" readonly="true" id="meterOwnerShip"></form:input>
					</div>
					<label class="col-sm-2 control-label" for="Metermake"><spring:message code="" text="Meter Make" /></label>
					<div class="col-sm-4 ">
						<form:input name="" type="text" class="form-control edit" path="csmrInfo.mmMake" readonly="true" id="meterMake"></form:input>
					</div>
				</div>
				<div class="form-group">
					<label class="col-sm-2 control-label" for="MeterOwnership"><spring:message code="" text="Meter Initial Reading" /></label>
					<div class="col-sm-4">
						<form:input name="" type="text" class="form-control edit" path="csmrInfo.initialReading" readonly="true" id="initilaReading"></form:input>
					</div>
					<label class="col-sm-2 control-label" for="Metermake"><spring:message code="" text="Meter Max Reading" /></label>
					<div class="col-sm-4 ">
						<form:input name="" type="text" class="form-control edit" path="csmrInfo.actualReading" readonly="true" id="maxReading"></form:input>
					</div>
				</div>

				<div class="form-group">
					<label class="col-sm-2 control-label" for="cbillingRoadName"><spring:message code="" text="Meter Size" /></label>
					<div class="col-sm-4">
						<form:input name="" type="text" class="form-control edit" path="csmrInfo.mmMtrSize" id="meterSize" readonly="true"></form:input>
					</div>
					<label class="col-sm-2 control-label" for="cbillingPinCode"><spring:message code="" text="Actual Meter Size" /></label>
					<c:set var="baseLookupCode" value="MSZ" />
					<apptags:lookupField items="${command.getLevelData(baseLookupCode)}" path="csmrInfo.csMeterSize" cssClass="form-control edit" hasChildLookup="false" hasId="true" showAll="false" selectOptionLabelCode="select" isMandatory="true" />
				</div>



				<div class="form-group" id="fromtoperiod">
					<label class="col-sm-2 control-label"><spring:message code="" text="Subsidy From Date" /></label>
					<div class="col-sm-4">
						<div class="input-group">
							<form:input class="form-control edit datepicker " id="fromdate" path="csmrInfo.csFromDt" readonly="true" />
							<label class="input-group-addon" for="fromdate"><i class="fa fa-calendar"></i><span class="hide">Date</span></label>
						</div>
					</div>
					<label class="col-sm-2 control-label"><spring:message code="" text="Subsidy To Date" /></label>
					<div class="col-sm-4">
						<div class="input-group">
							<form:input class="form-control edit datepicker" id="todate" path="csmrInfo.csToDt" readonly="true" />
							<label class="input-group-addon" for="todate"><i class="fa fa-calendar"></i><span class="hide">Date</span></label>
						</div>
					</div>
				</div>
				<!--defect:-#34058  Start-GST Number Added By Manish Chaurasiya  -->
				<div class="form-group">
					<apptags:input labelCode="GST Number" path="csmrInfo.csGstNo" maxlegnth="15" cssClass="edit "></apptags:input>
					<label class="col-sm-2 control-label" for=""><spring:message code="" text="File No." /></label>
						<div class="col-sm-4">
							<form:input name="" type="text" class="form-control" path="csmrInfo.csCaseN" id="csCaseN" readonly="true"></form:input>
						</div>
				</div>
				<!--defect:-#34058  End-->

				<%---------------------------------Checker option Start----------------------------------------%>
				<div class="panel panel-default">
					<div class="panel-heading">
						<h4 class="panel-title">
							<a data-toggle="collapse" class="" data-parent="#accordion_single_collapse" href="#CheckAction"><spring:message code="workflow.checkAct.userAct" /></a>
						</h4>
					</div>

					<c:if test="${command.viewMode ne 'Initiator'}">
						<%-- 	<apptags:CheckerAction hideForward="true"></apptags:CheckerAction> --%>

						<c:set var="radioButtonsRequired" value="Approve" />
						<c:set var="radioButtonsRequiredVal" value="APPROVED" />

						<c:if test="${!hideRejection}">
							<c:set var="radioButtonsRequired" value="${radioButtonsRequired},Reject" />
							<c:set var="radioButtonsRequiredVal" value="${radioButtonsRequiredVal},REJECTED" />
						</c:if>
						<c:if test="${!hideSendback}">
							<c:set var="radioButtonsRequired" value="${radioButtonsRequired},Send Back" />
							<c:set var="radioButtonsRequiredVal" value="${radioButtonsRequiredVal},SEND_BACK" />
						</c:if>

						<div class="panel-body">
							<div class="form-group">
								<apptags:radio cssClass="addInfo" radioLabel="${radioButtonsRequired}" radioValue="${radioButtonsRequiredVal}" labelCode="work.estimate.approval.decision" path="workflowActionDto.decision" changeHandler="loadDataBasedOnDecision(this)"></apptags:radio>
							</div>
						</div>
					</c:if>
					<c:if test="${command.viewMode eq 'Initiator'}">
						<input type="hidden" value="SUBMITTED" id="decisionInitiator">
						<form:hidden path="workflowActionDto.decision" value="SUBMITTED" />
						<form:hidden id="selectedServerEvent" path="" value="${command.workflowActionDto.sendBackToGroup}_${command.workflowActionDto.sendBackToLevel}" />
					</c:if>
					<%-- <div class="form-group padding-top-20">
						<apptags:textArea labelCode="workflow.checkAct.remark" path="workflowActionDto.comments" isMandatory="true" cssClass="mandColorClass comment" maxlegnth="200" />
					</div> --%>

				</div>
				<%---------------------------------Checker option End----------------------------------------%>

				<div class="text-center">
					<form:button type="button" class="btn btn-blue-2" onclick="saveOrUpdate(this)" id="submitBtn">
						<spring:message code="water.btn.submit" />
					</form:button>
					<input type="button" class="btn btn-danger" onclick="window.location.href='AdminHome.html'" value="<spring:message code="water.btn.cancel"/>" />
				</div>


			</form:form>
		</div>
	</div>
</div>
