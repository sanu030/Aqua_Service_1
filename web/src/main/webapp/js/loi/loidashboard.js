
	$(function () {
	    $("#loigrid").jqGrid({
	        url: "LoiPrintingController.html?getLoiPrintData",
	        datatype: "json",
	        mtype: "GET",
	        colNames: [getLocalMessage("master.ApplicationNo"), getLocalMessage("master.ServiceId"),getLocalMessage("master.serviceName"), getLocalMessage("master.LoiNo"),getLocalMessage("master.LoiRefNo"),getLocalMessage("master.LoiAmount"),getLocalMessage("master.LoiPaidStatus"), getLocalMessage("view.msg")],
	        colModel: [
	            { name: "loiApplicationId", width: 70, sortable: true ,align: 'center' },
	            { name: "loiServiceId", width: 50, sortable: false ,align: 'center' },
	            { name: "serviceName", width: 100, sortable: false },
	            { name: "loiNo", width: 80, sortable: false ,align: 'center'},
	            { name: "loiRefId", width: 70, sortable: false ,align: 'center'},
	            { name: "loiAmount", width: 70, sortable: false,align: 'center' },
	            { name: "loiPaid", width: 80, sortable: false },
	            { name: 'enbl', index: 'enbl', width: 30, align: 'center',formatter:addLink}
	        ],
	        pager: "#loipagered",
	        rowNum: 10,
	        rowList: [10, 20, 30, 40],
	        sortname: "loiApplicationId",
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
	        caption: "LOI List"
	    }); 
	}); 
	

    function addLink(cellvalue, options, rowObject) 
	{
	  return "<a href='#' style='height:25px;width:120px;color: blue;text-decoration: underline;'   onclick=\"callLoi('"+rowObject.loiApplicationId+"','"+ rowObject.loiServiceId +"')\" >Click</a>";
	}
	
	
	function callLoi(appNo,service){
		var url ="LoiPrintingController.html?showDetails";
		 var data={"appId":appNo,
		         "serviceId":service};
		var response=__doAjaxRequest(url, 'post',data,false, 'html');
		$('#LoiDiv').html(response);
	}
	function printLoiContent(el) {
		var restorepage = document.body.innerHTML;
		var printcontent = document.getElementById(el).innerHTML;
		document.body.innerHTML = printcontent;
		window.print();
		document.body.innerHTML = restorepage;
	}