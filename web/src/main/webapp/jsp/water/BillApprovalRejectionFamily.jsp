<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>


	<c:set var="countNo" value="${countNo+1}" scope="request"></c:set>
  	<c:forEach var="node" items="${node}" varStatus="status">
  	
  
  	
  	<c:set var="bill" value="${command.getFamilyBill().get(node.csIdn)}"></c:set>
  	<c:if test="${bill eq null}">
  	<c:set var="countNo" value="${countNo-1}" scope="request"></c:set>
  	</c:if>
  	
  	<c:if test="${bill ne null}">
  	
				 <table id="main-table" class="table text-left table-striped table-bordered margin-bottom-10">
                      <tbody>
                        <tr>
                        <th>CCN No.</th>
                        <th>Bill No.</th>
                        <th>Meter Status</th>
						<th>Gap</th>
						<th>Meter Reading</th>
						<th>Consumption</th>
						<th>Water Charge</th>
						</tr>
                        <tr>
                         <td><span>${bill.csCcn}(${bill.csCcnStatus})</span>
                        
                         </td>
                           <td> <span>${bill.billNo}</span></td>
                            <td><form:input id="" path="" value="${bill.meterStatus}" class="form-control" readonly="true"/></td>
							<td><form:input id="" path="" value="${bill.cpdGap}" class="form-control" readonly="true"/></td>
							<td>
							<fmt:formatNumber type="number" value="${bill.cmrLstRdg}" groupingUsed="false" maxFractionDigits="0" minFractionDigits="0" var="currentReading"/>	
							<form:input id="" path="" value="${currentReading}" class="form-control" readonly="true"/>
							</td>
							<td>
							<fmt:formatNumber type="number" value="${bill.calculatedConsumption}" groupingUsed="false" maxFractionDigits="0" minFractionDigits="0" var="consumption"/>
							<form:input id="" path="" value="${consumption}" class="form-control" readonly="true"/>
							</td>
							<td>
							<fmt:formatNumber type="number" value="${bill.waterCharges}" groupingUsed="false" maxFractionDigits="0" minFractionDigits="0" var="WC"/>
							<form:input id="" path="" value="${WC}"  class="form-control" readonly="true"/>
							</td>
						</tr>
						
						
						
						</tbody>
                    </table>
                    </c:if>
                	<c:set value="${node.parentList}" var="node" scope="request"/>	
							<jsp:include page="BillApprovalRejectionFamily.jsp"></jsp:include>
							
				</c:forEach>    