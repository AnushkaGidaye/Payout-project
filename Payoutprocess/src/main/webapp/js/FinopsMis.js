/**
 * 
 */

 $(document).ready(function(){
    $('#dropdownfiles').change(function(){
        var selectedValue = $(this).val();
        $('#dropdown2').empty();
        if(selectedValue == 'Fix File') {
            $('#dropdown2').append($('<option>', {
                value: 'Ageing',
                text: 'Ageing'
            }));
            $('#dropdown2').append($('<option>', {
                value: 'Ownership File',
                text: 'Ownership File'
            }));
             $('#dropdown2').append($('<option>', {
                value: 'PayoutSPOC',
                text: 'PayoutSPOC'
            }));
             $('#dropdown2').append($('<option>', {
                value: 'Subtype Removal',
                text: 'Subtype Removal'
            }));
        } else if(selectedValue == 'Regular File') {
                $('#dropdown2').append($('<option>', {
                value: 'AssignedByFinops',
                text: 'AssignedByFinops'
            }));
                $('#dropdown2').append($('<option>', {
                value: 'CallClosedToday',
                text: 'CallClosedToday'
            }));
             $('#dropdown2').append($('<option>', {
                value: 'Spaarc Assignment Report-Daily',
                text: 'Spaarc Assignment Report-Daily'
            }));
             $('#dropdown2').append($('<option>', {
                value: 'ALL Cordys data',
                text: 'ALL Cordys data'
            }));
            $('#dropdown2').append($('<option>', {
                value: 'LPPS File',
                text: 'LPPS File'
            }));
              $('#dropdown2').append($('<option>', {
                value: 'Stop_payment_27012024JCR_New ac',
                text: 'Stop_payment_27012024JCR_New ac'
            }));
             $('#dropdown2').append($('<option>', {
                value: 'CALL ID FINAL STATUS',
                text: 'CALL ID FINAL STATUS'
            }));
        }
    });
});