<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<script type="text/javascript" src="js/mainet/file-upload.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/water/meter_reading.js"></script>
 
 
	<!-- Start info box -->
	<div class="widget">
		 
		<div class="widget-content padding">
		 
			<form:form action="MeterReading.html" method="post"
				class="form-horizontal" name="meterReadingViewForm"
				id="meterReadingViewForm">
				<jsp:include page="/jsp/tiles/validationerror.jsp" />
			 
				<c:if test="${not empty command.entityList}">
			<div id="selectHideShow">
					<div class="table-responsive max-height-300 padding-top-10">
						<table class="table table-bordered table-condensed table-striped">
							<tr>
								<th width="20"><spring:message code="water.nodues.Folio"/></th>
								<th width="150"><spring:message code="water.ConnectionNo"/></th>
								<%-- <th width="180"><spring:message code="water.consumerName"/></th>
								<th width="100"><spring:message code="water.meterDet.metNo"/></th> --%>
								<th width="100"><spring:message code="water.meterReading.PreviousReading"/></th>
								<th width="100"><spring:message code="water.met.PreviousStatus"/></th>
								<th width="100"><spring:message code="water.meterReading.PreviousGapCode"/></th>
								<th width="100"><spring:message code="water.meterReading.PreviousReadingDate"/></th>
								<th width="70"><spring:message code="water.meterReading.Status"/></th>
								<th width="100"><spring:message code="water.meterReading.CurrentReading"/></th>
								<th width="100"><spring:message code="water.met.CurrentStatus"/></th>
								<th width="80"><spring:message code="water.meterReading.NumberOfDays"/></th>
								<th width="80"><spring:message code="water.meterReading.Consumption"/></th>
								<th width="80"><spring:message code="water.meterReading.GapCode"/></th>
								<th width="80"><spring:message code="water.meterReading.WaterCharges"/></th>
								<th width="80"><spring:message code="water.meterReading.25/100extraConsumption"/></th>
							<%-- 	<th width="80"><spring:message code="water.meterReading.AttachImage"/></th> --%>
								<%-- <th width="40"><spring:message code="water.meterReading.View"/></th> --%>
							</tr>
							<c:forEach items="${command.entityList}" var="data"
								varStatus="status">
							<input type="hidden" value="${command.entityList[status.index].negativeCsmpFlag}" id="negativeConsumption">
								<tr>
								
						<%-- <fmt:formatDate pattern="dd/MM/yyyy" value="${data.meterInstallDate}" var="installDateDta" /> --%>
						<form:hidden path="" value="${installDateDta}" id="installDate${status.index}"></form:hidden>
								
									  <td><form:input path="entityList[${status.index}].folio"
									 type="text" class="form-control disablefield" readonly="true"></form:input></td>
									 <td>
									  <div class="input-group mandColorClass">
									<form:input path="entityList[${status.index}].csCcn"
											type="text"  onclick="return viewDetails('${data.csCcn}')" class="form-control disablefield" readonly="true" ></form:input>
									<label for="" class="input-group-addon" title="View"><i class="fa fa-eye" aria-hidden="true"></i></label>
										</div>	
										</td>
											<td><form:input path="entityList[${status.index}].cmrPrevRdg" id="lastMtrRead${status.index}" class="form-control hasNumber" maxlength="8" 
											 readonly="true"/></td>
											 
										<td><form:input path="entityList[${status.index}].prevMtrStatus" id="prevMtrStatus${status.index}" class="form-control hasNumber" maxlength="8" 
											readonly="true"/></td>	 
											 
										<td><form:input path="entityList[${status.index}].prevGap" id="prevGap${status.index}" class="form-control hasNumber" maxlength="8" 
								            readonly="true"/></td>	 
							            <td><form:input path="entityList[${status.index}].prevDate"  
											  class="form-control disablefield" readonly="true"></form:input></td>
											
										<td><form:input path="entityList[${status.index}].cutRestoreFlag" id="cutRestoreFlag${status.index}" class="form-control hasNumber" maxlength="8" 
											 readonly="true"/></td>	  

									
										
										<%-- <td><c:set var="baseLookupCode1" value="GAP" /> <form:select
											path="entityList[${status.index}].cpdGap" disabled="true"
											class="form-control" id="gapCode${status.index}">
											<c:forEach items="${command.getLevelData(baseLookupCode1)}"
												var="lookUp1">
												<form:option value="${lookUp1.lookUpId}">${lookUp1.lookUpCode}</form:option>
											</c:forEach>
										</form:select></td> --%>
											
											<td><form:input
											path="entityList[${status.index}].mtrRead" type="text"
											class="form-control disablefield" disabled="true"></form:input></td>
											
											<td><c:set var="baseLookupCode" value="MST" /> <form:select
											path="entityList[${status.index}].cpdMetStatus" disabled="true"
											class="form-control" id="mtrStatus${status.index}">
											<c:forEach items="${command.getLevelData(baseLookupCode)}"
												var="lookUp">
												<form:option value="${lookUp.lookUpId}"  >${lookUp.lookUpCode}</form:option>
											</c:forEach>
										</form:select></td>
											 
											<td><form:input	path="entityList[${status.index}].cmrNoOfDays" type="text"
											class="form-control disablefield" disabled="true"></form:input></td>
											
											<td><form:input	path="entityList[${status.index}].cmrConsumption" type="text"
											class="form-control disablefield" disabled="true"></form:input></td>
											  
									<%-- <td><c:set var="baseLookupCode1" value="GAP" /> <form:select
											path="entityList[${status.index}].cpdGap"
											class="form-control" id="gapCode${status.index}">
											<c:forEach items="${command.getLevelData(baseLookupCode1)}"
												var="lookUp1">
												<form:option value="${lookUp1.lookUpId}" >${lookUp1.lookUpCode}</form:option>
											</c:forEach>
										</form:select></td> --%>
									<%-- <td><form:input
											path="entityList[${status.index}].mrdMtrread" type="text"
											tabindex="${status.index+100}" id="mrdMtrread${status.index}"
											class="form-control hasNumber" maxlength="8" onblur="return checkConcumption(${status.index},${data.csCcn});" disabled="true"></form:input></td> --%>
									
									      <td><form:input	path="entityList[${status.index}].cpdGap" type="text"
											class="form-control disablefield" disabled="true"></form:input></td>
											
											<td><form:input	path="entityList[${status.index}].waterCharges" type="text"
											class="form-control disablefield" disabled="true"></form:input></td>
											
											<td><form:input	path="entityList[${status.index}].extraConsumption" type="text"
											class="form-control disablefield" disabled="true"></form:input></td>
											
											
											
									<%-- 		
									<td><apptags:formField fieldType="7" labelCode=""
											hasId="true"
											fieldPath="entityList[${status.index}].mtrdImagePath"
											isMandatory="false" showFileNameHTMLId="true"
											fileSize="BND_COMMOM_MAX_SIZE"
											maxFileCount="CHECK_LIST_MAX_COUNT"
		             						validnFunction="IMAGE_UPLOAD_VALIDATION_EXTENSION"
											currentCount="${status.index}" /></td> --%>
									<%-- <td><a data-toggle="tooltip" data-placement="top" title=""
										class="btn btn-blue-2 btn-sm" data-original-title="View"
										onclick="return viewDetails(${data.mmMtnid})"><i
											class="fa fa-file-text-o"
											onclick="return viewDetails(${data.mmMtnid})"></i></a></td> --%>
								</tr>
							</c:forEach>


						</table>
					</div>
					<%-- <div class="form-group padding-top-10">
							<c:forEach items="${command.bills}" var="billData" varStatus="status">
								<c:set var="billDt" value="${billData.value}" />
								Bill No.: ${billData.key}, Bill Details: 
								<c:forEach items="${billDt.billData}" var="bills">
									${bills}</br>		
								</c:forEach>
							</c:forEach>
					</div> --%>
					<div class="form-group padding-top-10">
					
						<%-- <c:if test="${command.entityDTO.meterType eq 'S'}">
						<label class="col-sm-3 control-label required-control"><spring:message code="meter.cycle"/></label>
						<div class="col-sm-3 checkbox">
							<form:checkbox path="changeCycle" id="changeCycle" value="Y" />
						</div>
						</c:if> --%>
						
						<label class="col-sm-2 control-label required-control"><spring:message code="water.CurrentMeterReadingdate"/></label>
						<div class="col-sm-4">
							<div class="input-group">
								<form:input path="mrdDate" type="text" id="mrdDate"
									class="lessthancurrdate form-control" disabled="true"></form:input>
								<label for="datepicker" class="input-group-addon"> </label>
							</div>
						</div>
					</div>
					<input type="hidden" value="${command.isUpdated}" id="flag">
					

					<div class="text-center padding-top-10">
						<button type="button" class="btn btn-success"
							onclick="return saveData(this);" id="readingSave"><spring:message code="water.Save"/></button>
						<!-- <button type="button" class="btn btn-danger"
							onclick="window.location.href='AdminHome.html'">water.Back</button> -->
							
							<button class="btn btn-blue-2" type="button"  onclick="editMeterReading(this)" id="edit">
										<spring:message code="water.Back"/></button> 
					</div>
					
					</div>
					
				</c:if>
			</form:form>
		</div>
	</div>
	<!-- End of info box -->
 
