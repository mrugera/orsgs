/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package orsgs.mhc.Dao;

import java.util.List;
import org.hibernate.Query;
import org.hibernate.Session;
import orsgs.mhc.Domain.Good;

/**
 *
 * @author ElitBook
 */
public class GoodDao extends GenericDao<Good>{
    public Good getGoodCode(String gdcode){
        Session s=SessionManager.getSession();
        s.beginTransaction();
        Good gd=(Good) s.get(Good.class, gdcode);
        return gd;
        
    }
    public List<Good> allExistingGood(){
        Session s=SessionManager.getSession();
        s.beginTransaction();
        Query q=s.createQuery("FROM Good");
        List<Good> list=q.list();
        s.close();
        return list;
      
    }
    
}
