<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<link href="assets/libs/jquery-datatables/css/dataTables.bootstrap.css" rel="stylesheet" type="text/css">
<script src="assets/libs/jquery-datatables/js/jquery.dataTables.min.js"></script>
<script src="assets/libs/jquery-datatables/js/dataTables.bootstrap.js"></script>

<div class="content" id="content">
	<div class="animated slideInDown">
		<div class="widget">
			<div class="widget-header">
				<h2>
					<spring:message code="history" text="Appliation Status/History" />
				</h2>
				<div class="additional-btn">
					<a href="#" data-toggle="tooltip" data-original-title="Help"><i class="fa fa-question-circle fa-lg"></i></a>
				</div>
			</div>
			<div class="widget-content padding">
				<form:form class="form-horizontal" name="Application Status/History">
					<h4 class="margin-top-0">
						<spring:message text="Application Details" code="" />
					</h4>
					<div class="form-group">

						<%--  <label class="col-sm-2 control-label"><spring:message text="Raised By" code="dashboard.raisedBy" /> </label> 
				<div class="col-sm-4">
					<span class="form-control">${appName}</span>
				</div> --%>
						<label class="col-sm-2 control-label"><spring:message text="Reference No." code="dashboard.refno" /> </label>
						<div class="col-sm-4">
							<span class="form-control">${appId}</span>
						</div>
						<label class="col-sm-2 control-label"><spring:message text="Raised Date" code="dashboard.appdate" /> </label>
						<div class="col-sm-4">
							<c:set value="${appDate}" var="applicationDate" />
							<%-- <span class="form-control">${appDate}</span> --%>
							<span class="form-control"><fmt:formatDate type="date" value="${applicationDate}" pattern="dd/MM/yyyy hh:mm a" /></span>
						</div>
					</div>
					<%-- <div class="form-group">
	               
					<label class="col-sm-2 control-label"><spring:message code="dashboard.desc"  text="Description" /> </label>
                <div class="col-sm-4">
                	<span class="form-control height-auto">${servName}</span>
                </div>
					<label class="col-sm-2 control-label"><spring:message text="Raised Date" code="dashboard.appdate" /> </label>
					<div class="col-sm-4">
					<c:set value="${appDate}" var="applicationDate"/>
					<span class="form-control">${appDate}</span>
							<span class="form-control"><fmt:formatDate type="date" value="${applicationDate}" pattern="dd/MM/yyyy" /></span>
					</div>
				</div> --%>
					<h4 class="margin-top-0">
						<spring:message text="History Details" code="" />
					</h4>
					<div id="ActionHistory" class="panel-collapse collapse in">
						<div class="table-responsive">
							<table class="table table-bordered table-condensed table-bordered" id="searchDetails">
								<thead>
									<tr>
										<th><spring:message code="care.srno" text="Sr. No." /></th>
										<th><spring:message code="care.datetime" text="Date & Time" /></th>
										<th><spring:message code="" text="Task Name" /></th>
										<th width="18%"><spring:message code="care.Action" text="Action" /></th>
										<th><spring:message code="care.employee.name" text="Name" /></th>
										<%--  <th><spring:message code="care.email" text="Email"/></th>
		    <th><spring:message code="care.designation" text="Designation"/></th> --%>
										<th width="20%"><spring:message code="care.remarks" text="Remarks" /></th>
										<%--  <th><spring:message code="care.attachments" text="Attachments"/></th> --%>
									</tr>
								</thead>
								<tbody>
									<c:set var="rowCount" value="0" scope="page" />
									<c:forEach items="${actions}" var="action" varStatus="status">
										<tr>
											<td><c:set var="rowCount" value="${rowCount+1}" scope="page" />
												<c:out value="${rowCount}"></c:out></td>
											<td><fmt:formatDate pattern="dd/MM/yyyy hh:mm a" value="${action.dateOfAction}" /></td>
											<td><c:out value="${action.taskName}"></c:out></td>
											<td><c:out value="${action.decision}"></c:out></td>
											<td><c:out value="${action.empName}"></c:out></td>
											<%--    <td><c:out value="${action.empEmail}"></c:out></td>
                  <td><c:out value="${action.empGroupDescEng}"></c:out></td> --%>
											<td><c:out value="${action.comments}"></c:out></td>
											<%-- <td>
	                  <ul>
	                  <c:forEach items="${action.attachements}" var="lookUp" varStatus="status">
	                  <li><apptags:filedownload filename="${lookUp.lookUpCode}" filePath="${lookUp.defaultVal}" actionUrl="AdminHome.html?Download"></apptags:filedownload></li>
	                  </c:forEach>
	                  </ul>
                  </td> --%>
										</tr>
									</c:forEach>
								</tbody>
							</table>
						</div>
					</div>

					<div class="text-center clear padding-10">
						<apptags:backButton url="NewWaterApplicationStatusView.html"></apptags:backButton>
					</div>
				</form:form>
			</div>
		</div>
	</div>
</div>