<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
 <%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
 <script type="text/javascript" src="js/mainet/validation.js"></script>
 <script type="text/javascript" src="js/water/cmdCorrection.js"></script>
 <link href="assets/libs/jquery-datatables/css/dataTables.bootstrap.css"
	rel="stylesheet" type="text/css" />
	
 <div id="validationDiv">
  <apptags:breadcrumb></apptags:breadcrumb>
 
<div class="content"> 
  <div class="widget">
    <div class="widget-header">
      <h2>CMD Correction</h2>
      <div class="additional-btn"> <a href="#" data-toggle="tooltip" data-original-title="Help"><i class="fa fa-question-circle fa-lg"></i></a> </div>
    </div>
    <div class="widget-content padding">
              <div class="error-div alert alert-danger alert-dismissible" id="errorDivId" style="display: none;">
				<button type="button" class="close" onclick="closeOutErrBox()" aria-label="Close"><span aria-hidden="true">&times;</span></button>
	             	</div>
      <form:form action="CMDCorrection.html" method="post" class="form-horizontal" name="CMDCorrection" id="CMDCorrection">
      		<jsp:include page="/jsp/tiles/validationerror.jsp" />
		<div class="form-group" >
		 
		<label class="col-sm-2 control-label required-control"><spring:message code="" text="Old Cheque Number"/></label>
		<div class="col-sm-4">
		<form:input path="oldChequeNo"   cssClass="form-control hasNumber" maxlength="6" id="oldCheqNum" />
		</div>
		
		<label class="col-sm-2 control-label required-control"><spring:message code="" text="Old Cheque Date"/></label>
		<div class="col-sm-4">
							<div class="input-group">
								<form:input path="oldChequeDate" type="text" id="oldChqueDate"
									class="chqueDate form-control" readonly='true'  ></form:input>
								<label for="datepicker" class="input-group-addon"><i
									class="fa fa-calendar"></i></label>
							</div>
						</div>
		 
		</div>
		<div class="form-group" >
		<label class="col-sm-2 control-label required-control"><spring:message code="" text="Old Micr Code"/></label>
		<div class="col-sm-4">
		<form:input path="oldMicrCode"  cssClass="form-control" maxlength="9" id="oldMicrCode" />
		</div>
		
		<label class="col-sm-2 control-label required-control"><spring:message code="" text="Collection Date"/></label>
			<div class="col-sm-4">
				<div class="input-group">
					<form:input path="collectionDate" type="text" id="collectionDate"
						class="collectionDate form-control" readonly='true'  ></form:input>
					<label for="datepicker" class="input-group-addon"><i
						class="fa fa-calendar"></i></label>
				</div>
			</div>
		</div>
		<div class="col-sm-12 text-center">
		 <button type="button" class="btn btn-info" onclick="return serachReceiptData(this);"><i class="fa fa-search"></i> Get Details</button>
		 </div>
		 
		<%--   <div class="col-sm-12 text-center" >
		 <table class="table table-bordered table-striped" id="billRecipt">
		   <thead>
				  <tr>
					 <th>Receipt Number</th>
					 <th>Receipt Date</th>
					 <th>Receipt Amount</th>
				 </tr>
				 
				</thead>
				<tbody>
					<tr class="billDetail">
						<td><form:input path="modeDto.receiptNo"  disabled="true" cssClass="form-control"  id="" /></td>
						<td><form:input path="modeDto.receiptDate" disabled="true"   cssClass="form-control"  id="" /></td>
						<td><form:input path="modeDto.receiptAmouont" disabled="true"  cssClass="form-control"  id="" /></td>
					</tr>			
				</tbody>
		 </table>
		 </div> --%>
		
		 
	<div class="form-group" >
		 
		<label class="col-sm-2 control-label required-control"><spring:message code="" text="New Cheque Number"/></label>
		<div class="col-sm-3">
		<form:input path="modeDto.bmChqDDNo"  disabled="true" cssClass="form-control" maxlength="6" id="bmChqDDNo" />
		</div>
		<div class="col-sm-1">
		<form:checkbox path="" cssClass="chqNumEdit" value="Y" maxlength="6" id="chqNum"/>
		</div>
		
		<label class="col-sm-2 control-label required-control"><spring:message code="" text="New Cheque Date"/></label>
		<div class="col-sm-3">
							<div class="input-group">
								<form:input path="modeDto.bmChqDDDate" type="text" id="chequeDate"
									class="chequeDate form-control" readonly='true'  ></form:input>
								<label for="datepicker" class="input-group-addon"><i
									class="fa fa-calendar"></i></label>
							</div>
						</div>
			<div class="col-sm-1">
		<form:checkbox path="" value="Y" id="chqDateCheck"/>
		</div>			
		<!-- <div class="col-sm-6">
          <button type="button" class="btn btn-info" onclick="return serachWaterBillPaymentData(this);"><i class="fa fa-search"></i> Search</button>
          <button type="button" class="btn btn-warning" onclick="resetbillPayment(this)">Reset</button>
          <button type="button" class="btn btn-danger"  onclick="window.location.href='BillPayment.html'">Back</button>
        </div> -->
		</div>
		<div class="form-group" >
		<label class="col-sm-2 control-label required-control"><spring:message code="" text="New Micr Code"/></label>
		<div class="col-sm-3">
		<form:input path="modeDto.micrCode" disabled="true"  cssClass="form-control" maxlength="9" id="newMicrCode" />
		</div>
		<div class="col-sm-1">
		<form:checkbox path="" value="Y" id="newMicrCodeCheck"/>
		</div>	
		 <label class="col-sm-2 control-label required-control"><spring:message code="" text="Cheque Amount"/></label>
		<div class="col-sm-3">
		<form:input path="modeDto.amount" disabled="true" maxlength="10" cssClass="form-control"  id="cheQueAmount" />
		</div>
		<%-- <div class="col-sm-1">
		<form:checkbox path="" value="Y" id="cheQueAmountCheck"/>
		</div> --%>
		</div>
		
		<div class="form-group" >
		<label class="col-sm-2 control-label required-control"><spring:message code="" text="Remark"/></label>
		<div class="col-sm-3">
		    <c:set var="baseLookupCode" value="CDR" /> 
										<form:select path="" 
										 	class="form-control"   id="mtrStatus${status.index}" >
											<form:option value="0">Select</form:option>
											<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
												<form:option value="${lookUp.lookUpId}" >${lookUp.lookUpDesc}</form:option>
											</c:forEach>
											</form:select>
		</div>
		 
		</div>
		<div class="col-sm-12 text-center">
		 <button type="submit" class="btn btn-info" onclick="return updateChequeData(this);">Update</button>
		 </div>
		 	 </form:form>
		 </div>
  </div>
</div>
</div>	
	