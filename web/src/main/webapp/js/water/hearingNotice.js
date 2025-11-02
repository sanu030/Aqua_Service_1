$(document).ready(function(e) {
	
	$(function() {
		$('.datetimepicker3').timepicker();
	});

	if ($("#hideorshowflag").val() == "Y") {
		$("#selectPlHide,#getLicense").hide();

	} else if ($("#hideorshowflag").val() == "N") {
		$("#selectPlHide").show();
		$("#getLicense").show();
	}
	
	

		prepareTags();
		$("#allNoticesReportId").dataTable({
			"oLanguage" : {
				"sSearch" : ""
			},
			
			"aLengthMenu" : [ [ 5, 10, 15, -1 ], [ 5, 10, 15, "All" ] ],
			"iDisplayLength" : 5,
			"bInfo" : true,
			"lengthChange" : true,
			"aaSorting" : [],
		});

	



/*
	$('#csFromdt').datetimepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		changeYear : true,
		maxDate: "now" 

	});

	$("#csFromdt").keyup(function(e) {

		if (e.keyCode != 8) {
			if ($(this).val().length == 2) {
				$(this).val($(this).val() + "/");
			} else if ($(this).val().length == 5) {
				$(this).val($(this).val() + "/");
			}
		}
	});*/

	

	$('#csFromdt').datepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		changeYear : true
	});

	$("#csFromdt").keyup(function(e) {

		if (e.keyCode != 8) {
			if ($(this).val().length == 2) {
				$(this).val($(this).val() + "/");
			} else if ($(this).val().length == 5) {
				$(this).val($(this).val() + "/");
			}
		}
	});
	
	

	$('#csFromdt1').datepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		changeYear : true
	});

	$("#csFromdt1").keyup(function(e) {

		if (e.keyCode != 8) {
			if ($(this).val().length == 2) {
				$(this).val($(this).val() + "/");
			} else if ($(this).val().length == 5) {
				$(this).val($(this).val() + "/");
			}
		}
	});
	
	
	

	$('#csFromdt2').datepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		changeYear : true
	});

	$("#csFromdt2").keyup(function(e) {

		if (e.keyCode != 8) {
			if ($(this).val().length == 2) {
				$(this).val($(this).val() + "/");
			} else if ($(this).val().length == 5) {
				$(this).val($(this).val() + "/");
			}
		}
	});
	
	

	$('#csFromdt3').datepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		changeYear : true
	});

	$("#csFromdt3").keyup(function(e) {

		if (e.keyCode != 8) {
			if ($(this).val().length == 2) {
				$(this).val($(this).val() + "/");
			} else if ($(this).val().length == 5) {
				$(this).val($(this).val() + "/");
			}
		}
	});
	
	

	$('#csFromdt4').datepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		changeYear : true
	});

	$("#csFromdt4").keyup(function(e) {

		if (e.keyCode != 8) {
			if ($(this).val().length == 2) {
				$(this).val($(this).val() + "/");
			} else if ($(this).val().length == 5) {
				$(this).val($(this).val() + "/");
			}
		}
	});
	
	$('#csFromdt5').datepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		changeYear : true
	});

	$("#csFromdt5").keyup(function(e) {

		if (e.keyCode != 8) {
			if ($(this).val().length == 2) {
				$(this).val($(this).val() + "/");
			} else if ($(this).val().length == 5) {
				$(this).val($(this).val() + "/");
			}
		}
	});
	
	
	

	
	/*$('#csFromdt1').datetimepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		changeYear : true,
		maxDate: "now"
	});

	$("#csFromdt1").keyup(function(e) {
		if (e.keyCode != 8) {
			if ($(this).val().length == 2) {
				$(this).val($(this).val() + "/");
			} else if ($(this).val().length == 5) {
				$(this).val($(this).val() + "/");
			}
		}
	});
	
	
	
	
	$('#csFromdt2').datetimepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		changeYear : true,
		maxDate: "now"
	});

	$("#csFromdt2").keyup(function(e) {
		if (e.keyCode != 8) {
			if ($(this).val().length == 2) {
				$(this).val($(this).val() + "/");
			} else if ($(this).val().length == 5) {
				$(this).val($(this).val() + "/");
			}
		}
	});
	
	
	$('#csFromdt3').datetimepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		changeYear : true,
		maxDate: "now"
	});

	$("#csFromdt3").keyup(function(e) {
		if (e.keyCode != 8) {
			if ($(this).val().length == 2) {
				$(this).val($(this).val() + "/");
			} else if ($(this).val().length == 5) {
				$(this).val($(this).val() + "/");
			}
		}
	});
	
	
	$('#csFromdt4').datetimepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		changeYear : true,
		maxDate: "now"
	});

	$("#csFromdt4").keyup(function(e) {
		if (e.keyCode != 8) {
			if ($(this).val().length == 2) {
				$(this).val($(this).val() + "/");
			} else if ($(this).val().length == 5) {
				$(this).val($(this).val() + "/");
			}
		}
	});*/
	
	/*$('#csFromdt5').datetimepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		changeYear : true,
		maxDate: "now"
	});

	$("#csFromdt5").keyup(function(e) {
		if (e.keyCode != 8) {
			if ($(this).val().length == 2) {
				$(this).val($(this).val() + "/");
			} else if ($(this).val().length == 5) {
				$(this).val($(this).val() + "/");
			}
		}
	});*/
	
	

	

});


function searchHearingNoticeData(obj) {
	
	debugger ;
	
	var formName = findClosestElementId(obj, 'form');

	var theForm = '#' + formName;

	var url = 'HearingNotice.html?getApplicantDetails';

	$(theForm).attr('action', url);

	$(theForm).submit();

}


function searchNotiesConnectionData(obj) {
	var errorList = [];
	
	var report_type=$("#reportType").val();
	
	var cs_Ccn=$("#csCcn").val();
	
	var isNewAdd=$("#isNewAdd").val();
	
	
	if(isNewAdd != 'A') {
		errorList.push(getLocalMessage("Noties.Designation.validation"));
	}
	
	 if(cs_Ccn == "" || cs_Ccn==null || cs_Ccn==0) {
			errorList.push(getLocalMessage("Water.validation.CcnNO"));
		}
	
    if(report_type == "" || report_type==null || report_type==0) {
		errorList.push(getLocalMessage("Water.validation.report_type"));
	}
	
    
    if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		$("#errorDiv").hide();
		
	
		
	if(report_type=="DisconnectionNotice"){
		searchDisconnectionNoticeForm(obj);
	}else{
		
	var formName = findClosestElementId(obj, 'form');
	var theForm = '#' + formName;
	var request = __serializeForm(theForm);
	if(report_type=="MeterForReading"){
	var url = 'Notices.html?getNotiesForm';
	}else if(report_type=="MeterStopSlum"){
		var url = 'Notices.html?getMeterStopSlumForm';
	}else if(report_type=="MeterStopSlum40above"){
		var url = 'Notices.html?getMeterStopNotice40Form';
	}else if(report_type=="NoticeForAdditionalConsumption"){
		var url = 'Notices.html?getNoticeForAdditionalConsumption';
	}else if(report_type=="ChangeInOwnerShip"){
		var url = 'Notices.html?getChangeInOwnerShip';
	}else if(report_type=="LetterAfterRestorationSanction"){
		var url = 'Notices.html?getLetterAfterRestorationSanction';
	}else if(report_type=="NoDuesCertificateOfWaterChargesBills"){
		var url = 'Notices.html?getNoDuesCertificateOfWaterChargesBills';
	}else if(report_type=="NoticeFor3.1D"){
		var url = 'Notices.html?getNonWorkingMeterNatForm';
	}else if(report_type=="NoticeForEXM"){
		var url = 'Notices.html?getNoticeForThreeOneDeeExmForm';
	}
	
	  var returnData = __doAjaxRequest(url, 'POST', request, false);
      $(formDivName).html(returnData);
 
      // reOrderTableIdSequencePlumber();
       $('#povertyLineId').val(isBPL); 
	
	
	
	}
	}
}

function searchAllNotiesData() {
	var errorList = [];
	
	var report_type=$("#reportType").val();
	var csCcn=$("#csCcn").val();
	var isNewAdd=$("#isNewAdd").val();
	
	/* if(isNewAdd != 'A') {
			errorList.push(getLocalMessage("Noties.Designation.validation"));
		}*/
	
	if(csCcn == "" || csCcn==null || csCcn==0) {
			errorList.push(getLocalMessage("Water.validation.CcnNO"));
		}
	
    if(report_type == "" || report_type==null || report_type==0) {
		errorList.push(getLocalMessage("Water.validation.report_type"));
	}
	
    
      if(report_type=="MeterForReading"){
    	var reportType='NATE';
    	}else if(report_type=="MeterStopSlum"){
    		var reportType='MSS';
    	}else if(report_type=="MeterStopSlum40above"){
    		var reportType='MSSF';
    	}else if(report_type=="NoticeForAdditionalConsumption"){
    		var reportType='NAC';
    	}else if(report_type=="ChangeInOwnerShip"){
    		var reportType='CIO';
    	}else if(report_type=="LetterAfterRestorationSanction"){
    		var reportType='LRS';
    	}else if(report_type=="NoDuesCertificateOfWaterChargesBills"){
    		var reportType='NCW';
    	}else if(report_type=='NoticeFor3.1D'){
    		var reportType='NATM';
    	}else if(report_type=="NoticeForEXM"){
    		var reportType='NTD';
    	}else if(report_type=="All"){
    		var reportType='All';
    	}
    
    if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		$("#errorDiv").hide();
		
	var requestUrl = "Notices.html?getAllNoticesData";
   	var requestData = {
   		"ccnNo" : csCcn,
   		"reportType" : reportType
   		
   	};
   	var divName = '.content-page';
   	var ajaxResponse = __doAjaxRequest(requestUrl, 'post', requestData, false,'json');
   	var table = $('#allNoticesReportId').DataTable();
   	table.rows().remove().draw();
   	$(".warning-div").hide();
   	

   	var result = [];
   	$.each(ajaxResponse, function(index) {
   		
   		var obj = ajaxResponse[index];
   		var noticeNo = obj.noticeNo;
   	
   		var date = new Date(obj.createdDate);
   	
   		var issueDate = date.toLocaleDateString('es-CL', {
   			  day: 'numeric', month: 'numeric', year: 'numeric'
   			}).replace(/ /g, '-');
   			
   	
   		let csName = obj.csName;
   		let mmMtrNo = obj.mmMtrNo;
   		let reminderLetter1 = obj.reminderLetter1;
   		let noticeFlag=obj.flag;
   		
   		var noticeFlagDesc ='';
   		
   	    if(noticeFlag=="NATE"){
     	     noticeFlagDesc='Notice to consumer to make available the Meter for reading - NAT/NAP(Marathi)';
     	}else if(noticeFlag=="MSS"){
     	     noticeFlagDesc='Notice for removing old & fixing new meter due to meter stop -Meter size 15 - 25 mm';
     	}else if(noticeFlag=="MSSF"){
     		 noticeFlagDesc='Notice for removing old & fixing new meter due to meter stop - Meter size 40 & above';
     	}else if(noticeFlag=="NAC"){
     		 noticeFlagDesc='Notice for 25% additional consumption.';
     	}else if(noticeFlag=="CIO"){
     		 noticeFlagDesc='Change In Ownership';
     	}else if(noticeFlag=="LRS"){
     		 noticeFlagDesc='Letter For Restoration Sanction';
     	}else if(noticeFlag=="NCW"){
     		 noticeFlagDesc='No Dues Certificate Of Water Charges Bills';
     	}else if(noticeFlag=='NATM'){
     		noticeFlagDesc='Notice to consumer to make available the Meter for reading - NAT/NAP(English)';
     	}else if(noticeFlag=="NTD"){
     		 noticeFlagDesc='Notice For 3.1D (EXM.MMR,RVS,TPR)';
     	}
     	
   		
   		
   		if(reminderLetter1==null){
   			reminderLetter1="";
   		}
   		
   		let functionName = obj.functionName;
   		
   		if(isNewAdd =='A'){
   		
   			result.push([ '<div align="center">' + noticeFlagDesc + '</div>',
   				    '<div align="center">' + noticeNo + '</div>',
					'<div align="center">' + csName + '</div>',
					'<div align="center">' + issueDate + '</div>',
					'<div align="center">' + mmMtrNo + '</div>',
					'<div align="center">' + reminderLetter1 + '</div>',
					'<div align="center"><a title="View" class="btn btn-success btn-sm" data-original-title="View" '+
					'onclick="viewAllNoticesDataBynoticeNo(\''+noticeNo+'\')"><i class="fa fa-eye"></i></a></div>',
					'<div align="center"><a title="Reminder" class="btn btn-success btn-sm" data-original-title="Reminder" '+
					'onclick="editAllNoticesDataBynoticeNo(\''+noticeNo+'\')"><i class="fa fa-bell-o"></i></a></div>',]);
   		}else{
   		
   			result.push([ '<div align="center">' + noticeFlagDesc + '</div>',
   				'<div align="center">' + noticeNo + '</div>',
				'<div align="center">' + csName + '</div>',
				'<div align="center">' + issueDate + '</div>',
				'<div align="center">' + mmMtrNo + '</div>',
				'<div align="center">' + reminderLetter1 + '</div>',
				'<div align="center"><a title="View" class="btn btn-success btn-sm" data-original-title="View" '+
				'onclick="viewAllNoticesDataBynoticeNo(\''+noticeNo+'\')"><i class="fa fa-eye"></i></a></div>',
				'<div align="center">' + "" + '</div>',]);
   		 
   		}       
   	
   	});
   	table.rows.add(result);
   	table.draw();
   
	
	
	}
}

function searchDisconnectionNoticeForm(obj) {
	
	var errorList = [];
	var connectionNo=$("#csCcn").val();
	
	
	if (connectionNo == null || connectionNo == "0" || connectionNo == "") {
		errorList.push(getLocalMessage("Please Enter Connection No."));
	}
	
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		var connectionNo=$("#csCcn").val();
		var URL = 'Notices.html?validateConnection';
		var requestData = {
			'ccn' : connectionNo
		}
		var ajaxResponse = __doAjaxRequest(URL, 'POST', requestData, false, 'json');
		if(ajaxResponse==false){
			errorList.push(getLocalMessage("water.validation.ccn"));
			$("#errorDiv").show();
			displayErrorsOnPage(errorList);
		}else{
			window.open("Notices.html?getDisconnectionNotice&connectionNo=" + connectionNo  , "_blank");
		}
	}
}

/*function searchNotiesConnectionData(obj) {

    var conNumber = $("#csCcn").val();
	var reportType= $("#reportType").val(); 
	var conNo = conNumber.trim();
	var URL = 'HelpDesk.html?getNotiesForm';
	var requestData = {
		'conNo' : conNo,
		'reportType':reportType
	}
	var divName = '.content-page';
	var ajaxResponse = doAjaxLoading(URL, requestData, 'html', divName);
	$(divName).removeClass('ajaxloader');
	$(divName).html(ajaxResponse);
	
}
*/

function editAllNoticesDataBynoticeNo(noticeNo) {
	
	var errorList = [];
    var report_type=$("#reportType").val();
	
	var cs_Ccn=$("#csCcn").val();
	var isNewAdd=$("#isNewAdd").val();
	
	 if(isNewAdd != 'A') {
			errorList.push(getLocalMessage("Noties.Designation.validation"));
		}
	
	var saveFlag='V';
	var reminderFlag='R';
	
	
	
	var URL = 'Notices.html?viewAllNoticesDetails';
	var requestData = {
		'noticeNo' : noticeNo,
		'saveFlag' : saveFlag,   
		'reminderFlag' : reminderFlag 
		
	}
	var divName = '.content-page';
	var ajaxResponse = doAjaxLoading(URL, requestData, 'html', divName);
	$(divName).removeClass('ajaxloader');
	$(divName).html(ajaxResponse);
	 prepareTags();
}

function viewAllNoticesDataBynoticeNo(noticeNo) {
	
	var report_type=$("#reportType").val();
	
	var cs_Ccn=$("#csCcn").val();
	var saveFlag='V';
	var reminderFlag='Y';
	
	
	var URL = 'Notices.html?viewAllNoticesDetails';
	var requestData = {
		'noticeNo' : noticeNo,
		'saveFlag' : saveFlag,
		'reminderFlag' : reminderFlag 
		
		
	}
	var divName = '.content-page';
	var ajaxResponse = doAjaxLoading(URL, requestData, 'html', divName);
	$(divName).removeClass('ajaxloader');
	$(divName).html(ajaxResponse);
	 prepareTags();
	

	
}



function printHearingNotice(obj) {
	debugger ;
	
/*	var URL = 'HearingNotice.html?printHearingNotice';
	var divName = '.content-page';
	var ajaxResponse = doAjaxLoading(URL, null, 'html', divName);
	$(divName).removeClass('ajaxloader');
	$(divName).html(ajaxResponse);*/
	
	

	var formName = findClosestElementId(obj, 'form');
	var theForm = '#' + formName;
	var request = __serializeForm(theForm);
	var url = 'HearingNotice.html?printHearingNotice';
	var returnData = __doAjaxRequest(url, 'POST', request, false);
	$(formDivName).html(returnData);
	/*var divName = '.content-page';
	

	var ajaxResponse = doAjaxLoading(HearingNotice.html + '?' + printHearingNotice,[], 'html', divName);
	$(divName).removeClass('ajaxloader');
	$(divName).html(ajaxResponse);
	prepareTags();*/

	/*var formName = findClosestElementId(obj, 'form');
	var theForm = '#' + formName;
	var request = __serializeForm(theForm);
	var url = 'HearingNotice.html?printHearingNotice';
	var returnData = __doAjaxRequest(url, 'POST', request, false);
	    $(formDivName).html(returnData);*/
	
		return window.open("HearingNotice.html?printHearingNotice=" , "_blank");
		
	}

function printMeterStopSlumForm(obj){
	
	var errorList = [];
	
	var meterDate=$("#csFromdt3").val();
	var csCcn=$("#ccNo1").val();
	
	var reminderFlag=$("#reminderFlag").val();
	var reminderBlockFlag=$("#reminderBlockFlag").val();

	if($("#reminder1").val() !== undefined){
		var reminderNo1=$("#reminder1").val();
		}else{
			var reminderNo1="";
		}
		var reminderNo2="";
		var reminderNo3="";
		
		if(reminderBlockFlag =='Y'){
			errorList.push(getLocalMessage("Noties.Checkbox.Reminder.Block.Valid.Msg"))
		}
		if(reminderFlag !='N'){
		if (!($('#condNo10').is(':checked'))) 
		{
			errorList.push(getLocalMessage("Noties.Checkbox.Reminder.Valid.Msg"));
		}
		}
	
	 if (meterDate == 0) {
	  		errorList.push(getLocalMessage("Water.Noties.Validation.Date"));
	  	  }
	
	 
	 
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	}else{
		    $("#errorDiv").hide();
		   /* document.getElementById("search").disabled = false;*/
			var requestData ="&csCcn="+csCcn+"&meterDate="+meterDate+"&reminderNo1="+reminderNo1+"&reminderNo2="+reminderNo2+"&reminderNo3="+reminderNo3;
			var URL = 'Notices.html?getMeterStopSlumPrintData';
	        var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
	        
			
			var curOpenWindow = window.open(returnData,'_blank');
			var timer = setInterval(function() {
				if(curOpenWindow.closed) {
					clearInterval(timer);
					/*document.getElementById("search").disabled = false; //Enable button on close window Aqua Slowness
*/				//alert('closed');
				}
			}, 1000);
			
			
		
	}		
	
	
	
}

function printMeterNoties40Form(obj){
	
	var errorList = [];
	
	var meterDate=$("#csFromdt3").val();
	var csCcn=$("#ccNo1").val();
	var amount=$("#amount").val();
	
	var reminderFlag=$("#reminderFlag").val();
	var reminderBlockFlag=$("#reminderBlockFlag").val();

	if($("#reminder1").val() !== undefined){
		var reminderNo1=$("#reminder1").val();
		}else{
			var reminderNo1="";
		}
		var reminderNo2="";
		var reminderNo3="";
		
		if(reminderBlockFlag =='Y'){
			errorList.push(getLocalMessage("Noties.Checkbox.Reminder.Block.Valid.Msg"))
		}
		if(reminderFlag !='N'){
		if (!($('#condNo10').is(':checked'))) 
		{
			errorList.push(getLocalMessage("Noties.Checkbox.Reminder.Valid.Msg"));
		}
		}
	
	 if (meterDate == 0) {
	  		errorList.push(getLocalMessage("Water.Noties.Validation.Date"));
	  	  }
	 if (amount == "" || amount == null) {
	  		errorList.push(getLocalMessage("Water.Noties.Restoration.Validation"));
	  	  }
	
	 
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} 
	else 
	{
		    $("#errorDiv").hide();
			var requestData ="&csCcn="+csCcn+"&meterDate="+meterDate+"&amount="+amount+"&reminderNo1="+reminderNo1+"&reminderNo2="+reminderNo2+"&reminderNo3="+reminderNo3;
			var URL = 'Notices.html?getMeterStop40PrintData';
	        var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
	        
			/*document.getElementById("search").disabled = true; //Disable button on popup window Aqua Slowness
*/			var curOpenWindow = window.open(returnData,'_blank');
			var timer = setInterval(function() {
				if(curOpenWindow.closed) {
					clearInterval(timer);
					/*document.getElementById("search").disabled = false; //Enable button on close window Aqua Slowness
*/					//alert('closed');
				}
			}, 1000);
		
	}		
	
	
	
}


function printAdditionalConsumption(obj){
	
	var errorList = [];
	
	
	var csCcn=$("#ccNo1").val();
	var meterCondition=$("#meterCondition").val();
	
	var reminderFlag=$("#reminderFlag").val();
	var reminderBlockFlag=$("#reminderBlockFlag").val();

	if($("#reminder1").val() !== undefined){
		var reminderNo1=$("#reminder1").val();
		}else{
			var reminderNo1="";
		}
		var reminderNo2="";
		var reminderNo3="";
		
		if(reminderBlockFlag =='Y'){
			errorList.push(getLocalMessage("Noties.Checkbox.Reminder.Block.Valid.Msg"))
		}
		if(reminderFlag !='N'){
		if (!($('#condNo10').is(':checked'))) 
		{
			errorList.push(getLocalMessage("Noties.Checkbox.Reminder.Valid.Msg"));
		}
		}
	
	
	if (meterCondition == "" || meterCondition == null || meterCondition ==0) {
  		errorList.push(getLocalMessage("Water.Noties.Existing.Condition"));
  	  }
	
	
	
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} 
	else 
	{
		    $("#errorDiv").hide();
			var requestData ="&csCcn="+csCcn+"&meterCondition="+meterCondition+"&reminderNo1="+reminderNo1+"&reminderNo2="+reminderNo2+"&reminderNo3="+reminderNo3;
			var URL = 'Notices.html?getAdditionalConsumptionPrintData';
	        var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
	        
			/*document.getElementById("search").disabled = true; //Disable button on popup window Aqua Slowness
*/			var curOpenWindow = window.open(returnData,'_blank');
			var timer = setInterval(function() {
				if(curOpenWindow.closed) {
					clearInterval(timer);
					/*document.getElementById("search").disabled = false; //Enable button on close window Aqua Slowness
*/					//alert('closed');
				}
			}, 1000);
		
	}		
	
	
	
}



function printNotiesForm(obj){
	
	var errorList = [];
	
	var condNo1=null; var condNo2=null;var condNo3=null;var condNo4=null ;condNo5=null; var condNo6=null;
	
	    if($("#condNo1").is(":checked"))
		    condNo1=$("#condNo1").val();
		if($("#condNo2").is(":checked"))
	        condNo2=$("#condNo2").val();
		if($("#condNo3").is(":checked"))
	        condNo3=$("#condNo3").val();
		if($("#condNo4").is(":checked"))
		    condNo4=$("#condNo4").val();
		if($("#condNo5").is(":checked"))
			condNo5=$("#condNo5").val();
		if($("#condNo6").is(":checked"))
			condNo6=$("#condNo6").val();
	
	var csFromDate=$("#csFromdt4").val();
	var csToDate=$("#csFromdt5").val();
	var csCcn=$("#ccNo1").val();
	var remark=$("#textBox").val();
	var reminderFlag=$("#reminderFlag").val();
	
	if($("#reminder1").val() !== undefined){
	var reminderNo1=$("#reminder1").val();
	}else{
		var reminderNo1="";
	}
	var reminderNo2="";
	var reminderNo3="";
	/*var reminderNo2=$("#reminder2").val();
	var reminderNo3=$("#reminder3").val();*/
	var reminderBlockFlag=$("#reminderBlockFlag").val();
	
	
	if (csFromDate == 0) {
		errorList.push(getLocalMessage("Water.validation.frmDate"));
	}
	if (csToDate == 0) { 
		errorList.push(getLocalMessage("Water.validation.toDate"));
	}
	

	if ((compareDate(csFromDate)) > compareDate(csToDate)) {
		errorList.push(getLocalMessage("Water.validation.Date"));
	}
	if(reminderBlockFlag =='Y'){
		errorList.push(getLocalMessage("Noties.Checkbox.Reminder.Block.Valid.Msg"))
	}
	if(reminderFlag !='N'){
	if (!($('#condNo10').is(':checked'))) 
	{
		errorList.push(getLocalMessage("Noties.Checkbox.Reminder.Valid.Msg"));
	}
	}
	if (!($("#condNo1").is(":checked") || $("#condNo2").is(":checked") || $("#condNo3").is(":checked") || $("#condNo4").is(":checked")  || $("#condNo5").is(":checked") || $("#condNo6").is(":checked"))) 
	{
		errorList.push(getLocalMessage("Noties.Checkbox.Valid.Msg"));
	}
	
	
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} 
	else 
	{
		    $("#errorDiv").hide();
			var requestData ="&csCcn="+csCcn+"&csFromDate="+csFromDate+"&csToDate="+csToDate+"&condNo1="+condNo1+"&condNo2="+condNo2+"&condNo3="+condNo3+"&condNo4="+condNo4+"&condNo5="+condNo5+"&condNo6="+condNo6+"&remark="+remark+"&reminderNo1="+reminderNo1+"&reminderNo2="+reminderNo2+"&reminderNo3="+reminderNo3;
			var URL = 'Notices.html?getNotiesFromPrintData';
	        var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
	        
			/*document.getElementById("search").disabled = true; //Disable button on popup window Aqua Slowness
*/			var curOpenWindow = window.open(returnData,'_blank');
			var timer = setInterval(function() {
				if(curOpenWindow.closed) {
					clearInterval(timer);
				/*	document.getElementById("search").disabled = false; //Enable button on close window Aqua Slowness
*/					//alert('closed');
				}
			}, 1000);
		
	}		
	
	
	
}

function printNotiesForm1(obj){
	
	var errorList = [];
	
	var condNo1=null; var condNo2=null;var condNo3=null;var condNo4=null ;condNo5=null; var condNo6=null;
	
	    if($("#condNo1").is(":checked"))
		    condNo1=$("#condNo1").val();
		if($("#condNo2").is(":checked"))
	        condNo2=$("#condNo2").val();
		if($("#condNo3").is(":checked"))
	        condNo3=$("#condNo3").val();
		if($("#condNo4").is(":checked"))
		    condNo4=$("#condNo4").val();
		if($("#condNo5").is(":checked"))
			condNo5=$("#condNo5").val();
		if($("#condNo6").is(":checked"))
			condNo6=$("#condNo6").val();
	
	var csFromDate=$("#csFromdt4").val();
	var csToDate=$("#csFromdt5").val();
	var csCcn=$("#ccNo1").val();
	var remark=$("#textBox").val();
	
	/*if (csFromDate == 0) {
		errorList.push(getLocalMessage("Water.validation.frmDate"));
	}
	if (csToDate == 0) { 
		errorList.push(getLocalMessage("Water.validation.toDate"));
	}*/
	

	/*if ((compareDate(csFromDate)) > compareDate(csToDate)) {
		errorList.push(getLocalMessage("Water.validation.Date"));
	}*/
	
	/*if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	}*/ 
/*	else */
	
		    $("#errorDiv").hide();
			var requestData ="&csCcn="+csCcn+"&csFromDate="+csFromDate+"&csToDate="+csToDate+"&condNo1="+condNo1+"&condNo2="+condNo2+"&condNo3="+condNo3+"&condNo4="+condNo4+"&condNo5="+condNo5+"&remark="+remark;
			var URL = 'Notices.html?getNotiesFromPrintData1';
	        var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
	        
			/*document.getElementById("search").disabled = true; //Disable button on popup window Aqua Slowness
*/			var curOpenWindow = window.open(returnData,'_blank');
			var timer = setInterval(function() {
				if(curOpenWindow.closed) {
					clearInterval(timer);
				/*	document.getElementById("search").disabled = false; //Enable button on close window Aqua Slowness
*/					//alert('closed');
				}
			}, 1000);
		
			
	
	
	
}


function printChangInOwnershipForm(obj){
	
	var errorList = [];
	
	var date=$("#csFromdt3").val();
	var csCcn=$("#connectionNo").val();
	
	var subject=$("#subject").val();
	var subject2=$("#subject2").val();
	var reName=$("#reName").val();
	var textName1=$("#textName1").val();
	var textName2=$("#textName2").val();
	var textName3=$("#textName3").val();
	var textName4=$("#textName4").val();
	
	var reminderFlag=$("#reminderFlag").val();
	var reminderBlockFlag=$("#reminderBlockFlag").val();

	if($("#reminder1").val() !== undefined){
		var reminderNo1=$("#reminder1").val();
		}else{
			var reminderNo1="";
		}
		var reminderNo2="";
		var reminderNo3="";
		
		if(reminderBlockFlag =='Y'){
			errorList.push(getLocalMessage("Noties.Checkbox.Reminder.Block.Valid.Msg"))
		}
		if(reminderFlag !='N'){
		if (!($('#condNo10').is(':checked'))) 
		{
			errorList.push(getLocalMessage("Noties.Checkbox.Reminder.Valid.Msg"));
		}
		}
	
	 if (date == 0) {
	  		errorList.push(getLocalMessage("Water.Noties.Validation.Date"));
	  	  }
	
	 if (subject == 0 || subject==null || subject=="") {
	  		errorList.push(getLocalMessage("Water.Noties.Subject.Validation"));
	  	  }
	 if (subject2 == 0 || subject2==null || subject2=="") {
	  		errorList.push(getLocalMessage("Water.Noties.reference.Validation"));
	  	  }
	 
	 if (reName == 0 || reName==null || reName=="") {
	  		errorList.push(getLocalMessage("Water.Noties.Rename.Validation"));
	  	  }
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	}else{
		    $("#errorDiv").hide();
		   /* document.getElementById("search").disabled = false;*/
		    
			var requestData ="&csCcn="+csCcn+"&subject="+subject+"&subject2="+subject2+"&date="+date+"&reName="+reName+"&textName1="+textName1+"&textName2="+textName2+"&textName3="+textName3+"&textName4="+textName4+"&reminderNo1="+reminderNo1+"&reminderNo2="+reminderNo2+"&reminderNo3="+reminderNo3;
			var URL = 'Notices.html?getChangeInOwnerShipPrintData';
	        var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
	        
			
			var curOpenWindow = window.open(returnData,'_blank');
			var timer = setInterval(function() {
				if(curOpenWindow.closed) {
					clearInterval(timer);
					/*document.getElementById("search").disabled = false; //Enable button on close window Aqua Slowness
*/				//alert('closed');
				}
			}, 1000);
			
			
		
	}		
	
	
	
}
function printLetterAfterRestorationForm(obj){
	
	var errorList = [];
	
	var csCcn=$("#connectionNo").val();
	var date1=$("#csFromdt3").val();
	var date2=$("#csFromdt4").val();

	var textName1=$("#textName1").val();
	var textName2=$("#textName2").val();
	var textName3=$("#textName3").val();
	var textName4=$("#textName4").val();
	var textName5=$("#textName5").val();
	
	var reminderFlag=$("#reminderFlag").val();
	var reminderBlockFlag=$("#reminderBlockFlag").val();

	if($("#reminder1").val() !== undefined){
		var reminderNo1=$("#reminder1").val();
		}else{
			var reminderNo1="";
		}
		var reminderNo2="";
		var reminderNo3="";
		
		if(reminderBlockFlag =='Y'){
			errorList.push(getLocalMessage("Noties.Checkbox.Reminder.Block.Valid.Msg"))
		}
		if(reminderFlag !='N'){
		if (!($('#condNo10').is(':checked'))) 
		{
			errorList.push(getLocalMessage("Noties.Checkbox.Reminder.Valid.Msg"));
		}
		}
	
	
	 if (date1 == 0 ) {
	  		errorList.push(getLocalMessage("Water.Noties.Reference.Date.Validation"));
	  	  }
	 if (date2 == 0) {
	  		errorList.push(getLocalMessage("Water.Noties.Validation.Date"));
	  	  }
	 if (textName1==null || textName1=="" ) {
	  		errorList.push(getLocalMessage("Water.Noties.Arrears.Validation"));
	  	  }
	 if (textName2 ==null || textName2=="") {
	  		errorList.push(getLocalMessage("Water.Noties.ConnectionBreak.Validation"));
	  	  }
	 if (textName3 ==null || textName3=="") {
	  		errorList.push(getLocalMessage("Water.Noties.AdditionalDeposit.Validation"));
	  	  }
	 if (textName4 ==null || textName4=="") {
	  		errorList.push(getLocalMessage("Water.Noties.MeterSize.Validation"));
	  	  }
	 if (textName5 ==null || textName5=="") {
	  		errorList.push(getLocalMessage("Water.Noties.NewlyPurchased.Validation"));
	  	  }
	
	
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	}else{
		    $("#errorDiv").hide();
		   /* document.getElementById("search").disabled = false;*/
		    
			var requestData ="&csCcn="+csCcn+"&date1="+date1+"&date2="+date2+"&textName1="+textName1+"&textName2="+textName2+"&textName3="+textName3+"&textName4="+textName4+"&textName5="+textName5+"&reminderNo1="+reminderNo1+"&reminderNo2="+reminderNo2+"&reminderNo3="+reminderNo3;
			var URL = 'Notices.html?getLetterAfterRestorationData';
	        var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
	        
			
			var curOpenWindow = window.open(returnData,'_blank');
			var timer = setInterval(function() {
				if(curOpenWindow.closed) {
					clearInterval(timer);
					/*document.getElementById("search").disabled = false; //Enable button on close window Aqua Slowness
*/				//alert('closed');
				}
			}, 1000);
			
			
		
	}		
	
	
	
}

function printNoDuesCertificateOfWaterChargesBillsForm(obj){
	
	var errorList = [];
	
	var csCcn=$("#connectionNo").val();
	var date1=$("#csFromdt3").val();
	
	var reminderFlag=$("#reminderFlag").val();
	var reminderBlockFlag=$("#reminderBlockFlag").val();

	if($("#reminder1").val() !== undefined){
		var reminderNo1=$("#reminder1").val();
		}else{
			var reminderNo1="";
		}
		var reminderNo2="";
		var reminderNo3="";
		
		if(reminderBlockFlag =='Y'){
			errorList.push(getLocalMessage("Noties.Checkbox.Reminder.Block.Valid.Msg"))
		}
		if(reminderFlag !='N'){
		if (!($('#condNo10').is(':checked'))) 
		{
			errorList.push(getLocalMessage("Noties.Checkbox.Reminder.Valid.Msg"));
		}
		}
	
	 if (date1 == 0) {
	  		errorList.push(getLocalMessage("Water.Noties.Validation.Date"));
	  	  }
	
		
	
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	}else{
		    $("#errorDiv").hide();
		   /* document.getElementById("search").disabled = false;*/
		    
			var requestData ="&csCcn="+csCcn+"&date1="+date1+"&reminderNo1="+reminderNo1+"&reminderNo2="+reminderNo2+"&reminderNo3="+reminderNo3;
			var URL = 'Notices.html?getNoDuesCertificateOfWaterChargesBillsPrintData';
	        var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
	        
			
			var curOpenWindow = window.open(returnData,'_blank');
			var timer = setInterval(function() {
				if(curOpenWindow.closed) {
					clearInterval(timer);
					/*document.getElementById("search").disabled = false; //Enable button on close window Aqua Slowness
*/				//alert('closed');
				}
			}, 1000);
			
			
		
	}		
	
	
	
}

function printNoticeForThreePointOneDeeTwoEnglishForm(obj){
	
	var errorList = [];
	
	var condNo1=null; var condNo2=null;var condNo3=null;var condNo4=null ;condNo5=null; var condNo6=null;var condNo7=null;var condNo8=null;
	
	    if($("#condNo1").is(":checked"))
		    condNo1=$("#condNo1").val();
		if($("#condNo2").is(":checked"))
	        condNo2=$("#condNo2").val();
		if($("#condNo3").is(":checked"))
	        condNo3=$("#condNo3").val();
		if($("#condNo4").is(":checked"))
		    condNo4=$("#condNo4").val();
		if($("#condNo5").is(":checked"))
			condNo5=$("#condNo5").val();
		if($("#condNo6").is(":checked"))
			condNo6=$("#condNo6").val();
		if($("#condNo7").is(":checked"))
			condNo7=$("#condNo7").val();
		if($("#condNo8").is(":checked"))
			condNo8=$("#condNo8").val();
		
		
		
		
		var reminderFlag=$("#reminderFlag").val();
		var reminderBlockFlag=$("#reminderBlockFlag").val();

		if($("#reminder1").val() !== undefined){
			var reminderNo1=$("#reminder1").val();
			}else{
				var reminderNo1="";
			}
			var reminderNo2="";
			var reminderNo3="";
			
			if(reminderBlockFlag =='Y'){
				errorList.push(getLocalMessage("Noties.Checkbox.Reminder.Block.Valid.Msg"))
			}
			if(reminderFlag !='N'){
			if (!($('#condNo10').is(':checked'))) 
			{
				errorList.push(getLocalMessage("Noties.Checkbox.Reminder.Valid.Msg"));
			}
			}
		
	var meterDate=$("#csFromdt3").val();
	
	var csCcn=$("#connectionNo").val();
	
	var cycle = $("#cycleType").val();
	
	var remark =$("#conditionValue7").val();
	var remark2 =$("#conditionValue8").val();
	
	
	
	if (meterDate == 0) {
		errorList.push(getLocalMessage("Water.validation.frmDate"));
	}
	
	if (cycle == null || cycle =='') {
		errorList.push(getLocalMessage("Water.Noties.Cycle"));
	}
	
	
	
	if (!($("#condNo1").is(":checked") || $("#condNo2").is(":checked") || $("#condNo3").is(":checked") || $("#condNo4").is(":checked")  || $("#condNo5").is(":checked") || $("#condNo6").is(":checked")|| $("#condNo7").is(":checked")|| $("#condNo8").is(":checked"))) 
	{
		errorList.push(getLocalMessage("Noties.Checkbox.Valid.Msg"));
	}
	
	
	
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} 
	else 
	{
		    $("#errorDiv").hide();
			var requestData ="&csCcn="+csCcn+"&meterDate="+meterDate+"&cycle="+cycle+"&condNo1="+condNo1+"&condNo2="+condNo2+"&condNo3="+condNo3+"&condNo4="+condNo4+"&condNo5="+condNo5+"&condNo6="+condNo6+"&condNo7="+condNo7+"&condNo8="+condNo8+"&remark="+remark+"&remark2="+remark2+"&reminderNo1="+reminderNo1+"&reminderNo2="+reminderNo2+"&reminderNo3="+reminderNo3;
			var URL = 'Notices.html?getNonWorkingMeterNatFormPrintData';
	        var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
	        
			/*document.getElementById("search").disabled = true; //Disable button on popup window Aqua Slowness
*/			var curOpenWindow = window.open(returnData,'_blank');
			var timer = setInterval(function() {
				if(curOpenWindow.closed) {
					clearInterval(timer);
				/*	document.getElementById("search").disabled = false; //Enable button on close window Aqua Slowness
*/					//alert('closed');
				}
			}, 1000);
		
	}		
	
	
	
}


function printNoticeForThreePointOneDeeTwoEXMForm(obj){
	
	var errorList = [];
	
	var condNo1=null; var condNo2=null;var condNo3=null;var condNo4=null ;
	
	    if($("#condNo1").is(":checked"))
		    condNo1=$("#condNo1").val();
		if($("#condNo2").is(":checked"))
	        condNo2=$("#condNo2").val();
		if($("#condNo3").is(":checked"))
	        condNo3=$("#condNo3").val();
		if($("#condNo4").is(":checked"))
		    condNo4=$("#condNo4").val();
		
		
		var reminderFlag=$("#reminderFlag").val();
		var reminderBlockFlag=$("#reminderBlockFlag").val();

		if($("#reminder1").val() !== undefined){
			var reminderNo1=$("#reminder1").val();
			}else{
				var reminderNo1="";
			}
			var reminderNo2="";
			var reminderNo3="";
			
			if(reminderBlockFlag =='Y'){
				errorList.push(getLocalMessage("Noties.Checkbox.Reminder.Block.Valid.Msg"))
			}
			if(reminderFlag !='N'){
			if (!($('#condNo10').is(':checked'))) 
			{
				errorList.push(getLocalMessage("Noties.Checkbox.Reminder.Valid.Msg"));
			}
			}
		
	
	var meterDate=$("#csFromdt3").val();
	
	var csCcn=$("#connectionNo").val();
	
	var cycle = $("#cycleType").val();
	
	var meterSizeInput =$("#meterSizeInput").val();

	
	var csFromDate=$("#csFromdt4").val();
	var csToDate=$("#csFromdt5").val();
	
	if (csFromDate == 0) {
		errorList.push(getLocalMessage("Water.validation.frmDate"));
	}
	if (csToDate == 0) { 
		errorList.push(getLocalMessage("Water.validation.toDate"));
	}
	if (meterSizeInput =='') {
		errorList.push(getLocalMessage("Water.Noties.MeterSize"));
	}

	if ((compareDate(csFromDate)) > compareDate(csToDate)) {
		errorList.push(getLocalMessage("Water.validation.Date"));
	}
	
	
	
	if (meterDate == 0) {
		errorList.push(getLocalMessage("Water.validation.frmDate"));
	}
	
	if (cycle == null || cycle =='') {
		errorList.push(getLocalMessage("Water.Noties.Cycle"));
	}
	
	
	
	
	if (!($("#condNo1").is(":checked") || $("#condNo2").is(":checked") || $("#condNo3").is(":checked") || $("#condNo4").is(":checked"))) 
	{
		errorList.push(getLocalMessage("Noties.Checkbox.Valid.Msg"));
	}
	
	
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} 
	else 
	{
		    $("#errorDiv").hide();
			var requestData ="&csCcn="+csCcn+"&meterDate="+meterDate+"&csFromDate="+csFromDate+"&csToDate="+csToDate+"&cycle="+cycle+"&condNo1="+condNo1+"&condNo2="+condNo2+"&condNo3="+condNo3+"&condNo4="+condNo4+"&meterSizeInput="+meterSizeInput+"&reminderNo1="+reminderNo1+"&reminderNo2="+reminderNo2+"&reminderNo3="+reminderNo3;
			var URL = 'Notices.html?printNoticeForThreePointOneDeeTwoEXMPrintData';
	        var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
	        
			/*document.getElementById("search").disabled = true; //Disable button on popup window Aqua Slowness
*/			var curOpenWindow = window.open(returnData,'_blank');
			var timer = setInterval(function() {
				if(curOpenWindow.closed) {
					clearInterval(timer);
				/*	document.getElementById("search").disabled = false; //Enable button on close window Aqua Slowness
*/					//alert('closed');
				}
			}, 1000);
		
	}		
	
	
	
}

function compareDate(date) {
	
	var parts = date.split("/");
	return new Date(parts[2], parts[1] - 1, parts[0]);

}
	


function resetData(element) {
	$("#frmHearingNotice").submit();
}