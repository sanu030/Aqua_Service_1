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
	


	function callLoader(){
		
		 var obj ='.error-dialog';
	      var loading	 ='<img src=\'css/images/loader.gif\' title=\'Loading...\' alt=\'Loading...\' />';
		  $(obj).addClass('ajaxloader').addClass('login-loader').fadeIn('slow');
		  $(obj).html(loading);
		  showModalBoxWithoutClose(obj);
		
	}
		
	
</script>

<div id="serviceEventDashboard" >
<input type="hidden" id="firstCall"  value="${firstCall}"/>
<input type="hidden" value="${resultMap}" id="resulrMap" />
	<c:forEach items="${resultMap}" var="entry">
		<c:set var="eventMap" value="${entry.value}" />

		<div class="col-sm-4">
			<div class="card">
			
			<input type="hidden" value="${entry.key}" id="eventName${e}" />
			
				<div class="card-header" >${entry.key}</div>
				<div class="card-body">
					<div class="table-responsive">
					<div class="table-wrapper-scroll-y my-custom-scrollbar">
						<table class="table table-bordered">
							<tr>
								<th>Task</th>
								<th>Count</th>
							</tr>
							<c:set var="d" value="0" scope="page" />
							<c:forEach items="${eventMap}" var="event">
								<tr onclick="showFilterdNewWaterStatistics('${entry.key}','${event.key}')">
								
								<td><input type="hidden" value="${event.key}" id="serviceName${d}" />${event.key}</td>
								<td align="center">${event.value}</td>
								</tr>
								<c:set var="d" value="${d + 1}" scope="page" />
							</c:forEach>
						</table>
						</div>
					</div>
				</div>
				
			</div>
			<c:set var="e" value="${e + 1}" scope="page" />
		</div>
		

	</c:forEach>

</div>