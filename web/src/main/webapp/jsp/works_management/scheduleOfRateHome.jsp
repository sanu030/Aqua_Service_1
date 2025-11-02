\<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<link href="assets/libs/jquery-datatables/css/dataTables.bootstrap.css" rel="stylesheet" type="text/css" />
<script src="assets/libs/jquery-datatables/js/jquery.dataTables.min.js"></script>
<script src="assets/libs/jquery-datatables/js/dataTables.bootstrap.js"></script>
<script type="text/javascript" src="js/works_management/scheduleofrate.js"></script>
<!-- Schedule of rate Master home page jsp -->
<div class="pagediv">
<apptags:breadcrumb></apptags:breadcrumb>
<div class="content" id="content">
	<div class="widget">
		<div class="widget-header">
			<h2><spring:message code="sor" text="Schedule Of Rate Master" /></h2>
			<div class="additional-btn"><a href="#" data-toggle="tooltip" data-original-title="Help"><i class="fa fa-question-circle fa-lg"></i></a> </div>
		</div>
  <div class="widget-content padding">
	<form:form action="ScheduleOfRate.html" class="form-horizontal" name="ScheduleOfRate" id="scheduleOfRate">
		<jsp:include page="/jsp/tiles/validationerror.jsp" />
		<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv"></div>
		<div class="form-group">
		    <label class="col-sm-2 control-label"><spring:message code="sor.name" text="SOR Name"/> </label> 
			<c:set var="SRMlookUp" value="SRM"/>
	        <apptags:lookupField items="${command.getLevelData(SRMlookUp)}" path="mstDto.sorCpdId" 
	            cssClass="form-control chosen-select-no-results"  hasChildLookup="false" hasId="true" showAll="false"
			     selectOptionLabelCode="applicantinfo.label.select"/>
		</div>
		<div class="form-group" >
		 <label class="col-sm-2 control-label"><spring:message code="" text="From Date" /></label>
			<div class="col-sm-4">
			  <div class="input-group">
				<form:input path="mstDto.sorFromDate" id="sorFromDate" class="form-control datepicker" value="" readonly="true" />
					<label class="input-group-addon" for="sorFromDate"><i class="fa fa-calendar"></i><span class="hide">
					<spring:message code="" text="icon" /></span><input type="hidden" id=sorFromDate></label>
			   </div>
			</div>
		 <label class="col-sm-2 control-label"><spring:message code="" text="To Date" /></label>
			<div class="col-sm-4">
			  <div class="input-group">
				<form:input path="mstDto.sorToDate" id="sorToDate" class="form-control datepickerEndDate" value="" readonly="true" />
					<label class="input-group-addon" for="sorToDate"><i class="fa fa-calendar"></i><span class="hide">
					<spring:message code="" text="icon" /></span><input type="hidden" id=sorToDate></label>
			   </div>
			</div>
		</div>
		<div class="text-center padding-bottom-20">
			<button type="button" class="btn btn-success"  id="searchSOR"><spring:message code="search.data" text="Search"/></button>
			<button type="Reset" class="btn btn-warning" onclick="resetSOR()"><spring:message code="reset.msg" text="Reset"/></button>
			<button type="button" class="btn btn-blue-2" id="createSOR"><spring:message code="add.msg" text="Add"/></button>
			<button type="button" class="btn btn-primary" id="importSOR"><spring:message code="" text="Export/Import"/></button>
		</div>
		<div class="table-responsive clear">	
		<table class="table table-striped table-bordered" id="datatables">
		<thead>
		<tr>
		<td width="30%" align="center"><spring:message code="sor.name" text="SOR Name"/></td>
		<td width="15%" align="center"><spring:message code="sor.fromdate" text="From Date"/></td>
		<td width="15%" align="center"><spring:message code="sor.toate" text="To Date"/></td>
		<td width="15%" align="center"><spring:message code="sor.action" text="Action"/></td>
		</tr>
		</thead>
		<tbody>
		<c:forEach items="${mstDtoList}" var="mstDto">
		<tr>
		<td>${mstDto.sorName}</td>
		<td>${mstDto.fromDate}</td>
		<td>${mstDto.toDate}</td>
		<td class="text-center">
		  <button type="button" class="btn btn-blue-2 btn-sm"  onClick="viewSOR(${mstDto.sorId})" title="View Schedule"><i class="fa fa-eye"></i></button>
	     <c:if test="${mstDto.sorActive eq 'Y' }"> <button type="button" class="btn btn-success btn-sm" onClick="editSOR(${mstDto.sorId})" 
	      title="Edit Schedule"><i class="fa fa-pencil"></i></button> </c:if>
         </td>
		</tr>
		</c:forEach>
		</tbody>
		</table>
		</div>
    	</form:form>
		</div>
	</div>
</div>
</div>