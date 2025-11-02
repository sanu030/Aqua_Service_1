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
				<h2><spring:message code="water.disp.title"/></h2>
				<apptags:helpDoc url="WaterBillAmendment.html"></apptags:helpDoc>
			</div>
			<div class="widget-content padding">
				<div class="mand-label clearfix">
					<span><spring:message code="water.fieldwith"/> <i class="text-red-1">*</i> <spring:message code="water.ismandtry"/>
					</span>
				</div>
	<form:form action="WaterBillDisputeAmendment.html" class="form-horizontal form" name="WaterBillDisputeAmendment" id="WaterBillDisputeAmendment">
	 <jsp:include page="/jsp/tiles/validationerror.jsp" />
	 <div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv" style="display: none;"></div>
			<form:hidden path="" value="${formError}" id="formError"/>
			<form:hidden id="surchargeDate" path="" value="${command.surchargeDate}"/>
<%-- 			  <h4><spring:message code="water.disp.title"/></h4>
			  	  <div class="form-group">
				<label class="col-sm-2 control-label required-control ">Dispute Type</label>
                  <div class="col-sm-4">
						<form:select path=""  id="disputeType" cssClass="form-control chosen-select-no-results">
							<form:option value="0">Select</form:option>
							<form:option value="O">Old Dispute</form:option>
							<form:option value="N">New Dispute</form:option>
						</form:select></div>				
			</div> --%>
				<div class="form-group">
					<form:hidden id="amendmentSearchFlag" path="amendmentSearchFlag" value="${command.getAmendmentSearchFlag()}"/>
                    <label for="text-1492065734927" class="col-sm-2 control-label">Dispute No.<span class="mand">*</span></label>
                    <div class="col-sm-4">
                      <form:input id="disputeNo" path="disputeNo"  maxlength="20"  class="form-control" readonly="${command.billApproval eq 'Y'?true:false}"/>
                    </div>
                 	<c:if test="${command.billApproval ne 'Y' && command.amendmentReadOnlyFlag ne 'D'}">
                   <button type="button" class="btn btn-blue-2 " onclick="return fetchBillDetailsByDisputeId();">View</button>                  
                   </c:if> 
                 </div>
                 
                   <c:if test="${command.familyConnection ne null && not empty command.familyConnection }">
                  <p>
							Please Note:<span class="mand margin-left-0">Please first enter consumption for SUB and CP CCN and then Main/Additional CCN in case of family CCN</span>
						</p>
				  </c:if>
				<c:set var="countNo" value="0"></c:set>
				  <c:set var="node" value="${command.familyConnection}" scope="request" />
				<jsp:include page="waterBillAmnedmentTable.jsp"></jsp:include> 
				  
				
                    
                    
<h4>CR/DR Generation</h4>

			<!-- <div class="form-group" id="drcrDiv">
                   
                  </div> -->
                  
                    <c:if test="${command.billApproval ne 'Y'}">
 <div class="text-center margin-top-10">
				<button type="button" class="btn btn-success " onclick="return generateDrOrCrInDispute();">Generate CR/DR</button>	
				
			</div>
			</c:if>
                  
                    <c:if test="${not empty command.crdrAmount }">
                    	<div class="overflow margin-top-10 margin-bottom-10">
											<div class="table-responsive">
                    <table class="table text-left table-striped table-bordered margin-bottom-10">
                    <tr><th>Bill No</th><th>Cr/Dr</th><th>Amount</th> </tr>
                    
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
                  
                 
<h4>Sanction Details</h4>
			
				<div class="form-group">
                    <label for="text-1492065734927" class="col-sm-2 control-label">Sanction No<span class="mand">*</span></label>
                    <div class="col-sm-4">
                      <form:input id="" path="aq9Dto.aqSanctionNumber" class="form-control" readonly="${command.billApproval eq 'Y'?true:false}"/>
                    </div>
                   <label for="text-1492065734927" class="col-sm-2 control-label">Sanction Date<span class="mand">*</span></label>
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
                    <label for="text-1492065734927" class="col-sm-2 control-label">Sanction Authority <span class="mand">*</span></label>
                    <div class="col-sm-4">
                      <form:input id="" path="aq9Dto.aqSanctionAuthority" class="form-control" readonly="${command.billApproval eq 'Y'?true:false}"/>
                    </div>
                  
                </div>
                
                 <c:if test="${command.billApproval eq 'Y'}">
                 <apptags:CheckerAction hideForward="true" hideSendback="true"></apptags:CheckerAction>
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
				