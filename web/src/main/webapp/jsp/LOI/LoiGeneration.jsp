<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script src="js/cfc/scrutiny.js"></script>
<script>
function saveAndGenerateLoi(obj)
{
	/*  return saveOrUpdateForm(obj, "Loi number generated successfully !", "AdminHome.html", "generateLOI") ; */
 
	var	formName =	findClosestElementId(obj, 'form');
	var theForm	=	'#'+formName;
	var requestData = {};
	requestData = __serializeForm(theForm);
	var returnData =__doAjaxRequest('LoiGeneration.html?generateLOI','POST',requestData, false); 
    loadScrutinyLabel('ScrutinyLabelView.html?setViewDataFromModule',$('#appId').val(),$('#labelId').val(),$('#serviceId').val());
}
</script>
    <ol class="breadcrumb">
      <li><a href="AdminHome.html"><i class="fa fa-home"></i></a></li>
      <li>Home</li>
      <li>LOI</li>
      <li class="active">LOI Generation And Payment</li>
    </ol>
    <!-- ============================================================== --> 
    <!-- Start Content here --> 
    <!-- ============================================================== -->
    <div class="content">
      <div class="widget">
        <div class="widget-header">
          <h2>LOI <strong> Generation</strong></h2>
        </div>
        <div class="widget-content padding"> 
         <div class="mand-label clearfix"><span>Field with <i class="text-red-1">*</i> is mandatory</span></div>
          <form:form action="LoiGeneration.html" method="POST" class="form-horizontal" id="loiGenerationForm" name="loiGenerationForm">
		   <jsp:include page="/jsp/tiles/validationerror.jsp"/>
		  		<h4>Application Details</h4>

		  
            <div class="form-group">
              <label class="col-sm-2 control-label">Service Name</label>
              <div class="col-sm-4">
                <form:input path="serviceName" type="text" class="form-control" readonly="true"/>
              </div>
              <label class="col-sm-2 control-label">Application Number</label>
              <div class="col-sm-4">
                <form:input path="entity.loiApplicationId" type="text" class="form-control" readonly="true"/>
              </div>
            </div>
            <div class="form-group">
              <label class="col-sm-2 control-label">Applicant Name</label>
              <div class="col-sm-4">
                <form:input path="applicantName" type="text" class="form-control" readonly="true"/>
              </div>
              <label class="col-sm-2 control-label">Application Date</label>${applicationDate}
              <div class="col-sm-4">
               <form:input path="applicationDate" type="text" class="form-control"  readonly="true"/>
              </div>
            </div>
			
			<h4>Letter of Indent (LOI) Details</h4>

            <div class="form-group">
            <label class="col-sm-2 control-label">LOI Number</label>
              <div class="col-sm-4"><form:input path="entity.loiNo" type="text" class="form-control" readonly="true"/></div> 
              <label class="col-sm-2 control-label">LOI Date</label>
              <div class="col-sm-4"><form:input path="entity.loiDate" type="text"  class="form-control" readonly="true"/></div>
            </div>

			<div class="form-group">
			<label class="col-sm-2 control-label">LOI Remark</label>
              <div class="col-sm-4"> <form:input path="entity.loiRemark" type="text" class="form-control"/></div>
            </div>
			
			
			<h4>Pending Dues</h4>

            <div class="form-group">
              <label class="col-sm-2 control-label">Water Dues</label>
              <div class="col-sm-4"> <form:input path="" type="text" class="form-control" readonly="true"/></div>
              <label class="col-sm-2 control-label">Property Dues</label>
              <div class="col-sm-4"> <form:input path="" type="text" class="form-control" readonly="true"/></div>
            </div>

			<div class="form-group">
			<label class="col-sm-2 control-label">Total Due Amount</label>
              <div class="col-sm-4"> <form:input path="" type="text" class="form-control" readonly="true"/></div>
            </div>
			
			<h4>LOI Fees and Charges in Details</h4>

			<div class="table-responsive">
            <table class="table table-bordered table-striped">
<tr>
<th scope="col" width="80">Sr. No</th>
<th scope="col">Charge Name</th>
<th scope="col">Amount</th>
</tr>
<c:forEach var="chargesDesc" items="${command.chargeDesc}" varStatus="status">
<tr>
<td>${status.count}</td>
<td><form:input path="" type="text" class="form-control" value="${chargesDesc.key}" readonly="true"/></td>
<td><form:input path="" type="text" class="form-control" value="${chargesDesc.value}" readonly="true"/></td>
</tr>
</c:forEach>
<tr>
<td colspan="2"><span class="pull-right"><b>Total LOI Amount</b></span></td>
<td> <form:input path="" type="text" value="${command.total}" class="form-control" readonly="true"/></td>
</tr>
</table>
</div>
<%-- <h4>Authorize</h4>
	<div class="form-group">
		<label class="control-label col-sm-2 required-control"><spring:message code="" text="Authorize"/></label>
			<div class="radio margin-left-20 col-sm-8">
				<label class="col-sm-1">
				<form:radiobutton path="entity.authorize" value="Y"/>
				<spring:message code="" text="Yes"/>
				</label>
				<label class="col-sm-1 margin-left-20">
				<form:radiobutton path="entity.authorize" value="N" />
				<spring:message code="" text="No"/>			
				</label>
			</div>
</div> --%>
<form:hidden path="appId" id="appId"/>
<form:hidden path="labelId" id="labelId"/>
<form:hidden path="serviceId" id="serviceId"/>

<c:if test="${command.chargesDefined eq 'N'}">
  <span><b>Charges not defined ,LOI can not be generated .Please define LOI charges.</b></span>
 </c:if>

 <div class="text-center padding-bottom-20">
  <c:if test="${command.chargesDefined eq 'Y'}">
 <c:if test="${command.entity.loiRecordFound eq 'N'}">
   <button type="button" class="btn btn-success" onclick="return saveAndGenerateLoi(this);">Submit</button>
  </c:if>
  </c:if>
  	 <input type="button" onclick="loadScrutinyLabel('ScrutinyLabelView.html?setViewDataFromModule','${command.appId}','${command.labelId}','${command.serviceId}')"
						class="btn" value="Back">
 </div>
 </form:form>
 </div>
 </div>
 </div>
          