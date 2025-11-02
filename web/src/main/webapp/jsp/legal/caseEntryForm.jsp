<!-- Start JSP Necessary Tags -->
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<link href="assets/libs/jquery-datatables/css/dataTables.bootstrap.css"
	rel="stylesheet" type="text/css" />
<script src="assets/libs/jquery-datatables/js/jquery.dataTables.min.js"></script>
<script src="assets/libs/jquery-datatables/js/dataTables.bootstrap.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="/js/legal/caseEntry.js"></script>
<script type="text/javascript" src="js/mainet/file-upload.js"></script>
<!-- End JSP Necessary Tags -->
<%
	response.setContentType("text/html; charset=utf-8");
%>
<apptags:breadcrumb></apptags:breadcrumb>

<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>
				<spring:message code="lgl.caseEntry.form.heading"
					text="Case Entry Form Heading" />
			</h2>
			<apptags:helpDoc url="CaseEntry.html" />
		</div>

		<div class="widget-content padding">
			<div class="mand-label clearfix">

				<span><spring:message code="legal.mand" text="Field with"></spring:message><i
					class="text-red-1">*</i> <spring:message code="legal.mand.field"
						text="is mandatory"></spring:message></span>
			</div>
			<form:form action="CaseEntry.html" name="CaseEntry"
				id="CaseEntryForm" class="form-horizontal" commandName="command">
				<jsp:include page="/jsp/tiles/validationerror.jsp" />				
				<div
					class="warning-div error-div alert alert-danger alert-dismissible"
					id="errorDiv" style="display: none;"></div>

				<div class="form-group">

					<apptags:input labelCode="caseEntryDTO.cseName"
						path="caseEntryDTO.cseName" isMandatory="true"
						cssClass="hasNameClass form-control"
						isDisabled="${command.saveMode eq 'V' ? true : false }"></apptags:input>

				</div>

				<div class="form-group">

					<apptags:input labelCode="caseEntryDTO.cseSuitNo"
						path="caseEntryDTO.cseSuitNo" isMandatory="true"
						cssClass="alphaNumeric form-control "
						isDisabled="${command.saveMode eq 'V' ? true : false }"></apptags:input>

					<apptags:input labelCode="caseEntryDTO.cseRefsuitNo"
						path="caseEntryDTO.cseRefsuitNo" isMandatory="true"
						cssClass="alphaNumeric form-control"
						isDisabled="${command.saveMode eq 'V' ? true : false }"></apptags:input>

				</div>

				<div class="form-group">

					<label class="control-label col-sm-2 required-control"> <spring:message
							code="caseEntryDTO.cseDeptid" />
					</label>
					<div class="col-sm-4">
						<form:select
							class=" mandColorClass form-control chosen-select-no-results"
							path="caseEntryDTO.cseDeptid" id="cseDeptid"
							disabled="${command.saveMode eq 'V' ? true : false }">
							<form:option value="">
								<spring:message code="lgl.select" text="Select" />
							</form:option>
							<c:forEach items="${departments}" var="department">
								<form:option value="${department.dpDeptid}">${department.dpDeptdesc}</form:option>
							</c:forEach>
						</form:select>
					</div>

				</div>

				<div class="form-group">
					<!-- CCT : Case Category : non hierarchical prefix -->

					<!-- CCT -->
					<label class="control-label col-sm-2 required-control" for="Census"><spring:message
							code="caseEntryDTO.cseCatId" text="Case Category" /></label>
					
					<c:set var="baseLookupCode" value="CCT" />  
					<apptags:lookupField
						items="${command.getLevelData(baseLookupCode)}"
						path="caseEntryDTO.cseCatId"
						cssClass="mandColorClass form-control" isMandatory="true"
						hasId="true" selectOptionLabelCode="selectdropdown"
						disabled="${command.saveMode eq 'V' ? true : false }" />

					<%-- <label class="control-label col-sm-2 required-control" for="Census"><spring:message
							code="caseEntryDTO.cseCatId" text="Case Category" /></label>
					<c:set var="baseLookupCode" value="VCH" />  <!-- CCT -->
					<apptags:lookupField
						items="${command.getLevelData(baseLookupCode)}"
						path="caseEntryDTO.cseCatId"
						cssClass="mandColorClass form-control" isMandatory="true"
						hasId="true" selectOptionLabelCode="selectdropdown"
						disabled="${command.saveMode eq 'V' ? true : false }" />


					<label class="control-label col-sm-2 required-control" for="Census"><spring:message
							code="caseEntryDTO.cseSubcatId" text="Case Sub Category" /></label>
					<c:set var="baseLookupCode" value="VCH" />
					<apptags:lookupField
						items="${command.getLevelData(baseLookupCode)}"
						path="caseEntryDTO.cseSubcatId"
						cssClass="mandColorClass form-control" isMandatory="true"
						hasId="true" selectOptionLabelCode="selectdropdown"
						disabled="${command.saveMode eq 'V' ? true : false }" /> --%>

				</div>

				<div class="form-group">
				
					<%-- <label class="control-label col-sm-2 required-control" for="Census"><spring:message
							code="caseEntryDTO.cseTypId" text="Case Type" /></label>
					<c:set var="baseLookupCode" value="CST" />  --%>
				
					<apptags:lookupFieldSet baseLookupCode="TOC" hasId="true"
						showOnlyLabel="false" pathPrefix="caseEntryDTO.cseTypId"
						isMandatory="true" hasLookupAlphaNumericSort="true"
						hasSubLookupAlphaNumericSort="true"
						cssClass="form-control required-control margin-bottom-10"
						showAll="false" columnWidth="20%" 
						disabled="${command.saveMode eq 'V' ? true : false }"/>

					<label class="control-label col-sm-2 required-control" for="Census"><spring:message
							code="caseEntryDTO.csePeicDroa" text="Organisation As" /></label>
					<c:set var="baseLookupCode" value="OZA" />  <!-- OZA -->
					<apptags:lookupField
						items="${command.getLevelData(baseLookupCode)}"
						path="caseEntryDTO.csePeicDroa"
						cssClass="mandColorClass form-control" isMandatory="true"
						hasId="true" selectOptionLabelCode="selectdropdown"
						disabled="${command.saveMode eq 'V' ? true : false }" />

				</div>

				<div class="form-group">

					<apptags:date labelCode="caseEntryDTO.cseDate"
						datePath="caseEntryDTO.cseDate" isMandatory="true"
						cssClass="form-control" fieldclass="datepicker"
						readonly="${command.saveMode eq 'V' ? true : false }"></apptags:date>

					<apptags:date labelCode="caseEntryDTO.cseEntryDt"
						datePath="caseEntryDTO.cseEntryDt" isMandatory="true"
						cssClass="form-control" fieldclass="datepicker"
						readonly="${command.saveMode eq 'V' ? true : false }"></apptags:date>

				</div>

				<div class="form-group">

					<label class="control-label col-sm-2 required-control"> <spring:message
							code="caseEntryDTO.crtId" text="Court Name"/>
					</label>
					<div class="col-sm-4">
						<!-- chosen-select-no-results -->
						<form:select
							class=" mandColorClass form-control"   
							path="caseEntryDTO.crtId" id="crtId"
							disabled="${command.saveMode eq 'V' ? true : false }">
							<form:option value="">
								<spring:message code="lgl.select" text="Select" />
							</form:option>
							<c:forEach items="${courtMasterDTOList}" var="courtMasterDTO">
								<form:option value="${courtMasterDTO.id}">${courtMasterDTO.crtName}</form:option>
							</c:forEach>
						</form:select>
					</div>

					<label class="control-label col-sm-2 required-control"> <spring:message
							code="caseEntryDTO.locId" />
					</label>
					<div class="col-sm-4">
						<form:select
							class=" mandColorClass form-control chosen-select-no-results"
							path="caseEntryDTO.locId" id="locId"
							disabled="${command.saveMode eq 'V' ? true : false }">
							<form:option value="">
								<spring:message code="lgl.select" text="Select" />
							</form:option>
							<c:forEach items="${locations}" var="location">
								<form:option value="${location.locId}">${location.locName}</form:option>
							</c:forEach>
						</form:select>
					</div>

				</div>

				<div class="form-group">

					<apptags:input labelCode="caseEntryDTO.cseMatdet1"
						path="caseEntryDTO.cseMatdet1" isMandatory="true"
						cssClass="hasNameClass form-control"
						isDisabled="${command.saveMode eq 'V' ? true : false }" />

					<apptags:input labelCode="caseEntryDTO.cseRemarks"
						path="caseEntryDTO.cseRemarks" isMandatory="true"
						cssClass="hasNameClass form-control"
						isDisabled="${command.saveMode eq 'V' ? true : false }" />

				</div>

				<div class="form-group">

					<apptags:input labelCode="caseEntryDTO.cseSectAppl"
						path="caseEntryDTO.cseSectAppl" isMandatory="true"
						cssClass="hasNameClass form-control"
						isDisabled="${command.saveMode eq 'V' ? true : false }" />

					<label class="control-label col-sm-2 required-control" for="Census"><spring:message
							code="caseEntryDTO.cseCaseStatusId" text="Case Status" /></label>
					<c:set var="baseLookupCode" value="CSS" />
					<apptags:lookupField
						items="${command.getLevelData(baseLookupCode)}"
						path="caseEntryDTO.cseCaseStatusId"
						cssClass="mandColorClass form-control" isMandatory="true"
						hasId="true" selectOptionLabelCode="selectdropdown"
						disabled="${command.saveMode eq 'V' ? true : false }" />

				</div>

				<div class="form-group">

					<c:if test="${command.saveMode ne 'V' }">

						<label class="col-sm-2 control-label" for="UploadDocument"><spring:message
								code="scheme.master.upload" text="" /></label>
						<div class="col-sm-4">
							<small class="text-blue-2" style="padding-left: 10px;">(UploadFile
								upto 5MB and only pdf,doc,xls,xlsx)</small>
							<apptags:formField fieldType="7" fieldPath=""
								showFileNameHTMLId="true" fileSize="WORK_COMMON_MAX_SIZE"
								isMandatory="false" maxFileCount="CHECKLIST_MAX_UPLOAD_COUNT"
								validnFunction="CHECK_LIST_VALIDATION_EXTENSION_PDF_DOC_XLS"
								currentCount="0">
							</apptags:formField>
						</div>
						
					</c:if>

					<c:if test="${command.saveMode eq 'V' }">

						<div class="table-responsive">
							<table class="table table-bordered table-striped" id="deleteDoc">
								<tr>

									<th width="8%"><spring:message code="lgl.srno"
											text="Sr. No." /></th>
									<th><spring:message code="lgl.view.document"
											text="View Document" /></th>

								</tr>
								<c:set var="e" value="0" scope="page" />
								<c:forEach items="${command.attachDocsList}" var="lookUp">
									<tr>
										<td>${e+1}</td>
										<td><apptags:filedownload filename="${lookUp.attFname}"
												filePath="${lookUp.attPath}"
												actionUrl="CaseEntry.html?Download" /></td>

									</tr>
									<c:set var="e" value="${e + 1}" scope="page" />
								</c:forEach>
							</table>
						</div>
					</c:if>
				</div>

				<div class="panel-group accordion-toggle"
					id="accordion_single_collapse">
					<div class="panel panel-default">
						<div class="panel-heading">
							<h4 class="panel-title">
								<a data-target="#a1" data-toggle="collapse" class="collapsed"
									data-parent="#accordion_single_collapse" href="#a1"><spring:message
										code="lgl.plaintiff.details" text="Plaintiff Details" /></a>
							</h4>
						</div>
						<div id="a1" class="panel-collapse collapse in">
							<div class="panel-body">

								<div class="table-responsive">
									<table id="casePlantiffDetails" summary="Plantiff Data"
										class="table table-bordered table-striped">
										<c:set var="d" value="0" scope="page"></c:set>
										<thead>
											<tr>
												<th width="50"><spring:message code="lgl.srno"
														text="Sr. No." /></th>
												<th width="200"><spring:message
														code="caseEntryDTO.tbLglCasePddetails.csedName"
														text="Plantiff Name" /></th>
												<th width="200"><spring:message
														code="caseEntryDTO.tbLglCasePddetails.csedContactno"
														text="Plantiff Conact No" /></th>
												<th><spring:message
														code="caseEntryDTO.tbLglCasePddetails.csedEmailid"
														text="Plantiff Email Address" /></th>
												<th><spring:message
														code="caseEntryDTO.tbLglCasePddetails.csedAddress"
														text="Plantiff Address" /></th>
												
												<c:if test="${command.saveMode ne 'V'}">
												<th width="50"><a href="#" data-toggle="tooltip"
													data-placement="top" class="btn btn-blue-2  btn-sm"
													data-original-title="Add" onclick="addEntryData();"><strong
														class="fa fa-plus"></strong><span class="hide"></span></a></th>
												</c:if>
											</tr>
										</thead>
										<tbody>
											<c:choose>
											<c:when test="${command.saveMode eq 'V' or command.saveMode eq 'E' }">
												<c:set var="e" value="0" scope="page"></c:set>
												<c:forEach items="${command.plenfiffEntryDetailDTOList}"
																	var="data" varStatus="index">
																	
													<tr class="appendableClassP">
												<!-- plenfiffEntryDetailDTOList -->

												<form:hidden
													path="plenfiffEntryDetailDTOList[${e}].csedFlag" value="P"
													readonly="true" id="csedFlag${status.index}" />

												<td align="center"><form:input path=""
														cssClass="form-control mandColorClass" id="sequence${e}"
														value="${e+1}" disabled="true" />
														</td>

												<td><form:input
														path="plenfiffEntryDetailDTOList[${e}].csedName"
														cssClass="form-control mandColorClass required-control"
														id="csedNamePlantiff${e}"
														disabled="${command.saveMode eq 'V' ? true : false }" /></td>

												<td><form:input
														path="plenfiffEntryDetailDTOList[${e}].csedContactno"
														cssClass="hasMobileNo required-control form-control"
														id="csedContactnoPlantiff${e}"
														disabled="${command.saveMode eq 'V' ? true : false }" /></td>
														
												<td><form:input
														path="plenfiffEntryDetailDTOList[${e}].csedEmailid"
														cssClass="hasemailclass required-control form-control"
														id="csedEmailidPlantiff${e}"
														disabled="${command.saveMode eq 'V' ? true : false }" /></td>
														
												<td><form:input
														path="plenfiffEntryDetailDTOList[${e}].csedAddress"
														cssClass="form-control mandColorClass required-control"
														id="csedAddressPlantiff${e}"
														disabled="${command.saveMode eq 'V' ? true : false }" /></td>
														
												<c:if test="${command.saveMode ne 'V'}">
												<td><a href="#" data-toggle="tooltip"
													data-placement="top" class="btn btn-danger btn-sm"
													data-original-title="Delete"
													onclick="deleteEntry($(this),'removedIds');"> <strong
														class="fa fa-trash"></strong> <span class="hide"><spring:message
																code="lgl.delete" text="Delete" /></span>
												</a></td>
												</c:if>
											</tr>
																	
												<c:set var="e" value="${e + 1}" scope="page" />					
												</c:forEach>
											</c:when>
											<c:otherwise> 
											<tr class="appendableClassP">
												<!-- plenfiffEntryDetailDTOList -->

												<form:hidden
													path="plenfiffEntryDetailDTOList[${d}].csedFlag" value="P"
													readonly="true" id="csedFlag${status.index}" />

												<td align="center"><form:input path=""
														cssClass="form-control mandColorClass" id="sequence${d}"
														value="${d+1}" disabled="true" />
														</td>

												<td><form:input
														path="plenfiffEntryDetailDTOList[${d}].csedName"
														cssClass="form-control mandColorClass required-control"
														id="csedNamePlantiff${d}"
														disabled="${command.saveMode eq 'V' ? true : false }" /></td>

												<td><form:input
														path="plenfiffEntryDetailDTOList[${d}].csedContactno"
														cssClass="hasMobileNo required-control form-control"
														id="csedContactnoPlantiff${d}"
														disabled="${command.saveMode eq 'V' ? true : false }" /></td>
														
												<td><form:input
														path="plenfiffEntryDetailDTOList[${d}].csedEmailid"
														cssClass="hasemailclass required-control form-control"
														id="csedEmailidPlantiff${d}"
														disabled="${command.saveMode eq 'V' ? true : false }" /></td>
														
												<td><form:input
														path="plenfiffEntryDetailDTOList[${d}].csedAddress"
														cssClass="form-control mandColorClass required-control"
														id="csedAddressPlantiff${d}"
														disabled="${command.saveMode eq 'V' ? true : false }" /></td>
														
												<c:if test="${command.saveMode ne 'V'}">
												<td><a href="#" data-toggle="tooltip"
													data-placement="top" class="btn btn-danger btn-sm"
													data-original-title="Delete"
													onclick="deleteEntry($(this),'removedIds');"> <strong
														class="fa fa-trash"></strong> <span class="hide"><spring:message
																code="lgl.delete" text="Delete" /></span>
												</a></td>
												</c:if>
											</tr>
											 </c:otherwise>
											</c:choose> 
											<c:set var="d" value="${d + 1}" scope="page" />
										</tbody>
									</table>
								</div>
							</div>
						</div>
					</div>

					<div class="panel panel-default">
						<div class="panel-heading">
							<h4 class="panel-title">
								<a data-target="#a1" data-toggle="collapse" class="collapsed"
									data-parent="#accordion_single_collapse" href="#a1"><spring:message
										code="lgl.defender.details" text="Defender Details" /></a>
							</h4>
						</div>
						<div id="a1" class="panel-collapse collapse in">
							<div class="panel-body">

								<div class="table-responsive">
									<table id="caseDefenderDetails" summary="Defender Data"
										class="table table-bordered table-striped">
										<c:set var="d" value="0" scope="page"></c:set>

										<thead>
											<tr>
												<th width="50"><spring:message code="lgl.srno"
														text="Sr. No." /></th>
												<th width="200"><spring:message
														code="defender.csedName" text="Defender Name" /></th>
												<th width="200"><spring:message
														code="defender.csedContactno" text="Defender Contact No" /></th>
												<th><spring:message code="defender.csedEmailid"
														text="Defender Email Address" /></th>
												<th><spring:message code="defender.csed_Address"
														text="Defender Address" /></th>
												
												<c:if test="${command.saveMode ne 'V'}">
												<th width="50"><a href="#" data-toggle="tooltip"
													data-placement="top" class="btn btn-blue-2  btn-sm"
													data-original-title="Add" onclick="addEntryData1();"><strong
														class="fa fa-plus"></strong><span class="hide"></span></a></th>
												</c:if>
											</tr>
										</thead>
										<tbody>
										
										<c:choose>
											<c:when test="${command.saveMode eq 'V' or command.saveMode eq 'E' }">
												<c:set var="i" value="0" scope="page"></c:set>
												<c:forEach items="${command.defenderEntryDetailDTOList}"
																	var="data" varStatus="index">
												<tr class="appendableClassD">
												<form:hidden
													path="defenderEntryDetailDTOList[${i}].csedFlag" value="D"
													readonly="true" id="csedFlag${status.index}" />

												<td align="center"><form:input path=""
														cssClass="form-control mandColorClass" id="sequence${i}"
														value="${i+1}" disabled="true" />		
												</td>

												<td><form:input
														path="defenderEntryDetailDTOList[${i}].csedName"
														cssClass="form-control mandColorClass required-control"
														id="csedNameDefender${i}"
														disabled="${command.saveMode eq 'V' ? true : false }" /></td>

												<td><form:input
														path="defenderEntryDetailDTOList[${i}].csedContactno"
														cssClass="hasMobileNo required-control form-control"
														id="csedContactnoDefender${i}"
														disabled="${command.saveMode eq 'V' ? true : false }" /></td>
												<td><form:input
														path="defenderEntryDetailDTOList[${i}].csedEmailid"
														cssClass="hasemailclass required-control form-control"
														id="csedEmailidDefender${i}"
														disabled="${command.saveMode eq 'V' ? true : false }" dataRuleEmail="true"/></td>
												<td><form:input
														path="defenderEntryDetailDTOList[${i}].csedAddress"
														cssClass="form-control mandColorClass required-control"
														id="csedAddressDefender${i}"
														disabled="${command.saveMode eq 'V' ? true : false }" /></td>
												
												<c:if test="${command.saveMode ne 'V'}">
												<td><a href="#" data-toggle="tooltip"
													data-placement="top" class="btn btn-danger btn-sm"
													data-original-title="Delete"
													onclick="deleteEntry1($(this),'removedIds');"> <strong
														class="fa fa-trash"></strong> <span class="hide"><spring:message
																code="lgl.delete" text="Delete" /></span>
												</a></td>
												</c:if>
												
											</tr>
											<c:set var="i" value="${i + 1}" scope="page" />
											</c:forEach>
											
											</c:when>
										
											<c:otherwise>
											<tr class="appendableClassD">
												<form:hidden
													path="defenderEntryDetailDTOList[${d}].csedFlag" value="D"
													readonly="true" id="csedFlag${status.index}" />

												<td align="center"><form:input path=""
														cssClass="form-control mandColorClass" id="sequence${d}"
														value="${d+1}" disabled="true" />		
												</td>

												<td><form:input
														path="defenderEntryDetailDTOList[${d}].csedName"
														cssClass="form-control mandColorClass required-control"
														id="csedNameDefender${d}"
														disabled="${command.saveMode eq 'V' ? true : false }" /></td>

												<td><form:input
														path="defenderEntryDetailDTOList[${d}].csedContactno"
														cssClass="hasMobileNo required-control form-control"
														id="csedContactnoDefender${d}"
														disabled="${command.saveMode eq 'V' ? true : false }" /></td>
												<td><form:input
														path="defenderEntryDetailDTOList[${d}].csedEmailid"
														cssClass="hasemailclass required-control form-control"
														id="csedEmailidDefender${d}"
														disabled="${command.saveMode eq 'V' ? true : false }" dataRuleEmail="true" /></td>
												<td><form:input
														path="defenderEntryDetailDTOList[${d}].csedAddress"
														cssClass="form-control mandColorClass required-control"
														id="csedAddressDefender${d}"
														disabled="${command.saveMode eq 'V' ? true : false }" /></td>
												
												<c:if test="${command.saveMode ne 'V'}">
												<td><a href="#" data-toggle="tooltip"
													data-placement="top" class="btn btn-danger btn-sm"
													data-original-title="Delete"
													onclick="deleteEntry1($(this),'removedIds');"> <strong
														class="fa fa-trash"></strong> <span class="hide"><spring:message
																code="lgl.delete" text="Delete" /></span>
												</a></td>
												</c:if>
												
											</tr>
											</c:otherwise>
											</c:choose>
											<c:set var="d" value="${d + 1}" scope="page" />
										</tbody>
									</table>
								</div>
							</div>
						</div>
					</div>
				</div>

				<div class="text-center padding-bottom-10">
					<c:if test="${command.saveMode ne 'V'}">
						<button type="button" class="btn btn-success"
							onclick="Proceed(this)">
							<spring:message code="lgl.advocate.proceed" text="Proceed"></spring:message>
						</button>
					</c:if>
					<c:if test="${command.saveMode eq 'C'}">
						<button type="Reset" class="btn btn-warning"
							onclick="resetForm();">
							<spring:message code="lgl.reset" text="Reset"></spring:message>
						</button>
					</c:if>

					<apptags:backButton url="CaseEntry.html"></apptags:backButton>
				</div>
			</form:form>
		</div>
	</div>
</div>
</body>
</html>