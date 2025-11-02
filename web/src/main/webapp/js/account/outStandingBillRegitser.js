$(document)
		.ready(
				function() {
					$('#PrintButn').click(function() {
						$('.error-div').hide();
						var errorList = [];
						
						var Fromdate = $("#frmdate").val();
						if (Fromdate == "") {
							errorList.push('Please Enter From Date ..!!');
						}
						if (errorList.length > 0) {
							var errorMsg = '<ul>';
								$.each(errorList,function(index) {
													errorMsg += '<li><i class="fa fa-exclamation-circle"></i>&nbsp;'+ errorList[index] + '</li>';
									  });
								errorMsg += '</ul>';
								$('#errorId').html(errorMsg);
								$('#errorDivId').show();
								$('html,body').animate({scrollTop : 0}, 'slow');
							
						} 
						if (errorList.length == 0) 
						{
							var Fromdate1 = $("#frmdate").val();
						//	alert("Transacdate"+EmployeeListid1+EmployeeListid1)
							var theForm = '#frmBillRegisterReport';
		                    var requestData = __serializeForm(theForm);
							var url ="OutstandingBillRegister.html?OutStdBillRegisterReport";
							 requestData = {
									"Fromdate" : Fromdate1,
								};
							//alert(requestData);
							var ajaxResponse = __doAjaxRequest(url, 'POST', requestData, false, 'html');
							 if (ajaxResponse == 'ERROR' && ajaxResponse=="") {
								 var errorList = [];
									errorList.push(getLocalMessage("No records found for selected criteria"));
									$("#viewDishonourDetails").hide();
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
							 }else{
							$('#content').html(ajaxResponse);
							 }
						}
						
						});
					
			
				});


$(document).ready(function() {

	/*$('.hasMyNumber').keyup(function() {
		this.value = this.value.replace(/[^0-9.]/g, '');
		$(this).attr('maxlength', '13');
	});*/
	
	//$('select[id="faYearid"]').val('3');
	//$('select[id="faYearidform"]').val('3');
	
	$(".datepicker").datepicker({
	    dateFormat: 'dd/mm/yy',		
		changeMonth: true,
		changeYear: true,	
		maxDate: '-0d',
	});
	$(".datepicker").datepicker('setDate', new Date()); 
	
});