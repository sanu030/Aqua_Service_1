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

 <div id="validationDiv">
  <apptags:breadcrumb></apptags:breadcrumb>
 
<!-- Start Content here -->
<div class="content">

	<!-- Start info box -->
	<div class="widget">
	
		<div class="widget-header">
			<h2><spring:message code="Water.met.reading"/></h2>
			<div class="additional-btn">
				<a href="#" data-toggle="tooltip" data-original-title="Help"><i
					class="fa fa-question-circle fa-lg"></i></a>
			</div>
		</div>
		
		<div class="widget-content padding">
			<div class="mand-label clearfix">
				<span> <i class="text-red-1"><spring:message code="water.mand"/></i>  
				</span>
			</div>
				<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv"></div>
				<jsp:include page="/jsp/tiles/validationerror.jsp" />
				<!--  <div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv"></div> -->
				   <div id='connNumber' >
					<form:form action="MeterReading.html" method="post"
			       	class="form-horizontal" name="meterReadingSearch"
				   id="meterReadingForm">
					<div class="form-group">
					<label class="control-label col-sm-2"><spring:message code="water.connectiontype"/><span
						class="mand">*</span></label>
					<div class="col-sm-4">
						<label class="radio-inline"><form:radiobutton
								path="entityDTO.meterType" value="S" id="single" onchange="clearCcnDiv()"/><spring:message code="water.meterReading.Single"/></label>  <label
							class="radio-inline"><form:radiobutton
								path="entityDTO.meterType" value="M" id="multiple" onchange="clearCcnDiv()"/><spring:message code="water.meterReading.Multiple"/></label> 
					</div>
					</div>
					
					<form:hidden path="" value="${command.entityDTO.cycle}" id="cycleId"/>
					<div  class="form-group">
						  
							 <label class="control-label col-sm-2"><spring:message code="water.ward"/><span
						class="mand">*</span></label>
							<div class="col-sm-4 ">
							
								<form:input name="" type="text" class="form-control "
													path="" id="wardZone" maxlength="100" value="${command.empLocation}" readonly="true"></form:input>
							
							<%-- <form:select path="entityDTO.wardZone1" onchange="getWardWiseZone()" disabled="true" cssClass="form-control chosen-select-no-results"
									 id="wardZone" data-rule-required="true">
									<form:option value="">Select</form:option>
									
									 <c:forEach items="${command.wardLists}" var="lookUp">
										 <form:option value="${lookUp.lookUpId}">${lookUp.lookUpCode}</form:option>
										 </c:forEach>
							</form:select>	 --%>
							</div>
							 <label class="control-label col-sm-2"><spring:message code="water.Zone"/><span
						class="mand">*</span></label>
							<div class="col-sm-4 ">
							<form:select path="entityDTO.wardZone2" onchange="getzoneWiseBinder()" cssClass="form-control chosen-select-no-results"
									class="form-control mandColorClass" id="wateSupplyZone" data-rule-required="true">
									<form:option value="">Select</form:option>
									  <c:forEach items="${command.supplyZoneList}" var="lookUp">  
										 <form:option value="${lookUp.lookUpCode}">${lookUp.lookUpCode}</form:option>
										  </c:forEach>  

							</form:select>
							</div>
						 </div>  
								<div class="form-group"> 
							 <label class="control-label col-sm-2"><spring:message code="water.Binder"/><span
						class="mand">*</span></label>
							 <div class="col-sm-4 ">
						  	<form:select path="entityDTO.wardZone3"  onchange="clerDateOnBiderChange()" cssClass="form-control chosen-select-no-results"
									class="form-control mandColorClass" id="binder" data-rule-required="true">
									<form:option value="">Select</form:option>
									 <c:forEach items="${command.findBinderList}" var="lookUp">
										 <form:option value="${lookUp.lookUpId}">${lookUp.lookUpId}</form:option>
										 </c:forEach>
							</form:select>	
							</div>
							 <label class="control-label col-sm-2"><spring:message code="water.frequency" text="Frequency"/><span
						class="mand">*</span></label>
							<div class="col-sm-4">
									<c:set var="baseLookupCode" value="FEQ" /> 
									<form:select path="entityDTO.frquency"
											onchange="getFreqTypeData()" class="form-control mandColorClass" id="freqType" data-rule-required="true">
												<form:option value="">
													Select
												</form:option>
												<c:forEach items="${command.getLevelData(baseLookupCode)}"
													var="lookUp">
													<form:option value="${lookUp.lookUpId}"
														code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
												</c:forEach>
									</form:select>
									</div>
									</div>
									<%-- <apptags:select labelCode="water.cycle" items="${command.mrCycleList}" id="cycleType" path="entityDTO.cycle" isLookUpItem="true" 
									        selectOptionLabelCode="Select Cycle" ></apptags:select> --%>
									<div class="form-group"> 
									 <label class="control-label col-sm-2"><spring:message code="water.cycle"/><span
					             	class="mand">*</span></label>
									<div class="col-sm-4">
									<form:select path="entityDTO.cycle"
											class="form-control mandColorClass" id="cycleType" onchange="clerDateOnBiderChange()" data-rule-required="true">
												<form:option value="">
													Select
												</form:option>
												<c:forEach items="${command.mrCycle}"
													var="lookUp">
													<form:option value="${lookUp.lookUpId}"
														>${lookUp.lookUpDesc}</form:option>
												</c:forEach>
									</form:select>
							   </div>
							    <label class="control-label col-sm-2"><spring:message code="water.finYear"/><span
						class="mand">*</span></label>
							  <div class="col-sm-4 ">
						  	<form:select path="entityDTO.finYear" cssClass="form-control chosen-select-no-results"
									class="form-control mandColorClass" id="finYear" data-rule-required="true">
									<form:option value="">Select</form:option>
									 <c:forEach items="${command.financialYrList}" var="lookUp">
										 <form:option value="${lookUp.id}">${lookUp.text}</form:option>
										 </c:forEach>
							</form:select>	
							</div>
						   </div>
				   	    <div class="form-group"> 		   
							   	<div class="text-center padding-10">
			                	<button type="button" class="btn btn-success"
				           onclick="factoryLoader('getCcn')" id="findCCn"><spring:message code="water.CCN"/></button>
			          </div>
			         </div>
			         
			         <form:hidden path="" id="readingStartDate" value="${command.readingStartDate}"/>
			         <form:hidden path="" id="readingEndDate" value="${command.readingEndDate}"/>
			         <form:hidden path="" id="noOfFlatesFlag" value="${command.noOfFlatesFlag}"/>
			         
			         		
					 </form:form>
					  </div>	
					  <div>
				<form:form action="MeterReading.html" method="post"
				class="form-horizontal" name="ccnSearch"
				id="ccnsearch">
					  	<div class="form-group"> 
			            <label class="control-label col-sm-2"><spring:message code="water.ConnectionNo"/><span
						class="mand">*</span></label>
							  <div class="col-sm-4 ">
						  	<form:select path="entityDTO.csCcn" cssClass="form-control chosen-select-no-results"
									class="form-control mandColorClass" id="ccnNumber" data-rule-required="true">
									<form:option value="">Select</form:option>
									 <c:forEach items="${command.findCCnByWrdsList}" var="lookUp">
										 <form:option value="${lookUp.lookUpCode}">${lookUp.descLangFirst}</form:option>
										 </c:forEach>
							</form:select>	
							</div>
							</div>
							<div class="form-group">
							<div class="text-center padding-bottom-10">
				  <button type="submit" class="btn btn-info" id = "searchBtn" onclick="return serachWaterData(this);"><i class="fa fa-search"></i><spring:message code="water.search" text="Search"/></button>
					<button type="button" class="btn btn-warning"
						onclick="return resetMeterData(this);"><spring:message code="water.btn.reset" text="Reset"/></button>
					<button type="button" class="btn btn-info"
						onclick="openMeterReadingEditForm()"><spring:message code="water.btn.edit" text="Edit"/></button>
			            	</div> 
			        
					 </div>
					  
				</form:form>
					  </div>
				</div>	 
		 	 
		 	 
		 	 
		
			<div id="selectHideShow">
			<c:if test="${command.entityDTO.meterType eq 'S'}">
			<form:form action="MeterReading.html" method="post"
				class="form-horizontal" name="ccnSearchDetails"
				id="ccnResultSearch">
				 
				  <c:if test="${command.entityDTO.selectedFlag  eq 'Y'}">  
                            <div class="form-group padding-top-10">
					<label class="col-sm-2 control-label required-control"><spring:message code="water.CurrentMeterReadingdate"/></label>
						<div class="col-sm-4">
							<div class="input-group">
								<form:input path="mrdDate" type="text" id="meterRdgdDate"
									class="lessthancurrdate form-control" readonly='true' onchange="findPreviousReading(this);" ></form:input>
								<label for="datepicker" class="input-group-addon"><i
									class="fa fa-calendar"></i></label>
							</div>
						</div>
					 </div>	  
					</c:if>	 
				  <c:if test="${not empty command.entityList ||command.familyConnection ne null}">  
				   <div class="form-group">	
				  <div class="col-sm-4 col-sm-offset-2">	
							<label>
								<form:checkbox path="entityList[0].c01Flag" value="Y" id="c01Flag" onclick="setFlagForC01Check('c01Flag')"></form:checkbox>
								<spring:message code="" text="C01"/>			
							</label>
							<input type="hidden" id="orgnlC01Flag" value="${command.entityList[0].c01Flag1}"/>
							<input type="hidden" id="extraConsumpId" value="${command.entityList[0].extraConsumption}"/>
						</div>
						</div>
					<div class="table-responsive max-height-300 padding-top-10">
						<table class="table table-bordered table-condensed table-striped">
						 <tr>
								<th width="20"><spring:message code="water.nodues.Folio"/></th>
								<th width="70"><spring:message code="water.ConnectionNo"/></th>
								<%-- <th width="180"><spring:message code="water.consumerName"/></th>
								<th width="100"><spring:message code="water.meterDet.metNo"/></th> --%>
								<th width="100"><spring:message code="water.meterReading.PreviousReading"/></th>
								<th width="100"><spring:message code="water.met.PreviousStatus"/></th>
								<th width="100"><spring:message code="water.meterReading.PreviousGapCode"/></th>
								<th width="100"><spring:message code="water.meterReading.PreviousReadingDate"/></th>
								<th width="100"><spring:message code="water.meterReading.Status"/></th>
								<th width="100"><spring:message code="water.meterReading.CurrentReading"/></th>
								<th width="100"><spring:message code="water.met.CurrentStatus"/></th>
								<%-- <th width="80"><spring:message code="water.meterReading.AttachImage"/></th> --%>
								<%-- <th width="40"><spring:message code="water.meterReading.View"/></th> --%>
								<th width="70"><spring:message code="water.met.meterImage" text="Meter<br>Image"/></th>
								<th width="70"><spring:message code="water.met.geoCodes" text="GeoCodes"/></th>
								<th width="100"><spring:message code="permanent.cutoff.remarks" text="Remarks"/></th>
							</tr>
							 <c:forEach items="${command.entityList}" var="data" 
								varStatus="status">  
								<tr>
						<%-- <fmt:formatDate pattern="dd/MM/yyyy" value="${data.meterInstallDate}" var="installDateDta" /> --%>
						<form:hidden path="" value="${installDateDta}" id="installDate${status.index}"></form:hidden>
						
						    <form:hidden path="entityList[${status.index}].meterType"  id="meterType${status.index}"></form:hidden>
						      <form:hidden path="entityList[${status.index}].currentAddedDate"  id="currentAddedDate${status.index}"></form:hidden>
								
							    <td><form:input path="entityList[${status.index}].folio"
									 type="text" class="form-control disablefield" readonly="true"></form:input></td>
									
									
									<!-- <a href="" ></a>
									<i class="fa fa-eye"></i></td> -->
									 <td>
									  <%-- <div class="input-group">
										
										 <div class="input-group-append">
										    <button class="btn btn-outline-secondary" type="button"><i class="fa fa-eye" aria-hidden="true"></i></button>
										  </div>
									  </div> --%>
									  
									  <div class="input-group mandColorClass">
											 <form:input path="entityList[${status.index}].csCcn"
											type="text" class="form-control" onclick="return viewDetails('${data.csCcn}')" readonly="true"></form:input>
											<label for="" class="input-group-addon" title="View"><i class="fa fa-eye" aria-hidden="true"></i></label>
										</div>
									 </td>
									 
									<%-- <td><form:input
											path="entityList[${status.index}].name" type="text"
											class="form-control disablefield" readonly="true"></form:input></td>
									
									<td><form:input
											path="entityList[${status.index}].mtrNumber" type="text"
											class="form-control disablefield" readonly="true"></form:input></td> --%>
											
											<td><form:input path="entityList[${status.index}].cmrPrevRdg" id="lastMtrRead${status.index}" class="form-control hasNumber"   maxlength="8" 
											 readonly="true"/></td>
											 
										<td><form:input path="entityList[${status.index}].prevMtrStatus" id="prevMtrStatus${status.index}" class="form-control" maxlength="8" 
											 readonly="true"/></td>	 
											 
										<td><form:input path="entityList[${status.index}].prevGap" id="gapCode${status.index}" class="form-control" maxlength="8" 
								             readonly="true"/></td>	 
							            <td><form:input path="entityList[${status.index}].prevDate" id="prevDate${status.index}"
											  class="form-control disablefield" readonly="true"></form:input></td>
											
										<td><form:input path="entityList[${status.index}].cutRestoreFlag" id="cutRestoreFlag${status.index}" class="form-control" maxlength="8" 
											 readonly="true"/></td>	  
											 
 	

								<%-- 	<td><c:set var="baseLookupCode1" value="GAP" /> <form:select
											path="entityList.detEntityList[${status.index}].cpdGap"
											class="form-control" id="gapCode${status.index}">
											<c:forEach items="${command.getLevelData(baseLookupCode1)}"
												var="lookUp1">
												<form:option value="${lookUp1.lookUpId}">${lookUp1.lookUpCode}</form:option>
											</c:forEach>
										</form:select></td> --%>
									<td>
									
									<form:input
											path="entityList[${status.index}].mtrRead" type="text"  
											tabindex="${status.index}" id="mrdMtrread${status.index}" readonly="${command.entityList[status.index].cofFlag eq 'COF' ? true : false ||command.entityList[status.index].meterType  eq 'NMR' ? true : false}"
											class="form-control hasNumber" maxlength="8" onblur="return checkConcumption(${status.index},${data.csCcn});"></form:input></td>
									   
									    <td>
									    <c:set var="baseLookupCode" value="MST" /> 
										<form:select path="entityList[${status.index}].cpdMetStatus" 
										disabled="${command.entityList[status.index].cutRestoreFlag eq 'P' ? true : false ||
										command.entityList[status.index].cutRestoreFlag eq 'C' ? true : false  || command.entityList[status.index].meterType  eq 'NMR' ? true : false}"
											class="form-control"   id="mtrStatus${status.index}" >
											<form:option value="0">Select</form:option>
											<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
												<form:option value="${lookUp.lookUpId}" >${lookUp.lookUpCode}</form:option>
											</c:forEach>
										</form:select>
										<%-- <input type="hidden" name="entityList[${status.index}].currentAddedDate"  id="currentAddedDate${status.index}"/> --%>
										<input type="hidden" name="entityList[${status.index}].cycle" value="${command.entityDTO.cycle}"/>
										<input type="hidden" name="entityList[${status.index}].finYear" value="${command.entityDTO.finYear}"/>
										<input type="hidden" name="entityList[${status.index}].wardZone3" value="${command.entityDTO.wardZone3}"/>
										<input type="hidden" name="entityList[${status.index}].frquency" value="${command.entityDTO.frquency}"/>
										</td>
							 
										
										<td>
										<img src="${command.entityList[status.index].filePath}" class = "meter_image" onclick="return viewImage()" 
											alt="MeterImage" width="50" height="30">
										</td>
											 
										<td><form:input path="entityList[${status.index}].geoCodes" id="geoCodes${status.index}" class="form-control"
											 readonly="true"/></td>
										
										<td><form:input path="entityList[${status.index}].remarks" id="remarks${status.index}" class="form-control"
											 readonly="true"/></td>
										
										 
								</tr>
						 	</c:forEach>  
						 
						</table>
						</div>
					 
				 <div class="text-center padding-10">
				<button type="button" class="btn btn-success"
				onclick="confirmToProceed(this)" id="btnSave"><spring:message code="water.Proceed"/></button>
			</div>
			</c:if>
		 </form:form>
		 	</c:if>
		 
		 
			<c:if test="${command.entityDTO.meterType eq 'M'}">
			<form:form action="MeterReading.html" method="post"
				class="form-horizontal" name="ccnFamilyConnection"
				id="ccnFamilyConnection">
				  <c:if test="${command.entityDTO.selectedFlag  eq 'Y'}">  
				<div class="form-group">
				<label class="col-sm-2 control-label required-control"><spring:message code="water.CurrentMeterReadingdate"/></label>
						<div class="col-sm-4">
							<div class="input-group">
								<form:input path="mrdDate" type="text" id="mrdDate"
									class="lessthancurrdate form-control" readonly='true'  onchange="findPreviousReading(this);"></form:input>
								<label for="datepicker" class="input-group-addon"><i
									class="fa fa-calendar"></i></label>
							</div>
						</div>
				</div>
				</c:if>
				<!-- <div class="panel-group accordion-toggle notes createStructure" id="accordion_single_collapse"> -->
				<form:hidden path="" id="multipleDynateree" value="Y"/>
				 <c:if test="${(not empty command.entityList ||command.familyConnection ne null) && command.mrdDate ne null}">  
				<div class="form-group">	
				<div class="col-sm-4 col-sm-offset-2">	
						<label>
								<form:checkbox id="c01Flag" name="" value="" path="entityList[0].c01Flag" onclick="setFlagForC01Check('c01Flag')"/>
								<%--<form:checkbox path="entityList[0].c01Flag" value="Y" id="c01Flag"></form:checkbox>--%>
								<spring:message code="" text="C01"/>			
							<input type="hidden" id="orgnlC01Flag"/>
						</label>
					</div>
					</div>
				<div class="notes createStructure col-lg-2" id="tree">
					<c:set var="countNo" value="0"></c:set>
					<c:set var="node" value="${command.familyConnectionList}" scope="request" />
					<jsp:include page="FamilyMeterReading.jsp"></jsp:include>
				</div>
				<!-- <table>
				<tr> -->
			<%-- 	<td>
				<div class="notes createStructure" id="tree">
				<c:set var="countNo" value="0"></c:set>
				<c:set var="node" value="${command.familyConnectionList}" scope="request" />
				<jsp:include page="FamilyMeterReading.jsp"></jsp:include>
				
				</div>
				</td> --%>
				
				<!-- <td> -->
				<div class="table-responsive max-height-300 col-lg-10 padding-top-0 margin-bottom-20">
				<form:hidden path="" id="negativeConsumption"/>
				<form:hidden path="" id="hiddenCsidn"/>
				<form:hidden path="" id="hiddenCsccn"/>
						<table class="table table-bordered table-condensed table-striped">
						
							 <tr>
								<th width="20"><spring:message code="water.nodues.Folio"/></th>
								<th width="70" colspan="2"><spring:message code="water.ConnectionNo"/></th>
								<th width="100"><spring:message code="water.meterReading.PreviousReading"/></th>
								<th width="100"><spring:message code="water.met.PreviousStatus"/></th>
								<th width="100"><spring:message code="water.meterReading.PreviousGapCode"/></th>
								<th width="100"><spring:message code="water.meterReading.PreviousReadingDate"/></th>
								<th width="100"><spring:message code="water.meterReading.Status"/></th>
									
							</tr>
							<tr>
								
							    <td><form:input path=""
									 type="text" class="form-control disablefield" readonly="true" id="folio"></form:input></td>
									
									<td colspan="2">
									 <div class="input-group mandColorClass">
											 <form:input path=""  id="csccn"
											type="text" class="form-control disablefield" onclick="return viewDetailsFamily()" readonly="true"></form:input>
											<label for="" class="input-group-addon" title="View"><i class="fa fa-eye" aria-hidden="true"></i></label>
										</div>
									</td>
									 
											<td><form:input path="" id="lastMtrRead" class="form-control hasNumber"   maxlength="8" 
											 readonly="true"/></td>
											 
										<td><form:input path="" id="prevMtrStatus" class="form-control" maxlength="8" 
											 readonly="true"/></td>	 
											 
										<td><form:input path="" id="gapCode" class="form-control" maxlength="8" 
								             readonly="true"/></td>	 
							            <td><form:input path="" id="prevDate"
											  class="form-control disablefield" readonly="true"></form:input></td>
											
										<td><form:input path="" id="cutRestoreFlag" class="form-control" maxlength="8" 
											 readonly="true"/></td>	
											 
											
								</tr> 
							
							
							
							 <tr>
							 <th width="100"><spring:message code="water.meterReading.CurrentReading"/></th>
								<th width="100"><spring:message code="water.met.CurrentStatus"/></th>
								<th width="80"><spring:message code="water.meterReading.NumberOfDays"/></th>
								<th width="80"><spring:message code="water.meterReading.Consumption"/></th>
								<th width="80"><spring:message code="water.meterReading.GapCode"/></th>
								<th width="80"><spring:message code="water.meterReading.WaterCharges"/></th>
								<th width="80"><spring:message code="water.meterReading.25/100extraConsumption"/></th>
							<th width="80"><spring:message code="helpdesk.meterreading.billedConsumption" text="Billed Consumption"/></th>
							 
							 </tr>
							
							
							
										<tr>	 
									<td><form:input
											path="" type="text"
											 id="mrdMtrread"
											class="form-control hasNumber" maxlength="8"></form:input></td>
									   
									    <td>
									    <c:set var="baseLookupCode" value="MST" /> 
										<form:select path="" 
											class="form-control"   id="mtrStatus" >
											<form:option value="0">Select</form:option>
											<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
												<form:option value="${lookUp.lookUpId}" >${lookUp.lookUpCode}</form:option>
											</c:forEach>
										</form:select>
										</td>
										
									<td><input	name="" type="text" 
									class="form-control disablefield" readonly="readonly" id="cmrNoOfDays"></input></td>
									
									<td><input	name="" type="text" 
									class="form-control disablefield" readonly="readonly" id="cmrConsumption"></input></td>
									  
							      <td><input	name="" type="text" 
									class="form-control disablefield" readonly="readonly" id="cpdGap"></input></td>
									
									<td>
									<input	name="" type="text" 
									class="form-control disablefield" readonly="readonly" id="waterCharges"></input></td>
									
									<td>
									<input	name="" type="text" 
									class="form-control disablefield" readonly="readonly" id="extraConsumption"></input></td>
										
									<td>
									<input	name="" type="text" 
									class="form-control disablefield" readonly="readonly" id="billedConsumption"></input></td>
							 
								</tr>
								
								<tr>
									<th colspan="2" width="70"><spring:message code="water.met.meterImage" text="Meter<br>Image"/></th>
									<th colspan="2" width="80"><spring:message code="water.met.geoCodes" text="GeoCodes"/></th>
									<th colspan="4" width="100"><spring:message code="permanent.cutoff.remarks" text="Remarks"/></th>
								</tr>

								<tr>
									<td colspan="2">
										<div class="col-sm-4">
											<img id= "filePath" class = "meter_image" onclick="return viewImage()" 
											alt="MeterImage" width="200" height="30">
										</div>
									</td>
										
									<td colspan="2"><input name="" type="text" 
										class="form-control disablefield" readonly="readonly" id="geoCodes"></input></td>

									<td colspan="4"><input name="" type="text" 
										class="form-control disablefield" readonly="readonly" id="remarks"></input></td>
								</tr>
									
								<tr>
								<td colspan="8" class="text-center"><button type="button" class="btn btn-success "
				onclick="factoryLoader('vieAndProceed')" id="proceed"><spring:message code="water.Proceed"/></button>
					<button type="button" class="btn btn-success"
				onclick="factoryLoader('saveDataFamily')" id="saveFAmily"><spring:message code="water.btn.save" text="Save"/></button></td>
								</tr>	
							</table>
						
							
							</div>
							<!-- </td>
							</tr>
							</table> -->
				<!-- </div> -->
				  </c:if>  
			</form:form>
			</c:if>
					
					
	     </div>
					

					<!-- <div class="text-center padding-top-10">
						<button type="button" class="btn btn-success"
							onclick="return saveData(this);">Submit</button>
						<button type="button" class="btn btn-danger"
							onclick="window.location.href='AdminHome.html'">Back</button>
					</div> -->
				
			
		</div>
	</div>
	<!-- End of info box -->
</div>
