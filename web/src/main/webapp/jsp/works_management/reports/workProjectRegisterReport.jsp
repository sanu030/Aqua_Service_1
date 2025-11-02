<!-- Start JSP Necessary Tags -->
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/mainet/file-upload.js"></script>
<script type="text/javascript"
	src="js/works_management/reports/workProjectRegisterReport.js"></script>
<script type="text/javascript">
	
</script>s
<%
    response.setContentType("text/html; charset=utf-8");
%>
<apptags:breadcrumb></apptags:breadcrumb>

<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2><spring:message code="work.project.status.report"/></h2>
		</div>
		<div class="widget-content padding">
			<form action="" method="get" class="form-horizontal">
				<div id="receipt">
				
					<div class="row margin-top-20 clear">
				<div class="col-sm-10 text-right">
						<p><spring:message code="" text="Date:" /></p>
					</div>
					<div class="col-sm-2 col-xs-2 margin-bottom-10">
					<b><fmt:formatDate value="<%=new java.util.Date()%>" pattern="dd/MM/yyyy" /> <fmt:formatDate value="<%=new java.util.Date()%>" pattern="hh:mm a" /></b>
					</div>
					</div>
					<div class=" col-sm-12 col-xs-12 text-center">
						<h3 class="margin-bottom-0">
							<spring:message code=""
								text="${userSession.organisation.ONlsOrgname}" />
						</h3>
						<%-- <p>
							<spring:message code=""
								text="${userSession.organisation.orgAddress}" />

						</p> --%>
					</div>
					
					<div class="col-xs-12 col-sm-12 text-center">
						<h3 class="margin-bottom-0 margin-top-0 padding-top-30 text-bold">
							<spring:message code="work.project.status.report"
								text="" />
						</h3>
					</div>
					<div class="clearfix padding-20"></div>
					<div class="container">
                       <table class="table table-bordered  table-fixed">
						 <thead>
							<tr>
							<c:if test="${command.projectStatusReportDetDto[0].wmSchNameEng ne null}">
                        	<th width="8%"><spring:message code="project.master.schemename" text="Scheme Name"/></th>   
                        	</c:if>	
								<th scope="col" width="10%" align="center"><spring:message code="work.def.projname" text="Project Name"/></th>
								<th scope="col" width="10%" align="center"><spring:message code="work.def.workType" text="Type of Work"/></th>
								<th scope="col" width="5%" align="center"><spring:message code="work.estimate.work.name" text="Work Name"/></th>
								<th scope="col" width="8%" align="center"><spring:message code="tender.estimated.number" text="Estimated Number"/></th>
								<th scope="col" width="8%" align="center"><spring:message code="tender.estimated.amount" text="Estimated Amount"/></th>
								<th scope="col" width="8%" align="center"><spring:message code="work.sanction.tender.amt" text="Sanctioned Tender Amount"/></th>
								<th scope="col" width="6%" align="center"><spring:message code="work.estimate.status" text="Status"/></th>
								<th scope="col" width="9%" align="center"><spring:message code="work.bill.received.date" text="Bill received till Date"/></th>
								<th scope="col" width="9%" align="center"><spring:message code="work.payment.tilldate" text="Payment is done till Date"/></th>
							</tr>
						</thead>
						<tbody>
				
						<c:forEach  items="${command.projectStatusReportDetDto}" var="dto" varStatus="status1">
							 <tr> 
							 
							 		
									<c:if test="${dto.wmSchNameEng ne null}">
			                          <td class="text-center">${dto.wmSchNameEng} </td>
			                        </c:if>

									<%-- <td>${dto.wmSchNameEng}</td> --%>
									<td>${dto.projNameEng}</td>
									<td>${dto.workTypeDesc}</td>
									<td>${dto.workName}</td>
									<td>${dto.workeEstimateNo}</td>
									<td>${dto.workEstimAmount}</td>
									<td>${dto.tenderAmount}</td>
									<td>${dto.status}</td>
									<td>${dto.billReceivedDateDesc}</td> 
									<td>${dto.paymentisDoneTillDateDesc}</td> 
								</tr>
								</c:forEach>
							
						</tbody>
					</table>

					</div>
					<div class="text-center hidden-print padding-10">
						<button onClick="printdiv('receipt');"
							class="btn btn-primary hidden-print">
							<i class="fa fa-print"></i><spring:message code="work.estimate.report.print"/>
						</button>
						<button type="button" class="button-input btn btn-danger"
									name="button-Cancel" onclick="backReportForm();"
									id="button-Cancel">
									<spring:message code="scheme.master.back" text="" />
						</button>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>
