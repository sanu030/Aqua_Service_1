<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
 <%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
 <%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
 <script type="text/javascript" src="js/mainet/validation.js"></script>
 <script>
 function waterBillPaymentData(obj)
 {
		var formName	=	findClosestElementId(obj,'form');
		var theForm	=	'#'+formName;
		var url		=	'WaterBillPayment.html?waterBillPayment';
		$(theForm).attr('action',url);
		$(theForm).submit(); 
	  }
 
 
 
 function printReceipt(element) {
		
		window.open("WaterBillPayment.html?callReceiptForPrint&id=" + element,
				"_blank");
	}
 
 /*   function printReceipt(id)
 {
 	
 	var requestData = {"id":id
 	};
 	var returnData =__doAjaxRequest('WaterBillPayment.html?callReceiptForPrint','POST',requestData, false,'html');
 	 window.open(./returnData,'_blank',false);

 } */
  
 
  /*  function preintReceipt(obj)
 {
		var formName	=	findClosestElementId(obj,'form');
		var theForm	=	'#'+formName;
		var url		=	'WaterBillPayment.html?callReceiptForPrint';
		$(theForm).attr('action',url);
		$(theForm).submit(); 
	  } */ 
	   
</script>
 
 
 <div id="validationDiv">
  <apptags:breadcrumb></apptags:breadcrumb>
 
<div class="content"> 
  <div class="widget">
    <div class="widget-header">
      <h2><spring:message code="water.billPaymentHeading" text="Bill Payment Details"/></h2>
      <!-- <div class="additional-btn"> <a href="#" data-toggle="tooltip" data-original-title="Help"><i class="fa fa-question-circle fa-lg"></i></a> </div> -->
    </div>
    <div class="widget-content padding">
    <div class="error-div alert alert-danger alert-dismissible" id="errorDivId" style="display: none;">
				<button type="button" class="close" onclick="closeOutErrBox()" aria-label="Close"><span aria-hidden="true">&times;</span></button>
	             	</div>
      <form:form action="PosResponseAfterPayment.html" method="post" class="form-horizontal" name="PosResponseAfterPayment" id="PosResponseAfterPayment">
       		<jsp:include page="/jsp/tiles/validationerror.jsp" />
                    <c:choose>
					<c:when test="${command.tranFailure eq 'fail'}">
					  <div class="text-center margin-bottom-10 margin-top-10 text-red">
                             <spring:message code="water.billTransactionFailMessage" text="Transaction Is Failed!"/>
                      </div>
			         
					</c:when>
			 <c:otherwise>
					     
       <div class="text-center margin-bottom-10 margin-top-10 text-green">
               <spring:message code="water.billTransactionSuccessMsg" text="Transaction Successfully Completed!"/>
       </div>
       
       <div class="form-group" >
       	<label class="col-sm-2 control-label required-control"><spring:message code="helpdesk.receipt.amount" text="Receipt Amount"/></label>
		<div class="col-sm-4">
	
		<fmt:formatNumber type="number" value="${command.payAmount}" groupingUsed="false" maxFractionDigits="0" minFractionDigits="0" var="recptAmount"/>
		<form:input path=""  value="${recptAmount}"  cssClass="form-control" disabled="true" id="payAmount" />
		</div>
			 
		<label class="col-sm-2 control-label required-control"><spring:message code="water.billRecipientName" text="Recipient name"/></label>
		<div class="col-sm-4">
		<form:input path="csName" cssClass="form-control" disabled="true" id="csName" />
		</div>
       </div>
       <div class="col-sm-8 col-sm-offset-2 margin-top-10">
        <div class="table-responsive" id="receiptDetailId">
	 
		 <table class="table table-bordered table-striped" id="billRecipt">
		 <thead>
				<tr>
				 <th><spring:message code="water.nodues.srno" text="Sr.No."/></th>
				 <th><spring:message code="water.ReceiptNo" text="Receipt No."/></th> 
				 <th><spring:message code="helpdesk.meter.detail.action" text="Action"/></th> 	
				</tr>
				</thead>
				<tbody>
				 <c:forEach items="${command.recptIdAndNum}" var="data" 
								varStatus="status">  
					<tr class="recptDetail">
					 <td class="text-center">${status.index+1}</td>
					<td > <form:input path="" name="" class="form-control text-center"   value="${data.value}" readonly="true" data-rule-required="true"/></td>
				  <td class="text-center"><button type="button"  class="btn btn-primary" onclick="return printReceipt('${data.key}')"> <i class="fa fa-print"></button></td>
					</tr>			
				</c:forEach>
				</tbody>
				   
		 </table>
		 
		 </div>
        </div>
      <div class="clear"></div>
		 
	 </c:otherwise>
   </c:choose>
   <div class="text-center margin-top-10">
          
          <button type="button" class="btn btn-blue-2" onclick="return waterBillPaymentData(this);"><spring:message code="water.billPayAnotherTran" text="Make Another Transaction"/></button>
          <button type="button" class="btn btn-danger" onclick="window.location.href='AdminHome.html'"><spring:message code="water.btn.cancel" text="Cancel"/></button>
        </div>
	</form:form>
	 </div>
  </div>
</div>
</div>