package com.venkat.hibernate;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.criterion.Restrictions;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        System.out.println("Hello World!");
        StandardServiceRegistry ssr = new StandardServiceRegistryBuilder().configure("hibernate.cfg.xml").build();
        Metadata md = new MetadataSources(ssr).getMetadataBuilder().build();
        
        SessionFactory sf = md.getSessionFactoryBuilder().build();
        Session s = sf.openSession();
        
        Transaction t;
        
        Employee e1 = new Employee();
        e1.setName("naresh");
        e1.setSalary(70000);
        
        t = s.beginTransaction();
        s.save(e1);
        Employee e2 = s.find(Employee.class, 1 );
        e2.setName("venkat");
        e2.setSalary(100000);
        s.update(e2);
        s.delete(e2);
        t.commit();
        
        System.out.println("CRUD successfully!!");
        
        //HCQL
        /***
        Criteria c = s.createCriteria("Employee");
        c.add(Restrictions.gt("Id", 1));
        c.list();
        System.out.println(c.list());
        ***/
    }
}
