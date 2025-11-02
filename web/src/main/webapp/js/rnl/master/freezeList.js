/**
 * ritesh.patil
 * 
 */
propFreezeUrl='PropFreeze.html';
$(document).ready(function(){
	

	$("#propertyGrid").jqGrid(
			{   
				url : propFreezeUrl+"?getGridData",
				datatype : "json",
				mtype : "POST",
				colNames : [ '','Location','Estate Name','Property Name','From Date','To Date','Shift','Reason','Unfreeze'],
				colModel : [ {name : "id",width : 5,  hidden :  true   },
				             {name : "location",width : 30,align : 'center' },
				             {name : "estate",width : 30, align : 'center' ,search :false}, 
				             {name : "property",width : 30,align : 'center',search :false},
				             {name : "fromDate",width : 20,align : 'center',search :false}, 
				             {name : 'toDate',width : 20,align : 'center',search :false},
				             {name : 'shift',align : 'center',width : 20,search :false}, 
				             {name : 'purpose',align : 'center',width : 40,search :false}, 
				             { name: 'enbll', index: 'enbll', width: 20, align: 'center !important',formatter:addLink,search :false}
				            ],
				pager : "#propertyPager",
				rowNum : 30,
				rowList : [ 5, 10, 20, 30 ],
				sortname : "shift",
				sortorder : "desc",
				height : 'auto',
				viewrecords : true,
				gridview : true,
				loadonce : true,
				jsonReader : {
					root : "rows",
					page : "page",
					total : "total",
					records : "records",
					repeatitems : false,					
				},
				autoencode : true,
				caption : 'Freeze Property List'
			});
	       $("#propertyGrid").jqGrid('navGrid','#propertyPager',{edit:false,add:false,del:false,search:true,refresh:false}); 
	       $("#pagered_left").css("width", "");

	
	     
	      
	 $('#addPropForm').click(function() {
		var ajaxResponse = __doAjaxRequest(propFreezeUrl+'?form', 'POST', {}, false,'html');
		$('.content-page').html(ajaxResponse);
	 });
	
	 
});	 




function addLink(cellvalue, options, rowObject) 
{
   return "<a class='btn btn-danger btn-sm' data-toggle='tooltip' data-placement='top' onclick=\"unFreezeProperty('"+rowObject.id+"')\"><i class='fa fa-trash-o'></i><span class='hide'>Delete</span</a>";
}


function unFreezeProperty(id){
	
     var yes = getLocalMessage('eip.commons.yes');
	 var warnMsg=getLocalMessage("rl.common.delettion.msg ") ;
	 message	='<p class="text-blue-2 text-center padding-15">'+ warnMsg+'</p>';
	 message	+='<div class=\'text-center padding-bottom-10\'>'+	
	'<input class="btn btn-success" type=\'button\' value=\''+yes+'\'  id=\'yes\' '+ 
	' onclick="onDelete(\''+id+'\')"/>'+	
	'</div>';
    $(childDivName).addClass('ok-msg').removeClass('warn-msg');
    $('#yes').focus();
    $(childDivName).html(message);
	$(childDivName).show();
	showModalBox(childDivName);
	return false;
}

function onDelete(id){
	 var requestData = 'id='+id;
	 var response = __doAjaxRequest('PropFreeze.html?unFreezeProp', 'POST', requestData, false,'json');
     if(response){
		  $("#propertyGrid").jqGrid('setGridParam', { datatype : 'json' }).trigger('reloadGrid');	
	 	  closeFancyOnLinkClick(childDivName);
        }else{
    	     $(childDivName).html("Internal errors");
    		 showModalBox(childDivName);
        }
  }


function back() {

	$("#postMethodForm").prop('action', '');
	$("#postMethodForm").prop('action', propFreezeUrl);
	$("#postMethodForm").submit();
}
