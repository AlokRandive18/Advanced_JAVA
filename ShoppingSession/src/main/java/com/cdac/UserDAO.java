package com.cdac;

import org.hibernate.Session;
import org.hibernate.query.Query;

public class UserDAO {

    public User validate(String username, String password) {

        Session session = HibernateUtil.getFactory().openSession();

        Query<User> q = session.createQuery(
            "from User where username=:u and password=:p",
            User.class
        );

        q.setParameter("u", username);
        q.setParameter("p", password);

        User user = q.uniqueResult();
        session.close();

        return user;
    }
}