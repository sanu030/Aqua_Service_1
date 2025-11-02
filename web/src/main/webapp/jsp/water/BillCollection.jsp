<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
 <%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
 <script type="text/javascript" src="js/mainet/validation.js"></script>
 <link href="assets/libs/jquery-datatables/css/dataTables.bootstrap.css"
	rel="stylesheet" type="text/css" />
<script src="assets/libs/jquery-datatables/js/jquery.dataTables.min.js"></script>
<script src="assets/libs/jquery-datatables/js/dataTables.bootstrap.js"></script>
<script>
 function searchBillPayment(obj){
	 
		var formName	=	findClosestElementId(obj,'form');
		
		var theForm	=	'#'+formName;
		
		var url		=	'BillPayment.html?serachBillPaymentType';
			
		$(theForm).attr('action',url);
		
		$(theForm).submit();
	/*    
	  var theForm	=	'#BillPaymentId';
		var requestData = {};
	    requestData = __serializeForm(theForm);
		 var returnData =__doAjaxRequest('BillPayment.html?serachBillPaymentType','POST',requestData, false);
		 window.location.href = returnData;
		   */
 }
</script>


<div id="validationDiv">
  <apptags:breadcrumb></apptags:breadcrumb>
<div class="content"> 
  <div class="widget">
    <div class="widget-header">
      <h2><spring:message code="rnl.master.bill.coll" text="Bill Collection"/></h2>
      <div class="additional-btn"> <a href="#" data-toggle="tooltip" data-original-title="Help"><i class="fa fa-question-circle fa-lg"></i></a> </div>
    </div>
    <div class="widget-content padding">
    <div class="error-div alert alert-danger alert-dismissible" id="errorDivId" style="display: none;">
				<button type="button" class="close" onclick="closeOutErrBox()" aria-label="Close"><span aria-hidden="true">&times;</span></button>
	             	</div>
      <form:form action="BillPayment.html" method="post" class="form-horizontal" name="BillPaymentId" id="BillPaymentId">
       		<jsp:include page="/jsp/tiles/validationerror.jsp" />
		<div class="form-group" >
		<label class="col-sm-2 control-label required-control"><spring:message code="water.billCollectionType" text="Collection Type"/></label>
		<div class="col-sm-4">
		 <c:set var="baseLookupCode" value="CTP" /> 
			<form:select path="collectionType" 
				class="form-control"   id="mtrStatus" >
				<form:option value="0">Select</form:option>
				<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
					<form:option value="${lookUp.lookUpId}" >${lookUp.lookUpDesc}</form:option>
				</c:forEach>
			</form:select>
			</div>
		<div class="col-sm-6">
          <button type="button" class="btn btn-info" onclick="return searchBillPayment(this);"> <spring:message code="water.btn.submit" text="Submit"/></button>
           <button type="button" class="btn btn-danger" onclick="window.location.href='AdminHome.html'"><spring:message code="water.btn.back" text="Back"/></button>
        </div>
		</div>
		</form:form>
		 </div>
  </div>
</div>
</div>