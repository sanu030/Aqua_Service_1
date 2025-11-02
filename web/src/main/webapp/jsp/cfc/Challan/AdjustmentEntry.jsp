<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
 <%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
 <%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
 <%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script>
function searchAjustmentData(obj)
{
	var formName	=	findClosestElementId(obj,'form');
	
	var theForm	=	'#'+formName;
	
	var url		=	'AdjustmentEntry.html?searchAdjustmentData';
	
	var requestData = {
			"deptId":$("#department").val(),
			"ccnOrPropNo":$("#ccnOrPropNo").val(),
	}
	var returnData =__doAjaxRequest(url,'POST',requestData, false,'html');
	$("#adjustment").html(returnData);
}

function saveData(element)
{
	var result= saveOrUpdateForm(element,"Adjustment done Successfully!", 'AdjustmentEntry.html', 'saveform');
	return result;
}
function resetAdjustmentForm(element){
	$("#adjustmentEntryForm").submit();
}


function fetchAdjustmentHistory(ele)
{
	var requestData = {};
	var returnData =__doAjaxRequest('AdjustmentEntry.html?viewHistoryDetails','POST',requestData, false,'html');
	openPopupWithResponse(returnData);
}


</script>

 <div id="adjustment">
    <apptags:breadcrumb></apptags:breadcrumb>
    <!-- ============================================================== --> 
    <!-- Start Content here --> 
    <!-- ============================================================== -->
    <div class="content"> 
      <!-- Start info box -->
      <div class="widget ">
        <div class="widget-header">
          <h2>Adjustment Entry</h2>
          <div class="additional-btn"> <a href="#" data-toggle="tooltip" data-original-title="Help"><i class="fa fa-question-circle fa-lg"></i></a> </div>
        </div>
        <div class="widget-content padding">
          <div class="mand-label clearfix"><span>Field with <i class="text-red-1">*</i> is mandatory</span></div>
          <form:form action="AdjustmentEntry.html" method="POST" class="form-horizontal" id="adjustmentEntryForm">
           	<jsp:include page="/jsp/tiles/validationerror.jsp" />
            <h4 class="margin-top-0">Adjustment Entry</h4>
            <div class="form-group">
              <label class="col-sm-2 control-label required-control" for="department" >Department</label>
              <div class="col-sm-4">
               <form:select path="adjustmentDto.dpDeptId" onchange="" id="department" cssClass="form-control chosen-select-no-results">
					<form:option value="0" ><spring:message text="Select department" code=""/> </form:option>
					<c:forEach items="${command.department}" var="dept">
					 <form:option value="${dept.dpDeptid}">${dept.dpDeptdesc}</form:option>
					 </c:forEach>
				</form:select>    
              </div>
                <label class="col-sm-2 control-label required-control" for="ccnOrPropNo">Connection No./ Property No.</label>
              <div class="col-sm-4">
                <form:input path="adjustmentDto.adjRefNo"  class="form-control" id="ccnOrPropNo"/>
              </div>
            </div>
            
            
             <div class="text-center margin-bottom-10 ">
          <button type="button" class="btn btn-info" onclick="return searchAjustmentData(this);"><i class="fa fa-search"></i> Search</button>
              <button type="button" class="btn btn-warning" onclick="resetAdjustmentForm(this)">Reset</button>
              </div>
            
            <c:if test="${command.bill ne null && command.bill.tbWtBillDet ne null}">
            <div class="form-group">
             <label class="col-sm-2 control-label " for="owner">Owner Name </label>
             <div class="col-sm-4">
                 <form:input path=""  value="" class="form-control" readonly="true" id="owner"/>
              </div>
             <label class="control-label col-sm-2" for="address">Address </label>
              <div class="col-sm-4">
                <form:textarea path=""  class="form-control" readonly="true" id="address"></form:textarea>
              </div>
            </div>
             <div class="form-group">
              <label class="col-sm-2 control-label " for="BmNO">Bill No. </label>
              <div class="col-sm-4">
               <form:input path="bill.bmNo" class="form-control" id="BmNO" readonly="true" />
              </div>
              <label class="col-sm-2 control-label" for="BmDate">Bill Date </label>
              <div class="col-sm-4">
                <div class="input-group">
                 <fmt:formatDate pattern="dd/MM/yyyy" value="${command.bill.bmBilldt}" var="billDate" />
                 <form:input path="" class="form-control" id="BmDate" readonly="true" value="${billDate}"/>
                  <label for="datepicker2" class="input-group-addon"><i class="fa fa-calendar"></i></label>
                </div>
              </div>
            </div>
            <div class="form-group">
              <label class="col-sm-2 control-label required-control" for="adType">Adjusted Type </label>
              <div class="col-sm-4">
                <form:select path="adjustmentDto.adjType" class="form-control " id="adType">
                  <form:option value="">Select</form:option>
                   	<form:option value="P">Positive</form:option>
                    <form:option value="N">Negative</form:option>
                </form:select>
              </div>
              
              <a data-toggle="tooltip" onclick="fetchAdjustmentHistory(this)"   data-placement="top" title="" class="btn btn-blue-1 btn-sm" data-original-title="History"><i class="fa fa-history"></i></a>
            </div>
            
            <h4>Distribution Details</h4>
            <div class="table-responsive">
              <table class="table table-bordered table-condensed">
                <tr>
                  <th>Sr No.</th>
                  <th>Tax Name</th>
                  <th>Tax Amount</th>
                  <th>Adjustment Amount</th>
                  <th>Remark</th>
                </tr>
                <c:forEach items="${command.bill.tbWtBillDet}" var="details" varStatus="detIndex">
                <tr>
                  <td>${detIndex.count}</td>
                  <td>
                  <form:hidden path="adjustmentDto.adjDetailDto[${detIndex.index}].taxId" value=" ${details.taxId}"/>
                  ${details.taxDesc}</td>
                  <td>${details.bdCurBalTaxamt+details.bdPrvBalArramt}</td>
                  <td>
                   <form:input path="adjustmentDto.adjDetailDto[${detIndex.index}].adjAmount"  class="form-control hasNumber" id="adjAmount${detIndex.index}" maxlength="10"/>
                  </td>
                  <td>
                   <form:input path="adjustmentDto.adjDetailDto[${detIndex.index}].adjRemark"  class="form-control" id="adjRemark${detIndex.index}" maxlength="200"/>
                  </td>
                </tr>
                </c:forEach>
              </table>
            </div>
            <div class="text-center margin-top-10">
              <button type="button" class="btn btn-success" onclick="return saveData(this);">Submit</button>
              <button type="button" class="btn btn-danger">Cancel</button>
            </div>
            </c:if>
          </form:form>
        </div>
      </div>
      </div>
      </div>