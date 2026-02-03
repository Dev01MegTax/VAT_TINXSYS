/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Login;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author NIC
 */
import com.jolbox.bonecp.BoneCPDataSource;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import nl.captcha.Captcha;
import Util.Sha256Generator;

/**
 *
 * @author Rajib
 */
public class Login extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException, SQLException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        HttpSession session = request.getSession();
        if (session.getAttribute("salt") == null || request.getParameter("userid") == null || request.getParameter("pass") == null || request.getParameter("captcha") == null) {
            RequestDispatcher dispatcher = request.getRequestDispatcher("index.jsp");
            if (dispatcher != null) {
                dispatcher.forward(request, response);
            }
        }
        //Connecting the data base and getting the connection**********************************************
        BoneCPDataSource ds = (BoneCPDataSource) getServletContext().getAttribute("dataSource");
        Connection conn = null;
        try {
            conn = ds.getConnection();
        } catch (SQLException ex) {
            System.out.println("" + ex.getMessage());
        }

        //Here getting the connection ends*****************************************************************
        PreparedStatement st = null;
        ResultSet rs = null;
        PreparedStatement st2 = null;
        ResultSet rs2 = null;
        System.out.println("In Login.java--------------------------------");
        String dbsalt = "";
        dbsalt = session.getAttribute("salt").toString();
        System.out.println("Salt from Ajax call :" + dbsalt);
        String dbpass = "";
        int flag = 0;
        int flag2 = 0;

        String userid = request.getParameter("userid").trim();
        String pass = request.getParameter("pass").trim();
        String captchaValue = request.getParameter("captcha");
        String token = session.getId().trim();
        System.out.println("----------------------------------------");
        System.out.println("userid is :" + userid);
        System.out.println("Password(sha1(salt+sha1(pass)) from client is:" + pass);
        System.out.println("token is:" + token);
        System.out.println("------------------------------------------");
        try {
            Captcha captcha = (Captcha) session.getAttribute(Captcha.NAME);

            if (captcha.isCorrect(captchaValue)) {
                System.out.println("captcha correc ");
                String sql = "select * from vat.vat_tinxsys_login where user_id=? ";
                st = conn.prepareStatement(sql);
                st.setString(1, userid);
               
                System.out.println("SQL is: " + sql);
                conn.setAutoCommit(false);
                rs = st.executeQuery();

                if (!userid.equals("") && !pass.equals("")) {
                    if (rs.next()) {
                        System.out.println("------------inside rs------------");
                        dbpass = rs.getString("password");
                     
                        System.out.println("password is" + dbpass);
                       
                        Sha256Generator sha256 = new Sha256Generator();
                        String both = dbsalt + dbpass;
                        sha256.setSha256String(both);
                        String psw = sha256.getSha256String();
                        System.out.println("psw----"+psw);
                        System.out.println("pass----"+pass);
                        if (pass.equals(psw)) {
                            
                            System.out.println("password verified");
                            response.sendRedirect("Home.jsp");
                           

                        } 
                        else {
                            request.setAttribute("errorMSG", "Login Failed,Please try again");
                            RequestDispatcher dispatcher = request.getRequestDispatcher("index.jsp");
                            if (dispatcher != null) {
                                dispatcher.forward(request, response);
                            }
                        }
                        st.close();
                        rs.close();
                    } else {
                        request.setAttribute("errorMSG", "User does not exist!");
                        RequestDispatcher dispatcher = request.getRequestDispatcher("index.jsp");
                        if (dispatcher != null) {
                            dispatcher.forward(request, response);
                        }
                    }
                } else {
                    request.setAttribute("errorMSG", "Invalid Inputs,Please try again");
                    RequestDispatcher dispatcher = request.getRequestDispatcher("index.jsp");
                    if (dispatcher != null) {
                        dispatcher.forward(request, response);
                    }

                }

            } else {
                request.setAttribute("errorMSG", "Invalid Captcha,Please try again");
                RequestDispatcher dispatcher = request.getRequestDispatcher("index.jsp");
                if (dispatcher != null) {
                    dispatcher.forward(request, response);
                }
            }
        } catch (IOException | SQLException | ServletException ex) {
            System.out.println("Exception:" + ex);
            request.setAttribute("errorMSG", "Connection Problem");
            RequestDispatcher dispatcher = request.getRequestDispatcher("index.jsp");
            if (dispatcher != null) {
                dispatcher.forward(request, response);
            }
            if (st != null) {
                st.close();
            }

            if (rs != null) {
                rs.close();
            }

        } finally {
            if (conn != null) {
                conn.close();
            }
            out.close();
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
        try {
            processRequest(request, response);
        } catch (SQLException ex) {
            Logger.getLogger(Login.class.getName()).log(Level.SEVERE, null, ex);
        }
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
        try {
            processRequest(request, response);
        } catch (SQLException ex) {
            Logger.getLogger(Login.class.getName()).log(Level.SEVERE, null, ex);
        }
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
