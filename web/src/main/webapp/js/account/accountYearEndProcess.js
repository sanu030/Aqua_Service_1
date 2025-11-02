function searchYearEndProcessFormData(obj) {

	$('.error-div').hide();

	var errorList = [];
	
	var faYearid = $('#faYearid').val();
	//var sacHeadId = $('#sacHeadId').val();

	if (faYearid == '' || faYearid == null) {
		errorList.push('Please select financial year');
	}
	
	/*if (sacHeadId == '' || sacHeadId == null) {
		errorList.push('Please select income and expenditure head.');
	}*/
	
	if(errorList.length>0){
    	
    	var errorMsg = '<ul>';
    	$.each(errorList, function(index){
    		errorMsg +='<li><i class="fa fa-exclamation-circle"></i>&nbsp;' + errorList[index] + '</li>';
    		
    	});
    	errorMsg +='</ul>';
    	
    	$('#errorId').html(errorMsg);
    	$('#errorDivId').show();
		$('html,body').animate({ scrollTop: 0 }, 'slow');
    		    	
    }
	
		if (errorList.length == 0) {
			
			var formName = findClosestElementId(obj, 'form');

			var theForm = '#' + formName;

			var requestData = __serializeForm(theForm);

			var url = "AccountYearEndProcess.html?getAccountYearEndProcessList";

			var returnData = __doAjaxRequest(url, 'post', requestData, false);
			
			if (returnData == 'Y') {
				var errorList = [];
				
				errorList.push(getLocalMessage("No records found for selected criteria"));
				
				if(errorList.length>0){
			    	
			    	var errorMsg = '<ul>';
			    	$.each(errorList, function(index){
			    		errorMsg +='<li><i class="fa fa-exclamation-circle"></i>&nbsp;' + errorList[index] + '</li>';
			    		
			    	});
			    	errorMsg +='</ul>';
			    	
			    	$('#errorId').html(errorMsg);
			    	$('#errorDivId').show();
					$('html,body').animate({ scrollTop: 0 }, 'slow');		    	
			    }
			} else{
			var divName = ".content";
			$(divName).removeClass('ajaxloader');
			$(divName).html(returnData);
			return false;	
			}
	}
  
};


function saveLeveledData(obj){
	
	var errorList = [];
		
	var url = "AccountYearEndProcess.html?create";
	//var formName = findClosestElementId(obj, 'form');
	//var theForm = '#' + formName;
	//var requestData = __serializeForm(theForm);
	
	var requestData = null; //$('#acYearEndProcess').serialize();
	
	var status = __doAjaxRequestForSave(url, 'post', requestData, false,'', obj);
	//var status = __doAjaxRequestValidationAccor(element,url,'post', requestData, false, 'json');
	if (status != false) {
		if(status == 'Y') {
			showConfirmBox();
		}else {
			$(".widget-content").html(status);
			$(".widget-content").show();
		}
	} else {
		displayErrorsPage(errorList);
	}
	
	/* return saveOrUpdateForm(obj, 'Saved Successfully', 'AccountBudgetAllocation.html','create');
	    	var	formName =	findClosestElementId(obj, 'form');
    	    var theForm	=	'#'+formName;
    	    var requestData = __serializeForm(theForm);
    	    var url	=	$(theForm).attr('action');
    	   
    	    var response= __doAjaxRequestValidationAccor(obj,url+'?create', 'post', requestData, false, 'html');
    	    if(response != false){
    	       $('.content').html(response);
    	    }
    	    
    	   // var response= __doAjaxRequestForSave(url+"?create", 'post', requestData, false,'', obj);
    	   // $('.content').html(response);
	 */    	
}


function displayMessageOnSubmit(successMsg){
	var	errMsgDiv		=	'.msg-dialog-box';
	var message='';
	var cls = 'Proceed';
	
	message	+='<h5 class=\'text-center text-blue-2 padding-5\'>'+successMsg+'</h5>';
	 message	+='<div class=\'text-center\'><input type=\'button\' class= "btn btn-success" value=\''+cls+'\'  id=\'btnNo\' onclick="redirectToDishonorHomePage()"/></div>';
	 
	$(errMsgDiv).addClass('ok-msg').removeClass('warn-msg'); 
	$(errMsgDiv).html(message);
	$(errMsgDiv).show();
	$('#btnNo').focus();
	showPopUpMsg(errMsgDiv);
}

function redirectToDishonorHomePage () {
	//$.fancybox.close();
	window.location.href='AccountYearEndProcess.html';
}

function showPopUpMsg(childDialog){
	$.fancybox({
        type: 'inline',
        href: childDialog,
        openEffect  : 'elastic', // 'elastic', 'fade' or 'none'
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