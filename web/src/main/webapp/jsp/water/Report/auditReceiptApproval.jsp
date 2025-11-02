<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/water/auditReceipt.js"></script>

 <style>
.scroll {
   width: 200px;
   height: 400px;
    background: red;
   overflow: scroll;
}
.scroll::-webkit-scrollbar {
    width: 12px;
}

.scroll::-webkit-scrollbar-track {
    -webkit-box-shadow: inset 0 0 6px rgba(0,0,0,0.3); 
    border-radius: 10px;
}

.scroll::-webkit-scrollbar-thumb {
    border-radius: 10px;
    -webkit-box-shadow: inset 0 0 6px rgba(0,0,0,0.5); 
}
.boxright {
 position: absolute;
 right: 0px; 
  border: 5px solid darkblue;
  min-height: 200px;
  width: 300px;
}
.boxleft {
 position: relative;
 left: 0px; 
 bottom: 30%;
  border: 5px solid darkblue;
  min-height: 200px;
  width: 300px;
}
.box {
 position: absolute;
  border: 5px solid darkblue;
  min-height: 200px;
  width: 300px;
}
.subject {
 position: relative;
 left: 30px; 
 bottom: 20%;
}
.sir {
 position: relative;
 left: 80px; 
 bottom: 10%;
}
.infotext6{
position: relative;
bottom: 6%; 
left: 8px;
}
.checkbox1{
position: relative;
bottom: 4%; 
}
.infotext9{
position: relative;
bottom: 2%; 
} 
</style> 
<script type="text/javascript">

$(document)
.ready(
		function() {


			var end = new Date();
			$("#sRDate").datepicker({
				dateFormat : 'dd/mm/yy',
				changeMonth : true,
				changeYear : true,
				yearRange : "-200:+200",
				maxDate : new Date(end.getFullYear(), 11, 31)
			});
			
			
		});





</script>
<apptags:breadcrumb></apptags:breadcrumb>
<div class="content-page">
<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>
				<spring:message code="" text="Day End Audit For Revenue Auditor" />
			</h2>
			<%-- <div class="additional-btn">
				<a href="#" data-toggle="tooltip" data-original-title="Help"><strong class="fa fa-question-circle fa-lg"></strong><span class="hide"><spring:message code="water.Help" /></span></a>
			</div> --%>
		</div>
		<form:form action="AuditReceipt.html" method="post" class="form-horizontal" name="" id="AuditReceiptApproval">
		<!-- <div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv" style="display: none;"></div> -->
				<jsp:include page="/jsp/tiles/validationerror.jsp" />
				<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv"></div>
			     <%--  <form:hidden path="" id="saveFlag" value="${command.saveFlag}"/>
					<form:hidden path="" id="reminderFlag" value="${command.reminderFlag}"/>
					<form:hidden path="" id="reminderBlockFlag" value="${command.reminderBlockFlag}"/> --%>
					
					<form:hidden path="" id="revAuditFlag" value="${command.auditReceiptDTO.auditRevFlag}"/>
					<form:hidden path="" id="mcaAuditFlag" value="${command.auditReceiptDTO.auditMcaFlag}"/>
					<form:hidden path="" id="cagAuditFlag" value="${command.auditReceiptDTO.auditCagFlag}"/>
					
					<form:hidden path="revCheckBoxFlag" id="revCheckBoxFlag" value=""/>
					<form:hidden path="mcaCheckBoxFlag" id="mcaCheckBoxFlag" value=""/>
					<form:hidden path="cagCheckBoxFlag" id="cagCheckBoxFlag" value=""/>
					
					       
			          
			          	<div class="panel panel-default">
			        <%--  <div class="text-center padding-top-10">
					<b><div style="text-align:center;"><spring:message code="Water.Noties.Nat.Nap.header.label1" text=""/></div></b>
					<div style="text-align:center;"><spring:message code="Water.Noties.meterstop.header.label" text=""/></div></br></br>
					 </div> --%>
					  <div class="form-group">
					  <div class="col-sm-7">
					  <div align="centre" style="width:100% ;height:660px">
                      <iframe src="${command.filePath}" style="border:2px solid black;" width="60%" height="680px"> </iframe>
                   
                      </div>
					  
					  </div>
					  <div class="col-sm-5">

							<div class="form-group" id="revAuditLoginForm" >  		             
					 <label  id="revAuditorLogin" class="col-sm-4" for="prati"><spring:message
									code="" text="Revenue Auditor Login Name"/></label> 
									 
			        <form:input style="width: 55%;background-color: #eee;" name="" type="text" 
					path="auditReceiptDTO.revAuditorID" id="revAuditorID" value=""  readonly="true" ></form:input> 	
					 
								
									<form:checkbox  style="width: 16%" class="single-check" path="" value="X" id="revCheck" />
								
							</div>
					<div class="form-group">  		             
					 <label  class="col-sm-4" for="prati"><spring:message
									code="" text="Revenue Auditor Comments"/></label>	                
					<form:textarea path="auditReceiptDTO.revAuditorComments" id="revAuditorComments" style='font-size: 14px' rows="2" cols="43" maxlength="500" disabled="${command.auditReceiptDTO.auditRevFlag eq 'R' ? true:false }"/>
					
					   </div>
					    <div class="form-group" id="revAuditorChangeTimeForm" >  		             
					 <label  class="col-sm-4" for="prati"><spring:message
									code="" text="Revenue Auditor Change Time"/></label>
					
			        <form:input style="width: 55%;background-color: #eee;" name="" type="text" 
					path="auditReceiptDTO.revAuditorDisplayDate"  readonly='true' id="revAuditorChangeTime" value="" ></form:input> 
					</div>
							<div class="form-group">
								<label  class="col-sm-4" for="prati"><spring:message
										code="" text="Revenue Auditor Decision" /></label>

								<form:input style="width:55%;background-color: #eee;"
									type="text" path="auditReceiptDTO.revAudit" class=""
									id="revAudit" readonly='true'></form:input>
									</div>
                    <div class="form-group" style="border-bottom: 4px solid black;width: 557px;margin: 10px 0;"></div>
                          <div class="form-group"  id="mcaAuditLoginForm">
								<label  id="mcaAuditorLogin" style="" class="col-sm-4" for="prati"><spring:message
										code="" text="MCA Auditor Login Name" /></label>
                               
								<form:input style="width: 55%;background-color: #eee;" name=""
									type="text" path="auditReceiptDTO.mcaAuditorID"
									id="mcaAuditorID" value=""
									readonly="true"></form:input>
                                 
								
									<form:checkbox  style="width: 16%"  class="single-check" path="" value="Y" id="mcaCheck" />
								

							</div>

							<div class="form-group">  		             
					 <label  class="col-sm-4" for="prati"><spring:message
									code="" text="MCA Auditor Comments"/></label>
					 <form:textarea path="auditReceiptDTO.mcaAuditorComments" id="mcaAuditorComments" style='font-size: 14px' rows="2" cols="43" maxlength="500" disabled="${command.auditReceiptDTO.auditMcaFlag eq 'M' ? true:false }"/>
					  
					   </div>
					   
					   <div class="form-group" id="mcaAuditorChangeTimeForm" >  		             
					 <label class="col-sm-4" for="prati"><spring:message
									code="" text="MCA Auditor Change Time"/></label>
					   
					   
			        <form:input style="width: 55%;background-color: #eee;" name="" type="text" 
					path="auditReceiptDTO.mcaAuditorDisplayDate" id="mcaAuditorChangeTime" value="" readonly='true' ></form:input> 
					</div>
					
					<div class="form-group">  		             
					 <label  class="col-sm-4" for="prati"><spring:message
									code="" text="MCA Auditor Decision"/></label>	                
			        
			        <form:input style="width: 55%;background-color: #eee;" name="" type="text" 
					path="auditReceiptDTO.mcaAudit" id="mcaAudit"  readonly='true' value="" ></form:input>
					</div>
					   
					<div class="form-group" style="border-bottom: 4px solid black;width: 557px;margin: 10px 0;"></div>
					  
					  <div class="form-group" id="cagAuditLoginForm" >  		             
					 <label  id="cagAuditorLogin" class="col-sm-4" for="prati"><spring:message
									code="" text="CAG Auditor Login Name"/></label>
				
			        <form:input style="width: 55%;background-color: #eee;" name="" type="text" 
					path="auditReceiptDTO.cagAuditorID" id="cagAuditorID"  value="" readonly="true"></form:input>
					
					
									<form:checkbox   style="width: 16%" class="single-check" path="" value="Z" id="cagCheck" />
							
					</div>
					
					<div class="form-group">  		             
					 <label  class="col-sm-4" for="prati"><spring:message
									code="" text="CAG Auditor Comments"/></label>
					 <form:textarea path="auditReceiptDTO.cagAuditorComments" id="cagAuditorComments" style='font-size: 14px' rows="2" cols="43" maxlength="500" disabled="${command.auditReceiptDTO.auditCagFlag eq 'C' ? true:false }"/>
					  
					 </div>
					 <div class="form-group"  id="cagAuditorChangeTimeForm">  		             
					 <label  class="col-sm-4" for="prati"><spring:message
									code="" text="CAG Auditor Change Time"/></label>
					
			        <form:input style="width: 55%;background-color: #eee;" name="" type="text" 
					path="auditReceiptDTO.cagAuditorDisplayDate" id="cagAuditorChangeTime"  readonly='true' value="" ></form:input> 
					</div>
					<div class="form-group">  		             
					 <label  class="col-sm-4" for="prati"><spring:message
									code="" text="CAG Auditor Decision"/></label>
					 
			        <form:input style="width: 55%;background-color: #eee;" name="" type="text" 
					path="auditReceiptDTO.cagAudit" id="cagAudit" value=""  readonly='true'></form:input>
					</div>
					<div class="form-group">
								

					<label class="col-sm-4 control-label"><spring:message
							code='' text="Select" /><i
					class="text-red-1">*</i></label>
					<div class="col-sm-4 radio" id="radiobutton" style="padding-top: 11px;" >
						<label> <form:radiobutton path="approveRejectFlag" value="Approve" id="approveId"
								name="approveId" /> <spring:message code='' text="Approve" /></label>
						<label> <form:radiobutton path="approveRejectFlag" value="Reject" id="rejectId"
								name="rejectId" /> <spring:message code=''
								text="Reject" /></label> 
							<%-- 	<label> <form:radiobutton
								path="approveRejectFlag" value="L" id="ccnLedger" name="ccnLedger" /> <spring:message
								code='' text="CCN Ledger"  /></label> --%>
					</div>

							</div>
				
						                            
                    <div class="form-group"> 
                    <div class="text-center padding-top-10">
                 
					
					<c:if test="${command.auditReceiptDTO.auditRecieptSubmitFlag ne 'Y'}">
			        	<button type="button" class="btn btn-success" title="Submit"
								onclick="saveAndUpdateAuditReceipt(this)" id="submitBtn">
								<i class="fa fa-sign-out padding-right-5" aria-hidden="true"></i>
								<spring:message code="" text="Submit"></spring:message>
							</button>
							</c:if>
							<button type="button" class="btn btn-danger" title="Cancel" onclick="javascript:openRelatedForm('AuditReceipt.html');">
							<i class="padding-right-5" aria-hidden="true"></i>
							<spring:message code=""  text="Cancel" />
						</button>
                      </div>
						</div>
						
						
					
					
					</div>
					
				
					</form:form>
	</div>
</div>
</div>
