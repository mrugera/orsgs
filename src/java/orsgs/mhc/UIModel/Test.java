/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package orsgs.mhc.UIModel;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import javax.swing.JOptionPane;
import net.bootsfaces.expressions.ThisExpressionResolver;
import org.hibernate.Query;
import org.hibernate.Session;
import orsgs.mhc.Dao.DepartmentDao;
import orsgs.mhc.Dao.EmployeeDao;
import orsgs.mhc.Dao.GoodDao;
import orsgs.mhc.Dao.RequestCartDao;
import orsgs.mhc.Dao.RequestCartListDao;

import orsgs.mhc.Domain.Department;
import orsgs.mhc.Domain.Employee;
import orsgs.mhc.Domain.Good;
import orsgs.mhc.Domain.RequestCart;
import orsgs.mhc.Domain.RequestCartList;

/**
 *
 * @author ElitBook
 */
public class Test {

    public static void main(String[] args) {
//        try {
//            
//            
//            Employee em=new Employee();

//                creation and login of an employee
//        ----------------------------------------------------------
//                Employee em=new Employee();
//                em.setID("MHC002");
//                em.setFname("Mukunzi");
//                em.setLname("Ngabo");
//                em.setUsername("mukunzi");
//                em.setPassword("rugera");
//                em.setTitle("Admin");
//                new EmployeeDao().create(em);
////                 em=(Employee) new EmployeeDao().ConfirmLogin("rugera", "rugera");
//                
//                System.out.println(em.getFname()+" "+em.getLname());
//Good g=new Good();
//g.setGoodcode("2090");
//g.setGoodName("Ink");
//
//new GoodDao().create(g);
//                JOptionPane.showMessageDialog(null,g.getGoodName());
//            List<Good> gd = new ArrayList<>();
//            Good g = new Good();
//            g.setGoodcode("10000");
//            g.setGoodName("COMPUTERS");
//            gd.add(g);
//            g.setGoodcode("2100");
//            g.setGoodName("Screen");
//
//            gd.add(g);
//
//            new GoodDao().create(g);
//
//            System.out.println(g.getGoodcode());
//            System.out.println("\n");
//            System.out.println(g.getGoodcode());
//Good d=new Good();
//d.setGoodcode("HP001");
//d.setGoodName("computers");
//
//new GoodDao().create(d);
//
//Department d=new Department();
//List<Department> listeAllDep=new DepartmentDao().allDepartment();
//for(Department de: listeAllDep){
//    System.out.println(de.getDeptCode()+"|" +de.getDeptName());
//}
//new DepartmentDao().create(d);
//List<Employee> allEm=new EmployeeDao().allEmployee();
//for(Employee e: allEm){
//    System.out.println(e.getFname());
//}
//Employee employee=new Employee();
////
////Department department=new DepartmentDao().getDeptID("mhc001Dep");
////employee.setDepartment(department);
//employee.setID("mhcrw001");
//employee.setFname("Uwacu");
//employee.setLname("Divine");
//employee.setGender("Female");
//employee.setServeAs("Staff");
//employee.setUsername("uwacu@mhc.gov.rw");
//employee.setPassword("uwacudivine");
//
//
//new EmployeeDao().create(em);
//System.out.println(em.getFname()+"--"+em.getLname());
//
//
//
//    
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//select ifnull(max(requestNumber),0) requestNumber from storeoutrequest where requestcode ='005/2018';
//try{
//DriverManager.registerDriver(new com.mysql.jdbc.Driver());
//Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/mhc","root","rugera");
//String query = "select ifnull(max(requestNumber),0) requestNumber from storeoutrequest where requestcode =?";
//PreparedStatement ps = con.prepareStatement(query);
//ps.setString(1, "005/2018");
//ResultSet rs = ps.executeQuery();
//if(rs.next()){
//    System.out.println(rs.getInt(1));
//}else{
//    System.out.println("ntaho");
//}
//}catch(Exception ex){
//    System.out.println(ex.getMessage());
//}
        try {

            Good gd = new Good();
            RequestCartList rql = new RequestCartList();
            RequestCart rcart = new RequestCartDao().geRequestCartCode("005/2018");
            Good g = new GoodDao().getGoodCode("MHCPRNT");
            List<RequestCartList> testLogisticApprovalRequest = new RequestCartListDao().getCartIdRequestCodeGoodCode(4, "MHCPRNT", "005/2018");

//            for (Good gg : g) {
                for (RequestCartList rqclist : testLogisticApprovalRequest) {
//                    for (RequestCart r : rcart) {
                        if (rqclist.getQuantityrequested() <= rqclist.getGood().getQuantity()) {
                            
//                            Double qre=3.0;
                            Double dd = rqclist.getGood().getQuantity()-rqclist.getQuantityrequested();
                            
//                            gd.setQuantity(gd.getQuantity() - rqclist.getQuantityrequested());
//                            gd.setQuantity(dd-qre);
                            rqclist.setQuantityreceived(rqclist.getQuantityrequested());
                            g.setQuantity(dd);
//                            rqclist.setGood(rqclist.getGood().getQuantity()-dd);
                            rcart.setLogisticApproval("approved");
                            new RequestCartListDao().update(rqclist);
                            new RequestCartDao().update(rcart);
                              new GoodDao().update(g);
                        } else {
                            System.out.println("INSUFFICIENT QUANTITY");
                            rcart.setLogisticApproval("CANCELLED");
                            new RequestCartDao().update(rcart);
                        }

                    }
               
                
                

            

        } catch (Exception e) {
            e.printStackTrace();
        }
//List<RequestCartList> rlist=new RequestCartListDao().getCartIdRequestCodeGoodCode(4, "MHCPRNT","005/2018");
//
//        try {
//            for(RequestCartList rqliste: rlist){
//    System.out.println(rqliste.getCartID() +"--"+rqliste.getGood().getGoodName()+"--"+rqliste.getRequestcart().getRequestCode());
//            
//        } }catch (Exception e) {
//            System.out.println("nothing");
//                
//        }

    }

}
