// Clase derivada
public class Ave extends Mascota {
    private boolean puedeHablar;

    public Ave(String nombre, int edad, double precio, boolean puedeHablar) {
        super(nombre, edad, precio);
        this.puedeHablar = puedeHablar;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Puede hablar: " + (puedeHablar ? "Sí" : "No"));
    }

    @Override
    public void hacerSonido() {
        System.out.println(getNombre() + " dice: ¡Pío pío!");
    }

    public void volar() {
        System.out.println(getNombre() + " está volando.");
    }
}
