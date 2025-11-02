<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/water/bulletinBoard.js"></script>
<link href="assets/libs/jquery-datatables/css/dataTables.bootstrap.css" rel="stylesheet" type="text/css">
<script src="assets/libs/jquery-datatables/js/jquery.dataTables.min.js"></script>
<script src="assets/libs/jquery-datatables/js/dataTables.bootstrap.js"></script>
<script type="text/javascript" src="js/mainet/file-upload.js"></script>


<ol class="breadcrumb">
	<li><a href="../index.html"><span class="hide">Home</span><strong class="fa fa-home"></strong></a></li>
	<li><spring:message code="water.form.field.service" /></li>
	<li><spring:message code="" text="Bulletin Board" /></li>
</ol>
<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>
				<spring:message code="" text="Bulletin Board" />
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
			<form:form action="BulletinBoard.html" method="post" class="form-horizontal">
				<h4>
					<spring:message code="" text="Bulletin Board"></spring:message>
				</h4>


				<div class="form-group">

					<label class="col-sm-2 control-label required-control"><spring:message code="water.bulletin.board.issueDate" /></label>
					<div class="col-sm-4">
						<div class="input-group">
							<form:input path="bulletinDto.issueDate" id="issueDateAdd" class="form-control mandColorClass datepicker dateValidation " value="" readonly="true" data-rule-required="true" maxLength="10" />
							<label class="input-group-addon" for="issueDate"><i class="fa fa-calendar"></i><span class="hide"> <spring:message code="" text="icon" /></span><input type="hidden" id=issueDateAdd></label>
						</div>
					</div>

					<label class="control-label col-sm-2"><spring:message code="water.bulletin.board.message" /><span class="mand">*</span></label>
					<div class="col-sm-4 ">
						<form:textarea name="message" type="text" class="form-control " path="bulletinDto.message" id="message" maxlength="2000" data-rule-required="true"></form:textarea>
					</div>

				</div>

				<div class="form-group">
					<label class="control-label col-sm-2"><spring:message code="water.bulletin.board.moduleName" /><span class="mand">*</span></label>
					<div class="col-sm-4 ">
						<form:input name="moduleName" type="text" class="form-control " path="bulletinDto.moduleName" id="moduleName" maxlength="100" data-rule-required="true"></form:input>
					</div>
					<label class="control-label col-sm-2"><spring:message code="water.bulletin.board.functionName" /><span class="mand">*</span></label>
					<div class="col-sm-4 ">
						<form:input name="functionName" type="text" class="form-control " path="bulletinDto.functionName" id="functionName" maxlength="100" data-rule-required="true"></form:input>
					</div>

				</div>
				<div class="form-group">
					<label class="col-sm-2 control-label required-control" for=""><spring:message code="water.meterCutOff.upload" /></label>
					<div class="col-sm-4">
						<apptags:formField fieldType="7" fieldPath="bulletinDto.documentList[0].uploadedDocumentPath" labelCode="" currentCount="0" showFileNameHTMLId="true" fileSize="WORK_COMMON_MAX_SIZE"
							isMandatory="false" maxFileCount="CHECK_LIST_MAX_COUNT" folderName="0" validnFunction="ALL_UPLOAD_VALID_EXTENSION" />
					</div>
				</div>

				<div class="text-center margin-top-10">
					<button type="button" class="btn btn-success" title="Submit" onclick="Proceed(this)">
						<i class="fa fa-sign-out padding-right-5" aria-hidden="true"></i>
						<spring:message code="" text="Submit"></spring:message>
					</button>
					<button type="button" class="btn btn-warning" title="Reset" onclick="resetBulletinForm();">
						<i class="fa fa-undo padding-right-5" aria-hidden="true"></i>
						<spring:message code="water.btn.reset"></spring:message>
					</button>

					<button type="button" class="btn btn-danger" title="Back" onclick="window.location.replace('BulletinBoard.html');">
						<i class="fa fa-arrow-left padding-right-5" aria-hidden="true"></i>
						<spring:message code="" text="Back"></spring:message>
					</button>
				</div>

			</form:form>

		</div>
		<div class="widget-content padding"></div>
	</div>
</div>
