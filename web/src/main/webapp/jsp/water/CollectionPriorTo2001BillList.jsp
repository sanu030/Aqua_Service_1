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
 
 
  <c:if test="${(command.billMas ne null) and (not empty command.billMas)}">
       <form:form action="CollectionPriorTo2001.html" method="post" class="form-horizontal" name="CollectionPriorTo2001Bill" id="CollectionPriorTo2001Bill">
               <table class="table table-bordered table-striped" id="priorTo2001Bill">
		       <thead>
				<tr>
					 	<th><spring:message code="water.serialNo" text="Sr.No"/></th>
						<th><spring:message code="helpdesk.meter.detail.ccn.number" text="CCN Number"/></th>
						<th><spring:message code="water.meterReadingViewDetails.Name" text="Name"/></th>
					 	<th><spring:message code="water.OsBillNo" text="O/S Bill Number"/></th>
					 	<th><spring:message code="water.dataEntryDate" text="Data Entry Date"/></th>
					 	<th><spring:message code="helpdesk.billdetails.dishonorflag" text="Dishonored Flag"/></th>
					 	<th><spring:message code="water.refundAdjustment.table.amount" text="Amount"/></th>
					 	<th><spring:message code="water.select" text="Select"/></th>		
				</tr>
				</thead>
				<tbody>
				 <c:forEach items="${command.billMas}" var="data" 
								varStatus="status">  
					<tr class="billDetail">
					<td>${status.index+1}</td>
					<td> <form:input path="billMas[${status.index}].ccnNumber" name="" class="${command.billMas[status.index].dishonorFlag eq 'Y' ? 'text-bold' :''} form-control"   value="" readonly="true" data-rule-required="true"/></td>
					<td> <form:input path="billMas[${status.index}].csName" name="" class="${command.billMas[status.index].dishonorFlag eq 'Y' ? 'text-bold' :''} form-control"   value="" readonly="true" data-rule-required="true"/></td>
					<td> <form:input path="billMas[${status.index}].period" name="" class="${command.billMas[status.index].dishonorFlag eq 'Y' ? 'text-bold' :''} form-control"   value="" readonly="true" data-rule-required="true"/></td>
					<td> <form:input path="billMas[${status.index}].createdDate" name="" class="${command.billMas[status.index].dishonorFlag eq 'Y' ? 'text-bold' :''} form-control"   value="" readonly="true" data-rule-required="true"/></td>
					<td> <form:input path="billMas[${status.index}].dishonorFlag" name="" class="${command.billMas[status.index].dishonorFlag eq 'Y' ? 'text-bold' :''} form-control"  readonly="true" data-rule-required="true"/></td>
					<td> <form:input path="billMas[${status.index}].totalOutstandingAmount" id="totalOutstandingAmount${data.priorbillId}" name="" class="${command.billMas[status.index].dishonorFlag eq 'Y' ? 'text-bold' :''} form-control"   value="" readonly="true" data-rule-required="true"/></td>
					<td> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<form:checkbox id="billCheck${data.priorbillId}" name=""  onClick="payAmountFunction('${data.priorbillId}')" value="Y" class="billCheck pull-left" path="billMas[${status.index}].checkFlag"/></td>
					</tr>			
				</c:forEach>
				</tbody>
		        </table>
		         <table class="table table-bordered table-striped">
		         <tr>
					<th colspan="11" class="text-center padding-top-10"><spring:message code="water.bill.pay.total" text="Total"/></th>
					<td><form:input name="" class="form-control" type="text" value="" readonly="true" id="totalOutstanding" path="totalPaidAmount"/></td>
				</tr>
				<tr>
					<th colspan="11" class="text-center padding-top-10"><spring:message code="water.bill.pay.PayAmount" text="Payment Amount"/></th>
					<td><form:input name="" class="form-control hasNumber" maxlength="10" type="text" value=""  id="payAmount" path="payingAmount"/></td>
				</tr> 
		        </table>
		<div class="panel-group accordion-toggle" id="accordion_single_collapse"> 
		<jsp:include  page="/jsp/cfc/Challan/offlinePayForMultiMode.jsp"/>
		</div>
         <div class="text-center padding-top-10">
          <button type="button" class="btn btn-success" id="saveId" onclick="saveData(this)"><spring:message code="water.btn.submit" text="Submit"/></button>
          <button type="button" class="btn btn-danger" onclick="window.location.href='AdminHome.html'"><spring:message code="water.btn.back" text="Back"/></button>
        </div>
     </form:form>
     </c:if>
     <script >

if($('#priorTo2001Bill').length > 0){
	dataBillDataTable();
}

</script>	