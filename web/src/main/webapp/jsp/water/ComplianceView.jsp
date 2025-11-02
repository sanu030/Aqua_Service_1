<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/file-upload.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/water/ComplianceCertiDetails.js"></script>
<script type="text/javascript" src="js/water/newWaterApproval.js"></script>
<script>
$(document).ready(function() {
 	/* if($("#decisionFlag").val()=='M'){
		$(".consultantClass").remove();
		$(".mcgmClass").show();
		$(".compDescisionClass").remove();
		$(".compTable").show();
		$("#mcgmId").text(1);
	}else if($("#decisionFlag").val()=='C'){ */
		$(".mcgmClass").remove();
		$(".consultantClass").show();
		$(".compDescisionClass").remove();
		$(".compTable").show();
/* 	}else{
		$(".consultantClass").hide();
		$(".mcgmClass").hide();
		$(".compTable").hide();
	} */ 
	getReceiptData();
});
function submitDecision(){
	var decision = $('input[name="complianceDecision"]:checked').val();
	if (decision == 'MCGM') {
		$(".consultantClass").remove();
		$(".mcgmClass").show();
		$("#decisionFlag").val('M');	
		$("#mcgmId").text(1);
	} else {
		$(".mcgmClass").remove();
		$(".consultantClass").show();
		$("#decisionFlag").val('C');
	}
	$(".compDescisionClass").remove();
	$(".compTable").show();
};

</script>



<apptags:breadcrumb></apptags:breadcrumb>

<!-- Start Content here -->
<div class="content">
	<!-- Start info box -->
	<div class="widget">
		<div class="widget-header">
			<h2>Compliance Of Permission Form Conditions</h2>
			<div class="additional-btn">
				<a href="#" data-toggle="tooltip" data-original-title="Help"><i class="fa fa-question-circle fa-lg"></i><span class="hide">Help</span></a>
			</div>
		</div>
		<div id="multiForm">
			<div class="widget-content padding">
				<form:form action="ComplianceCertificate.html" method="post" class="form-horizontal" name="ComplianceCertificate" id="ComplianceCertificate">
					<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv" style="display: none;"></div>
					<form:input type="hidden" id="wingNo" path="buildingcount" />
					<jsp:include page="/jsp/tiles/validationerror.jsp" />
					<div class="padding-bottom-20" id="CompView">
						<c:set var="loopCount" value='0' />



						<c:if test="${not empty command.complianceDocs}">
							<div class="panel-heading padding-top-20">
								<h4 class="panel-title">
									<a data-toggle="collapse" class="collapsed" data-parent="#accordion_single_collapse" href="#complianceDocs1"><spring:message code="" text="Uploaded Documents Compliance Details "></spring:message></a>
								</h4>
							</div>
							<div id="complianceDocs1" class="panel-collapse">
								<div class="panel-body">
									<table class="table table-bordered">
										<tbody>
											<tr>
												<th>Sr No.</th>
												<th>Questions</th>
												<th>Status/Uploaded Document</th>
											</tr>
											<c:set var="search" value="\\" />
											<c:set var="replace" value="\\\\" />
											<c:set var="srNoIndex" value='1' />
											<c:forEach items="${command.complianceDocs}" var="lookUp" varStatus="lk">
												<c:if test="${lookUp.documentType ne null || lookUp.uploadedDocumentPath ne null }">
													<tr>
														<td class="text-center">${srNoIndex}</td>
														<td class="text-left"><spring:message code="${lookUp.documentName}" text="${lookUp.documentName}" /></td>
														<c:set var="filePath" value="${lookUp.uploadedDocumentPath}" />
														<c:set var="path" value="${fn:replace(filePath,search,replace)}" />
														<c:if test="${lookUp.uploadedDocumentPath ne null}">
															<td class="text-center"><a href="javascript:void(0);" onclick="downloadFile('${path}','AdminHome.html?Download')"><i class="fa fa-download"></i> Download</a></td>
														</c:if>
														<c:if test="${lookUp.documentType ne null}">
															<td class="text-center"><c:choose>
																	<c:when test="${lookUp.documentType eq 'Y'}">Yes</c:when>
																	<c:otherwise>No</c:otherwise>
																</c:choose></td>
														</c:if>
														<c:set var="srNoIndex" value="${srNoIndex + 1}" scope="page" />
													</tr>
												</c:if>
											</c:forEach>
										</tbody>
									</table>
								</div>
							</div>
						</c:if>

						<c:choose>
							<c:when test="${command.oldBpmVersion}">
							</c:when>
							<c:otherwise>
								<form:hidden path="mainCompDto.decisionFlag" id="decisionFlag" />
								<div class="consultantClass padding-top-20">
									<jsp:include page="/jsp/water/ComplianceCertiDetails.jsp"></jsp:include>

									<h4 class="panel-title">
										<label><spring:message code="" text="Following Connections are made and entry is made in connection register" /></label>
									</h4>
									<div class="table-responsive">
										<table class="table table-bordered" id="table_ConnEntry">
											<thead>
												<tr>
													<th colspan="16" class="text-center"></th>
												</tr>
												<tr>
													<th class="text-center" width="2%"><spring:message code="" text="Sr. No." /></th>
													<th class="text-center" width="5%"><spring:message code="" text="Building Number/Wing" /></th>
													<th class="text-center" width="5%"><spring:message code="" text="Connection Size" /></th>
													<th class="text-center" width="5%"><spring:message code="" text="Internal Pipe Size" /></th>
													<th class="text-center" width="5%"><spring:message code="" text="Meter Size" /></th>
													<th class="text-center" width="5%"><spring:message code="" text="Main Meter/ Downtake Meter" /></th>
													<th class="text-center" width="7%"><spring:message code="" text="Municipal/Private Meter" /></th>
													<th class="text-center" width="7%"><spring:message code="" text="Meter Make" /></th>
													<th class="text-center" width="7%"><spring:message code="" text="Meter Location" /></th>
													<th class="text-center" width="7%"><spring:message code="" text="Test Certificate Number" /></th>
													<th class="text-center" width="7%"><spring:message code="" text="Connection feeding to portion" /></th>
													<th class="text-center" width="7%"><spring:message code="" text="U/s" /></th>
													<%-- 
									<th class="text-center" width="10%"><spring:message code="" text="Date of connection" /></th>
									<th class="text-center" width="6%"><spring:message code="" text="Connection Code Number" /></th> --%>
													<th class="text-center" width="77%"><spring:message code="" text="Remark" /></th>
													<th class="text-center buttonView" width="1%"><a data-placement="top" title="" class="btn btn-blue-2 btn-sm" data-original-title="<spring:message code="water.add"/>" id="addConnEntry" onclick="addConnEntry()"><i class="fa fa-plus"></i></a></th>
												</tr>
											</thead>

											<tbody>
												<c:choose>
													<c:when test="${command.createdConnRegiEntryList eq null || empty command.createdConnRegiEntryList}">
														<tr class="connEntry0">
															<td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control" path="" id="fSrNo0" value="1" readonly="true"></form:input></td>
															<td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control" path="createdConnRegiEntryList[0].buildNo" id="connEntryBuildNo0"></form:input></td>
															<td><c:set var="baseLookupCode" value="CSZ" /> <form:select path="createdConnRegiEntryList[0].cnSize" class="form-control" id="connEntryCnSize0" disabled="${command.viewMode eq 'Y' ? true : false }">
																	<form:option value="0">
																		<spring:message code="water.select" text="Select" />
																	</form:option>
																	<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
																		<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
																	</c:forEach>
																</form:select></td>

															<%-- <td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control hasNumber" path="createdConnRegiEntryList[0].internalSize" id="connEntryInternalSize0"></form:input></td> --%>
															<td><c:set var="baseLookupCode" value="CSZ" /> <form:select path="createdConnRegiEntryList[0].internalSize" class="form-control" id="connEntryInternalSize0" disabled="${command.viewMode eq 'Y' ? true : false }">
																	<form:option value="0">
																		<spring:message code="water.select" text="Select" />
																	</form:option>
																	<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
																		<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
																	</c:forEach>
																</form:select></td>
															<td><c:set var="baseLookupCode" value="MSZ" /> <form:select path="createdConnRegiEntryList[0].meterSize" class="form-control" id="connEntryMeterSize0" disabled="${command.viewMode eq 'Y' ? true : false }">
																	<form:option value="0">
																		<spring:message code="water.select" text="Select" />
																	</form:option>
																	<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
																		<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
																	</c:forEach>
																</form:select></td>

															<%-- <td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control" path="createdConnRegiEntryList[0].mainDwntake" id="connEntryMainDwntake0"></form:input></td> --%>
															<td><form:select path="createdConnRegiEntryList[0].mainDwntake" class="form-control" id="connEntryMainDwntake0" disabled="${command.viewMode eq 'Y' ? true : false }">
																	<form:option value="0">
																		<spring:message code="water.select" text="Select" />
																	</form:option>
																	<form:option value="Main">Main</form:option>
																	<form:option value="Sub">Sub</form:option>
																	<form:option value="Addl">Addl</form:option>
																	<form:option value="CP">CP</form:option>
																</form:select></td>
															<td><c:set var="baseLookupCode" value="WMO" /> <form:select path="createdConnRegiEntryList[0].meterType" class="form-control" id="connEntryMeterType0" disabled="${command.viewMode eq 'Y' ? true : false }">
																	<form:option value="0">
																		<spring:message code="water.select" text="Select" />
																	</form:option>
																	<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
																		<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
																	</c:forEach>
																</form:select></td>

															<%-- <td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control" path="createdConnRegiEntryList[0].meterMake" id="connEntryMeterMake0"></form:input></td> --%>
															<td><c:set var="baseLookupCode" value="MMK" /> <form:select path="createdConnRegiEntryList[0].meterMake" class="form-control" id="connEntryMeterMake0" disabled="${command.viewMode eq 'Y' ? true : false }">
																	<form:option value="0">
																		<spring:message code="water.select" />
																	</form:option>
																	<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
																		<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
																	</c:forEach>
																</form:select></td>
															<td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control" path="createdConnRegiEntryList[0].meterLoc" id="connEntryMeterLoc0"></form:input></td>
															<td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control" path="createdConnRegiEntryList[0].testCNo" id="connEntryTestCNo0"></form:input></td>
															<td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control" path="createdConnRegiEntryList[0].conFeedPortion" id="connEntryConFeedPortion0"></form:input></td>
															<td><c:set var="baseLookupCode" value="WSC" /> <form:select path="createdConnRegiEntryList[0].undersection" class="form-control" id="connEntryUndersection0" disabled="${command.viewMode eq 'Y' ? true : false }">
																	<form:option value="0">
																		<spring:message code="water.select" text="Select" />
																	</form:option>
																	<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
																		<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
																	</c:forEach>
																</form:select></td>

															<%-- <td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control datepicker" path="createdConnRegiEntryList[0].connDate" id="connEntryConnDate0"></form:input></td>
											<td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control" path="createdConnRegiEntryList[0].connCodeNo" id="connEntryConnCodeNo0"></form:input></td> --%>
															<td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control" path="createdConnRegiEntryList[0].remark" id="connEntryRemark0"></form:input></td>
															<td class="text-center"><a data-placement="top" title="" class="btn btn-danger btn-sm" data-original-title="<spring:message code="water.delete"/>" id="deleteConnEntry0" onclick="removeConnEntry(0)"><i class="fa fa-trash"></i></a></td>
															<form:input type="hidden" path="createdConnRegiEntryList[0].isDeleted" value="N" id="connEntryDeleted0" />
														</tr>
													</c:when>
													<c:otherwise>
														<c:forEach var="link" varStatus="status" items="${command.createdConnRegiEntryList}">
															<tr class="connEntry${status.count-1}">
																<td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control" path="" id="fSrNo${status.count-1}" value="${status.count}" readonly="true"></form:input></td>
																<td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control" path="createdConnRegiEntryList[${status.count-1}].buildNo" id="connEntryBuildNo${status.count-1}"></form:input></td>
																<td><c:set var="baseLookupCode" value="CSZ" /> <form:select path="createdConnRegiEntryList[${status.count-1}].cnSize" class="form-control" id="connEntryCnSize${status.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }">
																		<form:option value="0">
																			<spring:message code="water.select" text="Select" />
																		</form:option>
																		<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
																			<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
																		</c:forEach>
																	</form:select></td>

																<%-- <td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control hasNumber" path="createdConnRegiEntryList[${status.count-1}].internalSize" id="connEntryInternalSize${status.count-1}"></form:input></td> --%>
																<td><c:set var="baseLookupCode" value="CSZ" /> <form:select path="createdConnRegiEntryList[${status.count-1}].internalSize" class="form-control" id="connEntryInternalSize${status.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }">
																		<form:option value="0">
																			<spring:message code="water.select" text="Select" />
																		</form:option>
																		<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
																			<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
																		</c:forEach>
																	</form:select></td>
																<td><c:set var="baseLookupCode" value="MSZ" /> <form:select path="createdConnRegiEntryList[${status.count-1}].meterSize" class="form-control" id="connEntryMeterSize${status.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }">
																		<form:option value="0">
																			<spring:message code="water.select" text="Select" />
																		</form:option>
																		<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
																			<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
																		</c:forEach>
																	</form:select></td>

																<%-- <td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control" path="createdConnRegiEntryList[${status.count-1}].mainDwntake" id="connEntryMainDwntake${status.count-1}"></form:input></td> --%>
																<td><form:select path="createdConnRegiEntryList[${status.count-1}].mainDwntake" class="form-control" id="connEntryMainDwntake${status.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }">
																		<form:option value="0">
																			<spring:message code="water.select" text="Select" />
																		</form:option>
																		<form:option value="Main">Main</form:option>
																		<form:option value="Sub">Sub</form:option>
																		<form:option value="Addl">Addl</form:option>
																		<form:option value="CP">CP</form:option>
																	</form:select></td>
																<td><c:set var="baseLookupCode" value="WMO" /> <form:select path="createdConnRegiEntryList[${status.count-1}].meterType" class="form-control" id="connEntryMeterType${status.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }">
																		<form:option value="0">
																			<spring:message code="water.select" text="Select" />
																		</form:option>
																		<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
																			<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
																		</c:forEach>
																	</form:select></td>

																<%-- <td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control" path="createdConnRegiEntryList[${status.count-1}].meterMake" id="connEntryMeterMake${status.count-1}"></form:input></td> --%>
																<td><c:set var="baseLookupCode" value="MMK" /> <form:select path="createdConnRegiEntryList[${status.count-1}].meterMake" class="form-control" id="connEntryMeterMake${status.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }">
																		<form:option value="0">
																			<spring:message code="water.select" />
																		</form:option>
																		<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
																			<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
																		</c:forEach>
																	</form:select></td>
																<td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control" path="createdConnRegiEntryList[${status.count-1}].meterLoc" id="connEntryMeterLoc${status.count-1}"></form:input></td>
																<td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control" path="createdConnRegiEntryList[${status.count-1}].testCNo" id="connEntryTestCNo${status.count-1}"></form:input></td>
																<td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control" path="createdConnRegiEntryList[${status.count-1}].conFeedPortion" id="connEntryConFeedPortion${status.count-1}"></form:input></td>
																<td><c:set var="baseLookupCode" value="WSC" /> <form:select path="createdConnRegiEntryList[${status.count-1}].undersection" class="form-control" id="connEntryUndersection${status.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }">
																		<form:option value="0">
																			<spring:message code="water.select" text="Select" />
																		</form:option>
																		<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
																			<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
																		</c:forEach>
																	</form:select></td>

																<%-- <td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control datepicker" path="createdConnRegiEntryList[${status.count-1}].connDate" id="connEntryConnDate${status.count-1}"></form:input></td>
												<td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control" path="createdConnRegiEntryList[${status.count-1}].connCodeNo" id="connEntryConnCodeNo${status.count-1}"></form:input></td> --%>
																<td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control" path="createdConnRegiEntryList[${status.count-1}].remark" id="connEntryRemark${status.count-1}"></form:input></td>
																<td class="text-center buttonView"><a data-placement="top" title="" class="btn btn-danger btn-sm" data-original-title="<spring:message code="water.delete"/>" id="deleteConnEntry${status.count-1}" onclick="removeConnEntry(${status.count-1})"><i class="fa fa-trash"></i></a></td>
																<form:input type="hidden" path="createdConnRegiEntryList[${status.count-1}].isDeleted" value="N" id="connEntryDeleted${status.count-1}" />
															</tr>
														</c:forEach>
													</c:otherwise>
												</c:choose>
											</tbody>
										</table>
									</div>
									<table class="table table-bordered" id="table_CutOffEntry">
										<thead>
											<tr>
												<th colspan="9" class="text-center">Details of Cut off Metered Connections</th>
											</tr>
											<tr>
												<th class="text-center" width="1%"><spring:message code="" text="Sr. No." /></th>
												<th class="text-center" width="7%"><spring:message code="" text="Connection Size" /></th>
												<th class="text-center" width="10%"><spring:message code="" text="Meter Number" /></th>
												<th class="text-center" width="10%"><spring:message code="" text="LR" /></th>
												<th class="text-center" width="10%"><spring:message code="" text="Meter Size" /></th>
												<th class="text-center" width="10%"><spring:message code="" text="Meter Condition" /></th>
												<th class="text-center" width="10%"><spring:message code="" text="Municipal/Private Meter" /></th>
												<th class="text-center" width="10%"><spring:message code="" text="Meter Make" /></th>
												<th class="text-center buttonView" width="1%"><a data-placement="top" title="" class="btn btn-blue-2 btn-sm" data-original-title="<spring:message code="water.add"/>" id="addCutOffEntry" onclick="addCutOffEntry()"><i class="fa fa-plus"></i></a></th>
											</tr>
										</thead>
										<tbody>
											<c:choose>
												<c:when test="${command.cutOffConnRegiEntryList eq null || empty command.cutOffConnRegiEntryList}">
													<tr class="cutOffEntry0">
														<td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control" path="" id="gSrNo0" value="1" readonly="true"></form:input></td>
														<td><c:set var="baseLookupCode" value="CSZ" /> <form:select path="cutOffConnRegiEntryList[0].cnSize" class="form-control" id="cutOffEntryCnSize0" disabled="${command.viewMode eq 'Y' ? true : false }">
																<form:option value="0">
																	<spring:message code="water.select" text="Select" />
																</form:option>
																<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
																	<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
																</c:forEach>
															</form:select></td>

														<td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control hasNumber" path="cutOffConnRegiEntryList[0].meterNo" id="cutOffEntryMeterNo0"></form:input></td>
														<td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control" path="cutOffConnRegiEntryList[0].lr" id="cutOffEntryLr0"></form:input></td>
														<td><c:set var="baseLookupCode" value="MSZ" /> <form:select path="cutOffConnRegiEntryList[0].meterSize" class="form-control" id="cutOffEntryMeterSize0" disabled="${command.viewMode eq 'Y' ? true : false }">
																<form:option value="0">
																	<spring:message code="water.select" text="Select" />
																</form:option>
																<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
																	<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
																</c:forEach>
															</form:select></td>

														<td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control" path="cutOffConnRegiEntryList[0].meterCond" id="cutOffEntryMeterCond0"></form:input></td>
														<td><c:set var="baseLookupCode" value="WMO" /> <form:select path="cutOffConnRegiEntryList[0].meterType" class="form-control" id="cutOffEntryMeterType0" disabled="${command.viewMode eq 'Y' ? true : false }">
																<form:option value="0">
																	<spring:message code="water.select" text="Select" />
																</form:option>
																<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
																	<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
																</c:forEach>
															</form:select></td>

														<%-- <td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control" path="cutOffConnRegiEntryList[0].meterMake" id="cutOffEntryMeterMake0"></form:input></td> --%>
														<td><c:set var="baseLookupCode" value="MMK" /> <form:select path="cutOffConnRegiEntryList[0].meterMake" class="form-control" id="cutOffEntryMeterMake0" disabled="${command.viewMode eq 'Y' ? true : false }">
																<form:option value="0">
																	<spring:message code="water.select" />
																</form:option>
																<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
																	<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
																</c:forEach>
															</form:select></td>
														<td class="text-center"><a data-placement="top" title="" class="btn btn-danger btn-sm" data-original-title="<spring:message code="water.delete"/>" id="deleteCutOffEntry0" onclick="removeCutOffEntry(0)"><i class="fa fa-trash"></i></a></td>
														<form:input type="hidden" path="cutOffConnRegiEntryList[0].isDeleted" value="N" id="cutOffEntryDeleted0" />
													</tr>
												</c:when>
												<c:otherwise>
													<c:forEach var="link" varStatus="status" items="${command.cutOffConnRegiEntryList}">
														<tr class="cutOffEntry${status.count-1}">
															<td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control" path="" id="gSrNo${status.count-1}" value="${status.count}" readonly="true"></form:input></td>
															<td><c:set var="baseLookupCode" value="CSZ" /> <form:select path="cutOffConnRegiEntryList[${status.count-1}].cnSize" class="form-control" id="cutOffEntryCnSize${status.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }">
																	<form:option value="0">
																		<spring:message code="water.select" text="Select" />
																	</form:option>
																	<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
																		<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
																	</c:forEach>
																</form:select></td>

															<td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control hasNumber" path="cutOffConnRegiEntryList[${status.count-1}].meterNo" id="cutOffEntryMeterNo${status.count-1}"></form:input></td>
															<td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control" path="cutOffConnRegiEntryList[${status.count-1}].lr" id="cutOffEntryLr${status.count-1}"></form:input></td>
															<td><c:set var="baseLookupCode" value="MSZ" /> <form:select path="cutOffConnRegiEntryList[${status.count-1}].meterSize" class="form-control" id="cutOffEntryMeterSize${status.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }">
																	<form:option value="0">
																		<spring:message code="water.select" text="Select" />
																	</form:option>
																	<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
																		<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
																	</c:forEach>
																</form:select></td>

															<td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control" path="cutOffConnRegiEntryList[${status.count-1}].meterCond" id="cutOffEntryMeterCond${status.count-1}"></form:input></td>
															<td><c:set var="baseLookupCode" value="WMO" /> <form:select path="cutOffConnRegiEntryList[${status.count-1}].meterType" class="form-control" id="cutOffEntryMeterType${status.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }">
																	<form:option value="0">
																		<spring:message code="water.select" text="Select" />
																	</form:option>
																	<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
																		<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
																	</c:forEach>
																</form:select></td>

															<%-- <td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control" path="cutOffConnRegiEntryList[${status.count-1}].meterMake" id="cutOffEntryMeterMake${status.count-1}"></form:input></td> --%>
															<td><c:set var="baseLookupCode" value="MMK" /> <form:select path="cutOffConnRegiEntryList[${status.count-1}].meterMake" class="form-control" id="cutOffEntryMeterMake${status.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }">
																	<form:option value="0">
																		<spring:message code="water.select" />
																	</form:option>
																	<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
																		<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
																	</c:forEach>
																</form:select></td>
															<td class="text-center buttonView"><a data-placement="top" title="" class="btn btn-danger btn-sm" data-original-title="<spring:message code="water.delete"/>" id="deleteCutOffEntry${status.count-1}" onclick="removeCutOffEntry(${status.count-1})"><i class="fa fa-trash"></i></a></td>
															<form:input type="hidden" path="cutOffConnRegiEntryList[${status.count-1}].isDeleted" value="N" id="cutOffEntryDeleted${status.count-1}" />
														</tr>
													</c:forEach>
												</c:otherwise>
											</c:choose>
										</tbody>
									</table>
								</div>
							</c:otherwise>
						</c:choose>
					</div>

					<c:if test="${command.processPrint }">
						<div class="text-center">
							<button onclick="printDiv('CompView');" class="btn btn-primary hidden-print">
								<i class="fa fa-print"></i>
								<spring:message code="" text="Print" />
							</button>
						</div>
					</c:if>
				</form:form>
			</div>
		</div>
	</div>
</div>

