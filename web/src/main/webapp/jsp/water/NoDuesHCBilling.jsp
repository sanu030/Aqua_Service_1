<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/file-upload.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script>
	$(document).ready(function() {
		if ($("#billCheck").val() == 'Y') {
			$("#billCheck").prop('checked', true);
		} else {
			$("#billCheck").prop('checked', false);
		}

	});
	

	function addTableRow2(tableId, isDataTable) {	
		var id = "#" + tableId;
		
		$(".datepicker").datepicker("destroy");
		var content = $('' + id + ' tr').last().clone();
		$('' + id + ' tr').last().after(content);
		
		content.find("input:text").val('');
		content.find("input:hidden").val('');
		content.find("textarea").val('');
		content.find("select").val('');
		content.find('div.chosen-container').remove();
		content.find("input:checkbox").removeAttr('checked');
		reOrderTableIdSequence2(id);
		$('.datepicker').datepicker({
			dateFormat : 'dd/mm/yy',
			changeMonth : true,
			changeYear : true
		});
		if(isDataTable == undefined || isDataTable) {
			// adding datatable specific properties
			dataTableProperty(id);
		}
	}


	function reOrderTableIdSequence2(tableId) {
		
		var noOfTds;
		var type = [];
		var name = [];
		var id = [];
		var text;
		var hidden;
		var select;
		var checkbox;
		var textarea;

		// Extracting all the inputs present in first Row
		var allInputs = $("" + tableId + " tbody tr:first").find(":input");
		noOfTds = allInputs.length;
		for (var td = 0, l = noOfTds; td < l; td++) {
			type[td] = allInputs[td].type;
			name[td] = allInputs[td].name;
			id[td] = allInputs[td].id;
		}

		// reorder the Table-Elements
		$("" + tableId + " tbody tr")
				.each(
						function(i) {
							text = 0;
							hidden = 0;
							select = 0;
							checkbox = 0;
							textarea = 0;

							for (var flowTd = 0; flowTd <= noOfTds; flowTd++) {
								if (type[flowTd] == 'text') {

									$(this)
											.find("input:text:eq(" + text + ")")
											.attr(
													"id",
													id[flowTd].replace(
															/[^a-zA-Z]/g, i))
											.attr(
													"name",
													name[flowTd]
															.replace(
																	/[^a-zA-Z\[\]\.\$]/g,
																	i));

									if (text == 0) {
										var num = "#"
												+ id[flowTd].replace(/[^a-zA-Z]/g,
														'');
										$("" + num + "" + i).val(i + 1);
									}
									text++;
								}
								if (type[flowTd] == 'hidden') {
									$(this).find("input:hidden:eq(" + hidden + ")")
											.attr(
													"id",
													id[flowTd].replace(
															/[^a-zA-Z]/g, i)).attr(
													"name",
													name[flowTd].replace(
															/[^a-zA-Z\[\]\.\_\$]/g,
															i));
									hidden++;

								}

								if (type[flowTd] == 'select-one') {
									$(this).find("select:eq(" + select + ")").attr(
											"id",
											id[flowTd].replace(/[^a-zA-Z]/g, i))
											.attr(
													"name",
													name[flowTd].replace(
															/[^a-zA-Z\[\]\.\_\$]/g,
															i));
										$(".chosen-select-no-results").trigger("change");
										$(".chosen-select-no-results").chosen();
									select++;

								}

								if (type[flowTd] == 'textarea') {
									$(this).find("textarea:eq(" + textarea + ")")
											.attr(
													"id",
													id[flowTd].replace(
															/[^a-zA-Z]/g, i)).attr(
													"name",
													name[flowTd].replace(
															/[^a-zA-Z\[\]\.\_\$]/g,
															i));
									textarea++;

								}

								if (type[flowTd] == 'checkbox') {
									$(this).find(
											"input:checkbox:eq(" + checkbox + ")")
											.attr(
													"id",
													id[flowTd].replace(
															/[^a-zA-Z]/g, i)).attr(
													"name",
													name[flowTd].replace(
															/[^a-zA-Z\[\]\.\_\$]/g,
															i));
									checkbox++;

								}
							}
						});
	}
	
	function getAfter2001Data(index) {
		var data = $("#afterCcnNo" + index).val();

		var requestUrl = "NoDuesHCBilling.html?serachCcnOutStanding";

		var requestData = {
			"csCcn" : data
		};

		var ajaxResponse = __doAjaxRequest(requestUrl, 'POST', requestData, false, 'json');
		if (ajaxResponse) {
			var responseData = ajaxResponse;
			if (ajaxResponse.outStanding == null || ajaxResponse.outStanding == 'undefined' || ajaxResponse.outStanding == '') {
				$("#afterSrNo" + index).attr("value", index +1);
				$("#afterOutStanding" + index).attr("value", 0);
				$("#afterOutStanding" + index).val(0);
				showErrormsgboxTitle("No OutStanding Bill Found for '" + data + "' CCN Number");
			} else {
				$("#afterSrNo" + index).attr("value", index +1);
				$("#afterCcnNo" + index).attr("value", responseData.ccnNo);
				$("#afterOutStanding" + index).attr("value", responseData.outStanding);
				$("#afterCcnNo" + index).val(responseData.ccnNo);
				$("#afterOutStanding" + index).val(responseData.outStanding);
			}

		}

	}
	
	

	function getPriorData(index) {
		var data = $("#ccnNo" + index).val();

		var requestUrl = "NoDuesHCBilling.html?serachPriorConnectionOutStanding";

		var requestData = {
			"csCcn" : data
		};

		var ajaxResponse = __doAjaxRequest(requestUrl, 'POST', requestData, false, 'json');
		if (ajaxResponse) {
			var responseData = ajaxResponse;
			if (ajaxResponse.outStanding == null || ajaxResponse.outStanding == 'undefined' || ajaxResponse.outStanding == '') {
				$("#meterSrNo" + index).attr("value", index +1);
				$("#waterCharge" + index).attr("value", 0).val(0);
				$("#sewerageCharge" + index).attr("value", 0).val(0);
				$("#meterCharge" + index).attr("value", 0).val(0);
				$("#additionalCharge" + index).attr("value", 0).val(0);
				$("#outStanding" + index).attr("value", 0).val(0);
				showErrormsgboxTitle("No Prior Bill Found for '" + data + "' CCN Number");
			} else {
				$("#meterSrNo" + index).attr("value", index +1);
				$("#ccnNo" + index).attr("value", responseData.ccnNo).val(responseData.ccnNo);
				$("#waterCharge" + index).attr("value", responseData.waterCharge).val(responseData.waterCharge);
				$("#sewerageCharge" + index).attr("value", responseData.sewerageCharge).val(responseData.sewerageCharge);
				$("#meterCharge" + index).attr("value", responseData.meterCharge).val(responseData.meterCharge);
				$("#additionalCharge" + index).attr("value", responseData.additionalCharge).val(responseData.additionalCharge);
				$("#outStanding" + index).attr("value", responseData.outStanding).val(responseData.outStanding);
			}

		}

	}
	
	function viewApplication() {
		var appId = $('#appId').val();
		var requestData = {
			'applicationNumber' : appId
		}
		var returnData = __doAjaxRequest('NoDuesApplicationForm.html?getApplicationData', 'POST', requestData, false, 'html');
		openPopupWithResponse(returnData);
	}

	function saveOrUpdateHCBilling(element) {
		var errorList = [];

		if ($("#billCheck").is(':checked')) {
			$("#billCheck").prop('checked', true).val('Y');

		} else {
			$("#billCheck").prop('checked', true).val('N');
		}

		if (errorList.length > 0) {
			$("#errorDiv").show();
			displayErrorsOnPage(errorList);
		} else {
			return saveOrUpdateForm(element, "Your application for new Water connection saved successfully!", 'AdminHome.html', 'saveHCBilling');
		}
	}

	function deleteEntry(tableId, obj, ids) {
		if (ids != "1") {
			deleteTableRow(tableId, obj, ids, false);
		}
	}
	
	function viewProcess(processName) {
		var requestData = {};
		var URL = 'NoDuesBillGeneration.html?' + processName;
		var ajaxResponse = __doAjaxRequest(URL, 'POST', requestData, false);
		openPopupWithResponse(ajaxResponse);

	}
	
	function addAfter2001(){
		var content =	$("#tbl_afterOutstanding").find('tr:eq(1)').clone();	
		content.find("input:text").val('');
		$("#tbl_afterOutstanding").append(content);
		reOrderTabIdAfter2001('.afterClass');  
	}
	
	function addPrior2001(){
		var content =	$("#tbl_outstanding").find('tr:eq(1)').clone();	
		content.find("input:text").val('');
		$("#tbl_outstanding").append(content);
		reOrderTabIdPrior2001('.priorClass');  
	}

	function reOrderTabIdPrior2001(classNameSecond) {		
		$(classNameSecond).each(function(i) {
			$(this).closest("tr").attr("id", "priorrow" +(i));
			   $(this).find("input:text:eq(0)").attr("id", "meterSrNo"+i).html(i+1).val(i+1);			   
			   $(this).find("input:text:eq(1)").attr("id", "ccnNo"+(i)).attr("name", "hcBillingDTO.outStandingDtoList[" + (i) + "].ccnNo").attr("onblur", "getPriorData("+(i) + ")");
			   $(this).find("input:text:eq(2)").attr("id", "waterCharge"+(i)).attr("name", "hcBillingDTO.outStandingDtoList[" + (i) + "].waterCharge");
			   $(this).find("input:text:eq(3)").attr("id", "sewerageCharge"+(i)).attr("name", "hcBillingDTO.outStandingDtoList[" + (i) + "].sewerageCharge");
			   $(this).find("input:text:eq(4)").attr("id", "meterCharge"+(i)).attr("name", "hcBillingDTO.outStandingDtoList[" + (i) + "].meterCharge");
			   $(this).find("input:text:eq(5)").attr("id", "additionalCharge"+(i)).attr("name", "hcBillingDTO.outStandingDtoList[" + (i) + "].additionalCharge");
			   $(this).find("input:text:eq(6)").attr("id", "outStanding"+(i)).attr("name", "hcBillingDTO.outStandingDtoList[" + (i) + "].outStanding");
			   $(this).find("a:eq(0)").attr("id", "deleteConnectionprior"+i);
			   $(this).find("#deleteConnectionprior"+i).attr("onclick", "removePrior("+(i) + ")");
		});
		
}

	function reOrderTabIdAfter2001(classNameSecond) {		
			$(classNameSecond).each(function(i) {
				$(this).closest("tr").attr("id", "afterrow" +(i));
				   $(this).find("input:text:eq(0)").attr("id", "afterSrNo"+i).html(i+1).val(i+1);			   
				   $(this).find("input:text:eq(1)").attr("id", "afterCcnNo"+(i)).attr("name", "hcBillingDTO.after2001OutStandingDtoList[" + (i) + "].ccnNo").attr("onblur", "getAfter2001Data("+(i) + ")");
				   $(this).find("input:text:eq(2)").attr("id", "afterOutStanding"+(i)).attr("name", "hcBillingDTO.after2001OutStandingDtoList[" + (i) + "].outStanding");
				   $(this).find("a:eq(0)").attr("id", "deleteConnection"+i);
				   $(this).find("#deleteConnection"+i).attr("onclick", "removeAfter("+(i) + ")");
			});
			
	}

	function removeAfter(index){
		if($('#tbl_afterOutstanding tr').size()>2){
			$("#afterrow"+index).remove();
			reOrderTabIdAfter2001('.afterClass');
		}else{
			var msg="can not remove";
			showErrormsgboxTitle(msg);
		}
	}
	
	function removePrior(index){
		if($('#tbl_outstanding tr').size()>2){
			$("#priorrow"+index).remove();
			reOrderTabIdPrior2001('.priorClass');
		}else{
			var msg="can not remove";
			showErrormsgboxTitle(msg);
		}
	}

</script>

<apptags:breadcrumb></apptags:breadcrumb>
<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>HC Billing</h2>
			<apptags:helpDoc url="NoDuesHCBilling.html"></apptags:helpDoc>
		</div>
		<div class="widget-content padding">
			<div class="mand-label clearfix">
				<span><spring:message code="water.fieldwith" /> <i class="text-red-1">*</i> <spring:message code="water.ismandtry" /> </span>
			</div>
		</div>
		<form:form action="NoDuesHCBilling.html" class="form-horizontal form" name="NoDuesHCBilling" id="NoDuesHCBilling">
			<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv" style="display: none;"></div>
			<jsp:include page="/jsp/tiles/validationerror.jsp" />
			<div class="panel-group accordion-toggle" id="accordion_single_collapse">
				<div id="NoDuesHCBillingDiv">

					<input type="hidden" id="appId" value="${command.noDuesDto.applicationId}" /> <input type="hidden" id="taskId" value="${command.workflowActionDto.taskId}" /> <input type="hidden" id="serviceId" value="${command.serviceId}" />

					<table class="table table-bordered">
						<tbody>
							<tr>
								<th>Applicant Name:</th>
								<td>${command.applicantDetailDto.applicantFirstName}&nbsp;${command.applicantDetailDto.applicantMiddleName}&nbsp;${command.applicantDetailDto.applicantLastName}</td>
								<th>IDN No.:</th>
								<td>${command.noDuesDto.applicationId}</td>
								<th>Creation Date:</th>
								<td>${command.noDuesDto.applicationDate}</td>
							</tr>
							<tr>
								<th>Application For Issuing No Dues Certificate At:</th>
								<td colspan="5">${command.siteAddress}</td>
							</tr>
						</tbody>
					</table>
					<br />
					<c:if test="${command.processLevelVisible eq 'NoDuesHCBilling' }">
					<button type="button" class="btn btn btn-primary" onclick="viewApplication()" id="submitdiv">
						<spring:message code="" text="Applicant Request Data" />
					</button>
					<a href="#" onclick="viewProcess('noDuesUploadSiteMap')"><input type="button" class="btn btn btn-info" value="<spring:message code="" text="Upload Site Map"/>" /></a> <a href="#" onclick="viewProcess('msRemarkView')"><input type="button" class="btn btn btn-info" value="<spring:message code="" text="MS Rermark"/>" /></a>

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
																<apptags:filedownload filename="${singleDoc.lookUpCode}" dmsDocId="${singleDoc.lookUpType}" filePath="${download}" actionUrl="MsRemark.html?Download"></apptags:filedownload>
															</c:forEach></td>
													</tr>
												</c:forEach>
											</table>
										</div>
									</div>
								</div>
							</div>
						</c:if>
					</div>
					</c:if>

					<div class="panel-heading">
						<h4 class="panel-title">
							<a data-toggle="collapse" class="collapsed" data-parent="#accordion_single_collapse" href="#ConsumerDetails"> <spring:message code="" text="Existing CCN No Details" /></a>
						</h4>
					</div>
					<table class="table table-bordered" id="tbl2">
						<thead>
							<tr>
								<th class="text-center" width="2%">Sr. No.</th>
								<th class="text-center" width="9%">Connection Code (CCN)</th>
								<th class="text-center" width="15%">Secretory Name</th>
								<th class="text-center" width="9%">Case No.</th>
								<th class="text-center" width="9%">MRB No. / Folio No.</th>
								<th class="text-center" width="5%">CCN Status</th>
								<th class="text-center" width="5%">Under Section Of MMC Act</th>
								<th class="text-center" width="5%">WC Rate</th>
								<th class="text-center" width="5%">OS Bill Amount AS On Date</th>
								<th class="text-center" width="5%">Meter Size</th>
								<th class="text-center" width="5%">Connection Size</th>
								<th class="text-center" width="10%">Last Bill Date</th>
								<th class="text-center" width="10%">File Status</th>
								
							</tr>
						</thead>
						<tbody>
							<c:forEach items="${command.linkDetails}" var="data" varStatus="status">
								<tr>
									<td><form:input type="text" class="form-control" path="" id="iiSrNo0" value="${status.count}" readonly="true"></form:input></td>
									<td><form:input type="text" class="form-control" path="" id="iconsumerNo0" value="${data.lcOldccn}" readonly="true"></form:input></td>
									<td><form:input type="text" class="form-control" path="" id="isecretory0" value="${data.secretoryName}" readonly="true"></form:input></td>
									<td><form:input type="text" class="form-control" path="" id="icaseNo0" value="${data.csIdn.csCaseN}" readonly="true"></form:input></td>
									<td><form:input type="text" class="form-control" path="" id="ifolioNo0" value="${data.folioNo}" readonly="true"></form:input></td>
									<td><form:input type="text" class="form-control" path="" id="iccnStatus0" value="${data.csIdn.csCcnStatus}" readonly="true"></form:input></td>
									<td><form:input type="text" class="form-control" path="" id="iact0" value="${data.csIdn.sectionDesc}" readonly="true"></form:input></td>
									<td><form:input type="text" class="form-control" path="" id="irate0" value="${data.csIdn.rateCode}" readonly="true"></form:input></td>
									<td><form:input type="text" class="form-control" path="" id="iosBill0" value="${data.osAmount}" readonly="true"></form:input></td>
									<td><form:input type="text" class="form-control" path="" id="imetersize0" value="${data.meterSize}" readonly="true"></form:input></td>
									<td><form:input type="text" class="form-control" path="" id="iccnSize0" value="${data.ccnSize}" readonly="true"></form:input></td>
									<td><form:input type="text" class="form-control" path="" id="ibilldate0" value="${data.billDate}" readonly="true"></form:input></td>
									<td><form:input type="text" class="form-control" path="" id="ifileStatus0" value="${data.fileStatus}" readonly="true"></form:input></td>
								</tr>
							</c:forEach>
						</tbody>
					</table>


					<div class="form-group">
						<label for="" class="col-sm-3 control-label">To raise the bills till date </label>
						<div class="col-sm-1">
							<form:checkbox path="hcBillingDTO.outStandingDtoList[0].billCheck" id="billCheck" value="${command.hcBillingDTO.outStandingDtoList[0].billCheck eq 'Y' ? 'Y' : 'N'}" cssClass="pull-left margin-top-10 margin-left-25" disabled="${command.viewMode eq 'Y' ? true : false }" />
						</div>
					</div>

					<div id="after2001Div">
						<h4>Outstanding After 01/04/2001 (if Any) :</h4>
					</div>
					<table class="table table-bordered table-fixed" id="tbl_afterOutstanding" style="table-layout: solid #848484 !important">
						<thead>
							<tr>
								<th class="text-center" width="5%">Sr No</th>
								<th class="text-center" width="5%">CCN Number</th>
								<th class="text-center" width="5%">Total Outstanding Amount After 01/04/2001</th>
								<th class="text-center" width="2%"><a data-placement="top" title="Add" class="btn btn-blue-2 btn-sm" data-original-title="<spring:message code="water.add"/>" id="addMeter" onclick="addAfter2001();"><i class="fa fa-plus"></i></a></th>
							</tr>
						</thead>
						<tbody>
							<c:choose>
								<c:when test="${empty command.hcBillingDTO.after2001OutStandingDtoList}">
									<tr id="after0" class="afterClass">
										<td><form:input class="form-control" value="1" type="text" id="afterSrNo0" path="" readonly="true" /></td>
										<td><form:input path="hcBillingDTO.after2001OutStandingDtoList[0].ccnNo" class="form-control text-center" type="text" id="afterCcnNo0" disabled="${command.viewMode eq 'Y' ? true : false }" onblur="getAfter2001Data(0);" /></td>
										<td><form:input path="hcBillingDTO.after2001OutStandingDtoList[0].outStanding" class="form-control text-center hasDecimal" type="text" id="afterOutStanding0" disabled="${command.viewMode eq 'Y' ? true : false }" readonly="true" /></td>
										<td class="text-center" style="white-space: nowrap"><a data-placement="top" title="Delete" class="btn btn-danger btn-sm" data-original-title="<spring:message code="water.delete"/>" id="deleteConnection0" onclick="removeAfter(0)"><i class="fa fa-trash"></i></a></td>
									</tr>

								</c:when>
								<c:otherwise>
									<c:forEach var="link" varStatus="status" items="${command.hcBillingDTO.after2001OutStandingDtoList}">
										<tr id="after${status.count-1}" class="afterClass">
											<td><form:input class="form-control" value="${status.count}" type="text" id="meterSrNo${status.count-1}" path="" readonly="true" /></td>
											<td><form:input path="hcBillingDTO.after2001OutStandingDtoList[${status.count-1}].ccnNo" class="form-control text-center" type="text" id="afterCcnNo${status.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }" onblur="getAfter2001Data(${status.count-1});" /></td>
											<td><form:input path="hcBillingDTO.after2001OutStandingDtoList[${status.count-1}].outStanding" class="form-control text-center hasDecimal" type="text" id="afterOutStanding${status.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }" readonly="true" /></td>
											<td class="text-center" style="white-space: nowrap"><a data-placement="top" title="Delete" class="btn btn-danger btn-sm" data-original-title="<spring:message code="water.delete"/>" id="deleteConnection${status.count-1}" onclick="removeAfter(${status.count-1})"><i class="fa fa-trash"></i></a></td>

										</tr>
									</c:forEach>
								</c:otherwise>
							</c:choose>
						</tbody>
					</table>
					<div>
								<label class=" col-sm-8 text-red text-bold text-small" for=""><spring:message code="" text="NOTE : If the details of Outstanding Prior 01/04/2001 are not available in system but audited the same and entered it manually." /></label>
							</div>
					<div id="auditDiv">
						<h4>Outstanding prior to 01/04/2001 (if Any) :</h4>
					</div>
					<table class="table table-bordered table-fixed" id="tbl_outstanding" style="table-layout: solid #848484 !important">
						<thead>
							<tr>
								<th class="text-center" width="5%">Sr No</th>
								<th class="text-center" width="5%">CCN Number</th>
								<th class="text-center" width="5%">Outstanding Prior to 01/04/2001 (Water Charge)</th>
								<th class="text-center" width="5%">Outstanding Prior to 01/04/2001 (Sewerage Charge)</th>
								<th class="text-center" width="5%">Outstanding Prior to 01/04/2001 (Meter Rent)</th>
								<th class="text-center" width="5%">Outstanding Prior to 01/04/2001 (Additional Charge)</th>
								<th class="text-center" width="5%">Total Outstanding Prior to 01/04/2001</th>
								<th class="text-center" width="2%"><a data-placement="top" title="Add" class="btn btn-blue-2 btn-sm" data-original-title="<spring:message code="water.add"/>" id="addMeter" onclick="addPrior2001();"><i class="fa fa-plus"></i></a></th>
							</tr>
						</thead>
						<tbody>
							<c:choose>
								<c:when test="${empty command.hcBillingDTO.outStandingDtoList}">
									<tr id="prior0" class="priorClass">
										<td><form:input class="form-control" value="1" type="text" id="meterSrNo0" path="" readonly="true" /></td>
										<td><form:input path="hcBillingDTO.outStandingDtoList[0].ccnNo" class="form-control text-center" type="text" id="ccnNo0" disabled="${command.viewMode eq 'Y' ? true : false }" onblur="getPriorData(0);" /></td>
										<td><form:input path="hcBillingDTO.outStandingDtoList[0].waterCharge" class="form-control text-center hasDecimal" type="text" id="waterCharge0" disabled="${viewMode eq 'Y' ? true : false }"  /></td>
										<td><form:input path="hcBillingDTO.outStandingDtoList[0].sewerageCharge" class="form-control text-center hasDecimal" type="text" id="sewerageCharge0" disabled="${viewMode eq 'Y' ? true : false }"  /></td>
										<td><form:input path="hcBillingDTO.outStandingDtoList[0].meterCharge" class="form-control text-center hasDecimal" type="text" id="meterCharge0" disabled="${viewMode eq 'Y' ? true : false }"  /></td>
										<td><form:input path="hcBillingDTO.outStandingDtoList[0].additionalCharge" class="form-control text-center hasDecimal" type="text" id="additionalCharge0" disabled="${viewMode eq 'Y' ? true : false }"  /></td>
										<td><form:input path="hcBillingDTO.outStandingDtoList[0].outStanding" class="form-control text-center hasDecimal" type="text" id="outStanding0" disabled="${viewMode eq 'Y' ? true : false }"  /></td>
										<td class="text-center" style="white-space: nowrap"><a data-placement="top" title="Delete" class="btn btn-danger btn-sm" data-original-title="<spring:message code="water.delete"/>" id="deleteConnectionprior0" onclick="removePrior(0);"><i class="fa fa-trash"></i></a></td>
									</tr>

								</c:when>
								<c:otherwise>
									<c:forEach var="link" varStatus="status" items="${command.hcBillingDTO.outStandingDtoList}">
										<tr id="prior${status.count-1}" class="priorClass">
											<td><form:input class="form-control" value="${status.count}" type="text" id="meterSrNo${status.count-1}" path="" readonly="true" /></td>
											<td><form:input path="hcBillingDTO.outStandingDtoList[${status.count-1}].ccnNo" class="form-control text-center" type="text" id="ccnNo${status.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }" onblur="getPriorData(${status.count-1});" /></td>
											<td><form:input path="hcBillingDTO.outStandingDtoList[${status.count-1}].waterCharge" class="form-control text-center hasDecimal" type="text" id="waterCharge${status.count-1}" disabled="${viewMode eq 'Y' ? true : false }"  /></td>
											<td><form:input path="hcBillingDTO.outStandingDtoList[${status.count-1}].sewerageCharge" class="form-control text-center hasDecimal" type="text" id="sewerageCharge${status.count-1}" disabled="${viewMode eq 'Y' ? true : false }"  /></td>
											<td><form:input path="hcBillingDTO.outStandingDtoList[${status.count-1}].meterCharge" class="form-control text-center hasDecimal" type="text" id="meterCharge${status.count-1}" disabled="${viewMode eq 'Y' ? true : false }"  /></td>
											<td><form:input path="hcBillingDTO.outStandingDtoList[${status.count-1}].additionalCharge" class="form-control text-center hasDecimal" type="text" id="additionalCharge${status.count-1}" disabled="${viewMode eq 'Y' ? true : false }"  /></td>
											<td><form:input path="hcBillingDTO.outStandingDtoList[${status.count-1}].outStanding" class="form-control text-center hasDecimal" type="text" id="outStanding${status.count-1}" disabled="${viewMode eq 'Y' ? true : false }"  /></td>
											<td class="text-center" style="white-space: nowrap"><a data-placement="top" title="Delete" class="btn btn-danger btn-sm" data-original-title="<spring:message code="water.delete"/>" id="deleteConnectionprior${status.count-1}" onclick="removePrior(${status.count-1});"><i class="fa fa-trash"></i></a></td>

										</tr>
									</c:forEach>
								</c:otherwise>
							</c:choose>
						</tbody>
					</table>

					<div id="auditDetailsDiv">
						<h4>Audit Note Amount (if Any) :</h4>
					</div>
					<table class="table table-bordered table-fixed" id="tbl_auditNote" style="table-layout: solid #848484 !important">
						<thead>
							<tr>
								<th class="text-center" width="5%">Sr.No.</th>
								<th class="text-center" width="5%">Description</th>
								<th class="text-center" width="5%">Audit Note Amount</th>
								<th class="text-center" width="5%">Audit Note Number</th>
								<th class="text-center" width="2%"><a data-placement="top" title="Add" class="btn btn-blue-2 btn-sm" data-original-title="<spring:message code="water.add"/>" id="addMeter" onclick="addTableRow2('tbl_auditNote',false)"><i class="fa fa-plus"></i></a></th>
							</tr>
						</thead>
						<tbody>
							<c:choose>
								<c:when test="${empty command.hcBillingDTO.auditDTOList}">
									<tr id="audit0">
										<td><form:input class="form-control" value="1" type="text" id="auditSrNo0" path="" readonly="true" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>
										<td><form:select class="form-control chosen-select-no-results" path="hcBillingDTO.auditDTOList[0].taxId" id="taxId0">
												<form:option value="0" selected="true">---Select---</form:option>
												<c:forEach var="tax" items="${command.taxList}">
													<form:option value="${tax.taxId}">${tax.taxDesc}</form:option>
												</c:forEach>
											</form:select></td>
										<td><form:input path="hcBillingDTO.auditDTOList[0].charges" class="form-control text-center hasDecimal" type="text" id="auditCharges0" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>
										<td><form:input path="hcBillingDTO.auditDTOList[0].description" class="form-control text-center" type="text" id="auditDesc0" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>
										<td class="text-center" style="white-space: nowrap"><a data-placement="top" title="Delete" class="btn btn-danger btn-sm" data-original-title="<spring:message code="water.delete"/>" id=deleteConnection onclick="deleteEntry('tbl_auditNote',$(this),'sequence0')"><i class="fa fa-trash"></i></a></td>
									</tr>

								</c:when>
								<c:otherwise>
									<c:forEach var="link" varStatus="status" items="${command.hcBillingDTO.auditDTOList}">
										<tr id="audit${status.count-1}">
											<td><form:input class="form-control" value="${status.count}" type="text" id="auditSrNo${status.count-1}" path="" readonly="true" /></td>
											<td><form:select class="form-control chosen-select-no-results" path="hcBillingDTO.auditDTOList[${status.count-1}].taxId" id="taxId${status.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }">
													<form:option value="0" selected="true">---Select---</form:option>
													<c:forEach var="tax" items="${command.taxList}">
														<form:option value="${tax.taxId}">${tax.taxDesc}</form:option>
													</c:forEach>
												</form:select></td>
											<td><form:input path="hcBillingDTO.auditDTOList[${status.count-1}].charges" class="form-control text-center hasDecimal" type="text" id="auditCharges${status.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>
											<td><form:input path="hcBillingDTO.auditDTOList[${status.count-1}].description" class="form-control text-center" type="text" id="auditDesc${status.count-1}" disabled="${command.viewMode eq 'Y' ? true : false }" /></td>
											<td class="text-center" style="white-space: nowrap"><a data-placement="top" title="Delete" class="btn btn-danger btn-sm" data-original-title="<spring:message code="water.delete"/>" id=deleteConnection onclick="deleteEntry('tbl_auditNote',$(this),'sequence${status.count-1}')"><i class="fa fa-trash"></i></a></td>
										</tr>
									</c:forEach>
								</c:otherwise>
							</c:choose>
						</tbody>
					</table>

					<div class="form-group padding-top-20" id="remarkId">
						<c:forEach var="remarks" items="${command.remarkList}" varStatus="status">

							<label for="" class="col-sm-2 control-label "><spring:message code="" text="${command.desgnNameList[status.index]} Remark" /></label>
							<div class="col-sm-10">
								<input type="text" value="${command.remarkList[status.index]}" class="form-control margin-bottom-5" readonly="readonly" />
							</div>

						</c:forEach>
					</div>
					<c:if test="${command.viewMode ne 'Y'}">
						<%-- 	<form:hidden path="workflowActionDto.decision" value="APPROVED" />
						<div class="form-group padding-top-20">
							<apptags:textArea labelCode="workflow.checkAct.remark" path="workflowActionDto.comments" isMandatory="true" cssClass="mandColorClass comment" />
						</div> --%>
						<apptags:CheckerActionForNewWater hideUpload="true" hideForward="true" hideFinalRejection="true" hideRejection="true"></apptags:CheckerActionForNewWater>

						<div class="text-center">
							<button type="button" class="btn btn-blue-2" onclick="saveOrUpdateHCBilling(this)" id="submitdiv">
								<spring:message code="water.btn.submit" />
							</button>
							<input type="button" class="btn btn-danger" onclick="window.location.href='AdminHome.html'" value="<spring:message code="water.btn.cancel"/>" />
							<button onclick="window.print();" class="btn btn-primary hidden-print">
								<i class="fa fa-print"></i>
								<spring:message code="" text="Print" />
							</button>
						</div>
					</c:if>
				</div>
			</div>
		</form:form>
	</div>
</div>
