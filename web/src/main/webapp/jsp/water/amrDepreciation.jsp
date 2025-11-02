<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/water/amrDepreciation.js"></script>



<apptags:breadcrumb></apptags:breadcrumb>
<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>AMR Depreciation</h2>
			<apptags:helpDoc url="amrDepreciation.html"></apptags:helpDoc>
		</div>
		<div class="widget-content padding">
			<div class="mand-label clearfix">
				<span><spring:message code="water.fieldwith" /> <i class="text-red-1">*</i> <spring:message code="water.ismandtry" /> </span>
			</div>
			<form:form action="amrDepreciation.html" class="form-horizontal form" name="amrDepreciation" id="amrDepreciation">

				<jsp:include page="/jsp/tiles/validationerror.jsp" />

				<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv"></div>

				<div class="form-group">
					<label class="col-sm-2 control-label required-control"><spring:message code="" text="Type" /></label>
					<div class="col-sm-4">
						<form:select path="amrDepreciationDto.depreciationMode" type="text" class="form-control" id="depreciationMode">
							<form:option value="NEW">Fixing of New AMR Meter</form:option>
							<form:option value="USED">Fixing of Used Meter</form:option>
						</form:select>
					</div>
				</div>

				<div class="text-center padding-top-20">
					<form:button type="button" class="btn btn-blue-2" onclick="ProcessMode()" id="submitdiv">
						<spring:message code="" text="Submit" />
					</form:button>
					<input type="button" class="btn btn-danger" onclick="window.location.href='AdminHome.html'" value="<spring:message code="water.btn.cancel" text="Back"/>" />
				</div>
			</form:form>
		</div>
	</div>
</div>
