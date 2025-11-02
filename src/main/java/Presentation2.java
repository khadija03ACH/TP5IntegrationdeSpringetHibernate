import dao.IDao;
import entities.Product;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import util.HibernateConfig;

public class Presentation2 {
    public static void main(String[] args) {
        // Chargement de la configuration Spring
        ApplicationContext context = new AnnotationConfigApplicationContext(HibernateConfig.class);

        // Récupération du bean DAO (notre ProductDaoImpl)
        @SuppressWarnings("unchecked")
        IDao<Product> productDao = (IDao<Product>) context.getBean("productDao");

        // Création d’un produit
        Product product = new Product();
        product.setName("Produit 1");
        product.setPrice(100.0);

        // Sauvegarde du produit
        productDao.create(product);

        // Confirmation
        System.out.println("✅ Produit sauvegardé : " + product.getName() + " | id = " + product.getId());
    }
}
