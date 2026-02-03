/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Servlet;

import DAO.getTinxsys;
import com.jolbox.bonecp.BoneCPDataSource;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author NIC
 */
public class get_tinxsys extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            String fromdt = request.getParameter("fromdt");
            String todate = request.getParameter("todate");
            Date initDate1 = new SimpleDateFormat("dd-MM-yyyy").parse(fromdt);
            Date initDate2 = new SimpleDateFormat("dd-MM-yyyy").parse(todate);
            SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
            String parsedDate1 = formatter.format(initDate1);
            String parsedDate2 = formatter.format(initDate2);
            BoneCPDataSource ds = (BoneCPDataSource) getServletContext().getAttribute("dataSource");
            Connection con = null;
            try {
                con = ds.getConnection();
            } catch (SQLException ex) {
                Logger.getLogger(get_tinxsys.class.getName()).log(Level.SEVERE, null, ex);
            }
            getTinxsys getdata = new getTinxsys();
            System.out.println("------------write data------");
            getdata.getDLMB(con, parsedDate1, parsedDate2);
            getdata.getBDWS(con, parsedDate1, parsedDate2);
            getdata.getPBIN(con, parsedDate1, parsedDate2);
            getdata.getCMSD(con, parsedDate1, parsedDate2);
            getdata.getOMDL(con, parsedDate1, parsedDate2);
            getdata.getCIDL(con, parsedDate1, parsedDate2);
            getdata.getCUDL(con, parsedDate1, parsedDate2);
            getdata.getCBDL(con, parsedDate1, parsedDate2);
            getdata.getCIDLOnline(con, parsedDate1, parsedDate2);
            getdata.getCUDLONLINE(con, parsedDate1, parsedDate2);
            getdata.getWDWS(con, parsedDate1, parsedDate2);

            RequestDispatcher rd = request.getRequestDispatcher("DownloadServlet?frmdt=" + parsedDate1 + "&todate=" + parsedDate2);
            rd.forward(request, response);

        } catch (ParseException ex) {
            Logger.getLogger(get_tinxsys.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
