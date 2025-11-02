/**
 * @Author hiren.poriya
 */

var TENDER_URL = "TenderInitiation.html";
var WorkDefURL= "WmsWorkDefinationMaster.html";
var removeWorkIdArray=[];
$(document).ready(function(){
	
	$('#TenderInitiation').validate({
		onkeyup: function(element) {
			this.element(element);
			console.log('onkeyup fired');
		},
		onfocusout: function(element) {
			this.element(element);
			console.log('onfocusout fired');
		}});
	
	 
	 $('[id^="tenderType"]').data('rule-required',true);
	 $('[id^="tenderValue"]').data('rule-required',true);
	 $('[id^="vendorId"]').data('rule-required',true);
	 $('[id^="vendorWorkPeriodUnit"]').data('rule-required',true);
	 $('[id^="venderClassId"]').data('rule-required',true);
	 
	$("#datatables").dataTable({
		"oLanguage": { "sSearch": "" } ,
		"aLengthMenu": [ [5, 10, 15, -1], [5, 10, 15, "All"] ],
	    "iDisplayLength" : 5, 
	    "bInfo" : true,
	    "lengthChange": true
	    });	 

	
	$("#prepareTender").click(function(){
		var requestData ={"type":"C"}
		var ajaxResponse = __doAjaxRequest(TENDER_URL+'?form', 'POST', requestData, false,'html');
		$('.content-page').html(ajaxResponse);	
	});
	
	
	//tender date
	
	$('.tenderDatePicker').datepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		changeYear : true,
		maxDate : '-0d',
		yearRange : "-100:-0"
	});
	
	
	var tenderDatePicker = $('.tenderDatePicker');
	tenderDatePicker.each(function () {
		var fieldValue = $(this).val();
		if (fieldValue.length > 10) {
			$(this).val(fieldValue.substr(0, 10));
		}
	});
	
	
	// resolution date picker
	$('.resolutionDatePicker').datepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		changeYear : true,
		maxDate : '-0d',
		yearRange : "-100:-0",
	    onSelect: function(selected) {
			$(".issueFromDatePicker").datepicker("option","minDate", selected);
			$(".publishDatePicker").datepicker("option","minDate", selected);
			//$("#resolutionNo").addClass("mandColorClass");
		    //$("#resolutionNo").data('rule-required',true);
			
	      } 
	});
	
	
	var resolutionDate = $('#resolutionDate');
	resolutionDate.each(function () {
		var resolutionDates = $(this).val();
		if (resolutionDates.length > 10) {
			$(this).val(resolutionDates.substr(0, 10));
		}
	});
	var dateFields = $('.resolutionDatePicker');
	dateFields.each(function () {
		var fieldValue = $(this).val();
		if (fieldValue.length > 10) {
			$(this).val(fieldValue.substr(0, 10));
		}
	});
	
	
	//issue from date date picker
	$('.issueFromDatePicker').datepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		changeYear : true,
		yearRange : "1900:2200",
		   onSelect: function(selectedDate) {
				$(".issueToDatePicker").datepicker("option","minDate", selectedDate);
				$(".publishDatePicker").datepicker("option","maxDate", selectedDate);
				issueFromDateValid();
		      } 
	});
	var datepickerEndDate = $('.issueFromDatePicker');
  	datepickerEndDate.each(function () {
		var fieldValue = $(this).val();
		if (fieldValue.length > 10) {
			$(this).val(fieldValue.substr(0, 10));
		}
	});
  	
  	

  	//issue to date date picker
	$('.issueToDatePicker').datepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		changeYear : true,
		yearRange : "1900:2200",
		 onSelect: function(selectedDate) {
				$(".technicalOpenDatePicker").datepicker("option","minDate", selectedDate);
				issueToDateValid();
		      } 
	});
	
	var issueToDatePicker = $('.issueToDatePicker');
	issueToDatePicker.each(function () {
		var fieldValue = $(this).val();
		if (fieldValue.length > 10) {
			$(this).val(fieldValue.substr(0, 10));
		}
	});
  	
  	
	
	
	//technical  open date
	$('.technicalOpenDatePicker').datepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		changeYear : true,
		yearRange : "1900:2200",
		 onSelect: function(selectedDate) {
				$(".financialeOpenDatePicker").datepicker("option","minDate", selectedDate);
				technicalOpenDateValid();
		      } 
	});
	
	var technicalOpenDatePicker = $('.technicalOpenDatePicker');
	technicalOpenDatePicker.each(function () {
		var fieldValue = $(this).val();
		if (fieldValue.length > 10) {
			$(this).val(fieldValue.substr(0, 10));
		}
	});
	
	
	// financial open date
	$('.financialeOpenDatePicker').datepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		changeYear : true,
		yearRange : "1900:2200",
		 onSelect: function(selected) {
				financeDateValid();
			  } 
	});
	
	var financialeOpenDatePicker = $('.financialeOpenDatePicker');
	financialeOpenDatePicker.each(function () {
		var fieldValue = $(this).val();
		if (fieldValue.length > 10) {
			$(this).val(fieldValue.substr(0, 10));
		}
	});

	


	//publish date picker
	$('.publishDatePicker').datepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		changeYear : true,
		maxDate : '-0d',
		yearRange : "1900:2200",
		onSelect: function(selected) {
			publishDateValid();
		  } 
	
	});
	
	
	var publishDatePicker = $('.publishDatePicker');
	publishDatePicker.each(function () {
		var fieldValue = $(this).val();
		if (fieldValue.length > 10) {
			$(this).val(fieldValue.substr(0, 10));
		}
	});
	
  	
	// financial open date
	$('.initiationDatePicker').datepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		changeYear : true,
		yearRange : "1900:2200"
	});
	
	var initiationDatePicker = $('.initiationDatePicker');
	initiationDatePicker.each(function () {
		var fieldValue = $(this).val();
		if (fieldValue.length > 10) {
			$(this).val(fieldValue.substr(0, 10));
		}
	});
	
  	$("#resetTender").click(function(){
		var requestData ={"mode":"C"}
		var ajaxResponse = __doAjaxRequest(TENDER_URL+'?form', 'POST', requestData, false,'html');
		$('.content-page').html(ajaxResponse);
		$('.workProj').html("");
	});
  	
  	$("#searchTender").click(function() {
  		var errorList=[];
  			var projId = $('#projId').val();
  			var initiationNo = $('#initiationNo').val();
  			var initiationDate = $('#initiationDate').val();
  			var tenderCategory = $('#tenderCategory').val();
  			if( projId!= '' ||initiationNo != '' || initiationDate!= '' ||tenderCategory != '0' ){
  				var requestData = 'projId='+projId +'&initiationNo='+initiationNo+'&initiationDate='+initiationDate+'&tenderCategory='+tenderCategory;
  				var table = $('#datatables').DataTable();
  				table.rows().remove().draw();
  				$(".warning-div").hide();
  				var ajaxResponse = __doAjaxRequest(TENDER_URL+'?filterTenderData', 'POST',requestData, false,'json');
  				var result = [];
  				$.each(ajaxResponse, function(index){
  					var obj = ajaxResponse[index];
  					if(obj.initiationNo == null){
  						result.push([obj.initiationNo,obj.initiationDateDesc,obj.tenderNo,obj.projectName,obj.tenderCategoryDesc,obj.tenderTotalEstiAmount,'<td class="text-center">'+
  							  '<button type="button"  class="btn btn-green-3 btn-sm margin-right-10 " style="margin-left:10px;" onClick="initiateTender(\''+obj.tndId+'\')" title="Initiate Tender"><i class="fa fa-share-square-o"></i></button>'+
  							  '<button type="button" class="btn btn-blue-2 btn-sm margin-right-10" onClick="viewTender(\''+obj.tndId+'\')"  title="View"><i class="fa fa-eye"></i></button>'+
  							 '<button type="button" class="btn btn-warning btn-sm margin-right-10" onClick="editTender(\''+obj.tndId+'\')"  title="Edit"><i class="fa fa-pencil"></i></button>'+
  							 '<button type="button" class="btn btn-danger btn-sm margin-right-10" onClick="deleteTender(\''+obj.tndId+'\')"  title="Delete"><i class="fa fa-trash"></i></button>'+
  							  '</td>']);
  					}else {
  						if(obj.tenderNo== null){
  							result.push([obj.initiationNo,obj.initiationDateDesc,obj.tenderNo,obj.projectName,obj.tenderCategoryDesc,obj.tenderTotalEstiAmount,'<td class="text-center">'+
  							  '<button type="button" class="btn btn-blue-2 btn-sm margin-right-10" style="margin-left:10px; onClick="viewTender(\''+obj.tndId+'\')"  title="View"><i class="fa fa-eye"></i></button>'+
  							  '<button type="button"  class="btn btn-primary btn-sm margin-right-10 " style="margin-left:10px;" onClick="updateTender(\''+obj.tndId+'\')" title="Update"><i class="fa fa-line-chart"></i></button>'+
  							 /*'<button type="button" class="btn btn-danger btn-sm margin-right-10" onClick="deleteTender(\''+obj.tndId+'\')"  title="Delete"><i class="fa fa-trash"></i></button>'+*/
  							  '</td>']);	
  						}else{
  							result.push([obj.initiationNo,obj.initiationDateDesc,obj.tenderNo,obj.projectName,obj.tenderCategoryDesc,obj.tenderTotalEstiAmount,'<td class="text-center">'+
  							  '<button type="button" class="btn btn-blue-2 btn-sm margin-right-10" style="margin-left:10px; onClick="viewTender(\''+obj.tndId+'\')"  title="View"><i class="fa fa-eye"></i></button>'+
  							  '<button type="button"  class="btn btn-primary btn-sm margin-right-10 " style="margin-left:10px;" onClick="updateTender(\''+obj.tndId+'\')" title="Update"><i class="fa fa-line-chart"></i></button>'+
  							  '<button type="button" class="btn btn-warning btn-sm margin-right-10" onClick="printLoa(\''+obj.tndId+'\')"  title="Print LOA"><i class="fa fa-print"></i></button>'+
  							  '</td>']);
  						}
  						
					}
  		         });
  				table.rows.add(result);
  				table.draw();
  			}else{
  				errorList.push(getLocalMessage('tender.search.validation'));
  				displayErrorsOnPage(errorList);
  			}
  	   });
  	
  	
  	if( $("#mode").val()=="E" ||$("#mode").val()=="V" )	
	 {
		//issue from date should be after resolution date.
		var resolutionDate =  $("#resolutionDate").val();
		$(".issueFromDatePicker ").datepicker("option","minDate", resolutionDate);
		
		if(resolutionDate!=null && resolutionDate!=""){
			$("#resolutionNo").addClass("mandColorClass");
		}
		
		//issue to date should be after issue from date.
		var issueFromDate =  $("#issueFromDate").val();
		$(".issueToDatePicker").datepicker("option","minDate", issueFromDate);
		
		//publish date should be between resolution date and issue from date.
		$(".publishDatePicker").datepicker("option","minDate", resolutionDate);
		$(".publishDatePicker").datepicker("option","maxDate", issueFromDate);
		
		//technical open date should be after issue to date.
		var issueToDate =  $("#issueToDate").val();
		$(".technicalOpenDatePicker").datepicker("option","minDate", issueToDate);
		
		//financial open date should be after technical open date.
		var technicalOpenDate =  $("#technicalOpenDate").val();
		$(".financialeOpenDatePicker ").datepicker("option","minDate", technicalOpenDate);
	
	 }
});



function financeDateValid(){
	var technicalOpenDate =  $("#technicalOpenDate").val();	
	var resolutionDate =  $("#resolutionDate").val(); 
	if(resolutionDate ==''){
		showAlertBoxForForDateValid("financialeOpenDate",getLocalMessage("tender.resolutiondate.valid"));
	}else{
		if(technicalOpenDate=='')
		{
			showAlertBoxForForDateValid("financialeOpenDate",getLocalMessage("tender.techbiddate.valid"));
		}
	}
	
}

function technicalOpenDateValid(){
	var issueToDate =  $("#issueToDate").val();	
	var resolutionDate =  $("#resolutionDate").val(); 
	if(resolutionDate ==''){
		showAlertBoxForForDateValid("technicalOpenDate",getLocalMessage("tender.resolutiondate.valid"));
	}else{
	if(issueToDate=='')
		{
			showAlertBoxForForDateValid("technicalOpenDate",getLocalMessage("tender.issuetill.valid"));
		}
	}
}


function issueToDateValid(){
	var issueFromDate =  $("#issueFromDate").val();	
	if(issueFromDate=='')
		{
			showAlertBoxForForDateValid("issueToDate",getLocalMessage("tender.issuefrom.valid"));
		}
}

function issueFromDateValid(){
	var resolutionDate =  $("#resolutionDate").val();	
	if(resolutionDate=='')
		{
			showAlertBoxForForDateValid("issueFromDate",getLocalMessage("tender.resolutiondate.valid"));
		}
}


function publishDateValid(){
	
	var resolutionDate =  $("#resolutionDate").val();	
	var issueFromDate =  $("#issueFromDate").val();	
	if(resolutionDate=='' || issueFromDate=='')
		{
			showAlertBoxForForDateValid("publishDate",getLocalMessage("tender.resolutiondate.issuefrom.valid"));
		}
}



function showAlertBoxForForDateValid(id,msg){
	var	errMsgDiv		=	'.msg-dialog-box';
	var message='';
	var cls = 'Ok';
	message	+='<h4 class=\"text-center text-blue-2 padding-10\">'+msg+'</h4>';
	 message	+='<div class=\'text-center padding-bottom-10\'>'+	
	'<input type=\'button\' value=\''+cls+'\'  id=\'btnNo\' class=\'btn btn-blue-2 \'    '+ 
	' onclick="closeAlertForm()"/>'+
	'</div>';
	
	$(errMsgDiv).addClass('ok-msg').removeClass('warn-msg'); 
	$(errMsgDiv).html(message);
	$('#'+id).val("");
	$(errMsgDiv).show();
	showModalBox(errMsgDiv);
}

function closeAlertForm()
{
	var childDivName	=	'.child-popup-dialog';
	$(childDivName).hide();
	$(childDivName).empty();
	disposeModalBox();
	$.fancybox.close();
}
function getProjects(obj){
var deptId = $(obj).val();
$('#projId').html('');
$('#projId').append($("<option></option>").attr("value","").text(getLocalMessage('selectdropdown'))).trigger('chosen:updated');
$('.workClass').hide();
if(deptId!="" &&  deptId!=0){
	var requestData ={"deptId":deptId}
	var projectList = __doAjaxRequest(TENDER_URL+'?getProjectList', 'POST', requestData, false,'json');
	 $.each(projectList, function(index, value) {
		 $('#projId').append($("<option></option>").attr("value",value.projId).attr("code",value.rsoNumber+","+value.rsoDate).text(value.projNameEng));
	});
	 $('#projId').trigger('chosen:updated');	
   }
}

function editTender(tdId){
	var requestData = 'tdId='+tdId+'&mode=E';
	var ajaxResponse = __doAjaxRequest(TENDER_URL+'?form', 'POST',requestData, false,'html');
	$('.content-page').html(ajaxResponse);	
}

function viewTender(tdId){
	var requestData = 'tdId='+tdId+'&mode=V';
	var ajaxResponse = __doAjaxRequest(TENDER_URL+'?form', 'POST',requestData, false,'html');
	$('.content-page').html(ajaxResponse);	
	$("#TenderInitiation :input").prop("disabled", true); 
	$("select").prop("disabled", true).trigger("chosen:updated");
	$(".workClass").prop("disabled",false);
	$(".viewEstimate").prop("disabled",false);
	$("#button-Cancel").prop("disabled", false);
}
function initiateTender(tenderId){
	 var requestData = 'tenderId='+tenderId;
	 var response = __doAjaxRequest(TENDER_URL+'?initiateTender', 'POST', requestData, false,'json');
	 if(response=="Y"){
	  showConfirmBox(getLocalMessage("tender.initated.success"));
	}else{
		showConfirmBox(response);
	 }
	}


function deleteTender(tndId){
	 var requestData = 'tndId='+tndId;
	 var response = __doAjaxRequest(TENDER_URL+'?deleteTender', 'POST', requestData, false,'json');
	 if(response){
	  showConfirmBox(getLocalMessage("tender.delete.success"));
	}else{
	    $(childDivName).html("Internal errors");
		showModalBox(childDivName);
	  }
	}


function showConfirmBox(msg){
	var	errMsgDiv		=	'.msg-dialog-box';
	var message='';
	var cls = 'Proceed';
	message	+='<h4 class=\"text-center text-blue-2 padding-10\">'+msg+'</h4>';
	 message	+='<div class=\'text-center padding-bottom-10\'>'+	
	'<input type=\'button\' value=\''+cls+'\'  id=\'btnNo\' class=\'btn btn-blue-2 \'    '+ 
	' onclick="BackTenderHome()"/>'+
	'</div>';
	$(errMsgDiv).addClass('ok-msg').removeClass('warn-msg'); 
	$(errMsgDiv).html(message);
	$(errMsgDiv).show();
	$('#btnNo').focus();
	showModalBoxWithoutClose(errMsgDiv);
	return false;
}

function getApprovedWork(Object){
	var projId = $(Object).val();
	$('.workClass').hide();
	$('.workProj').html('');
	
	$("#resolutionNo").val('');
	$("#resolutionDate").val('');
	
	if(projId!="" &&  projId!="0"){
		var requestData ={"projId":projId}
		var response = __doAjaxRequest(TENDER_URL+'?getEstimatedWork', 'POST', requestData, false,'html');
		  if(response=="") {
			 $('#projId').val("").trigger('chosen:updated');
	  		var warnMsg=getLocalMessage("tender.noaprrovedwork.valid");
	  		var message	='<p class="text-blue-2 text-center padding-15">'+ warnMsg+'</p>';
	  		$(childDivName).addClass('ok-msg').removeClass('warn-msg');
	  		$(childDivName).html(message);
	  		$(childDivName).show();
	  		$('#yes').focus();
	  		showModalBox(childDivName);
	  		return false;
		} else{
			$('.workClass').html(response);	
			$('.workClass').show();
			
		    $('[id^="initiated"]').prop('checked',false);
		    
		    //enable estimate button for view estimate
		    $('.viewEstimate').prop("disabled",false);
		    
		    //disabled all fields
		     $('[id^="tenderFeeAmt"]').prop('disabled',true);
		     $('[id^="venderClassId"]').prop('disabled',true);
		     $('[id^="tenderSecAmt"]').prop('disabled',true);
		     $('[id^="vendorWorkPeriodUnit"]').prop('disabled',true);
		     $('[id^="vendorWorkPeriod"]').prop('disabled',true);
					     
		     var projectDetails = $("#projId").find("option:selected")
					.attr('code').split(",");
			$("#resolutionNo").val(projectDetails[0]);
			$("#resolutionDate").val(formatDate(projectDetails[1]));
		} 	
	}
}

function saveTender(formObj){
	var errorList=[];
	  errorList  = validateTenderDetails(errorList);
	if(errorList.length == 0){
	return saveOrUpdateForm(formObj,"", TENDER_URL, 'saveform');
	}else{
			displayErrorsOnPage(errorList);
	}
}

function validateTenderDetails(errorList){
	var deptId = $("#deptId").val();
	var projId = $("#projId").val();
	var tenderCategory = $("#tenderCategory").val();
	
	var resolutionDate = $("#resolutionDate").val();
	var resolutionNo = $("#resolutionNo").val();
	
	var issueFromDate = $("#issueFromDate").val();
	var issueToDate = $("#issueToDate").val();
	var publishDate = $("#publishDate").val();
	var technicalOpenDate = $("#technicalOpenDate").val();
	var financialeOpenDate = $("#financialeOpenDate").val();
	var tndValidityDay = $("#tndValidityDay").val();
	
	
	
	if(deptId == null ||deptId == ""){
		errorList.push(getLocalMessage('tender.select.dept'));
	}
	if(projId == null ||projId == ""){
		errorList.push(getLocalMessage('work.Def.valid.select.projName'));
	}
	if(tenderCategory == null ||tenderCategory == "0"){
		errorList.push(getLocalMessage('tender.select.category'));
	}
	
	if(resolutionNo == null ||resolutionNo == ""){
		errorList.push(getLocalMessage('Please Enter resolution No.'));
	}
	
	if(resolutionDate == null || resolutionDate == ""){
		errorList.push(getLocalMessage('Please select resolution Date'));
	}
	
	if(issueFromDate == null ||issueFromDate == ""){
		errorList.push(getLocalMessage('Please select issue from date'));
	}
	
	if(issueToDate == null ||issueToDate == ""){
		errorList.push(getLocalMessage('Please select issue to date'));
	}
	
	if(publishDate == null ||publishDate == ""){
		errorList.push(getLocalMessage('Please select publish date'));
	}
	
	if(technicalOpenDate == null ||technicalOpenDate == ""){
		errorList.push(getLocalMessage('Please select technical open date'));
	}
	
	if(financialeOpenDate == null ||financialeOpenDate == ""){
		errorList.push(getLocalMessage('Please select financial open date'));
	}
	
	if(tndValidityDay == null ||tndValidityDay == ""){
		errorList.push(getLocalMessage('tender.validity.vldn'));
	}
	
  if(errorList.length == 0){
	  errorList  = validateTenderWork(errorList);
  }
	return errorList;
}

function validateTenderWork(errorList){
	var workSeleted = false;
	$(".tenderWork").each(function(i){
		var initiated = $("#initiated"+i).is(':checked');
	  if(initiated){
		  workSeleted= true;
		   var tenderFeeAmt= $("#tenderFeeAmt"+i).val();
		   var venderClassId= $("#venderClassId"+i).val();
		   var tenderSecAmt= $("#tenderSecAmt"+i).val();
		   var vendorWorkPeriodUnit= $("#vendorWorkPeriodUnit"+i).val();;
		   var vendorWorkPeriod= $("#vendorWorkPeriod"+i).val();
			var c = i+1;
			if(tenderFeeAmt == null ||tenderFeeAmt == ""){
				errorList.push(getLocalMessage('Please enter Tender fee amount-'+c));
			}
			if(venderClassId == null ||venderClassId == ""){
				errorList.push(getLocalMessage('Please select Vendor class-'+c));
			}
			if(tenderSecAmt == null ||tenderSecAmt == ""){
				errorList.push(getLocalMessage('Please enter tender security deposit amount-'+c));
			}
			if(vendorWorkPeriodUnit == null ||vendorWorkPeriodUnit == ""){
				errorList.push(getLocalMessage('Please select work duration unit-'+c));
			}
			if(vendorWorkPeriod == null ||vendorWorkPeriod == ""){
				errorList.push(getLocalMessage('Please enter work period-'+c));
			}
	  }else{
		  if($("#mode").val()=='E'){
		  var tndWId = $("#tndWId"+i).val();
		  if(tndWId!= null && tndWId!=""){
			  removeWorkIdArray.push(tndWId);
		  }
		}
	  }
	});
	
	$('#removeWorkIdArray').val(removeWorkIdArray);
	if(!workSeleted){
		errorList.push(getLocalMessage('tender.select.anywork.valid'));
	}
	return errorList;
}



function setAmount(index){
	if($("#initiated"+index).is(':checked')){
		$("#tenderFeeAmt"+index).prop("disabled",false);
		$("#venderClassId"+index).prop("disabled",false);
		$("#tenderSecAmt"+index).prop("disabled",false);
		$("#vendorWorkPeriodUnit"+index).prop("disabled",false);
		$("#vendorWorkPeriod"+index).prop("disabled",false);
	}else{
		$("#tenderFeeAmt"+index).val("").prop("disabled",true);
		$("#venderClassId"+index).val("").prop("disabled",true);
		$("#tenderSecAmt"+index).val("").prop("disabled",true);
		$("#vendorWorkPeriodUnit"+index).val("").prop("disabled",true);
		$("#vendorWorkPeriod"+index).val("").prop("disabled",true);
	};
	
	$("#totalAmt").val("0.00");
	 var amount=0; 
	$(".tenderWork").each(function(i){
	var initiated = $("#initiated"+i).is(':checked');
	  if(initiated){
		  var  n= parseFloat(parseFloat($("#workEstimateAmt" + i).val()));
		    if (isNaN(n)) {
		        return n=0;
		    }
		    amount += n ;
    	var result = amount.toFixed(2);
	   $("#totalAmt").val(result);
	  }
	});
}



function updateTender(tndId){
	 var requestData = 'tndId='+tndId;
	 var response = __doAjaxRequest(TENDER_URL+'?updateTender', 'POST', requestData, false,'html');
	 $('.content-page').html(response);	
	
}


function saveupdatedTender(formObj){
	var errorList=[];
	 errorList  = validateUpdateTenderDetails(errorList);
	if(errorList.length == 0){
	return saveOrUpdateForm(formObj,"", TENDER_URL, 'saveUpdateTender');
	}else{
		displayErrorsOnPage(errorList);
	}
}


function validateUpdateTenderDetails(errorList){
	var projId = $("#projId").val();
	var tenderNo = $("#tenderNo").val();
	var tenderDate = $("#tenderDate").val();
	
	
	if(projId == null ||projId == ""){
		errorList.push(getLocalMessage('work.Def.valid.select.projName'));
	}
	if(tenderNo == null ||tenderNo == ""){
		errorList.push(getLocalMessage('tender.enter.tenderNo'));
	}
	if(tenderDate == null ||tenderDate == ""){
		errorList.push(getLocalMessage('tender.select.tenderdate'));
	}
	var count=0;
	$(".tenderWorkUpdate").each(function(i){
		
		var tenderType = $("#tenderType"+i).val();
		var tenderValue = $("#tenderValue"+i).val();
		var vendorId = $("#vendorId"+i).val();
		var tenderStampFee = $("#tenderStampFee"+i).val();
		var tenderNoOfDayAggremnt = $("#tenderNoOfDayAggremnt"+i).val();
		
		var c= i+1;
		if(tenderType == null ||tenderType == ""){
			errorList.push(getLocalMessage('Please select tender type-'+c));
		}
		if(tenderValue == null ||tenderValue == ""){
			errorList.push(getLocalMessage('Please select tender value-'+c));
		}
		if(vendorId == null ||vendorId == ""){
			errorList.push(getLocalMessage('Please select vendor-'+c));
		}
		if(tenderStampFee == null ||tenderStampFee == ""){
			errorList.push(getLocalMessage('Stamp Paper Fee Must not be Empty-'+c));
		}
		if(tenderNoOfDayAggremnt == null ||tenderNoOfDayAggremnt == ""){
			errorList.push(getLocalMessage('No. Of Days For Aggrement Must not be Empty-'+c));
		}
		
	});
	return errorList;
}


function openVendorMas(){
	var VendorURL='Vendormaster.html'
		$("#postMethodForm").prop('action', '');
		$("#postMethodForm").prop('action',VendorURL);
		$("#postMethodForm").submit();
}
function BackTenderHome(){
		$("#postMethodForm").prop('action', '');
		$("#postMethodForm").prop('action',TENDER_URL);
		$("#postMethodForm").submit();
}


function viewWorkEstimate(workId){
	var divName = '.content-page';
	var url = TENDER_URL+"?openEstimation";
	var requestData = $('#TenderInitiation').serialize()+"&workId="+workId;
	var ajaxResponse = __doAjaxRequest(url, 'POST', requestData, false, 'html');
	$(divName).removeClass('ajaxloader');
	$(divName).html(ajaxResponse);
	prepareTags();
	getSorByValue();
}

function getSorByValue() {
	var actionParam = {
		'actionParam' : $("#sorList").val(),
	    'sorId' : $("#sorId").val()
	}
	var url = "WorkEstimate.html?selectAllSorData";
	var ajaxResponse = __doAjaxRequest(url, 'POST', actionParam, false, 'html');
	$("#estimationTagDiv").html(ajaxResponse);
	prepareTags();
}


function printLoa(tndId){
	 var requestData = {
		'tndId' : tndId,
		"loaMode" : "P"
	}
	var response = __doAjaxRequest(TENDER_URL + '?updateTender', 'POST',
			requestData, false, 'html');
	$('.content-page').html(response);	
}

function printLoaByTenderDetislId(tndId){
	var requestData = {
			'tndId' : tndId,
	}
	var response = __doAjaxRequest(TENDER_URL + '?generateAndPrintLOA', 'POST',
			requestData, false, 'html');
	$('.content-page').html(response);	
}

function calculateTotalAmount(index) {
	var tenderType = $("#tenderType" + index).find("option:selected").attr('code');
	var tenderValue = $("#tenderValue" + index).val();
	var workEstimateAmt = $("#workEstimateAmt" + index).val();
	var totalTenderAmount="";

	if (tenderType != "" && tenderValue != "" && workEstimateAmt != "") {
		if (tenderType == "PER") {
			totalTenderAmount = (Number(workEstimateAmt * Number(100 + Number(tenderValue)) / 100)).toFixed(2);
			$("#totalTenderAmount" + index).val(totalTenderAmount);
		} else if (tenderType == "AMT") {
			$("#totalTenderAmount" + index).val(tenderValue);
		} else if (tenderType == "MUL") {
			$("#totalTenderAmount" + index).val((workEstimateAmt*tenderValue).toFixed(2));
		}
	}
	
}

function formatDate(date) {
	var parts = date.split("-");
	var formattedDate=parts[2]+"/"+parts[1]+"/"+parts[0];
	return formattedDate;
}