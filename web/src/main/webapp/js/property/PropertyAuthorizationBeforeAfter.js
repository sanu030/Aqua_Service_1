$(function(){

	$('.secondUnitRowAfter').removeClass('in');
	$('.secondUnitRowAfter:last').addClass('in');
	
	$('.secondUnitRowBefore').removeClass('in');
	$('.secondUnitRowBefore:last').addClass('in');
	
	var locId=$("#AfterlocId").val();
	if(locId!=null && locId!='' && locId!=undefined && locId>0){
		var result=	getOperationalWardZone($("#orgId").val(),$("#deptId").val(),locId);
		$("#wardZone").html(result);
	}
	
	var blocId=$("#BeforelocId").val();
	if(blocId!=null && blocId!='' && blocId!=undefined && locId>0){
		var result=	getOperationalWardZone($("#orgId").val(),$("#deptId").val(),blocId);
		$("#beforewardZone").html(result);
	}
	
	
	
}); 