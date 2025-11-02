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

    	$("#billapprovaldatatables").dataTable({ "oLanguage": { "sSearch": "" } ,
    		 "aLengthMenu": [ [5, 10, 15, -1], [5, 10, 15, "All"] ],
    		 "iDisplayLength" : 5, 
    		  "bInfo" : true,
    		  "lengthChange": true 
    		});


    }); 
function viewForRejectedForward(id){
	var requestData = {"cnsId":id};
	var URL = 'WaterBillApproval.html?viewForRejectedForward';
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
</script>



			<div class="widget-content padding">
			<form:form action="WaterBillApproval.html" method="post" id="WaterBillApproval">
				<jsp:include page="/jsp/tiles/validationerror.jsp" />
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
		<th width="100"><spring:message code="" text="Meter Status"/></th>
		<th width="80"><spring:message code="water.meterReading.Consumption"/></th>
		<th width="80"><spring:message code="" text="Consumption Billed"/></th>
		<th width="80"><spring:message code="water.meterReading.GapCode"/></th>
		<th width="80"><spring:message code="water.meterReading.PendingFor"/></th>
		<th width="80"><spring:message code="" text="Action"/></th>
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
		${meterData.meterStatus}
		</td>
		<td>
		<fmt:formatNumber type="number" value="${meterData.cmrConsumption}" groupingUsed="false" maxFractionDigits="0" minFractionDigits="0" var="consumption"/>
		
		${consumption}
		
		</td>
		<td>
		<fmt:formatNumber type="number" value="${meterData.billedConsumption}" groupingUsed="false" maxFractionDigits="0" minFractionDigits="0" var="billconsumption"/>
		
		${billconsumption}
		
		</td>
		<td>
		${meterData.cpdGap}
		</td>
		<td>
		<c:if test="${meterData.actionFlag eq 'CO'}">
		<spring:message code="water.mrCorrection" />
		</c:if>
		<c:if test="${meterData.actionFlag eq 'FR'}">
		<spring:message code="water.Rejectionapproval" />
		</c:if>
		<c:if test="${meterData.actionFlag eq 'RM'}">
		<spring:message code="water.RejectioRemark" />
		</c:if>
		</td>
		<td class="text-center">
		<button type="button" class="btn btn-primary btn-sm margin-left-10" onClick="viewForRejectedForward(${meterData.cmrCcnId})"  title="View">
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
		
		</form:form>
    	</div>
	



