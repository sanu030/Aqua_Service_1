<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
 <%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
 <script type="text/javascript" src="js/mainet/validation.js"></script>
 <script type="text/javascript" src="js/property/propertyBillPayment.js" ></script>   
 <script type="text/javascript" src="js/mainet/file-upload.js"></script>
 
<apptags:breadcrumb></apptags:breadcrumb>
<!-- Start Content here --> 
<div class="content"> 
  <div class="widget">
    <div class="widget-header">
      <h2><spring:message code="propertyBill.BillCollection"/></h2>
      <div class="additional-btn"> 
      	<apptags:helpDoc url="PropertyBillPayment.html"></apptags:helpDoc>	     
      </div>
    </div>
    <div class="widget-content padding">
      <form:form action="PropertyBillPayment.html" class="form-horizontal" name="PropertyBillPayment" id="PropertyBillPayment">
       		<jsp:include page="/jsp/tiles/validationerror.jsp" />
       		<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv"></div>
       		
			<div class="form-group" >		
				<apptags:input labelCode="propertydetails.PropertyNo." path="propBillPaymentDto.assNo" cssClass="mandColorClass" isReadonly="true"></apptags:input>
				<apptags:input labelCode="propertydetails.oldpropertyno" path="propBillPaymentDto.assOldpropno" cssClass="mandColorClass" isReadonly="true"></apptags:input>		
			</div>
		
            <div class="panel-group accordion-toggle" id="#accordion_single_collapse">  
<%--        <c:if test="${(command.billMas.csIdn ne null) or (not empty command.message && command.message ne null)}"> --%>
        	<div class="panel panel-default" id="paymentInfo">
	                <div class="panel-heading">
	                  <h4 class="panel-title"><a data-toggle="collapse" class="" data-parent="#accordion_single_collapse" href="#ConnectionDetails">Property Details</a></h4>
	  				</div>
  				
		  			<div id="ConnectionDetails" class="panel-collapse collapse in">
				         <div class="panel-body">
				         
				         <div class="form-group">		         
				         	<apptags:input labelCode="ownerdetail.Ownername" path="billPayDto.primaryOwnerName" isDisabled="true" ></apptags:input>
				         	<apptags:input labelCode="propertydetails.PropertyNo." path="billPayDto.propNo" isDisabled="true" ></apptags:input>
				         	
				         </div>
				         </div>
		         	</div>
         
		          	<div class="accordion-toggle">
						<h4 class="margin-top-0 margin-bottom-10 panel-title">
							<a data-toggle="collapse" href="#propertyAddress"><spring:message
									code="property.Propertyaddress" /></a>
						</h4>
						<div class="panel-collapse collapse in" id="propertyAddress">
							<div class="form-group">
								
								<apptags:textArea isMandatory="true" labelCode="property.propertyaddress" path="billPayDto.address" isDisabled="true"></apptags:textArea>
								<apptags:input labelCode="property.location" path="billPayDto.location" isDisabled="true"></apptags:input>
								<%-- <apptags:select cssClass="chosen-select-no-results" labelCode="property.location" items="" path="" isMandatory="true" isLookUpItem="true" selectOptionLabelCode="select Location">
								</apptags:select> --%>		
							</div>
							
							<div class="form-group">					
								<apptags:input cssClass="form-control hasPincode" labelCode="property.pincode" path="billPayDto.pinCode"  isDisabled="true"></apptags:input>							
							</div>
					     </div> 
		            </div>
          
         

        	<div class="panel panel-default">
                <div class="panel-heading">
                  <h4 class="panel-title"><a data-toggle="collapse" class="" data-parent="#accordion_single_collapse" href="#PayableAmountDetails">Receipt Amount Details</a></h4>
  				</div>
  				
  				<div id="PayableAmountDetails" class="panel-collapse collapse in">
         			<div class="panel-body">

									<c:if test="${command.billPayDto.billDisList  ne null && not empty command.billPayDto.billDisList}">
									 <div class="table-responsive">
							            <table class="table table-bordered table-condensed">
							            
							              <tr>
							                <th><spring:message code="propertyBill.TaxDescription"/></th>
							                <th><spring:message code="propertyBill.BalanceArrears"/></th>
							                <th><spring:message code="propertyBill.CurrentTax"/></th>
							                <th><p class="text-right"><spring:message code="propertyBill.TotalBalance"/></p></th>
							              </tr>
						               <c:forEach items="${command.billPayDto.billDisList}" var="billDet" varStatus="detStatus">  
						            <tr>
						              <td><p class="text-right">${billDet.taxDesc}</p></td> 
						                <td><p class="text-right">${billDet.arrearsTaxAmt}</p></td> 
						                <td><p class="text-right">${billDet.currentYearTaxAmt}</p></td> 
						               <td><p class="text-right">${billDet.totalTaxAmt}</p></td> 
							             </tr> 
							               </c:forEach> 
							            </table>
							          </div>
								
								</c:if> 
							        <div class="form-group padding-top-10" >
									<label class="col-sm-2 control-label"><spring:message code="propertyBill.TotalReceivable"/></label>
									<div class="col-sm-4">
									<div class="input-group">
							          <form:input path="billPayDto.totalPayableAmt" cssClass="form-control" id="totalPayable" readonly="true"/>
							          <label class="input-group-addon"><i class="fa fa-inr"></i></label>
							        </div>
									</div>
									<label class="col-sm-2 control-label"><spring:message code="propertyBill.EnterReceiptAmount"/></label>
									<div class="col-sm-4">
									<div class="input-group">
								           <form:input path="billPayDto.totalPaidAmt" cssClass="form-control mandColorClass" maxlength="10" id="payAmount" />
								           <label class="input-group-addon"><i class="fa fa-inr"></i></label>
								         </div>
									</div>
									</div>
		<c:if test="${command.billPayDto.billDisList eq null || empty command.billPayDto.billDisList}">
		 <div class="form-group" >
		<label class="col-sm-10 text-red">Since No Dues are pending, Your Payment will be considered as Advance Payment</label>
		</div>
		</c:if> 
									
				<c:if test="${command.receiptType eq 'M'}">
<div class="form-group padding-top-10" >	
			<apptags:input labelCode="Manual Receipt No" path="manualReceiptNo"></apptags:input>
			<apptags:input labelCode="Manual Receipt Date" path="manualReeiptDate"  isReadonly="true" cssClass="trimDateTime"></apptags:input>
			</div>
			
			
		<div class="overflow margin-top-10">
											<div class="table-responsive">
												<table
													class="table table-hover table-bordered table-striped">
													<tbody>
														<tr>
															<th> <spring:message
																		code="water.serialNo" text="Sr No" />
															</th>
															<th> <spring:message
																		code="water.docName" text="Document Name" />
															</th>
															<th> <spring:message
																		code="water.status" text="Status" />
															</th>
															<th> <spring:message
																		code="water.uploadText" text="Upload" />
															</th>
														</tr>
															<tr>
																<td>1</td>
																<td>Manual Receipt</td>
																	<td> <spring:message
																				code="water.doc.mand" />
																	</td>
																<td><div id="docs_0" class="">
																		<apptags:formField fieldType="7" labelCode=""
																			hasId="true" fieldPath=""
																			isMandatory="false" showFileNameHTMLId="true"
																			fileSize="BND_COMMOM_MAX_SIZE"
																			maxFileCount="CHECK_LIST_MAX_COUNT"
																			validnFunction="CHECK_LIST_VALIDATION_EXTENSION_PDF_DOC_XLS"
																			currentCount="0" />
																	</div>
																	</td>
															</tr>
													</tbody>
												</table>
											</div>
										</div>									
			

</c:if>					
								<%-- <c:if test="${not empty command.message && command.message ne null }">
								 <div class="form-group" >
								<label class="col-sm-10 control-label text-red">${command.message}</label>
								</div>
								</c:if> --%> 
					</div>
				</div>
			</div>
		<div class="panel panel-default">
		<jsp:include page="/jsp/cfc/Challan/offlinePay.jsp"/>
		</div>
         <div class="text-center padding-top-10">
          <button type="button" class="btn btn-success"  onclick="savePropertyFrom(this)"><spring:message code="propertyBill.Submit"/></button>
<%--           <button type="button" class="btn btn-danger" onclick="window.location.href='AdminHome.html'"><spring:message code="propertyBill.Back"/></button>
 --%>         </div>
<%--        </c:if> --%>
       </div>
       </div>
      </form:form>
    </div>
  </div>
</div>