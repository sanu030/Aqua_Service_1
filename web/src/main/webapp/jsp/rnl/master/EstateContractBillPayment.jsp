<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
 <%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
 <script type="text/javascript" src="js/mainet/validation.js"></script>
 <script>
 $(document).ready(function(e){
 $("#payAmount").keyup(function(){
	 $("#amountToPay").val($("#payAmount").val());
	 });
 
 $("#amountToPay").val($("#payAmount").val());
 
 $("#btnsearch").click(function(){
	 
		 var ajaxResponse = __doAjaxRequestValidation($(this),'EstateContractBillPayment.html?serachBillPayment', 'POST', {"contNo":$("#contractNo").val()}, false,'html');
		 //var returnData = saveOrUpdateForm(element,"", bookinEstateUrl,'getCheckListAndCharges');
		 if(ajaxResponse != false){
    		// alert(ajaxResponse);
    		 $('.content-page').html(ajaxResponse);
    	 }
		
		 
	 });
 
 }); 
 
 


 function resetbillPayment(element){
		$("#contractBillPayment").submit();
	}
 
 function saveData(element)
 {
	 if ($("input:radio[name='offlineDTO.onlineOfflineCheck']").filter(":checked").val() == 'N'|| $("input:radio[name='offlineDTO.onlineOfflineCheck']").filter(":checked").val() == 'P')
		{
		 return saveOrUpdateForm(element,"Bill Payment done successfully!", 'EstateContractBillPayment.html?PrintReport', 'saveform');
		}
	else
	{
	 return saveOrUpdateForm(element,"Bill Payment done successfully!", 'EstateContractBillPayment.html', 'saveform');
	}
 }
 
 
 

 
 </script>

<apptags:breadcrumb></apptags:breadcrumb>

<!-- Start Content here --> 

<div class="content"> 
  <div class="widget">
    <div class="widget-header">
      <h2><spring:message code="rnl.master.bill.coll" text="Bill Collection"></spring:message></h2>
      <div class="additional-btn"> <a href="#" data-toggle="tooltip" data-original-title="Help"><i class="fa fa-question-circle fa-lg"></i></a> </div>
    </div>
    <div class="widget-content padding">
      <form:form action="EstateContractBillPayment.html" method="post" class="form-horizontal" name="contractBillPayment" id="contractBillPayment">
       	<jsp:include page="/jsp/tiles/validationerror.jsp" />
			<div class="form-group" >
			    <label class="col-sm-2 control-label required-control"><spring:message code="Contract Number" text="Contract Number"></spring:message></label>
			<div class="col-sm-4">
			     <form:input path="contractNo" cssClass="form-control"  id="contractNo" data-rule-required="true"/>
			</div>
			<div class="col-sm-6">
	             <button type="button" class="btn btn-info" id="btnsearch"><i class="fa fa-search"></i><spring:message code="rnl.master.search" text="Search"></spring:message></button>
	             <button type="button" class="btn btn-warning" onclick="resetbillPayment(this)"><spring:message code="rnl.master.reset" text="Reset"></spring:message></button>
	        </div>
			</div>
      </form:form>
    </div>
  </div>
</div>
