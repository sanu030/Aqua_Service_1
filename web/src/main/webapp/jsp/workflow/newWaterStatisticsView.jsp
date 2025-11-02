<div id="onlineServices" title="D2K Application" style="display: none" class="leanmodal"></div>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<link href="assets/libs/jquery-datatables/css/dataTables.bootstrap.css" rel="stylesheet" type="text/css" />
<script src="assets/libs/jquery-datatables/js/jquery.dataTables.min.js"></script>
<script src="assets/libs/jquery-datatables/js/dataTables.bootstrap.js"></script>

<script type="text/javascript">
	/* used for show applications on dash board */
	$(document).ready(function() {

		$("#newWaterStatistics").dataTable({
			"oLanguage" : {
				"sSearch" : ""
			},
			"aLengthMenu" : [ [ 5, 10, 15, -1 ], [ 5, 10, 15, "All" ] ],
			"iDisplayLength" : 5,
			"bInfo" : true,
			"lengthChange" : true
		});
	});

	
	function viewNewWaterStatistics(reffNumber) {

		var requestData = {
			'reffNumber' : reffNumber
		}
		var URL = 'DeptDashBoard.html?generatePFormReport';
		var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
		window.open(returnData, '_blank');
	}

	function viewNewWaterFpLetter(appId) {
		window.open("NonSlumFPLetter.html?generateFPLetter&idnId=" + appId, "_blank");
	}

	function viewNewWaterRejectionLetter(appId) {
		window.open("SlumNonSlumRejectionLetter.html?generateRejectionLetter&idnId=" + appId, "_blank");
	}
</script>


<div class="widget-content padding">
	<form:form action="DeptDashBoard.html" method="post" id="DeptDashBoard">
		<jsp:include page="/jsp/tiles/validationerror.jsp" />
		<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv"></div>
		<div class="clear table-responsive ">
			<table class="table table-striped table-bordered " id="newWaterStatistics">
				<c:choose>
					<c:when test="${command.newWaterStatisticsList[0].actionMode eq 'ONLINE GENERATED CCN'}">
						<thead>
							<tr>
								<th width="20"><spring:message code="" text="Connection Code Number" /></th>
								<th width="80"><spring:message code="" text="Water Supply Zone" /></th>
								<th width="80"><spring:message code="" text="Binder" /></th>
								<th width="80"><spring:message code="" text="Folio" /></th>
								<th width="80"><spring:message code="" text="CCN Generated Date" /></th>

							</tr>
						</thead>
						<tbody>
							<c:forEach items="${command.newWaterStatisticsList}" var="newWaterStatisticsList" varStatus="status">
								<tr>
									<td class="text-center">${newWaterStatisticsList.refNumber}</td>
									<td class="text-center">${newWaterStatisticsList.wardAddress}</td>
									<td class="text-center">${newWaterStatisticsList.orgAddress}</td>
									<td class="text-center">${newWaterStatisticsList.deptName}</td>
									<td class="text-center">${newWaterStatisticsList.createdDate}</td>
								</tr>
							</c:forEach>
						</tbody>

					</c:when>
					<c:otherwise>
						<thead>
							<tr>
								<th width="20"><spring:message code="" text="Reference Number / IDN Number" /></th>
								<th width="80"><spring:message code="" text="View" /></th>

							</tr>
						</thead>
						<tbody>
							<c:forEach items="${command.newWaterStatisticsList}" var="newWaterStatisticsList" varStatus="status">
								<c:if test="${newWaterStatisticsList.actionMode eq 'Rejection Letter'}">
									<tr>
										<td class="text-center">${newWaterStatisticsList.applicationId}</td>
										<td class="text-center">
											<button type="button" class="btn btn-primary btn-sm" onClick="viewNewWaterRejectionLetter('${newWaterStatisticsList.applicationId}')" title="View">
												<i class="fa fa-eye" aria-hidden="true"></i>
											</button>
										</td>
									</tr>
								</c:if>
								<c:if test="${newWaterStatisticsList.actionMode eq 'FP Letter'}">
									<tr>
										<td class="text-center">${newWaterStatisticsList.refNumber}</td>
										<td class="text-center">
											<button type="button" class="btn btn-primary btn-sm" onClick="viewNewWaterFpLetter('${newWaterStatisticsList.applicationId}')" title="View">
												<i class="fa fa-eye" aria-hidden="true"></i>
											</button>
										</td>
									</tr>
								</c:if>
								<c:if test="${newWaterStatisticsList.actionMode eq 'P-Form'}">
									<tr>
										<td class="text-center">${newWaterStatisticsList.refNumber}</td>
										<td class="text-center">
											<button type="button" class="btn btn-primary btn-sm" onClick="viewNewWaterStatistics('${newWaterStatisticsList.refNumber}')" title="View">
												<i class="fa fa-eye" aria-hidden="true"></i>
											</button>
										</td>
									</tr>
								</c:if>


							</c:forEach>
						</tbody>
					</c:otherwise>
				</c:choose>

			</table>
		</div>
	</form:form>
</div>



