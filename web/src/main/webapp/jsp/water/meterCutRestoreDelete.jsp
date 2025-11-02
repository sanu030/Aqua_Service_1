<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/water/meterCutRestoreDelete.js"></script>

<apptags:breadcrumb></apptags:breadcrumb>
<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>
				<spring:message code="" text="Meter Cut-Off Restore Delete" />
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

			<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv" style="display: none;">
				<button type="button" class="close" onclick="closeOutErrBox()" aria-label="Close">
					<span aria-hidden="true">&times;</span>
				</button>
			</div>
			<form:form action="MeterCutRestoreDelete.html" method="get" class="form-horizontal">


				<form:hidden path="dto.crStatus" id="crStatus" value="${dto.crStatus}" />
				<form:hidden path="viewFlag" id="viewFlag" value="${command.viewFlag}" />
				<div class="form-group">
					<label class="col-sm-2 control-label required-control"><spring:message code="" text="CCN Number" /></label>
					<div class="col-sm-4">
						<form:input path="dto.connectionNo" id="ccnNumber" type="text" class="form-control" maxlength="12" readonly="${command.viewFlag eq 'Y'}"/>
					</div>
					<c:if test="${command.viewFlag eq 'N'}">
					<div class="col-sm-4">
						<button type="button" class="btn btn-blue-3" id="search" onclick="getCutRestoreDetails(this)">
							<i class="fa fa-search padding-right-5 " aria-hidden="true"></i>
							<spring:message code="" text="View"></spring:message>
						</button>
					</div>
					</c:if>
				</div>

				<div id="restoreDetails">
					<h4>
						<spring:message code="" text="Connection Restore Details"></spring:message>
					</h4>
					<div class="form-group">
						<label class="col-sm-2 control-label "><spring:message code="" text="Restore Date"></spring:message></label>
						<div class="col-sm-4">
							<form:input path="dto.meterRestoreDate" type="text" class="form-control" id="restoreDateId" disabled="true"></form:input>
						</div>

						<label class="col-sm-2 control-label "><spring:message code="" text="Restore Reason"></spring:message></label>
						<div class="col-sm-4">
							<form:input path="dto.meterRestoreReasonDesc" type="text" class="form-control" id="restoreReasonId" disabled="true"></form:input>
						</div>
					</div>
					<div class="form-group">
						<label class="col-sm-2 control-label "><spring:message code="" text="Sanction Number"></spring:message></label>
						<div class="col-sm-4">
							<form:input path="dto.sanctionNumber" type="text" class="form-control" id="sanctionNumberId" disabled="true"></form:input>
						</div>

						<label class="col-sm-2 control-label "><spring:message code="" text="Cut-Off Id"></spring:message></label>
						<div class="col-sm-4">
							<form:input path="dto.meterCutId" type="text" class="form-control" id="restCutOffId" disabled="true"></form:input>
						</div>
					</div>
				</div>
				<div id="cutOffDetails">
					<h4>
						<spring:message code="" text="Connection Cut-Off Details"></spring:message>
					</h4>

					<div class="form-group">
						<label class="col-sm-2 control-label "><spring:message code="" text="Cut-Off Date"></spring:message></label>
						<div class="col-sm-4">
							<form:input path="dto.meterCutOffDate" type="text" class="form-control" id="cutOffDateId" disabled="true"></form:input>
						</div>

						<label class="col-sm-2 control-label "><spring:message code="" text="Cut-Off Reason"></spring:message></label>
						<div class="col-sm-4">
							<form:input path="dto.cutOffReasonDesc" type="text" class="form-control" id="cutOffReasonId" disabled="true"></form:input>
						</div>
					</div>
					<div class="form-group">
						<label class="col-sm-2 control-label "><spring:message code="" text="Sanction Number"></spring:message></label>
						<div class="col-sm-4">
							<form:input path="dto.sanctionNumber" type="text" class="form-control" id="cutOffSanctionNumberId" disabled="true"></form:input>
						</div>

						<label class="col-sm-2 control-label "><spring:message code="" text="Cut-Off Id"></spring:message></label>
						<div class="col-sm-4">
							<form:input path="dto.meterCutId" type="text" class="form-control" id="cutOffId" disabled="true"></form:input>
						</div>
					</div>
				</div>


			</form:form>

		</div>
		<div class="widget-content padding buttonId">
			<form:form action="MeterCutRestoreDelete.html" method="post" class="form-horizontal" name="" id="meterCutRestoreDelete">

				<c:if test="${command.viewFlag eq 'N'}">

					<div class="text-center margin-top-10">
						<button type="button" class="btn btn-success" title="Delete" onclick="Proceed(this)" id="submitBtn">
							<i class="fa fa-sign-out padding-right-5" aria-hidden="true"></i>
							<spring:message code="" text="Delete"></spring:message>
						</button>
						<button type="button" class="btn btn-warning" title="Reset" onclick="javascript:openRelatedForm('MeterCutRestoreDelete.html');">
							<i class="fa fa-undo padding-right-5" aria-hidden="true"></i>
							<spring:message code="water.btn.reset"></spring:message>
						</button>
						<apptags:backButton url="AdminHome.html"></apptags:backButton>
					</div>
				</c:if>
				<c:if test="${command.viewFlag eq 'Y'}">
					<apptags:CheckerAction hideForward="true" hideSendback="true"></apptags:CheckerAction>
					<div class="text-center margin-top-10">
						<button type="button" class="btn btn-success" title="Submit" onclick="saveCutRestoreDeleteForm(this)" id="submitBtn">
							<i class="fa fa-sign-out padding-right-5" aria-hidden="true"></i>
							<spring:message code="water.btn.submit"></spring:message>
						</button>
						<input type="button" class="btn btn-danger" onclick="window.location.href='AdminHome.html'" value="Cancel" />
					</div>
				</c:if>



			</form:form>
		</div>
	</div>
</div>
