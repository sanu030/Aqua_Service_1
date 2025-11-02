$(document).ready(
		function() {
			$("#comments").val("OK")
			var cntConnection = $('#tbl2 tr').length - 1;
			
			

			$("#addConnection").click(
					function() {

						var count = cntConnection - 1;
						//Enhancement #101636
						/*if ($('#consumerNo' + count).val() != '') {*/
							var srNo = +cntConnection + 1;
							var row = '<td><input type="text" class="form-control" name="" id="SrNo' + cntConnection + '" value="' + srNo + '" readonly="true" ></input></td>'
									+ '<td><input type="text" class="form-control" name="linkDetails[' + cntConnection + '].lcOldccn" maxlength="10" id="consumerNo' + cntConnection
									+ '" onblur="getData(' + cntConnection + ')" ></input></td>' + '<td><input type="text" class="form-control" name="linkDetails[' + cntConnection
									+ '].secretoryName" id="secretory' + cntConnection + '" readonly="true"></input></td>' + '<td><input type="text" class="form-control" name="linkDetails['
									+ cntConnection + '].caseNo" id="caseNo' + cntConnection + '" readonly="true"></input></td>' + '<td><input type="text" class="form-control" name="linkDetails['
									+ cntConnection + '].folioNo" id="folioNo' + cntConnection + '" readonly="true"></input></td>' + '<td><input type="text" class="form-control" name="linkDetails['
									+ cntConnection + '].ccnStatus" id="ccnStatus' + cntConnection + '" readonly="true"></input></td>'
									+ '<td><input type="text" class="form-control" name="linkDetails[' + cntConnection + '].act" id="act' + cntConnection + '" readonly="true"></input></td>'
									+ '<td><input type="text" class="form-control" name="linkDetails[' + cntConnection + '].rate" id="rate' + cntConnection + '" readonly="true"></input></td>'
									+ '<td><input type="text" class="form-control" name="linkDetails[' + cntConnection + '].osAmount" id="osBill' + cntConnection + '" readonly="true"></input></td>'
									+ '<td><input type="text" class="form-control" name="linkDetails[' + cntConnection + '].meterSize" id="metersize' + cntConnection
									+ '" readonly="true"></input></td>' + '<td><input type="text" class="form-control" name="linkDetails[' + cntConnection + '].ccnSize" id="ccnSize' + cntConnection
									+ '" readonly="true"></input></td>' + '<td><input type="text" class="form-control" name="linkDetails[' + cntConnection + '].billDate" id="billdate' + cntConnection
									+ '" readonly="true"></input></td>' + '<td><input  type="text" class="form-control" name="linkDetails[' + cntConnection + '].fileStatus"  id="fileStatus'
									+ cntConnection + '" ></input></td>';
							$('#tbl2 tr').last().after(
									'<tr id="row' + cntConnection + '" class="appendableClass">' + row
											+ '<td><a data-toggle="tooltip" data-placement="top" title="" class="btn btn-danger btn-sm"  id="deleteConnection" onclick="removeConnection('
											+ cntConnection + ')"><i class="fa fa-trash"></i></a></td></tr>');
							cntConnection++;
							reorderConnection();
						/*} else {
							showErrormsgboxTitle("Connection No. Should not be empty before adding new row");
						}*/
					});
			
			$(".msremark").each(function(i) {
				getData(i);
			});
			
			reOrderTabIdMisuse('.misuseClass');
			
			var radioValuemis = $("input[name='processFourDTO.misusewater']:checked").val();
			if(radioValuemis==='Y'){
				$("#misuseDiv").show();
			}else{
				$("#misuseDiv").hide();
			}
			
			$(".misuseclasss").click(function() {
				var radioValueSel = $("input[name='processFourDTO.misusewater']:checked").val();
				if(radioValueSel==='Y'){
					$("#misuseDiv").show();
				}else{
					$("#misuseDiv").hide();
				}
			});
			
			
			var radioValuefraud = $("input[name='processFourDTO.fraudulentwater']:checked").val();
			if(radioValuefraud==='Y'){
				$("#fraudDiv").show();
			}else{
				$("#fraudDiv").hide();
			}
			
			$(".fraudClass").click(function() {
				var radioValueSel = $("input[name='processFourDTO.fraudulentwater']:checked").val();
				if(radioValueSel==='Y'){
					$("#fraudDiv").show();
				}else{
					$("#fraudDiv").hide();
				}
			});

			

		});

function viewApplication() {
	var appId = $('#appId').val();
	var requestData = {
		'applicationNumber' : appId
	}
	var returnData = __doAjaxRequest('NoDuesApplicationForm.html?getApplicationData', 'POST', requestData, false, 'html');
	openPopupWithResponse(returnData);
}

function addRow() {

	var count = cntConnection - 1;
	/*if ($('#consumerNo' + count).val() != '') {*/
		var srNo = +cntConnection + 1;
		var row = '<td><input type="text" class="form-control" name="" id="SrNo' + cntConnection + '" value="' + srNo + '" readonly="true" ></input></td>'
				+ '<td><input type="text" class="form-control" name="linkDetails[' + cntConnection + '].lcOldccn" maxlength="10" id="consumerNo' + cntConnection + '" onblur="getData(' + cntConnection
				+ ')" ></input></td>' + '<td><input type="text" class="form-control" name="linkDetails[' + cntConnection + '].secretoryName" id="secretory' + cntConnection
				+ '" readonly="true"></input></td>' + '<td><input type="text" class="form-control" name="linkDetails[' + cntConnection + '].caseNo" id="caseNo' + cntConnection
				+ '" readonly="true"></input></td>' + '<td><input type="text" class="form-control" name="linkDetails[' + cntConnection + '].folioNo" id="folioNo' + cntConnection
				+ '" readonly="true"></input></td>' + '<td><input type="text" class="form-control" name="linkDetails[' + cntConnection + '].ccnStatus" id="ccnStatus' + cntConnection
				+ '" readonly="true"></input></td>' + '<td><input type="text" class="form-control" name="linkDetails[' + cntConnection + '].act" id="act' + cntConnection
				+ '" readonly="true"></input></td>' + '<td><input type="text" class="form-control" name="linkDetails[' + cntConnection + '].rate" id="rate' + cntConnection
				+ '" readonly="true"></input></td>' + '<td><input type="text" class="form-control" name="linkDetails[' + cntConnection + '].osAmount" id="osBill' + cntConnection
				+ '" readonly="true"></input></td>' + '<td><input type="text" class="form-control" name="linkDetails[' + cntConnection + '].meterSize" id="metersize' + cntConnection
				+ '" readonly="true"></input></td>' + '<td><input type="text" class="form-control" name="linkDetails[' + cntConnection + '].ccnSize" id="ccnSize' + cntConnection
				+ '" readonly="true"></input></td>' + '<td><input type="text" class="form-control" name="linkDetails[' + cntConnection + '].billDate" id="billdate' + cntConnection
				+ '" readonly="true"></input></td>' + '<td><input  type="text" class="form-control" name="linkDetails[' + cntConnection + '].fileStatus"  id="fileStatus' + cntConnection
				+ '" readonly="true"></input></td>';
		$('#tbl2 tr').last().after(
				'<tr id="row' + cntConnection + '" class="appendableClass">' + row
						+ '<td><a data-toggle="tooltip" data-placement="top" title="" class="btn btn-danger btn-sm"  id="deleteConnection" onclick="removeConnection(' + cntConnection
						+ ')"><i class="fa fa-trash"></i></a></td></tr>');
		cntConnection++;
		reorderConnection();
	/*} else {
		showErrormsgboxTitle("Connection No. Should not be empty before adding new row");
	}*/

}

function printdiv(printpage) {
	var headstr = "<html><head><title></title><link href='assets/css/style-responsive.css' rel='stylesheet' type='text/css' /><link href='assets/css/style.css' rel='stylesheet' type='text/css' /></head><body>";
	var footstr = "</body>";
	var newstr = document.all.item(printpage).innerHTML;
	var oldstr = document.body.innerHTML;
	document.body.innerHTML = headstr + newstr + footstr;
	window.print();
	document.body.innerHTML = oldstr;
	$(document).ready(
			function() {

				var cntConnection = $('#tbl2 tr').length - 1;
				$("#addConnection").click(
						function() {
							var count = cntConnection - 1;
							/*if ($('#consumerNo' + count).val() != '') {*/
								var srNo = +cntConnection + 1;
								var row = '<td><input type="text" class="form-control" name="" id="SrNo' + cntConnection + '" value="' + srNo + '" readonly="true" ></input></td>'
										+ '<td><input type="text" class="form-control" name="linkDetails[' + cntConnection + '].lcOldccn" maxlength="10" id="consumerNo' + cntConnection
										+ '" onblur="getData(' + cntConnection + ')" ></input></td>' + '<td><input type="text" class="form-control" name="linkDetails[' + cntConnection
										+ '].secretoryName" id="secretory' + cntConnection + '" readonly="true"></input></td>' + '<td><input type="text" class="form-control" name="linkDetails['
										+ cntConnection + '].caseNo" id="caseNo' + cntConnection + '" readonly="true"></input></td>' + '<td><input type="text" class="form-control" name="linkDetails['
										+ cntConnection + '].folioNo" id="folioNo' + cntConnection + '" readonly="true"></input></td>'
										+ '<td><input type="text" class="form-control" name="linkDetails[' + cntConnection + '].ccnStatus" id="ccnStatus' + cntConnection
										+ '" readonly="true"></input></td>' + '<td><input type="text" class="form-control" name="linkDetails[' + cntConnection + '].act" id="act' + cntConnection
										+ '" readonly="true"></input></td>' + '<td><input type="text" class="form-control" name="linkDetails[' + cntConnection + '].rate" id="rate' + cntConnection
										+ '" readonly="true"></input></td>' + '<td><input type="text" class="form-control" name="linkDetails[' + cntConnection + '].osAmount" id="osBill'
										+ cntConnection + '" readonly="true"></input></td>' + '<td><input type="text" class="form-control" name="linkDetails[' + cntConnection
										+ '].meterSize" id="metersize' + cntConnection + '" readonly="true"></input></td>' + '<td><input type="text" class="form-control" name="linkDetails['
										+ cntConnection + '].ccnSize" id="ccnSize' + cntConnection + '" readonly="true"></input></td>'
										+ '<td><input type="text" class="form-control" name="linkDetails[' + cntConnection + '].billDate" id="billdate' + cntConnection
										+ '" readonly="true"></input></td>' + '<td><input  type="text" class="form-control" name="linkDetails[' + cntConnection + '].fileStatus"  id="fileStatus'
										+ cntConnection + '" readonly="true"></input></td>';
								$('#tbl2 tr').last().after(
										'<tr id="row' + cntConnection + '" class="appendableClass">' + row
												+ '<td><a data-toggle="tooltip" data-placement="top" title="" class="btn btn-danger btn-sm"  id="deleteConnection" onclick="removeConnection('
												+ cntConnection + ')"><i class="fa fa-trash"></i></a></td></tr>');
								cntConnection++;
								reorderConnection();
							/*} else {
								showErrormsgboxTitle("Connection No. Should not be empty before adding new row");
							}*/
						});

			});
	return false;
}

function saveMsRemark(element) {
	return saveOrUpdateForm(element, "Your application for new Water connection saved successfully!", 'AdminHome.html', 'saveMsRemark');
	
}

function getData(index) {
	var data = $("#consumerNo" + index).val();

	var connectionLocID = $("#connectionLocID").val();

	var requestUrl = "MsRemark.html?serachWaterConnectionData";

	var requestData = {
		"csCcn" : data
	};

	var ajaxResponse = __doAjaxRequest(requestUrl, 'POST', requestData, false, 'json');
	if (ajaxResponse) {
		if (ajaxResponse.lcOldccn == '' || ajaxResponse.lcOldccn == null || ajaxResponse.lcOldccn == 'undefined') {
			$("#secretory" + index).val('');
			$("#folioNo" + index).val('');
			$("#osBill" + index).val('');
			$("#metersize" + index).val('');
			$("#ccnSize" + index).val('');
			$("#billdate" + index).val('');
			$("#consumerNo" + index).val('');
			$("#caseNo" + index).val('');
			$("#ccnStatus" + index).val('');
			$("#act" + index).val('');
			$("#rate" + index).val('');
			$("#fileStatus"+ index).val('');	
			showErrormsgboxTitle("Please enter valid CCN No.");
		} else if (connectionLocID != ajaxResponse.csIdn.locId) {
			$("#secretory" + index).val('');
			$("#folioNo" + index).val('');
			$("#osBill" + index).val('');
			$("#metersize" + index).val('');
			$("#ccnSize" + index).val('');
			$("#billdate" + index).val('');
			$("#consumerNo" + index).val('');
			$("#caseNo" + index).val('');
			$("#ccnStatus" + index).val('');
			$("#act" + index).val('');
			$("#rate" + index).val('');
			$("#fileStatus"+ index).val('');	
			showErrormsgboxTitle("Please enter CCN No. of same ward");
		} else {
			$("#secretory" + index).attr("value", ajaxResponse.secretoryName);
			$("#secretory" + index).attr("value", ajaxResponse.secretoryName);
			$("#folioNo" + index).attr("value", ajaxResponse.folioNo);
			$("#osBill" + index).attr("value", ajaxResponse.osAmount);
			$("#metersize" + index).attr("value", ajaxResponse.meterSize);
			$("#ccnSize" + index).attr("value", ajaxResponse.ccnSize);
			$("#billdate" + index).attr("value", ajaxResponse.billDate);
			$("#consumerNo" + index).attr("value", ajaxResponse.lcOldccn);
			$("#caseNo" + index).attr("value", ajaxResponse.csIdn.csCaseN);
			$("#ccnStatus" + index).attr("value", ajaxResponse.csIdn.csCcnStatus);
			$("#act" + index).attr("value", ajaxResponse.csIdn.sectionDesc);
			$("#rate" + index).attr("value", ajaxResponse.csIdn.rateCode);
			$("#connectionLocID").attr("value", connectionLocID);
			$("#fileStatus"+ index).attr("value", ajaxResponse.fileStatus);			
			$("#addConnection").click(function() {
				addRow();
			});
		}

	}

}

function deleteEntry(tableId, obj, ids) {
	if (ids != "1") {
		deleteTableRow(tableId, obj, ids, false);
	}
}


function yearLength(){
	var frmdateFields = $('.dateClass');
	frmdateFields.each(function () {    	
            var fieldValue = $(this).val();
            if (fieldValue.length > 10) {
                    $(this).val(fieldValue.substr(0, 10));
            }
    })
}


function getConnectionDetails(index){
	var requestData = {
			"conNumber":$("#misuseCcn"+index).val(),
	};
  	var URL = 'NoDuesChargesCalculator.html?serachWaterConnectionData';
  	var	 ajaxResponse =__doAjaxRequest(URL,'POST',requestData, false,'json');
  	if(ajaxResponse){
		$("#misuseMrbfolio"+index).val(ajaxResponse.folioNo);
		$("#misuseUsepermit"+index).val(ajaxResponse.trm1);
		$("#misuseConnsize"+index).val(ajaxResponse.ccnSize);
	}
}
function fetchMiuseCharge(index){
	
	var amount=0;
	var rule=$("#misuseWcr"+index).val();
	var rate=0;
	var requestData = {
			"wcRule":rule,
			"fromDate":$("#fromDate"+index).val(),
			"toDate":$("#toDate"+index).val(),
			"dischargeCapacity":$("#misuseConsump"+index).val(),
			"chargeFor":'MUS'
	};
  	var URL = 'NoDuesChargesCalculator.html?calculateMisuseFraudCharge';
  	var	 ajaxResponse =__doAjaxRequest(URL,'POST',requestData, false,'json');
  	$.each( ajaxResponse, function( key, value ) {
  		amount+=+value;
  		rate+=+key;
  	});
  	$("#misuseAmount"+index).val(amount);
  	$("#misuseApprate"+index).val(rate);
  	misusetotalAmount();
}

function fetchMiuseChargeAsPerRate(index){
	
	var amount=0;
	var rule=$("#misuseWcr"+index).val();
	var rate=0;
	var requestData = {
			"fromDate":$("#fromDate"+index).val(),
			"toDate":$("#toDate"+index).val(),
			"dischargeCapacity":$("#misuseConsump"+index).val(),
			"chargeFor":'MUS',
			"rate" : $("#misuseApprate" + index).val()
	};
  	var URL = 'NoDuesChargesCalculator.html?calculateMisuseFraudChargeAmount';
  	var	 ajaxResponse =__doAjaxRequest(URL,'POST',requestData, false,'json');  
  	if(ajaxResponse != null && ajaxResponse != "Internal Server Error."){
  	$("#EWC"+index).val(ajaxResponse);
  	$("#ESC"+index).val(Math.round(ajaxResponse*0.7));
  	}
  	$("#misuseAmount"+index).val(+$("#EWC"+index).val() + +$("#ESC"+index).val());
  	misusetotalAmount();
}

function fetchFraudCharge(){	
	var amount=0;
	var NoOfDisc=$("#NoOfDisc").val();
	var rate=0;
	var requestData = {
			"NoOfDisc":NoOfDisc,
			"fromDate":$("#fromDate").val(),
			"rate":$("#rate").val(),
			"toDate":$("#toDate").val(),
			"dischargeCapacity":$("#frudDischarge").val(),
			"chargeFor":'FDC'
	};
  	var URL = 'NoDuesChargesCalculator.html?calculateMisuseFraudCharge';
  	var	 ajaxResponse =__doAjaxRequest(URL,'POST',requestData, false,'json');
  	$.each( ajaxResponse, function( key, value ) {
  		amount+=+value;
  		rate+=+key;
  	});
  	$("#frudAmount").val(amount);
  	$("#frudApplicablerate").val(rate);
}

function fetchFraudCharge(index){	
	
	var amount=0;
	var rate=$("#frudApplicablerate_"+index).val();
	var NoOfDisc=$("#NoOfDisc_"+index).val();
	var fromDate=$("#fromDate_"+index).val();
	var toDate=$("#toDate_"+index).val();
	var dischargeCapacity=$("#frudDischarge_"+index).val();
	
	if(!(rate == "" || NoOfDisc == "" || fromDate == "" || toDate == "" || dischargeCapacity == "")){
		
	var requestData = {
			"NoOfDisc":NoOfDisc,
			"fromDate":fromDate,
			"toDate":toDate,
			"rate":rate,
			"dischargeCapacity":dischargeCapacity,
			"chargeFor":'FDC'
	};
  	var URL = 'NoDuesChargesCalculator.html?calculateMisuseFraudCharge';
  	var	 ajaxResponse =__doAjaxRequest(URL,'POST',requestData, false,'json');
  	$.each( ajaxResponse, function( key, value ) {
  		amount+=+value;
  		// rate+=+key;
  	});
  	$("#frudAmount_"+index).val(amount);
  	// $("#frudApplicablerate_"+index).val(rate);
	}
	
}

function misusetotalAmount(){
	var finalTotal=0;
		var data=$(".misusetotalAmount");
		for(var i = 0; i < data.length; i++){
			finalTotal=+finalTotal + +$(data[i]).val();
		}
	$("#misuseTotalValue").val(finalTotal);
}
function setTotalAmountToPAy(){
	var finalTotal=0;
	var data=$(".totalChargesForPay");
	for(var i = 0; i < data.length; i++){
		finalTotal=+finalTotal + +$(data[i]).val();
	}
	$("#totalAmountToPAy").val(finalTotal);
}

function addMisuse(){
	
	$(".datepicker").datepicker("destroy");
	var content =	$("#misuse").find('tr:eq(1)').clone();
	content.find("select").val('0');
	content.find("input:text").val('');
	$("#misuse").append(content);
	reOrderTabIdMisuse('.misuseClass');  
	
	$('.datepicker').datepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		changeYear : true
	});
}


function reOrderTabIdMisuse(classNameSecond) {
	
		$(classNameSecond).each(function(i) {
			$(this).closest("tr").attr("id", "misuserow" +(i));
			 $(this).find("p:eq(0)").attr("id", "srno"+i).html(i+1);
			   
			   $(this).find("input:text:eq(0)").attr("id", "misuseCcn"+(i)).attr("name", "processFourDTO.misuse[" + (i) + "].misuseCcn").attr("onblur", "getConnectionDetails("+(i) + ")");
			   $(this).find("input:text:eq(1)").attr("id", "misuseConnsize"+(i)).attr("name", "processFourDTO.misuse[" + (i) + "].misuseConnsize");
			   $(this).find("input:text:eq(2)").attr("id", "misuseMrbfolio"+(i)).attr("name", "processFourDTO.misuse[" + (i) + "].misuseMrbfolio");
			   $(this).find("input:text:eq(3)").attr("id", "misuseUsepermit"+(i)).attr("name", "processFourDTO.misuse[" + (i) + "].misuseUsepermit");
			   $(this).find("input:text:eq(4)").attr("id", "misuseConsump"+(i)).attr("name", "processFourDTO.misuse[" + (i) + "].misuseConsump");
			   $(this).find("input:text:eq(5)").attr("id", "fromDate"+(i)).attr("name", "processFourDTO.misuse[" + (i) + "].fromDate");
			   $(this).find("input:text:eq(6)").attr("id", "toDate"+(i)).attr("name", "processFourDTO.misuse[" + (i) + "].toDate");					   			   
			   $(this).find("input:text:eq(7)").attr("id", "misuseWcr"+i).attr("name",  "processFourDTO.misuse[" + (i) + "].misuseWcr");
			   $(this).find("input:text:eq(8)").attr("id", "misuseWcrProposed"+i).attr("name",  "processFourDTO.misuse[" + (i) + "].misuseWcrProposed");			   
			   $(this).find("input:text:eq(9)").attr("id", "misuseApprate"+(i)).attr("name", "processFourDTO.misuse[" + (i) + "].misuseApprate").attr("onblur", "fetchMiuseChargeAsPerRate("+(i) + ")");		   
			   $(this).find("input:text:eq(10)").attr("id", "EWC"+(i)).attr("name", "processFourDTO.misuse[" + (i) + "].waterCharge");			   
			   $(this).find("input:text:eq(11)").attr("id", "ESC"+(i)).attr("name", "processFourDTO.misuse[" + (i) + "].sewarageCharge");
			   $(this).find("input:text:eq(12)").attr("id", "misuseAmount"+(i)).attr("name", "processFourDTO.misuse[" + (i) + "].misuseAmount");			   
			   $(this).find("input:text:eq(13)").attr("id", "misuseRemark"+(i)).attr("name", "processFourDTO.misuse[" + (i) + "].misuseRemark");
			   $(this).find("a:eq(0)").attr("id", "deletemisuse"+i);
			   $(this).find("#deletemisuse"+i).attr("onclick", "removeMisuse("+(i) + ")");
		});
		misusetotalAmount();
}

function removeMisuse(index){
	$(".datepicker").datepicker("destroy");
	
	if($('#misuse tr').size()>2){
	$("#misuserow"+index).remove();
	reOrderTabIdMisuse('.misuseClass');
}else{
	var msg="can not remove";
	showErrormsgboxTitle(msg);
}
	
	
	$('.datepicker').datepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		changeYear : true
	});
}
