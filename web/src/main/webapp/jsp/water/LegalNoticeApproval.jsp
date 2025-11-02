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
	var numberOfOccuernc = 0;
	/* used for show applications on dash board */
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

		$('#selectall').click(function(event) {
			if (this.checked) {
				$('.checkall').each(function() {
					this.checked = true;
				});
			} else {
				$('.checkall').each(function() {
					this.checked = false;

				});
			}
		});

		$('.checkall').on('click', function() {
			if ($('.checkall:checked').length == $('.checkall').length) {
				$('#selectall').prop('checked', true);
			} else {
				$('#selectall').prop('checked', false);
			}

		});

	});

	function saveApprovedData(element, dsgName, binderNO) {
		$("#errorDiv").html('');
		$("#errorDiv").hide();
		var notChecked = true;
		$('.checkall').each(function() {
			if (this.checked) {
				notChecked = false;
			}
		});
		if (notChecked) {
			var errMsg = '<ul>';
			var errMsg = '<button type="button" class="close" aria-label="Close" src="css/images/close.png" onclick="closeOutErrBox()"><span aria-hidden="true">&times;</span></button><ul>';
			errMsg += '<li><i class="fa fa-exclamation-circle"></i> Please select atleast one record. </li>';
			$("#errorDiv").html(errMsg);
			$("#errorDiv").show();
			$("html, body").animate({
				scrollTop : 0
			}, "slow");
		} else {
			$('#legalNoticeApprovaldatatables').DataTable().destroy();
			numberOfOccuernc++;
			var ward = $("#selectedward").val();
			/* var binderNo = $("#selectedbinder").val(); */
			saveOrUpdateForm(element, "saved successfully!", 'WaterBillApproval.html?approvalData&desgCode=' + dsgName + '&flag=N&isBaseUrl=Y&binderNo=' + binderNO + '&wardName=' + ward,
					'billApproved');
			/* saveOrUpdateForm(element,"saved successfully!", 'WaterBillApproval.html?binderList&isBaseUrl=Y','billApproved');*/
			if (binderNO != "") {
				getBillAprovalData(dsgName, 'N', binderNO, ward);
			}
			$("#selectedward").val(ward);

		}
	}

	function viewForApproval(id) {
		var requestData = {
			"cnsId" : id
		};
		var URL = 'WaterBillApproval.html?viewForRejection';
		var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
		$(formDivName).html(returnData);
	}

	function viewDetails(chequeNo, micrCode) {

		var divName = '.content-page';
		var data = {
			"chequeNo" : chequeNo,
			"micrCode" : micrCode
		};
		var ajaxResponse = doAjaxLoading('LegalNotice.html?viewLegalNotice', data, 'html', divName);
		$(divName).removeClass('ajaxloader');
		$(divName).html(ajaxResponse);
		prepareTags();
	}
	/* function viewDetails(chequeNo, micrCode) {
		var requestData = {
			"chequeNo" : chequeNo,
			"micrCode" : micrCode
		};
		var returnData = __doAjaxRequest('LegalNotice.html?viewLegalNotice', 'POST', requestData, false, 'html');
		openPopupWithResponse(returnData);
		return false;
	} */

	function vieRejectionHistory(cmrCcnId, meterid, locId) {

		var requestData = {
			"ccnId" : cmrCcnId,
			"meterId" : meterid,
			"locId" : locId
		};
		var URL = 'WaterBillApproval.html?getRejectedHistory';
		var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
		window.open('./' + returnData, '_blank', false);
		return false;
	}

	function selectedRow() {
		var result = 'Y';
		$('#legalNoticeApprovaldatatables tr').click(function() {

			var selected = $(this).hasClass("highlight");
			if (result == 'Y') {
				if (selected) {
					$(this).removeClass("highlight");
					result = 'N';
				} else {
					$(this).addClass("highlight");
					result = 'N';
				}
			}
		});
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
						<div class="text-center">
							<h4>
								<spring:message code="" text="Total Pending Legal Notice Approval Count :" />${command.legalNoticeDtoList.size()}
							</h4>
						</div>

						<div class="clear table-responsive ">
							<table class="table table-striped table-bordered " id="legalNoticeApprovaldatatables">
								<thead>
									<tr>
										<th width="20"><spring:message code="" text="Cheque Number" /></th>
										<th width="70"><spring:message code="" text="Cheque Date" /></th>
										<th width="70"><spring:message code="" text="MICR Code" /></th>
										<th width="70"><spring:message code="" text="Cheque Amount" /></th>
										<%-- 	<th width="80"><spring:message code="" text="Approve" /></th> --%>
										<th width="80"><spring:message code="" text="View and Approve" /></th>
									</tr>
								</thead>
								<tbody>
									<c:forEach items="${command.legalNoticeDtoList}" var="legalNoticeData" varStatus="status">
										<tr class="text-center">
											<td class="text-center">${legalNoticeData.chequeNo}</td>
											<td class="text-center"><fmt:formatDate pattern="dd/MM/yyyy" value="${legalNoticeData.chequeDate}" /></td>
											<td class="text-center">${legalNoticeData.micrCode}</td>
											<td class="text-center">${legalNoticeData.chequeAmnt}</td>
											<%-- <td><label class="checkbox margin-left-20"><form:checkbox path="legalNoticeDtoList[${status.index}].selectedFlag" value="Y" cssClass="checkall" id="${status.index}" onClick="selectedRow()" /></label></td> --%>
											<td class="text-center">
												<button type="button" class="btn btn-primary btn-sm" onClick="viewDetails('${legalNoticeData.chequeNo}','${legalNoticeData.micrCode}')" title="View">
													<i class="fa fa-eye" aria-hidden="true"></i>
												</button>
											</td>

										</tr>
									</c:forEach>
								</tbody>
							</table>
						</div>

						<%-- 	<div class="text-center" id="divApprovalSubmit">
							<button type="button" class="btn btn-success" onclick="saveApprovedData(this,'${userSession.getCurrent().getEmployee().getDesignation().getDsgshortname()}')" id="approve">
								<spring:message code="" text="Approve" />
							</button>
						</div> --%>
					</form:form>
				</div>
			</div>
		</div>
	</div>
</div>