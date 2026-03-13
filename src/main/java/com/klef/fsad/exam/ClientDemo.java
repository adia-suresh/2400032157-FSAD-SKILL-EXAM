package com.klef.fsad.exam;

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
//      demo.addDelivery();
      demo.deleteDelivery();
   }

   public void addDelivery()
   {
      Configuration cfg = new Configuration();
      cfg.configure("hibernate.cfg.xml");

      SessionFactory sf = cfg.buildSessionFactory();

      Session session = sf.openSession();

      Delivery d = new Delivery();  
      d.setName("Purple ");
      d.setDate("11-03-2026");
      d.setStatus("Not Delivered");

      Transaction t = session.beginTransaction();

      session.persist(d);   

      t.commit();

      System.out.println("Delivery Record Inserted Successfully");

      session.close();   
      sf.close();
   }

   
   public void deleteDelivery()
   {
      Configuration cfg = new Configuration();
      cfg.configure("hibernate.cfg.xml");

      SessionFactory sf = cfg.buildSessionFactory();

      Session session = sf.openSession();

      Transaction t = session.beginTransaction();

      Scanner sc = new Scanner(System.in);
      System.out.println("Enter Delivery ID to Delete:");
      int id = sc.nextInt();

      String hql = "delete from Delivery where id=?1";

      MutationQuery qry = session.createMutationQuery(hql);

      qry.setParameter(1, id);

      int n = qry.executeUpdate();

      t.commit();

      if(n>0)
      {
         System.out.println(n + " Delivery Deleted Successfully");
      }
      else
      {
         System.out.println("Delivery ID Not Found");
      }

      sc.close();
      session.close();
      sf.close();
   }
}