<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/water/ProcessFour.js"></script>
<script>
function backFour(element,level){
	
	var requestData ={"level" :level};
	var URL =null;
	if(level == '5'){
		URL = 'ProcessFive.html?back';
	}else{
		URL = 'ProcessApproval.html?back';
	}
  	var	 ajaxResponse =__doAjaxRequest(URL,'POST',requestData, false);
  	$("#backPage").html(ajaxResponse);
}
</script>
<style>

@media print {
	@page {
		size: A4 landscape;
		margin: 0.5cm;
	}
	#left_menu {
		display: none;
	}
	.topbar {
		display: none;
	}
	#wrapper.enlarged .content-page {
    	margin-left: 0px;
	}
	.content-page {
	    margin-left: 280px;
	    position: relative;
	    padding-top: 0px;
	}
	footer {
		display: none;
	}
	#buttDiv {
		display: none;
	}
}

</style>

<div id="backPage">
	<form:form action="ProcessFour.html" class="form-horizontal form" name="ProcessFour" id="ProcessFour">
	<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv" style="display: none;"></div>
	<div class="panel-group accordion-toggle" id="accordion_single_collapse">
		<c:if test="${command.processLevel eq '4'}">
		<div class="text-center"><h4>Connection Type : ${command.csmrInfo.ccnCategoryDesc}</h4></div>
		<a href="#" onclick="viewProcesses4Data('processOneView')"><input type="button" class="btn btn btn-info" value="<spring:message code="" text="Process 1&2"/>" /></a>		
		<a href="#" onclick="viewProcesses4Data('processThreeView')"><input type="button" class="btn btn btn-info" value="<spring:message code="" text="Process Three"/>" /></a>
		<a href="#" onclick="viewProcesses4Data('processFourView')"><input type="button" class="btn btn btn-info" value="<spring:message code="" text="Process Four"/>" /></a>
		<a href="#" onclick=""><input type="button" class="btn btn btn-info" value="<spring:message code="" text="Process Five"/>" disabled="true" /></a>
		</c:if>
		<c:if test="${command.serviceShrtName eq 'ADCR' }">
		<button type="button" class="btn btn btn-primary" onclick="adcrView()" id="submitdiv">
			<spring:message code="water.adcr.data" text="AutoDCR Request Data" />
		</button>
	</c:if>
		<div class="padding-top-20" id="viewPro4Div"></div>						
		<div id="Pro4Div">
		
		<c:if test="${command.processLevel eq '4'}">
		<div class="panel-group accordion-toggle padding-bottom-20" id="accordion_single_collapse">
			<c:set var="loopCount" value='0' />
			<c:if test="${not empty command.attachmentList}">
				<div class="panel panel-default">
					<div class="panel-heading">
						<h4 class="panel-title">
							<a data-toggle="collapse" class="collapsed" data-parent="#accordion_single_collapse" href="#checkListDocs"><spring:message code="checklistVerification.tableCaption" /> </a>
						</h4>
					</div>
					<div id="checkListDocs" class="panel-collapse collapse">
						<div class="panel-body">
							<div class="table-responsive">
								<table class="table table-hover table-bordered table-striped">
									<tr>
										<th><spring:message code="checklistVerification.srNo" /></th>
										<th><spring:message code="checklistVerification.document" /></th>
										<th><spring:message code="checklistVerification.fileName" /></th>
										<%-- <th><spring:message code="checklist.remark" text="Remark"/></th>  --%>
									</tr>

									<c:forEach var="singleDoc" items="${command.documentsList}" varStatus="count">

										<c:if test="${count.index eq 0}">
											<input type="hidden" value=" ${fn:length(command.documentsList)}" id="attSize">
										</c:if>
										<tr>
											<td>${count.count}</td>
											<td>${singleDoc.lookUpDesc}</td>
											<td class="row1"><c:set var="links" value="${fn:split(singleDoc.defaultVal,',')}" /> <c:forEach items="${singleDoc.defaultVal}" var="download" varStatus="status">
													<apptags:filedownload filename="${singleDoc.lookUpCode}" dmsDocId="${singleDoc.lookUpType}" filePath="${download}" actionUrl="ProcessFour.html?Download"></apptags:filedownload>
												</c:forEach></td>
											<%--  <td><form:textarea id="rej${count.index}" maxlength="100" path="attachmentList[${count.index}].clmRemark"  value="${singleDoc.extraStringField1}" cssClass="form-control" /> 
									<c:set var="loopCount" value="${count.index}" />
						   </td> 	 --%>
										</tr>
									</c:forEach>
								</table>
							</div>
						</div>
					</div>
				</div>
			</c:if>
		</div>
</c:if>

		<input type="hidden" id="appId" value="${command.csmrInfo.apmApplicationId}" />
		<jsp:include page="/jsp/tiles/validationerror.jsp" />
		<form:hidden path="" value="${command.slumOrNonSlum}" id="slumNonSlum" />
		<input type="hidden" id="appId" value="${command.csmrInfo.apmApplicationId}" />
		<input type="hidden" id="taskId" value="${command.workflowActionDto.taskId}" />
		<input type="hidden" id="serviceId" value="${command.serviceId}" />
		<form:input type="hidden" id="wingNo" path="buildingcount"/>
		<div class="clear"></div>
		
		<c:if test="${command.applicationType eq 'H' || command.applicationType eq 'P'}">
	<c:forEach items="${command.processFourMap }" varStatus="status">
		<a href="#" onclick="openProcessFourWingForm(${status.index})"><input type="button" class="btn btn btn-info" value="<spring:message code="" text="Wing-${status.count}"/>" /></a>
		</c:forEach>

			<%-- <div class="form-group">
								<label for="text-1514453821588" class="col-sm-2 control-label required-control">Select Building No</label>
								<div class="col-sm-4">
									<c:set var="baseLookupCode" value="WBN" />
										<apptags:lookupField
											items="${command.getLevelData(baseLookupCode)}"
											path="processFourDTO.comBuildingNo" cssClass="form-control"
											hasChildLookup="false" hasId="true" showAll="false" hasTableForm="true" 
											selectOptionLabelCode="select" isMandatory="true" />
								</div>
							</div> --%>

			<div class="form-group padding-bottom-20">
				<label for="text-1514453821588" class="col-sm-2 control-label required-control">Select Building No</label>
				<div class="col-sm-4">
					<c:set var="baseLookupCode" value="WBN" />
					<apptags:lookupField items="${command.getLevelData(baseLookupCode)}" path="processFourDTO.buildingNo" cssClass="form-control" hasChildLookup="false" hasId="true" showAll="false"
						hasTableForm="true" selectOptionLabelCode="select" isMandatory="true" disabled="${command.viewMode eq 'Y' ? true : false }" />
				</div>
				<label for="text-1514453752017" class="col-sm-2 control-label required-control">Enter Building / Wing Name</label>
				<div class="col-sm-4">
					<form:input path="processFourDTO.buildingName" class="form-control" disabled="${command.viewMode eq 'Y' ? true : false }" />
				</div>
			</div>
			<div class="clear padding-bottom-20"></div>
				<div class="panel-heading padding-top-20">
								<h4 class="panel-title">
									<a data-toggle="collapse" class="collapsed"
										data-parent="#accordion_single_collapse"
										href="#ConsumerDetails"> <spring:message
											code="" text="For Storage Tank"/>
									</a>
								</h4>
							</div>

			<h4>Requirement Calculations Residential for storage</h4>


			<jsp:include page="/jsp/water/ResidentialWaterReq.jsp"></jsp:include>

			<div id="residentialWaterREqStorage"></div>

			<div class="clear"></div>
			<h4>Requirement Calculations Commercial for storage</h4>

			<jsp:include page="/jsp/water/CommercialWaterReq.jsp"></jsp:include>
			<div id="commercialWaterREqStorage"></div>
<div class="clear padding-top-20"></div>
			<table class="table table-bordered">
				<tr>
					<th colspan="3">
						<p>Total Residential Requirement = &ensp;</p>
						<form:input path="" class="form-control text-center" id="totalResidentialReq" readonly="true" />
						<p class="pull-left padding-top-10">&ensp;Ipd</p>
					</th>
					<th colspan="3">
						<p>Total Commercial Requirement = &ensp;</p>
						<form:input path="" class="form-control text-center" id="totalCommercialReq" readonly="true" />
						<p class="pull-left padding-top-10">&ensp;Ipd</p>
					</th>

					<th colspan="5">
						<p>Total Residential + Commercial Requirement = &ensp;</p>
						<form:input path="totalRequirement" class="form-control text-center" id="totalCommercialandResidential" readonly="true" />
						<p class="pull-left padding-top-10">&ensp;Ipd</p>
					</th>
				</tr>
			</table>
						<div>
						<div class="clear padding-top-20"></div>
				<div class="col-sm-4 padding-left-0">
					<table class="table table-bordered">
						<tbody>
							<tr>
								<th colspan="3" class="text-center">Storages in Ltr. (Residential)</th>
							</tr>
							<tr>
								<th></th>
								<th class="text-center">Suction Tank</th>
								<th class="text-center">O.H. Tank</th>
							</tr>
							<tr>
								<th>Domestic</th>
								<td><form:input path="processFourDTO.storage.domSuctResi" class="form-control text-center" id="resDST" readonly="true" /></td>
								<td><form:input path="processFourDTO.storage.domOhResi" class="form-control text-center" id="resDOH" readonly="true" /></td>
							</tr>
							<tr>
								<th>Flushing</th>
								<td><form:input path="processFourDTO.storage.flushSuctResi" class="form-control text-center" id="resFST" readonly="true" /></td>
								<td><form:input path="processFourDTO.storage.flushOhResi" class="form-control text-center" id="resFOH" readonly="true" /></td>
							</tr>
						</tbody>
					</table>
				</div>
				<div class="col-sm-4">
					<table class="table table-bordered">
						<tbody>
							<tr>
								<th colspan="3" class="text-center">Storages in Ltr. (Commercial)</th>
							</tr>
							<tr>
								<th></th>
								<th class="text-center">Suction Tank</th>
								<th class="text-center">O.H. Tank</th>
							</tr>
							<tr>
								<th>Domestic</th>
								<td><form:input path="processFourDTO.storage.domSuctComm" class="form-control text-center" id="comDST" readonly="true" /></td>
								<td><form:input path="processFourDTO.storage.domOhComm" class="form-control text-center" id="comDOH" readonly="true" /></td>
							</tr>
							<tr>
								<th>Flushing</th>
								<td><form:input path="processFourDTO.storage.flushSuctComm" class="form-control text-center" id="comFST" readonly="true" /></td>
								<td><form:input path="processFourDTO.storage.flushOhComm" class="form-control text-center" id="comFOH" readonly="true" /></td>
							</tr>
						</tbody>
					</table>
				</div>
				<div class="col-sm-4 padding-right-0">
					<table class="table table-bordered">
						<tbody>
							<tr>
								<th colspan="3" class="text-center">Total Tank Capacities</th>
							</tr>
							<tr>
								<th></th>
								<th class="text-center">Suction Tank</th>
								<th class="text-center">O.H. Tank</th>
							</tr>
							<tr>
								<th>Domestic</th>
								<td><form:input path="processFourDTO.storage.domSuctTotal" class="form-control text-center" id="totalDST" readonly="true" /></td>
								<td><form:input path="processFourDTO.storage.domOhTotal" class="form-control text-center" id="totalDOH" readonly="true" /></td>
							</tr>
							<tr>
								<th>Flushing</th>
								<td><form:input path="processFourDTO.storage.flushSuctTotal" class="form-control text-center" id="totalFST" readonly="true" /></td>
								<td><form:input path="processFourDTO.storage.flushOhTotal" class="form-control text-center" id="totalFOH" readonly="true" /></td>
							</tr>
							<tr>
								<th>Hydro Pneumatic</th>
								<td><form:input path="processFourDTO.storage.hydroSuctTotal" class="form-control text-center" id="totalDSTFST" readonly="true" /></td>
								<td><form:input path="processFourDTO.storage.hydroOhTotal" class="form-control text-center" id="totalDOHFOH" readonly="true" /></td>
							</tr>
						</tbody>
					</table>
				</div>
			</div>
			
				<br />

			<div class="clear"></div>


			<div class="funkyradio">
				<div class="funkyradio-primary col-sm-4 padding-left-0 pull-left">
					<form:radiobutton path="processFourDTO.pformPrintSel.abmRcFlag" id="radio-4" value="B" disabled="${command.viewMode eq 'Y' ? true : false }" />
					<label for="radio-4">In P-Form Residential + Commercial or Commercial Tank</label>
				</div>
				<div class="funkyradio-primary col-sm-4 pull-left">
					<form:radiobutton path="processFourDTO.pformPrintSel.abmRcFlag" id="radio-5" value="T" disabled="${command.viewMode eq 'Y' ? true : false }" />
					<label for="radio-5">In P-Form Total Tank</label>
				</div>
				<div class="funkyradio-primary col-sm-4 padding-right-0 pull-left">
					<form:radiobutton path="processFourDTO.pformPrintSel.abmRcFlag" id="radio-6" value="N" disabled="${command.viewMode eq 'Y' ? true : false }" />
					<label for="radio-6">In P-Form No Tank</label>
				</div>
			</div>
			
			<div class="clear"></div>
				<div class="panel-heading">
								<h4 class="panel-title">
									<a data-toggle="collapse" class="collapsed"
										data-parent="#accordion_single_collapse"
										href="#ConsumerDetails"> <spring:message
											code="" text="For Connection Design"/>
									</a>
								</h4>
							</div>

					<h4>Requirement Calculations Residential for connection design</h4>


					<jsp:include page="/jsp/water/ResidentialWaterReqStorage.jsp"></jsp:include>

					<div id="residentialWaterREq"></div>

					<div class="clear padding-top-20"></div>
					<h4>Requirement Calculations Commercial for connection design</h4>

					<jsp:include page="/jsp/water/CommercialWaterReqStorage.jsp"></jsp:include>

<div class="clear padding-top-20"></div>
					<table class="table table-bordered">
						<tr>
							<th colspan="3">
								<p>Total Residential Requirement = &ensp;</p> <form:input path="" class="form-control text-center" id="totalResidentialReqStorage" readonly="true" />
								<p class="pull-left padding-top-10">&ensp;Ipd</p>
							</th>
							<th colspan="3">
								<p>Total Commercial Requirement = &ensp;</p> <form:input path="" class="form-control text-center" id="totalCommercialReqStorage" readonly="true" />
								<p class="pull-left padding-top-10">&ensp;Ipd</p>
							</th>

							<th colspan="5">
								<p>Total Residential + Commercial Requirement = &ensp;</p> <form:input path="totalRequirementStorage" class="form-control text-center" id="totalCommercialandResidentialStorage" readonly="true" />
								<p class="pull-left padding-top-10">&ensp;Ipd</p>
							</th>
						</tr>
					</table>

				

		

			<div class="clear"></div>

			<jsp:include page="/jsp/water/CalInterimDiameter.jsp"></jsp:include>

			<section id="section4">
				<div class="panel-group accordion-toggle" id="accordion_single_collapse">
					<div class="panel panel-default">
						<div class="panel-heading">
							<h4 type="h4" class="panel-title table" id="">
								<a data-toggle="collapse" data-parent="#accordion_single_collapse" href="#CLPID">Calculation For Length Of Pipe For Internal Diameter</a>
							</h4>
						</div>
						<div id="CLPID" class="panel-collapse collapse in">
							<div class="panel-body">
								<table class="table table-bordered">
									<thead>
										<tr>
											<th colspan="6" class="text-center">Calculation For Length Of Pipe For Internal Diameter</th>
										</tr>
										<tr>
											<th>Effective Dia In Mm</th>
											<th>Total Length In Meter</th>
											<th>Lessar Dia In Mm</th>
											<th>Bigger Dia In Mm</th>
											<th>Required Lassar Dia In Mts.</th>
											<th>Required Bigger Dia In Mts.</th>
										</tr>
									</thead>
									<tbody>
										<tr>
											<td><form:input path="processFourDTO.design.effectiveDia" class="form-control text-center" id="effectiveDia" readonly="true" /></td>
											<td><form:input path="" class="form-control text-center" id="totalLength" readonly="true" /></td>
											<td><form:input path="processFourDTO.design.lesserDia" class="form-control text-center" id="lesserDia" readonly="true" /></td>
											<td><form:input path="processFourDTO.design.biggerDia" class="form-control text-center" id="biggerDia" readonly="true" /></td>
											<td><form:input path="processFourDTO.design.requiredLesserDia" class="form-control text-center" id="requiredLesserDia" readonly="true" /></td>
											<td><form:input path="processFourDTO.design.requiredBiggerDia" class="form-control text-center" id="requiredBiggerDia" readonly="true" /></td>
										</tr>
									</tbody>
								</table>
							</div>
						</div>
					</div>
				</div>
					<div class="form-group">
					<label for="" class="col-sm-2 control-label">Remark For Calculation For Length Of Pipe For Internal Diameter</label>
					<div class="col-sm-4">
						<form:textarea path="processFourDTO.design.lengthRemark" class="form-control text-center" onchange="" id="lengthReamrk" disabled="${command.viewMode eq 'Y' ? true : false }"/>
					</div>						
					<label for="" class="col-sm-2 control-label">Details of Existing Connections to be Disconnected</label>
					<div class="col-sm-4">
						<form:textarea path="processFourDTO.design.discConnRemark" class="form-control text-center" onchange="" id="discConnRemark" disabled="${command.viewMode eq 'Y' ? true : false }"/>
					</div>
				</div>
				<div class="form-group">
					<label for="" class="col-sm-2 control-label">Length of Pipe in Municipal Limit</label>
					<div class="col-sm-4">
						<form:input path="processFourDTO.design.pipeLengthML" id="lengthPipe" class="form-control text-center" onchange="calculateCharges();" disabled="${command.viewMode eq 'Y' ? true : false }"/>
					</div>
					<label for="" class="col-sm-2 control-label">Meter Size</label>
					<c:set var="baseLookupCode" value="MSZ" />
					<apptags:lookupField items="${command.getLevelData(baseLookupCode)}" path="processFourDTO.design.meterSize" cssClass="form-control text-center" hasChildLookup="false" hasId="true" showAll="false" changeHandler="calculateCharges();"
						selectOptionLabelCode="select" isMandatory="true" disabled="${command.viewMode eq 'Y' ? true : false }" />
					
				</div>
			

				<div class="form-group">
					<label for="" class="col-sm-2 control-label">Conn. Making Charges</label>
					<div class="col-sm-4">
						<!-- <div class="input-group"> -->
						<form:input path="processFourDTO.design.connMakingCharg" id="connMakingCharg" class="form-control text-center totalChargesForPay hasNumber" onchange="setTotalAmountToPAy();"
							disabled="${command.viewMode eq 'Y' ? true : false }" />
						<!-- <span class="input-group-btn">
													<button type="button" class="btn btn-primary modal-button" data-toggle="modal" data-target="#Modal"><i class="fa fa-bars" aria-hidden="true"></i></button>
												</span>
											</div> -->

					</div>
					<label for="" class="col-sm-2 control-label">Conn. Disconnection Charges</label>
					<div class="col-sm-4">
						<form:input path="processFourDTO.design.connDisconCharg" class="form-control text-center totalChargesForPay hasNumber" onchange="setTotalAmountToPAy();"
							disabled="${command.viewMode eq 'Y' ? true : false }" />
					</div>
				</div>
				<div class="form-group">
					<label for="" class="col-sm-2 control-label">Meter Fixing Charges</label>
					<div class="col-sm-4">
						<form:input path="processFourDTO.design.meterFixingCharg" id="meterFixingCharg" class="form-control text-center totalChargesForPay hasNumber" onchange="setTotalAmountToPAy();"
							disabled="${command.viewMode eq 'Y' ? true : false }" />
					</div>
					<label for="" class="col-sm-2 control-label">Meter Removal Charges</label>
					<div class="col-sm-4">
						<form:input path="processFourDTO.design.meterRemovelCharg" class="form-control text-center totalChargesForPay hasNumber" onchange="setTotalAmountToPAy();"
							disabled="${command.viewMode eq 'Y' ? true : false }" />
					</div>
				</div>
				<div class="form-group">
					<label for="" class="col-sm-2 control-label">Penalty Charges</label>
					<div class="col-sm-4">
						<form:input path="processFourDTO.design.penaltyCharg" class="form-control text-center totalChargesForPay hasNumber" onchange="setTotalAmountToPAy();"
							disabled="${command.viewMode eq 'Y' ? true : false }" />
					</div>
					<label for="" class="col-sm-2 control-label">Municipal Meter Damage Charges</label>
					<div class="col-sm-4">
						<form:input path="processFourDTO.design.meterDamageCharg" class="form-control text-center totalChargesForPay hasNumber" onchange="setTotalAmountToPAy();"
							disabled="${command.viewMode eq 'Y' ? true : false }" />
					</div>
				</div>
				<div class="form-group">
					<label for="" class="col-sm-2 control-label">Any Other Charges</label>
					<div class="col-sm-4">
						<form:input path="processFourDTO.design.anyOtherCharg" class="form-control text-center totalChargesForPay hasNumber" onchange="setTotalAmountToPAy();"
							disabled="${command.viewMode eq 'Y' ? true : false }" />
					</div>
				</div>
				<div class="form-group">
					<label for="" class="col-sm-2 control-label">Total Charges</label>
					<div class="col-sm-4">
						<form:input path="processFourDTO.design.totalCharg" class="form-control text-center" readonly="true" id="totalAmountToPAy" />
					</div>
				</div>
			</section>
			<!-- Modal -->
			<div class="modal fade" id="Modal" tabindex="-1" role="dialog" aria-labelledby="exampleModalLabel" aria-hidden="true">
				<div class="modal-dialog" role="document">
					<div class="modal-content">
						<div class="modal-header">
							<h5 class="modal-title pull-left" id="exampleModalLabel">Calculation Of Making Connection Charges</h5>
							<button type="button" class="close pull-right" data-dismiss="modal" aria-label="Close">
								<i class="fa fa-times modal-close-symbol" aria-hidden="true"></i>
							</button>
							<div class="clear"></div>
						</div>
						<div class="modal-body">
							<div class="form-group">
								<label for="" class="col-sm-6 control-label">Ferrule size</label>
								<div class="col-sm-5">
									<form:input path="" class="form-control text-center" />
								</div>
								<label for="" class="col-sm-1 padding-left-0" style="padding-top: 7px;">MM</label>
							</div>
							<div class="form-group">
								<label for="" class="col-sm-6 control-label">Size Of MPI Pipe After Ferrule</label>
								<div class="col-sm-5">
									<form:input path="" class="form-control text-center" />
								</div>
								<label for="" class="col-sm-1 padding-left-0" style="padding-top: 7px;">MM</label>
							</div>
							<div class="form-group">
								<label for="" class="col-sm-6 control-label">Length Of Pipe Connection In Municipal Limit<span class="mand">*</span></label>
								<div class="col-sm-5">
									<form:input path="" class="form-control text-center" />
								</div>
								<label for="" class="col-sm-1 padding-left-0" style="padding-top: 7px;">Meters</label>
							</div>
							<div class="form-group">
								<label for="" class="col-sm-6 control-label">Connection To Be Made<span class="mand">*</span></label>
								<c:set var="baseLookupCode" value="CSZ" />
								<apptags:lookupField items="${command.getLevelData(baseLookupCode)}" path="" cssClass="form-control" hasChildLookup="false" hasId="true" showAll="false" hasTableForm="true"
									selectOptionLabelCode="select" isMandatory="true" changeHandler="fetchRateAndCalculateAmount();" />
								<label for="" class="col-sm-1 padding-left-0" style="padding-top: 7px;">MM</label>
							</div>
							<div class="form-group">
								<label for="" class="col-sm-6 control-label">Meter Size</label>
								<div class="col-sm-5">
									<form:input path="" class="form-control text-center" />
								</div>
								<label for="" class="col-sm-1 padding-left-0" style="padding-top: 7px;">MM</label>
							</div>
							<div class="form-group">
								<label for="" class="col-sm-6 control-label">Making Connection Charges</label>
								<div class="col-sm-5">
									<form:input path="" class="form-control text-center" />
								</div>
							</div>
						</div>
						<div class="modal-footer">
							<div class="text-center">
								<button type="button" class="btn btn-success">Submit</button>
								<button type="button" class="btn btn-danger" data-dismiss="modal">Close</button>
							</div>
						</div>
					</div>
				</div>
			</div>
			<section id="section5">
				<div class="panel-group accordion-toggle" id="accordion_single_collapse">
					<div class="panel panel-default">
						<div class="panel-heading">
							<h4 type="h4" class="panel-title table" id="">
								<a data-toggle="collapse" data-parent="#accordion_single_collapse" href="#RSD">Residential Security Deposit</a>
							</h4>
						</div>
						<div id="RSD" class="panel-collapse collapse in">
							<div class="panel-body">
								<table class="table table-bordered text-center">
									<thead>
										<tr>
											<th colspan="4" class="text-center">Residential Security Deposit</th>
										</tr>
									</thead>
									<tbody>
										<tr>
											<td>
												<div class="form-group margin-bottom-0">
													<label for="" class="col-sm-6 control-label">Quantity in LPD</label>
													<div class="col-sm-6">
														<form:input path="processFourDTO.resDeposit.resiquntinlpd" class="form-control text-center" id="resiquntinlpd" readonly="true" />
													</div>
												</div>
											</td>
											<td width="27%"><label for="" class="col-sm-6 control-label">Water Charges Rule No:</label>
												<div class="col-sm-6">
													<c:set var="baseLookupCode" value="RD" />
													<apptags:lookupField items="${command.getLevelData(baseLookupCode)}" path="processFourDTO.resDeposit.resiWaterChargRule" cssClass="form-control" hasChildLookup="false" hasId="true"
														showAll="false" hasTableForm="true" selectOptionLabelCode="select" isMandatory="true" changeHandler="fetchResAndComDeposit('Residential',0);"
														disabled="${command.viewMode eq 'Y' ? true : false }" />
												</div></td>
											<td>
												<div class="form-group margin-bottom-0">
													<label for="" class="col-sm-6 control-label">Rate</label>
													<div class="col-sm-6">
														<form:input path="processFourDTO.resDeposit.resirate" class="form-control text-center" id="resrate0" readonly="true" />
													</div>
												</div>
											</td>
											<td>
												<div class="form-group margin-bottom-0">
													<label for="" class="col-sm-6 control-label">Security Deposit Required</label>
													<div class="col-sm-6">
														<form:input path="processFourDTO.resDeposit.resiSecurityDeposit" class="form-control text-center" id="resamount0" readonly="true" />
													</div>
												</div>
											</td>
										</tr>
									</tbody>
								</table>
							</div>
						</div>
					</div>
				</div>
			</section>
			<section id="section6">
				<div class="panel-group accordion-toggle" id="accordion_single_collapse">
					<div class="panel panel-default">
						<div class="panel-heading">
							<h4 type="h4" class="panel-title table" id="">
								<a data-toggle="collapse" data-parent="#accordion_single_collapse" href="#CSD">Commercial Security Deposit</a>
							</h4>
						</div>
						<form:hidden path="" id="totalComReq" />
						<div id="CSD" class="panel-collapse collapse in">
							<div class="panel-body">
								<table class="table table-bordered text-center" id="commQuntinLpdTable">
									<thead>
										<tr>
											<th colspan="5" class="text-center">Commercial Security Deposit</th>
										</tr>
										<tr>
											<th class="text-center">Type</th>
											<th class="text-center">Quantity In LPD</th>
											<th class="text-center" width="300">Water Charges Rule No</th>
											<th class="text-center">Rate</th>
											<th class="text-center">Security Deposit Required</th>
										</tr>
									</thead>
									<tbody>

										<c:forEach begin="0" end="4" varStatus="status">
											<tr>
												<td><form:input path="processFourDTO.comDeposit[${status.index}].commDepositType" class="form-control text-center" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>
												<td><form:input path="processFourDTO.comDeposit[${status.index}].commQuntinLpd" class="form-control text-center hasNumber" id="commQuntinLpd${status.index}" onblur="calculatecomLPD()" disabled="${command.viewMode eq 'Y' ? true : false }"/>
												</td>
												<td><c:set var="baseLookupCode" value="RSD" /> <form:select path="processFourDTO.comDeposit[${status.index}].commWaterChargRule" class="form-control"
														id="commWaterChargRule${status.index}" onchange="fetchResAndComDeposit('Commercial',${status.index});" disabled="${command.viewMode eq 'Y' ? true : false }">
														<form:option value="0">
															<spring:message code="" text="select" />
														</form:option>
														<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
															<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
														</c:forEach>
													</form:select></td>
												<td><form:input path="processFourDTO.comDeposit[${status.index}].commRate" class="form-control text-center" id="comrate${status.index}" readonly="true" /></td>
												<td><form:input path="processFourDTO.comDeposit[${status.index}].commSecurityDeposit" class="form-control text-center" id="comamount${status.index}" readonly="true" /></td>
											</tr>
										</c:forEach>

										<tr>
											<th class="text-center padding-top-10">Total Quantity In LPD</th>
											<td><form:input path="" class="form-control text-center" id="totalComAmount" readonly="true" /></td>
											<td colspan="3"></td>
										</tr>
									</tbody>
								</table>
							</div>
						</div>
					</div>
				</div>
			</section>
		</c:if>
		<section id="section7">
			<c:if test="${command.applicationType eq 'C'}">
				<h4>Connection Size</h4>
				<div class="form-group">
					<label for="" class="col-sm-2 control-label">Total Built Up Area</label>
					<div class="col-sm-4">
						<form:input path="processFourDTO.design.totalConstructionArea" class="form-control text-center hasNumber" value="${command.buildUpArea}" id="constArea" onchange="calculateConConnSize()" disabled="${command.viewMode eq 'Y' ? true : false }"/>
					</div>
					<label for="" class="col-sm-2 control-label">Suggested Size Of Connection</label>
					<div class="col-sm-4">
						<span class="col-sm-11 padding-left-0"><form:input path="processFourDTO.design.suggSizeOfConn" class="form-control text-center" value="${command.suggestSizeConst}" readonly="true"
								id="suggSizeOfConnConst" /></span>
						<p class="padding-top-5 padding-left-0 col-sm-1">&nbsp;mm.</p>
					</div>
				</div>
			</c:if>
			<c:if test="${command.applicationType eq 'L'}">
				<h4>Security Deposit</h4>
				<div class="form-group">
					<label for="" class="col-sm-2 control-label">Connection Size</label>
					<c:set var="baseLookupCode" value="CSZ" />
					<apptags:lookupField items="${command.getLevelData(baseLookupCode)}" path="processFourDTO.design.suggSizeOfConn" cssClass="form-control" hasChildLookup="false" hasId="true" showAll="false"
						selectOptionLabelCode="select" isMandatory="true" changeHandler="fetchSecrityDepositLabour();" disabled="${command.viewMode eq 'Y' ? true : false }"/>

					<label for="" class="col-sm-2 control-label">Deposit Amount</label>
					<div class="col-sm-4">
						<form:input path="processFourDTO.design.ldSecurityDeposit" class="form-control text-center" id="ldSecurityDeposit" readonly="true" />
					</div>
				</div>
			</c:if>

			<jsp:include page="/jsp/water/FraudulentAndMisuse.jsp"></jsp:include>
		</section>

		<c:if test="${command.viewMode eq 'Y'}">
		<div class="text-center">
			<form:button type="button" class="btn btn-danger" onclick="backFour(this,${command.processLevel})" id="back">Back</form:button>
			</div>
		</c:if>


				<c:if test="${command.viewMode ne 'Y'}">
					<div id="buttDiv">
						<apptags:CheckerActionForNewWater hideForward="true" hideRejection="true" hideFinalRejection="true"></apptags:CheckerActionForNewWater>

						<div class="text-center">
							<c:if test="${command.applicationType eq 'H' || command.applicationType eq 'P'}">
								<form:button type="button" class="btn btn-blue-2" onclick="openProcessFourForm(this)" id="submitdiv">Add More details</form:button>
							</c:if>
							<form:button type="button" class="btn btn-blue-2" onclick="saveOrUpdate(this)" id="submitdiv">
								<spring:message code="water.btn.submit" />
							</form:button>
							<input type="button" class="btn btn-danger" onclick="window.location.href='AdminHome.html'" value="<spring:message code="water.btn.cancel"/>" />

							<c:if test="${command.slumOrNonSlum eq 'S'}">
								<button type="button" class="btn btn-blue-2" onclick="generateFpLetter(this)" id="fpLetterId">
									<spring:message code="" text="Generate FP-Letter" />
								</button>
							</c:if>
							<button onclick="window.print();" class="btn btn-primary hidden-print">
								<i class="fa fa-print"></i>
								<spring:message code="" text="Print" />
							</button>
						</div>
					</div>
				</c:if>
				
			</div>	
			<c:if test="${command.processPrint }">
					<div class="text-center">
						<button onclick="printDiv('Pro4Div');" class="btn btn-primary hidden-print">
							<i class="fa fa-print"></i>
							<spring:message code="" text="Print" />
						</button>
					</div>
				</c:if>
			
			
	</div>
	</form:form>
</div>

<script>
splitSize();
</script>