<!-- Start JSP Necessary Tags -->
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript"
	src="js/solid_waste_management/BeatMaster.js"></script>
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
			<form:form action="BeatMaster.html"
				name="RouteAndCollectionPointMaster"
				id="RouteAndCollectionPointMasterId" class="form-horizontal">
				<jsp:include page="/jsp/tiles/validationerror.jsp" />
				<div class="error-div alert alert-danger alert-dismissible"
					id="errorDivId" style="display: none;">
					<button type="button" class="close" onclick="closeOutErrBox()"
						aria-label="Close">
						<span aria-hidden="true">&times;</span>
					</button>
					<span id="errorId"></span>
				</div>
				<div class="panel-group accordion-toggle"
					id="accordion_single_collapse">
					<div class="panel panel-default">
						<div class="panel-heading">
							<h4 class="panel-title">
								<a data-target="#a1" data-toggle="collapse" class="collapsed"
									data-parent="#accordion_single_collapse" href="#collapse1">
									<spring:message code="route.master.heading" text="Beat Master" />
								</a>
							</h4>
						</div>
						<div id="a1" class="panel-collapse collapse in">
							<div class="panel-body">
								<div class="form-group">
									<label class="control-label col-sm-2 required-control"
										for="RouteNo"><spring:message
											code="Collection.beat.no" text="Beat No." /></label>
									<div class="col-sm-4">
										<form:input path="BeatMasterDTO.beatNo"
											class="form-control mandColorClass hasNumber" id="RouteNo"></form:input>
									</div>
									<label class="control-label col-sm-2 required-control"
										for="RouteName"><spring:message
											code="Collection.beat.name" text="Beat Name" /></label>
									<div class="col-sm-4">
										<form:input name="" path="BeatMasterDTO.beatName" type="text"
											class="form-control mandColorClass" id="RouteName"></form:input>
									</div>
								</div>
								<div class="form-group">
									<label class="control-label col-sm-2 " for="StartingPoint"><spring:message
											code="route.master.start.point" text="Starting Point" /></label>
									<div class="col-sm-4">
										<form:select path="BeatMasterDTO.beatStartPoint"
											cssClass="form-control chosen-select-no-results "
											id="startPoint" data-rule-required="true">
											<form:option value="">
												<spring:message code='master.selectDropDwn' />
											</form:option>
											<c:forEach items="${command.locList}" var="lookUp">
												<form:option value="${lookUp.locId}" code="">${lookUp.locNameEng}</form:option>
											</c:forEach>
										</form:select>
									</div>
									<label class="control-label col-sm-2 " for="EndPoint"><spring:message
											code="route.master.end.point" text="End Point" /></label>
									<div class="col-sm-4">
										<form:select path="BeatMasterDTO.beatEndPoint"
											cssClass="form-control chosen-select-no-results "
											id="endPoint" data-rule-required="true">
											<form:option value="">
												<spring:message code='master.selectDropDwn' />
											</form:option>
											<c:forEach items="${command.locList}" var="lookUp">
												<form:option value="${lookUp.locId}" code="">${lookUp.locNameEng}</form:option>
											</c:forEach>
										</form:select>
									</div>
								</div>
								<div class="form-group">
									<label for="text-1514452710761"
										class="col-sm-2 control-label "><spring:message
											code="route.master.total.distance" text="Total Distance " /></label>
									<div class="col-sm-4">
										<div class="input-group col-sm-12 ">
											<form:input type='text' path="BeatMasterDTO.beatDistance"
												name="" id="totalDistanceId"
												cssClass='form-control  text-right decimal'></form:input>
											<span class="input-group-addon"><spring:message
													code="swm.kilometer" text="KiloMeter" /></span>
										</div>
									</div>
									<label class="control-label col-sm-2 " for="VehicleType"><spring:message
											code="route.master.coll.mode" text="Collection Mode" /></label>
									<c:set var="baseLookupCode" value="VCH" />
									<apptags:lookupField
										items="${command.getLevelData(baseLookupCode)}"
										path="BeatMasterDTO.beatVeType" cssClass="form-control "
										isMandatory="true" hasId="true"
										selectOptionLabelCode="selectdropdown" />
								</div>
								<div class="form-group">
									<label class="control-label col-sm-2 required-control"
										for="NearestDisposalSite"><spring:message
											code="route.master.nearest.Disposal.site"
											text="Nearest Disposal Site" /></label>
											
									<div class="col-sm-4">
										<form:select path="BeatMasterDTO.deId"
											cssClass="form-control chosen-select-no-results mandColorClass"
											id="nrDisName" data-rule-required="true">
											<form:option value="">
												<spring:message code='master.selectDropDwn' />
											</form:option>
											<c:forEach items="${command.mrfMasterList}" var="lookUp">
												<form:option value="${lookUp.mrfId}" code="">${lookUp.mrfPlantName}</form:option>
											</c:forEach>
										</form:select>
									</div>
									<label class="control-label col-sm-2 "
										for="DistanceFromDisposalSite"><spring:message
											code="route.master.distance.diposal.site"
											text="Distance From Disposal Site" /></label>
									<div class="col-sm-4">
										<div class="input-group col-sm-12 ">
											<form:input type="text" path="BeatMasterDTO.beatDistDes"
												cssClass='form-control  text-right decimal'
												id="DistancesiteId"></form:input>
											<span class="input-group-addon"><spring:message
													code="swm.kilometer" text="KiloMeter" /></span>
										</div>
									</div>
								</div>
				<div class="form-group">				
				
					<label class="col-sm-2 control-label" for=""><spring:message
							code="employee.verification.status" text="Status" /> </label>
					<div class="col-sm-4">
						<label class="radio-inline "> <form:radiobutton
								id="status1" path="BeatMasterDTO.beatActive" value="Y"
								checked="checked" /> <spring:message code="swm.Active"
								text="Active" />
						</label> <label class="radio-inline "> <form:radiobutton
								id="status2" path="BeatMasterDTO.beatActive" value="N" /> <spring:message
								code="swm.Inactive" text="Inactive" />
						</label>
					</div>
				</div>
				<div class="text-center padding-top-20">
									<table class="table table-bordered table-striped"
										id="id_BeatMaster">
										<thead>
											<tr>
												<th scope="col" width="1%"><spring:message
														code="route.collection.type" text="Waste Generated Type" /><i class="text-red-1">*</i> </th>
												<th scope="col" width="1%"><spring:message code="swm.collectionCount"
														text="Collection Unit Count" /><i class="text-red-1">*</i> </th>
												<th scope="col" width="1%"><spring:message code="swm.wetAssumedQnt"
														text="Assumed Quantity (Wet)" /><i class="text-red-1">*</i> </th>
												<th scope="col" width="1%"><spring:message code="swm.dryAssumedQnt"
														text="Assumed Quantity(Dry)" /><i class="text-red-1">*</i> </th>
												<th scope="col" width="1%"><spring:message code="swm.hzrdsAssumedQnt"
														text="Assumed Quantity(Hazardous)" /><i class="text-red-1">*</i> </th>

											</tr>
										</thead>
										<tbody>
											<tr>
												<td><c:set var="baseLookupCode" value="COT" /> <apptags:lookupField
														items="${command.getLevelData(baseLookupCode)}" path="BeatMasterDTO.areaType"
														cssClass="form-control required-control"
														isMandatory="true" disabled=""
														selectOptionLabelCode="selectdropdown" hasId="true"
														hasTableForm="true" /></td>
												<td><form:input path="BeatMasterDTO.collCount"
														cssClass="form-control  mandColorClass hasNumber text-right"
														onchange="" id="collCount"
														disabled="${command.saveMode eq 'V' ? true : false }" /></td>
												<td>
													<div class="input-group ">
														<form:input path="BeatMasterDTO.dryAssQty"
															cssClass="form-control  mandColorClass hasDecimal text-right"
															onchange="" id="dryAssQty" disabled="" />
														<span class="input-group-addon"><spring:message
																code="swm.kgs" text="Kilograms" /></span>
													</div>
												</td>
												<td>
													<div class="input-group  ">
														<form:input path="BeatMasterDTO.wetAssQty"
															cssClass="form-control  mandColorClass hasDecimal text-right"
															onchange="" id="wetAssQty" disabled="" />
														<span class="input-group-addon"><spring:message
																code="swm.kgs" text="Kilograms" /></span>
													</div>
												</td>
												<td>
													<div class="input-group  ">
														<form:input path="BeatMasterDTO.hazAssQty"
															cssClass="form-control  mandColorClass hasDecimal text-right"
															onchange="" id="hazAssQty" disabled="" />
														<span class="input-group-addon"><spring:message
																code="swm.kgs" text="Kilograms" /></span>
													</div>
												</td>
											</tr>
										</tbody>
									</table>
								</div>

							</div>
						</div>
					</div>
				</div>
				<div class="text-center padding-top-10">
					<button type="button" class="btn btn-success"
						onclick="saveRouteMasterForm(this);">
						<spring:message code="solid.waste.submit" text="Submit" />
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
							class=" col-sm-8 text-red text-bold text-small"
							for=""><spring:message code="swm.note"
								text="Please Note: Start Location and End Location must have latitude and longitude define in location master" /></label>

					</div>
				</div>

			</form:form>
		</div>
	</div>
</div>