<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/validation.js"></script>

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

function validateCcnAndBillNumber(){
	debugger;
	var errorList = [];
	var connectionNo=$("#connectionNo").val();
	var billNumber=$("#billNumber").val();
	var divName = '.content-page';
	if (connectionNo == null || connectionNo == "0" || connectionNo == "") {
		errorList.push(getLocalMessage("Please Enter Connection No."));
	}
	if (billNumber == null || billNumber == "0" || billNumber == "") {
		errorList.push(getLocalMessage("Please Enter bill Number."));
	}
	var URL = 'NoticeFor3.1D_1Report.html?getValidateBillsAndConnection';
	var requestData = {
		'ccn' : connectionNo,
		'billNumber' : billNumber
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
			getBillsAndConnectionDetails();
		}
			
		}
	
}
function getBillsAndConnectionDetails(){
	debugger;
	var errorList = [];
	var billNumber=$("#billNumber").val();
	var connectionNo=$("#connectionNo").val();
	var divName = '.content-page';
	if (billNumber == null || billNumber == "0" || billNumber == "") {
		errorList.push(getLocalMessage("Please Enter bill Number."));
	}
	if (connectionNo == null || connectionNo == "0" || connectionNo == "") {
		errorList.push(getLocalMessage("Please Enter Connection No."));
	}
	
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	}else{
	var URL = 'NoticeFor3.1D_1Report.html?getBillsAndConnectionDetails';
	var requestData = {
		'billNumber' : billNumber,
		'ccn'   : connectionNo
	}
	debugger;
	var ajaxResponse = doAjaxLoading(URL, requestData,
			'html', divName);
	
	if(ajaxResponse==false){
		errorList.push("Enter bill number and Connection number is wrong");
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	}else if(ajaxResponse)
		{
		
		$(divName).removeClass('ajaxloader');
			$(divName).html(ajaxResponse);
			prepareTags(); 
			
		}
	}
	
	
}

function getNoticeFor3PointD1(element){
	debugger;
	var theForm	=	'#NoticeForThreePointOneDeeD1ReportId';
	var requestData = {};
	requestData = __serializeForm(theForm);
	var billNumber=$("#billNumber").val();
	var connectionNo=$("#connectionNo").val();
	var condNo1=null; var condNo2=null;var condNo3=null;var condNo4=null;
	if($("#condNo1").is(":checked"))
		 condNo1=$("#condNo1").val();
		if($("#condNo2").is(":checked"))
		 condNo2=$("#condNo2").val();
		if($("#condNo3").is(":checked"))
		condNo3=$("#condNo3").val();
		if($("#condNo4").is(":checked"))
		 condNo4=$("#condNo4").val();
		
	var requestData = {
			'billNumber' : billNumber,
			'ccn'   : connectionNo,
			'conditionNo' : condNo1,
			'conditionNo2' : condNo2,
			'conditionNo3' : condNo3,
			'conditionNo4' : condNo4
		}
	//var returnData =__doAjaxRequest('NoticeFor3.1D_1Report.html?getReport','POST',requestData, false);
	window.open("NoticeFor3.1D_1Report.html?getReport&ccn=" + connectionNo +"&conditionNo=" +condNo1 +"&conditionNo2=" +condNo2+"&conditionNo3=" +condNo3+"&conditionNo4=" +condNo4 
			+"&billNumber="+billNumber);
}
</script>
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
				<div class="form-group">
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
										
					          </div>
					          <div class="text-center padding-10">
			                	<button type="button" class="btn btn-success"
				           onclick="validateCcnAndBillNumber()" id="findCCn"><spring:message text="Get Details" code=""/></button>
			          </div>
			          
			          	<div class="panel panel-default">
			          	 <div class="form-group padding-top-10" style="text-align:center;">
						<tr style="text-align:center;" ><div style="text-align:center;"><spring:message code="noticeFor3.1D1.tital.text1" text=""/></div></br>
					 <div style="text-align:center;"><spring:message code="noticeFor3.1D1.tital.text2" text=""/></div></tr>
					 <tr style="text-align:center;" ><div style="text-align:center;"><spring:message code="noticeFor3.1D1.tital.text3" text=""/></div></tr>
					 </div>
					  <div class="form-group">
					  <div class="col-sm-8"></div>
					  <div class="col-sm-4"><%-- <spring:message
													code="noticeFor3.1D1.address.text1" text="" ></spring:message></br>
													<p><spring:message
													code="noticeFor3.1D1.address.text2" text="" ></spring:message>
					<form:input path="wardName"  name="" type="text"  id="wardName" value="${command.wardName}" disabled="true"></form:input>
													<spring:message
													code="noticeFor3.1D1.address.text3" text="" ></spring:message></p></br> --%>
													<textarea id="wardAddress1"  style='font-size: 14px;' readonly='true' rows="4" cols="50">${command.wardAddress1}</textarea>
													<p><spring:message
													code="noticeFor3.1D1.address.text4" text="" ></spring:message>
													<form:input path="wardEmail"  name="" type="text"  id="wardEmail" value="${command.wardEmail}" disabled="true"></form:input>
													</p></br>
													<p><spring:message
													code="noticeFor3.1D1.address.text5" text="" ></spring:message>
													<form:input path="wardPhoneNumber"  name="" type="text"  id="wardPhoneNumber" value="${command.wardPhoneNumber}" disabled="true"></form:input>
													</p>
													
													</div>
					
					
					</div>
					<div  class="form-group">
					<div class="col-sm-4" style="text-align:left;"> <spring:message
													code="noticeFor3.1D1.address.to.text1" text="" ></spring:message>
					<p><textarea id="csName"  style='font-size: 14px;' readonly='true' rows="2" cols="50">${command.csName}</textarea></p></br>
					<%--<p><form:input name="" type="text" 
					path="addressLine1" id="addressLine1" value="${command.addressLine1}" disabled="true"></form:input></p></br>
					<p><form:input name="" type="text" 
					path="addressLine2" id="addressLine2" value="${command.addressLine2}" disabled="true"></form:input></p></br>
					<p><form:input name="" type="text" 
					path="addressLine3" id="addressLine3" value="${command.addressLine3}" disabled="true"></form:input></p></br>
					<p><form:input name="" type="text" 
					path="addressLine4" id="addressLine4" value="${command.addressLine4}" disabled="true"></form:input></p> --%>
													
						<textarea id="address1"  style='font-size: 14px;' readonly='true' rows="4" cols="50">${command.address}</textarea>							
													</div>
					
					<div class=" col-sm-8"></div>
					</div>
					
					<div  class="form-group">
					<div class="col-sm-6" style="text-align:right;">
					<spring:message		code="noticeFor3.1D1.Subject.text1" text="" ></spring:message>
					</div>						
													<div class="col-sm-6">
						<textarea id="address"  style='font-size: 14px;' readonly='true' rows="2" cols="50">${command.csName}</textarea></br>
					</div>
					</div>
					<div  class="form-group">
					<div class="col-sm-12" style="text-align:center;">
					<p><spring:message	code="noticeFor3.1D1.Reference.text1" text="" ></spring:message>
					<form:input name="" type="text" 
					path="" id="connectionNo" value="${command.connectionNo}" disabled="true"></form:input>
					<spring:message		code="noticeFor3.1D1.Reference.text2" text="" ></spring:message>
					<form:input path="folio" name="" type="text" 
					 id="folio" value="${command.folio}" disabled="true"></form:input></p></br>
					<spring:message	code="noticeFor3.1D1.Reference.text3" text="" ></spring:message>
					</div>
					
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
					<div class="col-sm-2"></div>
					<p><spring:message	code="noticeFor3.1D1.info.text1" text="" ></spring:message>
					<form:input path="meterSize" name="" type="text" 
					 id="meterSize" value="${command.meterSize}" disabled="true"></form:input>
					<spring:message	code="noticeFor3.1D1.info.text2" text="" ></spring:message>
					<spring:message	code="noticeFor3.1D1.info.text2-2" text="" ></spring:message>
					<form:input name="" type="text" 
					path="" id="connectionNo" value="${command.connectionNo}" disabled="true"></form:input>
					<spring:message code="noticeFor3.1D1.info.text3" text="" ></spring:message>
					<form:input path="meterNo" name="" type="text" 
					 id="meterNo" value="${command.meterNo}" disabled="true"></form:input>
					<spring:message	code="noticeFor3.1D1.info.text4" text="" ></spring:message>
					<form:input path="mmMaker" name="" type="text" 
					 id="mmMaker" value="${command.mmMaker}" disabled="true"></form:input>
					<spring:message	code="noticeFor3.1D1.info.text5" text="" ></spring:message></p>
					</div>
					</div>
													
					
					<div class="form-group">
					<div class="col-sm-1"></div>
					<div class="col-sm-11">
					<p><spring:message
													code="noticeFor3.1D1.info.text6" text="" ></spring:message>
													<form:input path="period" type="text" 
					 id="period" value="${command.period}" disabled="true"></form:input>
													<spring:message
													code="noticeFor3.1D1.info.text7" text="" ></spring:message>
													<form:input path="bmTodt"  type="text" 
					 id="bmTodt" value="${command.bmTodt}" disabled="true"></form:input>
													<spring:message
													code="noticeFor3.1D1.info.text8" text="" ></spring:message>
													</p>
							</div>	
					
					</div>
					 <div  class="form-group">
					 <div class="col-sm-2"></div>
					 <div class="col-sm-4"  style="text-align:left;">
					<spring:message
													code="noticeFor3.1D1.info.text.checkbox.a" text="" ></spring:message>
							</div>
							<div class="col-sm-6"  style="text-align:center;">
													<form:checkbox path="conditionNo" value="Y/1" id="condNo1" />
													</div>
													</div>
					 <div  class="form-group">
					 <div class="col-sm-2"></div>
					 <div class="col-sm-4"  style="text-align:left;">
					<spring:message	code="noticeFor3.1D1.info.text.checkbox.b" text="" ></spring:message>
					</div>
			<div class="col-sm-6"  style="text-align:center;">
			<form:checkbox path="conditionNo2" value="Y/2" id="condNo2" />
				</div>
				</div>
				<div  class="form-group">
					 <div class="col-sm-2"></div>
					 <div class="col-sm-4"  style="text-align:left;">									
					<spring:message	code="noticeFor3.1D1.info.text.checkbox.c" text="" ></spring:message>
					</div>
					 <div class="col-sm-6"  style="text-align:center;">	
					<form:checkbox path="conditionNo3" value="Y/3" id="condNo3" /></div>
						</div>
						<div  class="form-group">
					 <div class="col-sm-2"></div>
					 <div class="col-sm-4"  style="text-align:left;">	
					 <spring:message	code="noticeFor3.1D1.info.text.checkbox.d" text="" ></spring:message>
					 </div>
					 <div class="col-sm-6"  style="text-align:center;">	
					<form:checkbox path="conditionNo4" value="Y/4" id="condNo4" />
													</div>
					</div>
					<div  class="form-group">
					 <div class="col-sm-1"></div>
					 <div class="col-sm-11">
					<p><spring:message		code="noticeFor3.1D1.info.text9" text="" ></spring:message>
			<form:input path="bmFromdt" type="text"   id="bmFromdt" value="${command.bmFromdt}" disabled="true"></form:input>
			<spring:message
													code="noticeFor3.1D1.info.text10" text="" ></spring:message>
													<form:input path="bmTodt"  type="text" 
					 id="bmTodt" value="${command.bmTodt}" disabled="true"></form:input><spring:message
													code="noticeFor3.1D1.info.text11" text="" ></spring:message></p></br>
													
													
					<p><spring:message
													code="noticeFor3.1D1.info.text12" text="" ></spring:message>
													<form:input name="" type="text" 
					path="" id="meterSize" value="${command.meterSize}" disabled="true"></form:input><spring:message
													code="noticeFor3.1D1.info.text13" text="" ></spring:message>
													</p></br>
					<p><spring:message		code="noticeFor3.1D1.info.text14" text="" ></spring:message>
				<form:input name="" type="text" path="" id="meterSize" value="${command.meterSize}" disabled="true"></form:input>
					<spring:message		code="noticeFor3.1D1.info.text15" text="" ></spring:message></p></br></br>
													
					</div>
					</div> 								
						<div  class="form-group">
						 <div class="col-sm-1"></div>
					 <div class="col-sm-11">							
					<p><spring:message
													code="noticeFor3.1D1.info.text16" text="" ></spring:message></p></br>
													</br>
													
						</div>
					</div> 		
						<div  class="form-group">
						 <div class="col-sm-1"></div>
					 <div class="col-sm-11">							
					<p><spring:message
													code="noticeFor3.1D1.info.text17" text="" ></spring:message></p></br>
													
													
						<p><spring:message
													code="noticeFor3.1D1.info.text18" text="" ></spring:message></p></br></br>
					</div>
					</div> 
					
					<div  class="form-group">
						 <div class="col-sm-8"></div>
					 <div class="col-sm-4">	
					 <p><spring:message	code="noticeFor3.1D1.info.text19" text="" ></spring:message></p></br></br>
													
					<p><spring:message	code="noticeFor3.1D1.info.text20" text="" ></spring:message>
					<form:input path="wardName"  name="" type="text"  id="wardName" value="${command.wardName}" disabled="true"></form:input>
						</p></br>
						</div>
					 </div>
					</div>
					
					<div class="text-center margin-top-10 margin-bottom-0">
					<button type="button" class="btn btn-success" title="Submit" onclick="getNoticeFor3PointD1(this)" id="submitBtn">
						<i class="fa fa-sign-out padding-right-5" aria-hidden="true"></i>
						<spring:message code="" text="Print Notice"></spring:message>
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
