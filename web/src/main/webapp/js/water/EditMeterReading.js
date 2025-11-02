$(document).ready(function(e){
	var arrDisableDates={};
	var d=new Date();
	var month=d.getMonth()+1;
	var year = d.getFullYear();
	arrDisableDates[new Date(15+'/'+month+'/'+year)] = new Date(15+'/'+month+'/'+year);
	 
/*	if($('#single').is(':checked')){
		
		$('#connNumber').show();
		$('#multiSearch').hide();
	}*/
		var startDate =$("#readingStartDate").val();
		var endDate =$("#readingEndDate").val();
	
		$('.lessthancurrdate').datepicker({
			dateFormat: 'dd/mm/yy',	
			changeMonth: true,
			changeYear: true,
			minDate: startDate,
			maxDate: endDate
		});
		
		var dynaTree =$("#multipleDynateree").val();	
		if(dynaTree==='Y'){
		$("#tree").dynatree(
				{
		});
		$("#tree").dynatree("getRoot").visit(function(node){
		    node.expand(true);
		});
		
		$("#tree").dynatree({
		    onActivate: function(dtnode) {
		    	$('#hiddenCsidn').val(dtnode.data.target);
		    	$('#hiddenCsccn').val(dtnode.data.href);
		    	getData(dtnode.data.href,dtnode.data.target);
		    },
		});
	
		}
	prepareChallanDateTag();
	
/*	$("#single").click(function() {
		if($('#single').is(':checked'))
		{
		$('#connNumber').show();
		$('#multiSearch').hide();
		}
	else
		{
		$('#connNumber').hide();
		$('#multiSearch').show();
		}
		$('#selectHideShow').hide();
		$('#changeCycle,#changeCycleMulti').attr('checked', false);

	});
	
	$("#multiple").click(function() {
		if($('#multiple').is(':checked'))
		{
		//$('#connNumber').hide();
		$('#ccnNumber').val('');
		//$('#multiSearch').show();
		}
	else
		{
		$('#ccnNumber').val('');
		$('#connNumber').show();
		$('#multiSearch').hide();
		}
		$('#selectHideShow').hide();
		$('#changeCycle,#changeCycleMulti').attr('checked', false);
	});
	
	$('#changeCycle,#changeCycleMulti').click(function() {
		 if(this.checked) {
			 openBillCyclePage();
		}
	});

	$("#wardZone1,#wardZone2,#wardZone3,#wardZone4,#wardZone5").change(function (obj) {
		$('#changeCycle,#changeCycleMulti').attr('checked', false);
	});*/
	
	$("#proceed").hide();
	$("#saveFAmily").hide();
	
	var val=$("#mrdDate").val();
	$("#orgnlMrdDate").val(val);
	
	var extraConsumption=$("#extraConsumpId").val();    
	if($('option:selected', '#mtrStatus0').attr('code') == 'COF' || $('option:selected', '#mtrStatus0').attr('code') == 'MOK' ||
			$('option:selected', '#mtrStatus0').attr('code') == 'MOT' ||
			extraConsumption > 0){
		$("#c01Flag").prop("checked", false);	
		$("#c01Flag").attr("disabled", true);
	}
		
});
 
function serachWaterData(obj)
{
	var errorList = [];
	var ccnNumber = $('#ccnNumber').val();
	
	var ccnregexPattern = /^[a-zA-Z @.$#*]{3}\d{7}$/;
	if (!(ccnregexPattern.test(ccnNumber))) {
		errorList.push(getLocalMessage("receivable.demand.entry.validation.ccnidn"));
	}
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	}else{
	var formName	=	findClosestElementId(obj,'form');
	
	var theForm	=	'#'+formName;
	
	var url		=	'EditMeterReading.html?searchWaterRecords';
		
	$(theForm).attr('action',url);
	
	$(theForm).submit();
	}
}

function checkConcumption(index,csCCN){
	if($("#lastMtrRead"+index).val()!='' && $("#mrdMtrread"+index).val()!=''){
		var consumption=$("#mrdMtrread"+index).val()-$("#lastMtrRead"+index).val();
		if(consumption<0){
			var messageText="Eneterd reading is less than Previous reading.<br>Do you want to continue as meter reset?";
				var message='';
				message	+=	'<h5 class=\"text-center text-blue-2 padding-5\">'+messageText+'</h5>';
				message	+=	'<div class=\"text-center\">';					
				message	+=	'<input class=\"btn btn-blue-2\" type=\'button\' value=\'Yes\'';
				message	+=	' onclick="return closeBillCycleForm()"/> '; 
				message	+=	'<input class=\"btn btn-danger\" type=\'button\' value=\'No\'';
				message	+=	' onclick="return NoValue('+index+')"/>';
				message	+=	'</div>';
				//$(errMsgDiv).html(message);	
				//$(errMsgDiv).show();
				//showModalBoxWithoutClose(errMsgDiv);	
			return false;
		}
	}
}
function NoValue(index){
	$("#mrdMtrread"+index).val('');
	closeBillCycleForm();
}



function viewDetails(id)
{
	
	
	var requestData = {"id":id
	};
	var returnData =__doAjaxRequest('EditMeterReading.html?viewDetails','POST',requestData, false,'html');
	openPopupWithResponse(returnData);
}



function confirmToProceed(element){ 
	var errorList = [];
	 var index=0;
	/* if(Math.trunc( $("#orgnlMtrRead").val()) == $("#mrdMtrread0").val() && $("#orgnlcpdMetStatus").val() == $("#mtrStatus0").val()
			 && $("#orgnlMrdDate").val() == $("#mrdDate").val() && (($("#c01Flag").prop("checked") == false && $("#orgnlC01Flag").val() == 'N') ||
				 ($("#c01Flag").prop("checked") == true && $("#orgnlC01Flag").val() == 'Y') )){
		 errorList[index]="No Changes Detected";
	 } // Defect. #72446 :NO CHANGES DETECTED SYSTEM ERROR SHOWS(as Data is updated by backend) */
	 
	if (errorList.length == 0) {
	  	var theForm	=	'#ccnResultSearch';
		var requestData = {};
		requestData = __serializeForm(theForm);
		
		var returnData =__doAjaxRequest('EditMeterReading.html?proceed','POST',requestData, false,'html');
		{
			var divName = '#selectHideShow';
			var div = '#validationDiv'
			var tempDiv = $('<div id="tempDiv">' + returnData + '</div>');
			var errorsPresent = tempDiv.find('#errorDiv');
			if(errorsPresent.length>0){
				$(div).html(returnData);
			}else{
				$(divName).html(returnData);
			}
			$(divName).removeClass('ajaxloader');
		}
	}else{
		showVendorError(errorList);
	}
	 
}
 function saveData(element)
{
	 
	var result= saveOrUpdateForm(element,"Meter reading done successfully!", 'MeterReading.html' ,'saveform');
	prepareChallanDateTag();
	return result;
} 

function showVendorError(errorList){
	var errMsg = '<ul>';
	var errMsg = '<button type="button" class="close" aria-label="Close" src="css/images/close.png" onclick="closeOutErrBox()"><span aria-hidden="true">&times;</span></button><ul>';
	$.each(errorList, function(index) {
		errMsg += '<li><i class="fa fa-exclamation-circle"></i> &nbsp;' + errorList[index] + '</li>';
	});

	errMsg += '</ul>';
	$("#errorDiv").html(errMsg);
	$("#errorDiv").show();
	$("html, body").animate({ scrollTop: 0 }, "slow");
	return false;
}

function calDaysAndConsumption(eve)
{
	var idArray=[];
	 $('.checkall').each(function() { 
		 if(this.checked) {
         var id = $(this).attr('id');
         idArray.push(id);
		 }
     });
    $("#selectedvalues").val(idArray);
    
    if(idArray.length>0){
		 var idsData=idArray.join(", ");
		var theForm	=	'meterReadingForm';
		var formData ={
				"idarray":idsData,
		}
		var returnData =__doAjaxRequest('EditMeterReading.html?assignBillCycle','post',formData,false);
		closeBillCycleForm();
		return true;
		}
    /*else
    	{
    	var errMsg = 'Please select atleast one bill cycle for meter reading !';
		$('.error-div').html(errMsg);
		return false;
    	}*/
}


 function clearCalculation()
{
		$('#changeCycle,#changeCycleMulti').attr('checked', false);
	 	return true;
} 

function openBillCyclePage()
{
	 var requestData = {
			 "W1":$('#wardZone1').val()+"",
			 "W2":$('#wardZone2').val()+"",
			 "W3":$('#wardZone3').val()+"",
			 "W4":$('#wardZone4').val()+"",
			 "W5":$('#wardZone5').val()+""
	 }
	var returnData =__doAjaxRequest('MeterReading.html?openBillCycle','POST',requestData, false,'html');
	showModalBoxWithoutClose(returnData);
}

function closeBillCycleForm()
{
	var childDivName	=	'.child-popup-dialog';
	$(childDivName).hide();
	$(childDivName).empty();
	disposeModalBox();
	$.fancybox.close();
}

function prepareChallanDateTag() {
	var dateFields = $('.lessthancurrdate');
	dateFields.each(function () {
		var fieldValue = $(this).val();
		if (fieldValue.length > 10) {
			$(this).val(fieldValue.substr(0, 10));
		}
	});
}


function editMeterReading(element){ 
	//alert("hii");
	  
        var theForm	=	'meterReadingForm';
		var requestData = {};
	   // requestData = __serializeForm(theForm);
		requestData= $('#meterReadingViewForm').serialize();
		var returnData =__doAjaxRequest('MeterReading.html?MeterReadingViewEdit','POST',requestData, false,'html');
		if(returnData)
		{
			var divName = '#validationDiv';
			$(divName).removeClass('ajaxloader');
			$(divName).html(returnData);
		}
	 
}


function getFreqTypeData() {
	 
	var freqId = $("#freqType").val();
	var requestUrl = "MeterReading.html?getFreqTypeDetails";
	var requestData = {
		"id" : freqId
	};
	var ajaxResponse = __doAjaxRequest(requestUrl, 'post', requestData, false,'json');
	$('#cycleType').html('');
	 $('#cycleType').append($("<option></option>").attr("value",0).attr("code",0).text("select"));
	 $.each(ajaxResponse, function(index, value) {
	$('#cycleType').append($("<option></option>").attr("value",value.lookUpId).attr("code",value.lookUpId).text(value.descLangFirst));
	});
	 
	$('#cycleType').trigger('chosen:updated');	
	if($('#cycleId').val()!='' && $('#cycleId').val()!="0")
	$('#cycleType').val($('#cycleId').val());
	

}
function getWardWiseZone(){
	 
	var locId = $("#wardZone").val();
	var requestUrl = "MeterReading.html?getSupplyZoneByWard";
	var requestData = {
		"id" : locId
	};
	var ajaxResponse = __doAjaxRequest(requestUrl, 'post', requestData, false,'json');
	$('#wateSupplyZone').html('');
	 $('#wateSupplyZone').append($("<option></option>").attr("value",0).attr("code",0).text("select"));
	 $.each(ajaxResponse, function(index, value) {
	$('#wateSupplyZone').append($("<option></option>").attr("value",value.lookUpCode).attr("code",value.lookUpCode).text(value.lookUpCode));
	});
	$('#wateSupplyZone').trigger('chosen:updated');	
	 
}

function getzoneWiseBinder(){
	 
	var zoneId = $("#wateSupplyZone").val();
	var requestUrl = "MeterReading.html?getZoneWiseBinder";
	var requestData = {
		"id" : zoneId
	};
	var ajaxResponse = __doAjaxRequest(requestUrl, 'post', requestData, false,'json');
	$('#binder').html('');
	 $('#binder').append($("<option></option>").attr("value",0).attr("code",0).text("select"));
	 $.each(ajaxResponse, function(index, value) {
	$('#binder').append($("<option></option>").attr("value",value.lookUpId).attr("code",value.lookUpId).text(value.lookUpId));
	});
	$('#binder').trigger('chosen:updated');	
	 
}
 

/*
function getFreqTypeData(){
	
	var freqency = $("#freqType" + " option:selected").attr("value");
	if(freqency !=undefined){
	var data = {"freqency" : freqency};
	var URL = 'MeterReading.html?getFreqTypeDetails';
	var returnData = __doAjaxRequest(URL, 'POST', data, false);
	$("#freqency").html(returnData);
	$("#freqency").show();	
	}
	else{
		$("#freqency").html("");
	}
}
*/


function getCcn(){ 
	
	var ward = $("#wardZone").val();
	var suppZone = $("#wateSupplyZone").val();
	var binder = $("#binder").val();
	var finYear = $("#finYear").val();
	var cycle = $("#cycleType").val();
	 
	
	var requestUrl = "EditMeterReading.html?getCcnDetails";
	 
	//var requestData = __serializeForm("#meterReadingForm");
	var requestData = $.param($('#meterReadingForm').serializeArray())
	 
	var ajaxResponse = __doAjaxRequest(requestUrl, 'POST', requestData, false, 'html');
	
	if(ajaxResponse)
	{
		var divName = '#validationDiv';
		$(divName).removeClass('ajaxloader');
		$(divName).html(ajaxResponse);
		//getFreqTypeData();
	}
	  
}

function resetEditMeterData(element){
	$("#meterReadingForm").submit();
}

function clearCcnDiv(){

	var requestUrl = "EditMeterReading.html?clearCcnDiv";
	 
	//var requestData = __serializeForm("#meterReadingForm");
	var requestData = $.param($('#meterReadingForm').serializeArray())
	 
	var ajaxResponse = __doAjaxRequest(requestUrl, 'POST', requestData, false, 'html');
	
	if(ajaxResponse)
	{
		var divName = '#validationDiv';
		$(divName).removeClass('ajaxloader');
		$(divName).html(ajaxResponse);
		//getFreqTypeData();
	}
}

function openMeterReadingEditForm(){
	var requestUrl = "EditMeterReading.html";
	 
	var requestData = $.param($('#meterReadingForm').serializeArray())
	 
	var ajaxResponse = __doAjaxRequest(requestUrl, 'POST', requestData, false, 'html');
	
	if(ajaxResponse)
	{
		var divName = '.content-page';
		$(divName).removeClass('ajaxloader');
		$(divName).html(ajaxResponse);
	}
}
$(function(){
	$('#ccnNumber').on('change', function() {
	var id=$("#ccnNumber option:selected").attr('id');
	$('#billIdNo').val(id);
});
});

$(function() {
    $("#mtrStatus0").change(function(){
        var meterStatus = $('option:selected', this).attr('code');
        if(meterStatus == 'MOK' || meterStatus == 'MOT'){
			$("#c01Flag").prop("checked",false);	
			$("#c01Flag").attr("disabled", true);
		}	else{
			$("#c01Flag").attr("disabled", false);
		}
        
    });
});