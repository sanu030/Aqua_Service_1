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
function saveOrUpdate(element) {
	
	var decision = $("input:radio[name='workflowActionDto.decision']").filter(":checked").val();
	var slum=$("#slumNonSlum").val();
	if(decision=="REJECTED" && slum=="S"){
		generateRejectionLetter();
	}else{
		var appId = $('#appId').val();
		 return saveOrUpdateForm(element,"Your application for new Water connection saved successfully!", 'NewWaterConnectionForm.html?getFilterData&applicationId='+appId, 'saveProcessFour');
  }
}

function openProcessFourForm(){
	var requestData =__serializeForm("#ProcessFour");
  	var URL = 'ProcessFour.html?openNextPageDetail';
  	var	 ajaxResponse =__doAjaxRequest(URL,'POST',requestData, false);
  	$("#processourDiv").html(ajaxResponse);
	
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

</script>
<div id="processourDiv">
<apptags:breadcrumb ></apptags:breadcrumb>
	<div class="content">
		<div class="widget">
			<div class="widget-header">
				<h2>Scrutiny (Process 4)</h2>
				<apptags:helpDoc url="ProcessFour.html"></apptags:helpDoc>
			</div>
			<div class="widget-content padding">
				<div class="mand-label clearfix">
					<span><spring:message code="water.fieldwith"/> <i class="text-red-1">*</i> <spring:message code="water.ismandtry"/>
					</span>
				</div>			
			<input type="hidden" id="appId" value="${command.csmrInfo.apmApplicationId}" />
			<input type="hidden" value="${command.slumOrNonSlum}" id="slumNonSlum"/>
			
				
				<jsp:include page="/jsp/water/ProcessFourData.jsp" /> 
				
				
		</div>
		</div>
		</div>
		</div>