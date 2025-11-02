<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%
	response.setContentType("text/html; charset=utf-8");
%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>

<ul>
	<c:forEach var="node" items="${node}">

		<c:set var="ccnStatus" value="${node.csCcnStatus}" />


		<c:choose>
			<c:when test="${fn:contains(ccnStatus, 'CX')}">
				<li id="connectionNumber" class="folder" data="addClass: 'permcutoff'"><a target="" href='#'>${node.csCcn} - ${node.csCcnStatus}</a> <c:set var="node" value="${node.parentList}" scope="request" /> <jsp:include
						page="helpDeskDynaTree.jsp"></jsp:include>
						
						</li>
			</c:when>

			<c:otherwise>
				<c:if test="${node.cutStatus eq 'C'}">
					<li id="connectionNumber" class="folder" data="addClass: 'cutoff'"><a target="" href='#'>${node.csCcn} - ${node.csCcnStatus}-Cut-OFF </a>  <c:set var="node" value="${node.parentList}" scope="request" /> <jsp:include
							page="helpDeskDynaTree.jsp"></jsp:include>
						
						
						
						</li>
				</c:if>

				<c:if test="${node.cutStatus eq 'R' || node.cutStatus eq null }">
					<li id="connectionNumber" class="folder" data="addClass: 'live'"><a target="" href='#'>${node.csCcn} - ${node.csCcnStatus} </a> <c:set var="node" value="${node.parentList}" scope="request" /> <jsp:include
							page="helpDeskDynaTree.jsp"></jsp:include></li>
				</c:if>
			</c:otherwise>
		</c:choose>








	</c:forEach>
</ul>
