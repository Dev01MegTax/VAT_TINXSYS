
<%@page import="java.util.List"%>

<%
    response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate, private, max-age=0"); //HTTP 1.1
    response.addHeader("Cache-Control", "post-check=0, pre-check=0");
//    response.setHeader("Cache-Control", "no-store"); //HTTP 1.1
//    response.addHeader("Cache-Control", "must-revalidate");
    response.setHeader("Pragma", "no-cache"); //HTTP 1.0
    response.setDateHeader("Expires", -1); //prevents caching at the proxy server
%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <!--        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8"/>
                <meta http-equiv="Cache-Control" content="no-store,no-cache, must-revalidate, private, max-age=0"/>
                <meta http-equiv="Pragma" content="no-cache"/>
                <meta charset="utf-8">-->
        <meta name="viewport" content="width=device-width, initial-scale=1">
        <title>VAT-TINXSYS</title>
        <link rel="icon" type="image/ico" href="india_flag.ico" />
        <link href="css/style.css" rel="stylesheet" type="text/css" />
        <link rel="stylesheet" href="css/jquery-ui.css">
        <link rel="stylesheet" href="css/errormsg.css">
        <script type="text/javascript" src="js/sha256Generator.js"></script>
        <script type="text/javascript" src="js/sha256Generator.js"></script>
        <script type="text/javascript" src="js/jquery-3.7.0.min.js"></script>
        <script type="text/javascript" src="js/jquery-ui.min.js"></script>
        <script type="text/javascript" src="js/loginPage.js"></script>

        <script>

            if (typeof (Storage) !== "undefined") {
                localStorage.clear();
            }
            $(document).ready(function () {
                // MULTIPLE "ID's" ARE SEPARATED BY COMMAS.
                $("#tin").keypress(function (event) {
                    return isNumber(event, this);
                });
            });

            function isNumber(evt, element) {

                var charCode = (evt.which) ? evt.which : event.keyCode

                if (
                        (charCode != 8 || $(element).val().indexOf('-') != -1) &&
                        //            (charCode != 45 || $(element).val().indexOf('-') != -1) &&      // “-” CHECK MINUS, AND ONLY ONE.
                                //            (charCode != 46 || $(element).val().indexOf('.') != -1) &&      // “.” CHECK DOT, AND ONLY ONE.
                                        (charCode < 48 || charCode > 57))
                            return false;

                        return true;
                    }

        </script>
        <style>
            .wrapper{
                margin: 0 auto;
                width:1300px;
                overflow: auto;
                position: relative;
            }
            #btnRefresh{
                background-image: url("img/refresh.png");
                border: none;
                color: white;
                text-align: center;
                text-decoration: none;
                display: inline-block;
                font-size: 11px;
                margin: 4px 2px;
                cursor: pointer;

            }
        </style>
    </head>
    <body>
        <div id="header">
            <h1>VAT-TINXSYS</h1> 
        </div>
        <div id="container"> 
            <form name="formLogin" id="formLogin" action="Login" method="post">

                <div align="center">
                    <br><br>
                    <div style="box-shadow:0 0 20px ;background-color:whitesmoke;width:45%;height:auto;">
                        <br>
                        <p style="font-variant: stylistic;font-size: 30px; color: darkred;">VAT-TINXSYS</p>
                        <hr>
                        <table>  
                            <tr><td style="font-style: oblique;font-size: larger; font-weight: bolder;">User ID</td><td>:<input type="text" required name="userid" id="userid" autocomplete="off" style="width:180px; height: 20px; "/><label id="erruser" name="emsg" style="color: #cd0a0a"></label><br></td></tr>
                            <tr><td style="font-style: oblique;font-size: larger; font-weight: bolder;">Password</td><td>:<input type="password" required name="pass" id="pass" autocomplete="off" style="width:180px; height: 20px;"/><label id="errpass" name="emsg" style="color: #cd0a0a"></label><br></td></tr>

                        </table>
                        <p style="font-style: oblique;font-size: larger">|&nbsp;Please enter the code shown below&nbsp;|</p>
                        <table>
                            <tr>
                                <td><img id="captcha" alt="captcha"  src="./Stickycaptcha" style="border: darkgray outset thin;" title="Human User Verification" width="170px"/></td>
                                <td><button type="button" id="btnRefresh" onclick="refreshCaptcha()">Try new code</button></td>
                            </tr>
                        </table>
                        <tr><td align="center"><input type="text" id="textCaptcha" name="captcha" autocomplete="off"/></td> </tr>

                        <br>
                        <p><input class="button" type="button" value="Login" id="loginbutton" name="loginbutton"/>&nbsp;&nbsp;&nbsp;|&nbsp;&nbsp;&nbsp;&nbsp;|<input class="button" name="reset" id="reset" type="reset" value="Reset"/></p>
                            <%
                                if (request.getAttribute("errorMSG") != null) {
                                    String errorMsg = request.getAttribute("errorMSG").toString();
                            %>
                        <p style="color:red;font-style: oblique; font-size: medium">*<%=errorMsg%>!</p>
                        <%}%>
                        <br>
                    </div>
                </div>
                <br><br>
            </form>
        </div>
        <!--<div style="height:37px;">&nbsp;</div>-->
        <div id="footer">
            Designed, Developed and Hosted by National Informatics Center (NIC)
        </div>

    </body>
</html>