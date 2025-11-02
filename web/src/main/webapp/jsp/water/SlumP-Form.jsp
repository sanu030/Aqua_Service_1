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
<h4>P-Form Details Entry</h4>
				<table class="table table-bordered">
					<thead>
						<tr>
						<th colspan="4" class="text-center"><h5 class="text-bold margin-top-5 margin-bottom-5">IDN NO:- ${command.apmApplicationId}</h5></th>
						</tr>
						<tr>
						<th class="text-center">Sr. No.</th>
						<th class="text-center" colspan="2">Terms & Conditions</th>
						<th class="text-center">Include ?</th>
						</tr>
					</thead>
					<tbody>
					<c:set var="desgn" value="${command.userSession.employee.designation.dsgshortname}"></c:set>
					<c:forEach items="${command.pformMaster}" var="pfrom" varStatus="status">
					<c:if test="${pfrom.conditionCode eq 'TT1'}">
						<tr>
							<th class="text-center">${status.count}</th>
							<td colspan="2"><p>To take <form:input class="textbox-4" path="pformDto[${status.index}].toTakeMm101" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> mm dia. Stand post water connection with <form:input class="textbox-4" path="pformDto[${status.index}].toTakeMm102" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> mm dia internal pipeline with <form:input class="textbox-4" path="pformDto[${status.index}].toTakeMm103" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> mm size private meter under section 92 of M.M.C. Act in General Washing place and be charged as W.C. Rule <form:input class="textbox-4" path="pformDto[${status.index}].toTakeMmRule101" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> for <form:input class="textbox-4" path="pformDto[${status.index}].toTakeMmFor101" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> purpose.</p></td>
							<td class="text-center"><form:checkbox  path="pformDto[${status.index}].condNo" value="TT1" /></td>
						</tr>
						</c:if>
						<c:if test="${pfrom.conditionCode eq 'TR1'}">
						<tr>
							<th class="text-center">${status.count}</th>
							<td colspan="2"><p>To regularize <form:input class="textbox-4 " path="pformDto[${status.index}].toRegularizeMm1" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> mm dia. Stand post water connection with <form:input class="textbox-4" path="pformDto[${status.index}].toRegularizeMm2" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> mm dia internal pipeline with <form:input class="textbox-4 " path="pformDto[${status.index}].toRegularizeMm3" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> mm size private meter under section 92 of M.M.C. Act in General Washing place and be charged as W.C. Rule <form:input class="textbox-4" path="pformDto[${status.index}].toRegularizeMmRule" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> for <form:input class="textbox-4" path="pformDto[${status.index}].toRegularizeMmFor" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> purpose.</p></td>
							<td class="text-center"><form:checkbox  path="pformDto[${status.index}].condNo" value="TR1" /></td>
						</tr>
						</c:if>
						<c:if test="${pfrom.conditionCode eq 'CHRG'}">
						<tr>
							<th rowspan="15" class="text-center">${status.count}</th>
							<td colspan="2">To make the following payment,</td>
							<td></td>
						</tr>
						<tr>
							<td>a. Security Deposit.</td>
							<td>
								<div class="col-sm-11  padding-left-0">
									<form:input class="form-control amountClass" path="pformDto[${status.index}].chargesSection1" disabled="${command.viewMode eq 'Y' ? true : false }"/>
									<form:hidden path="pformDto[${status.index}].chargesSectionChrg1" value="${command.getTaxIdMap().get('DFPC')}"/>	
								</div>
								<div class="1">
										<form:checkbox path="pformDto[${status.index}].chargeFlag1" id="chargeFlag1" value="Y" />
								</div>
							</td>
							<td rowspan="14" class="text-center"><form:checkbox  path="pformDto[${status.index}].condNo" value="CHRG" class="charge"/></td>
						</tr>
						<tr>
							<td>b. Non Assesment Charges</td>
							<td>
								<div class="col-sm-11  padding-left-0">
									<form:input class="form-control amountClass" path="pformDto[${status.index}].chargesSection2" disabled="${command.viewMode eq 'Y' ? true : false }"/>
									<form:hidden path="pformDto[${status.index}].chargesSectionChrg2" value="${command.getTaxIdMap().get('NAC')}"/>	
								</div>
								<div class="1">
										<form:checkbox path="pformDto[${status.index}].chargeFlag2" id="chargeFlag2" value="Y" />
								</div>
							</td>
						</tr>
						<tr>
							<td>c. Conn. Disconnection Charges</td>
							<td>
								<div class="col-sm-11  padding-left-0">
									<form:input class="form-control amountClass" path="pformDto[${status.index}].chargesSection3" disabled="${command.viewMode eq 'Y' ? true : false }"/>
									<form:hidden path="pformDto[${status.index}].chargesSectionChrg3" value="${command.getTaxIdMap().get('CCCAC')}"/>
								</div>
								<div class="1">
										<form:checkbox path="pformDto[${status.index}].chargeFlag3" id="chargeFlag3" value="Y" />
								</div>
							</td>
						</tr>
						<tr>
							<td>d. Mis Use Charges</td>
							<td>
								<div class="col-sm-11  padding-left-0">
									<form:input class="form-control amountClass" path="pformDto[${status.index}].chargesSection4" disabled="${command.viewMode eq 'Y' ? true : false }"/>
										<form:hidden path="pformDto[${status.index}].chargesSectionChrg4" value="${command.getTaxIdMap().get('MUS')}"/>
								</div>
								<div class="1">
										<form:checkbox path="pformDto[${status.index}].chargeFlag4" id="chargeFlag4" value="Y" />
								</div>	
							</td>
						</tr>
						<tr>
							<td>e. Charges towards fraudulent use of municipal water:</td>
							<td>
								<div class="col-sm-11  padding-left-0">
									<form:input class="form-control amountClass" path="pformDto[${status.index}].chargesSection5" disabled="${command.viewMode eq 'Y' ? true : false }"/>
										<form:hidden path="pformDto[${status.index}].chargesSectionChrg5" value="${command.getTaxIdMap().get('FDC')}"/>
								</div>
								<div class="1">
										<form:checkbox path="pformDto[${status.index}].chargeFlag5" id="chargeFlag5" value="Y" />
								</div>	
							</td>
						</tr>
						<tr>
							<td>f. Cost of making connection: Rs.</td>
							<td>
								<div class="col-sm-11  padding-left-0">
									<form:input class="form-control amountClass" path="pformDto[${status.index}].chargesSection6" disabled="${command.viewMode eq 'Y' ? true : false }"/>
										<form:hidden path="pformDto[${status.index}].chargesSectionChrg6" value="${command.getTaxIdMap().get('MWC')}"/>
								</div>
								<div class="1">
									<form:checkbox path="pformDto[${status.index}].chargeFlag6" id="chargeFlag6" value="Y" />
								</div>
							</td>
						</tr>
						<tr>
							<td>g. Meter Fixing Charges</td>
							<td>
								<div class="col-sm-11  padding-left-0">
									<form:input class="form-control amountClass" path="pformDto[${status.index}].chargesSection7" disabled="${command.viewMode eq 'Y' ? true : false }"/>
										<form:hidden path="pformDto[${status.index}].chargesSectionChrg7" value="${command.getTaxIdMap().get('MFCNAC')}"/>
								</div>
								<div class="1">
										<form:checkbox path="pformDto[${status.index}].chargeFlag7" id="chargeFlag7" value="Y" />
								</div>
							</td>
						</tr>
						<tr>
							<td>h. Meter Removal Charges</td>
							<td>
								<div class="col-sm-11  padding-left-0">
									<form:input class="form-control amountClass" path="pformDto[${status.index}].chargesSection8" disabled="${command.viewMode eq 'Y' ? true : false }"/>
										<form:hidden path="pformDto[${status.index}].chargesSectionChrg8" value="${command.getTaxIdMap().get('MRCAC')}"/>
								</div>
								<div class="1">
										<form:checkbox path="pformDto[${status.index}].chargeFlag8" id="chargeFlag8" value="Y" />
								</div>
							</td>
						</tr>
						<tr>
							<td>i. Meter Damage Charges</td>
							<td>
								<div class="col-sm-11  padding-left-0">
									<form:input class="form-control amountClass" path="pformDto[${status.index}].chargesSection9" disabled="${command.viewMode eq 'Y' ? true : false }"/>
										<form:hidden path="pformDto[${status.index}].chargesSectionChrg9" value="${command.getTaxIdMap().get('RC/DC/AMR')}"/>
								</div>
								<div class="1">
									<form:checkbox path="pformDto[${status.index}].chargeFlag9" id="chargeFlag9" value="Y" />
								</div>
							</td>
						</tr>
						<tr>
							<td>j. Penalty Charges</td>
							<td>
								<div class="col-sm-11  padding-left-0">
									<form:input class="form-control amountClass" path="pformDto[${status.index}].chargesSection10" disabled="${command.viewMode eq 'Y' ? true : false }"/>
										<form:hidden path="pformDto[${status.index}].chargesSectionChrg10" value="${command.getTaxIdMap().get('PWC')}"/>
								</div>
								<div class="1">
										<form:checkbox path="pformDto[${status.index}].chargeFlag10" id="chargeFlag10" value="Y" />
								</div>
							</td>
						</tr>
						<tr>
							<td><div class="col-sm-1 padding-left-0 padding-right-0">k.</div>
								<div class="col-sm-6 padding-left-0 padding-right-0">
								<form:select  class="form-control" path="pformDto[${status.index}].chargesSectionLbl1" id="chargesSectionLbl1" disabled="${command.viewMode eq 'Y' ? true : false }">
										<form:option value="0" selected="true">---Select---</form:option>
										<c:forEach var="tax" items="${command.taxList}">
										<form:option value="${tax.taxId}">${tax.taxDesc}</form:option>
										</c:forEach>
									</form:select>
								</div>
							</td>
							<td>
								<div class="col-sm-11  padding-left-0">
									<form:input class="form-control amountClass" path="pformDto[${status.index}].chargesSectionEnterable1" disabled="${command.viewMode eq 'Y' ? true : false }"/>
								</div>
								<div class="1">
										<form:checkbox path="pformDto[${status.index}].chargeFlag11" id="chargeFlag11" value="Y" />
								</div>
							</td>
						</tr>
						<tr>
							<td><div class="col-sm-1 padding-left-0 padding-right-0">l.</div>
								<div class="col-sm-6 padding-left-0 padding-right-0">
								<form:select  class="form-control" path="pformDto[${status.index}].chargesSectionLbl2" id="chargesSectionLbl2" disabled="${command.viewMode eq 'Y' ? true : false }">
										<form:option value="0" selected="true">---Select---</form:option>
										<c:forEach var="tax" items="${command.taxList}">
										<form:option value="${tax.taxId}">${tax.taxDesc}</form:option>
										</c:forEach>
									</form:select>
								</div>	
							</td>
							<td>
								<div class="col-sm-11  padding-left-0">
									<form:input class="form-control amountClass" path="pformDto[${status.index}].chargesSectionEnterable2" disabled="${command.viewMode eq 'Y' ? true : false }"/>
								</div>
								<div class="1">
										<form:checkbox path="pformDto[${status.index}].chargeFlag12" id="chargeFlag12" value="Y" />
								</div>
							</td>
						</tr>
						<tr>
							<td><div class="col-sm-1 padding-left-0 padding-right-0">m.</div> 
								<div class="col-sm-6 padding-left-0 padding-right-0">
								<form:select  class="form-control" path="pformDto[${status.index}].chargesSectionLbl3" id="chargesSectionLbl3" disabled="${command.viewMode eq 'Y' ? true : false }">
										<form:option value="0" selected="true">---Select---</form:option>
										<c:forEach var="tax" items="${command.taxList}">
										<form:option value="${tax.taxId}">${tax.taxDesc}</form:option>
										</c:forEach>
									</form:select>
								</div>
							</td>
							<td>
								<div class="col-sm-11  padding-left-0">
									<form:input class="form-control amountClass" path="pformDto[${status.index}].chargesSectionEnterable3" disabled="${command.viewMode eq 'Y' ? true : false }"/>
								</div>
								<div class="1">
									<form:checkbox path="pformDto[${status.index}].chargeFlag13" id="chargeFlag13" value="Y" />
								</div>
							</td>
						</tr>
						<tr>
							<td colspan="2"><span class="text-bold">NOTE:</span> If any deficit in above mentioned payments arises due change in prevailing policy/rules, etc. then such deficit in amount will be paid before availing water connection.</td>
						</tr>
						</c:if>
						<c:if test="${pfrom.conditionCode eq 'SDC'}">
						<tr>
							<th class="text-center">${status.count}</th>
							<td colspan="2">To submit Self declaration by the seceratory of null committee indemnifying M.C.G.M. from litigation / disputes, etc. that may arise in future due to granting of water connection and also if the structures are situated in private property.</td>
							<td></td>
						</tr>
						</c:if>
						<c:if test="${pfrom.conditionCode eq 'SDS'}">
						<tr>
							<th rowspan="11" class="text-center">${status.count}</th>
							<td colspan="2">Self declaration by the seceratory stating therein that,</td>
							<td><form:hidden path="pformDto[${status.index}].condNo" value="SDS" /></td>
						</tr>
						
						<tr>
							<td colspan="2">a. Any additional member/s will be allowed in null committee in future whenever called upon.</td>
							<td></td>
						</tr>
						<tr>
							<td colspan="2">b. All the copies of the documents submitted are authentic and if it is found that false documents are submitted then we have no objection to disconnect the water connection forthwith.</td>
							<td></td>
						</tr>
						<tr>
							<td colspan="2">c. If water taps are found extended into the hutments without prior sanction from the competent authority then we have no objection to disconnect the water connection forthwith.</td>
							<td></td>
						<tr>
							<td colspan="2">d. Any outstanding dues towards fees/ charges/ deposits, etc. if any found at later stage shall be paid to the M.C.G.M. within stipulated period, failing which we are aware that water connection is liable for disconnection of water connection.</td>
							<td></td>
						</tr>
						<tr>
							<td colspan="2">e. I am ready to remove pipes and fitting whenever called upon by MCGM.</td>
							<td></td>
						<tr>
							<td colspan="2">f. Water connection is granted at convenient location from existing water main network and We will come forward for shifting of water connection on strengthened water main network at our cost in future.</td>
							<td></td>
						</tr>
						<tr>
							<td colspan="2">g. Water connection is granted at convenient location from existing water main network and We will come forward for shifting of water connection on newly laid water main network at our cost in future.</td>
							<td class="text-center"><form:checkbox  path="pformDto[${status.index}].conditionLabel5" value="5G" /></td>
						</tr>
						<tr>
							<td colspan="2">h. Granting of stand post water connection permission will not construed as permission from the Municipal Corporation of Greater Mumbai to regularise the structure to which water connection is granted. The said water connection will not be used as a proof for authorisation of the structure. This permission issued is whiteout prejudice to the right of M.C.G.M. to take legal action against the unauthorised construction as per M.M.C. Act other rules.</td>
							<td class="text-center"><form:checkbox  path="pformDto[${status.index}].conditionLabel6" value="5H" /></td>
						</tr>
						<tr>
							<td colspan="2">i. These is no case pending in court of law between us and owner of the land regarding structures.</td>
							<td></td>
						</tr>
						<tr>
							<td colspan="2">j. All conditions mentioned herein above will be binding all the members of null committee as well as descendants/ legaln heirs/ occupants of the hutments covered in proposed water connection.</td>
							<td></td>
						</tr>
						</c:if>
						<c:if test="${pfrom.conditionCode eq 'TSRP'}">
						<tr>
							<th class="text-center">${status.count}</th>
							<td colspan="2">To submit valid Road Opening Permission before availing water connection.</td>
							<td class="text-center"><form:checkbox  path="pformDto[${status.index}].condNo" value="TSRP" /></td>
						</tr>
						</c:if>
						<c:if test="${pfrom.conditionCode eq 'DC'}">
						<tr>
							<th class="text-center">${status.count}</th>
							<td colspan="2">To obtain drainage certification on C-form from A.E.(Maint)/ A.E.(Env) of the ward.</td>
							<td class="text-center"><form:checkbox  path="pformDto[${status.index}].condNo" value="DC" /></td>
						</tr>
						</c:if>
						<c:if test="${pfrom.conditionCode eq 'WPR'}">
						<tr>
							<th class="text-center">${status.count}</th>
							<td colspan="2">This water connection will be allowed without prejudice to any action in future by the Authority as per prevailing rules.</td>
							<td class="text-center"><form:checkbox  path="pformDto[${status.index}].condNo" value="WPR" /></td>
						</tr>
						</c:if>
						<c:if test="${pfrom.conditionCode eq 'TAC'}">
						<tr>
							<th class="text-center">${status.count}</th>
							<td colspan="2">To Comply and observe all usual terms and conditions.</td>
							<td class="text-center"><form:checkbox  path="pformDto[${status.index}].condNo" value="TAC" /></td>
						</tr>
						</c:if>
						<c:if test="${pfrom.conditionCode eq 'LP'}">
						<tr>
							<th class="text-center">${status.count}</th>
							<td colspan="2">If applicant wishes to change Licenced Plumber (L.P.) then N.O.C. of earlier L.P. shall be submitted to the office of the undersigned.</td>
							<td class="text-center"><form:checkbox  path="pformDto[${status.index}].condNo" value="LP" /></td>
						</tr>
						</c:if>
						<c:if test="${pfrom.conditionCode eq 'PFORM'}">
						<tr>
							<th class="text-center">${status.count}</th>
							<td colspan="2">This P-form is valid only for one year. Revalidation of the P-form will be done on basis of prevailing policy and parameters.</td>
							<td class="text-center"><form:checkbox  path="pformDto[${status.index}].condNo" value="PFORM" /></td>
						</tr>
						</c:if>
						<c:if test="${pfrom.conditionCode eq 'ENT1'}">
							<tr>
								<th class="text-center vertical-align-middle">${status.count}</th>
								<td colspan="2">The Earlier P Form No. <form:input class="textbox-10 text-center hasNumber" path="pformDto[${status.index}].earlierPformNo" disabled="${command.viewMode eq 'Y' ? true : false }"/> dated <form:input class="textbox-10 text-center earlierPform" path="pformDto[${status.index}].earlierPformDate"  disabled="${command.viewMode eq 'Y' ? true : false }"/>shall be treated as cancelled.</td>
								<td class="text-center vertical-align-middle"><form:checkbox  path="pformDto[${status.index}].condNo" value="ENT1" /></td>
							</tr>
						</c:if>
						<c:if test="${pfrom.conditionCode eq 'ENT2'}">
						<tr>
							<th class="text-center">${status.count}</th>
							<td colspan="2"><form:input class="form-control" path="pformDto[${status.index}].conditionLabel2" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/></td>
							<td class="text-center"><form:checkbox  path="pformDto[${status.index}].condNo" value="ENT2" /></td>
						</tr>
						</c:if>
						<c:if test="${pfrom.conditionCode eq 'ENT3'}">
						<tr>
							<th class="text-center">${status.count}</th>
							<td colspan="2"><form:input class="form-control" path="pformDto[${status.index}].conditionLabel3" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/></td>
							<td class="text-center"><form:checkbox  path="pformDto[${status.index}].condNo" value="ENT3" /></td>
						</tr>
						</c:if>
						<c:if test="${pfrom.conditionCode eq 'ENT4'}">
						<tr>
							<th class="text-center">${status.count}</th>
							<td colspan="2"><form:input class="form-control" path="pformDto[${status.index}].conditionLabel4" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/></td>
							<td class="text-center"><form:checkbox  path="pformDto[${status.index}].condNo" value="ENT4" /></td>
						</tr>
						</c:if>
						<c:if test="${pfrom.conditionCode eq 'ADC1'}">
					<tr>
						<th class="text-center  vertical-align-middle">${status.count}</th>
						<td colspan="2"><form:input class="form-control" path="pformDto[${status.index}].addCondition" disabled="${desgn ne 'AEWW' ? true : false }"/></td>
						<td class="text-center  vertical-align-middle"><form:checkbox path="pformDto[${status.index}].condNo" value="ADC1" /></td>
					</tr>
				</c:if>
					<c:if test="${pfrom.conditionCode eq 'ADC2'}">
					<tr>
						<th class="text-center  vertical-align-middle">${status.count}</th>
						<td colspan="2"><form:input class="form-control" path="pformDto[${status.index}].addCondition" disabled="${desgn ne 'AEWW' ? true : false }"/></td>
						<td class="text-center  vertical-align-middle"><form:checkbox path="pformDto[${status.index}].condNo" value="ADC2" /></td>
					</tr>
				</c:if>
					<c:if test="${pfrom.conditionCode eq 'ADC3'}">
					<tr>
						<th class="text-center  vertical-align-middle">${status.count}</th>
						<td colspan="2"><form:input class="form-control" path="pformDto[${status.index}].addCondition" disabled="${desgn ne 'AEWW' ? true : false }"/></td>
						<td class="text-center  vertical-align-middle"><form:checkbox path="pformDto[${status.index}].condNo" value="ADC3" /></td>
					</tr>
				</c:if>
					<c:if test="${pfrom.conditionCode eq 'ADC4'}">
					<tr>
						<th class="text-center  vertical-align-middle">${status.count}</th>
						<td colspan="2"><form:input class="form-control" path="pformDto[${status.index}].addCondition" disabled="${desgn ne 'AEWW' ? true : false }"/></td>
						<td class="text-center  vertical-align-middle"><form:checkbox path="pformDto[${status.index}].condNo" value="ADC4" /></td>
					</tr>
				</c:if>
					</c:forEach>
					</tbody>
				</table>
				</div>