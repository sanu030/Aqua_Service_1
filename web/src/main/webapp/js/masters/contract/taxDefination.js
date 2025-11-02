function addTaxDetails() {
	
	var errorList = [];
	errorList = validateTaxDetails();
	if (errorList.length == 0) {
		addTableRow('raTaxDetailsTab');
	} else {
		$('#raTaxDetailsTab').DataTable();
		displayErrorsOnPage(errorList);
	}
}

function validateTaxDetails() {
	
	var errorList = [];
	var taxList = [];
	if ($.fn.DataTable.isDataTable('#raTaxDetailsTab')) {
		$('#raTaxDetailsTab').DataTable().destroy();
	}
	$("#raTaxDetailsTab tbody tr")
			.each(
					function(i) {
						var taxId = $("#taxId" + i).val();
						var taxType = $("#taxType" + i).val();
						var taxFact = $("#taxFact" + i).val();
						var taxFactCode = $("#taxFact" + i).find(
								"option:selected").attr('code');
						var taxPercent = $("#taxPercent" + i).val();
						var rowCount = i + 1;

						if (taxId == "" || taxId == null) {
							errorList
									.push(getLocalMessage("Please Select Tax Category For Entry No.")
											+ rowCount);
						} else {

							if (taxList.includes(taxId)) {
								errorList
										.push(getLocalMessage("Duplicate Tax Category For Entry No.")
												+ rowCount);
							}
							if (errorList.length == 0) {
								taxList.push(taxId);
							}

						}

						if (taxType == "" || taxType == null) {
							errorList
									.push(getLocalMessage("Please Select Tax Type For Entry No.")
											+ rowCount);
						}
						if (taxFact == "" || taxFact == null) {
							errorList
									.push(getLocalMessage("Please Select Tax Factor For Entry No.")
											+ rowCount);
						}
						
						if (taxFactCode == 'PER') {
							if (taxPercent != "" && taxPercent > 100) {
								errorList
										.push(getLocalMessage("Please Enter Tax Value Less Than  Or Equal To Hundred Percent For Entry No.")
												+ rowCount);
							}
						}

					});

	return errorList;

}


function getTaxPerCent(obj) {
	
	var errorList = [];
	var taxPercent = $(obj).attr("id");

	var i = taxPercent.replace(/\D/g, '');
	
	if ($.fn.DataTable.isDataTable('#raTaxDetailsTab')) {
		$('#raTaxDetailsTab').DataTable().destroy();
	}

	/*$("#raTaxDetailsTab tbody .appendableClass").each(
			function(i) {*/

				var taxFact = $("#taxFact" + i).val();
				var taxFactCode = $("#taxFact" + i).find("option:selected")
						.attr('code');

				if (taxFactCode == 'PER') {
					$("#taxPercent" + i).attr('readonly', false);
					$("#taxValue" + i).attr('readonly', true);
					$("#taxValue" + i).val('');
					$("#taxPercent" + i).val('');
				} else {
					$("#taxPercent" + i).attr('readonly', true);
					$("#taxValue" + i).attr('readonly', false);
					$("#taxValue" + i).val('');
					$("#taxPercent" + i).val('');
				}

	//		});
	$('#raTaxDetailsTab').DataTable();
}

function deleteTaxEntry(obj, ids) {
	deleteTableRow('raTaxDetailsTab', obj, ids);
	if ($.fn.DataTable.isDataTable('#raTaxDetailsTab')) {
		$('#raTaxDetailsTab').DataTable().destroy();
	}
	$('#raTaxDetailsTab').DataTable();
}

function saveData(obj) {
	
	var errorList = [];
	var count = 0;
	if ($.fn.DataTable.isDataTable('#raTaxDetailsTab')) {
		$('#raTaxDetailsTab').DataTable().destroy();
	}
	errorList = validateTaxDetails();

	if (errorList.length == 0) {
		var url = "TaxDefination.html";
		return saveOrUpdateForm(obj, "", url, 'saveform');
	} else {
		displayErrorsOnPage(errorList);
		$('#raTaxDetailsTab').DataTable();
	}

}