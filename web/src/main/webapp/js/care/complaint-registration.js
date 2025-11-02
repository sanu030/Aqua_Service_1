
$(document).ready(function(){

	//$("#hiddenDOCprefix").hide();
	$('.fancybox').fancybox();	

	$(".datepicker").datepicker({
		changeMonth: true,
		changeYear: true
	});
	
	$("#referenceMode option[code='WB']," +
	"#referenceMode option[code='MA']").remove();


	var complaintTypeId= document.getElementById("complaintTypeHidden").value;
	if(complaintTypeId!='')	{
		var id = document.getElementById("Department").value;
		var getAllComplaintTypeByDepartment = "/MainetService/GrievanceDepartmentRegistration.html?findDepartmentComplaintByDepartmentId";
		var _csrf = "${_csrf.token}";
		$('#ComplaintSubType').append('<option value="">Select</option>');

		$.ajax({
			url: getAllComplaintTypeByDepartment,
			type: "POST",
			data: {
				id: id,
				_csrf:_csrf
			},
			success: function(response) {
				$('#ComplaintSubType').empty();
				$('#ComplaintSubType').append('<option value="">Select</option>');
				$.each(response,function(i,item) {
					if(complaintTypeId == item.compId){
						$('#ComplaintSubType')
						.append('<option  value="' + item.compId + '"selected=selected>' + item.complaintDesc +  '</option>');
					}
					else
					{
						$('#ComplaintSubType')
						.append('<option  value="' + item.compId + '">' + item.complaintDesc +  '</option>');
					}
				});
			},
			error: function(xhr,
					errorType,
					exception) {
				var errorMessage = exception ||
				xhr.statusText;
				alert("Error occured :" +
						errorMessage);
			}
		});  

	}


	var getAllLocations = "/MainetService/GrievanceDepartmentRegistration.html?fetchData.html?input=";
	var getAllLocationsByPinCode="/MainetService/GrievanceDepartmentRegistration.html?getAllLocationsByPinCode";
	var getAllLocationsByOrgId="/MainetService/GrievanceDepartmentRegistration.html?getAllLocationsByOrgId";

	$('.district').change(function() {
		if($('.district').val() >0){
			var requestData = {"districtId":$('.district').val()}
			var response = __doAjaxRequest('GrievanceDepartmentRegistration.html?grievanceOrganisations','post',requestData,false,'html');
			
			if(response=="") {
				$('#id_org_div').html('');
				$('#id_org_div').hide();
			} else{
				$('#id_org_div').html(response);
				$('#id_org_div').show();
			}
			
		}else if($('.district').val() == 0){
			$("#orgId option[value!='0']").remove();
			$("#department option[value!='0']").remove();
			$("#complaintType option[value!='0']").remove();
			$("#location option[value!='0']").remove();
		}
	});
	
	
	
	$('#orgId').change(function() {
		if($('#orgId').val() >0){
			var requestData = {"orgId":$('#orgId').val()}
			var response = __doAjaxRequest('GrievanceDepartmentRegistration.html?grievanceDepartments','post',requestData,false,'html');
			
			if(response=="") {
				$('#id_department_div').html('');
				$('#id_department_div').hide();
			} else{
				$('#id_department_div').html(response);
				$('#id_department_div').show();
			}
			
		}else if($('#orgId').val() == 0){
			$("#department option[value!='0']").remove();
			$("#complaintType option[value!='0']").remove();
			$("#location option[value!='0']").remove();
		}
	});
	
	
	$('#departmentComplaint').change(function() {
		if($('#departmentComplaint').val() >0){
			var requestData = {"deptId":$('#departmentComplaint').val(),
								"orgId":null}
			var response = __doAjaxRequest('GrievanceDepartmentRegistration.html?grievanceComplaintTypes','post',requestData,false,'html');
			
			if(response=="") {
				$('#id_complaintType_div').html('');
				$('#id_complaintType_div').hide();
			} else{
				$('#id_complaintType_div').html(response);
				$('#id_complaintType_div').show();
			}
			
			var response = __doAjaxRequest('GrievanceDepartmentRegistration.html?grievanceLocations','post',requestData,false,'html');
			if(response=="") {
				$('#id_location_div').html('');
				$('#id_location_div').hide();
			} else{
				$('#id_location_div').html(response);
				$('#id_location_div').show();
			}
			
			
		}else if($('#departmentComplaint').val() == 0){
			$("#complaintType option[value!='0']").remove();
			$("#location option[value!='0']").remove();
		}
	});

	$("#Pincode2").change(function() {

		var pinCode = document.getElementById("Pincode2").value;
		var _csrf = "${_csrf.token}";
		$.ajax({
			url : getAllLocationsByPinCode,
			type : "POST",
			data : {
				pinCode : pinCode,
				_csrf:_csrf
			},
			success : function(response) {
				if(!$.isEmptyObject(response)){
					var options = $("select#location option").map(function() {return $(this).val();}).get();
					$.each(	response,function(i,item) {
						if(options.indexOf(item.locId.toString()) != -1)
							$('#location').val(item.locId).trigger('chosen:updated');
					});
				}
			},
			error : function(xhr,errorType,exception) {
				var errorMessage = exception|| xhr.statusText;
				alert("Error occured :" +errorMessage);
			}
		});
	});

	$("#MobileNumber").change(function() {
		var mobileNumber =  $("#MobileNumber").val();
		var successCallback = function(response){
			$("#titleId").val(response.titleId);
			$("#FirstName1").val(response.fName);
			$("#MiddleName").val(response.mName);
			$("#LastName1").val(response.lName);
			$("#gender").val(response.gender);
			$("#address").val(response.areaName);
			$("#EmailID").val(response.email);
			$("#Pincode").val(response.pincodeNo);
		}  
		var errorCallback = function(response){
			$("#titleId,#gender").val(0);
			$("#FirstName1,#MiddleName,#LastName1,#address,#EmailID,#Pincode").val("");
		}
		
		if(mobileNumber.length == 10){
			var requestData = {mobileNumber:mobileNumber};
			__doAjaxRequestWithCallback('GrievanceDepartmentRegistration.html?getApplicationDetails','post',requestData,false,'JSON',successCallback,errorCallback);
		}else{
			errorCallback();
		}
	});
	
	
	
});


function resetData(){
	$("#errorDivId").html("");
	var pinCode = document.getElementById("Pincode2").value;
	var _csrf = "${_csrf.token}";
	var getAllLocationsByOrgId="/MainetService/GrievanceDepartmentRegistration.html?getAllLocationsByOrgId";
	$.ajax({
		url : getAllLocationsByOrgId,
		type : "POST",
		data : {
			pinCode : pinCode,
			_csrf:_csrf					    			
		},
		success : function(response) {
			if(!$.isEmptyObject(response))
			{
				$('#locationByPincode').empty();
				$('#locationByPincode').append('<option value="">Select</option>');
				$.each(	response,function(i,item) {
					$('#locationByPincode').append('<option  value="' + item.locId + '">'+ item.locName+ '</option>');
				});
			}


		},
		error : function(xhr,errorType,exception) {
			var errorMessage = exception|| xhr.statusText;
			alert("Error occured :" +errorMessage);
		}
	});
} 

function displayMessageOnError(Msg){

	var	errMsgDiv		=	'.msg-dialog-box';
	var message='';	
	message	+='<p>'+Msg+'</p>';
	$(errMsgDiv).addClass('ok-msg').removeClass('warn-msg'); 
	$(errMsgDiv).html(message);
	$(errMsgDiv).show();
	$('#btnNo').focus();
	showModalBox(errMsgDiv);
}

function displayMessageOnSubmit(){
	var	errMsgDiv		=	'.msg-dialog-box';
	var message='';
	var cls = 'Close';

	message	+='<p>Request submitted successfully.</p>';
	message	+='<p style=\'text-align:center;margin: 5px;\'>'+	
	'<br/><input type=\'button\' value=\''+cls+'\'  id=\'btnNo\' class=\'css_btn \'    '+ 
	' onclick="refreshWorkflowPage()"/>'+	
	'</p>';

	$(errMsgDiv).addClass('ok-msg').removeClass('warn-msg'); 
	$(errMsgDiv).html(message);
	$(errMsgDiv).show();
	$('#btnNo').focus();
	showModalBox(errMsgDiv);
}

function displayErrorsOnPage(errorList) {

	var errMsg = '<button type="button" class="close" onclick="closeOutErrBox()" aria-label="Close"><span aria-hidden="true">&times;</span></button>';
	errMsg += '<ul>';
	$.each(errorList, function(index) {
		errMsg += '<li>' + errorList[index] + '</li>';
	});
	errMsg += '</ul>';
	$('.error-div').html(errMsg);
	$(".error-div").show();
	return false;
}

