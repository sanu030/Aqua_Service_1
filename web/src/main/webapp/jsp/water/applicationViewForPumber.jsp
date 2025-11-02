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

<ol class="breadcrumb">
	<li><a href="../index.html"><span class="hide">Home</span><strong class="fa fa-home"></strong></a></li>
	<li><spring:message code="water.form.field.service"/></li>
	<li><spring:message code="water.plumberLicense.headerPlumLicense"/></li>
</ol>
<div class="content" >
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
					
		<div class="error-div alert alert-danger alert-dismissible" id="errorDivId" style="display: none;">
				<button type="button" class="close" onclick="closeOutErrBox()" aria-label="Close"><span aria-hidden="true">&times;</span></button>
		</div>
		<form:form 	action="PlumberLicenseAuth.html" class="form-horizontal form" name="frmPlumberLicenseForm" 	id="frmPlumberLicenseAuthForm">
						
						<jsp:include page="/jsp/tiles/validationerror.jsp" />
						<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv"></div>

					
				<form:hidden id="tempFrmDateId" path="" value=""/>	

				
			<div class="panel-group accordion-toggle" id="accordion_single_collapse">
			
			<jsp:include page="/jsp/water/AuthorisationPlumberApplicationDetailView.jsp"></jsp:include>
				<%-- 	
				<div class="form-group">
							<label class="col-sm-2 control-label required-control" for="plumDto.plumImage"><spring:message code="water.plumberLicense.uploadPhoto"/></label>
							<div class="col-sm-4">
								<apptags:formField
									fieldType="7" fieldPath="plumDto.plumImage" labelCode="" currentCount="0" 
									showFileNameHTMLId="true"  fileSize="COMMOM_MAX_SIZE" maxFileCount="CHECK_LIST_MAX_COUNT" folderName="0"
									validnFunction="IMAGE_UPLOAD_VALIDATION_EXTENSION"  />
							</div>
					</div> 	 --%>
						
 			<div class="panel panel-default">
 		  	<div class="panel-heading"><h4 class="panel-title"><a data-toggle="collapse" class="collapsed" data-parent="#accordion_single_collapse" href="#child-level"><spring:message code="water.plumberLicense.academicProfessionDetails"/></a></h4></div>
 		 	<div id="child-level" class="panel-collapse collapse">
 			<div class="panel-body">
					
 				 <c:set var="d" value="0" scope="page" />
				 <c:set var="e" value="0" scope="page" />
			 <div class="table-responsive" id="academicId">
			<%--  <label class="hide"for="qualificationId0"><spring:message code="water.plumberLicense.Qualification"/></label>
			 <label class="hide"for="instituteNameId0"><spring:message code="water.plumberLicense.instituteName"/></label>
			 <label class="hide"for="instituteAddrsId0"><spring:message code="water.plumberLicense.instituteAddress"/></label>
			 <label class="hide"for="passYearId0"><spring:message code="water.plumberLicense.yearOfPassing"/></label>
			 <label class="hide"for="passMonthId0"><spring:message code="water.plumberLicense.monthOfPassing"/></label>
			 <label class="hide"for="percentGradeId0"><spring:message code="water.plumberLicense.percentGrade"/></label> --%>
			 
				 
					<table class="table table-bordered table-striped" id="academicTableId">
						<tr>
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
				   	 <c:forEach items="${command.plumDto.getPlumberQualificationDTOList()}" var="data" 
								varStatus="status">  
						 
						<tr class="academicAppendable">
						
						<td> <c:set var="baseLookupCode" value="QUL" />
							<%-- <form:select path="plumDto.plumberQualificationDTOList[0].plumQualification" id="qualificationId0" --%>  
							<form:select path="plumDto.plumberQualificationDTOList[${status.index}].plumQualification" id="qualificationId${status.index}"
											class="form-control"  disabled="true"  >
											<form:option value="0">Select</form:option>
											<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
												<form:option value="${lookUp.lookUpId}" >${lookUp.lookUpDesc}</form:option>
											</c:forEach>
										</form:select></td>
						<%--  <td> <form:input path="plumDto.plumberQualificationDTOList[${status.index}].plumCourseName" name="" class="form-control"   value="" readonly="true" data-rule-required="true"/></td> --%>
							 
							<td><form:input path="plumDto.plumberQualificationDTOList[${status.index}].plumCollegeName" name="" class="form-control"   value="" data-rule-required="true" readonly="true"/></td>
							<td><form:input path="plumDto.plumberQualificationDTOList[${status.index}].plumCollegeAddress" name="" class="form-control" value="" data-rule-required="true" readonly="true"/></td>
							<td><form:input path="plumDto.plumberQualificationDTOList[${status.index}].plumUniversityName" name=""  class="form-control hasNumber"  value=""   data-rule-required="true" readonly="true"/></td>
							<td><form:input path="plumDto.plumberQualificationDTOList[${status.index}].plumPassYear" name=""  class="form-control hasNumber"  value="" placeholder="YYYY" maxlength="4" data-rule-required="true" readonly="true"/></td>
						</tr>
					 </c:forEach>
					</table>
				</div>
				</div>
				</div>
				</div>
                   <%--    <c:if test="${not empty command.documentList}">	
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
					 </c:if> --%> 	
					
				
					
					<c:if test="${not empty command.documentList}">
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
											  	<th><label class="tbold"><spring:message
																code="water.download"/></label></th>
											</tr>
											
											<c:forEach items="${command.documentList}" var="lookUp" varStatus="lk">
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
															<apptags:filedownload filename="${lookUp.attFname}" filePath="${lookUp.attPath}" dmsDocId="${lookUp.dmsDocId}" actionUrl="PlumberLicense.html?previewDownload"></apptags:filedownload>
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
				</div>
	 			<div class="text-center padding-bottom-20" id="divSubmit">
	 			<button class="btn btn-blue-2" type="button"  onclick="editPlumberData(this)" id="edit">
										<spring:message code="water.btn.edit"/></button>
					<button type="button" class="btn btn-success" onclick="savePlumberLicenseForm(this)" id="submit"><spring:message code="water.btn.submit"/></button>
					<input type="button" class="btn btn-danger" onclick="window.location.href='AdminHome.html'" value="Cancel" />
		       </div>
	             </form:form>
				</div>
			</div>
		</div>
		
