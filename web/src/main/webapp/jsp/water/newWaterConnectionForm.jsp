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
<script type="text/javascript" src="js/water/newWaterConnectionForm.js"></script>
<script type="text/javascript" src="js/water/newWaterDetails.js"></script>
<script type="text/javascript">
	$(document).ready(function() {

		if($('#hiddenConsumerSame').val()=="Y")
		{
		$("#isConsumer").attr("checked",true);
		}
		else
			{
			$("#isConsumer").attr("checked",false);
			}

		 
	 	 var chkConsumer = $('#isConsumer').is(':checked');
		 if(chkConsumer)
			 {
		
			 $("#hideConsumerDetails").hide();
			 $("#cbillingAreaName").data('rule-required',false);
				$("#cbillingPinCode").data('rule-required',false);

				$("#csName").data('rule-required',false);
				$("#csLname").data('rule-required',false);
				$("#csTitle").data('rule-required',false);
				
			 }
		 else
			 {
			
			 $("#hideConsumerDetails").show();
			 $("#cbillingAreaName").data('rule-required',true);
			 $("#cbillingPinCode").data('rule-required',true);

				$("#csName").data('rule-required',true);
				$("#csLname").data('rule-required',true);
				$("#csTitle").data('rule-required',true);
			 }
		 

		
		if($('#hiddenBillingSame').val()=="Y")
		{
		$("#billing").attr("checked",true);
		}
		else
			{
			$("#billing").attr("checked",false);
			}
		 var chkBilling = $('#billing').is(':checked');
		 if(chkBilling)
			 {
		
			 $("#hideBillingDetails").hide();
			 $("#billingAreaName").data('rule-required',false);
				$("#billingPinCode").data('rule-required',false);
				
			 }
		 else
			 {
			
			 $("#hideBillingDetails").show();
			 $("#billingAreaName").data('rule-required',true);
			 $("#billingPinCode").data('rule-required',true);
			 }
						
					
						$("#addConnection").click(function(){
							 var checked = $('#ExistingConnection').is(':checked');
							 if(checked){
								 var count=cntConnection-1;
									if($('#consumerNo'+count).val()!='')
								{
								 var row= 
									    '<td><input type="text" class="form-control" name="csmrInfo.linkDetails['+cntConnection+'].lcOldccn" id="consumerNo'+cntConnection+'"></input></td>'+
									    '<td>  <c:set var="baseLookupCode" value="CSZ" />'
										+ '<select name="csmrInfo.linkDetails['+cntConnection+'].lcOldccnsize" id="noOfTaps'+cntConnection+'" class="form-control">'
										+ '<option value="0">'
										+ "Select Connection Size"
										+ '</option>'
										+ '	<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">'
										+ '		<option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}" >${lookUp.lookUpDesc}</option> '
										+ '</c:forEach>'
										+ '</select></td>'+
									   '<td><input  type="text" class="form-control" name="csmrInfo.linkDetails['+cntConnection+'].lcOldtaps"  id="noOfTaps'+cntConnection+'"></input></td>';
								  $('#tbl2 tr').last().after('<tr id="row'+cntConnection+'" class="appendableClass">'+row+'<td><a data-toggle="tooltip" data-placement="top" title="" class="btn btn-danger btn-sm" data-original-title="Delete Connection" id="deleteConnection" onclick="removeConnection('+cntConnection+')"><i class="fa fa-trash"></i></a></td></tr>');
									cntConnection++;
									reorderConnection();
                              }
								else
									{
									showErrormsgboxTitle("Old Connection No. Should not be empty before adding new Row");
									}
								
							}
						});

						 showPlumberDetails();
						 
						
					});


</script>

<div id="validationDiv">
	<!-- Start Content here -->
	<apptags:breadcrumb ></apptags:breadcrumb>
	<div class="content">
		<div class="widget">
			<div class="widget-header">
				<h2><spring:message code="water.newWaterCon.Heading" text="Water Connection"/></h2>
				<apptags:helpDoc url="NewWaterConnectionForm.html"></apptags:helpDoc>
			</div>
			<div class="widget-content padding">
				<div class="mand-label clearfix">
					<span><spring:message code="water.fieldwith"/> <i class="text-red-1">*</i> <spring:message code="water.ismandtry"/>
					</span>
				</div>
				<form:form action="NewWaterConnectionForm.html"	class="form-horizontal form" name="frmNewWaterForm"	id="frmNewWaterForm">
					<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv" style="display: none;"></div>
					<jsp:include page="/jsp/tiles/validationerror.jsp" />
						<form:hidden path="isBillingSame" id="hiddenBillingSame"/>
						<form:hidden path="isConsumerSame" id="hiddenConsumerSame"/>

					<div class="panel-group accordion-toggle"
						id="accordion_single_collapse">
						
						<%-- <apptags:applicantDetail wardZone="WWZ"></apptags:applicantDetail> --%>
						
					<%-- 	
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
							<div id="waterconsumerdetails" class="panel-collapse collapse">
								<div class="form-group padding-top-10">
									<div class="col-sm-5">
										<label class="checkbox-inline"> <form:checkbox
												path="reqDTO.existingConsumerNumber"
												value="ExistingConnection" id="ExistingConnection" /> <spring:message
												code="water.existing.consumer" />
												
										</label>
									</div>
									<div class="checkbox col-sm-3">
										<label class="margin-left-30"> <form:checkbox
												path="reqDTO.existingPropertyNo" value="ExistingProperty"
												id="ExistingProperty" /> <spring:message
												code="water.existing.property" />
										</label>
									</div>
									
									
								</div>
								<div class="panel-body">
									<div class="table-responsive">
										<table class="table table-bordered" id="tbl2">
											<tr>
												<th><spring:message code="water.ConnectionNo" /> <span
													class="mand">*</span></th>
												<th><spring:message code="water.ConnectionSize" /></th>
												<th><spring:message code="water.NoofTaps" /></th>
												<th><a data-toggle="tooltip" data-placement="top"
													title="" class="btn btn-blue-2 btn-sm"
													data-original-title="<spring:message code="water.add"/>"
													id="addConnection"><i class="fa fa-plus"></i></a></th>
											</tr>
											<c:choose>
												<c:when test="${empty command.csmrInfo.linkDetails}">
													<tr id="row0" class="appendableClass">
														<td><form:input type="text" class="form-control"
																path="csmrInfo.linkDetails[0].lcOldccn" id="consumerNo0"></form:input></td>
														<td>
															<form:input type="text" class="form-control"
											path="csmrInfo.csCcnsize" id="connectionSize"></form:input>
															<c:set var="baseLookupCode" value="CSZ" /> <form:select
																path="csmrInfo.linkDetails[0].lcOldccnsize"
																class="form-control" id="connectionSize0">
																<form:option value=" ">
																	<spring:message code="water.sel.connectionsize" />
																</form:option>
																<c:forEach
																	items="${command.getLevelData(baseLookupCode)}"
																	var="lookUp">
																	<form:option value="${lookUp.lookUpId}"
																		code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
																</c:forEach>
															</form:select>
														</td>
														<td><form:input type="text"
																class="form-control hasNumber"
																path="csmrInfo.linkDetails[0].lcOldtaps" id="noOfTaps0"></form:input></td>
														<td><a data-toggle="tooltip" data-placement="top"
															title="" class="btn btn-danger btn-sm"
															data-original-title="<spring:message code="water.delete"/>"
															id=deleteConnection onclick="removeConnection(0)"><i
																class="fa fa-trash"></i></a></td>
													</tr>
												</c:when>
												<c:otherwise>
													<c:forEach items="${command.csmrInfo.linkDetails}"
														var="details" varStatus="status">
														<tr id="row${status.count-1}" class="appendableClass">
															<td><form:input type="text" class="form-control"
																	path="csmrInfo.linkDetails[${status.count-1}].lcOldccn"
																	id="consumerNo${status.count-1}"></form:input></td>
															<td><c:set var="baseLookupCode" value="CSZ" /> <form:select
																	path="csmrInfo.linkDetails[${status.count-1}].lcOldccnsize"
																	class="form-control"
																	id="connectionSize${status.count-1}">
																	<form:option value=" ">
																		<spring:message code="water.sel.connectionsize" />
																	</form:option>
																	<c:forEach
																		items="${command.getLevelData(baseLookupCode)}"
																		var="lookUp">
																		<form:option value="${lookUp.lookUpId}"
																			code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
																	</c:forEach>
																</form:select></td>
															<td><form:input type="text"
																	class="form-control hasNumber"
																	path="csmrInfo.linkDetails[${status.count-1}].lcOldtaps"
																	id="noOfTaps${status.count-1}"></form:input></td>
															<td><a data-toggle="tooltip" data-placement="top"
																title="" class="btn btn-danger btn-sm"
																data-original-title="<spring:message code="water.delete"/>"
																id="deleteConnection"
																onclick="removeConnection(${status.count-1})"><i
																	class="fa fa-trash"></i></a></td>
														</tr>
													</c:forEach>
												</c:otherwise>
											</c:choose>
										</table>
									</div>
								</div>
							</div>
						</div> --%>
						<!--Connection Details-->
						
							<apptags:applicantDetail wardZone="WWZ"></apptags:applicantDetail>
			<%-- 				<jsp:include page="/jsp/mainet/applicantDetails.jsp"></jsp:include> --%>
							<div class="panel panel-default">
							<div class="panel-heading">
								<h4 class="panel-title">
									<a data-toggle="collapse" class="collapsed"
										data-parent="#accordion_single_collapse"
										href="#ConsumerDetails"> <spring:message
											code="water.owner.details.connectionHolder" text="Connection Holder  (Site Address)"/>
									</a>
								</h4>
							</div>
							<div id="ConsumerDetails" class="panel-collapse collapse">
								<div class="panel-body">
								 <c:if test="${command.scrutinyFlag ne 'Y'}">
									<div class="form-group">
									
										<div class="col-sm-6">
											<label class="checkbox-inline" for="isConsumer"> <form:checkbox
													path="reqDTO.isConsumer" value="Y"
													id="isConsumer" /> <spring:message code="water.isConsumerSame" text="Is Applicant is Connection Holder?"/>
											</label>
										</div>
									</div>
									</c:if>
									<div id="hideConsumerDetails">
									
										<div class="form-group">
											
											<label class="col-sm-2 control-label required-control"
												for="cbillingAreaName"><spring:message
													code="address.line1" text="Address Line1"/></label>
											<div class="col-sm-4">
												<form:input name="" type="text" class="form-control "
													path="csmrInfo.address.csAddressLine1" id="cbillingAreaName" maxlength="100"></form:input>
											</div>
											<label class="col-sm-2 control-label"
												for="cbillingCityName"><spring:message
													code="address.line2" text="Address Line2"/></label>
											<div class="col-sm-4">
												<form:input name="" type="text" class="form-control "
													path="csmrInfo.address.csAddressLine2" id="cbillingCityName" maxlength="100"></form:input>
											</div>
										</div>

										<div class="form-group">
											<label class="col-sm-2 control-label" for="cbillingRoadName"><spring:message
													code="address.line3" text="Address Line3"/></label>
											<div class="col-sm-4">
												<form:input name="" type="text" class="form-control "
													path="csmrInfo.address.csAddressLine3" id="cbillingRoadName" maxlength="100"></form:input>
											</div>
											<label class="col-sm-2 control-label"
												for="cbillingPinCode"><spring:message
													code="" text="Address Line 4"/></label>
											<div class="col-sm-4">
												<form:input name="" type="text"
													class="form-control hideElement" path="csmrInfo.address.csAddressLine4"
													id="csAddressLine4" maxlength="100"></form:input>
											</div>

										</div>
										
										<div class="form-group">
											<label class="col-sm-2 control-label required-control"
												for="cbillingPinCode"><spring:message
													code="water.pincode" /></label>
											<div class="col-sm-4">
												<form:input name="" type="text"
													class="form-control hasNumber hideElement" path="csmrInfo.address.csPinCode"
													id="cbillingPinCode" maxlength="6"></form:input>
											</div>

										</div>
									</div>
									
									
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
							<div id="BillingDetails" class="panel-collapse collapse">
								<div class="panel-body">
								 <c:if test="${command.scrutinyFlag ne 'Y'}">
									<div class="form-group">
										<div class="col-sm-6">
											<label class="checkbox-inline" for="billing"> <form:checkbox
													path="reqDTO.isBillingAddressSame" value="Billing"
													id="billing" /> <spring:message code="water.isBillingSame" />
											</label>
										</div>
									</div>
									</c:if>
									<div id="hideBillingDetails">
										
										<div class="form-group">
											
											<label class="col-sm-2 control-label required-control"
												for="billingAreaName"><spring:message
													code="address.line1" text="Address Line1"/></label>
											<div class="col-sm-4">
												<form:input name="" type="text" class="form-control "
													path="csmrInfo.address.csPostalAddressLine1" id="billingAreaName" maxlength="100"></form:input>
											</div>
											<label class="col-sm-2 control-label"
												for="billingCityName"><spring:message
													code="address.line2" text="Address Line2"/></label>
											<div class="col-sm-4">
												<form:input name="" type="text" class="form-control "
													path="csmrInfo.address.csPostalAddressLine2" id="billingCityName" maxlength="100"></form:input>
											</div>
										</div>


										<div class="form-group">
											
											<label class="col-sm-2 control-label" for="billingRoadName"><spring:message
													code="address.line3" text="Address Line3"/></label>
											<div class="col-sm-4">
												<form:input name="" type="text" class="form-control "
													path="csmrInfo.address.csPostalAddressLine3" id="billingRoadName" maxlength="100"></form:input>
											</div>
											<label class="col-sm-2 control-label"
												for="billingPinCode"><spring:message
													code="" text="Address Line4"/></label>
											<div class="col-sm-4">
												<form:input name="" type="text"
													class="form-control hideElement" path="csmrInfo.address.csPostalAddressLine4"
													id="csPostalAddressLine4" maxlength="100"></form:input>
											</div>

										</div>
										
										<div class="form-group">
											<label class="col-sm-2 control-label required-control"
												for="cbillingPinCode"><spring:message
													code="water.pincode" /></label>
											<div class="col-sm-4">
												<form:input name="" type="text"
													class="form-control hasNumber hideElement" path="csmrInfo.address.csPostalPinCode"
													id="cbillingPinCode" maxlength="6"></form:input>
											</div>

										</div>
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
							<div id="waterconnectiondetails" class="panel-collapse collapse">
								<div class="panel-body">
								
								
								
								
										<div class="form-group">
										
										
											<label class="col-sm-2 control-label required-control"
											for="csCcnsize"><spring:message
												code="water.ConnectionSize" /></label>

										<c:set var="baseLookupCode" value="CSZ" />
										<apptags:lookupField
											items="${command.getLevelData(baseLookupCode)}"
											path="csmrInfo.csCcnSize" cssClass="form-control changeParameterClass"
											hasChildLookup="false" hasId="true" showAll="false"
											selectOptionLabelCode="select" isMandatory="true" />
										
													
									<%-- 	<apptags:lookupFieldSet baseLookupCode="CCG" hasId="true"
											showOnlyLabel="false" pathPrefix="csmrInfo.csCcncategory"
											isMandatory="true" hasLookupAlphaNumericSort="true"
											hasSubLookupAlphaNumericSort="true" cssClass="form-control changeParameterClass" /> --%>

						
						<apptags:lookupFieldSet baseLookupCode="CCG" hasId="true"
											showOnlyLabel="false" pathPrefix="csmrInfo.csCcnCategory"
											isMandatory="true" hasLookupAlphaNumericSort="true"
											hasSubLookupAlphaNumericSort="true" cssClass="form-control changeParameterClass" />
					<%-- 	
						
						
						
						<label class="col-sm-2 control-label required-control"
											for="csCcnsize"><spring:message
												code="" text="Type of connection"/></label>

										<c:set var="baseLookupCode" value="WTC" />
										<apptags:lookupField
											items="${command.getLevelData(baseLookupCode)}"
											path="csmrInfo.csCcncategory1" cssClass="form-control changeParameterClass"
											hasChildLookup="false" hasId="true" showAll="false"
											selectOptionLabelCode="select" isMandatory="true" /> --%>
						
						
					<%-- 	
						<label class="col-sm-2 control-label required-control"> <spring:message
								code="water.typeOfApplication" />
						</label>
						<div class="col-sm-4">
							<form:select path="csmrInfo.typeOfApplication"
								class="form-control changeParameterClass" id="typeOfApplication" data-rule-required="true">
								<form:option value="">
									<spring:message code="water.sel.typeAppl" />
								</form:option>
								<form:option value="P">
									<spring:message code="water.perm" />
								</form:option>
								<form:option value="T">
									<spring:message code="water.temp" />
								</form:option>
							</form:select>
						</div>
						
					</div>
					
					
					<div class="form-group " >

										<apptags:lookupFieldSet baseLookupCode="NOD" hasId="true"
											showOnlyLabel="false" pathPrefix="csmrInfo.trmGroup6"
											isMandatory="true" hasLookupAlphaNumericSort="true"
											hasSubLookupAlphaNumericSort="true" cssClass="form-control changeParameterClass" />

						 </div>  
				
			 	<div class="form-group" id="fromtoperiod">  

						<label class="col-sm-2 control-label required-control"><spring:message
								code="water.fromPeriod" /></label>
						<div class="col-sm-4">
							<div class="input-group">
								<form:input type="text" class="form-control Moredatepicker mandColorClass hideElement"
									id="fromdate" path="" />
								<label class="input-group-addon" for="fromdate"><i
									class="fa fa-calendar"></i><span class="hide">Date</span></label>
							</div>

          
						</div>

						<label class="col-sm-2 control-label required-control"><spring:message
								code="water.toPeriod" /></label>

						<div class="col-sm-4">
							<div class="input-group">
								<form:input type="text" class="form-control Moredatepicker mandColorClass hideElement"
									id="todate" path="" />
								<label class="input-group-addon" for="todate"><i
									class="fa fa-calendar"></i><span class="hide">Date</span></label>
							</div>

                          
						</div>

			 	</div>  
								 --%>
								 
									
									
									<%-- <div class="form-group" id="numberofday">
									<label class="col-sm-2 control-label required-control">Select Days</label>
									<div class="col-sm-4" >
									<c:set var="baseLookupCode" value="NOD" /> <form:select
											path="csmrInfo.trmGroup6"
											class="form-control" >
											<c:forEach items="${command.getLevelData(baseLookupCode)}"
												var="lookUp">
												<form:option value="${lookUp.lookUpId}">${lookUp.lookUpCode}</form:option>
											</c:forEach>
										</form:select>
									</div>
									
									</div>  --%>
									</div>
									
									<div class="form-group ">
									
										<apptags:lookupFieldSet baseLookupCode="TRF" hasId="true"
											showOnlyLabel="false" pathPrefix="csmrInfo.csTrmGroup"
											isMandatory="true" hasLookupAlphaNumericSort="true"
											hasSubLookupAlphaNumericSort="true" cssClass="form-control changeParameterClass" />
											
											
											<label class="col-sm-2 control-label required-control"
											for="csCcnsize"><spring:message
												code="" text="Group Category"/></label>

										<c:set var="baseLookupCode" value="WGC" />
										<apptags:lookupField
											items="${command.getLevelData(baseLookupCode)}"
											path="csmrInfo.groupCategory" cssClass="form-control changeParameterClass"
											hasChildLookup="false" hasId="true" showAll="false"
											selectOptionLabelCode="select" isMandatory="true" changeHandler="showHideGroupCategory()"  />
											
									</div>
									
									
									
										<div class="form-group" >  

						<label class="col-sm-2 control-label required-control"><spring:message
								code="prop.number" /></label>
						<div class="col-sm-4">
										<form:input name="" type="text" class="form-control" data-rule-required="true"
											path="reqDTO.propertyNo" id="propertyNumber" maxlength="15"></form:input>
									</div>
									<%-- <label class="col-sm-2 control-label required-control"><spring:message
								code="" text="Property Outstanding"/></label>
									<div class="col-sm-4">
										<form:input  class="form-control" readonly="true"
											path="reqDTO.propertyOutStanding" id="propertyOutstanding" placeholder="Outstanding Amount"></form:input>
									</div> --%>
									
									</div>
					
										
										<div class="form-group">
										<label class="col-sm-2 control-label"><spring:message code="water.plumber.details" /></label>
										<div class="radio col-sm-4">
											<label> <form:radiobutton path="reqDTO.isULBRegisterd" value="Y" id="ULBRegister" /> <spring:message code="water.plumber.reg" />
											</label> <label> <form:radiobutton path="reqDTO.isULBRegisterd" value="N" id="NotRegister" /> <spring:message code="water.plumber.notreg" />
											</label>
										</div>


										<label class="col-sm-2 control-label prvt" for="plumberName"><spring:message code="water.plumber.licno" /></label>
										<div class="col-sm-4 prvt">
											<form:select path="csmrInfo.plumId" id="plumberName" onchange="showPlumberDetails()" cssClass="form-control chosen-select-no-results">
												<form:option value="0">Select</form:option>
												<c:forEach items="${command.plumberList}" var="plumber">
													<form:option value="${plumber.plumberId}">${plumber.plumberFullName}</form:option>
												</c:forEach>
											</form:select>		
										</div>											


									</div>
									

									<div class="form-group prvt">

										<label class="col-sm-2 control-label"><spring:message code="plum.contact" text="Plumber Contact No" /></label>
										<div class="col-sm-4">
											<form:input name="" type="text" class="form-control hasMobileNo" path="" id="plumberContactNo" readonly="true"></form:input>
										</div>
										<label class="col-sm-2 control-label"><spring:message code="plum.email" text="Plumber Email Id" /></label>
										<div class="col-sm-4">
											<form:input name="" type="text" class="form-control" path="" id="plumberEmailId" readonly="true"></form:input>
										</div>
									</div>
									<div class="form-group govt">
										<label class="col-sm-2 control-label govt required-control"><spring:message code="plum.authorityName" text="Authority Name" /></label>
										<div class="col-sm-4 govt">
											<form:input name="" type="text" class="form-control govt" path="csmrInfo.authName" id="authName" readonly="" maxlength="50"></form:input>
										</div>					
									</div>
									
									
									<div class="form-group govt">

										<label class="col-sm-2 control-label required-control"><spring:message code="water.owner.details.contactno" text="Contact No" /></label>
										<div class="col-sm-4">
											<form:input name="" type="text" class="form-control hasMobileNo" path="csmrInfo.authMobileNo" id="authContactNo" maxlength="10"></form:input>
										</div>
										<label class="col-sm-2 control-label required-control"><spring:message code="water.reconnection.emailId" text="Email Id" /></label>
										<div class="col-sm-4">
											<form:input name="" type="text" class="form-control" path="csmrInfo.authEmailId" id="authEmailId" maxlength="50"></form:input>
										</div>
									</div>
									</div>		
									
									</div>
							</div>
						</div>
						 <c:if test="${command.scrutinyFlag ne 'Y'}">
						
						<div class="padding-top-10 text-center" id="chekListChargeId">
								<button type="button" class="btn btn-success"  id="proceedId" onclick="getChecklistAndCharges(this)"><spring:message code="water.btn.proceed" /></button>
								<button type="Reset" class="btn btn-warning" id="resetform">
							<spring:message code="water.btn.reset" />
						</button>
							</div>
							
					  <c:if test="${not empty command.checkList}">
						<div class="panel panel-default">
							<div class="panel-heading">
								<h4 id="applicantDetails" class="panel-title">
									<a data-toggle="collapse" class=""
										data-parent="#accordion_single_collapse"
										href="#waterformappdetails"><spring:message code="water.documentattchmnt"/><small
										class="text-blue-2"><spring:message code="uploadLimitMsg"/></small></a>
								</h4>
							</div>
							
								<div class="padding-top-10 text-center">
									<button type="button" class="btn btn-info" ><a href="jasperReport/images/disclamer.pdf" target="_blank">Download Self Declaration Form</a></button>
									</div>

							<div id="waterformappdetails" class="panel-collapse collapse in">
								<div class="panel-body">
									
										<div class="overflow margin-top-10 margin-bottom-10">
											<div class="table-responsive">
												<table
													class="table table-hover table-bordered table-striped">
													<tbody>
														<tr>
															<th><spring:message code="water.serialNo"
																	text="Sr No" /></th>
															<th><spring:message code="water.docName"
																text="Document Name" /></th>
															<th><spring:message code="water.status"
																	text="Status" /></th>
															<th width="500"><spring:message
																	code="water.uploadText" text="Upload" /></th>
														</tr>

														<c:forEach items="${command.checkList}" var="lookUp"
															varStatus="lk">

															<tr>
																<td>${lookUp.documentSerialNo}</td>
																<c:choose>
																	<c:when
																		test="${userSession.getCurrent().getLanguageId() eq 1}">
																		<td>${lookUp.doc_DESC_ENGL}</td>
																	</c:when>
																	<c:otherwise>
																		<td>${lookUp.doc_DESC_Mar}</td>
																	</c:otherwise>
																</c:choose>
																<c:if test="${lookUp.checkkMANDATORY eq 'Y'}">
																	<td><spring:message code="water.doc.mand" /></td>
																</c:if>
																<c:if test="${lookUp.checkkMANDATORY eq 'N'}">
																	<td><spring:message code="water.doc.opt" /></td>
																</c:if>
																<td>
																	<div id="docs_${lk}" class="">
																		<apptags:formField fieldType="7" labelCode=""
																			hasId="true" fieldPath="checkList[${lk.index}]"
																			isMandatory="false" showFileNameHTMLId="true"
																			fileSize="BND_COMMOM_MAX_SIZE"
																			maxFileCount="CHECK_LIST_MAX_COUNT"
																			validnFunction="CHECK_LIST_VALIDATION_EXTENSION_AQUA"
																			currentCount="${lk.index}" />
																			 <label class=" col-sm-8 text-bold text-small" for="">
			      <spring:message	code="upload.note"	text="(Scan all required documents and upload in single file . Max Size Upto 20 MB)" />	
			      </label>
																		
																	</div>
																</td>
															</tr>
														</c:forEach>
													</tbody>
												</table>
											</div>
										</div>
									
							</div>
							</div>
							</div>
							</c:if>
									<form:hidden path="free" id="free" />
									
									</c:if>
									
								</div>
							
					
					
					 <c:if test="${command.scrutinyFlag ne 'Y'}">
					
						<div class="text-center" id="divSubmit">
						<button type="button" class="btn btn-success"
							onclick="showViewFormJsp(this)" id="showView">
							<spring:message code="save.water.continue" />
						</button>
						
						<input type="button" class="btn btn-danger"
							onclick="window.location.href='AdminHome.html'"
							value="<spring:message code="water.btn.cancel"/>" />
					</div>
					</c:if>
					
		 <c:if test="${command.scrutinyFlag eq 'Y'}">		
		 <div class="text-center">	
	<button type="button" class="btn btn-blue-2" onclick="showConfirmBoxForSave(this)" id="submitdiv"><spring:message code="water.btn.submit"/></button>
			<input type="button" class="btn btn-danger"
							onclick="window.location.href='AdminHome.html'"
							value="<spring:message code="water.btn.cancel"/>" />
			</div>	
				</c:if>	
					
				</form:form>
			</div>
		</div>
	</div>

