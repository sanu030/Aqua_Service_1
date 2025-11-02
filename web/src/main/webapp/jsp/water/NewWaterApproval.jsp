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
	/* }else{
		$(".consultantClass").hide();
		$(".mcgmClass").hide();
		$(".compTable").hide();
	}  */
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
}
function saveOrUpdate(element) {
	     return saveOrUpdateForm(element,"Your application for new Water connection saved successfully!", 'AdminHome.html', 'saveComplianceCertificate');

  }
  
function openCcnApprovalNewForm(){	
	var errorList = [];
	performValidation(errorList,'N');
	var currentCcnCount=$("#wingNo").val();
	var ccnListSize=$("#listSize").val();
	var csCcnStatus = $("#csCcnStatus").val();	
	var ccnStatusCode = $("#ccnStatus option:selected").attr("code").trim();// CCN Status Code
	var ccnStatType; // CCN Status should match with CCN status type.
	if ((ccnStatusCode != undefined && ccnStatusCode != "" && ccnStatusCode && ccnStatusCode == 'MSP')
			|| (ccnStatusCode != undefined && ccnStatusCode != ""
					&& ccnStatusCode && ccnStatusCode == 'CPX')) {
		ccnStatType = csCcnStatus.substr(0, 3);
	} else {
		ccnStatType = csCcnStatus.substr(0, 2);
	}
	if (ccnStatType == "MA" || ccnStatType == "CP" || ccnStatType == "SB") {
		if ($("#ccnNUmberLink").val() == "") {
			if(!($('#ccnStatus option:selected').attr('code').startsWith("CP") && $("#billingRule").val()=="Fixed Bill as per month")){
			errorList.push("Please Enter Link CCN Number");
			}
		}
	}	
	var csDate = $("#csDate").val();
	if (csDate == "" || csDate == undefined) {		
		errorList.push("Please Select Connection Date");
	}
	
	if(ccnListSize != undefined && currentCcnCount != undefined && ccnListSize == parseInt(currentCcnCount)+1 ){
		var decision = $('input[name="workflowActionDto.decision"]:checked').val();
		if(decision == undefined || decision == ""){
			errorList.push("Please Select Decision");		
		}
		errorList.push("Please Click Submit Button");
	}
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);

	}else{
	var requestData =__serializeForm("#NewWaterApproval");
  	var URL = 'NewWaterApproval.html?openNextPageDetail';
  	var	 ajaxResponse =__doAjaxRequest(URL,'POST',requestData, false);
  	$("#multiForm").html(ajaxResponse);
  	showConfirmBoxToProceed();
	}
	
}

function openNewWaterConnectionForm(count){		
	var requestData = {
			"wingNo" : count
	}
	var URL = 'NewWaterApproval.html?openPageDetail';
	var ajaxResponse = __doAjaxRequest(URL, 'POST', requestData, false);
	$("#multiForm").html(ajaxResponse);	
	$("#wingNo").val(count);
}

function showConfirmBoxToProceed() {
	var errMsgDiv = '.child-popup-dialog';
	var message = '';
	var ok = 'ok';
	var csCcn=$("#genratedCsCcn").val();
	message += '<h5 class=\'text-center text-blue-2 padding-5\'>' + "Connection No."+ csCcn +" generated Successfully.Please Note this CCN for generation of Additional Submeter CCN" + '</h5>';
	message += '<div class=\'text-center\'><input type=\'button\' class= "btn btn-success" value=\''+ ok + '\'  id=\'btnNo\' onclick="closeBox()"/></div>';
	$(errMsgDiv).addClass('ok-msg').removeClass('warn-msg');
	$(errMsgDiv).html(message);
	$(errMsgDiv).show();
	$('#btnNo').focus();
	showModalBoxWithoutClose(errMsgDiv);
}

function closeBox() {
	$.fancybox.close();	
}

</script>



<apptags:breadcrumb></apptags:breadcrumb>

<!-- Start Content here -->
<div class="content">
	<!-- Start info box -->
	<div class="widget">
		<div class="widget-header">
			<h2>New Water Connection(Approval)</h2>
			<div class="additional-btn">
				<a href="#" data-toggle="tooltip" data-original-title="Help"><i class="fa fa-question-circle fa-lg"></i><span class="hide">Help</span></a>
			</div>
		</div>
		<div id="multiForm">
			<div class="widget-content padding">
				<form:form action="NewWaterApproval.html" method="post" class="form-horizontal" name="NewWaterApproval" id="NewWaterApproval">
					<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv" style="display: none;"></div>
					<jsp:include page="/jsp/tiles/validationerror.jsp" />
					<form:input type="hidden" id="wingNo" path="buildingcount" />
					<form:input type="hidden" id="genratedCsCcn" path="csCcn" />
					<form:input type="hidden" id="listSize" value="${command.csmrInfoMap.size()}" path="" />
					<div class="panel-group accordion-toggle padding-bottom-20" id="accordion_single_collapse">
						<c:set var="loopCount" value='0' />
						<c:if test="${not empty command.attachmentList}">
							<div class="panel panel-default">
								<div class="panel-heading">
									<h4 class="panel-title">
										<a data-toggle="collapse" class="collapsed" data-parent="#accordion_single_collapse" href="#checkListDocs"><spring:message code="checklistVerification.tableCaption" /> </a>
									</h4>
								</div>
								<div id="checkListDocs" class="panel-collapse collapse">
									<div class="panel-body">
										<div class="table-responsive">
											<table class="table table-hover table-bordered table-striped">
												<tr>
													<th><spring:message code="checklistVerification.srNo" /></th>
													<th><spring:message code="checklistVerification.document" /></th>
													<th><spring:message code="checklistVerification.fileName" /></th>
													<%-- <th><spring:message code="checklist.remark" text="Remark"/></th>  --%>
												</tr>

												<c:forEach var="singleDoc" items="${command.documentsList}" varStatus="count">

													<c:if test="${count.index eq 0}">
														<input type="hidden" value=" ${fn:length(command.documentsList)}" id="attSize">
													</c:if>
													<tr>
														<td>${count.count}</td>
														<td>${singleDoc.lookUpDesc}</td>
														<td class="row1"><c:set var="links" value="${fn:split(singleDoc.defaultVal,',')}" /> <c:forEach items="${singleDoc.defaultVal}" var="download" varStatus="status">
																<apptags:filedownload filename="${singleDoc.lookUpCode}" dmsDocId="${singleDoc.lookUpType}" filePath="${download}" actionUrl="ComplianceCertificate.html?Download"></apptags:filedownload>
															</c:forEach></td>
														<%--  <td><form:textarea id="rej${count.index}" maxlength="100" path="attachmentList[${count.index}].clmRemark"  value="${singleDoc.extraStringField1}" cssClass="form-control" /> 
									<c:set var="loopCount" value="${count.index}" />
						   </td> 	 --%>
													</tr>
												</c:forEach>
											</table>
										</div>
									</div>
								</div>
							</div>
						</c:if>
					</div>
					<div class="form-group compDescisionClass margin-top-5">
						<div class="col-xs-6">
							<form:radiobutton class="pull-left margin-top-3 margin-left-5 " path="complianceDecision" value="CONSULTANT" />
							<span class="pull-left padding-left-30"> <span class="pull-left">1.Certification of work mentioned in the Permission Form through Consultant</span>
							</span>
						</div>
						<div class="col-xs-6">
							<form:radiobutton class="pull-left margin-top-3 margin-left-5" path="complianceDecision" value="MCGM" />
							<span class="pull-left padding-left-30">2.Certification of work mentioned in the Permission Form through M.C.G.M.</span>
						</div>

					</div>



					<div class="text-center compDescisionClass">
						<form:button type="button" class="btn btn-blue-2" onclick="submitDecision()" id="submitdiv">
							<spring:message code="water.btn.submit" />
						</form:button>
					</div>
					<c:if test="${empty command.complianceDocs}">
						<table class="table table-bordered compTable">
							<thead>
								<tr>
									<th colspan="4" class="text-center">Compliance of Permission Form of Labour Drinking /Construction Connection And Permanent Water Connection</th>
								</tr>
								<tr>
									<th class="text-center">Sr. No.</th>
									<th class="text-center" width="60%">Questions</th>
									<!-- <th class="text-center">Remarks If Any</th> -->
									<th class="text-center">Status / Uploading</th>
								</tr>
							</thead>
							<tbody>
								<c:set var="countIndex" value="0"></c:set>
								<c:forEach items="${command.complianceMaster}" var="compMaster" varStatus="status">
									<c:choose>
										<c:when test="${compMaster.abmAdcrCompCode eq 'COTM'}">
											<c:set var="compClass" value="mcgmClass"></c:set>
										</c:when>
										<c:otherwise>
											<c:set var="compClass" value="consultantClass"></c:set>
										</c:otherwise>
									</c:choose>

									<tr class="${compClass}">
										<th class="text-center" id="mcgmId">${status.count}</th>
										<td>${compMaster.abmAdcrCompDesc}</td>
										<%-- 	<td><form:textarea rows="1" cols="50" class="form-control padding-left-10" path="complianceDetail[${status.index}]."></form:textarea></td> --%>
										<td><form:hidden path="complianceDetail[${status.index}].abmAdcrCompCode" value="${compMaster.abmAdcrCompCode}" /> <c:choose>
												<c:when test="${compMaster.abmAdcrCompCode eq 'CDRN' || compMaster.abmAdcrCompCode eq 'CPLM' || compMaster.abmAdcrCompCode eq 'CMTC' || compMaster.abmAdcrCompCode eq 'CELC'|| compMaster.abmAdcrCompCode eq 'COTH' || compMaster.abmAdcrCompCode eq 'COTM'}">
													<label class="btn btn-primary btn-md"> <apptags:formField fieldType="7" labelCode="" hasId="true" fieldPath="errors[${status.index}]" isMandatory="false" showFileNameHTMLId="true" fileSize="BND_COMMOM_MAX_SIZE" maxFileCount="CHECK_LIST_MAX_COUNT" validnFunction="CHECK_LIST_VALIDATION_EXTENSION" currentCount="${status.index}" />
													</label>
													<c:set var="countIndex" value="${countIndex+1}"></c:set>
												</c:when>
												<c:otherwise>
													<div class="padding-top-10 padding-left-20">
														<form:radiobutton path="complianceDetail[${status.index}].abmAdcrCompType" value="Y" class="pull-left margin-top-0 margin-right-5"></form:radiobutton>
														<label class="pull-left margin-right-30">Yes</label>
														<form:radiobutton path="complianceDetail[${status.index}].abmAdcrCompType" value="N" class="pull-left margin-top-0 margin-right-5"></form:radiobutton>
														<label class="pull-left">No</label>
													</div>
												</c:otherwise>
											</c:choose></td>
									</tr>
								</c:forEach>

							</tbody>
						</table>
					</c:if>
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
														<td class="text-center">${lookUp.documentType}</td>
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
							<jsp:include page="/jsp/water/CompliacneNewWaterInfo.jsp"></jsp:include>
							
								<div class="panel panel-default">
								<div class="panel-heading">
									<h4 class="panel-title">
										<a data-toggle="collapse" class="" data-parent="#accordion_single_collapse" href="#CheckAction"><spring:message code="workflow.checkAct.userAct" /></a>
									</h4>
								</div>

								<c:set var="radioButtonsRequired" value="Approve" />
								<c:set var="radioButtonsRequiredVal" value="APPROVED" />


								<div class="panel-body">
									<div class="form-group">
										<apptags:radio cssClass="addInfo" radioLabel="${radioButtonsRequired}" radioValue="${radioButtonsRequiredVal}" labelCode="work.estimate.approval.decision" path="workflowActionDto.decision"></apptags:radio>
									</div>
								</div>

								<div class="form-group padding-top-20">
									<apptags:textArea labelCode="workflow.checkAct.remark" path="workflowActionDto.comments" isMandatory="true" cssClass="mandColorClass comment" maxlegnth="200" />
								</div>

							</div>

							<div class="text-center">
								<c:if test="${command.applicationType eq 'H' || command.applicationType eq 'P' || command.applicationType eq 'NR' || command.applicationType eq 'R'}">

									<form:button type="button" class="btn btn-blue-2" onclick="saveOrUpdateOldCCN(this,'A')" id="submitdiv">
										<spring:message code="" text="Add One More CCN" />
									</form:button>
								</c:if>
								<form:button type="button" class="btn btn-blue-2" onclick="saveOrUpdateOldCCN(this,'0')" id="submitdiv">
									<spring:message code="water.btn.submit" />
								</form:button>
								<input type="button" class="btn btn-danger" onclick="window.location.href='AdminHome.html'" value="<spring:message code="water.btn.cancel"/>" />
							</div>
						</c:when>
						<c:otherwise>


							<form:hidden path="mainCompDto.decisionFlag" id="decisionFlag" />
							<div class="consultantClass padding-top-20">
								<jsp:include page="/jsp/water/ComplianceCertiDetails.jsp"></jsp:include>

								<h4 class="panel-title">
									<label><spring:message code="" text="Following Connections are made and entry is made in connection register" /></label>
								</h4>

								<table class="table table-bordered" id="table_ConnEntry">
									<thead>
										<tr>
											<th colspan="16" class="text-center"></th>
										</tr>
										<tr>
											<th class="text-center" width="2%"><spring:message code="" text="Sr. No." /></th>
											<th class="text-center" width="10%"><spring:message code="" text="Building Number/Wing" /></th>
											<th class="text-center" width="10%"><spring:message code="" text="Connection Size" /></th>
											<th class="text-center" width="10%"><spring:message code="" text="Internal Pipe Size" /></th>
											<th class="text-center" width="20%"><spring:message code="" text="Meter Size" /></th>
											<th class="text-center" width="10%"><spring:message code="" text="Main Meter/ Downtake Meter" /></th>
											<th class="text-center" width="30%"><spring:message code="" text="Municipal/Private Meter" /></th>
											<th class="text-center" width="27%"><spring:message code="" text="Meter Make" /></th>
											<th class="text-center" width="27%"><spring:message code="" text="Meter Location" /></th>
											<th class="text-center" width="27%"><spring:message code="" text="Test Certificate Number" /></th>
											<th class="text-center" width="10%"><spring:message code="" text="Connection feeding to portion" /></th>
											<th class="text-center" width="27%"><spring:message code="" text="U/s" /></th>
											<th class="text-center" width="27%"><spring:message code="" text="Date of connection" /></th>
											<th class="text-center" width="20%"><spring:message code="" text="Connection Code Number" /></th>
											<th class="text-center" width="307%"><spring:message code="" text="Remark" /></th>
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

													<td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control" path="createdConnRegiEntryList[0].mainDwntake" id="connEntryMainDwntake0"></form:input></td>
													<td><c:set var="baseLookupCode" value="WMO" /> <form:select path="createdConnRegiEntryList[0].meterType" class="form-control" id="connEntryMeterType0" disabled="${command.viewMode eq 'Y' ? true : false }">
															<form:option value="0">
																<spring:message code="water.select" text="Select" />
															</form:option>
															<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
																<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
															</c:forEach>
														</form:select></td>

													<td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control" path="createdConnRegiEntryList[0].meterMake" id="connEntryMeterMake0"></form:input></td>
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

													<td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control" path="createdConnRegiEntryList[0].connDate" id="connEntryConnDate0"></form:input></td>
													<td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control" path="createdConnRegiEntryList[0].connCodeNo" id="connEntryConnCodeNo0"></form:input></td>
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

														<td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control" path="createdConnRegiEntryList[${status.count-1}].mainDwntake" id="connEntryMainDwntake${status.count-1}"></form:input></td>
														<td><c:set var="baseLookupCode" value="WMO" /> <form:select path="createdConnRegiEntryList[${status.count-1}].meterType" class="form-control" id="connEntryMeterType${status.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }">
																<form:option value="0">
																	<spring:message code="water.select" text="Select" />
																</form:option>
																<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
																	<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
																</c:forEach>
															</form:select></td>

														<td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control" path="createdConnRegiEntryList[${status.count-1}].meterMake" id="connEntryMeterMake${status.count-1}"></form:input></td>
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

														<td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control" path="createdConnRegiEntryList[${status.count-1}].connDate" id="connEntryConnDate${status.count-1}"></form:input></td>
														<td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control" path="createdConnRegiEntryList[${status.count-1}].connCodeNo" id="connEntryConnCodeNo${status.count-1}"></form:input></td>
														<td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control" path="createdConnRegiEntryList[${status.count-1}].remark" id="connEntryRemark${status.count-1}"></form:input></td>
														<td class="text-center buttonView"><a data-placement="top" title="" class="btn btn-danger btn-sm" data-original-title="<spring:message code="water.delete"/>" id="deleteConnEntry${status.count-1}" onclick="removeConnEntry(${status.count-1})"><i class="fa fa-trash"></i></a></td>
														<form:input type="hidden" path="createdConnRegiEntryList[${status.count-1}].isDeleted" value="N" id="connEntryDeleted${status.count-1}" />
													</tr>
												</c:forEach>
											</c:otherwise>
										</c:choose>
									</tbody>
								</table>

								<table class="table table-bordered" id="table_CutOffEntry">
									<thead>
										<tr>
											<th colspan="9" class="text-center">Details of Cut off Metered Connections</th>
										</tr>
										<tr>
											<th class="text-center" width="1%"><spring:message code="" text="Sr. No." /></th>
											<th class="text-center" width="7%"><spring:message code="" text="Connection Size" /></th>
											<th class="text-center" width="10%"><spring:message code="" text="Meter Number" /></th>
											<th class="text-center" width="10%"><spring:message code="" text="IR" /></th>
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

													<td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control" path="cutOffConnRegiEntryList[0].meterMake" id="cutOffEntryMeterMake0"></form:input></td>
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

														<td><form:input type="text" disabled="${command.viewMode eq 'Y' ? true : false }" class="form-control" path="cutOffConnRegiEntryList[${status.count-1}].meterMake" id="cutOffEntryMeterMake${status.count-1}"></form:input></td>
														<td class="text-center buttonView"><a data-placement="top" title="" class="btn btn-danger btn-sm" data-original-title="<spring:message code="water.delete"/>" id="deleteCutOffEntry${status.count-1}" onclick="removeCutOffEntry(${status.count-1})"><i class="fa fa-trash"></i></a></td>
														<form:input type="hidden" path="cutOffConnRegiEntryList[${status.count-1}].isDeleted" value="N" id="cutOffEntryDeleted${status.count-1}" />
													</tr>
												</c:forEach>
											</c:otherwise>
										</c:choose>
									</tbody>
								</table>
							</div>

							<div id="newwaterFormPage">
								<c:forEach items="${command.csmrInfoMap }" varStatus="status" var="map">
									<a href="#" onclick="openNewWaterConnectionForm(${status.index})"> <c:if test="${map.value.csCcn ne null }">
											<c:choose>
												<c:when test="${status.index eq command.buildingcount}">
													<input type="button" class="btn btn btn-default" value="<spring:message code="" text="CCN No-${status.count} : ${map.value.csCcn}"/>" />
												</c:when>
												<c:otherwise>
													<input type="button" class="btn btn btn-info" value="<spring:message code="" text="CCN No-${status.count} : ${map.value.csCcn}"/>" />
												</c:otherwise>
											</c:choose>
										</c:if> <c:if test="${map.value.csCcn eq null }">
											<c:choose>
												<c:when test="${status.index eq command.buildingcount}">
													<input type="button" class="btn btn btn-default" value="<spring:message code="" text="CCN No-${status.count}"/>" />
												</c:when>
												<c:otherwise>
													<input type="button" class="btn btn btn-info" value="<spring:message code="" text="CCN No-${status.count}"/>" />
												</c:otherwise>
											</c:choose>
										</c:if>
									</a>
								</c:forEach>
								<jsp:include page="/jsp/water/CompliacneNewWaterInfo.jsp"></jsp:include>

							</div>





















































							<div class="panel panel-default">
								<div class="panel-heading">
									<h4 class="panel-title">
										<a data-toggle="collapse" class="" data-parent="#accordion_single_collapse" href="#CheckAction"><spring:message code="workflow.checkAct.userAct" /></a>
									</h4>
								</div>

								<%-- 	<apptags:CheckerAction hideForward="true"></apptags:CheckerAction> --%>

								<c:set var="radioButtonsRequired" value="Approve" />
								<c:set var="radioButtonsRequiredVal" value="APPROVED" />

								<%-- 
						<c:set var="radioButtonsRequired" value="${radioButtonsRequired},Send Back" />
						<c:set var="radioButtonsRequiredVal" value="${radioButtonsRequiredVal},SEND_BACK" /> --%>


								<div class="panel-body">
									<div class="form-group">
										<apptags:radio cssClass="addInfo" radioLabel="${radioButtonsRequired}" radioValue="${radioButtonsRequiredVal}" labelCode="work.estimate.approval.decision" path="workflowActionDto.decision"></apptags:radio>
									</div>
								</div>

								<div class="form-group padding-top-20">
									<apptags:textArea labelCode="workflow.checkAct.remark" path="workflowActionDto.comments" isMandatory="true" cssClass="mandColorClass comment" maxlegnth="200" />
								</div>

							</div>









							<%-- <apptags:CheckerActionForNewWater hideRejection="true" hideFinalRejection="true" ></apptags:CheckerActionForNewWater> --%>

							<div class="text-center">
								<c:if test="${command.applicationType eq 'H' || command.applicationType eq 'P' || command.applicationType eq 'NR' || command.applicationType eq 'R'}">
									<form:button type="button" class="btn btn-blue-2" onclick="openCcnApprovalNewForm()" id="submitdiv">
										<spring:message code="" text="Add One More CCN" />
									</form:button>
								</c:if>
								<form:button type="button" class="btn btn-blue-2" onclick="saveOrUpdateConnection(this,'0')" id="submitdiv">
									<spring:message code="water.btn.submit" />
								</form:button>
								<input type="button" class="btn btn-danger" onclick="window.location.href='AdminHome.html'" value="<spring:message code="water.btn.cancel"/>" />
							</div>
						</c:otherwise>
					</c:choose>

				</form:form>
			</div>
		</div>
	</div>
</div>

