
<%
	response.setContentType("text/html; charset=utf-8");
%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<%
  String getURL=request.getServletPath().toString();
System.out.println(getURL);
%>
<script async src="//bmcapmdgsvr1-2.mcgm.gov.in/nv/netvision/nv_bootstrap.js" type="text/javascript"> </script>
<script type="text/javascript" src="js/eip/admin/adminLoginForm.js"></script>
<script type="text/javascript" src="js/eip/admin/adminForgotPasswordProcess.js"></script>
<script type="text/javascript" src="js/eip/admin/adminResetPasswordProcess.js"></script>
<script type="text/javascript" src="js/eip/admin/adminRegistrationForm.js"></script>
<script type="text/javascript" src="js/eip/admin/landingPage.js" ></script>

 <script>
 function changeLanguage(url)
 {
 	var array = document.URL.split('/');
 	array = array[array.length-1];
 	if(array == '' || array == '#'){
 		array='Home.html';
 	}
 	url = url+'&url='+array;
 	//alert(url);
 	window.location.href=url;
 }
 
 </script>  
 
 <script>
function myFunction() {
  var x = document.getElementById("adminEmployee.emppassword");
  if (x.type === "password") {
    x.type = "text";
  } else {
    x.type = "password";
  }
}
</script>  

<script type="text/javascript">
	function dispose() {
		$('.dialog').html('');
		$('.dialog').hide();
		disposeModalBox();
	}

	$(document).ready(function() {
		setTimeout(function() {
			$('#emploginname').focus()
		}, 500);
	});
	
	function hideErrorDiv(){
		$('.error-div').hide();
	}
</script>
<style type="text/css" media="screen">
	html, body{font-size: 100% !important;}
</style>
<body class="login-page">
	<div class="container">
		<div class="full-content-center">
		<input type="hidden" id="languageId" value="${userSession.languageId}"></input>
			<div class="login-wrap animated flipInX">
			<div class="language-change">
			
    	 <c:if test="${userSession.languageId eq 1}">
             <a onClick="changeLanguage('?locale&lang=reg');"><spring:message code="header.reg" text="header.reg"/></a>
          </c:if>
          <c:if test="${userSession.languageId eq 2}">
             <a onClick="changeLanguage('?locale&lang=en');"><spring:message code="header.eng" text="header.eng"/></a>
           </c:if> 	
    </div>
				<div class="login-block">
					<img src="${userSession.orgLogoPath}" alt="Organisation Logo" class="not-logged-avatar">
					<h2>
					<c:if test="${userSession.languageId eq 1}"><spring:message code="" text="${userSession.organisation.ONlsOrgname}"/></c:if>
					<c:if test="${userSession.languageId eq 2}"><spring:message code="" text="${userSession.organisation.ONlsOrgnameMar}"/></c:if>
					
					</h2>
					
					<div class="error-div alert alert-danger"></div>
					<input type="hidden" id ="unqKyId" value ="${userSession.uniqueKeyId}">
					<form:form id="adminLoginForm" name="adminLoginForm" method="POST"
						action="AdminLogin.html" autocomplete="off" >
						<div class="form-group login-input">
							<i class="fa fa-user overlay"></i> <input type="text"
								class="form-control text-input" id="emploginname" autocomplete="off" readonly  
								name="adminEmployee.emploginname"
								onkeypress="return tryLogin(event);" maxlength="50" onfocus="hideErrorDiv();this.removeAttribute('readonly');"
								placeholder="<spring:message code="eip.admin.login.loginName"/>"/> <!-- onchange="getLocationByUser()" -->
						</div>
						<div class="form-group login-input">
							<i class="fa fa-key overlay"></i> <input type="password"
								class="form-control text-input" id="adminEmployee.emppassword" autocomplete="off" readonly
								name="adminEmployee.emppassword"
								onkeypress="return tryLogin(event)" maxlength="50" onfocus="hideErrorDiv();this.removeAttribute('readonly');"
								placeholder="<spring:message code="eip.admin.login.password"/>" /><br>&nbsp;&nbsp;&nbsp;&nbsp;
						        <input type="checkbox" onclick="myFunction()">Show Password

						</div>
						<div class="form-group login-input" hidden="">
						<select id="selectedDistrict" name="adminEmployee.organisation.orgid" 
								data-content="" class="form-control chosen-select-no-results" 
								onchange="getLocation();getLocationByUser();">
							 	
								<c:forEach items="${command.organisationsList}" var="org">
								 	<c:if test="${userSession.languageId eq 1}">
								          	<option value="${org.orgid}">${org.ONlsOrgname}</option>    
								   </c:if>
								   
								   <c:if test="${userSession.languageId eq 2}">
								   	<option value="${org.orgid}">${org.ONlsOrgnameMar}</option>
								   </c:if>
								</c:forEach>
							</select>
						</div>
						
						
						<%-- <div class="form-group login-input">
						<select id="selectedLocation" name="loggedLocId" onchange="hideErrorDiv()"
								data-content="" class="form-control chosen-select-no-results">
 
								<option value="-1">
									<spring:message code="eip.admin.login.select.location"/> 
								</option>
						</select>
						
						</div> --%>
					
						<input class="btn btn-success btn-block" type="button"
							onclick="doAdminLogin(this);"
							value="<spring:message code="eip.commons.submitBT"/>" />

						<ul class="clearfix">
						<%-- 	<li class="pull-left"><a href="javascript:void(0);"
								onclick="getAdminForgotPassStep1()"><spring:message
										code="eip.admin.login.forgotPassword" /></a></li> --%>
							<li class="pull-right"><a href="javascript:void(0);"
								onclick="getAdminResetPassStepI();"><spring:message
										code="eip.admin.login.ResetPassword" /></a></li>
						</ul>

					</form:form>

				</div>
			</div>

		</div>
	</div>
	<!-- End of page -->
</body>
</html>

