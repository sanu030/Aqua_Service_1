$(document)
		.ready(
				function() {


$('#UpdationInCCNSlumMembers').validate({
						onkeyup : function(element) {
							this.element(element);
							console.log('onkeyup fired');
						},
						onfocusout : function(element) {
							this.element(element);
							console.log('onfocusout fired');
						}
					});
				
				});

function getCcnConsumerData(obj){
	 var errorList = [];
		errorList = validateCcnNUm(errorList);
	
	if(errorList.length>0 ){
		displayErrorsOnPage(errorList);
	}else{
		var formName = findClosestElementId(obj, 'form');

		var theForm = '#' + formName;

		var url = 'UpdationInCCNSlumMembers.html?getCcnData';
		$(theForm).attr('action', url);
		$(theForm).submit();
	}
}


function validateCcnNUm(errorList) {
	
	var ccnNum = $("#oldCcnNumber").val();
	if(ccnNum == "" || ccnNum== undefined ){
		errorList.push("Ccn number Should not be empty");
	}else if(ccnNum.length<10){
		errorList.push("Ccn number Should be 10 digits");
	}
	return errorList;
}

function Proceed(element) {
	
	return saveOrUpdateForm(element,
			getLocalMessage('Form submitted Successfully'),
			'UpdationInCCNSlumMembers.html', 'saveform');
	
}

function reorderOwner() {

	$('.ownerClass')
			.each(
					function(i) {
						// Ids
						$(this).find("input:text:eq(0)").attr("id",
								"ownerFName" + (i));
						$(this).find("input:text:eq(1)").attr("id",
								"ownerMName" + (i));
						$(this).find("input:text:eq(2)").attr("id",
								"ownerLName" + (i));
						$(this).find("input:text:eq(3)").attr("id",
								"caoEligibleDoc" + (i));
						$(this).find("input:text:eq(4)").attr("id",
								"caoAddEligibleDoc" + (i));
						$(this).find("select:eq(0)").attr("id",
								"ownerTitle" + (i));
						$(this).find("select:eq(1)").attr("id",
								"caoEligible" + (i));
						$(this).find("select:eq(2)").attr("id",
								"caoAddEligible" + (i));
						$(this).closest("tr").attr("id", "tr" + (i));
						// names
						$(this).find("input:text:eq(0)").attr(
								"name",
								"ownerSlumList[" + (i)
										+ "].caoFname");
						$(this).find("input:text:eq(1)").attr(
								"name",
								"ownerSlumList[" + (i)
										+ "].caoMname");
						$(this).find("input:text:eq(2)")
								.attr(
										"name",
										"ownerSlumList[" + (i)
												+ "].caoLname");
						$(this).find("input:text:eq(3)").attr(
								"name",
								"ownerSlumList[" + (i)
										+ "].caoEligblDocNo");
						$(this).find("input:text:eq(4)").attr(
								"name",
								"ownerSlumList[" + (i)
										+ "].caoAddEligibleDocNo");
						$(this).find("select:eq(0)").attr("name",
								"ownerSlumList[" + (i) + "].caoTitle");
						$(this).find("select:eq(1)").attr("name",
								"ownerSlumList[" + (i) + "].caoEligible");
						$(this).find("select:eq(2)").attr(
								"name",
								"ownerSlumList[" + (i)
										+ "].caoAddEligible");
						$(this).find("#deleteOwner").attr("onclick",
								"removeRow(" + (i) + ")");
					});
}



function removeRow(cnt) {
	


	/* $('#tbl1 tr:#tr'+cnt).remove(); */
	

	if (($('#tbl1 tr').size() - 1) > $("#tableRowCount").val()) {
		$("#tr" + cnt).remove();
		var data = {
			"deletedRow" : cnt
		};
		var URL = 'UpdationInCCNSlumMembers.html?deletedAdditionalOwnr';
		var returnData = __doAjaxRequest(URL, 'POST', data, false);
		reorderOwner();
		cnt--;
	} else {
		var msg = "can not remove";
		showErrormsgboxTitle(msg);
	}
}


function removeConnection(cntConnection) {
	/* $('#tbl2 tr:last-child').remove(); */
	
	
	if ($('#tbl2 tr').size() > 2) {

		$("#row" + cntConnection).remove();
		var data = {
			"deletedRow" : cntConnection
		};
		var URL = 'UpdationInCCNSlumMembers.html?deletedLinkCCnRow';
		var returnData = __doAjaxRequest(URL, 'POST', data, false);

		reorderConnection();
		cntConnection--;

	} else {
		var msg = "can not remove";
		showErrormsgboxTitle(msg);
	}

}

