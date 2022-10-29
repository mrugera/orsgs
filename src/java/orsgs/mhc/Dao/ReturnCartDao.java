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
import orsgs.mhc.Domain.RequestCartList;
import orsgs.mhc.Domain.ReturnCart;

/**
 *
 * @author ElitBook
 */
public class ReturnCartDao extends GenericDao<ReturnCart> {

    public List<ReturnCart> getAllReturn() {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q = s.createQuery("FROM ReturnCart");
        List<ReturnCart> list = q.list();
        s.close();

        return list;

    }
    
      public List<ReturnCart> getReturnAccordingDepartment(String deptDec, String depNo) {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q = s.createQuery("FROM ReturnCart rc WHERE rc.departmentApproval=:deptDec AND rc.employee.department.deptCode=:depNo");
        q.setString("deptDec", deptDec);
        q.setString("depNo", depNo);
        List<ReturnCart> list = q.list();
        s.close();
        return list;
    }
      public List<ReturnCart> getReturnAccordingDepartment1(String deptDec, String depNo){
           Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q = s.createQuery("FROM ReturnCart rc WHERE rc.departmentApproval=:deptDec AND rc.employee.department.deptCode=:depNo");
        q.setString("deptDec", deptDec);
        q.setString("depNo", depNo);
        List<ReturnCart> list = q.list();
        s.close();
        return list;
      }
}
