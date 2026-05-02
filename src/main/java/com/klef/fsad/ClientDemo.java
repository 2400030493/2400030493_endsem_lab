package com.klef.fsad;

import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.Date;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        // INSERT
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        CustomerAccount ca = new CustomerAccount();
        ca.setName("Ammu");
        ca.setDescription("Test Customer");
        ca.setCreatedDate(new Date());
        ca.setStatus("ACTIVE");

        session.save(ca);
        tx.commit();
        session.close();

        System.out.println("Inserted Successfully");

        // UPDATE
        Session session2 = HibernateUtil.getSessionFactory().openSession();
        Transaction tx2 = session2.beginTransaction();

        CustomerAccount obj = session2.get(CustomerAccount.class, ca.getId());

        if(obj != null)
        {
            obj.setName("Updated Ammu");
            obj.setStatus("INACTIVE");

            session2.update(obj);
            tx2.commit();
            System.out.println("Updated Successfully");
        }

        session2.close();
    }
}