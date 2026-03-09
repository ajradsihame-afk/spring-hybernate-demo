// Import des classes nécessaires pour DAO, entités et configuration Spring/Hibernate
import dao.IDao;
import entities.Product;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import util.HibernateConfig;

public class Presentation2 {
    public static void main(String[] args) {

        // Initialisation du contexte Spring avec la configuration Hibernate
        // Cela permet à Spring de créer et gérer tous les beans définis dans HibernateConfig
        ApplicationContext context = new AnnotationConfigApplicationContext(HibernateConfig.class);

        // Récupération du bean DAO pour manipuler les entités Product
        // IDao<Product> est une interface générique pour effectuer des opérations CRUD
        IDao<Product> productDao = context.getBean(IDao.class);

        // Création d'un nouvel objet Product
        Product product = new Product();
        product.setName("Produit 1"); // Définition du nom du produit
        product.setPrice(100.0);      // Définition du prix du produit

        // Persistance de l'objet Product dans la base de données via le DAO
        productDao.create(product);

        // Affichage d'une confirmation
        System.out.println("Produit sauvegardé : " + product.getName());
    }
}
