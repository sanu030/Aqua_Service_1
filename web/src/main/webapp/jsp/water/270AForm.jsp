<!-- Start JSP Necessary Tags -->
<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>


<!-- End JSP Necessary Tags -->
<apptags:breadcrumb></apptags:breadcrumb>
<!-- Start Content here -->
<div class="content">
	<!-- Start Main Page Heading -->
	<div class="widget">
		<div class="widget-header">
			<h2>
				<strong><spring:message code="" text="270-A Form" /></strong>
			</h2>
		</div>
		<div class="widget-content padding">
			<!-- Start Form -->
			<form:form action="Form32Generation.html" commandName="command" class="form-horizontal form" name="Form32Generation" id="id_Form32Generation">
				<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv" style="display: none;"></div>
				<!-- Start Validation include tag -->
				<div id="270AForm">
					<div class="form-group">
						<div class="col-sm-12">
							<h5 align="center">
								<spring:message code="" text="270 - A" />
							</h5>
						</div>
						<div class="col-sm-12">
							<h3 align="center">
								<spring:message code="" text="MUNICIPAL CORPORATION OF GREATER MUMBAI" />
							</h3>
						</div>
						<div class="col-sm-12">
							<h5 align="center">
								<spring:message code="" text="	Hydraulic Engineer's Department" />
							</h5>
						</div>
					</div>

					<div class="form-group">
						<div class="col-sm-12">
							<spring:message code="" text="Certificate from the provision of adequate water supply on a newly constructed premises before  issue  of  Building  Completion  Certificate  as  required  under  section  270 A  of MUMBAI  MUNICIPAL  CORPORATION  ACT." />
						</div>
					</div>

					<div class="form-group">
						<div class="col-sm-12">
							<spring:message code="" text="Certified that adequate water supply has been provided at the following premises within the limit of Greater Mumbai, as required under the Mumbai Municipal Corporation Act." />
						</div>
					</div>

					<div class="form-group">
						<label class="col-sm-2 control-label "><spring:message code="" text="Premises:" /></label>
						<div class="col-sm-10">
							<form:input path="form270a.premise" cssClass="form-control" id="premise" readonly="" disabled="" maxlength="400" value="Pee Dee CHS Ltd., on plot bearing CTS No. 6-B, Ram Nagar, Village, Magathane, Borivali (West), Mumbai - 400 092." />
						</div>
					</div>
					<div class="form-group">
						<label class="col-sm-2 control-label "><spring:message code="" text="Ward:" /></label>
						<div class="col-sm-4 ">
							<form:input path="form270a.ward" cssClass="form-control" id="ward" readonly="" disabled="" maxlength="100" value="${userSession.employee.tbLocationMas.locNameEng}" />
						</div>
						<label class="col-sm-2 control-label "><spring:message code="" text=" Ward No:" /></label>
						<div class="col-sm-4 ">
							<form:input path="form270a.wardNo" cssClass="form-control" id="wardNo" readonly="" disabled="" maxlength="100" />
						</div>
					</div>
					<div class="form-group">
						<label class="col-sm-2 control-label "><spring:message code="" text="SAC No:" /></label>
						<div class="col-sm-4 ">
							<form:input path="form270a.sacNo" cssClass="form-control" id="sacNo" readonly="" disabled="" maxlength="100" />
						</div>
					</div>
					<div class="form-group">
						<label class="col-sm-2 control-label "><spring:message code="" text="Name of the Owner:" /></label>
						<div class="col-sm-4 ">
							<form:input path="form270a.applicantName" cssClass="form-control" id="applicantName" readonly="" disabled="" maxlength="100" />
						</div>
					</div>
					<div class="form-group">
						<label class="col-sm-2 control-label "><spring:message code="" text="Description of the premises:" /></label>
						<div class="col-sm-4 ">
							<form:input path="form270a.premiseDescription" cssClass="form-control" id="premiseDescription" readonly="" disabled="" maxlength="200" />
						</div>
					</div>
					<div class="form-group">
						<label class="col-sm-2 control-label "><spring:message code="" text="Nature of the Occupancy:" /></label>
						<div class="col-sm-4 ">
							<form:input path="form270a.natureOfOccupncy" cssClass="form-control" id="natureOfOccupncy" readonly="" disabled="" maxlength="100" />
						</div>
					</div>

					<div class="form-group">
						<label class="col-sm-2 control-label "><spring:message code="" text="Remarks:" /></label>
						<div class="col-sm-10 ">
							<p>
								<spring:message code="" text="Full Occupation Certificate vide no." />
								<form:input path="form270a.remark1" id="remark1" readonly="" disabled="" maxlength="100" />
								<spring:message code="" text="dtd." />
								<form:input path="form270a.remark2" id="remark2" readonly="" disabled="" maxlength="100" />
							</p>
						</div>
					</div>

					<div class="form-group">
						<label class="col-sm-2 control-label "><spring:message code="" text="Size of the connection: " /></label>
						<div class="col-sm-10 ">
							<p>
								<form:textarea path="form270a.condition1" id="condition1" readonly="" disabled="" maxlength="500" />
								<spring:message code="" text="vide P-form no." />
								<form:input path="form270a.pformNo" id="pformNo" readonly="" disabled="" maxlength="100" />
								<spring:message code="" text="dtd." />
								<form:input path="form270a.pformDate" id="pformDate" readonly="" disabled="" maxlength="100" />
							</p>
						</div>
					</div>
					<div class="form-group">
						<label class="col-sm-3 control-label "><spring:message code="" text="Capacity of the Storage Tanks: (as furnished in the permission form)" /></label>
					</div>
					<div class="form-group">
						<label class="col-sm-3 control-label "><spring:message code="" text="1) Overhead Domestic tank   :" /></label>
						<div class="col-sm-4 ">
							<form:input path="form270a.OHDomTank" cssClass="form-control" id="OHDomTank" readonly="" disabled="" maxlength="100" />
						</div>
					</div>
					<div class="form-group">
						<label class="col-sm-3 control-label "><spring:message code="" text="2) Overhead Flushing tank   :" /></label>
						<div class="col-sm-4 ">
							<form:input path="form270a.OHFlushTank" cssClass="form-control" id="OHFlushTank" readonly="" disabled="" maxlength="100" />
						</div>
					</div>
					<div class="form-group">
						<label class="col-sm-3 control-label "><spring:message code="" text="3) Underground suction tank (domestic) :" /></label>
						<div class="col-sm-4 ">
							<form:input path="form270a.UGDomTank" cssClass="form-control" id="UGDomTank" readonly="" disabled="" maxlength="100" />
						</div>
					</div>
					<div class="form-group">
						<label class="col-sm-3 control-label "><spring:message code="" text="4) Underground suction tank (flushing) :" /></label>
						<div class="col-sm-4 ">
							<form:input path="form270a.UGFlushTank" cssClass="form-control" id="UGFlushTank" readonly="" disabled="" maxlength="100" />
						</div>
					</div>
				</div>
				<div class="text-center hidden-print padding-top-20">
					<button onclick="printdiv('270AForm');" class="btn btn-success">
						<i class="fa fa-print"></i>
						<spring:message code="" text="Submit" />
					</button>

					<apptags:backButton url="AdminHome.html"></apptags:backButton>
				</div>

			</form:form>
		</div>
	</div>
</div>

<script>
	/* JS for Print button */
	function printdiv(printpage) {
		var headstr = "<html><head><title></title></head><body>";
		var footstr = "</body>";
		var newstr = document.all.item(printpage).innerHTML;
		var oldstr = document.body.innerHTML;
		document.body.innerHTML = headstr + newstr + footstr;
		window.print();
		document.body.innerHTML = oldstr;
		return false;
	}
</script>




