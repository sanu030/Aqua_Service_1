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
<script type="text/javascript" src="js/water/plumberLicense.js"></script>

<script type="text/javascript">
$(document).ready(function() {

$("#academicTableId").on('click','.academicAddRow',function(e){
	 
		$('#errorDivId').hide();
		var errorList = [];
		var row=e;
  		var val=(row + 1);
	     $('.academicAppendable').each(function(i) {
			errorList = validateAcademicDetails(errorList,i);
	     });
		  
	     if(errorList.length > 0){ 
	    	 displayErrorsOnPage(errorList);
	    	 return false;
	 	 }
		
		var content = $(this).closest('tr').clone();
		$(this).closest("tr").after(content);
		var clickedIndex = $(this).parent().parent().index() - 1;	
		 
		content.find("input:text").val("");

	 //	$(content).find("td:eq(0)").attr("id", "academicSrNoId"+(clickedIndex + 1));
		$(content).find("select:eq(0)").attr("id", "qualificationId"+(clickedIndex + 1));
		$(content).find("input:text:eq(0)").attr("id", "instituteNameId"+(clickedIndex + 1));
		$(content).find("input:text:eq(1)").attr("id", "instituteAddrsId"+(clickedIndex + 1));
		$(content).find("input:text:eq(2)").attr("id", "plumUniversityName"+(clickedIndex + 1));
		$(content).find("input:text:eq(3)").attr("id", "passYearId"+(clickedIndex + 1));
		
		content.find('.academicAddRow').attr("id", "academicAddButton"+ (clickedIndex + 1));
	 	content.find('.academicDeleteRow').attr("id", "academicDelButton"+ (clickedIndex + 1));
	 	
		content.find("select:eq(0)").attr("name","plumDto.plumberQualificationDTOList[" + (clickedIndex + 1)+ "].plumQualification");
		content.find("input:text:eq(0)").attr("name","plumDto.plumberQualificationDTOList[" + (clickedIndex + 1)+ "].plumCollegeName");
		content.find("input:text:eq(1)").attr("name","plumDto.plumberQualificationDTOList[" + (clickedIndex + 1)+ "].plumCollegeAddress");
		content.find("input:text:eq(2)").attr("name","plumDto.plumberQualificationDTOList[" + (clickedIndex + 1)+ "].plumUniversityName");
		content.find("input:text:eq(3)").attr("name","plumDto.plumberQualificationDTOList[" + (clickedIndex + 1)+ "].plumPassYear");
		reOrderTableIdSequencePlumber();
});
    
$("#academicTableId").on('click','.academicDeleteRow',function(){
		
		if($("#academicTableId tr").length != 2){
				 $(this).parent().parent().remove();
				 
		}else{
				alert("You can not delete first row");
		}
		
		reOrderTableIdSequence();
 });
 
$('.academicAppendable').each(function(i){        
	   $("#passYearId"+i).prop("hasNumber", true); 
	 });
	 
	 });
</script>

 <div class="content">
			<div class="widget">
				<div class="widget-header">
				<h2><spring:message code="water.plumberLicense.headerPlumberMasterEdit"/></h2>
					 <div class="additional-btn">
						<a href="#" data-toggle="tooltip" data-original-title="Help"><strong class="fa fa-question-circle fa-lg"></strong><span class="hide"><spring:message code="water.Help"/></span></a>
					</div> 
				</div>
					<div class="widget-content padding">
					<div class="mand-label clearfix">
						<span><spring:message code="water.fieldwith"/><i class="text-red-1">*</i><spring:message code="water.ismandtry"/> 
						</span>
					</div>
						<form:form 	action="PlumberMasterEdit.html" class="form-horizontal form" name="frmPlumberLicenseGenerator"  	id="frmPlumberLicenseGenerator">
						<jsp:include page="/jsp/tiles/validationerror.jsp" />
						 <div class="form-group">
						<label class="col-sm-2 control-label">License Number</label>
			              <div class="col-sm-4">
			                <form:input path="plumDto.plumberLicenceNo" id ="plumberLicenceNo" type="text" class="form-control" maxlength="15" />   
			              </div>
						</div>
						 <div class="form-group"> 		
						    <div class="text-center padding-bottom-10">
							    
				            <button type="button"  id ="searchDet"  class="btn btn-info" onclick="viewLicenseDetailsEdit(this)"><i class="fa fa-search"></i> View Details</button>
			           </div>
			          	
			          </div>
						</form:form>
					</div>
				
					<div id="selectHideShow">
					<form:form action="PlumberMasterEdit.html" method="post"
				class="form-horizontal" name="licGenerarion"
				id="licGeneration">
				<div class="panel-group accordion-toggle" id="accordion_single_collapse">
				
				<jsp:include page="/jsp/water/authorisationPlumberMasterEdit.jsp"></jsp:include>
				<div class="form-group">
		<label class="col-sm-2 control-label required-control" for="applicantTitle"> Application Number </label>
		<div class="col-sm-4">
		<form:input name="" type="text" class="form-control"
				path="plumDto.applicationId" id="title" readonly="true" data-rule-required="true"></form:input>
				</div>
		<label class="col-sm-2 control-label required-control" for="firstName">Application Apply Date</label>
		<div class="col-sm-4">
			<form:input name="" type="text" class="form-control"
				path="plumDto.plumAppDate" id="firstName" readonly="true" data-rule-required="true"></form:input>
		</div>
	</div>
	<form:hidden path="plumDto.flag" id ="plumFlag"   class="form-control"  />  
			           
	 <%--  <div class="panel panel-default">
 		  	<div class="panel-heading"><h4 class="panel-title"><a data-toggle="collapse" class="collapsed" data-parent="#accordion_single_collapse" href="#child-level"><spring:message code="water.plumberLicense.academicProfessionDetails"/></a></h4></div>
 		 	<div id="child-level" class="panel-collapse collapse in">
 			<div class="panel-body">
					
 				 <c:set var="d" value="0" scope="page" />
				 <c:set var="e" value="0" scope="page" />
			 <div class="table-responsive" id="academicId">
						 <form:hidden path="plumDto.flag" id ="plumFlag"   class="form-control"  />  
						 
					<table class="table table-bordered table-striped" id="academicTableId">
						<tr>
							<th><spring:message code="water.serialNo"/></th>
							<th><spring:message code="water.plumberLicense.qualificationGained"/><span
													class="mand">*</span></th>
							<th><spring:message code="water.plumberLicense.instituteName"/><span
													class="mand">*</span></th>
							<th><spring:message code="water.plumberLicense.instituteAddress"/><span
													class="mand">*</span></th>
							<th><spring:message code="water.plumberLicense.University"/><span
													class="mand">*</span></th>
							<th><spring:message code="water.plumberLicense.yearOfPassing"/><span
							class="mand">*</span></th>
							 
							 
						</tr>
						
					<c:choose>
						<c:when test="${empty command.plumberQualificationDTOList}">
						<tr class="academicAppendable">
						
							<td id="academicSrNoId${d}">${d + 1}</td>
						 <td> <form:input path="plumDto.plumberQualificationDTOList[${d}].plumQualification" name="" class="form-control" id="instituteAddrsId${d}" value="" readonly="true" data-rule-required="true"/></td>
							<td><form:input path="plumDto.plumberQualificationDTOList[${d}].plumCollegeName" name="" class="form-control" id="instituteNameId${d}" value="" data-rule-required="true" readonly="true"/></td>
							<td><form:input path="plumDto.plumberQualificationDTOList[${d}].plumCollegeAddress" name="" class="form-control" id="instituteAddrsId${d}" value="" data-rule-required="true" readonly="true"/></td>
							<td><form:input path="plumDto.plumberQualificationDTOList[${d}].plumUniversityName" name=""  class="form-control hasNumber " id="plumUniversityName${d}" value=""  maxlength="2" data-rule-required="true" readonly="true"/></td>
							<td><form:input path="plumDto.plumberQualificationDTOList[${d}].plumPassYear" name=""  class="form-control hasNumber" id="passYearId${d}" value="" placeholder="YYYY" maxlength="4" data-rule-required="true" readonly="true"/></td>
							
						</tr>
						</c:when>
						<c:otherwise>
						<tr class="academicAppendable">
						
							<td id="academicSrNoId${d}">${d + 1}</td>
							 <td> <form:input path="plumDto.plumberQualificationDTOList[${d}].plumQualification" name="" class="form-control" id="instituteAddrsId${d}" value="" readonly="true" data-rule-required="true"/></td>
							<td><form:input path="plumDto.plumberQualificationDTOList[${d}].plumCollegeName" name="" class="form-control" id="instituteNameId${d}" value="" readonly="true"/></td>
							<td><form:input path="plumDto.plumberQualificationDTOList[${d}].plumCollegeAddress" name="" class="form-control" id="instituteAddrsId${d}" value="" readonly="true"/></td>
							<td><form:input path="plumDto.plumberQualificationDTOList[${d}].plumUniversityName" name=""  class="form-control" id="plumUniversityName${d}" value=""    data-rule-required="true" readonly="true"/></td>
							<td><form:input path="plumDto.plumberQualificationDTOList[${d}].plumPassYear" name=""  class="form-control hasNumber" id="passYearId${d}" value="" placeholder="YYYY" maxlength="4" data-rule-required="true" readonly="true"/></td>
						</tr>
						<c:set var="d" value="${d + 1}" scope="page" />
					 
						</c:otherwise>
						</c:choose>
					</table>
				</div>
				</div>
				</div>
				</div>   --%>
				
				<div class="panel panel-default">
 		  	<div class="panel-heading"><h4 class="panel-title"><a data-toggle="collapse" class="collapsed" data-parent="#accordion_single_collapse" href="#child-level"><spring:message code="water.plumberLicense.academicProfessionDetails"/></a></h4></div>
 		 	<div id="child-level" class="panel-collapse collapse in">
 			<div class="panel-body">
					
			 <div class="table-responsive" id="academicId">
			<%--  <label class="hide"for="qualificationId0"><spring:message code="water.plumberLicense.Qualification"/></label>
			 <label class="hide"for="instituteNameId0"><spring:message code="water.plumberLicense.instituteName"/></label>
			 <label class="hide"for="instituteAddrsId0"><spring:message code="water.plumberLicense.instituteAddress"/></label>
			 <label class="hide"for="passYearId0"><spring:message code="water.plumberLicense.yearOfPassing"/></label>
			 <label class="hide"for="passMonthId0"><spring:message code="water.plumberLicense.monthOfPassing"/></label>
			 <label class="hide"for="percentGradeId0"><spring:message code="water.plumberLicense.percentGrade"/></label> --%>
			 
					
					<table class="table table-bordered table-striped" id="academicTableId">
						<tr>
						<%-- 	<th><spring:message code="water.serialNo"/></th> --%>
							<th><spring:message code="water.plumberLicense.qualificationGained"/><span
													class="mand">*</span></th>
							<th><spring:message code="water.plumberLicense.instituteName"/><span
													class="mand">*</span></th>
							<th><spring:message code="water.plumberLicense.instituteAddress"/><span
													class="mand">*</span></th>
							<th><spring:message code="water.plumberLicense.University"/><span
													class="mand">*</span></th>
							<th><spring:message code="water.plumberLicense.yearOfPassing"/><span
							class="mand">*</span></th>
							<th>  </th>
							 
						</tr>
						
					<c:choose>
						<c:when test="${empty command.plumDto.getPlumberQualificationDTOList()}">
						
						<tr class="academicAppendable">
							<%-- <td id="academicSrNoId${d}">${d + 1}</td> --%>
							<td> <c:set var="baseLookupCode" value="QUL" />
							
						 <form:select path="plumDto.plumberQualificationDTOList[0].plumQualification" id="qualificationId0"  
											class="form-control"    >
											<form:option value="0">Select</form:option>
											<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
												<form:option value="${lookUp.lookUpId}" >${lookUp.lookUpDesc}</form:option>
											</c:forEach>
										</form:select></td>
							<td><form:input path="plumDto.plumberQualificationDTOList[0].plumCollegeName" name="" class="form-control" id="instituteNameId0" value="" data-rule-required="true"/></td>
							
							<td><form:input path="plumDto.plumberQualificationDTOList[0].plumCollegeAddress" name="" class="form-control" id="instituteAddrsId0" value="" data-rule-required="true"/></td>
							<td><form:input path="plumDto.plumberQualificationDTOList[0].plumUniversityName" name=""  class="form-control   " id="plumUniversityName0" value=""   data-rule-required="true"/></td>
							<td><form:input path="plumDto.plumberQualificationDTOList[0].plumPassYear" name=""  class="form-control hasNumber" id="passYearId0" value="" placeholder="YYYY" maxlength="4" data-rule-required="true"/></td>
							<td><a data-toggle="tooltip" data-placement="top" title="Add" class="academicAddRow btn btn-success btn-sm" id="academicAddButton0"><i class="fa fa-plus-circle"></i></a>
								<a data-toggle="tooltip" data-placement="top" title="Delete" class="academicDeleteRow btn btn-danger btn-sm"  id="academicDelButton0"><i class="fa fa-trash-o"></i></a>
							</td>
						
						</tr>
						</c:when>
						<c:otherwise>
						<c:forEach var="dataList" items="${command.plumDto.getPlumberQualificationDTOList()}" varStatus="status">
						<tr class="academicAppendable">
					 <%-- <td id="academicSrNoId${d}">${d + 1}</td> --%>
							<td> <c:set var="baseLookupCode" value="QUL" />
							
							<form:select path="plumDto.plumberQualificationDTOList[${status.index}].plumQualification" id="qualificationId${status.index}"  
											class="form-control"    >
											<form:option value="0">Select</form:option>
											<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
												<form:option value="${lookUp.lookUpId}" >${lookUp.lookUpDesc}</form:option>
											</c:forEach>
										</form:select></td>
							<td><form:input path="plumDto.plumberQualificationDTOList[${status.index}].plumCollegeName" name="" class="form-control" id="instituteNameId${status.index}" value="" data-rule-required="true"/></td>
							
							<td><form:input path="plumDto.plumberQualificationDTOList[${status.index}].plumCollegeAddress" name="" class="form-control" id="instituteAddrsId${status.index}" value="" data-rule-required="true"/></td>
							<td><form:input path="plumDto.plumberQualificationDTOList[${status.index}].plumUniversityName" name=""  class="form-control"  id="plumUniversityName${status.index}" value=""   data-rule-required="true"/></td>
							<td><form:input path="plumDto.plumberQualificationDTOList[${status.index}].plumPassYear" name=""  class="form-control hasNumber" id="passYearId${status.index}" value="" placeholder="YYYY" maxlength="4" data-rule-required="true"/></td>
							<td><a data-toggle="tooltip" data-placement="top" title="Add" class="academicAddRow btn btn-success btn-sm" id="academicAddButton${status.index}"><i class="fa fa-plus-circle"></i></a>
								<a data-toggle="tooltip" data-placement="top" title="Delete" class="academicDeleteRow btn btn-danger btn-sm"  id="academicDelButton${status.index}"><i class="fa fa-trash-o"></i></a>
							</td>
							
						</tr>
					 </c:forEach>
						</c:otherwise>
						</c:choose>
					</table>
				</div>
				</div>
				</div>
				</div>
				
			<div class="panel panel-default">
 		  	<div class="panel-heading"><h4 class="panel-title"><a data-toggle="collapse" class="collapsed" data-parent="#accordion_single_collapse" href="#child-level1"><spring:message code="water.plumberLicense.licenseDetails"/></a></h4></div>
 		 	<div id="child-level1" class="panel-collapse collapse in">
 			<div class="panel-body">
			 <div class="table-responsive" id="licenseId">
			 <table class="table table-bordered table-striped" id="licenseDetTableId">
			 <tr>
			 <th><spring:message code="water.plum.licno"/></th> 
			 <th><spring:message code="water.plum.validFrom"/></th>
			 <th><spring:message code="water.plum.validTo"/></th>
			 </tr>
			 <tr class="licenseInfo">
			 <td> <form:input path="plumDto.plumberLicenceNo" name="" class="form-control" id="licNo" value="" readonly="true" data-rule-required="true"/></td>
			 <td> <form:input path="plumDto.plumLicFromDate" name="" class="form-control" id="validFrom" value="" readonly="true" data-rule-required="true"/></td>
			 <td> <form:input path="plumDto.plumLicToDate" name="" class="form-control" id="validTo" value="" readonly="true" data-rule-required="true"/></td>
			 </tr>
			 </table>
			 </div>
			 </div>
			 </div>
			 </div>
			 
			  <div class="padding-top-10 text-center hideConfirmBtn" >
						<button type="button" class="btn btn-success" id="confirmToProceedPlId"
								onclick="Proceed(this);"><spring:message code="water.plumberLicense.submit"/></button>
			 </div>
			 
			<%-- <c:if test="${command.checkListNCharges ne 'Y'}"> 
			   <div class="padding-top-10 text-center hideConfirmBtn" >
						<button type="button" class="btn btn-success" id="confirmToProceedPlId"
								onclick="Proceed(this);"><spring:message code="water.btn.proceed"/></button>
					</div>	
					</c:if> 
				  	<form:hidden id="chargesId" path="" value="${command.checkListNCharges}"/>  
				  	<c:if test="${command.checkListNCharges eq 'Y'}"> 
					  <c:if test="${(not empty command.checkList)}">	
						 <div class="panel panel-default">
						<div class="panel-heading"><h4 class="panel-title"><a data-toggle="collapse" class="collapsed" data-parent="#accordion_single_collapse" href="#child-level3"><spring:message code="water.documentattchmnt" /><small class="text-blue-2"><spring:message code="water.uploadfile.validtn" /></small></a></h4></div>
						<div id="child-level3" class="panel-collapse">	
						<div class="panel-body">
						 
 							<fieldset class="fieldRound">
								<div class="overflow">
									<div class="table-responsive">
										<table class="table table-hover table-bordered table-striped">
											<tbody>
												<tr>
													<th><label class="tbold"><spring:message
																code="label.checklist.srno" text="Sr No" /></label></th>
													<th><label class="tbold"><spring:message
																code="label.checklist.docname" text="Document Name" /></label></th>
													<th><label class="tbold"><spring:message
																code="label.checklist.status" text="Status" /></label></th>
													<th><label class="tbold"><spring:message
																code="label.checklist.upload" text="Upload" /></label></th>
												</tr>
                                                <c:forEach items="${command.checkList}" var="lookUp" varStatus="lk">
												 
													<tr>
														<td><label>${lookUp.documentSerialNo}</label></td>
														<c:choose>
															<c:when
																test="${userSession.getCurrent().getLanguageId() eq 1}">
																<td><label>${lookUp.doc_DESC_ENGL}</label></td>
															</c:when>
															<c:otherwise>
																<td><label>${lookUp.doc_DESC_Mar}</label></td>
															</c:otherwise>
														</c:choose>
														<c:set var="isCheckListMandatory" value="N"></c:set>
														<c:choose>
														<c:when
															test="${lookUp.checkkMANDATORY eq 'Y'}">
															<c:set var="isCheckListMandatory" value="Y"></c:set>
																<td><label><spring:message code="label.checklist.status.mandatory" /></label></td>
														</c:when>
														<c:otherwise>
																<td><label><spring:message code="label.checklist.status.optional" /></label></td>
														</c:otherwise>
														</c:choose>
                                                          <td>
															<div id="docs_${lk}" class="">
																<apptags:formField fieldType="7" labelCode=""
																	hasId="true" fieldPath="plumDto.fileCheckList[${lk.index+1}]"
																	isMandatory="false" showFileNameHTMLId="true"
																	fileSize="BND_COMMOM_MAX_SIZE"
																	maxFileCount="CHECK_LIST_MAX_COUNT"
																	validnFunction="CHECK_LIST_VALIDATION_EXTENSION"
																	currentCount="${lk.index+1}" checkListMandatoryDoc="${isCheckListMandatory}"
																	folderName="${lk.index+1}"/>
															</div> 
														</td> 
													</tr>
													</c:forEach>
											</tbody>
										</table>
									</div>
								</div>
							</fieldset>
							</div>
							</div>
							</div> 
					</c:if>
						
						  <c:if test="${command.isFree ne 'Y'}">
						  
						  <div class="form-group margin-top-10">
							<label class="col-sm-2 control-label"><spring:message
								code="water.field.name.amounttopay" /></label>
								<div class="col-sm-4">
									<input type="text" class="form-control"
											value="${command.offlineDTO.amountToShow}" maxlength="12"></input>
										<a class="fancybox fancybox.ajax text-small text-info"
											href="PlumberLicenseForm.html?showChargeDetails"><spring:message
											code="water.lable.name.chargedetail" /> <i
											class="fa fa-question-circle "></i></a>
								</div>
							</div>
							<jsp:include page="/jsp/payment/onlineOfflinePay.jsp"/>
						</c:if>  --%>
						<%-- <div class="text-center padding-bottom-20" id="divSubmit">
							<button type="button" class="btn btn-success" onclick="savePlRenwData(this)" id="submit"><spring:message code="water.btn.submit"/></button>
						  	<input type="button" class="btn btn-danger" onclick="window.location.href='AdminHome.html'" value="Cancel" />
						</div> 
				</c:if> --%>
			 </div>
				</form:form>
			</div>
					 
					 </div>
		            </div>
					 