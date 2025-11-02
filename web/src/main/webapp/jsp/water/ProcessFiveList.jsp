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
function printdiv(printpage) {
	var headstr = "<html><head><title></title><link href='assets/css/style-responsive.css' rel='stylesheet' type='text/css' /><link href='assets/css/style.css' rel='stylesheet' type='text/css' /></head><body>";
	var footstr = "</body>";
	var newstr = document.all.item(printpage).innerHTML;	
	var oldstr = document.body.innerHTML;
	document.body.innerHTML = headstr + newstr + footstr;
	window.print();
	document.body.innerHTML = oldstr;
	return false;
}

function adcrView(){	
	var appId = $('#appId').val();
	var requestData = {
		'applicationNumber' : appId
	}
	var returnData = __doAjaxRequest('ADCRDocumentViewController.html?getDocumentDetails', 'POST', requestData,false, 'html');
	openPopupWithResponse(returnData);
}
</script>



<apptags:breadcrumb></apptags:breadcrumb>
<div class="content">
	<div class="widget">
		<div class="widget-header">
			<c:if test="${command.slumOrNonSlum eq 'S' }">
				<h2>Scrutiny (Process 2)</h2>
			</c:if>
			<c:if test="${command.slumOrNonSlum eq 'N' }">
				<h2>Scrutiny (Process 5)</h2>
			</c:if>

			<apptags:helpDoc url="ProcessFour.html"></apptags:helpDoc>
		</div>
		<div class="widget-content padding">
			<div class="mand-label clearfix">
				<span><spring:message code="water.fieldwith" /> <i class="text-red-1">*</i> <spring:message code="water.ismandtry" /> </span>
			</div>
			<div class="form-horizontal form text-center"><h4>Connection Type : ${command.csmrInfo.ccnCategoryDesc}</h4></div>
			<c:if test="${command.processLevel eq '5' && command.slumOrNonSlum eq 'N'}">
				<a href="#" onclick="viewPro5Data('processOneView')"><input type="button" class="btn btn btn-info" value="<spring:message code="" text="Process 1&2"/>" /></a>
				<a href="#" onclick="viewPro5Data('processThreeView')"><input type="button" class="btn btn btn-info" value="<spring:message code="" text="Process Three"/>" /></a>
				<a href="#" onclick="viewPro5Data('processFourView')"><input type="button" class="btn btn btn-info" value="<spring:message code="" text="Process Four"/>" /></a>
				<a href="#" onclick="viewPro5Data('processFiveView')"><input type="button" class="btn btn btn-info" value="<spring:message code="" text="Process Five"/>" /></a>
			</c:if>
			<c:if test="${command.processLevel eq '5' && command.slumOrNonSlum eq 'S'}">
				<a href="#" onclick="viewPro5Data('processFourViewSlum')"><input type="button" class="btn btn btn-info" value="<spring:message code="" text="Process One"/>" /></a>
				<a href="#" onclick="viewPro5Data('processFiveView')"><input type="button" class="btn btn btn-info" value="<spring:message code="" text="Process Two"/>" /></a>
			</c:if>
			<c:if test="${command.serviceShrtName eq 'ADCR' }">
				<button type="button" class="btn btn btn-primary" onclick="adcrView()" id="submitdiv">
					<spring:message code="water.adcr.data" text="AutoDCR Request Data" />
				</button>
			</c:if>
			<input type="hidden" id="appId" value="${command.csmrInfo.apmApplicationId}" />
			<jsp:include page="/jsp/water/ProcessFiveListView.jsp" />

		</div>
	</div>
</div>
