$(document).ready(function() {
	if ($("#helpDeskFlag").val() == "N") {
		$(".connectionTable").hide();

	} else if ($("#helpDeskFlag").val() == "Y") {
		$(".connectionTable").show();

	}

	prepareTags();
	$("#connectionListId").dataTable({
		"oLanguage" : {
			"sSearch" : ""
		},
		"aLengthMenu" : [ [ 5, 10, 15, -1 ], [ 5, 10, 15, "All" ] ],
		"iDisplayLength" : 5,
		"bInfo" : true,
		"lengthChange" : true,
		"aaSorting" : [],
	});

});

function getConnDetailsByBinderNumber() {
	var binderNumber = $("#binderNumber").val();
	var URL = 'HelpDeskKyc.html?getCcnDataByBinderNumber';
	var requestData = {
		'binderNumber' : binderNumber
	}
	var divName = '.content-page';
	var ajaxResponse = doAjaxLoading(URL, requestData, 'html', divName);
	$(divName).removeClass('ajaxloader');
	$(divName).html(ajaxResponse);
	$(".connectionTable").show();
}

function setFlagForConnEdit(id, editFlagId) {
	var connEditId = id + editFlagId;

	/*
	 * var mobileNumber = "connMasList" + editFlagId + "." + "address" + "." +
	 * "csPhoneNo"; var emailId = "connMasList" + editFlagId + "." + "address" +
	 * "." + "csEmailId";
	 */
	var isChecked = $("#" + connEditId).is(":checked");
	if (isChecked) {
		/*
		 * $("#mobileNumber").attr('disabled', false);
		 * $("#emailId").attr('disabled', false);
		 */
		$("#" + connEditId).val("Y");
	} else {
		/*
		 * $("#mobileNumber").attr('disabled', true);
		 * $("#emailId").attr('disabled', true);
		 */
		$("#" + connEditId).val("N");
	}
}

function saveConnectionEditData(element) {

	var status = saveOrUpdateForm(element,
			"Your bill data saved successfully!", 'HelpDeskKyc.html',
			'saveform');
	return status;

}
