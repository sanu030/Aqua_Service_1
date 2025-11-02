<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/water/nonSlumFpLetter.js"></script>
<script type="text/javascript" src="js/water/slumFpLetter.js"></script>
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
			<jsp:include page="/jsp/tiles/validationerror.jsp" />
			<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDivId" style="display: none;">
				<button type="button" class="close" onclick="closeOutErrBox()" aria-label="Close">
					<span aria-hidden="true">&times;</span>
				</button>
			</div>
			
			<form:form action="NonSlumFPLetter.html" method="post" class="form-horizontal" name="" id="NonSlumFpLetterId">
			<c:if test="${command.connType eq 'N'}">
				<h4>
					<spring:message code="" text="FP-Letter"></spring:message>
				</h4>
				<!-- table Start -->
				<form:hidden path="fpLetterDto.idnId" id="idnId" />					
				<form:hidden path="saveMode" id="saveMode" />
				<input type="hidden" id="designation" value="${userSession.employee.designation.dsgshortname}">
				<div>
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
				<div class="form-group margin-top-20" >
				</div>
				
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
								<td><spring:message code="water.nonSlumfpLetter.condNo2" text="" /></td>
								<td class="text-center vertical-align-middle"><form:checkbox path="fpLetterDto.condNo" value="Y/1" id="condNo1" /></td>
							</tr>
							<tr>
								<th>2</th>
								<td><spring:message code="water.nonSlumfpLetter.condNo3" text="" /> <spring:message code="water.nonSlumfpLetter.condNo3.1" text="" /></td>
								<td class="text-center vertical-align-middle"><form:checkbox path="fpLetterDto.condNo" value="Y/2" id="condNo2" /></td>
							</tr>
							<tr>
								<th>3</th>
								<td><spring:message code="water.nonSlumfpLetter.condNo4" text="" /></td>
								<td class="text-center vertical-align-middle"><form:checkbox path="fpLetterDto.condNo" value="Y/3" id="condNo3" /></td>
							</tr>
							<tr>
								<th>4</th>
								<td><spring:message code="water.nonSlumfpLetter.condNo5" text="" /></td>
								<td class="text-center vertical-align-middle"><form:checkbox path="fpLetterDto.condNo" value="Y/4" id="condNo4" /></td>
							</tr>
							<tr>
								<th>5</th>
								<td><spring:message code="water.nonSlumfpLetter.condNo6" text="" /></td>
								<td class="text-center vertical-align-middle"><form:checkbox path="fpLetterDto.condNo" value="Y/5" id="condNo5" /></td>
							</tr>
							<tr>
								<th>6</th>
								<td><spring:message code="water.nonSlumfpLetter.condNo7" text="" /></td>
								<td class="text-center vertical-align-middle"><form:checkbox path="fpLetterDto.condNo" value="Y/6" id="condNo6" /></td>
							</tr>
							<tr>
								<th>7</th>
								<td><spring:message code="water.nonSlumfpLetter.condNo8" text="" /></td>
								<td class="text-center vertical-align-middle"><form:checkbox path="fpLetterDto.condNo" value="Y/7" id="condNo7" /></td>
							</tr>
							<tr>
								<th>8</th>
								<td><spring:message code="water.nonSlumfpLetter.condNo9" text="" /></td>
								<td class="text-center vertical-align-middle"><form:checkbox path="fpLetterDto.condNo" value="Y/8" id="condNo8" /></td>
							</tr>
							<tr>
								<th>9</th>
								<td><spring:message code="water.nonSlumfpLetter.condNo10" text="" /></td>
								<td class="text-center vertical-align-middle"><form:checkbox path="fpLetterDto.condNo" value="Y/9" id="condNo9" /></td>
							</tr>
							<tr>
								<th>10</th>
								<td><spring:message code="water.nonSlumfpLetter.condNo11" text="" /></td>
								<td class="text-center vertical-align-middle"><form:checkbox path="fpLetterDto.condNo" value="Y/10" id="condNo10" /></td>
							</tr>
							<tr>
								<th>11</th>
								<td><spring:message code="water.nonSlumfpLetter.condNo12" text="" /></td>
								<td class="text-center vertical-align-middle"><form:checkbox path="fpLetterDto.condNo" value="Y/11" id="condNo11" /></td>
							</tr>
							<tr>
								<th>12</th>
								<td><spring:message code="water.nonSlumfpLetter.condNo13" text="" /></td>
								<td class="text-center vertical-align-middle"><form:checkbox path="fpLetterDto.condNo" value="Y/12" id="condNo12" /></td>
							</tr>
							<tr>
								<th>13</th>
								<td><spring:message code="water.nonSlumfpLetter.condNo14" text="" /></td>
								<td class="text-center vertical-align-middle"><form:checkbox path="fpLetterDto.condNo" value="Y/13" id="condNo13" /></td>
							</tr>
							<tr>
								<th>14</th>
								<td><spring:message code="water.nonSlumfpLetter.condNo15" text="" /></td>
								<td class="text-center vertical-align-middle"><form:checkbox path="fpLetterDto.condNo" value="Y/14" id="condNo14" /></td>
							</tr>
							<tr>
								<th>15</th>
								<td><spring:message code="water.nonSlumfpLetter.condNo16" text="" /></td>
								<td class="text-center vertical-align-middle"><form:checkbox path="fpLetterDto.condNo" value="Y/15" id="condNo15" /></td>
							</tr>
							<tr>
								<th>16</th>
								<td><form:textarea path="fpLetterDto.condSeventeenTextBox" id="textBox16" rows="1" cols="200" maxlength="500" /></td>
								<td class="text-center vertical-align-middle"><form:checkbox path="fpLetterDto.condNo" value="Y/16" id="condNo16" /></td>
							</tr>
							<tr>
								<th>17</th>
								<td><form:textarea path="fpLetterDto.condEighteenTextBox" id="textBox17" rows="1" cols="200" maxlength="500" /></td>
								<td class="text-center vertical-align-middle"><form:checkbox path="fpLetterDto.condNo" value="Y/17" id="condNo17" /></td>
							</tr>
							<tr>
								<th>18</th>
								<td><form:textarea path="fpLetterDto.condNineTeenTextBox" id="textBox18" rows="1" cols="200" maxlength="500" /></td>
								<td class="text-center vertical-align-middle"><form:checkbox path="fpLetterDto.condNo" value="Y/18" id="condNo18" /></td>
							</tr>
							<tr>
								<th>19</th>
								<td><form:textarea path="fpLetterDto.condTwentyTextBox" id="textBox19" rows="1" cols="200" maxlength="500" /></td>
								<td class="text-center vertical-align-middle"><form:checkbox path="fpLetterDto.condNo" value="Y/19" id="condNo19" /></td>
							</tr>
							
							<tr>
								<th>20</th>
								<td><form:textarea path="fpLetterDto.condTwentyOneTextBox" id="textBox20" rows="1" cols="200" maxlength="500" /></td>
								<td class="text-center vertical-align-middle"><form:checkbox path="fpLetterDto.condNo" value="Y/20" id="condNo20" /></td>
							</tr>
					
							</c:when>
							<c:otherwise>
							<c:forEach var="link" varStatus="status" items="${command.fpLetterList}">
						<c:if test="${status.count eq 1 || status.count eq 2 || status.count eq 3 || status.count eq 4  || status.count eq 5 || status.count eq 6 || status.count eq 7 || status.count eq 8 || status.count eq 9 || status.count eq 10 || status.count eq 11 || status.count eq 12 || status.count eq 13 || status.count eq 14 || status.count eq 15  }">
							<tr>
								<th>${status.count}</th>
								<td width="40%"><spring:message code="water.nonSlumfpLetter.condNo${status.count+1}" text="" /></td>
								<td class="text-center vertical-align-middle"><form:checkbox path="fpLetterList[${status.count-1}].condNo" id="condNo${status.count}" value="${command.fpLetterList[status.count-1].isAvl}/${status.count}"/></td>
							</tr>
						</c:if>			
						<c:if test="${status.count eq 16 || status.count eq 17 || status.count eq 18 || status.count eq 19 || status.count eq 20}">
						<tr>
								<th>${status.count}</th>
								<td><form:textarea path="fpLetterList[${status.count-1}].valDetails" id="textBox${status.count}" rows="1" cols="200" maxlength="500" /></td>
								<td class="text-center vertical-align-middle"><form:checkbox path="fpLetterList[${status.count-1}].condNo" value="${command.fpLetterList[status.count-1].isAvl}/${status.count}" id="condNo${status.count}"/></td>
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
				<apptags:CheckerActionForNewWater hideForward="true"  hideUpload="true" hideRejection="true" hideSendback="true" ></apptags:CheckerActionForNewWater>
				<div class="text-center margin-top-10">
					<button type="button" class="btn btn-success" title="Submit" onclick="saveNonSlumFPLetter(this)" id="submitBtn">
						<i class="fa fa-sign-out padding-right-5" aria-hidden="true"></i>
						<spring:message code="" text="Save FP Letter"></spring:message>
					</button>
					<button type="button" class="btn btn-danger" title="Submit" onclick="back()" id="backBtn">
						<i class="fa fa-chevron-circle-left padding-right-5" aria-hidden="true"></i>
						<spring:message code="" text="Back"></spring:message>
					</button>
				</div>
				</c:if>
			</form:form>
			<form:form action="SlumFPLetter.html" method="post" class="form-horizontal" name="" id="SlumFpLetterId">
			<c:if test="${command.connType eq 'S'}">
				<h4>
					<spring:message code="" text="FP-Latter"></spring:message>
				</h4>
				<!-- table Start -->
				<form:hidden path="fpLetterDto.idnId" id="idnId" />
				<form:hidden path="saveMode" id="saveMode" />
				<input type="hidden" id="designation" value="${userSession.employee.designation.dsgshortname}">
				<%-- <form:hidden path="fpLetterDto.condNo" id="condNo" /> --%>
				<div>
					<table class="table table-striped table-bordered" style="width: 100%" id="fpLetter">
						<thead>
							<tr>
								<th width="5%"><spring:message code="" text="Sr. No" /></th>
								<th width="40%"><spring:message code="" text="Description" /></th>
								<th width="10%" class="text-center"><spring:message code="" text="Action" /></th>
							</tr>
						</thead>
						<tbody>
						<c:choose>
							<c:when test="${command.fpLetterList eq null || empty command.fpLetterList}">	
							<%-- <tr>
								<th>1</th>
								<td width="40%"><spring:message code="water.fpLetter.condNo1" text="To submit duly filled filled in Application Form through center through M.C.G.M Portal." /></td>
								<td class="text-center vertical-align-middle"><form:checkbox path="fpLetterDto.condNo" value="Y/1" id="condNo1"/></td>
							</tr> --%>
							<tr>
								<th>1</th>
								<td><spring:message code="water.fpLetter.condNo2" text="To submit Application Form duly signed by Applicant's and License Plumber." /></td>
								<td class="text-center vertical-align-middle"><form:checkbox path="fpLetterDto.condNo" value="Y/1" id="condNo1" /></td>
							</tr>
							<tr>
								<th>2</th>
								<td><spring:message code="water.fpLetter.condNo3" text="To pay scrutiny fee as applicable." /></td>
								<td class="text-center vertical-align-middle"><form:checkbox path="fpLetterDto.condNo" value="Y/2" id="condNo2"/></td>
							</tr>
							<tr>
								<th>3</th>
								<td><spring:message code="water.fpLetter.condNo4" text="To submit appointment letter of licensed plumber." /></td>
								<td class="text-center vertical-align-middle"><form:checkbox path="fpLetterDto.condNo" value="Y/3" id="condNo3"/></td>
							</tr>
							<tr>
								<th>4</th>
								<td><spring:message code="water.fpLetter.condNo5" text="To submit undertaking of licensed plumber in prescribed format." /></td>
								<td class="text-center vertical-align-middle"><form:checkbox path="fpLetterDto.condNo" value="Y/4" id="condNo4"/></td>
							</tr>
							<tr>
								<th>5</th>
								<td><spring:message code="water.fpLetter.condNo6" text="To submit undertaking of applicant in prescribed format." /></td>
								<td class="text-center vertical-align-middle"><form:checkbox path="fpLetterDto.condNo" value="Y/5" id="condNo5"/></td>
							</tr>
							<tr>
								<th>6</th>
								<td><spring:message code="water.fpLetter.condNo7" text="To submit self attested and also license plumber attested copies of all document." /></td>
								<td class="text-center vertical-align-middle"><form:checkbox path="fpLetterDto.condNo" value="Y/6" id="condNo6"/></td>
							</tr>
							<tr>
								<th>7</th>
								<td><spring:message code="water.fpLetter.condNo8" text="To submit claim agreement showing that hutments existing on or prior to 01.01.2000" /></td>
								<td class="text-center vertical-align-middle"><form:checkbox path="fpLetterDto.condNo" value="Y/7" id="condNo7"/></td>
							</tr>
							<tr>
								<th>8</th>
								<td><spring:message code="water.fpLetter.condNo9" text="To submit location sketch of hutment structures under reference with reference to ----- structure from licence plumber." /></td>
								<td class="text-center vertical-align-middle"><form:checkbox path="fpLetterDto.condNo" value="Y/8" id="condNo8"/></td>
							</tr>
							<tr>
								<th>9</th>
								<td><spring:message code="water.fpLetter.condNo10" text="To point out the site to Junior Engineer water works" /> <form:input path="fpLetterDto.condTenTextBox" id="textBox10" maxlength="10"/> <spring:message
										code="water.fpLetter.condNo10.1" text="prior appointment." /></td>
								<td class="text-center vertical-align-middle"><form:checkbox path="fpLetterDto.condNo" value="Y/9" id="condNo9"/></td>
							</tr>
							<tr>
								<th>10</th>
								<td><spring:message code="water.fpLetter.condNo11" text="not clear" />
									<form:input path="fpLetterDto.condElevenTextBox" id="textBox11" maxlength="10" />
									<spring:message code="water.fpLetter.condNo11.1" text="" />
									</td>
							
								<td class="text-center vertical-align-middle"><form:checkbox path="fpLetterDto.condNo" value="Y/10" id="condNo10"/></td>
							</tr>
							<tr>
								<th>11</th>
								<td><spring:message code="water.fpLetter.condNo12" text="" /> <form:input path="fpLetterDto.condTwelveTextBox" id="textBox12" maxlength="10"/>
								<spring:message code="water.fpLetter.condNo12.1" text="" />
								</td>
								<td class="text-center vertical-align-middle"><form:checkbox path="fpLetterDto.condNo" value="Y/11" id="condNo11"/></td>
							</tr>
							<tr>
								<th>12</th>
								<td>
								<form:textarea path="fpLetterDto.condThirteenTextBox" id="textBox13" rows="2" cols="200" maxlength="500"/>
								</td>
								<td class="text-center vertical-align-middle"><form:checkbox path="fpLetterDto.condNo" value="Y/12" id="condNo12"/></td>
							</tr>
							
							<tr>
								<th>13</th>
								<td>
								<form:textarea path="fpLetterDto.condFourteenTextBox" id="textBox14" rows="2" cols="200" maxlength="500"/>
								</td>
								<td class="text-center vertical-align-middle"><form:checkbox path="fpLetterDto.condNo" value="Y/13" id="condNo13"/></td>
							</tr>
							</c:when>
							<c:otherwise>
								<c:forEach var="link" varStatus="status" items="${command.fpLetterList}">
						<c:if test="${status.count eq 1 || status.count eq 2 || status.count eq 3 || status.count eq 4 || status.count eq 5 || status.count eq 6 || status.count eq 7 || status.count eq 8 }">
							<tr>
								<th>${status.count}</th>
								<td width="40%"><spring:message code="water.nonSlumfpLetter.condNo${status.count}" text="" /></td>
								<td class="text-center vertical-align-middle"><form:checkbox path="fpLetterList[${status.count-1}].condNo" id="condNo${status.count}" value="${command.fpLetterList[status.count-1].isAvl}/${status.count}"/></td>
							</tr>
						</c:if>			
						<c:if test="${status.count eq 9 || status.count eq 10 || status.count eq 11}">
								<tr>
						<th>${status.count}</th>					
								<td><spring:message code="water.fpLetter.condNo${status.count + 1}" text="" />
								 <form:input path="fpLetterList[${status.count-1}].var1" id="textBox${status.count + 1}" maxlength="10"/> <spring:message
										code="water.fpLetter.condNo${status.count + 1}.1" text="prior appointment." /></td>
								<td class="text-center vertical-align-middle"><form:checkbox path="fpLetterList[${status.count-1}].condNo" value="${command.fpLetterList[status.count-1].isAvl}/${status.count}" id="condNo${status.count}"/></td>
							</tr>	
						</c:if>
						<c:if test="${status.count eq 12 || status.count eq 13}">
						<tr>
								<th>${status.count}</th>
								<td><form:textarea path="fpLetterList[${status.count-1}].valDetails" id="textBox${status.count + 1}" rows="1" cols="200" maxlength="500" /></td>
								<td class="text-center vertical-align-middle"><form:checkbox path="fpLetterList[${status.count-1}].condNo" value="${command.fpLetterList[status.count-1].isAvl}/${status.count}" id="condNo${status.count}"/></td>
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
				
				<apptags:CheckerActionForNewWater hideForward="true"  hideUpload="true" hideRejection="true" hideSendback="true"></apptags:CheckerActionForNewWater>
				<!-- table end -->
				<div class="text-center margin-top-10">
					<button type="button" class="btn btn-success" title="Submit" onclick="saveFPLetter(this)" id="submitBtn">
						<i class="fa fa-sign-out padding-right-5" aria-hidden="true"></i>
						<spring:message code="" text="Save FP Letter"></spring:message>
					</button>
					<button type="button" class="btn btn-danger" title="Submit" onclick="back()" id="backBtn">
						<i class="fa fa-chevron-circle-left padding-right-5" aria-hidden="true"></i>
						<spring:message code="" text="Back"></spring:message>
					</button>
				</div>
				</c:if>
			</form:form>
		</div>
	</div>
</div>
