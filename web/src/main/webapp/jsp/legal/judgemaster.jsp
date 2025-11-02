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
<script type="text/javascript" src="js/legal/judgemaster.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<!-- End JSP Necessary Tags -->

<apptags:breadcrumb></apptags:breadcrumb>
<!-- Start Content here -->
<div class="content">
	<!-- Start Main Page Heading -->
	<div class="widget">
		<div class="widget-header">
			<h2>
				<strong><spring:message code="lgl.judgemaster"
						text="judgemaster" /></strong>
			</h2>
		</div>

		<div class="widget-content padding">
		<!-- Start Form -->
			<form:form action="JudgeMaster.html" class="form-horizontal form"
				name="" id="">
				<!-- Start Validation include tag -->
				<jsp:include page="/jsp/tiles/validationerror.jsp" />
				<!-- End Validation include tag -->
	
				<!-- Start button -->
				<div class="text-center clear padding-10">
					<button type="submit" class="button-input btn btn-success"
						onclick="openAddJudgeMaster('JudgeMaster.html','AddJudgeMaster');"
						name="button-Add" style="" id="button-submit">
						<spring:message code="lgl.add" text="Add" />
					</button>
				</div>
				<!-- End button -->
				
				<div class="table-responsive">
					<div class="table-responsive margin-top-10">
						<table class="table table-striped table-condensed table-bordered"
							id="id_judgeMasterTbl">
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
									<th><spring:message code="lgl.action" text="Action" /></th>
	
								</tr>
							</thead>
							<tbody>
								<c:forEach items="${command.judgeMasterDtos}" var="judge"
									varStatus="loop">
									<tr>
										<td align="center">${judge.id}</td>
										<td align="center">${judge.judgeFName}</td>
										<td align="center">${judge.judgeLName}</td>
										<td align="center">
											${command.getNonHierarchicalLookUpObject(judge.judgeGender).getLookUpDesc()}
										</td>
										<td align="center"><fmt:formatDate pattern="dd/MM/yyyy" value="${judge.judgeDob}" /></td>
										<td align="center">${judge.judgeContactNo}</td>
										<td align="center">${judge.judgeEmail}</td>
										<td align="center">${judge.judgeAddress}</td>
										<td class="text-center">
											<button type="button" class="btn btn-blue-2 btn-sm"
												title="View JudgeDetails"
												onclick="modifyJudge(${judge.id},'JudgeMaster.html','ViewJudgeMaster','V')">
												<i class="fa fa-eye"></i>
											</button>
											<button type="button" class="btn btn-warning btn-sm"
												title="Edit JudgeDetails"
												onclick="modifyJudge(${judge.id},'JudgeMaster.html','EditJudgeMaster','E')">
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
