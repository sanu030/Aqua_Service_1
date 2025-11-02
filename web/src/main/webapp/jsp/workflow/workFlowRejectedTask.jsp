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
	$(document).ready(function() {
		prepareTags();
		var table = $('#workFlowRejectedTaskTable').DataTable({
			"oLanguage" : {
				"sSearch" : ""
			},
			"aLengthMenu" : [ [ 5, 10, 15, -1 ], [ 5, 10, 15, "All" ] ],
			"iDisplayLength" : 5,
			"bInfo" : true,
			"lengthChange" : true,
			"bPaginate" : true,
			"bFilter" : true,
			"destroy" : true,
		});
	});


	function dashboardViewHistory(appId, servName, appDate, workflowReqId) {
		
		var divName = '#dashBoardDiv';
		var requestData = {
			"appId" : appId,
			"appDate" : appDate,
			"servName" : servName,
			"workflowReqId" : workflowReqId
		};
		var response = __doAjaxRequest(
				'DeptDashBoard.html?viewFormHistoryDetails', 'post',
				requestData, false, 'html');
		$('#taskDiv').html(response);
	}
</script>
<div id="workFlowRejectedTask">
	<table class="table table-bordered myTable" id="workFlowRejectedTaskTable">
		<thead>
			<tr>
				<th width="5%" align="right"><spring:message code="" text="Reference No." /></th>
				<th width="5%" align="center"><spring:message code="" text="Service Name" /></th>
				<th width="5%" align="center"><spring:message code="" text="Status" /></th>
				<th width="5%" align="center"><spring:message code="" text="Remarks" /></th>
				<th width="5%" align="center"><spring:message code="" text="Rejected Date" /></th>
				<td  width="5%" align="center"><spring:message code="" text="Action" /></td>
			</tr>
		</thead>
		<tbody>
			<c:forEach items="${rejectedList}" var="rejectedTaskList" varStatus="status">
				<tr>
					<td align="center">
					<c:choose>
							<c:when test="${not empty rejectedTaskList.referenceId}">
							${rejectedTaskList.referenceId}
							<c:set var="uniqId" value="${rejectedTaskList.referenceId}" scope="page" />
						</c:when>
							<c:otherwise>
							${rejectedTaskList.applicationId}
							<c:set var="uniqId" value="${rejectedTaskList.applicationId}" scope="page" />
						</c:otherwise>
					</c:choose></td>
					<td align="center">${rejectedTaskList.serviceName}</td>
					<td align="center">${rejectedTaskList.lastDecision}</td>
					<td align="center">${rejectedTaskList.comments}</td>
					<td align="center"><fmt:formatDate type="date" value="${rejectedTaskList.dateOfCompletion}" pattern="dd-MM-yyyy" /></td>
					<td align="center"><a data-placement="top" class="btn btn-primary btn-sm margin-left-10" title="View History" id="viewHistory"
						onClick="dashboardViewHistory('${uniqId}','${rejectedTaskList.serviceName}','${rejectedTaskList.requestDate}' ,'${rejectedTaskList.workflowReqId}')"><i class="fa fa-history"></i></a></td>
				</tr>
			</c:forEach>
		</tbody>
	</table>
</div>

