<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/water/ProcessOne.js"></script>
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
<form:form action="ProcessOne.html" class="form-horizontal form" name="ProcessOne" id="ProcessOne">
<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv" style="display: none;"></div>
	<jsp:include page="/jsp/tiles/validationerror.jsp" />
	<input type="hidden" id="appId" value="${command.csmrInfo.apmApplicationId}" />
	<input type="hidden" id="slumNonSlum" value="${command.slumOrNonSlum}" />
	
<c:if test="${command.processLevel eq '1'}">
<div class="text-center"><h4>Connection Type : ${command.csmrInfo.ccnCategoryDesc}</h4></div>
	<a href="#" onclick=""><input type="button" class="btn btn btn-info" value="<spring:message code="" text="Process 1&2"/>" /></a>
	<a href="#" onclick=""><input type="button" class="btn btn btn-info" value="<spring:message code="" text="Process Three"/>" disabled="disabled"/></a>
	<a href="#" onclick=""><input type="button" class="btn btn btn-info" value="<spring:message code="" text="Process Four"/>" disabled="disabled"/></a>
	<a href="#" onclick=""><input type="button" class="btn btn btn-info" value="<spring:message code="" text="Process Five"/>" disabled="disabled"/></a>
	</c:if>

	<c:if test="${command.serviceShrtName eq 'ADCR' }">
		<button type="button" class="btn btn btn-primary" onclick="adcrView()" id="submitdiv">
			<spring:message code="water.adcr.data" text="AutoDCR Request Data" />
		</button>
	</c:if>
	<div class="padding-top-20" id="viewPro1Div"></div>						
	<div id="ProcessOneDiv">	
	<c:set var="viewMode" value="${command.viewMode}"></c:set>												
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
													<apptags:filedownload filename="${singleDoc.lookUpCode}" dmsDocId="${singleDoc.lookUpType}" filePath="${download}" actionUrl="ProcessOne.html?Download"></apptags:filedownload>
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

	<form:hidden path="" value="${command.applicationType}" id="applicantType" />
	<input type="hidden" id="appId" value="${command.csmrInfo.apmApplicationId}" />
	<input type="hidden" id="taskId" value="${command.workflowActionDto.taskId}" />
	<input type="hidden" id="serviceId" value="${command.serviceId}" />
	<div class="form-group">
		<label for="" class="col-xs-2 control-label">Case No./File No.<span class="mand">*</span></label>
		<div class="col-xs-4">
			<form:input path="processOneDTO.caseFileNo" class="form-control" maxlength="40" disabled="${viewMode eq 'Y' ? true : false }"/>
		</div>
	</div>
	<div class="clear"></div>
	<div class="form-group">
		<label for="" class="col-xs-2 control-label">IOD/IOA No.<span class="mand">*</span></label>
		<div class="col-xs-2">
			<form:input path="processOneDTO.iodNo" class="form-control" maxlength="60" disabled="${viewMode eq 'Y' ? true : false }" />
		</div>
		<div class="col-xs-2">
			<p class="margin-top-5">
				<span class="pull-left padding-right-30"> <span class="pull-left">Yes</span> <form:radiobutton class="pull-left margin-top-3 margin-left-5 " path="processOneDTO.iodFlag" value="Y"
						disabled="${viewMode eq 'Y' ? true : false }" />
				</span> <span class="pull-left"> <span class="pull-left">N/A</span> <form:radiobutton class="pull-left margin-top-3 margin-left-5" path="processOneDTO.iodFlag" value="N"
						disabled="${viewMode eq 'Y' ? true : false }" />
				</span>
			</p>

			<%-- 
						<p class="margin-top-5">Yes<form:radiobutton path="processOneDTO.iodFlag"  class="margin-top-0"   value="Y" />
						N/A<form:radiobutton class="margin-top-0"  path="processOneDTO.iodFlag" value="N"/></p>  --%>
		</div>
		<label for="" class="col-xs-2 control-label">IOD/IOA Date<span class="mand">*</span>
		</label>
		<div class="col-xs-4">
			<div class="input-group">
				<form:input path="processOneDTO.iodDate" class="form-control datepicker dateClass" id="" disabled="${viewMode eq 'Y' ? true : false }" />
				<label class="input-group-addon" for="trasaction-date-icon30"><i class="fa fa-calendar"></i> </label>
			</div>
		</div>
	</div>



	<div class="form-group">
		<label for="" class="col-xs-2 control-label">Commencement Certificate<span class="mand">*</span>
		</label>

		<%-- 	<c:set var="baseLookupCode" value="CCT" />
										<apptags:lookupField
											items="${command.getLevelData(baseLookupCode)}"
											path="processOneDTO.ccType" cssClass="form-control changeParameterClass"
											hasChildLookup="false" hasId="true" showAll="false"
											selectOptionLabelCode="select" isMandatory="true" changeHandler="showInspectDAteDiv();"/>
					 --%>
		<div class="col-xs-4">
			<c:set var="baseLookupCode" value="CCT" />
			<form:select path="processOneDTO.ccType" class="form-control" id="ccType" onchange="showInspectDAteDiv();" disabled="${viewMode eq 'Y' ? true : false }">
				<form:option value="0">
					<spring:message code="" text="select" />
				</form:option>
				<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
					<form:option value="${lookUp.lookUpCode}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
				</c:forEach>
			</form:select>
		</div>

		<%-- 
					<div class="col-xs-4">
						<form:select  class="form-control" path="processOneDTO.ccType" id="select-1491809599184">
							<form:option value="option-1" >Full</form:option>
							<form:option value="option-2">option 2</form:option>
						</form:select>
					</div> --%>

		<c:if test="${command.applicationType ne 'C'}">
			<label for="" class="col-xs-2 control-label ccDAte">C.C. Date<span class="mand">*</span>
			</label>
			<div class="col-xs-4 ccDAte">
				<div class="input-group ">
					<form:input class="form-control datepicker dateClass" path="processOneDTO.ccDate" disabled="${viewMode eq 'Y' ? true : false }" />
					<label class="input-group-addon" for="trasaction-date-icon30"><i class="fa fa-calendar"></i> </label>
				</div>
			</div>
		</c:if>
	</div>
	<c:if test="${command.applicationType ne 'C'}">
	<div class="form-group">
	<label for="" class="col-xs-2 control-label">C.C. No.<span class="mand">*</span> 
					</label>
					<div class="col-xs-4">
						<form:input class="form-control padding-left-10" path="processOneDTO.ccNo" disabled="${viewMode eq 'Y' ? true : false }"></form:input>
					</div>
	</div>
	</c:if>

	<div class="form-group" id="inspectdate">
		<label for="" class="col-xs-2 control-label">Inspection Date<span class="mand">*</span>
		</label>
		<div class="col-xs-4">
			<div class="input-group">
				<form:input class="form-control datepickerInsp dateClass" path="processOneDTO.inspectionDate" disabled="${viewMode eq 'Y' ? true : false }" onfocus="setInspectionDate();" id="inspectionDate"/>
				<label class="input-group-addon" for="trasaction-date-icon30"><i class="fa fa-calendar"></i> </label>
			</div>
		</div>
	</div>


	<c:if test="${command.applicationType eq 'P'}">
		<div class="form-group">
			<label for="" class="col-xs-2 control-label">Occupation Certificate<span class="mand">*</span>
			</label>
			<%-- <c:set var="baseLookupCode" value="OCT" />
										<apptags:lookupField
											items="${command.getLevelData(baseLookupCode)}"
											path="processOneDTO.ocType" cssClass="form-control changeParameterClass"
											hasChildLookup="false" hasId="true" showAll="false"
											selectOptionLabelCode="select" isMandatory="true" changeHandler="ocDateDiv();"/>
											 --%>
			<div class="col-xs-4">
				<c:set var="baseLookupCode" value="OCT" />
				<form:select path="processOneDTO.ocType" class="form-control" id="ocType" onchange="ocDateDiv();" disabled="${viewMode eq 'Y' ? true : false }">
					<form:option value="0">
						<spring:message code="" text="select" />
					</form:option>
					<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
						<form:option value="${lookUp.lookUpCode}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
					</c:forEach>
				</form:select>
			</div>


			<%-- 	
					<div class="col-xs-4">
						<form:select  class="form-control" path="processOneDTO.ocType" id="select-1491809599184">
							<form:option value="option-1" >Select Type</form:option>
							<form:option value="option-2">option 2</form:option>
						</form:select>
					</div> --%>
			<label for="" class="col-xs-2 control-label ocdatelass">O.C. Date<span class="mand">*</span>
			</label>
			<div class="col-xs-4 ocdatelass">
				<div class="input-group">
					<form:input class="form-control datepicker dateClass" id="" path="processOneDTO.ocDate" disabled="${viewMode eq 'Y' ? true : false }"></form:input>
					<label class="input-group-addon" for="trasaction-date-icon30"><i class="fa fa-calendar"></i> </label>
				</div>
			</div>
		</div>
			 <div class="form-group ocAwaitedClass">
				<label for="" class="col-xs-2 control-label">O.C. No.<span class="mand">*</span> 
					</label>
					<div class="col-xs-4">
						<form:input class="form-control padding-left-10" path="processOneDTO.ocNo" disabled="${viewMode eq 'Y' ? true : false }"></form:input>
					</div>
					
				</div> 
		
		<%-- <div class="form-group">
				<label for="" class="col-xs-2 control-label">O.C. No.<span class="mand">*</span> 
					</label>
					<div class="col-xs-4">
						<form:input class="form-control padding-left-10" path="processOneDTO.ocNo"></form:input>
					</div>
					<label for="" class="col-xs-2 control-label">C.C. No.<span class="mand">*</span> 
					</label>
					<div class="col-xs-4">
						<form:input class="form-control padding-left-10" path="processOneDTO.ccNo"></form:input>
					</div>
					
				</div> --%>
		<div class="form-group">
			<label for="" class="col-xs-2 control-label ocportion">O.C. Portion<span class="mand">*</span>
			</label>
			<div class="col-xs-4 ocportion">
				<form:textarea class="form-control padding-left-10" path="processOneDTO.ocPortion" maxlength="250" disabled="${viewMode eq 'Y' ? true : false }"></form:textarea>
			</div>
			<label for="" class="col-xs-2 control-label ccporyion">C.C. Portion<span class="mand">*</span>
			</label>
			<div class="col-xs-4 ccporyion">
				<form:textarea class="form-control padding-left-10" path="processOneDTO.ccPortion" maxlength="250" disabled="${viewMode eq 'Y' ? true : false }"></form:textarea>
			</div>

		</div>
	</c:if>
	<div class="form-group">
		<label for="" class="col-xs-2 control-label">Description of Proposed Building & Status on Site<span class="mand">*</span>
		</label>
		<div class="col-xs-4">
			<form:textarea class="form-control padding-left-10" path="processOneDTO.descBuilding" maxlength="250" disabled="${viewMode eq 'Y' ? true : false }"></form:textarea>
		</div>
	</div>
<div class="clear"></div>
	<h4 class="panel-title" align="left" >Compliance of HE NOC</h4>
	<div class="form-group padding-top-20">
		<label for="" class="col-xs-2 control-label">HE (NOC) No.</label>
		<div class="col-xs-4">
			<form:input path="processTwoMasDTO.heNocNo" class="form-control" type="text" maxlength="50" disabled="${viewMode eq 'Y' ? true : false }" />
		</div>
		<label for="" class="col-xs-2 control-label">Date</label>
		<div class="col-xs-4">
			<div class="input-group">
				<form:input class="form-control datepicker dateClass" id="" path="processTwoMasDTO.tempheDate" disabled="${viewMode eq 'Y' ? true : false }" />
				<label class="input-group-addon" for="trasaction-date-icon30"><i class="fa fa-calendar"></i> </label>
			</div>
		</div>
	</div>
	<div class="form-group">
		<label for="" class="col-xs-2 control-label">Water Supply Zone<span class="mand">*</span></label>
		<div class="col-xs-4">
			<form:select class="form-control" path="processTwoMasDTO.supZone" id="zone" disabled="${viewMode eq 'Y' ? true : false }">
				<form:option value="">--- Select Zone ---</form:option>
				<c:forEach items="${command.supplyZoneList}" var="wzone">
					<form:option value="${wzone.lookUpCode}">${wzone.lookUpCode}</form:option>
				</c:forEach>
			</form:select>
		</div>
	</div>
	<div class="clear"></div>
	<h4 class="panel-title" align="left" >Special Conditions Prescribed in HE(NOC)</h4>
	<table id="process2Table" class="table table-bordered padding-top-20">
		<tr>
			<th>Condition No.</th>
			<th>Condition In Brief</th>
			<th>Remarks About Compliance</th>
			<th><a data-toggle="tooltip" data-placement="top" title="" class="btn btn-blue-2 btn-sm" data-original-title="<spring:message code="water.add"/>" id="addConnection" ><i class="fa fa-plus"></i></a></th>
		</tr>

		<c:choose>
			<c:when test="${command.processTwoDetDTO eq null || empty command.processTwoDetDTO}">

				<tr id="row0" class="appendableClass">
					<td><form:input path="" class="form-control" type="text" value="1" readonly="true" /></td>
					<td><form:textarea class="form-control padding-left-10" style="height:32px;" path="processTwoDetDTO[0].conditionBrief" maxlength="300" disabled="${viewMode eq 'Y' ? true : false }"></form:textarea></td>
					<td><form:textarea rows="1" cols="50" class="form-control padding-left-10" style="height:32px;" path="processTwoDetDTO[0].remarks" maxlength="300" disabled="${viewMode eq 'Y' ? true : false }"></form:textarea></td>
					<td><a data-toggle="tooltip" data-placement="top" title="" class="btn btn-danger btn-sm" data-original-title="<spring:message code="water.delete"/>" id=deleteConnection
						onclick="removeConnection(0)" ><i class="fa fa-trash"></i></a></td>
				</tr>
			</c:when>
			<c:otherwise>
				<c:forEach var="link" varStatus="status" items="${command.processTwoDetDTO}">
					<tr id="row${status.count-1}" class="appendableClass">
						<td><form:input path="" class="form-control" type="text" value="${status.count}" readonly="true" disabled="${viewMode eq 'Y' ? true : false }"/></td>
						<td><form:textarea class="form-control padding-left-10" style="height:32px;" path="processTwoDetDTO[${status.count-1}].conditionBrief" maxlength="300" disabled="${viewMode eq 'Y' ? true : false }"></form:textarea></td>
						<td><form:textarea rows="1" cols="50" class="form-control padding-left-10" style="height:32px;" path="processTwoDetDTO[${status.count-1}].remarks" maxlength="300" disabled="${viewMode eq 'Y' ? true : false }"></form:textarea></td>
						<td><a data-toggle="tooltip" data-placement="top" title="" class="btn btn-danger btn-sm" data-original-title="<spring:message code="water.delete"/>" id=deleteConnection
							onclick="removeConnection(${status.count-1})" ><i class="fa fa-trash"></i></a></td>
					</tr>
				</c:forEach>
			</c:otherwise>
		</c:choose>

	</table>
	<div class="form-group padding-top-10">
		<label for="" class="col-xs-2 control-label">Remarks</label>
		<div class="col-xs-4">
			<form:textarea path="processTwoMasDTO.extraDetails" class="form-control padding-left-10" maxlength="300" disabled="${viewMode eq 'Y' ? true : false }"></form:textarea>
		</div>
	</div>
	<div class="clear"></div>


	<h4 class="panel-title" align="left" >Inspection Report</h4>
	<table class="table table-bordered">
		<thead>
			<tr>
				<th>Inspected By Name</th>
				<th>Designation</th>
				<th>Date Of Inspection</th>
			</tr>
		</thead>
		<tbody>
			<tr>
				<td><input name="" class="form-control" type="text" value="${command.inspectby}" readonly="readonly"></td>
				<td><input name="" class="form-control" type="text" readonly="readonly" value="${command.inspectDesg}"></td>
				<td><input name="" class="form-control" type="text" value="${command.inspectDate}"  id="insDate" readonly="readonly"></td>
			</tr>
		</tbody>
	</table>
	<h4 class="panel-title" align="left" >Existing Connection</h4>
	<table id="myTable" class="table table-bordered">
		<tr>
			<th class="text-center">Sr. No.</th>
			<th class="text-center">Connection Code (CCN)</th>
			<th class="text-center">Secretory Name</th>
			<th class="text-center">Case No.</th>
			<th class="text-center">MRB No. / Folio No.</th>
			<th class="text-center">CCN Status</th>
			<th class="text-center">Under Section Of MMC Act</th>
			<th class="text-center">WC Rate</th>
			<th class="text-center">OS Bill Amount AS On Date</th>
			<th class="text-center">Meter Size</th>
			<th class="text-center">Connection Size</th>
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
	<%-- 		<div class="form-group">
					<label for="" class="col-xs-2 control-label">Remarks</label>
					<div class="col-xs-4">
					
					<input  class="form-control" type="text" value="${command.remark}" readonly="readonly">
					</div>
				</div> --%>
<c:if test="${!command.processPrint }">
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
				</c:if>

	<c:if test="${viewMode ne 'Y'}">
		<div id="buttDiv">
		<apptags:CheckerActionForNewWater hideForward="true" hideSendback="true" hideRejection="true"></apptags:CheckerActionForNewWater>

		<div class="text-center">
			<button type="button" class="btn btn-blue-2" onclick="proceed(this)" id="submitdiv">
				<spring:message code="water.btn.submit" />
			</button>
			<input type="button" class="btn btn-danger" onclick="window.location.href='AdminHome.html'" value="<spring:message code="water.btn.cancel"/>" />
			<button type="button" class="btn btn-blue-2" onclick="generateFpLetter(this)" id="fpLetterId">
				<spring:message code="" text="Generate FP-Letter" />
			</button>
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
						<button onclick="printDiv('ProcessOneDiv');" class="btn btn-primary hidden-print">
							<i class="fa fa-print"></i>
							<spring:message code="" text="Print" />
						</button>
					</div>
				</c:if>
</form:form>