<!-- Start JSP Necessary Tags -->
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript"
	src="js/solid_waste_management/populationMaster.js"></script>
<%
    response.setContentType("text/html; charset=utf-8");
%>
<style>
.input-group-field {
	display: table-cell;
	width: 114px;
}
</style>
<!-- Start Content here -->
<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>
				<spring:message code="route.master.route.maste" text="Route Master" />
			</h2>
			<apptags:helpDoc url="BeatMaster.html" />
		</div>
		<div class="widget-content padding">
			<div class="mand-label clearfix">
				<span><spring:message code="population.master.mand"
						text="Field with" /><i class="text-red-1">*</i> <spring:message
						code="population.master.mand.field" text="is mandatory" /> </span>
			</div>
			<form:form action="" name="" id="" class="form-horizontal">
				<div class="form-group">
					<label class="control-label col-sm-2" for="RouteNo"><spring:message
							code="Collection.master.route.no" text="Route No." /></label>
					<div class="col-sm-4">
						<form:input name="" path="" type="text" class="form-control"
							id="RouteNo"></form:input>
					</div>
					<label class="control-label col-sm-2 required-control"
						for="RouteName"><spring:message
							code="Collection.master.route.name" text="Route Name" /></label>
					<div class="col-sm-4">
						<form:input name="" path="" type="text" class="form-control"
							id="RouteName"></form:input>
					</div>
				</div>
				<div class="form-group">
					<label class="control-label col-sm-2 required-control"
						for="Location"><spring:message
							code="route.master.location" text="Location" /></label>
					  <div class="col-sm-4">
						<form:input name="" path="" type="text" class="form-control"
							id="Location"></form:input>
					</div>
				</div>
				<div class="form-group">
					<label class="control-label col-sm-2 required-control"
						for="StartingPoint"><spring:message
							code="route.master.start.point" text="Starting Point" /></label>
					<div class="col-sm-4">
						<form:select name="" path=""
							class="chosen-select-no-results  form-control" id="StartingPoint">
							<form:option value="Select" code="solid.waste.select"></form:option>
						</form:select>
					</div>
					<label class="control-label col-sm-2 required-control"
						for="EndPoint"><spring:message
							code="route.master.end.point" text="End Point" /></label>
					<div class="col-sm-4">
						<form:select name="" path=""
							class="chosen-select-no-results  form-control" id="EndPoint">
							<form:option value="Select" code="solid.waste.select"></form:option>
						</form:select>
					</div>
				</div>
				<div class="form-group">
					<label for="text-1514452710761" class="col-sm-2 control-label"><spring:message
							code="route.master.total.distance" text="Total Distance " /></label>
					<div class="col-sm-4">
						<div class="input-group col-sm-12 ">

							<form:input type='text' path="" name="" id=""
								class='form-control '></form:input>
							<div class='input-group-field'>
								<form:select class='form-control mandColorClass' name="" path="">
									<form:option value="Select" code="solid.waste.select"></form:option>
									<form:option value="" code=""></form:option>
								</form:select>
							</div>
						</div>
					</div>
					<label class="control-label col-sm-2 required-control"
						for="VehicleType"><spring:message
							code="route.master.vehicle.type" text="Vehicle Type" /></label>
					<div class="col-sm-4">
						<form:select name="" path=""
							class="chosen-select-no-results  form-control" id="VehicleType">
							<form:option value="Select" code="solid.waste.select"></form:option>
							<form:option value="" code=""></form:option>
						</form:select>
					</div>
				</div>
				<div class="form-group">
					<label class="control-label col-sm-2 required-control"
						for="NearestDisposalSite"><spring:message
							code="route.master.nearest.Disposal.site"
							text="Nearest Disposal Site" /></label>
					<div class="col-sm-4">
						<form:select name="" path=""
							class="chosen-select-no-results  form-control"
							id="NearestDisposalSite">
							<form:option value="Select" code="solid.waste.select"></form:option>
							<form:option value="" code=""></form:option>
						</form:select>
					</div>
					<label class="control-label col-sm-2 required-control"
						for="DistanceFromDisposalSite"><spring:message
							code="route.master.distance.diposal.site"
							text="Distance From Disposal Site" /></label>
					<div class="col-sm-4">
						<div class="input-group col-sm-12 ">
							<form:input type="text" path="" class="form-control"
								id="DistanceFromDisposalSite"></form:input>
							<div class='input-group-field'>
								<form:select name="" path="" class="form-control mandColorClass"
									id="DistanceFromDisposalSite">
									<form:option value="Select" code="solid.waste.select"></form:option>
									<form:option value="Kms" code=""></form:option>
									<form:option value="Metres" code=""></form:option>
								</form:select>
							</div>
						</div>
					</div>
				</div>
				<div class="form-group">
					<label class="col-sm-2 control-label required-control" for=""><spring:message
							code="route.master.area.type" text="Area Type" /> </label>
							
					<apptags:lookupField items="${command.getLevelData('ARE')}" path="RouteMasterDTO.areaType"
						cssClass="form-control" selectOptionLabelCode="Select"
						hasId="true" isMandatory="true" />
				
					<label class="col-sm-2 control-label" for=""><spring:message
							code="employee.verification.status" text="Status" /> </label>
					<div class="col-sm-4">
						<label class="radio-inline "> <form:radiobutton
								id="status1" path="RouteMasterDTO.roActive" value="Y"
								disabled="true" checked="checked" /> <spring:message
								code="swm.Active" text="Active" />
						</label> 
						<label class="radio-inline "> <form:radiobutton
								id="status2" path="RouteMasterDTO.roActive" value="N"
								disabled="true" /> <spring:message code="swm.Inactive"
								text="Inactive" />
						</label>
					</div>
				</div>
				<div class="text-center padding-top-10">
					<button type="submit" class="btn btn-success"
						onclick="saveRouteMasterForm();">
						<spring:message code="solid.waste.submit" text="Submit"></spring:message>
					</button>
					<button type="Reset" class="btn btn-warning">
						<spring:message code="solid.waste.reset" text="Reset"></spring:message>
					</button>
					<button type="button" class="button-input btn btn-danger"
						name="button-Cancel" value="Cancel" style=""
						onclick="backRouteMasterForm();" id="button-Cancel">
						<spring:message code="solid.waste.back" text="Back" />
					</button>
				</div>
				<div class="form-group">
					<div class=" padding-top-10">
						<label
							class="control-label col-sm-8 text-red text-bold text-small"
							for=""><spring:message code="swm.note"
								text="Please Note: Start Location and End Location must have latitude and longitude define in location master" /></label>

					</div>
				</div>
			</form:form>
		</div>
	</div>
</div>