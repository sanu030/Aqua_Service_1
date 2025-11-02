<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/water/WaterBillAmendment.js"></script>
<script type="text/javascript" src="js/mainet/file-upload.js"></script>


	<apptags:breadcrumb ></apptags:breadcrumb>
	<div class="content">
		<div class="widget">
			<div class="widget-header">
				<h2><spring:message code="water.billamendment.heading" text="Bill Amendment"/></h2>
				<apptags:helpDoc url="WaterBillAmendment.html"></apptags:helpDoc>
			</div>
			<div class="widget-content padding">
				<div class="mand-label clearfix">
					<span><spring:message code="water.fieldwith"/> <i class="text-red-1">*</i> <spring:message code="water.ismandtry"/>
					</span>
				</div>
	<form:form action="WaterBillAmendment.html" class="form-horizontal form" name="WaterBillAmendment" id="WaterBillAmendment">
	 <jsp:include page="/jsp/tiles/validationerror.jsp" />
		<div class="warning-div error-div alert alert-danger alert-dismissible"
					id="errorDiv" style="display: none;"></div>	
			  <h4><spring:message code="water.billReAmendment" text="Bill Amendment/Re-Amendment"/></h4>
				<div class="form-group">
				<form:hidden id="surchargeDate" path="" value="${command.surchargeDate}"/>
				<form:hidden id="amendmentSearchFlag" value="${command.amendmentSearchFlag}" path=""/>
                    <label for="text-1492065734927" class="col-sm-2 control-label"><spring:message code="water.meterReadingViewDetails.BillNo." text="Bill No."/><span class="mand">*</span></label>
                    <div class="col-sm-4">
                      <form:input id="billNoEnter" path="billNo"  maxlength="15"  class="form-control" readonly="${command.billApproval eq 'Y'?true:false}"/>
                    </div>
                    <c:if test="${command.billApproval ne 'Y'}">
                   <button type="button" class="btn btn-blue-2 " onclick="return fetchBillDetails();"><spring:message code="water.refundAdjustment.view" text="View"/></button>
                   
                   </c:if>
                 </div>
                 
                   <c:if test="${command.familyConnection ne null && not empty command.familyConnection }">
                  <p>
							<spring:message code="water.billAmendment.note" text="Please Note:"/><span class="mand margin-left-0"><spring:message code="water.billAmendment.msg" text="Please first enter consumption for SUB and CP CCN and then Main/Additional CCN in case of family CCN"/></span>
						</p>
				  </c:if>
				<c:set var="countNo" value="0"></c:set>
				  <c:set var="node" value="${command.familyConnection}" scope="request" />
				<jsp:include page="waterBillAmnedmentTable.jsp"></jsp:include>
				  
				
                    
                    
<h4><spring:message code="water.genCRDR.heading" text="CR/DR Generation"/></h4>

			<!-- <div class="form-group" id="drcrDiv">
                   
                  </div> -->
                  
                   
                    <c:if test="${command.billApproval ne 'Y'}">
 <div class="text-center margin-top-10">
				<button type="button" class="btn btn-success " onclick="return generateDrOrCr(this);"><spring:message code="water.genCRDR" text="Generate CR/DR"/></button>	
				
			</div>
			</c:if>
                  
                    <c:if test="${not empty command.crdrAmount }">
                    	<div class="overflow margin-top-10 margin-bottom-10">
											<div class="table-responsive">
                    <table class="table text-left table-striped table-bordered margin-bottom-10">
                    <tr><th><spring:message code="water.meterReadingViewDetails.BillNo." text="Bill No"/></th>
                    	<th><spring:message code="water.CRDR" text="CR/DR"/></th>
                    	<th><spring:message code="water.Amount" text="Amount"/></th> 
                    </tr>
                    
                    <c:forEach var="crdr" items="${command.crdrAmount}" varStatus="status">
  	
  	 <c:forEach var="data" items="${crdr.value}" varStatus="status">
  	<tr> 
  				<td><input type="text" class="form-control" name=""  value="${crdr.key}" readonly="readonly"></input></td>
  				<td><input type="text" class="form-control" name="" value="${data.key}" readonly="readonly"></input></td>
  				<td><input type="text" class="form-control" name=""  value="${data.value}" readonly="readonly"></input></td>
  				</tr>
  	 </c:forEach>
                    
                    </c:forEach>
                    </table>
                    </div>
                    </div>
                    </c:if>
                  
                 
<h4><spring:message code="water.sanctionDetails.heading" text="Sanction Details"/></h4>
			
				<div class="form-group">
                    <label for="text-1492065734927" class="col-sm-2 control-label"><spring:message code="water.sanctionNo" text="Sanction No."/><span class="mand">*</span></label>
                    <div class="col-sm-4">
                      <form:input id="" path="aq9Dto.aqSanctionNumber" class="form-control" readonly="${command.billApproval eq 'Y'?true:false}"/>
                    </div>
                   <label for="text-1492065734927" class="col-sm-2 control-label"><spring:message code="water.sanctionDate" text="Sanction Date"/><span class="mand">*</span></label>
                    <div class="col-sm-4">
					<div class="input-group">
					 <c:if test="${command.billApproval ne 'Y'}">
                         <form:input  class="form-control datepicker" path="aq9Dto.aqSanctionDate" id="" />
                         </c:if>
                          <c:if test="${command.billApproval eq 'Y'}">
                         <fmt:formatDate pattern="dd/MM/yyyy" value="${command.aq9Dto.aqSanctionDate}" var="sancDate"/>
                          <form:input  class="form-control" path="" id="" value="${sancDate}" readonly="true"/>
                         </c:if>
                         <label class="input-group-addon" for="trasaction-date-icon30"><i class="fa fa-calendar"></i>
                          </label>
                        </div>                     </div>
                  </div>
				<div class="form-group">
                    <label for="text-1492065734927" class="col-sm-2 control-label"><spring:message code="water.sanctionAuth" text="Sanction Authority"/><span class="mand">*</span></label>
                    <div class="col-sm-4">
                      <form:input id="" path="aq9Dto.aqSanctionAuthority" class="form-control" readonly="${command.billApproval eq 'Y'?true:false}"/>
                    </div>
                  
                </div>
                
                 <c:if test="${command.billApproval eq 'Y'}">
                 <apptags:CheckerAction hideForward="true" hideSendback="true" hideUpload="true"></apptags:CheckerAction>
			  </c:if>
                
            <div class="text-center">	
				<button type="button" class="btn btn-blue-2" onclick="saveOrUpdate(this)" id="submitdiv">
				<spring:message code="water.btn.submit"/></button>
				<input type="button" class="btn btn-danger"
								onclick="window.location.href='AdminHome.html'"
								value="<spring:message code="water.btn.cancel"/>" />
			</div>	
			
			 
				
	</form:form>
	</div>
	</div>
	</div>
				