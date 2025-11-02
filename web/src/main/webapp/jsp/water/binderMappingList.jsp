<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/water/binderMapping.js"></script>
<link href="assets/libs/jquery-datatables/css/dataTables.bootstrap.css" rel="stylesheet" type="text/css">
<script src="assets/libs/jquery-datatables/js/jquery.dataTables.min.js"></script>
<script src="assets/libs/jquery-datatables/js/dataTables.bootstrap.js"></script>


<ol class="breadcrumb">
	<li><a href="../index.html"><span class="hide">Home</span><strong class="fa fa-home"></strong></a></li>
	<li><spring:message code="water.form.field.service" /></li>
	<li><spring:message code="" text="Binder Mapping" /></li>
</ol>
<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>
				<spring:message code="" text="Binder Mapping" />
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
			<form:form action="BinderMapping.html" method="get" class="form-horizontal">
				<h4>
					<spring:message code="" text="Binder Mapping"></spring:message>
				</h4>

				<div class="form-group">
					<label class="control-label col-sm-2"><spring:message code="water.ward" /><span class="mand">*</span></label>
					<div class="col-sm-4 ">
						<form:input name="" type="text" class="form-control " path="binderDto.locId" id="wardZone" maxlength="100" value="${command.empLocation}" readonly="true"></form:input>
					</div>
					<label class="control-label col-sm-2"><spring:message code="water.Zone" /><span class="mand">*</span></label>
					<div class="col-sm-4 ">
						<form:select path="binderDto.waterSupplyZone" onchange="getzoneWiseBinder()" cssClass="form-control chosen-select-no-results" class="form-control mandColorClass" id="wateSupplyZone"
							data-rule-required="true">
							<form:option value="">Select</form:option>
							<c:forEach items="${command.supplyZoneList}" var="lookUp">
								<form:option value="${lookUp.lookUpCode}">${lookUp.lookUpCode}</form:option>
							</c:forEach>
						</form:select>
					</div>
				</div>
				<div class="form-group">
					<label class="control-label col-sm-2"><spring:message code="water.Binder" /><span class="mand">*</span></label>
					<div class="col-sm-4 ">
						<form:select path="binderDto.binderNumber" onchange="getBinderMappingList()" cssClass="form-control chosen-select-no-results" class="form-control mandColorClass" id="binder"
							data-rule-required="true">
							<form:option value="">Select</form:option>
							<c:forEach items="${command.findBinderList}" var="lookUp">
								<form:option value="${lookUp.lookUpId}">${lookUp.lookUpId}</form:option>
							</c:forEach>
						</form:select>
					</div>
				</div>
				<div class="text-center margin-top-10">
					<button type="button" class="btn btn-success" title="Submit" onclick="addBinderMapping()">
						<i class="fa fa-sign-out padding-right-5" aria-hidden="true"></i>
						<spring:message code="" text="Add"></spring:message>
					</button>
					<button type="button" class="btn btn-warning" title="Reset" onclick="javascript:openRelatedForm('BinderMapping.html');">
						<i class="fa fa-undo padding-right-5" aria-hidden="true"></i>
						<spring:message code="water.btn.reset"></spring:message>
					</button>
					<button type="button" class="btn btn-danger" title="Back" onclick="window.location.replace('AdminHome.html');">
						<i class="fa fa-arrow-left padding-right-5" aria-hidden="true"></i>
						<spring:message code="" text="Back"></spring:message>
					</button>
				</div>

				<div class="panel-body">
					<div class="table-responsive clear">
						<table class="table table-striped table-bordered" id="binderMappingId">
							<thead>
								<tr>
									<c:if test="${command.saveMode eq 'C'}">
										<td align="center"><spring:message code="sor.select" text="Select" /></td>
									</c:if>
									<td align="center"><spring:message code="" text="Binder Number" /></td>
									<td align="center"><spring:message code="" text="Water Supply Zone" /></td>
									<td align="center"><spring:message code="" text="Ward" /></td>
									<td align="center"><spring:message code="" text="MS Employee" /></td>
									<td align="center"><spring:message code="" text="MI Employee" /></td>
									<td align="center"><spring:message code="" text="Action" /></td>
								</tr>
							</thead>
							<tbody>
								<c:if test="${not empty command.binderMappingList}">
									<c:forEach items="${command.binderMappingList}" var="binderMappingList" varStatus="status">
										<tr>
											<td align="center">${binderMappingList.binderNumber}</td>
											<td align="center">${binderMappingList.waterSupplyZone}</td>
											<td align="center">${binderMappingList.ward}</td>
											<td align="center">${binderMappingList.msEmpName}</td>
											<td align="center">${binderMappingList.miEmpName}</td>
											<td align="center"><a data-toggle="tooltip" data-placement="top" title="" class="btn btn-warning btn-sm" data-original-title="Edit Binder Mapping" id="editBinderMapping"
												onclick="editBinderMappings('${binderMappingList.binderMappingId}');"><i class="fa fa-pencil"></i></a></td>
										</tr>
									</c:forEach>
								</c:if>
							</tbody>

						</table>
					</div>
				</div>
			</form:form>

		</div>
		<div class="widget-content padding"></div>
	</div>
</div>
