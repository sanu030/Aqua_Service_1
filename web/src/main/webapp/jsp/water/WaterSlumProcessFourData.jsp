<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/water/ProcessFourSlum.js"></script>
<script>
$('#viewProcessDiv').find('input, textarea, select').attr('disabled','disabled');
$('#processviewDivList').find('input, textarea, select').attr('disabled','disabled');
</script>


<form:form action="SlumProcessFour.html" class="form-horizontal form" name="SlumProcessFour" id="SlumProcessFour">
<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv" style="display: none;"></div>
<jsp:include page="/jsp/tiles/validationerror.jsp" />
<div class="text-center"><h4>Connection Type : ${command.csmrInfo.ccnCategoryDesc}</h4></div>
	<c:if test="${command.processLevel eq '1'}">
	<a href="#" onclick=""><input type="button" class="btn btn btn-info" value="<spring:message code="" text="Process One"/>" /></a>
	<a href="#" onclick=""><input type="button" class="btn btn btn-info" value="<spring:message code="" text="Process Two"/>" disabled="true"/></a>
	</c:if>
	<div class="padding-top-20" id="viewPro3Div"></div>		
	<form:hidden path="" value="${command.resNoRes}" id="applicationType" />
	<form:hidden path="" value="${command.slumOrNonSlum}" id="slumNonSlum" />
	<div id="proSlumDiv">
	
	<input type="hidden" id="appId" value="${command.csmrInfo.apmApplicationId}" />
	<input type="hidden" id="taskId" value="${command.workflowActionDto.taskId}" />
	<input type="hidden" id="serviceId" value="${command.serviceId}" />
	<table class="table table-bordered">
		<tbody>
			<tr>
				<th>Applicant Name:</th>
				<td>${command.csmrInfo.csOldName}</td>
				<th>IDN No.:</th>
				<td>${command.csmrInfo.apmApplicationId}</td>				
				<th>Creation Date:</th>
				<td>${command.csmrInfo.createdDate}</td>
			</tr>
			<tr>
				<th>Licenced Plumber:</th>
				<td>${command.csmrInfo.plumberNumber}</td>
				<th>Purpose Of Main Connection:</th>
				<td>${command.csmrInfo.trmGroupDesc}</td>
				<th>Type Of Connection:</th>
				<td>${command.csmrInfo.ccnCategoryDesc}</td>
			</tr>
			<tr>
				<th>Application For Water Connection At:</th>
				<td colspan="3">${command.csmrInfo.address.csCcnSite}</td>
				<th>Landmark:</th>
				<td>${command.csmrInfo.address.csAddressLine4}</td>
			</tr>
		</tbody>
	</table>
	<br />
	<c:if test="${command.processLevel eq '1'}">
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
													<apptags:filedownload filename="${singleDoc.lookUpCode}" dmsDocId="${singleDoc.lookUpType}" filePath="${download}" actionUrl="SlumProcessFour.html?Download"></apptags:filedownload>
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
	
	<div class="panel-group accordion-toggle" id="accordion_single_collapse">
		<div class="panel panel-default ownerDetails">
			<div class="panel-heading">
				<h4 class="panel-title">
					<a data-toggle="collapse" class="collapsed" data-parent="#accordion_single_collapse" href="#additionalOwner"> <spring:message code="water.additionalOwner" />
					</a>
				</h4>
			</div>
			<div id="additionalOwner" class="">
				<div class="panel-body">
						<table class="table table-bordered" id="tbl1">
							<tr>
								<th><spring:message code="water.title" /> <span class="mand">*</span></th>
								<th><spring:message code="water.owner.details.fname" /> <span class="mand">*</span></th>
								<th><spring:message code="water.owner.details.mname" /></th>
								<th><spring:message code="water.owner.details.lname" /> <span class="mand">*</span></th>
								<th><spring:message code="" text="Eligibility" /> <span class="mand">*</span></th>
								<th><spring:message code="" text="Eligibility Doc No." /></th>
								<th><spring:message code="" text="Address Proof" /> <span class="mand">*</span></th>
								<th><spring:message code="" text="Address Proof Doc No." /></th>

								<th><spring:message code="" text="Remark" /></th>

								<th><spring:message code="" text="Eligible Member" /></th>
							</tr>

							<c:forEach items="${command.csmrInfo.ownerList}" var="details" varStatus="status">
								<tr id="tr${status.count-1}" class="ownerClass">
									<td><c:set var="baseLookupCode" value="TTL" /> <form:select path="csmrInfo.ownerList[${status.count-1}].ownerTitle" class="form-control" id="ownerTitle${status.count-1}"
											data-rule-required="true" disabled="true"
										>
											<form:option value="">
												<spring:message code="water.sel.title" />
											</form:option>
											<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
												<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
											</c:forEach>
										</form:select></td>
									<td><form:input name="" type="text" class="form-control hasCharacter" path="csmrInfo.ownerList[${status.count-1}].ownerFirstName" id="ownerFName${status.count-1}"
											data-rule-required="true" readonly="true"
										></form:input></td>
									<td><form:input name="" type="text" class="form-control hasCharacter" path="csmrInfo.ownerList[${status.count-1}].ownerMiddleName" id="ownerMName${status.count-1}" readonly="true"></form:input></td>
									<td><form:input name="" type="text" class="form-control hasCharacter" path="csmrInfo.ownerList[${status.count-1}].ownerLastName" id="ownerLName${status.count-1}"
											data-rule-required="true" readonly="true"
										></form:input></td>
									<td><c:set var="baseLookupCode" value="DOC" /> <form:select path="csmrInfo.ownerList[${status.count-1}].caoEligible" class="form-control" id="caoEligible${status.count-1}"
											data-rule-required="true" disabled="true"
										>
											<form:option value="">
												<spring:message code="" text="select" />
											</form:option>
											<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
												<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
											</c:forEach>
										</form:select></td>
									<td><span class="col-lg-10 padding-left-0"> <form:input name="" type="text" class="form-control" path="csmrInfo.ownerList[${status.count-1}].caoEligibleDoc"
												id="caoEligibleDoc${status.count-1}" data-rule-required="true" readonly="true"
											></form:input></span> <span class="col-lg-1 padding-right-0 padding-left-0"><form:checkbox class="margin-left-0" path="csmrInfo.ownerList[${status.count-1}].memStatus" value="Y" disabled="true" /></span></td>

									<td><c:set var="baseLookupCode" value="ADD" /> <form:select path="csmrInfo.ownerList[${status.count-1}].caoAddEligible" class="form-control" id="caoAddEligible${status.count-1}"
											data-rule-required="true" disabled="true"
										>
											<form:option value="">
												<spring:message code="" text="select" />
											</form:option>
											<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
												<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
											</c:forEach>
										</form:select></td>
									<td><span class="col-lg-10 padding-left-0"> <form:input name="" type="text" class="form-control" path="csmrInfo.ownerList[${status.count-1}].caoAddEligibleDoc"
												id="caoAddEligibleDoc${status.count-1}" data-rule-required="true" readonly="true"
											></form:input></span> <span class="col-lg-1 padding-right-0 padding-left-0"><form:checkbox class="margin-left-0" path="csmrInfo.ownerList[${status.count-1}].docStatus" value="Y" disabled="true" /></span></td>


									<td><form:input name="" type="text" class="form-control" path="csmrInfo.ownerList[${status.count-1}].remark" id="remark${status.count-1}" data-rule-required="true" readonly="true"></form:input>

									</td>
									<td><span class="col-lg-1 padding-left-30"> <form:checkbox class="margin-left-0 eligibleClass" path="csmrInfo.ownerList[${status.count-1}].wtReqEligbl" value="${command.csmrInfo.ownerList[status.count-1].wtReqEligbl eq null ? 'Y' : command.csmrInfo.ownerList[status.count-1].wtReqEligbl}" id="wtReqEligbl${status.count-1}"
												onclick="setCalculateCountInput(0,0);"
											/></span></td>

								</tr>
							</c:forEach>
						</table>
				</div>
			</div>
		</div>
	</div>
	<div class="clear"></div>

		<c:if test="${command.resNoRes eq 'R'}">
		<c:set var="type" value="Residential"></c:set>
		<input type="hidden" value="Residential" id="type">
		<c:set var="stat" value="0"></c:set>
			<table class="table table-bordered" id="residentialCal${stat}">
				<!-- <tr>
									<th colspan="9" class="text-center">Residential Requirement Calculations</th>
								</tr> -->
				<tr>
					<th width="7%" class="text-center">Houses</th>
					<apptags:lookupFieldSet baseLookupCode="SRT" hasId="true" pathPrefix="processFourDTO.requirementCalRes[${stat}].floor[0].usage" isMandatory="true" hasLookupAlphaNumericSort="true"
						hasSubLookupAlphaNumericSort="true" cssClass="form-control required-control" showAll="false" hasTableForm="true" showData="false" columnWidth="12%"/>
					<th width="9%" class="text-center">Input Types</th>
					<th width="9%" class="text-center">No Of Persons</th>
					<th width="9%" class="text-center">Consumption per LPCD (C)</th>
					<th width="9%" class="text-center">SubTotal</th>
					<th class="text-center">Total</th>
					<th class="text-center"><a data-toggle="tooltip" data-placement="top" title="" class="btn btn-blue-2 btn-sm" data-original-title="<spring:message code="water.add"/>" id="addResidential${stat}"
			onclick="addResidential(${stat})" ><i class="fa fa-plus"></i></a></th>

				</tr>
				<c:choose>
				<c:when test="${command.processFourDTO.requirementCalRes eq null || empty command.processFourDTO.requirementCalRes}">
				<tr class="residentialReq${stat}">
					<td><form:input path="processFourDTO.requirementCalRes[${stat}].floor[0].floor" class="form-control removeSpecialCharacter" id="resfloor${stat}0" /></td>
					
					<apptags:lookupFieldSet baseLookupCode="SRT" hasId="true" pathPrefix="processFourDTO.requirementCalRes[${stat}].floor[0].usage" isMandatory="true" hasLookupAlphaNumericSort="true"
						hasSubLookupAlphaNumericSort="true" cssClass="form-control required-control " showAll="false" hasTableForm="true" showData="true" columnWidth="10%"	/>

					<td id="input${stat}"><c:set var="baseLookupCode" value="WNI" /> <form:select path="processFourDTO.requirementCalRes[${stat}].floor[0].noOfInput" class="form-control" id="resnoOfInput${stat}0" multiple="multiple" >
							<form:option value="0">
								<spring:message code="" text="select" />
							</form:option>
							<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
								<form:option value="${lookUp.lookUpCode}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
							</c:forEach>
						</form:select> <script>
											  $(document).ready(function(){
												   var values='${command.processFourDTO.requirementCalRes[0].floor[0].noOfInput}';
												if(values!='' && values!='undefined' &&  values!=null){
												   var array = values.split(',');
												   $('#resnoOfInput00').val(array);
												}
											   });
								 </script></td>
					<td id="input${stat}0">
							<form:input path="processFourDTO.requirementCalRes[0].floor[0].inputNo[0].input" class="form-control hasNumber" onblur="fetchWaterRequirement(${stat},0);"
								id="input${stat}00"/></td>
					<td id="inputLPCD${stat}0">
							<form:select path="processFourDTO.requirementCalRes[${stat}].floor[0].inputNo[0].inputLPCD" class="form-control hasNumber" onblur="fetchWaterRequirement(${stat},0);"
								id="inputLPCD${stat}00">
								<form:option value="0">select</form:option><form:option value="45">45</form:option><form:option value="90">90</form:option><form:option value="135">135</form:option><form:option value="150">150</form:option>
								</form:select></td>
					<td id="inputSubTotal${stat}0">
							<form:input path="processFourDTO.requirementCalRes[${stat}].floor[0].inputNo[0].subTotal" class="form-control hasNumber" onblur="fetchWaterRequirement(${stat},0);"
								id="inputSubTotal${stat}00"/></td>

					<td><form:input path="processFourDTO.requirementCalRes[${stat}].floor[0].total" class="form-control text-center totalResidential hasNumber" id="restotal${stat}0" readonly="true" /> 
					<form:hidden path="processFourDTO.requirementCalRes[${stat}].floor[0].totalPersons" class="form-control text-center totalPersonResidential " id="restotalPerson${stat}0"/></td>
				<td><a data-toggle="tooltip" data-placement="top" title="" class="btn btn-danger btn-sm" data-original-title="<spring:message code="water.delete"/>" id="deleteResidential${stat}0" onclick="removeResidential(${stat},0)" ><i class="fa fa-trash"></i></a></td>
				</tr>
</c:when>
<c:otherwise>
			<c:forEach var="link" varStatus="status" items="${command.processFourDTO.requirementCalRes}">
			<tr class="residentialReq${status.count-1}">
					<td><form:input path="processFourDTO.requirementCalRes[${status.count-1}].floor[${status.count-1}].floor" class="form-control removeSpecialCharacter"
							id="resfloor${status.count-1}${status.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }"/></td>
					
					<apptags:lookupFieldSet baseLookupCode="SRT" hasId="true" pathPrefix="processFourDTO.requirementCalRes[${status.count-1}].floor[${status.count-1}].usage" isMandatory="true"
						hasLookupAlphaNumericSort="true" hasSubLookupAlphaNumericSort="true" cssClass="form-control required-control " showAll="false" hasTableForm="true" showData="true" columnWidth="10%" disabled="${command.viewMode eq 'Y' ? true : false }"/>

					<td id="input${status.count-1}"><c:set var="baseLookupCode" value="WNI" /> <form:select path="processFourDTO.requirementCalRes[${status.count-1}].floor[${status.count-1}].noOfInput"
							class="form-control" id="resnoOfInput${status.count-1}${status.count-1}" multiple="multiple" disabled="${command.viewMode eq 'Y' ? true : false }">
							<form:option value="0">
								<spring:message code="" text="select" />
							</form:option>
							<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
								<form:option value="${lookUp.lookUpCode}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
							</c:forEach>
						</form:select> <script>
											  $(document).ready(function(){
												   var values='${command.processFourDTO.requirementCalRes[status.count-1].floor[status.count-1].noOfInput}';
												   if(values!='' && values!='undefined' &&  values!=null){
													   var array = values.split(',');
												   $('#resnoOfInput'+'${status.count-1}${status.count-1}').val(array);
												   }
											   });
								 </script></td>

					<td id="input${status.count-1}${status.count-1}">
							<form:input path="processFourDTO.requirementCalRes[${status.count-1}].floor[${status.count-1}].inputNo[0].input" class="form-control hasNumber"
								onblur="fetchWaterRequirement(${status.count-1},${status.count-1});" id="input${status.count-1}${status.count-1}0" disabled="${command.viewMode eq 'Y' ? true : false }" />
</td>
					<td id="inputLPCD${status.count-1}${status.count-1}">
							<form:select path="processFourDTO.requirementCalRes[${status.count-1}].floor[${status.count-1}].inputNo[0].inputLPCD" class="form-control hasNumber"
								onblur="fetchWaterRequirement(${status.count-1},${status.count-1});" id="inputLPCD${status.count-1}${status.count-1}0" disabled="${command.viewMode eq 'Y' ? true : false }">
								<%-- <form:option value="${command.processFourDTO.requirementCalRes[status.count-1].floor[status.count-1].inputNo[inpStatus.count-1].inputLPCD}"></form:option> --%>
								<form:option value="0">select</form:option><form:option value="45">45</form:option><form:option value="90">90</form:option><form:option value="135">135</form:option><form:option value="150">150</form:option>
								</form:select>
						</td>
					
					<td id="inputSubTotal${status.count-1}${status.count-1}">
							<form:input path="processFourDTO.requirementCalRes[${status.count-1}].floor[${status.count-1}].inputNo[0].subTotal" class="form-control hasNumber"
								onblur="fetchWaterRequirement(${status.count-1},${status.count-1});" id="inputSubTotal${status.count-1}${status.count-1}0" disabled="${command.viewMode eq 'Y' ? true : false }"/>

						</td>
					
					<td><form:input path="processFourDTO.requirementCalRes[${status.count-1}].floor[${status.count-1}].total" class="form-control text-center totalResidential"	id="restotal${status.count-1}${status.count-1}" readonly="true" /> 
					<form:hidden path="processFourDTO.requirementCalRes[${status.count-1}].floor[${status.count-1}].totalPersons" class="form-control text-center totalPersonResidential" id="restotalPerson${status.count-1}${status.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }" /> </td>


					<td><a data-toggle="tooltip" data-placement="top" title="" class="btn btn-danger btn-sm" data-original-title="<spring:message code="water.delete"/>" id="deleteResidential${status.count-1}${status.count-1}" onclick="removeResidential(${status.count-1},${status.count-1})" ><i class="fa fa-trash"></i></a></td>
					
			</tr>
			</c:forEach>
</c:otherwise>
</c:choose>
			</table>
		</c:if>
		<c:if test="${command.resNoRes eq 'NR'}">
		<c:set var="type" value="Commercial"></c:set>
		<input type="hidden" value="Commercial" id="type">
		<c:set var="comId" value="0"></c:set>
			<table class="table table-bordered" id="commercialCal0">
				<!-- <tr>
									<th colspan="9" class="text-center">Residential Requirement Calculations</th>
								</tr> -->
				<tr>
					<th width="7%" class="text-center">Shops</th>
					<apptags:lookupFieldSet baseLookupCode="SCT" hasId="true" pathPrefix="processFourDTO.requirementCalCom[0].floor[0].usage" isMandatory="true" hasLookupAlphaNumericSort="true"
						hasSubLookupAlphaNumericSort="true" cssClass="form-control required-control" showAll="false" hasTableForm="true" showData="false" columnWidth="12%"/>
					<th width="9%" class="text-center">Input Types</th>
					<th width="9%" class="text-center">No Of Persons</th>				
					<th width="9%" class="text-center">Logic behind the input fields/ number of persons</th>		
					<th width="9%" class="text-center">Consumption per LPCD (C)</th>
					<th width="9%" class="text-center">SubTotal</th>
					<th class="text-center">Total</th>
					<th class="text-center"><a data-toggle="tooltip" data-placement="top" title="" class="btn btn-blue-2 btn-sm" data-original-title="<spring:message code="water.add"/>" id="addCommertial${comId}" onclick="addCommerial(${comId})"><i class="fa fa-plus"></i></a></th>
				</tr>
				<c:choose>
				<c:when test="${command.processFourDTO.requirementCalCom eq null || empty command.processFourDTO.requirementCalCom}">
				<tr class="commercialReq${comId}">
					<td><form:input path="processFourDTO.requirementCalCom[${comId}].floor[0].floor" class="form-control removeSpecialCharacter" id="comfloor${comId}0" /></td>
					<apptags:lookupFieldSet baseLookupCode="SCT" hasId="true" pathPrefix="processFourDTO.requirementCalCom[${comId}].floor[0].usage" isMandatory="true" hasLookupAlphaNumericSort="true"
						hasSubLookupAlphaNumericSort="true" cssClass="form-control required-control " showAll="false" hasTableForm="true" showData="true" columnWidth="10%"/>
					<td><c:set var="baseLookupCode" value="WNI" /> <form:select path="processFourDTO.requirementCalCom[${comId}].floor[0].noOfInput" class="form-control" id="comnoOfInput${comId}0" multiple="multiple">
							<form:option value="0">
								<spring:message code="" text="select" />
							</form:option>
							<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
								<form:option value="${lookUp.lookUpCode}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
							</c:forEach>
						</form:select> <script>
											  $(document).ready(function(){
												   var values='${command.processFourDTO.requirementCalCom[0].floor[0].noOfInput}';
												   if(values!='' && values!='undefined' &&  values!=null){
												var array = values.split(',');
												   $('#comnoOfInput00').val(array);
												   }
											   });
										 </script></td>
					<td id="comInput${comId}0">
							<form:input path="processFourDTO.requirementCalCom[${comId}].floor[0].inputNo[0].input" class="form-control hasNumber" onblur="fetchWaterRequirementCom(${comId},0);"
								id="comInput${comId}00"
							/></td>
					<td id="comLogic${comId}0">							
							<form:textarea path="processFourDTO.requirementCalCom[${comId}].inputFieldLogic" class="form-control" id="comLogic${comId}00"/>
						</td>	
					<td id="comInputLPCD00">
							<form:select path="processFourDTO.requirementCalCom[${comId}].floor[0].inputNo[0].inputLPCD" class="form-control hasNumber" onblur="fetchWaterRequirementCom(${comId},0);"
								id="comInputLPCD${comId}00"
							>
							<form:option value="0">select</form:option><form:option value="0">0</form:option><form:option value="15">15</form:option><form:option value="20">20</form:option><form:option value="25">25</form:option><form:option value="30">30</form:option><form:option value="45">45</form:option><form:option value="70">70</form:option><form:option value="90">90</form:option><form:option value="135">135</form:option><form:option value="180">180</form:option><form:option value="225">225</form:option><form:option value="320">320</form:option><form:option value="340">340</form:option><form:option value="450">450</form:option>
							</form:select>

						</td>
					<td id="comInputSubTotal${comId}0">
							<form:input path="processFourDTO.requirementCalCom[${comId}].floor[0].inputNo[0].subTotal" class="form-control hasNumber" onblur="fetchWaterRequirementCom(${comId},0);"
								id="comInputSubTotal${comId}00"
							/>
</td>

					<td><form:input path="processFourDTO.requirementCalCom[${comId}].floor[0].total" class="form-control text-center totalCommercial hasNumber" id="comtotal${comId}0" readonly="true" /> <form:hidden
							path="processFourDTO.requirementCalCom[${comId}].floor[0].totalPersons" class="form-control text-center totalPersonCommercial " id="comtotalPerson${comId}0"
						/></td>
					<td><a data-toggle="tooltip" data-placement="top" title="" class="btn btn-danger btn-sm" data-original-title="<spring:message code="water.delete"/>"
						id="deleteCommercial${comId}0" onclick="removeCommerial(${comId},0)"><i class="fa fa-trash"></i></a></td>	
				</tr></c:when>
				<c:otherwise>
					<c:forEach var="link" varStatus="status" items="${command.processFourDTO.requirementCalCom}">
				<tr class="commercialReq${status.count-1}">
					
					<td><form:input path="processFourDTO.requirementCalCom[${status.count-1}].floor[${status.count-1}].floor" class="form-control removeSpecialCharacter"
							id="comfloor${status.count-1}${status.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }"/></td>				
					<apptags:lookupFieldSet baseLookupCode="SCT" hasId="true" pathPrefix="processFourDTO.requirementCalCom[${status.count-1}].floor[${status.count-1}].usage" isMandatory="true"
						hasLookupAlphaNumericSort="true" hasSubLookupAlphaNumericSort="true" cssClass="form-control required-control " showAll="false" hasTableForm="true" showData="true" columnWidth="10%" disabled="${command.viewMode eq 'Y' ? true : false }"/>
					
					<td><c:set var="baseLookupCode" value="WNI" /> <form:select path="processFourDTO.requirementCalCom[${status.count-1}].floor[${status.count-1}].noOfInput" class="form-control"
							id="comnoOfInput${status.count-1}${status.count-1}" multiple="multiple"  disabled="${command.viewMode eq 'Y' ? true : false }">
							<form:option value="0">
								<spring:message code="" text="select" />
							</form:option>
							<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
								<form:option value="${lookUp.lookUpCode}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
							</c:forEach>
						</form:select> <script>
											  $(document).ready(function(){
												   var values='${command.processFourDTO.requirementCalCom[status.count-1].floor[status.count-1].noOfInput}';
												   if(values!='' && values!='undefined' &&  values!=null){
													   var array = values.split(',');
												   $('#comnoOfInput'+'${status.count-1}${status.count-1}').val(array);
												   }
											   });
										 </script></td>		
					<td id="comInput${status.count-1}${status.count-1}">
							
							<form:input path="processFourDTO.requirementCalCom[${status.count-1}].floor[${status.count-1}].inputNo[0].input" class="form-control hasNumber"
								onblur="fetchWaterRequirementCom(${status.count-1},${status.count-1});" id="comInput${status.count-1}${status.count-1}0" disabled="${command.viewMode eq 'Y' ? true : false }" />
						</td>
					<td>							
							<form:textarea path="processFourDTO.requirementCalCom[${comId}].inputFieldLogic" class="form-control" id="comLogic${status.count-1}${status.count-1}0"/>
					</td>	
					<td id="comInputLPCD${status.count-1}${status.count-1}">
						
							<form:select path="processFourDTO.requirementCalCom[${status.count-1}].floor[${status.count-1}].inputNo[0].inputLPCD" class="form-control hasNumber"
								onchange="fetchWaterRequirement(${status.count-1},${status.count-1});" id="comInputLPCD${status.count-1}${status.count-1}0" disabled="${command.viewMode eq 'Y' ? true : false }">
								<%-- <form:option value="${command.processFourDTO.requirementCalCom[status.count-1].floor[status.count-1].inputNo[inpStatus.count-1].inputLPCD}"></form:option> --%>
								<form:option value="0">select</form:option><form:option value="0">0</form:option><form:option value="15">15</form:option><form:option value="20">20</form:option><form:option value="25">25</form:option><form:option value="30">30</form:option><form:option value="45">45</form:option><form:option value="70">70</form:option><form:option value="90">90</form:option><form:option value="135">135</form:option><form:option value="180">180</form:option><form:option value="225">225</form:option><form:option value="320">320</form:option><form:option value="340">340</form:option><form:option value="450">450</form:option>
								</form:select>
								
						</td>
					
					<td id="comInputSubTotal${status.count-1}${status.count-1}">
						
							<form:input path="processFourDTO.requirementCalCom[${status.count-1}].floor[${status.count-1}].inputNo[0].subTotal" class="form-control hasNumber"
								id="comInputSubTotal${status.count-1}${status.count-1}0" disabled="${command.viewMode eq 'Y' ? true : false }"/>

						</td>
					<td><form:input path="processFourDTO.requirementCalCom[${status.count-1}].floor[${status.count-1}].total" class="form-control text-center totalCommercial" readonly="true" id="comtotal${status.count-1}${status.count-1}" /> 
					<form:hidden path="processFourDTO.requirementCalCom[${status.count-1}].floor[${status.count-1}].totalPersons" class="form-control text-center totalPersonCommercial" id="comtotalPerson${status.count-1}${status.count-1}" />							
							</td>

					<td><a data-toggle="tooltip" data-placement="top" title="" class="btn btn-danger btn-sm" data-original-title="<spring:message code="water.delete"/>"
						id="deleteCommercial${status.count-1}${status.count-1}" onclick="removeCommerial(${status.count-1},${status.count-1})"><i class="fa fa-trash"></i></a></td>
				</tr>
				</c:forEach>
				</c:otherwise>
				</c:choose>
			</table>
		</c:if>



	<form:hidden path="" class="form-control text-center" id="totalResidentialReq" readonly="true" />
	<form:hidden path="" class="form-control text-center" id="totalCommercialReq" readonly="true" />
	<form:hidden path="totalRequirement" class="form-control text-center" id="totalCommercialandResidential" readonly="true" />


	<div class="clear"></div>
	<div class="col-sm-4 padding-left-0">
		<table class="table table-bordered">
			<tbody>
				<tr>
					<th colspan="2" class="text-center">Requirement In LPD</th>
				</tr>
				<tr>
					<td><form:input path="processFourDTO.requirementCalRes[0].floor[0].totalLpd" class="form-control text-center" id="totalLPD" readonly="true" /></td>
				</tr>
			</tbody>
		</table>
	</div>
	<div class="clear"></div>
	<div>
		<jsp:include page="/jsp/water/calInterrimDiameterSlum.jsp">
		<jsp:param name="type" value="${type}" />
		</jsp:include>
	</div>

	<div class="clear"></div>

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
	<div class="form-group">
		<c:if test="${command.resNoRes eq 'R'}">
			<label for="" class="col-sm-2 control-label">Security Deposit</label>
			<div class="col-sm-4">
				<form:input path="processFourDTO.resDeposit.resiSecurityDeposit" class="form-control text-center" id="securityDeposit" readonly="true" />
			</div>
		</c:if>
		<c:if test="${command.resNoRes eq 'NR'}">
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
	</div>
	<div class="clear"></div>
	<jsp:include page="/jsp/water/FraudulentAndMisuse.jsp"></jsp:include>
	<div class="clear"></div>
<h4 class="panel-title" align="left" >Existing Connection</h4>
	<table id="myTable" class="table table-bordered">
		<tr>
			<th class="text-center" width="2%">Sr. No.</th>
			<th class="text-center">Connection Code (CCN)</th>
			<th class="text-center" width="10%">Secretory Name</th>
			<th class="text-center">Case No.</th>
			<th class="text-center">MRB No. / Folio No.</th>
			<th class="text-center">CCN Status</th>
			<th class="text-center">Under Section Of MMC Act</th>
			<th class="text-center" width="5%">WC Rate</th>
			<th class="text-center">OS Bill Amount AS On Date</th>
			<th class="text-center" width="5%">Meter Size</th>
			<th class="text-center" width="5%">Connection Size</th>
			<th class="text-center" width="10%">Last Bill Date</th>
			<th class="text-center">File Status</th>
		</tr>


		<c:forEach items="${command.linkDetails}" var="data" varStatus="status">
			<tr>

				<td><form:input type="text" class="form-control" path="" id="SrNo0" value="${status.count}" readonly="true"></form:input></td>

				<td><form:input type="text" class="form-control" path="" id="consumerNo0" value="${data.lcOldccn}" readonly="true"></form:input></td>
				<td><form:input type="text" class="form-control" path="" id="secretory0" value="${data.secretoryName}" readonly="true"></form:input></td>
				<td><form:input type="text" class="form-control" path="" id="caseNo0" value="${data.csIdn.csCaseN}" readonly="true"></form:input></td>
				<td><form:input type="text" class="form-control" path="" id="folioNo0" value="${data.folioNo}" readonly="true"></form:input></td>
				<td><form:input type="text" class="form-control" path="" id="ccnStatus0" value="${data.csIdn.csCcnStatus}" readonly="true"></form:input></td>
				<td><form:input type="text" class="form-control" path="" id="act0" value="${data.csIdn.sectionDesc}" readonly="true"></form:input></td>
				<td><form:input type="text" class="form-control" path="" id="rate0" value="${data.csIdn.rateCode}" readonly="true"></form:input></td>
				<td><form:input type="text" class="form-control" path="" id="osBill0" value="${data.osAmount}" readonly="true"></form:input></td>
				<td><form:input type="text" class="form-control" path="" id="metersize0" value="${data.meterSize}" readonly="true"></form:input></td>
				<td><form:input type="text" class="form-control" path="" id="ccnSize0" value="${data.ccnSize}" readonly="true"></form:input></td>
				<td><form:input type="text" class="form-control" path="" id="billdate0" value="${data.billDate}" readonly="true"></form:input></td>
				<td><form:input type="text" class="form-control" path="" id="fileStatus0" value="${data.fileStatus}" readonly="true"></form:input></td>
			</tr>
		</c:forEach>
	</table>
</div>

				<div class="form-group margin-top-20" id="remarkId">
					<c:forEach var="remarks" items="${command.remarkList}" varStatus="status">
					<div class="form-group">
						<label for="" class="col-sm-2 control-label "><spring:message code="" text="${command.desgnNameList[status.index]} Remark" /></label>
						<div class="col-sm-10">
							<input type="text" value="${command.remarkList[status.index]}" class="form-control margin-bottom-5" readonly="readonly" />
						</div>
						</div>
					</c:forEach>
				</div>

	<c:if test="${command.viewMode ne 'Y'}">
		<apptags:CheckerActionForNewWater hideForward="true" hideSendback="true" hideRejection="true"></apptags:CheckerActionForNewWater>
		<div class="text-center">
			<button type="button" class="btn btn-blue-2" onclick="proceed(this)" id="submitdiv">
				<spring:message code="water.btn.submit" />
			</button>
			<input type="button" class="btn btn-danger" onclick="window.location.href='AdminHome.html'" value="<spring:message code="water.btn.cancel"/>" />
		<button type="button" class="btn btn-blue-2" onclick="generateFpLetter(this)" id="fpLetterId"><spring:message code="" text="Generate FP-Letter"/></button>
			<button onclick="printdiv('proSlumDiv');" class="btn btn-primary hidden-print">
				<i class="fa fa-print"></i>
				<spring:message code="" text="Print" />
			</button>
		</div>

	</c:if>


</form:form>
<script>
splitSize();
</script>