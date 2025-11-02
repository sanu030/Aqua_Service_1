<%@ tag language="java" pageEncoding="ISO-8859-1"%>

<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>

<%@ attribute name="filename" required="true" rtexprvalue="true" type="java.lang.String" %>
<%@ attribute name="filePath" required="true" rtexprvalue="true" type="java.lang.String" %>
<%@ attribute name="actionUrl" required="true" rtexprvalue="true" type="java.lang.String" %>
<%@ attribute name="eipFileName" required="false" rtexprvalue="true" type="java.lang.String" %>
<%@ attribute name="dmsDocId" required="false"  %>


<c:set var="search" value="\\" />
<c:set var="replace" value="\\\\" />
<c:set var="path" value="${fn:replace(filePath,search,replace)}" />
<c:if test="${filename eq 'EIP'}">
<a href="javascript:void(0);" onclick="downloadFile('${path}','${actionUrl}')"><i class="fa fa-download"></i> ${eipFileName}</a>
</c:if>
<c:if test="${filename ne 'EIP'}">
<c:choose>
<c:when test="${command.isDMS}">
<c:set var = "urlValue" value = "${actionUrl}"/>
 <c:set var = "url" value ="${fn:replace(urlValue, 'Download', 'DownloadFile')}" />
  <a href="javascript:void(0);" onClick="downloadDmsFile('${dmsDocId}','${filename}','${url}' )"> <i class="fa fa-download"></i>${filename}</a>
</c:when>
<c:otherwise>
<a href="javascript:void(0);" onclick="downloadFile('${path}${replace}${filename}','${actionUrl}')"><i class="fa fa-download"></i> ${filename}</a>
</c:otherwise>
</c:choose>
</c:if>

