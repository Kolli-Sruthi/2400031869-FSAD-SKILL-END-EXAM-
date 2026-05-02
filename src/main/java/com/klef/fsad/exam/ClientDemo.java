package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.Scanner;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = null;

        System.out.println("1. Insert Product");
        System.out.println("2. View Product by ID");
        System.out.print("Enter Choice: ");
        int choice = sc.nextInt();

        switch(choice) 
        {
            case 1:
                sc.nextLine(); // consume newline

                System.out.print("Enter Product Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Domain: ");
                String domain = sc.nextLine();

                System.out.print("Enter Price: ");
                double price = sc.nextDouble();

                Product p = new Product(name, domain, price);

                try 
                {
                    tx = session.beginTransaction();
                    session.save(p);
                    tx.commit();
                    System.out.println("Product Inserted Successfully!");
                } 
                catch (Exception e) 
                {
                    if (tx != null) tx.rollback();
                    System.out.println("Error while inserting!");
                    e.printStackTrace();
                }
                break;

            case 2:
                System.out.print("Enter Product ID: ");
                int id = sc.nextInt();

                Product prod = session.get(Product.class, id);

                if(prod != null) 
                {
                    System.out.println("ID: " + prod.getId());
                    System.out.println("Name: " + prod.getName());
                    System.out.println("Domain: " + prod.getDomain());
                    System.out.println("Price: " + prod.getPrice());
                } 
                else 
                {
                    System.out.println("Product Not Found!");
                }
                break;

            default:
                System.out.println("Invalid Choice!");
        }

        session.close();
        sc.close();
    }
}
