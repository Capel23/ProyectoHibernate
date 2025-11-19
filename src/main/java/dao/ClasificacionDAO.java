package refugio.dao;

import refugio.model.Clasificacion;
import refugio.util.HibernateUtil;
import org.hibernate.Session;

import java.util.List;

public class ClasificacionDAO {
    public void save(Clasificacion clasificacion) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            session.beginTransaction();
            session.persist(clasificacion);
            session.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Clasificacion> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Clasificacion", Clasificacion.class).list();
        }
    }
}