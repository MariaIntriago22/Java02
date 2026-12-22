// Clase derivada
public class Perro extends Mascota {
    private String raza;

    public Perro(String nombre, int edad, double precio, String raza) {
        super(nombre, edad, precio);
        this.raza = raza;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Raza: " + raza);
    }

    @Override
    public void hacerSonido() {
        System.out.println(getNombre() + " dice: ¡Guau guau!");
    }

    public void pasear() {
        System.out.println(getNombre() + " sale a pasear.");
    }
}
