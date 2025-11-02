<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>

<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/asset/assetRetirement.js"></script>
<div class="pagediv">
	<apptags:breadcrumb></apptags:breadcrumb>
	<div class="content animated top">
		<div class="widget">
			<div class="widget-header">
				<h2>
					<spring:message code="asset.retire.header" text="Asset Retirement" />
				</h2>
				<div class="additional-btn">
					<a href="#" data-toggle="tooltip" data-original-title="Help"><i
						class="fa fa-question-circle fa-lg"></i><span class="hide"><spring:message
								code="asset.information.help" /></span></a>
				</div>
			</div>
			<div class="widget-content padding">
				<form:form id="astRetire" action="AssetRetirement.html"
					method="post" class="form-horizontal">
					<jsp:include page="/jsp/tiles/validationerror.jsp" />
					<div
						class="warning-div error-div alert alert-danger alert-dismissible"
						id="errorDiv"></div>
					<form:hidden path="retireDTO.assetId" />
					<form:hidden path="audit.empId" />
					<form:hidden path="audit.empIpMac" />
					<form:hidden path="retireDTO.orgId" />

					<div class="table-responsive clear">
						<table class="table table-striped table-bordered margin-bottom-20" id="retirePage">
							<thead>
								<tr>
									<th width="10%" scope="col" align="center"><spring:message
											code="asset.retire.astcode" /></th>
									<th width="10%" scope="col" align="center"><spring:message
											code="asset.retire.assetClass" /></th>
									<th width="10%" scope="col" align="center"><spring:message
											code="asset.retire.description" /></th>
									<th width="10%" scope="col" align="center"><spring:message
											code="asset.retire.currentValue" /></th>
									<th width="10%" scope="col" align="center"><spring:message
											code="asset.retire.costCenter" /></th>
									<th width="10%" scope="col" align="center"><spring:message
											code="asset.retire.location" /></th>
									<th width="10%" scope="col" align="center"><spring:message
											code="asset.retire.department" /></th>
								</tr>
							</thead>
							<tbody>
								<tr>
									<td><form:input id="OISrNo" path="retireDTO.serialNo"
											disabled="true" cssClass="form-control" /></td>
									<td><form:input path="retireDTO.assetClassDesc"
											id="retireAssetClass" cssClass="form-control" disabled="true" /></td>
									<td><form:input path="retireDTO.description"
											id="retireDescription" cssClass="form-control"
											disabled="true" /></td>
									<td><form:input path="retireDTO.currentValue"
											id="retireCurrentValue" cssClass="text-right form-control" disabled="true" /></td>
									<td><form:input path="retireDTO.costCenterDesc"
											id="retireCostCenter" cssClass="form-control" disabled="true" /></td>
									<td><form:input path="retireDTO.locationDesc"
											id="retireLocation" cssClass="form-control" disabled="true" />
									</td>
									<td><form:input path="retireDTO.departmentDesc"
											id="retireDepartment" cssClass="form-control" disabled="true" /></td>
								</tr>
							</tbody>
						</table>
					</div>

					<div class="form-group">
						<label class="col-sm-2 control-label required-control" for="">
							<spring:message code="asset.retire.dispositionMethod" />
						</label>
						<c:set var="baseLookupCode" value="DCM" />
						<apptags:lookupField
							items="${command.getLevelData(baseLookupCode)}"
								path="retireDTO.dispositionMethod" disabled="${(mode != null) && (mode eq 'APR')}"
							cssClass="form-control" hasChildLookup="false" hasId="true"
								showAll="false" selectOptionLabelCode="Select"
								isMandatory="true" showOnlyLabel="applicantinfo.label.title" />
						<label class="col-sm-2 control-label required-control" for="" id="dispoDate"><spring:message
								code="asset.retire.dispositionDate" /></label>
						<div class="col-sm-4">
							<div class="input-group">
								<form:input class="form-control datepicker" id="dispositionDate" maxlength="10" data-label = "#dispoDate"
									path="retireDTO.dispositionDate" isMandatory="true" disabled="${(mode != null) && (mode eq 'APR')}"></form:input>
								<span class="input-group-addon"><i class="fa fa-calendar"></i></span>
							</div>
						</div>
					</div>
					<div id="sellOptionalData" class="p_element">
						<%-- <div class="form-group">
							<label class="col-sm-2 control-label" for=""><spring:message
									code="asset.retire.docDate" /></label>
							<div class="col-sm-4">
								<div class="input-group">
									<form:input class="form-control datepicker" id="retireDocDate"
										path="retireDTO.docDate" isMandatory="false"></form:input>
									<span class="input-group-addon"><i class="fa fa-calendar"></i></span>
								</div>
							</div>
							<label class="col-sm-2 control-label" for=""><spring:message
									code="asset.retire.postDate" /></label>
							<div class="col-sm-4">
								<div class="input-group">
									<form:input class="form-control datepicker" id="retirePostDate"
										path="retireDTO.postDate" isMandatory="false"></form:input>
									<span class="input-group-addon"><i class="fa fa-calendar"></i></span>
								</div>
							</div>
						</div> --%>
						<div class="form-group">
							<apptags:input labelCode="asset.retire.amount" maxlegnth="18"
								cssClass="decimal text-right form-control required-control" isDisabled="false"
								path="retireDTO.amount" isMandatory="true"></apptags:input>

							<div class="retireSellType" id="typeOfSell">
								<label class="col-sm-2 control-label" for=""> <spring:message
										code="asset.retire.typeOfSell" /></label>
								<c:set var="baseLookupCode" value="TSL" />
								<apptags:lookupField
									items="${command.getLevelData(baseLookupCode)}"
									path="retireDTO.typeOfSell" disabled="false" cssClass="form-control"
									hasChildLookup="false" hasId="true" showAll="false"
									selectOptionLabelCode="Select" isMandatory="false"
									showOnlyLabel="applicantinfo.label.title" />
							</div>

						</div>
						<div class="form-group">
							<label class="control-label col-sm-2 required-control" for="retireChartOfAccount"> <spring:message
									code="asset.retire.chartOfAccount" />
							</label>
							<div class="col-sm-4">
								<form:select path="retireDTO.chartOfAccount" disabled="${(mode != null) && (mode eq 'APR')}"
									cssClass="form-control required-control" id="retireChartOfAccount">
									<form:option value="">
										<spring:message code='' text="Select" />
									</form:option>
									<c:forEach items="${command.accountHead}" var="lookUp">
										<form:option value="${lookUp.lookUpId}" code="">${lookUp.descLangFirst}</form:option>
									</c:forEach>
								</form:select>
							</div>
							<div>
								<label class="col-sm-2 control-label required-control" for=""> <spring:message
										code="asset.paymode" /></label>
								<c:set var="payLookupCode" value="PAY" />
								<apptags:lookupField
									items="${command.getLevelData(payLookupCode)}"
										path="retireDTO.payMode" disabled="${(mode != null) && (mode eq 'APR')}" cssClass="form-control"
										hasChildLookup="false" hasId="true" showAll="false"
										selectOptionLabelCode="Select" isMandatory="true"
										showOnlyLabel="applicantinfo.label.title" />
							</div>
						</div>
						<div class="form-group">
							<apptags:input labelCode="asset.retire.soldto.name" maxlegnth="100"
								path="retireDTO.soldToName" isDisabled="${(mode != null) && (mode eq 'APR')}"
								cssClass="alphaNumeric"></apptags:input>
							<apptags:textArea labelCode="asset.retire.soldto.address" maxlegnth="500"
								path="retireDTO.soldToAddress" isDisabled="false"
								cssClass="alphaNumeric form-control"></apptags:textArea>
						</div>
						<div class="form-group">
							<apptags:input labelCode="asset.retire.receipt" maxlegnth="30"
							path="retireDTO.receiptNo" isDisabled="${(mode != null) && (mode eq 'APR')}"
								cssClass="alphaNumeric" isMandatory="true"></apptags:input>
						</div>
					</div>
					<div class="form-group">
						<apptags:textArea labelCode="asset.retire.remarks" maxlegnth="500"
							path="retireDTO.remarks" isDisabled="${(mode != null) && (mode eq 'APR')}"
							cssClass="alphaNumeric"></apptags:textArea>

							<label class="col-sm-2 control-label required-control" for="" id=rnonfucdate><spring:message
								code="asset.retire.nonfunctiondate" /></label>
						<div class="col-sm-4">
							<div class="input-group">
								<form:input class="form-control datepicker" id="nonfucDate" maxlength="10" data-label="#rnonfucdate"
									path="retireDTO.nonfucDate" isMandatory="true" disabled="${(mode != null) && (mode eq 'APR')}"></form:input>
								<span class="input-group-addon"><i class="fa fa-calendar"></i></span>
							</div>
						</div>

					</div>
					<%-- <div class="panel-group accordion-toggle"
						id="accordion_single_collapse1">
						<div class="panel panel-default">
							<div class="panel-heading">
								<h4 class="panel-title">
									<a data-toggle="collapse" class=""
										data-parent="#accordion_single_collapse1" href="#Applicant"><spring:message
											code="asset.retire.capital.sell" /></a>
								</h4>
							</div>
							<div id="Applicant" class="panel-collapse collapse in">
								<div class="panel-body">
									<div class="form-group">
										<apptags:input labelCode="asset.retire.capital.gain"
											path="retireDTO.capitalGain" isDisabled="false"
											cssClass="hasNumber"></apptags:input>
										<apptags:input labelCode="asset.retire.capital.tax"
											path="retireDTO.capitalTax" isDisabled="false"
											cssClass="decimal text-right form-control"></apptags:input>
									</div>
									<div class="form-group">
										<label class="control-label col-sm-2" for=""> <spring:message
												code="asset.retire.chartOfAccount" />
										</label>
										<div class="col-sm-4">
											<form:select path="retireDTO.capitalChartOfAccount"
												disabled="false" cssClass="form-control"
												id="retireChartOfAccount">
												<form:option value="">
													<spring:message code='' text="Select" />
												</form:option>
												<c:forEach items="${command.accountHead}" var="lookUp">
													<form:option value="${lookUp.lookUpId}" code="">${lookUp.descLangFirst}</form:option>
												</c:forEach>
											</form:select>
										</div>
									</div>
								</div>
							</div>
						</div>
					</div> --%>
					<c:if test='${mode == null}'>
						<div class="text-center">
							<button type="button" class="button-input btn btn-success"
								name="button" value="Save" onclick="saveRetire(this)" id="save">
								<spring:message code="asset.retire.save" />
							</button>
							<%-- <button type="Reset" class="btn btn-warning"
								onclick="resetRetire()">
								<spring:message code="reset.msg" text="Reset" />
							</button> --%>
							<apptags:resetButton></apptags:resetButton>
							<button type="button" class="btn btn-danger" id="back"
								onclick="backRetire();">
								<spring:message code="back.msg" text="Back" />
							</button>
						</div>
					</c:if>
				</form:form>
			</div>
			<c:if test='${(mode != null) && (mode eq "APR")}'>
			
				<form:form action="AssetRetirement.html" id="assetRetirementApproval"
					method="post" class="form-horizontal">
					<div class="widget-content padding panel-group accordion-toggle"
						id="accordion_single_collapse1">
						<apptags:CheckerAction hideForward="true" hideSendback="true"></apptags:CheckerAction>
					</div>
					<div class="text-center widget-content padding">
						<button type="button" id="save" class="btn btn-success"
							onclick="saveRetirementApprovalAction(this);">
							<spring:message code="master.save" text="" />
						</button>
						<button type="button" class="button-input btn btn-danger"
							name="button-Cancel" value="Cancel"
							onclick="window.location.href='AdminHome.html'"
							id="button-Cancel">
							<spring:message code="scheme.master.back" text="" />
						</button>
					</div>
				</form:form>
				<!-- Defect #3086 Resolution-->	
				<%-- <div class="form-group">
					<form:form action="AssetRetirement.html" id="assetRetirementApproval" method="post">
						<!-- It gets enable only when approval status is pending -->
							<apptags:CheckerAction hideForward="true" hideSendback="true"></apptags:CheckerAction>
		
							<button type="button" id="save" class="btn btn-success"
								onclick="saveRetirementApprovalAction(this);">
								<spring:message code="master.save" text="" />
							</button>
							<button type="button" class="button-input btn btn-danger"
								name="button-Cancel" value="Cancel"
								onclick="window.location.href='AdminHome.html'" id="button-Cancel">
								<spring:message code="scheme.master.back" text="" />
							</button>
					</form:form>
				</div> --%>
			</c:if>
		</div>
	</div>
</div>