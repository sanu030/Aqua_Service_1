<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%
	response.setContentType("text/html; charset=utf-8");
%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script src="assets/libs/bootstrap-inputmask/inputmask.js"></script>
<script type="text/javascript" src="js/mainet/file-upload.js"></script>
<script type="text/javascript" src="js/water/neftReconcillation.js"></script>


<ol class="breadcrumb">
	<li><a href="../index.html"><span class="hide">Home</span><strong class="fa fa-home"></strong></a></li>
	<li><spring:message code="water.form.field.service" /></li>
	<li><spring:message code="" text="Neft Reconcillation" /></li>
</ol>
<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>
				<spring:message code="" text="NEFT Reconcillation" />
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

			<form:form action="NeftReconcillation.html" class="form-horizontal form" name="NeftReconcillation" method="get" id="NeftReconcillation">
				<h4>
					<spring:message code="" text="NEFT Reconcillation"></spring:message>
				</h4>
				<div class="form-group" align="center">
					<label class="col-sm-2 control-label required-control" for="neftReconcilFile.abmNeftFileName">Upload CSV File</label>
					<div class="col-sm-4">
						<apptags:formField fieldType="7" fieldPath="neftReconcilFile.abmNeftFileName" labelCode="" currentCount="0" showFileNameHTMLId="true" fileSize="COMMOM_MAX_SIZE"
							maxFileCount="CHECK_LIST_MAX_COUNT" folderName="0" validnFunction="EXCEL_IMPORT_VALIDATION_EXTENSION" />
					</div>
					<label class="col-sm-2 control-label required-control"><spring:message code="" text="CSV Type" /></label>
					<div class="col-sm-4">
						<c:set var="baseLookupCode" value="CSV" />
						<form:select path="neftReconcilFile.csvType" class="form-control" id="csvTypeId">
							<form:option value="0">
								<spring:message code="water.select" />
							</form:option>
							<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
								<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
							</c:forEach>
						</form:select>
					</div>
				</div>



				<%-- 
				<div class="form-group" align="left">
					<div class="text-center padding-bottom-20" id="divSubmit">
						<button type="button" class="btn btn-success" onclick="saveneftReconcil(this)" id="submit">
							<spring:message code="water.btn.submit" />
						</button>
						<!-- 	<input type="button" class="btn btn-danger" onclick="window.location.href='AdminHome.html'" value="Cancel" /> -->
					</div>
				</div> --%>


				<div class="text-center margin-top-10">
					<button type="button" class="btn btn-success" title="Submit" onclick="saveneftReconcil(this)">
						<i class="fa fa-sign-out padding-right-5" aria-hidden="true"></i>
						<spring:message code="water.btn.submit" text=""></spring:message>
					</button>

					<button type="button" class="btn btn-warning" title="Reset" onclick="javascript:openRelatedForm('NeftReconcillation.html');">
						<i class="fa fa-undo padding-right-5" aria-hidden="true"></i>
						<spring:message code="water.btn.reset"></spring:message>
					</button>
					<apptags:backButton url="AdminHome.html"></apptags:backButton>
				</div>

			</form:form>

		</div>

	</div>
</div>
