<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/validation.js"></script>


<script type="text/javascript">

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
	var URL = 'NoticeFor3.1D_2Report.html?getValidateBillsAndConnection';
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
	var URL = 'NoticeFor3.1D_2Report.html?getBillsAndConnectionDetails';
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

function getNoticeFor3PointD2(element){
	debugger;
	var theForm	=	'#NoticeForThreePointOneDeeD2ReportId';
	var requestData = {};
	requestData = __serializeForm(theForm);
	var billNumber=$("#billNumber").val();
	var connectionNo=$("#connectionNo").val();
	var condNo1=null; var condNo2=null;var condNo3=null;var condNo4=null ;condNo5=null; var condNo6=null;var condNo7=null;var condNo8=null;
	if($("#condNo1").is(":checked"))
		 condNo1=$("#condNo1").val();
		if($("#condNo2").is(":checked"))
		 condNo2=$("#condNo2").val();
		if($("#condNo3").is(":checked"))
		condNo3=$("#condNo3").val();
		if($("#condNo4").is(":checked"))
		 condNo4=$("#condNo4").val();
		if($("#condNo4").is(":checked"))
			 condNo4=$("#condNo4").val();
		if($("#condNo5").is(":checked"))
			condNo5=$("#condNo5").val();
		if($("#condNo6").is(":checked"))
			condNo6=$("#condNo6").val();
		if($("#condNo7").is(":checked"))
			condNo7=$("#condNo7").val();
		if($("#condNo8").is(":checked"))
			condNo8=$("#condNo8").val();

		var conditionValue8=$("#conditionValue8").val();
		var conditionValue7=$("#conditionValue7").val();
	var requestData = {
			'billNumber' : billNumber,
			'ccn'   : connectionNo,
			'conditionNo' : condNo1,
			'conditionNo2' : condNo2,
			'conditionNo3' : condNo3,
			'conditionNo4' : condNo4,
			'conditionNo5' : condNo5,
			'conditionNo6' : condNo6,
			'conditionNo7' : condNo7,
			'conditionNo8' : condNo8,
			'conditionValue7' : conditionValue7,
			'conditionValue8' :conditionValue8
		}
	
	window.open("NoticeFor3.1D_2Report.html?getReport&ccn=" + connectionNo +"&conditionNo=" +condNo1 +"&conditionNo2=" +condNo2+"&conditionNo3=" +condNo3+"&conditionNo4=" +condNo4 
			+"&billNumber="+billNumber +"&conditionNo5=" +condNo5 +"&conditionNo6=" +condNo6 +"&conditionNo7=" +condNo7 +"&conditionNo8=" +condNo8 +"&conditionValue7=" +conditionValue7 +"&conditionValue8=" +conditionValue8 );
}


</script>
<div class="content-page">
<div class="content">
	<div class="widget">
		<div class="widget-header">
		
			<h2>
				<spring:message code="" text="Notice For 3.1D  (NAT,NAP)" />
			</h2>
			</div>
		<form:form action="NoticeFor3.1D_2Report.html" method="post" class="form-horizontal"  name="" id="NoticeForThreePointOneDeeDTwoReportId">
				
				<jsp:include page="/jsp/tiles/validationerror.jsp" />

				<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv"></div>
				<div class="form-group">
											<label class="col-sm-2 control-label required-control"><spring:message
													code="water.ConnectionNo"></spring:message></label>
											<div class="col-sm-4">
						<form:input path="connectionNo"	type="text" class="form-control" id="connectionNo"	maxlength="10"></form:input>
												
											</div>
											<label class="col-sm-1 control-label required-control"><spring:message text="Bill Number" code=""></spring:message></label>
				<div class="col-sm-4">
					<form:input path="billNumber"	type="text" class="form-control" id="billNumber"	maxlength="500"></form:input>
				</div>
										
			   </div>
					      
					        <div class="text-center padding-10">
			                	<button type="button" class="btn btn-success"
				           onclick="validateCcnAndBillNumber()" id="findCCn"><spring:message text="Get Details" code=""/></button>
			          </div>
			          
			          <div class="panel panel-default">
			          	 <div class="form-group padding-top-10" style="text-align:center;">
						<tr style="text-align:center;" ><div style="text-align:center;"><spring:message code="NoticeFor3.1D2.tital.text1" text=""/></div></br>
					 <div style="text-align:center;"><spring:message code="NoticeFor3.1D2.tital.text2" text=""/></div></tr>
					 <tr style="text-align:center;" ><div style="text-align:center;"><spring:message code="NoticeFor3.1D2.tital.text3" text=""/></div></tr>
					 </div>
					 
					  <div class="form-group">
					  <div class="col-sm-8"></div>
					  <div class="col-sm-4">
		<textarea id="wardAddress1"  style='font-size: 14px;' readonly='true' rows="4" cols="50">${command.wardAddress1}</textarea>
				<p><spring:message	code="NoticeFor3.1D2.officeAddress.text4" text="" ></spring:message>
						<form:input path="wardEmail"  name="" type="text"  id="wardEmail" value="${command.wardEmail}" disabled="true"></form:input>
						</p></br>
				<p><spring:message	code="NoticeFor3.1D2.officeAddress.text5" text="" ></spring:message>
			<form:input path="wardPhoneNumber"  name="" type="text"  id="wardPhoneNumber" value="${command.wardPhoneNumber}" disabled="true"></form:input>
					</p>							
					</div>
					</div>
					
					<div  class="form-group">
					<div class="col-sm-4" style="text-align:left;"> <spring:message	code="NoticeFor3.1D2.to.text1" text="" ></spring:message>
					<p><textarea id=csName  style='font-size: 14px;' readonly='true' rows="2" cols="50">${command.csName}</textarea>
					<%-- <form:input path="csName"  name="" type="text"  id="csName" value="${command.csName}" disabled="true"></form:input> --%></p></br>											
				<textarea id="address1"  style='font-size: 14px;' readonly='true' rows="4" cols="50">${command.address}</textarea>							
					</div>
					<div class=" col-sm-8"></div>
					</div>
					
					<div  class="form-group">
					<div class="col-sm-6" style="text-align:right;">
					<spring:message		code="NoticeFor3.1D2.sub.text1" text="" ></spring:message>
					</div>						
					<div class="col-sm-6" style="text-align:center;">
					<p><form:input path="meterNo"  name="" type="text"  id="meterNo" value="${command.meterNo}" disabled="true"></form:input>
					<%-- <textarea id="address"  style='font-size: 14px;' readonly='true' rows="2" cols="50">${command.meterNo}</textarea> --%>
					<spring:message		code="NoticeFor3.1D2.sub.text2" text="" ></spring:message>
					<form:input path="connectionNo"  name="" type="text"  id="connectionNo" value="${command.connectionNo}" disabled="true"></form:input>
					<%-- <textarea id="address"  style='font-size: 14px;' readonly='true' rows="2" cols="50">${command.connectionNo}</textarea> --%>
					<spring:message		code="NoticeFor3.1D2.sub.text3" text="" ></spring:message></p>
					</div>
					</div>
					
					<div  class="form-group">
					<div class="col-sm-3" style="text-align:center;"></div>
					<div class="col-sm-9" style="text-align:left;">
					<spring:message		code="NoticeFor3.1D2.ref.text1" text="" ></spring:message>
					</div>						
					</div>
					
					<div class="form-group">
					
					<div class="col-sm-2"  style="text-align:right;"><spring:message
													code="NoticeFor3.1D2.sir.text1" text="" ></spring:message></br></br>
					</div>
					<div class="col-sm-10"></div>
					</div>
					
					 <div class="form-group">
					<div class="col-sm-1"></div>
					<div class="col-sm-11">
					<div class="col-sm-2"></div>
					<p><spring:message	code="NoticeFor3.1D2.info.text1" text="" ></spring:message>
					<form:input path="meterSize" name="" type="text" 
					 id="meterSize" value="${command.meterSize}" disabled="true"></form:input>
					 <spring:message	code="NoticeFor3.1D2.info.text2" text="" ></spring:message>
					 <form:input path="connectionNo" name="" type="text" 
					 id="connectionNo" value="${command.connectionNo}" disabled="true"></form:input>
					  <spring:message	code="NoticeFor3.1D2.info.text3" text="" ></spring:message>
					  <form:input path="folio" name="" type="text" 
					 id="folio" value="${command.folio}" disabled="true"></form:input>
					 <spring:message	code="NoticeFor3.1D2.info.text4" text="" ></spring:message>
					 <form:input path="meterNo" name="" type="text" 
					 id="meterNo" value="${command.meterNo}" disabled="true"></form:input>
					  <spring:message	code="NoticeFor3.1D2.info.text5" text="" ></spring:message>
					  <form:input path="mmMaker" name="" type="text" 
					 id="mmMaker" value="${command.mmMaker}" disabled="true"></form:input>
					 <spring:message	code="NoticeFor3.1D2.info.text6" text="" ></spring:message>
					  <form:input path="bmTodt" name="" type="text" 
					 id="bmTodt" value="${command.bmTodt}" disabled="true"></form:input>
					  <spring:message	code="NoticeFor3.1D2.info.text7" text="" ></spring:message>
					   <form:input path="period" name="" type="text" 
					 id="period" value="${command.period}" disabled="true"></form:input>
					 <spring:message	code="NoticeFor3.1D2.info.text8" text="" ></spring:message>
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
								<form:checkbox path="conditionNo" value="Y/1" id="condNo1" />
						</div>
                           </div>
                           
                            <div  class="form-group">
					 <div class="col-sm-2" style="text-align:right;"><spring:message	code="" text="b)" ></spring:message></div>
					 <div class="col-sm-4"  style="text-align:left;">
					<spring:message	code="NoticeFor3.1D2.checkbox.b" text="" ></spring:message>
							</div>
							<div class="col-sm-6"  style="text-align:center;">
								<form:checkbox path="conditionNo2" value="Y/2" id="condNo2" />
						</div>
                        </div>
                        
                         <div  class="form-group">
					 <div class="col-sm-2" style="text-align:right;"><spring:message	code="" text="c)" ></spring:message></div>
					 <div class="col-sm-4"  style="text-align:left;">
					<spring:message	code="NoticeFor3.1D2.checkbox.c" text="" ></spring:message>
							</div>
							<div class="col-sm-6"  style="text-align:center;">
								<form:checkbox path="conditionNo3" value="Y/3" id="condNo3" />
						</div>
                        </div>
                        
                         <div  class="form-group">
					 <div class="col-sm-2" style="text-align:right;"><spring:message	code="" text="d)" ></spring:message></div>
					 <div class="col-sm-4"  style="text-align:left;">
					<spring:message	code="NoticeFor3.1D2.checkbox.d" text="" ></spring:message>
							</div>
							<div class="col-sm-6"  style="text-align:center;">
								<form:checkbox path="conditionNo4" value="Y/4" id="condNo4" />
						</div>
                        </div>
                        
                          <div  class="form-group">
					 <div class="col-sm-2" style="text-align:right;"><spring:message	code="" text="e)" ></spring:message></div>
					 <div class="col-sm-4"  style="text-align:left;">
					<spring:message	code="NoticeFor3.1D2.checkbox.e" text="" ></spring:message>
							</div>
							<div class="col-sm-6"  style="text-align:center;">
								<form:checkbox path="conditionNo5" value="Y/5" id="condNo5" />
						</div>
                        </div>
                        
                         <div  class="form-group">
					 <div class="col-sm-2" style="text-align:right;"><spring:message	code="" text="f)" ></spring:message></div>
					 <div class="col-sm-4"  style="text-align:left;">
					<spring:message	code="NoticeFor3.1D2.checkbox.f" text="" ></spring:message>
							</div>
							<div class="col-sm-6"  style="text-align:center;">
								<form:checkbox path="conditionNo6" value="Y/6" id="condNo6" />
						</div>
                        </div>
                        
                         <div  class="form-group">
					  <div class="col-sm-2" style="text-align:right;"><spring:message	code="" text="g)" ></spring:message></div>
					 <div class="col-sm-4"  style="text-align:left;">
					 
					<form:input name="" type="text" class="form-control" path="conditionValue7" id="conditionValue7" maxlength="100"></form:input>
							</div>
							<div class="col-sm-6"  style="text-align:center;">
								<form:checkbox path="conditionNo7" value="Y/7" id="condNo7" />
						</div>
                        </div>
                        
                         <div  class="form-group">
					 <div class="col-sm-2" style="text-align:right;"><spring:message	code="" text="h)" ></spring:message></div>
					 <div class="col-sm-4"  style="text-align:left;">
					 
					<form:input name="" type="text" class="form-control" path="conditionValue8" id="conditionValue8" maxlength="100"></form:input>
							</div>
							<div class="col-sm-6"  style="text-align:center;">
								<form:checkbox path="conditionNo8" value="Y/8" id="condNo8" />
						</div>
                        </div>
						<!-- check box end  -->							
								
					<div  class="form-group">
					 <div class="col-sm-1"></div>
					 <div class="col-sm-11">							
					<p><spring:message	code="NoticeFor3.1D2.info.text9" text="" ></spring:message></p></br>
                     	</br>						
						</div>
					</div> 	
					
					<div  class="form-group">
					 <div class="col-sm-1"></div>
					 <div class="col-sm-11">							
					<p><spring:message	code="NoticeFor3.1D2.info.text10" text="" ></spring:message></p></br>
                     	</br>						
						</div>
					</div> 
					
					<div  class="form-group">
					 <div class="col-sm-1"></div>
					 <div class="col-sm-11">							
					<p><spring:message	code="NoticeFor3.1D2.info.text11" text="" ></spring:message></p></br>
                     	</br>						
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
					<button type="button" class="btn btn-success" title="Submit" onclick="getNoticeFor3PointD2(this)" id="submitBtn">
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
		