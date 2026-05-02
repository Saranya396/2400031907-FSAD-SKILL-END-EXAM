package delivery;


import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import delivery.entity.Delivery;

import java.util.Date;

public class ClientDemo {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        
        Delivery d = new Delivery("Package A", "2/5/26", "Delivered");
        Delivery d2 = new Delivery("Package B", "2/5/26", "Not Delivered");
        session.save(d);
        session.save(d2);

        System.out.println("Record Inserted Successfully");

       
        String hql = "delete from Delivery where id = ?1";
        Query query = session.createQuery(hql);
        query.setParameter(1,2 );

        int result = query.executeUpdate();
        System.out.println("Deleted Rows: " + result);

        tx.commit();
        session.close();
    }
}
