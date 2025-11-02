$(document).ready(function() {
	$("#datatables").dataTable({
		"oLanguage" : {
			"sSearch" : ""
		},
		"aLengthMenu" : [ [ 5, 10, 15, -1 ], [ 5, 10, 15, "All" ] ],
		"iDisplayLength" : 5,
		"bInfo" : true,
		"lengthChange" : true

	});
	$("#previous").dataTable();
	$(".reset").click(function() {
		$("#postMethodForm").prop('action', '');
		$("#postMethodForm").prop('action', 'raBillGeneration.html');
		$("#postMethodForm").submit();

	});

	if ($("#saveMode").val() == 'V') {
		$("#raBillGeneration :input").prop("disabled", true);
		$("#backButton").prop("disabled", false);
	}
	
	$("#raTaxDetailsTab tbody tr").each(function(i){
			//$("#taxId" +i).find("option:selected").attr('code');
			
			$("#taxType" + i).attr('readonly', true);
		    $("#taxPercent" + i).attr('readonly', true);
			$("#taxFact" + i).attr('readonly', true);
			$("#taxValue" + i).attr('readonly', true);
		});
	
});

function getWorkName(obj) {
	var requestData = {
		"projId" : $(obj).val()
	}
	$('#workId').html('');
	$('#workId').append(
			$("<option></option>").attr("value", "").text(
					getLocalMessage('selectdropdown')));
	var response = __doAjaxRequest('raBillGeneration.html?worksName', 'post',
			requestData, false, 'html');
	var prePopulate = JSON.parse(response);

	$.each(prePopulate, function(index, value) {
		$('#workId').append(
				$("<option></option>").attr("value", value.workId).text(
						(value.workName)));
	});
	$('#workId').trigger("chosen:updated");
}

function openRaBillGeneration() {
	
	var errorList = [];
	var projId = $("#projId").val();
	var workId = $("#workId").val();
	if (projId == '') {
		errorList.push(getLocalMessage('Please Select Project Name'));
		displayErrorsOnPage(errorList);
		return false;
	}
	if (workId == '') {
		errorList.push(getLocalMessage('Please Select Work Name'));
		displayErrorsOnPage(errorList);
		return false;
	}
	var divName = formDivName;
	var url = "raBillGeneration.html?CreateRaBill";
	data = {
		"projId" : projId,
		"workId" : workId,
	};
	var response = __doAjaxRequest(url, 'post', data, false, 'html');
	$('.content').removeClass('ajaxloader');
	$(divName).html(response);
}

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
						var taxValue = $("#taxValue" + i).val();
						var rowCount = i + 1;
						var taxDet = $("#taxId" +i).find("option:selected").text();
						if(taxDet =='Other Deduction Tax' || taxDet =='Withheld Deduction Tax'){
							if (taxValue == "" || taxValue == null) {
								errorList
										.push(getLocalMessage("Please Enter Tax Value For Entry No.")
												+ rowCount);
							}
						}
						else {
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
							if (taxValue == "" || taxValue == null) {
								errorList
										.push(getLocalMessage("Please Enter Tax Value For Entry No.")
												+ rowCount);
							}
							/*if (taxFactCode == 'PER') {
								if (taxPercent != "" && taxPercent > 100) {
									errorList
											.push(getLocalMessage("Please Enter Tax Value Less Than  Or Equal To Hundred Percent For Entry No.")
													+ rowCount);
								}
							}*/
						}												
					});

	return errorList;

}

function calculateMbTotal() {
	
	var sum = 0;
	$('#mbTable tbody .appendableClass').each(function(i) {

		var mbAmount = parseFloat($("#mbAmount" + i).val());
		var ChkBx = $("#check" + i).is(':checked');
		if (ChkBx) {
			if ((!isNaN(mbAmount))) {
				sum += mbAmount;
			}
		}

	});
	if (!isNaN(sum)) {
		$("#mbTotal").val(sum.toFixed(2));
	}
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
					$("#taxPercent" + i).attr('disabled', false);
					$("#taxValue" + i).attr('readonly', true);
					$("#taxValue" + i).val('');
				} else {
					$("#taxPercent" + i).val('');
					$("#taxPercent" + i).attr('disabled', true);
					$("#taxValue" + i).attr('readonly', false);
					$("#taxValue" + i).val('');
				}

	//		});
	calculateTotalAmt();
	$('#raTaxDetailsTab').DataTable();
}

function calculateAmt(obj) {
	
	var errorList = [];
	var sum = $("#mbTotal").val();
	var taxVal = $(obj).val();
	var taxPercent = $(obj).attr("id");

	var num = taxPercent.replace(/\D/g, '');
	if(taxVal > 100){
		errorList.push(getLocalMessage('Please Enter Tax Percentage Less Than Hundred '));
		displayErrorsOnPage(errorList);
		return false;
	}

	if (!isNaN(taxVal) && taxVal !== '') {
		if (!isNaN(sum) && sum != 0) {

			var amt = (parseFloat(sum) * parseFloat(taxVal)) / 100;
			$("#taxValue" + parseFloat(num)).val(amt.toFixed(2));
			if ($.fn.DataTable.isDataTable('#raTaxDetailsTab')) {
				$('#raTaxDetailsTab').DataTable().destroy();
			}
			calculateTotalAmt();
			$('#raTaxDetailsTab').DataTable();
		} else {
			$(obj).val('');
			errorList.push(getLocalMessage('Please Select MB Entry'));
			displayErrorsOnPage(errorList);
			return false;
		}
	}

}

function calculateTotalAmt() {
	
	var count = 0;
	var sum = $("#mbTotal").val();
	$("#raTaxDetailsTab tbody .appendableClass").each(function(i) {

		var taxValue = parseFloat($("#taxValue" + i).val());

		if ((!isNaN(taxValue))) {
			count += taxValue;
		}

	});
	if (!isNaN(count)) {
		$("#taxTotal").val(count.toFixed(2));

	}
	if (!isNaN(count) && sum != "") {
		$("#raBillAmt").val((parseFloat(count) + parseFloat(sum)).toFixed(2));

	}

}
function deleteTaxEntry(obj, ids) {
	deleteTableRow('raTaxDetailsTab', obj, ids);
	if ($.fn.DataTable.isDataTable('#raTaxDetailsTab')) {
		$('#raTaxDetailsTab').DataTable().destroy();
	}
	calculateTotalAmt();
	$('#raTaxDetailsTab').DataTable();
}

function saveData(obj, flag) {
	
	var errorList = [];
	var count = 0;
	if ($.fn.DataTable.isDataTable('#raTaxDetailsTab')) {
		$('#raTaxDetailsTab').DataTable().destroy();
	}
	$("#status").val(flag);
	errorList = validateTaxDetails();

	$('#mbTable tbody tr').each(function(i) {
		var ChkBx = $("#check" + i).is(':checked');
		if (ChkBx) {
			count++;
		}
	});
	if (count == 0) {
		errorList.push(getLocalMessage('Please Select Measurement Book Entry'));
	}

	if (errorList.length == 0) {
		var url = "raBillGeneration.html?paymentOrder";
		return saveOrUpdateForm(obj, "", url, 'saveform');
	} else {
		displayErrorsOnPage(errorList);
		$('#raTaxDetailsTab').DataTable();
	}

}

function searchRaBill() {
	
	var errorList = [];

	var projId = $("#projId").val();
	var workId = $("#workId").val();

	if (projId == '') {
		errorList.push(getLocalMessage('Please Select Project Name'));
	}
	if (workId == '') {
		errorList.push(getLocalMessage('Please Select Work Name'));
	}

	if (errorList.length == 0) {

		var requestData = '&projId=' + projId + '&workId=' + workId;
		var table = $('#datatables').DataTable();
		table.rows().remove().draw();
		$(".warning-div").hide();
		var ajaxResponse = doAjaxLoading('raBillGeneration.html?searchRaBill',
				requestData, 'html');
		var prePopulate = JSON.parse(ajaxResponse);
		var result = [];
		$
				.each(
						prePopulate,
						function(index) {
							var obj = prePopulate[index];
							if (obj.raStatus == 'Draft') {
								result
										.push([
											obj.projName,
											obj.workName,
											'<div style="display: flex; justify-content: center"> <div>'
											+ obj.raBillno
											+ '</div></div>',
											'<div style="display: flex; justify-content: center"> <div>'
											+ obj.raBillStringDate
											+ '</div></div>',
											'<div style="display: flex; justify-content: flex-end"> <div>'
											+ obj.raBillAmt
											+ '</div></div>',
											'<div style="display: flex; justify-content: center"> <div>'
											+ obj.raStatus
											+ '</div></div>',
											'<td >'
														+ '<button type="button"  class="btn btn-blue-2 btn-sm margin-right-10 margin-left-30"  onclick="getActionForDefination(\''
														+ obj.raId
														+ '\',\'V\')" title="View"><i class="fa fa-eye"></i></button>'
														+ '<button type="button" class="btn btn-warning btn-sm btn-sm margin-right-10" onclick="getActionForDefination(\''
														+ obj.raId
														+ '\',\'E\')"  title="Edit"><i class="fa fa-pencil"></i></button>' ]);
							} else if(obj.raStatus == 'Send For Approval'){
								
								result
								.push([
										obj.projName,
										obj.workName,
										'<div style="display: flex; justify-content: center"> <div>'
										+ obj.raBillno
										+ '</div></div>',
										'<div style="display: flex; justify-content: center"> <div>'
										+ obj.raBillStringDate
										+ '</div></div>',
										'<div style="display: flex; justify-content: flex-end"> <div>'
										+ obj.raBillAmt
										+ '</div></div>',
										'<div style="display: flex; justify-content: center"> <div>'
										+ obj.raStatus
										+ '</div></div>',
										'<td >'
												+ '<button type="button"  class="btn btn-blue-2 btn-sm margin-right-10 margin-left-30"  onclick="getActionForDefination(\''
												+ obj.raId
												+ '\',\'V\')" title="View"><i class="fa fa-eye"></i></button>']);
								
							} else {
								result
										.push([
												obj.projName,
												obj.workName,
												'<div style="display: flex; justify-content: center"> <div>'
												+ obj.raBillno
												+ '</div></div>',
												'<div style="display: flex; justify-content: center"> <div>'
												+ obj.raBillStringDate
												+ '</div></div>',
												'<div style="display: flex; justify-content: flex-end"> <div>'
												+ obj.raBillAmt
												+ '</div></div>',
												'<div style="display: flex; justify-content: center"> <div>'
												+ obj.raStatus
												+ '</div></div>',
												'<td >'
														+ '<button type="button"  class="btn btn-blue-2 btn-sm margin-right-10 margin-left-30"  onclick="getActionForDefination(\''
														+ obj.raId
														+ '\',\'V\')" title="View"><i class="fa fa-eye"></i></button>'
														+ '<button type="button"  class="btn btn-warning btn-sm margin-right-10 margin-left-10"  onclick="getPrintRABill(\''
														+ obj.raId
														+ '\',\'R\')" title="Print RA Bill"><i class="fa fa-print"></i></button>']);
							}

						});
		table.rows.add(result);
		table.draw();
		if (prePopulate.length == 0) {
			errorList
					.push(getLocalMessage("scheme.master.validation.nodatafound"));
			displayErrorsOnPage(errorList);
			$("#errorDiv").show();
		} else {
			$("#errorDiv").hide();
		}
	} else {
		errorList
				.push(getLocalMessage('Please Select or enter any one field to search records.'));
		displayErrorsOnPage(errorList);
	}
}

function getActionForDefination(raId, mode) {
	
	var divName = '.content-page';
	var url = "raBillGeneration.html?editRa";
	var actionParam = {
		'raId' : raId,
		'mode' : mode
	}
	var ajaxResponse = __doAjaxRequest(url, 'POST', actionParam, false, 'html');
	$(divName).removeClass('ajaxloader');
	$(divName).html(ajaxResponse);
	prepareTags();
}

function getPrintRABill(workNo, mode) {
	var divName = formDivName;
	var actionParam = {
		'appNo' : workNo,
	}
	var ajaxResponse = __doAjaxRequest('WorkMBApproval.html?printRABill',
			'post', actionParam, false, 'html');
	var divContents = ajaxResponse;
	$(divName).html(divContents);
	prepareTags();

}


function getTaxDeatils(){
	
	var ChkBx=0;
	$('#mbTable tbody .appendableClass').each(function(i) {
		var ChkBxs = $("#check" + i).is(':checked');
		if(ChkBxs){
			ChkBx=1;	
		}		
		 });
	var errorList = [];		
	 if(ChkBx == 0){
		 errorList.push(getLocalMessage('Please Select MB Entry'));
			displayErrorsOnPage(errorList);
			return false;
	 }
    	$("#raTaxDetailsTab tbody tr").each(function(i){
		if($("#taxId" +i).find("option:selected").attr('code') !=undefined){
		var taxDet = $("#taxId" +i).find("option:selected").attr('code').split(",");
		var taxDet1 = $("#taxId" +i).find("option:selected").text();
		if(taxDet1 =='Other Deduction Tax' || taxDet1 =='Withheld Deduction Tax'){
			$("#taxType" + i).val("")
		    $("#taxPercent" + i).val("");
			$("#taxFact" + i).val("");
			//$("#taxValue" + i).val("");			
			$("#taxType" + i).attr('readonly', true);
		    $("#taxPercent" + i).attr('readonly', true);
			$("#taxFact" + i).attr('readonly', true);
			$("#taxValue" + i).attr('readonly', false);
		}else{
			$("#taxType" + i).attr('readonly', true);
		    $("#taxPercent" + i).attr('readonly', true);
			$("#taxFact" + i).attr('readonly', true);
			$("#taxValue" + i).attr('readonly', true);
			
			$("#taxType" + i).val(taxDet[1]);
			$("#taxPercent" + i).val(taxDet[2]);
			$("#taxValue" + i).val(taxDet[3]);
			$("#taxFact" + i).val(taxDet[4]);
		
		 var amtType = $("#taxFact" +i).find("option:selected").attr('code');
		 if(amtType == 'PER'){
			  if(ChkBx!=0){
        	   	var sum = $("#mbTotal").val();
        	    if ((!isNaN(sum))) {
   			    var percentAmt= taxDet[2];
   			    var amt = (parseFloat(sum) * parseFloat(percentAmt)) / 100;
   			    $("#taxValue" + i).val(amt.toFixed(2));
   			    if ($.fn.DataTable.isDataTable('#raTaxDetailsTab')) {
   			    	$('#raTaxDetailsTab').DataTable().destroy();
   			    }
   			    calculateTotalAmt();
   			    $('#raTaxDetailsTab').DataTable();
        	    }  
           	}else{
           			errorList.push(getLocalMessage('Please Select MB Entry'));
           			displayErrorsOnPage(errorList);
           		}			
			} else if(amtType == 'AMT')	{
			calculateTotalAmt();
		 }
		}
		}else{
			$("#taxType" + i).val("");
			$("#taxPercent" + i).val("");
			$("#taxValue" + i).val("");
			$("#taxFact" + i).val("");
		}
	
});
    }		
	

