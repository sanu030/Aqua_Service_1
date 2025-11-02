<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<link href="assets/libs/jquery-datatables/css/dataTables.bootstrap.css" rel="stylesheet" type="text/css" />
<script src="assets/libs/jquery-datatables/js/jquery.dataTables.min.js"></script>
<script src="assets/libs/jquery-datatables/js/dataTables.bootstrap.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/water/priorTo2001BillEditDetail.js"></script>
<script type="text/javascript" src="js/mainet/file-upload.js"></script>

<!-- End JSP Necessary Tags -->
<apptags:breadcrumb></apptags:breadcrumb>
<!-- Start Content here -->
<div class="content">
	<!-- Start Main Page Heading -->
	<div class="widget">
		<div class="widget-header">
			<h2>
				<strong><spring:message code="water.prior2001.Header" text="Prior To 2001/2002 Data Entry Edit" /></strong>
			</h2>
			<div class="additional-btn">
				<a href="#" data-toggle="tooltip" data-original-title="Help"><strong class="fa fa-question-circle fa-lg"></strong><span class="hide"><spring:message code="water.Help" /></span></a>
			</div>
		</div>
		<div class="widget-content padding">
			<!-- Start Form -->
			<form:form action="PriorTo2001BillDetailEdit.html" commandName="command" class="form-horizontal form" name="" id="priorTo2001BillDetailEdit">
				<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv" style="display: none;"></div>
				<jsp:include page="/jsp/tiles/validationerror.jsp" />
				<form:hidden path="flag" id="flag" />
				<!-- End Validation include tag -->


				<div class="form-group">
					<label class="col-sm-2 control-label "><spring:message code="oldCcnMaster.oldCcnNumber" text="CCN Number" /></label>
					<div class="col-sm-4 ">
						<form:input path="" cssClass="form-control" id="oldCcnNumber" readonly="" disabled="" maxlength="10" />
					</div>
					<div class="col-sm-4">
						<button type="button" class="btn btn-primary" id="search" onclick="viewConnectionDetails(this)">
							<i class="fa fa-search padding-right-5" aria-hidden="true"></i>
							<spring:message code="permanent.cutoff.getdetails"></spring:message>
						</button>
						<apptags:backButton url="AdminHome.html"></apptags:backButton>
						<button type="button" class="btn btn-warning" title="Reset" onclick="javascript:openRelatedForm('PriorTo2001BillDetailEdit.html');">
							<i class="fa fa-undo padding-right-5" aria-hidden="true"></i>
							<spring:message code="water.btn.reset"></spring:message>
						</button>
					</div>
				</div>

				<div id="showPriorTo2001BillDetails">
					<h4>
						<spring:message code="water.prior2001.heading1" text="Prior To 2001/2002 Connection Details" />
					</h4>
					<div class="form-group">
						<label for="" class="col-sm-2 control-label"><spring:message code="water.prior2011.ccnStatus" text="CCN Status" /></label>
						<div class="col-sm-4">
							<form:input name="" path="oldCcnMaster.oldCcnStatus" class="form-control" type="text" value="" readonly="true" />
						</div>
						<label for="" class="col-sm-2 control-label"><spring:message code="water.prior2001.binder" text="Binder" /></label>
						<div class="col-sm-4">
							<form:input name="" class="form-control" type="text" value="" readonly="true" path="oldCcnMaster.oldCcnBinder" />
						</div>
					</div>
					<div class="form-group">
						<label for="" class="col-sm-2 control-label"><spring:message code="water.prior2001.folio" text="Folio" /></label>
						<div class="col-sm-4">
							<form:input name="" class="form-control" type="text" value="" readonly="true" path="oldCcnMaster.oldCcnFolio" />
						</div>
						<label for="" class="col-sm-2 control-label"><spring:message code="water.prior2001.sacNumber" text="Sac Number" /></label>
						<div class="col-sm-4">
							<form:input name="" class="form-control" type="text" value="" readonly="true" path="oldCcnMaster.oldSacNo" />
						</div>
					</div>
					<div class="form-group">
						<label for="" class="col-sm-2 control-label"><spring:message code="water.prior2001.name" text="Name" /></label>
						<div class="col-sm-4">
							<form:input name="" class="form-control" type="text" value="" readonly="true" path="oldCcnMaster.oldCcnName" />
						</div>
						<label for="" class="col-sm-2 control-label"><spring:message code="water.prior2001.address" text="Address" /></label>
						<div class="col-sm-4">

							<form:textarea name="" type="text" class="form-control mandColorClass" path="oldCcnMaster.completeAddress" id="plumAddress" data-rule-required="true" data-rule-maxlength="400" readonly="true"
								rows="10" cols="70" />
						</div>
					</div>
					<div class="form-group">
						<label for="" class="col-sm-2 control-label"><spring:message code="water.prior2001.cutOff" text="Cutoff Date" /></label>
						<div class="col-sm-4">
							<!-- cut of date field is not added fix it now. -->
							<!-- Manish Chaurasiya-->
							<fmt:formatDate type="date" value="${command.oldCcnMaster.oldCcnCutdate}" pattern="dd-MM-yyyy" var="cutDates" />
							<form:input name="" class="form-control" type="text" readonly="true" path="" value="${cutDates}" />
						</div>
						<label for="" class="col-sm-2 control-label"><spring:message code="water.prior2001.section" text="Section" /></label>
						<div class="col-sm-4">
							<form:input name="" class="form-control" type="text" value="" readonly="true" path="oldCcnMaster.oldSecCode" />

						</div>
					</div>
					<div class="form-group">
						<label for="" class="col-sm-2 control-label"><spring:message code="water.prior2001.oldBinderNumber" text="Old Binder Number" /></label>
						<div class="col-sm-4">
							<form:input name="" id="oldbinderno" class="form-control hasNumber" type="text" maxlength="3" value="" path="oldCcnMaster.updateOldCcnBinder" readonly="true" />
						</div>
						<label for="" class="col-sm-2 control-label"><spring:message code="water.prior2001.oldFolioNumber" text="Old Folio Number" /></label>
						<div class="col-sm-4">
							<form:input name="" id="oldfoliono" class="form-control hasNumber" type="text" value="" maxlength="3" path="oldCcnMaster.updatedOldCcnFolio" readonly="true" />
						</div>
					</div>
					<div class="form-group">
						<label for="" class="col-sm-2 control-label"><spring:message code="water.prior2001.accountAuditNumber" text="Account Audit Number" /></label>
						<div class="col-sm-4">
							<form:input name="" class="form-control" id="auditnumber" maxlength="15" type="text" value="" path="oldCcnMaster.auditNumber" readonly="true" />
						</div>
						<label for="" class="col-sm-2 control-label"> <spring:message code="water.prior2001.accountAuditDate" text="Account Audit Date" />
						</label>
						<div class="col-sm-4">
							<!--START- Defect-12784 -Timestamp Remove Field Add-28-05-19--Manish Chaurasiya  -->
							<fmt:formatDate type="date" value="${command.oldCcnMaster.auditDate}" pattern="dd-MM-yyyy" var="auditDate" />
							<form:input name="" class="form-control" type="text" readonly="true" path="" value="${auditDate}" id="mrdDate" />
						</div>
					</div>
					<!--START- Defect-12784 -Remark Field Add-28-05-19--Manish Chaurasiya  -->
					<div class="form-group">
						<label for="" class="col-sm-2 control-label"><spring:message code="water.prior2011.remark" text="Remark" /><span class="mand">*</span> </label>
						<div class="col-sm-4">
							<form:input name="" class="form-control" id="remarkId" type="text" value="" path="remarks" maxlength="200" />
						</div>
					</div>
					<!-- End-- Defect-12784-->

					<!--  -->
					<form:hidden path="listSize" id="listSize" />
					<form:hidden path="oldCcnMaster.oldSecId" id="sectionAct" />
					<div class="panel-body">
						<c:set var="d" value="0" scope="page" />
						<table id="billTable" class="table table-bordered ">
							<tr>
								<th width="14%" class="text-center"><spring:message code="water.prior2001.outstandingBillType" text="OutStanding Bill Type" /></th>
								<th width="8%" class="text-center"><spring:message code="water.prior2001.periodYear" text="Period Year" /></th>
								<th class="text-center"><spring:message code="water.prior2001.periodMonth" text="Period Month" /></th>
								<th class="text-center"><spring:message code="water.prior2001.waterCharges" text="Water Charges(Rs.)" /></th>
								<th class="text-center"><spring:message code="water.prior2001.sewerageCharges" text="Sewerage Charges(Rs.)" /></th>
								<th class="text-center"><spring:message code="water.prior2001.meterRent" text="Meter Rent(Rs.)" /></th>
								<th class="text-center"><spring:message code="water.prior2001.additionalCharges" text="Additional Charges" /></th>
								<th class="text-center"><spring:message code="water.prior2001.osAmount" text="O/S Amount" /></th>
								<th class="text-center"><spring:message code="water.prior2001.demandRegisterPage" text="Demand Register/Page" /></th>
								<th class="text-center"><spring:message code="water.uploadText" text="Upload" /></th>
								<th class="text-center"><spring:message code="" text="Delete" /></th>
							</tr>
							<c:forEach var="dataList" items="${command.billList}" varStatus="status">
								<tr class="billDetails">
									<td><c:set var="baseLookupCode" value="OBT" /> <form:select path="billList[${status.index}].billType" class="form-control" id="billType${status.index}" disabled="true">
											<form:option value="0">Select</form:option>
											<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
												<form:option value="${lookUp.lookUpId}">${lookUp.lookUpDesc}</form:option>
											</c:forEach>
										</form:select></td>
									<td><form:input name="" id="billYear${status.index}" maxlength="4" class="form-control hasNumber" type="text" value="" path="billList[${status.index}].billYear" disabled="true" /></td>
									<td><c:set var="baseLookupCode" value="MON" /> <form:select path="billList[${status.index}].billMonth" class="form-control" id="billMonth${status.index}" disabled="true">
											<form:option value="0">Select</form:option>
											<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
												<form:option value="${lookUp.lookUpId}">${lookUp.lookUpCode}</form:option>
											</c:forEach>
										</form:select></td>
									<td><fmt:formatNumber type="number" value="${dataList.waterCharges}" groupingUsed="false" maxFractionDigits="0" minFractionDigits="0" var="waterCharges" /> <form:input name=""
											id="waterCharges${status.index}" class="watertotalAmount form-control hasNumber" type="text" value="${waterCharges}" onchange="totalWaterBill(${status.index})"
											path="billList[${status.index}].waterCharges" maxlength="10" /></td>

									<td><fmt:formatNumber type="number" value="${dataList.sewerageCharges}" groupingUsed="false" maxFractionDigits="0" minFractionDigits="0" var="sewerageCharges" /> <form:input name=""
											id="sewerageCharges${status.index}" class="sewragetotalAmount form-control hasNumber" type="text" value="${sewerageCharges}" onchange="totalSewerage(${status.index})"
											path="billList[${status.index}].sewerageCharges" maxlength="10" /></td>

									<td><fmt:formatNumber type="number" value="${dataList.meterRent}" groupingUsed="false" maxFractionDigits="0" minFractionDigits="0" var="meterRent" /> <form:input name=""
											id="meterRent${status.index}" class="totMetAmount form-control hasNumber" type="text" value="${meterRent}" onchange="totalMeter(${status.index})" path="billList[${status.index}].meterRent"
											maxlength="10" /></td>

									<td><fmt:formatNumber type="number" value="${dataList.additionalCharge}" groupingUsed="false" maxFractionDigits="0" minFractionDigits="0" var="additionalCharge" /> <form:input name=""
											id="additionalCharge${status.index}" class="totAddAmount form-control hasNumber" type="text" value="${additionalCharge}" onchange="totalAdtionalchrgs(${status.index})"
											path="billList[${status.index}].additionalCharge" disabled="true" /></td>
									<td><form:input name="" id="totalAmount${status.index}" class="totForOsAmount form-control hasNumber" type="text" value="" onchange="totalAmount(${status.index})" readonly="true"
											path="billList[${status.index}].totalAmount" /></td>
									<td><form:input name="" id="demandRegister${status.index}" class="form-control" type="text" value="" path="billList[${status.index}].demandRegister" disabled="true" /></td>
									
									<td><apptags:formField fieldType="7" fieldPath="billList[${status.index}].documentList[${status.index}].uploadedDocumentPath" labelCode="" currentCount="${status.index}"
											showFileNameHTMLId="true" fileSize="WORK_COMMON_MAX_SIZE" isMandatory="false" maxFileCount="CHECKLIST_MAX_UPLOAD_COUNT" folderName="${status.index}"
											validnFunction="ALL_UPLOAD_VALID_EXTENSION" /></td>
									<td class="text-center vertical-align-middle"><form:checkbox path="billList[${status.index}].billDeleteId" value="" id="billDeleteId${status.index}" onclick="setFlagForBillDeletion('billDeleteId',${status.index})"/></td>
								</tr>
							</c:forEach>
							<c:set var="d" value="${d + 1}" scope="page" />
							<tr>
								<th colspan="3" class="text-center padding-top-10">Total</th>
								<td><form:input name="" class="form-control" type="text" value="" readonly="true" id="totalWaterCharge" path="tbWtPriorbillDTO.totalWaterCharge" /></td>
								<td><form:input name="" class="form-control" type="text" value="" readonly="true" id="totalSewrageCharge" path="tbWtPriorbillDTO.totalSewrageCharge" /></td>
								<td><form:input name="" class="form-control" type="text" value="" readonly="true" id="totalMeterRent" path="tbWtPriorbillDTO.totalMeterRent" /></td>
								<td><form:input name="" class="form-control" type="text" value="" readonly="true" id="totalAdditionalCharge" path="tbWtPriorbillDTO.totalAdditionalCharge" /></td>
								<td><form:input name="" class="form-control" type="text" value="" readonly="true" id="totalOutstandingAmount" path="tbWtPriorbillDTO.totalOutstandingAmount" /></td>
								<td>&nbsp;</td>
							</tr>
						</table>

						<!--  -->

						<div class="text-center padding-bottom-20" id="divSubmit">
							<button type="button" class="btn btn-success" onclick="saveBillEditData(this)" id="submit">
								<spring:message code="water.btn.submit" />
							</button>
							<input type="button" class="btn btn-danger" onclick="window.location.href='AdminHome.html'" value="Cancel" />
						</div>



					</div>
				</div>


			</form:form>
		</div>
	</div>
</div>
