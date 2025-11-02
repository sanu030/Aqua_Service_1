<div id="onlineServices" title="D2K Application" style="display: none"
	class="leanmodal"></div>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript">
function saveRejectedData(element){
	return saveOrUpdateForm(element,"saved successfully!", 'AdminHome.html', 'billRejected');
	/* var theForm	=	'#WaterBillApproval';
	var requestData = __serializeForm(theForm);
	var URL = 'WaterBillApproval.html?billRejected';
	var returnData =__doAjaxRequest(URL,'POST',requestData, false);
	$(formDivName).html(returnData); */
}
function rejectBack(element){
	var requestData = {};
	var URL = 'WaterBillApproval.html?rejectBack';
	var returnData =__doAjaxRequest(URL,'POST',requestData, false);
	$(formDivName).html(returnData); 
	getBillAprovalData('${userSession.getCurrent().getEmployee().getDesignation().getDsgshortname()}','N');
	$('.nav-tabs li:eq(1) a').tab('show');
}
</script>
<style>
	.view-mode{border:none !important; border-bottom: 1px dashed #848484 !important;padding-bottom:10px;}
</style>
<div class="content">
		<div class="widget">
			<div class="widget-header">
				<h2 id="statusHeading" style="font-weight: 600 !important;">
					<spring:message code="" text="Bill Rejection"></spring:message>
				</h2>
<apptags:helpDoc url="WaterBillApproval.html"></apptags:helpDoc>			
</div>
			<div class="widget-content padding">
			<form:form action="WaterBillApproval.html" method="post" id="WaterBillRejectionView" class="form-horizontal form">
				<jsp:include page="/jsp/tiles/validationerror.jsp" />
				
				<div class="form-group">
					<label class="col-sm-2 control-label"><spring:message
							code="water.ConnectionNo" /></label>
					<div class="col-sm-4 view-mode">
						<span>${command.dto.csmrInfoDto.csCcn} </span>
					</div>
					<label class="col-sm-2 control-label"
						for="billingBuildingName"><spring:message
							code=""  text="Connection Status"/></label>
					<div class="col-sm-4 view-mode">
						<span>${command.dto.csmrInfoDto.csCcnStatus} </span>
					</div>
				</div>
				<div class="clear"></div>
				
				<div class="form-group">
					<label class="col-sm-2 control-label padding-top-10" for="billingFlatNo"><spring:message code="water.binder.folio"/></label>
					<div class="col-sm-4 view-mode padding-top-10">
					<span>${command.dto.binder}/${command.dto.folio} </span>
					</div>
					<label class="col-sm-2 control-label padding-top-10"
						for="billingBuildingName"><spring:message
							code=""  text="Bill Date"/></label>
					<div class="col-sm-4 view-mode padding-top-10">
						<span><fmt:formatDate pattern="dd/MM/yyyy" value="${command.dto.cmrDateX}" /> </span>
					</div>
				</div>
				<div class="clear"></div>
				<div class="form-group">
					<label class="col-sm-2 control-label  padding-top-10" for="billingFlatNo"><spring:message
							code="" text="Bill Cycle/Year"/></label>
					<div class="col-sm-4 view-mode  padding-top-10">
						<span>${command.dto.cycleDesc}/${command.dto.yearDesc} </span>
					</div>
					<label class="col-sm-2 control-label padding-top-10"
						for="billingBuildingName"><spring:message
							code=""  text="Meter Status/Gap Code"/></label>
					<div class="col-sm-4 view-mode padding-top-10">
						<span>${command.dto.meterStatus}/${command.dto.cpdGap} </span>
					</div>
				</div>
				<div class="clear"></div>
				<div class="form-group">
					<label class="col-sm-2 control-label padding-top-10" for="billingFlatNo"><spring:message
							code="" text="Current Reading/Current Reading Date"/></label>
					<div class="col-sm-4 view-mode padding-top-10">
						<span>
						<fmt:formatNumber type="number" value="${command.dto.cmrLstRdg}" groupingUsed="false" maxFractionDigits="0" minFractionDigits="0" var="lastReading"/>
						${lastReading}/ <fmt:formatDate pattern="dd/MM/yyyy" value="${command.dto.cmrLstReadingDate}" />  </span>
					</div>
				</div>
				<div class="clear"></div>
				<div class="form-group">
					<label class="col-sm-2 control-label required-control padding-top-10" for="billingFlatNo"><spring:message
							code="" text="Rejection Remark"/></label>
					<div class="col-sm-4 padding-top-10">
				<form:textarea  class="form-control" 
					path="remark" id="remark" maxlength ="200"></form:textarea>
					</div>
				</div>
				<div class="clear"></div>
				
				<div class="accordion-toggle"
						id="accordion_single_collapse">
				<div class="panel panel-default">
							
								<h4 class="panel-title">
									<a data-toggle="collapse" class="collapsed"
										data-parent="#accordion_single_collapse"
										href="#ConsumerDetails"> <spring:message
											code="water.owner.details.consumerAddress" text="Family Details"/>
									</a>
								</h4>
							
							<div id="ConsumerDetails" class="panel-collapse collapse">
								<div class="panel-body">		
				<c:set var="countNo" value="0"></c:set>
				  <c:set var="node" value="${command.familyConnectionList}" scope="request" />
				<jsp:include page="BillApprovalRejectionFamily.jsp"></jsp:include>
				</div>
				</div>
				</div>
				</div>
				
				
				
	<!-- <div id="divApprovalSubmit"> -->
	 <div class="text-center margin-top-10">	
			<button type="button" class="btn btn-success "
				onclick="saveRejectedData(this)" id="reject">
				<spring:message code="" text="Reject"/>
			</button>
			<button type="button" class="btn btn-warning"
				onclick="rejectBack(this)" id="back">
				<spring:message code="" text="Back"/>
			</button>
		<!-- </div> -->
		</div>	
				
			</form:form>
	</div>
	</div>
	</div>
				