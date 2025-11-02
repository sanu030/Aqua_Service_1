<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/water/HelpDesk.js"></script>
<link href="assets/libs/jquery-datatables/css/dataTables.bootstrap.css" rel="stylesheet" type="text/css">
<script src="assets/libs/jquery-datatables/js/jquery.dataTables.min.js"></script>
<script src="assets/libs/jquery-datatables/js/dataTables.bootstrap.js"></script>

<script type="text/javascript" src="js/menu/jquery.dynatree.js"></script>
<link href="css/menu/ui.dynatree.css" rel="stylesheet" type="text/css">
<style>
.foo {
	float: left;
	width: 15px;
	height: 15px;
	margin: 5px;
	border: 1px solid rgba(0, 0, 0, .2);
}

.blue {
	background: #0000FF;
}

.red {
	background: #FF0000;
}

.green {
	background: #008000;
}

.indicator li {
	display: inline-block;
}

.click {
	text-decoration: underline;
	color: #337ab7;
	cursor: pointer;
}

.fancybox-wrap {
	width: 1150px !important;
}

.fancybox-inner {
	width: 1150px !important;
}

.height-400 {
	max-height: 400px;
	overflow-y: scroll;
}
</style>

<script>
	/* JS for Print button  Enh #90406 aaded print button for Diposite ,Adjustment,Refund*/
	function printdiv(printpage) {
		var headstr = "<html><head><title></title></head><body>";
		var footstr = "</body>";
		var newstr = document.all.item(printpage).innerHTML;
		var oldstr = document.body.innerHTML;
		document.body.innerHTML = headstr + newstr + footstr;
		window.print();
		document.body.innerHTML = oldstr;
		return false;
	}
</script>

<ol class="breadcrumb">
	<li><a href="../index.html"><span class="hide">Home</span><strong class="fa fa-home"></strong></a></li>
	<li><spring:message code="water.form.field.service" /></li>
	<li><spring:message code="helpdesk.header.helpdesk" /></li>
</ol>


<div class="content">
	<div class="row">
		<div class="col-md-12">
			<div class="widget">
				<div class="widget-header">
					<h2>
						<spring:message code="helpdesk.header.helpdesk" />
					</h2>
					<div class="additional-btn">
						<a href="#" data-toggle="tooltip" data-original-title="Help"><strong class="fa fa-question-circle fa-lg"></strong><span class="hide"><spring:message code="water.Help" /></span></a>
					</div>
				</div>
				<div class="widget-content padding">
					<div class="mand-label clearfix">
						<span><spring:message code="water.fieldwith" /><i class="text-red-1">*</i> <spring:message code="water.ismandtry" /> </span>
					</div>

					<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv" style="display: none;"></div>

					<div class="error-div alert alert-danger alert-dismissible" id="errorDivId" style="display: none;">
						<button type="button" class="close" onclick="closeOutErrBox()" aria-label="Close">
							<span aria-hidden="true">&times;</span>
						</button>
					</div>

					<!-- Form  Start -->
					<form:form action="HelpDesk.html" class="form-horizontal form" name="frmHelpDesk" id="HelpDesk">

						<form:hidden path="flag" id="helpDeskFlag" class="form-control" />
						<form:hidden path="csmrInfoDTO.meterNonMeter" id="meterNonMeter" class="form-control" />
						<form:hidden path="consumerNameSerachFlag" id="consumerNameSerachFlag" class="form-control" />
						<form:hidden path="connAndCsNameFlag" id="connAndCsNameFlag" class="form-control" />
						

						<form:hidden path="csmrInfoDTO.oldNewConnFlag" id="oldNewConnFlag" class="form-control" />
						<input type="hidden" name="familyConnectionNumber" id="familyConnectionNumber" />
						<jsp:include page="/jsp/tiles/validationerror.jsp" />


						<div class="form-group">
							<apptags:input labelCode="water.ccn" path="csmrInfoDTO.csCcn" isMandatory="true" maxlegnth="10" onChange="hideShowConsumerBoxes();"></apptags:input>
							<label class="col-sm-2 control-label required-control"><spring:message code="" text="Consumer Name" /></label>
							<div class="col-sm-4">
								<form:input path="" id="ccnConsumerName" type="text" class="form-control" maxlength="50" onchange="hideShowCcnNumberBoxes();" />
							</div>
					<!-- 		</br> -->
						</div>
					<div class="form-group">
					
							<label class="col-sm-2 control-label required-control"><spring:message code="" text="Consumer Address" /></label>
							<div class="col-sm-4">
								<form:input path="" id="ccnConsumerAddress" type="text" class="form-control" maxlength="50" onchange="hideShowCcnNumberBoxes();" />
							</div>

						</div>
						<div class="text-center margin-top-10">
							<button type="button" id="search" class="btn btn-success" onclick="getConsumerDetails(this)">
								<i class="fa fa-search"></i>
								<spring:message code="water.search" />
							</button>
							<button type="button" id="reset" class="btn btn-warning" onclick="resetHelpDesk()">
								<i class="fa fa-undo padding-right-5"></i>
								<spring:message code="water.btn.reset" />
							</button>
						</div>


						<div class="panel-group accordion-toggle consumerNameSearch" id="accordion_single_collapse">
							<div class="panel panel-default">
								<div class="panel-heading">
									<h4 class="panel-title">
										<a data-toggle="collapse" class="" data-parent="#accordion_single_collapse" href="#CsCcnSearch1"><spring:message code="" text="Connection Details" /></a>
									</h4>
								</div>
								<div id="CsCcnSearch1" class="panel-collapse collapse">
									<div class="panel-body">
										<div class="table-responsive clear">
											<table class="table table-striped table-bordered" id="connectionListByName">
												<thead>
													<tr>
														<c:if test="${command.saveMode eq 'C'}">
															<td align="center"><spring:message code="sor.select" text="Select" /></td>
														</c:if>
														<td align="center"><spring:message code="" text="CCN Number" /></td>
														<td align="center"><spring:message code="" text="Consumer Name" /></td>
														<td align="center"><spring:message code="" text="Binder"/></td>
														<td align="center"><spring:message code="" text="Folio" /></td>
														<td align="center"><spring:message code="" text="CS Link" /></td>
														<td align="center"><spring:message code="" text="Address" /></td>
													</tr>
												</thead>
												<tbody>
													<c:if test="${not empty command.conInfoByName}">
														<c:forEach items="${command.conInfoByName}" var="conInfoByName" varStatus="status">
															<tr>
																<td align="center">${conInfoByName.csCcn}</td>
																<td align="center">${conInfoByName.csName}</td>
																<td align="center">${conInfoByName.csCodDwzId2}</td>
																<td align="center">${conInfoByName.csCodDwzId3}</td>
																<td align="center">${conInfoByName.csLink}</td>
																<td align="center">${conInfoByName.address.csPostalAddressLine1}</td>
															</tr>
														</c:forEach>
													</c:if>
												</tbody>

											</table>
										</div>

									</div>
								</div>
							</div>
						</div>


						<!-- Consumer Details Start -->
						<div id="selectHideShow1">
							<div class="panel-group accordion-toggle" id="accordion_single_collapse">
								<div class="panel panel-default">
									<div class="panel-heading">
										<h4 class="panel-title">
											<a data-toggle="collapse" class="" data-parent="#accordion_single_collapse" href="#consumer_details" onclick="hideShowDetails()"><spring:message code="helpdesk.consumer.detail" /></a>
										</h4>
									</div>
									<div id="consumer_details" class="panel-collapse collapse in">
										<div class="panel-body">
											<div id="showOldConnectionNote" class="text-center">
												<p>
													<span class="mand">Prior To 2001 Connection Details</span>
												</p>
											</div>

											<div class="form-group">
												<apptags:input labelCode="helpdesk.applicantTitle" path="csmrInfoDTO.csTitle" isReadonly="true"></apptags:input>
												<apptags:input labelCode="helpdesk.applicantFirstName" path="csmrInfoDTO.csName" isReadonly="true"></apptags:input>
											</div>
											<div class="form-group">
												<apptags:input labelCode="helpdesk.middleName" path="csmrInfoDTO.csMname" isReadonly="true"></apptags:input>
												<apptags:input labelCode="helpdesk.applicantLastName" path="csmrInfoDTO.csLname" isReadonly="true"></apptags:input>

											</div>

											<div class="form-group">
												<apptags:input labelCode="helpdesk.mobile" path="csmrInfoDTO.address.csPhoneNo" isReadonly="true"></apptags:input>
												<apptags:input labelCode="helpdesk.emailId" path="csmrInfoDTO.address.csEmailId" isReadonly="true"></apptags:input>
											</div>

											<div class="form-group">
												<apptags:input labelCode="helpdesk.ccn.landLineNumber" path="csmrInfoDTO.address.csPhoneNo2" isReadonly="true"></apptags:input>
												<apptags:input labelCode="helpdesk.ccn.altMobile" path="csmrInfoDTO.address.csAltMobNo" isReadonly="true"></apptags:input>
											</div>


											<div class="form-group">
												<apptags:input labelCode="helpdesk.address1" path="csmrInfoDTO.address.csAddressLine1" isReadonly="true"></apptags:input>
												<apptags:input labelCode="helpdesk.address2" path="csmrInfoDTO.address.csAddressLine2" isReadonly="true"></apptags:input>
											</div>

											<div class="form-group">
												<apptags:input labelCode="helpdesk.address3" path="csmrInfoDTO.address.csAddressLine3" isReadonly="true"></apptags:input>
												<apptags:input labelCode="helpdesk.address4" path="csmrInfoDTO.address.csAddressLine4" isReadonly="true"></apptags:input>
											</div>
											<div class="form-group">
												<apptags:input labelCode="helpdesk.pin" path="csmrInfoDTO.address.csPinCode" isReadonly="true"></apptags:input>
												<apptags:input labelCode="helpdesk.ward" path="csmrInfoDTO.locName" isReadonly="true"></apptags:input>
											</div>
											<div class="form-group">
												<apptags:input labelCode="GST Number" path="csmrInfoDTO.csGstNo" isReadonly="true"></apptags:input>
												<apptags:input labelCode="Permit to stop paper bill" path="csmrInfoDTO.billPrint" isReadonly="true"></apptags:input>
											</div>
											
											<div id="consumer_billing_addr">
												<h4>
													<spring:message code="helpdesk.BillingAddress" />
												</h4>
												<div class="form-group">
												<apptags:input labelCode="ContactPerson" path="csmrInfoDTO.csOldContactPerson" isReadonly="true"></apptags:input>
													<apptags:input labelCode="helpdesk.Billaddress1" path="csmrInfoDTO.address.csPostalAddressLine1" isReadonly="true"></apptags:input>
													
												</div>

												<div class="form-group">
												<apptags:input labelCode="helpdesk.Billaddress2" path="csmrInfoDTO.address.csPostalAddressLine2" isReadonly="true"></apptags:input>
													<apptags:input labelCode="helpdesk.Billaddress3" path="csmrInfoDTO.address.csPostalAddressLine3" isReadonly="true"></apptags:input>
													
												</div>
												<div class="form-group">
												<apptags:input labelCode="helpdesk.Billaddress4" path="csmrInfoDTO.address.csPostalAddressLine4" isReadonly="true"></apptags:input>
													<apptags:input labelCode="helpdesk.pin" path="csmrInfoDTO.address.csPostalPinCode" isReadonly="true"></apptags:input>
												
												
											
												</div>
											</div>

										</div>
									</div>
								</div>

								<!-- Consumer Details End -->

								<!-- Connection Details Start -->

								<div class="panel panel-default">
									<div class="panel-heading">
										<h4 class="panel-title">
											<a data-toggle="collapse" class="collapsed" data-parent="#accordion_single_collapse" href="#connection_details" onclick="hideShowDetails()"><spring:message
													code="helpdesk.connection.detail" /></a>
										</h4>
									</div>
									<div id="connection_details" class="panel-collapse collapse">
										<div class="panel-body">

											<fieldset>
												<legend>
													<spring:message code="helpdesc.ccn.binderDetails" text="Binder Details" />
												</legend>
												<div class="form-group">
													<label class="col-sm-2 control-label"><spring:message code="helpdesk.family.binder"></spring:message></label>
													<div class="col-sm-4">
														<form:input path="csmrInfoDTO.csCodDwzId2" type="text" class="form-control" id="csmrBinder" disabled="true"></form:input>
													</div>

													<label class="col-sm-2 control-label "><spring:message code="helpdesk.family.folio.number"></spring:message></label>
													<div class="col-sm-4">
														<form:input path="csmrInfoDTO.csCodDwzId3" type="text" class="form-control" id="csmrFolio" disabled="true"></form:input>
													</div>
												</div>

												<div class="form-group">
													<apptags:input labelCode="helpdesk.billing.frequency" path="csmrInfoDTO.frequency" isReadonly="true"></apptags:input>
												</div>

											</fieldset>

											<fieldset>
												<legend>
													<spring:message code="helpdesc.ccn.bllDet" text="Bill Details" />
												</legend>

												<div class="form-group">
													<label class="col-sm-2 control-label "><spring:message code="helpdesk.ccn.billingRule"></spring:message></label>
													<div class="col-sm-4">
														<form:input path="csmrInfoDTO.billingRule" type="text" class="form-control" id="csmrWaterBillingRule" disabled="true"></form:input>
													</div>
													<apptags:input labelCode="helpdesk.ccn.status" path="csmrInfoDTO.csCcnStatus" isReadonly="true"></apptags:input>
												</div>

												<div class="form-group">
													<apptags:input labelCode="helpdesk.section.code" path="csmrInfoDTO.sectionDesc" isReadonly="true"></apptags:input>
													<apptags:input labelCode="helpdesk.ccn.type" path="" isReadonly="true"></apptags:input>
												</div>

												<div class="form-group">
													<apptags:input labelCode="helpdesk.category" path="csmrInfoDTO.ccnCategoryDesc" isReadonly="true"></apptags:input>
													<apptags:input labelCode="helpdesk.group.category" path="csmrInfoDTO.groupsCategory" isReadonly="true"></apptags:input>
												</div>

												<div class="form-group">
													<apptags:input labelCode="helpdesk.link.ccn.number" path="csmrInfoDTO.csLink" isReadonly="true"></apptags:input>

													<label class="col-sm-2 control-label "><spring:message code="helpdesk.ccn.waterSupplyZone"></spring:message></label>
													<div class="col-sm-4">
														<form:input path="csmrInfoDTO.csCodDwzId1" type="text" class="form-control" id="csmrWaterSupplyZone" disabled="true"></form:input>
													</div>
												</div>


												<div class="form-group">
													<label class="col-sm-2 control-label"><spring:message code="helpdesk.connection.date"></spring:message></label>
													<div class="col-sm-4">
														<form:input path="csmrInfoDTO.csDate" type="text" class="form-control" id="installationDate" disabled="true"></form:input>
													</div>

													<label class="col-sm-2 control-label"><spring:message code="helpdesk.ccn.idn"></spring:message></label>
													<div class="col-sm-4">

														<form:input path="csmrInfoDTO.csIdnNumber" type="text" class="form-control" id="csmrIdnId" disabled="true"></form:input>
													</div>
												</div>

												<div class="form-group">
													<label class="col-sm-2 control-label"><spring:message code="helpdesk.ccn.subsidyFromDate"></spring:message></label>
													<div class="col-sm-4">
														<form:input path="csmrInfoDTO.csFromDt" type="text" class="form-control datepicker" id="csmrSubsidy" disabled="true"></form:input>
													</div>
													<label class="col-sm-2 control-label"><spring:message code="helpdesk.ccn.subsidyToDate"></spring:message></label>
													<div class="col-sm-4">

														<form:input path="csmrInfoDTO.csToDt" type="text" class="form-control datepicker" id="csmrSubsidy" disabled="true"></form:input>
													</div>
												</div>

											</fieldset>

											<fieldset>
												<legend>
													<spring:message code="helpdesc.ccn.connectionCharges" text="Connection Charges" />
												</legend>

												<div class="form-group">
													<label class="col-sm-2 control-label "><spring:message code="helpdesk.family.rate.code"></spring:message></label>
													<div class="col-sm-4">
														<form:input path="csmrInfoDTO.rateCode" type="text" class="form-control" id="csmrRatecode" disabled="true"></form:input>
													</div>

													<apptags:input labelCode="helpdesk.group.code" path="csmrInfoDTO.groupCode" isReadonly="true"></apptags:input>



												</div>
												<div class="form-group">
													<label class="col-sm-2 control-label"><spring:message code="helpdesk.ccn.sewCode"></spring:message></label>
													<div class="col-sm-4">
														<form:input path="csmrInfoDTO.sewerageChrAlwd" type="text" class="form-control" id="pmPropNo" disabled="true"></form:input>
													</div>
													<label class="col-sm-2 control-label"><spring:message code="helpdesk.ccn.sacNo"></spring:message></label>
													<div class="col-sm-4">
														<form:input path="csmrInfoDTO.pmPropNo" type="text" class="form-control" id="sewerageChrAlwd" disabled="true"></form:input>
													</div>
												</div>
												<div class="form-group">
													<label class="col-sm-2 control-label"><spring:message code="helpdesk.ccn.caseNo"></spring:message></label>
													<div class="col-sm-4">
														<form:input path="csmrInfoDTO.csCaseN" type="text" class="form-control" id="csCaseN" disabled="true"></form:input>
													</div>

													<label class="col-sm-2 control-label"><spring:message code="helpdesk.conn.ratecharge"></spring:message></label>
													<div class="col-sm-4">

														<form:input path="rateCharge" type="text" class="form-control" id="rateCharge" disabled="true"></form:input>
													</div>

												</div>
											</fieldset>

											<fieldset>
												<legend>
													<spring:message code="helpdesc.ccn.requirement" text="Requirement" />
												</legend>

												<div class="form-group">

													<label for="" class="col-sm-2 control-label"><spring:message
															code="helpdesk.water.requirement" text="" /></label>
													<div class="col-sm-4">
														<fmt:formatNumber var="csEsWaterReq"
															value="${command.csmrInfoDTO.csEsWaterReq}" pattern="#"></fmt:formatNumber>
														<form:input id="csEsWaterReq" path=""
															value="${csEsWaterReq}" class="form-control"
															readonly="true" />
													</div>

													<label for="" class="col-sm-2 control-label"><spring:message
															code="helpdesk.discharge.capacity" text="" /></label>

													<div class="col-sm-4">
														<fmt:formatNumber var="csDisCap"
															value="${command.csmrInfoDTO.csDisCap}" pattern="#"></fmt:formatNumber>
														<form:input id="csDisCap" path="" value="${csDisCap}"
															class="form-control" readonly="true" />
													</div>

												</div>
												<div class="form-group">
													<apptags:input labelCode="helpdesk.number.flats" path="csmrInfoDTO.noOfFlats" isReadonly="true"></apptags:input>
													<apptags:input labelCode="helpdesk.c10" path="csmrInfoDTO.csQuotaKl" isReadonly="true"></apptags:input>
												</div>

											</fieldset>

											<fieldset>
												<legend>
													<spring:message code="helpdesc.ccn.meterDetails" text="Meter Details" />
												</legend>

												<div class="form-group">
													<apptags:input labelCode="helpdesk.meter.number" path="csmrInfoDTO.meterNo" isReadonly="true"></apptags:input>
													<apptags:input labelCode="helpdesk.meter.size" path="csmrInfoDTO.csGisRef" isReadonly="true"></apptags:input>
												</div>
												<div class="form-group">
													<apptags:input labelCode="helpdesk.connection.size" path="csmrInfoDTO.ccnSizeDesc" isReadonly="true"></apptags:input>
													<apptags:input labelCode="helpdesk.actual.meter.size" path="csmrInfoDTO.csMeterSize" isReadonly="true"></apptags:input>
												</div>

												<div class="form-group">
													<label class="col-sm-2 control-label "><spring:message code="helpdesk.meter.ownership"></spring:message></label>
													<div class="col-sm-4">
														<form:input path="csmrInfoDTO.mmOwnerShip" type="text" class="form-control" id="mmOwnerShip" disabled="true"></form:input>

													</div>
													<label class="col-sm-2 control-label "><spring:message code="helpdesk.meter.detail.mmake.code"></spring:message></label>
													<div class="col-sm-4">
														<form:input path="csmrInfoDTO.mmMake" type="text" class="form-control" id="mmMakeId" disabled="true"></form:input>
													</div>


												</div>
												
												<c:if test="${command.csmrInfoDTO.mmOwnerShip eq 'P'}">
													<div class="form-group">
														<label class="col-sm-2 control-label "><spring:message code="" text="Meter Manufacturing Year"></spring:message></label>
														<div class="col-sm-4">
															<form:input path="csmrInfoDTO.manufacturingYear" type="text" class="form-control" id="mmYear" disabled="true"></form:input>
														</div>
													</div>
												</c:if>
											</fieldset>
											<fieldset>
												<legend>
													<spring:message code="helpdesk.ccn.cutoff" text="Cut-Off Details" />
												</legend>
												<div id="consumer_billing_addr">

													<div class="form-group">
														<label class="col-sm-2 control-label "><spring:message code="water.meter.cutOffDate"></spring:message></label>
														<div class="col-sm-4">
															<form:input path="cutOffDate" type="text" class="form-control" id="connectionCutOffDate" disabled="true"></form:input>
														</div>
														<label class="col-sm-2 control-label"><spring:message code="water.meters.cutOffReason"></spring:message></label>
														<div class="col-sm-4">

															<form:input path="cutReason" type="text" class="form-control" id="connectionCutOffReason" disabled="true"></form:input>
														</div>

													</div>
													<div class="form-group">
														<label class="col-sm-2 control-label"><spring:message code="water.meterCutOff.meterCutstatus"></spring:message></label>
														<div class="col-sm-4">
															<form:input path="cutStatus" type="text" class="form-control" id="connectionCutOffStatus" disabled="true"></form:input>
														</div>
														<label class="col-sm-2 control-label"><spring:message code="water.meter.cutOffReading"></spring:message></label>
														<div class="col-sm-4">
															<form:input path="cutOffReading" type="text" class="form-control" id="cutOffReading" disabled="true"></form:input>
														</div>


													</div>
												</div>
											</fieldset>



										</div>
									</div>
								</div>

								<!-- Connection Details End -->

								<!-- Family Connection Link Start -->
								<div id="familyId">
									<div class="panel panel-default">
										<div class="panel-heading">
											<h4 class="panel-title">
												<a data-toggle="collapse" class="collapsed" data-parent="#accordion_single_collapse" href="#family_connection" onclick="getFamilyConnectionDetails(this)"><spring:message
														code="helpdesk.family.conn" /></a>
											</h4>
										</div>
										<div id="family_connection" class="panel-collapse collapse">
											<div class="panel-body">
												<div class="form-group">
													<div class="col-sm-6 col-sm-offset-3">
														<ul class="indicator">
															<li><spring:message code="" text="Permanent Cut-OFF" /> <span class="foo red"></span></li>
															<li><spring:message code="" text="Cut-OFF" /> <span class="foo blue"></span></li>
															<li><spring:message code="" text="Live Connection" /><span class="foo green"></span></li>
															
														</ul>
													</div>
												</div>
												<%-- <div class="form-group">
													<label class="col-sm-2 control-label required-control">Cut-Off Reason </label>
													<div class="col-sm-4">
														<form:input path="cutReason" type="text" class="form-control" id="connectionCutOffReason3" disabled="true"></form:input>
													</div>

												</div> --%>
												<div class="form-group">
													<label class="col-sm-2 control-label required-control">Family Connection</label>
													<div class="col-sm-10">
														<div id="tree" class="notes createStructure">
															<c:set var="node" value="${command.familtyConnectionList}" scope="request" />
															<jsp:include page="helpDeskDynaTree.jsp"></jsp:include>
														
														</div>
													</div>

												</div>

												<div id="familyConnectionId">

													<div class="form-group">
														<label class="col-sm-2 control-label"><spring:message code="helpdesk.family.ccn"></spring:message></label>
														<div class="col-sm-4">
															<form:input path="familyConnectionDTO.csCcn" type="text" class="form-control" id="familyCsCcn" disabled="true"></form:input>
														</div>

														<label class="col-sm-2 control-label "><spring:message code="helpdesk.family.binder"></spring:message></label>
														<div class="col-sm-4">
															<form:input path="familyConnectionDTO.csCodDwzId2" type="text" class="form-control" id="familyConnBinder" disabled="true"></form:input>
														</div>
													</div>


													<div class="form-group">
														<label class="col-sm-2 control-label "><spring:message code="helpdesk.family.folio.number"></spring:message></label>
														<div class="col-sm-4">
															<form:input path="familyConnectionDTO.csCodDwzId3" type="text" class="form-control" id="familyConnFolio" disabled="true"></form:input>
														</div>

														<label class="col-sm-2 control-label"><spring:message code="helpdesk.family.ccn.status"></spring:message></label>
														<div class="col-sm-4">

															<form:input path="familyConnectionDTO.csCcnStatus" type="text" class="form-control" id="familyConnStatus" disabled="true"></form:input>
														</div>

													</div>


													<!--  -->

													<div class="form-group">
														<label class="col-sm-2 control-label"><spring:message code="helpdesk.family.rate.code"></spring:message></label>
														<div class="col-sm-4">
															<form:input path="familyConnectionDTO.rateCode" type="text" class="form-control" id="familyConnRateCode" disabled="true"></form:input>
														</div>

														<label class="col-sm-2 control-label"><spring:message code="helpdesk.family.sew.code"></spring:message></label>
														<div class="col-sm-4">

															<form:input path="familyConnectionDTO.sewerageChrAlwd" type="text" class="form-control" id="familyConnSewId" disabled="true"></form:input>


														</div>
													</div>

													<!--  -->

													<div class="form-group">
														<label class="col-sm-2 control-label "><spring:message code="helpdesk.family.group.code"></spring:message></label>
														<div class="col-sm-4">
															<form:input path="familyConnectionDTO.groupCode" type="text" class="form-control" id="familyConnGroupCode" disabled="true"></form:input>
														</div>

														<label class="col-sm-2 control-label"><spring:message code="helpdesk.family.ownership"></spring:message></label>
														<div class="col-sm-4">

															<form:input path="familyConnectionDTO.mmOwnerShip" type="text" class="form-control" id="familyConnOwner" disabled="true"></form:input>
														</div>


													</div>


													<!--  -->

													<div class="form-group">
														<label class="col-sm-2 control-label "><spring:message code="helpdesk.family.bill.freq"></spring:message></label>
														<div class="col-sm-4">
															<form:input path="familyConnectionDTO.frequency" type="text" class="form-control" id="familyConnBillFreq" disabled="true"></form:input>
														</div>

														<label class="col-sm-2 control-label"><spring:message code="helpdesk.family.sect.number"></spring:message></label>
														<div class="col-sm-4">

															<form:input path="familyConnectionDTO.sectionDesc" type="text" class="form-control" id="familyConnSec" disabled="true"></form:input>
														</div>


													</div>

													<!--  -->

													<div class="form-group">
														<label class="col-sm-2 control-label "><spring:message code="helpdesk.family.name"></spring:message></label>
														<div class="col-sm-4">
															<form:input path="familyConnectionDTO.csName" type="text" class="form-control" id="familyConnName" disabled="true"></form:input>
														</div>
														<label class="col-sm-2 control-label "><spring:message code="helpdesk.family.link.ccn"></spring:message></label>
														<div class="col-sm-4">

															<form:input path="familyConnectionDTO.csLink" type="text" class="form-control" id="familyConnLink" disabled="true"></form:input>
														</div>
													</div>


													<!--  -->

													<div class="form-group">
														<label class="col-sm-2 control-label "><spring:message code="helpdesk.address1"></spring:message></label>
														<div class="col-sm-4">
															<form:input path="familyConnectionDTO.address.csAddressLine1" type="text" class="form-control" id="familyConnAddress1" disabled="true"></form:input>
														</div>
														<label class="col-sm-2 control-label "><spring:message code="helpdesk.address2"></spring:message></label>
														<div class="col-sm-4">
															<form:input path="familyConnectionDTO.address.csAddressLine2" type="text" class="form-control" id="familyConnAddress2" disabled="true"></form:input>
														</div>
													</div>
													<!--  -->

													<div class="form-group">
														<label class="col-sm-2 control-label "><spring:message code="helpdesk.address3"></spring:message></label>
														<div class="col-sm-4">
															<form:input path="familyConnectionDTO.address.csAddressLine3" type="text" class="form-control" id="familyConnAddress3" disabled="true"></form:input>
														</div>

														<label class="col-sm-2 control-label"><spring:message code="helpdesk.address4"></spring:message></label>
														<div class="col-sm-4">

															<form:input path="familyConnectionDTO.address.csAddressLine4" type="text" class="form-control" id="familyConnAddress4" disabled="true"></form:input>
														</div>
                                              
                                                          
													</div>
													<%-- <div class="form-group">
													       <label class="col-sm-2 control-label"><spring:message code="water.meters.cutOffReason"></spring:message></label>
                                                          <div class="col-sm-4">

															<form:input path="cutReason" type="text" class="form-control" id="connectionCutOffReason2" disabled="true"></form:input>
														</div>
                                                          
													</div> --%>
													
													<fieldset>
												<legend>
													<spring:message code="helpdesk.ccn.cutoff" text="Cut-Off Details" />
												</legend>
												<div id="consumer_billing_addr_cut">

													<div class="form-group">
														<label class="col-sm-2 control-label "><spring:message code="water.meter.cutOffDate"></spring:message></label>
														<div class="col-sm-4">
															<form:input path="familyConnectionDTO.cutOffDate" type="text" class="form-control" id="connectionCutOffDate1" disabled="true"></form:input>
														</div>
														<label class="col-sm-2 control-label"><spring:message code="water.meters.cutOffReason"></spring:message></label>
														<div class="col-sm-4">

															<form:input path="familyConnectionDTO.cutReason" type="text" class="form-control" id="connectionCutOffReason1" disabled="true"></form:input>
														</div>

													</div>
													<div class="form-group">
														<label class="col-sm-2 control-label"><spring:message code="water.meterCutOff.meterCutstatus"></spring:message></label>
														<div class="col-sm-4">
															<form:input path="familyConnectionDTO.cutStatus" type="text" class="form-control" id="connectionCutOffStatus1" disabled="true"></form:input>
														</div>
														<label class="col-sm-2 control-label"><spring:message code="water.meter.cutOffReading"></spring:message></label>
														<div class="col-sm-4">
															<form:input path="familyConnectionDTO.cutOffReading" type="text" class="form-control" id="cutOffReading1" disabled="true"></form:input>
														</div>


													</div>
												</div>
											</fieldset>

												</div>
											</div>
										</div>
									</div>
								</div>
								<!-- Family Connection Link End -->

								<!-- Meter Details Start -->
								<div id="meterid">
									<div class="panel panel-default">
										<div class="panel-heading">
											<h4 class="panel-title">
												<a data-toggle="collapse" class="collapsed" data-parent="#accordion_single_collapse" href="#meter_details" onclick="getMeterDetailsByMeterId(this)"><spring:message
														code="helpdesk.meter.detail.heading" /></a>
											</h4>
										</div>
										<div id="meter_details" class="panel-collapse collapse">
											<div class="panel-body">

												<div class="form-group">
													<apptags:input labelCode="helpdesk.meter.detail.metersize" path="meterDetailsEntryDTO.meterSize" isReadonly="true"></apptags:input>
													<apptags:input labelCode="helpdesk.meter.detail.meternumber" path="meterDetailsEntryDTO.meterNumber" isReadonly="true"></apptags:input>
												</div>

												<div class="form-group">
													<apptags:input labelCode="helpdesk.meter.detail.mmake.code" path="meterDetailsEntryDTO.meterMake" isReadonly="true"></apptags:input>
													<apptags:input labelCode="helpdesk.meter.detail.meter.owner" path="meterDetailsEntryDTO.owner" isReadonly="true"></apptags:input>
												</div>

												<div class="form-group">
													<apptags:input labelCode="helpdesk.meter.detail.maxreading" path="meterDetailsEntryDTO.meterMaxReading" isReadonly="true"></apptags:input>
													<apptags:input labelCode="helpdesk.meter.detail.minreading" path="meterDetailsEntryDTO.initialMeterReading" isReadonly="true"></apptags:input>
												</div>
												<div class="form-group">
													<apptags:input labelCode="helpdesk.meter.detail.installation" path="meterDetailsEntryDTO.meterInstallationDate" isReadonly="true"></apptags:input>
													
													<c:if test="${command.meterDetailsEntryDTO.owner eq 'P'}">
													<div class="form-group">
														<label class="col-sm-2 control-label "><spring:message code="" text="Meter Manufacturing Year"></spring:message></label>
														<div class="col-sm-4">
															<form:input path="meterDetailsEntryDTO.manufacturingYear" type="text" class="form-control" id="mmManYear" disabled="true"></form:input>
														</div>
													</div>
													</c:if>
												</div>


												<h4>
													<spring:message code="helpdesk.ccn.cutoff" />
												</h4>
												<div class="form-group">
													<label class="col-sm-2 control-label "><spring:message code="water.meter.cutOffDate"></spring:message></label>
													<div class="col-sm-4">
														<form:input path="cutOffDate" type="text" class="form-control" id="connectionCutOffDate1" disabled="true"></form:input>
													</div>
													<label class="col-sm-2 control-label"><spring:message code="water.meters.cutOffReason"></spring:message></label>
													<div class="col-sm-4">

														<form:input path="cutReason" type="text" class="form-control" id="connectionCutOffReason1" disabled="true"></form:input>
													</div>

												</div>

												<div class="form-group">
													<label class="col-sm-2 control-label"><spring:message code="water.meterCutOff.meterCutstatus"></spring:message></label>
													<div class="col-sm-4">

														<form:input path="cutStatus" type="text" class="form-control" id="connectionCutOffStatus1" disabled="true"></form:input>
													</div>

													<label class="col-sm-2 control-label"><spring:message code="water.meter.cutOffReading"></spring:message></label>
													<div class="col-sm-4">
														<form:input path="cutOffReading" type="text" class="form-control" id="cutOffReading" disabled="true"></form:input>
													</div>


												</div>
											</div>
										</div>
									</div>
								</div>
								<!-- Meter Details End-->

								<!-- >Meter Reading Details Start -->
								<div id="meterReadingId">
									<div class="panel panel-default">
										<div class="panel-heading">
											<h4 class="panel-title">
												<a data-toggle="collapse" class="collapsed" data-parent="#accordion_single_collapse" href="#meter_reading_details" onclick="getMeterReadingDetails(this)"><spring:message
														code="helpdesk.meterreading.details" /></a>
											</h4>
										</div>
										<div id="meter_reading_details" class="panel-collapse collapse">
											<div class="panel-body">
												<div class="table-responsive clear">
													<table class="table table-striped table-bordered" id="searchMeterReading">
														<thead>
															<tr>
																<c:if test="${command.saveMode eq 'C'}">
																	<td align="center"><spring:message code="sor.select" text="Select" /></td>
																</c:if>
																<td align="center"><spring:message code="helpdesk.meterreading.billcycle" text="" /></td>
																<td align="center"><spring:message code="helpdesk.meterreading.finyear" text="" /></td>
																<td align="center"><spring:message code="helpdesk.meterreading.Consumption" text="" /></td>
																<td align="center"><spring:message code="helpdesk.meterreading.billedConsumption" text="" /></td>
																<td align="center"><spring:message code="helpdesk.meterreading.25/100Extraconsumption" text="" /></td>
																<td align="center"><spring:message code="helpdesk.meterreading.mtrstatus" text="" /></td>
																<td align="center"><spring:message code="helpdesk.meterreading.gapcode" text="" /></td>
																<td align="center"><spring:message code="helpdesk.meterreading.current.reading.date" text="" /></td>
																<td align="center"><spring:message code="helpdesk.meterreading.current.reading" text="" /></td>
																<td align="center"><spring:message code="helpdesk.meterreading.last.reading.date" text="" /></td>
																<td align="center"><spring:message code="helpdesk.meterreading.last.reading" text="" /></td>
																<td align="center"><spring:message code="helpdesk.meterreading.noofday" text="" /></td>

																<%-- 	<td align="center"><spring:message
																	code="helpdesk.meterreading.action" text="Action" /></td> --%>
															</tr>

														</thead>
														<tbody>

															<%-- <c:if test="${empty command.meterReadingDTO}">
																<span>Meter Reading Is Empty</span>
															</c:if> --%>
															<c:if test="${not empty command.meterReadingDTO}">
																<c:forEach items="${command.meterReadingDTO}" var="meterReadingDTO" varStatus="status">
																	<tr>

																		<td align="center">${meterReadingDTO.billingCycle}</td>
																		<td align="center">${meterReadingDTO.financialyear}</td>
																		<%-- <td align="center">${meterReadingDTO.cmrConsumption}</td><<!--actual consum  -->
																		<td align="center">${meterReadingDTO.cmrConsumption}</td><!--billed con  --> --%>

																		<fmt:formatNumber var="cmrConsumption" value="${meterReadingDTO.actualConsumption}" pattern="#"></fmt:formatNumber>
																		<td align="center">${cmrConsumption}</td>

																		<fmt:formatNumber var="billedConsumption" value="${meterReadingDTO.billedConsumption}" pattern="#"></fmt:formatNumber>
																		<td align="center">${billedConsumption}</td>

																		<td align="center">${meterReadingDTO.extraConsumption}</td>
																		<td align="center">${meterReadingDTO.meterStatusCode}</td>
																		<td align="center">${meterReadingDTO.meterGapCode}</td>
																		<td align="center">${meterReadingDTO.currentReadingDate}</td>
																		<td align="center">${meterReadingDTO.lastMtrRead}</td>
																		<td align="center">${meterReadingDTO.lastReadingDate}</td>
																		<td align="center">${meterReadingDTO.previousReading}</td>
																		<td align="center">${meterReadingDTO.ndays}</td>
																	</tr>
																</c:forEach>
															</c:if>
														</tbody>
													</table>
												</div>
											</div>
										</div>
									</div>
								</div>
								<!-- >Meter Reading Details End -->

								<!-- >Bill Details Start After 2001 -->
								<div id="billdetid">
									<div class="panel panel-default">
										<div class="panel-heading">
											<h4 class="panel-title">
												<a data-toggle="collapse" class="collapsed" data-parent="#accordion_single_collapse" href="#bill_details" onclick="getBillDetails(this)"><spring:message
														code="helpdesk.billdetails.details.after2001" /></a>
											</h4>
										</div>
										<div id="bill_details" class="panel-collapse collapse">
											<div class="panel-body">
												<div class="table-responsive clear">
													<c:forEach items="${command.tbBillMas}" var="tbBillMas" varStatus="status">
														<p align="center">${tbBillMas.totalOutstandingCal}</p>
													</c:forEach>

													<table class="table table-striped table-bordered" id="searchBillDetails">
														<thead>
															<tr>
																<c:if test="${command.saveMode eq 'C'}">
																	<td align="center"><spring:message code="sor.select" text="Select" /></td>
																</c:if>
																<td align="center"><spring:message code="helpdesk.billdetails.billnumber" text="" /></td>
																<td align="center"><spring:message code="helpdesk.billdetails.billdate" text="" /></td>
																<td align="center"><spring:message code="helpdesk.billdetails.billamount" text="" /></td>
																<td align="center"><spring:message code="helpdesk.billdetails.additionalcharge" text="" /></td>
																<td align="center"><spring:message code="" text="Surcharge" /></td>
																<td align="center"><spring:message code="" text="Balance Additonal Charge" /></td>
																<td align="center"><spring:message code="helpdesk.billdetails.adjustment" text="" /></td>
																<td align="center"><spring:message code="helpdesk.billdetails.refadjamount" text="" /></td>																
																<td align="center"><spring:message code="helpdesk.billdetails.totalamount" text="" /></td>
																<td align="center"><spring:message code="helpdesk.billdetails.paidamount" text="" /></td>
																<td align="center"><spring:message code="helpdesk.billdetails.billstatus" text="" /></td>
																<td align="center"><spring:message code="helpdesk.billdetails.sdAdjustment" text="SD Adjustment" /></td>
																<td align="center"><spring:message code="helpdesk.billdetails.cycle" text="Action" /></td>
																<td align="center"><spring:message code="helpdesk.billdetails.year" text="Action" /></td>
																<td align="center"><spring:message code="helpdesk.billdetails.duedate" text="Action" /></td>
																<td align="center"><spring:message code="helpdesk.billdetails.billdispute" text="" /></td>
																<td align="center"><spring:message code="helpdesk.billdetails.dishonorflag" text="" /></td>
																<td align="center"><spring:message code="helpdesk.billdetails.ischargebackflag" text="" /></td>
																<td align="center"><spring:message code="helpdesk.billdetails.action" text="" /></td>

															</tr>
														</thead>
														<tbody>

															<%-- <c:set var="receipt" value="${command.tbBillMas}"></c:set> --%>
															<%-- <c:if test="${empty command.tbBillMas}">
																<span>Bill Is Empty</span>
															</c:if> --%>
															<c:if test="${not empty command.tbBillMas}">
																<c:forEach items="${command.tbBillMas}" var="tbBillMas" varStatus="status">
																	<tr class="${tbBillMas.billAbhayYojna eq 'Y' ? 'bg-yellow-1 text-red-1 text-bold' :''}">

																		<td align="center">${tbBillMas.bmNo}</td>
																		<%-- <td align="center">${tbBillMas.bmBilldt}</td> --%>
																		<td align="center"><fmt:formatDate type="date" value="${tbBillMas.bmBilldt}" pattern="dd-MM-yyyy" /></td>

																		<c:set var="billAmount" value="${tbBillMas.bmTotalAmount}" />
																		<fmt:formatNumber var="totalBillAmount" value="${billAmount-(billAmount%1)}" pattern="#"></fmt:formatNumber>
																		<td align="center">${totalBillAmount}</td>
																		<c:set var="additionalCharges" value="${tbBillMas.arrearInterest}" />
																		<fmt:formatNumber var="totalAdditonalCharges" value="${additionalCharges-(additionalCharges%1)}" pattern="#"></fmt:formatNumber>
																		<td align="center">${totalAdditonalCharges}</td>
																		<!--For Surcharge Start   -->
																		<c:set var="surcharge" value="${tbBillMas.surcharge}" />
																		<fmt:formatNumber var="totalSurcharge" value="${surcharge-(surcharge%1)}" pattern="#"></fmt:formatNumber>
																		<td align="center">${totalSurcharge}
																		</td>
																		<!--For Surcharge Start   -->
																		
																		<c:set var="balanceAdditionalChargeAmount" value="${tbBillMas.balanceAdditionalChargeAmount}" />
																		<fmt:formatNumber var="balanceAdditionalChargeAmount" value="${balanceAdditionalChargeAmount-(balanceAdditionalChargeAmount%1)}" pattern="#"></fmt:formatNumber>
																		<td align="center" class="click" onclick="viewAdditionalChargesDetails('${tbBillMas.bmBilldt}');">${balanceAdditionalChargeAmount}</td>

																		<c:set var="adjustmentAmount" value="${tbBillMas.billAdjAmt}" />
																		<fmt:formatNumber var="totalAdjustmentAmount" value="${adjustmentAmount-(adjustmentAmount%1)}" pattern="#"></fmt:formatNumber>
																		<td align="center">${totalAdjustmentAmount}</td>

																		<c:set var="refAdjustmentAmount" value="${tbBillMas.billRdAdjustment}" />
																		<fmt:formatNumber var="totalRefAdjustmentAmount" value="${refAdjustmentAmount-(refAdjustmentAmount%1)}" pattern="#"></fmt:formatNumber>
																		<td align="center">${totalRefAdjustmentAmount}</td>

																		<c:set var="balanceAmount" value="${tbBillMas.bmTotalBalAmount}" />
																		<fmt:formatNumber var="totalBalanceAmount" value="${balanceAmount-(balanceAmount%1)}" pattern="#"></fmt:formatNumber>
																		<td align="center">${totalBalanceAmount}</td>

																		<c:set var="paidAmount" value="${tbBillMas.paidAmount}" />
																		<fmt:formatNumber var="totalPaidAmount" value="${paidAmount-(paidAmount%1)}" pattern="#"></fmt:formatNumber>
																		<td align="center">${totalPaidAmount}</td>

																		<td align="center">${tbBillMas.aq9Flag}</td>
																		<td align="center">${tbBillMas.secDepAdjFlag}</td>
																		<td align="center">${tbBillMas.billingCycle}</td>
																		<td align="center">${tbBillMas.financialyear}</td>
																		<%-- <td align="center">${tbBillMas.bmDuedate}</td> --%>
																		<td align="center"><fmt:formatDate type="date" value="${tbBillMas.bmDuedate}" pattern="dd-MM-yyyy" /></td>
																		<td align="center">${tbBillMas.bmbillDispute}</td>																		
																		<td align="center">${tbBillMas.bmbillPrint}</td>
																		<td align="center">${tbBillMas.wtLo1}</td>
																		
																		<td align="center"><a data-toggle="tooltip" data-placement="top" title="" class="btn btn-success btn-sm" data-original-title="View Bill" id=viewBill
																			onclick="viewDuplicateBill('${tbBillMas.bmIdno}');"><i class="fa fa-print"></i></a></td>

																	</tr>
																</c:forEach>

															</c:if>
														</tbody>
														<tfoot align="right">
															<tr>
																<th></th>
																<th></th>
																<th></th>
																<th></th>
																<!--  -->
																<th></th>
																<th></th>
																<th></th>
																<th></th>
																<th></th>
																<th></th>
																<!--  -->
																<th></th>
																<th></th>
																<th></th>
																<th></th>
																<th></th>
																<th></th>
																<th></th>
																<th></th>
															</tr>
														</tfoot>
													</table>
													<%-- <div class="col-sm-12 text-center input-group mandColorClass" align="center">
														<p align="center">
															<label for="" class="input-group-addon right" title="View" onclick="viewAdditionalChargesDetails();"><spring:message code=""
																	text="Additional Charge Details" /><i class="fa fa-eye fa-align-right" aria-hidden="true"></i></label>
														</p>
													</div> --%>

													<div class="col-sm-6 text-center">
														<p align="center">
															<spring:message code="helpdesk.billdetails.after2001Outstanding" />
														</p>
														<p align="center">
															<span class="mand">${command.totalOutstandingAmount} /-</span>
														</p>
													</div>
													<div class="col-sm-6 text-center">
														<p align="center">
															<spring:message code="helpdesk.billdetails.prior2001Outstanding" />
														</p>
														<p align="center">
															<span class="mand">${command.totalOutstandingForPriorAmount} /-</span>
														</p>
													</div>


												</div>
											</div>
										</div>
									</div>

								</div>

								<!-- >Bill Details After 2001 End -->
								<!-- >Bill Details prior 2001  -->
								<div class="panel panel-default">
									<div class="panel-heading">
										<h4 class="panel-title">
											<a data-toggle="collapse" class="collapsed" data-parent="#accordion_single_collapse" href="#bill_details_prior2001" onclick="getPriorBillDetails(this)"><spring:message
													code="helpdesk.billdetails.details.before2001" /></a>
										</h4>
									</div>
									<div id="bill_details_prior2001" class="panel-collapse collapse">
										<div class="panel-body">
											<div class="table-responsive clear">
												<c:forEach items="" var="tbBillMas" varStatus="status">
													<p align="center">${0}</p>
												</c:forEach>

												<table class="table table-striped table-bordered" id="searchPriorBillDetails">
													<thead>
														<tr>
															<c:if test="${command.saveMode eq 'C'}">
																<td align="center"><spring:message code="sor.select" text="Select" /></td>
															</c:if>
															<td align="center"><spring:message code="helpdesk.billdetails.billnumber" text="" /></td>

															<td align="center"><spring:message code="helpdesk.prior.waterCharges" text="" /></td>

															<td align="center"><spring:message code="helpdesk.prior.sewCharges" text="" /></td>

															<td align="center"><spring:message code="helpdesk.prior.meterRent" text="" /></td>

															<td align="center"><spring:message code="helpdesk.billdetails.additionalcharge" text="" /></td>

															<td align="center"><spring:message code="helpdesk.prior.totalAmount" text="" /></td>

															<td align="center"><spring:message code="helpdesk.prior.paidamount" text="" /></td>

															<td align="center"><spring:message code="helpdesk.billdetails.action" text="" /></td>
														</tr>
													</thead>
													<tbody>
														<%-- <c:if test="${empty command.tbWtPriorbillDTO}">
															<span>Bill Is Empty</span>
														</c:if> --%>
														<c:if test="${not empty command.tbWtPriorbillDTO}">
															<c:forEach items="${command.tbWtPriorbillDTO}" var="tbWtPriorbillDTO" varStatus="status">

																<tr>
																	<td align="center">${tbWtPriorbillDTO.period}</td>

																	<c:set var="waterCharges" value="${tbWtPriorbillDTO.waterCharges}" />
																	<fmt:formatNumber var="totalWaterCharges" value="${waterCharges-(waterCharges%1)}" pattern="#"></fmt:formatNumber>
																	<td align="center">${totalWaterCharges}</td>

																	<c:set var="sewerageCharge" value="${tbWtPriorbillDTO.sewerageCharges}" />
																	<fmt:formatNumber var="totalsewerageCharge" value="${sewerageCharge-(sewerageCharge%1)}" pattern="#"></fmt:formatNumber>
																	<td align="center">${totalsewerageCharge}</td>

																	<c:set var="meterRent" value="${tbWtPriorbillDTO.meterRent}" />
																	<fmt:formatNumber var="totalMeterRent" value="${meterRent-(meterRent%1)}" pattern="#"></fmt:formatNumber>
																	<td align="center">${totalMeterRent}</td>

																	<c:set var="priorAdditionalCharge" value="${tbWtPriorbillDTO.additionalCharge}" />
																	<fmt:formatNumber var="totalPriorAdditionalCharge" value="${priorAdditionalCharge-(priorAdditionalCharge%1)}" pattern="#"></fmt:formatNumber>
																	<td align="center">${totalPriorAdditionalCharge}</td>

																	<c:set var="priorAmount" value="${tbWtPriorbillDTO.totalAmount}" />
																	<fmt:formatNumber var="priorTotalAmount" value="${priorAmount-(priorAmount%1)}" pattern="#"></fmt:formatNumber>
																	<td align="center">${priorTotalAmount}</td>

																	<c:set var="priorPaidAmount" value="${tbWtPriorbillDTO.paidamount}" />
																	<fmt:formatNumber var="priorTotalPaidAmount" value="${priorPaidAmount-(priorPaidAmount%1)}" pattern="#"></fmt:formatNumber>
																	<td align="center">${priorTotalPaidAmount}</td>


																	<td align="center"><a data-toggle="tooltip" data-placement="top" title="" class="btn btn-success btn-sm" data-original-title="View Bill" id=viewBill onclick=""><i
																			class="fa fa-print"></i></a></td>
																</tr>
															</c:forEach>

														</c:if>
													</tbody>
													<tfoot align="right">
														<tr>
															<th></th>
															<th></th>
															<th></th>
															<!--  -->
															<th></th>
															<th></th>
															<th></th>
															<th></th>
															<th></th>
															<!--  -->

														</tr>
													</tfoot>
												</table>
												<p align="center">Total Outstanding(Bill Amount + Additional Charges - Paid Amount)=</p>
												<p align="center">
													<span class="mand">${command.totalOutstandingForPriorAmount} /-</span>
												</p>
											</div>
										</div>
									</div>
								</div>

								<!-- >Receipt Details Start after 2001 -->
								<div id="receiptdetid">
									<div class="panel panel-default">
										<div class="panel-heading">
											<h4 class="panel-title">
												<a data-toggle="collapse" class="collapsed" data-parent="#accordion_single_collapse" href="#receipt_details" onclick="getReceiptDetails(this)"><spring:message
														code="helpdesk.receipt.details.after2001" /></a>
											</h4>
										</div>
										<div id="receipt_details" class="panel-collapse collapse">
											<div class="panel-body">

												<div class="table-responsive clear">
													<table class="table table-striped table-bordered" id="searchReceiptDetails">
														<thead>
															<tr>
																<c:if test="${command.saveMode eq 'C'}">
																	<td align="center"><spring:message code="sor.select" text="Select" /></td>
																</c:if>
																<td align="center"><spring:message code="helpdesk.receipt.number" text="" /></td>
																<td align="center"><spring:message code="helpdesk.receipt.date" text="" /></td>
																<td align="center"><spring:message code="helpdesk.receipt.amount" text="" /></td>
																<td align="center"><spring:message code="helpdesk.receipt.bill.number" text="" /></td>
																<td align="center"><spring:message code="helpdesk.receipt.bill.date" text="" /></td>
																<td align="center"><spring:message code="helpdesk.receipt.bill.amount" text="" /></td>
																<td align="center"><spring:message code="helpdesk.receipt.action" text="" /></td>
															
</tr>
														</thead>
														<tbody>
															<%-- <c:if test="${empty command.tbServiceReceiptMasBean}">
																<span>Receipt Is Empty</span>
															</c:if> --%>
															<c:if test="${not empty command.tbServiceReceiptMasBean}">
																<c:forEach items="${command.tbServiceReceiptMasBean}" var="tbServiceReceiptMasBean" varStatus="status">

																	<tr class="${tbServiceReceiptMasBean.rmN3 > 0 && tbServiceReceiptMasBean.receiptTypeFlag eq null ? 'bg-yellow-1 text-red-1 text-bold' :''}">
																		<td align="center">${tbServiceReceiptMasBean.receiptNumber}</td>


																		<td align="center"><fmt:formatDate type="date" value="${tbServiceReceiptMasBean.rmDate}" pattern="dd-MM-yyyy" /></td>
																		<fmt:formatNumber var="rmAmount" value="${tbServiceReceiptMasBean.rmAmount}" pattern="#"></fmt:formatNumber>
																		<td align="center">${rmAmount}</td>
																		<td align="center">${tbServiceReceiptMasBean.billNumber}</td>
																		<td align="center"><fmt:formatDate type="date" value="${tbServiceReceiptMasBean.billDate}" pattern="dd-MM-yyyy" /></td>
																		<fmt:formatNumber var="billAmount" value="${tbServiceReceiptMasBean.billAmount}" pattern="#"></fmt:formatNumber>
																		<td align="center">${billAmount}</td>
																		<%-- <c:choose>
																		<c:when test="${userSession.employee.designation.dsgshortname eq 'CRC'  }">
																		<td align="center"><a data-toggle="tooltip" data-placement="top" title="" class="btn btn-sm" data-original-title="View Receipt" id=viewReceipt
																			><i class="fa fa-print"></i></a></td>
																		</c:when>
																		<c:otherwise> --%>
																		<td align="center"><a data-toggle="tooltip" data-placement="top" title="" class="btn btn-success btn-sm" data-original-title="View Receipt" id=viewReceipt
																			onclick="viewDuplicateReceipt('${tbServiceReceiptMasBean.rmRcptid}');"><i class="fa fa-print"></i></a></td>																		
																	<%-- 	</c:otherwise>
																		</c:choose> --%>
																		
																	</tr>
																</c:forEach>
															</c:if>
														</tbody>
														<tfoot align="right">
															<tr>
																<th></th>
																<th></th>
																<th></th>
																<th></th>
																<th></th>
																<th></th>
																<th></th>
																<!--  -->

															</tr>
														</tfoot>
													</table>
												</div>
											</div>
										</div>
									</div>
								</div>

								<!-- >Receipt Details End -->

								<!-- >Receipt prior 2001Details Start -->

								<div class="panel panel-default">
									<div class="panel-heading">
										<h4 class="panel-title">
											<a data-toggle="collapse" class="collapsed" data-parent="#accordion_single_collapse" href="#receipt_details_prior2001" onclick="getReceiptPrior2001Details(this)"><spring:message
													code="helpdesk.receipt.details.before2001" /></a>
										</h4>
									</div>
									<div id="receipt_details_prior2001" class="panel-collapse collapse">
										<div class="panel-body">

											<div class="table-responsive clear">
												<table class="table table-striped table-bordered" id="searchPriorReceiptDetails">
													<thead>
														<tr>
															<c:if test="${command.saveMode eq 'C'}">
																<td align="center"><spring:message code="sor.select" text="Select" /></td>
															</c:if>
															<td align="center"><spring:message code="helpdesk.receipt.number" text="" /></td>
															<td align="center"><spring:message code="helpdesk.receipt.date" text="" /></td>
															<td align="center"><spring:message code="helpdesk.receipt.amount" text="" /></td>
															<td align="center"><spring:message code="helpdesk.receipt.bill.number" text="" /></td>
															<%-- <td align="center"><spring:message
																	code="helpdesk.receipt.bill.date" text="" /></td>--%>
															<td align="center"><spring:message code="helpdesk.receipt.bill.amount" text="" /></td>
															<td align="center"><spring:message code="helpdesk.receipt.action" text="" /></td>
														</tr>
													</thead>
													<tbody>
														<c:if test="${not empty command.tbWtOldBillReceiptDTO}">
															<c:forEach items="${command.tbWtOldBillReceiptDTO}" var="tbWtOldBillReceiptDTO" varStatus="status">
																<tr>
																	<td align="center">${tbWtOldBillReceiptDTO.receiptCode}</td>
																	<td align="center"><fmt:formatDate type="date" value="${tbWtOldBillReceiptDTO.receiptDate}" pattern="dd-MM-yyyy" /></td>
																	<fmt:formatNumber var="priorReceiptAmount" value="${tbWtOldBillReceiptDTO.receiptAmount}" pattern="#"></fmt:formatNumber>
																	<td align="center">${priorReceiptAmount}</td>
																	<td align="center">${tbWtOldBillReceiptDTO.billNumber}</td>
																	<fmt:formatNumber var="totalPriorBillAmount" value="${tbWtOldBillReceiptDTO.totalBillAmount}" pattern="#"></fmt:formatNumber>
																	<td align="center">${totalPriorBillAmount}</td>
																	<%-- <c:choose>
																		<c:when test="${userSession.employee.designation.dsgshortname eq 'CRC'}">
																			<td align="center"><a data-toggle="tooltip" data-placement="top" title="" class="btn  btn-sm" data-original-title="View Receipt" id=viewReceipt onclick=""><i class="fa fa-print"></i></a></td>
																		</c:when>
																		<c:otherwise> --%>
																			<td align="center"><a data-toggle="tooltip" data-placement="top" title="" class="btn btn-success btn-sm" data-original-title="View Receipt" id=viewReceipt onclick="viewDuplicatePriorReceipt('${tbWtOldBillReceiptDTO.receiptId}');"><i class="fa fa-print"></i></a></td>
																		<%-- </c:otherwise>
																	</c:choose> --%>

																</tr>
															</c:forEach>
														</c:if>
													</tbody>
													<tfoot align="right">
														<tr>
															<th></th>
															<th></th>
															<th></th>
															<th></th>
															<th></th>
															<th></th>
														</tr>
													</tfoot>
												</table>
											</div>
										</div>
									</div>
								</div>

								<!-- >Receipt prior 2001 Details End -->

								<!-- >Deposits And Refund Details Start -->
								<div id="depositid">
									<div class="panel panel-default">
										<div class="panel-heading">
											<h4 class="panel-title">
												<a data-toggle="collapse" class="collapsed" data-parent="#accordion_single_collapse" href="#deposite_details" onclick="getDepositDetails()"><spring:message code="helpdesk.deposit" /></a>
											</h4>
										</div>
										
										<div id="deposite_details" class="panel-collapse collapse">
											<div class="panel-body">
												<h4>Report For Deposit Register</h4>
												<br>
												<div class="text-center hidden-print padding-top-20">
					<button onclick="printdiv('depositid');" class="btn btn-primary hidden-print">
						<i class="fa fa-print"></i>
						<spring:message code="" text="Print" />
					</button>

					<%-- <apptags:backButton url="HelpDesk.html"></apptags:backButton> --%>
				                </div>
												<div class="table-responsive clear">
													<table class="table table-striped table-bordered" id="depositRegisterTable">
														<thead>
															<tr>
																<c:if test="${command.saveMode eq 'C'}">
																	<td align="center"><spring:message code="sor.select" text="Select" /></td>
																</c:if>
																<td align="center"><spring:message code="" text="Receipt No" /></td>
																<td align="center"><spring:message code="" text="Receipt Date" /></td>
																<td align="center"><spring:message code="" text="Receipt Amount" /></td>
																<td align="center"><spring:message code="" text="Security Deposit" /></td>
																<td align="center"><spring:message code="" text="Temp Deposit" /></td>
																<td align="center"><spring:message code="" text="Excess Payment" /></td>
																<td align="center"><spring:message code="" text="50 % Deposit against Dispute" /></td>
																<td align="center"><spring:message code="" text="Balance Excess Through Advance & Amendment" /></td>
																<td align="center"><spring:message code="" text="Balance Deposit" /></td>
																<td align="center"><spring:message code="" text="GL Code" /></td>
																<td align="center"><spring:message code="" text="Description" /></td>
																<%-- <td align="center"><spring:message code="" text="Is Adjustment" /></td>
																<td align="center"><spring:message code="" text="Is Refund" /></td> --%>
																<td align="center"><spring:message code="" text="Is Charge Back" /></td>
															</tr>
														</thead>
														<tbody>
															<c:if test="${not empty command.depositRegisterReportDTO}">
																<c:forEach items="${command.depositRegisterReportDTO}" var="depositRegister" varStatus="status">
																	<tr>
																		<td align="center">${depositRegister.receiptNumber}</td>
																		<td align="center"><fmt:formatDate type="date" value="${depositRegister.receiptDate}" pattern="dd-MM-yyyy" /></td>
																		<fmt:formatNumber var="receiptAmnt" value="${depositRegister.receiptAmnt}" pattern="#"></fmt:formatNumber>
																		<td align="center">${receiptAmnt}</td>
																		<fmt:formatNumber var="secDepAmnt" value="${depositRegister.secDepAmnt}" pattern="#"></fmt:formatNumber>
																		<td align="center">${secDepAmnt}</td>
																		<fmt:formatNumber var="tempDepAmnt" value="${depositRegister.tempDepAmnt}" pattern="#"></fmt:formatNumber>
																		<td align="center">${tempDepAmnt}</td>
																		<fmt:formatNumber var="excessAmnt" value="${depositRegister.excessAmnt}" pattern="#"></fmt:formatNumber>
																		<td align="center">${excessAmnt}</td>
																		<fmt:formatNumber var="otherAmnt" value="${depositRegister.otherAmnt}" pattern="#"></fmt:formatNumber>
																		<td align="center">${otherAmnt}</td>
																		<fmt:formatNumber var="excessThroughAdjAmnt" value="${depositRegister.excessThroughAdjAmnt}" pattern="#"></fmt:formatNumber>
																		<td align="center">${excessThroughAdjAmnt}</td>
																		<fmt:formatNumber var="balDepositeAmnt" value="${depositRegister.balDepositeAmnt}" pattern="#"></fmt:formatNumber>
																		<td align="center">${balDepositeAmnt}</td>
																		<td align="center">${depositRegister.glCode}</td>
																		<td align="center">${depositRegister.accDesc}</td>
																		<%-- <td align="center">${depositRegister.refundFlag}</td>
																		<td align="center">${depositRegister.adjustmentFlag}</td> --%>
																		<td align="center">${depositRegister.isChargeBackFlag}</td>
																	</tr>
																</c:forEach>
															</c:if>
														</tbody>
													</table>
												</div>

<table class="table table-striped table-bordered" id="depositRefund">
														<thead>
															<tr>
																  
																<td align="center" colspan="3"><spring:message code="" text="Actual amount before Ref/Adj" /></td>
																<td align="center" colspan="3"><spring:message code="" text="Refunded/Adjusted Amount" /></td>
																<td align="center" colspan="3"><spring:message code="" text="Balance amount after Ref/Adj" /></td>
																<td align="center" ><spring:message code="" text="" /></td>
																</tr>
																<tr>
																<td align="center"><spring:message code="" text="Security Deposit" /></td>
																<td align="center"><spring:message code="" text="Temp Deposit" /></td>
																<td align="center"><spring:message code="" text="Excess Payment" /></td>
																
																<td align="center"><spring:message code="" text="Security Deposit" /></td>
																<td align="center"><spring:message code="" text="Temp Deposit" /></td>
																<td align="center"><spring:message code="" text="Excess Payment" /></td>
																
																<td align="center"><spring:message code="" text="Security Deposit" /></td>
																<td align="center"><spring:message code="" text="Temp Deposit" /></td>
																<td align="center"><spring:message code="" text="Excess Payment" /></td>
																
																<td align="center"><spring:message code="" text="Adjusted/Refunded" /></td>
															</tr>
														</thead>
														<tbody>
															<c:if test="${not empty command.refundDTO}">
																<c:forEach items="${command.refundDTO}" var="depositRegister" varStatus="status">
																	<tr>
																		<fmt:formatNumber var="secDepAmnt1" value="${depositRegister.secDepAmnt}" pattern="#"></fmt:formatNumber>
																		<td align="center">${secDepAmnt1}</td>
																		<fmt:formatNumber var="tempDepAmnt1" value="${depositRegister.tempDepAmnt}" pattern="#"></fmt:formatNumber>
																		<td align="center">${tempDepAmnt1}</td>
																		<fmt:formatNumber var="excessAmnt1" value="${depositRegister.excessAmnt}" pattern="#"></fmt:formatNumber>
																		<td align="center">${excessAmnt1}</td>
																		
																		<fmt:formatNumber var="secDepAmnt2" value="${depositRegister.refundSecDepAmnt}" pattern="#"></fmt:formatNumber>
																		<td align="center">${secDepAmnt2}</td>
																		<fmt:formatNumber var="tempDepAmnt2" value="${depositRegister.refundTempDepAmnt}" pattern="#"></fmt:formatNumber>
																		<td align="center">${tempDepAmnt2}</td>
																		<fmt:formatNumber var="excessAmnt2" value="${depositRegister.refundExcessAmnt}" pattern="#"></fmt:formatNumber>
																		<td align="center">${excessAmnt2}</td>
																		
																		
																		<fmt:formatNumber var="secDepAmnt3" value="${depositRegister.balSecDepAmnt}" pattern="#"></fmt:formatNumber>
																		<td align="center">${secDepAmnt3}</td>
																		<fmt:formatNumber var="tempDepAmnt3" value="${depositRegister.balTempDepAmnt}" pattern="#"></fmt:formatNumber>
																		<td align="center">${tempDepAmnt3}</td>
																		<fmt:formatNumber var="excessAmnt3" value="${depositRegister.balExcessAmnt}" pattern="#"></fmt:formatNumber>
																		<td align="center">${excessAmnt3}</td>
																		
																		
																		<td align="center">${depositRegister.isRefund}</td>
																		
																	</tr>
																</c:forEach>
															</c:if>
														</tbody>
													</table>



												<%-- 		<div align="center">
													<table class="table table-striped table-bordered text-center" style="width: 50%">
														<thead>
															<tr>
																<th style="width: 10%"></th>
																<th style="width: 10%">Amount</th>
																<th style="width: 10%">GL Code</th>
																<th style="width: 10%">Description</th>
															</tr>
														</thead>
														<tbody>
															<tr>
																<th style="width: 10%">Security Deposit</th>
																<td style="width: 10%">${command.securityDeposit}</td>
																<td style="width: 10%">${command.securityDepositGlCode}</td>
																<td style="width: 10%">${command.securityDepositDesc}</td>

															</tr>
															<tr>
																<th style="width: 10%">Temp Deposit</th>
																<td style="width: 10%">${command.tempDeposit}</td>
																<td style="width: 10%">${command.tempDepositGlCode}</td>
																<td style="width: 10%">${command.tempDepositGlDesc}</td>


															</tr>
															<tr>
																<th style="width: 10%">Excess Payment</th>
																<td style="width: 10%">${command.excessAmount}</td>
																<td style="width: 10%">${command.excPaymentGlCode}</td>
																<td style="width: 10%">${command.excPaymentDesc}</td>
															</tr>
														</tbody>
													</table>
												</div> --%>

											</div>
										</div>
									</div>
								</div>
								<!-- >Deposits Details End -->

								<!-- Adjustment start -->
								<div id="adjustmentid">
									<div class="panel panel-default">
										<div class="panel-heading">
											<h4 class="panel-title">
												<a data-toggle="collapse" class="collapsed" data-parent="#accordion_single_collapse" href="#adjustment_details" onclick="getAdjustmentDepositsDetails(this)"><spring:message
														code="helpdesk.adjustment" /></a>
											</h4>
										</div>




										<div id="adjustment_details" class="panel-collapse collapse">
										<div class="text-center hidden-print padding-top-20">
					<button onclick="printdiv('adjustment_details2');" class="btn btn-primary hidden-print">
						<i class="fa fa-print"></i>
						<spring:message code="" text="Print" />
					</button>

					<%-- <apptags:backButton url="HelpDesk.html"></apptags:backButton> --%>
				                </div>
											<div id="adjustment_details2" class="panel-body">
												<%-- <h4>Report for Deposit Adjustment Detail</h4>
												<br>
												<div align="center">
													<table
														class="table table-striped table-bordered text-center"
														style="width: 50%">
														<thead>
															<tr>
																<th style="width: 10%"></th>
																<th style="width: 10%">Amount</th>
																<th style="width: 10%">GL Code</th>
																<th style="width: 10%">Description</th>
															</tr>
														</thead>
														<tbody>
															<tr>
																<th style="width: 10%">Security Deposit</th>
																<td style="width: 10%">${command.securityDeposit}</td>
																<td style="width: 10%">${command.securityDepositGlCode}</td>
																<td style="width: 10%">${command.securityDepositDesc}</td>

															</tr>
															<tr>
																<th style="width: 10%">Temp Deposit</th>
																<td style="width: 10%">${command.tempDeposit}</td>
																<td style="width: 10%">${command.tempDepositGlCode}</td>
																<td style="width: 10%">${command.tempDepositGlDesc}</td>


															</tr>
															<tr>
																<th style="width: 10%">Excess Payment</th>
																<td style="width: 10%">${command.excessAmount}</td>
																<td style="width: 10%"></td>
																<td style="width: 10%"></td>
															</tr>
														</tbody>
													</table>
												</div>
 --%>



												<div>
													<table class="table table-striped table-bordered" style="width: 100%">
														<thead>
															<tr>
																<th width="10%" class="text-center"></th>
																<th width="10%" class="text-center"><spring:message code="water.refundAdjustment.table.amount" text="Amount" /></th>
																<th width="10%" class="text-center"><spring:message code="" text="Balance Amount" /></th>
																<th width="10%" class="text-center"><spring:message code="" text="GL Code" /></th>
																<th width="10%"><spring:message code="water.refundAdjustment.table.description" text="Description" /></th>
															</tr>
														</thead>
														<tbody>
															<tr>
																<th class="text-left"><spring:message code="water.refundAdjustment.table.securityDeposit" text="Security Deposit" /></th>
																<fmt:formatNumber var="secDepAmnt" value="${command.adjustmentDto.secDepAmnt}" pattern="#"></fmt:formatNumber>
																<td class="text-center"><form:input name="" class="form-control " type="text" value="${secDepAmnt}" readonly="true" id="secDepAmntId" path="" /></td>
																<fmt:formatNumber var="balSecDepAmnt" value="${command.adjustmentDto.balSecDepAmnt}" pattern="#"></fmt:formatNumber>
																<td class="text-center"><form:input name="" class="form-control " type="text" value="${balSecDepAmnt}" readonly="true" id="balSecDepAmntId" path="" /></td>
																<td class="text-center"><spring:message code="helpdesk.glcodeFor.securityDeposit" text="340200101" /></td>
																<td class="text-center"><spring:message code="helpdesk.descFor.securityDeposit" text="Deposit Against Failure Of Payment By Cash" /></td>
															</tr>
															<tr>
																<th class="text-center"><spring:message code="water.refundAdjustment.table.tempDeposit" text="Temporary Deposit" /></th>
																<fmt:formatNumber var="tempDepAmnt" value="${command.adjustmentDto.tempDepAmnt}" pattern="#"></fmt:formatNumber>
																<td class="text-center"><form:input name="" class="form-control " type="text" value="${tempDepAmnt}" readonly="true" id="tempDepAmnt" path="" /></td>
																<fmt:formatNumber var="balTempDepAmnt" value="${command.adjustmentDto.balTempDepAmnt}" pattern="#"></fmt:formatNumber>
																<td class="text-center"><form:input name="" class="form-control " type="text" value="${balTempDepAmnt}" readonly="true" id="balTempDepAmnt" path="" /></td>
																<td class="text-center"><spring:message code="helpdesk.glcodeFor.tempDeposit" text="340800200" /></td>
																<td class="text-center"><spring:message code="helpdesk.descFor.tempDeposit" text="Other Temporary Deposit For Water And SEW Connection" /></td>

															</tr>
															<tr>
																<th class="text-center"><spring:message code="water.refundAdjustment.table.advanceExcess" text="Advance/Excess Payment Of Water Bill" /></th>

																<fmt:formatNumber var="excessAmnt" value="${command.adjustmentDto.excessAmnt}" pattern="#"></fmt:formatNumber>
																<td class="text-center"><form:input name="" class="form-control " type="text" value="${excessAmnt}" readonly="true" id="excessAmnt" path="" /></td>
																<fmt:formatNumber var="balExcessAmnt" value="${command.adjustmentDto.balExcessAmnt}" pattern="#"></fmt:formatNumber>
																<td class="text-center"><form:input name="" class="form-control " type="text" value="${balExcessAmnt}" readonly="true" id="balExcessAmnt" path="" /></td>
																<td class="text-center"><spring:message code="helpdesk.glcodeFor.advanceExcessPayment" text="350410303" /></td>
																<td class="text-center"><spring:message code="helpdesk.descFor.advanceExcessPayment" text="Advance/Excess Payment Of Water Bills" /></td>

															</tr>

														</tbody>
													</table>
												</div>


												<div class="table-responsive clear">
													<table class="table table-striped table-bordered" id="searchAdjustment">
														<thead>
															<tr>
																<c:if test="${command.saveMode eq 'C'}">
																	<td align="center"><spring:message code="sor.select" text="Select" /></td>
																</c:if>
																<td align="center"><spring:message code="helpdesk.billdetails.billnumber" text="" /></td>
																<td align="center"><spring:message code="helpdesk.billdetails.billdate" text="" /></td>
																<td align="center"><spring:message code="helpdesk.meterreading.finyear" text="" /></td>
																<td align="center"><spring:message code="helpdesk.billdetails.billperiod" text="" /></td>
																<td align="center"><spring:message code="helpdesk.billdetails.billamount" text="" /></td>
																<td align="center"><spring:message code="helpdesk.billdetails.additionalcharge" text="" /></td>
																<td align="center"><spring:message code="helpdesk.billdetails.totalbillamount" text="" /></td>
																<td align="center"><spring:message code="helpdesk.billdetails.paidamount" text="" /></td>
																<td align="center"><spring:message code="helpdesk.billdetails.billAdjustmenttotal" text="" /></td>

															</tr>
														</thead>
														<tbody>
															<c:if test="${not empty command.adjustment}">
																<c:forEach items="${command.adjustment}" var="adjustment" varStatus="status">
																	<tr>

																		<td align="center">${adjustment.bmNo}</td>
																		<td align="center"><fmt:formatDate type="date" value="${adjustment.bmBilldt}" pattern="dd-MM-yyyy" /></td>
																		<td align="center">${adjustment.financialyear}</td>
																		<td align="center">${adjustment.billingCycle}</td>
																		<fmt:formatNumber var="bmAdjTotalAmount" value="${adjustment.bmTotalAmount}" pattern="#"></fmt:formatNumber>
																		<td align="center">${bmAdjTotalAmount}</td>

																		<fmt:formatNumber var="bmAdjIntAmount" value="${adjustment.bmToatlInt}" pattern="#"></fmt:formatNumber>
																		<td align="center">${bmAdjIntAmount}</td>

																		<fmt:formatNumber var="bmAdjBalTotalAmount" value="${adjustment.bmTotalBalAmount}" pattern="#"></fmt:formatNumber>
																		<td align="center">${bmAdjBalTotalAmount}</td>

																		<fmt:formatNumber var="bmAdjPaidAmount" value="${adjustment.paidAmount}" pattern="#"></fmt:formatNumber>
																		<td align="center">${bmAdjPaidAmount}</td>

																		<fmt:formatNumber var="bmAdjAmount" value="${adjustment.billAdjAmt}" pattern="#"></fmt:formatNumber>
																		<td align="center">${bmAdjAmount}</td>

																	</tr>


																</c:forEach>
															</c:if>
														</tbody>
														<tfoot align="right">
															<tr>
																<th></th>
																<th></th>
																<th></th>
																<th></th>
																<!--  -->
																<th></th>
																<th></th>
																<th></th>
																<th></th>
																<th></th>
																<!--  -->

															</tr>
														</tfoot>
													</table>

												</div>
											</div>
										</div>
									</div>
								</div>

								<!-- Adjustment End -->


								<!-- Refund Started -->

								<div id="refundDivId">
									<div class="panel panel-default">
										<div class="panel-heading">
											<h4 class="panel-title">
												<a data-toggle="collapse" class="collapsed" data-parent="#accordion_single_collapse" href="#refund_details" onclick="getRefundDetails(this)"><spring:message code="helpdesk.refund"
														text="Refund" /></a>
											</h4>
										</div>
										<div id="refund_details" class="panel-collapse collapse">
										<div class="text-center hidden-print padding-top-20">
					<button onclick="printdiv('refund_details2');" class="btn btn-primary hidden-print">
						<i class="fa fa-print"></i>
						<spring:message code="" text="Print" />
					</button>
				                </div>
											<div id="refund_details2" class="panel-body">
												<div>
													<table class="table table-striped table-bordered" style="width: 100%">
														<thead>
															<tr>
																<th width="10%" class="text-center"></th>
																<th width="10%" class="text-center"><spring:message code="water.refundAdjustment.table.amount" text="Amount" /></th>
																<th width="10%" class="text-center"><spring:message code="" text="Balance Amount" /></th>
																<th width="10%" class="text-center"><spring:message code="" text="GL Code" /></th>
																<th width="10%"><spring:message code="water.refundAdjustment.table.description" text="Description" /></th>
															</tr>
														</thead>
														<tbody>
															<tr>
																<th class="text-left"><spring:message code="water.refundAdjustment.table.securityDeposit" text="Security Deposit" /></th>
																<fmt:formatNumber var="secDepAmnt" value="${command.refundAndAdjustmentDTO.secDepAmnt}" pattern="#"></fmt:formatNumber>
																<td class="text-center"><form:input name="" class="form-control " type="text" value="${secDepAmnt}" readonly="true" id="secDepAmntId" path="" /></td>
																<fmt:formatNumber var="balSecDepAmnt" value="${command.adjustmentDto.balSecDepAmnt}" pattern="#"></fmt:formatNumber>
																<td class="text-center"><form:input name="" class="form-control " type="text" value="${balSecDepAmnt}" readonly="true" id="balSecDepAmntId" path="" /></td>
																<td class="text-center"><spring:message code="helpdesk.glcodeFor.securityDeposit" text="340200101" /></td>
																<td class="text-center"><spring:message code="helpdesk.descFor.securityDeposit" text="Deposit Against Failure Of Payment By Cash" /></td>
															</tr>
															<tr>
																<th class="text-center"><spring:message code="water.refundAdjustment.table.tempDeposit" text="Temporary Deposit" /></th>
																<fmt:formatNumber var="tempDepAmnt" value="${command.refundAndAdjustmentDTO.tempDepAmnt}" pattern="#"></fmt:formatNumber>
																<td class="text-center"><form:input name="" class="form-control " type="text" value="${tempDepAmnt}" readonly="true" id="secDepAmntId" path="" /></td>
																<fmt:formatNumber var="balTempDepAmnt" value="${command.adjustmentDto.balTempDepAmnt}" pattern="#"></fmt:formatNumber>
																<td class="text-center"><form:input name="" class="form-control " type="text" value="${balTempDepAmnt}" readonly="true" id="balTempDepAmnt" path="" /></td>
																<td class="text-center"><spring:message code="helpdesk.glcodeFor.tempDeposit" text="340800200" /></td>
																<td class="text-center"><spring:message code="helpdesk.descFor.tempDeposit" text="Other Temporary Deposit For Water And SEW Connection" /></td>

															</tr>
															<tr>
																<th class="text-center"><spring:message code="water.refundAdjustment.table.advanceExcess" text="Advance/Excess Payment Of Water Bill" /></th>

																<fmt:formatNumber var="excessAmnt" value="${command.refundAndAdjustmentDTO.excessAmnt}" pattern="#"></fmt:formatNumber>
																<td class="text-center"><form:input name="" class="form-control " type="text" value="${excessAmnt}" readonly="true" id="secDepAmntId" path="" /></td>
																<fmt:formatNumber var="balExcessAmnt" value="${command.adjustmentDto.balExcessAmnt}" pattern="#"></fmt:formatNumber>
																<td class="text-center"><form:input name="" class="form-control " type="text" value="${balExcessAmnt}" readonly="true" id="balExcessAmnt" path="" /></td>
																<td class="text-center"><spring:message code="helpdesk.glcodeFor.advanceExcessPayment" text="350410303" /></td>
																<td class="text-center"><spring:message code="helpdesk.descFor.advanceExcessPayment" text="Advance/Excess Payment Of Water Bills" /></td>

															</tr>

														</tbody>
													</table>
												</div>
												<div class="table-responsive clear">
													<table class="table table-striped table-bordered" id="searchRefund">
														<thead>
															<tr>
																<c:if test="${command.saveMode eq 'C'}">
																	<td align="center"><spring:message code="sor.select" text="Select" /></td>
																</c:if>
																<%-- <td align="center"><spring:message code="water.refundAdjustment.accountCode" text="Account Code" /></td> --%>
																<td align="center"><spring:message code="water.refundAdjustment.reason" text="Reason" /></td>
																<td align="center"><spring:message code="water.refundAdjustment.micrCode" text="MICR Code" /></td>
																<td align="center"><spring:message code="water.refundAdjustment.acNumber" text="Account Number" /></td>
																<td align="center"><spring:message code="water.refundAdjustment.bankName" text="Name Of Bank" /></td>
																<td align="center"><spring:message code="water.refundAdjustment.firstRemarkByAeww" text="First Remark By AEWW" /></td>
																<td align="center"><spring:message code="" text="Sanction Number" /></td>
																<td align="center"><spring:message code="" text="Sanction Date" /></td>
																<td align="center"><spring:message code="" text="Sanction Authority" /></td>
																<td align="center"><spring:message code="water.refundAdjustment.branchName" text="Name Of Branch" /></td>
																<td align="center"><spring:message code="water.refundAdjustment.secondRemarkByAeww" text="Second Remark By AEWW" /></td>
																<td align="center"><spring:message code="" text="340200101" /></td>
																<td align="center"><spring:message code="" text="340800200" /></td>
																<td align="center"><spring:message code="" text="350410303" /></td>
															</tr>
														</thead>
														<tbody>
															<c:if test="${not empty command.refundDTO}">
																<c:forEach items="${command.refundDTO}" var="refund" varStatus="status">
																	<tr>
																		<%-- <td align="center">${refund.depAccCode}</td> --%>
																		<td align="center">${refund.reasonOfRefund}</td>
																		<td align="center">${refund.micrCode}</td>
																		<td align="center">${refund.accountNo}</td>
																		<td align="center">${refund.bankName}</td>
																		<td align="center">${refund.firstRemark}</td>
																		<td align="center">${refund.sanctionNo}</td>
																		<%-- <td align="center">${refund.sanctionDate}</td> --%>
																		<td align="center"><fmt:formatDate type="date" value="${refund.sanctionDate}" pattern="dd-MM-yyyy" /></td>
																		<td align="center">${refund.sanctionAuthority}</td>
																		<td align="center">${refund.branchName}</td>
																		<td align="center">${refund.secondRemark}</td>
																		<fmt:formatNumber var="refundSecDepAmnt" value="${refund.refundSecDepAmnt}" pattern="#"></fmt:formatNumber>
																		<td align="center">${refundSecDepAmnt}</td>
																		<fmt:formatNumber var="refundTempDepAmnt" value="${refund.refundTempDepAmnt}" pattern="#"></fmt:formatNumber>
																		<td align="center">${refundTempDepAmnt}</td>
																		<fmt:formatNumber var="refundExcessAmnt" value="${refund.refundExcessAmnt}" pattern="#"></fmt:formatNumber>
																		<td align="center">${refundExcessAmnt}</td>
																	</tr>
																</c:forEach>
															</c:if>
														</tbody>
														<%-- <tfoot align="right">
															<tr>
																<th colspan="11" class="text-right padding-top-10"><spring:message code="" text="Total" /></th>
																<th></th>
															</tr>
														</tfoot> --%>
													</table>

												</div>

											</div>
										</div>

									</div>
								</div>

								<!--Refund End  -->
							</div>
							<div id="additionalChargesIds"></div>
						</div>
					</form:form>
					<!-- Form  End -->
				</div>
			</div>
		</div>
	</div>
</div>
