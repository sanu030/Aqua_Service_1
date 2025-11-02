			
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
			
			
			<c:choose>
			<c:when test="${command.slumOrNonSlum eq 'N'}">
			<c:if test="${command.applicationType eq 'H'}">
			<jsp:include page="/jsp/water/HumanitarianP-Form.jsp"></jsp:include>
			</c:if>
			<c:if test="${command.applicationType eq 'L'}">
			<jsp:include page="/jsp/water/LabourP-Form.jsp"></jsp:include>
			</c:if>
			<c:if test="${command.applicationType eq 'P'}">
			<jsp:include page="/jsp/water/PermanentP-Form.jsp"></jsp:include>
			</c:if>
			<c:if test="${command.applicationType eq 'C'}">
			<jsp:include page="/jsp/water/ConstructionP-Form.jsp"></jsp:include>
			</c:if>
			</c:when>
			<c:otherwise>
			<jsp:include page="/jsp/water/SlumP-Form.jsp"></jsp:include>
			</c:otherwise>
			</c:choose>