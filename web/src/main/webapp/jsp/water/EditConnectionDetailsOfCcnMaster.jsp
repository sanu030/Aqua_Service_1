<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/file-upload.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/water/EditConnectionDetailsOfCcnMaster.js"></script>

<apptags:breadcrumb ></apptags:breadcrumb>
	<div class="content">
		<div class="widget">
			<div class="widget-header">
				<h2><spring:message code="water.connectionEditHeading" text="Connection Master Edit"/></h2>
			 	<%-- <apptags:helpDoc url="NewWaterApproval.html"></apptags:helpDoc> --%>
			</div>
			<div class="widget-content padding">
				<div class="mand-label clearfix">
					<span><spring:message code="water.fieldwith"/> <i class="text-red-1">*</i> <spring:message code="water.ismandtry"/>
					</span>
				</div>
					<input type="hidden" id="oldmeterNonMeter" value="${command.csmrInfo.meterNonMeter}">
				
				<input type="hidden" id="oldmeterNo" value="${command.csmrInfo.meterNo}">
				<input type="hidden" id="oldmmMtrSize" value="${command.csmrInfo.mmMtrSize}">
				<input type="hidden" id="oldmmOwnerShip" value="${command.csmrInfo.mmOwnerShip}">
				<input type="hidden" id="oldmmMake" value="${command.csmrInfo.mmMake}">
			<form:form action="EditConnectionMaster.html"
				class="form-horizontal form" name="EditConnectionMaster" id="EditConnectionMaster">
				
					<jsp:include page="/jsp/tiles/validationerror.jsp" />
				 
				 <div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv"></div>
				 
				 	<div class="form-group">
						<label for="" class="col-sm-2 control-label"><spring:message code="helpdesk.meter.detail.ccn.number" text="CCN Number"/><span class="mand">*</span></label>
						<div class="col-sm-4">
							<form:input name="" class="form-control" type="text" maxlength="10" value="" id="oldCcnNumber" path="csmrInfo.csCcn"/>
						</div>
					</div>
					<div class="form-group"> 		
						    <div class="text-center padding-bottom-10">
				            <button type="button"  id ="searchCcnData"  class="btn btn-info" onclick="viewConnectionDetails(this)"><i class="fa fa-search"></i><spring:message code="water.getConnectionDetails" text="Get CCN Details"/></button>
			           </div>
			          </div>
			         
				 <c:if test="${command.hideFlag ne 'Y'}">
				 	<%-- <div class="table-responsive">
				<table class="table table-bordered">
					<tbody>
						<tr>
							<th>Applicant Name:</th>
							<td>${command.csmrInfo.csName}</td> 
							<th>IDN No.:</th>
							<td>${command.csmrInfo.apmApplicationId}</td>
							<th>Creation Date:</th>
							<td>${command.csmrInfo.createdDate}</td>
						</tr>
						<tr>
							<th>Group Category</th>
							<td>${command.csmrInfo.groupCategoryDesc}</td>
							<th>Purpose Of Main Connection:</th>
							<td>${command.csmrInfo.trmGroupDesc}</td>
							<th>Type Of Connection:</th>
							<td>${command.csmrInfo.ccnCategoryDesc}</td>
						</tr>
						<tr>
							<th>Application For Water Connection At:</th>
							<td colspan="3">${command.csmrInfo.address.csAddressLine1}</td>
							<th>Landmark:</th>
							<td>${command.csmrInfo.address.csAddressLine4}</td>
						</tr>
					</tbody>
				</table>
				</div> --%> 
				
			
				<div  class="form-group">
				 <label class="control-label col-sm-2"><spring:message code="water.Zone"  text="Water Supply Zone"/><span
						class="mand">*</span></label>
							<div class="col-sm-4 ">
								<form:input name="" type="text" class="form-control "
							path="csmrInfo.csCodDwzId1" id="ZONE" maxlength="4" data-rule-required="true"  ></form:input>
							</div>
							
					<label class="col-sm-2 control-label"><spring:message code="water.connectiontype" text="Connection Type" /><span
						class="mand">*</span></label>
						<div class="col-sm-4">
							<c:set var="baseLookupCode" value="WSN" />
									<form:select path="csmrInfo.slumNonSlum" class="form-control mandColorClass" id="slumNonSlum" data-rule-required="true">
												<form:option value="0">	Select </form:option>
												<c:forEach items="${command.getLevelData(baseLookupCode)}"	var="lookUp">
													<form:option value="${lookUp.lookUpId}"	code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
												</c:forEach>
									</form:select>							
						</div>
					</div>  
				 
				<div  class="form-group">
						  
							 <label class="control-label col-sm-2"><spring:message code="water.binder" text="Binder"/><span
						class="mand">*</span></label>
							<div class="col-sm-4 ">
							<form:input name="" type="text" class="form-control hasNumber "  
							path="csmrInfo.csCodDwzId2" id="Binder" data-rule-required="true" maxlength="3"></form:input>
							<%-- <form:select path="csmrInfo.csCodDwzId2" cssClass="form-control chosen-select-no-results"
									 id="binder" data-rule-required="true">
									<form:option value="0">Select</form:option>
									
									 <c:forEach items="${command.findBinderList}" var="lookUp">
										 <form:option value="${lookUp.lookUpId}">${lookUp.lookUpCode}</form:option>
										 </c:forEach>
							</form:select>	 --%>
							</div>
							 <label class="control-label col-sm-2"><spring:message code="water.folio"  text="Folio"/><span
						class="mand">*</span></label>
							<div class="col-sm-4 ">
								<form:input name="" type="text" class="form-control hasNumber "  
							path="csmrInfo.csCodDwzId3" id="folio" data-rule-required="true" maxlength="3"></form:input>
							</div>
					</div>  
				
					<div  class="form-group">
							 <label class="control-label col-sm-2"><spring:message code="water.frequency" text="Frequency"/><span
						class="mand">*</span></label>
							<c:set var="baseLookupCode" value="FEQ" />
										<apptags:lookupField
											items="${command.getLevelData(baseLookupCode)}"
											path="csmrInfo.fqID" cssClass="form-control"
											hasChildLookup="false" hasId="true" showAll="false" 
											selectOptionLabelCode="select" isMandatory="true" />
							
							<label class="control-label col-sm-2"><spring:message code="helpdesk.section.code" text="Section Code"/><span
						class="mand">*</span></label>
							<c:set var="baseLookupCode" value="WSC" />
										<apptags:lookupField
											items="${command.getLevelData(baseLookupCode)}"
											path="csmrInfo.csSecId" cssClass="form-control"
											hasChildLookup="false" hasId="true" showAll="false" 
											selectOptionLabelCode="select" isMandatory="true" />
							
				</div>
				
				<div class="form-group">
				<label class="col-sm-2 control-label" for="waterRe"><spring:message
							code="water.water.requirement" text="Water Requirement"/><span
						class="mand">*</span></label>
					<div class="col-sm-4">
						<%-- <form:input name="" type="text" class="form-control "
							path="csmrInfo.csEsWaterReq"   id="waterRe" ></form:input>--%>
						<fmt:formatNumber var="csEsWaterReq"
										value="${command.csmrInfo.csEsWaterReq}" pattern="#"></fmt:formatNumber>
								<form:input id="waterRe" path="csmrInfo.csEsWaterReq"
										value="${csEsWaterReq}" class="form-control"/>	
					</div>
				
				
					<label class="col-sm-2 control-label" for="cbillingRoadName"><spring:message
							code="helpdesk.c10" text="C10 KL"/></label>
					<div class="col-sm-4">
						<form:input name="" type="text" readonly="true" class="form-control hasNumber"
							path="csmrInfo.csQuotaKl" id="csQuotaKl" ></form:input>
					</div>
					
				</div>
				
				<div class="form-group">
					<label class="col-sm-2 control-label" for="cbillingRoadName"><spring:message
							code="water.physConn.dt" text="Physical Connection Date"/></label>
					<div class="col-sm-4">
					
					    <div class="input-group">
								<form:input name="" type="text" class="form-control datepicker"
						            	path="csmrInfo.connectionDate" id="csDAte" readonly="true" />
								<label class="input-group-addon" for="fromdate"><i
									class="fa fa-calendar"></i><span class="hide">Date</span></label>
							</div>
					
						 
					</div>
					
					<label class="col-sm-2 control-label" for="cbillingRoadName"><spring:message
							code="helpdesk.discharge.capacity" text="Discharge Capacity"/></label>
					<div class="col-sm-4">
						<%-- <form:input name="" type="text" class="form-control"
							path="csmrInfo.csDisCap" id="disCap"></form:input>--%>
						<fmt:formatNumber var="csDisCap"
										value="${command.csmrInfo.csDisCap}" pattern="#"></fmt:formatNumber>
							<form:input id="disCap" path="csmrInfo.csDisCap" value="${csDisCap}"
													class="form-control"/>	
					</div>
				</div>
				
			 	<div class="form-group">
		 
					<label class="col-sm-2 control-label" for="cbillingRoadName"><spring:message
							code="helpdesk.link.ccn.number" text="Link CCN Number"/></label>
					<div class="col-sm-4">
						<form:input name="" type="text" class="form-control"
							path="csmrInfo.csLink" id="ccnNUmberLink" readonly="true"  ></form:input>
					</div>
					
					<label class="col-sm-2 control-label" for=""><spring:message
							code="water.ccnStatusType" text="CCN Status Type"/></label>
							<c:set var="baseLookupCode" value="CST" /> 
							<apptags:lookupField items="${command.getLevelData(baseLookupCode)}" path="ccnStatus" cssClass="form-control" hasChildLookup="false" hasId="true" showAll="false"
										selectOptionLabelCode="select" isMandatory="true" changeHandler="changeCCNStatus();"
									/>
								<%-- <div class="col-sm-4">
							
										<form:select path="ccnStatus" onchange="changeCCNStatus();"
											class="form-control"   id="ccnStatus" >
											<form:option value="0">Select</form:option>
											<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
												<form:option value="${lookUp.lookUpCode}" >${lookUp.lookUpDesc}</form:option>
											</c:forEach>
										</form:select>
					 </div> --%>
							<%-- <c:set var="baseLookupCode" value="CST" />
										<apptags:lookupField
											items="${command.getLevelData(baseLookupCode)}"
											path="" cssClass="form-control"
											hasChildLookup="false" hasId="true" showAll="false" 
											selectOptionLabelCode="select" isMandatory="true" changeHandler="changeCCNStatus();" /> --%>
					 
							
		</div>
			<div class="form-group">
			<label class="col-sm-2 control-label" for="cbillingRoadName"><spring:message
							code="helpdesk.ccn.status" text="CCN Status"/></label>
					<div class="col-sm-4">
						<form:input name="" type="text" class="form-control"
							path="csmrInfo.csCcnStatus" maxlength="4" id="csCcnStatus" ></form:input>
					</div>	
					
					
					<label class="col-sm-2 control-label"
						for="cbillingPinCode"><spring:message
							code="water.NoOfFlate" text="No of flats"/></label>
					<div class="col-sm-4">
						<form:input name="" type="text"
							class="form-control hideElement hasNumber" maxlength="6" path="csmrInfo.noOfFlats"
							id="noOfFlats"></form:input>
					</div>
			 	</div>
			 	
			                 	<div class="form-group">
									 		<label class="col-sm-2 control-label required-control"
											for="csCcnsize"><spring:message
												code="water.ConnectionSize" /></label>

										<c:set var="baseLookupCode" value="CSZ" />
										<apptags:lookupField
											items="${command.getLevelData(baseLookupCode)}"
											path="csmrInfo.csCcnSize" cssClass="form-control changeParameterClass"
											hasChildLookup="false" hasId="true" showAll="false"
											selectOptionLabelCode="select" isMandatory="true" changeHandler="ccnSizeOrmeterSizeValidation();"/>
											
						<apptags:lookupFieldSet baseLookupCode="CCG" hasId="true"
											showOnlyLabel="false" pathPrefix="csmrInfo.csCcnCategory"
											isMandatory="true" hasLookupAlphaNumericSort="true"
											hasSubLookupAlphaNumericSort="true"  cssClass="form-control changeParameterClass"    />
											</div>
			 	
			           	<div class="form-group ">
										<apptags:lookupFieldSet baseLookupCode="TRF" hasId="true"
											showOnlyLabel="false" pathPrefix="csmrInfo.csTrmGroup"
											isMandatory="true" hasLookupAlphaNumericSort="true"
											hasSubLookupAlphaNumericSort="true" cssClass="form-control changeParameterClass"/>
											
											
											<label class="col-sm-2 control-label required-control"
											for="csCcnsize"><spring:message
												code="TbWtCsmrInfoDTO.groupCategory" text="Group Category"/></label>

										<c:set var="baseLookupCode" value="WGC" />
										<apptags:lookupField
											items="${command.getLevelData(baseLookupCode)}"
											path="csmrInfo.groupCategory" cssClass="form-control changeParameterClass"
											hasChildLookup="false" hasId="true" showAll="false"
											selectOptionLabelCode="select" isMandatory="true" changeHandler="callBRMSForRateGroup();"/>
											
									</div>
									
				<div class="form-group">
					<label class="col-sm-2 control-label"
						for="cbillingPinCode"><spring:message
							code="water.chargesRule" text="Water Charges Rule"/></label>
					<c:set var="baseLookupCode" value="WCR" />
										<apptags:lookupField
											items="${command.getLevelData(baseLookupCode)}"
											path="csmrInfo.rule" cssClass="form-control chosen-select-no-results"
											hasChildLookup="false" hasId="true" showAll="false" 
											selectOptionLabelCode="select" isMandatory="true" changeHandler="callBRMSForRateGroup();"/>
				<label class="col-sm-2 control-label"
						for="cbillingPinCode"><spring:message
							code="water.Seasonal.Activity" text="Seasonal Activity"/></label>
				
					<div class="col-sm-4">
						<form:input name="" type="text" class="form-control "
							path="csmrInfo.seasonalActivity" id="seasonalActivity" readonly="true"></form:input>
					</div>	
				
				</div>
				
			
			<div class="form-group">
					<label class="col-sm-2 control-label" for="cbillingRoadName"><spring:message
							code="water.group.code" text="Group Code"/></label>
					<div class="col-sm-4">
						<form:input name="" type="text" class="form-control "
							path="csmrInfo.groupCode" id="groupCode" readonly="true"></form:input>
					</div>	
					
					<label class="col-sm-2 control-label" for="cbillingRoadName"><spring:message
							code="helpdesk.family.rate.code" text="Rate Code"/></label>
					<div class="col-sm-4">
						<form:input name="" type="text" class="form-control "
							path="csmrInfo.csRateCode" id="rateCode" readonly="true"></form:input>
					</div>	
							
			</div>	
			
			<div class="form-group">
					<label class="col-sm-2 control-label" for="cbillingRoadName"><spring:message
							code="water.meterNonmeter" text="Meter/Non Meter"/></label>
					<div class="col-sm-4">
						<form:input name="" type="text" class="form-control "
							path="csmrInfo.meterNonMeter" id="meterNonMeter" readonly="true"></form:input>
					</div>	
					
					<label class="col-sm-2 control-label" for="cbillingRoadName"><spring:message
							code="helpdesk.ccn.billingRule" text="Billing Rule"/></label>
					<div class="col-sm-4">
						<form:input name="" type="text" class="form-control"
							path="csmrInfo.billingRule" id="billingRule" readonly="true"></form:input>
					</div>	
							
			</div>	
			
			<div class="form-group">
					<label class="col-sm-2 control-label" for="cbillingRoadName"><spring:message
							code="water.sewrageChargesAllow" text="Sewerage Charges Allowed"/></label>
					<div class="col-sm-4">
						<form:input name="" type="text" class="form-control "
							path="csmrInfo.sewerageChrAlwd" id="sewerageChrAlwd" readonly="true"></form:input>
					</div>	
					
					<label class="col-sm-2 control-label" for="cbillingRoadName"><spring:message
							code="water.fifo" text="FIFO"/></label>
					<div class="col-sm-4">
						<form:input name="" type="text" class="form-control"
							path="csmrInfo.fifo" id="fifo" readonly="true"></form:input>
					</div>	
			</div>	
			
			
			
			<div class="form-group">
					<label class="col-sm-2 control-label"
						for="cbillingPinCode"><spring:message
							code="helpdesk.meter.number" text="Meter Number"/></label>
							<div class="col-sm-4 ">
							<form:input name="" type="text" class="form-control"
							path="csmrInfo.meterNo" id="meterNo" readonly="true"></form:input>
					</div>
					
					<c:if test="${command.csmrInfo.mmOwnerShip eq 'P'}">
						<div class="form-group">
							<label class="col-sm-2 control-label "><spring:message code="" text="Meter Manufacturing Year"></spring:message></label>
							<div class="col-sm-4">
								<form:input path="csmrInfo.manufacturingYear" type="text" class="form-control" id="mmYear" disabled="true"></form:input>
							</div>
						</div>
					</c:if>
				</div>
				 
				<div class="form-group">
					<label class="col-sm-2 control-label" for="MeterOwnership"><spring:message
							code="helpdesk.meter.ownership" text="Meter Ownership"/></label>
					<div class="col-sm-4">
						<form:input name="" type="text" class="form-control"
							path="csmrInfo.mmOwnerShip" readonly="true" id="meterOwnerShip"></form:input>
					</div>
					<label class="col-sm-2 control-label"
						for="Metermake"><spring:message
							code="water.meter.make" text="Meter Make"/></label>
							<div class="col-sm-4 ">
							<form:input name="" type="text" class="form-control"
							path="csmrInfo.mmMake" readonly="true" id="meterMake"></form:input>
					</div>
				</div>
				<div class="form-group">
					<label class="col-sm-2 control-label" for="MeterOwnership"><spring:message
							code="water.meter.cutOffMeterIntialReading" text="Meter Initial Reading"/></label>
					<div class="col-sm-4">
						<form:input name="" type="text" class="form-control"
							path="csmrInfo.initialReading" readonly="true" id="initilaReading"></form:input>
					</div>
					<label class="col-sm-2 control-label"
						for="Metermake"><spring:message
							code="water.meter.cutOffMeterMaxReading" text="Meter Max Reading"/></label>
							<div class="col-sm-4 ">
							<form:input name="" type="text" class="form-control"
							path="csmrInfo.actualReading" readonly="true" id="maxReading" onblur="validateMaxReading()"></form:input>
					</div>
				</div>
				
				<div class="form-group">
					<label class="col-sm-2 control-label" for="cbillingRoadName"><spring:message
							code="water.meter.size" text="Meter Size"/></label>
					<div class="col-sm-4">
						<form:input name="" type="text" class="form-control"
							path="csmrInfo.mmMtrSize" id="meterSize" readonly="true"></form:input>
					</div>
					<label class="col-sm-2 control-label"
						for="cbillingPinCode"><spring:message
							code="helpdesk.actual.meter.size" text="Actual Meter Size"/></label>
					<c:set var="baseLookupCode" value="MSZ" />
										<apptags:lookupField
											items="${command.getLevelData(baseLookupCode)}"
											path="csmrInfo.csMeterSize" cssClass="form-control"
											hasChildLookup="false" hasId="true" showAll="false" 
											selectOptionLabelCode="select" isMandatory="true" changeHandler="actualMeterSize();" />
				</div>
			
	 
			
			<div class="form-group" id="fromtoperiod">  
						<label class="col-sm-2 control-label"><spring:message
								code="helpdesk.ccn.subsidyFromDate" text="Subsidy From Date"/></label>
						<div class="col-sm-4">
							<div class="input-group">
								<form:input  class="form-control datepicker "
									id="fromdate" path="csmrInfo.csFromDt" readonly="true" />
								<label class="input-group-addon" for="fromdate"><i
									class="fa fa-calendar"></i><span class="hide">Date</span></label>
							</div>
						</div>
						<label class="col-sm-2 control-label"><spring:message
								code="helpdesk.ccn.subsidyToDate" text="Subsidy To Date"/></label>
						<div class="col-sm-4">
							<div class="input-group">
								<form:input  class="form-control datepicker"
									id="todate" path="csmrInfo.csToDt" readonly="true" />
								<label class="input-group-addon" for="todate"><i
									class="fa fa-calendar"></i><span class="hide">Date</span></label>
							</div>
						</div>
			 	</div> 
			 	<!--defect:-#34058  Start-GST Number Added By Manish Chaurasiya  -->
			 	<div class="form-group">
					<apptags:input labelCode="GST Number" path="csmrInfo.csGstNo" maxlegnth="15"></apptags:input>
					<label class="col-sm-2 control-label" for=""><spring:message code="water.fileNo" text="File No." /></label>
						<div class="col-sm-4">
							<form:input name="" type="text" class="form-control" path="csmrInfo.csCaseN" id="csCaseN"></form:input>
						</div>
					</div>
				<!--defect:-#34058  End-->
					
		 
					
		<div class="text-center">	
	<form:button type="button" class="btn btn-blue-2" onclick="saveOrUpdateMaster(this)" id="submitBtn"><spring:message code="water.btn.submit"/></form:button>
			<input type="button" class="btn btn-danger"
							onclick="window.location.href='AdminHome.html'"
							value="<spring:message code="water.btn.cancel"/>" />
			</div>	
				
			</c:if>	
			</form:form>
		</div>
		</div>
		</div>
				