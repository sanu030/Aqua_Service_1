<!-- Start JSP Necessary Tags -->
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<!-- End JSP Necessary Tags -->
<script type="text/javascript" src="js/mainet/file-upload.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/property/mutation.js"></script>


<%-- <apptags:breadcrumb></apptags:breadcrumb> --%>
<ol class="breadcrumb">
		<li><a href="AdminHome.html"><spring:message code="cfc.home" text="Home"/></a></li>
		<li><a href="javascript:void(0);"><spring:message code="property.property" text="Property tax"/></a></li>
		<li><a href="javascript:void(0);"><spring:message code="cfc.transaction" text="Transactions"/></a></li>
		<li class="active"><spring:message text="Mutation Authorization" code="propety.mutation.auth" /></li>
	</ol>
<!-- Start Content here -->
<div class="content">
	<!-- Start Main Page Heading -->
	<div class="widget">
	<div class="widget-header">
				<h2><strong>Mutation</strong></h2>				
				<div class="additional-btn">
					<a href="#" data-toggle="tooltip" data-original-title="Help"><i
						class="fa fa-question-circle fa-lg"><span class="hide"><spring:message code="property.Help"/></span></i></a>
				</div>
	</div>
	
	<!-- End Main Page Heading -->
		
<!-- Start Widget Content -->
	<div class="widget-content padding">
	
		
		<!-- Start mand-label -->
		<div class="mand-label clearfix">
			<span><spring:message code="property.Fieldwith"/><i class="text-red-1">*</i><spring:message code="property.ismandatory"/>
			</span>
		</div>
		<!-- End mand-label -->
		
		<!-- Start Form -->
		<form:form action="MutationAuthorization.html"
					class="form-horizontal form" name="MutationAuthorization"
					id="MutationAuthorization">	
			<jsp:include page="/jsp/tiles/validationerror.jsp" />
			<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv"></div>
<%-- 			<div class="padding-10"><strong><i><spring:message code="property.EnterDetailstosearchproperty" /></i></strong></div> --%>
			
			
			<!-- Start Each Section -->
		<%-- 	<div class="form-group">
						<form:hidden  path="" id="isLastAuth" class="form-control" value="${command.isLastAuthorizer()}"/>

					<apptags:input labelCode="Enter Property No." path="prevAssessDetail.assNo" maxlegnth="15" cssClass="mandColorClass hasNumber" isReadonly="true" ></apptags:input>
					<apptags:input labelCode="OLD PID." path="prevAssessDetail.assOldpropno" maxlegnth="15" cssClass="mandColorClass hasNumber" isReadonly="true"></apptags:input>	
					
                   	
					<!--Search Button-->
                   	<div class="text-center padding-15 clear">                   	
                   	<button type="button" class="btn btn-warning" onclick="getMutationDetail()"><spring:message code="property.search" text=""/></button>	
                   	</div>
                   	
			</div>  --%>



			<!-- End Each Section -->
			 <c:if test="${not empty command.getPrevAssessDetail().getProvisionalAssesmentOwnerDtlDtoList()}">
			<div class="accordion-toggle">

				<!----------------------------------------Existing Owner Details (First owner will be the primary owner)---------------------------->
 					<h4 class="margin-top-0 margin-bottom-10 panel-title">
					<a data-toggle="collapse" href="#OwnshipDetail">Existing Owner Details</a>
					</h4>

					<div class="panel-collapse collapse in" id="OwnshipDetail">
			
						<div class="form-group">
							<label class="col-sm-2 control-label" for="ownershiptype"><spring:message code="property.ownershiptype" /></label>
							<div class="col-sm-4"><form:input path="prevAssessDetail.proAssOwnerTypeName"  id="ownershiptype" class="form-control" disabled="true"/>
 							<form:hidden  path="ownershipPrefix"  id="ownershipId" class="form-control"/>
							</div>
			   			 </div>
		   
		    
					<c:choose>
					<c:when test="${command.getOwnershipPrefix() eq 'SO'}">
				 	<table id="singleOwnerTable" class="table table-striped table-bordered ">
			        
				        <tr>			                   
				        <th width="20%"><spring:message code="ownersdetail.ownersname" /></th>
						<th width="9%"><spring:message code="ownersdetail.gender" /></th>
						<th width="9%"><spring:message code="ownerdetails.relation" /></th>
						<th width="20%"><spring:message code="ownersdetails.GuardianName" /></th>
						<th width="10%"><spring:message code="ownersdetail.mobileno" /></th>
						<th width="10%"><spring:message code="property.email" /></th>						
						<th width="12%"><spring:message code="ownersdetail.adharno" /></th>
						<th width="10%"><spring:message code="ownersdetail.pancard" />                    	 
				        </tr>
			            <tbody>      		
					      <tr>
							<td>
								<form:input id="assoOwnerName" path="prevAssessDetail.provisionalAssesmentOwnerDtlDtoList[0].assoOwnerName" class="form-control" disabled="true"/>
							</td>
														
							<td>
									<form:input id="ownerGender" path="prevAssessDetail.provisionalAssesmentOwnerDtlDtoList[0].proAssGenderId"   class="form-control" disabled="true"/>				
							</td>
														
							<td>		
								<form:input id="ownerRelation" path="prevAssessDetail.provisionalAssesmentOwnerDtlDtoList[0].proAssRelationId"  class="form-control" disabled="true"/>
							</td>
												
							<td>
								<form:input id="assoGuardianName" path="prevAssessDetail.provisionalAssesmentOwnerDtlDtoList[0].assoGuardianName" class="form-control" disabled="true" />   
							</td>
						
							<td>
								<form:input id="assoMobileno" path="prevAssessDetail.provisionalAssesmentOwnerDtlDtoList[0].assoMobileno" class="hasNumber form-control" disabled="true"/>   
							</td>
								
							<td><form:input id="emailId"
										path="prevAssessDetail.provisionalAssesmentOwnerDtlDtoList[0].eMail" class="hasemailclass form-control" disabled="true"/>   
							</td>						
							<td>
								<form:input id="assoAddharno" path="prevAssessDetail.provisionalAssesmentOwnerDtlDtoList[0].assoAddharno" class="form-control "  disabled="true"/>
							</td>
							<td>
								<form:input id="assoPanno" path="prevAssessDetail.provisionalAssesmentOwnerDtlDtoList[0].assoPanno" class="form-control"  disabled="true"/>
							</td>
						 </tr>
						</tbody>
			   		 </table>
					</c:when>
					 	 	
					 <c:when test="${command.getOwnershipPrefix() eq 'JO'}">	
					 <c:set var="a" value='0'/>
					 
								<table id="jointOwnerTable" class="table text-left table-striped table-bordered">
									
											<tr>
												<th width="17%"><spring:message code="ownersdetail.ownersname" /></th>
												<th width="10%"><spring:message code="ownersdetail.gender" /></th>
												<th width="8%" ><spring:message code="ownerdetails.relation" /></th>
												<th width="17%"><spring:message code="ownersdetails.GuardianName" /></th>
												<th width="5%"><spring:message code="ownerdetails.PropertyShare" /></th>	
												<th width="11%"><spring:message code="ownersdetail.mobileno" /></th>
												<th width="10%"><spring:message code="property.email" /></th>												
												<th width="12%"><spring:message code="ownersdetail.adharno" /></th>
												<th width="10%"><spring:message code="ownersdetail.pancard" /></th>
											</tr>
											<tbody>
											<c:forEach var="ownershipTypeList" items="${command.getPrevAssessDetail().getProvisionalAssesmentOwnerDtlDtoList()}">
					            			<tr>
					                		 <td>${ownershipTypeList.assoOwnerName}</td>
					                		 <td>${ownershipTypeList.proAssGenderId}</td>
					                		 <td>${ownershipTypeList.proAssRelationId}</td>
					                		 <td>${ownershipTypeList.assoGuardianName}</td>
					                		 <td>${ownershipTypeList.propertyShare}</td>
					                		 <td>${ownershipTypeList.assoMobileno}</td>
					                		 <td>${ownershipTypeList.eMail}</td>					                		 
					                		 <td>${ownershipTypeList.assoAddharno}</td>
					                		 <td>${ownershipTypeList.assoPanno}</td>
					            			</tr>
					                		 </c:forEach>
	
											</tbody>
								</table>
					</c:when>
					<c:otherwise>
						<table id="companyDetailTable" class="table text-left table-striped table-bordered">
													
									<tr>
												<th width="25%"><spring:message code="property.NameOf" /> ${command.getOwnershipTypeValue()}</th>
												<th width="25%"><spring:message code="ownersdetail.contactpersonName" /></th>
												<th width="10%"><spring:message code="ownersdetail.mobileno" /></th>
												<th width="10%"><spring:message code="property.email" /></th>												
												<th width="10%"><spring:message code="ownersdetail.pancard" /></th>
									</tr>
									<tbody>
			 						<tr>
			 						<td> 
			 						<form:input id="assoOwnerName_${d}" path="prevAssessDetail.provisionalAssesmentOwnerDtlDtoList[0].assoOwnerName" class="form-control" disabled="true"/> 
			 						</td> 
									
			 						<td> 
			 						<form:input id="assoGuardianName_${d}" path="prevAssessDetail.provisionalAssesmentOwnerDtlDtoList[0].assoGuardianName" class="form-control " disabled="true" />  
									</td> 
											
			 						<td><form:input id="assoMobileno_${d}" path="prevAssessDetail.provisionalAssesmentOwnerDtlDtoList[0].assoMobileno" class="hasNumber form-control" disabled="true" />   
			 						</td> 
										
									<td><form:input id="emailId_${d}"
										path="prevAssessDetail.provisionalAssesmentOwnerDtlDtoList[0].eMail" class="hasemailclass form-control" disabled="true"/>   
								    </td>	
									<td class="companyDetails"> 
									<form:input id="assoPanno_${d}" path="prevAssessDetail.provisionalAssesmentOwnerDtlDtoList[0].assoPanno" class="form-control" disabled="true" /> 
									</td> 
			 						</tr> 								
									</tbody>
						</table>				
					</c:otherwise>	
					</c:choose>
				 </div>
			
				<!----------------------------------------------Existing Property Address Details-------------------------------------------------------->
			
 				<h4 class="margin-top-0 margin-bottom-10 panel-title">
				<a data-toggle="collapse" href="#propertyAddress"><spring:message code="propertyTax.Mutation.ExistPropDetails"/></a>
				</h4>
				<div class="panel-collapse collapse in" id="propertyAddress">
						<div class="form-group">
						<label for="assAddress" class="col-sm-2 control-label ">Property Address</label>
                      		<div class="col-sm-4">
                       	<form:textarea class="form-control"  id="assAddress" path="prevAssessDetail.assAddress" disabled="true"/>
                  		</div>
							
						<label for="location" class="col-sm-2 control-label "><spring:message code="property.location"/></label>
	              		<div class="col-sm-4"><form:input path="prevAssessDetail.locationName" type="text" id="location" class="form-control" disabled="true"/></div>
      					<input type="hidden" value="${command.prevAssessDetail.locId}" id="locId"/>
     					<input type="hidden" value="${command.orgId}" id="orgId"/>
						<input type="hidden" value="${command.deptId}" id="deptId"/>
						 </div> 
			            <div id="wardZone">
					
						</div>	
							
							
							<%-- <label class="col-sm-2 control-label" for="location">Location</label>
							<div class="col-sm-4">
					 		<form:select path="prevAssessDetail.locId"
											 class="chosen-select-no-results" id="location" disabled="true" >
												<form:option value="">
													select Location
												</form:option>
												<c:forEach items="${command.location}"
													var="lookUp">
													<form:option value="${lookUp.lookUpId}"
														code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
												</c:forEach>
							</form:select> 
							</div> --%>
		              
			                 
	            <div class="form-group">
							<label class="col-sm-2 control-label required-control" for="proAssPincode"><spring:message code="property.pincode"/></label>
							<div class="col-sm-4">
							<form:input class="form-control hasPincode"
				 					path="prevAssessDetail.assPincode" id="proAssPincode" maxlength="6" readonly="true"></form:input>
			            	</div>
			            	
			            <label for="road-type" class="col-sm-2 control-label required-control"><spring:message code="unitdetails.RoadType"/> </label>
				          <div>
				          <c:set var="baseLookupCode" value="RFT" />
						  <apptags:lookupField  items="${command.getLevelData(baseLookupCode)}"
				 							path="prevAssessDetail.propLvlRoadType" cssClass="form-control" 
				 							hasChildLookup="false" hasId="true" showAll="false" 
											selectOptionLabelCode="Select Road Factor" isMandatory="true" disabled="true"/> 
						 </div>
			            	<%-- <label class="col-sm-2 control-label required-control" for="assEmail"><spring:message code="property.email"/></label>
			            	<div class="col-sm-4">
			            	<form:input class="form-control preventSpace"
				 					path="prevAssessDetail.assEmail" id="assEmail" maxlegnth="254" readonly="true"></form:input>
			            	</div> --%>

			            </div>
	            </div> 
					
					
					
					
				<!-----------------------------------------------Transfer Details-------------------------------------------------------------------->
					<h4 class="margin-top-0 margin-bottom-10 panel-title">
					<a data-toggle="collapse" href="#transferDetails">Transfer Details</a>
					</h4>
				 <div class="panel-collapse collapse in" id="transferDetails">
					 <div class="form-group">
							<label class="col-sm-2 control-label required-control">Transfer Type</label>
									<div class="col-sm-4">
									<c:set var="baseLookupCode" value="TFT" /> <form:select path="propTransferDto.transferType"
											 class="form-control changeParameterClass mandColorClass"  data-rule-required="true" disabled="true">
												<form:option value="">
													<spring:message code="property.sel.optn.ownerType" />
												</form:option>
												<c:forEach items="${command.getLevelData(baseLookupCode)}"
													var="lookUp">
													<form:option value="${lookUp.lookUpId}"
														code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
												</c:forEach>
									</form:select>
									</div>
		
							<label class="col-sm-2 control-label required-control">Actual Transfer Date</label>
							<div class="col-sm-4">
							<div class="input-group"> 
									<form:input path="propTransferDto.actualTransferDate" class="lessthancurrdate form-control mandColorClass dateClass" id="actualTransferDate" data-rule-required="true" placeholder="DD/MM/YYYY" readonly="true" autocomplete="off"/>
									<span class="input-group-addon"><i class="fa fa-calendar"></i></span>			
							</div>
							
							</div>
					</div>
					<div class="form-group">
					
						<label class="col-sm-2 control-label required-control" for="marketValue">Market Value</label>
							<div class="col-sm-4">
							<form:input  type="text" class="form-control mandColorClass hasNumber"
				 					path="propTransferDto.marketValue" id="marketValue" readonly="true" data-rule-required="true"></form:input>
							</div>
							
							<label class="col-sm-2 control-label required-control" for="salesDeedValue">Sales Deed Value</label>
							<div class="col-sm-4">
							<form:input  type="text" class="form-control mandColorClass hasNumber"
				 					path="propTransferDto.salesDeedValue" id="salesDeedValue" readonly="true" data-rule-required="true"></form:input>
							</div>
						
					</div> 
					</div> 
					
		<!-------------------------------------------------------New Owner Details On Authorization------------------------------------------------------->			
					
						<h4 class="margin-top-0 margin-bottom-10 panel-title">
							<a data-toggle="collapse" href="#OwnshipDetail">New Owner Details (First owner will be the primary owner)</a>
						</h4>
						
							<div class="panel-collapse collapse in" id="OwnshipDetail">
			
						<div class="form-group">
							<label class="col-sm-2 control-label" for="ownershiptype"><spring:message code="property.ownershiptype" /></label>
							<div class="col-sm-4"><form:input path="propTransferDto.proAssOwnerTypeName"  id="ownershiptype" class="form-control" disabled="true"/>
 							<form:hidden  path="ownershipPrefix"  id="ownershipId" class="form-control"/>
							</div>
			   			 </div>
		   
		    
					<c:choose>
					<c:when test="${command.getOwnershipPrefixNew() eq 'SO'}">
				 	<table id="singleOwnerTable" class="table table-striped table-bordered ">
			        
				        <tr>			                   
				        <th width="20%"><spring:message code="ownersdetail.ownersname" /></th>
						<th width="9%"><spring:message code="ownersdetail.gender" /></th>
						<th width="9%"><spring:message code="ownerdetails.relation" /></th>
						<th width="20%"><spring:message code="ownersdetails.GuardianName" /></th>
						<th width="10%"><spring:message code="ownersdetail.mobileno" /></th>
						<th width="10%"><spring:message code="property.email" /></th>					
						<th width="12%"><spring:message code="ownersdetail.adharno" /></th>
						<th width="10%"><spring:message code="ownersdetail.pancard" />                    	 
				        </tr>
			            <tbody>      		
					      <tr>
							<td>
								<form:input id="assoOwnerName" path="propTransferDto.propTransferOwnerList[0].ownerName" class="form-control" disabled="true"/>
							</td>
														
							<td>
									<form:input id="ownerGender" path="propTransferDto.propTransferOwnerList[0].genderIdDesc"   class="form-control" disabled="true"/>				
							</td>
														
							<td>		
								<form:input id="ownerRelation" path="propTransferDto.propTransferOwnerList[0].relationIdDesc"  class="form-control" disabled="true"/>
							</td>
												
							<td>
								<form:input id="assoGuardianName" path="propTransferDto.propTransferOwnerList[0].guardianName" class="form-control" disabled="true" />   
							</td>
						
							<td>
								<form:input id="assoMobileno" path="propTransferDto.propTransferOwnerList[0].mobileno" class="hasNumber form-control" disabled="true"/>   
							</td>
							
							<td><form:input id="emailId"
										path="propTransferDto.propTransferOwnerList[0].eMail" class="hasemailclass form-control" disabled="true"/>   
							</td>
														
							<td>
								<form:input id="assoAddharno" path="propTransferDto.propTransferOwnerList[0].addharno" class="form-control "  disabled="true"/>
							</td>
							<td>
								<form:input id="assoPanno" path="propTransferDto.propTransferOwnerList[0].panno" class="form-control"  disabled="true"/>
							</td>
						 </tr>
						</tbody>
			   		 </table>
					</c:when>
					 	 	
					 <c:when test="${command.getOwnershipPrefixNew() eq 'JO'}">	
					 <c:set var="a" value='0'/>
					 
								<table id="jointOwnerTable" class="table text-left table-striped table-bordered">
									
											<tr>
												<th width="17%"><spring:message code="ownersdetail.ownersname" /></th>
												<th width="10%"><spring:message code="ownersdetail.gender" /></th>
												<th width="8%" ><spring:message code="ownerdetails.relation" /></th>
												<th width="17%"><spring:message code="ownersdetails.GuardianName" /></th>
												<th width="5%"><spring:message code="ownerdetails.PropertyShare" /></th>	
												<th width="11%"><spring:message code="ownersdetail.mobileno" /></th>
												<th width="10%"><spring:message code="property.email" /></th>																	
												<th width="12%"><spring:message code="ownersdetail.adharno" /></th>
												<th width="10%"><spring:message code="ownersdetail.pancard" /></th>
											</tr>
											<tbody>
											<c:forEach var="ownershipTypeList" items="${command.getPropTransferDto().getPropTransferOwnerList()}">
					            			<tr>
					                		 <td>${ownershipTypeList.ownerName}</td>
					                		 <td>${ownershipTypeList.genderIdDesc}</td>
					                		 <td>${ownershipTypeList.relationIdDesc}</td>
					                		 <td>${ownershipTypeList.guardianName}</td>
					                		 <td>${ownershipTypeList.propertyShare}</td>
					                		 <td>${ownershipTypeList.mobileno}</td>
					                		 <td>${ownershipTypeList.eMail}</td>					                		 
					                		 <td>${ownershipTypeList.addharno}</td>
					                		 <td>${ownershipTypeList.panno}</td>
					            			</tr>
					                		 </c:forEach>
	
											</tbody>
								</table>
					</c:when>
					<c:otherwise>
						<table id="companyDetailTable" class="table text-left table-striped table-bordered">
													
									<tr>
												<th width="25%"><spring:message code="property.NameOf" /> ${command.getOwnershipTypeValue()}</th>
												<th width="25%"><spring:message code="ownersdetail.contactpersonName" /></th>
												<th width="10%"><spring:message code="ownersdetail.mobileno" /></th>
												<th width="10%"><spring:message code="property.email" /></th>											
												<th width="10%"><spring:message code="ownersdetail.pancard" /></th>
									</tr>
									<tbody>
			 						<tr>
			 						<td> 
			 						<form:input id="assoOwnerName_${d}" path="propTransferDto.propTransferOwnerList[0].ownerName" class="form-control" disabled="true"/> 
			 						</td> 
									
			 						<td> 
			 						<form:input id="assoGuardianName_${d}" path="propTransferDto.propTransferOwnerList[0].guardianName" class="form-control " disabled="true" />  
									</td> 
											
			 						<td><form:input id="assoMobileno_${d}" path="propTransferDto.propTransferOwnerList[0].mobileno" class="hasNumber form-control" disabled="true" />   
			 						</td> 
									
									<td><form:input id="emailId_${d}"
										path="propTransferDto.propTransferOwnerList[0].eMail" class="hasemailclass form-control" disabled="true"/>   
									</td>
									<td class="companyDetails"> 
									<form:input id="assoPanno_${d}" path="propTransferDto.propTransferOwnerList[0].panno" class="form-control" disabled="true" /> 
									</td> 
			 						</tr> 								
									</tbody>
						</table>				
					</c:otherwise>	
					</c:choose>
				 </div>			
					
			</div>					
		
			</c:if>
					
			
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
																			validnFunction="CHECK_LIST_VALIDATION_EXTENSION_PDF_DOC_XLS"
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
        
        
	<c:if test="${command.getMutationLevelFlag() eq 'A'}">  
       	<apptags:CheckerAction></apptags:CheckerAction>
		</c:if>

          <div class="text-center padding-top-10">
				<c:if test="${command.getMutationLevelFlag() eq 'A'}">  
			
			        			<button type="button" class="btn btn-success"
							onclick="saveMutationWithoutEdit(this)" id="submit">
							Save Mutation
						</button>
						
					<c:if test="${command.isLastAuthorizer()}"> 
									<button type="button" class="btn btn-success"
							onclick="editMutation(this)" id="submit">
						Edit
						</button>
						</c:if>
			</c:if>
			</div>
			<!--  End button -->
		
					</form:form>

		</div>
	
		</div>
			
</div>
<!-- End of Content -->
		<!-- End Form -->


