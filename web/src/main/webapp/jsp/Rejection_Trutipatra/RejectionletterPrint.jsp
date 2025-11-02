<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>

<%
	response.setContentType("text/html; charset=utf-8");
%>

<script src="js/siteinspection/siteinspection.js"></script>
<script src="js/cfc/scrutiny.js"></script>

   
 <!--       <ol class="breadcrumb">
      <li><a href="../index.html"><i class="fa fa-home"></i></a></li>
      <li>Rejection Letter</li>
    </ol> -->
    
  <!--   <div class="content">  -->
       <div class="widget" id="receipt">
        <div class="widget-content padding">
        

   
<div id="SiteInspectionletter">
	<div class="row clearfix">
		<div class="col-xs-3 text-left">
			<img src="css/images/logo2.png">
		</div>
		<div class="col-xs-6 text-center">
			<h4 class="margin-bottom-0"> ${userSession.ULBName.lookUpDesc}</h4>
			 <c:if test="${Turtipatra == 'Turtipatra'}">
			<p class="margin-horizontal-10"><spring:message code="trutirejection.turtiremark"/></p>
			</c:if>
			 <c:if test="${Rejction == 'Rejction'}">
			 <p class="margin-horizontal-10"><spring:message code="trutirejection.rejctionremark"/></p>
			 </c:if>
		</div>
		
		<div class="col-xs-3 text-right">
			<img src="css/images/logo2.png">
		</div>

	</div>

	<div class="row margin-top-10 clearfix">
	   <c:if test="${Turtipatra == 'Turtipatra'}">
		<div class="col-xs-6 text-left margin-top-10">
		
			<p><spring:message code="siteinspection.LetterNo"/> :${TurtipatranNO}</p>
		</div>
		</c:if>
		 <c:if test="${Rejction == 'Rejction'}">
		 <div class="col-xs-6 text-left margin-top-10">
		
			<p><spring:message code="siteinspection.LetterNo"/> :${RejctionNO}</p>
		</div>
		 </c:if>
		
		<div class="col-xs-6 text-right margin-top-10">
			<p>${rejdate}</p>
		</div>
	</div>
	<p class="margin-top-10"><spring:message code="siteinspection.to"/></p>
	<div class="row">
		<div class="col-xs-9 col-xs-push-1">
			<p>${Name}</p>
			<p class="margin-top-10">
				<spring:message code="siteinspection.subject" />:
				<c:if test="${Turtipatra == 'Turtipatra'}">
			  Turtipatra  for   ${ServiceName}
			</c:if>
			 <c:if test="${Rejction == 'Rejction'}">
			   Rejection Letter for ${ServiceName}
			 </c:if>
			</p>
			<p class="margin-top-10">
				<spring:message code="siteinspection.Reference" />:
				<spring:message code="siteinspection.ApplicationNo" /> ${rejapplicationid}
				<spring:message code="siteinspection.DateApplication" />${ApmApplicationDate}
			</p>
			
		</div>
	</div>
   <c:if test="${Turtipatra == 'Turtipatra'}">
	<p class="margin-top-10">
		<spring:message code="trutirejection.turtiletterbody1"/>: ${rejapplicationid}
		 <spring:message code="trutirejection.applicationdate"/> :${ApmApplicationDate} 
		 <spring:message code="trutirejection.for"/> :${ServiceName}
		 <spring:message code="trutirejection.turtiletterbody2"/>
	</p>

	
		<div class="form-group clearfix">
			<p class="margin-bottom-10 margin-top-10"><b><spring:message code="trutirejection.turtiremark"/></b></p>
     <table class="table">
             	    
            	<c:forEach items="${RemarkList}" var="singleDoc" varStatus="count">
            	<tr>
            	<td width="50">${count.index+1}</td>
            	<td>${singleDoc.artRemarks}</td>
            	</tr>
            	</c:forEach>
           
           </table>
		</div>
 
   <p class="margin-top-10">
		  <spring:message code="trutirejection.turtiletterbody3"/>
	</p>
	</c:if>
	
	 <c:if test="${Rejction == 'Rejction'}">
	<p class="margin-top-10">
		<spring:message code="trutirejection.turtiletterbody1"/>: ${rejapplicationid}
		 <spring:message code="trutirejection.applicationdate"/> :${ApmApplicationDate} 
		 <spring:message code="trutirejection.rejctionletterbody1"/> :${ServiceName}
		 <spring:message code="trutirejection.rejctionletterbody2"/>
	</p>

	
		<div class="form-group clearfix">
			<p class="margin-bottom-10 margin-top-10"><spring:message code="trutirejection.rejctionremark"/></p>
     		<table class="table">
             	    
            	<c:forEach items="${RemarkList}" var="singleDoc" varStatus="count">
            	<tr>
            	<td width="50">${count.index+1}</td>
            	<td>${singleDoc.artRemarks}</td>
            	</tr>
            	</c:forEach>
           
           </table>
		</div>
 
   <p class="margin-top-10">
		  <spring:message code="trutirejection.rejctionletterbody3"/>
	</p>
	</c:if> 
	<div class="row margin-top-40">
		<div class="col-xs-3 col-xs-push-9 text-center">
			<p><spring:message code="siteinspection.authorizedsign"/></p>
			<img src="../../images/sign.png">
		</div>
	</div>




</div>

<div class="text-center">
	<button onclick="printContent1('SiteInspectionletter')" class="btn btn-success"> <i class="icon-print-2"></i> <spring:message code="siteinspection.print"/></button>
	 <input type="button"
						onclick="loadScrutinyLabel('ScrutinyLabelView.html?setViewDataFromModule','${rejapplicationid}','${lableID}','${ServiceId}')"
						class="btn btn-default" value="Back">
</div>

</div>
</div>
<!-- </div> -->
