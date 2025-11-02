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
		$(".datepicker").datepicker({
			dateFormat : 'dd/mm/yy',
			changeMonth : true,
			changeYear : true,
			maxDate : '-0d'
		});
		
		$("#comments").val("OK")
	});

	function viewApplication() {
		var appId = $('#appId').val();
		var requestData = {
			'applicationNumber' : appId
		}
		var returnData = __doAjaxRequest('NoDuesApplicationForm.html?getApplicationData', 'POST', requestData, false, 'html');
		openPopupWithResponse(returnData);
	}

	
	function saveUploadSiteMap(element) {
		var errorList = [];
		var decision = $("input:radio[name='workflowActionDto.decision']").filter(":checked").val();
		if (decision == undefined || decision == "") {
			errorList.push("Please Select Decision");
		}
		if (errorList.length > 0) {
			$("#errorDiv").show();
			displayErrorsOnPage(errorList);
		} else {
			if (decision == "REJECTED") {
				generateRejectionLetter();
			} else {
				return saveOrUpdateForm(element, "Your application for new Water connection saved successfully!", 'AdminHome.html', 'saveSiteMap');
			}
		}
	}

	function generateFpLetter(element) {
		var URL = 'NonSlumFPLetter.html?#';
		var idnId = $("#appId").val();
		var divName = '.content-page';
		var requestData = {
			"idnId" : idnId,
			"type" : "NDC"
		};
		var ajaxResponse = doAjaxLoading(URL, requestData, 'html', divName);
		$(divName).removeClass('ajaxloader');
		$(divName).html(ajaxResponse);
		prepareTags();
	}

	function generateRejectionLetter() {
		var appNo = $("#appId").val();
		var taskId = $("#taskId").val();
		var serviceId = $("#serviceId").val();
		var divName = '.content-page';
		var requestData = {
			"appNo" : appNo,
			"taskId" : taskId,
			"serviceId" : serviceId
		};
		var URL = 'SlumNonSlumRejectionLetter.html?#';
		var ajaxResponse = doAjaxLoading(URL, requestData, 'html', divName);
		$(divName).removeClass('ajaxloader');
		$(divName).html(ajaxResponse);
		prepareTags();
	}
</script>

<apptags:breadcrumb></apptags:breadcrumb>
<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>Upload Site Map</h2>
			<apptags:helpDoc url="NoDuesUploadSiteMap.html"></apptags:helpDoc>
		</div>
		<div class="widget-content padding">
			<div class="mand-label clearfix">
				<span><spring:message code="water.fieldwith" /> <i class="text-red-1">*</i> <spring:message code="water.ismandtry" /> </span>
			</div>
			<form:form action="NoDuesUploadSiteMap.html" class="form-horizontal form" name="NoDuesUploadSiteMap" id="NoDuesUploadSiteMap">
				<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv" style="display: none;"></div>
				<jsp:include page="/jsp/tiles/validationerror.jsp" />
				<input type="hidden" id="appId" value="${command.noDuesDto.applicationId}" />
				<input type="hidden" id="taskId" value="${command.workflowActionDto.taskId}" />
				<input type="hidden" id="serviceId" value="${command.serviceId}" />

				<table class="table table-bordered">
					<tbody>
						<tr>
							<th>Applicant Name:</th>
							<td>${command.applicantDetailDto.applicantFirstName}&nbsp;${command.applicantDetailDto.applicantMiddleName}&nbsp;${command.applicantDetailDto.applicantLastName}</td>
							<th>IDN No.:</th>
							<td>${command.noDuesDto.applicationId}</td>
							<th>Creation Date:</th>
							<td>${command.noDuesDto.applicationDate}</td>
						</tr>
						<tr>
							<th>Application For Issuing No Dues Certificate At:</th>
							<td colspan="3">${command.siteAddress}</td>
							<th>Landmark:</th>
							<td>${command.applicantDetailDto.apmPostalAddress4}</td>
						</tr>
					</tbody>
				</table>
				<c:if test="${command.processLevelVisible eq 'NoDuesUploadSiteMap' }">
				<button type="button" class="btn btn btn-primary" onclick="viewApplication()" id="submitdiv">
					<spring:message code="" text="Applicant Request Data" />
				</button>
				
				<div class="panel-group accordion-toggle padding-bottom-20" id="accordion_single_collapse">
					<c:set var="loopCount" value='0' />
					<c:if test="${not empty command.attachmentList}">
						<div class="panel panel-default">
							<div class="panel-heading">
								<h4 class="panel-title">
									<a data-toggle="collapse" class="collapsed" data-parent="#accordion_single_collapse" href="#checkListDocs"><spring:message code="checklistVerification.tableCaption" /> </a>
								</h4>
							</div>
							<div id="checkListDocs" class="panel-collapse collapse">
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
															<apptags:filedownload filename="${singleDoc.lookUpCode}" dmsDocId="${singleDoc.lookUpType}" filePath="${download}" actionUrl="UploadSiteMap.html?Download"></apptags:filedownload>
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
				</div>
				</c:if>

				<div class="form-group">
					<label for="" class="col-xs-2 control-label">Case No./File No.<span class="mand">*</span></label>
					<div class="col-xs-4">
						<form:input path="processOneDTO.caseFileNo" class="form-control" maxlength="40" disabled="${command.viewMode eq 'Y' ? true : false }" />
					</div>
				</div>
				<div class="clear"></div>
				<div class="form-group">
					<label for="" class="col-xs-2 control-label">IOD No.<span class="mand">*</span></label>
					<div class="col-xs-2">
						<form:input path="processOneDTO.iodNo" class="form-control" maxlength="60" disabled="${command.viewMode eq 'Y' ? true : false }" />
					</div>
					<div class="col-xs-2">
						<p class="margin-top-5">
							<span class="pull-left padding-right-30"> <span class="pull-left">Yes</span> <form:radiobutton class="pull-left margin-top-3 margin-left-5 " path="processOneDTO.iodFlag" value="Y" disabled="${command.viewMode eq 'Y' ? true : false }" />
							</span> <span class="pull-left"> <span class="pull-left">N/A</span> <form:radiobutton class="pull-left margin-top-3 margin-left-5" path="processOneDTO.iodFlag" value="N" disabled="${command.viewMode eq 'Y' ? true : false }" />
							</span>
						</p>


					</div>
					<label for="" class="col-xs-2 control-label">IOD Date<span class="mand">*</span>
					</label>
					<div class="col-xs-4">
						<div class="input-group">
							<form:input path="processOneDTO.iodDate" class="form-control datepicker dateClass" id="" disabled="${command.viewMode eq 'Y' ? true : false }" />
							<label class="input-group-addon" for="trasaction-date-icon30"><i class="fa fa-calendar"></i> </label>
						</div>
					</div>
				</div>



				<div class="form-group">
					<label for="" class="col-xs-2 control-label">Commencement Certificate<span class="mand">*</span>
					</label>


					<div class="col-xs-4">
						<c:set var="baseLookupCode" value="CCT" />
						<form:select path="processOneDTO.ccType" class="form-control" id="ccType" onchange="showInspectDAteDiv();" disabled="${command.viewMode eq 'Y' ? true : false }">
							<form:option value="0">
								<spring:message code="" text="select" />
							</form:option>
							<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
								<form:option value="${lookUp.lookUpCode}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
							</c:forEach>
						</form:select>
					</div>


				</div>

				<div class="form-group" id="inspectdate">
					<label for="" class="col-xs-2 ">Inspection Date
					</label>
					<div class="col-xs-4">
						<div class="input-group">
							<form:input class="form-control datepicker dateClass" path="processOneDTO.inspectionDate" disabled="${command.viewMode eq 'Y' ? true : false }" onfocus="setInspectionDate();" id="inspectionDate" />
							<label class="input-group-addon" for="trasaction-date-icon30"><i class="fa fa-calendar"></i> </label>
						</div>
					</div>
				</div>



				<div class="form-group">
					<label for="" class="col-xs-2 control-label">Description of Proposed Building<span class="mand">*</span>
					</label>
					<div class="col-xs-4">
						<form:textarea class="form-control padding-left-10" path="processOneDTO.descBuilding" maxlength="300" disabled="${command.viewMode eq 'Y' ? true : false }"></form:textarea>
					</div>
				</div>
				<div class="form-group">
					<label for="" class="col-xs-2 control-label">Status on Site
					</label>
					<div class="col-xs-4">
						<c:set var="baseLookupCode" value="SST" />
						<form:select path="processOneDTO.siteStatus" class="form-control" id="siteStatus" onchange="" disabled="${command.viewMode eq 'Y' ? true : false }">
							<form:option value="0">
								<spring:message code="" text="select" />
							</form:option>
							<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
								<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
							</c:forEach>
						</form:select>
					</div>
				</div>

				<div class="form-group padding-top-10">
					<label for="" class="col-xs-2 control-label">Remarks</label>
					<div class="col-xs-4">
						<form:textarea path="processOneDTO.fileName" class="form-control padding-left-10" maxlength="150" disabled="${command.viewMode eq 'Y' ? true : false }"></form:textarea>
					</div>
				</div>

				<div class="clear"></div>

				<br />

				<div class="form-group padding-top-20">
					<label for="" class="col-sm-2 control-label">Upload Site Map<span class="mand">*</span></label>
					<div class="col-sm-4">
						<c:if test="${command.viewMode ne 'Y'}">
							<apptags:formField fieldType="7" labelCode="" hasId="true" fieldPath="checkList[0]" isMandatory="false" showFileNameHTMLId="true" fileSize="CHECK_COMMOM_MAX_SIZE" maxFileCount="CHECK_LIST_MAX_COUNT" validnFunction="CHECK_LIST_VALIDATION_EXTENSION_AQUA" currentCount="1" />
							<label class=" col-sm-8 text-bold text-small" for=""> <spring:message code="water.upload.siteMap" text="(from Google / One MCGM)" />
							</label>
						</c:if>
						<c:if test="${command.viewMode eq 'Y'}">
							<c:forEach items="${command.documentList}" var="lookUp" varStatus="lk">
								<apptags:filedownload filename="${lookUp.attFname}" filePath="${lookUp.attPath}" dmsDocId="${lookUp.dmsDocId}" actionUrl="AdminHome.html?Download"></apptags:filedownload>
							</c:forEach>
						</c:if>
					</div>
				</div>



				<div class="form-group padding-top-20">
				<label class="col-sm-2 control-label" for="siteAddress"><spring:message code="" text="Ward Name" /></label>
					<div class="col-sm-4">					
						<form:textarea class="form-control" path="processOneDTO.wardName" id="wardName" maxlength="100" readonly="true"></form:textarea>
					</div>
					</div>
				<div class="form-group">
					<label class="col-sm-2 control-label" for="siteAddress"><spring:message code="" text="Site Address" /></label>
					<div class="col-sm-4">
					<label class=" text-red text-bold text-small" for="">(Ex. Road Name,CTS/CS No, Plot No, Landmark, Village, Taluka ,Pincode)</label>
						<form:textarea class="form-control" path="processOneDTO.siteAddress" id="siteAddress" maxlength="400" disabled="${command.viewMode eq 'Y' ? true : false }" ></form:textarea>
					</div>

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
				<c:if test="${command.viewMode ne 'Y'}">

					<apptags:CheckerActionForNewWater hideUpload="true" hideForward="true" hideSendback="true" hideRejection="true" ></apptags:CheckerActionForNewWater>


					<div class="text-center">
						<button type="button" class="btn btn-blue-2" onclick="saveUploadSiteMap(this)" id="submitdiv">
							<spring:message code="water.btn.submit" />
						</button>
						<input type="button" class="btn btn-danger" onclick="window.location.href='AdminHome.html'" value="<spring:message code="water.btn.cancel"/>" />
						<%-- <button type="button" class="btn btn btn-warning" onclick="saveOrUpdate(this,'REJECTED')" id="submitdiv">
							<spring:message code="" text="Generate Rejection Letter" />
						</button>--%>
						<button type="button" class="btn btn-success" onclick="generateFpLetter(this)" id="fpLetterId">
							<spring:message code="" text="Generate FP-Letter" />
						</button> 
					</div>
				</c:if>

			</form:form>
		</div>
	</div>
</div>
