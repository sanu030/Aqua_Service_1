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
<script type="text/javascript" src="js/water/waterDataEntry.js"></script>
<apptags:breadcrumb ></apptags:breadcrumb>
	<div class="content">
		<div class="widget">
			<div class="widget-header">
				<h2>Water Data Entry</h2>
				<div class="additional-btn">
					<apptags:helpDoc url="WaterDataEntrySuite.html"></apptags:helpDoc>
				</div>
			</div>
			<div class="widget-content padding">
				<div class="mand-label clearfix">
					<span><spring:message code="water.fieldwith"/> <i class="text-red-1">*</i> <spring:message code="water.ismandtry"/>
					</span>
				</div>
				<form:form action="WaterDataEntrySuite.html"
					class="form-horizontal form" name="waterDataEntry"
					id="waterDataEntry">
					<jsp:include page="/jsp/tiles/validationerror.jsp" />
				<div class="panel-group accordion-toggle margin-bottom-0"
					id="accordion_single_collapse">
					
					
					
							
				
			<div class="panel panel-default">
							<div class="panel-heading">
								<h4 id="consumerDiv" class="panel-title">
									<a data-toggle="collapse" class="collapsed"
										data-parent="#accordion_single_collapse"
										href="#waterconsumerdetails"> <spring:message
											code="water.consumer.details" />
									</a>
								</h4>
							</div>
							
			<div class="form-group">
						<label class="col-sm-2 control-label required-control"><spring:message code="water.oldCCn" />
								</label>
								<div class="col-sm-4">
							<form:input type="text" class="form-control mandColorClass"
									id="csOldccn" path="csmrInfo.csOldccn" />	
						</div>
					
					
						<label class="col-sm-2 control-label required-control"><spring:message code="water.typeOfApplication"/>
								</label>
								<div class="col-sm-4">
							<form:select path="csmrInfo.typeOfApplication"
								class="form-control changeParameterClass" id="typeOfApplication" data-rule-required="true">
								<form:option value="P">
									<spring:message code="water.perm" />
								</form:option>
								<form:option value="T">
									<spring:message code="water.temp" />
								</form:option>
							</form:select>
						</div>
						</div>
					
					<div class="form-group" id="fromtoperiod">

						<label class="col-sm-2 control-label required-control"><spring:message
								code="water.fromPeriod" /></label>
						<div class="col-sm-4">
							<div class="input-group">
								<form:input type="text" class="form-control datepicker mandColorClass hideElement"
									id="fromdate" path="csmrInfo.fromDate" />
								<label class="input-group-addon" for="fromdate"><i
									class="fa fa-calendar"></i><span class="hide">Date</span></label>
							</div>

          
						</div>

						<label class="col-sm-2 control-label required-control"><spring:message
								code="water.toPeriod" /></label>

						<div class="col-sm-4">
							<div class="input-group">
								<form:input type="text" class="form-control datepicker mandColorClass hideElement"
									id="todate" path="csmrInfo.toDate" />
								<label class="input-group-addon" for="todate"><i
									class="fa fa-calendar"></i><span class="hide">Date</span></label>
							</div>
						</div>
					</div>	
					
		<div class="form-group">
		<label class="col-sm-2 control-label required-control" for="applicantTitle"><spring:message code="applicantinfo.label.title"/></label>
		<c:set var="baseLookupCode" value="TTL" />
		<apptags:lookupField items="${command.getLevelData(baseLookupCode)}"
			path="csmrInfo.csOtitle" cssClass="form-control"
			hasChildLookup="false" hasId="true" showAll="false" disabled="${disabled}"
			selectOptionLabelCode="applicantinfo.label.select"  isMandatory="true" />
		<label class="col-sm-2 control-label required-control" for="firstName"><spring:message code="applicantinfo.label.firstname"/></label>
		<div class="col-sm-4">
			<form:input name="" type="text" class="form-control" readonly="${disabled}"
				path="csmrInfo.csOname" id="firstName" data-rule-required="true"></form:input>
		</div>
	</div>
	<div class="form-group">
		<label class="col-sm-2 control-label" for="middleName"><spring:message code="applicantinfo.label.middlename"/></label>
		<div class="col-sm-4">
			<form:input name="" type="text" class="form-control" readonly="${disabled}"
				path="csmrInfo.csOmname" id="middleName"></form:input>
		</div>
		<label class="col-sm-2 control-label required-control" for="lastName"><spring:message code="applicantinfo.label.lastname"/></label>
		<div class="col-sm-4">
			<form:input name="" type="text" class="form-control" readonly="${disabled}"
				path="csmrInfo.csOlname" id="lastName" data-rule-required="true"></form:input>
		</div>
	</div>			
					
								
											
		<div class="form-group">
		<label class="col-sm-2 control-label required-control"><spring:message code="applicantinfo.label.isabovepovertyline"/></label>
		<div class="col-sm-4">
			<form:select cssClass="form-control" id="povertyLineId" path="csmrInfo.bplFlag" data-rule-required="true">
				<form:option value="" ><spring:message code="applicantinfo.label.select"/></form:option>
				<form:option value="Y"><spring:message code="applicantinfo.label.yes"/></form:option>
				<form:option value="N"><spring:message code="applicantinfo.label.no"/></form:option>
			</form:select>
		</div>
		
		<div  id="bpldiv">
		<label class="col-sm-2 control-label required-control"><spring:message code="applicantinfo.label.bplno"/></label>
		<div class="col-sm-4">

			<form:input name="" type="text" class="form-control required-control"
				path="csmrInfo.bplNo" id="bplNo" maxlength="16" />

		</div>
	</div>
	</div>
	<div class="form-group">
		<apptags:lookupFieldSet baseLookupCode="WWZ" hasId="true"
			showOnlyLabel="false" pathPrefix="csmrInfo.codDwzid"
			isMandatory="true" hasLookupAlphaNumericSort="true"
			hasSubLookupAlphaNumericSort="true"
			cssClass="form-control  required-control"/>
	</div>

	
	
	
	<div class="form-group">
		<label class="col-sm-2 control-label"><spring:message code="applicantinfo.label.email"/></label>
		<div class="col-sm-4">
			<form:input name="" type="text" class="form-control"
				path="csmrInfo.csEmail" id="emailId"></form:input>
		</div>
		<label class="col-sm-2 control-label required-control"><spring:message code="applicantinfo.label.mobile"/></label>
		<div class="col-sm-4">
			<form:input name="" type="text" class="form-control hasMobileNo"
				maxlength="10" path="csmrInfo.csContactno" id="mobileNo" data-rule-required="true"></form:input>
		</div>
		
	</div>
								
	<div class="form-group">
		<label class="col-sm-2 control-label"><spring:message code="water.propNO" /></label>
		<div class="col-sm-4">
			<form:input name="" type="text" class="form-control"
				path="newConnectionDto.propertyNo" id="propertyNo"></form:input>
		</div>
		<label class="col-sm-2 control-label "><spring:message code="water.link.ccnNo" /></label>
		<div class="col-sm-4">
			<form:input name="" type="text" class="form-control"
				maxlength="10" path="csmrInfo.linkDetails[0].lcOldccn"  data-rule-required="true"></form:input>
		</div>
		
	</div>
	
	<div class="form-group">
											<label class="col-sm-2 control-label" for="billingFlatNo"><spring:message
													code="water.flatOrbuildingNo" /></label>
											<div class="col-sm-4">
												<form:input type="text" class="form-control hideElement"
													path="newConnectionDto.flatBuildingNo" id="billingFlatNo"></form:input>
											</div>
											<label class="col-sm-2 control-label"
												for="billingBuildingName"><spring:message
													code="water.buildingName" /></label>
											<div class="col-sm-4">
												<form:input type="text" class="form-control hideElement"
													path="newConnectionDto.bldgName" id="billingBuildingName"></form:input>
											</div>
										</div>
										<div class="form-group">
											<label class="col-sm-2 control-label" for="billingRoadName"><spring:message
													code="water.roadName" /></label>
											<div class="col-sm-4">
												<form:input name="" type="text" class="form-control hideElement"
													path="newConnectionDto.roadName" id="billingRoadName"></form:input>
											</div>
											<label class="col-sm-2 control-label required-control"
												for="billingAreaName"><spring:message
													code="water.areaName" /></label>
											<div class="col-sm-4">
												<form:input name="" type="text" class="form-control hideElement"
													path="newConnectionDto.areaName" id="billingAreaName"></form:input>
											</div>
										</div>


										<div class="form-group">
											<label class="col-sm-2 control-label required-control"
												for="billingCityName"><spring:message
													code="applicantinfo.label.villtowncity" /></label>
											<div class="col-sm-4">
												<form:input name="" type="text" class="form-control hideElement"
													path="newConnectionDto.cityName" id="billingCityName"></form:input>
											</div>
											<label class="col-sm-2 control-label required-control"
												for="billingPinCode"><spring:message
													code="water.pincode" /></label>
											<div class="col-sm-4">
												<form:input name="" type="text"
													class="form-control hasNumber hideElement" path="csmrInfo.opincode"
													id="billingPinCode" maxlength="6"></form:input>
											</div>

										</div>
							
</div>
						
					
					
					
					
					
					
					
				
					<div class="panel panel-default">
							<div class="panel-heading">
								<h4 class="panel-title">
									<a data-toggle="collapse" class="collapsed"
										data-parent="#accordion_single_collapse"
										href="#BillingDetails"> <spring:message
											code="water.owner.details.buldingadd" />
									</a>
								</h4>
							</div>
								
								
								
								<form:hidden path="" id="hiddenBillingSame"/>
										
								
									<div class="form-group">
										<div class="col-sm-6">
											<label class="checkbox-inline" for="billing"> <form:checkbox
													path="newConnectionDto.isBillingAddressSame" value="Billing"
													id="billing" /> <spring:message code="water.isBillingSame" />
											</label>
										</div>
									</div>
									<div id="hideBillingDetails">
										<div class="form-group">
											<label class="col-sm-2 control-label" for="billingFlatNo"><spring:message
													code="water.flatOrbuildingNo" /></label>
											<div class="col-sm-4">
												<form:input type="text" class="form-control hideElement"
													path="csmrInfo.csBlanear" id="billingFlatNo"></form:input>
											</div>
											<label class="col-sm-2 control-label"
												for="billingBuildingName"><spring:message
													code="water.buildingName" /></label>
											<div class="col-sm-4">
												<form:input type="text" class="form-control hideElement"
													path="csmrInfo.csBbldplt" id="billingBuildingName"></form:input>
											</div>
										</div>
										<div class="form-group">
											<label class="col-sm-2 control-label" for="billingRoadName"><spring:message
													code="water.roadName" /></label>
											<div class="col-sm-4">
												<form:input name="" type="text" class="form-control hideElement"
													path="csmrInfo.csBrdcross" id="billingRoadName"></form:input>
											</div>
											<label class="col-sm-2 control-label required-control"
												for="billingAreaName"><spring:message
													code="water.areaName" /></label>
											<div class="col-sm-4">
												<form:input name="" type="text" class="form-control hideElement"
													path="csmrInfo.csBadd" id="billingAreaName"></form:input>
											</div>
										</div>


										<div class="form-group">
											<label class="col-sm-2 control-label required-control"
												for="billingCityName"><spring:message
													code="applicantinfo.label.villtowncity" /></label>
											<div class="col-sm-4">
												<form:input name="" type="text" class="form-control hideElement"
													path="csmrInfo.csBcityName" id="billingCityName"></form:input>
											</div>
											<label class="col-sm-2 control-label required-control"
												for="billingPinCode"><spring:message
													code="water.pincode" /></label>
											<div class="col-sm-4">
												<form:input name="" type="text"
													class="form-control hasNumber hideElement" path="csmrInfo.bpincode"
													id="billingPinCode" maxlength="6"></form:input>
											</div>

										</div>
									</div>
						</div>
					
					
				
		
						
		<div class="panel panel-default">
							<div class="panel-heading">
								<h4 class="panel-title">
									<a data-toggle="collapse" class="collapsed"
										data-parent="#accordion_single_collapse"
										href="#waterconnectiondetails"> <spring:message
											code="water.connectiondetails" />
									</a>
								</h4>
							</div>
				
				
				<div class="form-group">
										<label class="col-sm-2 control-label" id="" for="csSewerageId"><spring:message
												code="sewerage.NO" /></label>
										<div class="col-sm-4">
											<form:input name="" type="text"
												class="form-control" path="csmrInfo.csSewerageId"
												id="csSewerageId"></form:input>
										</div>
										<label class="col-sm-2 control-label required-control" id="" for="csReason"><spring:message
												code="con.reason" /></label>
										<div class="col-sm-4">
											<form:input name="" type="text"
												class="form-control  " path="csmrInfo.csReason"
												id="csReason"></form:input>
										</div>
					</div>
					<div class="form-group">
				
				
				<apptags:select cssClass="chosen-select-no-results" labelCode="property.location" items="${command.location}" path="csmrInfo.loccationId" isMandatory="true" isLookUpItem="true" selectOptionLabelCode="Select Location">
				</apptags:select>
				
				
										<%-- <label class="col-sm-2 control-label" id="" for="csServiceCharge"><spring:message
												code="water.service.charge" /></label>
										<div class="col-sm-4">
											<form:input name="" type="text"
												class="form-control" path="csmrInfo.csServiceCharge"
												id="csServiceCharge"></form:input>
										</div> --%>
									<label class="label-control col-sm-2 required-control"><spring:message code="con.physical.date" /></label>
					<div class="col-sm-4">
					 <form:input path="csmrInfo.pcDate" cssClass="datepicker cal form-control"  id="pcDate" />
					 
					 </div>		
					</div>	
					
			<%-- 			
			<div class="form-group">
										<label class="col-sm-2 control-label" id="" for="waterRequirement"><spring:message
												code="water.requirement" /></label>
										<div class="col-sm-4">
											<form:input name="" type="text"
												class="form-control" path="csmrInfo.waterRequirement"
												id="waterRequirement"></form:input>
										</div>
										<label class="col-sm-2 control-label" id="" for="dischargeCapacity"><spring:message
												code="discharge.capacity"/></label>
										<div class="col-sm-4">
											<form:input name="" type="text"
												class="form-control" path="csmrInfo.dischargeCapacity"
												id="dischargeCapacity"></form:input>
										</div>
					</div>		 --%>	
					
					
			
						
									<div class="form-group">

										<apptags:lookupFieldSet baseLookupCode="CCG" hasId="true"
											showOnlyLabel="false" pathPrefix="csmrInfo.csCcncategory"
											isMandatory="true" hasLookupAlphaNumericSort="true"
											hasSubLookupAlphaNumericSort="true" cssClass="form-control changeParameterClass" />
												<div id='frmNewWaterForm_csmrInfo.csCcncategory_errorloc' class="error_strings"></div>

									</div>
									<div class="form-group">
										<label class="col-sm-2 control-label" id="" for="noOfPersons"><spring:message
												code="water.noOfFamily" /></label>
										<div class="col-sm-4">
											<form:input name="" type="text"
												class="form-control hasNumber changeParameter" path="csmrInfo.noOfFamilies"
												id="noOfPerson"></form:input>
										</div>
										<label class="col-sm-2 control-label" id="" for="noOfPerson"><spring:message
												code="water.noOfUser" /></label>
										<div class="col-sm-4">
											<form:input name="" type="text"
												class="form-control hasNumber changeParameter" path="csmrInfo.csNoofusers"
												id="noOfPerson"></form:input>
										</div>
									</div>
									<div class="form-group ">

										<apptags:lookupFieldSet baseLookupCode="TRF" hasId="true"
											showOnlyLabel="false" pathPrefix="csmrInfo.trmGroup"
											isMandatory="true" hasLookupAlphaNumericSort="true"
											hasSubLookupAlphaNumericSort="true" cssClass="form-control changeParameterClass" />

									</div>
									<div class="form-group">

										<label class="col-sm-2 control-label required-control"
											for="csCcnsize"><spring:message
												code="water.ConnectionSize" /></label>

										<c:set var="baseLookupCode" value="CSZ" />
										<apptags:lookupField
											items="${command.getLevelData(baseLookupCode)}"
											path="csmrInfo.csCcnsize" cssClass="form-control changeParameterClass"
											hasChildLookup="false" hasId="true" showAll="false"
											selectOptionLabelCode="select" isMandatory="true" />
										<label class="col-sm-2 control-label " for="newnoOfTaps"><spring:message
												code="water.NoofTaps" /></label>
										<div class="col-sm-4">
											<form:input type="text" class="form-control hasNumber changeParameter"
												path="csmrInfo.csNooftaps" id="newnoOfTaps"></form:input>
										</div>
									</div>	
									
							<div class="form-group">
									<label class="control-label col-sm-2 required-control"><spring:message code="MeterReadingDTO.meterType"/></label>
									<div>
										<c:set var="baseLookupCode" value="WMN" />
										<apptags:lookupField
											items="${command.getLevelData(baseLookupCode)}"
											path="csmrInfo.csMeteredccn" cssClass="form-control"
											hasChildLookup="false" hasId="true" showAll="false"
											selectOptionLabelCode="eip.select" isMandatory="true" changeHandler="meterDetail()"/>
									</div>
									
									<label class="control-label col-sm-2 required-control"><spring:message code="con.status" /></label>
									<div>
										<c:set var="baseLookupCode" value="CNS" />
										<apptags:lookupField
											items="${command.getLevelData(baseLookupCode)}"
											path="csmrInfo.csCcnstatus" cssClass="form-control"
											hasChildLookup="false" hasId="true" showAll="false"
											selectOptionLabelCode="eip.select" isMandatory="true" />
									</div>
									

								</div>		
									
							
			</div>
			
		<div class="panel panel-default" id="meterDetails">
							<div class="panel-heading">
								<h4 class="panel-title">
									<a data-toggle="collapse" class="collapsed"
										data-parent="#accordion_single_collapse"
										href="#waterconnectiondetails"> <spring:message
											code="" text="Existing Meter Details"/>
									</a>
								</h4>
							</div>	
			<div class="form-group">
				<label class="label-control col-sm-2"><spring:message code="water.meterDet.mtrMake"/></label>
					<div class="col-sm-4">
					
					 <form:input path="meterData.meterMake" cssClass="form-control hasCharacter" maxlength="39" />
					 </div>
					<label class="label-control col-sm-2 required-control"><spring:message code="water.meterDet.metNo"/></label>
					<div class="col-sm-4">
						<form:input path="meterData.meterNumber" cssClass="form-control mandClassColor hasNumber " maxLength="19" />
						
					</div>
					
				</div>
			
				
				<div class="form-group">
				
					<label class="label-control col-sm-2 required-control"><spring:message code="water.meterDet.initalmtrRead"/></label>
					<div class="col-sm-4">
						<form:input path="meterData.initialMeterReading" cssClass="form-control mandClassColor hasNumber" maxLength="7" />
						
					</div>
					
					<label class="label-control col-sm-2 required-control"><spring:message code="water.meterDet.mtrMaxRead"/></label>
					<div class="col-sm-4">
						 <form:input path="meterData.meterMaxReading" cssClass="form-control hasNumber"  maxLength="7" />
					</div>
				</div>
				
				
				<div class="form-group">
				
					<label class="label-control col-sm-2"><spring:message code="water.meterDet.mtrCost"/></label>
					<div class="col-sm-4">
						 <form:input path="meterData.meterCost" cssClass="form-control hasNumber" maxLength="10" />
					 </div>
				
					
				<label class="label-control col-sm-2 required-control"><spring:message code="water.meterDet.ownerShip"/></label>
				<c:set var="baseLookupCode" value="WMO" />
				<apptags:lookupField
					items="${command.getLevelData(baseLookupCode)}"
					path="meterData.meterOwnerShip" cssClass="form-control"
					hasChildLookup="false" hasId="true" showAll="false"
					selectOptionLabelCode="select" isMandatory="true" />
				
				
				</div>
				
				<div class="form-group">
				
				
				<label class="label-control col-sm-2 required-control"><spring:message code="water.meterDet.instlDt"/></label>
					<div class="col-sm-4">
					 <form:input path="meterData.meterInstallationDate" cssClass="datepicker cal form-control"  id="" />
					 
					 </div>
				
				
				
				</div>
			
			</div>
			
			
			
						
						
						<div class="text-center" id="saveData">
						<button type="button" class="btn btn-success"
							onclick="saveWaterDataEntry(this)" id="submit">
							<spring:message code="water.btn.proceed" />
						</button>
						
						<input type="button" class="btn btn-danger"
							onclick="window.location.href='AdminHome.html'"
							value="<spring:message code="water.btn.cancel"/>" />
					</div>	
					
						
				
					
					</div>
				</form:form>
			</div>
		</div>
</div>				