 
$( document ).ready(function(){
	
	$('.lessthancurrdate').datepicker({
		dateFormat: 'dd/mm/yy',	
		changeMonth: true,
		changeYear: true,
		maxDate: '-0d',
		yearRange: "-100:-0"
	});
	
	prepareChallanDateTag();
	$('#onlinebutton').prop('disabled', 'disabled');
	$('#onlinebutton').hide(); 
});

function getLoiSearchData(obj)
{
	/* var url	= "LoiPayment.html";
	
	url+='?searchLOIRecords';

	var formName	=	findClosestElementId(obj, 'form');
	
	var theForm	=	'#'+formName;
	
	var requestData = __serializeForm(theForm);
	
	var response=__doAjaxRequest(url,'post',requestData,false); */
	/* $(".content").html(response); */
	
	var formName	=	findClosestElementId(obj,'form');
	
	var theForm	=	'#'+formName;
	
	var url		=	'LoiPayment.html?searchLOIRecords';
		
	$(theForm).attr('action',url);
	
	$(theForm).submit();
	
}

function saveData(element)
{
	 
    var errorList=[];
	var result;
	//errorList = validateAmount(errorList);
	/* if ($("input:radio[name='offlineDTO.onlineOfflineCheck']").filter(":checked").val() == 'Y') {
		result= saveOrUpdateForm(element,"Your loi payment Saved successfully!", 'LoiPayment.html?redirectToPay', 'saveform');
	} */
	  if ($("input:radio[name='offlineDTO.onlineOfflineCheck']").filter(":checked").val() == 'N' ||
			$("input:radio[name='offlineDTO.onlineOfflineCheck']").filter(":checked").val() == 'P')
		{
		result= saveOrUpdateForm(element,"Your loi payment Saved successfully!", 'LoiPayment.html?printJasperReport', 'saveform');
		}
	else if($("input:radio[name='offlineDTO.onlineOfflineCheck']").filter(":checked").val() == 'POS') 
		{
		 $("#payModeData").html('');
		result= saveOrUpdateForm(element,"Your loi payment Saved successfully!", 'LoiPayment.html', 'redirectToPosPay');
		}
	prepareChallanDateTag();
	return result;
}


function clearData(obj)
{
	$('#applicationId').val('');
	$('#loiNo').val('');
	$('#searchDto.loiDate').val('');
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
 