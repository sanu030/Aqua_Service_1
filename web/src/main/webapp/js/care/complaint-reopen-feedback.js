$(document).ready(function(){

	$('#reopenForm').hide();
	$('#feedbackForm').hide();
	$('#btnDiv2').hide();
	$('#btnDiv3').hide();
	var star = $("#hiddenFeedbackRate").val();
	if(star !='' || star !=null){
		$('#rating-input').val(star);
		$('#hiddenFeedbackRateUpdtaed').val(star);
	} 

	$('#btnReopen').click(function() {
		$('#reopenForm').slideDown( "slow" );
		$('#btnDiv1').hide();
		$('#btnDiv2').show();
	});

	$('#btnFeedBack').click(function() {
		$('#feedbackForm').slideDown( "slow" );
		$('#btnDiv1').hide();
		$('#btnDiv3').show();
	});


	$('.btnCancel').click(function() {
		$('#reopenForm').slideUp( "slow" );
		$('#feedbackForm').slideUp( "slow" );
		$('#btnDiv1').show();
		$('#btnDiv2').hide();
		$('#btnDiv3').hide();
		$('#errorDiv').hide();
		$("#form_grievanceReopen").trigger("reset");
	});
	
	$("#id_complaintList").dataTable(
			{
				"oLanguage" : {
					"sSearch" : ""
				},
				"aLengthMenu" : [ [ 5, 10, 15, -1 ],
						[ 5, 10, 15, "All" ] ],
				"iDisplayLength" : 5,
				"bInfo" : true,
				"lengthChange" : true
			});

});

function searchAndViewComplaint(searchString){
	
	$("#errorDiv").hide();
	searchString = (searchString== null)?$(".searchString").val():searchString;
	var errorList=[];
	if(searchString == undefined || searchString == null || searchString == ""){
		errorList.push(getLocalMessage('care.validator.searchString'));	
	}
	if(errorList.length>0){
		displayErrorsOnPage(errorList);
	}else{
		var divName = '.content-page';
		var requestData = {
				"searchString":searchString,
		};
		var ajaxResponse = doAjaxLoading('GrievanceDepartmentReopen.html?searchGrievance', requestData, 'html',
				divName);
		$(divName).removeClass('ajaxloader');
		$(divName).html(ajaxResponse);
		prepareTags();
	}
}


function reopenComplaint(obj){
	var errorList=[];
	var remark = $('#Remark').val();
	var reopeningReason = $('#reopeningReason').val();
	if(remark != undefined && remark != null)
		remark = remark.trim();
	if(remark == undefined || remark == null || remark == ""){
		errorList.push(getLocalMessage('care.validator.remark'));	
	}
	if(reopeningReason != undefined && reopeningReason != null)
		reopeningReason = reopeningReason.trim();
	if(reopeningReason == undefined || reopeningReason == null || reopeningReason == "" || reopeningReason == "0"){
		errorList.push(getLocalMessage('care.validation.error.reopeningReason'));	
	}
	if(errorList.length>0){
		displayErrorsOnPage(errorList);
	}
	if(errorList.length == 0){
		return saveOrUpdateForm(obj,"", "GrievanceDepartmentReopen.html", 'reopenGrievance');
	}else{
		displayErrorsOnPage(errorList);
	}

}


function submitComplaintFeedbck(obj){
	var errorList=[];
	var remark = $('#feedback').val();
	var ratinginput=$('#rating-input').val();

	if(remark != undefined && remark != null)
		remark = remark.trim();
	if(remark == undefined || remark == null || remark == ""){
		errorList.push(getLocalMessage('care.validator.remark'));	
	}
	if (ratinginput == undefined || ratinginput=='0'|| ratinginput == "") {
		errorList.push(getLocalMessage('care.validator.ratinginput'));
	} 
	if(errorList.length>0){
		displayErrorsOnPage(errorList);
	}
	if(errorList.length == 0){
		return saveOrUpdateForm(obj,"", "GrievanceDepartmentReopen.html", 'grievanceFeedback');
	}else{
		displayErrorsOnPage(errorList);
	}

}

function printContent(el){
	var restorepage = document.body.innerHTML;
	var printcontent = document.getElementById(el).innerHTML;
	document.body.innerHTML = printcontent;
	window.print();
	document.body.innerHTML = restorepage;
}