/**
 * ritesh.patil
 * 
 */
var removeIdArray=[];
var floorCheck;
$(document).ready(function(){
	
	$('#estateId').change(function(){
		$('#estatecode').val(__doAjaxRequest(propertyUrl+'?code', 'POST', 'id='+$(this).val(), false));
		floorCheck = __doAjaxRequest(propertyUrl+'?isFloorMandatoty', 'POST', 'id='+$(this).val(), false, 'json');
		$('#floorLabelId').addClass('required-control');
		if(!floorCheck){
			$('#floorLabelId').removeClass('required-control');
		 }
		 
	});

	 $('.hasNumber').blur(function () { 
		    this.value = this.value.replace(/[^0-9]/g,'');
	  });
	 $('.alfaNumric').blur(function () { 
		    this.value = this.value.replace(/[^a-zA-Z0-9 ]/g,'');;
	  }); 
	
	
	       
	
$("#customFields").on('click','.addCF',function(i){
		
		var row=0;
		var errorList = [];
		errorList = validateAdditionalDtl(errorList);
		
		if (errorList.length == 0) {
			if (errorList.length == 0 ) {
				var romm=0;
				var content = $(this).closest('tr').clone();
				$(this).closest("tr").after(content);
				var clickedIndex = $(this).parent().parent().index() - 1;	
				content.find("input:text").val('');
				content.find("input:hidden").val('');
				content.find("select").val('0');
				$('.error-div').hide();
				reOrderTableIdSequence();
			}else {
				displayErrorsOnPageView(errorList);
			}
		}else {
			displayErrorsOnPageView(errorList);
		}
	
});

$("#customFields").on('click','.remCF',function(){
	
	
	if($("#customFields tr").length != 3)
		{
			 $(this).parent().parent().remove();
			 reOrderTableIdSequence();
			 id=$(this).parent().parent().find('input[type=hidden]:first').attr('value');
			 if(id != ''){
				 removeIdArray.push(id);
			 }
			 $('#removeChildIds').val(removeIdArray);
			 totalCount();
		}
   else
		{
	   var errorList = [];
	   errorList.push(getLocalMessage("rl.subChild.deletrw.validtn"));   
	   displayErrorsOnPageView(errorList);
		}
 });


$(document).on('blur','.areatotal', function(){
	 this.value = this.value.replace(/[^0-9.]/g,'');
	 totalCount();
 });

$('#submitProp').click(function(){
	 
	  var	formName =	findClosestElementId($(this), 'form');
		var theForm	=	'#'+formName;
	    var errorList = [];
		 errorList = validatePropMasterForm(errorList);
		 if (errorList.length == 0) {
			      errorList=validateAdditionalDtl(errorList);
			      if(errorList.length == 0){
						 var	formName =	findClosestElementId($(this), 'form');
						 var theForm	=	'#'+formName;
						 if($('#hiddeValue').val() == 'E'){
							 return saveOrUpdateForm($(this),"", propertyUrl,'saveform');
						  }else{
							    addProperty = __doAjaxRequest(propertyUrl+'?checkAddProperty', 'POST', 'esId='+$('#estateId').val(), false, 'json');
						        if(addProperty){
							          return saveOrUpdateForm($(this),"", propertyUrl,'saveform');
							     }
								 else{
									 showAddPropertyValidation();
								 }
						  } 
						   
					}else{
						showRLValidation(errorList);
					 }	 
		 }else{
			showRLValidation(errorList);
		 }
   });
});


function totalCount(){
	 var value=0.0;
	 $(".areatotal").each(function(i) {
			if($('#area_'+i).val() == ''){
				value+=parseFloat('0');
			}else{
				value+=parseFloat($('#area_'+i).val());
			 }
		    $('#totalCal').val(value);
		});
}

function reOrderTableIdSequence() {

	$('.appendableClass').each(function(i) {

		$(this).find("select:eq(0)").attr("id", "areaType_"+i);
		$(this).find("input:hidden:eq(0)").attr("id", "propDetId_"+i);
		$(this).find("input:text:eq(0)").attr("id", "area_"+i);
		$(this).find("select:eq(0)").attr("name","estatePropMaster.details["+i+"].areaType");
		$(this).find("input:hidden:eq(0)").attr("name", "estatePropMaster.details["+i+"].propDetId");
		$(this).find("input:text:eq(0)").attr("name", "estatePropMaster.details["+i+"].area");
	});
	
}

function validateAdditionalDtl(errorList){

$('.appendableClass').each(function(i) {
	row=i+1;
		errorList =  validateDetailsTableData(errorList,i);
  });
  
return errorList;

}


/**
 * validate each mandatory column of additional owner details 
 * @param errorList
 * @param i
 * @returns
 */
function validateDetailsTableData(errorList, i) {

	 var type = $.trim($("#areaType_"+i).val());
	 var area = $.trim($("#area_"+i).val());		
	 var j=i+1;
	 if(type =="" || type =='0'  || type == undefined ){
		 errorList.push(getLocalMessage('rl.property.master.areatype.validate.msg') +" "+j);
	 }
	 if(area == "" || area == undefined){
		 errorList.push(getLocalMessage('rl.property.master.area.validate.msg')+" "+j);
	 }
	
	return errorList;
}

function validatePropMasterForm(errorList) {
		//tenantType= $('#type :selected').attr('code');
		estateName= $('#estateId').val();
		name= $.trim($('#name').val());
		occupancy= $('#occupancy').val();
		usage= $('#usage').val();
		roadType= $('#roadType').val();
		propLatitude=$("#propLatitude").val();
		propLongitude=$("#propLongitude").val();
		
		if(estateName == '0' || estateName == undefined ){
			 errorList.push(getLocalMessage('rl.property.master.estate.validate.msg'));
		 }
		if(name == '' || name == undefined ){
			 errorList.push(getLocalMessage('rl.property.master.prop.validate.msg'));
		 }
		if(occupancy == '0' || occupancy == undefined ){
			 errorList.push(getLocalMessage('rl.property.master.occup.validate.msg'));
		}
		if(usage == '0' || usage == undefined ){
			 errorList.push(getLocalMessage('rl.property.master.usage.validate.msg'));
		 }
		
        if(floorCheck){
        	 floor= $('#floor').val();
			 if(floor == '0' || floor == undefined ){
				 errorList.push(getLocalMessage('rl.property.master.floor.validate.msg'));
			 }
			 $('#floorLabelId').addClass('required-control');
	     }
			
		if(roadType == '0' || roadType == undefined ){
			 errorList.push(getLocalMessage('rl.property.master.road.validate.msg'));
		 }
		
		if(propLatitude == '' || propLatitude == undefined ){
			 errorList.push(getLocalMessage('rl.property.master.latitude.validate.msg'));
		 }
		
		if(propLongitude == '' || propLongitude == undefined ){
			 errorList.push(getLocalMessage('rl.property.master.longitude.validate.msg'));
		 }
		
	 return errorList;	
}

function displayErrorsOnPageView(errorList) {
	var errMsg = '<button type="button" class="close" onclick="closeOutErrBox()" aria-label="Close"><span aria-hidden="true">&times;</span></button>';

	errMsg += '<ul>';

	$.each(errorList, function(index) {
		errMsg += '<li>' + errorList[index] + '</li>';
	});

	errMsg += '</ul>';

	$('html,body').animate({ scrollTop: 0 }, 'slow');
	$('.error-div').html(errMsg);
	$(".error-div").show();
	
	return false;
}

function closeOutErrBox(){
	$('.error-div').hide();
}

function showAddPropertyValidation(){
	
	var warnMsg=getLocalMessage("rl.common.can.not.add.property");
	message	='<p class="text-blue-2 text-center padding-15">'+ warnMsg+'</p>';
	$(childDivName).html(message);
	$(childDivName).show();
	showModalBox(childDivName);
	return false;
	
}   


