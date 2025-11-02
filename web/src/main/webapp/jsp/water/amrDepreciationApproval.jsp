<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/file-upload.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/water/amrDepreciation.js"></script>
<script type="text/javascript" src="js/workflow/chekerAction.js"></script>

<apptags:breadcrumb></apptags:breadcrumb>
<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>AMR Depreciation</h2>
			<apptags:helpDoc url="amrDepreciation.html"></apptags:helpDoc>
		</div>
		<div class="widget-content padding">
			<div class="mand-label clearfix">
				<span><spring:message code="water.fieldwith" /> <i class="text-red-1">*</i> <spring:message code="water.ismandtry" /> </span>
			</div>
			<form:form action="amrDepreciation.html" commandName="command" class="form-horizontal form" method="post" name="amrDepreciation" id="amrDepreciationForm">
				<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv" style="display: none;"></div>
				<jsp:include page="/jsp/tiles/validationerror.jsp" />
				<input type="hidden" id="designation" value="${userSession.employee.designation.dsgshortname}">
				<input type="hidden" id="billNo" value="${command.amrDepreciationDto.billNo}">
				<c:set var="viewMode" value="${command.approvalMode}"></c:set>
				<form:hidden path="error" id="error" />
				<form:hidden path="amrDepreciationDto.depreciationMode" id="depreciationMode" />
				<div class="form-group ">
					<label class="col-sm-2 control-label required-control construct" for=""><spring:message code="" text="CCN Number" /></label>
					<div class="col-sm-4 construct">
						<form:input name="" type="text" class="form-control" path="amrDepreciationDto.csCcn" id="csCcN" maxlength="15" disabled="true"></form:input>
					</div>
				</div>
				<div class="form-group ">
					<label class="col-sm-2 control-label required-control construct" for=""><spring:message code="" text="Meter Number" /></label>
					<div class="col-sm-4 construct">
						<form:input name="" type="text" class="form-control" path="amrDepreciationDto.meterNo" id="meterNo" maxlength="15" disabled="true"></form:input>
					</div>
				</div>
				<div class="form-group ">
					<label class="col-sm-2 control-label required-control" for="MeterOwnership"><spring:message code="" text="Meter Ownership" /></label>
					<div class="col-sm-4">
						<c:set var="baseLookupCode" value="WMO" />
						<form:select path="amrDepreciationDto.mtrOwnrship" class="form-control" id="meterOwnerShip" disabled="true">
							<form:option value="0">
								<spring:message code="water.select" />
							</form:option>
							<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
								<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
							</c:forEach>
						</form:select>
					</div>

					<label class="col-sm-2 control-label required-control" for="Metermake"><spring:message code="" text="Meter Make" /></label>
					<div class="col-sm-4">
						<c:set var="baseLookupCode" value="MMK" />
						<form:select path="amrDepreciationDto.mtrMake" class="form-control" id="meterMake" disabled="true">
							<form:option value="0">
								<spring:message code="water.select" />
							</form:option>
							<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
								<c:if test="${fn:contains(lookUp.lookUpCode, 'ACTARIS') or fn:contains(lookUp.lookUpCode, 'ITRON') or fn:contains(lookUp.lookUpCode, 'CHETAS') or fn:contains(lookUp.lookUpCode, 'ARAD')}">
									<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
								</c:if>
							</c:forEach>

						</form:select>
					</div>
				</div>

				<div class="form-group ">
					<label class="col-sm-2 control-label required-control"><spring:message code="" text="Meter Installation Date" /></label>
					<div class="col-sm-4">
						<div class="input-group">
							<form:input class="form-control datepicker" id="mmInstallDate" path="amrDepreciationDto.mtrInstallationDate" disabled="true" />
							<label class="input-group-addon" for="todate"><i class="fa fa-calendar"></i><span class="hide">Date</span></label>
						</div>
					</div>

					<label class="col-sm-2 control-label required-control" for="cbillingPinCode"><spring:message code="" text=" Meter Size" /></label>
					<c:set var="baseLookupCode" value="MSZ" />
					<apptags:lookupField items="${command.getLevelData(baseLookupCode)}" path="amrDepreciationDto.mtrSize" cssClass="form-control" hasChildLookup="false" hasId="true" showAll="false" selectOptionLabelCode="select" isMandatory="true" disabled="true" />
				</div>

				<div class="form-group ">
					<label class="col-sm-2 control-label required-control"><spring:message code="" text="Meter Inspection Date" /></label>
					<div class="col-sm-4">
						<div class="input-group">
							<form:input class="form-control datepicker" id="mmInspectionDate" path="amrDepreciationDto.mtrInspectionDate" disabled="${viewMode eq 'Y' ? true : false }" onchange="getCharges()" />
							<label class="input-group-addon" for="todate"><i class="fa fa-calendar"></i><span class="hide">Date</span></label>
						</div>
					</div>

					<label class="col-sm-2 control-label"><spring:message code="" text="Ms Remark" /></label>
					<div class="col-sm-4">
						<form:textarea class="form-control limitText" id="remark" path="amrDepreciationDto.remark" disabled="true" maxlegnth="500" onkeypress="limitText()"/>
					</div>
				</div>


				<div class="form-group ">
					<label class="col-sm-2 control-label required-control"><spring:message code="" text="Amr Depreciation Reason" /></label>
					<div class="col-sm-4">
						<form:select path="amrDepreciationDto.depreciationReason" type="text" class="form-control" id="reasonOfDepreciation" onchange="getCharges()" disabled="${viewMode eq 'Y' ? true : false }">
							<form:option value="0">Select</form:option>
							<form:option value="STOLEN">For Stolen AMR</form:option>
							<form:option value="DAMAGE">For Damage/Tampered AMR</form:option>
						</form:select>
					</div>
					
					<label class="col-sm-2 control-label required-control"><spring:message code="" text="Connection Date" /></label>
					<div class="col-sm-4">
						<div class="input-group">
							<form:input class="form-control datepicker" id="csDate" path="amrDepreciationDto.csDate" disabled="true" />
							<label class="input-group-addon" for="csDate"><i class="fa fa-calendar"></i><span class="hide">Date</span></label>
						</div>
					</div>

				</div>

				<div class="form-group">
					<label class="col-sm-2 control-label "><spring:message code="" text="Meter Age" /></label>
					<div class="col-sm-4">
						<form:input name="" type="text" class="form-control" path="amrDepreciationDto.mtrAge" id="mtrAge" maxlength="4" readonly="true"></form:input>
					</div>
					<label class="col-sm-2 control-label "><spring:message code="" text="AMR Depreciation Charges" /></label>
					<div class="col-sm-4">
						<form:input name="" type="text" class="form-control" path="amrDepreciationDto.depreciationCost" id="depreciationCost" readonly="true"></form:input>
					</div>
				</div>


			<c:if test="${not empty command.documentsList }">
				<div class="panel panel-default">
					<div class="panel-heading">
						<h4 class="panel-title">
							<a class="collapsed"><spring:message code="checklistVerification.tableCaption" /> </a>
						</h4>
					</div>
					<div id="checkListDocs">
						<div class="panel-body">
							<table class="table table-hover table-bordered table-striped">
								<tr>
									<th><spring:message code="checklistVerification.srNo" /></th>
									<th><spring:message code="checklistVerification.document" /></th>
									<th><spring:message code="checklistVerification.fileName" /></th>
									<%-- <th><spring:message code="checklist.remark" text="Remark"/></th>  --%>
								</tr>

								<c:forEach var="singleDoc" items="${command.documentsList}" varStatus="count">
									<c:if test="${count.index eq 0}">
										<input type="hidden" value=" ${fn:length(command.documentsList)}" id="attSize">
									</c:if>
									<tr>
										<td>${count.count}</td>
										<td>${singleDoc.lookUpDesc}</td>
										<td class="row1"><c:set var="links" value="${fn:split(singleDoc.defaultVal,',')}" /> <c:forEach items="${singleDoc.defaultVal}" var="download" varStatus="status">
												<apptags:filedownload filename="${singleDoc.lookUpCode}" dmsDocId="${singleDoc.lookUpType}" filePath="${download}" actionUrl="ProcessApproval.html?Download"></apptags:filedownload>
											</c:forEach></td>

									</tr>
								</c:forEach>
							</table>

						</div>
					</div>
				</div>
			</c:if>
				<div class="form-group margin-top-20" id="remarkId">
				<c:if test="${not empty command.remarkList }">
					<c:forEach var="remarks" items="${command.remarkList}" varStatus="status">
						<div class="form-group">
							<label for="" class="col-sm-2 control-label "><spring:message code="" text="${command.desgnNameList[status.index]} Remark" /></label>
							<div class="col-sm-10">
								<input type="text" value="${command.remarkList[status.index]}" class="form-control margin-bottom-5" readonly="readonly" />
							</div>
						</div>
					</c:forEach>
					</c:if>
				</div>

				<%---------------------------------Checker option Start----------------------------------------%>
				<div class="panel panel-default">
					<div class="panel-heading">
						<h4 class="panel-title">
							<a data-toggle="collapse" class="" data-parent="#accordion_single_collapse" href="#CheckAction"><spring:message code="workflow.checkAct.userAct" /></a>
						</h4>
					</div>

					<c:if test="${command.approvalMode eq 'Y'}">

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
					<c:if test="${command.approvalMode eq 'N'}">
						<input type="hidden" value="SUBMITTED" id="decisionInitiator">
						<form:hidden path="workflowActionDto.decision" id="decision1" value="SUBMITTED" />
						<form:hidden id="selectedServerEvent" path="" value="${command.workflowActionDto.sendBackToGroup}_${command.workflowActionDto.sendBackToLevel}" />
					</c:if>
					<div class="form-group padding-top-20">
						<apptags:textArea labelCode="workflow.checkAct.remark" path="workflowActionDto.comments" isMandatory="true" cssClass="mandColorClass comment" maxlegnth="200" />
					</div>

					<div class="form-group">
						<label class="col-sm-2 control-label"><spring:message code="workflow.checkAct.AttchDocument" /></label>
						<div class="col-sm-4">
							<apptags:formField fieldType="7" fieldPath="" showFileNameHTMLId="true" labelCode="upload.note" fileSize="CHECK_COMMOM_MAX_SIZE" isMandatory="false" maxFileCount="CHECKLIST_MAX_UPLOAD_COUNT" validnFunction="CHECK_LIST_VALIDATION_EXTENSION_AQUA" currentCount="0">
							</apptags:formField>
							<label class=" col-sm-8 text-bold text-small" for=""> <spring:message code="upload.note" text="(Scan all required documents and upload in single file . Max Size Upto 20 MB)" />
							</label>
						</div>
					</div>

				</div>
				<%---------------------------------Checker option End----------------------------------------%>


				<div class="text-center padding-top-20">
					<form:button type="button" class="btn btn-blue-2" onclick="saveApproval(this)" id="submitdiv">
						<spring:message code="" text="Submit" />
					</form:button>
					<input type="button" class="btn btn-danger" onclick="window.location.href='AdminHome.html'" value="<spring:message code="water.btn.cancel" text="Back"/>" />
				</div>
			</form:form>
		</div>
	</div>
</div>
