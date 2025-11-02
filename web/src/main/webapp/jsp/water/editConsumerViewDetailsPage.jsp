<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<link href="assets/libs/jquery-datatables/css/dataTables.bootstrap.css" rel="stylesheet" type="text/css">
<script src="assets/libs/jquery-datatables/js/jquery.dataTables.min.js"></script>
<script src="assets/libs/jquery-datatables/js/dataTables.bootstrap.js"></script>
<script type="text/javascript" src="js/water/editConsumerDetailsView.js"></script>

<ol class="breadcrumb">
	<li><a href="../index.html"><span class="hide">Home</span><strong class="fa fa-home"></strong></a></li>
	<li><spring:message code="water.form.field.service" /></li>
	<li><spring:message code="" text="Edit CCN Master Consumer Details" /></li>
</ol>


<div class="content">
	<div class="row">
		<div class="col-md-12">
			<div class="widget">
				<div class="widget-header">
					<h2>
						<spring:message code="" text="Edit CCN Master Consumer Details" />
					</h2>
					<div class="additional-btn">
						<a href="#" data-toggle="tooltip" data-original-title="Help"><strong class="fa fa-question-circle fa-lg"></strong><span class="hide"><spring:message code="water.Help" /></span></a>
					</div>
				</div>
				<div class="widget-content padding">
					<div class="error-div alert alert-danger alert-dismissible" id="errorDivId" style="display: none;">
						<button type="button" class="close" onclick="closeOutErrBox()" aria-label="Close">
							<span aria-hidden="true">&times;</span>
						</button>
					</div>
					<form:form action="EditCCNConsumerDetails.html" class="form-horizontal form" name="EditCCNConsumerDetails" id="EditCCNConsumerDetails1">
						<jsp:include page="/jsp/tiles/validationerror.jsp" />
						<div class="form-group">
							<label for="" class="col-sm-2 control-label">CCN Number<span class="mand">*</span></label>
							<div class="col-sm-4">
								<form:input path="csmrInfoHist.csCcn" id="oldCcnNumber1" name="" maxlength="10" class="form-control" type="text" disabled="true" />
							</div>
						</div>
						<h4>Consumer Detail</h4>
						<div class="form-group">
						<label class="col-sm-2 control-label required-control" for="applicantTitle"><spring:message code="applicantinfo.label.title" /></label>
								<c:set var="baseLookupCode" value="TTL" />
								<apptags:lookupField items="${command.getLevelData(baseLookupCode)}" path="csmrInfoHist.csTitle" cssClass="form-control" hasChildLookup="false" hasId="true" showAll="false" disabled="true"
									selectOptionLabelCode="applicantinfo.label.select" isMandatory="true"
								/>
					</div>	
						
						<div class="form-group">
						<label for="" class="col-sm-2 control-label">First Name<span class="mand">*</span></label>
						<div class="col-sm-4">
							<form:input name="" class="form-control hasCharacter" maxlength="200" id="name" type="text" value="" path="csmrInfoHist.csName" disabled="true" />
						</div>
						<label for="" class="col-sm-2 control-label">Middle Name</label>
						<div class="col-sm-4">
							<form:input name="" class="form-control hasCharacter" maxlength="200" id="mName" type="text" value="" path="csmrInfoHist.csMname" disabled="true" />
						</div>
					</div>						 
					<div class="form-group">
						<label for="" class="col-sm-2 control-label">Last Name<span class="mand">*</span></label>
						<div class="col-sm-4">
							<form:input name="" class="form-control hasCharacter" maxlength="200" id="lName" type="text" value="" path="csmrInfoHist.csLname" disabled="true" />
						</div>
						<label for="" class="col-sm-2 control-label">Sac Number</label>
						<div class="col-sm-4">
							<form:input name="" maxlength="15" class="col-sm-6 form-control" type="text" id="sacNo" value="" path="csmrInfoHist.pmPropNo" disabled="true" />
							<span class="mand">(Ex.AX1111111111111,AX2222222222222)</span>
						</div>
					</div>
						<h4>Site Address Details</h4>
						<div class="form-group">

							<label for="" class="col-sm-2 control-label">Building Name<span class="mand">*</span></label>
							<div class="col-sm-4">
								<form:input name="" id="buildIngName1" class="form-control" type="text" maxlength="50" value="" path="csmrInfoHist.address.csAddressLine1" disabled="true" />
							</div>
							<label for="" class="col-sm-2 control-label">Plot Number<span class="mand">*</span></label>
							<div class="col-sm-4">
								<form:input name="" class="form-control" id="plotNo1" maxlength="50" type="text" value="" path="csmrInfoHist.address.csAddressLine2" disabled="true" />
							</div>
						</div>
						<div class="form-group">

							<label for="" class="col-sm-2 control-label">Street Name<span class="mand">*</span></label>
							<div class="col-sm-4">
								<form:input name="" class="form-control" id="streetName1" maxlength="50" type="text" value="" path="csmrInfoHist.address.csAddressLine3" disabled="true" />
							</div>

							<label for="" class="col-sm-2 control-label">Area</label>
							<div class="col-sm-4">
								<form:input name="" class="form-control" id="areaName1" maxlength="50" type="text" value="" path="csmrInfoHist.address.csAddressLine4" disabled="true" />
							</div>
						</div>
						<div class="form-group">

							<label for="" class="col-sm-2 control-label">Pin Code<span class="mand">*</span></label>
							<div class="col-sm-4">
								<form:input name="" class="form-control hasNumber" id="pinCode1" maxlength="6" type="text" value="" path="csmrInfoHist.address.csPinCode" disabled="true" />
							</div>
						</div>


						<h4>Bill Mailing Address Details</h4>
						<div class="form-group">
							<div class="col-sm-offset-2 col-sm-4">
								<form:checkbox id="addressCheck1" name="" value="Y" class="pull-left" path="" />
								<p class="text-bold pull-left padding-top-5 padding-left-10">Bill Mailing Address Same As Site Address</p>
							</div>
						</div>
						<div class="clear"></div>
						<div class="form-group">

							<label for="" class="col-sm-2 control-label">C/O Person Name & Building Name<span class="mand">*</span></label>
							<div class="col-sm-4">
								<form:input name="" class="form-control" id="bmBuildIngName1" maxlength="50" type="text" value="" path="csmrInfoHist.address.csPostalAddressLine1" disabled="true" />
							</div>

							<label for="" class="col-sm-2 control-label">Plot Number<span class="mand">*</span></label>
							<div class="col-sm-4">
								<form:input name="" class="form-control" id="bmPlotNo1" maxlength="50" type="text" value="" path="csmrInfoHist.address.csPostalAddressLine2" disabled="true" />
							</div>
						</div>
						<div class="form-group">

							<label for="" class="col-sm-2 control-label">Street Name<span class="mand">*</span></label>
							<div class="col-sm-4">
								<form:input name="" class="form-control" id="bmStreetName1" maxlength="50" type="text" value="" path="csmrInfoHist.address.csPostalAddressLine3" disabled="true" />
							</div>

							<label for="" class="col-sm-2 control-label">Area</label>
							<div class="col-sm-4">
								<form:input name="" class="form-control" id="bmAreaName1" maxlength="50" type="text" value="" path="csmrInfoHist.address.csPostalAddressLine4" disabled="true" />
							</div>
						</div>
						<div class="form-group">
							<label for="" class="col-sm-2 control-label">Pin Code<span class="mand">*</span></label>
							<div class="col-sm-4">
								<form:input name="" class="form-control hasNumber" id="bmPinCode1" maxlength="6" type="text" value="" path="csmrInfoHist.address.csPostalPinCode" disabled="true" />
							</div>
						</div>
						<h4>Communication Details</h4>
						<div class="form-group">
							<label for="" class="col-sm-2 control-label">Mobile</label>
							<div class="col-sm-4">
								<form:input name="" class="form-control hasMobileNo" maxlength="10" type="text" value="" path="csmrInfoHist.address.csPhoneNo" disabled="true" />
							</div>
							<label for="" class="col-sm-2 control-label">Phone</label>
							<div class="col-sm-4">
								<form:input name="" class="form-control hasMobileNo" type="text" maxlength="10" value="" path="csmrInfoHist.address.csPhoneNo2" disabled="true" />
							</div>
						</div>
						<div class="form-group">
							<label for="" class="col-sm-2 control-label">Alternate Mobile</label>
							<div class="col-sm-4">
								<form:input name="" class="form-control hasMobileNo" id="mobileNo1" type="text" maxlength="10" value="" path="csmrInfoHist.address.csAltMobNo" disabled="true" />
							</div>
							<label for="" class="col-sm-2 control-label">Fax</label>
							<div class="col-sm-4">
								<form:input name="" class="form-control hasNumber" maxlength="11" type="text" value="" path="csmrInfoHist.address.csFax" disabled="true" />
							</div>
						</div>
						<div class="form-group">
							<label for="" class="col-sm-2 control-label">Email</label>
							<div class="col-sm-4">
								<form:input name="" class="form-control" type="text" value="" path="csmrInfoHist.address.csEmailId" disabled="true" />
							</div>
						</div>

						
					</form:form>
				</div>
			</div>
		</div>
	</div>
</div>
