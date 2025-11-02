<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
 <%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
 <script type="text/javascript" src="js/mainet/validation.js"></script>
 <script>
 function billPaymentPriorTo2001(obj)
 {
		var formName	=	findClosestElementId(obj,'form');
		var theForm	=	'#'+formName;
		var url		=	'CollectionPriorTo2001.html?afterBillPaymentView';
		$(theForm).attr('action',url);
		$(theForm).submit(); 
	  }
 
 function printReceipt(element) {
		
		window.open("CollectionPriorTo2001.html?callReceiptForPrint&id=" + element,
				"_blank");
	}
 /* function printReceipt(id)
 {
 	
 	var requestData = {"id":id
 	};
 	var returnData =__doAjaxRequest('CollectionPriorTo2001.html?callReceiptForPrint','POST',requestData, false,'html');
 	var printWindow = window.open('', '_blank');
 	printWindow.document.write(returnData); 
 } */

</script>
 
 
 <div id="validationDiv">
  <apptags:breadcrumb></apptags:breadcrumb>
 
<div class="content"> 
  <div class="widget">
    <div class="widget-header">
      <h2><spring:message code="water.billPaymentDetailPrior" text="Prior To 2001 Bill Payment Details"/></h2>
      <!-- <div class="additional-btn"> <a href="#" data-toggle="tooltip" data-original-title="Help"><i class="fa fa-question-circle fa-lg"></i></a> </div> -->
    </div>
    <div class="widget-content padding">
    <div class="error-div alert alert-danger alert-dismissible" id="errorDivId" style="display: none;">
				<button type="button" class="close" onclick="closeOutErrBox()" aria-label="Close"><span aria-hidden="true">&times;</span></button>
	             	</div>
      <form:form action="CollectionPriorTo2001.html" method="post" class="form-horizontal" name="CollectionPriorTo2001" id="CollectionPriorTo2001">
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
       	<%-- <label class="col-sm-2 control-label required-control">ReceiptNo.</label>
		<div class="col-sm-4">
		<form:input path="recptNo" cssClass="form-control" disabled="true" id="recptNo" />
		</div> --%>
		<label class="col-sm-2 control-label required-control"><spring:message code="helpdesk.receipt.amount" text="Receipt Amount"/></label>
		<div class="col-sm-4">
		<form:input path="payingAmount" cssClass="form-control" disabled="true" id="payAmount" />
		</div>
		
		<label class="col-sm-2 control-label required-control"><spring:message code="water.billRecipientName" text="Recipient name"/></label>
		<div class="col-sm-4">
		<form:input path="csCcnName" cssClass="form-control" disabled="true" id="csName" />
		</div>
       </div>
       
        <div class="form-group" >
       	
		<%-- 
		<label class="col-sm-2 control-label required-control">Balance Amount.</label>
		<div class="col-sm-4">
		<form:input path="balAmount" cssClass="form-control" disabled="true" id="balAmount" />
		</div> --%>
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
					<td class="text-center"> ${data.value}</td>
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
    <div class="form-group" >
		<div class="text-center">
         <button type="button" class="btn btn-blue-2" onclick="window.location.href='CollectionPriorTo2001.html'"><spring:message code="water.billPayAnotherTran" text="Make Another Transaction"/></button>
          <button type="button" class="btn btn-danger" onclick="window.location.href='AdminHome.html'"><spring:message code="water.btn.cancel" text="Cancel"/></button>
        </div>
       </div>
	</form:form>
	 </div>
  </div>
</div>
</div>