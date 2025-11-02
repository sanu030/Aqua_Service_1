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
	if(errorList.length>0){
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	}else{
	if(decision=="REJECTED"){
		generateRejectionLetter();
	}else{
		var appId = $('#appId').val();
	var status = saveOrUpdateForm(element, "Your application for new Water connection saved successfully!", 'NewWaterConnectionForm.html?getFilterData&applicationId='+appId, 'saveSlumProcess');
	return status;
  }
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
</script>
<apptags:breadcrumb ></apptags:breadcrumb>
	<div class="content">
		<div class="widget">
			<div class="widget-header">
				<h2>Scrutiny (Process 1 Slum)</h2>
				<apptags:helpDoc url="SlumProcessFour.html"></apptags:helpDoc>
			</div>
			<div class="widget-content padding">
				<div class="mand-label clearfix">
					<span><spring:message code="water.fieldwith"/> <i class="text-red-1">*</i> <spring:message code="water.ismandtry"/>
					</span>
				</div>
				<input type="hidden" id="appId" value="${command.csmrInfo.apmApplicationId}" />				 
			
				 
				 
				  <jsp:include page="/jsp/water/WaterSlumProcessFourData.jsp" />
				
				 
				
		 </div>
		 </div>
		 </div>
				 