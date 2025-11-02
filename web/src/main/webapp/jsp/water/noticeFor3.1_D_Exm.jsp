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

<apptags:breadcrumb></apptags:breadcrumb>
<div class="content-page">
<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>
				<spring:message code="" text="Notice For 3.1D (EXM.MMR,RVS,TPR)" />
			</h2>
			<div class="additional-btn">
				<a href="#" data-toggle="tooltip" data-original-title="Help"><strong class="fa fa-question-circle fa-lg"></strong><span class="hide"><spring:message code="water.Help" /></span></a>
			</div>
		</div>
		<form:form action="NoticeFor3.1D_1Report.html" method="post" class="form-horizontal" name="" id="NoticeForThreePointOneDeeD1ReportId">
		<!-- <div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv" style="display: none;"></div> -->
				<jsp:include page="/jsp/tiles/validationerror.jsp" />
				<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv"></div>
				<form:hidden path="" id="saveFlag" value="${command.saveFlag}"/>
					<form:hidden path="" id="reminderFlag" value="${command.reminderFlag}"/>
					<form:hidden path="" id="reminderBlockFlag" value="${command.reminderBlockFlag}"/>
				<%-- <div class="form-group">
											<label class="col-sm-2 control-label required-control"><spring:message
													code="water.ConnectionNo"></spring:message></label>
											<div class="col-sm-4">
												<form:input path="connectionNo"
													type="text" class="form-control" id="connectionNo"
													maxlength="10"></form:input>
												
											</div>
											<label class="col-sm-1 control-label required-control"><spring:message text="Bill Number" code=""></spring:message></label>
													<div class="col-sm-4">
											<form:input path="billNumber"
													type="text" class="form-control" id="billNumber"
													maxlength="500"></form:input>
										</div>
										
					          </div> --%>
					      <%--     <div class="text-center padding-10">
			                	<button type="button" class="btn btn-success"
				           onclick="validateCcnAndBillNumber()" id="findCCn"><spring:message text="Get Details" code=""/></button>
			          </div> --%>
			          
			          	<div class="panel panel-default">
			          	 <div class="form-group padding-top-10" style="text-align:center;">
						<tr style="text-align:center;" ><div style="text-align:center;"><spring:message code="noticeFor3.1D1.tital.text1" text=""/></div></br>
					 <div style="text-align:center;"><spring:message code="noticeFor3.1D1.tital.text2" text=""/></div></tr>
					 <tr style="text-align:center;" ><div style="text-align:center;"><spring:message code="noticeFor3.1D1.tital.text3" text=""/></div></tr>
					 </div>
					  <div class="form-group">
					  <div class="col-sm-8"></div>
					  <div class="col-sm-4">
													<textarea id="wardAddress1"  style='font-size: 14px;background-color: #eee;' readonly='true' rows="4" cols="50">${command.hearingNotice.wardAddress}</textarea>
													<p><spring:message
													code="noticeFor3.1D1.address.text4" text="" ></spring:message>
													<form:input style='background-color: #eee;'  path="hearingNotice.wardEmailId"  name="" type="text"  id="wardEmail" value="" disabled="true"></form:input>
													</p></br>
													<p><spring:message
													code="noticeFor3.1D1.address.text5" text="" ></spring:message>
													<form:input style='background-color: #eee;' path="hearingNotice.wardContactNO"  name="" type="text"  id="wardPhoneNumber" value="" disabled="true"></form:input>
													</p>
													
													</div>
					
					
					</div>
					<div  class="form-group">
					<div class="col-sm-4" style="text-align:left;"> <spring:message
													code="noticeFor3.1D1.address.to.text1" text="" ></spring:message>
					<p><textarea id="csName"  style='font-size: 14px;background-color: #eee;' readonly='true' rows="2" cols="50">${command.hearingNotice.csmrName}</textarea></p></br>
				
													
						<textarea id="address1"  style='font-size: 14px;background-color: #eee;' readonly='true' rows="4" cols="50">${command.hearingNotice.apmAddress}</textarea>							
													</div>
					
					<div class=" col-sm-8"></div>
					</div><br>
					
					<div  class="form-group">
					<div class="col-sm-6" style="text-align:right;">
					<spring:message		code="noticeFor3.1D1.Subject.text1" text="" ></spring:message>
					</div>						
													<div class="col-sm-6">
						<textarea id="address"  style='font-size: 14px;background-color: #eee;' readonly='true' rows="2" cols="50">${command.hearingNotice.csmrName}</textarea></br>
					</div>
					</div>
					<div  class="form-group">
					<div class="col-sm-12">
					<div class="col-sm-4" style="margin-left: -63px"></div>
					<p><spring:message	code="noticeFor3.1D1.Reference.text1" text="" ></spring:message>
					<form:input style="width:11%;background-color: #eee;"  name="" type="text" 
					path="csmrInfoDTO.csCcn" id="connectionNo" value="" disabled="true"></form:input>
					<spring:message		code="noticeFor3.1D1.Reference.text2" text="" ></spring:message>
					<form:input style="width: 5%;background-color: #eee;"  path="csmrInfoDTO.csCodDwzId2" name="" type="text" 
					 id="binder" value="" disabled="true"></form:input>
					 <form:input style="width: 5%;background-color: #eee;"  path="csmrInfoDTO.csCodDwzId3" name="" type="text" 
					 id="folio" value="" disabled="true"></form:input></p></br>
					
					<div class="col-sm-4" style="margin-left: 20px;background-color: #eee;"></div>
					<p><spring:message	code="noticeFor3.1D1.Reference.text3" text="" ></spring:message></p>
					</div>
					
					</div>
					
					<div class="form-group">
					<c:if test="${command.reminderFlag eq 'R'}">
					<div class="col-sm-3" style="text-align:center;"></div>
					<div class="col-sm-8" style="text-align:left;margin-left: 39px;">
					
					<spring:message	code="water.Noties.Reminder" text="" ></spring:message>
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
					
					<div class="form-group">
					
					<div class="col-sm-2"  style="text-align:right;"><spring:message
													code="noticeFor3.1D1.Sir.text1" text="" ></spring:message></br></br>
					</div>
					<div class="col-sm-10"></div>
					</div>
					<div class="form-group">
					<div class="col-sm-1"></div>
					<div class="col-sm-11">
					<div class="col-sm-1"></div>
					<spring:message	code="noticeFor3.1D1.info.text1" text="" ></spring:message>
					<form:input style="width:5%;background-color: #eee;"  path="csmrInfoDTO.csGisRef" name="" type="text" 
					 id="meterSize" value="" disabled="true"></form:input>
					<spring:message	code="noticeFor3.1D1.info.text2" text="" ></spring:message>
					<spring:message	code="noticeFor3.1D1.info.text2-2" text="" ></spring:message>
					<form:input style="width:11%;background-color: #eee;" name="" type="text" 
					path="csmrInfoDTO.csCcn" id="connectionNo" value="" disabled="true"></form:input>
					<spring:message code="noticeFor3.1D1.info.text3" text="" ></spring:message>
					<form:input style="width:5%;background-color: #eee;"  path="csmrInfoDTO.meterNo" name="" type="text" 
					 id="meterNo" value="" disabled="true"></form:input>
					<spring:message	code="noticeFor3.1D1.info.text4" text="" ></spring:message>
					<form:input style='background-color: #eee;' path="csmrInfoDTO.mmMake" name="" type="text" 
					 id="mmMaker" value="" disabled="true"></form:input>
					<spring:message	code="noticeFor3.1D1.info.text5" text="" ></spring:message>
					
					
					<div class="col-sm-6" style="margin-left: -15px;width: 43%;"><spring:message code="noticeFor3.1D1.info.text6" text="" ></spring:message></div>
					
					   <div class="col-sm-6">					
													 <div class="col-sm-2" style="margin-left: -46px;width: 35%;">
									<form:select path="cycle"
											class="form-control mandColorClass" id="cycleType" onchange="" data-rule-required="true"  disabled="${command.saveFlag eq 'V' ? true:false }">
												<form:option value="">
													Select
												</form:option>
												<c:forEach items="${command.mrCycle}"
													var="lookUp">
													<form:option value="${lookUp.lookUpId}"
														>${lookUp.lookUpDesc}</form:option>
												</c:forEach>
									</form:select>
							   </div>
													
							<div class="col-sm-3" style="margin-left: -22px;width: 33%;">	<spring:message
													code="noticeFor3.1D1.info.text7" text="" ></spring:message></div>
								<div  style="margin-left: -107px;width: 33%;"  class="col-sm-2">
							    <div class="input-group">
									<form:input path="hearingNotice.hearingDate12" id="csFromdt3"
										class="form-control mandColorClass datepicker dateValidation "
										data-rule-required="true" maxLength="10"  disabled="${command.saveFlag eq 'V' ? true:false }"/>
									<label class="input-group-addon" for="csFromdt3"><i
										class="fa fa-calendar"></i><span class="hide"> <spring:message
												code="water.objection.prati" text="icon" /></span><input
										type="hidden" id=csFromdt3></label>
								</div>
								
								
							</div>
							
							<spring:message code="noticeFor3.1D1.info.text21" text="" ></spring:message>
							</div>
							
							<div class="col-sm-7" style="margin-left: -15px"><spring:message
													code="noticeFor3.1D1.info.text8" text="" ></spring:message></div>
													
												
					</div>
					</div>
													
					
					<%-- <div class="form-group">
					<div class="col-sm-1"></div>
					<div class="col-sm-11">
					
													<spring:message
													code="noticeFor3.1D1.info.text8" text="" ></spring:message>
													
							</div>	
					
					</div> --%>
					 <div  class="form-group">
					 <div class="col-sm-2"></div>
					 <div class="col-sm-4"  style="text-align:left;">
					<spring:message
													code="noticeFor3.1D1.info.text.checkbox.a" text="" ></spring:message>
							</div>
							<div class="col-sm-6"  style="text-align:center;">
													<form:checkbox path="conditionNo1" value="Y/1" id="condNo1"  disabled="${command.saveFlag eq 'V' ? true:false }"/>
													</div>
													</div>
					 <div  class="form-group">
					 <div class="col-sm-2"></div>
					 <div class="col-sm-4"  style="text-align:left;">
					<spring:message	code="noticeFor3.1D1.info.text.checkbox.b" text="" ></spring:message>
					</div>
			<div class="col-sm-6"  style="text-align:center;">
			<form:checkbox path="conditionNo2" value="Y/2" id="condNo2"  disabled="${command.saveFlag eq 'V' ? true:false }" />
				</div>
				</div>
				<div  class="form-group">
					 <div class="col-sm-2"></div>
					 <div class="col-sm-4"  style="text-align:left;">									
					<spring:message	code="noticeFor3.1D1.info.text.checkbox.c" text="" ></spring:message>
					</div>
					 <div class="col-sm-6"  style="text-align:center;">	
					<form:checkbox path="conditionNo3" value="Y/3" id="condNo3"  disabled="${command.saveFlag eq 'V' ? true:false }"/></div>
						</div>
						<div  class="form-group">
					 <div class="col-sm-2"></div>
					 <div class="col-sm-4"  style="text-align:left;">	
					 <spring:message	code="noticeFor3.1D1.info.text.checkbox.d" text="" ></spring:message>
					 </div>
					 <div class="col-sm-6"  style="text-align:center;">	
					<form:checkbox path="conditionNo4" value="Y/4" id="condNo4"  disabled="${command.saveFlag eq 'V' ? true:false }"/>
													</div>
					</div>
					<div  class="form-group">
					 <div class="col-sm-1"></div>
					 <div class="col-sm-11">
					
							<div class="col-sm-5" style="margin-left: -15px;"><spring:message code="noticeFor3.1D1.info.text9" text="" ></spring:message></div>			
						
						<div class="col-sm-7">
						<div style="margin-left: -139px;width:28%" class="col-sm-2">
								<div class="input-group">
									<form:input path="hearingNotice.hearingDate13" id="csFromdt4"
										class="form-control mandColorClass datepicker dateValidation "
										value="" readonly="" data-rule-required="true" maxLength="10"  disabled="${command.saveFlag eq 'V' ? true:false }"/>
									<label class="input-group-addon" for="csFromdt4"><i
										class="fa fa-calendar"></i><span class="hide"> <spring:message
												code="water.objection.prati" text="icon" /></span><input
										type="hidden" id=csFromdt4></label>
								</div>
					     </div>	
							<div class="col-sm-1" style="margin-left: -17px;"><spring:message
													code="noticeFor3.1D1.info.text10" text="" ></spring:message></div>
									

							<div style="margin-left: -29px;width:26%" class="col-sm-2">
								<div class="input-group">
									<form:input path="hearingNotice.hearingDate1" id="csFromdt5"
										class="form-control mandColorClass datepicker dateValidation "
										data-rule-required="true" maxLength="10"  disabled="${command.saveFlag eq 'V' ? true:false }"/>
									<label class="input-group-addon" for="csFromdt5"><i
										class="fa fa-calendar"></i><span class="hide"> <spring:message
												code="water.objection.prati" text="icon" /></span><input
										type="hidden" id=csFromdt5></label>
								</div>
								
							</div>
							
													
					<spring:message code="noticeFor3.1D1.info.text11" text="" ></spring:message></div></br>						
													
					<p style="margin-top: 12px;"><spring:message
													code="noticeFor3.1D1.info.text12" text="" ></spring:message>
													<form:input name="" type="text" 
					path="noticeDTO.newMeterSize" id="meterSizeInput" value=""  disabled="${command.saveFlag eq 'V' ? true:false }"></form:input><spring:message
													code="noticeFor3.1D1.info.text13" text="" ></spring:message>
													</p></br>
					<p><spring:message		code="noticeFor3.1D1.info.text14" text="" ></spring:message>
				<form:input name="" style="width:5%;background-color: #eee;"  type="text" path="csmrInfoDTO.csGisRef" id="meterSize" value="" disabled="true"></form:input>
					<spring:message		code="noticeFor3.1D1.info.text15" text="" ></spring:message></p></br>
													
					</div>
					</div> 								
						 <div  class="form-group">
						 <div class="col-sm-1"></div>
					 <div class="col-sm-11">							
					<p><spring:message
													code="noticeFor3.1D1.info.text16" text="" ></spring:message></p></br>
													
													
						</div>
					</div> 	 	
						<div  class="form-group">
						 <div class="col-sm-1"></div>
					 <div class="col-sm-11">							
					<p><spring:message
													code="noticeFor3.1D1.info.text17" text="" ></spring:message></p>
													
													
						<p><spring:message
													code="noticeFor3.1D1.info.text18" text="" ></spring:message></p></br></br>
					</div>
					</div> 
					
					<%-- <div  class="form-group">
						 <div class="col-sm-8"></div>
					 <div class="col-sm-4">	
					 <p><spring:message	code="noticeFor3.1D1.info.text19" text="" ></spring:message></p></br>
													
					<p><spring:message	code="noticeFor3.1D1.info.text20" text="" ></spring:message>
					<form:input path="csmrInfoDTO.locName"  name="" type="text"  id="wardName" value="" disabled="true"></form:input>
						</p></br>
						</div>
					 </div> --%>
					 
					 
					 <div  class="form-group">
					<div class="col-sm-7"></div>
					 <div class="col-sm-5">	
					 <p><spring:message	code="noticeFor3.1D1.info.text19" text="" ></spring:message></p>							
					<p><spring:message	code="noticeFor3.1D1.info.text20" text="" ></spring:message>
					<form:input style='background-color: #eee;' path="csmrInfoDTO.locName"  name="" type="text"  id="wardName" value="" disabled="true"></form:input>
						</p></br>
					</div>
				 </div>
					 
					</div>
					
					<div class="text-center margin-top-10 margin-bottom-0">
					<c:if test="${command.saveFlag ne 'V'}">
					<button type="button" class="btn btn-success" title="Submit" onclick="printNoticeForThreePointOneDeeTwoEXMForm(this)" id="submitBtn">
						<i class="fa fa-sign-out padding-right-5" aria-hidden="true"></i>
						<spring:message code="" text="Print Notice"></spring:message>
					</button>
					</c:if>
					<c:if test="${command.reminderFlag eq 'R'}">
					<button type="button" class="btn btn-success" title="Submit" onclick="printNoticeForThreePointOneDeeTwoEXMForm(this)" id="submitBtn">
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
				<div class="text-center padding-top-10">
					 <p style="color: Red"><spring:message code="Water.Noties.ChangeInOwnerShip.Label" text=""></spring:message></p>
			        <P style="color: Red" ><spring:message code="" text="After clicking in print button.Please use 'ctrl+p' for print."></spring:message></P>
					 </div>
					 </c:if>
					 <c:if test="${command.reminderFlag eq 'R'}">
				<div class="text-center padding-top-10">
					 <p style="color: Red"><spring:message code="Water.Noties.ChangeInOwnerShip.Label" text=""></spring:message></p>
			        <P style="color: Red" ><spring:message code="" text="After clicking in print button.Please use 'ctrl+p' for print."></spring:message></P>
					 </div>
					 </c:if>
					</form:form>
	</div>
</div>
</div>
