package orsgs.mhc.Dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtility {

    private static SessionFactory fact = null;

    private HibernateUtility() {
    }

    public static Session getConnection() {
        if (fact == null) {
            Configuration conf = new Configuration().configure();
            fact = conf.buildSessionFactory();
        }
        return fact.openSession();
    }
    
    
}
