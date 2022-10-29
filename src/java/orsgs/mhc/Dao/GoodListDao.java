/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package orsgs.mhc.Dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.hibernate.Query;
import org.hibernate.Session;
import orsgs.mhc.Domain.RequestCartList;
import orsgs.mhc.Domain.GoodList;
import orsgs.mhc.Domain.Goodinstore;
import orsgs.mhc.Domain.RequisitionServiceCartList;
import orsgs.mhc.Domain.ReturnTable;

/**
 *
 * @author ElitBook
 */
public class GoodListDao extends GenericDao<GoodList> {

    public List<GoodList> allrequisitionCartListGOOD() {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q = s.createQuery("FROM GoodList st");
        List<GoodList> list = q.list();
        s.close();

        return list;

    }

    public List<GoodList> getAllGoodListInfoBasedRequeCode(String recode) {
        Session s = SessionManager.getSession();
        Query q = s.createQuery("FROM GoodList r WHERE r.requisitioncart.requisitionNum=:recode");
        q.setString("recode", recode);
        List<GoodList> r = q.list();
        s.close();
        return r;
    }

    public List<GoodList> getAllGoodListConfirmed(String deptdec, String dafdec, String seodec) {
        Session s = SessionManager.getSession();
        Query q = s.createQuery("FROM GoodList r WHERE r.requisitioncart.departmentApproval=:deptdec and  r.requisitioncart.dafApproval=:dafdec and  r.requisitioncart.seoApproval=:seodec");
        q.setString("deptdec", deptdec);
        q.setString("dafdec", dafdec);
        q.setString("seodec", seodec);
        List<GoodList> r = q.list();
        s.close();
        return r;
    }

    public GoodList getonegoodid(String gid) {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        GoodList gd = (GoodList) s.get(GoodList.class, gid);
        return gd;
    }

    public String getLastRecordGoodlist() {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q = s.createQuery("select max(goodNo) FROM GoodList");
        String stre = (String) q.uniqueResult();
//        s.close();
        return stre;
    }

    public List<GoodList> getapprovedGoodListbyGoodcode(String gcode) {
        Session s = SessionManager.getSession();
        Query q = s.createQuery("FROM GoodList r WHERE r.good.goodcode=:gcode");
        q.setString("gcode", gcode);
        List<GoodList> r = q.list();
        s.close();
        return r;
    }
        public List<GoodList> getapprovedGoodListbyApplicant(String appli) {
        Session s = SessionManager.getSession();
        Query q = s.createQuery("FROM GoodList r WHERE r.requisitioncart.employee.ID=:appli");
        q.setString("appli", appli);
        List<GoodList> r = q.list();
        s.close();
        return r;
    }
          public List<GoodList> getinterval(Date startd,Date endd) {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        Query q = s.createQuery("FROM GoodList  rt WHERE rt.requisitioncart.requisitionDate between ? and ?");
        q.setDate(0, startd);
        q.setDate(1, endd);
//        q.setDate("d1", d1);
//        q.setDate("d2", d2);
        List<GoodList> r = q.list();
        s.close();
        return r;
    }
}
