

$(document)
		.ready(
				function() {
					$('.lessthancurrdate').datepicker({
						dateFormat : 'dd/mm/yy',
						changeMonth : true,
						changeYear : true,
						maxDate : '-0d',
						yearRange : "-100:-0"
					});
					
					 if ($("input:radio[name='offlineDTO.onlineOfflineCheck']").filter(":checked").val() == 'P') {

						$('.offlinepayment').hide();
						$('.PCB').hide();
						$('.PCU').hide();
					
						$('#acNo').val($('#acNo').val());
						$('#chqNo').val($('#chqNo').val());
						$('.chqDate').val($('.chqDate').val());

						var lastchar = $("input[name='offlineDTO.bmChqDDDate']")
								.val().substring(0, 10);
						$("input[name='offlineDTO.bmChqDDDate']").val(lastchar);


						if ($('#payModeIn').find(":selected").attr('code') == 'C') {
							$('.PPO').show();
							$('.CPAUC').hide();
							$('#bankID').removeClass('mandColorClass');
							$('#bankID').prop("disabled", true);
							$('#bankID').addClass('disablefield');
							$('#bankID').val('0');
							$('#drawnOn').val('');
							$('#acNo').attr('disabled', true);
							$('#acNo').removeClass('mandColorClass');
							$('#acNo').addClass('disablefield');
							$('#chqNo').attr('disabled', true);
							$('#chqNo').removeClass('mandColorClass');
							$('#chqNo').addClass('disablefield');
							$('.chqDate').attr('disabled', true);
							$('.chqDate').addClass('disablefield');
							$('.chqDate').removeClass('mandColorClass');
							$('#offlineDTO.bmChqDDDate').attr('disabled', true);
							$('#offlineDTO.bmChqDDDate').addClass('disablefield');
							$('#offlineDTO.bmChqDDDate').removeClass('mandColorClass');
							

						} else if ($('#payModeIn').find(":selected").attr(
								'code') == null) {
							$('.PPO').show();
							$('.CPAUC').hide();

						} else {
							$('.CPAUC').show();
							$('.PPO').show();
							$('#bankID').removeClass('disablefield');
							$('#bankID').addClass('mandColorClass');
							$('#bankID').attr("disabled", false);
							$('#acNo').attr('disabled', false);
							$('#acNo').removeClass('disablefield');
							$('#acNo').addClass('mandColorClass');
							$('#chqNo').attr('disabled', false);
							$('#chqNo').removeClass('disablefield');
							$('#chqNo').addClass('mandColorClass');
							$('.chqDate').attr('disabled', false);
							$('.chqDate').removeClass('disablefield');
							$('.chqDate').addClass('mandColorClass');
						}

						if ($('#payModeIn').find(":selected").val() == '0' || $('#payModeIn').find(":selected").val() ==null) {

							$('#bankID').val('0');
						}

					}
					else
						{
						$('.offlinepayment').hide();
						$('.PCB').hide();
						$('.PCU').hide();
						$('.PPO').hide();
						$('.CPAUC').hide();
						}
				
				});

function fieldsVisible(type4, type5, type6, type7, type8) {

	
	onlineOrOffline = type4;
	bank = type5;
	ulb = type6;
	dd = type7;
	postal = type8;
	
	if (onlineOrOffline == true) {
		$('.offlinepayment').show();
		if (bank == true) {

			$('.PCB').show();
			$('.PCU').hide();
			$('.PPO').hide();
			$('.CPAUC').hide();
			
		}
		if (ulb == true) {
			$('.PCB').hide();
			$('.PCU').show();
			$('.PPO').hide();
			$('.CPAUC').hide();
			
		}
		if (dd == true) {
			$('.PCB').hide();
			$('.PCU').hide();
			$('.PPO').hide();
			$('.CPAUC').hide();
			
		}
		if (postal == true) {
			$('.PCB').hide();
			$('.PCU').hide();
			$('.PPO').show();
			$('.CPAUC').hide();
		}
		
	}
	
}

function showDiv(obj) {
	value = obj.value;
	var blank = '';
	if (value == 'N') {
		$('.offlinepayment').show();
		$('.PPO').hide();
		$('.PCB').hide();
		$('.CPAUC').hide();
		$('#bankID').val('0');
		$('#drawnOn').val(blank);
		$('#acNo').val(blank);
		$('#chqNo').val(blank);
		$('.chqDate').val(blank);
		$('#bankAccId').val('0');

	} else if (value == 'Y') {
		$('.offlinepayment').hide();
		$('#offlineDTO.bankaAccId').val(blank);
		$('#selectBank').val(blank);
		$('.PCB').hide();
		$('.PCU').hide();
		$('.PPO').hide();
		$('#bankAccId').val('0');
		$('.CPAUC').hide();
		$('#bankID').val('0');
		$('#drawnOn').val(blank);
		$('#acNo').val(blank);
		$('#chqNo').val(blank);
		$('.chqDate').val(blank);

	} else if( value == 'Pos'){ 
		$('.PPO').hide();
		$('#payModeIn').val('0');
		$('.offlinepayment').hide();
		$('#bankAccId').val('0');
		$('.PCB').hide();
		$('.PCU').hide();
		$('.CPAUC').hide();
		if ($('#payModeIn').find(":selected").val() == '0' || $('#payModeIn').find(":selected").val() ==null) {
			$('#bankID').attr("disabled", true);
			$('#bankID').addClass('disablefield');
			$('#bankID').removeClass('mandColorClass');
			$('#acNo').attr('disabled', true);
			$('#acNo').addClass('disablefield');
			$('#acNo').removeClass('mandColorClass');
			$('#chqNo').attr('disabled', true);
			$('#chqNo').addClass('disablefield');
			$('#chqNo').removeClass('mandColorClass');
			$('.chqDate').attr('disabled', true);
			$('.chqDate').addClass('disablefield');
			$('.chqDate').removeClass('mandColorClass');

		} 
	}else if (value == 'P') {
	
		$('.PPO').show();
		$('#payModeIn').val('0');
		$('.offlinepayment').hide();
		$('#bankAccId').val('0');
		$('.PCB').hide();
		$('.PCU').hide();
		$('.CPAUC').hide();
		if ($('#payModeIn').find(":selected").val() == '0' || $('#payModeIn').find(":selected").val() ==null) {
			$('#bankID').attr("disabled", true);
			$('#bankID').addClass('disablefield');
			$('#bankID').removeClass('mandColorClass');
			$('#acNo').attr('disabled', true);
			$('#acNo').addClass('disablefield');
			$('#acNo').removeClass('mandColorClass');
			$('#chqNo').attr('disabled', true);
			$('#chqNo').addClass('disablefield');
			$('#chqNo').removeClass('mandColorClass');
			$('.chqDate').attr('disabled', true);
			$('.chqDate').addClass('disablefield');
			$('.chqDate').removeClass('mandColorClass');

		} 
	}
}


function showForm(obj) {

	var offlineMode = ($('option:selected', $(obj)).attr('code'));
	if (offlineMode == 'PCB') {
		$('#PCB').show();
		$('#bankAccId').val('0');
		$('#PCU').hide();
		
		$('#PPO').hide();

	} else if (offlineMode == 'PCU') {
		$('#PCU').show();
		$('#PCB').hide();
		$('#PPO').hide();
		$('#bankAccId').val('0');
	
	} else if (offlineMode == 'PPO') {
		$('#PPO').show();
		$('#PCU').hide();
		$('#PCB').hide();
		$('#bankAccId').val('0');
	
	}else {
		$('#PCB').hide();
		$('#PCU').hide();
		$('#PPO').hide();
		$('#bankAccId').val('0');
		
	}

}

/**
 * 
 * @param objParent
 *            this function used for to fetch Bank IFSC code
 */
function enableDisableCollectionModes(objParent) {
	var blank = '';
	var selectedValue = $('#payModeIn').find(":selected").attr('code');

	if (selectedValue == 'C') {
		$('.CPAUC').hide();
		$('#bankID').removeClass('mandColorClass');
		$('#bankID').attr("disabled", true);
		$('#bankID').addClass('disablefield');
		$('#bankID').val('0');
		$('#drawnOn').val(blank);
		$('#drawnOn').removeClass('mandColorClass');
		$('#acNo').attr('disabled', true);
		$('#acNo').addClass('disablefield');
		$('#acNo').val(blank);
		$('#acNo').removeClass('mandColorClass');
		$('#chqNo').attr('disabled', true);
		$('#chqNo').addClass('disablefield');
		$('#chqNo').val(blank);
		$('#chqNo').removeClass('mandColorClass');
		$('.chqDate').attr('disabled', true);
		$('.chqDate').addClass('disablefield');
		$('.chqDate').val(blank);
		$('.chqDate').removeClass('mandColorClass');
		

	} else if (selectedValue == null) {

		$('.CPAUC').hide();
		$('#bankID').attr("disabled", true);
		$('#bankID').addClass('disablefield').removeClass('mandColorClass');
		$('#bankID').val('0');
		$('#drawnOn').val(blank);
		$('#acNo').attr('disabled', true);
		$('#acNo').addClass('disablefield').removeClass('mandColorClass');
		$('#acNo').val(blank);
		$('#chqNo').attr('disabled', true);
		$('#chqNo').addClass('disablefield').removeClass('mandColorClass');
		$('#chqNo').val(blank);
		$('.chqDate').attr('disabled', true);
		$('.chqDate').addClass('disablefield').removeClass('mandColorClass');
		$('.chqDate').val(blank);

	}

	else {

		$('.CPAUC').show();
		$('.PPO').show();
		$('#bankID').attr("disabled", false);
		$('#bankID').removeClass('disablefield').addClass('mandColorClass');
		$('#acNo').attr('disabled', false);
		$('#acNo').removeClass('disablefield').addClass('mandColorClass');
		$('#chqNo').attr('disabled', false);
		$('#chqNo').removeClass('disablefield').addClass('mandColorClass');
		$('.chqDate').attr('disabled', false);
		$('.chqDate').removeClass('disablefield').addClass('mandColorClass');
		$('#bankID').val('0');
		$('#drawnOn').val(blank);
		$('#acNo').val(blank);
		$('#chqNo').val(blank);
		$('.chqDate').val(blank);
		switch ($('#payModeIn').find(":selected").attr('code')) {
		case "P":
			$("#selectType").text($("#PO").val());
			$("#selectDate").text($("#POD").val());
			break;
		case "Q":
			$("#selectType").text($("#CQ").val());
			$("#selectDate").text($("#CQD").val());
			break;
		case "D":
			$("#selectType").text($("#DD").val());
			$("#selectDate").text($("#DDD").val());
			break;
		}
	}

}

/**
 * 
 * @param obj :
 *            form Object
 * @param id :
 *            pass drawn On field id
 */
function getBankCode(obj) {

	var actionUrl = 'ChallanAtULBCounter.html?bankCode';
	var selectedValue = $('#bankID').find(":selected").val();
	var data = 'cbBankCode=' + selectedValue;
	var result = __doAjaxRequest(actionUrl, 'POST', data, false, 'json');
	$('#drawnOn').val(result);

}

function trimTime() {
	var lastchar = $("input[name='offlineDTO.bmChqDDDate']").val()
			.substring(0, 10);
	$("input[name='offlineDTO.bmChqDDDate']").val(lastchar);
}


// Defect #10692
// Adding Validations On Blank Fields
function fieldValidation(errorList){
	
	var collectionMode = $("#payModeIn option:selected").attr("code");
	var chkNo = $("#chqNo").val();
	var accNo = $("#acNo").val();
	var chkDate = $("input[name*='offlineDTO.bmChqDDDate']").val()
	var micrCode = $("#micrCode").val();
	var currDate =  new Date();
	var dateBefore3Month = currDate.setMonth(currDate.getMonth() - 3);
	var amount = $("#amountToPay").val();
	
	
	if(collectionMode == 'D'){
		if (micrCode == null || micrCode == "0" || micrCode == "") {
			errorList.push(getLocalMessage("Please Enter MICR Code"));
		}
		if (chkNo == null || chkNo == "0" || chkNo == "") {
			errorList.push(getLocalMessage("Please Enter DD No."));
		}
		if (chkDate == null || chkDate == "0" || chkDate == "") {
			errorList.push(getLocalMessage("Please Select DD Date"));			
		}else if(process(chkDate)> new Date() || process(chkDate) < dateBefore3Month){
			errorList.push(getLocalMessage("Your DD Date Accepatnce Date is Over (3 Months)"));
		}
		if( accNo.length<16){
			errorList.push("Account number should be 16 digits");
		}
		if(amount==undefined ||amount=="" || amount==0){
			errorList.push("Please enter the amount to Pay");
		}
		if(chkNo.length<6 ){
			errorList.push("Check/DD number should be 6 digits");
		}
		if(micrCode.length<9){
			errorList.push("micrCode should be 9 digits");
		}
		
	}else if(collectionMode == 'Q'){
		if (micrCode == null || micrCode == "0" || micrCode == "") {
			errorList.push(getLocalMessage("Please Enter MICR Code"));
		}
		if (chkNo == null || chkNo == "0" || chkNo == "") {
			errorList.push(getLocalMessage("Please Enter Cheque No."));
		}
		if (chkDate == null || chkDate == "0" || chkDate == "") {
			errorList.push(getLocalMessage("Please Select Cheque Date"));
			
		}else if(process(chkDate)> new Date() || process(chkDate) < dateBefore3Month){
			errorList.push(getLocalMessage("Your Cheque Date Accepatnce Date is Over (3 Months)"));
		}
		if( accNo.length<16){
			errorList.push("Account number should be 16 digits");
		}
		if(amount==undefined ||amount=="" || amount==0){
			errorList.push("Please enter the amount to Pay");
		}
		if(chkNo.length<6 ){
			errorList.push("Check/DD number should be 6 digits");
		}
		if(micrCode.length<9){
			errorList.push("micrCode should be 9 digits");
		}
		
	}else if(collectionMode == 'P'){
		if (micrCode == null || micrCode == "0" || micrCode == "") {
			errorList.push(getLocalMessage("Please Enter MICR Code"));
		}
		if (chkNo == null || chkNo == "0" || chkNo == "") {
			errorList.push(getLocalMessage("Please Enter PO No."));
		}
		if (chkDate == null || chkDate == "0" || chkDate == "") {
			errorList.push(getLocalMessage("Please Select PO Date"));
			
		}else if(process(chkDate)> new Date() || process(chkDate) < dateBefore3Month){
			errorList.push(getLocalMessage("Your PO Date Accepatnce Date is Over (3 Months)"));
		}
		if( accNo.length<16){
			errorList.push("Account number should be 16 digits");
		}
		if(amount==undefined ||amount=="" || amount==0){
			errorList.push("Please enter the amount to Pay");
		}
		if(chkNo.length<6 ){
			errorList.push("Check/DD number should be 6 digits");
		}
		if(micrCode.length<9){
			errorList.push("micrCode should be 9 digits");
		}
		
	}
	
	return errorList;
}

function process(date) {
	var parts = date.split("/");
	return new Date(parts[2], parts[1] - 1, parts[0]);
}