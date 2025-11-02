<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script>

function generateFpLetter(element){
	  
	  var idnId=$("#appId").val();//750588;
	  var divName = '.content-page';
		var requestData = {
				"idnId":idnId
		};
	  	var URL = 'NonSlumFPLetter.html?#';
		var ajaxResponse = doAjaxLoading(URL, requestData, 'html',divName);
		$(divName).removeClass('ajaxloader');
		$(divName).html(ajaxResponse);
		prepareTags();
}

function getProcessFourView(id){
	
	var requestData = {
			"id":id,
	};
  	var URL = 'ProcessFive.html?getProcessFourData';
  	var	 ajaxResponse =__doAjaxRequest(URL,'POST',requestData, false);
  	$("#processviewDivList").html(ajaxResponse);
}

function saveOrUpdate(element) {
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
	}
	if(errorList.length >0){
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	}else{
		var appId = $('#appId').val();
		 return saveOrUpdateForm(element,"Your application for new Water connection saved successfully!", 'AdminHome.html', 'saveProcessFive');
 /*  } */
}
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

function viewPro5Data(processName){	
	
	if(processName == "processFiveView"){
		var divName = '.content-page';
		var ajaxResponse = doAjaxLoading('ProcessFive.html?processFiveView', {}, 'html',divName);
		$(divName).removeClass('ajaxloader');
		$(divName).html(ajaxResponse);
		prepareTags();		
	}else{
		var requestData = {};
		var URL = 'ProcessFive.html?'+processName;
		var ajaxResponse = __doAjaxRequest(URL, 'POST', requestData, false);
		$("#processviewDivList").html(ajaxResponse); 
		$("#Pro5Div").hide();
	}
}

</script>
<style>

@media print {
	@page {
		size: A4 landscape;
		margin: 0.5cm;
	}
	#left_menu {
		display: none;
	}
	.topbar {
		display: none;
	}
	#wrapper.enlarged .content-page {
    	margin-left: 0px;
	}
	.content-page {
	    margin-left: 280px;
	    position: relative;
	    padding-top: 0px;
	}
	footer {
		display: none;
	}
	#buttDiv {
		display: none;
	}
}

</style>
<div id="processviewDivList">
	<form:form action="ProcessFive.html" class="form-horizontal form" name="ProcessFive" id="ProcessFive">
	<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv" style="display: none;"></div>
		<!-- <div class="padding-top-20" id="viewPro5Div"></div>	 -->
		<div class="padding-top-20" id="Pro5Div">
		<jsp:include page="/jsp/tiles/validationerror.jsp" />
				<input type="hidden" id="appId" value="${command.csmrInfo.apmApplicationId}" />
				<input type="hidden" id="taskId" value="${command.workflowActionDto.taskId}" />
				<input type="hidden" id="serviceId" value="${command.serviceId}" />
				<input type="hidden" id="appId" value="${data.process4Master.idnNo}" />							
				<table id="tbl2" class="table table-bordered">
					<tr>
							<th>IDN No.</th>
							<th>Building No.</th>
							<th>Building Name</th>
							<th>Action</th>
													
						</tr>
				<c:forEach items="${command.processFourList}" var="data">
				
			
						
						<tr>
							<td><form:input path="" value="${data.process4Master.idnNo}" class="form-control" type="text"  readonly="true"/></td>
							<td><form:input path="" value="${data.buildingNoDesc}" class="form-control" type="text"  readonly="true"/></td>
							<td><form:input path="" value="${data.buildingName}" class="form-control" type="text"  readonly="true"/></td>
							<td><a data-placement="top"
															title="View" class="btn btn-danger btn-sm"
															data-original-title="<spring:message code="" text="View"/>"
															id=vieConData onclick="getProcessFourView(${data.process4Master.abmProc4iId})"><i
																class="fa fa-eye"></i></a></td>
						</tr>
				
				</c:forEach>
				</table>
				</div>	
				<c:if test="${command.viewMode ne 'Y'}">
				<c:if test="${command.processLevel eq '5'}">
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
													<apptags:filedownload filename="${singleDoc.lookUpCode}" dmsDocId="${singleDoc.lookUpType}" filePath="${download}" actionUrl="ProcessFive.html?Download"></apptags:filedownload>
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
				
				<div id="buttDiv">
						<div class="form-group " id="remarkId">
			<c:forEach var="remarks" items="${command.remarkList}"
				varStatus="status">
				<label for="" class="col-sm-2 control-label "><spring:message
						code="" text="${command.desgnNameList[status.index]} Remark" /></label>
				<div class="col-sm-10">
					<input type="text" value="${command.remarkList[status.index]}"
						class="form-control margin-bottom-5" readonly="readonly" />
				</div>
			</c:forEach>
		</div>	
				
				<apptags:CheckerActionForNewWater hideForward="true" hideRejection="true" hideFinalRejection="true"></apptags:CheckerActionForNewWater>
		<c:if test="${!command.processPrint }">
		<div class="text-center">	
	<form:button type="button" class="btn btn-blue-2" onclick="saveOrUpdate(this)" id="submitdiv"><spring:message code="water.btn.submit"/></form:button>
			<input type="button" class="btn btn-danger"
							onclick="window.location.href='AdminHome.html'"
							value="<spring:message code="water.btn.cancel"/>" />
							<%-- <button type="button" class="btn btn-blue-2" onclick="generateFpLetter(this)" id="fpLetterId"><spring:message code="" text="Generate FP-Letter"/></button> --%>
			</div>	
			</c:if>
			</div>
				</c:if>
		
	</form:form>
			</div>