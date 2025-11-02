
$(document).ready(function() {

	$(".datepicker").datepicker({
 		dateFormat: 'dd/mm/yy', 
		changeMonth: true,
		changeYear: true
	});

	var cntConnection = $('#tbl2 tr').length-1;
					$("#addConnection").click(function(){
							 var count=cntConnection;
								if($('#consumerNo'+count).val()!='')
							{
									var srno=+cntConnection + 1;
							 var row= 
								    '<td><input type="text" class="form-control" name="" id="SrNo'+cntConnection+'" value="'+srno+'" readonly="true"></input></td>'+
								    '<td><input type="text" class="form-control" name="processTwoDetDTO['+cntConnection+'].conditionBrief" id="consumerNo'+cntConnection+'" maxlength="300"></input></td>'+
								    '<td><input type="text" class="form-control" name="processTwoDetDTO['+cntConnection+'].remarks" id="secretory'+cntConnection+'" maxlength="300"></input></td>';
							  $('#tbl2 tr').last().after('<tr id="row'+cntConnection+'" class="appendableClass">'+row+'<td><a data-toggle="tooltip" data-placement="top" title="" class="btn btn-danger btn-sm"  id="deleteConnection" onclick="removeConnection('+cntConnection+')"><i class="fa fa-trash"></i></a></td></tr>');
								cntConnection++;
								reorderConnection();
                          }
							else
								{
								showErrormsgboxTitle("Data Should not be empty before adding new Row");
								}
							
					});
					 
					
});

function removeConnection(cntConnection)
{
/*$('#tbl2 tr:last-child').remove();*/
if($('#tbl2 tr').size()>2){
	
	$("#row"+cntConnection).remove();
	var data = {"deletedRow" : cntConnection};
	var URL = 'ProcessTwo.html?deletedCondition';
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
	var srno=+i + 1;
	 //Ids
	$(this).find("input:text:eq(0)").attr("id", "SrNo" + (i)).attr("value", (srno));
   $(this).find("input:text:eq(1)").attr("id", "consumerNo" + (i));
   $(this).find("input:text:eq(2)").attr("id", "secretory" + (i));
   
	
	$(this).closest("tr").attr("id", "row" + (i));
   //names
	$(this).find("input:text:eq(1)").attr("name", "processTwoDetDTO[" + (i) + "].conditionBrief");
	$(this).find("input:text:eq(2)").attr("name", "processTwoDetDTO[" + (i) + "].remarks");
	
   $(this).find("#deleteConnection").attr("onclick", "removeConnection(" + (i) + ")");
	});

 }



