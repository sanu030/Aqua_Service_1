
$( document ).ready(function() {
			
	
	    $("#finList").hide();
	    $("#chargesDiv").hide();
	    $("#duelist").hide();
		$("#NodivSubmit").hide();
	    $("#checkListDetails").hide();
	    $('#chekListChargeId').hide();
		if($('#free').val()=='F')
			{
			 $("#payment").hide();
			}
		else
			{
			 $("#payment").show();
			}
		 if($('#povertyLineId').val()=='N')
			 {
		        $("#bpldiv").hide();
			 }
		  if($('#povertyLineId').val()=='Y')
		   {
			   $("#bpldiv").show();
		   }
		  else
		   {
			 $("#bpldiv").hide();
		   }

	 $("#povertyLineId").change(function(e) {
	
			if ($("#povertyLineId").val() == 'Y') {
			
				$("#bpldiv").show();
				
			}
			else
				{
				$("#bpldiv").hide();
				}
			
		    });
	 
});
function saveNoDuesCertificateForm(element) {
	

	var errorList = [];
	errorList = validateNoDueFormData(errorList);
	
	if (errorList.length == 0) {
	  if($("input:radio[name='offlineDTO.onlineOfflineCheck']").filter(":checked").val() == 'N')
	  	  {
		    
		      return saveOrUpdateForm(element,"Your application for No Dues Certificate saved successfully!", 'NoDuesCertificateController.html?PrintReport', 'save');
          }
                else if($("input:radio[name='offlineDTO.onlineOfflineCheck']").filter(":checked").val() == 'Y')
	       {
             
            	 return saveOrUpdateForm(element,"Your application for No Dues Certificate saved successfully!", 'NoDuesCertificateController.html?redirectToPay', 'save');
	       } 
          else
           {
            	  return saveOrUpdateForm(element,"Your application for No Dues Certificate saved successfully!", 'AdminHome.html', 'save');
           }
	} else {
		$("#NodivSubmit").show();
		displayErrors(errorList);
		
	}
	
}
 
function validateNoDueFormData(errorList) {
	 
	var applicantTitle= $.trim($('#applicantTitle').val());
	var firstName= $.trim($('#firstName').val());
	var lastName= $.trim($('#lastName').val());
	var applicantMobileNo= $.trim($('#mobileNo').val());
	var villTownCity= $.trim($('#villTownCity').val());
	var blockName= $.trim($('#blockName').val());	
	var applicantPinCode= $.trim($('#pinCode').val());
	var conNum= $.trim($('#consumerNo').val());
	var finYear= $.trim($('#onYearSelect').val());
	var cooNoname= $.trim($('#consumerName').val()); 
	var isBPL= $.trim($('#povertyLineId').val()); 
	var isBPLNO= $.trim($('#bplNo').val());
	var free =	$.trim($('#free').val()); 

	var payMode= $("input:radio[name='offlineDTO.onlineOfflineCheck']").filter(":checked").val();

	 if(applicantTitle =="" || applicantTitle =='0' || applicantTitle == undefined ){
		 errorList.push(getLocalMessage('water.validation.ApplicantNameTitle'));
	 }
	 if(firstName =="" || firstName == undefined ){
		 errorList.push(getLocalMessage('water.validation.ApplicantFirstName'));
	 }
	 if(lastName == "" || lastName == undefined ){
		 errorList.push(getLocalMessage('water.validation.ApplicantLastName'));
	 }
	 if(applicantMobileNo == "" || applicantMobileNo == undefined){
		 errorList.push(getLocalMessage('water.validation.applicantMobileNo'));
	 }
	 if(villTownCity == "" || villTownCity == undefined){
		 errorList.push(getLocalMessage('water.validation.ApplicantcityVill'));
	 }
	 if(blockName == "" || blockName == undefined){
		 errorList.push(getLocalMessage('water.validation.ApplicantBlockName'));
	 }
	 if(applicantPinCode == "" || applicantPinCode == undefined){
		 errorList.push(getLocalMessage('water.validation.applicantPinCode'));
	 }
	 if(conNum == "" || conNum == undefined){
		 errorList.push(getLocalMessage('water.validation.connectionno'));
	 }
	 if(finYear == "" || finYear =='0' || finYear == undefined){
		 errorList.push(getLocalMessage('water.validation.finYear'));
	 }
	 if(cooNoname == "" || cooNoname == undefined){
		 errorList.push(getLocalMessage('water.validation.ownerfirstname'));
	 }	
	  if(free !='F' )
		  {
		    if(payMode == "" || payMode == undefined){
				 errorList.push(getLocalMessage('water.validation.paymode'));
			 }
		  }
	 
	 if(isBPL == "0" || isBPL == undefined){
		  
		 errorList.push(getLocalMessage('water.validation.isabovepovertyline'));
	 }
	 if(isBPL == "Y" && isBPLNO =='' ){			  
			
		errorList.push(getLocalMessage('water.validation.bplnocantempty'));
	  }
		 	 
	return errorList;	

}

function saveNoDuesCertificateExeForm(element) {
	
	var errorList = [];
	errorList = validateNoDuesExFormData(errorList);
	if (errorList.length == 0) {
	  	  return saveOrUpdateForm(element,"Your application for No Dues Certificate saved successfully!", 'AdminHome.html', 'saveExecutionForm');
          	
	} else {
		$("#NodivSubmit").show();
		displayErrors(errorList);
	}
}




function validateNoDuesExFormData(errorList) {
	 
	var approveBy= $.trim($('#approveBy').val());
	var approveDate= $.trim($('#datepicker').val());
	var noDuesCertiDate= $.trim($('#datepicker2').val());
	 
	 if(approveBy =="" || approveBy == undefined ){
		 errorList.push(getLocalMessage('water.valid.approveBy'));
	 }
	 if(approveDate == "" || approveDate == undefined ){
		 errorList.push(getLocalMessage('water.valid.approveDate'));
	 }
	 if(noDuesCertiDate == "" || noDuesCertiDate == undefined){
		 errorList.push(getLocalMessage('water.valid.dueDate'));
	 }
	 		 	 
	return errorList;	

}
function getNODuesChecklistAndCharges(element)
{
	    var errorList = [];
	    $("#applicantTitle").prop("disabled",false);
		$("#firstName").prop("disabled",false);
		$("#middleName").prop("disabled",false);
		$("#lastName").prop("disabled",false);
		$("#mobileNo").prop("disabled",false);
		$("#emailId").prop("disabled",false);
		$("#gender").prop("disabled",false);
		var isBPL= $.trim($('#povertyLineId').val()); 
		var isBPLNO= $.trim($('#bplNo').val());
		var  fin =$('select#onYearSelect').val();   
		var noOfCopies =  $("#noOfCopies").val();
		   
	    if( fin==null || fin[0] =="-1"   )	    	
		    {
		    	 errorList.push(getLocalMessage('water.validation.finYear'));		    	
		    }	
		if(noOfCopies =='' || noOfCopies =='undefined')	    	
		    {
		    	 errorList.push(getLocalMessage('water.validation.noOfCopies'));		    	
		    }
			
		 if(isBPL == "0" || isBPL == undefined){
			  
			 errorList.push(getLocalMessage('water.validation.isabovepovertyline'));
		 }
		 if(isBPL == "Y" && isBPLNO =='' ){			  				
			errorList.push(getLocalMessage('water.validation.bplnocantempty'));
		  }
		 
	if (errorList.length == 0) {
		
		var	formName =	findClosestElementId(element, 'form');
		var theForm	=	'#'+formName;
		var requestData = {};
		requestData = __serializeForm(theForm);
	    var URL = 'NoDuesCertificateController.html?getCharges';
        var returnData =__doAjaxRequest(URL,'POST',requestData, false);       
        var divName = '#NoDuesCertiForm';
		$(divName).removeClass('ajaxloader');
		$(divName).html(returnData);
		$(divName).show();
		var free=$('#free').val();
		
		if(free=='F'){
			$('#checkListDetails').show();
			$('#chekListChargeId').hide();					
			$('.required-control').next().children().addClass('mandColorClass');			
			}
		else
			{
			
			$("#chargesDiv").show();
			$('#checkListDetails').show();
			$("#payment").show();
			$('#chekListChargeId').hide();										
			}		
		$("#duelist").show();
		$("#finList").show();
		$("#NodivSubmit").show();
       } else {
		
		displayErrors(errorList);
	}
}
 
  function resetDueWaterForm()
  {
	  $('input[type=text]').val('');  
  }
  function searchConnection(element)
  {
  	    var errorList=[];	
  	  
  	    var connectionNo =	$("#consumerNo").val();
  		
  		if(connectionNo =='' || connectionNo ==undefined)	    	
  		    {
  		    	errorList.push('Please Enter Connection No'); 		    	
  		    }	  	
  	 if (errorList.length==0) 
  	 {
  		var theForm	=	'#noDuesCertificate';
  		var requestData = __serializeForm(theForm);	   
  		var URL = 'NoDuesCertificateController.html?' + 'getConnectionDetail';

  		var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
  		
  		if(returnData == "" || returnData == null ||returnData.errorMsg=='exception')
  		{									
  			var URL = $("form").attr('action');	            
  	        _openPopUpForm(URL,"showErrorPage");						
  		}
  		else if(returnData.error==true)
  		{			
  		    errorList.push('Please Enter Vaild Connection No');
  		    displayErrors(errorList);
  		}
  		else
  		 {					
  			$("#consumerName").val(returnData.consumerName);
  			$("#consumerAddress").val(returnData.consumerAddress);
  			$("#waterDues").val(returnData.waterDues);
  			$("#duesAmount").val(returnData.duesAmount);
  			if(returnData.dues == true)
  				{
  				  $('#chekListChargeId').hide();
  				  alert('Please paid Your Water Dues after then Teake No dues certificate');  	  		    
  				}
	  			else
	  			{
	  				$('#chekListChargeId').show();
	  			}
  			  $("#duelist").show(); 
  			  $("#finList").show();
  		  }		
  		}
  		 else 
  		 {				
  			 displayErrors(errorList);			
  		 }
  		 
  }
function displayErrors(errorList) {
	var errMsg = '<button type="button" class="close" onclick="closeErrBox()" aria-label="Close"><span aria-hidden="true">&times;</span></button>';

	errMsg += '<ul>';

	$.each(errorList, function(index) {
		errMsg += '<li>' + errorList[index] + '</li>';
	});

	errMsg += '</ul>';

	$('.msg-error').html(errMsg);
	$(".msg-error").show();
	$("#divSubmit").show();
	return false;
}

function closeErrBox(){
	$('.msg-error').hide();
	
}