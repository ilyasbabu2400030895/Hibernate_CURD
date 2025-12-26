package com.example.hibernate_CURD;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

public class App {

    public static void main(String[] args) {

        StandardServiceRegistry ssr =
                new StandardServiceRegistryBuilder()
                        .configure("Hibernate.cfg.xml")
                        .build();

        Metadata metadata =
                new MetadataSources(ssr)
                        .getMetadataBuilder()
                        .build();

        SessionFactory sessionFactory =
                metadata.getSessionFactoryBuilder()
                        .build();

        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();

        /* -------- INSERT -------- */
        /*
        Employee e1 = new Employee();
        e1.setName("Ilyas");
        session.save(e1);
        System.out.println("Inserted Employee ID: " + e1.getId());
        */

        /* -------- UPDATE -------- */
        
        Employee e = session.get(Employee.class, 1);
        if (e != null) {
            e.setName("Updated Name");
            System.out.println("Employee Updated with ID: " + e.getId());
        } else {
            System.out.println("Employee not found for update");
        }
        

        /* -------- DELETE -------- */
//        Employee e = session.get(Employee.class, 1);
//        if (e != null) {
//            session.delete(e);
//            System.out.println("Employee Deleted with ID: " + e.getId());
//        } else {
//            System.out.println("Employee not found for deletion");
//        }
 
        transaction.commit();
        session.close();
        sessionFactory.close();

        System.out.println("Operation completed successfully");
    }
}
