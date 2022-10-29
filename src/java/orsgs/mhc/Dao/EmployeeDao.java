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

/**
 *
 * @author ElitBook
 */
public class EmployeeDao extends GenericDao<Employee> {

    public Employee ConfirmLogin(String uname, String psw) {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q = s.createQuery("FROM Employee e WHERE e.username=:uname and e.password=:psw");
        q.setString("uname", uname);
        q.setString("psw", psw);
        Employee e = (Employee) q.uniqueResult();
        s.close();
        return e;

    }

    public Employee getEmpId(String emID) {
        Session s = SessionManager.getSession();
        Employee e = (Employee) s.get(Employee.class, emID);

        return e;

    }
    public Employee getRole(){
     Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q = s.createQuery("FROM Employee e WHERE e.ServeAs='Admin'");
//        q.setString(0, role);
        Employee ee = (Employee) q.uniqueResult();
        s.close();
        return ee;
    }
    public List<Employee> getRoleList (String role){
        Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q=s.createQuery("FROM Employee e WHERE e.ServeAs=?");
        q.setString(0, role);
        List<Employee> emrole=q.list();
        s.close();
        return emrole;
    }
    public List<Employee> getRoleListWithDept (String role,String dept){
        Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q=s.createQuery("FROM Employee e WHERE e.ServeAs=? and e.department.deptCode=?");
        q.setString(0, role);
        q.setString(1, dept);
        List<Employee> emrole=q.list();
        s.close();
        return emrole;
    }
    
     public List<Employee> AllRoleList (){
        Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q=s.createQuery("FROM Employee ");
//        q.setString(0, role);
        List<Employee> emrole=q.list();
        s.close();
        return emrole;
    }
    public Employee retrieveUsername(String usern) {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q = s.createQuery("FROM Employee e WHERE e.username=?");
        q.setString(0, usern);
        Employee ee = (Employee) q.uniqueResult();
        s.close();
        return ee;
    }

    public Employee retrieveID(String id) {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q = s.createQuery("FROM Employee e where e.ID=:id");
        q.setString("id", id);
        Employee e = (Employee) q.uniqueResult();
        s.close();
        return e;
    }

    public Employee retrieveIdbyUsername(String usern) {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q = s.createQuery("FROM Employee e WHERE e.username=?");
        q.setString(0, usern);
        Employee ee = (Employee) q.uniqueResult();
        s.close();
        return ee;
    }

//    public Employee retrieveEmpNames(String fn) {
//        Session s = SessionManager.getSession();
//        Query q = s.createQuery("FROM Employee e WHERE e.fname=?");
//        q.setString(0, fn);
//
//        return (Employee) q.uniqueResult();
//    }
    public List<Employee> allEmployee() {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q = s.createQuery("FROM Employee e");
        List<Employee> list = q.list();
        s.close();
        return list;

    }

    public List<Employee> allempbyDept(String deptcode) {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q = s.createQuery("FROM Employee e where e.department=:deptcode");
        q.setString("deptcode", deptcode);
        List<Employee> list = q.list();
        s.close();
        return list;
    }
}
