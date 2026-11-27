import models.Compra;
import models.Equipo;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.time.LocalDate;
import java.util.ArrayList;

public class Main {
    static void main(String[] args) {
        var config = new Configuration().configure();
        SessionFactory sf = config.buildSessionFactory();

        sf.inTransaction(session -> {
            Equipo equipo103 = session.find(Equipo.class, 103);
            Equipo equipo10 = session.find(Equipo.class, 10);

            var compras = new ArrayList<>(equipo103.getCompras());

            for (Compra compra : compras) {
                equipo103.getCompras().remove(compra);
                equipo10.getCompras().add(compra);
                compra.setIdEquipo(equipo10);
            }

            System.out.println(compras);
        });

        System.out.println("Compras actualizadas.");
    }
}
