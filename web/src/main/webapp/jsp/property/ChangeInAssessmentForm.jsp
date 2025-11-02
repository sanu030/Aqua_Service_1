<!-- Start JSP Necessary Tags -->
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/property/changeInAssessmentForm.js" ></script>
<script type="text/javascript" src="js/mainet/file-upload.js"></script>


<c:if test="${empty command.provisionalAssesmentMstDto.assesssmentCategory}">
  <apptags:breadcrumb></apptags:breadcrumb>
</c:if>
<div class="content"> 
<div class="widget">
 <c:if test="${empty  command.provisionalAssesmentMstDto.assesssmentCategory}">
        <div class="widget-header"> 
          <h2><b><spring:message code="property.ChangeInAssessment"/></b></h2> 
          <div class="additional-btn"> <a href="#" data-toggle="tooltip" data-original-title="Help"><i class="fa fa-question-circle fa-lg"></i><span class="hide"><spring:message code="property.Help"/></span></a></div>
       </div> 
  </c:if>      
        <div class="widget-content padding">
          
          <!-- Start Form -->
			<form:form action="ChangeInAssessmentForm.html"
					class="form-horizontal form" name="frmChangeAssessmentForm"
					id="frmChangeAssessmentForm">	
			<jsp:include page="/jsp/tiles/validationerror.jsp" />
			<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv"></div>
			
			<!-- Start Each Section -->			
			<div class="accordion-toggle ">
				<h4 class="margin-top-0 margin-bottom-10 panel-title">
					<a data-toggle="collapse" href="#OwnshipDetail"><spring:message
					code="property.Ownershipdetail" /></a>
					</h4>
					<div class="panel-collapse collapse in" id="OwnshipDetail">							
							<div class="form-group">
								<label class="col-sm-2 control-label" for="ownershiptype"><spring:message code="property.ownershiptype" /></label>
								<div class="col-sm-4"><form:input path="provisionalAssesmentMstDto.proAssOwnerTypeName"  id="ownershiptype" class="form-control" readonly="true"/>
				 				<form:hidden  path="ownershipPrefix"  id="ownershipId" class="form-control"/> 								
								</div>
						    </div>					   
						    <jsp:include page="/jsp/property/changeInAssessmentOwnerDetails.jsp"></jsp:include> 					
					</div> 
				 
				 <!----------------------------------Property Details------------------------------------------- -->
            
				<h4 class="margin-top-10 margin-bottom-10 panel-title">
				<a data-toggle="collapse" href="#propertyDetail"><spring:message
				code="property.Propertydetail" /></a>
				</h4>
				<div class="panel-collapse collapse in" id="propertyDetail">
	           		<div class="form-group">
	                  	<apptags:input labelCode="propertydetails.oldpropertyno" path="provisionalAssesmentMstDto.assOldpropno" isReadonly="true"></apptags:input>
	                  	<apptags:input labelCode="propertydetails.csnno" path="provisionalAssesmentMstDto.tppPlotNoCs" isReadonly="true"></apptags:input>      	
	            	</div>
	            	
	            	<div class="form-group">
<%-- 	                  <apptags:input labelCode="propertydetails.surveyno." path="provisionalAssesmentMstDto.tppSurveyNumber" isReadonly="true"></apptags:input> --%>
		              <apptags:input labelCode="propertydetails.khatano" path="provisionalAssesmentMstDto.tppKhataNo" isReadonly="true"></apptags:input>	     	 
	            	  <apptags:input labelCode="propertydetails.plotno" path="provisionalAssesmentMstDto.tppPlotNo" isReadonly="true"></apptags:input>	           
	            	
	            	</div>
	            	  	
<!-- 	            	<div class="form-group"> -->
<%-- 	                  <apptags:input labelCode="propertydetails.tojino" path="provisionalAssesmentMstDto.tppTojiNo" isReadonly="true"></apptags:input> --%>
<%-- 		              <apptags:input labelCode="propertydetails.plotno" path="provisionalAssesmentMstDto.tppPlotNo" isReadonly="true"></apptags:input>	            --%>
<!-- 	            	</div> -->
	 	
	            	<%-- <div class="form-group">
	                  <apptags:input labelCode="propertydetails.streetno" path="provisionalAssesmentMstDto.assStreetNo" isReadonly="true"></apptags:input>
		              <apptags:input labelCode="propertydetails.village" path="provisionalAssesmentMstDto.tppVillageMauja" isReadonly="true"></apptags:input>		              	
	            	</div> --%>      	
	            </div> 
            
            
            <!--             Property Address Details-->
			
				<h4 class="margin-top-0 margin-bottom-10 panel-title">
				<a data-toggle="collapse" href="#propertyAddress"><spring:message
					code="property.Propertyaddress" /></a>
				</h4>
				<div class="panel-collapse collapse in" id="propertyAddress">
						<div class="form-group">
							<apptags:input labelCode="property.propertyaddress" path="provisionalAssesmentMstDto.assAddress" isReadonly="true"></apptags:input>
							<apptags:input labelCode="property.location" path="provisionalAssesmentMstDto.locationName" isReadonly="true"></apptags:input>			                
			           
			            <input type="hidden" value="${command.provisionalAssesmentMstDto.locId}" id="locId"/>
      					<input type="hidden" value="${command.orgId}" id="orgId"/>
						<input type="hidden" value="${command.deptId}" id="deptId"/>
            			</div> 
			            <div id="wardZone">
					
						</div> 
			
             
                  
			            <div class="form-group">
			            	<apptags:input labelCode="property.pincode" path="provisionalAssesmentMstDto.assPincode" isReadonly="true"></apptags:input>	
	              			<apptags:input labelCode="unitdetails.RoadType" path="provisionalAssesmentMstDto.proAssdRoadfactorDesc" isDisabled="true"></apptags:input>  	
			            </div>
	            </div>
                
			<!--         Correspondence Address Details     -->
			
				<h4 class="margin-top-0 margin-bottom-10 panel-title">
					<a data-toggle="collapse" href="#correspondenceAddress"><spring:message
					code="property.correspondenceaddress" /></a>
				</h4>
            
				<div class="panel-collapse collapse in" id="correspondenceAddress">	
					<div class="form-group">     
							<apptags:input labelCode="property.correspondenceaddress" path="provisionalAssesmentMstDto.assCorrAddress" isReadonly="true"></apptags:input>            
			              	<apptags:input labelCode="property.pincode" path="provisionalAssesmentMstDto.assCorrPincode" isReadonly="true"></apptags:input>
			              
		            </div>            
		           <%--  <div class="form-group"> 
		            		<apptags:input labelCode="property.email" path="provisionalAssesmentMstDto.assCorrEmail" isReadonly="true"></apptags:input>                 	              		              	
		            </div> --%>
	            </div>
         
			<!--            Last Payment Details -->
			
				<h4 class="margin-top-0 margin-bottom-10 panel-title">
					<a data-toggle="collapse" href="#LastBillPayment"><spring:message
					code="property.lastpayment" /></a>
				</h4>
				
				<div class="panel-collapse collapse in" id="LastBillPayment">			
					<div class="form-group">
					
						<label class="col-sm-2 control-label">
						<spring:message code="property.billpayment" text=""/>
			<!-- 			<span class="mand">*</span> -->
						</label>
						<div class="col-sm-4">
						<label for="notApplicaple" class="radio-inline">
						<form:radiobutton path="provisionalAssesmentMstDto.proAssBillPayment" value="N" name="billPayment" id="notApplicaple"  disabled="true"/>
						<spring:message code="property.na"/></label>
						<label for="manual" class="radio-inline">
						<form:radiobutton path="provisionalAssesmentMstDto.proAssBillPayment" value="M" name="billPayment"  id="manual" disabled="true"/>
						<spring:message code="property.manual"/></label>
						<label for="computerized" class="radio-inline">
						<form:radiobutton path="provisionalAssesmentMstDto.proAssBillPayment" value="C" name="billPayment" id="computerized"  disabled="true"/>
						<spring:message code="property.computerized"/></label> 
						</div>	
				    </div>
				
		            
		            <div class="form-group"> 
		            	<apptags:input labelCode="property.receiptno" path="provisionalAssesmentMstDto.assLpReceiptNo" isReadonly="true"></apptags:input> 
		            	<apptags:input labelCode="property.receiptamount" path="provisionalAssesmentMstDto.assLpReceiptAmt" isReadonly="true"></apptags:input>               	              	          		           		
		            </div>
					
					 <div class="form-group">
					 	<apptags:input labelCode="property.receiptdate" path="provisionalAssesmentMstDto.assLpReceiptDate" isReadonly="true" cssClass="dateClass"></apptags:input>
					 	<apptags:input labelCode="property.lastpaymentupto" path="provisionalAssesmentMstDto.proAssLpYearDesc" isReadonly="true"></apptags:input>
					 	
					 </div>
				
					<div class="form-group"> 
						<apptags:input labelCode="property.billamount" path="provisionalAssesmentMstDto.billAmount" isReadonly="true"></apptags:input>                 
			             <apptags:input labelCode="property.OutStandingAmount" path="provisionalAssesmentMstDto.outstandingAmount" isReadonly="true"></apptags:input> 
			              	
		            </div>
	        	</div>
        	
			<!--            Land / Building Details -->
			
				<h4 class="margin-top-0 margin-bottom-10 panel-title">
					<a data-toggle="collapse" href="#BuildingDetails"><spring:message
					code="property.buildingdetails" /></a>
				</h4>
				<div class="panel-collapse collapse in" id="BuildingDetails">
				
					<div class="form-group">
						<apptags:input labelCode="property.yearofacquisition" path="provisionalAssesmentMstDto.assAcqDate" isReadonly="true" cssClass="dateClass"></apptags:input>							
						<apptags:lookupFieldSet cssClass="form-control required-control"
							baseLookupCode="PTP" hasId="true" pathPrefix="provisionalAssesmentMstDto.assPropType"  
							hasLookupAlphaNumericSort="true"
							hasSubLookupAlphaNumericSort="true" showAll="false" isMandatory="true"/>			
					</div>
					<div class="form-group">
						<label class="col-sm-2 control-label required-control"><spring:message
												code="property.totalplot" text="" /></label>
						<div class="col-sm-4">						
						<form:input cssClass="form-control mandColorClass text-right"
												onkeypress="return hasAmount(event, this, 15, 2)"
												id="totalplot" path="provisionalAssesmentMstDto.assPlotArea"
												placeholder="999999.99"
												onchange="getAmountFormatInDynamic((this),'totalplot')"
												data-rule-required="true"></form:input>
						</div>
				
						<label class="col-sm-2 control-label required-control"><spring:message
												code="property.buildup" text="" /></label>
						<div class="col-sm-4">						
						<form:input cssClass="form-control mandColorClass text-right "
												onkeypress="return hasAmount(event, this, 15, 2)"
												id="buildup" path="provisionalAssesmentMstDto.assBuitAreaGr"
												placeholder="999999.99"
												onchange="getAmountFormatInDynamic((this),'buildup')"
												data-rule-required="true"></form:input>
						</div>
					</div>
			
				</div>


<jsp:include page="/jsp/property/ChangeInAssessmentUnitDetailsForm.jsp"></jsp:include>


		<div class="text-center padding-10">
				<button type="button" class="btn btn-success"
				onclick="fetchCheckList(this)" id="checkList"><spring:message code="unit.proceed"/></button>
				</div>

			
<div id="checkListDiv">
<c:if test="${not empty command.checkList}"> 

<h4 class="margin-top-0 margin-bottom-10 panel-title"> <a data-toggle="collapse" href="#DocumentUpload"><spring:message code="propertyTax.DocumentsUpload"/></a></h4>
                
                <div id="DocumentUpload" class="panel-collapse collapse in">
                  <div class="panel-body">
                    
										<div class="overflow margin-top-10">
											<div class="table-responsive">
												<table
													class="table table-hover table-bordered table-striped">
													<tbody>
														<tr>
															<th> <spring:message
																		code="water.serialNo" text="Sr No" />
															</th>
															<th> <spring:message
																		code="water.docName" text="Document Name" />
															</th>
															<th> <spring:message
																		code="water.status" text="Status" />
															</th>
															<th> <spring:message
																		code="water.uploadText" text="Upload" />
															</th>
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
																	<td> <spring:message
																				code="water.doc.mand" />
																	</td>
																</c:if>
																<c:if test="${lookUp.checkkMANDATORY eq 'N'}">
																	<td> <spring:message
																				code="water.doc.opt" />
																	</td>
																</c:if>
																<td><div id="docs_${lk}" class="">
																		<apptags:formField fieldType="7" labelCode=""
																			hasId="true" fieldPath="checkList[${lk.index}]"
																			isMandatory="false" showFileNameHTMLId="true"
																			fileSize="BND_COMMOM_MAX_SIZE"
																			maxFileCount="CHECK_LIST_MAX_COUNT"
																			validnFunction="ALL_UPLOAD_VALID_EXTENSION"
																			currentCount="${lk.index}" />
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
    
          
        </c:if>    
				</div>
			</div>	
			<!-- Start button -->

		 	<div class="text-center padding-10">
				<button type="button" class="btn btn-success"
				onclick="proceed(this)" id="changeProceed"><spring:message code="unit.proceed"/></button>
				
				<c:if test="${command.getSelfAss() eq 'Y'}">
				<input 	type="button" class="btn btn-warning" value="Reset" onclick="resetFormData(this)" />
				</c:if>
				
				<input type="button" class="btn btn-danger" onclick="backToSearch()"
							value="Back" id="backToSearch"/>
				
					
			</div> 		
			
			<!--  End button -->
</form:form>

<!--  End form -->
</div>
</div>
<c:if test="${empty command.provisionalAssesmentMstDto.assesssmentCategory}">
 </div> 
</c:if>
