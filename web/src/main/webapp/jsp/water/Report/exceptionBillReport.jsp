<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/file-upload.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/water/exceptionBillReport.js"></script>

<%
	response.setContentType("text/html; charset=utf-8");
%>




<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>
				<spring:message code="exceptionBillReport.header" text="Exception Bill Report"/>
			</h2>
		</div>
		<div class="widget-content padding">
			<form:form action="ExceptionBillReport.html" id="exceptionBillReport"
				class="form-horizontal " >
				<jsp:include page="/jsp/tiles/validationerror.jsp" />
				<div class="error-div alert alert-danger alert-dismissible"
					id="errorDivId" >
			    </div>
				
							<div class="form-group">
								
									<apptags:select labelCode="Ward" isMandatory="true"
										items="${command.location}"
										path="binderAndWardReportDTO.locId"
										selectOptionLabelCode="select" isLookUpItem="true"
										cssClass="form-control"></apptags:select>
								

							</div>
														
						

						
				<div class="text-center padding-top-10">
					<button type="button" class="btn btn-success" id="search"
						onClick="exceptionBillReport(this)" data-original-title="View">
						<spring:message code="solid.waste.print" text="Print"></spring:message>
					</button>
					<button type="Reset" class="btn btn-warning">
						<spring:message code="solid.waste.reset" text="Reset" />
					</button>
					
				</div>
			</form:form>
		</div>
	</div>
</div>