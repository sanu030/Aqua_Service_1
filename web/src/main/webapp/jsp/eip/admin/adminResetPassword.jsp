<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%> 

<%
	response.setContentType("text/html; charset=utf-8");
%>


<script>
$(function(e)
{
	$("#newPassword").focus();
});
</script>



<%-- <div class="dialog-header">
	<h2><spring:message code="eip.citizen.set.FormHeader"/></h2>	
</div>
<div class="popup-form-div">
<div class="error-div"></div> --%>
<div class="widget login">
<div class="widget-header"><h2><strong><spring:message code="eip.citizen.set.FormHeader"/></strong></h2></div>
	<div class="widget-content padding">
<div class="error-div alert alert-danger"></div>
<form:form id="resetPasswordForm" name="resetPasswordForm" method="POST" action="AdminResetPassword.html" autocomplete="on">
<div class="form-group"><label for="newPassword"><spring:message text="Enter New Password" />:</label>
<form:password path="newPassword" onkeypress="return admintryStepIII(event)" maxlength="15" cssClass="form-control mandClassColor" autocomplete="off"/></div>
<div class="form-group"><label for="reEnteredPassword"><spring:message text="Re-Enter Password"/>:</label>
<input type="password" onkeypress="return admintryStepIII(event)" name="reEnteredPassword" id="reEnteredPassword" class="form-control mandClassColor" maxlength="15" autocomplete="off"/>
</div>
<form:hidden path="mobileNumber"/>
<form:hidden path="loginName"/>
<div class="row">		
<div class="col-sm-6">
<input type="button"  class="btn btn-success btn-block" onclick="getAdminResetPassStepIV();"	value="<spring:message text="Submit" code="eip.commons.submitBT"/>"  /></div>
<div class="col-sm-6">
<input type="reset" class="btn btn-danger btn-block" onclick="{$('.error-div').html('');}" > 	</div>
</div>
</form:form>
</div>
</div>