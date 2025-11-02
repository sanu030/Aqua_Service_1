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
 <div class="content">
			<div class="widget">
				<div class="widget-header">
				<h2><spring:message code="water.consultantLicense.headerconsultantLicense"/></h2>
					 <div class="additional-btn">
						<a href="#" data-toggle="tooltip" data-original-title="Help"><strong class="fa fa-question-circle fa-lg"></strong><span class="hide"><spring:message code="water.Help"/></span></a>
					</div> 
				</div>
					<div class="widget-content padding">
					<div class="mand-label clearfix">
						<span><spring:message code="water.fieldwith"/><i class="text-red-1">*</i><spring:message code="water.ismandtry"/> 
						</span>
					</div>
						<form:form 	action="PlumberConsultantLicenceGenrator.html" class="form-horizontal form" name="frmPlumberConsultantLicenceGenratorApproval"  	id="frmPlumberConsultantLicenceGenratorApproval">
						<jsp:include page="/jsp/tiles/validationerror.jsp" />
							<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv"></div>
						 <div class="form-group">
						<label class="col-sm-2 control-label"><spring:message code="water.application.number"/></label>
			              <div class="col-sm-4">
			                <form:input path="plumDto.refNum" id ="applicationId" type="text" class="form-control"  />   
			              </div>
			              <label class="col-sm-2 control-label ">OR &nbsp;&nbsp;  <spring:message code="water.receipt.num"/> </label>
			              <div class="col-sm-4">
			                <form:input path="plumDto.ReceiptNo" id="receiptNo" type="text" class="form-control"  />
			              </div>
						</div>
						 <div class="form-group"> 		
						    <div class="text-center padding-bottom-10">
							    
			                	<%-- <button type="button" class="btn btn-success"
				           onclick="getreceiptDet()" id="findReceiptDet"><spring:message code="water.plumber.search"/></button> --%>
				            <button type="button"  id ="search"  class="btn btn-info" onclick="searchConsultantApplicationData(this)"><i class="fa fa-search"></i> <spring:message code="water.plumber.search"/></button>
			            <button type="reset" class="btn btn-warning" onclick="return resetConsultantData(this);" title="Reset"><i class="fa fa-undo padding-right-5" aria-hidden="true"></i>Reset</button>
			           </div>
			          	
			          </div>
						</form:form>
					</div>
					
					<div id="selectPlHide">
					<form:form action="PlumberConsultantLicenceGenrator.html" method="post"
				class="form-horizontal" name="licApproval"
				id="licApproval">
				<div class="panel-group accordion-toggle" id="accordion_single_collapse">
				<jsp:include page="/jsp/water/AuthorisationPlumberApplicationDetail.jsp"></jsp:include>
				<form:hidden path="plumDto.updatedDate"  id="updatedDate"></form:hidden>
				
					
			           
		 <div class="panel panel-default">
 		  	<div class="panel-heading"><h4 class="panel-title"><a data-toggle="collapse" class="collapsed" data-parent="#accordion_single_collapse" href="#child-level"><spring:message code="water.plumberLicense.academicProfessionDetails"/></a></h4></div>
 		 	<div id="child-level" class="panel-collapse collapse in">
 			<div class="panel-body">
					
 				 <c:set var="d" value="0" scope="page" />
				 <c:set var="e" value="0" scope="page" />
			 <div class="table-responsive" id="academicId">
			 
			 
					
					<table class="table table-bordered table-striped" id="academicTableId">
						<tr>
						 <form:hidden path="plumDto.flag" id ="plumIdFlag"   class="form-control"  />  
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
				</div>
				</form:form>
					 </div>
					  <div id="getLicense">
					   <form:form action="PlumberConsultantLicenceGenrator.html" method="post"
				           class="form-horizontal" name="plumrenewalAppr"
				               id="plumrenewalAppr">
				        <%--          <div class="form-group">
				          <label class="col-sm-2 control-label">License No</label>
			              <div class="col-sm-4">
			                <form:input path="plumDto.plumberLicenceNo" type="text" id="licNio" class="form-control" readonly="true"/>  
			              </div>  
			              </div> --%>
					       
			         <div class="form-group">
			                <label class="col-sm-2 control-label required-control">Valid From</label>
			             <c:choose>
			              <c:when test="${empty command.plumDto.plumLicFromDate}">
			               <div class="col-sm-4">
							<div class="input-group">
								<form:input path="plumDto.plumRenewFromDate" type="text" id="toDate" class="form-control" readonly="true"/>
							</div>
						</div>
			              </c:when>
			                <c:otherwise>
			                  <div class="col-sm-4">
			                <form:input path="plumDto.plumRenewFromDate" type="text" id="toDate" class="form-control" readonly="true"/>  
			              </div>  
			                </c:otherwise>
			             </c:choose>
			               
						 <label class="col-sm-2 control-label required-control">Valid To</label>
						  <div class="col-sm-4">
			                <form:input path="plumDto.plumRenewToDate" type="text" id="toDate" class="form-control" readonly="true"/>  
			              </div>  
			              
			                </div>  
			              <div class="form-group">
			              <label class="col-sm-2 control-label required-control">Consultant No</label>
						  <div class="col-sm-4">
			                <form:input path="plumDto.consultantNo" type="text" id="consultantNo" class="form-control" />  
			              </div>  
			              </div>
			                
			                
			                <div class="text-center padding-top-10">
						  <button type="button" class="btn btn-success"
							onclick="return updateNewConsultantApproval(this);">Approve</button>
							<input type="button" class="btn btn-danger" onclick="window.location.href='AdminHome.html'" value="Cancel" />
							</div> 
				       </form:form>
					 </div>
					 </div>
		            </div>
					 