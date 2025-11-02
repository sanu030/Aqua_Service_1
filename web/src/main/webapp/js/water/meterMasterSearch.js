$(document).ready(function() {
	prepareTags();
	$("#meterDetailsTable").dataTable({
		"oLanguage" : {
			"sSearch" : ""
		},
		"aLengthMenu" : [ [ 5, 10, 15, -1 ], [ 5, 10, 15, "All" ] ],
		"iDisplayLength" : 5,
		"bInfo" : true,
		"lengthChange" : true,
	});
});
	function getMeterDetails(element) {
		
		var meterNo = $("#meterNumber").val();
		var meterNumber=meterNo.trim();
		var URL = 'MeterMasterSearch.html?getMeterDetail';
		var requestData = {
			'meterNo' : meterNo
		}
		var divName = '.content-page';
		var ajaxResponse = doAjaxLoading(URL, requestData, 'html', divName);
		$(divName).removeClass('ajaxloader');
		$(divName).html(ajaxResponse);
		$("#meterNumber").val(meterNumber);
		prepareTags();
		$("#meterDetailsTable").dataTable({
			"oLanguage" : {
				"sSearch" : ""
			},
			"aLengthMenu" : [ [ 5, 10, 15, -1 ], [ 5, 10, 15, "All" ] ],
			"iDisplayLength" : 5,
			"bInfo" : true,
			"lengthChange" : true,
		});
		
	}
