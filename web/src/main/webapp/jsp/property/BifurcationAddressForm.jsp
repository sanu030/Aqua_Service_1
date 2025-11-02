<!-- Start JSP Necessary Tags -->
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
<!-- End JSP Necessary Tags -->



<div class="accordion-toggle">
	<h4 class="margin-top-0 margin-bottom-10 panel-title">
		<a data-toggle="collapse" href="#propertyAddress"><spring:message
				code="property.Propertyaddress" /></a>
	</h4>
	<div class="panel-collapse collapse in" id="propertyAddress">
		<div class="form-group">
			
			<apptags:textArea isMandatory="true" labelCode="property.propertyaddress" path="provisionalAssesmentMstDto.assAddress" maxlegnth="1000" cssClass="preventSpace" isReadonly="true"></apptags:textArea>
			<apptags:input cssClass="" labelCode="property.location" path="provisionalAssesmentMstDto.locationName" maxlegnth="254" isReadonly="true" ></apptags:input>
		<input type="hidden" value="${command.provisionalAssesmentMstDto.locId}" id="locId"/>
        <input type="hidden" value="${command.orgId}" id="orgId"/>
			<input type="hidden" value="${command.deptId}" id="deptId"/>
            </div> 
            <div id="wardZone">
		
			</div>
		
		
		<div class="form-group">
		<label class="col-sm-2 control-label required-control" for="proAssPincode"><spring:message code="property.pincode"/></label>
		<div class="col-sm-4">
			<form:input  type="text" class="form-control hasPincode"
				 path="provisionalAssesmentMstDto.assPincode" id="proAssPincode" maxlength="6" data-rule-required="true" data-rule-digits="true" data-rule-minlength="6" data-rule-maxlength="6" readOnly="true"></form:input>
		</div>
<%-- 			<apptags:input cssClass="hasemailclass hasNoSpace" labelCode="property.email" path="provisionalAssesmentMstDto.assEmail" maxlegnth="254" dataRuleEmail="true" isReadonly="true"></apptags:input> --%>
		<label for="road-type" class="col-sm-2 control-label required-control"><spring:message code="unitdetails.RoadType"/> </label>
		<div>    		
				<c:set var="baseLookupCode" value="RFT" />
				<apptags:lookupField  items="${command.getLevelData(baseLookupCode)}"
				 							path="provisionalAssesmentMstDto.propLvlRoadType" cssClass="form-control changeParameterClass " 
				 							hasChildLookup="false" hasId="true" showAll="false" 
											selectOptionLabelCode="Select Road Factor" isMandatory="true" />
	    </div>
		
		</div>
	
	</div>
</div>

<div class="accordion-toggle">
	<h4 class="margin-top-0 margin-bottom-10 panel-title">
		<a data-toggle="collapse" href="#correspondenceAddress"><spring:message
				code="property.correspondenceaddress" /></a>
	</h4>

	<div class="panel-collapse collapse in" id="correspondenceAddress">
			
		<div class="form-group">
			<apptags:textArea labelCode="property.correspondenceaddress" path="provisionalAssesmentMstDto.assCorrAddress" maxlegnth="1000" cssClass="preventSpace"></apptags:textArea>			
			
<%-- 			<label class="col-sm-2 control-label" for="proAssCorrPincode"><spring:message code="property.pincode"/></label> --%>
<!-- 			<div class="col-sm-4"> -->
<%-- 			<form:input  type="text" class="form-control hasPincode" --%>
<%-- 				 path="provisionalAssesmentMstDto.proAssCorrPincode" id="proAssCorrPincode" maxlength="6" data-rule-required="true" data-rule-digits="true" data-rule-minlength="6" data-rule-maxlength="6"></form:input> --%>
<!-- 			</div> -->
			<apptags:input labelCode="property.pincode" path="provisionalAssesmentMstDto.assCorrPincode" cssClass="hasPincode" maxlegnth="6"></apptags:input>	
		</div>
		<%-- <div class="form-group">
			<apptags:input labelCode="property.email" path="provisionalAssesmentMstDto.assCorrEmail" maxlegnth="254" dataRuleEmail="true" cssClass="hasNoSpace"></apptags:input>
		</div>	 --%>
	</div>	
</div>
