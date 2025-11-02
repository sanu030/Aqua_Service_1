<!-- Start JSP Necessary Tags -->
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/property/viewPropertyDetails.js"></script>

<!-- End JSP Necessary Tags -->

<!-- Start breadcrumb Tags -->
<apptags:breadcrumb></apptags:breadcrumb>
<!-- End breadcrumb Tags -->

<div class="content">
	<div class="widget">
	<div class="widget-header">
				<h2><strong>View Property Details</strong></h2>				
				<div class="additional-btn">
					<apptags:helpDoc url="ViewPropertyDetail.html"></apptags:helpDoc>	
				</div>
	</div>

	<div class="widget-content padding">
	
		<div class="mand-label clearfix">
			<span>Enter Property No <i class="text-red-1">OR</i> Old Property No <i class="text-red-1">OR</i> Mobile No
			<i class="text-red-1">OR</i> Owner Name<i class="text-red-1">OR</i> ward/Zone <i class="text-red-1">OR</i>Location
			</span>
		</div>
 		
		<!-- Start Form -->
		<form:form action="ViewPropertyDetail.html"
					class="form-horizontal form" name="ViewPropertyDetail"
					id="ViewPropertyDetail">	
			<jsp:include page="/jsp/tiles/validationerror.jsp" />
			<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv"></div>
		<div class="form-group">
				
				<apptags:input labelCode="property.ChangeInAss.EnterPropertyNo" path="searchDto.proertyNo" cssClass="preventSpace" placeholder="Please enter property no"></apptags:input>
				<apptags:input labelCode="property.ChangeInAss.oldpid" path="searchDto.oldPid" cssClass="preventSpace" placeholder="Please enter old property no"></apptags:input>
				

		</div>
			
			<strong><p class="text-center text-small padding-bottom-10 text-red-1 "><spring:message code="property.OR"></spring:message></p></strong>
	
			<div class="form-group" >
				<apptags:input labelCode="property.OwnerName" path="searchDto.ownerName" cssClass="preventSpace" placeholder="Please enter owner Name"></apptags:input>
				<apptags:input labelCode="ownersdetail.mobileno" path="searchDto.mobileno" cssClass="preventSpace" placeholder="Please enter mobile no"></apptags:input>
			
			</div>
			
			<strong><p class="text-center text-small padding-bottom-10 text-red-1 "><spring:message code="property.OR"></spring:message></p></strong>
			
			<div class="form-group wardZone">

									<apptags:lookupFieldSet baseLookupCode="WZB" hasId="true"
										showOnlyLabel="false"
										pathPrefix="searchDto.assWard" isMandatory="true"
										hasLookupAlphaNumericSort="true"
										hasSubLookupAlphaNumericSort="true"
										cssClass="form-control required-control " showAll="false"
										showData="true" />
								</div>
			
			<div class="form-group Loc">
									<apptags:select cssClass="chosen-select-no-results"
										labelCode="property.location" items="${command.location}"
										path="searchDto.locId" isMandatory="true"
										isLookUpItem="true" selectOptionLabelCode="select Location">
									</apptags:select>

								</div>
			
			
		
			<div class="text-center padding-bottom-10">
						<button type="button" class="btn btn-blue-2" id="serchBtn"
									onclick="SearchButton(this)">
						<i class="fa fa-search"></i><spring:message code="property.changeInAss.Search"/>
						</button> 	
						
						<button type="button" class="btn btn-blue-2" 
									onclick="Reset()">Reset
						</button>
			</div>
			
			
			<apptags:jQgrid id="ViewPropertyDetails"
					url="ViewPropertyDetail.html?SEARCH_GRID_RESULTS" mtype="post"
					gridid="gridViewPropertyDetail"
					colHeader="propertydetails.PropertyNo.,propertydetails.oldpropertyno,property.OwnerName,Mobile Number"
					colModel="[
								{name : 'proertyNo',index : 'proertyNo',editable : false,sortable : true,search : true, align : 'center'},
								{name : 'oldPid',index : 'oldPid',editable : false,sortable : true,search : true, align : 'center'},
								{name : 'ownerName',index : 'ownerName',editable : false,sortable : false,search : true, align : 'center'},
								{name : 'mobileno',index : 'mobileno',editable : false,sortable : false,search : false, align : 'center'}								
								]"
					height="200" caption="" isChildGrid="false" hasActive="false"
					hasViewDet="true" hasEdit="false" hasDelete="false"
					loadonce="false" sortCol="rowId" showrow="true" />
						
					
			
			
		</form:form>
	</div>
	</div>
</div>