/*


	$(function () {
	    $("#grid").jqGrid({
	        url: "DeptDashBoard?getGridData",
	        datatype: "json",
	        mtype: "GET",
	        colNames: ["Application No", "Service Id","Service Name", "Event Name","Event Name Reg","Service URL","Status", ""],
	        colModel: [
	            { name: "applicationNo", width: 70, sortable: true },
	            { name: "serviceId", width: 50, sortable: false },
	            { name: "serviceName", width: 90, sortable: false },
	            { name: "eventName", width: 80, sortable: false },
	            { name: "eventNameReg", width: 70, sortable: false },
	            { name: "serviceURL", width: 90, sortable: false },
	            { name: "taskStatus", width: 50, sortable: false },
	            { name: 'enbl', index: 'enbl', width: 30, align: 'center',formatter:addLink}
	        ],
	        pager: "#pagered",
	        rowNum: 10,
	        rowList: [10, 20, 30, 40],
	        sortname: "applicationNo",
	        sortorder: "desc",
	        height:'auto',
	        viewrecords: true,
	        gridview: true,
	        loadonce: true,
	        jsonReader : {
                root: "rows",
                page: "page",
                total: "total",
                records: "records", 
                repeatitems: false,
               }, 
	        autoencode: true,
	        caption: "Task List"
	    }); 
	    jQuery("#grid").jqGrid('navGrid','#pagered',{edit:false,add:false,del:false,search:true,refresh:true}); 
	    
	   
	}); 
	
	
    function addLink(cellvalue, options, rowObject) 
	{
	  return "<a href='#' style='height:25px;width:120px;color: blue;text-decoration: underline;'   onclick=\"callService('"+rowObject.applicationNo+"','"+rowObject.serviceId+"','"+ rowObject.serviceURL +"')\" >Click</a>";
	}
	
	
	function callService(appNo,serviceId,url){
		var response=__doAjaxRequest(url+'?showDetails', 'post',appNo,serviceId,false, 'html');
		$('#taskDiv').html(response);
	}*/