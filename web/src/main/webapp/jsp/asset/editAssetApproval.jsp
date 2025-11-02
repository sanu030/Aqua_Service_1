<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<script type="text/javascript" src="js/mainet/file-upload.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/asset/editAssetApproval.js"></script>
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
		<div class="pagediv" id="editAstApprovalDiv">
		
		</div>
		<input type="text" id="urlParam" style="display:none" value="${urlParam}"/>
		
			<form:form  action="AssetRegistration.html" id="informationTabFormApproval" method="post" class="form-horizontal" >
		<!-- It gets enable only when approval status is pending -->
		<c:if test='${(command.astDetailsDTO.assetInformationDTO.appovalStatus != null) && (command.astDetailsDTO.assetInformationDTO.appovalStatus == "P")}'>
		
		<div class="widget-content padding panel-group accordion-toggle" id="accordion_single_collapse1">
 		 	<apptags:CheckerAction  hideForward="true"></apptags:CheckerAction>
		</div>
		<div class="text-center widget-content padding">
			<button type="button" id="save" class="btn btn-success"
					onclick="saveAssetInfoApprovalData(this);">
					<spring:message code="master.save" text="" />
			</button>
			<button type="button" class="button-input btn btn-danger"
				name="button-Cancel" value="Cancel"
				onclick="window.location.href='AdminHome.html'" id="button-Cancel">
				<spring:message code="scheme.master.back" text="" />
			</button>
		</div>
		</c:if>
	</form:form>
	</div>
</div>
