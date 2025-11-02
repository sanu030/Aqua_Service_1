
<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>


<c:set var="statStorage" value="0"></c:set>
<table class="table table-bordered" id="residentialCalStorage${statStorage}">
	<tr>
		<th width="7%" class="text-center">Floors</th>
		<%-- <apptags:lookupFieldSet baseLookupCode="RUT" hasId="true" pathPrefix="processFourDTO.requirementCalResStorage[${statStorage}].floor[0].usage" isMandatory="true" hasLookupAlphaNumericSort="true"
			hasSubLookupAlphaNumericSort="true" cssClass="form-control required-control" showAll="false" hasTableForm="true" showData="false" columnWidth="12%"
			disabled="${command.viewMode eq 'Y' ? true : false }"
		/> --%>
		<th width="9%" class="text-center">UsageType</th>
		<th width="9%" class="text-center">Usage Sub Type</th>
		<th width="9%" class="text-center">Input Types</th>
		<th width="9%" class="text-center">Floor</th>
		<th width="9%" class="text-center">Units</th>
		<th width="9%" class="text-center">Input Fields</th>
		<th width="9%" class="text-center">Consumption per LPCD (C)</th>
		<th width="9%" class="text-center">SubTotal</th>
		<th class="text-center">Total</th>
		<th class="text-center"><a data-toggle="tooltip" data-placement="top" title="" class="btn btn-blue-2 btn-sm" data-original-title="<spring:message code="water.add"/>" id="addResidentialStorage${statStorage}" onclick="addResidentialStorage(${statStorage})"><i class="fa fa-plus"></i></a></th>

	</tr>
	<c:choose>
		<c:when test="${command.processFourDTO.requirementCalResStorage eq null || empty command.processFourDTO.requirementCalResStorage}">
			<tr class="residentialReqStorage${statStorage}">
				<td><form:input path="processFourDTO.requirementCalResStorage[${statStorage}].floor[0].floor" class="form-control removeSpecialCharacter" id="resfloorStorage${statStorage}0" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>

				<td align="center"><form:select path="processFourDTO.requirementCalResStorage[${statStorage}].floor[0].usage1" cssClass="form-control mandColorClass" id="resUsageStorage${statStorage+1}" onchange="showSubCategoryList(${statStorage})" disabled="${command.viewMode eq 'Y' ? true : false }" data-rule-required="true">
						<form:option value="">
							<spring:message code="solid.waste.select" text="select" />
						</form:option>
						<c:forEach items="${command.getSecondLevelData('RUT',1)}" var="lookup">
							<form:option value="${lookup.lookUpId}" code="${lookup.lookUpCode}">${lookup.descLangFirst}</form:option>
						</c:forEach>
					</form:select></td>

				<td align="center"><form:select path="processFourDTO.requirementCalResStorage[${statStorage}].floor[0].usage2" cssClass="form-control mandColorClass" id="resUsageStorage${statStorage+2}" disabled="${command.viewMode eq 'Y' ? true : false }" data-rule-required="true">
						<form:option value="">
							<spring:message code="solid.waste.select" text="select" />
						</form:option>
					</form:select></td>

				<%-- <apptags:lookupFieldSet baseLookupCode="RUT" pathPrefix="processFourDTO.requirementCalResStorage[${statStorage}].floor[0].usage" isMandatory="true" hasLookupAlphaNumericSort="true"
					hasSubLookupAlphaNumericSort="true" cssClass="form-control required-control " showAll="false" hasTableForm="true" showData="true" columnWidth="10%" 
					disabled="${command.viewMode eq 'Y' ? true : false }"/> --%>

				<td id="inputStorageWR${statStorage}"><c:set var="baseLookupCode" value="WNI" /> <form:select path="processFourDTO.requirementCalResStorage[${statStorage}].floor[0].noOfInput" class="form-control" id="resnoOfInputStorage${statStorage}0" multiple="multiple" onchange="getInputFieldsStorage(${statStorage},0)" disabled="${command.viewMode eq 'Y' ? true : false }">
						<form:option value="0">
							<spring:message code="" text="select" />
						</form:option>
						<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
							<form:option value="${lookUp.lookUpCode}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
						</c:forEach>
					</form:select></td>

				<td id="resnoOfFloorStorageWR${statStorage}0"></td>
				<td id="resnoOfFlatsStorageWR${statStorage}0"></td>
				<td id="inputStorageWR${statStorage}0"></td>
				<td id="inputLPCDStorageWR${statStorage}0"></td>
				<td id="inputSubTotalStorageWR${statStorage}0"></td>
				<td><form:input path="processFourDTO.requirementCalResStorage[${statStorage}].floor[0].total" class="form-control text-center totalResidentialStorage" id="restotalStorage${statStorage}0" readonly="true" /> 
				<%-- 	<form:hidden path="processFourDTO.requirementCalResStorage[${statStorage}].floor[0].totalPersons" class="form-control text-center totalPersonResidentialStorage" id="restotalPersonStorage${statStorage}0" /> 
		<form:hidden path="processFourDTO.requirementCalResStorage[${statStorage}].floor[0].domesticOHWT" class="form-control text-center resdomesticOHWTStorage" id="resdomesticOHWTStorage${statStorage}0" /> 
				<form:hidden path="processFourDTO.requirementCalResStorage[${statStorage}].floor[0].flushingOHWT" class="form-control text-center resflushingOHWTStorage" id="resflushingOHWTStorage${statStorage}0"/> 
				<form:hidden path="processFourDTO.requirementCalResStorage[${statStorage}].floor[0].domesticUGST" class="form-control text-center resdomesticUGSTStorage" id="resdomesticUGSTStorage${statStorage}0" /> 
					<form:hidden path="processFourDTO.requirementCalResStorage[${statStorage}].floor[0].flushingUGST" class="form-control text-center resflushingUGSTStorage" id="resflushingUGSTStorage${statStorage}0" /> --%>
					</td>


				<td><a data-toggle="tooltip" data-placement="top" title="" class="btn btn-danger btn-sm" data-original-title="<spring:message code="water.delete"/>" id="deleteResidentialStorage${statStorage}0" onclick="removeResidentialStorage(${statStorage},0)"><i class="fa fa-trash"></i></a></td>
			</tr>
		</c:when>
		<c:otherwise>
			<c:forEach var="link" varStatus="status" items="${command.processFourDTO.requirementCalResStorage[0].floor}">
							
				<tr class="residentialReqStorage0">
					<td><form:input path="processFourDTO.requirementCalResStorage[0].floor[${status.count-1}].floor" class="form-control removeSpecialCharacter" id="resfloorStorage${status.count-1}${status.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>

					<c:choose>
						<c:when test="${status.count-1 eq 0}">
							<td align="center"><form:select path="processFourDTO.requirementCalResStorage[0].floor[${status.count-1}].usage1" cssClass="form-control mandColorClass" id="resUsageStorage${(status.count-1)*6+1}" onchange="showSubCategoryList(${status.count-1})" disabled="${command.viewMode eq 'Y' ? true : false }" data-rule-required="true">
									<c:forEach items="${command.getSecondLevelData('RUT',1)}" var="lookup">
										<form:option value="${lookup.lookUpId}" code="${lookup.lookUpCode}">${lookup.descLangFirst}</form:option>
									</c:forEach>
								</form:select></td>

							<td align="center"><form:select path="processFourDTO.requirementCalResStorage[0].floor[${status.count-1}].usage2" cssClass="form-control mandColorClass" id="resUsageStorage${(status.count-1)*6+2}" disabled="${command.viewMode eq 'Y' ? true : false }" data-rule-required="true">
									<c:forEach items="${command.getSecondLevelData('RUT',2)}" var="lookup">
										<form:option value="${lookup.lookUpId}" code="${lookup.lookUpCode}">${lookup.descLangFirst}</form:option>
									</c:forEach>
								</form:select></td>
							<input type="hidden" id="resStorageType${(status.count-1)*6+1}" value="${command.processFourDTO.requirementCalResStorage[0].floor[status.count-1].usage1}">
							<input type="hidden" id="resStorageType${(status.count-1)*6+2}" value="${command.processFourDTO.requirementCalResStorage[0].floor[status.count-1].usage2}">	
						</c:when>
						<c:otherwise>
							<td align="center"><form:select path="processFourDTO.requirementCalResStorage[0].floor[${status.count-1}].usage1" cssClass="form-control mandColorClass" id="resUsageStorage${(status.count-1)*6+2}" onchange="showSubCategoryList(${status.count-1})" disabled="${command.viewMode eq 'Y' ? true : false }" data-rule-required="true">
									<c:forEach items="${command.getSecondLevelData('RUT',1)}" var="lookup">
										<form:option value="${lookup.lookUpId}" code="${lookup.lookUpCode}">${lookup.descLangFirst}</form:option>
									</c:forEach>
								</form:select></td>

							<td align="center"><form:select path="processFourDTO.requirementCalResStorage[0].floor[${status.count-1}].usage2" cssClass="form-control mandColorClass" id="resUsageStorage${(status.count-1)*6+3}" disabled="${command.viewMode eq 'Y' ? true : false }" data-rule-required="true">
									<c:forEach items="${command.getSecondLevelData('RUT',2)}" var="lookup">
										<form:option value="${lookup.lookUpId}" code="${lookup.lookUpCode}">${lookup.descLangFirst}</form:option>
									</c:forEach>
								</form:select></td>
							<input type="hidden" id="resStorageType${(status.count-1)*6+2}" value="${command.processFourDTO.requirementCalResStorage[0].floor[status.count-1].usage1}">
							<input type="hidden" id="resStorageType${(status.count-1)*6+3}" value="${command.processFourDTO.requirementCalResStorage[0].floor[status.count-1].usage2}">	
						</c:otherwise>
					</c:choose>



					<%-- 			<apptags:lookupFieldSet baseLookupCode="RUT" hasId="true" pathPrefix="processFourDTO.requirementCalResStorage[0].floor[${status.count-1}].usage" isMandatory="true"
						hasLookupAlphaNumericSort="true" hasSubLookupAlphaNumericSort="true" cssClass="form-control required-control " showAll="false" hasTableForm="true" showData="true" columnWidth="10%"
						disabled="${command.viewMode eq 'Y' ? true : false }"
					/> --%>

					<td id="inputStorageWR${status.count-1}"><c:set var="baseLookupCode" value="WNI" /> <form:select path="processFourDTO.requirementCalResStorage[0].floor[${status.count-1}].noOfInput" class="form-control" id="resnoOfInput${status.count-1}${status.count-1}" multiple="multiple" onchange="getInputFieldsStorage(${status.count-1},${status.count-1})" disabled="${command.viewMode eq 'Y' ? true : false }">
							<form:option value="0">
								<spring:message code="" text="select" />
							</form:option>
							<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
								<form:option value="${lookUp.lookUpCode}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
							</c:forEach>
						</form:select> <script>
											  $(document).ready(function(){
												   var values='${command.processFourDTO.requirementCalResStorage[0].floor[status.count-1].noOfInput}';
												   if(values!='' && values!='undefined' &&  values!=null){
													   var array = values.split(',');
												   $('#resnoOfInputStorage'+'${status.count-1}${status.count-1}').val(array);
												   }
											   });
								 </script></td>



					<td id="resnoOfFloorStorageWR${status.count-1}${status.count-1}"><c:forEach var="inputDetStorage" items="${command.processFourDTO.requirementCalResStorage[0].floor[status.count-1].inputNo}" varStatus="inpStatus">
							<form:input path="processFourDTO.requirementCalResStorage[0].floor[${status.count-1}].inputNo[${inpStatus.count-1}].noOfFloor" class="form-control hasNumber" onblur="fetchWaterRequirementStorage(${status.count-1},${status.count-1});" id="resnoOfFloorStorage${status.count-1}${status.count-1}${inpStatus.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }" />

						</c:forEach></td>

					<td id="resnoOfFlatsStorageWR${status.count-1}${status.count-1}"><c:forEach var="inputDetStorage" items="${command.processFourDTO.requirementCalResStorage[0].floor[status.count-1].inputNo}" varStatus="inpStatus">
							<form:input path="processFourDTO.requirementCalResStorage[0].floor[${status.count-1}].inputNo[${inpStatus.count-1}].noOfFlats" class="form-control hasNumber" onblur="fetchWaterRequirementStorage(${status.count-1},${status.count-1});" id="resnoOfFlatsStorage${status.count-1}${status.count-1}${inpStatus.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }" />

						</c:forEach></td>
					<td id="inputStorageWR${status.count-1}${status.count-1}"><c:forEach var="inputDetStorage" items="${command.processFourDTO.requirementCalResStorage[0].floor[status.count-1].inputNo}" varStatus="inpStatus">
							<form:input path="processFourDTO.requirementCalResStorage[0].floor[${status.count-1}].inputNo[${inpStatus.count-1}].input" class="form-control hasNumber" onblur="fetchWaterRequirementStorage(${status.count-1},${status.count-1});" id="inputStorage${status.count-1}${status.count-1}${inpStatus.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }" />

						</c:forEach></td>
					<td id="inputLPCDStorageWR${status.count-1}${status.count-1}"><c:forEach var="inputDetStorage" items="${command.processFourDTO.requirementCalResStorage[0].floor[status.count-1].inputNo}" varStatus="inpStatus">
							<form:select path="processFourDTO.requirementCalResStorage[0].floor[${status.count-1}].inputNo[${inpStatus.count-1}].inputLPCD" class="form-control hasNumber" onblur="fetchWaterRequirementStorage(${status.count-1},${status.count-1});" id="inputLPCDStorage${status.count-1}${status.count-1}${inpStatus.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }">
								<form:option value="${command.processFourDTO.requirementCalResStorage[0].floor[status.count-1].inputNo[inpStatus.count-1].inputLPCD}"></form:option>
							</form:select>
						</c:forEach></td>

					<td id="inputSubTotalStorageWR${status.count-1}${status.count-1}"><c:forEach var="inputDetStorage" items="${command.processFourDTO.requirementCalRes[0].floor[status.count-1].inputNo}" varStatus="inpStatus">
							<form:input path="processFourDTO.requirementCalResStorage[0].floor[${status.count-1}].inputNo[${inpStatus.count-1}].subTotal" class="form-control hasNumber" onblur="fetchWaterRequirementStorage(${status.count-1},${status.count-1});" id="inputSubTotalStorage${status.count-1}${status.count-1}${inpStatus.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }" />

						</c:forEach></td>

					<td>
					<form:input path="processFourDTO.requirementCalResStorage[0].floor[${status.count-1}].total" class="form-control text-center totalResidentialStorage" id="restotalStorage${status.count-1}${status.count-1}" readonly="true" disabled="${command.viewMode eq 'Y' ? true : false }" /> 
<%-- 						<form:hidden path="processFourDTO.requirementCalResStorage[0].floor[${status.count-1}].totalPersons" class="form-control text-center totalPersonResidentialStorage" id="restotalPersonStorage${status.count-1}${status.count-1}" /> 
				<form:hidden path="processFourDTO.requirementCalResStorage[0].floor[${status.count-1}].domesticOHWT" class="form-control text-center resdomesticOHWTStorage" id="resdomesticOHWTStorage${status.count-1}${status.count-1}" /> 
					<form:hidden path="processFourDTO.requirementCalResStorage[0].floor[${status.count-1}].flushingOHWT" class="form-control text-center resflushingOHWTStorage" id="resflushingOHWTStorage${status.count-1}${status.count-1}"/> 
					<form:hidden path="processFourDTO.requirementCalResStorage[0].floor[${status.count-1}].domesticUGST" class="form-control text-center resdomesticUGSTStorage" id="resdomesticUGSTStorage${status.count-1}${status.count-1}" /> 
					<form:hidden path="processFourDTO.requirementCalResStorage[0].floor[${status.count-1}].flushingUGST" class="form-control text-center resflushingUGSTStorage" id="resflushingUGSTStorage${status.count-1}${status.count-1}" /> --%>
					</td>


					<td><a data-toggle="tooltip" data-placement="top" title="" class="btn btn-danger btn-sm" data-original-title="<spring:message code="water.delete"/>" id="deleteResidentialStorage${status.count-1}${status.count-1}" onclick="removeResidentialStorage(0,${status.count-1})"><i class="fa fa-trash"></i></a></td>
				</tr>
			</c:forEach>
		</c:otherwise>
	</c:choose>



</table>
<%-- 	</c:forEach>
							</c:if> --%>
