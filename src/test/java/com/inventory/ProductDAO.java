package com.inventory;

import org.hibernate.Session;
import org.hibernate.Transaction;

public class ProductDAO {

    public static void insert(Product p) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.persist(p);

        tx.commit();
        session.close();

        System.out.println("Inserted");
    }

    public static void get(int id) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Product p = session.get(Product.class, id);

        if(p!=null)
            System.out.println("Found: "+p.getName());

        session.close();
    }

    public static void update(int id,double price,int quantity) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Product p = session.get(Product.class,id);

        if(p!=null) {

            p.setPrice(price);
            p.setQuantity(quantity);

            session.merge(p);
        }

        tx.commit();
        session.close();

        System.out.println("Updated");
    }

    public static void delete(int id) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Product p = session.get(Product.class,id);

        if(p!=null)
            session.remove(p);

        tx.commit();
        session.close();

        System.out.println("Deleted");
    }
}
