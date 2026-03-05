import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class CreateStudent {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.setsAge(45);
        s1.setsName("paddu");
        s1.setsId(7);

        SessionFactory sf = new Configuration()
                .addAnnotatedClass(Student.class)
                .configure()
                .buildSessionFactory();//cfg.buildSessionFactory();

        Session session = sf.openSession();
        Transaction tx = session.beginTransaction();
        session.persist(s1);
        tx.commit();
        System.out.println(s1);
        session.close();
        sf.close();
    }
}
