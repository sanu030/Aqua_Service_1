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
				<spring:message code="lgl.advocateMaster.form.heading"
					text="Advocate Entry Master Form" />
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

						<apptags:input labelCode="lgl.advocate.firstName"
							path="advocateMasterDTO.advFirstNm" isMandatory="true" cssClass="hasNameClass form-control" maxlegnth="100"></apptags:input>

						<apptags:input labelCode="lgl.advocate.lastName"
							path="advocateMasterDTO.advLastNm" isMandatory="true" cssClass="hasNameClass form-control" maxlegnth="100"></apptags:input>

				</div>

				<div class="form-group">

					
							
						<label class="control-label col-sm-2 required-control" for="Census"><spring:message
							code="lgl.gender" text="Gender" /></label>
						<c:set var="baseLookupCode" value="GEN" />
						<apptags:lookupField
						items="${command.getLevelData(baseLookupCode)}"
						path="advocateMasterDTO.advGen"
						cssClass=" form-control mandColorClass hasNameClass" isMandatory="true"
						hasId="true" selectOptionLabelCode="selectdropdown" />

						<apptags:date fieldclass="datepicker" labelCode="lgl.dateOfBirth"
							datePath="advocateMasterDTO.advDob" isMandatory="true"
							cssClass="custDate mandColorClass">
						</apptags:date>
					
				</div>

				<div class="form-group">
					
						<apptags:input labelCode="lgl.phoneNumber" isMandatory="true"
							path="advocateMasterDTO.advMobile" cssClass="hasMobileNo"></apptags:input>

						<apptags:input labelCode="lgl.emailid"
							path="advocateMasterDTO.advEmail"
							cssClass="hasemailclass" dataRuleEmail="true">
						</apptags:input>

				</div>

				<div class="form-group">

					
						<label class="col-sm-2 control-label" for="pannumber">
					<spring:message code="lgl.panNumber" /></label>
					<div class="col-sm-4">
						<form:input type="text" name="PAN Number" id="advPanno"
							path="advocateMasterDTO.advPanno"
							cssClass="form-control required-control text-uppercase hasNoSpace"
							maxLength="10" onchange="fnValidatePAN(this)" />
					</div>

						<!-- UID : Aadhar number -->
						<apptags:input labelCode="lgl.aadharNumber"
							path="advocateMasterDTO.advUid"
							cssClass="hasAadharNo" isMandatory="true">
						</apptags:input>

				</div>

				<div class="form-group">

					

						<apptags:date fieldclass="datepicker"
							labelCode="lgl.appointment.startDate"
							datePath="advocateMasterDTO.advAppfromdate"
							isMandatory="true"></apptags:date>

						<apptags:date fieldclass="datepicker"
							labelCode="lgl.appointment.endDate"
							datePath="advocateMasterDTO.advApptodate">
						</apptags:date>

					
				</div>

				<div class="form-group">
					
						<apptags:textArea labelCode="lgl.advocate.advocateAddress" isMandatory="true" path="advocateMasterDTO.advAddress" maxlegnth="200"></apptags:textArea>
					
				</div>
				
				<div class="form-group">

						<apptags:input labelCode="lgl.advocate.experience" path="advocateMasterDTO.advExperience" maxlegnth="5"></apptags:input>
						
						<label for="advMaritalstatus"
						class="col-sm-2 control-label"><spring:message
						code="lgl.advocate.marital.status"
						text="Marital Status" /></label>
						 
						<div class="col-sm-4">
						 
						<form:select path="advocateMasterDTO.advMaritalstatus" cssClass="form-control" >  
							<form:option value=''><spring:message
						code="lgl.select"
						text="Select" /></form:option>
                			<form:option value='M'><spring:message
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
				
				<div class="form-group">
				
					<label for="advFeeType"
						class="col-sm-2 control-label"><spring:message
						code="lgl.advocate.fee.type"
						text="Fee Type" /></label>
						 
					
            			<apptags:lookupField items="${command.getLevelData('FET')}"
												path="advocateMasterDTO.advFeeType" cssClass="form-control mandColorClass hasNameClass"
												selectOptionLabelCode="Select" hasId="true"
												isMandatory="true" />
            		
            		
    				<apptags:input labelCode="lgl.advocate.fee.amount" path="advocateMasterDTO.advFeeAmt"></apptags:input>
    				
				</div>
				
				<div class="text-center padding-bottom-10">
					<button type="submit" class="btn btn-success"
						onclick="Proceed(this);return false;">
						<spring:message code="lgl.advocate.proceed" text="Proceed"></spring:message>
					</button>
					<button type="Reset" class="btn btn-warning" onclick="resetForm();">
						<spring:message code="lgl.reset" text="Reset"></spring:message>
					</button>
					<button type="button" class="button-input btn btn-danger" name="button-Cancel" value="Cancel" onclick="backAdvocateMasterForm();" >
						<spring:message code="lgl.cancel" text="Cancel"></spring:message>
					</button>
				</div>
			</form:form>
		</div>
	</div>
</div>
</body>
</html>