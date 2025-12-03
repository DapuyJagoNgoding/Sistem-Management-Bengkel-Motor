import java.util.*;

public class Main {
    public static void main(String[] args) {
        SistemBengkel sistem = new SistemBengkel("Bengkel Motor Cerdas");
        // Seed data (optional, helps demo)
        Seeder.seed(sistem);

        MenuInteraktif menu = new MenuInteraktif(sistem);
        menu.run();
    }
}
