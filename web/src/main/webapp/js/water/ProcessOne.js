$(document).ready(function() {

	$(".datepicker").datepicker({
 		dateFormat: 'dd/mm/yy', 
		changeMonth: true,
		changeYear: true
	});
	$(".datepickerInsp").datepicker({
 		dateFormat: 'dd/mm/yy', 
		changeMonth: true,
		changeYear: true,
		maxDate : '-0d',
		onSelect: function(selected,evnt) {
			setInspectionDate(selected);
	    }
	});

	if($("#applicantType").val()==='C' || $("#applicantType").val()==='L'){
		$("#ccType option[code='F']").remove();
		$("#ccType option[code='P']").remove();
		}else if($("#applicantType").val()==='P' || $("#applicantType").val()==='H'){
			$("#ccType option[code='I']").remove();
			$("#ccType option[code='NI']").remove();
		}
	
	showInspectDAteDiv();	
	ocDateDiv();

	var cntConnection = $('#process2Table tr').length-1;
	$("#addConnection").click(function(){
			 var count=cntConnection;
				if($('#consumerNo'+count).val()!='')
			{
					
					var srno=+cntConnection + 1;
			 var row= 
				    '<td><input type="text" class="form-control" name="" id="SrNo'+cntConnection+'" value="'+srno+'" readonly="true"></input></td>'+
				    '<td><input type="text" class="form-control" name="processTwoDetDTO['+cntConnection+'].conditionBrief" id="consumerNo'+cntConnection+'" maxlength="300"></input></td>'+
				    '<td><input type="text" class="form-control" name="processTwoDetDTO['+cntConnection+'].remarks" id="secretory'+cntConnection+'" maxlength="300"></input></td>';
			  $('#process2Table tr').last().after('<tr id="row'+cntConnection+'" class="appendableClass">'+row+'<td><a data-toggle="tooltip" data-placement="top" title="" class="btn btn-danger btn-sm"  id="deleteConnection" onclick="removeConnection('+cntConnection+')"><i class="fa fa-trash"></i></a></td></tr>');
				cntConnection++;
				reorderConnection();
          }
			else
				{
				showErrormsgboxTitle("Data Should not be empty before adding new Row");
				}
			
	});
	reorderConnection();
	yearLength();
	setInspectionDate();
	
});

function adcrView(){	
	var appId = $('#appId').val();
	var requestData = {
		'applicationNumber' : appId
	}
	var returnData = __doAjaxRequest('ADCRDocumentViewController.html?getDocumentDetails', 'POST', requestData,false, 'html');
	openPopupWithResponse(returnData);
}

function setInspectionDate(select){
	$("#insDate").val(select);
}

function proceed(element) {
	var errorList = [];
	var decision = $("input:radio[name='workflowActionDto.decision']").filter(":checked").val();
	if(decision == undefined || decision == ""){
		errorList.push("Please Select Decision");
	}
	if(errorList.length>0){
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	}else{
	if(decision=="REJECTED"){
		generateRejectionLetter();
	}else{
		var appId = $('#appId').val();
		var status = saveOrUpdateForm(element, getLocalMessage('Form submitted Successfully'), 'NewWaterConnectionForm.html?getFilterData&applicationId='+appId, 'saveform');
		return status;
	}
	}
}

function showInspectDAteDiv(){
		var cctype=$('#ccType option:selected').attr('code');
		if(cctype==='I'){
			$(".ccDAte").show();
			}
		else if(cctype==='NI'){
			$(".ccDAte").hide();
			}
		if(cctype==='F'){
			$(".ccporyion").hide();
			}
		if(cctype==='P'){
			$(".ccporyion").show();
		}
}

function setInspectionDate(){
	var date = $("#inspectionDate").val();
	$("#insDate").val(date);
}

function ocDateDiv(){
	var octype=$('#ocType option:selected').attr('code');
	if(octype==='F'){
		$(".ocportion").hide();
		$(".ocAwaitedClass").show();		
	}
	else if(octype==='P'){
		$(".ocportion").show();
		$(".ocAwaitedClass").show();		
	}
	else if(octype==='A' || octype==='NA'){
		$(".ocportion").hide();
		$(".ocdatelass").hide();
		$(".ocAwaitedClass").hide();		
	}

	
}


function removeConnection(cntConnection)
{
/*$('#tbl2 tr:last-child').remove();*/
if($('#process2Table tr').size()>2){
	
	$("#row"+cntConnection).remove();
	var data = {"deletedRow" : cntConnection};
	var URL = 'ProcessOne.html?deletedCondition';
	var returnData = __doAjaxRequest(URL, 'POST', data, false);
	reorderConnection();
	cntConnection--;
	
	}else{
		var msg="can not remove";
			showErrormsgboxTitle(msg);
	}

}

function reorderConnection()
{
$('.appendableClass').each(function(i) {
	var srno=+i + 1;
	 //Ids
	$(this).find("input:text:eq(0)").attr("id", "SrNo" + (i)).attr("value", (srno));
   $(this).find("input:text:eq(1)").attr("id", "consumerNo" + (i));
   $(this).find("input:text:eq(2)").attr("id", "secretory" + (i));
   
	
	$(this).closest("tr").attr("id", "row" + (i));
   //names
	$(this).find("input:text:eq(1)").attr("name", "processTwoDetDTO[" + (i) + "].conditionBrief");
	$(this).find("input:text:eq(2)").attr("name", "processTwoDetDTO[" + (i) + "].remarks");
	
   $(this).find("#deleteConnection").attr("onclick", "removeConnection(" + (i) + ")");
	});

 }


function generateFpLetter(element){
	  var idnId=$("#appId").val();//750588;
	  var slumNonSlum = $("#slumNonSlum").val();
	  var divName = '.content-page';
		var requestData = {
				"idnId":idnId,
				"type":slumNonSlum
		};
	  	var URL = 'NonSlumFPLetter.html?#';
		var ajaxResponse = doAjaxLoading(URL, requestData, 'html',divName);
		$(divName).removeClass('ajaxloader');
		$(divName).html(ajaxResponse);
		prepareTags();
}

function generateRejectionLetter(){
	  
	  var appNo=$("#appId").val();
	  var taskId=$("#taskId").val();
	  var serviceId=$("#serviceId").val();
	  var divName = '.content-page';
		var requestData = {
				"appNo":appNo,
				"taskId":taskId,
				"serviceId":serviceId
		};
	  	var URL = 'SlumNonSlumRejectionLetter.html?#';
		var ajaxResponse = doAjaxLoading(URL, requestData, 'html',divName);
		$(divName).removeClass('ajaxloader');
		$(divName).html(ajaxResponse);
		prepareTags();
}

function yearLength(){
	var frmdateFields = $('.dateClass');
	frmdateFields.each(function () {    	
            var fieldValue = $(this).val();
            if (fieldValue.length > 10) {
                    $(this).val(fieldValue.substr(0, 10));
            }
    })
}

function printdiv(printpage) {
	var headstr = "<html><head><title></title><link href='assets/css/style-responsive.css' rel='stylesheet' type='text/css' /><link href='assets/css/style.css' rel='stylesheet' type='text/css' /></head><body>";
	var footstr = "</body>";
	var newstr = document.all.item(printpage).innerHTML;	
	var oldstr = document.body.innerHTML;
	document.body.innerHTML = headstr + newstr + footstr;
	window.print();
	document.body.innerHTML = oldstr;
	return false;
}
