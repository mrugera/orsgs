/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package orsgs.mhc.Dao;

import java.util.List;
import org.hibernate.Query;
import org.hibernate.Session;
import orsgs.mhc.Domain.Department;

/**
 *
 * @author ElitBook
 */
public class DepartmentDao extends GenericDao<Department>{
    public Department getDeptID(String deptId){
        Session s=SessionManager.getSession();
        s.beginTransaction();
        Department d=(Department) s.get(Department.class, deptId);
        return d;
    }
    public List<Department> allDepartment(){
        Session s=SessionManager.getSession();
        s.beginTransaction();
        Query q=s.createQuery("FROM Department d");
        List<Department> list=q.list();
        s.close();
        return list;
    }
    
}
