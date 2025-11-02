function searchForm(obj) {
	
	var requestData ="";
	var URL = 'PriorBillOutstandingAsOndate.html?getPriorBillOutstandingAsOndate';
    var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
	 document.getElementById("search").disabled = false;
     var curOpenWindow =window.open(returnData,'_blank');
		var timer = setInterval(function() {
			if(curOpenWindow.closed) {
				clearInterval(timer);
				document.getElementById("search").disabled = false; //Enable button on close window Aqua Slowness
			}
		}, 1000);
    	
		
		
}


