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
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/mainet/file-upload.js"></script>
<script type="text/javascript" src="js/masters/schemeMaster/schemeMaster.js"></script>
 <div class="widget">
	<div class="widget-header">
		<h2>
			<b>Scheme Master</b>
		</h2>
		<div class="additional-btn">
			<apptags:helpDoc url="objectionAddDetails.html"></apptags:helpDoc>
		</div>
	</div>

	<div class="widget-content padding">
		<form:form method="POST" action="SchemeMasterCommon.html"
			class="form-horizontal" id="schemeMaster"
			name="schemeMaster">
			<div class="compalint-error-div">
				<jsp:include page="/jsp/tiles/validationerror.jsp" />
				<div
					class="warning-div error-div alert alert-danger alert-dismissible"
					id="errorDiv"></div>
			</div>			
							<div class="form-group">
							<apptags:input labelCode="Scheme Code"
									cssClass="hasCharacter"
									path="schemeMasterDto.schemeCode" isMandatory="true" isReadonly="${command.mode eq 'V'?true:false}"></apptags:input>
							<apptags:textArea isMandatory="true" labelCode="Scheme Description" path="schemeMasterDto.description" 
								maxlegnth="500" cssClass="preventSpace" isReadonly="${command.mode eq 'V'?true:false}" ></apptags:textArea>
							</div>
							<c:choose>
							<c:when test="${command.mode ne 'V'}">
							<div class="form-group"> 					
								<apptags:date fieldclass="fromdate mandColorClass" isMandatory="true" labelCode="From Date" datePath="schemeMasterDto.fromDate" readonly="true" ></apptags:date>
							    <apptags:date fieldclass="greaterThanFromdate mandColorClass" isMandatory="true" labelCode="To Date" datePath="schemeMasterDto.toDate"   readonly="true"></apptags:date>
							</div>
							</c:when>
							<c:otherwise>						
							<div class="form-group"> 					
								<apptags:date fieldclass="fromdate mandColorClass" isMandatory="true" labelCode="From Date" datePath="schemeMasterDto.fromDate" isDisabled="true" ></apptags:date>
							    <apptags:date fieldclass="greaterThanFromdate mandColorClass" isMandatory="true" labelCode="To Date" datePath="schemeMasterDto.toDate"   isDisabled="true"></apptags:date>
							</div>	
							</c:otherwise>			
							</c:choose>										
				
				<div class="padding-top-10 text-center">
				<c:if test="${command.mode ne 'V'}">
					<button type="button" class="btn btn-success btn-submit" id="save"
						onclick="saveSchemeMaster(this);">
						<spring:message code="rti.submit" />
					</button>
					</c:if>
					
					<button class="btn btn-danger" type="button"  onclick="backToMainPage()" id="back">
										<spring:message code="property.Back"/></button>					
				</div>
		</form:form>
	</div>
</div>