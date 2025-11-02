<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/water/nonSlumRejectionLetter.js"></script>
<script>
$(document).ready(function() {

	
	if($("#saveMode").val() == 'E'){
	$("#rejectionLetter tbody tr").each(function(i) {
		
		if($("#condNo" + i).val() == 'Y/'+ i){
			$("#condNo" + i).prop('checked', true);
		}else if ($("#condNo" + i).val() == 'N/'+ i){
		$("#condNo" + i).prop('checked', false);
	}
			});
	}
	$(window).bind("load", function() {
		$("#decision").hide();
		loadEmpRoles(this);
		});
	
});

</script>
<apptags:breadcrumb></apptags:breadcrumb>
<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>
				<spring:message code="" text="Rejection-Letter" />
			</h2>
			<div class="additional-btn">
				<a href="#" data-toggle="tooltip" data-original-title="Help"><strong class="fa fa-question-circle fa-lg"></strong><span class="hide"><spring:message code="water.Help" /></span></a>
			</div>
		</div>
		<div class="widget-content padding">
			<div class="mand-label clearfix">
				<span><spring:message code="water.fieldwith"/><i class="text-red-1">*</i> <spring:message code="water.ismandtry" /> </span>
			</div>
			<jsp:include page="/jsp/tiles/validationerror.jsp" />

			<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDivId" style="display: none;">
				<button type="button" class="close" onclick="closeOutErrBox()" aria-label="Close">
					<span aria-hidden="true">&times;</span>
				</button>
			</div>
			<form:form action="SlumNonSlumRejectionLetter.html" method="post" class="form-horizontal" name="" id="SlumNonSlumRejectionLetterId">
				<h4>
					<spring:message code="" text="Rejection-Letter"></spring:message>
				</h4>
				<!-- table Start -->
				<form:hidden path="tbWtSlumRejectionLetterDTO.idnId" id="idnId" />
				<form:hidden path="saveMode" id="saveMode" />
				<input type="hidden" id="designation" value="${userSession.employee.designation.dsgshortname}">
				<div>
					<table class="table table-striped table-bordered" style="width: 100%" id="rejectionLetter">
						<thead>
							<tr>
								<th width="5%"><spring:message code="" text="Sr. No" /></th>
								<th width="40%"><spring:message code="" text="Description" /></th>
								<th width="10%" class="text-center"><spring:message code="" text="Action" /></th>
							</tr>
						</thead>
						<tbody>
						<c:choose>
						<c:when test="${command.tbWtSlumRejectionLetterList eq null || empty command.tbWtSlumRejectionLetterList}">
						<tr>
								<th>1</th>
								<td width="40%"><spring:message code="water.nonSlumRejectionLetter.condNo1" text="" /></td>
								<td class="text-center vertical-align-middle"><form:checkbox path="tbWtSlumRejectionLetterDTO.condNo" value="Y/1" id="condNo1" /></td>
							</tr>
							<tr>
								<th>2</th>
								<td><spring:message code="water.nonSlumRejectionLetter.condNo2" text="" /></td>
								<td class="text-center vertical-align-middle"><form:checkbox path="tbWtSlumRejectionLetterDTO.condNo" value="Y/2" id="condNo2"/></td>
							</tr>
							<tr>
								<th>3</th>
								<td><spring:message code="water.nonSlumRejectionLetter.condNo3" text="" /></td>
								<td class="text-center vertical-align-middle"><form:checkbox path="tbWtSlumRejectionLetterDTO.condNo" value="Y/3" id="condNo3"/></td>
							</tr>
							<tr>
								<th>4</th>
								<td><spring:message code="water.nonSlumRejectionLetter.condNo4" text="" /> <form:input path="tbWtSlumRejectionLetterDTO.condFourTextBoxOne" id="condFourTextBoxOne" maxlength="10" />
								<spring:message code="water.nonSlumRejectionLetter.condNo4.1" text="" /> <form:input path="tbWtSlumRejectionLetterDTO.condFourTextBoxTwo" id="condFourTextBoxTwo" maxlength="10" />
								<spring:message code="water.nonSlumRejectionLetter.condNo4.2" text="" /> <form:input path="tbWtSlumRejectionLetterDTO.condFourTextBoxThree" id="condFourTextBoxThree" maxlength="10" />
								<spring:message code="water.nonSlumRejectionLetter.condNo4.3" text="" /></td>
								<td class="text-center vertical-align-middle"><form:checkbox path="tbWtSlumRejectionLetterDTO.condNo" value="Y/4" id="condNo4"/></td>
							</tr>
							<tr>
								<th>5</th>
								<td><spring:message code="water.nonSlumRejectionLetter.condNo5" text="" /></td>
								<td class="text-center vertical-align-middle"><form:checkbox path="tbWtSlumRejectionLetterDTO.condNo" value="Y/5" id="condNo5"/></td>
							</tr>
							<tr>
								<th>6</th>
								<td><spring:message code="water.nonSlumRejectionLetter.condNo6" text="" /></td>
								<td class="text-center vertical-align-middle"><form:checkbox path="tbWtSlumRejectionLetterDTO.condNo" value="Y/6" id="condNo6"/></td>
							</tr>
							<tr>
								<th>7</th>
								<td><spring:message code="water.nonSlumRejectionLetter.condNo7" text="" /></td>
								<td class="text-center vertical-align-middle"><form:checkbox path="tbWtSlumRejectionLetterDTO.condNo" value="Y/7" id="condNo7"/></td>
							</tr>
							<tr>
								<th>8</th>
								<td><spring:message code="water.nonSlumRejectionLetter.condNo8" text="" /></td>
								<td class="text-center vertical-align-middle"><form:checkbox path="tbWtSlumRejectionLetterDTO.condNo" value="Y/8" id="condNo8"/></td>
							</tr>
							<tr>
								<th>9</th>
								<td><spring:message code="water.nonSlumRejectionLetter.condNo9" text="" /></td>
								<td class="text-center vertical-align-middle"><form:checkbox path="tbWtSlumRejectionLetterDTO.condNo" value="Y/9" id="condNo9"/></td>
							</tr>
							<tr>
								<th>10</th>
								<td><spring:message code="water.nonSlumRejectionLetter.condNo10" text="" /></td>
								<td class="text-center vertical-align-middle"><form:checkbox path="tbWtSlumRejectionLetterDTO.condNo" value="Y/10" id="condNo10"/></td>
							</tr>
							<tr>
								<th>11</th>
								<td><form:textarea path="tbWtSlumRejectionLetterDTO.condTextEleven" id="condNineTextEleven" rows="1" cols="200" maxlength="500" /></td>
								<td class="text-center vertical-align-middle"><form:checkbox path="tbWtSlumRejectionLetterDTO.condNo" value="Y/11" id="condNo11"/></td>
							</tr>
							<tr>
								<th>12</th>
								<td><form:textarea path="tbWtSlumRejectionLetterDTO.condTextTwelve" id="condNineTextTwelve" rows="1" cols="200" maxlength="500" /></td>
								<td class="text-center vertical-align-middle"><form:checkbox path="tbWtSlumRejectionLetterDTO.condNo" value="Y/12" id="condNo12"/></td>
							</tr>
								<tr>
								<th>13</th>
								<td><form:textarea path="tbWtSlumRejectionLetterDTO.condTextThirteen" id="condNineTextThirteen" rows="1" cols="200" maxlength="500" /></td>
								<td class="text-center vertical-align-middle"><form:checkbox path="tbWtSlumRejectionLetterDTO.condNo" value="Y/13" id="condNo13"/></td>
							</tr>
								<tr>
								<th>14</th>
								<td><form:textarea path="tbWtSlumRejectionLetterDTO.condTextFourteen" id="condNineTextFourteen" rows="1" cols="200" maxlength="500" /></td>
								<td class="text-center vertical-align-middle"><form:checkbox path="tbWtSlumRejectionLetterDTO.condNo" value="Y/14" id="condNo14"/></td>
							</tr>
						
						</c:when>
						<c:otherwise>
						<c:forEach var="link" varStatus="status" items="${command.tbWtSlumRejectionLetterList}">
						<c:if test="${status.count eq 1 || status.count eq 2 || status.count eq 3 || status.count eq 5 || status.count eq 6 || status.count eq 7 || status.count eq 8 || status.count eq 9 || status.count eq 10 }">
							<tr>
								<th>${status.count}</th>
								<td width="40%"><spring:message code="water.nonSlumRejectionLetter.condNo${status.count}" text="" /></td>
								<td class="text-center vertical-align-middle"><form:checkbox path="tbWtSlumRejectionLetterList[${status.count-1}].condNo" id="condNo${status.count}" value="${command.tbWtSlumRejectionLetterList[status.count-1].isAvl}/${status.count}"/></td>
							</tr>
						</c:if>						
						<c:if test="${status.count eq 4}">
						<tr>
								<th>${status.count}</th>
								<td><spring:message code="water.nonSlumRejectionLetter.condNo${status.count}" text="" /> <form:input path="tbWtSlumRejectionLetterList[${status.count-1}].var1" id="condFourTextBoxOne" maxlength="10" />
								<spring:message code="water.nonSlumRejectionLetter.condNo4.1" text="" /> <form:input path="tbWtSlumRejectionLetterList[${status.count-1}].var2" id="condFourTextBoxTwo" maxlength="10" />
								<spring:message code="water.nonSlumRejectionLetter.condNo4.2" text="" /> <form:input path="tbWtSlumRejectionLetterList[${status.count-1}].var3" id="condFourTextBoxThree" maxlength="10" />
								<spring:message code="water.nonSlumRejectionLetter.condNo4.3" text="" /></td>
								<td class="text-center vertical-align-middle"><form:checkbox path="tbWtSlumRejectionLetterList[${status.count-1}].condNo" value="${command.tbWtSlumRejectionLetterList[status.count-1].isAvl}/${status.count}" id="condNo${status.count}"/></td>
							</tr>
						</c:if>
						<c:if test="${status.count eq 11 || status.count eq 12 || status.count eq 13 || status.count eq 14}">
						<tr>
								<th>${status.count}</th>
								<td><form:textarea path="tbWtSlumRejectionLetterList[${status.count-1}].valDetails" id="condNineTextEleven" rows="1" cols="200" maxlength="500" /></td>
								<td class="text-center vertical-align-middle"><form:checkbox path="tbWtSlumRejectionLetterList[${status.count-1}].condNo" value="${command.tbWtSlumRejectionLetterList[status.count-1].isAvl}/${status.count}" id="condNo${status.count}"/></td>
							</tr>
						</c:if>
						
							
						</c:forEach>
						</c:otherwise>
						</c:choose>
								<tr>
							</tr>
						</tbody>
					</table>
				</div>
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
				<c:choose>
				<c:when test="${userSession.employee.designation.dsgshortname eq 'AEWW'}">
				<apptags:CheckerActionForNewWater hideForward="true"  hideUpload="true" hideRejection="true" hideApprove="true"></apptags:CheckerActionForNewWater>
				</c:when>
				<c:otherwise>
				<apptags:CheckerActionForNewWater hideForward="true"  hideUpload="true" hideFinalRejection="true"  hideApprove="true"></apptags:CheckerActionForNewWater>
				</c:otherwise>
				</c:choose>
					
				
				<div class="text-center margin-top-10">
			
					<button type="button" class="btn btn-success" title="Submit" onclick="saveNonSlumRejectionLetter(this)" id="submitBtn">
						<i class="fa fa-sign-out padding-right-5" aria-hidden="true"></i>
						<spring:message code="" text="Save Rejection Letter"></spring:message>
					</button>

					<button type="button" class="btn btn-danger" title="Submit" onclick="back()" id="backBtn">
						<i class="fa fa-chevron-circle-left padding-right-5" aria-hidden="true"></i>
						<spring:message code="" text="Back"></spring:message>
					</button>
					<%-- <apptags:backButton  url="AdminHome.html"></apptags:backButton> --%>
				</div>
			</form:form>
		</div>
	</div>
</div>
<script>
$("#decision").hide();
</script>
