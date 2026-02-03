package Database.Listener;


import javax.servlet.http.HttpSessionEvent;
import javax.servlet.http.HttpSessionListener;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author NIC
 */
public class SessionListener implements HttpSessionListener{

    @Override
    public void sessionCreated(HttpSessionEvent se) {
        System.out.println("Session is started");
//        BoneCPDataSource ds = (BoneCPDataSource)  se.getSession().getServletContext().getAttribute("dataSource");
//        Connection conn = null;
//        try {
//            conn = ds.getConnection();
//            System.out.println("CONNECTION IN SESSION, OK");
//        } catch (SQLException ex) {
//            System.out.println("CONNECTION IN SESSION, NOT OK");
//            System.out.println("" + ex.getMessage());
//        }
       
    }

    @Override
    public void sessionDestroyed(HttpSessionEvent se) {
        System.out.println("Session is destroyed: "+se.getSession().getId());
    }
    
}
