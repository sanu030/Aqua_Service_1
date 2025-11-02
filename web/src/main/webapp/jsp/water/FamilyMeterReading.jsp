<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>

<link href="css/menu/ui.dynatree.css" rel="stylesheet" type="text/css">
<script type="text/javascript" src="js/menu/jquery.dynatree.js"></script>

<script>

function displayErrorMsgs(errorList){
	
	var errMsg = '<ul>';
	var errMsg = '<button type="button" class="close" aria-label="Close" src="css/images/close.png" onclick="closeOutErrBox()"><span aria-hidden="true">&times;</span></button><ul>';
	$.each(errorList, function(index) {
		errMsg += '<li><i class="fa fa-exclamation-circle"></i> &nbsp;' + errorList[index] + '</li>';
	});

	errMsg += '</ul>';
	$("#errorDiv").html(errMsg);
	$("#errorDiv").show();
	$("html, body").animate({ scrollTop: 0 }, "slow");
	return false;
}
function getData(connectionNumber,csIdn){
	var requestUrl = "MeterReading.html?getFamilyIndividualData";
	var errorList = [];
	//var requestData = __serializeForm("#meterReadingForm");
	var requestData = {
			"csCcn":connectionNumber,
			"csIdn":csIdn};
	 
	var ajaxResponse = __doAjaxRequest(requestUrl, 'POST', requestData, false, 'json');
	if(ajaxResponse.cmrCcnId==null){
		errorList.push("Previous meter cycle or previous bill not generated."); 
		displayErrorMsgs(errorList);
	}else{
	$("#folio").val(ajaxResponse.folio);
	$("#csccn").val(connectionNumber);
	$("#lastMtrRead").val(ajaxResponse.cmrPrevRdg);
	$("#prevMtrStatus").val(ajaxResponse.prevMtrStatus);
	$("#gapCode").val(ajaxResponse.prevGap);
	$("#prevDate").val(ajaxResponse.prevDate);
	$("#cutRestoreFlag").val(ajaxResponse.cutRestoreFlag);

	$("#mrdMtrread").val(ajaxResponse.mtrRead);
	$("#mtrStatus").val(ajaxResponse.cpdMetStatus);
	//Start Mobile Meter Reading E#83721
	$("#mblMeterReadingDate").val(ajaxResponse.mblMeterReadingDate);
	$("#geoCodes").val(ajaxResponse.geoCodes);
	$("#remarks").val(ajaxResponse.remarks);
	$("#filePath").attr("src", ajaxResponse.filePath);
	//End Mobile Meter Reading E#83721

	$("#cmrNoOfDays").val(ajaxResponse.cmrNoOfDays);
	$("#cmrConsumption").val(ajaxResponse.cmrConsumption);
	$("#cpdGap").val(ajaxResponse.cpdGap);
	$("#waterCharges").val(ajaxResponse.waterCharges);
	$("#gapCode").val(ajaxResponse.prevGap);
	$("#extraConsumption").val(ajaxResponse.extraConsumption);
	$("#billedConsumption").val(ajaxResponse.billedConsumption);
	
	var meterStat= ajaxResponse.meterStatus;
	if(meterStat == 'EXM' || meterStat == 'MMR' ||	meterStat == 'RVS' ||	meterStat == 'TPR' || meterStat == 'MOK' ||
			meterStat == 'MOT' || meterStat == 'COF' ||	meterStat == 'NOM' || meterStat == 'MLS') {
		$("#c01Flag").prop("checked",false);	
		$("#c01Flag").attr("disabled", true);
		$("#c01Flag").val("N");
	}else{			
		$("#c01Flag").prop("checked", false);	
		$("#c01Flag").attr("disabled", false);	
		$("#c01Flag").val("");
	}
	
	$("#orgnlC01Flag").val(ajaxResponse.c01Flag1);	
if(ajaxResponse.selectedFlag==='S'){
	$("#proceed").hide();
}else{
	$("#proceed").show();
}
	

	var mtrStatus=ajaxResponse.meterType;
	var cutflag=ajaxResponse.cutRestoreFlag;
	
	if(mtrStatus==='NMR' || cutflag==='C' || cutflag==='P'){
		$("#mtrStatus").prop( "disabled", true );
		$("#mtrStatus").val(ajaxResponse.cpdMetStatus);
	}else{
		$("#mtrStatus").prop( "disabled", false );
		}
	if(ajaxResponse.cofFlag==='COF'|| mtrStatus==='NMR' ){
		$("#mrdMtrread").val(ajaxResponse.mtrRead).prop( "readonly", true );
	}else{
		$("#mrdMtrread").prop( "readonly", false );
		}
	
	$("#saveFAmily").hide();
	}
}

/* function vieAndProceed(){
	

var csIdn =	$('#hiddenCsidn').val();
	
	$("#errorDiv").html('');
	$("#errorDiv").hide();

	var errMsg = '<ul>';
	var errMsg = '<button type="button" class="close" aria-label="Close" src="css/images/close.png" onclick="closeOutErrBox()"><span aria-hidden="true">&times;</span></button><ul>';
	var requestUrl = "MeterReading.html?proceedFamilyCalculation";
	 var mtrStatus=$("#mtrStatus").val();
		 var reading=$("#mrdMtrread").val();
			 var date=$("#mrdDate").val();

if(mtrStatus==null || mtrStatus==0 || reading==null || reading=='' || date==null || date=='' ){
	errMsg += '<li><i class="fa fa-exclamation-circle"></i>  Please enter all required fields </li>';
	$("#errorDiv").html(errMsg);
	$("#errorDiv").show();
	$("html, body").animate({ scrollTop: 0 }, "slow");
}
			 
else{
	var requestData = {
			"csIdn":csIdn,
			"mtrStatus":mtrStatus,
			"reading":reading,
			"readingDate":date
			};
	var ajaxResponse = __doAjaxRequest(requestUrl, 'POST', requestData, false, 'json');
	if(ajaxResponse){
		var a=true;
	
		$.each(ajaxResponse.error, function(index) {
			a=false;
			errMsg += '<li><i class="fa fa-exclamation-circle"></i> &nbsp;' + ajaxResponse.error[index] + '</li>';
		});
		errMsg += '</ul>';
		if(a){
			$("#cmrNoOfDays").val(ajaxResponse.cmrNoOfDays);
			$("#cmrConsumption").val(ajaxResponse.cmrConsumption);
			$("#cpdGap").val(ajaxResponse.cpdGap);
			$("#waterCharges").val(ajaxResponse.waterCharges);
			$("#gapCode").val(ajaxResponse.prevGap);
			$("#extraConsumption").val(ajaxResponse.extraConsumption);
			$("#saveFAmily").show();
		}else{
			$("#errorDiv").html(errMsg);
			$("#errorDiv").show();
			$("html, body").animate({ scrollTop: 0 }, "slow");
			}
	}
}
}
 */
function saveDataFamily(){
	 var negCsmp=$('#negativeConsumption').val();
	 if(negCsmp==='Y'){
		 saveFamilyAlertMOK();
	 }
	 else{
		 saveFamilyReadingDAta()
	 }
}
 function saveFamilyReadingDAta(){
	   /*  var errorList = []; */
	   
		var csIdn =	$('#hiddenCsidn').val();
		var requestUrl = "MeterReading.html?saveReadingAndBill";
		var isupdated = 'false';
		var requestData = {
				"csIdn":csIdn,
				"isupdated" : isupdated
		};
		var ajaxResponse = __doAjaxRequest(requestUrl, 'POST', requestData, false, 'json');
		
		/* if(ajaxResponse==false){
			errorList.push(getLocalMessage("Meter.Reading.Watercharges.Validation"));
			$("#errorDiv").show();
			displayErrorsOnPage(errorList);
		}else{
			saveConn();
			$("#saveFAmily").hide();
			$("#proceed").hide();
		} */
		
		
		if(ajaxResponse){
			saveConn();
			$("#saveFAmily").hide();
			$("#proceed").hide();
		}

		
		
	}

 function saveConn(){
	 var	errMsgDiv		=	'.msg-dialog-box';
		var message='';
		var cls1 = 'Proceed';
		message	+='<h4 class=\"text-center text-blue-2 padding-10\">Record saved successFully</h4>';
		 message	+='<div class=\'text-center padding-bottom-10\'>'+	
		' <input type=\'button\' value=\''+cls1+'\'  id=\'btnNo\' class=\'btn btn-blue-2 \'    '+ 
		' onclick="closeWindow()"/>'+ 
		'</div>';

		$(errMsgDiv).addClass('ok-msg').removeClass('warn-msg'); 
		$(errMsgDiv).html(message);
		$(errMsgDiv).show();
		$('#btnNo').focus();
		showModalBoxWithoutClose(errMsgDiv);
 }
 
 function closeWindow(){
		$('.child-popup-dialog').hide();
		disposeModalBox();
		$.fancybox.close();
	
}

 function saveFamilyAlertMOK(){
	 var	errMsgDiv		=	'.msg-dialog-box';
		var message='';
		var cls = 'Yes';
		var cls1 = 'No';
		message	+='<h4 class=\"text-center text-blue-2 padding-10\">Calculated consumption is -ve.Do you want to save</h4>';
		 message	+='<div class=\'text-center padding-bottom-10\'>'+	
		'<input type=\'button\' value=\''+cls+'\'  id=\'btnNo\' class=\'btn btn-blue-2 \'    '+ 
		' onclick="saveFamilyReadingDAta()"/>'+
		' <input type=\'button\' value=\''+cls1+'\'  id=\'btnNo\' class=\'btn btn-blue-2 \'    '+ 
		' onclick="closeWindow()"/>'+ 
		'</div>';

		$(errMsgDiv).addClass('ok-msg').removeClass('warn-msg'); 
		$(errMsgDiv).html(message);
		$(errMsgDiv).show();
		$('#btnNo').focus();
		showModalBoxWithoutClose(errMsgDiv);
 }

 
function viewDetailsFamily(){
	var csCcn =	$('#hiddenCsccn').val();
	
	viewDetails(csCcn);
}

$(function() {
	$("#mtrStatus").change(function() {
		var element = $(this);
		var meterStatus = $('option:selected', this).prop('text');
		if (meterStatus == 'EXM' ||meterStatus == 'MMR' ||meterStatus == 'RVS' ||meterStatus == 'TPR'
			||meterStatus == 'MOK' ||meterStatus == 'MOT' ||meterStatus == 'COF' || meterStatus == 'NOM'|| meterStatus == 'MLS') {
			$("#c01Flag").prop("checked", false);
			$("#c01Flag").attr("disabled", true);
			$("#c01Flag").val("N");
		} else {
			$("#c01Flag").attr("disabled", false);
			$("#c01Flag").val("");
		}

	});
});

</script>
<ul>
			<c:forEach var="node" items="${node}" varStatus="status">
						
				<li id="${node.csIdn}" class="folder">
					<!-- <div class="table-responsive max-height-300 padding-top-10"> -->
						<!-- <div class="panel panel-default">
							<div class="panel-heading">
								<h4 class="panel-title"> -->
									<a 
									target="${node.csIdn}"	href="${node.csCcn}" onclick="getData('${node.csCcn}','${node.csIdn}');" > <spring:message
											code="" text="${node.csCodDwzId3}/${node.csCcn}(${node.csCcnStatus})" />
									</a>
							<%-- 	</h4>
							</div>
							
							<div id="waterconnectiondetails${node.csIdn}" class="panel-collapse collapse">
								<div class="panel-body"> --%>
							 
							
							<!-- </div> -->
					<!-- 		</div>
							</div>
							</div>
							 -->
								
				
						<c:set value="${node.parentList}" var="node" scope="request"/>	
							<jsp:include page="FamilyMeterReading.jsp"></jsp:include>
					</li>		
				</c:forEach>
		</ul>					
