function searchResult(formUrl, actionParam) {
	var errorList = [];
	var appId = $('#refNumber').val();

	var divName = '.content-page';
	var requestData = {
		"appId" : appId
	};

	var ajaxResponse = doAjaxLoading(formUrl + '?' + actionParam, requestData, 'html', divName);
	$(divName).removeClass('ajaxloader');
	$(divName).html(ajaxResponse);
	prepareTags();
	$("#searchDetails").dataTable({
		"oLanguage" : {
			"sSearch" : ""
		},
		"order" : [ [ 0, "asc" ] ],
		"aLengthMenu" : [ [ 5, 10, 15, -1 ], [ 5, 10, 15, "All" ] ],
		"iDisplayLength" : 20,
		"bInfo" : true,
		"ordering" : true,
		"lengthChange" : true,
	});
}
