<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
 <%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
 <%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
 <%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<style>input[type=checkbox] {position: relative !important;}</style>
<script>
$(document).ready(function(e){
	prepareChequeDateTag();
});

function serachChequeData(obj)
{
	var formName	=	findClosestElementId(obj,'form');
	
	var theForm	=	'#'+formName;
	
	var url		=	'ChequeDishonor.html?serachChequeData';
	var billType=$("#billType").val();

		var requestData = {
				"deptId":$("#department").val(),
				"fromDate":$("#fromDate").val(),
				"toDate":$("#toDate").val(),
				"receiptNo":$("#receiptNo").val(),
				"chequeNo":$("#chequeNo").val(),
				"billType":billType,
		}
		var returnData =__doAjaxRequest(url,'POST',requestData, false,'html');
		$("#mainPage").html(returnData);
		$("#nonEditPage").show();
		$("#editPage").hide();
		prepareChequeDateTag();
	
}

function saveData(element)
{
	var result= saveOrUpdateForm(element,"Cheque Entry done Successfully!", 'ChequeDishonor.html', 'saveform');
	prepareChequeDateTag();
	$("#nonEditPage").show();
	$("#editPage").hide();
	return result;
}
function resetChequeForm(element){
	$("#chequeDishonor").submit();
}

 function checkFiledsDishonor(index){
	 	if($('#checkDishonor'+index).prop('checked')){
			$("#checkDishonor"+index).val("Y"); 
			$("#amonut"+index).prop("disabled",false);
			$("#adminAmonut"+index).prop("disabled",false);
	 		$("#remark"+index).prop("disabled",false);	
	 		$("#chequeDishonorDate"+index).prop("disabled",false);	
		}else {
			$("#checkDishonor"+index).val("N"); 
			$("#amonut"+index).val('');
			$("#amonut"+index).prop("disabled",true);
			$("#adminAmonut"+index).val('');
			$("#adminAmonut"+index).prop("disabled",true);
			$("#remark"+index).val('').prop("disabled",true);
			$("#chequeDishonorDate"+index).val('').prop("disabled",true);
		}
 }
 
 
 function filedsDishonor(index){
	 	if($('#checkDishonorHidd'+index).val()=='Y'){
	 		$('#checkDishonor'+index).prop('checked', true);
			$("#checkDishonor"+index).val("Y"); 
	 		$("#amonut"+index).prop("disabled",false);
			$("#adminAmonut"+index).prop("disabled",false);
	 		$("#remark"+index).prop("disabled",false);
	 		$("#chequeDishonorDate"+index).prop("disabled",false);	
		}else {
			$('#checkDishonor'+index).prop('checked', false);
			$("#checkDishonor"+index).val("N"); 
			$("#amonut"+index).val('');
			$("#amonut"+index).prop("disabled",true);
			$("#adminAmonut"+index).val('');
			$("#adminAmonut"+index).prop("disabled",true);
			$("#remark"+index).val('').prop("disabled",true);
			$("#chequeDishonorDate"+index).val('').prop("disabled",true);
		}
 }
 

 
function prepareChequeDateTag() {
	var dateFields = $('.lessthancurrdate');
	dateFields.each(function () {
		var fieldValue = $(this).val();
		if (fieldValue.length > 10) {
			$(this).val(fieldValue.substr(0, 10));
		}
	});
}

function editChequeData(obj)
{
	
	var formName	=	findClosestElementId(obj,'form');
	
	var theForm	=	'#'+formName;
	
	var url		=	'ChequeDishonor.html?ChequeData';
	var billType=$("#billType").val();

		var requestData = {
				"deptId":$("#department").val(),
				"fromDate":$("#fromDate").val(),
				"toDate":$("#toDate").val(),
				"receiptNo":$("#receiptNo").val(),
				"chequeNo":$("#chequeNo").val(),
				"billType":billType,
		}
		var returnData =__doAjaxRequest(url,'POST',requestData, false,'html');
		$("#mainPage").html(returnData);
		$("#nonEditPage").hide();
		$("#editPage").show();
		prepareChequeDateTag();
	
}


function saveUpdatedData(element)
{
  /* var formName	=	findClosestElementId(obj,'form');
	
	var theForm	=	'#'+formName;
	
	var url		=	'ChequeDishonor.html?saveUpdatedData';
	var billType=$("#billType").val();

		var requestData = {
				"deptId":$("#department").val(),
				"fromDate":$("#fromDate").val(),
				"toDate":$("#toDate").val(),
				"receiptNo":$("#receiptNo").val(),
				"chequeNo":$("#chequeNo").val(),
				"billType":billType,
				"chequeDishonorDate":$("chequeDishonorDate").val,
		}
		var returnData =__doAjaxRequest(url,'POST',requestData, false,'html');
		$("#mainPage").html(returnData);
		$("#nonEditPage").show();
		$("#editPage").hide(); 
		prepareChequeDateTag();*/
	 var result= saveOrUpdateForm(element,"Cheque Entry done Successfully!", 'ChequeDishonor.html', 'saveUpdatedform');
		prepareChequeDateTag();
		$("#nonEditPage").show();
		$("#editPage").hide();
	return result; 
}

</script>
<div id="mainPage"> 
 <apptags:breadcrumb></apptags:breadcrumb>

    <!-- ============================================================== --> 
    <!-- Start Content here --> 
    <!-- ============================================================== -->
    <div class="content"> 
      <!-- Start info box -->
      <div class="widget">
        <div class="widget-header">
          <h2><spring:message code="common.chequeDishonor.heading" text="Cheque Dishonor/Clearance"/></h2>
          <div class="additional-btn"> <a href="#" data-toggle="tooltip" data-original-title="Help"><i class="fa fa-question-circle fa-lg"></i></a> </div>
        </div>
        <div class="widget-content padding">
          <div class="mand-label clearfix"><span>Field with <i class="text-red-1">*</i> is mandatory</span></div>
          <form:form action="ChequeDishonor.html" method="POST" class="form-horizontal" id="chequeDishonor">
          	<jsp:include page="/jsp/tiles/validationerror.jsp" />
            
            
            
            <div class="form-group">
			<label class="col-sm-2 control-label required-control"><spring:message code="master.checklistMst.deptName" text="Department Name"/></label>
			<div class="col-sm-4">
				<form:select path="deptId" onchange="" id="department" cssClass="form-control chosen-select-no-results" disabled="true">
					<form:option value="0" ><spring:message text="Select department" code="master.complaint.select.department"/> </form:option>
					<c:forEach items="${command.department}" var="dept">
					 <form:option value="${dept.dpDeptid}">${dept.dpDeptdesc}</form:option>
					 </c:forEach>
				</form:select>    
			</div>
			
			 
			<label class="col-sm-2 control-label required-control "><spring:message code="common.reversal.type" text="Bill Type"/></label>
                  <div class="col-sm-4">
						<form:select path="billType"  id="billType" cssClass="form-control chosen-select-no-results">
							<form:option value="0">Select</form:option>
							<form:option value="P">Prior 2001 Bill</form:option>
							<form:option value="A">After 2001 Bill</form:option>
						<%-- 	<form:option value="S">Supplementary Bill</form:option> --%>
						</form:select></div>	
			
		</div>
            
            
              <div class="form-group">
		 <label class="col-sm-2 control-label"><spring:message code="water.disconnect.from" text="From Date"/></label>
             <div class="col-sm-4">
             <div class="input-group">
			<form:input path="fromDate" type="text" id="fromDate" class="lessthancurrdate form-control"  ></form:input>

	      <label class="input-group-addon"><i class="fa fa-calendar"></i></label>
	    </div>
             
              </div>
			   <label class="control-label col-sm-2"><spring:message code="water.disconnect.to" text="To Date"/></label>
              <div class="col-sm-4">
               <div class="input-group">
              <form:input path="toDate" type="text" id="toDate" class="lessthancurrdate form-control"  ></form:input>

	      <label class="input-group-addon"><i class="fa fa-calendar"></i></label>
	    </div>
              </div>
        </div> 
       
             
        <div class="form-group">
        <!-- Defect. #109191  04-02-2021 -->
		 <%-- <label class="col-sm-2 control-label">Receipt No</label>--%>
             <!-- <div class="col-sm-4"> -->
                <form:input type="hidden" path="receiptNo"  class="form-control" id="receiptNo" maxlength="15"></form:input>
              <!-- </div> --> 
			   <label class="control-label col-sm-2"><spring:message code="water.ChequeNo" text="Cheque No"/></label>
              <div class="col-sm-4">
                <form:input path="chequeNo"  class="form-control hasNumber" id="chequeNo"  maxlength="6"></form:input>
              </div>
        </div>
         <div class="text-center">
          <button type="submit" class="btn btn-info" onclick="return serachChequeData(this);"><i class="fa fa-search"></i> <spring:message code="water.plumber.search" /></button>
              <button type="button" class="btn btn-warning" onclick="resetChequeForm(this)"><spring:message code="water.btn.reset" /></button>
              <button type="submit" class="btn btn-info" onclick="return editChequeData(this);"> <spring:message code="water.btn.edit" /></button>
              </div>
               <input type="hidden" id="hiddenRowSize" value="${fn:length(command.modeDetails)}"/>
         <div>
        <c:if test="${not empty command.modeDetails}"> 
        
            <div class="table-responsive max-height-300 margin-top-10">
              <table class="table table-bordered table-condensed table-striped">
                <tr>
                  <th width="20"><spring:message code="water.nodues.srno" /></th>
                  <th width="80"><spring:message code="water.cheque.instrumentNo" text="Instrument No."/></th>
                  <th width="80"><spring:message code="water.cheque.instrumentDate" text="Instrument Date"/></th>
                  <th width="100"><spring:message code="water.refundAdjustment.micrCode" text="MICR Code" /></th>
                  <th width="80"><spring:message code="water.pymentmode" /></th>
            <!--   	  <th width="80">Receipt No.</th> 
                  <th width="80">Receipt Date</th> -->
                  <th width="100"><spring:message code="water.Amount" /></th>
                  <th width="100"><spring:message code="common.chequeDishonor.Date" text="Dishonor Date"/></th>
                    <th width="80"><spring:message code="common.chequeDishonor.Charges" text="Dishonor charges"/></th>
                  <th width="80"><spring:message code="common.chequeAdmin.Charges" text="Administrative charges"/></th>
                   <th width="150"><spring:message code="water.plumberLicense.remarks" /></th>
                   <th width="10"><spring:message code="water.status" /></th>
                </tr>
     <%--            <c:forEach items="${command.feeDetail}" var="data"  varStatus="status">   --%>
                
                <c:forEach items="${command.modeDetails}" var="mode"  varStatus="statusDet">  
                <tr>
                  <td align="center">${statusDet.count}</td>
                  <td align="center">${mode.rdChequeddno}</td>
                  <td align="center"><fmt:formatDate pattern="dd/MM/yyyy" value="${mode.rdChequedddate}" var="chequeDate"/>
                  ${chequeDate}</td>
                  <td align="center">${mode.insMrcrCode}</td>
                  <td align="center">${mode.rdDrawnon}</td>
             <%--   	  <td class="text-right">${data.rmRcptno}</td> 
                  <td><fmt:formatDate pattern="dd/MM/yyyy" value="${data.rmDate}" var="receiptDate"/>
                  ${receiptDate}</td> --%>
                 <fmt:formatNumber type="number" value="${mode.rdAmount}" groupingUsed="false" maxFractionDigits="2" minFractionDigits="2" var="amt"/>
                  <td align="center">${amt}</td>

                  <td><form:input path="modeDetails[${statusDet.index}].rdSrChkDate" type="text" id="chequeDishonorDate${statusDet.index}" class="lessthancurrdate form-control"  ></form:input> </td>
                  <td align="center">${mode.rdSrChkDisChg}</td>
                  <td align="center">${mode.administrativeCharges}</td>
                                  
                <%--   <td><form:input path="modeDetails[${statusDet.index}].rdSrChkDisChg" type="text" id="amonut${statusDet.index}" class="form-control  hasDecimal" maxlength="10"  ></form:input> </td>
                  <td><form:input path="modeDetails[${statusDet.index}].administrativeCharges" type="text" id="adminAmonut${statusDet.index}" class="form-control  hasDecimal" maxlength="10"  ></form:input> </td>
                 --%>
                 <td><c:set var="baseLookupCode" value="CHR" /> <form:select path="modeDetails[${statusDet.index}].rd_dishonor_remark" class="form-control" id="remark${statusDet.index}">
												<form:option value="0">
													<spring:message code="water.select" />
												</form:option>
												<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
													<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
												</c:forEach>
											</form:select> <%--  <form:input path="modeDetails[${statusDet.index}].rd_dishonor_remark" type="text" id="remark${statusDet.index}" class="form-control"  maxlength="200"></form:input>  --%></td>
                  <td>	
                	<form:checkbox path="modeDetails[${statusDet.index}].rdSrChkDis" value="" cssClass="margin-left-30" id="checkDishonor${statusDet.index}" onchange="checkFiledsDishonor(${statusDet.index});"/>
            			<form:hidden path="" id="checkDishonorHidd${statusDet.index}"  value="${command.modeDetails[statusDet.index].rdSrChkDis}"/>
                </td>
                </tr>
        </c:forEach> 
    <%--     </c:forEach> --%>
              </table>
            </div>
             <div class="text-center padding-top-10">
              <button type="button"  id="nonEditPage" class="btn btn-success" onclick="saveData(this);"><spring:message code="water.btn.submit" /></button>
         	 <button type="button" class="btn btn-danger" onclick="window.location.href='AdminHome.html'"><spring:message code="water.btn.back" /></button>
         	 <button type="button" id="editPage" class="btn btn-success" onclick="saveUpdatedData(this);"><spring:message code="update.msg" /></button>
            </div>
   </c:if> 
   </div>      
             
          </form:form>
        </div>
      </div>
      </div>
      </div>
      
   
  
      
      <script>
$(document).ready(function(e){
	
	$('.lessthancurrdate').datepicker({
		dateFormat: 'dd/mm/yy',	
		changeMonth: true,
		changeYear: true,
		maxDate: '-0d',
		yearRange: "-100:-0"
	});
	
	var rows=$('#hiddenRowSize').val();
	for(var i=0;i<rows ;i++)
	{
		filedsDishonor(i);
	} 
});
</script>
      <!-- End of info box --> 
    