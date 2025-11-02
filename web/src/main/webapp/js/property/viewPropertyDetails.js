$(document).ready(function(){	

	var locId=$("#locIdViewData").val();
	if(locId!=null && locId!='' && locId!=undefined && locId>0){
		var result=	getOperationalWardZone($("#orgId").val(),$("#deptId").val(),locId);
		$("#wardZone").html(result);
	}
});


function SearchButton(element) {
		var data = $('#ViewPropertyDetail').serialize();
		var URL = 'ViewPropertyDetail.html?searchData';
		var returnData = __doAjaxRequest(URL, 'POST', data, false);
		$(formDivName).html(returnData);
		reloadGrid('gridViewPropertyDetail');
}

function displayError(errorList){
	var errMsg = '<ul>';
	var errMsg = '<button type="button" class="close" aria-label="Close" src="css/images/close.png" onclick="closeOutErrBox()"><span aria-hidden="true">&times;</span></button><ul>';
	$.each(errorList, function(index) {
		errMsg += '<li><i class="fa fa-exclamation-circle"></i> &nbsp;' + errorList[index] + '</li>';
	});

	errMsg += '</ul>';
	$("#errorDiv").html(errMsg);
	$("#errorDiv").show();
	$("html, body").animate({ scrollTop: 0 }, "slow");
	return false;
}
 
 function ViewAssDetails(bmid){
	 
	 	var data={
	 		"bmIdNo":bmid
	 	};
		var URL='ViewPropertyDetail.html?viewPropDet';
		var returnData=__doAjaxRequest(URL, 'POST', data, false);
		$(formDivName).html(returnData);
}
 
 function BackToDetails(){
	 var data={};
			var URL='ViewPropertyDetail.html?backToPropDet';
			var returnData=__doAjaxRequest(URL, 'POST', data, false);
			$(formDivName).html(returnData);
 }
 
 function BackToSearch(){
	 var data={};
			var URL='ViewPropertyDetail.html?backToSearch';
			var returnData=__doAjaxRequest(URL, 'POST', data, false);
			$(formDivName).html(returnData);
 }
 function Reset(){
	 var data={};
			var URL='ViewPropertyDetail.html?resetViewProp';
			var returnData=__doAjaxRequest(URL, 'POST', data, false);
			$(formDivName).html(returnData);
 }
 