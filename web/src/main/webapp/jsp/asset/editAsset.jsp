<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/asset/editAsset.js"></script>
<apptags:breadcrumb></apptags:breadcrumb>
<div class="content animated top">
	<div class="widget">
		<div class="widget-header">
			<h2>
				<spring:message code="asset.information.management"
					text="Asset Registration" />
			</h2>
			<div class="additional-btn">
				<a href="#" data-toggle="tooltip" data-original-title="Help"><i
					class="fa fa-question-circle fa-lg"></i><span class="hide"><spring:message
							code="asset.information.help" /></span></a>
			</div>
		</div>
		<div class="pagediv">
			<div class="widget-content padding">
				<form:form action="AssetRegistration.html" id="informationTabUpdate"
					method="post" class="form-horizontal">
					<div class="panel-group accordion-toggle"
						id="accordion_single_collapse1">
						<div class="panel panel-default">
							<div class="panel-heading">
								<h4 class="panel-title">
									<a data-toggle="collapse" class=""
										data-parent="#accordion_single_collapse1" href="#Applicant"><spring:message
											code="asset.information.assettype" /></a>
								</h4>
							</div>
							<div id="Applicant" class="panel-collapse collapse in">
								<div class="panel-body">
									<div class="form-group">
							<%-- <apptags:input labelCode="asset.information.assetid"
								path="astDetailsDTO.assetInformationDTO.assetId"
								isMandatory="false"
								isDisabled="${command.modeType eq 'C'|| command.modeType eq 'V' || command.modeType eq 'E'}"></apptags:input> --%>
								
								<apptags:input labelCode="asset.information.assetcode"
								path="astDetailsDTO.assetInformationDTO.astCode"
								isMandatory="false"
								isDisabled="${command.modeType eq 'C'|| command.modeType eq 'V' || command.modeType eq 'E'}" ></apptags:input>
								
							<apptags:input labelCode="asset.information.assetsrno"
								path="astDetailsDTO.assetInformationDTO.serialNo"
								isDisabled="true" isMandatory="true"
								cssClass="alphaNumeric"></apptags:input>
						</div>
						<div class="form-group">
						<label class="col-sm-2 control-label required-control"><spring:message
									code="asset.information.assetname" /></label>
							<div class="col-sm-4">
								<form:input path="astDetailsDTO.assetInformationDTO.assetName"
									cssClass="form-control hasCharacter" id="assetName"
									data-rule-required="true" onblur="validateDuplicateAsset(this)"
									isMandatory="true" disabled="true" />
							</div>
							<apptags:textArea labelCode="asset.information.assetdetails"
								path="astDetailsDTO.assetInformationDTO.details"
								isDisabled="true" isMandatory="true"
								cssClass="alphaNumeric"></apptags:textArea>
						</div>
						<div class="form-group">
						<apptags:input labelCode="asset.information.assetidenti"
								path="astDetailsDTO.assetInformationDTO.assetModelIdentifier"
								isDisabled="true" isMandatory="false"
								cssClass="alphaNumeric"></apptags:input>
						<apptags:textArea labelCode="asset.information.purpose"
								path="astDetailsDTO.assetInformationDTO.purpose"
								isDisabled="true" isMandatory="true"
								cssClass="alphaNumeric"></apptags:textArea>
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
						<c:set var="baseLookupCodeACL" value="ACL" />
							<label class="col-sm-2 control-label required-control"
								for="assetgroup"> <spring:message
									code="asset.info.assetclass" /></label>
							<apptags:lookupField
								items="${command.getLevelData(baseLookupCodeACL)}"
								path="astDetailsDTO.assetInformationDTO.assetClass2"
								disabled="true" cssClass="form-control"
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
						<div class="form-group">
							<apptags:input labelCode="asset.information.assetsimilar"
								path="astDetailsDTO.assetInformationDTO.noOfSimilarAsset"
								isDisabled="true" isMandatory="false"
								cssClass="form-control hasNumber"></apptags:input>
						
							<label class="control-label col-sm-2" for=""> <spring:message
									code="asset.information.assetparentidenti" />
							</label>
							<div class="col-sm-4">
								<form:select
									path="astDetailsDTO.assetInformationDTO.assetParentIdentifier"
									disabled="true"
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
								isDisabled="true" isMandatory="false"
								cssClass="alphaNumeric"></apptags:input>

							<apptags:input labelCode="asset.information.assetbarcodeno"
								path="astDetailsDTO.assetInformationDTO.barcodeNo"
								isDisabled="true" isMandatory="false"
								cssClass="form-control hasNumber"></apptags:input>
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
								isDisabled="true" isMandatory="false"
								cssClass="alphaNumeric"></apptags:input>
						
						</div>
						<div class="form-group" >
						<apptags:input labelCode="asset.information.assetbrandname"
								path="astDetailsDTO.assetInformationDTO.brandName"
								isDisabled="true" isMandatory="false"
								cssClass="hasCharacter"></apptags:input>
								<apptags:textArea labelCode="Remark"
								path="astDetailsDTO.assetInformationDTO.remark"
								isDisabled="true" isMandatory="false"
								cssClass="alphaNumeric"></apptags:textArea>
								</div>
						<!------- complete------------------------- -->
						<div class="form-group">
							<label class="col-sm-2 control-label required-control"> <spring:message
									code="asset.information.assetaquation" /></label>
							<c:set var="baseLookupCode" value="AQM" />
							<apptags:lookupField
								items="${command.getLevelData(baseLookupCode)}"
								path="astDetailsDTO.assetInformationDTO.acquisitionMethod"
								disabled="true" hasChildLookup="false"
								hasId="true" showAll="false" selectOptionLabelCode="Select"
								isMandatory="true" cssClass="form-control" />

							<label class="col-sm-2 control-label"> <spring:message
									code="asset.information.assetinvestment" /></label>
							<c:set var="baseLookupCode" value="INR" />
							<apptags:lookupField
								items="${command.getLevelData(baseLookupCode)}"
								path="astDetailsDTO.assetInformationDTO.investmentReason"
								disabled="true" cssClass="form-control"
								hasChildLookup="false" hasId="true" showAll="false"
								selectOptionLabelCode="Select" isMandatory="false" />
						</div>
									<div class="form-group">
										<label for="" class="col-sm-2 control-label"><spring:message
												code="asset.information.maintainanceType" /></label>
										<div class="col-sm-4">
											<form:select path="" id="accountCode" cssClass="form-control"
												onchange="openAST(this.value)">
												<form:option value="" selected="selected">
													<spring:message code="asset.info.select" />
												</form:option>
												<form:option value="showAstInfoPage">
													<spring:message code="asset.maintainanceType.changeInfo" />
												</form:option>
												<form:option value="showAstClsPage" selected="">
													<spring:message code=""  text="Change Location Details"/>
												</form:option>
												<form:option value="showAstPurchPage">
													<spring:message
														code="" text="Change Acquisition Details" />
												</form:option>
												<form:option value="showAstRealEstate">
													<spring:message
														code="" text="Change Asset Real Estate" />
												</form:option>
												<form:option value="showAstSerPage">
													<spring:message code="asset.maintainanceType.changeService" />
												</form:option>
											<%-- 	<form:option value="showAstInsuPage">
													<spring:message
														code="asset.maintainanceType.changeInsurance" />
												</form:option> --%>
												<form:option value="showAstInsuPageDataTable">
													<spring:message
														code="asset.maintainanceType.changeInsurance" />
												</form:option>
												<form:option value="showAstLeasePage">
													<spring:message code="asset.maintainanceType.changeLease" />
												</form:option>
												<form:option value="showAstDepreChartPage">
													<spring:message
														code="asset.maintainanceType.changeDepreciation" />
												</form:option>
												<form:option value="showAstLinePage">
													<spring:message code="asset.maintainanceType.changeLinear" />
												</form:option>
												<form:option value="showAstDocDet">
													<spring:message
														code="asset.maintainanceType.changeDocument" />
												</form:option>
											</form:select>
										</div>
									</div>
								</div>
							</div>
						</div>
					</div>
					<div class="text-center">
						<c:if test="${command.modeType eq 'E'}">
							<button type="button" class="btn btn-danger" name="button"
								id="Back" value="Back" onclick="backToSearch()">
								<spring:message code="asset.information.back" />
							</button>
						</c:if>
					</div>
				</form:form>
			</div>
		</div>
	</div>
</div>