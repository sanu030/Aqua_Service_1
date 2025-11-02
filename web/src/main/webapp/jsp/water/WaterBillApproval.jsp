<div id="onlineServices" title="D2K Application" style="display: none"
	class="leanmodal"></div>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<link href="assets/libs/jquery-datatables/css/dataTables.bootstrap.css" rel="stylesheet" type="text/css" />
<script src="assets/libs/jquery-datatables/js/jquery.dataTables.min.js"></script>
<script src="assets/libs/jquery-datatables/js/dataTables.bootstrap.js"></script>

<style>
.highlight { background-color: #fc8535c4 !important; }
.sloading{
width: 100px;
height: 100px;
background: #fff;
text-align: center;
vertical-align: middle;
line-height: 90px;
position: absolute;
top: 47%;
left: 47%;
border: 5px solid #7b7b7b;
display: none;
z-index: 99999;
border-radius: 10px;
-webkit-box-shadow: 0px 0px 3px 2px #7b7b7b;
box-shadow: 0px 0px 3px 2px #7b7b7b;
}
#sdiv{
position: fixed;
display: none;
width: 100%;
height: 100%;
top: 0;
left: 0;
right: 0;
bottom: 0;
background-color: rgba(0,0,0,0.2);
z-index: 2;
}
</style>
<script type="text/javascript">
       var numberOfOccuernc=0;
    /* used for show applications on dash board */
    $(document).ready(function(){

    	$("#billapprovaldatatables").dataTable({ "oLanguage": { "sSearch": "" } ,
    		 "aLengthMenu": [ [5, 10, 15, -1], [5, 10, 15, "All"] ],
    		 "iDisplayLength" : 5, 
    		  "bInfo" : true,
    		  "lengthChange": true 
    		});
    	

    	$('#selectall').click(function(event) {
			if (this.checked) {
				$('.checkall').each(function() {
					this.checked = true;
				});
			} else {
				$('.checkall').each(function() {
					this.checked = false;

				});
			}
		});

		$('.checkall').on('click', function() {
			if ($('.checkall:checked').length == $('.checkall').length) {
				$('#selectall').prop('checked', true);
			} else {
				$('#selectall').prop('checked', false);
			}

		});
		var ward2=$("#selectedward2").val();
		if(ward2 != "" && ward2 != null  ){
			$("#selectedward").val(ward2);
		}
    }); 

function saveApprovedData(element,dsgName,binderNO){
	$("#errorDiv").html('');
	$("#errorDiv").hide();
	var notChecked=true;
	 $('.checkall').each(function() {
		 if (this.checked) {
			 notChecked=false;
		 }
     });
    if(notChecked){
    var errMsg = '<ul>';
    	var errMsg = '<button type="button" class="close" aria-label="Close" src="css/images/close.png" onclick="closeOutErrBox()"><span aria-hidden="true">&times;</span></button><ul>';
   		 errMsg += '<li><i class="fa fa-exclamation-circle"></i> Please select atleast one record. </li>';
    	$("#errorDiv").html(errMsg);
    	$("#errorDiv").show();
    	$("html, body").animate({ scrollTop: 0 }, "slow"); 
    }
    else{
    	$('#billapprovaldatatables').DataTable().destroy();
    	numberOfOccuernc++;
    	var ward = $("#selectedward").val();
    	/* var binderNo = $("#selectedbinder").val(); */
		 saveOrUpdateForm(element,"saved successfully!", 'WaterBillApproval.html?approvalData&desgCode='+dsgName+'&flag=N&isBaseUrl=Y&binderNo='+binderNO+'&wardName='+ward,'billApproved'); 
		 /* saveOrUpdateForm(element,"saved successfully!", 'WaterBillApproval.html?binderList&isBaseUrl=Y','billApproved');*/
		 if(binderNO != ""){
		 getBillAprovalData(dsgName,'N',binderNO,ward);
		 }
		 $("#selectedward").val(ward);
		
		
    }
}
    
function viewForRejection(id){
	var requestData = {"cnsId":id};
	var URL = 'WaterBillApproval.html?viewForRejection';
	var returnData =__doAjaxRequest(URL,'POST',requestData, false);
	$(formDivName).html(returnData);
}

function viewDetails(id)
{
	var requestData = {"id":id
	};
	var returnData =__doAjaxRequest('WaterBillApproval.html?viewDetails','POST',requestData, false,'html');
	openPopupWithResponse(returnData);
	return false;
}

function vieRejectionHistory(cmrCcnId,meterid,locId){
	
	var requestData = {"ccnId":cmrCcnId,
			"meterId":meterid,
			"locId":locId};
	var URL = 'WaterBillApproval.html?getRejectedHistory';
	var returnData =__doAjaxRequest(URL,'POST',requestData, false);
	 window.open('./'+returnData,'_blank',false);	
	 return false;
}


function selectedRow(){		
	var result='Y';
    $('#billapprovaldatatables tr').click(function () {	
    	     
    var selected = $(this).hasClass("highlight");
    if(result=='Y'){
	if(selected){
		$(this).removeClass("highlight");
		result='N';
	}else{
		$(this).addClass("highlight");
		result='N';
		}
    }
	 });
}

function getBillAprovalData(designationCode, authFlag,binderNo,ward) {
	
	var data = {
		"desgCode" : designationCode,
		"flag" : authFlag,
		"binderNo" : binderNo,
		"wardName" : ward
	};
	var ward = $("#selectedward").val();
	$('#billapprovaldatatables').DataTable().destroy();
	var response = __doAjaxRequest('WaterBillApproval.html?approvalData',
			'post', data, false, 'html');
	if(numberOfOccuernc > 0){
		$('.content').html(response);
	}else{
		$('.content').html(response);
	}
	 $('.content').show();
	 $("#selectedward").val(ward);
	 
	return false;
}

function onBinderApprovalData(dsgName){
	var binderNo = $("#selectedbinder").val();
	var ward = $("#selectedward").val();
	 $('#billapprovaldatatables').DataTable().destroy(); 
	getBillAprovalData(dsgName,'N',binderNo,ward);
	/* saveOrUpdateForm(element,"saved successfully!", 'WaterBillApproval.html?approvalData&desgCode='+dsgName+'&flag=N&isBaseUrl=Y','billApproved'); */
	$("#selectedward").val(ward);
}

function onWardBinderList(dsgName){
	var ward = $("#selectedward").val();
	if(ward != ""){
	 onBinderList(ward,dsgName);
	}
	/* saveOrUpdateForm(element,"saved successfully!", 'WaterBillApproval.html?approvalData&desgCode='+dsgName+'&flag=N&isBaseUrl=Y','billApproved'); */
}
function onBinderList(ward,designationCode){
	
	var data = {
			"wardName" : ward,
			"desgCode" : designationCode
		};
	 var ajaxResponse = __doAjaxRequest(
			"WaterBillApproval.html?binderList", 'POST', data, false, 'html');
	
	$('.content').html(ajaxResponse);
	$('.content').show();
	
	return false;
}

</script>

<div class="content">
	<div class="widget">
	<div class="widget-header"></div> 
			<div class="widget-content padding">
			 <div class="widget">
			<div class="widget-content padding">
			<form:form action="WaterBillApproval.html" method="post" id="WaterBillApproval1">
				<jsp:include page="/jsp/tiles/validationerror.jsp" />
				<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv"></div>
				<div class="col-sm-4 ">
				             	<c:if test="${command.wardList[0] ne null}">
				             	<label class="control-label col-sm-2"><span>Ward List</span></label>
							 <form:select path="wardName" onchange="factoryLoader('onWardBinderList', '${userSession.getCurrent().getEmployee().getDesignation().getDsgshortname()}')" cssClass="form-control"
									class="form-control mandColorClass" id="selectedward" data-rule-required="true">
									<form:option value="">Select</form:option>
									  <c:forEach items="${command.wardList}" var="ward">  
										 <form:option value="${ward}">${ward}</form:option>
										  </c:forEach>  

							</form:select> 
							<form:hidden path="" id="selectedward2" value="${command.wardName}"/>
							</c:if>
							</div>
				<div class="col-sm-4 ">
				             	<c:if test="${command.binderList[0] ne null}">
				             	<label class="control-label col-sm-2"><span>Binder List</span></label>
							 <form:select path="binderNo" onchange="factoryLoader('onBinderApprovalData', '${userSession.getCurrent().getEmployee().getDesignation().getDsgshortname()}')" cssClass="form-control chosen-select-no-results"
									class="form-control mandColorClass" id="selectedbinder" data-rule-required="true">
									<form:option value="">Select</form:option>
									  <c:forEach items="${command.binderList}" var="binder">  
										 <form:option value="${binder}">${binder}</form:option>
										  </c:forEach>  

							</form:select> 
							</c:if>
							</div>
							
							</form:form>
							</div>
							</div> 
			<form:form action="WaterBillApproval.html" method="post" id="WaterBillApproval">
				<jsp:include page="/jsp/tiles/validationerror.jsp" />
				<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv"></div>
				
				
							
							
		<div class="clear table-responsive ">	
		<table class="table table-striped table-bordered " id="billapprovaldatatables" >
		<thead>
		<tr>
		<th width="20"><spring:message code="water.binder.folio"/></th>
		<th width="70"><spring:message code="water.ConnectionNo"/></th>
		<th width="70"><spring:message code="" text="CCN Link"/></th>
		<th width="70"><spring:message code="" text="Connection Status"/></th>
		<%-- <th width="180"><spring:message code="water.consumerName"/></th>
		<th width="100"><spring:message code="water.meterDet.metNo"/></th> --%>
		<th width="100"><spring:message code="water.meterReading.PreviousReading"/></th>
		<th width="100"><spring:message code="water.meterReading.PreviousReadingDate"/></th>
		<th width="100"><spring:message code="water.meterReading.CurrentReading"/></th>
		<th width="100"><spring:message code="" text="Current Reading Date"/></th>
		<th width="80"><spring:message code="water.meterReading.Consumption"/></th>
		<th width="80"><spring:message code="" text="Consumption Billed"/></th>
		<th width="80"><spring:message code="helpdesk.meterreading.25/100Extraconsumption" text="" /></th>  <%--Enhancement #151860 --%>
		<th width="80"><spring:message code="water.meterReading.GapCode"/></th>
		<th width="80"><!--<label class="checkbox-inline"> <input
										type="checkbox" id="selectall" /> 
									<b> --><spring:message code="" text="Approve" /><!-- </label> --></th>
		<th width="80"><spring:message code="" text="View and Reject"/></th>
		<th width="80"><spring:message code="" text="View Rejection History"/></th>
		</tr>
		</thead>
		<tbody>
		<c:forEach items="${command.readingList}" var="meterData" varStatus="status">
		<tr>
		<td>
		${meterData.binder}/${meterData.folio}
		</td>
		<td>
<a  href="" onclick="return viewDetails('${meterData.csmrInfoDto.csCcn}')">${meterData.csmrInfoDto.csCcn}</a>
		</td>
		<td>
		${meterData.csmrInfoDto.csLink}
		</td>
		<td>
		${meterData.csmrInfoDto.csCcnStatus}
		</td>
		<td>
		${meterData.cmrPrevReading}
		</td>
		<td>
		${meterData.prevDate}
		</td>
		<td>
		<fmt:formatNumber type="number" value="${meterData.cmrLstRdg}" groupingUsed="false" maxFractionDigits="0" minFractionDigits="0" var="reading"/>
		
		${reading}
		</td>
		<td>
		<fmt:formatDate pattern="dd/MM/yyyy" value="${meterData.cmrLstReadingDate}" />
		
		</td>
		<td>
		<fmt:formatNumber type="number" value="${meterData.cmrConsumption}" groupingUsed="false" maxFractionDigits="0" minFractionDigits="0" var="consumption"/>
		
		${consumption}
		
		</td>
		<td>
		<fmt:formatNumber type="number" value="${meterData.billedConsumption}" groupingUsed="false" maxFractionDigits="0" minFractionDigits="0" var="billconsumption"/>
		
		${billconsumption}
		
		</td>
		 <td style="color:red">${meterData.extraConsumption}</td>  <%-- Enhancement #151860 --%>
		<td>
		${meterData.cpdGap}
		</td>
		<td>
		<label class="checkbox margin-left-20" ><form:checkbox
												path="readingList[${status.index}].selectedFlag" value="Y" 
												cssClass="checkall" id="${status.index}" onClick="selectedRow()" /></label>
		</td>
		<td class="text-center">
		<button type="button" class="btn btn-primary btn-sm" onClick="viewForRejection(${meterData.cmrCcnId})"  title="View">
			<i class="fa fa-eye" aria-hidden="true"></i></button>
		</td>
		<td class="text-center">
		<a  href="" onclick="return vieRejectionHistory(${meterData.cmrCcnId},${meterData.cmrId},${meterData.csmrInfoDto.locId})"><i class="fa fa-history" aria-hidden="true"></i></a>
		</td>
		</tr>
		</c:forEach>
		</tbody>
		</table>
		</div>
	
		<div class="text-center" id="divApprovalSubmit">
			<button type="button" class="btn btn-success"
				onclick="saveApprovedData(this,'${userSession.getCurrent().getEmployee().getDesignation().getDsgshortname()}','${userSession.getCurrent().getBinderNo()}')" id="approve">
				<spring:message code="" text="Approve"/>
			</button>
		</div>
		
		
		</form:form>
    	</div>
</div>
</div>


