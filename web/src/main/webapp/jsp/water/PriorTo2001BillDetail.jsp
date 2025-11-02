<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/file-upload.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/water/priorTo2001BillDetail.js"></script>


 <div id="validationDiv">
  <apptags:breadcrumb></apptags:breadcrumb>
	
	<!-- Start Content here -->
	<div class="content animated slideInDown">
		<!-- Start info box -->
		<div class="widget">
			<div class="widget-header">
				<h2>Prior To 2001/2002 Data Entry</h2>
				<div class="additional-btn">
					<a href="#" data-toggle="tooltip" data-original-title="Help"><i class="fa fa-question-circle fa-lg"></i><span class="hide">Help</span></a>
				</div>
			</div>
			<div class="widget-content padding">
			<div class="error-div alert alert-danger alert-dismissible" id="errorDivId" style="display: none;">
				<button type="button" class="close" onclick="closeOutErrBox()" aria-label="Close"><span aria-hidden="true">&times;</span></button>
	             	</div>
				<form:form 	action="PriorTo2001BillDetail.html" class="form-horizontal form" name="PriorTo2001BillDetail"  	id="PriorTo2001BillDetail">
				<jsp:include page="/jsp/tiles/validationerror.jsp" />
					<h4>Water Charges Bill Data Prior To 2001/2002</h4>
					<div class="form-group">
						<label for="" class="col-sm-2 control-label">CCN Number<span class="mand">*</span></label>
						<div class="col-sm-4">
							<form:input name="" class="form-control" type="text" maxlength="10" value="" id="oldCcnNumber" path="oldCcnMaster.oldCcnNumber"/>
						</div>
					</div>
					<div class="form-group"> 		
						    <div class="text-center padding-bottom-10">
				            <button type="button"  id ="searchCcnData"  class="btn btn-info" onclick="viewConnectionDetails(this)"><i class="fa fa-search"></i>Get Ccn Details</button>
			           </div>
			          </div>
					</form:form>
					 <c:if test="${command.hideflag eq 'Y'}">
					<div id="ccnDetail">
					<form:form 	action="PriorTo2001BillDetail.html" class="form-horizontal form" name="PriorTo2001Bill" id="PriorTo2001Bill">
					<div class="form-group">
					
						<form:hidden path="" id="hideFlag" value="${command.hideflag}"/>
						<label for="" class="col-sm-2 control-label">CCN Status</label>
						<div class="col-sm-4">
							<form:input name=""  path="oldCcnMaster.oldCcnStatus" class="form-control" type="text" value=""  readonly="true"/>
						</div>
						<label for="" class="col-sm-2 control-label">Binder</label>
						<div class="col-sm-4">
							<form:input name="" class="form-control" type="text" value="" readonly="true" path="oldCcnMaster.oldCcnBinder"  />
						</div>
					</div>
					<div class="form-group">
						<label for="" class="col-sm-2 control-label">Folio</label>
						<div class="col-sm-4">
							<form:input name="" class="form-control" type="text" value="" readonly="true" path="oldCcnMaster.oldCcnFolio"/>
						</div>
						<label for="" class="col-sm-2 control-label">Sac Number</label>
						<div class="col-sm-4">
							<form:input name="" class="form-control" type="text" value="" readonly="true" path="oldCcnMaster.oldSacNo"/>
						</div>
					</div>
					<div class="form-group">
						<label for="" class="col-sm-2 control-label">Name</label>
						<div class="col-sm-4">
							<form:input name="" class="form-control" type="text" value="" readonly="true" path="oldCcnMaster.oldCcnName"/>
						</div>
						<label for="" class="col-sm-2 control-label">Address</label>
						<div class="col-sm-4">
							<form:textarea rows="1" cols="50" path="oldCcnMaster.completeAddress" class="form-control padding-left-10" readonly="true"></form:textarea>
						</div>
					</div>
					<div class="form-group">
						<label for="" class="col-sm-2 control-label">Cutoff Date</label>
						<div class="col-sm-4">
							<form:input name="" class="form-control" type="text" value="" readonly="true" path="oldCcnMaster.oldCcnCutdate"/>
						</div>
						<label for="" class="col-sm-2 control-label">Section</label>
						<div class="col-sm-4">
						<form:input name="" class="form-control" type="text" value="" readonly="true" path="oldCcnMaster.oldSecCode"/>
							<%-- <form:select type="select" class="form-control chosen-select" name="" id="" readonly="true" path="oldSecId"/>
								<option value="option-1" selected="true">169</option>
								<option value="option-2">option 2</option>
							</select> --%>
						</div>
					</div>
					<div class="form-group">
						<label for="" class="col-sm-2 control-label">Old Binder Number</label>
						<div class="col-sm-4">
							<form:input name="" id="oldbinderno" class="form-control hasNumber" type="text" maxlength="3" value="" path="tbWtPriorbillDTO.oldbinderno"/>
						</div>
						<label for="" class="col-sm-2 control-label">Old Folio Number</label>
						<div class="col-sm-4">
							<form:input name="" id="oldfoliono" class="form-control hasNumber" type="text" value="" maxlength="3" path="tbWtPriorbillDTO.oldfoliono"/>
						</div>
					</div>
					<div class="form-group">
					<label for="" class="col-sm-2 control-label">Account Audit Number<span class="mand">*</span></label>
						<div class="col-sm-4">
							<form:input name="" class="form-control" id="auditnumber" maxlength="15" type="text" value="" path="tbWtPriorbillDTO.auditnumber"/>
						</div>
						<label for="" class="col-sm-2 control-label">Account Audit Date<span class="mand">*</span></label>
						<div class="col-sm-4">
							<div class="input-group">
								<form:input path="tbWtPriorbillDTO.auditdate" type="text" id="mrdDate"
									class="lessthancurrdate form-control" readonly='true'  ></form:input>
								<label for="datepicker" class="input-group-addon"><i
									class="fa fa-calendar"></i></label>
							</div>
						</div>
						</div>
						 <c:set var="d" value="0" scope="page" />
					<table id="billTable" class="table table-bordered ">
							<tr>
								<th width="14%" class="text-center">OutStanding Bill Type</th>
								<th width="8%" class="text-center">Period Year</th>
								<th class="text-center">Period Month</th>
								<th class="text-center">Water Charges(Rs.)</th>
								<th class="text-center">Sewerage Charges(Rs.)</th>
								<th class="text-center">Meter Rent(Rs.)</th>
								<th class="text-center">Additional Charges</th>
								<th class="text-center">O/S Amount</th>
								<th class="text-center">Demand Register/Page</th>
								<th class="text-center"> </th>
							</tr>
						 <c:choose>
						<c:when test="${empty command.billList}">
							<tr class="billDetails">
								<td>
									  <c:set var="baseLookupCode" value="OBT" /> 
										<form:select path="billList[0].billType" 
											class="form-control"   id="billType0" >
											<form:option value="0">Select</form:option>
											<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
												<form:option value="${lookUp.lookUpId}" >${lookUp.lookUpDesc}</form:option>
											</c:forEach>
										</form:select>
								</td>
								<td><form:input name="" id="billYear0" maxlength="4" class="form-control hasNumber" type="text" value="" path="billList[0].billYear"/></td>
								<td>
									<c:set var="baseLookupCode" value="MON" /> 
										<form:select path="billList[0].billMonth" 
											class="form-control"   id="billMonth0" >
											<form:option value="0">Select</form:option>
											<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
												<form:option value="${lookUp.lookUpId}" >${lookUp.lookUpCode}</form:option>
											</c:forEach>
										</form:select>
								</td>
								<td><form:input name="" id="waterCharges0" class="watertotalAmount form-control hasNumber" maxlength="10" type="text" value="" onchange="totalWaterBill(0)" path="billList[0].waterCharges"/></td>
								<td><form:input name="" id="sewerageCharges0" class="sewragetotalAmount form-control hasNumber" maxlength="10" type="text" value="" onchange="totalSewerage(0)" path="billList[0].sewerageCharges"/></td>
								<td><form:input name="" id="meterRent0" class="totMetAmount form-control hasNumber" type="text" value="" maxlength="10" onchange="totalMeter(0)" path="billList[0].meterRent"/></td>
								<td><form:input name=""  id="additionalCharge0" disabled="true" class="totAddAmount form-control hasNumber" type="text" value=""   path="billList[0].additionalCharge"/></td>
								<td><form:input name="" id="totalAmount0" class="totForOsAmount form-control hasNumber" type="text" value="" onchange="totalAmount(0)" readonly="true" path="billList[0].totalAmount"/></td>
								<td><form:input name="" id="demandRegister0" class="form-control" type="text" value="" path="billList[0].demandRegister"/></td>
								<td>
								 <a    title="Add" class="academicAddRow btn btn-success btn-sm" id="billAddButton0"><i class="fa fa-plus-circle"></i></a>
								 <a  title="Delete" class="academicDeleteRow btn btn-danger btn-sm"  onclick="removeRow(0)" id="billDelButton0"><i class="fa fa-trash-o"></i></a>
							</td>
							</tr>
						 </c:when>
							
							<c:otherwise>
						<c:forEach var="dataList" items="${command.billList}" varStatus="status">
						<tr class="billDetails">
								<td>
									  <c:set var="baseLookupCode" value="OBT" /> 
										<form:select path="billList[${status.index}].billType" 
											class="form-control"   id="billType${status.index}" >
											<form:option value="0">Select</form:option>
											<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
												<form:option value="${lookUp.lookUpId}" >${lookUp.lookUpDesc}</form:option>
											</c:forEach>
										</form:select>
								</td>
								<td><form:input name="" id="billYear${status.index}" maxlength="4" class="form-control hasNumber" type="text" value="" path="billList[${status.index}].billYear"/></td>
								<td>
									<c:set var="baseLookupCode" value="MON" /> 
										<form:select path="billList[${status.index}].billMonth" 
											class="form-control"   id="billMonth${status.index}" >
											<form:option value="0">Select</form:option>
											<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
												<form:option value="${lookUp.lookUpId}" >${lookUp.lookUpCode}</form:option>
											</c:forEach>
										</form:select>
								</td>
								<td><form:input name="" id="waterCharges${status.index}" class="watertotalAmount form-control hasNumber" maxlength="10" type="text" value="" onchange="totalWaterBill(${status.index})" path="billList[${status.index}].waterCharges"/></td>
								<td><form:input name="" id="sewerageCharges${status.index}" class="sewragetotalAmount form-control hasNumber" maxlength="10" type="text" value="" onchange="totalSewerage(${status.index})" path="billList[${status.index}].sewerageCharges"/></td>
								<td><form:input name="" id="meterRent${status.index}" class="totMetAmount form-control hasNumber" type="text" maxlength="10" value="" onchange="totalMeter(${status.index})" path="billList[${status.index}].meterRent"/></td>
								<!-- Defect #8667 -->
								<td><form:input name=""  id="additionalCharge${status.index}" class="totAddAmount form-control hasNumber" type="text" value="0"  disabled="true" path="billList[${status.index}].additionalCharge"/></td>
								<td><form:input name="" id="totalAmount${status.index}" class="totForOsAmount form-control hasNumber" type="text" value="" onchange="totalAmount(${status.index})" readonly="true" path="billList[${status.index}].totalAmount"/></td>
								<td><form:input name="" id="demandRegister${status.index}" class="form-control" type="text" value="" path="billList[${status.index}].demandRegister"/></td>
								<td>
								<a  data-placement="centre" title="Add" class="academicAddRow btn btn-success btn-sm" id="billAddButton${status.index}"><i class="fa fa-plus-circle"></i></a>
								<a   data-placement="centre" title="Delete" class="academicDeleteRow btn btn-danger btn-sm"  onclick="removeRow(${status.index})" id="billDelButton${status.index}"><i class="fa fa-trash-o"></i></a>
							</td>
							</tr>
						 </c:forEach>
						 <c:set var="d" value="${d + 1}" scope="page" />
						 </c:otherwise>
						</c:choose>
							<tr>
								<th colspan="3" class="text-center padding-top-10">Total</th>
								<td><form:input name=""  class="form-control" type="text" value="" readonly="true" id="totalWaterCharge" path="tbWtPriorbillDTO.totalWaterCharge"/></td>
								<td><form:input name="" class="form-control" type="text" value="" readonly="true" id="totalSewrageCharge" path="tbWtPriorbillDTO.totalSewrageCharge"/></td>
								<td><form:input name="" class="form-control" type="text" value="" readonly="true" id="totalMeterRent" path="tbWtPriorbillDTO.totalMeterRent"/></td>
								<td><form:input name="" class="form-control" type="text" value="" readonly="true" id="totalAdditionalCharge" path="tbWtPriorbillDTO.totalAdditionalCharge"/></td>
								<td><form:input name="" class="form-control" type="text" value="" readonly="true" id="totalOutstandingAmount" path="tbWtPriorbillDTO.totalOutstandingAmount"/></td>
								<td>&nbsp;</td>
							</tr>
 					   </table>
 					    <div class="text-center padding-bottom-20" id="divSubmit">
							<button type="button" class="btn btn-success" onclick="saveBillData(this)" id="submit"><spring:message code="water.btn.submit"/></button>
						  	<input type="button" class="btn btn-danger" onclick="window.location.href='AdminHome.html'" value="Cancel" />
						</div>
						
 					</form:form>
                   </div>
				</c:if>
			</div>
		</div>
	</div>

</div>