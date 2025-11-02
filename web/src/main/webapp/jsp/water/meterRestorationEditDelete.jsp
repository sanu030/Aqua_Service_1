<!-- Start JSP Necessary Tags -->
<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<script type="text/javascript" src="js/water/meterCutRestoreEditDelete.js"></script>
<link href="assets/libs/jquery-datatables/css/dataTables.bootstrap.css" rel="stylesheet" type="text/css" />
<script src="assets/libs/jquery-datatables/js/jquery.dataTables.min.js"></script>
<script src="assets/libs/jquery-datatables/js/dataTables.bootstrap.js"></script>


<script type="text/javascript" src="js/mainet/validation.js"></script>
<!-- End JSP Necessary Tags -->
<apptags:breadcrumb></apptags:breadcrumb>
<!-- Start Content here -->
<div class="content">
	<!-- Start Main Page Heading -->
	<div class="widget">
		<div class="widget-header">
			<h2>
				<strong><spring:message code="connRestoreEdit.Header" text="Connection Restoration Edit" /></strong>
			</h2>
			<div class="additional-btn">
				<a href="#" data-toggle="tooltip" data-original-title="Help"><strong class="fa fa-question-circle fa-lg"></strong><span class="hide"><spring:message code="water.Help" /></span></a>
			</div>
		</div>
		<div class="widget-content padding">
			<!-- Start Form -->
			<form:form action="MeterRestorationEditDelete.html" commandName="command" class="form-horizontal form" name="MeterRestorationEdit" id="id_MeterRestorationEdit">
				<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv" style="display: none;"></div>
				<!-- Start Validation include tag -->
				<jsp:include page="/jsp/tiles/validationerror.jsp" />
				<form:hidden path="wardWiseStatus" id="wardWiseStatus" class="form-control" />
				<form:hidden path="pendingStatus" id="restorePendingStatus" />
				<!-- End Validation include tag -->

				<div class="form-group">
					<label class="col-sm-2 control-label "><spring:message code="connCutOffEdit.conNumber" text="CCN Number" /></label>
					<div class="col-sm-4 ">
						<form:input path="meterCutOffRestorationDTO.connectionNo" cssClass="form-control" id="conNumber" readonly="" disabled="" maxlength="10" />
					</div>
					<div class="col-sm-4">
						<button type="button" class="btn btn-primary" id="search" onclick="getConnectionRestoration(this)">
							<i class="fa fa-search padding-right-5" aria-hidden="true"></i>
							<spring:message code="permanent.cutoff.getdetails"></spring:message>
						</button>

						<apptags:backButton url="AdminHome.html"></apptags:backButton>

						<button type="button" class="btn btn-warning" title="Reset" onclick="javascript:openRelatedForm('MeterRestorationEditDelete.html');">
							<i class="fa fa-undo padding-right-5" aria-hidden="true"></i>
							<spring:message code="water.btn.reset"></spring:message>
						</button>
					</div>
				</div>

				<!-- if -->
				<div id="tab1">
					<c:if test="${command.meterRestorationList.size()!=0 }">
						<div class="text-right padding-bottom-10"></div>
						<div class="table-responsive">
							<div class="table-responsive margin-top-10">
								<table class="table table-striped table-condensed table-bordered" id="id_RestoreDetailTable">
									<thead>
										<tr>
											<%-- <th><spring:message code="" text="Restore Id" /></th>
										<th><spring:message code="" text="Restore Cut Id " /></th> --%>
											<th><spring:message code="" text="Restore Reason" /></th>
											<th><spring:message code="" text="Sanction Number" /></th>
											<th><spring:message code="" text="Restore Date" /></th>
										    <th><spring:message code="" text="Binder Number" /></th>
											<th><spring:message code="" text="Folio Number" /></th>
											<th><spring:message code="" text="Action" /></th>
										</tr>
									</thead>
									<tbody>
										<c:forEach items="${command.meterRestorationList}" var="restoreList" varStatus="loop">
											<tr>

												<%-- <td align="center">${restoreList.restId}</td>
											<td align="center">${restoreList.meterCutId}</td> --%>
												<td align="center">${restoreList.meterRestoreReasonDesc}</td>
												<td align="center">${restoreList.sanctionNumber}</td>
												<td align="center"><fmt:formatDate type="date" value="${restoreList.meterRestoreDate}" pattern="dd-MM-yyyy" /></td>
												<td align="center">${command.binderNumber}</td>
												<td align="center">${command.folioNumber}</td>
												<td class="text-center">
													<button type="button" class="btn btn-warning btn-sm" title="Edit" onclick="editRestoreDetailsByRestId('${restoreList.restId}');">
														<i class="fa fa-pencil"></i>
													</button>

												</td>
											</tr>
										</c:forEach>
									</tbody>
								</table>
							</div>
						</div>
					</c:if>
				</div>
				<div id="meterRestorationEditId">
				
				
				</div>
			</form:form>



		</div>
	</div>
</div>
