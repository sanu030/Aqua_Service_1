/**
 * Lalit Mohan Prusti
 */
$(function(){
     showHideBPL( $('#povertyLineId').val());
	 $("#povertyLineId").change(function () {
	        var isBelowPoverty = $('#povertyLineId').val();
	        showHideBPL(isBelowPoverty);
	    });
});
function showHideBPL(value){
	 if (value == 'Y') {
     	$('#bpldiv').show();
     } else {
     	$('#bpldiv').hide();
     }
}
function openViewModeForm(obj){
	
	var rowId = obj.split("E")[1];
	var row = jQuery('#gridWaterDisconnection').jqGrid ('getRowData', rowId);
	var colData ;
	
	colData = row['csCcn'];
	$("#csIdn").val(colData);
	colData = row['consumerName'];
	$("#consumerName").val(colData);
	colData = row['csAdd'];	
	$("#consumerAreaName").val(colData);
	
	$.fancybox.close();
}

function saveFormDisconnection(element)
{
	
	 if($("input:radio[name='offlineDTO.onlineOfflineCheck']").filter(":checked").val() == 'N')
	  	{
		  return saveOrUpdateForm(element,"Your application for  Water Disconnection saved successfully!", 'WaterDisconnectionForm.html?PrintReport', 'saveWaterForm');
       }
          else if($("input:radio[name='offlineDTO.onlineOfflineCheck']").filter(":checked").val() == 'Y')
	      {
	
         	 return saveOrUpdateForm(element,"Your application for  Water Disconnection saved successfully!", 'WaterDisconnectionForm.html?redirectToPay', 'saveWaterForm');
	     } 
          else
         	 {
         	  return saveOrUpdateForm(element,"Your application for Water Disconnection saved successfully!", 'AdminHome.html', 'saveWaterForm');
         	 }
	
}

function tempConnection(val){
	if("T" === val){
    	
    	$("#tempDisconnection").show();
    	
    }else{
    	
    	$("#tempDisconnection").hide();
    }
}
function notUlbPlumber() {
	if($("#No").is(':checked'))
		$('#plumId').attr('disabled',false);
	else
		$('#plumId').attr('disabled',true);
}


$(function() {
	notUlbPlumber();
	tempConnection($(' #discType option:selected').attr('code'));
	$("#discType").change(function(){
		
		tempConnection($('option:selected', this).attr('code'));
	});
	
	$("#datepicker1").datepicker({		     	
        dateFormat: 'dd/mm/yy',	
		changeMonth: true,
		changeYear: true,
        onSelect: function(selected) {
          $("#datepicker2").datepicker("option","minDate", selected)	
        }	
    });

$("#datepicker2").datepicker({			      	
        dateFormat: 'dd/mm/yy',	
		changeMonth: true,
		changeYear: true,
        onSelect: function(selected) {	
           $("#datepicker1").datepicker("option","maxDate", selected)	
        }	
    }); 
	       
});

function search(obj){
	
	 var formName =	"#"+findClosestElementId(obj, 'form');
	 var requestData = __serializeForm(formName);
	 console.log(requestData);
		var url	=	"WaterDisconnectionForm.html?searchConnectionDetails";
		var returnData = __doAjaxRequestForSave(url, 'post',requestData, false,'',obj);
		$(formDivName).html(returnData);
}

function getChecklistAndCharges(obj) {
	
	var errorList = [];
	/*errorList = validateApplicantInfo(errorList);
	errorList = validateOldOwnerInfo(errorList);
	errorList = validateNewOwnerInfo(errorList);*/
	var isBPL = $('#povertyLineId').val();
	
	$('.appendableClass').each(function(i) {
		row=i+1;
		if (isAdditionalOwnerDetailRequired(i) == 'Y') {
			errorList = validateAdditionalOwnerTableData(errorList,i);
		}
	});
	
	
	if (errorList.length == 0) {
		var	formName =	findClosestElementId(obj, 'form');
		var theForm	=	'#'+formName;
		var requestData = {
				"isBPL" : isBPL
		};
		
			requestData = __serializeForm(theForm);

		var url	=	'WaterDisconnectionForm.html?getCheckListAndCharges';
		var returnData=__doAjaxRequest(url, 'post',requestData, false,'',obj);
		
		$(formDivName).html(returnData);
		$('#povertyLineId').val(isBPL);
		$('#searchConnection').attr('disabled',true);
		/*$('#confirmToProceedId').attr('disabled',true);*/
		
	} else {
		displayErrorsOnPage(errorList);
	}
}

$(".datepicker").datepicker({
    dateFormat: 'dd/mm/yy',		
	changeMonth: true,
	changeYear: true
});
