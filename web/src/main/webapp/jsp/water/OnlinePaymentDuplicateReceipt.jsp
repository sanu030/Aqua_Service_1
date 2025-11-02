<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/water/onlinePaymentDuplicateReceipt.js"></script>
<link href="assets/libs/jquery-datatables/css/dataTables.bootstrap.css" rel="stylesheet" type="text/css">
<script src="assets/libs/jquery-datatables/js/jquery.dataTables.min.js"></script>
<script src="assets/libs/jquery-datatables/js/dataTables.bootstrap.js"></script>

<script type="text/javascript" src="js/menu/jquery.dynatree.js"></script>
<link href="css/menu/ui.dynatree.css" rel="stylesheet" type="text/css">
<style>
.foo {
	float: left;
	width: 15px;
	height: 15px;
	margin: 5px;
	border: 1px solid rgba(0, 0, 0, .2);
}

.blue {
	background: #0000FF;
}

.red {
	background: #FF0000;
}

.green {
	background: #008000;
}

.indicator li {
	display: inline-block;
}

.click {
	text-decoration: underline;
	color: #337ab7;
	cursor: pointer;
}

.fancybox-wrap {
	width: 1150px !important;
}

.fancybox-inner {
	width: 1150px !important;
}

.height-400 {
	max-height: 400px;
	overflow-y: scroll;
}
</style>
<div class="content">
	<div class="row">
		<div class="col-md-12">
			<div class="widget">
				<div class="widget-header">
					<h2>
						<spring:message code="" text="Online Payment Duplicate Receipt"  />
					</h2>
					<%-- <div class="additional-btn">
						<a href="#" data-toggle="tooltip" data-original-title="Help"><strong class="fa fa-question-circle fa-lg"></strong><span class="hide"><spring:message code="water.Help" /></span></a>
					</div> --%>
				</div>
                  <div class="widget-content padding">
					<div class="mand-label clearfix">
						<span><spring:message code="water.fieldwith" /><i class="text-red-1">*</i> <spring:message code="water.ismandtry" /> </span>
					</div>

					<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv" style="display: none;"></div>

					<div class="error-div alert alert-danger alert-dismissible" id="errorDivId" style="display: none;">
						<button type="button" class="close" onclick="closeOutErrBox()" aria-label="Close">
							<span aria-hidden="true">&times;</span>
						</button>
					</div>
                    
							<form:form action="OnlinePaymentDuplicateReceipt.html" class="form-horizontal form" name="frmHelpDesk" id="OnlinePaymentDuplicateReceipt">

                           <div class="form-group">
                           <label class="col-sm-2 control-label "><spring:message code="water.txn"></spring:message></label>
							<div class="col-sm-4">
								<form:input path="tbServiceReceiptMasBean[0].transactionNo" type="text" class="form-control" id="txnNo" ></form:input>
								</div>
							
							</div>
                           <div class="text-center margin-top-10">
							<button type="button" id="search" class="btn btn-success" onclick="getReceiptDetails(this)">
								<i class="fa fa-search"></i>
								<spring:message code="water.search" />
							</button>
							</div>
<!-- >Receipt Details Start after 2001 -->
								<div id="receiptdetid">
									<!-- <div class="panel panel-default"> -->
										<%--<div class="panel-heading">
											 <h4 class="panel-title">
												<a data-toggle="collapse" class="collapsed" data-parent="#accordion_single_collapse" href="#receipt_details" onclick="getReceiptDetails(this)"><spring:message
														code="helpdesk.receipt.details.after2001" /></a>
											</h4> 
										</div>--%>
										<div id="receipt_details">
											<div class="panel-body">

												<div class="table-responsive clear">
													<table class="table table-striped table-bordered" id="searchReceiptDetails">
														<thead>
															<tr>
																<c:if test="${command.saveMode eq 'C'}">
																	<td align="center"><spring:message code="sor.select" text="Select" /></td>
																</c:if>
																<td align="center"><spring:message code="helpdesk.receipt.number" text="" /></td>
																<td align="center"><spring:message code="helpdesk.receipt.date" text="" /></td>
																<td align="center"><spring:message code="helpdesk.receipt.amount" text="" /></td>
																<td align="center"><spring:message code="helpdesk.receipt.bill.number" text="" /></td>
																<td align="center"><spring:message code="helpdesk.receipt.bill.date" text="" /></td>
																<td align="center"><spring:message code="helpdesk.receipt.bill.amount" text="" /></td>
																<td align="center"><spring:message code="helpdesk.receipt.action" text="" /></td>
															</tr>
														</thead>
														<tbody>
															<%-- <c:if test="${empty command.tbServiceReceiptMasBean}">
																<span>Receipt Is Empty</span>
															</c:if> --%>
															<c:if test="${not empty command.tbServiceReceiptMasBean}">
																<c:forEach items="${command.tbServiceReceiptMasBean}" var="tbServiceReceiptMasBean" varStatus="status">

																	<tr class="${tbServiceReceiptMasBean.rmN3 > 0 && tbServiceReceiptMasBean.receiptTypeFlag eq null ? 'bg-yellow-1 text-red-1 text-bold' :''}">
																		<td align="center">${tbServiceReceiptMasBean.receiptNumber}</td>


																		<td align="center"><fmt:formatDate type="date" value="${tbServiceReceiptMasBean.rmDate}" pattern="dd-MM-yyyy" /></td>
																		<fmt:formatNumber var="rmAmount" value="${tbServiceReceiptMasBean.rmAmount}" pattern="#"></fmt:formatNumber>
																		<td align="center">${rmAmount}</td>
																		<td align="center">${tbServiceReceiptMasBean.billNumber}</td>
																		<td align="center"><fmt:formatDate type="date" value="${tbServiceReceiptMasBean.billDate}" pattern="dd-MM-yyyy" /></td>
																		<fmt:formatNumber var="billAmount" value="${tbServiceReceiptMasBean.billAmount}" pattern="#"></fmt:formatNumber>
																		<td align="center">${billAmount}</td>
																		 <td align="center"><a data-toggle="tooltip" data-placement="top" title="" class="btn btn-success btn-sm" data-original-title="View Receipt" id=viewReceipt
																			onclick="viewDuplicateReceipt('${tbServiceReceiptMasBean.rmRcptid}','${tbServiceReceiptMasBean.smServiceId}');"><i class="fa fa-print"></i></a></td> 
																	</tr>
																</c:forEach>
															</c:if>
														</tbody>
														<tfoot align="right">
															<tr>
																<th></th>
																<th></th>
																<th></th>
																<th></th>
																<th></th>
																<th></th>
																<th></th>
																<!--  -->

															</tr>
														</tfoot>
													</table>
												</div>
											</div>
										</div>
									<!-- </div> -->
								</div>

								<!-- >Receipt Details End -->
</form:form>
</div>
</div>
</div>
</div>
</div>
