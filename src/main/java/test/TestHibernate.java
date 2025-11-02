import org.hibernate.SessionFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import util.HibernateConfig;

public class TestHibernate {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(HibernateConfig.class);

        // Récupération sécurisée
        SessionFactory sessionFactory = null;
        try {
            sessionFactory = context.getBean(SessionFactory.class);
        } catch (Exception e) {
            // parfois le bean est exposé sous "sessionFactory"
            try {
                Object obj = context.getBean("sessionFactory");
                if (obj instanceof org.springframework.orm.hibernate5.LocalSessionFactoryBean) {
                    sessionFactory = ((org.springframework.orm.hibernate5.LocalSessionFactoryBean) obj).getObject();
                }
            } catch (Exception ex) {
                // ignore
            }
        }

        if (sessionFactory != null)
            System.out.println("SessionFactory is configured correctly.");
        else
            System.out.println("SessionFactory not found.");

        try {
            org.springframework.orm.hibernate5.HibernateTransactionManager txManager = context.getBean(org.springframework.orm.hibernate5.HibernateTransactionManager.class);
            if (txManager != null) System.out.println("Transaction Manager is configured correctly.");
        } catch (Exception e) {
            System.out.println("Transaction Manager not found.");
        }
    }
}
