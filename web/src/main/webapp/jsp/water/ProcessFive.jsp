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
$(document).ready(function() {
	$(".amountClass").each(function() {
		var fieldValue = parseFloat($(this).val());
		if(isNaN(fieldValue)){
			$(this).val(0);
		}else{
			$(this).val(fieldValue);
		}				
	});
});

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
function saveOrUpdateTemp(){
	var errorList = [];
	if($('.charge:checked').val()!="CHRG"){
		errorList.push("Please Select Amount section");
	}
	if(errorList.length>0){
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	}else{
	$("#errorDiv").hide();
	var requestData =__serializeForm("#ProcessFive");
  	var URL = 'ProcessFive.html?savePformTemp';
  	var	 ajaxResponse =__doAjaxRequest(URL,'POST',requestData, false);
  	$("#processviewDivList").html(ajaxResponse);
	}
}
function back(){	
	var requestData ={};
  	var URL = 'ProcessFive.html?back';
  	var	 ajaxResponse =__doAjaxRequest(URL,'POST',requestData, false);
	$("#processviewDivList").html(ajaxResponse);
}


</script>

<div class="padding-top-20"  id="backPage">
			<form:form action="ProcessFive.html"
				class="form-horizontal form" name="ProcessFive" id="ProcessFive">
				<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv" style="display: none;"></div>
				<jsp:include page="/jsp/tiles/validationerror.jsp" />
			<div id="Pro5Div"></div>	
			<div id="pro5DivPrint">
			<c:choose>
			<c:when test="${command.slumOrNonSlum eq 'N'}">
			<c:if test="${command.applicationType eq 'H'}">
			<jsp:include page="/jsp/water/HumanitarianP-Form.jsp"></jsp:include>
			</c:if>
			<c:if test="${command.applicationType eq 'L'}">
			<jsp:include page="/jsp/water/LabourP-Form.jsp"></jsp:include>
			</c:if>
			<c:if test="${command.applicationType eq 'P'}">
			<jsp:include page="/jsp/water/PermanentP-Form.jsp"></jsp:include>
			</c:if>
			<c:if test="${command.applicationType eq 'C'}">
			<jsp:include page="/jsp/water/ConstructionP-Form.jsp"></jsp:include>
			</c:if>
			</c:when>
			<c:otherwise>
			<jsp:include page="/jsp/water/SlumP-Form.jsp"></jsp:include>
			</c:otherwise>
			</c:choose>
</div>

		<div class="text-center">
			
				<form:button type="button" class="btn btn-blue-2" onclick="saveOrUpdateTemp()" id="submitdiv">
					<spring:message code="water.btn.submit" />
				</form:button>
			
			<input type="button" class="btn btn-danger" onclick="back()" value="<spring:message code="water.btn.cancel"/>" />
			<button onclick="window.print();" class="btn btn-primary hidden-print">
				<i class="fa fa-print"></i>
				<spring:message code="" text="Print" />
			</button>
		</div>
		
		<c:if test="${command.processPrint }">
					<div class="text-center">
						<button onclick="printDiv('pro5DivPrint');" class="btn btn-primary hidden-print">
							<i class="fa fa-print"></i>
							<spring:message code="" text="Print" />
						</button>
					</div>
				</c:if>

	</form:form>
			</div>
