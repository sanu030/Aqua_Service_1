<!-- Start JSP Necessary Tags -->
<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%
	response.setContentType("text/html; charset=utf-8");
%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<script type="text/javascript" src="js/mainet/validation.js"></script>

<script type="text/javascript">
	function searchReceipt(obj) {
		var errorList = [];
		var applicationNo = $("#applicationNo").val();

		if (applicationNo == 0) {
			errorList
					.push(getLocalMessage("Please Enter Application Number/Reff NO"));
		}
		if (errorList.length > 0) {
			$("#errorDiv").show();
			displayErrorsOnPage(errorList);
		} else {
			var URL = 'ReceiptView.html?searchReceipt';
			var requestData = {
				'applicationNo' : applicationNo
			}
			var divName = '.content-page';
			//var ajaxResponse = doAjaxLoading(URL, requestData, 'html', divName);
			var ajaxResponse = __doAjaxRequest(URL, 'POST', requestData, false, 'json');
			if (ajaxResponse != "NotGenerated") {
				window.open("ReceiptView.html?downloadReceipt", "_blank");
		/* 		window.open("ReceiptView.html", "_self"); */
				 
			} else {
				errorList.push(getLocalMessage("Receipt Not Gereated"));
				if (errorList.length > 0) {
					$("#errorDiv").show();
					displayErrorsOnPage(errorList);
				}
				
			}
		}
	}
</script>
<apptags:breadcrumb></apptags:breadcrumb>
<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>
				<spring:message code="" text="View Receipt" />
			</h2>
		</div>
		<div class="widget-content padding">
			<div class="mand-label clearfix">
				<span><spring:message code="" text="" /> <i class="text-red-1"></i> <spring:message code="water.report.mandatory" text="" /></span>
			</div>
			<form:form action="ActiveUserList.html" cssClass="form-horizontal" id="viewReceipt">

				<jsp:include page="/jsp/tiles/validationerror.jsp" />

				<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv"></div>

				<div class="form-group">

					<label class="col-sm-2 control-label"><spring:message text="Application No" code="chn.applicationNo" /></label>
					<div class="col-sm-4">
						<form:input path="applicationNo" cssClass="form-control" maxlength="25" id="applicationNo" />
					</div>
				</div>
				<div class="padding-top-10 text-center hideShowButton">
					<button type="button" id="search" class="btn btn-success" onclick="searchReceipt(this)">
						<i class="fa fa-search"></i>
						<spring:message code="" text="Download Receipt" />
					</button>
					<button type="Reset" class="btn btn-warning" id="resetform">
						<spring:message code="water.btn.reset" />
					</button>
				</div>
			</form:form>
		</div>
	</div>
</div>
