function searchForm(obj) {
	   
	 var requestData ="";
	 var URL = 'NatNapReport.html?GetNatNapReport';
     var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
     window.open(returnData,'_blank' ); 
		
}