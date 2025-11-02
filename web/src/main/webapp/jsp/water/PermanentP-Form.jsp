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
								<th colspan="9" class="text-center"><h5 class="text-bold margin-top-5 margin-bottom-5">PERMANENT WATER CONNECTION (NON SLUM) IDN NO:${command.apmApplicationId}</h5></th>
							</tr>
							<tr>
								<th class="text-center">Sr. No.</th>
								<th colspan="7" class="text-center">List Of Conditions To Be Compiled With</th>
								<th class="text-center">Action</th>
							</tr>
						</thead>
						<tbody>
						<c:set var="desgn" value="${command.userSession.employee.designation.dsgshortname}"></c:set>
							<c:forEach items="${command.pformMaster}" var="pfrom" varStatus="status">
							
							<c:if test="${pfrom.conditionCode eq 'TT1'}">
							<tr>
								<th class="text-center vertical-align-middle">${status.count}</th>
								<td colspan="7">To take <form:input class="textbox-4 text-center" path="pformDto[${status.index}].toTakeMm101" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> mm dia. water connection with <form:input class="textbox-4 text-center" path="pformDto[${status.index}].toTakeMm102" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> mm dia. pipe in Municipal limit, <form:input class="textbox-4 text-center" path="pformDto[${status.index}].toTakeMm103" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> mm dia. pipe in Private limit, and <form:input class="textbox-4 text-center" path="pformDto[${status.index}].toTakeMm104" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> mm size . AMR Meter (if available) / Private meter under section <form:input class="textbox-10 text-center" path="pformDto[${status.index}].toTakeSection101" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> of M.M.C. Act. and to be charged as per W.C. Rule <form:input class="textbox-10 text-center" path="pformDto[${status.index}].toTakeMmRule101" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> for <form:input class="textbox-10 text-center" path="pformDto[${status.index}].toTakeMmFor101" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> purpose.</td>
								<td class="text-center vertical-align-middle"><form:checkbox  path="pformDto[${status.index}].condNo" value="TT1" /></td>
							</tr>
							</c:if>
							<c:if test="${pfrom.conditionCode eq 'TT2'}">
							<tr>
								<th class="text-center vertical-align-middle">${status.count}</th>
								<td colspan="7">To take <form:input class="textbox-4 text-center" path="pformDto[${status.index}].toTakeMm201" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> mm dia. water connection with <form:input class="textbox-4 text-center" path="pformDto[${status.index}].toTakeMm202" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> mm dia. pipe in Municipal limit, <form:input class="textbox-4 text-center" path="pformDto[${status.index}].toTakeMm203" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/>mm dia. pipe in Private limit, and <form:input class="textbox-4 text-center" path="pformDto[${status.index}].toTakeMm204" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> mm size . AMR Meter (if available) / Private meter under section <form:input class="textbox-10 text-center" path="pformDto[${status.index}].toTakeSection201" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> of M.M.C. Act. and to be charged as per W.C. Rule <form:input class="textbox-10 text-center" path="pformDto[${status.index}].toTakeMmRule201" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> for <form:input class="textbox-10 text-center" path="pformDto[${status.index}].toTakeMmFor201" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> purpose for the period <form:input class="textbox-4 text-center" path="pformDto[${status.index}].toTakeMmPeriod201" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> and as per W.C. Rule <form:input class="textbox-10 text-center" path="pformDto[${status.index}].toTakeMmRule202" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> thereafter</td>
								<td class="text-center vertical-align-middle"><form:checkbox  path="pformDto[${status.index}].condNo" value="TT2" /></td>
							</tr>
							</c:if>
							<c:if test="${pfrom.conditionCode eq 'TT3'}">
							<tr>
								<th class="text-center vertical-align-middle">${status.count}</th>
								<td colspan="7">To take <form:input class="textbox-4 text-center" path="pformDto[${status.index}].toTakeMm301" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> mm dia. water connection with <form:input class="textbox-4 text-center" path="pformDto[${status.index}].toTakeMm302" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> mm dia. Pipe for length of <form:input class="textbox-4 text-center" path="pformDto[${status.index}].toTakeMm303" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> mtr. And <form:input class="textbox-4 text-center" path="pformDto[${status.index}].toTakeMm304" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> mm dia. pipe line for remaining length of <form:input class="textbox-4 text-center" path="pformDto[${status.index}].toTakeMmLength301" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> mts. with <form:input class="textbox-4 text-center" path="pformDto[${status.index}].toTakeMmAmr301" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> mm size AMR Meter (if available) / Private meter under section <form:input class="textbox-10 text-center" path="pformDto[${status.index}].toTakeSection301" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> of M.M.C. Act and to be charged as per W.C. Rule <form:input class="textbox-10 text-center" path="pformDto[${status.index}].toTakeMmRule301" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> for <form:input class="textbox-10 text-center" path="pformDto[${status.index}].toTakeMmFor301" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> purpose.</td>
								<td class="text-center vertical-align-middle"><form:checkbox  path="pformDto[${status.index}].condNo" value="TT3" /></td>
							</tr>
							</c:if>
							<c:if test="${pfrom.conditionCode eq 'TT4'}">
							<tr>
								<th class="text-center vertical-align-middle">${status.count}</th>
								<td colspan="7">To take <form:input class="textbox-4 text-center" path="pformDto[${status.index}].toTakeMm401" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> mm dia. water connection with <form:input class="textbox-4 text-center" path="pformDto[${status.index}].toTakeMm402" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> mm dia. Pipe for length of <form:input class="textbox-4 text-center" path="pformDto[${status.index}].toTakeMm403" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> mtr. And <form:input class="textbox-4 text-center" path="pformDto[${status.index}].toTakeMm404" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> mm dia. pipe line for remaining length of <form:input class="textbox-4 text-center" path="pformDto[${status.index}].toTakeMm405" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> mts. with <form:input class="textbox-4 text-center" path="pformDto[${status.index}].toTakeMm406" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> mm size AMR Meter (if available) / Private meter under section <form:input class="textbox-10 text-center" path="pformDto[${status.index}].toTakeSection401" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> of M.M.C. Act and to be charged as per W.C. Rule <form:input class="textbox-10 text-center" path="pformDto[${status.index}].toTakeMmRule401" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> for <form:input class="textbox-10 text-center" path="pformDto[${status.index}].toTakeMmFor401" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> purpose for the period <form:input class="textbox-10 text-center" path="pformDto[${status.index}].toTakeMmLength401" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> and as per W.C. Rule <form:input class="textbox-10 text-center" path="pformDto[${status.index}].toTakeMmAmr401" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> thereafter.</td>
								<td class="text-center vertical-align-middle"><form:checkbox  path="pformDto[${status.index}].condNo" value="TT4" /></td>
							</tr>
							</c:if>
							<c:if test="${pfrom.conditionCode eq 'PCA'}">
							<tr>
								<th class="text-center vertical-align-middle">${status.count}</th>
								<td colspan="7">This water connection is allowed only for the portion <form:input class="textbox-40 text-center" path="pformDto[${status.index}].portion1" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/></td>
								<td class="text-center vertical-align-middle"><form:checkbox  path="pformDto[${status.index}].condNo" value="PCA" /></td>
							</tr>
							</c:if>
							<c:if test="${pfrom.conditionCode eq 'DUP'}">
							<tr>
								<th class="text-center vertical-align-middle">${status.count}</th>
								<td colspan="7">Downtakes/ Uptakes other than the portion stated above in point number <form:input class="textbox-10 text-center" path="pformDto[${status.index}].downtakesUptakes1" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> will be kept plugged and will not be opened under any circumstances without prior permission from M.C.G.M.</td>
								<td class="text-center vertical-align-middle"><form:checkbox  path="pformDto[${status.index}].condNo" value="DUP" /></td>
							</tr>
							</c:if>
							<c:if test="${pfrom.conditionCode eq 'TR1'}">
							<tr>
								<th class="text-center vertical-align-middle">${status.count}</th>
								<td colspan="7">To retain <form:input class="textbox-4 text-center" path="pformDto[${status.index}].toRetainMm101" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> mm dia existing water connection with <form:input class="textbox-4 text-center" path="pformDto[${status.index}].toRetainMm102" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> mm dia pipe in municipal limit and to provide with <form:input class="textbox-4 text-center" path="pformDto[${status.index}].toRetainMm103" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> mm dia AMR Meter (if available) / Private meter, <form:input class="textbox-4 text-center" path="pformDto[${status.index}].toRetainMm104" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> mm dia pipe in private limit, under section <form:input class="textbox-4 text-center" path="pformDto[${status.index}].toRetainSection101" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> of M.M.C. Act and to be charged as per W.C. Rule <form:input class="textbox-10 text-center" path="pformDto[${status.index}].toRetainMmRule101" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> for <form:input class="textbox-4 text-center" path="pformDto[${status.index}].toRetainMmFor101" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> purpose.</td>
								<td class="text-center vertical-align-middle"><form:checkbox  path="pformDto[${status.index}].condNo" value="TR1" /></td>
							</tr>
							</c:if>
							<c:if test="${pfrom.conditionCode eq 'TR2'}">
							<tr>
								<th class="text-center vertical-align-middle">${status.count}</th>
								<td colspan="7">To retain <form:input class="textbox-4 text-center" path="pformDto[${status.index}].toRetainMm101" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> mm dia existing water connection with <form:input class="textbox-4 text-center" path="pformDto[${status.index}].toRetainMm102" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> mm dia pipe in municipal limit and to provide with <form:input class="textbox-4 text-center" path="pformDto[${status.index}].toRetainMm103" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> mm dia AMR Meter (if available) / Private meter, <form:input class="textbox-4 text-center" path="pformDto[${status.index}].toRetainMm104" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> mm dia pipe in private limit, under section <form:input class="textbox-10 text-center" path="pformDto[${status.index}].toRetainSection101" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> of M.M.C. Act and to be charged as per W.C. Rule <form:input class="textbox-10 text-center" path="pformDto[${status.index}].toRetainMmRule101" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> for <form:input class="textbox-10 text-center" path="pformDto[${status.index}].toRetainMmFor101" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> purpose for the period <form:input class="textbox-10 text-center" path="pformDto[${status.index}].toRetainMmPeriod101" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> and as per W.C. Rule <form:input class="textbox-10 text-center" path="pformDto[${status.index}].toRetainMmRule102" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> thereafter.</td>
								<td class="text-center vertical-align-middle"><form:checkbox  path="pformDto[${status.index}].condNo" value="TR2" /></td>
							</tr>
							</c:if>
							<c:if test="${pfrom.conditionCode eq 'TA1'}">
							<tr>
								<th class="text-center vertical-align-middle">${status.count}</th>
								<td colspan="7">To allow to take 15 mm dia. downtake from overhead Domestic Tank for <form:input class="textbox-4 text-center" path="pformDto[${status.index}].takeTank" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> and to provide 15 mm dia, submeter on it and to charge it as per W.C. Rule <form:input class="textbox-4 text-center" path="pformDto[${status.index}].takeRule" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> with rebate to the main meter.</td>
								<td class="text-center vertical-align-middle"><form:checkbox  path="pformDto[${status.index}].condNo" value="TA1" /></td>
							</tr>
							</c:if>
							<c:if test="${pfrom.conditionCode eq 'TA2'}">
							<tr>
								<th class="text-center vertical-align-middle">${status.count}</th>
								<td colspan="7">To allow to take 15 mm dia. downtake from overhead Flushing Tank for <form:input class="textbox-4 text-center" path="pformDto[${status.index}].takeTank" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> and to provide 15 mm dia, submeter on it and to charge it as per W.C. Rule <form:input class="textbox-10 text-center" path="pformDto[${status.index}].takeRule" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> with rebate to the main meter.</td>
								<td class="text-center vertical-align-middle"><form:checkbox  path="pformDto[${status.index}].condNo" value="TA2" /></td>
							</tr>
							</c:if>
							<c:if test="${pfrom.conditionCode eq 'KEY'}">
							<tr>
								<th class="text-center">${status.count}</th>
								<td colspan="7">To provide meter chamber of adequate size with proper lock and key arrangement.</td>
								<td class="text-center"><form:checkbox  path="pformDto[${status.index}].condNo" value="KEY" /></td>
							</tr>
							</c:if>
							<c:if test="${pfrom.conditionCode eq 'PRO'}">
							<tr>
								<th rowspan="11" class="text-center vertical-align-middle">${status.count}</th>
								<td colspan="7">To create Pro-rata entry and to give rebate to the main meter as detailed below:</td>
								<td rowspan="11" class="text-center vertical-align-middle"><form:checkbox  path="pformDto[${status.index}].condNo" value="PRO" /></td>
							</tr>
							<tr>
								<td rowspan="5" class="text-center text-bold vertical-align-middle">a</td>
								<td colspan="6"><b>1.</b> For consumption of <form:input class="textbox-10 text-center" path="pformDto[${status.index}].proRataA11" value="" disabled="${command.viewMode eq 'Y' ? true : false }"/> Litres per day for <form:input class="textbox-10 text-center" path="pformDto[${status.index}].proRataA12" value=""  disabled="${command.viewMode eq 'Y' ? true : false }"/> situated at <form:input class="textbox-30 text-center" path="pformDto[${status.index}].proRataA13" value=""  disabled="${command.viewMode eq 'Y' ? true : false }"/> for period of <form:input class="textbox-10 text-center" path="pformDto[${status.index}].proRataA14" value=""  disabled="${command.viewMode eq 'Y' ? true : false }"/>.</td>
							</tr>
							<tr>
								<td colspan="6"><b>2.</b> For consumption of <form:input class="textbox-10 text-center" path="pformDto[${status.index}].proRataA21" value=""  disabled="${command.viewMode eq 'Y' ? true : false }"/> Litres per day for <form:input class="textbox-10 text-center" path="pformDto[${status.index}].proRataA22" value=""  disabled="${command.viewMode eq 'Y' ? true : false }"/> situated at <form:input class="textbox-30 text-center" path="pformDto[${status.index}].proRataA23" value=""  disabled="${command.viewMode eq 'Y' ? true : false }"/> for period of <form:input class="textbox-10 text-center" path="pformDto[${status.index}].proRataA24" value=""  disabled="${command.viewMode eq 'Y' ? true : false }"/>.</td>
							</tr>
							<tr>
								<td colspan="6"><b>3.</b> For consumption of <form:input class="textbox-10 text-center" path="pformDto[${status.index}].proRataA31" value=""  disabled="${command.viewMode eq 'Y' ? true : false }"/> Litres per day for <form:input class="textbox-10 text-center" path="pformDto[${status.index}].proRataA32" value=""  disabled="${command.viewMode eq 'Y' ? true : false }"/> situated at <form:input class="textbox-30 text-center" path="pformDto[${status.index}].proRataA33" value=""  disabled="${command.viewMode eq 'Y' ? true : false }"/> for period of <form:input class="textbox-10 text-center" path="pformDto[${status.index}].proRataA34" value=""  disabled="${command.viewMode eq 'Y' ? true : false }"/>.</td>
							</tr>
							<tr>
								<td colspan="6"><b>4.</b> For consumption of <form:input class="textbox-10 text-center" path="pformDto[${status.index}].proRataA41" value=""  disabled="${command.viewMode eq 'Y' ? true : false }"/> Litres per day for <form:input class="textbox-10 text-center" path="pformDto[${status.index}].proRataA42" value=""  disabled="${command.viewMode eq 'Y' ? true : false }"/> situated at <form:input class="textbox-30 text-center" path="pformDto[${status.index}].proRataA43" value=""  disabled="${command.viewMode eq 'Y' ? true : false }"/> for period of <form:input class="textbox-10 text-center" path="pformDto[${status.index}].proRataA44" value=""  disabled="${command.viewMode eq 'Y' ? true : false }"/>.</td>
							</tr>
							<tr>
								<td colspan="6"><b>5.</b> For consumption of <form:input class="textbox-10 text-center" path="pformDto[${status.index}].proRataA51" value=""  disabled="${command.viewMode eq 'Y' ? true : false }"/> Litres per day for <form:input class="textbox-10 text-center" path="pformDto[${status.index}].proRataA52" value=""  disabled="${command.viewMode eq 'Y' ? true : false }"/> situated at <form:input class="textbox-30 text-center" path="pformDto[${status.index}].proRataA53" value=""  disabled="${command.viewMode eq 'Y' ? true : false }"/> for period of <form:input class="textbox-10 text-center" path="pformDto[${status.index}].proRataA54" value=""  disabled="${command.viewMode eq 'Y' ? true : false }"/>.</td>
							</tr>
							<tr>
								<td rowspan="5" class="text-center text-bold vertical-align-middle">b</td>
								<td colspan="6"><b>1.</b> For consumption of <form:input class="textbox-10 text-center" path="pformDto[${status.index}].proRataB11" value=""  disabled="${command.viewMode eq 'Y' ? true : false }"/> Litres per day for <form:input class="textbox-10 text-center" path="pformDto[${status.index}].proRataB12" value=""  disabled="${command.viewMode eq 'Y' ? true : false }"/> situated at <form:input class="textbox-30 text-center" path="pformDto[${status.index}].proRataB13" value=""  disabled="${command.viewMode eq 'Y' ? true : false }"/>.</td>
							</tr>
							<tr>
								<td colspan="6"><b>2.</b> For consumption of <form:input class="textbox-10 text-center" path="pformDto[${status.index}].proRataB21" value=""  disabled="${command.viewMode eq 'Y' ? true : false }"/> Litres per day for <form:input class="textbox-10 text-center" path="pformDto[${status.index}].proRataB22" value=""  disabled="${command.viewMode eq 'Y' ? true : false }"/> situated at <form:input class="textbox-30 text-center" path="pformDto[${status.index}].proRataB23" value=""  disabled="${command.viewMode eq 'Y' ? true : false }"/>.</td>
							</tr>
							<tr>
								<td colspan="6"><b>3.</b> For consumption of <form:input class="textbox-10 text-center" path="pformDto[${status.index}].proRataB31" value=""  disabled="${command.viewMode eq 'Y' ? true : false }"/> Litres per day for <form:input class="textbox-10 text-center" path="pformDto[${status.index}].proRataB32" value=""  disabled="${command.viewMode eq 'Y' ? true : false }"/> situated at <form:input class="textbox-30 text-center" path="pformDto[${status.index}].proRataB33" value=""  disabled="${command.viewMode eq 'Y' ? true : false }"/>.</td>
							</tr>
							<tr>
								<td colspan="6"><b>4.</b> For consumption of <form:input class="textbox-10 text-center" path="pformDto[${status.index}].proRataB41" value=""  disabled="${command.viewMode eq 'Y' ? true : false }"/> Litres per day for <form:input class="textbox-10 text-center" path="pformDto[${status.index}].proRataB42" value=""  disabled="${command.viewMode eq 'Y' ? true : false }"/> situated at <form:input class="textbox-30 text-center" path="pformDto[${status.index}].proRataB43" value=""  disabled="${command.viewMode eq 'Y' ? true : false }"/>.</td>
							</tr>
							<tr>
								<td colspan="6"><b>5.</b> For consumption of <form:input class="textbox-10 text-center" path="pformDto[${status.index}].proRataB51" value=""  disabled="${command.viewMode eq 'Y' ? true : false }"/> Litres per day for <form:input class="textbox-10 text-center" path="pformDto[${status.index}].proRataB52" value=""  disabled="${command.viewMode eq 'Y' ? true : false }"/> situated at <form:input class="textbox-30 text-center" path="pformDto[${status.index}].proRataB53" value=""  disabled="${command.viewMode eq 'Y' ? true : false }"/>.</td>
							</tr>
							</c:if>
							<c:if test="${pfrom.conditionCode eq 'COCCN'}">
							<tr>
								<th class="text-center vertical-align-middle">${status.count}</th>
								<td colspan="7">To cut off water connections bearing below given CCN on water main: i.<form:input class="textbox-10 text-center" path="pformDto[${status.index}].toCutOffWater1" value=""  disabled="${command.viewMode eq 'Y' ? true : false }"/>, ii.<form:input class="textbox-10 text-center" path="pformDto[${status.index}].toCutOffWater2" value=""  disabled="${command.viewMode eq 'Y' ? true : false }"/>, iii.<form:input class="textbox-10 text-center" path="pformDto[${status.index}].toCutOffWater3" value=""  disabled="${command.viewMode eq 'Y' ? true : false }"/>, iv.<form:input class="textbox-10 text-center" path="pformDto[${status.index}].toCutOffWater4" value=""  disabled="${command.viewMode eq 'Y' ? true : false }"/>, v.<form:input class="textbox-10 text-center" path="pformDto[${status.index}].toCutOffWater5" value=""  disabled="${command.viewMode eq 'Y' ? true : false }"/></td>
								<td class="text-center vertical-align-middle"><form:checkbox  path="pformDto[${status.index}].condNo" value="COCCN" /></td>
							</tr>
							</c:if>
							<c:if test="${pfrom.conditionCode eq 'P1'}">
							<tr>
								<th class="text-center vertical-align-middle">${status.count}</th>
								<td colspan="7">To submit Full Occupation Certificate from the Planning authority.</td>
								<td class="text-center vertical-align-middle"><form:checkbox  path="pformDto[${status.index}].condNo" value="P1" /></td>
							</tr>
							</c:if>
							<c:if test="${pfrom.conditionCode eq 'P2'}">
							<tr>
								<th class="text-center vertical-align-middle">${status.count}</th>
								<td colspan="7">To submit Occupation Certificate for the portion for which water connection is designed. If Occupation Certificate for portion of the structure less than anticipated is received then water connection shall be redesigned accordingly.</td>
								<td class="text-center vertical-align-middle"><form:checkbox  path="pformDto[${status.index}].condNo" value="P2" /></td>
							</tr>
							</c:if>
							<c:if test="${pfrom.conditionCode eq 'P3'}">
							<tr>
								<th class="text-center vertical-align-middle">${status.count}</th>
								<td colspan="7">Size of connection will vary as per the prevailing norms at the time of connection.</td>
								<td class="text-center vertical-align-middle"><form:checkbox  path="pformDto[${status.index}].condNo" value="P3" /></td>
							</tr>
							</c:if>
							<c:if test="${pfrom.conditionCode eq 'P4'}">
							<tr>
								<th class="text-center vertical-align-middle">${status.count}</th>
								<td colspan="7">To submit Owner's assent.</td>
								<td class="text-center vertical-align-middle"><form:checkbox  path="pformDto[${status.index}].condNo" value="P4" /></td>
							</tr>
							</c:if>
							<c:if test="${pfrom.conditionCode eq 'SCRC'}">
							<tr>
								<th rowspan="5" class="text-center vertical-align-middle">${status.count}</th>
								<td colspan="7">To allow storages with capacities as given below. Storage compartments should be separate and water tight.</td>
								<td rowspan="5" class="text-center vertical-align-middle"><form:checkbox  path="pformDto[${status.index}].condNo" value="SCRC" /></td>
							</tr>
							<tr>
								<th colspan="4" class="text-center">Storage in Ltr. (Residential)</th>
								<th colspan="3" class="text-center">Storage in Ltr. (Commercial)</th>
							</tr>
							<tr>
								<th colspan="2"></th>
								<th class="text-center">Suction Tank</th>
								<th class="text-center">O.H. Tank</th>
								<th></th>
								<th class="text-center">Suction Tank</th>
								<th class="text-center">O.H. Tank</th>
							</tr>
							<tr>
								<th colspan="2" class="text-center vertical-align-middle">Domestic</th>
								<td><form:input path="pformDto[${status.index}].resDomSunTank" class="form-control text-center" value="${command.processFourDTO.storage.domSuctResi}" readonly="true"/></td>
								<td><form:input path="pformDto[${status.index}].resDomOHTank" class="form-control text-center" value="${command.processFourDTO.storage.domOhResi}" readonly="true"/></td>
								<th class="text-center vertical-align-middle">Domestic</th>
								<td><form:input path="pformDto[${status.index}].comDomSunTank" class="form-control text-center" value="${command.processFourDTO.storage.domSuctComm}" readonly="true"/></td>
								<td><form:input path="pformDto[${status.index}].comDomOHTank" class="form-control text-center" value="${command.processFourDTO.storage.domOhComm}" readonly="true"/></td>
							</tr>
							<tr>
								<th colspan="2" class="text-center vertical-align-middle">Flushing</th>
								<td><form:input path="pformDto[${status.index}].resFluSunTank" class="form-control text-center" value="${command.processFourDTO.storage.flushSuctResi}" readonly="true"/></td>
								<td><form:input path="pformDto[${status.index}].resFluOHTank" class="form-control text-center" value="${command.processFourDTO.storage.flushOhResi}" readonly="true"/></td>
								<th class="text-center vertical-align-middle">Flushing</th>
								<td><form:input path="pformDto[${status.index}].comFluSunTank" class="form-control text-center" value="${command.processFourDTO.storage.flushSuctComm}" readonly="true"/></td>
								<td><form:input path="pformDto[${status.index}].comFluOHTank" class="form-control text-center" value="${command.processFourDTO.storage.flushOhComm}" readonly="true"/></td>
							</tr>
							</c:if>
							<c:if test="${pfrom.conditionCode eq 'SDMAIN'}">
							<tr>
								<th rowspan="8" class="text-center vertical-align-middle">${status.count}</th>
								<td colspan="7">To pay the following Security Deposits as given below:</td>
								<td rowspan="8" class="text-center vertical-align-middle"><form:checkbox  path="pformDto[${status.index}].condNo" value="SDMAIN" /></td>
							</tr>
							<tr>
						
								<td colspan="7">Main connection for <form:input class="textbox-10 text-center" path="pformDto[${status.index}].securityDepositsSubMeter1"   disabled="${command.viewMode eq 'Y' ? true : false }"/> purpose: Rs. <form:input class="textbox-10 text-center" path="pformDto[${status.index}].securityDepositsRs1"  disabled="${command.viewMode eq 'Y' ? true : false }"/>.</td>
							</tr>
							<tr>
								<td colspan="7">Sub meter <form:input class="textbox-10 text-center" path="pformDto[${status.index}].securityDepositsSubMeter2"   disabled="${command.viewMode eq 'Y' ? true : false }"/> purpose: Rs. <form:input class="textbox-10 text-center" path="pformDto[${status.index}].securityDepositsRs2"  disabled="${command.viewMode eq 'Y' ? true : false }"/>.</td>
							</tr>
							<tr>
								<td colspan="7">Sub meter <form:input class="textbox-10 text-center" path="pformDto[${status.index}].securityDepositsSubMeter3"  disabled="${command.viewMode eq 'Y' ? true : false }" /> purpose: Rs. <form:input class="textbox-10 text-center" path="pformDto[${status.index}].securityDepositsRs3"  disabled="${command.viewMode eq 'Y' ? true : false }"/>.</td>
							</tr>
							<tr>
								<td colspan="7">Sub meter <form:input class="textbox-10 text-center" path="pformDto[${status.index}].securityDepositsSubMeter4"   disabled="${command.viewMode eq 'Y' ? true : false }"/> purpose: Rs. <form:input class="textbox-10 text-center" path="pformDto[${status.index}].securityDepositsRs4"  disabled="${command.viewMode eq 'Y' ? true : false }"/>.</td>
							</tr>
							<tr>
								<td colspan="7">Pro-rata connection for <form:input class="textbox-10 text-center" path="pformDto[${status.index}].purposeDesc1"   disabled="${command.viewMode eq 'Y' ? true : false }"/> purpose: Rs. <form:input class="textbox-10 text-center" path="pformDto[${status.index}].purposeRs1"   disabled="${command.viewMode eq 'Y' ? true : false }"/>.</td>
							</tr>
							<tr>
								<td colspan="7">Pro-rata connection for <form:input class="textbox-10 text-center" path="pformDto[${status.index}].purposeDesc2"  disabled="${command.viewMode eq 'Y' ? true : false }"/> purpose: Rs. <form:input class="textbox-10 text-center" path="pformDto[${status.index}].purposeRs2"   disabled="${command.viewMode eq 'Y' ? true : false }"/>.</td>
							</tr>
							<tr>
								<td colspan="7">Pro-rata connection for <form:input class="textbox-10 text-center" path="pformDto[${status.index}].purposeDesc3" value=""  disabled="${command.viewMode eq 'Y' ? true : false }"/> purpose: Rs. <form:input class="textbox-10 text-center" path="pformDto[${status.index}].purposeRs3"   disabled="${command.viewMode eq 'Y' ? true : false }"/>.</td>
							</tr>
							</c:if>
							<c:if test="${pfrom.conditionCode eq 'DCCN'}">
							<tr>
								<th  class="text-center vertical-align-middle">${status.count}</th>
								<td colspan="7">To clear outstanding dues for following given water connections <form:input class="textbox-10" path="pformDto[${status.index}].outstandingDues" value=""  disabled="${command.viewMode eq 'Y' ? true : false }"/></td>
								<td class="text-center vertical-align-middle"><form:checkbox  path="pformDto[${status.index}].condNo" value="DCCN" /></td>
							</tr>
							</c:if>
							<%-- <tr>
								<td colspan="7">
									<div class="col-sm-1 padding-right-0 padding-top-5 text-bold">1.</div>
									<div class="col-sm-4 padding-left-0">
										<form:input class="form-control" path="pformDto[${status.index}].outstandingDues" value=""/>
									</div>
									<div class="col-sm-1 padding-left-0">
										<form:checkbox  path="pformDto[${status.index}].condNo" value="TT1" />
									</div>
								</td>
							</tr> --%>
							<c:if test="${pfrom.conditionCode eq 'CHRG'}">
							<tr>
								<th rowspan="16" class="text-center vertical-align-middle">${status.count}</th>
								<td colspan="7">To make the following payment</td>
								<td rowspan="16" class="text-center vertical-align-middle"><form:checkbox  path="pformDto[${status.index}].condNo" value="CHRG" class="charge"/></td>
							</tr>
							<tr>
								<td colspan="5">
									<div class="col-sm-1 padding-right-0"><b>a.</b></div>
									Extra Sewerage Charges (E.S.C.): Rs.
								</td>
								<td colspan="2">
									<div class="col-sm-11 padding-left-0">
										<form:input class="form-control amountClass" path="pformDto[${status.index}].chargesSection1" disabled="${command.viewMode eq 'Y' ? true : false }"/>
										<form:hidden path="pformDto[${status.index}].chargesSectionChrg1" value="${command.getTaxIdMap().get('ESC')}"/>
									</div>
									<div class="col-sm-1 padding-left-0">
											<form:checkbox path="pformDto[${status.index}].chargeFlag1" id="chargeFlag1" value="Y" />
									</div>
								</td>
							</tr>
							<tr>
								<td colspan="5">
									<div class="col-sm-1 padding-right-0"><b>b.</b></div>
									Extra Water Charges (E.W.C.): Rs.
								</td>
								<td colspan="2">
									<div class="col-sm-11 padding-left-0">
										<form:input class="form-control amountClass" path="pformDto[${status.index}].chargesSection2" disabled="${command.viewMode eq 'Y' ? true : false }"/>
										<form:hidden path="pformDto[${status.index}].chargesSectionChrg2" value="${command.getTaxIdMap().get('EWC')}"/>
									</div>
									<div class="col-sm-1 padding-left-0">
							<form:checkbox path="pformDto[${status.index}].chargeFlag2" id="chargeFlag2" value="Y" />
									</div>
								</td>
							</tr>
							<tr>
								<td colspan="5">
									<div class="col-sm-1 padding-right-0"><b>c.</b></div>
									Pro-rata Charges: Rs.
								</td>
								<td colspan="2">
									<div class="col-sm-11 padding-left-0">
										<form:input class="form-control amountClass" path="pformDto[${status.index}].chargesSection3" disabled="${command.viewMode eq 'Y' ? true : false }"/>
										<form:hidden path="pformDto[${status.index}].chargesSectionChrg3" value="${command.getTaxIdMap().get('PRO')}"/>
									</div>
									<div class="col-sm-1 padding-left-0">
									<form:checkbox path="pformDto[${status.index}].chargeFlag3" id="chargeFlag3" value="Y" />
									</div>
								</td>
							</tr>
							<tr>
								<td colspan="5">
									<div class="col-sm-1 padding-right-0"><b>d.</b></div>
									Cost of making connection (with municipal material): Rs.
								</td>
								<td colspan="2">
									<div class="col-sm-11 padding-left-0">
										<form:input class="form-control amountClass" path="pformDto[${status.index}].chargesSection4" disabled="${command.viewMode eq 'Y' ? true : false }"/>
										<form:hidden path="pformDto[${status.index}].chargesSectionChrg4" value="${command.getTaxIdMap().get('MWC')}"/>
									</div>
									<div class="col-sm-1 padding-left-0">
								<form:checkbox path="pformDto[${status.index}].chargeFlag4" id="chargeFlag4" value="Y" />
									</div>
								</td>
							</tr>
							<tr>
								<td colspan="5">
									<div class="col-sm-1 padding-right-0"><b>e.</b></div>
									Cost of making connection (without municipal material): Rs.
								</td>
								<td colspan="2">
									<div class="col-sm-11 padding-left-0">
										<form:input class="form-control amountClass" path="pformDto[${status.index}].chargesSection5" disabled="${command.viewMode eq 'Y' ? true : false }"/>
										<form:hidden path="pformDto[${status.index}].chargesSectionChrg5" value="${command.getTaxIdMap().get('MWC')}"/>
									</div>
									<div class="col-sm-1 padding-left-0">
								<form:checkbox path="pformDto[${status.index}].chargeFlag5" id="chargeFlag5" value="Y" />
									</div>
								</td>
							</tr>
							<tr>
								<td colspan="5">
									<div class="col-sm-1 padding-right-0"><b>f.</b></div>
									Meter Testing charges: Rs.
								</td>
								<td colspan="2">
									<div class="col-sm-11 padding-left-0">
										<form:input class="form-control amountClass" path="pformDto[${status.index}].chargesSection6" disabled="${command.viewMode eq 'Y' ? true : false }"/>
										<form:hidden path="pformDto[${status.index}].chargesSectionChrg6" value="${command.getTaxIdMap().get('MTCAC')}"/>			
									</div>
									<div class="col-sm-1 padding-left-0">
								<form:checkbox path="pformDto[${status.index}].chargeFlag6" id="chargeFlag6" value="Y" />
									</div>
								</td>
							</tr>
							<tr>
								<td colspan="5">
									<div class="col-sm-1 padding-right-0"><b>g.</b></div>
									Meter hire charges: Rs.
								</td>
								<td colspan="2">
									<div class="col-sm-11 padding-left-0">
										<form:input class="form-control amountClass" path="pformDto[${status.index}].chargesSection7" disabled="${command.viewMode eq 'Y' ? true : false }"/>
										<form:hidden path="pformDto[${status.index}].chargesSectionChrg7" value="${command.getTaxIdMap().get('MMHCR')}"/>
										
									</div>
									<div class="col-sm-1 padding-left-0">
								<form:checkbox path="pformDto[${status.index}].chargeFlag7" id="chargeFlag7" value="Y" />
									</div>
								</td>
							</tr>
							<tr>
								<td colspan="5">
									<div class="col-sm-1 padding-right-0"><b>h.</b></div>
									Disconnection charges (for earlier existing / existing connections) : Rs.
								</td>
								<td colspan="2">
									<div class="col-sm-11 padding-left-0">
										<form:input class="form-control amountClass" path="pformDto[${status.index}].chargesSection8" disabled="${command.viewMode eq 'Y' ? true : false }"/>
										<form:hidden path="pformDto[${status.index}].chargesSectionChrg8" value="${command.getTaxIdMap().get('CCCAC')}"/>
									</div>
									<div class="col-sm-1 padding-left-0">
									<form:checkbox path="pformDto[${status.index}].chargeFlag8" id="chargeFlag8" value="Y" />
									</div>
								</td>
							</tr>
							<tr>
								<td colspan="5">
									<div class="col-sm-1 padding-right-0"><b>i.</b></div>
									Meter Fixing charges: Rs.
								</td>
								<td colspan="2">
									<div class="col-sm-11 padding-left-0">
										<form:input class="form-control amountClass" path="pformDto[${status.index}].chargesSection9" disabled="${command.viewMode eq 'Y' ? true : false }" />
										<form:hidden path="pformDto[${status.index}].chargesSectionChrg9" value="${command.getTaxIdMap().get('MFCNAC')}"/>
									</div>
									<div class="col-sm-1 padding-left-0">
								<form:checkbox path="pformDto[${status.index}].chargeFlag9" id="chargeFlag9" value="Y" />
									</div>
								</td>
							</tr>
							<tr>
								<td colspan="5">
									<div class="col-sm-1 padding-right-0"><b>j.</b></div>
									Misuse charges (for earlier existing / existing connections) : Rs.
								</td>
								<td colspan="2">
									<div class="col-sm-11 padding-left-0">
										<form:input class="form-control amountClass" path="pformDto[${status.index}].chargesSection10" disabled="${command.viewMode eq 'Y' ? true : false }"/>
										<form:hidden path="pformDto[${status.index}].chargesSectionChrg10" value="${command.getTaxIdMap().get('MUS')}"/>
									</div>
									<div class="col-sm-1 padding-left-0">
							<form:checkbox path="pformDto[${status.index}].chargeFlag10" id="chargeFlag10" value="Y" />
									</div>
								</td>
							</tr>
							<tr>
								<td colspan="5">
									<div class="col-sm-1 padding-right-0"><b>k.</b></div>
									Charges towards fraudulent use of municipal water: Rs.
								</td>
								<td colspan="2">
									<div class="col-sm-11 padding-left-0">
										<form:input class="form-control amountClass" path="pformDto[${status.index}].chargesSection11"  disabled="${command.viewMode eq 'Y' ? true : false }"/>
										<form:hidden path="pformDto[${status.index}].chargesSectionChrg11" value="${command.getTaxIdMap().get('FDC')}"/>
									</div>
									<div class="col-sm-1 padding-left-0">
							<form:checkbox path="pformDto[${status.index}].chargeFlag11" id="chargeFlag11" value="Y" />
									</div>
								</td>
							</tr>
							<tr>
								<td colspan="5">
									<div class="col-sm-1 padding-right-0"><b>l.</b></div>
									Damage charges as per W.C. Rule 8: Rs.
								</td>
								<td colspan="2">
									<div class="col-sm-11 padding-left-0">
										<form:input class="form-control amountClass" path="pformDto[${status.index}].chargesSection12" disabled="${command.viewMode eq 'Y' ? true : false }"/>
											<form:hidden path="pformDto[${status.index}].chargesSectionChrg12" value="${command.getTaxIdMap().get('RC/DC/AMR')}"/>
									</div>
									<div class="col-sm-1 padding-left-0">
									<form:checkbox path="pformDto[${status.index}].chargeFlag12" id="chargeFlag12" value="Y" />
									</div>
								</td>
							</tr>
							
							<tr>
								<td colspan="5">
									<div class="col-sm-1 padding-right-0 padding-top-5"><b>n.</b></div>
									<div class="col-sm-10 padding-left-0">
										<form:select  class="form-control" path="pformDto[${status.index}].chargesSectionLbl1" id="chargesSectionLbl1">
										<form:option value="0" selected="true">---Select---</form:option>
										<c:forEach var="tax" items="${command.taxList}">
										<form:option value="${tax.taxId}">${tax.taxDesc}</form:option>
										</c:forEach>
									</form:select>
									</div>
									<div class="col-sm-1 padding-left-0 padding-top-5">Rs.</div>
								</td>
								<td colspan="2">
									<div class="col-sm-11 padding-left-0">
										<form:input class="form-control amountClass" path="pformDto[${status.index}].chargesSectionEnterable1" disabled="${command.viewMode eq 'Y' ? true : false }"/>
									</div>
									<div class="col-sm-1 padding-left-0">
							<form:checkbox path="pformDto[${status.index}].chargeFlag14" id="chargeFlag14" value="Y" />
									</div>
								</td>
							</tr>
							<tr>
								<td colspan="5">
									<div class="col-sm-1 padding-right-0"><b>o.</b></div>
									<div class="col-sm-10 padding-left-0">
<form:select  class="form-control" path="pformDto[${status.index}].chargesSectionLbl2" id="chargesSectionLbl2">
										<form:option value="0" selected="true">---Select---</form:option>
											<c:forEach var="tax" items="${command.taxList}">
										<form:option value="${tax.taxId}">${tax.taxDesc}</form:option>
										</c:forEach>
									</form:select>									</div>
									<div class="col-sm-1 padding-left-0 padding-top-5">Rs.</div>
								</td>
								<td colspan="2">
									<div class="col-sm-11 padding-left-0">
										<form:input class="form-control amountClass" path="pformDto[${status.index}].chargesSectionEnterable2" disabled="${command.viewMode eq 'Y' ? true : false }"/>
									</div>
									<div class="col-sm-1 padding-left-0">
						<form:checkbox path="pformDto[${status.index}].chargeFlag15" id="chargeFlag15" value="Y" />
									</div>
								</td>
							</tr>
							<tr>
								<td colspan="5">
									<div class="col-sm-1 padding-right-0"><b>p.</b></div>
									<div class="col-sm-10 padding-left-0">
<form:select  class="form-control" path="pformDto[${status.index}].chargesSectionLbl3" id="chargesSectionLbl3">
										<form:option value="0" selected="true">---Select---</form:option>
										<c:forEach var="tax" items="${command.taxList}">
										<form:option value="${tax.taxId}">${tax.taxDesc}</form:option>
										</c:forEach>
									</form:select>									</div>
									<div class="col-sm-1 padding-left-0 padding-top-5">Rs.</div>
								</td>
								<td colspan="2">
									<div class="col-sm-11 padding-left-0">
										<form:input class="form-control amountClass" path="pformDto[${status.index}].chargesSectionEnterable3" disabled="${command.viewMode eq 'Y' ? true : false }" />
									</div>
									<div class="col-sm-1 padding-left-0">
						<form:checkbox path="pformDto[${status.index}].chargeFlag16" id="chargeFlag16" value="Y" />
									</div>
								</td>
							</tr>
							</c:if>
							<c:if test="${pfrom.conditionCode eq 'P5'}">
							<tr>
								<th class="text-center vertical-align-middle">${status.count}</th>
								<td colspan="7">To get design of terrace loop and downtakes approved from Municipal Engineers</td>
								<td class="text-center vertical-align-middle"><form:checkbox  path="pformDto[${status.index}].condNo" value="P5" /></td>
							</tr>
							</c:if>
							<c:if test="${pfrom.conditionCode eq 'P6'}">
							<tr>
								<th class="text-center vertical-align-middle">${status.count}</th>
								<td colspan="7">To submit certification of pipes and fittings laid in private limit as allowed vide this Permission Form (including meters, terrace loops, downtakes, uptakes, storages, hydro-pneumatic system, etc. as per case may be) on Certification Form (C Form) from Municipal Engineers.</td>
								<td class="text-center vertical-align-middle"><form:checkbox  path="pformDto[${status.index}].condNo" value="P6" /></td>
							</tr>
							</c:if>
							<c:if test="${pfrom.conditionCode eq 'P7'}">
							<tr>
								<th class="text-center vertical-align-middle">${status.count}</th>
								<td colspan="7">To submit self declration by the secretary stating therein that a. Any outstanding dues towards fees/ charges/ deposits, etc if any found at later stage shall be paid to the M.C.G.M. within stipulated period, failing which applicant is aware that water connection is liable for water connection. b. M.C.G.M. will not be responsible for unequal distribution of Municipal water supply amongst occupiers. c. If any suit arises for any reason, M.C.G.M. will not be a party to the same.</td>
								<td class="text-center vertical-align-middle"><form:checkbox  path="pformDto[${status.index}].condNo" value="P7" /></td>
							</tr>
							</c:if>
							<c:if test="${pfrom.conditionCode eq 'P8'}">
							<tr>
								<th class="text-center vertical-align-middle">${status.count}</th>
								<td colspan="7">To provide electric pump in duplicate with stand by arrangement in sound proof cabin with adequate size of pump suction and delivery line with auto panel system.</td>
								<td class="text-center vertical-align-middle"><form:checkbox  path="pformDto[${status.index}].condNo" value="P8" /></td>
							</tr>
							</c:if>
							<c:if test="${pfrom.conditionCode eq 'P9'}">
							<tr>
								<th class="text-center vertical-align-middle">${status.count}</th>
								<td colspan="7">To submit Tax clearance Certificate/ Receipt for payment of latest tax bill issued by M.C.G.M. (This condition is not required if water connection is to be released within 6 months from date of Occupation Certificate).</td>
								<td class="text-center vertical-align-middle"><form:checkbox  path="pformDto[${status.index}].condNo" value="P9" /></td>
							</tr>
							</c:if>
							<c:if test="${pfrom.conditionCode eq 'P10'}">
							<tr>
								<th class="text-center vertical-align-middle">${status.count}</th>
								<td colspan="7">To submit Road Opening Permission before availing water connection.</td>
								<td class="text-center vertical-align-middle"><form:checkbox  path="pformDto[${status.index}].condNo" value="P10" /></td>
							</tr>
							</c:if>
							<c:if test="${pfrom.conditionCode eq 'P11'}">
							<tr>
								<th class="text-center vertical-align-middle">${status.count}</th>
								<td colspan="7">To comply all the conditions incorporated in H.E. N.O.C. issued by E.E.W.W.(P.& R.)/Remarks by the consultant appointed by the developer.</td>
								<td class="text-center vertical-align-middle"><form:checkbox  path="pformDto[${status.index}].condNo" value="P11" /></td>
							</tr>
							</c:if>
							<c:if test="${pfrom.conditionCode eq 'P12'}">
							<tr>
								<th class="text-center vertical-align-middle">${status.count}</th>
								<td colspan="7">To submit revised H.E. N.O.C./Revised remarks by the consultant appointed by the developer and comply all the conditions incorporated therein.</td>
								<td class="text-center vertical-align-middle"><form:checkbox  path="pformDto[${status.index}].condNo" value="P12" /></td>
							</tr>
							</c:if>
							<c:if test="${pfrom.conditionCode eq 'P13'}">
							<tr>
								<th class="text-center vertical-align-middle">${status.count}</th>
								<td colspan="7">To submit remarks from E.E.W.W.(P.& R.) about laying water main in D.P. Road and get the work certified before availing water connection.</td>
								<td class="text-center vertical-align-middle"><form:checkbox  path="pformDto[${status.index}].condNo" value="P13" /></td>
							</tr>
							</c:if>
							<c:if test="${pfrom.conditionCode eq 'P14'}">
							<tr>
								<th class="text-center vertical-align-middle">${status.count}</th>
								<td colspan="7">To get the work of laying of I.W.M. and necessary cross connections certified from Competent Authority.</td>
								<td class="text-center vertical-align-middle"><form:checkbox  path="pformDto[${status.index}].condNo" value="P14" /></td>
							</tr>
							</c:if>
							<c:if test="${pfrom.conditionCode eq 'P15'}">
							<tr>
								<th class="text-center vertical-align-middle">${status.count}</th>
								<td colspan="7">The water connection is designed with prevailing parameters of supply hours, water main pressures, etc. If these parameters change within 6 months from the date of issue of P form and if water connection is not released then water connection shall be redesigned with the then parameters.</td>
								<td class="text-center vertical-align-middle"><form:checkbox  path="pformDto[${status.index}].condNo" value="P15" /></td>
							</tr>
							</c:if>
							<c:if test="${pfrom.conditionCode eq 'P16'}">
							<tr>
								<th class="text-center vertical-align-middle">${status.count}</th>
								<td colspan="7">To obtain drainage certification on C-form from A.E.(Maint) / A.E.(Env) of the ward.</td>
								<td class="text-center vertical-align-middle"><form:checkbox  path="pformDto[${status.index}].condNo" value="P16" /></td>
							</tr>
							</c:if>
							<c:if test="${pfrom.conditionCode eq 'P17'}">
							<tr>
								<th class="text-center vertical-align-middle">${status.count}</th>
								<td colspan="7">This water connection will be allowed without prejudice to any action in future by the Authority as per prevailing rules.</td>
								<td class="text-center vertical-align-middle"><form:checkbox  path="pformDto[${status.index}].condNo" value="P17" /></td>
							</tr>
							</c:if>
							<c:if test="${pfrom.conditionCode eq 'P18'}">
							<tr>
								<th class="text-center vertical-align-middle">${status.count}</th>
								<td colspan="7">To not to allow non-Municipal water in domestic compartment.</td>
								<td class="text-center vertical-align-middle"><form:checkbox  path="pformDto[${status.index}].condNo" value="P18" /></td>
							</tr>
							</c:if>
							<c:if test="${pfrom.conditionCode eq 'P19'}">
							<tr>
								<th class="text-center vertical-align-middle">${status.count}</th>
								<td colspan="7">To use borewell / ringwell / well/ non-potable tanker water for flushing purpose only and to mark pipes and fittings in red colour. (Prior permission from P.C.O. to be obtained for any type of well is necessary.)</td>
								<td class="text-center vertical-align-middle"><form:checkbox  path="pformDto[${status.index}].condNo" value="P19" /></td>
							</tr>
							</c:if>
							<c:if test="${pfrom.conditionCode eq 'P20'}">
							<tr>
								<th class="text-center vertical-align-middle">${status.count}</th>
								<td colspan="7">The connection holder shall keep surrounding of the tank in hygienic condition and display a notice board as Water in underground tank is for potable purpose. Citizens are requested to take proper care and keep surrounding area in clean and neat condition.</td>
								<td class="text-center vertical-align-middle"><form:checkbox  path="pformDto[${status.index}].condNo" value="P20" /></td>
							</tr>
							</c:if>
							<c:if test="${pfrom.conditionCode eq 'P21'}">
							<tr>
								<th class="text-center vertical-align-middle">${status.count}</th>
								<td colspan="7">To comply and observe all usual terms and conditions.</td>
								<td class="text-center vertical-align-middle"><form:checkbox  path="pformDto[${status.index}].condNo" value="P21" /></td>
							</tr>
							</c:if>
							<c:if test="${pfrom.conditionCode eq 'EPF'}">
							<tr>
								<th class="text-center vertical-align-middle">${status.count}</th>
								<td colspan="7">Earlier P form issued under even number on <form:input class="textbox-10 text-center" path="pformDto[${status.index}].earlierFormIssued" value=""  disabled="${command.viewMode eq 'Y' ? true : false }"/> shall stands cancelled.</td>
								<td class="text-center vertical-align-middle"><form:checkbox  path="pformDto[${status.index}].condNo" value="EPF" /></td>
							</tr>
							</c:if>
							<c:if test="${pfrom.conditionCode eq 'ENT1'}">
							<tr>
								<th class="text-center vertical-align-middle">${status.count}</th>
								<td colspan="7">The Earlier P Form No. <form:input class="textbox-10 text-center hasNumber" path="pformDto[${status.index}].earlierPformNo"   disabled="${command.viewMode eq 'Y' ? true : false }"/> dated <form:input class="textbox-10 text-center earlierPform" path="pformDto[${status.index}].earlierPformDate"  disabled="${command.viewMode eq 'Y' ? true : false }"/>shall be treated as cancelled.</td>
								<td class="text-center vertical-align-middle"><form:checkbox  path="pformDto[${status.index}].condNo" value="ENT1" /></td>
							</tr>
							</c:if>
							<c:if test="${pfrom.conditionCode eq 'ENT2'}">
							<tr>
								<th class="text-center vertical-align-middle">${status.count}</th>
								<td colspan="7"><form:input path="pformDto[${status.index}].conditionLabel2" class="form-control text-center" type="text" value=""  disabled="${command.viewMode eq 'Y' ? true : false }"/></td>
								<td class="text-center vertical-align-middle"><form:checkbox  path="pformDto[${status.index}].condNo" value="ENT2" /></td>
							</tr>
							</c:if>
							<c:if test="${pfrom.conditionCode eq 'ENT3'}">
							<tr>
								<th class="text-center vertical-align-middle">${status.count}</th>
								<td colspan="7"><form:input path="pformDto[${status.index}].conditionLabel3" class="form-control text-center" type="text" value=""  disabled="${command.viewMode eq 'Y' ? true : false }"/></td>
								<td class="text-center vertical-align-middle"><form:checkbox  path="pformDto[${status.index}].condNo" value="ENT3" /></td>
							</tr>
							</c:if>
							<c:if test="${pfrom.conditionCode eq 'ENT4'}">
							<tr>
								<th class="text-center vertical-align-middle">${status.count}</th>
								<td colspan="7"><form:input path="pformDto[${status.index}].conditionLabel4" class="form-control text-center" type="text" value=""  disabled="${command.viewMode eq 'Y' ? true : false }"/></td>
								<td class="text-center vertical-align-middle"><form:checkbox  path="pformDto[${status.index}].condNo" value="ENT4" /></td>
							</tr>
							</c:if>
							<c:if test="${pfrom.conditionCode eq 'ENT5'}">
							<tr>
								<th class="text-center vertical-align-middle">${status.count}</th>
								<td colspan="7"><form:input path="pformDto[${status.index}].conditionLabel5" class="form-control text-center" type="text" value=""  disabled="${command.viewMode eq 'Y' ? true : false }"/></td>
								<td class="text-center vertical-align-middle"><form:checkbox  path="pformDto[${status.index}].condNo" value="ENT5" /></td>
							</tr>
							</c:if>
							<c:if test="${pfrom.conditionCode eq 'ENT6'}">
							<tr>
								<th class="text-center vertical-align-middle">${status.count}</th>
								<td colspan="7"><form:input path="pformDto[${status.index}].conditionLabel6" class="form-control text-center" type="text" value=""  disabled="${command.viewMode eq 'Y' ? true : false }"/></td>
								<td class="text-center vertical-align-middle"><form:checkbox  path="pformDto[${status.index}].condNo" value="ENT6" /></td>
							</tr>
							</c:if>
							<c:if test="${pfrom.conditionCode eq 'ADC1'}">
					<tr>
						<th class="text-center  vertical-align-middle">${status.count}</th>
						<td colspan="7"><form:input class="form-control" path="pformDto[${status.index}].addCondition" disabled="${desgn ne 'AEWW' ? true : false }"/></td>
						<td class="text-center  vertical-align-middle"><form:checkbox path="pformDto[${status.index}].condNo" value="ADC1" /></td>
					</tr>
				</c:if>
					<c:if test="${pfrom.conditionCode eq 'ADC2'}">
					<tr>
						<th class="text-center  vertical-align-middle">${status.count}</th>
						<td colspan="7"><form:input class="form-control" path="pformDto[${status.index}].addCondition" disabled="${desgn ne 'AEWW' ? true : false }"/></td>
						<td class="text-center  vertical-align-middle"><form:checkbox path="pformDto[${status.index}].condNo" value="ADC2" /></td>
					</tr>
				</c:if>
					<c:if test="${pfrom.conditionCode eq 'ADC3'}">
					<tr>
						<th class="text-center  vertical-align-middle">${status.count}</th>
						<td colspan="7"><form:input class="form-control" path="pformDto[${status.index}].addCondition" disabled="${desgn ne 'AEWW' ? true : false }"/></td>
						<td class="text-center  vertical-align-middle"><form:checkbox path="pformDto[${status.index}].condNo" value="ADC3" /></td>
					</tr>
				</c:if>
					<c:if test="${pfrom.conditionCode eq 'ADC4'}">
					<tr>
						<th class="text-center  vertical-align-middle">${status.count}</th>
						<td colspan="7"><form:input class="form-control" path="pformDto[${status.index}].addCondition" disabled="${desgn ne 'AEWW' ? true : false }"/></td>
						<td class="text-center  vertical-align-middle"><form:checkbox path="pformDto[${status.index}].condNo" value="ADC4" /></td>
					</tr>
				</c:if>
							</c:forEach>
						</tbody>
					</table>
				</div>
				</div>
			