<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/file-upload.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/water/hearingNotice.js"></script>

<link href="assets/libs/jquery-datatables/css/dataTables.bootstrap.css"
	rel="stylesheet" type="text/css" />
<script src="assets/libs/jquery-datatables/js/jquery.dataTables.min.js"></script>
<script src="assets/libs/jquery-datatables/js/dataTables.bootstrap.js"></script>


  

<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>
				<spring:message code="" text="METER STOP 40 & ABOVE NOTIES" />
			</h2>
			<div class="additional-btn">
				<a href="#" data-toggle="tooltip" data-original-title="Help"><strong
					class="fa fa-question-circle fa-lg"></strong><span class="hide"><spring:message
							code="water.Help" /></span></a>
			</div>
		</div>
		<div class="widget-content padding">
			<div class="mand-label clearfix">
				<span><spring:message code="water.fieldwith" /><i
					class="text-red-1">*</i> <spring:message code="water.ismandtry" />
				</span>
			</div>
			<form:form action="Notices.html" class="form-horizontal form"
				name="meterStop40Notice" id="meterStop40Notice">
				<jsp:include page="/jsp/tiles/validationerror.jsp" />
				<div
					class="warning-div error-div alert alert-danger alert-dismissible"
					id="errorDiv"></div>
			<%-- 	<div class="form-group"> 
					<label class="col-sm-2 control-label"><spring:message
							code="" text="Connection No"/></label>
					<div class="col-sm-4">
						<form:input path="hearingNotice.objectionNo" id="objectionNo"
							type="text" class="form-control" />
					</div>
					<label class="col-sm-2 control-label required-control"><spring:message code="report.reportType" text="Report Type"/></label>
                       
                       <div class="col-sm-4">
                         <form:select path="" class="form-control mandColorClass" label="Select" id="reportType" onChange="showCategory()">
                           <form:option value=""> <spring:message code="water.select" text="Select"/> </form:option>
                            <form:option value="OutstandingBillNo"><spring:message code="" text="Notice to consumer to make available the Meter for reading - NAT/NAP"/></form:option>
                            <form:option value="OutstandiongBillAmount"><spring:message code="" text="Notice for removing old & fixing new meter due to meter stop -Meter size 15 - 25 mm"/></form:option>
                         </form:select>
                       </div>

				</div> --%>
			<%-- 	<div class="form-group">
					<div class="text-center padding-bottom-10">


						<button type="button" id="search" class="btn btn-info"
							onclick="searchHearingNoticeData(this)">
							<i class="fa fa-search"></i>
							<spring:message code="water.plumber.search" />
						</button>
						<button type="reset" class="btn btn-warning"
							onclick="return resetData(this);" title="Reset">
							<i class="fa fa-undo padding-right-5" aria-hidden="true"></i>Reset
						</button>
					</div>

				</div> --%>
			</form:form>
		</div>

		 <div id="selectPlHide">
			<form:form action="Notices.html" method="post"
				class="form-horizontal" name="NoticeReport" id="NoticeReport">
				<!-- <div class="panel-group accordion-toggle" id="accordion_single_collapse"> -->

				<form:hidden path="hideorshowflag" id="hideorshowflag"
					class="form-control" />
					<form:hidden path="" id="saveFlag" value="${command.saveFlag}"/>
					<form:hidden path="" id="reminderFlag" value="${command.reminderFlag}"/>
					<form:hidden path="" id="reminderBlockFlag" value="${command.reminderBlockFlag}"/>
				<div class="accordion-toggle">
					<%-- <h4 class="margin-top-0 margin-bottom-10 panel-title">
						<a data-toggle="collapse" href="#Applicant"><spring:message
								code="applicantinfo.label.header" /></a>
					</h4> --%>
					<div class="panel-collapse collapse in" id="Applicant">
							<%-- <div class="form-group">
							<label class="col-sm-3" for="prati"><spring:message
									code="Water.Noties.Label1" /></label>

						   </div>
						   <div class="form-group">
							<label class="col-sm-2" for="prati"><spring:message
									code="Water.Noties.Label2" /></label>
									<div class="col-sm-1">
								<form:input type="text" class="form-control" path="csmrInfoDTO.locName"
									id="csmrName" readonly="true"></form:input>
							</div>		
						<label class="col-sm-4 " for="data4"><spring:message
									code="Water.Noties.Footer.Label3" /></label>

						   </div>

						<div class="form-group">
							<!-- <label class="col-sm-1"></label> -->
							<div class="col-sm-8">
								<form:input type="text" class="form-control" path="hearingNotice.wardAddress"
									id="csmrName" readonly="true"></form:input>
							</div>
							

						</div> --%>
						 <div class="text-center padding-top-10">
					<b><div style="text-align:center;"><spring:message code="Water.Noties.Nat.Nap.header.label1" text=""/></div></b>
					<div style="text-align:center;"><spring:message code="Water.Noties.meterstop.header.label" text=""/></div></br></br>
					 </div>
						
						<%-- <div class="form-group">
							<div class="col-sm-8"></div>
							<label class="col-sm-3" for="prati"><spring:message
									code="Water.Noties.Label1" /></label>

						   </div> --%>
						   <div class="form-group">
						   <div class="col-sm-7"></div>
							<label  style="width:13%" class="col-sm-2" for="prati"><spring:message
									code="Water.Noties.Label2" /></label>
									<div  style="margin-left: -31px;width: 18%;"  class="col-sm-1">
								<form:input type="text" class="form-control" path="csmrInfoDTO.locName"
									id="csmrName" readonly="true"></form:input>
							</div>		
						<label  style="margin-left: -27px;width:12%" class="col-sm-1 " for="data4"><spring:message
									code="Water.Noties.Footer.Label3" /></label>

						   </div>
						   
				  <div class="form-group">
					  <div class="col-sm-7"></div>
					  <div class="col-sm-4">    
					   <textarea id="wardAddress1"  style='font-size: 14px;background-color: #eee;' readonly='true' rows="4" cols="50">${command.hearingNotice.wardAddress}</textarea>
						</div>
					</div>
						
						<div  class="form-group">
					 <div class="col-sm-5" style="text-align:left;"> <spring:message
													code="water.objection.prati" text="" ></spring:message>
					<%-- <div class="col-sm-4" style="text-align:left;"> <spring:message
													code="Water.Noties.MeterStop.Slum.Label1" text="" ></spring:message>  --%>
					
					<p><div style="width: 20%;margin-left: -16px;" class="col-sm-3"><spring:message code="water.Noties.NoDuesCertificateOfWaterChargesBills.Label20" /></div><textarea id="csName"  style='font-size: 14px;background-color: #eee;margin-left: -16px;' readonly='true' rows="2" cols="50">${command.hearingNotice.csmrName}</textarea></p></br>
					
				    <textarea id="address1"  style='font-size: 14px;background-color: #eee;' readonly='true' rows="4" cols="50" >${command.hearingNotice.apmAddress}</textarea>							
													</div>
					
					<div class=" col-sm-8"></div>
					</div>
                          <div class="form-group">
							<label style="width:11%" class="col-sm-1 " ><spring:message
									code="Water.Noties.Subject.Label" /></label>
                            <div style="margin-left: -33px;width:10%" class="col-sm-2">
								<form:input  type="text" class="form-control" path="csmrInfoDTO.csCcn"
									id="ccNo1" readonly="true"></form:input>
							</div>
                            
                            <label style="margin-left: -25px;width: 17%" class="col-sm-1 control-label" for="ccnNo"><spring:message
									code="Water.Noties.MeterStop.Slum.Label2" /></label>
							<div style="margin-left: -32px;width: 8%;" class="col-sm-2">
								<form:input  type="text" class="form-control" path="csmrInfoDTO.meterNo"
									id="ccNo1" readonly="true"></form:input>
							</div>
							 <label style="margin-left: -27px;width:15%" class="col-sm-3 control-label" for="ccnNo"><spring:message
									code="Water.Noties.MeterStop.Slum.Label3" /></label>
							
					</div>
					 <div class="form-group">
					<c:if test="${command.reminderFlag eq 'R'}">
					<div class="col-sm-9" style="text-align:left;margin-left: 1px;">
					
					<label><spring:message	code="water.Noties.Reminder_Reg" text="" ></spring:message></label>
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
							<label class="col-sm-2 " for="data2"><spring:message
									code="water.objection.data2" /></label>

						</div>
						<div class="form-group">
						<div style="margin-left: -42px;" class="col-sm-1"> </div>
							<label style="width:34%" class="col-sm-6 " for="data3"><spring:message
									code="Water.Noties.MeterStop.Slum.Label4" /></label>
                            
                            
						    <div style="margin-left: -33px;width:10%" class="col-sm-2">
								<form:input type="text" class="form-control" path="csmrInfoDTO.csCcn"
									id="csmrName" readonly="true"></form:input>
							</div>
							<label style="margin-left: -26px;width:2%" class="col-sm-1" for="data4"><spring:message
									code="Water.Noties.MeterStop.Slum.Label5" text="" /></label>
									
									<div class="col-sm-1">
								<form:input type="text" class="form-control" path="csmrInfoDTO.csGisRef"
									id="csmrName" readonly="true"></form:input>
							</div>
						
							 <label style="margin-left: -20px;width: 16%;" class="col-sm-3" for="data4"><spring:message
									code="Water.Noties.MeterStop40.Label1" /></label>
							<div style="margin-left: -32px;width:12%" class="col-sm-2">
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
							<label style="margin-left: -27px;width: 20%;" class="col-sm-3" for="data4"><spring:message
									code="Water.Noties.MeterStop40.Label2" /></label>
						</div>
						
					 
						
					
							
						<div class="form-group">
						
						 <label class="col-sm-12 " for="data4"><spring:message
									code="Water.Noties.Body.MeterStop40.Label1" /></label>
						</div>	
						
						<div class="form-group">	
						<label style="width: 29%;" class="col-sm-4 " for="data4"><spring:message
									code="Water.Noties.Body.MeterStop40.Label2" /></label>
									
						<div style="margin-left: -36px;"  class="col-sm-1">
								<form:input type="text" class="form-control" path="noticeDTO.ddAmount"
									id="amount" disabled="${command.saveFlag eq 'V' ? true:false }"></form:input>
						</div>			
						<label style="margin-left: -25px;" class="col-sm-8 " for="data4"><spring:message
									code="Water.Noties.MeterStop40.Label4" /></label>			
						</div>	
						<div class="form-group">
						<label class="col-sm-11 " for="data4"><spring:message
									code="Water.Noties.MeterStop40.Label5" /></label>
						
						</div>	
						
						
						
						
                       <div class="form-group">
                        <div class="col-sm-9"></div>
                       <label class="col-sm-3 " for="data4"><spring:message
									code="Water.Noties.Footer.Label1" /></label>
                       
                       </div>
                       <div class="form-group">
                        <div class="col-sm-7"></div>
                       <label  style="width:13%" class="col-sm-2 " for="data4"><spring:message
									code="Water.Noties.Footer.Label2" /></label>
							 <div style="margin-left: -32px;width: 18%;" class="col-sm-1">
								<form:input type="text" class="form-control" path="csmrInfoDTO.locName"
									id="csmrName" readonly="true"></form:input>
							</div>		
						<label style="margin-left: -28px;" class="col-sm-1 " for="data4"><spring:message
									code="Water.Noties.Footer.Label3" /></label>			
                       
                       </div>
                 
					</div>
				</div>
				
			
				<div class="text-center padding-top-10">
				<c:if test="${command.saveFlag ne 'V'}">
				<button type="button" class="btn btn-success"
					onclick="printMeterNoties40Form(this);">Print</button>
					</c:if>
						<c:if test="${command.reminderFlag eq 'R'}">
				<button type="button" class="btn btn-success"
					onclick="printMeterNoties40Form(this);">Print</button>
					</c:if>
				<input type="button" class="btn btn-danger"
					onclick="window.location.href='AdminHome.html'" value="Cancel" />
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
	<%-- <div id="getLicense">
		<form:form action="HearingNotice.html" method="post"
			class="form-horizontal" name="plumrenewalAppr" id="plumrenewalAppr">





			<div class="text-center padding-top-10">
				<button type="button" class="btn btn-success"
					onclick="printHearingNotice(this);">Print</button>
				<input type="button" class="btn btn-danger"
					onclick="window.location.href='AdminHome.html'" value="Cancel" />
			</div>
		</form:form>
	</div> --%>
</div>
</div>
