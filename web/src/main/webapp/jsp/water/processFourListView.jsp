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

<script>
function getProcessFourView(id){
	
	var requestData = {
			"id":id,
	};
  	var URL = 'ProcessApproval.html?getProcessFourData';
  	var	 ajaxResponse =__doAjaxRequest(URL,'POST',requestData, false);
  	$("#processviewDivList").html(ajaxResponse);
}

function saveOrUpdate(element) {
		 return saveOrUpdateForm(element,"Your application for new Water connection saved successfully!", 'AdminHome.html', 'saveProcessFive');
  }
</script>
	
<div class="padding-top-20" id="viewPro5Div"></div>	

<div id="processviewDivList">
			<form:form action="ProcessFive.html"
				class="form-horizontal form" name="ProcessFive" id="ProcessFive">
				<jsp:include page="/jsp/tiles/validationerror.jsp" />
				<table id="tbl2" class="table table-bordered">
					<tr>
							<th>IDN No.</th>
							<th>Building No.</th>
							<th>Building Name</th>
							<th>Action</th>
													
						</tr>
				<c:forEach items="${command.processFourList}" var="data">
						
						<tr>
							<td><form:input path="" value="${data.process4Master.idnNo}" class="form-control" type="text"  readonly="true"/></td>
							<td><form:input path="" value="${data.buildingNoDesc}" class="form-control" type="text"  readonly="true"/></td>
							<td><form:input path="" value="${data.buildingName}" class="form-control" type="text"  readonly="true"/></td>
							<td><a data-toggle="tooltip" data-placement="top"
															title="View" class="btn btn-danger btn-sm"
															data-original-title="<spring:message code="" text="View"/>"
															id=viewData onclick="getProcessFourView(${data.process4Master.abmProc4iId})"><i
																class="fa fa-eye"></i></a></td>
						</tr>
				
				</c:forEach>
				</table>
				
			</form:form>
		</div>
