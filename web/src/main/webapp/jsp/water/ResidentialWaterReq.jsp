<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>


<%-- <c:if test="${command.totalResBuildingNo gt 0}">
							<c:forEach begin="0" end="${command.totalResBuildingNo-1}" var="status" varStatus="stat"> --%>
<c:set var="stat" value="0"></c:set>
<%-- <div class="form-group">
								<label for="text-1514453821588" class="col-sm-2 control-label required-control">Building No</label>
								<div class="col-sm-4">
									<form:input path="processFourDTO.requirementCalRes[${stat}].buildingNo" class="form-control"  readonly="true"/>
								</div>
								<label for="text-1514453752017" class="col-sm-2 control-label required-control">Enter Building / Wing Name</label>
								<div class="col-sm-4">
									<form:input path="processFourDTO.requirementCalRes[${stat}].wingName" class="form-control"/>
								</div>
							</div> --%>
<table class="table table-bordered" id="residentialCal${stat}">
	<!-- <tr>
									<th colspan="9" class="text-center">Residential Requirement Calculations</th>
								</tr> -->
	<tr>
		<th width="7%" class="text-center">Floors</th>
		<apptags:lookupFieldSet baseLookupCode="RUT" hasId="true" pathPrefix="processFourDTO.requirementCalRes[${stat}].floor[0].usage" isMandatory="true" hasLookupAlphaNumericSort="true" hasSubLookupAlphaNumericSort="true" cssClass="form-control required-control" showAll="false" hasTableForm="true" showData="false" columnWidth="12%" disabled="${command.viewMode eq 'Y' ? true : false }" />
		<th width="9%" class="text-center">Input Types</th>
		<th width="9%" class="text-center">Floor</th>
		<th width="9%" class="text-center">Units</th>
		<th width="9%" class="text-center">Input Fields</th>
		<th width="9%" class="text-center">Requirement in LPCD (C)</th>
		<th width="9%" class="text-center">SubTotal</th>
		<th class="text-center">Total</th>
		<th class="text-center"><a data-toggle="tooltip" data-placement="top" title="" class="btn btn-blue-2 btn-sm" data-original-title="<spring:message code="water.add"/>" id="addResidential${stat}" onclick="addResidential(${stat})"><i class="fa fa-plus"></i></a></th>

	</tr>
	<c:choose>
		<c:when test="${command.processFourDTO.requirementCalRes eq null || empty command.processFourDTO.requirementCalRes}">
			<tr class="residentialReq${stat}">
				<td><form:input path="processFourDTO.requirementCalRes[${stat}].floor[0].floor" class="form-control removeSpecialCharacter" id="resfloor${stat}0" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>

				<apptags:lookupFieldSet baseLookupCode="RUT" hasId="true" pathPrefix="processFourDTO.requirementCalRes[${stat}].floor[0].usage" isMandatory="true" hasLookupAlphaNumericSort="true" hasSubLookupAlphaNumericSort="true" cssClass="form-control required-control " showAll="false" hasTableForm="true" showData="true" columnWidth="10%" disabled="${command.viewMode eq 'Y' ? true : false }" />

				<td id="inputWR${stat}"><c:set var="baseLookupCode" value="WNI" /> <form:select path="processFourDTO.requirementCalRes[${stat}].floor[0].noOfInput" class="form-control" id="resnoOfInput${stat}0" multiple="multiple" onchange="getInputFields(${stat},0)" disabled="${command.viewMode eq 'Y' ? true : false }">
						<form:option value="0">
							<spring:message code="" text="select" />
						</form:option>
						<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
							<form:option value="${lookUp.lookUpCode}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
						</c:forEach>
					</form:select></td>

				<td id="resnoOfFloorWR${stat}0"></td>
				<td id="resnoOfFlatsWR${stat}0"></td>
				<td id="inputWR${stat}0"></td>
				<td id="inputLPCDWR${stat}0"></td>
				<td id="inputSubTotalWR${stat}0"></td>
				<td><form:input path="processFourDTO.requirementCalRes[${stat}].floor[0].total" class="form-control text-center totalResidential" id="restotal${stat}0" readonly="true" /> <form:hidden path="processFourDTO.requirementCalRes[${stat}].floor[0].totalPersons" class="form-control text-center totalPersonResidential" id="restotalPerson${stat}0" /> <form:hidden path="processFourDTO.requirementCalRes[${stat}].floor[0].domesticOHWT" class="form-control text-center resdomesticOHWT" id="resdomesticOHWT${stat}0" /> <form:hidden path="processFourDTO.requirementCalRes[${stat}].floor[0].flushingOHWT" class="form-control text-center resflushingOHWT" id="resflushingOHWT${stat}0" /> <form:hidden path="processFourDTO.requirementCalRes[${stat}].floor[0].domesticUGST"
						class="form-control text-center resdomesticUGST" id="resdomesticUGST${stat}0"
					/> <form:hidden path="processFourDTO.requirementCalRes[${stat}].floor[0].flushingUGST" class="form-control text-center resflushingUGST" id="resflushingUGST${stat}0" /></td>


				<td><a data-toggle="tooltip" data-placement="top" title="" class="btn btn-danger btn-sm" data-original-title="<spring:message code="water.delete"/>" id="deleteResidential${stat}0" onclick="removeResidential(${stat},0)"><i class="fa fa-trash"></i></a></td>
			</tr>
		</c:when>
		<c:otherwise>
			<c:forEach var="link" varStatus="status" items="${command.processFourDTO.requirementCalRes[0].floor}">
				
				<tr class="residentialReq0">
					<td><form:input path="processFourDTO.requirementCalRes[0].floor[${status.count-1}].floor" class="form-control removeSpecialCharacter" id="resfloor${status.count-1}${status.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>

					<apptags:lookupFieldSet baseLookupCode="RUT" hasId="true" pathPrefix="processFourDTO.requirementCalRes[0].floor[${status.count-1}].usage" isMandatory="true" hasLookupAlphaNumericSort="true" hasSubLookupAlphaNumericSort="true" cssClass="form-control required-control " showAll="false" hasTableForm="true" showData="true" columnWidth="10%" disabled="${command.viewMode eq 'Y' ? true : false }" />

					<td id="inputWR${status.count-1}"><c:set var="baseLookupCode" value="WNI" /> <form:select path="processFourDTO.requirementCalRes[0].floor[${status.count-1}].noOfInput" class="form-control" id="resnoOfInput${status.count-1}${status.count-1}" multiple="multiple" onchange="getInputFields(${status.count-1},${status.count-1})" disabled="${command.viewMode eq 'Y' ? true : false }">
							<form:option value="0">
								<spring:message code="" text="select" />
							</form:option>
							<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
								<form:option value="${lookUp.lookUpCode}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
							</c:forEach>
						</form:select> <script>
											  $(document).ready(function(){
												   var values='${command.processFourDTO.requirementCalRes[0].floor[status.count-1].noOfInput}';
												   if(values!='' && values!='undefined' &&  values!=null){
													   var array = values.split(',');
												   $('#resnoOfInput'+'${status.count-1}${status.count-1}').val(array);
												   }
											   });
								 </script></td>



					<td id="resnoOfFloorWR${status.count-1}${status.count-1}"><c:forEach var="inputDet" items="${command.processFourDTO.requirementCalRes[0].floor[status.count-1].inputNo}" varStatus="inpStatus">
							<form:input path="processFourDTO.requirementCalRes[0].floor[${status.count-1}].inputNo[${inpStatus.count-1}].noOfFloor" class="form-control hasNumber" onblur="fetchWaterRequirement(${status.count-1},${status.count-1});" id="resnoOfFloor${status.count-1}${status.count-1}${inpStatus.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }" />
						</c:forEach></td>

					<td id="resnoOfFlatsWR${status.count-1}${status.count-1}"><c:forEach var="inputDet" items="${command.processFourDTO.requirementCalRes[0].floor[status.count-1].inputNo}" varStatus="inpStatus">
							<form:input path="processFourDTO.requirementCalRes[0].floor[${status.count-1}].inputNo[${inpStatus.count-1}].noOfFlats" class="form-control hasNumber" onblur="fetchWaterRequirement(${status.count-1},${status.count-1});" id="resnoOfFlats${status.count-1}${status.count-1}${inpStatus.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }" />

						</c:forEach></td>
					<td id="inputWR${status.count-1}${status.count-1}"><c:forEach var="inputDet" items="${command.processFourDTO.requirementCalRes[0].floor[status.count-1].inputNo}" varStatus="inpStatus">
							<form:input path="processFourDTO.requirementCalRes[0].floor[${status.count-1}].inputNo[${inpStatus.count-1}].input" class="form-control hasNumber" onblur="fetchWaterRequirement(${status.count-1},${status.count-1});" id="input${status.count-1}${status.count-1}${inpStatus.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }" />

						</c:forEach></td>
					<td id="inputLPCDWR${status.count-1}${status.count-1}"><c:forEach var="inputDet" items="${command.processFourDTO.requirementCalRes[0].floor[status.count-1].inputNo}" varStatus="inpStatus">
							<form:select path="processFourDTO.requirementCalRes[0].floor[${status.count-1}].inputNo[${inpStatus.count-1}].inputLPCD" class="form-control hasNumber" onblur="fetchWaterRequirement(${status.count-1},${status.count-1});" id="inputLPCD${status.count-1}${status.count-1}${inpStatus.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }">
								<form:option value="${command.processFourDTO.requirementCalRes[0].floor[status.count-1].inputNo[inpStatus.count-1].inputLPCD}"></form:option>
							</form:select>
						</c:forEach></td>

					<td id="inputSubTotalWR${status.count-1}${status.count-1}"><c:forEach var="inputDet" items="${command.processFourDTO.requirementCalRes[0].floor[status.count-1].inputNo}" varStatus="inpStatus">
							<form:input path="processFourDTO.requirementCalRes[0].floor[${status.count-1}].inputNo[${inpStatus.count-1}].subTotal" class="form-control hasNumber" onblur="fetchWaterRequirement(${status.count-1},${status.count-1});" id="inputSubTotal${status.count-1}${status.count-1}${inpStatus.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }" />

						</c:forEach></td>

					<td><form:input path="processFourDTO.requirementCalRes[0].floor[${status.count-1}].total" class="form-control text-center totalResidential" id="restotal${status.count-1}${status.count-1}" readonly="true" />
						<form:hidden path="processFourDTO.requirementCalRes[0].floor[${status.count-1}].totalPersons" class="form-control text-center totalPersonResidential" id="restotalPerson${status.count-1}${status.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }" /> 
					 	<form:hidden path="processFourDTO.requirementCalRes[0].floor[${status.count-1}].domesticOHWT" class="form-control text-center resdomesticOHWT" id="resdomesticOHWT${status.count-1}${status.count-1}" />
					  	<form:hidden path="processFourDTO.requirementCalRes[0].floor[${status.count-1}].flushingOHWT"	class="form-control text-center resflushingOHWT" id="resflushingOHWT${status.count-1}${status.count-1}"	/> 
					  	<form:hidden path="processFourDTO.requirementCalRes[0].floor[${status.count-1}].domesticUGST" class="form-control text-center resdomesticUGST" id="resdomesticUGST${status.count-1}${status.count-1}" /> 
					  	<form:hidden path="processFourDTO.requirementCalRes[0].floor[${status.count-1}].flushingUGST" class="form-control text-center resflushingUGST" id="resflushingUGST${status.count-1}${status.count-1}" /></td>


					<td><a data-toggle="tooltip" data-placement="top" title="" class="btn btn-danger btn-sm" data-original-title="<spring:message code="water.delete"/>" id="deleteResidential${status.count-1}${status.count-1}" onclick="removeResidential(0,${status.count-1})"><i class="fa fa-trash"></i></a></td>
				</tr>
			</c:forEach>
		</c:otherwise>
	</c:choose>



</table>
<%-- 	</c:forEach>
							</c:if> --%>
