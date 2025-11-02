<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/file-upload.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/water/plumberLicense.js"></script>


<div class="content animated slideInDown">
	<!-- Start info box -->
	<div class="widget">
		<div class="widget-header">
			<h2><spring:message code="licenceplumber.Header" text="Licence Plumber" /></h2>
			<apptags:helpDoc url=""></apptags:helpDoc>
			
		</div>
		<div class="widget-content padding">
			<div class="mand-label clearfix">
				<span><spring:message code="water.fieldwith"/><i class="text-red-1">*</i><spring:message code="water.ismandtry"/></span>
			</div>
			
			<form:form 	action="PlumberLicense.html" class="form-horizontal form" name="PlumberLicenseDescForm" 	id="PlumberLicenseDescForm">
				<div class="panel-group accordion-toggle" id="accordion_single_collapse">
					<!-- Consumer Details -->
					<div class="panel panel-default">
						<div class="panel-heading">
							<h4 type="h4" class="panel-title table" id=""><a data-toggle="collapse" class="" data-parent="#accordion_single_collapse" href="#a1">
							<spring:message code="licenceplumber.submission" text="Submission of Online Application for Plumbing Licence." /></a></h4>
						</div>
						<div id="a1" class="panel-collapse collapse in">
							<div class="panel-body padding-top-20">
								<h3><spring:message code="licenceplumber.Disclaimer" text="Disclaimer" /></h3>
								<p><spring:message code="licenceplumber.TermCondition" text="The following terms and conditions apply to Plumbing Licence Application facility made by Municipal Corporation of Greater Mumbai (hereinafter 'MCGM') to the citizens. All citizens using the online application facility are requested to, please, read them carefully before applying plumbing licence application. By using the online application facility on this portal you accept these terms and conditions." /></p>
							</div>
						</div>
					</div>
					<div class="panel panel-default">
						<div class="panel-heading">
							<h4 type="h4" class="panel-title table" id=""><a data-toggle="collapse" class="" data-parent="#accordion_single_collapse" href="#a2">
							<spring:message code="licenceplumber.Doclist" text="List of required documents for Plumbing Licence Application" /></a></h4>
						</div>
						<div id="a2" class="panel-collapse collapse in">
							<div class="panel-body">
								<ol type="1" class="margin-left-20">
									<li><spring:message code="licenceplumber.DegreeCert" text="Diploma / Degree Certificate" /></li>
									<li><spring:message code="licenceplumber.BirthCert" text="School / College leaving certificate / Birth Certificate" /></li>
									<li><spring:message code="licenceplumber.Residentialproof" text="Residential proof (Electricity Bill / Telephone Bill / Passport / Adhar Card)" /></li>
									<li><spring:message code="licenceplumber.Passportphoto" text="Two passport size latest photograph" /></li>
									<li><spring:message code="licenceplumber.Pancard" text="Pan Card" /></li>
									<li><spring:message code="licenceplumber.NotaryAffidavit" text="Notarized Affidavit on Rs. 100 Stamp Paper as per proforma attached" /></li>
								</ol>
							</div>
						</div>
					</div>
					<div class="panel panel-default">
						<div class="panel-heading">
							<h4 type="h4" class="panel-title table" id=""><a data-toggle="collapse" class="" data-parent="#accordion_single_collapse" href="#a3">
							<spring:message code="licenceplumber.Qualification" text="Plumbing Licence will be issued only to those applicants who possess one of the following qualifications:-" /></a></h4>
						</div>
						<div id="a3" class="panel-collapse collapse in">
							<div class="panel-body">
								<ol type="1" class="margin-left-20">
									<li><spring:message code="licenceplumber.DegreeBE" text="B.E.(Civil),(Mech.) & (Elect.)" /></li>
									<li><spring:message code="licenceplumber.DegreeAMIE" text="A.M.I.E.(Civil)/(Mech.)" /></li>
									<li><spring:message code="licenceplumber.DegreeBArch" text="B.Architect" /></li>
									<li><spring:message code="licenceplumber.DiplomaEngg" text="Diploma in Civil,Mech.and Elect.Engg" /></li>
									<li><spring:message code="licenceplumber.DiplomaArch" text="Govt.Diploma in Arch." /></li>
									<li><spring:message code="licenceplumber.DiplomaCons" text="Diploma in Construction Technology/Const.Engg" /></li>
									<li><spring:message code="licenceplumber.DiplomaCivil" text="Diploma in Civil & Rural Engg" /></li>
									<li><spring:message code="licenceplumber.LicentiateSanitary" text="Licentiate of Civil and Sanitary Engineering of V.J.T.I." /></li> 
									<li><spring:message code="licenceplumber.LicentiateCivil" text="Licentiate of Civil Engg.,Mech.Engg.and Elect.Engg. of V.J.T.I." /></li>
									<li><spring:message code="licenceplumber.LicentiateEnvironmental" text="Licentiate of Civil & Environmental Engg. of V.J.T.I." /></li>
									<li><spring:message code="licenceplumber.LicentiateInst" text="Licentiate and Diploma Granted by other Govt. Institutions" /></li>
									<li><spring:message code="licenceplumber.VocationalDiploma" text="Vocational Diploma in Plumbing. (1 year ITI course in Plumbing & Two years Diploma in Plumbing)" /></li>
								</ol>
								<p class="text-bold margin-top-5 margin-bottom-5"><spring:message code="licenceplumber.TechEduBoard" text="Courses conducted by Technical Education Board and for which, minimum Secondary School Certificate is necessary and course is not less than 6 Semester (for Sr.No.4 to 11 above)" /></p>
							</div>
						</div>
					</div>
					<div class="panel panel-default">
						<div class="panel-heading">
							<h4 type="h4" class="panel-title table" id=""><a data-toggle="collapse" class="" data-parent="#accordion_single_collapse" href="#a4">
								<spring:message code="licenceplumber.ConditionHeader" text="Terms and Conditions" /></a></h4>
						</div>
						<div id="a4" class="panel-collapse collapse in">
							<div class="panel-body">
								<ol type="1" class="margin-left-20">
									<li><spring:message code="licenceplumber.Condition1" text="If applicant does not approach personally to receive plumbing licence within 3 months after the date of payment the application for the plumbing licence will be cancelled." /></li>
									<li><spring:message code="licenceplumber.Condition2" text="Applicant will be able to pay the required fees for the plumbing licence only after submission of valid documents." /></li>
									<li><spring:message code="licenceplumber.Condition3" text="Applicant must submit the signed copy of Online Application Form and Xerox copies of the required documents alongwith Original for verification within 1 month in the office of" />&nbsp;<span class="text-bold"><spring:message code="licenceplumber.HydraulicAdd" text="Hydraulic Engineering department 1st Floor, New Store Building, Dr E Moses Road, Worli Naka, Mumbai - 400018." /></span>
										<ul type="disc" class="margin-left-20">
											<li><spring:message code="licenceplumber.Condition4" text="To submit Original Certificates for verification from the date of Application in 5 days." /></li> 
											<li><spring:message code="licenceplumber.Condition5" text="To verify and sanction the documents in 5 days." /></li>
											<li><spring:message code="licenceplumber.Condition6" text="To pay necessary fees / Deposit and issue licence in 5 days" /></li>
											<li><spring:message code="licenceplumber.Condition7" text="If applicant failed to comply as above, it will be treated that He/She is not interested for New Plumbing Licence, and said application will be cancelled." /></li>
										</ul>
									</li>
									<li><spring:message code="licenceplumber.Condition8" text="Applicant who have not renewed their licence for more than three years, must submit required documents in Hydraulic Engineering office personally and to pay all necessary fees, penalty and fresh deposit etc." /></li>
									<li><spring:message code="licenceplumber.Condition9" text="The deposit (Rs 500) is forefeited if the licence is not renewed every year." /></li>
									<li><spring:message code="licenceplumber.Condition10" text="New plumbing licence / renewed licence will be issued to the licence holder only." /></li> 
									<li><spring:message code="licenceplumber.Condition11" text="In case of any technical problem in submission of online application, Payment, Renewal of licence etc. Please contact to hydraulic engineers office personally or contact on the 022-24958998" /></li>
									<li><spring:message code="licenceplumber.Condition12" text="If Document/ Information Submitted is found to be wrong. Authority may cancel my licence without any intimation." /></li>
									</ol>
							</div>
						</div>
					</div>
				
				<div class="text-center col-sm-12 margin-bottom-10">	
					<button type="button" class="btn btn-success" onclick="acceptDesclimer(this)"><spring:message code="licenceplumber.ConditionAccept" text="Accept" /></button>
				</div>
				</div>
		</form:form>
		
	</div>
</div>
</div>