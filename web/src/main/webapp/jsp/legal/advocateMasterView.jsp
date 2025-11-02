<!-- Start JSP Necessary Tags -->
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<link href="assets/libs/jquery-datatables/css/dataTables.bootstrap.css"
	rel="stylesheet" type="text/css" />
<script src="assets/libs/jquery-datatables/js/jquery.dataTables.min.js"></script>
<script src="assets/libs/jquery-datatables/js/dataTables.bootstrap.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript"
	src="js/legal/advocateMaster.js"></script>
<script type="text/javascript" src="js/mainet/file-upload.js"></script>
<%
	response.setContentType("text/html; charset=utf-8");
%>

<apptags:breadcrumb></apptags:breadcrumb>

<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>
				<spring:message code="lgl.advocateMaster.view.heading"
					text="Advocate Master View" />
			</h2>
			<apptags:helpDoc url="AdvocateMaster.html" />
		</div>

		<div class="widget-content padding">
			<div class="mand-label clearfix">

				<span><spring:message code="legal.mand" text="Field with"></spring:message><i
					class="text-red-1">*</i> <spring:message code="legal.mand.field"
						text="is mandatory"></spring:message></span>
			</div>
			<form:form action="AdvocateMaster.html" name="AdvocateMaster"
				id="AdvocateMasterForm" class="form-horizontal">
				<jsp:include page="/jsp/tiles/validationerror.jsp" />
				<div
					class="warning-div error-div alert alert-danger alert-dismissible"
					id="errorDiv" style="display: none;"></div>
			
				<div class="form-group">

					<div class="col-sm-12">

						<apptags:input labelCode="lgl.advocate.firstName"
							path="advocateMasterDTO.advFirstNm" cssClass="hasNameClass" isDisabled="true"></apptags:input>

						<apptags:input labelCode="lgl.advocate.lastName"
							path="advocateMasterDTO.advLastNm" cssClass="hasNameClass" isDisabled="true"></apptags:input>

					</div>
				</div>

				<div class="form-group">

					<div class="col-sm-12">
							
						<label class="control-label col-sm-2 required-control" for="Census"><spring:message
							code="lgl.gender" text="Gender" /></label>
						<c:set var="baseLookupCode" value="GEN" />
						<apptags:lookupField
						items="${command.getLevelData(baseLookupCode)}"
						path="advocateMasterDTO.advGen"
						cssClass=" form-control mandColorClass hasNameClass"
						hasId="true" selectOptionLabelCode="selectdropdown" disabled="true"/>

						<apptags:date fieldclass="datepicker" labelCode="lgl.dateOfBirth"
							datePath="advocateMasterDTO.advDob" readonly="true"
							cssClass="custDate mandColorClass">
						</apptags:date>

					</div>
				</div>

				<div class="form-group">

					<div class="col-sm-12">
						<apptags:input labelCode="lgl.phoneNumber" isDisabled="true"
							path="advocateMasterDTO.advMobile" cssClass="hasMobileNo mandColorClass"></apptags:input>

						<apptags:input labelCode="lgl.emailid" isDisabled="true"
							path="advocateMasterDTO.advEmail"
							cssClass="hasemailclass">
						</apptags:input>

					</div>
				</div>

				<div class="form-group">

					<div class="col-sm-12">

						<label class="col-sm-2 control-label" for="pannumber">
					<spring:message code="lgl.panNumber" /></label>
					<div class="col-sm-4">
						<form:input type="text" name="PAN Number" id="advPanno"
							path="advocateMasterDTO.advPanno"
							class="form-control text-uppercase hasNoSpace"
							maxLength="10" onchange="fnValidatePAN(this)" disabled="true"/>
					</div>

						<!-- UID : Aadhar number -->
						<apptags:input labelCode="lgl.aadharNumber"
							path="advocateMasterDTO.advUid" isDisabled="true"
							cssClass="hasAadharNo">
						</apptags:input>

					</div>
				</div>

				<div class="form-group">

					<div class="col-sm-12">

						<apptags:date fieldclass="datepicker"
							labelCode="lgl.appointment.startDate"
							datePath="advocateMasterDTO.advAppfromdate"
							cssClass="mandColorClass" readonly="true"></apptags:date>

						<apptags:date fieldclass="datepicker"
							labelCode="lgl.appointment.endDate"
							datePath="advocateMasterDTO.advApptodate"
							readonly="true" cssClass="hasNameClass mandColorClass" >
						</apptags:date>

					</div>
				</div>

				<div class="form-group">
					<div class="col-sm-12">
						<apptags:textArea labelCode="lgl.advocate.advocateAddress" path="advocateMasterDTO.advAddress" isDisabled="true"></apptags:textArea>
					
						<label class="col-sm-2 control-label"><spring:message
							code="lgl.advocate.status"
							text="Advocate Status" /><span class="mand">*</span> </label>
						<div class="col-sm-4">

						<label class="radio-inline" for="advStatusYes"> <form:radiobutton
								name="advStatus" path="advocateMasterDTO.advStatus"
								checked="checked" value="Y" id="advStatusYes" disabled="true"></form:radiobutton>
							<spring:message
							code="lgl.yes"
							text="Yes" />
						</label> 
						<label class="radio-inline" for="advStatusNo"> <form:radiobutton
								name="advStatus" path="advocateMasterDTO.advStatus" value="N"
								id="advStatusNo" disabled="true"></form:radiobutton> <spring:message
							code="lgl.no"
							text="No" />
						</label>
						</div>
					
					</div>
					
				</div>
				
				<div class="form-group">

					<div class="col-sm-12">

						<apptags:input labelCode="lgl.advocate.experience" path="advocateMasterDTO.advExperience" isDisabled="true"></apptags:input>
						
						<label for="advMaritalstatus"
						class="col-sm-2 control-label"><spring:message
						code="lgl.advocate.marital.status"
						text="Marital Status" /></label>
						 
						<div class="col-sm-4">
						 
						<form:select path="advocateMasterDTO.advMaritalstatus" cssClass="form-control" disabled="true">  <!-- height:28px; -->
							<form:option value=''>Select</form:option>
                			<form:option value='M' ><spring:message
						code="lgl.advocate.marital.status.married"
						text="Married" />
                			</form:option>
                			<form:option value='U'><spring:message
						code="lgl.advocate.marital.status.unmarried"
						text="Unmarried" />
                			 </form:option>
            			</form:select>

						</div> 
					</div>
				</div>
				
				<div class="form-group">
				
					<label for="advFeeType"
						class="col-sm-2 control-label"><spring:message
						code="lgl.advocate.fee.type"
						text="Fee Type" /></label>
						 
            		
            		<apptags:lookupField items="${command.getLevelData('FET')}"
												path="advocateMasterDTO.advFeeType" cssClass="form-control mandColorClass hasNameClass"
												selectOptionLabelCode="Select" hasId="true"
												disabled="true"/>
            		
    				<apptags:input labelCode="lgl.advocate.fee.amount" path="advocateMasterDTO.advFeeAmt" isDisabled="true"></apptags:input>
    				
				</div>
				
				<div class="text-center padding-bottom-10">
					
					<button type="button" class="button-input btn btn-danger" name="button-Cancel" value="Back" onclick="backAdvocateMasterForm();" >
						<spring:message code="lgl.back" text="Back"></spring:message>
					</button>
				</div>
			</form:form>
		</div>
	</div>
</div>
</body>
</html>