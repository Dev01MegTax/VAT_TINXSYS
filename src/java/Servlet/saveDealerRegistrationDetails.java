/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Servlet;

import com.jolbox.bonecp.BoneCPDataSource;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 *
 * @author NIC
 */
public class saveDealerRegistrationDetails extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        System.out.println("-------------------saveDealerRegistrationDetails-----------------------");

        HttpSession session = request.getSession();

        //This checks whether the request is valid or not by checking the presence of the parameter
        try {
            if (request.getParameter("isUrlSafe") == null) {
                throw new Exception("URL is not safe");
            }
            if (!request.getParameter("isUrlSafe").toString().equals("SAFE")) {
                throw new Exception("URL is not safe");
            }
        } catch (Exception e) {
            System.out.println("Exception in saveDealerRegistrationDetails: " + e);
            response.sendRedirect("ErrorLogout");
            return;
        }
        //*************************************************************************************************
        // Connecting the data base and getting the connection
        //*************************************************************************************************
        BoneCPDataSource ds = (BoneCPDataSource) getServletContext().getAttribute("dataSource");
        Connection conn = null;
        try {
            conn = ds.getConnection();
        } catch (SQLException ex) {
            System.out.println("" + ex.getMessage());
        }
        PreparedStatement st = null;
        PreparedStatement st1 = null;
        try {
             String username = request.getParameter("username");
            String password = request.getParameter("password");
             String email = request.getParameter("email");
            String mobileNumber = request.getParameter("mobile");
           
            

            //*************************************************************************************************
            // Validate TIN, PAN and Username from database
            //*************************************************************************************************
           

           

             
//            if (!isUsernameUnique(username, conn)) {
//                throw new Exception("Username already present.");
//            }

            //*************************************************************************************************
            // Database insertion goes here
            //*************************************************************************************************
            String sql = "insert into vat.vat_tinxsys_login(vat_rc_no, usr_cd, dob, hash, email, mobile) values(?,?,?,?,?,?)";

            conn.setAutoCommit(false);
            //setting the first querry
            st = conn.prepareStatement(sql);
//            st.setString(1, tin);
//            st.setString(2, username);
//            st.setDate(3, new java.sql.Date(dob.()));
//            st.setString(4, password);
//            st.setString(5, email);
//            st.setString(6, mobileNumber);

            int r = st.executeUpdate();
            if (r > 0) {
                conn.commit();
            }
        } catch (Exception e) {
            System.out.println("=======================================================");
            System.out.println("Problem in registration: " + e);
            System.out.println("=======================================================");
            try {
                conn.rollback();
            } catch (Exception ex) {
            };
            request.setAttribute("errorMsg", "Problem in saving Data...");
            RequestDispatcher dispatcher = request.getRequestDispatcher("dealerRegistration.jsp");
            if (dispatcher != null) {
                dispatcher.forward(request, response);
            }
        } finally {
            try {
                conn.setAutoCommit(true);
            } catch (SQLException e) {
            }
            if (st != null) {
                try {
                    st.close();
                } catch (SQLException e) {
                }
                st = null;
            }
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                }
                conn = null;
            }
        }
    }

    //This method checks whether the tin is actually present in  the database
//    private boolean isTinValid(String tin, Connection con) throws SQLException {
//        String sql = "select * from vat.regd_dealer rd where vat_rc_no=?";
//        ResultSet rs = null;
//        PreparedStatement st = null;
//        st = con.prepareStatement(sql);
//        st.setString(1, tin);
//        rs = st.executeQuery();
//        boolean flag = false;
//        if (rs.next()) {
//            flag = true;
//        }
//
//        if (st != null) {
//            try {
//                st.close();
//            } catch (SQLException e) {
//            }
//        }
//        if (rs != null) {
//            try {
//                rs.close();
//            } catch (SQLException e) {
//            }
//        }
//        return flag;
//    }

    //This method checks whether the account already exist
    private boolean accountAlreadyExist(String username, Connection con) throws SQLException {
        String sql = "select * from vat.vat_tinxsys_login ld where ld.user_id=?";
        ResultSet rs = null;
        PreparedStatement st = null;
        st = con.prepareStatement(sql);
        st.setString(1, username);
        rs = st.executeQuery();
        boolean flag = false;
        if (rs.next()) {
            flag = true;
        }

        if (st != null) {
            try {
                st.close();
            } catch (SQLException e) {
            }
        }
        if (rs != null) {
            try {
                rs.close();
            } catch (SQLException e) {
            }
        }
        return flag;
    }

    //This method checks whether the username is unique or not
//    private boolean isUsernameUnique(String username, Connection con) throws SQLException {
//        String sql = "select * from vat.login_dealer ld where ld.usr_cd=?";
//        ResultSet rs = null;
//        PreparedStatement st = null;
//        st = con.prepareStatement(sql);
//        st.setString(1, username);
//        rs = st.executeQuery();
//        boolean flag = true;
//        if (rs.next()) {
//            flag = false;
//        }
//
//        if (st != null) {
//            try {
//                st.close();
//            } catch (SQLException e) {
//            }
//        }
//        if (rs != null) {
//            try {
//                rs.close();
//            } catch (SQLException e) {
//            }
//        }
//        return flag;
//    }

    //This method checks whether the Tin number matches with the corresponding pan
//    private boolean tinMatchWithPan(String tin, String pan, Connection con) throws SQLException {
//        String sql = "select * from vat.regd_dealer rd where rd.vat_rc_no=? and rd.pan_no=?";
//        ResultSet rs = null;
//        PreparedStatement st = null;
//        st = con.prepareStatement(sql);
//        st.setString(1, tin);
//        st.setString(2, pan);
//        rs = st.executeQuery();
//        boolean flag = false;
//        if (rs.next()) {
//            flag = true;
//        }
//
//        if (st != null) {
//            try {
//                st.close();
//            } catch (SQLException e) {
//            }
//        }
//        if (rs != null) {
//            try {
//                rs.close();
//            } catch (SQLException e) {
//            }
//        }
//        return flag;
//    }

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
