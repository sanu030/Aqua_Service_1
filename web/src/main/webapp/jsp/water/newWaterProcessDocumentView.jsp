<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/file-upload.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>

<form:form action="NewWaterProcessPrint.html" class="form-horizontal form" name="ProcessApproval" id="ProcessApproval">
	<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv" style="display: none;"></div>
	<div id="remarkDiv">
		<div class="panel-group accordion-toggle padding-bottom-20" id="accordion_single_collapse">
			<c:set var="loopCount" value='0' />
			<c:if test="${not empty command.attachmentList}">
				<div class="panel panel-default">
					<div class="panel-heading">
						<h4 class="panel-title">
							<a><spring:message code="checklistVerification.tableCaption" /> </a>
						</h4>
					</div>

					<div class="panel-body">
						<table class="table table-hover table-bordered table-striped">
							<tr>
								<th><spring:message code="checklistVerification.srNo" /></th>
								<th><spring:message code="checklistVerification.document" /></th>
								<th><spring:message code="checklistVerification.fileName" /></th>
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

								</tr>
							</c:forEach>
						</table>

					</div>
				</div>
			</c:if>
		</div>
		<c:if test="${command.fpLetterGenerated }">
			<div class="table-responsive padding-top-20">
				<table class="table table-bordered text-center padding-bottom-20" id="fpLetter">
					<thead>
						<tr>
							<th class="center" width="50%"><spring:message code="" text="Form Name" /></th>
							<th class="center" width="50%"><spring:message code="" text="View" /></th>
						</tr>
					</thead>

					<tbody>

						<tr>
							<td align="center">Fp Letter</td>
							<td align="center"><a data-toggle="tooltip" data-placement="top" title="" class="btn btn-success btn-sm" data-original-title="View" id=view1 onclick="viewFpLetter(${command.csmrInfo.apmApplicationId});"><i class="fa fa-print"></i></a></td>
						</tr>

					</tbody>
				</table>
			</div>
		</c:if>

		<c:if test="${not empty command.pFormDtoList }">
			<div class="table-responsive padding-top-20">
				<table class="table table-bordered text-center padding-bottom-20" id="pForm_Details">
					<thead>
						<tr>
							<th class="center" width="50%"><spring:message code="" text="Application Number" /></th>
							<th class="center" width="50%"><spring:message code="" text="View P-Form (PDF)" /></th>
						</tr>
					</thead>
					<tbody>
						<c:forEach items="${command.pFormDtoList}" var="pFormDtoList" varStatus="status">
							<tr>
								<td align="center">${pFormDtoList.pFormId}</td>
								<td align="center"><a data-toggle="tooltip" data-placement="top" title="" class="btn btn-success btn-sm" data-original-title="View" id=view onclick="viewPForm('${pFormDtoList.processFourId}','${pFormDtoList.ccnCategoryTypeCode}');"><i class="fa fa-print"></i></a></td>
							</tr>
						</c:forEach>
					</tbody>
				</table>
			</div>
		</c:if>
		<c:if test="${!command.oldBpmVersion}">
			<div class="table-responsive padding-top-20">
				<table class="table table-bordered text-center padding-bottom-20" id="pForm_Details">
					<thead>
						<tr>
							<th class="center" width="50%"><spring:message code="" text="Form Name" /></th>
							<th class="center" width="50%"><spring:message code="" text="View" /></th>
						</tr>
					</thead>

					<tbody>
						<c:forEach items="${command.csmrInfoMap }" varStatus="status" var="map">
							<tr>
								<c:if test="${map.value.csCcn ne null }">
									<td align="center" class="form32"><spring:message code="" text="Form 32 - ${map.value.csCcn}" /></td>
									<td align="center" class="form32"><a data-toggle="tooltip" data-placement="top" title="" class="btn btn-success btn-sm" data-original-title="View" id=view onclick="viewForm32(${map.value.csIdn});"><i class="fa fa-print"></i></a></td>

								</c:if>
							</tr>
						</c:forEach>
						<c:if test="${command.applicableFor270A}">
							<tr>
								<td align="center">Form 270-A</td>
								<td align="center"><a data-toggle="tooltip" data-placement="top" title="" class="btn btn-success btn-sm" data-original-title="View" id=view1 onclick="view270AForm();"><i class="fa fa-print"></i></a></td>
							</tr>
						</c:if>
					</tbody>
				</table>
			</div>
		</c:if>

		<div class="form-group padding-top-20" id="remarkId">
			<c:forEach var="remarks" items="${command.remarkList}" varStatus="status">
				<div class="form-group">
					<label for="" class="col-sm-2 control-label "><spring:message code="" text="${command.desgnNameList[status.index]} Remark" /></label>
					<div class="col-sm-10">
						<input type="text" value="${command.remarkList[status.index]}" class="form-control margin-bottom-5" readonly="readonly" />
					</div>
				</div>
			</c:forEach>
		</div>
	</div>

	<c:if test="${command.processPrint }">
		<div class="text-center">
			<button onclick="printDiv('remarkDiv');" class="btn btn-primary hidden-print">
				<i class="fa fa-print"></i>
				<spring:message code="" text="Print" />
			</button>
		</div>
	</c:if>
</form:form>
