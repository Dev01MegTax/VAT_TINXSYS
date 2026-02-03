package Servlet;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class DownloadServlet
        extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        CreateZipFileFromMultipleFilesWithZipOutputStream zipfile = new CreateZipFileFromMultipleFilesWithZipOutputStream();
        zipfile.createZip("Archive", request.getServletContext().getRealPath("/"));
        System.out.println("get real path archive-----"+request.getServletContext().getRealPath("/"));
//        out.println("<center><h2>VAT-TINXSYS DATA GENERATED SUCESSFULLY</h2><br><br><h3><a href=\"http://164.100.150.139/VAT_TINXSYS/Archive.zip\">Download VAT-TINXSYS</a></h3></center>\n");
        out.println("<center><h2>VAT-TINXSYS DATA GENERATED SUCESSFULLY</h2><br><br><h3><a href=\"../VAT_TINXSYS/Archive.zip\">Download VAT-TINXSYS</a></h3></center>\n");
        out.println("<br>");
        out.println("<center><h4><a href=Logout>Logout</a></h4></center>");
        out.close();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    public String getServletInfo() {
        return "Short description";
    }
}
