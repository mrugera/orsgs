/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package orsgs.mhc.Dao;

import java.util.List;
import org.hibernate.Query;
import org.hibernate.Session;
import orsgs.mhc.Domain.Goodinstore;

/**
 *
 * @author ElitBook
 */
public class GoodinstoreDao extends GenericDao<Goodinstore>{
    public Goodinstore getonegoodid(String gid){
        Session s=SessionManager.getSession();
        s.beginTransaction();
        Goodinstore gd=(Goodinstore) s.get(Goodinstore.class, gid);
        return gd;
    }
    public List<Goodinstore> allGoodinstore(){
        Session s=SessionManager.getSession();
        s.beginTransaction();
        Query q=s.createQuery("FROM Goodinstore");
        List<Goodinstore>  e=q.list();
        s.close();
        return  e;
    }
    
}
