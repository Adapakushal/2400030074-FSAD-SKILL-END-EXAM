package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.Date;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Product p = new Product();
        p.setName("Laptop");
        p.setDescription("Gaming Laptop");
        p.setStatus("Available");
        p.setDate(new Date());

        session.save(p);
        System.out.println("Product Inserted");

        int id = p.getId();

        Product updateProduct = session.get(Product.class, id);
        if(updateProduct != null)
        {
            updateProduct.setName("Updated Laptop");
            updateProduct.setStatus("Out of Stock");
            session.update(updateProduct);
            System.out.println("Product Updated");
        }

        tx.commit();
        session.close();
    }
}
