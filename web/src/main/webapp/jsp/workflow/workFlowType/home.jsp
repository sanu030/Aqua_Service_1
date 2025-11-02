<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%
	response.setContentType("text/html; charset=utf-8");
%>
<script type="text/javascript" src="js/workflow/workFlowType/home.js"></script>

<ol class="breadcrumb">
        <li><spring:message code="" text="WorkFlow " /></li>
		<li><spring:message code="" text="Master" /></li>
		<li class="active"><spring:message code=""  text="WorkFlow Mapping "/></li>
</ol>
<div class="content animated slideInDown">
   <div class="widget">
	<div class="widget-header">
        <h2><spring:message code=""  text="Workflow Master"/></h2>
        <div class="additional-btn"> <a href="#" data-toggle="tooltip" data-original-title="Help"><i class="fa fa-question-circle fa-lg"></i></a> </div>
	  </div>
	 <div class="widget-content padding">
	     <div class="mand-label clearfix">
		<span>Field with <i class="text-red-1">*</i> is mandatory</span>
		 </div>
		      <div class="error-div alert alert-danger alert-dismissible" id="errorDivId" style="display: none;">
				<ul>
					<li><label id="errorId"></label></li>
				</ul>
			</div>
  <form:form action="WorkFlowType.html" method="POST" name="workFlowTypeForm" class="form-horizontal"  id="workFlowTypeForm">
    <form:hidden path="orgId" id="orgId"/>
		    <div class="form-group">
                 <label class="col-sm-2 control-label required-control"><spring:message code="" text="Department Name" /></label>
	                 <div class="col-sm-4">
	                   <form:select path="workFlowMasDTO.deptId" id="deptId" onchange="getServices(this);"  class="form-control mandColorClass chosen-select-no-results">
								<form:option value="0"><spring:message code="selectdropdown" text="select"/></form:option>
								<c:forEach items="${command.deptList}" var="objArray">
										<form:option value="${objArray[0]}" label="${objArray[1]}"></form:option>
									</c:forEach>
					   </form:select>
	                 </div>
	          <label class="col-sm-2 control-label"><spring:message code="" text="Service Name"/></label>
				<div class="col-sm-4">
						<form:select name="serviceId" path="workFlowMasDTO.serviceId" id="serviceId" class="form-control chosen-select-no-results">
							<option value="0"><spring:message code="selectdropdown" text="select"/></option>
						</form:select>
				</div>           
	    </div>

	    
           <input type="hidden" value="" id="compHidden"/>
            <input type="hidden" value="" id="compId"/>
            
                <input type="hidden" value="" id="deptIdHidden"/>
                    <input type="hidden" value="" id="serviceIdHidden"/>
           
              <div class="text-center padding-bottom-20">
             <button type="button" class="btn btn-blue-2" id="searchWorkFlow"><spring:message code="" text="Search"/></button>
			  <button type="Reset" class="btn btn-warning" id="resetWorkFlow" onclick="back();" ><spring:message code="bt.clear"/></button>
             <button type="button" class="btn btn-success" id="addFlowLink"><i class="fa fa-plus-circle"></i>&nbsp;<spring:message code="master.addButton" text="Add"/></button></div>
           <div id="" align="center">
                <table id="flowGrid"></table>
                <div id="flowPager"></div>
           </div>
         </form:form>
	          </div>
      </div>
</div>
