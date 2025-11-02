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
 <div class="content">
			<div class="widget">
				<div class="widget-header">
				<h2><spring:message code="water.plumberLicense.headerPlumLicense"/></h2>
					 <div class="additional-btn">
						<a href="#" data-toggle="tooltip" data-original-title="Help"><strong class="fa fa-question-circle fa-lg"></strong><span class="hide"><spring:message code="water.Help"/></span></a>
					</div> 
				</div>
					<div class="widget-content padding">
					<div class="mand-label clearfix">
						<span><spring:message code="water.fieldwith"/><i class="text-red-1">*</i><spring:message code="water.ismandtry"/> 
						</span>
					</div>
					</div>
					<div>
					<form:form action="PLumberRenewalAuth.html" method="post"
				class="form-horizontal" name="licRenewal"
				id="licRenewal">
				<jsp:include page="/jsp/tiles/validationerror.jsp" />
						<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv"></div>
				<div class="panel-group accordion-toggle" id="accordion_single_collapse">
				
				<jsp:include page="/jsp/water/AuthorisationPlumberApplicationDetail.jsp"></jsp:include>
				<div class="form-group">
		<label class="col-sm-2 control-label required-control" for="applicantTitle"> Application Number </label>
		<div class="col-sm-4">
		<form:input name="" type="text" class="form-control"
				path="plumDto.applicationId" id="title" readonly="true" data-rule-required="true"></form:input>
				</div>
		<label class="col-sm-2 control-label required-control" for="firstName">Application Apply Date</label>
		<div class="col-sm-4">
			<form:input name="" type="text" class="form-control"
				path="plumDto.plumAppDate" id="firstName" readonly="true" data-rule-required="true"></form:input>
		</div>
	</div>
			           
		 <div class="panel panel-default">
 		  	<div class="panel-heading"><h4 class="panel-title"><a data-toggle="collapse" class="collapsed" data-parent="#accordion_single_collapse" href="#child-level"><spring:message code="water.plumberLicense.academicProfessionDetails"/></a></h4></div>
 		 	<div id="child-level" class="panel-collapse collapse">
 			<div class="panel-body">
					
 				 <c:set var="d" value="0" scope="page" />
				 <c:set var="e" value="0" scope="page" />
			 <div class="table-responsive" id="academicId">
					
					<table class="table table-bordered table-striped" id="academicTableId">
						<tr>
							<th><spring:message code="water.serialNo"/></th>
							<th><spring:message code="water.plumberLicense.qualificationGained"/><span
													class="mand">*</span></th>
							<th><spring:message code="water.plumberLicense.instituteName"/><span
													class="mand">*</span></th>
							<th><spring:message code="water.plumberLicense.instituteAddress"/><span
													class="mand">*</span></th>
							<th><spring:message code="water.plumberLicense.University"/><span
													class="mand">*</span></th>
							<th><spring:message code="water.plumberLicense.yearOfPassing"/><span
							class="mand">*</span></th>
							 
							 
						</tr>
						
					<c:choose>
						<c:when test="${empty command.plumberQualificationDTOList}">
						<tr class="academicAppendable">
						
							<td id="academicSrNoId${d}">${d + 1}</td>
						 <td> <form:input path="plumDto.plumberQualificationDTOList[${d}].plumQualification" name="" class="form-control" id="instituteAddrsId${d}" value="" readonly="true" data-rule-required="true"/></td>
							<td><form:input path="plumDto.plumberQualificationDTOList[${d}].plumCollegeName" name="" class="form-control" id="instituteNameId${d}" value="" data-rule-required="true" readonly="true"/></td>
							<td><form:input path="plumDto.plumberQualificationDTOList[${d}].plumCollegeAddress" name="" class="form-control" id="instituteAddrsId${d}" value="" data-rule-required="true" readonly="true"/></td>
							<td><form:input path="plumDto.plumberQualificationDTOList[${d}].plumUniversityName" name=""  class="form-control hasNumber " id="plumUniversityName${d}" value=""  maxlength="2" data-rule-required="true" readonly="true"/></td>
							<td><form:input path="plumDto.plumberQualificationDTOList[${d}].plumPassYear" name=""  class="form-control hasNumber" id="passYearId${d}" value="" placeholder="YYYY" maxlength="4" data-rule-required="true" readonly="true"/></td>
							
						</tr>
						</c:when>
						<c:otherwise>
						<tr class="academicAppendable">
						
							<td id="academicSrNoId${d}">${d + 1}</td>
							 <td> <form:input path="plumDto.plumberQualificationDTOList[${d}].plumQualification" name="" class="form-control" id="instituteAddrsId${d}" value="" readonly="true" data-rule-required="true"/></td>
							<td><form:input path="plumDto.plumberQualificationDTOList[${d}].plumCollegeName" name="" class="form-control" id="instituteNameId${d}" value="" readonly="true"/></td>
							<td><form:input path="plumDto.plumberQualificationDTOList[${d}].plumCollegeAddress" name="" class="form-control" id="instituteAddrsId${d}" value="" readonly="true"/></td>
							<td><form:input path="plumDto.plumberQualificationDTOList[${d}].plumUniversityName" name=""  class="form-control" id="plumUniversityName${d}" value=""    data-rule-required="true" readonly="true"/></td>
							<td><form:input path="plumDto.plumberQualificationDTOList[${d}].plumPassYear" name=""  class="form-control hasNumber" id="passYearId${d}" value="" placeholder="YYYY" maxlength="4" data-rule-required="true" readonly="true"/></td>
						</tr>
						<c:set var="d" value="${d + 1}" scope="page" />
					 
						</c:otherwise>
						</c:choose>
					</table>
				</div>
				</div>
				</div>
				</div>
				
			<div class="panel panel-default">
 		  	<div class="panel-heading"><h4 class="panel-title"><a data-toggle="collapse" class="collapsed" data-parent="#accordion_single_collapse" href="#child-level1"><spring:message code="water.plumberLicense.licenseDetails"/></a></h4></div>
 		 	<div id="child-level1" class="panel-collapse collapse">
 			<div class="panel-body">
			 <div class="table-responsive" id="licenseId">
			 <table class="table table-bordered table-striped" id="licenseDetTableId">
			 <tr>
			 <th><spring:message code="water.plum.licno"/></th> 
			 <th><spring:message code="water.plum.validFrom"/></th>
			 <th><spring:message code="water.plum.validTo"/></th>
			 </tr>
			 <tr class="licenseInfo">
			 <td> <form:input path="plumDto.plumberLicenceNo" name="" class="form-control" id="licNo" value="" readonly="true" data-rule-required="true"/></td>
			 <td> <form:input path="plumDto.plumLicFromDate" name="" class="form-control" id="validFrom" value="" readonly="true" data-rule-required="true"/></td>
			 <td> <form:input path="plumDto.plumLicToDate" name="" class="form-control" id="validTo" value="" readonly="true" data-rule-required="true"/></td>
			 </tr>
			 </table>
			 </div>
			 </div>
			 </div>
			 </div>
			 			<%-- <c:if test="${not empty command.documentList}">	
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
												 	<apptags:filedownload filename="${lookUp.attFname}" filePath="${lookUp.attPath}" dmsDocId="${lookUp.dmsDocId}" actionUrl="PlumberLicenseForm.html?Download"></apptags:filedownload>
					                                    </td>
													</tr>
												</c:forEach>
											</tbody>
										</table>
									</div>
								</div>
							</fieldset>
					 </c:if>  --%>
					  <c:if test="${command.eventName ne 'Plumber Renewal Leve4'}">
					 <c:if test="${not empty command.plumDto.uploadedDocumentList}">
						<div class="panel panel-default">
						<div class="panel-heading">
							<h4 class="panel-title">
								<a data-toggle="collapse" class="collapsed" data-parent="#accordion_single_collapse" href="#child-level2"><spring:message code="" text="CheckList Uploaded Documents"></spring:message></a>
							</h4>
						</div>
					<div id="child-level2" class="panel-collapse collapse">	
					<div class="panel-body">
					
						<fieldset class="fieldRound">
							<div class="overflow">
								<div class="table-responsive">
									<table class="table table-hover table-bordered table-striped">
										<tbody>
											<tr>
												<th><label class="tbold"><spring:message code="label.checklist.docname" text="Document Name" /></label></th>
												<th><label class="tbold"><spring:message code="" text="View Documents" /></label></th>
											</tr>
											
											<c:forEach items="${command.plumDto.uploadedDocumentList}" var="lookUp" varStatus="lk">
												<tr>
													<td align="center"><label>${lookUp.clmDescEngl}</label></td>
													<td align="center">
														<div id="docs_${lk}" class="">
															<apptags:filedownload filename="${lookUp.attFname}" filePath="${lookUp.attPath}" dmsDocId="${lookUp.dmsDocId}" actionUrl="PlumberLicenseAuth.html?Download"></apptags:filedownload>
														</div>
													</td>
												</tr>
											</c:forEach>
										</tbody>
									</table>
								</div>
							</div>
						</fieldset>
					</div>
					</div>
					</div>
					</c:if>
					</c:if>
					 <div class="form-group">
						<label class="col-sm-2 control-label" for="middleName"><spring:message
								code="" text="Total Amount"/></label>
						<div class="col-sm-4">
							<form:input name="" type="text" class="form-control"
								path="totalAmt" id="middleName" readonly="true"></form:input>
						</div>
						
					</div>
					 
						 	<c:choose>
					     <c:when test="${command.eventName eq 'Plumber Renewal Leve1'}">
					       	<apptags:CheckerAction hideForward="true" hideSendback="true"></apptags:CheckerAction>
					       </c:when>
					       <c:otherwise>
					       	<apptags:CheckerAction hideForward="true" hideRejection="true" hideUpload="true"></apptags:CheckerAction>
					       </c:otherwise>
					       </c:choose>
						<div class="text-center padding-bottom-20" id="divSubmit">
							<button type="button" class="btn btn-success" onclick="saveRenewAuthData(this)" id="submit"><spring:message code="water.btn.submit"/></button>
						  	<input type="button" class="btn btn-danger" onclick="window.location.href='AdminHome.html'" value="Cancel" />
						</div>
				 
			  </div>
				</form:form>
			</div>
					 
					 </div>
		            </div>
					 