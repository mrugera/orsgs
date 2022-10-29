/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package orsgs.mhc.Dao;
import org.hibernate.Session;

/**
 *
 * @author ElitBook
 */
public abstract class GenericDao<P> {

    public void create(P p) {
        Session s=SessionManager.getSession();
        s.beginTransaction();
        s.save(p);
        s.getTransaction().commit();
        s.close();

    }
     public void update(P p) {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        s.update(p);
        s.getTransaction().commit();
        s.close();

    }
      public void delete(P p) {
        Session s = SessionManager.getSession();
        s.beginTransaction();
        s.delete(p);
        s.getTransaction().commit();
        s.close();

    }

}
