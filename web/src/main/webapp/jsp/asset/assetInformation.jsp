<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/asset/assetInformation.js"></script>
<div class="widget-content padding" id="contentInformation">
	<form:form action="AssetRegistration.html" id="informationTabForm"
		method="post" class="form-horizontal">
		<jsp:include page="/jsp/tiles/validationerror.jsp" />
		<div
			class="warning-div error-div alert alert-danger alert-dismissible"
			id="errorDiv"></div>
		<form:hidden path="modeType" id="modeType" />
		<form:hidden path="saveMode" id="saveMode" />
		<form:hidden path="astDetailsDTO.assetInformationDTO.assetId" id="assetId" />
		<form:hidden path="astDetailsDTO.assetInformationDTO.assetClass1" id="assetClassification" />
		<div class="panel-group accordion-toggle"
			id="accordion_single_collapse1">
			<div class="panel panel-default">
				<div class="panel-heading">
					<h4 class="panel-title">
						<a data-toggle="collapse" class=""
							data-parent="#accordion_single_collapse1" href="#Applicant"><spring:message
								code="asset.information.assettype" /></a>
					</h4>
<!----------------------------------------------- Asset information start ---------------------------------- -->
				</div>
				<div id="Applicant" class="panel-collapse collapse in">
					<div class="panel-body">
						<div class="form-group">
 							<apptags:input labelCode="asset.information.assetcode"
								path="astDetailsDTO.assetInformationDTO.astCode"
								isMandatory="false"
								isDisabled="${command.modeType eq 'C'|| command.modeType eq 'V' || command.modeType eq 'E'}" ></apptags:input>
								<apptags:input path="astDetailsDTO.assetInformationDTO.serialNo" labelCode="asset.information.assetsrno"
									cssClass="form-control alphaNumeric" 
									 onBlur="validateDuplicateSerialNumber(this)"
									isMandatory="false" isDisabled="${command.modeType eq 'V' || (command.modeType eq 'E' && command.checkTransaction eq 'Y')}" maxlegnth="100" />
									
							</div>
						</div>
						<!--add new prefix  -->
						<div class="form-group">
						<c:set var="baseLookupCodeACL" value="ACL" />
							<label class="col-sm-2 control-label required-control"
								for="assetgroup"> <spring:message
									code="asset.info.assetclass" /></label>
							<apptags:lookupField
								items="${command.getLevelData(baseLookupCodeACL)}"
								path="astDetailsDTO.assetInformationDTO.assetClass2"
								disabled="${command.modeType eq 'V' || (command.modeType eq 'E' && command.checkTransaction eq 'Y')}" cssClass="form-control"
								hasChildLookup="false" hasId="true" showAll="false"
								selectOptionLabelCode="Select" isMandatory="true"
								showOnlyLabel="applicantinfo.label.title" changeHandler="getClassification(this)" />
					
						<c:set var="baseLookupCodeASC" value="ASC" />
							<label class="col-sm-2 control-label required-control"
								for="assetgroup"> <spring:message
									code="asset.info.assetClassification" /></label>
							<apptags:lookupField
								items="${command.getLevelData(baseLookupCodeASC)}"
								path="astDetailsDTO.assetInformationDTO.assetClass1"
								disabled="true" cssClass="form-control"
								hasChildLookup="false" hasId="true" showAll="false"
								selectOptionLabelCode="Select" isMandatory="true"
								showOnlyLabel="applicantinfo.label.title" />
						
						
						
						
						</div>
						
			
						
						<!--add new prefix  -->
						<div class="form-group">
						<label class="col-sm-2 control-label required-control"><spring:message
									code="asset.information.assetname" /></label>
							<div class="col-sm-4">
								<form:input path="astDetailsDTO.assetInformationDTO.assetName"
									cssClass="form-control alphaNumeric" id="assetName" maxlength="100"
									data-rule-required="true" 
									isMandatory="true" disabled="${command.modeType eq 'V' || command.modeType eq 'E'}" />
							</div>
							<apptags:textArea labelCode="asset.information.assetdetails"
								path="astDetailsDTO.assetInformationDTO.details"
								isDisabled="${command.modeType eq 'V'}" isMandatory="true" maxlegnth="100"
								></apptags:textArea>
						</div>
						<div class="form-group">
						<apptags:input labelCode="asset.information.assetidenti"
								path="astDetailsDTO.assetInformationDTO.assetModelIdentifier"
								isDisabled="${command.modeType eq 'V'}" isMandatory="false"
								cssClass="alphaNumeric" maxlegnth="100"></apptags:input>
						<apptags:textArea labelCode="asset.information.purpose"
								path="astDetailsDTO.assetInformationDTO.purpose"
								isDisabled="${command.modeType eq 'V'}" isMandatory="true"
								cssClass="alphaNumeric" maxlegnth="100"></apptags:textArea>
						</div>
<!--------------------------- condition for the asset group and asset type ------------------------------ -->
						<c:set var="baseLookupCodeASG" value="ASG" />
						<c:set var="baseASG"  value="${command.getLevelData(baseLookupCodeASG)}"/>
						<div class="form-group">
						<c:if test="${not empty baseASG}">
						<c:set var="baseLookupCodeASG" value="ASG" />
							<label class="col-sm-2 control-label required-control"
								for="assetgroup"> <spring:message
									code="asset.information.assetgroup" /></label>
							<apptags:lookupField
								items="${baseASG}"
								path="astDetailsDTO.assetInformationDTO.assetGroup"
								disabled="${command.modeType eq 'V' || (command.modeType eq 'E' && command.checkTransaction eq 'Y')}" cssClass="form-control"
								hasChildLookup="false" hasId="true" showAll="false"
								selectOptionLabelCode="Select" isMandatory="true"
								showOnlyLabel="applicantinfo.label.title" />
						</c:if>
						<c:set var="baseLookupCodeTNG" value="TNG" />
						<c:set var="baseTNG"  value="${command.getLevelData(baseLookupCodeTNG)}"/>
						<c:if test="${not empty  baseTNG}">
						<!-- <div class="form-group"> -->
						<c:set var="baseLookupCodeTNG" value="TNG" />
							<label for="" class="col-sm-2 control-label required-control"><spring:message
									code="asset.information.assettype" /></label>
							<apptags:lookupField
								items="${baseTNG}"
								path="astDetailsDTO.assetInformationDTO.assetType"
								disabled="${command.modeType eq 'V'}" cssClass="form-control"
								hasChildLookup="false" hasId="true" showAll="false"
								selectOptionLabelCode="Select" isMandatory="true" />
						
						</c:if>
						</div>
<!--------------------------- condition for the asset group and asset type  end --------------- -->
							
						<div class="form-group">
							<apptags:input labelCode="asset.information.assetsimilar"
								path="astDetailsDTO.assetInformationDTO.noOfSimilarAsset"
								isDisabled="${command.modeType eq 'V'}" isMandatory="false"
								cssClass="form-control hasNumber" maxlegnth="20"></apptags:input>
						
							<label class="control-label col-sm-2" for=""> <spring:message
									code="asset.information.assetparentidenti" />
							</label>
							<div class="col-sm-4">
								<form:select
									path="astDetailsDTO.assetInformationDTO.assetParentIdentifier"
									disabled="${command.modeType eq 'V'}"
									cssClass="form-control chosen-select-no-results"
									id="astParentId">
									<form:option value="">
										<spring:message code='' text="Select" />
									</form:option>
									<c:forEach items="${command.serailNoSet}" var="serialNoSet">
										<form:option value="${serialNoSet}" code="">${serialNoSet}</form:option>
									</c:forEach>
								</form:select>
							</div>
						</div>	
						<div class="form-group">
								<apptags:input labelCode="asset.information.assetrfiid"
								path="astDetailsDTO.assetInformationDTO.rfiId"
								isDisabled="${command.modeType eq 'V'}" isMandatory="false"
								cssClass="alphaNumeric form-control" maxlegnth="4" onBlur="duplicateCheckRfId(this);"></apptags:input>
							    <apptags:input labelCode="asset.information.assetbarcodeno"
								path="astDetailsDTO.assetInformationDTO.barcodeNo"
								isDisabled="${command.modeType eq 'V'}" isMandatory="false"
								cssClass="form-control hasNumber" maxlegnth="20"></apptags:input>
						</div>
						<div class="form-group" >
						<label class="col-sm-2 control-label required-control" for="">
								<spring:message code="asset.information.assetstatus" />
							</label>
							<form:hidden path="astDetailsDTO.assetInformationDTO.assetStatus"
								id="assetStatusId"></form:hidden>
							<c:set var="baseLookupCode" value="AST" />
							<apptags:lookupField
								items="${command.getLevelData(baseLookupCode)}"
								path="astDetailsDTO.assetInformationDTO.assetStatus"
								disabled="true" cssClass="form-control" hasChildLookup="false"
								hasId="true" showAll="false" selectOptionLabelCode="Select"
								isMandatory="true" />
						
						<apptags:input labelCode="asset.information.regdet"
								path="astDetailsDTO.assetInformationDTO.registerDetail"
								isDisabled="${command.modeType eq 'V'}" isMandatory="false"
								cssClass="alphaNumeric" maxlegnth="100"></apptags:input>
						
						</div>
						<div class="form-group" >
						<apptags:input labelCode="asset.information.assetbrandname"
								path="astDetailsDTO.assetInformationDTO.brandName"
								isDisabled="${command.modeType eq 'V'}" isMandatory="false"
								cssClass="hasCharacter" maxlegnth="100"></apptags:input>
								<apptags:textArea labelCode="Remark"
								path="astDetailsDTO.assetInformationDTO.remark"
								isDisabled="${command.modeType eq 'V'}" isMandatory="false"
								cssClass="alphaNumeric" maxlegnth="100"></apptags:textArea>
								</div>
						<!------- complete------------------------- -->
						<div class="form-group">
							<label class="col-sm-2 control-label required-control"> <spring:message
									code="asset.information.assetaquation" /></label>
							<c:set var="baseLookupCode" value="AQM" />
							<apptags:lookupField
								items="${command.getLevelData(baseLookupCode)}"
								path="astDetailsDTO.assetInformationDTO.acquisitionMethod"
								disabled="${command.modeType eq 'V' || (command.modeType eq 'E' && command.checkTransaction eq 'Y')}" hasChildLookup="false"
								hasId="true" showAll="false" selectOptionLabelCode="Select"
								isMandatory="true" cssClass="form-control chosen-select-no-results" />

							<label class="col-sm-2 control-label"> <spring:message
									code="asset.information.assetinvestment" /></label>
							<c:set var="baseLookupCode" value="INR" />
							<apptags:lookupField
								items="${command.getLevelData(baseLookupCode)}"
								path="astDetailsDTO.assetInformationDTO.investmentReason"
								disabled="${command.modeType eq 'V'}" cssClass="form-control"
								hasChildLookup="false" hasId="true" showAll="false"
								selectOptionLabelCode="Select" isMandatory="false" />
						</div>
					</div>
				</div>
			
			<!----------------------------------------------- Asset information end ---------------------------------- -->
			<!----------------------------------------------- Asset inventory start ---------------------------------- -->
			<div class="panel panel-default">
				<div class="panel-heading">
					<h4 class="panel-title table" id="">
						<a data-toggle="collapse" class=""
							data-parent="#accordion_single_collapse1" href="#a1"><spring:message
								code="asset.information.assetinventoryinformation" /></a>
					</h4>
				</div>
				<div id="a1" class="panel-collapse collapse in">
					<div class="panel-body">
						<div class="form-group">
							<apptags:input labelCode="asset.information.assetinventoryno"
								path="astDetailsDTO.assetInformationDTO.assetInventoryInfoDTO.inventoryNo"
								isDisabled="${command.modeType eq 'V'}" isMandatory="false"
								cssClass="form-control hasNumber" maxlegnth="20"></apptags:input>
							<label class="col-sm-2 control-label" for="datepicker"><spring:message
									code="asset.information.assetinventoryon" /></label>
							<div class="col-sm-4">
								<div class="input-group">
									<form:input class="form-control datepicker" id="txtFromDate1"
										disabled="${command.modeType eq 'V'}"
										path="astDetailsDTO.assetInformationDTO.assetInventoryInfoDTO.lastInventoryOn"
										maxlength="10"></form:input>
									<span class="input-group-addon"><i
										class="fa fa-calendar"></i></span>
								</div>
							</div>
						</div>

						<div class="form-group">
							<apptags:input labelCode="asset.information.assetinventorynote"
								isDisabled="${command.modeType eq 'V'}"
								path="astDetailsDTO.assetInformationDTO.assetInventoryInfoDTO.inventoryNote"
								isMandatory="false" maxlegnth="100"></apptags:input>
<%-- 							<apptags:checkbox
								labelCode="asset.information.assetinventorylist" value="Y"
								disabled="${command.modeType eq 'V'}"
								path="astDetailsDTO.assetInformationDTO.assetInventoryInfoDTO.includeAssetInventoryLst"></apptags:checkbox> --%>

						</div>

					</div>
				</div>
			</div>
<!------------------------ Asset inventory end ----------------------- -->
<!------------------------ Asset posting information start  ----------------------- -->
			<div class="panel panel-default">
				<div class="panel-heading">
					<h4 class="panel-title table" id="">
						<a data-toggle="collapse" class=""
							data-parent="#accordion_single_collapse1" href="#a2"><spring:message
								code="asset.information.assetpostinginformation" /></a>
					</h4>
				</div>
				<div id="a2" class="panel-collapse collapse in">
					<div class="panel-body">
					<%-- 	<div class="form-group">
							<label class="col-sm-2 control-label" for="txtFromDate"><spring:message
									code="asset.information.assetcapateliseon" /></label>
							<div class="col-sm-4">
								<div class="input-group">
									<form:input class="form-control datepicker" id="txtFromDate"
										disabled="${command.modeType eq 'V'}"
										path="astDetailsDTO.assetInformationDTO.assetPostingInfoDTO.capitalizeOn"
										maxlength="10"></form:input>
									<span class="input-group-addon"><i
										class="fa fa-calendar"></i></span>
								</div>
							</div>

							<label class="col-sm-2 control-label" for="txtToDate"><spring:message
									code="asset.information.assetfirstaquisition" /></label>
							<div class="col-sm-4">
								<div class="input-group">
									<form:input class="form-control date datepicker" id="txtToDate"
										disabled="${command.modeType eq 'V'}"
										path="astDetailsDTO.assetInformationDTO.assetPostingInfoDTO.firstAcquisitionOn"
										maxlength="10"></form:input>
									<span class="input-group-addon"><i
										class="fa fa-calendar"></i></span>
								</div>
							</div>

						</div>

						<div class="form-group">
							<apptags:input labelCode="asset.information.assetacquisitionyear"
								isDisabled="${command.modeType eq 'V'}"
								path="astDetailsDTO.assetInformationDTO.assetPostingInfoDTO.acquisitionYear"
								isMandatory="false" cssClass="hasNumber" maxlegnth="4"></apptags:input>
							<label class="col-sm-2 control-label" for="Capitalizeon"><spring:message
									code="asset.information.assetorderon" /></label>
							<div class="col-sm-4">
								<div class="input-group">
									<form:input class="form-control datepicker" id="txtToDate1"
										disabled="${command.modeType eq 'V'}"
										path="astDetailsDTO.assetInformationDTO.assetPostingInfoDTO.orderOn"
										maxlength="10"></form:input>
									<span class="input-group-addon"><i
										class="fa fa-calendar"></i></span>
								</div>
							</div>
						</div> --%>

						<div class="form-group">
						<%-- 	<apptags:input labelCode="asset.information.assetcusodian"
								isDisabled="${command.modeType eq 'V'}"
								path="astDetailsDTO.assetInformationDTO.assetPostingInfoDTO.custodian"
								isMandatory="false"></apptags:input> --%>

							<label class="control-label col-sm-2" for=""> <spring:message
									code="asset.information.assetemployeeid" />
							</label>
							<div class="col-sm-4">
								<form:select
									path="astDetailsDTO.assetInformationDTO.assetPostingInfoDTO.employeeId"
									disabled="${command.modeType eq 'V' || (command.modeType eq 'E' && command.checkTransaction eq 'Y')}"
									cssClass="form-control chosen-select-no-results"
									id="assetEmpId">
									<form:option value="">
										<spring:message code='' text="Select" />
									</form:option>
									<c:forEach items="${command.empList}" var="employeeList">
										<form:option value="${employeeList.empId }" code="">${employeeList.empname }</form:option>
									</c:forEach>
								</form:select>
							</div>
						</div>
					<%-- 	<div class="form-group">
							<label class="control-label col-sm-2" for=""> <spring:message
									code="asset.information.location" />
							</label>
							<div class="col-sm-4">
								<form:select
									path="astDetailsDTO.assetInformationDTO.assetPostingInfoDTO.location"
									disabled="${command.modeType eq 'V'}"
									cssClass="form-control chosen-select-no-results"
									id="assetLocId">
									<form:option value="">
										<spring:message code='' text="Select" />
									</form:option>
									<c:forEach items="${command.locList}" var="locationList">
										<form:option value="${locationList.locId }" code="">${locationList.locNameEng }</form:option>
									</c:forEach>
								</form:select>
							</div>
						</div> --%>
					</div>
				</div>
			</div>
<!------------------------ Asset posting information end  ----------------------- -->
			<div class="panel panel-default">
				<div class="panel-heading">
					<h4 class="panel-title table" id="">
						<a data-toggle="collapse" class=""
							data-parent="#accordion_single_collapse1" href="#a3"><spring:message
								code="asset.information.assetspecification" /></a>
					</h4>
				</div>
				<div id="a3" class="panel-collapse collapse in">
					<div class="panel-body">
						<div class="form-group">
							<label for="text-1514452818192" class="col-sm-2 control-label"><spring:message
									code="asset.information.assetlength" /></label>
							<div class="col-sm-4">
								<div class="input-group col-sm-12 ">
									<form:input type="text"
										cssClass="decimal text-right form-control"
										disabled="${command.modeType eq 'V'}"
										path="astDetailsDTO.assetInformationDTO.assetSpecificationDTO.length"
										placeholder="99.9" maxlegnth="18"></form:input>
									<div class="input-group-field">
										<c:set var="baseLookupCode" value="UOL" />
										<apptags:lookupField
											items="${command.getLevelData(baseLookupCode)}"
											path="astDetailsDTO.assetInformationDTO.assetSpecificationDTO.lengthValue"
											disabled="${command.modeType eq 'V'}" cssClass="form-control"
											hasChildLookup="false" hasId="true" showAll="false"
											selectOptionLabelCode="Select" isMandatory="false" />
									</div>
								</div>
							</div>

							<label for="text-1514452818192" class="col-sm-2 control-label"><spring:message
									code="asset.information.assetbreadth" /></label>
							<div class="col-sm-4">
								<div class="input-group col-sm-12 ">
									<form:input type="text"
										cssClass="decimal text-right form-control"
										disabled="${command.modeType eq 'V'}"
										path="astDetailsDTO.assetInformationDTO.assetSpecificationDTO.breadth"
										placeholder="99.9" maxlegnth="18"></form:input>
									<div class="input-group-field">
										<c:set var="baseLookupCode" value="UOL" />
										<apptags:lookupField
											items="${command.getLevelData(baseLookupCode)}"
											path="astDetailsDTO.assetInformationDTO.assetSpecificationDTO.breadthValue"
											disabled="${command.modeType eq 'V'}" cssClass="form-control"
											hasChildLookup="false" hasId="true" showAll="false"
											selectOptionLabelCode="Select" isMandatory="false" />
									</div>
								</div>
							</div>
						</div>

						<div class="form-group">
							<label for="text-1514452818192" class="col-sm-2 control-label"><spring:message
									code="asset.information.assetheight" /></label>
							<div class="col-sm-4">
								<div class="input-group col-sm-12 ">
									<form:input type="text"
										cssClass="decimal text-right form-control"
										disabled="${command.modeType eq 'V'}"
										path="astDetailsDTO.assetInformationDTO.assetSpecificationDTO.height"
										placeholder="99.9" maxlegnth="18"></form:input>
									<div class="input-group-field">
										<c:set var="baseLookupCode" value="UOL" />
										<apptags:lookupField
											items="${command.getLevelData(baseLookupCode)}"
											path="astDetailsDTO.assetInformationDTO.assetSpecificationDTO.heightValue"
											disabled="${command.modeType eq 'V'}" cssClass="form-control"
											hasChildLookup="false" hasId="true" showAll="false"
											selectOptionLabelCode="Select" isMandatory="false" />
									</div>
								</div>
							</div>

							<label for="text-1514452818192" class="col-sm-2 control-label"><spring:message
									code="asset.information.assetwidth" /></label>
							<div class="col-sm-4">
								<div class="input-group col-sm-12 ">
									<form:input type="text"
										cssClass="decimal text-right form-control"
										disabled="${command.modeType eq 'V'}"
										path="astDetailsDTO.assetInformationDTO.assetSpecificationDTO.width"
										placeholder="99.9" maxlegnth="18"></form:input>
									<div class="input-group-field">
										<c:set var="baseLookupCode" value="UOL" />
										<apptags:lookupField
											items="${command.getLevelData(baseLookupCode)}"
											path="astDetailsDTO.assetInformationDTO.assetSpecificationDTO.widthValue"
											disabled="${command.modeType eq 'V'}" cssClass="form-control"
											hasChildLookup="false" hasId="true" showAll="false"
											selectOptionLabelCode="Select" isMandatory="false" />
									</div>
								</div>
							</div>
						</div>

						<div class="form-group">
							<label for="text-1514452818192" class="col-sm-2 control-label"><spring:message
									code="asset.information.assetwieght" /></label>
							<div class="col-sm-4">
								<div class="input-group col-sm-12 ">
									<form:input type="text"
										cssClass="decimal text-right form-control"
										disabled="${command.modeType eq 'V'}"
										path="astDetailsDTO.assetInformationDTO.assetSpecificationDTO.weight"
										placeholder="99.9" maxlegnth="18"></form:input>
									<div class="input-group-field">
										<c:set var="baseLookupCode" value="UOW" />
										<apptags:lookupField
											items="${command.getLevelData(baseLookupCode)}"
											path="astDetailsDTO.assetInformationDTO.assetSpecificationDTO.weightValue"
											disabled="${command.modeType eq 'V'}" cssClass="form-control"
											hasChildLookup="false" hasId="true" showAll="false"
											selectOptionLabelCode="Select" isMandatory="false" />
									</div>
								</div>
							</div>

							<label for="text-1514452818192" class="col-sm-2 control-label"><spring:message
									code="asset.information.assetarea" /></label>
							<div class="col-sm-4">
								<div class="input-group col-sm-12 ">
									<form:input type="text"
										cssClass="decimal text-right form-control"
										disabled="${command.modeType eq 'V'}"
										path="astDetailsDTO.assetInformationDTO.assetSpecificationDTO.area"
										placeholder="99.9" maxlegnth="18"></form:input>
									<div class="input-group-field">
										<c:set var="baseLookupCode" value="UOA" />
										<apptags:lookupField
											items="${command.getLevelData(baseLookupCode)}"
											path="astDetailsDTO.assetInformationDTO.assetSpecificationDTO.areaValue"
											disabled="${command.modeType eq 'V'}" cssClass="form-control"
											hasChildLookup="false" hasId="true" showAll="false"
											selectOptionLabelCode="Select" isMandatory="false" />
									</div>
								</div>
							</div>
						</div>

						<div class="form-group">
							<label for="text-1514452818192" class="col-sm-2 control-label"><spring:message
									code="asset.information.assetvolume" /></label>
							<div class="col-sm-4">
								<div class="input-group col-sm-12 ">
									<form:input type="text"
										cssClass="decimal text-right form-control"
										disabled="${command.modeType eq 'V'}"
										path="astDetailsDTO.assetInformationDTO.assetSpecificationDTO.volume"
										placeholder="99.9" maxlegnth="18"></form:input>
									<div class="input-group-field">
										<c:set var="baseLookupCode" value="UOV" />
										<apptags:lookupField
											items="${command.getLevelData(baseLookupCode)}"
											path="astDetailsDTO.assetInformationDTO.assetSpecificationDTO.volumeValue"
											disabled="${command.modeType eq 'V'}" cssClass="form-control"
											hasChildLookup="false" hasId="true" showAll="false"
											selectOptionLabelCode="Select" isMandatory="false" />
									</div>
								</div>
							</div>
							<label for="text-1514452818192" class="col-sm-2 control-label"><spring:message
									code="asset.information.assetcarpet" /></label>
							<div class="col-sm-4">
								<div class="input-group col-sm-12 ">
									<form:input type="text"
										cssClass="decimal text-right form-control"
										disabled="${command.modeType eq 'V'}"
										path="astDetailsDTO.assetInformationDTO.assetSpecificationDTO.carpet"
										placeholder="99.9" maxlegnth="18"></form:input>
									<div class="input-group-field">
										<c:set var="baseLookupCode" value="UOA" />
										<apptags:lookupField
											items="${command.getLevelData(baseLookupCode)}"
											path="astDetailsDTO.assetInformationDTO.assetSpecificationDTO.carpetValue"
											disabled="${command.modeType eq 'V'}" cssClass="form-control"
											hasChildLookup="false" hasId="true" showAll="false"
											selectOptionLabelCode="Select" isMandatory="false" />
									</div>
								</div>
							</div>
						</div>
						<div class="form-group">
							<apptags:input labelCode="asset.information.no.of.floor"
								isDisabled="${command.modeType eq 'V'}"
								path="astDetailsDTO.assetInformationDTO.assetSpecificationDTO.noOfFloor"
								isMandatory="false" cssClass="hasNumber text-right form-control" maxlegnth="12"></apptags:input>


						</div>
					</div>
				</div>

			</div>
			</div>
		
		<c:if test="${command.approvalProcess ne 'Y' }">
			<div class="text-center">
				<c:choose>
					<c:when test="${command.modeType eq 'C' || command.modeType eq 'V'}">
					<c:choose>
						<c:when test="${command.modeType eq 'C' && command.approvalProcess eq 'SEND'}">
							<c:set var="backButtonAction" value="backToDashBoard()" />
						</c:when>
						<c:otherwise>
							<c:set var="backButtonAction" value="backFormAstInfo()" />
						</c:otherwise>
					</c:choose>
					</c:when>
					<c:otherwise>
						<c:set var="backButtonAction" value="backToHomePage()" />
					</c:otherwise>
				</c:choose>
				<button type="button" class="btn btn-danger" name="button" id="Back"
					value="Back" onclick="${backButtonAction}">
					<spring:message code="asset.information.back" />
				</button>
				<c:if test="${command.modeType eq 'C'}">
					<button type="Reset" class="btn btn-warning" onclick="resetInfo()">
						<spring:message code="reset.msg" text="Reset" />
					</button>
				</c:if>
				<c:if test="${command.modeType eq 'C' || command.modeType eq 'E'}">
					<button type="button" class="button-input btn btn-success"
						name="button" value="Save" onclick="saveAssetInformation(this)"
						id="save">
						<spring:message code="asset.information.save&continue" />
					</button>
				</c:if>
			</div>
		</c:if>
	</form:form>
</div>