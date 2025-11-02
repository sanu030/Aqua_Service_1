<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/water/HelpDesk.js"></script>
<link href="assets/libs/jquery-datatables/css/dataTables.bootstrap.css" rel="stylesheet" type="text/css">
<script src="assets/libs/jquery-datatables/js/jquery.dataTables.min.js"></script>
<script src="assets/libs/jquery-datatables/js/dataTables.bootstrap.js"></script>
<script type="text/javascript" src="js/water/UpdationInCCNSlumMembers.js"></script>

<script type="text/javascript" src="js/menu/jquery.dynatree.js"></script>
<link href="css/menu/ui.dynatree.css" rel="stylesheet" type="text/css">

<script type="text/javascript">
	$(document).ready(function() {
		
		if($('#hiddenConsumerSame').val()=="Y")
		{
		$("#isConsumer").attr("checked",true);
		}
		else
			{
			$("#isConsumer").attr("checked",false);
			}

		 
	 	 var chkConsumer = $('#isConsumer').is(':checked');
		 if(chkConsumer)
			 {
		
			 $("#hideConsumerDetails").hide();
			 $("#cbillingAreaName").data('rule-required',false);
				$("#cbillingPinCode").data('rule-required',false);

				$("#csName").data('rule-required',false);
				$("#csLname").data('rule-required',false);
				$("#csTitle").data('rule-required',false);
				
			 }
		 else
			 {
			
			 $("#hideConsumerDetails").show();
			 $("#cbillingAreaName").data('rule-required',true);
			 $("#cbillingPinCode").data('rule-required',true);

				$("#csName").data('rule-required',true);
				$("#csLname").data('rule-required',true);
				$("#csTitle").data('rule-required',true);
			 }
		 

		
		if($('#hiddenBillingSame').val()=="Y")
		{
		$("#billing").attr("checked",true);
		}
		else
			{
			$("#billing").attr("checked",false);
			}
		 var chkBilling = $('#billing').is(':checked');
		 if(chkBilling)
			 {
		
			 $("#hideBillingDetails").hide();
			 $("#billingAreaName").data('rule-required',false);
				$("#billingPinCode").data('rule-required',false);
				
			 }
		 else
			 {
			
			 $("#hideBillingDetails").show();
			 $("#billingAreaName").data('rule-required',true);
			 $("#billingPinCode").data('rule-required',true);
			 }
		


						var cnt = $('#tbl1 tr').length - 1;
						var cntConnection = $('#tbl2 tr').length-1;
                        $("#addOwner").click(function(){
							var countOwner=cnt-1;
				            if($('#ownerTitle'+countOwner).val()!='0' && $('#ownerFName'+countOwner).val()!='' && $('#ownerLName'+countOwner).val()!='' )
				                {
											var row = '<td>'
													+ '<c:set var="baseLookupCode" value="TTL" />'
													+ '<select name="ownerSlumList['+cnt+'].caoTitle" id="ownerTitle'+cnt+'" class="form-control" data-rule-required="true">'
													+ '<option value="">'
													+ "Select Title"
													+ '</option>'
													+ '	<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">'
													+ '	<option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}" >${lookUp.lookUpDesc}</option> '
													+ '</c:forEach>'
													+ '</select>'
													+ '</td>	'
													+ '<td><input type="text" class="form-control" name="ownerSlumList['+cnt+'].caoFname" id="ownerFName'+cnt+'" data-rule-required="true"></input></td>'
													+ '<td><input  type="text" class="form-control" name="ownerSlumList['+cnt+'].caoMname" id="ownerMName'+cnt+'"></input></td>'
													+ '<td><input  type="text" class="form-control" name="ownerSlumList['+cnt+'].ownerLastName" id="ownerLName'+cnt+'" data-rule-required="true"></input></td>'												
													+ '<td><textarea type="text" name="ownerSlumList['+cnt+'].caoAddress" class="form-control mandColorClass" id="caoAddress'+cnt+'" data-rule-required="true" maxlength="300"></textarea></td>'
													+ '<td>'	
													+ '<c:set var="baseLookupCode" value="DOC" />'
													+ '<select name="ownerSlumList['+cnt+'].caoEligible" id="caoEligible'+cnt+'" class="form-control" >'
													+ '<option value="">'
													+ "select"
													+ '</option>'
													+ '	<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">'
													+ '	<option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}" >${lookUp.lookUpDesc}</option> '
													+ '</c:forEach>'
													+ '</select>'
													+ '</td>'
													+ '<td><input  type="text" class="form-control" name="ownerSlumList['+cnt+'].caoEligblDocNo" id="caoEligibleDoc'+cnt+'"  maxlength="15"></input></td>'
													+'<td>'
													+ '<c:set var="baseLookupCode" value="ADD" />'
													+ '<select name="ownerSlumList['+cnt+'].caoAddEligible" id="caoAddEligible'+cnt+'" class="form-control" data-rule-required="true">'
													+ '<option value="">'
													+ "select"
													+ '</option>'
													+ '	<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">'
													+ '	<option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}" >${lookUp.lookUpDesc}</option> '
													+ '</c:forEach>'
													+ '</select>'
													+ '</td>'
													+ '<td><input  type="text" class="form-control" name="ownerSlumList['+cnt+'].caoAddEligibleDocNo" id="caoAddEligibleDoc'+cnt+'" data-rule-required="true" maxlength="15"></input></td>';
											$('#tbl1 tr').last().after('<tr id="tr'+cnt+'" class="ownerClass">'+ row
													+ '<td><a data-toggle="tooltip" data-placement="top" title="" class="btn btn-danger btn-sm" data-original-title="Delete Owner" id="deleteOwner" onclick="removeRow('
													+ cnt+ ')"><i class="fa fa-trash"></i></a></td></tr>');
								                   cnt++;
								                   reorderOwner();
                                         }
                                   else
		                            {
		                          showErrormsgboxTitle("Please Enter the All Mandatory fields");
		                            }
                                   });

						
					
						$("#addConnection").click(function(){
							 var checked = $('#ExistingConnection').is(':checked');
							 if(checked){
								 var count=cntConnection-1;
									if($('#consumerNo'+count).val()!='')
								{
								 var row= 
									    '<td><input type="text" class="form-control" name="csmrInfo.linkDetails['+cntConnection+'].lcOldccn" id="consumerNo'+cntConnection+'"></input></td>'+
									    '<td>  <c:set var="baseLookupCode" value="CSZ" />'
										+ '<select name="csmrInfo.linkDetails['+cntConnection+'].lcOldccnsize" id="noOfTaps'+cntConnection+'" class="form-control">'
										+ '<option value="0">'
										+ "Select Connection Size"
										+ '</option>'
										+ '	<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">'
										+ '		<option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}" >${lookUp.lookUpDesc}</option> '
										+ '</c:forEach>'
										+ '</select></td>'+
									   '<td><input  type="text" class="form-control" name="csmrInfo.linkDetails['+cntConnection+'].lcOldtaps"  id="noOfTaps'+cntConnection+'"></input></td>';
								  $('#tbl2 tr').last().after('<tr id="row'+cntConnection+'" class="appendableClass">'+row+'<td><a data-toggle="tooltip" data-placement="top" title="" class="btn btn-danger btn-sm" data-original-title="Delete Connection" id="deleteConnection" onclick="removeConnection('+cntConnection+')"><i class="fa fa-trash"></i></a></td></tr>');
									cntConnection++;
									reorderConnection();
                              }
								else
									{
									showErrormsgboxTitle("Old Connection No. Should not be empty before adding new Row");
									}
								
							}
						});
						 
					
						hideShowMandatoryField();
						
						
						 
					});


</script>
 
<ol class="breadcrumb">
	<li><a href="../index.html"><span class="hide">Home</span><strong class="fa fa-home"></strong></a></li>
	<li><spring:message code="water.form.field.service" /></li>
	<li><spring:message code="" text="Updation In CCN Slum Members" /></li>
</ol>



<div class="content">
	<div class="row">
		<div class="col-md-12">
			<div class="widget">
				<div class="widget-header">
					<h2>
						<spring:message code="" text="Updation In CCN Slum Members"/>
					</h2>
					<div class="additional-btn">
						<a href="#" data-toggle="tooltip" data-original-title="Help"><strong class="fa fa-question-circle fa-lg"></strong><span class="hide"><spring:message code="water.Help" /></span></a>
					</div>
				</div>
				<div class="widget-content padding">
				<div class="error-div alert alert-danger alert-dismissible" id="errorDivId" style="display: none;">
				<button type="button" class="close" onclick="closeOutErrBox()" aria-label="Close"><span aria-hidden="true">&times;</span></button>
	             	</div>
				<form:form action="UpdationInCCNSlumMembers.html" class="form-horizontal form" name="UpdationInCCNSlumMembers" id="UpdationInCCNSlumMembers">
				<jsp:include page="/jsp/tiles/validationerror.jsp" />
					<div class="form-group">
						<label for="" class="col-sm-2 control-label">CCN Number<span class="mand">*</span></label>
						<div class="col-sm-4">
							<form:input path="csmrInfo.csCcn" id="oldCcnNumber" name="" maxlength="10"   class="form-control" type="text"  />
						</div>
					</div>
					<div class="form-group"> 		
						    <div class="text-center padding-bottom-10">
				            <button type="button"  id ="searchConsmerDetail"  class="btn btn-info" onclick="getCcnConsumerData(this)"><i class="fa fa-search"></i>Get Consumer Details</button>
			           </div>
			          </div>
					  
						 <c:if test="${command.hideFlag ne 'Y'}"> 
					<h4>Consumer Detail</h4> 
					
					<div class="form-group">
						<label for="" class="col-sm-2 control-label">First Name<span class="mand">*</span></label>
						<div class="col-sm-4">
							<form:input name="" class="form-control hasCharacter" maxlength="200" id="name" type="text" value="" path="csmrInfo.csName"  disabled="true"/>
						</div>
						<label for="" class="col-sm-2 control-label">Middle Name</label>
						<div class="col-sm-4">
							<form:input name="" class="form-control hasCharacter" maxlength="200" id="mName" type="text" value="" path="csmrInfo.csMname"  disabled="true"/>
						</div>
					</div>	 					 
					 <div class="form-group">
						<label for="" class="col-sm-2 control-label">Last Name<span class="mand">*</span></label>
						<div class="col-sm-4">
							<form:input name="" class="form-control hasCharacter" maxlength="200" id="lName" type="text" value="" path="csmrInfo.csLname"  disabled="true"/>
						</div>
						<label for="" class="col-sm-2 control-label">Binder Number</label>
				
	                   <div class="col-sm-4">
						<form:input path="csmrInfo.csCodDwzId2" type="text" class="form-control" id="csmrBinder" disabled="true"></form:input>
						</div>
					</div> 
					
					<div class="panel-group accordion-toggle"
						id="accordion_single_collapse">
					<div class="panel panel-default ownerDetails">
							<div class="panel-heading">
								<h4 class="panel-title">
									<a data-toggle="collapse" class="collapsed"
										data-parent="#accordion_single_collapse"
										href="#additionalOwner"> <spring:message
											code="water.additionalOwner" />
									</a>
								</h4>
							</div>
							
							<div id="additionalOwner" class="panel-collapse collapse">
								<div class="panel-body">
									<div class="form-group padding-bottom-20" id="prior">
										<label class="col-sm-2 control-label required-control"><spring:message text="Connection Acquired" code="water.is.prior2001"/></label>
										
									</div>
									<div class="table-responsive">
										<table class="table table-bordered" id="tbl1">
											<tr>
												<th><label class="required-control"><spring:message code="water.title" /></label></th>
												<th><label class="required-control"><spring:message code="water.owner.details.fname" /></label></th>
												<th><label><spring:message code="water.owner.details.mname" /></label></th>
												<th><label class="required-control"><spring:message code="water.owner.details.lname" /></label></th>
												<th><label class="required-control"><spring:message code="" text="Address" /></label></th>
												
												<th><label class="required-control" id="eligibilityId"><spring:message code="" text="Eligibility"/></label></th>
												<th><label class="required-control" id="eligibilityDocId"><spring:message code="" text="Eligibility Doc No."/></label></th>
												
												<th><label class="required-control"><spring:message code="" text="Address Proof" /></label></th>
												<th><label class="required-control"><spring:message code="water.owner.details.uid"
														text="Address Proof Doc No." /></label></th>
												<th><a data-toggle="tooltip" data-placement="top"
													title="" class="btn btn-blue-2 btn-sm"
													data-original-title="Add Owner" id="addOwner"><i
														class="fa fa-plus"></i></a></th>
											</tr>
											<c:choose>
												<c:when test="${empty command.ownerSlumList}">
													<tr id="tr0" class="ownerClass">
														<td><c:set var="baseLookupCode" value="TTL" /> <form:select
																path="ownerSlumList[0].caoTitle"
																class="form-control mandColorClass" id="ownerTitle0"
																data-rule-required="true">
																<form:option value="">
																	<spring:message code="water.sel.title" />
																</form:option>
																<c:forEach
																	items="${command.getLevelData(baseLookupCode)}"
																	var="lookUp">
																	<form:option value="${lookUp.lookUpId}"
																		code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
																</c:forEach>
															</form:select></td>
														<td><form:input name="" type="text"
																class="form-control hasNameClass hasNoSpace mandColorClass"
																path="ownerSlumList[0].caoFname"
																id="ownerFName0" data-rule-required="true"></form:input></td>
														<td><form:input name="" type="text"
																class="form-control hasNameClass hasNoSpace"
																path="ownerSlumList[0].caoMname"
																id="ownerMName0"></form:input></td>
														<td><form:input name="" type="text"
																class="form-control hasNameClass hasNoSpace mandColorClass"
																path="ownerSlumList[0].caoLname"
																id="ownerLName0" data-rule-required="true"></form:input></td>
														<td><form:textarea name="" type="text"
																class="form-control mandColorClass" maxlength="300"
																path="ownerSlumList[0].caoAddress"
																id="caoAddress0" data-rule-required="true"></form:textarea></td>		
														<td><c:set var="baseLookupCode" value="DOC" /> <form:select
																path="ownerSlumList[0].caoEligible"
																class="form-control mandColorClass" id="caoEligible0"
																>
																<form:option value="">
																	<spring:message code="" text="select" />
																</form:option>
																<c:forEach
																	items="${command.getLevelData(baseLookupCode)}"
																	var="lookUp">
																	<form:option value="${lookUp.lookUpId}"
																		code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
																</c:forEach>
															</form:select></td>
														<td><form:input name="" type="text"
																class="form-control mandColorClass"
																 maxlength="15"
																path="ownerSlumList[0].caoEligblDocNo"
																id="caoEligibleDoc0"></form:input></td>

														<td><c:set var="baseLookupCode" value="ADD" /> <form:select
																path="ownerSlumList[0].caoAddEligible"
																class="form-control mandColorClass" id="caoAddEligible0"
																data-rule-required="true">
																<form:option value="">
																	<spring:message code="" text="select" />
																</form:option>
																<c:forEach
																	items="${command.getLevelData(baseLookupCode)}"
																	var="lookUp">
																	<form:option value="${lookUp.lookUpId}"
																		code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
																</c:forEach>
															</form:select></td>
														<td><form:input name="" type="text"
																class="form-control mandColorClass"
																data-rule-required="true" maxlength="15"
																path="ownerSlumList[0].caoAddEligibleDocNo"
																id="caoAddEligibleDoc0"></form:input></td>


														<td><a data-toggle="tooltip" data-placement="top"
															title="" class="btn btn-danger btn-sm"
															data-original-title="Delete Owner" id=deleteOwner
															onclick="removeRow(0)"><i class="fa fa-trash"></i></a></td>
													</tr>
												</c:when>
												<c:otherwise>
												<c:set var="tableRowCount" scope="page" value="0"/>
												
												
													<c:forEach items="${command.ownerSlumList}"
														var="details" varStatus="status">
														<tr id="tr${status.count-1}" class="ownerClass">
															<td><c:set var="baseLookupCode" value="TTL" /> <form:select
																	path="ownerSlumList[${status.count-1}].caoTitle"
																	class="form-control mandColorClass"
																	id="ownerTitle${status.count-1}"
																	data-rule-required="true">
																	<form:option value="">
																		<spring:message code="water.sel.title" />
																	</form:option>
																	<c:forEach
																		items="${command.getLevelData(baseLookupCode)}"
																		var="lookUp">
																		<form:option value="${lookUp.lookUpId}"
																			code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
																	</c:forEach>
																</form:select></td>
															<td><form:input name="" type="text"
																	class="form-control hasNameClass hasNoSpace mandColorClass"
																	path="ownerSlumList[${status.count-1}].caoFname"
																	id="ownerFName${status.count-1}"
																	data-rule-required="true"></form:input></td>
															<td><form:input name="" type="text"
																	class="form-control hasNameClass hasNoSpace"
																	path="ownerSlumList[${status.count-1}].caoMname"
																	id="ownerMName${status.count-1}"></form:input></td>
															<td><form:input name="" type="text"
																	class="form-control hasNameClass hasNoSpace mandColorClass"
																	path="ownerSlumList[${status.count-1}].caoLname"
																	id="ownerLName${status.count-1}"
																	data-rule-required="true"></form:input></td>
															<td><form:textarea name="" type="text"
																class="form-control mandColorClass" maxlength="300"
																path="ownerSlumList[${status.count-1}].caoAddress"
																id="caoAddress${status.count-1}" data-rule-required="true"></form:textarea></td>		
															<td><c:set var="baseLookupCode" value="DOC" /> <form:select
																	path="ownerSlumList[${status.count-1}].caoEligible"
																	class="form-control mandColorClass"
																	id="caoEligible${status.count-1}"
																	>
																	<form:option value="">
																		<spring:message code="" text="select" />
																	</form:option>
																	<c:forEach
																		items="${command.getLevelData(baseLookupCode)}"
																		var="lookUp">
																		<form:option value="${lookUp.lookUpId}"
																			code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
																	</c:forEach>
																</form:select></td>
															<td><form:input name="" type="text"
																	class="form-control mandColorClass"
																	path="ownerSlumList[${status.count-1}].caoEligblDocNo"
																	id="caoEligibleDoc${status.count-1}" maxlength="15"
																	></form:input></td>

															<td><c:set var="baseLookupCode" value="ADD" /> <form:select
																	path="ownerSlumList[${status.count-1}].caoAddEligible"
																	class="form-control mandColorClass"
																	id="caoAddEligible${status.count-1}"
																	data-rule-required="true">
																	<form:option value="">
																		<spring:message code="" text="select" />
																	</form:option>
																	<c:forEach
																		items="${command.getLevelData(baseLookupCode)}"
																		var="lookUp">
																		<form:option value="${lookUp.lookUpId}"
																			code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
																	</c:forEach>
																</form:select></td>
															<td><form:input name="" type="text"
																	class="form-control mandColorClass"
																	path="ownerSlumList[${status.count-1}].caoAddEligibleDocNo"
																	id="caoAddEligibleDoc${status.count-1}" maxlength="15"
																	data-rule-required="true"></form:input></td>
															<td><a  data-toggle="tooltip" data-placement="top"
																title="" class="btn btn-danger btn-sm"
																data-original-title="Delete Owner" id=deleteOwner
																onclick="removeRow(${status.count-1})"><i
																	class="fa fa-trash"></i></a></td>
														</tr>
														<c:set var="tableRowCount" scope="page" value="${tableRowCount + 1 }"/>
													</c:forEach>
													<form:hidden path="" id = "tableRowCount"  value="${tableRowCount}"/>
												</c:otherwise>
											</c:choose>
										</table>
									</div>
								</div>
							</div>
						</div>
					</div>
					
						<div class="text-center">	
	<form:button type="button" class="btn btn-blue-2" onclick="Proceed(this)" ><spring:message code="water.btn.submit"/></form:button>
			<input type="button" class="btn btn-danger"
							onclick="window.location.href='AdminHome.html'"
							value="<spring:message code="water.btn.cancel"/>" />
			</div>	 
				 </c:if>	
					</form:form>	
					</div>
				  </div>
				</div>
			</div>
			</div>
										