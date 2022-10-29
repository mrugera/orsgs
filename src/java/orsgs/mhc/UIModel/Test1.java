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
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
//import java.sql.Date;
import java.util.List;
import orsgs.mhc.Dao.DepartmentDao;
import orsgs.mhc.Dao.EmployeeDao;
import orsgs.mhc.Dao.GoodDao;
import orsgs.mhc.Dao.GoodListDao;
import orsgs.mhc.Dao.GoodinstoreDao;
import orsgs.mhc.Dao.RequestCartDao;
import orsgs.mhc.Dao.RequestCartListDao;
import orsgs.mhc.Dao.RequisitionCartDao;
import orsgs.mhc.Dao.RequisitionServiceCartDao;
import orsgs.mhc.Dao.RequisitionServiceCartListDao;
import orsgs.mhc.Dao.ReturnTableDao;
import orsgs.mhc.Dao.TESTUNIQUEDAO;
import orsgs.mhc.Domain.Department;
import orsgs.mhc.Domain.Employee;
import orsgs.mhc.Domain.Good;
import orsgs.mhc.Domain.GoodList;
import orsgs.mhc.Domain.Goodinstore;
import orsgs.mhc.Domain.RequestCart;
import orsgs.mhc.Domain.RequestCartList;
import orsgs.mhc.Domain.RequisitionCart;
import orsgs.mhc.Domain.RequisitionServiceCart;
import orsgs.mhc.Domain.RequisitionServiceCartList;
import orsgs.mhc.Domain.ReturnTable;
import orsgs.mhc.Domain.TESTUNIQUE;

/**
 *
 * @author ElitBook
 */
public class Test1 {
    
    public static void main(String[] args) throws ParseException {
//       
//          
//                try {
//                    List<RequestCartList> rq=(List<RequestCartList>) new  RequestCartListDao().getAllRequestInfoBasedRequeCode("005/2018");
//                    for(RequestCartList r: rq){
//                        System.out.println(r.getCartID()+" " +r.getQuantityreceived());
//                    }
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//try {
//            RequestCartList r=new RequestCartListDao().getRequestCartListCode(1);
//            System.out.println(r.getGood().getGoodName());
//        } catch (Exception e) {
//        }
//         List<RequestCartList> r=(List<RequestCartList>) new  RequestCartListDao().getAllRequestInfoBasedRequeCode("002/2018");
//        for(RequestCartList re: r){
//            
//        System.out.println();
//    }
//    
//Goodinstore g=new GoodinstoreDao().getonegoodid(g.getStatus().equals("working"));
//    
//        
//        System.out.println(g.getQuantity());
//        List<RequestCart> rq=new RequestCartDao().allrequestCart();
//        for(RequestCart r: rq){
//            System.out.println(r.getRequestCode());
//            System.out.println(r.getAppliComment());
//        }

//        String e = new String("MHC/GDREQUI/000");
//
//        String[] t = e.split("/");
////         int i = Integer.parseInt(t[0]) + 1;
//        for (String m : t) {
//           System.out.println(m);
//
////        }
//Date d1=new Date(2018-07-13);
//        DateFormat df=new SimpleDateFormat("yyyy-MM-dd");
//        Date d1 = df.parse("2018-07-13");
//        Date d2 = df.parse("2018-07-23");
//        
//        List<ReturnTable> rl = new ReturnTableDao().getinterval(d1,d2);
//        
//        for (ReturnTable rlist : rl) {
//            System.out.println(rlist.getReturnCode() + " " + rlist.getReasonforreturn());
//        }
        
//        List<Employee> deptRole=new EmployeeDao().getRoleListWithDept("staff", "Dep002");
//        for(Employee e: deptRole){
//            System.out.println(e.getFname()+" "+e.getServeAs()+" "+e.getDepartment().getDeptCode());
//        }
       


List<RequisitionServiceCart> reqCart=new RequisitionServiceCartDao().allapprovedServicesRecord();
for(RequisitionServiceCart r:reqCart){
    System.out.println(r.getEmployee().getFname()+" "+r.getRequisitionDate()+" "+r.getRequisitionLastDecision());
}
    }
}
