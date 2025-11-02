<!-- Start JSP Necessary Tags -->
<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script>
	function save(element) {
		var theForm = '#id_LegalNotice';
		var requestData = {
			"flag" : $("#flag").val()
		};
		requestData = __serializeForm(theForm);
		var url = 'LegalNotice.html?saveData';
		var returnData = __doAjaxRequestForSave(url, 'post', requestData, false, '', element);
		if ($.isPlainObject(returnData)) {
			var message = returnData.command.message;
			var hasError = returnData.command.hasValidationError;
			if (message && !hasError) {
				showSaveResultBox(returnData, message, 'AdminHome.html');
			} else if (hasError) {
				$('.error-div').html('<h2>Error Occured</h2>');
			} else
				return returnData;

		} else if (typeof (returnData) === "string") {
			$(formDivName).html(returnData);
			prepareTags();
		} else {
			alert("Invalid datatype received : " + returnData);
		}

		return false;

	}
	function saveLegalNoticeApprovedData(element) {
		$("#flag").val("A");
		var result = save(element);
		return result;
	}

	function saveRejectApplication(element) {
		$("#flag").val("R");
		var result = save(element);
		return result;
	}

	function showConfirmBoxToProceed(element) {
		var errMsgDiv = '.child-popup-dialog';
		var message = '';
		var no = getLocalMessage('eip.commons.no');
		var yes = getLocalMessage('eip.commons.yes');
		message += '<h5 class=\'text-center text-blue-2 padding-5\'>' + "Are you sure you want Application Reject Permanently?" + '</h5>';
		message += '<div class=\'text-center\'><input type=\'button\' class= "btn btn-success" value=\'' + yes + '\'  id=\'btnNo\' onclick="saveRejectApplication(this)"/> &nbsp'
				+ '<input type=\'button\' class= "btn btn-danger" value=\'' + no + '\'  id=\'no\' ' + ' onclick="closeBox()"/></div>';
		$(errMsgDiv).addClass('ok-msg').removeClass('warn-msg');
		$(errMsgDiv).html(message);
		$(errMsgDiv).show();
		$('#btnNo').focus();
		showModalBoxWithoutClose(errMsgDiv);
	}

	function closeBox() {
		$.fancybox.close();
	}
</script>
<!-- End JSP Necessary Tags -->
<apptags:breadcrumb></apptags:breadcrumb>
<!-- Start Content here -->
<div class="content">
	<!-- Start Main Page Heading -->
	<div class="widget">
		<div class="widget-header">
			<h2>
				<strong><spring:message code="" text="Legal Notice View" /></strong>
			</h2>
			<apptags:helpDoc url="LegalNotice.html"></apptags:helpDoc>
		</div>
		<div class="widget-content padding">
			<!-- Start Form -->
			<form:form action="LegalNotice.html" commandName="command" class="form-horizontal form" name="legalNotice" id="id_LegalNotice">
				<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv" style="display: none;"></div>
				<!-- Start Validation include tag -->
				<jsp:include page="/jsp/tiles/validationerror.jsp" />
				<!-- End Validation include tag -->
				<form:hidden path="legalNoticeDto.flag" id="flag" />

				<p class="text-center">BRIHANMUMBAI MUNICIPAL CORPORATION (BMC)</p>
				<div class="form-group">
					<div class="col-sm-9"></div>
					<div class="col-sm-3">
						<p class="text-left">${command.legalNoticeDto.wardAddress }</p>
					</div>
				</div>
				<p class="text-left">To,</p>
				<p class="text-left">${command.legalNoticeDto.ccnName }</p>
				<p class="text-left">${command.legalNoticeDto.ccnAddress }</p>
				<p class="text-center">
					Ref. :- Dishonoured Cheque No. ${command.legalNoticeDto.chequeNo } for Rs. ${command.legalNoticeDto.chequeAmnt } /- Dt.
					<fmt:formatDate pattern="dd/MM/yyyy" value="${command.legalNoticeDto.chequeDate}" />
				</p>
				<p class="text-left">Sir/Madam,</p>
				<p class="text-middle">With reference to provisions under sec 138 of Negotiable Instruments Act, 1881 when the cheque is dishonoured for insufficiency of funds or for any of the prescribed reasons, the one who is at default can be punished with imprisonment for a term which may extend to two years or with fine which may extend to twice the amount of the cheque or both.</p>
				<p class="text-middle">
					This is to inform you that the Cheque No. ${command.legalNoticeDto.chequeNo } Dated
					<fmt:formatDate pattern="dd/MM/yyyy" value="${command.legalNoticeDto.chequeDate}" />
					for the payment of B.M.C.water charges amounting to Rs. ${command.legalNoticeDto.chequeAmnt } /- in r/o CCN 
					<c:set var="count" value="1" scope="page" />
					<c:forEach items="${command.legalNoticeDto.ccnNoList}" var="csccn" varStatus="lk">
						No.${lk.count } ${csccn} ,
					</c:forEach>
					etc has been dishonoured with remarks as ${command.legalNoticeDto.dishonourRemark }.
				</p>
				<p class="text-middle">You are hereby requested to make payment of the equivalent cash or demand draft with total cheque dishonour charges of Rs. ${command.legalNoticeDto.chequeDishonourCharge }/- &amp; total administrative charges of Rs. ${command.legalNoticeDto.administrativeCharge }/- (total payable amount is Rs.${command.legalNoticeDto.totalPaybleCharge }/-) immediately.</p>
				<p class="text-middle">Non-compliance with the above requisitions may compel the undersigned to initiate the statutory action without further notice.</p>
				<c:if test="${userSession.getCurrent().getEmployee().getDesignation().getDsgshortname() eq 'ALO' }">
					<div class="form-group">
						<div class="col-sm-10"></div>
						<div class="col-sm-2">
							<p class="text-left">Yours Faithfully,</p>
							<p class="text-left">Assistant Legal Officer,</p>
							<p class="text-left">${command.legalNoticeDto.wardName }</p>
							<p class="text-left">
								Date:
								<fmt:formatDate pattern="dd/MM/yyyy" value="${command.legalNoticeDto.createdDate}" />
							</p>
						</div>
					</div>
				</c:if>
				<div class="text-center padding-top-20">
				
				</div>
				<div class="text-center padding-top-20" id="divApprovalSubmit">
					<button type="button" class="btn btn-success" onclick="saveLegalNoticeApprovedData(this)" id="approve">
						<spring:message code="" text="Approve" />
					</button>
					<button type="button" class="btn btn-warning" onclick="showConfirmBoxToProceed(this)" id="reject">
						<spring:message code="" text="Reject" />
					</button>
					<input type="button" class="btn btn-danger" onclick="window.location.href='LegalNotice.html?approvalData&isBaseUrl=Y&desgCode=${userSession.getCurrent().getEmployee().getDesignation().getDsgshortname()}'" value="<spring:message code="water.btn.back" text="Back"/>" />
				</div>
			</form:form>
		</div>
	</div>
</div>





