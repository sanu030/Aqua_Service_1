<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/file-upload.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/water/complaintWaterPressure.js"></script>
<script type="text/javascript" src="js/workflow/chekerAction.js"></script>

<div id="validationDiv">
	<!-- Start Content here -->
	<apptags:breadcrumb></apptags:breadcrumb>
	<div class="content">
		<div class="widget">
			<div class="widget-header">
				<h2>Complaint About Water Pressure</h2>
				<apptags:helpDoc url="ComplaintWaterPressure.html"></apptags:helpDoc>
			</div>
			<div class="widget-content padding">
				<div class="mand-label clearfix">
					<span><spring:message code="water.fieldwith" /> <i class="text-red-1">*</i> <spring:message code="water.ismandtry" /> </span>
				</div>
				<form:form action="ComplaintWaterPressure.html" class="form-horizontal form" name="complaintWaterPressure" id="complaintWaterPressure">
					<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv" style="display: none;"></div>
					<jsp:include page="/jsp/tiles/validationerror.jsp" />
					<input type="hidden" id="slumOrNonSlum" value="${command.requestRTSDto.rtsDto.slumOrNonSlum}" />
					<input type="hidden" id="saveMode" value="${command.saveMode}" />

					<div id="printDiv">
						<div class="panel-group accordion-toggle" id="accordion_single_collapse">



							<div class="accordion-toggle">
								<h4 class="margin-top-0 margin-bottom-10 panel-title">
									<a data-toggle="collapse" href="#Applicant"><spring:message code="applicantinfo.label.header" /></a>
								</h4>
								<div class="panel-collapse collapse in" id="Applicant">
									<div class="form-group">
										<label class="col-sm-2 control-label required-control" for="applicantTitle"><spring:message code="applicantinfo.label.title" /></label>
										<c:set var="baseLookupCode" value="TTL" />
										<apptags:lookupField items="${command.getLevelData(baseLookupCode)}" path="requestRTSDto.rtsDto.applicantTitle" cssClass="form-control" hasChildLookup="false" hasId="true" showAll="false" disabled="true" selectOptionLabelCode="applicantinfo.label.select" isMandatory="true" />
										<label class="col-sm-2 control-label required-control" for="firstName"><spring:message code="applicantinfo.label.firstname" /></label>
										<div class="col-sm-4">
											<form:input name="" type="text" class="form-control hasNameClass hasNoSpace" readonly="true" path="requestRTSDto.rtsDto.applicantFirstName" id="firstName" maxlength="50" data-rule-required="true"></form:input>
										</div>
									</div>
									<div class="form-group">
										<label class="col-sm-2 control-label" for="middleName"><spring:message code="applicantinfo.label.middlename" /></label>
										<div class="col-sm-4">
											<form:input name="" type="text" class="form-control hasNameClass hasNoSpace" readonly="true" path="requestRTSDto.rtsDto.applicantMiddleName" id="middleName" maxlength="50"></form:input>
										</div>
										<label class="col-sm-2 control-label required-control " for="lastName"><spring:message code="applicantinfo.label.lastname" /></label>
										<div class="col-sm-4">
											<form:input name="" type="text" class="form-control hasNameClass hasNoSpace" readonly="true" path="requestRTSDto.rtsDto.applicantLastName" id="lastName" data-rule-required="true" maxlength="50"></form:input>
										</div>
									</div>
									<div class="form-group">
										<label class="col-sm-2 control-label required-control" for="middleName"><spring:message code="" text="Application Type" /></label>
										<c:set var="baseLookupCode" value="ATY" />
										<apptags:lookupField items="${command.getLevelData(baseLookupCode)}" path="requestRTSDto.rtsDto.applicationType" cssClass="form-control" hasChildLookup="false" hasId="true" showAll="false" disabled="true" selectOptionLabelCode="applicantinfo.label.select" isMandatory="true" />

									</div>

									<div class="form-group">
										<label class="col-sm-2 control-label required-control"><spring:message code="applicantinfo.label.mobile" /></label>
										<div class="col-sm-4">
											<form:input name="" type="text" class="form-control hasMobileNo" readonly="true" maxlength="10" path="requestRTSDto.rtsDto.mobileNo" id="mobileNo" data-rule-required="true"></form:input>
										</div>

										<label class="col-sm-2 control-label required-control"><spring:message code="applicantinfo.label.email" /></label>
										<div class="col-sm-4">
											<form:input name="" type="text" class="form-control hasemailclass" readonly="true" path="requestRTSDto.rtsDto.emailId" id="emailId" data-rule-required="true"></form:input>
										</div>
									</div>

									<div class="form-group">
										<label class="col-sm-2 control-label required-control"><spring:message code="" text="CCN" /></label>
										<div class="col-sm-4">
											<form:input name="" type="text" class="form-control" data-rule-required="true" path="requestRTSDto.rtsDto.csCcn" id="csCcn" maxlength="10" onchange="getCcnDetails(this)" readonly="true"></form:input>
										</div>

										<label class="col-sm-2 control-label "><spring:message code="prop.number" /></label>
										<div class="col-sm-4">
											<form:input name="" type="text" class="form-control" path="requestRTSDto.csmrInfo.pmPropNo" id="propertyNumber" maxlength="15" readonly="true"></form:input>
										</div>
									</div>
									
									<div class="form-group">
										<label class="col-sm-2 control-label"><spring:message code="" text="Binder" /></label>
										<div class="col-sm-4">
											<form:input name="" type="text" class="form-control" path="requestRTSDto.csmrInfo.csCodDwzId2" id="binder" disabled="true"></form:input>
										</div>

										<label class="col-sm-2 control-label"><spring:message code="" text="Folio"/></label>
										<div class="col-sm-4">
											<form:input name="" type="text" class="form-control" path="requestRTSDto.csmrInfo.csCodDwzId3" id="folio" disabled="true"></form:input>
										</div>
									</div>

									<h4>Site Address Details</h4>
									<div class="form-group">

										<label for="" class="col-sm-2 control-label">Building Name<span class="mand">*</span></label>
										<div class="col-sm-4">
											<form:input name="" id="buildIngName" class="form-control" type="text" maxlength="50" value="" path="requestRTSDto.csmrInfo.address.csAddressLine1" disabled="true" />
										</div>
										<label for="" class="col-sm-2 control-label">Plot Number<span class="mand">*</span></label>
										<div class="col-sm-4">
											<form:input name="" class="form-control" id="plotNo" maxlength="50" type="text" value="" path="requestRTSDto.csmrInfo.address.csAddressLine2" disabled="true" />
										</div>
									</div>
									<div class="form-group">

										<label for="" class="col-sm-2 control-label">Street Name<span class="mand">*</span></label>
										<div class="col-sm-4">
											<form:input name="" class="form-control" id="streetName" maxlength="50" type="text" value="" path="requestRTSDto.csmrInfo.address.csAddressLine3" disabled="true" />
										</div>

										<label for="" class="col-sm-2 control-label">Area</label>
										<div class="col-sm-4">
											<form:input name="" class="form-control" id="areaName" maxlength="50" type="text" value="" path="requestRTSDto.csmrInfo.address.csAddressLine4" disabled="true" />
										</div>
									</div>
									<div class="form-group">

										<label for="" class="col-sm-2 control-label">Pin Code<span class="mand">*</span></label>
										<div class="col-sm-4">
											<form:input name="" class="form-control hasNumber" id="pinCode" maxlength="6" type="text" value="" path="requestRTSDto.csmrInfo.address.csPinCode" disabled="true" />
										</div>
									</div>


									<h4>Billing Address Details</h4>

									<div class="form-group">

										<label for="" class="col-sm-2 control-label">Building Name<span class="mand">*</span></label>
										<div class="col-sm-4">
											<form:input name="" class="form-control" id="bmBuildIngName" maxlength="50" type="text" value="" path="requestRTSDto.csmrInfo.address.csPostalAddressLine1" disabled="true" />
										</div>
										<label for="" class="col-sm-2 control-label">Plot Number<span class="mand">*</span></label>
										<div class="col-sm-4">
											<form:input name="" class="form-control" id="bmPlotNo" maxlength="50" type="text" value="" path="requestRTSDto.csmrInfo.address.csPostalAddressLine2" disabled="true" />
										</div>

									</div>
									<div class="form-group">

										<label for="" class="col-sm-2 control-label">Street Name<span class="mand">*</span></label>
										<div class="col-sm-4">
											<form:input name="" class="form-control" id="bmStreetName" maxlength="50" type="text" value="" path="requestRTSDto.csmrInfo.address.csPostalAddressLine3" disabled="true" />
										</div>
										<label for="" class="col-sm-2 control-label">Area</label>
										<div class="col-sm-4">
											<form:input name="" class="form-control" id="bmAreaName" maxlength="50" type="text" value="" path="requestRTSDto.csmrInfo.address.csPostalAddressLine4" disabled="true" />
										</div>

									</div>
									<div class="form-group">

										<label for="" class="col-sm-2 control-label">Pin Code<span class="mand">*</span></label>
										<div class="col-sm-4">
											<form:input name="" class="form-control hasNumber" id="bmPinCode" maxlength="6" type="text" value="" path="requestRTSDto.csmrInfo.address.csPostalPinCode" disabled="true" />
										</div>
									</div>



									<div class="form-group">
										<table class="table table-striped table-bordered" style="width: 100%" id="complaintWaterPressureTable">
											<thead>
												<tr>
													<th width="5%"><spring:message code="" text="Sr. No" /></th>
													<th width="40%"><spring:message code="" text="Description" /></th>
													<th width="10%" class="text-center"><spring:message code="" text="Action" /></th>
												</tr>
											</thead>
											<tbody>
												<tr>
													<th>1</th>
													<td><spring:message code="" text="There is a temporary fluctuation in pressure in that area." /></td>
													<td class="text-center vertical-align-middle"><form:checkbox path="requestRTSDto.complaintWPDTO.condtn1" value="Y/1" id="condNo1" /></td>
												</tr>
												<tr>
													<th>2</th>
													<td><spring:message code="" text="Due to water cut declare by BMC" /></td>
													<td class="text-center vertical-align-middle"><form:checkbox path="requestRTSDto.complaintWPDTO.condtn2" value="Y/2" id="condNo2" /></td>
												</tr>
												<tr>
													<th>3</th>
													<td><spring:message code="" text="Due to Operation and Maintenance work in that area" /></td>
													<td class="text-center vertical-align-middle"><form:checkbox path="requestRTSDto.complaintWPDTO.condtn3" value="Y/3" id="condNo3" /></td>
												</tr>

												<tr>
													<th>4</th>
													<td><spring:message code="" text="Already  P-form issued to overcome the short supply issue" /></td>
													<td class="text-center vertical-align-middle"><form:checkbox path="requestRTSDto.complaintWPDTO.condtn4" value="Y/4" id="condNo4" /></td>
												</tr>
												<tr>
													<th>5</th>
													<td><spring:message code="" text="Site inspected And supply was found normal.(45 lpcd)" /></td>
													<td class="text-center vertical-align-middle"><form:checkbox path="requestRTSDto.complaintWPDTO.condtn5" value="Y/5" id="condNo5" /></td>
												</tr>
												<tr>
													<th>6</th>
													<td><spring:message code="" text="Site inspected And supply was found normal.(90 lpcd)" /></td>
													<td class="text-center vertical-align-middle"><form:checkbox path="requestRTSDto.complaintWPDTO.condtn6" value="Y/6" id="condNo6" /></td>
												</tr>
												<tr>
													<th>7</th>
													<td><spring:message code="" text="Site inspected And supply was found normal.(135 lpcd)" /></td>
													<td class="text-center vertical-align-middle"><form:checkbox path="requestRTSDto.complaintWPDTO.condtn7" value="Y/7" id="condNo7" /></td>
												</tr>
												<tr>
													<th>8</th>
													<td><spring:message code="" text="Pressure is found normal." /></td>
													<td class="text-center vertical-align-middle"><form:checkbox path="requestRTSDto.complaintWPDTO.condtn8" value="Y/8" id="condNo8" /></td>
												</tr>
												<tr>
													<th>9</th>
													<td><spring:message code="" text="Action initiated by department" /></td>
													<td class="text-center vertical-align-middle"><form:checkbox path="requestRTSDto.complaintWPDTO.condtn9" value="Y/9" id="condNo9" /></td>
												</tr>
												<tr>
													<th>10</th>
													<td><spring:message code="" text="You are requested to come forward for the enlargement of the connection" /></td>
													<td class="text-center vertical-align-middle"><form:checkbox path="requestRTSDto.complaintWPDTO.condtn10" value="Y/10" id="condNo10" /></td>
												</tr>
												<tr>
													<th>11</th>
													<td><spring:message code="" text="You are requested to come forward for the separate connection" /></td>
													<td class="text-center vertical-align-middle"><form:checkbox path="requestRTSDto.complaintWPDTO.condtn11" value="Y/11" id="condNo11" /></td>
												</tr>
												<tr>
													<th>12</th>
													<td><spring:message code="" text="You are requested to come forward for the auxiliary tank and pumping arrangement" /></td>
													<td class="text-center vertical-align-middle"><form:checkbox path="requestRTSDto.complaintWPDTO.condtn12" value="Y/12" id="condNo12" /></td>
												</tr>
												<tr>
													<th>13</th>
													<td><spring:message code="" text="During inspection your premise found close and complaint could not be verified" /></td>
													<td class="text-center vertical-align-middle"><form:checkbox path="requestRTSDto.complaintWPDTO.condtn13" value="Y/13" id="condNo13" /></td>
												</tr>
												<tr>
													<th>14</th>
													<td><spring:message code="" text="Your service pipes are buried and you are requested to expose the same and show near municipal limit" /></td>
													<td class="text-center vertical-align-middle"><form:checkbox path="requestRTSDto.complaintWPDTO.condtn14" value="Y/14" id="condNo14" /></td>
												</tr>

												<tr>
													<th>15</th>
													<td><spring:message code="" text="The proposal for laying new water main/enlargement of water main is initiated for improvement in that area" /></td>
													<td class="text-center vertical-align-middle"><form:checkbox path="requestRTSDto.complaintWPDTO.condtn15" value="Y/15" id="condNo15" /></td>
												</tr>
												<tr>
													<th>16</th>
													<td><spring:message code="" text="You are requested to expose and show the water meter so as to check the same" /></td>
													<td class="text-center vertical-align-middle"><form:checkbox path="requestRTSDto.complaintWPDTO.condtn16" value="Y/16" id="condNo16" /></td>
												</tr>
												<tr>
													<th>17</th>
													<td><spring:message code="" text="Leakage observed on internal service pipe same should be rectified by connection holder through agency of license plumber" /></td>
													<td class="text-center vertical-align-middle"><form:checkbox path="requestRTSDto.complaintWPDTO.condtn17" value="Y/17" id="condNo17" /></td>
												</tr>
												<tr>
													<th>18</th>
													<td><spring:message code="" text="The location mentioned din the complained could not be traced. please contact Landline / Mobile" /> <form:input path="requestRTSDto.complaintWPDTO.text1" id="textBox1" /> <spring:message code="" text=" for joint site inspection" /></td>
													<td class="text-center vertical-align-middle"><form:checkbox path="requestRTSDto.complaintWPDTO.condtn18" value="Y/18" id="condNo18" /></td>
												</tr>
												<tr>
													<th>19</th>
													<td><spring:message code="" text="Water connection granted in GWP,  is found extended inside rooms. Restore the same" /></td>
													<td class="text-center vertical-align-middle"><form:checkbox path="requestRTSDto.complaintWPDTO.condtn19" value="Y/19" id="condNo19" /></td>
												</tr>
												<tr>
													<th>20</th>
													<td><spring:message code="" text="Water connection granted in GWP,  is found extended inside hutment. Restore the same" /></td>
													<td class="text-center vertical-align-middle"><form:checkbox path="requestRTSDto.complaintWPDTO.condtn20" value="Y/20" id="condNo20" /></td>
												</tr>
												<tr>
													<th>21</th>
													<td><spring:message code="" text="Water connection granted in common suction tank,  you are requested to check internal fittings and pipes of distribution system through agency of license plumber" /></td>
													<td class="text-center vertical-align-middle"><form:checkbox path="requestRTSDto.complaintWPDTO.condtn21" value="Y/21" id="condNo21" /></td>
												</tr>
												<tr>
													<th>22</th>
													<td><form:textarea path="requestRTSDto.complaintWPDTO.adc1" id="textBox2" /></td>
													<td class="text-center vertical-align-middle"><form:checkbox path="requestRTSDto.complaintWPDTO.condtn22" value="Y/22" id="condNo22" /></td>
												</tr>
											</tbody>
										</table>
									</div>

									<c:if test="${not empty command.remarkList}">
										<h4>Remarks</h4>

										<div class="form-group margin-top-20" id="remarkId">
											<c:forEach var="remarks" items="${command.remarkList}" varStatus="status">
												<div class="form-group">
													<label for="" class="col-sm-2 control-label "><spring:message code="" text="${command.desgnNameList[status.index]} Remark" /></label>
													<div class="col-sm-10">
														<input type="text" value="${command.remarkList[status.index]}" class="form-control margin-bottom-5" readonly="readonly" />
													</div>
												</div>
											</c:forEach>
										</div>
									</c:if>
								</div>
							</div>
						</div>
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

						<c:if test="${!hideRejection}">
							<c:set var="radioButtonsRequired" value="${radioButtonsRequired},Reject" />
							<c:set var="radioButtonsRequiredVal" value="${radioButtonsRequiredVal},REJECTED" />
						</c:if>
						<c:if test="${hideSendback}">
							<c:set var="radioButtonsRequired" value="${radioButtonsRequired},Send Back" />
							<c:set var="radioButtonsRequiredVal" value="${radioButtonsRequiredVal},SEND_BACK" />
						</c:if>

						<div class="panel-body">
							<div class="form-group">
								<apptags:radio cssClass="addInfo" radioLabel="${radioButtonsRequired}" radioValue="${radioButtonsRequiredVal}" labelCode="work.estimate.approval.decision" path="workflowActionDto.decision" changeHandler="loadDataBasedOnDecision(this)"></apptags:radio>
							</div>
							<%---------------------------------SendBack option----------------------------------------%>

							<div id="sendBack">
								<div class="form-group">
									<label class="col-sm-2 control-label" for="ownershiptype"><spring:message code="workflow.checkAct.event" /></label>
									<div class="col-sm-4">
										<form:select path="" class="form-control" id="serverEvent" onchange="loadAllEmpBasedOnEvent(this)">
											<form:option value="0">Select Event</form:option>
											<c:forEach items="${command.getWorkflowEventEmpList()}" var="lookUp" varStatus="key">
												<form:option value="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
											</c:forEach>
										</form:select>
									</div>
									<div id="sendBackEmp">
										<label class="col-sm-2 control-label" for="ownershiptype"><spring:message code="workflow.checkAct.emp" /></label>
										<div class="col-sm-4">
											<form:select path="workflowActionDto.sendBackToEmployee" class="form-control" multiple="multiple" id="eventEmp">
												<c:forEach items="${command.getCheckActMap()}" var="entry" varStatus="key">
													<form:option value="${entry.key}">${entry.value}</form:option>
												</c:forEach>
											</form:select>
										</div>
									</div>
								</div>
							</div>

							<%---------------------------------Common Comment----------------------------------------%>

							<form:hidden id="selectedServerEvent" path="" value="${command.workflowActionDto.sendBackToGroup}_${command.workflowActionDto.sendBackToLevel}" />
						</div>


						<%-- 	<div class="form-group padding-top-20">
							<apptags:textArea labelCode="workflow.checkAct.remark" path="workflowActionDto.comments" isMandatory="true" cssClass="mandColorClass comment" maxlegnth="200" />
						</div> --%>

					</div>

					<div id="buttDiv">
						<%-- 	<apptags:CheckerActionForNewWater hideForward="true" hideSendback="true" hideRejection="true"></apptags:CheckerActionForNewWater> --%>

						<div class="text-center">
							<c:choose>
								<c:when test="${command.approvedBy eq 'AEWW' }">
									<button type="button" class="btn btn-blue-2" onclick="finalApprovalApplication(this)" id="submitdiv">
										<spring:message code="water.btn.submit" />
									</button>
								</c:when>
								<c:otherwise>
									<button type="button" class="btn btn-blue-2" onclick="proceed(this)" id="submitdiv">
										<spring:message code="water.btn.submit" />
									</button>
								</c:otherwise>
							</c:choose>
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
	</div>
</div>