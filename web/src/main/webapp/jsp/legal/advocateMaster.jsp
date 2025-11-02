<!-- Start JSP Necessary Tags -->
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<link href="assets/libs/jquery-datatables/css/dataTables.bootstrap.css"	rel="stylesheet" type="text/css" />
<script src="assets/libs/jquery-datatables/js/jquery.dataTables.min.js"></script>
<script src="assets/libs/jquery-datatables/js/dataTables.bootstrap.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript"
	src="js/legal/advocateMaster.js"></script>
<!-- End JSP Necessary Tags -->

<apptags:breadcrumb></apptags:breadcrumb>
<!-- Start Content here -->
<div class="content">
	<!-- Start Main Page Heading -->
	<div class="widget">
		<div class="widget-header">
			<h2>
				<strong><spring:message code="lgl.advocatemaster"
						text="Advocate Master"/></strong>
			</h2>
			<apptags:helpDoc url="AdvocateMaster.html" />
		</div>

		<div class="widget-content padding">
		<!-- Start Form -->
			<form:form action="AdvocateMaster.html" class="form-horizontal form"
				name="" id="">
				<!-- Start Validation include tag -->
				<jsp:include page="/jsp/tiles/validationerror.jsp" />
				<!-- End Validation include tag -->
	
				<!-- Start button -->
				<div class="text-center clear padding-10">
					<button type="submit" class="button-input btn btn-success"
						onclick="openAddAdvocateMaster('AdvocateMaster.html','AddAdvocateMaster');"
						name="button-Add" style="" id="button-submit">
						<spring:message code="lgl.add" text="Add" />
					</button>
				</div>
				<!-- End button -->
				
				<div class="table-responsive">
					<div class="table-responsive margin-top-10">
						<table class="table table-striped table-condensed table-bordered"
							id="id_advocateMasterTbl">
							<thead>
								<tr>
									<th><spring:message code="lgl.Srno" text="Sr. No." /></th>
									<th><spring:message code="lgl.firstName" text="First Name" /><span
										class="mand">*</span></th>
									<th><spring:message code="lgl.lastName" text="Last Name" /><span
										class="mand">*</span></th>
									<th><spring:message code="lgl.gender" text="Gender" /><span
										class="mand">*</span></th>
									<th><spring:message code="lgl.dateOfBirth"
											text="Date Of Birth" /><span class="mand">*</span></th>
									<th><spring:message code="lgl.phoneNumber"
											text="Phone Number" /> <span class="mand">*</span></th>
									<th><spring:message code="lgl.email" text="Email" /> <span
										class="mand">*</span></th>
									<th><spring:message code="lgl.address" text="Address" /> <span
										class="mand">*</span></th>
										
									<th width="100"><spring:message
										code="lgl.advocate.status" text="Status" /></th>
									
									<th width="100"><spring:message code="lgl.action" text="Action" /></th>
	
								</tr>
							</thead>
							<tbody>
								<c:forEach items="${command.advocateMasterDTOList}" var="item"
									varStatus="loop">
									<tr>
										<td align="center">${item.advId}</td>
										<td align="center">${item.advFirstNm}</td>
										<td align="center">${item.advLastNm}</td>
										<td align="center">
											${command.getNonHierarchicalLookUpObject(item.advGen).getLookUpDesc()}
										</td>
										<td align="center"><fmt:formatDate pattern="dd/MM/yyyy" value="${item.advDob}" /></td>
										<td align="center">${item.advMobile}</td>
										<td align="center">${item.advEmail}</td>
										<td align="center">${item.advAddress}</td>
										<td class="text-center"><c:choose>
											<c:when test="${item.advStatus eq 'Y'}">
												<a href="#" class="fa fa-check-circle fa-2x green "
													title="Active"></a>
											</c:when>
											<c:otherwise>
												<a href="#" class="fa fa-times-circle fa-2x red "
													title="InActive"></a>
											</c:otherwise>
										</c:choose></td>										
										<td class="text-center">
											<button type="button" class="btn btn-blue-2 btn-sm"
												title="View Advocte Details"
												onclick="getAdvocateMasterView('AdvocateMaster.html','ViewAdvocateMaster', ${item.advId})">
												<i class="fa fa-eye"></i>
											</button>
											<button type="button" class="btn btn-warning btn-sm"
												title="Edit Advocte Details"
												onclick="getAdvocateMaster('AdvocateMaster.html','EditAdvocateMaster', ${item.advId})">
												<i class="fa fa-pencil"></i>
											</button>
										</td>
									</tr>
								</c:forEach>
							</tbody>
						</table>
					</div>
				</div>
			</form:form>
			<!-- End Form -->
		</div>
	</div>
	<!-- End Widget Content here -->
</div>
<!-- End of Content -->
