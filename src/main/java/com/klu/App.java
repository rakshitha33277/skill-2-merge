package com.klu;

import org.hibernate.Session;
import org.hibernate.Transaction;

public class App {

    public static void main(String[] args) {

        // INSERT
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Product p1 = new Product("Laptop", "Dell i5", 55000, 10);
        Product p2 = new Product("Mouse", "Wireless Mouse", 500, 50);

        session.save(p1);
        session.save(p2);

        tx.commit();
        session.close();

        System.out.println("Products Inserted Successfully!");



        // RETRIEVE
        Session session2 = HibernateUtil.getSessionFactory().openSession();
        Product product = session2.get(Product.class, 1);

        if (product != null) {
            System.out.println("Retrieved Product: " + product.getName());
        }

        session2.close();



        // UPDATE
        Session session3 = HibernateUtil.getSessionFactory().openSession();
        Transaction tx2 = session3.beginTransaction();

        Product updateProduct = session3.get(Product.class, 1);
        updateProduct.setPrice(60000);
        updateProduct.setQuantity(8);

        session3.update(updateProduct);

        tx2.commit();
        session3.close();

        System.out.println("Product Updated Successfully!");



        // DELETE
        Session session4 = HibernateUtil.getSessionFactory().openSession();
        Transaction tx3 = session4.beginTransaction();

        Product deleteProduct = session4.get(Product.class, 2);
        session4.delete(deleteProduct);

        tx3.commit();
        session4.close();

        System.out.println("Product Deleted Successfully!");
    }
}