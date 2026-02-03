
<%
    response.setHeader("Cache-Control", "no-cache"); //HTTP 1.1
    response.setHeader("Cache-Control", "no-store"); //HTTP 1.1
    response.addHeader("Cache-Control", "must-revalidate");
    response.setHeader("Pragma", "no-cache"); //HTTP 1.0
    response.setDateHeader("Expires", -1); //prevents caching at the proxy server
%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8"/>
        <meta http-equiv="Cache-Control" content="no-store,no-cache, must-revalidate, private, max-age=0"/>
        <meta http-equiv="Pragma" content="no-cache"/>
        <meta charset="utf-8">
        <meta name="viewport" content="width=device-width, initial-scale=1">
       
        <title>Meghalaya Online Services</title>
        <script   type="text/javascript" src="js/jquery.min.js"></script>
        <script   type="text/javascript" src="js/bootstrap-datepicker.min.js"></script>
        <link rel="stylesheet" href="css/bootstrap.min.css" type="text/css">
        <link rel="stylesheet" href="css/bootstrap-datepicker.min.css" type="text/css">
        <link rel="icon" type="image/ico" href="india_flag.ico" />
        <!--common css for the application-->
        <link href="css/style.css" rel="stylesheet" type="text/css" />
        <link rel="stylesheet" href="css/jquery-ui.css" type="text/css" />
        <link rel="stylesheet" href="css/menu.css" type="text/css" />
        <link rel="stylesheet" href="js/validationEngine.jquery.css" type="text/css" />
        <link rel="stylesheet" href="js/template.css" type="text/css" />
        <script type="text/javascript" src="js/jquery-ui.min.js"></script>
        <script type="text/javascript" src="js/jquery.validationEngine.js"></script>
        <script type="text/javascript" src="js/jquery.validationEngine-en.js"></script>
        <script type="text/javascript" src="js/vattinxsys.js"></script>
    </head>
    <body>
        <div id="header">
            <h1>VAT-TINXSYS HOME PAGE</h1> 
        </div>  
        <div class="container">
            <ul class="menu">
                <!--<li><a href="Logout" id="logout"><span><span><b style="color: brown!important; font-weight: bold;  margin: 0 auto;  float:center;">Logout</b></span></span></a></li>-->

                <form id="logout" action="Logout" method="Post" style="float:right;  margin: 0 auto; color: black!important; font-weight: bold; " >
                    <div class='col-md-6'>
                        <div class="form-group">
                            <label for="logout"> </label>
                            <input type="submit" value="Logout" id="logout" >
                        </div>
                    </div>
                </form>
            </ul>
            <div id="content">
                <div id="form">
                    <br>
                    <br>
                    <br>
                    <form action="get_tinxsys" method="POST">
                        <div class="row">
                            <div class="col-md-12">
                                <div class='col-sm-4'>
                                    <div class="form-group">
                                        <label for="fromdt">From Date:</label>
                                        <input type='text' name="fromdt" class="form-control datepicker" id="date1"/>
                                    </div>
                                </div>
                                <div class='col-sm-4'>
                                    <div class="form-group">
                                        <label for="todate">To Date:</label>
                                        <input type='text' name="todate" class="form-control datepicker" id="date2"/>
                                    </div>
                                </div>
                                <div class='col-md-6'>
                                    <div class="form-group">
                                        <label for="submit">  </label>
                                        <input type="submit" value="Submit" id="submit">
                                    </div>
                                </div>

                            </div>
                        </div>
                    </form>

                </div>
            </div>
        </div>
        <div id="footer">
            Designed, Developed and Hosted by National Informatics Center (NIC)
        </div>
    </body>
</html>
