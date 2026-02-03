/* 
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */


function generateSha256CodeAndSubmit(pass, salt)
{
    console.log(salt);
    var salt2 = salt;
    var hash256 = sha256_digest(pass);
    var both = salt2 + hash256;
    var hash = sha256_digest(both).trim();
    $('#pass').val(hash);
}

function initError() {
    setTimeout(function () {
        $('div[name="emsg"]').fadeOut('fast');
    }, 5000);
    $('div[name="emsg"]').removeClass('errormsg').removeClass('errormsgsmall').removeClass('errormsgmedium').removeClass('errormsgpopup');
    $('div[name="emsg"]').empty();
    $('div[name="emsg"]').show();
}
;

//Declaring messages for errors
var message = {
    usernameRequired: 'this field cannot be empty',
    passwordRequired: 'this field cannot be empty'
};
var getImage = '<img src="img/validation/unchecked.gif"></img> ';
var flag = false;//this flag works as the entry point for the keyup function 
var r2 = r3 = r4 = false;//keeping track of whether the fields have been fully checked
//****************************************************************

//
$(document).ready(function () {
    $.ajax({
        type: 'post',
        url: 'Index',
        dataType: 'text',
        success: function (resp) {
            $("#loginbutton").click(function () {
                initError();
                if ($('#userid').val() === "") {
                    $('#erruser').addClass('.errormsgsmall').text('*Enter your User ID');
                    return false;
                }
                if ($('#pass').val() === "") {
                    $('#errpass').addClass('.errormsgsmall').text('*Enter your Password');
                    return false;
                }
                var pass = $("#pass").val();
                generateSha256CodeAndSubmit(pass, resp.trim());
                $('#formLogin').submit();
            });
        }
    });

    $("#userid").keyup(function () {
        $("#erruser").text('');
    });
    $("#pass").keyup(function () {
        $("#errpass").text('');
    });
    if (typeof String.prototype.trim !== 'function') {
        String.prototype.trim = function () {
            return this.replace(/^\s+|\s+$/g, '');
        }
    }

    //Setting the value of the salt while page load
    var salt = $('#autoSalt').val();
//    alert(salt);

//    Captcha button
    $("#btnRefresh").button({
        icons: {
            primary: "ui-icon-refresh"

        },
        text: false

    });
    //*********************************************************************     
    //validation backup
    //validation starts here     



    //Blur function for username field
    $('#userid').keyup(function () {
        if (flag) {
            var username = $('#userid').val();
            var userError = $('#divErrorUsername');
            //Validating username
            if (username.length == 0) {
                userError.html(getImage + message.usernameRequired);
                r2 = false;
            } else {
                userError.html('');
                r2 = true;

            }
        }
    });

    //blur function for password field
    $('#pass').keyup(function () {
        if (flag) {
            var password = $('#pass').val();
            var passwordError = $('#divErrorPassword');
            if (password.length == 0) {
                passwordError.html(getImage + message.usernameRequired);
                r3 = false;

            } else {
                passwordError.html('');
                r3 = true;

            }
        }
    });

    //blur function for capctha field if it is present then

    $('#textCaptcha').keyup(function () {
        if (flag) {
            var textCaptcha = $('#textCaptcha').val();
            var captchaError = $('#divErrorTextCaptcha');
            if (textCaptcha.length == 0) {
                captchaError.html(getImage + message.usernameRequired);
                r4 = false;

            } else {
                captchaError.html('');
                r4 = true;

            }
        }
    });


});

function validateForm()
{
    flag = true;//setting the keyup function to work
    $('#userid').keyup();
    $('#pass').keyup();

    //if capctha is present
    if ($('#textCaptcha').index() > -1) {
        $('#textCaptcha').keyup();
        if (r2 && r3 && r4)
            return true;
        else
            return false;
    } else {
        if (r2 && r3)
            return true;
        else
            return false;
    }
}

function refreshCaptcha() {
    $('#captcha').attr("src", "");
    //timestamp is needed so that catching is prevented in firefox and internet explorer
    $('#captcha').attr("src", "./Stickycaptcha?timestamp=" + (new Date()));
    return false;
}
