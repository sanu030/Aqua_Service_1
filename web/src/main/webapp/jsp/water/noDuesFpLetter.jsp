<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/water/noDuesFpletter.js"></script>

<apptags:breadcrumb></apptags:breadcrumb>
<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>
				<spring:message code="" text="FP-Letter" />
			</h2>
			<div class="additional-btn">
				<a href="#" data-toggle="tooltip" data-original-title="Help"><strong class="fa fa-question-circle fa-lg"></strong><span class="hide"><spring:message code="water.Help" /></span></a>
			</div>
		</div>
		<div class="widget-content padding">
			<div class="mand-label clearfix">
				<span><spring:message code="water.fieldwith" /><i class="text-red-1">*</i> <spring:message code="water.ismandtry" /> </span>
			</div>

			<form:form action="NonSlumFPLetter.html" method="post" class="form-horizontal" name="" id="NonSlumFpLetterId">
				<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv" style="display: none;"></div>
				<jsp:include page="/jsp/tiles/validationerror.jsp" />
				<h4>
					<spring:message code="" text="FP-Latter"></spring:message>
				</h4>
				<!-- table Start -->
				<form:hidden path="fpLetterDto.idnId" id="idnId" />
				<form:hidden path="saveMode" id="saveMode" />
				<input type="hidden" id="designation" value="${userSession.employee.designation.dsgshortname}">
				<table class="table table-bordered">
					<tbody>
						<tr>
							<th>Applicant Name:</th>
							<td>${command.applicantDetailDto.applicantFirstName}&nbsp;${command.applicantDetailDto.applicantMiddleName}&nbsp;${command.applicantDetailDto.applicantLastName}</td>
							<th>IDN No.:</th>
							<td>${command.fpLetterDto.idnId}</td>
						</tr>
						<tr>
							<th>Application For Issuing No Dues Certificate At:</th>
							<td colspan="3">${command.siteAddress}</td>
							
						</tr>
					</tbody>
				</table>
				<div class="form-group margin-top-20"></div>
				<table class="table table-striped table-bordered" style="width: 100%" id="fpLetter">
					<thead>
						<tr>
							<th width="5%"><spring:message code="" text="Sr. No" /></th>
							<th width="40%"><spring:message code="" text="Description" /></th>
							<th width="10%" class="text-center"><spring:message code="" text="Action" /></th>
						</tr>
					</thead>
					<tbody>
						<%-- <tr>
								<th>1</th>
								<td width="40%"><spring:message code="water.nonSlumfpLetter.condNo1" text="" /></td>
								<td class="text-center vertical-align-middle"><form:checkbox path="fpLetterDto.condNo" value="Y/1" id="condNo1" /></td>
							</tr> --%>
						<c:choose>
							<c:when test="${command.fpLetterList eq null || empty command.fpLetterList}">
								<tr>
									<th>1</th>
									<td><spring:message code="water.noDuesFpLetter.condNo1" text="" /></td>
									<td class="text-center vertical-align-middle"><form:checkbox path="fpLetterDto.condNo" value="Y/1" id="condNo1" /></td>
								</tr>
								<tr>
									<th>2</th>
									<td><spring:message code="water.noDuesFpLetter.condNo2" text="" /></td>
									<td class="text-center vertical-align-middle"><form:checkbox path="fpLetterDto.condNo" value="Y/2" id="condNo2" /></td>
								</tr>
								<tr>
									<th>3</th>
									<td><spring:message code="water.noDuesFpLetter.condNo3" text="" /></td>
									<td class="text-center vertical-align-middle"><form:checkbox path="fpLetterDto.condNo" value="Y/3" id="condNo3" /></td>
								</tr>
								<tr>
									<th>4</th>
									<td><spring:message code="water.noDuesFpLetter.condNo4" text="" /></td>
									<td class="text-center vertical-align-middle"><form:checkbox path="fpLetterDto.condNo" value="Y/4" id="condNo4" /></td>
								</tr>
								<tr>
									<th>5</th>
									<td><form:textarea path="fpLetterDto.condTenTextBox" id="textBox5" rows="1" cols="200" maxlength="500" /></td>
									<td class="text-center vertical-align-middle"><form:checkbox path="fpLetterDto.condNo" value="Y/5" id="condNo5" /></td>
								</tr>
								<tr>
									<th>6</th>
									<td><form:textarea path="fpLetterDto.condElevenTextBox" id="textBox6" rows="1" cols="200" maxlength="500" /></td>
									<td class="text-center vertical-align-middle"><form:checkbox path="fpLetterDto.condNo" value="Y/6" id="condNo6" /></td>
								</tr>
								<tr>
									<th>7</th>
									<td><form:textarea path="fpLetterDto.condTwelveTextBox" id="textBox7" rows="1" cols="200" maxlength="500" /></td>
									<td class="text-center vertical-align-middle"><form:checkbox path="fpLetterDto.condNo" value="Y/7" id="condNo7" /></td>
								</tr>

								<tr>
									<th>8</th>
									<td><form:textarea path="fpLetterDto.condThirteenTextBox" id="textBox8" rows="1" cols="200" maxlength="500" /></td>
									<td class="text-center vertical-align-middle"><form:checkbox path="fpLetterDto.condNo" value="Y/8" id="condNo8" /></td>
								</tr>
								<tr>
									<th>9</th>
									<td><form:textarea path="fpLetterDto.condFourteenTextBox" id="textBox9" rows="1" cols="200" maxlength="500" /></td>
									<td class="text-center vertical-align-middle"><form:checkbox path="fpLetterDto.condNo" value="Y/9" id="condNo9" /></td>
								</tr>

							</c:when>
							<c:otherwise>
								<c:forEach var="link" varStatus="status" items="${command.fpLetterList}">
									<c:if test="${status.count eq 1 || status.count eq 2 || status.count eq 3 || status.count eq 4 }">
										<tr>
											<th>${status.count}</th>
											<td width="40%"><spring:message code="water.noDuesFpLetter.condNo${status.count}" text="" /></td>
											<td class="text-center vertical-align-middle"><form:checkbox path="fpLetterList[${status.count-1}].condNo" id="condNo${status.count}" value="${command.fpLetterList[status.count-1].isAvl}/${status.count}" /></td>
										</tr>
									</c:if>
									<c:if test="${status.count eq 5 || status.count eq 6 || status.count eq 7 || status.count eq 8 || status.count eq 9}">
										<tr>
											<th>${status.count}</th>
											<td><form:textarea path="fpLetterList[${status.count-1}].valDetails" id="textBox${status.count}" rows="1" cols="200" maxlength="500" /></td>
											<td class="text-center vertical-align-middle"><form:checkbox path="fpLetterList[${status.count-1}].condNo" value="${command.fpLetterList[status.count-1].isAvl}/${status.count}" id="condNo${status.count}" /></td>
										</tr>
									</c:if>


								</c:forEach>
							</c:otherwise>
						</c:choose>
						<tr>
						</tr>
					</tbody>
				</table>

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
				<!-- table end -->
				<apptags:CheckerActionForNewWater hideForward="true" hideUpload="true" hideRejection="true" hideSendback="true"></apptags:CheckerActionForNewWater>
				<div class="text-center margin-top-10">
					<button type="button" class="btn btn-success" title="Submit" onclick="saveNoDuesFpLetter(this)" id="submitBtn">
						<i class="fa fa-sign-out padding-right-5" aria-hidden="true"></i>
						<spring:message code="" text="Save FP Letter"></spring:message>
					</button>
					<button type="button" class="btn btn-danger" title="Submit" onclick="window.location.href='AdminHome.html'" id="backBtn">
						<i class="fa fa-chevron-circle-left padding-right-5" aria-hidden="true"></i>
						<spring:message code="" text="Back"></spring:message>
					</button>
				</div>
			</form:form>
		</div>
	</div>
</div>
