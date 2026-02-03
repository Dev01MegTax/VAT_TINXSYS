/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Database.Listener;

import com.jolbox.bonecp.BoneCPDataSource;
import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.servlet.ServletContext;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;

 
public class MyListener implements ServletContextListener{
    private BoneCPDataSource ds=new BoneCPDataSource();
    //private Context envContext;
    @Override
    public void contextDestroyed(ServletContextEvent event) {
        try{
            this.ds.close();
            //this.envContext.close();
            System.out.println("Closing the data source.......");
        }catch(Exception e){
            System.out.println("Problem in Closing datasource, Problem: "+e.getMessage());
        }finally{
            System.out.println("Datasource is Successfully closed.");
        }
        
    }

    @Override
    public void contextInitialized(ServletContextEvent event) {
        ServletContext sc = event.getServletContext();
        try
        {
            System.out.println("TestLogin Trying to initialize BoneCPDataSource");
            Context initContext = new InitialContext();
            Context envContext  = (Context)initContext.lookup("java:comp/env");
            this.ds = (BoneCPDataSource)envContext.lookup("jdbc/mypostgre");
            System.out.println("TestLogin BoneCPDataSource Initialized Successfully");
        }
        catch (NamingException ex) 
        {
                System.out.println(" TestLoginError:"+ex.getMessage());
                System.out.println("Problem in initializing BoneCPDataSource due to NamingException");
        }
        catch(Exception e)
        {
                System.out.println("TestLogin Error:"+e.getMessage());
                System.out.println("Problem in initializing BoneCPDataSource due to exception:"+e.getMessage());
        }
        finally{
        }
        sc.setAttribute("dataSource", ds);
         /*
         * NB: Paste this in every page
            BoneCPDataSource ds=(BoneCPDataSource)getServletContext().getAttribute("dataSource");
            Connection conn=null;
            try {conn = ds.getConnection();} catch (SQLException ex) {System.out.println(""+ex.getMessage());}
        */
    }
}
