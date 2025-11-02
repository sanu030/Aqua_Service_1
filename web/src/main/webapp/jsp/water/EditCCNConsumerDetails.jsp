<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/water/HelpDesk.js"></script>
<link href="assets/libs/jquery-datatables/css/dataTables.bootstrap.css" rel="stylesheet" type="text/css">
<script src="assets/libs/jquery-datatables/js/jquery.dataTables.min.js"></script>
<script src="assets/libs/jquery-datatables/js/dataTables.bootstrap.js"></script>
<script type="text/javascript" src="js/mainet/file-upload.js"></script>
<script type="text/javascript" src="js/water/EditConnectionDetailsOfCcnMaster.js"></script>


<script type="text/javascript" src="js/menu/jquery.dynatree.js"></script>
<link href="css/menu/ui.dynatree.css" rel="stylesheet" type="text/css">
 
<ol class="breadcrumb">
	<li><a href="../index.html"><span class="hide">Home</span><strong class="fa fa-home"></strong></a></li>
	<li><spring:message code="water.form.field.service" /></li>
	<li><spring:message code="water.editCcnConsumerHeading" text="Edit CCN Master Consumer Details" /></li>
</ol>


<div class="content">
	<div class="row">
		<div class="col-md-12">
			<div class="widget">
				<div class="widget-header">
					<h2>
						<spring:message code="water.editCcnConsumerHeading" text="Edit CCN Master Consumer Details"/>
					</h2>
					<div class="additional-btn">
						<a href="#" data-toggle="tooltip" data-original-title="Help"><strong class="fa fa-question-circle fa-lg"></strong><span class="hide"><spring:message code="water.Help" /></span></a>
					</div>
				</div>
				<div class="widget-content padding">
				<div class="error-div alert alert-danger alert-dismissible" id="errorDivId" style="display: none;">
				<button type="button" class="close" onclick="closeOutErrBox()" aria-label="Close"><span aria-hidden="true">&times;</span></button>
	             	</div>
				<form:form action="EditCCNConsumerDetails.html" class="form-horizontal form" name="EditCCNConsumerDetails" id="EditCCNConsumerDetails">
				<jsp:include page="/jsp/tiles/validationerror.jsp" />
					<div class="form-group">
						<label for="" class="col-sm-2 control-label"><spring:message code="helpdesk.meter.detail.ccn.number" text="CCN Number"/><span class="mand">*</span></label>
						<div class="col-sm-4">
							<form:input path="csmrInfo.csCcn" id="oldCcnNumber" name="" maxlength="10"   class="form-control" type="text"  />
						</div>
					</div>
					<div class="form-group"> 		
						    <div class="text-center padding-bottom-10">
				            <button type="button"  id ="searchConsmerDetail"  class="btn btn-info" onclick="getCcnConsumerData(this)"><i class="fa fa-search"></i><spring:message code="water.getConsumerDetails" text="Get Consumer Details"/></button>
			           </div>
			          </div>
					 <form:hidden path="dsgshortname" id="dsgshortname" class="form-control" />
					 <form:hidden path="csmrInfo.locName" id="locName" class="form-control" />
			         <form:hidden path="csmrInfo.sectionDesc" id="SectionName" class="form-control" />
			         <form:hidden path="slumOrNonSlum" id="slumOrNonSlum"/>
			         <form:hidden path="csmrInfo.ccnCategoryDesc" id="ccnCategoryDesc" class="form-control" />
			         
						 <c:if test="${command.hideFlag ne 'Y'}"> 
					<h4><spring:message code="helpdesk.consumer.detail" text="Consumer Detail"/></h4>
						<div class="form-group">
						<label class="col-sm-2 control-label required-control" for="applicantTitle"><spring:message code="applicantinfo.label.title" /></label>
								<c:set var="baseLookupCode" value="TTL" />
								<apptags:lookupField items="${command.getLevelData(baseLookupCode)}" path="csmrInfo.csTitle" cssClass="form-control" hasChildLookup="false" hasId="true" showAll="false" disabled="${command.dsgshortname ne 'JEWW' && command.dsgshortname ne 'SEWW'}"
									selectOptionLabelCode="applicantinfo.label.select" isMandatory="true"
								/>
					</div>	
					
					<div class="form-group">
						<label for="" class="col-sm-2 control-label"><spring:message code="ApplicationForm.applicantFirstName" text="First Name"/><span class="mand">*</span></label>
						<!-- Enhancement #110104 - Special character and space allow in name -->
						<div class="col-sm-4">
							<form:input name="" class="form-control" maxlength="200" id="name" type="text" value="" path="csmrInfo.csName" disabled="${command.dsgshortname ne 'JEWW' && command.dsgshortname ne 'SEWW'}"/>
						</div>
						<label for="" class="col-sm-2 control-label"><spring:message code="applicantinfo.label.middlename" text="Middle Name"/></label>
						<div class="col-sm-4">
							<form:input name="" class="form-control" maxlength="200" id="mName" type="text" value="" path="csmrInfo.csMname" disabled="${command.dsgshortname ne 'JEWW' && command.dsgshortname ne 'SEWW'}"/>
						</div>
					</div>						 
					<div class="form-group">
						<label for="" class="col-sm-2 control-label"><spring:message code="applicantinfo.label.lastname" text="Last Name"/><span class="mand">*</span></label>
						<div class="col-sm-4">
							<form:input name="" class="form-control" maxlength="200" id="lName" type="text" value="" path="csmrInfo.csLname" disabled="${command.dsgshortname ne 'JEWW' && command.dsgshortname ne 'SEWW'}"/>
						</div>
						<label for="" class="col-sm-2 control-label"><spring:message code="helpdesk.ccn.sacNo" text="SAC Number"/></label>
						<div class="col-sm-4">
							<form:input class="col-sm-6 form-control text-red text-bold text-small" type="text" id="sacNo" path="csmrInfo.pmPropNo" readonly="true"/>
							<span class="mand">(Ex.AX1111111111111,AX2222222222222)</span>
						</div>
						
					</div>
							<div class="form-group">
								<div class="col-sm-6"></div>
								<div class="col-sm-6 text-center">
									<button type="button" class="btn btn-info text-center" id="mybmcMap" onclick="openMyBmcMap(this,'getSacNo');"><spring:message code="prop.numberView" text="Click here to locate address on the MyBMC ID Maps"/></button>
									<c:if test="${command.csmrInfo.sacAddress ne null}">
										<label for="" class="text-red text-bold text-small">Address : ${command.csmrInfo.sacAddress}</label>
									</c:if>
								</div>
							</div>
							<h4><spring:message code="water.siteAddressDetails" text="Site Address Details"/></h4>
					<div class="form-group">
						<%-- <label for="" class="col-sm-2 control-label">Contact Person<span class="mand">*</span></label>
						<div class="col-sm-4">
							<form:input name="" class="form-control hasCharacter" maxlength="50" type="text" id="contactPerson" value="" path="csmrInfo.csName"/>
						</div> --%>
						<label for="" class="col-sm-2 control-label"><spring:message code="applicantinfo.label.buildingname" text="Building Name"/><span class="mand">*</span></label>
						<div class="col-sm-4">
							<form:input name="" id="buildIngName" class="form-control" type="text" maxlength="50" value="" path="csmrInfo.address.csAddressLine1" disabled="${command.dsgshortname ne 'JEWW' && command.dsgshortname ne 'SEWW'}"/>
						</div>
						<label for="" class="col-sm-2 control-label"><spring:message code="applicantinfo.label.plotNo" text="Plot Number"/><span class="mand">*</span></label>
						<div class="col-sm-4">
							<form:input name="" class="form-control" id="plotNo" maxlength="50" type="text" value="" path="csmrInfo.address.csAddressLine2" disabled="${command.dsgshortname ne 'JEWW' && command.dsgshortname ne 'SEWW'}"/>
						</div>
					</div>
					<div class="form-group">
						
						<label for="" class="col-sm-2 control-label"><spring:message code="ApplicationAddress.streetName" text="Street Name"/><span class="mand">*</span></label>
						<div class="col-sm-4">
							<form:input name="" class="form-control" id="streetName"  maxlength="50" type="text" value="" path="csmrInfo.address.csAddressLine3" disabled="${command.dsgshortname ne 'JEWW' && command.dsgshortname ne 'SEWW'}"/>
						</div>
						
							<label for="" class="col-sm-2 control-label required-control"><spring:message code="ApplicationAddress.areaName" text="Area"/></label>
						<div class="col-sm-4">
							<form:input name="" class="form-control" id="areaName"  maxlength="50" type="text" value="" path="csmrInfo.address.csAddressLine4" disabled="${command.dsgshortname ne 'JEWW' && command.dsgshortname ne 'SEWW'}"/>
						</div>
					</div>
					<div class="form-group">
					
						<label for="" class="col-sm-2 control-label"><spring:message code="ApplicationAddress.pinCode" text="Pincode"/><span class="mand">*</span></label>
						<div class="col-sm-4">
							<form:input name="" class="form-control hasNumber" id="pinCode" maxlength="6" type="text" value="" path="csmrInfo.address.csPinCode" disabled="${command.dsgshortname ne 'JEWW' && command.dsgshortname ne 'SEWW'}"/>
						</div>
					</div>
					
			 
					<h4><spring:message code="water.mailAddressDetails" text="Bill Mailing Address Details"/></h4>
				  <div class="form-group">
						<div class="col-sm-offset-2 col-sm-4">
							<form:checkbox id="addressCheck" name="" value="Y" class="pull-left" path="" disabled="${command.dsgshortname ne 'MS'}"/>
							<p class="text-bold pull-left padding-top-5 padding-left-10"><spring:message code="water.sameBillSiteAddress" text="Bill Mailing Address Same As Site Address"/></p>
						</div>
					</div>
					<div class="clear"></div>  
					<div class="form-group">
						<%-- <label for="" class="col-sm-2 control-label">Contact Person<span class="mand">*</span></label>
						<div class="col-sm-4">
							<form:input name="" class="form-control hasCharacter"  maxlength="50" id="bmContactPerson" type="text" value="" path="csmrInfo.csName"/>
						</div> --%>
						<label for="" class="col-sm-2 control-label"><spring:message code="applicantinfo.contactPerson" /></label>
						<div class="col-sm-4">
							<form:input name=""  class="col-sm-6 form-control" type="text" id="csOldContactPerson" value="" path="csmrInfo.csOldContactPerson" disabled="${command.dsgshortname ne 'MS'}"/>
							
						</div>
						<label for="" class="col-sm-2 control-label"><spring:message code="applicantinfo.label.buildingname" text="Building Name"/><span class="mand">*</span></label>
						<div class="col-sm-4"> 
							<form:input name="" class="form-control" id="bmBuildIngName"  maxlength="50" type="text" value="" path="csmrInfo.address.csPostalAddressLine1" disabled="${command.dsgshortname ne 'MS'}"/>
						</div>
						
						
					</div>
					<div class="form-group">
						<label for="" class="col-sm-2 control-label"><spring:message code="applicantinfo.label.plotNo" text="Plot Number"/><span class="mand">*</span></label>
						<div class="col-sm-4">
							<form:input name="" class="form-control" id="bmPlotNo" maxlength="50" type="text" value="" path="csmrInfo.address.csPostalAddressLine2" disabled="${command.dsgshortname ne 'MS'}"/>
						</div>
						<label for="" class="col-sm-2 control-label"><spring:message code="ApplicationAddress.streetName" text="Street Name"/><span class="mand">*</span></label>
						<div class="col-sm-4">
							<form:input name="" class="form-control" id="bmStreetName" maxlength="50" type="text" value="" path="csmrInfo.address.csPostalAddressLine3" disabled="${command.dsgshortname ne 'MS'}"/>
						</div>
						
						
					</div>
					<div class="form-group">
					<label for="" class="col-sm-2 control-label required-control"><spring:message code="ApplicationAddress.areaName" text="Area"/></label>
						<div class="col-sm-4">
							<form:input name="" class="form-control" id="bmAreaName" maxlength="50" type="text" value="" path="csmrInfo.address.csPostalAddressLine4" disabled="${command.dsgshortname ne 'MS'}"/>
						</div>
						<label for="" class="col-sm-2 control-label"><spring:message code="ApplicationAddress.pinCode" text="Pincode"/><span class="mand">*</span></label>
						<div class="col-sm-4">
							<form:input name="" class="form-control hasNumber" id="bmPinCode" maxlength="6" type="text" value="" path="csmrInfo.address.csPostalPinCode" disabled="${command.dsgshortname ne 'MS'}"/>
						</div>
					</div>
					<h4><spring:message code="water.editCommunicationDetails" text="Communication Details"/></h4>
					<div class="form-group">
						<label for="" class="col-sm-2 control-label"><spring:message code="applicantinfo.label.mobile" text="Mobile Number"/></label>
						<div class="col-sm-4">
							<form:input name="" class="form-control hasMobileNo"  maxlength="10" type="text" value="" path="csmrInfo.address.csPhoneNo" disabled="${command.dsgshortname ne 'MS'}"/>
						</div>
						<label for="" class="col-sm-2 control-label"><spring:message code="applicantinfo.label.phone" text="Phone"/></label>
						<div class="col-sm-4">
							<form:input name="" class="form-control hasMobileNo" type="text" maxlength="10" value="" path="csmrInfo.address.csPhoneNo2" disabled="${command.dsgshortname ne 'MS'}"/>
						</div>
					</div>
					<div class="form-group">
						<label for="" class="col-sm-2 control-label"><spring:message code="applicantinfo.label.alternateMob" text="Alternate Mobile Number"/></label>
						<div class="col-sm-4">
							<form:input name="" class="form-control hasMobileNo" id="mobileNo" type="text" maxlength="10" value="" path="csmrInfo.address.csAltMobNo" disabled="${command.dsgshortname ne 'MS'}"/>
						</div>
						<label for="" class="col-sm-2 control-label"><spring:message code="ApplicationForm.faxNumber" text="Fax Number"/></label>
						<div class="col-sm-4">
							<form:input name="" class="form-control hasNumber" maxlength="11" type="text" value="" path="csmrInfo.address.csFax" disabled="${command.dsgshortname ne 'MS'}"/>
						</div>
					</div>
					<div class="form-group">
						<label for="" class="col-sm-2 control-label"><spring:message code="applicantinfo.label.email" text="Email"/></label>
						<div class="col-sm-4">
							<form:input name="" class="form-control" type="text" value="" path="csmrInfo.address.csEmailId" disabled="${command.dsgshortname ne 'MS'}"/>
						</div>
					</div>
					
					<div class="form-group">
											<label class="col-sm-2 control-label required-control" for=""><spring:message code="water.meterCutOff.upload" /></label>
											<div class="col-sm-4">
												<apptags:formField fieldType="7" fieldPath="tbwtccnstatus.documentList[0].uploadedDocumentPath" labelCode="" currentCount="0" showFileNameHTMLId="true" fileSize="WORK_COMMON_MAX_SIZE"
													isMandatory="false" maxFileCount="CHECK_LIST_MAX_COUNT" folderName="0" validnFunction="ALL_UPLOAD_VALID_EXTENSION" />
											</div>
										</div>
					
						<div class="text-center">	
	<form:button type="button" class="btn btn-blue-2" onclick="saveOrUpdateConsumeDetail(this)" ><spring:message code="water.btn.submit"/></form:button>
			<input type="button" class="btn btn-danger"
							onclick="window.location.href='AdminHome.html'"
							value="<spring:message code="water.btn.cancel"/>" />
			</div>	
					</c:if>	
					</form:form>	
					</div>
				  </div>
				</div>
			</div>
			</div>
										