

/*If Corresponding Address Different Property Address*/
$(function() {
	
	/*Corresponding Address checkbox is by default tick*/
	$('#isCorrespondenceAddressSame').prop('checked', true);
	$("#checkValue").val("Y");
	
})

/*To show bill Payment status on preview page*/
$('#isCorrespondenceAddressSame').change(function () {
		if($('#isCorrespondenceAddressSame').prop('checked', false))
		{
		$("#checkValue").val("N"); // Not Applicable
		}
		else if($('#isCorrespondenceAddressSame').prop('checked', true))
		{
		$("#checkValue").val("Y"); //Manual
		}
});
function checkForRequired(){		
		$("#hideBillingDetails").toggle();

}

function getWardZone(deptid,orgid){
	var result=	getOperationalWardZone(orgid,deptid,$("#locId").val());
	$("#wardZone").html(result);
}
	

