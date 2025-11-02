<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>

<c:set var="comStorageId" value="0"></c:set>
<table class="table table-bordered" id="commercialCalStorage${comStorageId}">
	<tr>
		<th width="7%" class="text-center">Floors</th>
		<%-- 	<apptags:lookupFieldSet baseLookupCode="CUT" hasId="true" pathPrefix="processFourDTO.requirementCalComStorage[${comStorageId}].floor[0].usage" isMandatory="true" hasLookupAlphaNumericSort="true"
			hasSubLookupAlphaNumericSort="true" cssClass="form-control required-control" showAll="false" hasTableForm="true" showData="false" columnWidth="12%"
			disabled="${command.viewMode eq 'Y' ? true : false }"
		/> --%>
		<th width="9%" class="text-center">UsageType</th>
		<th width="9%" class="text-center">Usage Sub Type</th>
		<th width="9%" class="text-center">Input Types</th>
		<th width="7%" class="text-center">Floor</th>
		<th width="7%" class="text-center">Units</th>
		<th width="9%" class="text-center">Input Fields</th>
		<th width="9%" class="text-center">Consumption per LPCD (C)</th>
		<th width="9%" class="text-center">SubTotal</th>
		<th class="text-center">Total</th>
		<th class="text-center"><a data-toggle="tooltip" data-placement="top" title="" class="btn btn-blue-2 btn-sm" data-original-title="<spring:message code="water.add"/>" id="addCommertialStorage${comStorageId}" onclick="addCommerialStorage(${comStorageId})"><i class="fa fa-plus"></i></a></th>
	</tr>

	<c:choose>
		<c:when test="${command.processFourDTO.requirementCalComStorage eq null || empty command.processFourDTO.requirementCalComStorage}">
			<tr class="commercialReqStorage${comStorageId}">

				<td><form:input path="processFourDTO.requirementCalComStorage[${comStorageId}].floor[0].floor" class="form-control removeSpecialCharacter" id="comfloorStorage${comStorageId}0" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>

				<td align="center"><form:select path="processFourDTO.requirementCalComStorage[${comStorageId}].floor[0].usage1" cssClass="form-control mandColorClass" id="comUsageStorage${comStorageId+1}" onchange="showSubCategoryListCom(${comStorageId})" disabled="${command.viewMode eq 'Y' ? true : false }" data-rule-required="true">
						<form:option value="">
							<spring:message code="solid.waste.select" text="select" />
						</form:option>
						<c:forEach items="${command.getSecondLevelData('CUT',1)}" var="lookup">

							<form:option value="${lookup.lookUpId}" code="${lookup.lookUpCode}">${lookup.descLangFirst}</form:option>

						</c:forEach>
					</form:select></td>

				<td align="center"><form:select path="processFourDTO.requirementCalComStorage[${comStorageId}].floor[0].usage2" cssClass="form-control mandColorClass" id="comUsageStorage${comStorageId+1}" disabled="${command.viewMode eq 'Y' ? true : false }" data-rule-required="true">
						<form:option value="">
							<spring:message code="solid.waste.select" text="select" />
						</form:option>
					</form:select></td>

				<%-- <apptags:lookupFieldSet baseLookupCode="CUT"  pathPrefix="processFourDTO.requirementCalComStorage[${comStorageId}].floor[0].usage" isMandatory="true" hasLookupAlphaNumericSort="true"
					hasSubLookupAlphaNumericSort="true" cssClass="form-control required-control " showAll="false" hasTableForm="true" showData="true" columnWidth="10%"
					disabled="${command.viewMode eq 'Y' ? true : false }"
				/> --%>

				<td><c:set var="baseLookupCode" value="WNI" /> <form:select path="processFourDTO.requirementCalComStorage[${comStorageId}].floor[0].noOfInput" class="form-control" id="comnoOfInputStorage${comStorageId}0" multiple="multiple" onchange="getInputFieldsComStorage(${comStorageId},0)" disabled="${command.viewMode eq 'Y' ? true : false }">
						<form:option value="0">
							<spring:message code="" text="select" />
						</form:option>
						<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
							<form:option value="${lookUp.lookUpCode}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
						</c:forEach>
					</form:select></td>
				<td id="comnoOfFloorStorageWR${stat}0"></td>
				<td id="comnoOfFlatsStorageWR${stat}0"></td>
				<td id="comInputStorageWR${comStorageId}0"></td>
				<td id="comInputLPCDStorageWR${comStorageId}0"></td>
				<td id="comInputSubTotalStorageWR${comStorageId}0"></td>

				<td><form:input path="processFourDTO.requirementCalComStorage[${comStorageId}].floor[0].total" class="form-control text-center totalCommercialStorage" readonly="true" id="comtotalStorage${comStorageId}0" /> 
				<%-- 	<form:hidden path="processFourDTO.requirementCalComStorage[${comStorageId}].floor[0].totalPersons" class="form-control text-center totalPersonCommercialStorage" id="comtotalPersonStorage${comStorageId}0" />
				<form:hidden path="processFourDTO.requirementCalComStorage[${comStorageId}].floor[0].domesticOHWT" class="form-control text-center comdomesticOHWTStorage" id="comdomesticOHWTStorage${comStorageId}0" />
				<form:hidden path="processFourDTO.requirementCalComStorage[${comStorageId}].floor[0].flushingOHWT" class="form-control text-center comflushingOHWTStorage" id="comflushingOHWTStorage${comStorageId}0" />
				<form:hidden path="processFourDTO.requirementCalComStorage[${comStorageId}].floor[0].domesticUGST" class="form-control text-center comdomesticUGSTStorage" id="comdomesticUGSTStorage${comStorageId}0" />
				<form:hidden path="processFourDTO.requirementCalComStorage[${comStorageId}].floor[0].flushingUGST" class="form-control text-center comflushingUGSTStorage" id="comflushingUGSTStorage${comStorageId}0" /> --%>
				
				</td>


				<td><a data-toggle="tooltip" data-placement="top" title="" class="btn btn-danger btn-sm" data-original-title="<spring:message code="water.delete"/>" id="deleteCommercialStorage${comStorageId}0" onclick="removeCommerialStorage(${comStorageId},0)"><i class="fa fa-trash"></i></a></td>
			</tr>
		</c:when>
		<c:otherwise>
			<c:forEach var="link" varStatus="status" items="${command.processFourDTO.requirementCalComStorage[0].floor}">
			
				<tr class="commercialReqStorage0">

					<td><form:input path="processFourDTO.requirementCalComStorage[0].floor[${status.count-1}].floor" class="form-control removeSpecialCharacter" id="comfloorStorage${status.count-1}${status.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>
					<c:choose>
						<c:when test="${status.count-1 eq 0}">
							<td align="center"><form:select path="processFourDTO.requirementCalComStorage[0].floor[${status.count-1}].usage1" cssClass="form-control mandColorClass" id="comUsageStorage${(status.count-1)*6+1}" onchange="showSubCategoryListCom(${status.count-1})" disabled="${command.viewMode eq 'Y' ? true : false }" data-rule-required="true">
									<c:forEach items="${command.getSecondLevelData('CUT',1)}" var="lookup">
										<form:option value="${lookup.lookUpId}" code="${lookup.lookUpCode}">${lookup.descLangFirst}</form:option>
									</c:forEach>
								</form:select></td>

							<td align="center"><form:select path="processFourDTO.requirementCalComStorage[0].floor[${status.count-1}].usage2" cssClass="form-control mandColorClass" id="comUsageStorage${(status.count-1)*6+2}" disabled="${command.viewMode eq 'Y' ? true : false }" data-rule-required="true">
									<c:forEach items="${command.getSecondLevelData('CUT',2)}" var="lookup">
										<form:option value="${lookup.lookUpId}" code="${lookup.lookUpCode}">${lookup.descLangFirst}</form:option>
									</c:forEach>
								</form:select></td>
							<input type="hidden" id="comStorageType${(status.count-1)*6+1}" value="${command.processFourDTO.requirementCalComStorage[0].floor[status.count-1].usage1}">
							<input type="hidden" id="comStorageType${(status.count-1)*6+2}" value="${command.processFourDTO.requirementCalComStorage[0].floor[status.count-1].usage2}">		
						</c:when>
						<c:otherwise>
							<td align="center"><form:select path="processFourDTO.requirementCalComStorage[0].floor[${status.count-1}].usage1" cssClass="form-control mandColorClass" id="comUsageStorage${(status.count-1)*6+2}" onchange="showSubCategoryListCom(${status.count-1})" disabled="${command.viewMode eq 'Y' ? true : false }" data-rule-required="true">
									<c:forEach items="${command.getSecondLevelData('CUT',1)}" var="lookup">
										<form:option value="${lookup.lookUpId}" code="${lookup.lookUpCode}">${lookup.descLangFirst}</form:option>
									</c:forEach>
								</form:select></td>

							<td align="center"><form:select path="processFourDTO.requirementCalComStorage[0].floor[${status.count-1}].usage2" cssClass="form-control mandColorClass" id="comUsageStorage${(status.count-1)*6+3}" disabled="${command.viewMode eq 'Y' ? true : false }" data-rule-required="true">
									<c:forEach items="${command.getSecondLevelData('CUT',2)}" var="lookup">
										<form:option value="${lookup.lookUpId}" code="${lookup.lookUpCode}">${lookup.descLangFirst}</form:option>
									</c:forEach>
								</form:select></td>
							<input type="hidden" id="comStorageType${(status.count-1)*6+2}" value="${command.processFourDTO.requirementCalComStorage[0].floor[status.count-1].usage1}">
							<input type="hidden" id="comStorageType${(status.count-1)*6+3}" value="${command.processFourDTO.requirementCalComStorage[0].floor[status.count-1].usage2}">	
						</c:otherwise>
					</c:choose>


					<%-- <apptags:lookupFieldSet baseLookupCode="CUT" hasId="true" pathPrefix="processFourDTO.requirementCalComStorage[0].floor[${status.count-1}].usage" isMandatory="true"
						hasLookupAlphaNumericSort="true" hasSubLookupAlphaNumericSort="true" cssClass="form-control required-control " showAll="false" hasTableForm="true" showData="true" columnWidth="10%"
						disabled="${command.viewMode eq 'Y' ? true : false }"
					/> --%>

					<td><c:set var="baseLookupCode" value="WNI" /> <form:select path="processFourDTO.requirementCalComStorage[0].floor[${status.count-1}].noOfInput" class="form-control" id="comnoOfInputStorage${status.count-1}${status.count-1}" multiple="multiple" onchange="getInputFieldsComStorage(${status.count-1},${status.count-1})" disabled="${command.viewMode eq 'Y' ? true : false }">
							<form:option value="0">
								<spring:message code="" text="select" />
							</form:option>
							<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
								<form:option value="${lookUp.lookUpCode}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
							</c:forEach>
						</form:select> <script>
											  $(document).ready(function(){
												   var values='${command.processFourDTO.requirementCalComStorage[0].floor[status.count-1].noOfInput}';
												   if(values!='' && values!='undefined' &&  values!=null){
													   var array = values.split(',');
												   $('#comnoOfInputStorage'+'${status.count-1}${status.count-1}').val(array);
												   }
											   });
										 </script></td>
					<td id="comnoOfFloorStorageWR${status.count-1}${status.count-1}"><c:forEach var="inputDet" items="${command.processFourDTO.requirementCalComStorage[0].floor[status.count-1].inputNo}" varStatus="inpStatus">
							<form:input path="processFourDTO.requirementCalComStorage[0].floor[${status.count-1}].inputNo[${inpStatus.count-1}].noOfFloor" class="form-control hasNumber" onblur="fetchWaterRequirementComStorage(${status.count-1},${status.count-1});" id="comnoOfFloorStorage${status.count-1}${status.count-1}${inpStatus.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }" />

						</c:forEach></td>
					<td id="comnoOfFlatsStorageWR${status.count-1}${status.count-1}"><c:forEach var="inputDet" items="${command.processFourDTO.requirementCalComStorage[0].floor[status.count-1].inputNo}" varStatus="inpStatus">
							<form:input path="processFourDTO.requirementCalComStorage[0].floor[${status.count-1}].inputNo[${inpStatus.count-1}].noOfFlats" class="form-control hasNumber" onblur="fetchWaterRequirementComStorage(${status.count-1},${status.count-1});" id="comnoOfFlatsStorage${status.count-1}${status.count-1}${inpStatus.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }" />

						</c:forEach></td>
					<td id="comInputStorageWR${status.count-1}${status.count-1}"><c:forEach var="inputDet" items="${command.processFourDTO.requirementCalComStorage[0].floor[status.count-1].inputNo}" varStatus="inpStatus">
							<form:input path="processFourDTO.requirementCalComStorage[0].floor[${status.count-1}].inputNo[${inpStatus.count-1}].input" class="form-control hasNumber" onblur="fetchWaterRequirementComStorage(${status.count-1},${status.count-1});" id="comInputStorage${status.count-1}${status.count-1}${inpStatus.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }" />

						</c:forEach></td>

					<td id="comInputLPCDStorageWR${status.count-1}${status.count-1}"><c:forEach var="inputDet" items="${command.processFourDTO.requirementCalComStorage[0].floor[status.count-1].inputNo}" varStatus="inpStatus">
							<form:select path="processFourDTO.requirementCalComStorage[0].floor[${status.count-1}].inputNo[${inpStatus.count-1}].inputLPCD" class="form-control hasNumber" onchange="fetchWaterRequirementStorage(${status.count-1},${status.count-1});" id="comInputLPCDStorage${status.count-1}${status.count-1}${inpStatus.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }">
								<form:option value="${command.processFourDTO.requirementCalComStorage[0].floor[status.count-1].inputNo[inpStatus.count-1].inputLPCD}"></form:option>
							</form:select>

						</c:forEach></td>

					<td id="comInputSubTotalStorageWR${status.count-1}${status.count-1}"><c:forEach var="inputDet" items="${command.processFourDTO.requirementCalComStorage[0].floor[status.count-1].inputNo}" varStatus="inpStatus">
							<form:input path="processFourDTO.requirementCalComStorage[0].floor[${status.count-1}].inputNo[${inpStatus.count-1}].subTotal" class="form-control hasNumber" id="comInputSubTotalStorage${status.count-1}${status.count-1}${inpStatus.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }" />

						</c:forEach></td>
					<td><form:input path="processFourDTO.requirementCalComStorage[0].floor[${status.count-1}].total" class="form-control text-center totalCommercialStorage" readonly="true" id="comtotalStorage${status.count-1}${status.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }"/> 
					<%-- 	<form:hidden path="processFourDTO.requirementCalComStorage[0].floor[${status.count-1}].totalPersons" class="form-control text-center totalPersonCommercialStorage"	id="comtotalPersonStorage${status.count-1}${status.count-1}" />
					<form:hidden path="processFourDTO.requirementCalComStorage[0].floor[${status.count-1}].domesticOHWT" class="form-control text-center comdomesticOHWTStorage" id="comdomesticOHWTStorage${status.count-1}${status.count-1}" /> 
					<form:hidden path="processFourDTO.requirementCalComStorage[0].floor[${status.count-1}].flushingOHWT" class="form-control text-center comflushingOHWTStorage" id="comflushingOHWTStorage${status.count-1}${status.count-1}" />
					<form:hidden path="processFourDTO.requirementCalComStorage[0].floor[${status.count-1}].domesticUGST" class="form-control text-center comdomesticUGSTStorage" id="comdomesticUGSTStorage${status.count-1}${status.count-1}" /> 
					<form:hidden path="processFourDTO.requirementCalComStorage[0].floor[${status.count-1}].flushingUGST" class="form-control text-center comflushingUGSTStorage" id="comflushingUGSTStorage${status.count-1}${status.count-1}" /> --%>
					
					
					</td>

					<td><a data-toggle="tooltip" data-placement="top" title="" class="btn btn-danger btn-sm" data-original-title="<spring:message code="water.delete"/>" id="deleteCommercialStorage${status.count-1}${status.count-1}" onclick="removeCommerialStorage(0,${status.count-1})"><i class="fa fa-trash"></i></a></td>
				</tr>
			</c:forEach>
		</c:otherwise>
	</c:choose>

</table>