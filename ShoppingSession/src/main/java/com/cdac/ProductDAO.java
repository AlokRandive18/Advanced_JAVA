package com.cdac;

import java.util.List;
import org.hibernate.*;
import org.hibernate.cfg.Configuration;

public class ProductDAO {

    private static SessionFactory factory =
            new Configuration().configure().buildSessionFactory();

    public List<Product> getAllProducts() {

        Session session = factory.openSession();
        List<Product> list =
                session.createQuery("from Product", Product.class).list();
        session.close();
        return list;
    }
}