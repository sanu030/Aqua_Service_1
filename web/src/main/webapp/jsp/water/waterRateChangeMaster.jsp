<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>

<%
	response.setContentType("text/html; charset=utf-8");
%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>

<script>
function printContent(el){
	var restorepage = document.body.innerHTML;
	var printcontent = document.getElementById(el).innerHTML;
	document.body.innerHTML = printcontent;
	window.print();
	document.body.innerHTML = restorepage;
}
</script>
<apptags:breadcrumb></apptags:breadcrumb>

<div class="content"> 
      <!-- Start info box -->
      <div class="widget">
        <div class="widget-header">
          <h2>
          	<spring:message code="" text="Rate Change Master" />
          </h2>
          <apptags:helpDoc url="WaterRateChangeMaster.html"></apptags:helpDoc>
         
        </div>
        <div class="widget-content padding">
        	<form:form action="WaterRateChangeMaster.html" method="post" class="form-horizontal">
        	
			         
		    </form:form>
        </div>
      </div>
</div>