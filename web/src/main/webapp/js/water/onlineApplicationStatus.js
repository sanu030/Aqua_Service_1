
function searchForm(obj) {
	
	
		
		 var requestData ='';
		 var URL = 'OnlineApplicationStatus.html?GetOnlineApplicationStatusReport';
	     var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
	     window.open(returnData,'_blank' ); 
		
		
		
	
   

}

