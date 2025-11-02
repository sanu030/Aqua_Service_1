<div id="onlineServices" title="D2K Application" style="display: none"
	class="leanmodal"></div>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<script type="text/javascript" src="js/loi/loidashboard.js"></script>
<ol class="breadcrumb">
      <li><a href="admin-home.html"><i class="fa fa-home"></i></a></li>
      <li>Home</li>
      <li>LOI</li>
      <li class="active">LOI Print</li>
    </ol>
<div class="content">
	<div class="animated slideInDown">
		<div class="widget">
			<div class="widget-header">
				<h2 id="statusHeading">
					<spring:message code="citizen.services.heading"></spring:message>
				</h2>
				<div class="additional-btn"> <a href="#" data-toggle="tooltip" data-original-title="Help"><i class="fa fa-question-circle fa-lg"></i></a> </div>
			</div>
			<div class="widget-content padding">
				<ul id="demo2" class="nav nav-tabs">
					<li class="active"><a href="#Inprocess" data-toggle="tab"><spring:message code="" text="LOI Details" /></a></li>
				</ul>
				<div class="tab-content tab-boxed">
					<div class="tab-pane fade active in" id="Inprocess">
						<div class="error-div alert alert-danger alert-dismissible" style="display:none;" id="errorDivDeptMas"></div>
								<div id="LoiDiv">
									<table id="loigrid"></table>
									<div id="loipagered"></div> 									
								</div>
                      </div>
					
				 </div>
			</div>
		</div>
	</div>
</div>

