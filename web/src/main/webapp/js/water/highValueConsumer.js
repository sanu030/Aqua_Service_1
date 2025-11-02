function searchForm(obj) {
	
	var errorList = [];
	var locId = $("#locationId").val();
	
	if(locId==0 || locId==null || locId=="")
	  {
		errorList.push(getLocalMessage("Water.validation.Ward"));
	  }
	
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		$("#errorDiv").hide();
		document.getElementById("search").disabled = false; //Enable button on close window Aqua Slowness
	    var requestData ="&locId="+locId;
		var URL = 'HighValueConsumer.html?GetHighValueConsumerReport';
        var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
        var curOpenWindow = window.open(returnData,'_blank' );
		var timer = setInterval(function() {
			if(curOpenWindow.closed) {
				clearInterval(timer);
				document.getElementById("search").disabled = false; //Enable button on close window Aqua Slowness
			}
		}, 1000);
              
       /* "WardWiseMasterData.html?GetWardWiseMasterDataReport&locId="+locId;
        window.open("WardWiseMasterData.html?GetWardWiseMasterDataReport&locId="+locId,'_blank' );*/
	  }
  }