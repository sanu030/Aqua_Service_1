<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%> 
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>


<div class="clearfix" id="home_content">
	<div class="col-xs-12">

		<div class="row">
			<div class="form-div" style="border:1px solid #ff6600;padding: 20px;width: 60%;margin: 0 auto;" align="center">
			<p>We are redirecting to POS in few secs. <br>
								Please do not click "Refresh" or back/forward button on your browser.</p>
			<form:form 	action="${command.pgUrl}" id="payPOSForm" name="payPOSForm" method="get">
				<input type="hidden" name="value" value="${command.requestParam}" /> 
			
			</form:form>
			</div>
		</div>
	</div>
</div>
<script type="text/javascript">
document.payPOSForm.submit();
<!--

//-->
</script>
