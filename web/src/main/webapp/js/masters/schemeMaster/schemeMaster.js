$(document).ready(function(){
$('.fromdate').datepicker({
	dateFormat: 'dd/mm/yy',	
	changeMonth: true,
	changeYear: true,
	onSelect: function(selected) {
		$(".greaterThanFromdate").datepicker("option","minDate", selected);	
		//checkTenderDate();
	  } 
});

$('.greaterThanFromdate').datepicker({
	dateFormat: 'dd/mm/yy',	
	changeMonth: true,
	changeYear: true,
	onSelect: function(selected) {
		checkFromDateSelected();
	  } 
});
});

function checkFromDateSelected(){
	var fromDate =  $("#fromDate").val();	
	if(fromDate == '' || fromDate == undefined){
		showAlertBoxForCheckFromDateSelected();
	}
}


function saveSchemeMaster(element){
	var theForm	=	'#schemeMaster';
	var requestData = {};
	requestData = __serializeForm(theForm);
	var URL = 'SchemeMasterCommon.html?saveSchemeMaster';	
	var	formName =	findClosestElementId(element, 'form');
	var theForm	=	'#'+formName;
	if($(theForm).valid() == true){
	   return saveOrUpdateForm(element,"scheme Master save successfully!", 'SchemeMasterCommon.html', 'saveSchemeMaster');
	}else{
		 $('#accordion_single_collapse .panel-collapse').not(".in").collapse('toggle');
		 return false;
	 }

}

function viewSchemeDetail(id){
	var requestData = {"schemeId":id};
	var URL = 'SchemeMasterCommon.html?viewSchemeDetail';	
	var response = __doAjaxRequest(URL,'POST',requestData, false,'html');
	if (response) {
		var divName = '.content';
		$(divName).removeClass('ajaxloader');
		$(divName).html(response);
	}

}

function EditSchemeDetail(id){
	var requestData = {"schemeId":id};
	var URL = 'SchemeMasterCommon.html?EditSchemeDetail';	
	var response = __doAjaxRequest(URL,'POST',requestData, false,'html');
	if (response) {
		var divName = '.content';
		$(divName).removeClass('ajaxloader');
		$(divName).html(response);
	}
}


function addScheme(){
	var requestData = {};
	var URL = 'SchemeMasterCommon.html?AddScheme';	
	var response = __doAjaxRequest(URL,'POST',requestData, false,'html');
	if (response) {
		var divName = '.content';
		$(divName).removeClass('ajaxloader');
		$(divName).html(response);
	}

}	
function backToMainPage(){
	var data={};
	var URL='SchemeMasterCommon.html?backToMainPage';
	var returnData=__doAjaxRequest(URL, 'POST', data, false);
	$(formDivName).html(returnData);
}

function showAlertBoxForCheckFromDateSelected(){
	var	errMsgDiv		=	'.msg-dialog-box';
	var message='';
	var cls = 'Ok';
	
	message	+='<h4 class=\"text-center text-blue-2 padding-10\">Please select From date first</h4>';
	 message	+='<div class=\'text-center padding-bottom-10\'>'+	
	'<input type=\'button\' value=\''+cls+'\'  id=\'btnNo\' class=\'btn btn-blue-2 \'    '+ 
	' onclick="closeAlertForm()"/>'+
	'</div>';
	
	$(errMsgDiv).addClass('ok-msg').removeClass('warn-msg'); 
	$(errMsgDiv).html(message);
	$('#toDate').val("");
	$(errMsgDiv).show();
	showModalBox(errMsgDiv);
}

//To close the PopUp message
function closeAlertForm()
{
	var childDivName	=	'.child-popup-dialog';
	$(childDivName).hide();
	$(childDivName).empty();
	disposeModalBox();
	$.fancybox.close();
}
