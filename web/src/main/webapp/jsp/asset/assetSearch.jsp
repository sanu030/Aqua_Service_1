<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<link href="assets/libs/jquery-datatables/css/dataTables.bootstrap.css"
	rel="stylesheet" type="text/css">
<script src="assets/libs/jquery-datatables/js/jquery.dataTables.min.js"></script>
<script src="assets/libs/jquery-datatables/js/dataTables.bootstrap.js"></script>
<script type="text/javascript" src="js/asset/searchAsset.js"></script>
<div  id ="searchAssetPage">
<apptags:breadcrumb></apptags:breadcrumb>
<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>
				<spring:message code="asset.search.search" />
			</h2>
			<div class="additional-btn">
				<a href="#" data-toggle="tooltip" data-original-title="Help"><i
					class="fa fa-question-circle fa-lg"></i><span class="hide"><spring:message
							code="asset.information.help" /></span></a>
			</div>
		</div>
		<div class="pagediv">
			<div class="widget-content padding">

				<form:form id="assetSearch" name="assetSearch"
					class="form-horizontal" action="AssetRegistration.html"
					method="post">

					<div class="compalint-error-div">
						<jsp:include page="/jsp/tiles/validationerror.jsp" />
						<div
							class="warning-div error-div alert alert-danger alert-dismissible"
							id="errorDiv"></div>
					</div>
					<form:input type="hidden" path="saveMode"
					value="${command.saveMode}" />
				<!--add new prefix  -->
						<div class="form-group">
						<c:set var="baseLookupCodeACL" value="ACL" />
							<label class="col-sm-2 control-label required-control"
								for="assetgroup"> <spring:message
									code="asset.info.assetclass" /></label>
							<apptags:lookupField
								items="${command.getLevelData(baseLookupCodeACL)}"
								path="astSearchDTO.assetClass2"
								disabled="false" cssClass="form-control"
								hasChildLookup="false" hasId="true" showAll="false"
								selectOptionLabelCode="Select" isMandatory="true"
								showOnlyLabel="applicantinfo.label.title" />
					
						<c:set var="baseLookupCodeASC" value="ASC" />
							<label class="col-sm-2 control-label required-control"
								for="assetgroup"> <spring:message
									code="asset.info.assetClassification" /></label>
							<apptags:lookupField
								items="${command.getLevelData(baseLookupCodeASC)}"
								path="astSearchDTO.assetClass1"
								disabled="false" cssClass="form-control"
								hasChildLookup="false" hasId="true" showAll="false"
								selectOptionLabelCode="Select" isMandatory="true"
								showOnlyLabel="applicantinfo.label.title" />
						
						
						
						
						</div>
						
			
						
						<!--add new prefix  -->

					<div class="form-group">
						<apptags:input labelCode="asset.search.assetno"
							path="astSearchDTO.astSerialNo" isMandatory="false"
							isDisabled="false"></apptags:input>

						<%-- <apptags:input labelCode="asset.search.identifier"
							path="astSearchDTO.astModelId" isMandatory="false"
							isDisabled="false"></apptags:input> --%>
						
						<label class="control-label col-sm-2" for=""> <spring:message
								code="asset.classification.department" />
						</label>
						<div class="col-sm-4">
							<form:select path="astSearchDTO.deptId" id="deptId"
								cssClass="form-control chosen-select-no-result">
								<form:option value="">Select</form:option>
								<c:forEach items="${command.departmentsList}" var="obj">
									<form:option value="${obj.dpDeptid}" code="${obj.dpDeptcode}">${obj.dpDeptdesc}</form:option>
								</c:forEach>
							</form:select>
						</div>	
							
					</div>



					<div class="form-group">
						<%-- <apptags:input labelCode="asset.search.subidentifier"
							path="astSearchDTO.subId" isMandatory="false" isDisabled="false"></apptags:input> --%>

						<label class="col-sm-2 control-label" for="costcenter"> <spring:message
								code="asset.classification.costcenter" /></label>
						<div class="col-sm-4">
							<form:select path="astSearchDTO.costCenter" disabled="false"
								cssClass="form-control chosen-select-no-result" id="costCenterId">
								<form:option value="">
									<spring:message code='' text="Select" />
								</form:option>
								<c:forEach items="${command.acHeadCode}" var="costCenterList">
									<form:option value="${costCenterList.lookUpId }"
										code="${costCenterList.lookUpId}">${costCenterList.lookUpDesc}</form:option>
								</c:forEach>
							</form:select>
						</div>
						
						<label class="col-sm-2 control-label" for="assetgroup"> <spring:message
								code="asset.search.location" /></label>


						<div class="col-sm-4">
							<form:select path="astSearchDTO.locationId" id="locationId"
								cssClass="form-control chosen-select-no-result">
								<form:option value="">Select</form:option>
								<c:forEach items="${command.funcLocDTOList}" var="obj">
									<form:option value="${obj.funcLocationId}"
										code="${obj.funcLocationId}">${obj.funcLocationCode}</form:option>
								</c:forEach>
							</form:select>
						</div>
						
					</div>


					<div class="text-center clear padding-10">

						<button class="btn btn-blue-2  search" id="searchAST"
						 type="button">
							<i class="button-input"></i>
							<spring:message code="" text="Search" />
						</button>
						<button type="Reset" class="btn btn-warning" onclick="resetAST()">
							<spring:message code="reset.msg" text="Reset" />
						</button>
						<c:if test="${command.saveMode ne 'C'}">
						<button class="btn btn-success add" id="AddAssetRegisration"
							type="button">
							<i class="button-input"></i>
							<spring:message code="" text="Add" />
						</button>
						<button type="button" class="btn btn-primary" id="importExportAsset" onclick ="ExportImport()"><spring:message code="" text="Export/Import"/></button>
						<button type="button" class="btn btn-primary" id="barcodeId" onclick ="BarcodePage(this)"><spring:message code="" text="Barcode Generate"/></button>
						</c:if>
						

					</div>
					<!-- End button -->

					<div class="table-responsive clear">
						<table class="table table-striped table-bordered" id="searchAssetHome">
							<thead>
								<tr>
								<c:if test="${command.saveMode eq 'C'}">
								<td align="center"><spring:message
								code="sor.select" text="Select" /></td></c:if>
									<td align="center"><spring:message
											code="asset.search.assetno" text="" /></td>
									<td align="center"><spring:message
											code="asset.search.assetclass" text="" /></td>
														<td align="center"><spring:message
											code="asset.search.assetClassification" text="" /></td>
									<td align="center" width="15%"><spring:message
											code="asset.search.costcenter" text="" /></td>
									<td align="center"><spring:message
											code="asset.search.location" text="" /></td>
									<td align="center"><spring:message
											code="asset.search.department" text="" /></td>
									<td align="center"><spring:message code="sor.action"
											text="Action" /></td>
								</tr>
							</thead>
							<tbody>
								<c:forEach items="${summaryDTOList}" var="summaryDTO"
									varStatus="count">
									<tr>
										<c:if test="${command.saveMode eq 'C'}">
											<td class="text-center">
												<input type="checkbox"  id="astSearchDTO.searchCheck${count.index}" value="${summaryDTO.astId}" class="selectedRow"/>
											</td>
										</c:if>
										<%-- <td>${summaryDTO.serialNo}</td> --%>
										<td>${summaryDTO.astCode}</td>
										<td>${summaryDTO.assetClass2Desc}</td>
										<td>${summaryDTO.assetClass1Desc}</td>
										<td>${summaryDTO.costCenterDesc}</td>
										<td>${summaryDTO.location}</td>
										<td>${summaryDTO.deptName}</td>
										<td class="text-center">
											<button type="button" class="btn btn-blue-2 btn-sm"
												onClick="viewAST(${summaryDTO.astId})" title="View Asset">
												<i class="fa fa-eye"></i>
											</button>
											<c:if test="${command.saveMode ne 'C'}">
											<button type="button" class="btn btn-success btn-sm" 
												onClick="editAST(${summaryDTO.astId})" title="Edit Asset"  <c:if test="${empty summaryDTO.appovalStatus or summaryDTO.appovalStatus eq 'P' or summaryDTO.appovalStatus eq 'R' or summaryDTO.assetStatus eq 'DSP'}">disabled='disabled'</c:if> >
												<i class="fa fa-pencil"></i>
											</button>
											<button type="button" class="btn btn-primary btn-sm"
												onClick="transferAST(${summaryDTO.astId})"
												title="Transfer Asset"  <c:if test="${empty summaryDTO.appovalStatus or summaryDTO.appovalStatus eq 'P' or summaryDTO.appovalStatus eq 'R' or summaryDTO.assetStatus eq 'DSP'}">disabled='disabled'</c:if> >
												<i class="fa fa-exchange"></i>
											</button>
											<button type="button" class="btn btn-primary btn-sm"
												onClick="retireAST(${summaryDTO.astId})"
												title="Retire Asset"  <c:if test="${empty summaryDTO.appovalStatus or summaryDTO.appovalStatus eq 'P'  or summaryDTO.appovalStatus eq 'R' or summaryDTO.assetStatus eq 'DSP'}">disabled='disabled'</c:if> >
												<i class="fa fa-sort-amount-asc"></i>
											</button>
											<button type="button" class="btn btn-primary btn-sm"
												onClick="revaluateAST(${summaryDTO.astId})"
												title="Revaluate Asset"  <c:if test="${empty summaryDTO.appovalStatus or summaryDTO.appovalStatus eq 'P' or summaryDTO.appovalStatus eq 'R' or summaryDTO.assetStatus eq 'DSP'}">disabled='disabled'</c:if> >
												<i class="fa fa-recycle"></i>
											</button>
											<button type="button" class="btn btn-primary btn-sm"
												onClick="depreciationAST(${summaryDTO.astId})" title="Asset Depreciation Report">
												<i class="fa fa-area-chart"></i>
											</button>
											</c:if>
										</td>
									</tr>
								</c:forEach>
							</tbody>
						</table>
					</div>
				</form:form>
			</div>
		</div>
	</div>
</div>
</div>
