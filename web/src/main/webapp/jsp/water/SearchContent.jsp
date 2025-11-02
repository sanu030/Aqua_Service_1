<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%
	response.setContentType("text/html; charset=utf-8");
%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>


<ol class="breadcrumb">
	<li><a href="AdminHome.html"><i class="fa fa-home"></i> <spring:message code="menu.home" /></a></li>
	<li class="active"><spring:message code="fast.search.result.header" /></li>
</ol>
<div class="content">
	<!-- Start info box -->
	<div class="widget">
		<div class="widget-header">
			<h2>
				<spring:message code="fast.search.result" />
			</h2>
		</div>
		<div class="widget-content padding sitemap">
			<ul class="search-list searchResult">

				<c:if test="${not empty command.propList}">

					<c:forEach items="${command.propList}" var="list1">

						<c:set var="parts" value="${fn:split(list1.name,',')}"></c:set>


						<c:choose>
							<c:when test="${parts[1] eq 'OK'}">
								<li><a href="${parts[2]}"><spring:message code="${parts[0]}" text="Please click" /> </a></li>
							</c:when>
							<c:otherwise>
								<li><a href="javascript:void(0);" onclick="redirecttoPage(${parts[1]})"><spring:message code="${parts[0]}" text="Please click" /> </a></li>
							</c:otherwise>
						</c:choose>


					</c:forEach>

				</c:if>
				<c:if test="${not empty command.details}">

					<c:forEach items="${command.details}" var="list1">
						<%--    <li><a onclick="redirecttoPage('${list1.smfaction}');">${list1.smfname}</a></li> --%>
						<li><a onclick="openRelatedForm('${list1.smfaction}');">${list1.smfname}</a></li>


					</c:forEach>

				</c:if>

				<c:if test="${empty command.propList && empty command.details }">
					<div class="alert alert-danger text-center padding-10" role="alert">
						<h3>
							<spring:message code="search.no.result"></spring:message>
						</h3>
					</div>

				</c:if>


			</ul>

		</div>
	</div>
</div>
