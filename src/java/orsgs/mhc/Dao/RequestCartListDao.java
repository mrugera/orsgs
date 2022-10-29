/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package orsgs.mhc.Dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import org.hibernate.Query;
import org.hibernate.Session;
import orsgs.mhc.Domain.RequestCart;
import orsgs.mhc.Domain.RequestCartList;

/**
 *
 * @author ElitBook
 */
public class RequestCartListDao extends GenericDao<RequestCartList> {

    public RequestCartList getid(int cartid) {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        RequestCartList gd = (RequestCartList) s.get(RequestCartList.class, cartid);
        return gd;

    }

    public List<RequestCartList> allrequestCartList() {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q = s.createQuery("FROM RequestCartList st");
        List<RequestCartList> list = q.list();
        s.close();

        return list;

    }

    public RequestCartList getRequestCartListCode(Integer streturn) {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q = s.createQuery("FROM RequestCartList st WHERE st.cartID=?");
        q.setInteger(0, streturn);
        RequestCartList e = (RequestCartList) s.get(RequestCartList.class, streturn);

        s.close();
        return e;
    }

    public int getLastRequestCartListID() {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q = s.createQuery("select max(cartID) FROM RequestCartList");
        int stre = (int) q.uniqueResult();
        s.close();
        return stre;
    }

    public List<RequestCartList> getAllRequestInfoBasedRequeCode(String recode) {
        Session s = SessionManager.getSession();
        Query q = s.createQuery("FROM RequestCartList r WHERE r.requestcart.requestCode=:recode");
        q.setString("recode", recode);
        List<RequestCartList> r = q.list();
        s.close();
        return r;
    }

    public List<RequestCartList> getAllRequestInfoBasedRequeCodeHR(String recode) {
        Session s = SessionManager.getSession();
        Query q = s.createQuery("FROM RequestCartList r WHERE r.quantityreceived=0 AND r.requestcart.requestCode=:recode");
        q.setString("recode", recode);
        List<RequestCartList> r = q.list();
        s.close();
        return r;
    }

    public List<RequestCartList> getAllrequestCARTID(String recartID) {
        List<RequestCartList> all = new ArrayList<>();
        try {
            Class.forName("com.mysql.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost/mhc", "root", "rugera");

            PreparedStatement pst = con.prepareStatement("SELECT * FROM REQUESTCARTLIST WHERE REQUESTCARTID=?");
            pst.setString(1, recartID);
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                RequestCartList rqu = new RequestCartList();
                rqu.setCartID(rs.getInt(1));
                rqu.setQuantityrequested(rs.getDouble(2));
                rqu.setGood(new GoodDao().getGoodCode(rs.getString(3)));
                rqu.setRequestcart(new RequestCartDao().geRequestCartCode(rs.getString(4)));
                rqu.setQuantityreceived(rs.getDouble(5));

                all.add(rqu);
            }
        } catch (Exception e) {
        }
        return all;
    }

    public List<RequestCartList> getRequestByGoodCodel(String gcode) {
        List<RequestCartList> all = new ArrayList<>();
        try {
            Class.forName("com.mysql.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost/mhc", "root", "rugera");

            PreparedStatement pst = con.prepareStatement("SELECT * FROM REQUESTCARTLIST WHERE GOODID=?");
            pst.setString(1, gcode);
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                RequestCartList rqu = new RequestCartList();
                rqu.setCartID(rs.getInt(1));
                rqu.setQuantityrequested(rs.getDouble(2));
                rqu.setGood(new GoodDao().getGoodCode(rs.getString(3)));
                rqu.setRequestcart(new RequestCartDao().geRequestCartCode(rs.getString(4)));
                rqu.setQuantityreceived(rs.getDouble(5));

                all.add(rqu);
            }
        } catch (Exception e) {
        }
        return all;
    }

    public List<RequestCartList> getrequestCodeGoodCode(String rcode, String gdCode) {
        List<RequestCartList> RequestCodeGoodCode = new ArrayList<>();
        try {
            Class.forName("com.mysql.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost/mhc", "root", "rugera");

            PreparedStatement pst = con.prepareStatement("SELECT * FROM REQUESTCARTLIST WHERE GOODID=? AND REQUESTCARTID=?");
            pst.setString(1, rcode);
            pst.setString(2, gdCode);
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                RequestCartList rqu = new RequestCartList();
                rqu.setCartID(rs.getInt(1));
                rqu.setQuantityrequested(rs.getDouble(2));
                rqu.setGood(new GoodDao().getGoodCode(rs.getString(3)));
                rqu.setRequestcart(new RequestCartDao().geRequestCartCode(rs.getString(4)));
                rqu.setQuantityreceived(rs.getDouble(5));

                RequestCodeGoodCode.add(rqu);
            }
        } catch (Exception e) {

        }
        return RequestCodeGoodCode;
    }
// public int countRequestcartlist(){
//     Session s=SessionManager.getSession();
//     s.beginTransaction();
//     Query q=s.createQuery("SELECT count(cartID) FROM RequestCartList");
////     q.setString("rcode", rcode);
//        
//      int re=(int) q.uniqueResult();
//      s.close();
//     return re;
// }

    public Long countRequestcartList(String rcode) {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q = s.createQuery("select COUNT(cartID) FROM RequestCartList rs WHERE rs.requestcart.requestCode=:rcode");
        q.setString("rcode", rcode);
        Long stre = (Long) q.uniqueResult();
        s.close();
        return stre;
    }
    
  

    public List<RequestCartList> getApprovedRequestbyGoodcode(String gd) {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q = s.createQuery("FROM RequestCartList rl WHERE rl.good.goodcode=? and rl.quantityreceived>0");
        q.setString(0, gd);
        List<RequestCartList> r = q.list();
        s.close();
        return r;

    }
    public List<RequestCartList> getApprovedRequestbyApplicant(String appli){
         Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q = s.createQuery("FROM RequestCartList rl WHERE rl.requestcart.employee.ID=? and rl.quantityreceived>0");
        q.setString(0, appli);
        List<RequestCartList> r = q.list();
        s.close();
        return r;
    }

    public List<RequestCartList> getCartIdRequestCodeGoodCode(int cId, String rcode, String gdCode) {
        List<RequestCartList> RequestCodeGoodCode = new ArrayList<>();
        try {
            Class.forName("com.mysql.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost/mhc", "root", "rugera");

            PreparedStatement pst = con.prepareStatement("SELECT * FROM REQUESTCARTLIST WHERE CARTID=? AND GOODID=? AND REQUESTCARTID=?");
            pst.setInt(1, cId);
            pst.setString(2, rcode);
            pst.setString(3, gdCode);
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                RequestCartList rqu = new RequestCartList();
                rqu.setCartID(rs.getInt(1));
                rqu.setQuantityrequested(rs.getDouble(2));
                rqu.setGood(new GoodDao().getGoodCode(rs.getString(3)));
                rqu.setRequestcart(new RequestCartDao().geRequestCartCode(rs.getString(4)));
                rqu.setQuantityreceived(rs.getDouble(5));

                RequestCodeGoodCode.add(rqu);
            }
        } catch (Exception e) {

        }
        return RequestCodeGoodCode;
    }

    public List<RequestCartList> getRequestCartListQuantity(String reCartID) {
        Session s = SessionManager.getSession();
        Query q = s.createQuery(" FROM  RequestCartList r WHERE r.quantityreceived >0 and r.requestcart.employee.ID =:reCartID ");
        q.setString("reCartID", reCartID);

//        q.setDouble(0, quareceived);
        List<RequestCartList> list = q.list();
        s.close();
        return list;
    }

    public List<RequestCartList> getRequestedGoodQuantityReceived(String requestCartCode) {
        List<RequestCartList> RequestCodeGoodCode = new ArrayList<>();
        try {
            Class.forName("com.mysql.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost/mhc", "root", "rugera");

            PreparedStatement pst = con.prepareStatement(" SELECT * FROM REQUESTCARTLIST WHERE REQUESTCARTID=? AND QUANTITYRECEIVED IS NOT NULL");
            pst.setString(1, requestCartCode);
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                RequestCartList rqu = new RequestCartList();
                rqu.setCartID(rs.getInt(1));
                rqu.setQuantityrequested(rs.getDouble(2));
                rqu.setGood(new GoodDao().getGoodCode(rs.getString(3)));
                rqu.setRequestcart(new RequestCartDao().geRequestCartCode(rs.getString(4)));
                rqu.setQuantityreceived(rs.getDouble(5));

                RequestCodeGoodCode.add(rqu);
            }
        } catch (Exception e) {

        }
        return RequestCodeGoodCode;
    }

//    public RequestCartList countRequest(){
//        
//    }
}
