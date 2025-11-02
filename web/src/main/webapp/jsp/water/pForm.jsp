<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/water/pForm.js"></script>

<apptags:breadcrumb></apptags:breadcrumb>
<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>
				<spring:message code="" text="P-Form" />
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

			<div class="warning-div error-div alert alert-danger alert-dismissible" id=errorDiv style="display: none;">
				<button type="button" class="close" onclick="closeOutErrBox()" aria-label="Close">
					<span aria-hidden="true">&times;</span>
				</button>
			</div>
			
			<form:form action="PFormController.html" method="get" class="form-horizontal">
				<h4>
					<spring:message code="" text="P-Form"></spring:message>
				</h4>
				<div class="form-group">
					<label class="col-sm-2 control-label required-control"><spring:message code="" text="IDN Number" /></label>
					<div class="col-sm-4">
						<form:input path="pFormDto.idnNumber" id="idnNumber" type="text" class="form-control hasNumber" maxlength="15" />
					</div>
					<%-- <label class="col-sm-2 control-label required-control"><spring:message code="" text="Supplementary Number" /></label>
					<div class="col-sm-4">
						<form:input path="" id="" type="text" class="form-control" maxlength="10" />
					</div> --%>
				</div>
				<div class="text-center margin-top-10">
					<button type="button" class="btn btn-primary" title="search" onclick="getPFormDetails(this)" id="">
						<i class="fa fa-search padding-right-5" aria-hidden="true"></i>
						<spring:message code="" text="Get Details"></spring:message>
					</button>
				</div>
			</form:form>
		</div>
		<div class="widget-content padding">
			<div id="selectHideShow">
				<form:form action="PFormController.html" method="post" class="form-horizontal" name="PFormController" id="PFormController">

					<div class="table-responsive">
						<table class="table table-bordered text-center" id="pForm_Details">
							<c:if test="${not empty command.pFormDtoList}">
								<thead>
									<tr>
										<th class="center"><spring:message code="" text="Application Number" /></th>
										<th class="center"><spring:message code="" text="CCN Type" /></th>
										<th class="center"><spring:message code="" text="Action" /></th>
									</tr>
								</thead>
							</c:if>
							<tbody>
								<c:if test="${not empty command.pFormDtoList}">
									<c:forEach items="${command.pFormDtoList}" var="pFormDtoList" varStatus="status">
										<tr>
											<td align="center">${pFormDtoList.pFormId}</td>
											<td align="center">${pFormDtoList.ccnCategoryTypeDesc}</td>
											<td align="center"><a data-toggle="tooltip" data-placement="top" title="" class="btn btn-success btn-sm" data-original-title="View" id=view
												onclick="viewPForm('${pFormDtoList.processFourId}','${pFormDtoList.ccnCategoryTypeCode}');"><i class="fa fa-print"></i></a></td>

										</tr>
									</c:forEach>
								</c:if>
							</tbody>
						</table>
					</div>
				</form:form>
			</div>
		</div>
	</div>
</div>
