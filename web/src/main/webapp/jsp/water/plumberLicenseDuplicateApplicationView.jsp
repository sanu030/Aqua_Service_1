<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/file-upload.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/water/plumberLicense.js"></script>
<script type="text/javascript" src="js/workflow/chekerAction.js"></script>
<ol class="breadcrumb">
	<li><a href="../index.html"><span class="hide">Home</span><strong class="fa fa-home"></strong></a></li>
	<li><spring:message code="water.form.field.service" /></li>
	<li><spring:message code="water.plumberLicense.headerPlumLicense" /></li>
</ol>
<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>
				<spring:message code="water.plumberLicense.headerPlumLicenseDuplicate" />
			</h2>
			<div class="additional-btn">
				<a href="#" data-toggle="tooltip" data-original-title="Help"><strong class="fa fa-question-circle fa-lg"></strong><span class="hide"><spring:message code="water.Help" /></span></a>
			</div>
		</div>

		<div class="widget-content padding">
			<div class="mand-label clearfix">
				<span><spring:message code="water.fieldwith" /><i class="text-red-1">*</i> <spring:message code="water.ismandtry" /> </span>
			</div>
			<div class="error-div alert alert-danger alert-dismissible" id="errorDivId" style="display: none;">
				<button type="button" class="close" onclick="closeOutErrBox()" aria-label="Close">
					<span aria-hidden="true">&times;</span>
				</button>
			</div>

			<form:form action="DuplicatePlumberLicense.html" class="form-horizontal form" name="" id="frmPlumberLicenseDuplicateApplication">
				<jsp:include page="/jsp/tiles/validationerror.jsp" />
				<form:hidden path="plumDto.flag" id="duplicatePlumFlag" class="form-control" />
				<div class="form-group">
					<label class="col-sm-2 control-label"><spring:message code="water.duplicate.licenseNumber" /></label>
					<div class="col-sm-4">
						<form:input path="plumDto.plumberLicenceNo" id="plumberLicenceNo" type="text" class="form-control" readonly="true" />
					</div>
				</div>

			</form:form>
		</div>

		<div id="selectHideShow">
			<form:form action="DuplicatePlumberLicense.html" method="post" class="form-horizontal" name="licGenerarion" id="licGeneration">
				<div class="panel-group accordion-toggle" id="accordion_single_collapse">
					<jsp:include page="/jsp/water/AuthorisationPlumberApplicationDetailView.jsp"></jsp:include>

					<div class="panel panel-default">
						<div class="panel-heading">
							<h4 class="panel-title">
								<a data-toggle="collapse" class="collapsed" data-parent="#accordion_single_collapse" href="#child-level1"><spring:message code="water.dulicate.license.info"></spring:message></a>
							</h4>
						</div>
						<div id="child-level1" class="panel-collapse collapse">
							<div class="panel-body">
								<div class="table-responsive" id="licenseId">
									<table class="table table-bordered table-striped" id="licenseDetTableId">
										<tr>
											<th><spring:message code="water.plum.licno" /></th>
											<th><spring:message code="water.plum.validFrom" /></th>
											<th><spring:message code="water.plum.validTo" /></th>
										</tr>
										<tr class="licenseInfo">
											<td><form:input path="plumDto.plumberLicenceNo" name="" class="form-control" id="licNo" value="" readonly="true" data-rule-required="true" /></td>
											<td><form:input path="plumDto.plumLicFromDate" name="" class="form-control" id="validFrom" value="" readonly="true" data-rule-required="true" /></td>
											<td><form:input path="plumDto.plumLicToDate" name="" class="form-control" id="validTo" value="" readonly="true" data-rule-required="true" /></td>
										</tr>
									</table>
								</div>
							</div>
						</div>
					</div>
					<div class="panel panel-default">
						<div class="panel-heading">
							<h4 class="panel-title">
								<a data-toggle="collapse" class="collapsed" data-parent="#accordion_single_collapse" href="#child-level2"><spring:message code="" text="CheckList Uploaded Documents"></spring:message></a>
							</h4>
						</div>
					<div id="child-level2" class="panel-collapse collapse">	
					<div class="panel-body">
					
						<fieldset class="fieldRound">
							<div class="overflow">
								<div class="table-responsive">
									<table class="table table-hover table-bordered table-striped">
										<tbody>
											<tr>
												<th><label class="tbold"><spring:message code="label.checklist.docname" text="Document Name" /></label></th>
												<th><label class="tbold"><spring:message code="" text="View Documents" /></label></th>
											</tr>
											
											<c:forEach items="${command.plumDto.uploadedDocumentList}" var="lookUp" varStatus="lk">
												<tr>
													<td align="center"><label>${lookUp.clmDescEngl}</label></td>
													<td align="center">
														<div id="docs_${lk}" class="">
															<apptags:filedownload filename="${lookUp.attFname}" filePath="${lookUp.attPath}" dmsDocId="${lookUp.dmsDocId}" actionUrl="DuplicatePlumberLicense.html?Download"></apptags:filedownload>
														</div>
													</td>
												</tr>
											</c:forEach>
										</tbody>
									</table>
								</div>
							</div>
						</fieldset>
					</div>
					</div>
					</div>
				
					<c:choose>
						<c:when test="${command.plumDto.desgName eq 'CLERK'}">
							<apptags:CheckerAction hideForward="true" hideSendback="true"></apptags:CheckerAction>
						</c:when>
						<c:otherwise>
							<apptags:CheckerAction hideForward="true" hideRejection="true"></apptags:CheckerAction>

						</c:otherwise>
					</c:choose>


					<div class="text-center padding-bottom-20" id="divSubmit">
						<button type="button" class="btn btn-success" onclick="saveDuplicatePlumberLicenseAprv(this)" id="submit">
							<spring:message code="water.btn.submit" />
						</button>
						<input type="button" class="btn btn-danger" onclick="window.location.href='AdminHome.html'" value="Cancel" />
					</div>


				</div>
			</form:form>
		</div>
	</div>
</div>
