<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>

<c:choose>
	<c:when test="${command.applicationType eq 'L' || command.applicationType eq 'C'}">

		<h4 class="panel-title">Labour Drinking/Construction water connections</h4>
		<div class="form-group">
			<label for="" class="col-xs-12 control-label"><spring:message code="" text="Please arrange to make water connection mentioned as under :" /></label>
		</div>
		<div class="form-group">
			<label for="" class="col-xs-2 control-label"><spring:message code="" text="Size of water main (In mm)" /></label>
			<div class="col-xs-4">
				<c:set var="baseLookupCode" value="MSZ" />
				<form:select path="mainCompDto.mainMSize" class="form-control" id="mainMSize" disabled="${command.viewMode eq 'Y' ? true : false }">
					<form:option value="0">
						<spring:message code="water.select" text="Select" />
					</form:option>
					<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
						<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
					</c:forEach>
				</form:select>
			</div>
		</div>
		<div class="form-group">
			<label for="" class="col-xs-2 control-label"><spring:message code="" text="Name of the road" /></label>
			<div class="col-xs-4">
				<form:input class="form-control" path="mainCompDto.roadName" id="roadName" disabled="${command.viewMode eq 'Y' ? true : false }"></form:input>
			</div>
		</div>
		<div class="form-group">
			<label for="" class="col-xs-2 control-label"><spring:message code="" text="Connection Size (In mm)" /></label>
			<div class="col-xs-4">
				<c:set var="baseLookupCode" value="CSZ" />
				<form:select path="mainCompDto.cnSize" class="form-control" id="cnSize" disabled="${command.viewMode eq 'Y' ? true : false }">
					<form:option value="0">
						<spring:message code="water.select" text="Select" />
					</form:option>
					<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
						<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
					</c:forEach>
				</form:select>

			</div>
		</div>
		<div class="form-group">
			<label for="" class="col-xs-2 control-label"><spring:message code="" text="Internal pipe Size (In mm)" /></label>
			<div class="col-xs-4">
				<c:set var="baseLookupCode" value="CSZ" />
				<form:select path="mainCompDto.internalSize" class="form-control" id="internalSize" disabled="${command.viewMode eq 'Y' ? true : false }">
					<form:option value="0">
						<spring:message code="water.select" text="Select" />
					</form:option>
					<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
						<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
					</c:forEach>
				</form:select>

			</div>
			<%-- 	<div class="col-xs-4">
				<form:input class="form-control hasNumber" path="mainCompDto.internalSize" id="internalSize" disabled="${command.viewMode eq 'Y' ? true : false }"></form:input>
			</div> --%>
		</div>
		<div class="form-group">
			<label for="" class="col-xs-2 control-label"><spring:message code="" text="Length of Pipe in Municipal Limit (In Metres)" /></label>
			<div class="col-xs-4">
				<form:input class="form-control hasDecimal" path="mainCompDto.muncLmtLength" id="muncLmtLength" disabled="${command.viewMode eq 'Y' ? true : false }"></form:input>
			</div>
		</div>
		<div class="form-group">
			<label for="" class="col-xs-2 control-label"><spring:message code="" text="Permission Form Number" /></label>
			<div class="col-xs-4">
				<form:input class="form-control" path="mainCompDto.pformNo" id="pformNo" disabled="${command.viewMode eq 'Y' ? true : false }"></form:input>
			</div>
			<label for="" class="col-xs-2 control-label"><spring:message code="" text="Permission Form Date" /></label>
			<div class="col-xs-4">
				<form:input class="form-control datepicker" path="mainCompDto.pformDate" id="pformDate" disabled="${command.viewMode eq 'Y' ? true : false }"></form:input>
			</div>
		</div>
		<h4 class="panel-title">
			<spring:message code="" text=" Details of water connections to be dis-connected" />
		</h4>
		<c:set var="d" value="0" scope="page"></c:set>
		<table class="table table-bordered" id="table_unmetered">
			<thead>
				<tr>
					<th colspan="4" class="text-center">Unmetered connections having CCN's</th>
				</tr>
				<tr>
					<th class="text-center">Sr. No.</th>
					<th class="text-center">Connection Size (In mm)</th>
					<th class="text-center">No of Connections</th>
					<th class="text-center buttonView" width="1%"><a data-placement="top" title="" class="btn btn-blue-2 btn-sm" data-original-title="<spring:message code="water.add"/>" id="addUnmetered" onclick="addUnmetered()"><i class="fa fa-plus"></i></a></th>
				</tr>
			</thead>
			<tbody>
				<c:choose>
					<c:when test="${command.disConnUnmeteredConnList eq null || empty command.disConnUnmeteredConnList}">
						<tr class="unmetered0">
							<td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control" path="" id="aSrNo0" value="1" readonly="true"></form:input></td>
							<td><c:set var="baseLookupCode" value="CSZ" /> <form:select path="disConnUnmeteredConnList[0].cnSize" class="form-control" id="unmeteredCnSize0" disabled="${command.viewMode eq 'Y' ? true : false }">
									<form:option value="0">
										<spring:message code="water.select" text="Select" />
									</form:option>
									<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
										<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
									</c:forEach>
								</form:select></td>
							<td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control hasNumber" path="disConnUnmeteredConnList[0].noOfConn" id="unmeteredNoOfConn0" maxlength="4"></form:input></td>
							<td class="text-center"><a data-placement="top" title="" class="btn btn-danger btn-sm" data-original-title="<spring:message code="water.delete"/>" id="deleteUnmetered0" onclick="removeUnmetered(0)"><i class="fa fa-trash"></i></a></td>
							<form:input type="hidden" path="disConnUnmeteredConnList[0].isDeleted" value="N" id="unmeteredDeleted0" />
						</tr>
					</c:when>
					<c:otherwise>
						<c:forEach var="link" varStatus="status" items="${command.disConnUnmeteredConnList}">
							<tr class="unmetered${status.count-1}">
								<td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control" path="" id="aSrNo${status.count-1}" value="${status.count}" readonly="true"></form:input></td>
								<td><c:set var="baseLookupCode" value="CSZ" /> <form:select path="disConnUnmeteredConnList[${status.count-1}].cnSize" class="form-control" id="unmeteredCnSize${status.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }">
										<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
											<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
										</c:forEach>
									</form:select></td>
								<td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control hasNumber" path="disConnUnmeteredConnList[${status.count-1}].noOfConn" id="unmeteredNoOfConn${status.count-1}" maxlength="4"></form:input></td>
								<td class="text-center buttonView"><a data-placement="top" title="" class="btn btn-danger btn-sm" data-original-title="<spring:message code="water.delete"/>" id="deleteUnmetered${status.count-1}" onclick="removeUnmetered(${status.count-1})"><i class="fa fa-trash"></i></a></td>
								<form:input type="hidden" path="disConnUnmeteredConnList[${status.count-1}].isDeleted" value="N" id="unmeteredDeleted${status.count-1}" />
							</tr>
						</c:forEach>
					</c:otherwise>

				</c:choose>
			</tbody>
		</table>

		<table class="table table-bordered" id="table_metered">
			<thead>
				<tr>
					<th colspan="5" class="text-center">Metered connections having CCN's</th>
				</tr>
				<tr>
					<th class="text-center">Sr. No.</th>
					<th class="text-center">CCN No</th>
					<th class="text-center">Connection Size (In mm)</th>
					<th class="text-center">Meter Size (In mm)</th>
					<th class="text-center buttonView" width="1%"><a data-placement="top" title="" class="btn btn-blue-2 btn-sm" data-original-title="<spring:message code="water.add"/>" id="addMetered" onclick="addMetered()"><i class="fa fa-plus"></i></a></th>
				</tr>
			</thead>
			<tbody>
				<c:choose>
					<c:when test="${command.disConnMeteredConnList eq null || empty command.disConnMeteredConnList}">
						<tr class="metered0">
							<td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control" path="" id="meteredSrNo0" value="1" readonly="true"></form:input></td>
							<td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control" path="disConnMeteredConnList[0].ccnNo" id="meteredCcnNo0" maxlength="50" onblur="getConnectionDetails(0,'metered');"></form:input></td>
							<td><c:set var="baseLookupCode" value="CSZ" /> <form:select path="disConnMeteredConnList[0].cnSize" class="form-control" id="meteredCnSize0" disabled="${command.viewMode eq 'Y' ? true : false }">
									<form:option value="0">
										<spring:message code="water.select" text="Select" />
									</form:option>
									<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
										<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
									</c:forEach>
								</form:select></td>
							<td><c:set var="baseLookupCode" value="MSZ" /> <form:select path="disConnMeteredConnList[0].meterSize" class="form-control" id="meteredMeterSize0" disabled="${command.viewMode eq 'Y' ? true : false }">
									<form:option value="0">
										<spring:message code="water.select" text="Select" />
									</form:option>
									<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
										<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
									</c:forEach>
								</form:select></td>

							<td class="text-center"><a data-placement="top" title="" class="btn btn-danger btn-sm" data-original-title="<spring:message code="water.delete"/>" id="deleteMetered0" onclick="removeMetered(0)"><i class="fa fa-trash"></i></a></td>
							<form:input type="hidden" path="disConnMeteredConnList[0].isDeleted" value="N" id="meteredDeleted0" />
						</tr>
					</c:when>
					<c:otherwise>
						<c:forEach var="link" varStatus="status" items="${command.disConnMeteredConnList}">
							<tr class="metered${status.count-1}">
								<td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control" path="" id="meteredSrNo${status.count-1}" value="${status.count}" readonly="true"></form:input></td>
								<td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control" path="disConnMeteredConnList[${status.count-1}].ccnNo" id="meteredCcnNo${status.count-1}" maxlength="50" onblur="getConnectionDetails(${status.count-1},'metered');"></form:input></td>

								<td><c:set var="baseLookupCode" value="CSZ" /> <form:select path="disConnMeteredConnList[${status.count-1}].cnSize" class="form-control" id="meteredCnSize${status.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }">
										<form:option value="0">
											<spring:message code="water.select" text="Select" />
										</form:option>
										<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
											<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
										</c:forEach>
									</form:select></td>
								<td><c:set var="baseLookupCode" value="MSZ" /> <form:select path="disConnMeteredConnList[${status.count-1}].meterSize" class="form-control" id="meteredMeterSize${status.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }">
										<form:option value="0">
											<spring:message code="water.select" text="Select" />
										</form:option>
										<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
											<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
										</c:forEach>
									</form:select></td>

								<td class="text-center buttonView"><a data-placement="top" title="" class="btn btn-danger btn-sm" data-original-title="<spring:message code="water.delete"/>" id="deleteMetered${status.count-1}" onclick="removeMetered(${status.count-1})"><i class="fa fa-trash"></i></a></td>
								<form:input type="hidden" path="disConnMeteredConnList[${status.count-1}].isDeleted" value="N" id="meteredDeleted${status.count-1}" />
						</c:forEach>
					</c:otherwise>
				</c:choose>
			</tbody>
		</table>
	</c:when>




	<c:otherwise>
		<h4 class="panel-title">
			<spring:message code="" text="Permanent/Humanitarian Ground water connections/Stand-Post Water Connection" />
		</h4>
		<div class="form-group">
			<label for="" class="col-xs-12 control-label"><spring:message code="" text="Please arrange to make water connection mentioned as under :" /></label>

		</div>
		<div class="form-group">
			<label for="" class="col-xs-2 control-label"><spring:message code="" text="Size of water main (In mm)" /></label>
			<div class="col-xs-4">
				<c:set var="baseLookupCode" value="MSZ" />
				<form:select path="mainCompDto.mainMSize" class="form-control" id="mainMSize" disabled="${command.viewMode eq 'Y' ? true : false }">
					<form:option value="0">
						<spring:message code="water.select" text="Select" />
					</form:option>
					<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
						<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
					</c:forEach>
				</form:select>
			</div>
		</div>
		<div class="form-group">
			<label for="" class="col-xs-2 control-label"><spring:message code="" text="Name of the road" /></label>
			<div class="col-xs-4">
				<form:input class="form-control" path="mainCompDto.roadName" id="roadName" disabled="${command.viewMode eq 'Y' ? true : false }"></form:input>
			</div>
		</div>

		<label><spring:message code="" text="Proposed Connection Details :" /></label>
		<div class="table-responsive">
		<table class="table table-bordered" id="table_ProUnmetered">
			<thead>
				<tr>
					<th colspan="14" class="text-center">Metered/Unmetered connections having CCN's</th>
				</tr>
				<tr>
					<th class="text-center" width="1%"><spring:message code="" text="Sr. No." /></th>
					<th class="text-center" width="7%"><spring:message code="" text="Building Number/Wing" /></th>
					<th class="text-center" width="7%"><spring:message code="" text="Connection Size" /></th>
					<th class="text-center" width="7%"><spring:message code="" text="Internal Pipe Size" /></th>
					<th class="text-center" width="7%"><spring:message code="" text="Meter Size" /></th>
					<th class="text-center" width="7%"><spring:message code="" text="Main Meter/ Downtake Meter" /></th>
					<th class="text-center" width="7%"><spring:message code="" text="Municipal/Private Meter" /></th>
					<th class="text-center" width="7%"><spring:message code="" text="Meter Make" /></th>
					<th class="text-center" width="5%"><spring:message code="" text="Meter Location" /></th>
					<th class="text-center" width="5%"><spring:message code="" text="Test Certificate Number" /></th>
					<th class="text-center" width="5%"><spring:message code="" text="Connection feeding to portion" /></th>
					<th class="text-center" width="7%"><spring:message code="" text="U/s" /></th>
					<th class="text-center" width="10%"><spring:message code="" text="Remark" /></th>
					<th class="text-center buttonView" width="1%"><a data-placement="top" title="" class="btn btn-blue-2 btn-sm" data-original-title="<spring:message code="water.add"/>" id="addProUnmetered" onclick="addProUnmetered()"><i class="fa fa-plus"></i></a></th>
				</tr>
			</thead>
			<tbody>
				<c:choose>
					<c:when test="${command.proposedUnmeteredConnList eq null || empty command.proposedUnmeteredConnList}">
						<tr class="proUnmetered0">
							<td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control" path="" id="cSrNo0" value="1" readonly="true"></form:input></td>
							<td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control" path="proposedUnmeteredConnList[0].buildNo" id="proUnmeteredBuildNo0"></form:input></td>
							<td><c:set var="baseLookupCode" value="CSZ" /> <form:select path="proposedUnmeteredConnList[0].cnSize" class="form-control" id="proUnmeteredCnSize0" disabled="${command.viewMode eq 'Y' ? true : false }">
									<form:option value="0">
										<spring:message code="water.select" text="Select" />
									</form:option>
									<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
										<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
									</c:forEach>
								</form:select></td>
							<td><c:set var="baseLookupCode" value="CSZ" /> <form:select path="proposedUnmeteredConnList[0].internalSize" class="form-control" id="proUnmeteredInternalSize0" disabled="${command.viewMode eq 'Y' ? true : false }">
									<form:option value="0">
										<spring:message code="water.select" text="Select" />
									</form:option>
									<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
										<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
									</c:forEach>
								</form:select></td>
							<%-- <td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control hasNumber" path="proposedUnmeteredConnList[0].internalSize" id="proUnmeteredInternalSize0"></form:input></td> --%>

							<td><c:set var="baseLookupCode" value="MSZ" /> <form:select path="proposedUnmeteredConnList[0].meterSize" class="form-control" id="proUnmeteredMeterSize0" disabled="${command.viewMode eq 'Y' ? true : false }">
									<form:option value="0">
										<spring:message code="water.select" text="Select" />
									</form:option>
									<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
										<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
									</c:forEach>
								</form:select></td>

							<%-- <td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control" path="proposedUnmeteredConnList[0].mainDwntake" id="proUnmeteredMainDwntake0"></form:input></td> --%>
							<td><form:select path="proposedUnmeteredConnList[0].mainDwntake" class="form-control" id="proUnmeteredMainDwntake0" disabled="${command.viewMode eq 'Y' ? true : false }">
									<form:option value="0">
										<spring:message code="water.select" text="Select" />
									</form:option>
									<form:option value="Main">Main</form:option>
									<form:option value="Sub">Sub</form:option>
									<form:option value="Addl">Addl</form:option>
									<form:option value="CP">CP</form:option>
								</form:select></td>
							<td><c:set var="baseLookupCode" value="WMO" /> <form:select path="proposedUnmeteredConnList[0].meterType" class="form-control" id="proUnmeteredMeterType0" disabled="${command.viewMode eq 'Y' ? true : false }">
									<form:option value="0">
										<spring:message code="water.select" text="Select" />
									</form:option>
									<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
										<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
									</c:forEach>
								</form:select></td>
							<%-- <td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control" path="proposedUnmeteredConnList[0].meterMake" id="proUnmeteredMeterMake0"></form:input></td> --%>
							<td><c:set var="baseLookupCode" value="MMK" /> <form:select path="proposedUnmeteredConnList[0].meterMake" class="form-control" id="proUnmeteredMeterMake0" disabled="${command.viewMode eq 'Y' ? true : false }">
									<form:option value="0">
										<spring:message code="water.select" />
									</form:option>
									<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
										<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
									</c:forEach>
								</form:select></td>
							<td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control" path="proposedUnmeteredConnList[0].meterLoc" id="proUnmeteredMeterLoc0"></form:input></td>
							<td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control" path="proposedUnmeteredConnList[0].testCNo" id="proUnmeteredTestCNo0"></form:input></td>
							<td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control" path="proposedUnmeteredConnList[0].conFeedPortion" id="proUnmeteredConFeedPortion0"></form:input></td>
							<td><c:set var="baseLookupCode" value="WSC" /> <form:select path="proposedUnmeteredConnList[0].undersection" class="form-control" id="proUnmeteredUndersection0" disabled="${command.viewMode eq 'Y' ? true : false }">
									<form:option value="0">
										<spring:message code="water.select" text="Select" />
									</form:option>
									<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
										<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
									</c:forEach>
								</form:select></td>
							<td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control" path="proposedUnmeteredConnList[0].remark" id="proUnmeteredRemark0"></form:input></td>
							<td class="text-center"><a data-placement="top" title="" class="btn btn-danger btn-sm" data-original-title="<spring:message code="water.delete"/>" id="deleteProUnmetered0" onclick="removeProUnmetered(0)"><i class="fa fa-trash"></i></a></td>
							<form:input type="hidden" path="proposedUnmeteredConnList[0].isDeleted" value="N" id="proUnmeteredDeleted0" />
						</tr>
					</c:when>
					<c:otherwise>
						<c:forEach var="link" varStatus="status" items="${command.proposedUnmeteredConnList}">
							<tr class="proUnmetered${status.count-1}">
								<td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control" path="" id="cSrNo${status.count-1}" value="${status.count}" readonly="true"></form:input></td>
								<td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control" path="proposedUnmeteredConnList[${status.count-1}].buildNo" id="proUnmeteredBuildNo${status.count-1}"></form:input></td>
								<td><c:set var="baseLookupCode" value="CSZ" /> <form:select path="proposedUnmeteredConnList[${status.count-1}].cnSize" class="form-control" id="proUnmeteredCnSize${status.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }">

										<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
											<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
										</c:forEach>
									</form:select></td>

								<%-- <td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control hasNumber" path="proposedUnmeteredConnList[${status.count-1}].internalSize" id="proUnmeteredInternalSize${status.count-1}"></form:input></td> --%>
								<td><c:set var="baseLookupCode" value="CSZ" /> <form:select path="proposedUnmeteredConnList[${status.count-1}].internalSize" class="form-control" id="proUnmeteredInternalSize${status.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }">
										<form:option value="0">
											<spring:message code="water.select" text="Select" />
										</form:option>
										<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
											<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
										</c:forEach>
									</form:select></td>
								<td><c:set var="baseLookupCode" value="MSZ" /> <form:select path="proposedUnmeteredConnList[${status.count-1}].meterSize" class="form-control" id="proUnmeteredMeterSize${status.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }">

										<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
											<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
										</c:forEach>
									</form:select></td>
								<%-- 	<td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control" path="proposedUnmeteredConnList[${status.count-1}].mainDwntake" id="proUnmeteredMainDwntake${status.count-1}"></form:input></td> --%>
								<td><form:select path="proposedUnmeteredConnList[${status.count-1}].mainDwntake" class="form-control" id="proUnmeteredMainDwntake${status.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }">
										<form:option value="0">
											<spring:message code="water.select" text="Select" />
										</form:option>
										<form:option value="Main">Main</form:option>
										<form:option value="Sub">Sub</form:option>
										<form:option value="Addl">Addl</form:option>
										<form:option value="CP">CP</form:option>
									</form:select></td>
								<td><c:set var="baseLookupCode" value="WMO" /> <form:select path="proposedUnmeteredConnList[${status.count-1}].meterType" class="form-control" id="proUnmeteredMeterType${status.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }">

										<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
											<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
										</c:forEach>
									</form:select></td>


								<%-- <td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control" path="proposedUnmeteredConnList[${status.count-1}].meterMake" id="proUnmeteredMeterMake${status.count-1}"></form:input></td> --%>
								<td><c:set var="baseLookupCode" value="MMK" /> <form:select path="proposedUnmeteredConnList[${status.count-1}].meterMake" class="form-control" id="proUnmeteredMeterMake${status.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }">
										<form:option value="0">
											<spring:message code="water.select" />
										</form:option>
										<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
											<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
										</c:forEach>
									</form:select></td>
								<td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control" path="proposedUnmeteredConnList[${status.count-1}].meterLoc" id="proUnmeteredMeterLoc${status.count-1}"></form:input></td>
								<td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control" path="proposedUnmeteredConnList[${status.count-1}].testCNo" id="proUnmeteredTestCNo${status.count-1}"></form:input></td>
								<td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control" path="proposedUnmeteredConnList[${status.count-1}].conFeedPortion" id="proUnmeteredConFeedPortion${status.count-1}"></form:input></td>
								<td><c:set var="baseLookupCode" value="WSC" /> <form:select path="proposedUnmeteredConnList[${status.count-1}].undersection" class="form-control" id="proUnmeteredUndersection${status.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }">

										<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
											<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
										</c:forEach>
									</form:select></td>


								<td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control" path="proposedUnmeteredConnList[${status.count-1}].remark" id="proUnmeteredRemark${status.count-1}"></form:input></td>
								<td class="text-center buttonView"><a data-placement="top" title="" class="btn btn-danger btn-sm" data-original-title="<spring:message code="water.delete"/>" id="deleteProUnmetered${status.count-1}" onclick="removeProUnmetered(${status.count-1})"><i class="fa fa-trash"></i></a></td>
								<form:input type="hidden" path="proposedUnmeteredConnList[${status.count-1}].isDeleted" value="N" id="proUnmeteredDeleted${status.count-1}" />
							</tr>
						</c:forEach>
					</c:otherwise>
				</c:choose>
			</tbody>
		</table>
</div>
		<div class="form-group">
			<label for="" class="col-xs-2 control-label"><spring:message code="" text="Permission Form Number" /></label>
			<div class="col-xs-4">
				<form:input class="form-control" path="mainCompDto.pformNo" id="pformNo" disabled="${command.viewMode eq 'Y' ? true : false }"></form:input>
			</div>
			<label for="" class="col-xs-2 control-label"><spring:message code="" text="Permission Form Date" /></label>
			<div class="col-xs-4">
				<form:input class="form-control datepicker" path="mainCompDto.pformDate" id="pformDate" disabled="${command.viewMode eq 'Y' ? true : false }"></form:input>
			</div>
		</div>

		<label><spring:message code="" text=" Details of water connections to be dis-connected :" /></label>
		<table class="table table-bordered" id="table_DisConUnmetered">
			<thead>
				<tr>
					<th colspan="4" class="text-center">Unmetered Connections having CCN's</th>
				</tr>
				<tr>
					<th class="text-center">Sr. No.</th>
					<th class="text-center">Connection Size (In mm)</th>
					<th class="text-center">No of Connections</th>
					<th class="text-center buttonView" width="1%"><a data-placement="top" title="" class="btn btn-blue-2 btn-sm" data-original-title="<spring:message code="water.add"/>" id="addDisConUnmetered" onclick="addDisConUnmetered()"><i class="fa fa-plus"></i></a></th>
				</tr>
			</thead>
			<tbody>
				<c:choose>
					<c:when test="${command.disConnUnmeteredConnList eq null || empty command.disConnUnmeteredConnList}">
						<tr class="disConUnmetered0">
							<td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control" path="" id="dSrNo0" value="1" readonly="true"></form:input></td>
							<td><c:set var="baseLookupCode" value="CSZ" /> <form:select path="disConnUnmeteredConnList[0].cnSize" class="form-control" id="disConUnmeteredCnSize0" disabled="${command.viewMode eq 'Y' ? true : false }">
									<form:option value="0">
										<spring:message code="water.select" text="Select" />
									</form:option>
									<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
										<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
									</c:forEach>
								</form:select></td>

							<td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control hasNumber" path="disConnUnmeteredConnList[0].noOfConn" id="disConUnmeteredNoOfConn0" maxlength="4"></form:input></td>
							<td class="text-center"><a data-placement="top" title="" class="btn btn-danger btn-sm" data-original-title="<spring:message code="water.delete"/>" id="deleteDisConUnmetered0" onclick="removeDisConUnmetered(0)"><i class="fa fa-trash"></i></a></td>
							<form:input type="hidden" path="disConnUnmeteredConnList[0].isDeleted" value="N" id="disConUnmeteredDeleted0" />
						</tr>
					</c:when>
					<c:otherwise>
						<c:forEach var="link" varStatus="status" items="${command.disConnUnmeteredConnList}">
							<tr class="disConUnmetered${status.count-1}">
								<td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control" path="" id="dSrNo${status.count-1}" value="${status.count}" readonly="true"></form:input></td>
								<td><c:set var="baseLookupCode" value="CSZ" /> <form:select path="disConnUnmeteredConnList[${status.count-1}].cnSize" class="form-control" id="disConUnmeteredCnSize${status.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }">
										<form:option value="0">
											<spring:message code="water.select" text="Select" />
										</form:option>
										<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
											<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
										</c:forEach>
									</form:select></td>

								<td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control hasNumber" path="disConnUnmeteredConnList[${status.count-1}].noOfConn" id="disConUnmeteredNoOfConn${status.count-1}" maxlength="4"></form:input></td>
								<td class="text-center buttonView"><a data-placement="top" title="" class="btn btn-danger btn-sm" data-original-title="<spring:message code="water.delete"/>" id="deleteDisConUnmetered${status.count-1}" onclick="removeDisConUnmetered(${status.count-1})"><i class="fa fa-trash"></i></a></td>
								<form:input type="hidden" path="disConnUnmeteredConnList[${status.count-1}].isDeleted" value="N" id="disConUnmeteredDeleted${status.count-1}" />
							</tr>
						</c:forEach>
					</c:otherwise>
				</c:choose>
			</tbody>
		</table>

		<table class="table table-bordered" id="table_DisConMetered">
			<thead>
				<tr>
					<th colspan="5" class="text-center">Metered Connections having CCN's</th>
				</tr>
				<tr>
					<th class="text-center">Sr. No.</th>
					<th class="text-center">CCN No</th>
					<th class="text-center">Connection Size (In mm)</th>
					<th class="text-center">Meter Size (In mm)</th>
					<th class="text-center buttonView" width="1%"><a data-placement="top" title="" class="btn btn-blue-2 btn-sm" data-original-title="<spring:message code="water.add"/>" id="addDisConMetered" onclick="addDisConMetered()"><i class="fa fa-plus"></i></a></th>
				</tr>
			</thead>
			<tbody>
				<c:choose>
					<c:when test="${command.disConnMeteredConnList eq null || empty command.disConnMeteredConnList}">
						<tr class="disConMetered0">
							<td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control" path="" id="disConMeteredSrNo0" value="1" readonly="true"></form:input></td>
							<td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control" path="disConnMeteredConnList[0].ccnNo" id="disConMeteredCcnNo0" maxlength="50" onblur="getConnectionDetails(0,'disConMetered');"></form:input></td>
							<td><c:set var="baseLookupCode" value="CSZ" /> <form:select path="disConnMeteredConnList[0].cnSize" class="form-control" id="disConMeteredCnSize0" disabled="${command.viewMode eq 'Y' ? true : false }">
									<form:option value="0">
										<spring:message code="water.select" text="Select" />
									</form:option>
									<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
										<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
									</c:forEach>
								</form:select></td>
							<td><c:set var="baseLookupCode" value="MSZ" /> <form:select path="disConnMeteredConnList[0].meterSize" class="form-control" id="disConMeteredMeterSize0" disabled="${command.viewMode eq 'Y' ? true : false }">
									<form:option value="0">
										<spring:message code="water.select" text="Select" />
									</form:option>
									<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
										<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
									</c:forEach>
								</form:select></td>

							<td class="text-center"><a data-placement="top" title="" class="btn btn-danger btn-sm" data-original-title="<spring:message code="water.delete"/>" id="deleteDisConMetered0" onclick="removeDisConMetered(0)"><i class="fa fa-trash"></i></a></td>
							<form:input type="hidden" path="disConnMeteredConnList[0].isDeleted" value="N" id="disConMeteredDeleted0" />
						</tr>
					</c:when>
					<c:otherwise>
						<c:forEach var="link" varStatus="status" items="${command.disConnMeteredConnList}">
							<tr class="disConMetered${status.count-1}">
								<td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control" path="" id="disConMeteredSrNo${status.count-1}" value="${status.count}" readonly="true"></form:input></td>
								<td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control" path="disConnMeteredConnList[${status.count-1}].ccnNo" id="disConMeteredCcnNo${status.count-1}" maxlength="50" onblur="getConnectionDetails(${status.count-1},'disConMetered');"></form:input></td>
								<td><c:set var="baseLookupCode" value="CSZ" /> <form:select path="disConnMeteredConnList[${status.count-1}].cnSize" class="form-control" id="disConMeteredCnSize${status.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }">
										<form:option value="0">
											<spring:message code="water.select" text="Select" />
										</form:option>
										<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
											<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
										</c:forEach>
									</form:select></td>
								<td><c:set var="baseLookupCode" value="MSZ" /> <form:select path="disConnMeteredConnList[${status.count-1}].meterSize" class="form-control" id="disConMeteredMeterSize${status.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }">
										<form:option value="0">
											<spring:message code="water.select" text="Select" />
										</form:option>
										<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
											<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
										</c:forEach>
									</form:select></td>

								<td class="text-center buttonView"><a data-placement="top" title="" class="btn btn-danger btn-sm" data-original-title="<spring:message code="water.delete"/>" id="deleteDisConMetered${status.count-1}" onclick="removeDisConMetered(${status.count-1})"><i class="fa fa-trash"></i></a></td>
								<form:input type="hidden" path="disConnMeteredConnList[${status.count-1}].isDeleted" value="N" id="disConMeteredDeleted${status.count-1}" />
							</tr>
						</c:forEach>
					</c:otherwise>
				</c:choose>

			</tbody>
		</table>
	</c:otherwise>
</c:choose>

