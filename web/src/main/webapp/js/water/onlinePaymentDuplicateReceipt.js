
$(document).ready(function() {

	/*$("#connectionListByName").dataTable({
		"oLanguage" : {
			"sSearch" : ""
		},
		"order" : [ [ 1, "desc" ] ],
		"aLengthMenu" : [ [ 5, 10, 15, -1 ], [ 5, 10, 15, "All" ] ],
		"iDisplayLength" : 5,
		"bInfo" : true,
		"lengthChange" : true,
	});*/
	
	$('#searchReceiptDetails').DataTable({
		"oLanguage": { "sSearch": "" } ,
		"aLengthMenu": [ [5, 10, 15, -1], [5, 10, 15, "All"] ],
	    "iDisplayLength" : 5, 
	    "bInfo" : true,
	    "lengthChange": true,
	    "bPaginate": true,
	    "bFilter": true
}); 
});

function getReceiptDetails(element) {

	var txnNo = $("#txnNo").val();
	var TransactionNo = txnNo.trim();
	var URL = 'OnlinePaymentDuplicateReceipt.html?getOnlinePaymentDuplicateReceipt';
	var requestData = {
		'TrancactionId' : TransactionNo
	}
	var divName = '.content-page';
	var ajaxResponse = doAjaxLoading(URL,requestData,'html', divName);
	
	$(divName).removeClass('ajaxloader');
	$(divName).html(ajaxResponse);
	/*$("#consumer_details").removeClass("in");
	$("#meter_details").hide();
	$("#meter_reading_details").hide();
	$("#family_connection").hide();*/
	prepareTags();

}

function viewDuplicateReceipt(receiptId,serviceID) {
	
	window.open("OnlinePaymentDuplicateReceipt.html?getDuplicateOnlineReceiptDetails&TrancactionId=" + receiptId+"&serviceId=" + serviceID,
			"_blank");
}