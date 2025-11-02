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
<!-- <script type="text/javascript" src="js/water/meter_reading.js"></script> -->




<!-- Start Content here -->
<div class="content animated slideInDown">
<span class="btn-group dropleft pull-right hidden-xs hidden-sm">
		<button type="button" title="Scroll" class="btn dropdown-toggle padding-left-10 padding-right-10" data-toggle="dropdown" aria-haspopup="true" aria-expanded="false" id="dropdown-button">
		<i class="fa fa-angle-double-down down-arrow" aria-hidden="true"></i></button>
		<span class="dropdown-menu" aria-labelledby="dropdown-button">
			<!-- Dropdown menu links -->
			<a class="dropdown-item" href="#section1">Meter Reading Details</a>
		</span>
	</span>
	<!-- Start info box -->
	<div class="widget">
		<div class="widget-header">
			<h2><spring:message code="water.reading.validation"/></h2>
		</div>
		<div class="widget-content padding">
			 
			<form:form id="cCnAndMeterReadingDetail" name="cCnAndMeterReadingDetail" class="form-horizontal form" action="MeterReading.html" method="post">
				<h4>CCN Details</h4>
				<div class="form-group">
					<label for="" class="col-sm-2 control-label"><spring:message code="water.consumerName"/></label>
					<div class="col-sm-4">
						<p class="padding-top-5">
						<form:input path="csmrInfo.csName" id="csName" class="form-control"   
								             readonly="true"/> </p>
					</div>
					<label for="" class="col-sm-2 control-label"><spring:message code="water.ccn"/></label>
					<div class="col-sm-4">
						<p class="padding-top-5"><form:input path="csmrInfo.csCcn" id="csCCn" class="form-control"   
								             readonly="true"/> </p>
					</div>
				</div>
				<div class="form-group">
					<label for="" class="col-sm-2 control-label"><spring:message
							code="water.binder" /> </label>
					<div class="col-sm-4">
						<p class="padding-top-5">
							<form:input path="csmrInfo.csCodDwzId2" id="binder"
								class="form-control" readonly="true" />
						</p>
					</div>


					<label for="" class="col-sm-2 control-label"><spring:message
							code="watre.Location" /></label>
					<div class="col-sm-4">
						<p class="padding-top-5">
						<p class="padding-top-5">
							<form:input path="csmrInfo.locName" id="locName"
								class="form-control" readonly="true" />
						</p>
					</div>

				</div>
				<div class="form-group">
					<label for="" class="col-sm-2 control-label"><spring:message code="water.folio"/></label>
					<div class="col-sm-4">
						<p class="padding-top-5">
						<form:input path="csmrInfo.csCodDwzId3" id="folio" class="form-control"   
								             readonly="true"/></p>
					</div>
					<!-- <label for="" class="col-sm-2 control-label">Site Address</label>
					<div class="col-sm-4">
						<p class="padding-top-5">Gokul Niwass Chowpatty, Sea Face Road, Mumbai 400007</p>
					</div> -->
				</div>
				<div class="form-group">
					<label for="" class="col-sm-2 control-label"><spring:message code="water.water.requirement"/> </label>
					<div class="col-sm-4">
						<%--  <p class="padding-top-5"><form:input path="csmrInfo.csEsWaterReq" id="waterReq" class="form-control"   
								             readonly="true"/> </p> --%>
						<fmt:formatNumber var="csEsWaterReq"
										value="${command.csmrInfo.csEsWaterReq}" pattern="#"></fmt:formatNumber>
								<p class="padding-top-5"><form:input id="csEsWaterReq" path=""
										value="${csEsWaterReq}" class="form-control"
															readonly="true" /></p>			             
					</div>
					<label for="" class="col-sm-2 control-label"><spring:message code="water.discharge.capacity"/></label>
					<div class="col-sm-4">
					<%-- <p class="padding-top-5"><form:input path="csmrInfo.csDisCap" id="disCap" class="form-control"   
								             readonly="true"/></p> --%>		
							<fmt:formatNumber var="csDisCap"
										value="${command.csmrInfo.csDisCap}" pattern="#"></fmt:formatNumber>
							<p class="padding-top-5"><form:input id="csDisCap" path="" value="${csDisCap}"
													class="form-control" readonly="true" /></p>							             
					</div>
				</div>
				<div class="form-group">
					<label for="" class="col-sm-2 control-label"><spring:message code="water.connection.size"/></label>
					<div class="col-sm-4">
						<p class="padding-top-5"><form:input path="csmrInfo.csCcnSize" id="ccnSize" class="form-control"   
								             readonly="true"/></p>
					</div>
					<label for="" class="col-sm-2 control-label"><spring:message code="water.group.code"/></label>
					<div class="col-sm-4">
						<p class="padding-top-5"><form:input path="csmrInfo.groupCode" id="groupCode" class="form-control"   
								             readonly="true"/></p>
					</div>
				</div>
				<div class="form-group">
					<!-- <label for="" class="col-sm-2 control-label">Rate(Rs/Kl)</label>
					<div class="col-sm-4">
						<p class="padding-top-5">5.09</p>
					</div> -->
					<label for="" class="col-sm-2 control-label"><spring:message code="water.sewarage"/></label>
					<div class="col-sm-4">
						<p class="padding-top-5"><form:input path="csmrInfo.csSewrageId" id="sewrageId" class="form-control"   
								             readonly="true"/></p>
					</div>
				</div>
				<div class="form-group">
					<label for="" class="col-sm-2 control-label"><spring:message code="water.bill.frequency"/> </label>
					<div class="col-sm-4">
						<p class="padding-top-5"><form:input path="csmrInfo.frequency" id="frequencyId" class="form-control"   
								             readonly="true"/></p>
					</div>
					<label for="" class="col-sm-2 control-label"><spring:message code="water.meter.ownerShip"/> </label>
					<div class="col-sm-4">
						<p class="padding-top-5"><form:input path="csmrInfo.mmOwnerShip" id="mtrOwnerShip" class="form-control"   
								             readonly="true"/></p>
					</div>
				</div>
				<div class="form-group">
					<label for="" class="col-sm-2 control-label"><spring:message code="water.meter.make"/> </label>
					<div class="col-sm-4">
						<p class="padding-top-5">
						<form:input path="csmrInfo.mmMake" id="mtrMake" class="form-control"   
								             readonly="true"/></p>
					</div>
					<label for="" class="col-sm-2 control-label"><spring:message code="water.no.of.flats"/> </label>
					<div class="col-sm-4">
						<p class="padding-top-5"><form:input path="csmrInfo.noOfFlats" id="noOfFlats" class="form-control"   
								             readonly="true"/></p>
					</div>
				</div>
				<div class="form-group">
					<label for="" class="col-sm-2 control-label"><spring:message code="water.c10.value"/> </label>
					<div class="col-sm-4">
						<p class="padding-top-5"><form:input path="csmrInfo.csQuotaKl" id="csQuota" class="form-control"   
								             readonly="true"/></p>
					</div>
				</div>
				<div class="form-group">
					<label for="" class="col-sm-2 control-label">Rate Charge </label>
					<div class="col-sm-4">
						<p class="padding-top-5"><form:input path="rateCharge" id="rateCharge" class="form-control"   
								             readonly="true"/></p>
					</div>
					<label for="" class="col-sm-2 control-label">Rate Code </label>
					<div class="col-sm-4">
						<p class="padding-top-5"><form:input path="csmrInfo.rateCode" id="rateCode" class="form-control"   
								             readonly="true"/></p>
					</div>
					<label for="" class="col-sm-2 control-label">Ccn Category </label>
					<div class="col-sm-4">
						<p class="padding-top-5"><form:input path="csmrInfo.ccnCategoryDesc" id="ccnCategoryDesc" class="form-control"   
								             readonly="true"/></p>
					</div>
					<label for="" class="col-sm-2 control-label">Ccn Status </label>
					<div class="col-sm-4">
						<p class="padding-top-5"><form:input path="csmrInfo.csCcnStatus" id="csCcnStatus" class="form-control"   
								             readonly="true"/></p>
					</div>
				</div>
				<div class="form-group">
					<label for="" class="col-sm-2 control-label">Site Address</label>
					<div class="col-sm-4">
						<p class="padding-top-5">
						<form:input path="csmrInfo.address.csCcnSite" id="address" class="form-control"
											readonly="true"/></p>
					</div>
				</div>
				 <section id="section1">
					<h4><spring:message code="water.meter.details"/></h4>
					<div class="table-responsive">
						<table class="table table-bordered text-center" id="myTable">
							<thead>
								<tr>
									<th class="text-center"><spring:message code="water.lst.rdg.date" text=""/> </th>
									<th class="text-center"><spring:message code="water.lst.rdg"/> </th>
									<th class="text-center"><spring:message code="water.currentrdgDate"/></th>
									<th class="text-center"><spring:message code="water.current.reading"/></th>
									<th class="text-center"><spring:message code="water.meter.status"/></th>
									<th class="text-center"><spring:message code="water.gap"/></th>
									<th class="text-center"><spring:message code="water.No.Days"/></th>
									<th class="text-center"><spring:message code="water.consumption"/> </th>
									<%-- <th class="text-center"><spring:message code="water.bill.consumption"/> </th> --%>
									<th class="text-center"><spring:message code="water.charge"/> </th>
									<th class="text-center"><spring:message code="water.perday.consumption"/> </th>
								</tr>
							</thead>
							<tbody>
							<c:forEach items="${command.meterList}" var="data" 
								varStatus="status">  
								<tr>
									<td><form:input path="meterList[${status.index}].prevDate"
									 type="text" class="form-control disablefield" readonly="true"></form:input></td>
									<td>
									 <fmt:formatNumber type="number" maxFractionDigits="0" value="${command.meterList[status.index].cmrPrevRdg}" var="cmrPrevRdg" />
									<form:input path="" value="${cmrPrevRdg}"
									 type="text" class="form-control disablefield" readonly="true"></form:input>  </td>
									<td><form:input path="meterList[${status.index}].cmrLstDate"
									 type="text" class="form-control disablefield" readonly="true"></form:input> </td>
									 <fmt:formatNumber type="number" maxFractionDigits="0" value="${command.meterList[status.index].cmrLstRdg}" var="cmrLstRdg" />
									<td><form:input path="" value="${cmrLstRdg}"
									 type="text" class="form-control disablefield" readonly="true"></form:input> </td>
									<td><form:input path="meterList[${status.index}].prevMtrStatus"
									 type="text" class="form-control disablefield" readonly="true"></form:input> </td>
									<td><form:input path="meterList[${status.index}].cpdGap"
									 type="text" class="form-control disablefield" readonly="true"></form:input> </td>
									<td><form:input path="meterList[${status.index}].cmrNoOfDays"
									 type="text" class="form-control disablefield" readonly="true"></form:input> </td>
									 <fmt:formatNumber type="number" maxFractionDigits="0" value="${command.meterList[status.index].cmrConsumption}" var="cmrConsumption" />
									<td><form:input path="" value="${cmrConsumption}"
									 type="text" class="form-control disablefield" readonly="true"></form:input> </td>
									<%-- <td><form:input path=""
									 type="text" class="form-control disablefield"  readonly="true"></form:input> </td> --%>
									 <fmt:formatNumber type="number" maxFractionDigits="0" value="${command.meterList[status.index].waterCharges}" var="waterCharges" />
									<td><form:input path="" value="${waterCharges}"
									 type="text" class="form-control disablefield" readonly="true"></form:input> </td>
									 <fmt:formatNumber type="number" maxFractionDigits="4" minFractionDigits="4" value="${command.meterList[status.index].cmrPerDayConsumption}" var="cmrPerDayConsumption" />
									<td><form:input path="" value="${cmrPerDayConsumption}"
									 type="text" class="form-control disablefield" readonly="true"></form:input> </td>
								</tr>
								 </c:forEach>
							</tbody>
						</table>
					</div>
				</section>  
			</form:form>
		</div>
		 
		<!-- End of info box -->
	</div>
</div>


 