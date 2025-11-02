<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>

<link href="css/menu/ui.dynatree.css" rel="stylesheet" type="text/css">
<script type="text/javascript" src="js/menu/jquery.dynatree.js"></script>

<script>
	function getData(connectionNumber, csIdn) {
		var requestUrl = "EditMeterReading.html?getFamilyIndividualData";
		
		//var requestData = __serializeForm("#meterReadingForm");
		var requestData = {
			"csCcn" : connectionNumber,
			"csIdn" : csIdn
		};

		var ajaxResponse = __doAjaxRequest(requestUrl, 'POST', requestData,
				false, 'json');
		
		$("#folio").val(ajaxResponse.folio);
		$("#csccn").val(connectionNumber);
		$("#lastMtrRead").val(ajaxResponse.cmrPrevRdg);
		$("#prevMtrStatus").val(ajaxResponse.prevMtrStatus);
		$("#gapCode").val(ajaxResponse.prevGap);
		$("#prevDate").val(ajaxResponse.prevDate);
		$("#cutRestoreFlag").val(ajaxResponse.cutRestoreFlag);

		$("#mrdMtrread").val(ajaxResponse.mtrRead);
		$("#mtrStatus").val(ajaxResponse.cpdMetStatus);

		$("#cmrNoOfDays").val(ajaxResponse.cmrNoOfDays);
		$("#cmrConsumption").val(ajaxResponse.cmrConsumption);
		$("#cpdGap").val(ajaxResponse.cpdGap);
		$("#waterCharges").val(ajaxResponse.waterCharges);
		$("#gapCode").val(ajaxResponse.prevGap);
		$("#extraConsumption").val(ajaxResponse.extraConsumption);
		
		$("#orgnlMtrRead").val(ajaxResponse.cmrLstRdg);
		$("#orgnlMtrStatus").val(ajaxResponse.cpdMetStatus1);		
		$("#mrdDate").val(ajaxResponse.cmrLstDate);
		$("#orgnlMrdDate").val(ajaxResponse.cmrLstReadingDate);
		
		
		 $("#proceed").show();
		 
		 if(ajaxResponse.selectedFlag==='S'){
		 $("#proceed").hide();
		 $("#mrdMtrread").prop("readonly", true);
		 $("#mtrStatus").prop('disabled', true);
		 
		 }else{
		 $("#proceed").show();
		 $("#mrdMtrread").prop("readonly", false);
		 $("#mtrStatus").prop("disabled", false);
		 } 

		var mtrStatus = ajaxResponse.meterType;
		var cutflag = ajaxResponse.cutRestoreFlag;
		
		if (mtrStatus === 'NMR' || cutflag === 'C' || cutflag === 'P') {
			//$("#mtrStatus").prop("disabled", true);
			$("#mtrStatus").val(ajaxResponse.cpdMetStatus);
		} else {
			//$("#mtrStatus").prop("disabled", false);
		}
		if (ajaxResponse.cofFlag === 'COF' || mtrStatus === 'NMR') {
			$("#mrdMtrread").val(ajaxResponse.mtrRead);
			//$("#mrdMtrread").prop("readonly", true);			
		} else {
			//$("#mrdMtrread").prop("readonly", false);
		}
		
		if (ajaxResponse.meterStatus == 'MOK' || ajaxResponse.meterStatus == 'MOT' || ajaxResponse.meterStatus == 'COF') {
			$("#c01Flag").prop("checked",false);	
			$("#c01Flag").attr("disabled", true);
		}else{			
			$("#c01Flag").prop("checked", false);	
			$("#c01Flag").attr("disabled", false);			
		}
		
		$("#orgnlC01Flag").val(ajaxResponse.c01Flag1);		
		$("#saveFAmily").hide();
		var errorList = [];
		if (ajaxResponse.waterCharges == null) {
			proceedDisable();
			errorList.push(getLocalMessage("Meter Reading is not Done"));
		}

		if (ajaxResponse.authMsg == 'Y') {
			proceedDisable();
			errorList.push(getLocalMessage("Meter Edit is Not Possible"));
		} 
		if (errorList.length > 0) {
			$("#errorDiv").show();
			displayErrorsOnPage(errorList);
		} else {
			$("#errorDiv").hide();
		}

	}
function proceedDisable() {
		
		$("#proceed").hide();
		$("#mrdMtrread").prop("readonly", true);
		$("#mtrStatus").prop('disabled', true);
	} 
	function setFlagForC01Check(id) {  //Function added for family connection to get the dynamic C01 value from UI
		var c01CheckId = id;
		var isChecked = $("#" + c01CheckId).is(":checked");
		if (isChecked) {
			$("#" + c01CheckId).val("Y");
		} else {
			$("#" + c01CheckId).val("N");
		}
	}

	function vieAndProceed() {
		

		var errorList = [];
		var index = 0;
		/* if (Math.trunc($("#orgnlMtrRead").val()) == $("#mrdMtrread").val()
				&& $("#orgnlMtrStatus").val() == $("#mtrStatus").val()
				&& $.datepicker.formatDate('dd/mm/yy', new Date(parseInt($(
						"#orgnlMrdDate").val()))) == $("#mrdDate").val()
				&& (($("#c01Flag").prop("checked") == true && $("#orgnlC01Flag")
						.val() == 'Y') || ($("#c01Flag").prop("checked") == false && $(
						"#orgnlC01Flag").val() == 'N'))) {
			errorList[index] = "No Changes Detected";
		} // Defect. #72446 :NO CHANGES DETECTED SYSTEM ERROR SHOWS(as Data is updated by backend) */

		if (errorList.length == 0) {
			var csIdn = $('#hiddenCsidn').val();

			$("#errorDiv").html('');
			$("#errorDiv").hide();

			var errMsg = '<ul>';
			var errMsg = '<button type="button" class="close" aria-label="Close" src="css/images/close.png" onclick="closeOutErrBox()"><span aria-hidden="true">&times;</span></button><ul>';
			var requestUrl = "EditMeterReading.html?proceedFamilyCalculation";
			var mtrStatus = $("#mtrStatus").val();
			var reading = $("#mrdMtrread").val();
			var date = $("#mrdDate").val();
			var c01Flag  = $("#c01Flag").val();

			if (mtrStatus == null || mtrStatus == 0 || reading == null || reading == '' || date == null || date == '') {
				errMsg += '<li><i class="fa fa-exclamation-circle"></i>  Please enter all required fields </li>';
				$("#errorDiv").html(errMsg);
				$("#errorDiv").show();
				$("html, body").animate({
					scrollTop : 0
				}, "slow");
			}

			else {
				var requestData = {
					"csIdn" : csIdn,
					"mtrStatus" : mtrStatus,
					"reading" : reading,
					"readingDate" : date,
					"c01Flag":c01Flag
				};
				var ajaxResponse = __doAjaxRequest(requestUrl, 'POST', requestData, false, 'json');
				if (ajaxResponse) {
					var a = true;

					$.each(ajaxResponse.error, function(index) {
						a = false;
						errMsg += '<li><i class="fa fa-exclamation-circle"></i> &nbsp;' + ajaxResponse.error[index] + '</li>';
					});
					errMsg += '</ul>';
					if (a) {
						$("#cmrNoOfDays").val(ajaxResponse.cmrNoOfDays);
						$("#cmrConsumption").val(ajaxResponse.cmrConsumption);
						$("#cpdGap").val(ajaxResponse.cpdGap);
						$("#waterCharges").val(ajaxResponse.waterCharges);
						$("#gapCode").val(ajaxResponse.prevGap);
						$("#extraConsumption").val(ajaxResponse.extraConsumption);
						$("#saveFAmily").show();
					} else {
						$("#errorDiv").html(errMsg);
						$("#errorDiv").show();
						$("html, body").animate({
							scrollTop : 0
						}, "slow");
					}
				}
			}
		} else {
			showVendorError(errorList);
		}

	}

	function saveDataFamily() {
		
		var csIdn = $('#hiddenCsidn').val();
		var requestUrl = "MeterReading.html?saveReadingAndBill";
		var isupdated = 'true';
		var requestData = {
			"csIdn" : csIdn,
			"isupdated" : isupdated
		};
		var ajaxResponse = __doAjaxRequest(requestUrl, 'POST', requestData, false, 'json');

		if (ajaxResponse) {
			$("#saveFAmily").hide();
			$("#proceed").hide();
		}
	}
	function viewDetailsFamily() {
		var csCcn = $('#hiddenCsccn').val();

		viewDetails(csCcn);
	}

	$(function() {
		$("#mtrStatus").change(function() {
			var element = $(this);
			var meterStatus = $('option:selected', this).attr('code');
			;
			if (meterStatus == 'MOK' || meterStatus == 'MOT') {
				$("#c01Flag").prop("checked", false);
				$("#c01Flag").attr("disabled", true);
			} else {
				$("#c01Flag").attr("disabled", false);
			}

		});
	});
</script>
<ul>
	<c:forEach var="node" items="${node}" varStatus="status">

		<li id="${node.csIdn}" class="folder">
			<!-- <div class="table-responsive max-height-300 padding-top-10"> -->
			<!-- <div class="panel panel-default">
							<div class="panel-heading">
								<h4 class="panel-title"> --> <a target="${node.csIdn}"
			href="${node.csCcn}"
			onclick="getData('${node.csCcn}','${node.csIdn}');"> <spring:message
					code="" text="${node.csCcn}(${node.csCcnStatus})" />
		</a> <%-- 	</h4>
							</div>
							
							<div id="waterconnectiondetails${node.csIdn}" class="panel-collapse collapse">
								<div class="panel-body"> --%> <!-- </div> --> <!-- 		</div>
							</div>
							</div>
							 --> <c:set value="${node.parentList}" var="node" scope="request" />
			<jsp:include page="EditFamilyMeterReading.jsp"></jsp:include>
		</li>
	</c:forEach>
</ul>
