function callBRMSForRateGroup(){
	
	$(".csDatepicker").datepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		changeYear : true,
		maxDate : '0'
	});
	
	var ccnStatus = $("#ccnStatus" + " option:selected").attr("code");
	if(ccnStatus==undefined){
		ccnStatus="";
	}
	var requestData = {
			"rule":$("#rule").val(),
			"ccnStatus" :ccnStatus ,
			"csCcnCategory":$("#csCcnCategory1").val(),
			"csTrmGroup1":$("#csTrmGroup1").val(),
			"groupCategory":$("#groupCategory").val()
	};
  	var URL = 'CcnMasterEntry.html?callBRMSForRateGroup';
  	var	 ajaxResponse =__doAjaxRequest(URL,'POST',requestData, false,'json');
  		$("#groupCode").val(ajaxResponse.groupCode);
  		$("#rateCode").val(ajaxResponse.rateCode);
  		$("#billingRule").val(ajaxResponse.billingRule);
  		$("#meterNonMeter").val(ajaxResponse.meterNonMeter);
  		$("#sewerageChrAlwd").val(ajaxResponse.sewerageCharge);
  		$("#seasonalActivity").val(ajaxResponse.seasonalActivity);
  		$("#fifo").val(ajaxResponse.fifo);
  		
  		if(ajaxResponse.meterNonMeter == "Non Metered"){
  			$('#meterNo ,#meterOwnerShip ,#initilaReading ,#maxReading ,#meterMake ,#newMeterCost').attr("readOnly", "true");
  			$("#meterNo").val(0);
  			$("#meterOwnerShip").val(3380);
  			$("#meterMake").val(4363);	
  		}
}

function validateFolio(errorList) {
	$("#errorDiv").html('');
	$("#errorDiv").hide();

	var requestData = {
		"binder": $("#binder").val(),
		"folio": $("#folio").val(),
		"zone": $("#zone").val()
	};
	var URL = 'CcnMasterEntry.html?getZoneWiseFolio';
	var ajaxResponse = __doAjaxRequest(URL, 'POST', requestData, false, 'json');

	if (ajaxResponse !== false) {
		var errorMsg = "Binder/Folio number already present";
		if (errorList) {
			errorList.push(errorMsg);
		} else {
			var errMsg = '<ul>';
			errMsg += '<button type="button" class="close" aria-label="Close" onclick="closeOutErrBox()"><span aria-hidden="true">&times;</span></button>';
			errMsg += `<li><i class="fa fa-exclamation-circle"></i> ${errorMsg}</li>`;
			errMsg += '</ul>';

			$("#errorDiv").html(errMsg);
			$("#errorDiv").show();
			$("#folio").val("");
			$("html, body").animate({ scrollTop: 0 }, "slow");
		}
	}
	return errorList;
}


function setCCnStatus(){
	
	var str=$('#ccnStatus option:selected').attr('code');
	if(str.startsWith("MN") || str.startsWith("MSP") || str.startsWith("CPX")){
		 $("#ccnNUmberLink").prop("readonly",true).data('rule-required',false);
		 $("#ccnNUmberLink").val('');
		 
		 if(str.startsWith("MSP")){			 
		 $("#csCcnStatus").val(str+'0');	
		 /*$('#csCcnStatus').empty().append($("<option></option>").attr("value", str+'0').attr("code", str+'0').text(str+'0'));*/
		 //$('#csCcnStatus').attr("value", str+'0').text(str+'0');			
		 }else if (str.startsWith("MN")){
		 $("#csCcnStatus").val(str+'00');			
			 //$('#csCcnStatus').attr("value", str+'00').text(str+'00');
			/* $('#csCcnStatus').empty().append($("<option></option>").attr("value", str+'00').attr("code", str+'00').text(str+'00'));
			 $('#csCcnStatus').append($("<option></option>").attr("value", str+'01').attr("code", str+'01').text(str+'01'));
			 $('#csCcnStatus').append($("<option></option>").attr("value", str+'02').attr("code", str+'02').text(str+'02'));*/
		 }else{
			/* $('#csCcnStatus').empty().append($("<option></option>").attr("value", str+'00').attr("code", str+'00').text(str+'00'));*/
			// $('#csCcnStatus').attr("value", str+'00').text(str+'00');
			 $('#csCcnStatus').val(str+'X');
		 }
		
	}else{
		$("#ccnNUmberLink").val('');
		 $("#ccnNUmberLink").prop("readonly",false).data('rule-required',true);
		 $("#csCcnStatus").val('');
		// $('#csCcnStatus').empty();
	}
	if (str.startsWith("CP") || str.startsWith("CPX")) {
		$(".construct").hide();
		$("#mmMeterSizeId").val('0');
		
	} else {
		var type = $('#csCcnCategory1 option:selected').attr('code');
		if (type == "H" || type == "P" || type == "R" || type == "NR") {
			$(".construct").show();
		}
	}
	
}
function validateCCn(){
	var error=[];
	$("#errorDiv").html('');
	$("#errorDiv").hide();
	var str=$('#ccnStatus option:selected').attr('code');
	var requestData = {
			"ccn":$("#ccnNUmberLink").val(),
			"ccnStatus":str
	};
  	var URL = 'CcnMasterEntry.html?validateCCnLink';
  	var	 ajaxResponse =__doAjaxRequest(URL,'POST',requestData, false,'json');
  	if(ajaxResponse===''){
  		var errMsg = '<ul>';
		errMsg += '<button type="button" class="close" aria-label="Close" src="css/images/close.png" onclick="closeOutErrBox()"><span aria-hidden="true">&times;</span></button><ul>';
		
	  errMsg += '<li><i class="fa fa-exclamation-circle"></i>CCN Number is not valid</li>';
		$("#errorDiv").html(errMsg);
		$("#errorDiv").show();
		$("html, body").animate({ scrollTop: 0 }, "slow");
  	}else{
  		$("#csCcnStatus").val(ajaxResponse).text(ajaxResponse);
  		// $('#csCcnStatus').empty().append($("<option></option>").attr("value",ajaxResponse).attr("code", ajaxResponse).text(ajaxResponse));
  	}
  	
}

function validateMeter(errorList) {

	var meterNo = $("#meterNo").val();
	var mmMeterSizeId = $("#mmMeterSizeId").val();
	var meterOwnerShip = $("#meterOwnerShip").val();
	var meterMake = $("#meterMake").val();
	var meterYearId = $("#manufacturingYear").val();
	if ($("#meterNonMeter").val() != 'Non Metered') {
		if (meterNo != "" && mmMeterSizeId != "0" && meterOwnerShip != "0"
				&& meterMake != "0" && meterYearId != "0") {
			var requestData = {
				"meterNo" : meterNo,
				"meterSize" : mmMeterSizeId,
				"meterOwnerShip" : meterOwnerShip,
				"meterMake" : meterMake,
				"meterYearId" : meterYearId
			};
			var URL = 'CcnMasterEntry.html?validateMeter';
			var ajaxResponse = __doAjaxRequest(URL, 'POST', requestData, false,
					'json');

			if (!ajaxResponse) {
				errorList.push("Meter Number Already Present");
			}
		}
	}
	return errorList;
}


function getReceiptData() {
	var receiptNo = $("#receiptId").val();	
		var requestData = {
			"receiptNo" : receiptNo
		};
		var URL = 'CcnMasterEntry.html?fetchReceiptData';
		var ajaxResponse = __doAjaxRequest(URL, 'POST', requestData, false, 'json');
		if (ajaxResponse) {
			var result = ajaxResponse[0];
			if (result != undefined && result != null) {
				var amount = result[0];
				$("#recptAmnt").val(amount);
			} else {
				var msg = "Please enter valid receipt no.";
				$("#receiptId").val("");
				showErrormsgboxTitle(msg);
			}
		} else {
			var msg = "Please enter valid receipt no.";
			$("#receiptId").val("");
			showErrormsgboxTitle(msg);
		}
	
}

function getBinderList(){
	
	var optionsAsString = '';	
	$("#binder").text('');
	$("#binder").html('');
	var zone = $("#zone").val();
	var requestData = {
		"zone" : zone
	};
	var URL = 'CcnMasterEntry.html?getBinderList';
	var ajaxResponse = __doAjaxRequest(URL, 'POST', requestData, false, 'json');
	if (ajaxResponse) {
		$("#binder").append("<option value=''> Select</option>");
		for (var i = 0; i < ajaxResponse.length; i++) {
			
		optionsAsString += "<option value='" + ajaxResponse[i].lookUpId + "'>" + ajaxResponse[i].lookUpId + "</option>";
	}
	$("#binder").append(optionsAsString);	
	$("#binder").trigger("chosen:updated");
	}
}


function checkAmount() {
	var receiptNo = $("#receiptId").val();
	var sdAmount = $("#sdAmount").val();

	if (sdAmount != '' && sdAmount != null) {
		var requestData = {
			"receiptNo": receiptNo, "sdAmount": sdAmount
		};
		var URL = 'CcnMasterEntry.html?validateSD';
		var ajaxResponse = __doAjaxRequest(URL, 'POST', requestData, false, 'json');

		if (ajaxResponse.validationError != "") {
			$("#receiptId").val("");
			$("#recptAmnt").val("");
			$("#sdAmount").val("");
			showErrormsgboxTitle(ajaxResponse.validationError);
		}
	} else {
		var msg = "Please enter security deposit";
		showErrormsgboxTitle(msg);
	}

	/*if ($("#sdAmount").val() !== "" && $("#sdAmount").val() !== undefined) {
		if (parseInt($("#sdAmount").val()) > parseInt($("#recptAmnt").val())) {
			var msg = "Please Enter correct SD of Connection amount";
			$("#sdAmount").val("");
			showErrormsgboxTitle(msg);
		}
	}*/
}