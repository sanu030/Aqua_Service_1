<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/water/adcrDocumentView.js"></script>

<apptags:breadcrumb></apptags:breadcrumb>
<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>
				<spring:message code="" text="ADCR Document View" />
			</h2>
			<div class="additional-btn">
				<a href="#" data-toggle="tooltip" data-original-title="Help"><strong class="fa fa-question-circle fa-lg"></strong><span class="hide"><spring:message code="water.Help" /></span></a>
			</div>
		</div>

		<div class="widget-content padding">
			<div class="mand-label clearfix">
				<span><spring:message code="water.fieldwith" /><i class="text-red-1">*</i> <spring:message code="water.ismandtry" /> </span>
			</div>
			<jsp:include page="/jsp/tiles/validationerror.jsp" />

			<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDivId" style="display: none;">
				<button type="button" class="close" onclick="closeOutErrBox()" aria-label="Close">
					<span aria-hidden="true">&times;</span>
				</button>
			</div>
			<form:form action="ADCRDocumentViewController.html" method="get" class="form-horizontal">

				<div class="form-group">
					<label class="col-sm-2 control-label required-control"><spring:message code="" text="Application Number" /></label>
					<div class="col-sm-4">
						<form:input path="" id="applicationNumber" type="text" class="form-control hasNumber" maxlength="16" />
					</div>
					<div class="col-sm-4">
						<button type="button" class="btn btn-blue-3" id="search" onclick="getDocuments()">
							<i class="fa fa-search padding-right-5 " aria-hidden="true"></i>
							<spring:message code="" text="Search"></spring:message>
						</button>

						<button type="button" id="reset" class="btn btn-warning" onclick="javascript:openRelatedForm('ADCRDocumentViewController.html');">
							<i class="fa fa-undo padding-right-5"></i>
							<spring:message code="water.btn.reset" />
						</button>
					</div>
				</div>
			</form:form>

		</div>
		<div class="widget-content padding">
			<form:form action="ADCRDocumentViewController.html" method="post" class="form-horizontal" name="" id="adcrDocumentView">
				<c:if test="${not empty command.checkListForPreview1}">
					<h4>
						<spring:message code="" text="ADCR Document Details"></spring:message>
					</h4>
					<c:set var="search" value="\\" />
					<c:set var="replace" value="\\\\" />
					<table class="table table-bordered">
						<tbody>
							<tr>
								<th>Sr No.</th>
								<th>File Description</th>
								<th>Action</th>
							</tr>
							<c:forEach items="${command.checkListForPreview1}" var="lookUp" varStatus="lk">
								<tr>
									<td class="text-center">${lk.count }</td>
									<td class="text-left"><spring:message code="${lookUp.documentName}" text="${lookUp.documentName}" /></td>
									<c:set var="filePath" value="${lookUp.uploadedDocumentPath}" />
									<c:set var="path" value="${fn:replace(filePath,search,replace)}" />
									<td class="text-center"><a href="javascript:void(0);" onclick="downloadFile('${path}','AdminHome.html?Download')"><i class="fa fa-download"></i> Download</a></td>
								</tr>
							</c:forEach>
						</tbody>
					</table>
				</c:if>
				<c:if test="${ not empty command.checkListForPreview2}">
					<h4>
						<spring:message code="" text="Compliance Details "></spring:message>
					</h4>
					<table class="table table-bordered">
						<tbody>
							<tr>
								<th>Sr No.</th>
								<th>File Description</th>
								<th>Action</th>
							</tr>
							<c:set var="srNoIndex" value='1' />
							<c:forEach items="${command.checkListForPreview2}" var="lookUp" varStatus="lk">
								<c:if test="${lookUp.documentType ne null || lookUp.uploadedDocumentPath ne null }">
									<tr>
										<td class="text-center">${srNoIndex}</td>
										<td class="text-left"><spring:message code="${lookUp.documentName}" text="${lookUp.documentName}" /></td>
										<c:set var="filePath" value="${lookUp.uploadedDocumentPath}" />
										<c:set var="path" value="${fn:replace(filePath,search,replace)}" />
										<c:if test="${lookUp.uploadedDocumentPath ne null}">
											<td class="text-center"><a href="javascript:void(0);" onclick="downloadFile('${path}','AdminHome.html?Download')"><i class="fa fa-download"></i> Download</a></td>
										</c:if>
										<c:if test="${lookUp.documentType ne null}">
											<td class="text-center">${lookUp.documentType}</td>
										</c:if>
										<c:set var="srNoIndex" value="${srNoIndex + 1}" scope="page" />
									</tr>
								</c:if>
							</c:forEach>
						</tbody>
					</table>
				</c:if>
				<h4>
					<spring:message code="" text="AutoDCR Request Details"></spring:message>
				</h4>
				<table class="table table-bordered padding-top-20">
					<tbody>
						<tr>
							<th>BUI Fungible Resi</th>
							<th>BUI Fungible Non-resi</th>
							<th>Basement Area Resi</th>
							<th>Basement Area Non-resi</th>
							<th>Covered Area Resi</th>
							<th>Covered Area Non-resi</th>
							<th>RAL1</th>
							<th>RAL2</th>
							<th>RAL3</th>
							<th>RAL4</th>
						</tr>
						<tr>
							<td>${command.adcrDto.buiFungibleResid}</td>
							<td>${command.adcrDto.buiFungibleNonResi}</td>
							<td>${command.adcrDto.basementAreaResId}</td>
							<td>${command.adcrDto.basementAreaNonResId}</td>
							<td>${command.adcrDto.coveredAreaResId}</td>
							<td>${command.adcrDto.coveredAreaNonResid}</td>
							<td>${command.adcrDto.ral1}</td>
							<td>${command.adcrDto.ral2}</td>
							<td>${command.adcrDto.ral3}</td>
							<td>${command.adcrDto.ral4}</td>
						</tr>
					</tbody>
				</table>

				<table class="table table-bordered">
					<tbody>
						<tr>
							<th>PayMent Receieved</th>
							<th>Payment Date</th>
							<th>Trench UID</th>
							<th>Trench Date</th>
							<th>Road Permit Receieved</th>
							<th>OC UID</th>
							<th>OC Received Date</th>
							<th>AUTODCR UID</th>
						</tr>
						<tr>
							<td>${command.adcrDto.payFlag}</td>
							<td><fmt:formatDate pattern="dd/MM/yyyy" value="${command.adcrDto.paymentDate}" /></td>
							<td>${command.adcrDto.trenchUid}</td>
							<td><fmt:formatDate pattern="dd/MM/yyyy" value="${command.adcrDto.trenchUpdateDate}" /></td>
							<td>${command.adcrDto.roadPermitFlag}</td>
							<td>${command.adcrDto.ocUid}</td>
							<td><fmt:formatDate pattern="dd/MM/yyyy" value="${command.adcrDto.ocDate}" /></td>
							<td>${command.adcrDto.uid}</td>
						</tr>
					</tbody>
				</table>

			</form:form>
		</div>
	</div>
</div>
