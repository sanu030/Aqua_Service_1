<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/file-upload.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/water/amrDepreciation.js"></script>

<apptags:breadcrumb></apptags:breadcrumb>
<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>AMR Meter History</h2>
		</div>
		<div class="widget-content padding">
			<form:form action="amrDepreciation.html" commandName="command"
				class="form-horizontal form" method="post" name="amrMeterHistory" id="amrMeterHistory">
				<div class="table-responsive">
					<table class="table table-bordered table-condensed table-bordered" id="searchDetails">
						<thead>
							<tr>
								<th><spring:message code="" text="Connection Number" /></th>
								<th><spring:message code="" text="Restoration Dates" /></th>
							</tr>
						</thead>
						<tbody>
							<c:forEach var="row" items="${meterHistory}">
								<tr>
									<td>${row[0]}</td>
									<td><fmt:formatDate value="${row[1]}" pattern="dd-MM-yyyy"/></td>
								</tr>
							</c:forEach>
						</tbody>
					</table>
				</div>
			</form:form>
		</div>
	</div>
</div>