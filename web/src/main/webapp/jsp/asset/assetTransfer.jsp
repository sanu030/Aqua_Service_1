<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<script type="text/javascript" src="js/mainet/file-upload.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/asset/assetTransfer.js"></script>
<div class="pagediv">
	<apptags:breadcrumb></apptags:breadcrumb>
	<div class="content animated top">
		<div class="widget">
			<div class="widget-header">
				<h2>
					<spring:message code="asset.transfer.header" text="Asset Transfer" />
				</h2>
				<div class="additional-btn">
					<a href="#" data-toggle="tooltip" data-original-title="Help"><i
						class="fa fa-question-circle fa-lg"></i><span class="hide"><spring:message
								code="asset.information.help" /></span></a>
				</div>
			</div>
			<div class="widget-content padding">
				<form:form id="astTransfer" action="AssetTransfer.html"
					method="post" class="form-horizontal">
					<jsp:include page="/jsp/tiles/validationerror.jsp" />
					<div
						class="warning-div error-div alert alert-danger alert-dismissible"
						id="errorDiv"></div>
					<form:hidden path="transDTO.assetCode" />
					<form:hidden path="audit.empId" />
					<form:hidden path="audit.empIpMac" />
					<form:hidden path="transDTO.orgId" />
					<div class="panel-group accordion-toggle"
						id="accordion_single_collapse1">
						<div class="panel panel-default">
							<div class="panel-heading">
								<h4 class="panel-title">
									<a data-toggle="collapse" class=""
										data-parent="#accordion_single_collapse1" href="#Applicant"><spring:message
											code="asset.transfer.header" /></a>
								</h4>
							</div>
							<div id="Applicant" class="panel-collapse collapse in">
								<div class="panel-body">
									<div class="form-group">
										<apptags:input labelCode="asset.transfer.assetId"
											path="transDTO.assetSrNo" isDisabled="true"></apptags:input>
										<apptags:textArea labelCode="asset.transfer.description"
											path="transDTO.assetDesc" isDisabled="true"
											cssClass="alphaNumeric"></apptags:textArea>
									</div>
									<div class="form-group">
										<label class="control-label col-sm-2" for=""> <spring:message
												code="asset.transfer.department" />
										</label>
										<div class="col-sm-4">
											<form:select path="transDTO.department" disabled="true"
												cssClass="form-control mandColorClass" id="dpDeptId">
												<form:option value="">
													<spring:message code='' text="Select" />
												</form:option>
												<c:forEach items="${command.departmentsList}"
													var="departments">
													<form:option value="${departments.dpDeptid }"
														code="${departments.dpDeptcode }">${departments.dpDeptdesc }</form:option>
												</c:forEach>
											</form:select>
										</div>

										<label class="col-sm-2 control-label" for="costcenter">
											<spring:message code="asset.transfer.costCenter" />
										</label>
										<div class="col-sm-4">
											<form:select path="transDTO.currentCostCenter"
												disabled="true" cssClass="form-control "
												id="transferCostCenterId">
												<form:option value="">
													<spring:message code='' text="Select" />
												</form:option>
												<c:forEach items="${command.accountHead}"
													var="costCenterList">
													<form:option value="${costCenterList.lookUpId }"
														code="${costCenterList.lookUpId}">${costCenterList.lookUpDesc}</form:option>
												</c:forEach>
											</form:select>
										</div>
									</div>
									<%-- 									<div class="form-group">
										<apptags:input labelCode="asset.transfer.employeeId"
											isDisabled="true" path="transDTO.currentEmployee"
											cssClass="form-control hasNumber"></apptags:input>
										<apptags:input labelCode="asset.transfer.custodian"
											isDisabled="true" path="transDTO.custodian"></apptags:input>
									</div> --%>
									<div class="form-group">
										<label class="control-label col-sm-2 " for=""> <spring:message
												code="asset.transfer.employeeId" />
										</label>
										<div class="col-sm-4">
											<form:select path="transDTO.currentEmployee" disabled="true"
												cssClass="form-control mandColorClass chosen-select-no-results"
												id="empId">
												<form:option value="">
													<spring:message code='' text="Select" />
												</form:option>
												<c:forEach items="${command.empList}" var="employeeList">
													<form:option value="${employeeList.empId }" code="">${employeeList.empname }</form:option>
												</c:forEach>
											</form:select>
										</div>
										<apptags:input labelCode="asset.transfer.location"
											isDisabled="true" path="transDTO.currentLocationDesc"
											cssClass="form-control hasCharacter"></apptags:input>
									</div>
									<%-- <div class="form-group">
										<apptags:input labelCode="asset.transfer.location"
											isDisabled="true" path="transDTO.currentLocationDesc"
											cssClass="form-control hasCharacter"></apptags:input>
									</div> --%>
									<%-- <div class="form-group">
										<label class="col-sm-2 control-label" for=""><spring:message
												code="asset.transfer.docDate" /></label>
										<div class="col-sm-4">
											<div class="input-group">
												<form:input class="form-control datepicker"
													id="transferDocDate" path="transDTO.docDate"
													isMandatory="false"></form:input>
												<span class="input-group-addon"><i
													class="fa fa-calendar"></i></span>
											</div>
										</div>
										<label class="col-sm-2 control-label" for=""><spring:message
												code="asset.transfer.postDate" /></label>
										<div class="col-sm-4">
											<div class="input-group">
												<form:input class="form-control datepicker"
													id="transferPostDate" path="transDTO.postDate"
													isMandatory="false"></form:input>
												<span class="input-group-addon"><i
													class="fa fa-calendar"></i></span>
											</div>
										</div>
									</div> --%>
									<div class="form-group">
										<label class="col-sm-2 control-label required-control"
											for="typeOfTransfer"><spring:message
												code="asset.transfer.transferType" /></label>
										<div class="col-sm-5">
											<label class="radio-inline"> <form:radiobutton
													path="transDTO.transferType" value="trans-emp"
													class="radio_button" data-ptag="trans-emp"
													label="Transfer to Employee"
													disabled="${(mode != null) && (mode eq 'APR')}" />
											</label> <label class="radio-inline"> <form:radiobutton
													path="transDTO.transferType" value="trans-loc"
													class="radio_button" data-ptag="trans-loc"
													label="Transfer to Location "
													disabled="${(mode != null) && (mode eq 'APR')}" />
											</label>
											<%-- <label class="radio-inline"> <form:radiobutton
													path="transDTO.transferType" value="trans-cost"
													class="radio_button" data-ptag="trans-cost"
													label="Transfer to CostCenter" />
											</label> --%>
											<label class="radio-inline"> <form:radiobutton
													path="transDTO.transferType" value="trans-dept"
													class="radio_button" data-ptag="trans-dept"
													label="Transfer to Department"
													disabled="${(mode != null) && (mode eq 'APR')}" />
											</label>
										</div>
									</div>
									<div class="form-group">

										<div id="trans-emp" class="p_element">
											<label class="control-label col-sm-2 required-control" for="">
												<spring:message code="asset.transfer.new.Employee" />
											</label>
											<div class="col-sm-4">
												<form:select path="transDTO.transferEmployee"
													disabled="${(mode != null) && (mode eq 'APR')}"
													cssClass="form-control mandColorClass chosen-select-no-results"
													id="transEmpId" onchange="showempDesignation()">
													<form:option value="">
														<spring:message code='' text="Select" />
													</form:option>
													<c:forEach items="${command.empList}" var="employeeList">
														<form:option value="${employeeList.empId }" code="">${employeeList.empname }</form:option>
													</c:forEach>
												</form:select>
											</div>
											<label class="control-label col-sm-2 required-control" for="">
												<spring:message code="asset.transfer.designation" />
											</label>
											<div class="col-sm-4">
											<form:input path="transDTO.empDesignation" id="empdesignationId" class="form-control" readonly="true"></form:input>
											</div>
										</div>
										<div id="trans-loc" class="p_element">
											<label class="control-label col-sm-2 required-control" for="">
												<spring:message code="asset.transfer.new.Location" />
											</label>
											<div class="col-sm-4">
												<form:select path="transDTO.transferLocation"
													disabled="${(mode != null) && (mode eq 'APR')}"
													cssClass="form-control mandColorClass chosen-select-no-results"
													id="transLocId">
													<form:option value="">
														<spring:message code='' text="Select" />
													</form:option>
													<c:forEach items="${command.locList}" var="locationList">
														<form:option value="${locationList.locId }" code="">${locationList.locNameEng }</form:option>
													</c:forEach>
												</form:select>
											</div>
										</div>

										<div id="trans-dept" class="p_element">

											<label class="col-sm-2 control-label required-control"
												for="transDpDeptId"> <spring:message
													code="asset.transfer.new.department" />
											</label>
											<%-- <div class="col-sm-4">
												<form:select path="transDTO.transferCostCenter"
													disabled="false" cssClass="form-control mandColorClass chosen-select-no-results"
													id="newTransferCostCenterId">
													<form:option value="">
														<spring:message code='' text="Select" />
													</form:option>
													<c:forEach items="${command.accountHead}"
														var="costCenterList">
														<form:option value="${costCenterList.lookUpId }"
															code="${costCenterList.lookUpId}">${costCenterList.lookUpDesc}</form:option>
													</c:forEach>
												</form:select>
											</div> --%>
											<div class="col-sm-4">
												<form:select path="transDTO.transferDepartment"
													disabled="${(mode != null) && (mode eq 'APR')}"
													cssClass="form-control mandColorClass" id="transDpDeptId">
													<form:option value="">
														<spring:message code='' text="Select" />
													</form:option>
													<c:forEach items="${command.departmentsList}"
														var="departments">
														<form:option value="${departments.dpDeptid }"
															code="${departments.dpDeptcode }">${departments.dpDeptdesc }</form:option>
													</c:forEach>
												</form:select>
											</div>
										</div>

									</div>
									<div class="form-group">
										<apptags:textArea labelCode="asset.transfer.remark"
											maxlegnth="500" path="transDTO.remark" isMandatory="false"
											cssClass="alphaNumeric"
											isDisabled="${(mode != null) && (mode eq 'APR')}"></apptags:textArea>
									</div>
								</div>
							</div>
						</div>
					</div>
					<c:if test='${mode == null}'>
						<div class="text-center">
							<button type="button" class="button-input btn btn-success"
								name="button" value="Save" onclick="saveTransfer(this)"
								id="save">
								<spring:message code="asset.transfer.save" />
							</button>
							<button type="Reset" class="btn btn-warning"
								onclick="resetTransfer()">
								<spring:message code="reset.msg" text="Reset" />
							</button>
							<button type="button" class="btn btn-danger" id="back"
								onclick="backTransfer();">
								<spring:message code="back.msg" text="Back" />
							</button>
						</div>
					</c:if>
				</form:form>
			</div>
			<c:if test='${(mode != null) && (mode eq "APR")}'>
				<form:form action="AssetTransfer.html" id="assetTransferApproval"
					method="post" class="form-horizontal">
					<div class="widget-content padding panel-group accordion-toggle"
						id="accordion_single_collapse1">
						<apptags:CheckerAction hideForward="true" hideSendback="true"></apptags:CheckerAction>
					</div>
					<div class="text-center widget-content padding">
						<button type="button" id="save" class="btn btn-success"
							onclick="saveTransferAction(this);">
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
				<%-- 				<div class="form-group">
					<form:form action="AssetTransfer.html" id="assetTransferApproval"
						method="post">
						<!-- It gets enable only when approval status is pending -->
						<apptags:CheckerAction hideForward="true" hideSendback="true"></apptags:CheckerAction>

						<button type="button" id="save" class="btn btn-success"
							onclick="saveTransferAction(this);">
							<spring:message code="master.save" text="" />
						</button>
						<button type="button" class="button-input btn btn-danger"
							name="button-Cancel" value="Cancel"
							onclick="window.location.href='AdminHome.html'"
							id="button-Cancel">
							<spring:message code="scheme.master.back" text="" />
						</button>
					</form:form>
				</div> --%>
			</c:if>
		</div>
	</div>
</div>