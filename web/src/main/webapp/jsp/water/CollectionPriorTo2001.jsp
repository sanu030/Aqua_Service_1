<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
 <%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
 <script type="text/javascript" src="js/mainet/validation.js"></script>
 <script type="text/javascript" src="js/water/collectionPriorTo2001.js"></script>
  <link href="assets/libs/jquery-datatables/css/dataTables.bootstrap.css"
	rel="stylesheet" type="text/css" />
<script src="assets/libs/jquery-datatables/js/jquery.dataTables.min.js"></script>
<script src="assets/libs/jquery-datatables/js/dataTables.bootstrap.js"></script>
 <script>
  
 function resetbillPayment(element){
		$("#CollectionPriorTo2001").submit();
	}
 </script>
  <div id="validationDiv">
 <apptags:breadcrumb></apptags:breadcrumb>
<!-- Start Content here --> 
<div class="content"> 
  <div class="widget">
    <div class="widget-header">
      <h2><spring:message code="water.billCollectionPrior" text="Bill Collection Prior To 2001"/></h2>
      <div class="additional-btn"> <a href="#" data-toggle="tooltip" data-original-title="Help"><i class="fa fa-question-circle fa-lg"></i></a> </div>
    </div>
    <jsp:include page="/jsp/tiles/validationerror.jsp" />
       		<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv"></div>
    <div class="widget-content padding">
      <form:form action="CollectionPriorTo2001.html" method="post" class="form-horizontal" name="CollectionPriorTo2001" id="CollectionPriorTo2001">
       		
       		 
       		<form:hidden path="" value="${command.hideFlag}" cssClass="form-control"  maxlength="10" id="hideFlag" />
		<div class="form-group" >
		<label class="col-sm-2 control-label required-control"><spring:message code="water.nodues.connectionNo"/></label>
		<div class="col-sm-4">
		<form:input path="ccnNumber" cssClass="form-control" maxlength="10" id="oldCcnNumber" />
		</div>
		<div class="col-sm-6">
          <button type="button" class="btn btn-info" onclick="return serachWaterBillPaymentData(this);"><i class="fa fa-search"></i><spring:message code="water.billColPriorGet" text="Get Bill"/></button>
          <button type="button" class="btn btn-warning" onclick="resetbillPayment(this)"><spring:message code="water.btn.reset" text="Reset"/></button>
        </div>
		</div>
      </form:form>
    </div>
     <div class="table-responsive" id="billDetailId">
		 	<jsp:include page="/jsp/water/CollectionPriorTo2001BillList.jsp"/>
	 </div> 
  </div>
</div>
</div>