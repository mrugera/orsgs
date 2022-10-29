/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package orsgs.mhc.Dao;

import java.util.List;
import org.hibernate.Query;
import org.hibernate.Session;
import orsgs.mhc.Domain.RequestCart;
import orsgs.mhc.Domain.Requisition;
import orsgs.mhc.Domain.RequisitionCart;

/**
 *
 * @author ElitBook
 */
public class RequisitionCartDao extends GenericDao<RequisitionCart> {

    public List<RequisitionCart> allRequisitionCart() {

        Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q = s.createQuery("FROM RequisitionCart rq");
        List<RequisitionCart> list = q.list();
        s.close();

        return list;

    }

    public List<RequisitionCart> allApprovedGoodRequiRecord() {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q = s.createQuery("FROM RequisitionCart rs WHERE rs.requisitionLastDecision='Approved'");
        List<RequisitionCart> list = q.list();
        s.close();
        return list;
    }

    public List<RequisitionCart> getRecordApplicant(String appliID) {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q = s.createQuery("FROM RequisitionCart rq WHERE rq.employee.ID=:appliID");
        q.setString("appliID", appliID);
        List<RequisitionCart> list = q.list();
        s.close();
        return list;
    }

    public List<RequisitionCart> getCommentedApplicant(String appliID) {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q = s.createQuery("FROM RequisitionCart rq WHERE rq.employee.ID=:appliID and rq.deptComment IS NOT NULL and rq.appliComment IS NULL and rq.requisitionLastDecision='pending'");
        q.setString("appliID", appliID);
        List<RequisitionCart> list = q.list();
        s.close();
        return list;
    }

    public List<RequisitionCart> getPendingRequisitionDaf(String dafdec, String deptAppr) {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q = s.createQuery("FROM RequisitionCart r WHERE r.dafApproval=:dafdec AND r.departmentApproval=:deptAppr");
        q.setString("dafdec", dafdec);
        q.setString("deptAppr", deptAppr);
        List<RequisitionCart> list = q.list();
        s.close();
        return list;

    }

    public List<RequisitionCart> allApprovedGoodRequiDaf() {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q = s.createQuery("FROM RequisitionCart r WHERE r.dafApproval='verified'");

        List<RequisitionCart> list = q.list();
        s.close();
        return list;

    }

    public List<RequisitionCart> getPendingRequisitionSEO(String dafdec, String deptAppr, String seoApp) {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q = s.createQuery("FROM RequisitionCart r WHERE r.dafApproval=:dafdec and r.departmentApproval=:deptAppr and r.seoApproval=:seoApp");
        q.setString("dafdec", dafdec);
        q.setString("deptAppr", deptAppr);
        q.setString("seoApp", seoApp);

        List<RequisitionCart> list = q.list();
        s.close();
        return list;

    }

    public List<RequisitionCart> allApprovedGoodRequisiSeo() {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q = s.createQuery("FROM RequisitionCart r WHERE r.dafApproval='verified'");

        List<RequisitionCart> list = q.list();
        s.close();
        return list;

    }

    public String getRequisitionCartLastRecord() {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q = s.createQuery("select max(requisitionNum) FROM RequisitionCart");
        String stre = (String) q.uniqueResult();
        s.close();
        return stre;
    }

    public RequisitionCart geRequiCartCode(String reCo) {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        RequisitionCart e = (RequisitionCart) s.get(RequisitionCart.class, reCo);

        return e;

    }

    public List<RequisitionCart> getRequisitionCartAccordDept(String depNo) {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q = s.createQuery("FROM RequisitionCart rc WHERE rc.employee.department.deptCode=:depNo  and rc.departmentApproval='pending' and rc.requisitionLastDecision='pending'");
        q.setString("depNo", depNo);
        List<RequisitionCart> list = q.list();
        s.close();
        return list;
    }

    public List<RequisitionCart> allApprovedGoodRequiDept(String depNo) {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q = s.createQuery("FROM RequisitionCart rc WHERE rc.employee.department.deptCode=:depNo  and rc.departmentApproval='verified'");
        q.setString("depNo", depNo);
        List<RequisitionCart> list = q.list();
        s.close();
        return list;
    }

    public List<RequisitionCart> getRequisitionCartDAF(String deptAppr) {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q = s.createQuery("FROM RequisitionCart rc WHERE rc.departmentApproval=:deptAppr");
        q.setString("deptAppr", deptAppr);
        List<RequisitionCart> list = q.list();
        s.close();
        return list;

    }

    public List<RequisitionCart> getRequisitionApproved() {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q = s.createQuery("FROM RequisitionCart rc WHERE rc.requisitionLastDecision='delivered'");
        List<RequisitionCart> list = q.list();
        s.close();
        return list;
    }
    public List<RequisitionCart> getPendingGoodRequisition() {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q = s.createQuery("FROM RequisitionCart rc WHERE rc.requisitionLastDecision='pending'");
        List<RequisitionCart> list = q.list();
        s.close();
        return list;
    }

}
