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
<script>
$(document).ready(function() {
		var cntConnection = $('#tbl1 tr').length-1;
	$("#addESC").click(function(){
			 var count=cntConnection-1;
			/*	if($('#consumerNo'+count).val()!='')
			{*/
			 var row= 
				    '<td><input type="text" class="form-control" name="" id="SrNo'+cntConnection+'" value="'+cntConnection+'" readonly="true"></input></td>'
				    +'<td>'
					+ '<c:set var="baseLookupCode" value="DOP" />'
					+ '<select name="escDTO['+cntConnection+'].descOfPlan" id="descOfPlan'+cntConnection+'" class="form-control" >'
					+ '<option value="0">'
					+ "Select"
					+ '</option>'
					+ '	<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">'
					+ '	<option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}" >${lookUp.lookUpDesc}</option> '
					+ '</c:forEach>'
					+ '</select>'
					+ '</td>'+
				    '<td><input type="text" class="form-control datepicker" name="escDTO['+cntConnection+'].dateOfApprv" id="adteapp'+cntConnection+'"  readonly="true"  onchange="getESCRate('+cntConnection+');"></input></td>'+
				    '<td><input type="text" class="form-control buaAreaClass" name="escDTO['+cntConnection+'].buaArea" id="buaA'+cntConnection+'" onchange="getTotalBuaAndBase('+cntConnection+');"></input></td>'+
				    '<td><input type="text" class="form-control basementClass" name="escDTO['+cntConnection+'].basementArea" id="baseA'+cntConnection+'" onchange="getTotalBuaAndBase('+cntConnection+');"></input></td>'+
				    '<td><input type="text" class="form-control" name="escDTO['+cntConnection+'].buaPlusBasement" id="bpbA'+cntConnection+'" readonly="true"></input></td>'+
				    '<td><input type="text" class="form-control coverClass" name="escDTO['+cntConnection+'].coveredArea" id="covA'+cntConnection+'" onchange="getTotalBuaAndBase('+cntConnection+');"></input></td>'+
				    '<td><input type="text" class="form-control additionalClass" name="escDTO['+cntConnection+'].additionalArea" id="addA'+cntConnection+'" onchange="getTotalAdditionalArea('+cntConnection+');"></input></td>'+
				    '<td><input type="text" class="form-control has2Decimal" name="escDTO['+cntConnection+'].escRate" id="escRate'+cntConnection+'" readonly="true"></input></td>'+
				    '<td><input type="text" class="form-control amtPayableClass" name="escDTO['+cntConnection+'].amountPayable" id="amtPay'+cntConnection+'" readonly="true"></input></td>'+
				    '<td><input type="text" class="form-control" name="escDTO['+cntConnection+'].receiptNo" maxlength="15" id="receipt'+cntConnection+'" onblur="getReceiptData('+cntConnection+',"esc")"></input></td>'+
				    '<td><input type="text" class="form-control paymenMadeClass" name="escDTO['+cntConnection+'].paymentMade" id="payMode'+cntConnection+'" readonly="true"></input></td>'+
				   '<td><input  type="text" class="form-control" name="escDTO['+cntConnection+'].paymentDate"  id="payDate'+cntConnection+'" readonly="true"></input></td>'+
				   '<td><input  type="text" class="form-control payableBalanceClass" name="escDTO['+cntConnection+'].paymentBalance"  id="payBal'+cntConnection+'" readonly="true"></input></td>'+
				   '<td><input  type="text" class="form-control" name="escDTO['+cntConnection+'].comments" maxlength="150" id="comment'+cntConnection+'"></input></td>';
			  $('#tbl1 tr').last().before('<tr id="row'+cntConnection+'" class="appendableClass">'+row+'<td><a data-toggle="tooltip" data-placement="top" title="" class="btn btn-danger btn-sm"  id="deleteConnection" onclick="removeConnection('+cntConnection+')"><i class="fa fa-trash"></i></a></td></tr>');
			  cntConnection++;
				reorderConnection();
         /* }
			else
				{
				showErrormsgboxTitle("Old Connection No. Should not be empty before adding new Row");
				}*/
				  $(".datepicker").datepicker("destroy");
					$(".datepicker").datepicker({
				 		dateFormat: 'dd/mm/yy', 
						changeMonth: true,
						changeYear: true,
						maxDate: '-0d',
						yearRange: "-100:-0"
					});
	});
});

function generateRejectionLetter(){
	  var appNo=$("#appId").val();
	  var taskId=$("#taskId").val();
	  var serviceId=$("#serviceId").val();
	  var divName = '.content-page';
		var requestData = {
				"appNo":appNo,
				"taskId":taskId,
				"serviceId":serviceId
		};
	  	var URL = 'SlumNonSlumRejectionLetter.html?#';
		var ajaxResponse = doAjaxLoading(URL, requestData, 'html',divName);
		$(divName).removeClass('ajaxloader');
		$(divName).html(ajaxResponse);
		prepareTags();
}
function saveOrUpdate(element) {
/* var decision = $("input:radio[name='workflowActionDto.decision']").filter(":checked").val();
	if(decision=="REJECTED"){
		generateRejectionLetter();
	}else{ */
	     return saveOrUpdateForm(element,"Your application for new Water connection saved successfully!", 'AdminHome.html', 'saveProcessThree');
/* 	} */
}
</script>
<apptags:breadcrumb ></apptags:breadcrumb>
	<div class="content">
		<div class="widget">
			<div class="widget-header">
				<h2>Scrutiny (Process 3)</h2>
				<apptags:helpDoc url="ProcessThree.html"></apptags:helpDoc>
			</div>
			<div class="widget-content padding">
				<div class="mand-label clearfix">
					<span><spring:message code="water.fieldwith"/> <i class="text-red-1">*</i> <spring:message code="water.ismandtry"/>
					</span>
				</div>
		
				
				<jsp:include page="/jsp/water/ProcessThreeData.jsp" />
				
			
		</div>
		</div>
		</div>
				