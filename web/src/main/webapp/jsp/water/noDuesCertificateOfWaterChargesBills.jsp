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
				<spring:message code="" text="No Dues Certificate Of Water Charges Bill" />
			</h2>
			<div class="additional-btn">
				<a href="#" data-toggle="tooltip" data-original-title="Help"><strong class="fa fa-question-circle fa-lg"></strong><span class="hide"><spring:message code="water.Help" /></span></a>
			</div>
		</div>
		<form:form action="Notices.html" method="post" class="form-horizontal" name="" id="NoDuesCertificateOfWaterChargesBill">
		
				<jsp:include page="/jsp/tiles/validationerror.jsp" />
				<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv"></div>
				<form:hidden path="" id="saveFlag" value="${command.saveFlag}"/>
					<form:hidden path="" id="reminderFlag" value="${command.reminderFlag}"/>
					<form:hidden path="" id="reminderBlockFlag" value="${command.reminderBlockFlag}"/>
			
					 <!-- <div class="panel panel-default"> -->
			         <div class="form-group padding-top-10" style="text-align:center;">
			             <b><div style="text-align:center;"><spring:message code="Water.Noties.Nat.Nap.header.label1" text=""/></div></b>
					    <div style="text-align:center;margin-left: -36px;"><spring:message code="Water.Noties.meterstop.header.label" text=""/></div></br></br>
						<tr style="text-align:center;" ><div style="text-align:center;"><spring:message code="water.Noties.NoDuesCertificateOfWaterChargesBills.Label1" text=""/></div></br></br></br></br>
					    </tr>
					 <%-- <tr style="text-align:center;" ><div style="text-align:center;"><spring:message code="noticeFor3.1D1.tital.text3" text=""/></div></tr> --%>
					 </div>
					  <div class="form-group">
					 
					  <div class="col-sm-4">    
					   <p><spring:message code="Water.Noties.Label2" text="" ></spring:message></p>
                                                    <form:input  style="width: 55%;" type="text" class="form-control" path="csmrInfoDTO.locName"
									                id="csmrName" readonly="true"></form:input>
						                          </div>
					</div>
					
					
					<div  class="form-group">
					<div class="col-sm-3" style="text-align:center;"></div>
					<div class="col-sm-9" style="text-align:left;">
					<spring:message	code="Water.Noties.LetterAfterRestorationSanction.Label1" text="" ></spring:message>
					
					<form:input   style="width: 14%;background-color: #eee;" name="" type="text" 
					path="csmrInfoDTO.csCcn" id="connectionNo" value="" disabled="true"></form:input>
					<spring:message		code="water.Noties.NoDuesCertificateOfWaterChargesBills.Label2" text="" ></spring:message>
					</div>						
					</div>
					
					<%-- <div  class="form-group">
					<div class="col-sm-6" style="text-align:right;">
					
					<spring:message		code="Water.Noties.LetterAfterRestorationSanction.Label1" text="" ></spring:message>
					
					 <form:input name="" type="text" 
					path="csmrInfoDTO.csCcn" id="connectionNo" value="" disabled="true"></form:input>
					<spring:message		code="water.Noties.NoDuesCertificateOfWaterChargesBills.Label2" text="" ></spring:message>
					</div>	
					</div> --%>
					
					
					<%-- <div  class="form-group">
					<div class="col-sm-6" style="text-align:right;">
					
					<p style="margin-left: 45px;" class="col-sm-6"><spring:message		code="water.Noties.NoDuesCertificateOfWaterChargesBills.Label3" text="" ></spring:message></p>
					<form:input type="text" class="form-control" path="hearingNotice.csmrName"
									id="csmrName" readonly="true"></form:input> 
									
					<p><spring:message		code="water.Noties.NoDuesCertificateOfWaterChargesBills.Label4" text="" ></spring:message></p>	
					<form:input name="" type="text" path="csmrInfoDTO.csCcn" id="connectionNo" value="" disabled="true"></form:input>
					<p><spring:message		code="water.Noties.NoDuesCertificateOfWaterChargesBills.Label5" text="" ></spring:message></p>
								
					</div>						
					</div> --%>
					
					<div  class="form-group">
					<div class="col-sm-3" style="text-align:center;"></div>
					<div class="col-sm-9" style="text-align:left;">
					<spring:message	code="water.Noties.NoDuesCertificateOfWaterChargesBills.Label3" text="" ></spring:message>
					
				    <form:input style="width: 38%;background-color: #eee;" path="hearingNotice.csmrName"  name="" type="text"  id="csmrName" disabled="true"></form:input>
					
					<spring:message		code="water.Noties.NoDuesCertificateOfWaterChargesBills.Label4" text="" ></spring:message>
					<form:input  style="width: 14%;background-color: #eee;" name="" type="text" path="csmrInfoDTO.csCcn" id="connectionNo" value="" disabled="true"></form:input>
					<spring:message		code="water.Noties.NoDuesCertificateOfWaterChargesBills.Label5" text="" ></spring:message>
					</div>						
					</div>
					
					
					
					<div  class="form-group">
					<div class="col-sm-4" style="text-align:center;"></div>
					<div class="col-sm-8" style="text-align:left;">
					<div  class="col-sm-3">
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
					<p style="margin-left: -28px;width: 16%;" class="col-sm-1"><spring:message	code="water.Noties.NoDuesCertificateOfWaterChargesBills.Label6" text="" ></spring:message></p>
					</div>
					</div>	
					<div class="form-group">
					<c:if test="${command.reminderFlag eq 'R'}">
					<div class="col-sm-3" style="text-align:center;"></div>
					<div class="col-sm-8" style="text-align:left;margin-left: 1px;">
					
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
					
				<div  class="form-group">
					<div class="col-sm-2" style="text-align:center;"></div>
					<div class="col-sm-10" style="text-align:left;">
					<spring:message	code="water.Noties.NoDuesCertificateOfWaterChargesBills.Label15" text="" ></spring:message>
					<form:input  style="width: 14%;background-color: #eee;" name="" type="text" path="csmrInfoDTO.csCcn" id="connectionNo" value="" disabled="true"></form:input>
				    <form:input  style="width: 8%;background-color: #eee;" name="" type="text" path="csmrInfoDTO.csCodDwzId2" id="folio" value="" disabled="true"></form:input>
					<form:input  style="width: 8%;background-color: #eee;" name="" type="text" path="csmrInfoDTO.csCodDwzId3" id="binder" value="" disabled="true"></form:input>
					<spring:message	code="water.Noties.NoDuesCertificateOfWaterChargesBills.Label16" text="" ></spring:message>
				
					</div>						
				</div>
					
				<%-- <div  class="form-group">
					<div class="col-sm-6" style="text-align:right;">
					<p class="col-sm-6"><spring:message		code="water.Noties.NoDuesCertificateOfWaterChargesBills.Label3" text="" ></spring:message></p>
					<p><form:input type="text" class="form-control" path="hearingNotice.csmrName"
									id="csmrName" readonly="true"></form:input> </p>
					<p><spring:message		code="water.Noties.NoDuesCertificateOfWaterChargesBills.Label4" text="" ></spring:message></p>
					<p><form:input name="" type="text" 
					path="csmrInfoDTO.csCcn" id="connectionNo" value="" disabled="true"></form:input></p>
					<p><spring:message		code="water.Noties.NoDuesCertificateOfWaterChargesBills.Label5" text="" ></spring:message></p>
					<div class="col-sm-4">
								<div class="input-group">
									<form:input path="hearingNotice.hearingDate12" id="csFromdt3"
										class="form-control mandColorClass datepicker dateValidation "
										data-rule-required="true" maxLength="10" />
									<label class="input-group-addon" for="csFromdt3"><i
										class="fa fa-calendar"></i><span class="hide"> <spring:message
												code="water.objection.prati" text="icon" /></span><input
										type="hidden" id=csFromdt3></label>
								</div>
					</div>
					<p><spring:message	code="water.Noties.NoDuesCertificateOfWaterChargesBills.Label6" text="" ></spring:message></p>
					</div>	
				</div>	 --%>				
												
				<div class="form-group">
					<div class="col-sm-12">
				   <div>
					<table class="table table-striped table-bordered" style="width: 100%" id="fpLetter">
						<thead>
							
								<%-- <th width="10%"><spring:message	code="water.Noties.NoDuesCertificateOfWaterChargesBills.Label9" text="" ></spring:message></th> --%>
								<th width="50%"><spring:message	code="water.Noties.NoDuesCertificateOfWaterChargesBills.Label10" text="" ></spring:message></th>
								<th width="50%" class="text-center"><spring:message	code="water.Noties.NoDuesCertificateOfWaterChargesBills.Label14" text="" ></spring:message></th>
							</tr>
						</thead>
						<tbody>
						
								
							
							<tr>
								<th><spring:message code="water.Noties.NoDuesCertificateOfWaterChargesBills.Label17" text="" /></th>
								<!-- <td></td> -->
								<td class="text-center vertical-align-middle">${command.totalOutstandingForPriorAmount} /-</td>
							</tr>
							<tr>
								<th><spring:message code="water.Noties.NoDuesCertificateOfWaterChargesBills.Label18" text="" /></th>
							<%-- 	<td><spring:message code="Water.Noties.Body.Table.Label2" text="" /></td> --%>
								<td class="text-center vertical-align-middle">${command.totalOutstandingAmount} /-</td>
							</tr>
							<tr>
								<th><spring:message code="water.Noties.NoDuesCertificateOfWaterChargesBills.Label19" text="" /></th>
								<%-- <td><spring:message code="Water.Noties.Body.Table.Label3" text="" /></td> --%>
								<td class="text-center vertical-align-middle">${command.totalOutstandingForPriorAmountOrAfterAmount} /-</td>
							</tr>
							<tr>
								<th><spring:message code="water.Noties.NoDuesCertificateOfWaterChargesBills.Label21" text="" /></th>
								<%-- <td><spring:message code="Water.Noties.Body.Table.Label3" text="" /></td> --%>
								<td class="text-center vertical-align-middle">${command.totalAmtInWords} /-</td>
							</tr>
							
							<tr>							
							</tr>
						</tbody>
					</table>
				    </div>
					</div>
				</div>
													
				<div  class="form-group">
						 <div class="col-sm-8"></div>
					 <div class="col-sm-4">	
					<p><spring:message	code="water.Noties.NoDuesCertificateOfWaterChargesBills.Label8" text="" ></spring:message>
					<form:input style="background-color: #eee;width: 55%;" path="csmrInfoDTO.locName"  name="" type="text"  id="wardName" value="" disabled="true"></form:input>
						</p></br>
						</div>
			     </div>
					
					
					<div class="text-center margin-top-10 margin-bottom-0">
					<c:if test="${command.saveFlag ne 'V'}">
					<button type="button" class="btn btn-success" title="Submit" onclick="printNoDuesCertificateOfWaterChargesBillsForm(this)" id="submitBtn">
						<i class="fa fa-sign-out padding-right-5" aria-hidden="true"></i>
						<spring:message code="" text="Print Notice"></spring:message>
					</button>
					</c:if>
					<c:if test="${command.reminderFlag eq 'R'}">
					<button type="button" class="btn btn-success" title="Submit" onclick="printNoDuesCertificateOfWaterChargesBillsForm(this)" id="submitBtn">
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
