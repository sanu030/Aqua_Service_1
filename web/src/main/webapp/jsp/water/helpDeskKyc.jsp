<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/water/helpDeskKyc.js"></script>
<link href="assets/libs/jquery-datatables/css/dataTables.bootstrap.css" rel="stylesheet" type="text/css">
<script src="assets/libs/jquery-datatables/js/jquery.dataTables.min.js"></script>
<script src="assets/libs/jquery-datatables/js/dataTables.bootstrap.js"></script>


<ol class="breadcrumb">
	<li><a href="../index.html"><span class="hide">Home</span><strong class="fa fa-home"></strong></a></li>
	<li><spring:message code="water.form.field.service" /></li>
	<li><spring:message code="" text="Help Desk KYC" /></li>
</ol>
<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>
				<spring:message code="" text="Help Desk KYC" />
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
			<form:form action="HelpDeskKyc.html" method="get" class="form-horizontal">
				<h4>
					<spring:message code="" text="Help Desk KYC"></spring:message>
				</h4>
				
						<form:hidden path="flag" id="helpDeskFlag" class="form-control" />

				<div class="form-group">
					<label class="control-label col-sm-2"><spring:message code="" text="Binder Number" /><span class="mand">*</span></label>
					<div class="col-sm-4 ">
						<form:input name="" type="text" class="form-control " path="binderNumber" id="binderNumber" maxlength="100" value=""></form:input>
					</div>
				</div>
				<div class="text-center margin-top-10">
					<button type="button" class="btn btn-success" title="Submit" onclick="getConnDetailsByBinderNumber()">
						<i class="fa fa-sign-out padding-right-5" aria-hidden="true"></i>
						<spring:message code="" text="Search"></spring:message>
					</button>
					<button type="button" class="btn btn-warning" title="Reset" onclick="javascript:openRelatedForm('HelpDeskKyc.html');">
						<i class="fa fa-undo padding-right-5" aria-hidden="true"></i>
						<spring:message code="water.btn.reset"></spring:message>
					</button>
					<button type="button" class="btn btn-danger" title="Back" onclick="window.location.replace('AdminHome.html');">
						<i class="fa fa-arrow-left padding-right-5" aria-hidden="true"></i>
						<spring:message code="" text="Back"></spring:message>
					</button>
				</div>



				<div class="panel-body connectionTable">
					<div class="table-responsive clear">
						<table class="table table-striped table-bordered" id="connectionListId">
							<thead>
								<tr>
									<c:if test="${command.saveMode eq 'C'}">
										<td align="center"><spring:message code="sor.select" text="Select" /></td>
									</c:if>
									<th class="text-center"><spring:message code="" text="CCN Number" /></th>
									<th class="text-center"><spring:message code="" text="Consumer Name" /></th>
									<th class="text-center"><spring:message code="" text="Binder" /></th>
									<th class="text-center"><spring:message code="" text="Folio" /></th>
									<th class="text-center"><spring:message code="" text="CCN Status" /></th>
									<th class="text-center"><spring:message code="" text="Mobile Number" /></th>
									<th class="text-center"><spring:message code="" text="Email-Id" /></th>

									<th class="text-center"><spring:message code="" text="Edit" /></th>

								</tr>
							</thead>
							<tbody>
								<c:if test="${not empty command.connMasList}">
									<c:forEach items="${command.connMasList}" var="connMasList" varStatus="status">
										<tr>
											<td align="center"><form:input path="connMasList[${status.index}].csCcn" name="" class="form-control" value="" data-rule-required="true" readonly="true" /></td>
											<td align="center"><form:input path="connMasList[${status.index}].csName" name="" class="form-control" value="" data-rule-required="true" readonly="true" /></td>
											<td align="center"><form:input path="connMasList[${status.index}].csCodDwzId2" name="" class="form-control" value="" data-rule-required="true" readonly="true" /></td>
											<td align="center"><form:input path="connMasList[${status.index}].csCodDwzId3" name="" class="form-control" value="" data-rule-required="true" readonly="true" /></td>
											<td align="center"><form:input path="connMasList[${status.index}].csCcnStatus" name="" class="form-control" value="" data-rule-required="true" readonly="true" /></td>
											<td align="center"><form:input path="connMasList[${status.index}].address.csPhoneNo"  name="" class="form-control" value="" data-rule-required="true" cssClass="hasNumber" maxlength="10"  /></td>
											<td align="center"><form:input path="connMasList[${status.index}].address.csEmailId"  name="" class="form-control" value="" data-rule-required="true" maxlength="50" /></td>
											<td align="center"><form:checkbox id="connEditId${status.index}" name="" value="" path="connMasList[${status.index}].editFlag" onclick="setFlagForConnEdit('connEditId',${status.index})"/></td>
										</tr>
									</c:forEach>
								</c:if>
							</tbody>

						</table>
					</div>
					<div class="text-center padding-bottom-20" id="divSubmit">
							<button type="button" class="btn btn-success" onclick="saveConnectionEditData(this)" id="submit">
								<spring:message code="water.btn.submit" />
							</button>
							<input type="button" class="btn btn-danger" onclick="window.location.href='AdminHome.html'" value="Cancel" />
						</div>
					
				</div>
			</form:form>

		</div>
		<div class="widget-content padding"></div>
	</div>
</div>
