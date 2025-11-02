<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
 <%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
 <%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
 <%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript">
	$(document).ready(function() {
		$('.fancybox').fancybox();
	});
</script> 
<script type="text/javascript">
    $(document).ready(function() {

    $("#FeesDetails").fancybox({
            'titlePosition'     : 'inside',
            'transitionIn'      : 'none',
            'transitionOut'     : 'none'
        });
     
    });
  
    function searchLOIDeletionData(obj)
    {
    	var formName	=	findClosestElementId(obj,'form');
    	
    	var theForm	=	'#'+formName;
    	
    	var url		=	'LoiDeletion.html?searchLOIRecordsDelete';
    	
    	var requestData = {
    			"applicationId":$("#applicationId").val(),
    	}
    	var returnData =__doAjaxRequest(url,'POST',requestData, false,'html');
    	$("#loiDeletion").html(returnData);
    }
    
    function resetLoiDeletionForm(element){
    	$("#loiDeletionTool").submit();
    }
    function saveData(element)
    {
    	return saveOrUpdateForm(element," Saved", 'LoiDeletion.html', 'saveform');
    }
    
    </script>
 <div id="loiDeletion"> 
 <apptags:breadcrumb></apptags:breadcrumb>
    
    <!-- Start Content here --> 
    <!-- ============================================================== -->
    <div class="content"> 
      <!-- Start info box -->
      <div class="widget">
        <div class="widget-header">
          <h2>LOI Deletion Tool</h2>
          <div class="additional-btn"> <a href="#" data-toggle="tooltip" data-original-title="Help"><i class="fa fa-question-circle fa-lg"></i></a> </div>
        </div>
        <div class="widget-content padding">
          <div class="mand-label clearfix"><span>Field with <i class="text-red-1">*</i> is mandatory</span></div>
          <form:form action="LoiDeletion.html" method="POST" class="form-horizontal" id="loiDeletionTool">
            <jsp:include page="/jsp/tiles/validationerror.jsp"/>
            <div class="form-group">
              <label class="control-label col-sm-2 required-control">Application No. </label>
              <div class="col-sm-4">
                <form:input path="searchData.applicationId" value="" class="form-control hasNumber" id="applicationId"/>
              </div>
              <div class="col-sm-6">
                <button type="button" class="btn btn-info" onclick="return searchLOIDeletionData(this);"><i class="fa fa-search"></i> Search</button>
              </div>
            </div>
            <div class="form-group">
              <label class="control-label col-sm-2">LOI Number </label>
              <div class="col-sm-4">
                <form:input path="" value="${command.searchData.loiMasData.loiNo}" class="form-control"  readonly="true"/>
              </div>
              <label class="control-label col-sm-2">LOI Date </label>
              <div class="col-sm-4">
              <fmt:formatDate pattern="dd/MM/yyyy" value="${command.searchData.loiMasData.loiDate}" var="date"/>
                 <form:input path="" value="${date}" class="form-control" readonly="true"/>
              </div>
            </div>
            <div class="form-group">
              <label class="control-label col-sm-2">Consumer Name </label>
              <div class="col-sm-4">
                 <form:input path=""  value="${command.searchData.applicantName}" class="form-control" readonly="true"/>
              </div>
              <label class="control-label col-sm-2">Address </label>
              <div class="col-sm-4">
                <form:textarea path="address"  class="form-control" readonly="true"></form:textarea>
              </div>
            </div>
            <div class="form-group">
              <label class="control-label col-sm-2">Service Name </label>
              <div class="col-sm-4">
                 <form:input path="" value="${command.searchData.serviceName}"  class="form-control"  readonly="true"/>
              </div>
              <div class="col-sm-6"><a class="btn btn-default" id="FeesDetails" href="#Fees"><i class="fa fa-inr"></i> Fees Details</a></div>
              <div class="hide">
                <div id="Fees">
                  <div class="widget margin-bottom-0">
                    <div class="widget-content">
                      <table class="table table-bordered table-condensed">
                        <tr>
                          <th>Fee / Charge Name</th>
                          <th>Amount</th>
                        </tr>
                        <c:forEach items="${command.searchData.chargeDesc}" var="chargesData">
                        <tr>
                          <td>${chargesData.key}</td>
                          <td>
                          <fmt:formatNumber type="number" value="${chargesData.value}" groupingUsed="false" maxFractionDigits="2" minFractionDigits="2" var="amt"/>
                          ${amt}</td>
                        </tr>
                       </c:forEach>
                      </table>
                    </div>
                  </div>
                </div>
              </div>
            </div>
            <div class="form-group">
              <label class="control-label col-sm-2 required-control">Deletion Remark </label>
              <div class="col-sm-10">
              <form:textarea path="loiDelRemark"  class="form-control" ></form:textarea>
              </div>
            </div>
            <div class="text-center padding-top-10">
              <button type="button" class="btn btn-success" onclick="return saveData(this);">Submit</button>
              <button type="button" class="btn btn-warning" onclick="resetLoiDeletionForm(this);">Reset</button>
               <button type="button" class="btn btn-danger" onclick="window.location.href='AdminHome.html'">Cancel</button>
            </div>
          </form:form>
        </div>
        </div>
      </div>
      </div>