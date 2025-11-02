<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<script type="text/javascript" src="js/mainet/file-upload.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript">
$(document).ready(function(){
$('.lessthancurrdate').datepicker({
	dateFormat: 'dd/mm/yy',	
	changeMonth: true,
	changeYear: true,
		minDate: $("#prevDate0").val(),
	maxDate: '-0d',
	yearRange: "-100:-0",
});
prepareMeterDateTag();
var currmeterStatus =$('option:selected', '#cpdMetStatus').attr('code');
if(currmeterStatus == 'COF' || currmeterStatus == 'MOK' ||currmeterStatus == 'MOT'){
	$("#c01Flag").prop("checked", false);	
	$("#c01Flag").attr("disabled", true);
}
$("#cpdMetStatus").change(function(){
    var meterStatus = $('option:selected', '#cpdMetStatus').attr('code');
    if(meterStatus == 'MOK' || meterStatus == 'MOT' || meterStatus == 'COF' ){
		$("#c01Flag").prop("checked",false);	
		$("#c01Flag").attr("disabled", true);
	}	else{
		$("#c01Flag").attr("disabled", false);
	}
    
});

});


function confirmToProceed(element){ 
	  	var theForm	=	'#meterReadingViewCorrectionForm';
		var requestData = {};
		requestData = __serializeForm(theForm);
		var returnData =__doAjaxRequest('WaterBillApproval.html?proceed','POST',requestData, false,'html');
			$(formDivName).html(returnData);
}
 function saveData(element)
{
	 
	var result= saveOrUpdateForm(element,"Meter reading done successfully!", 'AdminHome.html' ,'saveUpdatedReading');
	prepareChallanDateTag();
	return result;
} 

 function editMeterReading(element){ 
		//alert("hii");
		  
			var requestData = {};
		   // requestData = __serializeForm(theForm);
			var returnData =__doAjaxRequest('WaterBillApproval.html?MeterReadingViewEdit','POST',requestData, false,'html');
			$(formDivName).html(returnData);
		 
	}


 function meterReadingEditBack(element){
		var requestData = {};
		var response =__doAjaxRequest('WaterBillApproval.html?meterReadingEditBack', 'post', requestData, false, 'html');
		$(formDivName).html(response);
	}
 function prepareMeterDateTag() {
		var dateFields = $('.lessthancurrdate');
		dateFields.each(function () {
			var fieldValue = $(this).val();
			if (fieldValue.length > 10) {
				$(this).val(fieldValue.substr(0, 10));
			}
		});
	}
</script>
 
 <div class="content">
	<!-- Start info box -->
	<div class="widget">
		<div class="widget-header">
			<h2><spring:message code="water.meterViewe"/></h2>
			<div class="additional-btn">
				<a href="#" data-toggle="tooltip" data-original-title="Help"><i
					class="fa fa-question-circle fa-lg"></i></a>
			</div>
		</div>
		<div class="widget-content padding">
			<div class="mand-label clearfix">
				<span><spring:message code="water.fieldwith"/><i class="text-red-1">*</i><spring:message code="water.ismandtry"/> 
				</span>
			</div>
			<form:form action="WaterBillApproval.html" method="post"
				class="form-horizontal" name="meterReadingViewCorrectionForm"
				id="meterReadingViewCorrectionForm">
				<jsp:include page="/jsp/tiles/validationerror.jsp" />
				
			
			 
					<div class="table-responsive max-height-300 padding-top-10">
						<table class="table table-bordered table-condensed table-striped">
							<tr>
								<th width="20"><spring:message code="water.nodues.Folio"/></th>
								<th width="70"><spring:message code="water.ConnectionNo"/></th>
								<th width="100"><spring:message code="water.meterReading.PreviousReading"/></th>
								<th width="100"><spring:message code="water.met.PreviousStatus"/></th>
								<th width="100"><spring:message code="water.meterReading.PreviousGapCode"/></th>
								<th width="100"><spring:message code="water.meterReading.PreviousReadingDate"/></th>
								<th width="100"><spring:message code="water.meterReading.Status"/></th>
								<th width="100"><spring:message code="water.meterReading.CurrentReading"/></th>
								
							</tr>
							
							
								<tr>
								
						<%-- <fmt:formatDate pattern="dd/MM/yyyy" value="${data.meterInstallDate}" var="installDateDta" /> --%>
								
									  <td><form:input path="dto.folio"
									 type="text" class="form-control disablefield" readonly="true"></form:input></td>
									<td><form:input path="dto.csmrInfoDto.csCcn"
											type="text" class="form-control disablefield" disabled="true"></form:input></td>
									
					 
											
											<td><form:input path="dto.cmrPrevRdg"  class="form-control hasNumber" maxlength="8" 
											 readonly="true"/></td>
											 
										<td><form:input path="dto.prevMtrStatus"  class="form-control hasNumber" maxlength="8" 
											readonly="true"/></td>	 
											 
										<td><form:input path="dto.prevGap"  class="form-control hasNumber" maxlength="8" 
								            readonly="true"/></td>	 
							            <td><form:input path="dto.prevDate"  
											  class="form-control disablefield" id="prevDate0" readonly="true"></form:input></td>
											
										<td><form:input path="dto.cutRestoreFlag"  class="form-control hasNumber" maxlength="8" 
											 readonly="true"/></td>	  

									
										
										<%-- <td><c:set var="baseLookupCode1" value="GAP" /> <form:select
											path="entityList[${status.index}].cpdGap" disabled="true"
											class="form-control" id="gapCode${status.index}">
											<c:forEach items="${command.getLevelData(baseLookupCode1)}"
												var="lookUp1">
												<form:option value="${lookUp1.lookUpId}">${lookUp1.lookUpCode}</form:option>
											</c:forEach>
										</form:select></td> --%>
											
											<td>
			<fmt:formatNumber type="number" value="${command.dto.cmrLstRdg}" groupingUsed="false" maxFractionDigits="0" minFractionDigits="0" var="currReading"/>								
											<form:input
											path="dto.cmrLstRdg" type="text"
											class="form-control" value="${currReading}"></form:input></td>
											
											
											
								</tr>
								<tr>
							<th width="100"><spring:message code="" text="Current Reading Date"/></th>
								<th width="100"><spring:message code="water.met.CurrentStatus"/></th>
								<th width="80"><spring:message code="water.meterReading.NumberOfDays"/></th>
								<th width="80"><spring:message code="water.meterReading.Consumption"/></th>
								<th width="80"><spring:message code="water.meterReading.GapCode"/></th>
								<th width="80"><spring:message code="water.meterReading.WaterCharges"/></th>
								<th width="80"><spring:message code="water.meterReading.extraConsumption"/></th>
								<th width="80"><spring:message code="water.meterReading.c01"/></th>
							</tr>
							<tr>
							<td><form:input
											path="dto.cmrLstReadingDate" type="text"
											class="form-control lessthancurrdate" ></form:input></td>
											
											<td><c:set var="baseLookupCode" value="MST" /> <form:select path="dto.cpdMetStatus" id="cpdMetStatus"
											disabled="${command.dto.cutRestoreFlag eq 'P' ? true : false ||
										command.dto.cutRestoreFlag eq 'C' ? true : false || command.dto.meterType  eq 'NMR' ? true : false}"
											class="form-control">
											<form:option value="0">Select</form:option>
											<c:forEach items="${command.getLevelData(baseLookupCode)}"
												var="lookUp">
												<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}" >${lookUp.lookUpCode}</form:option>
											</c:forEach>
										</form:select></td>
											<td><form:input	path="dto.cmrNoOfDays" type="text"
											class="form-control disablefield" disabled="true"></form:input></td>
											
											<td>
<fmt:formatNumber type="number" value="${command.dto.getCmrConsumption()}" groupingUsed="false" maxFractionDigits="0" minFractionDigits="0" var="consumption"/>											
											<form:input	path="dto.CmrConsumption" type="text"
											class="form-control disablefield" disabled="true" value="${consumption}"></form:input></td>
											  
									<%-- <td><c:set var="baseLookupCode1" value="GAP" /> <form:select
											path="entityList[${status.index}].cpdGap"
											class="form-control" id="gapCode${status.index}">
											<c:forEach items="${command.getLevelData(baseLookupCode1)}"
												var="lookUp1">
												<form:option value="${lookUp1.lookUpId}" >${lookUp1.lookUpCode}</form:option>
											</c:forEach>
										</form:select></td> --%>
									<%-- <td><form:input
											path="entityList[${status.index}].mrdMtrread" type="text"
											tabindex="${status.index+100}" id="mrdMtrread${status.index}"
											class="form-control hasNumber" maxlength="8" onblur="return checkConcumption(${status.index},${data.csCcn});" disabled="true"></form:input></td> --%>
									
									      <td><form:input	path="dto.cpdGap" type="text"
											class="form-control disablefield" disabled="true"></form:input></td>
											
											<td>
	<fmt:formatNumber type="number" value="${command.dto.waterCharges}" groupingUsed="false" maxFractionDigits="0" minFractionDigits="0" var="wc"/>										
											<form:input	path="dto.waterCharges" type="text"
											class="form-control disablefield" disabled="true" value="${wc}"></form:input></td>
											
											<td>
	<fmt:formatNumber type="number" value="${command.dto.extraConsumption}" groupingUsed="false" maxFractionDigits="0" minFractionDigits="0" var="extraConsumption"/>											
											<form:input	path="dto.extraConsumption" type="text"
											class="form-control disablefield" disabled="true" value="${extraConsumption}"></form:input></td>
											
											<td class="text-center">
											<c:choose>
					<c:when test="${command.showSubmit eq 'Y'}">
						<form:checkbox path="dto.c01Flag" value="Y" id="c01Flag" style="margin-top:4px;" disabled="true"></form:checkbox>
								<spring:message code="water.meterReading.c01" text="C01"/>	
											 
					</c:when>
					<c:otherwise>
						<form:checkbox path="dto.c01Flag" value="Y" id="c01Flag" style="margin-top:4px;"></form:checkbox>
								<spring:message code="water.meterReading.c01" text="C01"/>		
					</c:otherwise>
					</c:choose>
					
								</td>
								</tr>
						</table>
					</div>
					
					<div class="text-center padding-top-10">
					<c:choose>
					<c:when test="${command.showSubmit eq 'Y'}">
					<button type="button" class="btn btn-success"
							onclick="return saveData(this);"><spring:message code="water.Save"/></button>
							
							<button type="button" class="btn btn-warning"
							onclick="return editMeterReading(this);"><spring:message code="" text="Edit"/></button>
					
					</c:when>
					<c:otherwise>
						<button type="button" class="btn btn-success"
							onclick="return confirmToProceed(this);"><spring:message code="" text="Proceed"/></button>
						<button type="button" class="btn btn-warning"
				onclick="meterReadingEditBack(this)" id="back">
				<spring:message code="" text="Back"/>
			</button>	
							
					</c:otherwise>
					</c:choose>
					
						
					</div>
					
					
			</form:form>
		</div>
	</div>
	</div>
	<!-- End of info box -->
 
