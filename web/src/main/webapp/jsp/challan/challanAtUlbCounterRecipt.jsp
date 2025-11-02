 <%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%
	response.setContentType("text/html; charset=utf-8");
%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<!DOCTYPE HTML>
<html>
<head>
<meta charset="UTF-8">
 <meta http-equiv="Content-Type" content="text/html; charset=utf-8">
<link href="assets/libs/bootstrap/css/bootstrap.min.css" rel="stylesheet" type="text/css" />
<link href="assets/libs/font-awesome/css/font-awesome.min.css" rel="stylesheet" />
<link href="assets/libs/fontello/css/fontello.css" rel="stylesheet" />
<link href="assets/libs/animate-css/animate.min.css" rel="stylesheet" />
<link href="assets/libs/pace/pace.css" rel="stylesheet" />
<link href="assets/css/style.css" rel="stylesheet" type="text/css" />
<link href="assets/css/style-responsive.css" rel="stylesheet" />
<link href="assets/libs/lightbox/jquery.fancybox.css" rel="stylesheet" type="text/css" />
<link href="assets/libs/chosen/chosen.css" rel="stylesheet" type="text/css">
<link href="assets/libs/jqueryui/jquery-ui-datepicker.css" rel="stylesheet" type="text/css">
<link href="assets/libs/kendo/css/kendo.common-material.min.css" rel="stylesheet" />
<link href="assets/libs/kendo/css/kendo.material.min.css" rel="stylesheet" />
<link href="assets/libs/kendo/css/kendo.material.mobile.min.css" rel="stylesheet" />
<script src="assets/libs/jquery/jquery-1.11.1.min.js"></script>
<script src="assets/libs/kendo/js/jszip.min.js"></script>
<script src="assets/libs/kendo/js/kendo.all.min.js"></script>
<script type="text/javascript" src="js/mainet/script-library.js"></script> 
<script src="assets/libs/bootstrap/js/bootstrap.min.js"></script> 
<script src="assets/libs/pace/pace.min.js"></script> <!--Loader-->  
<script src="assets/libs/jquery-detectmobile/detect.js"></script> <!-- Mobile Detect --> 
 
<script src="assets/libs/lightbox/jquery.fancybox.js"></script> <!-- LightBox --> 
<!-- <script src="assets/js/jquery.scrollbox.js" type="text/javascript"></script> --><!-- Scroll Announcement plugins --> 
 

 <style>
	.search { position: relative; }
	.search input { text-indent: 30px; }
	.search .fa-search { position: absolute; top: 24px; left: 7px; font-size: 15px; }
	/*.nav-tabs>li { margin-bottom: 5px; }*/
	.disabled a{color:#000 !important;background:#999 !important;}
	.input-group-field {
		display: table-cell;
		width: 114px;    
	}
table tr th {
    background: #eeeeee;
    color: #4b4b4b;
    text-align: center;
}	
body{background: #ffffff !important;}
</style>
</head>
 
<body>

<%--  <div class="content-page">
    <ol class="breadcrumb">
      <li><a href="#"><i class="fa fa-home"></i></a></li>
      <li><spring:message code="receipt.label.bill.recipt"/> </li>
    </ol>
	 --%>
	<!-- Start Content here -->
	<div class="content animated slideInDown">
		<!-- Start info box -->
		<div class="widget">
			<div class="widget-header">
			  <h2><spring:message code="receipt.label.bill.recipt"/> </h2>
			</div>
			</div>
			<div class="widget-content padding">
				<form action="" method="get" class="form-horizontal">
					<div class="text-center hidden-print padding-bottom-15">
						<button onclick="printdiv('receipt');" class="btn btn-primary hidden-print"><i class="fa fa-print"></i> <spring:message code="receipt.label.bill.print"/> </button>
						<button onclick="ExportPdf()" class="btn btn-primary"><i class="fa fa-download" aria-hidden="true"></i><spring:message code="receipt.label.bill.download"/>  </button>
					</div>
					<div id="receipt">
						<table class="table table-bordered" style="border: 1px solid #848484 !important;">
							<tbody>
								<tr>
									<th colspan="6" rowspan="3" class="text-center" style="line-height: 24px;"><spring:message code="recipt.voucher"/> <br/>
									<spring:message code="recipt.mumbai"/> <br/><spring:message code="recipt.hydrolic"/> </th>
									<th><spring:message code="recipt.contact"/> </th>
									<td colspan="2">${command.receiptDTO.ccnNumber}</td>
								</tr>
								<tr>
									<th><spring:message code="receipt.no"/> </th>
									<td colspan="2">${command.receiptDTO.receiptNo}</td>
								</tr>
								<tr>
									<th><spring:message code="receipt.date"/> </th>
									<td colspan="2">${command.receiptDTO.receiptDate} ${command.receiptDTO.receiptTime}</td>
								</tr>
								<tr>
									<th><spring:message code="receipt.label.Name"/> </th>
									<td colspan="8">${command.receiptDTO.receivedFrom}</td>
								</tr>
								<tr>
									<th><spring:message code="receipt.label.address"/></th>
									<td colspan="8">C/O New India Co-Op Bank Ltd., Hirnen Shopping Centre M G Rd, Goregaon West, Mumbai 400062.</td>
								</tr>
								<tr>
									<th><spring:message code="receipt.label.Supply"/></th>
									<th><spring:message code="receipt.label.Statename"/> </th>
									<th><spring:message code="receipt.label.statecode"/> </th>
									<th><spring:message code="receipt.label.binder.folio"/> </th>
									<th><spring:message code="receipt.label.collectionat"/>   </th>
									<th><spring:message code="receipt.label.registered"/> </th>
									<th><spring:message code="receipt.label.pan"/> </th>
									<th><spring:message code="receipt.label.gst"/> </th>
									<th><spring:message code="receipt.label.unino"/> </th>
								</tr>
								<tr>
									<td></td>
									<td>Maharashtra</td>
									<td>27</td>
									<td>${command.receiptDTO.binder}/${command.receiptDTO.folio}</td>
									<td>HDFC Bank</td>
									<td></td>
									<td></td>
									<td></td>
									<td></td>
								</tr>
								<tr>
									<th colspan="2"><spring:message code="receipt.label.billno"/> </th>
									<th><spring:message code="receipt.label.billdate"/> </th>
									<th><spring:message code="receipt.label.dueAmount"/> </th>
									<th colspan="2"><spring:message code="receipt.label.transsaction"/> </th>
									<th><spring:message code="receipt.label.bank/vendor"/> </th>
									<th colspan="2"><spring:message code="receipt.label.paidAmount"/> </th>
								</tr>
								<tr>
									<td colspan="2">${command.receiptDTO.billNO}</td>
									<td> ${command.receiptDTO.billDate}</td>
									<td>${command.receiptDTO.billOutStanding}</td>
									<td colspan="2"> </td>
									<td>HDFC</td>
									<td colspan="2">${command.receiptDTO.totalReceivedAmount}</td>
								</tr>
								<tr>
									<td colspan="4" rowspan="3"></td>
									<th colspan="5" class="text-center"><spring:message code="receipt.label.cheque"/> </th>
								</tr>
								<tr>
									<th colspan="2"><spring:message code="receipt.label.checkDated"/> </th>
									<th><spring:message code="receipt.label.checkNO"/> </th>
									<th colspan="2"><spring:message code="receipt.label.checkMicr"/> </th>
								</tr>
								<tr>
									<td colspan="2">&nbsp;</td>
									<td>&nbsp;</td>
									<td colspan="2">&nbsp;</td>
								</tr>
								<tr>
									<th colspan="3"><spring:message code="receipt.label.total"/> </th>
									<td>${command.receiptDTO.billOutStanding}</td>
									<th colspan="3"><spring:message code="receipt.label.total"/> </th>
									<td colspan="2">${command.receiptDTO.totalReceivedAmount}</td>
								</tr>
								<tr>
									<th colspan="2"><spring:message code="receipt.label.AmountWords"/> </th>
									<td colspan="7">${command.receiptDTO.amountInWords}</td>
								</tr>
								<tr>
									<th colspan="2"><spring:message code="receipt.label.paymentDetails"/> </th>
									<td colspan="7">Full Payment</td>
								</tr>
								<tr>
									<th colspan="2"><spring:message code="receipt.label.bankname"/> </th>
									<td colspan="2"></td>
									<th><spring:message code="receipt.label.branch"/> </th>
									<td colspan="4"></td>
								</tr>
								<tr>
									<th colspan="2"><spring:message code="receipt.label.netAmount"/> </th>
									<th><spring:message code="receipt.label.cgst"/> </th>
									<th><spring:message code="receipt.label.sgst"/> </th>
									<th><spring:message code="receipt.label.utgst"/> </th>
									<th colspan="2"><spring:message code="receipt.label.igst"/> </th>
									<th colspan="2"><spring:message code="receipt.label.grossValue"/> </th>
								</tr>
								<tr>
									<td colspan="2">${command.receiptDTO.totalReceivedAmount}</td>
									<td>0</td>
									<td>0</td>
									<td>0</td>
									<td colspan="2">0</td>
									<td colspan="2">${command.receiptDTO.totalReceivedAmount}</td>
								</tr>
								<tr>
									<th><spring:message code="receipt.label.panno"/>  </th>
									<td colspan="2">AAALM0042L</td>
									<td colspan="3" rowspan="2"><spring:message code="receipt.label.commonSeal"/> </td>
									<td colspan="3" rowspan="2" class="text-center"><spring:message code="receipt.label.Office"/> <br/><br/><span class="pull-left">
									<spring:message code="receipt.label.createdby"/> </span><span class="pull-right"><spring:message code="receipt.label.authority"/> </span></td>
								</tr>
								<tr>
									<th><spring:message code="receipt.label.gstIn"/> </th>
									<td colspan="2">27AAALM0042L3Z4</td>
								</tr>
								<tr>
									<th><spring:message code="receipt.label.regOffice"/> </th>
									<td colspan="5">MCGM, Head Office, Mahapalika Marg Fort, Mumbai 400001</td>
									<td colspan="3"><span class="pull-right">E & O.E.</span></td>
								</tr>
								<tr>
									<th><spring:message code="receipt.label.webSite"/> </th>
									<td colspan="5"><a href="https://aquaptax.mcgm.gov.in/aqua/citizenportal/">https://aquaptax.mcgm.gov.in/aqua/citizenportal/</a></td>
									<td colspan="3"><span class="pull-right">1 of 1 Receipts</span></td>
								</tr>
							</tbody>
						</table>
					</div>
				</form>
			</div>
		</div>

 <script>
	/* JS for Print button */
	function printdiv(printpage)
	{
		var headstr = "<html><head><title></title></head><body>";
		var footstr = "</body>";
		var newstr = document.all.item(printpage).innerHTML;
		var oldstr = document.body.innerHTML;
		document.body.innerHTML = headstr+newstr+footstr;
		window.print();
		document.body.innerHTML = oldstr;
		return false;
	}
	
	/* JS for Download as Pdf button */

</script>
</body>
</html>