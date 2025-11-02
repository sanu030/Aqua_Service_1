<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/file-upload.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/water/amrDepreciation.js"></script>


<apptags:breadcrumb></apptags:breadcrumb>
<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>AMR Depreciation</h2>
			<apptags:helpDoc url="amrDepreciation.html"></apptags:helpDoc>
		</div>
		<div class="widget-content padding">
			<div class="mand-label clearfix">
				<span><spring:message code="water.fieldwith" /> <i class="text-red-1">*</i> <spring:message code="water.ismandtry" /> </span>
			</div>
			<form:form action="amrDepreciation.html" commandName="command" class="form-horizontal form" method="post" name="amrDepreciation" id="amrDepreciationForm">
				<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv" style="display: none;"></div>
				<jsp:include page="/jsp/tiles/validationerror.jsp" />
				<c:set var="viewMode" value="${command.viewMode}"></c:set>
				<form:hidden path="error" id="error" />
				<form:hidden path="amrDepreciationDto.depreciationMode" id="depreciationMode" />
				<div class="form-group newClass">
					<label class="col-sm-2 control-label required-control " for=""><spring:message code="" text="CCN Number" /></label>
					<div class="col-sm-4 ">
						<form:input name="" type="text" class="form-control disabledClass" path="amrDepreciationDto.csCcn" id="csCcN" maxlength="15" disabled="${viewMode eq 'Y' ? true : false }"></form:input>
					</div>
				</div>
				<div class="form-group usedClass">
					<label class="col-sm-2 control-label required-control " for=""><spring:message code="" text="Meter Number" /></label>
					<div class="col-sm-4">
						<form:input name="" type="text" class="form-control disabledClass" path="amrDepreciationDto.meterNo" id="meterNo" maxlength="15" disabled="${viewMode eq 'Y' ? true : false }"></form:input>
					</div>

					<label class="col-sm-2 control-label required-control" for="MeterOwnership"><spring:message code="" text="Meter Ownership" /></label>
					<div class="col-sm-4">
						<c:set var="baseLookupCode" value="WMO" />
						<form:select path="amrDepreciationDto.mtrOwnrship" class="form-control disabledClass" id="meterOwnerShip" disabled="${viewMode eq 'Y' ? true : false }" readOnly="true">
							<%-- 	<form:option value="0">
								<spring:message code="water.select" />
							</form:option> --%>
							<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
								<c:if test="${lookUp.lookUpCode eq 'A'}">
									<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
								</c:if>
							</c:forEach>
						</form:select>
					</div>
				</div>
				<div class="form-group usedClass">
			

					<label class="col-sm-2 control-label required-control" for="Metermake"><spring:message code="" text="Meter Make" /></label>
					<div class="col-sm-4">
						<c:set var="baseLookupCode" value="MMK" />
						<form:select path="amrDepreciationDto.mtrMake" class="form-control disabledClass" id="meterMake" disabled="${viewMode eq 'Y' ? true : false }">
							<form:option value="0">
								<spring:message code="water.select" />
							</form:option>
							<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
								<c:if test="${fn:contains(lookUp.lookUpCode, 'ACTARIS') or fn:contains(lookUp.lookUpCode, 'ITRON') or fn:contains(lookUp.lookUpCode, 'CHETAS') or fn:contains(lookUp.lookUpCode, 'ARAD')}">
									<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
								</c:if>
							</c:forEach>

						</form:select>
					</div>
				</div>

				<div class="form-group commonClass">
					<label class="col-sm-2 control-label required-control"><spring:message code="" text="Meter Installation Date" /></label>
					<div class="col-sm-4">
						<div class="input-group">
							<form:input class="form-control datepicker disabledClass" id="mmInstallDate" path="amrDepreciationDto.mtrInstallationDate" disabled="${viewMode eq 'Y' ? true : false }" />
							<label class="input-group-addon" for="todate"><i class="fa fa-calendar"></i><span class="hide">Date</span></label>
						</div>
					</div>

					<label class="col-sm-2 control-label required-control" for="cbillingPinCode"><spring:message code="" text=" Meter Size" /></label>
					<c:set var="baseLookupCode" value="MSZ" />
					<apptags:lookupField items="${command.getLevelData(baseLookupCode)}" path="amrDepreciationDto.mtrSize" cssClass="form-control disabledClass" hasChildLookup="false" hasId="true" showAll="false" selectOptionLabelCode="select" isMandatory="true" disabled="${viewMode eq 'Y' ? true : false }" />
				</div>

				<div class="form-group commonClass">
					<label class="col-sm-2 control-label required-control"><spring:message code="" text="Meter Inspection Date" /></label>
					<div class="col-sm-4">
						<div class="input-group">
							<form:input class="form-control datepicker" id="mmInspectionDate" path="amrDepreciationDto.mtrInspectionDate" disabled="${viewMode eq 'Y' ? true : false }" />
							<label class="input-group-addon" for="todate"><i class="fa fa-calendar"></i><span class="hide">Date</span></label>
						</div>
					</div>

					<label class="col-sm-2 control-label required-control"><spring:message code="" text="Ms Remark" /></label>
					<div class="col-sm-4">

						<form:textarea class="form-control limitText" id="remark" path="amrDepreciationDto.remark" disabled="${viewMode eq 'Y' ? true : false }"  maxlegnth="500" onkeypress="limitText()"/>
					</div>
				</div>


				<div class="form-group commonClass">
					<label class="col-sm-2 control-label required-control"><spring:message code="" text="Amr Depreciation Reason" /></label>
					<div class="col-sm-4">
						<form:select path="amrDepreciationDto.depreciationReason" type="text" class="form-control" id="reasonOfDepreciation" disabled="${viewMode eq 'Y' ? true : false }">
							<form:option value="0">Select</form:option>
							<form:option value="STOLEN">For Stolen AMR</form:option>
							<form:option value="DAMAGE">For Damage/Tampered AMR</form:option>
						</form:select>
					</div>
					
					<label class="col-sm-2 control-label required-control"><spring:message code="" text="Connection Date" /></label>
					<div class="col-sm-4">
						<div class="input-group">
							<form:input class="form-control datepicker disabledClass" id="csDate" path="amrDepreciationDto.csDate" disabled="${viewMode eq 'Y' ? true : false }" />
							<label class="input-group-addon" for="csDate"><i class="fa fa-calendar"></i><span class="hide">Date</span></label>
						</div>
					</div>
				</div>
				<c:if test="${command.chargesCalculated}">
					<div class="form-group">
						<label class="col-sm-2 control-label "><spring:message code="" text="Meter Age" /></label>
						<div class="col-sm-4">
							<form:input name="" type="text" class="form-control" path="amrDepreciationDto.mtrAge" id="mtrAge" maxlength="4" readonly="true"></form:input>
						</div>
						<label class="col-sm-2 control-label "><spring:message code="" text="AMR Depreciation Charges" /></label>
						<div class="col-sm-4">
							<form:input name="" type="text" class="form-control" path="amrDepreciationDto.depreciationCost" id="depreciationCost" readonly="true"></form:input>
						</div>
					</div>
				</c:if>

				<c:if test="${command.chargesCalculated}">
					<div id="waterformappdetails" class="panel-collapse collapse in">
						<div class="panel-body">

							<div class="overflow margin-top-10 margin-bottom-10">
								<div class="table-responsive">
									<table class="table table-hover table-bordered table-striped">
										<tbody>
											<tr>
												<th><spring:message code="water.serialNo" text="Sr No" /></th>
												<th><spring:message code="water.docName" text="Document Name" /></th>
												<th><spring:message code="water.status" text="Status" /></th>
												<th width="500"><spring:message code="water.uploadText" text="Upload" /></th>
											</tr>


											<c:forEach items="${command.checkList}" var="lookUp" varStatus="lk">

												<tr>
													<td>${lookUp.documentSerialNo}</td>
													<c:choose>
														<c:when test="${lookUp.doc_DESC_ENGL eq null }">
															<td><form:textarea path="docDescription" id="imageRemark" maxlength="500"/></td>
														</c:when>
														<c:otherwise>
															<td>${lookUp.doc_DESC_ENGL}</td>
														</c:otherwise>
													</c:choose>


													<c:if test="${lookUp.checkkMANDATORY eq 'Y'}">
														<td><spring:message code="water.doc.mand" /></td>
													</c:if>
													<c:if test="${lookUp.checkkMANDATORY eq 'N'}">
														<td><spring:message code="water.doc.opt" /></td>
													</c:if>
													<td>
														<div id="docs_${lk}" class="">
															<apptags:formField fieldType="7" labelCode="" hasId="true" fieldPath="checkList[${lk.index}]" isMandatory="false" showFileNameHTMLId="true" fileSize="BND_COMMOM_MAX_SIZE" maxFileCount="CHECK_LIST_MAX_COUNT" validnFunction="CHECK_LIST_VALIDATION_EXTENSION_AQUA" currentCount="${lk.index}" />
															<label class=" col-sm-8 text-bold text-small" for=""> <spring:message code="upload.note" text="(Scan all required documents and upload in single file . Max Size Upto 20 MB)" />
															</label>
															<c:set var="count" value="${lk.index}" scope="page"></c:set>
														</div>

													</td>
												</tr>
											</c:forEach>
										<%-- 	<td>${count+2}</td>
											<td><form:textarea path="docDescription" id="imageRemark" /></td>
											<td><spring:message code="" text="Optional" /></td>
											<td><apptags:formField fieldType="7" labelCode="" hasId="true" fieldPath="checkList[${count+1}]" isMandatory="false" showFileNameHTMLId="true" fileSize="BND_COMMOM_MAX_SIZE" maxFileCount="CHECK_LIST_MAX_COUNT" validnFunction="CHECK_LIST_VALIDATION_EXTENSION_AQUA" currentCount="${count+1}" /> <label class=" col-sm-8 text-bold text-small" for=""> <spring:message code="upload.note" text="(Scan all required documents and upload in single file . Max Size Upto 20 MB)" />
											</label></td> --%>
										</tbody>
									</table>
								</div>
							</div>
						</div>
					</div>
				</c:if>
				<div class="text-center padding-top-20">
					<c:choose>
						<c:when test="${command.amrDepreciationDto.mtrSize eq null }">
							<form:button type="button" class="btn btn-blue-2" onclick="openAmrDepreciationFormMode('${command.amrDepreciationDto.depreciationMode}')" id="submitdiv">
								<spring:message code="" text="Submit" />
							</form:button>
						</c:when>
						<c:otherwise>
							<c:if test="${command.chargesCalculated}">
								<form:button type="button" class="btn btn-blue-2" onclick="saveOrUpdate(this)" id="submitdiv">
									<spring:message code="" text="Submit" />
								</form:button>
							</c:if>
							<c:if test="${!command.chargesCalculated }">
								<form:button type="button" class="btn btn-blue-2" onclick="getCharges()" id="submitdiv">
									<spring:message code="" text="Get AMR Depreciation Charges" />
								</form:button>
								
								<form:button type="button" class="btn btn-green-2" onclick="getMeterHistory()" id="meterHist">
									<spring:message code="" text="View Meter History" />
								</form:button>
							</c:if>
						</c:otherwise>
					</c:choose>
					<input type="button" class="btn btn-danger" onclick="window.location.href='AdminHome.html'" value="<spring:message code="water.btn.cancel" text="Back"/>" />
				</div>

			</form:form>
		</div>
	</div>
</div>
