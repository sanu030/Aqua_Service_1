<div id="onlineServices" title="D2K Application" style="display: none"
	class="leanmodal"></div>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>

<script type="text/javascript" src="js/mainet/validation.js"></script>
<link href="assets/libs/jquery-datatables/css/dataTables.bootstrap.css"
	rel="stylesheet" type="text/css" />
<script src="assets/libs/jquery-datatables/js/jquery.dataTables.min.js"></script>
<script src="assets/libs/jquery-datatables/js/dataTables.bootstrap.js"></script>

<style>
/* Bootstrap Cards */
.card {
	background-color: #fff;
	border: 1px solid #848484;
	border-radius: 5px;
	margin-bottom: 20px;
}

.card>.card-header, .card>.card-footer {
	color: #4b4b4b;
	background-color: #eeeeee;
}

.card .card-header {
	border-radius: 5px 5px 0 0;
	border-bottom: 1px solid #848484;
	padding: 10px;
	text-align: center;
	font-weight: bold;
}

.card .card-body {
	display: table;
	width: 100%;
	padding: 12px;
	height: 150px;
	overflow: scroll;
}

.card>.card-footer {
	border-radius: 0px 0px 5px 5px;
	border-top: 1px solid #848484;
	padding: 10px;
}
.tab-content .card-body table tbody tr td{
	cursor: pointer;
}
.tab-content .card-body table tbody tr:hover{
	color: rgba(0, 120, 255, 1);
	background-color: rgba(0, 120, 255, 0.2);
}

.my-custom-scrollbar {
  position: relative;
  height: 150px;
  overflow: auto;
}
.table-wrapper-scroll-y {
  display: block;
}

</style>


<script type="text/javascript">
	/* used for show applications on dash board */
	$(document).ready(function() {
		
		//callLoader();
		
		
     $('#loadingPage').show();
     $("#approvalTable").hide();	
		    $('#approvalAqua').hide();
		   $('#rejectedTask').hide();
	     	//$("#menu4").hide();
		    if ($("#resulrMap").val() == "" && $("#firstCall").val()!='Y') {
				callMyTask();
				//getBillAprovalCount();
				return false;
			} 
			$('#menu1').show();
			$('.fancybox').fancybox();
			
			return false;
	});


	function callLoader(){
		
 	  var obj ='.error-dialog';
	      var loading	 ='<img src=\'css/images/loader.gif\' title=\'Loading...\' alt=\'Loading...\' />';
		  $(obj).addClass('ajaxloader').addClass('login-loader').fadeIn('slow');
		  $(obj).html(loading);
		  showModalBoxWithoutClose(obj); 
		}
	function callMyTask() {		 
		
		var ajaxResponse = __doAjaxRequest(
				"DeptDashBoard.html?getGridDataList", 'POST', {}, false);
		$("#menu1").html(ajaxResponse);
		$('#loadingPage').hide();
		//$.fancybox.close();
		//$("#menu4").hide();
		
		
	}

	/* used for take action against application on dash board */
	function callService(appNo, serviceId, url, taskId, workflowId, taskName,refNo) {
		var data = {};
		data.appNo = appNo;
		data.taskId = serviceId;
		data.actualTaskId = taskId;
		data.workflowId = workflowId;
		data.taskName = taskName;
		data.refNo = refNo;
		var response = __doAjaxRequest(url + '?showDetails', 'post', data,
				false, 'html');
		$('#taskDiv').html(response);
	}

	/* used for show application history #2264 task changes*/
	function dashboardViewHistory(appId, servName, appDate, workflowReqId) {
		var divName = '#dashBoardDiv';
		var requestData = {
			"appId" : appId,
			"appDate" : appDate,
			"servName" : servName,
			"workflowReqId" : workflowReqId
		};
		var response = __doAjaxRequest(
				'DeptDashBoard.html?viewFormHistoryDetails', 'post',
				requestData, false, 'html');
		$('#taskDiv').html(response);
	}

	function getBillAprovalData(designationCode, authFlag) {
		
		var data = {
			"desgCode" : designationCode,
			"flag" : authFlag
		};
		var response = __doAjaxRequest('WaterBillApproval.html?approvalData',
				'post', data, false, 'html');
		$('#approvalView').removeClass('ajaxloader');
		$('#approvalView').html(response);
		$('#approvalAqua').show();
		$('#menu1').hide();
		$('#rejectedTask').hide();
		$("#approvalTable").hide();
		return false;
	}
	
function getLegalNoticeApproval(designationCode) {
		
		var data = {
			"desgCode" : designationCode
		};
		var response = __doAjaxRequest('LegalNotice.html?approvalData',	'post', data, false, 'html');
		$('#approvalView').removeClass('ajaxloader');
		$('#approvalView').html(response);
		$('#approvalAqua').show();
		$('#menu1').hide();
		$('#rejectedTask').hide();
		$("#approvalTable").hide();
		return false;
	}
	
	function getMyTaskBPMN() {
		
		callMyTask();
		$('#menu1').show();
		//$("#menu4").hide();
		$('#approvalAqua').hide();
		$('#rejectedTask').hide();
		$("#menu4").hide();
	
	}
	/*#13367-- when click on dashboard (count) button page show at bottom----fix  */
	function topFunction() {
		  document.body.scrollTop = 0; // For Safari
		  document.documentElement.scrollTop = 0; // For Chrome, Firefox, IE and Opera
		}
	
	function showFilterdEvents(index1,index2){
		
		
		var eventName =index2;
		var serviceName= index1;
		
		prepareTags();
		var table = $('#datatables').DataTable({
			"oLanguage": { "sSearch": "" } ,
			"aLengthMenu": [ [5, 10, 15, -1], [5, 10, 15, "All"] ],
		    "iDisplayLength" : 5, 
		    "bInfo" : true,
		    "lengthChange": true,
		    "bPaginate": true,
		    "bFilter": true,
		    "destroy": true,
		    });
			

		var URL = 'DeptDashBoard.html?getFilterGridDataList';
		
		var requestData = {				
				'eventName' : eventName,
				'serviceName' :serviceName
			}
		table.rows().remove().draw();
		var ajaxResponse = __doAjaxRequest(URL, 'POST', requestData, false, 'json');
		var result = [];
		$.each(ajaxResponse, function(index){
			var obj = ajaxResponse[index];
			
			    var uniqId = (obj.applicationId != null)?obj.applicationId:((obj.referenceId != null)?obj.referenceId:'');
			    var uniqIdToDispaly = (obj.applicationId != null && obj.referenceId != null)?obj.referenceId:uniqId;
			    var refNo = obj.referenceId != null?obj.referenceId:'';
			    if(obj.taskStatus != "CLOSED"){
				result.push(['<td class="text-right">'+'<a href="#"  onClick="callService(\''+uniqId+'\',\''+obj.serviceId+'\',\''+obj.serviceEventUrl+'\',\''+obj.taskId+ '\',\''+obj.workflowId+'\',\''+obj.taskName+'\',\''+refNo+'\')">'+uniqIdToDispaly+'</a>'+'</td>',obj.requestDate,obj.serviceName,obj.taskName,obj.taskStatus,'<td style="text-align:center;">'+
					  '<button type="button" title="Take Action" class="btn btn-danger btn-sm margin-left-30"  style="margin-left:50px;" onClick="callService(\''+uniqId+'\',\''+obj.serviceId+'\',\''+obj.serviceEventUrl+'\',\''+obj.taskId+ '\',\''+obj.workflowId+'\',\''+obj.taskName+'\',\''+refNo+'\')"><i class="fa fa-bell-o"></i></button>'+
					  '<button type="button" class="btn btn-primary btn-sm margin-left-10" onClick="dashboardViewHistory(\''+uniqId+'\',\''+obj.serviceName+'\',\''+obj.requestDate + '\','+obj.workflowReqId+')"  title="View History"><i class="fa fa-history"></i></button>'+
					  '</td>']);
			    }
		
	     });
		table.rows.add(result);
		table.order( [ 2, 'desc' ] ).draw();
		
		   $('#datatables tbody')
	       .on( 'mouseenter', 'td', function () {
	           var colIdx = table.cell(this).index().column;
	           $( table.cells().nodes() ).removeClass( 'highlight' );
	           $( table.column( colIdx ).nodes() ).addClass( 'highlight' );
	       } );
		   
			$('#menu1').hide();
			$("#menu4").addClass("tab-pane fade in active");
			$("#menu4").show();
			$('#rejectedTask').hide();
			
			topFunction();
	}

function showFilterdNewWaterEvents(index1,index2,serviceNameShortCode){
		
		
		var eventName =index2;
		var serviceName= index1;
		var serviceNameShortCode =serviceNameShortCode;
		prepareTags();
		var table = $('#datatables').DataTable({
			"oLanguage": { "sSearch": "" } ,
			"aLengthMenu": [ [5, 10, 15, -1], [5, 10, 15, "All"] ],
		    "iDisplayLength" : 5, 
		    "bInfo" : true,
		    "lengthChange": true,
		    "bPaginate": true,
		    "bFilter": true,
		    "destroy": true,
		    });
			

		var URL = 'DeptDashBoard.html?getFilterNewWaterTaskGridDataList';
		
		var requestData = {				
				'eventName' : eventName,
				'serviceName' :serviceName,
				'serviceNameShortCode':serviceNameShortCode
			}
		table.rows().remove().draw();
		var ajaxResponse = __doAjaxRequest(URL, 'POST', requestData, false, 'json');
		var result = [];
		$.each(ajaxResponse, function(index){
			var obj = ajaxResponse[index];
			
			    var uniqId = (obj.applicationId != null)?obj.applicationId:((obj.referenceId != null)?obj.referenceId:'');
			    var uniqIdToDispaly = (obj.applicationId != null && obj.referenceId != null)?obj.referenceId:uniqId;
			    var refNo = obj.referenceId != null?obj.referenceId:'';
			    if(obj.taskStatus != "CLOSED"){
				result.push(['<td class="text-right">'+'<a \''+uniqId+'\',\''+obj.serviceId+'\',\''+obj.serviceEventUrl+'\',\''+obj.taskId+ '\',\''+obj.workflowId+'\',\''+obj.taskName+'\',\''+refNo+'\'">'+uniqIdToDispaly+'</a>'+'</td>',obj.requestDate,obj.serviceName,obj.taskName,obj.taskStatus,'<td style="text-align:center;">'+
					  '<button type="button" class="btn btn-primary btn-sm margin-left-10" onClick="dashboardViewHistory(\''+uniqId+'\',\''+obj.serviceName+'\',\''+obj.requestDate + '\','+obj.workflowReqId+')"  title="View History"><i class="fa fa-history"></i></button>'+
					  '</td>']);
			    }
		
	     });
		table.rows.add(result);
		table.order( [ 2, 'desc' ] ).draw();
		
		   $('#datatables tbody')
	       .on( 'mouseenter', 'td', function () {
	           var colIdx = table.cell(this).index().column;
	           $( table.cells().nodes() ).removeClass( 'highlight' );
	           $( table.column( colIdx ).nodes() ).addClass( 'highlight' );
	       } );
		   
			$('#menu1').hide();
			$("#menu4").addClass("tab-pane fade in active");
			$("#menu4").show();
			$('#rejectedTask').hide();
			
			topFunction();
	}
	
function showFilterdRTSserviceEvents(index1,index2){
	
	
	var eventName =index2;
	var serviceName= index1;
	
	prepareTags();
	var table = $('#datatables').DataTable({
		"oLanguage": { "sSearch": "" } ,
		"aLengthMenu": [ [5, 10, 15, -1], [5, 10, 15, "All"] ],
	    "iDisplayLength" : 5, 
	    "bInfo" : true,
	    "lengthChange": true,
	    "bPaginate": true,
	    "bFilter": true,
	    "destroy": true,
	    });
		

	var URL = 'DeptDashBoard.html?getFilterRTSservicesTaskGridDataList';
	
	var requestData = {				
			'eventName' : eventName,
			'serviceName' :serviceName
		}
	table.rows().remove().draw();
	var ajaxResponse = __doAjaxRequest(URL, 'POST', requestData, false, 'json');
	var result = [];
	$.each(ajaxResponse, function(index){
		var obj = ajaxResponse[index];
		
		    var uniqId = (obj.applicationId != null)?obj.applicationId:((obj.referenceId != null)?obj.referenceId:'');
		    var uniqIdToDispaly = (obj.applicationId != null && obj.referenceId != null)?obj.referenceId:uniqId;
		    var refNo = obj.referenceId != null?obj.referenceId:'';
		    if(obj.taskStatus != "CLOSED"){
			result.push(['<td class="text-right">'+'<a \''+uniqId+'\',\''+obj.serviceId+'\',\''+obj.serviceEventUrl+'\',\''+obj.taskId+ '\',\''+obj.workflowId+'\',\''+obj.taskName+'\',\''+refNo+'\'">'+uniqIdToDispaly+'</a>'+'</td>',obj.requestDate,obj.serviceName,obj.taskName,obj.taskStatus,'<td style="text-align:center;">'+
				  '<button type="button" class="btn btn-primary btn-sm margin-left-10" onClick="dashboardViewHistory(\''+uniqId+'\',\''+obj.serviceName+'\',\''+obj.requestDate + '\','+obj.workflowReqId+')"  title="View History"><i class="fa fa-history"></i></button>'+
				  '</td>']);
		    }
	
     });
	table.rows.add(result);
	table.order( [ 2, 'desc' ] ).draw();
	
	   $('#datatables tbody')
       .on( 'mouseenter', 'td', function () {
           var colIdx = table.cell(this).index().column;
           $( table.cells().nodes() ).removeClass( 'highlight' );
           $( table.column( colIdx ).nodes() ).addClass( 'highlight' );
       } );
	   
		$('#menu1').hide();
		$("#menu4").addClass("tab-pane fade in active");
		$("#menu4").show();
		$('#rejectedTask').hide();
		
		topFunction();
}
 	function getRejectedTask(){
			
			var ajaxResponse = __doAjaxRequest('DeptDashBoard.html?getRejectedTaskList', 'POST', {},false, 'html');
			$("#rejectedTask").html(ajaxResponse);
			$('#rejectedTask').show();
			$('#menu1').hide();
			$('#approvalAqua').hide();
			$("#menu4").hide();
	} 
 	
 	function getNewWaterStatistics(){
		
		var ajaxResponse = __doAjaxRequest('DeptDashBoard.html?getNewWaterStatistics', 'POST', {},false, 'html');
			$("#menu1").html(ajaxResponse);
	$('#loadingPage').hide();
}
 	
	function gridDataListForNewWaterConnection(){
		var nwc ='NWC'
		 	var requestData = {
		 			"serviceName" : nwc
		 		};
		
		var ajaxResponse = __doAjaxRequest('DeptDashBoard.html?gridDataListForNewWaterConnection', 'POST',requestData,false, 'html');
			$("#menu1").html(ajaxResponse);
	$('#loadingPage').hide();
     }
	
	
	
	
    function gridDataListForRTSservies(){
    	
    	var rts ='RTS'
    	 	var requestData = {
    	 			"serviceName" : rts
    	 	};
		
		var ajaxResponse = __doAjaxRequest('DeptDashBoard.html?gridDataListForNewWaterConnection', 'POST',requestData,false, 'html');
			$("#menu1").html(ajaxResponse);
	$('#loadingPage').hide();
     } 
	
	


function showFilterdNewWaterStatistics(serviceName,eventName){
	
	
	var loading = '<i class=\"fa fa-circle-o-notch fa-spin fa-2x"></i>';
	$('#approvalView').addClass('ajaxloader').fadeIn('slow');
	$('#approvalView').html(loading);
	var data = {
		"serviceName" : serviceName,
		"eventName" : eventName
	};
	
		var response = __doAjaxRequest('DeptDashBoard.html?getFilterNewWaterStatistics',
			'post', data, false, 'html');
	$('#approvalView').removeClass('ajaxloader');
	$('#approvalView').html(response);
	$('#approvalAqua').show();
	$('#menu1').hide();
	$('#rejectedTask').hide();
	//$("#menu4").hide();
	return false;
}
function showFilterdNewWaterConnectionTask(serviceName,eventName){
	
	
	var loading = '<i class=\"fa fa-circle-o-notch fa-spin fa-2x"></i>';
	$('#approvalView').addClass('ajaxloader').fadeIn('slow');
	$('#approvalView').html(loading);
	var data = {
		"serviceName" : serviceName,
		"eventName" : eventName
	};
	
		var response = __doAjaxRequest('DeptDashBoard.html?getFilterNewWaterConnectionTask',
			'post', data, false, 'html');
	$('#approvalView').removeClass('ajaxloader');
	$('#approvalView').html(response);
	$('#approvalAqua').show();
	$('#menu1').hide();
	$('#rejectedTask').hide();
	//$("#menu4").hide();
	return false;
}

function getBillAprovalCount() {		 
	var ajaxResponse = __doAjaxRequest(
			"WaterBillApproval.html?getApprovalBillCount", 'POST', {}, false, 'html');
	if (ajaxResponse) {
		var result = ajaxResponse;
		if (result != undefined && result != null) {
			var approvalCount = result;
			$("#approvalCount").html(approvalCount);
			$("#approvalTable").show();
		}else{
			var approvalCount = 0;
			$("#approvalCount").html(approvalCount);
			
			}
	//$('#loadingPage').hide();
	//$.fancybox.close();
	//$("#menu4").hide();
	}else{
		$("#approvalTable").hide();
		}
	
}
function binderList(){
	
	 var ajaxResponse = __doAjaxRequest(
			"WaterBillApproval.html?wardList", 'POST', {}, false, 'html');
	
	
	$('#approvalView').removeClass('ajaxloader');
	$('#approvalView').html(ajaxResponse);
	$('#approvalAqua').show();
	$('#menu1').hide();
	$('#rejectedTask').hide();
	$("#approvalTable").hide();
	
	return false;
}


</script>

<div id="taskDiv">
	<ol class="breadcrumb">
		<li><spring:message code="menu.home" /></li>
		<li><spring:message code="admin.link.name"></spring:message></li>
		<li class="active"><spring:message
				code="citizen.dashboard.heading"></spring:message></li>
	</ol>
	<div class="content">
		<div class="">
			<div class="widget">
				<div class="widget-header">
					<h2 id="statusHeading" style="font-weight: 600 !important;">
						<spring:message code="dashboard.my.task.list" text="My Tasks"></spring:message>
					</h2>
					<div class="additional-btn">
						<a href="#" data-toggle="tooltip" data-original-title="Help"><i
							class="fa fa-question-circle fa-lg"></i></a>
					</div>
				</div>
				<div class="widget-content padding">
					<form:form modelAttribute="command">
						<ul class="nav nav-tabs" id="myTab">
							<li class="active"><a data-toggle="tab" 
								onclick="return getMyTaskBPMN()">My Tasks</a></li>
							
							<li><a data-toggle="tab" 
								onclick="return factoryLoader('getRejectedTask')">Rejected
									Task</a></li>
							<li><a data-toggle="tab" 
								<%-- onclick="return getBillAprovalData('${userSession.getCurrent().getEmployee().getDesignation().getDsgshortname()}','N')">Bill --%>
								 onclick="return factoryLoader('binderList')">Bill
									Approval</a></li>
							<li><a data-toggle="tab" 
								onclick="return factoryLoader('getBillAprovalData','${userSession.getCurrent().getEmployee().getDesignation().getDsgshortname()}','R')">Rejected
									Bill Approval</a></li>
							<li><a data-toggle="tab" onclick="return factoryLoader('getNewWaterStatistics')">New Water Statistics</a></li>
							<c:if test="${userSession.getCurrent().getEmployee().getDesignation().getDsgshortname() eq 'AEWW' || userSession.getCurrent().getEmployee().getDesignation().getDsgshortname() eq 'ALO' }">
							<li><a data-toggle="tab" onclick="return factoryLoader('getLegalNoticeApproval','${userSession.getCurrent().getEmployee().getDesignation().getDsgshortname()}')">Legal Notice Approval</a></li>
							 </c:if>
						 	<li><a data-toggle="tab" onclick="return factoryLoader('gridDataListForNewWaterConnection')">New Water Connection Task Count</a></li> 
						 	<li><a data-toggle="tab" onclick="return factoryLoader('gridDataListForRTSservies')">RTS Service Task Count</a></li> 
						 	
						</ul>
						 
						<form:hidden path=""  id="firstCall"  value="${firstCall}"/>
						<form:hidden path="" value="${resultMap}" id="resulrMap" />
						<div class="tab-content clear table-responsive">
							<!-- Tab 1 content -->
							<div id="menu1" class="tab-pane fade in active">

								

							</div>
							<div id="rejectedTask" class="tab-pane fade in active">
							</div>
							<%-- <div id="approvalTable">
							<div class="col-sm-4">
							<div class="card">
							<div class="card-header" >Approval Bill Count</div>
				<div class="card-body">
					<div class="table-responsive">
					<div class="table-wrapper-scroll-y my-custom-scrollbar">
						<table class="table table-bordered">
						
							<tr>
								<th>Task</th>
								<th>Count</th>
							</tr>
								<tr onclick="return getBillAprovalData('${userSession.getCurrent().getEmployee().getDesignation().getDsgshortname()}','N')">
								<td>Approval Pending Bill Count</td>
								<td align="center"><span id="approvalCount"></span></td>
								</tr>
						</table>
						</div>
					</div>
				</div>
				</div>
				</div>
			     </div> --%>
<div id="loadingPage" class="" align="center">
  <img id="loading-image" src='css/images/ajax-loader.gif' title='Loading...' alt='Loading...' />
</div>
	<div id="menu4" class="tab-pane fade" >
			<table class="table table-bordered myTable" id="datatables">	
				 
		<thead>
		<tr>
		<th width="10%" align="right"><spring:message code="dashboard.refno" text="Reference No."/></th>
		<th width="13%" align="center"><spring:message code="dashboard.appdate" text="Reference Date"/></th>
		<!--  <th width="15%" align="center"><spring:message code="dashboard.dept" text="Department"/></th> -->
		<th width="15%" align="center"><spring:message code="dashboard.desc" text="Description/Service"/></th>
		<th width="14%" align="center"><spring:message code="dashboard.taskname" text="Task"/></th>
		<th width="8%" align="center"><spring:message code="dashboard.status" text="Status"/></th>
		<th width="11%" align="center"><spring:message code="dashboard.action" text="Action"/></th>
		</tr>
		</thead>
		<tbody>
		</tbody>
		</table>
	</div>
	
							<div id="approvalAqua">
								<div id="approvalView">
									<div id="menu2" class="tab-pane fade">
										<table class="table table-bordered myTable">
											<thead>
												<tr>
													<th>Reference No.</th>
													<th>Reference Date and Time</th>
													<!--  <th>Department</th> -->
													<th>Description / Service</th>
													<th>Task</th>
													<th>Status</th>
													<th>Action</th>
												</tr>
											</thead>
										</table>
										<p>
											Please Note:<br /> <span class="mand margin-left-0">Reference
												No., Complaint No.,Application No., any Other Reference No.
												based on Department Task.</span>
										</p>
									</div>
									<!-- Tab 2 content end-->
									<!-- Tab 3 content -->
									<div id="menu3" class="tab-pane fade">
										<table class="table table-bordered myTable">
											<thead>
												<tr>
													<th>Reference No.</th>
													<th>Reference Date and Time</th>
													<!-- <th>Department</th>  -->
													<th>Description / Service</th>
													<th>Task</th>
													<th>Status</th>
													<th>Action</th>
												</tr>
											</thead>


										</table>
										<p>
											Please Note:<br /> <span class="mand margin-left-0">Reference
												No., Complaint No.,Application No., any Other Reference No.
												based on Department Task.</span>
										</p>



									</div>
								</div>
								
			

							</div>
							
							
						</div>

						<p>
							Please Note:<br /> <span class="mand margin-left-0">Reference
								No. = Complaint No., Application No., any Other Reference No.
								based on Department Task.</span>
						</p>
					</form:form>
				</div>
			</div>
		</div>
	</div>
</div>



