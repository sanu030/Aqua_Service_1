<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/loi/loidashboard.js"></script>
<script>

$( document ).ready(function(){
	
	$('.lessthancurrdate').datepicker({
		dateFormat: 'dd/mm/yy',	
		changeMonth: true,
		changeYear: true,
		maxDate: '-0d',
		yearRange: "-100:-0"
	});
});

</script>
<!--     <ol class="breadcrumb">
      <li><a href="admin-home.html"><i class="fa fa-home"></i></a></li>
      <li>Home</li>
      <li>LOI</li>
      <li class="active">LOI Print</li>
    </ol> -->
    <!-- ============================================================== --> 
    <!-- Start Content here --> 
    <!-- ============================================================== -->
   <div id="loiPrint" class="padding-20">
    <div class="content">
      <div class="widget">
        <div class="widget-header">
          <h2><strong>LOI Print</strong></h2>
        </div>
        <div class="widget-content padding">         
      <form:form action="#" method="POST" class="form-horizontal" id="loiprintform">	
          <c:if test="${command.loiMaster.loiRecordFound eq 'Y' }">
 	        <h4>Application Details</h4>		  
            <div class="form-group">
              <label class="col-sm-2 control-label">Service Name</label>
              <div class="col-sm-4">
                <form:input path="searchDto.serviceName" type="text" class="form-control" readonly="true"/>
              </div>
              <label class="col-sm-2 control-label">Application Number</label>
              <div class="col-sm-4">
                <form:input path="loiMaster.loiApplicationId" type="text" class="form-control" readonly="true"/>
              </div>
            </div>
			<h4>Letter of Indent (LOI) Details</h4>

            <div class="form-group">
              <label class="col-sm-2 control-label">LOI Number</label>
              <div class="col-sm-4"> <form:input path="loiMaster.loiNo" type="text" class="form-control" readonly="true"/></div> 
              <label class="col-sm-2 control-label">LOI Date</label>
              <div class="col-sm-4"><fmt:formatDate pattern="dd/MM/yyyy" value="${command.loiMaster.loiDate}" /></div>
            </div>
               
             <h4>Applicant Details</h4>  
              <div class="form-group">
              <label class="col-sm-2 control-label">Applicant Mobile No</label>
              <div class="col-sm-4">
                <form:input path="searchDto.mobileNo" type="text" class="form-control" readonly="true"/>
              </div>
              <label class="col-sm-2 control-label">Applicant EmailId</label>
              <div class="col-sm-4">
               <form:input path="searchDto.email" type="text" class="form-control" readonly="true"/>
              </div>
            	</div>
            
 			 <div class="form-group">
              <label class="col-sm-2 control-label">Applicant Name</label>
              <div class="col-sm-4">
                <form:input path="searchDto.applicantName" type="text" class="form-control" readonly="true"/>
              </div>
            </div>
			
			<h4>LOI Fees and Charges in Details</h4>
			<div class="table-responsive">
            <table class="table table-bordered table-striped">
	<tr>
	<th scope="col" width="80">Sr. No</th>
	<th scope="col">Charge Name</th>
	<th scope="col">Amount</th>
	</tr>
	<c:forEach var="charges" items="${command.searchDto.getChargeDesc()}" varStatus="status">
	<tr>
	<td>${status.count}</td>
	<td><form:input path="" type="text" class="form-control" value="${charges.key}" readonly="true"/></td>
	<td><form:input path="" type="text" class="form-control" value="${charges.value}" readonly="true"/></td>
	</tr>
	</c:forEach>
	
	<tr>
	<td colspan="2"><span class="pull-right"><b>Total LOI Amount</b></span></td>
	<td> <form:input path="searchDto.total" type="text" class="form-control" readonly="true"/></td>
	</tr>
	</table>
	</div>

 <div class="text-center padding-bottom-20">
  <!--  <button type="submit" class="btn btn-success" onclick="return saveData(this);">Submit</button> -->
   <button onclick="printLoiContent('loiPrint')" class="btn btn-success"> <i class="icon-print-2"></i> <spring:message code="water.plumberLicense.print" text="Print"/></button>	
   <button type="button" class="btn btn-primary" onclick="window.location.href='LoiPrintingController.html'">Back</button>
 </div>
 </c:if>
 <c:if test="${command.loiMaster.loiRecordFound eq 'N' }">
  <span><b>No Record Found</b></span>
 </c:if>
 </form:form>
 </div>
 </div>
 </div>
 </div>
          