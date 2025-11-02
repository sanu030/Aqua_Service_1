<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/file-upload.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/water/newWaterConnectionForm.js"></script>
<script type="text/javascript" src="js/water/NoDuesMsRemark.js"></script>

<style>
@media print {
	@page {
		size: A4 landscape;
		margin: 0.5cm;
	}
	#left_menu {
		display: none;
	}
	.topbar {
		display: none;
	}
	#wrapper.enlarged .content-page {
		margin-left: 0px;
	}
	.content-page {
		margin-left: 280px;
		position: relative;
		padding-top: 0px;
	}
	footer {
		display: none;
	}
	#buttDiv {
		display: none;
	}
}
</style>
<apptags:breadcrumb></apptags:breadcrumb>
<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>Ms Remark</h2>
			<apptags:helpDoc url="NoDuesMsRemark.html"></apptags:helpDoc>
		</div>
		<div class="widget-content padding">
			<div class="mand-label clearfix">
				<span><spring:message code="water.fieldwith" /> <i class="text-red-1">*</i> <spring:message code="water.ismandtry" /> </span>
			</div>
		</div>
		<form:form action="NoDuesMsRemark.html" class="form-horizontal form" name="NoDuesMsRemark" id="NoDuesMsRemark">
			<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv" style="display: none;"></div>
			<jsp:include page="/jsp/tiles/validationerror.jsp" />
			<div class="panel-group accordion-toggle" id="accordion_single_collapse">
				<div id="msRemarkDiv">

					<input type="hidden" id="appId" value="${command.noDuesDto.applicationId}" /> <input type="hidden" id="taskId" value="${command.workflowActionDto.taskId}" /> <input type="hidden" id="serviceId" value="${command.serviceId}" />

					<table class="table table-bordered">
						<tbody>
							<tr>
								<th>Applicant Name:</th>
								<td>${command.applicantDetailDto.applicantFirstName}&nbsp;${command.applicantDetailDto.applicantMiddleName}&nbsp;${command.applicantDetailDto.applicantLastName}</td>
								<th>IDN No.:</th>
								<td>${command.noDuesDto.applicationId}</td>
								<th>Creation Date:</th>
								<td>${command.noDuesDto.applicationDate}</td>
							</tr>
							<tr>
								<th>Application For Issuing No Dues Certificate At:</th>
								<td colspan="5">${command.siteAddress}</td>
							</tr>
						</tbody>
					</table>
					<br />
					<c:if test="${command.processLevelVisible eq 'NoDuesMs' }">
					<button type="button" class="btn btn btn-primary" onclick="viewApplication()" id="submitdiv">
						<spring:message code="" text="Applicant Request Data" />
					</button>
					<div class="panel-group accordion-toggle padding-bottom-20" id="accordion_single_collapse">
						<c:set var="loopCount" value='0' />
						<c:if test="${not empty command.attachmentList}">
							<div class="panel panel-default">
								<div class="panel-heading">
									<h4 class="panel-title">
										<a data-toggle="collapse" class="collapsed" data-parent="#accordion_single_collapse" href="#checkListDocs"><spring:message code="checklistVerification.tableCaption" /> </a>
									</h4>
								</div>
								<div id="checkListDocs" class="panel-collapse collapse">
									<div class="panel-body">
										<div class="table-responsive">
											<table class="table table-hover table-bordered table-striped">
												<tr>
													<th><spring:message code="checklistVerification.srNo" /></th>
													<th><spring:message code="checklistVerification.document" /></th>
													<th><spring:message code="checklistVerification.fileName" /></th>
													<%-- <th><spring:message code="checklist.remark" text="Remark"/></th>  --%>
												</tr>

												<c:forEach var="singleDoc" items="${command.documentsList}" varStatus="count">

													<c:if test="${count.index eq 0}">
														<input type="hidden" value=" ${fn:length(command.documentsList)}" id="attSize">
													</c:if>
													<tr>
														<td>${count.count}</td>
														<td>${singleDoc.lookUpDesc}</td>
														<td class="row1"><c:set var="links" value="${fn:split(singleDoc.defaultVal,',')}" /> <c:forEach items="${singleDoc.defaultVal}" var="download" varStatus="status">
																<apptags:filedownload filename="${singleDoc.lookUpCode}" dmsDocId="${singleDoc.lookUpType}" filePath="${download}" actionUrl="MsRemark.html?Download"></apptags:filedownload>
															</c:forEach></td>
													</tr>
												</c:forEach>
											</table>
										</div>
									</div>
								</div>
							</div>
						</c:if>
					</div>
				</c:if>

					<div class="form-group padding-bottom-20">
						<label for="" class="col-sm-2 control-label">Site Map Uploaded<span class="mand">*</span></label>
						<c:forEach items="${command.documentList}" var="lookUp" varStatus="lk">
							<apptags:filedownload filename="${lookUp.attFname}" filePath="${lookUp.attPath}" dmsDocId="${lookUp.dmsDocId}" actionUrl="AdminHome.html?Download"></apptags:filedownload>
						</c:forEach>
					</div>

					<div class="panel-heading">
						<h4 class="panel-title">
							<a data-toggle="collapse" class="collapsed" data-parent="#accordion_single_collapse" href="#ConsumerDetails"> <spring:message code="" text="Existing CCN No Details" /></a>
						</h4>
					</div>
					<table class="table table-bordered" id="tbl2">
						<tr>
							<th class="text-center" width="2%">Sr. No.</th>
							<th class="text-center" width="9%">Connection Code (CCN)</th>
							<th class="text-center" width="15%">Secretory Name</th>
							<th class="text-center" width="9%">Case No.</th>
							<th class="text-center" width="9%">MRB No. / Folio No.</th>
							<th class="text-center" width="5%">CCN Status</th>
							<th class="text-center" width="5%">Under Section Of MMC Act</th>
							<th class="text-center" width="5%">WC Rate</th>
							<th class="text-center" width="5%">OS Bill Amount AS On Date</th>
							<th class="text-center" width="5%">Meter Size</th>
							<th class="text-center" width="5%">Connection Size</th>
							<th class="text-center" width="10%">Last Bill Date</th>
							<th class="text-center" width="10%">File Status</th>
							<th><a data-toggle="tooltip" data-placement="top" title="" class="btn btn-blue-2 btn-sm" onclick="addRow()" data-original-title="<spring:message code="water.add"/>" id="addConnection"><i class="fa fa-plus"></i></a></th>
						</tr>

						<c:choose>
							<c:when test="${command.linkDetails eq null || empty command.linkDetails}">

								<tr id="row0" class="appendableClass">

									<td><form:input type="text" class="form-control" path="" id="SrNo0" value="1" readonly="true"></form:input></td>

									<td><form:input type="text" class="form-control" path="linkDetails[0].lcOldccn" id="consumerNo0" maxlength="10" onblur="getData('0')" disabled="${command.viewMode eq 'Y' ? true : false }"></form:input></td>
									<td><form:input type="text" class="form-control" path="linkDetails[0].secretoryName" id="secretory0" readonly="true"></form:input></td>
									<td><form:input type="text" class="form-control" path="linkDetails[0].caseNo" id="caseNo0" readonly="true"></form:input></td>
									<td><form:input type="text" class="form-control" path="linkDetails[0].folioNo" id="folioNo0" readonly="true"></form:input></td>
									<td><form:input type="text" class="form-control" path="linkDetails[0].ccnStatus" id="ccnStatus0" readonly="true"></form:input></td>
									<td><form:input type="text" class="form-control" path="linkDetails[0].act" id="act0" readonly="true"></form:input></td>
									<td><form:input type="text" class="form-control" path="linkDetails[0].rate" id="rate0" readonly="true"></form:input></td>
									<td><form:input type="text" class="form-control" path="linkDetails[0].osAmount" id="osBill0" readonly="true"></form:input></td>
									<td><form:input type="text" class="form-control" path="linkDetails[0].meterSize" id="metersize0" readonly="true"></form:input></td>
									<td><form:input type="text" class="form-control" path="linkDetails[0].ccnSize" id="ccnSize0" readonly="true"></form:input></td>
									<td><form:input type="text" class="form-control" path="linkDetails[0].billDate" id="billdate0" readonly="true"></form:input></td>
									<td><form:input type="text" class="form-control" path="linkDetails[0].fileStatus" id="fileStatus0" ></form:input></td>
									<td><a data-toggle="tooltip" data-placement="top" title="" class="btn btn-danger btn-sm" data-original-title="<spring:message code="water.delete"/>" id=deleteConnection onclick="removeConnection(0)"><i class="fa fa-trash"></i></a></td>
								</tr>
							</c:when>
							<c:otherwise>
								<c:forEach var="link" varStatus="status" items="${command.linkDetails}">
									<tr id="row${status.count-1}" class="appendableClass msremark">

										<td><form:input type="text" class="form-control" path="" id="SrNo${status.count-1}" value="${status.count}" readonly="true"></form:input></td>

										<td><form:input type="text" class="form-control" path="linkDetails[${status.count-1}].lcOldccn" maxlength="10" id="consumerNo${status.count-1}" onblur="getData('${status.count-1}')" disabled="${command.viewMode eq 'Y' ? true : false }"></form:input></td>
										<td><form:input type="text" class="form-control" path="linkDetails[${status.count-1}].secretoryName" id="secretory${status.count-1}" readonly="true"></form:input></td>
										<td><form:input type="text" class="form-control" path="linkDetails[${status.count-1}].caseNo" id="caseNo${status.count-1}" readonly="true"></form:input></td>
										<td><form:input type="text" class="form-control" path="linkDetails[${status.count-1}].folioNo" id="folioNo${status.count-1}" readonly="true"></form:input></td>
										<td><form:input type="text" class="form-control" path="linkDetails[${status.count-1}].ccnStatus" id="ccnStatus${status.count-1}" readonly="true"></form:input></td>
										<td><form:input type="text" class="form-control" path="linkDetails[${status.count-1}].act" id="act${status.count-1}" readonly="true"></form:input></td>
										<td><form:input type="text" class="form-control" path="linkDetails[${status.count-1}].rate" id="rate${status.count-1}" readonly="true"></form:input></td>
										<td><form:input type="text" class="form-control" path="linkDetails[${status.count-1}].osAmount" id="osBill${status.count-1}" readonly="true"></form:input></td>
										<td><form:input type="text" class="form-control" path="linkDetails[${status.count-1}].meterSize" id="metersize${status.count-1}" readonly="true"></form:input></td>
										<td><form:input type="text" class="form-control" path="linkDetails[${status.count-1}].ccnSize" id="ccnSize${status.count-1}" readonly="true"></form:input></td>
										<td><form:input type="text" class="form-control" path="linkDetails[${status.count-1}].billDate" id="billdate${status.count-1}" readonly="true"></form:input></td>
										<td><form:input type="text" class="form-control" path="linkDetails[${status.count-1}].fileStatus" id="fileStatus${status.count-1}" readonly="true"></form:input></td>
										<td><a data-toggle="tooltip" data-placement="top" title="" class="btn btn-danger btn-sm" data-original-title="<spring:message code="water.delete"/>" id=deleteConnection onclick="removeConnection(${status.count-1})"><i class="fa fa-trash"></i></a></td>
									</tr>
								</c:forEach>
							</c:otherwise>
						</c:choose>

					</table>

					<div id="meterStolen">
						<h4>Municiple Meter Stolen/Damage Charges :</h4>
					</div>
					<table class="table table-bordered table-fixed" id="tbl_meterStolen" style="table-layout: solid #848484 !important">
						<thead>
							<tr>
								<th class="text-center" width="5%">Sr No</th>
								<th class="text-center" width="5%">CCN Number</th>
								<th class="text-center" width="5%">Amount</th>
								<th class="text-center" width="5%">Description</th>
								<th class="text-center" width="2%"><a data-placement="top" title="Add" class="btn btn-blue-2 btn-sm" data-original-title="<spring:message code="water.add"/>" id="addMeter" onclick="addTableRow('tbl_meterStolen',false)"><i class="fa fa-plus"></i></a></th>
							</tr>
						</thead>
						<tbody>
							<c:choose>
								<c:when test="${empty command.cutOffDetailsDTO.meterCutOffDetails}">
									<tr id="meter0">
										<td><form:input class="form-control" value="1" type="text" id="meterSrNo0" path="" readonly="true" /></td>
										<td><form:input path="cutOffDetailsDTO.meterStolenDetails[0].ccnNo" class="form-control text-center" type="text" id="ccnNo0" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>
										<td><form:input path="cutOffDetailsDTO.meterStolenDetails[0].cutCharge" class="form-control text-center hasDecimal" type="text" id="stolenCharge0" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>
										<td><form:input path="cutOffDetailsDTO.meterStolenDetails[0].description" class="form-control text-center" type="text" id="description0" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>
										<td class="text-center" style="white-space: nowrap"><a data-placement="top" title="Delete" class="btn btn-danger btn-sm" data-original-title="<spring:message code="water.delete"/>" id=deleteConnection onclick="deleteEntry('tbl_meterStolen',$(this),'sequence0')"><i class="fa fa-trash"></i></a></td>

									</tr>

								</c:when>
								<c:otherwise>
									<c:forEach var="link" varStatus="status" items="${command.cutOffDetailsDTO.meterCutOffDetails}">
										<tr id="meter${status.count-1}">
											<td><form:input class="form-control" value="${status.count}" type="text" id="meterSrNo${status.count-1}" path="" readonly="true" /></td>
											<td><form:input path="cutOffDetailsDTO.meterStolenDetails[${status.count-1}].ccnNo" class="form-control text-center" type="text" id="ccnNo${status.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>
											<td><form:input path="cutOffDetailsDTO.meterStolenDetails[${status.count-1}].cutCharge" class="form-control text-center hasDecimal" type="text" id="stolenCharge${status.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>
											<td><form:input path="cutOffDetailsDTO.meterStolenDetails[${status.count-1}].description" class="form-control text-center" type="text" id="description${status.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>
											<td class="text-center" style="white-space: nowrap"><a data-placement="top" title="Delete" class="btn btn-danger btn-sm" data-original-title="<spring:message code="water.delete"/>" id=deleteConnection onclick="deleteEntry('tbl_meterStolen',$(this),'sequence${status.count-1}')"><i class="fa fa-trash"></i></a></td>

										</tr>
									</c:forEach>
								</c:otherwise>
							</c:choose>
						</tbody>
					</table>
					<jsp:include page="/jsp/water/FraudulentAndMisuse.jsp"></jsp:include>
					<div class="form-group padding-top-20" id="remarkId">
					<c:forEach var="remarks" items="${command.remarkList}" varStatus="status">
						
							<label for="" class="col-sm-2 control-label "><spring:message code="" text="${command.desgnNameList[status.index]} Remark" /></label>
							<div class="col-sm-10">
								<input type="text" value="${command.remarkList[status.index]}" class="form-control margin-bottom-5" readonly="readonly" />
							</div>
						
					</c:forEach>
				</div>

					<form:hidden path="" value="${command.noDuesDto.locId}" id="connectionLocID" />
					<c:if test="${command.viewMode ne 'Y'}">
						<%-- <form:hidden path="workflowActionDto.decision" value="APPROVED" />
					<div class="form-group padding-top-20">
						<apptags:textArea labelCode="workflow.checkAct.remark" path="workflowActionDto.comments" isMandatory="true" cssClass="mandColorClass comment" />
					</div> --%>
						<apptags:CheckerActionForNewWater hideUpload="true" hideForward="true" hideFinalRejection="true" hideRejection="true"></apptags:CheckerActionForNewWater>

						<div class="text-center">
							<button type="button" class="btn btn-blue-2" onclick="saveMsRemark(this)" id="submitdiv">
								<spring:message code="water.btn.submit" />
							</button>
							<input type="button" class="btn btn-danger" onclick="window.location.href='AdminHome.html'" value="<spring:message code="water.btn.cancel"/>" />
							<button onclick="window.print();" class="btn btn-primary hidden-print">
								<i class="fa fa-print"></i>
								<spring:message code="" text="Print" />
							</button>
						</div>
					</c:if>
				</div>
			</div>
		</form:form>
	</div>
</div>
