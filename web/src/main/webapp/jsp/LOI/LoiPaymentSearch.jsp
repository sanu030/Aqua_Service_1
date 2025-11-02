<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/cfc/challan/offlinePayForMultiMode.js"></script>
 <script type="text/javascript" src="js/loi/loiPaymentSearch.js"></script> 

    <ol class="breadcrumb">
      <li><a href="AdminHome.html"><i class="fa fa-home"></i></a></li>
      <li>Home</li>
      <li>LOI</li>
      <li class="active">LOI Payment</li>
    </ol>
    <!-- ============================================================== --> 
    <!-- Start Content here --> 
    <!-- ============================================================== -->
    <div class="content">
      <div class="widget">
        <div class="widget-header">
          <h2>LOI <strong> Payment</strong></h2>
        </div>
        <div class="widget-content padding"> 
         <div class="mand-label clearfix"><span>Field with <i class="text-red-1">*</i> is mandatory</span></div>
           <div class="error-div alert alert-danger alert-dismissible" id="errorDivId" style="display: none;">
				<button type="button" class="close" onclick="closeOutErrBox()" aria-label="Close"><span aria-hidden="true">&times;</span></button>
	             	</div>
          <form:form action="LoiPayment.html" method="POST" class="form-horizontal" id="loipaymentSearch">
		  <jsp:include page="/jsp/tiles/validationerror.jsp"/>
		  <c:if test="${command.pageUrl eq 'L' }">
            <div class="form-group">
            <%--   <label class="col-sm-2 control-label">Service Name</label>
              <div class="col-sm-4">
              <form:select path="dto.serviceId" cssClass="form-control">
	              	<form:option value="0" >--select service--</form:option>
					<c:forEach var="service" items="${command.serviceList}">
					<form:option value="${service.key}" >${service.value}</form:option>
					</c:forEach>
			 </form:select>
              </div> --%>
              <label class="col-sm-2 control-label">Application Number</label>
              <div class="col-sm-4">
                <form:input path="searchDto.applicationId" type="text" class="form-control hasNumber" id="applicationId" maxlength="16"/>
              </div><span class="text-info col-sm-1 padding-top-5 text-small">OR</span>
            </div>
			
            <div class="form-group">
           <label class="col-sm-2 control-label">LOI Number</label>
              <div class="col-sm-4"> <form:input path="searchDto.loiNo" type="text" class="form-control" id="loiNo" maxlength="16"/></div>
              <label class="col-sm-2 control-label">LOI Date</label>
              <div class="col-sm-4">
      		<apptags:dateField fieldclass="lessthancurrdate" datePath="searchDto.loiDate" cssClass="form-control"/>
             </div>
            </div>

		<%-- 	<div class="form-group">
			 <label class="col-sm-2 control-label">Applicant Name</label>
              <div class="col-sm-4">
                <form:input path="dto.applicantName" type="text" class="form-control"/>
              </div>
            </div>
 --%>
 <div class="text-center padding-bottom-10">
   <button type="button" class="btn btn-info" onclick="return getLoiSearchData(this);"><strong class="fa fa-search"></strong> Search</button>
   <button type="button" class="btn btn-warning" onclick="clearData(this)">Reset</button>
 </div>
 </c:if>
 <c:if test="${command.loiMaster.loiRecordFound eq 'Y' }">
 
 
 		
			<div class="panel-group accordion-toggle" id="accordion_single_collapse">
			
			<div class="panel panel-default">
		  	<div class="panel-heading"><h4 class="panel-title"><a data-toggle="collapse" class="collapsed" data-parent="#accordion_single_collapse" href="#Additional_Owners">Application Details</a></h4></div>
		 	<div id="Additional_Owners" class="panel-collapse collapse">
			<div class="panel-body">
			
		  
		  
		  
		  
		  
		  
		    <c:choose>
			<c:when test="${empty command.refNum}">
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
			  </c:when>
		    <c:otherwise>
				   <div class="form-group">
              <label class="col-sm-2 control-label">Service Name</label>
              <div class="col-sm-4">
                <form:input path="searchDto.serviceName" type="text" class="form-control" readonly="true"/>
              </div>
              <label class="col-sm-2 control-label">Application Number</label>
              <div class="col-sm-4">
                <form:input path="" type="text" value="${command.refNum}" class="form-control" readonly="true"/>
              </div>
            </div>
		       </c:otherwise>
		    </c:choose>
		     
            </div>
            </div>
            </div>
            
            
            	<div class="panel panel-default">
		  	<div class="panel-heading"><h4 class="panel-title"><a data-toggle="collapse" class="" data-parent="#accordion_single_collapse" href="#collection">Letter of Indent (LOI) Details</a></h4></div>
		 	<div id="collection" class="panel-collapse collapse in">
			<div class="panel-body">
            

            <div class="form-group">
              <label class="col-sm-2 control-label">LOI Number</label>
              <div class="col-sm-4"> <form:input path="loiMaster.loiNo" type="text" class="form-control" readonly="true"/></div> 
              <label class="col-sm-2 control-label">LOI Date</label>
              <div class="col-sm-4"><fmt:formatDate pattern="dd/MM/yyyy" value="${command.loiMaster.loiDate}" var="date" />
              <form:input path="" type="text" class="form-control" readonly="true" value="${date}"/>
              </div>
            </div>
            </div>
            </div>
            </div>
               
               
             	<div class="panel panel-default">
		  	<div class="panel-heading"><h4 class="panel-title"><a data-toggle="collapse" class="" data-parent="#accordion_single_collapse" href="#applicantDet">Applicant Details</a></h4></div>
		 	<div id="applicantDet" class="panel-collapse collapse in">
			<div class="panel-body">  
               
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
              
              <c:if test="${not empty command.searchDto.licNum}">
              <label class="col-sm-2 control-label">License Number</label>
              <div class="col-sm-4">
                <form:input path="searchDto.licNum" type="text" class="form-control" readonly="true"/>
              </div>
              </c:if>
            
            </div>
            
            </div>
            </div>
            </div>
            
            
            <div class="panel panel-default">
		  	<div class="panel-heading"><h4 class="panel-title"><a data-toggle="collapse" class="" data-parent="#accordion_single_collapse" href="#loifeeDet">LOI Fees and Charges in Details</a></h4></div>
		 	<div id="loifeeDet" class="panel-collapse collapse in">
			<div class="panel-body">  
            
			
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
	<td> <form:input path="searchDto.total" id="totalAmount" type="text" class="form-control" readonly="true"/></td>
	</tr>
	</table>
	</div>
	</div>
	</div>
	</div>
	
 <div class="panel panel-default">
	<jsp:include  page="/jsp/cfc/Challan/offlinePayForMultiMode.jsp">
	<jsp:param name="SBill" value="P" />
	</jsp:include>
 </div>

 <div class="text-center padding-bottom-20">
   <button type="button" class="btn btn-success" onclick="return saveData(this);">Submit</button>
    <c:if test="${command.pageUrl eq 'L' }">
   <button type="button" class="btn btn-primary" onclick="window.location.href='LoiPayment.html'">Back</button>
   </c:if>
    <c:if test="${command.pageUrl eq 'C' }">
     <button type="button" class="btn btn-primary" onclick="window.location.href='AdminHome.html'">Back</button>
    </c:if>
 </div>
 </div>
 </c:if>
 <c:if test="${command.loiMaster.loiRecordFound eq 'N' }">
  <span><b>No Record Found For Selected Search Criteria</b></span>
 </c:if>
 
 </form:form>
 </div>
 </div>
 </div>
          