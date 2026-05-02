package com.klef.fsad.exam.Payment_Hibernate;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.MutationQuery;

public class ClientDemo 
{
    public static void main(String args[]) 
    {
        ClientDemo demo = new ClientDemo();
        demo.addPayment();
        //demo.deletePaymentNamedParam();
    }

    
    public void addPayment() 
    {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        PaymentEntity p = new PaymentEntity();  // Transient
        p.setPaymentId(4);
        p.setPaymentName("Harish");
        p.setPaymentStatus("SUCCESS");
        p.setPaymentDesc("Online Payment");

        Transaction t = session.beginTransaction();

        session.persist(p);  

        t.commit();

        System.out.println("Payment Added Successfully");

        session.close();
        sf.close();
    }

    
    public void deletePaymentNamedParam()
    {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction t = session.beginTransaction();

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Payment ID:");
        int pid = sc.nextInt();

        String hql = "delete from PaymentEntity where paymentId = :pid";

        MutationQuery qry = session.createMutationQuery(hql);
        qry.setParameter("pid", pid);

        int n = qry.executeUpdate();

        t.commit();

        if(n > 0)
            System.out.println(n + " Payment Deleted Successfully");
        else
            System.out.println("Payment ID not found");

        sc.close();
        session.close();
        sf.close();
    }
}