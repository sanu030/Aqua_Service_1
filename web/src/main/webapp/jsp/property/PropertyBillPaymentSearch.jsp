<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
 <%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
 <script type="text/javascript" src="js/mainet/validation.js"></script>
 <script type="text/javascript" src="js/property/PropertyBillPaymentSearch.js" ></script>   
 <div  id="dataDiv">
<apptags:breadcrumb></apptags:breadcrumb>
<!-- Start Content here --> 
<div class="content"> 
  <div class="widget">
    <div class="widget-header">
      <h2><spring:message code="propertyBill.BillCollection"/></h2>
      <div class="additional-btn"> <a href="#" data-toggle="tooltip" data-original-title="Help"><i class="fa fa-question-circle fa-lg"></i></a> </div>
    </div>
    <div class="widget-content padding">
      <form:form action="PropertyBillPayment.html" class="form-horizontal" name="PropertyBillPaymentSearch" id="PropertyBillPaymentSearch">
       		<jsp:include page="/jsp/tiles/validationerror.jsp" />
       		<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv"></div>
       		
			<div class="form-group" >		
				<apptags:input labelCode="propertydetails.PropertyNo." path="propBillPaymentDto.assNo" ></apptags:input>
				<apptags:input labelCode="propertydetails.oldpropertyno" path="propBillPaymentDto.assOldpropno"></apptags:input>		
			</div>
			
			<c:if test="${command.receiptType eq 'M'}">
			<div class="form-group padding-top-10" >	
			<apptags:date labelCode="Manual Receipt Date" datePath="manualReeiptDate" fieldclass="lessthancurrdate"></apptags:date>
			</div>
			</c:if>
			
		
			<div class="form-group">
			<div class="text-center padding-bottom-10">
	           <button type="button" class="btn btn-blue-2" id="serchBtn"
										onclick="SearchButton(this)">
										<i class="fa fa-search"></i><spring:message code="property.changeInAss.Search"/>
				</button> 	
	          
	        </div>
	        </div>
      </form:form>
    </div>
  </div>
</div>
</div>