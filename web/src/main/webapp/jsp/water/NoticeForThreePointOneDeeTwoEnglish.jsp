<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/water/hearingNotice.js"></script>


<script type="text/javascript">

</script>
<div class="content-page">
<div class="content">
	<div class="widget">
		<div class="widget-header">
		
			<h2>
				<spring:message code="" text="Notice to consumer to make available the Meter for reading - NAT/NAP(English)" />
			</h2>
			</div>
		<form:form action="Notices.html"  class="form-horizontal"  name="" id="NoticeForThreePointOneDeeDTwoReportId">
				
				<jsp:include page="/jsp/tiles/validationerror.jsp" />

				<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv"></div>
				
                    <form:hidden path="" id="saveFlag" value="${command.saveFlag}"/>
					<form:hidden path="" id="reminderFlag" value="${command.reminderFlag}"/>
					<form:hidden path="" id="reminderBlockFlag" value="${command.reminderBlockFlag}"/>
				<%-- <div class="form-group">
											<label class="col-sm-2 control-label required-control"><spring:message
													code="water.ConnectionNo"></spring:message></label>
											<div class="col-sm-4">
						<form:input path="connectionNo"	type="text" class="form-control" id="connectionNo"	maxlength="10"></form:input>
												
											</div>
											<label class="col-sm-1 control-label required-control"><spring:message text="Bill Number" code=""></spring:message></label>
				<div class="col-sm-4">
					<form:input path="billNumber"	type="text" class="form-control" id="billNumber"	maxlength="500"></form:input>
				</div>
										
			   </div> --%>
					      
					      <%--   <div class="text-center padding-10">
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
				<p><spring:message	code="NoticeFor3.1D2.officeAddress.text4" text="" ></spring:message>
						<form:input style='background-color: #eee;' path="hearingNotice.wardEmailId"  name="" type="text"  id="wardEmail" value="" disabled="true"></form:input>
						</p></br>
				<p><spring:message	code="NoticeFor3.1D2.officeAddress.text5" text="" ></spring:message>
			<form:input style='background-color: #eee;' path="hearingNotice.wardContactNO"  name="" type="text"  id="wardPhoneNumber" value="" disabled="true"></form:input>
					</p>							
					</div>
					</div>
					
					<div  class="form-group">
					<div class="col-sm-4" style="text-align:left;"> <spring:message	code="NoticeFor3.1D2.to.text1" text="" ></spring:message>
					<p><textarea id=csName  style='font-size: 14px;background-color: #eee;' readonly='true' rows="2" cols="50">${command.hearingNotice.csmrName}</textarea>
					<%-- <form:input path="csName"  name="" type="text"  id="csName" value="${command.csName}" disabled="true"></form:input> --%></p></br>											
				<textarea id="address1"  style='font-size: 14px;background-color: #eee;' readonly='true' rows="4" cols="50">${command.hearingNotice.apmAddress}</textarea>							
					</div>
					<div class=" col-sm-8"></div>
					</div></br>
					
					<div  class="form-group">
					<div class="col-sm-5" style="text-align:right;">
					<spring:message		code="NoticeFor3.1D2.sub.text1" text="" ></spring:message>
					</div>						
					<div class="col-sm-7" style="text-align:center;">
					<p><form:input style="width: 8%;margin-left: -173px;background-color: #eee;"  path="csmrInfoDTO.meterNo"  name="" type="text"  id="meterNo" value="" disabled="true"></form:input>
					<%-- <textarea id="address"  style='font-size: 14px;' readonly='true' rows="2" cols="50">${command.meterNo}</textarea> --%>
					<spring:message		code="NoticeFor3.1D2.sub.text2" text="" ></spring:message>
					<form:input  style="width: 16%;background-color: #eee;" path="csmrInfoDTO.csCcn"  name="" type="text"  id="connectionNo" value="" disabled="true"></form:input>
					<%-- <textarea id="address"  style='font-size: 14px;' readonly='true' rows="2" cols="50">${command.connectionNo}</textarea> --%>
					<spring:message		code="NoticeFor3.1D2.sub.text3" text="" ></spring:message></p>
					</div>
					</div>
					
					<div  class="form-group">
					<div class="col-sm-3" style="text-align:center;"></div>
					<div class="col-sm-9" style="text-align:left;margin-left: -52px;">
					<spring:message		code="NoticeFor3.1D2.ref.text1" text="" ></spring:message>
					</div>						
					</div>
					
					
												
					<div class="form-group">
					<c:if test="${command.reminderFlag eq 'R'}">
					<div class="col-sm-3" style="text-align:center;"></div>
					<div class="col-sm-9" style="text-align:left;margin-left: -52px;">
					
					<spring:message	code="water.Noties.Reminder" text="" ></spring:message>
					<form:input style="width: 30%;margin-left: 7px;" path="reminder1" name="" type="text" 
					 id="reminder1" value=""  readonly="true"></form:input>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
					 <form:checkbox path="conditionNo8" value="Y/8" id="condNo10" />
					 
					</div>	
					</c:if>
					 <c:if test="${command.reminderFlag eq 'Y'}">
					<div class="col-sm-9" style="text-align:left;margin-left: 1px;">
					
					<label><spring:message	code="water.Noties.Reminder_Reg" text="" ></spring:message></label>
					<form:input style="width: 30%;margin-left: 7px;" path="reminder1" name="" type="text" 
					 id="reminder1" value=""   readonly="true"></form:input>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
					 
					<form:checkbox path="conditionNo8" value="Y/8" id="condNo10" />
						
					</div>	
					 </c:if>
					</div>	
					
					<div class="form-group">
					
					<div class="col-sm-2"  style="text-align:right;"><spring:message
													code="NoticeFor3.1D2.sir.text1" text="" ></spring:message></br>
												
					</div>
					<div class="col-sm-10"></div>
					</div>
					
					 <div class="form-group">
					<div class="col-sm-1"></div>
					<div class="col-sm-11">
					
					<spring:message	code="NoticeFor3.1D2.info.text1" text="" ></spring:message>
					<form:input style="width: 5%;background-color: #eee;" path="csmrInfoDTO.csGisRef" name="" type="text" 
					 id="meterSize" value="" disabled="true"></form:input>
					 <spring:message	code="NoticeFor3.1D2.info.text2" text="" ></spring:message>
					 <form:input style="width: 12%;background-color: #eee;"  path="csmrInfoDTO.csCcn" name="" type="text" 
					 id="connectionNo" value="" disabled="true"></form:input>
					  <spring:message	code="NoticeFor3.1D2.info.text3" text="" ></spring:message>
					  <p style="margin-top: 12px;">
					  <form:input style="width: 5%;background-color: #eee;"  path="csmrInfoDTO.csCodDwzId2" name="" type="text" 
					 id="binder" value="" disabled="true"></form:input>
					 <form:input style="width: 5%;background-color: #eee;"  path="csmrInfoDTO.csCodDwzId3" name="" type="text" 
					 id="folio" value="" disabled="true"></form:input>
					 <spring:message	code="NoticeFor3.1D2.info.text4" text="" ></spring:message>
					 <form:input style="width: 5%;background-color: #eee;" path="csmrInfoDTO.meterNo" name="" type="text" 
					 id="meterNo" value="" disabled="true"></form:input>
					  <spring:message	code="NoticeFor3.1D2.info.text5" text="" ></spring:message>
					  <form:input style="background-color: #eee;" path="csmrInfoDTO.mmMake" name="" type="text" 
					 id="mmMaker" value="" disabled="true"></form:input>
					 <spring:message	code="NoticeFor3.1D2.info.text6" text="" ></spring:message>
					 </p>
					<p style="margin-top: 12px;">
					<div class="col-sm-4" style="margin-left: -15px;" ><spring:message
													code="NoticeFor3.1D2.info.text12" text="" ></spring:message></div>
					
					 <div  style="margin-left: -74px;width: 14%;"  class="col-sm-2">
								<div class="input-group">
									<form:input path="hearingNotice.hearingDate12" id="csFromdt3"
										class="form-control mandColorClass datepicker dateValidation "
										data-rule-required="true" maxLength="10" disabled="${command.saveFlag eq 'V' ? true:false }"/>
									<label class="input-group-addon" for="csFromdt3"><i
										class="fa fa-calendar"></i><span class="hide"> <spring:message
												code="water.objection.prati" text="icon" /></span><input
										type="hidden" id=csFromdt3></label>
								</div>
							</div>
				    <div class="col-sm-3" style="margin-left: -22px;"><spring:message	code="NoticeFor3.1D2.info.text7" text="" ></spring:message></div>
					  
					
					    <div class="col-sm-2" style="margin-left: -95px;">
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
							<div class="col-sm-2"  style="margin-left: -26px;width: 30%;"><spring:message	code="NoticeFor3.1D2.info.text8" text="" ></spring:message></div>
					 </p>
					<p>
					<div class="col-sm-7" style="margin-left: -15px;margin-top: 10px;"><spring:message	code="NoticeFor3.1D2.info.text13" text="" ></spring:message></div>
					</p>
					 
					 
					
					 </div>
					 </div>
					 
					 <!-- check box start  -->
					 <div  class="form-group">
					 <div class="col-sm-2" style="text-align:right;"><spring:message	code="" text="a)" ></spring:message></div>
					 <div class="col-sm-4"  style="text-align:left;">
					<spring:message	code="NoticeFor3.1D2.checkbox.a" text="" ></spring:message>
							</div>
							<div class="col-sm-6"  style="text-align:center;">
								<form:checkbox path="conditionNo1" value="Y/1" id="condNo1" disabled="${command.saveFlag eq 'V' ? true:false }"/>
						</div>
                           </div>
                           
                            <div  class="form-group">
					 <div class="col-sm-2" style="text-align:right;"><spring:message	code="" text="b)" ></spring:message></div>
					 <div class="col-sm-4"  style="text-align:left;">
					<spring:message	code="NoticeFor3.1D2.checkbox.b" text="" ></spring:message>
							</div>
							<div class="col-sm-6"  style="text-align:center;">
								<form:checkbox path="conditionNo2" value="Y/2" id="condNo2" disabled="${command.saveFlag eq 'V' ? true:false }" />
						</div>
                        </div>
                        
                         <div  class="form-group">
					 <div class="col-sm-2" style="text-align:right;"><spring:message	code="" text="c)" ></spring:message></div>
					 <div class="col-sm-4"  style="text-align:left;">
					<spring:message	code="NoticeFor3.1D2.checkbox.c" text="" ></spring:message>
							</div>
							<div class="col-sm-6"  style="text-align:center;">
								<form:checkbox path="conditionNo3" value="Y/3" id="condNo3" disabled="${command.saveFlag eq 'V' ? true:false }" />
						</div>
                        </div>
                        
                         <div  class="form-group">
					 <div class="col-sm-2" style="text-align:right;"><spring:message	code="" text="d)" ></spring:message></div>
					 <div class="col-sm-4"  style="text-align:left;">
					<spring:message	code="NoticeFor3.1D2.checkbox.d" text="" ></spring:message>
							</div>
							<div class="col-sm-6"  style="text-align:center;">
								<form:checkbox path="conditionNo4" value="Y/4" id="condNo4" disabled="${command.saveFlag eq 'V' ? true:false }" />
						</div>
                        </div>
                        
                          <div  class="form-group">
					 <div class="col-sm-2" style="text-align:right;"><spring:message	code="" text="e)" ></spring:message></div>
					 <div class="col-sm-4"  style="text-align:left;">
					<spring:message	code="NoticeFor3.1D2.checkbox.e" text="" ></spring:message>
							</div>
							<div class="col-sm-6"  style="text-align:center;">
								<form:checkbox path="conditionNo5" value="Y/5" id="condNo5" disabled="${command.saveFlag eq 'V' ? true:false }"/>
						</div>
                        </div>
                        
                         <div  class="form-group">
					 <div class="col-sm-2" style="text-align:right;"><spring:message	code="" text="f)" ></spring:message></div>
					 <div class="col-sm-4"  style="text-align:left;">
					<spring:message	code="NoticeFor3.1D2.checkbox.f" text="" ></spring:message>
							</div>
							<div class="col-sm-6"  style="text-align:center;">
								<form:checkbox path="conditionNo6" value="Y/6" id="condNo6" disabled="${command.saveFlag eq 'V' ? true:false }"/>
						</div>
                        </div>
                        
                         <div  class="form-group">
					  <div class="col-sm-2" style="text-align:right;"><spring:message	code="" text="g)" ></spring:message></div>
					 <div class="col-sm-4"  style="text-align:left;">
					 
					<form:input name="" type="text" class="form-control" path="noticeDTO.remark" id="conditionValue7" maxlength="100" disabled="${command.saveFlag eq 'V' ? true:false }"></form:input>
							</div>
							<div class="col-sm-6"  style="text-align:center;">
								<form:checkbox path="conditionNo7" value="Y/7" id="condNo7" disabled="${command.saveFlag eq 'V' ? true:false }"/>
						</div>
                        </div>
                        
                         <div  class="form-group">
					 <div class="col-sm-2" style="text-align:right;"><spring:message	code="" text="h)" ></spring:message></div>
					 <div class="col-sm-4"  style="text-align:left;">
					 
					<form:input name="" type="text" class="form-control" path="noticeDTO.remark2" id="conditionValue8" maxlength="100" disabled="${command.saveFlag eq 'V' ? true:false }"></form:input>
							</div>
							<div class="col-sm-6"  style="text-align:center;">
								<form:checkbox path="conditionNo8" value="Y/8" id="condNo8" disabled="${command.saveFlag eq 'V' ? true:false }"/>
						</div>
                        </div>
						<!-- check box end  -->							
								
					<div  class="form-group">
					 <div class="col-sm-1"></div>
					 <div class="col-sm-11">							
					<p><spring:message	code="NoticeFor3.1D2.info.text9" text="" ></spring:message></p></br>
                     						
						</div>
					</div> 	
					
					<div  class="form-group">
					 <div class="col-sm-1"></div>
					 <div class="col-sm-11">							
					<p><spring:message	code="NoticeFor3.1D2.info.text10" text="" ></spring:message></p></br>
                     						
						</div>
					</div> 
					
					<div  class="form-group">
					 <div class="col-sm-1"></div>
					 <div class="col-sm-11">							
					<p><spring:message	code="NoticeFor3.1D2.info.text11" text="" ></spring:message></p></br>
                     							
						</div>
					</div> 	
					
					
					<div  class="form-group">
					<div class="col-sm-7"></div>
					 <div class="col-sm-5">	
					 <p><spring:message	code="noticeFor3.1D1.info.text19" text="" ></spring:message></p>							
					<p><spring:message	code="noticeFor3.1D1.info.text20" text="" ></spring:message>
					<form:input style="background-color: #eee;" path="csmrInfoDTO.locName"  name="" type="text"  id="wardName" value="" disabled="true"></form:input>
						</p></br>
					</div>
				 </div>
					 
					 
										
					 </div>   
					 
					 <div class="text-center margin-top-10 margin-bottom-0">
					 <c:if test="${command.saveFlag ne 'V'}">
					<button type="button" class="btn btn-success" title="Submit" onclick="printNoticeForThreePointOneDeeTwoEnglishForm(this)" id="submitBtn">
						<i class="fa fa-sign-out padding-right-5" aria-hidden="true"></i>
						<spring:message code="" text="Print Notice"></spring:message>
					</button>
					</c:if>
					 <c:if test="${command.reminderFlag eq 'R'}">
					<button type="button" class="btn btn-success" title="Submit" onclick="printNoticeForThreePointOneDeeTwoEnglishForm(this)" id="submitBtn">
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
		