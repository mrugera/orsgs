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
import orsgs.mhc.Domain.GoodList;
import orsgs.mhc.Domain.RequisitionServiceCartList;

/**
 *
 * @author ElitBook
 */
public class RequisitionServiceCartListDao extends GenericDao<RequisitionServiceCartList> {

    public List<RequisitionServiceCartList> getAllRequisitionServiceInfoBasedRequeCode(String recode) {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q = s.createQuery("FROM RequisitionServiceCartList r WHERE r.requiservicecart.requiServNum=:recode");
        q.setString("recode", recode);
        List<RequisitionServiceCartList> r = q.list();
        s.close();
        return r;
    }

    public List<RequisitionServiceCartList> getAllRequisitionServiceByApplicant(String recode) {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q = s.createQuery("FROM RequisitionServiceCartList r WHERE r.requiservicecart.employee.ID=:recode AND r.requiservicecart.requisitionLastDecision='delivered'");
        q.setString("recode", recode);
        List<RequisitionServiceCartList> r = q.list();
        s.close();
        return r;
    }

    public List<RequisitionServiceCartList> allApprovedRequisiServiceList() {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q = s.createQuery("FROM RequisitionServiceCartList r WHERE  r.requiservicecart.requisitionLastDecision='delivered'");

        List<RequisitionServiceCartList> r = q.list();
        s.close();
        return r;
    }

    public RequisitionServiceCartList getRequiServNo(String requiserN) {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q = s.createQuery("FROM RequisitionServiceCartList rs WHERE rs.requisitionItemNO=:requiserN");
        q.setString("requiserN", requiserN);
        RequisitionServiceCartList r = (RequisitionServiceCartList) q.uniqueResult();
        s.close();
        return r;
    }

    public List<RequisitionServiceCartList> allRequisitionServiceList() {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q = s.createQuery("FROM RequisitionServiceCartList");

        List<RequisitionServiceCartList> r = q.list();
        s.close();
        return r;
    }

    public List<RequisitionServiceCartList> getinterval(Date startd, Date endd) {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q = s.createQuery("FROM RequisitionServiceCartList  rt WHERE rt.requiservicecart.requisitionDate between ? and ?");
        q.setDate(0, startd);
        q.setDate(1, endd);
//        q.setDate("d1", d1);
//        q.setDate("d2", d2);
        List<RequisitionServiceCartList> r = q.list();
        s.close();
        return r;
    }

}
