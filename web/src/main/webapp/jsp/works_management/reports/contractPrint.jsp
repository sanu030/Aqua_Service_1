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
	src="js/works_management/reports/contractPrint.js"></script>
<link href="assets/libs/jquery-datatables/css/dataTables.bootstrap.css"
	rel="stylesheet" type="text/css" />

<div class="content">
	<div class="widget">
		<div class="widget-content padding">
			<div id="export-excel">
				<div class="row">
					<div class="col-xs-3">
						<img src="${userSession.orgLogoPath}" width="80">
					</div>
					<div class="col-xs-6 text-center">
						<h3 class="text-extra-large margin-bottom-0 margin-top-0">${ userSession.getCurrent().organisation.ONlsOrgname}</h3>
						<p class="excel-title">
						<h4>
							<strong><spring:message code="agreement.content1"
									text="" /></strong>
						</h4>
						</p>
					</div>
				</div>
				<div>

                  <div class="form-group">
                 
					 <div class="col-sm-6 col-xs-6 text-left" >
						<p>
							<spring:message code="agreement.content2" text="" />${command.contractAgreementSummaryDTO.contNo} &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
						</p>
					</div> 
					<div class="col-sm-6 col-xs-6 text-right">
						<p>
							<spring:message code="" text="Date : " />${command.contractAgreementSummaryDTO.contDate}
						</p>
					</div>
        </div>
					<br>
					<div class="col-sm-12">
						
						<h4>
							<spring:message code="agreement.content3" text="" />
							&nbsp;&nbsp;${ userSession.getCurrent().organisation.ONlsOrgname}
							<spring:message code="agreement.content4" text="" />
							&nbsp;&nbsp;${command.tenderWorkDto.vendorName}
							<spring:message code="agreement.content5" text="" />
							&nbsp;&nbsp;${command.contractAgreementSummaryDTO.contDate}
							<spring:message code="agreement.content6" text="" />
						</h4>
						


						
						<h4>
							<spring:message code="agreement.content7" text="" />
							&nbsp;&nbsp;${command.tenderWorkDto.workName}
							<spring:message code="agreement.content8" text="" />
							&nbsp;&nbsp;${command.tenderWorkDto.tndDate}
							<spring:message code="agreement.content9" text="" />
							&nbsp;&nbsp;${command.tenderWorkDto.vendorName}
							<spring:message code="agreement.content10" text="" />
						</h4>
						
						<br>
						<p>
						<h4>
							<spring:message code="agreement.content11" text="" />
							&nbsp;&nbsp;${command.tenderWorkDto.vendorName}
							<spring:message code="agreement.content12" text="" />
						</h4>
						
						<p>
						<h4>
							<spring:message code="agreement.content13" text="" />
						</h4>
						
					</div>
					<div class="clear"></div>
					<div class="margin-top-30">
						<div class="col-sm-12 col-xs-5">
							
							<h4>
								<spring:message code="agreement.content14" text="" />
							</h4>
							<h4>
								<spring:message code="agreement.content15" text="" />
							</h4>
							
							<h4>
								<spring:message code="agreement.content16" text="" />
							</h4>
							</div>
							<div class="clear"></div>
							<div class="col-sm-4 col-xs-5">
							<h4>
								<spring:message code="agreement.content15" text="" />
							</h4>
							<h4>
								<spring:message code="agreement.content16" text="" />
							</h4>
							
						</div>
						
						<div class="col-sm-4 col-xs-4">
							
							<h4>
								<spring:message code="agreement.content17" text="" />
							</h4>
							<h4>
								${ userSession.getCurrent().organisation.ONlsOrgname}
							</h4>
							
						</div>
						<div class="col-sm-4 col-xs-3">
							
	                         <h4>
								${command.tenderWorkDto.vendorName}
							</h4>
							<h4>
								<spring:message code="" text="Vendor Name" />
							</h4>
							
						</div>
					</div>
				</div>
		</div>
	</div>
</div>
</div>
