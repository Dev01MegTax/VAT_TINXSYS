/* 
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
//$("input.DateFrom")



$(document).ready(function () {
    var date = new Date();
    var MaxDate = new Date(date.getFullYear(), date.getMonth() + 1, 0);
    var minDate = new Date(date.getFullYear(), date.getMonth() - 1);

    $("#date1").datepicker({
        dateFormat: 'dd-mm-yy',
        maxDate: MaxDate,
        minDate: minDate
    });

    $("#date2").datepicker({
        dateFormat: 'dd-mm-yy',
        maxDate: MaxDate,
        minDate: minDate

    });
});

