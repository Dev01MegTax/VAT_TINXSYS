<%-- 
    Document   : noscriptError
    Created on : Feb 21, 2012, 1:29:45 AM
    Author     : Rajib
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link rel="stylesheet" href="css/style.css" type="text/css" media="screen">
        <title>Please Enable Javascript</title>
    </head>
    <body>
        
        <div class="noscript1">
            <h2>Javascript not found error:</h2>
            This page uses Javascript. Your browser either doesn't support Javascript or you have it turned off.
            To see this page as it is meant to appear please use a Javascript enabled browser or Enable the javascript of your current browser and click the link.
            <br/><a href="saveSaltAtPageLoad">Go back to Login Page</a>
            <br/>
            <h2>Process to enable javascript in common browser</h2>
            <ul>
                <li>Google Chrome</li>
                <ul>
                    <li>Click the wrench menu on the extreme top right corner of browser.</li>
                    <li>Select options from the drop down menu.</li>
                    <li>Click Under The Hood tab.</li>
                    <li>Click the content setting button from Privacy setting.</li>
                    <li>check the "Allow all site to run Javascript" checkbox</li>
                    <li>close the wrench menu tab.</li>
                </ul>
                <li>Internet Explorer 6.0+</li>
                <ul>
                    <li>Click the Tools menu.</li>
                    <li>Select Internet Options.</li>
                    <li>Click the Security tab.</li>
                    <li>Click the Custom Level button.</li>
                    <li>Scroll down until you see the 'Scripting' section. Select the 'Enable' radio button for 'Active Scripting.'</li>
                    <li>Click the OK button.</li>
                    <li>If you see a confirmation window, click the Yes button.</li>
                    
                </ul>
                <li>Firefox 3.6+</li>
                <ul>
                    <li>Click the Tools menu.</li>
                    <li>Select Options.</li>
                    <li>Click the Content tab.</li>
                    <li>Select the 'Enable JavaScript' checkbox.</li>
                    <li>Click the OK button.</li>
                </ul>
                <li>Safari 2 or 3</li>
                <ul>
                    <li>Click the Safari menu.</li>
                    <li>Select Preferences.</li>
                    <li>Click the Security tab.</li>
                    <li>Select the 'Enable JavaScript' checkbox.</li>
                </ul>
            </ul>
        </div>
    </body>
</html>
