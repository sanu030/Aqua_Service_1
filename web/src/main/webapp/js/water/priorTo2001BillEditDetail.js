$(document).ready(function(e) {

	var flagValue = $("#flag").val();
	if (flagValue == "Y") {
		$("#showPriorTo2001BillDetails").show();
	} else {
		$("#showPriorTo2001BillDetails").hide();
	}
	acRemarksId();

	watertotalAmount();
	sewragetotalAmount();
	totMetAmount();
	totAddAmount();
	totForOsAmount();
	var count = $("#listSize").val();
	for (var k = 0; k < count; k++) {
		totalMeter(k);
		totalWaterBill(k);
		totalSewerage(k);
		totalAdtionalchrgs(k);
		totalOsAmount(k);
		//$("#billDeleteId_"+i).prop("checked", true);
		checkBoxActionClicked(k);
	}
	loadValueOfList();
	var list = [];
/*alert(count);
	$('#billTable_').each(
			function(i) {
				alert(i);
				$("#billDeleteId_"+i).prop("checked", true);
				
			});*/
	
	
	/*
	 * $("#billTable").dataTable({ "oLanguage" : { "sSearch" : "" }, "order" : [ [
	 * 1, "desc" ] ], "decimal": "", "aLengthMenu" : [ [ 5, 10, 15, -1 ], [ 5,
	 * 10, 15, "All" ] ], "iDisplayLength" : 5, "bInfo" : true, "lengthChange" :
	 * true, });
	 */

	/*
	 * $('.watertotalAmount').load(function() { var $this = $(this); var value =
	 * parseFloat(Math.round($this.val())); $this.val(value); alert(value); });
	 */
});

function acRemarksId() {
var acRemarksId = $("#acRemarksId").val();
if (acRemarksId == "" || acRemarksId == undefined) {
	
	$(".acRemarkClass").hide();
	
}
}

function loadValueOfList() {
	
	watertotalAmount1();
	sewragetotalAmount1();
	totMetAmount1();
	totAddAmount1();
	totForOsAmount1();
	var count1 = $("#previousBillListSize").val();
	for (var q = 0; q < count1; q++) {
		totalMeter1(q);
		totalWaterBill1(q);
		totalSewerage1(q);
		totalAdtionalchrgs1(q);
		totalOsAmount1(q);
	}
}

function addBillIdInList(p) {
	
	list.push(p);
}

function saveAproveData(element) {
	
	var decision = $("input:radio[name='workflowActionDto.decision']").filter(
			":checked").val();
	if (decision == "" || decision == null) {
		$("#errorDivId").html(
				getLocalMessage("construct.demolition.validation.decision"))
				.show();
		$("#validationerrordiv").hide();
		return false;
	}

	if ($('#comments').val() == "") {
		$("#errorDivId").html(
				getLocalMessage("construct.demolition.validation.remark"))
				.show();
		$("#validationerrordiv").hide();
		return false;
	}

	return saveOrUpdateForm(element,
			"Your application for Prior To 2001 Bill saved successfully!",
			'AdminHome.html', 'saveDecision');

}

function viewDetails() {
	
	var connNumber = $("#connNumber").val();
	var requestData = {
		"connNum" : connNumber
	};
	var returnData = __doAjaxRequest(
			'PriorTo2001BillDetailEdit.html?viewDetails', 'POST', requestData,
			false, 'html');
	$("#getdeatils").html(returnData);

	watertotalAmount1();
	sewragetotalAmount1();
	totMetAmount1();
	totAddAmount1();
	totForOsAmount1();
	var count = $("#previousBillListSize").val();
	for (var k = 0; k < count; k++) {
		totalMeter1(k);
		totalWaterBill1(k);
		totalSewerage1(k);
		totalAdtionalchrgs1(k);
		totalOsAmount1(k);
	}

	// openPopupWithResponse(returnData);
}

function viewConnectionDetails(obj) {
	
	var oldCcnNumber = $("#oldCcnNumber").val();
	var hideShowFlag = $("#flag").val();
	
	var errorList = [];
	errorList = validateCcnNUm(errorList);

	if (errorList.length > 0) {
		$("#showPriorTo2001BillDetails").hide();
		displayErrorsOnPage(errorList);
	} else {

		if (hideShowFlag == "Y") {
			$("#showPriorTo2001BillDetails").show();
		} else {
			$("#showPriorTo2001BillDetails").hide();
		}
		var conNo = $("#oldCcnNumber").val();
		var URL = 'PriorTo2001BillDetailEdit.html?getCcnData';
		var requestData = {
			'conNo' : conNo
		}
		var divName = '.content-page';
		var ajaxResponse = doAjaxLoading(URL, requestData, 'html', divName);
		$(divName).removeClass('ajaxloader');
		$(divName).html(ajaxResponse);
		$("#oldCcnNumber").val(oldCcnNumber);

		$('.watertotalAmount').on('load',function() {
			
			var $this = $(this);
			var value = parseFloat(Math.round($this.val()));
			$this.val(value);
			alert(value);
		});

		/*prepareTags();
		$("#billTable").dataTable({
			"oLanguage" : {
				"sSearch" : ""
			},
			"aLengthMenu" : [ [ 5, 10, 15, -1 ], [ 5, 10, 15, "All" ] ],
			"iDisplayLength" : 5,
			"bInfo" : true,
			"lengthChange" : true,
		});*/
		
		prepareTags();
		$("#searchReceiptDetails").dataTable({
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

}

function watertotalAmount() {
	
	var finalTotal = 0;
	var data = $(".watertotalAmount");
	for (var i = 0; i < data.length; i++) {
		finalTotal = +finalTotal + +$(data[i]).val();
	}
	$("#totalWaterCharge").val(finalTotal);
}

function sewragetotalAmount() {
	var finalTotal = 0;
	var data = $(".sewragetotalAmount");
	for (var i = 0; i < data.length; i++) {
		finalTotal = +finalTotal + +$(data[i]).val();
	}
	$("#totalSewrageCharge").val(finalTotal);
}

function totMetAmount() {
	var finalTotal = 0;
	var data = $(".totMetAmount");
	for (var i = 0; i < data.length; i++) {
		finalTotal = +finalTotal + +$(data[i]).val();
	}
	$("#totalMeterRent").val(finalTotal);

}

function totAddAmount() {
	var finalTotal = 0;
	var data = $(".totAddAmount");
	for (var i = 0; i < data.length; i++) {
		finalTotal = +finalTotal + +$(data[i]).val();
	}
	$("#totalAdditionalCharge").val(finalTotal);
}

function totForOsAmount() {
	var finalTotal = 0;
	var data = $(".totForOsAmount");
	for (var i = 0; i < data.length; i++) {
		finalTotal = +finalTotal + +$(data[i]).val();
	}
	$("#totalOutstandingAmount").val(finalTotal);
}

function saveBillEditData(element) {

	var oldCcn = $("#oldCcnNumber").val();
	var errorList = [];
	errorList = validateCcnNUm(errorList)
	errorList = validation(errorList);
	if (errorList.length == 0) {

		var status = saveOrUpdateForm(element,
				"Your bill data saved successfully!", 'AdminHome.html',
				'saveform');
		$("#oldCcnNumber").val(oldCcn);
		$("#oldCcnNumber").attr('disabled', true);
		return status;
	} else {
		displayErrorsOnPage(errorList);
	}
	totalAdtionalchrgs(i)
}

function totalWaterBill(i) {

	var total = 0;
	// var waterCharge1 = $("#waterCharges"+i-1).val();

	var waterCharge = $("#waterCharges" + i).val();
	total = +total + +waterCharge;
	watertotalAmount();
	totalAdtionalchrgs(i);
}
function totalSewerage(i) {
	var total = 0;
	var sewerageCharges = $("#sewerageCharges" + i).val();
	total = +total + +sewerageCharges;
	// $("#totalSewrageCharge").val(total);
	sewragetotalAmount();
	totalAdtionalchrgs(i)
}

function totalMeter(i) {
	var total = 0;
	var meterRent = $("#meterRent" + i).val();
	total = +total + +meterRent;
	totMetAmount();
	// $("#totalMeterRent").val(total);
	totalAdtionalchrgs(i);
}
function totalAdtionalchrgs(i) {
	var total = 0;
	var additionalCharge = $("#additionalCharge" + i).val();
	// total=+total + +additionalCharge;
	// $("#totalAdditionalCharge").val(total);
	totAddAmount();
	var waterCharge = $("#waterCharges" + i).val();
	var sewerageCharges = $("#sewerageCharges" + i).val();
	var meterRent = $("#meterRent" + i).val();
	var totalAmount = +additionalCharge + +waterCharge + +sewerageCharges
			+ +meterRent;
	$("#totalAmount" + i).val(totalAmount);
	totalOsAmount(i);
}
function totalOsAmount(i) {
	var total = 0;
	var totalAmount = $("#totalAmount" + i).val();
	totForOsAmount();
	// total= +total + +totalAmount;
	// $("#totalOutstandingAmount").val(total);
}
function validateCcnNUm(errorList) {

	var ccnNum = $("#oldCcnNumber").val();

	if (ccnNum == "" || ccnNum == undefined) {
		errorList.push("Ccn number Should not be empty");
	} else if (ccnNum.length < 10) {
		errorList.push("Ccn number Should be 10 digits");
	}
	return errorList;
}
/*<!-- remove unwanted validation-->*/
function validation(errorList) {
	var remarkId = $("#remarkId").val();
	if (remarkId == "" || remarkId == undefined) {
		errorList.push("Remarks Should Not Be Empty");
	}
	return errorList;
}



function displayErrorsOnPage(errorList) {
	var errMsg = '<button type="button" class="close" onclick="closeOutErrBox()" aria-label="Close"><span aria-hidden="true">&times;</span></button>';

	errMsg += '<ul>';

	$.each(errorList, function(index) {
		errMsg += '<li>' + errorList[index] + '</li>';
	});
	errMsg += '</ul>';
	$('html,body').animate({
		scrollTop : 0
	}, 'slow');
	$('.error-div').html(errMsg);
	$(".error-div").show();
	return false;
}
/*-for view old data-*/

function watertotalAmount1() {
	var finalTotal = 0;
	var data = $(".watertotalAmount1");
	for (var i = 0; i < data.length; i++) {
		finalTotal = +finalTotal + +$(data[i]).val();
	}
	$("#totalWaterCharge1").val(finalTotal);
}

function sewragetotalAmount1() {
	var finalTotal = 0;
	var data = $(".sewragetotalAmount1");
	for (var i = 0; i < data.length; i++) {
		finalTotal = +finalTotal + +$(data[i]).val();
	}
	$("#totalSewrageCharge1").val(finalTotal);
}

function totMetAmount1() {
	var finalTotal = 0;
	var data = $(".totMetAmount1");
	for (var i = 0; i < data.length; i++) {
		finalTotal = +finalTotal + +$(data[i]).val();
	}
	$("#totalMeterRent1").val(finalTotal);

}

function totAddAmount1() {
	var finalTotal = 0;
	var data = $(".totAddAmount1");
	for (var i = 0; i < data.length; i++) {
		finalTotal = +finalTotal + +$(data[i]).val();
	}
	$("#totalAdditionalCharge1").val(finalTotal);
}

function totForOsAmount1() {
	var finalTotal = 0;
	var data = $(".totForOsAmount1");
	for (var i = 0; i < data.length; i++) {
		finalTotal = +finalTotal + +$(data[i]).val();
	}
	$("#totalOutstandingAmount1").val(finalTotal);
}
function totalWaterBill1(i) {

	var total = 0;
	// var waterCharge1 = $("#waterCharges"+i-1).val();

	var waterCharge = $("#waterCharges_" + i).val();
	total = +total + +waterCharge;
	watertotalAmount1();
	totalAdtionalchrgs1(i);
}
function totalSewerage1(i) {
	var total = 0;
	var sewerageCharges = $("#sewerageCharges_" + i).val();
	total = +total + +sewerageCharges;
	// $("#totalSewrageCharge").val(total);
	sewragetotalAmount1();
	totalAdtionalchrgs1(i)
}

function totalMeter1(i) {
	var total = 0;
	var meterRent = $("#meterRent_" + i).val();
	total = +total + +meterRent;
	totMetAmount1();
	// $("#totalMeterRent").val(total);
	totalAdtionalchrgs1(i);
}
function totalAdtionalchrgs1(i) {
	
	var total = 0;
	var additionalCharge = $("#additionalCharge_" + i).val();
	// total=+total + +additionalCharge;
	// $("#totalAdditionalCharge").val(total);
	totAddAmount1();
	var waterCharge = $("#waterCharges_" + i).val();
	var sewerageCharges = $("#sewerageCharges_" + i).val();
	var meterRent = $("#meterRent_" + i).val();
	var totalAmount = +additionalCharge + +waterCharge + +sewerageCharges
			+ +meterRent;
	$("#totalAmount_" + i).val(totalAmount);
	totalOsAmount1(i);
}
function totalOsAmount1(i) {
	var total = 0;
	var totalAmount = $("#totalAmount_" + i).val();
	totForOsAmount1();
	// total= +total + +totalAmount;
	// $("#totalOutstandingAmount").val(total);
}

/*function setFlagForBillDeletion(deleteFlagId){
	
	if ($("#deleteFlagId").prop("checked")){
		$("#deleteFlagId").val("Y");
	}​
}*/

function setFlagForBillDeletion(id,deleteFlagId) {
	var billId=id+deleteFlagId;
		 var isChecked = $("#"+billId).is(":checked");
         if (isChecked) {
             $("#"+billId).val("Y");
         } else {
             $("#"+billId).val("N");
         }
}

function checkBoxActionClicked(i) {
	var billDeleteCheckBox = $("#billDeleteId_" + i).val();
	if(billDeleteCheckBox=="Y"){
		$("#billDeleteId_"+i).prop("checked", true);
	}
}

