$(document).ready(function() {

	prepareTags();
	$("#bulletinBoardId").dataTable({
		"oLanguage" : {
			"sSearch" : ""
		},
		
		"aLengthMenu" : [ [ 5, 10, 15, -1 ], [ 5, 10, 15, "All" ] ],
		"iDisplayLength" : 5,
		"bInfo" : true,
		"lengthChange" : true,
		"aaSorting" : [],
	});

});

function dateTwoDigi(dateMonth){
	
	if(datemonth.length==1){
		 var a = '0'+dateMonth;
		
		return a}
	else{
		return dateMonth;
	}
}

function searchBulletinBoard() {

	var errorList = [];
	errorList = validateForm(errorList);
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		
		var issueDate = $("#issueDate").val();
	var isAdmin = $("#isAdmin").val();

	var requestUrl = "BulletinBoard.html?getBulletinBoardData";
	var requestData = {
		"issueDate" : issueDate
		
	};
	var divName = '.content-page';
	var ajaxResponse = __doAjaxRequest(requestUrl, 'post', requestData, false,
			'json');
	var table = $('#bulletinBoardId').DataTable();
	table.rows().remove().draw();
	$(".warning-div").hide();
	

	var result = [];
	$.each(ajaxResponse, function(index) {
		
		var obj = ajaxResponse[index];
		let bulletinNo = obj.bulletinNo;
	
		var date = new Date(obj.issueDate);
	
		var issueDate = date.toLocaleDateString('en-GB', {
			  day: 'numeric', month: 'short', year: 'numeric'
			}).replace(/ /g, '-');
			
	
		let message = obj.message;
		let moduleName = obj.moduleName;
		let functionName = obj.functionName;
		var bulletinDocuments = obj.bulletinDocument;
		if(bulletinDocuments !=undefined && bulletinDocuments !=null ){
		var bulletinDocument =bulletinDocuments.split("\\").join("\\\\");
	
		var text = "'" + bulletinDocument+ "'";
		
		var link ="'BulletinBoard.html?Download'";
		
		}
		if(link !=undefined && link !=null ){
			
		
		
	   if(isAdmin=='Y'){
		   result.push([ '<div align="center">' + bulletinNo + '</div>',
				'<div align="center">' + issueDate + '</div>',
				'<div align="center">' + message + '</div>',
				'<div align="center">' + moduleName + '</div>',
				'<div align="center">' + functionName + '</div>', 
				'<div align="center"><a title="Edit" class="btn btn-success btn-sm" data-original-title="Edit" '+
				'onclick="editBulletinBoardBybulletinNo('+bulletinNo+');"><i class="fa fa-pencil"></i></a></div>',
				'<div align="center"><a href="javascript:void(0);" onclick="downloadFile('+text+','+link+')"><i class="fa fa-download"></i> Download</a></div>',]); 
				
		   
	   }else{
		   result.push([ '<div align="center">' + bulletinNo + '</div>',
				'<div align="center">' + issueDate + '</div>',
				'<div align="center">' + message + '</div>',
				'<div align="center">' + moduleName + '</div>',
				'<div align="center">' + functionName + '</div>',
				'<div align="center">' + "" + '</div>',
				'<div align="center"><a href="javascript:void(0);" onclick="downloadFile('+text+','+link+')"><i class="fa fa-download"></i> Download</a></div>',]);
	   }
		
		}else{
			if(isAdmin=='Y'){
				   result.push([ '<div align="center">' + bulletinNo + '</div>',
						'<div align="center">' + issueDate + '</div>',
						'<div align="center">' + message + '</div>',
						'<div align="center">' + moduleName + '</div>',
						'<div align="center">' + functionName + '</div>', 
						'<div align="center"><a title="Edit" class="btn btn-success btn-sm" data-original-title="Edit" '+
						'onclick="editBulletinBoardBybulletinNo('+bulletinNo+');"><i class="fa fa-pencil"></i></a></div>',
						'<div align="center"><a href="javascript:void(0);" onclick="downloadFile('+text+','+link+')"></a></div>',]); 
						
				   
			   }else{
				   result.push([ '<div align="center">' + bulletinNo + '</div>',
						'<div align="center">' + issueDate + '</div>',
						'<div align="center">' + message + '</div>',
						'<div align="center">' + moduleName + '</div>',
						'<div align="center">' + functionName + '</div>',
						'<div align="center">' + "" + '</div>',
						'<div align="center"><a href="javascript:void(0);" onclick="downloadFile('+text+','+link+')"></a></div>',]);
			   }
		}
		
		

	});
	table.rows.add(result);
	table.draw();
}
		
	}


function validateForm(errorList) {

	var issueDate = $("#issueDate").val().trim();
	

	if (issueDate == null || issueDate == "0" || issueDate == "") {
		errorList.push(getLocalMessage("Please Enter Issue Date"));
	}
	
	return errorList;
}

	

function addBulletinBoard(element) {

	var URL = 'BulletinBoard.html?addBulletinBoard';
	var divName = '.content-page';
	var ajaxResponse = doAjaxLoading(URL, null, 'html', divName);
	$(divName).removeClass('ajaxloader');
	$(divName).html(ajaxResponse);
}

function resetBulletinForm() {
	addBulletinBoard();
}

function Proceed(element) {
	return saveOrUpdateForm(element,
			getLocalMessage('Form submitted Successfully'),
			'BulletinBoard.html', 'saveform');
	
}

function editBulletinBoardBybulletinNo(bulletinNo) {
	
	var URL = 'BulletinBoard.html?showBulletinBoardDetails';
	var requestData = {
		'bulletinNo' : bulletinNo
		
		
	}
	var divName = '.content-page';
	var ajaxResponse = doAjaxLoading(URL, requestData, 'html', divName);
	$(divName).removeClass('ajaxloader');
	$(divName).html(ajaxResponse);
	 prepareTags();
}
function saveOrUpdate(element) {
	return saveOrUpdateForm(element,
			getLocalMessage('Form submitted Successfully'),
			'BulletinBoard.html', 'saveFormEdit');
	
}


