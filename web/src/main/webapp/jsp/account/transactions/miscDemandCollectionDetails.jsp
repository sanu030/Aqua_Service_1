<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/account/miscDemandCollection.js"></script>

<div id="validationDiv">
	<apptags:breadcrumb></apptags:breadcrumb>

	<div class="content">
		<div class="widget">
			<div class="widget-header">
				<h2>Bill Payment Detail</h2>
			</div>
			<div class="widget-content padding">
				<div class="error-div alert alert-danger alert-dismissible" id="errorDivId" style="display: none;">
					<button type="button" class="close" onclick="closeOutErrBox()" aria-label="Close">
						<span aria-hidden="true">&times;</span>
					</button>
				</div>
				<form:form action="MiscDemandCollection.html" method="post" class="form-horizontal" name="MiscDemandCollection" id="MiscDemandCollection">
					<jsp:include page="/jsp/tiles/validationerror.jsp" />
					<c:choose>
						<c:when test="${command.tranFailure eq 'fail'}">
							<div class="text-center margin-bottom-10 margin-top-10 text-red">Transaction Is Failed!</div>

						</c:when>
						<c:otherwise>

							<div class="text-center margin-bottom-10 margin-top-10 text-green">Transaction Successfully Completed !</div>

							<div class="form-group">
								<label class="col-sm-2 control-label required-control">Receipt Amount.</label>
								<div class="col-sm-4">

									<fmt:formatNumber type="number" value="" groupingUsed="false" maxFractionDigits="0" minFractionDigits="0" var="receivableAmount" />
									<form:input path="receivableDemandEntryDto.receivedAmount" value="" cssClass="form-control" disabled="true" id="payAmount" />
								</div>

								<label class="col-sm-2 control-label required-control">Recipient name.</label>
								<div class="col-sm-4">
									<form:input path="receivableDemandEntryDto.customerDetails.fName" cssClass="form-control" disabled="true" id="csName" />
								</div>
							</div>
							<div class="col-sm-8 col-sm-offset-2 margin-top-10">
								<div class="table-responsive" id="receiptDetailId">

									<table class="table table-bordered table-striped" id="billRecipt">
										<thead>
											<tr>
												<th>sr.No</th>
												<th>Receipt No.</th>
												<th>Action</th>
											</tr>
										</thead>
										<tbody>
											<%-- 	 <c:forEach items="${command.recptIdAndNum}" var="data" 
								varStatus="status">   --%>
											<tr class="recptDetail">
												<td class="text-center">${status.index+1}</td>
												<c:set var="receiptNo" value="${command.receiptDTO.receiptNo}"></c:set>
												<td><form:input path="receivableDemandEntryDto.receiptNo" name="" class="form-control text-center" readonly="true" data-rule-required="true" /></td>
												<td class="text-center"><button type="button" class="btn btn-primary" onclick="return printReceipt('${command.receiptDTO.receiptId}')">
														<i class="fa fa-print">
													</button></td>
											</tr>
											<%-- </c:forEach> --%>
										</tbody>
									</table>

								</div>
							</div>
							<div class="clear"></div>

						</c:otherwise>
					</c:choose>
					<div class="text-center margin-top-10">
						<button type="button" class="btn btn-blue-2" onclick="return supplementaryPaymentData(this);">Make Another Transaction</button>
						<button type="button" class="btn btn-danger" onclick="window.location.href='AdminHome.html'">Cancel</button>
					</div>
				</form:form>
			</div>
		</div>
	</div>
</div>