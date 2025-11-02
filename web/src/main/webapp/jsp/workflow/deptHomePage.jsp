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

<script type="text/javascript">
       
    /* used for show applications on dash board */
    $(document).ready(function(){

    	$('#approvalAqua').hide();
    	/* 
    	$('a[data-toggle="tab"]').on('show.bs.tab', function(e) {
    		localStorage.setItem('activeTab', $(e.target).attr('href'));
    	});
    	var activeTab = localStorage.getItem('activeTab');
    	if(activeTab){
    		$('#myTab a[href="' + activeTab + '"]').tab('show');
    	}  */
    	
    	$('.fancybox').fancybox();

        
    	var table = $('#datatables').DataTable({
    		"oLanguage": { "sSearch": "" } ,
    		"aLengthMenu": [ [5, 10, 15, -1], [5, 10, 15, "All"] ],
    	    "iDisplayLength" : 5, 
    	    "bInfo" : true,
    	    "lengthChange": true,
    	    "bPaginate": true,
    	    "bFilter": true
    	    });

    	table.rows().remove().draw();
    	var ajaxResponse = __doAjaxRequest("DeptDashBoard.html?getGridDataList", 'POST',{}, false,'json');
    	var result = [];
    	$.each(ajaxResponse, function(index){
    		var obj = ajaxResponse[index];
    		
   		    var uniqId = (obj.applicationId != null)?obj.applicationId:((obj.referenceId != null)?obj.referenceId:'');
   		    var uniqIdToDispaly = (obj.applicationId != null && obj.referenceId != null)?obj.referenceId:uniqId;
   		 var refNo = obj.referenceId != null?obj.referenceId:'';
   		    if(obj.taskStatus != "CLOSED"){
   			result.push(['<td class="text-right">'+'<a href="#"  onClick="callService(\''+uniqId+'\',\''+obj.serviceId+'\',\''+obj.serviceEventUrl+'\',\''+obj.taskId+ '\',\''+obj.workflowId+'\',\''+obj.taskName+'\',\''+refNo+'\')">'+uniqIdToDispaly+'</a>'+'</td>',obj.requestDate,obj.deptName,obj.serviceName,obj.taskName,obj.taskStatus,'<td style="text-align:center;">'+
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
    }); 


function userMyTaskDashboard(){
	   
	var table = $('#datatables').DataTable({
		"oLanguage": { "sSearch": "" } ,
		"aLengthMenu": [ [5, 10, 15, -1], [5, 10, 15, "All"] ],
	    "iDisplayLength" : 5, 
	    "bInfo" : true,
	    "lengthChange": true,
	    "bPaginate": true,
	    "bFilter": true
	    });

	table.rows().remove().draw();
	var ajaxResponse = __doAjaxRequest("DeptDashBoard.html?getGridDataList", 'POST',{}, false,'json');
	var result = [];
	$.each(ajaxResponse, function(index){
		var obj = ajaxResponse[index];
		
		    var uniqId = (obj.applicationId != null)?obj.applicationId:((obj.referenceId != null)?obj.referenceId:'');
		    var uniqIdToDispaly = (obj.applicationId != null && obj.referenceId != null)?obj.referenceId:uniqId;
		    var refNo = obj.referenceId != null?obj.referenceId:'';
		    if(obj.taskStatus != "CLOSED"){
			result.push(['<td class="text-right">'+'<a href="#"  onClick="callService(\''+uniqId+'\',\''+obj.serviceId+'\',\''+obj.serviceEventUrl+'\',\''+obj.taskId+ '\',\''+obj.workflowId+'\',\''+obj.taskName+'\',\''+refNo+'\')">'+uniqIdToDispaly+'</a>'+'</td>',obj.requestDate,obj.deptName,obj.serviceName,obj.taskName,obj.taskStatus,'<td style="text-align:center;">'+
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
}
    
	
   /* used for take action against application on dash board */ 
	function callService(appNo,serviceId,url,taskId,workflowId,taskName,refNo){
		var data = {}; 
		data.appNo = appNo;
		data.taskId = serviceId;
		data.actualTaskId = taskId;
		data.workflowId=workflowId;
		data.taskName=taskName;
		data.refNo=refNo;
		var response =__doAjaxRequest(url+'?showDetails', 'post', data, false, 'html');
		$('#taskDiv').html(response);
	}
	
	 /* used for show application history #2264 task changes*/
 function dashboardViewHistory(appId,servName,appDate,workflowReqId){
		var divName	=	'#dashBoardDiv';
	    var requestData = {"appId":appId,"appDate":appDate,"servName":servName,"workflowReqId":workflowReqId};
		var response =__doAjaxRequest('DeptDashBoard.html?viewFormHistoryDetails', 'post', requestData, false, 'html');
		$('#taskDiv').html(response);
}

function getBillAprovalData(designationCode,authFlag){


	var data = {"desgCode":designationCode,
			"flag":authFlag
			};
	var response =__doAjaxRequest('WaterBillApproval.html?approvalData', 'post', data, false, 'html');
	$('#approvalView').html(response);
	$('#approvalAqua').show();
	$('#menu1').hide();
	
	return false;
}
function getMyTaskBPMN(){
	$('#menu1').show();
	$('#approvalAqua').hide();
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
	<div class="animated slideInDown">
		<div class="widget">
			<div class="widget-header">
				<h2 id="statusHeading" style="font-weight: 600 !important;">
					<spring:message code="dashboard.my.task.list" text="My Tasks"></spring:message>
				</h2>
				<div class="additional-btn"> <a href="#" data-toggle="tooltip" data-original-title="Help"><i class="fa fa-question-circle fa-lg"></i></a> </div>
			</div>
			<div class="widget-content padding">
			<form:form>
			
			<ul class="nav nav-tabs"  id="myTab">
							<li class="active"><a data-toggle="tab"  onclick="return getMyTaskBPMN()">My Tasks</a></li>
							<li><a data-toggle="tab"  onclick="return getBillAprovalData('${userSession.getCurrent().getEmployee().getDesignation().getDsgshortname()}','N')">Bill Approval</a></li>
							<li><a data-toggle="tab"  onclick="return getBillAprovalData('${userSession.getCurrent().getEmployee().getDesignation().getDsgshortname()}','R')">Rejected Bill Approval</a></li>
			</ul>
		
	<div class="tab-content clear table-responsive">
							<!-- Tab 1 content -->
		<div id="menu1" class="tab-pane fade in active">
			<table class="table table-bordered myTable" id="datatables">	
				 
		<thead>
		<tr>
		<th width="10%" align="right"><spring:message code="dashboard.refno" text="Reference No."/></th>
		<th width="13%" align="center"><spring:message code="dashboard.appdate" text="Reference Date"/></th>
		<th width="15%" align="center"><spring:message code="dashboard.dept" text="Department"/></th>
		<th width="15%" align="center"><spring:message code="dashboard.desc" text="Description/Service"/></th>
		<th width="14%" align="center"><spring:message code="dashboard.taskname" text="Task"/></th>
		<th width="8%" align="center"><spring:message code="dashboard.status" text="Status"/></th>
		<th width="11%" align="center"><spring:message code="dashboard.action" text="Action"/></th>
		</tr>
		</thead>
		<tbody>
		</tbody>
		</table>
		<p class="text-bold text-small">Please Note:</p>
		<p class="text-red text-bold text-small">Reference No.=Complaint No.,Application No.,any other Reference No. based on Department Task.</p>
		
		</div>
		<div id="approvalAqua" >
		<div id="approvalView">	
		<div id="menu2" class="tab-pane fade">
			<table class="table table-bordered myTable">
				<thead>
					<tr>
						<th>Reference No.</th>
						<th>Reference Date and Time</th>
						<th>Department</th>
						<th>Description / Service</th>
						<th>Task</th>
						<th>Status</th>
						<th>Action</th>
					</tr>
				</thead>
			</table>
			<p>Please Note:<br/><span class="mand margin-left-0">Reference No., Complaint No.,Application No., any Other Reference No. based on Department Task.</span></p>
		</div>
							<!-- Tab 2 content end-->
							<!-- Tab 3 content -->
		<div id="menu3" class="tab-pane fade">
			<table class="table table-bordered myTable" >
				<thead>
					<tr>
						<th>Reference No.</th>
						<th>Reference Date and Time</th>
						<th>Department</th>
						<th>Description / Service</th>
						<th>Task</th>
						<th>Status</th>
						<th>Action</th>
					</tr>
				</thead>
				
				
			</table>
			<p>Please Note:<br/><span class="mand margin-left-0">Reference No., Complaint No.,Application No., any Other Reference No. based on Department Task.</span></p>
		</div>
</div>	

	</div>
	</div>	
</form:form>
    	</div>
	 </div>
	</div>
</div>
</div>



