<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
 <script type="text/javascript">
	$(document).ready(function() {
	$('.fancybox').fancybox();
	});
	
	function printContent(el){
		var restorepage = document.body.innerHTML;
		var printcontent = document.getElementById(el).innerHTML;
		document.body.innerHTML = printcontent;
		window.print();
		document.body.innerHTML = restorepage;
	}
</script> 
 
    <div class="animated slideInDown"> 
      <!-- Your awesome content goes here -->
            
      <div class="widget" id="receipt">
       <div class="widget-content padding">
      <div class="text-center margin-top-20">
            <button onclick="printContent('receipt')" class="btn btn-primary hidden-print"><i class="icon-print-2"></i> Print</button>
             <button type="button" class="btn btn-danger hidden-print" onclick="window.location.href='WaterBillPrinting.html'">Back</button>
      
      </div>
     <c:forEach items="${command.billMasPrint}" var="billMasMap" varStatus="statusPayment"> 
		<c:set var="billMas" value="${billMasMap.value}"></c:set>
          <div class="row">
            <div class="col-xs-3 margin-bottom-10"><img src="assets/img/bihar-logo.png"></div>
            <div class="col-xs-6 text-center">
              <h4 class="margin-bottom-0">${command.orgName}</h4>
              <p>Water Bill</p>
               <p><strong>GST NO :</strong> ${userSession.organisation.orgGstNo}</p>
            </div>
            <div class="col-xs-3 text-right margin-bottom-10"> <img src="assets/img/bihar-logo.png"> </div>
          </div>
          <div class="table-responsive">
            <table class="table table-bordered table-condensed">
              <tr>
                <th><spring:message code="water.nodues.connectionNo"/></th>
                <td>${billMas.waterMas.csCcn}</td>
                <th><spring:message code="water.consumertype"/></th>
                <td>${billMas.connectionCategory}</td>
              </tr>
              <tr>
                <th><spring:message code="water.nonMeterBillprint.ConnectionSize"/></th>
                <td>${billMas.conSize}</td>
                <th><spring:message code="MeterReadingDTO.tariff1"/></th>
                <td>${billMas.tarriffCategory}</td>
              </tr>
              <tr>
                <th><spring:message code="water.propertydetails.prtyNo"/></th>
                <td>${billMas.waterMas.propertyNo}</td>
                <th><spring:message code="water.meterBillPrint.ConnectionLocation"/>Connection Location</th>
                <td colspan="3">${billMas.waterMas.csLanear}</td>
                
              <%--   <th>Flat Number</th>
                <td>${billMas.waterMas.csFlatno}</td> --%>
              </tr>
              <tr>
                <th><spring:message code="water.Name"/>Name</th>
                <td colspan="3">${billMas.waterMas.csName}&nbsp;${billMas.waterMas.csMname}&nbsp;${billMas.waterMas.csLname}</td>
              </tr>
              <tr>
                <th><spring:message code="water.plumberLicense.address"/></th>
                <td colspan="3">${billMas.waterMas.csFlatno}&nbsp; ${billMas.waterMas.csBldplt} &nbsp;${billMas.waterMas.csAdd} &nbsp;${billMas.waterMas.csLanear} &nbsp;${billMas.waterMas.csRdcross}</td>
              </tr>
              <tr>
                <th><spring:message code="water.billingaddress"/></th>
                <td colspan="3">${billMas.waterMas.csBadd}&nbsp; ${billMas.waterMas.csBbldplt} &nbsp;${billMas.waterMas.csBlanear} &nbsp;${billMas.waterMas.csBrdcross}</td>
              </tr>
              <tr>
                <th><spring:message code="water.meterReadingViewDetails.BillNo."/></th>
                <td>${billMas.bmNo}</td>
                <th><spring:message code="water.waterBillGeneration.BillDate"/></th>
                <td>
                <fmt:formatDate pattern="dd/MM/yyyy" value="${billMas.bmBilldt}" var="billDate" />
                 ${billDate}
                </td>
              </tr>
              <tr>
                <th><spring:message code="water.nonMeterBillprint.BillPeriodFromDate"/></th>
                <td><fmt:formatDate pattern="dd/MM/yyyy" value="${billMas.bmFromdt}" var="fromDate" />
                ${fromDate}
                </td>
                 <th><spring:message code="water.nonMeterBillprint.BillPeriodToDate"/></th>
                <td><fmt:formatDate pattern="dd/MM/yyyy" value="${billMas.bmTodt}" var="toDate" />
                ${toDate}
                </td>
              </tr>
            </table>
          </div>
          
          <div class="table-responsive">
            <table class="table table-bordered table-condensed">
            
              <tr>
                <th><spring:message code="water.waterBillGeneration.TaxDescription"/></th>
                <th><spring:message code="water.nonMeterBillprint.ArrearsAmount"/></th>
                <th><p class="text-right"><spring:message code="water.nonMeterBillprint.TaxAmount"/></p></th>
                <th><p class="text-right"><spring:message code="water.nonMeterBillprint.Total"/></p></th>
              </tr>
               <c:forEach items="${billMas.tbWtBillDet}" var="billDet" varStatus="detStatus"> 
              <tr>
                <td>${billDet.taxDesc}</td>
                <td><p class="text-right">${billDet.bdPrvBalArramt}</p></td>
                <td><p class="text-right">${billDet.bdCurTaxamt}</p></td>
                <td><p class="text-right">${billDet.total}</p></td>
              </tr>
               </c:forEach>
              <tr>
                <td><p class="text-right">Total</p></td>
                <td><p class="text-right">${billMas.arrearsTotal}</p></td>
                <td><p class="text-right">${billMas.taxtotal}</p></td>
                <td><p class="text-right">${billMas.grandTotal}</p></td>
              </tr>
              <tr>
                <th colspan="3"><p class="text-right"><spring:message code="water.waterBillGeneration.AdjustmentEntry"/></p></th>
                <td><p class="text-right">0.00</p></td>
              </tr>
              <tr>
                <th colspan="3"><p class="text-right"><spring:message code="water.waterBillGeneration.AdjustedAmount"/></p></th>
                <td><p class="text-right">${billMas.excessAmount}</p></td>
              </tr>
              <tr>
                <th colspan="3"><p class="text-right"><spring:message code="water.waterBillGeneration.BalanceExcessAmount"/></p></th>
                <td><p class="text-right">${billMas.balanceExcessAmount}</p></td>
              </tr>
              <tr>
                <th colspan="3"><p class="text-right"><spring:message code="water.waterBillGeneration.RebateAmount" /></p></th>
                <td><p class="text-right">${billMas.rebateAmount}</p></td>
              </tr>
              <tr>
                <th colspan="3"><p class="text-right">Total Payable Amount</p></th>
                <td><p class="text-right">${billMas.bmTotalOutstanding}</p></td>
              </tr>
              <tr>
                <td colspan="2">Rupees(In Words): ${billMas.amountInwords}</td>
                <td colspan="2"><fmt:formatDate pattern="dd/MM/yyyy" value="${billMas.bmDuedate}" var="dueDate" />
                Bill Due Date:  ${dueDate}
                </td>
              </tr>
            
            </table>
          </div>
          ${billMas.bmRemarks}
          <div class="row">
          	<div class="col-xs-6">
                <div class="barcode"></div>
            </div>
            <div class="col-xs-3 col-xs-push-3 text-center">
            <br>
            <br>
             <br>
              <p>Authorized Signatory</p>
            </div>
          </div>
      
        <div class="pagebreak"></div>
        </c:forEach>
          </div>
      </div>
      </div>
      