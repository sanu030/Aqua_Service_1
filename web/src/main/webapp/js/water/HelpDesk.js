$(document).ready(function() {

/*	if ($("#helpDeskFlag").val() == "N") {
		$("#selectHideShow1").hide();
	} else if ($("#helpDeskFlag").val() == "Y") {
		$("#selectHideShow1").show();
	}
*/
	if ($("#helpDeskFlag").val() == "N") {
		$("#selectHideShow1").hide();
		$(".consumerNameSearch").hide();
		
	} else if ($("#helpDeskFlag").val() == "Y") {
		
		$("#selectHideShow1").show();
		$(".consumerNameSearch").hide();
		
	}
	$('.datepicker').each(function() {
		var fieldValue = $(this).val();
		if (fieldValue.length > 10) {
			$(this).val(fieldValue.substr(0, 10));
		}
	})
	
	hideNewRecord();

	removeTimeInDate();

	$("#tree").dynatree({
		checkbox : false,
		selectMode : 1,
		isFolder : false,
		minExpandLevel : 1,
		activeVisible : true,
		onSelect : function(select, node) {
			var ccn = node.data.title;
			getFamilyConnDetails(ccn);
			$("#contentpanel").html(node.data.title);
		},
		onActivate : function(node) {
			node.select(true);
		},
		autoCollapse : false
	});

	$("#connectionListByName").dataTable({
		"oLanguage" : {
			"sSearch" : ""
		},
		"order" : [ [ 1, "desc" ] ],
		"aLengthMenu" : [ [ 5, 10, 15, -1 ], [ 5, 10, 15, "All" ] ],
		"iDisplayLength" : 5,
		"bInfo" : true,
		"lengthChange" : true,
	});
});

function removeTimeInDate() {
	var installationDate = $('#installationDate');
	installationDate.each(function() {
		var fieldValue = $(this).val();
		if (fieldValue.length > 10) {
			$(this).val(fieldValue.substr(0, 10));
		}
	});

	var connectionCutOffDate = $('#connectionCutOffDate');
	connectionCutOffDate.each(function() {
		var fieldValue = $(this).val();
		if (fieldValue.length > 10) {
			$(this).val(fieldValue.substr(0, 10));
		}
	});

	var connectionCutOffDate1 = $('#connectionCutOffDate1');
	connectionCutOffDate1.each(function() {
		var fieldValue = $(this).val();
		if (fieldValue.length > 10) {
			$(this).val(fieldValue.substr(0, 10));
		}
	});

}

function hideNewRecord() {

	if ($("#oldNewConnFlag").val() == "Y") {
		$("#familyId").hide();
		$("#meterid").hide();
		$("#meterReadingId").hide();
		$("#billdetid").hide();
		$("#receiptdetid").hide();
		$("#depositid").hide();
		$("#adjustmentid").hide();
		$("#showOldConnectionNote").show();
	} else {
		$("#showOldConnectionNote").hide();
	}
}
function hideShowDetails() {

	$("#family_connection").hide();
	$("#meter_details").hide();
	$("#meter_reading_details").hide();
	$("#bill_details").hide();
	$("#receipt_details").hide();
	$("#depositeAndRefund_details").hide();
}
function getConsumerDetails(element) {
	var requestFor=$("#connAndCsNameFlag").val();
	if(requestFor=='C'){
		var conNumber = $("#csCcn").val();
		var conNo = conNumber.trim();
		var URL = 'HelpDesk.html?getConsumerDetails';
		var requestData = {
			'conNo' : conNo
		}
		var divName = '.content-page';
		var ajaxResponse = doAjaxLoading(URL, requestData, 'html', divName);
		$(divName).removeClass('ajaxloader');
		$(divName).html(ajaxResponse);
		$("#csCcn").val(conNo);
		$("#family_connection").hide();
		// $("#meter_details").hide();
		$("#meter_reading_details").hide();
		prepareTags();

		if ($("#helpDeskFlag").val() == "N") {
			$("#selectHideShow1").hide();
		} else if ($("#helpDeskFlag").val() == "Y") {
			$("#selectHideShow1").show();
		}
		hideShowMeterDetails();
	
	}else if(requestFor=='N'){
		var errorList = [];
		var ccnConsumerAddress = $("#ccnConsumerAddress").val();
		if (ccnConsumerAddress == null || ccnConsumerAddress == "0"
			|| ccnConsumerAddress == "" ) {
		getConsumerListByName();
		}
   
		var ccnConsumerName = $("#ccnConsumerName").val();
		if(ccnConsumerAddress != null && ccnConsumerAddress != "0"
			&& ccnConsumerAddress != ""){
			if(ccnConsumerName == null || ccnConsumerName == "0"
				|| ccnConsumerName == "" ){
			
			}
			if (errorList.length > 0) {
				$("#errorDiv").show();
				displayErrorsOnPage(errorList);
				$("#errorDivId").hide();
			}
		}
		
		if ((ccnConsumerAddress != null && ccnConsumerAddress != "0"
			&& ccnConsumerAddress != "" )) {
			getConsumerListByAddress();
	}
	}

	}
function hideShowMeterDetails() {
	if ($("#meterNonMeter").val() == "Y") {
		$("#meterid").show();
	} else {
		$("#meterid").hide();
	}
}

function getMeterDetailsByMeterId(element) {

	var conNo = $("#csCcn").val();
	var URL = 'HelpDesk.html?getMeterDetail';
	var requestData = {
		'conNo' : conNo
	}
	var divName = '.content-page';
	var ajaxResponse = doAjaxLoading(URL, requestData, 'html', divName);
	$(divName).removeClass('ajaxloader');
	$(divName).html(ajaxResponse);
	$("#consumer_details").removeClass("in");
	$("#meter_reading_details").hide();
	$("#family_connection").hide();

	prepareTags();
}
function getMeterReadingDetails(element) {

	$("#validationerrordiv").hide();
	var conNo = $("#csCcn").val();
	var URL = 'HelpDesk.html?getMeterReadingDetails';
	var requestData = {
		'conNo' : conNo
	}
	var divName = '.content-page';
	var ajaxResponse = doAjaxLoading(URL, requestData, 'html', divName);
	$(divName).removeClass('ajaxloader');
	$(divName).html(ajaxResponse);
	$("#consumer_details").removeClass("in");
	$("#meter_details").hide();
	$("#family_connection").hide();

	prepareTags();
	$("#searchMeterReading").dataTable({
		"oLanguage" : {
			"sSearch" : ""
		},
		"order" : [ [ 1, "desc" ] ],
		"aLengthMenu" : [ [ 5, 10, 15, -1 ], [ 5, 10, 15, "All" ] ],
		"iDisplayLength" : 5,
		"bInfo" : true,
		"lengthChange" : true,
	});
	hideShowMeterDetails();
}

function getBillDetails(element) {

	var conNo = $("#csCcn").val();
	var URL = 'HelpDesk.html?getBillDetails';
	var requestData = {
		'conNo' : conNo
	}
	var divName = '.content-page';
	var ajaxResponse = doAjaxLoading(URL, requestData, 'html', divName);
	$(divName).removeClass('ajaxloader');
	$(divName).html(ajaxResponse);
	$("#consumer_details").removeClass("in");
	$("#familyConnectionId").hide();
	$("#meter_details").hide();
	$("#meter_reading_details").hide();
	prepareTags();
	
	$("#searchBillDetails")
			.dataTable(
					{
						"footerCallback" : function(row, data, start, end,
								display) {
							var api = this.api(), data;
							var intVal = function(i) {
								return typeof i === 'string' ? i.replace(
										/[\$,]/g, '') * 1
										: typeof i === 'number' ? i : 0;
							};
							// computing column Total of the complete result
							var totalBillAmount = api.column(2, {
								page : 'current'
							}).data().reduce(function(a, b) {
								return intVal(a) + intVal(b);
							}, 0);

							var totalAdditionalCharges = api.column(3, {
								page : 'current'
							}).data().reduce(function(a, b) {
								return intVal(a) + intVal(b);
							}, 0);
							
							var totalSurcharges = api.column(4, {
								page : 'current'
							}).data().reduce(function(a, b) {
								return intVal(a) + intVal(b);
							}, 0);
							
							var totalBalanceAdditionalCharges=api.column(5, {
								page : 'current'
							}).data().reduce(function(a, b) {
								return intVal(a) + intVal(b);
							}, 0);
							
							var totalAdjustmentAmount = api.column(6, {
								page : 'current'
							}).data().reduce(function(a, b) {
								return intVal(a) + intVal(b);
							}, 0);

							var totalRefAdjustmentAmount = api.column(7, {
								page : 'current'
							}).data().reduce(function(a, b) {
								return intVal(a) + intVal(b);
							}, 0);
							var totalAmount = api.column(8, {
								page : 'current'
							}).data().reduce(function(a, b) {
								return intVal(a) + intVal(b);
							}, 0);
							var paidAmount = api.column(9, {
								page : 'current'
							}).data().reduce(function(a, b) {
								return intVal(a) + intVal(b);
							}, 0);
							$(api.column(0).footer()).html('Total');
							$(api.column(2).footer()).html(totalBillAmount);
							$(api.column(3).footer()).html(totalAdditionalCharges);
							$(api.column(4).footer()).html(totalSurcharges);
							
							$(api.column(5).footer()).html(totalBalanceAdditionalCharges);
							$(api.column(6).footer()).html(totalAdjustmentAmount);
							$(api.column(7).footer()).html(totalRefAdjustmentAmount);
							$(api.column(8).footer()).html(totalAmount);
							$(api.column(9).footer()).html(paidAmount);
						},
						"oLanguage" : {
							"sSearch" : ""
						},
						"aLengthMenu" : [ [ 5, 10, 15, -1 ],
								[ 5, 10, 15, "All" ] ],
						"iDisplayLength" : 5,
						"bInfo" : true,
						"lengthChange" : true,
						"aaSorting" : [],

					});
	hideShowMeterDetails();
}


function viewDuplicateBill(element) {

	window.open("HelpDesk.html?getDuplicateBillDetails&bmIdno=" + element,
			"_blank");
}
function viewDuplicateReceipt(element) {

	window.open("HelpDesk.html?getDuplicateReceiptDetails&rmRcptid=" + element,
			"_blank");
}
function viewDuplicatePriorReceipt(element) {

	window.open("HelpDesk.html?getDuplicatePriorReceiptDetails&rmRcptid="
			+ element, "_blank");
}
function getReceiptDetails(element) {

	var conNo = $("#csCcn").val();
	var URL = 'HelpDesk.html?getReceiptDetails';
	var requestData = {
		'conNo' : conNo
	}
	var divName = '.content-page';
	var ajaxResponse = doAjaxLoading(URL, requestData, 'html', divName);
	$(divName).removeClass('ajaxloader');
	$(divName).html(ajaxResponse);
	$("#consumer_details").removeClass("in");
	$("#meter_details").hide();
	$("#meter_reading_details").hide();
	$("#family_connection").hide();
	prepareTags();
	$("#searchReceiptDetails")
			.dataTable(
					{
						"footerCallback" : function(row, data, start, end,
								display) {
							var api = this.api(), data;
							var intVal = function(i) {
								return typeof i === 'string' ? i.replace(
										/[\$,]/g, '') * 1
										: typeof i === 'number' ? i : 0;
							};
							// computing column Total of the complete result
							var a = api.column(2,{page:'current'}).data();
							var b = api.column(0,{page:'current'}).data();
							var dupReceipt=[];
							var receiptAmount =0;
							for (var c = 0; c < b.length; c++) {
								if (!dupReceipt.includes(b[c])) {
									dupReceipt.push(b[c]);
									receiptAmount = receiptAmount + Number(a[c]);
								}
							}
							var billAmount = api.column(5, {
								page : 'current'
							}).data().reduce(function(a, b) {
								return intVal(a) + intVal(b);
							}, 0);
							$(api.column(0).footer()).html('Total');
							$(api.column(2).footer()).html(receiptAmount);
							$(api.column(5).footer()).html(billAmount);

						},

						"oLanguage" : {
							"sSearch" : ""
						},
						// "order" : [ [ 1, "desc" ] ],
						"aLengthMenu" : [ [ 5, 10, 15, -1 ],
								[ 5, 10, 15, "All" ] ],
						"iDisplayLength" : 5,
						"bInfo" : true,
						"lengthChange" : true,
						"aaSorting" : []

					});
	hideShowMeterDetails();
}

function getFamilyConnectionDetails(element) {

	var conNo = $("#csCcn").val();
	var URL = 'HelpDesk.html?getFamilyConnectionLink';
	var requestData = {
		'conNo' : conNo
	}
	var divName = '.content-page';
	var ajaxResponse = doAjaxLoading(URL, requestData, 'html', divName);
	$(divName).removeClass('ajaxloader');
	$(divName).html(ajaxResponse);

	$("#consumer_details").removeClass("in");
	$("#meter_details").hide();
	$("#meter_reading_details").hide();
	prepareTags();
	$("#familyConnectionId").hide();
	hideShowMeterDetails();
}
// working
function getCcnDetails(ccn) {

	var URL = 'HelpDesk.html?getFamilyConn';
	var requestData = {
		'ccn' : ccn
	}
	var divName = '.content-page';
	var ajaxResponse = doAjaxLoading(URL, requestData, 'html', divName);
	$(divName).removeClass('ajaxloader');
	$(divName).html(ajaxResponse);
	$("#consumer_details").removeClass("in");
	$("#family_connection").addClass("in");
	$("#meter_details").hide();
	prepareTags();
	$("#familyConnectionId").show();
	hideShowMeterDetails();
}
function resetHelpDesk() {
	$("#postMethodForm").prop('action', '');
	$("#postMethodForm").prop('action', 'HelpDesk.html');
	$("#postMethodForm").submit();
	$('.error-div').hide();
}

// not working
function getFamilyConnDetails(ccn) {

	var conNo = ccn.substring(0, 10);
	var URL = 'HelpDesk.html?getFamilyConnByRes';
	var requestData = {
		'ccn' : conNo
	}
	var ajaxResponse = __doAjaxRequest(URL, 'POST', requestData, false, 'json');
	$("#familyCsCcn").val(ajaxResponse.csCcn);
	$("#familyConnBinder").val(ajaxResponse.csCodDwzId2);
	$("#familyConnFolio").val(ajaxResponse.csCodDwzId3);
	$("#familyConnStatus").val(ajaxResponse.csCcnStatus)
	$("#familyConnRateCode").val(ajaxResponse.rateCode);
	$("#familyConnSewId").val(ajaxResponse.sewerageChrAlwd);
	$("#familyConnGroupCode").val(ajaxResponse.groupCode);
	$("#familyConnOwner").val(ajaxResponse.mmOwnerShip);
	$("#familyConnBillFreq").val(ajaxResponse.frequency);
	$("#familyConnSec").val(ajaxResponse.sectionDesc);
	$("#familyConnName").val(ajaxResponse.csName);
	$("#familyConnLink").val(ajaxResponse.csLink);
	$("#familyConnAddress1").val(ajaxResponse.address.csAddressLine1);
	$("#familyConnAddress2").val(ajaxResponse.address.csAddressLine2);
	$("#familyConnAddress3").val(ajaxResponse.address.csAddressLine3);
	$("#familyConnAddress4").val(ajaxResponse.address.csAddressLine4);
	$("#connectionCutOffReason1").val(ajaxResponse.cutReason);
	
	$("#cutOffReading1").val(ajaxResponse.cutOffReading);
	var cStatus =ajaxResponse.cutStatus
	var cutStatus =$("#connectionCutOffStatus1").val(ajaxResponse.cutStatus);
	
	if(cStatus == "C"){
		

	var date = new Date(ajaxResponse.cutOffDate);
	var cutOffDate = date.toLocaleDateString('en-GB', {
		  day: 'numeric', month: 'numeric', year: 'numeric'
		}).replace(/ /g, '-');
	
	$("#connectionCutOffDate1").val(cutOffDate);

	}else{
		$("#connectionCutOffDate1").val('');
		
	}
	
	$("#familyConnectionId").show();
	hideShowMeterDetails();
}

function getPriorBillDetails(element) {

	var conNo = $("#csCcn").val();
	var URL = 'HelpDesk.html?getPriorBillDetails';
	var requestData = {
		'conNo' : conNo
	}
	var divName = '.content-page';
	var ajaxResponse = doAjaxLoading(URL, requestData, 'html', divName);
	$(divName).removeClass('ajaxloader');
	$(divName).html(ajaxResponse);

	$("#consumer_details").removeClass("in");
	$("#familyConnectionId").hide();
	$("#meter_details").hide();
	$("#meter_reading_details").hide();
	prepareTags();
	$("#searchPriorBillDetails")
			.dataTable(
					{
						"footerCallback" : function(row, data, start, end,
								display) {
							var api = this.api(), data;
							var intVal = function(i) {
								return typeof i === 'string' ? i.replace(
										/[\$,]/g, '') * 1
										: typeof i === 'number' ? i : 0;
							};
							// computing column Total of the complete result
							var waterCharges = api.column(1, {
								page : 'current'
							}).data().reduce(function(a, b) {
								return intVal(a) + intVal(b);
							}, 0);

							var sewarageCharge = api.column(2, {
								page : 'current'
							}).data().reduce(function(a, b) {
								return intVal(a) + intVal(b);
							}, 0);

							var meterRent = api.column(3, {
								page : 'current'
							}).data().reduce(function(a, b) {
								return intVal(a) + intVal(b);
							}, 0);

							var additionalCharges = api.column(4, {
								page : 'current'
							}).data().reduce(function(a, b) {
								return intVal(a) + intVal(b);
							}, 0);

							var paidAmount = api.column(6, {
								page : 'current'
							}).data().reduce(function(a, b) {
								return intVal(a) + intVal(b);
							}, 0);

							var totalAmount = api.column(5, {
								page : 'current'
							}).data().reduce(function(a, b) {
								return intVal(a) + intVal(b);
							}, 0);

							$(api.column(0).footer()).html('Total');
							$(api.column(1).footer()).html(waterCharges);
							$(api.column(2).footer()).html(sewarageCharge);
							$(api.column(3).footer()).html(meterRent);
							$(api.column(4).footer()).html(additionalCharges);
							$(api.column(6).footer()).html(paidAmount);
							$(api.column(5).footer()).html(totalAmount);

						},

						"oLanguage" : {
							"sSearch" : ""
						},
						"order" : [ [ 0, "desc" ] ],
						"aLengthMenu" : [ [ 5, 10, 15, -1 ],
								[ 5, 10, 15, "All" ] ],
						"iDisplayLength" : 5,
						"bInfo" : true,
						"lengthChange" : true,

					});
	hideShowMeterDetails();
}

function getReceiptPrior2001Details(element) {

	var conNo = $("#csCcn").val();
	var URL = 'HelpDesk.html?getPriorReceiptDetails';
	var requestData = {
		'conNo' : conNo
	}
	var divName = '.content-page';
	var ajaxResponse = doAjaxLoading(URL, requestData, 'html', divName);
	$(divName).removeClass('ajaxloader');
	$(divName).html(ajaxResponse);

	$("#consumer_details").removeClass("in");
	$("#familyConnectionId").hide();
	$("#meter_details").hide();
	$("#meter_reading_details").hide();
	prepareTags();
	$("#searchPriorReceiptDetails")
			.dataTable(
					{

						"footerCallback" : function(row, data, start, end,
								display) {
							var api = this.api(), data;
							var intVal = function(i) {
								return typeof i === 'string' ? i.replace(
										/[\$,]/g, '') * 1
										: typeof i === 'number' ? i : 0;
							};
							// computing column Total of the complete result
							var priorReceitAmount = api.column(2, {
								page : 'current'
							}).data().reduce(function(a, b) {
								return intVal(a) + intVal(b);
							}, 0);

							var priorBillAmount = api.column(4, {
								page : 'current'
							}).data().reduce(function(a, b) {
								return intVal(a) + intVal(b);
							}, 0);
							$(api.column(0).footer()).html('Total');
							$(api.column(2).footer()).html(priorReceitAmount);
							$(api.column(4).footer()).html(priorBillAmount);
						},

						"oLanguage" : {
							"sSearch" : ""
						},
						// "order" : [ [ 10, "desc" ] ],
						"aLengthMenu" : [ [ 5, 10, 15, -1 ],
								[ 5, 10, 15, "All" ] ],
						"iDisplayLength" : 5,
						"bInfo" : true,
						"lengthChange" : true,
						"aaSorting" : [],

					});
	hideShowMeterDetails();
}

function getAdjustmentDepositsDetails(element) {

	var conNo = $("#csCcn").val();
	var URL = 'HelpDesk.html?getAdjustment';
	var requestData = {
		'conNo' : conNo
	}
	var divName = '.content-page';
	var ajaxResponse = doAjaxLoading(URL, requestData, 'html', divName);
	$(divName).removeClass('ajaxloader');
	$(divName).html(ajaxResponse);

	$("#consumer_details").removeClass("in");
	$("#familyConnectionId").hide();
	$("#meter_details").hide();
	$("#meter_reading_details").hide();
	prepareTags();
	$("#searchAdjustment")
			.dataTable(
					{
						"footerCallback" : function(row, data, start, end,
								display) {
							var api = this.api(), data;
							var intVal = function(i) {
								return typeof i === 'string' ? i.replace(
										/[\$,]/g, '') * 1
										: typeof i === 'number' ? i : 0;
							};
							// computing column Total of the complete result
							var billAmount = api.column(4, {
								page : 'current'
							}).data().reduce(function(a, b) {
								return intVal(a) + intVal(b);
							}, 0);

							var additionalCharges = api.column(5, {
								page : 'current'
							}).data().reduce(function(a, b) {
								return intVal(a) + intVal(b);
							}, 0);

							var totalBillAmount = api.column(6, {
								page : 'current'
							}).data().reduce(function(a, b) {
								return intVal(a) + intVal(b);
							}, 0);

							var paidAmount = api.column(7, {
								page : 'current'
							}).data().reduce(function(a, b) {
								return intVal(a) + intVal(b);
							}, 0);
							var billAdjstTotal = api.column(8, {
								page : 'current'
							}).data().reduce(function(a, b) {
								return intVal(a) + intVal(b);
							}, 0);

							$(api.column(0).footer()).html('Total');
							$(api.column(4).footer()).html(billAmount);
							$(api.column(5).footer()).html(additionalCharges);
							$(api.column(6).footer()).html(totalBillAmount);
							$(api.column(7).footer()).html(paidAmount);
							$(api.column(8).footer()).html(billAdjstTotal);

						},

						"oLanguage" : {
							"sSearch" : ""
						},
						// "order" : [ [ 2, "desc" ] ],
						"aLengthMenu" : [ [ 5, 10, 15, -1 ],
								[ 5, 10, 15, "All" ] ],
						"iDisplayLength" : 5,
						"bInfo" : true,
						"lengthChange" : true,
						"aaSorting" : []

					});
	hideShowMeterDetails();
}

function getDepositDetails() {
	var conNo = $("#csCcn").val();
	var requestData = {
		'conNo' : conNo
	}
	
	var URL = 'HelpDesk.html?getDepositDetails';

	var divName = '.content-page';
	var ajaxResponse = doAjaxLoading(URL,requestData, 'html', divName);
	$(divName).removeClass('ajaxloader');
	$(divName).html(ajaxResponse);

	$("#consumer_details").removeClass("in");
	$("#familyConnectionId").hide();
	$("#meter_details").hide();
	$("#meter_reading_details").hide();
	prepareTags();
	
	$("#depositRegisterTable").dataTable({ 
		"oLanguage" : {
			"sSearch" : ""
		},
		"aLengthMenu" : [ [ 5, 10, 15, -1 ], [ 5, 10, 15, "All" ] ],
		"iDisplayLength" : 5,
		"bInfo" : true,
		"lengthChange" : true,
		"aaSorting" : [],
	});
}

/**/
function getRefundDetails() {

	var conNo = $("#csCcn").val();
	var URL = 'HelpDesk.html?getRefundDetails';
	var requestData = {
		'conNo' : conNo
	}
	var divName = '.content-page';
	var ajaxResponse = doAjaxLoading(URL, requestData, 'html', divName);
	$(divName).removeClass('ajaxloader');
	$(divName).html(ajaxResponse);

	$("#consumer_details").removeClass("in");
	$("#familyConnectionId").hide();
	$("#meter_details").hide();
	$("#meter_reading_details").hide();
	prepareTags();
	$("#searchRefund")
			.dataTable(
					{
						"footerCallback" : function(row, data, start, end,
								display) {
							var api = this.api(), data;
							var intVal = function(i) {
								return typeof i === 'string' ? i.replace(
										/[\$,]/g, '') * 1
										: typeof i === 'number' ? i : 0;
							};
							// computing column Total of the complete result
							var refundAmount = api.column(11, {
								page : 'current'
							}).data().reduce(function(a, b) {
								return intVal(a) + intVal(b);
							}, 0);
							$(api.column(11).footer()).html(refundAmount);
						},

						"oLanguage" : {
							"sSearch" : ""
						},
						/* "order" : [ [ 1, "desc" ] ], */
						"aLengthMenu" : [ [ 5, 10, 15, -1 ],
								[ 5, 10, 15, "All" ] ],
						"iDisplayLength" : 5,
						"bInfo" : true,
						"lengthChange" : true,
						"aaSorting" : []
					});
}

function viewAdditionalChargesDetails(billDate) {
	
	var requestData = {
		'billDate' : billDate
	}
	var returnData = __doAjaxRequest(
			'HelpDesk.html?viewAdditionalChargesDetails', 'POST', requestData,
			false, 'html');
	openPopupWithResponse(returnData);
	prepareTags();
	$("#additionalCharges_Details").dataTable({
		"oLanguage" : {
			"sSearch" : ""
		},
		"aLengthMenu" : [ [ 5, 10, 15, -1 ], [ 5, 10, 15, "All" ] ],
		"iDisplayLength" : 5,
		"bInfo" : true,
		"lengthChange" : true,
		"aaSorting" : [],
		/*"scrollY" : "200px",
		"scrollX" : "400px",
		"scrollCollapse" : true*/
		
	});
}


function getConsumerListByName(){
			var errorList = [];
			var ccnConsumerName = $("#ccnConsumerName").val();
			
			if (ccnConsumerName == null || ccnConsumerName == "0"
				|| ccnConsumerName == "") {
			errorList
					.push(getLocalMessage("Please Enter Consumer Name"));
		}
		if (errorList.length > 0) {
			$("#errorDiv").show();
			displayErrorsOnPage(errorList);
			$("#errorDivId").hide();
		} else {
		$(".consumerNameSearch").show();
		$("#selectHideShow1").hide();
		var ccnConsumerName = $("#ccnConsumerName").val();
		var requestUrl = "HelpDesk.html?getConsumerListByName";
		var requestData = {
			"ccnConsumerName" : ccnConsumerName
		};
		var divName = '.content-page';
		var ajaxResponse = __doAjaxRequest(requestUrl, 'post', requestData, false,
				'json');
		var table = $('#connectionListByName').DataTable();
		table.rows().remove().draw();
		$(".warning-div").hide();

		var result = [];
		$.each(ajaxResponse, function(index) {
			var obj = ajaxResponse[index];
			let ccn_Number = obj.csCcn;
			let ccn_Name= obj.csName;
			let binder_Number = obj.csCodDwzId2;
			let folio_Number = obj.csCodDwzId3;
			let ccn_Address = obj.address.csPostalAddressLine1;
			let ccn_cs_link = obj.csLink;
			
			result.push([ '<div align="center">' + ccn_Number + '</div>',
					'<div align="center">' + ccn_Name + '</div>',
					'<div align="center">' + binder_Number + '</div>',
					'<div align="center">' + folio_Number + '</div>',
					'<div align="center">' + ccn_cs_link + '</div>',
					'<div align="center">' + ccn_Address + '</div>', ]);
		});
		table.rows.add(result);
		table.draw();
	}

}

function hideShowConsumerBoxes(){
	
	$("#connAndCsNameFlag").val("C");
	$("#ccnConsumerName").attr('disabled', true);
	$("#ccnConsumerAddress").attr('disabled', true);
}

function hideShowCcnNumberBoxes(){
	$("#connAndCsNameFlag").val("N");
	$("#csCcn").attr('disabled', true);
}

function getConsumerListByAddress(){
	var errorList = [];
	var ccnConsumerName = $("#ccnConsumerName").val();
	var ccnConsumerAddress = $("#ccnConsumerAddress").val();
	
//	if (ccnConsumerName == null || ccnConsumerName == "0"
//		|| ccnConsumerName == "") {
//	errorList
//			.push(getLocalMessage("Please Enter Consumer Name"));
//}
	if (ccnConsumerAddress == null || ccnConsumerAddress == "0"
		|| ccnConsumerAddress == "") {
	errorList
			.push(getLocalMessage("Please Enter Consumer Address"));
}
if (errorList.length > 0) {
	$("#errorDiv").show();
	displayErrorsOnPage(errorList);
	$("#errorDivId").hide();
} else {
$(".consumerNameSearch").show();
$("#selectHideShow1").hide();
var ccnConsumerName = $("#ccnConsumerName").val();
var ccnConsumerAddress = $("#ccnConsumerAddress").val();
var requestUrl = "HelpDesk.html?getConsumerListByAddress";
var requestData = {
	"ccnConsumerName" : ccnConsumerName,
	"ccnConsumerAddress" : ccnConsumerAddress
};
var divName = '.content-page';
var ajaxResponse = __doAjaxRequest(requestUrl, 'post', requestData, false,
		'json');
var table = $('#connectionListByName').DataTable();
table.rows().remove().draw();
$(".warning-div").hide();

var result = [];
$.each(ajaxResponse, function(index) {
	var obj = ajaxResponse[index];
	let ccn_Number = obj.csCcn;
	let ccn_Name= obj.csName;
	let binder_Number = obj.csCodDwzId2;
	let folio_Number = obj.csCodDwzId3;
	let ccn_Address = obj.address.csPostalAddressLine1;
	let ccn_cs_link = obj.csLink;
	
	result.push([ '<div align="center">' + ccn_Number + '</div>',
			'<div align="center">' + ccn_Name + '</div>',
			'<div align="center">' + binder_Number + '</div>',
			'<div align="center">' + folio_Number + '</div>',
			'<div align="center">' + ccn_cs_link + '</div>',
			'<div align="center">' + ccn_Address + '</div>', ]);
});
table.rows.add(result);
table.draw();
}

}
