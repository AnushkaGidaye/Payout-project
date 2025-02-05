$(document).ready(function() {
    $("#MasterCodename").hide();

    $("#dropdownfiles").change(function() {
        var selectedValue = $("#dropdownfiles").val();
        if (selectedValue == 'Master Code') {
            $("#choose, #upload").hide();
            $("#MasterCodename").show();
        } else {
            $("#choose, #upload").show();
            $("#MasterCodename").hide();
        }
    });
});

