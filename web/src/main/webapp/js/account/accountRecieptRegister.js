$(document)
		.ready(
				function() {
							
					$('#PrintButn').click(function() {
					
						$('.error-div').hide();
						var errorList = [];

						var fromDate = $("#fromDateId").val();
						var toDate = $("#toDateId").val();
						var EmployeeListid = $("#EmployeeListid").val();
					
						if (fromDate == "") {
							errorList.push('Please Enter from  Date  ..!!');
					
						}
						if (toDate == "") {
							errorList.push('Please Enter to  Date  ..!!');
					
						}

						if (EmployeeListid == "") {
							errorList.push("Please Select Employee Name ..!! ");
						
						}
						if(fromDate!=null)
							{
							errorList = validatedate(errorList,'fromDateId');
							}
						if(toDate!=null)
						{
						errorList = validatedate(errorList,'toDateId');
						}
						if(errorList.length == 0){
						errorList = dateValidation(errorList,'fromDateId','toDateId');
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
							
							var fromDate1 = $("#fromDateId").val();
							var toDate1 = $("#toDateId").val();
						//	var Transacdate1 = $("#Transacdate").val();
							var EmployeeListid1 = $("#EmployeeListid").val();
							
						//	alert("Transacdate"+EmployeeListid1+EmployeeListid1)
							var theForm = '#frmAccountRecieptReport';
		                    var requestData = __serializeForm(theForm);
							var url ="RecieptRegisterController.html?PrintChallanReceiptReport";
							 requestData = {
								//	"Transacdate" : Transacdate1,
									 "fromDate" : fromDate1,
									 "toDate" : toDate1,
									"EmployeeListid" : EmployeeListid1,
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