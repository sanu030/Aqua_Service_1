<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/water/nonSlumFpLetter.js"></script>
<<style>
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
			
			$("#DatecondNo4").datepicker({
				dateFormat : 'dd/mm/yy',
				changeMonth : true,
				changeYear : true,
				yearRange : "-200:+200",
				maxDate : new Date(end.getFullYear() , 11, 31)
			});
			$("#DatecondNo5").datepicker({
				dateFormat : 'dd/mm/yy',
				changeMonth : true,
				changeYear : true,
				yearRange : "-200:+200",
				maxDate : new Date(end.getFullYear() , 11, 31)
			});

			$("#date2").datepicker({
				dateFormat : 'dd/mm/yy',
				changeMonth : true,
				changeYear : true,
				yearRange : "-200:+200",
				maxDate : new Date(end.getFullYear() , 11, 31)
			});
			
			$("#date3").datepicker({
				dateFormat : 'dd/mm/yy',
				changeMonth : true,
				changeYear : true,
				yearRange : "-200:+200",
				maxDate : new Date(end.getFullYear() , 11, 31)
			});

			$("#CompanyDate").datepicker({
				dateFormat : 'dd/mm/yy',
				changeMonth : true,
				changeYear : true,
				yearRange : "-200:+200",
				maxDate : new Date(end.getFullYear(), 11, 31)
			});

		});
function getDisputeNotice(element) {
	debugger;
	var errorList = [];
	var connectionNo=$("#connectionNo").val();
	var billNumber=$("#billNumber").val();
	var number=$("#number").val();
	var sRDate=$("#sRDate").val();
	 var DatecondNo4=$("#DatecondNo4").val();
	 var date2=$("#date2").val();
	 var CompanyDate=$("#CompanyDate").val();
	var  DatecondNo5=$("#DatecondNo5").val();
	var condNo1=null; var condNo2=null;var condNo3=null;var condNo4=null;
	var condNo5=null;
	if($("#condNo1").is(":checked"))
	 condNo1=$("#condNo1").val();
	if($("#condNo2").is(":checked"))
	 condNo2=$("#condNo2").val();
	if($("#condNo3").is(":checked"))
	condNo3=$("#condNo3").val();
	if($("#condNo4").is(":checked"))
	 condNo4=$("#condNo4").val();
	if($("#condNo5").is(":checked"))
	 condNo5=$("#condNo5").val();
	var condNo;
	var divName = '.content-page';
	if (connectionNo == null || connectionNo == "0" || connectionNo == "") {
		errorList.push(getLocalMessage("Please Enter Connection No."));
	}
	if ((condNo1 == null || condNo1 == "0" || condNo1 == "") &&( condNo2 == null || condNo2 == "0" || condNo2 == "")
		&& (condNo3 == null || condNo3 == "0" || condNo3 == "") && ( condNo4 == null || condNo4 == "0" || condNo4 == "")
			&& ( condNo5 == null || condNo5 == "0" || condNo5 == "")) {
		errorList.push(getLocalMessage("Please select  one check box."));
	}
	
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		
		
		var URL = 'DisputeNoticeReport.html?validateConnection';
		var requestData = {
			'ccn' : connectionNo,
			'billNumber' : billNumber
		}
		debugger;
		/* var ajaxResponse = doAjaxLoading(URL, requestData,
				'html', divName); */
		/* var ajaxResponse = __doAjaxRequest(URL, 'GET', requestData, false, 'json'); */
		/* if(ajaxResponse==false){
			errorList.push(getLocalMessage("water.validation.ccn"));
			$("#errorDiv").show();
			displayErrorsOnPage(errorList);
		}else if(ajaxResponse)
			{
			$(divName).removeClass('ajaxloader');
				$(divName).html(ajaxResponse);
				prepareTags();
				
			} */
			 window.open("DisputeNoticeReport.html?getDisputeNotice&connectionNo=" + connectionNo +"&condNo1=" +condNo1 +"&condNo2=" +condNo2+"&condNo3=" +condNo3+"&condNo4=" +condNo4+"&condNo5=" +condNo5 
					+"&billNumber="+billNumber +"&number="+number+"&sRDate="+sRDate+"&DatecondNo4="+DatecondNo4+"&date2="+date2+"&meterRedingDetails="+meterRedingDetails+"&meterSize="+meterSize+"&mmMaker="+mmMaker+"&CompanyDate="+CompanyDate+"&DatecondNo5="+DatecondNo5); 
		
	}
	
}
function getCcnDetails(){
	debugger;
	var errorList = [];
	var connectionNo=$("#connectionNo").val();
	var divName = '.content-page';
	if (connectionNo == null || connectionNo == "0" || connectionNo == "") {
		errorList.push(getLocalMessage("Please Enter Connection No."));
	}
	var URL = 'DisputeNoticeReport.html?validateConnection';
	var requestData = {
		'ccn' : connectionNo
	}
	debugger;
	/* var ajaxResponse = doAjaxLoading(URL, requestData,
			'html', divName); */
	 var ajaxResponse = __doAjaxRequest(URL, 'GET', requestData, false, 'json'); 
	if(ajaxResponse==false){
		errorList.push(getLocalMessage("water.validation.ccn"));
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	}else if(ajaxResponse)
		{
		var errMsg = '<ul>';
		var errMsg = '<button type="button" class="close" aria-label="Close" src="css/images/close.png" onclick="closeOutErrBox()"><span aria-hidden="true">&times;</span></button><ul>';
		console.log(ajaxResponse.error);
		errorList.push(ajaxResponse.error);
		var a=true;
		if(ajaxResponse.isError){
		  $.each(ajaxResponse.error, function(index) {
			a=false;
			errMsg += '<li><i class="fa fa-exclamation-circle"></i> &nbsp;' + ajaxResponse.error[index] + '</li>';
		});  
		/* errMsg += '<li><i class="fa fa-exclamation-circle"></i> &nbsp;' + ajaxResponse.error[0] + '</li>'; */
		errMsg += '</ul>';
		
		$("#errorDiv").html(errMsg);
		$("#errorDiv").show();
		$("html, body").animate({ scrollTop: 0 }, "slow");
		}
		if(!ajaxResponse.isError){
			var URL = 'DisputeNoticeReport.html?getCcnDetails';
			var requestData = {
				'ccn' : connectionNo
			}
			var ajaxResponse = doAjaxLoading(URL, requestData,
					'html', divName);
		$(divName).removeClass('ajaxloader');
			$(divName).html(ajaxResponse);
			prepareTags();
		}
			
		}
	
}
function getBillsDetails(){
	debugger;
	var errorList = [];
	var billNumber=$("#billNumber").val();
	var connectionNo=$("#connectionNo").val();
	var divName = '.content-page';
	if (billNumber == null || billNumber == "0" || billNumber == "") {
		errorList.push(getLocalMessage("Please Enter bill Number."));
	}
	var URL = 'DisputeNoticeReport.html?getValidateBillsDetails';
	var requestData = {
		'billNumber' : billNumber,
		'ccn'   : connectionNo
	}
	debugger;
	 var ajaxResponse = __doAjaxRequest(URL, 'GET', requestData, false, 'json'); 
	
	if(ajaxResponse==false){
		errorList.push("Enter bill number is wrong");
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	}else if(ajaxResponse)
		{
		var errMsg = '<ul>';
		var errMsg = '<button type="button" class="close" aria-label="Close" src="css/images/close.png" onclick="closeOutErrBox()"><span aria-hidden="true">&times;</span></button><ul>';
		console.log(ajaxResponse.error);
		errorList.push(ajaxResponse.error);
		var a=true;
		if(ajaxResponse.isError){
		  $.each(ajaxResponse.error, function(index) {
			a=false;
			errMsg += '<li><i class="fa fa-exclamation-circle"></i> &nbsp;' + ajaxResponse.error[index] + '</li>';
		});  
		/* errMsg += '<li><i class="fa fa-exclamation-circle"></i> &nbsp;' + ajaxResponse.error[0] + '</li>'; */
		errMsg += '</ul>';
		
		$("#errorDiv").html(errMsg);
		$("#errorDiv").show();
		$("html, body").animate({ scrollTop: 0 }, "slow");
		}
		if(!ajaxResponse.isError){
		var URL = 'DisputeNoticeReport.html?getBillsDetails';
		var requestData = {
			'billNumber' : billNumber,
			'ccn'   : connectionNo
		}
		debugger;
		var ajaxResponse = doAjaxLoading(URL, requestData,
				'html', divName);
		
		$(divName).removeClass('ajaxloader');
			$(divName).html(ajaxResponse);
			prepareTags();
		}
			
		}
	
}
</script>
<apptags:breadcrumb></apptags:breadcrumb>
<div class="content-page">
<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>
				<spring:message code="" text="Dispute Notice Report" />
			</h2>
			<div class="additional-btn">
				<a href="#" data-toggle="tooltip" data-original-title="Help"><strong class="fa fa-question-circle fa-lg"></strong><span class="hide"><spring:message code="water.Help" /></span></a>
			</div>
		</div>
		<form:form action="DisputeNoticeReport.html" method="post" class="form-horizontal" name="" id="DisputeNoticeReportId">
		<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv" style="display: none;"></div>
				<jsp:include page="/jsp/tiles/validationerror.jsp" />
				<div class="form-group">
											<label class="col-sm-2 control-label required-control"><spring:message
													code="water.ConnectionNo"></spring:message></label>
											<div class="col-sm-4">
												<form:input path="connectionNo"
													type="text" class="form-control" id="connectionNo"
													maxlength="10"></form:input>
											</div>
					          </div>
					          <div class="text-center padding-10">
			                	<button type="button" class="btn btn-success"
				           onclick="getCcnDetails()" id="findCCn"><spring:message code="water.CCN"/></button>
			          </div>
			          	 
					<%-- <label class="col-sm-2 control-label required-control"><spring:message code="disputeNotice.form.prati"/></label> --%>
						
			          <div class="table max-height-300 padding-top-20 padding-bottom-20 text-center">
						<table class="table table-bordered table-condensed table-striped">
						<tr style="text-align:center;" ><spring:message code="disputeNotice.form.tital" text=""/></br>
					 <spring:message code="disputeNotice.form.tital2" text=""/></tr>
					  <tr style="text-align:center;" ><td colspan="2" ><spring:message
													code="disputeNotice.Number" text="" ></spring:message></td>
					  <td colspan="14"><form:input path="number" type="text" class="" id="number" maxlength="5"></form:input></td>
								<td colspan="2"><spring:message code="disputeNotice.sRDate" text=""/></td>
								<div class="form-group padding-top-10">
								<div class="col-sm-4">
							<div class="input-group">
							<td colspan="14"><form:input path="sRDate" type="text" id="sRDate" class="" readonly='true'  ></form:input>
							<label for="datepicker" class="input-group-addon"><i
									class="fa fa-calendar"></i></label></td></div>
									<input type="hidden" id="mmMaker" value="${command.mmMaker}">
									<input type="hidden" id="meterSize" value="${command.meterSize}">
									<input type="hidden" id="meterRedingDetails" value="${command.meterRedingDetails}">
						</div>
						</div>
					</tr>
					  <div class="form-group padding-top-10">
					<label class="col-sm-2 control-label required-control"><spring:message code="disputeNotice.form.prati"/></label>
						<div class="col-sm-4">
							<div class="input-group">
									<textarea id="address"  style='font-size: 14px;' readonly='true' rows="4" cols="50">${command.address}</textarea>
															</div>
						</div>
					 </div>	
					 
					</table>
					<div class="form-group margin-top-20">
					<table class="table table-bordered table-condensed table-striped padding-top-20 padding-bottom-20">
					<tr><th colspan="2" ><spring:message code="disputeNotice.form.subject" text=""></spring:message></th>
					<td colspan="14" ><spring:message code="disputeNotice.form.subject.text" text="" ></spring:message>
					  <form:input path="billNumber"	type="text"  id="billNumber" onchange="getBillsDetails()" maxlength="500"></form:input></br>
								<spring:message code="disputeNotice.form.subject.text2" text="" ></spring:message>
					 <form:input name="" type="text" 
					path="" id="wardZone" maxlength="100" value="${command.connectionNo}" readonly="true"></form:input></br>
					<spring:message code="disputeNotice.form.subject.text3" text="" ></spring:message>
					 <form:input name="" type="text" 
					path="" id="binder" maxlength="100" value="${command.binder}" disabled="true"></form:input>
					<form:input name="" type="text" 
					path="" id="folio" maxlength="100" value="${command.folio}" disabled="true"></form:input></td>
					</tr>
					
						 <tr>
						 <th colspan="2" ><spring:message code="disputeNotice.form.sandarbh" text=""></spring:message></th>
						 
						<td><div class="form-group padding-top-10">
					<label class="col-sm-2 control-label required-control"><spring:message code="disputeNotice.form.sandarbh.text" text=""></spring:message></label>
						<div class="col-sm-2">
							<div class="input-group">
							<form:input path="date2" type="text" id="date2" class=""   ></form:input>
							<label for="datepicker" class="input-group-addon"><i
									class="fa fa-calendar"></i></label>
							</div>
							</div>
							</div>
							</td>
						 </tr>
						 </table>
								</div>
								<div class="form-group col-sm-12 margin-top-20">
								<p><spring:message code="disputeNotice.form.mahoday1" text=" " />
								<form:input name="" type="text" 
					path="" id="wardZone" maxlength="100" value="${command.connectionNo}" readonly="true"></form:input>
					
								<form:input name="" type="text" 
					path="" id="CompanyName" maxlength="100" value="${command.mmMaker}" readonly="true"></form:input>
					<spring:message code="disputeNotice.form.mahodai2" text=" " />
								<form:input name="" type="text" 
					path="" id="MMmeterSize" maxlength="100" value="${command.meterSize}" readonly="true"></form:input>
					<spring:message code="disputeNotice.form.mahodai3" text=" " />
					<form:input path="CompanyDate" type="text" id="CompanyDate" class="" readonly='true'  ></form:input>
							<label for="datepicker" class="input-group-addon"><i
									class="fa fa-calendar"></i></label></p>
					<table class="table table-striped table-bordered" style="width: 100%" id="DisputeNotice1">
					<thead>
						<tr>
							<th width="5%"><spring:message code="" text="Bill number" /></th>
							<th width="40%"><spring:message code="" text="Cycle" /></th>
							<th width="10%" class="text-center"><spring:message code="" text="Periaod" /></th>
						</tr>
					</thead>
					<tbody>
					
					<c:forEach items="${command.bills}"
												var="lookUp1">
												<tr>
												<td>${lookUp1.bmNo }</td>
					<td>${ lookUp1.period}</td>
					<td>${lookUp1.bmFromdt}  ${lookUp1.bmFromdt} </td>
					</tr>
											</c:forEach>
					
					
					</tbody>
					</table>
					
					</div>
					
								
								</div>
								
					          
		
				
					<div class="margin-top-20 margin-bottom-10">
					<table class="table table-striped table-bordered padding-top-20 padding-bottom-20" style="width: 100%" id="DisputeNotice">
					<thead>
						<tr>
							<th width="5%"><spring:message code="" text="Sr. No" /></th>
							<th width="40%"><spring:message code="" text="Description" /></th>
							<th width="10%" class="text-center"><spring:message code="" text="Action" /></th>
						</tr>
					</thead>
					<tbody>
					<tr>
									<th>1</th>
									<td><spring:message code="disputeNotice.cond1" text="" /></td>
									<td class="text-center vertical-align-middle"><form:checkbox path="disputeNoticeDTO.condNo" value="Y/1" id="condNo1" /></td>
								</tr>
								<tr>
								<th>2</th>
									<td><spring:message code="disputeNotice.cond2" text="" /></td>
									<td class="text-center vertical-align-middle"><form:checkbox path="disputeNoticeDTO.condNo" value="Y/2" id="condNo2" /></td>
								</tr>
								<tr>
								<th>3</th>
									<td><spring:message code="disputeNotice.cond3" text="" /></td>
									<td class="text-center vertical-align-middle"><form:checkbox path="disputeNoticeDTO.condNo" value="Y/3" id="condNo3" /></td>
								</tr>
								<tr>
								<th>4</th>
									<td><p><spring:message code="disputeNotice.cond4" text="" />${command.binder} Date:
						<div class="form-group padding-top-10">
					<%-- <label class="col-sm-2 control-label">${command.binder}</label> --%>
						<div class="col-sm-2">
							<div class="input-group">
							<form:input path="DatecondNo4" type="text" id="DatecondNo4" class="" readonly='true'  ></form:input>
							<label for="datepicker" class="input-group-addon"><i
									class="fa fa-calendar"></i></label>
							</div>
							</div>
							</div><spring:message code="disputeNotice.cond4-1" text="" /></p>
									 <%-- <p><spring:message code="disputeNotice.cond4-1" text="" /></p> --%></td>
									<td class="text-center vertical-align-middle"><form:checkbox path="disputeNoticeDTO.condNo" value="Y/4" id="condNo4" /></td>
								</tr>
								<tr>
								<th>5</th>
									<td><spring:message code="disputeNotice.cond5" text="" />${command.meterRedingDetails}
									<div class="col-sm-2">
									<div class="input-group">
							<form:input path="DatecondNo5" type="text" id="DatecondNo5" class="" readonly='true'  ></form:input>
							<label for="datepicker" class="input-group-addon">
							<i class="fa fa-calendar"></i></label>
							</div>
							</div><br/><br/><br/>
							<p><spring:message code="disputeNotice.cond5-1" text="" /><spring:message code="disputeNotice.cond5-2" text="" /></p>
							</td>
									<td class="text-center vertical-align-middle"><form:checkbox path="disputeNoticeDTO.condNo" value="Y/5" id="condNo5" /></td>
								</tr>
					</tbody>
					</table>
					</div>
					<div class="text-center margin-top-10 margin-bottom-0">
					<button type="button" class="btn btn-success" title="Submit" onclick="getDisputeNotice(this)" id="submitBtn">
						<i class="fa fa-sign-out padding-right-5" aria-hidden="true"></i>
						<spring:message code="" text="Print Report"></spring:message>
					</button>
					<button type="button" class="btn btn-danger" title="Submit" onclick="window.location.href='AdminHome.html'" id="backBtn">
						<i class="fa fa-chevron-circle-left padding-right-5" aria-hidden="true"></i>
						<spring:message code="" text="Back"></spring:message>
					</button>
				</div>
					</form:form>
	</div>
</div>
</div>
