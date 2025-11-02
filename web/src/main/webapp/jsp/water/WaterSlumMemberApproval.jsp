<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/file-upload.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>

<script>
$(document).ready(
		function() {
			$("#comments").val("OK")
		});
function saveOrUpdate(element,value) {
$("#decision").val(value);
	if(value=="REJECTED"){
		generateRejectionLetter();
	}else{
	     return saveOrUpdateForm(element,"Your application for new Water connection saved successfully!", 'AdminHome.html', 'saveform');
  }
}
function generateFpLetter(element){
	
	var slumNonSlum = $("#slumNonSlum").val();
	if(slumNonSlum=="N")
	{	 
		var URL = 'NonSlumFPLetter.html?#';
	}else{
		var URL = 'SlumFPLetter.html?#';
		}
	
	  var idnId=$("#appId").val();//
	  var divName = '.content-page';
		var requestData = {
				"idnId":idnId,
				"type":slumNonSlum
		};
		var ajaxResponse = doAjaxLoading(URL, requestData, 'html',divName);
		$(divName).removeClass('ajaxloader');
		$(divName).html(ajaxResponse);
		prepareTags();
}

function generateRejectionLetter(){
	  
	  var appNo=$("#appId").val();
	  var taskId=$("#taskId").val();
	  var serviceId=$("#serviceId").val();
	  var divName = '.content-page';
		var requestData = {
				"appNo":appNo,
				"taskId":taskId,
				"serviceId":serviceId
		};
	  	var URL = 'SlumNonSlumRejectionLetter.html?#';
		var ajaxResponse = doAjaxLoading(URL, requestData, 'html',divName);
		$(divName).removeClass('ajaxloader');
		$(divName).html(ajaxResponse);
		prepareTags();
}

/* function saveOrUpdate(element) {
    return saveOrUpdateForm(element,"Your application for new Water connection saved successfully!", 'AdminHome.html', 'saveform');
} */

</script>

<apptags:breadcrumb ></apptags:breadcrumb>
	<div class="content">
		<div class="widget">
			<div class="widget-header">
				<h2>Scrutiny (Member Approval)</h2>
				<apptags:helpDoc url="WaterSlumApprovalForm.html"></apptags:helpDoc>
			</div>
			<div class="widget-content padding">
				<div class="mand-label clearfix">
					<span><spring:message code="water.fieldwith"/> <i class="text-red-1">*</i> <spring:message code="water.ismandtry"/>
					</span>
				</div>
			<form:form action="WaterSlumApprovalForm.html"
				class="form-horizontal form" name="WaterSlumApprovalForm" id="WaterSlumApprovalForm">
				<input type="hidden" id="appId" value="${command.csmrInfo.apmApplicationId}" />
				<input type="hidden" id="slumNonSlum" value="${command.slumNonSlum}" />
				<input type="hidden" id="taskId" value="${command.workflowActionDto.taskId}" />
				<input type="hidden" id="serviceId" value="${command.serviceId}"/>
				<jsp:include page="/jsp/tiles/validationerror.jsp" />
				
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
								<th>Licenced Plumber:</th>
								<td>${command.csmrInfo.plumberNumber}</td>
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
				</div><br/>
				
								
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
													<apptags:filedownload filename="${singleDoc.lookUpCode}" dmsDocId="${singleDoc.lookUpType}" filePath="${download}" actionUrl="WaterSlumApprovalForm.html?Download"></apptags:filedownload>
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
				
				
					<div class="panel-group"
						id="accordion_single_collapse">
					<div class="panel panel-default ownerDetails">
							<div class="panel-heading">
								<h4 class="panel-title">
									<a data-toggle="collapse" class="collapsed"
										data-parent="#accordion_single_collapse"
										href="#additionalOwner"> <spring:message
											code="water.additionalOwner" />
									</a>
								</h4>
							</div>
							<div id="additionalOwner" >
								<div class="panel-body">
									<div class="table-responsive">
										<table class="table table-bordered" id="tbl1">
											<tr>
												<th><spring:message code="water.title" /> <span
													class="mand">*</span></th>
												<th><spring:message code="water.owner.details.fname" />
													<span class="mand">*</span></th>
												<th><spring:message code="water.owner.details.mname" /></th>
												<th><spring:message code="water.owner.details.lname" />
													<span class="mand">*</span></th>
												<th><spring:message code=""
														text="Eligibility" /> <span class="mand">*</span></th>
												<th><spring:message code=""
														text="Eligibility Doc No." /></th>
												<th><spring:message code=""
														text="Address Proof" /> <span class="mand">*</span></th>
												<th><spring:message code=""
														text="Address Proof Doc No." /></th>
														
														<th><spring:message code=""
														text="Remark" /></th>
											</tr>
										
													<c:forEach items="${command.csmrInfo.ownerList}"
														var="details" varStatus="status">
														<tr id="tr${status.count-1}" class="ownerClass">
															<td><c:set var="baseLookupCode" value="TTL" /> <form:select
																	path="csmrInfo.ownerList[${status.count-1}].ownerTitle"
																	class="form-control" id="ownerTitle${status.count-1}" data-rule-required="true" disabled="true">
																	<form:option value="">
																		<spring:message code="water.sel.title" />
																	</form:option>
																	<c:forEach
																		items="${command.getLevelData(baseLookupCode)}"
																		var="lookUp">
																		<form:option value="${lookUp.lookUpId}"
																			code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
																	</c:forEach>
																</form:select></td>
															<td><form:input name="" type="text"
																	class="form-control hasCharacter"
																	path="csmrInfo.ownerList[${status.count-1}].ownerFirstName"
																	id="ownerFName${status.count-1}" data-rule-required="true" readonly="true"></form:input></td>
															<td><form:input name="" type="text"
																	class="form-control hasCharacter"
																	path="csmrInfo.ownerList[${status.count-1}].ownerMiddleName"
																	id="ownerMName${status.count-1}" readonly="true"></form:input></td>
															<td><form:input name="" type="text"
																	class="form-control hasCharacter"
																	path="csmrInfo.ownerList[${status.count-1}].ownerLastName"
																	id="ownerLName${status.count-1}" data-rule-required="true" readonly="true"></form:input></td>
															<td><c:set var="baseLookupCode" value="DOC" /> <form:select
																	path="csmrInfo.ownerList[${status.count-1}].caoEligible"
																	class="form-control" id="caoEligible${status.count-1}" data-rule-required="true" disabled="true">
																	<form:option value="">
																		<spring:message code="" text="select"/>
																	</form:option>
																	<c:forEach
																		items="${command.getLevelData(baseLookupCode)}"
																		var="lookUp">
																		<form:option value="${lookUp.lookUpId}"
																			code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
																	</c:forEach>
																</form:select></td>
															<td><span class="col-lg-10 padding-left-0">
															<form:input name="" type="text"
																	class="form-control"
																	path="csmrInfo.ownerList[${status.count-1}].caoEligibleDoc"
																	id="caoEligibleDoc${status.count-1}" data-rule-required="true" readonly="true"></form:input></span>
																	
													<span class="col-lg-1 padding-right-0 padding-left-0">	<form:checkbox class="margin-left-0" path="csmrInfo.ownerList[${status.count-1}].memStatus" value="Y" /> </span>
																	
																	
																	</td>
																	
															<td><c:set var="baseLookupCode" value="ADD" /> <form:select
																	path="csmrInfo.ownerList[${status.count-1}].caoAddEligible"
																	class="form-control" id="caoAddEligible${status.count-1}" data-rule-required="true" disabled="true">
																	<form:option value="">
																		<spring:message code="" text="select"/>
																	</form:option>
																	<c:forEach
																		items="${command.getLevelData(baseLookupCode)}"
																		var="lookUp">
																		<form:option value="${lookUp.lookUpId}"
																			code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
																	</c:forEach>
																</form:select></td>
															<td><span class="col-lg-10 padding-left-0">
															<form:input name="" type="text"
																	class="form-control"
																	path="csmrInfo.ownerList[${status.count-1}].caoAddEligibleDoc"
																	id="caoAddEligibleDoc${status.count-1}" data-rule-required="true" readonly="true"></form:input></span>
																	
															<span class="col-lg-1 padding-right-0 padding-left-0">		<form:checkbox class="margin-left-0" path="csmrInfo.ownerList[${status.count-1}].docStatus" value="Y" /> </span>
																	
																	</td>
																	
																<td><form:input name="" type="text"
																	class="form-control"
																	path="csmrInfo.ownerList[${status.count-1}].remark"
																	id="remark${status.count-1}" data-rule-required="true" ></form:input>
																	
																	</td>	
																	
																			
														</tr>
													</c:forEach>
										</table>
									</div>
								</div>
							</div>
						</div>
						<h4>Water Supply Zone</h4>
						<div class="form-group">
					<label for="" class="col-sm-2 control-label">Water Supply Zone<span class="mand">*</span></label>
					<div class="col-sm-4">
						<form:select  class="form-control" path="csmrInfo.csCodDwzId1" id="zone">
							<form:option value="" >--- Select Zone ---</form:option>
							<c:forEach items="${command.supplyZoneList}" var="wzone">
							<form:option value="${wzone.lookUpCode}">${wzone.lookUpCode}</form:option>
							</c:forEach>
						</form:select>
					</div>
				</div>
										<div class="form-group padding-top-20">
					<label for="" class="col-sm-2 control-label">Upload Site Map<span class="mand">*</span></label>					
					<apptags:formField fieldType="7" labelCode=""
						hasId="true" fieldPath="checkList[0]"
						isMandatory="false" showFileNameHTMLId="true"
						fileSize="BND_COMMOM_MAX_SIZE"
						maxFileCount="CHECK_LIST_MAX_COUNT"
						validnFunction="CHECK_LIST_VALIDATION_EXTENSION"
						currentCount="1" />
						</div>
						
								<div class="form-group padding-top-20">
					<label class="col-sm-2 control-label required-control" for="siteAddress"><spring:message code="" text="Site Address" /></label>
					<div class="col-sm-4">
						<form:textarea class="form-control" path="siteAddress" id="siteAddress" maxlength="100" readonly="true"></form:textarea>
					</div>

						<div class="form-group margin-top-20" id="remarkId">
							<c:forEach var="remarks" items="${command.remarkList}" varStatus="status">
								<div class="form-group">
									<label for="" class="col-sm-2 control-label "><spring:message code="" text="${command.desgnNameList[status.index]} Remark" /></label>
									<div class="col-sm-10">
										<input type="text" value="${command.remarkList[status.index]}" class="form-control margin-bottom-5" readonly="readonly" />
									</div>
								</div>
							</c:forEach>
						</div>

						<form:hidden path="" value="${command.csmrInfo.locId}" id="connectionLocID" />
				</div>
										<form:hidden path="workflowActionDto.decision" value="" id="decision"/>				
				<div class="form-group padding-top-20">
			    <apptags:textArea labelCode="workflow.checkAct.remark" path="workflowActionDto.comments" isMandatory="true" cssClass="mandColorClass comment"/>
				</div>
						
						
					 <div class="text-center">	
	<button type="button" class="btn btn-blue-2" onclick="saveOrUpdate(this,'APPROVED')" id="submitdiv"><spring:message code="water.btn.submit"/></button>
			<input type="button" class="btn btn-danger"
							onclick="window.location.href='AdminHome.html'"
							value="<spring:message code="water.btn.cancel"/>" />
							<button type="button" class="btn btn btn-warning" onclick="saveOrUpdate(this,'REJECTED')" id="submitdiv"><spring:message code="" text="Generate Rejection Letter"/></button>
							<button type="button" class="btn btn-success" onclick="generateFpLetter(this)" id="fpLetterId"><spring:message code="" text="Generate FP-Letter"/></button>
			</div>	
						
						<%-- <apptags:CheckerAction></apptags:CheckerAction> --%>
						</div>
						
						
							
		<%-- 			 <div class="text-center">	
	<button type="button" class="btn btn-blue-2" onclick="saveOrUpdate(this)" id="submitdiv"><spring:message code="water.btn.submit"/></button>
			<input type="button" class="btn btn-danger"
							onclick="window.location.href='AdminHome.html'"
							value="<spring:message code="water.btn.cancel"/>" />
			</div>	 --%>	
				
			</form:form>
			</div>
		</div>
	</div>
			
		