var UPLOADURL="AssetRegisterUpload.html"

function downloadTamplate(){
	
	window.location.href=UPLOADURL+"?ExcelTemplateData";
}

function uploadExcelFile(){
	
	var errorList=[];
	var fileName=$("#uploadFileName").val().replace(/C:\\fakepath\\/i, '');
	if(fileName==null || fileName==""){
		errorList.push(getLocalMessage("excel.upload.vldn.error"));
	}
	if(errorList.length == 0){
		$("#filePath").val(fileName);
		var requestData = $.param($('#AssetRegisterUpload').serializeArray())
		var divName = '.content-page';
		var ajaxResponse = doAjaxLoading(UPLOADURL+ "?loadExcelData",requestData, 'html');
		 var status=$(ajaxResponse).find('#successFlag'); 
		$('.content').removeClass('ajaxloader');
		if(status.val() == "E"){
			$(".tableDiv").hide();
			$("#errorTable").show();
		}else{
			showMessageOnSubmit(status.val())	
			
		}
		$(divName).html(ajaxResponse);
		prepareTags();
	}else{
		displayErrorsOnPage(errorList);
	}
	
	
	
}
function BackSearch(){
	
	window.location.href=UPLOADURL
}

//final summit confirm box	
function showMessageOnSubmit(message) {
	
	var	errMsgDiv		=	'.msg-dialog-box';
	var cls = 'Proceed';
	
	var d	='<h5 class=\'text-center text-blue-2 padding-5\'>'+message+'</h5>';
	d	+='<div class=\'text-center\'><input type=\'button\' class= "btn btn-success" value=\''+cls+'\'  id=\'btnNo\' onclick="proceed()"/></div>';
	
	$(errMsgDiv).addClass('ok-msg').removeClass('warn-msg'); 
	$(errMsgDiv).html(d);
	$(errMsgDiv).show();
	$('#btnNo').focus();
	showPopUpMsg(errMsgDiv);
}

function showPopUpMsg(childDialog) {
	$.fancybox({
        type: 'inline',
        href: childDialog,
        openEffect  : 'elastic', 
        closeBtn : false ,
        helpers: {
			overlay : {
				closeClick : false
			}
		},
		 keys : {
			    close  : null
			  }
    });
	return false;
}
function proceed() {
	$.fancybox.close();
}