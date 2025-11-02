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
<script type="text/javascript" src="js/property/Bifurcation.js" ></script>   
<script type="text/javascript" src="js/property/ownershipDetailsForm.js"></script>
<script src="js/property/selfAssessment.js" type="text/javascript"></script>


<div id="validationDiv">

<!-- Start breadcrumb Tags -->
<apptags:breadcrumb></apptags:breadcrumb>
<!-- End breadcrumb Tags -->

<!-- Start Content here -->
<div class="content">
	<!-- Start Main Page Heading -->
	<div class="widget">
	<div class="widget-header">
				<h2><strong><spring:message code="" text="Bifurcation"/></strong></h2>				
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
			<span><spring:message code="property.changeInAss"/>
			</span>
		</div>
		<!-- End mand-label -->
		
		<!-- Start Form -->
		<form:form action="BifurcationForm.html"
					class="form-horizontal form" name="BifurcationFormSearch"
					id="BifurcationFormSearch">	
			<jsp:include page="/jsp/tiles/validationerror.jsp" />
			<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv"></div>
			<input type="hidden" id="ownershipCode" />
			
			<c:if test="${command.provisionalAssesmentMstDto.assActive ne 'A' && command.getAssType() ne 'A'}">
<%-- 			<div class="padding-10"><strong><i><spring:message code="property.EnterDetailstosearchproperty" /></i></strong></div> --%>
			<!-- Start Each Section -->
			<div class="form-group">
					<apptags:input labelCode="New Property Number"  path="provisionalAssesmentMstDto.assNo"></apptags:input>
                   <apptags:input labelCode="Old Property Number"   path="provisionalAssesmentMstDto.assOldpropno"></apptags:input>
                   	<!-- Start button -->
                   	<div class="text-center padding-15 clear">                   	
                   	<button type="button" class="btn btn-warning" onclick="SearchButton(this)"><spring:message code="property.search" text="" /></button>
                   	</div>
                   	<!-- End button -->	
			</div> 
			</c:if>
			<!-- End Each Section -->
			<c:if test="${command.provisionalAssesmentMstDto.assActive eq 'A' }">
			
			<div class="form-group">
		<label class="col-sm-2 control-label required-control"><spring:message code="" text="Parent Property Number"/></label>
		<div class="col-sm-4">
			<form:input path="" class="form-control"  value="${command.provisionalAssesmentMstDto.parentProp}" data-rule-required="true" readonly="true" />
			</div>
			</div>
			
			
			<div class="panel-group accordion-toggle"
						id="accordion_single_collapse">
						
					<div class="accordion-toggle ">
						<h4 class="margin-top-0 margin-bottom-10 panel-title">
							<a data-toggle="collapse" href="#OwnshipDetail"><spring:message
									code="property.Ownershipdetail" /></a>
						</h4>
						<div class="panel-collapse collapse in" id="OwnshipDetail">
							<div class="form-group">
								<label class="col-sm-2 control-label required-control"
									for="OwnershipDetail"><spring:message
										code="property.ownershiptype" /></label>
									<div class="col-sm-4">
									<c:set var="baseLookupCode" value="OWT" /> <form:select path="provisionalAssesmentMstDto.assOwnerType"
											onchange="getOwnerTypeDetails()" class="form-control mandColorClass" id="ownerTypeId" data-rule-required="true">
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
							</div>
						</div>
						<form:hidden path="selfAss" id="selfAss"/>
					</div>
					<div id="owner">
					
					</div>					
						
						<jsp:include page="/jsp/property/BifurcationPropertyDetailsForm.jsp"></jsp:include>
						
						<jsp:include page="/jsp/property/BifurcationAddressForm.jsp"></jsp:include>
			
						<div class="accordion-toggle">
	<h4 class="margin-top-0 margin-bottom-10 panel-title">
		<a data-toggle="collapse" href="#BuildingDetails"><spring:message
				code="property.buildingdetails" /></a>
	</h4>
	<div class="panel-collapse collapse in" id="BuildingDetails">
		<div class="form-group">
		<label class="col-sm-2 control-label required-control"><spring:message code="property.DateOfEffect"/></label>
		<div class="col-sm-4">
		<div class="input-group"> 
		<form:input path="provisionalAssesmentMstDto.assAcqDate" class="lessthancurrdate form-control mandColorClass dateClass" id="proAssAcqDate"  data-rule-required="true" placeholder="DD/MM/YYYY" autocomplete="off"/>
		<span class="input-group-addon"><i class="fa fa-calendar"></i></span>
		<form:hidden path="leastFinYear" id="minFinancialYear"/>	
		</div>
		</div>
		<div>
		<apptags:lookupFieldSet cssClass="form-control required-control"
					baseLookupCode="PTP" hasId="true" pathPrefix="provisionalAssesmentMstDto.assPropType"  
					hasLookupAlphaNumericSort="true"
					hasSubLookupAlphaNumericSort="true" showAll="false" isMandatory="true"/>
		</div>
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
</div>

						
			<jsp:include page="/jsp/property/BifurcationUnitDetailsForm.jsp"></jsp:include>
			
			
			
				<div class="text-center padding-10">
				<button type="button" class="btn btn-success"
				onclick="getBuferCheckList(this)" id="checkListBifu"><spring:message code="unit.proceed"/></button>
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
			<c:if test="${command.getAssType() eq 'BIF'}">  
				<button type="button" class="btn btn-success"
				onclick="proceed(this)" id="proceedBifu"><spring:message code="unit.proceed"/></button>
				</c:if>
			<c:if test="${command.getAssType() eq 'A'}">  
			<button type="button" class="btn btn-success"
				onclick="compareBeforeAfterAuthBifurcation(this)" id="btnCompare">Proceed to Compare</button>
			</c:if>
			</div>
			</c:if>
			<!--  End button -->
			
			
		</form:form>
		<!-- End Form -->
		</div>
		<!-- End Widget Content here -->
		</div>
		<!-- End Widget  here -->							
</div>
<!-- End of Content -->
</div>

