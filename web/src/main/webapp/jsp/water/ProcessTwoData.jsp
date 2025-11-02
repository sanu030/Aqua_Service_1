<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/water/ProcessTwo.js"></script>
<form:form action="ProcessTwo.html"
				class="form-horizontal form" name="ProcessTwo"
				id="ProcessTwo">
				<div class="text-center"><h4>Connection Type : ${command.csmrInfo.ccnCategoryDesc}</h4></div>
				<jsp:include page="/jsp/tiles/validationerror.jsp" />
				<h4>Compliance of HE NOC</h4>
				<div class="form-group">
					<label for="" class="col-sm-2 control-label">HE (NOC) No.</label>
					<div class="col-sm-4">
						<form:input path="processTwoMasDTO.heNocNo" class="form-control" type="text" maxlength="50"/>
					</div>
					<label for="" class="col-sm-2 control-label">Date</label>
					<div class="col-sm-4">
						<div class="input-group">
							<form:input  class="form-control datepicker"  id="" path="processTwoMasDTO.tempheDate"/>
							<label class="input-group-addon" for="trasaction-date-icon30"><i class="fa fa-calendar"></i>
							</label>
						</div>
					</div>
				</div>
				<div class="form-group">
					<label for="" class="col-sm-2 control-label">Water Supply Zone<span class="mand">*</span></label>
					<div class="col-sm-4">
						<form:select  class="form-control" path="processTwoMasDTO.supZone" id="zone">
							<form:option value="" >--- Select Zone ---</form:option>
							<c:forEach items="${command.supplyZoneList}" var="wzone">
							<form:option value="${wzone.lookUpCode}">${wzone.lookUpCode}</form:option>
							</c:forEach>
						</form:select>
					</div>
				</div>
				<h4>Special Conditions Prescribed in HE(NOC)</h4>
				<table id="tbl2" class="table table-bordered">
						<tr>
							<th>Condition No.</th>
							<th>Condition In Brief</th>
							<th>Remarks About Compliance</th>
							<th><a data-toggle="tooltip" data-placement="top"
													title="" class="btn btn-blue-2 btn-sm"
													data-original-title="<spring:message code="water.add"/>"
													id="addConnection"><i class="fa fa-plus"></i></a></th>
						</tr>
						
							<c:choose>
									<c:when test="${command.processTwoDetDTO eq null || empty command.processTwoDetDTO}">
											
						<tr id="row0" class="appendableClass">
							<td><form:input path="" class="form-control" type="text" value="1" readonly="true"/></td>
							<td><form:textarea class="form-control padding-left-10" style="height:32px;" path="processTwoDetDTO[0].conditionBrief" maxlength="300"></form:textarea></td>
							<td><form:textarea rows="1" cols="50" class="form-control padding-left-10" style="height:32px;" path="processTwoDetDTO[0].remarks" maxlength="300"></form:textarea></td>
							<td><a data-toggle="tooltip" data-placement="top"
															title="" class="btn btn-danger btn-sm"
															data-original-title="<spring:message code="water.delete"/>"
															id=deleteConnection onclick="removeConnection(0)"><i
																class="fa fa-trash"></i></a></td>
						</tr>
						</c:when>
												<c:otherwise>
											<c:forEach var="link" varStatus="status" items="${command.processTwoDetDTO}">
												<tr id="row${status.count-1}" class="appendableClass">
							<td><form:input path="" class="form-control" type="text" value="${status.count}" readonly="true"/></td>
							<td><form:textarea class="form-control padding-left-10" style="height:32px;" path="processTwoDetDTO[${status.count-1}].conditionBrief" maxlength="300"></form:textarea></td>
							<td><form:textarea rows="1" cols="50" class="form-control padding-left-10" style="height:32px;" path="processTwoDetDTO[${status.count-1}].remarks" maxlength="300"></form:textarea></td>
							<td><a data-toggle="tooltip" data-placement="top"
															title="" class="btn btn-danger btn-sm"
															data-original-title="<spring:message code="water.delete"/>"
															id=deleteConnection onclick="removeConnection(${status.count-1})"><i
																class="fa fa-trash"></i></a></td>
						</tr>
						</c:forEach>
						</c:otherwise>
						</c:choose>
						
				</table>
				<div class="form-group">
					<label for="" class="col-sm-2 control-label">Any Extra Details</label>
					<div class="col-sm-4">
						<form:textarea path="processTwoMasDTO.extraDetails"  class="form-control padding-left-10" maxlength="300"></form:textarea>
					</div>
				</div>
				<c:if test="${command.viewMode ne 'Y'}">
					<apptags:CheckerAction hideForward="true" hideUpload="true"></apptags:CheckerAction>
					
				 <div class="text-center">	
	<button type="button" class="btn btn-blue-2" onclick="saveOrUpdate(this)" id="submitdiv"><spring:message code="water.btn.submit"/></button>
			<input type="button" class="btn btn-danger"
							onclick="window.location.href='AdminHome.html'"
							value="<spring:message code="water.btn.cancel"/>" />
			</div>		
			</c:if>
				
			</form:form>
				