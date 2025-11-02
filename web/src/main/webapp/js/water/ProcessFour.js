var storageType=['DST','FST','DOH','FOH'];
$('body').on('focus',".removeSpecialCharacter", function(){
	$('.removeSpecialCharacter').keyup(function (e) { 
		this.value = this.value.replace(/[^A-Z0-9_ ]+/i, '');
	});
});	
$('body').on('focus',".hasNumber", function(){
	$('.hasNumber').keyup(function (e) { 
		 this.value = this.value.replace(/[^0-9]/g,'');
	});
});	


$(document).ready(function() {
	$(".datepicker").datepicker({
 		dateFormat: 'dd/mm/yy', 
		changeMonth: true,
		changeYear: true
		/*maxDate: '-0d',
		yearRange: "-100:-0"*/
	});
	
	jQuery('.hasDecimalWithNegative').keyup(function () { 
	    this.value = this.value.replace(/[^0-9\.-]/g,'');
	});
	
	reOrderTabIdMisuse('.misuseClass');	
	reOrderTabIdSequence('.residentialReq0','0');
	reOrderTabIdSequenceCom('.commercialReq0','0'); 
	reOrderTabIdSequenceStorage('.residentialReqStorage0','0');	
	reOrderTabIdSequenceComStorage('.commercialReqStorage0','0');
	
	var radioValuemis = $("input[name='processFourDTO.misusewater']:checked").val();
	if(radioValuemis==='Y'){
		$("#misuseDiv").show();
	}else{
		$("#misuseDiv").hide();
	}
	
	$(".misuseclasss").click(function() {
		var radioValueSel = $("input[name='processFourDTO.misusewater']:checked").val();
		if(radioValueSel==='Y'){
			$("#misuseDiv").show();
		}else{
			$("#misuseDiv").hide();
		}
	});
	
	
	var radioValuefraud = $("input[name='processFourDTO.fraudulentwater']:checked").val();
	if(radioValuefraud==='Y'){
		$("#fraudDiv").show();
	}else{
		$("#fraudDiv").hide();
	}
	
	$(".fraudClass").click(function() {
		var radioValueSel = $("input[name='processFourDTO.fraudulentwater']:checked").val();
		if(radioValueSel==='Y'){
			$("#fraudDiv").show();
		}else{
			$("#fraudDiv").hide();
		}
	});

	yearLength();
	
	if($("#totalPipeLength").val() != "" || $("#totalPipeLength").val() != null){
	$("#totalLength").val($("#totalPipeLength").val());
	}else{
		$("#totalLength").val(0);	
	}
	calculatecomLPD();
	calTotalResidential();
	calTotalCommecial();	
	calTotalResidentialStorage();
	calTotalCommecialStorage();
	calResAndComtotal();
	calResAndComtotalStorage();			
	$("#comments").val("OK")
});

function splitSize(){
	var size = $("#suggSizeOfConn").val();
	if(size != undefined && size!="" && size.includes("*")){
		var Size = $("#suggSizeOfConn").val().split("*");
		$("#szConn").val(Size[0]);
		$("#szInternalLine").val(Size[1]);
		$("#szMeter").val(Size[2]);  				
	}
}

function adcrView(){	
	var appId = $('#appId').val();
	var requestData = {
		'applicationNumber' : appId
	}
	var returnData = __doAjaxRequest('ADCRDocumentViewController.html?getDocumentDetails', 'POST', requestData,false, 'html');
	openPopupWithResponse(returnData);
}

function yearLength(){
	var frmdateFields = $('.dateClass');
	frmdateFields.each(function () {    	
            var fieldValue = $(this).val();
            if (fieldValue.length > 10) {
                    $(this).val(fieldValue.substr(0, 10));
            }
    })
}


function addResidential(mainIndex){
	
	var content =	$("#residentialCal"+mainIndex).find('tr:eq(1)').clone();
	content.find("select").val('0');
	content.find("input:text").val('');
	content.find("input:hidden:eq(0)").val('');
	content.find("input:text:eq(1)").val('');
	content.find("td:eq(4)").html('');
	content.find("td:eq(5)").html('');
	content.find("td:eq(6)").html('');
	content.find("td:eq(7)").html('');
	content.find("td:eq(8)").html('');
	$("#residentialCal"+mainIndex).append(content);
	reOrderTabIdSequence('.residentialReq'+mainIndex,mainIndex);  
	calculateDiameter();
}

function addCommerial(mainIndex){
	
	var content =	$("#commercialCal"+mainIndex).find('tr:eq(1)').clone();
	content.find("select").val('0');
	content.find("input:text").val('');
	content.find("input:hidden:eq(0)").val('');
	content.find("input:text:eq(1)").val('');
	content.find("td:eq(4)").html('');
	content.find("td:eq(5)").html('');
	content.find("td:eq(6)").html('');
	content.find("td:eq(7)").html('');
	content.find("td:eq(8)").html('');
	$("#commercialCal"+mainIndex).append(content);
	reOrderTabIdSequenceCom('.commercialReq'+mainIndex,mainIndex);  
	calculateDiameter();
}


function reOrderTabIdSequence(classNameFirst,mainIndex) {
	
	var utp=1;
		$(classNameFirst).each(function(i) {
				 utp=utp+i+mainIndex*3;	
			if(i>0){
				utp=2;
				utp=utp+i*6;
			}
			$(this).closest("tr").attr("id", "resrow" + mainIndex+(i));
			   $(this).find("select:eq(0)").attr("id", "resUsage"+utp).attr("name",  "processFourDTO.requirementCalRes[" + (mainIndex) + "].floor[" + (i) + "].usage1");
			   $(this).find("select:eq(1)").attr("id", "resUsage" +(utp+1)).attr("name",  "processFourDTO.requirementCalRes[" + (mainIndex) + "].floor[" + (i) + "].usage2");
			   $(this).find("select:eq(2)").attr("id", "resnoOfInput" +mainIndex+(i)).attr("name", "processFourDTO.requirementCalRes[" + (mainIndex) + "].floor[" + (i) + "].noOfInput").attr("onchange", "getInputFields(" +mainIndex+","+(i) + ")");
			   $(this).find("input:hidden:eq(1)").attr("id", "restotalPerson"+mainIndex+(i)).attr("name","processFourDTO.requirementCalRes[" + (mainIndex) + "].floor[" + (i) + "].totalPersons");
			   $(this).find("input:text:eq(0)").attr("id", "resfloor"+mainIndex+(i)).attr("name", "processFourDTO.requirementCalRes[" + (mainIndex) + "].floor[" + (i) + "].floor");
			   var count=0;
			   
			   $(this).find('td').eq(4).find("input").each(function() {
				   count++;
			   });
			   $(this).find('td').eq(5).find("input").each(function() {
				   count++;
			   });
			   $(this).find('td').eq(6).find("input").each(function() {
				   count++;
			   });
			   $(this).find('td').eq(8).find("input").each(function() {
				   count++;
			   });	
			   count= count+1;
			   $(this).find("input:text:eq("+count+")").attr("id", "restotal"+mainIndex+(i)).attr("name", "processFourDTO.requirementCalRes[" + (mainIndex) + "].floor[" + (i) + "].total");
			   
			   $(this).find('td').eq(4).attr("id","resnoOfFloorWR"+mainIndex+(i));
			   $(this).find('td').eq(5).attr("id","resnoOfFlatsWR"+mainIndex+(i));
			   $(this).find('td').eq(6).attr("id","inputWR"+mainIndex+(i));
			   $(this).find('td').eq(7).attr("id","inputLPCDWR"+mainIndex+(i));
			   $(this).find('td').eq(8).attr("id","inputSubTotalWR"+mainIndex+(i));
			   $(this).find("a:eq(0)").attr("id", "deleteResidential"+mainIndex+i);
			   $(this).find("input:hidden:eq(2)").attr("id", "resdomesticOHWT"+mainIndex+(i)).attr("name","processFourDTO.requirementCalRes[" + (mainIndex) + "].floor[" + (i) + "].domesticOHWT");
			   $(this).find("input:hidden:eq(3)").attr("id", "resflushingOHWT"+mainIndex+(i)).attr("name","processFourDTO.requirementCalRes[" + (mainIndex) + "].floor[" + (i) + "].flushingOHWT");
			   $(this).find("input:hidden:eq(4)").attr("id", "resdomesticUGST"+mainIndex+(i)).attr("name","processFourDTO.requirementCalRes[" + (mainIndex) + "].floor[" + (i) + "].domesticUGST");
			   $(this).find("input:hidden:eq(5)").attr("id", "resflushingUGST"+mainIndex+(i)).attr("name","processFourDTO.requirementCalRes[" + (mainIndex) + "].floor[" + (i) + "].flushingUGST");			   
			   $(this).find("#deleteResidential"+mainIndex+i).attr("onclick", "removeResidential(" +mainIndex+","+(i) + ")");
		});
		
}




function reOrderTabIdSequenceCom(classNameSecond,mainIndex) {
	
	var utpCom=1;
		$(classNameSecond).each(function(i) {
				 utpCom=utpCom+i+mainIndex*3;	
			if(i>0){
				utpCom=2;
				utpCom=utpCom+i*6;
			}
			$(this).closest("tr").attr("id", "comrow" + mainIndex+(i));
			   $(this).find("select:eq(0)").attr("id", "comUsage"+utpCom).attr("name",  "processFourDTO.requirementCalCom[" + (mainIndex) + "].floor[" + (i) + "].usage1");
			   $(this).find("select:eq(1)").attr("id", "comUsage" +(utpCom+1)).attr("name",  "processFourDTO.requirementCalCom[" + (mainIndex) + "].floor[" + (i) + "].usage2");
			   $(this).find("select:eq(2)").attr("id", "comnoOfInput" +mainIndex+(i)).attr("name", "processFourDTO.requirementCalCom[" + (mainIndex) + "].floor[" + (i) + "].noOfInput").attr("onchange", "getInputFieldsCom(" +mainIndex+","+(i) + ")");
			   $(this).find("input:hidden:eq(1)").attr("id", "comtotalPerson"+mainIndex+(i)).attr("name","processFourDTO.requirementCalCom[" + (mainIndex) + "].floor[" + (i) + "].totalPersons");
			   $(this).find("input:text:eq(0)").attr("id", "comfloor"+mainIndex+(i)).attr("name", "processFourDTO.requirementCalCom[" + (mainIndex) + "].floor[" + (i) + "].floor");
			   var count=0;
			   $(this).find('td').eq(4).find("input").each(function() {
				   count++;
			   });
			   $(this).find('td').eq(5).find("input").each(function() {
				   count++;
			   });
			   $(this).find('td').eq(6).find("input").each(function() {
				   count++;
			   });
			   $(this).find('td').eq(8).find("input").each(function() {
				   count++;
			   });	  
			   count= count+1;
			   $(this).find("input:text:eq("+count+")").attr("id", "comtotal"+mainIndex+(i)).attr("name", "processFourDTO.requirementCalCom[" + (mainIndex) + "].floor[" + (i) + "].total");
			   $(this).find('td').eq(4).attr("id","comnoOfFloorWR"+mainIndex+(i));
			   $(this).find('td').eq(5).attr("id","comnoOfFlatsWR"+mainIndex+(i));
			   $(this).find('td').eq(6).attr("id","comInputWR"+mainIndex+(i));
			   $(this).find('td').eq(7).attr("id","comInputLPCDWR"+mainIndex+(i));
			   $(this).find('td').eq(8).attr("id","comInputSubTotalWR"+mainIndex+(i));
			   $(this).find("a:eq(0)").attr("id", "deleteCommercial"+mainIndex+i);
			   $(this).find("input:hidden:eq(2)").attr("id", "comdomesticOHWT"+mainIndex+(i)).attr("name","processFourDTO.requirementCalCom[" + (mainIndex) + "].floor[" + (i) + "].domesticOHWT");
			   $(this).find("input:hidden:eq(3)").attr("id", "comflushingOHWT"+mainIndex+(i)).attr("name","processFourDTO.requirementCalCom[" + (mainIndex) + "].floor[" + (i) + "].flushingOHWT");
			   $(this).find("input:hidden:eq(4)").attr("id", "comdomesticUGST"+mainIndex+(i)).attr("name","processFourDTO.requirementCalCom[" + (mainIndex) + "].floor[" + (i) + "].domesticUGST");
			   $(this).find("input:hidden:eq(5)").attr("id", "comflushingUGST"+mainIndex+(i)).attr("name","processFourDTO.requirementCalCom[" + (mainIndex) + "].floor[" + (i) + "].flushingUGST");		
			   $(this).find("#deleteCommercial"+mainIndex+i).attr("onclick", "removeCommerial(" +mainIndex+","+(i) + ")");
		});
}


function removeResidential(mainindex,index){
	
	$("#resrow"+mainindex+index).remove();
	reOrderTabIdSequence('.residentialReq'+mainindex,mainindex);  
	calTotalResidential();
	calResAndComtotal();
}
function removeCommerial(mainindex,index){
	
	$("#comrow"+mainindex+index).remove();
	reOrderTabIdSequenceCom('.commercialReq'+mainindex,mainindex);  
	calTotalCommecial();
  	calResAndComtotal();
}

function getInputFields(buildingIndex,index){
	
	var values= $("#resnoOfInput"+buildingIndex+index).val();
	 var row= '';
	 var lpcd='';
	 var subtotal='';
	 var flat='';
	 var floor='';
	 var count=0;
		$(values).each(function( index1,val ) {
			if(val!='0'){
			floor+= '<input type="text" class="form-control hasNumber" name="processFourDTO.requirementCalRes['+buildingIndex+'].floor['+index+'].inputNo['+count+'].noOfFloor" id="resnoOfFloor'+buildingIndex+index+count+'" value="0"  onblur="fetchWaterRequirement('+buildingIndex+','+index+');" ></input>';
			flat+= '<input type="text" class="form-control hasNumber" name="processFourDTO.requirementCalRes['+buildingIndex+'].floor['+index+'].inputNo['+count+'].noOfFlats" id="resnoOfFlats'+buildingIndex+index+count+'" value="0"  onblur="fetchWaterRequirement('+buildingIndex+','+index+');" ></input>';	
			row+= '<input type="text" class="form-control hasNumber" name="processFourDTO.requirementCalRes['+buildingIndex+'].floor['+index+'].inputNo['+count+'].input" id="input'+buildingIndex+index+count+'" value="0"  onblur="fetchWaterRequirement('+buildingIndex+','+index+');" ></input>';
			lpcd+= '<select type="text" class="form-control hasNumber" name="processFourDTO.requirementCalRes['+buildingIndex+'].floor['+index+'].inputNo['+count+'].inputLPCD" id="inputLPCD'+buildingIndex+index+count+'" value="0"  onchange="fetchWaterRequirement('+buildingIndex+','+index+');"><option value="0">select</option><option value="20">20</option><option value="45">45</option><option value="90">90</option><option value="135">135</option><option value="150">150</option></select>';	
			subtotal+= '<input type="text" class="form-control hasNumber" name="processFourDTO.requirementCalRes['+buildingIndex+'].floor['+index+'].inputNo['+count+'].subTotal" id="inputSubTotal'+buildingIndex+index+count+'" value="0" readOnly="true"></input>';
			count++;
			}
			});
		row+='';
		flat+='';
		floor+='';
		lpcd+='';
	 $("#resnoOfFloorWR"+buildingIndex+index).html(floor);
	 $("#resnoOfFlatsWR"+buildingIndex+index).html(flat);
	 $("#inputWR"+buildingIndex+index).html(row);
	 $("#inputLPCDWR"+buildingIndex+index).html(lpcd);
	 $("#inputSubTotalWR"+buildingIndex+index).html(subtotal);
}


function getInputFieldsCom(buildingIndex,index){
	
	var values= $("#comnoOfInput"+buildingIndex+index).val();
	 var row= '';
	 var lpcd='';
	 var subtotal='';
	 var flat='';
	 var floor='';
	 var count=0;
		$(values).each(function( index1,val ) {
			if(val!='0'){
			floor+= '<input type="text" class="form-control hasNumber" name="processFourDTO.requirementCalCom['+buildingIndex+'].floor['+index+'].inputNo['+count+'].noOfFloor" id="comnoOfFloor'+buildingIndex+index+count+'" value="0"  onblur="fetchWaterRequirementCom('+buildingIndex+','+index+');" ></input>';
			flat+= '<input type="text" class="form-control hasNumber" name="processFourDTO.requirementCalCom['+buildingIndex+'].floor['+index+'].inputNo['+count+'].noOfFlats" id="comnoOfFlats'+buildingIndex+index+count+'" value="0"  onblur="fetchWaterRequirementCom('+buildingIndex+','+index+');" ></input>';
			row+= '<input type="text" class="form-control hasNumber" name="processFourDTO.requirementCalCom['+buildingIndex+'].floor['+index+'].inputNo['+count+'].input" id="comInput'+buildingIndex+index+count+'" value="0" onblur="fetchWaterRequirementCom('+buildingIndex+','+index+');"></input>';
			lpcd+= '<select type="text" class="form-control hasNumber" name="processFourDTO.requirementCalCom['+buildingIndex+'].floor['+index+'].inputNo['+count+'].inputLPCD" id="comInputLPCD'+buildingIndex+index+count+'" value="0"  onchange="fetchWaterRequirementCom('+buildingIndex+','+index+');"><option value="0">select</option><option value="0">0</option><option value="15">15</option><option value="20">20</option><option value="25">25</option><option value="30">30</option><option value="45">45</option><option value="70">70</option><option value="90">90</option><option value="135">135</option><option value="180">180</option><option value="225">225</option><option value="270">270</option><option value="320">320</option><option value="340">340</option><option value="450">450</option></select>';	
			subtotal+= '<input type="text" class="form-control hasNumber" name="processFourDTO.requirementCalCom['+buildingIndex+'].floor['+index+'].inputNo['+count+'].subTotal" id="comInputSubTotal'+buildingIndex+index+count+'" value="0" readOnly="true"></input>';
			count++;
			}
			});
		row+='';
		flat+='';
		floor+='';
		lpcd+='';
	 $("#comnoOfFloorWR"+buildingIndex+index).html(floor);
	 $("#comnoOfFlatsWR"+buildingIndex+index).html(flat);
	 $("#comInputWR"+buildingIndex+index).html(row);
	 $("#comInputLPCDWR"+buildingIndex+index).html(lpcd);
	 $("#comInputSubTotalWR"+buildingIndex+index).html(subtotal);
}

function fetchWaterRequirement(mainindex,index){
	
	var returnData=0;
	var callBrms= true;
	  	var map =   new Map(); 
	  	var values= $("#resnoOfInput"+mainindex+index).val();
		$(values).each(function( index1,val ) {
		
			var inval =0 ;
			var inLPCD= $("#inputLPCD"+mainindex+index+index1).val();
			if($("#slumNonSlum").val() != 'S'){
			var floor =$("#resnoOfFloor"+mainindex+index+index1).val();
			var flats =  $("#resnoOfFlats"+mainindex+index+index1).val();
			
			if(!(floor==='' || floor===undefined || flats==='' || flats===undefined )){
				inval = Math.round(floor * flats);
				$("#input"+mainindex+index+index1).val(inval);
			}			
			//var inval=$("#input"+mainindex+index+index1).val();
			
			}else{
			inval=$("#input"+mainindex+index+index1).val();
			}
			if(inval==0 || inval===undefined || inval===null || inLPCD ===undefined){
				callBrms=false;
			}
			map[val] = $("#input"+mainindex+index+index1).val()+"_"+inLPCD;
		});
		
		if(callBrms){
	  	var usage1=$('select[name="processFourDTO.requirementCalRes['+mainindex+'].floor['+index+'].usage1"]').find(":selected").val();
	  	var usage2=$('select[name="processFourDTO.requirementCalRes['+mainindex+'].floor['+index+'].usage2"]').find(":selected").val();
	  	var requestData = {
				"type":'Residential',
				"usage1":usage1,
				"usage2":usage2,
				"inputMap":JSON.stringify(map)
		};
	  	var URL = 'ProcessFour.html?getWaterRequirement';
	  	var	 ajaxResponse =__doAjaxRequest(URL,'POST',requestData, false,'json');
	  var size = Object.keys(ajaxResponse).length;
	  
	  var count = 1;
	  var slumKey=null;
	  
	 	$.each( ajaxResponse, function( key, value ) {
	 		if(size !=count ){
	 			if (key =="DOHWT"){$("#resdomesticOHWT"+mainindex+index).val(value);}
		 		else if (key =="FOHWT"){$("#resflushingOHWT"+mainindex+index).val(value);}
		 		else if (key =="DUGST"){$("#resdomesticUGST"+mainindex+index).val(value);}
		 		else if (key =="FUGST"){$("#resflushingUGST"+mainindex+index).val(value);}
		 		else{	 			
	 			$("#inputSubTotal"+mainindex+index+(count-1)).val(value);	
	 			$("#restotal"+mainindex+index).val(value);//For Slum Connection
		 		}
	 		}else{
	 			if(size==1){
	 				$("#inputSubTotal"+mainindex+index+(count-1)).val(value);	 
	 			}
		 		if(key =='-100'){
		 			$("#totalLPD").val(value);
		 			slumKey=key;
		 			//SlumSecurityDeposit('Residential',index);
		 		}else if (key =="DOHWT"){$("#resdomesticOHWT"+mainindex+index).val(value);}
		 		else if (key =="FOHWT"){$("#resflushingOHWT"+mainindex+index).val(value);}
		 		else if (key =="DUGST"){$("#resdomesticUGST"+mainindex+index).val(value);}
		 		else if (key =="FUGST"){$("#resflushingUGST"+mainindex+index).val(value);}
		 		else{
		 			$("#restotalPerson"+mainindex+index).val(key);
			  		$("#restotal"+mainindex+index).val(value);
		 		}
	 		}
	 		count++;
	  	});
		}else{
		  	$("#restotal"+mainindex+index).val(returnData);	
		  	$("#restotalPerson"+mainindex+index).val(returnData);
		}
		
		calTotalResidential();
		calResAndComtotal();
		calStorageResidential();
		calStorageTotalResAndCom();
		
		if(slumKey=='-100'){
		SlumSecurityDeposit('Residential',index);
		}
}

function fetchWaterRequirementCom(mainindex,index){
	
	var returnData=0;
	var callBrms= true;
	  	var map = new Object(); 
	  	var values= $("#comnoOfInput"+mainindex+index).val();
		$(values).each(function( index1,val ) {
			var inval =0 ;
			var inLPCD= $("#comInputLPCD"+mainindex+index+index1).val();
			if($("#slumNonSlum").val() != 'S'){
			var floor =$("#comnoOfFloor"+mainindex+index+index1).val();
			var flats =  $("#comnoOfFlats"+mainindex+index+index1).val();
			var inval =0 ;
			
			if(!(floor==='' || floor===undefined || flats==='' || flats===undefined )){
				inval = Math.round(floor * flats);
				$("#comInput"+mainindex+index+index1).val(inval);
			}
			}else{
				inval=$("#comInput"+mainindex+index+index1).val();	
			}
			//var inval=$("#comInput"+mainindex+index+index1).val();
			
			if(inval==='' || inval===undefined || inval===null|| inLPCD ===undefined){
				callBrms=false;
			}
			map[val] = $("#comInput"+mainindex+index+index1).val()+"_"+inLPCD;
		});
		
		if(callBrms){
	  	var usage1=$('select[name="processFourDTO.requirementCalCom['+mainindex+'].floor['+index+'].usage1"]').find(":selected").val();
	  	var usage2=$('select[name="processFourDTO.requirementCalCom['+mainindex+'].floor['+index+'].usage2"]').find(":selected").val();
	  	var requestData = {
				"type":'Commercial',
				"usage1":usage1,
				"usage2":usage2,
				"inputMap":JSON.stringify(map)
		};
	  	var URL = 'ProcessFour.html?getWaterRequirement';
	  	var	 ajaxResponse =__doAjaxRequest(URL,'POST',requestData, false,'json');
	  	 var size = Object.keys(ajaxResponse).length;
	  	 var slumKey=null;
		  var count = 1 ;
		  	$.each(ajaxResponse, function(key, value) {
			if (size != count) {
				if (key =="DOHWT"){$("#comdomesticOHWT"+mainindex+index).val(value);}
		 		else if (key =="FOHWT"){$("#comflushingOHWT"+mainindex+index).val(value);}
		 		else if (key =="DUGST"){$("#comdomesticUGST"+mainindex+index).val(value);}
		 		else if (key =="FUGST"){$("#comflushingUGST"+mainindex+index).val(value);}
		 		else{
				$("#comInputSubTotal" + mainindex + index + (count - 1)).val(value);
				$("#comtotal"+mainindex+index).val(value);//For Slum Connection
		 		}
			} else {
				if(size==1){
	 				$("#comInputSubTotal"+mainindex+index+(count-1)).val(value);	 
	 			}
				if (key == '-100') {					
					$("#totalLPD").val(value);
					slumKey=key;					
				}else if (key =="DOHWT"){$("#comdomesticOHWT"+mainindex+index).val(value);}
		 		else if (key =="FOHWT"){$("#comflushingOHWT"+mainindex+index).val(value);}
		 		else if (key =="DUGST"){$("#comdomesticUGST"+mainindex+index).val(value);}
		 		else if (key =="FUGST"){$("#comflushingUGST"+mainindex+index).val(value);}
		 		else{
					$("#comtotalPerson" + mainindex + index).val(key);
					$("#comtotal" + mainindex + index).val(value);
				}
			}
			count++;
		});
		}else{
		  	$("#comtotal"+mainindex+index).val(returnData);	
		  	$("#comtotalPerson"+mainindex+index).val(returnData);
		}
	  	calTotalCommecial();
	  	calResAndComtotal();
	  	calStorageCommercial();
	  	calStorageTotalResAndCom();
		if(slumKey=='-100'){
			SlumSecurityDeposit('Commercial', index);
			}
}

function calTotalResidential(){
	
	var finalTotal=0;
		var data=$(".totalResidential");
		for(var i = 0; i < data.length; i++){
			var total= $(data[i]).val();
			if(total =='' || total === undefined){
				total =0;
			}
			finalTotal=+finalTotal + +total;
		}
		
	$("#totalResidentialReq").val(finalTotal);
	/*$("#resiquntinlpd").val(finalTotal);*/
}
function calTotalCommecial(){
	var finalTotal=0;
		var data=$(".totalCommercial");
		for(var i = 0; i < data.length; i++){
			var total= $(data[i]).val();
			if(total =='' || total === undefined){
				total =0;
			}
			finalTotal=+finalTotal + +total;
		}
	$("#totalCommercialReq").val(finalTotal);
}
function calResAndComtotal(){
	var resTotal = $("#totalResidentialReq").val();
	var comTotal = $("#totalCommercialReq").val();
	if (resTotal == 'NaN') {
		resTotal = 0;
	}
	if (comTotal == 'NaN') {
		comTotal = 0;
	}
	$("#totalCommercialandResidential").val(+resTotal+ +comTotal);
}
function calStorageResidential(){
	/*
	var finalTotal=0;
		var data=$(".totalPersonResidential");
		for(var i = 0; i < data.length; i++){
			finalTotal=+finalTotal + +$(data[i]).val();
		}
	var requestData = {
			"type":'Residential',
			"persons":finalTotal,
	};
  	var URL = 'ProcessFour.html?getStorage';
  	var	 ajaxResponse =__doAjaxRequest(URL,'POST',requestData, false,'json');
	$.each( ajaxResponse, function( key, value ) {
  		$("#res"+key).val(value);
  	});*/
	
	var totalDOHWT = 0;
	var totalFOHWT = 0;
	var totalDUGST = 0;
	var totalFUGST = 0;
	var DOHWT=$(".resdomesticOHWT");
	var FOHWT=$(".resflushingOHWT");
	var DUGST=$(".resdomesticUGST");
	var FUGST=$(".resflushingUGST");
	for(var i = 0; i < DOHWT.length; i++){
		totalDOHWT=+totalDOHWT + +$(DOHWT[i]).val();
		totalFOHWT=+totalFOHWT + +$(FOHWT[i]).val();
		totalDUGST=+totalDUGST + +$(DUGST[i]).val();
		totalFUGST=+totalFUGST + +$(FUGST[i]).val();
	}
	$("#resDOH").val(totalDOHWT);
	$("#resFOH").val(totalFOHWT);
	$("#resDST").val(totalDUGST);
	$("#resFST").val(totalFUGST);
	
}
function calStorageCommercial(){
/*	var finalTotal=0;
		var data=$(".totalPersonCommercial");
		for(var i = 0; i < data.length; i++){
			finalTotal=+finalTotal + +$(data[i]).val();
		}
	var requestData = {
			"type":'Commercial',
			"persons":finalTotal,
	};
  	var URL = 'ProcessFour.html?getStorage';
  	var	 ajaxResponse =__doAjaxRequest(URL,'POST',requestData, false,'json');
  	$.each( ajaxResponse, function( key, value ) {
  		$("#com"+key).val(value);
  	});*/
	
	var totalDOHWT = 0;
	var totalFOHWT = 0;
	var totalDUGST = 0;
	var totalFUGST = 0;
	var DOHWT=$(".comdomesticOHWT");
	var FOHWT=$(".comflushingOHWT");
	var DUGST=$(".comdomesticUGST");
	var FUGST=$(".comflushingUGST");
	for(var i = 0; i < DOHWT.length; i++){
		totalDOHWT=+totalDOHWT + +$(DOHWT[i]).val();
		totalFOHWT=+totalFOHWT + +$(FOHWT[i]).val();
		totalDUGST=+totalDUGST + +$(DUGST[i]).val();
		totalFUGST=+totalFUGST + +$(FUGST[i]).val();
	}
	$("#comDOH").val(totalDOHWT);
	$("#comFOH").val(totalFOHWT);
	$("#comDST").val(totalDUGST);
	$("#comFST").val(totalFUGST);
}
function calStorageTotalResAndCom(){
	var totalRes=0;
	var totalCom=0;
	$.each( storageType, function( key, value ) {
		$("#total"+value).val(+$("#com"+value).val() + +$("#res"+value).val());
		totalRes+= +$("#res"+value).val();
		totalCom+= +$("#com"+value).val();
	});
	$("#totalDSTFST").val(+$("#totalDST").val()+ +$("#totalFST").val());
	$("#totalDOHFOH").val(+$("#totalDOH").val()+ +$("#totalFOH").val());
	//$("#resiquntinlpd").val(totalRes);
	$("#totalComReq").val(totalCom);
}

function refreshWaterReqCal(type){
	
	var amount=0;
	var buildingno;
	if('R'===type){
		buildingno=$("#resBuildingNo").val();
	}else if('C'===type){
		buildingno=$("#comBuildingNo").val();
	}
	var requestData = {
			"buildingNo":buildingno,
			"type":type
	};
  	var URL = 'ProcessFour.html?showBuildingNos';
  	var	 ajaxResponse =__doAjaxRequest(URL,'POST',requestData, false);
  	if('R'===type){
  		$("#residentialWaterREq").html(ajaxResponse);
  		var count=$('#resBuildingNo option:selected').attr('code');
  		for(var i=0;i<count;i++){
  		reOrderTabIdSequence('.residentialReq'+i,i);  
  		}
	}else if('C'===type){
		$("#commercialWaterREq").html(ajaxResponse);
		var count=$('#comBuildingNo option:selected').attr('code');
		for(var i=0;i<count;i++){
		reOrderTabIdSequenceCom('.commercialReq'+i,i); 
		}
	}
  	
	
}

function addMisuse(){
	
	$(".datepicker").datepicker("destroy");
	var content =	$("#misuse").find('tr:eq(1)').clone();
	content.find("select").val('0');
	content.find("input:text").val('');
	$("#misuse").append(content);
	reOrderTabIdMisuse('.misuseClass');  
	
	$('.datepicker').datepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		changeYear : true
	});
}
function reOrderTabIdMisuse(classNameSecond) {
	
		$(classNameSecond).each(function(i) {
			$(this).closest("tr").attr("id", "misuserow" +(i));
			 $(this).find("p:eq(0)").attr("id", "srno"+i).html(i+1);
			   
			   $(this).find("input:text:eq(0)").attr("id", "misuseCcn"+(i)).attr("name", "processFourDTO.misuse[" + (i) + "].misuseCcn").attr("onblur", "getConnectionDetails("+(i) + ")");
			   $(this).find("input:text:eq(1)").attr("id", "misuseConnsize"+(i)).attr("name", "processFourDTO.misuse[" + (i) + "].misuseConnsize");
			   $(this).find("input:text:eq(2)").attr("id", "misuseMrbfolio"+(i)).attr("name", "processFourDTO.misuse[" + (i) + "].misuseMrbfolio");
			   $(this).find("input:text:eq(3)").attr("id", "misuseUsepermit"+(i)).attr("name", "processFourDTO.misuse[" + (i) + "].misuseUsepermit");
			   $(this).find("input:text:eq(4)").attr("id", "misuseConsump"+(i)).attr("name", "processFourDTO.misuse[" + (i) + "].misuseConsump");
			   $(this).find("input:text:eq(5)").attr("id", "fromDate"+(i)).attr("name", "processFourDTO.misuse[" + (i) + "].fromDate");
			   $(this).find("input:text:eq(6)").attr("id", "toDate"+(i)).attr("name", "processFourDTO.misuse[" + (i) + "].toDate");					   			   
			   $(this).find("input:text:eq(7)").attr("id", "misuseWcr"+i).attr("name",  "processFourDTO.misuse[" + (i) + "].misuseWcr");
			   $(this).find("input:text:eq(8)").attr("id", "misuseWcrProposed"+i).attr("name",  "processFourDTO.misuse[" + (i) + "].misuseWcrProposed");			   
			   $(this).find("input:text:eq(9)").attr("id", "misuseApprate"+(i)).attr("name", "processFourDTO.misuse[" + (i) + "].misuseApprate").attr("onblur", "fetchMiuseChargeAsPerRate("+(i) + ")");		   
			   $(this).find("input:text:eq(10)").attr("id", "EWC"+(i)).attr("name", "processFourDTO.misuse[" + (i) + "].waterCharge");			   
			   $(this).find("input:text:eq(11)").attr("id", "ESC"+(i)).attr("name", "processFourDTO.misuse[" + (i) + "].sewarageCharge");
			   $(this).find("input:text:eq(12)").attr("id", "misuseAmount"+(i)).attr("name", "processFourDTO.misuse[" + (i) + "].misuseAmount");			   
			   $(this).find("input:text:eq(13)").attr("id", "misuseRemark"+(i)).attr("name", "processFourDTO.misuse[" + (i) + "].misuseRemark");
			   $(this).find("a:eq(0)").attr("id", "deletemisuse"+i);
			   $(this).find("#deletemisuse"+i).attr("onclick", "removeMisuse("+(i) + ")");
		});
		misusetotalAmount();
}

function removeMisuse(index){
	$(".datepicker").datepicker("destroy");
	
	if($('#misuse tr').size()>2){
	$("#misuserow"+index).remove();
	reOrderTabIdMisuse('.misuseClass');
}else{
	var msg="can not remove";
	showErrormsgboxTitle(msg);
}
	
	
	$('.datepicker').datepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		changeYear : true
	});
}
function calculateHf(){

	if(parseInt($("#pressureInPsi").val())<10){
		alert("Pressure in PSI must not be less than 10");
		$("#pressureInPsi").val("");
	}
var pressure=	$("#pressureInPsi").val();
var headLoss=$("#headLossInFeet").val();
	if(pressure===null || pressure==='' || headLoss===null || headLoss==='' ){
		$("#hfInMts").val(0);
	}else{
		var requestData = {
				"pressure":pressure,
				"headLoss":headLoss
		};
	  	var URL = 'ProcessFour.html?calculateHf';
	  	var	 ajaxResponse =__doAjaxRequest(URL,'POST',requestData, false,'json');
	  	$("#hfInMts").val(ajaxResponse);
	}
}
function calculateDiameter(){
	if(!($("#hfInMts").val() == "" || $("#totalPipeLength").val()=="" || $("#totalCommercialandResidentialStorage").val()=="" || $("#supplyHrs").val() =="")){
	var requestData = {
			"hf":$("#hfInMts").val(),
			"length":$("#totalPipeLength").val(),
			"waterReq":$("#totalCommercialandResidentialStorage").val(),
			"supplyHrs":$("#supplyHrs").val()
	};
	$("#totalLength").val($("#totalPipeLength").val());
  	var URL = 'ProcessFour.html?calculateDiameter';
  	var	 ajaxResponse =__doAjaxRequest(URL,'POST',requestData, false,'json');
  	$.each( ajaxResponse, function( key, value ) {
  		if(key==='Dia'){
  			
  			$("#diaMeter").val(value);
  			$("#effectiveDia").val(value);
  			if($("#slumNonSlum").val()==='N'){
  			 var d1;
             var d2;
  			var ad1=value;
  			 var ad2 =$("#totalPipeLength").val();
  			
  			 if(ad1<20){
  	            d1=15;
  	            }
  	            else if(ad1<25){
  	            d1=20;
  	            }
  	            else if(ad1<32){
  	            d1=25;
  	            }
  	      
  	            else if(ad1<40){
  	            d1=32;
  	            }
  	      
  	            else if(ad1<50){
  	            d1=40;
  	            }
  	      
  	            else if(ad1<65){
  	            d1=50;
  	            }
  	            else if(ad1<80){
  	            d1=65;
  	            }
 //Defect. #92740 online application issue 			 
  			 
  	          else if(ad1<100){
    	            d1=80;
    	            }
  	        else if(ad1<150){
  	            d1=100;
  	            }
  	      else if(ad1<200){
	            d1=150;
	            }
  	    else if(ad1<250){
	            d1=200;
	            }
  	  else if(ad1<300){
            d1=250;
            }
  	else if(ad1<400){
          d1=300;
          }
	else if(ad1<450){
        d1=400;
        }
	else if(ad1<500){
        d1=400;
        }
	else if(ad1<600){
        d1=500;
        }
	else if(ad1<750){
        d1=600;
        }
	else if(ad1<800){
        d1=750;
        }
	else if(ad1>800){
        d1=800;
        }
  			 
  			 
  			 
  			 
  			 
  	            if(ad1<15.01){
  	            d2=15;
  	            }
  	            else if(ad1<20.01){
  	            d2=20;
  	            }
  	            else if(ad1<25.01){
  	            d2=25;
  	            }
  	      
  	            else if(ad1<32.01){
  	            d2=32;
  	            }
  	      
  	            else if(ad1<40.01){
  	            d2=40;
  	            }
  	      
  	            else if(ad1<50.01){
  	            d2=50;
  	            }
  	            else if(ad1<65.01){
  	            d2=65;
  	            }
  	            else if(ad1<80.01){
  	            d2=80;
  	            }
  	            
  	          else if(ad1<100.01){
  	            d2=100;
  	            }
	        else if(ad1<150.01){
	            d2=150;
	            }
	      else if(ad1<200.01){
	            d2=200;
	            }
	    else if(ad1<250.01){
	            d2=250;
	            }
	  else if(ad1<300.01){
          d2=300;
          }
	else if(ad1<400.01){
        d2=400;
        }
	else if(ad1<450.01){
      d2=450;
      }
	else if(ad1<500.01){
      d2=500;
      }
	else if(ad1<600.01){
      d2=600;
      }
	else if(ad1<750.01){
      d2=750;
      }
	else if(ad1<800.01){
      d2=800;
      }
  	            
  	          $("#lesserDia").val(d1);
	  			$("#biggerDia").val(d2);
            var o88 = d1;
            var p88 = d2;
            var m88 = ad1;
            var n88 = ad2;
            var o90 = Math.pow(o88,4.87);
            var p90 = Math.pow(p88,4.87);
            var m90 = Math.pow(m88,4.87);
            var p92 = n88 * o90 * (p90 - m90);
            var p93 = m90 * (p90 - o90);
            var p94;
            var q94;
            if(p92 == 0 || p93 == 0)
            {
              q94 = n88;
              p94 = n88;
            } else {
            
             p94 = p92 / p93;
  			     q94 = p94;
            }
            q94=parseFloat(q94);
            var q95 = parseFloat(n88 - p94);
            $("#requiredLesserDia").val(q94.toFixed(2));
            $("#requiredBiggerDia").val(q95.toFixed(2));
  			}
  		}
  		if(key==='DC'){
  			$("#connDc").val(value);
  		}
  		if(key==='SugSize'){
  			$("#suggSizeOfConn").val(value);
  			if(value.includes("*")){
  				var Size = value.split("*");
  				$("#szConn").val(Size[0]);
  				$("#szInternalLine").val(Size[1]);
  				$("#szMeter").val(Size[2]);  				
  			}
  		}
  	});
	}
  }

function fetchSecrityDepositLabour(){
	var requestData = {
			"conSize":$("#suggSizeOfConn").val()
	};
  	var URL = 'ProcessFour.html?calculateLabourDeposit';
  	var	 ajaxResponse =__doAjaxRequest(URL,'POST',requestData, false,'json');
  	$("#ldSecurityDeposit").val(ajaxResponse);
}

function getConnectionDetails(index){
	var requestData = {
			"conNumber":$("#misuseCcn"+index).val(),
	};
  	var URL = 'ProcessFour.html?serachWaterConnectionData';
  	var	 ajaxResponse =__doAjaxRequest(URL,'POST',requestData, false,'json');
  	if(ajaxResponse){
		$("#misuseMrbfolio"+index).val(ajaxResponse.folioNo);
		$("#misuseUsepermit"+index).val(ajaxResponse.trm1);
		$("#misuseConnsize"+index).val(ajaxResponse.ccnSize);
	}
}
function fetchMiuseCharge(index){
	
	var amount=0;
	var rule=$("#misuseWcr"+index).val();
	var rate=0;
	var requestData = {
			"wcRule":rule,
			"fromDate":$("#fromDate"+index).val(),
			"toDate":$("#toDate"+index).val(),
			"dischargeCapacity":$("#misuseConsump"+index).val(),
			"chargeFor":'MUS'
	};
  	var URL = 'ProcessFour.html?calculateMisuseFraudCharge';
  	var	 ajaxResponse =__doAjaxRequest(URL,'POST',requestData, false,'json');
  	$.each( ajaxResponse, function( key, value ) {
  		amount+=+value;
  		rate+=+key;
  	});
  	$("#misuseAmount"+index).val(amount);
  	$("#misuseApprate"+index).val(rate);
  	misusetotalAmount();
}

function fetchMiuseChargeAsPerRate(index){
	
	var amount=0;
	var rule=$("#misuseWcr"+index).val();
	var rate=0;
	var requestData = {
			"fromDate":$("#fromDate"+index).val(),
			"toDate":$("#toDate"+index).val(),
			"dischargeCapacity":$("#misuseConsump"+index).val(),
			"chargeFor":'MUS',
			"rate" : $("#misuseApprate" + index).val()
	};
  	var URL = 'ProcessFour.html?calculateMisuseFraudChargeAmount';
  	var	 ajaxResponse =__doAjaxRequest(URL,'POST',requestData, false,'json');  
  	if(ajaxResponse != null && ajaxResponse != "Internal Server Error."){
  	$("#EWC"+index).val(ajaxResponse);
  	$("#ESC"+index).val(Math.round(ajaxResponse*0.7));
  	}
  	$("#misuseAmount"+index).val(+$("#EWC"+index).val() + +$("#ESC"+index).val());
  	misusetotalAmount();
}

function fetchFraudCharge(){	
	var amount=0;
	var NoOfDisc=$("#NoOfDisc").val();
	var rate=0;
	var requestData = {
			"NoOfDisc":NoOfDisc,
			"fromDate":$("#fromDate").val(),
			"rate":$("#rate").val(),
			"toDate":$("#toDate").val(),
			"dischargeCapacity":$("#frudDischarge").val(),
			"chargeFor":'FDC'
	};
  	var URL = 'ProcessFour.html?calculateMisuseFraudCharge';
  	var	 ajaxResponse =__doAjaxRequest(URL,'POST',requestData, false,'json');
  	$.each( ajaxResponse, function( key, value ) {
  		amount+=+value;
  		rate+=+key;
  	});
  	$("#frudAmount").val(amount);
  	$("#frudApplicablerate").val(rate);
}

function fetchFraudCharge(index){	
	
	var amount=0;
	var rate=$("#frudApplicablerate_"+index).val();
	var NoOfDisc=$("#NoOfDisc_"+index).val();
	var fromDate=$("#fromDate_"+index).val();
	var toDate=$("#toDate_"+index).val();
	var dischargeCapacity=$("#frudDischarge_"+index).val();
	
	if(!(rate == "" || NoOfDisc == "" || fromDate == "" || toDate == "" || dischargeCapacity == "")){
		
	var requestData = {
			"NoOfDisc":NoOfDisc,
			"fromDate":fromDate,
			"toDate":toDate,
			"rate":rate,
			"dischargeCapacity":dischargeCapacity,
			"chargeFor":'FDC'
	};
  	var URL = 'ProcessFour.html?calculateMisuseFraudCharge';
  	var	 ajaxResponse =__doAjaxRequest(URL,'POST',requestData, false,'json');
  	$.each( ajaxResponse, function( key, value ) {
  		amount+=+value;
  		//rate+=+key;
  	});
  	$("#frudAmount_"+index).val(amount);
  	//$("#frudApplicablerate_"+index).val(rate);
	}
	
}



function fetchResAndComDeposit(type,index){
	
	var amount=0;
	var waterReq=0;
	var dc=0;
	var rule;
	if('Residential'===type){
	waterReq=$("#resiquntinlpd").val();
	rule=$("#resiWaterChargRule").val();
	}else if('Commercial'===type){
		dc=$("#connDc").val();
		waterReq=$("#commQuntinLpd"+index).val();
		rule=$("#commWaterChargRule"+index).val();
	}
	var requestData = {
			"waterRequirement":waterReq,
			"rule":rule,
			"dischargeCapacity":dc,
			"type":type
	};
  	var URL = 'ProcessFour.html?calculateSecurityDeposit';
  	var	 ajaxResponse =__doAjaxRequest(URL,'POST',requestData, false,'json');
  	$.each( ajaxResponse, function( key, value ) {
  		if('Residential'===type){
  			$("#resrate"+index).val(key);
  			$("#resamount"+index).val(value);
  			}else if('Commercial'===type){
  				$("#comrate"+index).val(key);
  				$("#comamount"+index).val(value);
  			}
  	});
  	$("#frudAmount").val(amount);
}

function calculateCharges(){
	
	var requestData = {
			"length":$("#lengthPipe").val(),
			"meterSize":$("#meterSize option:selected").attr("value"),
			"ConnSize":$("#szConn").val()
	};
  	var URL = 'ProcessFour.html?calculateCharges';
  	var	 ajaxResponse =__doAjaxRequest(URL,'POST',requestData, false,'json');
  	$.each( ajaxResponse, function( key, value ) {
  		
  		if(key=="MMC"){
  			$("#connMakingCharg").val(value);
  		}else if(key=="MFC"){
  			$("#meterFixingCharg").val(value);
  		}
  	});
  	setTotalAmountToPAy();
}

function misusetotalAmount(){
	var finalTotal=0;
		var data=$(".misusetotalAmount");
		for(var i = 0; i < data.length; i++){
			finalTotal=+finalTotal + +$(data[i]).val();
		}
	$("#misuseTotalValue").val(finalTotal);
}
function setTotalAmountToPAy(){
	var finalTotal=0;
	var data=$(".totalChargesForPay");
	for(var i = 0; i < data.length; i++){
		finalTotal=+finalTotal + +$(data[i]).val();
	}
	$("#totalAmountToPAy").val(finalTotal);
}

function SlumSecurityDeposit(type,index){
	var amount=0;
	var waterReq=0;
	var dc=0;
	var rule=0;
	waterReq=$("#totalLPD").val();
	dc=$("#connDc").val();
	var requestData = {
			"waterRequirement":waterReq,
			"rule":rule,
			"dischargeCapacity":dc,
			"type":type
	};
  	var URL = 'ProcessFour.html?calculateSecurityDeposit';
  	var	 ajaxResponse =__doAjaxRequest(URL,'POST',requestData, false,'json');
  	
  	$.each( ajaxResponse, function( key, value ) {
  		
  		if('Residential'===type){
  			$("#resiSecurityDeposit").val(value);
  			}else if('Commercial'===type){
  				$("#commSecurityDeposit").val(value);
  			}
  	});
}



function setCalculateCountInput(buildingIndex,index){
	
	
	var checked=0;
	$(".eligibleClass:checked").each(function () {
		checked++;
	});
	if($("#applicationType").val()==='R'){
		$("#input000").val(checked);
		fetchWaterRequirement(buildingIndex,index);
	}else if($("#applicationType").val()==='NR'){
		$("#comInput000").val(checked);
		fetchWaterRequirementCom(buildingIndex,index);
	}
	
}


function getInputFieldsSlum(buildingIndex,index){
	
	var values= $("#resnoOfInput"+buildingIndex+index).val();
	var checked=0;
	$(".eligibleClass:checked").each(function () {
		checked++;
	});
	 var row= '';
	 var lpcd='';
	 var subtotal='';
	 var count=0;
		$(values).each(function( index1,val ) {
			if(val!='0'){
			row+= '<input type="text" class="form-control hasNumber" name="processFourDTO.requirementCalRes['+buildingIndex+'].floor['+index+'].inputNo['+count+'].input" id="input'+buildingIndex+index+count+'" value="0" onblur="fetchWaterRequirement('+buildingIndex+','+index+');" ></input>';
			lpcd+= '<select type="text" class="form-control hasNumber" name="processFourDTO.requirementCalRes['+buildingIndex+'].floor['+index+'].inputNo['+count+'].inputLPCD" id="inputLPCD'+buildingIndex+index+count+'" value="0"  onchange="fetchWaterRequirement('+buildingIndex+','+index+');"><option value="0">select</option><option value="45">45</option></select>';
			subtotal+= '<input type="text" class="form-control hasNumber" name="processFourDTO.requirementCalRes['+buildingIndex+'].floor['+index+'].inputNo['+count+'].subTotal" id="inputSubTotal'+buildingIndex+index+count+'" value="0" readOnly="true"></input>';
			count++;
			}
			});
		row+='';
	 $("#input"+buildingIndex+index).html(row);
	 $("#inputLPCD"+buildingIndex+index).html(lpcd);
	 $("#inputSubTotal"+buildingIndex+index).html(subtotal);
	 fetchWaterRequirement(buildingIndex,index);
}

function getInputFieldsComSlum(buildingIndex,index){
	
	var values= $("#comnoOfInput"+buildingIndex+index).val();
	var checked=0;
	$(".eligibleClass:checked").each(function () {
		checked++;
	});
	 var row= '';
	 var lpcd='';
	 var subtotal='';
	 var count=0;
		$(values).each(function( index1,val ) {
			if(val!='0'){
			row+= '<input type="text" class="form-control hasNumber" name="processFourDTO.requirementCalCom['+buildingIndex+'].floor['+index+'].inputNo['+count+'].input" id="comInput'+buildingIndex+index+count+'" value="0" onblur="fetchWaterRequirementCom('+buildingIndex+','+index+');"></input>';
			lpcd+= '<select type="text" class="form-control hasNumber" name="processFourDTO.requirementCalCom['+buildingIndex+'].floor['+index+'].inputNo['+count+'].inputLPCD" id="comInputLPCD'+buildingIndex+index+count+'" value="0"  onchange="fetchWaterRequirementCom('+buildingIndex+','+index+');"><option value="0">select</option><option value="45">45</option></select>';
			subtotal+= '<input type="text" class="form-control hasNumber" name="processFourDTO.requirementCalCom['+buildingIndex+'].floor['+index+'].inputNo['+count+'].subTotal" id="comInputSubTotal'+buildingIndex+index+count+'" value="0" readOnly="true"></input>';
			count++;
			}
			});
		row+='';
	 $("#comInput"+buildingIndex+index).html(row);
	 $("#comInputLPCD"+buildingIndex+index).html(lpcd);
	 $("#comInputSubTotal"+buildingIndex+index).html(subtotal);
	 fetchWaterRequirementCom(buildingIndex,index);
}

function calculateConConnSize(){
	
	var area = $("#constArea").val();
	var requestData = {
			"area":area
	};
	var URL = 'ProcessFour.html?calculateConstructionConSize';
  	var	 ajaxResponse =__doAjaxRequest(URL,'POST',requestData, false,'json');
  	if(ajaxResponse != "Internal Server Error."){
  	$("#suggSizeOfConnConst").val(ajaxResponse);
  	$("#errorDiv").hide();
  	}else{
  		var errorList = [];
		errorList.push(getLocalMessage("Rule Is Not Defined For Connection Size For Enter Total Construction Area"));
		displayErrorsOnPage(errorList);
		$("#suggSizeOfConnConst").val(0);
  	}
}
function proceed(element) {
	var errorList = [];
	var decision = $("input:radio[name='workflowActionDto.decision']").filter(":checked").val();
	if(decision == undefined || decision == ""){
		errorList.push("Please Select Decision");
	}else if(decision == "SEND_BACK"){
		if($("#serverEvent").val()=="0" || $("#serverEvent").val()==null){
			errorList.push("Please Select Event");
		}
		if($("#eventEmp").val()==null){
			errorList.push("Please Select Employee");
		}
	}
	if(errorList.length>0){
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	}else{
	var appId = $('#appId').val();
	var status = saveOrUpdateForm(element, "Your application for new Water connection saved successfully!", 'NewWaterConnectionForm.html?getFilterData&applicationId='+appId, 'saveProcessThree');
	return status;
	}

}

function calculatecomLPD(){
	var totalcomLpd = 0 ;
	$("#commQuntinLpdTable tbody tr").each(function(i) {
		var commQuntinLpd = $("#commQuntinLpd" + i).val();
		
		if(commQuntinLpd== undefined || commQuntinLpd=="" || commQuntinLpd =='NaN'){
			commQuntinLpd =0;
		}		
		totalcomLpd=parseInt(totalcomLpd)+parseInt(commQuntinLpd);
	});
	$("#totalComAmount").val(totalcomLpd);
}

function generateFpLetter(element){
	  
	  var slumNonSlum=$("#slumNonSlum").val();
	/*  if(slumNonSlum=="N")
		{	 
			var URL = 'NonSlumFPLetter.html?#';
		}else{*/
	  if(slumNonSlum=="S"){
		  var URL = 'SlumFPLetter.html?#';
		  var idnId=$("#appId").val();
		  var divName = '.content-page';
			var requestData = {
					"idnId":idnId
			};
			var ajaxResponse = doAjaxLoading(URL, requestData, 'html',divName);
			$(divName).removeClass('ajaxloader');
			$(divName).html(ajaxResponse);
			prepareTags();
	  }
	 
}
function printdiv(printpage) {
	var headstr = "<html><head><title></title><link href='assets/css/style-responsive.css' rel='stylesheet' type='text/css' /><link href='assets/css/style.css' rel='stylesheet' type='text/css' /></head><body>";
	var footstr = "</body>";
	var newstr = document.all.item(printpage).innerHTML;	
	var oldstr = document.body.innerHTML;
	document.body.innerHTML = headstr + newstr + footstr;
	window.print();
	document.body.innerHTML = oldstr;
	return false;
}

function viewProcesses4Data(processName){	
	
	if(processName == "processFourView"){
		var divName = '.content-page';
		var ajaxResponse = doAjaxLoading('ProcessFour.html?processFourView', {}, 'html',divName);
		$(divName).removeClass('ajaxloader');
		$(divName).html(ajaxResponse);
		prepareTags();		
		$("#viewPro4Div").html('');
	}else{
		var requestData = {};
		var URL = 'ProcessFour.html?'+processName;
		var ajaxResponse = __doAjaxRequest(URL, 'POST', requestData, false);
		$("#viewPro4Div").html(ajaxResponse);
		$("#Pro4Div").hide();
	}
}




function addResidentialStorage(mainIndex){
	
	var content =	$("#residentialCalStorage"+mainIndex).find('tr:eq(1)').clone();
	content.find("select").val('0');
	content.find("input:text").val('');
	content.find("input:hidden:eq(0)").val('');
	content.find("input:text:eq(1)").val('');
	content.find("td:eq(4)").html('');
	content.find("td:eq(5)").html('');
	content.find("td:eq(6)").html('');
	content.find("td:eq(7)").html('');
	content.find("td:eq(8)").html('');
	$("#residentialCalStorage"+mainIndex).append(content);
	reOrderTabIdSequenceStorage('.residentialReqStorage'+mainIndex,mainIndex);  
}

function addCommerialStorage(mainIndex){
	
	var content =	$("#commercialCalStorage"+mainIndex).find('tr:eq(1)').clone();
	content.find("select").val('0');
	content.find("input:text").val('');
	content.find("input:hidden:eq(0)").val('');
	content.find("input:text:eq(1)").val('');
	content.find("td:eq(4)").html('');
	content.find("td:eq(5)").html('');
	content.find("td:eq(6)").html('');
	content.find("td:eq(7)").html('');
	content.find("td:eq(8)").html('');
	$("#commercialCalStorage"+mainIndex).append(content);
	reOrderTabIdSequenceComStorage('.commercialReqStorage'+mainIndex,mainIndex);  
}


function reOrderTabIdSequenceStorage(classNameFirst,mainIndex) {
	
	var utp=1;
		$(classNameFirst).each(function(i) {
			
				 utp=utp+i+mainIndex*3;	
			if(i>0){
				utp=2;
				utp=utp+i*6;
			}
			$(this).closest("tr").attr("id", "resrowStorage" + mainIndex+(i));
			   $(this).find("select:eq(0)").attr("id", "resUsageStorage"+utp).attr("name",  "processFourDTO.requirementCalResStorage[" + (mainIndex) + "].floor[" + (i) + "].usage1").attr("onchange","showSubCategoryList("+i+")");
			   $(this).find("select:eq(1)").attr("id", "resUsageStorage" +(utp+1)).attr("name",  "processFourDTO.requirementCalResStorage[" + (mainIndex) + "].floor[" + (i) + "].usage2");
			   $(this).find("select:eq(2)").attr("id", "resnoOfInputStorage" +mainIndex+(i)).attr("name", "processFourDTO.requirementCalResStorage[" + (mainIndex) + "].floor[" + (i) + "].noOfInput").attr("onchange", "getInputFieldsStorage(" +mainIndex+","+(i) + ")");
			   /*$(this).find("input:hidden:eq(1)").attr("id", "restotalPersonStorage"+mainIndex+(i)).attr("name","processFourDTO.requirementCalResStorage[" + (mainIndex) + "].floor[" + (i) + "].totalPersons");*/
			   $(this).find("input:text:eq(0)").attr("id", "resfloorStorage"+mainIndex+(i)).attr("name", "processFourDTO.requirementCalResStorage[" + (mainIndex) + "].floor[" + (i) + "].floor");
			   var count=0;
			   
			   $(this).find('td').eq(4).find("input").each(function() {
				   count++;
			   });
			   $(this).find('td').eq(5).find("input").each(function() {
				   count++;
			   });
			   $(this).find('td').eq(6).find("input").each(function() {
				   count++;
			   });
			   $(this).find('td').eq(8).find("input").each(function() {
				   count++;
			   });	
			   count= count+1;
			   $(this).find("input:text:eq("+count+")").attr("id", "restotalStorage"+mainIndex+(i)).attr("name", "processFourDTO.requirementCalResStorage[" + (mainIndex) + "].floor[" + (i) + "].total");
			   
			   $(this).find('td').eq(4).attr("id","resnoOfFloorStorageWR"+mainIndex+(i));
			   $(this).find('td').eq(5).attr("id","resnoOfFlatsStorageWR"+mainIndex+(i));
			   $(this).find('td').eq(6).attr("id","inputStorageWR"+mainIndex+(i));
			   $(this).find('td').eq(7).attr("id","inputLPCDStorageWR"+mainIndex+(i));
			   $(this).find('td').eq(8).attr("id","inputSubTotalStorageWR"+mainIndex+(i));
			   $(this).find("a:eq(0)").attr("id", "deleteResidentialStorage"+mainIndex+i);
			   /*$(this).find("input:hidden:eq(2)").attr("id", "resdomesticOHWTStorage"+mainIndex+(i)).attr("name","processFourDTO.requirementCalResStorage[" + (mainIndex) + "].floor[" + (i) + "].domesticOHWT");
			   $(this).find("input:hidden:eq(3)").attr("id", "resflushingOHWTStorage"+mainIndex+(i)).attr("name","processFourDTO.requirementCalResStorage[" + (mainIndex) + "].floor[" + (i) + "].flushingOHWT");
			   $(this).find("input:hidden:eq(4)").attr("id", "resdomesticUGSTStorage"+mainIndex+(i)).attr("name","processFourDTO.requirementCalResStorage[" + (mainIndex) + "].floor[" + (i) + "].domesticUGST");
			   $(this).find("input:hidden:eq(5)").attr("id", "resflushingUGSTStorage"+mainIndex+(i)).attr("name","processFourDTO.requirementCalResStorage[" + (mainIndex) + "].floor[" + (i) + "].flushingUGST");*/		
			   $(this).find("#deleteResidentialStorage"+mainIndex+i).attr("onclick", "removeResidentialStorage(" +mainIndex+","+(i) + ")");
		});
		
}




function reOrderTabIdSequenceComStorage(classNameSecond,mainIndex) {
	
	var utpCom=1;
		$(classNameSecond).each(function(i) {
				 utpCom=utpCom+i+mainIndex*3;	
			if(i>0){
				utpCom=2;
				utpCom=utpCom+i*6;
			}
			$(this).closest("tr").attr("id", "comrowStorage" + mainIndex+(i));
			   $(this).find("select:eq(0)").attr("id", "comUsageStorage"+utpCom).attr("name",  "processFourDTO.requirementCalComStorage[" + (mainIndex) + "].floor[" + (i) + "].usage1").attr("onchange","showSubCategoryListCom("+i+")");;
			   $(this).find("select:eq(1)").attr("id", "comUsageStorage" +(utpCom+1)).attr("name",  "processFourDTO.requirementCalComStorage[" + (mainIndex) + "].floor[" + (i) + "].usage2");
			   $(this).find("select:eq(2)").attr("id", "comnoOfInputStorage" +mainIndex+(i)).attr("name", "processFourDTO.requirementCalComStorage[" + (mainIndex) + "].floor[" + (i) + "].noOfInput").attr("onchange", "getInputFieldsComStorage(" +mainIndex+","+(i) + ")");
			   /*$(this).find("input:hidden:eq(1)").attr("id", "comtotalPersonStorage"+mainIndex+(i)).attr("name","processFourDTO.requirementCalComStorage[" + (mainIndex) + "].floor[" + (i) + "].totalPersons");*/
			   $(this).find("input:text:eq(0)").attr("id", "comfloorStorage"+mainIndex+(i)).attr("name", "processFourDTO.requirementCalComStorage[" + (mainIndex) + "].floor[" + (i) + "].floor");
			   var count=0;
			   $(this).find('td').eq(4).find("input").each(function() {
				   count++;
			   });
			   $(this).find('td').eq(5).find("input").each(function() {
				   count++;
			   });
			   $(this).find('td').eq(6).find("input").each(function() {
				   count++;
			   });
			   $(this).find('td').eq(8).find("input").each(function() {
				   count++;
			   });	
			   count= count+1;
			   $(this).find("input:text:eq("+count+")").attr("id", "comtotalStorage"+mainIndex+(i)).attr("name", "processFourDTO.requirementCalComStorage[" + (mainIndex) + "].floor[" + (i) + "].total");
			   $(this).find('td').eq(4).attr("id","comnoOfFloorStorageWR"+mainIndex+(i));
			   $(this).find('td').eq(5).attr("id","comnoOfFlatsStorageWR"+mainIndex+(i));
			   $(this).find('td').eq(6).attr("id","comInputStorageWR"+mainIndex+(i));
			   $(this).find('td').eq(7).attr("id","comInputLPCDStorageWR"+mainIndex+(i));
			   $(this).find('td').eq(8).attr("id","comInputSubTotalStorageWR"+mainIndex+(i));
			   $(this).find("a:eq(0)").attr("id", "deleteCommercialStorage"+mainIndex+i);
			   /*$(this).find("input:hidden:eq(2)").attr("id", "comdomesticOHWTStorage"+mainIndex+(i)).attr("name","processFourDTO.requirementCalComStorage[" + (mainIndex) + "].floor[" + (i) + "].domesticOHWT");
			   $(this).find("input:hidden:eq(3)").attr("id", "comflushingOHWTStorage"+mainIndex+(i)).attr("name","processFourDTO.requirementCalComStorage[" + (mainIndex) + "].floor[" + (i) + "].flushingOHWT");
			   $(this).find("input:hidden:eq(4)").attr("id", "comdomesticUGSTStorage"+mainIndex+(i)).attr("name","processFourDTO.requirementCalComStorage[" + (mainIndex) + "].floor[" + (i) + "].domesticUGST");
			   $(this).find("input:hidden:eq(5)").attr("id", "comflushingUGSTStorage"+mainIndex+(i)).attr("name","processFourDTO.requirementCalComStorage[" + (mainIndex) + "].floor[" + (i) + "].flushingUGST");*/
			   $(this).find("#deleteCommercialStorage"+mainIndex+i).attr("onclick", "removeCommerialStorage(" +mainIndex+","+(i) + ")");
		});
}


function removeResidentialStorage(mainindex,index){
	$("#resrowStorage"+mainindex+index).remove();
	
	reOrderTabIdSequenceStorage('.residentialReqStorage'+mainindex,mainindex);  
	calTotalResidentialStorage();
	calResAndComtotalStorage();
	calculateDiameter();
}
function removeCommerialStorage(mainindex,index){
	$("#comrowStorage"+mainindex+index).remove();
	
	reOrderTabIdSequenceComStorage('.commercialReqStorage'+mainindex,mainindex);  
	calTotalCommecialStorage();
  	calResAndComtotalStorage();
  	calculateDiameter();
}

function getInputFieldsStorage(buildingIndex,index){
	
	var values= $("#resnoOfInputStorage"+buildingIndex+index).val();
	 var row= '';
	 var lpcd='';
	 var subtotal='';
	 var flat='';
	 var floor='';
	 var count=0;
		$(values).each(function( index1,val ) {
			if(val!='0'){
			floor+= '<input type="text" class="form-control hasNumber" name="processFourDTO.requirementCalResStorage['+buildingIndex+'].floor['+index+'].inputNo['+count+'].noOfFloor" id="resnoOfFloorStorage'+buildingIndex+index+count+'" value="0"  onblur="fetchWaterRequirementStorage('+buildingIndex+','+index+');" ></input>';
			flat+= '<input type="text" class="form-control hasNumber" name="processFourDTO.requirementCalResStorage['+buildingIndex+'].floor['+index+'].inputNo['+count+'].noOfFlats" id="resnoOfFlatsStorage'+buildingIndex+index+count+'" value="0"  onblur="fetchWaterRequirementStorage('+buildingIndex+','+index+');" ></input>';	
			row+= '<input type="text" class="form-control hasNumber" name="processFourDTO.requirementCalResStorage['+buildingIndex+'].floor['+index+'].inputNo['+count+'].input" id="inputStorage'+buildingIndex+index+count+'" value="0"  onblur="fetchWaterRequirementStorage('+buildingIndex+','+index+');" ></input>';
			lpcd+= '<select type="text" class="form-control hasNumber" name="processFourDTO.requirementCalResStorage['+buildingIndex+'].floor['+index+'].inputNo['+count+'].inputLPCD" id="inputLPCDStorage'+buildingIndex+index+count+'" value="0"  onchange="fetchWaterRequirementStorage('+buildingIndex+','+index+');"><option value="0">select</option><option value="20">20</option><option value="45">45</option><option value="90">90</option><option value="135">135</option><option value="150">150</option></select>';	
			subtotal+= '<input type="text" class="form-control hasNumber" name="processFourDTO.requirementCalResStorage['+buildingIndex+'].floor['+index+'].inputNo['+count+'].subTotal" id="inputSubTotalStorage'+buildingIndex+index+count+'" value="0" readOnly="true"></input>';
			count++;
			}
			});
		row+='';
		flat+='';
		floor+='';
		lpcd+='';
	 $("#resnoOfFloorStorageWR"+buildingIndex+index).html(floor);
	 $("#resnoOfFlatsStorageWR"+buildingIndex+index).html(flat);
	 $("#inputStorageWR"+buildingIndex+index).html(row);
	 $("#inputLPCDStorageWR"+buildingIndex+index).html(lpcd);
	 $("#inputSubTotalStorageWR"+buildingIndex+index).html(subtotal);
}


function getInputFieldsComStorage(buildingIndex,index){
	
	var values= $("#comnoOfInputStorage"+buildingIndex+index).val();
	 var row= '';
	 var lpcd='';
	 var subtotal='';
	 var flat='';
	 var floor='';
	 var count=0;
		$(values).each(function( index1,val ) {
			if(val!='0'){
			floor+= '<input type="text" class="form-control hasNumber" name="processFourDTO.requirementCalComStorage['+buildingIndex+'].floor['+index+'].inputNo['+count+'].noOfFloor" id="comnoOfFloorStorage'+buildingIndex+index+count+'" value="0"  onblur="fetchWaterRequirementComStorage('+buildingIndex+','+index+');" ></input>';
			flat+= '<input type="text" class="form-control hasNumber" name="processFourDTO.requirementCalComStorage['+buildingIndex+'].floor['+index+'].inputNo['+count+'].noOfFlats" id="comnoOfFlatsStorage'+buildingIndex+index+count+'" value="0"  onblur="fetchWaterRequirementComStorage('+buildingIndex+','+index+');" ></input>';
			row+= '<input type="text" class="form-control hasNumber" name="processFourDTO.requirementCalComStorage['+buildingIndex+'].floor['+index+'].inputNo['+count+'].input" id="comInputStorage'+buildingIndex+index+count+'" value="0" onblur="fetchWaterRequirementComStorage('+buildingIndex+','+index+');"></input>';
			lpcd+= '<select type="text" class="form-control hasNumber" name="processFourDTO.requirementCalComStorage['+buildingIndex+'].floor['+index+'].inputNo['+count+'].inputLPCD" id="comInputLPCDStorage'+buildingIndex+index+count+'" value="0"  onchange="fetchWaterRequirementComStorage('+buildingIndex+','+index+');"><option value="0">select</option><option value="0">0</option><option value="15">15</option><option value="20">20</option><option value="25">25</option><option value="30">30</option><option value="45">45</option><option value="70">70</option><option value="90">90</option><option value="135">135</option><option value="180">180</option><option value="225">225</option><option value="270">270</option><option value="320">320</option><option value="340">340</option><option value="450">450</option></select>';	
			subtotal+= '<input type="text" class="form-control hasNumber" name="processFourDTO.requirementCalComStorage['+buildingIndex+'].floor['+index+'].inputNo['+count+'].subTotal" id="comInputSubTotalStorage'+buildingIndex+index+count+'" value="0" readOnly="true"></input>';
			count++;
			}
			});
		row+='';
		flat+='';
		floor+='';
		lpcd+='';
	 $("#comnoOfFloorStorageWR"+buildingIndex+index).html(floor);
	 $("#comnoOfFlatsStorageWR"+buildingIndex+index).html(flat);
	 $("#comInputStorageWR"+buildingIndex+index).html(row);
	 $("#comInputLPCDStorageWR"+buildingIndex+index).html(lpcd);
	 $("#comInputSubTotalStorageWR"+buildingIndex+index).html(subtotal);
}

function fetchWaterRequirementStorage(mainindex,index){
	
	var returnData=0;
	var callBrms= true;
	  	var map =   new Map(); 
	  	var values= $("#resnoOfInputStorage"+mainindex+index).val();
		$(values).each(function( index1,val ) {
		
			var inval =0 ;
			var inLPCD= $("#inputLPCDStorage"+mainindex+index+index1).val();
			if($("#slumNonSlum").val() != 'S'){
			var floor =$("#resnoOfFloorStorage"+mainindex+index+index1).val();
			var flats =  $("#resnoOfFlatsStorage"+mainindex+index+index1).val();
			
			if(!(floor==='' || floor===undefined || flats==='' || flats===undefined )){
				inval = Math.round(floor * flats);
				$("#inputStorage"+mainindex+index+index1).val(inval);
			}			
			//var inval=$("#input"+mainindex+index+index1).val();
			
			}else{
			inval=$("#inputStorage"+mainindex+index+index1).val();
			}
			if(inval==0 || inval===undefined || inval===null || inLPCD ===undefined){
				callBrms=false;
			}
			map[val] = $("#inputStorage"+mainindex+index+index1).val()+"_"+inLPCD;
		});
		
		if(callBrms){
	  	var usage1=$('select[name="processFourDTO.requirementCalResStorage['+mainindex+'].floor['+index+'].usage1"]').find(":selected").val();
	  	var usage2=$('select[name="processFourDTO.requirementCalResStorage['+mainindex+'].floor['+index+'].usage2"]').find(":selected").val();
	  	var requestData = {
				"type":'Residential',
				"usage1":usage1,
				"usage2":usage2,
				"inputMap":JSON.stringify(map)
		};
	  	var URL = 'ProcessFour.html?getWaterRequirement';
	  	var	 ajaxResponse =__doAjaxRequest(URL,'POST',requestData, false,'json');
	  var size = Object.keys(ajaxResponse).length;
	  
	  var count = 1;
	  var slumKey=null;
	  
	 	$.each( ajaxResponse, function( key, value ) {
	 		
	 		if(size !=count ){
	 			if (key =="DOHWT"){$("#resdomesticOHWTStorage"+mainindex+index).val(value);}
		 		else if (key =="FOHWT"){$("#resflushingOHWTStorage"+mainindex+index).val(value);}
		 		else if (key =="DUGST"){$("#resdomesticUGSTStorage"+mainindex+index).val(value);}
		 		else if (key =="FUGST"){$("#resflushingUGSTStorage"+mainindex+index).val(value);}
		 		else{
	 			$("#inputSubTotalStorage"+mainindex+index+(count-1)).val(value);	
	 			$("#restotalStorage"+mainindex+index).val(value);//For Slum Connection
		 		}
	 		}else{
	 			if(size==1){
	 				$("#inputSubTotalStorage"+mainindex+index+(count-1)).val(value);	 
	 			}
		 		if(key =='-100'){
		 			$("#totalLPDStorage").val(value);
		 			slumKey=key;
		 			//SlumSecurityDeposit('Residential',index);
		 		}if (key =="DOHWT"){$("#resdomesticOHWTStorage"+mainindex+index).val(value);}
		 		else if (key =="FOHWT"){$("#resflushingOHWTStorage"+mainindex+index).val(value);}
		 		else if (key =="DUGST"){$("#resdomesticUGSTStorage"+mainindex+index).val(value);}
		 		else if (key =="FUGST"){$("#resflushingUGSTStorage"+mainindex+index).val(value);}
		 		else{
		 			$("#restotalPersonStorage"+mainindex+index).val(key);
			  		$("#restotalStorage"+mainindex+index).val(value);
		 		}
	 		}
	 		count++;
	  	});
		}else{
		  	$("#restotalStorage"+mainindex+index).val(returnData);	
		  	$("#restotalPersonStorage"+mainindex+index).val(returnData);
		}
		
		calTotalResidentialStorage();
		calResAndComtotalStorage();
		calStorageResidentialStorage();
		calStorageTotalResAndComStorage();
		calculateDiameter();
		if(slumKey=='-100'){
		SlumSecurityDepositStorage('Residential',index);
		}
}

function fetchWaterRequirementComStorage(mainindex,index){
	
	var returnData=0;
	var callBrms= true;
	  	var map = new Object(); 
	  	var values= $("#comnoOfInputStorage"+mainindex+index).val();
		$(values).each(function( index1,val ) {
			var inval =0 ;
			var inLPCD= $("#comInputLPCDStorage"+mainindex+index+index1).val();
			if($("#slumNonSlum").val() != 'S'){
			var floor =$("#comnoOfFloorStorage"+mainindex+index+index1).val();
			var flats =  $("#comnoOfFlatsStorage"+mainindex+index+index1).val();
			var inval =0 ;
			
			if(!(floor==='' || floor===undefined || flats==='' || flats===undefined )){
				inval = Math.round(floor * flats);
				$("#comInputStorage"+mainindex+index+index1).val(inval);
			}
			}else{
				inval=$("#comInputStorage"+mainindex+index+index1).val();	
			}
			//var inval=$("#comInput"+mainindex+index+index1).val();
			
			if(inval==='' || inval===undefined || inval===null|| inLPCD ===undefined){
				callBrms=false;
			}
			map[val] = $("#comInputStorage"+mainindex+index+index1).val()+"_"+inLPCD;
		});
		
		if(callBrms){
	  	var usage1=$('select[name="processFourDTO.requirementCalComStorage['+mainindex+'].floor['+index+'].usage1"]').find(":selected").val();
	  	var usage2=$('select[name="processFourDTO.requirementCalComStorage['+mainindex+'].floor['+index+'].usage2"]').find(":selected").val();
	  	var requestData = {
				"type":'Commercial',
				"usage1":usage1,
				"usage2":usage2,
				"inputMap":JSON.stringify(map)
		};
	  	var URL = 'ProcessFour.html?getWaterRequirement';
	  	var	 ajaxResponse =__doAjaxRequest(URL,'POST',requestData, false,'json');
	  	 var size = Object.keys(ajaxResponse).length;
	  	 var slumKey=null;
		  var count = 1 ;
		  	$.each(ajaxResponse, function(key, value) {

			if (size != count) {
				if (key =="DOHWT"){$("#comdomesticOHWTStorage"+mainindex+index).val(value);}
		 		else if (key =="FOHWT"){$("#comflushingOHWTStorage"+mainindex+index).val(value);}
		 		else if (key =="DUGST"){$("#comdomesticUGSTStorage"+mainindex+index).val(value);}
		 		else if (key =="FUGST"){$("#comflushingUGSTStorage"+mainindex+index).val(value);}
		 		else{
				$("#comInputSubTotalStorage" + mainindex + index + (count - 1)).val(value);
				$("#comtotalStorage"+mainindex+index).val(value);//For Slum Connection
				$("#commQuntinLpd"+ index).val(value);
		 		}
			} else {
				if(size==1){
	 				$("#comInputSubTotalStorage"+mainindex+index+(count-1)).val(value);	 
	 			}
				if (key == '-100') {
					
					$("#totalLPDStorage").val(value);
					slumKey=key;					
				}if (key =="DOHWT"){$("#comdomesticOHWTStorage"+mainindex+index).val(value);}
		 		else if (key =="FOHWT"){$("#comflushingOHWTStorage"+mainindex+index).val(value);}
		 		else if (key =="DUGST"){$("#comdomesticUGSTStorage"+mainindex+index).val(value);}
		 		else if (key =="FUGST"){$("#comflushingUGSTStorage"+mainindex+index).val(value);}
		 		else{
					$("#comtotalPersonStorage" + mainindex + index).val(key);
					$("#comtotalStorage" + mainindex + index).val(value);
					$("#commQuntinLpd"+ index).val(value);
				}
			}
			count++;
		});
		}else{
		  	$("#comtotalStorage"+mainindex+index).val(returnData);	
		  	$("#comtotalPersonStorage"+mainindex+index).val(returnData);
		}
	  	calTotalCommecialStorage();
	  	calResAndComtotalStorage();
	  	calStorageCommercialStorage();
	  	calStorageTotalResAndComStorage();
	  	calculateDiameter();
		if(slumKey =='-100'){
			SlumSecurityDepositStorage('Commercial', index);
			}
}

function calTotalResidentialStorage(){
	
	var finalTotal=0;
		var data=$(".totalResidentialStorage");
		for(var i = 0; i < data.length; i++){
			var total= $(data[i]).val();
			if(total =='' || total === undefined){
				total =0;
			}
			finalTotal=+finalTotal + +total;
		}
		
	$("#totalResidentialReqStorage").val(finalTotal);
	$("#resiquntinlpd").val(finalTotal);
}
function calTotalCommecialStorage(){
	var finalTotal=0;
		var data=$(".totalCommercialStorage");
		for(var i = 0; i < data.length; i++){
			var total= $(data[i]).val();
			if(total =='' || total === undefined){
				total =0;
			}
			finalTotal=+finalTotal + +total;
		}
	$("#totalCommercialReqStorage").val(finalTotal);
}
function calResAndComtotalStorage(){
		var resTotal = $("#totalResidentialReqStorage").val();
		var comTotal = $("#totalCommercialReqStorage").val();
		if (resTotal == 'NaN') {
			resTotal = 0;
		}
		if (comTotal == 'NaN') {
			comTotal = 0;
		}
		$("#totalCommercialandResidentialStorage").val(+resTotal+ +comTotal);
}
function calStorageResidentialStorage(){
/*	var finalTotal=0;
		var data=$(".totalPersonResidentialStorage");
		for(var i = 0; i < data.length; i++){
			finalTotal=+finalTotal + +$(data[i]).val();
		}
	var requestData = {
			"type":'Residential',
			"persons":finalTotal,
	};
  	var URL = 'ProcessFour.html?getStorage';
  	var	 ajaxResponse =__doAjaxRequest(URL,'POST',requestData, false,'json');
	$.each( ajaxResponse, function( key, value ) {
  		$("#resStorage"+key).val(value);
  	});*/
	
	
	var totalDOHWT = 0;
	var totalFOHWT = 0;
	var totalDUGST = 0;
	var totalFUGST = 0;
	var DOHWT=$(".resdomesticOHWTStorage");
	var FOHWT=$(".resflushingOHWTStorage");
	var DUGST=$(".resdomesticUGSTStorage");
	var FUGST=$(".resflushingUGSTStorage");
	for(var i = 0; i < DOHWT.length; i++){
		totalDOHWT=+totalDOHWT + +$(DOHWT[i]).val();
		totalFOHWT=+totalFOHWT + +$(FOHWT[i]).val();
		totalDUGST=+totalDUGST + +$(DUGST[i]).val();
		totalFUGST=+totalFUGST + +$(FUGST[i]).val();
	}/*
	$("#resDST").val(totalDOHWT);
	$("#resDOH").val(totalFOHWT);
	$("#resFST").val(totalDUGST);
	$("#resFOH").val(totalFUGST);*/
	
}
function calStorageCommercialStorage(){
/*	var finalTotal=0;
		var data=$(".totalPersonCommercialStorage");
		for(var i = 0; i < data.length; i++){
			finalTotal=+finalTotal + +$(data[i]).val();
		}
	var requestData = {
			"type":'Commercial',
			"persons":finalTotal,
	};
  	var URL = 'ProcessFour.html?getStorage';
  	var	 ajaxResponse =__doAjaxRequest(URL,'POST',requestData, false,'json');
  	$.each( ajaxResponse, function( key, value ) {
  		$("#comStorage"+key).val(value);
  	});*/
	
	var totalDOHWT = 0;
	var totalFOHWT = 0;
	var totalDUGST = 0;
	var totalFUGST = 0;
	var DOHWT=$(".comdomesticOHWTStorage");
	var FOHWT=$(".comflushingOHWTStorage");
	var DUGST=$(".comdomesticUGSTStorage");
	var FUGST=$(".comflushingUGSTStorage");
	for(var i = 0; i < DOHWT.length; i++){
		totalDOHWT=+totalDOHWT + +$(DOHWT[i]).val();
		totalFOHWT=+totalFOHWT + +$(FOHWT[i]).val();
		totalDUGST=+totalDUGST + +$(DUGST[i]).val();
		totalFUGST=+totalFUGST + +$(FUGST[i]).val();
	}
	/*$("#comDST").val(totalDOHWT);
	$("#comDOH").val(totalFOHWT);
	$("#comFST").val(totalDUGST);
	$("#comFOH").val(totalFUGST);*/
}
function calStorageTotalResAndComStorage(){
	var totalRes=0;
	var totalCom=0;
	$.each( storageType, function( key, value ) {
		$("#totalStorage"+value).val(+$("#comStorage"+value).val() + +$("#resStorage"+value).val());
		totalRes+= +$("#resStorage"+value).val();
		totalCom+= +$("#comStorage"+value).val();
	});
	$("#totalDSTFST").val(+$("#totalDST").val()+ +$("#totalFST").val());
	$("#totalDOHFOH").val(+$("#totalDOH").val()+ +$("#totalFOH").val());
	//$("#resiquntinlpd").val(totalRes);
	$("#totalComReqStorage").val(totalCom);
}

function refreshWaterReqCalStorage(type){
	
	var amount=0;
	var buildingno;
	if('R'===type){
		buildingno=$("#resBuildingNo").val();
	}else if('C'===type){
		buildingno=$("#comBuildingNo").val();
	}
	var requestData = {
			"buildingNo":buildingno,
			"type":type
	};
  	var URL = 'ProcessFour.html?showBuildingNos';
  	var	 ajaxResponse =__doAjaxRequest(URL,'POST',requestData, false);
  	if('R'===type){
  		$("#residentialWaterREqStorage").html(ajaxResponse);
  		var count=$('#resBuildingNo option:selected').attr('code');
  		for(var i=0;i<count;i++){
  		reOrderTabIdSequenceStorage('.residentialReqStorage'+i,i);  
  		}
	}else if('C'===type){
		$("#commercialWaterREqStorage").html(ajaxResponse);
		var count=$('#comBuildingNo option:selected').attr('code');
		for(var i=0;i<count;i++){
		reOrderTabIdSequenceComStorage('.commercialReqStorage'+i,i); 
		}
	}
}

function showSubCategoryList(rowNo) {	
	var rowId = 0 ; 
	if(rowNo>0){
		rowId=rowNo*6;
	}else{
		rowId = -1; // for 1st row id will be 1 & 2 
	}
	
	$("#resUsageStorage" + (rowId + 3)).html('');
	
	var optionsAsString = '';
	var subCategory = $("#resUsageStorage" + (rowId+2) + " option:selected").attr("value");
	if (subCategory != 0) {
		var data = {
			"subCategory" : subCategory
		};
		var URL = 'ProcessFour.html?getSubCategory';
		var ajaxResponse = __doAjaxRequest(URL, 'POST', data, false, 'json');		
		for (var i = 0; i < ajaxResponse.length; i++) {
			optionsAsString += "<option value='" + ajaxResponse[i].lookUpId + "'>" + ajaxResponse[i].descLangFirst + "</option>";
		}
		$("#resUsageStorage" + (rowId + 3)).append(optionsAsString);
	}
}

function showSubCategoryListCom(rowNo) {	
	var rowId = 0 ; 
	if(rowNo>0){
		rowId=rowNo*6;
	}else{
		rowId = -1; // for 1st row id will be 1 & 2 
	}
	$("#comUsageStorage" + (rowId + 3)).html('');
	var optionsAsString = '';
	var subCategory = $("#comUsageStorage" + (rowId+2) + " option:selected").attr("value");
	if (subCategory != 0) {
		var data = {
			"subCategory" : subCategory
		};
		var URL = 'ProcessFour.html?getSubCategory';
		var ajaxResponse = __doAjaxRequest(URL, 'POST', data, false, 'json');
		for (var i = 0; i < ajaxResponse.length; i++) {
			optionsAsString += "<option value='" + ajaxResponse[i].lookUpId + "'>" + ajaxResponse[i].descLangFirst + "</option>";
		}
		$("#comUsageStorage" + (rowId + 3)).append(optionsAsString);
	}
}

function openProcessFourWingForm(count){		
	var requestData = {
			"wingNo" : count
	}
	var URL = 'ProcessFour.html?openPageDetail';
	var ajaxResponse = __doAjaxRequest(URL, 'POST', requestData, false);
	$("#processourDiv").html(ajaxResponse);	
	$("#wingNo").val(count);
}