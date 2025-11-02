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
      <h2>Payment Mode Correction</h2>
      <div class="additional-btn"> <a href="#" data-toggle="tooltip" data-original-title="Help"><i class="fa fa-question-circle fa-lg"></i></a> </div>
    </div>
     <div class="widget-content padding">
         <div class="error-div alert alert-danger alert-dismissible" id="errorDivId" style="display: none;">
			<button type="button" class="close" onclick="closeOutErrBox()" aria-label="Close"><span aria-hidden="true">&times;</span></button>
	     </div>
	       <form:form action="PaymentModeCorrection.html" method="post" class="form-horizontal" name="PaymentModeCorrection" id="PaymentModeCorrection">
      		<jsp:include page="/jsp/tiles/validationerror.jsp" />
      		
      		<div class="form-group" >
		 
		<label class="col-sm-2 control-label required-control"><spring:message code="" text="Ward"/></label>
		<div class="col-sm-4">
		<form:input name="" type="text" class="form-control "
													path="" id="wardZone" maxlength="100" value="${command.empLocation}" readonly="true"></form:input>
							
		<%-- <form:select path="locId" onchange=""  cssClass="form-control chosen-select-no-results"
									 id="wardZone" data-rule-required="true">
									<form:option value="0">Select</form:option>
									 <c:forEach items="${command.wardList}" var="lookUp">
										 <form:option value="${lookUp.lookUpId}">${lookUp.lookUpCode}</form:option>
										 </c:forEach>
							</form:select> --%>
		</div>
		
		 <label class="col-sm-2 control-label required-control"><spring:message code="" text="Receipt NUmber"/></label>
		         <div class="col-sm-4">
					<div class="input-group">
						<form:input path="receiptNum" type="text" id="rcptNumber" maxlength="15"
							class="form-control" ></form:input>
					</div>
				</div>
		 
		</div>
		  <div class="col-sm-12 text-center">
		    <button type="button" class="btn btn-info" onclick="return getReceiptData(this);"><i class="fa fa-search"></i>Search</button>
		 </div>
		 
		 <div class="widget-header">
		 <h4>Receipt Details</h4>
		 </div>
		 
		 <div class="form-group" >
		  <label class="col-sm-2 control-label required-control"><spring:message code="" text="CCN NUmber"/></label>
		         <div class="col-sm-4">
							<div class="input-group">
								<form:input path="modeDto.ccnNum" type="text" id=""
									class="form-control" readonly='true'  ></form:input>
							</div>
						</div>
			 <label class="col-sm-2 control-label required-control"><spring:message code="" text="CCN Name"/></label>
		         <div class="col-sm-4">
							<div class="input-group">
								<form:input path="modeDto.ccnName" type="text" id=""
									class="form-control" readonly='true'  ></form:input>
							</div>
						</div>
		 </div>
		 
		 <div class="form-group" >
		   <label class="col-sm-2 control-label required-control"><spring:message code="" text="Receipt Date"/></label>
		         <div class="col-sm-4">
						<div class="input-group">
							<form:input path="modeDto.receiptDate" type="text" id=""
								class="form-control" readonly='true'  ></form:input>
						</div>
					</div>
			 <label class="col-sm-2 control-label required-control"><spring:message code="" text="Receipt Amount"/></label>
		           <div class="col-sm-4">
						<div class="input-group">
							<form:input path="modeDto.receiptAmouont" type="text" id=""
								class="form-control" readonly='true'></form:input>
						</div>
					</div>
		 </div>
		 
		 <div class="panel-group accordion-toggle" id="accordion_single_collapse"> 
		<jsp:include  page="/jsp/cfc/Challan/offlinePayForMultiMode.jsp">
		<jsp:param name="SBill" value="C" />
		<jsp:param value="POS" name="posHide"/>
		
		</jsp:include>
		
		</div>
         <div class="text-center padding-top-10">
           <button type="button" class="btn btn-success"  onclick="saveModeData(this)">Submit</button>
           <button type="button" class="btn btn-danger" onclick="window.location.href='AdminHome.html'">Back</button>
        </div>
      		</form:form>
	     </div>
    </div>
    </div>
 </div>