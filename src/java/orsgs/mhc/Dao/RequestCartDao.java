/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package orsgs.mhc.Dao;

import java.util.List;
import org.hibernate.Query;
import org.hibernate.Session;
import orsgs.mhc.Domain.Employee;
import orsgs.mhc.Domain.RequestCart;
import orsgs.mhc.Domain.RequestCartList;
import orsgs.mhc.Domain.RequisitionCart;

/**
 *
 * @author ElitBook
 */
public class RequestCartDao extends GenericDao<RequestCart> {

    public List<RequestCart> allrequestCart() {

        Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q = s.createQuery("FROM RequestCart rq");
        List<RequestCart> list = q.list();
        s.close();

        return list;

    }

    public List<RequestCart> getRecordApplicant(String appliID, String sta) {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q = s.createQuery("FROM RequestCart rq WHERE rq.employee.ID=:appliID and rq.requestStatus=:sta");
        q.setString("appliID", appliID);
        q.setString("sta", sta);
        List<RequestCart> list = q.list();
        s.close();
        return list;
    }
    
    public List<RequestCart> getallApprovedRequest(String appliID){
                Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q = s.createQuery("FROM RequestCart rq WHERE rq.employee.ID=:appliID and rq.requestStatus='approved'");
        q.setString("appliID", appliID);
//        q.setString("sta", sta);
        List<RequestCart> list = q.list();
        s.close();
        return list;
    }
    public List<RequestCart> helpme(String appliID) {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q = s.createQuery("FROM RequestCart rq WHERE rq.employee.ID=:appliID and rq.requestStatus='pending'");
        q.setString("appliID", appliID);
//        q.setString("sta", sta);
        List<RequestCart> list = q.list();
        s.close();
        return list;
    }

    public List<RequestCart> getallPendingRequest(String sta) {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q = s.createQuery("FROM RequestCart rq WHERE rq.requestStatus=:sta");

        q.setString("sta", sta);
        List<RequestCart> list = q.list();
        s.close();
        return list;
    }

    public List<RequestCart> getRequestAccordingDepartment(String deptcode) {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q = s.createQuery("FROM RequestCart rc WHERE  rc.departmentApproval='pending' and rc.requestStatus='pending' and rc.employee.department.deptCode=:deptcode" );
        q.setString("deptcode", deptcode);
//        q.setString("Dep002", depNo);
        List<RequestCart> list = q.list();
        s.close();
        return list;
    }
    public List<RequestCart> getAllApprovedRequestAccordingDepartment(String deptcode){
         Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q = s.createQuery("FROM RequestCart rc WHERE rc.departmentApproval='verified' and rc.employee.department.deptCode=:deptcode" );
        q.setString("deptcode", deptcode);
//        q.setString("Dep002", depNo);
        List<RequestCart> list = q.list();
        s.close();
        return list;
    }
    public List<RequestCart> getRequestAccordingHRApprove(String deptDec, String hrDec) {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q = s.createQuery("FROM RequestCart rc WHERE rc.departmentApproval=:deptDec AND rc.logisticApproval=:hrDec");
        q.setString("deptDec", deptDec);
        q.setString("hrDec", hrDec);
        List<RequestCart> list = q.list();
        s.close();
        return list;
    }
      public List<RequestCart> getallApprovedRequestHR() {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q = s.createQuery("FROM RequestCart rc WHERE rc.requestStatus='approved'");
        
        List<RequestCart> list = q.list();
        s.close();
        return list;
    }
//    public RequestCart getRequestCartCode(String streturn){
//        Session s=SessionManager.getSession();
//        Query q=s.createQuery("FROM RequestCart st WHERE st.requestCode=?");
//        q.setString(0, streturn);
//        RequestCart stre=(RequestCart) q.list();
//        s.close();
//        return stre;
//    }

    public String getLastRequestCartCode() {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q = s.createQuery("select max(requestCode) FROM RequestCart");
        String stre = (String) q.uniqueResult();
//        s.close();
        return stre;
    }

    public RequestCart geRequestCartCode(String reCo) {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        RequestCart e = (RequestCart) s.get(RequestCart.class, reCo);

        return e;
    }
   
    public List<RequestCart> getDeptCom() {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q = s.createQuery("FROM RequestCart rc WHERE rc.deptComment IS NOT NULL");
        List<RequestCart> t = q.list();
        s.close();
        return t;
    }

    public List<RequestCart> getCommentedRequestApplicant(String appliID) {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q = s.createQuery("FROM RequestCart rq WHERE rq.employee.ID=:appliID and rq.deptComment IS NOT NULL and rq.appliComment IS NULL and rq.requestStatus='pending' ");
        q.setString("appliID", appliID);
        List<RequestCart> list = q.list();
        s.close();
        return list;
    }
}
