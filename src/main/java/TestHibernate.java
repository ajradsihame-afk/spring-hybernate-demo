// Import des classes nécessaires pour Hibernate et Spring
import org.hibernate.SessionFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.orm.hibernate5.HibernateTransactionManager;
import util.HibernateConfig; // Classe de configuration Hibernate définie par l'utilisateur

public class TestHibernate {
    public static void main(String[] args) {

        // Initialisation du contexte Spring basé sur la configuration Java
        // Cela permet à Spring de gérer les beans définis dans HibernateConfig
        ApplicationContext context = new AnnotationConfigApplicationContext(HibernateConfig.class);

        // Récupération du bean SessionFactory depuis le contexte Spring
        // SessionFactory est l'objet central d'Hibernate pour créer des sessions
        SessionFactory sessionFactory = context.getBean(SessionFactory.class);

        // Vérification si le SessionFactory a bien été créé
        if (sessionFactory != null)
            System.out.println("SessionFactory is configured correctly.");
        else
            System.out.println("SessionFactory not found.");

        // Récupération du bean HibernateTransactionManager
        // Permet de gérer les transactions Hibernate de manière déclarative
        HibernateTransactionManager txManager = context.getBean(HibernateTransactionManager.class);

        // Vérification si le Transaction Manager a bien été configuré
        if (txManager != null)
            System.out.println("Transaction Manager is configured correctly.");
        else
            System.out.println("Transaction Manager not found.");
    }
}