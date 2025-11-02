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
		<div class="col-sm-4">
		<form:input name="" type="text" class="form-control"
				path="plumDto.plumCpdTitle" id="title" readonly="true" data-rule-required="true"></form:input>
				</div>
		<label class="col-sm-2 control-label required-control" for="firstName"><spring:message code="applicantinfo.label.firstname"/></label>
		<div class="col-sm-4">
			<form:input name="" type="text" class="form-control"
				path="plumDto.plumberFName" id="firstName" readonly="true" data-rule-required="true"></form:input>
		</div>
	</div>
	<div class="form-group">
		<label class="col-sm-2 control-label" for="middleName"><spring:message code="applicantinfo.label.middlename"/></label>
		<div class="col-sm-4">
			<form:input name="" type="text" class="form-control"
				path="plumDto.plumberMName" id="middleName" readonly="true"></form:input>
		</div>
		<label class="col-sm-2 control-label required-control" for="lastName"><spring:message code="applicantinfo.label.lastname"/></label>
		<div class="col-sm-4">
			<form:input name="" type="text" class="form-control"
				path="plumDto.plumberLName" id="lastName" data-rule-required="true" readonly="true"></form:input>
		</div>
	</div>
	<div class="form-group">
		<label class="col-sm-2 control-label required-control"><spring:message code="applicantinfo.label.gender"/></label>
		<div class="col-sm-4">
			 <form:input name="" type="text" class="form-control hasMobileNo"
				maxlength="10" path="plumDto.PlumGender" id="sex" data-rule-required="true" readonly="true"></form:input>
			</div>	
		<label class="col-sm-2 control-label required-control"><spring:message code="applicantinfo.label.mobile"/></label>
		<div class="col-sm-4">
			<form:input name="" type="text" class="form-control hasMobileNo"
				maxlength="10" path="plumDto.plumContactNo" id="mobileNo" data-rule-required="true" readonly="true"></form:input>
		</div>
	</div>
	<div class="form-group">
		<label class="col-sm-2 control-label"><spring:message code="applicantinfo.label.email"/></label>
		<div class="col-sm-4">
			<form:input name="" type="text" class="form-control"
				path="plumDto.emailId" id="emailId" readonly="true"></form:input>
		</div>
		
		<label class="col-sm-2 control-label"><spring:message code="applicantinfo.label.aadhaar"/></label>
		<div class="col-sm-4">
			<form:input name="" type="text" class="form-control hasNumber"
				path="plumDto.aadharNo" id="aadharNo" maxlength="12" data-mask="9999 9999 9999" readonly="true"/>
		</div>
	</div>
	<div class="form-group">
	<label class="col-sm-2 control-label"><spring:message code="RTIApplicantAddress.address1"/></label>
		<div class="col-sm-4">
			<form:textarea name="" type="text" class="form-control mandColorClass"
				path="plumDto.areaName" id="areaName" data-rule-required="true" data-rule-maxlength="400" readonly="true" rows="10" cols="70" />
		</div>
		
		<label class="col-sm-2 control-label">Pan Number</label>
		<div class="col-sm-4">
			<form:input name="" type="text" class="form-control"
				path="plumDto.panNum" id="panNum" readonly="true" data-rule-required="true" maxlength="10"/>
		</div> 
	</div>
	 <div class="form-group">
		<label class="col-sm-2 control-label">Plumber Name</label>
			 <div class="col-sm-4">
			    <form:input path="plumDto.PlumberFullName" id="plumName" type="text" class="form-control" readonly="true"/>  
			 </div>
	    <label class="col-sm-2 control-label">Paid Amount</label>
			<div class="col-sm-4">
			   <form:input path="plumDto.amount" id="amount" type="text" class="form-control" readonly="true"/>
			</div>
	</div>
	<div class="form-group">
	<label class="col-sm-2 control-label">Receipt Number</label>
		<div class="col-sm-4">
			<form:input name="" type="text" class="form-control"
				path="plumDto.receiptNo" id="receiptNo" readonly="true" data-rule-required="true" maxlength="30"/>
		</div> 
	</div>
	<%-- <div class="form-group">
		<label class="col-sm-2 control-label"><spring:message code="applicantinfo.label.buildingname"/></label>
		<div class="col-sm-4">
			<form:input name="" type="text" class="form-control"
				path="plumDto.buildingName" id="buildingName" readonly="true"></form:input>
		</div>
		<label class="col-sm-2 control-label"><spring:message code="applicantinfo.label.roadname"/></label>
		<div class="col-sm-4">
			<form:input name="" type="text" class="form-control"
				path="plumDto.roadName" id="roadName" readonly="true"></form:input>
		</div>
	</div>
	<div class="form-group">
		<label class="col-sm-2 control-label "><spring:message code="applicantinfo.label.blockname"/></label>
		<div class="col-sm-4">
			<form:input name="" type="text" class="form-control"
				path="plumDto.blockName" id="blockName" readonly="true"></form:input>
		</div>
		<label class="col-sm-2 control-label required-control"><spring:message code="applicantinfo.label.areaname"/></label>
		<div class="col-sm-4">
			<form:input name="" type="text" class="form-control"
				path="plumDto.areaName" id="areaName" data-rule-required="true" readonly="true"></form:input>
		</div>
	</div>
	<div class="form-group">
		<label class="col-sm-2 control-label required-control"><spring:message code="applicantinfo.label.villtowncity"/></label>
		<div class="col-sm-4">
			<form:input name="" type="text" class="form-control"
				path="plumDto.villageTownSub" id="villTownCity" data-rule-required="true" readonly="true"></form:input>
		</div>
		<label class="col-sm-2 control-label required-control"><spring:message code="applicantinfo.label.pincode"/></label>
		<div class="col-sm-4">
			<form:input name="" type="text" class="form-control hasNumber"
				path="plumDto.pinCode" id="pinCode" maxlength="6" data-rule-required="true" readonly="true"></form:input>
		</div>
	</div>
	<div class="form-group">
		<label class="col-sm-2 control-label"><spring:message code="applicantinfo.label.aadhaar"/></label>
		<div class="col-sm-4">
			<form:input name="" type="text" class="form-control hasNumber"
				path="plumDto.aadharNo" id="aadharNo" maxlength="12" data-mask="9999 9999 9999" readonly="true"/>
		</div>

</div> --%>
</div>
</div>