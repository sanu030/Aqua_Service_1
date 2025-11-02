	function editForm(obj){
		 
		$("#submitBtn").show();
		$('textarea').attr('readonly',false);
		$("#plumberLicNo").attr('readonly','readonly');
		$('input[type=text]').attr('disabled',false);
		$('select').attr("disabled", false);
		$("#tableId").find("input,button,textarea,select").attr("disabled", true); 
		$("#editId").hide();
		
	}
	
	function closeOutErrBox(){
		$('.error-div').hide();
	}
	
	
	function updateWaterReconnectionDetailByDept(element) {
		
       	return saveOrUpdateForm(element,"Your application for Water Reconnection Updated successfully!", 'AdminHome.html', 'saveform');
	}
	
	