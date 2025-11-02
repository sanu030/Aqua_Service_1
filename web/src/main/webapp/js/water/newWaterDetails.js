$(document ).ready(function() {
	$("#submitdiv").hide();
	/*$('input[type=text]').prop("readonly",true); */
	 if ($('#applicantType option:selected').attr('code') == "O" || $('#applicantType option:selected').attr('code') =="o") {
			
			$("#OrgName").show();
			
		}
		else
			{
			$("#OrgName").hide();
			}
	

$("#typeOfApplication").change(function(e) {
	
	if ( $("#typeOfApplication").val() == 'T') {
	
		$("#fromtoperiod").show();
		
	}
	else
		{ 
		$("#fromtoperiod").hide();
		}
	
    });
$(".datepicker").datepicker({
    dateFormat: 'dd/mm/yy',		
	changeMonth: true,
	changeYear: true
});
$("#applicantType").change(function(e) {
	
	if ($('#applicantType option:selected').attr('code') == "O" || $('#applicantType option:selected').attr('code') =="o") {
	
		$("#OrgName").show();
		
	}
	else
		{
		$("#OrgName").hide();
		}
	
    });
});


function saveWaterConnection(obj)
{
	
	var propNo=$("#properyNo").val();
	var data = {
			"propNo":propNo,
	};
    var url = 'NewWaterConnectionForm.html?validateEditData';
 var response=  __doAjaxRequest(url,'POST',data, false);
	if(response){
		$("#outStanding").val(response)	;
	//var	formName =	findClosestElementId(obj, 'form');
	var theForm	=	'#frmNewWaterForm';
	var requestData = {};
	requestData = __serializeForm(theForm);
    var URL = 'NewWaterConnectionForm.html?saveform';
   __doAjaxRequest(URL,'POST',requestData, false);
   $.fancybox.close();
	setEditMode();
	}else{
		var msg =getLocalMessage("water.valid.property");
		showErrormsgboxTitle(msg);
	}

}
function editForm(obj)
{
	 
	$("#submitdiv").show();
	$("#edit").hide();
	$('input[type=text]').attr('disabled',false);
	$('select').attr("disabled", false);
	$('#trmGroup1').attr('disabled',true);
	$('#trmGroup2').attr('disabled',true);
	$("#addOwner").attr('disabled',false);
	$("#applicationNo").attr('disabled',true);
	$("#addConnection").attr('disabled',false);
	$("#deleteConnection1").attr('disabled',false);
	$("#deleteOwner1").attr('disabled',false);
	
	
}


function showConfirmBoxForSave(obj) {
	var errMsgDiv = '.child-popup-dialog';
	var message = '';
var no = getLocalMessage('eip.commons.no');
	
	var yes = getLocalMessage('eip.commons.yes');

	message += '<h5 class=\'text-center text-blue-2 padding-5\'>'
			+ "Are you sure you want to save?" + '</h5>';

	message += '<div class=\'text-center\'><input type=\'button\' class= "btn btn-success" value=\''
			+ yes
			+ '\'  id=\'btnNo\' onclick="saveWaterConnection()"/>'
			+'<input type=\'button\' class= "btn btn-danger" value=\''+no+'\'  id=\'no\' '+ 
			' onclick="closeBox()"/></div>';

	$(errMsgDiv).addClass('ok-msg').removeClass('warn-msg');
	$(errMsgDiv).html(message);
	$(errMsgDiv).show();
	$('#btnNo').focus();
	showModalBoxWithoutClose(errMsgDiv);
}
function closeBox() {
	$.fancybox.close();
	$('#frmNewWaterForm').trigger("reset");
	setEditMode();
	
}
function setEditMode()
{
	$("#submitdiv").hide();
	$("#edit").show();
	$('input[type=text]').attr('disabled',true);
	$('select').attr("disabled", true);
	$('#trmGroup1').attr('disabled',true);
	$('#trmGroup2').attr('disabled',true);
	$("#addOwner").attr('disabled',true);
	$("#applicationNo").attr('disabled',true);
	$("#addConnection").attr('disabled',true);
	$("#deleteConnection1").attr('disabled',true);
	$("#deleteOwner1").attr('disabled',true);	
}
