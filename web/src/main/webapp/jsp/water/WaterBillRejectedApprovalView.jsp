<div id="onlineServices" title="D2K Application" style="display: none"
	class="leanmodal"></div>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<script type="text/javascript" src="js/mainet/validation.js"></script>

<style>

	.overflow-wrap{
		 overflow-wrap: break-word;
	}
</style>

<script type="text/javascript">
function saveForwardBill(element){
	return saveOrUpdateForm(element,"saved successfully!", 'AdminHome.html', 'saveForward');
	/* var theForm	=	'#WaterBillApproval';
	var requestData = __serializeForm(theForm);
	var URL = 'WaterBillApproval.html?billRejected';
	var returnData =__doAjaxRequest(URL,'POST',requestData, false);
	$(formDivName).html(returnData); */
}

function viewReadingForCorrection(element){

	var requestData = {};
	var URL = 'WaterBillApproval.html?viewReadingForCorrection';
	var returnData =__doAjaxRequest(URL,'POST',requestData, false);
	$(formDivName).html(returnData);
	
}

function rejectViewAppBack(element){
	var requestData = {};
	var URL = 'WaterBillApproval.html?rejectBack';
	var returnData =__doAjaxRequest(URL,'POST',requestData, false);
	$(formDivName).html(returnData); 
	getBillAprovalData('${userSession.getCurrent().getEmployee().getDesignation().getDsgshortname()}','R');
	$('.nav-tabs li:eq(2) a').tab('show');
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
			<form:form action="WaterBillApproval.html" method="post" id="WaterBillRejectionView">
				<jsp:include page="/jsp/tiles/validationerror.jsp" />
				
				<div class="form-group">
					<label class="col-sm-2 control-label" for="billingFlatNo"><spring:message
							code="water.ConnectionNo" /></label>
					<div class="col-sm-4 view-mode ">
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
					<label class="col-sm-2 control-label padding-top-10" for="billingFlatNo"><spring:message
							code="" text="Binder/Folio No."/></label>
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
					<label class="col-sm-2 control-label padding-top-10" for="billingFlatNo"><spring:message
							code="" text="Bill Cycle/Year"/></label>
					<div class="col-sm-4 view-mode padding-top-10">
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
			<fmt:formatNumber type="number" value="${command.dto.cmrLstRdg}" groupingUsed="false" maxFractionDigits="0" minFractionDigits="0" var="lastReading"/>			
						<span>${lastReading}/ <fmt:formatDate pattern="dd/MM/yyyy" value="${command.dto.cmrLstReadingDate}" /> </span>
					</div>
				</div>
				
				<div class="clear"></div>
				
				<div class="form-group">
				
				<label class="col-sm-2 control-label padding-top-10" for="billingFlatNo"><spring:message
							code="" text="Rejected By"/></label>
					<div class="col-sm-4 view-mode padding-top-10">
					
					<span>${command.rejectedDto.rejectedByDesc}</span>
					</div>
					<label class="col-sm-2 control-label padding-top-10" for="billingFlatNo"><spring:message
							code="" text="Rejection Reason"/></label>
					<div class="col-sm-4 view-mode overflow-wrap padding-top-10">
				<span>${command.rejectedDto.remark}</span>
					</div>
				</div>
				<div class="clear"></div>
				<div class="form-group">
				<c:if test="${command.rejectedDto.msRemark ne null &&  command.rejectedDto.msRemark ne ''}">
				<label class="col-sm-2 control-label padding-top-10" for="billingFlatNo"><spring:message
							code="" text="A.O.(METER) Remark"/></label>
					<div class="col-sm-4 view-mode overflow-wrap padding-top-10">
					
					<span>${command.rejectedDto.msRemark}</span>
					</div>
					</c:if>
					<c:if test="${command.rejectedDto.aewwRemark ne null &&  command.rejectedDto.aewwRemark ne ''}">
					<label class="col-sm-2 control-label padding-top-10" for="billingFlatNo"><spring:message
							code="" text="${command.dto.dsgShortCode} Remark"/></label>
					<div class="col-sm-4 view-mode overflow-wrap padding-top-10">
				<span>${command.rejectedDto.aewwRemark}</span>
					</div>
					</c:if>
				</div>
				
				
				<div class="clear"></div>
				<c:if test="${command.dto.actionFlag ne 'CO'}">
				<div class="form-group">
					<label class="col-sm-2 control-label required-control" for="billingFlatNo"><spring:message
							code="" text="Remark" /></label>
					<div class="col-sm-4 ">
				<form:textarea  class="form-control" 
					path="remark" id="remark" maxlength ="200" ></form:textarea>
					</div>
				</div>
				</c:if>
				<c:if test="${command.dto.actionFlag eq 'FR'}">
				<div class="form-group">
					<apptags:select labelCode="Forward To" items="${command.designationLookup}" path="forwardTo" 
					selectOptionLabelCode="select" isLookUpItem="false" isMandatory="true"></apptags:select>
				</div>
				</c:if>
				<div class="text-center" id="divApprovalSubmit">
		<c:if test="${command.dto.actionFlag ne 'CO'}">		
	
			<button type="button" class="btn btn-success margin-top-10"
				onclick="saveForwardBill(this)" id="forward">
				<spring:message code="" text="Save"/>
			</button>
		</c:if>
		<c:if test="${command.dto.actionFlag eq 'CO'}">	
		
			<button type="button" class="btn btn-success margin-top-10"
				onclick="viewReadingForCorrection(this)" id="view">
				<spring:message code="" text="MR Correction"/>
			</button>
		
			
		</c:if>
		
		<button type="button" class="btn btn-warning margin-top-10"
				onclick="rejectViewAppBack(this)" id="back">
				<spring:message code="" text="Back"/>
			</button>
		
			</div>	
				
			</form:form>
	</div>
	</div>
	</div>
				