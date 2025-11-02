<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
 <%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
 <script type="text/javascript" src="js/mainet/validation.js"></script>
 
 
 <div id="validationDiv">
  <apptags:breadcrumb></apptags:breadcrumb>
 
<div class="content"> 
  <div class="widget">
    <div class="widget-header">
      <h2>Bill Payment Detail</h2>
      <!-- <div class="additional-btn"> <a href="#" data-toggle="tooltip" data-original-title="Help"><i class="fa fa-question-circle fa-lg"></i></a> </div> -->
    </div>
    <div class="widget-content padding">
    <div class="error-div alert alert-danger alert-dismissible" id="errorDivId" style="display: none;">
				<button type="button" class="close" onclick="closeOutErrBox()" aria-label="Close"><span aria-hidden="true">&times;</span></button>
	          </div>
      <form:form action="PosResponseAfterPayment.html" method="post" class="form-horizontal" name="PosResponseAfterPayment" id="PosResponseAfterPayment">
       		<jsp:include page="/jsp/tiles/validationerror.jsp" />
       
      <%--  <div class="form-group">
						<label for="" class="col-sm-2 control-label">Bill Type<span class="mand">*</span></label>
						<div class="col-sm-4">
							<form:select  path='' type="form:select" class="form-control chosen-form:select" name="form:select-1491809599184" id="form:select-1491809599184">
								<option value="option-1" >Prior to 2001/2002 CCN</option>
								<option value="option-2">option 2</option>
							</form:select>
						</div>
					</div> --%>
                  
	</form:form>
	 </div>
  </div>
</div>
</div>