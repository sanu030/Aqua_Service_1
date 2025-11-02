$(document).ready(function() {
	$("#changeProceed").hide();
		$("#backToSearch").on("click", function(){ 
			  window.location.reload("#propertyAssessmentType");
			});
		
		var locId=$("#locId").val();
		if(locId!=null && locId!='' && locId!=undefined && locId>0){
			var result=	getOperationalWardZone($("#orgId").val(),$("#deptId").val(),$("#locId").val());
			$("#wardZone").html(result);
		}
		
	yearLength();
});
function yearLength(){	
	var dateFields = $('.dateClass');
    dateFields.each(function () {
    	
            var fieldValue = $(this).val();
            if (fieldValue.length > 10) {
                    $(this).val(fieldValue.substr(0, 10));
            }
    })
}


function proceed(element){
	var errorList = [];
	errorList = ValidateDetails(errorList);	
	if (errorList.length == 0) {
			
		var theForm	=	'#frmChangeAssessmentForm';
		var requestData = {};
		requestData = __serializeForm(theForm);
		var URL = 'ChangeInAssessmentForm.html?proceed';
		
		var returnData = __doAjaxRequestValidationAccor(element,URL,'POST',requestData, false,'html');
		if(returnData)
		{
			reOrderChangeUnitTabIdSequence('.firstUnitRow','.secondUnitRow'); // reordering Id and Path for unit details table
			//reOrderJointOwnerTableSequence('.jointOwner');   // reordering Id and Path for joint owner table
			reorderfactor('.specFact','.eachFact'); // reordering Id and Path for unit specific Additional Info Table
			occupancyTypeChange1();   
			$(formDivName).html(returnData);
			$("#changeProceed").show();
			$("#checkList").hide();
			
		}
		yearLength();
		}	
	else {
		displayErrorsOnPage(errorList);
	}
}

function fetchCheckList(element){
	var errorList = [];
	errorList = ValidateDetails(errorList);	
	if (errorList.length == 0) {
			
		var theForm	=	'#frmChangeAssessmentForm';
		var requestData = {};
		requestData = __serializeForm(theForm);
		var URL = 'ChangeInAssessmentForm.html?getCheckList';
		
		var returnData = __doAjaxRequestValidationAccor(element,URL,'POST',requestData, false,'html');
		if(returnData)
		{
			$(formDivName).html(returnData);
			reOrderChangeUnitTabIdSequence('.firstUnitRow','.secondUnitRow'); // reordering Id and Path for unit details table
			//reOrderJointOwnerTableSequence('.jointOwner');   // reordering Id and Path for joint owner table

			reorderfactor('.specFact','.eachFact'); // reordering Id and Path for unit specific Additional Info Table
			occupancyTypeChange1();   
			$("#changeProceed").show();
			$("#checkList").hide();
		}
		yearLength();
		}	
	else {
		displayErrorsOnPage(errorList);
	}
}


function ValidateDetails(errorList){

	var totalPlot =parseFloat($("#totalplot").val());
	var buildup =parseFloat($("#buildup").val());

	if(totalPlot=='' || totalPlot == undefined || (totalPlot<=0)){			 
		 errorList.push(getLocalMessage("property.enterTotalPlotArea")); 
	}
	if(buildup=='' || buildup == undefined || (buildup<=0)){			 
		 errorList.push(getLocalMessage("property.enterBuildUpArea")); 
	}
	if(buildup > totalPlot){	
		errorList.push(getLocalMessage("property.totalPloatArea"));
	}
	return errorList;
}


function editChangeAssForm(obj){

	//var ownerType = $("#ownershipId").val();
	var data = {};
	var URL = 'ChangeInAssessmentForm.html?editChangeAssForm';
	var returnData = __doAjaxRequest(URL, 'POST', data, false);
	
	// For Assessment Type
	if(($('option:selected', $("#selectedAssType")).attr('code')) == 'C'){
	$(".content").html(returnData);
	}	
	$(formDivName).html(returnData);
	
	reOrderChangeUnitTabIdSequence('.firstUnitRow','.secondUnitRow'); // reordering Id and Path for unit details table
	//reOrderJointOwnerTableSequence('.jointOwner');   // reordering Id and Path for joint owner table

	reorderfactor('.specFact','.eachFact'); // reordering Id and Path for unit specific Additional Info Table
	occupancyTypeChange1();   
	yearLength();
	$("#changeProceed").show();
	$("#checkList").hide();

	
}