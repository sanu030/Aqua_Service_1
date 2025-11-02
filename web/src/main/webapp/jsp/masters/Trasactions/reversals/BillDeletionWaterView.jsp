<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/validation.js"></script>

<link href="assets/libs/jquery-datatables/css/dataTables.bootstrap.css" rel="stylesheet" type="text/css" />
<script src="assets/libs/jquery-datatables/js/jquery.dataTables.min.js"></script>
<script src="assets/libs/jquery-datatables/js/dataTables.bootstrap.js"></script>
<script type="text/javascript" src="js/masters/trasactions/reversal/BillDeletion.js"></script>

<style>
.sectionSeperator {
	border-bottom: 1px solid #123456;
	border-top: 1px solid #123456;
}
</style>
<apptags:breadcrumb></apptags:breadcrumb>

<div class="content">

	<div class="widget">
		<div class="widget-header">
			<h2>
				<strong><spring:message code="water.billDeletionHeading" text="Bill Deletion" /></strong>
			</h2>

		</div>

		<div class="widget-content padding">


			<jsp:include page="/jsp/tiles/validationerror.jsp" />

			<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDivId" style="display: none;">
				<button type="button" class="close" onclick="closeOutErrBox()" aria-label="Close">
					<span aria-hidden="true">&times;</span>
				</button>
			</div>

			<form:form action="BillDeletion.html" class="form-horizontal form" name="BillDeletionWaterView" id="BillDeletionWaterView">
				<jsp:include page="/jsp/tiles/validationerror.jsp" />
				<div id="selectHideShow1">
					<div class="accordion-toggle ">

						<fieldset>
							<legend>
								<spring:message code="water.connectiondetails" text="Connection Details" />
							</legend>
							<form:hidden path="billDetailsDTO.billOwnerDetails.familyMainAdditionalTelescopic" id="familyMainAdditionalTelescopic" />
							<form:hidden path="billDetailsDTO.billOwnerDetails.familySubCpTelescopic" id="familySubCpTelescopic" />
							<form:hidden path="billDetailsDTO.billOwnerDetails.familySubCpNonTelescopic" id="familySubCpNonTelescopic" />
							<form:hidden path="billDetailsDTO.billOwnerDetails.mainAdditionalNonTelescopic" id="mainAdditionalNonTelescopic" />
							<form:hidden path="billDetailsDTO.billOwnerDetails.paidFlag" id="paidFlag" />
							<form:hidden path="billDetailsDTO.billOwnerDetails.billAprvFlag" id="billApproveFlag" />
							<div class="form-group">



								<label class="col-sm-2 control-label "><spring:message code="water.billDeletionDepartment" text="Department" /></label>
								<div class="col-sm-4">

									<form:input path="dept.lookUpDesc" value="${dept.getLookUpDesc()}" class="form-control" id=" " disabled="true"></form:input>

								</div>

								<label class="col-sm-2 control-label"><spring:message code="MeterReadingDTO.csCcn" text="Connection Number" /></label>

								<div class="col-sm-4">
									<form:input path="referenceNo" id="referenceNo" class="form-control " disabled="true" />
								</div>


							</div>

							<div class="form-group">
								<label class="col-sm-2 control-label"><spring:message code="helpdesk.ccn.status" text="CCN Status" /></label>
								<div class="col-sm-4">
									<form:input path="billDetailsDTO.billOwnerDetails.ccnStatus" id="ccnStatusId" class="form-control " disabled="true" />
								</div>
								<label class="col-sm-2 control-label"><spring:message code="helpdesk.ccn.billingRule" text="Billing Rule" /></label>
								<div class="col-sm-4">
									<form:input path="billDetailsDTO.billOwnerDetails.billingRule" id="billingRuleId" class="form-control " disabled="true" />
								</div>
							</div>

						</fieldset>
						<c:set var="billDetailsDTO" value="${command.billDetailsDTO}" />

						<fieldset>
							<legend>
								<spring:message code="helpdesk.meterreading.details" text="Meter Reading Details" />
							</legend>
							<div class="form-group">

								<label class="col-sm-2 control-label"><spring:message code="water.billDeletionConHolName" text="CCN Holder Name" /></label>

								<div class="col-sm-4">
									<form:input path="billDetailsDTO.billOwnerDetails.OwnerName" id="CCNHolderName" class="form-control  " disabled="true" />
								</div>

								<label class="col-sm-2 control-label"><spring:message code="water.binder.folio" text="CCN Folio/Binder No:" /></label>

								<div class="col-sm-4">
									<form:input path="billDetailsDTO.billOwnerDetails.BinderNo" id="CCNHolderName" class="form-control  " disabled="true" />
								</div>

							</div>


							<div class="form-group">



								<label class="col-sm-2 control-label"><spring:message code="water.meter.status" text="Meter Status" /></label>

								<div class="col-sm-4">
									<form:input path="billDetailsDTO.Status" id="CCNHolderName" class="form-control  " disabled="true" />
								</div>


								<label class="col-sm-2 control-label"><spring:message code="helpdesk.billdetails.cycle" text="Cycle" /></label>

								<div class="col-sm-4">
									<form:input path="billDetailsDTO.cycle" id="cycle" class="form-control  " disabled="true" />
								</div>

							</div>

							<div class="form-group">



								<label class="col-sm-2 control-label"><spring:message code="helpdesk.meterreading.finyear" text="Financial Year" /></label>

								<div class="col-sm-4">
									<form:input path="billDetailsDTO.fyear" id="fyear" class="form-control  " disabled="true" />
								</div>


							</div>

						</fieldset>

						<c:if test="${billDetailsDTO.billId ne 0}">

							<fieldset>
								<legend>
									<spring:message code="helpdesc.ccn.bllDet" text="Bill Details" />
								</legend>

								<div class="table-responsive clear" id="">
									<table id="datatables" class="table table-striped table-bordered">
										<thead>
											<tr>

												<th width="2%"><spring:message code="helpdesk.billdetails.billnumber" text="Bill Number" /></th>
												<th width="5%"><spring:message code="helpdesk.billdetails.billdate" text="Bill Date" /></th>
												<th width="5%"><spring:message code="water.billDeletionTotAmnt" text="Bill total Amount" /></th>

											</tr>
										</thead>
										<tbody>

											<c:set var="billDetailsDTO" value="${command.billDetailsDTO}" />
											<tr>

												<td class="text-center">${billDetailsDTO.billNo}</td>
												<td class="text-center">${billDetailsDTO.date}</td>
												<td class="text-center"><fmt:formatNumber type="number" maxFractionDigits="0" value="${billDetailsDTO.totalAmount}" /></td>

											</tr>

										</tbody>
									</table>

								</div>


							</fieldset>
						</c:if>
						<div class="form-group" id="">
							<apptags:textArea isMandatory="true" labelCode="Remark" path="deleteReason" maxlegnth="200" cssClass="preventSpace">
							</apptags:textArea>
						</div>
						<div class="form-group" id="">

							<div class="text-center padding-bottom-10">
								 <button type="button" class="btn btn-blue-2 " id="deleteBtn" onclick="billDeletion(this)">
									<i class="fa fa-search"></i>
									<spring:message code="water.delete" text="Delete" />
								</button> 

								<button type="button" class="btn btn-warning" title="Reset" onclick="javascript:openRelatedForm('BillDeletion.html');">
									<i class="fa fa-undo padding-right-5" aria-hidden="true"></i>
									<spring:message code="water.btn.reset"></spring:message>
								</button>


								<button type="button" class="btn btn-danger" id="btn3" onclick="window.location.href='AdminHome.html'"><spring:message code="water.btn.cancel" text="Cancel"/></button>
							</div>
						</div>

					</div>
				</div>
			</form:form>

		</div>

	</div>

</div>
