<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/water/autoDcrViewReceiptDetails.js"></script>

<apptags:breadcrumb></apptags:breadcrumb>
<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>AutoDCR View Receipt Details</h2>
			<apptags:helpDoc url="autoDcrViewReceiptDetails.html"></apptags:helpDoc>
		</div>
		<div class="widget-content padding">
			<div class="mand-label clearfix">
				<span><spring:message code="water.fieldwith" /> <i class="text-red-1">*</i> <spring:message code="water.ismandtry" /></span>
			</div>
			<form:form method="POST" action="autoDcrViewReceiptDetails.html" class="form-horizontal form" name="autoDcrViewReceiptDetails" id="autoDcrReceiptView">
				<form:hidden path="flag" id="viewReceiptDetails" class="form-control" />
				
				<jsp:include page="/jsp/tiles/validationerror.jsp" />
				<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv"></div>
				
				<div class="form-group">
					<label class="col-sm-2 control-label required-control"><spring:message code="" text="Receipt Number" /></label>
					<div class="col-sm-4"> <form:input path="adcrPayDto.receiptNo" maxlength="30" cssClass="form-control" id="receiptNo" onchange="hideShowBoxes(this)"/></div>
						<div class="col-sm-1 text-center align-self-center"><span>OR</span></div>
					<label class="col-sm-2 control-label required-control"><spring:message code="" text="Challan Number" /></label>
					<div class="col-sm-3"> <form:input path="adcrPayDto.challanNumber" maxlength="30" cssClass="form-control" id="challanNo" onchange="hideShowBoxes(this)"/></div>
				</div>
				
				<div class="text-center margin-top-10">
					<button type="button" class="btn btn-info" onclick="return searchAdcrReceiptData(this)"> <i class="fa fa-search"></i> <spring:message code="water.search" /> </button>
					<button type="button" id="reset" class="btn btn-warning" onclick="resetReceipt()"> <i class="fa fa-undo padding-right-5"></i> <spring:message code="water.btn.reset" /></button>
				</div>

				<div id="selectHideShow1">
					<div class="panel-group accordion-toggle" id="accordion_single_collapse">
						<div class="panel panel-default">
							<div class="panel-heading">
								<h4 class="panel-title"> 
									<a data-toggle="collapse" class="" data-parent="#accordion_single_collapse" href="#receipt_details"><spring:message code="" text="Receipt Details"/></a>
								</h4>
							</div>
							<div id="receipt_details" class="panel-collapse collapse in">
								<div class="panel-body">
									<div class="form-group">
										<label class="col-sm-2 control-label"><spring:message code="" text="AutoDcr UID Number"></spring:message></label>
										<div class="col-sm-4">
											<form:input path="adcrPayDto.uid" type="text" class="form-control" disabled="true"></form:input>
										</div>

										<label class="col-sm-2 control-label"><spring:message code="" text="Receipt Number"></spring:message></label>
										<div class="col-sm-4">
											<form:input path="adcrPayDto.receiptNo" type="text" class="form-control" disabled="true"></form:input>
										</div>
									</div>
									
									<div class="form-group">										
										<label class="col-sm-2 control-label"><spring:message code="" text="Receipt Amount"></spring:message></label>
										<div class="col-sm-4">
											<form:input path="adcrPayDto.totalAmount" type="text" class="form-control format" disabled="true"></form:input>
										</div>

										<label class="col-sm-2 control-label"><spring:message code="" text="Receipt Date"></spring:message></label>
										<div class="col-sm-4">
											<form:input path="adcrPayDto.receiptDate" id="rcptDate" type="text" class="form-control" disabled="true"></form:input>
										</div>
									</div>
									
									<div class="form-group">																				
										<label class="col-sm-2 control-label"><spring:message code="" text="ESC Amount"></spring:message></label>
										<div class="col-sm-4">
											<form:input path="adcrPayDto.escAmount" type="text" class="form-control format" disabled="true"></form:input>
										</div>

										<label class="col-sm-2 control-label"><spring:message code="" text="EWC Amount"></spring:message></label>
										<div class="col-sm-4">
											<form:input path="adcrPayDto.ewcAmount" type="text" class="form-control format" disabled="true"></form:input>
										</div>
									</div>
									
									<div>
										<c:if test="${not empty command.attachment}">
											<h4>
												<spring:message code="" text="Document Details"></spring:message>
											</h4>
											<c:set var="search" value="\\" />
											<c:set var="replace" value="\\\\" />
											<table class="table table-bordered">
												<tbody>
													<tr>
														<th>Sr No.</th>
														<th>File Description</th>
														<th>Action</th>
													</tr>
													<c:forEach items="${command.attachment}" var="lookUp" varStatus="lk">
														<tr>
															<td class="text-center">${lk.count}</td>
															<td class="text-left"><spring:message code="${lookUp.documentName}"	text="${lookUp.documentName}" /></td>
															<c:set var="filePath" value="${lookUp.uploadedDocumentPath}" />
															<c:set var="path" value="${fn:replace(filePath,search,replace)}" />
															<td class="text-center"><a href="javascript:void(0);" onclick="downloadFile('${path}','AdminHome.html?Download')"><i class="fa fa-download"></i> Download</a></td>
														</tr>
													</c:forEach>
												</tbody>
											</table>
										</c:if>
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
			</form:form>
		</div>
	</div>
</div>