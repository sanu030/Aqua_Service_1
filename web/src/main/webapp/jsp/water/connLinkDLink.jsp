<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/water/connLinkDLink.js"></script>


<ol class="breadcrumb">
	<li><a href="../index.html"><span class="hide">Home</span><strong class="fa fa-home"></strong></a></li>
	<li><spring:message code="water.form.field.service" /></li>
	<li><spring:message code="" text="Connection Link-DLink" /></li>
</ol>
<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>
				<spring:message code="" text="Connection Link-DLink" />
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
			<form:form action="ConnLinkDLink.html" method="get" class="form-horizontal">
				<h4>
					<spring:message code="" text="Connection Link-DLink"></spring:message>
				</h4>
				<div class="form-group">
					<label class="col-sm-2 control-label required-control"><spring:message code="" text="CCN Number" /></label>
					<div class="col-sm-4">
						<form:input path="csmrInfo.csCcn" id="ccnNumber" type="text" class="form-control" maxlength="12" />
					</div>
					<div class="col-sm-4">
						<button type="button" class="btn btn-blue-3" id="search" onclick="getConnectionDetails(this)">
							<i class="fa fa-search padding-right-5 " aria-hidden="true"></i>
							<spring:message code="" text="Search"></spring:message>
						</button>
					</div>
				</div>

			</form:form>
		</div>
		<div class="widget-content padding">


			<form:form action="ConnLinkDLink.html" method="post" class="form-horizontal" name="" id="adminLogin_Id">


				<div class="form-group">
					<label class="col-sm-2 control-label "><spring:message code="" text="Consumer Name"></spring:message></label>
					<div class="col-sm-4">
						<form:input path="csmrInfo.csName" type="text" class="form-control" id="consumerNameId" disabled="true"></form:input>
					</div>

					<label class="col-sm-2 control-label "><spring:message code="" text="CCN Status"></spring:message></label>
					<div class="col-sm-4">
						<form:input path="csmrInfo.csCcnStatus" type="text" class="form-control" id="ccnStatusId" disabled="true"></form:input>
					</div>
				</div>

				<div class="form-group">
					<label class="col-sm-2 control-label "><spring:message code="" text="Cut Status"></spring:message></label>
					<div class="col-sm-4">
						<form:input path="csmrInfo.cutStatus" type="text" class="form-control" id="cutStatusId" disabled="true"></form:input>
					</div>

					<label class="col-sm-2 control-label "><spring:message code="" text="Ward"></spring:message></label>
					<div class="col-sm-4">
						<form:input path="csmrInfo.locName" type="text" class="form-control" id="wardId" disabled="true"></form:input>
					</div>
				</div>


				<div class="form-group">
					<label class="col-sm-2 control-label required-control"><spring:message code="" text="Select ADD/Remove " /></label>
					<div class="col-sm-4">
						<c:set var="baseLookupCode" value="LNK" />
						<form:select path="tbWtCcnLinkInfoDTO.addRemoveId" class="form-control" id="linkDlinkId" onchange="hideShowParentConnectionBox()">
							<form:option value="0">
								<spring:message code="water.select" />
							</form:option>
							<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
								<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
							</c:forEach>
						</form:select>
					</div>
					<label class="col-sm-2 control-label "><spring:message code="" text="CCN Link Number"></spring:message></label>
					<div class="col-sm-4">
						<form:input path="parentCcnLinkNumber" type="text" class="form-control" id="CcnLinkNumberId" disabled="true"></form:input>
					</div>

				</div>
				<div class="form-group parentConn">
					<label class="col-sm-2 control-label  required-control"><spring:message code="" text="Parent CCN Number"></spring:message></label>
					<div class="col-sm-4">
						<form:input path="parentCcnNumber" type="text" class="form-control" id="parentCcnNumberId" maxlength="12" onchange="checkParentCccnDetails();"></form:input>
					</div>
				</div>

				<div class="text-center margin-top-10">
					<c:if test="${command.flag eq 'Y'}">
						<button type="button" class="btn btn-success" title="Submit" onclick="Proceed(this)" id="submitBtn">
							<i class="fa fa-sign-out padding-right-5" aria-hidden="true"></i>
							<spring:message code="" text="Submit"></spring:message>
						</button>
					</c:if>
					<button type="button" class="btn btn-warning" title="Reset" onclick="javascript:openRelatedForm('ConnLinkDLink.html');">
						<i class="fa fa-undo padding-right-5" aria-hidden="true"></i>
						<spring:message code="water.btn.reset"></spring:message>
					</button>
					<apptags:backButton url="AdminHome.html"></apptags:backButton>
				</div>


			</form:form>

		</div>
	</div>
</div>
