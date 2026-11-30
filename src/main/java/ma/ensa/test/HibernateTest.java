package ma.ensa.test;

import ma.ensa.util.HibernateUtil;
import ma.ensa.util.PasswordUtil;
import org.hibernate.Session;

public class HibernateTest {

    public static void main(String[] args) {

        try {
            // Initialiser Hibernate
            System.out.println("Initialisation de Hibernate...");

            // Ouvrir une session
            Session session = HibernateUtil
                    .getSessionFactory()
                    .openSession();

            System.out.println("Connexion Hibernate réussie !");

            // Fermer la session
            session.close();

            // Fermer Hibernate
            HibernateUtil.shutdown();

            System.out.println("Test terminé avec succès !");
            System.out.println(PasswordUtil.hasher("Admin123"));

        } catch (Exception e) {
            System.err.println("Erreur Hibernate :");
            e.printStackTrace();
        }
    }
}