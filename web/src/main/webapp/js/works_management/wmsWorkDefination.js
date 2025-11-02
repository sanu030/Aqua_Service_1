var WorkDefURL = "WmsWorkDefinationMaster.html";
var removeAssetIdArray = [];
var removeYearIdArray = [];
var removeFileIdArray = [];
var removeSancDetIdArray = [];
$(document)
		.ready(
				function() {
					
					getTotalAmount();
					$("input").on(
							"keypress",
							function(e) {
								if ((e.which === 32 && !this.value.length)
										|| e.which == 13 || e.which == 34
										|| e.which == 39)
									e.preventDefault();
							});

					$("#datatables").dataTable(
							{
								"oLanguage" : {
									"sSearch" : ""
								},
								"aLengthMenu" : [ [ 5, 10, 15, -1 ],
										[ 5, 10, 15, "All" ] ],
								"iDisplayLength" : 5,
								"bInfo" : true,
								"lengthChange" : true
							});

					$('#WmsWorkDefinationMaster').validate({
						onkeyup : function(element) {
							this.element(element);
							console.log('onkeyup fired');
						},
						onfocusout : function(element) {
							this.element(element);
							console.log('onfocusout fired');
						}
					});

					$('.datepicker').datepicker({
						dateFormat : 'dd/mm/yy',
						changeMonth : true,
						changeYear : true,
						maxDate : '-0d',
						yearRange : "-100:-0"
					});

					$('.datepickerSanction').datepicker({
						dateFormat : 'dd/mm/yy',
						changeMonth : true,
						changeYear : true,
						maxDate : '-0d',
						yearRange : "-100:-0"
					});

					$('.datepickerEndDate').datepicker({
						dateFormat : 'dd/mm/yy',
						changeMonth : true,
						changeYear : true,
						yearRange : "1900:2200"
					});

					$(".worksDate").bind("keyup change", function(e) {
						if (e.keyCode != 8) {
							if ($(this).val().length == 2) {
								$(this).val($(this).val() + "/");
							} else if ($(this).val().length == 5) {
								$(this).val($(this).val() + "/");
							}
						}
					});
					if ($("#mode").val() == 'E') {
						$('.SanctionDetailsClass')
								.each(
										function(i) {
											var sancNature = $(
													'#sancNature' + i).find(
													"option:selected").val();
											var workSancNo = $(
													'#workSancNo' + i).val();
											if (sancNature == 'A'
													&& workSancNo != '') {
												$('#sancNature' + i).attr(
														"readonly", true);
												$('#deptId' + i).attr(
														"readonly", true);
												$('#workDesignBy' + i).prop(
														"readonly", true);
												$('#workSancBy' + i).prop(
														"readonly", true);
												$('#workSancNo' + i).prop(
														"readonly", true);
												$('#workSancDate' + i).prop(
														"readonly", true);
											} else {
												$('#sancNature' + i).attr(
														"readonly", false);
												$('#deptId' + i).attr(
														"readonly", false);
												$('#workDesignBy' + i).prop(
														"readonly", false);
												$('#workSancBy' + i).prop(
														"readonly", false);
												$('#workSancNo' + i).prop(
														"readonly", false);
												$('#workSancDate' + i).prop(
														"readonly", false);
											}
										});
					}

					var dateFields = $('.datepicker');
					dateFields.each(function() {
						var fieldValue = $(this).val();
						if (fieldValue.length > 10) {
							$(this).val(fieldValue.substr(0, 10));
						}
					});

					var datepickerEndDate = $('.datepickerEndDate');
					datepickerEndDate.each(function() {
						var fieldValue = $(this).val();
						if (fieldValue.length > 10) {
							$(this).val(fieldValue.substr(0, 10));
						}
					});

					var cpdMode = $("#cpdMode").val();
					var errorList = [];
					if (cpdMode == "") {
						errorList
								.push(getLocalMessage("work.Def.valid.setSLI"));
						displayErrorsOnPage(errorList);
					}

					$("#addWorkDefination")
							.click(
									function() {
										
										var errorList = [];
										var isDefaulValue = __doAjaxRequest(
												WorkDefURL
														+ '?checkForDefaultSLI',
												'POST', {}, false, 'json');
										if (isDefaulValue == "N") {
											errorList
													.push(getLocalMessage("work.Def.valid.setSLI"));
											displayErrorsOnPage(errorList);
										} else {
											var divName = '.content-page';
											var ajaxResponse = __doAjaxRequest(
													WorkDefURL + '?form',
													'POST', {}, false, 'html');
											$('.content').removeClass(
													'ajaxloader');
											$(divName).html(ajaxResponse);
										}

									});

					$("#resetWorkDef").click(
							function() {
								var divName = '.content-page';
								var ajaxResponse = __doAjaxRequest(WorkDefURL
										+ '?form', 'POST', {}, false, 'html');
								$('.content').removeClass('ajaxloader');
								$(divName).html(ajaxResponse);
							});

					$("#searchWorkDef")
							.click(
									function() {
										var errorList = [];
										var workcode = $('#workcode').val();
										var workName = $('#workName').val();
										var workStartDate = $('#workStartDate')
												.val();
										var workEndDate = $('#workEndDate')
												.val();
										var projId = $('#projId').val();
										var workType = $('#workType').val();
										var workProjPhase = $('#workProjPhase')
												.val();
										if (workcode != '' || workName != ''
												|| workStartDate != ''
												|| workEndDate != ''
												|| projId != ''
												|| workType != "0"
												|| workProjPhase != "0") {
											if ((workStartDate != '' && workEndDate == '')
													|| (workStartDate == '' && workEndDate != '')) {
												errorList
														.push(getLocalMessage('work.Def.valid.startdate.enddate'));
											}
											if (errorList.length > 0) {
												displayErrorsOnPage(errorList);
											} else {
												var table = $('#datatables')
														.DataTable();
												table.rows().remove().draw();
												$(".warning-div").hide();
												var theForm = "#WmsWorkDefinationMaster";
												var requestData = __serializeForm(theForm);

												var ajaxResponse = __doAjaxRequest(
														WorkDefURL
																+ '?filterRecords',
														'POST', requestData,
														false, 'json');
												var result = [];
												$
														.each(
																ajaxResponse,
																function(index) {
																	var obj = ajaxResponse[index];
																	result
																			.push([
																					obj.projName,
																					obj.workName,
																					obj.workcode,
																					obj.startDateDesc,
																					obj.endDateDesc,
																					obj.workTypeDesc,
																					obj.workProjPhaseDesc,
																					'<td>'
																							+ '<button type="button"  class="btn btn-blue-2 btn-sm margin-right-5 "  onClick="viewWorkDef(\''
																							+ obj.workId
																							+ '\')" title="View Work Definition"><i class="fa fa-eye"></i></button>'
																							+ '<button type="button" class="btn btn-success btn-sm margin-right-10" onClick="editWorkDef(\''
																							+ obj.workId
																							+ '\')"  title="Edit Work Definition"><i class="fa fa-pencil"></i></button>'
																							+ '</td>' ]);
																});
												table.rows.add(result);
												table.draw();
											}
										} else {
											errorList
													.push(getLocalMessage('work.Def.valid.select.any.field'));
											displayErrorsOnPage(errorList);
										}
									});

				});

function getTotalAmount() {
	
	$("#totalAmount").val("0.00");
	var amount = 0;
	var rowCount = $('#finance tr').length;
	for (var m = 0; m <= rowCount - 1; m++) {
		var n = parseFloat(parseFloat($("#yeBugAmount" + m).val()));
		if (isNaN(n)) {
			return n = 0;
		}
		amount += n;
		var result = amount.toFixed(2);
		$("#totalAmount").val(result);
	}
}

function getProjCode() {
	var selectedType = $("#projId").find("option:selected").attr('code');
	$("#projCode").val(selectedType);
}

function editWorkDef(workId) {
	var errorList = [];
	var isDefaulValue = __doAjaxRequest(WorkDefURL + '?checkForDefaultSLI',
			'POST', {}, false, 'json');
	if (isDefaulValue == "N") {
		errorList.push(getLocalMessage("work.Def.valid.setSLI"));
		displayErrorsOnPage(errorList);
	} else {
		var divName = '.content-page';
		var requestData = 'workId=' + workId + '&type=E';
		var ajaxResponse = __doAjaxRequest(WorkDefURL + '?formForUpdate',
				'POST', requestData, false, 'html');
		$('.content').removeClass('ajaxloader');
		$(divName).html(ajaxResponse);
	}
}

function viewWorkDef(workId) {
	var errorList = [];
	var isDefaulValue = __doAjaxRequest(WorkDefURL + '?checkForDefaultSLI',
			'POST', {}, false, 'json');
	if (isDefaulValue == "N") {
		errorList.push(getLocalMessage("work.Def.valid.setSLI"));
		displayErrorsOnPage(errorList);
	} else {
		var divName = '.content-page';
		var requestData = 'workId=' + workId + '&type=V';
		var ajaxResponse = __doAjaxRequest(WorkDefURL + '?formForUpdate',
				'POST', requestData, false, 'html');
		$('.content').removeClass('ajaxloader');
		$(divName).html(ajaxResponse);
		$("#WmsWorkDefinationMaster :input").prop("disabled", true);
		$("#button-Cancel").prop("disabled", false);
	}

}

$("#finance").on("click", '.addButton', function(e) {
	var errorList = [];
	errorList = validateFinancialDetails(errorList);
	if (errorList.length == 0) {
		var removedRow = $('#finance tr').last().remove();
		var content = $('#finance tr').last().clone();
		$('#finance tr').last().after(content);
		$('#finance tr').last().after(removedRow);
		content.find("select").val("");
		content.find("input:hidden").val("");
		content.find("input:text").val('');
		reOrderWorkDefTableSequence();
	} else {
		displayErrorsOnPage(errorList);
	}

});

function validateFinancialDetails(errorList) {
	$(".finacialInf")
			.each(
					function(i) {
						var financeCodeDesc = $("#financeCodeDesc" + i).val();
						var faYearId = $("#faYearId" + i).val();
						var yearPercntWork = $("#yearPercntWork" + i).val();
						var yeDocRefNo = $("#yeDocRefNo" + i).val();
						var yeBugAmount = $("#yeBugAmount" + i).val();
						var cpdMode = $("#cpdMode").val();
						var sacHeadId = $("#sacHeadId" + i).val();
						var row = i + 1;
						if (cpdMode == 'L') {
							if (sacHeadId == '') {
								errorList
										.push(getLocalMessage("work.Def.valid.select.finCode")
												+ " - " + row);
							}
						} else {
							if (financeCodeDesc == '') {
								errorList
										.push(getLocalMessage("work.Def.valid.enter.finCode")
												+ " - " + row);
							}
						}
						if (faYearId == "" || faYearId == null) {
							errorList
									.push(getLocalMessage("work.Def.valid.selectFinYear")
											+ " - " + row);
						}
						if (yearPercntWork == "" || yearPercntWork == null) {
							errorList
									.push(getLocalMessage("work.Def.valid.enter.pergcentage")
											+ " - " + row);
						}

						if (yearPercntWork > 100.00) {
							errorList
									.push(getLocalMessage("work.Def.valid.percentage")
											+ " - " + row);
						}
						if (yeDocRefNo == "" || yeDocRefNo == null) {
							errorList
									.push(getLocalMessage("work.Def.valid.enter.doc.ref.no")
											+ " - " + row);
						}
						if (yeBugAmount == "" || yeBugAmount == null) {
							errorList
									.push(getLocalMessage("work.Def.valid.enter.appv.amount")
											+ " - " + row);
						}
					});

	return errorList;
}

function validateAssetDetails(errorList) {
	$(".assetInf")
			.each(
					function(i) {
						var assetCode = $("#assetCode" + i).val();
						var assetName = $("#assetName" + i).val();
						var assetCategory = $("#assetCategory" + i).val();
						var assetDepartment = $("#assetDepartment" + i).val();
						var assetLocation = $("#assetLocation" + i).val();
						if (assetCode == "" && assetName == ""
								&& assetCategory == "" && assetDepartment == ""
								&& assetLocation == "") {
							errorList
									.push(getLocalMessage("work.Def.valid.select.any.asset"));
						}
					});
	return errorList;
}

$("#finance").on(
		"click",
		'.delButton',
		function(e) {

			var errorList = [];
			var countRows = -1;
			$('.finacialInf').each(function(i) {
				if ($(this).closest('tr').is(':visible')) {
					countRows = countRows + 1;
				}
			});
			var row = countRows;
			if (row == 0) {
				$("#faYearId0").val("");
				$("#sacHeadId0").val("");
				$("#yearPercntWork0").val("");
				$("#yeDocRefNo0").val("");
				$("#yeBugAmount0").val("");
				var deletedYearId = $(this).parent().parent().find(
						'input[type=hidden]:first').attr('value');

				if (deletedYearId != '') {
					removeYearIdArray.push(deletedYearId);
				}
			}
			if (row != 0) {
				$(this).parent().parent().remove();
				row--;
				var deletedYearId = $(this).parent().parent().find(
						'input[type=hidden]:first').attr('value');
				if (deletedYearId != '') {
					removeYearIdArray.push(deletedYearId);
				}
			}
			$('#removeYearIds').val(removeYearIdArray);
			reOrderWorkDefTableSequence();
			getTotalAmount();
			e.preventDefault();
		});

function reOrderWorkDefTableSequence() {
	var cpdMode = $("#cpdMode").val();
	if (cpdMode == 'L') {
		$(".finacialInf")
				.each(
						function(i) {
							$(this).find("input:hidden:eq(0)").attr("id",
									"yearId" + (i)).attr("name",
									"wmsDto.yearDtos[" + (i) + "].yearId");
							$(this).find("input:hidden:eq(1)").attr("id",
									"finActiveFlag" + (i)).val("A");
							$(this).find("select:eq(0)").attr("id",
									"faYearId" + (i)).attr("name",
									"wmsDto.yearDtos[" + (i) + "].faYearId")
									.attr("onchange",
											"resetFinanceCode(this," + i + ")");
							$(this).find("select:eq(1)").attr("id",
									"sacHeadId" + (i)).attr("name",
									"wmsDto.yearDtos[" + (i) + "].sacHeadId")
									.attr(
											"onchange",
											"checkForDuplicateHeadCode(this,"
													+ i + ")");
							$(this).find("input:text:eq(0)").attr("id",
									"yearPercntWork" + (i)).attr(
									"name",
									"wmsDto.yearDtos[" + (i)
											+ "].yearPercntWork");
							$(this).find("input:text:eq(1)").attr("id",
									"yeDocRefNo" + (i)).attr("name",
									"wmsDto.yearDtos[" + (i) + "].yeDocRefNo");
							$(this).find("input:text:eq(2)").attr("id",
									"yeBugAmount" + (i)).attr("name",
									"wmsDto.yearDtos[" + (i) + "].yeBugAmount")
									.addClass("Comp");

							$(this).find("input:hidden:eq(1)").attr(
									"name",
									"wmsDto.yearDtos[" + (i)
											+ "].finActiveFlag");
						});
	} else {
		$(".finacialInf").each(
				function(i) {
					$(this).find("input:hidden:eq(0)").attr("id",
							"yearId" + (i)).attr("name",
							"wmsDto.yearDtos[" + (i) + "].yearId");
					$(this).find("input:hidden:eq(1)").attr("id",
							"finActiveFlag" + (i)).val("A");
					$(this).find("select:eq(0)").attr("id", "faYearId" + (i))
							.attr("name",
									"wmsDto.yearDtos[" + (i) + "].faYearId")
							.attr("onchange",
									"resetFinanceCode(this," + i + ")");
					$(this).find("input:text:eq(0)").attr("id",
							"financeCodeDesc" + (i)).attr("name",
							"wmsDto.yearDtos[" + (i) + "].financeCodeDesc")
							.attr(
									"onchange",
									"checkForDuplicateFinanceCode(this," + i
											+ ")");
					$(this).find("input:text:eq(1)").attr("id",
							"yearPercntWork" + (i)).attr("name",
							"wmsDto.yearDtos[" + (i) + "].yearPercntWork");
					$(this).find("input:text:eq(2)").attr("id",
							"yeDocRefNo" + (i)).attr("name",
							"wmsDto.yearDtos[" + (i) + "].yeDocRefNo");
					$(this).find("input:text:eq(3)").attr("id",
							"yeBugAmount" + (i)).attr("name",
							"wmsDto.yearDtos[" + (i) + "].yeBugAmount")
							.addClass("Comp");
					$(this).find("input:hidden:eq(1)").attr("name",
							"wmsDto.yearDtos[" + (i) + "].finActiveFlag");
				});
	}
}

$("#asset").on("click", '.addAsset', function(e) {
	var errorList = [];
	var workType = $('#workType').find("option:selected").attr('code');
	if (workType == 'M') {
		errorList = checkAssetDetails(errorList);
	} else {
		errorList = validateAssetDetails(errorList);
	}

	if (errorList.length == 0) {
		var content = $('#asset tr').last().clone();
		$('#asset tr').last().after(content);
		content.find("select").val("");
		content.find("input:text").val('');
		content.find("input:hidden").val("");
		reOrderAssetTableSequence();

	} else {
		displayErrorsOnPage(errorList);
	}
});

$("#asset").on(
		"click",
		'.delAsset',
		function(e) {
			
			var errorList = [];
			var rowCount = $('#asset tr').length;
			if (rowCount <= 2) {
				return false;
				// errorList.push(getLocalMessage("first.row.cannot.be.deleted"));
			}
			/*
			 * if(errorList.length > 0){ displayErrorsOnPage(errorList); return
			 * false; }else{
			 */
			$(this).parent().parent().remove();
			var deletedAssetId = $(this).parent().parent().find(
					'input[type=hidden]:first').attr('value');
			if (deletedAssetId != '') {
				removeAssetIdArray.push(deletedAssetId);
			}
			$('#removeAssetIds').val(removeAssetIdArray);
			reOrderAssetTableSequence();
			// }
		});

function reOrderAssetTableSequence() {
	$(".assetInf")
			.each(
					function(i) {
						$(this).find("input:hidden:eq(0)").attr("id",
								"workAssetId" + (i))
								.attr(
										"name",
										"wmsDto.assetInfoDtos[" + (i)
												+ "].workAssetId");
						$(this).find("input:hidden:eq(1)").attr("id",
								"assetActiveFlag" + (i)).val("A");
						$(this).find("input:hidden:eq(2)").attr("id",
								"assetId" + (i)).attr("name",
								"wmsDto.assetInfoDtos[" + (i) + "].assetId");
						$(this).find("input:text:eq(0)").attr("id",
								"assetCode" + (i)).attr("name",
								"wmsDto.assetInfoDtos[" + (i) + "].assetCode");
						$(this).find("input:text:eq(1)").attr("id",
								"assetName" + (i)).attr("name",
								"wmsDto.assetInfoDtos[" + (i) + "].assetName");
						$(this).find("input:text:eq(2)").attr("id",
								"assetCategory" + (i)).attr(
								"name",
								"wmsDto.assetInfoDtos[" + (i)
										+ "].assetCategory");
						$(this).find("input:text:eq(3)").attr("id",
								"assetDepartment" + (i)).attr(
								"name",
								"wmsDto.assetInfoDtos[" + (i)
										+ "].assetDepartment");
						$(this).find("input:text:eq(4)").attr("id",
								"assetLocation" + (i)).attr(
								"name",
								"wmsDto.assetInfoDtos[" + (i)
										+ "].assetLocation");
						$(this).find("input:text:eq(5)").attr("id",
								"assetStatus" + (i))
								.attr(
										"name",
										"wmsDto.assetInfoDtos[" + (i)
												+ "].assetStatus");

						$(this).find("input:hidden:eq(1)").attr(
								"name",
								"wmsDto.assetInfoDtos[" + (i)
										+ "].assetActiveFlag");
					});
}

$("#attachDoc").on("click", '.delBtn', function(e) {
	var countRows = -1;
	$('.appendableClass').each(function(i) {
		if ($(this).closest('tr').is(':visible')) {
			countRows = countRows + 1;
		}
	});
	var row = countRows;
	if (row != 0) {
		$(this).parent().parent().remove();
		row--;
	}
	e.preventDefault();
});

$("#deleteDoc").on(
		"click",
		'#deleteFile',
		function(e) {
			var errorList = [];
			if (errorList.length > 0) {
				$("#errorDiv").show();
				showErr(errorList);
				return false;
			} else {
				$(this).parent().parent().remove();
				var fileId = $(this).parent().parent().find(
						'input[type=hidden]:first').attr('value');
				if (fileId != '') {
					removeFileIdArray.push(fileId);
				}
				$('#removeFileById').val(removeFileIdArray);
			}
		});

function fileCountUpload(element) {
	var formName = findClosestElementId(element, 'form');
	var theForm = '#' + formName;
	var requestData = __serializeForm(theForm);
	var response = __doAjaxRequest(WorkDefURL + '?fileCountUpload', 'POST',
			requestData, false, 'html');
	$("#uploadTagDiv").html(response);

	prepareTags();

}

function saveWorkDef(obj) {
	
	var errorList = [];
	errorList = validateWorkDefination(errorList);
	errorList = validateFinancialDetailsForSave(errorList);
	errorList = validateSanctionDetailsList(errorList);
	var workType = $('#workType').find("option:selected").attr('code');
	if (workType == 'M') {
		errorList = checkAssetDetails(errorList);
	}
	if (errorList.length == 0) {
		return saveOrUpdateForm(obj, "", WorkDefURL, 'saveform');
	} else {
		displayErrorsOnPage(errorList);
	}
}

function checkAssetDetails(errorList) {
	$(".assetInf")
			.each(
					function(i) {
						var assetCode = $("#assetCode" + i).val();
						var assetName = $("#assetName" + i).val();
						var assetCategory = $("#assetCategory" + i).val();
						var assetDepartment = $("#assetDepartment" + i).val();
						var assetLocation = $("#assetLocation" + i).val();

						if (assetCode == null || assetCode == "") {
							errorList
									.push(getLocalMessage('Please Enter Asset Code For Entry No.')
											+ (i + 1));
						}
						if (assetName == null || assetName == "") {
							errorList
									.push(getLocalMessage('Please Enter Asset Name Code For Entry No.')
											+ (i + 1));
						}
						if (assetCategory == null || assetCategory == "") {
							errorList
									.push(getLocalMessage('Please Enter Asset Category For Entry No.')
											+ (i + 1));
						}
						if (assetDepartment == null || assetDepartment == "") {
							errorList
									.push(getLocalMessage('Please Enter Asset Department For Entry No.')
											+ (i + 1));
						}

					});
	return errorList;
}

function validateWorkDefination(errorList) {
	var workName = $("#workName").val();
	var projId = $("#projId").val();
	var workStartDate = $("#workStartDate").val();
	var workEndDate = $("#workEndDate").val();
	var workType = $("#workType").val();
	var deptId = $("#deptId").val();
	var workProjPhase = $("#workProjPhase").val();
	var locIdSt = $("#locIdSt").val();
	var locIdEn = $("#locIdEn").val();
	var deviationPercent = $("#deviationPercent").val();

	if (workName == null || workName == "") {
		errorList.push(getLocalMessage('work.Def.valid.enter.workname'));
	}
	if (projId == null || projId == "") {
		errorList.push(getLocalMessage('work.Def.valid.select.projName'));
	}
	if (workStartDate == null || workStartDate == "") {
		errorList.push(getLocalMessage('work.Def.valid.select.work.startdate'));
	}
	if (workEndDate == null || workEndDate == "") {
		errorList.push(getLocalMessage('work.Def.valid.select.work.enddate'));
	}
	if (workType == null || workType == 0) {
		errorList.push(getLocalMessage('work.Def.valid.select.worktype'));
	}
	if (deptId == null || deptId == "") {
		errorList.push(getLocalMessage('work.Def.valid.select.execut.dept'));
	}
	if (workProjPhase == null || workProjPhase == 0) {
		errorList.push(getLocalMessage('work.Def.valid.select.proj.phase'));
	}
	if (locIdSt == null || locIdSt == "") {
		errorList.push(getLocalMessage('work.Def.valid.select.start.loc'));
	}
	if (locIdEn == null || locIdEn == "") {
		errorList.push(getLocalMessage('work.Def.valid.select.end.loc'));
	}
	if (workEndDate != "" && workEndDate != undefined && workStartDate != ""
			|| workStartDate != undefined) {
		var pattern = /(\d{2})\/(\d{2})\/(\d{4})/;
		var eDate = new Date(workStartDate.replace(pattern, '$3-$2-$1'));
		var sDate = new Date(workEndDate.replace(pattern, '$3-$2-$1'));
		if (eDate > sDate) {
			errorList
					.push(getLocalMessage("work.Def.valid.enddate.less.startdate"));
		}
	}
	if (deviationPercent != '' && deviationPercent != '0') {
		var total = parseFloat(deviationPercent);
		if (total > 100) {
			errorList
					.push(getLocalMessage("work.Def.valid.devaition.percentage.doesnot.greater"));
		}
	}
	return errorList;
}

function checkForDuplicateHeadCode(event, currentRow) {
	$(".error-div").hide();
	var errorList = [];
	$('.finacialInf')
			.each(
					function(i) {
						var faYearId = $('#faYearId' + i).val();
						var sacHeadId = $("#sacHeadId" + i).val();
						var c = i + 1;
						if (faYearId == undefined || faYearId == '') {
							errorList
									.push(getLocalMessage("work.Def.valid.selectFinYear")
											+ " - " + c);
						}
						if (sacHeadId == "" || sacHeadId == null) {
							errorList
									.push(getLocalMessage("Please select Financial Code")
											+ " - " + c);
						}
						if (errorList.length == 0) {
							if (currentRow != i
									&& ($("#faYearId" + currentRow).val() == faYearId && event.value == sacHeadId)) {
								errorList
										.push(getLocalMessage('work.Def.valid.duplicate.fincode'));
								$("#sacHeadId" + currentRow).val("");
								displayErrorsOnPage(errorList);
								return false;
							}
						} else {
							$("#sacHeadId" + i).val('');
							displayErrorsOnPage(errorList);
							return false;
						}
					});

}

function checkForDuplicateFinanceCode(event, currentRow) {
	$(".error-div").hide();
	var errorList = [];
	$('.finacialInf')
			.each(
					function(i) {
						var faYearId = $('#faYearId' + i).val();
						var financeCodeDesc = $("#financeCodeDesc" + i).val();
						var c = i + 1;
						if (faYearId == undefined || faYearId == '') {
							errorList
									.push(getLocalMessage("work.Def.valid.selectFinYear")
											+ " - " + c);
						}
						if (financeCodeDesc == "" || financeCodeDesc == null) {
							errorList
									.push(getLocalMessage("work.Def.valid.enter.finCode")
											+ " - " + c);
						}
						if (errorList.length == 0) {
							if (currentRow != i
									&& ($("#faYearId" + currentRow).val() == faYearId && event.value == financeCodeDesc)) {
								errorList
										.push(getLocalMessage('work.Def.valid.duplicate.fincode'));
								$("#financeCodeDesc" + currentRow).val("");
								displayErrorsOnPage(errorList);
								return false;
							}
						} else {
							$("#financeCodeDesc" + i).val('');
							displayErrorsOnPage(errorList);
							return false;
						}
					});
}

function resetFinanceCode(obj, index) {
	$("#sacHeadId" + index).val("");
	$("#financeCodeDesc" + index).val("");
}
function openLocationMas() {
	var locationURL = 'LocationMas.html'
	$("#postMethodForm").prop('action', '');
	$("#postMethodForm").prop('action', locationURL);
	$("#postMethodForm").submit();
}

function inputPreventSpace(key, obj) {
	if (key == 32 && obj.value.charAt(0) == ' ') {
		$(obj).val('');
	}
}

function validateFinancialDetailsForSave(errorList) {
	
	var detailsEntered = false;
	var total = 0;
	$(".finacialInf")
			.each(
					function(i) {
						var financeCodeDesc = $("#financeCodeDesc" + i).val();
						var faYearId = $("#faYearId" + i).val();
						var yearPercntWork = $("#yearPercntWork" + i).val();
						var yeDocRefNo = $("#yeDocRefNo" + i).val();
						var yeBugAmount = $("#yeBugAmount" + i).val();
						var cpdMode = $("#cpdMode").val();
						var sacHeadId = $("#sacHeadId" + i).val();
						var row = i + 1;
						if (faYearId == '') {
							errorList
									.push(getLocalMessage("work.Def.valid.selectFinYear")
											+ " - " + row);
						}
						if ((financeCodeDesc != "" && financeCodeDesc != undefined)
								|| faYearId != ""
								|| yearPercntWork != ""
								|| yeDocRefNo != ""
								|| yeBugAmount != ""
								|| (sacHeadId != "" && sacHeadId != undefined)) {
							detailsEntered = true;
							// var row = i + 1;
							if (cpdMode == 'L') {
								if (sacHeadId == '') {
									errorList
											.push(getLocalMessage("work.Def.valid.select.finCode")
													+ " - " + row);
								}
							} else {
								if (financeCodeDesc == '') {
									errorList
											.push(getLocalMessage("work.Def.valid.enter.finCode")
													+ " - " + row);
								}
							}
							if (faYearId == "" || faYearId == null) {
								errorList
										.push(getLocalMessage("work.Def.valid.selectFinYear")
												+ " - " + row);
							}
							if (yearPercntWork == "" || yearPercntWork == null) {
								errorList
										.push(getLocalMessage("work.Def.valid.enter.pergcentage")
												+ " - " + row);
							}

							if (yearPercntWork > 100.00) {
								errorList
										.push(getLocalMessage("work.Def.valid.percentage")
												+ " - " + row);
							}
							if (yeDocRefNo == "" || yeDocRefNo == null) {
								errorList
										.push(getLocalMessage("work.Def.valid.enter.doc.ref.no")
												+ " - " + row);
							}
							if (yeBugAmount == "" || yeBugAmount == null) {
								errorList
										.push(getLocalMessage("work.Def.valid.enter.appv.amount")
												+ " - " + row);
							}
							if (yearPercntWork != "")
								total = total + parseFloat(yearPercntWork);
						}
					});

	if (detailsEntered) {
		if (total != 100) {
			errorList.push(getLocalMessage("work.Def.valid.total.percentage"));
		}
	}

	return errorList;
}

$("#sanctionDetailsList").on("click", '.addSanctionDetails', function(e) {
	var count = $('#sanctionDetailsList tr').length - 1;
	var errorList = [];
	errorList = validateSanctionDetailsList(errorList);
	if (errorList.length > 0) {
		// $("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		// $("#errorDiv").addClass('hide');
		e.preventDefault();
		var clickedRow = $(this).parent().parent().index();
		$(".datepicker").datepicker("destroy");
		var content = $('#sanctionDetailsList tr').last().clone();
		$('#sanctionDetailsList tr').last().after(content);
		content.find("input:hidden").attr("value", "");
		content.find("input:text").val('');
		content.find("select").attr("selected", "selected").val('');
		content.find("input:text").val('');
		content.find('input').removeAttr('readonly');
		content.find("select").removeAttr('readonly');
		reOrderSanctionDetailsList();
		$('.datepicker').datepicker({
			dateFormat : 'dd/mm/yy',
			changeMonth : true,
			changeYear : true,
			maxDate : '-0d',
			yearRange : "-100:-0"
		});
	}
});

function validateSanctionDetailsList(errorList) {

	$(".SanctionDetailsClass")
			.each(
					function(i) {
						var sanctionType = $("#deptId" + i).find(
								"option:selected").attr('value');
						var sanctionNature = $("#sancNature" + i).find(
								"option:selected").attr('value');
						var sanctionConstatnt = i + 1;
						if (sanctionType == "") {
							errorList
									.push(getLocalMessage("Please Enter Sanction Type")
											+ " " + sanctionConstatnt);
						}
						if (sanctionNature == "") {
							errorList
									.push(getLocalMessage("Please Enter Sanction Nature")
											+ " " + sanctionConstatnt);
						}
					});
	return errorList;
}

function reOrderSanctionDetailsList() {
	$('.SanctionDetailsClass')
			.each(
					function(i) {
						// Id
						$(this).find("select:eq(0)").attr("id",
								"sancNature" + (i));
						$(this).find("select:eq(1)").attr("id", "deptId" + (i));
						$(this).find("input:hidden:eq(0)").attr("id",
								"workSancId" + (i));
						$(this).find("input:text:eq(0)")
								.attr("id", "sNo" + (i));
						$(this).find("input:text:eq(1)").attr("id",
								"workSancNo" + (i));
						$(this).find("input:text:eq(2)").attr("id",
								"workSancDate" + (i));
						$(this).find("input:text:eq(3)").attr("id",
								"workSancBy" + (i));
						$(this).find("input:text:eq(4)").attr("id",
								"workDesignBy" + (i));

						// Names
						$(this).find("select:eq(0)").attr(
								"name",
								"wmsDto.sanctionDetails[" + (i)
										+ "].sancNature");
						$(this).find("select:eq(1)").attr("name",
								"wmsDto.sanctionDetails[" + (i) + "].deptId");
						$(this).find("input:hidden:eq(0)").attr(
								"name",
								"wmsDto.sanctionDetails[" + (i)
										+ "].workSancId");
						$(this).find("input:text:eq(1)").attr(
								"name",
								"wmsDto.sanctionDetails[" + (i)
										+ "].workSancNo");
						$(this).find("input:text:eq(2)").attr(
								"name",
								"wmsDto.sanctionDetails[" + (i)
										+ "].workSancDate");
						$(this).find("input:text:eq(3)").attr(
								"name",
								"wmsDto.sanctionDetails[" + (i)
										+ "].workSancBy");
						$(this).find("input:text:eq(4)").attr(
								"name",
								"wmsDto.sanctionDetails[" + (i)
										+ "].workDesignBy");
						$("#sNo" + i).val(i + 1);
					});
}

$('#sanctionDetailsList').on(
		"click",
		'.deleteSanctionDetails',
		function(e) {
			
			var errorList = [];
			var count = 0;
			$('.SanctionDetailsClass').each(function(i) {
				count += 1;
			});
			var rowCount = $('#sanctionDetailsList tr').length;
			if (rowCount <= 2) {
				return false;
				// errorList.push(getLocalMessage("first.row.cannot.be.deleted"));
			}
			/*
			 * if(errorList.length > 0){ $("#errorDiv").show();
			 * displayErrorsOnPage(errorList); return false; }else{
			 */
			$(this).parent().parent().remove();
			var sancId = $(this).parent().parent().find(
					'input[type=hidden]:first').attr('value');
			if (sancId != '') {
				removeSancDetIdArray.push(sancId);
			}
			$('#removeSancDetId').val(removeSancDetIdArray);
			reOrderSanctionDetailsList();
			// }
		});

function getWorkAssetDetails() {
	
	var response = getAssetDetails();
	response.length;
	var errorList = [];

	var count = 0;
	$
			.each(
					response,
					function(index) {
						var obj = response[index];
						var flag = false;
						

						$("#asset tbody tr")
								.each(
										function(i) {
											if ($(this).find(':hidden').first()
													.val() != ''
													&& $(this).find(':hidden')
															.last().val() == obj.astId) {
												// errorList.push(getLocalMessage("Asset
												// Already Included For From Db
												// Asset Code =")+
												// obj.serialNo);
												flag = true;
											}
										});

						$("#asset tbody tr")
								.each(
										function(i) {
											if ($(this).find(':hidden').last()
													.val() == obj.astId) {
												// errorList.push(getLocalMessage("Asset
												// Already Included For Asset
												// Code =")+ obj.serialNo);
												flag = true;
											}
										});

						if (!flag) {
							$('#asset tbody tr').each(function(i) {
								if ($(this).closest('tr').is(':visible')) {
									count = count + 1;
								}
							});
							if (count - 1 == 0) {
								var $CurRow = $('#asset .assetInf').last('tr')
								if ($CurRow.find('td').eq(0).find(':input')
										.val() != '') {
									var content = $('#asset tr').last().clone();
									$('#asset .assetInf').last().after(content);
									content.find("input:text").val("");
									content.find("input:text").val('');
									content.find("input:hidden").val("");
								}
								var $row = $('#asset .assetInf').last('tr');
								$row.find(':hidden').last().val(obj.astId);
								$row.find('td').eq(0).find(':input').val(
										obj.serialNo);
								$row.find('td').eq(1).find(':input').val(
										obj.assetClass1Desc);
								$row.find('td').eq(2).find(':input').val(
										obj.assetClass1Desc);
								$row.find('td').eq(3).find(':input').val(
										obj.deptName);
								$row.find('td').eq(4).find(':input').val(
										obj.location);
								reOrderAssetTableSequence();
							} else {
								var content = $('#asset tr').last().clone();
								$('#asset .assetInf').last().after(content);
								content.find("input:text").val("");
								content.find("input:text").val('');
								content.find("input:hidden").val("");
								var $row = $('#asset .assetInf').last('tr');
								$row.find(':hidden').last().val(obj.astId);
								$row.find('td').eq(0).find(':input').val(
										obj.serialNo);
								$row.find('td').eq(1).find(':input').val(
										obj.assetClass1Desc);
								$row.find('td').eq(2).find(':input').val(
										obj.assetClass1Desc);
								$row.find('td').eq(3).find(':input').val(
										obj.deptName);
								$row.find('td').eq(4).find(':input').val(
										obj.location);
								reOrderAssetTableSequence();
							}
						}

					});
	if (errorList.length != 0) {
		displayErrorsOnPage(errorList);
		errorList = [];
	}
}

function changeSanctionMode() {
	
	$('.SanctionDetailsClass').each(function(i) {
		var sancNature = $('#sancNature' + i).find("option:selected").val();
		var workSancNo = $('#workSancNo' + i).val();
		if (sancNature == 'A' && workSancNo != '') {
			$('#sancNature' + i).attr("readonly", true);
			$('#deptId' + i).attr("readonly", true);
			$('#workDesignBy' + i).prop("readonly", true);
			$('#workSancBy' + i).prop("readonly", true);
			$('#workSancNo' + i).prop("readonly", true);
			$('#workSancDate' + i).prop("readonly", true);
		} else {
			$('#sancNature' + i).attr("readonly", false);
			$('#deptId' + i).attr("readonly", false);
			$('#workDesignBy' + i).prop("readonly", false);
			$('#workSancBy' + i).prop("readonly", false);
			$('#workSancNo' + i).prop("readonly", false);
			$('#workSancDate' + i).prop("readonly", false);
		}
	})
}

function closeDiv() {
	$('.add').hide();
}
function assetSearchFun() {
	
	$('.add').show();
	searchAsset('#searchAssetChildDialog');
}