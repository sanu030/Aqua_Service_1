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
<script type="text/javascript" src="js/water/hearingNotice.js"></script>

<link href="assets/libs/jquery-datatables/css/dataTables.bootstrap.css"
	rel="stylesheet" type="text/css" />
<script src="assets/libs/jquery-datatables/js/jquery.dataTables.min.js"></script>
<script src="assets/libs/jquery-datatables/js/dataTables.bootstrap.js"></script>


  

<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>
				<spring:message code="water.Objection.header" />
			</h2>
			<div class="additional-btn">
				<a href="#" data-toggle="tooltip" data-original-title="Help"><strong
					class="fa fa-question-circle fa-lg"></strong><span class="hide"><spring:message
							code="water.Help" /></span></a>
			</div>
		</div>
		<div class="widget-content padding">
			<div class="mand-label clearfix">
				<span><spring:message code="water.fieldwith" /><i
					class="text-red-1">*</i> <spring:message code="water.ismandtry" />
				</span>
			</div>
			<form:form action="HearingNotice.html" class="form-horizontal form"
				name="frmHearingNotice" id="frmHearingNotice">
				<jsp:include page="/jsp/tiles/validationerror.jsp" />
				<div
					class="warning-div error-div alert alert-danger alert-dismissible"
					id="errorDiv"></div>
				<div class="form-group"> 
					<label class="col-sm-2 control-label"><spring:message
							code="water.objection.number" /></label>
					<div class="col-sm-4">
						<form:input path="hearingNotice.objectionNo" id="objectionNo"
							type="text" class="form-control" />
					</div>

				</div>
				<div class="form-group">
					<div class="text-center padding-bottom-10">


						<button type="button" id="search" class="btn btn-info"
							onclick="searchHearingNoticeData(this)">
							<i class="fa fa-search"></i>
							<spring:message code="water.plumber.search" />
						</button>
						<button type="reset" class="btn btn-warning"
							onclick="return resetData(this);" title="Reset">
							<i class="fa fa-undo padding-right-5" aria-hidden="true"></i>Reset
						</button>
					</div>

				</div>
			</form:form>
		</div>

		<div id="selectPlHide">
			<form:form action="HearingNotice.html" method="post"
				class="form-horizontal" name="licApproval" id="licApproval">
				<!-- <div class="panel-group accordion-toggle" id="accordion_single_collapse"> -->

				<form:hidden path="hideorshowflag" id="hideorshowflag"
					class="form-control" />
				<div class="accordion-toggle">
					<h4 class="margin-top-0 margin-bottom-10 panel-title">
						<a data-toggle="collapse" href="#Applicant"><spring:message
								code="applicantinfo.label.header" /></a>
					</h4>
					<div class="panel-collapse collapse in" id="Applicant">
						<div class="form-group">
							<label class="col-sm-1 control-label required-control"
								for="applicantTitle"><spring:message
									code="water.Objection.Sno" /></label>
							<div class="col-sm-2">
								<form:input name="srNo" type="text" class="form-control" path="hearingNotice.srNo"
									id="title" data-rule-required="true"></form:input>
							</div>
							<label class="col-sm-1 control-label required-control"><spring:message
									code="water.objection.date" /></label>
							<div class="col-sm-2">
								<div class="input-group">
									<form:input path="hearingNotice.srDate" id="csFromdt"
										class="form-control mandColorClass datepicker dateValidation "
										value="" readonly="" data-rule-required="true" maxLength="10" />
									<label class="input-group-addon" for="csFromdt"><i
										class="fa fa-calendar"></i><span class="hide"> <spring:message
												code="water.objection.prati" text="icon" /></span><input
										type="hidden" id=csFromdt></label>
								</div>
							</div>
						</div>
						
						
						
						<div class="form-group">
							<label class="col-sm-1" for="prati"><spring:message
									code="water.objection.prati" /></label>

						</div>

						<div class="form-group">
							<!-- <label class="col-sm-1"></label> -->
							<div class="col-sm-4">
								<form:input type="text" class="form-control" path="hearingNotice.csmrName"
									id="csmrName" readonly="true"></form:input>
							</div>
							

						</div>
						<div class="form-group">
						<div class="col-sm-4">
								<form:input type="text" class="form-control" path="hearingNotice.apmAddress"
									id="apmAddress" readonly="true"></form:input>
						</div>
						
						</div>

						<div class="form-group">
							<label style="width:21%" class="col-sm-3 " ><spring:message
									code="water.objection.subject" /></label>
                            
                            
                            <label style="width:10%" class="col-sm-1 control-label" for="ccnNo"><spring:message
									code="water.objection.ccnNo" /></label>
							<div class="col-sm-2">
								<form:input  type="text" class="form-control" path="hearingNotice.objRefId"
									id="ccNo1" readonly="true"></form:input>
							</div>
							
							<label style="width:10%" class="col-sm-1 control-label" for="binderFolio"><spring:message
									code="water.objection.binderFolio" /></label>
							<div class="col-sm-1">
								<form:input  type="text" class="form-control" path="hearingNotice.binderNumber"
									id="binderFolio" readonly="true"></form:input>
							</div>
                             
                            <!--  <label class="col-sm-1 " ></label> -->
							<div class="col-sm-1">
								<form:input  type="text" class="form-control" path="hearingNotice.folioNumber"
									id="folioNumber" readonly="true"></form:input>
							</div>
						</div>

					
					
						
					<div class="form-group">

							<label style="width:10%" class="col-sm-1 control-label required-control"><spring:message
									code="water.objection.data1" /></label>
							<div class="col-sm-2">
								<div class="input-group">
									<form:input path="hearingNotice.aapaleDate" id="csFromdt1"
										class="form-control mandColorClass datepicker dateValidation "
										value="" readonly="" data-rule-required="true" maxLength="10" />
									<label class="input-group-addon" for="csFromdt1"><i
										class="fa fa-calendar"></i><span class="hide"> <spring:message
												code="water.objection.prati" text="icon" /></span><input
										type="hidden" id=csFromdt1></label>
								</div>
							</div>
							
							
							<label style="width:5%" class="col-sm-1 control-label" ><spring:message
									code="water.objection.data14" /></label>
							<div class="col-sm-2">
								<form:input name="chePatra" type="text" class="form-control" path="hearingNotice.chePatra"
									id="data1" readonly=""></form:input>
							</div>
							
							</div>

					


						<div class="form-group">
							<label class="col-sm-2 " for="data2"><spring:message
									code="water.objection.data2" /></label>

						</div>
						<div class="form-group">
							<label style="width:43%" class="col-sm-6 " for="data3"><spring:message
									code="water.objection.data3" /></label>
                            
                            <label class="col-sm-1 control-label" for="data4"><spring:message
									code="water.objection.data4" /></label>
							<div class="col-sm-2">
								<form:input type="text"  class="form-control" path="hearingNotice.objRefId"
									id="ccnNo" readonly="true"></form:input>
							</div>


							<label style="width:7%" class="col-sm-1 control-label" for="data5"><spring:message
									code="water.objection.data5" /></label>
							<div class="col-sm-2">
								<form:input style="width:50%" type="text"  class="form-control" path="hearingNotice.bmCycleId"
									id="bmCycleId" readonly="true"></form:input>
							</div>
						</div>

						<div class="form-group">
							


							<label style="width:6%" class="col-sm-1 control-label required-control"><spring:message
									code="water.objection.data6" /></label>
							<div class="col-sm-2">
								<div class="input-group">
									<form:input path="hearingNotice.bmBilldt" id="csFromdt2"
										class="form-control mandColorClass datepicker dateValidation "
										value="" disabled="true" data-rule-required="true" maxLength="10" />
									<label class="input-group-addon" for="csFromdt2"><i
										class="fa fa-calendar"></i><span class="hide"> <spring:message
												code="water.objection.prati" text="icon" /></span><input
										type="hidden" id=csFromdt2></label>
								</div>
							</div>
							
							<label style="width:2%" class="col-sm-1 control-label" for="data7"><spring:message
									code="water.objection.data7" /></label>

							<div class="col-sm-2">
								<div class="input-group">
									<form:input path="hearingNotice.hearingDate12" id="csFromdt3"
										class="form-control mandColorClass datepicker dateValidation "
										data-rule-required="true" maxLength="10" disabled="true" />
									<label class="input-group-addon" for="csFromdt3"><i
										class="fa fa-calendar"></i><span class="hide"> <spring:message
												code="water.objection.prati" text="icon" /></span><input
										type="hidden" id=csFromdt3></label>
								</div>
							</div>
							
							<label style="width:31%" class="col-sm-4 " for="data8"><spring:message
									code="water.objection.data8" /></label>
									
									
											<label style="width:2%" class="col-sm-1 control-label" for="data9"><spring:message
									code="water.objection.data9" /></label>

							<div class="col-sm-2">
								<div class="input-group">
									<form:input path="hearingNotice.hearingDate13" id="csFromdt4"
										class="form-control mandColorClass datepicker dateValidation "
										value="" readonly="" data-rule-required="true" maxLength="10" />
									<label class="input-group-addon" for="csFromdt4"><i
										class="fa fa-calendar"></i><span class="hide"> <spring:message
												code="water.objection.prati" text="icon" /></span><input
										type="hidden" id=csFromdt4></label>
								</div>
							</div>
							
							
							<div class="form-group">
											<%-- <label class="col-sm-2 control-label" for="In Time"><spring:message
													code="swm.intime" /><span><i class="text-red-1">*</i></span></label> --%>
											<div class="col-sm-1">
												<form:input path="hearingNotice.hearingTime"
													cssClass="form-control  mandColorClass datetimepicker3 "
													id="hearingTime" disabled="" />
											</div>
											
										</div>
						</div>

						<div class="form-group">
							
							
									
							
							<label style="width:21%" class="col-sm-3 " for="data10"><spring:message
									code="water.objection.data10" /></label>
									
									<label class="col-sm-1 control-label" for="data11"><spring:message
									code="water.objection.data11" /></label>

							<div class="col-sm-2">
								<div class="input-group">
									<form:input path="hearingNotice.hearingDate1" id="csFromdt5"
										class="form-control mandColorClass datepicker dateValidation "
										data-rule-required="true" maxLength="10" />
									<label class="input-group-addon" for="csFromdt5"><i
										class="fa fa-calendar"></i><span class="hide"> <spring:message
												code="water.objection.prati" text="icon" /></span><input
										type="hidden" id=csFromdt5></label>
								</div>
							</div>
							
							<div class="form-group">
											<%-- <label class="col-sm-2 control-label" for="In Time"><spring:message
													code="swm.intime" /><span><i class="text-red-1">*</i></span></label> --%>
											<div class="col-sm-1">
												<form:input path="hearingNotice.hearingTime2"
													cssClass="form-control  mandColorClass datetimepicker3 "
													id="hearingTime2" disabled="" />
											</div>
											
											<label style="width:45%" class="col-sm-6 " for="data12"><spring:message
									code="water.objection.data12" /></label>
											
										</div>
	
							
									
									 <label class="col-sm-8 " for="data13"><spring:message
									code="water.objection.data13" /></label>
						</div>




					</div>
				</div>
				
					
										
										
			
				<div class="text-center padding-top-10">
				<button type="button" class="btn btn-success"
					onclick="printHearingNotice(this);">Print</button>
				<input type="button" class="btn btn-danger"
					onclick="window.location.href='AdminHome.html'" value="Cancel" />
			</div>
				</form:form>
		</div>
		
	</div>
	<%-- <div id="getLicense">
		<form:form action="HearingNotice.html" method="post"
			class="form-horizontal" name="plumrenewalAppr" id="plumrenewalAppr">





			<div class="text-center padding-top-10">
				<button type="button" class="btn btn-success"
					onclick="printHearingNotice(this);">Print</button>
				<input type="button" class="btn btn-danger"
					onclick="window.location.href='AdminHome.html'" value="Cancel" />
			</div>
		</form:form>
	</div> --%>
</div>
</div>
