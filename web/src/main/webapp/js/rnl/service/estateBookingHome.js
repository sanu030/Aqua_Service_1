/**
 * ritesh.patil
 */
bookinEstateUrl='EstateBooking.html';

$(document).ready(function() {
	$('.fancybox').fancybox();
	$("#datatables").dataTable({
			"oLanguage": { "sSearch": "" } ,
			"aLengthMenu": [ [5, 10, 15, -1], [5, 10, 15, "All"] ],
		    "iDisplayLength" : 5, 
		    "bInfo" : false,
		    "lengthChange": true
	});	   
	
	$("#locationId").change(function(){
		var table = $('#datatables').DataTable();
		table.rows().remove().draw();
		var requestData={'type':$(this).val()};
		var cdmURL = "EstateBooking.html";
		var ajaxResponse = __doAjaxRequest(
				cdmURL
						+ '?filterEstateBookingList',
				'POST', requestData, false,
				'json');
		
		var result = [];
		$.each(ajaxResponse, function(index){
			var lookUp = ajaxResponse[index];
			result.push([index+1,lookUp.propName,lookUp.category,lookUp.location,"<a href='javascript:void(0);' class='btn btn-blue-2 btn-sm' onClick=showCalAndMap(\"" + lookUp.propId +"\")><i class='fa fa-check-circle-o'></i> Check</a>"]);
         });
		table.rows.add(result);
		table.draw()
	 });
	 
	$('#openbookingFormId').click(function() {
		    console.log($(this).val());
			var ajaxResponse = __doAjaxRequest(bookinEstateUrl+'?form', 'POST', 'propId='+$('#openbookingFormId').parent().find('input:hidden:first').val(), false,'html');
			$('.content').html(ajaxResponse);
		 });
	  
	 });

function showCalAndMap(propId) {
	$('#openbookingFormId').parent().find('input:hidden:first').val('');
    var xDiv = document.getElementById('Availabilitydiv'); 
    $('#openbookingFormId').parent().find('input:hidden:first').val(propId);
    if (xDiv.style.height == ''){ 
         xDiv.style.height = 'auto'
          response=__doAjaxRequest('EstateBooking.html?getCalAndMapData', 'POST', 'propId='+propId, false,'json');
          calendarList=response[0];
          mapList=response[1];
          doc=response[2];
          images=response[3];
          runCalendar(calendarList);
          runGoogleMap(mapList);
          termCondition(doc);
          displayImage(images);
    }
    else{ 
    	
    	 $('#calendar').fullCalendar('destroy');
    	 event=[];
         xDiv.style.height = ''
    }
    $('html, body').animate({scrollTop : $("#Availabilitydiv").offset().top}, 2000);
}



function runCalendar(calendarList) {
    propId=$('#openbookingFormId').parent().find('input:hidden:first').val();
    var calendar = $('#calendar').fullCalendar({
    	 
        header: {
            right: 'prev,next',
            left: 'title'
        },
        eventSources : [
						{
							events : function(start, end,callback) {
								
								var events = [];
								$(calendarList).each(function() {
													events.push({
														        
																title : $(this).attr('title'),
																start : new Date($(this).attr('start')),
																end : new Date($(this).attr('end')),
																className : $(this).attr('className'),
																id : $(this).attr('id')
															});
												});
								
						callback(events);
								
							},
						}, ],
               // an option!
						
						 eventClick: function(calEvent, jsEvent, view) {
	                            var ajaxResponse = __doAjaxRequest('EstateBooking.html?propertyInfo', 'POST', {"bookId":calEvent.id}, false,'html');
								$('.content').html(ajaxResponse);
                            }
						    
                      });
}


function runGoogleMap(mapList){
	 var locations = [
	                  /*['<h5>Sai Marriage Palace</h5>Mahakali Caves Road, Chakala, Andheri East, <br>Mumbai, Maharashtra 400093', 19.124831, 72.861485, 1],
	                  ['<h5>ABM 400093', 19.125312, 72.852991, 2],
	                  ['<h5>Ritesh', 19.125489, 72.853324, 3],*/
	                  mapList
	     					];
	                var map = new google.maps.Map(document.getElementById('map'), {
	                  zoom: 10,
	                  center: new google.maps.LatLng(19.115913, 72.859735),
	                  mapTypeId: google.maps.MapTypeId.ROADMAP
	                });

	                var infowindow = new google.maps.InfoWindow();

	                var marker, i;

	                for (i = 0; i < locations.length; i++) {  
		                  marker = new google.maps.Marker({
		                    position: new google.maps.LatLng(locations[i][1], locations[i][2]),
		                    map: map
		                  });
	
		                  google.maps.event.addListener(marker, 'mouseover', (function(marker, i) {
		                    return function() {
		                      infowindow.setContent(locations[i][0]);
		                      infowindow.open(map, marker);
		                    }
		                  })(marker, i));
	                }
     }

function termCondition(doc){
	  if(doc != null)
	     hyperLink="<a class='btn btn-link' onclick=\"downloadFile('"+doc+"','EstateBooking.html?Download')\">Terms & Condition</a> " ;
	  else
		  hyperLink='<a class="btn btn-link" href="#">Terms & Condition</a>';
	  $('#termCondi').html(hyperLink);
}

function back() {

	$("#postMethodForm").prop('action', '');
	$("#postMethodForm").prop('action', bookinEstateUrl);
	$("#postMethodForm").submit();
}

function displayImage(images){
	hyperLink='';  
	if(images != null){
		  $.each( images, function( key, value ) {
			  hyperLink+="<a href='./"+value+"' class='fancybox'><img src='./"+value+"' class='img-thumbnail margin-top-10'/></a>";
			});
	  }
	  $('#propImages').html(hyperLink);
}

function changedLocation(value){
	
	var table = $('#datatables').DataTable();
	table.rows().remove().draw();
	//var ajaxResponse = __doAjaxRequest('EstateBooking.html/property/filterList', 'POST', 'type='+$(this).val(), false,'json');
	var ajaxResponse = __doAjaxRequest('EstateBooking.html?filterList', 'POST', 'type='+value, false,'json');
	var result = [];
	$.each(ajaxResponse, function(index){
		var lookUp = ajaxResponse[index];
		result.push([index+1,lookUp.propName,lookUp.category,lookUp.location,"<a href='javascript:void(0);' class='btn btn-blue-2 btn-sm' onClick=showCalAndMap(\"" + lookUp.propId +"\")><i class='fa fa-check-circle-o'></i> Check</a>"]);
     });
	table.rows.add(result);
	table.draw()
 }

