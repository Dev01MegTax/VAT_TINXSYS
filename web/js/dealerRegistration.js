/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
//this variable holds options for the spinner
var opts = {
    lines: 12, // The number of lines to draw
    length: 16, // The length of each line
    width: 7, // The line thickness
    radius: 12, // The radius of the inner circle
    color: '#000', // #rgb or #rrggbb
    speed: 1.0, // Rounds per second
    trail: 66, // Afterglow percentage
    shadow: true, // Whether to render a shadow
    hwaccel: true, // Whether to use hardware acceleration
    className: 'spinner', // The CSS class to assign to the spinner
    zIndex: 2e9, // The z-index (defaults to 2000000000)
    top: 'auto', // Top position relative to parent in px
    left: 'auto' // Left position relative to parent in px
};

var spinner = new Spinner();

function stopSpinner()
{
    spinner.stop();
}


//actual validation process starts here that goes in the right wasy to go to the right place
//Declaring messages for errors

var flag = false;//this flag works as the entry point for the keyup function 
var count = 0;//keeping track of whether the fields have been fully checked
//****************************************************************
var r1 = r2 = r3 = r4 = r5 = false;
//
$(document).ready(function () {
    if (typeof String.prototype.trim !== 'function') {
        String.prototype.trim = function () {
            return this.replace(/^\s+|\s+$/g, '');
        }
    }

    $.fx.speeds._default = 1000;
    $("#dialog").dialog({
        autoOpen: false,
        show: "blind",
        hide: "explode",
        width: 580,
        height: 260,
        title: 'Password Policy'
    });

    //Captcha button
//    $("#btnRefresh").button({
//        icons: {
//            primary: "ui-icon-refresh"
//        },
//        text: false
//    });


    //this creates the modal dialog for the hint field very easy to understand
    $("#modal-trigger").click(function () {
        $("#dialog").dialog("open");
        return false;
    });

//    $("#datepicker").datepicker({
//        changeMonth: true,
//        changeYear: true,
//        dateFormat: "dd-mm-yy",
//        yearRange: '-50:+0',
//        constrainInput: true,
//        width: 150,
//        onClose: function() {
//            $('#datepicker').blur();
//        }
//    });
////    //validation starts here        
//    $('#tinNumber').keyup(function() {
//
//        if (flag) {
//            var tin = $('#tinNumber').val().trim();
//            var tinError = $('#errorTinNumber');
//            //Validating Tin
//            if (rule.isEmpty(tin)) {
//                tinError.html(getImage + message.required);
//                r1 = false;
//            }
//            else if (isNaN(tin)) {
//                tinError.html(getImage + message.validEntry('TIN'));
//                r1 = false;
//            }
//            else if (!rule.hasMinLength(tin, 11)) {
//                tinError.html(getImage + message.minLength(11));
//                r1 = false;
//            }
//            else if (!rule.hasMaxLength(tin, 11)) {
//                tinError.html(getImage + message.maxLength(11));
//                r1 = false;
//            }
//            else if (!checkTinExistence())
//            {
//                tinError.html(getImage + 'No record found , check TIN number');
//                r1 = false;
//            }
//            else if (!rule.isUnique('tinNumber', tin, './checkUniqueTinUser')) {
//                tinError.html(getImage + message.uniqueEntry('Account-TIN'));//parameter should be seperated by -, msg would be Account already exist, try another TIN
//                r1 = false;
//            }
//            else {
//                tinError.html(getCorrectImage);
//                r1 = true;
//            }
//        }
//
//    });

    //validation for th pan Number goes here      
//    $('#panNumber').keyup(function() {
//
//        if (flag) {
//            var pan = $('#panNumber').val().trim();
//            var panError = $('#errorPanNumber');
//            //Validating Tin
//            if (rule.isEmpty(pan)) {
//                panError.html(getImage + message.required);
//                r5 = false;
//
//            }
//            else if (!rule.hasMinLength(pan, 10)) {
//                panError.html(getImage + message.minLength(10));
//                r5 = false;
//            }
//            else if (!rule.hasMaxLength(pan, 10)) {
//                panError.html(getImage + message.maxLength(10));
//                r5 = false;
//            }
//            else {
//                checkPanExistence();
//            }
//        }
//
//    });
    //keyup function for username field
    $('#username').keyup(function () {
        if (flag) {
            var username = $('#username').val();
            var userError = $('#errorUsername');
            //Validating username
            if (rule.isEmpty(username)) {
                userError.html(getImage + message.required);
                r1 = false;
            } else if (!rule.hasMinLength(username, 5)) {
                userError.html(getImage + message.minLength(5));
                r1 = false;
            } else if (!rule.isUnique('username', username, './checkUniqueTinUser'))// isUnque(fieldName, value, servletToCheck)
            {
                userError.html(getImage + message.uniqueEntry('Account-Username'));
                r1 = false;
            } else {
                userError.html(getCorrectImage);
                r1 = true

            }
        }
    });

    //blur function for password field
    $('#password').keyup(function () {
        if (flag) {
            var password = $('#password').val();
            var passwordError = $('#errorPassword');
            if (rule.isEmpty(password)) {
                passwordError.html(getImage + message.required);
                r2 = false;
            } else if (!rule.isGoodPassword(password))
            {
                passwordError.html(getImage + message.validEntry('password'));
                r2 = false;
            } else {
                passwordError.html(getCorrectImage);
                r2 = true

            }
        }
    });

    //blur function for password confirm field
    $('#passwordConfirm').keyup(function () {
        if (flag) {
            var password = $('#passwordConfirm').val();
            var passwordError = $('#errorPasswordConfirm');
            if (rule.isEmpty(password))
            {
                passwordError.html(getImage + message.required);
                r3 = false;
            } else if (!rule.isEqual(password, $('#password').val()))
            {
                passwordError.html(getImage + message.matchWith('password field'));
                r3 = false;
            } else {
                passwordError.html(getCorrectImage);
                r3 = true

            }
        }
    });



    //keyup function for email field
    $('#email').keyup(function () {
        if (flag) {
            var email = $('#email').val();
            var emailError = $('#errorEmail');
            //Validating panNumber
            if (rule.isEmpty(email)) {
                emailError.html(getImage + message.required);
                r4 = false;
            } else if (!rule.isEmail(email))
            {
                emailError.html(getImage + message.validEntry('email'));
                r4 = false;
            } else {
                emailError.html(getCorrectImage);
                r4 = true

            }
        }
    });

    //keyup function for mobile field
    $('#mobile').keyup(function () {
        if (flag) {
            var mobile = $('#mobile').val();
            var mobileError = $('#errorMobile');
            //Validating panNumber
            if (rule.isEmpty(mobile)) {
                mobileError.html(getImage + message.required);
                r5 = false;
            } else if (!rule.isMobile(mobile))
            {
                mobileError.html(getImage + message.validEntry('mobile number'));
                r5 = false;
            } else if (!rule.hasMaxLength(mobile, 10))
            {
                mobileError.html(getImage + message.maxLength(10));
                r5 = false;
            } else {
                mobileError.html(getCorrectImage);
                r5 = true

            }
        }
    });

    //keyup function for date of birth field
//    $('#datepicker').blur(function() {
//        if (flag) {
//            var dob = $('#datepicker').val();
//            var dateError = $('#errorDOB');
//            //Validating Date of birth
//            if (rule.isEmpty(dob)) {
//                dateError.html(getImage + message.required);
//                r8 = false;
//            }
//            else {
//                dateError.html(getCorrectImage);
//                r8 = true
//
//            }
//        }
//    });

    //click function for reset button, this triggeers when the reset button is pressed
    $('#resetButton').click(function () {
        //Getting the error divisions
//        var tinError = $('#errorTinNumber');
//        var panError = $('#errorPanNumber');
        var userError = $('#errorUsername');
        var passwordError = $('#errorPassword');
        var passwordConfirmError = $('#errorPasswordConfirm');
        var emailError = $('#errorEmail');
        var mobileError = $('#errorMobile');
//        var DOBError = $('#errorDOB');
        //Setting all error division with nothing 
//        tinError.html('');
//        panError.html('');
        userError.html('');
        passwordError.html('');
        passwordConfirmError.html('');
        emailError.html('');
        mobileError.html('');
//        DOBError.html('');
        refreshCaptcha();
        $("#statusCaptcha").html('');
    });


    //ajax load functiona nd ajax stop function goes here

    $("#container").ajaxStart(function () {
        spinner.spin(document.getElementById('container'));
    });
    $("#container").ajaxStop(function () {
        setTimeout("stopSpinner()", 300);
    });
});

//this is validation entry point triggers when the submit button is pressed 
function validateForm()
{
    flag = true;//setting the keyup function to work
//    $('#tinNumber').keyup();
//    $('#panNumber').keyup();
    $('#username').keyup();
    $('#password').keyup();
    $('#passwordConfirm').keyup();
    $('#email').keyup();
    $('#mobile').keyup();
//    $('#datepicker').blur();
    //alert(r1 && r2 && r3 && r4 && r5 && r6 && r7 );
    if (r1 && r2 && r3 && r4 && r5)
        return true;
    else
        return false;
}


// this is used to validate the captcha for user input foield
//function validateCaptcha(pass)
//{
//    var parameter = "userCaptcha=" + $("#userCaptcha").val();
//    $.ajax({
//        type: "POST",
//        url: "./validateCaptcha",
//        data: parameter,
//        success: function(msg)
//        {
//            if ('fail' == msg)
//            {
//                $("#statusCaptcha")
//                        .hide()
//                        .html("Invalid code entered. Please retry..")
//                        .show("slow");
//            }
//            if ('success' == msg)
//            {
//                //call the ajax method to check tiNumber
//                var hash = sha1Hash(pass);
//                $('#password').val(hash);
//                $('#passwordConfirm').val(hash);
//                $("#signupform").submit();
//            }
//            if ('error' == msg)
//            {
//                alert('Internal error detected, try later');
//            }
//        },
//        error: function(xhr) {
//            alert(xhr.status);
//        }
//    });
//}

//this function is called when submit button is pressed and the sha code needs to be generated
//function generateSha1CodeAndSubmit(pass)
//{
//    var isFormProcessed = validateForm();
//    if (isFormProcessed)
//    {
//        validateCaptcha(pass);
//    }
//    else
//    {
//        $("#statusCaptcha").html('');
//    }
//}

function generateSha256CodeAndSubmit(pass, salt)
{
    console.log(salt);
    var salt2 = salt;
    var hash256 = sha256_digest(pass);
    var both = salt2 + hash256;
    var hash = sha256_digest(both).trim();
    $('#pass').val(hash);
}



function overlay1()
{
    el = document.getElementById("ajaxLoad")
    el.style.visibility = (el.style.visibility == "visible") ? "hidden" : "visible";
}
//this function checks whether pan number is there in the data base or not, if present it matches with the database or not
//function checkPanExistence()
//{
//    var pan = $('#panNumber').val();
//    var vrn = $('#tinNumber').val();
//    var urlAddress = './checkPanExistence';
//    var parameter = "panNumber" + "=" + pan + "&vatRcNumber=" + vrn;
//    var panError = $('#errorPanNumber');
//    $.ajax({
//        type: "POST",
//        url: urlAddress,
//        data: parameter,
//        async: false,
//        success: function(msg)
//        {
//            if (msg == "ok") //this flag shows that tin and pan number matches
//            {
//                panError.html(getCorrectImage);
//                r5 = true
//            }
//            if (msg == "panNotFound")//this shows that pan number field is null in the database
//            {
//                panError.html(getImage + 'No pan number exist..');
//                //here registration process should be closed ....
//                //saying that to use online services you must have a registered pan number, please consult concerned authority
//                r5 = false;
//            }
//            if (msg == 'misMatch')//this shows that there is a mis match between entered TIN and pan number
//            {
//                panError.html(getImage + 'PAN does not match with current TIN');
//                r5 = false;
//            }
//            if (msg == 'recordNotFound')//No records are there for the current tin.... so check the TIN please
//            {
//                panError.html(getImage + 'No record found , check TIN number');
//                r5 = false;
//            }
//        },
//        error: function(xhr) {
//            alert("Problem connecting database, try later");
//        }
//    });
//}


//This function checks from the data base whether the user who is registering himself is really a registered dealer or not
//function checkTinExistence()
//{
//    var result = false;
//    var vrn = $('#tinNumber').val();
//    var urlAddress = './checkTinExistence';
//    var parameter = "vatRcNumber=" + vrn;
//    $.ajax({
//        type: "POST",
//        url: urlAddress,
//        async: false,
//        data: parameter,
//        success: function(msg)
//        {
//            if (msg == 'recordNotFound')
//            {
//                result = false;
//            }
//            else
//            {
//                result = true;
//            }
//        },
//        error: function(xhr) {
//            alert("Problem connecting database, try later");
//        }
//    });
//    return result;
//}
//if the user has no pan numberin the databse then prompt  the user for saving the pan entered to the  database 
//function savePanNumber()
//{
//    var pan = $('#panNumber').val().trim();
//    var msg = "Your PAN is not saved in the database.\nDo you want to save the current PAN to the DataBAse?\n ---(Edit if it is not the correct one)";
//    var panNew = prompt(msg, pan);
//    if (panNew != null)
//    {
//        savePanToDatabase(panNew);
//    }
//    else
//    {
//        alert("Sorry this way you can't register kido..");
//    }
//}
//function for saving the PAN number into the data base
//function savePanToDatabase(pan)
//{
//    var vrn = $('#tinNumber').val();
//    var urlAddress = './savePanToDatabase';
//    var parameter = "panNumber=" + pan + "&vatRcNumber=" + vrn;
//    $.ajax({
//        type: "POST",
//        url: urlAddress,
//        data: parameter,
//        success: function(msg)
//        {
//            alert(msg);
//        },
//        error: function(xhr) {
//            alert(xhr.status);
//        }
//    });
//}

//function refreshCaptcha() {
//    $('#captcha').attr("src", "");
//    //timestamp is needed so that catching is prevented in firefox and internet explorer
//    $('#captcha').attr("src", "./stickyImg?timestamp=" + (new Date()));
//    return false;
//}