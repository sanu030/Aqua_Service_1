<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<%
	response.setContentType("text/html; charset=utf-8");
%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<script type="text/javascript" src="js/mainet/file-upload.js"></script> 
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/helpDocs/helpDocs.js"></script>

<ol class="breadcrumb">
			<li><a href="DeptHomeEIP.html"><spring:message code="menu.home"/></a></li>
			<li><a href="javascript:void(0);"><spring:message code="menu.webportal"/></a></li>
			<li><a href="javascript:void(0);"><spring:message code="eip.transactions"/></a></li>
			<li class="active"><spring:message code="eip.admin.helpDocs.breadcrumb" /></li>
		</ol>
<c:if test="${not command.hasValidationErrors()}">
</c:if>
<%
	request.setCharacterEncoding("UTF-8");
	response.setContentType("text/html;charset=UTF-8");
%>

<script>

  function saveForm(element)
{
	return saveOrUpdateForm(element, "Help Document Saved Successfully!", 'CommonHelpDocs.html', 'saveform');
}  

	</script>
	<script type="text/javascript">
	
	$( document ).ready(function() {
		<script type="text/javascript">
	
		$( document ).ready(function() {
			
		var deptcode = $('#deptCode').val();
	
		var serviceURl = $('#hideService').val();
	
		$("#serviceUrl").find('option:gt(0)').remove();
			
			if(deptcode != '0'){
				
				
				var postdata = 'deptcode=' + deptcode;
				
				var json = __doAjaxRequest('HelpDoc.html?serviceList',
						'POST', postdata, false, 'json');
			    
				var  optionsAsString='';
				for(var i = 0; i < json.length; i++) {
				    optionsAsString += "<option value='" + json[i].lookUpCode + "'>" + json[i].lookUpCode + "</option>";
				}
				$("#serviceUrl").append( optionsAsString );
				
				$('#serviceUrl option[value="' + serviceURl + '"]').prop('selected', true); 
			}
			
			
		});
		</script>
		
		<div class="content" >
        <div class="widget">
		<div class="widget-header">
        <h2> <strong><spring:message code="eip.admin.helpDocs.breadcrumb" /></strong></h2>
        </div>
        <div class="widget-content padding">
		<form:form action="HelpDoc.html"  name="frmHelpDoc" id="frmHelpDoc" method="post" class="form-horizontal">
		<jsp:include page="/jsp/tiles/validationerror.jsp" />
		<input type="hidden" value="A" name="modeOfType">
		<div class="form-group">
		<label class="col-sm-2 control-label required-control"><spring:message code="" text="Form Name" /></label>
		<div class="col-sm-4">
		<form:select path="entity.moduleName"  cssClass=" form-control mandClassColor" id="deptCode">
		<form:option value="0" > <spring:message code="" text="Select Form Name"/></form:option> 
		<c:forEach items="${command.nodes}" var="look">
		<form:option value="${look.key}" label="${look.value}"/>
		</c:forEach>
		</form:select>
		</div>
		</div>
		<table class="table table-bordered">
              <tr>
			  <th>Language</th>
			  <th width="60%">Document</th></tr>
			  <tr>
			  <td>Upload Help Document For English </td>
			  <td>
			  <apptags:formField fieldType="7" fieldPath="entity.cfcAttachments[0].attPath" labelCode="" hasId="true" isMandatory="true"
						fileSize="COMMOM_MAX_SIZE" currentCount="0" showFileNameHTMLId="true" folderName="0" maxFileCount="CHECK_LIST_MAX_COUNT"
						validnFunction="CHECK_LIST_VALIDATION_EXTENSION_HELPDOC"/>
			  </td>
			  </tr>
						
			  <tr>
			  <td>Upload Help Document For Regional</td>
			  <td> <apptags:formField fieldType="7" fieldPath="entity.cfcAttachments[1].attPath" labelCode="" hasId="true" isMandatory="true"
						fileSize="COMMOM_MAX_SIZE" currentCount="1" showFileNameHTMLId="true" folderName="1" maxFileCount="CHECK_LIST_MAX_COUNT"
						validnFunction="CHECK_LIST_VALIDATION_EXTENSION_HELPDOC"/>
			  </td>
			  </tr>
			  </table>
							
		<div class="text-center padding-top-10">				
				<input type="submit" class="btn btn-success"	onclick="return saveForm(this);" value="<spring:message code="eip.admin.helpDocs.save"/>" /> 
				<apptags:backButton url="CommonHelpDocs.html" cssClass="btn btn-primary"/>
				<input type="button" id="Reset" class="btn btn-warning" value="Reset" onclick="openForm('HelpDoc.html')"></input>
		</div>
		</form:form>
		</div>
		</div>
		</div>