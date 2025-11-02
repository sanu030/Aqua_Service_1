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
<script type="text/javascript" src="js/water/checkerActionNewWater.js"></script>
<script>
/*$(document).ready(function() {

 if ($("#taskName").val() == 'Water Process Approval') {
	$('.approval').show();
	$('.issueApproval').hide();
} else {
	$('.issueApproval').show();
	$('.approval').hide();
	}
}); */

function adcrView(){	
	var appId = $('#appId').val();
	var requestData = {
		'applicationNumber' : appId
	}
	var returnData = __doAjaxRequest('ADCRDocumentViewController.html?getDocumentDetails', 'POST', requestData,false, 'html');
	openPopupWithResponse(returnData);
}

function saveProcesssApproval(element) {
	if(checkValidation()){
    return saveOrUpdateForm(element,"Your application for new Water connection saved successfully!", 'AdminHome.html', 'saveProcessApproval');
	}
}

function saveProcesssApprovalAuthrity(element) {
	if(checkValidation()){
    return saveOrUpdateForm(element,"Your application for new Water connection saved successfully!", 'AdminHome.html', 'issuedApprovedPForm');
	}
 }
 
function updatePForm(element) {
    return saveOrUpdateForm(element,"Your application for new Water connection saved successfully!", 'pFormIssueAuth.html?pFormView', 'updatePForm');
 }
 
 function checkValidation(){
	 var errorList = [];
		var decision = $("input:radio[name='workflowActionDto.decision']").filter(":checked").val();
		if(decision == undefined || decision == ""){
			errorList.push("Please Select Decision");
		}else if(decision == "SEND_BACK"){
			if($("#serverEvent").val()=="0" || $("#serverEvent").val()==null){
				errorList.push("Please Select Event");
			}
			if($("#eventEmp").val()==null){
				errorList.push("Please Select Employee");
			}
		}else if(decision == "FORWARD_TO_EMPLOYEE"){
			if($("#roleType").val()=="0" || $("#roleType").val()==null){
				errorList.push("Please Select Role");
			}
			if($("#empId").val()==null){
				errorList.push("Please Select Employee");
			}
		}		
		if(errorList.length >0){
			$("#errorDiv").show();
			displayErrorsOnPage(errorList);
			return false;
		}
		return true;
 }
function viewProcessesData(processName){
	var requestData = {
	};
	var URL = 'ProcessApproval.html?'+processName;
	var ajaxResponse = __doAjaxRequest(URL, 'POST', requestData, false);
	$("#viewProcessDiv").html(ajaxResponse);
}

function openProcessFourForm(){
	var requestData =__serializeForm("#ProcessFour");
  	var URL = 'ProcessApproval.html?openNextPageDetail';
  	var	 ajaxResponse =__doAjaxRequest(URL,'POST',requestData, false);
  	$("#viewProcessDiv").html(ajaxResponse);
}
function viewPForm(processFourId, ccnCategoryTypeCode) {
	
	var requestData = {
		'processFourId' : processFourId,
		'ccnCategoryTypeCode' : ccnCategoryTypeCode
	}
	var URL = 'PForm.html?generatePFormReport';
	var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
	window.open(returnData, '_blank');
}
</script>

<apptags:breadcrumb ></apptags:breadcrumb>
	<div class="content">
		<div class="widget">
			<div class="widget-header">
				<h2>Scrutiny Process Approval</h2>
				<apptags:helpDoc url="ProcessApproval.html"></apptags:helpDoc>
			</div>
			<div class="widget-content padding">
				<div class="mand-label clearfix">
					<span><spring:message code="water.fieldwith"/> <i class="text-red-1">*</i> <spring:message code="water.ismandtry"/>
					</span>
				</div>
				<jsp:include page="/jsp/tiles/validationerror.jsp" />
				<div class="form-horizontal form text-center"><h4>Connection Type : ${command.csmrInfo.ccnCategoryDesc}</h4></div>
				<input type="hidden" id="appId" value="${command.csmrInfo.apmApplicationId}" />
				<input type="hidden" id="taskName" value="${command.taskName}">
				<input type="hidden" id="taskUrl" value="${command.taskUrl}">
	
			<form:form action="ProcessApproval.html"
				class="form-horizontal form" name="ProcessApproval"
				id="ProcessApproval">
				<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv" style="display: none;"></div>
							<c:if test="${command.slumOrNonSlum eq 'N' }">
					<a href="#" onclick="viewProcessesData('processOneView')"><input type="button" class="btn btn btn-info"
							value="<spring:message code="" text="Process 1&2"/>" /></a>
				<%-- 	<a href="#" onclick="viewProcessesData('processTwoView')"><input type="button" class="btn btn btn-secondary"
							value="<spring:message code="" text="Process Two"/>" /></a> --%>
					<a href="#" onclick="viewProcessesData('processThreeView')"><input type="button" class="btn btn btn-info"
							value="<spring:message code="" text="Process Three"/>" /></a>
					<a href="#" onclick="viewProcessesData('processFourView')"><input type="button" class="btn btn btn-info"
							value="<spring:message code="" text="Process Four"/>" /></a>
					<a href="#" onclick="viewProcessesData('processFiveView')"><input type="button" class="btn btn btn-info"
							value="<spring:message code="" text="Process Five"/>" /></a>
				</c:if>
				<c:if test="${command.slumOrNonSlum eq 'S' }">
					<a href="#" onclick="viewProcessesData('processFourViewSlum')"><input type="button" class="btn btn btn-info"
							value="<spring:message code="" text="Process One"/>" /></a>
					<a href="#" onclick="viewProcessesData('processFiveView')"><input type="button" class="btn btn btn-info"
							value="<spring:message code="" text="Process Two"/>" /></a>
				</c:if>
				<c:if test="${command.serviceShrtName eq 'ADCR' }">
					<button type="button" class="btn btn btn-primary" onclick="adcrView()" id="submitdiv">
						<spring:message code="water.adcr.data" text="AutoDCR Request Data" />
					</button>
				</c:if>
								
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
													<apptags:filedownload filename="${singleDoc.lookUpCode}" dmsDocId="${singleDoc.lookUpType}" filePath="${download}" actionUrl="ProcessApproval.html?Download"></apptags:filedownload>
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
				
				
				<div class="padding-top-20" id="viewProcessDiv">
				
				</div>
				<div class="form-group " id="remarkId">
					<c:forEach var="remarks" items="${command.remarkList}" varStatus="status">
					<div class="form-group">
						<label for="" class="col-sm-2 control-label "><spring:message code="" text="${command.desgnNameList[status.index]} Remark" /></label>
						<div class="col-sm-10">
							<input type="text" value="${command.remarkList[status.index]}" class="form-control margin-bottom-5" readonly="readonly" />
						</div>
						</div>
					</c:forEach>
				</div>
				<c:if test="${not empty command.pFormDtoList && command.taskUrl eq 'pFormIssueAuth.html'}">
							<div class="table-responsive">
						<table class="table table-bordered text-center" id="pForm_Details">
							<%-- && userSession.employee.designation.dsgshortname eq 'AEWW' --%>
								<thead>
									<tr>
										<th class="center"><spring:message code="" text="Application Number" /></th>
										<th class="center"><spring:message code="" text="View P-Form (PDF)" /></th>
									</tr>
								</thead>
							
							<tbody>
								
									<c:forEach items="${command.pFormDtoList}" var="pFormDtoList" varStatus="status">
										<tr>
											<td align="center">${pFormDtoList.pFormId}</td>
											<td align="center"><a data-toggle="tooltip" data-placement="top" title="" class="btn btn-success btn-sm" data-original-title="View" id=view
												onclick="viewPForm('${pFormDtoList.processFourId}','${pFormDtoList.ccnCategoryTypeCode}');"><i class="fa fa-print"></i></a></td>

										</tr>
									</c:forEach>
								
							</tbody>
						</table>
					</div>
					</c:if>
				<%-- <apptags:CheckerAction></apptags:CheckerAction> --%>
			
			<%-- Customized Checker Action Tag Start--%>		
				
<apptags:CheckerActionForNewWater hideRejection="true" hideFinalRejection="true"></apptags:CheckerActionForNewWater>

<%-- Customized Checker Action Tag End--%>

				<div class="text-center">
				<c:if test="${command.taskUrl eq 'ProcessApproval.html'}">
					<form:button type="button" class="btn btn-blue-2 approval" onclick="saveProcesssApproval(this)" id="submitdivApp">
						<spring:message code="water.btn.submit" />
					</form:button>
					</c:if>
					<c:if test="${command.taskUrl eq 'pFormIssueAuth.html'}">
						<form:button type="button" class="btn btn-blue-2 issueApproval" onclick="saveProcesssApprovalAuthrity(this)" id="submitdivApp">
							<spring:message code="water.btn.submit" />
						</form:button>
						<form:button type="button" class="btn btn-warning issueApproval" onclick="updatePForm(this)" id="submitdivApp">
							<spring:message text="Update P-Form" />
						</form:button>
					</c:if>
					<input type="button" class="btn btn-danger" onclick="window.location.href='AdminHome.html'" value="<spring:message code="water.btn.cancel"/>" />
				</div>

			</form:form>
		</div>
		</div>
		</div>
				