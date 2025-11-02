/**
 * @author vishwajeet.kumar
 * @since 23 May 2018
 */
var WorkVigilanceURL = "WorkVigilance.html";
var fileArray = [];
var receptionDetById = [];

$(document).ready(function() {

	
	
	/**
	 * This method is used to Search All work Vigilance
	 * workVigilanceSummary.jsp START METHOD
	 */
  $("#searchWorkVigilance").click(function() {	  
	  var errorList = [];
	  var referenceType = $("#referenceType").find("option:selected").attr('value');
	  var vigilenceReferenceNo = $('#vigilenceReferenceNo').val();
	  var memoDate = $('#memoDate').val();
	  var inspectionDate = $('#inspectionDate').val();

	  if (referenceType != ''|| vigilenceReferenceNo != ''|| memoDate != ''|| inspectionDate != '') {
		 
		  var requestData = 'referenceType='+ referenceType+ '&vigilenceReferenceNo='+ vigilenceReferenceNo+ '&memoDate='+ memoDate+ 
		  '&inspectionDate='+ inspectionDate;
		  	var table = $('#datatables').DataTable();
		  	table.rows().remove().draw();
		  	$(".warning-div").hide();
		  	var ajaxResponse = __doAjaxRequest(WorkVigilanceURL+ '?filterWorkVigilanceListData', 'POST',requestData, false,'json');

		  var result = [];								
		  $.each(ajaxResponse,function(index) {
			  
			  var obj = ajaxResponse[index];
			  result.push([index+1,obj.referenceType,obj.referenceNumber,obj.memoDateDesc,obj.inspectDateDesc,obj.status,'<td >'
				  + '<button type="button"  class="btn btn-blue-2 btn-sm margin-right-10 "   onclick="viewWorkVigilance(\''+ obj.vigilanceId+ '\')" title="View"><i class="fa fa-eye"></i></button>'
				  + '<button type="button"  class="btn btn-primary btn-sm margin-right-10 "    onclick="viewResponseAndAction(\''+ obj.vigilanceId+ '\')" title="View Response & Action"><i class="fa fa-gears"></i></button>'
				  + '<button type="button" class="btn btn-success btn-sm margin-right-10"    onclick="editWorkVigilance(\''+ obj.vigilanceId	+ '\')"  title="Edit"><i class="fa fa-pencil"></i></button>'
				  + '</td>' ]);
		  });
		  table.rows.add(result);
		  table.draw();
	  } else {
		  errorList.push(getLocalMessage('work.Def.valid.select.any.field'));
		  displayErrorsOnPage(errorList);
	  }
  });
	
	
	$("#attachDoc").on("click", '.delButton', function(e) {		
			var countRows = -1;
			$('.appendableClass').each(function(i) {
			if ( $(this).closest('tr').is(':visible') ) {
				countRows = countRows + 1;			
			 }
		});
			row = countRows;
			if (row != 0) {
			 $(this).parent().parent().remove();					
			 row--;
		   //	reOrderTableIdSequence();
		}
		e.preventDefault();
	});	
	
	 $("#deleteDoc").on("click", '#deleteFile', function(e) {
		var errorList = [];						
		if (errorList.length > 0) {
		  $("#errorDiv").show();
		  displayErrorsOnPage(errorList);
		 return false;
		}else{
	           $(this).parent().parent().remove();
				var fileId = $(this).parent().parent().find('input[type=hidden]:first').attr('value');
				if(fileId != ''){
					fileArray.push(fileId);
				}
			    $('#removeFileById').val(fileArray);
			}
		});
	
	$("#datatables").dataTable({
		"oLanguage" : {
			"sSearch" : ""
		},
		"aLengthMenu" : [ [ 5, 10, 15, -1 ], [ 5, 10, 15, "All" ] ],
		"iDisplayLength" : 5,
		"bInfo" : true,
		"lengthChange" : true
	});

	$('.datepicker').datepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		changeYear : true,
		yearRange : "-100:-0"
	});
		
});

function openAddWorkVigilence(formUrl, requestData) {	
	var divName = '.content-page';
	var ajaxResponse = doAjaxLoading(formUrl + '?' + requestData, {}, 'html',
			divName);
	$(divName).removeClass('ajaxloader');
	$(divName).html(ajaxResponse);
	prepareTags();
}

function saveVigilance(vigilanceData){	
	var errorList = [];
	var referenceType = $("#referenceType").find("option:selected").attr('value');
	var memoDate = $("#memoDate").val();
	var inspectionDate = $("#inspectionDate").val();
	var memoType = $("#memoType").val();
	var commentRemarks = $("#commentRemarks").val();
	
	if(referenceType == null || referenceType == ''){
		errorList.push(getLocalMessage('work.vigilance.please.select.reference.type'));
	}
	if(memoDate == null || memoDate == ''){
		errorList.push(getLocalMessage('work.vigilance.please.select.memo.date'));
	}
	if(inspectionDate == null || inspectionDate == ''){
		errorList.push(getLocalMessage('work.vigilance.please.select.inspection.date'));
	}
	if(memoType == null || memoType == ''){
		errorList.push(getLocalMessage('work.vigilance.please.select.memo.type'));
	}
	
	if(commentRemarks == null || commentRemarks == ''){
		errorList.push(getLocalMessage('work.vigilance.please.enter.comments'));
	}
	
	if(errorList.length > 0){
		
		displayErrorsOnPage(errorList);
	}else{		
		
		return saveOrUpdateForm(vigilanceData,getLocalMessage('work.Vigilance.creation.successfull'), 'WorkVigilance.html', 'saveform');
	}	
}


function viewWorkVigilance(vigilanceId){	
	var divName = '.content-page';
	var requestData = {
			'vigilanceId' : vigilanceId,
		}
	var ajaxResponse = __doAjaxRequest(WorkVigilanceURL + '?viewWorkVigilance', 'POST', requestData, false, 'html');
	$(divName).removeClass('ajaxloader');
	$(divName).html(ajaxResponse);
	prepareTags()
}

function editWorkVigilance(vigilanceId){	
	var divName = '.content-page';
	var requestData = {
			'vigilanceId' : vigilanceId,
		}
	var ajaxResponse = __doAjaxRequest(WorkVigilanceURL + '?editWorkVigilance', 'POST', requestData, false, 'html');
	$(divName).removeClass('ajaxloader');
	$(divName).html(ajaxResponse);
	prepareTags()
}

function viewResponseAndAction(vigilanceId){	
	var divName = '.content-page';
	var requestData = {
			'vigilanceId' : vigilanceId,
		}
	var ajaxResponse = __doAjaxRequest(WorkVigilanceURL + '?viewResponseAndAction', 'POST', requestData, false, 'html');
	$(divName).removeClass('ajaxloader');
	$(divName).html(ajaxResponse);
	prepareTags()
}


function saveResponseMemoVigilance(responsMemoData){	
	var errorList =[];
	
	if(errorList.length > 0){
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	}else{
		$("#errorDiv").hide();
		var formName = findClosestElementId(responsMemoData, 'form');
		var theForm = '#' + formName;
		var requestData = __serializeForm(theForm);
		var response = __doAjaxRequest(WorkVigilanceURL+'?saveResponseAndAction', 'POST',
				requestData, false);		
		showConfirmBox();
	}	
}

function fileCountUpload(element) {	
	var formName = findClosestElementId(element, 'form');
	var theForm = '#' + formName;
	var requestData = __serializeForm(theForm);
	var response = __doAjaxRequest(WorkVigilanceURL + '?fileCountUpload', 'POST',
			requestData, false, 'html');
	$("#uploadTagDiv").html(response);
	prepareTags();
}


function getDesignationById(countRow){	
	var employeeDesignation= $("#empId" + countRow).find("option:selected").attr('code');
	
	if(employeeDesignation!="" && employeeDesignation!=undefined){
		$("#design"+countRow).val(employeeDesignation);	
	}	
}

function validateReferenceDetails(errorList){	
	$(".vigilanceAppendableClass").each(function(i) {		
		var empId = $("#empId" + i).val();
		
		var constant = i+1;
		if(empId == ""){
			errorList.push(getLocalMessage("work.vigilance.please.select.employee.name")+" "+constant);
		}
	});
	return errorList;
}

$("#receptionDetailsTable").on("click",'.addReferenceDetails',function(e) {	
	  var count = $('#receptionDetailsTable tr').length - 1;
	  var errorList = [];
	  errorList = validateReferenceDetails(errorList);	
      if (errorList.length > 0) { 
	       $("#errorDiv").show();
	       displayErrorsOnPage(errorList);
	 } 
    else {
			   $("#errorDiv").addClass('hide');
			    e.preventDefault();
				var clickedRow = $(this).parent().parent().index();
				var content = $('#receptionDetailsTable tr').last().clone();
				$('#receptionDetailsTable tr').last().after(content);
				content.find("input:hidden").attr("value", "");
				content.find("input:text").val('');
				content.find("select").attr("selected", "selected").val('');
				reOrderVigilanceReferenceDetails();
			}
});

function reOrderVigilanceReferenceDetails(){
	$('.vigilanceAppendableClass').each(function(i){		
		$(this).find("hidden:eq(0)").attr("id","vlDetId" + (i));			
		$(this).find("select:eq(0)").attr("id","empId" + (i)).attr("onchange","getDesignationById("+i+");");
		$(this).find("input:text:eq(0)").attr("id" ,"sNo" + (i));
		$(this).find("input:text:eq(1)").attr("id" ,"design" + (i));
		
		$(this).find("hidden:eq(0)").attr("name","vigilanceDto.vigilanceDetails[" + (i) + "].vlDetId");
		$(this).find("select:eq(0)").attr("name","vigilanceDto.vigilanceDetails[" + (i)+ "].empId");
		$(this).find("input:text:eq(1)").attr("name" ,"vigilanceDto.vigilanceDetails[" + (i)+ "].empDesignation");
		$("#sNo" + i).val(i+1);
	});
}

$('#receptionDetailsTable').on("click",'.deleteVigilanceRefDetails' , function(e){	
	var errorList = [];
	var count = 0;
	$('.vigilanceAppendableClass').each(function(i){
		count += 1;
	});
	var rowCount = $('#receptionDetailsTable tbody tr').length;
	 if(rowCount <= 1){
		 return false;
		 errorList.push(getLocalMessage("first.row.cannot.be.deleted"));
	 }
	   if(errorList.length > 0){
		    $("#errorDiv").show();
		    displayErrorsOnPage(errorList);
			return false;
	 }else{
		 $(this).parent().parent().remove();
		 var vigilance = $(this).parent().parent().find('input[type=hidden]:first').attr('value');
			if(vigilance != ''){
				receptionDetById.push(vigilance);
				}
			$('#referenceDetailsById').val(receptionDetById);
			reOrderVigilanceReferenceDetails();
	 }	
});


function resetWorkVigilence() {
	$("#postMethodForm").prop('action', '');
	$("#postMethodForm").prop('action', WorkVigilanceURL);
	$("#postMethodForm").submit();
}

function backWorkVigilance() {
	$("#postMethodForm").prop('action', '');
	$("#postMethodForm").prop('action', WorkVigilanceURL);
	$("#postMethodForm").submit();
}

function showConfirmBox() {
	var errMsgDiv = '.msg-dialog-box';
	var message = '';
	var cls = 'Proceed';
	message += '<h4 class=\"text-center text-blue-2 padding-12\"> '+ getLocalMessage('scheme.master.creation.success') +' </h4>';
	message += '<div class=\'text-center padding-bottom-10\'>'
			+ '<input type=\'button\' value=\'' + cls
			+ '\'  id=\'btnNo\' class=\'btn btn-blue-2 \'    '
			+ ' onclick="proceed()"/>' + '</div>';

	$(errMsgDiv).addClass('ok-msg').removeClass('warn-msg');
	$(errMsgDiv).html(message);
	$(errMsgDiv).show();
	$('#btnNo').focus();
	showModalBoxWithoutClose(errMsgDiv);
	return false;
}
