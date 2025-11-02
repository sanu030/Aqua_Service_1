$(document).ready(function(e){
	 
	var arrDisableDates={};
	var d=new Date();
	var month=d.getMonth()+1;
	var year = d.getFullYear();
	arrDisableDates[new Date(15+'/'+month+'/'+year)] = new Date(15+'/'+month+'/'+year);
	
	var flatsFlag =$("#noOfFlatesFlag").val();
	
	 if(flatsFlag==='Y'){
		 $("#selectHideShow").hide();
	 }
	 if(flatsFlag==='N'){
		 $("#selectHideShow").show();
	 }
	
	 
	if($('#single').is(':checked')){
		
		$('#connNumber').show();
		$('#multiSearch').hide();
	}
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
	
	$("#single").click(function() {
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
	});
	
	$("#proceed").hide();
	$("#saveFAmily").hide();
	
	$("#mtrStatus0").change(function() {
		var element = $(this);
		var meterStatus = $('option:selected', this).prop('text');
		if (meterStatus == 'EXM' ||meterStatus == 'MMR' ||meterStatus == 'RVS' ||meterStatus == 'TPR'
			||meterStatus == 'MOK' ||meterStatus == 'MOT' ||meterStatus == 'COF' || meterStatus == 'NOM' || meterStatus == 'MLS') {
			$("#c01Flag").prop("checked", false);
			$("#c01Flag").attr("disabled", true);
			$("#c01Flag").val("N");
		} else {
			$("#c01Flag").attr("disabled", false);
			$("#c01Flag").val("");
		}

	});
	var meterStat= $('option:selected', '#mtrStatus0').prop('text');
	if(meterStat == 'EXM' || 
			meterStat == 'MMR' ||
			meterStat == 'RVS' ||
			meterStat == 'TPR' ||
			meterStat == 'MOK' ||
			meterStat == 'MOT' ||
			meterStat == 'COF' ||
			meterStat == 'NOM' || meterStat == 'MLS'){
		$("#c01Flag").prop("checked", false);	
		$("#c01Flag").attr("disabled", true);
		$("#c01Flag").val("N");
	}


		$("#mtrStatus").change(function() {
			var element = $(this);
			var meterStatus = $('option:selected', this).prop('text');
			if (meterStatus == 'EXM' ||meterStatus == 'MMR' ||meterStatus == 'RVS' ||meterStatus == 'TPR'
				||meterStatus == 'MOK' ||meterStatus == 'MOT' ||meterStatus == 'COF' || meterStatus == 'NOM'|| meterStatus == 'MLS') {
				$("#c01Flag").prop("checked", false);
				$("#c01Flag").attr("disabled", true);
				$("#c01Flag").val("N");
			} else {
				$("#c01Flag").attr("disabled", false);
				$("#c01Flag").val("");
			}

		});
});

$( "#myselect option:selected" ).text();

/*var minYear= $("#prevDate").val();

$("#mrdDate").datepicker({
	dateFormat: 'dd/mm/yy',	
	changeMonth: true,
	changeYear: true,
	minDate: minYear,
	maxDate: '-0d',
	yearRange: "-100:-0",
});
*/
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
 
function serachWaterData(obj)
{	
	//$( "#sdiv").show();
	document.getElementById("searchBtn").disabled = true;
	$("#validationerrordiv").empty();
	$("#validationerror_errorslist").empty();
	var Csccn= $( "#ccnNumber option:selected" ).text();
	/*var selectedCcn =$("#ccnNumber").val();
	var theForm	=	'#ccnResultSearch';
	var csCcn= $( "#ccnNumber option:selected" ).text();
	var requestData = {
			"Csccn":csCcn,
			"selectedCcn":selectedCcn
	};
	var returnData =__doAjaxRequest('MeterReading.html?searchWaterRecords','POST',requestData, false,'html');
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
	
	}*/
	 
	
	var formName	=	findClosestElementId(obj,'form');
	
	var theForm	=	'#'+formName;
	
	var url		=	'MeterReading.html?searchWaterRecords&Csccn='+Csccn;
		
	$(theForm).attr('action',url);
	
	$(theForm).submit();
	//$( "#sdiv").show();
	//$( "#sdiv").css('display', '');
	document.getElementById("searchBtn").disabled = false;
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
	var returnData =__doAjaxRequest('MeterReading.html?viewDetails','POST',requestData, false,'html');
	openPopupWithResponse(returnData);
}

//Function added for Mobile Meter Reading E#83721
function viewImage()
{
	var requestData = {};
	var returnData =__doAjaxRequest('MeterReading.html?viewImage','POST',requestData, false,'html');
	openPopupWithResponse(returnData);
}

function confirmToProceed(element){ 
	  
	  $("#validationerrordiv").empty();
	  	var theForm	=	'#ccnResultSearch';
		var requestData = {};
		requestData = __serializeForm(theForm);
		var returnData =__doAjaxRequest('MeterReading.html?proceed','POST',requestData, false,'html');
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
	 
}
 function saveData(element)
{
	 var idsubmit='readingSave';
	 var negCsmp=$('#negativeConsumption').val();
	 if(negCsmp==='Y'){
		 saveAlertMOK(idsubmit);
	 }
	 else{
		 saveMeterReadingDAta(idsubmit);
	 }
	return result;
} 

 function closeWindow(){
 		$('.child-popup-dialog').hide();
 		disposeModalBox();
 		$.fancybox.close();
 	
 }
 
 function saveAlertMOK(idsubmit){
	 var	errMsgDiv		=	'.msg-dialog-box';
		var message='';
		var cls = 'Yes';
		var cls1 = 'No';
		message	+='<h4 class=\"text-center text-blue-2 padding-10\">Calculated consumption is -ve.Do you want to save</h4>';
		 message	+='<div class=\'text-center padding-bottom-10\'>'+	
		'<input type=\'button\' value=\''+cls+'\'  id=\'btnNo\' class=\'btn btn-blue-2 \'    '+ 
		' onclick="saveMeterReadingDAta(\''+idsubmit+'\')"/>'+
		' <input type=\'button\' value=\''+cls1+'\'  id=\'btnNo\' class=\'btn btn-blue-2 \'    '+ 
		' onclick="closeWindow()"/>'+ 
		'</div>';

		$(errMsgDiv).addClass('ok-msg').removeClass('warn-msg'); 
		$(errMsgDiv).html(message);
		$(errMsgDiv).show();
		$('#btnNo').focus();
		showModalBoxWithoutClose(errMsgDiv);
 }

 
 function saveMeterReadingDAta(id){
	 
	var element= document.getElementById(id);

	 var flag=$('#flag').val();
	 var result;
	 if(flag=="true"){
		 result= saveOrUpdateForm(element,"Meter reading done successfully!", 'EditMeterReading.html?MeterReadingHome' ,'saveform');
	 }else{
	 	result= saveOrUpdateForm(element,"Meter reading done successfully!", 'MeterReading.html?MeterReadingHome' ,'saveform');
	 }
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
		var returnData =__doAjaxRequest('MeterReading.html?assignBillCycle','post',formData,false);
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
	
	var requestUrl = "MeterReading.html?getIndividualCcnDetails";
	 
	//var requestData = __serializeForm("#meterReadingForm");
	var requestData = $.param($('#meterReadingForm').serializeArray())
	 
	var ajaxResponse = __doAjaxRequest(requestUrl, 'POST', requestData, false, 'html');
	
	if(ajaxResponse)
	{
		var divName = '#validationDiv';
		$(divName).removeClass('ajaxloader');
		$(divName).html(ajaxResponse);
		getFreqTypeData();
	}
	  
}

function resetMeterData(element){
	$("#meterReadingForm").submit();
}

function clearCcnDiv(){

	var requestUrl = "MeterReading.html?clearCcnDiv";
	 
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

function vieAndProceed(){
	

var csIdn =	$('#hiddenCsidn').val();
	
	$("#errorDiv").html('');
	$("#errorDiv").hide();

	var errMsg = '<ul>';
	var errMsg = '<button type="button" class="close" aria-label="Close" src="css/images/close.png" onclick="closeOutErrBox()"><span aria-hidden="true">&times;</span></button><ul>';
	var requestUrl = "MeterReading.html?proceedFamilyCalculation";
	 var mtrStatus=$("#mtrStatus").val();
		 var reading=$("#mrdMtrread").val();
			 var date=$("#mrdDate").val();
			 var c01Flag=$("#c01Flag").val();
			 
if(mtrStatus==null || mtrStatus==0 || reading==null || reading=='' || date==null || date=='' ){
	errMsg += '<li><i class="fa fa-exclamation-circle"></i>  Please enter all mandatory fields </li>';
	$("#errorDiv").html(errMsg);
	$("#errorDiv").show();
	$("html, body").animate({ scrollTop: 0 }, "slow");
}
			 
else{
	var requestData = {
			"csIdn":csIdn,
			"mtrStatus":mtrStatus,
			"reading":reading,
			"readingDate":date,
			"c01Flag":c01Flag
			};
	var ajaxResponse = __doAjaxRequest(requestUrl, 'POST', requestData, false, 'json');
	if(ajaxResponse){
		var a=true;
	
		$.each(ajaxResponse.error, function(index) {
			a=false;
			errMsg += '<li><i class="fa fa-exclamation-circle"></i> &nbsp;' + ajaxResponse.error[index] + '</li>';
		});
		errMsg += '</ul>';
		if(a){
			$("#cmrNoOfDays").val(ajaxResponse.cmrNoOfDays);
			$("#cmrConsumption").val(ajaxResponse.cmrConsumption);
			$("#cpdGap").val(ajaxResponse.cpdGap);
			$("#waterCharges").val(ajaxResponse.waterCharges);
			$("#gapCode").val(ajaxResponse.prevGap);
			$("#extraConsumption").val(ajaxResponse.extraConsumption);
			$("#billedConsumption").val(ajaxResponse.billedConsumption);
			$("#negativeConsumption").val(ajaxResponse.negativeCsmpFlag);
			
			$("#saveFAmily").show();
		}else{
			$("#errorDiv").html(errMsg);
			$("#errorDiv").show();
			$("html, body").animate({ scrollTop: 0 }, "slow");
			}
	}
}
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
 
 

/*$('#meterRdgdDate').change(function(){
     
	
});
 */
function findPreviousReading(obj){
		
		var formName	=	findClosestElementId(obj,'form');
		
		var theForm	=	'#'+formName;
		
		var url		=	'MeterReading.html?findPreviousReading';
			
		$(theForm).attr('action',url);
		
		$(theForm).submit();
 
}

function clerDateOnBiderChange(){
	
	var requestData = { 
		};
	var ajaxResponse = __doAjaxRequest( "MeterReading.html?clearReadingDate", 'post', requestData, false,'json');
}



function setFlagForC01Check(id) {  //Function added for family connection to get the dynamic C01 value from UI
	var c01CheckId = id;
	var isChecked = $("#" + c01CheckId).is(":checked");
	if (isChecked) {
		$("#" + c01CheckId).val("Y");
	} else {
		$("#" + c01CheckId).val("N");
	}
}
