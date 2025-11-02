<!-- Start JSP Necessary Tags -->
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<link href="assets/libs/jquery-datatables/css/dataTables.bootstrap.css"	rel="stylesheet" type="text/css" />
<script src="assets/libs/jquery-datatables/js/jquery.dataTables.min.js"></script>
<script src="assets/libs/jquery-datatables/js/dataTables.bootstrap.js"></script>
<script type="text/javascript" src="js/legal/caseEntry.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<!-- End JSP Necessary Tags -->
<apptags:breadcrumb></apptags:breadcrumb>
<div class="content">
	<!-- Start Main Page Heading -->
	<div class="widget">
		<div class="widget-header">
			<h2>
				<strong><spring:message code="lgl.caseEntry"
						text="Case Entry"/></strong>
			</h2>
			<apptags:helpDoc url="CaseEntry.html" />
		</div>
		
		<div class="widget-content padding">
		<!-- Start Form -->
			<form:form action="CaseEntry.html" class="form-horizontal form"
				name="" id="">
				<jsp:include page="/jsp/tiles/validationerror.jsp" />
				<div class="form-group">

			<apptags:input labelCode="caseEntryDTO.cseSuitNo"
				path="caseEntryDTO.cseSuitNo" isMandatory="true"
				cssClass="alphaNumeric form-control "></apptags:input>
				
			<label class="control-label col-sm-2 required-control"> <spring:message
							code="caseEntryDTO.cseDeptid" />
			</label>
			<div class="col-sm-4">
						<form:select
							class=" mandColorClass form-control"
							path="caseEntryDTO.cseDeptid" id="cseDeptid">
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
				<label class="control-label col-sm-2 required-control" for="Census"><spring:message
							code="caseEntryDTO.cseCatId" text="Case Category" /></label>
					
				<c:set var="baseLookupCode" value="CCT" />  
				<apptags:lookupField
						items="${command.getLevelData(baseLookupCode)}"
						path="caseEntryDTO.cseCatId"
						cssClass="mandColorClass form-control" isMandatory="true"
						hasId="true" selectOptionLabelCode="selectdropdown"
						/>
				<apptags:date labelCode="caseEntryDTO.cseDate"
						datePath="caseEntryDTO.cseDate" isMandatory="true"
						cssClass="form-control" fieldclass="datepicker"
						></apptags:date>		
			
		</div>
		
		<div class="form-group">
						
			<label class="control-label col-sm-2 required-control"> <spring:message
							code="caseEntryDTO.crtId" text="Court Name"/>
					</label>
					<div class="col-sm-4">
						<!-- chosen-select-no-results -->
						<form:select
							class=" mandColorClass form-control"   
							path="caseEntryDTO.crtId" id="crtId">
							<form:option value="">
								<spring:message code="lgl.select" text="Select" />
							</form:option>
							<c:forEach items="${courtMasterDTOList}" var="courtMasterDTO">
								<form:option value="${courtMasterDTO.id}">${courtMasterDTO.crtName}</form:option>
							</c:forEach>
						</form:select>
					</div>
		</div>
		
		<div class="form-group">
				<apptags:lookupFieldSet baseLookupCode="TOC" hasId="true"
						showOnlyLabel="false" pathPrefix="caseEntryDTO.cseTypId"
						isMandatory="true" hasLookupAlphaNumericSort="true"
						hasSubLookupAlphaNumericSort="true"
						cssClass="form-control required-control margin-bottom-10"
						showAll="false" columnWidth="20%" 
						/>
		</div>
				<div class="text-center clear padding-10">
					
					<button type="submit" class="btn btn-blue-2"
						onclick="searchCase('CaseEntry.html','SEARCH');"
						name="button-Add" style="" id="button-submit">
						<spring:message code="lgl.search" text="Search" />
					</button>
					
					<button type="Reset" class="btn btn-warning"
						onclick=" resetCaseEntry();">
						<spring:message code="account.bankmaster.reset" text="Reset"></spring:message>
					</button>
					
					<button type="submit" class="button-input btn btn-success"
						onclick="openForm('CaseEntry.html','ADD');"
						name="button-Add" style="" id="button-submit">
						<spring:message code="lgl.add" text="Add" />
					</button>
					
					
				</div>
				<!-- End button -->
				
				<!-- case number, suit number, case type, case category, case status and advocate name. -->
				
				<div class="table-responsive">
					<div class="table-responsive margin-top-10">
						<table class="table table-striped table-condensed table-bordered"
							id="id_caseEntryTbl">
							<thead>
								<tr>
									<th><spring:message code="caseEntryDTO.cseName" text="Case Name" /></th>
									<th><spring:message code="caseEntryDTO.cseTypId1" text="Case Type" /><span
										class="mand">*</span></th>
									<th><spring:message code="caseEntryDTO.cseCatId" text="Case Category" /><span
										class="mand">*</span></th>
									<th><spring:message code="caseEntryDTO.cseCaseStatusId" text="Case Status" /><span
										class="mand">*</span></th>
									
									<th><spring:message code="lgl.action" text="Action" /></th>
	
								</tr>
							</thead>
							<tbody>
								<c:forEach items="${command.caseEntryDTOList}" var="item"
									varStatus="loop">
									<tr>
										<td align="center">${item.cseName}</td>
										<td align="center">
										<spring:eval
											expression="T(com.abm.mainet.common.utility.CommonMasterUtility).getNonHierarchicalLookUpObject(item.cseTypId1)"
											var="lookup" />${lookup.lookUpDesc }
										</td>
										<td align="center">
										<spring:eval
											expression="T(com.abm.mainet.common.utility.CommonMasterUtility).getNonHierarchicalLookUpObject(item.cseCatId)"
											var="lookup" />${lookup.lookUpDesc }
										</td>
										<td align="center">
											<spring:eval
											expression="T(com.abm.mainet.common.utility.CommonMasterUtility).getNonHierarchicalLookUpObject(item.cseCaseStatusId)"
											var="lookup" />${lookup.lookUpDesc }
										</td>							

										<td class="text-center">
											<button type="button" class="btn btn-blue-2 btn-sm"
												title="View CaseDetails"
												onclick="modifyCase(${item.cseId},'CaseEntry.html','EDIT','V')">
												<i class="fa fa-eye"></i>
											</button>
											<button type="button" class="btn btn-warning btn-sm"
												title="Edit CaseDetails"
												onclick="modifyCase(${item.cseId},'CaseEntry.html','EDIT','E')">
												<i class="fa fa-pencil"></i>
											</button>
										</td>
									</tr>
								</c:forEach>
							</tbody>
						</table>
					</div>
				</div>
				
			</form:form>
		</div>
	</div>
</div>