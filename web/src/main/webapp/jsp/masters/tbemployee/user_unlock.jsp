<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script>
	function getLockUserDetails(element) {
		
		var empLoginName = $('#emploginname').val();
		var URL = 'AdminLogin.html?showUserLockDetails';
		var requestData = {
			'empLoginName' : empLoginName
		}
		var divName = '.content-page';
		var ajaxResponse = doAjaxLoading(URL, requestData, 'html', divName);
		$(divName).removeClass('ajaxloader');
		$(divName).html(ajaxResponse);

	}
	function updateLockUser(element) {
		var errorList = [];
		errorList = validateForm(errorList);
		if (errorList.length > 0) {
			$("#errorDiv").show();
			displayErrorsOnPage(errorList);
		} else {
			return saveOrUpdateForm(element, "User Is Successfully Unlocked !",
					'AdminHome.html', 'updateLockUser');
		}
	}
	function validateForm(errorList) {
		
		var lockDate = $("#lockDate").val();
		var lockUnlock = $("#lockUnlock").val();

		if ((lockDate == null || lockDate == "0" || lockDate == "")
				&& (lockUnlock == null || lockUnlock == "0" || lockUnlock == ""
						|| lockUnlock == "N" || lockUnlock == "U")) {
			errorList.push(getLocalMessage("User Is Not Locked"));
		}
		return errorList;
	}
</script>

<ol class="breadcrumb">
	<li><a href="../index.html"><span class="hide">Home</span><strong class="fa fa-home"></strong></a></li>
	<li><spring:message code="water.form.field.service" /></li>
	<li><spring:message code="" text="User Unlock" /></li>
</ol>
<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>
				<spring:message code="" text="User Unlock" />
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

			<form:form action="AdminLogin.html" method="get" class="form-horizontal">

				<h4>
					<spring:message code="" text="User Unlock"></spring:message>
				</h4>
				<div class="form-group">
					<label class="col-sm-2 control-label required-control"><spring:message code="master.loginName" text="Employee Login Name" /></label>

					<div class="col-sm-4">
						<form:input path="employeeDto.emploginname" id="emploginname" type="text" class="form-control" maxlength="25" />
					</div>
					<div class="col-sm-4">
						<button type="button" class="btn btn-primary" id="search" onclick="getLockUserDetails(this)">
							<i class="fa fa-search padding-right-5" aria-hidden="true"></i>
							<spring:message code="" text="Get Details"></spring:message>
						</button>
					</div>
				</div>

			</form:form>

		</div>
		<div class="widget-content padding">


			<form:form action="AdminLogin.html" method="post" class="form-horizontal" name="" id="adminLogin_Id">

				<h4>
					<spring:message code="" text="User Details"></spring:message>
				</h4>

				<div class="form-group">
					<label class="col-sm-2 control-label "><spring:message code="employee.lbl.fname" text="First Name" /></label>

					<div class="col-sm-4">
						<form:input path="employeeDto.empname" id="empname" type="text" class="form-control" disabled="true" />
					</div>

					<label class="col-sm-2 control-label "><spring:message code="employee.lbl.lname" text="Last Name" /></label>

					<div class="col-sm-4">
						<form:input path="employeeDto.emplname" id="emplname" type="text" class="form-control" disabled="true" />
					</div>


				</div>
				<div class="form-group">
					<label class="col-sm-2 control-label "><spring:message code="contract.label.designation" text="Designation" /></label>
					<div class="col-sm-4">
						<form:input path="employeeDto.designName" id="designName" type="text" class="form-control" disabled="true" />
					</div>

					<label class="col-sm-2 control-label "><spring:message code="contract.label.department" text="Department" /></label>

					<div class="col-sm-4">
						<form:input path="employeeDto.deptName" id="deptName" type="text" class="form-control" disabled="true" />
					</div>


				</div>
				<div class="form-group">

					<label class="col-sm-2 control-label "><spring:message code="common.master.location" text="Location" /></label>

					<div class="col-sm-4">
						<form:input path="employeeDto.location" id="location" type="text" class="form-control" disabled="true" />
					</div>

					<label class="col-sm-2 control-label "><spring:message code="contract.label.assignCounter" text="Counter" /></label>

					<div class="col-sm-4">
						<form:input path="employeeDto.counter" id="counter" type="text" class="form-control" disabled="true" />
					</div>
				</div>
				<div class="form-group">
					<label class="col-sm-2 control-label "><spring:message code="contract.label.employeeCode" text="Employee Code" /></label>

					<div class="col-sm-4">
						<form:input path="employeeDto.employeeNo" id="employeeNo" type="text" class="form-control" disabled="true" />
					</div>

					<label class="col-sm-2 control-label "><spring:message code="master.emp.mobno" text="Employee Mobile No." /></label>

					<div class="col-sm-4">
						<form:input path="employeeDto.empmobno" id="empmobno" type="text" class="form-control" disabled="true" />
					</div>


				</div>

				<h4>
					<spring:message code="" text="User Lock Details"></spring:message>
				</h4>

				<div class="form-group">
					<label class="col-sm-2 control-label "><spring:message code="" text="Lock Date" /></label>

					<div class="col-sm-4">
						<form:input path="employeeDto.lockDate" id="lockDate" type="text" class="form-control" disabled="true" />
					</div>

					<label class="col-sm-2 control-label "><spring:message code="" text="Lock-Unlock Status" /></label>

					<div class="col-sm-4">
						<form:input path="employeeDto.lockUnlock" id="lockUnlock" type="text" class="form-control" disabled="true" />
					</div>

				</div>

				<div class="text-center margin-top-10">
					<button type="button" class="btn btn-success" title="Submit" onclick="updateLockUser(this)">
						<i class="fa fa-sign-out padding-right-5" aria-hidden="true"></i>
						<spring:message code="" text="Unlock"></spring:message>
					</button>

					<button type="button" class="btn btn-warning" title="Reset" onclick="javascript:openRelatedForm('AdminLogin.html?userUnlock');">
						<i class="fa fa-undo padding-right-5" aria-hidden="true"></i>
						<spring:message code="water.btn.reset"></spring:message>
					</button>
					<apptags:backButton url="AdminHome.html"></apptags:backButton>
				</div>

			</form:form>

		</div>
	</div>
</div>
