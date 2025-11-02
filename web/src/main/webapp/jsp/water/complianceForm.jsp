<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/file-upload.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/water/ComplianceCertiDetails.js"></script>
<script>
	function submitDecision() {
		var decision = $('input[name="complianceDecision"]:checked').val();
		if (decision == 'MCGM') {

		} else {

		}
	}
</script>

<apptags:breadcrumb></apptags:breadcrumb>

<!-- Start Content here -->
<div class="content">
	<!-- Start info box -->
	<div class="widget">
		<div class="widget-header">
			<h2>Compliance Of Permission Form Conditions</h2>
			<div class="additional-btn">
				<a href="#" data-toggle="tooltip" data-original-title="Help"><i class="fa fa-question-circle fa-lg"></i><span class="hide">Help</span></a>
			</div>
		</div>
		<div class="widget-content padding">
			<form:form action="ComplianceCertificate.html" method="post" class="form-horizontal" name="ComplianceCertificate" id="ComplianceCertificate">
				<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv" style="display: none;"></div>
				<div class="panel-group accordion-toggle padding-bottom-20" id="accordion_single_collapse">
					<c:set var="loopCount" value='0' />
					<c:if test="${not empty command.attachmentList}">
						<div class="panel panel-default">
							<div class="panel-heading">
								<h4 class="panel-title">
									<a data-toggle="collapse" class="collapsed" data-parent="#accordion_single_collapse" href="#checkListDocs"><spring:message code="checklistVerification.tableCaption" /> </a>
								</h4>
							</div>
							<div id="checkListDocs" class="panel-collapse collapse">
								<div class="panel-body">
									<div class="table-responsive">
										<table class="table table-hover table-bordered table-striped">
											<tr>
												<th><spring:message code="checklistVerification.srNo" /></th>
												<th><spring:message code="checklistVerification.document" /></th>
												<th><spring:message code="checklistVerification.fileName" /></th>
												<%-- <th><spring:message code="checklist.remark" text="Remark"/></th>  --%>
											</tr>

											<c:forEach var="singleDoc" items="${command.documentsList}" varStatus="count">

												<c:if test="${count.index eq 0}">
													<input type="hidden" value=" ${fn:length(command.documentsList)}" id="attSize">
												</c:if>
												<tr>
													<td>${count.count}</td>
													<td>${singleDoc.lookUpDesc}</td>
													<td class="row1"><c:set var="links" value="${fn:split(singleDoc.defaultVal,',')}" /> <c:forEach items="${singleDoc.defaultVal}" var="download" varStatus="status">
															<apptags:filedownload filename="${singleDoc.lookUpCode}" dmsDocId="${singleDoc.lookUpType}" filePath="${download}" actionUrl="ComplianceCertificate.html?Download"></apptags:filedownload>
														</c:forEach></td>
												</tr>
											</c:forEach>
										</table>
									</div>
								</div>
							</div>
						</div>
					</c:if>
				</div>
				<div class="form-group">
					<div class="col-xs-12">
						<p class="margin-top-5">
							<span class="pull-left padding-right-30"> <span class="pull-left">1.Certification of work mentioned in the Permission Form through Consultant</span> <form:radiobutton class="pull-left margin-top-3 margin-left-5 " path="complianceDecision" value="CONSULTANT" />
							</span> <span class="pull-left"> <span class="pull-left">2.Certification of work mentioned in the Permission Form through M.C.G.M.</span> <form:radiobutton class="pull-left margin-top-3 margin-left-5" path="complianceDecision" value="MCGM" />
							</span>
						</p>
					</div>
				</div>

				<div class="text-center">
					<form:button type="button" class="btn btn-blue-2" onclick="submitDecision()" id="submitdiv">
						<spring:message code="water.btn.submit" />
					</form:button>
					<input type="button" class="btn btn-danger" onclick="window.location.href='AdminHome.html'" value="<spring:message code="water.btn.cancel"/>" />
				</div>

			</form:form>
		</div>
	</div>
</div>

