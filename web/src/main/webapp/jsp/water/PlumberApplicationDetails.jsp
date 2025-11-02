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
<script src="assets/libs/bootstrap-inputmask/inputmask.js"></script>
<script>
function resetOtherFields(){
		if ( $("#povertyLineId").val() == 'Y') {
	$("#bpldiv").show();
	 $("#bplNo").data('rule-required',true);
	}
	else
	{
	$("#bpldiv").hide();
	 $("#bplNo").data('rule-required',false);
	}  
}

</script>

<div class="accordion-toggle">
 <h4 class="margin-top-0 margin-bottom-10 panel-title">
	<a data-toggle="collapse" href="#Applicant"><spring:message code="applicantinfo.label.header"/></a>
 </h4>
<div class="panel-collapse collapse in" id="Applicant">
	<div class="form-group">
		<label class="col-sm-2 control-label required-control" for="applicantTitle"><spring:message code="applicantinfo.label.title"/></label>
		<c:set var="baseLookupCode" value="TTL" />
		<apptags:lookupField items="${command.getLevelData(baseLookupCode)}"
			path="plumDto.applicantTitle" cssClass="form-control"
			hasChildLookup="false" hasId="true" showAll="false"
			selectOptionLabelCode="applicantinfo.label.select"  isMandatory="true" />
		<label class="col-sm-2 control-label required-control" for="firstName"><spring:message code="applicantinfo.label.firstname"/></label>
		<div class="col-sm-4">
			<form:input name="" type="text" value="" class="form-control hasCharacter preventSpace"
				path="plumDto.plumberFName" id="firstName"     data-rule-required="true"></form:input>
		</div>
	</div>
	<div class="form-group">
		<label class="col-sm-2 control-label" for="middleName"><spring:message code="applicantinfo.label.middlename"/></label>
		<div class="col-sm-4">
			<form:input name="" type="text" class="form-control hasCharacter preventSpace"
				path="plumDto.plumberMName" id="middleName"></form:input>
		</div>
		<label class="col-sm-2 control-label required-control" for="lastName"><spring:message code="applicantinfo.label.lastname"/></label>
		<div class="col-sm-4">
			<form:input name="" type="text" class="form-control hasCharacter preventSpace"
				path="plumDto.plumberLName" id="lastName" data-rule-required="true"></form:input>
		</div>
	</div>
	<div class="form-group">
		<label class="col-sm-2 control-label required-control"><spring:message code="applicantinfo.label.gender"/></label>
			<c:set var="baseLookupCode" value="GEN" />
		<apptags:lookupField items="${command.getLevelData(baseLookupCode)}"
			path="plumDto.plumSex" cssClass="form-control"
			hasChildLookup="false" hasId="true" showAll="false"
			selectOptionLabelCode="applicantinfo.label.select" isMandatory="true" />
		<label class="col-sm-2 control-label required-control"><spring:message code="applicantinfo.label.mobile"/></label>
		<div class="col-sm-4">
			<form:input name="" type="text" class="form-control hasMobileNo"
				maxlength="10" path="plumDto.plumContactNo" id="mobileNo" data-rule-required="true"></form:input>
		</div>
	</div>
	<div class="form-group">
		<label class="col-sm-2 control-label required-control"><spring:message code="applicantinfo.label.email"/></label>
		<div class="col-sm-4">
			<form:input name="" type="text" class="form-control preventSpace"
				path="plumDto.emailId" id="emailId" data-rule-email="true"></form:input>
		</div>
		<label class="col-sm-2 control-label"><spring:message code="applicantinfo.label.flatbuildingno"/></label>
		<div class="col-sm-4">
			<form:input name="" type="text" class="form-control preventSpace"
				path="plumDto.flatBuildingNo" id="flatNo"></form:input>
		</div>
	</div>
	<div class="form-group">
		<label class="col-sm-2 control-label"><spring:message code="applicantinfo.label.buildingname"/></label>
		<div class="col-sm-4">
			<form:input name="" type="text" class="form-control preventSpace"
				path="plumDto.buildingName" id="buildingName"></form:input>
		</div>
		<label class="col-sm-2 control-label"><spring:message code="applicantinfo.label.roadname"/></label>
		<div class="col-sm-4">
			<form:input name="" type="text" class="form-control preventSpace"
				path="plumDto.roadName" id="roadName"></form:input>
		</div>
	</div>
	<div class="form-group">
		<label class="col-sm-2 control-label "><spring:message code="applicantinfo.label.blockname"/></label>
		<div class="col-sm-4">
			<form:input name="" type="text" class="form-control preventSpace"
				path="plumDto.blockName" id="blockName"></form:input>
		</div>
		<label class="col-sm-2 control-label required-control"><spring:message code="applicantinfo.label.areaname"/></label>
		<div class="col-sm-4">
			<form:input name="" type="text" class="form-control preventSpace"
				path="plumDto.areaName" id="areaName" data-rule-required="true"></form:input>
		</div>
	</div>
	<div class="form-group">
		<label class="col-sm-2 control-label required-control"><spring:message code="applicantinfo.label.villtowncity"/></label>
		<div class="col-sm-4">
			<form:input name="" type="text" class="form-control preventSpace"
				path="plumDto.villageTownSub" id="villTownCity" data-rule-required="true"></form:input>
		</div>
		<label class="col-sm-2 control-label required-control"><spring:message code="applicantinfo.label.pincode"/></label>
		<div class="col-sm-4">
			<form:input name="" type="text" class="form-control hasNumber preventSpace"
				path="plumDto.pinCode" id="pinCode" maxlength="6" data-rule-required="true"></form:input>
		</div>
	</div>
	<div class="form-group">
		<label class="col-sm-2 control-label"><spring:message code="applicantinfo.label.aadhaar"/></label>
		<div class="col-sm-4">
			<%-- <form:input name="" type="text" class="form-control hasNumber preventSpace"
				path="plumDto.aadharNo" id="aadharNo" maxlength="12" data-mask="9999 9999 9999"/> --%>
				<form:input name="" type="text" class="form-control hasNumber preventSpace"
				path="plumDto.aadharNo" id="aadharNo" maxlength="12"/>
		</div>
	 	<label class="col-sm-2 control-label required-control"><spring:message code="applicantinfo.label.panNumber" text="Pan Number"/></label>
		<div class="col-sm-4">
			<form:input name="" type="text" class="form-control"
				path="plumDto.panNum" id="panNum" data-rule-required="true" maxlength="10"/>
		</div>  
		<%-- <label class="col-sm-2 control-label required-control"><spring:message code="applicantinfo.label.isabovepovertyline"/></label>
		<div class="col-sm-4">
			<form:select cssClass="form-control" id="povertyLineId" path="plumDto.isBPL" data-rule-required="true">
				<form:option value="" ><spring:message code="applicantinfo.label.select"/></form:option>
				<form:option value="Y"><spring:message code="applicantinfo.label.yes"/></form:option>
				<form:option value="N"><spring:message code="applicantinfo.label.no"/></form:option>
			</form:select>
		</div> --%>
	</div>
	<%-- <div class="form-group">
		<apptags:lookupFieldSet baseLookupCode="WWZ" hasId="true"
			showOnlyLabel="false" pathPrefix="plumDto.dwzid"
			isMandatory="true" hasLookupAlphaNumericSort="true"
			hasSubLookupAlphaNumericSort="true"
			cssClass="form-control  required-control"/>
	</div> --%>

	<%-- <div class="form-group" id="bpldiv">
		<label class="col-sm-2 control-label required-control"><spring:message code="applicantinfo.label.bplno"/></label>
		<div class="col-sm-4">

			<form:input name="" type="text" class="form-control required-control"
				path="plumDto.bplNo" id="bplNo" maxlength="16" />

		</div>
	</div> --%>

</div>
</div>

