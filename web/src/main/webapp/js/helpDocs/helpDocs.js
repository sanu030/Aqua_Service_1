function setServiceURL(obj)
{
var deptcode = obj.value;
	
	
	$("#serviceUrl").find('option:gt(0)').remove();
	
	if(deptcode != '0'){
		
		
		var postdata = 'deptcode=' + deptcode;
		
		var json = __doAjaxRequest('HelpDoc.html?serviceList',
				'POST', postdata, false, 'json');
		
	    
		var  optionsAsString='';
		for(var i = 0; i < json.length; i++) {
		    optionsAsString += "<option value='" + json[i].lookUpCode + "'>" + json[i].lookUpCode + "</option>";
		}
		$("#serviceUrl").append( optionsAsString );
	}
}