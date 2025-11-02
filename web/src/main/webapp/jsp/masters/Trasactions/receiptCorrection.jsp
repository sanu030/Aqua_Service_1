<!-- Start JSP Necessary Tags -->
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<!-- End JSP Necessary Tags -->
<script type="text/javascript" src="js/mainet/file-upload.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/masters/trasactions/receiptCorrection.js"></script>

<apptags:breadcrumb></apptags:breadcrumb>
<!-- End breadcrumb Tags -->

<!-- Start Content here -->
<div class="content">
	<!-- Start Main Page Heading -->
	<div class="widget">
	<div class="widget-header">
				<h2><strong><spring:message code="common.recptCorr.title" text=""/></strong></h2>				
				<div class="additional-btn">
					<a href="#" data-toggle="tooltip" data-original-title="Help"><i
						class="fa fa-question-circle fa-lg"><span class="hide"><spring:message code="property.Help"/></span></i></a>
				</div>
	</div>
	
	<!-- End Main Page Heading -->
		
<!-- Start Widget Content -->
	<div class="widget-content padding">
	
		
		<!-- Start mand-label -->
		<div class="mand-label clearfix">
			<span><spring:message code="property.changeInAss"/>
			</span>
		</div>
		<!-- End mand-label -->
		
		<!-- Start Form -->
		<form:form action="ReceiptCorrection.html"
					class="form-horizontal form" name="ReceiptCorrection"
					id="ReceiptCorrection">	
			<jsp:include page="/jsp/tiles/validationerror.jsp" />
			<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv"></div>
<%-- 			<div class="padding-10"><strong><i><spring:message code="property.EnterDetailstosearchproperty" /></i></strong></div> --%>
			
			
			<!-- Start Each Section -->
			<div class="form-group">

					<label class="col-sm-2 control-label" for="ownershiptype"><spring:message
							code="common.recptCorr.oldRecptNo" text="Enter Old Receipt No" /></label>
					<div class="col-sm-4">
						<form:input path="oldReceiptDeatil.receiptNo" id="oldReceiptNo"
							class="form-control" />
					</div>

					<label class="col-sm-2 control-label" for="receiptType"> <spring:message
							code="common.recptCorr.receiptType" text="Receipt Type" /></label>
					<div class="col-sm-4">
						<form:select id="receiptType" path="receiptType"
							class="form-control" disabled="${not empty receiptType || receiptType != undefined}">
							<option value="Select">Select</option>
							<option value="after2001"
								${receiptType eq 'after2001' ? 'selected' : ''}>After 2001</option>
							<option value="prior2001"
								${receiptType eq 'prior2001' ? 'selected' : ''}>Prior 2001</option>
						</form:select>
					</div>
					<!--Search Button-->
                   	<div class="text-center padding-15 clear">                   	
                   	<button type="button" class="btn btn-blue-2" onclick="getDeletedReceiptDeatil()"><spring:message code="water.plumber.search" text="Search"/></button>	
                   	</div>
                   	
			</div> 

 <c:if test="${command.getOldReceiptDeatil().receiptDate ne null}">
<div class="accordion-toggle">
<h4 class="margin-top-0 margin-bottom-10 panel-title">
					<a data-toggle="collapse" href="#OwnshipDetail"><spring:message code="common.recptCorr.oldRecptDet" /></a>
					</h4>
	<table id="singleOwnerTable" class="table table-striped table-bordered ">
			        
				        <tr>			                   
				        <th width="20%"><spring:message code="common.recptCorr.RecptNo" /></th>
						<th width="9%"><spring:message code="common.recptCorr.recptDate" /></th>
						<th width="9%"><spring:message code="common.recptCorr.refNo" /></th>
						<th width="20%"><spring:message code="common.recptCorr.billNo" /></th>
						<th width="10%"><spring:message code="common.recptCorr.payMode" /></th>
						<th width="10%"><spring:message code="common.recptCorr.amt" /></th>						
                 	 
				        </tr>
			            <tbody>      		
					      <tr>
							<td>${command.getOldReceiptDeatil().receiptNo}</td>
							<td>${command.getOldReceiptDeatil().receiptDate}</td>
							<td>${command.getOldReceiptDeatil().referenceNo}</td>
							<td>
							<c:forEach var="billList" items="${command.getOldReceiptDeatil().getBillNoList()}">
							${billList} <br>
							</c:forEach>
							</td>
							<td>
							<c:forEach var="modeMap" items="${command.getOldReceiptDeatil().getModeDetMap()}">
							${modeMap.key} <br>
							</c:forEach>
							</td>
							<td>  	
							<c:forEach var="modeMap" items="${command.getOldReceiptDeatil().getModeDetMap()}">
							${modeMap.value} <br>
							</c:forEach>						
							</td>
						 </tr>
						</tbody>
			   		 </table>


</div>

  <div class="text-center padding-top-10">
	<div class="form-group">
		
				<label class="col-sm-2 control-label" for="ownershiptype"><spring:message code="common.recptCorr.newRecptNo" text="Enter Old Receipt No"/></label>
				<div class="col-sm-4"><form:input path=""  id="receiptNo" class="form-control"/>
				</div>
							
				<!--Search Button-->
                  <div class="col-sm-4">                   	
                   	<button type="button" class="btn btn-warning" onclick="addReceipt()"><spring:message code="common.recptCorr.searchAdd" text=""/></button>	
                   	</div>
                   	
			</div> 
			</div>
			</c:if>

 <c:if test="${command.getReceiptDetailList() ne null && not empty command.getReceiptDetailList()}">
<div class="accordion-toggle">
<h4 class="margin-top-0 margin-bottom-10 panel-title">
					<a data-toggle="collapse" href="#OwnshipDetail"><spring:message code="common.recptCorr.newRecptDet" /></a>
					</h4>
					
	<table id="singleOwnerTable" class="table table-striped table-bordered ">
				        <tr>			                   
				        <th width="20%"><spring:message code="common.recptCorr.RecptNo" /></th>
						<th width="9%"><spring:message code="common.recptCorr.recptDate" /></th>
						<th width="9%"><spring:message code="common.recptCorr.refNo" /></th>
						<th width="20%"><spring:message code="common.recptCorr.billNo" /></th>
						<th width="10%"><spring:message code="common.recptCorr.payMode" /></th>
						<th width="10%"><spring:message code="common.recptCorr.amt" /></th>							
                 	    <th width="10%"><spring:message code="water.delete" /></th>	
				        </tr>
			            <tbody>      	
			         <c:forEach var="recDetail" items="${command.getReceiptDetailList()}">
					      <tr>
							<td>${recDetail.receiptNo}</td>
							<td>${recDetail.receiptDate}</td>
							<td>${recDetail.referenceNo}</td>
							<td>
							<c:forEach var="billList" items="${recDetail.getBillNoList()}">
							${billList} <br>
							</c:forEach>
							</td>
							<td>
							<c:forEach var="modeMap" items="${recDetail.getModeDetMap()}">
							${modeMap.key} <br>
							</c:forEach>
							</td>
							<td>  	
							<c:forEach var="modeMap" items="${recDetail.getModeDetMap()}">
							${modeMap.value} <br>
							</c:forEach>						
							</td>
							<td class="text-center">
						<a href="javascript:void(0);" class="remCF btn btn-danger btn-xs delete"  id="deleteRow_" onclick="deleteReceipt('${recDetail.receiptNo}')" ><i class="fa fa-minus-circle"></i></a>													
							</td>
						
						 </tr>
						 </c:forEach>
						</tbody>
			   		 </table>
</div>

  <div class="text-center padding-top-20">

	<label class="col-sm-2 control-label required-control"><spring:message code="common.recptCorr.recptCorrDate" /></label>
							<div class="col-sm-4">
							<div class="input-group"> 
							<form:input path="" class="lessthancurrdate form-control mandColorClass dateClass"  id="oldReceiptDate" data-rule-required="true" placeholder="DD/MM/YYYY" autocomplete="off"/>
							<span class="input-group-addon"><i class="fa fa-calendar"></i></span>			
							</div>
							</div>
		<label class="col-sm-2 control-label required-control"><spring:message code="common.recptCorr.recptCorrRemark" /></label>
							<div class="col-sm-4">
							<div class="input-group"> 
							<form:textarea path=""  maxlegnth="500" class=" form-control mandColorClass "  id="recptCorrRemark" data-rule-required="true" />
							</div>
							</div>						
							</div>
	  <div class="text-center padding-top-50">
                   	<button type="button" class="btn btn-success" onclick="updateDateOfNewReceipt()"><spring:message code="common.recptCorr.updateSave" text=""/></button>	
							</div>						
</c:if>
					</form:form>
		</div>
	
		</div>
			
</div>
<!-- End of Content -->
		<!-- End Form -->


