/**
 *  RAJENDRA BHUJBAL
 */

function submitScrutinyLabels(obj,successMessage,actionParam,successUrl)
{	
	var errorList=[];
	$("#frmScrutinyLabel option:selected").each(function () {
		   var $this = $(this);
		   if ($this.length) {
		    var selText = $this.val();
		    if(selText=='-1')
		    {
		    errorList.push(getLocalMessage('select.ans'));
	        displayErrorsOnPage (errorList);
		    }
		   }
		});
	
	if(errorList =='')
		{
		  return doFormAction(obj,successMessage, actionParam, true , successUrl);
		}
	else
		{
		  return false;
		}
	

}
function saveScrutinyLabels(obj,successMessage,actionParam,successUrl)
{	
	
	return doFormAction(obj,successMessage, actionParam, true , successUrl);
	
}

function loadScrutinyLabel(formUrl,appId,labelId,serviceId)
{
/*
	
	var csrf_token = $('meta[name=_csrf]').attr('content');
	var my_form=document.createElement('FORM');
	my_form.name='myForm';
	my_form.method='POST';
	my_form.action=formUrl;

	var	my_tb=document.createElement('INPUT');
	my_tb.type='HIDDEN';
	my_tb.name='appId';
	my_tb.value=appId;
	my_form.appendChild(my_tb); 
	
	my_tb=document.createElement('INPUT');
	my_tb.type='HIDDEN';
	my_tb.name='labelId';
	my_tb.value=labelId;
	my_form.appendChild(my_tb); 
	
	my_tb=document.createElement('INPUT');
	my_tb.type='HIDDEN';
	my_tb.name='serviceId';
	my_tb.value=serviceId;
	my_form.appendChild(my_tb);
	
	var	my_tb_csrf=document.createElement('INPUT');
	my_tb_csrf.type='HIDDEN';
	my_tb_csrf.name= '_csrf';
	my_tb_csrf.value = csrf_token;
	my_form.appendChild(my_tb_csrf); 
	
	document.body.appendChild(my_form);
	my_form.submit();
	*/
	var requestData={'appId':appId,'labelId':labelId,'serviceId':serviceId}
	var response = __doAjaxRequest(formUrl, 'POST',requestData, false,'html');
	//$(".content").html(response);
	$(formDivName).html(response);	
		prepareTags();
	  $("html, body").animate({ scrollTop: 0 }, "slow");
	  
	
}

function submitFormByPost(action)
{
	var my_form=document.createElement('FORM');
	my_form.name='myForm';
	my_form.method='POST';
	my_form.action=action;
	
	document.body.appendChild(my_form);
	my_form.submit();
}

function showHideRow(obj,id)
{
	var val = obj.value;
	
	var data = 'cmdid='+val;
	
	var url = 'TrutiPatra.html?isCompleted';
	
	var returnData =__doAjaxRequest(url,'post',data,false);
	
	if ($.isPlainObject(returnData))
	{
		var success = returnData['command']['status'];
		
		if(success)
		{
			$('#'+id).hide();
		}
		else
		{
			$('#'+id).show();
		}
	}
}

function checkUnchack(obj,id,textId)
{
	 var select = document.getElementById(id);
	 
	 if(select)
	{
		 select.checked = obj.checked;
	}
	 
	 if(obj.checked)
	 {
		 document.getElementById(textId).value="";
		 document.getElementById(textId).disabled = false;
	 }
	 else
	 {
		 document.getElementById(textId).value="";
		 document.getElementById(textId).disabled = true;
	 }
	 
}