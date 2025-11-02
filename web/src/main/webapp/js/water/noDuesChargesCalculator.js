var wcArray=['res','com'];
$(document).ready(function() {
	$(".datepicker").datepicker({
 		dateFormat: 'dd/mm/yy', 
		changeMonth: true,
		changeYear: true
		/*
		 * maxDate: '-0d', yearRange: "-100:-0"
		 */
	});
	$(".datepickerEWC").datepicker({
 		dateFormat: 'dd/mm/yy', 
		changeMonth: true,
		changeYear: true
		/*
		 * maxDate: '-0d', yearRange: "-100:-0"
		 */
	});
	
	var escorEwc= $("#escOrEwc").val();
	if(escorEwc == 'EWC'){
		$("#ewcDiv").prop('checked', true);
	}else if(escorEwc == 'ESC'){
		$("#escDiv").prop('checked', true);
	}
	yearLength();
	var proRata=0;
	for (proRata = 0; +proRata < 5 ; proRata++) { 
		showAmountTD(proRata);
	}
	$("#tbl2").on('click','#addEscEwc',function(){
		
		 $(".datepickerEWC").datepicker("destroy").removeAttr('id');
			var content =	$("#tbl2").find('tr:eq(2),tr:eq(3),tr:eq(4)').clone();
			content.find("select").val('0');
			content.find("input:text").val('');
			content.find('input.datefield').datepicker();
			$('#tbl2 tr').last().before(content);
			// $("#tbl2").append(content);
			reOrderTabIdSequence('.residential','.commercial','.totalClass');  
			
			/* $(".datepickerEWC").datepicker("destroy"); */
				$(".datepickerEWC").datepicker({
			 		dateFormat: 'dd/mm/yy', 
					changeMonth: true,
					changeYear: true,
					maxDate: '-0d',
					yearRange: "-100:-0"
				});
	}); 
	
	
	
	var radioValueesc = $("input[name='escOrEwc']:checked").val();
	if(radioValueesc==='ESC'){
		$("#ESCForm").show();
		$(".ewcDiv").hide();
		$("#ESCEWCForm").hide();
		reorderConnection();
	}else if(radioValueesc==='EWC'){
		$("#ESCEWCForm").show();
		$(".escDiv").hide();
		$("#ESCForm").hide();
		reOrderTabIdSequence('.residential','.commercial','.totalClass');		
	}else{
		$("#ESCEWCForm").hide();
		$("#ESCForm").hide();
		$(".escDiv").show();
		$(".ewcDiv").show();
	}

	$(".escewcDiv").click(function() {
		var radioValueSel = $("input[name='escOrEwc']:checked").val();
		if(radioValueSel==='ESC'){
			$("#ESCForm").show();
			$("#ESCEWCForm").hide();
			reorderConnection();
		}else{
			$("#ESCEWCForm").show();
			$("#ESCForm").hide();
			reOrderTabIdSequence('.residential','.commercial','.totalClass');
		}
	});
	
	var radioValuedp = $("input[name='whetherDPRoad']:checked").val();
	if(radioValuedp==='Y'){
		$("#dpRoadDiv").show();
	}else{
		$("#dpRoadDiv").hide();
	}
	
	$(".dproadClass").click(function() {
		var radioValueSel = $("input[name='whetherDPRoad']:checked").val();
		if(radioValueSel==='Y'){
			$("#dpRoadDiv").show();
		}else{
			$("#dpRoadDiv").hide();
		}
	});
		
	prepareptDateTag();
	getBlockUpTo();
	getBlockPeriodYears();

	
	jQuery('.hasDecimalWithNegative').keyup(function () { 
	    this.value = this.value.replace(/[^0-9\.-]/g,'');
	});
	
	reOrderTabIdMisuse('.misuseClass');
	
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

	

});

$('body').on('focus',".hasNumber", function(){
	$('.hasNumber').keyup(function (e) { 
		 this.value = this.value.replace(/[^0-9]/g,'');
	});
});		

function yearLength(){	
	$('.datepickerEWC').each(function () {    	
            var fieldValue = $(this).val();
            if (fieldValue.length > 10) {
                    $(this).val(fieldValue.substr(0, 10));
            }
    })
    $('.datepicker').each(function () {    	
            var fieldValue = $(this).val();
            if (fieldValue.length > 10) {
                    $(this).val(fieldValue.substr(0, 10));
            }
    })
	$('.dateClass').each(function () {    	
                var fieldValue = $(this).val();
                if (fieldValue.length > 10) {
                        $(this).val(fieldValue.substr(0, 10));
                }
        })
    
    
}

function viewApplication() {
	var appId = $('#appId').val();
	var requestData = {
		'applicationNumber' : appId
	}
	var returnData = __doAjaxRequest('NoDuesApplicationForm.html?getApplicationData', 'POST', requestData, false, 'html');
	openPopupWithResponse(returnData);
}

function adcrView(){	
	var appId = $('#appId').val();
	var requestData = {
		'applicationNumber' : appId
	}
	var returnData = __doAjaxRequest('ADCRDocumentViewController.html?getDocumentDetails', 'POST', requestData,false, 'html');
	openPopupWithResponse(returnData);
}

function prepareptDateTag() {
	var dateFields = $('.datepickerEWC');
	dateFields.each(function () {
		var fieldValue = $(this).val();
		if (fieldValue.length > 10) {
			$(this).val(fieldValue.substr(0, 10));
		}
	});
	var dateFields1 = $('.datepicker');
	dateFields1.each(function () {
		var fieldValue = $(this).val();
		if (fieldValue.length > 10) {
			$(this).val(fieldValue.substr(0, 10));
		}
	});
}

function reOrderTabIdSequence(classNameFirst,classNamesecond,classNameTotal) {
	
		$(classNameFirst).each(function(i) {
			var count=i+1;
			$(this).find("input:text:eq(0)").attr("id", "srNoEWC" + (i)).attr("value",(count));
			   $(this).find("select:eq(0)").attr("id", "descOfPlan" + (i)).attr("name", "escEwcDTO[" + (i) + "].descOfPlan");
			   $(this).find("input:text:eq(1)").attr("id", "adteappEWC" + (i)).attr("name", "escEwcDTO[" + (i) + "].dateOfApprv").attr("onblur", "getTotalBuaAndBaseEWC(" + (i) + ")");
			   $(this).find("input:text:eq(2)").attr("id", "resbuaAEwc" + (i)).attr("name", "escEwcDTO[" + (i) + "].resBuaArea").attr("onblur", "getTotalBuaAndBaseEWC(" + (i) + ",'res')");
			   $(this).find("input:text:eq(3)").attr("id", "resbaseAEwc" + (i)).attr("name", "escEwcDTO[" + (i) + "].resBasementArea").attr("onblur", "getTotalBuaAndBaseEWC(" + (i) + ",'res')");
			   $(this).find("input:text:eq(4)").attr("id", "rescovAEwc" + (i)).attr("name", "escEwcDTO[" + (i) + "].resCoveredArea").attr("onblur", "getTotalBuaAndBaseEWC(" + (i) + ",'res')");
			   $(this).find("input:text:eq(5)").attr("id", "reseligibleAreaEwc" + (i)).attr("name", "escEwcDTO[" + (i) + "].resEligibleArea");
			   $(this).find("input:text:eq(6)").attr("id", "resresEwcRate" + (i)).attr("name", "escEwcDTO[" + (i) + "].resEwcRate");
			   $(this).find("input:text:eq(7)").attr("id", "resescEwcRate" + (i)).attr("name", "escEwcDTO[" + (i) + "].escRate");
			   $(this).find("input:text:eq(8)").attr("id", "resewcAmountPayable" + (i)).attr("name", "escEwcDTO[" + (i) + "].resEwcAmountPayable");
			   $(this).find("input:text:eq(9)").attr("id", "resescAmountPayable" + (i)).attr("name", "escEwcDTO[" + (i) + "].resEscAmountPayable");
	
			   $(this).find("input:text:eq(10)").attr("id", "blockYear" + (i)).attr("name", "escEwcDTO[" + (i) + "].blockPeriodYear").attr("onblur", "getBlockPeriodAmnt(" + (i) + ")");
			   $(this).find("input:text:eq(11)").attr("id", "ewcCutOff" + (i)).attr("name", "escEwcDTO[" + (i) + "].ewcChargesCutOff");
			   $(this).find("input:text:eq(12)").attr("id", "escCutOff" + (i)).attr("name", "escEwcDTO[" + (i) + "].escChargesCutOff");
			   $(this).find("input:text:eq(13)").attr("id", "receiptEWC" + (i)).attr("name", "escEwcDTO[" + (i) + "].receiptNo").attr("onblur", "getReceiptData(" + (i) + ",'ewc')"); 
			   $(this).find("input:text:eq(14)").attr("id", "payModeEWC" + (i)).attr("name", "escEwcDTO[" + (i) + "].paymentMade");
			   $(this).find("input:text:eq(15)").attr("id", "payDateEWC" + (i)).attr("name", "escEwcDTO[" + (i) + "].paymentDate");
			   $(this).find("input:text:eq(16)").attr("id", "resPaybal" + (i)).attr("name", "escEwcDTO[" + (i) + "].resPaymentBalance");
			   $(this).find("input:text:eq(17)").attr("id", "comment" + (i)).attr("name", "escEwcDTO[" + (i) + "].comments");
			   $(this).closest("tr").attr("id", "resrow" + (i));
			   $(this).find("#deleteEWCConnection").attr("onclick", "removeEWCConnection(" + (i) + ")");
			   $(this).find("input:hidden:eq(0)").attr("id", "isDeleted" + (i)).attr("name", "escEwcDTO[" + (i) + "].isDeleted").attr("value","N");
			   
		});
		$(classNamesecond).each(function(i) {
			 $(this).find("input:text:eq(0)").attr("id", "combuaAEwc" + (i)).attr("name", "escEwcDTO[" + (i) + "].comBuaArea").attr("onblur", "getTotalBuaAndBaseEWC(" + (i) + ",'com')");
			   $(this).find("input:text:eq(1)").attr("id", "combaseAEwc" + (i)).attr("name", "escEwcDTO[" + (i) + "].comBasementArea").attr("onblur", "getTotalBuaAndBaseEWC(" + (i) + ",'com')");
			   $(this).find("input:text:eq(2)").attr("id", "comcovAEwc" + (i)).attr("name", "escEwcDTO[" + (i) + "].comCoveredArea").attr("onblur", "getTotalBuaAndBaseEWC(" + (i) + ",'com')");
			   $(this).find("input:text:eq(3)").attr("id", "comeligibleAreaEwc" + (i)).attr("name", "escEwcDTO[" + (i) + "].comEligibleArea");
			   $(this).find("input:text:eq(4)").attr("id", "comresEwcRate" + (i)).attr("name", "escEwcDTO[" + (i) + "].comEwcRate");
			   $(this).find("input:text:eq(5)").attr("id", "comescEwcRate" + (i)).attr("name", "");
			   $(this).find("input:text:eq(6)").attr("id", "comewcAmountPayable" + (i)).attr("name", "escEwcDTO[" + (i) + "].comEwcAmountPayable");
			   $(this).find("input:text:eq(7)").attr("id", "comescAmountPayable" + (i)).attr("name", "escEwcDTO[" + (i) + "].comEscAmountPayable");
			  
			   $(this).find("input:text:eq(8)").attr("id", "comPaybal" + (i)).attr("name", "escEwcDTO[" + (i) + "].comPaymentBalance");
			   $(this).closest("tr").attr("id", "comrow" + (i));
		});
		
		$(classNameTotal).each(function(i) {
			 $(this).find("input:text:eq(0)").attr("id", "totalBuaA" + (i)).attr("name", "totalEscEwcDTO[" + (i) + "].totalBuaArea");
			   $(this).find("input:text:eq(1)").attr("id", "totalBaseA" + (i)).attr("name", "totalEscEwcDTO[" + (i) + "].totalBasementArea");
			   $(this).find("input:text:eq(2)").attr("id", "totalCover" + (i)).attr("name", "totalEscEwcDTO[" + (i) + "].totalCoveredArea");
			   $(this).find("input:text:eq(3)").attr("id", "totalEligible" + (i)).attr("name", "totalEscEwcDTO[" + (i) + "].totalBuaPlusBasement");
			   $(this).find("input:text:eq(4)").attr("id", "totalEwcPay" + (i)).attr("name", "totalEscEwcDTO[" + (i) + "].totalEwcAmountPayable");
			   $(this).find("input:text:eq(5)").attr("id", "totalEscPay" + (i)).attr("name", "totalEscEwcDTO[" + (i) + "].totalEscAmountPayable");
			   $(this).find("input:text:eq(6)").attr("id", "totalPayBal" + (i)).attr("name", "totalEscEwcDTO[" + (i) + "].totalPaymentBalance");
			   $(this).closest("tr").attr("id", "totalrow" + (i));
		});
		$(classNameFirst).each(function(i) {
		getTotalBuaAndBaseEWC(i,'res');
		getTotalBuaAndBaseEWC(i,'com');
		getReceiptData(i,'ewc');		
		});
		
}

function removeEWCConnection(index){
	if($('#tbl2 tr').size()>6){
	$("#resrow"+index).remove();
	$("#comrow"+index).remove();
	$("#totalrow"+index).remove();
	var data = {"deletedRow" : index};
	var URL = 'NoDuesChargesCalculator.html?deletedEWC';
	var returnData = __doAjaxRequest(URL, 'POST', data, false);
	reOrderTabIdSequence('.residential','.commercial','.totalClass');  
	getTotalBuaAndBaseEWC(index,'');
	}else{
		var msg="can not remove";
		showErrormsgboxTitle(msg);
	}
}




function removeConnection(cntConnection)
{
	
/* $('#tbl2 tr:last-child').remove(); */
if($('#tbl1 tr').size()>4){
	$("#row"+cntConnection).remove();
	var data = {"deletedRow" : cntConnection};
	var URL = 'NoDuesChargesCalculator.html?deletedESC';
	var returnData = __doAjaxRequest(URL, 'POST', data, false);
	reorderConnection();
	cntConnection--;
	}else{
		var msg="can not remove";
			showErrormsgboxTitle(msg);
	}
}

function reorderConnection()
{
	
$('.appendableClass').each(function(i) {
	
	var count=i+1;
	$(this).find("input:text:eq(0)").attr("id", "SrNo" + (i)).attr("value",(count));
   $(this).find("select:eq(0)").attr("id", "descOfPlan" + (i)).attr("name", "escDTO[" + (i) + "].descOfPlan");
   $(this).find("input:text:eq(1)").attr("id", "adteapp" + (i)).attr("name", "escDTO[" + (i) + "].dateOfApprv").attr("onblur", "getESCRate(" + (i) + ")");
   $(this).find("input:text:eq(2)").attr("id", "buaA" + (i)).attr("name", "escDTO[" + (i) + "].buaArea").attr("onblur", "getTotalBuaAndBase(" + (i) + ")");
   $(this).find("input:text:eq(3)").attr("id", "baseA" + (i)).attr("name", "escDTO[" + (i) + "].basementArea").attr("onblur", "getTotalBuaAndBase(" + (i) + ")");
   $(this).find("input:text:eq(4)").attr("id", "bpbA" + (i)).attr("name", "escDTO[" + (i) + "].buaPlusBasement");
   $(this).find("input:text:eq(5)").attr("id", "covA" + (i)).attr("name", "escDTO[" + (i) + "].coveredArea").attr("onblur", "getTotalBuaAndBase(" + (i) + ")");
   $(this).find("input:text:eq(6)").attr("id", "addA" + (i)).attr("name", "escDTO[" + (i) + "].additionalArea").attr("onblur", "getTotalBuaAndBase(" + (i) + ")").attr("readOnly","true");
   $(this).find("input:text:eq(7)").attr("id", "escRate" + (i)).attr("name", "escDTO[" + (i) + "].escRate");
   $(this).find("input:text:eq(8)").attr("id", "amtPay" + (i)).attr("name", "escDTO[" + (i) + "].amountPayable");  
   $(this).find("input:text:eq(9)").attr("id", "receipt" + (i)).attr("name", "escDTO[" + (i) + "].receiptNo").attr("onblur", "getReceiptData(" + (i) + ",'esc')"); 
   $(this).find("input:text:eq(10)").attr("id", "payMode" + (i)).attr("name", "escDTO[" + (i) + "].paymentMade");
   $(this).find("input:text:eq(11)").attr("id", "payDate" + (i)).attr("name", "escDTO[" + (i) + "].paymentDate");
   $(this).find("input:text:eq(12)").attr("id", "payBal" + (i)).attr("name", "escDTO[" + (i) + "].paymentBalance");
   $(this).find("input:text:eq(13)").attr("id", "comments" + (i)).attr("name", "escDTO[" + (i) + "].comments");
	$(this).closest("tr").attr("id", "row" + (i));
   $(this).find("#deleteConnection").attr("onclick", "removeConnection(" + (i) + ")");
   $(this).find("input:hidden:eq(0)").attr("id", "isDeleted" + (i)).attr("name", "escDTO[" + (i) + "].isDeleted").attr("value","N");
   getESCRate(i);
   getReceiptData(i,'esc');
});

setTotalbuaAndBAse();
getTotalCoverdArea();
getTotalAdditionalArea('0');
setotalChargePayable();
setTotalPayMade();
setTotalPayableBalance();

}
function getTotalBuaAndBase(index){
	
	var bua=$("#buaA"+index).val();
	var base=$("#baseA"+index).val();
	$("#bpbA"+index).val(+bua + +base);
	getESCRate(index);
	getReceiptData(index,'esc');
}

function setTotalbuaAndBAse(){
	var buaClass=0;
	var baseClass=0;
	$('.buaAreaClass').each(function(i) {
		var data=$("#buaA"+i).val();
		if(data!='' && data!=undefined){
		buaClass+=+data ;
		}
		$("#totalBUA").val(buaClass);
	});
	$('.basementClass').each(function(i) {
		var data=$("#baseA"+i).val();
		if(data!='' && data!=undefined){
			baseClass+=+data;
		}
		$("#totalBase").val(baseClass);
	});
	$("#totalBuaPBase").val(+buaClass+ +baseClass);
}
function getTotalCoverdArea(){
	var result=0;
	$('.coverClass').each(function(i) {
		var data=$("#covA"+i).val();
		if(data!='' && data!=undefined){
			result+=+data;
		}
		$("#totalCovArea").val(result);
	});
}
function getTotalAdditionalArea(index){
	var result=0;
	$('.additionalClass').each(function(i) {
		
		var data=$("#addA"+i).val();
		if(data!='' && data!=undefined){
			result+=+data;
		}
		$("#totalAddArea").val(result);
	});
}



function getESCRate(index) {
	
	var date=$("#adteapp"+index).val();
	var totalbpb=$("#bpbA"+index).val();
	var baseArea=$("#baseA"+ index).val();
	var eligibleAresForAmount=0;
	var cover=$("#covA"+index).val();
	// var addArea=$("#addA" +index).val();
	var from = date.split("/");
	
	var date = new Date(from[2], from[1] - 1, from[0])
	var compareDate=new Date(2015, 4 - 1, 1); // 1 APRIL 2015
	if(date>=compareDate){
		eligibleAresForAmount=+baseArea + +cover;
		// eligibleAresForAmount=+addArea;
	}else{
		eligibleAresForAmount=+totalbpb;
	}
	
	var previousAreaForAmount=0;
	if(index>0){
		var secondLastRowindex = index -1;
		
		/*
		 * for(i=0;i<index;i++){ var date1=$("#adteapp"+i).val(); var
		 * totalbpbp=$("#bpbA"+i).val(); var baseArea1=$("#baseA"+ index).val();
		 * var coverp=$("#covA"+i).val(); var fromp = date1.split("/") var date1 =
		 * new Date(fromp[2], fromp[1] - 1, fromp[0]) var compareDatep=new
		 * Date(2015, 4 - 1, 1); if(date1>=compareDatep){
		 * previousAreaForAmount=+previousAreaForAmount + +baseArea1 + +coverp;
		 * }else{ previousAreaForAmount=+previousAreaForAmount + +baseArea1; } }
		 */
		

		var totalbpbp=$("#bpbA"+secondLastRowindex).val();
		var baseArea1=$("#baseA"+ secondLastRowindex).val();
		var coverp=$("#covA"+secondLastRowindex).val();	
		
		var date1=$("#adteapp"+index).val();
		if(date1 != undefined){
		var fromp = date1.split("/");
		var date1 = new Date(fromp[2], fromp[1] - 1, fromp[0])
		var compareDatep=new Date(2015, 4 - 1, 1);
		
		
		if(date1>=compareDatep){
					previousAreaForAmount=+previousAreaForAmount + +baseArea1 + +coverp;			
		}else{					
				previousAreaForAmount=+previousAreaForAmount + +totalbpbp;						
		}
		}
		
	}
	eligibleAresForAmount=eligibleAresForAmount-previousAreaForAmount;
	$("#addA" +index).val(eligibleAresForAmount);
	
	var requestData = {
			"approvalDate":$("#adteapp"+index).val(),
			"EscOrEwc":"ESC",
			"totalArea":eligibleAresForAmount
	};
	var URL = 'NoDuesChargesCalculator.html?getBaseRate';
	if(eligibleAresForAmount!=null && eligibleAresForAmount!='' && eligibleAresForAmount!=undefined && $("#adteapp"+index).val()!=""){
	var ajaxResponse = __doAjaxRequest(URL, 'POST', requestData, false, 'json');
	if(ajaxResponse && ajaxResponse!="Internal Server Error."){
		$.each( ajaxResponse, function( key, value ) {
			var keyArray=key.split(',');
			$("#amtPay"+index).val(Math.round(+value));
			$("#escRate"+index).val(+keyArray[1]);
		});
		}
	}else{
		$("#amtPay"+index).val(0.0);
		$("#escRate"+index).val(0.0);
	}
	$("#payBal"+index).val($("#amtPay"+index).val());
	setotalChargePayable();
	setTotalPayableBalance();
	setTotalbuaAndBAse();
	getTotalCoverdArea();
	getTotalAdditionalArea();
  }

function setotalChargePayable(){
	var totalPayable=0;
	$('.amtPayableClass').each(function(i) {
		var data=$("#amtPay"+i).val();
		if(data!='' && data!=undefined){
			totalPayable+=+data;
		}
		$("#totalPayable").val(totalPayable);
		$("#totalPayBal").val(totalPayable);
	});
}

function getReceiptData(index,methodFor){
	
	var receiptNo='';
	var type='';
	
	if(methodFor==='esc'){
		receiptNo=	$("#receipt"+index).val();
		type='esc';
	}else if(methodFor==='pro'){
		receiptNo=	$("#receiptNoPRO"+index).val();
		type='pro';
	}
	else if(methodFor==='ewc'){
		receiptNo=	$("#receiptEWC"+index).val();
		type='ewc';
	}
	if(receiptNo !=""){
	var requestData = {
			"receiptNo":receiptNo,
			"type":type
	};
	var URL = 'NoDuesChargesCalculator.html?fetchReceiptDataTaxWise';
	var ajaxResponse = __doAjaxRequest(URL, 'POST', requestData, false, 'json');
	if(ajaxResponse){
		var result=ajaxResponse[0];
		if(result!=undefined && result!=null && result!="I"){
		var amount=result[0];
		var date=result[1];
		if(methodFor==='esc'){
			$("#payDate"+index).val(date);
			var amountPayable=$("#amtPay"+index).val();
			if(amount>0){
				amountPayable=+amountPayable - +amount;
				/* if(amountPayable>=0){ amount should be in negative */  
					$("#payBal"+index).val(amountPayable);
				/*
				 * }else{ $("#payBal"+index).val(0.0); }
				 */
			$("#payMode"+index).val(amount);
			}else{
				$("#payBal"+index).val(amountPayable);	
				$("#payMode"+index).val(0.0);
			}
			setTotalPayMade();
			setTotalPayableBalance();
		}else if(methodFor==='ewc'){
			$("#payDateEWC"+index).val(date);
			adjustReceiptAmount(index,amount);
		}
		else if(methodFor==='pro'){
			$("#amountPaidPro"+index).val(amount);
			$("#paymentDatePro"+index).val(date);
			var balanceAmonut=+$("#proRataAmountPayable"+index).val() - +amount;
			/* if(balanceAmonut>=0){ */
			$("#balanceAmountPro"+index).val(balanceAmonut);
		/*
		 * }else{ $("#balanceAmountPro"+index).val(0.0); }
		 */
			setProRataBalanceAmount();
		}
		}else{
			if(methodFor==='esc'){
				$("#receipt"+index).val('');
				$("#payDate"+index).val('');
				var amountPayable=$("#amtPay"+index).val();
					$("#payBal"+index).val(amountPayable);	
					$("#payMode"+index).val('');
				setTotalPayMade();
				setTotalPayableBalance();
			}else if(methodFor==='ewc'){
				$("#receiptEWC"+index).val('');
				$("#payDateEWC"+index).val('');
				adjustReceiptAmount(index,0);
			}
			else if(methodFor==='pro'){
				$("#receiptNoPRO"+index).val('');
				$("#amountPaidPro"+index).val('');
				$("#paymentDatePro"+index).val('');
				$("#balanceAmountPro"+index).val($("#proRataAmountPayable"+index).val());
				setProRataBalanceAmount();
			}
			var msg="Please enter valid receipt no.";
			showErrormsgboxTitle(msg);
		}
	}else{
		var msg="Please enter valid receipt no.";
		showErrormsgboxTitle(msg);
	}
	}
}

function adjustReceiptAmount(index,amount){
	
	var balPayMadeAmount=0;
	var resPayBal =0;
	if(index==0){
		// resPayBal=+$("#resewcAmountPayable"+index).val() +
		// +$("#resescAmountPayable"+index).val() + +$("#ewcCutOff"+index).val()
		// + +$("#escCutOff"+index).val();
		resPayBal=+$("#resewcAmountPayable"+index).val() + +$("#resescAmountPayable"+index).val();
	}else{
		resPayBal=+$("#resewcAmountPayable"+index).val() + +$("#resescAmountPayable"+index).val();
	}
	var comPayBal=+$("#comewcAmountPayable"+index).val() + +$("#comescAmountPayable"+index).val();
	if(amount>0){
		resPayBal=+resPayBal - +amount;
		balPayMadeAmount=resPayBal;
		if(resPayBal>=0){
		$("#resPaybal"+index).val(resPayBal);
		}else{
			$("#resPaybal"+index).val(0);
		}
		if(balPayMadeAmount<0){
			comPayBal=+comPayBal - +Math.abs(balPayMadeAmount);			
			balPayMadeAmount=comPayBal;
			/* if(comPayBal>=0){ */
				$("#comPaybal"+index).val(comPayBal);
				/*
				 * }else{ $("#comPaybal"+index).val(0); }
				 */
			$("#totalPayBal"+index).val(balPayMadeAmount);
		}
	$("#payModeEWC"+index).val(amount);
	setEWCPaymentMadeTotal(index);
	setEWCPaymentBalanceTotal(index);
	}else{
		$("#payModeEWC"+index).val('');
		setEWCPaymentMadeTotal(index);
		setEWCPaymentBalanceTotal(index);
	}
}

 function setTotalPayMade(){
	 var totalPaid=0;
		$('.paymenMadeClass').each(function(i) {
			var data=$("#payMode"+i).val();
			if(data!='' && data!=undefined){
				totalPaid+=+data;
			}
			$("#totalPayMade").val(totalPaid);
		});
 }

function setTotalPayableBalance(){
	var totalPayable=0;
	$('.payableBalanceClass').each(function(i) {
		var data=$("#payBal"+i).val();
		if(data!='' && data!=undefined){
			totalPayable+=+data;
		}
		if(totalPayable>0){
		$("#totalPayBal").val(totalPayable);
		}else{
			$("#totalPayBal").val(0);	
		}
	});
}

function getTotalBuaAndBaseEWC(index,id){
	
	if(id==='' || id===undefined){
		$.each( wcArray, function(i, value) {
			getEscEwcRate(index,value);
			getReceiptData(index,'ewc');
		});
	}else{
		getEscEwcRate(index,id);
		getReceiptData(index,'ewc');
	}
	setAdditionalEscEwcAmnt();
}


function getEscEwcRate(index,id) {
	
	var date=$("#adteappEWC"+index).val();
	var bua=$("#"+id+"buaAEwc"+index).val();
	var base=$("#"+id+"baseAEwc"+index).val();
	var totalbpb=+bua + +base;
	var eligibleAresForAmount=0;
	var cover=$("#"+id+"covAEwc"+index).val();
	var from = date.split("/");
	var date = new Date(from[2], from[1] - 1, from[0])
	var compareDate=new Date(2015, 4 - 1, 1);
	if(date>=compareDate){
		eligibleAresForAmount=+base + +cover;
	}else{
		eligibleAresForAmount=+totalbpb;
	}
	
	
	var previousAreaForAmount=0;
	if(index>0){/*
				 * var i; for(i=0;i<index;i++){ var
				 * date1=$("#adteappEWC"+i).val(); var
				 * buap=$("#"+id+"buaAEwc"+i).val(); var
				 * basep=$("#"+id+"baseAEwc"+i).val(); var totalbpbp=+buap +
				 * +basep; var coverp=$("#"+id+"covAEwc"+i).val(); var fromp =
				 * date1.split("/") var date1 = new Date(fromp[2], fromp[1] - 1,
				 * fromp[0]) var compareDatep=new Date(2015, 4 - 1, 1);
				 * if(date1>=compareDatep){
				 * previousAreaForAmount=+previousAreaForAmount + +totalbpbp +
				 * +coverp; }else{ previousAreaForAmount=+previousAreaForAmount +
				 * +totalbpbp; } }
				 */
		var secondLastRowindex = index -1;		
		
		var buap=$("#"+id+"buaAEwc"+secondLastRowindex).val();
		var basep=$("#"+id+"baseAEwc"+secondLastRowindex).val();
		var totalbpbp=+buap + +basep;
		var coverp=$("#"+id+"covAEwc"+secondLastRowindex).val();
		
		var date1=$("#adteappEWC"+index).val();
		if(date1 != undefined){
		var fromp = date1.split("/")
		var date1 = new Date(fromp[2], fromp[1] - 1, fromp[0])
		var compareDatep=new Date(2015, 4 - 1, 1);
		
		
		if(date1>=compareDatep){
			previousAreaForAmount=+previousAreaForAmount + +basep + +coverp;
		}else{
			previousAreaForAmount=+previousAreaForAmount + +totalbpbp;
		}
		
		}
	
	}
	eligibleAresForAmount=eligibleAresForAmount-previousAreaForAmount;
	$("#"+id+"eligibleAreaEwc" +index).val(eligibleAresForAmount);
	
	var requestData = {
			"approvalDate":$("#adteappEWC"+index).val(),
			"EscOrEwc":"EWC",
			"totalArea":eligibleAresForAmount,
			"id" : id
	};
	
	var URL = 'NoDuesChargesCalculator.html?getBaseRate';
	if(eligibleAresForAmount!=null && eligibleAresForAmount!='' && eligibleAresForAmount!=undefined && $("#adteappEWC"+index).val()!=""){
	var ajaxResponse = __doAjaxRequest(URL, 'POST', requestData, false, 'json');
	if(ajaxResponse  && ajaxResponse!="Internal Server Error."){
		$.each( ajaxResponse, function( key, value ) {
			
			var keyArray=key.split(',');
			if(keyArray[0]==='EWC'){
				// $("#"+id+"ewcAmountPayable"+index).val(value);
				$("#"+id+"resEwcRate"+index).val(keyArray[1]);
				$("#"+id+"ewcAmountPayable"+index).val(Math.round($("#"+id+"eligibleAreaEwc"+index).val() * keyArray[1]));
			}else if(keyArray[0]==='ESC'){
				$("#"+id+"escAmountPayable"+index).val(value);	
				$("#"+id+"escEwcRate"+index).val(keyArray[1]);
			}
		});
		}
	// $("#"+id+"ewcAmountPayable"+index).val($("#"+id+"resEwcRate"+index).val()*$("#"+id+"eligibleAreaEwc"+index).val());
	$("#"+id+"escAmountPayable"+index).val(Math.round($("#"+id+"escEwcRate"+index).val()*$("#"+id+"ewcAmountPayable"+index).val()));
	}else{
		$("#"+id+"ewcAmountPayable"+index).val(0.0);
		$("#"+id+"escAmountPayable"+index).val(0.0);	
		$("#"+id+"eligibleAreaEwc"+index).val(0.0);
		$("#"+id+"resEwcRate"+index).val(0.0);
		$("#"+id+"escEwcRate"+index).val(0.0);
	}
	var ewcAmount=$("#"+id+"ewcAmountPayable"+index).val();
	var escAmount=$("#"+id+"escAmountPayable"+index).val();	
	$("#"+id+"Paybal"+index).val(+ewcAmount + +escAmount);
	setEWCBuaTotal(index);
	setEwcBaseTotal(index);
	setCoveredTotal(index);
	setEligibleAreaTotal(index);
	setTotalEWCPayable(index);
	setTotalESCPayable(index);	
	getBlockPeriodAmnt(index);
	setEWCPaymentMadeTotal(index);	
	var amount=$("#payModeEWC"+index).val();
	adjustReceiptAmount(index,amount);
	setEWCPaymentBalanceTotal(index);	
	
  }

function setAdditionalEscEwcAmnt(){
	var aescAmnt=0;
	var aewcAmnt=0;
	$('.ewcPaymentMade').each(function(i) {		
		var data=$("#ewcCutOff"+i).val();
		var data2=$("#escCutOff"+i).val();
		if(data !=''){
			aewcAmnt=+aewcAmnt + +data;
		}
		if(data2 !=''){
			aescAmnt=+aescAmnt + +data2;
		}
	});
	var amnt1 = 0;
	var amnt2=0;
	if(!isNaN($("#aewcRecptAmnt").val())){
		amnt1=aewcAmnt - $("#aewcRecptAmnt").val();
	}
	if(!isNaN($("#aescRecptAmnt").val())){
		amnt2=aescAmnt - $("#aescRecptAmnt").val();
	}
	
	if(amnt1>0){
		$("#aewcAmount").val(amnt1);
	}else{
		$("#aewcAmount").val(0);
	}	
	if(amnt2>0){
		$("#aescAmount").val(amnt2);
	}else{
		$("#aescAmount").val(0);
	}	
}

function setEWCBuaTotal(index){
	var totalbuaPayable=0;
	$.each( wcArray, function(count, value) {
		var buap=$("#"+value+"buaAEwc"+index).val();
		totalbuaPayable=+totalbuaPayable + +buap;
	});
	$("#totalBuaA"+index).val(totalbuaPayable);
}
function setEwcBaseTotal(index){
	var totalbuaPayable=0;
	$.each( wcArray, function(count, value) {
		var buap=$("#"+value+"baseAEwc"+index).val();
		totalbuaPayable=+totalbuaPayable + +buap;
	});
	$("#totalBaseA"+index).val(totalbuaPayable);
}
function setCoveredTotal(index){
	var totalbuaPayable=0;
	$.each( wcArray, function(count, value) {
		var buap=$("#"+value+"covAEwc"+index).val();
		totalbuaPayable=+totalbuaPayable + +buap;
	});
	$("#totalCover"+index).val(totalbuaPayable);
}
function setEligibleAreaTotal(index){
	var totalbuaPayable=0;
	$.each( wcArray, function(count, value) {
		var buap=$("#"+value+"eligibleAreaEwc"+index).val();
		totalbuaPayable=+totalbuaPayable + +buap;
	});
	$("#totalEligible"+index).val(totalbuaPayable);
}
function setTotalEWCPayable(index){
	
	var totalbuaPayable=0;
	$.each( wcArray, function(count, value) {
		var buap=$("#"+value+"ewcAmountPayable"+index).val();
		totalbuaPayable=+totalbuaPayable + +buap;
	});
	$("#totalEwcPay"+index).val(totalbuaPayable);
	
	
	var finalTotal=0;
	$('.totalEwcPayClasss').each(function(i) {
		var data=$("#totalEwcPay"+i).val();
		finalTotal=+finalTotal + +data;
	});
	$("#totalEwcAmountPayable").val(finalTotal);
}
function setTotalESCPayable(index){
	
	var totalbuaPayable=0;
	$.each( wcArray, function(count, value) {
		var buap=$("#"+value+"escAmountPayable"+index).val();
		totalbuaPayable=+totalbuaPayable + +buap;
	});
	$("#totalEscPay"+index).val(totalbuaPayable);
	
	var finalTotal=0;
	$('.totalEscPAyClasss').each(function(i) {
		var data=$("#totalEscPay"+i).val();
		finalTotal=+finalTotal + +data;
	});
	$("#totalEscAmountPayable").val(finalTotal);
}
function setEWCPaymentMadeTotal(index){
	var finalTotal=0;
	$('.ewcPaymentMade').each(function(i) {
		
		var data=$("#payModeEWC"+i).val();
		finalTotal=+finalTotal + +data;
	});
	$("#totalPaymentMade").val(finalTotal);
}
function setEWCPaymentBalanceTotal(index){
	
	var totalbuaPayable=0;
	var totalbal=0;
	$.each( wcArray, function(count, value) {
		
		var buap=$("#"+value+"Paybal"+index).val();
		totalbuaPayable=+totalbuaPayable + +buap;
		var balPay=$("#totalPayBal"+index).val();
		totalbal=+totalbal + +balPay;
	});
	/*
	 * if($("#receiptEWC"+index).val()=="" || $("#receiptEWC"+index).val()
	 * ==undefined){
	 */
		$("#totalPayBal"+index).val(totalbuaPayable);
	/*
	 * }else{ $("#totalPayBal"+index).val(totalbal); }
	 */	
	var finalTotal=0;
	$('.totalPaBlanaceClasss').each(function(i) {
		var data=$("#totalPayBal"+i).val();
		finalTotal=+finalTotal + +data;
	});
	if(finalTotal>0){
	$("#totalPaymentBalance").val(finalTotal);
	}else{
	$("#totalPaymentBalance").val(0);	
	}
}

function showAmountTD(index){
	var option=$("#priorIodIoa"+index).val();
	if(option==='Y'){
		$("#layLenthOpt"+index).hide();
		$("#workCompOpt"+index).hide();
		$("#NoteOpt"+index).hide();
		$("#ConditionOpt"+index).hide();
		$("#legthOption"+index).hide();
		$("#AmountOPt"+index).hide();
		$("#ReceiptOpt"+index).hide();
		$("#AmountPaidOpt"+index).hide();
		$("#PayDateOpt"+index).hide();
		$("#BalanceOpt"+index).hide();
		$("#fileUploadOpt"+index).hide();
		$("#surRoad"+index).hide();
		$("#sizeWaterMain"+index).hide();
		$("#BlankOpt"+index).show();
	}else{
		$("#layLenthOpt"+index).show();
		$("#BlankOpt"+index).hide();
		$("#workCompOpt"+index).hide();
		$("#NoteOpt"+index).hide();
		$("#ConditionOpt"+index).hide();
		$("#legthOption"+index).show();
		$("#AmountOPt"+index).show();
		$("#ReceiptOpt"+index).show();
		$("#AmountPaidOpt"+index).show();
		$("#PayDateOpt"+index).show();
		$("#BalanceOpt"+index).show();
		$("#fileUploadOpt"+index).show();
		$("#surRoad"+index).show();
		$("#sizeWaterMain"+index).show();
	}
}
function showWorkTD(index){
	var option=$("#partyLayLength"+index).val();
	if(option==='Y'){
		$("#workCompOpt"+index).show();
		$("#NoteOpt"+index).hide();
		$("#ConditionOpt"+index).hide();
		$("#legthOption"+index).hide();
		$("#AmountOPt"+index).hide();
		$("#ReceiptOpt"+index).hide();
		$("#AmountPaidOpt"+index).hide();
		$("#PayDateOpt"+index).hide();
		$("#BalanceOpt"+index).hide();
		$("#fileUploadOpt"+index).hide();
		$("#sizeWaterMain"+index).hide();
		$("#surRoad"+index).hide();
		
	}else{
		$("#workCompOpt"+index).hide();
		$("#NoteOpt"+index).hide();
		$("#ConditionOpt"+index).hide();
		$("#legthOption"+index).show();
		$("#AmountOPt"+index).show();
		$("#ReceiptOpt"+index).show();
		$("#AmountPaidOpt"+index).show();
		$("#PayDateOpt"+index).show();
		$("#BalanceOpt"+index).show();
		$("#fileUploadOpt"+index).show();
		$("#surRoad"+index).show();
		$("#sizeWaterMain"+index).show();
	}
}
function showNoteTD(index){
	var option=$("#workCompCert"+index).val();
	if(option==='Y'){
		$("#NoteOpt"+index).show();	
		$("#ConditionOpt"+index).hide();
	}else if(option==='N'){
		$("#ConditionOpt"+index).show();
		$("#NoteOpt"+index).hide();	
	}else{
		$("#ConditionOpt"+index).hide();
		$("#NoteOpt"+index).hide();		
	}
}

function setProRataBalanceAmount(){
	var finalTotal=0;
	$('.proRataBalanceClass').each(function(i) {
		var data=$("#balanceAmountPro"+i).val();
		finalTotal=+finalTotal + +data;
	});
	$("#proRataTotal").val(finalTotal);
}


function getProRataRate(index) {
	
	var date=new Date();
	var area=0;
	var totalbpb=$("#lengthOfRoad"+index).val().trim();
	if(totalbpb!='' && totalbpb!=undefined){
		area=totalbpb;
	}
	var requestData = {
			"approvalDate":date,
			"EscOrEwc":"PRO",
			"totalArea":area
	};
	var URL = 'NoDuesChargesCalculator.html?getBaseRate';
	
	var ajaxResponse = __doAjaxRequest(URL, 'POST', requestData, false, 'json');
	if(ajaxResponse){
		$.each( ajaxResponse, function( key, value ) {
			$("#proRataAmountPayable"+index).val(+value);
		});
	}
	var amount=$("#amountPaidPro"+index).val();
	var balanceAmonut=+$("#proRataAmountPayable"+index).val() - +amount;
	if(balanceAmonut>=0){
	$("#balanceAmountPro"+index).val(balanceAmonut);
	}else{
		$("#balanceAmountPro"+index).val(0.0);	
	}
	setProRataBalanceAmount();
  }

function setSoughtforSupply(){
	$("#portionWaterSupply").val($("#portionSupplyDesign").val());
}
function eligibilityRes(){
	var eligibility=$('#ocInspectRes option:selected').attr('code');
	if(eligibility==='GTE'){
		$("#resYorN").val('Y');
		$("#test1").text('Yes');
	}else if(eligibility==='LT'){
		$("#resYorN").val('N');
		$("#test1").text('No');
	}else{
		$("#resYorN").val('');
		$("#test1").text('');
	}
}

function eligibilityCom(){
	var eligibility=$('#ocInspectCom option:selected').attr('code');
	if(eligibility==='GTE'){
		$("#comYorN").val('Y');
		$("#test2").text('Yes');
	}else if(eligibility==='LT'){
		$("#comYorN").val('N');
		$("#test2").text('No');
	}else{
		$("#comYorN").val('');
		$("#test2").text('');
	}
}
function getBlockUpTo(){
	var date= $("#grantWaterCon").val();
	var from = date.split("/")
	var addYear=+from[2]+ +2;
	var blockDate = new Date(addYear, from[1] - 1, from[0])
	var compareDate=new Date(2006, 6 - 1, 1);
	
		var newdate = new Date(blockDate);
		newdate.setDate(newdate.getDate() - 1); // minus the date
		var nd = new Date(newdate);
		var months=nd.getMonth()+1;
		var newBlockDate=nd.getDate()+'/'+months+'/'+nd.getFullYear();
		$("#blockUpto").val(newBlockDate);
	if(blockDate>=compareDate){
		$("#conStatusUpto").val('N/A');
		$("#ldFromDate").val('N/A');
		$("#monthsLdCon").val('0');
	}
	if(!($("#grantWaterCon").val()== "" || $("#blockUpto").val()=="")){
	getBlockPeriodYears();
	}
}
function getBlockPeriodYears(){
	
	var cuttingDate= $("#cuttingConsttuct").val();
	if(cuttingDate==""){
		let current_datetime = new Date();
		let formatted_date = current_datetime.getDate() + "/" + (current_datetime.getMonth() + 1) + "/" + current_datetime.getFullYear();
		cuttingDate = formatted_date;
	}
	var blockUpto=$("#blockUpto").val();
	var cutConstDate = cuttingDate.split("/");
	var blockUptoDate = blockUpto.split("/");
	var cutDate = new Date(cutConstDate[2], cutConstDate[1] - 1, cutConstDate[0]);
	var blockDate = new Date(blockUptoDate[2], blockUptoDate[1] - 1, blockUptoDate[0]);
	var notAppStratDate = new Date(2006,5,1);
    var notAppEndDate = new Date(2012,5,15);
    
    if(cuttingDate != ""){
    	$("#conDiameter").prop("disabled", false);
    }
    
    var days=0;
	if(blockDate<notAppStratDate && cutDate<notAppStratDate ){
		days=calculateDaysFromTwoDates(blockDate,cutDate);
	}else if(blockDate>notAppStratDate && cutDate>notAppStratDate && blockDate<notAppEndDate && cutDate<notAppEndDate){
		days=0;
	}else if(blockDate>notAppEndDate && cutDate>notAppEndDate){
		days=calculateDaysFromTwoDates(blockDate,cutDate);
	}else if(blockDate<notAppStratDate && cutDate>notAppStratDate && cutDate<notAppEndDate){
		days=calculateDaysFromTwoDates(blockDate,notAppStratDate);
	}else if(blockDate>notAppStratDate && blockDate<notAppEndDate && cutDate>notAppEndDate){
		days=calculateDaysFromTwoDates(notAppEndDate,cutDate);
	}else if(blockDate<=notAppStratDate && cutDate>notAppEndDate){
		days+=calculateDaysFromTwoDates(blockDate,notAppStratDate);
		days+=calculateDaysFromTwoDates(notAppEndDate,cutDate);
	}
	if(days<0){ // for days can't be negative
		days=0;
	}
	var yearsCount = days / 365;
	$("#blockInYears").val(Math.ceil(yearsCount));
	$("#blockYear0").val($("#blockInYears").val());
	
	var compareDate=new Date(2006, 6 - 1, 1);
	if(blockDate<compareDate){
		var daysDiff=calculateDaysFromTwoDates(blockDate,compareDate);
		var years = Math.ceil(daysDiff / 365);
		var year = blockDate.getFullYear();
		var month = blockDate.getMonth();
		var day = blockDate.getDate();
		var c = new Date(year + years, month, day)
		var months=+c.getMonth() + 1;
		var newconStatusUpto=c.getDate()+'/'+months+'/'+c.getFullYear();
		$("#conStatusUpto").val(newconStatusUpto);
		var newdate = new Date(c);
		newdate.setDate(c.getDate() + 1); // minus the date
		var ldmonths=+newdate.getMonth() + 1;
		var newldFromDate=newdate.getDate()+'/'+ldmonths+'/'+newdate.getFullYear();
		$("#ldFromDate").val(newldFromDate);
		$("#ldUptoDate").val(cuttingDate);
		var months=monthDiff(newdate, cutDate) ;
		$("#monthsLdCon").val(months);
	}
}

function calculateDaysFromTwoDates(dt1,dt2){
	 var difInDays = (parseInt) ((dt2.getTime() - dt1.getTime())/(1000*60*60*24));
     return difInDays;
}

function monthDiff(d1, d2) {
    var months;
    months = (d2.getFullYear() - d1.getFullYear()) * 12;
    months -= d1.getMonth() + 1;
    months += d2.getMonth() + 2;
    return months <= 0 ? 0 : months;
}

function fetchRateAndCalculateAmount(){
	
	var diameter=$("#conDiameter").val();
	var noOfMonths=$("#monthsLdCon").val();
	var requestData = {
			"noOfMonths":noOfMonths,
			"diameter":diameter
	};
	var URL = 'NoDuesChargesCalculator.html?getRateForCcnDiameter';
	var ajaxResponse = __doAjaxRequest(URL, 'POST', requestData, false, 'json');
	if(ajaxResponse){
		$.each( ajaxResponse, function( key, value ) {
			
			$("#monthlyCharge").val(+key);
			$("#ldTotalCharge").val(Math.round(noOfMonths * +key));
		});
	}
	else{
		$("#monthlyCharge").val(0.0);
		$("#ldTotalCharge").val(0.0);
	}
}

$("#tbl1 input[type='text']").click(function () {
	   $(this).select();
	});


$('.mandColorClass').focusout(function () {
	
	if($(this).val()=='' || $(this).val()=='undefined'){
		if(!$(this).hasClass('msg-class')){
			$(this).addClass('msg-class');
			$(this).after( "<label class='error'>This field is required.</label>" );	
		}
	}else{
			$(this).next('label').remove();
			$(this).removeClass('msg-class');
	}
});
	

	$('select').focusout(function () {
		
		if($(this).hasClass('mandColorClass')){
			if($(this).val()=='' || $(this).val()=='undefined' || $(this).val()=='0'){
				if(!$(this).hasClass('msg-class')){
					$(this).addClass('msg-class');
					$(this).after( "<label class='error'>This field is required.</label>" );	
				}
			}else{
				$(this).next('label').remove();
				$(this).removeClass('msg-class');
			}
		}
});
	
	$("#submitdiv").click(function(){
		
	});
	
	
	
	function generateFpLetter(element){
		  
		  var idnId=$("#appId").val();
		  var divName = '.content-page';
			var requestData = {
					"idnId":idnId
			};
		  	var URL = 'NonSlumFPLetter.html?#';
			var ajaxResponse = doAjaxLoading(URL, requestData, 'html',divName);
			$(divName).removeClass('ajaxloader');
			$(divName).html(ajaxResponse);
			prepareTags();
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
			if (decision == "REJECTED") {
				generateRejectionLetter();
			} else {
			var status = saveOrUpdateForm(element, "Your application for new Water connection saved successfully!", 'AdminHome.html', 'saveCharges');
			return status;
			}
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
function viewProcesses3Data(processName){	
	if(processName == "processThreeView"){
		var divName = '.content-page';
		var ajaxResponse = doAjaxLoading('NoDuesChargesCalculator.html?processThreeView', {}, 'html',divName);
		$(divName).removeClass('ajaxloader');
		$(divName).html(ajaxResponse);
		prepareTags();		
		$("#viewPro3Div").html('');
	}else{
		var requestData = {};
		var URL = 'NoDuesChargesCalculator.html?'+processName;
		var ajaxResponse = __doAjaxRequest(URL, 'POST', requestData, false);
		$("#viewPro3Div").html(ajaxResponse);
		$("#Pro3Div").hide();
	}
}

function getBlockPeriodAmnt(index){
	var blckYearPeriod = $("#blockYear"+index).val();
	var tatalEscamnt =$("#totalEscPay"+index).val();
	var tatalEwcamnt = $("#totalEwcPay"+index).val();
	var ewcCharge = 0;
	var escCharge = 0;
	if(!(blckYearPeriod =='' || blckYearPeriod==undefined || tatalEscamnt =='' || tatalEscamnt==undefined || tatalEwcamnt =='' || tatalEwcamnt==undefined)){
		ewcCharge = Math.round(0.25 * tatalEwcamnt * blckYearPeriod);
		escCharge = Math.round(0.25 * tatalEscamnt * blckYearPeriod);
	}
	$("#ewcCutOff"+index).val(ewcCharge);
	$("#escCutOff"+index).val(escCharge);
	setAdditionalEscEwcAmnt();
}

function getReceiptDataAdditional(type){
	var receiptNo='';	
	var amount = 0;
	if(type =='AEWC'){
		receiptNo = $("#aewcReceiptId").val();
	}else if(type =='AESC'){
		receiptNo = $("#aescReceiptId").val();
	}
	if(receiptNo !=""){
	var requestData = {
				"receiptNo":receiptNo,
				"type":type
		};
	
	var URL = 'NoDuesChargesCalculator.html?getReceiptsDetailsTaxWise';
	var ajaxResponse = __doAjaxRequest(URL, 'POST', requestData, false, 'json');
	var result=ajaxResponse[0];
	if(result!=undefined && result!=null && result!="I"){
	amount=result;	
	}
	}
	if(type =='AEWC'){
		$("#aewcRecptAmnt").val(amount);			
	}else if(type =='AESC'){
		$("#aescRecptAmnt").val(amount);			
	}
	setAdditionalEscEwcAmnt();
	
}

function getConnectionDetails(index){
	var requestData = {
			"conNumber":$("#misuseCcn"+index).val(),
	};
  	var URL = 'NoDuesChargesCalculator.html?serachWaterConnectionData';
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
  	var URL = 'NoDuesChargesCalculator.html?calculateMisuseFraudCharge';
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
  	var URL = 'NoDuesChargesCalculator.html?calculateMisuseFraudChargeAmount';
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
  	var URL = 'NoDuesChargesCalculator.html?calculateMisuseFraudCharge';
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
  	var URL = 'NoDuesChargesCalculator.html?calculateMisuseFraudCharge';
  	var	 ajaxResponse =__doAjaxRequest(URL,'POST',requestData, false,'json');
  	$.each( ajaxResponse, function( key, value ) {
  		amount+=+value;
  		// rate+=+key;
  	});
  	$("#frudAmount_"+index).val(amount);
  	// $("#frudApplicablerate_"+index).val(rate);
	}
	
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


function deleteEntry(tableId, obj, ids) {
	if (ids != "1") {
		deleteTableRow(tableId, obj, ids, false);
	}
}

function generateFpLetter(element) {
	var URL = 'NonSlumFPLetter.html?#';
	var idnId = $("#appId").val();
	var divName = '.content-page';
	var requestData = {
		"idnId" : idnId,
		"type" : "NDC"
	};
	var ajaxResponse = doAjaxLoading(URL, requestData, 'html', divName);
	$(divName).removeClass('ajaxloader');
	$(divName).html(ajaxResponse);
	prepareTags();
}

function generateRejectionLetter() {
	var appNo = $("#appId").val();
	var taskId = $("#taskId").val();
	var serviceId = $("#serviceId").val();
	var divName = '.content-page';
	var requestData = {
		"appNo" : appNo,
		"taskId" : taskId,
		"serviceId" : serviceId
	};
	var URL = 'SlumNonSlumRejectionLetter.html?#';
	var ajaxResponse = doAjaxLoading(URL, requestData, 'html', divName);
	$(divName).removeClass('ajaxloader');
	$(divName).html(ajaxResponse);
	prepareTags();
}