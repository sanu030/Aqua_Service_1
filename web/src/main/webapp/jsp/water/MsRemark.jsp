<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/file-upload.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/water/newWaterConnectionForm.js"></script>
<script type="text/javascript" >
	$(document).ready(function() {
		$("#comments").val("OK")
		var cntConnection = $('#tbl2 tr').length-1;
		
		$("#addConnection").click(function(){

			 var count=cntConnection-1;
			 //Enhancement #101636
			/* 	if($('#consumerNo'+count).val()!='')
			{ */
					var srNo=+cntConnection + 1;
			 var row= 
				    '<td><input type="text" class="form-control" name="" id="SrNo'+cntConnection+'" value="'+srNo+'" readonly="true" ></input></td>'+
				    '<td><input type="text" class="form-control" name="linkDetails['+cntConnection+'].lcOldccn" maxlength="10" id="consumerNo'+cntConnection+'" onblur="getData('+cntConnection+')" ></input></td>'+
				    '<td><input type="text" class="form-control" name="linkDetails['+cntConnection+'].secretoryName" id="secretory'+cntConnection+'" readonly="true"></input></td>'+
				    '<td><input type="text" class="form-control" name="linkDetails['+cntConnection+'].caseNo" id="caseNo'+cntConnection+'" readonly="true"></input></td>'+
				    '<td><input type="text" class="form-control" name="linkDetails['+cntConnection+'].folioNo" id="folioNo'+cntConnection+'" readonly="true"></input></td>'+
				    '<td><input type="text" class="form-control" name="linkDetails['+cntConnection+'].ccnStatus" id="ccnStatus'+cntConnection+'" readonly="true"></input></td>'+
				    '<td><input type="text" class="form-control" name="linkDetails['+cntConnection+'].act" id="act'+cntConnection+'" readonly="true"></input></td>'+
				    '<td><input type="text" class="form-control" name="linkDetails['+cntConnection+'].rate" id="rate'+cntConnection+'" readonly="true"></input></td>'+
				    '<td><input type="text" class="form-control" name="linkDetails['+cntConnection+'].osAmount" id="osBill'+cntConnection+'" readonly="true"></input></td>'+
				    '<td><input type="text" class="form-control" name="linkDetails['+cntConnection+'].meterSize" id="metersize'+cntConnection+'" readonly="true"></input></td>'+
				    '<td><input type="text" class="form-control" name="linkDetails['+cntConnection+'].ccnSize" id="ccnSize'+cntConnection+'" readonly="true"></input></td>'+
				    '<td><input type="text" class="form-control" name="linkDetails['+cntConnection+'].billDate" id="billdate'+cntConnection+'" readonly="true"></input></td>'+
				   '<td><input  type="text" class="form-control" name="linkDetails['+cntConnection+'].fileStatus"  id="fileStatus'+cntConnection+'" readonly="true"></input></td>';
			  $('#tbl2 tr').last().after('<tr id="row'+cntConnection+'" class="appendableClass">'+row+'<td><a data-toggle="tooltip" data-placement="top" title="" class="btn btn-danger btn-sm"  id="deleteConnection" onclick="removeConnection('+cntConnection+')"><i class="fa fa-trash"></i></a></td></tr>');
				cntConnection++;
				reorderConnection();
	    /* }
			else
				{
				showErrormsgboxTitle("Connection No. Should not be empty before adding new row");
				} */
		});
			
						
});
	

	function adcrView(){	
		var appId = $('#appId').val();
		var requestData = {
			'applicationNumber' : appId
		}
		var returnData = __doAjaxRequest('ADCRDocumentViewController.html?getDocumentDetails', 'POST', requestData,false, 'html');
		openPopupWithResponse(returnData);
	}
	
	function addRow(){

		 var count=cntConnection-1;
			/* if($('#consumerNo'+count).val()!='')
		{ */
				var srNo=+cntConnection + 1;
		 var row= 
			    '<td><input type="text" class="form-control" name="" id="SrNo'+cntConnection+'" value="'+srNo+'" readonly="true" ></input></td>'+
			    '<td><input type="text" class="form-control" name="linkDetails['+cntConnection+'].lcOldccn" maxlength="10" id="consumerNo'+cntConnection+'" onblur="getData('+cntConnection+')" ></input></td>'+
			    '<td><input type="text" class="form-control" name="linkDetails['+cntConnection+'].secretoryName" id="secretory'+cntConnection+'" readonly="true"></input></td>'+
			    '<td><input type="text" class="form-control" name="linkDetails['+cntConnection+'].caseNo" id="caseNo'+cntConnection+'" readonly="true"></input></td>'+
			    '<td><input type="text" class="form-control" name="linkDetails['+cntConnection+'].folioNo" id="folioNo'+cntConnection+'" readonly="true"></input></td>'+
			    '<td><input type="text" class="form-control" name="linkDetails['+cntConnection+'].ccnStatus" id="ccnStatus'+cntConnection+'" readonly="true"></input></td>'+
			    '<td><input type="text" class="form-control" name="linkDetails['+cntConnection+'].act" id="act'+cntConnection+'" readonly="true"></input></td>'+
			    '<td><input type="text" class="form-control" name="linkDetails['+cntConnection+'].rate" id="rate'+cntConnection+'" readonly="true"></input></td>'+
			    '<td><input type="text" class="form-control" name="linkDetails['+cntConnection+'].osAmount" id="osBill'+cntConnection+'" readonly="true"></input></td>'+
			    '<td><input type="text" class="form-control" name="linkDetails['+cntConnection+'].meterSize" id="metersize'+cntConnection+'" readonly="true"></input></td>'+
			    '<td><input type="text" class="form-control" name="linkDetails['+cntConnection+'].ccnSize" id="ccnSize'+cntConnection+'" readonly="true"></input></td>'+
			    '<td><input type="text" class="form-control" name="linkDetails['+cntConnection+'].billDate" id="billdate'+cntConnection+'" readonly="true"></input></td>'+
			   '<td><input  type="text" class="form-control" name="linkDetails['+cntConnection+'].fileStatus"  id="fileStatus'+cntConnection+'" readonly="true"></input></td>';
		  $('#tbl2 tr').last().after('<tr id="row'+cntConnection+'" class="appendableClass">'+row+'<td><a data-toggle="tooltip" data-placement="top" title="" class="btn btn-danger btn-sm"  id="deleteConnection" onclick="removeConnection('+cntConnection+')"><i class="fa fa-trash"></i></a></td></tr>');
			cntConnection++;
			reorderConnection();
    /* }
		else
			{
			showErrormsgboxTitle("Connection No. Should not be empty before adding new row");
			} */
		
	 
		}

	function printdiv(printpage) {
		var headstr = "<html><head><title></title><link href='assets/css/style-responsive.css' rel='stylesheet' type='text/css' /><link href='assets/css/style.css' rel='stylesheet' type='text/css' /></head><body>";
		var footstr = "</body>";
		var newstr = document.all.item(printpage).innerHTML;	
		var oldstr = document.body.innerHTML;
		document.body.innerHTML = headstr + newstr + footstr;
		window.print();
		document.body.innerHTML = oldstr;
		$(document).ready(function() {

			var cntConnection = $('#tbl2 tr').length-1;
			$("#addConnection").click(function(){
				 var count=cntConnection-1;
					/* if($('#consumerNo'+count).val()!='')
				{ */
						var srNo=+cntConnection + 1;
				 var row= 
					    '<td><input type="text" class="form-control" name="" id="SrNo'+cntConnection+'" value="'+srNo+'" readonly="true" ></input></td>'+
					    '<td><input type="text" class="form-control" name="linkDetails['+cntConnection+'].lcOldccn" maxlength="10" id="consumerNo'+cntConnection+'" onblur="getData('+cntConnection+')" ></input></td>'+
					    '<td><input type="text" class="form-control" name="linkDetails['+cntConnection+'].secretoryName" id="secretory'+cntConnection+'" readonly="true"></input></td>'+
					    '<td><input type="text" class="form-control" name="linkDetails['+cntConnection+'].caseNo" id="caseNo'+cntConnection+'" readonly="true"></input></td>'+
					    '<td><input type="text" class="form-control" name="linkDetails['+cntConnection+'].folioNo" id="folioNo'+cntConnection+'" readonly="true"></input></td>'+
					    '<td><input type="text" class="form-control" name="linkDetails['+cntConnection+'].ccnStatus" id="ccnStatus'+cntConnection+'" readonly="true"></input></td>'+
					    '<td><input type="text" class="form-control" name="linkDetails['+cntConnection+'].act" id="act'+cntConnection+'" readonly="true"></input></td>'+
					    '<td><input type="text" class="form-control" name="linkDetails['+cntConnection+'].rate" id="rate'+cntConnection+'" readonly="true"></input></td>'+
					    '<td><input type="text" class="form-control" name="linkDetails['+cntConnection+'].osAmount" id="osBill'+cntConnection+'" readonly="true"></input></td>'+
					    '<td><input type="text" class="form-control" name="linkDetails['+cntConnection+'].meterSize" id="metersize'+cntConnection+'" readonly="true"></input></td>'+
					    '<td><input type="text" class="form-control" name="linkDetails['+cntConnection+'].ccnSize" id="ccnSize'+cntConnection+'" readonly="true"></input></td>'+
					    '<td><input type="text" class="form-control" name="linkDetails['+cntConnection+'].billDate" id="billdate'+cntConnection+'" readonly="true"></input></td>'+
					   '<td><input  type="text" class="form-control" name="linkDetails['+cntConnection+'].fileStatus"  id="fileStatus'+cntConnection+'" readonly="true"></input></td>';
				  $('#tbl2 tr').last().after('<tr id="row'+cntConnection+'" class="appendableClass">'+row+'<td><a data-toggle="tooltip" data-placement="top" title="" class="btn btn-danger btn-sm"  id="deleteConnection" onclick="removeConnection('+cntConnection+')"><i class="fa fa-trash"></i></a></td></tr>');
					cntConnection++;
					reorderConnection();
		    /* }
				else
					{
					showErrormsgboxTitle("Connection No. Should not be empty before adding new row");
					} */
			});
				
							
	});
		return false;
	}

	function saveOrUpdate(element) {
		var applicationType = $("#appType").val();
		var errorList = [];
	
		//Defect. #84551	
		if(applicationType == "S"){
		var connNo = $("#consumerNo0").val();
		/* if(connNo=="" || connNo == undefined){
			errorList.push("Please Enter at least one CCN")
		} */
		}
		if(errorList.length>0){
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
		}else{
		     return saveOrUpdateForm(element,"Your application for new Water connection saved successfully!", 'AdminHome.html', 'saveMsRemark');
		} 
	}

	function getData(index){
	var data=$("#consumerNo"+index).val();

	var connectionLocID=$("#connectionLocID").val();
		
		var requestUrl = "MsRemark.html?serachWaterConnectionData";
		 
		//var requestData = __serializeForm("#meterReadingForm");
		var requestData = {
				"csCcn":data
				};
		 
		var ajaxResponse = __doAjaxRequest(requestUrl, 'POST', requestData, false, 'json');
		if(ajaxResponse){
	if(ajaxResponse.lcOldccn=='' || ajaxResponse.lcOldccn==null || ajaxResponse.lcOldccn=='undefined'){
		$("#secretory"+index).val('');
		$("#folioNo"+index).val('');
		$("#osBill"+index).val('');
		$("#metersize"+index).val('');
		$("#ccnSize"+index).val('');
		$("#billdate"+index).val('');
		$("#consumerNo"+index).val('');
		$("#caseNo"+index).val('');
		$("#ccnStatus"+index).val('');
		$("#act"+index).val('');
		$("#rate"+index).val('');
		showErrormsgboxTitle("Please enter valid CCN No.");
	}else if(connectionLocID!=ajaxResponse.csIdn.locId){
		$("#secretory"+index).val('');
		$("#folioNo"+index).val('');
		$("#osBill"+index).val('');
		$("#metersize"+index).val('');
		$("#ccnSize"+index).val('');
		$("#billdate"+index).val('');
		$("#consumerNo"+index).val('');
		$("#caseNo"+index).val('');
		$("#ccnStatus"+index).val('');
		$("#act"+index).val('');
		$("#rate"+index).val('');
		showErrormsgboxTitle("Please enter CCN No. of same ward");
	}else{
		$("#secretory"+index).attr("value",ajaxResponse.secretoryName);
		$("#secretory"+index).attr("value",ajaxResponse.secretoryName);
		$("#folioNo"+index).attr("value",ajaxResponse.folioNo);
		$("#osBill"+index).attr("value",ajaxResponse.osAmount);
		$("#metersize"+index).attr("value",ajaxResponse.meterSize);
		$("#ccnSize"+index).attr("value",ajaxResponse.ccnSize);
		$("#billdate"+index).attr("value",ajaxResponse.billDate);
		$("#consumerNo"+index).attr("value",ajaxResponse.lcOldccn);
		$("#caseNo"+index).attr("value",ajaxResponse.csIdn.csCaseN);
		$("#ccnStatus"+index).attr("value",ajaxResponse.csIdn.csCcnStatus);
		$("#act"+index).attr("value",ajaxResponse.csIdn.sectionDesc);
		$("#rate"+index).attr("value",ajaxResponse.csIdn.rateCode);
		$("#connectionLocID").attr("value",connectionLocID);
		$("#addConnection").click(function(){
			addRow();
		});
	}
		
	}

				
	}
		  

</script>
<style>

@media print {
	@page {
		size: A4 landscape;
		margin: 0.5cm;
	}
	#left_menu {
		display: none;
	}
	.topbar {
		display: none;
	}
	#wrapper.enlarged .content-page {
    	margin-left: 0px;
	}
	.content-page {
	    margin-left: 280px;
	    position: relative;
	    padding-top: 0px;
	}
	footer {
		display: none;
	}
	#buttDiv {
		display: none;
	}
}

</style>
<apptags:breadcrumb></apptags:breadcrumb>
<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>Ms Remark</h2>
			<apptags:helpDoc url="MsRemark.html"></apptags:helpDoc>
		</div>
		<div class="widget-content padding">
			<div class="mand-label clearfix">
				<span><spring:message code="water.fieldwith" /> <i class="text-red-1">*</i> <spring:message code="water.ismandtry" /> </span>
			</div>
		</div>
			<form:form action="MsRemark.html" class="form-horizontal form" name="UploadSiteMap" id="UploadSiteMap">
				<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv" style="display: none;"></div>
				<jsp:include page="/jsp/tiles/validationerror.jsp" />
				<div class="panel-group accordion-toggle" id="accordion_single_collapse">
				<div id ="msRemarkDiv">
				<input type="hidden" id="appId" value="${command.csmrInfo.apmApplicationId}" />
				<input type="hidden" id="appType" value="${command.slumNonSlum}"/>
				<div class="text-center"><h4>Connection Type : ${command.csmrInfo.ccnCategoryDesc}</h4></div>
					<table class="table table-bordered">
						<tbody>
							<tr>
								<th>Applicant Name:</th>
								<td>${command.csmrInfo.csOldName}</td>
								<th>IDN No.:</th>
								<td>${command.csmrInfo.apmApplicationId}</td>
								<th>Creation Date:</th>
								<td>${command.csmrInfo.createdDate}</td>
							</tr>
							<tr>
								<th>Licenced Plumber:</th>
								<td>${command.csmrInfo.plumberNumber}</td>
								<th>Purpose Of Main Connection:</th>
								<td>${command.csmrInfo.trmGroupDesc}</td>
								<th>Type Of Connection:</th>
								<td>${command.csmrInfo.ccnCategoryDesc}</td>
							</tr>
							<tr>
								<th>Application For Water Connection At:</th>
								<td colspan="3">${command.csmrInfo.address.csCcnSite}</td>
								<th>Landmark:</th>
								<td>${command.csmrInfo.address.csAddressLine4}</td>
							</tr>
						</tbody>
					</table>
					<br />
				
			<c:if test="${command.serviceShrtName eq 'ADCR' }">
		<button type="button" class="btn btn btn-primary" onclick="adcrView()" id="submitdiv">
			<spring:message code="water.adcr.data" text="AutoDCR Request Data" />
		</button>
		</c:if>			
				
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
				

				<div class="form-group padding-bottom-20">
					<label for="" class="col-sm-2 control-label">Site Map Uploaded<span class="mand">*</span></label>
					<c:forEach items="${command.documentList}" var="lookUp" varStatus="lk">
						<apptags:filedownload filename="${lookUp.attFname}" filePath="${lookUp.attPath}" dmsDocId="${lookUp.dmsDocId}" actionUrl="AdminHome.html?Download"></apptags:filedownload>
					</c:forEach>
				</div>

			<div class="panel-heading">
								<h4 class="panel-title">
									<a data-toggle="collapse" class="collapsed"
										data-parent="#accordion_single_collapse"
										href="#ConsumerDetails">
										<c:choose>
										<c:when test="${command.slumNonSlum eq 'N'}">
										 <spring:message code="" text="Existing CCN No Details"/>
										 </c:when>
										 <c:otherwise> <spring:message code="" text="Nearest CCN No Details"/></c:otherwise>
										 </c:choose>
									</a>
								</h4>
							</div>
					<table class="table table-bordered" id="tbl2">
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
							<th><a data-toggle="tooltip" data-placement="top" title="" class="btn btn-blue-2 btn-sm" onclick="addRow()" data-original-title="<spring:message code="water.add"/>" id="addConnection"><i
									class="fa fa-plus"
								></i></a></th>
						</tr>

						<c:choose>
							<c:when test="${command.linkDetails eq null || empty command.linkDetails}">

								<tr id="row0" class="appendableClass">

									<td><form:input type="text" class="form-control" path="" id="SrNo0" value="1" readonly="true"></form:input></td>

									<td><form:input type="text" class="form-control" path="linkDetails[0].lcOldccn" id="consumerNo0" maxlength="10" onblur="getData('0')"></form:input></td>
									<td><form:input type="text" class="form-control" path="linkDetails[0].secretoryName" id="secretory0" readonly="true"></form:input></td>
									<td><form:input type="text" class="form-control" path="linkDetails[0].caseNo" id="caseNo0" readonly="true"></form:input></td>
									<td><form:input type="text" class="form-control" path="linkDetails[0].folioNo" id="folioNo0" readonly="true"></form:input></td>
									<td><form:input type="text" class="form-control" path="linkDetails[0].ccnStatus" id="ccnStatus0" readonly="true"></form:input></td>
									<td><form:input type="text" class="form-control" path="linkDetails[0].act" id="act0" readonly="true"></form:input></td>
									<td><form:input type="text" class="form-control" path="linkDetails[0].rate" id="rate0" readonly="true"></form:input></td>
									<td><form:input type="text" class="form-control" path="linkDetails[0].osAmount" id="osBill0" readonly="true"></form:input></td>
									<td><form:input type="text" class="form-control" path="linkDetails[0].meterSize" id="metersize0" readonly="true"></form:input></td>
									<td><form:input type="text" class="form-control" path="linkDetails[0].ccnSize" id="ccnSize0" readonly="true"></form:input></td>
									<td><form:input type="text" class="form-control" path="linkDetails[0].billDate" id="billdate0" readonly="true"></form:input></td>
									<td><form:input type="text" class="form-control" path="linkDetails[0].fileStatus" id="fileStatus0" readonly="true"></form:input></td>
									<td><a data-toggle="tooltip" data-placement="top" title="" class="btn btn-danger btn-sm" data-original-title="<spring:message code="water.delete"/>" id=deleteConnection
										onclick="removeConnection(0)"
									><i class="fa fa-trash"></i></a></td>
								</tr>
							</c:when>
							<c:otherwise>
								<c:forEach var="link" varStatus="status" items="${command.linkDetails}">
									<tr id="row${status.count-1}" class="appendableClass">

										<td><form:input type="text" class="form-control" path="" id="SrNo${status.count-1}" value="${status.count}" readonly="true"></form:input></td>

										<td><form:input type="text" class="form-control" path="linkDetails[${status.count-1}].lcOldccn" maxlength="10" id="consumerNo${status.count-1}" onblur="getData('${status.count-1}')"></form:input></td>
										<td><form:input type="text" class="form-control" path="linkDetails[${status.count-1}].secretoryName" id="secretory${status.count-1}" readonly="true"></form:input></td>
										<td><form:input type="text" class="form-control" path="linkDetails[${status.count-1}].caseNo" id="caseNo${status.count-1}" readonly="true"></form:input></td>
										<td><form:input type="text" class="form-control" path="linkDetails[${status.count-1}].folioNo" id="folioNo${status.count-1}" readonly="true"></form:input></td>
										<td><form:input type="text" class="form-control" path="linkDetails[${status.count-1}].ccnStatus" id="ccnStatus${status.count-1}" readonly="true"></form:input></td>
										<td><form:input type="text" class="form-control" path="linkDetails[${status.count-1}].act" id="act${status.count-1}" readonly="true"></form:input></td>
										<td><form:input type="text" class="form-control" path="linkDetails[${status.count-1}].rate" id="rate${status.count-1}" readonly="true"></form:input></td>
										<td><form:input type="text" class="form-control" path="linkDetails[${status.count-1}].osAmount" id="osBill${status.count-1}" readonly="true"></form:input></td>
										<td><form:input type="text" class="form-control" path="linkDetails[${status.count-1}].meterSize" id="metersize${status.count-1}" readonly="true"></form:input></td>
										<td><form:input type="text" class="form-control" path="linkDetails[${status.count-1}].ccnSize" id="ccnSize${status.count-1}" readonly="true"></form:input></td>
										<td><form:input type="text" class="form-control" path="linkDetails[${status.count-1}].billDate" id="billdate${status.count-1}" readonly="true"></form:input></td>
										<td><form:input type="text" class="form-control" path="linkDetails[${status.count-1}].fileStatus" id="fileStatus${status.count-1}" readonly="true"></form:input></td>
										<td><a data-toggle="tooltip" data-placement="top" title="" class="btn btn-danger btn-sm" data-original-title="<spring:message code="water.delete"/>" id=deleteConnection 
											onclick="removeConnection(${status.count-1})"
										><i class="fa fa-trash"></i></a></td>
									</tr>
								</c:forEach>
							</c:otherwise>
						</c:choose>

					</table>
				
				<form:hidden path="" value="${command.csmrInfo.locId}" id="connectionLocID" />
				<%-- <div class="form-group">
					<label class="col-sm-2 control-label required-control" for="siteAddress"><spring:message code="" text="Site Address" /></label>
					<div class="col-sm-4">
						<form:textarea class="form-control" path="siteAddress" id="siteAddress" maxlength="100"></form:textarea>
					</div>

					
				</div>
				</div> --%>
				<form:hidden path="workflowActionDto.decision" value="APPROVED"/>				
				<div class="form-group padding-top-20">
			    <apptags:textArea labelCode="workflow.checkAct.remark" path="workflowActionDto.comments" isMandatory="true" cssClass="mandColorClass comment"/>
				</div>
			<%-- 	<apptags:CheckerAction hideForward="true" hideRejection="true" hideSendback="true" hideUpload="true"></apptags:CheckerAction> --%>

				<div class="text-center">
					<button type="button" class="btn btn-blue-2" onclick="saveOrUpdate(this)" id="submitdiv">
						<spring:message code="water.btn.submit" />
					</button>
					<input type="button" class="btn btn-danger" onclick="window.location.href='AdminHome.html'" value="<spring:message code="water.btn.cancel"/>" />
					<button onclick="window.print();" class="btn btn-primary hidden-print">
						<i class="fa fa-print"></i>
						<spring:message code="" text="Print" />
					</button>
				</div>
</div>
			</form:form>
		</div>
	</div>
