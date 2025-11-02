$(document).ready(function(){
	prepareDateTag();
});
 
 function savePropertyFrom(element,flag){

	 	if ($("input:radio[name='offlineDTO.onlineOfflineCheck']").filter(":checked").val() == 'Y') {
	 		 return saveOrUpdateForm(element,"Bill Payment done successfully!", 'PropertyBillPayment.html?redirectToPay', 'saveform');
	 		}
	 		else if ($("input:radio[name='offlineDTO.onlineOfflineCheck']").filter(":checked").val() == 'N'|| $("input:radio[name='offlineDTO.onlineOfflineCheck']").filter(":checked").val() == 'P')
	 			{
	 			 return saveOrUpdateForm(element,"Bill Payment done successfully!", 'PropertyBillPayment.html?PrintReport', 'saveform');
	 			}
	 		else
	 		{
	 		 return saveOrUpdateForm(element,"Bill Payment done successfully!", 'PropertyBillPayment.html', 'saveform');
	 		}
	 }
 
 function prepareDateTag() {
		var dateFields = $('.trimDateTime');
		dateFields.each(function () {
			var fieldValue = $(this).val();
			if (fieldValue.length > 10) {
				$(this).val(fieldValue.substr(0, 10));
			}
		});
	}
