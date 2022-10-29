/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package orsgs.mhc.Dao;

import java.sql.Date;
import java.util.List;
import org.hibernate.Query;
import org.hibernate.Session;
import orsgs.mhc.Domain.RequestCart;
import orsgs.mhc.Domain.RequisitionCart;
import orsgs.mhc.Domain.RequisitionServiceCart;

/**
 *
 * @author ElitBook
 */
public class RequisitionServiceCartDao extends GenericDao<RequisitionServiceCart> {

    public List<RequisitionServiceCart> getRequisitionServiceCartAccordDept(String depNo) {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q = s.createQuery("FROM RequisitionServiceCart rc WHERE rc.employee.department.deptCode=:depNo");
        q.setString("depNo", depNo);
        List<RequisitionServiceCart> list = q.list();
        s.close();
        return list;
    }

    public RequisitionServiceCart getCode(String co) {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        Query k = s.createQuery("FROM RequisitionServiceCart rs WHERE rs.requiServNum=:co");
        k.setString("co", co);
        RequisitionServiceCart r = (RequisitionServiceCart) k.uniqueResult();
        s.close();
        return r;
    }

    public RequisitionServiceCart getToDate(String j) {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        Query k = s.createQuery("SELECT CURRENT_DATE FROM RequisitionServiceCartList rs WHERE rs.requiServNum=:j");
        RequisitionServiceCart r = (RequisitionServiceCart) k.uniqueResult();
        s.close();
        return r;
    }

    public List<RequisitionServiceCart> getPendingRequisitionServiceDaf() {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q = s.createQuery("FROM RequisitionServiceCart r WHERE r.dafApproval='pending' AND r.departmentApproval='verified' AND r.logisticApproval='verified'");

        List<RequisitionServiceCart> list = q.list();
        s.close();
        return list;

    }

    public List<RequisitionServiceCart> allApprovedServiceRequiSeo() {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q = s.createQuery("FROM RequisitionServiceCart r WHERE r.dafApproval='verified'");

        List<RequisitionServiceCart> list = q.list();
        s.close();
        return list;

    }

    public List<RequisitionServiceCart> allApproveServiceRequiDaf() {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q = s.createQuery("FROM RequisitionServiceCart r WHERE r.dafApproval='verified' ");

        List<RequisitionServiceCart> list = q.list();
        s.close();
        return list;

    }

    public List<RequisitionServiceCart> getPendingServiceRequisitionSEO(String logAppr, String dafdec, String deptAppr, String seoApp) {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q = s.createQuery("FROM RequisitionServiceCart r WHERE r.logisticApproval=:logAppr and r.dafApproval=:dafdec and r.departmentApproval=:deptAppr and r.seoApproval=:seoApp");
        q.setString("logAppr", logAppr);
        q.setString("dafdec", dafdec);
        q.setString("deptAppr", deptAppr);
        q.setString("seoApp", seoApp);

        List<RequisitionServiceCart> list = q.list();
        s.close();
        return list;

    }

    public List<RequisitionServiceCart> getRequisitionServiceAccordingHRApprove() {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q = s.createQuery("FROM RequisitionServiceCart rc WHERE rc.departmentApproval='verified' AND rc.logisticApproval='pending'");

        List<RequisitionServiceCart> list = q.list();
        s.close();
        return list;
    }

    public List<RequisitionServiceCart> getpendingRequisitionbyApplicant(String reqserv) {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q = s.createQuery("FROM RequisitionServiceCart rc WHERE rc.employee.ID=:reqserv and rc.requisitionLastDecision='pending'");
        q.setString("reqserv", reqserv);
        List<RequisitionServiceCart> list = q.list();
        s.close();
        return list;
    }

    public List<RequisitionServiceCart> getcommentedServrequis(String applId) {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q = s.createQuery("FROM RequisitionServiceCart rc WHERE rc.employee.ID=:applId and rc.deptComment IS  NOT NULL and rc.appliComment IS NULL and rc.requisitionLastDecision='pending'");
        q.setString("applId", applId);
        List<RequisitionServiceCart> list = q.list();
        s.close();
        return list;
    }

    public List<RequisitionServiceCart> getApprovedRequisitionbyApplicant(String reqserv) {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q = s.createQuery("FROM RequisitionServiceCart rc WHERE rc.employee.ID=:reqserv and rc.requisitionLastDecision='delivered'");
        q.setString("reqserv", reqserv);
        List<RequisitionServiceCart> list = q.list();
        s.close();
        return list;
    }

    public List<RequisitionServiceCart> allRequisitionService() {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q = s.createQuery("FROM RequisitionServiceCart rc ");

        List<RequisitionServiceCart> list = q.list();
        s.close();
        return list;
    }

    public List<RequisitionServiceCart> allapprovedServicesRecord() {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q = s.createQuery("FROM RequisitionServiceCart rs WHERE rs.requisitionLastDecision='approved'");
        List<RequisitionServiceCart> list = q.list();
        s.close();
        return list;
    }

    public List<RequisitionServiceCart> getPendingDeptServiceRequi(String deptNo) {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q = s.createQuery("FROM RequisitionServiceCart rc WHERE rc.employee.department.deptCode=:deptNo and rc.departmentApproval='pending' and rc.requisitionLastDecision='pending'");
        q.setString("deptNo", deptNo);
        List<RequisitionServiceCart> list = q.list();
        s.close();
        return list;
    }

    public List<RequisitionServiceCart> allApprovedServiceRequiDept(String deptNo) {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q = s.createQuery("FROM RequisitionServiceCart rc WHERE rc.employee.department.deptCode=:deptNo and rc.departmentApproval='verified'");
        q.setString("deptNo", deptNo);
        List<RequisitionServiceCart> list = q.list();
        s.close();
        return list;
    }

    public String getLastRecordRequiServ() {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q = s.createQuery("select max(requiServNum) FROM RequisitionServiceCart");
        String stre = (String) q.uniqueResult();
//        s.close();
        return stre;
    }

    public RequisitionServiceCart getIDServ(String reservid) {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        RequisitionServiceCart e = (RequisitionServiceCart) s.get(RequisitionServiceCart.class, reservid);

        return e;
    }
}
