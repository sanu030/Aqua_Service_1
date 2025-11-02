<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/file-upload.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/water/ComplianceCertiDetails.js"></script>
<script type="text/javascript" src="js/water/newWaterApproval.js"></script>
<script>
$(document).ready(function() {
 	/* if($("#decisionFlag").val()=='M'){
		$(".consultantClass").remove();
		$(".mcgmClass").show();
		$(".compDescisionClass").remove();
		$(".compTable").show();
		$("#mcgmId").text(1);
	}else if($("#decisionFlag").val()=='C'){ */
		$(".mcgmClass").remove();
		$(".consultantClass").show();
		$(".compDescisionClass").remove();
		$(".compTable").show();
	/* }else{
		$(".consultantClass").hide();
		$(".mcgmClass").hide();
		$(".compTable").hide();
	}  */
	getReceiptData();
});
function submitDecision(){
	var decision = $('input[name="complianceDecision"]:checked').val();
	if (decision == 'MCGM') {
		$(".consultantClass").remove();
		$(".mcgmClass").show();
		$("#decisionFlag").val('M');	
		$("#mcgmId").text(1);
	} else {
		$(".mcgmClass").remove();
		$(".consultantClass").show();
		$("#decisionFlag").val('C');
	}
	$(".compDescisionClass").remove();
	$(".compTable").show();
}
function saveOrUpdate(element) {
	     return saveOrUpdateForm(element,"Your application for new Water connection saved successfully!", 'AdminHome.html', 'saveComplianceCertificate');

  }
  
function openCcnApprovalNewForm(){	
	var errorList = [];
	performValidation(errorList,'N');
	var currentCcnCount=$("#wingNo").val();
	var ccnListSize=$("#listSize").val();
	var csCcnStatus = $("#csCcnStatus").val();	
	var ccnStatusCode = $("#ccnStatus option:selected").attr("code").trim();// CCN Status Code
	var ccnStatType; // CCN Status should match with CCN status type.
	if ((ccnStatusCode != undefined && ccnStatusCode != "" && ccnStatusCode && ccnStatusCode == 'MSP')
			|| (ccnStatusCode != undefined && ccnStatusCode != ""
					&& ccnStatusCode && ccnStatusCode == 'CPX')) {
		ccnStatType = csCcnStatus.substr(0, 3);
	} else {
		ccnStatType = csCcnStatus.substr(0, 2);
	}
	if (ccnStatType == "MA" || ccnStatType == "CP" || ccnStatType == "SB") {
		if ($("#ccnNUmberLink").val() == "") {
			if(!($('#ccnStatus option:selected').attr('code').startsWith("CP") && $("#billingRule").val()=="Fixed Bill as per month")){
			errorList.push("Please Enter Link CCN Number");
			}
		}
	}	
	var csDate = $("#csDate").val();
	if (csDate == "" || csDate == undefined) {		
		errorList.push("Please Select Connection Date");
	}
	
	if(ccnListSize != undefined && currentCcnCount != undefined && ccnListSize == parseInt(currentCcnCount)+1 ){
		var decision = $('input[name="workflowActionDto.decision"]:checked').val();
		if(decision == undefined || decision == ""){
			errorList.push("Please Select Decision");		
		}
		errorList.push("Please Click Submit Button");
	}
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);

	}else{
	var requestData =__serializeForm("#NewWaterApproval");
  	var URL = 'NewWaterApproval.html?openNextPageDetail';
  	var	 ajaxResponse =__doAjaxRequest(URL,'POST',requestData, false);
  	$("#multiForm").html(ajaxResponse);
  	showConfirmBoxToProceed();
	}
	
}

function openNewWaterConnectionForm(count){		
	var requestData = {
			"wingNo" : count
	}
	var URL = 'NewWaterApproval.html?openPageDetail';
	var ajaxResponse = __doAjaxRequest(URL, 'POST', requestData, false);
	$("#multiForm").html(ajaxResponse);	
	$("#wingNo").val(count);
}

function showConfirmBoxToProceed() {
	var errMsgDiv = '.child-popup-dialog';
	var message = '';
	var ok = 'ok';
	var csCcn=$("#genratedCsCcn").val();
	message += '<h5 class=\'text-center text-blue-2 padding-5\'>' + "Connection No."+ csCcn +" generated Successfully.Please Note this CCN for generation of Additional Submeter CCN" + '</h5>';
	message += '<div class=\'text-center\'><input type=\'button\' class= "btn btn-success" value=\''+ ok + '\'  id=\'btnNo\' onclick="closeBox()"/></div>';
	$(errMsgDiv).addClass('ok-msg').removeClass('warn-msg');
	$(errMsgDiv).html(message);
	$(errMsgDiv).show();
	$('#btnNo').focus();
	showModalBoxWithoutClose(errMsgDiv);
}

function closeBox() {
	$.fancybox.close();	
}

</script>



<apptags:breadcrumb></apptags:breadcrumb>

<!-- Start Content here -->
<div class="content">
	<!-- Start info box -->
	<div class="widget">		
		<div id="multiForm">
			<div class="widget-content padding">
				<form:form action="NewWaterApproval.html" method="post" class="form-horizontal" name="NewWaterApproval" id="NewWaterApproval">
					<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv" style="display: none;"></div>
					<jsp:include page="/jsp/tiles/validationerror.jsp" />
					<form:input type="hidden" id="wingNo" path="buildingcount" />
					<form:input type="hidden" id="genratedCsCcn" path="csCcn" />
					<form:input type="hidden" id="listSize" value="${command.csmrInfoMap.size()}" path="" />


					<div id="newwaterFormPage">
						<c:forEach items="${command.csmrInfoMap }" varStatus="status" var="map">
							<a href="#" onclick="openNewWaterConnectionFormView(${status.index})"> <c:if test="${map.value.csCcn ne null }">
									<c:choose>
										<c:when test="${status.index eq command.buildingcount}">
											<input type="button" class="btn btn btn-default" value="<spring:message code="" text="CCN No-${status.count} : ${map.value.csCcn}"/>" />
										</c:when>
										<c:otherwise>
											<input type="button" class="btn btn btn-info" value="<spring:message code="" text="CCN No-${status.count} : ${map.value.csCcn}"/>" />
										</c:otherwise>
									</c:choose>
								</c:if> <c:if test="${map.value.csCcn eq null }">
									<c:choose>
										<c:when test="${status.index eq command.buildingcount}">
											<input type="button" class="btn btn btn-default" value="<spring:message code="" text="CCN No-${status.count}"/>" />
										</c:when>
										<c:otherwise>
											<input type="button" class="btn btn btn-info" value="<spring:message code="" text="CCN No-${status.count}"/>" />
										</c:otherwise>
									</c:choose>
								</c:if>
							</a>
						</c:forEach>
						<jsp:include page="/jsp/water/CompliacneNewWaterInfo.jsp"></jsp:include>

					</div>

					<c:if test="${command.processPrint }">
						<div class="text-center">
							<button onclick="printDiv('newwaterFormPage');" class="btn btn-primary hidden-print">
								<i class="fa fa-print"></i>
								<spring:message code="" text="Print" />
							</button>
						</div>
					</c:if>













































				</form:form>
			</div>
		</div>
	</div>
</div>

