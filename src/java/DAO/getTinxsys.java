/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package DAO;

import java.io.File;
import java.io.FileOutputStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author NIC
 */
public class getTinxsys {

    public byte[] getDLMB(Connection con, String parsedDate1, String parsedDate2) {
        byte[] array = null;
        try {

            PreparedStatement ps = null;
            ResultSet rs = null;
            String sqlDLMB = "select 'DLMB$'||vat_rc_no||'$'||COALESCE(cst_rc_no,'')||'$'||COALESCE(trade_nm,'')||'$'||COALESCE(street,'')||'$'||COALESCE(city_town_vill,'')||'$'||\n"
                    + "COALESCE(pin_code::numeric::text,'') ||'$'||'$'||'$'||'$'||COALESCE(dist_cd,'')||'$'||COALESCE(circle_cd,'')||'$'||COALESCE(busi_cd.descr,'')||'$'||COALESCE(busi_nature.descr,'')||'$'||\n"
                    + "COALESCE(TO_CHAR(cst_rc_dt,'DD-MON-YYYY'),'')||'$'||'$'||'A'||'$'||COALESCE(pan_no,'') \n"
                    + "from vat.regd_dealer,vat.busi_nature,vat.busi_cd \n"
                    + "where (substring(regd_dealer.busi_nature,1,1))=busi_nature.busi_nature and regd_dealer.busi_cd=busi_cd.busi_cd\n"
                    + "and  (regd_dealer.LOG_DT)>=TO_DATE(?,'yyyy-MM-dd') \n"
                    + "and  (regd_dealer.LOG_DT)<=TO_DATE(?,'yyyy-MM-dd') and status_cd in ('R','I','PC') and (cst_rc_no<>' ' or cst_rc_no <> null) order by vat_rc_no";
            ps = con.prepareStatement(sqlDLMB);
            ps.setString(1, parsedDate1);
            ps.setString(2, parsedDate2);
            rs = ps.executeQuery();
             File f = new File("D:/VAT-TINXSYS/DLMB.txt");
            FileOutputStream fp = new FileOutputStream(f);
            while (rs.next()) {
                String tindata = rs.getString(1);
                 if (tindata != null) {
                    fp.write(tindata.getBytes());
                    String newline = "\r\n";
                    fp.write(newline.getBytes());
//                    array = tindata.getBytes();
//                    fp.write(array);

                }
            }
            fp.flush();
            fp.close();

        } catch (Exception e) {
            e.printStackTrace();

        }
//        System.out.println(array.length);
        return array;
    }

    public void getBDWS(Connection con, String parsedDate1, String parsedDate2) {
        try {
            PreparedStatement ps = null;
            ResultSet rs = null;
            String sql = " select 'BDWS$'||regd_dealer.vat_rc_no||'$'||COALESCE(regd_dealer.cst_rc_no,'')||'$' ||'$'||COALESCE(dlr_branch_office.addr1,'')||'$'||COALESCE(dlr_branch_office.addr2,'')||'$'||COALESCE(dlr_branch_office.street,'')||'$'||'$'||'$' \n"
                    + "from vat.dlr_branch_office,vat.regd_dealer where dlr_branch_office.rc_no = regd_dealer.rc_no \n"
                    + "and  (dlr_branch_office.LOG_DT)>=TO_DATE(?,'yyyy-MM-dd')  and (dlr_branch_office.LOG_DT)<=TO_DATE(?,'yyyy-MM-dd') \n"
                    + "and status_cd in ('R','I','PC') and (cst_rc_no<>'' or cst_rc_no <> null) order by vat_rc_no;";
            ps = con.prepareStatement(sql);
            ps.setString(1, parsedDate1);
            ps.setString(2, parsedDate2);
            rs = ps.executeQuery();
             File f = new File("D:/VAT-TINXSYS/BDWS.txt");
            FileOutputStream fp = new FileOutputStream(f);
            while (rs.next()) {
                String tindata = rs.getString(1);
                if (tindata != null) {
                    fp.write(tindata.getBytes());
                    String newline = "\r\n";
                    fp.write(newline.getBytes());
                }
            }
            fp.flush();
            fp.close();

        } catch (Exception e) {
            e.printStackTrace();

        }

    }

    public void getPBIN(Connection con, String parsedDate1, String parsedDate2) {
        try {
            PreparedStatement ps = null;
            ResultSet rs = null;
            String sql = " select 'PBIN$'||regd_dealer.vat_rc_no||'$'||COALESCE(regd_dealer.cst_rc_no,'')||'$'||COALESCE(busi_nature.descr,'') \n"
                    + " from vat.busi_nature ,vat.regd_dealer where (substr(regd_dealer.busi_nature,1,1))=busi_nature.busi_nature\n"
                    + " and  (regd_dealer.log_dt)>=TO_DATE(?,'yyyy-MM-dd') and  (regd_dealer.log_dt)<=TO_DATE(?,'yyyy-MM-dd') \n"
                    + " and status_cd in ('R','I','PC') and (cst_rc_no<>' ' or cst_rc_no <> null) order by vat_rc_no";
            ps = con.prepareStatement(sql);
            ps.setString(1, parsedDate1);
            ps.setString(2, parsedDate2);
            rs = ps.executeQuery();
             File f = new File("D:/VAT-TINXSYS/PBIN.txt");
            FileOutputStream fp = new FileOutputStream(f);
            while (rs.next()) {
                String tindata = rs.getString(1);
                if (tindata != null) {
                    fp.write(tindata.getBytes());
                    String newline = "\r\n";
                    fp.write(newline.getBytes());
                }
            }
            fp.flush();
            fp.close();

        } catch (Exception e) {
            e.printStackTrace();

        }

    }

    public void getCMSD(Connection con, String parsedDate1, String parsedDate2) {
        try {
            PreparedStatement ps = null;
            ResultSet rs = null;
            String sql = "select 'CMSD$'||regd_dealer.vat_rc_no||'$'||COALESCE(regd_dealer.cst_rc_no,'')||'$'||COALESCE(dlr_commodity.comm_cd,'') \n"
                    + " from vat.dlr_commodity ,vat.regd_dealer where dlr_commodity.rc_no=regd_dealer.rc_no and  (dlr_commodity.log_dt)>= TO_DATE(?,'yyyy-MM-dd')\n"
                    + " and  (dlr_commodity.log_dt)<=TO_DATE(?,'yyyy-MM-dd')  and status_cd in ('R','I','PC') and (cst_rc_no<>' ' or cst_rc_no <> null) order by vat_rc_no";
            ps = con.prepareStatement(sql);
            ps.setString(1, parsedDate1);
            ps.setString(2, parsedDate2);
            rs = ps.executeQuery();
             File f = new File("D:/VAT-TINXSYS/CMSD.txt");
            FileOutputStream fp = new FileOutputStream(f);
            while (rs.next()) {
                String tindata = rs.getString(1);
                if (tindata != null) {
                    fp.write(tindata.getBytes());
                    String newline = "\r\n";
                    fp.write(newline.getBytes());
                }
            }
            fp.flush();
            fp.close();

        } catch (Exception e) {
            e.printStackTrace();

        }

    }

    public void getOMDL(Connection con, String parsedDate1, String parsedDate2) {
        try {
            PreparedStatement ps = null;
            ResultSet rs = null;
            String sql = "select 'OMDL$'||'$'||'$'||reg_office_cd||'$'||descr from vat.reg_office";
            ps = con.prepareStatement(sql);
//            ps.setString(1, parsedDate1);
//            ps.setString(2, parsedDate2);
            rs = ps.executeQuery();
             File f = new File("D:/VAT-TINXSYS/OMDL.txt");
            FileOutputStream fp = new FileOutputStream(f);
            while (rs.next()) {
                String tindata = rs.getString(1);
                if (tindata != null) {
                    fp.write(tindata.getBytes());
                    String newline = "\r\n";
                    fp.write(newline.getBytes());
                }
            }
            fp.flush();
            fp.close();

        } catch (Exception e) {
            e.printStackTrace();

        }

    }

    public void getCIDL(Connection con, String parsedDate1, String parsedDate2) {
        try {
            PreparedStatement ps = null;
            ResultSet rs = null;
            String sql = " SELECT 'CIDL$'||TIN_NO||'$'||COALESCE(CST_RC_NO,'')||'$'||COALESCE(TRADE_NM,'')||'$'||COALESCE(DIST_CD,'')||'$'||COALESCE(ISSUE_OFF_CD,'')||'$'||COALESCE(TO_CHAR(ISSUE_DATE,'DD-MON-YYYY')),''||'$'||COALESCE(C_FORM_SERIES_NO),''||'$'||COALESCE(C_FORM_SERIAL_NO,'')\n"
                    + "   FROM vat.DF_ISSUE_TINXSYS WHERE FORM_TYPE='C' ORDER BY TIN_NO,CAST(C_FORM_SERIAL_NO AS NUMERIC) ";
            ps = con.prepareStatement(sql);
//            ps.setString(1, parsedDate1);
//            ps.setString(2, parsedDate2);
            rs = ps.executeQuery();
 
            File f = new File("D:/VAT-TINXSYS/CIDL.txt");
            FileOutputStream fp = new FileOutputStream(f);
            while (rs.next()) {
                String tindata = rs.getString(1);
                if (tindata != null) {
                    fp.write(tindata.getBytes());
                    String newline = "\r\n";
                    fp.write(newline.getBytes());
                }
            }
            fp.flush();
            fp.close();

        } catch (Exception e) {
            e.printStackTrace();

        }

    }

    public void getCUDL(Connection con, String parsedDate1, String parsedDate2) {
        try {
            PreparedStatement ps = null;
            ResultSet rs = null;
            String sql = " SELECT \n"
                    + "'CUDL$'||R.VAT_RC_NO \n"
                    + "||'$'||R.VAT_RC_NO||'$'||COALESCE(D.CONSIGNOR_TIN)||'$'||''||'$'||COALESCE(D.CONSIGNOR_TRADENM)||'$'||COALESCE(S.STATE_NM)||'$'\n"
                    + "||COALESCE(S.STATE_NM)||'$'||''||'$'||''||'$'||''||'$'||''||'$'||''||'$'||COALESCE(D.SERIES)||'$'||COALESCE(D.DF_SL_NO::numeric::text,'')||'$'||D.TOT_INV||'$'||D.TOT_VAL||'$'||''||'$'||''||'$'||vat.getficalyear(D.UTIL_DATE) \n"
                    + "FROM vat.DF_UTILISATION D, vat.REGD_DEALER R, vat.STATE_CD S WHERE  TRIM(D.CONSIGNEE_RC_NO)=TRIM(R.CST_RC_NO) \n"
                    + "AND S.STATE_CD=D.STATE_OF_PURCH and  (D.LOG_DT)>=TO_DATE(?,'yyyy-MM-dd')   and  (D.LOG_DT)<=TO_DATE(?,'yyyy-MM-dd')  ORDER BY R.VAT_RC_NO;";
            ps = con.prepareStatement(sql);
            ps.setString(1, parsedDate1);
            ps.setString(2, parsedDate2);
            rs = ps.executeQuery();
 
            File f = new File("D:/VAT-TINXSYS/CUDL.txt");
            FileOutputStream fp = new FileOutputStream(f);
            while (rs.next()) {
                String tindata = rs.getString(1);
                if (tindata != null) {
                    fp.write(tindata.getBytes());
                    String newline = "\r\n";
                    fp.write(newline.getBytes());
                }
            }
            fp.flush();
            fp.close();

        } catch (Exception e) {
            e.printStackTrace();

        }

    }

    public void getCBDL(Connection con, String parsedDate1, String parsedDate2) {
        try {
            PreparedStatement ps = null;
            ResultSet rs = null;
            String sql = "SELECT\n"
                    + "'CBDL$'||COALESCE(CI_DI_PURCHASERTIN,'')||'$'||COALESCE(CI_DI_PURCHASERCST,'')||'$'||COALESCE(CI_DI_SERIESNUMBER,'')||'$'||COALESCE(CI_DI_SERIALNUMBER,'')||'$'\n"
                    + "||COALESCE(CI_DI_INVOICENUMBER,'')||'$'|| CI_DI_INVOICEDATE||'$'||COALESCE(CI_DI_INVOICEVALUE::numeric::text,'')||'$'||COALESCE(CI_DI_COMMODITYCODE,'')  \n"
                    + "FROM  vat.CI_INVOICEDETAILS WHERE CI_DI_COMMODITYCODE IS NOT NULL  ORDER BY CI_DI_PURCHASERTIN";
            ps = con.prepareStatement(sql);
//            ps.setString(1, parsedDate1);
//            ps.setString(2, parsedDate2);
            rs = ps.executeQuery();
 
            File f = new File("D:/VAT-TINXSYS/CBDL.txt");
            FileOutputStream fp = new FileOutputStream(f);
            while (rs.next()) {
                String tindata = rs.getString(1);
                if (tindata != null) {
                    fp.write(tindata.getBytes());
                    String newline = "\r\n";
                    fp.write(newline.getBytes());
                }
            }
            fp.flush();
            fp.close();

        } catch (Exception e) {
            e.printStackTrace();

        }

    }

    public void getCIDLOnline(Connection con, String parsedDate1, String parsedDate2) {
        try {
            PreparedStatement ps = null;
            ResultSet rs = null;
            String sql = "  SELECT 'CIDL$'||R.VAT_RC_NO ||'$'||COALESCE(R.CST_RC_NO,'')||'$'||COALESCE(R.TRADE_NM,'')||'$'||COALESCE(R.CIRCLE_CD,'')||'$'||COALESCE(D.ISSUE_OFF_CD,'')||'$'||COALESCE(TO_CHAR(I.LOG_DATE,'DD-MON-YYYY'),'')||'$'||COALESCE(D.SERIES,'')||'$'||COALESCE(D.DF_SL_NO::numeric::text,'')\n"
                    + "FROM vat.DF_REQUEST_ONLINE D\n"
                    + "LEFT OUTER JOIN vat.REGD_DEALER R ON TRIM(D.VAT_RC_NO)=TRIM(R.VAT_RC_NO)\n"
                    + "LEFT OUTER JOIN vat.DF_ISSUE_ONLINE I ON I.ACK_NO = D.ACK_NO\n"
                    + "WHERE  (I.LOG_DATE)>=TO_DATE(?,'yyyy-MM-dd')  and  (I.LOG_DATE)<=TO_DATE(?,'yyyy-MM-dd')  ";
            ps = con.prepareStatement(sql);
            ps.setString(1, parsedDate1);
            ps.setString(2, parsedDate2);
            rs = ps.executeQuery();
            File f = new File("D:/VAT-TINXSYS/CIDLONLINE.txt");
 
            FileOutputStream fp = new FileOutputStream(f);
            while (rs.next()) {
                String tindata = rs.getString(1);
                if (tindata != null) {
                    fp.write(tindata.getBytes());
                    String newline = "\r\n";
                    fp.write(newline.getBytes());
                }
            }
            fp.flush();
            fp.close();

        } catch (Exception e) {
            e.printStackTrace();

        }

    }

    public void getCUDLONLINE(Connection con, String parsedDate1, String parsedDate2) {
        try {
            PreparedStatement ps = null;
            ResultSet rs = null;
            String sql = " SELECT 'CUDL$'||R.VAT_RC_NO ||'$'||R.VAT_RC_NO||'$'||COALESCE(D.CONSIGNOR_TIN,'')||'$'||''||'$'||COALESCE (D.CONSIGNOR_TRADE_NM,'')||'$'||COALESCE (S.STATE_NM,'')||'$'||COALESCE(S.STATE_NM,'')||'$'||''||'$'||''||'$'||''||'$'||''||'$'||''||'$'||COALESCE(D.SERIES,'')||'$'||\n"
                    + "COALESCE(D.DF_SL_NO::numeric::text,'')||'$'||(select count(I.invoice_no) as TOT_INV from vat.DF_INVOICE_ONLINE_NEW I where i.ack_no = d.ack_no)||'$'||\n"
                    + "(select sum(I.invoice_value) as TOT_AMT from vat.DF_INVOICE_ONLINE_NEW I where i.ack_no = d.ack_no)||'$'||''||'$'||''||'$'||vat.getficalyear(D.request_DATE) as fin_date \n"
                    + "FROM vat.DF_REQUEST_ONLINE D\n"
                    + "LEFT OUTER JOIN vat.REGD_DEALER R ON TRIM(D.VAT_RC_NO)=TRIM(R.VAT_RC_NO)\n"
                    + "LEFT OUTER JOIN vat.STATE_CD S ON S.STATE_CD=D.STATE_OF_PURCH \n"
                    + "WHERE D.request_status='Y' and (D.request_date)>=TO_DATE(?,'yyyy-MM-dd') and  (D.request_date)<=TO_DATE(?,'yyyy-MM-dd')";
            ps = con.prepareStatement(sql);
            ps.setString(1, parsedDate1);
            ps.setString(2, parsedDate2);
            rs = ps.executeQuery();
 
            File f = new File("D:/VAT-TINXSYS/CUDLONLINE.txt");
            FileOutputStream fp = new FileOutputStream(f);
            while (rs.next()) {
                String tindata = rs.getString(1);
                if (tindata != null) {
                    fp.write(tindata.getBytes());
                    String newline = "\r\n";
                    fp.write(newline.getBytes());
                }
            }
            fp.flush();
            fp.close();

        } catch (Exception e) {
            e.printStackTrace();

        }

    }

    public void getWDWS(Connection con, String parsedDate1, String parsedDate2) {
        try {
            PreparedStatement ps = null;
            ResultSet rs = null;
            String sql = " select 'WDWS$'||regd_dealer.vat_rc_no||'$'||regd_dealer.cst_rc_no||'$'||'$'||COALESCE(dlr_godown.addr1,'')||'$'||COALESCE(dlr_godown.addr2,'')||'$'||COALESCE(dlr_godown.street,'')||'$'||'$'||'$' \n"
                    + " from vat.dlr_godown ,vat.regd_dealer\n"
                    + " where dlr_godown.rc_no = regd_dealer.rc_no and  (dlr_godown.log_dt)>= TO_DATE(?,'yyyy-MM-dd') and  (dlr_godown.log_dt)<=TO_DATE(?,'yyyy-MM-dd') \n"
                    + " and status_cd in ('R','I','PC') and (cst_rc_no<>' ' or cst_rc_no <> null) order by vat_rc_no";
            ps = con.prepareStatement(sql);
 
            ps.setString(1, parsedDate1);
            ps.setString(2, parsedDate2);
            rs = ps.executeQuery();
            File f = new File("D:/VAT-TINXSYS/WDWS.txt");

            FileOutputStream fp = new FileOutputStream(f);
            while (rs.next()) {
                String tindata = rs.getString(1);
                if (tindata != null) {
                    fp.write(tindata.getBytes());
                    String newline = "\r\n";
                    fp.write(newline.getBytes());
                }
            }
            fp.flush();
            fp.close();
            rs.close();
            rs = null;
            ps.close();
            ps = null;
            con.close();
            con = null;
        } catch (Exception e) {
            e.printStackTrace();

        }

    }

}
