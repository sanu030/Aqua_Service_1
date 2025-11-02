<!-- Start JSP Necessary Tags -->
<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<script type="text/javascript" src="js/water/duplicateReceiptEntry.js"></script>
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
				<strong><spring:message code="" text="Duplicate Receipt" /></strong>
			</h2>
			<apptags:helpDoc url=""></apptags:helpDoc>
		</div>
		<div class="widget-content padding">
			<!-- Start Form -->
			<form:form action="DuplicateReceipt.html" commandName="command" class="form-horizontal form" name="duplicateReceiptEntry" id="id_duplicateReceiptEntry">
				<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv" style="display: none;"></div>
				<!-- Start Validation include tag -->
				<jsp:include page="/jsp/tiles/validationerror.jsp" />
				<!-- End Validation include tag -->
				
				
				<div class="form-group">
					<label class="col-sm-2 control-label "><spring:message code="" text="CCN Number" /></label>
					<div class="col-sm-4 ">
						<form:input path="" cssClass="form-control" id="refNumber" readonly="" disabled="" maxlength="12"/>
					</div>
					<%-- <c:if test="${userSession.employee.designation.dsgshortname eq 'VFSS'  }">
						<label class="col-sm-2 control-label required-control"><spring:message code="" text="Receipt Type" /></label>
					<div class="col-sm-4 ">
						<form:select path="flag" class="form-control" id="receiptType">
						 		<form:option value="0"><spring:message code="" text="select" /></form:option>
								<form:option value="D"><spring:message code="" text="Duplicate Receipt" /></form:option>
								<form:option value="R"><spring:message code="" text="Original Receipt" /></form:option>
						</form:select>
						</div>
					</c:if> --%>
					
				</div>

				<div class="text-center padding-bottom-10">
					<button type="button" class="btn btn-success searchData" onclick="searchDuplicateReceipt('DuplicateReceipt.html','searchDuplicateReceipt')">
						<i class="fa fa-search"></i>
						<spring:message code="master.search" text="Search" />
					</button>
					<input type="button" class="btn btn-warning" onclick="javascript:openRelatedForm('DuplicateReceipt.html');" value="<spring:message code="reset.msg" text="Reset"/>" id="cancelEdit" />				
				</div>
				<c:if test="${command.tbServiceReceiptMasBean.size()!=0 }">
				<div class="text-right padding-bottom-10"></div>

				<div class="table-responsive">
					<div class="table-responsive margin-top-10">
						<table class="table table-striped table-condensed table-bordered" id="id_duplicateReceiptEntryTable">
							<thead>
								<tr>
									<th><spring:message code="" text="Sr. No." /></th>									
									<th><spring:message code="receivable.demand.entry.rcpt.no" text="Receipt Number" /></th>
									<th><spring:message code="receivable.demand.entry.rcpt.date" text="Receipt Date " /></th>
									<c:if test="${userSession.employee.designation.dsgshortname ne 'CRC'  }">
									<th><spring:message code="bill.action" text="Action" /></th>
									</c:if>
								</tr>
							</thead>
								
							<tbody>

							<%-- 	<c:forEach items="${command.dupReceiptList }" var="receiptList" varStatus="loop">
									<tr>
										<td align="center">${loop.count}</td>
										<td align="center">${receiptList.rmRcpNo}</td>
										<td align="center"><fmt:formatDate type="date" value="${receiptList.rmDate}" pattern="dd-MM-yyyy" /></td>											
										<td class="text-center">											
											<button onclick="printReceipt(${receiptList.dupReceiptId},'DuplicateReceipt.html','printReceipt');" class="btn btn-darkblue-3" type="button" title="Print">
												<strong class="fa fa-print"></strong><span class="hide"><spring:message code="solid.waste.print" text="Print"></spring:message></span>
											</button>
										</td>
									</tr>
								</c:forEach> --%>
								
									<c:if test="${not empty command.tbServiceReceiptMasBean}">
																<c:forEach items="${command.tbServiceReceiptMasBean}" var="tbServiceReceiptMasBean" varStatus="status">

																	<tr >
																	<td align="center">${status.count}</td>
																		<td align="center">${tbServiceReceiptMasBean.receiptNumber}</td>
																		<td align="center"><fmt:formatDate type="date" value="${tbServiceReceiptMasBean.rmDate}" pattern="dd-MM-yyyy" /></td>		
																		<c:if test="${userSession.employee.designation.dsgshortname ne 'CRC'  }">														
																		<td align="center"><a data-toggle="tooltip" data-placement="top" title="" class="btn btn-success btn-sm" data-original-title="View Receipt" id=viewReceipt
																			onclick="printReceipt('${tbServiceReceiptMasBean.rmRcptid}','DuplicateReceipt.html','printReceipt');"><i class="fa fa-print"></i></a></td>
																			</c:if>
																	</tr>
																</c:forEach>
															</c:if>
							</tbody>
						</table>
					</div>
				</div>
				</c:if>

			</form:form>
		</div>
	</div>
</div>





