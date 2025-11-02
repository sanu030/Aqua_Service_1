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
				<spring:message code="" text="Non Working Meter NAT/NAP" />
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
				name="frmNotices" id="frmNotices">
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
					<%--  <div class="form-group padding-top-10" style="text-align:center;">
						<tr style="text-align:center;" ><div style="text-align:center;"><spring:message code="noticeFor3.1D1.tital.text1" text=""/></div></br>
					 <div style="text-align:center;"><spring:message code="noticeFor3.1D1.tital.text2" text=""/></div></tr>
					 <tr style="text-align:center;" ><div style="text-align:center;"><spring:message code="noticeFor3.1D1.tital.text3" text=""/></div></tr>
					 </div>   --%>
					 
					 <div class="text-center padding-top-10">
					<b><div style="text-align:center;"><spring:message code="Water.Noties.Nat.Nap.header.label1" text=""/></div></b>
					<div style="text-align:center;"><spring:message code="Water.Noties.Nat.Nap.header.label2" text=""/></div></br></br>
					 </div>
					
							<div class="form-group">
							<div class="col-sm-7"></div>
							<label class="col-sm-3" for="prati"><spring:message
									code="Water.Noties.Label1" /></label>

						   </div>
						   <div class="form-group">
						   <div class="col-sm-7"></div>
							<label style="width:13%" class="col-sm-2" for="prati"><spring:message
									code="Water.Noties.Label2" /></label>
									<div style="margin-left: -31px;width: 18%;" class="col-sm-3">
								<form:input type="text" class="form-control" path="csmrInfoDTO.locName"
									id="csmrName" readonly="true"></form:input>
							</div>		
						<label  style="margin-left: -24px;width: 12%;" class="col-sm-1 " for="data4"><spring:message
									code="Water.Noties.Footer.Label3" /></label>

						   </div>

						
						
				   <div class="form-group">
					  <div class="col-sm-7"></div>
					  <div class="col-sm-4">    
					   <textarea id="wardAddress1"  style='font-size: 14px;background-color: #eee;' readonly='true' rows="4" cols="50">${command.hearingNotice.wardAddress}</textarea>
						</div>
					</div>
						
					<div  class="form-group">
					 <div class="col-sm-4" style="text-align:left;"> <spring:message
													code="water.objection.prati" text="" ></spring:message>
					<%-- <div class="col-sm-4" style="text-align:left;"> <spring:message
													code="Water.Noties.MeterStop.Slum.Label1" text="" ></spring:message>  --%>
					
					<p><textarea id="csName"  style='font-size: 14px;background-color: #eee;' readonly='true' rows="2" cols="50">${command.hearingNotice.csmrName}</textarea></p></br>
					
				    <textarea id="address1"  style='font-size: 14px;background-color: #eee;' readonly='true' rows="4" cols="50" >${command.hearingNotice.apmAddress}</textarea>							
													</div>
					
					<div class=" col-sm-8"></div>
					</div>
						
						

						

						<div class="form-group">
							<label style="width:11%" class="col-sm-1 " ><spring:message
									code="Water.Noties.Subject.Label" /></label>
                            <div class="col-sm-2" style="margin-left: -33px;width:11%">
								<form:input  type="text" class="form-control" path="csmrInfoDTO.csCcn"
									id="ccNo1" readonly="true"></form:input>
							</div>
                            
                            <label style="margin-left: -24px;width:10%"class="col-sm-2" for="ccnNo"><spring:message
									code="Water.Noties.Subject.label2" /></label>
							<div style="margin-left: -32px;width: 8%;"  class="col-sm-2">
								<form:input  type="text" class="form-control" path="csmrInfoDTO.meterNo"
									id="ccNo1" readonly="true"></form:input>
							</div>
							 <label style="margin-left: -27px;width:18%" class="col-sm-3" for="ccnNo"><spring:message
									code="Water.Noties.Subject.Label3" /></label>
							
					</div>
					
					<div class="form-group">
						<label style="width: 18%;" class="col-sm-3 " ><spring:message
									code="Water.Noties.Subject.Label4" /></label>
									
						<label class="col-sm-3 " ><spring:message code="Water.Noties.Subject.Label5" /></label>			
						
						</div>
						
				    <div class="form-group">
					<c:if test="${command.reminderFlag eq 'R'}">
					<div class="col-sm-9" style="text-align:left;margin-left: 1px;">
					
					<label><spring:message	code="water.Noties.Reminder_Reg" text="" ></spring:message></label>
					<form:input style="width: 30%;margin-left: 7px;" path="reminder1" name="" type="text" 
					 id="reminder1" value=""  readonly="true"></form:input>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
					 
					<form:checkbox path="conditionNo8" value="Y/8" id="condNo10" />
						
					</div>	
					 </c:if>
					 <c:if test="${command.reminderFlag eq 'Y'}">
					  <c:if test="${not empty command.reminder1}">
					  
					<div class="col-sm-9" style="text-align:left;margin-left: 1px;">
					
					<label><spring:message	code="water.Noties.Reminder_Reg" text="" ></spring:message></label>
					<form:input style="width: 30%;margin-left: 7px;" path="reminder1" name="" type="text" 
					 id="reminder1" value=""  readonly="true"></form:input>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
					 
					<form:checkbox path="conditionNo8" value="Y/8" id="condNo10" />
						
					</div>	
					 </c:if>
					 </c:if>
					
					</div>
				

					


						<div class="form-group">
							<label class="col-sm-2 " for="data2"><spring:message
									code="water.objection.data2" /></label>

						</div>
						<div class="form-group">
						<div style="margin-left: -25px;" class="col-sm-1"> </div>
							<label style="width:20%" class="col-sm-3 " for="data3"><spring:message
									code="Water.Noties.Body.Label" /></label>
                            
                            <div style="margin-left: -33px;width:6%" class="col-sm-1">
								<form:input type="text" class="form-control" path="csmrInfoDTO.csGisRef"
									id="csmrName" readonly="true"></form:input>
							</div>
							 <label  style="margin-left: -26px;width:3%" class="col-sm-1 " for="data4"><spring:message
									code="Water.Noties.Body.Label2" /></label>
							<div style="margin-left: -25px;width:6%" class="col-sm-1">
								<form:input type="text" class="form-control" path="csmrInfoDTO.csGisRef"
									id="csmrName" readonly="true"></form:input>
							</div>
							<label  style="margin-left: -25px;width: 11%" class="col-sm-1 " for="data4"><spring:message
									code="Water.Noties.Body.Label3" /></label>
									
							<label style="margin-left: -33px;width: 9%;" class="col-sm-2 " for="data4"><spring:message
									code="Water.Noties.Body.Label4" /></label> 
						    <div style="margin-left: -28px;width: 11%;" class="col-sm-2">
								<form:input type="text" class="form-control" path="csmrInfoDTO.csCcn"
									id="csmrName" readonly="true"></form:input>
							</div>
							<label style="margin-left: -20px;width:2%" class="col-sm-1" for="data4"><spring:message
									code="" text="," /></label>
									
							<div style="margin-left: -25px;width:6%" class="col-sm-1">
								<form:input type="text" class="form-control" path="csmrInfoDTO.csGisRef"
									id="csmrName" readonly="true"></form:input>
							</div>		
							<label  style="margin-left: -21px;width:33%" class="col-sm-3" for="data4"><spring:message
									code="Water.Noties.Body.Label12" /></label>
									
									
                           
						</div>
						<div class="form-group">
						
							 <label style="width:15%" class="col-sm-2" for="data4"><spring:message
									code="Water.Noties.Body.Label13" /></label>
							<div style="margin-left: -33px;width:11%" class="col-sm-2">
								<form:input type="text" class="form-control" path="csmrInfoDTO.csCcn"
									id="csmrName" readonly="true"></form:input>
							</div>
							<div style="width:6%" class="col-sm-2">
								<form:input type="text" class="form-control" path="csmrInfoDTO.csCodDwzId2"
									id="csmrName" readonly="true"></form:input>
							</div>
							
							 <div style="margin-left: -20px;width:6%" class="col-sm-2">
								<form:input type="text" class="form-control" path="csmrInfoDTO.csCodDwzId3"
									id="csmrName" readonly="true"></form:input>
							</div>
							
								
						 <label style="margin-left: -20px;" class="col-sm-8 " for="data4"><spring:message
									code="Water.Noties.Body.Label6" /></label>
							</div>
							
							<div class="form-group">
							 <label class="col-sm-5 " for="data4"><spring:message
									code="Water.Noties.Body.Label14" /></label>
							</div>
							
						
						
					<table class="table table-striped table-bordered" style="width: 100%" id="fpLetter">
						<thead>
							
								<th width="5%"><spring:message code="" text="Sr. No" /></th>
								<th width="40%"><spring:message code="" text="Description" /></th>
								<th width="10%" class="text-center"><spring:message code="" text="Action" /></th>
							</tr>
						</thead>
						<tbody>
						
								
							
							<tr>
								<th>1</th>
								<td><spring:message code="Water.Noties.Body.Table.Label1" text="" /></td>
								<td class="text-center vertical-align-middle"><form:checkbox path="conditionNo1" value="Y/1" id="condNo1" disabled="${command.saveFlag eq 'V' ? true:false }"/></td>
							</tr>
							<tr>
								<th>2</th>
								<td><spring:message code="Water.Noties.Body.Table.Label2" text="" /></td>
								<td class="text-center vertical-align-middle"><form:checkbox path="conditionNo2" value="Y/2" id="condNo2" disabled="${command.saveFlag eq 'V' ? true:false }"/></td>
							</tr>
							<tr>
								<th>3</th>
								<td><spring:message code="Water.Noties.Body.Table.Label3" text="" /></td>
								<td class="text-center vertical-align-middle"><form:checkbox path="conditionNo3" value="Y/3" id="condNo3" disabled="${command.saveFlag eq 'V' ? true:false }"/></td>
							</tr>
							<tr>
								<th>4</th>
								<td><spring:message code="Water.Noties.Body.Table.Label4" text="" /></td>
								<td class="text-center vertical-align-middle"><form:checkbox path="conditionNo4" value="Y/4" id="condNo4" disabled="${command.saveFlag eq 'V' ? true:false }"/></td>
							</tr>
							<tr>
								<th>5</th>
								<td><spring:message code="Water.Noties.Body.Table.Label5" text="" /></td>
								<td class="text-center vertical-align-middle"><form:checkbox path="conditionNo5" value="Y/5" id="condNo5" disabled="${command.saveFlag eq 'V' ? true:false }"/></td>
							</tr>
							<tr>
								<th>6</th>
								<td><form:textarea path="noticeDTO.remark" id="textBox" rows="1" cols="170" maxlength="500" disabled="${command.saveFlag eq 'V' ? true:false }"/></td>
								<td class="text-center vertical-align-middle"><form:checkbox path="conditionNo6" value="Y/6" id="condNo6" disabled="${command.saveFlag eq 'V' ? true:false }"/></td>
							</tr>
							
						
						
							<tr>							
							</tr>
						</tbody>
					</table>
				</div>  

						<div class="form-group">
						
						<label style="width:12%" class="col-sm-2" for="data11"><spring:message
						code="Water.Noties.Body.Label7" /></label>
						<div style="margin-left: -32px;width:13%" class="col-sm-2">
								<div class="input-group">
									<form:input path="hearingNotice.hearingDate13" id="csFromdt4"
										class="form-control mandColorClass datepicker dateValidation "
										value="" readonly="" data-rule-required="true" maxLength="10" disabled="${command.saveFlag eq 'V' ? true:false }"/>
									<label class="input-group-addon" for="csFromdt4"><i
										class="fa fa-calendar"></i><span class="hide"> <spring:message
												code="water.objection.prati" text="icon" /></span><input
										type="hidden" id=csFromdt4></label>
								</div>
					     </div>	
							
									<label style="margin-left: -26px;width:1%" class="col-sm-1" for="data11"><spring:message
									code="Water.Noties.Body.Label8" /></label>

							<div style="margin-left: -17px;width:13%" class="col-sm-2">
								<div class="input-group">
									<form:input path="hearingNotice.hearingDate1" id="csFromdt5"
										class="form-control mandColorClass datepicker dateValidation "
										data-rule-required="true" maxLength="10" disabled="${command.saveFlag eq 'V' ? true:false }"/>
									<label class="input-group-addon" for="csFromdt5"><i
										class="fa fa-calendar"></i><span class="hide"> <spring:message
												code="water.objection.prati" text="icon" /></span><input
										type="hidden" id=csFromdt5></label>
								</div>
								
							</div>
							
							<label style="margin-left: -25px;" class="col-sm-8" for="data11"><spring:message
									code="Water.Noties.Body.Label10" /></label>
									
									<label class="col-sm-11" for="data11"><spring:message
									code="Water.Noties.Body.Label11" /></label>

                       </div>
                       
                      <div class="col-sm-9"></div>
                             <label class="col-sm-3 " for="data4"><spring:message
									code="Water.Noties.Footer.Label1" /></label>
                       
                      
                       <div class="form-group">
                       <div class="col-sm-7"></div>
                       
                       <label  style="width:13%" class="col-sm-2 " for="data4"><spring:message
									code="Water.Noties.Footer.Label2" /></label>
							 <div  style="margin-left: -32px;width: 18%;" class="col-sm-3">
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
					onclick="printNotiesForm(this);">Print</button>
					</c:if>
					<c:if test="${command.reminderFlag eq 'R'}">
				<button type="button" class="btn btn-success"
					onclick="printNotiesForm(this);">Print</button>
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
