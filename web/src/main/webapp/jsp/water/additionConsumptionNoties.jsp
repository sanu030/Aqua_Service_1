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
				<spring:message code="" text="ADDITONAL CONSUMPTION LETTER" />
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
						
						<div class="form-group">
						 <div class="text-center padding-top-10">
					     <b><div style="text-align:center;"><spring:message code="Water.Noties.Addtional.Consumption.Label24" text=""/></div></b>
					     <div style="text-align:center;"><spring:message code="Water.Noties.Addtional.Consumption.Label25" text=""/></div></br></br>
					      </div>
							<div class="col-sm-8"></div>
							<label style="font-size: 0.870em;" class="col-sm-3" for="prati"><spring:message
									code="Water.Noties.Addtional.Consumption.Label1" /></label>

						   </div>
						   <div class="form-group">
						   <div class="col-sm-8"></div>
							<label style="font-size: 0.870em;width: 10%;" class="col-sm-2" for="prati"><spring:message
									code="Water.Noties.Addtional.Consumption.Label2" /></label>
									<div style="margin-left: -40px;width: 18%;" class="col-sm-1">
								<form:input type="text" class="form-control" path="csmrInfoDTO.locName"
									id="csmrName" readonly="true"></form:input>
							</div>
						<p style="font-size: 0.870em;margin-left: -28px;" class="col-sm-1 " for="data4"><spring:message
									code="Water.Noties.Addtional.Consumption.Label3" /></p>

						   </div>
						   
				  <div class="form-group">
					  <div class="col-sm-8"></div>
					  <div class="col-sm-4">    
					   <textarea id="wardAddress1"  style='font-size: 14px;background-color: #eee;' readonly='true' rows="4" cols="50">${command.hearingNotice.wardAddress}</textarea>
						</div>
					</div>
					
					<div class="form-group">
							<label class="col-sm-1" for="prati"><spring:message
									code="Water.Noties.Addtional.Consumption.Label4" /></label>

						</div>
						
							<div  class="form-group">
					 <div class="col-sm-4" style="text-align:left;"> 
					
					<p><textarea id="csName"  style='font-size: 14px;background-color: #eee;' readonly='true' rows="2" cols="50">${command.hearingNotice.csmrName}</textarea></p></br>
					
				    <textarea id="address1"  style='font-size: 14px;background-color: #eee;' readonly='true' rows="4" cols="50" >${command.hearingNotice.apmAddress}</textarea>							
													</div>
					
					<div class=" col-sm-8"></div>
					</div>
						<div class="col-sm-1"></div>
						<div class="form-group">
							<p style="font-size: 0.870em;" class="col-sm-3 " ><spring:message
									code="Water.Noties.Addtional.Consumption.Label5" /></p>
									<div style="margin-left: -133px;width:12%" class="col-sm-2">
								   <form:input  type="text" class="form-control" path="csmrInfoDTO.csCcn"
									id="ccNo1" readonly="true"></form:input>
							        </div>
									
									</div>
									
                          
                            <div class="form-group">
                            <p  style="font-size: 0.870em;margin-left: 136px;" class="col-sm-2 control-label" for="ccnNo"><spring:message
									code="Water.Noties.Addtional.Consumption.Label6" /></p>
								
							<div style="margin-left: -97px;width:12%" class="col-sm-2">
								<form:input  type="text" class="form-control" path="csmrInfoDTO.csCcn"
									id="ccNo1" readonly="true"></form:input>
							</div>
							</div>
							<div style="margin-left: -86px;" class="col-sm-2"></div>
							<div class="form-group">
							 <p style="font-size: 0.870em;"  class="col-sm-2 control-label" for="ccnNo"><spring:message
									code="Water.Noties.Addtional.Consumption.Label7" /></p>
									
									<div  style="margin-left: -130px;width: 6%;" class="col-sm-1">
								<form:input type="text" class="form-control" path="csmrInfoDTO.csCodDwzId2"
									id="csmrName" readonly="true"></form:input>
							</div>
							 <label  style="margin-left: -74px;width :2%"  class="col-sm-1 " for="ccnNo"><spring:message
									code="Water.Noties.Addtional.Consumption.Label22" /></label>
							
							
							<div style="margin-left: -68px;width: 6%;" class="col-sm-1">
								<form:input type="text" class="form-control" path="csmrInfoDTO.csCodDwzId3"
									id="csmrName" readonly="true"></form:input>
							</div>
							</div>
							
					<div class="form-group">
					<c:if test="${command.reminderFlag eq 'R'}">
					<div class="col-sm-2" style="text-align:center;"></div>
					<div class="col-sm-9" style="text-align:left;margin-left: -95px;">
					
					<label><spring:message	code="water.Noties.Reminder" text="" ></spring:message></label>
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
							<p style="font-size: 0.870em;" class="col-sm-2 " for="data2"><spring:message
									code="Water.Noties.Addtional.Consumption.Label8" /></p>

						</div>
						<div class="form-group">
						<div style="width: 5%;" class="col-sm-1"></div>
							<p style="font-size: 0.870em;" class="col-sm-4 " for="data3"><spring:message
									code="Water.Noties.Addtional.Consumption.Label9" /></p>
                            
                            
						    <div  style="margin-left: -37px;width: 6%;" class="col-sm-1">
								<form:input type="text" class="form-control" path="csmrInfoDTO.csGisRef"
									id="csmrName" readonly="true"></form:input>
							</div>
							<p style="font-size: 0.870em;width:2%;margin-left: -28px;" class="col-sm-1" for="data4"><spring:message
									code="Water.Noties.Addtional.Consumption.Label10" text="" /></p>
							
							<p style="font-size: 0.870em;margin-left: -4px;width: 16%;" class="col-sm-3" for="data4"><spring:message
									code="Water.Noties.Addtional.Consumption.Label11" /></p>
									
									<div  style="margin-left: -29px; width: 11%;" class="col-sm-1">
								<form:input  type="text" class="form-control" path="csmrInfoDTO.csCcn"
									id="ccNo1" readonly="true"></form:input>
							</div>
							
							<p style="font-size: 0.870em;margin-left: -26px;" class="col-sm-1" for="data4"><spring:message
									code="Water.Noties.Addtional.Consumption.Label12" /></p>
							<div style="margin-left: -54px;" class="col-sm-1">
								<form:input  type="text" class="form-control" path="csmrInfoDTO.meterNo"
									id="ccNo1" readonly="true"></form:input>
							</div>		
								<p style="font-size: 0.870em;margin-left: -28px;" class="col-sm-1" for="data4"><spring:message
									code="Water.Noties.Addtional.Consumption.Label23" /></p>
							<div style="margin-left: -76px;" class="col-sm-1">
								<form:input  type="text" class="form-control" path="csmrInfoDTO.mmMake"
									id="meterMake" readonly="true" ></form:input>
							</div>
							
                           
						</div>
					   <div class="form-group">
							<p  style="font-size: 0.870em;width: 27%;" class="col-sm-4 " for="data4"><spring:message
									code="Water.Noties.Addtional.Consumption.Label13" /></p>
							<div style="margin-left: -33px;width: 13%;" class="col-sm-1">
								<form:input  type="text" class="form-control" path="noticeDTO.existingMeterCondition"
									id="meterCondition" disabled="${command.saveFlag eq 'V' ? true:false }"></form:input>
							</div>
							<p  style="font-size: 0.870em;margin-left: -27px;width: 62%;" class="col-sm-7" for="data4"><spring:message
									code="Water.Noties.Addtional.Consumption.Label14" /></p>
						</div>
						
						<div class="form-group">
						<p  style="font-size: 0.870em;" class="col-sm-12" for="data4"><spring:message
									code="Water.Noties.Addtional.Consumption.Label15" /></p>
						 <%-- <p style="font-size: 0.870em;" class="col-sm-11" for="data4"><spring:message
									code="Water.Noties.Addtional.Consumption.Label16" /></p> --%>
						</div>
						<div class="form-group">
						
						 <p style="font-size: 0.870em;" class="col-sm-12" for="data4"><spring:message
									code="Water.Noties.Addtional.Consumption.Label17" /></p>
						</div>
						
						
						<div class="form-group">
						
						 <p  style="font-size: 0.870em;" class="col-sm-11" for="data4"><spring:message
									code="Water.Noties.Addtional.Consumption.Label18" /></p>
						</div>
						
						
						
						<div class="form-group">
                       <div class="col-sm-9"></div>
                       <p style="font-size: 0.870em;" class="col-sm-3" for="data4"><spring:message
									code="Water.Noties.Addtional.Consumption.Label19" /></p>
                       
                       </div>
                       <div class="form-group">
                       <div class="col-sm-7"></div>
                       
                       <p style="font-size: 0.870em;width: 17%;" class="col-sm-3" for="data4"><spring:message
									code="Water.Noties.Addtional.Consumption.Label20" /></p>
							 <div style="margin-left: -40px;width: 18%;" class="col-sm-1">
								<form:input type="text" class="form-control" path="csmrInfoDTO.locName"
									id="csmrName" readonly="true"></form:input>
							</div>		
						<label style="font-size: 0.870em; margin-left: -26px;" class="col-sm-1" for="data4"><spring:message
									code="Water.Noties.Addtional.Consumption.Label21" /></label>			
                       
                       </div>
						
				 </div>
				</div>
				
			
				<div class="text-center padding-top-10">
				<c:if test="${command.saveFlag ne 'V'}">
				<button type="button" class="btn btn-success"
					onclick="printAdditionalConsumption(this);">Print</button>
					</c:if>
					<c:if test="${command.reminderFlag eq 'R'}">
				<button type="button" class="btn btn-success"
					onclick="printAdditionalConsumption(this);">Print</button>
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
	
</div>
</div>
