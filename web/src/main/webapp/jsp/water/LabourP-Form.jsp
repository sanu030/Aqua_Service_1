<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript">
$(document).ready(function() {
    $('.earlierPform').keyup(function () { 
        this.value = this.value.replace(/[a-zA-Z]/g, '');
    });
});
</script>
<div id="pformDiv">
<div class=" padding-left-0 padding-right-0">
					<table class="table table-bordered">
						<thead>
							<tr>
							
								<th colspan="4" class="text-center textReadOnly"><h5 class="text-bold margin-top-5 margin-bottom-5">Labour Drinking at construction site (NON SLUM) IDN NO:- ${command.apmApplicationId}</h5></th>
							</tr>
							<tr>
								<th class="text-center textReadOnly">Sr. No.</th>
								<th colspan="2" class="text-center textReadOnly">List Of Conditions To Be Compiled With</th>
								<th class="text-center textReadOnly">Action</th>
							</tr>
						</thead>
						<tbody>
						<c:set var="desgn" value="${command.userSession.employee.designation.dsgshortname}"></c:set>
							<c:forEach items="${command.pformMaster}" var="pfrom" varStatus="status">
							
							<c:if test="${pfrom.conditionCode eq 'TT1'}">
							<tr>
								<th class="text-center textReadOnly">${status.count}</th>
								<td colspan="2">To take <form:input class="textbox-4 text-center textReadOnly" path="pformDto[${status.index}].toTakeMm101" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> mm dia. Unmetered water connection with <form:input class="textbox-4 text-center textReadOnly" path="pformDto[${status.index}].toTakeMm102" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> mm dia. pipe in Municipal limit <form:input class="textbox-4 text-center textReadOnly" path="pformDto[${status.index}].toTakeMm103" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> mm dia. pipe in Private limit,section <form:input class="textbox-4 text-center textReadOnly" path="pformDto[${status.index}].toTakeSection101" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> of M.M.C. Act. and to be charged as per W.C. Rule <form:input class="textbox-10 text-center textReadOnly" path="pformDto[${status.index}].toTakeMmRule101" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> for <form:input class="textbox-4 text-center textReadOnly" path="pformDto[${status.index}].toTakeMmFor101" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> Labour Drinking purpose.</td>
								<td class="text-center textReadOnly"><form:checkbox  path="pformDto[${status.index}].condNo" value="TT1" /></td>
							</tr>
							</c:if>
							<c:if test="${pfrom.conditionCode eq 'TR1'}">
							<tr>
								<th class="text-center textReadOnly">${status.count}</th>
								<td colspan="2">To retain <form:input class="textbox-4 text-center textReadOnly" path="pformDto[${status.index}].toRetainMm101" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> mm dia existing water connection with <form:input class="textbox-4 text-center textReadOnly" path="pformDto[${status.index}].toRetainMm102" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> mm dia pipe in municipal limit and to demeter <form:input class="textbox-4 text-center textReadOnly" path="pformDto[${status.index}].toRetainMm103" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> mm dia AMR / Meter <form:input class="textbox-4 text-center textReadOnly" path="pformDto[${status.index}].toRetainMm104" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> mm dia pipe in private limit, under section <form:input class="textbox-10 text-center textReadOnly" path="pformDto[${status.index}].toRetainSection101" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> of M.M.C. Act and to be charged as per W.C. Rule <form:input class="textbox-4 text-center textReadOnly" path="pformDto[${status.index}].toRetainMmRule101" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> for <form:input class="textbox-4 text-center textReadOnly" path="pformDto[${status.index}].toRetainMmFor101" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> Labour Drinking purpose.</td>
								<td class="text-center textReadOnly"><form:checkbox  path="pformDto[${status.index}].condNo" value="TR1" /></td>
							</tr>
							</c:if>
							<c:if test="${pfrom.conditionCode eq 'COCCN'}">
							<tr>
								<th class="text-center textReadOnly">${status.count}</th>
								<td colspan="2">To cut off water connections bearing below given CCN on water main: I. <form:input class="textbox-10 text-center textReadOnly" path="pformDto[${status.index}].toCutOffWater1" value=""  disabled="${command.viewMode eq 'Y' ? true : false }"/>, II. <form:input class="textbox-10 text-center textReadOnly" path="pformDto[${status.index}].toCutOffWater2" value=""  disabled="${command.viewMode eq 'Y' ? true : false }"/>, III.<form:input class="textbox-10 text-center textReadOnly" path="pformDto[${status.index}].toCutOffWater3" value=""  disabled="${command.viewMode eq 'Y' ? true : false }"/>, IV. <form:input class="textbox-10 text-center textReadOnly" path="pformDto[${status.index}].toCutOffWater4" value=""  disabled="${command.viewMode eq 'Y' ? true : false }"/>, V. <form:input class="textbox-10 text-center textReadOnly" path="pformDto[${status.index}].toCutOffWater5" value=""  disabled="${command.viewMode eq 'Y' ? true : false }"/></td>
								<td class="text-center textReadOnly"><form:checkbox  path="pformDto[${status.index}].condNo" value="COCCN"  disabled="${command.viewMode eq 'Y' ? true : false }" /></td>
							</tr>
							</c:if>
							<c:if test="${pfrom.conditionCode eq 'SDLD'}">
							<tr>
								<th class="text-center textReadOnly">${status.count}</th>
								<td colspan="2">Security deposite for Labour Drinking connection <form:input class="textbox-10 text-center textReadOnly" path="pformDto[${status.index}].secDepLabPurpose" id="secDepLabPurpose" value="${command.pformDto[0].toTakeMmFor101}" disabled="${command.viewMode eq 'Y' ? true : false }"/> purpose: Rs. <form:input class="textbox-10 text-center textReadOnly" path="pformDto[${status.index}].secDepLabRs" id="secDepLabRs" disabled="${command.viewMode eq 'Y' ? true : false }"/></td>
								<td class="text-center textReadOnly"><form:checkbox  path="pformDto[${status.index}].condNo" value="SDLD" /></td>
							</tr>
							</c:if>
							<c:if test="${pfrom.conditionCode eq 'DCCN'}">
							<tr>
								<th class="text-center textReadOnly">${status.count}</th>
								<td colspan="2">To clear outstanding dues for following given water connections 
								<form:input class="textbox-40 text-center textReadOnly" path="pformDto[${status.index}].outstandingDues" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/></td>
								<td class="text-center textReadOnly"><form:checkbox  path="pformDto[${status.index}].condNo" value="DCCN" /></td>
							</tr>
							</c:if>
							<c:if test="${pfrom.conditionCode eq 'CHRG'}">
							<tr>
								<th rowspan="12" class="text-center textReadOnly vertical-align-middle">6</th>
								<td colspan="2" class="text-bold">To make the following payment</td>
								<td rowspan="12" class="text-center textReadOnly vertical-align-middle"><form:checkbox  path="pformDto[${status.index}].condNo" value="CHRG" class="charge"/></td>
							</tr>
							<tr>
								<td>
									<div class="col-sm-1 padding-right-0"><b>a.</b></div>
									Extra Sewerage Charges (E.S.C.): Rs.
								</td>
								<td>
									<div class="col-sm-11 padding-left-0">
										<form:input class="form-control amountClass" path="pformDto[${status.index}].chargesSection1" disabled="${command.viewMode eq 'Y' ? true : false }" />
			<form:hidden path="pformDto[${status.index}].chargesSectionChrg1" value="${command.getTaxIdMap().get('ESC')}"/>							
									</div>
									<div class="1">
					<form:checkbox path="pformDto[${status.index}].chargeFlag1" id="chargeFlag1" value="Y" />
									</div>
								</td>
							</tr>
							<tr>
								<td>
									<div class="col-sm-1 padding-right-0"><b>b.</b></div>
									Pro-rata Charges: Rs.
								</td>
								<td>
									<div class="col-sm-11 padding-left-0">
										<form:input class="form-control amountClass" path="pformDto[${status.index}].chargesSection2" disabled="${command.viewMode eq 'Y' ? true : false }" />
			<form:hidden path="pformDto[${status.index}].chargesSectionChrg2" value="${command.getTaxIdMap().get('PRO')}"/>								
									</div>
									<div class="1">
							<form:checkbox path="pformDto[${status.index}].chargeFlag2" id="chargeFlag2" value="Y" />
									</div>
								</td>
							</tr>
							<tr>
								<td>
									<div class="col-sm-1 padding-right-0"><b>c.</b></div>
									Cost of making connection (with municipal material): Rs. 
								</td>
								<td>
									<div class="col-sm-11 padding-left-0">
										<form:input class="form-control amountClass" path="pformDto[${status.index}].chargesSection3" disabled="${command.viewMode eq 'Y' ? true : false }"/>
				<form:hidden path="pformDto[${status.index}].chargesSectionChrg3" value="${command.getTaxIdMap().get('MWC')}"/>							
									</div>
									<div class="1">
								<form:checkbox path="pformDto[${status.index}].chargeFlag3" id="chargeFlag3" value="Y" />
									</div>
								</td>
							</tr>
							<tr>
								<td>
									<div class="col-sm-1 padding-right-0"><b>d.</b></div>
									Cost of making connection (without municipal material): Rs.
								</td>
								<td>
									<div class="col-sm-11 padding-left-0">
										<form:input class="form-control amountClass" path="pformDto[${status.index}].chargesSection4" disabled="${command.viewMode eq 'Y' ? true : false }"/>
					<form:hidden path="pformDto[${status.index}].chargesSectionChrg4" value="${command.getTaxIdMap().get('MWC')}"/>				
									</div>
									<div class="1">
							<form:checkbox path="pformDto[${status.index}].chargeFlag4" id="chargeFlag4" value="Y" />
									</div>
								</td>
							</tr>
							<tr>
								<td>
									<div class="col-sm-1 padding-right-0"><b>e.</b></div>
									Disconnection charges (for earlier existing / existing connections) : Rs.
								</td>
								<td>
									<div class="col-sm-11 padding-left-0">
										<form:input class="form-control amountClass" path="pformDto[${status.index}].chargesSection5" disabled="${command.viewMode eq 'Y' ? true : false }"/>
								<form:hidden path="pformDto[${status.index}].chargesSectionChrg5" value="${command.getTaxIdMap().get('CCCAC')}"/>		
									</div>
									<div class="1">
							<form:checkbox path="pformDto[${status.index}].chargeFlag5" id="chargeFlag5" value="Y" />
									</div>
								</td>
							</tr>
							<tr>
								<td>
									<div class="col-sm-1 padding-right-0"><b>f.</b></div>
									Damaged AMR / Municipal Meter charges: Rs.
								</td>
								<td>
									<div class="col-sm-11 padding-left-0">
										<form:input class="form-control amountClass" path="pformDto[${status.index}].chargesSection6" disabled="${command.viewMode eq 'Y' ? true : false }"/>
							<form:hidden path="pformDto[${status.index}].chargesSectionChrg6" value="${command.getTaxIdMap().get('RC/DC/AMR')}"/>			
									</div>
									<div class="1">
									<form:checkbox path="pformDto[${status.index}].chargeFlag6" id="chargeFlag6" value="Y" />
									</div>
								</td>
							</tr>
							<tr>
								<td>
									<div class="col-sm-1 padding-right-0"><b>g.</b></div>
									Misuse charges (for earlier existing / existing connections) : Rs.
								</td>
								<td>
									<div class="col-sm-11 padding-left-0">
										<form:input class="form-control amountClass" path="pformDto[${status.index}].chargesSection7" disabled="${command.viewMode eq 'Y' ? true : false }"/>
								<form:hidden path="pformDto[${status.index}].chargesSectionChrg7" value="${command.getTaxIdMap().get('MUS')}"/>		
									</div>
									<div class="1">
								<form:checkbox path="pformDto[${status.index}].chargeFlag7" id="chargeFlag7" value="Y" />
									</div>
								</td>
							</tr>
							<tr>
								<td>
									<div class="col-sm-1 padding-right-0"><b>h.</b></div>
									Charges towards fraudulent use of municipal water: Rs.
								</td>
								<td>
									<div class="col-sm-11 padding-left-0">
										<form:input class="form-control amountClass" path="pformDto[${status.index}].chargesSection8" disabled="${command.viewMode eq 'Y' ? true : false }"/>
								<form:hidden path="pformDto[${status.index}].chargesSectionChrg8" value="${command.getTaxIdMap().get('FDC')}"/>			
									</div>
									<div class="1">
								<form:checkbox path="pformDto[${status.index}].chargeFlag8" id="chargeFlag8" value="Y" />
									</div>
								</td>
							</tr>
							<tr>
								<td>
									<div class="col-sm-1 padding-right-0"><b>i.</b></div>
									Damage charges as per W.C. Rule 8: Rs.
								</td>
								<td>
									<div class="col-sm-11 padding-left-0">
										<form:input class="form-control amountClass" path="pformDto[${status.index}].chargesSection9" disabled="${command.viewMode eq 'Y' ? true : false }"/>
										<form:hidden path="pformDto[${status.index}].chargesSectionChrg9" value="${command.getTaxIdMap().get('RC/DC/AMR')}"/>	
									</div>
									<div class="1">
								<form:checkbox path="pformDto[${status.index}].chargeFlag9" id="chargeFlag9" value="Y" />
									</div>
								</td>
							</tr>
							<tr>
								<td>
									<div class="col-sm-1 padding-right-0"><b>k.</b></div>
									<div class="col-sm-10 padding-left-0 padding-right-10">
										<form:select  class="form-control" path="pformDto[${status.index}].chargesSectionLbl1" id="chargesSectionLbl1" disabled="${command.viewMode eq 'Y' ? true : false }">
										<form:option value="0" selected="true">---Select---</form:option>
											<c:forEach var="tax" items="${command.taxList}">
										<form:option value="${tax.taxId}">${tax.taxDesc}</form:option>
										</c:forEach>
									</form:select>		
									</div>Rs.
								</td>
								<td>
									<div class="col-sm-11 padding-left-0">
										<form:input class="form-control amountClass" path="pformDto[${status.index}].chargesSectionEnterable1" disabled="${command.viewMode eq 'Y' ? true : false }"/>
									</div>
									<div class="1">
						<form:checkbox path="pformDto[${status.index}].chargeFlag11" id="chargeFlag11" value="Y" />
									</div>
								</td>
							</tr>
							<tr>
								<td>
									<div class="col-sm-1 padding-right-0"><b>l.</b></div>
									<div class="col-sm-10 padding-left-0 padding-right-10">
									<form:select  class="form-control" path="pformDto[${status.index}].chargesSectionLbl2" id="chargesSectionLbl2" disabled="${command.viewMode eq 'Y' ? true : false }">
										<form:option value="0" selected="true">---Select---</form:option>
											<c:forEach var="tax" items="${command.taxList}">
										<form:option value="${tax.taxId}">${tax.taxDesc}</form:option>
										</c:forEach>
									</form:select>		
									</div>Rs.
								</td>
								<td>
									<div class="col-sm-11 padding-left-0">
										<form:input class="form-control amountClass" path="pformDto[${status.index}].chargesSectionEnterable2" disabled="${command.viewMode eq 'Y' ? true : false }"/>
									</div>
									<div class="1">
								<form:checkbox path="pformDto[${status.index}].chargeFlag12" id="chargeFlag12" value="Y" />
									</div>
								</td>
							</tr>
							</c:if>
							<c:if test="${pfrom.conditionCode eq 'P1'}">
							<tr>
								<th class="text-center textReadOnly">${status.count}</th>
								<td colspan="2">To submit certification of pipes and fittings laid in private limit as allowed vide this Permission Form on Certification Form (C Form) from Municipal Engineers.</td>
								<td class="text-center textReadOnly"><form:checkbox  path="pformDto[${status.index}].condNo" value="P1" /></td>
							</tr>
							</c:if>
							<c:if test="${pfrom.conditionCode eq 'P2'}">
							<tr>
								<th class="text-center textReadOnly">${status.count}</th>
								<td colspan="2">To submit self declration by the secretary stating therein that a. Any outstanding dues towards fees/ charges/ deposits, etc if any found at later stage shall be paid to the M.C.G.M. within stipulated period, failing which applicant is aware that water connection is liable for water connection. b. M.C.G.M. will not be responsible for unequal distribution of Municipal water supply amongst occupiers. c. If any suit arises for any reason, M.C.G.M. will not be a party to the same.</td>
								<td class="text-center textReadOnly"><form:checkbox  path="pformDto[${status.index}].condNo" value="P2" /></td>
							</tr>
							</c:if>
							<c:if test="${pfrom.conditionCode eq 'P3'}">
							<tr>
								<th class="text-center textReadOnly">${status.count}</th>
								<td colspan="2">To submit Tax clearance Certificate/ Receipt for payment of latest tax bill issued by M.C.G.M. (This condition is not required if water connection is to be released within 6 months from date of Occupation Certificate). will not be a party to the same.</td>
								<td class="text-center textReadOnly"><form:checkbox  path="pformDto[${status.index}].condNo" value="P3" /></td>
							</tr>
							</c:if>
							<c:if test="${pfrom.conditionCode eq 'P4'}">
							<tr>
								<th class="text-center textReadOnly">${status.count}</th>
								<td colspan="2">To submit Road Opening Permission before availing water connection.</td>
								<td class="text-center textReadOnly"><form:checkbox  path="pformDto[${status.index}].condNo" value="P4" /></td>
							</tr>
							</c:if>
							<c:if test="${pfrom.conditionCode eq 'P5'}">
							<tr>
								<th class="text-center textReadOnly">${status.count}</th>
								<td colspan="2">To comply all the conditions incorporated in H.E. N.O.C. issued by</td>
								<td class="text-center textReadOnly"><form:checkbox  path="pformDto[${status.index}].condNo" value="P5" /></td>
							</tr>
							</c:if>
							<c:if test="${pfrom.conditionCode eq 'P6'}">
							<tr>
								<th class="text-center textReadOnly">${status.count}</th>
								<td colspan="2">To comply all the conditions incorporated in H.E. N.O.C. issued by E.E.W.W.(P.&R.) before availing permanent water connection.</td>
								<td class="text-center textReadOnly"><form:checkbox  path="pformDto[${status.index}].condNo" value="P6" /></td>
							</tr>
							</c:if>
							<c:if test="${pfrom.conditionCode eq 'P7'}">
							<tr>
								<th class="text-center textReadOnly">${status.count}</th>
								<td colspan="2">To obtain drainage certification on C-form from A.E.(Maint) / A.E.(Env) of the ward / remarks from Competent Authority</td>
								<td class="text-center textReadOnly"><form:checkbox  path="pformDto[${status.index}].condNo" value="P7" /></td>
							</tr>
							</c:if>
							<c:if test="${pfrom.conditionCode eq 'P8'}">
							<tr>
								<th class="text-center textReadOnly">${status.count}</th>
								<td colspan="2">This water connection will be allowed without prejudice to any action in future by the Authority as per prevailing rules.</td>
								<td class="text-center textReadOnly"><form:checkbox  path="pformDto[${status.index}].condNo" value="P8" /></td>
							</tr>
							</c:if>
							<c:if test="${pfrom.conditionCode eq 'P9'}">
							<tr>
								<th class="text-center textReadOnly">${status.count}</th>
								<td colspan="2">To comply and observe all usual terms and conditions.</td>
								<td class="text-center textReadOnly"><form:checkbox  path="pformDto[${status.index}].condNo" value="P9" /></td>
							</tr>
							</c:if>
							<c:if test="${pfrom.conditionCode eq 'EPF'}">
							<tr>
								<th class="text-center textReadOnly">${status.count}</th>
								<td colspan="2">Earlier P form issued under even number on <form:input class="textbox-10" path="pformDto[${status.index}].earlierFormIssued" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> shall stands cancelled.</td>
								<td class="text-center textReadOnly"><form:checkbox  path="pformDto[${status.index}].condNo" value="EPF" /></td>
							</tr>
							</c:if>
							<c:if test="${pfrom.conditionCode eq 'ADC1'}">
					<tr>
						<th class="text-center vertical-align-middle">${status.count}</th>
						<td colspan="2">The Earlier P Form No. <form:input class="textbox-10 text-center hasNumber" path="pformDto[${status.index}].earlierPformNo"   disabled="${command.viewMode eq 'Y' ? true : false }"/> dated <form:input class="textbox-10 text-center earlierPform" path="pformDto[${status.index}].earlierPformDate"  disabled="${command.viewMode eq 'Y' ? true : false }"/>shall be treated as cancelled.</td>
						<td class="text-center vertical-align-middle"><form:checkbox  path="pformDto[${status.index}].condNo" value="ADC1" /></td>
					</tr>
				</c:if>
					<c:if test="${pfrom.conditionCode eq 'ADC2'}">
					<tr>
						<th class="text-center  vertical-align-middle">${status.count}</th>
						<td colspan="2"><form:input class="form-control" path="pformDto[${status.index}].addCondition" disabled="${command.taskUrl eq 'ProcessApproval.html' ? true : false }"/></td>
						<td class="text-center  vertical-align-middle"><form:checkbox path="pformDto[${status.index}].condNo" value="ADC2" /></td>
					</tr>
				</c:if>
					<c:if test="${pfrom.conditionCode eq 'ADC3'}">
					<tr>
						<th class="text-center  vertical-align-middle">${status.count}</th>
						<td colspan="2"><form:input class="form-control" path="pformDto[${status.index}].addCondition" disabled="${command.taskUrl eq 'ProcessApproval.html' ? true : false }"/></td>
						<td class="text-center  vertical-align-middle"><form:checkbox path="pformDto[${status.index}].condNo" value="ADC3" /></td>
					</tr>
				</c:if>
					<c:if test="${pfrom.conditionCode eq 'ADC4'}">
					<tr>
						<th class="text-center  vertical-align-middle">${status.count}</th>
						<td colspan="2"><form:input class="form-control" path="pformDto[${status.index}].addCondition" disabled="${command.taskUrl eq 'ProcessApproval.html' ? true : false }"/></td>
						<td class="text-center  vertical-align-middle"><form:checkbox path="pformDto[${status.index}].condNo" value="ADC4" /></td>
					</tr>
				</c:if>
							</c:forEach>
						</tbody>
					</table>
				</div>
				</div>
			