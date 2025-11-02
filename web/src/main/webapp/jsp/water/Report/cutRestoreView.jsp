<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/file-upload.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>

<script>
function searchCcn() {
	var appId = $("#csCcn").val();
	var errorList = [];

	if (appId == "" || appId == undefined) {
		errorList.push("Please enter the Connection Number");
	}
	if (appId.length < 10) {
		errorList.push("Connection Number should contain 10 digits");
	}


	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);

	} else {
		var requestData = {
			"csCcn" : appId
		};
		var URL = 'CutRestoreView.html?getMeterCutRestorationDetails';
		var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
		var divName = '#validationDiv';
		$(divName).removeClass('ajaxloader');
		$(divName).html(returnData);
		$(divName).show();
		$("#csCcn").val(appId);
	}
}
</script>

<div id="validationDiv">
	<!-- Start Content here -->

	<div class="content">
		<div class="widget">
			<div class="widget-header">
				<h2>Cut Restore View</h2>
				<apptags:helpDoc url="CutRestoreView.html"></apptags:helpDoc>
			</div>
			<div class="widget-content padding">
				<div class="mand-label clearfix">
					<span><spring:message code="water.fieldwith" /> <i class="text-red-1">*</i> <spring:message code="water.ismandtry" /> </span>
				</div>
				<form:form action="CutRestoreView.html" class="form-horizontal form" name="cutRestoreView" id="cutRestoreView">
					<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv" style="display: none;"></div>
					<jsp:include page="/jsp/tiles/validationerror.jsp" />


					<div class="form-group">
						<label class="col-sm-2 control-label required-control" for="applicantTitle"><spring:message code="" text="Connection Number" /></label>
						<div class="col-sm-4">
							<form:input name="" class="form-control " maxlength="15" id="csCcn" type="text" value="" path="" />
						</div>
						<div class="col-sm-2">
							<button type="button" class="btn btn-success" id="search" onclick="searchCcn()">
								<spring:message code="" text="Search" />
							</button>
						</div>
					</div>

					<c:if test="${command.cutOffRestorationDTO.size()!=0 }">
						<div class="text-right padding-bottom-10"></div>

						<div class="table-responsive">
							<div class="table-responsive margin-top-10">
								<table class="table table-striped table-condensed table-bordered" id="id_customerTable">
									<thead>
										<tr>
											<th><spring:message code="" text="Cut-Off / Restore Reason" /></th>
											<th><spring:message code="" text="Cut-Off / Restore Date" /></th>
											<th><spring:message code="" text="Cut-Off / Restore Reading" /></th>
											<th><spring:message code="" text="Binder Number" /></th>
											<th><spring:message code="" text="Folio Number" /></th>
											<th><spring:message code="" text="Sanction Number" /></th>
											<th><spring:message code="" text="Meter No" /></th>
											<th><spring:message code="" text="Meter Make" /></th>
											<th><spring:message code="" text="Meter Size" /></th>
											<th><spring:message code="" text="Meter Ownership" /></th>
											<th><spring:message code="" text="Cut Off / Restore Status" /></th>
											<th><spring:message code="" text="Created By" /></th>
											<th><spring:message code="" text="Approve By" /></th>
										</tr>
									</thead>

									<tbody>

										<c:forEach items="${command.cutOffRestorationDTO }" var="billList" varStatus="loop">
											<tr>

												<td align="center">${billList.cutOffReasonDesc}</td>
												<td align="center"><fmt:formatDate type="date" value="${billList.meterCutOffDate}" pattern="dd-MM-yyyy" /></td>
												<td align="center">${billList.cutResRead}</td>
												<td align="center">${command.binderNumber}</td>
												<td align="center">${command.folioNumber}</td>
												<td align="center">${billList.sanctionNumber}</td>
												<td align="center">${billList.meterNo}</td>
												<td align="center">${billList.mmMtrMake}</td>
												<td align="center">${billList.consumerMeterSize}</td>
												<td align="center">${billList.mmOwnership}</td>
												<td align="center">${billList.cutRestoreStatus}</td>
												<td align="center">${billList.remark}</td>
												<td align="center">${billList.approvedBy}</td>
											</tr>
										</c:forEach>
									</tbody>
								</table>
							</div>
						</div>
					</c:if>


				</form:form>
			</div>
		</div>
	</div>
</div>









