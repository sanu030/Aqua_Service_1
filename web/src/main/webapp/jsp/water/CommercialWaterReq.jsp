<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>

<c:set var="comId" value="0"></c:set>

<table class="table table-bordered" id="commercialCal${comId}">
	<tr>
		<th width="7%" class="text-center">Floors</th>
		<apptags:lookupFieldSet baseLookupCode="CUT" hasId="true" pathPrefix="processFourDTO.requirementCalCom[${comId}].floor[0].usage" isMandatory="true" hasLookupAlphaNumericSort="true"
			hasSubLookupAlphaNumericSort="true" cssClass="form-control required-control" showAll="false" hasTableForm="true" showData="false" columnWidth="12%" disabled="${command.viewMode eq 'Y' ? true : false }"/>
		<th width="9%" class="text-center">Input Types</th>
		<th width="7%" class="text-center">Floor</th>
		<th width="7%" class="text-center">Units</th>
		<th width="9%" class="text-center">Input Fields</th>
		<th width="9%" class="text-center">Requirement in LPCD (C)</th>
		<th width="9%" class="text-center">SubTotal</th>
		<th class="text-center">Total</th>
		<th class="text-center"><a data-toggle="tooltip" data-placement="top" title="" class="btn btn-blue-2 btn-sm" data-original-title="<spring:message code="water.add"/>" id="addCommertial${comId}"
			onclick="addCommerial(${comId})"><i class="fa fa-plus"></i></a></th>
	</tr>

	<c:choose>
		<c:when test="${command.processFourDTO.requirementCalCom eq null || empty command.processFourDTO.requirementCalCom}">
			<tr class="commercialReq${comId}">
				
				<td><form:input path="processFourDTO.requirementCalCom[${comId}].floor[0].floor" class="form-control removeSpecialCharacter" id="comfloor${comId}0" disabled="${command.viewMode eq 'Y' ? true : false }"/></td>				
				
				<apptags:lookupFieldSet baseLookupCode="CUT" hasId="true" pathPrefix="processFourDTO.requirementCalCom[${comId}].floor[0].usage" isMandatory="true" hasLookupAlphaNumericSort="true"
					hasSubLookupAlphaNumericSort="true" cssClass="form-control required-control " showAll="false" hasTableForm="true" showData="true" columnWidth="10%" disabled="${command.viewMode eq 'Y' ? true : false }" />
				
				<td><c:set var="baseLookupCode" value="WNI" /> <form:select path="processFourDTO.requirementCalCom[${comId}].floor[0].noOfInput" class="form-control" id="comnoOfInput${comId}0"
						multiple="multiple" onchange="getInputFieldsCom(${comId},0)" disabled="${command.viewMode eq 'Y' ? true : false }">
						<form:option value="0">
							<spring:message code="" text="select" />
						</form:option>
						<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
							<form:option value="${lookUp.lookUpCode}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
						</c:forEach>
					</form:select></td>
				<td id="comnoOfFloorWR${stat}0"></td>
				<td id="comnoOfFlatsWR${stat}0"></td>
				<td id="comInputWR${comId}0"></td>
				<td id="comInputLPCDWR${comId}0"></td>
				<td id="comInputSubTotalWR${comId}0"></td>

				<td><form:input path="processFourDTO.requirementCalCom[${comId}].floor[0].total" class="form-control text-center totalCommercial" readonly="true" id="comtotal${comId}0" />
				 <form:hidden path="processFourDTO.requirementCalCom[${comId}].floor[0].totalPersons" class="form-control text-center totalPersonCommercial" id="comtotalPerson${comId}0" />
				<form:hidden path="processFourDTO.requirementCalCom[${comId}].floor[0].domesticOHWT" class="form-control text-center comdomesticOHWT" id="comdomesticOHWT${comId}0" />
				<form:hidden path="processFourDTO.requirementCalCom[${comId}].floor[0].flushingOHWT" class="form-control text-center comflushingOHWT" id="comflushingOHWT${comId}0" />
				<form:hidden path="processFourDTO.requirementCalCom[${comId}].floor[0].domesticUGST" class="form-control text-center comdomesticUGST" id="comdomesticUGST${comId}0" />
				<form:hidden path="processFourDTO.requirementCalCom[${comId}].floor[0].flushingUGST" class="form-control text-center comflushingUGST" id="comflushingUGST${comId}0" />
						</td>


				<td><a data-toggle="tooltip" data-placement="top" title="" class="btn btn-danger btn-sm" data-original-title="<spring:message code="water.delete"/>" id="deleteCommercial${comId}0"
					onclick="removeCommerial(${comId},0)" ><i class="fa fa-trash"></i></a></td>
			</tr>
		</c:when>
		<c:otherwise>
			<c:forEach var="link" varStatus="status" items="${command.processFourDTO.requirementCalCom[0].floor}">
			
				<tr class="commercialReq0">
					
					<td><form:input path="processFourDTO.requirementCalCom[0].floor[${status.count-1}].floor" class="form-control removeSpecialCharacter"
							id="comfloor${status.count-1}${status.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }"/></td>				
					<apptags:lookupFieldSet baseLookupCode="CUT" hasId="true" pathPrefix="processFourDTO.requirementCalCom[0].floor[${status.count-1}].usage" isMandatory="true"
						hasLookupAlphaNumericSort="true" hasSubLookupAlphaNumericSort="true" cssClass="form-control required-control " showAll="false" hasTableForm="true" showData="true" columnWidth="10%" disabled="${command.viewMode eq 'Y' ? true : false }"/>
					
					<td><c:set var="baseLookupCode" value="WNI" /> <form:select path="processFourDTO.requirementCalCom[0].floor[${status.count-1}].noOfInput" class="form-control"
							id="comnoOfInput${status.count-1}${status.count-1}" multiple="multiple" onchange="getInputFieldsCom(${status.count-1},${status.count-1})" disabled="${command.viewMode eq 'Y' ? true : false }">
							<form:option value="0">
								<spring:message code="" text="select" />
							</form:option>
							<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
								<form:option value="${lookUp.lookUpCode}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
							</c:forEach>
						</form:select> <script>
											  $(document).ready(function(){
												   var values='${command.processFourDTO.requirementCalCom[0].floor[status.count-1].noOfInput}';
												   if(values!='' && values!='undefined' &&  values!=null){
													   var array = values.split(',');
												   $('#comnoOfInput'+'${status.count-1}${status.count-1}').val(array);
												   }
											   });
										 </script></td>
					<td id="comnoOfFloorWR${status.count-1}${status.count-1}"><c:forEach var="inputDet" items="${command.processFourDTO.requirementCalCom[0].floor[status.count-1].inputNo}"
							varStatus="inpStatus">
							<form:input path="processFourDTO.requirementCalCom[0].floor[${status.count-1}].inputNo[${inpStatus.count-1}].noOfFloor" class="form-control hasNumber"
								onblur="fetchWaterRequirementCom(${status.count-1},${status.count-1});" id="comnoOfFloor${status.count-1}${status.count-1}${inpStatus.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }" />

						</c:forEach></td>
					<td id="comnoOfFlatsWR${status.count-1}${status.count-1}"><c:forEach var="inputDet" items="${command.processFourDTO.requirementCalCom[0].floor[status.count-1].inputNo}"
							varStatus="inpStatus">
							<form:input path="processFourDTO.requirementCalCom[0].floor[${status.count-1}].inputNo[${inpStatus.count-1}].noOfFlats" class="form-control hasNumber"
								onblur="fetchWaterRequirementCom(${status.count-1},${status.count-1});" id="comnoOfFlats${status.count-1}${status.count-1}${inpStatus.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }" />

						</c:forEach></td>		
					<td id="comInputWR${status.count-1}${status.count-1}"><c:forEach var="inputDet" items="${command.processFourDTO.requirementCalCom[0].floor[status.count-1].inputNo}"
							varStatus="inpStatus">
							<form:input path="processFourDTO.requirementCalCom[0].floor[${status.count-1}].inputNo[${inpStatus.count-1}].input" class="form-control hasNumber"
								onblur="fetchWaterRequirementCom(${status.count-1},${status.count-1});" id="comInput${status.count-1}${status.count-1}${inpStatus.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }" />

						</c:forEach></td>
					
					<td id="comInputLPCDWR${status.count-1}${status.count-1}"><c:forEach var="inputDet" items="${command.processFourDTO.requirementCalCom[0].floor[status.count-1].inputNo}"
							varStatus="inpStatus">
							<form:select path="processFourDTO.requirementCalCom[0].floor[${status.count-1}].inputNo[${inpStatus.count-1}].inputLPCD" class="form-control hasNumber"
								onchange="fetchWaterRequirement(${status.count-1},${status.count-1});" id="comInputLPCD${status.count-1}${status.count-1}${inpStatus.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }">
								<form:option value="${command.processFourDTO.requirementCalCom[0].floor[status.count-1].inputNo[inpStatus.count-1].inputLPCD}"></form:option>
								</form:select>
								
						</c:forEach></td>
					
					<td id="comInputSubTotal${status.count-1}${status.count-1}"><c:forEach var="inputDet" items="${command.processFourDTO.requirementCalCom[0].floor[status.count-1].inputNo}"
							varStatus="inpStatus">
							<form:input path="processFourDTO.requirementCalCom[0].floor[${status.count-1}].inputNo[${inpStatus.count-1}].subTotal" class="form-control hasNumber"
								id="comInputSubTotal${status.count-1}${status.count-1}${inpStatus.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }"/>

						</c:forEach></td>
					<td><form:input path="processFourDTO.requirementCalCom[0].floor[${status.count-1}].total" class="form-control text-center totalCommercial" readonly="true" id="comtotal${status.count-1}${status.count-1}" /> 
					<form:hidden path="processFourDTO.requirementCalCom[0].floor[${status.count-1}].totalPersons" class="form-control text-center totalPersonCommercial" id="comtotalPerson${status.count-1}${status.count-1}" />
					 <form:hidden path="processFourDTO.requirementCalCom[0].floor[${status.count-1}].domesticOHWT" class="form-control text-center comdomesticOHWT" id="comdomesticOHWT${status.count-1}${status.count-1}" /> 
					<form:hidden path="processFourDTO.requirementCalCom[0].floor[${status.count-1}].flushingOHWT" class="form-control text-center comflushingOHWT" id="comflushingOHWT${status.count-1}${status.count-1}" />
					<form:hidden path="processFourDTO.requirementCalCom[0].floor[${status.count-1}].domesticUGST" class="form-control text-center comdomesticUGST" id="comdomesticUGST${status.count-1}${status.count-1}" /> 
					<form:hidden path="processFourDTO.requirementCalCom[0].floor[${status.count-1}].flushingUGST" class="form-control text-center comflushingUGST" id="comflushingUGST${status.count-1}${status.count-1}" />		
							
							</td>

					<td><a data-toggle="tooltip" data-placement="top" title="" class="btn btn-danger btn-sm" data-original-title="<spring:message code="water.delete"/>"
						id="deleteCommercial${status.count-1}${status.count-1}" onclick="removeCommerial(0,${status.count-1})"><i class="fa fa-trash"></i></a></td>
				</tr>
			</c:forEach>
		</c:otherwise>
	</c:choose>

</table>
<%-- </c:forEach>
							</c:if> --%>