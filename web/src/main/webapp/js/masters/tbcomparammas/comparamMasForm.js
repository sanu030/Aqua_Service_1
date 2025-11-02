
	var cpdId = 0;	
	var comParentMasId = '';
	var level = '';
	var comId = 0;	
	$( document ).ready(function() {
		
		$('#isCheckedFlag').val("");
		$('#levelSelected').val(0);
		
		var mainFormMode = $("#mainFormMode").val();
		if(mainFormMode == 'update'){
			$('#cpmConfig').prop("checked", true);
		}
		
		if(mainFormMode == 'view'){
			if($('#isDefault').val() == "N" && $('#cpmReplicateFlag').prop('checked') == false){
				$('#addRightsDiv').hide();			
			}
			$('#addBtnDiv').hide();
			$('#saveBtn').hide();
			$('#commonMaster input').prop('disabled', true);
			$('#commonMaster select').prop('disabled', true);
			$('#commonMaster textarea').prop('disabled', true);
			$('#commonMaster checkbox radio').prop('disabled', true);
			$('#backBtn').prop('disabled', false);		
			$('#createData').prop('disabled', true);			
		}
		
		if($("#tbComparamMas_cpmType").val() == '' || $("#tbComparamMas_cpmType").val() == 'N') {			
			$("#comparentDetId").addClass('hide');
			$("#comparamDetId").removeClass('hide');
			$('#tbComparamMas_cpmEdit').prop("checked", false);
			
		} else {			
			$("#comparamDetId").addClass('hide');
			$("#comparentDetId").removeClass('hide');
			$('#tbComparamMas_cpmEdit').prop("checked", true);
		}		
	});

	//ComparamDet data
	function loadChildGridData() {
	    $("#childGrid").jqGrid({
	        url: "ComparamMaster.html?getChildGridData",
	        datatype: "json",
	        mtype: "GET",
	        colNames: [getLocalMessage("tbcomparammas.cpmDesc"), getLocalMessage("tbComparamDet.cpdValue"), getLocalMessage("master.Other"),getLocalMessage("tbComparamDet.cpdDefault"), getLocalMessage("tbOrganisation.orgStatus"),getLocalMessage("master.editSelected")],
	        colModel: [
	            { name: "cpdDesc", sortable: false },
	            { name: "cpdValue", sortable: false },
	            { name: "cpdOthers", sortable: false },
	            { name: "cpdDefault", sortable: false },
	            { name: 'enbl', index: 'enbl', align: 'center', sortable: false, edittype:'checkbox',formatter:checkboxFormatter, editoptions: { value: "Yes:No" },
          			formatoptions: { disabled: false },},
          		{ name: 'enbl', index: 'enbl', align: 'center', sortable: false,formatter:returnHyperLink}	],
	        pager: "#pagered",
	        rowNum: 20,
	        rowList: [5, 10, 20, 30],
	        sortname: "cpdDesc",
	        sortorder: "desc",
	        height:'auto',
	        viewrecords: true,
	        gridview: true,
	        loadonce: false,
	        jsonReader : {
	            root: "rows",
	            page: "page",
	            total: "total",
	            records: "records", 
	            repeatitems: false,
	           },
	        caption: "Non-Hierarchical Prefix Details List"
	    }); 
	}
	
	function loadComparentMasChildGridData() {
	    $("#comparentMasChildGrid").jqGrid({
	        url: "ComparamMaster.html?getComparentMasChildGridData",
	        datatype: "json",
	        mtype: "GET",
	        colNames: [getLocalMessage("workflow.form.select"),getLocalMessage("sor.desc"), getLocalMessage("tbComparamDet.cpdValue"), getLocalMessage("master.Level"),getLocalMessage("master.serviceActive"), getLocalMessage("edit.msg")],
	        colModel: [
	            { name: 'enbl', index: 'enbl', align: 'center !important', sortable: false, edittype:'checkbox',formatter:radioButtonMasFormatter, editoptions: { value: "Yes:No" },
	            		formatoptions: { disabled: false },},
	            { name: "comDesc", sortable: false },
	            { name: "comValue", sortable: false },
	            { name: "comLevel", sortable: false },
	            { name: 'enbl', index: 'enbl', align: 'center', sortable: false, edittype:'checkbox',formatter:childCheckboxFormatter, editoptions: { value: "Yes:No" },
          			formatoptions: { disabled: false },},
          		{ name: 'enbl', index: 'enbl', align: 'center', sortable: false,formatter:returnComparentMasHyperLink}	],
	        pager: "#cmPagered",
	        rowNum: 20,
	        rowList: [5, 10, 20, 30],
	        sortname: "comDesc",
	        sortorder: "desc",
	        height:'auto',
	        viewrecords: true,
	        gridview: true,
	        loadonce: false,
	        jsonReader : {
	            root: "rows",
	            page: "page",
	            total: "total",
	            records: "records", 
	            repeatitems: false,
	           },
	        caption: "Hierarchical Prefix Parent List"
	    }); 
	}
	
	function loadComparentDetChildGridData() {
	    $("#comparentDetChildGrid").jqGrid({
	        url: "ComparamMaster.html?getComparentDetChildGridData",
	        datatype: "json",
	        mtype: "GET",
	        colNames: [getLocalMessage("event.desc"), getLocalMessage("tbComparamDet.cpdValue"),getLocalMessage("master.Other"),getLocalMessage("tbComparamDet.cpdDefault"), getLocalMessage("tbOrganisation.orgStatus"),getLocalMessage("master.editSelected")],
	        colModel: [
	            { name: "codDesc", sortable: false },
	            { name: "codValue", sortable: false },
	            { name: "codOthers", sortable: false },
	            { name: "cpdDefault", sortable: false },
	            { name: 'enbl', index: 'enbl', align: 'center', sortable: false, edittype:'checkbox',formatter:childCheckbox, editoptions: { value: "Yes:No" },
          			formatoptions: { disabled: false },},
          		{ name: 'enbl', index: 'enbl', align: 'center', sortable: false,formatter:returnComparentDetHyperLink}	],
	        pager: "#cdPagered",
	        rowNum: 20,
	        rowList: [5, 10, 20, 30],
	        sortname: "codDesc",
	        sortorder: "desc",
	        height:'auto',
	        viewrecords: true,
	        gridview: true,
	        loadonce: false,
	        jsonReader : {
	            root: "rows",
	            page: "page",
	            total: "total",
	            records: "records", 
	            repeatitems: false,
	           },
	        caption: "Hierarchical Prefix Parent Details List",
	        loadComplete : function () {
	        	editStatus();
	        }
	    }); 
	}

	function childCheckbox(cellvalue, options, rowObject) {		
		if(rowObject.codStatus == 'Y'){
			if($("#mainFormMode").val() == 'view'){
				return "<input type='checkbox' name='checkboxIsCC' id='checkboxIsCC' disabled='true' onchange='comparentDetCheckboxClick(this);' checked class='statusClass'>";
			}else{
				return "<input type='checkbox' name='checkboxIsCC' id='checkboxIsCC' onchange='comparentDetCheckboxClick(this);' checked class='statusClass'>";
			}		
		} else {
			if($("#mainFormMode").val() == 'view'){
				return "<input type='checkbox' name='checkboxIsCC' id='checkboxIsCC' disabled='true' onchange='comparentDetCheckboxClick(this);' class='statusClass'>";
			}else{
				return "<input type='checkbox' name='checkboxIsCC' id='checkboxIsCC' onchange='comparentDetCheckboxClick(this);' class='statusClass'>";
			}
			
		}
	}

	
	function childCheckboxFormatter(cellvalue, options, rowObject) {		
		if(rowObject.comStatus == 'Y'){
			if($("#mainFormMode").val() == 'view'){
				return "<input type='checkbox' name='checkboxIsCC' id='checkboxIsCC' disabled='true' onchange='comparentMasCheckboxClick(this);' checked class='statusClass'>";
			}else{
				return "<input type='checkbox' name='checkboxIsCC' id='checkboxIsCC' onchange='comparentMasCheckboxClick(this);' checked class='statusClass'>";
			}		
		} else {
			if($("#mainFormMode").val() == 'view'){
				return "<input type='checkbox' name='checkboxIsCC' id='checkboxIsCC' disabled='true' onchange='comparentMasCheckboxClick(this);' class='statusClass'>";
			}else{
				return "<input type='checkbox' name='checkboxIsCC' id='checkboxIsCC' onchange='comparentMasCheckboxClick(this);' class='statusClass'>";
			}
			
		}
	}
	function returnComparentDetHyperLink(cellValue, options, rowdata, action) {
		
		if($("#mainFormMode").val() == 'view'){
			return "<a href='#'  return false; class='editComparentDetClass btn btn-warning btn-sm' title='Edit Comparent Details' disabled='true'><i class='fa fa-pencil' aria-hidden='true'></i></a>";
		}else{
			return "<a href='#'  return false; class='editComparentDetClass btn btn-warning btn-sm' title='Edit Comparent Details'><i class='fa fa-pencil' aria-hidden='true'></i></a>";
		}
		 
	}
	
	function returnComparentMasHyperLink(cellValue, options, rowdata, action) {
		if($("#mainFormMode").val() == 'view'){
			return "<a href='#'  return false; class='editComparentMasClass btn btn-warning btn-sm' title='Edit Comparent Master' disabled='true'><i class='fa fa-pencil' aria-hidden='true'></i></a>";
		}else{
			return "<a href='#'  return false; class='editComparentMasClass btn btn-warning btn-sm' title='Edit Comparent Master'><i class='fa fa-pencil' aria-hidden='true'></i></a>";
		}	     
	}
	
	function returnHyperLink(cellValue, options, rowdata, action) {
		cpdId = rowdata.cpdId;
		
		if($("#mainFormMode").val() == 'view'){
			return "<a href='#'  return false; class='editClass btn btn-warning btn-sm' title='Edit Comparam Master' disabled='true'><i class='fa fa-pencil' aria-hidden='true'></i></a>";
		}else{
			return "<a href='#'  return false; class='editClass btn btn-warning btn-sm' title='Edit Comparam Master'><i class='fa fa-pencil' aria-hidden='true'></i></a>";
		}
		
	}  
	
	function radioButtonMasFormatter(cellvalue, options, rowObject) {
		return "<input type='radio' name='selectDataId' id='selectDataId' onclick=getComparentDetData('"+rowObject.comId+"','"+rowObject.comLevel+"')>";
	}
	
	function comparentDetCheckboxClick(obj) {
		
		var codValue = $(obj).closest('tr').find('td:eq(1)').text();
		
		var isChecked = 'N';
		
		if($(obj).is(":checked")){
			isChecked = 'Y';
		}
		
		var url = "ComparamMaster.html?updateComparentDetStatus";
		var requestData = "codValue="+codValue+"&isChecked="+isChecked;
		$.ajax({
			url : url,
			datatype: "json",
	        mtype: "GET",
	        data:requestData,
			success : function(response) {				
				
			},
			error : function(xhr, ajaxOptions, thrownError) {
				var errorList = [];
				errorList.push(getLocalMessage("admin.login.internal.server.error"));
				showError(errorList);
			}
		});
		
	}
	
	function comparentMasCheckboxClick(obj) {
		var comValue = $(obj).closest('tr').find('td:eq(2)').text();
		var comLevel=$(obj).closest('tr').find('td:eq(3)').text();
		var isChecked = 'N';
		
		if($(obj).is(":checked")){
			isChecked = 'Y';
		}
		var url = "ComparamMaster.html?updateComparentMasStatus";
		var requestData = "comValue="+comValue+"&isChecked="+isChecked+"&comLevel="+comLevel;
		var returnData=__doAjaxRequest(url, 'post',requestData, false,'','');
		$("#comparentMasChildGrid").jqGrid('setGridParam', { datatype : 'json' }).trigger('reloadGrid');
		$("#comparentDetChildGrid").jqGrid('setGridParam', { datatype : 'json' }).trigger('reloadGrid');
		//$('#comparentDetChildGrid').jqGrid('clearGridData');
	}
	
	
	function getComparentDetData(obj, level1) {
		$('#addChildbtn').removeClass('hide');
		comParentMasId = obj;
		level = level1;

		var tempMode = "UPDATE";
		var mainFormMode = $("#mainFormMode").val();
		
		if(comParentMasId == 'null') {
			comParentMasId = -1;
		}

		var url = "ComparamMaster.html?getComparentDetData"
		var requestData = "comParentMasId="+comParentMasId+"&level="+level+"&tempMode="+tempMode+"&mainFormMode="+mainFormMode+"&flag=R";
		$.ajax({
			url : url,
			data : requestData,
			success : function(response) {

			   $("#parentDataDivId").html(response);		   
			   $("#comparentDetChildGrid").jqGrid('setGridParam', { datatype : 'json' }).trigger('reloadGrid');
				
			},
			error : function(xhr, ajaxOptions, thrownError) {
				var errorList = [];
				errorList.push(getLocalMessage("admin.login.internal.server.error"));
				showError(errorList);
			}
		});	
		
	}
	
	$(function() {
		$(document).on('click', '.editClass', function() {
			
		    var $link = $(this);		    
		    rowNo = $link.closest('tr').index() - 1;
		    
		    if(cpdId == null || cpdId == 'null'){
				cpdId = -1;
			}
			
			var url = "ComparamMaster.html?editChildForm";
			var requestData = "cpdId="+cpdId+"&rowNo="+rowNo;
			
			$.ajax({
				url : url,
				data : requestData,
				type : "GET",
				success : function(response) {					
					var divName = '.child-popup-dialog';					
					$(divName).removeClass('ajaxloader');
					$(divName).html(response);
					showMsgModalBox(divName);
				},
				error : function(xhr, ajaxOptions, thrownError) {
					var errorList = [];
					errorList.push(getLocalMessage("admin.login.internal.server.error"));
					showError(errorList);
				}
			});	
		    
			
			
		    return false;
		  });
		
	});
	
	$(function() {		
		$(document).on('click', '.editComparentMasClass', function() {
			
		    var $link = $(this);		    
		    rowNo = $link.closest('tr').index() - 1;
			
			var url = "ComparamMaster.html?editComparentMasForm";
			var requestData = "rowNo="+rowNo;
			$.ajax({
				url : url,
				data : requestData,
				success : function(response) {
					
					var divName = '.child-popup-dialog';					
					$(divName).removeClass('ajaxloader');
					$(divName).html(response);
					//prepareTags();
					showMsgModalBox(divName);
				},
				error : function(xhr, ajaxOptions, thrownError) {
					var errorList = [];
					errorList.push(getLocalMessage("admin.login.internal.server.error"));
					showError(errorList);
				}
			});	
		    
		    return false;
		  });
		
	});

	$(function() {
		
		$(document).on('click', '.editComparentDetClass', function() {
			
		    var $link = $(this);
		    rowNo = $link.closest('tr').index() - 1;
			var url = "ComparamMaster.html?editComparentDetForm";
			var requestData = "rowNo="+rowNo;
			$.ajax({
				url : url,
				data : requestData,
				success : function(response) {
					
					var divName = '.child-popup-dialog';
					
					$(divName).removeClass('ajaxloader');
					$(divName).html(response);
					//prepareTags();
					showMsgModalBox(divName);
				},
				error : function(xhr, ajaxOptions, thrownError) {
					var errorList = [];
					errorList.push(getLocalMessage("admin.login.internal.server.error"));
					showError(errorList);
				}
			});		    
		    return false;
		  });
	});
	
	$(document).on('click', '#createData', function () {
	
			var prefixType = $("#tbComparamMas_cpmType").val();
			var errorList = [];
			
			if( prefixType == '' ) {
				var errMsg = '<button type="button" class="close" aria-label="Close" src="css/images/close.png" onclick="closeOutErrBox()"><span aria-hidden="true">&times;</span></button><ul>';
				errMsg += '<li><i class="fa fa-exclamation-circle"></i>&nbsp;Please enter Prefix Type</li></ul>';

				$("#errorDivComparamMas").html(errMsg);
				$("#errorDivComparamMas").show();
				$('html,body').animate({ scrollTop: 0 }, 'slow');
				return false;
			}			
			
			var countLevels = 0;
			var rows = jQuery("#comparentMasChildGrid").getDataIDs();
			 for(a=0;a<rows.length;a++)
			 {
			    row=jQuery("#comparentMasChildGrid").getRowData(rows[a]);
			    countLevels = countLevels +1;
			 }
			 
			if(countLevels < 5){
				var url = "ComparamMaster.html?addChildForm";
				var requestData = "prefixType="+prefixType;
				
				$.ajax({
					url : url,
					data : requestData,
					success : function(response) {
						
						var divName = '.child-popup-dialog';
						
						$(divName).removeClass('ajaxloader');
						$(divName).html(response);
						//prepareTags();
						showMsgModalBox(divName);
					},
					error : function(xhr, ajaxOptions, thrownError) {
						var errorList = [];
						errorList.push(getLocalMessage("admin.login.internal.server.error"));
						showErr(errorList);
					}
				});	
			}else{
				errorList.push('Only five levels can be added for the prefix');
				showErr(errorList);
			}
						
		});
	
	function closeOutErrBox(){
		$('.error-div').hide();
	}
	
	
	function checkboxFormatter(cellvalue, options, rowObject) {
		if(rowObject.cpdStatus == 'A'){
			if($("#mainFormMode").val() == 'update'){
				if( $("#cpmEditStatus").is(':checked')){
					return "<input type='checkbox' name='checkboxIsCC' id='checkboxIsCC' onchange='checkBoxToggle(this);' checked class='statusClass'>";					
				} else {
					return "<input type='checkbox' name='checkboxIsCC' id='checkboxIsCC' disabled checked class='statusClass'>";
				}
			} else if($("#cpmEditStatus").is(':checked')){
					if($("#mainFormMode").val() == 'view'){
						return "<input type='checkbox' name='checkboxIsCC' id='checkboxIsCC' disabled='true' checked class='statusClass'>";
					}else{
						return "<input type='checkbox' name='checkboxIsCC' id='checkboxIsCC' onchange='checkBoxToggle(this);' checked class='statusClass'>";
					}			
			} 
			else {
				return "<input type='checkbox' name='checkboxIsCC' id='checkboxIsCC' disabled='true' checked class='statusClass'>";
			}			
		} else {
			if($("#mainFormMode").val() == 'view'){
				return "<input type='checkbox' name='checkboxIsCC' id='checkboxIsCC' disabled='true' class='statusClass'>";
			}else{
				return "<input type='checkbox' name='checkboxIsCC' id='checkboxIsCC' onchange='checkBoxToggle(this);' class='statusClass'>";
			}
		}
	}
	
	
	function checkBoxToggle(obj){
		if($(obj).attr( "checked" )){
			$(obj).attr('checked', false);
		}else{
			$(obj).attr('checked', true);
		}
		checkboxClick(obj);
	}
	
	function checkboxClick(obj){
		var cpdDescription = $(obj).closest('tr').find('td:eq(0)').text();		
		var isChecked = 'N';
		if($(obj).attr( "checked" )){
			isChecked = 'Y';
		}
		
		var url = "ComparamMaster.html?updateStatus";
		var requestData = {
				"cpdDescription" : cpdDescription,
				"isChecked": isChecked
		}
		$.ajax({
			url : url,
			data : requestData,
			success : function(response) {
				
			},
			error : function(xhr, ajaxOptions, thrownError) {
				var errorList = [];
				errorList.push(getLocalMessage("admin.login.internal.server.error"));
				showError(errorList);
			}
		});
	}
	
	function toggleStatus(obj) {					
		if( $(obj).is(':checked') ) {
			$('.statusClass').each(function(index){					
				$(this).prop("disabled", false);					
			});
		} else {				
			$('.statusClass').each(function(index){					
				$(this).prop("disabled", true);					
			});
		}
	}
	
	function toggleAddDetails(obj) {		
		if( $(obj).is(':checked') ) {
			$('#createData').prop("disabled", false);			
		} else {				
			$('#createData').prop("disabled", true);
		}		
	}
	
	function checkForSpace(checkVal){
		var hasSpace = /\s/g.test(checkVal);
		return hasSpace;
	}
	
	function validateData(obj) {
	
		var errorList = [];
		
		var prefix = $("#tbComparamMas_cpmPrefix").val();
		
		if($("#tbComparamDet_cpmModuleName").val() == ''){
			errorList.push('Please select Department Name');
		}
		if($("#tbComparamMas_cpmType").val() == ''){
			errorList.push('Please select Prefix Type');
		}
		if($.trim( prefix ) == ''){
			errorList.push('Please enter Prefix');			
		}else if(checkForSpace(prefix)){
			errorList.push('Space is not allowed in Prefix');
		}
		if($.trim( $('#tbComparamMas_cpmDesc').val() ) == ''){
			errorList.push('Please enter Description');
		}

		//IsDefault Validation
		var isDefaultAvblCount = 0;
		
		var rows = jQuery("#childGrid").getDataIDs();
		 for(a=0;a<rows.length;a++)
		 {
		    row=jQuery("#childGrid").getRowData(rows[a]);
		    if(row.cpdDefault == "Y"){
		    	isDefaultAvblCount = isDefaultAvblCount +1;
		    }
		 }
		
		if(isDefaultAvblCount > 1){
			errorList.push('Only one default value should be available in Non-Hierarchical Prefix Details List');
		}
		
		
		if(errorList.length > 0){				
			var errMsg = '<button type="button" class="close" aria-label="Close" src="css/images/close.png" onclick="closeOutErrBox()"><span aria-hidden="true">&times;</span></button><ul>';

			$.each(errorList, function(index) {
				errMsg += '<li><i class="fa fa-exclamation-circle"></i>&nbsp;' + errorList[index] + '</li>';
			});

			errMsg += '</ul>';			 
			$(".error-div").html(errMsg);					
			$(".error-div").show();
			$('html,body').animate({ scrollTop: 0 }, 'slow');			
			errorList = [];
			return false;
		} else {
			if($("#mainFormMode").val() != 'update') {
				
				var prefixUrl = 'ComparamMaster.html?validatePrefix';
				var data = {
						"prefixData" : $("#tbComparamMas_cpmPrefix").val()
				}
				
				$.ajax({
					url : prefixUrl,
					datatype: "json",
			        mtype: "POST",
					data : data,
					success : function(response) {						
						if(response != 0 || response != '0') {
							var errMsg = '<button type="button" class="close" aria-label="Close" src="css/images/close.png" onclick="closeOutErrBox()"><span aria-hidden="true">&times;</span></button><ul><li><i class="fa fa-exclamation-circle"></i>&nbsp;Prefix already Exist</li></ul>';
							$(".error-div").html(errMsg);
							$(".error-div").show();
							$("html, body").animate({ scrollTop: 0 }, "slow");
							return false;
						} else {
								
								var	formName =	findClosestElementId(obj, 'form');
								var theForm	=	'#'+formName;
								var requestData = __serializeForm(theForm);
								var url	=	$(theForm).attr('action');							
								var returnData=__doAjaxRequestForSave(url, 'post', requestData, false,'', obj);
								
								if($.isPlainObject(returnData)) {
									showConfirmBox();
								} else {
									$("#content").html(returnData);
									$("#content").show();
									$('.error-div').hide();
									return false;
								}

						}
					},
					error : function(xhr, ajaxOptions, thrownError) {
						var errorList = [];
						errorList.push(getLocalMessage("admin.login.internal.server.error"));
						showError(errorList);
					}
				});
			} else {
				var	formName =	findClosestElementId(obj, 'form');
				var theForm	=	'#'+formName;
				var requestData = __serializeForm(theForm);
				var url	=	$(theForm).attr('action');
				var returnData=__doAjaxRequestForSave(url, 'post', requestData, false,'', obj);
				
				if($.isPlainObject(returnData)) {
					showConfirmBox();
				} else {
					$("#content").html(returnData);
					$("#content").show();
					$('.error-div').hide();
					return false;
				}
			}
			return false;
		}
	}
	
	function showConfirmBox(){
		var	errMsgDiv		=	'.msg-dialog-box';
		var message='';
		var cls = 'Proceed';

		message	+='<h4 class=\"text-center text-blue-2 padding-5\">Record Saved Successfully</h4>';
		 message	+='<div class\="text-center padding-bottom-5\">'+	
		'<input type=\'button\' value=\''+cls+'\'  id=\'btnNo\' class=\'btn btn-blue-2\'    '+ 
		' onclick="proceed()"/>'+	
		'</div>';
		
		
		$(errMsgDiv).addClass('ok-msg').removeClass('warn-msg'); 
		$(errMsgDiv).html(message);
		$(errMsgDiv).show();
		$('#btnNo').focus();
		showModalBoxWithoutClose(errMsgDiv);
	}
	
	function proceed() {
		window.location.href='ComparamMaster.html';
	}
	
	function toggleDetailForm(obj) {		
		if($(obj).val() == 'N') {
			
			$("#comparentDetId").addClass('hide');
			$("#comparamDetId").removeClass('hide');
			$('#tbComparamMas_cpmEdit').prop("checked", false);
			
		} else {			
			$("#comparamDetId").addClass('hide');
			$("#comparentDetId").removeClass('hide');
			$('#addChildbtn').prop("disabled", true);
			$('#tbComparamMas_cpmEdit').prop("checked", true);
		}
	}
	
	function addChildData(obj) {

		var tempMode = "CREATE";			
		$("#levelId").val(level);
		
		var mainFormMode = $("#mainFormMode").val();
		if(comParentMasId == 'null' || comParentMasId == '') {
			comParentMasId = -1;
		}

		var url = "ComparamMaster.html?getComparentDetData";
		var requestData = "comParentMasId="+comParentMasId+"&level="+level+"&tempMode="+tempMode+"&mainFormMode="+mainFormMode+"&flag=B";
		$.ajax({
			url : url,
			data : requestData,
			success : function(response) {
				var divName = '.child-popup-dialog';
				$(divName).removeClass('ajaxloader');
				$(divName).html(response);
				//prepareTags();
				showMsgModalBox(divName);
			},
			error : function(xhr, ajaxOptions, thrownError) {
				var errorList = [];
				errorList.push(getLocalMessage("admin.login.internal.server.error"));
				showError(errorList);
			}
		});		
	}
	
	function toggleEditDesc(obj) {
		if( $(obj).is(':checked') ) {
			$("#isEditDesc").val("Y");
		} else {
			$("#isEditDesc").val("N");
		}		
	}
	function toggleEditDefault(obj) {
		if( $(obj).is(':checked') ) {
			$("#isEditDefault").val("Y");
		} else {
			$("#isEditDefault").val("N");
		}
	}
	function toggleEditValue(obj) {
		if( $(obj).is(':checked') ) {
			$("#isEditValue").val("Y");
		} else {
			$("#isEditValue").val("N");
		}
	}
	
	
	function check_char(e, obj) {
		var keycode;

		if (window.event)
			keycode = window.event.keyCode;
		else if (e) {
			keycode = e.which;
		} else {
			return true;
		}

		var fieldval = (obj.value);
		if (keycode == 8 || keycode == 9 || keycode == 13) {
			// back space, tab, delete, enter 
			return true;
		}
		if ((keycode > 32 && keycode <= 64)
				|| (keycode >= 91 && keycode <= 96)
				|| (keycode >= 123 && keycode <= 126)) {
			return false;
		} else {
			return true;
		}
	}
	
	
	function showErr(errorList){
		var errMsg = '<button type="button" class="close" aria-label="Close" src="css/images/close.png" onclick="closePrefixErrBox()"><span aria-hidden="true">&times;</span></button><ul>';
		$.each(errorList, function(index) {
			errMsg += '<li><i class="fa fa-exclamation-circle"></i> &nbsp;' + errorList[index] + '</li>';
		});

		errMsg += '</ul>';		
		$(".warning-div").html(errMsg);
		$(".warning-div").removeClass('hide');
		$("html, body").animate({ scrollTop: 0 }, "slow");
	}
	
	
	function closePrefixErrBox(){
		$(".warning-div").addClass('hide');
	}

	function getData(){
		$(".error-div").hide();
		var cpmPrefix = $('#tbComparamMas_cpmPrefix').val();
		var cpmPrfxLen = cpmPrefix.length;
		var url = "ComparamMaster.html?getPrefixDataByPrefix";
		var errorList = [];
		
		var requestData = {
				"cpmPrefix"	: cpmPrefix
		}
		if(cpmPrfxLen >= 3){
			var returnData =__doAjaxRequestForSave(url, 'post',requestData, false,'','');
			if(returnData != null && returnData != ""){
				errorList.push(cpmPrefix.toUpperCase()+" prefix already exist");
				var errMsg = '<button type="button" class="close" aria-label="Close" src="css/images/close.png" onclick="closeOutErrBox()"><span aria-hidden="true">&times;</span></button><ul>';
				errMsg += '<li><i class="fa fa-exclamation-circle"></i>&nbsp;' + errorList[0] + '</li></ul>';		 
				$(".error-div").html(errMsg);					
				$(".error-div").show();
				$('html,body').animate({ scrollTop: 0 }, 'slow');			
				errorList = [];
				return false;
			}
		}	
	}
	
	function resetPrefixMasterForm(){
		
		var mode = $('#mainFormMode').val();
		var cpmId = $('#cpmId').val();
		
		if(mode == 'create'){
			var reqData = {
					"deptCode" :	$('#tbComparamDet_cpmModuleName').val()
				}
				var url = "ComparamMaster.html?form";
				$.ajax({
					url : url,
					data : reqData,
					success : function(response) {						
						$("#comparamMasDiv").html(response);					
						$("#comparamMasDiv").show();
					}
				});
		}else{
			if( cpmId != '') {				
				var url = "ComparamMaster.html?formForUpdate";
				var returnData ={
						"cpmId" : cpmId,
						"mode" : mode
						};
				$.ajax({
					url : url,
					datatype: "json",
			        mtype: "POST",
					data : returnData,
					success : function(response) {					
						var divName = '.form-div';						
						$("#comparamMasDiv").html(response);
						$("#comparamMasDiv").show();
					}
				});
			}
		}
	}
	
	
	function editStatus() {					
		if( $('#cpmEditStatus').is(':checked') ) {
			$('.statusClass').each(function(index){					
				$(this).prop("disabled", false);					
			});
		} else {				
			$('.statusClass').each(function(index){					
				$(this).prop("disabled", true);					
			});
		}
	}
	