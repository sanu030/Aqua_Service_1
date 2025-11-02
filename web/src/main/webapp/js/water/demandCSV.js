$(document).ready(function() {
	
	$('#billDate').datepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		changeYear : true
	});

	$("#billDate").keyup(function(e) {

		if (e.keyCode != 8) {
			if ($(this).val().length == 2) {
				$(this).val($(this).val() + "/");
			} else if ($(this).val().length == 5) {
				$(this).val($(this).val() + "/");
			}
		}
	});
	
	$('#billDateTo').datepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		changeYear : true
	});

	$("#billDateTo").keyup(function(e) {

		if (e.keyCode != 8) {
			if ($(this).val().length == 2) {
				$(this).val($(this).val() + "/");
			} else if ($(this).val().length == 5) {
				$(this).val($(this).val() + "/");
			}
		}
	});
	
	
$("#billdateTo").hide();
	

});
function searchFormDemand(obj) {
	
	var errorList = [];
	var billdate = $("#billDate").val();
	var reportType=$("#reportType").val();
	
	if (billdate == 0 || billdate==null || billdate=="" ) {
		errorList.push(getLocalMessage("Water.validation.Bill.Date"));
	}
	
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		$("#errorDiv").hide();
		
	var requestData ="&billdate=" + billdate +"&reportType="+ reportType;
		/*var requestData = {
				'billdate' : billdate,
				'reportType':reportType,
				'billdateTo':billdateTo
			}*/
		var URL = 'DemandCSV.html?GetDemandReport';
        var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
        window.open(returnData,'_blank' );
	  }
  }

function searchFormDemandAdjustment(obj) {
	
	var errorList = [];
	var billdate = $("#billDate").val();
	var reportType=$("#reportType").val();
	
	if (billdate == 0 || billdate==null || billdate=="" ) {
		errorList.push(getLocalMessage("Water.validation.Bill.Date"));
	}
	
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		$("#errorDiv").hide();
		
	var requestData ="&billdate=" + billdate +"&reportType="+ reportType;
		/*var requestData = {
				'billdate' : billdate,
				'reportType':reportType,
				'billdateTo':billdateTo
			}*/
		var URL = 'DemandCSV.html?GetDemandAdjustmentReport';
        var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
        window.open(returnData,'_blank' );
	  }
  }

function searchFormDemandCrDr(obj) {
	
	var errorList = [];
	var billdate = $("#billDate").val();
	var reportType=$("#reportType").val();
	var billdateTo = $("#billDateTo").val();
	
	if (billdate == 0 || billdate==null || billdate=="" ) {
		errorList.push(getLocalMessage("Water.validation.frmDate"));
	}
	
	if (billdateTo == 0 || billdateTo==null || billdateTo=="" ) {
		errorList.push(getLocalMessage("Water.validation.toDate"));
	}
	
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		$("#errorDiv").hide();
		
	var requestData ="&billdate=" + billdate +"&reportType="+ reportType + "&billdateTo=" + billdateTo;
		/*var requestData = {
				'billdate' : billdate,
				'reportType':reportType,
				'billdateTo':billdateTo
			}*/
		var URL = 'DemandCSV.html?GetDemandCrDrReport';
        var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
        window.open(returnData,'_blank' );
	  }
  }

function searchFormCollection(obj) {
	
	var errorList = [];
	var billdate = $("#billDate").val();
	var reportType=$("#reportType").val();

	
	if (billdate == 0 || billdate==null || billdate=="" ) {
		errorList.push(getLocalMessage("Water.validation.Bill.Date"));
	}
	
	
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		$("#errorDiv").hide();
		
	var requestData ="&billdate=" + billdate +"&reportType="+ reportType;
		/*var requestData = {
				'billdate' : billdate,
				'reportType':reportType,
				'billdateTo':billdateTo
			}*/
		var URL = 'DemandCSV.html?GetCollectionReport';
        var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
        window.open(returnData,'_blank' );
	  }
  }
/**/
function searchFormForfeiture(obj) {
	
	var errorList = [];
	var billdate = $("#billDate").val();
	/*var locID = $("#locationId").val();*/
	var reportType=$("#reportType").val();
	
	if (billdate == 0 || billdate==null || billdate=="" ) {
		errorList.push(getLocalMessage("Water.validation.Bill.Date"));
	}
	
	/*if (locID == null || locID == "0" || locID == "") {
		
		errorList.push(getLocalMessage("Water.validation.Ward"));
	}*/
	
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		$("#errorDiv").hide();
		
	var requestData ="&billdate=" + billdate +"&reportType="+ reportType;
		/*var requestData = {
				'billdate' : billdate,
				'reportType':reportType,
				'billdateTo':billdateTo
			}*/
		var URL = 'DemandCSV.html?GetForfeitureReport';
        var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
        window.open(returnData,'_blank' );
	  }
  }

/* */
function searchFormDisCheque(obj) {
	
	var errorList = [];
	var billdate = $("#billDate").val();
	var reportType=$("#reportType").val();
	
	if (billdate == 0 || billdate==null || billdate=="" ) {
		errorList.push(getLocalMessage("Water.validation.Bill.Date"));
	}
	
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		$("#errorDiv").hide();
		
	var requestData ="&billdate=" + billdate +"&reportType="+ reportType;
		/*var requestData = {
				'billdate' : billdate,
				'reportType':reportType,
				'billdateTo':billdateTo
			}*/
		var URL = 'DemandCSV.html?GetDisChequeReport';
        var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
        window.open(returnData,'_blank' );
	  }
  }

function searchFormRefund(obj) {
	
	var errorList = [];
	var billdate = $("#billDate").val();
	var reportType=$("#reportType").val();
	
	if (billdate == 0 || billdate==null || billdate=="" ) {
		errorList.push(getLocalMessage("Water.validation.Bill.Date"));
	}
	
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		$("#errorDiv").hide();
		
	var requestData ="&billdate="+billdate+"&reportType="+reportType;
		/*var requestData = {
				'billdate' : billdate,
				'reportType':reportType,
				'billdateTo':billdateTo
			}*/
		var URL = 'DemandCSV.html?GetRefundCsvReport';
        var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
        window.open(returnData,'_blank' );
	  }
  }

function searchFormPriorCollection(obj) {
	
	var errorList = [];
	var billdate = $("#billDate").val();
	var reportType=$("#reportType").val();
	
	if (billdate == 0 || billdate==null || billdate=="" ) {
		errorList.push(getLocalMessage("Water.validation.Bill.Date"));
	}
	
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		$("#errorDiv").hide();
	
	var requestData ="&billdate="+billdate+"&reportType="+reportType;
		/*var requestData = {
				'billdate' : billdate,
				'reportType':reportType,
				'billdateTo':billdateTo
			}*/
		var URL = 'DemandCSV.html?GetPriorCollectionCsvReport';
        var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
        window.open(returnData,'_blank' );
	  }
  }

function searchFormNEFT(obj) {
	
	var errorList = [];
	var billdate = $("#billDate").val();
	var reportType=$("#reportType").val();
	
	if (billdate == 0 || billdate==null || billdate=="" ) {
		errorList.push(getLocalMessage("Water.validation.Bill.Date"));
	}
	
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		$("#errorDiv").hide();
		
	var requestData ="&billdate="+billdate+"&reportType="+reportType;
		/*var requestData = {
				'billdate' : billdate,
				'reportType':reportType,
				'billdateTo':billdateTo
			}*/
		var URL = 'DemandCSV.html?GetNeftCsvReport';
        var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
        window.open(returnData,'_blank' );
	  }
  }

function searchFormOnlinePayment(obj) {
	
	var errorList = [];
	var billdate = $("#billDate").val();
	var reportType=$("#reportType").val();
	
	if (billdate == 0 || billdate==null || billdate=="" ) {
		errorList.push(getLocalMessage("Water.validation.Bill.Date"));
	}
	
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		$("#errorDiv").hide();
		
	var requestData ="&billdate="+billdate+"&reportType="+reportType;
		/*var requestData = {
				'billdate' : billdate,
				'reportType':reportType,
				'billdateTo':billdateTo
			}*/
		var URL = 'DemandCSV.html?GetOnlinePaymentCsvReport';
        var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
        window.open(returnData,'_blank' );
	  }
  }

function searchFormPriorBillCollection(obj) {
	
	var errorList = [];
	var billdate = $("#billDate").val();
	
	
	if (billdate == 0 || billdate==null || billdate=="" ) {
		errorList.push(getLocalMessage("Water.validation.Bill.Date"));
	}
	
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		$("#errorDiv").hide();
	
	var requestData ="&billdate="+billdate;
		/*var requestData = {
				'billdate' : billdate,
				'reportType':reportType,
				'billdateTo':billdateTo
			}*/
		var URL = 'DemandCSV.html?GetPriorBillCollectionCsvReport';
        var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
        window.open(returnData,'_blank' );
	  }
  }

function searchFormPriorDishonouredCheque(obj) {
	
	var errorList = [];
	var billdate = $("#billDate").val();
	
	
	if (billdate == 0 || billdate==null || billdate=="" ) {
		errorList.push(getLocalMessage("Water.validation.Bill.Date"));
	}
	
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		$("#errorDiv").hide();
	
	var requestData ="&billdate="+billdate;
		/*var requestData = {
				'billdate' : billdate,
				'reportType':reportType,
				'billdateTo':billdateTo
			}*/
		var URL = 'DemandCSV.html?GetPriorDishonoredChequeCsvReport';
        var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
        window.open(returnData,'_blank' );
	  }
  }

function searchFormPriorBackChargeCSV(obj) {
	
	var errorList = [];
	var billdate = $("#billDate").val();
	
	
	if (billdate == 0 || billdate==null || billdate=="" ) {
		errorList.push(getLocalMessage("Water.validation.Bill.Date"));
	}
	
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		$("#errorDiv").hide();
	
	var requestData ="&billdate="+billdate;
		/*var requestData = {
				'billdate' : billdate,
				'reportType':reportType,
				'billdateTo':billdateTo
			}*/
		var URL = 'DemandCSV.html?GetBackChargeCSV';
        var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
        window.open(returnData,'_blank' );
	  }
  }

function searchFormExcessAdjustment(obj) {
	
	var errorList = [];
	var billdate = $("#billDate").val();
	
	
	if (billdate == 0 || billdate==null || billdate=="" ) {
		errorList.push(getLocalMessage("Water.validation.Bill.Date"));
	}
	
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		$("#errorDiv").hide();
	
	var requestData ="&billdate="+billdate;
		/*var requestData = {
				'billdate' : billdate,
				'reportType':reportType,
				'billdateTo':billdateTo
			}*/
		var URL = 'DemandCSV.html?getExcessAdjustmentCSVReport';
        var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
        window.open(returnData,'_blank' );
	  }
  }

function searchFormCR(obj) {
	
	var errorList = [];
	var billdate = $("#billDate").val();
	var reportType=$("#reportType").val();

	
	if (billdate == 0 || billdate==null || billdate=="" ) {
		errorList.push(getLocalMessage("Water.validation.Bill.Date"));
	}
	
	
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		$("#errorDiv").hide();
		
	var requestData ="&billdate=" + billdate +"&reportType="+ reportType;
		/*var requestData = {
				'billdate' : billdate,
				'reportType':reportType,
				'billdateTo':billdateTo
			}*/
		var URL = 'DemandCSV.html?GetCR_CSVReport';
        var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
        window.open(returnData,'_blank' );
	  }
  }

/*function searchFormDR(obj) {
	
	var errorList = [];
	var billdate = $("#billDate").val();
	var reportType=$("#reportType").val();

	
	if (billdate == 0 || billdate==null || billdate=="" ) {
		errorList.push(getLocalMessage("Water.validation.Bill.Date"));
	}
	
	
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		$("#errorDiv").hide();
		
	var requestData ="&billdate=" + billdate +"&reportType="+ reportType;
		var requestData = {
				'billdate' : billdate,
				'reportType':reportType,
				'billdateTo':billdateTo
			}
		var URL = 'DemandCSV.html?GetDR_CSVReport';
        var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
        window.open(returnData,'_blank' );
	  }
  }
*/

function searchFormDR(obj) {
	
	var errorList = [];
	var billdate = $("#billDate").val();
	var reportType=$("#reportType").val();
	var billdateTo = $("#billDateTo").val();
	
	if (billdate == 0 || billdate==null || billdate=="" ) {
		errorList.push(getLocalMessage("Water.validation.frmDate"));
	}
	
	if (billdateTo == 0 || billdateTo==null || billdateTo=="" ) {
		errorList.push(getLocalMessage("Water.validation.toDate"));
	}
	
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		$("#errorDiv").hide();
		
	var requestData ="&billdate=" + billdate +"&reportType="+ reportType + "&billdateTo=" + billdateTo;
		/*var requestData = {
				'billdate' : billdate,
				'reportType':reportType,
				'billdateTo':billdateTo
			}*/
		var URL = 'DemandCSV.html?GetDR_CSVReport';
        var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
        window.open(returnData,'_blank' );
	  }
  }


function searchFormDisputeAmountAdjustment(obj) {
	
	var errorList = [];
	var billdate = $("#billDate").val();
	var reportType=$("#reportType").val();
	var billdateTo = $("#billDateTo").val();
	
	if (billdate == 0 || billdate==null || billdate=="" ) {
		errorList.push(getLocalMessage("Water.validation.frmDate"));
	}
	
	if (billdateTo == 0 || billdateTo==null || billdateTo=="" ) {
		errorList.push(getLocalMessage("Water.validation.toDate"));
	}
	
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		$("#errorDiv").hide();
		
	var requestData ="&billdate=" + billdate +"&reportType="+ reportType + "&billdateTo=" + billdateTo;
		/*var requestData = {
				'billdate' : billdate,
				'reportType':reportType,
				'billdateTo':billdateTo
			}*/
		var URL = 'DemandCSV.html?GetDisputeAmountAdjustmentCSV';
        var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
        window.open(returnData,'_blank' );
	  }
  }



function searchFormbbpsCollection(obj) {
	
	var errorList = [];
	var billdate = $("#billDate").val();
	var reportType=$("#reportType").val();

	
	if (billdate == 0 || billdate==null || billdate=="" ) {
		errorList.push(getLocalMessage("Water.validation.Bill.Date"));
	}
	
	
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		$("#errorDiv").hide();
		
	var requestData ="&billdate=" + billdate +"&reportType="+ reportType;
		/*var requestData = {
				'billdate' : billdate,
				'reportType':reportType,
				'billdateTo':billdateTo
			}*/
		var URL = 'DemandCSV.html?GetbbpsCollectionReport';
        var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
        window.open(returnData,'_blank' );
	  }
  }

