<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<jsp:useBean id="date" class="java.util.Date" scope="request" />
<script type="text/javascript"
	src="js/works_management/reports/completionCertificate.js"></script>
<apptags:breadcrumb></apptags:breadcrumb>

<div class="content">
	<!-- Start Content here -->
	<div class="widget">
		<div class="widget-content padding">
			<form action="" method="get" class="form-horizontal">
				<div id="receipt">
					<div id="export-excel">
						<div class="row">
							<div class="col-xs-3">
								<img src="${userSession.orgLogoPath}" width="80">
							</div>
							<div class="col-xs-6 text-center">
								<h3 class="text-extra-large margin-bottom-0 margin-top-0">${ userSession.getCurrent().organisation.ONlsOrgname}</h3>
								<!-- <p class="excel-title"> -->
								<p class="text-bold">
									<spring:message code="completion.content1"
											text="" />
								</p>
								<!-- </p> -->
							</div>

						</div>
						<div>


							<br>
							<div class="col-sm-12">

								<p class="text-bold"> <spring:message code="completion.content2"
										text="" />
									&nbsp;&nbsp;${command.contractCompletionDto.contDate}
									<spring:message code="completion.content3" text="" />
									&nbsp;&nbsp;${command.contractCompletionDto.contractorName} <spring:message
										code="completion.content4" text="" />
									&nbsp;&nbsp;${command.contractCompletionDto.completionDate }

								</p>




							</div>
							<div class="clear"></div>
								<div class="col-sm-4 col-xs-4 col-sm-offset-8 col-xs-offset-8 margin-top-10">
									<p class="text-bold">
									
										<spring:message code="completion.content5" text="" />
									</p>

								</div>

						</div>
					</div>
				</div>
				<div class="text-center hidden-print padding-10">
					<button onclick="PrintDiv('');"
						class="btn btn-success hidden-print" type="button">
						<i class="fa fa-print"></i>
						<spring:message code="work.estimate.report.print" text="" />
					</button>
					<button type="button" class="btn btn-danger"
						onclick="window.location.href='CompletionCertificate.html'">
						<spring:message code="account.bankmaster.back" text="Back" />
					</button>
				</div>

			</form>
		</div>
	</div>
</div>