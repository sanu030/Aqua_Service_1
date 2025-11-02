<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/file-upload.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>

<script>
	$(document).ready(function() {
		if ($("#billPrint").val() == 'Y') {
			$("#undertaking").attr('checked', true);
		}
	});

	function searchCcn() {
		var appId = $("#appId").val();
		var errorList = [];

		if (appId == "" || appId == undefined) {
			errorList.push("Please enter the Application Number");
		}
	

		if (errorList.length > 0) {
			$("#errorDiv").show();
			displayErrorsOnPage(errorList);

		} else {
			var requestData = {
				"appId" : appId
			};
			var URL = 'EKYCUpdateApproval.html?searchConnection';
			var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
			var divName = '#validationDiv';
			$(divName).removeClass('ajaxloader');
			$(divName).html(returnData);
			$(divName).show();
		}
	}

	
</script>

<div id="validationDiv">
	<!-- Start Content here -->
	
	<div class="content">
		<div class="widget">
			<div class="widget-header">
				<h2>e-KYC Registration</h2>
				<apptags:helpDoc url="EKYCUpdateApproval.html"></apptags:helpDoc>
			</div>
			<div class="widget-content padding">
				<div class="mand-label clearfix">
					<span><spring:message code="water.fieldwith" /> <i class="text-red-1">*</i> <spring:message code="water.ismandtry" /> </span>
				</div>
				<form:form action="EKYCUpdateApproval.html" class="form-horizontal form" name="eKycForm" id="eKycForm">
					<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv" style="display: none;"></div>
					<jsp:include page="/jsp/tiles/validationerror.jsp" />

					<input type="hidden" value="${command.eKycDto.billPrint}" id="billPrint">
					<div class="form-group">
						<label class="col-sm-2 control-label required-control" for="applicantTitle"><spring:message code="" text="Application Number" /></label>
						<div class="col-sm-4">
							<form:input name="" class="form-control fixClass" maxlength="15" id="appId" type="text" value="" path="eKycDto.applicationId" />
						</div>
						<div class="col-sm-2">
							<button type="button" class="btn btn-success" id="search" onclick="searchCcn()">
								<spring:message code="" text="Search" />
							</button>
						</div>
					</div>
					<div class="form-group">
						<label class="col-sm-2 control-label " for="applicantTitle"><spring:message code="" text="Water Connection Number" /></label>
						<div class="col-sm-4">
							<form:input name="" class="form-control" maxlength="15" id="csCcn" type="text" value="" path="eKycDto.csCcn" disabled="true" />
						</div>

					</div>

					<div id="ccnDetails">
						<div class="form-group">
							<label class="col-sm-2 control-label " for="applicantTitle"><spring:message code="applicantinfo.label.title" /></label>
							<c:set var="baseLookupCode" value="TTL" />
							<apptags:lookupField items="${command.getLevelData(baseLookupCode)}" path="eKycDto.csTitle" cssClass="form-control" hasChildLookup="false" hasId="true" showAll="false" disabled="${true }" selectOptionLabelCode="applicantinfo.label.select" isMandatory="true" />
						</div>

						<div class="form-group">
							<label for="" class="col-sm-2 control-label">First Name</label>
							<!-- Enhancement #110104 - Special character and space allow in name -->
							<div class="col-sm-4">
								<form:input name="" class="form-control" maxlength="200" id="name" type="text" value="" path="eKycDto.csName" disabled="${true }" />
							</div>
							<label for="" class="col-sm-2 control-label">Middle Name</label>
							<div class="col-sm-4">
								<form:input name="" class="form-control" maxlength="200" id="mName" type="text" value="" path="eKycDto.csMname" disabled="${true }" />
							</div>
						</div>
						<div class="form-group">
							<label for="" class="col-sm-2 control-label">Last Name</label>
							<div class="col-sm-4">
								<form:input name="" class="form-control" maxlength="200" id="lName" type="text" value="" path="eKycDto.csLname" disabled="${true }" />
							</div>


						</div>
						<h4>Address</h4>
						<div class="form-group">
							<%-- <label for="" class="col-sm-2 control-label">Contact Person</label>
						<div class="col-sm-4">
							<form:input name="" class="form-control hasCharacter" maxlength="50" type="text" id="contactPerson" value="" path="csmrInfo.csName"/>
						</div> --%>
							<label for="" class="col-sm-2 control-label">Building Name </label>
							<div class="col-sm-4">
								<form:input name="" id="buildIngName" class="form-control" type="text" maxlength="50" value="" path="eKycDto.csAddressLine1" disabled="${true }" />
							</div>
							<label for="" class="col-sm-2 control-label">Plot Number</label>
							<div class="col-sm-4">
								<form:input name="" class="form-control" id="plotNo" maxlength="50" type="text" value="" path="eKycDto.csAddressLine2" disabled="${true }" />
							</div>
						</div>
						<div class="form-group">

							<label for="" class="col-sm-2 control-label">Street Name</label>
							<div class="col-sm-4">
								<form:input name="" class="form-control" id="streetName" maxlength="50" type="text" value="" disabled="${true }" path="eKycDto.csAddressLine3" />
							</div>

							<label for="" class="col-sm-2 control-label">Area</label>
							<div class="col-sm-4">
								<form:input name="" class="form-control" id="areaName" disabled="${true }" maxlength="50" type="text" value="" path="eKycDto.csAddressLine4" />
							</div>
						</div>
						<div class="form-group">

							<label for="" class="col-sm-2 control-label">Pin Code</label>
							<div class="col-sm-4">
								<form:input name="" class="form-control hasNumber" id="pinCode" disabled="${true }" maxlength="6" type="text" value="" path="eKycDto.csPinCode" />
							</div>
						</div>

						<h4>Communication Details</h4>
						<div class="form-group">
							<label for="" class="col-sm-2 control-label">Mobile</label>
							<div class="col-sm-4">
								<form:input name="" class="form-control hasMobileNo" maxlength="10" type="text" value="" path="eKycDto.csPhoneNo" disabled="${true }" />
							</div>
							<label for="" class="col-sm-2 control-label">Email</label>
							<div class="col-sm-4">
								<form:input name="" class="form-control" type="text" value="" disabled="${true }" path="eKycDto.csEmailId" />
							</div>
						</div>
						<h4>Category</h4>
						<div class="form-group">

							<label for="" class="col-sm-2 control-label">Category<span class="mand">*</span>
							</label>
							<div class="col-sm-4">
								<form:select path="eKycDto.category" class="form-control" id="category" disabled="${true}">
									<form:option value="0">Select Category</form:option>
									<form:option value="IDV">For Individual connection</form:option>
									<form:option value="SCN">For Slum Connection</form:option>
									<form:option value="CHS">For Co-op Hsg.Soc./ Industrial Co-op Soc.</form:option>
									<form:option value="IDT">For Industrial use connection</form:option>
								</form:select>
							</div>
						</div>

						<c:if test="${not empty command.attachmentList}">
							<div class="panel panel-default">
								<div class="panel-heading">
									<h4 class="panel-title">
										<a data-toggle="" class="" data-parent="#accordion_single_collapse" href="#checkListDocs"><spring:message code="checklistVerification.tableCaption" /> </a>
									</h4>
								</div>
								<div id="checkListDocs" class="panel-collapse">
									<div class="panel-body">
										<div class="table-responsive">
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
																<apptags:filedownload filename="${singleDoc.lookUpCode}" dmsDocId="${singleDoc.lookUpType}" filePath="${download}" actionUrl="EKYCUpdateApproval.html?Download"></apptags:filedownload>
															</c:forEach></td>
														<%--  <td><form:textarea id="rej${count.index}" maxlength="100" path="attachmentList[${count.index}].clmRemark"  value="${singleDoc.extraStringField1}" cssClass="form-control" /> 
									<c:set var="loopCount" value="${count.index}" />
						   </td> 	 --%>
													</tr>
												</c:forEach>
											</table>
										</div>
									</div>
								</div>
							</div>
						</c:if>
						
							<div class="text-center" id="divSubmit">
							
								<input type="button" class="btn btn-danger" onclick="window.location.href='AdminHome.html'" value="<spring:message code="" text="Back"/>" />

							</div>


					</div>
				</form:form>
			</div>
		</div>
	</div>
</div>









