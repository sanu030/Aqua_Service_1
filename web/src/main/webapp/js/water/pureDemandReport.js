function searchForm(obj) {
	
	var requestData ='';
	var URL = 'PureDemandReport.html?getPureDemandReport';
    var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
    window.open(returnData,'_blank' );
		window.open("PureDemandReport.html?getPureDemandReport","_blank");
		
}


