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

<style>
.highlight {
	background-color: #fc8535c4 !important;
}

.sloading {
	width: 100px;
	height: 100px;
	background: #fff;
	text-align: center;
	vertical-align: middle;
	line-height: 90px;
	position: absolute;
	top: 47%;
	left: 47%;
	border: 5px solid #7b7b7b;
	display: none;
	z-index: 99999;
	border-radius: 10px;
	-webkit-box-shadow: 0px 0px 3px 2px #7b7b7b;
	box-shadow: 0px 0px 3px 2px #7b7b7b;
}

#sdiv {
	position: fixed;
	display: none;
	width: 100%;
	height: 100%;
	top: 0;
	left: 0;
	right: 0;
	bottom: 0;
	background-color: rgba(0, 0, 0, 0.2);
	z-index: 2;
}
</style>
<script type="text/javascript">
	$(document).ready(function() {
		$("#legalNoticeApprovaldatatables").dataTable({
			"oLanguage" : {
				"sSearch" : ""
			},
			"aLengthMenu" : [ [ 5, 10, 15, -1 ], [ 5, 10, 15, "All" ] ],
			"iDisplayLength" : 5,
			"bInfo" : true,
			"lengthChange" : true
		});
	});
	
function viewDetails(legalNoticeId) {
	window.open("LegalNotice.html?generateLegalNotice&legalNoticeId=" + legalNoticeId,	"_blank");
	}

	
</script>

<div class="content">
	<div class="widget">
		<div class="widget-header"></div>
		<div class="widget-content padding">
			<div class="widget">
				<div class="widget-content padding">

					<form:form action="LegalNotice.html" method="post" id="LegalNoticeApproval">
						<jsp:include page="/jsp/tiles/validationerror.jsp" />
						<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv"></div>




						<div class="clear table-responsive ">
							<table class="table table-striped table-bordered " id="legalNoticeApprovaldatatables">
								<thead>
									<tr>
									<th width="20"><spring:message code="" text="CCN" /></th>
										<th width="20"><spring:message code="" text="Cheque Number" /></th>
										<th width="70"><spring:message code="" text="Cheque Date" /></th>
										<th width="70"><spring:message code="" text="MICR Code" /></th>
										<th width="70"><spring:message code="" text="Approved Date" /></th>
										<%-- 	<th width="80"><spring:message code="" text="Approve" /></th> --%>
										<th width="80"><spring:message code="" text="View Notice" /></th>
									</tr>
								</thead>
								<tbody>
									<c:forEach items="${command.legalNoticeDtoList}" var="legalNoticeData" varStatus="status">
										<tr class="text center">
											<td class="text-center" >${legalNoticeData.cCcn}</td>
											<td class="text-center">${legalNoticeData.chequeNo}</td>
											<td class="text-center"><fmt:formatDate pattern="dd/MM/yyyy" value="${legalNoticeData.chequeDate}" /></td>
											<td class="text-center">${legalNoticeData.micrCode}</td>
											<td class="text-center"><fmt:formatDate pattern="dd/MM/yyyy" value="${legalNoticeData.approvedDate}" /></td>
											<%-- <td><label class="checkbox margin-left-20"><form:checkbox path="legalNoticeDtoList[${status.index}].selectedFlag" value="Y" cssClass="checkall" id="${status.index}" onClick="selectedRow()" /></label></td> --%>
											<td class="text-center">
												<button type="button" class="btn btn-primary btn-sm" onClick="viewDetails('${legalNoticeData.legalNoticeId}')" title="View">
													<i class="fa fa-eye" aria-hidden="true"></i>
												</button>
											</td>

										</tr>
									</c:forEach>
								</tbody>
							</table>
						</div>

						<div class="text-center padding-top-20" id="divApprovalSubmit">

							<input type="button" class="btn btn-danger" onclick="window.location.href='AdminHome.html'" value="<spring:message code="water.btn.back" text="Back"/>" />
						</div>
					</form:form>
				</div>
			</div>
		</div>
	</div>
</div>