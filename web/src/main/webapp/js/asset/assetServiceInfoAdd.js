$(document).ready(
		function() {
			chosen();
			$("#serviceStartDate").datepicker(
					{
						dateFormat : 'dd/mm/yy',
						numberOfMonths : 1,

						onSelect : function(selected) {

							$("#serviceExpiryDate").datepicker("option",
									"serviceStartDate", selected)

						}

					});
			$("#serviceStartDate").keyup(function(e) {
				if (e.keyCode != 8) {
					if ($(this).val().length == 2) {
						$(this).val($(this).val() + "/");
					} else if ($(this).val().length == 5) {
						$(this).val($(this).val() + "/");
					}
				}
			});

			$('.decimal').on('input', function() {
				this.value = this.value.replace(/[^\d.]/g, '') // numbers and
				// decimals only
				.replace(/(\..*)\./g, '$1') // decimal can't exist more than
				// once
				.replace(/(\.[\d]{2})./g, '$1'); // max 2 digits after
				// decimal
			});

			$("#serviceExpiryDate").datepicker(
					{
						dateFormat : 'dd/mm/yy',
						numberOfMonths : 1,

						onSelect : function(selected) {

							$("#serviceStartDate").datepicker("option",
									"maxDate", selected)

						}

					});
			$("#serviceExpiryDate").keyup(function(e) {
				if (e.keyCode != 8) {
					if ($(this).val().length == 2) {
						$(this).val($(this).val() + "/");
					} else if ($(this).val().length == 5) {
						$(this).val($(this).val() + "/");
					}
				}
			});

		});

function saveAstServiceInfo(element) {

	
	var errorList = [];
	var serviceNo = $("#serviceNo").val();
	var serviceProvider = $("#serviceProvider").val();
	var bindingStatus = $("#bindingStatus1").val();
	var serviceStartDate = $("#serviceStartDate").val();
	var serviceExpiryDate = $("#serviceExpiryDate").val();
	if (serviceStartDate != "0" && serviceStartDate != undefined
			&& serviceStartDate != '') {
		errorList = dateValidation(errorList, 'serviceStartDate',
				'serviceExpiryDate');
		errorList = validateFutureDate(errorList, 'serviceStartDate');

	}
	if (serviceExpiryDate != "0" && serviceExpiryDate != undefined
			&& serviceExpiryDate != '') {
		errorList = dateValidation(errorList, 'serviceStartDate',
				'serviceExpiryDate');
		errorList = validateFutureDate(errorList, 'serviceExpiryDate');

	}
	if (serviceNo == "0" || serviceNo == undefined || serviceNo == '') {
		errorList.push(getLocalMessage("asset.service.serialno"));
	}
	if (serviceProvider == "0" || serviceProvider == undefined
			|| serviceProvider == '') {
		errorList.push(getLocalMessage("asset.service.provider"));
	}
	if (errorList.length > 0) {
		$("#errorDivAdd").show();
		showErrAstSer(errorList);
	} else {
		if (bindingStatus == 'C') {
			$('#addbut').prop('disabled', true);
		}
		var requestData = __serializeForm('#assetServiceAdd');
		var response = __doAjaxRequest(
				'AssetRegistration.html?saveAstServiceInfo', 'POST',
				requestData, false, '', element);
		if (response != false) {
			var hiddenVal = $(response).find('#bindingStatus1').val();
			if (hiddenVal == 'N') {
				var errorList = [];
				var divName = '.child-popup-dialog';	
				$(divName).removeClass('ajaxloader');
				$(divName).html(response);
			} else {
				$.fancybox.close();
				reloadData();
			}
		}

	}
}
function CloseFancyBox(element) {
	
	$.fancybox.close();

}
function reloadData() {
	
	var errorList = [];
	
	var requestData = __serializeForm('#assetServiceAdd');
	var table = $('#serviceDataTable').DataTable();
	table.rows().remove().draw();
	$(".warning-div").hide();
	
	var ajaxResponse = __doAjaxRequest('AssetRegistration.html?reloadData',
			'POST', requestData, false, 'json');
	
	var result = [];
	$
			.each(
					ajaxResponse,
					function(index) {
						var obj = ajaxResponse[index];
						result
								.push([
										obj.serviceNo,
										obj.serviceProvider,
										'<div class="text-center">'
												+ '<button type="button" class="btn btn-success btn-sm" onclick="createData('
												+ index
												+ ',this);" title="Add Data" style="text-align: center">'
												+ '<i class="fa fa-pencil"></i></button>'
												+ '</div>' ]);

					});
	table.rows.add(result);
	table.draw();
}

function showErrAstSer(errorList) {
	
	var errMsg = '<button type="button" class="close" aria-label="Close" src="css/images/close.png" onclick="closeErrBoxAstSer()"><span aria-hidden="true">&times;</span></button><ul>';
	$.each(errorList, function(index) {
		errMsg += '<li><i class="fa fa-exclamation-circle"></i>&nbsp;'
				+ errorList[index] + '</li>';
	});
	errMsg += '</ul>';
	$(".warning-div").html(errMsg);
	$(".warning-div").removeClass('hide')
	$('html,body').animate({
		scrollTop : 0
	}, 'slow');
	errorList = [];
}

function closeErrBoxAstSer() {
	$('.warning-div').addClass('hide');
}
