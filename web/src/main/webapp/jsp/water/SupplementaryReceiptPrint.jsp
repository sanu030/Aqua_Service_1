<!-- Start JSP Necessary Tags -->
<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<script type="text/javascript" src="js/water/SupplementaryReceiptPrint.js"></script>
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
				<strong><spring:message code="receivable.demand.entry.receipt.print" text="Supplementary Receipt Print" /></strong>
			</h2>
			<apptags:helpDoc url=""></apptags:helpDoc>
		</div>
		<div class="widget-content padding">
			<!-- Start Form -->
			<form:form action="SupplementaryReceiptPrint.html" commandName="command" class="form-horizontal form" name="ReceivableDemandEntry" id="id_ReceivableDemandEntry">
				<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv" style="display: none;"></div>
				<!-- Start Validation include tag -->
				<jsp:include page="/jsp/tiles/validationerror.jsp" />
				<!-- End Validation include tag -->
				
				<form:hidden path="" value="${formError}" id="formError"/>
				<input type="hidden" id="langId" value="${userSession.languageId}" />
				<input type="hidden" id="listSize" value="${command.receivableDemandEntryDtosList.size()}">
				<div class="form-group">
					<label class="col-sm-2 control-label required-control"><spring:message code="receivable.demand.entry.ref.type" text="Reference Type" /></label>
					<div class="col-sm-4">
						<label class="radio-inline "> <form:radiobutton id="refFlag1" path="receivableDemandEntryDto.refFlag" value="A" disabled="" /> <spring:message code="receivable.demand.entry.appNumber" text="IDN No." />
						</label> <label class="radio-inline "> <form:radiobutton id="refFlag2" path="receivableDemandEntryDto.refFlag" value="R" checked="" disabled="" /> <spring:message code="receivable.demand.entry.refNumber" text="CCN No." />
						</label>
					</div>	
					<label class="col-sm-2 control-label required-control"><spring:message code="receivable.demand.entry.ccn.idn" text="IDN/CCN Number" /></label>
					<div class="col-sm-4 ">
						<form:input path="receivableDemandEntryDto.refNumber" cssClass="form-control required-control" id="refNumber" readonly="" disabled="" maxlength="12"/>
					</div>								
				</div>
			<%-- 	<c:if test="${userSession.employee.designation.dsgshortname eq 'VFSS'  }">
				<div class="form-group">
				<label class="col-sm-2 control-label required-control"><spring:message code="" text="Receipt Type" /></label>
					<div class="col-sm-4 ">
						<form:select path="flag" class="form-control" id="receiptType">
						 		<form:option value="0"><spring:message code="" text="select" /></form:option>
								<form:option value="D"><spring:message code="" text="Duplicate Receipt" /></form:option>
								<form:option value="R"><spring:message code="" text="Original Receipt" /></form:option>
						</form:select>
						</div>
						</div>
					</c:if> --%>

				<div class="text-center padding-bottom-10">
					<button type="button" class="btn btn-success searchData" onclick="searchReceivableDemandEntry('SupplementaryReceiptPrint.html','SearchSupplimentaryReceipts')">
						<i class="fa fa-search"></i>
						<spring:message code="master.search" text="Search" />
					</button>
					<input type="button" class="btn btn-warning" onclick="javascript:openRelatedForm('SupplementaryReceiptPrint.html');" value="<spring:message code="reset.msg" text="Reset"/>" id="cancelEdit" />
				</div>
				<c:if test="${command.receivableDemandEntryDtosList.size()!=0 }">
				<div class="text-right padding-bottom-10"></div>

				<div class="table-responsive">
					<div class="table-responsive margin-top-10">
						<table class="table table-striped table-condensed table-bordered" id="id_customerTable">
							<thead>
								<tr>
								
									<th><spring:message code="" text="Challan/Bill Number" /></th>									
									<th><spring:message code="receivable.demand.entry.rcpt.date" text="Receipt Date " /></th>
									<th><spring:message code="receivable.demand.entry.rcpt.no" text="Receipt Number" /></th>
									<th><spring:message code="accounts.receipt.receipt_amount" text="Receipt Amount" /></th>
									<c:if test="${userSession.employee.designation.dsgshortname ne 'CRC'  }">
									<th><spring:message code="bill.action" text="Action" /></th>
									</c:if>
								</tr>
							</thead>
								
							<tbody>

								<c:forEach items="${command.receivableDemandEntryDtosList}" var="billList" varStatus="loop">
									<tr>	
										<td align="center">${billList.billNo}</td>																									
										<td align="center"><fmt:formatDate type="date" value="${billList.receiptDate}" pattern="dd-MM-yyyy" /></td>
										<td align="center">${billList.receiptNo}</td>
										<fmt:formatNumber var="bill" value="${billList.receivedAmount}" pattern="#"></fmt:formatNumber>	
										<td align="center">${bill}</td>				
										<c:if test="${userSession.employee.designation.dsgshortname ne 'CRC'  }">					
										<td class="text-center">										
											<button onclick="return printReceipt(${billList.receiptId},'${billList.billNo}');" class="btn btn-darkblue-3" type="button" title="Print">
												<strong class="fa fa-print"></strong><span class="hide"><spring:message code="solid.waste.print" text="Print"></spring:message></span>
											</button>
										</td>
										</c:if>
									</tr>
								</c:forEach>
							</tbody>
						</table>
					</div>
				</div>
				</c:if>

			</form:form>
		</div>
	</div>
</div>





