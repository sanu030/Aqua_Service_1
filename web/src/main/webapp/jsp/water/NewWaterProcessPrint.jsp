<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/file-upload.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/water/newWaterProcessPrint.js"></script>

<!-- End JSP Necessary Tags -->
<apptags:breadcrumb></apptags:breadcrumb>
<!-- Start Content here -->
<div class="content">
	<!-- Start Main Page Heading -->
	<div class="widget">
		<div class="widget-header">
			<h2>
				<strong><spring:message code="" text="New Water Connection Data" /></strong>
			</h2>
			<apptags:helpDoc url="NewWaterProcessPrint.html"></apptags:helpDoc>
		</div>
		<div class="widget-content padding">
			<!-- Start Form -->

			<form:form action="NewWaterProcessPrint.html" commandName="command" class="form-horizontal form" name="NewWaterProcessPrint" id="id_NewWaterProcessPrint">
				<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv" style="display: none;"></div>
				<form:hidden path="error" id="error"/>
				<!-- Start Validation include tag -->
				<jsp:include page="/jsp/tiles/validationerror.jsp" />
				<!-- End Validation include tag -->


				<div class="form-group">
					<label class="col-sm-2 control-label "><spring:message code="" text="IDN" /></label>
					<div class="col-sm-4 ">
						<form:input path="" cssClass="form-control" id="idnNumber" readonly="" disabled="" maxlength="12" />
					</div>
					<label class="col-sm-2 control-label" for=""><spring:message code="" text="CCN" /></label>
					<div class="col-sm-4">
						<form:input path="" cssClass="form-control" id="ccnNumber" readonly="" disabled="" maxlength="15" />
					</div>
				</div>

				<div class="text-center padding-bottom-10">
					<button type="button" class="btn btn-success searchData" onclick="searchNewWaterConnection()">
						<i class="fa fa-search"></i>
						<spring:message code="master.search" text="Search" />
					</button>
					<input type="button" class="btn btn-warning" onclick="javascript:openRelatedForm('NewWaterProcessPrint.html');" value="<spring:message code="reset.msg" text="Reset"/>" id="cancelEdit" />
				</div>

				<c:if test="${command.viewMode eq 'Y' }">
					<a href="#" onclick="viewProcessesData('waterConnectionApplication')"><input type="button" class="btn btn btn-info" value="<spring:message code="" text="Application Details"/>" /></a>

					<a href="#" onclick="viewProcessesData('viewRemarks')"><input type="button" class="btn btn btn-info" value="<spring:message code="" text="Application Remarks & Documents"/>" /></a>

					<c:forEach var="task" items="${command.errors}" varStatus="taskStatus">
						<c:if test="${task eq 'Process One' }">
							<a href="#" onclick="viewProcessesData('processOneView')"><input type="button" class="btn btn btn-info" value="<spring:message code="" text="Process 1&2"/>" /></a>
						</c:if>
						<c:if test="${task eq 'Process Three' }">
							<a href="#" onclick="viewProcessesData('processThreeView')"><input type="button" class="btn btn btn-info" value="<spring:message code="" text="Process Three"/>" /></a>
						</c:if>
						<c:if test="${task eq 'Process Four' }">
							<a href="#" onclick="viewProcessesData('processFourView')"><input type="button" class="btn btn btn-info" value="<spring:message code="" text="Process Four"/>" /></a>
						</c:if>
						<c:if test="${task eq 'Slum JEWW Scrutiny' }">
							<a href="#" onclick="viewProcessesData('processFourViewSlum')"><input type="button" class="btn btn btn-info" value="<spring:message code="" text="Process One"/>" /></a>
						</c:if>
						<c:if test="${task eq 'Process Five' or task eq 'Process five'}">
							<a href="#" onclick="viewProcessesData('processFiveView')"><input type="button" class="btn btn btn-info" value="<spring:message code="" text="Process Five"/>" /></a>
						</c:if>
						<c:if test="${task eq 'Compliance' }">
							<a href="#" onclick="viewProcessesData('ComplianceView')"><input type="button" class="btn btn btn-info" value="<spring:message code="" text="Compliance"/>" /></a>
						</c:if>
						<c:if test="${task eq 'Approval Letter Generation' }">
							<a href="#" onclick="viewProcessesData('waterConnection')"><input type="button" class="btn btn btn-info" value="<spring:message code="" text="New Water Connection Details"/>" /></a>
						</c:if>
					
					</c:forEach>
					<c:if test="${command.serviceShrtName eq 'ADCR' }">
						<button type="button" class="btn btn btn-primary" onclick="adcrView()" id="submitdiv">
							<spring:message code="water.adcr.data" text="AutoDCR Request Data" />
						</button>
					</c:if>
				</c:if>
				<form:input type="hidden" id="wingNo" path="buildingcount" />
				<form:input type="hidden" id="genratedCsCcn" path="csCcn" />
				<form:input type="hidden" id="listSize" value="${command.csmrInfoMap.size()}" path="" />

				<div class="panel-group accordion-toggle padding-bottom-20" id="accordion_single_collapse">
					<c:set var="loopCount" value='0' />
					<c:if test="${not empty command.attachmentList}">
						<div class="panel panel-default">
							<div class="panel-heading">
								<h4 class="panel-title">
									<a data-toggle="collapse" class="collapsed" data-parent="#accordion_single_collapse" href="#checkListDocs"><spring:message code="checklistVerification.tableCaption" /> </a>
								</h4>
							</div>
							<div id="checkListDocs" class="panel-collapse collapse">
								<div class="panel-body">
									<div class="table-responsive">
										<table class="table table-hover table-bordered table-striped">
											<tr>
												<th><spring:message code="checklistVerification.srNo" /></th>
												<th><spring:message code="checklistVerification.document" /></th>
												<th><spring:message code="checklistVerification.fileName" /></th>
												<%-- <th><spring:message code="checklist.remark" text="Remark"/></th>  --%>
											</tr>

											<c:forEach var="singleDoc" items="${command.documentsList}" varStatus="count">

												<c:if test="${count.index eq 0}">
													<input type="hidden" value=" ${fn:length(command.documentsList)}" id="attSize">
												</c:if>
												<tr>
													<td>${count.count}</td>
													<td>${singleDoc.lookUpDesc}</td>
													<td class="row1"><c:set var="links" value="${fn:split(singleDoc.defaultVal,',')}" /> <c:forEach items="${singleDoc.defaultVal}" var="download" varStatus="status">
															<apptags:filedownload filename="${singleDoc.lookUpCode}" dmsDocId="${singleDoc.lookUpType}" filePath="${download}" actionUrl="ProcessApproval.html?Download"></apptags:filedownload>
														</c:forEach></td>
													<%--  <td><form:textarea id="rej${count.index}" maxlength="100" path="attachmentList[${count.index}].clmRemark"  value="${singleDoc.extraStringField1}" cssClass="form-control" /> 
									<c:set var="loopCount" value="${count.index}" />
						   </td> 	 --%>
												</tr>
											</c:forEach>
										</table>
									</div>
								</div>
							</div>
						</div>
					</c:if>
				</div>


				<div class="padding-top-20" id="viewProcessDiv"></div>
				<div class="form-group " id="remarkId">
					<c:forEach var="remarks" items="${command.remarkList}" varStatus="status">
						<div class="form-group">
							<label for="" class="col-sm-2 control-label "><spring:message code="" text="${command.desgnNameList[status.index]} Remark" /></label>
							<div class="col-sm-10">
								<input type="text" value="${command.remarkList[status.index]}" class="form-control margin-bottom-5" readonly="readonly" />
							</div>
						</div>
					</c:forEach>
				</div>
				<%-- 	<c:if test="${not empty command.pFormDtoList && command.taskUrl eq 'pFormIssueAuth.html'}">
							<div class="table-responsive">
						<table class="table table-bordered text-center" id="pForm_Details">
							&& userSession.employee.designation.dsgshortname eq 'AEWW'
								<thead>
									<tr>
										<th class="center"><spring:message code="" text="Application Number" /></th>
										<th class="center"><spring:message code="" text="View P-Form (PDF)" /></th>
									</tr>
								</thead>
							
							<tbody>
								
									<c:forEach items="${command.pFormDtoList}" var="pFormDtoList" varStatus="status">
										<tr>
											<td align="center">${pFormDtoList.pFormId}</td>
											<td align="center"><a data-toggle="tooltip" data-placement="top" title="" class="btn btn-success btn-sm" data-original-title="View" id=view
												onclick="viewPForm('${pFormDtoList.processFourId}','${pFormDtoList.ccnCategoryTypeCode}');"><i class="fa fa-print"></i></a></td>

										</tr>
									</c:forEach>
								
							</tbody>
						</table>
					</div>
					</c:if> --%>


			</form:form>
		</div>
	</div>
</div>





