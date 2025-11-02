<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<script type="text/javascript" src="js/mainet/file-upload.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>

<script>
	$(document).ready(function(e) {
		commonData();
	});

	function Proceed(element) {
		var errorList = [];
		var mrdDate = $("#mrdDate").val();
		var finYear = $("#finYear").val();
		var mtrReading = $("#mtrReading").val();
		var remark = $("#remark").val();
		var cycleType = $("#cycleType").val();
		var mtrStatus = $("#mtrStatus").val();
		var remark = $("#remark").val();
		if (mrdDate == "")
			errorList.push("Please Select Meter Reading Date");
		if (finYear == "" || finYear == "0")
			errorList.push("Please Select Finacial Year");
		if (mtrReading == "")
			errorList.push("Please Enter Meter Reading");
		if (cycleType == "" || cycleType == "0")
			errorList.push("Please Select cycle");
		if (mtrStatus == "" || mtrStatus == "0")
			errorList.push("Please Select Meter Status");
		if (mtrReading == "")
			errorList.push("Please Enter Remark");

		if (errorList.length > 0) {
			$("#errorDiv").show();
			displayErrorsOnPage(errorList);
		} else {
			var status = saveOrUpdateForm(element, getLocalMessage('Form submitted Successfully'), 'ManualMeterReading.html', 'saveMeterReading');
			return status;
		}
	}

	function checkMeterReadingExist(element) {
		var cycleId = $("#cycleType").val();
		var fyYearId = $("#finYear").val();
		if (cycleId != "" && fyYearId != "") {
			var formName = "manualMeterReading";
			var theForm = '#' + formName;
			var requestData = {};
			requestData = __serializeForm(theForm);
			var URL = 'ManualMeterReading.html?checkMeterReadingExist';
			//var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
			var returnData = __doAjaxRequestValidationAccor(element, URL, 'POST', requestData, false, 'html');
			var divName = '#validationDiv';
			$(divName).removeClass('ajaxloader');
			$(divName).html(returnData);
			$(divName).show();
			if ($("#validationerror_errorslist").length != 0) {
				$("#mrdDate").val("");
			} else {
				$("#mrdDate").each(function() {
					var fieldValue = $(this).val();
					if (fieldValue.length > 10) {
						$(this).val(fieldValue.substr(0, 10));
					}
				});
			}
		}

	}

	function searchMeterReading() {

		var ccn = $("#ccnNo").val();
		var divName = '.content-page';
		var data = {
			"csCcn" : ccn
		}
		var ajaxResponse = doAjaxLoading('ManualMeterReading.html?getCcnMeterDetail', data, 'html', divName);
		$(divName).removeClass('ajaxloader');
		$(divName).html(ajaxResponse);
		$("#ccnNo").val(ccn);
		commonData();
		prepareTags();
	}

	function commonData() {
		if ($("#ccnName").val() != "") {
			$("#id_search").hide();
			$("#searchResult").show();
			$("#ccnNo").prop("readonly", true);
		} else {
			$("#searchResult").hide();
			$("#id_search").show();
		}

		$(".lessthancurrdate").datepicker("destroy")
		var startDate = $("#readingStartDate").val();
		var endDate = $("#readingEndDate").val();
		$('.lessthancurrdate').datepicker({
			dateFormat : 'dd/mm/yy',
			changeMonth : true,
			changeYear : true,
			minDate : startDate,
			maxDate : endDate
		});

		$("#mtrStatus option").filter(function() {
			var optn = $(this).attr("code")
			return optn === "RNR" || optn === "PER" || optn === "TPR" || optn === "MLS";
		}).remove();
	}
</script>

<div id="validationDiv">
	<apptags:breadcrumb></apptags:breadcrumb>

	<!-- Start Content here -->
	<div class="content">

		<!-- Start info box -->
		<div class="widget">

			<div class="widget-header">
				<h2>
					<spring:message code="" text="Manual Mobile Meter Reading Entry" />
				</h2>
				<div class="additional-btn">
					<a href="#" data-toggle="tooltip" data-original-title="Help"><i class="fa fa-question-circle fa-lg"></i></a>
				</div>
			</div>

			<div class="widget-content padding">
				<div class="mand-label clearfix">
					<span> <i class="text-red-1"><spring:message code="water.mand" /></i>
					</span>
				</div>
				<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv"></div>
				<jsp:include page="/jsp/tiles/validationerror.jsp" />
				<form:form action="ManualMeterReading.html" method="post" class="form-horizontal" name="ManualMeterReading" id="manualMeterReading">
					<form:hidden path="" id="readingStartDate" value="${command.readingStartDate}" />
					<form:hidden path="" id="readingEndDate" value="${command.readingEndDate}" />
					<div class="form-group ">
						<label class="col-sm-2 control-label required-control" for=""><spring:message code="water.ConnectionNo" text="CCN" /></label>
						<div class="col-sm-4">
							<form:input path="mblMtrReadingDto.connectionNumber" cssClass="form-control required-control" id="ccnNo" maxlength="12" />
						</div>
					</div>

					<div class="text-center padding-bottom-10" id="id_search">
						<button type="button" class="btn btn-blue-2" title="View" onclick="searchMeterReading()">
							<i class="fa fa-eye margin-right-5" aria-hidden="true"></i>
							<spring:message code="" text="search" />
						</button>
						<button type="button" class="btn btn-warning" onclick="javascript:openRelatedForm('ManualMeterReading.html');">
							<spring:message code="" text="Reset" />
						</button>
					</div>
					<div class="searchResult">
						<table class="table table-bordered" id="tbl2">

							<tbody>
								<tr>
									<td width="50%" class="text-left"><spring:message code="" text="Previous Meter Reading" /></td>
									<td class="text-center">${command.mblMtrReadingDto.previousReading}</td>
								</tr>
								<tr>
									<td width="50%" class="text-left"><spring:message code="" text="Previous Reading Date" /></td>
									<td class="text-center">${command.mblMtrReadingDto.previousReadingDate}</td>
								</tr>
								<tr>
									<td width="50%" class="text-left"><spring:message code="" text="Previous Meter Status" /></td>
									<td class="text-center">${command.mblMtrReadingDto.previousMeterStatus}</td>
								</tr>
								<tr>
									<td width="50%" class="text-left"><spring:message code="" text="Previous Gap Code" /></td>
									<td class="text-center">${command.mblMtrReadingDto.previousGapCode}</td>
								</tr>

							</tbody>
						</table>


						<div class="form-group padding-top-20">
							<label class="control-label col-sm-2"><spring:message code="" text="CCN Name" /><span class="mand">*</span></label>
							<div class="col-sm-4 ">
								<form:input path="csmrInfo.csName" cssClass="form-control required-control" id="ccnName" readonly="true" />
							</div>
							<label class="control-label col-sm-2"><spring:message code="" text="Connection Category" /><span class="mand">*</span></label>
							<div class="col-sm-4 ">
								<form:input path="csmrInfo.ccnCategoryDesc" cssClass="form-control required-control" id="csCategory" readonly="true" />
							</div>
						</div>

						<div class="form-group ">
							<label class="control-label col-sm-2"><spring:message code="" text="Connection Size" /><span class="mand">*</span></label>
							<div class="col-sm-4 ">
								<form:input path="csmrInfo.ccnSizeDesc" cssClass="form-control required-control" id="csSize" readonly="true" />
							</div>
							<label class="control-label col-sm-2"><spring:message code="" text="Meter Size" /><span class="mand">*</span></label>
							<div class="col-sm-4 ">
								<form:input path="csmrInfo.csGisRef" cssClass="form-control required-control" id="mtrSize" readonly="true" />
							</div>
						</div>

						<div class="form-group ">
							<label class="control-label col-sm-2"><spring:message code="" text="Meter Number" /><span class="mand">*</span></label>
							<div class="col-sm-4 ">
								<form:input path="csmrInfo.meterNo" cssClass="form-control required-control" id="mtrNo" readonly="true" />
							</div>
							<label class="control-label col-sm-2"><spring:message code="" text="Frequency" /><span class="mand">*</span></label>
							<div class="col-sm-4">
								<form:input path="csmrInfo.frequency" cssClass="form-control required-control" id="frequency" disabled="true" />
							</div>
						</div>

						<div class="form-group ">
							<label class="control-label col-sm-2"><spring:message code="" text="Zone" /><span class="mand">*</span></label>
							<div class="col-sm-4 ">
								<form:input path="csmrInfo.csCodDwzId1" cssClass="form-control required-control" id="zone" readonly="true" />
							</div>
							<label class="control-label col-sm-2"><spring:message code="" text="Binder" /><span class="mand">*</span></label>
							<div class="col-sm-4 ">
								<form:input path="csmrInfo.csCodDwzId2" cssClass="form-control required-control" id="binder" readonly="true" />
							</div>
						</div>
						<div class="form-group ">

							<label class="control-label col-sm-2"><spring:message code="" text="Folio" /><span class="mand">*</span></label>
							<div class="col-sm-4 ">
								<form:input path="csmrInfo.csCodDwzId3" cssClass="form-control required-control" id="folio" readonly="true" />
							</div>
						</div>

						<div class="form-group">
							<label class="control-label col-sm-2"><spring:message code="water.cycle" /><span class="mand">*</span></label>
							<div class="col-sm-4">
								<form:select path="mblMtrReadingDto.cmrCycleId" class="form-control mandColorClass" id="cycleType" onchange="checkMeterReadingExist(this)" data-rule-required="true">
									<form:option value="">Select</form:option>
									<c:forEach items="${command.mrCycle}" var="lookUp">
										<form:option value="${lookUp.lookUpId}">${lookUp.lookUpDesc}</form:option>
									</c:forEach>
								</form:select>
							</div>
							<label class="control-label col-sm-2"><spring:message code="water.finYear" /><span class="mand">*</span></label>
							<div class="col-sm-4 ">
								<form:select path="mblMtrReadingDto.financialYearId" cssClass="form-control" class="form-control mandColorClass" id="finYear" data-rule-required="true" onchange="checkMeterReadingExist(this)">
									<form:option value="">Select</form:option>
									<c:forEach items="${command.financialYrList}" var="lookUp">
										<form:option value="${lookUp.id}">${lookUp.text}</form:option>
									</c:forEach>
								</form:select>
							</div>
						</div>

						<div class="form-group ">
							<label class="control-label col-sm-2"><spring:message code="" text="Current Reading" /><span class="mand">*</span></label>
							<div class="col-sm-4 ">
								<form:input path="mblMtrReadingDto.meterReading" cssClass="form-control required-control hasNumber" id="mtrReading" maxlength="10" />
							</div>
							<label class="control-label col-sm-2"><spring:message code="" text="Current Status" /><span class="mand">*</span></label>
							<div class="col-sm-4 ">
								<c:set var="baseLookupCode" value="MST" />
								<form:select path="mblMtrReadingDto.meterStatus" class="form-control" id="mtrStatus">
									<form:option value="">Select</form:option>
									<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
										<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpCode}</form:option>
									</c:forEach>
								</form:select>
							</div>
						</div>

						<div class="form-group ">
							<label class="control-label col-sm-2"><spring:message code="" text="Meter Reading Date" /><span class="mand">*</span></label>
							<div class="col-sm-4">
								<div class="input-group">
									<form:input path="mblMtrReadingDto.mobileReadingDate" type="text" id="mrdDate" class="lessthancurrdate form-control" readonly='true' onchange="checkMeterReadingExist(this)"></form:input>
									<label for="datepicker" class="input-group-addon"><i class="fa fa-calendar"></i></label>
								</div>
							</div>
							<%-- 	<div class="col-sm-4 ">
							<form:input path="" cssClass="form-control required-control" id="mtrReadingDate" />
						</div> --%>
							<label class="control-label col-sm-2"><spring:message code="" text="Remark" /><span class="mand">*</span></label>
							<div class="col-sm-4 ">
								<form:input path="mblMtrReadingDto.remarks" cssClass="form-control required-control" id="remark" maxlength="80" />
							</div>
						</div>

						<div class="form-group padding-top-20">
							<label for="" class="col-sm-2 control-label"> <spring:message code="" text="Upload Image" /><span class="mand">*</span></label>
							<div class="col-sm-4">
								<apptags:formField fieldType="7" labelCode="" hasId="true" fieldPath="commonFileAttachment[0]" isMandatory="false" showFileNameHTMLId="true" fileSize="CHECK_COMMOM_MAX_SIZE" maxFileCount="CHECK_LIST_MAX_COUNT" validnFunction="CHECK_LIST_VALIDATION_EXTENSION_AQUA" currentCount="1" />


							</div>
						</div>

						<div class="text-center">
							<button type="button" class="btn btn-blue-2" onclick="Proceed(this)" id="submitdiv">
								<spring:message code="water.btn.submit" />
							</button>
							<input type="button" class="btn btn-danger" onclick="window.location.href='AdminHome.html'" value="<spring:message code="water.btn.cancel"/>" />
						</div>
					</div>
				</form:form>
			</div>
		</div>
	</div>
</div>
