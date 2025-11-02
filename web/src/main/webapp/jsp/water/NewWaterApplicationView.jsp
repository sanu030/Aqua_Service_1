<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/file-upload.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/water/newWaterConnectionForm.js"></script>
<script type="text/javascript" src="js/water/newWaterDetails.js"></script>
<!-- Start Content here -->
<style>
.overflow-wrap {
	overflow-wrap: break-word;
}

#printapplication h2 {
	font-size: 1em;
	background: #dcdcdc;
	padding-left: 5px;
	font-weight: 600;
}
</style>

<script>
	function printAppliactionDiv(divName) {
		var printContents = document.getElementById(divName).innerHTML;
		var originalContents = document.body.innerHTML;
		document.body.innerHTML = printContents;
		window.print();
		document.body.innerHTML = originalContents;
	}
</script>
<div id="validationDiv">
	<!-- Start Content here -->
	<apptags:breadcrumb></apptags:breadcrumb>
	<div class="content">
		<div class="widget">

			<div class="widget-content padding">

				<form:form action="NewWaterConnectionForm.html" class="form-horizontal form" name="frmNewWaterFormViewApplication" id="frmNewWaterFormViewApplication">
					<jsp:include page="/jsp/tiles/validationerror.jsp" />
					<div id="printapplication">



						<h2>
							<spring:message code="applicantinfo.label.header" />
						</h2>
						<div class="clear"></div>
						<div class="form-group">
							<label class="col-sm-2 col-xs-2 control-label" for="applicantTitle"><spring:message code="applicantinfo.label.title" /></label>
							<c:set var="baseLookupCode" value="TTL" />
							<apptags:lookupField items="${command.getLevelData(baseLookupCode)}" path="applicantDetailDto.applicantTitle" cssClass="form-control col-xs-4" hasChildLookup="false" hasId="true" showAll="false" disabled="${disabled}" selectOptionLabelCode="applicantinfo.label.select" isMandatory="false" showOnlyLabel="true" />
							<label class="col-sm-2 col-xs-2 control-label " for="firstName"><spring:message code="applicantinfo.label.firstname" /></label>
							<div class="col-sm-4 col-xs-4 overflow-wrap">
								<span>${command.applicantDetailDto.applicantFirstName}</span>
							</div>
						</div>
						<div class="clear"></div>
						<div class="form-group">
							<label class="col-sm-2 col-xs-2 control-label" for="middleName"><spring:message code="applicantinfo.label.middlename" /></label>
							<div class="col-sm-4 col-xs-4 overflow-wrap">
								<span>${command.applicantDetailDto.applicantMiddleName}</span>
							</div>
							<label class="col-sm-2 col-xs-2 control-label " for="lastName"><spring:message code="applicantinfo.label.lastname" /></label>
							<div class="col-sm-4 col-xs-4 overflow-wrap">
								<span>${command.applicantDetailDto.applicantLastName}</span>
							</div>
						</div>
						<div class="clear"></div>
						<div class="form-group">
							<label class="col-sm-2 col-xs-2 control-label "><spring:message code="applicantinfo.label.mobile" /></label>
							<div class="col-sm-4 col-xs-4">
								<span>${command.applicantDetailDto.mobileNo}</span>
							</div>
							<label class="col-sm-2 col-xs-2 control-label"><spring:message code="applicantinfo.label.email" /></label>
							<div class="col-sm-4 col-xs-4 overflow-wrap">
								<span>${command.applicantDetailDto.emailId}</span>

							</div>

						</div>
						<div class="clear"></div>
						<div class="form-group">
							<label class="col-sm-2 col-xs-2 control-label "><spring:message code="address.line1" text="Address Line1" /></label>
							<div class="col-sm-4 col-xs-4 overflow-wrap">
								<span>${command.applicantDetailDto.areaName}</span>

							</div>
							<label class="col-sm-2 col-xs-2 control-label"><spring:message code="address.line2" text="Address Line2" /></label>
							<div class="col-sm-4 col-xs-4 overflow-wrap">
								<span>${command.applicantDetailDto.villageTownSub}</span>

							</div>
						</div>

						<div class="clear"></div>
						<div class="form-group">
							<label class="col-sm-2 col-xs-2 control-label"><spring:message code="address.line3" text="Address Line3" /></label>
							<div class="col-sm-4 col-xs-4 overflow-wrap">
								<span>${command.applicantDetailDto.roadName}</span>

							</div>



							<label class="col-sm-2 col-xs-2 control-label "><spring:message code="address.line1" text="Address Line4" /></label>
							<div class="col-sm-4 col-xs-4 overflow-wrap">
								<span>${command.applicantDetailDto.buildingName}</span>

							</div>

						</div>
						<div class="clear"></div>
						<div class="form-group">
							<label class="col-sm-2  col-xs-2 control-label "><spring:message code="applicantinfo.label.pincode" /></label>
							<div class="col-sm-4 col-xs-4">
								<span>${command.applicantDetailDto.pinCode}</span>

							</div>
						</div>
						<div class="clear"></div>
						<div class="form-group">
							<apptags:select labelCode="Ward" items="${command.location}" path="applicantDetailDto.dwzid1" isLookUpItem="true" selectOptionLabelCode="select" readOnlyLabel="true"></apptags:select>
						</div>
						<div class="clear"></div>

						<h2>
							<spring:message code="water.owner.details.buldingadd" />
						</h2>


						<div class="form-group">

							<label class="col-sm-2 col-xs-2 control-label" for="cbillingAreaName"><spring:message code="address.line1" text="Address Line1" /></label>
							<div class="col-sm-4 col-xs-4 overflow-wrap">
								<span>${command.applicantDetailDto.apmPostalAddress1}</span>

							</div>
							<label class="col-sm-2 col-xs-2 control-label" for="cbillingCityName"><spring:message code="address.line2" text="Address Line2" /></label>
							<div class="col-sm-4 col-xs-4 overflow-wrap">
								<span>${command.applicantDetailDto.apmPostalAddress2}</span>

							</div>
						</div>
						<div class="clear"></div>

						<div class="form-group">
							<label class="col-sm-2 col-xs-2 control-label" for="cbillingRoadName"><spring:message code="address.line3" text="Address Line3" /></label>
							<div class="col-sm-4 col-xs-4 overflow-wrap">
								<span>${command.applicantDetailDto.apmPostalAddress3}</span>

							</div>
							<label class="col-sm-2 col-xs-2 control-label" for="cbillingRoadName"><spring:message code="address.line3" text="Address Line4" /></label>
							<div class="col-sm-4 col-xs-4 overflow-wrap">
								<span>${command.applicantDetailDto.apmPostalAddress4}</span>

							</div>

						</div>


						<div class="clear"></div>

						<div class="form-group">


							<label class="col-sm-2 col-xs-2 control-label" for="cbillingPinCode"><spring:message code="water.pincode" /></label>
							<div class="col-sm-4 col-xs-4">
								<span>${command.applicantDetailDto.apaPostalPincode}</span>

							</div>

						</div>



						<div class="clear"></div>





						<h2>
							<spring:message code="water.connectiondetails" />
						</h2>
						<div class="form-group">


							<label class="col-sm-2 col-xs-2 control-label required-control" for="csCcnsize"><spring:message code="water.ConnectionSize" /></label>

							<c:set var="baseLookupCode" value="CSZ" />
							<apptags:lookupField items="${command.getLevelData(baseLookupCode)}" path="csmrInfo.csCcnSize" cssClass="form-control col-xs-4" hasChildLookup="false" hasId="true" showAll="false" selectOptionLabelCode="select" isMandatory="true" showOnlyLabel="true" />



							<apptags:lookupFieldSet baseLookupCode="CCG" hasId="true" showOnlyLabel="true" pathPrefix="csmrInfo.csCcnCategory" isMandatory="false" hasLookupAlphaNumericSort="true" hasSubLookupAlphaNumericSort="true" cssClass="form-control col-xs-4" />



						</div>

						<div class="clear"></div>

						<div class="form-group ">

							<apptags:lookupFieldSet baseLookupCode="TRF" hasId="true" showOnlyLabel="true" pathPrefix="csmrInfo.csTrmGroup" isMandatory="false" hasLookupAlphaNumericSort="true" hasSubLookupAlphaNumericSort="true" cssClass="form-control col-xs-4" />

							<label class="col-sm-2 control-label required-control" for="csCcnsize"><spring:message code="" text="Group Category" /></label>

							<c:set var="baseLookupCode" value="WGC" />
							<apptags:lookupField items="${command.getLevelData(baseLookupCode)}" path="csmrInfo.groupCategory" cssClass="form-control col-xs-4" hasChildLookup="false" hasId="true" showAll="false" showOnlyLabel="true" selectOptionLabelCode="select" isMandatory="false" />
						</div>




						<div class="clear"></div>


						<div class="form-group">
							<label class="col-sm-2 col-xs-2 control-label " for="billingPinCode"><spring:message code="prop.number" /></label>
							<div class="col-sm-4 col-xs-4">
								<span>${command.csmrInfo.pmPropNo}</span>
							</div>
							
							<label class="col-sm-2 col-xs-2 control-label" for="cbillingPinCode"><spring:message code="" text="Plumber No."/></label>
							<div class="col-sm-4 col-xs-4">
								<span>${command.csmrInfo.plumberNumber}</span>

							</div>

						</div>


						<div class="clear"></div>
<%-- 
						<c:set var="mobileNO" value=""></c:set>
						<c:set var="emailID" value=""></c:set>

						<div class="form-group">
							<label class="col-sm-2 col-xs-2 control-label"><spring:message code="water.plumber.details" /></label>
							<div class="col-sm-4 col-xs-4">
								<c:choose>
									<c:when test="${command.reqDTO.isULBRegisterd eq 'Y'}">
										<span><spring:message code="water.plumber.reg" /></span>
									</c:when>
									<c:otherwise>
										<span><spring:message code="water.plumber.notreg" /></span>
									</c:otherwise>
								</c:choose>

							</div>
							<label class="col-sm-2 col-xs-2 control-label" for="plumberName"><spring:message code="water.plumber.licno" /></label>
							<div class="col-sm-4 col-xs-4 overflow-wrap">
								<span> <c:forEach items="${command.plumberList}" var="plumber">
										<c:if test="${plumber.plumberId eq command.csmrInfo.plumId}">
											${plumber.plumberFullName}
												<c:set var="mobileNO" value="${plumber.plumContactNo}"></c:set>
											<c:set var="emailID" value="${plumber.emailId}"></c:set>
										</c:if>
									</c:forEach>
								</span>

							</div>

						</div>


						<div class="form-group">

							<label class="col-sm-2 control-label"><spring:message code="plum.contact" text="Plumber Contact No" /></label>
							<div class="col-sm-4 col-xs-4">
								<span> ${mobileNO}</span>
							</div>
							<label class="col-sm-2 control-label"><spring:message code="plum.email" text="Plumber Email Id" /></label>
							<div class="col-sm-4 col-xs-4">
								<span>${emailID} </span>
							</div>

						</div>



						<div class="clear"></div>

 --%>



					</div>







					<div class="text-center padding-top-10" id="divSubmit">

						<input type="button" class="btn btn-blue-2" onclick="printAppliactionDiv('printapplication')" value="<spring:message code="print.app"/>" />

					</div>






					<c:if test="${not empty command.documentList}">
						<fieldset class="fieldRound">
							<div class="overflow">
								<div class="table-responsive">
									<table class="table table-hover table-bordered table-striped">
										<tbody>
											<tr>
												<th><label class="tbold"><spring:message code="water.serialNo" text="Sr No" /></label></th>
												<th><label class="tbold"><spring:message code="water.docName" text="Document Name" /></label></th>
												<th><label class="tbold"><spring:message code="water.download" /></label></th>
											</tr>

											<c:forEach items="${command.documentList}" var="lookUp" varStatus="lk">
												<tr>
													<td><label>${lookUp.clmSrNo}</label></td>
													<c:choose>
														<c:when test="${userSession.getCurrent().getLanguageId() eq 1}">
															<td><label>${lookUp.clmDescEngl}</label></td>
														</c:when>
														<c:otherwise>
															<td><label>${lookUp.clmDesc}</label></td>
														</c:otherwise>
													</c:choose>
													<td><c:set var="links" value="${fn:substringBefore(lookUp.attPath, lookUp.attFname)}" /> <apptags:filedownload filename="${lookUp.attFname}" filePath="${links}" dmsDocId="${lookUp.dmsDocId}" actionUrl="NewWaterConnectionForm.html?previewDownload"></apptags:filedownload></td>
												</tr>
											</c:forEach>
										</tbody>
									</table>
								</div>
							</div>
						</fieldset>




					</c:if>

				</form:form>

			</div>
		</div>
	</div>
</div>
