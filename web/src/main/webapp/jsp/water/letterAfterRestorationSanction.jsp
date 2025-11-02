<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/water/hearingNotice.js"></script>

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
				<spring:message code="" text="Letter For Restoration Sanction" />
			</h2>
			<div class="additional-btn">
				<a href="#" data-toggle="tooltip" data-original-title="Help"><strong class="fa fa-question-circle fa-lg"></strong><span class="hide"><spring:message code="water.Help" /></span></a>
			</div>
		</div>
		<form:form action="Notices.html" method="post" class="form-horizontal" name="" id="Notices">
		<!-- <div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv" style="display: none;"></div> -->
				<jsp:include page="/jsp/tiles/validationerror.jsp" />
				<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv"></div>
			
					  <form:hidden path="" id="saveFlag" value="${command.saveFlag}"/>
					<form:hidden path="" id="reminderFlag" value="${command.reminderFlag}"/>
					<form:hidden path="" id="reminderBlockFlag" value="${command.reminderBlockFlag}"/> 
			          
			          	<div class="panel panel-default">
			           <div class="text-center padding-top-10">
					<b><div style="text-align:center;"><spring:message code="Water.Noties.Nat.Nap.header.label1" text=""/></div></b>
					<div style="text-align:center;"><spring:message code="Water.Noties.meterstop.header.label" text=""/></div></br></br>
					 </div>
					  <div class="form-group">
					  <div class="col-sm-8"></div>
					  <div class="col-sm-4">    
					  
					                              
							
									
								
									
						                            <p><spring:message code="Water.Noties.Label2" text="" ></spring:message></p>
                                                    <form:input style="width:55%" type="text" class="form-control" path="csmrInfoDTO.locName"
									                id="csmrName" readonly="true"></form:input>
						                            <%-- <p><spring:message code="Water.Noties.Footer.Label3" text="" ></spring:message></p> --%>
					  
					                               
													<textarea id="wardAddress1"  style='font-size: 14px;background-color: #eee;' readonly='true' rows="4" cols="50">${command.hearingNotice.wardAddress}</textarea>
													
													
													
													</div>
					
					
					</div>
					<div  class="form-group">
					 <div class="col-sm-5" style="text-align:left;"> <spring:message
													code="water.objection.prati" text="" ></spring:message>
					<%-- <div class="col-sm-4" style="text-align:left;"> <spring:message
													code="Water.Noties.MeterStop.Slum.Label1" text="" ></spring:message>  --%>
					
					<p><div style="width: 21%;margin-left: -16px;" class="col-sm-3"><spring:message code="water.Noties.NoDuesCertificateOfWaterChargesBills.Label20" /></div><textarea id="csName"  style='font-size: 14px;background-color: #eee;margin-left: -16px;' readonly='true' rows="2" cols="50">${command.hearingNotice.csmrName}</textarea></p></br>
					
				    <textarea id="address1"  style='font-size: 14px;background-color: #eee;' readonly='true' rows="4" cols="50" >${command.hearingNotice.apmAddress}</textarea>							
													</div>
					
					<div class=" col-sm-8"></div>
					</div>
					
					
					<div  class="form-group">
					<div class="col-sm-7" style="text-align:right;margin-left: -92px;">
					
					<spring:message		code="Water.Noties.LetterAfterRestorationSanction.Label1" text="" ></spring:message>
					
					 <form:input  style="width: 16%;background-color: #eee;" name="" type="text" 
					path="csmrInfoDTO.csCcn" id="connectionNo" value="" disabled="true"></form:input>
					<spring:message		code="Water.Noties.LetterAfterRestorationSanction.Label2" text="" ></spring:message>
					
					
					</div>	
										
										
					</div>
					<div  class="form-group">
					<div class="col-sm-6" style="text-align:right;">
					
					<p style="margin-left: 31px;" class="col-sm-6"><spring:message		code="Water.Noties.LetterAfterRestorationSanction.Label3" text="" ></spring:message></p>
					<div style="margin-left: -30px;width: 30%;" class="col-sm-2">
								<div class="input-group">
									<form:input path="noticeDTO.referenceDate" id="csFromdt3"
										class="form-control mandColorClass datepicker dateValidation "
										data-rule-required="true" maxLength="10" disabled="${command.saveFlag eq 'V' ? true:false }"/>
									<label class="input-group-addon" for="csFromdt3"><i
										class="fa fa-calendar"></i><span class="hide"> <spring:message
												code="water.objection.prati" text="icon" /></span><input
										type="hidden" id=csFromdt3></label>
								</div>
							</div>
							<P style="margin-left: -28px;width: 18%;" class="col-sm-1"><spring:message		code="Water.Noties.LetterAfterRestorationSanction.Label4" text="" ></spring:message></P>
					
							
					</div>						
												
					</div>
					
					<div class="form-group">
					<c:if test="${command.reminderFlag eq 'R'}">
					<div class="col-sm-2" style="text-align:center;"></div>
					<div class="col-sm-9" style="text-align:left;margin-left: -2px;">
					
					<spring:message	code="water.Noties.Reminder_Reg" text="" ></spring:message>
					<form:input style="width: 30%;margin-left: 7px;" path="reminder1" name="" type="text" 
					 id="reminder1" value="" readonly="true"></form:input>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
					 <form:checkbox path="conditionNo8" value="Y/8" id="condNo10" />
					</div>	
					</c:if>
					 <c:if test="${command.reminderFlag eq 'Y'}">
					<div class="col-sm-9" style="text-align:left;margin-left: 1px;">
					
					<label><spring:message	code="water.Noties.Reminder_Reg" text="" ></spring:message></label>
					<form:input style="width: 30%;margin-left: 7px;" path="reminder1" name="" type="text" 
					 id="reminder1" value=""  readonly="true"></form:input>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
					 
					<form:checkbox path="conditionNo8" value="Y/8" id="condNo10" />
						
					</div>	
					 </c:if>
					</div>
					<%-- <div  class="form-group">
					<div class="col-sm-12" style="text-align:center;">
					<p><spring:message	code="Water.Noties.ChangeInOwnerShip.Label3" text="" ></spring:message>
					<form:input name="" type="text" 
					path="csmrInfoDTO.pmPropNo" id="propertyNo" value="" disabled="true"></form:input>
					
					</div>
					
					</div> --%>
					<div class="form-group">
					
					<div class="col-sm-2"  style="text-align:right;"><spring:message
													code="Water.Noties.ChangeInOwnerShip.Label4" text="" ></spring:message></br></br>
					</div>
					<div class="col-sm-10"></div>
					</div>
					<div class="form-group">
					<div class="col-sm-1"></div>
					<div class="col-sm-11">
					
					<p class="col-sm-2 " style="width:12%"><spring:message	code="Water.Noties.LetterAfterRestorationSanction.Label5" text="" ></spring:message></p>
					
					<p>
					<div style="margin-left: -32px;width:16%" class="col-sm-2">
								<div class="input-group">
									<form:input path="noticeDTO.formDate" id="csFromdt4"
										class="form-control mandColorClass datepicker dateValidation "
										data-rule-required="true" maxLength="10" disabled="${command.saveFlag eq 'V' ? true:false }"/>
									<label class="input-group-addon" for="csFromdt4"><i
										class="fa fa-calendar"></i><span class="hide"> <spring:message
												code="water.objection.prati" text="icon" /></span><input
										type="hidden" id=csFromdt4></label>
								</div>
							</div>
					<spring:message	code="Water.Noties.LetterAfterRestorationSanction.Label6" text="" ></spring:message></br></br>
					
					 <%-- <form:input name="" type="text" 
					path="csmrInfoDTO.csCcn" id="connectionNo" value="" disabled="true"></form:input> --%>
					
				<%-- 	<spring:message	code="Water.Noties.ChangeInOwnerShip.Label7" text="" ></spring:message>
					<form:input path="hearingNotice.csmrName" name="" type="text" 
					 id="mmMaker" value="" disabled="true"></form:input>
					<spring:message	code="Water.Noties.ChangeInOwnerShip.Label8" text="" ></spring:message>
					
					<spring:message	code="Water.Noties.ChangeInOwnerShip.Label11" text="" ></spring:message>
					<form:input path="" name="" type="text"  id="reName" value="" ></form:input>
					
					<spring:message	code="Water.Noties.ChangeInOwnerShip.Label9" text="" ></spring:message></br></br> --%>
					<c:if test="${command.reminderFlag eq 'N'}">
					<spring:message	code="" text="1." ></spring:message>
					<spring:message	code="Water.Noties.LetterAfterRestorationSanction.Label7" text="" ></spring:message>
					<input style="width: 7%;" id="textName1" name="meterSize1" type="text" value="${command.noticeDTO.outstandingAmt}"  >
					<spring:message	code="water.Restoration.Report" text="" ></spring:message></br></br>
					
					<spring:message	code="" text="2." ></spring:message>
					<spring:message	code="Water.Noties.LetterAfterRestorationSanction.Label9" text="" ></spring:message>
					<input style="width: 7%;" id="textName2" name="meterSize2" type="text"  value="${command.noticeDTO.connbrkReconnectionAmt}" >
					<spring:message	code="Water.Noties.LetterAfterRestorationSanction.Label10" text="" ></spring:message></br></br>
					<spring:message	code="" text="3." ></spring:message>
					<spring:message	code="Water.Noties.LetterAfterRestorationSanction.Label11" text="" ></spring:message>
					<input style="width: 7%;" id="textName3" name="meterSize3" type="text"  value="${command.noticeDTO.additionalDepositAmt}"  >
					<spring:message	code="Water.Noties.LetterAfterRestorationSanction.Label12" text="" ></spring:message></br></br>
					<spring:message	code="" text="4." ></spring:message>
					<input style="width: 7%;" id="textName4" name="meterSize4" type="text" value="${command.noticeDTO.meterDiameter}" >
					<spring:message	code="Water.Noties.LetterAfterRestorationSanction.Label13" text="" ></spring:message></br></br>
					<spring:message	code="" text="5." ></spring:message>
					<spring:message	code="Water.Noties.LetterAfterRestorationSanction.Label14" text="" ></spring:message>
					<input style="width: 7%;" id="textName5" name="meterSize5" type="text" value="${command.noticeDTO.newMeterSize}" >
					</c:if>
					
					<c:if test="${command.reminderFlag ne 'N'}">
					
						<spring:message	code="" text="1." ></spring:message>
					<spring:message	code="Water.Noties.LetterAfterRestorationSanction.Label7" text="" ></spring:message>
					<input style="width: 7%;" id="textName1" name="meterSize1" type="text" value="${command.noticeDTO.outstandingAmt}"  disabled="${command.saveFlag eq 'V' ? true:false }">
					<spring:message	code="water.Restoration.Report" text="" ></spring:message></br></br>
					
					<spring:message	code="" text="2." ></spring:message>
					<spring:message	code="Water.Noties.LetterAfterRestorationSanction.Label9" text="" ></spring:message>
					<input style="width: 7%;" id="textName2" name="meterSize2" type="text"  value="${command.noticeDTO.connbrkReconnectionAmt}" disabled="${command.saveFlag eq 'V' ? true:false }">
					<spring:message	code="Water.Noties.LetterAfterRestorationSanction.Label10" text="" ></spring:message></br></br>
					<spring:message	code="" text="3." ></spring:message>
					<spring:message	code="Water.Noties.LetterAfterRestorationSanction.Label11" text="" ></spring:message>
					<input style="width: 7%;" id="textName3" name="meterSize3" type="text"  value="${command.noticeDTO.additionalDepositAmt}"  disabled="${command.saveFlag eq 'V' ? true:false }">
					<spring:message	code="Water.Noties.LetterAfterRestorationSanction.Label12" text="" ></spring:message></br></br>
					<spring:message	code="" text="4." ></spring:message>
					<input style="width: 7%;" id="textName4" name="meterSize4" type="text" value="${command.noticeDTO.meterDiameter}" disabled="${command.saveFlag eq 'V' ? true:false }">
					<spring:message	code="Water.Noties.LetterAfterRestorationSanction.Label13" text="" ></spring:message></br></br>
					<spring:message	code="" text="5." ></spring:message>
					<spring:message	code="Water.Noties.LetterAfterRestorationSanction.Label14" text="" ></spring:message>
					<input style="width: 7%;" id="textName5" name="meterSize5" type="text" value="${command.noticeDTO.newMeterSize}"  disabled="${command.saveFlag eq 'V' ? true:false }">
					</c:if>
					
					<spring:message	code="Water.Noties.LetterAfterRestorationSanction.Label15" text="" ></spring:message></br></br>
					<spring:message	code="" text="6." ></spring:message>
					<spring:message	code="Water.Noties.LetterAfterRestorationSanction.Label16" text="" ></spring:message></br></br>
					<spring:message	code="" text="7." ></spring:message>
					<spring:message	code="Water.Noties.LetterAfterRestorationSanction.Label17" text="" ></spring:message></br></br>
					<spring:message	code="Water.Noties.LetterAfterRestorationSanction.Label18" text="" ></spring:message></br></br>
					
					
					
					
					</p>
					</div>
					</div>
													
					
				
					
					<div  class="form-group">
						 <div class="col-sm-8"></div>
					 <div class="col-sm-4">	
					 <p><spring:message	code="Water.Noties.Footer.Label1" text="" ></spring:message></p></br>
													
					<p><spring:message	code="Water.Noties.Footer.Label2" text="" ></spring:message>
					<form:input  style="background-color: #eee;width: 55%" path="csmrInfoDTO.locName"  name="" type="text"  id="wardName" value="" disabled="true"></form:input>
						</p></br>
						</div>
					 </div>
					</div>
					
					<div class="text-center margin-top-10 margin-bottom-0">
					<c:if test="${command.saveFlag ne 'V'}">
					<button type="button" class="btn btn-success" title="Submit" onclick="printLetterAfterRestorationForm(this)" id="submitBtn">
						<i class="fa fa-sign-out padding-right-5" aria-hidden="true"></i>
						<spring:message code="" text="Print Notice"></spring:message>
					</button>
					</c:if>
					<c:if test="${command.reminderFlag eq 'R'}">
					<button type="button" class="btn btn-success" title="Submit" onclick="printLetterAfterRestorationForm(this)" id="submitBtn">
						<i class="fa fa-sign-out padding-right-5" aria-hidden="true"></i>
						<spring:message code="" text="Print Notice"></spring:message>
					</button>
					</c:if>
					<button type="button" class="btn btn-danger" title="Submit" onclick="window.location.href='AdminHome.html'" id="backBtn">
						<i class="fa fa-chevron-circle-left padding-right-5" aria-hidden="true"></i>
						<spring:message code="" text="Back"></spring:message>
					</button>
				</div>
				
				<c:if test="${command.saveFlag ne 'V'}">
				 <div class="form-group padding-top-10" style="text-align:center;">
						<div style="text-align:center;color: Red;"><spring:message code="Water.Noties.ChangeInOwnerShip.Label" text=""/></div></tr>
					 <div style="text-align:center;color: Red;"><spring:message code="" text="After clicking in print button.Please use 'ctrl+p' for print."/></div></tr>
					
					 </div>
				</c:if>
				
				<c:if test="${command.reminderFlag eq 'R'}">
				 <div class="form-group padding-top-10" style="text-align:center;">
						<div style="text-align:center;color: Red;"><spring:message code="Water.Noties.ChangeInOwnerShip.Label" text=""/></div></tr>
					 <div style="text-align:center;color: Red;"><spring:message code="" text="After clicking in print button.Please use 'ctrl+p' for print."/></div></tr>
					
					 </div>
				</c:if>
				
					</form:form>
	</div>
</div>
</div>
