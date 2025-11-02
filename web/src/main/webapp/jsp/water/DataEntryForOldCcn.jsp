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
<script type="text/javascript" src="js/water/dataEntry.js"></script>

 <div id="validationDiv">
  <apptags:breadcrumb></apptags:breadcrumb>
<div class="content animated slideInDown">
		<!-- Start info box -->
	<div class="widget">
			<div class="widget-header">
				<h2>Prior To 2001/2002 CCN Master</h2>
				<div class="additional-btn">
					<a href="#" data-toggle="tooltip" data-original-title="Help"><i class="fa fa-question-circle fa-lg"></i><span class="hide">Help</span></a>
				</div>
			</div>	
	 <c:choose>
	 <c:when test="${command.editFlag eq 'Y'}">
		
			<div class="widget-content padding">
				<div class="error-div alert alert-danger alert-dismissible" id="errorDivId" style="display: none;">
				<button type="button" class="close" onclick="closeOutErrBox()" aria-label="Close"><span aria-hidden="true">&times;</span></button>
	             	</div>
				<form:form action="EditCcnDataEntry.html" class="form-horizontal form" name="ccnDataEntry" id="ccnDataEntry">
				<jsp:include page="/jsp/tiles/validationerror.jsp" />
					<div class="form-group">
						<label for="" class="col-sm-2 control-label">CCN Number<span class="mand">*</span></label>
						<div class="col-sm-4">
							<form:input path="editCcnNumber" id="oldCcnNumberEdit" name="" maxlength="10"   class="form-control" type="text"  />
						</div>
					</div>
					<div class="form-group"> 		
						    <div class="text-center padding-bottom-10">
				            <button type="button"  id ="searchCcnData"  class="btn btn-info" onclick="getCcnDataByCcnNum(this)"><i class="fa fa-search"></i>Get CCN Details</button>
			           </div>
			          </div>
					<form:hidden path="" id = "maxDate"   value="${command.cutDate}"/>
					
					<h4>Consumer Details</h4>
					<div class="form-group">
						<label for="" class="col-sm-2 control-label">CCN<span class="mand">*</span></label>
						<div class="col-sm-4">
							<form:input path="oldCcnMaster.oldCcnNumber" id="oldCcnNumber" name="" maxlength="10" readonly="true" class="form-control" type="text"  />
						</div>
						<label for="" class="col-sm-2 control-label">CCN Status</label>
						<div class="col-sm-4">
							<form:input name="" class="form-control" type="text" value="MNCX" readonly="true" path="oldCcnMaster.oldCcnStatus"/>
						</div>
					</div>
					 
					<div class="form-group">
						 <label class="control-label col-sm-2"><spring:message code="water.ward"/><span
						class="mand">*</span></label>
							<div class="col-sm-4 ">
							
							<form:input name="" type="text" class="form-control "
													path="" id="wardZone" maxlength="100" value="${command.empLocation}" readonly="true"></form:input>
							
							<%-- <form:select path="oldCcnMaster.oldCcnLocation" id="ward" onchange="getWardWiseZone()" cssClass="form-control chosen-select-no-results"
									   data-rule-required="true">
									<form:option value="">Select</form:option>
									 <c:forEach items="${command.wardLists}" var="lookUp">
										 <form:option value="${lookUp.lookUpId}">${lookUp.lookUpCode}</form:option>
										 </c:forEach>  
							</form:select>	 --%>
							</div>
						<label for="" class="col-sm-2 control-label">Binder Number<span class="mand">*</span></label>
						<div class="col-sm-4">
							<form:input path="oldCcnMaster.oldCcnBinder" id="binder"   name="" class="form-control hasNumber" type="text" value="" />
						</div>
					</div>
					<div class="form-group">
						<label for="" class="col-sm-2 control-label">Folio Number<span class="mand">*</span></label>
						<div class="col-sm-4">
							<form:input name="" class="form-control hasNumber" id="folio" type="text" value="" maxlength="3" path="oldCcnMaster.oldCcnFolio"/>
						</div>
						<label for="" class="col-sm-2 control-label">Section<span class="mand">*</span></label>
						<div class="col-sm-4">
							<c:set var="baseLookupCode" value="WSC" /> 
										<form:select path="oldCcnMaster.oldSecId" 
											class="form-control"   onchange="dateChangeBasedOnSection()" id="oldSecId" >
											<form:option value="0">Select</form:option>
											<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
												<form:option value="${lookUp.lookUpId}" >${lookUp.lookUpDesc}</form:option>
											</c:forEach>
										</form:select>
						</div>
					</div>
					<h4>Prior To 2001/2002 Details</h4>
						 
					<div class="form-group">
						<label for="" class="col-sm-2 control-label">Name<span class="mand">*</span></label>
						<div class="col-sm-4">
							<form:input name="" class="form-control hasCharacter" maxlength="25" id="name" type="text" value="" path="oldCcnMaster.oldCcnName"/>
						</div>
						<label for="" class="col-sm-2 control-label">Sac Number</label>
						<div class="col-sm-4">
							<form:input name="" maxlength="15" class="col-sm-6 form-control" type="text" id="sacNo" value="" path="oldCcnMaster.oldSacNo"/>
							<span class="mand">(Ex.AX1111111111111,AX2222222222222)</span>
						</div>
					</div>
					<h4>Site Address Details</h4>
					<div class="form-group">
						<label for="" class="col-sm-2 control-label">Contact Person<span class="mand">*</span></label>
						<div class="col-sm-4">
							<form:input name="" class="form-control hasCharacter" maxlength="25" type="text" id="contactPerson" value="" path="oldCcnMaster.oldCcnContactName"/>
						</div>
						<label for="" class="col-sm-2 control-label">Building Name<span class="mand">*</span></label>
						<div class="col-sm-4">
							<form:input name="" id="buildIngName" class="form-control" type="text" maxlength="25" value="" path="oldCcnMaster.ccnAddressDetails[0].csOldAddLine1"/>
						</div>
					</div>
					<div class="form-group">
						<label for="" class="col-sm-2 control-label">Plot Number<span class="mand">*</span></label>
						<div class="col-sm-4">
							<form:input name="" class="form-control" id="plotNo" maxlength="7" type="text" value="" path="oldCcnMaster.ccnAddressDetails[0].csOldAddLine2"/>
						</div>
						<label for="" class="col-sm-2 control-label">Street Name<span class="mand">*</span></label>
						<div class="col-sm-4">
							<form:input name="" class="form-control" id="streetName"  maxlength="25" type="text" value="" path="oldCcnMaster.ccnAddressDetails[0].csOldAddLine3"/>
						</div>
					</div>
					<div class="form-group">
						<label for="" class="col-sm-2 control-label">Area<span class="mand">*</span></label>
						<div class="col-sm-4">
							<form:input name="" class="form-control" id="areaName"  maxlength="25" type="text" value="" path="oldCcnMaster.ccnAddressDetails[0].csOldAddLine4"/>
						</div>
						<label for="" class="col-sm-2 control-label">Pin Code<span class="mand">*</span></label>
						<div class="col-sm-4">
							<form:input name="" class="form-control hasNumber" id="pinCode" maxlength="6" type="text" value="" path="oldCcnMaster.ccnAddressDetails[0].csOldPinCode"/>
						</div>
					</div>
					
			<form:hidden path="editFlag" id="editFlag"/>
					<h4>Bill Mailing Address Details</h4>
				  <div class="form-group">
						<div class="col-sm-offset-2 col-sm-4">
							<form:checkbox id="addressCheck" name="" value="Y" class="pull-left" path="oldCcnMaster.addressFlag"/>
							<p class="text-bold pull-left padding-top-5 padding-left-10">Bill Mailing Address Same As Site Address</p>
						</div>
					</div>
					<div class="clear"></div>  
					<div class="form-group">
						<label for="" class="col-sm-2 control-label">Contact Person<span class="mand">*</span></label>
						<div class="col-sm-4">
							<form:input name="" class="form-control hasCharacter"  maxlength="25" id="bmContactPerson" type="text" value="" path="oldCcnMaster.oldccnNameForContact"/>
						</div>
						<label for="" class="col-sm-2 control-label">Building Name<span class="mand">*</span></label>
						<div class="col-sm-4"> 
							<form:input name="" class="form-control" id="bmBuildIngName"  maxlength="25" type="text" value="" path="oldCcnMaster.ccnAddressDetails[0].csOldPostalAddLine1"/>
						</div>
					</div>
					<div class="form-group">
						<label for="" class="col-sm-2 control-label">Plot Number<span class="mand">*</span></label>
						<div class="col-sm-4">
							<form:input name="" class="form-control" id="bmPlotNo" maxlength="7" type="text" value="" path="oldCcnMaster.ccnAddressDetails[0].csOldPostalAddLine2"/>
						</div>
						<label for="" class="col-sm-2 control-label">Street Name<span class="mand">*</span></label>
						<div class="col-sm-4">
							<form:input name="" class="form-control" id="bmStreetName" maxlength="25" type="text" value="" path="oldCcnMaster.ccnAddressDetails[0].csOldPostalAddLine3"/>
						</div>
					</div>
					<div class="form-group">
						<label for="" class="col-sm-2 control-label">Area<span class="mand">*</span></label>
						<div class="col-sm-4">
							<form:input name="" class="form-control" id="bmAreaName" maxlength="25" type="text" value="" path="oldCcnMaster.ccnAddressDetails[0].csOldPostalAddLine4"/>
						</div>
						<label for="" class="col-sm-2 control-label">Pin Code<span class="mand">*</span></label>
						<div class="col-sm-4">
							<form:input name="" class="form-control hasNumber" id="bmPinCode" maxlength="6" type="text" value="" path="oldCcnMaster.ccnAddressDetails[0].csOldPinCodePostal"/>
						</div>
					</div>
					<h4>Communication Details</h4>
					<div class="form-group">
						<label for="" class="col-sm-2 control-label">Phone 1</label>
						<div class="col-sm-4">
							<form:input name="" class="form-control hasMobileNo"  maxlength="10" type="text" value="" path="oldCcnMaster.oldCcnphoneNum1"/>
						</div>
						<label for="" class="col-sm-2 control-label">Phone 2</label>
						<div class="col-sm-4">
							<form:input name="" class="form-control hasMobileNo" type="text" maxlength="10" value="" path="oldCcnMaster.oldCcnphoneNum2"/>
						</div>
					</div>
					<div class="form-group">
						<label for="" class="col-sm-2 control-label">Mobile</label>
						<div class="col-sm-4">
							<form:input name="" class="form-control hasMobileNo" id="mobileNo" type="text" maxlength="10" value="" path="oldCcnMaster.oldCcnMobile"/>
						</div>
						<label for="" class="col-sm-2 control-label">Fax</label>
						<div class="col-sm-4">
							<form:input name="" class="form-control hasNumber" maxlength="11" type="text" value="" path="oldCcnMaster.oldCcnFax"/>
						</div>
					</div>
					<div class="form-group">
						<label for="" class="col-sm-2 control-label">Email</label>
						<div class="col-sm-4">
							<form:input name="" class="form-control" type="text" value="" path="oldCcnMaster.oldCcnEmail"/>
						</div>
					</div>
					<h4>CCN Cut Details</h4>
					<div class="form-group">
						<label for="" class="col-sm-2 control-label">Cut Date<span class="mand">*</span></label>
						<div class="col-sm-4">
						 
							<div class="input-group">
								<form:input path="oldCcnMaster.oldCcnCutdate" type="text" id="mrdDate"
									class="lessthancurrdate form-control" readonly='true'  ></form:input>
								<label for="datepicker" class="input-group-addon"><i
									class="fa fa-calendar"></i></label>
							</div>
						</div>
					</div>
					<div class="text-center col-sm-12 margin-top-10 margin-bottom-10">
						<button type="button" class="btn btn-success"
							onclick="return saveDataEntry(this);"><spring:message code="water.Save"/></button>	
						<button type="reset" class="btn btn-warning" onclick="return resetData(this);" title="Reset"><i class="fa fa-undo padding-right-5" aria-hidden="true"></i>Reset</button>
					</div>
				</form:form>
			</div>
		 
		 </c:when>
		 <c:otherwise>
					      	
		 
			<div class="widget-content padding">
			
				<div class="error-div alert alert-danger alert-dismissible" id="errorDivId" style="display: none;">
				<button type="button" class="close" onclick="closeOutErrBox()" aria-label="Close"><span aria-hidden="true">&times;</span></button>
	             	</div>
				<form:form action="CcnDataEntry.html" class="form-horizontal form" name="ccnDataEntry" id="ccnDataEntry">
				<jsp:include page="/jsp/tiles/validationerror.jsp" />
					<div class="form-group">
						<label for="" class="col-sm-2 control-label">CCN Type<span class="mand">*</span></label>
						<div class="col-sm-4">
							<form:select  path='' type="form:select" class="form-control chosen-form:select" name="form:select-1491809599184" id="form:select-1491809599184">
								<option value="option-1" >Prior to 2001/2002 CCN</option>
							</form:select>
						</div>
					</div>
					
						<form:hidden path="" id = "maxDate"   value="${command.cutDate}"/>
					<h4>Consumer Details</h4>
					<div class="form-group">
						<label for="" class="col-sm-2 control-label">CCN<span class="mand">*</span></label>
						<div class="col-sm-4">
							<form:input path="oldCcnMaster.oldCcnNumber" id="oldCcnNumber" name="" maxlength="10" onchange="getCcnFromCcnMaster()" class="form-control" type="text"  />
						</div>
						<label for="" class="col-sm-2 control-label">CCN Status</label>
						<div class="col-sm-4">
							<form:input name="" class="form-control" type="text" value="MNCX" readonly="true" path="oldCcnMaster.oldCcnStatus"/>
						</div>
					</div>
					 
					<div class="form-group">
						 <label class="control-label col-sm-2"><spring:message code="water.ward"/><span
						class="mand">*</span></label>
							<div class="col-sm-4 ">
							
							<form:input name="" type="text" class="form-control "
													path="" id="wardZone" maxlength="100" value="${command.empLocation}" readonly="true"></form:input>
							
							<%-- <form:select path="oldCcnMaster.oldCcnLocation" id="ward" onchange="getWardWiseZone()" cssClass="form-control chosen-select-no-results"
									   data-rule-required="true">
									<form:option value="">Select</form:option>
									 <c:forEach items="${command.wardLists}" var="lookUp">
										 <form:option value="${lookUp.lookUpId}">${lookUp.lookUpCode}</form:option>
										 </c:forEach>  
							</form:select>	 --%>
							</div>
						<label for="" class="col-sm-2 control-label">Binder Number<span class="mand">*</span></label>
						<div class="col-sm-4">
							<form:input path="oldCcnMaster.oldCcnBinder" id="binder"  name="" class="form-control hasNumber" type="text" value="" />
						</div>
					</div>
					<div class="form-group">
						<label for="" class="col-sm-2 control-label">Folio Number<span class="mand">*</span></label>
						<div class="col-sm-4">
							<form:input name="" class="form-control hasNumber" id="folio" type="text" value="" maxlength="3" path="oldCcnMaster.oldCcnFolio"/>
						</div>
						<label for="" class="col-sm-2 control-label">Section<span class="mand">*</span></label>
						<div class="col-sm-4">
							<c:set var="baseLookupCode" value="WSC" /> 
										<form:select path="oldCcnMaster.oldSecId"  
											class="form-control"  onchange="dateChangeBasedOnSection();"    id="oldSecId" >
											<form:option value="0">Select</form:option>
											<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
												<form:option value="${lookUp.lookUpId}" >${lookUp.lookUpDesc}</form:option>
											</c:forEach>
										</form:select>
						</div>
					</div>
					<h4>Prior To 2001/2002 Details</h4>
					<div class="form-group">
						<label for="" class="col-sm-2 control-label">Name<span class="mand">*</span></label>
						<div class="col-sm-4">
							<form:input name="" class="form-control hasCharacter"  maxlength="25" id="name" type="text" value="" path="oldCcnMaster.oldCcnName"/>
						</div>
						<label for="" class="col-sm-2 control-label">Sac Number</label>
						<div class="col-sm-4">
							<form:input name="" maxlength="15" class="col-sm-6 form-control" type="text" id="sacNo" value="" path="oldCcnMaster.oldSacNo"/>
							<span class="mand">(Ex.AX1111111111111,AX2222222222222)</span>
						</div>
					</div>
					<h4>Site Address Details</h4>
					<div class="form-group">
						<label for="" class="col-sm-2 control-label">Contact Person<span class="mand">*</span></label>
						<div class="col-sm-4">
							<form:input name="" class="form-control hasCharacter"  maxlength="25" type="text" id="contactPerson" value="" path="oldCcnMaster.oldCcnContactName"/>
						</div>
						<label for="" class="col-sm-2 control-label">Building Name<span class="mand">*</span></label>
						<div class="col-sm-4">
							<form:input name="" id="buildIngName" class="form-control"  maxlength="25" type="text" value="" path="oldCcnMaster.ccnAddressDetails[0].csOldAddLine1"/>
						</div>
					</div>
					<div class="form-group">
						<label for="" class="col-sm-2 control-label">Plot Number<span class="mand">*</span></label>
						<div class="col-sm-4">
							<form:input name="" class="form-control" id="plotNo"  maxlength="7" type="text" value="" path="oldCcnMaster.ccnAddressDetails[0].csOldAddLine2"/>
						</div>
						<label for="" class="col-sm-2 control-label">Street Name<span class="mand">*</span></label>
						<div class="col-sm-4">
							<form:input name="" class="form-control" id="streetName"  maxlength="25" type="text" value="" path="oldCcnMaster.ccnAddressDetails[0].csOldAddLine3"/>
						</div>
					</div>
					<div class="form-group">
						<label for="" class="col-sm-2 control-label">Area<span class="mand">*</span></label>
						<div class="col-sm-4">
							<form:input name="" class="form-control" id="areaName"   maxlength="25" type="text" value="" path="oldCcnMaster.ccnAddressDetails[0].csOldAddLine4"/>
						</div>
						<label for="" class="col-sm-2 control-label">Pin Code<span class="mand">*</span></label>
						<div class="col-sm-4">
							<form:input name="" class="form-control hasNumber" id="pinCode" maxlength="6" type="text" value="" path="oldCcnMaster.ccnAddressDetails[0].csOldPinCode"/>
						</div>
					</div>
					<h4>Bill Mailing Address Details</h4>
					<div class="form-group">
						<div class="col-sm-offset-2 col-sm-4">
							<form:checkbox id="addressCheck" name="" value="Y" class="pull-left" path="oldCcnMaster.addressFlag"/>
							<p class="text-bold pull-left padding-top-5 padding-left-10">Bill Mailing Address Same As Site Address</p>
						</div>
					</div>
					<div class="clear"></div>
					<div class="form-group">
						<label for="" class="col-sm-2 control-label">Contact Person<span class="mand">*</span></label>
						<div class="col-sm-4">
							<form:input name="" class="form-control hasCharacter"  maxlength="25" id="bmContactPerson" type="text" value="" path=""/>
						</div>
						<label for="" class="col-sm-2 control-label">Building Name<span class="mand">*</span></label>
						<div class="col-sm-4"> 
							<form:input name="" class="form-control" id="bmBuildIngName"  maxlength="25" type="text" value="" path="oldCcnMaster.ccnAddressDetails[0].csOldPostalAddLine1"/>
						</div>
					</div>
					<div class="form-group">
						<label for="" class="col-sm-2 control-label">Plot Number<span class="mand">*</span></label>
						<div class="col-sm-4">
							<form:input name="" class="form-control" id="bmPlotNo"   maxlength="7" type="text" value="" path="oldCcnMaster.ccnAddressDetails[0].csOldPostalAddLine2"/>
						</div>
						<label for="" class="col-sm-2 control-label">Street Name<span class="mand">*</span></label>
						<div class="col-sm-4">
							<form:input name="" class="form-control" id="bmStreetName"  maxlength="25" type="text" value="" path="oldCcnMaster.ccnAddressDetails[0].csOldPostalAddLine3"/>
						</div>
					</div>
					<div class="form-group">
						<label for="" class="col-sm-2 control-label">Area<span class="mand">*</span></label>
						<div class="col-sm-4">
							<form:input name="" class="form-control" id="bmAreaName"   maxlength="25" type="text" value="" path="oldCcnMaster.ccnAddressDetails[0].csOldPostalAddLine4"/>
						</div>
						<label for="" class="col-sm-2 control-label">Pin Code<span class="mand">*</span></label>
						<div class="col-sm-4">
							<form:input name="" class="form-control hasNumber" id="bmPinCode" maxlength="6" type="text" value="" path="oldCcnMaster.ccnAddressDetails[0].csOldPinCodePostal"/>
						</div>
					</div>
					<h4>Communication Details</h4>
					<div class="form-group">
						<label for="" class="col-sm-2 control-label">Phone 1</label>
						<div class="col-sm-4">
							<form:input name="" class="form-control hasMobileNo"  maxlength="10" type="text" value="" path="oldCcnMaster.oldCcnphoneNum1"/>
						</div>
						<label for="" class="col-sm-2 control-label">Phone 2</label>
						<div class="col-sm-4">
							<form:input name="" class="form-control hasMobileNo" type="text" maxlength="10" value="" path="oldCcnMaster.oldCcnphoneNum2"/>
						</div>
					</div>
					<div class="form-group">
						<label for="" class="col-sm-2 control-label">Mobile</label>
						<div class="col-sm-4">
							<form:input name="" class="form-control hasMobileNo" id="mobileNo" type="text" maxlength="10" value="" path="oldCcnMaster.oldCcnMobile"/>
						</div>
						<label for="" class="col-sm-2 control-label">Fax</label>
						<div class="col-sm-4">
							<form:input name="" class="form-control hasNumber" maxlength="11" type="text" value="" path="oldCcnMaster.oldCcnFax"/>
						</div>
					</div>
					<div class="form-group">
						<label for="" class="col-sm-2 control-label">Email</label>
						<div class="col-sm-4">
							<form:input name="" class="form-control" type="text" value="" path="oldCcnMaster.oldCcnEmail"/>
						</div>
					</div>
					<h4>CCN Cut Details</h4>
					<div class="form-group">
						<label for="" class="col-sm-2 control-label">Cut Date<span class="mand">*</span></label>
						<div class="col-sm-4">
						 
							<div class="input-group">
								<form:input path="oldCcnMaster.oldCcnCutdate" type="text" id="mrdDate"
									class="lessthancurrdate form-control" readonly='true'  ></form:input>
								<label for="datepicker" class="input-group-addon"><i
									class="fa fa-calendar"></i></label>
							</div>
						</div>
					</div>
					<div class="text-center col-sm-12 margin-top-10 margin-bottom-10">
						<button type="button" class="btn btn-success"
							onclick="return saveDataEntry(this);"><spring:message code="water.Save"/></button>	
						<button type="reset" class="btn btn-warning" onclick="return resetData(this);" title="Reset"><i class="fa fa-undo padding-right-5" aria-hidden="true"></i>Reset</button>
					</div>
				</form:form>
			</div>
		
	 </c:otherwise>
  </c:choose>
		
</div>		
	
	</div>
	</div>