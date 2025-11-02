<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/water/bulletinBoard.js"></script>
<link href="assets/libs/jquery-datatables/css/dataTables.bootstrap.css" rel="stylesheet" type="text/css">
<script src="assets/libs/jquery-datatables/js/jquery.dataTables.min.js"></script>
<script src="assets/libs/jquery-datatables/js/dataTables.bootstrap.js"></script>


<ol class="breadcrumb">
	<li><a href="../index.html"><span class="hide">Home</span><strong class="fa fa-home"></strong></a></li>
	<li><spring:message code="water.form.field.service" /></li>
	<li><spring:message code="" text="Bulletin Board" /></li>
</ol>
<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>
				<spring:message code="" text="Bulletin Board" />
			</h2>
			<div class="additional-btn">
				<a href="#" data-toggle="tooltip" data-original-title="Help"><strong class="fa fa-question-circle fa-lg"></strong><span class="hide"><spring:message code="water.Help" /></span></a>
			</div>
		</div>

		<div class="widget-content padding">
			<div class="mand-label clearfix">
				<span><spring:message code="water.fieldwith" /><i class="text-red-1">*</i> <spring:message code="water.ismandtry" /> </span>
			</div>
			<jsp:include page="/jsp/tiles/validationerror.jsp" />
			<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDivId" style="display: none;">
				<button type="button" class="close" onclick="closeOutErrBox()" aria-label="Close">
					<span aria-hidden="true">&times;</span>
				</button>
			</div>
			<input type="hidden" id="isAdmin" value="${command.isAdmin}">
			<form:form action="BulletinBoard.html" method="get" class="form-horizontal">
				<h4>
					<spring:message code="" text="Bulletin Board"></spring:message>

				</h4>


				<div class="form-group">
					<label class="col-sm-2 control-label required-control"><spring:message code="water.bulletin.board.issueDate" /></label>
					<div class="col-sm-4">
						<div class="input-group">
							<form:input path="bulletinDto.issueDate" id="issueDate" class="form-control mandColorClass datepicker dateValidation " value="" readonly="true" data-rule-required="true" maxLength="10" />
							<label class="input-group-addon" for="issueDate"><i class="fa fa-calendar"></i><span class="hide"> <spring:message code="" text="icon" /></span><input type="hidden" id=issueDate></label>
						</div>
					</div>
				</div>

				<div class="text-center margin-top-10">
					<button type="button" class="btn btn-success" title="Search" onclick="searchBulletinBoard()">
						<i class="fa fa-sign-out padding-right-5" aria-hidden="true"></i>
						<spring:message code="" text="Search"></spring:message>
					</button>
					<c:if test="${command.isAdmin eq 'Y'}">
						<button type="button" class="btn btn-success" title="Submit" onclick="addBulletinBoard()">
							<i class="fa fa-sign-out padding-right-5" aria-hidden="true"></i>
							<spring:message code="" text="Add"></spring:message>
						</button>
					</c:if>




					<button type="button" class="btn btn-warning" title="Reset" onclick="javascript:openRelatedForm('BulletinBoard.html');">
						<i class="fa fa-undo padding-right-5" aria-hidden="true"></i>
						<spring:message code="water.btn.reset"></spring:message>
					</button>
					<button type="button" class="btn btn-danger" title="Back" onclick="window.location.replace('AdminHome.html');">
						<i class="fa fa-arrow-left padding-right-5" aria-hidden="true"></i>
						<spring:message code="" text="Back"></spring:message>
					</button>
				</div>

				<div class="panel-body">
					<div class="table-responsive clear">
						<table class="table table-striped table-bordered" id="bulletinBoardId">
							<thead>
								<tr>
									<c:if test="${command.saveMode eq 'C'}">
										<td align="center"><spring:message code="sor.select" text="Select" /></td>
									</c:if>
									<td align="center"><spring:message code="" text="Bulletin No" /></td>
									<td align="center"><spring:message code="" text="Issue Date" /></td>
									<td align="center"><spring:message code="" text="Message" /></td>
									<td align="center"><spring:message code="" text="Module Name" /></td>
									<td align="center"><spring:message code="" text="Function Name" /></td>
									<td align="center"><spring:message code="" text="Action" /></td>
									<td align="center"><spring:message code="" text="View Documents" /></td>


								</tr>
							</thead>
							<tbody>
								<c:if test="${not empty command.bulletinBoardList}">
									<c:forEach items="${command.bulletinBoardList}" var="bulletinBoardList" varStatus="status">
										<tr>
											<td align="center">${bulletinBoardList.bulletinNo}</td>
											<%-- <td align="center">${bulletinBoardList.issueDate}</td> --%>
											<td align="center"><fmt:formatDate type="date" value="${bulletinBoardList.issueDate}" pattern="dd-MM-yyyy" /></td>
											<td align="center">${bulletinBoardList.message}</td>
											<td align="center">${bulletinBoardList.moduleName}</td>
											<td align="center">${bulletinBoardList.functionName}</td>

											<td align="center"><a data-toggle="tooltip" data-placement="top" title="Edit" class="btn btn-success btn-sm" data-original-title="Edit" id=edit
												onclick="editBulletinBoardBybulletinNo('${bulletinBoardList.bulletinNo}');"><i class="fa fa-pencil"></i></a></td>
											<td align="center">${bulletinBoardList.bulletinDocument}</td>	
                                            <td align="center"><a href="javascript:void(0);" onclick="downloadFile('${bulletinBoardList.bulletinDocument}','BulletinBoard.html?Download')"><i class="fa fa-download"></i> Download</a></td>
										
										
											<%-- <div id="docs_${status}" class="">
												<apptags:filedownload filePath="${bulletinBoardList.bulletinDocument}" actionUrl="BulletinBoard.html?Download" filename=""></apptags:filedownload>
											</div> --%>
										

										</tr>
									</c:forEach>
								</c:if>
								<%-- <c:forEach items="${command.documentList}" var="lookUp" varStatus="lk">

									<tr>
										<td align="center"><label>${lookUp.attFname}</label></td>
										<td align="center">
											<div id="docs_${lk}" class="">
												<apptags:filedownload filename="${lookUp.attFname}" filePath="${lookUp.attPath}" dmsDocId="${lookUp.dmsDocId}" actionUrl="BulletinBoard.html?Download"></apptags:filedownload>
											</div>
										</td>
									</tr>
								</c:forEach> --%>
							</tbody>
						</table>
					</div>
				</div>
			</form:form>

		</div>
		<div class="widget-content padding"></div>
	</div>
</div>
