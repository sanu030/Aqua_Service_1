<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/file-upload.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/water/plumberLicense.js"></script>
<ol class="breadcrumb">
	<li><a href="../index.html"><span class="hide">Home</span><strong
			class="fa fa-home"></strong></a></li>
	<li><spring:message code="water.form.field.service" /></li>
	<li><spring:message code="water.plumberLicense.headerPlumLicense" /></li>
</ol>
<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>
				<spring:message
					code="water.plumberLicense.headerPlumLicenseDuplicate" />
			</h2>
			<div class="additional-btn">
				<a href="#" data-toggle="tooltip" data-original-title="Help"><strong
					class="fa fa-question-circle fa-lg"></strong><span class="hide"><spring:message
							code="water.Help" /></span></a>
			</div>


		</div>

		<div class="widget-content padding">
			<div class="mand-label clearfix">
				<span><spring:message code="water.fieldwith" /><i
					class="text-red-1">*</i> <spring:message code="water.ismandtry" />
				</span>
			</div>
			<jsp:include page="/jsp/tiles/validationerror.jsp" />
			<div
				class="warning-div error-div alert alert-danger alert-dismissible"
				id="errorDiv" style="display: none;"></div>

			<div class="error-div alert alert-danger alert-dismissible"
				id="errorDivId" style="display: none;">
				<button type="button" class="close" onclick="closeOutErrBox()"
					aria-label="Close">
					<span aria-hidden="true">&times;</span>
				</button>
			</div>

			<form:form action="DuplicatePlumberLicense.html"
				class="form-horizontal form" name=""
				id="frmPlumberLicenseDuplicateApplication">

				<form:hidden path="plumDto.flag" id="duplicatePlumFlag"
					class="form-control" />
				<div class="form-group">
					<label class="col-sm-2 control-label"><spring:message
							code="water.duplicate.licenseNumber"></spring:message></label>
					<div class="col-sm-4">
						<form:input path="plumDto.plumberLicenceNo" id="plumberLicenceNo"
							type="text" class="form-control hasNumber" maxlength="15"/>
					</div>
				</div>
				<div class="form-group">
					<div class="text-center padding-bottom-10">
						<button type="button" id="search" class="btn btn-info"
							onclick="viewPlumberDetail(this)">
							<i class="fa fa-search"></i>
							<spring:message code="water.duplicate.license.viewDetails"></spring:message>
						</button>
					</div>

				</div>
			</form:form>
		</div>

		<div id="selectHideShow1">
			<form:form action="DuplicatePlumberLicense.html" method="post"
				class="form-horizontal" name="licGenerarion" id="licGeneration">
				<div class="panel-group accordion-toggle"
					id="accordion_single_collapse">
					<jsp:include
						page="/jsp/water/AuthorisationPlumberApplicationDetailView.jsp"></jsp:include>
					<div class="panel panel-default">
						<div class="panel-heading">
							<h4 class="panel-title">
								<a data-toggle="collapse" class="collapsed"
									data-parent="#accordion_single_collapse" href="#child-level1"><spring:message
										code="water.dulicate.license.info"></spring:message></a>
							</h4>
						</div>
						<div id="child-level1" class="panel-collapse collapse">
							<div class="panel-body">
								<div class="table-responsive" id="licenseId">
									<table class="table table-bordered table-striped"
										id="licenseDetTableId">
										<tr>
											<th><spring:message code="water.duplicate.licenseNumber" /></th>

											<th><spring:message
													code="water.plum.validFrom" /></th>
											<th><spring:message
													code="water.plum.validTo" /></th>
										</tr>
										<tr class="licenseInfo">
											<td><form:input path="plumDto.plumberLicenceNo" name=""
													class="form-control" id="licNo" value="" readonly="true"
													data-rule-required="true" /></td>
											<td><form:input path="plumDto.plumLicFromDate" name=""
													class="form-control" id="validFrom" value=""
													readonly="true" data-rule-required="true" /></td>
											<td><form:input path="plumDto.plumLicToDate" name=""
													class="form-control" id="validTo" value="" readonly="true"
													data-rule-required="true" /></td>
										</tr>
									</table>
								</div>
							</div>
						</div>
					</div>


					<div class="padding-top-10 text-center hideConfirmBtn">
						<button type="button" class="btn btn-success"
							id="confirmToProceedPlId"
							onclick="getChecklistAndChargesDuplicatePlumber(this);">
							<spring:message code="water.apply.duplicate.plumber" />
						</button>
					</div>
					<form:hidden id="chargesId" path=""
						value="${command.checkListNCharges}" />
					<c:if test="${command.checkListNCharges eq 'Y'}">
						<c:if test="${(not empty command.checkList)}">
							<div class="panel panel-default">
								<div class="panel-heading">
									<h4 class="panel-title">
										<a data-toggle="collapse" class="collapsed"
											data-parent="#accordion_single_collapse" href="#child-level3"><spring:message
												code="water.documentattchmnt" /><small class="text-blue-2"><spring:message
													code="water.uploadfile.validtn" /></small></a>
									</h4>
								</div>
								<div id="child-level3" class="panel-collapse">
									<div class="panel-body">

										<fieldset class="fieldRound">
											<div class="overflow">
												<div class="table-responsive">
													<table
														class="table table-hover table-bordered table-striped">
														<tbody>
															<tr>
																<th><label class="tbold"><spring:message
																			code="label.checklist.srno" text="Sr No" /></label></th>
																<th><label class="tbold"><spring:message
																			code="label.checklist.docname" text="Document Name" /></label></th>
																<th><label class="tbold"><spring:message
																			code="label.checklist.status" text="Status" /></label></th>
																<th><label class="tbold"><spring:message
																			code="label.checklist.upload" text="Upload" /></label></th>
															</tr>
															<c:forEach items="${command.checkList}" var="lookUp"
																varStatus="lk">

																<tr>
																	<td><label>${lookUp.documentSerialNo}</label></td>
																	<c:choose>
																		<c:when
																			test="${userSession.getCurrent().getLanguageId() eq 1}">
																			<td><label>${lookUp.doc_DESC_ENGL}</label></td>
																		</c:when>
																		<c:otherwise>
																			<td><label>${lookUp.doc_DESC_Mar}</label></td>
																		</c:otherwise>
																	</c:choose>
																	<c:set var="isCheckListMandatory" value="N"></c:set>
																	<c:choose>
																		<c:when test="${lookUp.checkkMANDATORY eq 'Y'}">
																			<c:set var="isCheckListMandatory" value="Y"></c:set>
																			<td><label><spring:message
																						code="label.checklist.status.mandatory" /></label></td>
																		</c:when>
																		<c:otherwise>
																			<td><label><spring:message
																						code="label.checklist.status.optional" /></label></td>
																		</c:otherwise>
																	</c:choose>
																	<td>
																		<div id="docs_${lk}" class="">
																			<apptags:formField fieldType="7" labelCode=""
																				hasId="true"
																				fieldPath="plumDto.fileCheckList[${lk.index+1}]"
																				isMandatory="false" showFileNameHTMLId="true"
																				fileSize="BND_COMMOM_MAX_SIZE"
																				maxFileCount="CHECK_LIST_MAX_COUNT"
																				validnFunction="CHECK_LIST_VALIDATION_EXTENSION"
																				currentCount="${lk.index+1}"
																				checkListMandatoryDoc="${isCheckListMandatory}"
																				folderName="${lk.index+1}" />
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
						</c:if>
						<div class="text-center padding-bottom-20" id="divSubmit">
							<button type="button" class="btn btn-success"
								onclick="saveDuplicatePlumberLicense(this)" id="submit">
								<spring:message code="water.btn.submit" text="Submit"/>
							</button>
							<input type="button" class="btn btn-danger"
								onclick="window.location.href='AdminHome.html'" value="<spring:message code="water.btn.cancel" text="Cancel"/>" />
						</div>
					</c:if>
				</div>
			</form:form>
		</div>
	</div>
</div>
