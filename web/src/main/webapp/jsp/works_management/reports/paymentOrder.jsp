<!-- Start JSP Necessary Tags -->
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/mainet/file-upload.js"></script>
<link href="assets/libs/bootstrap/css/bootstrap.min.css" rel="stylesheet" type="text/css" />
<link href="assets/libs/font-awesome/css/font-awesome.min.css" rel="stylesheet" />
<link href="assets/css/style.css" rel="stylesheet" type="text/css" />
<script src="js/mainet/ui/jquery-1.10.2.min.js"></script>
<script type="text/javascript" src="assets/libs/excel-export/excel-export.js"></script>

<style>

@media print {
html,body{width:100% !important;}
.widget{width:100% !important;}
#wrapper.enlarged .left.side-menu{display:none!important;}
#wrapper.enlarged .topbar .topbar-left{display:none!important;}
.tothetop,.footer-links{display:none!important;}
.print-before{page-break-before: always;}
h4 { 
    page-break-before: always;
  }



}
</style>

<script>

	$(window)
			.load(
					function() {
						$(".table-pagination, .remove-btn, .paging-nav, tfoot")
								.remove();
						$(".table thead tr th")
								.removeClass(
										"tablesorter-headerDesc tablesorter-headerAsc tablesorter-header");
						$(".table tr").removeAttr("style");
					});
</script>
<script type="text/javascript"
	src="js/works_management/workMbApproval.js"></script>
<%
    response.setContentType("text/html; charset=utf-8");
%>
 <c:set var="now" value="<%=new java.util.Date()%>" />
<!-- <div class="content-page"> -->
   <!--  <ol class="breadcrumb">
      <li><a href="#"><i class="fa fa-home"></i></a></li>
      <li>PAYMENT ORDER</li>
    </ol> -->
    <!-- Start Content here -->
    <div class="content">
      <div class="widget">
        <div class="widget-header">
          <h2>Form 27 Running Account Bill C.</h2>
        </div>
        <div class="widget-content padding">
          <form action="" method="get" class="form-horizontal">
            <div id="receipt">
			
             <div class="col-xs-12  text-center">
                  <h3 class="text-extra-large  margin-bottom-0 margin-top-0"><strong>${userSession.getCurrent().organisation.ONlsOrgname}</strong></h3>
                  <h3 class="text-large margin-bottom-0 margin-top-0 text-bold">Form 27 Running Account Bill C.</h3></div>
                  <div class="col-sm-8"><p><strong>Cash Book Voucher No.:</strong>__	</p></div>
				  <div class="col-sm-4"><p><strong>Date:</strong>${command.raBillDateStr}</p></div>
                <div class="col-sm-12">
				<p><strong>Name of work : </strong> ${command.definitionDto.workName}  </p>
				</div>
				<div class="col-sm-12">
				<p><strong>Name of the Contractor or Supplier  : </strong>${command.tenderWorkDto.vendorName} </p>
				</div>
				<div class="col-sm-12">
				<p><strong>Purpose of supply  :</strong> ____</p>
				</div>
				<div class="col-sm-12">
				<p><strong>Serial No. of this bill : </strong> ${command.workBillNumber}</p>
				</div>
				<div class="col-sm-12">
				<p><strong>No. and date of this last bill for his work : </strong> ${command.previousRaBillDto.raBillno} ,  ${command.previousRaBillDto.raDate}</p>
				</div>
				<div class="col-sm-12">
				<p><strong>No. & Date of this work order : </strong> ${command.workOrder.workOrderNo} ,  ${command.workOrder.workOrderDate}</p>
				</div>
				<div class="col-sm-8"><p><strong>Reference to agreement : </strong>${command.workOrder.contractMastDTO.contNo}</p></div>
				  <div class="col-sm-4"><p><strong>Date of commencement :</strong>${command.definitionDto.startDateDesc} </p></div>
				 <div class="col-sm-12">
				<p><strong>Date of Complition : </strong> <%-- as per Agreement ${command.contractToDate} as per actual_______ --%></p>
				</div> 
              <div class="clearfix padding-10"></div>
            <div class="container ">
            
              <table class="table table-bordered">
              
                  <tbody>               
 
                <tr>
                  <th rowspan="2">Unit</th>
                  <th rowspan="2"> Quanitity executed  up-to-date per M B. </th>
                  <th rowspan="2">Item of work  under subhead's & sub-work's of Estimate</th>
                  <th rowspan="2">Rate Rs.  P.</th>
                  <th colspan="2">Amount	</th>
                  <th rowspan="2">Remark</th>
				</tr> 
				<tr>
				<th>Up-to-date Rs.  Ps.</th>
                  <th>Since previous bill (Total) for each sub-head Rs.  Ps. </th>
				</tr> 
				<tr>
                  <th>1</th>
                  <th>2</th>
                  <th>3</th>
                  <th>4</th>
                  <th>5</th>
                  <th>6</th>
				  <th>7</th>
				</tr> 
              <c:forEach items="${command.measureMentBookList}"
										var="workMBList" varStatus="status">
                <tr>
                  <td>${workMBList.sorIteamUnitDesc}</td>
                  <td align="right">${workMBList.workEstimQuantity}</td>
                  <td>${workMBList.sorDDescription}</td>
                  <td align="right">${workMBList.actualRate}</td>
                  <td align="right">${workMBList.workActualAmt}</td>
                  <td align="right">${workMBList.totalSubHeadAmount}</td>
                  <td>${workMBList.remark}</td>
                  </tr>
                </c:forEach>
                
				<tr>
                  <td colspan="7">1. The work full name of the as given in  the estimate should be entered here except in   the cash of bill for stock materials	</td>
				</tr>
				<tr>
                  <td colspan="7">2. The purpose of applicable to the case should be filled in and the rest recoded out.	</td>
				</tr>
				<tr>
                  <td colspan="7">3. If the oplay on the work is recorded by sub-head the total for each sub-head should be shown in column 6 and againstthe total theres	should be on entry in column 6 also in on   other case should and entirse be made in column 6.</td>
				</tr>
				
				<tr>
                  <td>&nbsp;</td>
                  <td colspan="2" class="text-right">Total</td>
                  <td class="text-right">${command.totalRaAmount}</td>
                  <td>&nbsp;</td>
                  <td>&nbsp;</td>
                  <td>&nbsp;</td>
				 </tr>
				 <tr>
                  <td>&nbsp;</td>
					<c:forEach items="${command.getLevelData('VTY')}" var="payType">
						<c:if
							test="${payType.lookUpCode eq 'PER' && payType.lookUpId eq command.tenderWorkDto.tenderType}">
							
							<td colspan="2" class="text-right">Tender percentage  ${command.tenderWorkDto.tenderValue}% </td>
						</c:if>
						<c:if
							test="${payType.lookUpCode eq 'AMT' && payType.lookUpId eq command.tenderWorkDto.tenderType}">
							<td colspan="2" class="text-right">Tender Amount</td>
						</c:if>
					</c:forEach>

				  <td align="right">${command.tenderWorkDto.tenderAmount}</td>
                  <td>&nbsp;</td>
                  <td>&nbsp;</td>
                  <td>&nbsp;</td>
				 </tr>
				  <tr>
                  <td>&nbsp;</td>
                  <td colspan="2" class="text-right">G. Total</td>
                  <td align="right">${command.tenderAmount}</td>
                  <td>&nbsp;</td>
                  <td>&nbsp;</td>
                  <td>&nbsp;</td>
				 </tr>
                  
				 <c:forEach items="${command.raBillDto.raBillTaxDetails}"
										var="taxDetails" varStatus="status">
					<tr>
					<td>&nbsp;</td>
					<td colspan="2" class="text-right">${taxDetails.taxDesc}  
					
					<c:if test="${taxDetails.raTaxPercent ne null}">
					${taxDetails.raTaxPercent}% 
					</c:if>
					
					
					</td>
					<td align="right">${taxDetails.raTaxValue}</td>
					<td>&nbsp;</td>
					<td>&nbsp;</td>
					<td>&nbsp;</td>
					</tr>
				</c:forEach>
					
					<tr>
					<td>&nbsp;</td>
					<td colspan="2" class="text-right">Net Value Rs.</td>
					<td align="right">${command.raBillDto.totalTaxAmount}</td>
					<td>&nbsp;</td>
					<td>&nbsp;</td>
					<td>&nbsp;</td>
					</tr>
					
				 <tr>
                  <th colspan="4">Total value of work done or supplies made to date  (A)</th>
                  <th colspan="3" class="text-right">${command.totalRaAmount}</th>
                 </tr>
				 <tr>
                  <th colspan="4">Deduct value of work or supplies shown on previous bill</th>
                  <th colspan="3" class="text-right"> ${command.previousRaBillDto.raTaxAmt}</th>
                 </tr>
				<tr>
                  <th colspan="4">Net value of work or supplies since previous bill (F)</th>
                  <th colspan="3" class="text-right"> ${command.previousRaBillDto.raBillAmt}</th>
                 </tr>
				 <tr>
                  <th colspan="4">Figure (F) in words Rs. :</th>
                  <th colspan="3">${command.previousRaBillDto.raBillAmtStr}</th>
                 </tr>
                </tbody>
              </table>
             
           </div>
           
		   <h4></h4>
		   
		  <div class="col-xs-12 col-sm-12  text-center">
                  <h3 class="text-large margin-bottom-0 margin-top-30 text-bold" >II-CERTIFICATE AND SIGNATURE</h3>
		   <div class="col-xs-12 col-sm-12">
            <p>The measurement were made by Mr 
            
             <c:forEach items="${command.measureMentBookMastDtosList}"
										var="workMBList" varStatus="status">
                <strong>${workMBList.workAssigneeName}</strong>
                </c:forEach>
            
            on dated
            
             <c:forEach items="${command.measureMentBookMastDtosList}"
										var="workMBList" varStatus="status">
                <strong>${workMBList.mbTakenDate}</strong>
                </c:forEach>
            
            and are recorded on page Nos
            
             <c:forEach items="${command.measureMentBookMastDtosList}"
										var="workMBList" varStatus="status">
                <strong>${workMBList.pageNo}</strong>
                </c:forEach>
            
            Of Measurement Book No
            
             <c:forEach items="${command.measureMentBookMastDtosList}"
										var="workMBList" varStatus="status">
                <strong>${workMBList.workMbNo}</strong>
                </c:forEach>
            
            No.advance payment has been made previously and not proposed in this bill.	</p></div>
			
			<div class="col-xs-12 col-sm-8 ">
            <p>&nbsp;</p>
			 <p>&nbsp;</p>
			<p class="text-center"><strong>Dated signature of Officer  <br>  preparing the bill</strong></p>
			</div>
			<div class="col-xs-12 col-sm-4 text-right">
            <p>&nbsp;</p>
			<p>&nbsp;</p>
			<p><strong>(Rank) Sub Divisional Officer		<br>.......... Sub Division	</strong></p>
			</div>
			
			<div class="col-xs-12 col-sm-4 text-left">
            <p class="margin-top-10"><strong>thumb impression of	</strong></p>
			<p class="margin-top-10"><strong>Dated signature of 	</strong>____</p>
			<p class="margin-top-10"><strong>Contractor	</strong></p>
			</div>
			
			<div class="col-xs-12 col-sm-8 text-right">
            <p>&nbsp;</p>
			 <p>&nbsp;</p>
			<p><strong>.............Division	<br>	 Rank	</strong></p>
			</div>
			<div class="clear"></div>
			<div class="col-xs-12 col-sm-8">
            <p>&nbsp;</p>
			 <p>&nbsp;</p>
			<p class="text-center"><strong>Dated signature of Officer  <br> authorising payment</strong></p>
			</div>
			
			<div class="col-xs-12 col-sm-12">
            <p>The signature is necessary only when the officer who prepares the bill is not the officer who authorised the		payment in such a case two signatures are essential</p></div>
			
			 <h4></h4>
			<div class="col-xs-12 col-sm-12  text-center" >
                  <h3 class="text-large margin-bottom-0 margin-top-30 text-bold">III-MEMORANDUM OF PAYMENTS</h3></div>
				  
			 <div class="clearfix padding-10"></div>
			  <div class="container">
				<table class="table table-bordered text-left" >
              
                <tbody> 
					<tr>
					<td>&nbsp;</td>
					
					<td colspan="3"> 1. Total value of work done as per account 1, Co. 5 entry (A)	</td>
					<th>RS.</th>
					<th>Ps.</th>
					</tr>
					
					<tr>
					<td>&nbsp;</td>
					<td>2. Deduct amount with held.	</td>
					<th>Rs.    P</th>
					<th>2</th>
					<td>&nbsp;</td>
					<td>&nbsp;</td>
					
					</tr>
					<tr>
					<th>In Figures For works Abstract</th>
					<td>(a) From previous bills as per last running	Account bills</td>
					<td>&nbsp;</td>
					<td>&nbsp;</td>
					<td>&nbsp;</td>
					<td>&nbsp;</td>
					
					</tr>
					<tr>
					<th rowspan="5">Rs.            Ps.</th>
					<td>(b) From this bill</td>
					<td>&nbsp;</td>
					<td>&nbsp;</td>
					<td>&nbsp;</td>
					<td>&nbsp;</td>
					</tr>
					<tr>
					
					<td colspan="3"> 3. Balance I.e.'up to date' payment. (item 1-2)		</td>
					<td>&nbsp;</td>
					<td>&nbsp;</td>
					</tr>
					
					<tr>
					
					<td colspan="3"> 4. Total amount of payments already made as per entry(K) of last			
Running Account Bill No.                  Forwaded with account for		</td>
					<td>&nbsp;</td>
					<td>&nbsp;</td>
					</tr>
					<tr>
					
					<td>5. Payments now to be made as detailed below.		</td>
					<td>&nbsp;</td>
					<td>&nbsp;</td>
					<td>&nbsp;</td>
					<td>&nbsp;</td>
					</tr>
					<tr>
					
					<td>(a) By recovery of amount creditable to this work	or value of stock supplies as detailed in	<br><span>   Ledger.........<br>Ditto.......	<br>Ditto in ........</span></td>
					<td>&nbsp;</td>
					<td>&nbsp;</td>
					<td>&nbsp;</td>
					<td>&nbsp;</td>
					</tr>
					
					<tr>
					<td>&nbsp;</td>
					<td>(Total 2 (b) +5 (A) (G)</td>
					<td>&nbsp;</td>
					<td>&nbsp;</td>
					<td>&nbsp;</td>
					<td>&nbsp;</td>
					</tr>
					<tr>
					<td rowspan="2">&nbsp;</td>
					<td>(b) By recovery of amount creditable to other	Works or heads of account Deposits	</td>
					<td>&nbsp;</td>
					<td>&nbsp;</td>
					<td>&nbsp;</td>
					<td>&nbsp;</td>
					</tr>
					
					<tr>
						<td>(c) By cheque	</td>
					<td>&nbsp;</td>
					<td>&nbsp;</td>
					<td>&nbsp;</td>
					<td>&nbsp;</td>
					</tr>
					
					<tr>
					<td>&nbsp;</td>
					<td>Total 5 (b) + (C) (H)</td>
					<td>&nbsp;</td>
					<td>&nbsp;</td>
					<td>&nbsp;</td>
					<td>&nbsp;</td>
					</tr>
					
                </tbody>
              </table>
				</div>
				<div class="col-xs-12 col-sm-8 ">
            <p>&nbsp;</p>
			 <p>&nbsp;</p>
			<p ><strong>Pay Rs (                                                         ) by cheque.</strong></p>
			</div>
			<div class="col-xs-12 col-sm-4 text-right">
            <p>&nbsp;</p>
			<p>&nbsp;</p>
			<p><strong>	(dated initials of Disbursing Officer)</strong></p>
			</div>
			
			
			<div class="col-xs-12 col-sm-8 ">
            <p>&nbsp;</p>
			 <p>&nbsp;</p>
			<p ><strong>Received Rs. (                                                                 )	<br>
			as per above memorandum on account of this work.</strong></p>
			</div>
			<div class="col-xs-12 col-sm-4 text-right">
            <p>&nbsp;</p>
			<p>&nbsp;</p>
			<p><strong>Amount in vernacular		</strong></p>
			</div>
			
			<div class="col-xs-12 col-sm-12 text-center">
            
			<p ><strong>Left hand thumb impression		</strong></p>
			</div>
			
			<div class="col-xs-12 col-sm-6 ">
            
			<p class="margin-top-30"><strong>Dated the..........<br> Witness</strong></p>
			</div>
			<div class="col-xs-12 col-sm-6 text-right">
            
			<p class="margin-top-30"><strong>	[Full signature of contractor]	</strong></p>
			</div>
			
			 <div class="col-sm-12 margin-top-20"><p>Paid by me Rs..........vide cheque No. ......... Dated .........		</p></div>
			 
			  <div class="col-sm-6 col-sm-offset-6 margin-top-20"><p>(dated initials of person actually making the payment)			</p></div>
			  
			  <div class="col-sm-12 text-left">
			  <p>0 This figure be tested to see that it agreed with the total of items 4 & 5			</p>
			  <p>0 If the new amount to be Paid is less than Rs. 10 and it can not be included in a cheque the payment should be made in cash this entry being alerted suitably and the alteration attested by dated initials.	</p>
			  <p>0 Here specify the net amount payble, vide item 5 </p>
			  <p>0 The payee's acknowledgement should be for the gross amount as per item 5 </p>
			  <p>0 Payment should be atteched by some known person when the payee's acknowledgement is given by a	mark seal or thumb impression.			</p>
			  <p>Ib Not reqquired in the cash of bill of suppliers.	</p>
			  </div>

				
					<h4></h4>
					<div class="col-sm-12">
						<h3 class="text-bold text-center margin-top-30">IV REMARKS</h3>
					</div>
					<div class="col-sm-12">
						<p>(This space is reserved for any remarks which the
							Disbursing Officer or the Divisional Officer may use to in
							respect of the execution record of the works check of measurment
							of the state of contractor's</p>
					</div>


					<div class="col-sm-12 hidden-print padding-10 text-center">
							<button onclick="window.print('#receipt');"
								class="btn btn-success hidden-print" type="button">
								<i class="fa fa-print" aria-hidden="true"></i> Print
							</button>
							
							<c:choose>
								<c:when test="${command.saveMode eq 'MB'}">
									<button onclick="window.location.href='MeasurementBook.html'"
										type="button" class="btn btn-blue-2 hidden-print">Close</button>
								</c:when>
								<c:when
									test="${command.saveMode eq 'C' || command.saveMode eq 'E' || command.saveMode eq 'RA'}">
									<button onclick="window.location.href='raBillGeneration.html'"
										type="button" class="btn btn-blue-2 hidden-print">Close</button>
								</c:when>
								<c:otherwise>
									<button onclick="window.location.href='AdminHome.html'"
										type="button" class="btn btn-blue-2 hidden-print">Close</button>
								</c:otherwise>
							</c:choose>
					</div>
				</div>
				</div>
          </form>
        </div>
      </div>
    </div>
      </div>
  <!--   </div> -->