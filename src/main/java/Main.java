import org.hibernate.SessionFactory;

public class Main {
    static void main(String[] args) {
        SessionFactory sf = SessionFactoryProvider.getSessionFactory();
        sf.inTransaction(session -> {
            System.out.println(session.find(Equipo.class, 10L));
        });
        System.out.println("Compras actualizadas.");
    }
}
