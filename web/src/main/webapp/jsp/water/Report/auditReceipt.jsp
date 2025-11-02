<!-- Start JSP Necessary Tags -->
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>

<script type="text/javascript" src="js/water/auditReceipt.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>

<link href="assets/libs/jquery-datatables/css/dataTables.bootstrap.css"
	rel="stylesheet" type="text/css" />
<script src="assets/libs/jquery-datatables/js/jquery.dataTables.min.js"></script>
<script src="assets/libs/jquery-datatables/js/dataTables.bootstrap.js"></script>





<%
	response.setContentType("text/html; charset=utf-8");
%>

<apptags:breadcrumb></apptags:breadcrumb>
<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>
				<spring:message code=""
					text="Day End Audit For Revenue Auditor" />
			</h2>
		</div>
		<div class="widget-content padding">
			<div class="mand-label clearfix">
				<span><spring:message code="" text="" /> <i
					class="text-red-1"></i> <spring:message
						code="water.report.mandatory" text="" /></span>
			</div>
			<form:form action="AuditReceipt.html"
				cssClass="form-horizontal" id="auditReceipt">

				<jsp:include page="/jsp/tiles/validationerror.jsp" />

				<div
					class="warning-div error-div alert alert-danger alert-dismissible"
					id="errorDiv"></div>
					
					
					<div class="form-group">
					
					<apptags:select labelCode="Ward" isMandatory="true"
						items="${command.location}" path="locationId"
						selectOptionLabelCode="select" isLookUpItem="true"
						cssClass="form-control"></apptags:select>
					
				 </div>


				<div class="form-group">
					<label class="col-sm-2 control-label required-control"><spring:message
							code="report.shift" text="Report Type" /></label>

					<div class="col-sm-4">
						<form:select path="shift" class="form-control mandColorClass"
							label="Select" id="shift">
							<form:option value="">
								<spring:message code="water.select" text="Select" />
							</form:option>
							<form:option value="1">
								<spring:message code="report.shift1"
									text="Shift1" />
							</form:option>
							<form:option value="2">
								<spring:message code="report.shift2"
									text="shift2" />
							</form:option>
							<form:option value="ALL">
								<spring:message code="report.AllShift"
									text=" All " />
							</form:option>
						</form:select>
					</div>
				

				<label class="col-sm-2 control-label required-control"><spring:message
							code="water.report.pdate" /></label>

					<div class="col-sm-4">
						<div class="input-group">
							<form:input path="pDate" id="p_date"
								class="form-control mandColorClass datepicker dateValidation "
								value="" readonly="true" data-rule-required="true"
								maxLength="10" />
							<label class="input-group-addon" for="p_date"><i
								class="fa fa-calendar"></i><span class="hide"> <spring:message
										code="" text="icon" /></span><input type="hidden" id=p_date></label>
						</div>
					</div>
				</div>
			

				<div class="padding-top-10 text-center">

					<button type="button" id="search" class="btn btn-success"
						onclick="searchForm(this)">
						<i class="fa fa-search"></i>
						<spring:message code="" text="Search" />
					</button>

					<button type="Reset" class="btn btn-warning" id="resetform">
						<spring:message code="water.btn.reset" />
					</button>

				</div>
				
				<div class="panel-body">
					<div class="table-responsive clear">
						<table class="table table-striped table-bordered" id="allAuditReceiptId">
							<thead>
								<tr>
   		
								        <th align="center" width="13%" ><spring:message code="" text="Ward" /></th>
								        <th align="center" width="15%"  ><spring:message code="" text="CCN/Application No" /></th> 
								        <th align="center"><spring:message code="" text="Receipt No" /></th>
										<th align="center"><spring:message code="" text="Receipt Date" /></th>
										<th align="center"><spring:message code="" text="Receipt Amount" /></th>
										<th align="center" width="10%" ><spring:message code="" text="Rev Auditor Decision" /></th>
										<th align="center" width="10%"><spring:message code="" text="MCA Auditor Decision" /></th>
										<th align="center" width="10%" ><spring:message code="" text="CAG Auditor Decision" /></th>
										<th align="center" ><spring:message code="" text="Action" /></th>
										<%-- <th align="center"><spring:message code="" text="Action" /></th> --%> 
									
									
								 </tr>
							</thead>
							<tbody>
								<c:if test="${not empty command.tbServiceReceiptMasBean}">
									<c:forEach items="${command.tbServiceReceiptMasBean}" var="allReceiptListDTO" varStatus="status">
										<tr>
										    <td align="center">${allReceiptListDTO.deptName}</td>
										    <td align="center">${allReceiptListDTO.rmV1}</td>
										    <td align="center">${allReceiptListDTO.receiptNumber}</td>
											<td align="center"><fmt:formatDate type="date" value="${allNoticesListDTO.rmDate}" pattern="dd-MM-yyyy" /></td>
											<td align="center">${allReceiptListDTO.rmAmount}</td>
											
											<td align="center">${allReceiptListDTO.rmLo1}</td>
											<td align="center">${allReceiptListDTO.rmLo2}</td>
											<td align="center">${allReceiptListDTO.rmLo3}</td>
											
											<td align="center"><a data-toggle="tooltip" data-placement="top" title="Action" class="btn btn-success btn-sm" data-original-title="Action" id=auditReceipt
												onclick="viewAuditReceiptByReceiptId('${allReceiptListDTO.rmRcptid}');"><i class="fa fa-bell-o"></i></a></td>
											<%-- <td align="center"><a data-toggle="tooltip" data-placement="top" title="auditReceipt" class="btn btn-success btn-sm" data-original-title="Reminder" id=auditReceipt
												onclick="editAllNoticesDataBynoticeNo('${allReceiptListDTO.rmRcptid}');"><i class="fa fa-bell-o"></i></a></td> --%>
												
										    <td class="text-center">
											
											</td> 
											   
											
											
										</tr>
									</c:forEach>
								</c:if>
							</tbody>
						</table>
					</div>
				</div>

			</form:form>
		</div>
	</div>
</div>
