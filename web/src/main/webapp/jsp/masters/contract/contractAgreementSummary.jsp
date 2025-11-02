<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<link href="../assets/libs/jqueryui/jquery-ui-datepicker.css"
	rel="stylesheet" type="text/css">

<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/file-upload.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script src="js/masters/contract/contractAgreement.js"></script>
<script src="js/masters/contract/contractAgreementSummary.js"></script>

<link href="assets/libs/jquery-datatables/css/dataTables.bootstrap.css"
	rel="stylesheet" type="text/css" />
<script src="assets/libs/jquery-datatables/js/jquery.dataTables.min.js"></script>
<script src="assets/libs/jquery-datatables/js/dataTables.bootstrap.js"></script>

<script>
$( document ).ready(function() {

	$(".datepicker").datepicker({
	    dateFormat: 'dd/mm/yy',		
		changeMonth: true,
		maxDate: '-0d',
		changeYear: true,
	});
	
	});	
</script>


<apptags:breadcrumb></apptags:breadcrumb>
<div class="content animated slideInDown">
	<div class="widget">
		<div class="widget-header">
			<h2>
				<spring:message code="rnl.master.contract.summary"
					text="Contract Summary"></spring:message>
					<apptags:helpDoc url="ContractAgreement.html"></apptags:helpDoc>
			</h2>
			<%-- <div class="additional-btn">
				<a href="#" data-toggle="tooltip" data-original-title="Help"><i
					class="fa fa-question-circle fa-lg"></i><span class="hide"><spring:message
							code="rnl.book.help" text="Help"></spring:message></span></a>
			</div> --%>
		</div>
		<div class="widget-content padding">
			<div class="mand-label clearfix">
				<span><spring:message code="rnl.book.field" text="Field with"></spring:message>
					<strong class="text-red-1">*</strong> <spring:message
						code="master.estate.field.mandatory.message" text="is mandatory"></spring:message></span>
			</div>
			<form:form action="ContractAgreement.html"
				class="form-horizontal form" name="ContractAgreementSummary"
				id="ContractAgreement">
				<jsp:include page="/jsp/tiles/validationerror.jsp" />
				<div class="form-group">
					<label class="control-label col-sm-2" for="ContractNo"><spring:message
							code="rnl.master.contract.no" text="Agreement No."></spring:message></label>
					<div class="col-sm-4">
						<form:input path="" type="text" class="form-control"
							id="contractNo" />
					</div>
					<label class="control-label col-sm-2" for="ContractDate"><spring:message
							code="rnl.master.contract.date" text="Agreement Date"></spring:message></label>
					<div class="col-sm-4">
						<div class="input-group">
							<form:input path="" type="text" class="form-control datepicker"
								id="contractDate" />
							<span class="input-group-addon"><i class="fa fa-calendar"></i></span>
						</div>
					</div>

				</div>

				<div class="form-group">
					<label class="control-label col-sm-2" for="ViewClosedContracts"><spring:message
							code="" text="Status"></spring:message></label>
					<div class="col-sm-4">
						<select name="" id="viewClosedContracts" class="form-control"><option>Select</option>
							<option value="Y">Yes</option>
							<option value="N" selected>No</option>
							<option value="D">Draft</option></select>
					</div>
				</div>
				<div class="text-center padding-bottom-10">
					<button type="button" id="btnsearch" class="btn btn-success"
						onclick="searchContract();">
						<strong class="fa fa-search"></strong>
						<spring:message code="rnl.master.search" text="Search"></spring:message>
					</button>
					<button class="btn btn-warning  reset" type="reset"
						onclick="window.location.href='ContractAgreement.html'">
						<i class="button-input"></i>
						<spring:message code="reset.msg" />
					</button>
					<form:input path="" id="addEstateLink" value="Add Agreement"
						class="btn btn-blue-2" type="BUTTON" />

				</div>


				<div class="table-responsive">
					<table class="table table-bordered table-striped" id="datatables">
						<thead>
							<tr>
								<th scope="col" width="10%" align="center"><spring:message
										code="contract.label.tenderNo" text="Tender No." /></th>
								<th scope="col" width="10%" align="center"><spring:message
										code="contract.label.LOA" text="LOA No." /></th>
								<th scope="col" width="10%" align="center"><spring:message
										code="rnl.master.contract.no" text="Agreement No." /></th>
								<th scope="col" width="8%" align="center"><spring:message
										code="rnl.master.contract.date" text="Agreement Date" /></th>
								<th scope="col" width="15%" align="center"><spring:message
										code="master.department" text="Department" /></th>

								<th scope="col" width="10%" align="center"><spring:message
										code="rnl.master.vender.name" text="Vendor Name" /></th>
								<th scope="col" width="8%" align="center"><spring:message
										code="rnl.master.contract.from.date" text="Agreement From Date" /></th>
								<th scope="col" width="8%" class="text-center"><spring:message
										code="rnl.master.contract.to.date" text="Agreement To Date" /></th>
								<th scope="col" width="10%" class="text-center"><spring:message
										code="estate.grid.column.action" text="Action" /></th>
							</tr>
						</thead>
						<tbody>
							<c:forEach items="${command.summaryDTOList}" var="mstDto">
								<tr>
									<td>${mstDto.contTndNo}</td>
									<td>${mstDto.contLoaNo}</td>
									<td>${mstDto.contNo}</td>
									<td>${mstDto.contDate}</td>
									<td>${mstDto.contDept}</td>
									<td>${mstDto.contp2Name}</td>
									<td>${mstDto.contFromDate}</td>
									<td>${mstDto.contToDate}</td>
									<td class="text-center">
										<button type="button" class="btn btn-blue-2 btn-sm"
											title="View Contract"
											onclick="showContract(${mstDto.contId},'V');">
											<i class="fa fa-eye"></i>
										</button>

										<button type="button" class="btn btn-warning btn-sm"
											title="Edit Contract"
											onclick="showContract(${mstDto.contId},'E');">
											<i class="fa fa-pencil"></i>
										</button>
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
