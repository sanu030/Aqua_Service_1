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
<script type="text/javascript" src="js/legal/caseHearing.js"></script>

<!-- Start Content here -->
<apptags:breadcrumb></apptags:breadcrumb>
<!-- Start info box -->
<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>
				<spring:message code="CaseHearingDTO.hrDate" text="Hearing Date"/>
			</h2>
			<!-- SET HELP DOC URL WHICH YOU SET IN YOU CONTROLLER INDEX METHOD -->
			<apptags:helpDoc url="HearingDate.html" />
		</div>
		<div class="widget-content padding">
			<form:form action="HearingDate.html" name="frmHearingDate" 	id="frmHearingDate" class="form-horizontal">
				<spring:message code="CaseHearingDTO.valid.status" text="Can not add new Hearing when Status is Schedule" var="validStatus"/>
				<spring:message code="CaseHearingDTO.valid.hrDate" text="Please Enter Hearing Date" var="validHrDate"/>
				<spring:message code="CaseHearingDTO.valid.hrStatus" text="Please Enter Status" var="validHrStatus"/>
				<spring:message code="CaseHearingDTO.valid.hrPreparation" text="Please Enter Preparation" var="validHrPreparation"/>
				<form:hidden path="" value="${validStatus}" id="validStatus"/>
				<form:hidden path="" value="${validHrDate}" id="validHrDate"/>
				<form:hidden path="" value="${validHrStatus}" id="validHrStatus"/>
				<form:hidden path="" value="${validHrPreparation}" id="validHrPreparation"/>
				<jsp:include page="/jsp/tiles/validationerror.jsp" />
				<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv" style="display: none;"></div>
					<div class="form-group">
					<apptags:input labelCode="caseEntryDTO.cseName"
						path="caseEntryDTO.cseName" isMandatory="true"
						cssClass="hasNameClass form-control"
						isDisabled="${true }"></apptags:input>
				</div>

				<div class="form-group">

					<apptags:input labelCode="caseEntryDTO.cseSuitNo"
						path="caseEntryDTO.cseSuitNo" isMandatory="true"
						cssClass="alphaNumeric form-control "
						isDisabled="${true }"></apptags:input>

					<apptags:input labelCode="caseEntryDTO.cseRefsuitNo"
						path="caseEntryDTO.cseRefsuitNo" isMandatory="true"
						cssClass="alphaNumeric form-control"
						isDisabled="${true }"></apptags:input>

				</div>

				<div class="form-group">

					<label class="control-label col-sm-2 required-control"> <spring:message
							code="caseEntryDTO.cseDeptid" />
					</label>
					<div class="col-sm-4">
						<form:select
							class=" mandColorClass form-control chosen-select-no-results"
							path="caseEntryDTO.cseDeptid" id="cseDeptid"
							disabled="${true }">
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
						disabled="${true }" />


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
						disabled="${true }"/>

					<label class="control-label col-sm-2 required-control" for="Census"><spring:message
							code="caseEntryDTO.csePeicDroa" text="Organisation As" /></label>
					<c:set var="baseLookupCode" value="OZA" />  <!-- OZA -->
					<apptags:lookupField
						items="${command.getLevelData(baseLookupCode)}"
						path="caseEntryDTO.csePeicDroa"
						cssClass="mandColorClass form-control" isMandatory="true"
						hasId="true" selectOptionLabelCode="selectdropdown"
						disabled="${true }" />

				</div>

				<div class="form-group">

					<apptags:date labelCode="caseEntryDTO.cseDate"
						datePath="caseEntryDTO.cseDate" isMandatory="true"
						cssClass="form-control" fieldclass="datepicker"
						readonly="${true }"></apptags:date>

					<apptags:date labelCode="caseEntryDTO.cseEntryDt"
						datePath="caseEntryDTO.cseEntryDt" isMandatory="true"
						cssClass="form-control" fieldclass="datepicker"
						readonly="${true }"></apptags:date>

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
							disabled="${true }">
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
							disabled="${true }">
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
						isDisabled="${true }" />

					<apptags:input labelCode="caseEntryDTO.cseRemarks"
						path="caseEntryDTO.cseRemarks" isMandatory="true"
						cssClass="hasNameClass form-control"
						isDisabled="${true }" />

				</div>

				<div class="form-group">

					<apptags:input labelCode="caseEntryDTO.cseSectAppl"
						path="caseEntryDTO.cseSectAppl" isMandatory="true"
						cssClass="hasNameClass form-control"
						isDisabled="${true }" />

					<label class="control-label col-sm-2 required-control" for="Census"><spring:message
							code="caseEntryDTO.cseCaseStatusId" text="Case Status" /></label>
					<c:set var="baseLookupCode" value="CSS" />
					<apptags:lookupField
						items="${command.getLevelData(baseLookupCode)}"
						path="caseEntryDTO.cseCaseStatusId"
						cssClass="mandColorClass form-control" isMandatory="true"
						hasId="true" selectOptionLabelCode="selectdropdown"
						disabled="${true }" />

				</div>
					<div class="table-responsive clear">
						<table id="hearingDateTable" summary="HEARING DATA"  class="table table-bordered table-striped">
							<thead>
								<tr>
									<th><spring:message code="label.checklist.srno" text="Sr.No."/></th>
									<th><spring:message code="CaseHearingDTO.hrDate" text="Hearing Date"/></th>
									<th><spring:message code="CaseHearingDTO.hrStatus" text="Status"/></th>
									<th><spring:message code="CaseHearingDTO.hrPreparation" text="Preparation"/></th>
									<th><spring:message code="CaseHearingDTO.docUplod" text="Upload Documents"/></th>
									<c:if test="${command.saveMode ne 'V'}">
										<th width="50"><a href="#" data-toggle="tooltip"
														data-placement="top" class="btn btn-blue-2  btn-sm"
														data-original-title="Add" onclick="addData();"><strong
															class="fa fa-plus"></strong><span class="hide"></span></a></th>
									</c:if>
								</tr>
							</thead>
							<c:if test="${not empty command.hearingEntry}">
								<tbody>
									<c:forEach items="${command.hearingEntry}" var="data" varStatus="index">
										<tr class="hearingClass">
											<td class="text-center" ><form:input path=""
																	cssClass="form-control mandColorClass "
																	id="sequence${index.index}" value="${index.count}" disabled="true" /></td>
											<td class="text-center" >
												<form:input path="hearingEntry[${index.index}].hrDate" class="form-control datepicker" value="" id="hrDate${index.index}" disabled="${command.saveMode eq 'V'}"/>
											</td>
											<td class="text-center" >
												<c:set var="baseLookupCode" value="HSC" />  
												<form:select path="hearingEntry[${index.index}].hrStatus"
													cssClass="form-control mandColorClass" id="hrStatus${index.index}"
													onchange="" disabled="true"
													data-rule-required="true">
													<form:option value="0">
														<spring:message code="selectdropdown" text="select" />
													</form:option>
													<c:forEach items="${command.getSortedLevelData(baseLookupCode)}"
														var="lookUp">
														<form:option value="${lookUp.lookUpId}"
															code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
													</c:forEach>
												</form:select>
											</td>
											
											<td class="text-center" >
												<form:input path="hearingEntry[${index.index}].hrPreparation" class="form-control" id="hrPreparation${index.index}" disabled="${command.saveMode eq 'V'}"/>
											</td>
											<td class="text-center" >${index.count}</td>
											<c:if test="${command.saveMode ne 'V'}">
												<td><a href="#" data-toggle="tooltip"
														data-placement="top" class="btn btn-danger btn-sm"
														data-original-title="Delete"
														onclick="deleteData($(this),'removedIds');"> <strong
															class="fa fa-trash"></strong> <span class="hide"><spring:message
																	code="lgl.delete" text="Delete" /></span>
													</a></td>
											</c:if>
											
										</tr>
									</c:forEach>
									
								</tbody>
							</c:if>
							<c:if test="${command.saveMode ne 'V' && empty command.hearingEntry }">
								<tbody>
										<tr class="hearingClass">
											<td class="text-center" >1</td>
											<td class="text-center" >
												<form:input path="hearingEntry[0].hrDate" class="form-control datepicker" value="" id="hrDate0"/>
											</td>
											<td class="text-center" >
												<c:set var="baseLookupCode" value="HSC" />  
												<form:select path="hearingEntry[0].hrStatus" cssClass="form-control mandColorClass" id="hrStatus0" data-rule-required="true">
													<form:option value="0">
														<spring:message code="selectdropdown" text="select" />
													</form:option>
													<c:forEach items="${command.getSortedLevelData(baseLookupCode)}" var="lookUp">
														<c:if test="${lookUp.lookUpCode eq 'SH'}">
															<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
														</c:if>
													</c:forEach>
												</form:select>
												
											</td>
											
											<td class="text-center" >
												<form:input path="hearingEntry[0].hrPreparation" class="form-control" id="hrPreparation0"/>
											</td>
											<td class="text-center" >1</td>
											<c:if test="${command.saveMode ne 'V'}">
												<td><a href="#" data-toggle="tooltip"
														data-placement="top" class="btn btn-danger btn-sm"
														data-original-title="Delete"
														onclick="deleteData($(this),'removedIds');"> <strong
															class="fa fa-trash"></strong> <span class="hide"><spring:message
																	code="lgl.delete" text="Delete" /></span>
													</a></td>
											</c:if>
											
											
										</tr>
								</tbody>
							</c:if>
						</table>
				</div>
				
				<div class="text-center margin-top-10">
					<c:if test="${command.saveMode ne 'V'}">
						<input type="button" value="<spring:message code="bt.save" text="Save" />" onclick="return saveData(this);" class="css_btn btn btn-success">
					</c:if>
					<c:if test="${command.saveMode eq 'C'}">
						<input type="button" class="btn btn-warning " value="<spring:message code="bt.clear" text="Reset"/>" onclick="openForm('HearingDate.html','create')">
					</c:if>
					<apptags:backButton url="HearingDate.html"/>
			  </div>
			</form:form>
		</div>
	</div>
</div>