<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>


	<c:if test="${not empty command.entityList}">
			<div id="selectHideShow">
					<div class="table-responsive max-height-300 padding-top-10">
						<table class="table table-bordered table-condensed table-striped">
							<tr>
							<th width="80"><spring:message code="water.ConnectionNo"/></th>
								<th width="80"><spring:message code="water.meterReading.NumberOfDays"/></th>
								<th width="80"><spring:message code="water.meterReading.Consumption"/></th>
								<th width="80"><spring:message code="water.meterReading.GapCode"/></th>
								<th width="80"><spring:message code="water.meterReading.WaterCharges"/></th>
								<th width="80"><spring:message code="water.meterReading.extraConsumption"/></th>
							</tr>
							<c:forEach items="${command.entityListFamily}" var="familymap"
								varStatus="status">
								<c:set var="data" value="${familymap.value}"></c:set>
								<tr>
								<td><input	name="" type="text" value="${data.csCcn}"
									class="form-control disablefield" readonly="readonly"></input></td>
									<td><input	name="" type="text" value="${data.cmrNoOfDays}"
									class="form-control disablefield" readonly="readonly"></input></td>
									
									<td><input	name="" type="text" value="${data.cmrConsumption}"
									class="form-control disablefield" readonly="readonly"></input></td>
									  
							      <td><input	name="" type="text" value="${data.cpdGap}"
									class="form-control disablefield" readonly="readonly"></input></td>
									
									<td>
									<input	name="" type="text" value="${data.waterCharges}"
									class="form-control disablefield" readonly="readonly"></input></td>
									
									<td>
									<input	name="" type="text" value="${data.extraConsumption}"
									class="form-control disablefield" readonly="readonly"></input></td>
								</tr>
							</c:forEach>
						</table>
					</div>

					
					</div>
					
				</c:if>