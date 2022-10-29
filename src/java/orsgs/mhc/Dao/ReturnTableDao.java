/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package orsgs.mhc.Dao;

import java.util.Date;
import java.util.List;
import org.hibernate.Query;
import org.hibernate.Session;
import orsgs.mhc.Domain.ReturnTable;

/**
 *
 * @author ElitBook
 */
public class ReturnTableDao extends GenericDao<ReturnTable> {

    public List<ReturnTable> allReturns() {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q = s.createQuery("FROM ReturnTable ");
        List<ReturnTable> r = q.list();
        s.close();
        return r;

    }

    public List<ReturnTable> takeInfoConfirmreturn(String retN, int reqNo, String gdc) {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q = s.createQuery("FROM ReturnTable rt WHERE rt.returnCode=:retN and rt.requestcartlist.cartID=:reqNo and rt.requestcartlist.good.goodcode=:gdc");
        q.setString("retN", retN);
        q.setInteger("reqNo", reqNo);
        q.setString("gdc", gdc);
        List<ReturnTable> r = q.list();
        s.close();
        return r;
    }

    public List<ReturnTable> getApprovedReturns(String appId) {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q = s.createQuery("FROM ReturnTable rt WHERE rt.requestcartlist.requestcart.employee=:appId and rt.returndecision='approved'");
        q.setString("appId", appId);
        List<ReturnTable> r = q.list();
        s.close();
        return r;
    }

    public List<ReturnTable> getPendingReturns(String appId) {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q = s.createQuery("FROM ReturnTable rt WHERE rt.requestcartlist.requestcart.employee=:appId and rt.returndecision='pending'");
        q.setString("appId", appId);
        List<ReturnTable> r = q.list();
        s.close();
        return r;
    }

    public List<ReturnTable> getPendingReturnHR() {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q = s.createQuery("FROM ReturnTable rt WHERE rt.returndecision='pending'");

        List<ReturnTable> r = q.list();
        s.close();
        return r;
    }

    public List<ReturnTable> getAllApprovedReturns() {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q = s.createQuery("FROM ReturnTable rt WHERE rt.returndecision='approved'");

        List<ReturnTable> r = q.list();
        s.close();
        return r;
    }

    public ReturnTable getReturNo(String reNO) {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        ReturnTable e = (ReturnTable) s.get(ReturnTable.class, reNO);

        return e;

    }

    public String getLastRecordReturnTable() {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q = s.createQuery("select max(returnCode) FROM ReturnTable");
        String stre = (String) q.uniqueResult();
        s.close();
        return stre;
        //        s.close();
    }

    public List<ReturnTable> getallGood(String gco) {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q = s.createQuery("FROM ReturnTable rt WHERE rt.requestcartlist.good.goodcode=:gco");
        q.setString("gco", gco);
        List<ReturnTable> r = q.list();
        s.close();
        return r;
    }

    public List<ReturnTable> getallbyApplicant(String gco) {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q = s.createQuery("FROM ReturnTable rt WHERE rt.requestcartlist.requestcart.employee.ID=:gco");
        q.setString("gco", gco);
        List<ReturnTable> r = q.list();
        s.close();
        return r;
    }

    public List<ReturnTable> getinterval(Date startd,Date endd) {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q = s.createQuery("FROM ReturnTable  WHERE approvalDate between ? and ?");
        q.setDate(0, startd);
        q.setDate(1, endd);
//        q.setDate("d1", d1);
//        q.setDate("d2", d2);
        List<ReturnTable> r = q.list();
        s.close();
        return r;
    }

}
