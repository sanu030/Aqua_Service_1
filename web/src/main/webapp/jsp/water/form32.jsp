<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/water/form32.js"></script>

<apptags:breadcrumb></apptags:breadcrumb>
<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>
				<spring:message code="" text="Form 32 and 270 A Approval" />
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
			<form:form action="Form32Generation.html" method="get" class="form-horizontal" id="form32Generation">

		

				<div class="form-group">
					<label for="" class="col-sm-2 control-label">Do you Want to generate Form 32 ?</label>

					<div class="radio col-sm-4">
					
						<label class="radio-inline margin-top-15"> <form:radiobutton class="escewcDiv" path="form32Applicable" value="Y" id="yesDiv" /> YES
						</label> 
						<label class="radio-inline margin-top-15"> <form:radiobutton class="escewcDiv" path="form32Applicable" value="N" id="noDiv" /> NO
						</label>
					</div>

				</div>

				<div class="form-group form32">
					<c:forEach items="${command.csmrInfoMap }" varStatus="status" var="map">
						<button type="button" class="btn btn btn-primary form32" onclick="showForm32(${status.index})" id="submitdiv">
							<spring:message code="" text="Edit Form 32 - ${map.value.csCcn}" />
						</button>
					</c:forEach>
					<%-- 	<button type="button" class="btn btn btn-primary" onclick="adcrView()" id="submitdiv">
						<spring:message code="" text="270 A Form" />
					</button> --%>

				</div>

				<div class="table-responsive">
					<table class="table table-bordered text-center" id="pForm_Details">
						<thead>
							<tr>
								<th class="center"><spring:message code="" text="Form Name" /></th>
								<th class="center"><spring:message code="" text="View" /></th>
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
				<apptags:CheckerActionForNewWater hideForward="true" hideSendback="true" hideRejection="true" hideFinalRejection="true"></apptags:CheckerActionForNewWater>
				<div class="form-group text-center">
					<form:button type="button" class="btn btn-blue-2" onclick="saveOrUpdate(this)" id="submitdiv">
						<spring:message code="water.btn.submit" />
					</form:button>
				</div>
			</form:form>
		</div>
	</div>
</div>
