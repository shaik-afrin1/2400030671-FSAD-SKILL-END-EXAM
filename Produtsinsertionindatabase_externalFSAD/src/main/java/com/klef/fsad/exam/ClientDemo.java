package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        SessionFactory sf = new Configuration().configure().buildSessionFactory();
        Session session = sf.openSession();

        // INSERT
        Transaction tx = session.beginTransaction();

        Product p = new Product("Laptop", "Dell i5", new Date(), "Available");
        session.save(p);

        tx.commit();
        System.out.println("Inserted Successfully");

        // UPDATE
        Transaction tx2 = session.beginTransaction();

        Product p1 = session.get(Product.class, p.getId());
        if (p1 != null) {
            p1.setName("Updated Laptop");
            p1.setStatus("Out of Stock");
            session.update(p1);
        }

        tx2.commit();
        System.out.println("Updated Successfully");

        session.close();
        sf.close();
    }
}