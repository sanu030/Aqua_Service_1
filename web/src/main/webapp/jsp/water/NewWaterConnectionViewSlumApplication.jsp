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
<script type="text/javascript" src="js/water/newWaterConnectionSlumForm.js"></script>
<script type="text/javascript" src="js/water/newWaterDetails.js"></script>
<!-- Start Content here -->
<style>

.overflow-wrap{
		 overflow-wrap: break-word;
	}

#printapplication h2{    
	font-size: 1em;
    background: #dcdcdc;
    padding-left: 5px;
    font-weight: 600;
 }
</style>

<script>

function printAppliactionDiv(divName){
	var printContents = document.getElementById(divName).innerHTML;
	var originalContents = document.body.innerHTML;
	document.body.innerHTML = printContents;
	window.print();
	document.body.innerHTML = originalContents;
}
</script>
<div id="validationDiv">
	<!-- Start Content here -->
	<apptags:breadcrumb ></apptags:breadcrumb>
	<div class="content">
		<div class="widget">
			
			<div class="widget-content padding">
				
				<form:form action="NewWaterConnectionFormSlum.html"
					class="form-horizontal form" name="frmNewWaterFormViewApplicationSlum"
					id="frmNewWaterFormViewApplicationSlum">
					<jsp:include page="/jsp/tiles/validationerror.jsp" />
		<div id="printapplication">		
				
				
					
					<h2><spring:message code="applicantinfo.label.header"/></h2>
<div class="clear"></div>
<div class="form-group">
		<label class="col-sm-2 col-xs-2 control-label" for="applicantTitle"><spring:message code="applicantinfo.label.title"/></label>
		<c:set var="baseLookupCode" value="TTL" />
		<apptags:lookupField items="${command.getLevelData(baseLookupCode)}"
			path="applicantDetailDto.applicantTitle" cssClass="form-control col-xs-4"
			hasChildLookup="false" hasId="true" showAll="false" disabled="${disabled}"
			selectOptionLabelCode="applicantinfo.label.select"  isMandatory="false" showOnlyLabel="true" />
		<label class="col-sm-2 col-xs-2 control-label " for="firstName"><spring:message code="applicantinfo.label.firstname"/></label>
		<div class="col-sm-4 col-xs-4 overflow-wrap">
		<span>${command.applicantDetailDto.applicantFirstName}</span>
		</div>
	</div>
	<div class="clear"></div>
	<div class="form-group">
		<label class="col-sm-2 col-xs-2 control-label" for="middleName"><spring:message code="applicantinfo.label.middlename"/></label>
		<div class="col-sm-4 col-xs-4 overflow-wrap">
		<span>${command.applicantDetailDto.applicantMiddleName}</span>
		</div>
		<label class="col-sm-2 col-xs-2 control-label " for="lastName"><spring:message code="applicantinfo.label.lastname"/></label>
		<div class="col-sm-4 col-xs-4 overflow-wrap">
		<span>${command.applicantDetailDto.applicantLastName}</span>
		</div>
	</div>
	<div class="clear"></div>
	<div class="form-group">
	<label class="col-sm-2 col-xs-2 control-label" for="nalCommitee"><spring:message code="applicantinfo.label.nalCommitee"/></label>
		<div class="col-sm-4 col-xs-4 overflow-wrap">
		<span>${command.csmrInfo.nameOfCommiteeNal}</span>
		</div>
	</div>
	<div class="clear"></div>
	<div class="form-group">
		<%-- <label class="col-sm-2 control-label required-control"><spring:message code="applicantinfo.label.gender"/></label>
			<c:set var="baseLookupCode" value="GEN" />
		<apptags:lookupField items="${command.getLevelData(baseLookupCode)}"
			path="applicantDetailDto.gender" cssClass="form-control"
			hasChildLookup="false" hasId="true" showAll="false" disabled="${disabled}"
			selectOptionLabelCode="applicantinfo.label.select" isMandatory="true" /> --%>
			<label class="col-sm-2 col-xs-2 control-label "><spring:message code="applicantinfo.label.mobile"/></label>
		<div class="col-sm-4 col-xs-4">
		<span>${command.applicantDetailDto.mobileNo}</span>
		</div>
		<label class="col-sm-2 col-xs-2 control-label"><spring:message code="applicantinfo.label.email"/></label>
		<div class="col-sm-4 col-xs-4 overflow-wrap">
		<span>${command.applicantDetailDto.emailId}</span>
		
		</div>
		
	</div>
	<div class="clear"></div>
	<div class="form-group">
		<label class="col-sm-2 col-xs-2 control-label "><spring:message code="address.line1" text="Address Line1"/></label>
		<div class="col-sm-4 col-xs-4 overflow-wrap">
			<span>${command.applicantDetailDto.areaName}</span>
			
		</div>
		<label class="col-sm-2 col-xs-2 control-label"><spring:message code="address.line2" text="Address Line2"/></label>
		<div class="col-sm-4 col-xs-4 overflow-wrap">
		<span>${command.applicantDetailDto.villageTownSub}</span>
		
		</div>
	</div>
	
	<div class="clear"></div>
	<div class="form-group">
		<label class="col-sm-2 col-xs-2 control-label"><spring:message code="address.line3" text="Address Line3"/></label>
		<div class="col-sm-4 col-xs-4 overflow-wrap">
		<span>${command.applicantDetailDto.roadName}</span>
		
		</div>
		
		
		
		<label class="col-sm-2 col-xs-2 control-label "><spring:message code="address.line1" text="Address Line4"/></label>
		<div class="col-sm-4 col-xs-4 overflow-wrap">
			<span>${command.applicantDetailDto.buildingName}</span>
			
		</div>
		
	</div>
	<div class="clear"></div>
	<div class="form-group">
		<label class="col-sm-2  col-xs-2 control-label "><spring:message code="applicantinfo.label.pincode"/></label>
		<div class="col-sm-4 col-xs-4">
		<span>${command.applicantDetailDto.pinCode}</span>
		
		</div>
	</div>
	<div class="clear"></div>
	<div class="form-group">
		<label class="col-sm-2 col-xs-2 control-label"><spring:message code="applicantinfo.label.aadhaar"/></label>
		<div class="col-sm-4 col-xs-4">
		<span>${command.applicantDetailDto.aadharNo}</span>
			
		</div>
		<apptags:select labelCode="Ward" items="${command.location}" path="applicantDetailDto.dwzid1" isLookUpItem="true" selectOptionLabelCode="select" readOnlyLabel="true"></apptags:select>
	</div>
	<div class="clear"></div>
	<%-- <div class="form-group">
		<apptags:lookupFieldSet baseLookupCode="WWZ" hasId="true"
			showOnlyLabel="true" pathPrefix="applicantDetailDto.dwzid"
			isMandatory="false" hasLookupAlphaNumericSort="true"
			hasSubLookupAlphaNumericSort="true" disabled="${disabled}"
			cssClass="form-control col-xs-4"/>
			
			
	</div>
	<div class="clear"></div> --%>

	<%-- <div class="form-group">
		<label class="col-sm-2 col-xs-2 control-label "><spring:message code="applicantinfo.label.bplno"/></label>
		<div class="col-sm-4 col-xs-4">
<span>${command.applicantDetailDto.bplNo}</span>
		
		</div>
	</div> --%>
	<div class="clear"></div>
	
	
	
						
	<h2> <spring:message code="water.owner.details.consumerAddress" text="Consumer Details"/></h2>
	
	
									
										<div class="form-group">
											
											<label class="col-sm-2 col-xs-2 control-label"
												for="cbillingAreaName"><spring:message
													code="address.line1" text="Address Line1"/></label>
											<div class="col-sm-4 col-xs-4 overflow-wrap">
											<span>${command.csmrInfo.address.csAddressLine1}</span>
											
											</div>
											<label class="col-sm-2 col-xs-2 control-label"
												for="cbillingCityName"><spring:message
													code="address.line2" text="Address Line2"/></label>
											<div class="col-sm-4 col-xs-4 overflow-wrap">
											<span>${command.csmrInfo.address.csAddressLine2}</span>
											
											</div>
										</div>
							<div class="clear"></div>

										<div class="form-group">
										<label class="col-sm-2 col-xs-2 control-label" for="cbillingRoadName"><spring:message
													code="address.line3" text="Address Line3"/></label>
											<div class="col-sm-4 col-xs-4 overflow-wrap">
											<span>${command.csmrInfo.address.csAddressLine3}</span>
											
											</div>
										<label class="col-sm-2 col-xs-2 control-label" for="cbillingRoadName"><spring:message
													code="address.line3" text="Address Line4"/></label>
											<div class="col-sm-4 col-xs-4 overflow-wrap">
											<span>${command.csmrInfo.address.csAddressLine4}</span>
											
											</div>

										</div>
										
										
										<div class="clear"></div>

										<div class="form-group">
										
											
											<label class="col-sm-2 col-xs-2 control-label"
												for="cbillingPinCode"><spring:message
													code="water.pincode" /></label>
											<div class="col-sm-4 col-xs-4">
											<span>${command.csmrInfo.address.csPinCode}</span>
											
											</div>

										</div>
										
										
									
											<div class="clear"></div>
								
				<h2><spring:message code="water.owner.details.buldingadd"/></h2>		
					
								
									
										<div class="form-group">
											
											<label class="col-sm-2 col-xs-2 control-label"
												for="billingAreaName"><spring:message
													code="address.line1" text="Address Line1"/></label>
											<div class="col-sm-4 col-xs-4 overflow-wrap">
											<span>${command.csmrInfo.address.csPostalAddressLine1}</span>
											
											</div>
												<label class="col-sm-2 col-xs-2 control-label"
												for="billingCityName"><spring:message
													code="address.line2" text="Address Line2"/></label>
											<div class="col-sm-4 col-xs-4 overflow-wrap">
											<span>${command.csmrInfo.address.csPostalAddressLine2}</span>
												
											</div>
										</div>

<div class="clear"></div>
										<div class="form-group">
										
											<label class="col-sm-2 col-xs-2 control-label" for="billingRoadName"><spring:message
													code="address.line3" text="Address Line3"/></label>
											<div class="col-sm-4 col-xs-4 overflow-wrap">
											<span>${command.csmrInfo.address.csPostalAddressLine3}</span>
												
											</div>
											<label class="col-sm-2 col-xs-2 control-label"
												for="billingPinCode"><spring:message
													code="" text="Address Line4"/></label>
											<div class="col-sm-4 col-xs-4 overflow-wrap">
											<span>${command.csmrInfo.address.csPostalAddressLine4}</span>
												
											</div>

										</div>
										<div class="clear"></div>
										<div class="form-group">
											<label class="col-sm-2 control-label required-control"
												for="cbillingPinCode"><spring:message
													code="water.pincode" /></label>
													<div class="col-sm-4 col-xs-4">
											<span>${command.csmrInfo.address.csPostalPinCode}</span>
												
											</div>

										</div>
			
				<div class="clear"></div>
				
				
				<h2> <spring:message code="water.additionalOwner" />
											</h2>
				
									<div class="table-responsive">
										<table class="table table-bordered" id="tbl1">
											<tr>
												<th><spring:message code="water.title" /> <span
													class="mand">*</span></th>
												<th><spring:message code="water.owner.details.fname" />
													<span class="mand">*</span></th>
												<th><spring:message code="water.owner.details.mname" /></th>
												<th><spring:message code="water.owner.details.lname" />
													<span class="mand">*</span></th>
												<th><spring:message code=""
														text="Eligibility" /> <span class="mand">*</span></th>
												<th><spring:message code=""
														text="Eligibility Doc No." /></th>
												<th><spring:message code=""
														text="Address Proof" /> <span class="mand">*</span></th>
												<th><spring:message code="water.owner.details.uid"
														text="Address Proof Doc No." /></th>
											</tr>
											
													<c:forEach items="${command.csmrInfo.ownerList}"
														var="details" varStatus="status">
														<tr id="tr${status.count-1}" class="ownerClass">
															<td><c:set var="baseLookupCode" value="TTL" /> <form:select
																	path="csmrInfo.ownerList[${status.count-1}].ownerTitle"
																	class="form-control" id="ownerTitle${status.count-1}" disabled="true">
																	<form:option value="">
																		<spring:message code="water.sel.title" />
																	</form:option>
																	<c:forEach
																		items="${command.getLevelData(baseLookupCode)}"
																		var="lookUp">
																		<form:option value="${lookUp.lookUpId}"
																			code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
																	</c:forEach>
																</form:select></td>
															<td><form:input name="" type="text"
																	class="form-control hasNameClass hasNoSpace"
																	path="csmrInfo.ownerList[${status.count-1}].ownerFirstName"
																	id="ownerFName${status.count-1}" readonly="true"></form:input></td>
															<td><form:input name="" type="text"
																	class="form-control hasNameClass hasNoSpace"
																	path="csmrInfo.ownerList[${status.count-1}].ownerMiddleName"
																	id="ownerMName${status.count-1}" readonly="true"></form:input></td>
															<td><form:input name="" type="text"
																	class="form-control hasNameClass hasNoSpace"
																	path="csmrInfo.ownerList[${status.count-1}].ownerLastName"
																	id="ownerLName${status.count-1}" readonly="true"></form:input></td>
															<td><c:set var="baseLookupCode" value="DOC" /> <form:select
																	path="csmrInfo.ownerList[${status.count-1}].caoEligible"
																	class="form-control" id="caoEligible${status.count-1}" disabled="true">
																	<form:option value="">
																		<spring:message code="" text="select"/>
																	</form:option>
																	<c:forEach
																		items="${command.getLevelData(baseLookupCode)}"
																		var="lookUp">
																		<form:option value="${lookUp.lookUpId}"
																			code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
																	</c:forEach>
																</form:select></td>
															<td><form:input name="" type="text"
																	class="form-control"
																	path="csmrInfo.ownerList[${status.count-1}].caoEligibleDoc"
																	id="caoEligibleDoc${status.count-1}" readonly="true"></form:input></td>
																	
															<td><c:set var="baseLookupCode" value="ADD" /> <form:select
																	path="csmrInfo.ownerList[${status.count-1}].caoAddEligible"
																	class="form-control" id="caoAddEligible${status.count-1}" disabled="true">
																	<form:option value="">
																		<spring:message code="" text="select"/>
																	</form:option>
																	<c:forEach
																		items="${command.getLevelData(baseLookupCode)}"
																		var="lookUp">
																		<form:option value="${lookUp.lookUpId}"
																			code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
																	</c:forEach>
																</form:select></td>
															<td><form:input name="" type="text"
																	class="form-control"
																	path="csmrInfo.ownerList[${status.count-1}].caoAddEligibleDoc"
																	id="caoAddEligibleDoc${status.count-1}" readonly="true"></form:input></td>		
														</tr>
													</c:forEach>
											
										</table>
									</div>
								
				
				
				<div class="clear"></div>
				
							
					<h2> <spring:message code="water.connectiondetails" />
											</h2>
										<div class="form-group">
									
						
											<label class="col-sm-2 col-xs-2 control-label required-control"
											for="csCcnsize"><spring:message
												code="water.ConnectionSize" /></label>

										<c:set var="baseLookupCode" value="CSZ" />
										<apptags:lookupField
											items="${command.getLevelData(baseLookupCode)}"
											path="csmrInfo.csCcnSize" cssClass="form-control col-xs-4"
											hasChildLookup="false" hasId="true" showAll="false"
											selectOptionLabelCode="select" isMandatory="true" showOnlyLabel="true"/>
										
													

						<apptags:lookupFieldSet baseLookupCode="CCG" hasId="true"
											showOnlyLabel="true" pathPrefix="csmrInfo.csCcnCategory"
											isMandatory="false" hasLookupAlphaNumericSort="true"
											hasSubLookupAlphaNumericSort="true" cssClass="form-control col-xs-4" />
						
						
					<%-- 	<label class="col-sm-2 control-label required-control"
											for="csCcnsize"><spring:message
												code="" text="Type of connection"/></label>

										<c:set var="baseLookupCode" value="WTC" />
										<apptags:lookupField
											items="${command.getLevelData(baseLookupCode)}"
											path="csmrInfo.csCcncategory1" cssClass="form-control changeParameterClass"
											hasChildLookup="false" hasId="true" showAll="false"
											selectOptionLabelCode="select" isMandatory="true" showOnlyLabel="true"/> --%>
						
					</div>
					
					<div class="clear"></div>
					
						<div class="form-group ">

										<apptags:lookupFieldSet baseLookupCode="TRF" hasId="true"
											showOnlyLabel="true" pathPrefix="csmrInfo.csTrmGroup"
											isMandatory="false" hasLookupAlphaNumericSort="true"
											hasSubLookupAlphaNumericSort="true" cssClass="form-control col-xs-4" />

						<label class="col-sm-2 control-label required-control"
											for="csCcnsize"><spring:message
												code="" text="Group Category"/></label>

										<c:set var="baseLookupCode" value="WGC" />
										<apptags:lookupField
											items="${command.getLevelData(baseLookupCode)}"
											path="csmrInfo.groupCategory" cssClass="form-control col-xs-4"
											hasChildLookup="false" hasId="true" showAll="false" showOnlyLabel="true"
											selectOptionLabelCode="select" isMandatory="false" />
									</div>
									
									
								
					
					<div class="clear"></div>
								
									<c:if test="${command.reqDTO.consumerType eq 'NR'}">
										<div class="form-group" >
						  <label class="col-sm-8 control-label padding-top-0" ><spring:message code="" text="If Certificate under section 394 of MMC act is issued "/></label>
				
				<div class="col-sm-4">
				<label for="Yes" class="radio-inline">	
				<form:radiobutton class="section"  path="csmrInfo.csReason" value="Y"  id="Yes" disabled="true"/>
				<spring:message code="" text="Yes"></spring:message></label>
				<label for="No" class="radio-inline">
				<form:radiobutton class="section" path="csmrInfo.csReason" value="N"  id="No" disabled="true"/>
				<spring:message code="" text="No"></spring:message></label>
				</div> 
									</div>
									<div class="clear"></div>
									</c:if>
								
								
									<c:set var="mobileNO" value=""></c:set>
									<c:set var="emailID" value=""></c:set>
										<div class="form-group">
										<label class="col-sm-2 col-xs-2 control-label"><spring:message
												code="water.plumber.details" /></label>
										<div class="col-sm-4 col-xs-4">
											<c:choose>
											<c:when test="${command.reqDTO.isULBRegisterd eq 'Y'}">
											<span><spring:message code="water.plumber.reg"/></span>
											</c:when>
											<c:otherwise>
											<span><spring:message code="water.plumber.notreg"/></span>
											</c:otherwise>
											</c:choose>
										
										</div>
										
								<label class="col-sm-2 col-xs-2 control-label" for="plumberName"><spring:message
												code="water.plumber.licno" /></label>
										<div class="col-sm-4 col-xs-4 overflow-wrap">
										<span>
											<c:forEach items="${command.plumberList}" var="plumber">
											<c:if test="${plumber.plumberId eq command.csmrInfo.plumId}">
											${plumber.plumberFullName}
												<c:set var="mobileNO" value="${plumber.plumContactNo}"></c:set>
									<c:set var="emailID" value="${plumber.emailId}"></c:set>
											</c:if>
											</c:forEach>
										</span>
											
										</div>

									</div>
									<div class="clear"></div>
										
										<div class="form-group" >  

						<label class="col-sm-2 control-label"><spring:message
								code="plum.contact" text="Plumber Contact No"/></label>
						<div class="col-sm-4 col-xs-4">
									<span> ${mobileNO}</span>
									</div>
									<label class="col-sm-2 control-label"><spring:message
								code="plum.email" text="Plumber Email Id"/></label>
						<div class="col-sm-4 col-xs-4">
										<span>${emailID} </span>
									</div>
									
									</div>
									
									<div class="clear"></div>
									
						</div>			
					 <c:if test="${command.scrutinyFlag ne 'Y'}">
								
					 <c:if test="${not empty command.checkListForPreview}">	
					 <h4>
									 <spring:message
											code="uploade.doc"/>
								</h4>
							<fieldset class="fieldRound">
								<div class="overflow">
									<div class="table-responsive">
										<table class="table table-hover table-bordered table-striped">
											<tbody>
												<tr>
													<th><label class="tbold"><spring:message
																code="water.serialNo" text="Sr No" /></label></th>
													<th><label class="tbold"><spring:message
																code="water.docName" text="Document Name" /></label></th>
												     <th><label class="tbold"><spring:message
																code="water.download"/></label></th>
												</tr>
  												<c:set var="search" value="\\" /> 
												<c:set var="replace" value="\\\\" /> 
												<c:forEach items="${command.checkListForPreview}" var="lookUp"
													varStatus="lk">
													<tr>
														<td><label>${lk.count}</label></td>
														<c:choose>
															<c:when
																test="${userSession.getCurrent().getLanguageId() eq 1}">
																<td><label>${lookUp.doc_DESC_ENGL}</label></td>
															</c:when>
															<c:otherwise>
																<td><label>${lookUp.doc_DESC_Mar}</label></td>
															</c:otherwise>
														</c:choose>
														  <td>														
														 <c:set var="path" value="${fn:replace(lookUp.uploadedDocumentPath,search,replace)}" />
													 <c:set var="links" value="${fn:substringAfter(path, 'tempfiles')}" />
													 <a href="javascript:void(0);" onClick="window.open('${links}'.substring(1))"> <i class="fa fa-download"></i>${lookUp.documentName}</a>
													<%-- <apptags:filedownload filename="${lookUp.documentName}" filePath="${links}"  actionUrl="NewWaterConnectionForm.html?previewDownload"></apptags:filedownload> --%>
					                                    </td>
													</tr>
												</c:forEach>
											</tbody>
										</table>
									</div>
								</div>
							</fieldset>
					 </c:if> 
					 				
				
									<form:hidden path="free" id="free" />
									<div id="payment">
										<c:if test="${command.free eq 'N'}">
											<jsp:include page="/jsp/cfc/Challan/offlinePay.jsp" />
											<div class="form-group margin-top-10">
												<label class="col-sm-2 control-label"> <spring:message
														code="water.field.name.amounttopay" />
												</label>
												<div class="col-sm-4">
													<input type="text" class="form-control"
														value="${command.offlineDTO.amountToShow}" maxlength="12"  readonly="readonly"/> <a
														class="fancybox fancybox.ajax text-small text-info"
														href="NewWaterConnectionForm.html?showChargeDetails">
														<spring:message code="water.field.name.amounttopay" /> <i
														class="fa fa-question-circle "></i>
													</a>
												</div>
											</div>
										</c:if>
									</div>
									
									
						<%-- <p><spring:message code="Note.selfdeclaration.newwater" /></p>			
									
									
					<div class="form-group padding-top-10">
            	<div class="col-sm-12">
					<label class="checkbox-inline"><input name="" type="checkbox" value="Y" id="accept" > <strong><spring:message code="accept.termCondition" /></strong></label>
                </div>
            </div> 
            --%>
					
					
					
					<div class="text-center padding-top-10" id="divSubmit">
						<button type="button" class="btn btn-success btn-submit"
							onclick="saveWaterForm(this)" id="submit">
							<spring:message code="water.btn.submit" />
						</button>
						
							<input type="button" class="btn btn-warning"
							onclick="editApplicationForm(this)"
							value="<spring:message code="edit.app"/>" />
							
							<input type="button" class="btn btn-blue-2"
							onclick="printAppliactionDiv('printapplication')"
							value="<spring:message code="print.app"/>" />
						
						<input type="button" class="btn btn-danger"
							onclick="window.location.href='AdminHome.html'"
							value="<spring:message code="water.btn.cancel"/>" />
							
					</div>
					
					</c:if>
					
					
					
					
					 <c:if test="${command.scrutinyFlag eq 'Y'}">
					  <c:if test="${not empty command.documentList}">	
							<fieldset class="fieldRound">
								<div class="overflow">
									<div class="table-responsive">
										<table class="table table-hover table-bordered table-striped">
											<tbody>
												<tr>
													<th><label class="tbold"><spring:message
																code="water.serialNo" text="Sr No" /></label></th>
													<th><label class="tbold"><spring:message
																code="water.docName" text="Document Name" /></label></th>
												     <th><label class="tbold"><spring:message
																code="water.download"/></label></th>
												</tr>

												<c:forEach items="${command.documentList}" var="lookUp"
													varStatus="lk">
													<tr>
														<td><label>${lookUp.clmSrNo}</label></td>
														<c:choose>
															<c:when
																test="${userSession.getCurrent().getLanguageId() eq 1}">
																<td><label>${lookUp.clmDescEngl}</label></td>
															</c:when>
															<c:otherwise>
																<td><label>${lookUp.clmDesc}</label></td>
															</c:otherwise>
														</c:choose>
														  <td>
														  <c:set var="links" value="${fn:substringBefore(lookUp.attPath, lookUp.attFname)}" />
													<apptags:filedownload filename="${lookUp.attFname}" filePath="${lookUp.attPath}" dmsDocId="${lookUp.dmsDocId}" actionUrl="NewWaterConnectionForm.html?Download"></apptags:filedownload>
					                                    </td>
													</tr>
												</c:forEach>
											</tbody>
										</table>
									</div>
								</div>
							</fieldset>
					 </c:if> 
					 
					 
					 
						<div class="text-center padding-top-10">
								<input type="button" class="btn btn-danger"
							onclick="editApplicationForm(this)"
							value="<spring:message code="edit.app"/>" />						  
						 </div>
					
					
				</c:if>
					
				</form:form>
				 <c:if test="${command.scrutinyFlag eq 'Y'}">
				<div id="scrutinyDiv">
					<jsp:include page="/jsp/cfc/sGrid/scrutinyButtonTemplet.jsp"></jsp:include>
                    </div>
                    </c:if>
			</div>
		</div>
	</div>
</div>
