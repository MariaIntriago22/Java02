public class Main {
    public static void main(String[] args) {
        Perro perro = new Perro("Max", 2, 250.00, "Labrador");
        Gato gato = new Gato("Luna", 1, 120.00, "Blanco");
        Ave ave = new Ave("Kiko", 3, 80.00, true);

        System.out.println("===== TIENDA DE MASCOTAS =====");

        System.out.println("\n--- Perro ---");
        perro.mostrarInformacion(); // sobrescrito
        perro.comer();              // heredado
        perro.hacerSonido();        // sobrescrito
        perro.pasear();             // propio

        System.out.println("\n--- Gato ---");
        gato.mostrarInformacion();
        gato.comer();
        gato.hacerSonido();
        gato.ronronear();

        System.out.println("\n--- Ave ---");
        ave.mostrarInformacion();
        ave.comer();
        ave.hacerSonido();
        ave.volar();

        System.out.println("\n--- Descuento (método heredado) ---");
        perro.aplicarDescuento(10);
        System.out.printf("Nuevo precio de %s: $%.2f%n", perro.getNombre(), perro.getPrecio());
    }
}
